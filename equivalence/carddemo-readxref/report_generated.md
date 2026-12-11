# CBACT03C -- COBOL vs Java (generated)

Case `carddemo-readxref`: aws-mainframe-modernization-carddemo `app/cbl/CBACT03C.cbl`, job READXREF step STEP05, PARM `None`, clock `2022/07/18 10:30:15.00`.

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
| open-xreffile | `XREFFILE OPEN 1 35` | 35: OPEN of a file that is not present (IBM Enterprise COBOL for z/OS Language Reference, File status key values): 'ERROR OPENING XREFFILE' from 0000-XREFFILE-OPEN, 9910-DISPLAY-IO-STATUS, then 9999-ABEND-PROGRAM -> ABEND U0999 | faults fired differ: COBOL ['XREFFILE OPEN 1 35'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/4 lines equal | **no** |
| open-xreffile-verified | `XREFFILE OPEN 1 97` | 97: OPEN successful, file integrity verified (IBM Enterprise COBOL for z/OS Language Reference, File status key values) -- a SUCCESSFUL open, but 0000-XREFFILE-OPEN accepts only '00', so the step abends (the program's defect) through 9910-DISPLAY-IO-STATUS's 9 arm, then 9999-ABEND-PROGRAM -> ABEND U0999 | faults fired differ: COBOL ['XREFFILE OPEN 1 97'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/4 lines equal | **no** |
| xreffile-read-error | `XREFFILE READ 3 30` | 30: permanent I/O error (IBM Enterprise COBOL for z/OS Language Reference, File status key values) on the third cross reference: 'ERROR READING ...' from 1000-XREFFILE-GET-NEXT after two cross references are displayed, 9910-DISPLAY-IO-STATUS, then 9999-ABEND-PROGRAM -> ABEND U0999 | faults fired differ: COBOL ['XREFFILE READ 3 30'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/8 lines equal | **no** |
| xreffile-early-end | `XREFFILE READ 3 10` | 10: end of file (IBM Enterprise COBOL for z/OS Language Reference, File status key values) after two cross references: END-OF-FILE is set, the file is closed and the step ends normally with what it has displayed | faults fired differ: COBOL ['XREFFILE READ 3 10'], Java []; SYSOUT: 0/6 lines equal | **no** |
| xreffile-status-9 | `XREFFILE READ 1 9A` | 9x: implementor-defined condition (IBM Enterprise COBOL for z/OS Language Reference, File status key values): 1000-XREFFILE-GET-NEXT -> 9910-DISPLAY-IO-STATUS's non-numeric / 9 arm, then 9999-ABEND-PROGRAM -> ABEND U0999 | faults fired differ: COBOL ['XREFFILE READ 1 9A'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/4 lines equal | **no** |
| close-xreffile | `XREFFILE CLOSE 1 30` | 30: permanent I/O error (IBM Enterprise COBOL for z/OS Language Reference, File status key values) closing XREFFILE after every record is displayed: 'ERROR CLOSING ...' from 9000-XREFFILE-CLOSE, 9910-DISPLAY-IO-STATUS, then 9999-ABEND-PROGRAM -> ABEND U0999 | faults fired differ: COBOL ['XREFFILE CLOSE 1 30'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/104 lines equal | **no** |

## COBOL coverage (#4023)

CBACT03C: not proven; 7 runs cover 5/5 paragraphs and 21/22 branches.

Live code no run reached:

- IF at line 75: never false
