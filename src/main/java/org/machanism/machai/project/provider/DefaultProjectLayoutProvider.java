package org.machanism.machai.project.provider;

import java.io.File;

import org.machanism.machai.project.layout.DefaultProjectLayout;
import org.machanism.machai.project.layout.ProjectLayout;

/**
 * Catch-all provider: accepts any existing directory that no other provider
 * recognized. Uses the highest priority value so it is always checked last.
 */
public class DefaultProjectLayoutProvider implements ProjectLayoutProvider {

	@Override
	public int priority() {
		return Integer.MAX_VALUE;
	}

	@Override
	public boolean supports(File projectDir) {
		return projectDir.exists();
	}

	@Override
	public ProjectLayout create() {
		return new DefaultProjectLayout();
	}
}