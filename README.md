# Selenium Java Automation Framework

A scalable Selenium WebDriver automation framework built using **Java, Selenium WebDriver, TestNG, Maven, Page Object Model, PageFactory, WebDriverManager, Jackson and Logback**.

This project automates two web applications:

- Flight Reservation Application
- Vendor Portal Application

The framework focuses on maintainable Page Object Model design, reusable Selenium utilities, explicit waits, TestNG test orchestration, external test data, logging and handling common UI automation issues.

---

## 🚀 Tech Stack

| Technology | Purpose |
|------------|---------|
| Java 17 | Programming language |
| Selenium WebDriver 4.46.0 | Browser automation |
| TestNG 7.11.0 | Test execution and orchestration |
| Maven | Build and dependency management |
| WebDriverManager 6.1.0 | Browser driver management |
| Jackson | JSON serialization/deserialization |
| Logback | Application/test logging |
| IntelliJ IDEA | Development IDE |
| Chrome | Browser under test |

---

# 🏗️ Framework Architecture

The framework follows the **Page Object Model (POM)** with reusable abstractions for common WebDriver operations.

```text
selenium-java-automation-framework
│
├── pom.xml
│
├── src
│   │
│   ├── main
│   │   │
│   │   ├── java
│   │   │   └── com
│   │   │       └── sdet
│   │   │           │
│   │   │           ├── AbstractPage.java
│   │   │           │
│   │   │           └── pages
│   │   │               │
│   │   │               ├── flightreservation
│   │   │               │   ├── RegistrationPage
│   │   │               │   ├── RegistrationConfirmationPage
│   │   │               │   ├── FlightSearchPage
│   │   │               │   ├── FlightsSelectionPage
│   │   │               │   └── FlightConfirmationPage
│   │   │               │
│   │   │               └── vendorportal
│   │   │                   ├── LoginPage
│   │   │                   └── DashBoardPage
│   │   │
│   │   └── resources
│   │       └── logback.xml
│   │
│   └── test
│       │
│       ├── java
│       │   └── com
│       │       └── tests
│       │           │
│       │           ├── AbstractTest.java
│       │           │
│       │           ├── flightreservationtests
│       │           │
│       │           ├── vendorportaltests
│       │           │
│       │           └── util
│       │
│       └── resources
│           ├── test-data
│           │
│           └── test-suites
│
└── .gitignore
