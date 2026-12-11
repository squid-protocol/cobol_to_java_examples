# COUSR01C: COBOL vs Java, record by record

`app/cbl/COUSR01C.cbl` from [aws-mainframe-modernization-carddemo](https://github.com/aws-samples/aws-mainframe-modernization-carddemo), run as
job None step None (`PARM='None'`), on the same inputs as COBOL under
GnuCOBOL and as the generated Java, every output record diffed field by field, decimals exact.

| Java side | records equal |
|---|---|
| as generated (the stub) | 0 / 66 |
| generated + the hand port in `port/` | **66 / 66** |

- `report_ported.md`, `report_generated.md`: the two runs, every differing field.
- `port/`: the ported service (it replaces the generated one); each block names the COBOL paragraph it ports.
- `case.json`: the program, its datasets (keys, copybooks), PARM and pinned clock. CardDemo's add-user screen (transaction CU01, program COUSR01C): entered from the admin menu it sends the empty screen; re-entered with the five fields it validates them in order and WRITEs the user security record (DUPREC: 'User ID already exist...'); PF3 returns to the admin menu, PF4 clears. Its first proof of a CICS file update: each scenario's USRSEC file is compared after the task. usrsec.txt is the ten users of CardDemo's own app/jcl/DUSRSECJ.jcl in-stream data (SYSUT1 DD *). Derived from CardDemo (Apache-2.0; Copyright Amazon.com, Inc. or its affiliates): LICENSE and NOTICE here are the source's own.

Reproduce, from a GitGalaxy checkout (Docker and a JDK 17 + Maven needed):

```
python tests/tools/mainframe_corpus.py fetch aws-mainframe-modernization-carddemo
python tests/tools/equivalence.py run carddemo-useradd                    # the port
python tests/tools/equivalence.py run carddemo-useradd --generated-only   # the stub
```
