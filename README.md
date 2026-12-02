# JavaFX Graphics Editor

![Java](https://img.shields.io/badge/Java-ED8B00?logo=openjdk&logoColor=white)
![JavaFX](https://img.shields.io/badge/JavaFX-Desktop%20Application-blue)
![Maven](https://img.shields.io/badge/Maven-Build%20Tool-C71A36?logo=apachemaven)
![JUnit](https://img.shields.io/badge/JUnit-4-25A162)
![Tests](https://img.shields.io/badge/Tests-134%2F134%20Passed-brightgreen)

A JavaFX desktop application for creating and manipulating graphical objects, developed with an emphasis on object-oriented design, software architecture and unit testing.

## Project Overview

Developed as part of the Software Architecture and Design course at the University of Salerno in June 2025.

The application provides graphical editing capabilities while applying reusable design patterns to separate user interaction, graphical objects and editing operations.

## Key Features

- Creation and manipulation of graphical shapes
- Object selection and movement
- Rotation, scaling and stretching
- Horizontal and vertical mirroring
- Shape grouping
- Copy, cut and paste operations
- Border and fill color customization
- Layer ordering
- Grid management
- Zoom controls

## Software Architecture

| Component | Responsibility |
|---|---|
| `command/` | Encapsulation of editing operations |
| `newShape/` | Graphical object adapters and grouped shapes |
| `tools/` | Drawing and interaction tools |
| `functionality/` | Supporting application functionality |
| `progetto/software/gruppo8/` | Application entry point and GUI controller |
| `src/main/resources/` | FXML user interface |
| `src/test/` | Automated unit tests |

## Design Patterns

### Command Pattern

Encapsulates graphical editing operations into dedicated command classes.

### Adapter Pattern

Provides a consistent abstraction for interacting with different JavaFX graphical objects.

## Technology Stack

- Java
- JavaFX
- FXML
- Maven
- JUnit 4
- Object-oriented programming
- Software design patterns

## Build and Run

The project retains its original Maven configuration.

Requirements:

- JDK 21, as used for portfolio validation
- Apache Maven

Run the automated tests:

```bash
mvn clean test
```

Launch the desktop application:

```bash
mvn javafx:run
```

The graphical launch command has not yet been independently verified during portfolio preparation.

## Automated Testing

The original test suite was successfully executed on Windows.

| Metric | Result |
|---|---:|
| Java source files, including tests | 87 |
| Test source files | 38 |
| Tests executed | 134 |
| Tests passed | 134 |
| Failures | 0 |
| Errors | 0 |
| Skipped | 0 |
| Success rate | 100% |

These results refer to the current portfolio snapshot and are based on Maven Surefire test reports.

## Personal Contributions

This project was developed collaboratively by a four-person team.

My contributions included work on:

- Graphical user interface and FXML controllers
- Shape adapters
- Drawing and interaction tools
- Command implementations
- Application functionality
- Unit testing

The implementation and test suite reflect the combined work of the team.

## Academic Context

- University of Salerno
- MSc in Computer Engineering
- Software Architecture and Design
- June 2025

## Portfolio Scope

This repository is a curated version of the original academic project, preserving its core implementation and automated tests while excluding unnecessary development artifacts and internal collaboration material.