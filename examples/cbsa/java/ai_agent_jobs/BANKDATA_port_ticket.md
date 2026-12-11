# PORT-BANKDATA: port BANKDATA (cobol, `src/base/cobol_src/BANKDATA.cbl`, 1464 lines)

**Port order 7 of 31** -- 1 program(s) and job(s) call it, blast radius 2.832 ([port_order.md](port_order.md)).

Fill `src/main/java/com/gitgalaxy/modernized/service/BankdataService.java` (BankdataService); return it as `port/service/BankdataService.java`.

## Methods to port

- `public int runBatch(List<Dd> dds, String parm)`

The proof runs the port through `public int runBatch(List<Dd> dds, String parm)` only.

Leave as generated (no proof runs them; port nothing into them):

- `public void commitPointL581()`
- `public void commitPointL706()`
- `public void commitPointL1375()`

## Target configuration

```json
{
  "culture": {
    "currency": "auto",
    "db2_date_format": "iso",
    "decimal_point": "auto",
    "display_locale": "ROOT",
    "format_locale": "ROOT",
    "key_collation": "ebcdic",
    "overflow": "cobol",
    "rounding": "cobol",
    "zone": "UTC"
  },
  "data": {
    "bidi_layout": "auto",
    "code_page": "cp037",
    "dbcs_code_page": null,
    "record_charset": "latin-1"
  },
  "database": "postgresql",
  "integration": {
    "messaging": "in-memory",
    "remote_calls": "http"
  },
  "java": {
    "build_tool": "maven",
    "data_classes": "lombok",
    "dto_style": "class",
    "version": 17
  },
  "package": "com.gitgalaxy.modernized",
  "spring_boot": {
    "version": "3.2.4"
  },
  "ui": {
    "flavour": "none"
  }
}
```

## Porting rules

1. Deliver the whole port: every paragraph the ported method reaches, every screen field it sets, every file it reads. A partial port or a sketch is not proven: the equivalence harness compares every output.
2. Port the PROCEDURE DIVISION into the service's methods, paragraph by paragraph; name the paragraph each block ports in a comment, so the port can be reviewed against the source.
3. Keep COBOL's storage semantics: COMPUTE / ADD / SUBTRACT / MULTIPLY / DIVIDE without ROUNDED truncate decimals; a result too long for its PICTURE loses its high-order digits (ON SIZE ERROR aside); MOVE to a numeric field aligns on the decimal point and truncates both ends; MOVE to alphanumeric pads with spaces or truncates on the right. Use BigDecimal with RoundingMode.DOWN, never double, for PIC 9 / COMP-3 data.
4. ROUNDED (#3825) rounds half AWAY from zero: setScale(scale, RoundingMode.HALF_UP) -- 2.5 -> 3, -2.5 -> -3. Never HALF_EVEN (banker's rounding) and never Math.round (-2.5 -> -2). ROUNDED MODE maps one to one: NEAREST-EVEN HALF_EVEN, AWAY-FROM-ZERO UP, NEAREST-TOWARD-ZERO HALF_DOWN, TOWARD-GREATER CEILING, TOWARD-LESSER FLOOR, TRUNCATION DOWN. The ticket's `rounding` list names every rounding or SIZE ERROR statement with the RoundingMode of each target. Round the final result only: compute intermediates exactly (IBM's ARITH intermediates carry 18 or 31 digits; the equivalence harness is the oracle when a result differs).
5. Keep the program's behaviour, including what looks like a defect (an unreachable branch, a field never reset): the port is proven by comparing its outputs with the original's. Document each such spot with a comment naming the defect and the one-line fix; fixing it is a business decision, not a translation.
6. Use the generated code as it is: entities and their fromRecord / toRecord codecs, repositories, DTOs, the batch runtime (DatasetResolver, Dd), the other services. Do not edit generated files other than this service; do not invent calls, files, queues or tables the facts do not name.
7. An abend is `throw CobolAbend.user(abcode, why)` (the generated batch runtime; CALL 'CEE3ABD' USING ABCODE: the step ends ABEND Unnnn) -- never another exception; the step's RETURN-CODE is runBatch's return value.
8. A DISPLAY is `Sysout.display(...)` (DISPLAY ... WITH NO ADVANCING: `Sysout.displayNoAdvancing`), never a log line: SYSOUT is compared line by line with the COBOL's. Its text is exactly what IBM COBOL writes, the operands concatenated: a literal as written; an alphanumeric or group item as all its bytes, trailing spaces included (a group's numeric fields as stored: zoned digits, the sign overpunched); a numeric item -- DISPLAY, COMP or COMP-3, not edited, no SIGN SEPARATE -- as `Sysout.number(value, digits, scale, signed)`: its PICTURE digits zero-padded, no decimal point, the sign overpunched in the last digit when signed (PIC S9(3) holding -12 is `01K`); an edited item as its edited text.
9. Every file I/O statement of a batch program (OPEN, CLOSE, READ, READ NEXT, WRITE, REWRITE, DELETE, START) is ONE call to the generated CobolFiles, per file (its DD name), in the order the program runs them. open(dd) / open(dd, path, input) / close(dd[, action]) / write / rewrite / delete(dd, action) / start(dd, found) return the status String; read(dd, supplier) ("00" or "23") and readNext(dd, iterator) ("00" or "10") return a CobolFiles.Read<T> -- status() and record(), null unless found. Take the program's FILE STATUS logic -- IF <status> = '00', AT END, INVALID KEY, its error paragraphs -- from the status returned, exactly as the program does; never skip a statement the program runs (a read-ahead, a CLOSE) or add one it does not. The equivalence harness injects file faults through CobolFiles and through GnuCOBOL at the same statement, and proves the error paths too. A keyed (VSAM KSDS) file keeps its mainframe semantics: WRITE is writeKeyed(dd, () -> repo.existsById(key), () -> repo.save(r)) -- "22" when the key is on file, never save() over it -- and REWRITE is rewriteKeyed(dd, exists, save) ("23" when it is not). A record the program READs INTO its working storage is the program's own copy: keep Entity.fromRecord(read.toRecord(cs), cs), never the repository's managed entity, so a change that is not REWRITten is never saved; and a READ that fails without INVALID KEY / AT END leaves the previous record in place, as the program's storage does.
10. A sequential dataset is fixed-length records (RECFM=FB): write each record's toRecord(...) bytes back to back, with no line separators, to the file DatasetResolver.path(dd) names; read it the same way.
11. Decode and encode a numeric field held in record bytes or a text column (zoned with an overpunched sign, COMP-3, COMP) only through the generated CobolRecords (zoned / packed / binary and their put methods) or the entity codecs, never a hand-written decoder.
12. Record bytes -- every dataset, file and COMMAREA the program reads or writes -- are in the code page CobolRecords.charset() returns: the migration's declared data.record_charset, a deployment fact. Pass it wherever a record codec, CobolRecords method or String takes a Charset; never Charset.forName, StandardCharsets or a guessed EBCDIC page for record data (#4060).
13. Read a number from text (a screen field, FUNCTION NUMVAL, a PARM) only through CobolRecords.numval(text, decimalPoint), with ',' when the program codes DECIMAL-POINT IS COMMA; never Integer.parseInt or new BigDecimal(String), which accept Arabic-Indic, Devanagari and full-width digits that COBOL rejects (#3831).
14. Format a numeric-edited field (a display string mapped from a number, often for a screen or print line) only through CobolEdit.format(pic, value, decimalComma, currency), which honours the COBOL picture (Z, 9, ., ,, -, +, CR/DB, $/currency, B, 0, /, and floating $ / + / - strings) as the mainframe does; pass the CURRENCY SIGN string (e.g. 'INR ') as currency, and it replaces the PICTURE SYMBOL (#3933).
15. Format and case-map with Locale.ROOT (String.format(Locale.ROOT, ...), toUpperCase(Locale.ROOT)): the default locale prints other digits (Arabic, Devanagari) and maps case differently (Turkish).
16. Order and compare VSAM / DB2 keys by the source code page's bytes, as the mainframe does (lower case before upper, letters before digits): browse through the generated sort-key finders, and sort in Java with CobolRecords.sortKey(key, codePage), never by String.compareTo or the database's default collation (#3822).
17. Compare alphanumeric operands (PIC X / A items, group items, alphanumeric literals and figurative constants) in IF, EVALUATE, PERFORM UNTIL and SEARCH WHEN only through the generated CobolCompare (compare, eq, gt, ge, lt, le), never String.compareTo or equals: it compares the code page's bytes as the mainframe does -- lower case before upper, letters before digits, so IF CUST-ID > 'A' is true for '1001' -- and pads the shorter operand with spaces ('AB' = 'AB  '). HIGH-VALUES / LOW-VALUES are CobolCompare.highValues(n) / lowValues(n). A numeric comparison stays BigDecimal.compareTo. A program that declares PROGRAM COLLATING SEQUENCE compares by that alphabet instead: flag it in a TODO (#3986).
18. A CICS program is ported into runTask(CicsTask task), one task per call (#3754): EIBCALEN = 0 is !task.hasCommarea(), EIBCALEN is task.eibcalen() (#4009: null = the whole record), DFHCOMMAREA is task.commarea(<its DTO>.class), EIBAID is task.aid() (ENTER, CLEAR, PF1-PF24, PA1-PA3), EIBTRMID is task.termid(), EIBTIME / EIBDATE / ASKTIME are task.now() (the task's dispatch time on the region's virtual clock, #3989), RECEIVE MAP is task.receive(map, mapset, <its screen>.class) (empty = MAPFAIL), SEND MAP is task.sendMap(map, mapset, screen, subfields, options...) (#4001: the screen holds each <f>O; CicsTask.MapSubfields each <f>A / <f>C / <f>H as its EBCDIC byte and <f>L = -1 for the cursor), SEND TEXT / SEND is task.sendText(from, length, options...), RETURN TRANSID COMMAREA LENGTH is task.returnTransid(transid, commarea, length), XCTL is task.xctl, LINK is task.link, ABEND is task.abend -- in the order the program does them, and the task ends at RETURN / XCTL / ABEND. A file READ is task.read(file, () -> <the service's generated read method>): its resp() is NORMAL (0), NOTFND (13) when the read finds nothing, or a condition the equivalence harness injects (NOTOPEN, IOERR, DISABLED, ...), and its resp2(); port every arm of the program's RESP handling (EVALUATE WS-RESP-CD ... WHEN OTHER) from it (#4023 follow-up). READ ... UPDATE is task.readForUpdate(file, lookup) (it holds the record for a REWRITE); WRITE FILE RIDFLD FROM is task.write(file, <whether the key is already in the file>, () -> <save the new record>): DUPREC (14) when it is; REWRITE FILE FROM is task.rewrite(file, () -> <save the changed record>): INVREQ (16) without a held record; each returns the RESP, and the injected conditions apply as for a READ. SYNCPOINT is task.syncpoint() and SYNCPOINT ROLLBACK task.rollback(), which undoes the task's file changes: save every change through these calls only -- what each file holds after the task is compared with the COBOL's. DELETE FILE RIDFLD is task.delete(file, <whether the key is there>, () -> <delete it>) (NOTFND 13 when not); DELETE FILE without RIDFLD is task.deleteHeld(file, () -> <delete the held record>). A browse: STARTBR is task.startbr(file, <RIDFLD as text>, <EQUAL given>, () -> <the file's keys, in key order, as a NavigableSet<String>>) (NOTFND 13 when no key qualifies); READNEXT / READPREV are task.readnext(file, <RIDFLD as text>) / task.readprev(file, ...), whose Browsed holds the RESP (ENDFILE 20 past either end) and the key read -- set RIDFLD to it and look the record up by it; ENDBR is task.endbr(file). The task keeps the browse's position and CICS's repositioning rules (a READPREV right after a READNEXT reads the same record again): pass RIDFLD exactly as the program holds it. ASKTIME ABSTIME is task.asktime(); FORMATTIME is CicsTask.formatDate(abstime, "YYYYMMDD" (or the form given), <DATESEP>) and CicsTask.formatTime(abstime, <TIMESEP>). ASSIGN APPLID / SYSID are task.assignApplid() / task.assignSysid() (the region's identity: never a literal). WRITEQ TD QUEUE FROM is task.writeqTd(queue, <the record as text, its full LENGTH>), which returns the RESP (QIDERR 44 for a queue the CSD does not define). INQUIRE PROGRAM(p) is task.inquireProgram(p): its RESP (NORMAL 0, PGMIDERR 27). A screen field shows what the symbolic map's O field would hold: text as moved, an edited PICTURE formatted as COBOL formats it. A COMMAREA is the generated DTO of its record; an area no generated DTO describes (a plain PIC X(n) item) is passed as a String of its n characters, or a byte[] of its EBCDIC bytes (#3989); the COMMAREA of an EXEC CICS LINK to a program with a generated DTO is that DTO (the LINK rule below, #10645).
19. CICS condition and abend handling (#3989): HANDLE CONDITION, IGNORE CONDITION, HANDLE AID and RESP are the program's own control flow -- port each transfer to its label as Java control flow. HANDLE ABEND LABEL is task.handleAbend(label) (CANCEL, RESET: handleAbendCancel / handleAbendReset), and PUSH / POP HANDLE are task.pushHandle() / popHandle() besides saving and restoring the program's own handler state. EXEC CICS ABEND is task.abend(abcode) and a condition that takes CICS's default action is task.abendOnCondition(condition): CicsTask searches the active abend exits from this program's level upward, as CICS does, records the ABEND, and returns the label to continue at when this program's own exit took it -- or null, and the program must then return from runTask at once. After task.link(...) returns, task.abendExit() is the label of this program's exit when an abend in a program below reached it (continue there), and task.ended() is true when the task was terminated (stop). Never throw an exception to model a CICS transfer: the services are @Transactional, so an exception out of one marks the whole task rollback-only.
20. Dates and times only through java.time -- LocalDate, LocalDateTime, LocalTime and DateTimeFormatter with Locale.ROOT, in the ISO chronology -- never Calendar.getInstance(), new GregorianCalendar(), SimpleDateFormat or WeekFields.of(Locale.getDefault()): a th_TH default locale gives Buddhist-era years (2569), ja_JP_JP the Japanese imperial calendar, and US week fields start on Sunday. FUNCTION DAY-OF-WEEK and ACCEPT ... FROM DAY-OF-WEEK are Monday = 1 ... Sunday = 7, which is DayOfWeek.getValue() (#3833).
21. Read the time only from the generated batch runtime's MainframeClock (now() for local, currentDate() for FUNCTION CURRENT-DATE) -- in a CICS task, from task.now() -- never from the system clock directly or ZoneId.systemDefault(): it is how a run is pinned to be compared with the original.
22. A DB2 DATE / TIME / TIMESTAMP fetched into, or bound from, a character host variable (a DCLGEN DATE is PIC X(10)) is in the DB2 subsystem's format, the target config's culture.db2_date_format -- eur 26.09.2026 and 14.30.05, usa 09/26/2026 and 02:30 PM, iso 2026-09-26 and 14.30.05, jis 2026-09-26 and 14:30:05 -- and a TIMESTAMP is 2026-09-26-14.30.05.000000: convert only through the generated Db2Dates (date / time / timestamp, parseDate / parseTime / parseTimestamp), never LocalDate.toString() or LocalDate.parse (#3828).
23. FUNCTION INTEGER-OF-DATE / INTEGER-OF-DAY count days from day 1 = 1601-01-01 under INTDATE(ANSI), the default, but from day 1 = 1582-10-15 under INTDATE(LILIAN) (the same date is 6653 higher); DATE-OF-INTEGER / DAY-OF-INTEGER invert the same count. Port as ChronoUnit.DAYS.between(dayZero, date) with dayZero 1600-12-31 (ANSI) or 1582-10-14 (LILIAN). The ticket's compiler_options are the program's CBL / PROCESS cards; options given by the compile step's PARM or the installation defaults are not seen there (#3828).
24. A fact whose field testing is not 'field-tested' is verified on reference estates but still being field-tested: where the source contradicts it, follow the source and say so in the port's notes.
25. The proof calls one method per program: runTask(CicsTask) for a CICS program, handleCall(...) for a CALLed one, runBatch(dds, parm) for a batch one -- the ticket's methods to port. Port all of the program's behaviour into that method and the private helpers it calls. Port nothing into the other generated methods -- execute<Program>, handleTransaction, handleLink, handleChannel, onAbendL<n>, onCondition<C>L<n>, dispatch<X>L<n>, submit<Map> / render<Map>, xctl<P> / link<P>, the generated readqTs / writeqTs / read / browse helpers -- even where their TODO asks: leave each body as generated and keep no second entry point. Code the proof never runs is not proven, and the porting loop lists every method the proof cannot reach that the port changed (#4255).
26. Before EVERY embedded SQL statement of this program -- each EXEC SQL, cursor OPEN / FETCH / CLOSE and COMMIT / ROLLBACK included -- call Db2Faults.at("BANKDATA", line) (com.gitgalaxy.modernized.repository.db2.Db2Faults), with line the EXEC SQL's own line in its listing (a statement in a copybook: the copybook's line). A non-null Fault means the statement does not run: set SQLCODE and SQLSTATE from it (and SQLERRMC / SQLERRML from token, SQLERRD(3) from sqlerrd3, where the program reads them) and change nothing else -- no row read or written, no host variable moved. The proof injects the same faults into the original program; a port that skips the call cannot be proven on them (#10482).

## Alphanumeric relation conditions

| line | context | condition | operands | call |
|---:|---|---|---|---|
| 450 | IF | `CUSTOMER-VSAM-STATUS <> '00'` | group / alphanumeric | `!CobolCompare.eq(CUSTOMER-VSAM-STATUS, '00')` |
| 564 | IF | `CUSTOMER-VSAM-STATUS <> '00'` | group / alphanumeric | `!CobolCompare.eq(CUSTOMER-VSAM-STATUS, '00')` |
| 595 | IF | `CUSTOMER-VSAM-STATUS <> '00'` | group / alphanumeric | `!CobolCompare.eq(CUSTOMER-VSAM-STATUS, '00')` |
| 625 | IF | `SQLCODE <> ZERO` | unknown / zero | operand class unresolved: check by hand |
| 654 | IF | `SQLCODE <> ZERO` | unknown / zero | operand class unresolved: check by hand |
| 730 | PERFORM UNTIL | `OPENED-DATE-VALID = 'Y'` | alphanumeric / alphanumeric | `CobolCompare.eq(OPENED-DATE-VALID, 'Y')` |
| 797 | IF | `HV-ACCOUNT-TYPE OF HOST-ACCOUNT-ROW = 'LOAN    '` | alphanumeric / alphanumeric | `CobolCompare.eq(HV-ACCOUNT-TYPE OF HOST-ACCOUNT-ROW, 'LOAN    ')` |
| 798 | IF | `HV-ACCOUNT-TYPE OF HOST-ACCOUNT-ROW = 'MORTGAGE'` | alphanumeric / alphanumeric | `CobolCompare.eq(HV-ACCOUNT-TYPE OF HOST-ACCOUNT-ROW, 'MORTGAGE')` |
| 841 | IF | `SQLCODE <> 0` | unknown / numeric | operand class unresolved: check by hand |
| 844 | EVALUATE WHEN | `SQLERRD(3) = 13172878` | unknown / numeric | operand class unresolved: check by hand |
| 846 | EVALUATE WHEN | `SQLERRD(3) = 13172872` | unknown / numeric | operand class unresolved: check by hand |
| 912 | IF | `HV-ACCOUNT-OPENED-YEAR > CUSTOMER-BIRTH-YEAR` | alphanumeric / numeric | `CobolCompare.gt(HV-ACCOUNT-OPENED-YEAR, CUSTOMER-BIRTH-YEAR)` |
| 1205 | IF | `SQLCODE <> +100` | unknown / numeric | operand class unresolved: check by hand |
| 1206 | IF | `SQLCODE <> 0` | unknown / numeric | operand class unresolved: check by hand |
| 1209 | IF | `SQLCODE < 0` | unknown / numeric | operand class unresolved: check by hand |
| 1215 | EVALUATE WHEN | `SQLERRD(3) = 13172878` | unknown / numeric | operand class unresolved: check by hand |
| 1217 | EVALUATE WHEN | `SQLERRD(3) = 13172872` | unknown / numeric | operand class unresolved: check by hand |
| 1271 | IF | `SQLCODE <> +100` | unknown / numeric | operand class unresolved: check by hand |
| 1272 | IF | `SQLCODE <> 0` | unknown / numeric | operand class unresolved: check by hand |
| 1275 | IF | `SQLCODE < 0` | unknown / numeric | operand class unresolved: check by hand |
| 1281 | EVALUATE WHEN | `SQLERRD(3) = 13172878` | unknown / numeric | operand class unresolved: check by hand |
| 1283 | EVALUATE WHEN | `SQLERRD(3) = 13172872` | unknown / numeric | operand class unresolved: check by hand |
| 1337 | IF | `SQLCODE <> +100` | unknown / numeric | operand class unresolved: check by hand |
| 1338 | IF | `SQLCODE <> 0` | unknown / numeric | operand class unresolved: check by hand |
| 1341 | IF | `SQLCODE < 0` | unknown / numeric | operand class unresolved: check by hand |
| 1347 | EVALUATE WHEN | `SQLERRD(3) = 13172878` | unknown / numeric | operand class unresolved: check by hand |
| 1349 | EVALUATE WHEN | `SQLERRD(3) = 13172872` | unknown / numeric | operand class unresolved: check by hand |

## Compiler options (CBL / PROCESS cards)

| line | option | as written |
|---:|---|---|
| 1 | SQL | `SQL` |

## Worklist items for this program

- **WL-0090** (transaction-split) `src/main/java/com/gitgalaxy/modernized/service/BankdataService.java:49`: split the transaction here
- **WL-0091** (transaction-split) `src/main/java/com/gitgalaxy/modernized/service/BankdataService.java:59`: split the transaction here
- **WL-0092** (transaction-split) `src/main/java/com/gitgalaxy/modernized/service/BankdataService.java:69`: split the transaction here
- **WL-0097** (business-logic) `src/main/java/com/gitgalaxy/modernized/service/BankdataService.java:76`: port the PROCEDURE DIVISION main line; return its RETURN-CODE

## Generated code it builds on

- `com.gitgalaxy.modernized.batch.Dd`
- `com.gitgalaxy.modernized.entity.vsam.OutputData`
- `com.gitgalaxy.modernized.entity.vsam.OutputDataKey`
- `com.gitgalaxy.modernized.repository.db2.AccountRepository`
- `com.gitgalaxy.modernized.repository.db2.ControlRepository`
- `com.gitgalaxy.modernized.repository.db2.Db2Faults`
- `com.gitgalaxy.modernized.repository.vsam.OutputDataRepository`

## Verified facts

- **call_contracts** (open): 2 facts
- **calls** (open): 2 facts
- **dataset_lineage** (open): 1 facts
- **datasets** (open): 1 facts
- **entry_points** (open): 1 facts
- **file_control** (open): 1 facts
- **interface** (field-tested): 6 facts
- **sql_statements** (open): 9 facts
- **sql_table_access** (open): 2 facts
- **units_of_work** (field-tested): 3 facts
- **unresolved_calls** (open): 2 facts
- **uow_handlers** (field-tested): 3 facts
- **vsam_files** (open): 1 facts

## Paragraphs

| paragraph | line | lines |
|---|---:|---:|
| PREMIERE | 369 | 1 |
| A010 | 370 | 304 |
| A999 | 675 | 2 |
| PROGRAM-DONE | 681 | 1 |
| PD010 | 682 | 3 |
| PD999 | 685 | 2 |
| DEFINE-ACC | 691 | 1 |
| DA010 | 692 | 17 |
| DA999 | 710 | 2 |
| POPULATE-ACC | 716 | 1 |
| PA010 | 717 | 156 |
| PA999 | 874 | 2 |
| GENERATE-OPENED-DATE | 880 | 1 |
| GOD010 | 881 | 42 |
| GOD999 | 923 | 2 |
| INITIALISE-ARRAYS | 930 | 1 |
| IA010 | 931 | 244 |
| IA999 | 1177 | 2 |
| DELETE-DB2-ROWS | 1183 | 1 |
| DBR010 | 1184 | 194 |
| DBR999 | 1380 | 2 |
| GET-TODAYS-DATE | 1392 | 1 |
| GTD010 | 1393 | 9 |
| GTD999 | 1403 | 2 |
| CALC-DAY-OF-WEEK | 1406 | 1 |
| CDW010 | 1407 | 27 |
| CDW999 | 1438 | 2 |
| TIMESTAMP | 1441 | 23 |

## Deliverable

One complete Java file for src/main/java/com/gitgalaxy/modernized/service/BankdataService.java: the same package, class name and public method signatures, with runBatch ported -- what the proof runs -- and helper methods it calls added; every other generated method left as generated (#4255).

The port is laid over the generated project as an overlay and proven by the equivalence harness (tests/tools/equivalence.py in GitGalaxy): the original runs under GnuCOBOL, the port on the same inputs, and every output record is compared field by field; a person approves the port with that report in hand.

## Source listings (numbered, columns 1-72)

- `src/base/cobol_src/BANKDATA.cbl`: [sources/src/base/cobol_src/BANKDATA.cbl.lst](sources/src/base/cobol_src/BANKDATA.cbl.lst)
- `src/base/cobol_copy/ACCDB2.cpy`: [sources/src/base/cobol_copy/ACCDB2.cpy.lst](sources/src/base/cobol_copy/ACCDB2.cpy.lst)
- `src/base/cobol_copy/ACCTCTRL.cpy`: [sources/src/base/cobol_copy/ACCTCTRL.cpy.lst](sources/src/base/cobol_copy/ACCTCTRL.cpy.lst)
- `src/base/cobol_copy/CONTDB2.cpy`: [sources/src/base/cobol_copy/CONTDB2.cpy.lst](sources/src/base/cobol_copy/CONTDB2.cpy.lst)
- `src/base/cobol_copy/CUSTCTRL.cpy`: [sources/src/base/cobol_copy/CUSTCTRL.cpy.lst](sources/src/base/cobol_copy/CUSTCTRL.cpy.lst)
- `src/base/cobol_copy/CUSTOMER.cpy`: [sources/src/base/cobol_copy/CUSTOMER.cpy.lst](sources/src/base/cobol_copy/CUSTOMER.cpy.lst)
- `src/base/cobol_copy/SORTCODE.cpy`: [sources/src/base/cobol_copy/SORTCODE.cpy.lst](sources/src/base/cobol_copy/SORTCODE.cpy.lst)
