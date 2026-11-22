package org.machanism.machai.project;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.machanism.machai.projectlayout.DefaultProjectLayout;
import org.machanism.machai.projectlayout.ProjectLayout;
import org.machanism.machai.projectlayout.ProjectLayoutManager;

/** Focused tests for descriptor edge cases at the package boundary. */
class ProjectLayoutManagerAdditionalTest {

    @TempDir
    Path temporaryDirectory;

    @Test
    void detectProjectLayout_shouldRejectNullBeforeInspectingFilesystem() {
        // Arrange
        File directory = null;

        // Act
        NullPointerException exception = assertThrows(NullPointerException.class,
                () -> ProjectLayoutManager.detectProjectLayout(directory));

        // Assert
        assertEquals("projectDir", exception.getMessage());
    }

    @Test
    void detectProjectLayout_shouldUseDefaultLayoutForExistingEmptyFile() throws Exception {
        // Arrange
        Path file = temporaryDirectory.resolve("descriptorless-file");
        Files.createFile(file);

        // Act
        ProjectLayout layout = ProjectLayoutManager.detectProjectLayout(file.toFile());

        // Assert
        assertInstanceOf(DefaultProjectLayout.class, layout);
        assertEquals(file.toFile(), layout.getProjectDir());
    }

    @Test
    void detectProjectLayoutWithLoader_shouldRejectNullLoader() {
        // Arrange
        ClassLoader loader = null;

        // Act
        NullPointerException exception = assertThrows(NullPointerException.class,
                () -> ProjectLayoutManager.detectProjectLayout(temporaryDirectory.toFile(), loader));

        // Assert
        assertEquals("loader", exception.getMessage());
    }

    @Test
    void detectProjectLayoutWithLoader_shouldUseDefaultLayoutWhenLoaderHasNoProviders() throws Exception {
        // Arrange
        ClassLoader isolatedLoader = new ClassLoader(null) {
            // No parent resources or application service-provider registrations.
        };

        // Act
        ProjectLayout layout = ProjectLayoutManager.detectProjectLayout(temporaryDirectory.toFile(), isolatedLoader);

        // Assert
        assertInstanceOf(DefaultProjectLayout.class, layout);
        assertEquals(temporaryDirectory.toFile(), layout.getProjectDir());
    }
}
