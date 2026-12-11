# LGUPVS01 -- COBOL vs Java (generated), CICS

Case `genapp-lgupvs01`: cics-genapp `base/src/lgupvs01.cbl`, transaction LGUP, clock `2026/10/01 10:30:15.00`. Each scenario is one task; its events (SEND MAP, SEND TEXT, RETURN, XCTL, ABEND) are paired in order and compared field by field -- screen DATA fields and every COMMAREA field; a SEND MAP also its attribute, colour and highlight bytes, cursor and options (X'00' and X'40' are not claimed).

Stub files, from the engine's facts: `KSDSPOLY` -> <USRHLQ>.GENAPP.KSDSPOLY key 21@0

| scenario | events equal | total |
|---|---|---|
| update-endowment | 0 | 2 |
| update-house | 0 | 2 |
| update-motor | 0 | 2 |
| update-commercial | 0 | 2 |
| update-other-type | 0 | 2 |
| update-blank-details | 0 | 2 |
| update-not-on-file | 0 | 9 |
| update-read-io-error | 0 | 9 |
| update-rewrite-io-error | 0 | 9 |
| update-rewrite-nospace | 0 | 9 |
| update-short-commarea-28 | 0 | 9 |
| update-short-commarea-90 | 0 | 9 |

## COBOL coverage (#4023)

LGUPVS01: not proven; 12 scenarios cover 3/3 paragraphs and 12/13 branches.

Live code no run reached:

- IF at line 191 in `WRITE-ERROR-MESSAGE`: never false

## update-endowment: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## update-house: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## update-motor: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## update-commercial: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## update-other-type: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## update-blank-details: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## update-not-on-file: differences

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
| 9 | (event) | `ABEND` | `None` |

## update-read-io-error: differences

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
| 9 | (event) | `ABEND` | `None` |

## update-rewrite-io-error: differences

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
| 9 | (event) | `ABEND` | `None` |

## update-rewrite-nospace: differences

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
| 9 | (event) | `ABEND` | `None` |

## update-short-commarea-28: differences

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
| 9 | (event) | `ABEND` | `None` |

## update-short-commarea-90: differences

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
| 9 | (event) | `ABEND` | `None` |
