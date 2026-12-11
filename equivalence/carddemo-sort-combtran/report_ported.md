# DFSORTST -- COBOL vs Java (ported)

Case `carddemo-sort-combtran`: aws-mainframe-modernization-carddemo `@case/DFSORTST.cbl`, job COMBTRAN step STEP05R, PARM `None`, clock `2022/07/18 10:30:15.00`.

RETURN-CODE: COBOL `0`, Java `0`.

Key order covered: ASCII / ISO-8859-1 byte order on both sides (GnuCOBOL BDB, H2), not the mainframe's EBCDIC order.

| output | records equal | total | FILLER differs (not compared) |
|---|---|---|---|
| SORTOUT | 50 | 50 | 0 |

| JVM environment | locale | time zone | equal to COBOL |
|---|---|---|---|
| default | en-US | UTC | yes |

## Fault runs

Each run injects file statuses on both sides at the same statement (tests/equivalence/faults/ggfault.c for GnuCOBOL, the generated CobolFiles for Java) and is proven like the normal run: the same abend, or the same RETURN-CODE and outputs, and the same faults fired.

| fault | plan (DD OP NTH STATUS) | why | outcome | equal |
|---|---|---|---|---|
| sortin1-eof | `SORTIN1 READ 2 10` | #4268: the second READ of SORTIN1 ends the file (status 10, AT END; IBM Enterprise COBOL for z/OS Language Reference, File status key values), so only the first record is read by the SORT USING file's implicit read loop: a run per sort-input DD, so the DD label is compared | both end RETURN-CODE 0 | yes |
| sortin2-eof | `SORTIN2 READ 2 10` | #4268: the second READ of SORTIN2 ends the file (status 10, AT END; IBM Enterprise COBOL for z/OS Language Reference, File status key values), so only the first record is read by the SORT USING file's implicit read loop: a run per sort-input DD, so the DD label is compared | both end RETURN-CODE 0 | yes |

## COBOL coverage (#4023)

DFSORTST: proven on 3 runs, covering 1/1 paragraphs and 0/0 branches.

