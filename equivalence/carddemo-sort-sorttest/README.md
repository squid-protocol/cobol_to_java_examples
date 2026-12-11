# DFSORTST: COBOL vs Java, record by record

`@case/DFSORTST.cbl` from [aws-mainframe-modernization-carddemo](https://github.com/aws-samples/aws-mainframe-modernization-carddemo), run as
job SORTTEST step STEP05R (`PARM='None'`), on the same inputs as COBOL under
GnuCOBOL and as the generated Java, every output record diffed field by field, decimals exact.

| Java side | records equal |
|---|---|
| as generated (the stub) | 0 / 0 |
| generated + the hand port in `port/` | **20 / 20** |

- `report_ported.md`, `report_generated.md`: the two runs, every differing field.
- `port/`: the ported service (it replaces the generated one); each block names the COBOL paragraph it ports.
- `case.json`: the program, its datasets (keys, copybooks), PARM and pinned clock. Job SORTTEST (samples/jcl/SORTTEST.jcl) step STEP05R, a DFSORT step, not a COBOL program: SORT FIELDS=(TRAN-CARD-NUM,A) with INCLUDE COND=(TRAN-PROC-DT,EQ,PARM-DATE) over its SYMNAMES (TRAN-CARD-NUM 263,16,ZD; TRAN-PROC-DT 305,10,CH; PARM-DATE C'2022-06-02'). DFSORTST.cbl is that step lowered by gitgalaxy/tools/cobol_to_java/det/dfsort.py (test_job_case_utilities_10497.py pins the file to that output); GnuCOBOL runs it (the oracle), the port is its det translation, and SORTOUT is compared record by record under CVTRA05Y. The lowering is the assumption (register F4): the step has no EQUALS, so sortin.txt holds one record per card. It is carddemo-sort-tranrept's sortin.txt (50 records, one per TRAN-CARD-NUM, unsorted) with only the TRAN-PROC-TS date changed, cycled over 2022-06-01, 2022-06-02, 2022-06-03, 2022-06-02 and 2021-06-02, so the INCLUDE keeps the day and drops the day before, the day after and the same day of another year. The key is a ZD field over digit data and the date compare is CH over digits and hyphens, where EBCDIC order and the oracle's byte order agree (#4035). Derived from CardDemo (Apache-2.0; Copyright Amazon.com, Inc. or its affiliates): LICENSE and NOTICE here are the source's own.

Reproduce, from a GitGalaxy checkout (Docker and a JDK 17 + Maven needed):

```
python tests/tools/mainframe_corpus.py fetch aws-mainframe-modernization-carddemo
python tests/tools/equivalence.py run carddemo-sort-sorttest                    # the port
python tests/tools/equivalence.py run carddemo-sort-sorttest --generated-only   # the stub
```
