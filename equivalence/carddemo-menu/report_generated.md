# COMEN01C -- COBOL vs Java (generated), CICS

Case `carddemo-menu`: aws-mainframe-modernization-carddemo `app/cbl/COMEN01C.cbl`, transaction CM00, clock `2022/07/18 10:30:15.00`. Each scenario is one task; its events (SEND MAP, SEND TEXT, RETURN, XCTL, ABEND) are paired in order and compared field by field -- screen DATA fields and every COMMAREA field; a SEND MAP also its attribute, colour and highlight bytes, cursor and options (X'00' and X'40' are not claimed).

Stub files, from the engine's facts: 

| scenario | events equal | total |
|---|---|---|
| first-entry | 0 | 2 |
| no-commarea | 0 | 1 |
| option-1-account-view | 0 | 2 |
| option-11-installed | 0 | 2 |
| option-11-not-installed | 0 | 3 |
| option-past-the-table | 0 | 3 |
| pf3-to-signon | 0 | 2 |
| invalid-key | 0 | 3 |
| option-right-justified | 0 | 2 |
| option-9 | 0 | 2 |
| option-10 | 0 | 2 |
| last-map-carried | 0 | 2 |
| option-12-typed-over | 0 | 3 |
| option-1-xctl-fails | 0 | 3 |
| carried-commarea-fields | 0 | 2 |
| carried-customer-and-card-fields | 0 | 2 |

## COBOL coverage (#4023)

COMEN01C: not proven; 16 scenarios cover 7/7 paragraphs and 29/33 branches.

Live code no run reached:

- IF at line 136 in `PROCESS-ENTER-KEY`: never true
- EVALUATE at line 146 in `PROCESS-ENTER-KEY`: `WHEN at line 169` never taken
- EVALUATE at line 274 in `BUILD-MENU-OPTIONS`: `WHEN at line 297` never taken
- EVALUATE at line 274 in `BUILD-MENU-OPTIONS`: `OTHER` never taken

## first-entry: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `SEND-MAP` | `None` |
| 2 | (event) | `RETURN` | `None` |

## no-commarea: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `XCTL` | `None` |

## option-1-account-view: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `XCTL` | `None` |

## option-11-installed: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `XCTL` | `None` |

## option-11-not-installed: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## option-past-the-table: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## pf3-to-signon: differences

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

## option-right-justified: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `XCTL` | `None` |

## option-9: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `XCTL` | `None` |

## option-10: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `XCTL` | `None` |

## last-map-carried: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `SEND-MAP` | `None` |
| 2 | (event) | `RETURN` | `None` |

## option-12-typed-over: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## option-1-xctl-fails: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `XCTL` | `None` |
| 3 | (event) | `ABEND` | `None` |

## carried-commarea-fields: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `XCTL` | `None` |

## carried-customer-and-card-fields: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `XCTL` | `None` |
