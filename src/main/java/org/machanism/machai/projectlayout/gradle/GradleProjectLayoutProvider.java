package org.machanism.machai.projectlayout.gradle;

import java.io.File;

import org.machanism.machai.projectlayout.ProjectLayout;
import org.machanism.machai.projectlayout.provider.ProjectLayoutProvider;

/**
 * Supplies {@link GradleProjectLayout} instances for directories containing a Gradle build file.
 *
 * <p>
 * The provider participates in project-layout selection, assigns its configured priority, and
 * creates a layout when {@link #supports(File)} confirms the directory is a Gradle project.
 * </p>
 */
public class GradleProjectLayoutProvider implements ProjectLayoutProvider {
	/**
	 * Returns the priority used to order this provider against other layout providers.
	 *
	 * @return this provider's priority, {@code 200}
	 */
	@Override
	public int priority() {
		return 200;
	}

	/**
	 * Checks whether the directory contains the conventional Gradle build descriptor.
	 *
	 * @param dir directory to inspect
	 * @return {@code true} if {@code build.gradle} exists in {@code dir}; {@code false} otherwise
	 */
	@Override
	public boolean supports(File dir) {
		return GradleProjectLayout.isGradleProject(dir);
	}

	/**
	 * Creates a new Gradle project layout.
	 *
	 * @return an unconfigured {@link GradleProjectLayout} as a {@link ProjectLayout}
	 */
	@Override
	public ProjectLayout create() {
		return new GradleProjectLayout();
	}
}
