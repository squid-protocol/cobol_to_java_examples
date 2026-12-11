# DFSORTST: COBOL vs Java, record by record

`@case/DFSORTST.cbl` from [aws-mainframe-modernization-carddemo](https://github.com/aws-samples/aws-mainframe-modernization-carddemo), run as
job COMBTRAN step STEP05R (`PARM='None'`), on the same inputs as COBOL under
GnuCOBOL and as the generated Java, every output record diffed field by field, decimals exact.

| Java side | records equal |
|---|---|
| as generated (the stub) | 0 / 0 |
| generated + the hand port in `port/` | **50 / 50** |

- `report_ported.md`, `report_generated.md`: the two runs, every differing field.
- `port/`: the ported service (it replaces the generated one); each block names the COBOL paragraph it ports.
- `case.json`: the program, its datasets (keys, copybooks), PARM and pinned clock. Job COMBTRAN (app/jcl/COMBTRAN.jcl) step STEP05R, a DFSORT step, not a COBOL program: SORT FIELDS=(TRAN-ID,A) over SYMNAMES TRAN-ID,1,16,CH, with SORTIN two datasets concatenated (TRANSACT.BKUP(0) then SYSTRAN(0)). DFSORTST.cbl is that step lowered by gitgalaxy/tools/cobol_to_java/det/dfsort.py (cobol_program(parse(SYSIN, SYMNAMES), 350, ['SORTIN1', 'SORTIN2']); test_sort_case_4268.py pins the file to that output): the concatenation is the two inputs read in order into the SORT, GnuCOBOL runs it (the oracle), the port is its det translation, and SORTOUT is compared record by record under CVTRA05Y. The lowering is the assumption (register F4, IBM z/OS DFSORT Application Programming Guide SC23-6878): the step has no EQUALS, so equal keys come out in an order DFSORT does not promise and the port stops by name on two equal keys of differing records; the 50 records (the distinct TRAN-CARD-NUM records of carddemo-sort-tranrept's sortin.txt, shuffled with seed 4268) therefore have 50 distinct TRAN-IDs, split 28 and 22 between the two files, each unsorted and interleaved with the other so the output is not the concatenation. The key is CH over letters (A-F) and digits: IBM compares CH by EBCDIC bytes (a letter before a digit), the oracle's byte order puts a digit first, so the lowered step's EBCDIC collating sequence decides the output order (collation, #4035); the letters are a synthetic input (CardDemo's TRAN-IDs are digits), kept to characters where the two EBCDIC tables agree. Derived from CardDemo (Apache-2.0; Copyright Amazon.com, Inc. or its affiliates): LICENSE and NOTICE here are the source's own.

Reproduce, from a GitGalaxy checkout (Docker and a JDK 17 + Maven needed):

```
python tests/tools/mainframe_corpus.py fetch aws-mainframe-modernization-carddemo
python tests/tools/equivalence.py run carddemo-sort-combtran                    # the port
python tests/tools/equivalence.py run carddemo-sort-combtran --generated-only   # the stub
```
