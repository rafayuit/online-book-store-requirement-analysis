# Testworthy exports

Files from the Testworthy run **Release 1 – Functional Run (Simulated)**.

> **Simulated execution.** No live Online Book Store application was provided, so the Pass / Fail / Blocked results are realistic simulated outcomes recorded for training. They were not observed on a real system.

| File | What it is |
|---|---|
| `Test_Execution_Report.pdf` | Execution report generated in Testworthy (**Reports → Test Run Report**) and downloaded as PDF (S5) |
| `test-run-2034-results.json` | Run results exactly as downloaded with **Export Results** on the run page; Testworthy exports this as JSON |
| `Test_Cases_Export.csv` | CSV for S6: one row per case with ID, steps, expected result, status, actual result and defect reference. Built from the JSON export joined with the test case design. |

## Result summary

| Passed | Failed | Blocked | Total | Pass rate |
|---|---|---|---|---|
| 48 | 7 | 8 | 63 | 76.2 % |

### Failed cases (defects)

| Defect | Test case | Severity | Actual result (simulated) |
|---|---|---|---|
| BUG-001 | TC-REG-002 | High | An email that differs only in letter case created a second account |
| BUG-002 | TC-REG-007 | Low | Leading and trailing spaces were not trimmed from name and email |
| BUG-003 | TC-LOG-006 | Medium | Browser Back after sign out showed the cached Order history page |
| BUG-004 | TC-CRT-005 | High | Quantity 1.5 accepted in the cart (subtotal PKR 1500.00) |
| BUG-005 | TC-CHK-004 | Medium | Blank postal code accepted at checkout |
| BUG-006 | TC-PAY-004 | Critical | Double click on Pay now created two charges and two orders |
| BUG-007 | TC-NFR-005 | Medium | At 360 px the checkout summary needs horizontal scrolling |

### Blocked cases

| Ref | Test case | Reason |
|---|---|---|
| ENV-001 | TC-CHK-005, TC-CHK-006 | No back-office access in the QA environment to change stock or prices |
| ENV-002 | TC-PAY-003, TC-ORD-003 | Payment sandbox cannot return Pending or resend a success callback |
| ENV-003 | TC-NFR-001, TC-NFR-007 | Load-test environment and large dataset not available |
| ENV-004 | TC-NFR-003 | QA has no read access to the database |
| ENV-005 | TC-NFR-008 | Health monitoring not yet configured |

See [../Testworthy-Guide.md](../Testworthy-Guide.md) for the steps followed.
