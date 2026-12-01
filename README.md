🛒 Swag Labs – End-to-End QA & Test Automation Project

📌 Project Overview

This repository contains the Manual Testing artifacts and Test Automation framework developed for the Swag Labs e-commerce web application as part of the Digital Egypt Pioneers Initiative (DEPI) Software Testing Track graduation project.

The project validates core e-commerce workflows across multiple user personas (standard_user, locked_out_user, problem_user, etc.) to ensure functional accuracy, UI consistency, and defect-free user journeys.

🧪 Testing Scope & Metrics

1. Manual Testing

Total Team Test Suite: 260 functional and UI test cases across Login, Inventory, Cart, and Checkout modules.

Individual Contribution:

Designed and executed 28 manual test cases covering the Login module with a 100% execution rate.

Identified, documented, and tracked 7 defects (out of 59 total team-logged defects) with full reproduction steps, severity/priority classification, and expected vs. actual results.

Artifacts Location: manual-testing/ (contains the test cases and bug reports spreadsheet).

2. Test Automation

Automated Test Cases: 47 functional test cases.

Covered Modules:

Login Module: Valid/invalid credentials, locked-out user validation, empty field error handling.

Inventory Module: Product listing verification, sorting functionality (A–Z, Z–A, Price Low–High, High–Low), product details navigation.

Cart Module: Adding/removing items, cart badge count updates, cart persistence, and checkout navigation.

🛠️ Tech Stack & Design Patterns

Programming Language: Java (OOP)

Automation Tool: Selenium WebDriver

Testing Framework: TestNG

Build & Dependency Management: Maven (pom.xml)

Design Pattern: Page Object Model (POM) with Data-Driven Testing (@DataProvider) and utility helpers.

Manual Test Management: Excel / Google Sheets

📂 Project Structure
DepiAutomationGraduationProject/
├── .idea/
├── .mvn/
├── src/
│   ├── main/
│   │   └── java/
│   │       └── utils/
│   │           ├── ConfigReader.java
│   │           ├── ScreenshotUtils.java
│   │           ├── TestConstants.java
│   │           └── WaitUtils.java
│   │
│   └── test/
│       ├── java/
│       │   ├── pages/
│       │   │   ├── BasePage.java
│       │   │   ├── CartPage.java
│       │   │   ├── InventoryPage.java
│       │   │   └── LoginPage.java
│       │   │
│       │   ├── dataProviders/
│       │   │   ├── InventoryDataProvider.java
│       │   │   └── LoginDataProvider.java
│       │   │
│       │   └── tests/
│       │       ├── BaseTest.java
│       │       ├── CartTest.java
│       │       ├── InventoryTest.java
│       │       └── LoginTest.java
│       │
│       └── resources/
│           └── config.properties
│
└── pom.xml
⚙️ Prerequisites & Setup

Prerequisites

Java Development Kit (JDK): Version 17 or higher

Apache Maven: Installed and configured in system PATH

IDE: IntelliJ IDEA or Eclipse

Browser: Google Chrome (latest version)

Installation & Running Tests

Clone the repository:

git clone https://github.com/m99mohamed11/DepiAutomationGraduationProject.git


Navigate to the project directory:

cd DepiAutomationGraduationProject


Install dependencies and run all automated tests via Maven:

mvn clean test


(Alternatively, open the project in IntelliJ IDEA/Eclipse and run your TestNG test classes or suite directly.)

👤 Author

Mohamed Ali – Junior Software Tester

LinkedIn: linkedin.com/in/mohamed2li

Email: m99mohamed11@gmail.com
