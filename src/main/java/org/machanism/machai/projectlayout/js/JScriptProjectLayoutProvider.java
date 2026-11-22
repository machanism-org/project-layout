package org.machanism.machai.projectlayout.js;

import java.io.File;

import org.machanism.machai.projectlayout.ProjectLayout;
import org.machanism.machai.projectlayout.provider.ProjectLayoutProvider;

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