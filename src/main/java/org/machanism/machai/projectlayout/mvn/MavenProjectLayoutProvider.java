package org.machanism.machai.projectlayout.mvn;

import java.io.File;

import org.machanism.machai.projectlayout.ProjectLayout;
import org.machanism.machai.projectlayout.provider.ProjectLayoutProvider;

/**
 * Discovers Maven projects and creates their corresponding layout adapter.
 * <p>
 * A directory is considered supported when it contains a {@code pom.xml}
 * file. The provider assigns priority {@code 100} when competing project
 * layout providers are selected.
 * </p>
 *
 * @see MavenProjectLayout
 * @see ProjectLayoutProvider
 */
public class MavenProjectLayoutProvider implements ProjectLayoutProvider {
	/**
	 * Returns this provider's selection priority.
	 *
	 * @return provider priority, {@code 100}
	 */
	@Override
	public int priority() {
		return 100;
	}

	/**
	 * Determines whether the specified directory contains a Maven project
	 * descriptor.
	 *
	 * @param dir directory to inspect
	 * @return {@code true} if the directory contains {@code pom.xml};
	 *         {@code false} otherwise
	 */
	@Override
	public boolean supports(File dir) {
		return MavenProjectLayout.isMavenProject(dir);
	}

	/**
	 * Creates a new Maven-specific project layout.
	 *
	 * @return an unconfigured {@link MavenProjectLayout} instance
	 */
	@Override
	public ProjectLayout create() {
		return new MavenProjectLayout();
	}
}
