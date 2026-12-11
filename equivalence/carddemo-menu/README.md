# COMEN01C: COBOL vs Java, record by record

`app/cbl/COMEN01C.cbl` from [aws-mainframe-modernization-carddemo](https://github.com/aws-samples/aws-mainframe-modernization-carddemo), run as
job None step None (`PARM='None'`), on the same inputs as COBOL under
GnuCOBOL and as the generated Java, every output record diffed field by field, decimals exact.

| Java side | records equal |
|---|---|
| as generated (the stub) | 0 / 36 |
| generated + the hand port in `port/` | **36 / 36** |

- `report_ported.md`, `report_generated.md`: the two runs, every differing field.
- `port/`: the ported service (it replaces the generated one); each block names the COBOL paragraph it ports.
- `case.json`: the program, its datasets (keys, copybooks), PARM and pinned clock. CardDemo's main menu (transaction CM00), pseudo-conversational: first entry sends the menu; re-entered with an option it XCTLs to the option's program (option 11, the authorization module, only when INQUIRE PROGRAM finds it installed), or re-sends the menu with a message; PF3 returns to sign-on. Options 0 and 12 are rejected, and are then still used as a subscript of the 11-entry table (CDEMO-MENU-OPT-USRTYPE(WS-OPTION)) -- storage beside the table, not an error, in COBOL; both stay inside the record. An option of 13 to 99 would read past the record (oracle_assumptions.md X8), so no scenario sends one. Derived from CardDemo (Apache-2.0; Copyright Amazon.com, Inc. or its affiliates): LICENSE and NOTICE here are the source's own.

Reproduce, from a GitGalaxy checkout (Docker and a JDK 17 + Maven needed):

```
python tests/tools/mainframe_corpus.py fetch aws-mainframe-modernization-carddemo
python tests/tools/equivalence.py run carddemo-menu                    # the port
python tests/tools/equivalence.py run carddemo-menu --generated-only   # the stub
```
