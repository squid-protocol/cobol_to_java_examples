# CBTRN02C: COBOL vs Java, record by record

`app/cbl/CBTRN02C.cbl` from [aws-mainframe-modernization-carddemo](https://github.com/aws-samples/aws-mainframe-modernization-carddemo), run as
job POSTTRAN step STEP15 (`PARM='None'`), on the same inputs as COBOL under
GnuCOBOL and as the generated Java, every output record diffed field by field, decimals exact.

| Java side | records equal |
|---|---|
| as generated (the stub) | 0 / 455 |
| generated + the hand port in `port/` | **455 / 455** |

- `report_ported.md`, `report_generated.md`: the two runs, every differing field.
- `port/`: the ported service (it replaces the generated one); each block names the COBOL paragraph it ports.
- `case.json`: the program, its datasets (keys, copybooks), PARM and pinned clock. Job POSTTRAN step STEP15: CardDemo's own daily transactions posted against its accounts, cross references and category balances. Every input is the corpus's data. Derived from CardDemo (Apache-2.0; Copyright Amazon.com, Inc. or its affiliates): LICENSE and NOTICE here are the source's own. #4049 (the test-strengthening loop, tests/tools/strengthen.py, claude-sonnet-5-5; the expected results are the COBOL's own): records appended to DALYTRAN (dailytran.txt) -- expired-one-day-before-orig: Account 2 expires 2024-08-11, so this is the first record to take the 103 expired branch; the shifted-offset comparison would not reject it.; orig-date-equals-expiry: The date equals the account expiry date, so the original posts the record while a comparison that also rejects equal dates would reject it.; orig-year-1999-shifted-offset: The shifted slice starts with '9', which is greater than the expiry's leading '2', so the mutant wrongly rejects this valid record and the original posts it.; orig-ts-far-after-expiry-valid-card: A valid card and a tiny amount reach the expiry comparison, with an origination date far past any account expiry so the false branch (reason 103) is taken.; expiry-fail-second-account-small-amt: A second account with a minimal amount and a far-future origination date reaches the expired-account rejection without tripping the overlimit check..

Reproduce, from a GitGalaxy checkout (Docker and a JDK 17 + Maven needed):

```
python tests/tools/mainframe_corpus.py fetch aws-mainframe-modernization-carddemo
python tests/tools/equivalence.py run carddemo-posttran                    # the port
python tests/tools/equivalence.py run carddemo-posttran --generated-only   # the stub
```
