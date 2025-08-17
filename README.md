# Selenium BDD Zara Automation

## Project Overview
A **BDD-based Selenium Test Automation Framework** for Zara web UI testing.  
Built with **Java 21, Selenium WebDriver, Cucumber (Gherkin), JUnit 5, and Allure Reports** for maintainable tests and rich reporting.

---

## Project Structure
```
selenium-bdd-zara/
│── pom.xml                      # Maven configuration
│── cucumber.properties          # Cucumber config
│── junit-platform.properties    # JUnit platform config
│
├── src/
│   └── test/
│       ├── java/
│       │   └── com/zara/
│       │       ├── core/            # Core utilities (Driver, BasePage, Config, WebDriverFactory, TestData)
│       │       ├── elements/        # Page locators
│       │       ├── steps/           # Step implementations
│       │       ├── stepdefinition/  # Cucumber bindings
│       │       └── runner/          # JUnit5 + Cucumber runner
│       └── resources/
│           ├── features/            # Feature files (BDD scenarios)
│           ├── config.properties    # Runtime config
│           ├── log4j2.xml           # Logging config
│           └── testdata.xlsx        # Test data
│
└── target/
    ├── allure-results/              # Allure raw results (after tests)
    ├── output/                      # Product title & price files are written here
    └── surefire-reports/            # JUnit Surefire reports
```

---

## How to Run

1) **Execute tests**
```bash
mvn clean test
```

2) **Open Allure report**
```bash
allure serve target/allure-results
```
> This generates and serves the report in your browser.

---

## Reports & Outputs
- **Allure results**: `target/allure-results/` (used by `allure serve`)
- **Product title & price**: written into `target/output/` during test execution

---

## Tech Stack
- Java 21
- Selenium WebDriver
- Cucumber (BDD / Gherkin)
- JUnit 5 (JUnit Platform)
- Allure Report
- Maven

---

## Notes
- Tests follow **BDD** style for readability and maintainability.
- Logging & assertions are used to ensure clear diagnostics.
- The runner is configured to integrate Allure plugin:  
  `pretty, summary, io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm`
