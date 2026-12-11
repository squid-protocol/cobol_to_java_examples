# DFSORTST -- COBOL vs Java (ported)

Case `carddemo-sort-sorttest`: aws-mainframe-modernization-carddemo `@case/DFSORTST.cbl`, job SORTTEST step STEP05R, PARM `None`, clock `2022/07/18 10:30:15.00`.

RETURN-CODE: COBOL `0`, Java `0`.

Key order covered: ASCII / ISO-8859-1 byte order on both sides (GnuCOBOL BDB, H2), not the mainframe's EBCDIC order.

| output | records equal | total | FILLER differs (not compared) |
|---|---|---|---|
| SORTOUT | 20 | 20 | 0 |

| JVM environment | locale | time zone | equal to COBOL |
|---|---|---|---|
| default | en-US | UTC | yes |

## Fault runs

Each run injects file statuses on both sides at the same statement (tests/equivalence/faults/ggfault.c for GnuCOBOL, the generated CobolFiles for Java) and is proven like the normal run: the same abend, or the same RETURN-CODE and outputs, and the same faults fired.

| fault | plan (DD OP NTH STATUS) | why | outcome | equal |
|---|---|---|---|---|
| sortin-eof | `SORTIN READ 2 10` | #10497: the second READ of SORTIN ends the file (status 10, AT END; IBM Enterprise COBOL for z/OS Language Reference, File status key values), so only the first record is read by the input procedure; its AT END sets W-EOF and the sort runs on what was released: a run per sort-input DD, so the DD label is compared | both end RETURN-CODE 0 | yes |

## COBOL coverage (#4023)

DFSORTST: proven on 2 runs, covering 1/1 paragraphs and 0/0 branches.

Dead (nothing can reach them): `READ-ALL`, `WRITE-ALL`.
**The engine calls these dead, but a run entered them** (a reachability defect): `READ-ALL`, `WRITE-ALL`.
