package org.machanism.machai.projectlayout.js;

import java.io.File;

import org.machanism.machai.projectlayout.ProjectLayout;
import org.machanism.machai.projectlayout.provider.ProjectLayoutProvider;

/**
 * Recognizes JavaScript and TypeScript projects through their
 * {@code package.json} descriptor and creates the corresponding layout.
 *
 * <p>This provider has priority {@code 300}; providers with lower priority
 * values are evaluated first.</p>
 *
 * @see JScriptProjectLayout
 * @see ProjectLayoutProvider
 */
public class JScriptProjectLayoutProvider implements ProjectLayoutProvider {
	/**
	 * Returns this provider's selection priority.
	 *
	 * @return {@code 300}; lower values are checked earlier
	 */
	@Override
	public int priority() {
		return 300;
	}

	/**
	 * Checks whether the directory contains a {@code package.json} descriptor.
	 *
	 * @param dir directory to inspect
	 * @return {@code true} if the descriptor exists; {@code false} otherwise
	 */
	@Override
	public boolean supports(File dir) {
		return JScriptProjectLayout.isPackageJsonPresent(dir);
	}

	/**
	 * Creates a fresh JavaScript/TypeScript layout.
	 *
	 * @return an unconfigured {@link JScriptProjectLayout}
	 */
	@Override
	public ProjectLayout create() {
		return new JScriptProjectLayout();
	}
}
