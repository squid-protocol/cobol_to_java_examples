# COPAUS0C -- COBOL vs Java (generated), CICS

Case `carddemo-copaus0c`: aws-mainframe-modernization-carddemo `app/app-authorization-ims-db2-mq/cbl/COPAUS0C.cbl`, transaction CPVS, clock `2022/07/18 10:30:15.00`. Each scenario is one task; its events (SEND MAP, SEND TEXT, RETURN, XCTL, ABEND) are paired in order and compared field by field -- screen DATA fields and every COMMAREA field; a SEND MAP also its attribute, colour and highlight bytes, cursor and options (X'00' and X'40' are not claimed).

Stub files, from the engine's facts: `ACCTDAT` -> AWS.M2.CARDDEMO.ACCTDATA.VSAM.KSDS key 11@0; `CUSTDAT` -> AWS.M2.CARDDEMO.CUSTDATA.VSAM.KSDS key 9@0; `CXACAIX` -> AWS.M2.CARDDEMO.CARDXREF.VSAM.KSDS key 11@25 via PATH AWS.M2.CARDDEMO.CARDXREF.VSAM.AIX.PATH, AIX AWS.M2.CARDDEMO.CARDXREF.VSAM.AIX

| scenario | events equal | total |
|---|---|---|
| first-entry-no-commarea | 0 | 3 |
| entered-from-menu-no-account | 0 | 7 |
| entered-from-menu-with-account | 0 | 4 |
| enter-no-account | 0 | 4 |
| enter-account-not-numeric | 0 | 4 |
| enter-account-one-page | 0 | 5 |
| enter-account-single-detail | 0 | 5 |
| enter-account-two-pages | 0 | 5 |
| enter-account-without-summary | 0 | 5 |
| enter-account-not-in-xref | 0 | 8 |
| enter-account-fifty-details | 0 | 5 |
| select-row-1 | 0 | 3 |
| select-row-3 | 0 | 3 |
| select-row-5 | 0 | 3 |
| select-lowercase | 0 | 3 |
| select-invalid-code | 0 | 5 |
| pf3-to-menu | 0 | 3 |
| pf3-no-caller | 0 | 3 |
| pf7-at-top | 0 | 4 |
| pf8-to-page-two | 0 | 5 |
| pf8-at-bottom | 0 | 5 |
| pf8-no-last-key | 0 | 4 |
| pf7-from-page-two | 0 | 5 |
| pf5-invalid-key | 0 | 4 |
| read-xref-io-error | 0 | 8 |
| read-acct-io-error | 0 | 6 |
| read-cust-io-error | 0 | 6 |
| enter-gu-system-error | 0 | 6 |
| enter-gnp-system-error | 0 | 6 |
| enter-gnp-end-of-db-mid-page | 0 | 5 |
| pf8-reposition-system-error | 0 | 6 |
| pf8-reposition-gnp-ge | 0 | 5 |
| pf8-page-gnp-system-error | 0 | 6 |
| select-row-4 | 0 | 3 |
| enter-account-probe-gnp-ends | 0 | 5 |
| enter-schd-tc-once | 0 | 5 |
| enter-schd-fails | 0 | 5 |
| enter-account-declined-detail | 0 | 5 |
| entered-with-account-id-letters | 0 | 3 |

## COBOL coverage (#4023)

COPAUS0C: not proven; 39 scenarios cover 20/20 paragraphs and 90/93 branches.

Live code no run reached:

- EVALUATE at line 542 in `POPULATE-AUTH-LIST`: `OTHER` never taken
- EVALUATE at line 612 in `INITIALIZE-AUTH-DATA`: `OTHER` never taken
- IF at line 668 in `RETURN-TO-PREV-SCREEN`: never true

## first-entry-no-commarea: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `SEND-MAP` | `DLI-DBS` |
| 2 | (event) | `RETURN` | `None` |
| 3 | (event) | `DLI-DBS` | `None` |

## entered-from-menu-no-account: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `SEND-MAP` | `DLI-DBS` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `SEND-MAP` | `None` |
| 4 | (event) | `SYNCPOINT` | `None` |
| 5 | (event) | `SEND-MAP` | `None` |
| 6 | (event) | `RETURN` | `None` |
| 7 | (event) | `DLI-DBS` | `None` |

## entered-from-menu-with-account: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `SYNCPOINT` | `DLI-DBS` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |
| 4 | (event) | `DLI-DBS` | `None` |

## enter-no-account: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `DLI-DBS` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |
| 4 | (event) | `DLI-DBS` | `None` |

## enter-account-not-numeric: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `DLI-DBS` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |
| 4 | (event) | `DLI-DBS` | `None` |

## enter-account-one-page: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `DLI-DBS` |
| 2 | (event) | `SYNCPOINT` | `None` |
| 3 | (event) | `SEND-MAP` | `None` |
| 4 | (event) | `RETURN` | `None` |
| 5 | (event) | `DLI-DBS` | `None` |

## enter-account-single-detail: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `DLI-DBS` |
| 2 | (event) | `SYNCPOINT` | `None` |
| 3 | (event) | `SEND-MAP` | `None` |
| 4 | (event) | `RETURN` | `None` |
| 5 | (event) | `DLI-DBS` | `None` |

## enter-account-two-pages: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `DLI-DBS` |
| 2 | (event) | `SYNCPOINT` | `None` |
| 3 | (event) | `SEND-MAP` | `None` |
| 4 | (event) | `RETURN` | `None` |
| 5 | (event) | `DLI-DBS` | `None` |

## enter-account-without-summary: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `DLI-DBS` |
| 2 | (event) | `SYNCPOINT` | `None` |
| 3 | (event) | `SEND-MAP` | `None` |
| 4 | (event) | `RETURN` | `None` |
| 5 | (event) | `DLI-DBS` | `None` |

## enter-account-not-in-xref: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `DLI-DBS` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `SEND-MAP` | `None` |
| 4 | (event) | `SEND-MAP` | `None` |
| 5 | (event) | `SYNCPOINT` | `None` |
| 6 | (event) | `SEND-MAP` | `None` |
| 7 | (event) | `RETURN` | `None` |
| 8 | (event) | `DLI-DBS` | `None` |

## enter-account-fifty-details: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `DLI-DBS` |
| 2 | (event) | `SYNCPOINT` | `None` |
| 3 | (event) | `SEND-MAP` | `None` |
| 4 | (event) | `RETURN` | `None` |
| 5 | (event) | `DLI-DBS` | `None` |

## select-row-1: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `DLI-DBS` |
| 2 | (event) | `XCTL` | `None` |
| 3 | (event) | `DLI-DBS` | `None` |

## select-row-3: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `DLI-DBS` |
| 2 | (event) | `XCTL` | `None` |
| 3 | (event) | `DLI-DBS` | `None` |

## select-row-5: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `DLI-DBS` |
| 2 | (event) | `XCTL` | `None` |
| 3 | (event) | `DLI-DBS` | `None` |

## select-lowercase: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `DLI-DBS` |
| 2 | (event) | `XCTL` | `None` |
| 3 | (event) | `DLI-DBS` | `None` |

## select-invalid-code: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `DLI-DBS` |
| 2 | (event) | `SYNCPOINT` | `None` |
| 3 | (event) | `SEND-MAP` | `None` |
| 4 | (event) | `RETURN` | `None` |
| 5 | (event) | `DLI-DBS` | `None` |

## pf3-to-menu: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `DLI-DBS` |
| 2 | (event) | `XCTL` | `None` |
| 3 | (event) | `DLI-DBS` | `None` |

## pf3-no-caller: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `DLI-DBS` |
| 2 | (event) | `XCTL` | `None` |
| 3 | (event) | `DLI-DBS` | `None` |

## pf7-at-top: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `DLI-DBS` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |
| 4 | (event) | `DLI-DBS` | `None` |

## pf8-to-page-two: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `DLI-DBS` |
| 2 | (event) | `SYNCPOINT` | `None` |
| 3 | (event) | `SEND-MAP` | `None` |
| 4 | (event) | `RETURN` | `None` |
| 5 | (event) | `DLI-DBS` | `None` |

## pf8-at-bottom: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `DLI-DBS` |
| 2 | (event) | `SYNCPOINT` | `None` |
| 3 | (event) | `SEND-MAP` | `None` |
| 4 | (event) | `RETURN` | `None` |
| 5 | (event) | `DLI-DBS` | `None` |

## pf8-no-last-key: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `DLI-DBS` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |
| 4 | (event) | `DLI-DBS` | `None` |

## pf7-from-page-two: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `DLI-DBS` |
| 2 | (event) | `SYNCPOINT` | `None` |
| 3 | (event) | `SEND-MAP` | `None` |
| 4 | (event) | `RETURN` | `None` |
| 5 | (event) | `DLI-DBS` | `None` |

## pf5-invalid-key: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `DLI-DBS` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |
| 4 | (event) | `DLI-DBS` | `None` |

## read-xref-io-error: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `DLI-DBS` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `SEND-MAP` | `None` |
| 4 | (event) | `SEND-MAP` | `None` |
| 5 | (event) | `SYNCPOINT` | `None` |
| 6 | (event) | `SEND-MAP` | `None` |
| 7 | (event) | `RETURN` | `None` |
| 8 | (event) | `DLI-DBS` | `None` |

## read-acct-io-error: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `DLI-DBS` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `SYNCPOINT` | `None` |
| 4 | (event) | `SEND-MAP` | `None` |
| 5 | (event) | `RETURN` | `None` |
| 6 | (event) | `DLI-DBS` | `None` |

## read-cust-io-error: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `DLI-DBS` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `SYNCPOINT` | `None` |
| 4 | (event) | `SEND-MAP` | `None` |
| 5 | (event) | `RETURN` | `None` |
| 6 | (event) | `DLI-DBS` | `None` |

## enter-gu-system-error: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `DLI-DBS` |
| 2 | (event) | `SYNCPOINT` | `None` |
| 3 | (event) | `SEND-MAP` | `None` |
| 4 | (event) | `SEND-MAP` | `None` |
| 5 | (event) | `RETURN` | `None` |
| 6 | (event) | `DLI-DBS` | `None` |

## enter-gnp-system-error: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `DLI-DBS` |
| 2 | (event) | `SYNCPOINT` | `None` |
| 3 | (event) | `SEND-MAP` | `None` |
| 4 | (event) | `SEND-MAP` | `None` |
| 5 | (event) | `RETURN` | `None` |
| 6 | (event) | `DLI-DBS` | `None` |

## enter-gnp-end-of-db-mid-page: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `DLI-DBS` |
| 2 | (event) | `SYNCPOINT` | `None` |
| 3 | (event) | `SEND-MAP` | `None` |
| 4 | (event) | `RETURN` | `None` |
| 5 | (event) | `DLI-DBS` | `None` |

## pf8-reposition-system-error: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `DLI-DBS` |
| 2 | (event) | `SYNCPOINT` | `None` |
| 3 | (event) | `SEND-MAP` | `None` |
| 4 | (event) | `SEND-MAP` | `None` |
| 5 | (event) | `RETURN` | `None` |
| 6 | (event) | `DLI-DBS` | `None` |

## pf8-reposition-gnp-ge: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `DLI-DBS` |
| 2 | (event) | `SYNCPOINT` | `None` |
| 3 | (event) | `SEND-MAP` | `None` |
| 4 | (event) | `RETURN` | `None` |
| 5 | (event) | `DLI-DBS` | `None` |

## pf8-page-gnp-system-error: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `DLI-DBS` |
| 2 | (event) | `SYNCPOINT` | `None` |
| 3 | (event) | `SEND-MAP` | `None` |
| 4 | (event) | `SEND-MAP` | `None` |
| 5 | (event) | `RETURN` | `None` |
| 6 | (event) | `DLI-DBS` | `None` |

## select-row-4: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `DLI-DBS` |
| 2 | (event) | `XCTL` | `None` |
| 3 | (event) | `DLI-DBS` | `None` |

## enter-account-probe-gnp-ends: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `DLI-DBS` |
| 2 | (event) | `SYNCPOINT` | `None` |
| 3 | (event) | `SEND-MAP` | `None` |
| 4 | (event) | `RETURN` | `None` |
| 5 | (event) | `DLI-DBS` | `None` |

## enter-schd-tc-once: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `DLI-DBS` |
| 2 | (event) | `SYNCPOINT` | `None` |
| 3 | (event) | `SEND-MAP` | `None` |
| 4 | (event) | `RETURN` | `None` |
| 5 | (event) | `DLI-DBS` | `None` |

## enter-schd-fails: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `DLI-DBS` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `SEND-MAP` | `None` |
| 4 | (event) | `RETURN` | `None` |
| 5 | (event) | `DLI-DBS` | `None` |

## enter-account-declined-detail: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `DLI-DBS` |
| 2 | (event) | `SYNCPOINT` | `None` |
| 3 | (event) | `SEND-MAP` | `None` |
| 4 | (event) | `RETURN` | `None` |
| 5 | (event) | `DLI-DBS` | `None` |

## entered-with-account-id-letters: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `SEND-MAP` | `DLI-DBS` |
| 2 | (event) | `RETURN` | `None` |
| 3 | (event) | `DLI-DBS` | `None` |
