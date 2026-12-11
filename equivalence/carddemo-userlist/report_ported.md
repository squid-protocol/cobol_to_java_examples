# COUSR00C -- COBOL vs Java (ported), CICS

Case `carddemo-userlist`: aws-mainframe-modernization-carddemo `app/cbl/COUSR00C.cbl`, transaction CU00, clock `2022/07/18 10:30:15.00`. Each scenario is one task; its events (SEND MAP, SEND TEXT, RETURN, XCTL, ABEND) are paired in order and compared field by field -- screen DATA fields and every COMMAREA field; a SEND MAP also its attribute, colour and highlight bytes, cursor and options (X'00' and X'40' are not claimed).

Stub files, from the engine's facts: `USRSEC` -> AWS.M2.CARDDEMO.USRSEC.VSAM.KSDS key 8@0

| scenario | events equal | total |
|---|---|---|
| first-entry | 3 | 3 |
| no-commarea | 1 | 1 |
| enter-lists-from-the-start | 3 | 3 |
| enter-lists-from-a-user-id | 3 | 3 |
| enter-from-between-two-ids | 3 | 3 |
| enter-past-the-last-user | 3 | 3 |
| select-update | 2 | 2 |
| select-delete-lowercase | 2 | 2 |
| select-invalid-action | 3 | 3 |
| pf8-next-page | 3 | 3 |
| pf8-last-partial-page | 4 | 4 |
| pf8-already-at-bottom | 3 | 3 |
| pf8-with-no-last-id | 4 | 4 |
| pf7-previous-page | 4 | 4 |
| pf7-from-the-last-page | 3 | 3 |
| pf7-already-at-top | 3 | 3 |
| pf3-admin-menu | 2 | 2 |
| invalid-key | 3 | 3 |
| startbr-io-error | 3 | 3 |
| readnext-io-error-mid-page | 4 | 4 |
| readprev-io-error | 4 | 4 |
| select-row-1 | 2 | 2 |
| select-row-4 | 2 | 2 |
| select-row-5 | 2 | 2 |
| select-row-6 | 2 | 2 |
| select-row-8 | 2 | 2 |
| select-row-9 | 2 | 2 |
| select-row-10 | 3 | 3 |
| pf7-with-no-first-id | 3 | 3 |
| enter-lists-the-last-ten | 4 | 4 |
| pf7-reaches-the-top-mid-page | 4 | 4 |
| pf7-startbr-io-error | 3 | 3 |
| full-commarea-carried | 3 | 3 |
| rows-sent-back-at-bottom | 3 | 3 |
| rows-sent-back-pf8-past-the-last | 4 | 4 |
| rows-sent-back-pf8-partial-page | 4 | 4 |
| rows-sent-back-pf7-to-the-top | 4 | 4 |
| rows-sent-back-pf7-start-not-found | 4 | 4 |
| rows-sent-back-enter-past-the-last | 3 | 3 |
| select-in-an-empty-row | 3 | 3 |
| enter-with-nothing-selected-and-a-stale-selection | 3 | 3 |
| pf7-back-to-the-top-exactly | 4 | 4 |
| short-commarea-184 | 3 | 3 |
| short-commarea-185 | 3 | 3 |
| short-commarea-186 | 3 | 3 |
| endbr-illogic-after-a-page-forward | 2 | 2 |
| endbr-notauth-after-a-page-back | 3 | 3 |
| endbr-ioerr-after-a-page-forward | 2 | 2 |
| endbr-ioerr-after-a-page-back | 3 | 3 |
| short-commarea-187 | 3 | 3 |
| enter-lists-with-eleven-left | 3 | 3 |
| enter-lists-only-the-last-user | 4 | 4 |
| select-two-rows-first-wins | 2 | 2 |
| rows-sent-back-pf8-readnext-io-error | 4 | 4 |
| rows-sent-back-pf7-readprev-io-error | 4 | 4 |
| pf8-with-low-values-last-id | 4 | 4 |
| select-row-with-no-id-received | 3 | 3 |
| pf3-xctl-fails | 3 | 3 |
| select-update-xctl-fails | 3 | 3 |
| select-delete-xctl-fails | 3 | 3 |
| no-commarea-xctl-to-signon-fails | 2 | 2 |
| enter-search-id-spaces | 3 | 3 |
| pf7-first-id-nul-page-1 | 3 | 3 |
| pf7-first-id-blank-page-3 | 4 | 4 |
| pf7-first-id-nul-page-3 | 4 | 4 |
| select-row-1-blank-id | 3 | 3 |
| select-delete-row-10-blank-id | 3 | 3 |
| select-delete-row-3-nul-id | 3 | 3 |
| blank-flag-row-1-then-select-row-2 | 2 | 2 |
| nul-flag-row-1-then-select-row-2 | 2 | 2 |
| first-entry-endbr-ioerr | 1 | 1 |
| no-commarea-xctl-fails-browse-fault-unreached | 2 | 2 |
| enter-blank-id-low-key | 3 | 3 |
| u-receive-typed-errmsg | 3 | 3 |

## Through the deployed entry points (java-facade, #4449)

Every scenario once more, entered through the program's Spring facade with the scenario's task handed to it through the joined region.

| scenario | events equal | total | entered by | verdict |
|---|---|---|---|---|
| first-entry | 3 | 3 | COUSR00C.handleTransaction | pass |
| no-commarea | 1 | 1 | COUSR00C.handleTransaction | pass |
| enter-lists-from-the-start | 3 | 3 | COUSR00C.handleTransaction | pass |
| enter-lists-from-a-user-id | 3 | 3 | COUSR00C.handleTransaction | pass |
| enter-from-between-two-ids | 3 | 3 | COUSR00C.handleTransaction | pass |
| enter-past-the-last-user | 3 | 3 | COUSR00C.handleTransaction | pass |
| select-update | 2 | 2 | COUSR00C.handleTransaction | pass |
| select-delete-lowercase | 2 | 2 | COUSR00C.handleTransaction | pass |
| select-invalid-action | 3 | 3 | COUSR00C.handleTransaction | pass |
| pf8-next-page | 3 | 3 | COUSR00C.handleTransaction | pass |
| pf8-last-partial-page | 4 | 4 | COUSR00C.handleTransaction | pass |
| pf8-already-at-bottom | 3 | 3 | COUSR00C.handleTransaction | pass |
| pf8-with-no-last-id | 4 | 4 | COUSR00C.handleTransaction | pass |
| pf7-previous-page | 4 | 4 | COUSR00C.handleTransaction | pass |
| pf7-from-the-last-page | 3 | 3 | COUSR00C.handleTransaction | pass |
| pf7-already-at-top | 3 | 3 | COUSR00C.handleTransaction | pass |
| pf3-admin-menu | 2 | 2 | COUSR00C.handleTransaction | pass |
| invalid-key | 3 | 3 | COUSR00C.handleTransaction | pass |
| startbr-io-error | 3 | 3 | COUSR00C.handleTransaction | pass |
| readnext-io-error-mid-page | 4 | 4 | COUSR00C.handleTransaction | pass |
| readprev-io-error | 4 | 4 | COUSR00C.handleTransaction | pass |
| select-row-1 | 2 | 2 | COUSR00C.handleTransaction | pass |
| select-row-4 | 2 | 2 | COUSR00C.handleTransaction | pass |
| select-row-5 | 2 | 2 | COUSR00C.handleTransaction | pass |
| select-row-6 | 2 | 2 | COUSR00C.handleTransaction | pass |
| select-row-8 | 2 | 2 | COUSR00C.handleTransaction | pass |
| select-row-9 | 2 | 2 | COUSR00C.handleTransaction | pass |
| select-row-10 | 3 | 3 | COUSR00C.handleTransaction | pass |
| pf7-with-no-first-id | 3 | 3 | COUSR00C.handleTransaction | pass |
| enter-lists-the-last-ten | 4 | 4 | COUSR00C.handleTransaction | pass |
| pf7-reaches-the-top-mid-page | 4 | 4 | COUSR00C.handleTransaction | pass |
| pf7-startbr-io-error | 3 | 3 | COUSR00C.handleTransaction | pass |
| full-commarea-carried | 3 | 3 | COUSR00C.handleTransaction | pass |
| rows-sent-back-at-bottom | 3 | 3 | COUSR00C.handleTransaction | pass |
| rows-sent-back-pf8-past-the-last | 4 | 4 | COUSR00C.handleTransaction | pass |
| rows-sent-back-pf8-partial-page | 4 | 4 | COUSR00C.handleTransaction | pass |
| rows-sent-back-pf7-to-the-top | 4 | 4 | COUSR00C.handleTransaction | pass |
| rows-sent-back-pf7-start-not-found | 4 | 4 | COUSR00C.handleTransaction | pass |
| rows-sent-back-enter-past-the-last | 3 | 3 | COUSR00C.handleTransaction | pass |
| select-in-an-empty-row | 3 | 3 | COUSR00C.handleTransaction | pass |
| enter-with-nothing-selected-and-a-stale-selection | 3 | 3 | COUSR00C.handleTransaction | pass |
| pf7-back-to-the-top-exactly | 4 | 4 | COUSR00C.handleTransaction | pass |
| short-commarea-184 | 3 | 3 | COUSR00C.handleTransaction | pass |
| short-commarea-185 | 3 | 3 | COUSR00C.handleTransaction | pass |
| short-commarea-186 | 3 | 3 | COUSR00C.handleTransaction | pass |
| endbr-illogic-after-a-page-forward | 2 | 2 | COUSR00C.handleTransaction | pass |
| endbr-notauth-after-a-page-back | 3 | 3 | COUSR00C.handleTransaction | pass |
| endbr-ioerr-after-a-page-forward | 2 | 2 | COUSR00C.handleTransaction | pass |
| endbr-ioerr-after-a-page-back | 3 | 3 | COUSR00C.handleTransaction | pass |
| short-commarea-187 | 3 | 3 | COUSR00C.handleTransaction | pass |
| enter-lists-with-eleven-left | 3 | 3 | COUSR00C.handleTransaction | pass |
| enter-lists-only-the-last-user | 4 | 4 | COUSR00C.handleTransaction | pass |
| select-two-rows-first-wins | 2 | 2 | COUSR00C.handleTransaction | pass |
| rows-sent-back-pf8-readnext-io-error | 4 | 4 | COUSR00C.handleTransaction | pass |
| rows-sent-back-pf7-readprev-io-error | 4 | 4 | COUSR00C.handleTransaction | pass |
| pf8-with-low-values-last-id | 4 | 4 | COUSR00C.handleTransaction | pass |
| select-row-with-no-id-received | 3 | 3 | COUSR00C.handleTransaction | pass |
| pf3-xctl-fails | 3 | 3 | COUSR00C.handleTransaction | pass |
| select-update-xctl-fails | 3 | 3 | COUSR00C.handleTransaction | pass |
| select-delete-xctl-fails | 3 | 3 | COUSR00C.handleTransaction | pass |
| no-commarea-xctl-to-signon-fails | 2 | 2 | COUSR00C.handleTransaction | pass |
| enter-search-id-spaces | 3 | 3 | COUSR00C.handleTransaction | pass |
| pf7-first-id-nul-page-1 | 3 | 3 | COUSR00C.handleTransaction | pass |
| pf7-first-id-blank-page-3 | 4 | 4 | COUSR00C.handleTransaction | pass |
| pf7-first-id-nul-page-3 | 4 | 4 | COUSR00C.handleTransaction | pass |
| select-row-1-blank-id | 3 | 3 | COUSR00C.handleTransaction | pass |
| select-delete-row-10-blank-id | 3 | 3 | COUSR00C.handleTransaction | pass |
| select-delete-row-3-nul-id | 3 | 3 | COUSR00C.handleTransaction | pass |
| blank-flag-row-1-then-select-row-2 | 2 | 2 | COUSR00C.handleTransaction | pass |
| nul-flag-row-1-then-select-row-2 | 2 | 2 | COUSR00C.handleTransaction | pass |
| first-entry-endbr-ioerr | 1 | 1 | COUSR00C.handleTransaction | pass |
| no-commarea-xctl-fails-browse-fault-unreached | 2 | 2 | COUSR00C.handleTransaction | pass |
| enter-blank-id-low-key | 3 | 3 | COUSR00C.handleTransaction | pass |
| u-receive-typed-errmsg | 3 | 3 | COUSR00C.handleTransaction | pass |

## COBOL coverage (#4023)

COUSR00C: proven on 74 scenarios, covering 16/16 paragraphs and 95/100 branches.

Live code no run reached:

- IF at line 342 in `PROCESS-PAGE-BACKWARD`: never false
- IF at line 364 in `PROCESS-PAGE-BACKWARD`: never false
- EVALUATE at line 386 in `POPULATE-USER-DATA`: `OTHER` never taken
- EVALUATE at line 448 in `INITIALIZE-USER-DATA`: `OTHER` never taken
- IF at line 508 in `RETURN-TO-PREV-SCREEN`: never true
