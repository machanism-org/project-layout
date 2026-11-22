/*-
 * @guidance:
 * >>> ${guidances}/package-info-javadoc.md
 */
/**
 * Provides the provider API used to select project-layout implementations.
 *
 * <p>A {@link org.machanism.machai.projectlayout.provider.ProjectLayoutProvider}
 * describes one layout implementation: {@code priority()} orders providers
 * (lower values are checked earlier), {@code supports(File)} determines
 * whether a project directory is recognized, and {@code create()} supplies a
 * fresh, stateful {@link org.machanism.machai.projectlayout.ProjectLayout}.
 * Callers can evaluate providers in priority order and use the first provider
 * that supports the directory. The provider itself does not configure the
 * returned layout with a project directory; that is done through the layout's
 * project-directory API.
 * </p>
 *
 * <p>Concrete providers live alongside their layout implementations. For
 * example, the Gradle provider recognizes Gradle build directories, while
 * {@link org.machanism.machai.projectlayout.provider.DefaultProjectLayoutProvider}
 * acts as a catch-all fallback for an existing filesystem path. The fallback uses
 * {@link Integer#MAX_VALUE} as its priority so more specific providers can be
 * considered first.</p>
 *
 * <p>Typical provider use:</p>
 * <pre>{@code
 * File projectDir = new File("path/to/project");
 * ProjectLayoutProvider provider = new DefaultProjectLayoutProvider();
 * if (provider.supports(projectDir)) {
 *     ProjectLayout layout = provider.create();
 *     layout.projectDir(projectDir);
 * }
 * }</pre>
 *
 * @see org.machanism.machai.projectlayout.ProjectLayout
 */
package org.machanism.machai.projectlayout.provider;
