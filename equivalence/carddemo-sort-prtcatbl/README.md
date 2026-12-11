# DFSORTST: COBOL vs Java, record by record

`@case/DFSORTST.cbl` from [aws-mainframe-modernization-carddemo](https://github.com/aws-samples/aws-mainframe-modernization-carddemo), run as
job PRTCATBL step STEP10R (`PARM='None'`), on the same inputs as COBOL under
GnuCOBOL and as the generated Java, every output record diffed field by field, decimals exact.

| Java side | records equal |
|---|---|
| as generated (the stub) | 0 / 0 |
| generated + the hand port in `port/` | **50 / 50** |

- `report_ported.md`, `report_generated.md`: the two runs, every differing field.
- `port/`: the ported service (it replaces the generated one); each block names the COBOL paragraph it ports.
- `case.json`: the program, its datasets (keys, copybooks), PARM and pinned clock. ASSUMED, never proven (#10497, owner 2026-12-09). Job PRTCATBL (app/jcl/PRTCATBL.jcl) step STEP10R, a DFSORT step: SORT FIELDS=(TRANCAT-ACCT-ID,A,TRANCAT-TYPE-CD,A,TRANCAT-CD,A) with OUTREC FIELDS=(TRANCAT-ACCT-ID,X,TRANCAT-TYPE-CD,X,TRANCAT-CD,X,TRAN-CAT-BAL,EDIT=(TTTTTTTTT.TT),9X) over its SYMNAMES. DFSORTST.cbl is that step lowered by gitgalaxy/tools/cobol_to_java/det/dfsort.py (test_job_case_utilities_10497.py pins the file to that output). The OUTREC builds 41 bytes (11+1+2+1+4+1+12+9) while the JCL's SORTOUT says LRECL=40. IBM's ICE043A reason 9 covers an OUTREC SHORTER than the LRECL (register F4); no IBM result is cited for a longer one. The assumption: the step runs and writes the OUTREC as built, 41 bytes, the last a space from the trailing 9X; SORTOUT is compared at 41 bytes. That is not IBM's statement of the outcome. sortin.txt is derived data: the shipped TCATBALF.PS records (every balance zero) in reverse order, so the sort has work to do, with other balances, signs overpunched positive. No other key repeats, so no EQUALS is needed. Derived from CardDemo (Apache-2.0; Copyright Amazon.com, Inc. or its affiliates): LICENSE and NOTICE here are the source's own.

Reproduce, from a GitGalaxy checkout (Docker and a JDK 17 + Maven needed):

```
python tests/tools/mainframe_corpus.py fetch aws-mainframe-modernization-carddemo
python tests/tools/equivalence.py run carddemo-sort-prtcatbl                    # the port
python tests/tools/equivalence.py run carddemo-sort-prtcatbl --generated-only   # the stub
```
