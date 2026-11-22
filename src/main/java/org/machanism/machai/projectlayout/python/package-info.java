/*-
 * @guidance:
 * >>> ${guidances}/package-info-javadoc.md
 */
/**
 * Detects Python projects and exposes their layout to the Machai project-layout
 * system.
 *
 * <p>
 * This package uses {@code pyproject.toml} as its project descriptor.
 * {@link org.machanism.machai.projectlayout.python.PythonProjectLayout#isPythonProject(java.io.File)}
 * recognizes a project when the descriptor defines {@code project.name}; it
 * rejects projects whose {@code project.classifiers} include a classifier
 * containing {@code Private}. Invalid or unreadable descriptors are not
 * recognized. The layout excludes common version-control, virtual-environment,
 * cache, build, and IDE directories. Source, documentation, and test directory
 * discovery is not currently implemented, so the corresponding layout methods
 * return empty lists.
 * </p>
 *
 * <p>
 * {@link org.machanism.machai.projectlayout.python.PythonProjectLayoutProvider}
 * integrates the Python layout with the provider mechanism and creates a
 * {@link org.machanism.machai.projectlayout.python.PythonProjectLayout} for a
 * supported project. Applications may also query a directory directly:
 * </p>
 *
 * <pre>{@code
 * import java.io.File;
 * import java.util.List;
 *
 * import org.machanism.machai.projectlayout.python.PythonProjectLayout;
 *
 * File projectDirectory = new File("path/to/project");
 * if (PythonProjectLayout.isPythonProject(projectDirectory)) {
 *     PythonProjectLayout layout = new PythonProjectLayout();
 *     List<String> sources = layout.getSources();
 * }
 * }</pre>
 *
 * <p>
 * The example's source list is empty with the current implementation; callers
 * should not assume automatic source, documentation, or test discovery.
 * </p>
 *
 * @see org.machanism.machai.projectlayout.ProjectLayout
 * @see org.machanism.machai.projectlayout.provider.ProjectLayoutProvider
 */
package org.machanism.machai.projectlayout.python;
