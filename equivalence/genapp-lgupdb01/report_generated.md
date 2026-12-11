# LGUPDB01 -- COBOL vs Java (generated), CICS

Case `genapp-lgupdb01`: cics-genapp `base/src/lgupdb01.cbl`, transaction LGUP, clock `2026/10/01 10:30:15.00`. Each scenario is one task; its events (SEND MAP, SEND TEXT, RETURN, XCTL, ABEND) are paired in order and compared field by field -- screen DATA fields and every COMMAREA field; a SEND MAP also its attribute, colour and highlight bytes, cursor and options (X'00' and X'40' are not claimed).

Stub files, from the engine's facts: `KSDSPOLY` -> <USRHLQ>.GENAPP.KSDSPOLY key 21@0

| scenario | events equal | total |
|---|---|---|
| update-endowment | 0 | 4 |
| update-house | 0 | 4 |
| update-motor | 0 | 4 |
| stale-lastchanged | 0 | 4 |
| house-request-for-endowment | 0 | 2 |
| no-commarea | 0 | 5 |
| policy-not-found | 0 | 10 |
| unknown-request-id | 0 | 10 |
| endowment-request-for-house | 0 | 2 |
| motor-request-for-endowment | 0 | 10 |
| motor-update-no-row | 0 | 2 |
| open-cursor-fails | 0 | 10 |
| close-cursor-fails-501 | 0 | 2 |
| close-cursor-fails-other | 0 | 10 |
| short-commarea-open-fails | 0 | 10 |

## COBOL coverage (#4023)

LGUPDB01: not proven; 15 scenarios cover 9/9 paragraphs and 33/38 branches.

Dead (nothing can reach them): `MAINLINE-EXIT`.

Live code no run reached:

- EVALUATE at line 259 in `UPDATE-POLICY-DB2-INFO`: `WHEN at line 262` never taken
- IF at line 336 in `UPDATE-POLICY-DB2-INFO`: never true
- IF at line 351 in `UPDATE-POLICY-DB2-INFO`: never false
- IF at line 410 in `UPDATE-ENDOW-DB2-INFO`: never false
- IF at line 446 in `UPDATE-HOUSE-DB2-INFO`: never false

## update-endowment: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `LINK` | `COMMAREA` |
| 2 | (event) | `RETURN` | `None` |
| 3 | (event) | `RETURN` | `None` |
| 4 | (event) | `COMMAREA` | `None` |

## update-house: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `LINK` | `COMMAREA` |
| 2 | (event) | `RETURN` | `None` |
| 3 | (event) | `RETURN` | `None` |
| 4 | (event) | `COMMAREA` | `None` |

## update-motor: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `LINK` | `COMMAREA` |
| 2 | (event) | `RETURN` | `None` |
| 3 | (event) | `RETURN` | `None` |
| 4 | (event) | `COMMAREA` | `None` |

## stale-lastchanged: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `LINK` | `COMMAREA` |
| 2 | (event) | `RETURN` | `None` |
| 3 | (event) | `RETURN` | `None` |
| 4 | (event) | `COMMAREA` | `None` |

## house-request-for-endowment: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## no-commarea: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `LINK` | `None` |
| 2 | (event) | `WRITEQ-TD` | `None` |
| 3 | (event) | `WRITEQ-TS` | `None` |
| 4 | (event) | `RETURN` | `None` |
| 5 | (event) | `ABEND` | `None` |

## policy-not-found: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `LINK` | `COMMAREA` |
| 2 | (event) | `LINK` | `None` |
| 3 | (event) | `WRITEQ-TD` | `None` |
| 4 | (event) | `WRITEQ-TS` | `None` |
| 5 | (event) | `RETURN` | `None` |
| 6 | (event) | `LINK` | `None` |
| 7 | (event) | `WRITEQ-TD` | `None` |
| 8 | (event) | `WRITEQ-TS` | `None` |
| 9 | (event) | `RETURN` | `None` |
| 10 | (event) | `ABEND` | `None` |

## unknown-request-id: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `LINK` | `COMMAREA` |
| 2 | (event) | `LINK` | `None` |
| 3 | (event) | `WRITEQ-TD` | `None` |
| 4 | (event) | `WRITEQ-TS` | `None` |
| 5 | (event) | `RETURN` | `None` |
| 6 | (event) | `LINK` | `None` |
| 7 | (event) | `WRITEQ-TD` | `None` |
| 8 | (event) | `WRITEQ-TS` | `None` |
| 9 | (event) | `RETURN` | `None` |
| 10 | (event) | `ABEND` | `None` |

## endowment-request-for-house: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## motor-request-for-endowment: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `LINK` | `COMMAREA` |
| 2 | (event) | `WRITEQ-TD` | `None` |
| 3 | (event) | `WRITEQ-TS` | `None` |
| 4 | (event) | `RETURN` | `None` |
| 5 | (event) | `LINK` | `None` |
| 6 | (event) | `WRITEQ-TD` | `None` |
| 7 | (event) | `WRITEQ-TS` | `None` |
| 8 | (event) | `RETURN` | `None` |
| 9 | (event) | `RETURN` | `None` |
| 10 | (event) | `COMMAREA` | `None` |

## motor-update-no-row: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `None` |
| 2 | (event) | `COMMAREA` | `None` |

## open-cursor-fails: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `LINK` | `None` |
| 2 | (event) | `WRITEQ-TD` | `None` |
| 3 | (event) | `WRITEQ-TS` | `None` |
| 4 | (event) | `RETURN` | `None` |
| 5 | (event) | `LINK` | `None` |
| 6 | (event) | `WRITEQ-TD` | `None` |
| 7 | (event) | `WRITEQ-TS` | `None` |
| 8 | (event) | `RETURN` | `None` |
| 9 | (event) | `RETURN` | `None` |
| 10 | (event) | `COMMAREA` | `None` |

## close-cursor-fails-501: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `None` |
| 2 | (event) | `COMMAREA` | `None` |

## close-cursor-fails-other: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `LINK` | `None` |
| 2 | (event) | `WRITEQ-TD` | `None` |
| 3 | (event) | `WRITEQ-TS` | `None` |
| 4 | (event) | `RETURN` | `None` |
| 5 | (event) | `LINK` | `None` |
| 6 | (event) | `WRITEQ-TD` | `None` |
| 7 | (event) | `WRITEQ-TS` | `None` |
| 8 | (event) | `RETURN` | `None` |
| 9 | (event) | `RETURN` | `None` |
| 10 | (event) | `COMMAREA` | `None` |

## short-commarea-open-fails: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `LINK` | `None` |
| 2 | (event) | `WRITEQ-TD` | `None` |
| 3 | (event) | `WRITEQ-TS` | `None` |
| 4 | (event) | `RETURN` | `None` |
| 5 | (event) | `LINK` | `None` |
| 6 | (event) | `WRITEQ-TD` | `None` |
| 7 | (event) | `WRITEQ-TS` | `None` |
| 8 | (event) | `RETURN` | `None` |
| 9 | (event) | `RETURN` | `None` |
| 10 | (event) | `COMMAREA` | `None` |
