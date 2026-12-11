# CBTRN01C: COBOL vs Java, record by record

`app/cbl/CBTRN01C.cbl` from [aws-mainframe-modernization-carddemo](https://github.com/aws-samples/aws-mainframe-modernization-carddemo), run as
job None step None (`PARM='None'`), on the same inputs as COBOL under
GnuCOBOL and as the generated Java, every output record diffed field by field, decimals exact.

| Java side | records equal |
|---|---|
| as generated (the stub) | 0 / 0 |
| generated + the hand port in `port/` | **0 / 0** |

- `report_ported.md`, `report_generated.md`: the two runs, every differing field.
- `port/`: the ported service (it replaces the generated one); each block names the COBOL paragraph it ports.
- `case.json`: the program, its datasets (keys, copybooks), PARM and pinned clock. CBTRN01C, CardDemo's daily transaction validation: no JCL in the corpus runs it, so job and step are null and the DDs are its SELECTs' (DALYTRAN, CUSTFILE, XREFFILE, CARDFILE, ACCTFILE, TRANFILE). Each of CardDemo's daily transactions is DISPLAYed, its card looked up in the cross reference and its account read; every file is opened INPUT and none is written, so SYSOUT, RETURN-CODE and the abend are the outputs compared. CUSTFILE, CARDFILE and TRANFILE are opened and closed but never read. TRANFILE is the TRANSACT KSDS loaded as the corpus's TRANFILE.jcl STEP15 loads it (IDCAMS REPRO of the DALYTRAN initial file, dailytran.txt). At end of file the loop body still runs the lookups once more with the last transaction's card (the program's defect: SYSOUT shows the last transaction's xref and account reads twice). Every input is the corpus's data. Derived from CardDemo (Apache-2.0; Copyright Amazon.com, Inc. or its affiliates): LICENSE and NOTICE here are the source's own.

Reproduce, from a GitGalaxy checkout (Docker and a JDK 17 + Maven needed):

```
python tests/tools/mainframe_corpus.py fetch aws-mainframe-modernization-carddemo
python tests/tools/equivalence.py run carddemo-dailyval                    # the port
python tests/tools/equivalence.py run carddemo-dailyval --generated-only   # the stub
```
