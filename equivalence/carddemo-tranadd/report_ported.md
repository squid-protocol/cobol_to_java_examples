# COTRN02C -- COBOL vs Java (ported), CICS

Case `carddemo-tranadd`: aws-mainframe-modernization-carddemo `app/cbl/COTRN02C.cbl`, transaction CT02, clock `2022/07/18 10:30:15.00`. Each scenario is one task; its events (SEND MAP, SEND TEXT, RETURN, XCTL, ABEND) are paired in order and compared field by field -- screen DATA fields and every COMMAREA field; a SEND MAP also its attribute, colour and highlight bytes, cursor and options (X'00' and X'40' are not claimed).

Stub files, from the engine's facts: `CCXREF` -> AWS.M2.CARDDEMO.CARDXREF.VSAM.KSDS key 16@0; `CXACAIX` -> AWS.M2.CARDDEMO.CARDXREF.VSAM.KSDS key 11@25 via PATH AWS.M2.CARDDEMO.CARDXREF.VSAM.AIX.PATH, AIX AWS.M2.CARDDEMO.CARDXREF.VSAM.AIX; `TRANSACT` -> AWS.M2.CARDDEMO.TRANSACT.VSAM.KSDS key 16@0

| scenario | events equal | total |
|---|---|---|
| first-entry | 2 | 2 |
| no-commarea | 1 | 1 |
| first-entry-with-selected-card | 2 | 2 |
| add-by-account | 3 | 3 |
| add-by-card | 3 | 3 |
| add-negative-amount | 3 | 3 |
| confirm-blank | 3 | 3 |
| confirm-no | 3 | 3 |
| confirm-invalid | 3 | 3 |
| no-account-or-card | 3 | 3 |
| account-not-numeric | 3 | 3 |
| account-not-in-xref | 3 | 3 |
| card-not-numeric | 3 | 3 |
| card-not-in-xref | 3 | 3 |
| type-empty | 3 | 3 |
| category-empty | 3 | 3 |
| amount-empty | 3 | 3 |
| merchant-zip-empty | 3 | 3 |
| type-not-numeric | 3 | 3 |
| amount-bad-format | 3 | 3 |
| orig-date-bad-format | 3 | 3 |
| orig-date-not-a-date | 3 | 3 |
| proc-date-not-a-date | 3 | 3 |
| merchant-id-not-numeric | 3 | 3 |
| pf5-copies-last-transaction | 3 | 3 |
| pf4-clear | 3 | 3 |
| pf3-back | 2 | 2 |
| pf3-low-values-from-program | 2 | 2 |
| invalid-key | 3 | 3 |
| xref-not-open | 3 | 3 |
| write-io-error | 3 | 3 |
| last-id-lookup-fails | 3 | 3 |
| pf3-back-to-caller | 2 | 2 |
| source-empty | 3 | 3 |
| description-empty | 3 | 3 |
| orig-date-empty | 3 | 3 |
| merchant-id-empty | 3 | 3 |
| merchant-name-empty | 3 | 3 |
| merchant-city-empty | 3 | 3 |
| category-not-numeric | 3 | 3 |
| proc-date-bad-format | 3 | 3 |
| dates-before-the-gregorian-range | 3 | 3 |
| xref-aix-io-error | 3 | 3 |
| xref-aix-dupkey | 3 | 3 |
| startbr-not-found | 3 | 3 |
| startbr-io-error | 3 | 3 |
| readprev-endfile | 3 | 3 |
| write-duprec | 3 | 3 |
| pf3-xctl-fails | 3 | 3 |
| pf3-xctl-not-authorised | 3 | 3 |
| short-commarea-200 | 3 | 3 |
| short-commarea-201 | 3 | 3 |
| amount-body-not-numeric | 3 | 3 |
| orig-date-month-not-numeric | 3 | 3 |
| proc-date-year-not-numeric | 3 | 3 |
| proc-date-first-separator | 3 | 3 |
| proc-date-month-not-numeric | 3 | 3 |
| selection-flag-in-commarea | 3 | 3 |
| amount-bad-sign-good-digits | 3 | 3 |
| amount-first-digit-not-numeric | 3 | 3 |
| amount-last-digit-not-numeric | 3 | 3 |
| amount-point-not-a-point | 3 | 3 |
| amount-cents-tens-not-numeric | 3 | 3 |
| amount-cents-units-not-numeric | 3 | 3 |
| orig-date-year-first-digit-not-numeric | 3 | 3 |
| orig-date-first-separator-wrong | 3 | 3 |
| orig-date-month-units-not-numeric | 3 | 3 |
| orig-date-second-separator-wrong | 3 | 3 |
| orig-date-day-tens-not-numeric | 3 | 3 |
| proc-date-year-first-digit-not-numeric | 3 | 3 |
| proc-date-first-separator-wrong | 3 | 3 |
| proc-date-month-units-not-numeric | 3 | 3 |
| proc-date-second-separator-wrong | 3 | 3 |
| proc-date-day-tens-not-numeric | 3 | 3 |
| amount-fraction-above-half | 3 | 3 |
| amount-fraction-at-half | 3 | 3 |
| amount-fraction-nines | 3 | 3 |
| amount-negative-fraction-above-half | 3 | 3 |

## Through the deployed entry points (java-facade, #4449)

Every scenario once more, entered through the program's Spring facade with the scenario's task handed to it through the joined region.

| scenario | events equal | total | entered by | verdict |
|---|---|---|---|---|
| first-entry | 2 | 2 | COTRN02C.handleTransaction | pass |
| no-commarea | 1 | 1 | COTRN02C.handleTransaction | pass |
| first-entry-with-selected-card | 2 | 2 | COTRN02C.handleTransaction | pass |
| add-by-account | 3 | 3 | COTRN02C.handleTransaction | pass |
| add-by-card | 3 | 3 | COTRN02C.handleTransaction | pass |
| add-negative-amount | 3 | 3 | COTRN02C.handleTransaction | pass |
| confirm-blank | 3 | 3 | COTRN02C.handleTransaction | pass |
| confirm-no | 3 | 3 | COTRN02C.handleTransaction | pass |
| confirm-invalid | 3 | 3 | COTRN02C.handleTransaction | pass |
| no-account-or-card | 3 | 3 | COTRN02C.handleTransaction | pass |
| account-not-numeric | 3 | 3 | COTRN02C.handleTransaction | pass |
| account-not-in-xref | 3 | 3 | COTRN02C.handleTransaction | pass |
| card-not-numeric | 3 | 3 | COTRN02C.handleTransaction | pass |
| card-not-in-xref | 3 | 3 | COTRN02C.handleTransaction | pass |
| type-empty | 3 | 3 | COTRN02C.handleTransaction | pass |
| category-empty | 3 | 3 | COTRN02C.handleTransaction | pass |
| amount-empty | 3 | 3 | COTRN02C.handleTransaction | pass |
| merchant-zip-empty | 3 | 3 | COTRN02C.handleTransaction | pass |
| type-not-numeric | 3 | 3 | COTRN02C.handleTransaction | pass |
| amount-bad-format | 3 | 3 | COTRN02C.handleTransaction | pass |
| orig-date-bad-format | 3 | 3 | COTRN02C.handleTransaction | pass |
| orig-date-not-a-date | 3 | 3 | COTRN02C.handleTransaction | pass |
| proc-date-not-a-date | 3 | 3 | COTRN02C.handleTransaction | pass |
| merchant-id-not-numeric | 3 | 3 | COTRN02C.handleTransaction | pass |
| pf5-copies-last-transaction | 3 | 3 | COTRN02C.handleTransaction | pass |
| pf4-clear | 3 | 3 | COTRN02C.handleTransaction | pass |
| pf3-back | 2 | 2 | COTRN02C.handleTransaction | pass |
| pf3-low-values-from-program | 2 | 2 | COTRN02C.handleTransaction | pass |
| invalid-key | 3 | 3 | COTRN02C.handleTransaction | pass |
| xref-not-open | 3 | 3 | COTRN02C.handleTransaction | pass |
| write-io-error | 3 | 3 | COTRN02C.handleTransaction | pass |
| last-id-lookup-fails | 3 | 3 | COTRN02C.handleTransaction | pass |
| pf3-back-to-caller | 2 | 2 | COTRN02C.handleTransaction | pass |
| source-empty | 3 | 3 | COTRN02C.handleTransaction | pass |
| description-empty | 3 | 3 | COTRN02C.handleTransaction | pass |
| orig-date-empty | 3 | 3 | COTRN02C.handleTransaction | pass |
| merchant-id-empty | 3 | 3 | COTRN02C.handleTransaction | pass |
| merchant-name-empty | 3 | 3 | COTRN02C.handleTransaction | pass |
| merchant-city-empty | 3 | 3 | COTRN02C.handleTransaction | pass |
| category-not-numeric | 3 | 3 | COTRN02C.handleTransaction | pass |
| proc-date-bad-format | 3 | 3 | COTRN02C.handleTransaction | pass |
| dates-before-the-gregorian-range | 3 | 3 | COTRN02C.handleTransaction | pass |
| xref-aix-io-error | 3 | 3 | COTRN02C.handleTransaction | pass |
| xref-aix-dupkey | 3 | 3 | COTRN02C.handleTransaction | pass |
| startbr-not-found | 3 | 3 | COTRN02C.handleTransaction | pass |
| startbr-io-error | 3 | 3 | COTRN02C.handleTransaction | pass |
| readprev-endfile | 3 | 3 | COTRN02C.handleTransaction | pass |
| write-duprec | 3 | 3 | COTRN02C.handleTransaction | pass |
| pf3-xctl-fails | 3 | 3 | COTRN02C.handleTransaction | pass |
| pf3-xctl-not-authorised | 3 | 3 | COTRN02C.handleTransaction | pass |
| short-commarea-200 | 3 | 3 | COTRN02C.handleTransaction | pass |
| short-commarea-201 | 3 | 3 | COTRN02C.handleTransaction | pass |
| amount-body-not-numeric | 3 | 3 | COTRN02C.handleTransaction | pass |
| orig-date-month-not-numeric | 3 | 3 | COTRN02C.handleTransaction | pass |
| proc-date-year-not-numeric | 3 | 3 | COTRN02C.handleTransaction | pass |
| proc-date-first-separator | 3 | 3 | COTRN02C.handleTransaction | pass |
| proc-date-month-not-numeric | 3 | 3 | COTRN02C.handleTransaction | pass |
| selection-flag-in-commarea | 3 | 3 | COTRN02C.handleTransaction | pass |
| amount-bad-sign-good-digits | 3 | 3 | COTRN02C.handleTransaction | pass |
| amount-first-digit-not-numeric | 3 | 3 | COTRN02C.handleTransaction | pass |
| amount-last-digit-not-numeric | 3 | 3 | COTRN02C.handleTransaction | pass |
| amount-point-not-a-point | 3 | 3 | COTRN02C.handleTransaction | pass |
| amount-cents-tens-not-numeric | 3 | 3 | COTRN02C.handleTransaction | pass |
| amount-cents-units-not-numeric | 3 | 3 | COTRN02C.handleTransaction | pass |
| orig-date-year-first-digit-not-numeric | 3 | 3 | COTRN02C.handleTransaction | pass |
| orig-date-first-separator-wrong | 3 | 3 | COTRN02C.handleTransaction | pass |
| orig-date-month-units-not-numeric | 3 | 3 | COTRN02C.handleTransaction | pass |
| orig-date-second-separator-wrong | 3 | 3 | COTRN02C.handleTransaction | pass |
| orig-date-day-tens-not-numeric | 3 | 3 | COTRN02C.handleTransaction | pass |
| proc-date-year-first-digit-not-numeric | 3 | 3 | COTRN02C.handleTransaction | pass |
| proc-date-first-separator-wrong | 3 | 3 | COTRN02C.handleTransaction | pass |
| proc-date-month-units-not-numeric | 3 | 3 | COTRN02C.handleTransaction | pass |
| proc-date-second-separator-wrong | 3 | 3 | COTRN02C.handleTransaction | pass |
| proc-date-day-tens-not-numeric | 3 | 3 | COTRN02C.handleTransaction | pass |
| amount-fraction-above-half | 3 | 3 | COTRN02C.handleTransaction | pass |
| amount-fraction-at-half | 3 | 3 | COTRN02C.handleTransaction | pass |
| amount-fraction-nines | 3 | 3 | COTRN02C.handleTransaction | pass |
| amount-negative-fraction-above-half | 3 | 3 | COTRN02C.handleTransaction | pass |

## COBOL coverage (#4023)

COTRN02C: proven on 78 scenarios, covering 18/18 paragraphs and 72/75 branches.

Live code no run reached:

- IF at line 237 in `VALIDATE-INPUT-DATA-FIELDS`: never true
- IF at line 480 in `COPY-LAST-TRAN-DATA`: never false
- IF at line 502 in `RETURN-TO-PREV-SCREEN`: never true
