# LGAPVS01 -- COBOL vs Java (generated), CICS

Case `genapp-lgapvs01`: cics-genapp `base/src/lgapvs01.cbl`, transaction LGAP, clock `2026/10/01 10:30:15.00`. Each scenario is one task; its events (SEND MAP, SEND TEXT, RETURN, XCTL, ABEND) are paired in order and compared field by field -- screen DATA fields and every COMMAREA field; a SEND MAP also its attribute, colour and highlight bytes, cursor and options (X'00' and X'40' are not claimed).

Stub files, from the engine's facts: `KSDSPOLY` -> <USRHLQ>.GENAPP.KSDSPOLY key 21@0

| scenario | events equal | total |
|---|---|---|
| add-endowment | 0 | 2 |
| add-house | 0 | 2 |
| add-motor | 0 | 2 |
| add-commercial | 0 | 2 |
| add-other-type | 0 | 2 |
| add-key-zero | 0 | 2 |
| add-key-max | 0 | 2 |
| add-same-numbers-other-type | 0 | 2 |
| add-duplicate-key | 0 | 10 |
| add-io-error | 0 | 10 |
| add-nospace | 0 | 10 |
| add-short-commarea-28 | 0 | 10 |
| add-short-commarea-90 | 0 | 10 |

## COBOL coverage (#4023)

LGAPVS01: not proven; 13 scenarios cover 3/3 paragraphs and 10/11 branches.

Live code no run reached:

- IF at line 173 in `WRITE-ERROR-MESSAGE`: never false

## add-endowment: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## add-house: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## add-motor: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## add-commercial: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## add-other-type: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## add-key-zero: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## add-key-max: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## add-same-numbers-other-type: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## add-duplicate-key: differences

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

## add-io-error: differences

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

## add-nospace: differences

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

## add-short-commarea-28: differences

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

## add-short-commarea-90: differences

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
