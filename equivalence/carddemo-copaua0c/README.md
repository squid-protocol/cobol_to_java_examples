# COPAUA0C: COBOL vs Java, record by record

`app/app-authorization-ims-db2-mq/cbl/COPAUA0C.cbl` from [aws-mainframe-modernization-carddemo](https://github.com/aws-samples/aws-mainframe-modernization-carddemo), run as
job None step None (`PARM='None'`), on the same inputs as COBOL under
GnuCOBOL and as the generated Java, every output record diffed field by field, decimals exact.

| Java side | records equal |
|---|---|
| as generated (the stub) | 0 / 0 |
| generated + the hand port in `port/` | **2246 / 2246** |

- `report_ported.md`, `report_generated.md`: the two runs, every differing field.
- `port/`: the ported service (it replaces the generated one); each block names the COBOL paragraph it ports.
- `case.json`: the program, its datasets (keys, copybooks), PARM and pinned clock. CardDemo's pending-authorization task (transaction CP00, program COPAUA0C, app-authorization-ims-db2-mq): the CKTI trigger monitor starts it with an MQTM naming the request queue; each comma-delimited request is decided against the account's summary segment (IMS DBPAUTP0, PSB PSBPAUTB) or, with none, ACCTDAT's limits, answered on the request's reply queue and recorded in IMS (the summary REPLaced, or INITIALIZEd REPLACING NUMERIC and ISRTed: register C17, then a PAUTDTL1 detail). The database is the corpus's own HD unload (22 roots, the last with a blank key left out: 21 seeded); the VSAM files are CardDemo's data plus two extra xref records. Both sides get the same queue manager, trigger data (register W3, W8) and database; every MQI call, EXEC DLI call and CICS command is an event compared with its completion codes, and the queues and final database bytes are compared. Derived from CardDemo (Apache-2.0; Copyright Amazon.com, Inc. or its affiliates): LICENSE and NOTICE here are the source's own. The request-limit exit (line 339, WS-MSG-PROCESSED > WS-REQSTS-PROCESS-LIMIT of 500, true outcome) is taken by five-hundred-one-requests. WS-RESP-LENGTH (line 46, VALUE 1) is the STRING POINTER of every reply (line 730) and is never reset, so one task's replies accumulate in the 200-byte W02-PUT-BUFFER and the MQPUT1 length (line 756) is that pointer: three replies of 62 bytes fit, the fourth leaves the pointer at 201 and every later STRING overflows without moving it, so each later MQPUT1 passes BufferLength 201 over a 200-byte field, one byte past it (IBM leaves that byte undefined). The det runtime reads that byte as zero (the MQPUT overlong-buffer fix, #6789) and the COBOL side reads a zero too, so the 501 requests prove equal event for event (2010 events, measured #6072); that the adjacent byte is zero on GnuCOBOL's layout is an assumption of this case, not an IBM fact.

Reproduce, from a GitGalaxy checkout (Docker and a JDK 17 + Maven needed):

```
python tests/tools/mainframe_corpus.py fetch aws-mainframe-modernization-carddemo
python tests/tools/equivalence.py run carddemo-copaua0c                    # the port
python tests/tools/equivalence.py run carddemo-copaua0c --generated-only   # the stub
```
