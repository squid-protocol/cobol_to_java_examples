# COPAUS1C -- COBOL vs Java (generated), CICS

Case `carddemo-copaus1c`: aws-mainframe-modernization-carddemo `app/app-authorization-ims-db2-mq/cbl/COPAUS1C.cbl`, transaction CPVD, clock `2022/10/07 10:30:15.00`. Each scenario is one task; its events (SEND MAP, SEND TEXT, RETURN, XCTL, ABEND) are paired in order and compared field by field -- screen DATA fields and every COMMAREA field; a SEND MAP also its attribute, colour and highlight bytes, cursor and options (X'00' and X'40' are not claimed).

Stub files, from the engine's facts: 

| scenario | events equal | total |
|---|---|---|
| first-entry-no-commarea | 0 | 2 |
| entry-approved | 0 | 4 |
| entry-insufficient-fund | 0 | 4 |
| entry-fraud-confirmed | 0 | 4 |
| entry-fraud-removed | 0 | 4 |
| entry-reason-not-in-table | 0 | 4 |
| entry-reason-last-entry | 0 | 4 |
| entry-single-detail | 0 | 4 |
| entry-account-not-numeric | 0 | 4 |
| entry-no-selected-key | 0 | 3 |
| entry-account-without-summary | 0 | 4 |
| reenter-enter | 0 | 5 |
| pf3-to-summary | 0 | 3 |
| pf9-invalid-key | 0 | 5 |
| pf8-next-detail | 0 | 5 |
| pf8-at-last-detail | 0 | 5 |
| pf8-single-detail | 0 | 5 |
| pf5-report-new-fraud | 0 | 7 |
| pf5-report-existing-row | 0 | 7 |
| pf5-remove-fraud | 0 | 7 |
| pf5-confirm-removed-fraud | 0 | 7 |
| pf5-service-insert-fails | 0 | 7 |
| pf5-link-fails | 0 | 6 |
| entry-gu-system-error | 0 | 6 |
| entry-gu-end-of-db | 0 | 4 |
| entry-gnp-system-error | 0 | 5 |
| entry-gnp-end-of-db | 0 | 4 |
| pf8-gnp-system-error | 0 | 6 |
| pf8-gnp-end-of-db | 0 | 5 |
| pf5-repl-fails | 0 | 8 |
| entry-schd-tc-once | 0 | 4 |
| entry-schd-fails | 0 | 4 |
| pf8-schd-fails | 0 | 5 |

## COBOL coverage (#4023)

COPAUS1C: not proven; 33 scenarios cover 15/15 paragraphs and 50/50 branches.


## first-entry-no-commarea: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `XCTL` | `DLI-DBS` |
| 2 | (event) | `DLI-DBS` | `None` |

## entry-approved: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `SYNCPOINT` | `DLI-DBS` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |
| 4 | (event) | `DLI-DBS` | `None` |

## entry-insufficient-fund: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `SYNCPOINT` | `DLI-DBS` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |
| 4 | (event) | `DLI-DBS` | `None` |

## entry-fraud-confirmed: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `SYNCPOINT` | `DLI-DBS` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |
| 4 | (event) | `DLI-DBS` | `None` |

## entry-fraud-removed: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `SYNCPOINT` | `DLI-DBS` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |
| 4 | (event) | `DLI-DBS` | `None` |

## entry-reason-not-in-table: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `SYNCPOINT` | `DLI-DBS` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |
| 4 | (event) | `DLI-DBS` | `None` |

## entry-reason-last-entry: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `SYNCPOINT` | `DLI-DBS` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |
| 4 | (event) | `DLI-DBS` | `None` |

## entry-single-detail: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `SYNCPOINT` | `DLI-DBS` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |
| 4 | (event) | `DLI-DBS` | `None` |

## entry-account-not-numeric: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `SYNCPOINT` | `DLI-DBS` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |
| 4 | (event) | `DLI-DBS` | `None` |

## entry-no-selected-key: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `SEND-MAP` | `DLI-DBS` |
| 2 | (event) | `RETURN` | `None` |
| 3 | (event) | `DLI-DBS` | `None` |

## entry-account-without-summary: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `SYNCPOINT` | `DLI-DBS` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |
| 4 | (event) | `DLI-DBS` | `None` |

## reenter-enter: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `DLI-DBS` |
| 2 | (event) | `SYNCPOINT` | `None` |
| 3 | (event) | `SEND-MAP` | `None` |
| 4 | (event) | `RETURN` | `None` |
| 5 | (event) | `DLI-DBS` | `None` |

## pf3-to-summary: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `DLI-DBS` |
| 2 | (event) | `XCTL` | `None` |
| 3 | (event) | `DLI-DBS` | `None` |

## pf9-invalid-key: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `DLI-DBS` |
| 2 | (event) | `SYNCPOINT` | `None` |
| 3 | (event) | `SEND-MAP` | `None` |
| 4 | (event) | `RETURN` | `None` |
| 5 | (event) | `DLI-DBS` | `None` |

## pf8-next-detail: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `DLI-DBS` |
| 2 | (event) | `SYNCPOINT` | `None` |
| 3 | (event) | `SEND-MAP` | `None` |
| 4 | (event) | `RETURN` | `None` |
| 5 | (event) | `DLI-DBS` | `None` |

## pf8-at-last-detail: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `DLI-DBS` |
| 2 | (event) | `SYNCPOINT` | `None` |
| 3 | (event) | `SEND-MAP` | `None` |
| 4 | (event) | `RETURN` | `None` |
| 5 | (event) | `DLI-DBS` | `None` |

## pf8-single-detail: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `DLI-DBS` |
| 2 | (event) | `SYNCPOINT` | `None` |
| 3 | (event) | `SEND-MAP` | `None` |
| 4 | (event) | `RETURN` | `None` |
| 5 | (event) | `DLI-DBS` | `None` |

## pf5-report-new-fraud: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `DLI-DBS` |
| 2 | (event) | `LINK` | `None` |
| 3 | (event) | `RETURN` | `None` |
| 4 | (event) | `SYNCPOINT` | `None` |
| 5 | (event) | `SEND-MAP` | `None` |
| 6 | (event) | `RETURN` | `None` |
| 7 | (event) | `DLI-DBS` | `None` |

## pf5-report-existing-row: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `DLI-DBS` |
| 2 | (event) | `LINK` | `None` |
| 3 | (event) | `RETURN` | `None` |
| 4 | (event) | `SYNCPOINT` | `None` |
| 5 | (event) | `SEND-MAP` | `None` |
| 6 | (event) | `RETURN` | `None` |
| 7 | (event) | `DLI-DBS` | `None` |

## pf5-remove-fraud: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `DLI-DBS` |
| 2 | (event) | `LINK` | `None` |
| 3 | (event) | `RETURN` | `None` |
| 4 | (event) | `SYNCPOINT` | `None` |
| 5 | (event) | `SEND-MAP` | `None` |
| 6 | (event) | `RETURN` | `None` |
| 7 | (event) | `DLI-DBS` | `None` |

## pf5-confirm-removed-fraud: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `DLI-DBS` |
| 2 | (event) | `LINK` | `None` |
| 3 | (event) | `RETURN` | `None` |
| 4 | (event) | `SYNCPOINT` | `None` |
| 5 | (event) | `SEND-MAP` | `None` |
| 6 | (event) | `RETURN` | `None` |
| 7 | (event) | `DLI-DBS` | `None` |

## pf5-service-insert-fails: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `LINK` | `None` |
| 3 | (event) | `RETURN` | `None` |
| 4 | (event) | `SYNCPOINT-ROLLBACK` | `None` |
| 5 | (event) | `SEND-MAP` | `None` |
| 6 | (event) | `RETURN` | `None` |
| 7 | (event) | `DLI-DBS` | `None` |

## pf5-link-fails: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `DLI-DBS` |
| 2 | (event) | `LINK` | `None` |
| 3 | (event) | `SYNCPOINT-ROLLBACK` | `None` |
| 4 | (event) | `SEND-MAP` | `None` |
| 5 | (event) | `RETURN` | `None` |
| 6 | (event) | `DLI-DBS` | `None` |

## entry-gu-system-error: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `SEND-MAP` | `DLI-DBS` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `SYNCPOINT` | `None` |
| 4 | (event) | `SEND-MAP` | `None` |
| 5 | (event) | `RETURN` | `None` |
| 6 | (event) | `DLI-DBS` | `None` |

## entry-gu-end-of-db: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `SYNCPOINT` | `DLI-DBS` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |
| 4 | (event) | `DLI-DBS` | `None` |

## entry-gnp-system-error: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `SEND-MAP` | `DLI-DBS` |
| 2 | (event) | `SYNCPOINT` | `None` |
| 3 | (event) | `SEND-MAP` | `None` |
| 4 | (event) | `RETURN` | `None` |
| 5 | (event) | `DLI-DBS` | `None` |

## entry-gnp-end-of-db: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `SYNCPOINT` | `DLI-DBS` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |
| 4 | (event) | `DLI-DBS` | `None` |

## pf8-gnp-system-error: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `DLI-DBS` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `SYNCPOINT` | `None` |
| 4 | (event) | `SEND-MAP` | `None` |
| 5 | (event) | `RETURN` | `None` |
| 6 | (event) | `DLI-DBS` | `None` |

## pf8-gnp-end-of-db: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `DLI-DBS` |
| 2 | (event) | `SYNCPOINT` | `None` |
| 3 | (event) | `SEND-MAP` | `None` |
| 4 | (event) | `RETURN` | `None` |
| 5 | (event) | `DLI-DBS` | `None` |

## pf5-repl-fails: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `DLI-DBS` |
| 2 | (event) | `LINK` | `None` |
| 3 | (event) | `RETURN` | `None` |
| 4 | (event) | `SYNCPOINT-ROLLBACK` | `None` |
| 5 | (event) | `SEND-MAP` | `None` |
| 6 | (event) | `SEND-MAP` | `None` |
| 7 | (event) | `RETURN` | `None` |
| 8 | (event) | `DLI-DBS` | `None` |

## entry-schd-tc-once: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `SYNCPOINT` | `DLI-DBS` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |
| 4 | (event) | `DLI-DBS` | `None` |

## entry-schd-fails: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `SEND-MAP` | `DLI-DBS` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |
| 4 | (event) | `DLI-DBS` | `None` |

## pf8-schd-fails: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `DLI-DBS` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `SEND-MAP` | `None` |
| 4 | (event) | `RETURN` | `None` |
| 5 | (event) | `DLI-DBS` | `None` |

## pf5-report-new-fraud: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `RPT DT: 10/07/22` | `None` |

## pf5-report-existing-row: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `RPT DT: 10/07/22` | `None` |

## pf5-remove-fraud: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `RPT DT: 10/07/22` | `None` |

## pf5-confirm-removed-fraud: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `RPT DT: 10/07/22` | `None` |

## pf5-repl-fails: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `RPT DT: 10/07/22` | `None` |
