# COUSR00C -- COBOL vs Java (generated), CICS

Case `carddemo-userlist`: aws-mainframe-modernization-carddemo `app/cbl/COUSR00C.cbl`, transaction CU00, clock `2022/07/18 10:30:15.00`. Each scenario is one task; its events (SEND MAP, SEND TEXT, RETURN, XCTL, ABEND) are paired in order and compared field by field -- screen DATA fields and every COMMAREA field; a SEND MAP also its attribute, colour and highlight bytes, cursor and options (X'00' and X'40' are not claimed).

Stub files, from the engine's facts: `USRSEC` -> AWS.M2.CARDDEMO.USRSEC.VSAM.KSDS key 8@0

| scenario | events equal | total |
|---|---|---|
| first-entry | 0 | 3 |
| no-commarea | 0 | 1 |
| enter-lists-from-the-start | 0 | 3 |
| enter-lists-from-a-user-id | 0 | 3 |
| enter-from-between-two-ids | 0 | 3 |
| enter-past-the-last-user | 0 | 3 |
| select-update | 0 | 2 |
| select-delete-lowercase | 0 | 2 |
| select-invalid-action | 0 | 3 |
| pf8-next-page | 0 | 3 |
| pf8-last-partial-page | 0 | 4 |
| pf8-already-at-bottom | 0 | 3 |
| pf8-with-no-last-id | 0 | 4 |
| pf7-previous-page | 0 | 4 |
| pf7-from-the-last-page | 0 | 3 |
| pf7-already-at-top | 0 | 3 |
| pf3-admin-menu | 0 | 2 |
| invalid-key | 0 | 3 |
| startbr-io-error | 0 | 3 |
| readnext-io-error-mid-page | 0 | 4 |
| readprev-io-error | 0 | 4 |
| select-row-1 | 0 | 2 |
| select-row-4 | 0 | 2 |
| select-row-5 | 0 | 2 |
| select-row-6 | 0 | 2 |
| select-row-8 | 0 | 2 |
| select-row-9 | 0 | 2 |
| select-row-10 | 0 | 3 |
| pf7-with-no-first-id | 0 | 3 |
| enter-lists-the-last-ten | 0 | 4 |
| pf7-reaches-the-top-mid-page | 0 | 4 |
| pf7-startbr-io-error | 0 | 3 |
| full-commarea-carried | 0 | 3 |
| rows-sent-back-at-bottom | 0 | 3 |
| rows-sent-back-pf8-past-the-last | 0 | 4 |
| rows-sent-back-pf8-partial-page | 0 | 4 |
| rows-sent-back-pf7-to-the-top | 0 | 4 |
| rows-sent-back-pf7-start-not-found | 0 | 4 |
| rows-sent-back-enter-past-the-last | 0 | 3 |
| select-in-an-empty-row | 0 | 3 |
| enter-with-nothing-selected-and-a-stale-selection | 0 | 3 |
| pf7-back-to-the-top-exactly | 0 | 4 |
| short-commarea-184 | 0 | 3 |
| short-commarea-185 | 0 | 3 |
| short-commarea-186 | 0 | 3 |
| endbr-illogic-after-a-page-forward | 0 | 2 |
| endbr-notauth-after-a-page-back | 0 | 3 |
| endbr-ioerr-after-a-page-forward | 0 | 2 |
| endbr-ioerr-after-a-page-back | 0 | 3 |
| short-commarea-187 | 0 | 3 |
| enter-lists-with-eleven-left | 0 | 3 |
| enter-lists-only-the-last-user | 0 | 4 |
| select-two-rows-first-wins | 0 | 2 |
| rows-sent-back-pf8-readnext-io-error | 0 | 4 |
| rows-sent-back-pf7-readprev-io-error | 0 | 4 |
| pf8-with-low-values-last-id | 0 | 4 |
| select-row-with-no-id-received | 0 | 3 |
| pf3-xctl-fails | 0 | 3 |
| select-update-xctl-fails | 0 | 3 |
| select-delete-xctl-fails | 0 | 3 |
| no-commarea-xctl-to-signon-fails | 0 | 2 |
| enter-search-id-spaces | 0 | 3 |
| pf7-first-id-nul-page-1 | 0 | 3 |
| pf7-first-id-blank-page-3 | 0 | 4 |
| pf7-first-id-nul-page-3 | 0 | 4 |
| select-row-1-blank-id | 0 | 3 |
| select-delete-row-10-blank-id | 0 | 3 |
| select-delete-row-3-nul-id | 0 | 3 |
| blank-flag-row-1-then-select-row-2 | 0 | 2 |
| nul-flag-row-1-then-select-row-2 | 0 | 2 |
| first-entry-endbr-ioerr | 0 | 1 |
| no-commarea-xctl-fails-browse-fault-unreached | 0 | 2 |
| enter-blank-id-low-key | 0 | 3 |
| u-receive-typed-errmsg | 0 | 3 |

## COBOL coverage (#4023)

COUSR00C: not proven; 74 scenarios cover 16/16 paragraphs and 95/100 branches.

Live code no run reached:

- IF at line 342 in `PROCESS-PAGE-BACKWARD`: never false
- IF at line 364 in `PROCESS-PAGE-BACKWARD`: never false
- EVALUATE at line 386 in `POPULATE-USER-DATA`: `OTHER` never taken
- EVALUATE at line 448 in `INITIALIZE-USER-DATA`: `OTHER` never taken
- IF at line 508 in `RETURN-TO-PREV-SCREEN`: never true

## first-entry: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `SEND-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## no-commarea: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `XCTL` | `None` |

## enter-lists-from-the-start: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## enter-lists-from-a-user-id: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## enter-from-between-two-ids: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## enter-past-the-last-user: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `ABEND` | `None` |

## select-update: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `XCTL` | `None` |

## select-delete-lowercase: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `XCTL` | `None` |

## select-invalid-action: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## pf8-next-page: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## pf8-last-partial-page: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `SEND-MAP` | `None` |
| 4 | (event) | `RETURN` | `None` |

## pf8-already-at-bottom: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## pf8-with-no-last-id: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `SEND-MAP` | `None` |
| 4 | (event) | `RETURN` | `None` |

## pf7-previous-page: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `SEND-MAP` | `None` |
| 4 | (event) | `RETURN` | `None` |

## pf7-from-the-last-page: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## pf7-already-at-top: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## pf3-admin-menu: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `XCTL` | `None` |

## invalid-key: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## startbr-io-error: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## readnext-io-error-mid-page: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `SEND-MAP` | `None` |
| 4 | (event) | `RETURN` | `None` |

## readprev-io-error: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `SEND-MAP` | `None` |
| 4 | (event) | `RETURN` | `None` |

## select-row-1: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `XCTL` | `None` |

## select-row-4: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `XCTL` | `None` |

## select-row-5: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `XCTL` | `None` |

## select-row-6: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `XCTL` | `None` |

## select-row-8: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `XCTL` | `None` |

## select-row-9: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `XCTL` | `None` |

## select-row-10: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## pf7-with-no-first-id: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## enter-lists-the-last-ten: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `SEND-MAP` | `None` |
| 4 | (event) | `RETURN` | `None` |

## pf7-reaches-the-top-mid-page: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `SEND-MAP` | `None` |
| 4 | (event) | `RETURN` | `None` |

## pf7-startbr-io-error: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## full-commarea-carried: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## rows-sent-back-at-bottom: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## rows-sent-back-pf8-past-the-last: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `SEND-MAP` | `None` |
| 4 | (event) | `RETURN` | `None` |

## rows-sent-back-pf8-partial-page: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `SEND-MAP` | `None` |
| 4 | (event) | `RETURN` | `None` |

## rows-sent-back-pf7-to-the-top: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `SEND-MAP` | `None` |
| 4 | (event) | `RETURN` | `None` |

## rows-sent-back-pf7-start-not-found: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `SEND-MAP` | `None` |
| 4 | (event) | `ABEND` | `None` |

## rows-sent-back-enter-past-the-last: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `ABEND` | `None` |

## select-in-an-empty-row: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## enter-with-nothing-selected-and-a-stale-selection: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## pf7-back-to-the-top-exactly: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `SEND-MAP` | `None` |
| 4 | (event) | `RETURN` | `None` |

## short-commarea-184: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## short-commarea-185: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## short-commarea-186: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## endbr-illogic-after-a-page-forward: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `ABEND` | `None` |

## endbr-notauth-after-a-page-back: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `ABEND` | `None` |

## endbr-ioerr-after-a-page-forward: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `ABEND` | `None` |

## endbr-ioerr-after-a-page-back: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `ABEND` | `None` |

## short-commarea-187: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## enter-lists-with-eleven-left: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## enter-lists-only-the-last-user: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `SEND-MAP` | `None` |
| 4 | (event) | `RETURN` | `None` |

## select-two-rows-first-wins: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `XCTL` | `None` |

## rows-sent-back-pf8-readnext-io-error: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `SEND-MAP` | `None` |
| 4 | (event) | `RETURN` | `None` |

## rows-sent-back-pf7-readprev-io-error: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `SEND-MAP` | `None` |
| 4 | (event) | `RETURN` | `None` |

## pf8-with-low-values-last-id: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `SEND-MAP` | `None` |
| 4 | (event) | `RETURN` | `None` |

## select-row-with-no-id-received: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## pf3-xctl-fails: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `XCTL` | `None` |
| 3 | (event) | `ABEND` | `None` |

## select-update-xctl-fails: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `XCTL` | `None` |
| 3 | (event) | `ABEND` | `None` |

## select-delete-xctl-fails: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `XCTL` | `None` |
| 3 | (event) | `ABEND` | `None` |

## no-commarea-xctl-to-signon-fails: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `XCTL` | `None` |
| 2 | (event) | `ABEND` | `None` |

## enter-search-id-spaces: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## pf7-first-id-nul-page-1: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## pf7-first-id-blank-page-3: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `SEND-MAP` | `None` |
| 4 | (event) | `RETURN` | `None` |

## pf7-first-id-nul-page-3: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `SEND-MAP` | `None` |
| 4 | (event) | `RETURN` | `None` |

## select-row-1-blank-id: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## select-delete-row-10-blank-id: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## select-delete-row-3-nul-id: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## blank-flag-row-1-then-select-row-2: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `XCTL` | `None` |

## nul-flag-row-1-then-select-row-2: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `XCTL` | `None` |

## first-entry-endbr-ioerr: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `ABEND` | `None` |

## no-commarea-xctl-fails-browse-fault-unreached: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `XCTL` | `None` |
| 2 | (event) | `ABEND` | `None` |

## enter-blank-id-low-key: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## u-receive-typed-errmsg: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## startbr-io-error: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `RESP:00000001GREAS:00000012{` | `None` |

## readnext-io-error-mid-page: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `RESP:00000001GREAS:00000012{` | `None` |

## readprev-io-error: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `RESP:00000001GREAS:00000012{` | `None` |

## pf7-startbr-io-error: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `RESP:00000001GREAS:00000012{` | `None` |

## rows-sent-back-pf7-start-not-found: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `RESP:00000001FREAS:00000003D` | `None` |

## rows-sent-back-pf8-readnext-io-error: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `RESP:00000001GREAS:00000012{` | `None` |

## rows-sent-back-pf7-readprev-io-error: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `RESP:00000001GREAS:00000012{` | `None` |

## pf7-first-id-blank-page-3: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `RESP:00000001CREAS:00000008{` | `None` |

## pf7-first-id-nul-page-3: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `RESP:00000001CREAS:00000008{` | `None` |
