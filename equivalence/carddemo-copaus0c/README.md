# COPAUS0C: COBOL vs Java, record by record

`app/app-authorization-ims-db2-mq/cbl/COPAUS0C.cbl` from [aws-mainframe-modernization-carddemo](https://github.com/aws-samples/aws-mainframe-modernization-carddemo), run as
job None step None (`PARM='None'`), on the same inputs as COBOL under
GnuCOBOL and as the generated Java, every output record diffed field by field, decimals exact.

| Java side | records equal |
|---|---|
| as generated (the stub) | 0 / 185 |
| generated + the hand port in `port/` | **185 / 185** |

- `report_ported.md`, `report_generated.md`: the two runs, every differing field.
- `port/`: the ported service (it replaces the generated one); each block names the COBOL paragraph it ports.
- `case.json`: the program, its datasets (keys, copybooks), PARM and pinned clock. CardDemo's pending-authorization summary screen (transaction CPVS, program COPAUS0C, app-authorization-ims-db2-mq): pseudo-conversational. Given an account it reads the card cross-reference (through the CXACAIX alternate index), the account and the customer, schedules PSB PSBPAUTB (EXEC DLI SCHD), reads the account's PAUTSUM0 summary segment (GU qualified by ACCNTID) and lists its PAUTDTL1 details five to a page (GNP, a sixth probes for a next page); PF8 / PF7 page forward and back by repositioning (GNP WHERE the page's key), an 'S' beside a row XCTLs to COPAUS1C, PF3 XCTLs to the caller. The PSB is released by SYNCPOINT before each SEND. The database is the corpus's own HD unload (22 roots, the last with a blank key left out), the VSAM files are CardDemo's data; the screen, the COMMAREA, every EXEC DLI / CICS event and the final database are compared. Derived from CardDemo (Apache-2.0; Copyright Amazon.com, Inc. or its affiliates): LICENSE and NOTICE here are the source's own.

Reproduce, from a GitGalaxy checkout (Docker and a JDK 17 + Maven needed):

```
python tests/tools/mainframe_corpus.py fetch aws-mainframe-modernization-carddemo
python tests/tools/equivalence.py run carddemo-copaus0c                    # the port
python tests/tools/equivalence.py run carddemo-copaus0c --generated-only   # the stub
```
