# Automated Testing Project for SauceDemo

## Overview

This project provides automated UI for the [SauceDemo](https://www.saucedemo.com/) e-commerce demo site and API tests for https://reqres.in/.
It covers authentication, product catalog, cart management, checkout, logout, and API user operations.

#### UI Tests: End-to-end scenarios using Selenide for browser automation.

#### API Tests: Using RestAssured.

#### Reporting: Allure for detailed reports with steps, screenshots, logs, and parameters.

#### Goals: Ensure functionality, validate edge cases, and generate traceable reports.

## Requirements Covered:

Valid/invalid authentication.
Product listing and cart operations.
Full checkout flow.
API user management (GET/POST).

Acceptance Criteria (High-Level):

All tests pass on Chrome.
Allure reports show 100% pass rate with steps and attachments.
Configurable via src/test/resources/config.properties.

## Tech Stack
- **Language**: Java 17 (configured in pom.xml)
- **Build Tool**: Maven (Surefire Plugin 3.2.5 for TestNG execution)
- **UI Framework**: Selenide 7.4.0 + Selenium Java 4.25.0 (with WebDriverManager for Chrome driver management — add dependency if needed)
- **API Framework**: RestAssured 5.3.1 (with Allure integration for request/response logs)
- **Test Runner**: TestNG 7.10.2 (with @DataProvider for parameterization)
- **Reporting**: Allure 2.29.1 (TestNG adapter + RestAssured filter; generates reports with steps, screenshots, and attachments)
- **Assertions**: AssertJ Core 3.22.0 (for fluent assertions in tests)
- **Code Generation**: Lombok 1.18.30 (for @Getter in page objects)
- **Logging**: Logback Classic 1.5.6 + SLF4J 2.0.13 (for test logs attached to Allure)
- **Data & Utils**: ConfigReader (properties), TestData (constants), JSON files for API payloads
- **Linters**: Spotless (optional; add Maven plugin to pom.xml for code formatting)

Installation & Setup

### Clone Repo:

git clone https://github.com/Leliavsky/SauceDemo.git

### Install Dependencies:

`mvn clean install`

## Run Tests:

All tests with immediate Allure report: `mvn clean test allure:serve` (cleans target, runs tests, generates report and opens in browser at http://localhost:8080)
All tests: `mvn clean test`
UI only: `mvn test -Dtest=ui.*`
API only: `mvn test -Dtest=api.ApiTest`
Specific: `mvn test -Dtest=ui.LoginTest`


View Reports:

Allure Serve: mvn allure:serve (opens http://localhost:8080)
Static Report: mvn allure:report (open allure-report/index.html)


