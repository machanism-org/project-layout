/*-
 * @guidance:
 * >>> ${guidances}/package-info-javadoc.md
 */
/**
 * Adapts Maven project metadata to the shared project-layout API.
 * <p>
 * {@link org.machanism.machai.projectlayout.mvn.MavenProjectLayout} obtains a
 * Maven {@code Model} from the project's {@code pom.xml} through
 * {@link org.machanism.machai.projectlayout.PomReader}, unless a model is
 * supplied directly. It exposes the artifact and parent identifiers, project
 * name, declared modules for aggregator projects, source and resource paths,
 * test paths, and the conventional {@code src/site} documentation path. Maven
 * defaults are applied to missing main and test source-directory values when
 * source information is requested.
 * </p>
 * <p>
 * {@link org.machanism.machai.projectlayout.mvn.MavenProjectLayoutProvider}
 * integrates this adapter with the provider mechanism. It recognizes a
 * directory containing {@code pom.xml} and creates a new Maven layout; callers
 * can also instantiate and configure a layout directly. For example:
 * </p>
 * <pre>{@code
 * MavenProjectLayout layout = new MavenProjectLayout()
 *         .projectDir(new File("/path/to/project"));
 * String projectId = layout.getProjectId();
 * Set<String> sources = layout.getSources();
 * }</pre>
 * <p>
 * The example assumes imports for {@code java.io.File},
 * {@code java.util.Set}, and {@code MavenProjectLayout}. Paths returned by the
 * layout are interpreted relative to the configured project directory where
 * the API defines them as relative paths. Supply an already parsed Maven model
 * with {@link org.machanism.machai.projectlayout.mvn.MavenProjectLayout#model(org.apache.maven.model.Model)}
 * to avoid loading it from disk.
 * </p>
 *
 * @see org.machanism.machai.projectlayout.ProjectLayout
 * @see org.machanism.machai.projectlayout.PomReader
 * @see org.machanism.machai.projectlayout.mvn.MavenProjectLayout
 * @see org.machanism.machai.projectlayout.mvn.MavenProjectLayoutProvider
 */
package org.machanism.machai.projectlayout.mvn;
