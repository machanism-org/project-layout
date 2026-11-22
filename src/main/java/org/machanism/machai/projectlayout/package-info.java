/**
 * Detects project layouts, describes project roots, and traverses declared
 * project modules.
 *
 * <p>{@link ProjectLayout} is the common abstraction for a configured project
 * root and build-system-specific layout information. Implementations expose
 * production-source, test-source, and documentation locations, and may provide
 * module paths and project metadata. Paths returned by layout accessors are
 * generally relative to {@link ProjectLayout#getProjectDir()}; resolve them
 * against that root before accessing the filesystem. The exact paths and the
 * metadata available depend on the concrete implementation.</p>
 *
 * <p>{@link ProjectLayoutManager} detects layouts through registered
 * {@link org.machanism.machai.projectlayout.provider.ProjectLayoutProvider}
 * implementations. Providers are evaluated by ascending priority, with provider
 * class name as a deterministic tie-break. The built-in providers recognize
 * Maven ({@code pom.xml}), Gradle ({@code build.gradle}), JavaScript or
 * TypeScript ({@code package.json}), Python ({@code pyproject.toml} for public,
 * named projects), and Microsoft Access exports containing
 * {@code vcs-options.json}. If no specialized provider recognizes an existing
 * project path, the default layout is used. Detection of a path that does not
 * exist fails with {@link java.io.FileNotFoundException}. Applications can add
 * providers using Java's service-provider mechanism.</p>
 *
 * <p>{@link ProjectProcessor} recursively scans module paths returned by a
 * layout. If {@link ProjectLayout#getModules()} returns {@code null}, the layout
 * is treated as a leaf and {@link ProjectProcessor#processFolder(ProjectLayout)}
 * is called. A non-null module list is traversed as-is; an empty list therefore
 * results in no folder processing. Module discovery is specific to each layout
 * implementation, and a layout may not expose modules.</p>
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
 * Concrete layout implementations and provider interfaces are documented in
 * their respective subpackages.</p>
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
