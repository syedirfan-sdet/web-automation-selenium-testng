# Test Plan — OrangeHRM Web Automation

## 1. Objective
Validate OrangeHRM demo login/dashboard flows with automated Web UI functional automation (Selenium + TestNG) tests, catching regressions early and giving fast, repeatable feedback on every change.

## 2. Scope
**In scope:** Login (valid, invalid, empty), dashboard landing, logout, error-message validation
**Out of scope:** production data, payment transactions with real money, performance/load testing, security penetration testing, third-party integrations beyond the demo app.

## 3. Test approach
- Page Object / screen-object pattern; tests contain assertions only, locators live in page classes.
- Data-driven where useful; independent tests (no order dependency); setup/teardown via base class/hooks.
- Smoke suite for every commit, full regression nightly / before release.
- Screenshots/logs captured on failure; HTML reports archived per run.

## 4. Test types
Web UI functional automation (Selenium + TestNG): functional positive/negative, boundary, usability of error messages, regression.

## 5. Environment
Chrome/Firefox/Edge latest, Windows/macOS/Linux, OrangeHRM public demo
- Java 17, Maven 3.9+, Git. Test data: public demo accounts only, no real customer data.

## 6. Entry / exit criteria
**Entry:** Demo site reachable, test account Admin/admin123 works, framework compiles
**Exit:** All smoke tests pass, >=95% regression pass, no open Blocker/Critical defects

## 7. Defect management
Log defects with steps, expected vs actual, screenshot/log, severity (Blocker/Critical/Major/Minor). Retest fix + regression around the fix before closure. No open Blocker/Critical at release.

## 8. Risks & mitigation
- Demo site downtime/data reset: keep tests independent, retry smoke once.
- Locator changes after demo upgrades: prefer name/placeholder/text locators, centralised in page objects.
- Flaky waits: explicit waits only, no Thread.sleep.

## 9. Deliverables
Automated suite in this repo, test execution report, defect log, this test plan.

## 10. Schedule (sample)
Day 1: setup + smoke. Day 2-3: functional coverage. Day 4: negative/boundary + stabilise flaky tests. Day 5: regression run + report.
