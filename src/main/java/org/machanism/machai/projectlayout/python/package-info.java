/*-
 * @guidance:
 * >>> ${guidances}/package-info-javadoc.md
 */
/**
 * Provides project-layout support for Python projects that use the conventional
 * {@code pyproject.toml} descriptor.
 *
 * <p>
 * The package has two cooperating components. {@link PythonProjectLayout}
 * implements the layout and detects projects, while
 * {@link PythonProjectLayoutProvider} adapts that layout to the shared
 * {@link org.machanism.machai.projectlayout.provider.ProjectLayoutProvider}
 * mechanism. The provider reports priority {@code 400}, with lower priority
 * values evaluated first.
 * </p>
 *
 * <p>
 * A directory is recognized when its {@code pyproject.toml} defines a non-null
 * {@code project.name}. If {@code project.classifiers} is present, any string
 * classifier containing {@code Private} without regard to letter case causes
 * the project to be rejected. An I/O failure while reading the descriptor also
 * results in rejection. The layout excludes common version-control, virtual
 * environment, cache, build, and IDE directories. Automatic discovery of source,
 * documentation, and test directories is not implemented; the corresponding
 * layout methods return empty lists.
 * </p>
 *
 * <p>
 * Applications can query a directory directly or obtain a layout through the
 * provider. For example:
 * </p>
 *
 * <pre>{@code
 * import java.io.File;
 * import java.util.List;
 *
 * import org.machanism.machai.projectlayout.python.PythonProjectLayout;
 * import org.machanism.machai.projectlayout.python.PythonProjectLayoutProvider;
 *
 * File projectDirectory = new File("path/to/project");
 * PythonProjectLayoutProvider provider = new PythonProjectLayoutProvider();
 * if (provider.supports(projectDirectory)) {
 *     PythonProjectLayout layout = (PythonProjectLayout) provider.create();
 *     List<String> sources = layout.getSources(); // empty until discovery is implemented
 * }
 * }</pre>
 *
 * @see PythonProjectLayout
 * @see PythonProjectLayoutProvider
 * @see org.machanism.machai.projectlayout.ProjectLayout
 * @see org.machanism.machai.projectlayout.provider.ProjectLayoutProvider
 */
package org.machanism.machai.projectlayout.python;
