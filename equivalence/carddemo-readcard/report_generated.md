# CBACT02C -- COBOL vs Java (generated)

Case `carddemo-readcard`: aws-mainframe-modernization-carddemo `app/cbl/CBACT02C.cbl`, job READCARD step STEP05, PARM `None`, clock `2022/07/18 10:30:15.00`.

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
| open-cardfile | `CARDFILE OPEN 1 35` | 35: OPEN of a file that is not present (IBM Enterprise COBOL for z/OS Language Reference, File status key values): 'ERROR OPENING CARDFILE' from 0000-CARDFILE-OPEN, 9910-DISPLAY-IO-STATUS, then 9999-ABEND-PROGRAM -> ABEND U0999 | faults fired differ: COBOL ['CARDFILE OPEN 1 35'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/4 lines equal | **no** |
| open-cardfile-verified | `CARDFILE OPEN 1 97` | 97: OPEN successful, file integrity verified (IBM Enterprise COBOL for z/OS Language Reference, File status key values) -- a SUCCESSFUL open, but 0000-CARDFILE-OPEN accepts only '00', so the step abends (the program's defect) through 9910-DISPLAY-IO-STATUS's 9 arm, then 9999-ABEND-PROGRAM -> ABEND U0999 | faults fired differ: COBOL ['CARDFILE OPEN 1 97'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/4 lines equal | **no** |
| cardfile-read-error | `CARDFILE READ 3 30` | 30: permanent I/O error (IBM Enterprise COBOL for z/OS Language Reference, File status key values) on the third card: 'ERROR READING ...' from 1000-CARDFILE-GET-NEXT after two cards are displayed, 9910-DISPLAY-IO-STATUS, then 9999-ABEND-PROGRAM -> ABEND U0999 | faults fired differ: COBOL ['CARDFILE READ 3 30'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/6 lines equal | **no** |
| cardfile-early-end | `CARDFILE READ 3 10` | 10: end of file (IBM Enterprise COBOL for z/OS Language Reference, File status key values) after two cards: END-OF-FILE is set, the file is closed and the step ends normally with what it has displayed | faults fired differ: COBOL ['CARDFILE READ 3 10'], Java []; SYSOUT: 0/4 lines equal | **no** |
| cardfile-status-9 | `CARDFILE READ 1 9A` | 9x: implementor-defined condition (IBM Enterprise COBOL for z/OS Language Reference, File status key values): 1000-CARDFILE-GET-NEXT -> 9910-DISPLAY-IO-STATUS's non-numeric / 9 arm, then 9999-ABEND-PROGRAM -> ABEND U0999 | faults fired differ: COBOL ['CARDFILE READ 1 9A'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/4 lines equal | **no** |
| close-cardfile | `CARDFILE CLOSE 1 30` | 30: permanent I/O error (IBM Enterprise COBOL for z/OS Language Reference, File status key values) closing CARDFILE after every record is displayed: 'ERROR CLOSING ...' from 9000-CARDFILE-CLOSE, 9910-DISPLAY-IO-STATUS, then 9999-ABEND-PROGRAM -> ABEND U0999 | faults fired differ: COBOL ['CARDFILE CLOSE 1 30'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/54 lines equal | **no** |

## COBOL coverage (#4023)

CBACT02C: not proven; 7 runs cover 5/5 paragraphs and 21/22 branches.

Live code no run reached:

- IF at line 75: never false
