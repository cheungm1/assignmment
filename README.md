# Jupiter Toys UI Automation (Playwright + Cucumber + Java)

This project implements automated tests for http://jupiter.cloud.planittesting.com using:
- Playwright (Java)
- Cucumber (BDD)
- Page Object Model with a Page Object Manager
- Maven and Jenkins pipeline support

## Project Structure

- `src/test/resources/features/jupiter_toys.feature` - BDD scenarios
- `src/test/java/runner/TestRunner.java` - Cucumber test runner
- `src/test/java/stepdefinitions/JupiterStepDefinitions.java` - step bindings
- `src/test/java/framework/pages/*.java` - page objects
- `src/test/java/framework/manager/PageObjectManager.java` - page object manager
- `src/test/java/framework/hooks/Hooks.java` - setup/teardown hooks

## Prerequisites

- JDK 17+
- Maven 3.9+

## Run Locally

```bash
mvn -B -DskipTests exec:java -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="install chromium"
mvn -B clean test -DbaseUrl=http://jupiter.cloud.planittesting.com -Dheadless=true
```

Run only a tag:

```bash
mvn -B test -Dcucumber.filter.tags="@contact-validation"
```
Run in debugging mode:
PWDEBUG=1 mvn -B clean test
