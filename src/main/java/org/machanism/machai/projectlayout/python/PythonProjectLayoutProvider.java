package org.machanism.machai.project.provider;

import java.io.File;

import org.machanism.machai.project.layout.ProjectLayout;
import org.machanism.machai.project.layout.PythonProjectLayout;

public class PythonProjectLayoutProvider implements ProjectLayoutProvider {
	@Override
	public int priority() {
		return 400;
	}

	@Override
	public boolean supports(File dir) {
		return PythonProjectLayout.isPythonProject(dir);
	}

	@Override
	public ProjectLayout create() {
		return new PythonProjectLayout();
	}
}
