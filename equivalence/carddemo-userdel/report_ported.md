# COUSR03C -- COBOL vs Java (ported), CICS

Case `carddemo-userdel`: aws-mainframe-modernization-carddemo `app/cbl/COUSR03C.cbl`, transaction CU03, clock `2022/07/18 10:30:15.00`. Each scenario is one task; its events (SEND MAP, SEND TEXT, RETURN, XCTL, ABEND) are paired in order and compared field by field -- screen DATA fields and every COMMAREA field; a SEND MAP also its attribute, colour and highlight bytes, cursor and options (X'00' and X'40' are not claimed).

Stub files, from the engine's facts: `USRSEC` -> AWS.M2.CARDDEMO.USRSEC.VSAM.KSDS key 8@0

| scenario | events equal | total |
|---|---|---|
| first-entry | 2 | 2 |
| first-entry-with-selected-user | 4 | 4 |
| first-entry-selected-user-missing | 3 | 3 |
| no-commarea | 1 | 1 |
| enter-looks-up-user | 4 | 4 |
| enter-empty-user-id | 3 | 3 |
| enter-user-not-found | 3 | 3 |
| pf5-deletes-user | 4 | 4 |
| pf5-deletes-an-admin | 4 | 4 |
| pf5-empty-user-id | 3 | 3 |
| pf5-user-not-found | 4 | 4 |
| pf5-delete-not-open | 4 | 4 |
| lookup-io-error | 3 | 3 |
| pf3-back-to-caller | 2 | 2 |
| pf3-back-to-admin-menu | 2 | 2 |
| pf4-clear | 3 | 3 |
| pf12-admin-menu | 2 | 2 |
| invalid-key | 3 | 3 |
| pf3-xctl-fails | 3 | 3 |
| pf3-xctl-not-authorised | 3 | 3 |
| no-commarea-enter | 1 | 1 |
| low-values-selected-user | 2 | 2 |
| selected-user-first-entry | 4 | 4 |
| input-lname-echoed | 4 | 4 |
| pf3-blank-to-program | 2 | 2 |
| pf5-delete-not-found | 4 | 4 |
| carried-status-selection-and-name | 4 | 4 |
| invalid-key-after-lookup | 3 | 3 |
| enter-not-found-after-lookup | 3 | 3 |
| full-commarea-carried | 3 | 3 |
| header-fields-sent-back | 3 | 3 |
| no-commarea-xctl-fails | 2 | 2 |
| pf3-back-to-custom-caller | 2 | 2 |

## Through the deployed entry points (java-facade, #4449)

Every scenario once more, entered through the program's Spring facade with the scenario's task handed to it through the joined region.

| scenario | events equal | total | entered by | verdict |
|---|---|---|---|---|
| first-entry | 2 | 2 | COUSR03C.handleTransaction | pass |
| first-entry-with-selected-user | 4 | 4 | COUSR03C.handleTransaction | pass |
| first-entry-selected-user-missing | 3 | 3 | COUSR03C.handleTransaction | pass |
| no-commarea | 1 | 1 | COUSR03C.handleTransaction | pass |
| enter-looks-up-user | 4 | 4 | COUSR03C.handleTransaction | pass |
| enter-empty-user-id | 3 | 3 | COUSR03C.handleTransaction | pass |
| enter-user-not-found | 3 | 3 | COUSR03C.handleTransaction | pass |
| pf5-deletes-user | 4 | 4 | COUSR03C.handleTransaction | pass |
| pf5-deletes-an-admin | 4 | 4 | COUSR03C.handleTransaction | pass |
| pf5-empty-user-id | 3 | 3 | COUSR03C.handleTransaction | pass |
| pf5-user-not-found | 4 | 4 | COUSR03C.handleTransaction | pass |
| pf5-delete-not-open | 4 | 4 | COUSR03C.handleTransaction | pass |
| lookup-io-error | 3 | 3 | COUSR03C.handleTransaction | pass |
| pf3-back-to-caller | 2 | 2 | COUSR03C.handleTransaction | pass |
| pf3-back-to-admin-menu | 2 | 2 | COUSR03C.handleTransaction | pass |
| pf4-clear | 3 | 3 | COUSR03C.handleTransaction | pass |
| pf12-admin-menu | 2 | 2 | COUSR03C.handleTransaction | pass |
| invalid-key | 3 | 3 | COUSR03C.handleTransaction | pass |
| pf3-xctl-fails | 3 | 3 | COUSR03C.handleTransaction | pass |
| pf3-xctl-not-authorised | 3 | 3 | COUSR03C.handleTransaction | pass |
| no-commarea-enter | 1 | 1 | COUSR03C.handleTransaction | pass |
| low-values-selected-user | 2 | 2 | COUSR03C.handleTransaction | pass |
| selected-user-first-entry | 4 | 4 | COUSR03C.handleTransaction | pass |
| input-lname-echoed | 4 | 4 | COUSR03C.handleTransaction | pass |
| pf3-blank-to-program | 2 | 2 | COUSR03C.handleTransaction | pass |
| pf5-delete-not-found | 4 | 4 | COUSR03C.handleTransaction | pass |
| carried-status-selection-and-name | 4 | 4 | COUSR03C.handleTransaction | pass |
| invalid-key-after-lookup | 3 | 3 | COUSR03C.handleTransaction | pass |
| enter-not-found-after-lookup | 3 | 3 | COUSR03C.handleTransaction | pass |
| full-commarea-carried | 3 | 3 | COUSR03C.handleTransaction | pass |
| header-fields-sent-back | 3 | 3 | COUSR03C.handleTransaction | pass |
| no-commarea-xctl-fails | 2 | 2 | COUSR03C.handleTransaction | pass |
| pf3-back-to-custom-caller | 2 | 2 | COUSR03C.handleTransaction | pass |

## COBOL coverage (#4023)

COUSR03C: proven on 33 scenarios, covering 11/11 paragraphs and 31/32 branches.

Live code no run reached:

- IF at line 199 in `RETURN-TO-PREV-SCREEN`: never true
