<!-- @guidance: >>> ${guidances}/readme-content.md -->

# Project Layout

[![Maven Central](https://img.shields.io/maven-central/v/org.machanism.machai/project-layout.svg)](https://central.sonatype.com/artifact/org.machanism.machai/project-layout) [![bindex](https://img.shields.io/badge/bindex-blue.svg)](https://raw.githubusercontent.com/machanism-org/project-layout/refs/heads/main/bindex.json)

## Cloning and Getting Started

To clone and set up this project locally, follow these steps:

1. **Clone the repository:**
   ```bash
   git clone https://github.com/machanism-org/project-layout.git
   cd project-layout
   ```
2. **Build the project using Maven:**
   ```bash
   mvn clean install
   ```

Project Layout is a Java library that detects and models conventional project directory structures, giving build tools and repository utilities a shared way to discover project metadata, modules, and source-related paths.

## Introduction

Project Layout is a Java utility library for describing, detecting, and working with conventional project directory layouts. It provides a shared model for locating source, test, resource, documentation, and module paths across different technology stacks. Build tooling, repository scanners, generators, validation utilities, and plugins can use the same API rather than each implementing its own project-structure rules.

Centralizing these conventions reduces duplicated filesystem logic and configuration drift, and makes project-structure discovery easier to maintain across diverse repositories.

## Overview

`ProjectLayoutManager` discovers service-loaded layout providers and evaluates them in priority order: Maven, Gradle, JavaScript/TypeScript, Python, and MS Access. If no specialized provider recognizes an existing directory, the manager uses the default filesystem layout. If no provider recognizes a directory that does not exist, detection throws `FileNotFoundException`.

The `ProjectLayout` contract exposes project metadata, modules, root-relative source, test, and documentation paths, path utilities, and filesystem traversal with configurable exclusions. The detected information depends on the project ecosystem:

- Maven layouts read project metadata and, for `pom` packaging, discover modules and production/test paths.
- Gradle layouts use the Gradle Tooling API to load project and child-project information and expose conventional source, test, and documentation roots. Custom source sets are not parsed.
- JavaScript/TypeScript layouts inspect workspace metadata and discover matching workspace modules; they do not infer source, test, or documentation roots.
- Python layouts recognize eligible named, non-private projects but do not infer modules or source, test, and documentation roots.
- MS Access layouts recognize supported exports and expose the detected export directory as a source path; they do not infer modules, tests, or documentation roots.
- The default layout provides filesystem-based fallback behavior and does not infer modules or source, test, and documentation roots.

### Project Structure

The component design centers on the `ProjectLayout` contract, which defines common project metadata, optional modules, source, test, and documentation paths, and shared path and filesystem utilities. `ProjectLayoutManager` discovers and orders service-loaded `ProjectLayoutProvider` implementations, selects the first matching ecosystem layout, and falls back to a filesystem-based layout for existing directories without a specialized match. Maven, Gradle, JavaScript/TypeScript, Python, and MS Access layout components handle their ecosystem-specific detection and metadata; supporting integrations include Maven model parsing, the Gradle Tooling API, and JSON/TOML parsing. `ProjectProcessor` recursively visits reported modules and delegates leaf-project processing to a consumer-provided hook.

## Key Features

- Common API for project metadata, modules, and root-relative source, test, and documentation paths
- Ordered, service-loaded detection for Maven, Gradle, JavaScript/TypeScript, Python, and MS Access projects
- Filesystem-based default layout when no specialized provider matches an existing directory
- Maven metadata and module discovery, plus Gradle child-project discovery
- JavaScript workspace and Python project metadata support
- Root-relative path utilities and recursive filesystem traversal with configurable exclusions
- Recursive module processing with a subclass hook for leaf-project work

## Usage

### Prerequisites

- JDK 8 or later; the library targets Java 8 bytecode
- Maven 3.x or later to build the library or resolve it as a dependency
- Access to Maven Central or another repository containing `org.machanism.machai:project-layout`
- A project directory whose structure should be detected or analyzed
- For Gradle model inspection, a usable Gradle build; loading its model may require access to a Gradle distribution and configured dependency repositories

No hosted service is needed for local project-layout detection. Network access may be required to resolve Maven dependencies or a Gradle distribution.

### Add the Dependency and Detect a Layout

Project Layout is a library, not an executable Maven plugin, and does not provide a Maven goal of its own. Add it as a dependency to the plugin, scanner, generator, or application that needs to inspect project structure:

```xml
<dependency>
  <groupId>org.machanism.machai</groupId>
  <artifactId>project-layout</artifactId>
  <version>1.5.0</version>
</dependency>
```

Detect a layout and resolve its source paths against the configured project root:

```java
import java.io.File;
import java.io.FileNotFoundException;

import org.machanism.machai.projectlayout.ProjectLayout;
import org.machanism.machai.projectlayout.ProjectLayoutManager;

File projectDirectory = new File("path/to/project");
try {
    ProjectLayout layout = ProjectLayoutManager.detectProjectLayout(projectDirectory);
    for (String sourceRoot : layout.getSources()) {
        File sourceDirectory = new File(layout.getProjectDir(), sourceRoot);
        System.out.println(sourceDirectory);
    }
    // getTests() and getDocuments() provide additional root-relative paths.
} catch (FileNotFoundException e) {
    // Handle a project directory that does not exist.
}
```

To build and verify this library from the project root, run:

```bash
mvn clean verify
```

This builds the library; it does not run layout detection. Call the Java API from your application or a consuming plugin's implemented goal to inspect a target repository.

### Typical Workflow

1. Add `project-layout` as a dependency to the tool that needs to inspect a repository.
2. Identify the target project root directory.
3. Call `ProjectLayoutManager.detectProjectLayout(projectDirectory)` to select a supported layout, or instantiate a specific layout implementation when appropriate.
4. Read the module, source, test, and documentation paths provided by the layout, and resolve root-relative paths against `getProjectDir()`. Handle empty collections when a layout does not infer particular roots.
5. Use the resolved paths for analysis, generation, documentation, validation, or indexing.
6. For recursive processing, extend `org.machanism.machai.projectlayout.ProjectProcessor`, implement `processFolder(ProjectLayout)`, and call `scanFolder(File)`. A layout with a `null` module list is processed directly; a non-null list is traversed recursively, and an empty list does not invoke the leaf-processing hook.

## Resources

- [Maven Central](https://central.sonatype.com/artifact/org.machanism.machai/project-layout)
- [Bindex metadata](https://raw.githubusercontent.com/machanism-org/project-layout/refs/heads/main/bindex.json)
- [Machai Project Page](https://machai.machanism.org/project-layout)
- [Machai Platform](https://machai.machanism.org/)
- [GitHub repository](https://github.com/machanism-org/project-layout)
- [Source repository](https://github.com/machanism-org/project-layout.git)
- [Issue tracker](https://github.com/machanism-org/project-layout/issues)
