# Web Automation — Selenium + Java + TestNG

Web UI automation for the OrangeHRM demo using Selenium WebDriver, Java 17, TestNG and Maven, with Page Object Model.

By [Syed Irfan](https://github.com/syedirfan-sdet) — Senior QA Automation Engineer / SDET.

## Coverage
- Valid login reaches Dashboard
- Invalid password shows error
- Empty credentials validation
- Logout returns to login page

## Structure
```
src/test/java/com/syedirfan/
  base/BaseTest.java        browser setup/teardown
  pages/LoginPage.java      locators + actions
  pages/DashboardPage.java
  tests/LoginTest.java      TestNG tests
  utils/ConfigReader.java
src/test/resources/config.properties
testng.xml
TEST_PLAN.md
```

## Run
Prerequisites: JDK 17+, Maven 3.9+, Chrome.
```bash
mvn test
mvn test -Dheadless=true -Dbrowser=firefox
```
Demo app: https://opensource-demo.orangehrmlive.com (Admin / admin123).
