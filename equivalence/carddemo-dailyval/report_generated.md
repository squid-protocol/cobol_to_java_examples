# CBTRN01C -- COBOL vs Java (generated)

Case `carddemo-dailyval`: aws-mainframe-modernization-carddemo `app/cbl/CBTRN01C.cbl`, job None step None, PARM `None`, clock `2022/07/18 10:30:15.00`.

RETURN-CODE: COBOL `0`, Java `0`.

Key order covered: ASCII / ISO-8859-1 byte order on both sides (GnuCOBOL BDB, H2), not the mainframe's EBCDIC order.

| output | records equal | total | FILLER differs (not compared) |
|---|---|---|---|

| JVM environment | locale | time zone | equal to COBOL |
|---|---|---|---|
| default | en-US | UTC | **no** |

## Fault runs

Each run injects file statuses on both sides at the same statement (tests/equivalence/faults/ggfault.c for GnuCOBOL, the generated CobolFiles for Java) and is proven like the normal run: the same abend, or the same RETURN-CODE and outputs, and the same faults fired.

| fault | plan (DD OP NTH STATUS) | why | outcome | equal |
|---|---|---|---|---|
| open-dalytran | `DALYTRAN OPEN 1 35` | 35: OPEN of a file that is not present (IBM Enterprise COBOL for z/OS Language Reference, File status key values): 0000-DALYTRAN-OPEN -> ABEND U0999 | faults fired differ: COBOL ['DALYTRAN OPEN 1 35'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/4 lines equal | **no** |
| open-custfile | `CUSTFILE OPEN 1 35` | 35: OPEN of a file that is not present (IBM Enterprise COBOL for z/OS Language Reference, File status key values): 0100-CUSTFILE-OPEN -> ABEND U0999 | faults fired differ: COBOL ['CUSTFILE OPEN 1 35'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/4 lines equal | **no** |
| open-xreffile | `XREFFILE OPEN 1 35` | 35: OPEN of a file that is not present (IBM Enterprise COBOL for z/OS Language Reference, File status key values): 0200-XREFFILE-OPEN -> ABEND U0999 | faults fired differ: COBOL ['XREFFILE OPEN 1 35'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/4 lines equal | **no** |
| open-cardfile | `CARDFILE OPEN 1 35` | 35: OPEN of a file that is not present (IBM Enterprise COBOL for z/OS Language Reference, File status key values): 0300-CARDFILE-OPEN -> ABEND U0999 | faults fired differ: COBOL ['CARDFILE OPEN 1 35'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/4 lines equal | **no** |
| open-acctfile | `ACCTFILE OPEN 1 35` | 35: OPEN of a file that is not present (IBM Enterprise COBOL for z/OS Language Reference, File status key values): 0400-ACCTFILE-OPEN -> ABEND U0999 | faults fired differ: COBOL ['ACCTFILE OPEN 1 35'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/4 lines equal | **no** |
| open-tranfile | `TRANFILE OPEN 1 35` | 35: OPEN of a file that is not present (IBM Enterprise COBOL for z/OS Language Reference, File status key values): 0500-TRANFILE-OPEN -> ABEND U0999 | faults fired differ: COBOL ['TRANFILE OPEN 1 35'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/4 lines equal | **no** |
| dalytran-read-error | `DALYTRAN READ 3 30` | 30: permanent I/O error (IBM Enterprise COBOL for z/OS Language Reference, File status key values) on the third daily transaction: 1000-DALYTRAN-GET-NEXT -> ABEND U0999 | faults fired differ: COBOL ['DALYTRAN READ 3 30'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/16 lines equal | **no** |
| dalytran-early-end | `DALYTRAN READ 3 10` | 10: end of file (IBM Enterprise COBOL for z/OS Language Reference, File status key values) after two transactions: the second one's card and account are looked up again (the program's defect) and the step ends normally | faults fired differ: COBOL ['DALYTRAN READ 3 10'], Java []; SYSOUT: 0/19 lines equal | **no** |
| dalytran-empty | `DALYTRAN READ 1 10` | 10: end of file on the first READ (IBM Enterprise COBOL for z/OS Language Reference, File status key values): the loop body still looks up DALYTRAN-CARD-NUM, which no READ has set (a WORKING-STORAGE item without VALUE: GnuCOBOL's spaces, shown in the message) -- INVALID KEY, 'COULD NOT BE VERIFIED' (the program's defect) -- and the step ends normally | faults fired differ: COBOL ['DALYTRAN READ 1 10'], Java []; SYSOUT: 0/4 lines equal | **no** |
| dalytran-status-9 | `DALYTRAN READ 1 9A` | 9x: implementor-defined condition (IBM Enterprise COBOL for z/OS Language Reference, File status key values): Z-DISPLAY-IO-STATUS's non-numeric / 9 arm, then ABEND U0999 | faults fired differ: COBOL ['DALYTRAN READ 1 9A'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/4 lines equal | **no** |
| dalytran-status-92 | `DALYTRAN READ 1 92` | 92: logic error (IBM Enterprise COBOL for z/OS Language Reference, File status key values): numeric status with IO-STAT1 = '9', exercising the second arm of Z-DISPLAY-IO-STATUS when first arm is false; kills mutant 182c5f9e86 | faults fired differ: COBOL ['DALYTRAN READ 1 92'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/4 lines equal | **no** |
| card-not-found | `XREFFILE READ 1 23` | 23: no cross reference for the first card (IBM Enterprise COBOL for z/OS Language Reference, File status key values): INVALID KEY in 2000-LOOKUP-XREF, the transaction is skipped -- the step goes on | faults fired differ: COBOL ['XREFFILE READ 1 23'], Java []; SYSOUT: 0/1804 lines equal | **no** |
| xref-read-error-stale | `XREFFILE READ 2 30` | 30 on the second cross-reference READ (IBM Enterprise COBOL for z/OS Language Reference, File status key values): no INVALID KEY and no status test, so the second transaction's account is read with the FIRST one's XREF-ACCT-ID (the program's defect) -- the step goes on | faults fired differ: COBOL ['XREFFILE READ 2 30'], Java []; SYSOUT: 0/1803 lines equal | **no** |
| account-not-found | `ACCTFILE READ 1 23` | 23: no account for the first transaction (IBM Enterprise COBOL for z/OS Language Reference, File status key values): INVALID KEY in 3000-READ-ACCOUNT, 'ACCOUNT ... NOT FOUND' -- the step goes on | faults fired differ: COBOL ['ACCTFILE READ 1 23'], Java []; SYSOUT: 0/1808 lines equal | **no** |
| account-read-error-silent | `ACCTFILE READ 1 30` | 30 on the first account READ (IBM Enterprise COBOL for z/OS Language Reference, File status key values): neither INVALID KEY phrase runs and nothing tests the status, so the failed read goes unreported (the program's defect) -- the step goes on | faults fired differ: COBOL ['ACCTFILE READ 1 30'], Java []; SYSOUT: 0/1806 lines equal | **no** |
| close-dalytran | `DALYTRAN CLOSE 1 30` | 30: permanent I/O error (IBM Enterprise COBOL for z/OS Language Reference, File status key values) closing DALYTRAN: 9000-DALYTRAN-CLOSE says 'ERROR CLOSING CUSTOMER FILE' and shows CUSTFILE-STATUS, 0000 (the program's defect) -> ABEND U0999 | faults fired differ: COBOL ['DALYTRAN CLOSE 1 30'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/1809 lines equal | **no** |
| close-custfile | `CUSTFILE CLOSE 1 30` | 30: permanent I/O error (IBM Enterprise COBOL for z/OS Language Reference, File status key values) closing CUSTFILE: 9100-CUSTFILE-CLOSE -> ABEND U0999 | faults fired differ: COBOL ['CUSTFILE CLOSE 1 30'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/1809 lines equal | **no** |
| close-xreffile | `XREFFILE CLOSE 1 30` | 30: permanent I/O error (IBM Enterprise COBOL for z/OS Language Reference, File status key values) closing XREFFILE: 9200-XREFFILE-CLOSE -> ABEND U0999 | faults fired differ: COBOL ['XREFFILE CLOSE 1 30'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/1809 lines equal | **no** |
| close-cardfile | `CARDFILE CLOSE 1 30` | 30: permanent I/O error (IBM Enterprise COBOL for z/OS Language Reference, File status key values) closing CARDFILE: 9300-CARDFILE-CLOSE -> ABEND U0999 | faults fired differ: COBOL ['CARDFILE CLOSE 1 30'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/1809 lines equal | **no** |
| close-acctfile | `ACCTFILE CLOSE 1 30` | 30: permanent I/O error (IBM Enterprise COBOL for z/OS Language Reference, File status key values) closing ACCTFILE: 9400-ACCTFILE-CLOSE -> ABEND U0999 | faults fired differ: COBOL ['ACCTFILE CLOSE 1 30'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/1809 lines equal | **no** |
| close-tranfile | `TRANFILE CLOSE 1 30` | 30: permanent I/O error (IBM Enterprise COBOL for z/OS Language Reference, File status key values) closing TRANFILE: 9500-TRANFILE-CLOSE -> ABEND U0999 | faults fired differ: COBOL ['TRANFILE CLOSE 1 30'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/1809 lines equal | **no** |

## COBOL coverage (#4023)

CBTRN01C: not proven; 22 runs cover 18/18 paragraphs and 65/66 branches.

Live code no run reached:

- IF at line 165 in `MAIN-PARA`: never false
