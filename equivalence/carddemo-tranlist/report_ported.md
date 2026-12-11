# COTRN00C -- COBOL vs Java (ported), CICS

Case `carddemo-tranlist`: aws-mainframe-modernization-carddemo `app/cbl/COTRN00C.cbl`, transaction CT00, clock `2022/07/18 10:30:15.00`. Each scenario is one task; its events (SEND MAP, SEND TEXT, RETURN, XCTL, ABEND) are paired in order and compared field by field -- screen DATA fields and every COMMAREA field; a SEND MAP also its attribute, colour and highlight bytes, cursor and options (X'00' and X'40' are not claimed).

Stub files, from the engine's facts: `TRANSACT` -> AWS.M2.CARDDEMO.TRANSACT.VSAM.KSDS key 16@0

| scenario | events equal | total |
|---|---|---|
| first-entry | 3 | 3 |
| no-commarea | 1 | 1 |
| enter-lists-from-the-start | 3 | 3 |
| enter-lists-from-an-id | 3 | 3 |
| enter-from-between-two-ids | 3 | 3 |
| enter-id-not-numeric | 3 | 3 |
| enter-past-the-last-id | 3 | 3 |
| select-a-transaction | 2 | 2 |
| select-xctl-fails | 3 | 3 |
| select-with-carried-to-tranid | 2 | 2 |
| select-lowercase | 2 | 2 |
| select-invalid-action | 3 | 3 |
| pf8-next-page | 3 | 3 |
| pf8-to-the-last-page | 4 | 4 |
| pf8-already-at-bottom | 3 | 3 |
| pf7-previous-page | 4 | 4 |
| pf7-from-the-last-page | 3 | 3 |
| pf7-already-at-top | 3 | 3 |
| pf3-main-menu | 2 | 2 |
| pf3-xctl-fails | 3 | 3 |
| invalid-key | 3 | 3 |
| startbr-not-open | 3 | 3 |
| readnext-io-error-mid-page | 4 | 4 |
| readprev-io-error | 4 | 4 |
| select-row-2 | 2 | 2 |
| select-row-3 | 2 | 2 |
| select-row-5 | 2 | 2 |
| select-row-6 | 2 | 2 |
| select-row-7 | 2 | 2 |
| select-row-8 | 2 | 2 |
| select-row-9 | 3 | 3 |
| pf7-with-no-first-id | 3 | 3 |
| pf8-with-no-last-id | 4 | 4 |
| pf7-reaches-the-top-mid-page | 4 | 4 |
| pf7-startbr-not-open | 3 | 3 |
| enter-short-commarea | 3 | 3 |
| pf8-bottom-typed-rows | 3 | 3 |
| pf7-top-typed-rows | 3 | 3 |

## Through the deployed entry points (java-facade, #4449)

Every scenario once more, entered through the program's Spring facade with the scenario's task handed to it through the joined region.

| scenario | events equal | total | entered by | verdict |
|---|---|---|---|---|
| first-entry | 3 | 3 | COTRN00C.handleTransaction | pass |
| no-commarea | 1 | 1 | COTRN00C.handleTransaction | pass |
| enter-lists-from-the-start | 3 | 3 | COTRN00C.handleTransaction | pass |
| enter-lists-from-an-id | 3 | 3 | COTRN00C.handleTransaction | pass |
| enter-from-between-two-ids | 3 | 3 | COTRN00C.handleTransaction | pass |
| enter-id-not-numeric | 3 | 3 | COTRN00C.handleTransaction | pass |
| enter-past-the-last-id | 3 | 3 | COTRN00C.handleTransaction | pass |
| select-a-transaction | 2 | 2 | COTRN00C.handleTransaction | pass |
| select-xctl-fails | 3 | 3 | COTRN00C.handleTransaction | pass |
| select-with-carried-to-tranid | 2 | 2 | COTRN00C.handleTransaction | pass |
| select-lowercase | 2 | 2 | COTRN00C.handleTransaction | pass |
| select-invalid-action | 3 | 3 | COTRN00C.handleTransaction | pass |
| pf8-next-page | 3 | 3 | COTRN00C.handleTransaction | pass |
| pf8-to-the-last-page | 4 | 4 | COTRN00C.handleTransaction | pass |
| pf8-already-at-bottom | 3 | 3 | COTRN00C.handleTransaction | pass |
| pf7-previous-page | 4 | 4 | COTRN00C.handleTransaction | pass |
| pf7-from-the-last-page | 3 | 3 | COTRN00C.handleTransaction | pass |
| pf7-already-at-top | 3 | 3 | COTRN00C.handleTransaction | pass |
| pf3-main-menu | 2 | 2 | COTRN00C.handleTransaction | pass |
| pf3-xctl-fails | 3 | 3 | COTRN00C.handleTransaction | pass |
| invalid-key | 3 | 3 | COTRN00C.handleTransaction | pass |
| startbr-not-open | 3 | 3 | COTRN00C.handleTransaction | pass |
| readnext-io-error-mid-page | 4 | 4 | COTRN00C.handleTransaction | pass |
| readprev-io-error | 4 | 4 | COTRN00C.handleTransaction | pass |
| select-row-2 | 2 | 2 | COTRN00C.handleTransaction | pass |
| select-row-3 | 2 | 2 | COTRN00C.handleTransaction | pass |
| select-row-5 | 2 | 2 | COTRN00C.handleTransaction | pass |
| select-row-6 | 2 | 2 | COTRN00C.handleTransaction | pass |
| select-row-7 | 2 | 2 | COTRN00C.handleTransaction | pass |
| select-row-8 | 2 | 2 | COTRN00C.handleTransaction | pass |
| select-row-9 | 3 | 3 | COTRN00C.handleTransaction | pass |
| pf7-with-no-first-id | 3 | 3 | COTRN00C.handleTransaction | pass |
| pf8-with-no-last-id | 4 | 4 | COTRN00C.handleTransaction | pass |
| pf7-reaches-the-top-mid-page | 4 | 4 | COTRN00C.handleTransaction | pass |
| pf7-startbr-not-open | 3 | 3 | COTRN00C.handleTransaction | pass |
| enter-short-commarea | 3 | 3 | COTRN00C.handleTransaction | pass |
| pf8-bottom-typed-rows | 3 | 3 | COTRN00C.handleTransaction | pass |
| pf7-top-typed-rows | 3 | 3 | COTRN00C.handleTransaction | pass |

## COBOL coverage (#4023)

COTRN00C: proven on 38 scenarios, covering 16/16 paragraphs and 96/101 branches.

Live code no run reached:

- IF at line 339 in `PROCESS-PAGE-BACKWARD`: never false
- IF at line 361 in `PROCESS-PAGE-BACKWARD`: never false
- EVALUATE at line 390 in `POPULATE-TRAN-DATA`: `OTHER` never taken
- EVALUATE at line 452 in `INITIALIZE-TRAN-DATA`: `OTHER` never taken
- IF at line 512 in `RETURN-TO-PREV-SCREEN`: never true
