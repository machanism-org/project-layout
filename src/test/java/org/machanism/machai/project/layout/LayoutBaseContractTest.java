package org.machanism.machai.project.layout;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.apache.maven.model.Model;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.machanism.machai.projectlayout.DefaultProjectLayout;
import org.machanism.machai.projectlayout.PomReader;
import org.machanism.machai.projectlayout.ProjectLayout;

/** Focused contracts for behavior shared by layouts in the base package. */
class LayoutBaseContractTest {

    @TempDir
    Path tempDir;

    @Test
    void baseLayoutMetadataAndExclusionConfigurationShouldRetainDefaultsAndConfiguredList() {
        // Arrange
        ProjectLayout layout = new TestLayout();
        List<String> exclusions = Arrays.asList("build", "glob:*.tmp");

        // Act
        layout.setExcludeDirs(exclusions);

        // Assert
        assertNull(layout.getProjectName());
        assertNull(layout.getProjectId());
        assertNull(layout.getParentId());
        assertSame(exclusions, layout.getExcludeDirs());
        assertEquals("TestLayout", layout.getProjectLayoutType());
        assertTrue(layout.isExcludedPath(new File("module/build/output.txt")));
        assertFalse(layout.isExcludedPath(new File("module/source.txt")));
    }

    @Test
    void relativePathShouldHandleChildFilesAndDirectoryUriTrailingSeparators() throws IOException {
        // Arrange
        Path childFile = Files.write(tempDir.resolve("child.txt"), new byte[] { 1 });
        Path childDirectory = Files.createDirectory(tempDir.resolve("child-dir"));

        // Act
        String filePath = ProjectLayout.getRelativePath(tempDir.toFile(), childFile.toFile());
        String directoryPath = ProjectLayout.getRelativePath(tempDir.toFile(), childDirectory.toFile());
        String prefixed = ProjectLayout.getRelativePath(tempDir.toFile(), childFile.toFile(), true);
        String unprefixed = ProjectLayout.getRelativePath(tempDir.toFile(), childFile.toFile(), false);

        // Assert
        assertEquals("child.txt", filePath);
        assertEquals("child-dir", directoryPath);
        assertEquals("./child.txt", prefixed);
        assertEquals("child.txt", unprefixed);
    }

    @Test
    void listDirectoriesShouldIgnoreNamesStartingWithConfiguredExclusions() throws IOException {
        // Arrange
        Files.createDirectories(tempDir.resolve("build-output/nested"));
        Files.createDirectories(tempDir.resolve("src/main"));
        ProjectLayout layout = new TestLayout();
        layout.setExcludeDirs(Collections.singletonList("build"));

        // Act
        List<File> directories = layout.listDirectories(tempDir.toFile());

        // Assert
        assertEquals(2, directories.size());
        assertTrue(directories.stream().anyMatch(dir -> dir.getName().equals("src")));
        assertTrue(directories.stream().anyMatch(dir -> dir.getName().equals("main")));
        assertFalse(directories.stream().anyMatch(dir -> dir.getPath().contains("build-output")));
    }

    @Test
    void exclusionMatcherShouldSupportRegexAndIgnoreNullFile() {
        // Arrange
        ProjectLayout layout = new TestLayout();
        layout.setExcludeDirs(Arrays.asList("regex:.*\\.generated", "glob:**/cache/**"));

        // Act
        boolean regexMatch = layout.isExcludedPath(new File("regex:Thing.generated"));
        boolean globMatch = layout.isExcludedPath(new File("project/cache/item.bin"));
        boolean ordinaryPath = layout.isExcludedPath(new File("project/src/Main.java"));
        boolean nullPath = layout.isExcludedPath(null);

        // Assert
        assertTrue(regexMatch);
        assertTrue(globMatch);
        assertFalse(ordinaryPath);
        assertFalse(nullPath);
    }

    @Test
    void defaultLayoutShouldExposeOnlyEmptyInferredRootsAndItsStandardExclusions() {
        // Arrange
        DefaultProjectLayout layout = new DefaultProjectLayout();

        // Act
        List<String> sources = layout.getSources();
        List<String> documents = layout.getDocuments();
        List<String> tests = layout.getTests();

        // Assert
        assertNotNull(sources);
        assertTrue(sources.isEmpty());
        assertTrue(documents.isEmpty());
        assertTrue(tests.isEmpty());
        assertTrue(layout.getExcludeDirs().containsAll(Arrays.asList(".git", "build", "target", "bin")));
        assertNull(layout.getModules());
    }

    @Test
    void pomReaderShouldCarryForwardFirstDeclaredLicensesAndLeaveUnknownPropertiesUntouched() throws IOException {
        // Arrange
        Path firstPom = writePom("first.xml", "<licenses><license><name>Example</name></license></licenses>");
        Path secondPom = writePom("second.xml", "<name>${unknown.property}</name>");
        PomReader reader = new PomReader();

        // Act
        Model firstModel = reader.getProjectModel(firstPom.toFile());
        Model secondModel = reader.getProjectModel(secondPom.toFile());

        // Assert
        assertEquals(1, firstModel.getLicenses().size());
        assertEquals("Example", secondModel.getLicenses().get(0).getName());
        assertEquals("${unknown.property}", secondModel.getName());
        assertEquals("1.0", reader.getPomProperties().get("project.version"));
    }

    @Test
    void pomReaderShouldWrapMalformedPomContentInIllegalArgumentException() throws IOException {
        // Arrange
        Path malformedPom = writePom("malformed.xml", "<project><not-closed>");
        PomReader reader = new PomReader();

        // Act
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> reader.getProjectModel(malformedPom.toFile()));

        // Assert
        assertTrue(exception.getMessage().contains("POM file:"));
        assertNotNull(exception.getCause());
    }

    private Path writePom(String name, String body) throws IOException {
        String xml = "<project xmlns=\"http://maven.apache.org/POM/4.0.0\">"
                + "<modelVersion>4.0.0</modelVersion><groupId>sample</groupId><artifactId>"
                + name + "</artifactId><version>1.0</version>" + body + "</project>";
        return Files.write(tempDir.resolve(name), xml.getBytes(StandardCharsets.UTF_8));
    }

    private static final class TestLayout extends ProjectLayout {
        @Override
        public List<String> getSources() {
            return Collections.emptyList();
        }

        @Override
        public List<String> getDocuments() {
            return Collections.emptyList();
        }

        @Override
        public List<String> getTests() {
            return Collections.emptyList();
        }
    }
}
