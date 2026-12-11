# INQACC -- COBOL vs Java (generated), CICS

Case `cbsa-inqacc`: cics-banking-sample-application-cbsa `src/base/cobol_src/INQACC.cbl`, transaction OUAC, clock `2026/10/01 10:30:15.00`. Each scenario is one task; its events (SEND MAP, SEND TEXT, RETURN, XCTL, ABEND) are paired in order and compared field by field -- screen DATA fields and every COMMAREA field; a SEND MAP also its attribute, colour and highlight bytes, cursor and options (X'00' and X'40' are not claimed).

Stub files, from the engine's facts: `ABNDFILE` -> CBSA.CICSBSA.ABNDFILE key 12@0 via symbolic @BANK_PREFIX@.ABNDFILE

| scenario | events equal | total |
|---|---|---|
| current-found | 0 | 2 |
| saving-found | 0 | 2 |
| loan-negative-balance | 0 | 2 |
| mortgage-found | 0 | 2 |
| max-values-leap-day | 0 | 2 |
| overdraft-past-picture | 0 | 2 |
| negative-overdraft | 0 | 2 |
| account-zero | 0 | 2 |
| account-99999998 | 0 | 2 |
| last-account-sentinel | 0 | 2 |
| not-found | 0 | 2 |
| other-sort-code-not-found | 0 | 2 |
| blank-account-type | 0 | 2 |
| null-statement-date | 0 | 3 |
| open-deadlock-abends-ad2z | 0 | 4 |
| fetch-deadlock-abends-ad2z | 0 | 4 |
| open-connection-lost | 0 | 3 |
| cursor-close-fails | 0 | 3 |
| open-fails-link-abndproc-abends-afcr | 0 | 4 |
| open-fails-link-abndproc-abends-afcs | 0 | 4 |
| open-fails-link-abndproc-abends-afct | 0 | 4 |
| open-fails-link-abndproc-abends-afct-rollback-invreq | 0 | 5 |
| open-attach-abends-ad2x | 0 | 4 |

## COBOL coverage (#4023)

INQACC: not proven; 23 scenarios cover 24/25 paragraphs and 23/25 branches.

Dead (nothing can reach them): `A999`, `GMOFH999`.

Live code no run reached:

- paragraph `AH999` (line 821)
- IF at line 763 in `AH010`: never false
- IF at line 874 in `GLAD010`: never true

## current-found: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## saving-found: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## loan-negative-balance: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## mortgage-found: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## max-values-leap-day: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## overdraft-past-picture: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## negative-overdraft: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## account-zero: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## account-99999998: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## last-account-sentinel: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `RETURN` | `COMMAREA` |
| 2 | (event) | `COMMAREA` | `None` |

## not-found: differences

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

## null-statement-date: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `LINK` | `COMMAREA` |
| 2 | (event) | `RETURN` | `None` |
| 3 | (event) | `ABEND` | `None` |

## open-deadlock-abends-ad2z: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `ABEND` | `None` |
| 2 | (event) | `LINK` | `None` |
| 3 | (event) | `RETURN` | `None` |
| 4 | (event) | `ABEND` | `None` |

## fetch-deadlock-abends-ad2z: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `ABEND` | `None` |
| 2 | (event) | `LINK` | `None` |
| 3 | (event) | `RETURN` | `None` |
| 4 | (event) | `ABEND` | `None` |

## open-connection-lost: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `LINK` | `None` |
| 2 | (event) | `RETURN` | `None` |
| 3 | (event) | `ABEND` | `None` |

## cursor-close-fails: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `LINK` | `None` |
| 2 | (event) | `RETURN` | `None` |
| 3 | (event) | `ABEND` | `None` |

## open-fails-link-abndproc-abends-afcr: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `ABEND` | `None` |
| 2 | (event) | `LINK` | `None` |
| 3 | (event) | `SYNCPOINT-ROLLBACK` | `None` |
| 4 | (event) | `RETURN` | `None` |

## open-fails-link-abndproc-abends-afcs: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `ABEND` | `None` |
| 2 | (event) | `LINK` | `None` |
| 3 | (event) | `SYNCPOINT-ROLLBACK` | `None` |
| 4 | (event) | `RETURN` | `None` |

## open-fails-link-abndproc-abends-afct: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `ABEND` | `None` |
| 2 | (event) | `LINK` | `None` |
| 3 | (event) | `SYNCPOINT-ROLLBACK` | `None` |
| 4 | (event) | `RETURN` | `None` |

## open-fails-link-abndproc-abends-afct-rollback-invreq: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `ABEND` | `None` |
| 2 | (event) | `LINK` | `None` |
| 3 | (event) | `LINK` | `None` |
| 4 | (event) | `RETURN` | `None` |
| 5 | (event) | `ABEND` | `None` |

## open-attach-abends-ad2x: differences

| event | field | COBOL | Java |
|---|---|---|---|
| 1 | (event) | `ABEND` | `None` |
| 2 | (event) | `LINK` | `None` |
| 3 | (event) | `RETURN` | `None` |
| 4 | (event) | `ABEND` | `None` |

## null-statement-date: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `Failure when attempting to FETCH from the DB2 CURSOR ACC-CURSOR. With SQL code=-00000305` | `None` |

## open-deadlock-abends-ad2z: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `DB2 DEADLOCK DETECTED IN INQACC, SQLCODE=-00000911` | `None` |
| 2 | `DB2 DEADLOCK FOR ACCOUNT 00000004` | `None` |
| 3 | `SQLSTATE=40001,SQLERRMC=00C90088,SQLERRD(1)=00000000{,SQLERRD(2)=00000000{,SQLERRD(3)=00000000{,SQLERRD(4)=00000000{,SQLERRD(5)=00000000{,SQLERRD(6)=00000000{` | `None` |

## fetch-deadlock-abends-ad2z: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `DB2 DEADLOCK DETECTED IN INQACC, SQLCODE=-00000911` | `None` |
| 2 | `DB2 DEADLOCK FOR ACCOUNT 00000004` | `None` |
| 3 | `SQLSTATE=40001,SQLERRMC=00C90088,SQLERRD(1)=00000000{,SQLERRD(2)=00000000{,SQLERRD(3)=00000000{,SQLERRD(4)=00000000{,SQLERRD(5)=00000000{,SQLERRD(6)=00000000{` | `None` |

## open-connection-lost: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `Failure when attempting to open DB2 CURSOR ACC-CURSOR. With SQL code=+00000923` | `None` |
| 2 | `INQACC: Check-For-Storm-Drain-DB2: Storm Drain condition (DB2 Connection lost ) has been met (+00000923).` | `None` |

## cursor-close-fails: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `Failure when attempting to close the DB2 CURSOR ACC-CURSOR. With SQL code=-00000501` | `None` |

## open-fails-link-abndproc-abends-afcr: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `INQACC: Check-For-Storm-Drain-VSAM: Storm Drain condition (Abend AFCR) has been met.` | `None` |

## open-fails-link-abndproc-abends-afcs: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `INQACC: Check-For-Storm-Drain-VSAM: Storm Drain condition (Abend AFCS) has been met.` | `None` |

## open-fails-link-abndproc-abends-afct: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `INQACC: Check-For-Storm-Drain-VSAM: Storm Drain condition (Abend AFCT) has been met.` | `None` |

## open-fails-link-abndproc-abends-afct-rollback-invreq: DISPLAY output differs

| line | COBOL | Java |
|---|---|---|
| 1 | `INQACC: Check-For-Storm-Drain-VSAM: Storm Drain condition (Abend AFCT) has been met.` | `None` |
| 2 | `INQACC: Unable to perform Syncpoint Rollback. Possible Integrity issue  following VSAM RLS abend.  RESP CODE=0000001F RESP2 CODE=0000020{` | `None` |
