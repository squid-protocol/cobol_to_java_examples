# COPAUA0C -- COBOL vs Java (ported), CICS

Case `carddemo-copaua0c`: aws-mainframe-modernization-carddemo `app/app-authorization-ims-db2-mq/cbl/COPAUA0C.cbl`, transaction CP00, clock `2022/07/18 10:30:15.00`. Each scenario is one task; its events (SEND MAP, SEND TEXT, RETURN, XCTL, ABEND) are paired in order and compared field by field -- screen DATA fields and every COMMAREA field; a SEND MAP also its attribute, colour and highlight bytes, cursor and options (X'00' and X'40' are not claimed).

Stub files, from the engine's facts: `ACCTDAT` -> AWS.M2.CARDDEMO.ACCTDATA.VSAM.KSDS key 11@0; `CCXREF` -> AWS.M2.CARDDEMO.CARDXREF.VSAM.KSDS key 16@0; `CUSTDAT` -> AWS.M2.CARDDEMO.CUSTDATA.VSAM.KSDS key 9@0

| scenario | events equal | total |
|---|---|---|
| no-request | 7 | 7 |
| approve-summary-found | 10 | 10 |
| schd-already-held | 10 | 10 |
| decline-insufficient-funds | 10 | 10 |
| approve-no-summary | 10 | 10 |
| decline-no-summary-over-account-limit | 10 | 10 |
| card-not-in-xref | 11 | 11 |
| account-not-in-master | 11 | 11 |
| customer-not-in-master | 11 | 11 |
| same-account-twice | 12 | 12 |
| amount-without-decimals | 10 | 10 |
| amount-with-sign | 10 | 10 |
| three-requests-mixed | 17 | 17 |
| read-xref-io-error | 8 | 8 |
| read-acct-io-error | 8 | 8 |
| read-cust-io-error | 8 | 8 |
| no-trigger-data | 6 | 6 |
| no-reply-queue | 9 | 9 |
| gu-summary-bad-status | 8 | 8 |
| repl-summary-fails | 9 | 9 |
| request-longer-than-buffer | 8 | 8 |
| schd-held-after-term | 8 | 8 |
| open-request-queue-fails | 6 | 6 |
| get-request-fails | 8 | 8 |
| close-request-queue-fails | 11 | 11 |
| five-hundred-one-requests | 2010 | 2010 |

## Through the deployed entry points (java-facade, #4449)

Every scenario once more, entered through the program's Spring facade with the scenario's task handed to it through the joined region.

| scenario | events equal | total | entered by | verdict |
|---|---|---|---|---|
| no-request | 7 | 7 | COPAUA0C.handleTransaction | pass |
| approve-summary-found | 10 | 10 | COPAUA0C.handleTransaction | pass |
| schd-already-held | 10 | 10 | COPAUA0C.handleTransaction | pass |
| decline-insufficient-funds | 10 | 10 | COPAUA0C.handleTransaction | pass |
| approve-no-summary | 10 | 10 | COPAUA0C.handleTransaction | pass |
| decline-no-summary-over-account-limit | 10 | 10 | COPAUA0C.handleTransaction | pass |
| card-not-in-xref | 11 | 11 | COPAUA0C.handleTransaction | pass |
| account-not-in-master | 11 | 11 | COPAUA0C.handleTransaction | pass |
| customer-not-in-master | 11 | 11 | COPAUA0C.handleTransaction | pass |
| same-account-twice | 12 | 12 | COPAUA0C.handleTransaction | pass |
| amount-without-decimals | 10 | 10 | COPAUA0C.handleTransaction | pass |
| amount-with-sign | 10 | 10 | COPAUA0C.handleTransaction | pass |
| three-requests-mixed | 17 | 17 | COPAUA0C.handleTransaction | pass |
| read-xref-io-error | 8 | 8 | COPAUA0C.handleTransaction | pass |
| read-acct-io-error | 8 | 8 | COPAUA0C.handleTransaction | pass |
| read-cust-io-error | 8 | 8 | COPAUA0C.handleTransaction | pass |
| no-trigger-data | 6 | 6 | COPAUA0C.handleTransaction | pass |
| no-reply-queue | 9 | 9 | COPAUA0C.handleTransaction | pass |
| gu-summary-bad-status | 8 | 8 | COPAUA0C.handleTransaction | pass |
| repl-summary-fails | 9 | 9 | COPAUA0C.handleTransaction | pass |
| request-longer-than-buffer | 8 | 8 | COPAUA0C.handleTransaction | pass |
| schd-held-after-term | 8 | 8 | COPAUA0C.handleTransaction | pass |
| open-request-queue-fails | 6 | 6 | COPAUA0C.handleTransaction | pass |
| get-request-fails | 8 | 8 | COPAUA0C.handleTransaction | pass |
| close-request-queue-fails | 11 | 11 | COPAUA0C.handleTransaction | pass |
| five-hundred-one-requests | 2010 | 2010 | COPAUA0C.handleTransaction | pass |

## COBOL coverage (#4023)

COPAUA0C: proven on 26 scenarios, covering 41/41 paragraphs and 66/71 branches.

Dead (nothing can reach them): `9500-EXIT`, `9990-EXIT`.

Live code no run reached:

- EVALUATE at line 700 in `6000-MAKE-DECISION`: `WHEN at line 707` never taken
- EVALUATE at line 700 in `6000-MAKE-DECISION`: `WHEN at line 709` never taken
- EVALUATE at line 700 in `6000-MAKE-DECISION`: `WHEN at line 711` never taken
- EVALUATE at line 700 in `6000-MAKE-DECISION`: `WHEN at line 713` never taken
- EVALUATE at line 700 in `6000-MAKE-DECISION`: `OTHER` never taken
