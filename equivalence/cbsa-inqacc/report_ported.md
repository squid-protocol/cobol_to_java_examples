# INQACC -- COBOL vs Java (ported), CICS

Case `cbsa-inqacc`: cics-banking-sample-application-cbsa `src/base/cobol_src/INQACC.cbl`, transaction OUAC, clock `2026/10/01 10:30:15.00`. Each scenario is one task; its events (SEND MAP, SEND TEXT, RETURN, XCTL, ABEND) are paired in order and compared field by field -- screen DATA fields and every COMMAREA field; a SEND MAP also its attribute, colour and highlight bytes, cursor and options (X'00' and X'40' are not claimed).

Stub files, from the engine's facts: `ABNDFILE` -> CBSA.CICSBSA.ABNDFILE key 12@0 via symbolic @BANK_PREFIX@.ABNDFILE

| scenario | events equal | total |
|---|---|---|
| current-found | 2 | 2 |
| saving-found | 2 | 2 |
| loan-negative-balance | 2 | 2 |
| mortgage-found | 2 | 2 |
| max-values-leap-day | 2 | 2 |
| overdraft-past-picture | 2 | 2 |
| negative-overdraft | 2 | 2 |
| account-zero | 2 | 2 |
| account-99999998 | 2 | 2 |
| last-account-sentinel | 2 | 2 |
| not-found | 2 | 2 |
| other-sort-code-not-found | 2 | 2 |
| blank-account-type | 2 | 2 |
| null-statement-date | 3 | 3 |
| open-deadlock-abends-ad2z | 4 | 4 |
| fetch-deadlock-abends-ad2z | 4 | 4 |
| open-connection-lost | 3 | 3 |
| cursor-close-fails | 3 | 3 |
| open-fails-link-abndproc-abends-afcr | 4 | 4 |
| open-fails-link-abndproc-abends-afcs | 4 | 4 |
| open-fails-link-abndproc-abends-afct | 4 | 4 |
| open-fails-link-abndproc-abends-afct-rollback-invreq | 5 | 5 |
| open-attach-abends-ad2x | 4 | 4 |
| current-found--sql-inqacc-270 | 3 | 3 |
| current-found--sql-inqacc-431 | 3 | 3 |
| last-account-sentinel--sql-inqacc-843 | 3 | 3 |

## Through the deployed entry points (java-facade, #4449)

Every scenario once more, entered through the program's Spring facade with the scenario's task handed to it through the joined region.

| scenario | events equal | total | entered by | verdict |
|---|---|---|---|---|
| current-found | 2 | 2 | INQACC.handleLink | pass |
| saving-found | 2 | 2 | INQACC.handleLink | pass |
| loan-negative-balance | 2 | 2 | INQACC.handleLink | pass |
| mortgage-found | 2 | 2 | INQACC.handleLink | pass |
| max-values-leap-day | 2 | 2 | INQACC.handleLink | pass |
| overdraft-past-picture | 2 | 2 | INQACC.handleLink | pass |
| negative-overdraft | 2 | 2 | INQACC.handleLink | pass |
| account-zero | 2 | 2 | INQACC.handleLink | pass |
| account-99999998 | 2 | 2 | INQACC.handleLink | pass |
| last-account-sentinel | 2 | 2 | INQACC.handleLink | pass |
| not-found | 2 | 2 | INQACC.handleLink | pass |
| other-sort-code-not-found | 2 | 2 | INQACC.handleLink | pass |
| blank-account-type | 2 | 2 | INQACC.handleLink | pass |
| null-statement-date | 3 | 3 | INQACC.handleLink, ABNDPROC.handleLink | pass |
| open-deadlock-abends-ad2z | 4 | 4 | INQACC.handleLink, ABNDPROC.handleLink | pass |
| fetch-deadlock-abends-ad2z | 4 | 4 | INQACC.handleLink, ABNDPROC.handleLink | pass |
| open-connection-lost | 3 | 3 | INQACC.handleLink, ABNDPROC.handleLink | pass |
| cursor-close-fails | 3 | 3 | INQACC.handleLink, ABNDPROC.handleLink | pass |
| open-fails-link-abndproc-abends-afcr | 4 | 4 | INQACC.handleLink | pass |
| open-fails-link-abndproc-abends-afcs | 4 | 4 | INQACC.handleLink | pass |
| open-fails-link-abndproc-abends-afct | 4 | 4 | INQACC.handleLink | pass |
| open-fails-link-abndproc-abends-afct-rollback-invreq | 5 | 5 | INQACC.handleLink, ABNDPROC.handleLink | pass |
| open-attach-abends-ad2x | 4 | 4 | INQACC.handleLink, ABNDPROC.handleLink | pass |
| current-found--sql-inqacc-270 | 3 | 3 | INQACC.handleLink, ABNDPROC.handleLink | pass |
| current-found--sql-inqacc-431 | 3 | 3 | INQACC.handleLink, ABNDPROC.handleLink | pass |
| last-account-sentinel--sql-inqacc-843 | 3 | 3 | INQACC.handleLink, ABNDPROC.handleLink | pass |

## COBOL coverage (#4023)

INQACC: proven on 26 scenarios, covering 24/25 paragraphs and 24/25 branches.

Dead (nothing can reach them): `A999`, `GMOFH999`.

Live code no run reached:

- paragraph `AH999` (line 821)
- IF at line 763 in `AH010`: never false
