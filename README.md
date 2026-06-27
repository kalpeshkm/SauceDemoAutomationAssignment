SauceDemo Automation Testing Framework
Project Overview

This project is a Selenium WebDriver automation framework developed for testing the SauceDemo web application.
The framework is designed using the Page Object Model (POM) design pattern and follows a modular structure to improve code readability, maintainability, and reusability.
The project automates the complete user flow starting from login, product validation, cart management, checkout process, and logout functionality. It also supports automated reporting, screenshot capture for failed test cases, external test data management using Excel, and configuration management through property files.
Application Under Test (AUT)

Website: https://www.saucedemo.com/

Tech Stack Used:

| Technology              | Purpose                  |
| ----------------------- | ------------------------ |
| Java 21                 | Programming Language     |
| Selenium WebDriver      | Browser Automation       |
| TestNG                  | Test Execution Framework |
| Maven                   | Dependency Management    |
| Page Object Model (POM) | Framework Design Pattern |
| Apache POI              | Read Excel Test Data     |
| Extent Reports          | HTML Test Reporting      |
| WebDriverManager        | Driver Management        |
| IntelliJ IDEA           | IDE                      |
| Git                     | Version Control          |

Project Structure:

SauceDemoAutomation
│
├── src
│
├── main
│   ├── java
│   │
│   ├── config
│   │      ConfigReader.java
│   │
│   ├── pages
│   │      LoginPage.java
│   │      DashboardPage.java
│   │      ProductsPage.java
│   │      CartPage.java
│   │      CheckoutPage.java
│   │      MenuPage.java
│   │
│   ├── utils
│   │      DriverFactory.java
│   │      WaitUtility.java
│   │      ScreenshotUtility.java
│   │      ExcelUtility.java
│   │      ExtentReportManager.java
│   │      TestListener.java
│   │
│   └── resources
│          config.properties
│          TestData.xlsx
│
├── test
│   └── java
│       └── tests
│             BaseTest.java
│             LoginTest.java
│             DashboardTest.java
│             CartTest.java
│             CheckoutTest.java
│             LogoutTest.java
│
├── reports
│      ExtentReport.html
│
├── screenshots
│
├── test-output
│
├── pom.xml
│
└── testng.xml

Setup Steps:

Prerequisites
Install the following software before running the project.
Java JDK 21 or later
IntelliJ IDEA
Maven
Google Chrome
Git (Optional)

How to Run Tests:

1: Run TestNG Suite

Open:- testng.xml
Right-click:- Run testng.xml

How to Genrate Reports:

Extent Report

reports/
ExtentReport.html

The report contains

Test Summary
Passed Tests
Failed Tests
Skipped Tests
Execution Time
Screenshots for Failed Tests

Test Scenarios Covered:

1. Login Module
Valid Login
Invalid Login
Empty Username
Empty Password
Empty Username and Password
Locked User
Special Character Validation
SQL Injection Validation
Long Input Validation
2. Dashboard Module
   Verify Page Title
   Verify URL
   Verify Header
   Verify Menu Button
   Verify Cart Icon
   Verify Product List
   Verify Sort Dropdown
   Verify Add to Cart Button
3. Cart Module
   Add One Product
   Add Multiple Products
   Remove Product
   Verify Cart Badge Count
   Open Cart
   Verify Cart Product
   Continue Shopping
4. Checkout Module
   Complete Checkout
   Empty First Name
   Empty Last Name
   Empty Postal Code
   Cancel Checkout
   Verify Checkout Overview
   Verify Success Message
5. Logout Module
   Logout Successfully
   Verify Login Page After Logout
   Protected URL Validation

Assumptions Made:
Google Chrome browser is installed on the test machine.
Internet connection is available during execution.
The SauceDemo application is accessible.
Valid user credentials are available in the configuration file or Excel sheet.
The application data is reset before executing the test suite.
Test cases are executed independently without depending on the result of other tests.
Required Maven dependencies are downloaded successfully.
Browser drivers are managed through WebDriverManager or the configured DriverFactory.
Screenshots are captured only when a test case fails.
Reports are generated after every execution.

Author:
Name: Kalpesh Mali
Role: QA Automation Engineer
Framework: Selenium WebDriver with Java, TestNG, Maven, Page Object Model (POM)
This README is suitable for submission as part of your automation testing assignment and covers the requested sections: project overview, technology stack, setup, execution steps, report generation, test scenarios, and assumptions.