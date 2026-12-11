# LGUPVS01 -- COBOL vs Java (ported), CICS

Case `genapp-lgupvs01`: cics-genapp `base/src/lgupvs01.cbl`, transaction LGUP, clock `2026/10/01 10:30:15.00`. Each scenario is one task; its events (SEND MAP, SEND TEXT, RETURN, XCTL, ABEND) are paired in order and compared field by field -- screen DATA fields and every COMMAREA field; a SEND MAP also its attribute, colour and highlight bytes, cursor and options (X'00' and X'40' are not claimed).

Stub files, from the engine's facts: `KSDSPOLY` -> <USRHLQ>.GENAPP.KSDSPOLY key 21@0

| scenario | events equal | total |
|---|---|---|
| update-endowment | 2 | 2 |
| update-house | 2 | 2 |
| update-motor | 2 | 2 |
| update-commercial | 2 | 2 |
| update-other-type | 2 | 2 |
| update-blank-details | 2 | 2 |
| update-not-on-file | 9 | 9 |
| update-read-io-error | 9 | 9 |
| update-rewrite-io-error | 9 | 9 |
| update-rewrite-nospace | 9 | 9 |
| update-short-commarea-28 | 9 | 9 |
| update-short-commarea-90 | 9 | 9 |

## Through the deployed entry points (java-facade, #4449)

Every scenario once more, entered through the program's Spring facade with the scenario's task handed to it through the joined region.

| scenario | events equal | total | entered by | verdict |
|---|---|---|---|---|
| update-endowment | 2 | 2 | LGUPVS01.handleLink | pass |
| update-house | 2 | 2 | LGUPVS01.handleLink | pass |
| update-motor | 2 | 2 | LGUPVS01.handleLink | pass |
| update-commercial | 2 | 2 | LGUPVS01.handleLink | pass |
| update-other-type | 2 | 2 | LGUPVS01.handleLink | pass |
| update-blank-details | 2 | 2 | LGUPVS01.handleLink | pass |
| update-not-on-file | 9 | 9 | LGUPVS01.handleLink, LGSTSQ.handleLink | pass |
| update-read-io-error | 9 | 9 | LGUPVS01.handleLink, LGSTSQ.handleLink | pass |
| update-rewrite-io-error | 9 | 9 | LGUPVS01.handleLink, LGSTSQ.handleLink | pass |
| update-rewrite-nospace | 9 | 9 | LGUPVS01.handleLink, LGSTSQ.handleLink | pass |
| update-short-commarea-28 | 9 | 9 | LGUPVS01.handleLink, LGSTSQ.handleLink | pass |
| update-short-commarea-90 | 9 | 9 | LGUPVS01.handleLink, LGSTSQ.handleLink | pass |

## COBOL coverage (#4023)

LGUPVS01: proven on 12 scenarios, covering 3/3 paragraphs and 12/13 branches.

Live code no run reached:

- IF at line 191 in `WRITE-ERROR-MESSAGE`: never false
