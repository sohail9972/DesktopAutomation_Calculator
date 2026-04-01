# Calculator Automation

Desktop automation starter project for Windows Calculator using Maven, Cucumber, JUnit 5, and WinAppDriver.

## Project Structure

```text
Calculator/
├── .github/workflows/main.yml
├── pom.xml
├── README.md
└── src
    └── test
        ├── java/com/calc/automation
        │   ├── runners/TestRunner.java
        │   ├── stepdefinitions/CalculatorSteps.java
        │   └── utils/DriverManager.java
        └── resources
            ├── cucumber.properties
            └── features/calculator.feature
```

## Prerequisites

- Java 11 or later
- Maven 3.8 or later
- Windows machine
- WinAppDriver running on `http://127.0.0.1:4723`

## Run The Tests

```bash
mvn test
```

## CI/CD Pipeline

The GitHub Actions workflow is defined in `.github/workflows/main.yml`.

- `Build And Validate` runs on every push and pull request using `windows-latest`
- It performs `mvn -DskipTests clean verify` to make sure the project compiles cleanly
- It uploads build outputs and any generated reports as GitHub Actions artifacts
- `Desktop UI Tests` is available as a manual `workflow_dispatch` job for a `self-hosted` Windows runner

### Why the UI tests are manual

Hosted GitHub runners do not come with a ready-to-use desktop session plus WinAppDriver configuration for Calculator automation. Because of that, the workflow keeps regular CI stable and lets you trigger the real UI automation only on a machine you control.

### To run the desktop job in GitHub Actions

1. Create a Windows self-hosted GitHub Actions runner.
2. Install Java and Maven on that runner.
3. Install WinAppDriver at `C:\Program Files\Windows Application Driver\WinAppDriver.exe`.
4. Open the workflow in GitHub Actions and run it manually with `run_desktop_tests = true`.

## Notes

- The sample scenario automates the built-in Windows Calculator app.
- Regular CI validates the Maven project without launching Calculator.
- Full desktop automation is supported through the manual self-hosted workflow job.
