# CBCUS01C: COBOL vs Java, record by record

`app/cbl/CBCUS01C.cbl` from [aws-mainframe-modernization-carddemo](https://github.com/aws-samples/aws-mainframe-modernization-carddemo), run as
job READCUST step STEP05 (`PARM='None'`), on the same inputs as COBOL under
GnuCOBOL and as the generated Java, every output record diffed field by field, decimals exact.

| Java side | records equal |
|---|---|
| as generated (the stub) | 0 / 0 |
| generated + the hand port in `port/` | **0 / 0** |

- `report_ported.md`, `report_generated.md`: the two runs, every differing field.
- `port/`: the ported service (it replaces the generated one); each block names the COBOL paragraph it ports.
- `case.json`: the program, its datasets (keys, copybooks), PARM and pinned clock. Job READCUST step STEP05: CBCUS01C reads CardDemo's customer master (the CUSTDATA KSDS, custdata.txt) in key order and DISPLAYs each CUSTOMER-RECORD on SYSOUT; it writes no file, so SYSOUT, RETURN-CODE and the abend are the outputs compared. Every record is DISPLAYed TWICE -- once in 1000-CUSTFILE-GET-NEXT on status '00' and again in the main loop (the program's defect: CBACT02C has the first DISPLAY commented out). Every input is the corpus's data. Derived from CardDemo (Apache-2.0; Copyright Amazon.com, Inc. or its affiliates): LICENSE and NOTICE here are the source's own.

Reproduce, from a GitGalaxy checkout (Docker and a JDK 17 + Maven needed):

```
python tests/tools/mainframe_corpus.py fetch aws-mainframe-modernization-carddemo
python tests/tools/equivalence.py run carddemo-readcust                    # the port
python tests/tools/equivalence.py run carddemo-readcust --generated-only   # the stub
```
