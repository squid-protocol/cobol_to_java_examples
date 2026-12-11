# CBTRN02C -- COBOL vs Java (generated)

Case `carddemo-posttran`: aws-mainframe-modernization-carddemo `app/cbl/CBTRN02C.cbl`, job POSTTRAN step STEP15, PARM `None`, clock `2022/07/18 10:30:15.00`.

RETURN-CODE: COBOL `4`, Java `0`.

Key order covered: ASCII / ISO-8859-1 byte order on both sides (GnuCOBOL BDB, H2), not the mainframe's EBCDIC order.

| output | records equal | total | FILLER differs (not compared) |
|---|---|---|---|
| ACCTFILE | 0 | 50 | 0 |
| TCATBALF | 0 | 100 | 0 |
| TRANFILE | 0 | 264 | 0 |
| DALYREJS | 0 | 41 | 0 |

| JVM environment | locale | time zone | equal to COBOL |
|---|---|---|---|
| default | en-US | UTC | **no** |

## Fault runs

Each run injects file statuses on both sides at the same statement (tests/equivalence/faults/ggfault.c for GnuCOBOL, the generated CobolFiles for Java) and is proven like the normal run: the same abend, or the same RETURN-CODE and outputs, and the same faults fired.

| fault | plan (DD OP NTH STATUS) | why | outcome | equal |
|---|---|---|---|---|
| open-dalytran | `DALYTRAN OPEN 1 35` | 35: OPEN of a file that is not present (IBM Enterprise COBOL for z/OS Language Reference, File status key values): its 0x00 OPEN paragraph -> ABEND U0999 | faults fired differ: COBOL ['DALYTRAN OPEN 1 35'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/4 lines equal | **no** |
| open-tranfile | `TRANFILE OPEN 1 37` | 37: OPEN of an OPEN mode the file does not permit (IBM Enterprise COBOL for z/OS Language Reference, File status key values): its 0x00 OPEN paragraph -> ABEND U0999 | faults fired differ: COBOL ['TRANFILE OPEN 1 37'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/4 lines equal | **no** |
| open-xreffile | `XREFFILE OPEN 1 35` | 35: OPEN of a file that is not present (IBM Enterprise COBOL for z/OS Language Reference, File status key values): its 0x00 OPEN paragraph -> ABEND U0999 | faults fired differ: COBOL ['XREFFILE OPEN 1 35'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/4 lines equal | **no** |
| open-dalyrejs | `DALYREJS OPEN 1 37` | 37: OPEN of an OPEN mode the file does not permit (IBM Enterprise COBOL for z/OS Language Reference, File status key values): its 0x00 OPEN paragraph -> ABEND U0999 | faults fired differ: COBOL ['DALYREJS OPEN 1 37'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/4 lines equal | **no** |
| open-acctfile | `ACCTFILE OPEN 1 35` | 35: OPEN of a file that is not present (IBM Enterprise COBOL for z/OS Language Reference, File status key values): its 0x00 OPEN paragraph -> ABEND U0999 | faults fired differ: COBOL ['ACCTFILE OPEN 1 35'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/4 lines equal | **no** |
| open-tcatbalf | `TCATBALF OPEN 1 35` | 35: OPEN of a file that is not present (IBM Enterprise COBOL for z/OS Language Reference, File status key values): its 0x00 OPEN paragraph -> ABEND U0999 | faults fired differ: COBOL ['TCATBALF OPEN 1 35'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/4 lines equal | **no** |
| dalytran-read-error | `DALYTRAN READ 3 30` | 30: permanent I/O error (IBM Enterprise COBOL for z/OS Language Reference, File status key values) on the third daily transaction: 1000-DALYTRAN-GET-NEXT -> ABEND U0999 | faults fired differ: COBOL ['DALYTRAN READ 3 30'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/5 lines equal | **no** |
| dalytran-early-end | `DALYTRAN READ 3 10` | 10: end of file (IBM Enterprise COBOL for z/OS Language Reference, File status key values) after two transactions: the step ends normally with what it has posted | faults fired differ: COBOL ['DALYTRAN READ 3 10'], Java []; ACCTFILE: 48/50 records equal; TCATBALF: 19/51 records equal; TRANFILE: 0/2 records equal; SYSOUT: 0/5 lines equal | **no** |
| dalytran-status-9 | `DALYTRAN READ 1 9A` | 9x: implementor-defined condition (IBM Enterprise COBOL for z/OS Language Reference, File status key values): 9910-DISPLAY-IO-STATUS's non-numeric / 9 arm, then ABEND U0999 | faults fired differ: COBOL ['DALYTRAN READ 1 9A'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/4 lines equal | **no** |
| card-not-found | `XREFFILE READ 1 23` | 23: no cross reference for the first card (IBM Enterprise COBOL for z/OS Language Reference, File status key values): INVALID KEY, rejected with reason 100 -- the step goes on | faults fired differ: COBOL ['XREFFILE READ 1 23'], Java []; RETURN-CODE: COBOL 4, Java 0; ACCTFILE: 0/50 records equal; TCATBALF: 0/100 records equal; TRANFILE: 0/263 records equal; DALYREJS: 0/42 records equal; SYSOUT: 0/54 lines equal | **no** |
| xref-read-error-posts-stale | `XREFFILE READ 2 30` | 30 on the second cross-reference READ (IBM Enterprise COBOL for z/OS Language Reference, File status key values): no INVALID KEY and no status test, so the program posts the second transaction against the FIRST one's account (the program's defect) -- the step goes on | faults fired differ: COBOL ['XREFFILE READ 2 30'], Java []; RETURN-CODE: COBOL 4, Java 0; ACCTFILE: 0/50 records equal; TCATBALF: 0/99 records equal; TRANFILE: 0/262 records equal; DALYREJS: 0/43 records equal; SYSOUT: 0/53 lines equal | **no** |
| account-not-found | `ACCTFILE READ 1 23` | 23: no account for the first transaction (IBM Enterprise COBOL for z/OS Language Reference, File status key values): INVALID KEY, rejected with reason 101 | faults fired differ: COBOL ['ACCTFILE READ 1 23'], Java []; RETURN-CODE: COBOL 4, Java 0; ACCTFILE: 0/50 records equal; TCATBALF: 0/100 records equal; TRANFILE: 0/263 records equal; DALYREJS: 0/42 records equal; SYSOUT: 0/54 lines equal | **no** |
| account-read-error-posts-stale | `ACCTFILE READ 2 30` | 30 on the second account READ (IBM Enterprise COBOL for z/OS Language Reference, File status key values): neither INVALID KEY phrase runs and nothing tests the status, so the previous ACCOUNT-RECORD is validated and rewritten (the program's defect) | faults fired differ: COBOL ['ACCTFILE READ 2 30'], Java []; RETURN-CODE: COBOL 4, Java 0; ACCTFILE: 0/50 records equal; TCATBALF: 0/100 records equal; TRANFILE: 0/262 records equal; DALYREJS: 0/43 records equal; SYSOUT: 0/54 lines equal | **no** |
| tcatbal-read-error | `TCATBALF READ 1 30` | 30: permanent I/O error (IBM Enterprise COBOL for z/OS Language Reference, File status key values) reading a category balance: 2700-UPDATE-TCATBAL -> ABEND U0999 | faults fired differ: COBOL ['TCATBALF READ 1 30'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/4 lines equal | **no** |
| tcatbal-missing-then-duplicate | `TCATBALF READ 1 23` | 23 on a balance that IS on file (IBM Enterprise COBOL for z/OS Language Reference, File status key values): 2700-A creates it, and the WRITE gets 22 (duplicate key) -> ABEND U0999 | faults fired differ: COBOL ['TCATBALF READ 1 23'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/5 lines equal | **no** |
| tcatbal-write-error | `TCATBALF WRITE 1 30` | 30: permanent I/O error (IBM Enterprise COBOL for z/OS Language Reference, File status key values) creating a category balance: 2700-A -> ABEND U0999 | faults fired differ: COBOL ['TCATBALF WRITE 1 30'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/5 lines equal | **no** |
| tcatbal-rewrite-error | `TCATBALF REWRITE 1 30` | 30: permanent I/O error (IBM Enterprise COBOL for z/OS Language Reference, File status key values) updating a category balance: 2700-B -> ABEND U0999 | faults fired differ: COBOL ['TCATBALF REWRITE 1 30'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/4 lines equal | **no** |
| account-rewrite-error-ignored | `ACCTFILE REWRITE 1 30` | 30 on the first account REWRITE (IBM Enterprise COBOL for z/OS Language Reference, File status key values): 2800 never tests it, so the posting goes on and the account keeps its old balance on file (the program's defect) | faults fired differ: COBOL ['ACCTFILE REWRITE 1 30'], Java []; RETURN-CODE: COBOL 4, Java 0; ACCTFILE: 0/50 records equal; TCATBALF: 0/100 records equal; TRANFILE: 0/264 records equal; DALYREJS: 0/41 records equal; SYSOUT: 0/54 lines equal | **no** |
| account-rewrite-not-found | `ACCTFILE REWRITE 1 23` | 23 on the first account REWRITE (IBM Enterprise COBOL for z/OS Language Reference, File status key values): INVALID KEY sets reason 109, which nothing reads -- the step goes on | faults fired differ: COBOL ['ACCTFILE REWRITE 1 23'], Java []; RETURN-CODE: COBOL 4, Java 0; ACCTFILE: 0/50 records equal; TCATBALF: 0/100 records equal; TRANFILE: 0/264 records equal; DALYREJS: 0/41 records equal; SYSOUT: 0/54 lines equal | **no** |
| transaction-duplicate | `TRANFILE WRITE 1 22` | 22: duplicate key (IBM Enterprise COBOL for z/OS Language Reference, File status key values) writing the first posted transaction: 2900-WRITE-TRANSACTION-FILE -> ABEND U0999 | faults fired differ: COBOL ['TRANFILE WRITE 1 22'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/4 lines equal | **no** |
| transaction-write-error | `TRANFILE WRITE 2 30` | 30: permanent I/O error (IBM Enterprise COBOL for z/OS Language Reference, File status key values) writing the second posted transaction: 2900 -> ABEND U0999 | faults fired differ: COBOL ['TRANFILE WRITE 2 30'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/5 lines equal | **no** |
| reject-write-error | `DALYREJS WRITE 1 30` | 30: permanent I/O error (IBM Enterprise COBOL for z/OS Language Reference, File status key values) writing the first reject: 2500-WRITE-REJECT-REC -> ABEND U0999 | faults fired differ: COBOL ['DALYREJS WRITE 1 30'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/7 lines equal | **no** |
| close-dalytran | `DALYTRAN CLOSE 1 30` | 30: permanent I/O error (IBM Enterprise COBOL for z/OS Language Reference, File status key values) closing DALYTRAN: its 9x00 CLOSE paragraph -> ABEND U0999 | faults fired differ: COBOL ['DALYTRAN CLOSE 1 30'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/54 lines equal | **no** |
| close-tranfile | `TRANFILE CLOSE 1 30` | 30: permanent I/O error (IBM Enterprise COBOL for z/OS Language Reference, File status key values) closing TRANFILE: its 9x00 CLOSE paragraph -> ABEND U0999 | faults fired differ: COBOL ['TRANFILE CLOSE 1 30'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/54 lines equal | **no** |
| close-xreffile | `XREFFILE CLOSE 1 30` | 30: permanent I/O error (IBM Enterprise COBOL for z/OS Language Reference, File status key values) closing XREFFILE: its 9x00 CLOSE paragraph -> ABEND U0999 | faults fired differ: COBOL ['XREFFILE CLOSE 1 30'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/54 lines equal | **no** |
| close-dalyrejs | `DALYREJS CLOSE 1 30` | 30: permanent I/O error (IBM Enterprise COBOL for z/OS Language Reference, File status key values) closing DALYREJS: its 9x00 CLOSE paragraph -> ABEND U0999 | faults fired differ: COBOL ['DALYREJS CLOSE 1 30'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/54 lines equal | **no** |
| close-acctfile | `ACCTFILE CLOSE 1 30` | 30: permanent I/O error (IBM Enterprise COBOL for z/OS Language Reference, File status key values) closing ACCTFILE: its 9x00 CLOSE paragraph -> ABEND U0999 | faults fired differ: COBOL ['ACCTFILE CLOSE 1 30'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/54 lines equal | **no** |
| close-tcatbalf | `TCATBALF CLOSE 1 30` | 30: permanent I/O error (IBM Enterprise COBOL for z/OS Language Reference, File status key values) closing TCATBALF: its 9x00 CLOSE paragraph -> ABEND U0999 | faults fired differ: COBOL ['TCATBALF CLOSE 1 30'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/54 lines equal | **no** |

## COBOL coverage (#4023)

CBTRN02C: not proven; 29 runs cover 26/26 paragraphs and 95/96 branches.

Live code no run reached:

- IF at line 203: never false

## ACCTFILE: differences

| record | field | COBOL | Java |
|---|---|---|---|
| 1 | ACCT-CURR-BAL | `1288.10` | `194.00` |
| 1 | ACCT-CURR-CYC-CREDIT | `1164.87` | `0.00` |
| 1 | ACCT-CURR-CYC-DEBIT | `-70.77` | `0.00` |
| 2 | ACCT-CURR-BAL | `1736.97` | `158.00` |
| 2 | ACCT-CURR-CYC-CREDIT | `2341.97` | `0.00` |
| 2 | ACCT-CURR-CYC-DEBIT | `-763.00` | `0.00` |
| 3 | ACCT-CURR-BAL | `1857.65` | `147.00` |
| 3 | ACCT-CURR-CYC-CREDIT | `2590.87` | `0.00` |
| 3 | ACCT-CURR-CYC-DEBIT | `-880.22` | `0.00` |
| 4 | ACCT-CURR-BAL | `1662.66` | `40.00` |
| 4 | ACCT-CURR-CYC-CREDIT | `1945.65` | `0.00` |
| 4 | ACCT-CURR-CYC-DEBIT | `-322.99` | `0.00` |
| 5 | ACCT-CURR-BAL | `1182.86` | `345.00` |
| 5 | ACCT-CURR-CYC-CREDIT | `1266.85` | `0.00` |
| 5 | ACCT-CURR-CYC-DEBIT | `-428.99` | `0.00` |
| 6 | ACCT-CURR-BAL | `2572.19` | `218.00` |
| 6 | ACCT-CURR-CYC-CREDIT | `2750.41` | `0.00` |
| 6 | ACCT-CURR-CYC-DEBIT | `-396.22` | `0.00` |
| 7 | ACCT-CURR-BAL | `900.21` | `193.00` |
| 7 | ACCT-CURR-CYC-CREDIT | `1287.09` | `0.00` |
| 7 | ACCT-CURR-CYC-DEBIT | `-579.88` | `0.00` |
| 8 | ACCT-CURR-BAL | `2138.08` | `605.00` |
| 8 | ACCT-CURR-CYC-CREDIT | `2368.19` | `0.00` |
| 8 | ACCT-CURR-CYC-DEBIT | `-835.11` | `0.00` |
| 9 | ACCT-CURR-BAL | `3207.55` | `560.00` |
| 9 | ACCT-CURR-CYC-CREDIT | `2907.66` | `0.00` |
| 9 | ACCT-CURR-CYC-DEBIT | `-260.11` | `0.00` |
| 10 | ACCT-CURR-BAL | `1150.76` | `159.00` |
| 10 | ACCT-CURR-CYC-CREDIT | `1529.20` | `0.00` |
| 10 | ACCT-CURR-CYC-DEBIT | `-537.44` | `0.00` |
| 11 | ACCT-CURR-BAL | `1539.99` | `212.00` |
| 11 | ACCT-CURR-CYC-CREDIT | `2072.76` | `0.00` |
| 11 | ACCT-CURR-CYC-DEBIT | `-744.77` | `0.00` |
| 12 | ACCT-CURR-BAL | `1770.65` | `176.00` |
| 12 | ACCT-CURR-CYC-CREDIT | `2357.09` | `0.00` |
| 12 | ACCT-CURR-CYC-DEBIT | `-762.44` | `0.00` |
| 13 | ACCT-CURR-BAL | `2860.10` | `41.00` |
| 13 | ACCT-CURR-CYC-CREDIT | `2875.87` | `0.00` |
| 13 | ACCT-CURR-CYC-DEBIT | `-56.77` | `0.00` |
| 14 | ACCT-CURR-BAL | `1475.99` | `15.00` |
| 14 | ACCT-CURR-CYC-CREDIT | `2171.65` | `0.00` |
| 14 | ACCT-CURR-CYC-DEBIT | `-710.66` | `0.00` |
| 15 | ACCT-CURR-BAL | `4212.54` | `489.00` |
| 15 | ACCT-CURR-CYC-CREDIT | `4081.98` | `0.00` |
| 15 | ACCT-CURR-CYC-DEBIT | `-358.44` | `0.00` |
| 16 | ACCT-CURR-BAL | `1808.88` | `733.00` |
| 16 | ACCT-CURR-CYC-CREDIT | `1346.87` | `0.00` |
| 16 | ACCT-CURR-CYC-DEBIT | `-270.99` | `0.00` |
| 17 | ACCT-CURR-BAL | `-621.56` | `33.00` |
| 17 | ACCT-CURR-CYC-CREDIT | `343.77` | `0.00` |
| 17 | ACCT-CURR-CYC-DEBIT | `-998.33` | `0.00` |
| 18 | ACCT-CURR-BAL | `2692.65` | `144.00` |
| 18 | ACCT-CURR-CYC-CREDIT | `2661.76` | `0.00` |
| 18 | ACCT-CURR-CYC-DEBIT | `-113.11` | `0.00` |
| 19 | ACCT-CURR-BAL | `3047.53` | `480.00` |
| 19 | ACCT-CURR-CYC-CREDIT | `2639.19` | `0.00` |
| 19 | ACCT-CURR-CYC-DEBIT | `-71.66` | `0.00` |
| 20 | ACCT-CURR-BAL | `1903.10` | `369.00` |
| 20 | ACCT-CURR-CYC-CREDIT | `2453.10` | `0.00` |
| 20 | ACCT-CURR-CYC-DEBIT | `-919.00` | `0.00` |
| 21 | ACCT-CURR-BAL | `958.88` | `112.00` |
| 21 | ACCT-CURR-CYC-CREDIT | `888.65` | `0.00` |
| 21 | ACCT-CURR-CYC-DEBIT | `-41.77` | `0.00` |
| 22 | ACCT-CURR-BAL | `2438.20` | `55.00` |
| 22 | ACCT-CURR-CYC-CREDIT | `3328.86` | `0.00` |
| 22 | ACCT-CURR-CYC-DEBIT | `-945.66` | `0.00` |
| 23 | ACCT-CURR-BAL | `1149.98` | `104.00` |
| 23 | ACCT-CURR-CYC-CREDIT | `1881.42` | `0.00` |
| 23 | ACCT-CURR-CYC-DEBIT | `-835.44` | `0.00` |
| 24 | ACCT-CURR-BAL | `1922.10` | `400.00` |
| 24 | ACCT-CURR-CYC-CREDIT | `2163.87` | `0.00` |
| 24 | ACCT-CURR-CYC-DEBIT | `-641.77` | `0.00` |
| 25 | ACCT-CURR-BAL | `743.76` | `61.00` |
| 25 | ACCT-CURR-CYC-CREDIT | `1589.76` | `0.00` |
| 25 | ACCT-CURR-CYC-DEBIT | `-907.00` | `0.00` |
| 26 | ACCT-CURR-BAL | `1193.87` | `46.00` |
| 26 | ACCT-CURR-CYC-CREDIT | `1519.87` | `0.00` |
| 26 | ACCT-CURR-CYC-DEBIT | `-372.00` | `0.00` |
| 27 | ACCT-CURR-BAL | `3495.65` | `284.00` |
| 27 | ACCT-CURR-CYC-CREDIT | `3584.64` | `0.00` |
| 27 | ACCT-CURR-CYC-DEBIT | `-372.99` | `0.00` |
| 28 | ACCT-CURR-BAL | `801.78` | `68.00` |
| 28 | ACCT-CURR-CYC-CREDIT | `809.00` | `0.00` |
| 28 | ACCT-CURR-CYC-DEBIT | `-75.22` | `0.00` |
| 29 | ACCT-CURR-BAL | `2657.64` | `339.00` |
| 29 | ACCT-CURR-CYC-CREDIT | `3170.97` | `0.00` |
| 29 | ACCT-CURR-CYC-DEBIT | `-852.33` | `0.00` |
| 30 | ACCT-CURR-BAL | `-898.89` | `2.00` |
| 30 | ACCT-CURR-CYC-CREDIT | `29.44` | `0.00` |
| 30 | ACCT-CURR-CYC-DEBIT | `-930.33` | `0.00` |
| 31 | ACCT-CURR-BAL | `333.10` | `31.00` |
| 31 | ACCT-CURR-CYC-CREDIT | `664.32` | `0.00` |
| 31 | ACCT-CURR-CYC-DEBIT | `-362.22` | `0.00` |
| 32 | ACCT-CURR-BAL | `460.56` | `30.00` |
| 32 | ACCT-CURR-CYC-CREDIT | `1173.55` | `0.00` |
| 32 | ACCT-CURR-CYC-DEBIT | `-742.99` | `0.00` |
| 33 | ACCT-CURR-BAL | `3354.43` | `410.00` |
| 33 | ACCT-CURR-CYC-CREDIT | `3389.98` | `0.00` |
| 33 | ACCT-CURR-CYC-DEBIT | `-445.55` | `0.00` |
| 34 | ACCT-CURR-BAL | `2369.32` | `253.00` |
| 34 | ACCT-CURR-CYC-CREDIT | `2573.87` | `0.00` |
| 34 | ACCT-CURR-CYC-DEBIT | `-457.55` | `0.00` |
| 35 | ACCT-CURR-BAL | `1005.21` | `166.00` |
| 35 | ACCT-CURR-CYC-CREDIT | `1339.20` | `0.00` |
| 35 | ACCT-CURR-CYC-DEBIT | `-499.99` | `0.00` |
| 36 | ACCT-CURR-BAL | `1980.43` | `110.00` |
| 36 | ACCT-CURR-CYC-CREDIT | `2309.76` | `0.00` |
| 36 | ACCT-CURR-CYC-DEBIT | `-439.33` | `0.00` |
| 37 | ACCT-CURR-BAL | `-125.88` | `7.00` |
| 37 | ACCT-CURR-CYC-DEBIT | `-132.88` | `0.00` |
| 38 | ACCT-CURR-BAL | `3061.53` | `612.00` |
| 38 | ACCT-CURR-CYC-CREDIT | `2987.75` | `0.00` |
| 38 | ACCT-CURR-CYC-DEBIT | `-538.22` | `0.00` |
| 39 | ACCT-CURR-BAL | `2822.88` | `843.00` |
| 39 | ACCT-CURR-CYC-CREDIT | `2050.87` | `0.00` |
| 39 | ACCT-CURR-CYC-DEBIT | `-70.99` | `0.00` |
| 40 | ACCT-CURR-BAL | `1652.10` | `43.00` |
| 40 | ACCT-CURR-CYC-CREDIT | `1635.09` | `0.00` |
| 40 | ACCT-CURR-CYC-DEBIT | `-25.99` | `0.00` |
| 41 | ACCT-CURR-BAL | `2017.87` | `375.00` |
| 41 | ACCT-CURR-CYC-CREDIT | `2399.53` | `0.00` |
| 41 | ACCT-CURR-CYC-DEBIT | `-756.66` | `0.00` |
| 42 | ACCT-CURR-BAL | `1965.31` | `302.00` |
| 42 | ACCT-CURR-CYC-CREDIT | `2164.75` | `0.00` |
| 42 | ACCT-CURR-CYC-DEBIT | `-501.44` | `0.00` |
| 43 | ACCT-CURR-BAL | `3305.19` | `610.00` |
| 43 | ACCT-CURR-CYC-CREDIT | `2938.19` | `0.00` |
| 43 | ACCT-CURR-CYC-DEBIT | `-243.00` | `0.00` |
| 44 | ACCT-CURR-BAL | `2059.87` | `263.00` |
| 44 | ACCT-CURR-CYC-CREDIT | `2012.20` | `0.00` |
| 44 | ACCT-CURR-CYC-DEBIT | `-215.33` | `0.00` |
| 45 | ACCT-CURR-BAL | `2248.77` | `186.00` |
| 45 | ACCT-CURR-CYC-CREDIT | `2407.54` | `0.00` |
| 45 | ACCT-CURR-CYC-DEBIT | `-344.77` | `0.00` |
| 46 | ACCT-CURR-BAL | `3538.41` | `396.00` |
| 46 | ACCT-CURR-CYC-CREDIT | `3577.41` | `0.00` |
| 46 | ACCT-CURR-CYC-DEBIT | `-435.00` | `0.00` |
| 47 | ACCT-CURR-BAL | `1044.66` | `32.00` |
| 47 | ACCT-CURR-CYC-CREDIT | `1598.10` | `0.00` |
| 47 | ACCT-CURR-CYC-DEBIT | `-585.44` | `0.00` |
| 48 | ACCT-CURR-BAL | `1202.89` | `226.00` |
| 48 | ACCT-CURR-CYC-CREDIT | `1512.77` | `0.00` |
| 48 | ACCT-CURR-CYC-DEBIT | `-535.88` | `0.00` |
| 49 | ACCT-CURR-BAL | `1133.31` | `100.00` |
| 49 | ACCT-CURR-CYC-CREDIT | `1996.08` | `0.00` |
| 49 | ACCT-CURR-CYC-DEBIT | `-962.77` | `0.00` |
| 50 | ACCT-CURR-BAL | `1945.87` | `492.00` |
| 50 | ACCT-CURR-CYC-CREDIT | `1501.75` | `0.00` |
| 50 | ACCT-CURR-CYC-DEBIT | `-47.88` | `0.00` |

## TCATBALF: differences

| record | field | COBOL | Java |
|---|---|---|---|
| 1 | TRAN-CAT-BAL | `1164.87` | `0.00` |
| 2 | TRANCAT-ACCT-ID | `1` | `2` |
| 2 | TRANCAT-TYPE-CD | `03` | `01` |
| 2 | TRAN-CAT-BAL | `-70.77` | `0.00` |
| 3 | TRANCAT-ACCT-ID | `2` | `3` |
| 3 | TRAN-CAT-BAL | `2341.97` | `0.00` |
| 4 | TRANCAT-ACCT-ID | `2` | `4` |
| 4 | TRANCAT-TYPE-CD | `03` | `01` |
| 4 | TRAN-CAT-BAL | `-763.00` | `0.00` |
| 5 | TRANCAT-ACCT-ID | `3` | `5` |
| 5 | TRAN-CAT-BAL | `2590.87` | `0.00` |
| 6 | TRANCAT-ACCT-ID | `3` | `6` |
| 6 | TRANCAT-TYPE-CD | `03` | `01` |
| 6 | TRAN-CAT-BAL | `-880.22` | `0.00` |
| 7 | TRANCAT-ACCT-ID | `4` | `7` |
| 7 | TRAN-CAT-BAL | `1945.65` | `0.00` |
| 8 | TRANCAT-ACCT-ID | `4` | `8` |
| 8 | TRANCAT-TYPE-CD | `03` | `01` |
| 8 | TRAN-CAT-BAL | `-322.99` | `0.00` |
| 9 | TRANCAT-ACCT-ID | `5` | `9` |
| 9 | TRAN-CAT-BAL | `1266.85` | `0.00` |
| 10 | TRANCAT-ACCT-ID | `5` | `10` |
| 10 | TRANCAT-TYPE-CD | `03` | `01` |
| 10 | TRAN-CAT-BAL | `-428.99` | `0.00` |
| 11 | TRANCAT-ACCT-ID | `6` | `11` |
| 11 | TRAN-CAT-BAL | `2750.41` | `0.00` |
| 12 | TRANCAT-ACCT-ID | `6` | `12` |
| 12 | TRANCAT-TYPE-CD | `03` | `01` |
| 12 | TRAN-CAT-BAL | `-396.22` | `0.00` |
| 13 | TRANCAT-ACCT-ID | `7` | `13` |
| 13 | TRAN-CAT-BAL | `1287.09` | `0.00` |
| 14 | TRANCAT-ACCT-ID | `7` | `14` |
| 14 | TRANCAT-TYPE-CD | `03` | `01` |
| 14 | TRAN-CAT-BAL | `-579.88` | `0.00` |
| 15 | TRANCAT-ACCT-ID | `8` | `15` |
| 15 | TRAN-CAT-BAL | `2368.19` | `0.00` |
| 16 | TRANCAT-ACCT-ID | `8` | `16` |
| 16 | TRANCAT-TYPE-CD | `03` | `01` |
| 16 | TRAN-CAT-BAL | `-835.11` | `0.00` |
| 17 | TRANCAT-ACCT-ID | `9` | `17` |
| 17 | TRAN-CAT-BAL | `2907.66` | `0.00` |
| 18 | TRANCAT-ACCT-ID | `9` | `18` |
| 18 | TRANCAT-TYPE-CD | `03` | `01` |
| 18 | TRAN-CAT-BAL | `-260.11` | `0.00` |
| 19 | TRANCAT-ACCT-ID | `10` | `19` |
| 19 | TRAN-CAT-BAL | `1529.20` | `0.00` |
| 20 | TRANCAT-ACCT-ID | `10` | `20` |
| 20 | TRANCAT-TYPE-CD | `03` | `01` |
| 20 | TRAN-CAT-BAL | `-537.44` | `0.00` |
| 21 | TRANCAT-ACCT-ID | `11` | `21` |
| 21 | TRAN-CAT-BAL | `2072.76` | `0.00` |
| 22 | TRANCAT-ACCT-ID | `11` | `22` |
| 22 | TRANCAT-TYPE-CD | `03` | `01` |
| 22 | TRAN-CAT-BAL | `-744.77` | `0.00` |
| 23 | TRANCAT-ACCT-ID | `12` | `23` |
| 23 | TRAN-CAT-BAL | `2357.09` | `0.00` |
| 24 | TRANCAT-ACCT-ID | `12` | `24` |
| 24 | TRANCAT-TYPE-CD | `03` | `01` |
| 24 | TRAN-CAT-BAL | `-762.44` | `0.00` |
| 25 | TRANCAT-ACCT-ID | `13` | `25` |
| 25 | TRAN-CAT-BAL | `2875.87` | `0.00` |
| 26 | TRANCAT-ACCT-ID | `13` | `26` |
| 26 | TRANCAT-TYPE-CD | `03` | `01` |
| 26 | TRAN-CAT-BAL | `-56.77` | `0.00` |
| 27 | TRANCAT-ACCT-ID | `14` | `27` |
| 27 | TRAN-CAT-BAL | `2171.65` | `0.00` |
| 28 | TRANCAT-ACCT-ID | `14` | `28` |
| 28 | TRANCAT-TYPE-CD | `03` | `01` |
| 28 | TRAN-CAT-BAL | `-710.66` | `0.00` |
| 29 | TRANCAT-ACCT-ID | `15` | `29` |
| 29 | TRAN-CAT-BAL | `4081.98` | `0.00` |
| 30 | TRANCAT-ACCT-ID | `15` | `30` |
| 30 | TRANCAT-TYPE-CD | `03` | `01` |
| 30 | TRAN-CAT-BAL | `-358.44` | `0.00` |
| 31 | TRANCAT-ACCT-ID | `16` | `31` |
| 31 | TRAN-CAT-BAL | `1346.87` | `0.00` |
| 32 | TRANCAT-ACCT-ID | `16` | `32` |
| 32 | TRANCAT-TYPE-CD | `03` | `01` |
| 32 | TRAN-CAT-BAL | `-270.99` | `0.00` |
| 33 | TRANCAT-ACCT-ID | `17` | `33` |
| 33 | TRAN-CAT-BAL | `343.77` | `0.00` |
| 34 | TRANCAT-ACCT-ID | `17` | `34` |
| 34 | TRANCAT-TYPE-CD | `03` | `01` |
| 34 | TRAN-CAT-BAL | `-998.33` | `0.00` |
| 35 | TRANCAT-ACCT-ID | `18` | `35` |
| 35 | TRAN-CAT-BAL | `2661.76` | `0.00` |
| 36 | TRANCAT-ACCT-ID | `18` | `36` |
| 36 | TRANCAT-TYPE-CD | `03` | `01` |
| 36 | TRAN-CAT-BAL | `-113.11` | `0.00` |
| 37 | TRANCAT-ACCT-ID | `19` | `37` |
| 37 | TRAN-CAT-BAL | `2639.19` | `0.00` |
| 38 | TRANCAT-ACCT-ID | `19` | `38` |
| 38 | TRANCAT-TYPE-CD | `03` | `01` |
| 38 | TRAN-CAT-BAL | `-71.66` | `0.00` |
| 39 | TRANCAT-ACCT-ID | `20` | `39` |
| 39 | TRAN-CAT-BAL | `2453.10` | `0.00` |
| 40 | TRANCAT-ACCT-ID | `20` | `40` |
| 40 | TRANCAT-TYPE-CD | `03` | `01` |
| 40 | TRAN-CAT-BAL | `-919.00` | `0.00` |
| 41 | TRANCAT-ACCT-ID | `21` | `41` |
| 41 | TRAN-CAT-BAL | `888.65` | `0.00` |
| 42 | TRANCAT-ACCT-ID | `21` | `42` |
| 42 | TRANCAT-TYPE-CD | `03` | `01` |
| 42 | TRAN-CAT-BAL | `-41.77` | `0.00` |
| 43 | TRANCAT-ACCT-ID | `22` | `43` |
| 43 | TRAN-CAT-BAL | `3328.86` | `0.00` |
| 44 | TRANCAT-ACCT-ID | `22` | `44` |
| 44 | TRANCAT-TYPE-CD | `03` | `01` |
| 44 | TRAN-CAT-BAL | `-945.66` | `0.00` |
| 45 | TRANCAT-ACCT-ID | `23` | `45` |
| 45 | TRAN-CAT-BAL | `1881.42` | `0.00` |
| 46 | TRANCAT-ACCT-ID | `23` | `46` |
| 46 | TRANCAT-TYPE-CD | `03` | `01` |
| 46 | TRAN-CAT-BAL | `-835.44` | `0.00` |
| 47 | TRANCAT-ACCT-ID | `24` | `47` |
| 47 | TRAN-CAT-BAL | `2163.87` | `0.00` |
| 48 | TRANCAT-ACCT-ID | `24` | `48` |
| 48 | TRANCAT-TYPE-CD | `03` | `01` |
| 48 | TRAN-CAT-BAL | `-641.77` | `0.00` |
| 49 | TRANCAT-ACCT-ID | `25` | `49` |
| 49 | TRAN-CAT-BAL | `1589.76` | `0.00` |
| 50 | TRANCAT-ACCT-ID | `25` | `50` |
| 50 | TRANCAT-TYPE-CD | `03` | `01` |
| 50 | TRAN-CAT-BAL | `-907.00` | `0.00` |
| 51 | (record) | present | - |
| 52 | (record) | present | - |
| 53 | (record) | present | - |
| 54 | (record) | present | - |
| 55 | (record) | present | - |
| 56 | (record) | present | - |
| 57 | (record) | present | - |
| 58 | (record) | present | - |
| 59 | (record) | present | - |
| 60 | (record) | present | - |
| 61 | (record) | present | - |
| 62 | (record) | present | - |
| 63 | (record) | present | - |
| 64 | (record) | present | - |
| 65 | (record) | present | - |
| 66 | (record) | present | - |
| 67 | (record) | present | - |
| 68 | (record) | present | - |
| 69 | (record) | present | - |
| 70 | (record) | present | - |
| 71 | (record) | present | - |
| 72 | (record) | present | - |
| 73 | (record) | present | - |
| 74 | (record) | present | - |
| 75 | (record) | present | - |
| 76 | (record) | present | - |
| 77 | (record) | present | - |
| 78 | (record) | present | - |
| 79 | (record) | present | - |
| 80 | (record) | present | - |
| 81 | (record) | present | - |
| 82 | (record) | present | - |
| 83 | (record) | present | - |
| 84 | (record) | present | - |
| 85 | (record) | present | - |
| 86 | (record) | present | - |
| 87 | (record) | present | - |
| 88 | (record) | present | - |
| 89 | (record) | present | - |
| 90 | (record) | present | - |
| 91 | (record) | present | - |
| 92 | (record) | present | - |
| 93 | (record) | present | - |
| 94 | (record) | present | - |
| 95 | (record) | present | - |
| 96 | (record) | present | - |
| 97 | (record) | present | - |
| 98 | (record) | present | - |
| 99 | (record) | present | - |
| 100 | (record) | present | - |

## TRANFILE: differences

| record | field | COBOL | Java |
|---|---|---|---|
| 1 | (record) | present | - |
| 2 | (record) | present | - |
| 3 | (record) | present | - |
| 4 | (record) | present | - |
| 5 | (record) | present | - |
| 6 | (record) | present | - |
| 7 | (record) | present | - |
| 8 | (record) | present | - |
| 9 | (record) | present | - |
| 10 | (record) | present | - |
| 11 | (record) | present | - |
| 12 | (record) | present | - |
| 13 | (record) | present | - |
| 14 | (record) | present | - |
| 15 | (record) | present | - |
| 16 | (record) | present | - |
| 17 | (record) | present | - |
| 18 | (record) | present | - |
| 19 | (record) | present | - |
| 20 | (record) | present | - |
| 21 | (record) | present | - |
| 22 | (record) | present | - |
| 23 | (record) | present | - |
| 24 | (record) | present | - |
| 25 | (record) | present | - |
| 26 | (record) | present | - |
| 27 | (record) | present | - |
| 28 | (record) | present | - |
| 29 | (record) | present | - |
| 30 | (record) | present | - |
| 31 | (record) | present | - |
| 32 | (record) | present | - |
| 33 | (record) | present | - |
| 34 | (record) | present | - |
| 35 | (record) | present | - |
| 36 | (record) | present | - |
| 37 | (record) | present | - |
| 38 | (record) | present | - |
| 39 | (record) | present | - |
| 40 | (record) | present | - |
| 41 | (record) | present | - |
| 42 | (record) | present | - |
| 43 | (record) | present | - |
| 44 | (record) | present | - |
| 45 | (record) | present | - |
| 46 | (record) | present | - |
| 47 | (record) | present | - |
| 48 | (record) | present | - |
| 49 | (record) | present | - |
| 50 | (record) | present | - |
| 51 | (record) | present | - |
| 52 | (record) | present | - |
| 53 | (record) | present | - |
| 54 | (record) | present | - |
| 55 | (record) | present | - |
| 56 | (record) | present | - |
| 57 | (record) | present | - |
| 58 | (record) | present | - |
| 59 | (record) | present | - |
| 60 | (record) | present | - |
| 61 | (record) | present | - |
| 62 | (record) | present | - |
| 63 | (record) | present | - |
| 64 | (record) | present | - |
| 65 | (record) | present | - |
| 66 | (record) | present | - |
| 67 | (record) | present | - |
| 68 | (record) | present | - |
| 69 | (record) | present | - |
| 70 | (record) | present | - |
| 71 | (record) | present | - |
| 72 | (record) | present | - |
| 73 | (record) | present | - |
| 74 | (record) | present | - |
| 75 | (record) | present | - |
| 76 | (record) | present | - |
| 77 | (record) | present | - |
| 78 | (record) | present | - |
| 79 | (record) | present | - |
| 80 | (record) | present | - |
| 81 | (record) | present | - |
| 82 | (record) | present | - |
| 83 | (record) | present | - |
| 84 | (record) | present | - |
| 85 | (record) | present | - |
| 86 | (record) | present | - |
| 87 | (record) | present | - |
| 88 | (record) | present | - |
| 89 | (record) | present | - |
| 90 | (record) | present | - |
| 91 | (record) | present | - |
| 92 | (record) | present | - |
| 93 | (record) | present | - |
| 94 | (record) | present | - |
| 95 | (record) | present | - |
| 96 | (record) | present | - |
| 97 | (record) | present | - |
| 98 | (record) | present | - |
| 99 | (record) | present | - |
| 100 | (record) | present | - |
| 101 | (record) | present | - |
| 102 | (record) | present | - |
| 103 | (record) | present | - |
| 104 | (record) | present | - |
| 105 | (record) | present | - |
| 106 | (record) | present | - |
| 107 | (record) | present | - |
| 108 | (record) | present | - |
| 109 | (record) | present | - |
| 110 | (record) | present | - |
| 111 | (record) | present | - |
| 112 | (record) | present | - |
| 113 | (record) | present | - |
| 114 | (record) | present | - |
| 115 | (record) | present | - |
| 116 | (record) | present | - |
| 117 | (record) | present | - |
| 118 | (record) | present | - |
| 119 | (record) | present | - |
| 120 | (record) | present | - |
| 121 | (record) | present | - |
| 122 | (record) | present | - |
| 123 | (record) | present | - |
| 124 | (record) | present | - |
| 125 | (record) | present | - |
| 126 | (record) | present | - |
| 127 | (record) | present | - |
| 128 | (record) | present | - |
| 129 | (record) | present | - |
| 130 | (record) | present | - |
| 131 | (record) | present | - |
| 132 | (record) | present | - |
| 133 | (record) | present | - |
| 134 | (record) | present | - |
| 135 | (record) | present | - |
| 136 | (record) | present | - |
| 137 | (record) | present | - |
| 138 | (record) | present | - |
| 139 | (record) | present | - |
| 140 | (record) | present | - |
| 141 | (record) | present | - |
| 142 | (record) | present | - |
| 143 | (record) | present | - |
| 144 | (record) | present | - |
| 145 | (record) | present | - |
| 146 | (record) | present | - |
| 147 | (record) | present | - |
| 148 | (record) | present | - |
| 149 | (record) | present | - |
| 150 | (record) | present | - |
| 151 | (record) | present | - |
| 152 | (record) | present | - |
| 153 | (record) | present | - |
| 154 | (record) | present | - |
| 155 | (record) | present | - |
| 156 | (record) | present | - |
| 157 | (record) | present | - |
| 158 | (record) | present | - |
| 159 | (record) | present | - |
| 160 | (record) | present | - |
| 161 | (record) | present | - |
| 162 | (record) | present | - |
| 163 | (record) | present | - |
| 164 | (record) | present | - |
| 165 | (record) | present | - |
| 166 | (record) | present | - |
| 167 | (record) | present | - |
| 168 | (record) | present | - |
| 169 | (record) | present | - |
| 170 | (record) | present | - |
| 171 | (record) | present | - |
| 172 | (record) | present | - |
| 173 | (record) | present | - |
| 174 | (record) | present | - |
| 175 | (record) | present | - |
| 176 | (record) | present | - |
| 177 | (record) | present | - |
| 178 | (record) | present | - |
| 179 | (record) | present | - |
| 180 | (record) | present | - |
| 181 | (record) | present | - |
| 182 | (record) | present | - |
| 183 | (record) | present | - |
| 184 | (record) | present | - |
| 185 | (record) | present | - |
| 186 | (record) | present | - |
| 187 | (record) | present | - |
| 188 | (record) | present | - |
| 189 | (record) | present | - |
| 190 | (record) | present | - |
| 191 | (record) | present | - |
| 192 | (record) | present | - |
| 193 | (record) | present | - |
| 194 | (record) | present | - |
| 195 | (record) | present | - |
| 196 | (record) | present | - |
| 197 | (record) | present | - |
| 198 | (record) | present | - |
| 199 | (record) | present | - |
| 200 | (record) | present | - |

## DALYREJS: differences

| record | field | COBOL | Java |
|---|---|---|---|
| 1 | (record) | present | - |
| 2 | (record) | present | - |
| 3 | (record) | present | - |
| 4 | (record) | present | - |
| 5 | (record) | present | - |
| 6 | (record) | present | - |
| 7 | (record) | present | - |
| 8 | (record) | present | - |
| 9 | (record) | present | - |
| 10 | (record) | present | - |
| 11 | (record) | present | - |
| 12 | (record) | present | - |
| 13 | (record) | present | - |
| 14 | (record) | present | - |
| 15 | (record) | present | - |
| 16 | (record) | present | - |
| 17 | (record) | present | - |
| 18 | (record) | present | - |
| 19 | (record) | present | - |
| 20 | (record) | present | - |
| 21 | (record) | present | - |
| 22 | (record) | present | - |
| 23 | (record) | present | - |
| 24 | (record) | present | - |
| 25 | (record) | present | - |
| 26 | (record) | present | - |
| 27 | (record) | present | - |
| 28 | (record) | present | - |
| 29 | (record) | present | - |
| 30 | (record) | present | - |
| 31 | (record) | present | - |
| 32 | (record) | present | - |
| 33 | (record) | present | - |
| 34 | (record) | present | - |
| 35 | (record) | present | - |
| 36 | (record) | present | - |
| 37 | (record) | present | - |
| 38 | (record) | present | - |
| 39 | (record) | present | - |
| 40 | (record) | present | - |
| 41 | (record) | present | - |
