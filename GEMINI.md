# GEMINI.md

## Project Overview

`it-tools` is a Java 25 based Command Line Interface (CLI) and Text User Interface (TUI) application. The project leverages the **Quarkus** framework for fast startup times and low memory footprint, and the **TamboUI** toolkit (`dev.tamboui:tamboui-toolkit`, `dev.tamboui:tamboui-tui`, `dev.tamboui:tamboui-jline3-backend`) to construct its terminal-based user interface.

Based on the `Main.java` structure, the application's UI is designed to look like a Git/Project management tool, featuring a two-pane layout:
- A left sidebar (occupying 30% width) containing panels for Status, Files, Branches, and Commits.
- A main view area for displaying file contents or diffs.

## Building and Running

This project uses Maven as its build tool. It includes the Maven Wrapper (`mvnw`), so a local Maven installation is not strictly required.

**Development Mode (Live Coding):**
Quarkus provides a development mode which allows live reload of code changes.
```bash
./mvnw quarkus:dev
```

**Packaging the Application:**
To build a standard runnable jar (fast build):
```bash
./mvnw package
```
This produces `quarkus-run.jar` in `target/quarkus-app/`.
To run the packaged application:
```bash
java -jar target/quarkus-app/quarkus-run.jar
```

**Creating an Uber-Jar:**
```bash
./mvnw package -Dquarkus.package.jar.type=uber-jar
```

**Creating a Native Executable (requires GraalVM):**
For an extremely fast, standalone binary:
```bash
./mvnw package -Dnative
```
Run the resulting executable:
```bash
./target/it-tools-1.0.0-SNAPSHOT-runner
```
*(If GraalVM is not installed locally, append `-Dquarkus.native.container-build=true` to the package command to build via Docker/Podman).*

## Development Conventions

1.  **Framework:** The core of the application is built on Quarkus. Use standard Quarkus/CDI annotations (`@QuarkusMain`, dependency injection) where applicable.
2.  **UI Construction:** The user interface is built using TamboUI's fluent API (`column`, `panel`, `row`, `list`, `text`). Any new UI components or screens should follow this declarative approach. The application extends `ToolkitApp` and implements `QuarkusApplication`.
3.  **Java Version:** The project targets **Java 25**. Ensure any new code is compatible with or utilizes Java 25 features where appropriate.
4.  **Testing:** Testing relies on JUnit 5 (`quarkus-junit5`). Integration tests can be run as part of the standard Maven lifecycle (`./mvnw verify`).
