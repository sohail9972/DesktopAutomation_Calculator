# Desktop Automation Calculator

This project is my hands-on desktop automation framework built for the Windows Calculator application using Java, Maven, Cucumber, JUnit, and WinAppDriver.

I created this project to understand how desktop UI automation works in a real Windows environment, not just web automation. The idea was to build a reusable automation structure, write readable BDD-style scenarios, and cover both normal calculations and edge-case behavior in the Calculator app.

## Why I Built This Project

Most automation examples focus on web applications, but desktop automation has its own challenges:

- working with Windows-specific tools like WinAppDriver
- handling accessibility IDs and desktop UI elements
- designing reusable step definitions for non-browser applications
- validating real user actions such as clear, backspace, memory, percentage, and scientific functions

This project helped me learn how to structure a desktop automation framework from scratch and how to make it maintainable as test coverage grows.

## What This Project Covers

The framework currently automates a wide range of Calculator behaviors, including:

- basic arithmetic operations
- chained calculations
- decimal calculations
- percentage calculations
- square root and reciprocal
- clear, clear entry, and backspace behavior
- divide-by-zero and invalid-operation cases
- memory operations such as `MS`, `MR`, `M+`, and `MC`
- edge cases like long numeric input
- scientific function coverage like `log`

## Tech Stack

- Java
- Maven
- Cucumber
- JUnit 5
- WinAppDriver
- GitHub Actions

## Project Structure

```text
Calculator/
|-- .github/
|   `-- workflows/
|       `-- main.yml
|-- src/
|   `-- test/
|       |-- java/
|       |   `-- com/calc/automation/
|       |       |-- runners/
|       |       |   `-- TestRunner.java
|       |       |-- stepdefinitions/
|       |       |   `-- CalculatorSteps.java
|       |       `-- utils/
|       |           `-- DriverManager.java
|       `-- resources/
|           |-- cucumber.properties
|           `-- features/
|               `-- calculator.feature
|-- pom.xml
`-- README.md
```

## Framework Design

I kept the framework simple and modular:

- [`TestRunner.java`](d:/TransactionApplication/DEsktop_Automation_Calculator/Calculator/src/test/java/com/calc/automation/runners/TestRunner.java) is the Cucumber runner
- [`CalculatorSteps.java`](d:/TransactionApplication/DEsktop_Automation_Calculator/Calculator/src/test/java/com/calc/automation/stepdefinitions/CalculatorSteps.java) contains reusable step definitions for Calculator actions
- [`DriverManager.java`](d:/TransactionApplication/DEsktop_Automation_Calculator/Calculator/src/test/java/com/calc/automation/utils/DriverManager.java) handles WinAppDriver session creation and cleanup
- [`calculator.feature`](d:/TransactionApplication/DEsktop_Automation_Calculator/Calculator/src/test/resources/features/calculator.feature) contains business-readable test scenarios

This structure makes it easier to add more desktop scenarios later without rewriting the framework.

## What I Learned

Building this project gave me practical experience in:

- setting up a Java desktop automation framework from scratch
- integrating Cucumber with JUnit for readable BDD tests
- working with WinAppDriver session handling and Windows element locators
- writing reusable step definitions instead of hard-coded test flows
- thinking about both happy paths and edge cases in UI automation
- separating local desktop execution from CI validation in GitHub Actions

## How To Run This Project

### Prerequisites

- Java 11 or later
- Maven
- Windows OS
- WinAppDriver installed

WinAppDriver should be available here:

```powershell
C:\Program Files\Windows Application Driver\WinAppDriver.exe
```

Start WinAppDriver before running the tests:

```powershell
& "C:\Program Files\Windows Application Driver\WinAppDriver.exe"
```

Then run:

```bash
mvn test
```

## CI/CD Pipeline

This project also includes a GitHub Actions pipeline in `.github/workflows/main.yml`.

It currently supports:

- build validation on every push and pull request
- Maven dependency setup and project verification
- artifact upload for build outputs and reports
- a manual desktop UI execution flow for self-hosted Windows runners

### Why UI Tests Are Not Run On Standard GitHub Hosted Runners

Desktop automation needs a real Windows desktop environment plus WinAppDriver. Because of that, regular CI is used for build validation, while actual Calculator UI tests are better executed on a self-hosted Windows runner.

## Sample Commands

Build without running desktop tests:

```bash
mvn -DskipTests clean verify
```

Run the full Calculator automation suite:

```bash
mvn test
```

## Future Improvements

Some next improvements I may continue with in this project are:

- more scientific mode coverage
- better reporting and screenshots on failure
- external test data support
- improved locator fallback strategies for different Windows versions
- tagging smoke vs regression scenarios

## Author Note

This project reflects my effort to learn and implement desktop automation in a practical way. I wanted it to be more than a sample script, so I built it as a small framework with structured test design, CI support, and meaningful scenario coverage.
