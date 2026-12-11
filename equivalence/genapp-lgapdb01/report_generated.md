# LGAPDB01 -- COBOL vs Java (generated), CICS

Case `genapp-lgapdb01`: cics-genapp `base/src/lgapdb01.cbl`, transaction LGAP, clock `2026/10/01 10:30:15.00`. Each scenario is one task; its events (SEND MAP, SEND TEXT, RETURN, XCTL, ABEND) are paired in order and compared field by field -- screen DATA fields and every COMMAREA field; a SEND MAP also its attribute, colour and highlight bytes, cursor and options (X'00' and X'40' are not claimed).

Stub files, from the engine's facts: `KSDSPOLY` -> <USRHLQ>.GENAPP.KSDSPOLY key 21@0

| scenario | events equal | total |
|---|---|---|
| add-house | 0 | 4 |
| add-motor | 0 | 4 |
| add-commercial | 0 | 4 |
| add-endowment | 0 | 4 |
| add-endowment-padded | 0 | 4 |
| add-endowment-short | 0 | 2 |
| unknown-request | 0 | 2 |
| no-commarea | 0 | 5 |
| policy-insert-fk-violation | 0 | 10 |

## COBOL coverage (#4023)

LGAPDB01: not proven; 9 scenarios cover 7/7 paragraphs and 24/31 branches.

Dead (nothing can reach them): `MAINLINE-EXIT`.

Live code no run reached:

- EVALUATE at line 223 in `MAINLINE`: `OTHER` never taken
- EVALUATE at line 290 in `INSERT-POLICY`: `OTHER` never taken
- IF at line 389 in `INSERT-ENDOW`: never true
- IF at line 427 in `INSERT-HOUSE`: never true
- IF at line 473 in `INSERT-MOTOR`: never true
- IF at line 547 in `INSERT-COMMERCIAL`: never true
- IF at line 581 in `WRITE-ERROR-MESSAGE`: never true

## add-house: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `LINK` | `COMMAREA` |
| 2 | (event) | `RETURN` | `None` |
| 3 | (event) | `RETURN` | `None` |
| 4 | (event) | `COMMAREA` | `None` |

## add-motor: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `LINK` | `COMMAREA` |
| 2 | (event) | `RETURN` | `None` |
| 3 | (event) | `RETURN` | `None` |
| 4 | (event) | `COMMAREA` | `None` |

## add-commercial: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `LINK` | `COMMAREA` |
| 2 | (event) | `RETURN` | `None` |
| 3 | (event) | `RETURN` | `None` |
| 4 | (event) | `COMMAREA` | `None` |

## add-endowment: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `LINK` | `COMMAREA` |
| 2 | (event) | `RETURN` | `None` |
| 3 | (event) | `RETURN` | `None` |
| 4 | (event) | `COMMAREA` | `None` |

## add-endowment-padded: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `LINK` | `COMMAREA` |
| 2 | (event) | `RETURN` | `None` |
| 3 | (event) | `RETURN` | `None` |
| 4 | (event) | `COMMAREA` | `None` |

## add-endowment-short: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## unknown-request: differences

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

## policy-insert-fk-violation: differences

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
