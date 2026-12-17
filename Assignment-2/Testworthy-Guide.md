# Testworthy steps – Online Book Store

How the test cases in `Test-Cases/Online_Book_Store_Test_Cases.csv` are managed, executed and reported in Testworthy (tasks S3 to S6 of Assignment 2).

## 1. Create the project (S3)

1. Sign in to Testworthy.
2. Create a project named **Online Book Store**.

## 2. Add test suites (S3)

Create these 12 suites. The `Suite` column of the CSV uses the same names.

| Suite | Requirements | Cases |
|---|---|---|
| S01 Registration | FR-01 | TC-REG-001 to 007 |
| S02 Login and Logout | FR-02 | TC-LOG-001 to 006 |
| S03 Book Catalog | FR-03 | TC-CAT-001 to 004 |
| S04 Search | FR-04 | TC-SRC-001 to 006 |
| S05 Book Details | FR-05 | TC-BKD-001 to 003 |
| S06 Shopping Cart | FR-06, FR-07, FR-08 | TC-CRT-001 to 008 |
| S07 Checkout | FR-08 | TC-CHK-001 to 006 |
| S08 Payment | FR-09 | TC-PAY-001 to 005 |
| S09 Order Confirmation | FR-10 | TC-ORD-001 to 003 |
| S10 Profile Management | FR-11 | TC-PRF-001 to 003 |
| S11 Order History | FR-12 | TC-OH-001 to 004 |
| S12 Non-Functional | NFR-01 to NFR-06 | TC-NFR-001 to 008 |

## 3. Add the test cases (S2, S3)

Use **Import** in the test case area and choose the CSV file. Map the columns:

| CSV column | Testworthy field |
|---|---|
| Test Case ID | ID / reference (or put it at the start of the title) |
| Test Scenario | Title |
| Suite | Suite / section |
| Preconditions | Preconditions |
| Test Steps | Steps |
| Expected Result | Expected result |
| Priority | Priority |
| Test Type | Type (Smoke / Regression / Negative) |
| Automation Candidate | Custom field or tag "Automation Candidate" |
| Requirement ID, Acceptance Criteria | References / custom field |
| Test Data | Test data field (or append to preconditions) |

If the import cannot split the cases into suites, import each suite's rows separately, or move cases into the right suite after the import. Check that 63 cases are imported.

## 4. Create a test run and execute (S4)

1. Create a test run, for example **Release 1 – Functional Run**, and include all suites.
2. Run the Smoke cases first (9 cases). If any of them fails, report it before running the rest.
3. For each case, follow the steps on the application and set the status:
   - **Pass**: the actual result matches the expected result.
   - **Fail**: it does not. Write the actual result, attach a screenshot and log a defect.
   - **Blocked**: the case cannot run (for example, payment sandbox down, or a failed earlier step). Write the reason.
4. Record the browser and version on the run.

Only record results you actually observed on the application.

## 5. Generate the execution report (S5)

Open the finished test run, then go to **Reports** and generate the execution report. Download it and save it in `Testworthy-Exports/`, for example `Testworthy-Exports/Test_Execution_Report.pdf`.

## 6. Export the test cases as CSV (S6)

Export the test cases, or the test run results, as **CSV**. The export must include Test case ID, test steps, expected results and status. Save it as `Testworthy-Exports/Test_Cases_Export.csv`.

## 7. Submit

Commit both exported files to this repository and submit the repository link.
