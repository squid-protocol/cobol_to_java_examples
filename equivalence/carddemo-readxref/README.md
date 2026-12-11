# CBACT03C: COBOL vs Java, record by record

`app/cbl/CBACT03C.cbl` from [aws-mainframe-modernization-carddemo](https://github.com/aws-samples/aws-mainframe-modernization-carddemo), run as
job READXREF step STEP05 (`PARM='None'`), on the same inputs as COBOL under
GnuCOBOL and as the generated Java, every output record diffed field by field, decimals exact.

| Java side | records equal |
|---|---|
| as generated (the stub) | 0 / 0 |
| generated + the hand port in `port/` | **0 / 0** |

- `report_ported.md`, `report_generated.md`: the two runs, every differing field.
- `port/`: the ported service (it replaces the generated one); each block names the COBOL paragraph it ports.
- `case.json`: the program, its datasets (keys, copybooks), PARM and pinned clock. Job READXREF step STEP05: CBACT03C reads CardDemo's card / customer / account cross reference (the CARDXREF KSDS, cardxref.txt; its 36-byte lines padded to the 50-byte record) in key order and DISPLAYs each CARD-XREF-RECORD on SYSOUT; it writes no file, so SYSOUT, RETURN-CODE and the abend are the outputs compared. Every record is DISPLAYed TWICE -- once in 1000-XREFFILE-GET-NEXT on status '00' and again in the main loop (the program's defect: CBACT02C has the first DISPLAY commented out). Every input is the corpus's data. Derived from CardDemo (Apache-2.0; Copyright Amazon.com, Inc. or its affiliates): LICENSE and NOTICE here are the source's own.

Reproduce, from a GitGalaxy checkout (Docker and a JDK 17 + Maven needed):

```
python tests/tools/mainframe_corpus.py fetch aws-mainframe-modernization-carddemo
python tests/tools/equivalence.py run carddemo-readxref                    # the port
python tests/tools/equivalence.py run carddemo-readxref --generated-only   # the stub
```
