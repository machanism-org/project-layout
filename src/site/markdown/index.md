<!-- @guidance:
Generate or update the content as follows.  
**Important:** If any section or content already exists, update it with the latest and most accurate information instead of duplicating or skipping it.
# Page Structure: 
1. Header
   - Project Title: need to use from pom.xml
   - Maven Central Badge [![Maven Central](https://img.shields.io/maven-central/v/[groupId]/[artifactId].svg)](https://central.sonatype.com/artifact/[groupId]/[artifactId])
   - Bindex Badge [![bindex](https://img.shields.io/badge/bindex-blue.svg)](https://raw.githubusercontent.com/machanism-org/[artifactId]/refs/heads/main/bindex.json)
# Introduction
   - Full description of purpose and benefits.
# Overview
   - Explanation of the project function and value proposition.
   - Use the project structure diagram by the path: `./images/c4-diagram.png` (`src/site/puml/c4-diagram.puml`).
# Key Features
   - Bulleted list highlighting the primary capabilities of the project.
# Getting Started
   - Prerequisites: List of required software and services.
   - Basic Usage: Example command to run the plugin.
   - Typical Workflow: Step-by-step outline of how to use the project artifacts.
# Resources
   - List of relevant links (platform, GitHub, Maven).
-->

# Project Layout

[![Maven Central](https://img.shields.io/maven-central/v/org.machanism.machai/project-layout.svg)](https://central.sonatype.com/artifact/org.machanism.machai/project-layout)
[![bindex](https://img.shields.io/badge/bindex-blue.svg)](https://raw.githubusercontent.com/machanism-org/project-layout/refs/heads/main/bindex.json)

## Introduction

Project Layout is a Java utility library for describing, detecting, and working with conventional project directory layouts. It offers a shared model for locating familiar folders and project modules across different technology stacks, so build tooling, scanners, generators, validation utilities, and plugins can work with repositories consistently.

Centralizing these conventions avoids duplicating filesystem rules in every tool, reduces configuration drift, and makes project-structure discovery easier to maintain and adapt. The library exposes a common API while allowing the details of a layout to depend on the project ecosystem and its metadata.

## Overview

`ProjectLayoutManager` detects layouts through service-loaded providers in priority order: Maven, Gradle, JavaScript/TypeScript, Python, and MS Access. For an existing directory with no matching provider, it uses `DefaultProjectLayout`; a nonexistent directory that no provider recognizes results in `FileNotFoundException`.

The `ProjectLayout` API provides project-root-relative source, test, and documentation roots, optional modules, project metadata, relative-path helpers, and filesystem traversal with configurable exclusions. The information available varies by implementation:

- Maven reads `pom.xml` metadata for project details, source and test paths, and modules when the project uses `pom` packaging.
- Gradle uses the Gradle Tooling API for project and child-project information, and exposes conventional `src/main`, `src/test`, and `src/site` roots. Custom source sets are not parsed.
- JavaScript/TypeScript detects `package.json` and discovers modules declared using array-form `workspaces` patterns when matching directories contain their own `package.json`.
- Python recognizes public named projects in `pyproject.toml`; projects classified as private are not selected.
- MS Access recognizes `msaccess-vcs-addin` exports containing `vcs-options.json` in the project root or an immediate child directory.
- JavaScript/TypeScript, Python, and the default layout do not infer source, test, or documentation roots. MS Access reports its detected export folder as a source path and does not infer test or documentation roots.

This shared model lets downstream tools focus on analysis, generation, documentation, validation, or indexing rather than reimplementing ecosystem-specific directory rules.

![Project Layout C4 Diagram](./images/c4-diagram.png)

The diagram is generated from the PlantUML source at `src/site/puml/c4-diagram.puml`.

## Key Features

- Common API for root-relative source, test, and documentation paths
- Layout detection through ordered, service-loaded providers with a default filesystem fallback
- Layout support for Maven, Gradle, JavaScript/TypeScript, Python, and MS Access projects
- Maven and Gradle project metadata support, plus JavaScript workspace and Maven module discovery
- Project-root-relative path utilities for consistent integration with other tools
- Recursive module traversal with a consumer-defined leaf-project processing hook
- Recursive file and directory listing with configurable exclusions
- Reusable integration for build plugins, repository scanners, code generators, documentation tooling, and validation workflows

## Getting Started

### Prerequisites

- JDK 8 or later; the library targets Java 8 bytecode
- Maven 3.x or later to build the library or resolve it as a dependency
- Access to Maven Central or another repository containing `org.machanism.machai:project-layout`
- A project directory whose structure should be detected or analyzed
- For Gradle model inspection, a usable Gradle build; Gradle Tooling API model loading may require access to a Gradle distribution and configured dependency repositories

No hosted service is needed for local project-layout detection. Network access may be required to resolve Maven dependencies or a Gradle distribution.

### Basic Usage

Project Layout is a library, not an executable Maven plugin, and does not provide a Maven goal of its own. Add it as a dependency to the Maven plugin, scanner, generator, or application that needs to inspect project structure:

```xml
<dependency>
  <groupId>org.machanism.machai</groupId>
  <artifactId>project-layout</artifactId>
  <version>1.4.3</version>
</dependency>
```

Detect a layout and consume its root-relative paths from Java:

```java
import java.io.File;
import java.io.FileNotFoundException;

import org.machanism.machai.project.ProjectLayoutManager;
import org.machanism.machai.project.layout.ProjectLayout;

File projectDirectory = new File("path/to/project");
try {
  ProjectLayout layout = ProjectLayoutManager.detectProjectLayout(projectDirectory);
  for (String root : layout.getSources()) {
    System.out.println(new File(layout.getProjectDir(), root));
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

This builds the library; it does not invoke layout detection. Call the Java API from your application or a consuming plugin's implemented goal to inspect a target repository.

### Typical Workflow

1. Add `project-layout` as a dependency to the plugin, scanner, generator, or application that needs to inspect project structure.
2. Identify the target project root directory.
3. Call `ProjectLayoutManager.detectProjectLayout(projectDirectory)` to select a supported layout, or instantiate a specific implementation when appropriate.
4. Read `getSources()`, `getTests()`, and `getDocuments()`, then resolve returned paths against `getProjectDir()`. Handle empty collections when a layout does not infer these roots.
5. Use the resolved paths to drive analysis, code generation, documentation, validation, or project indexing.
6. For recursive processing, extend `ProjectProcessor`, implement `processFolder(ProjectLayout)`, and call `scanFolder(File)`. A layout returning `null` modules is processed directly; a non-null module list is traversed recursively. An empty module list does not invoke the leaf hook.

## Resources

- Maven Central: https://central.sonatype.com/artifact/org.machanism.machai/project-layout
- Bindex Metadata: https://raw.githubusercontent.com/machanism-org/project-layout/refs/heads/main/bindex.json
- Machai Project Page: https://machai.machanism.org/project-layout
- Machai Platform: https://machai.machanism.org/
- GitHub Repository: https://github.com/machanism-org/project-layout
- Source Repository: https://github.com/machanism-org/project-layout.git
- Issue Tracker: https://github.com/machanism-org/project-layout/issues
