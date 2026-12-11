# UPDACC -- COBOL vs Java (generated), CICS

Case `cbsa-updacc`: cics-banking-sample-application-cbsa `src/base/cobol_src/UPDACC.cbl`, transaction OUAC, clock `2026/10/01 10:30:15.00`. Each scenario is one task; its events (SEND MAP, SEND TEXT, RETURN, XCTL, ABEND) are paired in order and compared field by field -- screen DATA fields and every COMMAREA field; a SEND MAP also its attribute, colour and highlight bytes, cursor and options (X'00' and X'40' are not claimed).

Stub files, from the engine's facts: 

| scenario | events equal | total |
|---|---|---|
| update-type-overdraft-rate | 0 | 2 |
| update-negative-balance-account | 0 | 2 |
| update-max-values | 0 | 2 |
| leap-day-opened | 0 | 2 |
| account-not-found | 0 | 2 |
| other-sort-code-not-found | 0 | 2 |
| blank-account-type | 0 | 2 |
| type-starts-with-space | 0 | 2 |
| null-statement-date | 0 | 2 |
| mortgage-update | 0 | 2 |
| eibcalen-full | 0 | 2 |
| foreign-sort-code-blank-type | 0 | 2 |
| eyecatcher-refilled-from-db | 0 | 2 |
| dto-entry-update | 0 | 2 |
| dto-entry-account-not-found | 0 | 2 |
| dto-entry-eibcalen-full | 0 | 2 |
| dto-entry-foreign-sort-code | 0 | 2 |
| dto-entry-eyecatcher | 0 | 2 |
| dto-entry-caller-fields-kept-on-failure | 0 | 2 |
| null-eyecatcher | 0 | 2 |
| null-customer-number | 0 | 2 |
| null-next-statement | 0 | 2 |
| null-available-balance | 0 | 2 |
| null-actual-balance | 0 | 2 |
| null-account-type | 0 | 2 |
| null-interest-rate | 0 | 2 |
| null-overdraft-limit | 0 | 2 |

## COBOL coverage (#4023)

UPDACC: not proven; 27 scenarios cover 7/7 paragraphs and 5/6 branches.

Dead (nothing can reach them): `A999`, `GMOOH999`, `POPULATE-TIME-DATE`, `PTD010`, `PTD999`.

Live code no run reached:

- IF at line 290 in `UAD010`: never true

## update-type-overdraft-rate: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## update-negative-balance-account: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## update-max-values: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## leap-day-opened: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## account-not-found: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## other-sort-code-not-found: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## blank-account-type: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## type-starts-with-space: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## null-statement-date: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## mortgage-update: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## eibcalen-full: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## foreign-sort-code-blank-type: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## eyecatcher-refilled-from-db: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## dto-entry-update: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## dto-entry-account-not-found: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## dto-entry-eibcalen-full: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## dto-entry-foreign-sort-code: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## dto-entry-eyecatcher: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## dto-entry-caller-fields-kept-on-failure: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## null-eyecatcher: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## null-customer-number: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## null-next-statement: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## null-available-balance: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## null-actual-balance: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## null-account-type: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## null-interest-rate: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## null-overdraft-limit: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## account-not-found: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `ERROR: UPDACC returned +00000100 on SELECT` | `None` |

## blank-account-type: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `ERROR: UPDACC has invalid account-type` | `None` |

## type-starts-with-space: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `ERROR: UPDACC has invalid account-type` | `None` |

## null-statement-date: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `ERROR: UPDACC returned -00000305 on SELECT` | `None` |

## foreign-sort-code-blank-type: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `ERROR: UPDACC has invalid account-type` | `None` |

## dto-entry-account-not-found: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `ERROR: UPDACC returned +00000100 on SELECT` | `None` |

## dto-entry-foreign-sort-code: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `ERROR: UPDACC has invalid account-type` | `None` |

## dto-entry-caller-fields-kept-on-failure: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `ERROR: UPDACC returned +00000100 on SELECT` | `None` |

## null-eyecatcher: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `ERROR: UPDACC returned -00000305 on SELECT` | `None` |

## null-customer-number: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `ERROR: UPDACC returned -00000305 on SELECT` | `None` |

## null-next-statement: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `ERROR: UPDACC returned -00000305 on SELECT` | `None` |

## null-available-balance: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `ERROR: UPDACC returned -00000305 on SELECT` | `None` |

## null-actual-balance: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `ERROR: UPDACC returned -00000305 on SELECT` | `None` |

## null-account-type: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `ERROR: UPDACC returned -00000305 on SELECT` | `None` |

## null-interest-rate: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `ERROR: UPDACC returned -00000305 on SELECT` | `None` |

## null-overdraft-limit: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `ERROR: UPDACC returned -00000305 on SELECT` | `None` |
