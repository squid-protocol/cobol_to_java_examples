# CORPT00C: COBOL vs Java, record by record

`app/cbl/CORPT00C.cbl` from [aws-mainframe-modernization-carddemo](https://github.com/aws-samples/aws-mainframe-modernization-carddemo), run as
job None step None (`PARM='None'`), on the same inputs as COBOL under
GnuCOBOL and as the generated Java, every output record diffed field by field, decimals exact.

| Java side | records equal |
|---|---|
| as generated (the stub) | 0 / 191 |
| generated + the hand port in `port/` | **191 / 191** |

- `report_ported.md`, `report_generated.md`: the two runs, every differing field.
- `port/`: the ported service (it replaces the generated one); each block names the COBOL paragraph it ports.
- `case.json`: the program, its datasets (keys, copybooks), PARM and pinned clock. CardDemo's report request (transaction CR00, program CORPT00C): a monthly (the clock's month; the scenario that states its own clock, `monthly-in-december`, runs the December wrap), yearly or custom date range is validated -- the custom dates through CALL 'CSUTLDTC' (CEEDAYS; the COBOL side links CardDemo's CSUTLDTC and tests/equivalence/le/ceedays.c, the Java side its proven port from carddemo-dateutil) -- and, once confirmed, the program submits its in-line JCL with the dates filled in, one WRITEQ TD to the JOBS queue per line, each line compared. A month above 12 is flagged by the program but still passed to CSUTLDTC, where the CEEDAYS model refuses it (IBM leaves open which condition a month outside 1-12 raises), so no scenario uses one -- nor a non-numeric month, which NUMVAL-C turns into 00. Derived from CardDemo (Apache-2.0; Copyright Amazon.com, Inc. or its affiliates): LICENSE and NOTICE here are the source's own.

Reproduce, from a GitGalaxy checkout (Docker and a JDK 17 + Maven needed):

```
python tests/tools/mainframe_corpus.py fetch aws-mainframe-modernization-carddemo
python tests/tools/equivalence.py run carddemo-report                    # the port
python tests/tools/equivalence.py run carddemo-report --generated-only   # the stub
```
