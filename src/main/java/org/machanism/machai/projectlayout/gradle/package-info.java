/*-
 * @guidance:
 * >>> ${guidances}/package-info-javadoc.md
 */
/**
 * Provides Gradle-backed project layout discovery for Machai.
 *
 * <p>
 * {@link org.machanism.machai.projectlayout.gradle.GradleProjectLayout} is this package's
 * {@link org.machanism.machai.projectlayout.ProjectLayout} implementation. It uses the Gradle
 * Tooling API to obtain the root {@link org.gradle.tooling.model.GradleProject} model and supplies
 * the project name and names of its direct child projects. Its source-directory methods return the
 * conventional relative roots {@code src/main}, {@code src/test}, and {@code src/site} for
 * production sources, tests, and documentation, respectively. These are conventions rather than
 * model-derived or existence-checked paths; custom Gradle source sets are not inspected.
 *
 * <p>
 * {@link org.machanism.machai.projectlayout.gradle.GradleProjectLayoutProvider} connects this
 * implementation to the project-layout provider mechanism. It recognizes a root directory that
 * contains {@code build.gradle}, assigns provider priority {@code 200}, and creates an
 * unconfigured layout. Detection is based on that filename; this provider does not recognize a
 * build solely from another descriptor such as {@code build.gradle.kts}.
 *
 * <p>
 * Configure a layout with the build root before requesting its model-derived properties. The
 * root model is loaded lazily and cached on that layout instance. If no project directory is set,
 * or the model cannot be loaded, project identifiers and names are empty strings and module
 * discovery returns an empty list. For example:
 *
 * <pre>
 * org.machanism.machai.projectlayout.gradle.GradleProjectLayout layout =
 *     new org.machanism.machai.projectlayout.gradle.GradleProjectLayout()
 *         .projectDir(new java.io.File("/path/to/project"));
 * String projectName = layout.getProjectName();
 * java.util.List&lt;String&gt; modules = layout.getModules();
 * </pre>
 *
 * @see org.machanism.machai.projectlayout.gradle.GradleProjectLayout
 * @see org.machanism.machai.projectlayout.gradle.GradleProjectLayoutProvider
 */
package org.machanism.machai.projectlayout.gradle;
