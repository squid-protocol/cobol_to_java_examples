# LGSTSQ -- COBOL vs Java (ported), CICS

Case `genapp-lgstsq`: cics-genapp `base/src/lgstsq.cbl`, transaction LGSQ, clock `2026/10/01 10:30:15.00`. Each scenario is one task; its events (SEND MAP, SEND TEXT, RETURN, XCTL, ABEND) are paired in order and compared field by field -- screen DATA fields and every COMMAREA field; a SEND MAP also its attribute, colour and highlight bytes, cursor and options (X'00' and X'40' are not claimed).

Stub files, from the engine's facts: 

| scenario | events equal | total |
|---|---|---|
| full-commarea | 6 | 6 |
| caller-error-record | 6 | 6 |
| short-commarea | 6 | 6 |
| tiny-commarea | 6 | 6 |
| tag-only | 6 | 6 |
| blank-text | 6 | 6 |
| full-text-bytes | 6 | 6 |
| terminal-queue-prefix | 5 | 5 |

## Through the deployed entry points (java-facade, #4449)

Every scenario once more, entered through the program's Spring facade with the scenario's task handed to it through the joined region.

| scenario | events equal | total | entered by | verdict |
|---|---|---|---|---|
| full-commarea | 6 | 6 | LGSTSQ.handleLink | pass |
| caller-error-record | 6 | 6 | LGSTSQ.handleLink | pass |
| short-commarea | 6 | 6 | LGSTSQ.handleLink | pass |
| tiny-commarea | 6 | 6 | LGSTSQ.handleLink | pass |
| tag-only | 6 | 6 | LGSTSQ.handleLink | pass |
| blank-text | 6 | 6 | LGSTSQ.handleLink | pass |
| full-text-bytes | 6 | 6 | LGSTSQ.handleLink | pass |
| terminal-queue-prefix | 5 | 5 | LGSTSQ.handleLink | pass |

## COBOL coverage (#4023)

LGSTSQ: proven on 8 scenarios, covering 1/1 paragraphs and 4/6 branches.

Dead (nothing can reach them): `A-EXIT`.

Live code no run reached:

- IF at line 68 in `MAINLINE`: never true
- IF at line 113 in `MAINLINE`: never false
