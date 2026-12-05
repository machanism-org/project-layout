/*-
 * @guidance:
 * >>> ${guidances}/package-info-javadoc.md
 */
/**
 * Defines the provider contract and fallback implementation used to select
 * project-layout implementations for filesystem locations.
 *
 * <p>{@link ProjectLayoutProvider} separates project recognition from layout
 * construction. Its {@link ProjectLayoutProvider#priority()} value determines
 * selection order, with lower values checked first;
 * {@link ProjectLayoutProvider#supports(java.io.File)} determines whether a
 * provider recognizes a location; and {@link ProjectLayoutProvider#create()}
 * supplies a fresh, initially unconfigured
 * {@link org.machanism.machai.projectlayout.ProjectLayout}. A caller can sort
 * available providers by priority, select the first one that supports the
 * location, create its layout, and then configure the layout through its
 * project-directory API. The provider contract does not configure the
 * returned layout automatically.</p>
 *
 * <p>Concrete providers can recognize project types and construct their
 * corresponding layouts. The
 * {@link DefaultProjectLayoutProvider} is the general fallback: it accepts
 * any existing filesystem path and does not require that path to be a
 * directory. Its {@link Integer#MAX_VALUE} priority places it after providers
 * with lower priorities, allowing more specific providers to be considered
 * first.</p>
 *
 * <p>For example, after selecting a provider from the available providers,
 * create and configure its layout as follows:</p>
 * <pre>{@code
 * import java.io.File;
 * import org.machanism.machai.projectlayout.ProjectLayout;
 * import org.machanism.machai.projectlayout.provider.DefaultProjectLayoutProvider;
 * import org.machanism.machai.projectlayout.provider.ProjectLayoutProvider;
 *
 * File projectDir = new File("path/to/project");
 * ProjectLayoutProvider provider = new DefaultProjectLayoutProvider();
 * if (provider.supports(projectDir)) {
 *     ProjectLayout layout = provider.create();
 *     layout.projectDir(projectDir);
 * }
 * }</pre>
 *
 * @see org.machanism.machai.projectlayout.ProjectLayout
 * @see ProjectLayoutProvider
 * @see DefaultProjectLayoutProvider
 */
package org.machanism.machai.projectlayout.provider;
