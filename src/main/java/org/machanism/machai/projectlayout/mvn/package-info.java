/*-
 * @guidance:
 * >>> ${guidances}/package-info-javadoc.md
 */
/**
 * Provides Maven-specific project layout discovery and metadata extraction.
 * <p>
 * The package adapts a Maven {@code pom.xml} to the common
 * {@link org.machanism.machai.projectlayout.ProjectLayout} abstraction. Its
 * {@link org.machanism.machai.projectlayout.mvn.MavenProjectLayout} reads the
 * Maven model through {@link org.machanism.machai.projectlayout.PomReader} and
 * exposes project identity, parent and module information, source and resource
 * directories, test directories, and the conventional {@code src/site}
 * documentation directory. Unconfigured main and test source directories use
 * Maven's conventional {@code src/main/java} and {@code src/test/java} paths.
 * </p>
 * <p>
 * {@link org.machanism.machai.projectlayout.mvn.MavenProjectLayoutProvider}
 * integrates the implementation with the project-layout provider mechanism:
 * it recognizes directories containing {@code pom.xml} and creates a Maven
 * layout for them. Consumers can also instantiate and configure a layout
 * directly. For example:
 * </p>
 * <pre>{@code
 * MavenProjectLayout layout = new MavenProjectLayout()
 *         .projectDir(new File("/path/to/project"));
 * String projectId = layout.getProjectId();
 * Set<String> sources = layout.getSources();
 * }</pre>
 * <p>
 * The example assumes imports for {@code java.io.File},
 * {@code java.util.Set}, and {@code MavenProjectLayout}. The returned paths
 * are interpreted relative to the configured project directory where the
 * layout API specifies relative paths. Callers may supply a parsed Maven model
 * through {@link org.machanism.machai.projectlayout.mvn.MavenProjectLayout#model(org.apache.maven.model.Model)}
 * to avoid loading it from disk.
 * </p>
 *
 * @see org.machanism.machai.projectlayout.ProjectLayout
 * @see org.machanism.machai.projectlayout.PomReader
 * @see org.machanism.machai.projectlayout.mvn.MavenProjectLayout
 * @see org.machanism.machai.projectlayout.mvn.MavenProjectLayoutProvider
 */
package org.machanism.machai.projectlayout.mvn;
