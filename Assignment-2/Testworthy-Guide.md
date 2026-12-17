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

## 3. Test run (S4) – done (simulated execution)

> **Simulated execution.** No live Online Book Store application was provided for this assignment, so the results are realistic *simulated* outcomes recorded for training. They were not observed on a real system. The run name, the run description and every Fail/Blocked comment say so (`[Simulated] …`).

The run **Release 1 – Functional Run (Simulated)** under **Runs** contains all 63 cases. Each case was opened with **View Case** and marked **Passed**, **Failed** or **Blocked**. Smoke cases were run first.

- **Pass:** the actual result matches the expected result.
- **Fail:** the actual result is written in the comment, with a defect reference (`BUG-001` to `BUG-007`) and the severity.
- **Blocked:** the reason the case cannot run is written in the comment, with an environment reference (`ENV-001` to `ENV-005`).

| Result | Count |
|---|---|
| Passed | 48 |
| Failed | 7 |
| Blocked | 8 |
| **Total** | **63** (pass rate 76.2 %) |

The failed and blocked cases are listed in [Testworthy-Exports/README.md](Testworthy-Exports/README.md).

## 4. Execution report (S5) – done

**Reports → Generate Report**, with Report Type *Test Run Report* and the run as Entity, produced **Release 1 Test Execution Report (Simulated)**. Its PDF was downloaded as `Testworthy-Exports/Test_Execution_Report.pdf`. The PDF shows the totals (48 Passed, 7 Failed, 8 Blocked) and the first 20 cases; Testworthy shortens the rest to "… and 43 more".

## 5. Export test cases as CSV (S6) – done

- On the run page **Export Results** downloads the results as JSON. The file is saved unchanged as `Testworthy-Exports/test-run-2034-results.json`. It holds the status, comment and tester for each case.
- Testworthy has no CSV export for this data. `Testworthy-Exports/Test_Cases_Export.csv` was built from that export joined with the case design. It has one row per case: test case ID, Testworthy ID, suite, section, scenario, requirement, priority, test type, **steps**, **expected result**, **status**, executed by, actual result / comment and defect reference.

## 6. Submit

All files are committed to this repository; submit the repository link.
