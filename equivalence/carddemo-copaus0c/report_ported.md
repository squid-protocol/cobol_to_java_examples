# COPAUS0C -- COBOL vs Java (ported), CICS

Case `carddemo-copaus0c`: aws-mainframe-modernization-carddemo `app/app-authorization-ims-db2-mq/cbl/COPAUS0C.cbl`, transaction CPVS, clock `2022/07/18 10:30:15.00`. Each scenario is one task; its events (SEND MAP, SEND TEXT, RETURN, XCTL, ABEND) are paired in order and compared field by field -- screen DATA fields and every COMMAREA field; a SEND MAP also its attribute, colour and highlight bytes, cursor and options (X'00' and X'40' are not claimed).

Stub files, from the engine's facts: `ACCTDAT` -> AWS.M2.CARDDEMO.ACCTDATA.VSAM.KSDS key 11@0; `CUSTDAT` -> AWS.M2.CARDDEMO.CUSTDATA.VSAM.KSDS key 9@0; `CXACAIX` -> AWS.M2.CARDDEMO.CARDXREF.VSAM.KSDS key 11@25 via PATH AWS.M2.CARDDEMO.CARDXREF.VSAM.AIX.PATH, AIX AWS.M2.CARDDEMO.CARDXREF.VSAM.AIX

| scenario | events equal | total |
|---|---|---|
| first-entry-no-commarea | 3 | 3 |
| entered-from-menu-no-account | 7 | 7 |
| entered-from-menu-with-account | 4 | 4 |
| enter-no-account | 4 | 4 |
| enter-account-not-numeric | 4 | 4 |
| enter-account-one-page | 5 | 5 |
| enter-account-single-detail | 5 | 5 |
| enter-account-two-pages | 5 | 5 |
| enter-account-without-summary | 5 | 5 |
| enter-account-not-in-xref | 8 | 8 |
| enter-account-fifty-details | 5 | 5 |
| select-row-1 | 3 | 3 |
| select-row-3 | 3 | 3 |
| select-row-5 | 3 | 3 |
| select-lowercase | 3 | 3 |
| select-invalid-code | 5 | 5 |
| pf3-to-menu | 3 | 3 |
| pf3-no-caller | 3 | 3 |
| pf7-at-top | 4 | 4 |
| pf8-to-page-two | 5 | 5 |
| pf8-at-bottom | 5 | 5 |
| pf8-no-last-key | 4 | 4 |
| pf7-from-page-two | 5 | 5 |
| pf5-invalid-key | 4 | 4 |
| read-xref-io-error | 8 | 8 |
| read-acct-io-error | 6 | 6 |
| read-cust-io-error | 6 | 6 |
| enter-gu-system-error | 6 | 6 |
| enter-gnp-system-error | 6 | 6 |
| enter-gnp-end-of-db-mid-page | 5 | 5 |
| pf8-reposition-system-error | 6 | 6 |
| pf8-reposition-gnp-ge | 5 | 5 |
| pf8-page-gnp-system-error | 6 | 6 |
| select-row-4 | 3 | 3 |
| enter-account-probe-gnp-ends | 5 | 5 |
| enter-schd-tc-once | 5 | 5 |
| enter-schd-fails | 5 | 5 |
| enter-account-declined-detail | 5 | 5 |
| entered-with-account-id-letters | 3 | 3 |

## Through the deployed entry points (java-facade, #4449)

Every scenario once more, entered through the program's Spring facade with the scenario's task handed to it through the joined region.

| scenario | events equal | total | entered by | verdict |
|---|---|---|---|---|
| first-entry-no-commarea | 3 | 3 | COPAUS0C.handleTransaction | pass |
| entered-from-menu-no-account | 7 | 7 | COPAUS0C.handleTransaction | pass |
| entered-from-menu-with-account | 4 | 4 | COPAUS0C.handleTransaction | pass |
| enter-no-account | 4 | 4 | COPAUS0C.handleTransaction | pass |
| enter-account-not-numeric | 4 | 4 | COPAUS0C.handleTransaction | pass |
| enter-account-one-page | 5 | 5 | COPAUS0C.handleTransaction | pass |
| enter-account-single-detail | 5 | 5 | COPAUS0C.handleTransaction | pass |
| enter-account-two-pages | 5 | 5 | COPAUS0C.handleTransaction | pass |
| enter-account-without-summary | 5 | 5 | COPAUS0C.handleTransaction | pass |
| enter-account-not-in-xref | 8 | 8 | COPAUS0C.handleTransaction | pass |
| enter-account-fifty-details | 5 | 5 | COPAUS0C.handleTransaction | pass |
| select-row-1 | 3 | 3 | COPAUS0C.handleTransaction | pass |
| select-row-3 | 3 | 3 | COPAUS0C.handleTransaction | pass |
| select-row-5 | 3 | 3 | COPAUS0C.handleTransaction | pass |
| select-lowercase | 3 | 3 | COPAUS0C.handleTransaction | pass |
| select-invalid-code | 5 | 5 | COPAUS0C.handleTransaction | pass |
| pf3-to-menu | 3 | 3 | COPAUS0C.handleTransaction | pass |
| pf3-no-caller | 3 | 3 | COPAUS0C.handleTransaction | pass |
| pf7-at-top | 4 | 4 | COPAUS0C.handleTransaction | pass |
| pf8-to-page-two | 5 | 5 | COPAUS0C.handleTransaction | pass |
| pf8-at-bottom | 5 | 5 | COPAUS0C.handleTransaction | pass |
| pf8-no-last-key | 4 | 4 | COPAUS0C.handleTransaction | pass |
| pf7-from-page-two | 5 | 5 | COPAUS0C.handleTransaction | pass |
| pf5-invalid-key | 4 | 4 | COPAUS0C.handleTransaction | pass |
| read-xref-io-error | 8 | 8 | COPAUS0C.handleTransaction | pass |
| read-acct-io-error | 6 | 6 | COPAUS0C.handleTransaction | pass |
| read-cust-io-error | 6 | 6 | COPAUS0C.handleTransaction | pass |
| enter-gu-system-error | 6 | 6 | COPAUS0C.handleTransaction | pass |
| enter-gnp-system-error | 6 | 6 | COPAUS0C.handleTransaction | pass |
| enter-gnp-end-of-db-mid-page | 5 | 5 | COPAUS0C.handleTransaction | pass |
| pf8-reposition-system-error | 6 | 6 | COPAUS0C.handleTransaction | pass |
| pf8-reposition-gnp-ge | 5 | 5 | COPAUS0C.handleTransaction | pass |
| pf8-page-gnp-system-error | 6 | 6 | COPAUS0C.handleTransaction | pass |
| select-row-4 | 3 | 3 | COPAUS0C.handleTransaction | pass |
| enter-account-probe-gnp-ends | 5 | 5 | COPAUS0C.handleTransaction | pass |
| enter-schd-tc-once | 5 | 5 | COPAUS0C.handleTransaction | pass |
| enter-schd-fails | 5 | 5 | COPAUS0C.handleTransaction | pass |
| enter-account-declined-detail | 5 | 5 | COPAUS0C.handleTransaction | pass |
| entered-with-account-id-letters | 3 | 3 | COPAUS0C.handleTransaction | pass |

## COBOL coverage (#4023)

COPAUS0C: proven on 39 scenarios, covering 20/20 paragraphs and 90/93 branches.

Live code no run reached:

- EVALUATE at line 542 in `POPULATE-AUTH-LIST`: `OTHER` never taken
- EVALUATE at line 612 in `INITIALIZE-AUTH-DATA`: `OTHER` never taken
- IF at line 668 in `RETURN-TO-PREV-SCREEN`: never true
