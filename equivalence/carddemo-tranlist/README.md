# COTRN00C: COBOL vs Java, record by record

`app/cbl/COTRN00C.cbl` from [aws-mainframe-modernization-carddemo](https://github.com/aws-samples/aws-mainframe-modernization-carddemo), run as
job None step None (`PARM='None'`), on the same inputs as COBOL under
GnuCOBOL and as the generated Java, every output record diffed field by field, decimals exact.

| Java side | records equal |
|---|---|
| as generated (the stub) | 0 / 108 |
| generated + the hand port in `port/` | **108 / 108** |

- `report_ported.md`, `report_generated.md`: the two runs, every differing field.
- `port/`: the ported service (it replaces the generated one); each block names the COBOL paragraph it ports.
- `case.json`: the program, its datasets (keys, copybooks), PARM and pinned clock. CardDemo's transaction list (transaction CT00, program COTRN00C): ten transactions a page browsed from TRANSACT (STARTBR / READNEXT / READPREV / ENDBR, the amount through an edited picture, the date cut from the timestamp), PF8 / PF7 page forward and back, an 'S' beside one XCTLs to the view screen, a search id must be numeric. TRANSACT is loaded from CardDemo's own dailytran.txt (300 transactions, the 350-byte layout POSTTRAN posts into it). Derived from CardDemo (Apache-2.0; Copyright Amazon.com, Inc. or its affiliates): LICENSE and NOTICE here are the source's own.

Reproduce, from a GitGalaxy checkout (Docker and a JDK 17 + Maven needed):

```
python tests/tools/mainframe_corpus.py fetch aws-mainframe-modernization-carddemo
python tests/tools/equivalence.py run carddemo-tranlist                    # the port
python tests/tools/equivalence.py run carddemo-tranlist --generated-only   # the stub
```
