/*-
 * @guidance:
 * >>> ${guidances}/package-info-javadoc.md
 */
/**
 * Provides project-layout support for JavaScript and TypeScript projects whose
 * root descriptor is {@code package.json}.
 *
 * <p>
 * The package contains a {@link JScriptProjectLayout}, which reads project
 * metadata and discovers workspace modules, and a
 * {@link JScriptProjectLayoutProvider}, which integrates that layout with the
 * shared {@link org.machanism.machai.projectlayout.provider.ProjectLayoutProvider}
 * mechanism. The provider recognizes a directory when it contains
 * {@code package.json}; callers may also construct the layout directly. The
 * layout extends {@link org.machanism.machai.projectlayout.ProjectLayout} and
 * supplies the project name and workspace module paths expected by the common
 * project-layout API.
 * </p>
 *
 * <p>
 * Configure the project root before requesting data from the descriptor. The
 * layout obtains the project name from the descriptor's {@code name} property.
 * Workspace discovery supports array-form {@code workspaces} values containing
 * glob patterns. Matching directories are reported only when they contain
 * their own {@code package.json}; discovered module paths are cached by the
 * layout instance. If {@code workspaces} is absent, {@code getModules()} returns
 * {@code null}; if it is present but is not an array, no modules are returned.
 * Source, documentation, and test directory queries currently return empty
 * lists because this layout does not infer those roots.
 * </p>
 *
 * <p>
 * Example of direct configuration and workspace lookup:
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
 * Metadata queries require a configured project directory and a readable,
 * valid {@code package.json}. The descriptor must also provide a {@code name}
 * property for project-name lookup.
 * </p>
 *
 * @see JScriptProjectLayout
 * @see JScriptProjectLayoutProvider
 * @see org.machanism.machai.projectlayout.ProjectLayout
 * @see org.machanism.machai.projectlayout.provider.ProjectLayoutProvider
 */
package org.machanism.machai.projectlayout.js;
