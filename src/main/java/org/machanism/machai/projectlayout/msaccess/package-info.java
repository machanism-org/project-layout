/*-
 * @guidance:
 * >>> ${guidances}/package-info-javadoc.md
 */
/**
 * Provides project-layout detection and metadata for Microsoft Access projects
 * exported with the
 * <a href="https://github.com/joyfullservice/msaccess-vcs-addin">
 * msaccess-vcs-addin</a>.
 *
 * <p>The package connects this export format to Machai's project-layout
 * provider architecture. {@link org.machanism.machai.projectlayout.msaccess.MSAccessProjectLayoutProvider}
 * recognizes candidate project directories and creates an
 * {@link org.machanism.machai.projectlayout.msaccess.MSAccessProjectLayout},
 * which exposes locations through the common
 * {@link org.machanism.machai.projectlayout.ProjectLayout} API.</p>
 *
 * <p>A directory is recognized when the add-in's {@code vcs-options.json}
 * configuration file is present directly in that directory or in one of its
 * immediate child directories. The matching directory is reported as the
 * project-relative source location: the empty path when the configuration file
 * is at the project root, or the immediate child's name otherwise. The
 * detector does not search deeper in the directory tree. Documentation and
 * test locations are empty because the add-in defines no conventions for
 * either.</p>
 *
 * <p>For example, a caller can check a project directory, create a layout, and
 * configure its project root before reading the discovered source paths:</p>
 * <pre>{@code
 * import java.io.File;
 * import java.util.Collection;
 *
 * import org.machanism.machai.projectlayout.ProjectLayout;
 * import org.machanism.machai.projectlayout.msaccess.MSAccessProjectLayoutProvider;
 *
 * File projectDirectory = new File("path/to/access-project");
 * MSAccessProjectLayoutProvider provider = new MSAccessProjectLayoutProvider();
 * if (provider.supports(projectDirectory)) {
 *     ProjectLayout layout = provider.create().projectDir(projectDirectory);
 *     Collection<String> sourceLocations = layout.getSources();
 * }
 * }</pre>
 *
 * @see org.machanism.machai.projectlayout.msaccess.MSAccessProjectLayout
 * @see org.machanism.machai.projectlayout.msaccess.MSAccessProjectLayoutProvider
 */
package org.machanism.machai.projectlayout.msaccess;
