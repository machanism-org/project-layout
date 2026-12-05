package org.machanism.machai.projectlayout.python;

import java.io.File;

import org.machanism.machai.projectlayout.ProjectLayout;
import org.machanism.machai.projectlayout.provider.ProjectLayoutProvider;

/**
 * Recognizes public, named Python projects and creates their layout adapter.
 *
 * <p>Recognition is delegated to {@link PythonProjectLayout#isPythonProject(File)}.
 * This provider has priority {@code 400}; lower priority values are evaluated
 * first.</p>
 *
 * @see PythonProjectLayout
 * @see ProjectLayoutProvider
 */
public class PythonProjectLayoutProvider implements ProjectLayoutProvider {
	/**
	 * Returns this provider's selection priority.
	 *
	 * @return {@code 400}; lower values are checked earlier
	 */
	@Override
	public int priority() {
		return 400;
	}

	/**
	 * Checks whether the directory contains a recognized public Python project.
	 *
	 * @param dir directory to inspect
	 * @return {@code true} if a public named Python project is detected;
	 *         {@code false} otherwise
	 */
	@Override
	public boolean supports(File dir) {
		return PythonProjectLayout.isPythonProject(dir);
	}

	/**
	 * Creates a fresh Python project layout.
	 *
	 * @return an unconfigured {@link PythonProjectLayout}
	 */
	@Override
	public ProjectLayout create() {
		return new PythonProjectLayout();
	}
}
