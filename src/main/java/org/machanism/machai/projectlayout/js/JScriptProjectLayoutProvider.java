package org.machanism.machai.project.provider;

import java.io.File;

import org.machanism.machai.project.layout.JScriptProjectLayout;
import org.machanism.machai.project.layout.ProjectLayout;

public class JScriptProjectLayoutProvider implements ProjectLayoutProvider {
	@Override
	public int priority() {
		return 300;
	}

	@Override
	public boolean supports(File dir) {
		return JScriptProjectLayout.isPackageJsonPresent(dir);
	}

	@Override
	public ProjectLayout create() {
		return new JScriptProjectLayout();
	}
}