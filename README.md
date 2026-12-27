# Online Book Store – QA Internship Assignments

**Name:** Abdul Rafay  
**Student ID:** 23sp-098-cs

## Assignment 1 – Requirement Analysis

QA internship assignment covering requirement analysis for an Online Book Store, including functional and non-functional requirements, user stories, Gherkin acceptance criteria, requirement traceability, and sprint planning.

- [Download Word Report](Docs/Online_Book_Store_Requirement_Analysis%20report%20Intern.docx)

## Assignment 2 – Test Plan and Test Cases

A high-level test plan and manual test cases for the Online Book Store, based on the requirements from Assignment 1 (FR-01 to FR-12, NFR-01 to NFR-06). Test cases are managed and executed in Testworthy.

| Deliverable | File |
|---|---|
| High-level test plan (Word) | [Assignment-2/Docs/Online_Book_Store_Test_Plan.docx](Assignment-2/Docs/Online_Book_Store_Test_Plan.docx) |
| Test cases (master list, CSV) | [Assignment-2/Test-Cases/Online_Book_Store_Test_Cases.csv](Assignment-2/Test-Cases/Online_Book_Store_Test_Cases.csv) |
| Test cases in Testworthy import format (CSV) | [Assignment-2/Test-Cases/Testworthy_Import.csv](Assignment-2/Test-Cases/Testworthy_Import.csv) |
| Test execution report (PDF from Testworthy) | [Assignment-2/Testworthy-Exports/Test_Execution_Report.pdf](Assignment-2/Testworthy-Exports/Test_Execution_Report.pdf) |
| Exported test cases with status (CSV) | [Assignment-2/Testworthy-Exports/Test_Cases_Export.csv](Assignment-2/Testworthy-Exports/Test_Cases_Export.csv) |
| Run results as exported by Testworthy (JSON) | [Assignment-2/Testworthy-Exports/test-run-2034-results.json](Assignment-2/Testworthy-Exports/test-run-2034-results.json) |
| Testworthy steps followed | [Assignment-2/Testworthy-Guide.md](Assignment-2/Testworthy-Guide.md) |
| Course certificate: Test Case Management With Testworthy | [Assignment-2/Certificate/Testworthy_Certificate_Abdul_Rafay.png](Assignment-2/Certificate/Testworthy_Certificate_Abdul_Rafay.png) |

### Certificate

10Pearls University course **Test Case Management With Testworthy**, completed on 18 December 2026 (Certificate No. RW57341-BC6CVXQI).

![Test Case Management With Testworthy certificate](Assignment-2/Certificate/Testworthy_Certificate_Abdul_Rafay.png)

### Test case summary

- 63 test cases in 12 suites, covering every functional requirement and all six non-functional requirements
- Test type: 9 Smoke, 31 Regression, 23 Negative
- Automation candidates: 52 of 63
- Priority: 31 High, 27 Medium, 5 Low
- Each case has ID, scenario, requirement and acceptance criteria IDs, preconditions, test data, steps, expected result, priority, test type, automation flag and status

### Test execution (simulated)

No live application was provided, so the run **Release 1 – Functional Run (Simulated)** in Testworthy records realistic simulated outcomes, clearly labelled as such:

- **48 Passed, 7 Failed, 8 Blocked** of 63 (pass rate 76.2 %)
- 7 defects (BUG-001 to BUG-007, one Critical: double payment on double click)
- 8 cases blocked by missing environment access (back office, payment sandbox, load test, database, monitoring)

Details: [Assignment-2/Testworthy-Exports/README.md](Assignment-2/Testworthy-Exports/README.md)

## Assignment 3 – Bug Reporting

Exploratory testing of the sample buggy websites from the brief. Each bug is written in a standard bug report format, and the release notes summarise the results.

| Deliverable | File |
|---|---|
| Bug reports and release notes (Excel) | [Assignment-3/Bug_Report_and_Release_Notes.xlsx](Assignment-3/Bug_Report_and_Release_Notes.xlsx) |

The workbook has three sheets:

- **Bug Reports**: 32 bugs (BUG-001 to BUG-032). Each one has Bug ID, website, module, bug type, title, description, steps to reproduce, expected result, actual result, severity, priority, environment and status.
- **Release Notes**: total bugs, counts by severity, priority, website and bug type (formulas that read the Bug Reports sheet), high-severity issues, major functional problems and overall quality observations.
- **Severity & Priority Guide**: what each severity and priority level means.

### Summary

| Website | Bugs |
|---|---|
| Buggy Cars Rating (buggy.justtestit.org) | 15 |
| TutorialsNinja Demo (tutorialsninja.com/demo) | 9 |
| ParaBank (parabank.parasoft.com) | 8 |
| **Total** | **32** |

- Severity: 1 Critical, 2 High, 15 Medium, 14 Low
- Most serious: ParaBank's Admin Page opens without login and shows database Initialize/Clean controls (BUG-025). All seven service links on the ParaBank home page open raw XML files (BUG-026, BUG-027).
- Major functional problems: invalid or out-of-stock quantities get a "Success" cart message (TutorialsNinja), products in the wrong category, and pagination/sorting errors on the Buggy Cars Rating list.
- Not tested: features that need a login or an account, and demo.opencart.com and OrangeHRM (a bot-check page and a login page). Tested on 17-Dec-2026.

## Assignment 4 – API Testing (Postman + JMeter)

API testing of the JSONPlaceholder `posts` API. Postman is used for the functional tests and Apache JMeter for a basic load test. How to run everything: [Assignment-4/README.md](Assignment-4/README.md)

| Deliverable | File |
|---|---|
| Postman collection (JSON) | [Assignment-4/Postman/JSONPlaceholder_API_Tests.postman_collection.json](Assignment-4/Postman/JSONPlaceholder_API_Tests.postman_collection.json) |
| Postman environment | [Assignment-4/Postman/JSONPlaceholder.postman_environment.json](Assignment-4/Postman/JSONPlaceholder.postman_environment.json) |
| JMeter test plan (.jmx) | [Assignment-4/JMeter/JSONPlaceholder_Load_Test.jmx](Assignment-4/JMeter/JSONPlaceholder_Load_Test.jmx) |
| JMeter results and reports | [Assignment-4/JMeter-Results/](Assignment-4/JMeter-Results/) |
| Screenshots | [Assignment-4/Screenshots/](Assignment-4/Screenshots/) |
| README (how to run the tests) | [Assignment-4/README.md](Assignment-4/README.md) |
| Course certificate: Introduction to API Testing with Postman | [Assignment-4/Certificate/Postman_API_Testing_Certificate_Abdul_Rafay.png](Assignment-4/Certificate/Postman_API_Testing_Certificate_Abdul_Rafay.png) |
| Course certificate: API Testing and Basic Overview of JMeter | [Assignment-4/Certificate/JMeter_API_Testing_Certificate_Abdul_Rafay.png](Assignment-4/Certificate/JMeter_API_Testing_Certificate_Abdul_Rafay.png) |

- **Postman:** 7 requests (GET, POST, PUT, DELETE) and 39 automated assertions for status code, response time, response structure and field values. All passed.
- **JMeter:** 10 users, 5 s ramp-up, 5 loops, 100 requests. Average response time 45 ms, throughput 21 requests/s, error rate 0%.

## Assignment 5 – Playwright Automation (Daraz.pk)

UI tests for Daraz.pk using Playwright and the Page Object Model: search, brand and price filters, product count, product details and free shipping check. How to run: [Assignment-5/README.md](Assignment-5/README.md)

| Deliverable | File |
|---|---|
| Test scripts | [Assignment-5/tests/](Assignment-5/tests/) |
| Page objects | [Assignment-5/pages/](Assignment-5/pages/) |
| Configuration | [Assignment-5/playwright.config.js](Assignment-5/playwright.config.js) |
| Test report (HTML) | [Assignment-5/Test-Report/index.html](Assignment-5/Test-Report/index.html) |
| README (how to run the tests) | [Assignment-5/README.md](Assignment-5/README.md) |

## Assignment 6 – Cypress Automation (SauceDemo)

UI tests for SauceDemo using Cypress, the Page Object Model and custom commands: login failure, login success, homepage and product navigation. 18 tests, all passed. How to run: [Assignment-6/README.md](Assignment-6/README.md)

| Deliverable | File |
|---|---|
| Test scripts | [Assignment-6/cypress/e2e/](Assignment-6/cypress/e2e/) |
| Page objects | [Assignment-6/cypress/pages/](Assignment-6/cypress/pages/) |
| Custom commands | [Assignment-6/cypress/support/commands.js](Assignment-6/cypress/support/commands.js) |
| Configuration | [Assignment-6/cypress.config.js](Assignment-6/cypress.config.js) |
| Test result (screenshot) | [Assignment-6/Screenshots/Cypress_Test_Results.png](Assignment-6/Screenshots/Cypress_Test_Results.png) |
| README (how to run the tests) | [Assignment-6/README.md](Assignment-6/README.md) |

## Assignment 7 – Selenium Automation (SauceDemo)

UI tests for SauceDemo using Java, Selenium WebDriver, TestNG and Maven with the Page Object Model: login failure, login success, homepage and product navigation. 20 tests, all passed. How to run: [Assignment-7/README.md](Assignment-7/README.md)

| Deliverable | File |
|---|---|
| Test scripts | [Assignment-7/src/test/java/com/saucedemo/tests/](Assignment-7/src/test/java/com/saucedemo/tests/) |
| Page objects | [Assignment-7/src/main/java/com/saucedemo/pages/](Assignment-7/src/main/java/com/saucedemo/pages/) |
| Reusable commands | [Assignment-7/src/main/java/com/saucedemo/utils/ElementActions.java](Assignment-7/src/main/java/com/saucedemo/utils/ElementActions.java) |
| Configuration | [Assignment-7/pom.xml](Assignment-7/pom.xml), [Assignment-7/testng.xml](Assignment-7/testng.xml) |
| Test report (HTML) | [Assignment-7/Test-Report/index.html](Assignment-7/Test-Report/index.html) |
| Test result (screenshot) | [Assignment-7/Screenshots/TestNG_Test_Results.png](Assignment-7/Screenshots/TestNG_Test_Results.png) |
| README (how to run the tests) | [Assignment-7/README.md](Assignment-7/README.md) |
| Course certificate: Automation With Selenium Web Driver and TestNg | [Assignment-7/Certificate/Selenium_TestNG_Certificate_Abdul_Rafay.png](Assignment-7/Certificate/Selenium_TestNG_Certificate_Abdul_Rafay.png) |
