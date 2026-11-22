package org.machanism.machai.project.provider;

import java.io.File;

import org.machanism.machai.project.layout.ProjectLayout;

public interface ProjectLayoutProvider {

    /** Lower value = checked earlier. */
    int priority();

    /** @return true if this provider recognizes the given project directory. */
    boolean supports(File projectDir);

    /** Creates a fresh layout instance (layouts are stateful: projectDir is set on them). */
    ProjectLayout create();
}