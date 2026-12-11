# COTRN01C -- COBOL vs Java (ported), CICS

Case `carddemo-tranview`: aws-mainframe-modernization-carddemo `app/cbl/COTRN01C.cbl`, transaction CT01, clock `2022/07/18 10:30:15.00`. Each scenario is one task; its events (SEND MAP, SEND TEXT, RETURN, XCTL, ABEND) are paired in order and compared field by field -- screen DATA fields and every COMMAREA field; a SEND MAP also its attribute, colour and highlight bytes, cursor and options (X'00' and X'40' are not claimed).

Stub files, from the engine's facts: `TRANSACT` -> AWS.M2.CARDDEMO.TRANSACT.VSAM.KSDS key 16@0

| scenario | events equal | total |
|---|---|---|
| first-entry | 2 | 2 |
| first-entry-with-selected-transaction | 3 | 3 |
| first-entry-selected-transaction-missing | 3 | 3 |
| no-commarea | 1 | 1 |
| enter-shows-a-purchase | 3 | 3 |
| enter-shows-a-negative-amount | 3 | 3 |
| enter-shows-another-negative-amount | 3 | 3 |
| enter-empty-transaction-id | 3 | 3 |
| enter-transaction-not-found | 3 | 3 |
| pf3-back-to-caller | 2 | 2 |
| pf3-back-to-main-menu | 2 | 2 |
| pf4-clear | 3 | 3 |
| pf5-transaction-list | 2 | 2 |
| invalid-key | 3 | 3 |
| lookup-io-error | 3 | 3 |
| pf3-blank-from-program | 2 | 2 |
| pf3-low-values-from-program | 2 | 2 |
| pf3-xctl-fails | 3 | 3 |
| enter-with-process-date-on-screen | 3 | 3 |
| enter-empty-transaction-id-with-process-date | 3 | 3 |
| full-commarea-carried | 3 | 3 |
| pf5-xctl-fails | 3 | 3 |
| invalid-key-header-fields-sent-back | 3 | 3 |
| enter-no-map-received | 3 | 3 |
| no-commarea-xctl-fails | 2 | 2 |

## Through the deployed entry points (java-facade, #4449)

Every scenario once more, entered through the program's Spring facade with the scenario's task handed to it through the joined region.

| scenario | events equal | total | entered by | verdict |
|---|---|---|---|---|
| first-entry | 2 | 2 | COTRN01C.handleTransaction | pass |
| first-entry-with-selected-transaction | 3 | 3 | COTRN01C.handleTransaction | pass |
| first-entry-selected-transaction-missing | 3 | 3 | COTRN01C.handleTransaction | pass |
| no-commarea | 1 | 1 | COTRN01C.handleTransaction | pass |
| enter-shows-a-purchase | 3 | 3 | COTRN01C.handleTransaction | pass |
| enter-shows-a-negative-amount | 3 | 3 | COTRN01C.handleTransaction | pass |
| enter-shows-another-negative-amount | 3 | 3 | COTRN01C.handleTransaction | pass |
| enter-empty-transaction-id | 3 | 3 | COTRN01C.handleTransaction | pass |
| enter-transaction-not-found | 3 | 3 | COTRN01C.handleTransaction | pass |
| pf3-back-to-caller | 2 | 2 | COTRN01C.handleTransaction | pass |
| pf3-back-to-main-menu | 2 | 2 | COTRN01C.handleTransaction | pass |
| pf4-clear | 3 | 3 | COTRN01C.handleTransaction | pass |
| pf5-transaction-list | 2 | 2 | COTRN01C.handleTransaction | pass |
| invalid-key | 3 | 3 | COTRN01C.handleTransaction | pass |
| lookup-io-error | 3 | 3 | COTRN01C.handleTransaction | pass |
| pf3-blank-from-program | 2 | 2 | COTRN01C.handleTransaction | pass |
| pf3-low-values-from-program | 2 | 2 | COTRN01C.handleTransaction | pass |
| pf3-xctl-fails | 3 | 3 | COTRN01C.handleTransaction | pass |
| enter-with-process-date-on-screen | 3 | 3 | COTRN01C.handleTransaction | pass |
| enter-empty-transaction-id-with-process-date | 3 | 3 | COTRN01C.handleTransaction | pass |
| full-commarea-carried | 3 | 3 | COTRN01C.handleTransaction | pass |
| pf5-xctl-fails | 3 | 3 | COTRN01C.handleTransaction | pass |
| invalid-key-header-fields-sent-back | 3 | 3 | COTRN01C.handleTransaction | pass |
| enter-no-map-received | 3 | 3 | COTRN01C.handleTransaction | pass |
| no-commarea-xctl-fails | 2 | 2 | COTRN01C.handleTransaction | pass |

## COBOL coverage (#4023)

COTRN01C: proven on 25 scenarios, covering 9/9 paragraphs and 23/24 branches.

Live code no run reached:

- IF at line 199 in `RETURN-TO-PREV-SCREEN`: never true
