# Migration worklist

Every TODO the generators left in this project: where a fact was missing or two facts disagreed, the Java says so instead of guessing. Each item names the fact it rests on (from `traceability.json`) and a suggested resolution.

**176 items** across 33 program sources (COBOL, PL/I).

| nature | items | what it takes |
|---|---:|---|
| conflict | 36 | two facts disagree: a person decides which one the Java follows |
| fact-gap | 7 | a fact is missing: supply it and re-run |
| review | 51 | the Java runs as generated: check it on the target |
| port | 82 | business logic to write |

## By category

| category | nature | items | suggested resolution |
|---|---|---:|---|
| [COMMAREA layout mismatches](#commarea-mismatch) | conflict | 35 | For each caller, confirm which layout the callee reads (the COBOL MOVEs into DFHCOMMAREA say); map that caller's record onto the DTO, or give the callee one DTO per entry. |
| [Programs reading another record layout](#record-variant) | conflict | 1 | Map the program's record onto the entity's fields (or split the entity); the two layouts' sizes are in the TODO. |
| [Unresolved layouts](#missing-layout) | fact-gap | 6 | Add the missing copybook / %INCLUDE member or record to the repository and re-run; the DTO then gets its real fields. |
| [Keys that are not one field](#vsam-key) | fact-gap | 1 | Name the key: split the record so the key is one field, or keep the String vsamKey in step with the record; for a browse, add a range query over the key. |
| [Utility job steps to port](#batch-utility) | port | 1 | Replace the utility with its Spring Batch equivalent (SORT -> a sorting step, IDCAMS REPRO -> a copy, a TSO / IMS runner -> the program's runBatch), reading its control statements in SYSIN. |
| [CICS responses the COBOL never tests](#unchecked-resp) | review | 14 | Decide what a failed call does: the COBOL ignores it, so the Java throws; catch it where the old behaviour (carry on) is really wanted. |
| [DB2 SQL on another database](#db2-dialect) | review | 31 | Run each statement on the target database; DB2-only syntax (FETCH FIRST, WITH UR, special registers) needs its equivalent. |
| [Unit-of-work boundaries to split](#transaction-split) | port | 3 | End the transaction at the SYNCPOINT the comment cites: a nested REQUIRES_NEW call, or two service methods. |
| [Business logic to port](#business-logic) | port | 78 | Port the cited paragraphs; the skeleton names the COBOL lines and the facts they touch. |
| [Target configuration](#configuration) | review | 1 | Point the datasource at the target database; the password comes from SPRING_DATASOURCE_PASSWORD at run time, never from a file. |
| [Other TODOs](#uncategorised) | review | 5 | Read the TODO; it has no category yet. |

## By program source

Listed in port order: the programs the most other code depends on first ([ai_agent_jobs/port_order.md](ai_agent_jobs/port_order.md)).

| source | conflict | fact-gap | review | port | total |
|---|---:|---:|---:|---:|---:|
| 1. `src/base/cobol_src/ABNDPROC.cbl` | 22 |  |  | 2 | 24 |
| 2. `src/base/cobol_src/INQCUST.cbl` | 3 |  |  | 3 | 6 |
| 3. `src/base/cobol_src/INQACCCU.cbl` | 2 |  | 1 | 3 | 6 |
| 4. `src/base/cobol_src/INQACC.cbl` | 1 |  | 2 | 3 | 6 |
| 5. `src/base/cobol_src/DELACC.cbl` | 1 |  | 3 | 2 | 6 |
| 6. `src/base/cobol_src/GETSCODE.cbl` |  |  |  | 2 | 2 |
| 7. `src/base/cobol_src/BANKDATA.cbl` |  |  | 6 | 4 | 10 |
| 8. `src/base/cobol_src/GETCOMPY.cbl` |  |  |  | 2 | 2 |
| 9. `src/base/cobol_src/CREACC.cbl` |  |  | 7 | 2 | 9 |
| 10. `src/base/cobol_src/CRECUST.cbl` |  |  | 1 | 2 | 3 |
| 11. `src/base/cobol_src/DBCRFUN.cbl` |  |  | 3 | 3 | 6 |
| 12. `src/base/cobol_src/XFRFUN.cbl` |  |  | 5 | 3 | 8 |
| 13. `src/base/cobol_src/UPDACC.cbl` | 1 |  | 2 | 2 | 5 |
| 14. `src/base/cobol_src/DELCUS.cbl` | 1 |  | 1 | 2 | 4 |
| 15. `src/base/cobol_src/UPDCUST.cbl` |  |  |  | 2 | 2 |
| 16. `src/base/cobol_src/ACCTCTRL.cbl` |  |  | 1 | 2 | 3 |
| 17. `src/base/cobol_src/BNK1CAC.cbl` |  |  | 1 | 2 | 3 |
| 18. `src/base/cobol_src/BNK1CCA.cbl` |  |  | 1 | 2 | 3 |
| 19. `src/base/cobol_src/BNK1CCS.cbl` | 1 | 1 | 4 | 3 | 9 |
| 20. `src/base/cobol_src/BNK1CRA.cbl` |  |  | 1 | 2 | 3 |
| 21. `src/base/cobol_src/BNK1DAC.cbl` |  |  | 1 | 2 | 3 |
| 22. `src/base/cobol_src/BNK1DCS.cbl` |  |  | 3 | 3 | 6 |
| 23. `src/base/cobol_src/BNK1TFN.cbl` |  |  | 1 | 2 | 3 |
| 24. `src/base/cobol_src/BNK1UAC.cbl` | 3 |  | 1 | 2 | 6 |
| 25. `src/base/cobol_src/BNKMENU.cbl` |  |  |  | 2 | 2 |
| 26. `src/base/cobol_src/CRDTAGY1.cbl` |  | 1 |  | 4 | 5 |
| 27. `src/base/cobol_src/CRDTAGY2.cbl` |  | 1 |  | 4 | 5 |
| 28. `src/base/cobol_src/CRDTAGY3.cbl` |  | 1 |  | 4 | 5 |
| 29. `src/base/cobol_src/CRDTAGY4.cbl` |  | 1 |  | 4 | 5 |
| 30. `src/base/cobol_src/CRDTAGY5.cbl` |  | 1 |  | 4 | 5 |
| 31. `src/base/cobol_src/CUSTCTRL.cbl` | 1 |  |  | 2 | 3 |
| `etc/install/base/installjcl/CRELIBS.jcl` |  |  | 5 |  | 5 |
| `etc/install/base/installjcl/BANKDATA.jcl` |  | 1 |  | 1 | 2 |
| `(project configuration)` |  |  | 1 |  | 1 |

<a id="commarea-mismatch"></a>
## COMMAREA layout mismatches (conflict)

_Resolution:_ For each caller, confirm which layout the callee reads (the COBOL MOVEs into DFHCOMMAREA say); map that caller's record onto the DTO, or give the callee one DTO per entry.

**`src/base/cobol_src/ABNDPROC.cbl`** -- porting ticket [`ai_agent_jobs/ABNDPROC_port_ticket.md`](ai_agent_jobs/ABNDPROC_port_ticket.md)

- [ ] **WL-0001** `src/main/java/com/gitgalaxy/modernized/controller/AbndprocController.java:20` (`AbndprocController#link`): callers also pass ABNDINFO-REC (src/base/cobol_src/XFRFUN.cbl, 681 bytes) at src/base/cobol_src/XFRFUN.cbl:364, src/base/cobol_src/XFRFUN.cbl:463, src/base/cobol_src/XFRFUN.cbl:573, src/base/cobol_src/XFRFUN.cbl:664, src/base/cobol_src/XFRFUN.cbl:737, src/base/cobol_src/XFRFUN.cbl:813, src/base/cobol_src/XFRFUN.cbl:881, src/base/cobol_src/XFRFUN.cbl:1165, src/base/cobol_src/XFRFUN.cbl:1262, src/base/cobol_src/XFRFUN.cbl:1341, src/base/cobol_src/XFRFUN.cbl:1459, src/base/cobol_src/XFRFUN.cbl:1541, src/base/cobol_src/XFRFUN.cbl:1701, src/base/cobol_src/XFRFUN.cbl:1873
  - fact: `src/base/cobol_src/BNK1CAC.cbl:309`, CICS resources (open (8 public / 0 private estates))
  - fact: `src/base/cobol_src/BNK1CAC.cbl:416`, CICS resources (open (8 public / 0 private estates))
  - fact: `src/base/cobol_src/BNK1CAC.cbl:834`, CICS resources (open (8 public / 0 private estates))
- [ ] **WL-0002** `src/main/java/com/gitgalaxy/modernized/controller/AbndprocController.java:21` (`AbndprocController#link`): callers also pass ABNDINFO-REC (src/base/cobol_src/BNK1DCS.cbl, 681 bytes) at src/base/cobol_src/BNK1DCS.cbl:381, src/base/cobol_src/BNK1DCS.cbl:579, src/base/cobol_src/BNK1DCS.cbl:654, src/base/cobol_src/BNK1DCS.cbl:888, src/base/cobol_src/BNK1DCS.cbl:1024, src/base/cobol_src/BNK1DCS.cbl:1210, src/base/cobol_src/BNK1DCS.cbl:1466, src/base/cobol_src/BNK1DCS.cbl:1543, src/base/cobol_src/BNK1DCS.cbl:1621, src/base/cobol_src/BNK1DCS.cbl:1723, src/base/cobol_src/BNK1DCS.cbl:1807, src/base/cobol_src/BNK1DCS.cbl:1888
  - fact: `src/base/cobol_src/BNK1CAC.cbl:309`, CICS resources (open (8 public / 0 private estates))
  - fact: `src/base/cobol_src/BNK1CAC.cbl:416`, CICS resources (open (8 public / 0 private estates))
  - fact: `src/base/cobol_src/BNK1CAC.cbl:834`, CICS resources (open (8 public / 0 private estates))
- [ ] **WL-0003** `src/main/java/com/gitgalaxy/modernized/controller/AbndprocController.java:22` (`AbndprocController#link`): callers also pass ABNDINFO-REC (src/base/cobol_src/BNK1CCS.cbl, 681 bytes) at src/base/cobol_src/BNK1CCS.cbl:331, src/base/cobol_src/BNK1CCS.cbl:462, src/base/cobol_src/BNK1CCS.cbl:557, src/base/cobol_src/BNK1CCS.cbl:1031, src/base/cobol_src/BNK1CCS.cbl:1181, src/base/cobol_src/BNK1CCS.cbl:1264, src/base/cobol_src/BNK1CCS.cbl:1342, src/base/cobol_src/BNK1CCS.cbl:1420, src/base/cobol_src/BNK1CCS.cbl:1498, src/base/cobol_src/BNK1CCS.cbl:1578
  - fact: `src/base/cobol_src/BNK1CAC.cbl:309`, CICS resources (open (8 public / 0 private estates))
  - fact: `src/base/cobol_src/BNK1CAC.cbl:416`, CICS resources (open (8 public / 0 private estates))
  - fact: `src/base/cobol_src/BNK1CAC.cbl:834`, CICS resources (open (8 public / 0 private estates))
- [ ] **WL-0004** `src/main/java/com/gitgalaxy/modernized/controller/AbndprocController.java:23` (`AbndprocController#link`): callers also pass ABNDINFO-REC (src/base/cobol_src/BNK1UAC.cbl, 681 bytes) at src/base/cobol_src/BNK1UAC.cbl:350, src/base/cobol_src/BNK1UAC.cbl:474, src/base/cobol_src/BNK1UAC.cbl:822, src/base/cobol_src/BNK1UAC.cbl:1009, src/base/cobol_src/BNK1UAC.cbl:1130, src/base/cobol_src/BNK1UAC.cbl:1206, src/base/cobol_src/BNK1UAC.cbl:1282, src/base/cobol_src/BNK1UAC.cbl:1361
  - fact: `src/base/cobol_src/BNK1CAC.cbl:309`, CICS resources (open (8 public / 0 private estates))
  - fact: `src/base/cobol_src/BNK1CAC.cbl:416`, CICS resources (open (8 public / 0 private estates))
  - fact: `src/base/cobol_src/BNK1CAC.cbl:834`, CICS resources (open (8 public / 0 private estates))
- [ ] **WL-0005** `src/main/java/com/gitgalaxy/modernized/controller/AbndprocController.java:24` (`AbndprocController#link`): callers also pass ABNDINFO-REC (src/base/cobol_src/BNK1CAC.cbl, 681 bytes) at src/base/cobol_src/BNK1CAC.cbl:309, src/base/cobol_src/BNK1CAC.cbl:416, src/base/cobol_src/BNK1CAC.cbl:834, src/base/cobol_src/BNK1CAC.cbl:1026, src/base/cobol_src/BNK1CAC.cbl:1102, src/base/cobol_src/BNK1CAC.cbl:1179, src/base/cobol_src/BNK1CAC.cbl:1257
  - fact: `src/base/cobol_src/BNK1CAC.cbl:309`, CICS resources (open (8 public / 0 private estates))
  - fact: `src/base/cobol_src/BNK1CAC.cbl:416`, CICS resources (open (8 public / 0 private estates))
  - fact: `src/base/cobol_src/BNK1CAC.cbl:834`, CICS resources (open (8 public / 0 private estates))
- [ ] **WL-0006** `src/main/java/com/gitgalaxy/modernized/controller/AbndprocController.java:25` (`AbndprocController#link`): callers also pass ABNDINFO-REC (src/base/cobol_src/BNK1CCA.cbl, 681 bytes) at src/base/cobol_src/BNK1CCA.cbl:280, src/base/cobol_src/BNK1CCA.cbl:389, src/base/cobol_src/BNK1CCA.cbl:490, src/base/cobol_src/BNK1CCA.cbl:677, src/base/cobol_src/BNK1CCA.cbl:752, src/base/cobol_src/BNK1CCA.cbl:830, src/base/cobol_src/BNK1CCA.cbl:909
  - fact: `src/base/cobol_src/BNK1CAC.cbl:309`, CICS resources (open (8 public / 0 private estates))
  - fact: `src/base/cobol_src/BNK1CAC.cbl:416`, CICS resources (open (8 public / 0 private estates))
  - fact: `src/base/cobol_src/BNK1CAC.cbl:834`, CICS resources (open (8 public / 0 private estates))
- [ ] **WL-0007** `src/main/java/com/gitgalaxy/modernized/controller/AbndprocController.java:26` (`AbndprocController#link`): callers also pass ABNDINFO-REC (src/base/cobol_src/BNK1CRA.cbl, 681 bytes) at src/base/cobol_src/BNK1CRA.cbl:318, src/base/cobol_src/BNK1CRA.cbl:425, src/base/cobol_src/BNK1CRA.cbl:566, src/base/cobol_src/BNK1CRA.cbl:704, src/base/cobol_src/BNK1CRA.cbl:778, src/base/cobol_src/BNK1CRA.cbl:853, src/base/cobol_src/BNK1CRA.cbl:931
  - fact: `src/base/cobol_src/BNK1CAC.cbl:309`, CICS resources (open (8 public / 0 private estates))
  - fact: `src/base/cobol_src/BNK1CAC.cbl:416`, CICS resources (open (8 public / 0 private estates))
  - fact: `src/base/cobol_src/BNK1CAC.cbl:834`, CICS resources (open (8 public / 0 private estates))
- [ ] **WL-0008** `src/main/java/com/gitgalaxy/modernized/controller/AbndprocController.java:27` (`AbndprocController#link`): callers also pass ABNDINFO-REC (src/base/cobol_src/BNK1DAC.cbl, 681 bytes) at src/base/cobol_src/BNK1DAC.cbl:350, src/base/cobol_src/BNK1DAC.cbl:481, src/base/cobol_src/BNK1DAC.cbl:608, src/base/cobol_src/BNK1DAC.cbl:882, src/base/cobol_src/BNK1DAC.cbl:961, src/base/cobol_src/BNK1DAC.cbl:1036, src/base/cobol_src/BNK1DAC.cbl:1115
  - fact: `src/base/cobol_src/BNK1CAC.cbl:309`, CICS resources (open (8 public / 0 private estates))
  - fact: `src/base/cobol_src/BNK1CAC.cbl:416`, CICS resources (open (8 public / 0 private estates))
  - fact: `src/base/cobol_src/BNK1CAC.cbl:834`, CICS resources (open (8 public / 0 private estates))
- [ ] **WL-0009** `src/main/java/com/gitgalaxy/modernized/controller/AbndprocController.java:28` (`AbndprocController#link`): callers also pass ABNDINFO-REC (src/base/cobol_src/BNK1TFN.cbl, 681 bytes) at src/base/cobol_src/BNK1TFN.cbl:302, src/base/cobol_src/BNK1TFN.cbl:411, src/base/cobol_src/BNK1TFN.cbl:551, src/base/cobol_src/BNK1TFN.cbl:727, src/base/cobol_src/BNK1TFN.cbl:801, src/base/cobol_src/BNK1TFN.cbl:876, src/base/cobol_src/BNK1TFN.cbl:954
  - fact: `src/base/cobol_src/BNK1CAC.cbl:309`, CICS resources (open (8 public / 0 private estates))
  - fact: `src/base/cobol_src/BNK1CAC.cbl:416`, CICS resources (open (8 public / 0 private estates))
  - fact: `src/base/cobol_src/BNK1CAC.cbl:834`, CICS resources (open (8 public / 0 private estates))
- [ ] **WL-0010** `src/main/java/com/gitgalaxy/modernized/controller/AbndprocController.java:29` (`AbndprocController#link`): callers also pass ABNDINFO-REC (src/base/cobol_src/INQACC.cbl, 681 bytes) at src/base/cobol_src/INQACC.cbl:321, src/base/cobol_src/INQACC.cbl:401, src/base/cobol_src/INQACC.cbl:516, src/base/cobol_src/INQACC.cbl:738, src/base/cobol_src/INQACC.cbl:810, src/base/cobol_src/INQACC.cbl:924
  - fact: `src/base/cobol_src/BNK1CAC.cbl:309`, CICS resources (open (8 public / 0 private estates))
  - fact: `src/base/cobol_src/BNK1CAC.cbl:416`, CICS resources (open (8 public / 0 private estates))
  - fact: `src/base/cobol_src/BNK1CAC.cbl:834`, CICS resources (open (8 public / 0 private estates))
- [ ] **WL-0011** `src/main/java/com/gitgalaxy/modernized/controller/AbndprocController.java:30` (`AbndprocController#link`): callers also pass ABNDINFO-REC (src/base/cobol_src/CREACC.cbl, 681 bytes) at src/base/cobol_src/CREACC.cbl:508, src/base/cobol_src/CREACC.cbl:586, src/base/cobol_src/CREACC.cbl:674, src/base/cobol_src/CREACC.cbl:751, src/base/cobol_src/CREACC.cbl:1055
  - fact: `src/base/cobol_src/BNK1CAC.cbl:309`, CICS resources (open (8 public / 0 private estates))
  - fact: `src/base/cobol_src/BNK1CAC.cbl:416`, CICS resources (open (8 public / 0 private estates))
  - fact: `src/base/cobol_src/BNK1CAC.cbl:834`, CICS resources (open (8 public / 0 private estates))
- [ ] **WL-0012** `src/main/java/com/gitgalaxy/modernized/controller/AbndprocController.java:31` (`AbndprocController#link`): callers also pass ABNDINFO-REC (src/base/cobol_src/INQACCCU.cbl, 681 bytes) at src/base/cobol_src/INQACCCU.cbl:321, src/base/cobol_src/INQACCCU.cbl:424, src/base/cobol_src/INQACCCU.cbl:563, src/base/cobol_src/INQACCCU.cbl:794
  - fact: `src/base/cobol_src/BNK1CAC.cbl:309`, CICS resources (open (8 public / 0 private estates))
  - fact: `src/base/cobol_src/BNK1CAC.cbl:416`, CICS resources (open (8 public / 0 private estates))
  - fact: `src/base/cobol_src/BNK1CAC.cbl:834`, CICS resources (open (8 public / 0 private estates))
- [ ] **WL-0013** `src/main/java/com/gitgalaxy/modernized/controller/AbndprocController.java:32` (`AbndprocController#link`): callers also pass ABNDINFO-REC (src/base/cobol_src/DELCUS.cbl, 681 bytes) at src/base/cobol_src/DELCUS.cbl:439, src/base/cobol_src/DELCUS.cbl:565, src/base/cobol_src/DELCUS.cbl:717
  - fact: `src/base/cobol_src/BNK1CAC.cbl:309`, CICS resources (open (8 public / 0 private estates))
  - fact: `src/base/cobol_src/BNK1CAC.cbl:416`, CICS resources (open (8 public / 0 private estates))
  - fact: `src/base/cobol_src/BNK1CAC.cbl:834`, CICS resources (open (8 public / 0 private estates))
- [ ] **WL-0014** `src/main/java/com/gitgalaxy/modernized/controller/AbndprocController.java:33` (`AbndprocController#link`): callers also pass ABNDINFO-REC (src/base/cobol_src/DBCRFUN.cbl, 681 bytes) at src/base/cobol_src/DBCRFUN.cbl:620, src/base/cobol_src/DBCRFUN.cbl:807
  - fact: `src/base/cobol_src/BNK1CAC.cbl:309`, CICS resources (open (8 public / 0 private estates))
  - fact: `src/base/cobol_src/BNK1CAC.cbl:416`, CICS resources (open (8 public / 0 private estates))
  - fact: `src/base/cobol_src/BNK1CAC.cbl:834`, CICS resources (open (8 public / 0 private estates))
- [ ] **WL-0015** `src/main/java/com/gitgalaxy/modernized/controller/AbndprocController.java:34` (`AbndprocController#link`): callers also pass ABNDINFO-REC (src/base/cobol_src/INQCUST.cbl, 681 bytes) at src/base/cobol_src/INQCUST.cbl:406, src/base/cobol_src/INQCUST.cbl:528
  - fact: `src/base/cobol_src/BNK1CAC.cbl:309`, CICS resources (open (8 public / 0 private estates))
  - fact: `src/base/cobol_src/BNK1CAC.cbl:416`, CICS resources (open (8 public / 0 private estates))
  - fact: `src/base/cobol_src/BNK1CAC.cbl:834`, CICS resources (open (8 public / 0 private estates))
- [ ] **WL-0016** `src/main/java/com/gitgalaxy/modernized/controller/AbndprocController.java:35` (`AbndprocController#link`): callers also pass ABNDINFO-REC (src/base/cobol_src/CRDTAGY1.cbl, 681 bytes) at src/base/cobol_src/CRDTAGY1.cbl:180
  - fact: `src/base/cobol_src/BNK1CAC.cbl:309`, CICS resources (open (8 public / 0 private estates))
  - fact: `src/base/cobol_src/BNK1CAC.cbl:416`, CICS resources (open (8 public / 0 private estates))
  - fact: `src/base/cobol_src/BNK1CAC.cbl:834`, CICS resources (open (8 public / 0 private estates))
- [ ] **WL-0017** `src/main/java/com/gitgalaxy/modernized/controller/AbndprocController.java:36` (`AbndprocController#link`): callers also pass ABNDINFO-REC (src/base/cobol_src/CRDTAGY2.cbl, 681 bytes) at src/base/cobol_src/CRDTAGY2.cbl:179
  - fact: `src/base/cobol_src/BNK1CAC.cbl:309`, CICS resources (open (8 public / 0 private estates))
  - fact: `src/base/cobol_src/BNK1CAC.cbl:416`, CICS resources (open (8 public / 0 private estates))
  - fact: `src/base/cobol_src/BNK1CAC.cbl:834`, CICS resources (open (8 public / 0 private estates))
- [ ] **WL-0018** `src/main/java/com/gitgalaxy/modernized/controller/AbndprocController.java:37` (`AbndprocController#link`): callers also pass ABNDINFO-REC (src/base/cobol_src/CRDTAGY3.cbl, 681 bytes) at src/base/cobol_src/CRDTAGY3.cbl:179
  - fact: `src/base/cobol_src/BNK1CAC.cbl:309`, CICS resources (open (8 public / 0 private estates))
  - fact: `src/base/cobol_src/BNK1CAC.cbl:416`, CICS resources (open (8 public / 0 private estates))
  - fact: `src/base/cobol_src/BNK1CAC.cbl:834`, CICS resources (open (8 public / 0 private estates))
- [ ] **WL-0019** `src/main/java/com/gitgalaxy/modernized/controller/AbndprocController.java:38` (`AbndprocController#link`): callers also pass ABNDINFO-REC (src/base/cobol_src/CRDTAGY4.cbl, 681 bytes) at src/base/cobol_src/CRDTAGY4.cbl:180
  - fact: `src/base/cobol_src/BNK1CAC.cbl:309`, CICS resources (open (8 public / 0 private estates))
  - fact: `src/base/cobol_src/BNK1CAC.cbl:416`, CICS resources (open (8 public / 0 private estates))
  - fact: `src/base/cobol_src/BNK1CAC.cbl:834`, CICS resources (open (8 public / 0 private estates))
- [ ] **WL-0020** `src/main/java/com/gitgalaxy/modernized/controller/AbndprocController.java:39` (`AbndprocController#link`): callers also pass ABNDINFO-REC (src/base/cobol_src/CRDTAGY5.cbl, 681 bytes) at src/base/cobol_src/CRDTAGY5.cbl:179
  - fact: `src/base/cobol_src/BNK1CAC.cbl:309`, CICS resources (open (8 public / 0 private estates))
  - fact: `src/base/cobol_src/BNK1CAC.cbl:416`, CICS resources (open (8 public / 0 private estates))
  - fact: `src/base/cobol_src/BNK1CAC.cbl:834`, CICS resources (open (8 public / 0 private estates))
- [ ] **WL-0021** `src/main/java/com/gitgalaxy/modernized/controller/AbndprocController.java:40` (`AbndprocController#link`): callers also pass ABNDINFO-REC (src/base/cobol_src/CRECUST.cbl, 681 bytes) at src/base/cobol_src/CRECUST.cbl:1250
  - fact: `src/base/cobol_src/BNK1CAC.cbl:309`, CICS resources (open (8 public / 0 private estates))
  - fact: `src/base/cobol_src/BNK1CAC.cbl:416`, CICS resources (open (8 public / 0 private estates))
  - fact: `src/base/cobol_src/BNK1CAC.cbl:834`, CICS resources (open (8 public / 0 private estates))
- [ ] **WL-0022** `src/main/java/com/gitgalaxy/modernized/controller/AbndprocController.java:41` (`AbndprocController#link`): callers also pass ABNDINFO-REC (src/base/cobol_src/DELACC.cbl, 681 bytes) at src/base/cobol_src/DELACC.cbl:603
  - fact: `src/base/cobol_src/BNK1CAC.cbl:309`, CICS resources (open (8 public / 0 private estates))
  - fact: `src/base/cobol_src/BNK1CAC.cbl:416`, CICS resources (open (8 public / 0 private estates))
  - fact: `src/base/cobol_src/BNK1CAC.cbl:834`, CICS resources (open (8 public / 0 private estates))

**`src/base/cobol_src/BNK1CCS.cbl`** -- porting ticket [`ai_agent_jobs/BNK1CCS_port_ticket.md`](ai_agent_jobs/BNK1CCS_port_ticket.md)

- [ ] **WL-0023** `src/main/java/com/gitgalaxy/modernized/controller/Bnk1ccsController.java:20` (`Bnk1ccsController#transactionOCCS`): callers also pass WS-COMM-AREA (src/base/cobol_src/BNK1CCS.cbl, 5 bytes) at src/base/cobol_src/BNK1CCS.cbl:249, src/base/cobol_src/BNK1CCS.cbl:276
  - fact: `etc/install/base/installjcl/BANK.csd:435`, entry transactions (open (5 public / 0 private estates))

**`src/base/cobol_src/BNK1UAC.cbl`** -- porting ticket [`ai_agent_jobs/BNK1UAC_port_ticket.md`](ai_agent_jobs/BNK1UAC_port_ticket.md)

- [ ] **WL-0024** `src/main/java/com/gitgalaxy/modernized/controller/Bnk1uacController.java:20` (`Bnk1uacController#transactionOUAC`): WS-COMM-AREA (src/base/cobol_src/BNK1UAC.cbl, 99 bytes), passed at src/base/cobol_src/BNK1UAC.cbl:295, disagrees with this program's declared DFHCOMMAREA (103 bytes: 99 vs 103 bytes; fields first differ at None / COMM-PCB1-POINTER) -- confirm which layout the program reads
  - fact: `etc/install/base/installjcl/BANK.csd:495`, entry transactions (open (5 public / 0 private estates))
- [ ] **WL-0025** `src/main/java/com/gitgalaxy/modernized/service/Bnk1uacService.java:87` (`Bnk1uacService#linkInqacc`): this site passes DFHCOMMAREA; INQACC receives INQACC-COMMAREA (src/base/cobol_copy/INQACC.cpy) -- map one layout onto the other
  - fact: `src/base/cobol_src/BNK1UAC.cbl:767`, call targets (open (9 public / 0 private estates))
- [ ] **WL-0026** `src/main/java/com/gitgalaxy/modernized/service/Bnk1uacService.java:94` (`Bnk1uacService#linkUpdacc`): this site passes DFHCOMMAREA (103 bytes); UPDACC declares DFHCOMMAREA (src/base/cobol_src/UPDACC.cbl, 99 bytes) -- map one layout onto the other
  - fact: `src/base/cobol_src/BNK1UAC.cbl:954`, call targets (open (9 public / 0 private estates))

**`src/base/cobol_src/DELACC.cbl`** -- porting ticket [`ai_agent_jobs/DELACC_port_ticket.md`](ai_agent_jobs/DELACC_port_ticket.md)

- [ ] **WL-0027** `src/main/java/com/gitgalaxy/modernized/controller/DelaccController.java:20` (`DelaccController#link`): callers also pass DELACC-COMMAREA (src/base/cobol_src/DELCUS.cbl, 118 bytes) at src/base/cobol_src/DELCUS.cbl:312
  - fact: `src/base/cobol_src/BNK1DAC.cbl:712`, CICS resources (open (8 public / 0 private estates))
  - fact: `src/base/cobol_src/DELCUS.cbl:312`, CICS resources (open (8 public / 0 private estates))

**`src/base/cobol_src/DELCUS.cbl`** -- porting ticket [`ai_agent_jobs/DELCUS_port_ticket.md`](ai_agent_jobs/DELCUS_port_ticket.md)

- [ ] **WL-0028** `src/main/java/com/gitgalaxy/modernized/service/DelcusService.java:91` (`DelcusService#linkDelacc`): this site passes DELACC-COMMAREA; DELACC receives PARMS-SUBPGM (src/base/cobol_src/BNK1DAC.cbl) -- map one layout onto the other
  - fact: `src/base/cobol_src/DELCUS.cbl:312`, call targets (open (9 public / 0 private estates))

**`src/base/cobol_src/INQACC.cbl`** -- porting ticket [`ai_agent_jobs/INQACC_port_ticket.md`](ai_agent_jobs/INQACC_port_ticket.md)

- [ ] **WL-0029** `src/main/java/com/gitgalaxy/modernized/controller/InqaccController.java:20` (`InqaccController#link`): callers also pass DFHCOMMAREA (src/base/cobol_src/BNK1UAC.cbl, 103 bytes) at src/base/cobol_src/BNK1UAC.cbl:767
  - fact: `src/base/cobol_src/BNK1DAC.cbl:553`, CICS resources (open (8 public / 0 private estates))
  - fact: `src/base/cobol_src/BNK1UAC.cbl:767`, CICS resources (open (8 public / 0 private estates))

**`src/base/cobol_src/INQACCCU.cbl`** -- porting ticket [`ai_agent_jobs/INQACCCU_port_ticket.md`](ai_agent_jobs/INQACCCU_port_ticket.md)

- [ ] **WL-0030** `src/main/java/com/gitgalaxy/modernized/controller/InqacccuController.java:20` (`InqacccuController#link`): callers also pass INQACCCU-COMMAREA (src/base/cobol_src/CREACC.cbl, 1981 bytes) at src/base/cobol_src/CREACC.cbl:1088
  - fact: `src/base/cobol_src/BNK1CCA.cbl:435`, CICS resources (open (8 public / 0 private estates))
  - fact: `src/base/cobol_src/CREACC.cbl:1088`, CICS resources (open (8 public / 0 private estates))
  - fact: `src/base/cobol_src/DELCUS.cbl:334`, CICS resources (open (8 public / 0 private estates))
- [ ] **WL-0031** `src/main/java/com/gitgalaxy/modernized/controller/InqacccuController.java:21` (`InqacccuController#link`): callers also pass INQACCCU-COMMAREA (src/base/cobol_src/DELCUS.cbl, 1981 bytes) at src/base/cobol_src/DELCUS.cbl:334
  - fact: `src/base/cobol_src/BNK1CCA.cbl:435`, CICS resources (open (8 public / 0 private estates))
  - fact: `src/base/cobol_src/CREACC.cbl:1088`, CICS resources (open (8 public / 0 private estates))
  - fact: `src/base/cobol_src/DELCUS.cbl:334`, CICS resources (open (8 public / 0 private estates))

**`src/base/cobol_src/INQCUST.cbl`** -- porting ticket [`ai_agent_jobs/INQCUST_port_ticket.md`](ai_agent_jobs/INQCUST_port_ticket.md)

- [ ] **WL-0032** `src/main/java/com/gitgalaxy/modernized/controller/InqcustController.java:20` (`InqcustController#link`): callers also pass INQCUST-COMMAREA (src/base/cobol_src/CREACC.cbl, 265 bytes) at src/base/cobol_src/CREACC.cbl:304
  - fact: `src/base/cobol_src/BNK1DCS.cbl:833`, CICS resources (open (8 public / 0 private estates))
  - fact: `src/base/cobol_src/CREACC.cbl:304`, CICS resources (open (8 public / 0 private estates))
  - fact: `src/base/cobol_src/DELCUS.cbl:260`, CICS resources (open (8 public / 0 private estates))
- [ ] **WL-0033** `src/main/java/com/gitgalaxy/modernized/controller/InqcustController.java:21` (`InqcustController#link`): callers also pass INQCUST-COMMAREA (src/base/cobol_src/DELCUS.cbl, 265 bytes) at src/base/cobol_src/DELCUS.cbl:260
  - fact: `src/base/cobol_src/BNK1DCS.cbl:833`, CICS resources (open (8 public / 0 private estates))
  - fact: `src/base/cobol_src/CREACC.cbl:304`, CICS resources (open (8 public / 0 private estates))
  - fact: `src/base/cobol_src/DELCUS.cbl:260`, CICS resources (open (8 public / 0 private estates))
- [ ] **WL-0034** `src/main/java/com/gitgalaxy/modernized/controller/InqcustController.java:22` (`InqcustController#link`): callers also pass INQCUST-COMMAREA (src/base/cobol_src/INQACCCU.cbl, 265 bytes) at src/base/cobol_src/INQACCCU.cbl:851
  - fact: `src/base/cobol_src/BNK1DCS.cbl:833`, CICS resources (open (8 public / 0 private estates))
  - fact: `src/base/cobol_src/CREACC.cbl:304`, CICS resources (open (8 public / 0 private estates))
  - fact: `src/base/cobol_src/DELCUS.cbl:260`, CICS resources (open (8 public / 0 private estates))

**`src/base/cobol_src/UPDACC.cbl`** -- porting ticket [`ai_agent_jobs/UPDACC_port_ticket.md`](ai_agent_jobs/UPDACC_port_ticket.md)

- [ ] **WL-0035** `src/main/java/com/gitgalaxy/modernized/controller/UpdaccController.java:20` (`UpdaccController#link`): DFHCOMMAREA (src/base/cobol_src/BNK1UAC.cbl, 103 bytes), passed at src/base/cobol_src/BNK1UAC.cbl:954, disagrees with this program's declared DFHCOMMAREA (99 bytes: 103 vs 99 bytes; fields first differ at COMM-PCB1-POINTER / None) -- confirm which layout the program reads
  - fact: `src/base/cobol_src/BNK1UAC.cbl:954`, CICS resources (open (8 public / 0 private estates))

<a id="record-variant"></a>
## Programs reading another record layout (conflict)

_Resolution:_ Map the program's record onto the entity's fields (or split the entity); the two layouts' sizes are in the TODO.

**`src/base/cobol_src/CUSTCTRL.cbl`** -- porting ticket [`ai_agent_jobs/CUSTCTRL_port_ticket.md`](ai_agent_jobs/CUSTCTRL_port_ticket.md)

- [ ] **WL-0036** `src/main/java/com/gitgalaxy/modernized/service/CustctrlService.java:79` (`CustctrlService#readCustomer`): this program uses DFHCOMMAREA (259 bytes); the entity follows OUTPUT-DATA (259 bytes) -- map one onto the other
  - fact: `src/base/cobol_src/CUSTCTRL.cbl:162`, VSAM defines (open (3 public / 0 private estates))
  - fact: `src/base/cobol_src/CUSTCTRL.cbl:178`, VSAM defines (open (3 public / 0 private estates))

<a id="missing-layout"></a>
## Unresolved layouts (fact-gap)

_Resolution:_ Add the missing copybook / %INCLUDE member or record to the repository and re-run; the DTO then gets its real fields.

**`src/base/cobol_src/BNK1CCS.cbl`** -- porting ticket [`ai_agent_jobs/BNK1CCS_port_ticket.md`](ai_agent_jobs/BNK1CCS_port_ticket.md)

- [ ] **WL-0037** `src/main/java/com/gitgalaxy/modernized/service/Bnk1ccsService.java:39`: SEND MAP BNK1CCM (mapset BNK1CCM) at src/base/cobol_src/BNK1CCS.cbl:236: no single BMS source defines it (candidates: none in the repository); mapset BNK1CCM defines BNK1CC

**`src/base/cobol_src/CRDTAGY1.cbl`** -- porting ticket [`ai_agent_jobs/CRDTAGY1_port_ticket.md`](ai_agent_jobs/CRDTAGY1_port_ticket.md)

- [ ] **WL-0038** `src/main/java/com/gitgalaxy/modernized/controller/Crdtagy1Controller.java` (`Crdtagy1Controller#transactionOCR1`): no COMMAREA layout: no LINKAGE DFHCOMMAREA, and no resolved caller passes this program a COMMAREA
  - fact: `etc/install/base/installjcl/BANK.csd:345`, entry transactions (open (5 public / 0 private estates))

**`src/base/cobol_src/CRDTAGY2.cbl`** -- porting ticket [`ai_agent_jobs/CRDTAGY2_port_ticket.md`](ai_agent_jobs/CRDTAGY2_port_ticket.md)

- [ ] **WL-0039** `src/main/java/com/gitgalaxy/modernized/controller/Crdtagy2Controller.java` (`Crdtagy2Controller#transactionOCR2`): no COMMAREA layout: no LINKAGE DFHCOMMAREA, and no resolved caller passes this program a COMMAREA
  - fact: `etc/install/base/installjcl/BANK.csd:355`, entry transactions (open (5 public / 0 private estates))

**`src/base/cobol_src/CRDTAGY3.cbl`** -- porting ticket [`ai_agent_jobs/CRDTAGY3_port_ticket.md`](ai_agent_jobs/CRDTAGY3_port_ticket.md)

- [ ] **WL-0040** `src/main/java/com/gitgalaxy/modernized/controller/Crdtagy3Controller.java` (`Crdtagy3Controller#transactionOCR3`): no COMMAREA layout: no LINKAGE DFHCOMMAREA, and no resolved caller passes this program a COMMAREA
  - fact: `etc/install/base/installjcl/BANK.csd:365`, entry transactions (open (5 public / 0 private estates))

**`src/base/cobol_src/CRDTAGY4.cbl`** -- porting ticket [`ai_agent_jobs/CRDTAGY4_port_ticket.md`](ai_agent_jobs/CRDTAGY4_port_ticket.md)

- [ ] **WL-0041** `src/main/java/com/gitgalaxy/modernized/controller/Crdtagy4Controller.java` (`Crdtagy4Controller#transactionOCR4`): no COMMAREA layout: no LINKAGE DFHCOMMAREA, and no resolved caller passes this program a COMMAREA
  - fact: `etc/install/base/installjcl/BANK.csd:375`, entry transactions (open (5 public / 0 private estates))

**`src/base/cobol_src/CRDTAGY5.cbl`** -- porting ticket [`ai_agent_jobs/CRDTAGY5_port_ticket.md`](ai_agent_jobs/CRDTAGY5_port_ticket.md)

- [ ] **WL-0042** `src/main/java/com/gitgalaxy/modernized/controller/Crdtagy5Controller.java` (`Crdtagy5Controller#transactionOCR5`): no COMMAREA layout: no LINKAGE DFHCOMMAREA, and no resolved caller passes this program a COMMAREA
  - fact: `etc/install/base/installjcl/BANK.csd:385`, entry transactions (open (5 public / 0 private estates))

<a id="vsam-key"></a>
## Keys that are not one field (fact-gap)

_Resolution:_ Name the key: split the record so the key is one field, or keep the String vsamKey in step with the record; for a browse, add a range query over the key.

**`etc/install/base/installjcl/BANKDATA.jcl`**

- [ ] **WL-0043** `src/main/java/com/gitgalaxy/modernized/repository/vsam/OutputDataRepository.java:26`: start from a key -- a range over an @EmbeddedId is not a derived query

<a id="batch-utility"></a>
## Utility job steps to port (port)

_Resolution:_ Replace the utility with its Spring Batch equivalent (SORT -> a sorting step, IDCAMS REPRO -> a copy, a TSO / IMS runner -> the program's runBatch), reading its control statements in SYSIN.

**`etc/install/base/installjcl/BANKDATA.jcl`**

- [ ] **WL-0044** `src/main/java/com/gitgalaxy/modernized/batch/BankdataJobConfig.java` (`BankdataJobConfig#BANKDAT5`): BANKDAT5 runs BANKDATA through IKJEFT01, which uses the DSN operand 'SYSTEM(@DB2_SUBSYSTE' (a TSO / DSN subcommand the oracle has no model of), which the IKJEFT01 model refuses -- not run: a utility step to port
  - fact: `etc/install/base/installjcl/BANKDATA.jcl:94`, JCL job flow (open (7 public / 0 private estates))

<a id="unchecked-resp"></a>
## CICS responses the COBOL never tests (review)

_Resolution:_ Decide what a failed call does: the COBOL ignores it, so the Java throws; catch it where the old behaviour (carry on) is really wanted.

**`src/base/cobol_src/BNK1CAC.cbl`** -- porting ticket [`ai_agent_jobs/BNK1CAC_port_ticket.md`](ai_agent_jobs/BNK1CAC_port_ticket.md)

- [ ] **WL-0045** `src/main/java/com/gitgalaxy/modernized/service/Bnk1cacService.java:31` (`Bnk1cacService`): the RESP of RETURN at line 186 (paragraph A010) is never tested
  - fact: `src/base/cobol_src/BNK1CAC.cbl:186`, units of work and handlers (field-tested (9 public / 0 private estates))

**`src/base/cobol_src/BNK1CCA.cbl`** -- porting ticket [`ai_agent_jobs/BNK1CCA_port_ticket.md`](ai_agent_jobs/BNK1CCA_port_ticket.md)

- [ ] **WL-0046** `src/main/java/com/gitgalaxy/modernized/service/Bnk1ccaService.java:29` (`Bnk1ccaService`): the RESP of RETURN at line 178 (paragraph A010) is never tested
  - fact: `src/base/cobol_src/BNK1CCA.cbl:178`, units of work and handlers (field-tested (9 public / 0 private estates))

**`src/base/cobol_src/BNK1CCS.cbl`** -- porting ticket [`ai_agent_jobs/BNK1CCS_port_ticket.md`](ai_agent_jobs/BNK1CCS_port_ticket.md)

- [ ] **WL-0047** `src/main/java/com/gitgalaxy/modernized/service/Bnk1ccsService.java:34` (`Bnk1ccsService`): the RESP of RETURN at line 208 (paragraph A010) is never tested
  - fact: `src/base/cobol_src/BNK1CCS.cbl:208`, units of work and handlers (field-tested (9 public / 0 private estates))
- [ ] **WL-0048** `src/main/java/com/gitgalaxy/modernized/service/Bnk1ccsService.java:35` (`Bnk1ccsService`): the RESP of INQUIRE at line 392 (paragraph RM010) is never tested
  - fact: `src/base/cobol_src/BNK1CCS.cbl:392`, units of work and handlers (field-tested (9 public / 0 private estates))
- [ ] **WL-0049** `src/main/java/com/gitgalaxy/modernized/service/Bnk1ccsService.java:36` (`Bnk1ccsService`): the RESP of INQUIRE at line 1105 (paragraph STD010) is never tested
  - fact: `src/base/cobol_src/BNK1CCS.cbl:1105`, units of work and handlers (field-tested (9 public / 0 private estates))
- [ ] **WL-0050** `src/main/java/com/gitgalaxy/modernized/service/Bnk1ccsService.java:37` (`Bnk1ccsService`): the RESP of SET at line 1605 (paragraph ATT010) is never tested
  - fact: `src/base/cobol_src/BNK1CCS.cbl:1605`, units of work and handlers (field-tested (9 public / 0 private estates))

**`src/base/cobol_src/BNK1CRA.cbl`** -- porting ticket [`ai_agent_jobs/BNK1CRA_port_ticket.md`](ai_agent_jobs/BNK1CRA_port_ticket.md)

- [ ] **WL-0051** `src/main/java/com/gitgalaxy/modernized/service/Bnk1craService.java:31` (`Bnk1craService`): the RESP of RETURN at line 201 (paragraph A010) is never tested
  - fact: `src/base/cobol_src/BNK1CRA.cbl:201`, units of work and handlers (field-tested (9 public / 0 private estates))

**`src/base/cobol_src/BNK1DAC.cbl`** -- porting ticket [`ai_agent_jobs/BNK1DAC_port_ticket.md`](ai_agent_jobs/BNK1DAC_port_ticket.md)

- [ ] **WL-0052** `src/main/java/com/gitgalaxy/modernized/service/Bnk1dacService.java:33` (`Bnk1dacService`): the RESP of RETURN at line 213 (paragraph A010) is never tested
  - fact: `src/base/cobol_src/BNK1DAC.cbl:213`, units of work and handlers (field-tested (9 public / 0 private estates))

**`src/base/cobol_src/BNK1DCS.cbl`** -- porting ticket [`ai_agent_jobs/BNK1DCS_port_ticket.md`](ai_agent_jobs/BNK1DCS_port_ticket.md)

- [ ] **WL-0053** `src/main/java/com/gitgalaxy/modernized/service/Bnk1dcsService.java:38` (`Bnk1dcsService`): the RESP of RETURN at line 233 (paragraph A010) is never tested
  - fact: `src/base/cobol_src/BNK1DCS.cbl:233`, units of work and handlers (field-tested (9 public / 0 private estates))
- [ ] **WL-0054** `src/main/java/com/gitgalaxy/modernized/service/Bnk1dcsService.java:39` (`Bnk1dcsService`): the RESP of INQUIRE at line 509 (paragraph RM010) is never tested
  - fact: `src/base/cobol_src/BNK1DCS.cbl:509`, units of work and handlers (field-tested (9 public / 0 private estates))
- [ ] **WL-0055** `src/main/java/com/gitgalaxy/modernized/service/Bnk1dcsService.java:40` (`Bnk1dcsService`): the RESP of INQUIRE at line 1648 (paragraph STD010) is never tested
  - fact: `src/base/cobol_src/BNK1DCS.cbl:1648`, units of work and handlers (field-tested (9 public / 0 private estates))

**`src/base/cobol_src/BNK1TFN.cbl`** -- porting ticket [`ai_agent_jobs/BNK1TFN_port_ticket.md`](ai_agent_jobs/BNK1TFN_port_ticket.md)

- [ ] **WL-0056** `src/main/java/com/gitgalaxy/modernized/service/Bnk1tfnService.java:31` (`Bnk1tfnService`): the RESP of RETURN at line 198 (paragraph A010) is never tested
  - fact: `src/base/cobol_src/BNK1TFN.cbl:198`, units of work and handlers (field-tested (9 public / 0 private estates))

**`src/base/cobol_src/BNK1UAC.cbl`** -- porting ticket [`ai_agent_jobs/BNK1UAC_port_ticket.md`](ai_agent_jobs/BNK1UAC_port_ticket.md)

- [ ] **WL-0057** `src/main/java/com/gitgalaxy/modernized/service/Bnk1uacService.java:33` (`Bnk1uacService`): the RESP of RETURN at line 222 (paragraph A010) is never tested
  - fact: `src/base/cobol_src/BNK1UAC.cbl:222`, units of work and handlers (field-tested (9 public / 0 private estates))

**`src/base/cobol_src/CREACC.cbl`** -- porting ticket [`ai_agent_jobs/CREACC_port_ticket.md`](ai_agent_jobs/CREACC_port_ticket.md)

- [ ] **WL-0058** `src/main/java/com/gitgalaxy/modernized/service/CreaccService.java:31` (`CreaccService`): the RESP of LINK at line 1088 (paragraph CAC010) is never tested
  - fact: `src/base/cobol_src/CREACC.cbl:1088`, units of work and handlers (field-tested (9 public / 0 private estates))

<a id="db2-dialect"></a>
## DB2 SQL on another database (review)

_Resolution:_ Run each statement on the target database; DB2-only syntax (FETCH FIRST, WITH UR, special registers) needs its equivalent.

**`src/base/cobol_src/ACCTCTRL.cbl`** -- porting ticket [`ai_agent_jobs/ACCTCTRL_port_ticket.md`](ai_agent_jobs/ACCTCTRL_port_ticket.md)

- [ ] **WL-0059** `src/main/java/com/gitgalaxy/modernized/repository/db2/AccountRepository.java` (`AccountRepository#selectL165Acctctrl`): DB2 SQL on postgresql -- review the statement
  - fact: `src/base/cobol_src/ACCTCTRL.cbl:165`, DB2 table access (open (5 public / 0 private estates))

**`src/base/cobol_src/BANKDATA.cbl`** -- porting ticket [`ai_agent_jobs/BANKDATA_port_ticket.md`](ai_agent_jobs/BANKDATA_port_ticket.md)

- [ ] **WL-0060** `src/main/java/com/gitgalaxy/modernized/repository/db2/AccountRepository.java` (`AccountRepository#deleteL1192Bankdata`): DB2 SQL on postgresql -- review the statement
  - fact: `src/base/cobol_src/BANKDATA.cbl:1192`, DB2 table access (open (5 public / 0 private estates))
- [ ] **WL-0061** `src/main/java/com/gitgalaxy/modernized/repository/db2/AccountRepository.java` (`AccountRepository#insertL808Bankdata`): DB2 SQL on postgresql -- review the statement
  - fact: `src/base/cobol_src/BANKDATA.cbl:808`, DB2 table access (open (5 public / 0 private estates))
- [ ] **WL-0062** `src/main/java/com/gitgalaxy/modernized/repository/db2/ControlRepository.java` (`ControlRepository#deleteL1256Bankdata`): DB2 SQL on postgresql -- review the statement
  - fact: `src/base/cobol_src/BANKDATA.cbl:1256`, DB2 table access (open (5 public / 0 private estates))
- [ ] **WL-0063** `src/main/java/com/gitgalaxy/modernized/repository/db2/ControlRepository.java` (`ControlRepository#deleteL1322Bankdata`): DB2 SQL on postgresql -- review the statement
  - fact: `src/base/cobol_src/BANKDATA.cbl:1322`, DB2 table access (open (5 public / 0 private estates))
- [ ] **WL-0064** `src/main/java/com/gitgalaxy/modernized/repository/db2/ControlRepository.java` (`ControlRepository#insertL613Bankdata`): DB2 SQL on postgresql -- review the statement
  - fact: `src/base/cobol_src/BANKDATA.cbl:613`, DB2 table access (open (5 public / 0 private estates))
- [ ] **WL-0065** `src/main/java/com/gitgalaxy/modernized/repository/db2/ControlRepository.java` (`ControlRepository#insertL642Bankdata`): DB2 SQL on postgresql -- review the statement
  - fact: `src/base/cobol_src/BANKDATA.cbl:642`, DB2 table access (open (5 public / 0 private estates))

**`src/base/cobol_src/CREACC.cbl`** -- porting ticket [`ai_agent_jobs/CREACC_port_ticket.md`](ai_agent_jobs/CREACC_port_ticket.md)

- [ ] **WL-0066** `src/main/java/com/gitgalaxy/modernized/repository/db2/AccountRepository.java` (`AccountRepository#insertL826Creacc`): DB2 SQL on postgresql -- review the statement
  - fact: `src/base/cobol_src/CREACC.cbl:826`, DB2 table access (open (5 public / 0 private estates))
- [ ] **WL-0067** `src/main/java/com/gitgalaxy/modernized/repository/db2/ControlRepository.java` (`ControlRepository#selectL444Creacc`): DB2 SQL on postgresql -- review the statement
  - fact: `src/base/cobol_src/CREACC.cbl:444`, DB2 table access (open (5 public / 0 private estates))
- [ ] **WL-0068** `src/main/java/com/gitgalaxy/modernized/repository/db2/ControlRepository.java` (`ControlRepository#selectL611Creacc`): DB2 SQL on postgresql -- review the statement
  - fact: `src/base/cobol_src/CREACC.cbl:611`, DB2 table access (open (5 public / 0 private estates))
- [ ] **WL-0069** `src/main/java/com/gitgalaxy/modernized/repository/db2/ControlRepository.java` (`ControlRepository#updateL529Creacc`): DB2 SQL on postgresql -- review the statement
  - fact: `src/base/cobol_src/CREACC.cbl:529`, DB2 table access (open (5 public / 0 private estates))
- [ ] **WL-0070** `src/main/java/com/gitgalaxy/modernized/repository/db2/ControlRepository.java` (`ControlRepository#updateL694Creacc`): DB2 SQL on postgresql -- review the statement
  - fact: `src/base/cobol_src/CREACC.cbl:694`, DB2 table access (open (5 public / 0 private estates))
- [ ] **WL-0071** `src/main/java/com/gitgalaxy/modernized/repository/db2/ProctranRepository.java` (`ProctranRepository#insertL969Creacc`): DB2 SQL on postgresql -- review the statement
  - fact: `src/base/cobol_src/CREACC.cbl:969`, DB2 table access (open (5 public / 0 private estates))

**`src/base/cobol_src/CRECUST.cbl`** -- porting ticket [`ai_agent_jobs/CRECUST_port_ticket.md`](ai_agent_jobs/CRECUST_port_ticket.md)

- [ ] **WL-0072** `src/main/java/com/gitgalaxy/modernized/repository/db2/ProctranRepository.java` (`ProctranRepository#insertL1168Crecust`): DB2 SQL on postgresql -- review the statement
  - fact: `src/base/cobol_src/CRECUST.cbl:1168`, DB2 table access (open (5 public / 0 private estates))

**`src/base/cobol_src/DBCRFUN.cbl`** -- porting ticket [`ai_agent_jobs/DBCRFUN_port_ticket.md`](ai_agent_jobs/DBCRFUN_port_ticket.md)

- [ ] **WL-0073** `src/main/java/com/gitgalaxy/modernized/repository/db2/AccountRepository.java` (`AccountRepository#selectL245Dbcrfun`): DB2 SQL on postgresql -- review the statement
  - fact: `src/base/cobol_src/DBCRFUN.cbl:245`, DB2 table access (open (5 public / 0 private estates))
- [ ] **WL-0074** `src/main/java/com/gitgalaxy/modernized/repository/db2/AccountRepository.java` (`AccountRepository#updateL392Dbcrfun`): DB2 SQL on postgresql -- review the statement
  - fact: `src/base/cobol_src/DBCRFUN.cbl:392`, DB2 table access (open (5 public / 0 private estates))
- [ ] **WL-0075** `src/main/java/com/gitgalaxy/modernized/repository/db2/ProctranRepository.java` (`ProctranRepository#insertL524Dbcrfun`): DB2 SQL on postgresql -- review the statement
  - fact: `src/base/cobol_src/DBCRFUN.cbl:524`, DB2 table access (open (5 public / 0 private estates))

**`src/base/cobol_src/DELACC.cbl`** -- porting ticket [`ai_agent_jobs/DELACC_port_ticket.md`](ai_agent_jobs/DELACC_port_ticket.md)

- [ ] **WL-0076** `src/main/java/com/gitgalaxy/modernized/repository/db2/AccountRepository.java` (`AccountRepository#deleteL438Delacc`): DB2 SQL on postgresql -- review the statement
  - fact: `src/base/cobol_src/DELACC.cbl:438`, DB2 table access (open (5 public / 0 private estates))
- [ ] **WL-0077** `src/main/java/com/gitgalaxy/modernized/repository/db2/AccountRepository.java` (`AccountRepository#selectL248Delacc`): DB2 SQL on postgresql -- review the statement
  - fact: `src/base/cobol_src/DELACC.cbl:248`, DB2 table access (open (5 public / 0 private estates))
- [ ] **WL-0078** `src/main/java/com/gitgalaxy/modernized/repository/db2/ProctranRepository.java` (`ProctranRepository#insertL521Delacc`): DB2 SQL on postgresql -- review the statement
  - fact: `src/base/cobol_src/DELACC.cbl:521`, DB2 table access (open (5 public / 0 private estates))

**`src/base/cobol_src/DELCUS.cbl`** -- porting ticket [`ai_agent_jobs/DELCUS_port_ticket.md`](ai_agent_jobs/DELCUS_port_ticket.md)

- [ ] **WL-0079** `src/main/java/com/gitgalaxy/modernized/repository/db2/ProctranRepository.java` (`ProctranRepository#insertL636Delcus`): DB2 SQL on postgresql -- review the statement
  - fact: `src/base/cobol_src/DELCUS.cbl:636`, DB2 table access (open (5 public / 0 private estates))

**`src/base/cobol_src/INQACC.cbl`** -- porting ticket [`ai_agent_jobs/INQACC_port_ticket.md`](ai_agent_jobs/INQACC_port_ticket.md)

- [ ] **WL-0080** `src/main/java/com/gitgalaxy/modernized/repository/db2/AccountRepository.java` (`AccountRepository#cursorAccCursorL66Inqacc`): DB2 SQL on postgresql -- review the statement
  - fact: `src/base/cobol_src/INQACC.cbl:66`, DB2 table access (open (5 public / 0 private estates))
- [ ] **WL-0081** `src/main/java/com/gitgalaxy/modernized/repository/db2/AccountRepository.java` (`AccountRepository#selectL843Inqacc`): DB2 SQL on postgresql -- review the statement
  - fact: `src/base/cobol_src/INQACC.cbl:843`, DB2 table access (open (5 public / 0 private estates))

**`src/base/cobol_src/INQACCCU.cbl`** -- porting ticket [`ai_agent_jobs/INQACCCU_port_ticket.md`](ai_agent_jobs/INQACCCU_port_ticket.md)

- [ ] **WL-0082** `src/main/java/com/gitgalaxy/modernized/repository/db2/AccountRepository.java` (`AccountRepository#cursorAccCursorL74Inqacccu`): DB2 SQL on postgresql -- review the statement
  - fact: `src/base/cobol_src/INQACCCU.cbl:74`, DB2 table access (open (5 public / 0 private estates))

**`src/base/cobol_src/UPDACC.cbl`** -- porting ticket [`ai_agent_jobs/UPDACC_port_ticket.md`](ai_agent_jobs/UPDACC_port_ticket.md)

- [ ] **WL-0083** `src/main/java/com/gitgalaxy/modernized/repository/db2/AccountRepository.java` (`AccountRepository#selectL191Updacc`): DB2 SQL on postgresql -- review the statement
  - fact: `src/base/cobol_src/UPDACC.cbl:191`, DB2 table access (open (5 public / 0 private estates))
- [ ] **WL-0084** `src/main/java/com/gitgalaxy/modernized/repository/db2/AccountRepository.java` (`AccountRepository#updateL278Updacc`): DB2 SQL on postgresql -- review the statement
  - fact: `src/base/cobol_src/UPDACC.cbl:278`, DB2 table access (open (5 public / 0 private estates))

**`src/base/cobol_src/XFRFUN.cbl`** -- porting ticket [`ai_agent_jobs/XFRFUN_port_ticket.md`](ai_agent_jobs/XFRFUN_port_ticket.md)

- [ ] **WL-0085** `src/main/java/com/gitgalaxy/modernized/repository/db2/AccountRepository.java` (`AccountRepository#selectL1057Xfrfun`): DB2 SQL on postgresql -- review the statement
  - fact: `src/base/cobol_src/XFRFUN.cbl:1057`, DB2 table access (open (5 public / 0 private estates))
- [ ] **WL-0086** `src/main/java/com/gitgalaxy/modernized/repository/db2/AccountRepository.java` (`AccountRepository#selectL930Xfrfun`): DB2 SQL on postgresql -- review the statement
  - fact: `src/base/cobol_src/XFRFUN.cbl:930`, DB2 table access (open (5 public / 0 private estates))
- [ ] **WL-0087** `src/main/java/com/gitgalaxy/modernized/repository/db2/AccountRepository.java` (`AccountRepository#updateL1362Xfrfun`): DB2 SQL on postgresql -- review the statement
  - fact: `src/base/cobol_src/XFRFUN.cbl:1362`, DB2 table access (open (5 public / 0 private estates))
- [ ] **WL-0088** `src/main/java/com/gitgalaxy/modernized/repository/db2/AccountRepository.java` (`AccountRepository#updateL992Xfrfun`): DB2 SQL on postgresql -- review the statement
  - fact: `src/base/cobol_src/XFRFUN.cbl:992`, DB2 table access (open (5 public / 0 private estates))
- [ ] **WL-0089** `src/main/java/com/gitgalaxy/modernized/repository/db2/ProctranRepository.java` (`ProctranRepository#insertL1616Xfrfun`): DB2 SQL on postgresql -- review the statement
  - fact: `src/base/cobol_src/XFRFUN.cbl:1616`, DB2 table access (open (5 public / 0 private estates))

<a id="transaction-split"></a>
## Unit-of-work boundaries to split (port)

_Resolution:_ End the transaction at the SYNCPOINT the comment cites: a nested REQUIRES_NEW call, or two service methods.

**`src/base/cobol_src/BANKDATA.cbl`** -- porting ticket [`ai_agent_jobs/BANKDATA_port_ticket.md`](ai_agent_jobs/BANKDATA_port_ticket.md)

- [ ] **WL-0090** `src/main/java/com/gitgalaxy/modernized/service/BankdataService.java:49`: split the transaction here
- [ ] **WL-0091** `src/main/java/com/gitgalaxy/modernized/service/BankdataService.java:59`: split the transaction here
- [ ] **WL-0092** `src/main/java/com/gitgalaxy/modernized/service/BankdataService.java:69`: split the transaction here

<a id="business-logic"></a>
## Business logic to port (port)

_Resolution:_ Port the cited paragraphs; the skeleton names the COBOL lines and the facts they touch.

**`src/base/cobol_src/ABNDPROC.cbl`** -- porting ticket [`ai_agent_jobs/ABNDPROC_port_ticket.md`](ai_agent_jobs/ABNDPROC_port_ticket.md)

- [ ] **WL-0093** `src/main/java/com/gitgalaxy/modernized/service/AbndprocService.java:37`: port the PROCEDURE DIVISION: read task.hasCommarea() / task.commarea(..) / task.aid() / task.receive(map, ..), and record what the program does through the task -- sendMap, sendText, returnTransid, link, xctl, abend -- in the order it does it
- [ ] **WL-0094** `src/main/java/com/gitgalaxy/modernized/service/AbndprocService.java:43`: port the PROCEDURE DIVISION into this task

**`src/base/cobol_src/ACCTCTRL.cbl`** -- porting ticket [`ai_agent_jobs/ACCTCTRL_port_ticket.md`](ai_agent_jobs/ACCTCTRL_port_ticket.md)

- [ ] **WL-0095** `src/main/java/com/gitgalaxy/modernized/service/AcctctrlService.java:27`: port the PROCEDURE DIVISION: read task.hasCommarea() / task.commarea(..) / task.aid() / task.receive(map, ..), and record what the program does through the task -- sendMap, sendText, returnTransid, link, xctl, abend -- in the order it does it
- [ ] **WL-0096** `src/main/java/com/gitgalaxy/modernized/service/AcctctrlService.java:33`: port the PROCEDURE DIVISION into this task

**`src/base/cobol_src/BANKDATA.cbl`** -- porting ticket [`ai_agent_jobs/BANKDATA_port_ticket.md`](ai_agent_jobs/BANKDATA_port_ticket.md)

- [ ] **WL-0097** `src/main/java/com/gitgalaxy/modernized/service/BankdataService.java:76` (`BankdataService#runBatch`): port the PROCEDURE DIVISION main line; return its RETURN-CODE
  - fact: `etc/install/base/installjcl/BANKDATA.jcl:94`, JCL job flow (open (7 public / 0 private estates))

**`src/base/cobol_src/BNK1CAC.cbl`** -- porting ticket [`ai_agent_jobs/BNK1CAC_port_ticket.md`](ai_agent_jobs/BNK1CAC_port_ticket.md)

- [ ] **WL-0098** `src/main/java/com/gitgalaxy/modernized/service/Bnk1cacService.java:73`: port the PROCEDURE DIVISION: read task.hasCommarea() / task.commarea(..) / task.aid() / task.receive(map, ..), and record what the program does through the task -- sendMap, sendText, returnTransid, link, xctl, abend -- in the order it does it
- [ ] **WL-0099** `src/main/java/com/gitgalaxy/modernized/service/Bnk1cacService.java:79`: port the PROCEDURE DIVISION into this task

**`src/base/cobol_src/BNK1CCA.cbl`** -- porting ticket [`ai_agent_jobs/BNK1CCA_port_ticket.md`](ai_agent_jobs/BNK1CCA_port_ticket.md)

- [ ] **WL-0100** `src/main/java/com/gitgalaxy/modernized/service/Bnk1ccaService.java:69`: port the PROCEDURE DIVISION: read task.hasCommarea() / task.commarea(..) / task.aid() / task.receive(map, ..), and record what the program does through the task -- sendMap, sendText, returnTransid, link, xctl, abend -- in the order it does it
- [ ] **WL-0101** `src/main/java/com/gitgalaxy/modernized/service/Bnk1ccaService.java:75`: port the PROCEDURE DIVISION into this task

**`src/base/cobol_src/BNK1CCS.cbl`** -- porting ticket [`ai_agent_jobs/BNK1CCS_port_ticket.md`](ai_agent_jobs/BNK1CCS_port_ticket.md)

- [ ] **WL-0102** `src/main/java/com/gitgalaxy/modernized/service/Bnk1ccsService.java:80`: port the PROCEDURE DIVISION: read task.hasCommarea() / task.commarea(..) / task.aid() / task.receive(map, ..), and record what the program does through the task -- sendMap, sendText, returnTransid, link, xctl, abend -- in the order it does it
- [ ] **WL-0103** `src/main/java/com/gitgalaxy/modernized/service/Bnk1ccsService.java:86`: port the PROCEDURE DIVISION into this task
- [ ] **WL-0104** `src/main/java/com/gitgalaxy/modernized/service/Bnk1ccsService.java:191`: port paragraph HANDLE-ABEND's logic

**`src/base/cobol_src/BNK1CRA.cbl`** -- porting ticket [`ai_agent_jobs/BNK1CRA_port_ticket.md`](ai_agent_jobs/BNK1CRA_port_ticket.md)

- [ ] **WL-0105** `src/main/java/com/gitgalaxy/modernized/service/Bnk1craService.java:73`: port the PROCEDURE DIVISION: read task.hasCommarea() / task.commarea(..) / task.aid() / task.receive(map, ..), and record what the program does through the task -- sendMap, sendText, returnTransid, link, xctl, abend -- in the order it does it
- [ ] **WL-0106** `src/main/java/com/gitgalaxy/modernized/service/Bnk1craService.java:79`: port the PROCEDURE DIVISION into this task

**`src/base/cobol_src/BNK1DAC.cbl`** -- porting ticket [`ai_agent_jobs/BNK1DAC_port_ticket.md`](ai_agent_jobs/BNK1DAC_port_ticket.md)

- [ ] **WL-0107** `src/main/java/com/gitgalaxy/modernized/service/Bnk1dacService.java:76`: port the PROCEDURE DIVISION: read task.hasCommarea() / task.commarea(..) / task.aid() / task.receive(map, ..), and record what the program does through the task -- sendMap, sendText, returnTransid, link, xctl, abend -- in the order it does it
- [ ] **WL-0108** `src/main/java/com/gitgalaxy/modernized/service/Bnk1dacService.java:82`: port the PROCEDURE DIVISION into this task

**`src/base/cobol_src/BNK1DCS.cbl`** -- porting ticket [`ai_agent_jobs/BNK1DCS_port_ticket.md`](ai_agent_jobs/BNK1DCS_port_ticket.md)

- [ ] **WL-0109** `src/main/java/com/gitgalaxy/modernized/service/Bnk1dcsService.java:84`: port the PROCEDURE DIVISION: read task.hasCommarea() / task.commarea(..) / task.aid() / task.receive(map, ..), and record what the program does through the task -- sendMap, sendText, returnTransid, link, xctl, abend -- in the order it does it
- [ ] **WL-0110** `src/main/java/com/gitgalaxy/modernized/service/Bnk1dcsService.java:90`: port the PROCEDURE DIVISION into this task
- [ ] **WL-0111** `src/main/java/com/gitgalaxy/modernized/service/Bnk1dcsService.java:225`: port paragraph ABEND-HANDLING's logic

**`src/base/cobol_src/BNK1TFN.cbl`** -- porting ticket [`ai_agent_jobs/BNK1TFN_port_ticket.md`](ai_agent_jobs/BNK1TFN_port_ticket.md)

- [ ] **WL-0112** `src/main/java/com/gitgalaxy/modernized/service/Bnk1tfnService.java:73`: port the PROCEDURE DIVISION: read task.hasCommarea() / task.commarea(..) / task.aid() / task.receive(map, ..), and record what the program does through the task -- sendMap, sendText, returnTransid, link, xctl, abend -- in the order it does it
- [ ] **WL-0113** `src/main/java/com/gitgalaxy/modernized/service/Bnk1tfnService.java:79`: port the PROCEDURE DIVISION into this task

**`src/base/cobol_src/BNK1UAC.cbl`** -- porting ticket [`ai_agent_jobs/BNK1UAC_port_ticket.md`](ai_agent_jobs/BNK1UAC_port_ticket.md)

- [ ] **WL-0114** `src/main/java/com/gitgalaxy/modernized/service/Bnk1uacService.java:76`: port the PROCEDURE DIVISION: read task.hasCommarea() / task.commarea(..) / task.aid() / task.receive(map, ..), and record what the program does through the task -- sendMap, sendText, returnTransid, link, xctl, abend -- in the order it does it
- [ ] **WL-0115** `src/main/java/com/gitgalaxy/modernized/service/Bnk1uacService.java:82`: port the PROCEDURE DIVISION into this task

**`src/base/cobol_src/BNKMENU.cbl`** -- porting ticket [`ai_agent_jobs/BNKMENU_port_ticket.md`](ai_agent_jobs/BNKMENU_port_ticket.md)

- [ ] **WL-0116** `src/main/java/com/gitgalaxy/modernized/service/BnkmenuService.java:75`: port the PROCEDURE DIVISION: read task.hasCommarea() / task.commarea(..) / task.aid() / task.receive(map, ..), and record what the program does through the task -- sendMap, sendText, returnTransid, link, xctl, abend -- in the order it does it
- [ ] **WL-0117** `src/main/java/com/gitgalaxy/modernized/service/BnkmenuService.java:81`: port the PROCEDURE DIVISION into this task

**`src/base/cobol_src/CRDTAGY1.cbl`** -- porting ticket [`ai_agent_jobs/CRDTAGY1_port_ticket.md`](ai_agent_jobs/CRDTAGY1_port_ticket.md)

- [ ] **WL-0118** `src/main/java/com/gitgalaxy/modernized/service/Crdtagy1Service.java:33`: implement from the program's business rules
- [ ] **WL-0119** `src/main/java/com/gitgalaxy/modernized/service/Crdtagy1Service.java:36`: build the response
- [ ] **WL-0120** `src/main/java/com/gitgalaxy/modernized/service/Crdtagy1Service.java:39`: port the PROCEDURE DIVISION: read task.hasCommarea() / task.commarea(..) / task.aid() / task.receive(map, ..), and record what the program does through the task -- sendMap, sendText, returnTransid, link, xctl, abend -- in the order it does it
- [ ] **WL-0121** `src/main/java/com/gitgalaxy/modernized/service/Crdtagy1Service.java:45`: port the PROCEDURE DIVISION into this task

**`src/base/cobol_src/CRDTAGY2.cbl`** -- porting ticket [`ai_agent_jobs/CRDTAGY2_port_ticket.md`](ai_agent_jobs/CRDTAGY2_port_ticket.md)

- [ ] **WL-0122** `src/main/java/com/gitgalaxy/modernized/service/Crdtagy2Service.java:33`: implement from the program's business rules
- [ ] **WL-0123** `src/main/java/com/gitgalaxy/modernized/service/Crdtagy2Service.java:36`: build the response
- [ ] **WL-0124** `src/main/java/com/gitgalaxy/modernized/service/Crdtagy2Service.java:39`: port the PROCEDURE DIVISION: read task.hasCommarea() / task.commarea(..) / task.aid() / task.receive(map, ..), and record what the program does through the task -- sendMap, sendText, returnTransid, link, xctl, abend -- in the order it does it
- [ ] **WL-0125** `src/main/java/com/gitgalaxy/modernized/service/Crdtagy2Service.java:45`: port the PROCEDURE DIVISION into this task

**`src/base/cobol_src/CRDTAGY3.cbl`** -- porting ticket [`ai_agent_jobs/CRDTAGY3_port_ticket.md`](ai_agent_jobs/CRDTAGY3_port_ticket.md)

- [ ] **WL-0126** `src/main/java/com/gitgalaxy/modernized/service/Crdtagy3Service.java:33`: implement from the program's business rules
- [ ] **WL-0127** `src/main/java/com/gitgalaxy/modernized/service/Crdtagy3Service.java:36`: build the response
- [ ] **WL-0128** `src/main/java/com/gitgalaxy/modernized/service/Crdtagy3Service.java:39`: port the PROCEDURE DIVISION: read task.hasCommarea() / task.commarea(..) / task.aid() / task.receive(map, ..), and record what the program does through the task -- sendMap, sendText, returnTransid, link, xctl, abend -- in the order it does it
- [ ] **WL-0129** `src/main/java/com/gitgalaxy/modernized/service/Crdtagy3Service.java:45`: port the PROCEDURE DIVISION into this task

**`src/base/cobol_src/CRDTAGY4.cbl`** -- porting ticket [`ai_agent_jobs/CRDTAGY4_port_ticket.md`](ai_agent_jobs/CRDTAGY4_port_ticket.md)

- [ ] **WL-0130** `src/main/java/com/gitgalaxy/modernized/service/Crdtagy4Service.java:33`: implement from the program's business rules
- [ ] **WL-0131** `src/main/java/com/gitgalaxy/modernized/service/Crdtagy4Service.java:36`: build the response
- [ ] **WL-0132** `src/main/java/com/gitgalaxy/modernized/service/Crdtagy4Service.java:39`: port the PROCEDURE DIVISION: read task.hasCommarea() / task.commarea(..) / task.aid() / task.receive(map, ..), and record what the program does through the task -- sendMap, sendText, returnTransid, link, xctl, abend -- in the order it does it
- [ ] **WL-0133** `src/main/java/com/gitgalaxy/modernized/service/Crdtagy4Service.java:45`: port the PROCEDURE DIVISION into this task

**`src/base/cobol_src/CRDTAGY5.cbl`** -- porting ticket [`ai_agent_jobs/CRDTAGY5_port_ticket.md`](ai_agent_jobs/CRDTAGY5_port_ticket.md)

- [ ] **WL-0134** `src/main/java/com/gitgalaxy/modernized/service/Crdtagy5Service.java:33`: implement from the program's business rules
- [ ] **WL-0135** `src/main/java/com/gitgalaxy/modernized/service/Crdtagy5Service.java:36`: build the response
- [ ] **WL-0136** `src/main/java/com/gitgalaxy/modernized/service/Crdtagy5Service.java:39`: port the PROCEDURE DIVISION: read task.hasCommarea() / task.commarea(..) / task.aid() / task.receive(map, ..), and record what the program does through the task -- sendMap, sendText, returnTransid, link, xctl, abend -- in the order it does it
- [ ] **WL-0137** `src/main/java/com/gitgalaxy/modernized/service/Crdtagy5Service.java:45`: port the PROCEDURE DIVISION into this task

**`src/base/cobol_src/CREACC.cbl`** -- porting ticket [`ai_agent_jobs/CREACC_port_ticket.md`](ai_agent_jobs/CREACC_port_ticket.md)

- [ ] **WL-0138** `src/main/java/com/gitgalaxy/modernized/service/CreaccService.java:46`: port the PROCEDURE DIVISION: read task.hasCommarea() / task.commarea(..) / task.aid() / task.receive(map, ..), and record what the program does through the task -- sendMap, sendText, returnTransid, link, xctl, abend -- in the order it does it
- [ ] **WL-0139** `src/main/java/com/gitgalaxy/modernized/service/CreaccService.java:52`: port the PROCEDURE DIVISION into this task

**`src/base/cobol_src/CRECUST.cbl`** -- porting ticket [`ai_agent_jobs/CRECUST_port_ticket.md`](ai_agent_jobs/CRECUST_port_ticket.md)

- [ ] **WL-0140** `src/main/java/com/gitgalaxy/modernized/service/CrecustService.java:52`: port the PROCEDURE DIVISION: read task.hasCommarea() / task.commarea(..) / task.aid() / task.receive(map, ..), and record what the program does through the task -- sendMap, sendText, returnTransid, link, xctl, abend -- in the order it does it
- [ ] **WL-0141** `src/main/java/com/gitgalaxy/modernized/service/CrecustService.java:58`: port the PROCEDURE DIVISION into this task

**`src/base/cobol_src/CUSTCTRL.cbl`** -- porting ticket [`ai_agent_jobs/CUSTCTRL_port_ticket.md`](ai_agent_jobs/CUSTCTRL_port_ticket.md)

- [ ] **WL-0142** `src/main/java/com/gitgalaxy/modernized/service/CustctrlService.java:38`: port the PROCEDURE DIVISION: read task.hasCommarea() / task.commarea(..) / task.aid() / task.receive(map, ..), and record what the program does through the task -- sendMap, sendText, returnTransid, link, xctl, abend -- in the order it does it
- [ ] **WL-0143** `src/main/java/com/gitgalaxy/modernized/service/CustctrlService.java:44`: port the PROCEDURE DIVISION into this task

**`src/base/cobol_src/DBCRFUN.cbl`** -- porting ticket [`ai_agent_jobs/DBCRFUN_port_ticket.md`](ai_agent_jobs/DBCRFUN_port_ticket.md)

- [ ] **WL-0144** `src/main/java/com/gitgalaxy/modernized/service/DbcrfunService.java:37`: port the PROCEDURE DIVISION: read task.hasCommarea() / task.commarea(..) / task.aid() / task.receive(map, ..), and record what the program does through the task -- sendMap, sendText, returnTransid, link, xctl, abend -- in the order it does it
- [ ] **WL-0145** `src/main/java/com/gitgalaxy/modernized/service/DbcrfunService.java:43`: port the PROCEDURE DIVISION into this task
- [ ] **WL-0146** `src/main/java/com/gitgalaxy/modernized/service/DbcrfunService.java:117`: port paragraph ABEND-HANDLING's logic

**`src/base/cobol_src/DELACC.cbl`** -- porting ticket [`ai_agent_jobs/DELACC_port_ticket.md`](ai_agent_jobs/DELACC_port_ticket.md)

- [ ] **WL-0147** `src/main/java/com/gitgalaxy/modernized/service/DelaccService.java:32`: port the PROCEDURE DIVISION: read task.hasCommarea() / task.commarea(..) / task.aid() / task.receive(map, ..), and record what the program does through the task -- sendMap, sendText, returnTransid, link, xctl, abend -- in the order it does it
- [ ] **WL-0148** `src/main/java/com/gitgalaxy/modernized/service/DelaccService.java:38`: port the PROCEDURE DIVISION into this task

**`src/base/cobol_src/DELCUS.cbl`** -- porting ticket [`ai_agent_jobs/DELCUS_port_ticket.md`](ai_agent_jobs/DELCUS_port_ticket.md)

- [ ] **WL-0149** `src/main/java/com/gitgalaxy/modernized/service/DelcusService.java:49`: port the PROCEDURE DIVISION: read task.hasCommarea() / task.commarea(..) / task.aid() / task.receive(map, ..), and record what the program does through the task -- sendMap, sendText, returnTransid, link, xctl, abend -- in the order it does it
- [ ] **WL-0150** `src/main/java/com/gitgalaxy/modernized/service/DelcusService.java:55`: port the PROCEDURE DIVISION into this task

**`src/base/cobol_src/GETCOMPY.cbl`** -- porting ticket [`ai_agent_jobs/GETCOMPY_port_ticket.md`](ai_agent_jobs/GETCOMPY_port_ticket.md)

- [ ] **WL-0151** `src/main/java/com/gitgalaxy/modernized/service/GetcompyService.java:23`: port the PROCEDURE DIVISION: read task.hasCommarea() / task.commarea(..) / task.aid() / task.receive(map, ..), and record what the program does through the task -- sendMap, sendText, returnTransid, link, xctl, abend -- in the order it does it
- [ ] **WL-0152** `src/main/java/com/gitgalaxy/modernized/service/GetcompyService.java:29`: port the PROCEDURE DIVISION into this task

**`src/base/cobol_src/GETSCODE.cbl`** -- porting ticket [`ai_agent_jobs/GETSCODE_port_ticket.md`](ai_agent_jobs/GETSCODE_port_ticket.md)

- [ ] **WL-0153** `src/main/java/com/gitgalaxy/modernized/service/GetscodeService.java:23`: port the PROCEDURE DIVISION: read task.hasCommarea() / task.commarea(..) / task.aid() / task.receive(map, ..), and record what the program does through the task -- sendMap, sendText, returnTransid, link, xctl, abend -- in the order it does it
- [ ] **WL-0154** `src/main/java/com/gitgalaxy/modernized/service/GetscodeService.java:29`: port the PROCEDURE DIVISION into this task

**`src/base/cobol_src/INQACC.cbl`** -- porting ticket [`ai_agent_jobs/INQACC_port_ticket.md`](ai_agent_jobs/INQACC_port_ticket.md)

- [ ] **WL-0155** `src/main/java/com/gitgalaxy/modernized/service/InqaccService.java:34`: port the PROCEDURE DIVISION: read task.hasCommarea() / task.commarea(..) / task.aid() / task.receive(map, ..), and record what the program does through the task -- sendMap, sendText, returnTransid, link, xctl, abend -- in the order it does it
- [ ] **WL-0156** `src/main/java/com/gitgalaxy/modernized/service/InqaccService.java:40`: port the PROCEDURE DIVISION into this task
- [ ] **WL-0157** `src/main/java/com/gitgalaxy/modernized/service/InqaccService.java:142`: port paragraph ABEND-HANDLING's logic

**`src/base/cobol_src/INQACCCU.cbl`** -- porting ticket [`ai_agent_jobs/INQACCCU_port_ticket.md`](ai_agent_jobs/INQACCCU_port_ticket.md)

- [ ] **WL-0158** `src/main/java/com/gitgalaxy/modernized/service/InqacccuService.java:40`: port the PROCEDURE DIVISION: read task.hasCommarea() / task.commarea(..) / task.aid() / task.receive(map, ..), and record what the program does through the task -- sendMap, sendText, returnTransid, link, xctl, abend -- in the order it does it
- [ ] **WL-0159** `src/main/java/com/gitgalaxy/modernized/service/InqacccuService.java:46`: port the PROCEDURE DIVISION into this task
- [ ] **WL-0160** `src/main/java/com/gitgalaxy/modernized/service/InqacccuService.java:160`: port paragraph ABEND-HANDLING's logic

**`src/base/cobol_src/INQCUST.cbl`** -- porting ticket [`ai_agent_jobs/INQCUST_port_ticket.md`](ai_agent_jobs/INQCUST_port_ticket.md)

- [ ] **WL-0161** `src/main/java/com/gitgalaxy/modernized/service/InqcustService.java:46`: port the PROCEDURE DIVISION: read task.hasCommarea() / task.commarea(..) / task.aid() / task.receive(map, ..), and record what the program does through the task -- sendMap, sendText, returnTransid, link, xctl, abend -- in the order it does it
- [ ] **WL-0162** `src/main/java/com/gitgalaxy/modernized/service/InqcustService.java:52`: port the PROCEDURE DIVISION into this task
- [ ] **WL-0163** `src/main/java/com/gitgalaxy/modernized/service/InqcustService.java:123`: port paragraph ABEND-HANDLING's logic

**`src/base/cobol_src/UPDACC.cbl`** -- porting ticket [`ai_agent_jobs/UPDACC_port_ticket.md`](ai_agent_jobs/UPDACC_port_ticket.md)

- [ ] **WL-0164** `src/main/java/com/gitgalaxy/modernized/service/UpdaccService.java:29`: port the PROCEDURE DIVISION: read task.hasCommarea() / task.commarea(..) / task.aid() / task.receive(map, ..), and record what the program does through the task -- sendMap, sendText, returnTransid, link, xctl, abend -- in the order it does it
- [ ] **WL-0165** `src/main/java/com/gitgalaxy/modernized/service/UpdaccService.java:35`: port the PROCEDURE DIVISION into this task

**`src/base/cobol_src/UPDCUST.cbl`** -- porting ticket [`ai_agent_jobs/UPDCUST_port_ticket.md`](ai_agent_jobs/UPDCUST_port_ticket.md)

- [ ] **WL-0166** `src/main/java/com/gitgalaxy/modernized/service/UpdcustService.java:38`: port the PROCEDURE DIVISION: read task.hasCommarea() / task.commarea(..) / task.aid() / task.receive(map, ..), and record what the program does through the task -- sendMap, sendText, returnTransid, link, xctl, abend -- in the order it does it
- [ ] **WL-0167** `src/main/java/com/gitgalaxy/modernized/service/UpdcustService.java:44`: port the PROCEDURE DIVISION into this task

**`src/base/cobol_src/XFRFUN.cbl`** -- porting ticket [`ai_agent_jobs/XFRFUN_port_ticket.md`](ai_agent_jobs/XFRFUN_port_ticket.md)

- [ ] **WL-0168** `src/main/java/com/gitgalaxy/modernized/service/XfrfunService.java:43`: port the PROCEDURE DIVISION: read task.hasCommarea() / task.commarea(..) / task.aid() / task.receive(map, ..), and record what the program does through the task -- sendMap, sendText, returnTransid, link, xctl, abend -- in the order it does it
- [ ] **WL-0169** `src/main/java/com/gitgalaxy/modernized/service/XfrfunService.java:49`: port the PROCEDURE DIVISION into this task
- [ ] **WL-0170** `src/main/java/com/gitgalaxy/modernized/service/XfrfunService.java:279`: port paragraph ABEND-HANDLING's logic

<a id="configuration"></a>
## Target configuration (review)

_Resolution:_ Point the datasource at the target database; the password comes from SPRING_DATASOURCE_PASSWORD at run time, never from a file.

**`(project configuration)`**

- [ ] **WL-0171** `src/main/resources/application.yml:9`: Update these credentials for your target environment

<a id="uncategorised"></a>
## Other TODOs (review)

_Resolution:_ Read the TODO; it has no category yet.

**`etc/install/base/installjcl/CRELIBS.jcl`**

- [ ] **WL-0172** `src/main/java/com/gitgalaxy/modernized/batch/CrelibsJobConfig.java` (`CrelibsJobConfig#IEFBR14`): IEFBR14 is in a job whose step flow is refused: uses INCLUDE MEMBER=CREDB2L, whose statements are not applied to the forged job -- not run
  - fact: `etc/install/base/installjcl/CRELIBS.jcl:8`, JCL job flow (open (7 public / 0 private estates))
- [ ] **WL-0173** `src/main/java/com/gitgalaxy/modernized/batch/CrelibsJobConfig.java` (`CrelibsJobConfig#STEP10#2`): STEP10 is in a job whose step flow is refused: uses INCLUDE MEMBER=CREDB2L, whose statements are not applied to the forged job -- not run
  - fact: `etc/install/base/installjcl/CRELIBS.jcl:12`, JCL job flow (open (7 public / 0 private estates))
- [ ] **WL-0174** `src/main/java/com/gitgalaxy/modernized/batch/CrelibsJobConfig.java` (`CrelibsJobConfig#STEP10#3`): STEP10 is in a job whose step flow is refused: uses INCLUDE MEMBER=CREDB2L, whose statements are not applied to the forged job -- not run
  - fact: `etc/install/base/installjcl/CRELIBS.jcl:13`, JCL job flow (open (7 public / 0 private estates))
- [ ] **WL-0175** `src/main/java/com/gitgalaxy/modernized/batch/CrelibsJobConfig.java` (`CrelibsJobConfig#STEP10#4`): STEP10 is in a job whose step flow is refused: uses INCLUDE MEMBER=CREDB2L, whose statements are not applied to the forged job -- not run
  - fact: `etc/install/base/installjcl/CRELIBS.jcl:14`, JCL job flow (open (7 public / 0 private estates))
- [ ] **WL-0176** `src/main/java/com/gitgalaxy/modernized/batch/CrelibsJobConfig.java` (`CrelibsJobConfig#STEP10#5`): STEP10 is in a job whose step flow is refused: uses INCLUDE MEMBER=CREDB2L, whose statements are not applied to the forged job -- not run
  - fact: `etc/install/base/installjcl/CRELIBS.jcl:17`, JCL job flow (open (7 public / 0 private estates))
