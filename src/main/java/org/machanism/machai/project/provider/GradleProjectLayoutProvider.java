package org.machanism.machai.project.provider;

import java.io.File;

import org.machanism.machai.project.layout.GradleProjectLayout;
import org.machanism.machai.project.layout.ProjectLayout;

public class GradleProjectLayoutProvider implements ProjectLayoutProvider {
	@Override
	public int priority() {
		return 200;
	}

	@Override
	public boolean supports(File dir) {
		return GradleProjectLayout.isGradleProject(dir);
	}

	@Override
	public ProjectLayout create() {
		return new GradleProjectLayout();
	}
}