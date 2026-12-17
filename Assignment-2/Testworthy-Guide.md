# Testworthy steps – Online Book Store

How the test cases are managed, executed and reported in Testworthy (`app.testworthy.us`), tasks S3 to S6 of Assignment 2.

## Files

| File | Purpose |
|---|---|
| `Test-Cases/Online_Book_Store_Test_Cases.csv` | Master list of all 63 test cases with every field (ID, scenario, steps, expected result, priority, test type, automation candidate, requirement links, status) |
| `Test-Cases/Testworthy_Import.csv` | The same 63 cases in Testworthy's import format, used with **Import Excel** |

## 1. Project and suites (S3) – done

- Project **Online Book Store** created with **Create manually**.
- `Testworthy_Import.csv` imported with **Import Excel**. Testworthy reported: *Imported 63 test cases, 12 new suites, 31 new sections*.
- Milestones **Sprint 1**, **Sprint 2** and **Sprint 3** were created from the file, matching the sprint plan from Assignment 1.

| Suite | Requirements | Cases | Milestone |
|---|---|---|---|
| S01 Registration | FR-01 | 7 | Sprint 1 |
| S02 Login and Logout | FR-02 | 6 | Sprint 1 |
| S03 Book Catalog | FR-03 | 4 | Sprint 1 |
| S04 Search | FR-04 | 6 | Sprint 1 |
| S05 Book Details | FR-05 | 3 | Sprint 1 |
| S06 Shopping Cart | FR-06, FR-07, FR-08 | 8 | Sprint 2 (TC-CRT-007 is FR-08) |
| S07 Checkout | FR-08 | 6 | Sprint 2 |
| S08 Payment | FR-09 | 5 | Sprint 2 |
| S09 Order Confirmation | FR-10 | 3 | Sprint 2 |
| S10 Profile Management | FR-11 | 3 | Sprint 3 |
| S11 Order History | FR-12 | 4 | Sprint 3 |
| S12 Non-Functional | NFR-01 to NFR-06 | 8 | Sprint 3 |

## 2. How the classification appears in Testworthy (S2, task 6)

Testworthy's **Type** field accepts only `functional`, `regression`, `usability`, `performance` and `security`, so Smoke and Negative cannot be stored there. The classification is kept like this:

| Classification | Where it is in Testworthy |
|---|---|
| Smoke / Negative / Regression | **Section** inside each suite: `1 Smoke`, `2 Negative`, `3 Regression`; also on the first lines of **Description** |
| Automation Candidate (Yes / No) | **Description** (`Automation Candidate: Yes`) |
| Requirement and acceptance criteria | **Reference IDs** column (shown as Jira Reference) and **Description** |
| Testworthy Type | Smoke and Negative cases = `functional`; Regression cases = `regression`; non-functional cases = `performance`, `security` or `usability` |
| Test case ID (TC-REG-001 etc.) | Start of the **Title**; Testworthy also gives its own ID (TC-1, TC-2, ...) |

## 3. Test run (S4) – run created, execution to do

The run **Release 1 – Functional Run** (status In Progress) has been created under **Runs** with all 63 cases added; every case starts as **Pending**.

To execute:

1. Open **Runs → Release 1 – Functional Run**.
2. Run the `1 Smoke` cases first. If a Smoke case fails, report it before continuing.
3. Click **View Case** on a row, follow the steps on the application under test, then use **Mark as Passed / Mark as Failed / Mark as Blocked**.
4. Meaning of each status:
   - **Pass** – actual result matches the expected result.
   - **Fail** – it does not. Write the actual result, attach a screenshot and log a defect.
   - **Blocked** – the case cannot run (for example payment sandbox not available, or blocked by another defect). Write the reason.
5. Note the browser and version in the run.

Only record results that were actually observed on the application.

## 4. Execution report (S5) – to do

Open the finished run (or go to **Reports**) and generate the execution report (PDF). Save it in `Testworthy-Exports/`, for example `Test_Execution_Report.pdf`.

## 5. Export test cases as CSV (S6) – to do

On the run page click **Export Results** and export the test cases / run results as **CSV** with test case ID, steps, expected results and status. Save it as `Testworthy-Exports/Test_Cases_Export.csv`.

## 6. Submit

Commit both exported files to this repository and submit the repository link.
