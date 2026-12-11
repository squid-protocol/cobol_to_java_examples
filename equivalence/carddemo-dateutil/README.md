# CSUTLDTC: COBOL vs Java, record by record

`app/cbl/CSUTLDTC.cbl` from [aws-mainframe-modernization-carddemo](https://github.com/aws-samples/aws-mainframe-modernization-carddemo), run as
job None step None (`PARM='None'`), on the same inputs as COBOL under
GnuCOBOL and as the generated Java, every output record diffed field by field, decimals exact.

| Java side | records equal |
|---|---|
| as generated (the stub) | 0 / 36 |
| generated + the hand port in `port/` | **36 / 36** |

- `report_ported.md`, `report_generated.md`: the two runs, every differing field.
- `port/`: the ported service (it replaces the generated one); each block names the COBOL paragraph it ports.
- `case.json`: the program, its datasets (keys, copybooks), PARM and pinned clock. CardDemo's shared date check CSUTLDTC, CALLed by COTRN02C, CORPT00C and the CSUTLDPY copybook: it passes the date and picture to the Language Environment service CEEDAYS and returns a message (severity, message number, result, date, picture) in LS-RESULT, and the severity as RETURN-CODE. GnuCOBOL has no CEEDAYS: the COBOL side runs against tests/equivalence/le/ceedays.c, a model of IBM's documented behaviour for the pictures it models (YYYY-MM-DD and its '/' and '.' forms) -- every call here is one of those; each `why` cites the rule. CardDemo's callers also pass 'YYYYMMDD' in the 10-byte field, which that model does not cover (how CEEDAYS treats the trailing blanks is not modelled), so no call here uses it; a month outside 1-12 is 2508 on the owner's ruling of 2026-10-29 (IBM's documentation does not settle 2508 vs 2517; register L1, ASSUMED), run by month-13 and month-00. Derived from CardDemo (Apache-2.0; Copyright Amazon.com, Inc. or its affiliates): LICENSE and NOTICE here are the source's own.

Reproduce, from a GitGalaxy checkout (Docker and a JDK 17 + Maven needed):

```
python tests/tools/mainframe_corpus.py fetch aws-mainframe-modernization-carddemo
python tests/tools/equivalence.py run carddemo-dateutil                    # the port
python tests/tools/equivalence.py run carddemo-dateutil --generated-only   # the stub
```
