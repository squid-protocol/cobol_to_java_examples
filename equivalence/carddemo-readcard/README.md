# CBACT02C: COBOL vs Java, record by record

`app/cbl/CBACT02C.cbl` from [aws-mainframe-modernization-carddemo](https://github.com/aws-samples/aws-mainframe-modernization-carddemo), run as
job READCARD step STEP05 (`PARM='None'`), on the same inputs as COBOL under
GnuCOBOL and as the generated Java, every output record diffed field by field, decimals exact.

| Java side | records equal |
|---|---|
| as generated (the stub) | 0 / 0 |
| generated + the hand port in `port/` | **0 / 0** |

- `report_ported.md`, `report_generated.md`: the two runs, every differing field.
- `port/`: the ported service (it replaces the generated one); each block names the COBOL paragraph it ports.
- `case.json`: the program, its datasets (keys, copybooks), PARM and pinned clock. Job READCARD step STEP05: CBACT02C reads CardDemo's card master (the CARDDATA KSDS, carddata.txt) in key order and DISPLAYs each CARD-RECORD on SYSOUT between its START / END OF EXECUTION lines; it writes no file, so SYSOUT, RETURN-CODE and the abend are the outputs compared. Every input is the corpus's data. Derived from CardDemo (Apache-2.0; Copyright Amazon.com, Inc. or its affiliates): LICENSE and NOTICE here are the source's own.

Reproduce, from a GitGalaxy checkout (Docker and a JDK 17 + Maven needed):

```
python tests/tools/mainframe_corpus.py fetch aws-mainframe-modernization-carddemo
python tests/tools/equivalence.py run carddemo-readcard                    # the port
python tests/tools/equivalence.py run carddemo-readcard --generated-only   # the stub
```
