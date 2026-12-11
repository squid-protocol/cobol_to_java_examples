# COSGN00C: COBOL vs Java, record by record

`app/cbl/COSGN00C.cbl` from [aws-mainframe-modernization-carddemo](https://github.com/aws-samples/aws-mainframe-modernization-carddemo), run as
job None step None (`PARM='None'`), on the same inputs as COBOL under
GnuCOBOL and as the generated Java, every output record diffed field by field, decimals exact.

| Java side | records equal |
|---|---|
| as generated (the stub) | 0 / 55 |
| generated + the hand port in `port/` | **55 / 55** |

- `report_ported.md`, `report_generated.md`: the two runs, every differing field.
- `port/`: the ported service (it replaces the generated one); each block names the COBOL paragraph it ports.
- `case.json`: the program, its datasets (keys, copybooks), PARM and pinned clock. CardDemo's sign-on (transaction CC00, program COSGN00C): the screen shows the region's APPLID and SYSID (EXEC CICS ASSIGN); ENTER upper-cases the user id and password, reads the user security record and XCTLs an administrator to COADM01C and a user to COMEN01C; a wrong password, an unknown id or an empty field shows the screen again; PF3 says goodbye in plain text. The region's identity is a deployment fact CardDemo does not fix: CARDDEMO / CICA here are illustrative values the case states, given alike to both sides. usrsec.txt is CardDemo's own DUSRSECJ in-stream data. Derived from CardDemo (Apache-2.0; Copyright Amazon.com, Inc. or its affiliates): LICENSE and NOTICE here are the source's own.

Reproduce, from a GitGalaxy checkout (Docker and a JDK 17 + Maven needed):

```
python tests/tools/mainframe_corpus.py fetch aws-mainframe-modernization-carddemo
python tests/tools/equivalence.py run carddemo-signon                    # the port
python tests/tools/equivalence.py run carddemo-signon --generated-only   # the stub
```
