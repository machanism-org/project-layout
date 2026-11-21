package org.machanism.machai.project.provider;

import java.io.File;

import org.machanism.machai.project.layout.MSAccessProjectLayout;
import org.machanism.machai.project.layout.ProjectLayout;

public class MSAccessProjectLayoutProvider implements ProjectLayoutProvider {
	@Override
	public int priority() {
		return 500;
	}

	@Override
	public boolean supports(File dir) {
		return MSAccessProjectLayout.isAccessProject(dir);
	}

	@Override
	public ProjectLayout create() {
		return new MSAccessProjectLayout();
	}
}