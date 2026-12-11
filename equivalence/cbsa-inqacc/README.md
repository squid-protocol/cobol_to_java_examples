# INQACC: COBOL vs Java, record by record

`src/base/cobol_src/INQACC.cbl` from [cics-banking-sample-application-cbsa](https://github.com/cicsdev/cics-banking-sample-application-cbsa), run as
job None step None (`PARM='None'`), on the same inputs as COBOL under
GnuCOBOL and as the generated Java, every output record diffed field by field, decimals exact.

| Java side | records equal |
|---|---|
| as generated (the stub) | 0 / 64 |
| generated + the hand port in `port/` | **73 / 73** |

- `report_ported.md`, `report_generated.md`: the two runs, every differing field.
- `port/`: the ported service (it replaces the generated one); each block names the COBOL paragraph it ports.
- `case.json`: the program, its datasets (keys, copybooks), PARM and pinned clock. CBSA's inquire-account service (INQACC, LINKed by BNK1DAC / BNK1UAC with the INQACC copybook's COMMAREA). INQACC-ACCNO 99999999 reads the highest account of the program's own sort code (987654) with SELECT ... ORDER BY ACCOUNT_NUMBER DESC FETCH FIRST 1 ROW; any other number OPENs cursor ACC-CURSOR on the program's SORTCODE (not INQACC-SCODE) and INQACC-ACCNO, FETCHes once and CLOSEs. FETCH +100 initializes the output; any other non-zero SQLCODE (e.g. -305, a NULL date with no indicator) fills ABNDINFO from the clock and EIB, LINKs ABNDPROC (run in the same task: an ABNDFILE record) and ABENDs HRAC CANCEL. An ACCOUNT-TYPE of spaces or low-values gives INQACC-SUCCESS 'N', else the COMMAREA is filled (dates reformatted from Db2's ISO text to DDMMYYYY) and 'Y'. ACCOUNT has a unique index on (sort code, number), so the cursor never has more than one row. Both ACCOUNT and ABNDFILE are compared after every scenario. abndfile.bin is empty (the file starts with no records).

Reproduce, from a GitGalaxy checkout (Docker and a JDK 17 + Maven needed):

```
python tests/tools/mainframe_corpus.py fetch cics-banking-sample-application-cbsa
python tests/tools/equivalence.py run cbsa-inqacc                    # the port
python tests/tools/equivalence.py run cbsa-inqacc --generated-only   # the stub
```
