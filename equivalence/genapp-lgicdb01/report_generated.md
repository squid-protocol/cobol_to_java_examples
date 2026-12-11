# LGICDB01 -- COBOL vs Java (generated), CICS

Case `genapp-lgicdb01`: cics-genapp `base/src/lgicdb01.cbl`, transaction LGIC, clock `2026/10/01 10:30:15.00`. Each scenario is one task; its events (SEND MAP, SEND TEXT, RETURN, XCTL, ABEND) are paired in order and compared field by field -- screen DATA fields and every COMMAREA field; a SEND MAP also its attribute, colour and highlight bytes, cursor and options (X'00' and X'40' are not claimed).

Stub files, from the engine's facts: 

| scenario | events equal | total |
|---|---|---|
| customer-1 | 0 | 2 |
| customer-2-mobile-blank | 0 | 2 |
| customer-4-no-email | 0 | 2 |
| customer-7-no-phones | 0 | 2 |
| customer-9-sparse | 0 | 2 |
| customer-10-last | 0 | 2 |
| prefilled-commarea-overwritten | 0 | 2 |
| request-id-ignored | 0 | 2 |
| customer-not-found | 0 | 2 |
| customer-zero | 0 | 2 |
| customer-max-int | 0 | 2 |
| not-found-keeps-prefill | 0 | 2 |
| short-commarea | 0 | 2 |
| select-fails-deadlock | 0 | 2 |
| select-fails-other | 0 | 10 |
| select-fails-resource-unavailable | 0 | 10 |
| no-commarea | 0 | 5 |

## COBOL coverage (#4023)

LGICDB01: not proven; 17 scenarios cover 4/4 paragraphs and 11/12 branches.

Dead (nothing can reach them): `MAINLINE-EXIT`.

Live code no run reached:

- IF at line 231 in `WRITE-ERROR-MESSAGE`: never true

## customer-1: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## customer-2-mobile-blank: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## customer-4-no-email: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## customer-7-no-phones: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## customer-9-sparse: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## customer-10-last: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## prefilled-commarea-overwritten: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## request-id-ignored: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## customer-not-found: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## customer-zero: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## customer-max-int: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## not-found-keeps-prefill: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## short-commarea: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## select-fails-deadlock: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `None` |
| 2 | (event) | `COMMAREA` | `None` |

## select-fails-other: differences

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

## select-fails-resource-unavailable: differences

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

## no-commarea: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `LINK` | `COMMAREA` |
| 2 | (event) | `WRITEQ-TD` | `None` |
| 3 | (event) | `WRITEQ-TS` | `None` |
| 4 | (event) | `RETURN` | `None` |
| 5 | (event) | `ABEND` | `None` |
