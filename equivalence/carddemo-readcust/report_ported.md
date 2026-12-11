# CBCUS01C -- COBOL vs Java (ported)

Case `carddemo-readcust`: aws-mainframe-modernization-carddemo `app/cbl/CBCUS01C.cbl`, job READCUST step STEP05, PARM `None`, clock `2022/07/18 10:30:15.00`.

RETURN-CODE: COBOL `0`, Java `0`.

Key order covered: ASCII / ISO-8859-1 byte order on both sides (GnuCOBOL BDB, H2), not the mainframe's EBCDIC order.

| output | records equal | total | FILLER differs (not compared) |
|---|---|---|---|

| JVM environment | locale | time zone | equal to COBOL |
|---|---|---|---|
| default | en-US | UTC | yes |

## Fault runs

Each run injects file statuses on both sides at the same statement (tests/equivalence/faults/ggfault.c for GnuCOBOL, the generated CobolFiles for Java) and is proven like the normal run: the same abend, or the same RETURN-CODE and outputs, and the same faults fired.

| fault | plan (DD OP NTH STATUS) | why | outcome | equal |
|---|---|---|---|---|
| open-custfile | `CUSTFILE OPEN 1 35` | 35: OPEN of a file that is not present (IBM Enterprise COBOL for z/OS Language Reference, File status key values): 'ERROR OPENING CUSTFILE' from 0000-CUSTFILE-OPEN, Z-DISPLAY-IO-STATUS, then Z-ABEND-PROGRAM -> ABEND U0999 | both ABEND U0999 | yes |
| open-custfile-verified | `CUSTFILE OPEN 1 97` | 97: OPEN successful, file integrity verified (IBM Enterprise COBOL for z/OS Language Reference, File status key values) -- a SUCCESSFUL open, but 0000-CUSTFILE-OPEN accepts only '00', so the step abends (the program's defect) through Z-DISPLAY-IO-STATUS's 9 arm, then Z-ABEND-PROGRAM -> ABEND U0999 | both ABEND U0999 | yes |
| custfile-read-error | `CUSTFILE READ 3 30` | 30: permanent I/O error (IBM Enterprise COBOL for z/OS Language Reference, File status key values) on the third customer: 'ERROR READING ...' from 1000-CUSTFILE-GET-NEXT after two customers are displayed, Z-DISPLAY-IO-STATUS, then Z-ABEND-PROGRAM -> ABEND U0999 | both ABEND U0999 | yes |
| custfile-early-end | `CUSTFILE READ 3 10` | 10: end of file (IBM Enterprise COBOL for z/OS Language Reference, File status key values) after two customers: END-OF-FILE is set, the file is closed and the step ends normally with what it has displayed | both end RETURN-CODE 0 | yes |
| custfile-status-9 | `CUSTFILE READ 1 9A` | 9x: implementor-defined condition (IBM Enterprise COBOL for z/OS Language Reference, File status key values): 1000-CUSTFILE-GET-NEXT -> Z-DISPLAY-IO-STATUS's non-numeric / 9 arm, then Z-ABEND-PROGRAM -> ABEND U0999 | both ABEND U0999 | yes |
| close-custfile | `CUSTFILE CLOSE 1 30` | 30: permanent I/O error (IBM Enterprise COBOL for z/OS Language Reference, File status key values) closing CUSTFILE after every record is displayed: 'ERROR CLOSING ...' from 9000-CUSTFILE-CLOSE, Z-DISPLAY-IO-STATUS, then Z-ABEND-PROGRAM -> ABEND U0999 | both ABEND U0999 | yes |

## COBOL coverage (#4023)

CBCUS01C: proven on 7 runs, covering 5/5 paragraphs and 21/22 branches.

Live code no run reached:

- IF at line 75: never false
