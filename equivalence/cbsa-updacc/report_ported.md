# UPDACC -- COBOL vs Java (ported), CICS

Case `cbsa-updacc`: cics-banking-sample-application-cbsa `src/base/cobol_src/UPDACC.cbl`, transaction OUAC, clock `2026/10/01 10:30:15.00`. Each scenario is one task; its events (SEND MAP, SEND TEXT, RETURN, XCTL, ABEND) are paired in order and compared field by field -- screen DATA fields and every COMMAREA field; a SEND MAP also its attribute, colour and highlight bytes, cursor and options (X'00' and X'40' are not claimed).

Stub files, from the engine's facts: 

| scenario | events equal | total |
|---|---|---|
| update-type-overdraft-rate | 2 | 2 |
| update-negative-balance-account | 2 | 2 |
| update-max-values | 2 | 2 |
| leap-day-opened | 2 | 2 |
| account-not-found | 2 | 2 |
| other-sort-code-not-found | 2 | 2 |
| blank-account-type | 2 | 2 |
| type-starts-with-space | 2 | 2 |
| null-statement-date | 2 | 2 |
| mortgage-update | 2 | 2 |
| eibcalen-full | 2 | 2 |
| foreign-sort-code-blank-type | 2 | 2 |
| eyecatcher-refilled-from-db | 2 | 2 |
| dto-entry-update | 2 | 2 |
| dto-entry-account-not-found | 2 | 2 |
| dto-entry-eibcalen-full | 2 | 2 |
| dto-entry-foreign-sort-code | 2 | 2 |
| dto-entry-eyecatcher | 2 | 2 |
| dto-entry-caller-fields-kept-on-failure | 2 | 2 |
| null-eyecatcher | 2 | 2 |
| null-customer-number | 2 | 2 |
| null-next-statement | 2 | 2 |
| null-available-balance | 2 | 2 |
| null-actual-balance | 2 | 2 |
| null-account-type | 2 | 2 |
| null-interest-rate | 2 | 2 |
| null-overdraft-limit | 2 | 2 |

## Through the deployed entry points (java-facade, #4449)

Every scenario once more, entered through the program's Spring facade with the scenario's task handed to it through the joined region.

| scenario | events equal | total | entered by | verdict |
|---|---|---|---|---|
| update-type-overdraft-rate | 2 | 2 | UPDACC.handleLink | pass |
| update-negative-balance-account | 2 | 2 | UPDACC.handleLink | pass |
| update-max-values | 2 | 2 | UPDACC.handleLink | pass |
| leap-day-opened | 2 | 2 | UPDACC.handleLink | pass |
| account-not-found | 2 | 2 | UPDACC.handleLink | pass |
| other-sort-code-not-found | 2 | 2 | UPDACC.handleLink | pass |
| blank-account-type | 2 | 2 | UPDACC.handleLink | pass |
| type-starts-with-space | 2 | 2 | UPDACC.handleLink | pass |
| null-statement-date | 2 | 2 | UPDACC.handleLink | pass |
| mortgage-update | 2 | 2 | UPDACC.handleLink | pass |
| eibcalen-full | 2 | 2 | UPDACC.handleLink | pass |
| foreign-sort-code-blank-type | 2 | 2 | UPDACC.handleLink | pass |
| eyecatcher-refilled-from-db | 2 | 2 | UPDACC.handleLink | pass |
| dto-entry-update | 2 | 2 | UPDACC.handleLink (bytes) | pass |
| dto-entry-account-not-found | 2 | 2 | UPDACC.handleLink (bytes) | pass |
| dto-entry-eibcalen-full | 2 | 2 | UPDACC.handleLink (bytes) | pass |
| dto-entry-foreign-sort-code | 2 | 2 | UPDACC.handleLink (bytes) | pass |
| dto-entry-eyecatcher | 2 | 2 | UPDACC.handleLink (bytes) | pass |
| dto-entry-caller-fields-kept-on-failure | 2 | 2 | UPDACC.handleLink (bytes) | pass |
| null-eyecatcher | 2 | 2 | UPDACC.handleLink | pass |
| null-customer-number | 2 | 2 | UPDACC.handleLink | pass |
| null-next-statement | 2 | 2 | UPDACC.handleLink | pass |
| null-available-balance | 2 | 2 | UPDACC.handleLink | pass |
| null-actual-balance | 2 | 2 | UPDACC.handleLink | pass |
| null-account-type | 2 | 2 | UPDACC.handleLink | pass |
| null-interest-rate | 2 | 2 | UPDACC.handleLink | pass |
| null-overdraft-limit | 2 | 2 | UPDACC.handleLink | pass |

## COBOL coverage (#4023)

UPDACC: proven on 27 scenarios, covering 7/7 paragraphs and 5/6 branches.

Dead (nothing can reach them): `A999`, `GMOOH999`, `POPULATE-TIME-DATE`, `PTD010`, `PTD999`.

Live code no run reached:

- IF at line 290 in `UAD010`: never true
