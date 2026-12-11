# CORPT00C -- COBOL vs Java (generated), CICS

Case `carddemo-report`: aws-mainframe-modernization-carddemo `app/cbl/CORPT00C.cbl`, transaction CR00, clock `2022/07/18 10:30:15.00`. Each scenario is one task; its events (SEND MAP, SEND TEXT, RETURN, XCTL, ABEND) are paired in order and compared field by field -- screen DATA fields and every COMMAREA field; a SEND MAP also its attribute, colour and highlight bytes, cursor and options (X'00' and X'40' are not claimed).

Stub files, from the engine's facts: 

| scenario | events equal | total |
|---|---|---|
| first-entry | 0 | 2 |
| no-commarea | 0 | 1 |
| monthly-confirmed | 0 | 20 |
| monthly-in-december | 0 | 20 |
| monthly-not-confirmed | 0 | 3 |
| monthly-declined | 0 | 3 |
| monthly-confirm-invalid | 0 | 3 |
| yearly-confirmed | 0 | 20 |
| custom-confirmed | 0 | 20 |
| custom-start-month-empty | 0 | 3 |
| custom-end-year-empty | 0 | 3 |
| custom-day-32 | 0 | 3 |
| custom-not-a-date | 0 | 3 |
| no-report-selected | 0 | 3 |
| pf3-main-menu | 0 | 2 |
| pf3-xctl-fails | 0 | 3 |
| invalid-key | 0 | 3 |
| jobs-queue-io-error | 0 | 6 |
| custom-start-day-empty | 0 | 3 |
| custom-start-year-empty | 0 | 3 |
| custom-end-month-empty | 0 | 3 |
| custom-end-day-empty | 0 | 3 |
| custom-start-month-13 | 0 | 3 |
| custom-end-month-13 | 0 | 3 |
| custom-end-day-32 | 0 | 3 |
| custom-start-not-a-date | 0 | 3 |
| custom-dates-before-gregorian | 0 | 20 |
| short-commarea-146 | 0 | 3 |
| short-commarea-153 | 0 | 3 |
| custom-end-month-single-digit | 0 | 20 |

## COBOL coverage (#4023)

CORPT00C: not proven; 30 scenarios cover 10/10 paragraphs and 52/59 branches.

Live code no run reached:

- IF at line 347 in `PROCESS-ENTER-KEY`: never true
- IF at line 373 in `PROCESS-ENTER-KEY`: never true
- IF at line 434 in `PROCESS-ENTER-KEY`: never false
- IF at line 445 in `PROCESS-ENTER-KEY`: never false
- IF at line 476 in `SUBMIT-JOB-TO-INTRDR`: never false
- IF at line 542 in `RETURN-TO-PREV-SCREEN`: never true
- IF at line 562 in `SEND-TRNRPT-SCREEN`: never false

## first-entry: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `SEND-MAP` | `None` |
| 2 | (event) | `RETURN` | `None` |

## no-commarea: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `XCTL` | `None` |

## monthly-confirmed: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `WRITEQ-TD` | `None` |
| 3 | (event) | `WRITEQ-TD` | `None` |
| 4 | (event) | `WRITEQ-TD` | `None` |
| 5 | (event) | `WRITEQ-TD` | `None` |
| 6 | (event) | `WRITEQ-TD` | `None` |
| 7 | (event) | `WRITEQ-TD` | `None` |
| 8 | (event) | `WRITEQ-TD` | `None` |
| 9 | (event) | `WRITEQ-TD` | `None` |
| 10 | (event) | `WRITEQ-TD` | `None` |
| 11 | (event) | `WRITEQ-TD` | `None` |
| 12 | (event) | `WRITEQ-TD` | `None` |
| 13 | (event) | `WRITEQ-TD` | `None` |
| 14 | (event) | `WRITEQ-TD` | `None` |
| 15 | (event) | `WRITEQ-TD` | `None` |
| 16 | (event) | `WRITEQ-TD` | `None` |
| 17 | (event) | `WRITEQ-TD` | `None` |
| 18 | (event) | `WRITEQ-TD` | `None` |
| 19 | (event) | `SEND-MAP` | `None` |
| 20 | (event) | `RETURN` | `None` |

## monthly-in-december: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `WRITEQ-TD` | `None` |
| 3 | (event) | `WRITEQ-TD` | `None` |
| 4 | (event) | `WRITEQ-TD` | `None` |
| 5 | (event) | `WRITEQ-TD` | `None` |
| 6 | (event) | `WRITEQ-TD` | `None` |
| 7 | (event) | `WRITEQ-TD` | `None` |
| 8 | (event) | `WRITEQ-TD` | `None` |
| 9 | (event) | `WRITEQ-TD` | `None` |
| 10 | (event) | `WRITEQ-TD` | `None` |
| 11 | (event) | `WRITEQ-TD` | `None` |
| 12 | (event) | `WRITEQ-TD` | `None` |
| 13 | (event) | `WRITEQ-TD` | `None` |
| 14 | (event) | `WRITEQ-TD` | `None` |
| 15 | (event) | `WRITEQ-TD` | `None` |
| 16 | (event) | `WRITEQ-TD` | `None` |
| 17 | (event) | `WRITEQ-TD` | `None` |
| 18 | (event) | `WRITEQ-TD` | `None` |
| 19 | (event) | `SEND-MAP` | `None` |
| 20 | (event) | `RETURN` | `None` |

## monthly-not-confirmed: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## monthly-declined: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## monthly-confirm-invalid: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## yearly-confirmed: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `WRITEQ-TD` | `None` |
| 3 | (event) | `WRITEQ-TD` | `None` |
| 4 | (event) | `WRITEQ-TD` | `None` |
| 5 | (event) | `WRITEQ-TD` | `None` |
| 6 | (event) | `WRITEQ-TD` | `None` |
| 7 | (event) | `WRITEQ-TD` | `None` |
| 8 | (event) | `WRITEQ-TD` | `None` |
| 9 | (event) | `WRITEQ-TD` | `None` |
| 10 | (event) | `WRITEQ-TD` | `None` |
| 11 | (event) | `WRITEQ-TD` | `None` |
| 12 | (event) | `WRITEQ-TD` | `None` |
| 13 | (event) | `WRITEQ-TD` | `None` |
| 14 | (event) | `WRITEQ-TD` | `None` |
| 15 | (event) | `WRITEQ-TD` | `None` |
| 16 | (event) | `WRITEQ-TD` | `None` |
| 17 | (event) | `WRITEQ-TD` | `None` |
| 18 | (event) | `WRITEQ-TD` | `None` |
| 19 | (event) | `SEND-MAP` | `None` |
| 20 | (event) | `RETURN` | `None` |

## custom-confirmed: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `WRITEQ-TD` | `None` |
| 3 | (event) | `WRITEQ-TD` | `None` |
| 4 | (event) | `WRITEQ-TD` | `None` |
| 5 | (event) | `WRITEQ-TD` | `None` |
| 6 | (event) | `WRITEQ-TD` | `None` |
| 7 | (event) | `WRITEQ-TD` | `None` |
| 8 | (event) | `WRITEQ-TD` | `None` |
| 9 | (event) | `WRITEQ-TD` | `None` |
| 10 | (event) | `WRITEQ-TD` | `None` |
| 11 | (event) | `WRITEQ-TD` | `None` |
| 12 | (event) | `WRITEQ-TD` | `None` |
| 13 | (event) | `WRITEQ-TD` | `None` |
| 14 | (event) | `WRITEQ-TD` | `None` |
| 15 | (event) | `WRITEQ-TD` | `None` |
| 16 | (event) | `WRITEQ-TD` | `None` |
| 17 | (event) | `WRITEQ-TD` | `None` |
| 18 | (event) | `WRITEQ-TD` | `None` |
| 19 | (event) | `SEND-MAP` | `None` |
| 20 | (event) | `RETURN` | `None` |

## custom-start-month-empty: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## custom-end-year-empty: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## custom-day-32: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## custom-not-a-date: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## no-report-selected: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## pf3-main-menu: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `XCTL` | `None` |

## pf3-xctl-fails: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `XCTL` | `None` |
| 3 | (event) | `ABEND` | `None` |

## invalid-key: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## jobs-queue-io-error: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `WRITEQ-TD` | `None` |
| 3 | (event) | `WRITEQ-TD` | `None` |
| 4 | (event) | `WRITEQ-TD` | `None` |
| 5 | (event) | `SEND-MAP` | `None` |
| 6 | (event) | `RETURN` | `None` |

## custom-start-day-empty: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## custom-start-year-empty: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## custom-end-month-empty: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## custom-end-day-empty: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## custom-start-month-13: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## custom-end-month-13: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## custom-end-day-32: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## custom-start-not-a-date: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## custom-dates-before-gregorian: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `WRITEQ-TD` | `None` |
| 3 | (event) | `WRITEQ-TD` | `None` |
| 4 | (event) | `WRITEQ-TD` | `None` |
| 5 | (event) | `WRITEQ-TD` | `None` |
| 6 | (event) | `WRITEQ-TD` | `None` |
| 7 | (event) | `WRITEQ-TD` | `None` |
| 8 | (event) | `WRITEQ-TD` | `None` |
| 9 | (event) | `WRITEQ-TD` | `None` |
| 10 | (event) | `WRITEQ-TD` | `None` |
| 11 | (event) | `WRITEQ-TD` | `None` |
| 12 | (event) | `WRITEQ-TD` | `None` |
| 13 | (event) | `WRITEQ-TD` | `None` |
| 14 | (event) | `WRITEQ-TD` | `None` |
| 15 | (event) | `WRITEQ-TD` | `None` |
| 16 | (event) | `WRITEQ-TD` | `None` |
| 17 | (event) | `WRITEQ-TD` | `None` |
| 18 | (event) | `WRITEQ-TD` | `None` |
| 19 | (event) | `SEND-MAP` | `None` |
| 20 | (event) | `RETURN` | `None` |

## short-commarea-146: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## short-commarea-153: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `SEND-MAP` | `None` |
| 3 | (event) | `RETURN` | `None` |

## custom-end-month-single-digit: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RECEIVE-MAP` | `None` |
| 2 | (event) | `WRITEQ-TD` | `None` |
| 3 | (event) | `WRITEQ-TD` | `None` |
| 4 | (event) | `WRITEQ-TD` | `None` |
| 5 | (event) | `WRITEQ-TD` | `None` |
| 6 | (event) | `WRITEQ-TD` | `None` |
| 7 | (event) | `WRITEQ-TD` | `None` |
| 8 | (event) | `WRITEQ-TD` | `None` |
| 9 | (event) | `WRITEQ-TD` | `None` |
| 10 | (event) | `WRITEQ-TD` | `None` |
| 11 | (event) | `WRITEQ-TD` | `None` |
| 12 | (event) | `WRITEQ-TD` | `None` |
| 13 | (event) | `WRITEQ-TD` | `None` |
| 14 | (event) | `WRITEQ-TD` | `None` |
| 15 | (event) | `WRITEQ-TD` | `None` |
| 16 | (event) | `WRITEQ-TD` | `None` |
| 17 | (event) | `WRITEQ-TD` | `None` |
| 18 | (event) | `WRITEQ-TD` | `None` |
| 19 | (event) | `SEND-MAP` | `None` |
| 20 | (event) | `RETURN` | `None` |

## monthly-confirmed: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `PROCESS ENTER KEY` | `None` |

## monthly-in-december: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `PROCESS ENTER KEY` | `None` |

## monthly-not-confirmed: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `PROCESS ENTER KEY` | `None` |

## monthly-declined: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `PROCESS ENTER KEY` | `None` |

## monthly-confirm-invalid: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `PROCESS ENTER KEY` | `None` |

## yearly-confirmed: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `PROCESS ENTER KEY` | `None` |

## custom-confirmed: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `PROCESS ENTER KEY` | `None` |

## custom-start-month-empty: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `PROCESS ENTER KEY` | `None` |

## custom-end-year-empty: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `PROCESS ENTER KEY` | `None` |

## custom-day-32: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `PROCESS ENTER KEY` | `None` |

## custom-not-a-date: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `PROCESS ENTER KEY` | `None` |

## no-report-selected: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `PROCESS ENTER KEY` | `None` |

## jobs-queue-io-error: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `PROCESS ENTER KEY` | `None` |
| 2 | `RESP:00000001GREAS:00000000{` | `None` |

## custom-start-day-empty: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `PROCESS ENTER KEY` | `None` |

## custom-start-year-empty: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `PROCESS ENTER KEY` | `None` |

## custom-end-month-empty: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `PROCESS ENTER KEY` | `None` |

## custom-end-day-empty: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `PROCESS ENTER KEY` | `None` |

## custom-start-month-13: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `PROCESS ENTER KEY` | `None` |

## custom-end-month-13: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `PROCESS ENTER KEY` | `None` |

## custom-end-day-32: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `PROCESS ENTER KEY` | `None` |

## custom-start-not-a-date: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `PROCESS ENTER KEY` | `None` |

## custom-dates-before-gregorian: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `PROCESS ENTER KEY` | `None` |

## short-commarea-146: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `PROCESS ENTER KEY` | `None` |

## short-commarea-153: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `PROCESS ENTER KEY` | `None` |

## custom-end-month-single-digit: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `PROCESS ENTER KEY` | `None` |
