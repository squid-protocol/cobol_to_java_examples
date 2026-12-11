# Deterministic translation survey

Every COBOL program of each corpus translated onto its generated service and compiled against the built estate. Translation only: a port is proven by its equivalence case (tests/tools/det_port.py).

| corpus | programs | translated whole | with holes | refused | statements | translated | compiles |
|---|---|---|---|---|---|---|---|
| aws-mainframe-modernization-carddemo | 44 | 42 | 2 | 0 | 10,193 | 10,183 (99.9%) | 44 |
| cics-async-api-credit-card-application-example | 10 | 10 | 0 | 0 | 144 | 144 (100.0%) | 10 |
| cics-banking-sample-application-cbsa | 31 | 31 | 0 | 0 | 6,562 | 6,562 (100.0%) | 31 |
| cics-genapp | 31 | 31 | 0 | 0 | 2,340 | 2,340 (100.0%) | 31 |
| dbb-mortgage-application | 6 | 5 | 1 | 0 | 263 | 256 (97.3%) | 5 |
| example-health-apis | 29 | 28 | 0 | 1 | 1,570 | 1,570 (100.0%) | 28 |
| zecs | 7 | 7 | 0 | 0 | 1,504 | 1,504 (100.0%) | 7 |
| zopeneditor-sample | 2 | 1 | 1 | 0 | 219 | 207 (94.5%) | 2 |
| **all** | **160** | **155** | **4** | **1** | **22,795** | **22,766 (99.9%)** | **158** |

## Listings and duplicates (not counted as programs)

| files | why |
|---|---|
| 3 | duplicate PROGRAM-ID (near copy of another program in the estate) |

## Holes by reason

| statements | reason |
|---|---|
| 6 | HOLE WRITE AFTER without ADVANCING |
| 5 | WRITE <name>: <name> is not defined in a record of file <name> (IBM: a key item is in the  |
| 2 | OPEN <name>: <name> is not defined in a record of file <name> (IBM: a key item is in the f |
| 2 | CLOSE <name>: <name> is not defined in a record of file <name> (IBM: a key item is in the  |
| 2 | WRITE <name>: variable-length records without RECORD VARYING ... DEPENDING ON |
| 1 | READ <name>: <name> is not defined in a record of file <name> (IBM: a key item is in the f |
| 1 | EXEC EXEC CICS: EXEC CICS SOAPFAULT CREATE not modelled (web services (SOAP / WS-Addressin |
| 1 | CALL EPSCSMRI: no service of its own, its translation is refused: epscsmrd.cbl:1266: the P |
| 1 | CALL EPSCSMRO: no service of its own, its translation is refused: LE recovery point: SERVI |
| 1 | HOLE SET TO ENTRY: procedure / function pointers are not modelled |
| 1 | <name> ADDRESS OF <name>: not an item of <name> or LINKAGE (not modelled) |
| 1 | CALL CEEHDLR: registering an LE user condition handler is not modelled (the procedure poin |
| 1 | CALL CEEHDLU: unregistering an LE user condition handler is not modelled (the registration |
| 1 | CALL SAM2: no program of that name with a CALL entry in the estate |
| 1 | OPEN <name>: variable-length records without RECORD VARYING ... DEPENDING ON |
| 1 | READ <name>: variable-length records without RECORD VARYING ... DEPENDING ON |
| 1 | CLOSE <name>: variable-length records without RECORD VARYING ... DEPENDING ON |

## Programs not translated at all

| programs | why |
|---|---|
| 1 | CopyNotFound: <path> COPY LGCMAREA found in none of ['<path> '<path> |
