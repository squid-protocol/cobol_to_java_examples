# LGAPDB01 -- COBOL vs Java (ported), CICS

Case `genapp-lgapdb01`: cics-genapp `base/src/lgapdb01.cbl`, transaction LGAP, clock `2026/10/01 10:30:15.00`. Each scenario is one task; its events (SEND MAP, SEND TEXT, RETURN, XCTL, ABEND) are paired in order and compared field by field -- screen DATA fields and every COMMAREA field; a SEND MAP also its attribute, colour and highlight bytes, cursor and options (X'00' and X'40' are not claimed).

Stub files, from the engine's facts: `KSDSPOLY` -> <USRHLQ>.GENAPP.KSDSPOLY key 21@0

| scenario | events equal | total |
|---|---|---|
| add-house | 4 | 4 |
| add-motor | 4 | 4 |
| add-commercial | 4 | 4 |
| add-endowment | 4 | 4 |
| add-endowment-padded | 4 | 4 |
| add-endowment-short | 2 | 2 |
| unknown-request | 2 | 2 |
| no-commarea | 5 | 5 |
| policy-insert-fk-violation | 10 | 10 |
| add-house--sql-lgapdb01-268 | 10 | 10 |
| add-house--sql-lgapdb01-316 | 4 | 4 |
| add-house--sql-lgapdb01-409 | 9 | 9 |
| add-motor--sql-lgapdb01-449 | 9 | 9 |
| add-commercial--sql-lgapdb01-499 | 9 | 9 |
| add-endowment--sql-lgapdb01-368 | 9 | 9 |
| add-endowment-padded--sql-lgapdb01-346 | 9 | 9 |

## Through the deployed entry points (java-facade, #4449)

Every scenario once more, entered through the program's Spring facade with the scenario's task handed to it through the joined region.

| scenario | events equal | total | entered by | verdict |
|---|---|---|---|---|
| add-house | 4 | 4 | LGAPDB01.handleLink, LGAPVS01.handleLink | pass |
| add-motor | 4 | 4 | LGAPDB01.handleLink, LGAPVS01.handleLink | pass |
| add-commercial | 4 | 4 | LGAPDB01.handleLink, LGAPVS01.handleLink | pass |
| add-endowment | 4 | 4 | LGAPDB01.handleLink, LGAPVS01.handleLink | pass |
| add-endowment-padded | 4 | 4 | LGAPDB01.handleLink, LGAPVS01.handleLink | pass |
| add-endowment-short | 2 | 2 | LGAPDB01.handleLink | pass |
| unknown-request | 2 | 2 | LGAPDB01.handleLink | pass |
| no-commarea | 5 | 5 | LGAPDB01.handleLink, LGSTSQ.handleLink | pass |
| policy-insert-fk-violation | 10 | 10 | LGAPDB01.handleLink, LGSTSQ.handleLink | pass |
| add-house--sql-lgapdb01-268 | 10 | 10 | LGAPDB01.handleLink, LGSTSQ.handleLink | pass |
| add-house--sql-lgapdb01-316 | 4 | 4 | LGAPDB01.handleLink, LGAPVS01.handleLink | pass |
| add-house--sql-lgapdb01-409 | 9 | 9 | LGAPDB01.handleLink, LGSTSQ.handleLink | pass |
| add-motor--sql-lgapdb01-449 | 9 | 9 | LGAPDB01.handleLink, LGSTSQ.handleLink | pass |
| add-commercial--sql-lgapdb01-499 | 9 | 9 | LGAPDB01.handleLink, LGSTSQ.handleLink | pass |
| add-endowment--sql-lgapdb01-368 | 9 | 9 | LGAPDB01.handleLink, LGSTSQ.handleLink | pass |
| add-endowment-padded--sql-lgapdb01-346 | 9 | 9 | LGAPDB01.handleLink, LGSTSQ.handleLink | pass |

## COBOL coverage (#4023)

LGAPDB01: proven on 16 scenarios, covering 7/7 paragraphs and 29/31 branches.

Dead (nothing can reach them): `MAINLINE-EXIT`.

Live code no run reached:

- EVALUATE at line 223 in `MAINLINE`: `OTHER` never taken
- IF at line 581 in `WRITE-ERROR-MESSAGE`: never true
