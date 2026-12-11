# LGSTSQ -- COBOL vs Java (generated), CICS

Case `genapp-lgstsq`: cics-genapp `base/src/lgstsq.cbl`, transaction LGSQ, clock `2026/10/01 10:30:15.00`. Each scenario is one task; its events (SEND MAP, SEND TEXT, RETURN, XCTL, ABEND) are paired in order and compared field by field -- screen DATA fields and every COMMAREA field; a SEND MAP also its attribute, colour and highlight bytes, cursor and options (X'00' and X'40' are not claimed).

Stub files, from the engine's facts: 

| scenario | events equal | total |
|---|---|---|
| full-commarea | 0 | 6 |
| caller-error-record | 0 | 6 |
| short-commarea | 0 | 6 |
| tiny-commarea | 0 | 6 |
| tag-only | 0 | 6 |
| blank-text | 0 | 6 |
| full-text-bytes | 0 | 6 |
| terminal-queue-prefix | 0 | 5 |

## COBOL coverage (#4023)

LGSTSQ: not proven; 8 scenarios cover 1/1 paragraphs and 4/6 branches.

Dead (nothing can reach them): `A-EXIT`.

Live code no run reached:

- IF at line 68 in `MAINLINE`: never true
- IF at line 113 in `MAINLINE`: never false

## full-commarea: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE` | `COMMAREA` |
| 2 | (event) | `WRITEQ-TD` | `None` |
| 3 | (event) | `WRITEQ-TS` | `None` |
| 4 | (event) | `SEND-TEXT` | `None` |
| 5 | (event) | `RETURN` | `None` |
| 6 | (event) | `COMMAREA` | `None` |

## caller-error-record: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE` | `COMMAREA` |
| 2 | (event) | `WRITEQ-TD` | `None` |
| 3 | (event) | `WRITEQ-TS` | `None` |
| 4 | (event) | `SEND-TEXT` | `None` |
| 5 | (event) | `RETURN` | `None` |
| 6 | (event) | `COMMAREA` | `None` |

## short-commarea: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE` | `COMMAREA` |
| 2 | (event) | `WRITEQ-TD` | `None` |
| 3 | (event) | `WRITEQ-TS` | `None` |
| 4 | (event) | `SEND-TEXT` | `None` |
| 5 | (event) | `RETURN` | `None` |
| 6 | (event) | `COMMAREA` | `None` |

## tiny-commarea: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE` | `COMMAREA` |
| 2 | (event) | `WRITEQ-TD` | `None` |
| 3 | (event) | `WRITEQ-TS` | `None` |
| 4 | (event) | `SEND-TEXT` | `None` |
| 5 | (event) | `RETURN` | `None` |
| 6 | (event) | `COMMAREA` | `None` |

## tag-only: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE` | `COMMAREA` |
| 2 | (event) | `WRITEQ-TD` | `None` |
| 3 | (event) | `WRITEQ-TS` | `None` |
| 4 | (event) | `SEND-TEXT` | `None` |
| 5 | (event) | `RETURN` | `None` |
| 6 | (event) | `COMMAREA` | `None` |

## blank-text: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE` | `COMMAREA` |
| 2 | (event) | `WRITEQ-TD` | `None` |
| 3 | (event) | `WRITEQ-TS` | `None` |
| 4 | (event) | `SEND-TEXT` | `None` |
| 5 | (event) | `RETURN` | `None` |
| 6 | (event) | `COMMAREA` | `None` |

## full-text-bytes: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE` | `COMMAREA` |
| 2 | (event) | `WRITEQ-TD` | `None` |
| 3 | (event) | `WRITEQ-TS` | `None` |
| 4 | (event) | `SEND-TEXT` | `None` |
| 5 | (event) | `RETURN` | `None` |
| 6 | (event) | `COMMAREA` | `None` |

## terminal-queue-prefix: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE` | `None` |
| 2 | (event) | `WRITEQ-TD` | `None` |
| 3 | (event) | `WRITEQ-TS` | `None` |
| 4 | (event) | `SEND-TEXT` | `None` |
| 5 | (event) | `RETURN` | `None` |
