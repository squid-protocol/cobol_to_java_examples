# LGSTSQ: COBOL vs Java, record by record

`base/src/lgstsq.cbl` from [cics-genapp](https://github.com/cicsdev/cics-genapp), run as
job None step None (`PARM='None'`), on the same inputs as COBOL under
GnuCOBOL and as the generated Java, every output record diffed field by field, decimals exact.

| Java side | records equal |
|---|---|
| as generated (the stub) | 0 / 47 |
| generated + the hand port in `port/` | **47 / 47** |

- `report_ported.md`, `report_generated.md`: the two runs, every differing field.
- `port/`: the ported service (it replaces the generated one); each block names the COBOL paragraph it ports.
- `case.json`: the program, its datasets (keys, copybooks), PARM and pinned clock. GenApp's error logger (LGSTSQ), the program every GenApp program LINKs on a non-NORMAL RESP. LINKed with a COMMAREA (ASSIGN INVOKINGPROG is the caller's name, so the 'C' arm runs): COMMA-DATA (90 bytes) is the message, WRITEQ TD to CSMT and WRITEQ TS to GENAERRS (or GENA + the 4 bytes after a leading 'Q=') with LENGTH = EIBCALEN + 5 (- 7 for a 'Q=' prefix), the SYSID of the region in front. The case ships the LINKed arm only: the transaction arm (INVOKINGPROG blank: RECEIVE INTO, SEND TEXT) needs a started task, and a case is either LINKed or started. A COMMAREA longer than 90 bytes (the callers' 99-byte CA-ERROR-MSG, 101-byte ERROR-MSG) gives LENGTH > FROM on the WRITEQ TD, which the oracle refuses by name (oracle_assumptions.md X6): not here. The region ASSIGN SYSID is a deployment fact the corpus does not name. Derived from the CICS General Insurance Application (GenApp, github.com/cicsdev/cics-genapp; (C) Copyright IBM Corp. 2011, 2020), licensed under the Eclipse Public License 2.0: LICENSE here is the corpus's own, NOTICE names the source and what was derived.

Reproduce, from a GitGalaxy checkout (Docker and a JDK 17 + Maven needed):

```
python tests/tools/mainframe_corpus.py fetch cics-genapp
python tests/tools/equivalence.py run genapp-lgstsq                    # the port
python tests/tools/equivalence.py run genapp-lgstsq --generated-only   # the stub
```
