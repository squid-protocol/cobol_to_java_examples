# COPAUS1C -- COBOL vs Java (ported), CICS

Case `carddemo-copaus1c`: aws-mainframe-modernization-carddemo `app/app-authorization-ims-db2-mq/cbl/COPAUS1C.cbl`, transaction CPVD, clock `2022/10/07 10:30:15.00`. Each scenario is one task; its events (SEND MAP, SEND TEXT, RETURN, XCTL, ABEND) are paired in order and compared field by field -- screen DATA fields and every COMMAREA field; a SEND MAP also its attribute, colour and highlight bytes, cursor and options (X'00' and X'40' are not claimed).

Stub files, from the engine's facts: 

| scenario | events equal | total |
|---|---|---|
| first-entry-no-commarea | 2 | 2 |
| entry-approved | 4 | 4 |
| entry-insufficient-fund | 4 | 4 |
| entry-fraud-confirmed | 4 | 4 |
| entry-fraud-removed | 4 | 4 |
| entry-reason-not-in-table | 4 | 4 |
| entry-reason-last-entry | 4 | 4 |
| entry-single-detail | 4 | 4 |
| entry-account-not-numeric | 4 | 4 |
| entry-no-selected-key | 3 | 3 |
| entry-account-without-summary | 4 | 4 |
| reenter-enter | 5 | 5 |
| pf3-to-summary | 3 | 3 |
| pf9-invalid-key | 5 | 5 |
| pf8-next-detail | 5 | 5 |
| pf8-at-last-detail | 5 | 5 |
| pf8-single-detail | 5 | 5 |
| pf5-report-new-fraud | 7 | 7 |
| pf5-report-existing-row | 7 | 7 |
| pf5-remove-fraud | 7 | 7 |
| pf5-confirm-removed-fraud | 7 | 7 |
| pf5-service-insert-fails | 7 | 7 |
| pf5-link-fails | 6 | 6 |
| entry-gu-system-error | 6 | 6 |
| entry-gu-end-of-db | 4 | 4 |
| entry-gnp-system-error | 5 | 5 |
| entry-gnp-end-of-db | 4 | 4 |
| pf8-gnp-system-error | 6 | 6 |
| pf8-gnp-end-of-db | 5 | 5 |
| pf5-repl-fails | 8 | 8 |
| entry-schd-tc-once | 4 | 4 |
| entry-schd-fails | 4 | 4 |
| pf8-schd-fails | 5 | 5 |
| pf5-report-new-fraud--sql-copaus2c-141 | 7 | 7 |
| pf5-report-existing-row--sql-copaus2c-222 | 7 | 7 |

## Through the deployed entry points (java-facade, #4449)

Every scenario once more, entered through the program's Spring facade with the scenario's task handed to it through the joined region.

| scenario | events equal | total | entered by | verdict |
|---|---|---|---|---|
| first-entry-no-commarea | 2 | 2 | COPAUS1C.handleTransaction | pass |
| entry-approved | 4 | 4 | COPAUS1C.handleTransaction | pass |
| entry-insufficient-fund | 4 | 4 | COPAUS1C.handleTransaction | pass |
| entry-fraud-confirmed | 4 | 4 | COPAUS1C.handleTransaction | pass |
| entry-fraud-removed | 4 | 4 | COPAUS1C.handleTransaction | pass |
| entry-reason-not-in-table | 4 | 4 | COPAUS1C.handleTransaction | pass |
| entry-reason-last-entry | 4 | 4 | COPAUS1C.handleTransaction | pass |
| entry-single-detail | 4 | 4 | COPAUS1C.handleTransaction | pass |
| entry-account-not-numeric | 4 | 4 | COPAUS1C.handleTransaction | pass |
| entry-no-selected-key | 3 | 3 | COPAUS1C.handleTransaction | pass |
| entry-account-without-summary | 4 | 4 | COPAUS1C.handleTransaction | pass |
| reenter-enter | 5 | 5 | COPAUS1C.handleTransaction | pass |
| pf3-to-summary | 3 | 3 | COPAUS1C.handleTransaction | pass |
| pf9-invalid-key | 5 | 5 | COPAUS1C.handleTransaction | pass |
| pf8-next-detail | 5 | 5 | COPAUS1C.handleTransaction | pass |
| pf8-at-last-detail | 5 | 5 | COPAUS1C.handleTransaction | pass |
| pf8-single-detail | 5 | 5 | COPAUS1C.handleTransaction | pass |
| pf5-report-new-fraud | 7 | 7 | COPAUS1C.handleTransaction, COPAUS2C.handleLink | pass |
| pf5-report-existing-row | 7 | 7 | COPAUS1C.handleTransaction, COPAUS2C.handleLink | pass |
| pf5-remove-fraud | 7 | 7 | COPAUS1C.handleTransaction, COPAUS2C.handleLink | pass |
| pf5-confirm-removed-fraud | 7 | 7 | COPAUS1C.handleTransaction, COPAUS2C.handleLink | pass |
| pf5-service-insert-fails | 7 | 7 | COPAUS1C.handleTransaction, COPAUS2C.handleLink | pass |
| pf5-link-fails | 6 | 6 | COPAUS1C.handleTransaction | pass |
| entry-gu-system-error | 6 | 6 | COPAUS1C.handleTransaction | pass |
| entry-gu-end-of-db | 4 | 4 | COPAUS1C.handleTransaction | pass |
| entry-gnp-system-error | 5 | 5 | COPAUS1C.handleTransaction | pass |
| entry-gnp-end-of-db | 4 | 4 | COPAUS1C.handleTransaction | pass |
| pf8-gnp-system-error | 6 | 6 | COPAUS1C.handleTransaction | pass |
| pf8-gnp-end-of-db | 5 | 5 | COPAUS1C.handleTransaction | pass |
| pf5-repl-fails | 8 | 8 | COPAUS1C.handleTransaction, COPAUS2C.handleLink | pass |
| entry-schd-tc-once | 4 | 4 | COPAUS1C.handleTransaction | pass |
| entry-schd-fails | 4 | 4 | COPAUS1C.handleTransaction | pass |
| pf8-schd-fails | 5 | 5 | COPAUS1C.handleTransaction | pass |
| pf5-report-new-fraud--sql-copaus2c-141 | 7 | 7 | COPAUS1C.handleTransaction, COPAUS2C.handleLink | pass |
| pf5-report-existing-row--sql-copaus2c-222 | 7 | 7 | COPAUS1C.handleTransaction, COPAUS2C.handleLink | pass |

## COBOL coverage (#4023)

COPAUS1C: proven on 35 scenarios, covering 15/15 paragraphs and 50/50 branches.

