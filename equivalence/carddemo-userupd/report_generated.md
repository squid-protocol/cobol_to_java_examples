# COUSR02C -- COBOL vs Java (generated), CICS

Case `carddemo-userupd`: aws-mainframe-modernization-carddemo `app/cbl/COUSR02C.cbl`, transaction CU02, clock `2022/07/18 10:30:15.00`. Each scenario is one task; its events (SEND MAP, SEND TEXT, RETURN, XCTL, ABEND) are paired in order and compared field by field -- screen DATA fields and every COMMAREA field; a SEND MAP also its attribute, colour and highlight bytes, cursor and options (X'00' and X'40' are not claimed).

Stub files, from the engine's facts: `USRSEC` -> AWS.M2.CARDDEMO.USRSEC.VSAM.KSDS key 8@0

| scenario | events equal | total |
|---|---|---|
| first-entry | 0 | 2 |
| first-entry-with-selected-user | 0 | 4 |
| first-entry-selected-user-missing | 0 | 3 |
| no-commarea | 0 | 1 |
| enter-looks-up-user | 0 | 4 |
| enter-empty-user-id | 0 | 3 |
| enter-user-not-found | 0 | 3 |
| pf5-updates-last-name | 0 | 4 |
| pf5-updates-every-field | 0 | 4 |
| pf5-nothing-changed | 0 | 4 |
| pf5-empty-user-id | 0 | 3 |
| pf5-empty-first-name | 0 | 3 |
| pf5-empty-last-name | 0 | 3 |
| pf5-empty-password | 0 | 3 |
| pf5-empty-user-type | 0 | 3 |
| pf5-user-not-found | 0 | 4 |
| pf3-saves-and-returns | 0 | 4 |
| pf3-saves-then-xctl-fails | 0 | 5 |
| pf3-returns-to-admin-menu | 0 | 4 |
| pf4-clear | 0 | 3 |
| pf12-admin-menu | 0 | 2 |
| invalid-key | 0 | 3 |
| lookup-io-error | 0 | 3 |
| rewrite-io-error | 0 | 4 |
| short-commarea-185 | 0 | 3 |
| short-commarea-186 | 0 | 3 |
| pf5-updates-first-name-only | 0 | 4 |
| pf5-nothing-changed-fset-sent-back | 0 | 4 |
| full-commarea-carried | 0 | 3 |
| pf12-xctl-fails | 0 | 3 |
| pf3-returns-to-menu-caller | 0 | 4 |
| pf5-updates-short-user-id | 0 | 4 |

## COBOL coverage (#4023)

COUSR02C: not proven; 32 scenarios cover 11/11 paragraphs and 44/46 branches.

Live code no run reached:

- IF at line 252 in `RETURN-TO-PREV-SCREEN`: never true
- EVALUATE at line 368 in `UPDATE-USER-SEC-FILE`: `WHEN at line 377` never taken

## first-entry: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `SEND-MAP` | `None` |
| 2 | (event) | `RETURN` | `None` |

## first-entry-with-selected-user: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `SEND-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `SEND-MAP` | `None` |
| 4 | (event) | `RETURN` | `None` |

## first-entry-selected-user-missing: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `SEND-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## no-commarea: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `XCTL` | `None` |

## enter-looks-up-user: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `SEND-MAP` | `None` |
| 4 | (event) | `RETURN` | `None` |

## enter-empty-user-id: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## enter-user-not-found: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## pf5-updates-last-name: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `SEND-MAP` | `None` |
| 4 | (event) | `RETURN` | `None` |

## pf5-updates-every-field: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `SEND-MAP` | `None` |
| 4 | (event) | `RETURN` | `None` |

## pf5-nothing-changed: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `SEND-MAP` | `None` |
| 4 | (event) | `RETURN` | `None` |

## pf5-empty-user-id: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## pf5-empty-first-name: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## pf5-empty-last-name: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## pf5-empty-password: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## pf5-empty-user-type: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## pf5-user-not-found: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `SEND-MAP` | `None` |
| 4 | (event) | `RETURN` | `None` |

## pf3-saves-and-returns: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `SEND-MAP` | `None` |
| 4 | (event) | `XCTL` | `None` |

## pf3-saves-then-xctl-fails: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `SEND-MAP` | `None` |
| 4 | (event) | `XCTL` | `None` |
| 5 | (event) | `ABEND` | `None` |

## pf3-returns-to-admin-menu: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `SEND-MAP` | `None` |
| 4 | (event) | `XCTL` | `None` |

## pf4-clear: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## pf12-admin-menu: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `XCTL` | `None` |

## invalid-key: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## lookup-io-error: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## rewrite-io-error: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `SEND-MAP` | `None` |
| 4 | (event) | `RETURN` | `None` |

## short-commarea-185: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## short-commarea-186: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## pf5-updates-first-name-only: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `SEND-MAP` | `None` |
| 4 | (event) | `RETURN` | `None` |

## pf5-nothing-changed-fset-sent-back: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `SEND-MAP` | `None` |
| 4 | (event) | `RETURN` | `None` |

## full-commarea-carried: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## pf12-xctl-fails: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `XCTL` | `None` |
| 3 | (event) | `ABEND` | `None` |

## pf3-returns-to-menu-caller: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `SEND-MAP` | `None` |
| 4 | (event) | `XCTL` | `None` |

## pf5-updates-short-user-id: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `SEND-MAP` | `None` |
| 4 | (event) | `RETURN` | `None` |

## pf5-user-not-found: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `RESP:00000001FREAS:00000003{` | `None` |

## lookup-io-error: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `RESP:00000001GREAS:00000012{` | `None` |

## rewrite-io-error: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `RESP:00000001GREAS:00000012{` | `None` |
