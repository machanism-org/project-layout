/*-
 * @guidance:
 * >>> ${guidances}/package-info-javadoc.md
 */
/**
 * Provides project-layout support for JavaScript and TypeScript projects that
 * use a {@code package.json} project descriptor.
 *
 * <p>
 * {@link org.machanism.machai.projectlayout.js.JScriptProjectLayoutProvider}
 * identifies directories containing {@code package.json} and creates a
 * {@link org.machanism.machai.projectlayout.js.JScriptProjectLayout}. The layout
 * reads the descriptor to obtain the project name and to discover workspace
 * modules declared as an array of glob patterns. A matching workspace directory
 * is reported as a module only when it contains its own {@code package.json}.
 * Workspace discovery is evaluated on demand and its result is cached by the
 * layout instance.
 * </p>
 *
 * <p>
 * Configure the project root before requesting descriptor-backed information.
 * For example:
 * </p>
 *
 * <pre>{@code
 * JScriptProjectLayout layout = new JScriptProjectLayout()
 *         .projectDir(new java.io.File("path/to/project"));
 * String projectName = layout.getProjectId();
 * java.util.List<String> workspaceModules = layout.getModules();
 * }</pre>
 *
 * <p>
 * The layout currently does not infer source, documentation, or test roots;
 * those queries return empty lists. Module discovery requires array-form
 * {@code workspaces}; when the descriptor does not define that property,
 * {@link org.machanism.machai.projectlayout.js.JScriptProjectLayout#getModules()}
 * returns {@code null}. Reading project metadata requires a configured project
 * directory and a readable, valid {@code package.json}.
 * </p>
 *
 * @see org.machanism.machai.projectlayout.ProjectLayout
 * @see org.machanism.machai.projectlayout.provider.ProjectLayoutProvider
 */
package org.machanism.machai.projectlayout.js;
