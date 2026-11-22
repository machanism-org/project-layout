/*-
 * @guidance:
 * >>> ${guidances}/package-info-javadoc.md
 */
/**
 * Provides Gradle-backed project layout discovery for Machai.
 *
 * <p>
 * The package contains {@link org.machanism.machai.projectlayout.gradle.GradleProjectLayout},
 * a {@link org.machanism.machai.projectlayout.ProjectLayout} implementation that uses the Gradle
 * Tooling API to load a build's root project model. It exposes the Gradle project name and direct
 * child project names, together with conventional production, test, and documentation roots:
 * {@code src/main}, {@code src/test}, and {@code src/site}. It does not inspect custom source sets.
 *
 * <p>
 * {@link org.machanism.machai.projectlayout.gradle.GradleProjectLayoutProvider} integrates the layout
 * with the project-layout provider mechanism. It recognizes a project when its root contains a
 * {@code build.gradle} file and creates a Gradle layout for that project. Configure the layout with
 * its project directory before requesting model-derived details. The example assumes that
 * {@code projectDirectory} is a {@link java.io.File} referring to the build root:
 *
 * <pre>
 * org.machanism.machai.projectlayout.gradle.GradleProjectLayout layout =
 *     new org.machanism.machai.projectlayout.gradle.GradleProjectLayout()
 *         .projectDir(new java.io.File("/path/to/project"));
 * String projectName = layout.getProjectName();
 * java.util.List&lt;String&gt; modules = layout.getModules();
 * </pre>
 *
 * <p>
 * The Gradle model is loaded lazily and cached by the layout. If the project directory is unset or
 * the model cannot be loaded, model-derived names are empty and module discovery returns no modules.
 *
 * @see org.machanism.machai.projectlayout.gradle.GradleProjectLayout
 * @see org.machanism.machai.projectlayout.gradle.GradleProjectLayoutProvider
 */
package org.machanism.machai.projectlayout.gradle;
