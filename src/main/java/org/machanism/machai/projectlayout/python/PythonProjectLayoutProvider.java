package org.machanism.machai.projectlayout.python;

import java.io.File;

import org.machanism.machai.projectlayout.ProjectLayout;
import org.machanism.machai.projectlayout.provider.ProjectLayoutProvider;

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
