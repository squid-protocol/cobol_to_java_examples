# LGAPVS01 -- COBOL vs Java (ported), CICS

Case `genapp-lgapvs01`: cics-genapp `base/src/lgapvs01.cbl`, transaction LGAP, clock `2026/10/01 10:30:15.00`. Each scenario is one task; its events (SEND MAP, SEND TEXT, RETURN, XCTL, ABEND) are paired in order and compared field by field -- screen DATA fields and every COMMAREA field; a SEND MAP also its attribute, colour and highlight bytes, cursor and options (X'00' and X'40' are not claimed).

Stub files, from the engine's facts: `KSDSPOLY` -> <USRHLQ>.GENAPP.KSDSPOLY key 21@0

| scenario | events equal | total |
|---|---|---|
| add-endowment | 2 | 2 |
| add-house | 2 | 2 |
| add-motor | 2 | 2 |
| add-commercial | 2 | 2 |
| add-other-type | 2 | 2 |
| add-key-zero | 2 | 2 |
| add-key-max | 2 | 2 |
| add-same-numbers-other-type | 2 | 2 |
| add-duplicate-key | 10 | 10 |
| add-io-error | 10 | 10 |
| add-nospace | 10 | 10 |
| add-short-commarea-28 | 10 | 10 |
| add-short-commarea-90 | 10 | 10 |

## Through the deployed entry points (java-facade, #4449)

Every scenario once more, entered through the program's Spring facade with the scenario's task handed to it through the joined region.

| scenario | events equal | total | entered by | verdict |
|---|---|---|---|---|
| add-endowment | 2 | 2 | LGAPVS01.handleLink | pass |
| add-house | 2 | 2 | LGAPVS01.handleLink | pass |
| add-motor | 2 | 2 | LGAPVS01.handleLink | pass |
| add-commercial | 2 | 2 | LGAPVS01.handleLink | pass |
| add-other-type | 2 | 2 | LGAPVS01.handleLink | pass |
| add-key-zero | 2 | 2 | LGAPVS01.handleLink | pass |
| add-key-max | 2 | 2 | LGAPVS01.handleLink | pass |
| add-same-numbers-other-type | 2 | 2 | LGAPVS01.handleLink | pass |
| add-duplicate-key | 10 | 10 | LGAPVS01.handleLink, LGSTSQ.handleLink | pass |
| add-io-error | 10 | 10 | LGAPVS01.handleLink, LGSTSQ.handleLink | pass |
| add-nospace | 10 | 10 | LGAPVS01.handleLink, LGSTSQ.handleLink | pass |
| add-short-commarea-28 | 10 | 10 | LGAPVS01.handleLink, LGSTSQ.handleLink | pass |
| add-short-commarea-90 | 10 | 10 | LGAPVS01.handleLink, LGSTSQ.handleLink | pass |

## COBOL coverage (#4023)

LGAPVS01: proven on 13 scenarios, covering 3/3 paragraphs and 10/11 branches.

Live code no run reached:

- IF at line 173 in `WRITE-ERROR-MESSAGE`: never false
