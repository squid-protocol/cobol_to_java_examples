# COUSR01C -- COBOL vs Java (ported), CICS

Case `carddemo-useradd`: aws-mainframe-modernization-carddemo `app/cbl/COUSR01C.cbl`, transaction CU01, clock `2022/07/18 10:30:15.00`. Each scenario is one task; its events (SEND MAP, SEND TEXT, RETURN, XCTL, ABEND) are paired in order and compared field by field -- screen DATA fields and every COMMAREA field; a SEND MAP also its attribute, colour and highlight bytes, cursor and options (X'00' and X'40' are not claimed).

Stub files, from the engine's facts: `USRSEC` -> AWS.M2.CARDDEMO.USRSEC.VSAM.KSDS key 8@0

| scenario | events equal | total |
|---|---|---|
| first-entry | 2 | 2 |
| no-commarea | 1 | 1 |
| add-user | 3 | 3 |
| duplicate-user | 3 | 3 |
| empty-first-name | 3 | 3 |
| empty-last-name | 3 | 3 |
| empty-user-id | 3 | 3 |
| empty-password | 3 | 3 |
| empty-user-type | 3 | 3 |
| pf3-back-to-admin | 2 | 2 |
| pf4-clear | 3 | 3 |
| invalid-key | 3 | 3 |
| write-io-error | 3 | 3 |
| pf3-blank-to-program | 2 | 2 |
| pf3-low-values-to-program | 2 | 2 |
| input-screen-with-errmsg | 3 | 3 |
| carried-status-and-last-map | 3 | 3 |
| short-user-id | 3 | 3 |
| pf3-commarea-without-to-program | 2 | 2 |
| pf3-carried-customer-name | 2 | 2 |
| short-commarea-147 | 3 | 3 |
| short-commarea-150 | 3 | 3 |
| pf3-xctl-fails | 3 | 3 |
| full-commarea-carried | 3 | 3 |
| no-commarea-xctl-fails | 2 | 2 |

## Through the deployed entry points (java-facade, #4449)

Every scenario once more, entered through the program's Spring facade with the scenario's task handed to it through the joined region.

| scenario | events equal | total | entered by | verdict |
|---|---|---|---|---|
| first-entry | 2 | 2 | COUSR01C.handleTransaction | pass |
| no-commarea | 1 | 1 | COUSR01C.handleTransaction | pass |
| add-user | 3 | 3 | COUSR01C.handleTransaction | pass |
| duplicate-user | 3 | 3 | COUSR01C.handleTransaction | pass |
| empty-first-name | 3 | 3 | COUSR01C.handleTransaction | pass |
| empty-last-name | 3 | 3 | COUSR01C.handleTransaction | pass |
| empty-user-id | 3 | 3 | COUSR01C.handleTransaction | pass |
| empty-password | 3 | 3 | COUSR01C.handleTransaction | pass |
| empty-user-type | 3 | 3 | COUSR01C.handleTransaction | pass |
| pf3-back-to-admin | 2 | 2 | COUSR01C.handleTransaction | pass |
| pf4-clear | 3 | 3 | COUSR01C.handleTransaction | pass |
| invalid-key | 3 | 3 | COUSR01C.handleTransaction | pass |
| write-io-error | 3 | 3 | COUSR01C.handleTransaction | pass |
| pf3-blank-to-program | 2 | 2 | COUSR01C.handleTransaction | pass |
| pf3-low-values-to-program | 2 | 2 | COUSR01C.handleTransaction | pass |
| input-screen-with-errmsg | 3 | 3 | COUSR01C.handleTransaction | pass |
| carried-status-and-last-map | 3 | 3 | COUSR01C.handleTransaction | pass |
| short-user-id | 3 | 3 | COUSR01C.handleTransaction | pass |
| pf3-commarea-without-to-program | 2 | 2 | COUSR01C.handleTransaction | pass |
| pf3-carried-customer-name | 2 | 2 | COUSR01C.handleTransaction | pass |
| short-commarea-147 | 3 | 3 | COUSR01C.handleTransaction | pass |
| short-commarea-150 | 3 | 3 | COUSR01C.handleTransaction | pass |
| pf3-xctl-fails | 3 | 3 | COUSR01C.handleTransaction | pass |
| full-commarea-carried | 3 | 3 | COUSR01C.handleTransaction | pass |
| no-commarea-xctl-fails | 2 | 2 | COUSR01C.handleTransaction | pass |

## COBOL coverage (#4023)

COUSR01C: proven on 25 scenarios, covering 9/9 paragraphs and 20/21 branches.

Live code no run reached:

- IF at line 167 in `RETURN-TO-PREV-SCREEN`: never true
