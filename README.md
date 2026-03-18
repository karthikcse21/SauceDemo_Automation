# SauceDemo E-Commerce Test Automation Framework

![Java](https://img.shields.io/badge/Java-17-orange)
![Selenium](https://img.shields.io/badge/Selenium-4.18.1-green)
![Cucumber](https://img.shields.io/badge/Cucumber-7.15.0-brightgreen)
![Maven](https://img.shields.io/badge/Maven-3.x-red)
![License](https://img.shields.io/badge/License-MIT-blue)

A BDD (Behavior-Driven Development) test automation framework built with **Java**, **Selenium WebDriver** and **Cucumber** for the [SauceDemo](https://www.saucedemo.com/) e-commerce application.

---

## 📌 Table of Contents
- [Tech Stack](#tech-stack)
- [Project Structure](#project-structure)
- [Test Scenarios](#test-scenarios)
- [Prerequisites](#prerequisites)
- [How to Run](#how-to-run)
- [Reports](#reports)
- [Key Features](#key-features)
- [Author](#author)

---

## 🛠️ Tech Stack

| Tool | Version | Purpose |
|------|---------|---------|
| Java | 17 | Core programming language |
| Selenium WebDriver | 4.18.1 | Browser automation |
| Cucumber | 7.15.0 | BDD framework |
| JUnit 4 | 4.13.2 | Test runner |
| ExtentReports | 5.1.1 | HTML test reporting |
| Allure Reports | 2.24.0 | Advanced test reporting |
| Maven | 3.x | Build and dependency management |

---

## 📁 Project Structure

```
src/test/java/
├── Feature/
│   ├── 01_login.feature            # Login scenarios (valid + invalid)
│   ├── 02_inventory.feature        # Add to cart scenarios
│   ├── 03_remove_from_cart.feature # Remove from cart scenarios
│   └── 04_logout.feature           # Logout scenarios
│
├── com/
│   ├── pages/
│   │   ├── LoginPage.java          # Page Object - Login
│   │   ├── InventoryPage.java      # Page Object - Inventory
│   │   └── LogoutPage.java         # Page Object - Logout
│   ├── runner/
│   │   └── TestRunner.java         # Cucumber test entry point
│   ├── stepdefinitions/
│   │   ├── LoginSteps.java         # Step definitions - Login
│   │   ├── InventorySteps.java     # Step definitions - Inventory
│   │   ├── RemoveFromCartSteps.java# Step definitions - Remove cart
│   │   └── LogoutSteps.java        # Step definitions - Logout
│   └── utils/
│       └── LoggerUtil.java         # Centralized logging
│
├── factory/
│   └── DriverFactory.java          # WebDriver management (ThreadLocal)
│
└── hooks/
    └── Hooks.java                  # Before/After hooks + screenshot on failure

src/test/resources/
├── allure.properties               # Allure report config
├── extent.properties               # ExtentReport config
└── spark-config.xml                # ExtentReport theme config
```

---

## ✅ Test Scenarios Covered

| Feature | Scenario | Tag |
|---------|----------|-----|
| Login | Valid credentials login | @login |
| Login | Invalid credentials error message | @login |
| Login | Locked out user error message | @login |
| Inventory | Add product to cart | @inventory |
| Inventory | Verify product count on page | @inventory |
| Remove Cart | Remove product from cart | @removecart |
| Logout | Successful logout | @logout |

---

## ⚙️ Prerequisites

- Java 17+
- Maven 3.6+
- Google Chrome (latest)
- ChromeDriver (auto-managed via Selenium Manager)

---

## ▶️ How to Run

### Run all tests
```bash
mvn clean test
```

### Run by tag
```bash
mvn clean test -Dcucumber.filter.tags="@login"
mvn clean test -Dcucumber.filter.tags="@inventory"
mvn clean test -Dcucumber.filter.tags="@logout"
mvn clean test -Dcucumber.filter.tags="@login or @loggedin"
```

---

## 📊 Reports

### ExtentReport (HTML)
After test run, open:
```
target/ExtentReport/ExtentReport.html
```

### Allure Report
Generate and open:
```bash
mvn allure:report
mvn allure:serve
```

### Cucumber HTML Report
```
target/cucumber-reports/cucumber.html
```

---

## 🌟 Key Features

- **Page Object Model (POM)** — All locators and actions encapsulated in Page classes
- **ThreadLocal WebDriver** — Thread-safe driver management for parallel execution
- **Explicit Waits** — WebDriverWait used throughout, no Thread.sleep()
- **Screenshot on Failure** — Auto-captured and attached to both Extent and Allure reports
- **Hook Ordering** — @Before(order=0) launches browser, @Before(order=1) performs pre-login
- **BDD Feature Files** — Clean Gherkin syntax with positive and negative scenarios

---

## 👨‍💻 Author

**Karthik Muruganandham**
8 Years of Software Testing Experience | Automation Specialist

[![LinkedIn](https://img.shields.io/badge/LinkedIn-Connect-blue)](https://www.linkedin.com/in/karthikmuruganandham)
