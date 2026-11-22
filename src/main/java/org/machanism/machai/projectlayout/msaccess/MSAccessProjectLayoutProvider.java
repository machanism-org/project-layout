package org.machanism.machai.projectlayout.msaccess;

import java.io.File;

import org.machanism.machai.projectlayout.ProjectLayout;
import org.machanism.machai.projectlayout.provider.ProjectLayoutProvider;

/**
 * Supplies {@link MSAccessProjectLayout} instances for recognized Microsoft
 * Access project directories.
 *
 * <p>The provider delegates recognition to
 * {@link MSAccessProjectLayout#isAccessProject(File)} and creates a fresh
 * layout for each request. Its priority determines when it is checked relative
 * to other registered project-layout providers; lower values are checked
 * earlier.</p>
 *
 * @see MSAccessProjectLayout
 * @see ProjectLayoutProvider
 */
public class MSAccessProjectLayoutProvider implements ProjectLayoutProvider {

	/**
	 * Returns this provider's selection priority.
	 *
	 * @return {@code 500}; lower priority values are checked earlier
	 */
	@Override
	public int priority() {
		return 500;
	}

	/**
	 * Checks whether the specified directory is an MS Access project supported
	 * by this provider.
	 *
	 * @param dir directory to inspect
	 * @return {@code true} if an MS Access project export is detected;
	 *         {@code false} otherwise
	 */
	@Override
	public boolean supports(File dir) {
		return MSAccessProjectLayout.isAccessProject(dir);
	}

	/**
	 * Creates a new MS Access project layout.
	 *
	 * @return a fresh layout instance
	 */
	@Override
	public ProjectLayout create() {
		return new MSAccessProjectLayout();
	}
}
