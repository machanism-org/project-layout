package org.machanism.machai.projectlayout.provider;

import java.io.File;

import org.machanism.machai.projectlayout.DefaultProjectLayout;
import org.machanism.machai.projectlayout.ProjectLayout;

/**
 * Catch-all provider for existing filesystem paths that were not recognized
 * by a more specific provider.
 *
 * <p>Its maximum integer priority places it after providers with lower
 * priorities when providers are checked in ascending order. Its recognition
 * check tests only whether the path exists; it does not verify that the path
 * is a directory.</p>
 */
public class DefaultProjectLayoutProvider implements ProjectLayoutProvider {

	/**
	 * Returns the maximum priority so this fallback is considered last when
	 * providers are ordered by ascending priority.
	 *
	 * @return {@link Integer#MAX_VALUE}
	 */
	@Override
	public int priority() {
		return Integer.MAX_VALUE;
	}

	/**
	 * Checks whether the supplied path exists.
	 *
	 * @param projectDir path to inspect
	 * @return {@code true} if the path exists; {@code false} otherwise
	 */
	@Override
	public boolean supports(File projectDir) {
		return projectDir.exists();
	}

	/**
	 * Creates a new default project layout.
	 *
	 * @return a fresh {@link DefaultProjectLayout} instance
	 */
	@Override
	public ProjectLayout create() {
		return new DefaultProjectLayout();
	}
}
