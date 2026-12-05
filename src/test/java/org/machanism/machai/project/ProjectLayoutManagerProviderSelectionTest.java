package org.machanism.machai.project;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.File;
import java.io.FileNotFoundException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.machanism.machai.projectlayout.DefaultProjectLayout;
import org.machanism.machai.projectlayout.ProjectLayout;
import org.machanism.machai.projectlayout.ProjectLayoutManager;
import org.machanism.machai.projectlayout.provider.ProjectLayoutProvider;

/** Tests provider selection and failure isolation without relying on SPI resources. */
class ProjectLayoutManagerProviderSelectionTest {

    @TempDir
    Path temporaryDirectory;

    @Test
    void detect_shouldSkipProviderThatThrowsAndSelectNextSupportingProvider() throws Exception {
        // Arrange
        File projectDirectory = temporaryDirectory.toFile();
        ThrowingProvider brokenProvider = new ThrowingProvider();
        RecordingProvider workingProvider = new RecordingProvider(true);
        List<ProjectLayoutProvider> providers = Arrays.<ProjectLayoutProvider>asList(
                brokenProvider, workingProvider);

        // Act
        ProjectLayout layout = detectWithProviders(projectDirectory, providers);

        // Assert
        assertSame(workingProvider.layout, layout);
        assertEquals(projectDirectory, layout.getProjectDir());
        assertEquals(1, brokenProvider.supportCalls);
        assertEquals(1, workingProvider.supportCalls);
        assertEquals(1, workingProvider.createCalls);
    }

    @Test
    void detect_shouldStopAfterFirstSupportingProvider() throws Exception {
        // Arrange
        RecordingProvider firstProvider = new RecordingProvider(true);
        RecordingProvider laterProvider = new RecordingProvider(true);
        List<ProjectLayoutProvider> providers = Arrays.<ProjectLayoutProvider>asList(
                firstProvider, laterProvider);

        // Act
        ProjectLayout layout = detectWithProviders(temporaryDirectory.toFile(), providers);

        // Assert
        assertSame(firstProvider.layout, layout);
        assertEquals(1, firstProvider.createCalls);
        assertEquals(0, laterProvider.supportCalls);
        assertEquals(0, laterProvider.createCalls);
    }

    @Test
    void detect_shouldUseDefaultLayoutWhenNoProviderSupportsExistingDirectory() throws Exception {
        // Arrange
        RecordingProvider unsupportedProvider = new RecordingProvider(false);
        List<ProjectLayoutProvider> providers = Collections.<ProjectLayoutProvider>singletonList(
                unsupportedProvider);

        // Act
        ProjectLayout layout = detectWithProviders(temporaryDirectory.toFile(), providers);

        // Assert
        assertTrue(layout instanceof DefaultProjectLayout);
        assertEquals(temporaryDirectory.toFile(), layout.getProjectDir());
        assertEquals(0, unsupportedProvider.createCalls);
    }

    @Test
    void detect_shouldThrowFileNotFoundWhenNoProviderSupportsMissingPath() {
        // Arrange
        File missingDirectory = temporaryDirectory.resolve("not-created").toFile();
        RecordingProvider unsupportedProvider = new RecordingProvider(false);

        // Act
        FileNotFoundException exception = assertThrows(FileNotFoundException.class,
                () -> detectWithProviders(missingDirectory,
                        Collections.<ProjectLayoutProvider>singletonList(unsupportedProvider)));

        // Assert
        assertEquals(missingDirectory.getAbsolutePath(), exception.getMessage());
        assertFalse(missingDirectory.exists());
    }

    private static ProjectLayout detectWithProviders(File directory,
            List<ProjectLayoutProvider> providers) throws Exception {
        // The selection seam is package-private in projectlayout; reflection allows
        // this package's focused tests to exercise that seam without changing API.
        Method detect = ProjectLayoutManager.class.getDeclaredMethod("detect", File.class, List.class);
        detect.setAccessible(true);
        try {
            return (ProjectLayout) detect.invoke(null, directory, providers);
        } catch (InvocationTargetException exception) {
            Throwable cause = exception.getCause();
            if (cause instanceof Exception) {
                throw (Exception) cause;
            }
            if (cause instanceof Error) {
                throw (Error) cause;
            }
            throw new AssertionError(cause);
        }
    }

    private static final class ThrowingProvider implements ProjectLayoutProvider {
        private int supportCalls;

        @Override
        public int priority() {
            return 0;
        }

        @Override
        public boolean supports(File projectDir) {
            supportCalls++;
            throw new IllegalStateException("Provider cannot inspect project");
        }

        @Override
        public ProjectLayout create() {
            throw new AssertionError("A failing provider must not be created");
        }
    }

    private static final class RecordingProvider implements ProjectLayoutProvider {
        private final boolean supported;
        private final DefaultProjectLayout layout = new DefaultProjectLayout();
        private int supportCalls;
        private int createCalls;

        private RecordingProvider(boolean supported) {
            this.supported = supported;
        }

        @Override
        public int priority() {
            return 0;
        }

        @Override
        public boolean supports(File projectDir) {
            supportCalls++;
            return supported;
        }

        @Override
        public ProjectLayout create() {
            createCalls++;
            return layout;
        }
    }
}
