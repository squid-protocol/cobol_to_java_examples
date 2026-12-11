# CBTRN03C -- COBOL vs Java (ported)

Case `carddemo-trnrpt`: aws-mainframe-modernization-carddemo `app/cbl/CBTRN03C.cbl`, job TRANREPT step STEP10R, PARM `None`, clock `2022/07/18 10:30:15.00`.

RETURN-CODE: COBOL `0`, Java `0`.

Key order covered: ASCII / ISO-8859-1 byte order on both sides (GnuCOBOL BDB, H2), not the mainframe's EBCDIC order.

| output | records equal | total | FILLER differs (not compared) |
|---|---|---|---|
| TRANREPT | 447 | 447 | 0 |

| JVM environment | locale | time zone | equal to COBOL |
|---|---|---|---|
| default | en-US | UTC | yes |

## Fault runs

Each run injects file statuses on both sides at the same statement (tests/equivalence/faults/ggfault.c for GnuCOBOL, the generated CobolFiles for Java) and is proven like the normal run: the same abend, or the same RETURN-CODE and outputs, and the same faults fired.

| fault | plan (DD OP NTH STATUS) | why | outcome | equal |
|---|---|---|---|---|
| open-tranfile | `TRANFILE OPEN 1 35` | 35: OPEN of a file that is not present (IBM Enterprise COBOL for z/OS Language Reference, File status key values): its 0x00 OPEN paragraph -> ABEND U0999 | both ABEND U0999 | yes |
| open-tranrept | `TRANREPT OPEN 1 37` | 37: OPEN of an OPEN mode the file does not permit (IBM Enterprise COBOL for z/OS Language Reference, File status key values): its 0x00 OPEN paragraph -> ABEND U0999 | both ABEND U0999 | yes |
| open-cardxref | `CARDXREF OPEN 1 35` | 35: OPEN of a file that is not present (IBM Enterprise COBOL for z/OS Language Reference, File status key values): its 0x00 OPEN paragraph -> ABEND U0999 | both ABEND U0999 | yes |
| open-trantype | `TRANTYPE OPEN 1 35` | 35: OPEN of a file that is not present (IBM Enterprise COBOL for z/OS Language Reference, File status key values): its 0x00 OPEN paragraph -> ABEND U0999 | both ABEND U0999 | yes |
| open-trancatg | `TRANCATG OPEN 1 35` | 35: OPEN of a file that is not present (IBM Enterprise COBOL for z/OS Language Reference, File status key values): its 0x00 OPEN paragraph -> ABEND U0999 | both ABEND U0999 | yes |
| open-dateparm | `DATEPARM OPEN 1 35` | 35: OPEN of a file that is not present (IBM Enterprise COBOL for z/OS Language Reference, File status key values): its 0x00 OPEN paragraph -> ABEND U0999 | both ABEND U0999 | yes |
| dateparm-read-error | `DATEPARM READ 1 30` | 30: permanent I/O error (IBM Enterprise COBOL for z/OS Language Reference, File status key values) reading the date range: 0550-DATEPARM-READ -> ABEND U0999 | both ABEND U0999 | yes |
| dateparm-empty | `DATEPARM READ 1 10` | 10: no date record (IBM Enterprise COBOL for z/OS Language Reference, File status key values): END-OF-FILE is set before the loop, so no report line is written and the step ends normally | both end RETURN-CODE 0 | yes |
| tranfile-read-error | `TRANFILE READ 3 30` | 30: permanent I/O error (IBM Enterprise COBOL for z/OS Language Reference, File status key values) on the third transaction: 1000-TRANFILE-GET-NEXT -> ABEND U0999 | both ABEND U0999 | yes |
| tranfile-early-end | `TRANFILE READ 3 10` | 10: end of file (IBM Enterprise COBOL for z/OS Language Reference, File status key values) after two transactions: the page and grand totals are written (the last amount added twice -- the program's defect) and the step ends | both end RETURN-CODE 0 | yes |
| tranfile-status-9 | `TRANFILE READ 1 9A` | 9x: implementor-defined condition (IBM Enterprise COBOL for z/OS Language Reference, File status key values): 9910-DISPLAY-IO-STATUS's non-numeric / 9 arm, then ABEND U0999 | both ABEND U0999 | yes |
| card-not-found | `CARDXREF READ 1 23` | 23: no cross reference for the first card (IBM Enterprise COBOL for z/OS Language Reference, File status key values): INVALID KEY in 1500-A-LOOKUP-XREF -> ABEND U0999 | both ABEND U0999 | yes |
| type-not-found | `TRANTYPE READ 1 23` | 23: no transaction type for the first transaction (IBM Enterprise COBOL for z/OS Language Reference, File status key values): 1500-B-LOOKUP-TRANTYPE -> ABEND U0999 | both ABEND U0999 | yes |
| category-not-found | `TRANCATG READ 1 23` | 23: no category for the first transaction (IBM Enterprise COBOL for z/OS Language Reference, File status key values): 1500-C-LOOKUP-TRANCATG -> ABEND U0999 | both ABEND U0999 | yes |
| xref-read-error-stale | `CARDXREF READ 2 30` | 30 on the second card's cross-reference READ (IBM Enterprise COBOL for z/OS Language Reference, File status key values): no INVALID KEY and no status test, so its lines show the FIRST card's account (the program's defect) -- the step goes on | both end RETURN-CODE 0 | yes |
| type-read-error-stale | `TRANTYPE READ 2 30` | 30 on the second type READ (IBM Enterprise COBOL for z/OS Language Reference, File status key values): its line shows the previous transaction's type description (the program's defect) | both end RETURN-CODE 0 | yes |
| category-read-error-stale | `TRANCATG READ 2 30` | 30 on the second category READ (IBM Enterprise COBOL for z/OS Language Reference, File status key values): its line shows the previous transaction's category description (the program's defect) | both end RETURN-CODE 0 | yes |
| report-write-error | `TRANREPT WRITE 5 30` | 30: permanent I/O error (IBM Enterprise COBOL for z/OS Language Reference, File status key values) writing the fifth report line: 1111-WRITE-REPORT-REC -> ABEND U0999 | both ABEND U0999 | yes |
| close-tranfile | `TRANFILE CLOSE 1 30` | 30: permanent I/O error (IBM Enterprise COBOL for z/OS Language Reference, File status key values) closing TRANFILE: its 9x00 CLOSE paragraph -> ABEND U0999 | both ABEND U0999 | yes |
| close-tranrept | `TRANREPT CLOSE 1 30` | 30: permanent I/O error (IBM Enterprise COBOL for z/OS Language Reference, File status key values) closing TRANREPT: its 9x00 CLOSE paragraph -> ABEND U0999 | both ABEND U0999 | yes |
| close-cardxref | `CARDXREF CLOSE 1 30` | 30: permanent I/O error (IBM Enterprise COBOL for z/OS Language Reference, File status key values) closing CARDXREF: its 9x00 CLOSE paragraph -> ABEND U0999 | both ABEND U0999 | yes |
| close-trantype | `TRANTYPE CLOSE 1 30` | 30: permanent I/O error (IBM Enterprise COBOL for z/OS Language Reference, File status key values) closing TRANTYPE: its 9x00 CLOSE paragraph -> ABEND U0999 | both ABEND U0999 | yes |
| close-trancatg | `TRANCATG CLOSE 1 30` | 30: permanent I/O error (IBM Enterprise COBOL for z/OS Language Reference, File status key values) closing TRANCATG: its 9x00 CLOSE paragraph -> ABEND U0999 | both ABEND U0999 | yes |
| close-dateparm | `DATEPARM CLOSE 1 30` | 30: permanent I/O error (IBM Enterprise COBOL for z/OS Language Reference, File status key values) closing DATEPARM: its 9x00 CLOSE paragraph -> ABEND U0999 | both ABEND U0999 | yes |

## COBOL coverage (#4023)

CBTRN03C: proven on 25 runs, covering 26/26 paragraphs and 81/82 branches.

Live code no run reached:

- IF at line 171: never false
