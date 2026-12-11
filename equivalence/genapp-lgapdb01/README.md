# LGAPDB01: COBOL vs Java, record by record

`base/src/lgapdb01.cbl` from [cics-genapp](https://github.com/cicsdev/cics-genapp), run as
job None step None (`PARM='None'`), on the same inputs as COBOL under
GnuCOBOL and as the generated Java, every output record diffed field by field, decimals exact.

| Java side | records equal |
|---|---|
| as generated (the stub) | 0 / 39 |
| generated + the hand port in `port/` | **98 / 98** |

- `report_ported.md`, `report_generated.md`: the two runs, every differing field.
- `port/`: the ported service (it replaces the generated one); each block names the COBOL paragraph it ports.
- `case.json`: the program, its datasets (keys, copybooks), PARM and pinned clock. GenApp's add-policy service (LGAPDB01, LINKed with the LGCMAREA COMMAREA, described by its caller LGAPOL01's record): the POLICY row is INSERTed with Db2's identity number and LASTCHANGED = CURRENT TIMESTAMP, the number read back with SET :H = IDENTITY_VAL_LOCAL() and LASTCHANGED with a SELECT, then the type's row (ENDOWMENT / HOUSE / MOTOR / COMMERCIAL), and LGAPVS01 (run in the same task) writes the VSAM copy. POLICY.LASTCHANGED and CA-LASTCHANGED (CA-REQUEST-SPECIFIC(31:26)) are clock fields, as is COMMERCIAL.REQUESTDATE (CURRENT TIMESTAMP too). A customer that does not exist is -530 ('70'), which LINKs LGSTSQ (oracle_assumptions.md X6): not here. The endowment path MOVEs CA-E-PADDING-DATA into WS-VARY-CHAR(1:EIBCALEN - the required length): with the 32500-byte COMMAREA a caller such as LGAPOL01 passes that runs far past WS-VARY-CHAR's 3900 bytes (a storage overlay no oracle here can judge, oracle_assumptions.md X8), so the endowment scenarios state the COMMAREA length (X23): exactly the required 152 bytes (the INSERT without PADDINGDATA) and 151 ('98'). Not here: the INSERT with PADDINGDATA (EIBCALEN above 152): the oracle MOVEs only the receiver's length, but the det port's COMMAREA guard refuses the whole 32348-byte CA-E-PADDING-DATA source as past EIBCALEN (X23, one side refused).

Reproduce, from a GitGalaxy checkout (Docker and a JDK 17 + Maven needed):

```
python tests/tools/mainframe_corpus.py fetch cics-genapp
python tests/tools/equivalence.py run genapp-lgapdb01                    # the port
python tests/tools/equivalence.py run genapp-lgapdb01 --generated-only   # the stub
```
