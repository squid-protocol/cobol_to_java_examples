# COSGN00C -- COBOL vs Java (ported), CICS

Case `carddemo-signon`: aws-mainframe-modernization-carddemo `app/cbl/COSGN00C.cbl`, transaction CC00, clock `2022/07/18 10:30:15.00`. Each scenario is one task; its events (SEND MAP, SEND TEXT, RETURN, XCTL, ABEND) are paired in order and compared field by field -- screen DATA fields and every COMMAREA field; a SEND MAP also its attribute, colour and highlight bytes, cursor and options (X'00' and X'40' are not claimed).

Stub files, from the engine's facts: `USRSEC` -> AWS.M2.CARDDEMO.USRSEC.VSAM.KSDS key 8@0

| scenario | events equal | total |
|---|---|---|
| first-entry | 2 | 2 |
| admin-signs-on | 2 | 2 |
| user-signs-on | 2 | 2 |
| lowercase-credentials | 2 | 2 |
| wrong-password | 3 | 3 |
| user-not-found | 3 | 3 |
| user-id-empty | 3 | 3 |
| password-empty | 3 | 3 |
| both-empty | 3 | 3 |
| pf3-thank-you | 2 | 2 |
| invalid-key | 2 | 2 |
| pf4-invalid-key | 2 | 2 |
| admin-xctl-not-authorised | 3 | 3 |
| user-xctl-not-authorised | 3 | 3 |
| user-signs-on-short-commarea | 2 | 2 |
| user-file-io-error | 3 | 3 |
| eibcalen-zero-with-commarea | 2 | 2 |
| sysid-sent | 3 | 3 |
| lowercase-z-credentials | 2 | 2 |
| uppercase-z-credentials | 2 | 2 |
| admin-xctl-fails | 3 | 3 |
| user-xctl-fails | 3 | 3 |

## Through the deployed entry points (java-facade, #4449)

Every scenario once more, entered through the program's Spring facade with the scenario's task handed to it through the joined region.

| scenario | events equal | total | entered by | verdict |
|---|---|---|---|---|
| first-entry | 2 | 2 | COSGN00C.handleTransaction | pass |
| admin-signs-on | 2 | 2 | COSGN00C.handleTransaction | pass |
| user-signs-on | 2 | 2 | COSGN00C.handleTransaction | pass |
| lowercase-credentials | 2 | 2 | COSGN00C.handleTransaction | pass |
| wrong-password | 3 | 3 | COSGN00C.handleTransaction | pass |
| user-not-found | 3 | 3 | COSGN00C.handleTransaction | pass |
| user-id-empty | 3 | 3 | COSGN00C.handleTransaction | pass |
| password-empty | 3 | 3 | COSGN00C.handleTransaction | pass |
| both-empty | 3 | 3 | COSGN00C.handleTransaction | pass |
| pf3-thank-you | 2 | 2 | COSGN00C.handleTransaction | pass |
| invalid-key | 2 | 2 | COSGN00C.handleTransaction | pass |
| pf4-invalid-key | 2 | 2 | COSGN00C.handleTransaction | pass |
| admin-xctl-not-authorised | 3 | 3 | COSGN00C.handleTransaction | pass |
| user-xctl-not-authorised | 3 | 3 | COSGN00C.handleTransaction | pass |
| user-signs-on-short-commarea | 2 | 2 | COSGN00C.handleTransaction | pass |
| user-file-io-error | 3 | 3 | COSGN00C.handleTransaction | pass |
| eibcalen-zero-with-commarea | 2 | 2 | COSGN00C.handleTransaction | pass |
| sysid-sent | 3 | 3 | COSGN00C.handleTransaction | pass |
| lowercase-z-credentials | 2 | 2 | COSGN00C.handleTransaction | pass |
| uppercase-z-credentials | 2 | 2 | COSGN00C.handleTransaction | pass |
| admin-xctl-fails | 3 | 3 | COSGN00C.handleTransaction | pass |
| user-xctl-fails | 3 | 3 | COSGN00C.handleTransaction | pass |

## COBOL coverage (#4023)

COSGN00C: proven on 22 scenarios, covering 6/6 paragraphs and 17/17 branches.

