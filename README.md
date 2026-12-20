# Selenium TestNG Framework (Java)

A layered test automation framework with **Selenium 4, Java 17, TestNG and Maven**, using the Page Object Model, reusable business flows, ExtentReports, a retry analyzer and parallel runs. The examples test the public demo shop [saucedemo.com](https://www.saucedemo.com), so anyone can clone and run it.

## Layers
```
testng-*.xml          what runs and where (groups, parallel, browser)
tests/                scenarios, one class per area
flows/BusinessFlows   reusable journeys (login, add products, checkout)
pages/                page objects: locators only
fw/UIFoundation       waits, click, type, read, select, screenshot
fw/Driver             WebDriver per thread (local or grid, chrome or edge)
fw/BaseTest           suite hooks, report entry, cleanup
fw/ExtentFactory      HTML report
fw/RetryAnalyzer      re-run a failed test
fw/Config             config.properties with system-property and environment overrides
```

## How a test runs
`@BeforeSuite` creates the report, `@BeforeMethod` starts a browser and opens the site, the test calls flows and page objects, `@AfterMethod` logs the result (screenshot on failure) and quits the browser, `@AfterSuite` writes the report and prints totals.

## Run
```bash
mvn test                                        # smoke suite
mvn test -DsuiteXmlFile=testng-regression.xml   # regression suite
mvn test -Dheadless=true -DretryCount=2         # headless, 2 retries
```
Report: `reports/ExtentReport.html`. Failure screenshots: `screenshots/`.

Settings can be overridden with system properties or environment variables, for example `-DbaseUrl=...` or `BASE_URL`.

## Flows
`flows/BusinessFlows.java` holds reusable journeys built from page objects: `login`, `addProducts`, `removeProducts`, `openCart`, `checkoutToSummary`, `completeOrder`, `sortBy`, `logout`, `endToEndOrder`. Tests in `tests/FlowTests.java` chain them:

```
login -> addProducts -> openCart -> checkout -> finish -> assert thank-you
```

### JSON workflows
`src/test/resources/workflows/shopping.json` lists workflows as steps that name a `BusinessFlows` method (`login`, `addProducts`, `removeProducts`, `openCart`, `completeOrder`, `sortBy`, `logout`) plus one expectation (text or count of a CSS selector). `WorkflowTests` turns each entry into a test, so a new scenario is just a new JSON entry.
