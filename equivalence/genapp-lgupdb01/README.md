# LGUPDB01: COBOL vs Java, record by record

`base/src/lgupdb01.cbl` from [cics-genapp](https://github.com/cicsdev/cics-genapp), run as
job None step None (`PARM='None'`), on the same inputs as COBOL under
GnuCOBOL and as the generated Java, every output record diffed field by field, decimals exact.

| Java side | records equal |
|---|---|
| as generated (the stub) | 0 / 89 |
| generated + the hand port in `port/` | **158 / 158** |

- `report_ported.md`, `report_generated.md`: the two runs, every differing field.
- `port/`: the ported service (it replaces the generated one); each block names the COBOL paragraph it ports.
- `case.json`: the program, its datasets (keys, copybooks), PARM and pinned clock. GenApp's update-policy service (LGUPDB01, LINKed with the LGCMAREA COMMAREA): a cursor FOR UPDATE reads the customer's policy; if its LASTCHANGED is the one the request carries (optimistic locking), the type's table (ENDOWMENT / HOUSE / MOTOR) is UPDATEd, then the POLICY row through the cursor (WHERE CURRENT OF, LASTCHANGED = CURRENT TIMESTAMP), its new LASTCHANGED is read back into the COMMAREA, and LGUPVS01 is LINKed to rewrite the VSAM copy of the policy. The case runs LGUPVS01 in the same task. Not here: the paths on which LGUPVS01 fails (no such policy, a customer that does not own it, an unknown request id) LINK LGSTSQ, whose WRITEQ LENGTH runs past its FROM area -- bytes from whatever storage follows, which GnuCOBOL lays out unlike IBM's compiler (oracle_assumptions.md X6). POLICY.LASTCHANGED and CA-LASTCHANGED (CA-REQUEST-SPECIFIC(31:26): the COMMAREA is compared through its REDEFINESd area) are clock fields: a value the run wrote is compared as a timestamp, not by its digits. The COMMAREA is described by its caller LGUPOL01's record (COPY LGCMAREA): LGUPDB01's own comes through EXEC SQL INCLUDE.

Reproduce, from a GitGalaxy checkout (Docker and a JDK 17 + Maven needed):

```
python tests/tools/mainframe_corpus.py fetch cics-genapp
python tests/tools/equivalence.py run genapp-lgupdb01                    # the port
python tests/tools/equivalence.py run genapp-lgupdb01 --generated-only   # the stub
```
