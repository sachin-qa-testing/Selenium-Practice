
# E-Commerce Website Automation Testing Project

## Project Overview
This project focuses on automating the testing of the SauceDemo e-commerce website using Selenium WebDriver with Java.

The project follows the Page Object Model (POM) design pattern and uses TestNG for test execution and reporting.

## Technologies Used
- Java
- Selenium WebDriver
- TestNG
- Maven
- Page Object Model (POM)
- Chrome Browser
- Git and GitHub

## Test Scenarios Covered
1. Valid Login Test
2. Invalid Login Test
3. Product Listing Verification
4. Product Price Verification
5. Add Product to Cart
6. Remove Product from Cart
7. Price Sorting Verification
8. Checkout Process
9. Blank First Name Validation
10. Logout Functionality

## Framework Structure
- base: WebDriver setup and teardown
- pages: Page Object Model classes
- tests: TestNG test classes
- screenshots: Captured screenshots
- testng.xml: Test suite configuration
- pom.xml: Maven dependencies and configuration

## Test Execution

Run all tests:

```bash
mvn clean test
```

Run a specific test class:

```bash
mvn test -Dtest=SauceProductTest
```

## Test Results
- Total Tests: 10
- Passed: 10
- Failed: 0
- Errors: 0

TestNG HTML reports are generated in the target/surefire-reports folder.

## Application Under Test
https://www.saucedemo.com/
