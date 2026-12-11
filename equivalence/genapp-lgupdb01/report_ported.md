# LGUPDB01 -- COBOL vs Java (ported), CICS

Case `genapp-lgupdb01`: cics-genapp `base/src/lgupdb01.cbl`, transaction LGUP, clock `2026/10/01 10:30:15.00`. Each scenario is one task; its events (SEND MAP, SEND TEXT, RETURN, XCTL, ABEND) are paired in order and compared field by field -- screen DATA fields and every COMMAREA field; a SEND MAP also its attribute, colour and highlight bytes, cursor and options (X'00' and X'40' are not claimed).

Stub files, from the engine's facts: `KSDSPOLY` -> <USRHLQ>.GENAPP.KSDSPOLY key 21@0

| scenario | events equal | total |
|---|---|---|
| update-endowment | 4 | 4 |
| update-house | 4 | 4 |
| update-motor | 4 | 4 |
| stale-lastchanged | 4 | 4 |
| house-request-for-endowment | 2 | 2 |
| no-commarea | 5 | 5 |
| policy-not-found | 10 | 10 |
| unknown-request-id | 10 | 10 |
| endowment-request-for-house | 2 | 2 |
| motor-request-for-endowment | 10 | 10 |
| motor-update-no-row | 2 | 2 |
| open-cursor-fails | 10 | 10 |
| close-cursor-fails-501 | 2 | 2 |
| close-cursor-fails-other | 10 | 10 |
| short-commarea-open-fails | 10 | 10 |
| update-endowment--sql-lgupdb01-255 | 10 | 10 |
| update-endowment--sql-lgupdb01-230 | 12 | 12 |
| update-endowment--sql-lgupdb01-394 | 10 | 10 |
| update-endowment--sql-lgupdb01-318 | 4 | 4 |
| update-endowment--sql-lgupdb01-329 | 13 | 13 |
| update-house--sql-lgupdb01-431 | 10 | 10 |
| update-motor--sql-lgupdb01-469 | 10 | 10 |

## Through the deployed entry points (java-facade, #4449)

Every scenario once more, entered through the program's Spring facade with the scenario's task handed to it through the joined region.

| scenario | events equal | total | entered by | verdict |
|---|---|---|---|---|
| update-endowment | 4 | 4 | LGUPDB01.handleLink, LGUPVS01.handleLink | pass |
| update-house | 4 | 4 | LGUPDB01.handleLink, LGUPVS01.handleLink | pass |
| update-motor | 4 | 4 | LGUPDB01.handleLink, LGUPVS01.handleLink | pass |
| stale-lastchanged | 4 | 4 | LGUPDB01.handleLink, LGUPVS01.handleLink | pass |
| house-request-for-endowment | 2 | 2 | LGUPDB01.handleLink | pass |
| no-commarea | 5 | 5 | LGUPDB01.handleLink, LGSTSQ.handleLink | pass |
| policy-not-found | 10 | 10 | LGUPDB01.handleLink, LGUPVS01.handleLink, LGSTSQ.handleLink | pass |
| unknown-request-id | 10 | 10 | LGUPDB01.handleLink, LGUPVS01.handleLink, LGSTSQ.handleLink | pass |
| endowment-request-for-house | 2 | 2 | LGUPDB01.handleLink | pass |
| motor-request-for-endowment | 10 | 10 | LGUPDB01.handleLink, LGSTSQ.handleLink | pass |
| motor-update-no-row | 2 | 2 | LGUPDB01.handleLink | pass |
| open-cursor-fails | 10 | 10 | LGUPDB01.handleLink, LGSTSQ.handleLink | pass |
| close-cursor-fails-501 | 2 | 2 | LGUPDB01.handleLink | pass |
| close-cursor-fails-other | 10 | 10 | LGUPDB01.handleLink, LGSTSQ.handleLink | pass |
| short-commarea-open-fails | 10 | 10 | LGUPDB01.handleLink, LGSTSQ.handleLink | pass |
| update-endowment--sql-lgupdb01-255 | 10 | 10 | LGUPDB01.handleLink, LGSTSQ.handleLink | pass |
| update-endowment--sql-lgupdb01-230 | 12 | 12 | LGUPDB01.handleLink, LGSTSQ.handleLink, LGUPVS01.handleLink | pass |
| update-endowment--sql-lgupdb01-394 | 10 | 10 | LGUPDB01.handleLink, LGSTSQ.handleLink | pass |
| update-endowment--sql-lgupdb01-318 | 4 | 4 | LGUPDB01.handleLink, LGUPVS01.handleLink | pass |
| update-endowment--sql-lgupdb01-329 | 13 | 13 | LGUPDB01.handleLink, LGSTSQ.handleLink, LGUPVS01.handleLink | pass |
| update-house--sql-lgupdb01-431 | 10 | 10 | LGUPDB01.handleLink, LGSTSQ.handleLink | pass |
| update-motor--sql-lgupdb01-469 | 10 | 10 | LGUPDB01.handleLink, LGSTSQ.handleLink | pass |

## COBOL coverage (#4023)

LGUPDB01: proven on 22 scenarios, covering 9/9 paragraphs and 38/38 branches.

Dead (nothing can reach them): `MAINLINE-EXIT`.
