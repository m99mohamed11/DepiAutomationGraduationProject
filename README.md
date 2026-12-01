🛒 Swag Labs – End-to-End QA & Test Automation Project
📌 Project Overview
This repository contains the Manual Testing artifacts and Test Automation framework developed for the Swag Labs e-commerce web application as part of the Digital Egypt Pioneers Initiative (DEPI) Software Testing Track graduation project.

The project validates core e-commerce workflows across multiple user personas (standard_user, locked_out_user, problem_user, etc.) to ensure functional accuracy, UI consistency, and defect-free user journeys.

🧪 Testing Scope & Metrics
Manual Testing
Total Team Test Suite: 260 functional and UI test cases across Login, Inventory, Cart, and Checkout modules.
Individual Contribution:
Designed and executed 28 manual test cases covering the Login module with a 100% execution rate.
Identified, documented, and tracked 7 defects (out of 59 total team-logged defects) with full reproduction steps, severity/priority classification, and expected vs. actual results.
Artifacts Location: manual-testing/ (contains test cases and bug reports spreadsheets).
Test Automation
Automated Test Cases: 47 functional test cases.
Covered Modules
Login Module

Valid and invalid credentials
Locked-out user validation
Empty field error handling
Inventory Module

Product listing verification
Sorting functionality (A–Z, Z–A, Price Low–High, High–Low)
Product details navigation
Cart Module

Adding and removing items
Cart badge count updates
Cart persistence validation
Checkout navigation
🛠️ Tech Stack & Design Patterns
Category	Technology
Programming Language	Java (OOP)
Automation Tool	Selenium WebDriver
Testing Framework	TestNG
Build Tool	Maven
Design Pattern	Page Object Model (POM)
Test Design	Data-Driven Testing (@DataProvider)
Manual Testing	Excel / Google Sheets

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
Java Development Kit (JDK) 17 or higher
Apache Maven
IntelliJ IDEA or Eclipse
Google Chrome (latest version)
🚀 Installation & Running Tests
Clone the Repository
git clone https://github.com/m99mohamed11/DepiAutomationGraduationProject.git
Navigate to the Project Directory
cd DepiAutomationGraduationProject
Run All Automated Tests
mvn clean test
You can also open the project in IntelliJ IDEA or Eclipse and run the TestNG test classes or suite directly.

✅ Framework Features
Page Object Model (POM)
Data-Driven Testing using TestNG DataProviders
Reusable utility classes
Explicit Wait implementation
Centralized test configuration
Screenshot support for debugging and reporting
Maven-based dependency management
👤 Author
Mohamed Ali
Junior Software Tester

LinkedIn: https://linkedin.com/in/mohamed2li
GitHub: https://github.com/m99mohamed11
📄 License
This project was developed for educational and portfolio purposes as part of the Digital Egypt Pioneers Initiative (DEPI).
