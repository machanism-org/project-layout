/**
 * Detects project layouts, exposes build-system-specific project information,
 * and traverses declared project modules.
 *
 * <p>{@link ProjectLayout} represents a configured project root and provides
 * access to production-source, test-source, and documentation locations, along
 * with optional module paths and project metadata. Layout paths are generally
 * relative to {@link ProjectLayout#getProjectDir()}; resolve them against that
 * directory before accessing the filesystem. The locations and metadata depend
 * on the selected layout. The Maven layout reads {@code pom.xml}, the Gradle
 * layout reads {@code build.gradle}, and the JavaScript/TypeScript layout reads
 * {@code package.json}. The Python layout recognizes public, named projects in
 * {@code pyproject.toml}; the Microsoft Access layout recognizes exports marked
 * by {@code vcs-options.json} in the project directory or an immediate child.
 * Source, test, documentation, and module discovery are implementation-specific
 * and may be unavailable for a given layout.</p>
 *
 * <p>{@link ProjectLayoutManager} selects a layout using registered
 * {@link org.machanism.machai.projectlayout.provider.ProjectLayoutProvider}
 * implementations. Providers are evaluated by ascending priority, with
 * provider class name as a deterministic tie-break. When no provider recognizes
 * an existing path, the default layout is used; if no provider recognizes a
 * path that does not exist, detection throws
 * {@link java.io.FileNotFoundException}. Applications can register additional
 * providers through Java's service-provider mechanism.</p>
 *
 * <p>{@link ProjectProcessor} recursively scans the module paths reported by a
 * layout. If {@link ProjectLayout#getModules()} returns {@code null}, the
 * layout is treated as a leaf and
 * {@link ProjectProcessor#processFolder(ProjectLayout)} is called. A non-null
 * module list is traversed as provided; an empty list therefore results in no
 * folder processing.</p>
 *
 * <h2>Typical usage</h2>
 * <pre>{@code
 * java.io.File projectDir = new java.io.File("path/to/project");
 * ProjectLayout layout = ProjectLayoutManager.detectProjectLayout(projectDir);
 * java.util.Collection<String> sources = layout.getSources();
 * }</pre>
 *
 * <p>Use {@link ProjectLayoutManager} when the build system is not known in
 * advance, or configure a known {@link ProjectLayout} implementation directly.
 * Provider contracts and build-system-specific layouts are documented in the
 * {@code provider} and layout subpackages.</p>
 *
 * @since 0.0.2
 */
package org.machanism.machai.projectlayout;

/*-
 * @guidance:
 *
 * **IMPORTANT: ADD OR UPDATE JAVADOC TO ALL CLASSES IN THE FOLDER AND THIS `package-info.java`!**	
 * 
 * - Use Clear and Concise Descriptions:
 * 		- Write meaningful summaries that explain the purpose, behavior, and usage of each element.
 * 		- Avoid vague statements; be specific about functionality and intent.
 * - Update `package-info.java`:
 *      - Analyze the source code within this package.
 *      - Generate comprehensive package-level Javadoc that clearly describes the package’s overall purpose and usage.
 *      - Do not include a "Guidance and Best Practices" section in the `package-info.java` file.
 *      - Ensure that the package-level Javadoc is placed immediately before the `package` declaration.
 * -  Include Usage Examples Where Helpful:
 * 		- Provide code snippets or examples in Javadoc comments for complex classes or methods.
 * -  Maintain Consistency and Formatting:
 * 		- Follow a consistent style and structure for all Javadoc comments.
 *      - Use proper Markdown or HTML formatting for readability.
 * - Add Javadoc:
 *     - Review the Java class source code and include comprehensive Javadoc comments for all classes, 
 *          methods, and fields, adhering to established best practices.
 *     - Ensure that each Javadoc comment provides clear explanations of the purpose, parameters, return values,
 *          and any exceptions thrown.
 *     - When generating Javadoc, if you encounter code blocks inside `<pre>` tags, escape `<` and `>` as `&lt;` 
 *          and `>` as `&gt;` as `&gt;` in `<pre>` content for Javadoc. Ensure that the code is properly escaped and formatted for Javadoc. 
 */
