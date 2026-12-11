# DFSORTST: COBOL vs Java, record by record

`@case/DFSORTST.cbl` from [aws-mainframe-modernization-carddemo](https://github.com/aws-samples/aws-mainframe-modernization-carddemo), run as
job CREASTMT step STEP010 (`PARM='None'`), on the same inputs as COBOL under
GnuCOBOL and as the generated Java, every output record diffed field by field, decimals exact.

| Java side | records equal |
|---|---|
| as generated (the stub) | 0 / 0 |
| generated + the hand port in `port/` | **100 / 100** |

- `report_ported.md`, `report_generated.md`: the two runs, every differing field.
- `port/`: the ported service (it replaces the generated one); each block names the COBOL paragraph it ports.
- `case.json`: the program, its datasets (keys, copybooks), PARM and pinned clock. AUTHORED VARIANT of carddemo-sort-creastmt (not CardDemo's deck): the same SORT and OUTREC, plus 329:22X, so each record is 350 bytes and matches the LRECL=350 of CardDemo's JCL SORTOUT DD and the 350-byte KSDS. IBM ends CardDemo's own 328-byte step with ICE043A (z/OS DFSORT Messages, Codes and Diagnosis Guide SC23-6879; register F4); padding the OUTREC to the LRECL is the manual's remedy. Used by carddemo-job-creastmt-padded to run STEP020 (IDCAMS) and STEP040 (CBSTM03A + CBSTM03B). Same 100 records (seed 8884), keys distinct. Derived from CardDemo (Apache-2.0; Copyright Amazon.com, Inc. or its affiliates): LICENSE and NOTICE here are the source's own.

Reproduce, from a GitGalaxy checkout (Docker and a JDK 17 + Maven needed):

```
python tests/tools/mainframe_corpus.py fetch aws-mainframe-modernization-carddemo
python tests/tools/equivalence.py run carddemo-sort-creastmt-padded                    # the port
python tests/tools/equivalence.py run carddemo-sort-creastmt-padded --generated-only   # the stub
```
