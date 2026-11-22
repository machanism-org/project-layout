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
 * <p>The package integrates with the project-layout provider architecture:
 * {@link org.machanism.machai.projectlayout.msaccess.MSAccessProjectLayoutProvider}
 * identifies supported directories and creates an
 * {@link org.machanism.machai.projectlayout.msaccess.MSAccessProjectLayout},
 * which supplies source, documentation, and test locations through the common
 * {@link org.machanism.machai.projectlayout.ProjectLayout} API.</p>
 *
 * <p>A project is recognized when {@code vcs-options.json}, the configuration
 * file produced by msaccess-vcs-addin, is present in the project directory or
 * one of its immediate subdirectories. The layout reports the matching export
 * folder as a project-relative source location. Documentation and test
 * locations are empty because the add-in does not establish conventions for
 * either.</p>
 *
 * <p>For example, a caller can ask the provider whether a directory is
 * supported and then create its layout:</p>
 * <pre>{@code
 * MSAccessProjectLayoutProvider provider = new MSAccessProjectLayoutProvider();
 * if (provider.supports(projectDirectory)) {
 *     ProjectLayout layout = provider.create();
 *     // Configure/use the layout through the ProjectLayout API.
 * }
 * }</pre>
 *
 * @see org.machanism.machai.projectlayout.msaccess.MSAccessProjectLayout
 * @see org.machanism.machai.projectlayout.msaccess.MSAccessProjectLayoutProvider
 */
package org.machanism.machai.projectlayout.msaccess;
