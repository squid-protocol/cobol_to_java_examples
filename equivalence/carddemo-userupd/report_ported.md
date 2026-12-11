# COUSR02C -- COBOL vs Java (ported), CICS

Case `carddemo-userupd`: aws-mainframe-modernization-carddemo `app/cbl/COUSR02C.cbl`, transaction CU02, clock `2022/07/18 10:30:15.00`. Each scenario is one task; its events (SEND MAP, SEND TEXT, RETURN, XCTL, ABEND) are paired in order and compared field by field -- screen DATA fields and every COMMAREA field; a SEND MAP also its attribute, colour and highlight bytes, cursor and options (X'00' and X'40' are not claimed).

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
| pf5-updates-last-name | 4 | 4 |
| pf5-updates-every-field | 4 | 4 |
| pf5-nothing-changed | 4 | 4 |
| pf5-empty-user-id | 3 | 3 |
| pf5-empty-first-name | 3 | 3 |
| pf5-empty-last-name | 3 | 3 |
| pf5-empty-password | 3 | 3 |
| pf5-empty-user-type | 3 | 3 |
| pf5-user-not-found | 4 | 4 |
| pf3-saves-and-returns | 4 | 4 |
| pf3-saves-then-xctl-fails | 5 | 5 |
| pf3-returns-to-admin-menu | 4 | 4 |
| pf4-clear | 3 | 3 |
| pf12-admin-menu | 2 | 2 |
| invalid-key | 3 | 3 |
| lookup-io-error | 3 | 3 |
| rewrite-io-error | 4 | 4 |
| short-commarea-185 | 3 | 3 |
| short-commarea-186 | 3 | 3 |
| pf5-updates-first-name-only | 4 | 4 |
| pf5-nothing-changed-fset-sent-back | 4 | 4 |
| full-commarea-carried | 3 | 3 |
| pf12-xctl-fails | 3 | 3 |
| pf3-returns-to-menu-caller | 4 | 4 |
| pf5-updates-short-user-id | 4 | 4 |

## Through the deployed entry points (java-facade, #4449)

Every scenario once more, entered through the program's Spring facade with the scenario's task handed to it through the joined region.

| scenario | events equal | total | entered by | verdict |
|---|---|---|---|---|
| first-entry | 2 | 2 | COUSR02C.handleTransaction | pass |
| first-entry-with-selected-user | 4 | 4 | COUSR02C.handleTransaction | pass |
| first-entry-selected-user-missing | 3 | 3 | COUSR02C.handleTransaction | pass |
| no-commarea | 1 | 1 | COUSR02C.handleTransaction | pass |
| enter-looks-up-user | 4 | 4 | COUSR02C.handleTransaction | pass |
| enter-empty-user-id | 3 | 3 | COUSR02C.handleTransaction | pass |
| enter-user-not-found | 3 | 3 | COUSR02C.handleTransaction | pass |
| pf5-updates-last-name | 4 | 4 | COUSR02C.handleTransaction | pass |
| pf5-updates-every-field | 4 | 4 | COUSR02C.handleTransaction | pass |
| pf5-nothing-changed | 4 | 4 | COUSR02C.handleTransaction | pass |
| pf5-empty-user-id | 3 | 3 | COUSR02C.handleTransaction | pass |
| pf5-empty-first-name | 3 | 3 | COUSR02C.handleTransaction | pass |
| pf5-empty-last-name | 3 | 3 | COUSR02C.handleTransaction | pass |
| pf5-empty-password | 3 | 3 | COUSR02C.handleTransaction | pass |
| pf5-empty-user-type | 3 | 3 | COUSR02C.handleTransaction | pass |
| pf5-user-not-found | 4 | 4 | COUSR02C.handleTransaction | pass |
| pf3-saves-and-returns | 4 | 4 | COUSR02C.handleTransaction | pass |
| pf3-saves-then-xctl-fails | 5 | 5 | COUSR02C.handleTransaction | pass |
| pf3-returns-to-admin-menu | 4 | 4 | COUSR02C.handleTransaction | pass |
| pf4-clear | 3 | 3 | COUSR02C.handleTransaction | pass |
| pf12-admin-menu | 2 | 2 | COUSR02C.handleTransaction | pass |
| invalid-key | 3 | 3 | COUSR02C.handleTransaction | pass |
| lookup-io-error | 3 | 3 | COUSR02C.handleTransaction | pass |
| rewrite-io-error | 4 | 4 | COUSR02C.handleTransaction | pass |
| short-commarea-185 | 3 | 3 | COUSR02C.handleTransaction | pass |
| short-commarea-186 | 3 | 3 | COUSR02C.handleTransaction | pass |
| pf5-updates-first-name-only | 4 | 4 | COUSR02C.handleTransaction | pass |
| pf5-nothing-changed-fset-sent-back | 4 | 4 | COUSR02C.handleTransaction | pass |
| full-commarea-carried | 3 | 3 | COUSR02C.handleTransaction | pass |
| pf12-xctl-fails | 3 | 3 | COUSR02C.handleTransaction | pass |
| pf3-returns-to-menu-caller | 4 | 4 | COUSR02C.handleTransaction | pass |
| pf5-updates-short-user-id | 4 | 4 | COUSR02C.handleTransaction | pass |

## COBOL coverage (#4023)

COUSR02C: proven on 32 scenarios, covering 11/11 paragraphs and 44/46 branches.

Live code no run reached:

- IF at line 252 in `RETURN-TO-PREV-SCREEN`: never true
- EVALUATE at line 368 in `UPDATE-USER-SEC-FILE`: `WHEN at line 377` never taken
