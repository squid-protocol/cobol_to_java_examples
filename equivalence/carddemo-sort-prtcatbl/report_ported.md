# DFSORTST -- COBOL vs Java (ported)

Case `carddemo-sort-prtcatbl`: aws-mainframe-modernization-carddemo `@case/DFSORTST.cbl`, job PRTCATBL step STEP10R, PARM `None`, clock `2022/07/18 10:30:15.00`.

RETURN-CODE: COBOL `0`, Java `0`.

Key order covered: ASCII / ISO-8859-1 byte order on both sides (GnuCOBOL BDB, H2), not the mainframe's EBCDIC order.

| output | records equal | total | FILLER differs (not compared) |
|---|---|---|---|
| SORTOUT | 50 | 50 | 0 |

| JVM environment | locale | time zone | equal to COBOL |
|---|---|---|---|
| default | en-US | UTC | yes |

## COBOL coverage (#4023)

DFSORTST: proven on 1 run, covering 1/1 paragraphs and 0/0 branches.

Dead (nothing can reach them): `BUILD-OUT`, `READ-ALL`, `WRITE-ALL`.
**The engine calls these dead, but a run entered them** (a reachability defect): `BUILD-OUT`, `READ-ALL`, `WRITE-ALL`.
