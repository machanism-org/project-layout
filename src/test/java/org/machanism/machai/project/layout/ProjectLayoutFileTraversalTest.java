package org.machanism.machai.project.layout;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.machanism.machai.projectlayout.DefaultProjectLayout;
import org.machanism.machai.projectlayout.ProjectLayout;

/** Tests recursive file traversal and exclusion-pattern handling. */
class ProjectLayoutFileTraversalTest {

	@TempDir
	Path tempDir;

	@Test
	void listFiles_shouldRecurseThroughIncludedDirectoriesAndSkipExcludedEntries() throws IOException {
		// Arrange
		Path source = Files.createDirectories(tempDir.resolve("src").resolve("nested"));
		Path generated = Files.createDirectories(tempDir.resolve("generated-output"));
		Path build = Files.createDirectories(tempDir.resolve("build"));
		Files.write(source.resolve("Main.java"), new byte[] { 1 });
		Files.write(tempDir.resolve("README.md"), new byte[] { 1 });
		Files.write(generated.resolve("Generated.java"), new byte[] { 1 });
		Files.write(build.resolve("artifact.bin"), new byte[] { 1 });
		ProjectLayout layout = new DefaultProjectLayout();
		layout.getExcludeDirs().add("generated");

		// Act
		Set<String> fileNames = layout.listFiles(tempDir.toFile()).stream()
				.map(File::getName)
				.collect(Collectors.toSet());

		// Assert
		assertEquals(new java.util.HashSet<>(Arrays.asList("Main.java", "README.md")), fileNames);
	}

	@Test
	void listFiles_shouldReturnEmptyListForNullNonDirectoryAndEmptyDirectory() throws IOException {
		// Arrange
		ProjectLayout layout = new DefaultProjectLayout();
		Path ordinaryFile = Files.createFile(tempDir.resolve("ordinary.txt"));
		Path emptyDirectory = Files.createDirectory(tempDir.resolve("empty"));

		// Act
		boolean nullIsEmpty = layout.listFiles(null).isEmpty();
		boolean fileIsEmpty = layout.listFiles(ordinaryFile.toFile()).isEmpty();
		boolean directoryIsEmpty = layout.listFiles(emptyDirectory.toFile()).isEmpty();

		// Assert
		assertTrue(nullIsEmpty);
		assertTrue(fileIsEmpty);
		assertTrue(directoryIsEmpty);
	}

	@Test
	void isExcludedPath_shouldEvaluateRegexPatternAgainstTheWholeFilePath() {
		// Arrange
		ProjectLayout layout = new DefaultProjectLayout();
		layout.setExcludeDirs(Arrays.asList("regex:.*"));
		// The current implementation compiles the full configured value and uses
		// matches(), so this path exercises a match over the complete path string.
		File generated = new File("regex:anything");
		File source = new File("Main.java");

		// Act
		boolean generatedIsExcluded = layout.isExcludedPath(generated);
		boolean sourceIsExcluded = layout.isExcludedPath(source);

		// Assert
		assertTrue(generatedIsExcluded);
		assertFalse(sourceIsExcluded);
	}
}
