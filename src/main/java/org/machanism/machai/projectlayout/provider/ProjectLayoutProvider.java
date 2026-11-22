package org.machanism.machai.projectlayout.provider;

import java.io.File;

import org.machanism.machai.projectlayout.ProjectLayout;

/**
 * Describes a project-layout implementation that can recognize and handle a
 * project location.
 *
 * <p>Providers are considered in ascending {@linkplain #priority() priority}
 * order. A caller asks each provider whether it {@linkplain #supports(File)
 * supports} the location and uses {@link #create()} on a suitable provider.
 * Each created layout is a fresh instance; the caller is responsible for
 * configuring its project directory.</p>
 *
 * @see org.machanism.machai.projectlayout.ProjectLayout
 */
public interface ProjectLayoutProvider {

    /**
     * Returns this provider's position in the selection order.
     *
     * @return the ordering value; lower values are checked earlier
     */
    int priority();

    /**
     * Determines whether this provider recognizes the supplied project
     * location.
     *
     * @param projectDir project location to inspect
     * @return {@code true} if this provider can handle the location;
     *         {@code false} otherwise
     */
    boolean supports(File projectDir);

    /**
     * Creates a fresh, not-yet-configured layout instance.
     *
     * @return a new layout instance for this provider
     */
    ProjectLayout create();
}
