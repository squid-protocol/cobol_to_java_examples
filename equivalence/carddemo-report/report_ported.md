# CORPT00C -- COBOL vs Java (ported), CICS

Case `carddemo-report`: aws-mainframe-modernization-carddemo `app/cbl/CORPT00C.cbl`, transaction CR00, clock `2022/07/18 10:30:15.00`. Each scenario is one task; its events (SEND MAP, SEND TEXT, RETURN, XCTL, ABEND) are paired in order and compared field by field -- screen DATA fields and every COMMAREA field; a SEND MAP also its attribute, colour and highlight bytes, cursor and options (X'00' and X'40' are not claimed).

Stub files, from the engine's facts: 

| scenario | events equal | total |
|---|---|---|
| first-entry | 2 | 2 |
| no-commarea | 1 | 1 |
| monthly-confirmed | 20 | 20 |
| monthly-in-december | 20 | 20 |
| monthly-not-confirmed | 3 | 3 |
| monthly-declined | 3 | 3 |
| monthly-confirm-invalid | 3 | 3 |
| yearly-confirmed | 20 | 20 |
| custom-confirmed | 20 | 20 |
| custom-start-month-empty | 3 | 3 |
| custom-end-year-empty | 3 | 3 |
| custom-day-32 | 3 | 3 |
| custom-not-a-date | 3 | 3 |
| no-report-selected | 3 | 3 |
| pf3-main-menu | 2 | 2 |
| pf3-xctl-fails | 3 | 3 |
| invalid-key | 3 | 3 |
| jobs-queue-io-error | 6 | 6 |
| custom-start-day-empty | 3 | 3 |
| custom-start-year-empty | 3 | 3 |
| custom-end-month-empty | 3 | 3 |
| custom-end-day-empty | 3 | 3 |
| custom-start-month-13 | 3 | 3 |
| custom-end-month-13 | 3 | 3 |
| custom-end-day-32 | 3 | 3 |
| custom-start-not-a-date | 3 | 3 |
| custom-dates-before-gregorian | 20 | 20 |
| short-commarea-146 | 3 | 3 |
| short-commarea-153 | 3 | 3 |
| custom-end-month-single-digit | 20 | 20 |

## Through the deployed entry points (java-facade, #4449)

Every scenario once more, entered through the program's Spring facade with the scenario's task handed to it through the joined region.

| scenario | events equal | total | entered by | verdict |
|---|---|---|---|---|
| first-entry | 2 | 2 | CORPT00C.handleTransaction | pass |
| no-commarea | 1 | 1 | CORPT00C.handleTransaction | pass |
| monthly-confirmed | 20 | 20 | CORPT00C.handleTransaction | pass |
| monthly-in-december | 20 | 20 | CORPT00C.handleTransaction | pass |
| monthly-not-confirmed | 3 | 3 | CORPT00C.handleTransaction | pass |
| monthly-declined | 3 | 3 | CORPT00C.handleTransaction | pass |
| monthly-confirm-invalid | 3 | 3 | CORPT00C.handleTransaction | pass |
| yearly-confirmed | 20 | 20 | CORPT00C.handleTransaction | pass |
| custom-confirmed | 20 | 20 | CORPT00C.handleTransaction | pass |
| custom-start-month-empty | 3 | 3 | CORPT00C.handleTransaction | pass |
| custom-end-year-empty | 3 | 3 | CORPT00C.handleTransaction | pass |
| custom-day-32 | 3 | 3 | CORPT00C.handleTransaction | pass |
| custom-not-a-date | 3 | 3 | CORPT00C.handleTransaction | pass |
| no-report-selected | 3 | 3 | CORPT00C.handleTransaction | pass |
| pf3-main-menu | 2 | 2 | CORPT00C.handleTransaction | pass |
| pf3-xctl-fails | 3 | 3 | CORPT00C.handleTransaction | pass |
| invalid-key | 3 | 3 | CORPT00C.handleTransaction | pass |
| jobs-queue-io-error | 6 | 6 | CORPT00C.handleTransaction | pass |
| custom-start-day-empty | 3 | 3 | CORPT00C.handleTransaction | pass |
| custom-start-year-empty | 3 | 3 | CORPT00C.handleTransaction | pass |
| custom-end-month-empty | 3 | 3 | CORPT00C.handleTransaction | pass |
| custom-end-day-empty | 3 | 3 | CORPT00C.handleTransaction | pass |
| custom-start-month-13 | 3 | 3 | CORPT00C.handleTransaction | pass |
| custom-end-month-13 | 3 | 3 | CORPT00C.handleTransaction | pass |
| custom-end-day-32 | 3 | 3 | CORPT00C.handleTransaction | pass |
| custom-start-not-a-date | 3 | 3 | CORPT00C.handleTransaction | pass |
| custom-dates-before-gregorian | 20 | 20 | CORPT00C.handleTransaction | pass |
| short-commarea-146 | 3 | 3 | CORPT00C.handleTransaction | pass |
| short-commarea-153 | 3 | 3 | CORPT00C.handleTransaction | pass |
| custom-end-month-single-digit | 20 | 20 | CORPT00C.handleTransaction | pass |

## COBOL coverage (#4023)

CORPT00C: proven on 30 scenarios, covering 10/10 paragraphs and 52/59 branches.

Live code no run reached:

- IF at line 347 in `PROCESS-ENTER-KEY`: never true
- IF at line 373 in `PROCESS-ENTER-KEY`: never true
- IF at line 434 in `PROCESS-ENTER-KEY`: never false
- IF at line 445 in `PROCESS-ENTER-KEY`: never false
- IF at line 476 in `SUBMIT-JOB-TO-INTRDR`: never false
- IF at line 542 in `RETURN-TO-PREV-SCREEN`: never true
- IF at line 562 in `SEND-TRNRPT-SCREEN`: never false
