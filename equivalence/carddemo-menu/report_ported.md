# COMEN01C -- COBOL vs Java (ported), CICS

Case `carddemo-menu`: aws-mainframe-modernization-carddemo `app/cbl/COMEN01C.cbl`, transaction CM00, clock `2022/07/18 10:30:15.00`. Each scenario is one task; its events (SEND MAP, SEND TEXT, RETURN, XCTL, ABEND) are paired in order and compared field by field -- screen DATA fields and every COMMAREA field; a SEND MAP also its attribute, colour and highlight bytes, cursor and options (X'00' and X'40' are not claimed).

Stub files, from the engine's facts: 

| scenario | events equal | total |
|---|---|---|
| first-entry | 2 | 2 |
| no-commarea | 1 | 1 |
| option-1-account-view | 2 | 2 |
| option-11-installed | 2 | 2 |
| option-11-not-installed | 3 | 3 |
| option-past-the-table | 3 | 3 |
| pf3-to-signon | 2 | 2 |
| invalid-key | 3 | 3 |
| option-right-justified | 2 | 2 |
| option-9 | 2 | 2 |
| option-10 | 2 | 2 |
| last-map-carried | 2 | 2 |
| option-12-typed-over | 3 | 3 |
| option-1-xctl-fails | 3 | 3 |
| carried-commarea-fields | 2 | 2 |
| carried-customer-and-card-fields | 2 | 2 |

## Through the deployed entry points (java-facade, #4449)

Every scenario once more, entered through the program's Spring facade with the scenario's task handed to it through the joined region.

| scenario | events equal | total | entered by | verdict |
|---|---|---|---|---|
| first-entry | 2 | 2 | COMEN01C.handleTransaction | pass |
| no-commarea | 1 | 1 | COMEN01C.handleTransaction | pass |
| option-1-account-view | 2 | 2 | COMEN01C.handleTransaction | pass |
| option-11-installed | 2 | 2 | COMEN01C.handleTransaction | pass |
| option-11-not-installed | 3 | 3 | COMEN01C.handleTransaction | pass |
| option-past-the-table | 3 | 3 | COMEN01C.handleTransaction | pass |
| pf3-to-signon | 2 | 2 | COMEN01C.handleTransaction | pass |
| invalid-key | 3 | 3 | COMEN01C.handleTransaction | pass |
| option-right-justified | 2 | 2 | COMEN01C.handleTransaction | pass |
| option-9 | 2 | 2 | COMEN01C.handleTransaction | pass |
| option-10 | 2 | 2 | COMEN01C.handleTransaction | pass |
| last-map-carried | 2 | 2 | COMEN01C.handleTransaction | pass |
| option-12-typed-over | 3 | 3 | COMEN01C.handleTransaction | pass |
| option-1-xctl-fails | 3 | 3 | COMEN01C.handleTransaction | pass |
| carried-commarea-fields | 2 | 2 | COMEN01C.handleTransaction | pass |
| carried-customer-and-card-fields | 2 | 2 | COMEN01C.handleTransaction | pass |

## COBOL coverage (#4023)

COMEN01C: proven on 16 scenarios, covering 7/7 paragraphs and 29/33 branches.

Live code no run reached:

- IF at line 136 in `PROCESS-ENTER-KEY`: never true
- EVALUATE at line 146 in `PROCESS-ENTER-KEY`: `WHEN at line 169` never taken
- EVALUATE at line 274 in `BUILD-MENU-OPTIONS`: `WHEN at line 297` never taken
- EVALUATE at line 274 in `BUILD-MENU-OPTIONS`: `OTHER` never taken
