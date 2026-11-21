package org.machanism.machai.project.provider;

import java.io.File;

import org.machanism.machai.project.layout.MavenProjectLayout;
import org.machanism.machai.project.layout.ProjectLayout;

public class MavenProjectLayoutProvider implements ProjectLayoutProvider {
	@Override
	public int priority() {
		return 100;
	}

	@Override
	public boolean supports(File dir) {
		return MavenProjectLayout.isMavenProject(dir);
	}

	@Override
	public ProjectLayout create() {
		return new MavenProjectLayout();
	}
}
