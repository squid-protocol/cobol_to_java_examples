# CBTRN02C -- COBOL vs Java (ported)

Case `carddemo-posttran`: aws-mainframe-modernization-carddemo `app/cbl/CBTRN02C.cbl`, job POSTTRAN step STEP15, PARM `None`, clock `2022/07/18 10:30:15.00`.

RETURN-CODE: COBOL `4`, Java `4`.

Key order covered: ASCII / ISO-8859-1 byte order on both sides (GnuCOBOL BDB, H2), not the mainframe's EBCDIC order.

| output | records equal | total | FILLER differs (not compared) |
|---|---|---|---|
| ACCTFILE | 50 | 50 | 0 |
| TCATBALF | 100 | 100 | 50 |
| TRANFILE | 264 | 264 | 0 |
| DALYREJS | 41 | 41 | 0 |

| JVM environment | locale | time zone | equal to COBOL |
|---|---|---|---|
| default | en-US | UTC | yes |

## Fault runs

Each run injects file statuses on both sides at the same statement (tests/equivalence/faults/ggfault.c for GnuCOBOL, the generated CobolFiles for Java) and is proven like the normal run: the same abend, or the same RETURN-CODE and outputs, and the same faults fired.

| fault | plan (DD OP NTH STATUS) | why | outcome | equal |
|---|---|---|---|---|
| open-dalytran | `DALYTRAN OPEN 1 35` | 35: OPEN of a file that is not present (IBM Enterprise COBOL for z/OS Language Reference, File status key values): its 0x00 OPEN paragraph -> ABEND U0999 | both ABEND U0999 | yes |
| open-tranfile | `TRANFILE OPEN 1 37` | 37: OPEN of an OPEN mode the file does not permit (IBM Enterprise COBOL for z/OS Language Reference, File status key values): its 0x00 OPEN paragraph -> ABEND U0999 | both ABEND U0999 | yes |
| open-xreffile | `XREFFILE OPEN 1 35` | 35: OPEN of a file that is not present (IBM Enterprise COBOL for z/OS Language Reference, File status key values): its 0x00 OPEN paragraph -> ABEND U0999 | both ABEND U0999 | yes |
| open-dalyrejs | `DALYREJS OPEN 1 37` | 37: OPEN of an OPEN mode the file does not permit (IBM Enterprise COBOL for z/OS Language Reference, File status key values): its 0x00 OPEN paragraph -> ABEND U0999 | both ABEND U0999 | yes |
| open-acctfile | `ACCTFILE OPEN 1 35` | 35: OPEN of a file that is not present (IBM Enterprise COBOL for z/OS Language Reference, File status key values): its 0x00 OPEN paragraph -> ABEND U0999 | both ABEND U0999 | yes |
| open-tcatbalf | `TCATBALF OPEN 1 35` | 35: OPEN of a file that is not present (IBM Enterprise COBOL for z/OS Language Reference, File status key values): its 0x00 OPEN paragraph -> ABEND U0999 | both ABEND U0999 | yes |
| dalytran-read-error | `DALYTRAN READ 3 30` | 30: permanent I/O error (IBM Enterprise COBOL for z/OS Language Reference, File status key values) on the third daily transaction: 1000-DALYTRAN-GET-NEXT -> ABEND U0999 | both ABEND U0999 | yes |
| dalytran-early-end | `DALYTRAN READ 3 10` | 10: end of file (IBM Enterprise COBOL for z/OS Language Reference, File status key values) after two transactions: the step ends normally with what it has posted | both end RETURN-CODE 0 | yes |
| dalytran-status-9 | `DALYTRAN READ 1 9A` | 9x: implementor-defined condition (IBM Enterprise COBOL for z/OS Language Reference, File status key values): 9910-DISPLAY-IO-STATUS's non-numeric / 9 arm, then ABEND U0999 | both ABEND U0999 | yes |
| card-not-found | `XREFFILE READ 1 23` | 23: no cross reference for the first card (IBM Enterprise COBOL for z/OS Language Reference, File status key values): INVALID KEY, rejected with reason 100 -- the step goes on | both end RETURN-CODE 4 | yes |
| xref-read-error-posts-stale | `XREFFILE READ 2 30` | 30 on the second cross-reference READ (IBM Enterprise COBOL for z/OS Language Reference, File status key values): no INVALID KEY and no status test, so the program posts the second transaction against the FIRST one's account (the program's defect) -- the step goes on | both end RETURN-CODE 4 | yes |
| account-not-found | `ACCTFILE READ 1 23` | 23: no account for the first transaction (IBM Enterprise COBOL for z/OS Language Reference, File status key values): INVALID KEY, rejected with reason 101 | both end RETURN-CODE 4 | yes |
| account-read-error-posts-stale | `ACCTFILE READ 2 30` | 30 on the second account READ (IBM Enterprise COBOL for z/OS Language Reference, File status key values): neither INVALID KEY phrase runs and nothing tests the status, so the previous ACCOUNT-RECORD is validated and rewritten (the program's defect) | both end RETURN-CODE 4 | yes |
| tcatbal-read-error | `TCATBALF READ 1 30` | 30: permanent I/O error (IBM Enterprise COBOL for z/OS Language Reference, File status key values) reading a category balance: 2700-UPDATE-TCATBAL -> ABEND U0999 | both ABEND U0999 | yes |
| tcatbal-missing-then-duplicate | `TCATBALF READ 1 23` | 23 on a balance that IS on file (IBM Enterprise COBOL for z/OS Language Reference, File status key values): 2700-A creates it, and the WRITE gets 22 (duplicate key) -> ABEND U0999 | both ABEND U0999 | yes |
| tcatbal-write-error | `TCATBALF WRITE 1 30` | 30: permanent I/O error (IBM Enterprise COBOL for z/OS Language Reference, File status key values) creating a category balance: 2700-A -> ABEND U0999 | both ABEND U0999 | yes |
| tcatbal-rewrite-error | `TCATBALF REWRITE 1 30` | 30: permanent I/O error (IBM Enterprise COBOL for z/OS Language Reference, File status key values) updating a category balance: 2700-B -> ABEND U0999 | both ABEND U0999 | yes |
| account-rewrite-error-ignored | `ACCTFILE REWRITE 1 30` | 30 on the first account REWRITE (IBM Enterprise COBOL for z/OS Language Reference, File status key values): 2800 never tests it, so the posting goes on and the account keeps its old balance on file (the program's defect) | both end RETURN-CODE 4 | yes |
| account-rewrite-not-found | `ACCTFILE REWRITE 1 23` | 23 on the first account REWRITE (IBM Enterprise COBOL for z/OS Language Reference, File status key values): INVALID KEY sets reason 109, which nothing reads -- the step goes on | both end RETURN-CODE 4 | yes |
| transaction-duplicate | `TRANFILE WRITE 1 22` | 22: duplicate key (IBM Enterprise COBOL for z/OS Language Reference, File status key values) writing the first posted transaction: 2900-WRITE-TRANSACTION-FILE -> ABEND U0999 | both ABEND U0999 | yes |
| transaction-write-error | `TRANFILE WRITE 2 30` | 30: permanent I/O error (IBM Enterprise COBOL for z/OS Language Reference, File status key values) writing the second posted transaction: 2900 -> ABEND U0999 | both ABEND U0999 | yes |
| reject-write-error | `DALYREJS WRITE 1 30` | 30: permanent I/O error (IBM Enterprise COBOL for z/OS Language Reference, File status key values) writing the first reject: 2500-WRITE-REJECT-REC -> ABEND U0999 | both ABEND U0999 | yes |
| close-dalytran | `DALYTRAN CLOSE 1 30` | 30: permanent I/O error (IBM Enterprise COBOL for z/OS Language Reference, File status key values) closing DALYTRAN: its 9x00 CLOSE paragraph -> ABEND U0999 | both ABEND U0999 | yes |
| close-tranfile | `TRANFILE CLOSE 1 30` | 30: permanent I/O error (IBM Enterprise COBOL for z/OS Language Reference, File status key values) closing TRANFILE: its 9x00 CLOSE paragraph -> ABEND U0999 | both ABEND U0999 | yes |
| close-xreffile | `XREFFILE CLOSE 1 30` | 30: permanent I/O error (IBM Enterprise COBOL for z/OS Language Reference, File status key values) closing XREFFILE: its 9x00 CLOSE paragraph -> ABEND U0999 | both ABEND U0999 | yes |
| close-dalyrejs | `DALYREJS CLOSE 1 30` | 30: permanent I/O error (IBM Enterprise COBOL for z/OS Language Reference, File status key values) closing DALYREJS: its 9x00 CLOSE paragraph -> ABEND U0999 | both ABEND U0999 | yes |
| close-acctfile | `ACCTFILE CLOSE 1 30` | 30: permanent I/O error (IBM Enterprise COBOL for z/OS Language Reference, File status key values) closing ACCTFILE: its 9x00 CLOSE paragraph -> ABEND U0999 | both ABEND U0999 | yes |
| close-tcatbalf | `TCATBALF CLOSE 1 30` | 30: permanent I/O error (IBM Enterprise COBOL for z/OS Language Reference, File status key values) closing TCATBALF: its 9x00 CLOSE paragraph -> ABEND U0999 | both ABEND U0999 | yes |

## COBOL coverage (#4023)

CBTRN02C: proven on 29 runs, covering 26/26 paragraphs and 95/96 branches.

Live code no run reached:

- IF at line 203: never false
