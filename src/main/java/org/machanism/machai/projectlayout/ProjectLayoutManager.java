package org.machanism.machai.projectlayout;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;

import org.machanism.machai.projectlayout.provider.ProjectLayoutProvider;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Detects the project layout to use for a project directory.
 * <p>
 * Layout providers are discovered through Java's service-provider mechanism
 * and evaluated in priority order. If no provider recognizes a project, a
 * {@link DefaultProjectLayout} is used.
 */
public final class ProjectLayoutManager {

	/** Logger for provider discovery and detection failures. */
	private static final Logger LOG = LoggerFactory.getLogger(ProjectLayoutManager.class.getName());
	

	/** Orders providers by ascending priority, then class name for deterministic ties. */
	private static final Comparator<ProjectLayoutProvider> PROVIDER_ORDER = new Comparator<ProjectLayoutProvider>() {
		/**
		 * Compares providers first by priority and then by fully qualified class name.
		 *
		 * @param a first provider
		 * @param b second provider
		 * @return a negative value, zero, or a positive value as {@code a} sorts before,
		 *         equally to, or after {@code b}
		 */
		@Override
		public int compare(ProjectLayoutProvider a, ProjectLayoutProvider b) {
			int byPriority = Integer.compare(a.priority(), b.priority());
			if (byPriority != 0) {
				return byPriority;
			}
			return a.getClass().getName().compareTo(b.getClass().getName());
		}
	};

	/** Providers discovered once from this class's loader and sorted for selection. */
	private static final List<ProjectLayoutProvider> PROVIDERS = loadProviders(
			ProjectLayoutManager.class.getClassLoader());

	/** Prevents instantiation of this utility class. */
	private ProjectLayoutManager() {
	}

	/**
	 * Loads, sorts, and freezes providers visible to the supplied class loader.
	 * Invalid service declarations are logged and skipped so they do not prevent
	 * other providers from being used.
	 *
	 * @param loader class loader from which providers are discovered
	 * @return an immutable list of discovered providers in selection order
	 */
	private static List<ProjectLayoutProvider> loadProviders(ClassLoader loader) {
		List<ProjectLayoutProvider> list = new ArrayList<ProjectLayoutProvider>();
		Iterator<ProjectLayoutProvider> it = ServiceLoader.load(ProjectLayoutProvider.class, loader).iterator();

		while (true) {
			try {
				if (!it.hasNext()) {
					break;
				}
				list.add(it.next());
			} catch (ServiceConfigurationError e) {
				// a broken provider must not break detection
				LOG.warn("Skipping invalid ProjectLayoutProvider", e);
			}
		}

		Collections.sort(list, PROVIDER_ORDER);
		return Collections.unmodifiableList(list);
	}

	/**
	 * Detects the layout of a project using providers discovered by this
	 * class's class loader.
	 *
	 * @param projectDir the directory of the project to inspect
	 * @return the detected project layout, or the default layout if no provider
	 *         supports the directory
	 * @throws NullPointerException if {@code projectDir} is {@code null}
	 * @throws FileNotFoundException if no provider supports the directory and it
	 *         does not exist
	 */
	public static ProjectLayout detectProjectLayout(File projectDir) throws FileNotFoundException {
		return detect(projectDir, PROVIDERS);
	}

	/**
	 * Detects the layout of a project using providers discovered by the given
	 * class loader. This overload is useful in plugin-style environments where
	 * providers live in a different class loader.
	 *
	 * @param projectDir the directory of the project to inspect
	 * @param loader the class loader used to discover layout providers
	 * @return the detected project layout, or the default layout if no provider
	 *         supports the directory
	 * @throws NullPointerException if {@code projectDir} or {@code loader} is
	 *         {@code null}
	 * @throws FileNotFoundException if no provider supports the directory and it
	 *         does not exist
	 */
	public static ProjectLayout detectProjectLayout(File projectDir, ClassLoader loader)
			throws FileNotFoundException {
		Objects.requireNonNull(loader, "loader");
		return detect(projectDir, loadProviders(loader));
	}

	/**
	 * Selects a layout from the specified providers and configures its project root.
	 * This package-private entry point also allows tests to supply controlled
	 * provider lists.
	 *
	 * @param projectDir project location to inspect
	 * @param providers providers to test, in selection order
	 * @return the selected and configured layout
	 * @throws NullPointerException if {@code projectDir} is {@code null}
	 * @throws FileNotFoundException if no provider supports a path that does not exist
	 */
	static ProjectLayout detect(File projectDir, List<ProjectLayoutProvider> providers)
			throws FileNotFoundException {
		Objects.requireNonNull(projectDir, "projectDir");

		ProjectLayout layout = null;
		for (ProjectLayoutProvider provider : providers) {
			boolean supported;
			try {
				supported = provider.supports(projectDir);
			} catch (RuntimeException e) {
				LOG.warn("Provider " + provider.getClass().getName() + " failed, skipping", e);
				continue;
			}
			if (supported) {
				layout = provider.create();
				break;
			}
		}

		if (layout == null) {
			if (!projectDir.exists()) {
				throw new FileNotFoundException(projectDir.getAbsolutePath());
			}
			layout = new DefaultProjectLayout(); // built-in fallback, independent of SPI
		}

		layout.projectDir(projectDir);
		return layout;
	}
}
