# MakeMyTrip Flight Search Automation Framework

This is a comprehensive test automation framework for the **MakeMyTrip** travel website, built using **Java, Selenium, TestNG, and Maven**. It strictly follows the **Page Object Model (POM)** design pattern to ensure high maintainability and code reusability.

## 🚀 Automated Flow

The framework automates a complete flight search scenario and includes advanced browser control features:

1.  **Navigation:** Launch the browser and navigate to the MakeMyTrip application.
2.  **Input:** Enter the **Source** and **Destination** cities.
3.  **Date Selection:** Select a departure date for the **next calendar month**.
4.  **Search Click:** Click the "Search" button to find flights.
5.  **Data Extraction:** **(Intended)** Identify and print the details of the cheapest and second-cheapest flights from the results page.
6.  **Browser Control:** Open a **new browser tab** within the same session, switch focus to it, and navigate to **Google.com**.
7.  **Additional Scenario:** Demonstrates the use of TestNG **prioritization** to run tests in a defined sequence.

## ⚠️ Project Status & Key Limitation

This project successfully implements the end-to-end automation flow for the input phase, showcasing robust error handling (using JavaScript Executor for clicks) and advanced Selenium features (new tabs, explicit waits).

**Crucial Limitation:** Due to an issue with the MakeMyTrip website's search backend during development, the flight search page **fails to load results after clicking the Search button**. Therefore, the framework successfully executes all steps up to the search click, but the subsequent steps for data extraction (identifying the cheapest flights) are designed but cannot be fully verified in the current environment.

## ✅ Technology Stack & Design

* **Language:** Java
* **Automation:** Selenium WebDriver
* **Testing:** TestNG (for test execution and prioritization)
* **Build Tool:** Maven
* **Design:** Strict **Page Object Model (POM)** structure.
* **Stability:** Utilizes **Explicit Waits (`WebDriverWait`)** and **JavaScript Executors** to reliably handle dynamic content and click interception issues.

---

## 📂 Project Structure

This structure reflects the two primary classes used for POM and test execution.

/printflighttickets
├── src/main/java
│   ├── BookFlightTickets.printflighttickets
│   │   └── App.java
│   ├── com.printflighttck.tests
│   │   └── TestCases.java
│   └── com.printflighttkt.pom
│       └── HomePage.java
│
├── src/test/java
│   └── BookFlightTickets.printflighttickets
│       └── AppTest.java
│
├── JRE System Library [JavaSE-17]
├── Maven Dependencies
├── TestNG
├── src
├── target
├── test-output
└── pom.xml

## 🛠️ Setup and Installation

1.  **Prerequisites:**
    * Java JDK (version 11 or higher)
    * Apache Maven
    * Google Chrome browser

2.  **Install Dependencies:**
    Run `mvn clean install` in the project root to download Selenium, TestNG, and other dependencies specified in `pom.xml`.

---

## ▶️ How to Run Tests

The tests are configured with prioritization to ensure logical flow.

1.  **Run the Test Suite:**
    Use your IDE (IntelliJ/Eclipse) to right-click on `TestCases.java` and select **"Run As"** > **"TestNG Test"**.

2.  **Sequence of Execution:**
    * `@Test(priority = 1)`: Performs the flight search inputs and clicks the Search button.
    * `@Test(priority = 2)`: Executes the advanced browser control (opening Google in a new tab) within the same session.
