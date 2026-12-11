# LGICDB01 -- COBOL vs Java (ported), CICS

Case `genapp-lgicdb01`: cics-genapp `base/src/lgicdb01.cbl`, transaction LGIC, clock `2026/10/01 10:30:15.00`. Each scenario is one task; its events (SEND MAP, SEND TEXT, RETURN, XCTL, ABEND) are paired in order and compared field by field -- screen DATA fields and every COMMAREA field; a SEND MAP also its attribute, colour and highlight bytes, cursor and options (X'00' and X'40' are not claimed).

Stub files, from the engine's facts: 

| scenario | events equal | total |
|---|---|---|
| customer-1 | 2 | 2 |
| customer-2-mobile-blank | 2 | 2 |
| customer-4-no-email | 2 | 2 |
| customer-7-no-phones | 2 | 2 |
| customer-9-sparse | 2 | 2 |
| customer-10-last | 2 | 2 |
| prefilled-commarea-overwritten | 2 | 2 |
| request-id-ignored | 2 | 2 |
| customer-not-found | 2 | 2 |
| customer-zero | 2 | 2 |
| customer-max-int | 2 | 2 |
| not-found-keeps-prefill | 2 | 2 |
| short-commarea | 2 | 2 |
| select-fails-deadlock | 2 | 2 |
| select-fails-other | 10 | 10 |
| select-fails-resource-unavailable | 10 | 10 |
| no-commarea | 5 | 5 |
| customer-1--sql-lgicdb01-169 | 2 | 2 |

## Through the deployed entry points (java-facade, #4449)

Every scenario once more, entered through the program's Spring facade with the scenario's task handed to it through the joined region.

| scenario | events equal | total | entered by | verdict |
|---|---|---|---|---|
| customer-1 | 2 | 2 | LGICDB01.handleLink | pass |
| customer-2-mobile-blank | 2 | 2 | LGICDB01.handleLink | pass |
| customer-4-no-email | 2 | 2 | LGICDB01.handleLink | pass |
| customer-7-no-phones | 2 | 2 | LGICDB01.handleLink | pass |
| customer-9-sparse | 2 | 2 | LGICDB01.handleLink | pass |
| customer-10-last | 2 | 2 | LGICDB01.handleLink | pass |
| prefilled-commarea-overwritten | 2 | 2 | LGICDB01.handleLink | pass |
| request-id-ignored | 2 | 2 | LGICDB01.handleLink | pass |
| customer-not-found | 2 | 2 | LGICDB01.handleLink | pass |
| customer-zero | 2 | 2 | LGICDB01.handleLink | pass |
| customer-max-int | 2 | 2 | LGICDB01.handleLink | pass |
| not-found-keeps-prefill | 2 | 2 | LGICDB01.handleLink | pass |
| short-commarea | 2 | 2 | LGICDB01.handleLink | pass |
| select-fails-deadlock | 2 | 2 | LGICDB01.handleLink | pass |
| select-fails-other | 10 | 10 | LGICDB01.handleLink, LGSTSQ.handleLink | pass |
| select-fails-resource-unavailable | 10 | 10 | LGICDB01.handleLink, LGSTSQ.handleLink | pass |
| no-commarea | 5 | 5 | LGICDB01.handleLink, LGSTSQ.handleLink | pass |
| customer-1--sql-lgicdb01-169 | 2 | 2 | LGICDB01.handleLink | pass |

## COBOL coverage (#4023)

LGICDB01: proven on 18 scenarios, covering 4/4 paragraphs and 11/12 branches.

Dead (nothing can reach them): `MAINLINE-EXIT`.

Live code no run reached:

- IF at line 231 in `WRITE-ERROR-MESSAGE`: never true
