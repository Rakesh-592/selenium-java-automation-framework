# Selenium Java Automation Framework

A practical Selenium WebDriver automation framework built with **Java, Selenium, TestNG, Maven, Page Object Model (POM), PageFactory, WebDriverManager, Jackson and Logback**.

This project was developed as part of hands-on SDET automation learning and contains automation for two web applications:

1. **Flight Reservation Application**
2. **Vendor Portal Application**

The framework focuses on maintainable Page Objects, reusable Selenium utilities, explicit waits, TestNG workflow execution, external JSON test data, logging, browser configuration and debugging of flaky UI automation.

---

## 📌 Project Repository

GitHub:

https://github.com/Rakesh-592/selenium-java-automation-framework

---

# 🧰 Tech Stack

| Technology | Purpose |
|---|---|
| Java 17 | Programming language |
| Selenium WebDriver 4.46.0 | Browser automation |
| TestNG 7.11.0 | Test execution and orchestration |
| Maven | Build and dependency management |
| WebDriverManager 6.1.0 | Browser driver management |
| Jackson 2.19.0 | JSON serialization/deserialization |
| Logback 1.5.18 | Logging and debugging |
| Chrome | Browser under test |
| IntelliJ IDEA | Development IDE |
| Git / GitHub | Version control and source management |

---

# 🏗️ Framework Architecture

The framework follows the **Page Object Model** and separates page-specific functionality from test workflow logic.

```text
selenium-java-automation-framework
│
├── pom.xml
├── README.md
├── .gitignore
│
└── src
    │
    ├── main
    │   │
    │   ├── java
    │   │   └── com
    │   │       └── sdet
    │   │           │
    │   │           ├── AbstractPage.java
    │   │           │
    │   │           ├── pages
    │   │           │   │
    │   │           │   ├── flightreservation
    │   │           │   │   ├── RegistrationPage
    │   │           │   │   ├── RegistrationConfirmationPage
    │   │           │   │   ├── FlightSearchPage
    │   │           │   │   ├── FlightsSelectionPage
    │   │           │   │   └── FlightConfirmationPage
    │   │           │   │
    │   │           │   └── vendorportal
    │   │           │       ├── LoginPage
    │   │           │       └── DashBoardPage
    │   │           │
    │   │           └── utilities
    │   │
    │   └── resources
    │       └── logback.xml
    │
    └── test
        │
        ├── java
        │   └── com
        │       └── tests
        │           ├── AbstractTest.java
        │           ├── flightreservationtests
        │           ├── vendorportaltests
        │           └── util
        │
        └── resources
            ├── test-data
            └── test-suites
```

> The exact package/file names may evolve as the framework grows; the architecture above represents the responsibilities used in the project.

---

# 🎯 Framework Goals

The main goals of this framework are:

- Automate complete business workflows
- Follow Page Object Model principles
- Avoid duplicated WebDriver code
- Centralize common browser actions
- Use explicit waits instead of unnecessary hard waits
- Keep test data separate from test logic
- Support TestNG parameterization and suites
- Support JSON-based test data
- Provide useful logging for debugging
- Make browser-driver management easier
- Identify and fix flaky Selenium interactions
- Maintain a structure that can later be integrated with CI/CD and Docker

---

# 📄 Page Object Model

Every application page is represented by a dedicated Page Object.

For example, the Flight Reservation application follows:

```text
Registration Page
        ↓
Registration Confirmation Page
        ↓
Flight Search Page
        ↓
Flights Selection Page
        ↓
Flight Confirmation Page
```

Each Page Object contains:

- Locators
- WebElements
- Page-specific actions
- Page validation
- Reusable interaction methods where required

This keeps test classes focused on **business workflows** instead of low-level Selenium implementation.

---

# 🧱 AbstractPage

Common functionality shared across Page Objects is moved into:

```text
AbstractPage.java
```

Common responsibilities include:

- WebDriver
- WebDriverWait
- PageFactory initialization
- Reusable click operations
- Explicit waits
- Element scrolling

Example:

```java
public AbstractPage(WebDriver driver) {
    this.driver = driver;
    this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    PageFactory.initElements(driver, this);
}
```

The purpose of the abstract page is code reuse.

Instead of implementing the same driver and wait logic in every page, the common functionality is inherited by all Page Objects.

---

# 🔍 Page Validation with `isAt()`

Creating an abstract page alone is not enough.

Each Page Object implements an `isAt()` method to verify that the expected page has loaded.

Example concept:

```java
@Override
public boolean isAt() {
    this.wait.until(ExpectedConditions.visibilityOf(this.firstNameInput));
    return this.cityInput.isDisplayed();
}
```

This allows the test to verify the current page before performing further actions.

---

# 🔎 Locator Strategy

The framework uses Selenium locators such as:

- `id`
- `name`
- CSS selectors
- XPath where necessary

The preferred approach is to use stable attributes such as:

```text
id
name
```

before using more complex XPath expressions.

During development, browser DevTools was also used to inspect elements and copy CSS selectors or JavaScript paths when required.

Example:

```javascript
document.querySelector("#dataTable_filter input")
```

---

# ⏳ Explicit Wait Strategy

One of the main lessons from the framework development was:

> Use proper waits for automation code.

The framework uses `WebDriverWait` and Selenium `ExpectedConditions`.

Common conditions include:

```java
ExpectedConditions.visibilityOf(element)
```

and:

```java
ExpectedConditions.elementToBeClickable(element)
```

The framework avoids relying on arbitrary `Thread.sleep()` calls for normal synchronization.

---

# 🖱️ Reusable Click Utility

UI automation initially experienced `ElementClickInterceptedException` failures.

The reusable click utility was improved to:

1. Scroll the element into view
2. Wait until the element is clickable
3. Perform the Selenium click

Example:

```java
protected void click(WebElement element) {

    ((JavascriptExecutor) driver)
            .executeScript(
                    "arguments[0].scrollIntoView({block:'center'});",
                    element);

    this.wait.until(
            ExpectedConditions.elementToBeClickable(element)
    );

    element.click();
}
```

This utility is reused across Page Objects instead of duplicating the same scrolling and waiting logic.

---

# ✈️ Flight Reservation Automation

Application:

https://d1uh9e7cu07uk.cloudfront.net/selenium-docker/reservation-app/index.html

## Business Workflow

```text
User Registration
       ↓
Registration Confirmation
       ↓
Flight Search
       ↓
Flight Selection
       ↓
Flight Confirmation
       ↓
Price Validation
```

---

## 1. User Registration

The registration test performs:

- Navigate to registration page
- Verify registration page
- Enter first name
- Enter last name
- Enter email
- Enter password
- Enter street
- Enter city
- Enter ZIP
- Register user

Example test flow:

```java
RegistrationPage registrationPage = new RegistrationPage(driver);

registrationPage.goTo(url);

Assert.assertTrue(registrationPage.isAt());

registrationPage.enterUserDetails("Tester", "sdet");
registrationPage.enterUserCredentials("sdet@mail.com", "Sdet@12345!");
registrationPage.enterAddress("Testing lane", "Test york", "450");

registrationPage.register();
```

---

# 2. Registration Confirmation

After registration:

- Validate confirmation page
- Navigate to Flight Search

TestNG dependency ensures that the confirmation test runs only after registration succeeds.

```java
@Test(dependsOnMethods = "userRegistrationTest")
public void registrationConfirmationTest() {
    ...
}
```

---

# 3. Flight Search

The Flight Search Page contains a passenger dropdown.

Selenium's `Select` wrapper class is used for dropdown interaction.

```java
Select passengers = new Select(this.passengerSelect);

passengers.selectByValue(noOfPassengers);
```

The test then searches for available flights.

---

# 4. Flight Selection

The Flight Selection Page contains:

- Departure flight options
- Arrival flight options
- Confirm Flights button

Java's `ThreadLocalRandom` is used to select a flight option randomly.

```java
int random = ThreadLocalRandom
        .current()
        .nextInt(0, departureFlightOptions.size());
```

The reusable `click()` method is used for the flight options to handle scrolling and synchronization.

---

# 5. Flight Confirmation

The final page validates:

- Confirmation page
- Final flight price

Example:

```java
Assert.assertEquals(
        flightConfirmationPage.getPrice(),
        expectedPrice
);
```

The expected price can be supplied through test data.

---

# 🏢 Vendor Portal Automation

Application:

https://d1uh9e7cu07uk.cloudfront.net/selenium-docker/vendor-app/index.html

The Vendor Portal automation covers the application login and dashboard workflow.

## Main Pages

```text
Login Page
     ↓
Dashboard Page
     ↓
Search / Data Validation
```

Test data is maintained externally so different users can be used without changing the test implementation.

Example test users used during learning/testing:

```text
sam / sam
mike / mike
john / john
```

> These are test credentials for the practice application and should not be confused with real production credentials.

---

# 🧪 TestNG

TestNG is used as the primary test execution framework.

The framework uses:

- `@BeforeTest`
- `@AfterTest`
- `@Test`
- `dependsOnMethods`
- `@Parameters`
- TestNG XML suites
- Data-driven test execution

TestNG supports workflow-oriented automation, where individual test methods represent steps in a larger business process.

Example:

```java
@Test
public void userRegistrationTest() {
    ...
}

@Test(dependsOnMethods = "userRegistrationTest")
public void registrationConfirmationTest() {
    ...
}

@Test(dependsOnMethods = "registrationConfirmationTest")
public void flightSearchTest() {
    ...
}
```

This creates the required execution sequence.

---

# 🗂️ TestNG XML Suites

TestNG suite files are maintained under:

```text
src/test/resources/test-suites
```

The Flight Reservation suite can contain parameters such as:

```xml
<parameter name="noOfPassengers" value="1"/>
<parameter name="expectedPrice" value="$584 USD"/>
```

This allows the same test workflow to execute with different values.

---

# 🧪 Test Data Management

The framework evolved from simple TestNG parameterization toward external JSON-based test data.

## Why JSON?

When a test requires only a few parameters, TestNG XML parameters can be convenient.

However, when the number of parameters becomes large, maintaining many XML parameters becomes difficult.

JSON provides:

- Better organization
- Easier maintenance
- Reusable test data
- Cleaner test classes
- Better support for multiple test-data objects

---

# 📦 Jackson

Jackson is used to convert JSON test data into Java objects.

The project uses Jackson for JSON deserialization.

Conceptually:

```text
JSON
 ↓
Jackson
 ↓
Java Model
 ↓
Test
```

This separates test data from automation logic.

---

# ☕ Java Records

Java Records were explored as a convenient way to model test data.

Instead of manually creating getters/setters for immutable data models, Java Records can provide a compact representation of the model.

---

# 📚 Resource Loading

Test resources should be accessed through the **classpath** rather than relying on developer-specific absolute paths.

The framework uses a resource-loading utility that:

1. Checks the classpath
2. Loads the resource if available
3. Falls back to the filesystem when required

This makes resource handling more portable when the project is shared with other developers or executed through Maven.

---

# 📝 Logback

Logback is used for debugging and test execution logging.

Configuration:

```text
src/main/resources/logback.xml
```

Logging is useful when:

- Debugging failed tests
- Running multiple test classes
- Investigating flaky tests
- Running tests from the command line
- Understanding execution flow

The project also uses logger configuration to keep unnecessary framework messages out of the normal test output.

---

# 🌐 ChromeOptions

Chrome is configured through `ChromeOptions`.

The automation environment disables Chrome password-manager/password-leak-detection functionality to prevent Chrome's native password-breach UI from interfering with automated tests.

Important distinction:

> The Chrome password-breach popup is not a JavaScript alert and not a DOM element.

Therefore it cannot be reliably handled using:

```java
driver.switchTo().alert();
```

Instead, browser configuration is used to prevent the popup from interfering with the automation.

---

# 🐛 Flaky Test Debugging

During development, the Flight Reservation workflow experienced several `ElementClickInterceptedException` failures.

Examples included:

- Registration button
- Search Flights button
- Confirm Flights button
- Arrival flight option

The root cause was related to UI positioning, viewport visibility and interaction timing.

The framework was improved using:

```text
Explicit Waits
       +
Visibility Checks
       +
Element Clickability Checks
       +
scrollIntoView()
       +
Reusable Click Utility
```

The flight selection code was also changed from direct:

```java
element.click();
```

to the reusable:

```java
click(element);
```

This made the workflow significantly more stable.

---

# 🖥️ Browser Viewport

The browser window was configured with a consistent/maximized viewport so that lower-page elements were properly visible during execution.

This helped prevent failures where a button was present in the DOM but not positioned correctly for a real browser click.

---

# ⚠️ Chrome / Selenium CDP Warning

When Chrome is newer than the CDP implementation bundled with the Selenium version, Selenium can print a message such as:

```text
Unable to find an exact match for CDP version
```

This does not necessarily prevent normal WebDriver automation from working.

The project uses standard Selenium WebDriver interactions and does not depend on custom CDP commands.

For the current environment, the known CDP compatibility message can be suppressed at the logger level when desired without hiding actual Selenium test failures.

---

# 🌐 Browser Driver Management

WebDriverManager automatically manages the ChromeDriver executable.

Example:

```java
WebDriverManager.chromedriver().setup();
```

This removes the need to manually download and configure the browser driver executable.

---

# 📦 Maven

Maven is used for:

- Dependency management
- Compilation
- Test execution
- Resource processing
- Build lifecycle management

Clean compilation:

```bash
mvn clean compile
```

Run tests:

```bash
mvn clean test
```

---

# 🔄 Framework Execution Flow

The overall framework execution can be represented as:

```text
             ┌─────────────────────┐
             │      TestNG         │
             └──────────┬──────────┘
                        │
                        ▼
             ┌─────────────────────┐
             │    Test Classes     │
             └──────────┬──────────┘
                        │
                        ▼
             ┌─────────────────────┐
             │    Page Objects     │
             └──────────┬──────────┘
                        │
                        ▼
             ┌─────────────────────┐
             │   AbstractPage      │
             │ Driver / Waits /    │
             │ Reusable Utilities  │
             └──────────┬──────────┘
                        │
                        ▼
             ┌─────────────────────┐
             │   Selenium WebDriver│
             └──────────┬──────────┘
                        │
                        ▼
             ┌─────────────────────┐
             │      Chrome         │
             └─────────────────────┘
```

---

# 📊 Test Results

## Flight Reservation

Final successful workflow:

```text
Registration
       ↓
Registration Confirmation
       ↓
Flight Search
       ↓
Flight Selection
       ↓
Flight Confirmation
```

Result:

```text
5 Tests
5 Passed
0 Failed
0 Skipped
```

---

## Vendor Portal

Result from the completed automation suite:

```text
9 Tests
9 Passed
0 Failed
0 Skipped
```

---

# 📋 Project Development Journey

The framework was built incrementally.

### Phase 1 — Framework Setup

- Created Maven project
- Configured Selenium
- Configured TestNG
- Configured WebDriverManager
- Created Page Object structure
- Created `AbstractPage`
- Added PageFactory

### Phase 2 — Flight Reservation

- Modeled registration page
- Modeled confirmation page
- Modeled flight search page
- Modeled flight selection page
- Modeled flight confirmation page
- Added TestNG workflow dependencies
- Added passenger and price parameterization

### Phase 3 — Framework Improvements

- Added explicit waits
- Added reusable click utility
- Added page validation with `isAt()`
- Added Logback
- Added resource loading
- Added JSON test data
- Added Jackson models/utilities

### Phase 4 — Vendor Portal

- Created Login Page
- Created Dashboard Page
- Added test users
- Added external test data
- Created Vendor Portal Test Suite

### Phase 5 — Debugging and Stability

- Investigated `ElementClickInterceptedException`
- Fixed viewport issues
- Improved scrolling
- Improved click synchronization
- Reused common click logic
- Handled Chrome password-breach UI
- Cleaned unnecessary Selenium CDP logging

### Phase 6 — Version Control

- Added `.gitignore`
- Initialized Git from IntelliJ IDEA
- Created GitHub repository
- Pushed framework source code to GitHub

---

# 🧠 Key Learnings

This project provided practical experience with:

### Selenium

- WebDriver
- WebElement
- Locators
- CSS selectors
- XPath
- PageFactory
- Select
- JavaScriptExecutor
- Explicit waits
- Browser options
- WebDriverManager

### TestNG

- Test annotations
- Test dependencies
- Test parameters
- XML suites
- Data-driven testing
- Workflow-oriented tests
- Test reporting

### Java

- Object-oriented programming
- Abstract classes
- Inheritance
- Java Records
- Generics
- `ThreadLocalRandom`
- Collections

### Test Data

- JSON
- Jackson
- Java model classes
- Resource loading
- Classpath-based resources

### Framework Design

- Page Object Model
- Abstraction
- Reusable utilities
- Separation of test data and test logic
- Maintainable package structure

### Debugging

- ElementClickInterceptedException
- Browser viewport issues
- Synchronization problems
- Native browser popups
- Selenium CDP compatibility warnings
- Logging

---

# 🐳 CI/CD and Docker Architecture — Future Extension

The broader automation architecture being learned alongside this project is:

```text
Automation Framework
        ↓
      GitHub
        ↓
      Jenkins
        ↓
      Docker
        ↓
    Docker Hub
        ↓
   AWS / Cloud
        ↓
 Automated Test Execution
```

## Jenkins

Jenkins can be used to automate repetitive tasks such as:

- Building the project
- Running automated tests
- Generating test results
- Triggering automation from source-control changes

## Docker

Docker can solve environment/dependency consistency problems by packaging the required execution environment into containers.

Important Docker concepts learned:

| Docker Concept | Purpose |
|---|---|
| Dockerfile | Infrastructure as Code definition |
| Image | Packaged/snapshot version used to create containers |
| Container | Running instance created from an image |
| Docker Hub | Image repository |
| Volume | Share files between host and container |
| Network | Allow containers to communicate |

### Common Docker Commands

```bash
docker pull <image>
docker run <image>
docker run -it <image>
docker run -d <image>
docker ps -a
docker images
docker stop <container>
docker rm <container>
docker system prune -a
docker network create <network>
```

### Port Mapping

```bash
docker run -p 8050:80 nginx
```

Format:

```text
host-port:container-port
```

### Volume Mapping

```bash
docker run -v <host-path>:<container-path> <image>
```

Docker was also explored for:

- Linux containers
- Windows containers
- Alpine
- Ubuntu
- BusyBox
- Container networking
- Image creation
- Docker Hub

> Jenkins, Docker, Docker Hub and AWS are part of the planned/learning CI/CD extension of this framework. The current repository primarily contains the Java/Selenium/TestNG automation framework.

---

# ☁️ Cloud Execution — Future Extension

The planned future architecture is to run containerized automation on cloud infrastructure.

```text
GitHub
   ↓
Jenkins
   ↓
Docker
   ↓
Docker Hub
   ↓
AWS
   ↓
Docker-based Selenium execution
```

This can eventually provide scalable and environment-independent test execution.

---

# 📚 Learning Resources

The framework was developed while studying Selenium automation and Docker concepts.

### Selenium Docker / Automation Framework Reference

https://github.com/vinsguru/selenium-docker

### Automation Framework Dependencies Reference

https://github.com/vinsguru/selenium-docker/blob/master/03-automation-framework/dependencies.md

### Logback Reference Used During Learning

https://github.com/vinsguru/selenium-docker/blob/master/03-automation-framework/selenium-docker/src/main/resources/logback.xml

---

# 🔮 Future Improvements

Planned improvements include:

- [ ] Jenkins CI/CD integration
- [ ] Dockerized test execution
- [ ] Selenium Grid
- [ ] Parallel test execution
- [ ] Docker Hub image publishing
- [ ] AWS/cloud execution
- [ ] Screenshot capture on failure
- [ ] HTML test reporting
- [ ] Retry mechanism for controlled flaky tests
- [ ] Environment-specific configuration
- [ ] Secure credential management
- [ ] Generic reusable JSON test-data framework
- [ ] More comprehensive data-driven execution

---

# 🔐 Security

This repository is intended for demonstration and learning purposes.

Do not commit:

- Real passwords
- API keys
- Access tokens
- Production credentials
- Company secrets
- Environment-specific secrets

Use dummy test credentials or environment variables for sensitive configuration.

---

# 📁 Recommended Git Hygiene

The following should not be committed:

```text
.idea/
target/
*.iml
*.log
.env
```

The project includes a `.gitignore` to prevent unnecessary IDE/build files from being version controlled.

---

# ▶️ Quick Start

## 1. Clone

```bash
git clone https://github.com/Rakesh-592/selenium-java-automation-framework.git
```

## 2. Open the project

Open the cloned project in IntelliJ IDEA.

## 3. Reload Maven

Allow IntelliJ to download the required Maven dependencies.

## 4. Verify Java

The project uses Java 17.

```bash
java -version
```

## 5. Compile

```bash
mvn clean compile
```

## 6. Execute Tests

```bash
mvn clean test
```

---

# 👨‍💻 Author

## Rakesh Sai

SDET / QA Automation Engineer

GitHub:

https://github.com/Rakesh-592

---

# ⭐ Project Summary

This project demonstrates the development of a Selenium Java automation framework from the ground up, including:

```text
Java
  ↓
Selenium WebDriver
  ↓
Page Object Model
  ↓
PageFactory
  ↓
Reusable Utilities
  ↓
Explicit Waits
  ↓
TestNG
  ↓
External JSON Test Data
  ↓
Jackson
  ↓
Logback
  ↓
Maven
  ↓
Git / GitHub
  ↓
Future: Jenkins + Docker + AWS
```

The primary objective is to build an automation framework that is **maintainable, reusable, debuggable and scalable** while applying practical SDET automation principles.
