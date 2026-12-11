# PORT-COTRTLIC: port COTRTLIC (cobol, `app/app-transaction-type-db2/cbl/COTRTLIC.cbl`, 2099 lines)

**Port order 24 of 44** -- 1 program(s) and job(s) call it, blast radius 4.484 ([port_order.md](port_order.md)).

Fill `src/main/java/com/gitgalaxy/modernized/service/CotrtlicService.java` (CotrtlicService); return it as `port/service/CotrtlicService.java`.

## Methods to port

- `public void runTask(CicsTask task)`

The proof runs the port through `public void runTask(CicsTask task)` only.

Leave as generated (no proof runs them; port nothing into them):

- `public void commitPointL616()`
- `public void commitPointL1856()`
- `public void commitPointL1909()`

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
26. Before EVERY embedded SQL statement of this program -- each EXEC SQL, cursor OPEN / FETCH / CLOSE and COMMIT / ROLLBACK included -- call Db2Faults.at("COTRTLIC", line) (com.gitgalaxy.modernized.repository.db2.Db2Faults), with line the EXEC SQL's own line in its listing (a statement in a copybook: the copybook's line). A non-null Fault means the statement does not run: set SQLCODE and SQLSTATE from it (and SQLERRMC / SQLERRML from token, SQLERRD(3) from sqlerrd3, where the program reads them) and change nothing else -- no row read or written, no host variable moved. The proof injects the same faults into the original program; a port that skips the call cannot be proven on them (#10482).

## Alphanumeric relation conditions

| line | context | condition | operands | call |
|---:|---|---|---|---|
| 515 | IF | `EIBCALEN = 0` | unknown / numeric | operand class unresolved: check by hand |
| 545 | IF | `CDEMO-FROM-PROGRAM <> LIT-THISPGM ) OR(CCARD-AID-PFK03ANDCDEMO-FROM-TRANIDEQUALLIT-ADDTTRANID)` | alphanumeric / alphanumeric | `!CobolCompare.eq(CDEMO-FROM-PROGRAM, LIT-THISPGM ) OR(CCARD-AID-PFK03ANDCDEMO-FROM-TRANIDEQUALLIT-ADDTTRANID))` |
| 561 | IF | `EIBCALEN > 0` | unknown / numeric | operand class unresolved: check by hand |
| 562 | IF | `CDEMO-FROM-PROGRAM = LIT-THISPGM` | alphanumeric / alphanumeric | `CobolCompare.eq(CDEMO-FROM-PROGRAM, LIT-THISPGM)` |
| 592 | IF | `CDEMO-FROM-TRANID = LOW-VALUES` | alphanumeric / figurative | `CobolCompare.eq(CDEMO-FROM-TRANID, LOW-VALUES)` |
| 593 | IF | `CDEMO-FROM-TRANID = SPACES` | alphanumeric / figurative | `CobolCompare.eq(CDEMO-FROM-TRANID, SPACES)` |
| 594 | IF | `CDEMO-FROM-TRANID = LIT-THISTRANID` | alphanumeric / alphanumeric | `CobolCompare.eq(CDEMO-FROM-TRANID, LIT-THISTRANID)` |
| 600 | IF | `CDEMO-FROM-PROGRAM = LOW-VALUES` | alphanumeric / figurative | `CobolCompare.eq(CDEMO-FROM-PROGRAM, LOW-VALUES)` |
| 601 | IF | `CDEMO-FROM-PROGRAM = SPACES` | alphanumeric / figurative | `CobolCompare.eq(CDEMO-FROM-PROGRAM, SPACES)` |
| 602 | IF | `CDEMO-FROM-PROGRAM = LIT-THISPGM` | alphanumeric / alphanumeric | `CobolCompare.eq(CDEMO-FROM-PROGRAM, LIT-THISPGM)` |
| 631 | IF | `CDEMO-FROM-PROGRAM = LIT-THISPGM` | alphanumeric / alphanumeric | `CobolCompare.eq(CDEMO-FROM-PROGRAM, LIT-THISPGM)` |
| 740 | EVALUATE WHEN | `CDEMO-FROM-PROGRAM <> LIT-THISPGM 074100` | alphanumeric / alphanumeric | `!CobolCompare.eq(CDEMO-FROM-PROGRAM, LIT-THISPGM 074100)` |
| 796 | EVALUATE WHEN | `CDEMO-FROM-PROGRAM = LIT-THISPGM` | alphanumeric / alphanumeric | `CobolCompare.eq(CDEMO-FROM-PROGRAM, LIT-THISPGM)` |
| 812 | EVALUATE WHEN | `CDEMO-FROM-PROGRAM = LIT-THISPGM 081300` | alphanumeric / alphanumeric | `CobolCompare.eq(CDEMO-FROM-PROGRAM, LIT-THISPGM 081300)` |
| 840 | EVALUATE WHEN | `CDEMO-FROM-PROGRAM = LIT-THISPGM` | alphanumeric / alphanumeric | `CobolCompare.eq(CDEMO-FROM-PROGRAM, LIT-THISPGM)` |
| 856 | EVALUATE WHEN | `CDEMO-FROM-PROGRAM = LIT-THISPGM 085700` | alphanumeric / alphanumeric | `CobolCompare.eq(CDEMO-FROM-PROGRAM, LIT-THISPGM 085700)` |
| 945 | IF | `TRTYPDI(I) = LIT-ASTERISK` | alphanumeric / alphanumeric | `CobolCompare.eq(TRTYPDI(I), LIT-ASTERISK)` |
| 946 | IF | `TRTYPDI(I) = SPACES` | alphanumeric / figurative | `CobolCompare.eq(TRTYPDI(I), SPACES)` |
| 1042 | IF | `I-SELECTED = WS-CA-ROW-SELECTED` | numeric / unknown | operand class unresolved: check by hand |
| 1064 | IF | `FUNCTION UPPER-CASE(FUNCTIONTRIM(WS-ROW-TR-DESC-IN(I))) = FUNCTION UPPER-CASE(FUNCTIONTRIM(WS-CA-ROW-TR-DESC-OUT(I)))` | alphanumeric / alphanumeric | `CobolCompare.eq(FUNCTION UPPER-CASE(FUNCTIONTRIM(WS-ROW-TR-DESC-IN(I))), FUNCTION UPPER-CASE(FUNCTIONTRIM(WS-CA-ROW-TR-DESC-OUT(I))))` |
| 1101 | IF | `WS-IN-TYPE-CD = LOW-VALUES` | alphanumeric / figurative | `CobolCompare.eq(WS-IN-TYPE-CD, LOW-VALUES)` |
| 1102 | IF | `WS-IN-TYPE-CD = SPACES` | alphanumeric / figurative | `CobolCompare.eq(WS-IN-TYPE-CD, SPACES)` |
| 1103 | IF | `WS-IN-TYPE-CD = ZEROS` | alphanumeric / zero | `CobolCompare.eq(WS-IN-TYPE-CD, ZEROS)` |
| 1127 | IF | `WS-IN-TYPE-CD = WS-CA-TYPE-CD` | alphanumeric / alphanumeric | `CobolCompare.eq(WS-IN-TYPE-CD, WS-CA-TYPE-CD)` |
| 1129 | IF | `WS-CA-TYPE-CD = ZEROES` | alphanumeric / zero | `CobolCompare.eq(WS-CA-TYPE-CD, ZEROES)` |
| 1130 | IF | `WS-CA-TYPE-CD = LOW-VALUES` | alphanumeric / figurative | `CobolCompare.eq(WS-CA-TYPE-CD, LOW-VALUES)` |
| 1131 | IF | `WS-CA-TYPE-CD = SPACES` | alphanumeric / figurative | `CobolCompare.eq(WS-CA-TYPE-CD, SPACES)` |
| 1147 | IF | `WS-IN-TYPE-DESC = LOW-VALUES` | alphanumeric / figurative | `CobolCompare.eq(WS-IN-TYPE-DESC, LOW-VALUES)` |
| 1148 | IF | `WS-IN-TYPE-DESC = SPACES` | alphanumeric / figurative | `CobolCompare.eq(WS-IN-TYPE-DESC, SPACES)` |
| 1166 | IF | `WS-IN-TYPE-DESC = WS-CA-TYPE-DESC` | alphanumeric / alphanumeric | `CobolCompare.eq(WS-IN-TYPE-DESC, WS-CA-TYPE-DESC)` |
| 1168 | IF | `WS-CA-TYPE-DESC = LOW-VALUES` | alphanumeric / figurative | `CobolCompare.eq(WS-CA-TYPE-DESC, LOW-VALUES)` |
| 1169 | IF | `WS-CA-TYPE-DESC = SPACES` | alphanumeric / figurative | `CobolCompare.eq(WS-CA-TYPE-DESC, SPACES)` |
| 1186 | IF | `WS-EDIT-ALPHANUM-ONLY(1:WS-EDIT-ALPHANUM-LENGTH) = LOW-VALUES` | alphanumeric / figurative | `CobolCompare.eq(WS-EDIT-ALPHANUM-ONLY(1:WS-EDIT-ALPHANUM-LENGTH), LOW-VALUES)` |
| 1188 | IF | `WS-EDIT-ALPHANUM-ONLY(1:WS-EDIT-ALPHANUM-LENGTH) = SPACES` | alphanumeric / figurative | `CobolCompare.eq(WS-EDIT-ALPHANUM-ONLY(1:WS-EDIT-ALPHANUM-LENGTH), SPACES)` |
| 1339 | IF | `WS-CA-EACH-ROW-OUT(I) = LOW-VALUES` | group / figurative | `CobolCompare.eq(WS-CA-EACH-ROW-OUT(I), LOW-VALUES)` |
| 1343 | IF | `WS-ROW-TRTSELECT-ERROR(I) = '1'` | alphanumeric / alphanumeric | `CobolCompare.eq(WS-ROW-TRTSELECT-ERROR(I), '1')` |
| 1388 | IF | `WS-CA-EACH-ROW-OUT(I) = LOW-VALUES` | group / figurative | `CobolCompare.eq(WS-CA-EACH-ROW-OUT(I), LOW-VALUES)` |
| 1440 | IF | `EIBCALEN = 0 OR(CDEMO-PGM-ENTERANDCDEMO-FROM-PROGRAM=LIT-ADMINPGM)` | unknown / numeric | operand class unresolved: check by hand |
| 1454 | EVALUATE WHEN | `WS-IN-TYPE-CD = 0` | alphanumeric / numeric | `CobolCompare.eq(WS-IN-TYPE-CD, 0)` |
| 1635 | EVALUATE WHEN | `SQLCODE = ZERO` | unknown / zero | operand class unresolved: check by hand |
| 1644 | IF | `WS-ROW-NUMBER = 1` | unknown / numeric | operand class unresolved: check by hand |
| 1646 | IF | `WS-CA-SCREEN-NUM = 0` | unknown / numeric | operand class unresolved: check by hand |
| 1657 | IF | `WS-ROW-NUMBER = WS-MAX-SCREEN-LINES` | unknown / numeric | operand class unresolved: check by hand |
| 1670 | EVALUATE WHEN | `SQLCODE = ZERO` | unknown / zero | operand class unresolved: check by hand |
| 1674 | EVALUATE WHEN | `SQLCODE = +100` | unknown / numeric | operand class unresolved: check by hand |
| 1694 | EVALUATE WHEN | `SQLCODE = +100` | unknown / numeric | operand class unresolved: check by hand |
| 1702 | IF | `WS-CA-SCREEN-NUM = 1` | unknown / numeric | operand class unresolved: check by hand |
| 1703 | IF | `WS-ROW-NUMBER = 0` | unknown / numeric | operand class unresolved: check by hand |
| 1762 | EVALUATE WHEN | `SQLCODE = ZERO` | unknown / zero | operand class unresolved: check by hand |
| 1770 | IF | `WS-ROW-NUMBER = 0` | unknown / numeric | operand class unresolved: check by hand |
| 1820 | EVALUATE WHEN | `SQLCODE = ZERO` | unknown / zero | operand class unresolved: check by hand |
| 1855 | EVALUATE WHEN | `SQLCODE = ZERO` | unknown / zero | operand class unresolved: check by hand |
| 1861 | EVALUATE WHEN | `SQLCODE = +100` | unknown / numeric | operand class unresolved: check by hand |
| 1870 | EVALUATE WHEN | `SQLCODE = -911` | unknown / numeric | operand class unresolved: check by hand |
| 1880 | EVALUATE WHEN | `SQLCODE < 0` | unknown / numeric | operand class unresolved: check by hand |
| 1908 | EVALUATE WHEN | `SQLCODE = ZERO` | unknown / zero | operand class unresolved: check by hand |
| 1914 | EVALUATE WHEN | `SQLCODE = -532` | unknown / numeric | operand class unresolved: check by hand |
| 1950 | EVALUATE WHEN | `SQLCODE = ZERO` | unknown / zero | operand class unresolved: check by hand |
| 1978 | EVALUATE WHEN | `SQLCODE = ZERO` | unknown / zero | operand class unresolved: check by hand |
| 2005 | EVALUATE WHEN | `SQLCODE = ZERO` | unknown / zero | operand class unresolved: check by hand |
| 2034 | EVALUATE WHEN | `SQLCODE = ZERO` | unknown / zero | operand class unresolved: check by hand |

## Worklist items for this program

- **WL-0106** (transaction-split) `src/main/java/com/gitgalaxy/modernized/service/CotrtlicService.java:173`: split the transaction here
- **WL-0107** (transaction-split) `src/main/java/com/gitgalaxy/modernized/service/CotrtlicService.java:183`: split the transaction here
- **WL-0108** (transaction-split) `src/main/java/com/gitgalaxy/modernized/service/CotrtlicService.java:193`: split the transaction here
- **WL-0132** (business-logic) `src/main/java/com/gitgalaxy/modernized/service/CotrtlicService.java:96`: port the PROCEDURE DIVISION: read task.hasCommarea() / task.commarea(..) / task.aid() / task.receive(map, ..), and record what the program does through the task -- sendMap, sendText, returnTransid, link, xctl, abend -- in the order it does it
- **WL-0133** (business-logic) `src/main/java/com/gitgalaxy/modernized/service/CotrtlicService.java:102`: port the PROCEDURE DIVISION into this task

## Generated code it builds on

- `com.gitgalaxy.modernized.cics.CicsTask`
- `com.gitgalaxy.modernized.dto.contract.CotrtlicCommarea`
- `com.gitgalaxy.modernized.dto.screen.CtrtliaScreen`
- `com.gitgalaxy.modernized.repository.db2.Db2Faults`
- `com.gitgalaxy.modernized.repository.db2.Sysdummy1Repository`
- `com.gitgalaxy.modernized.repository.db2.TransactionTypeRepository`

## Verified facts

- **calls** (open): 3 facts
- **cics_resources** (open): 2 facts
- **commarea_contracts** (open): 3 facts
- **dynamic_call_targets** (open): 3 facts
- **entry_points** (open): 1 facts
- **entry_transactions** (open): 1 facts
- **interface** (field-tested): 6 facts
- **navigation** (open): 5 facts
- **screen_bindings** (field-tested): 2 facts
- **sql_statements** (open): 12 facts
- **sql_table_access** (open): 1 facts
- **unchecked_responses** (field-tested): 2 facts
- **units_of_work** (field-tested): 3 facts
- **unresolved_calls** (open): 1 facts
- **uow_handlers** (field-tested): 5 facts

## Paragraphs

| paragraph | line | lines |
|---|---:|---:|
| 0000-MAIN | 498 | 400 |
| COMMON-RETURN | 899 | 17 |
| 0000-MAIN-EXIT | 916 | 3 |
| 1000-RECEIVE-MAP | 919 | 7 |
| 1000-RECEIVE-MAP-EXIT | 926 | 3 |
| 1100-RECEIVE-SCREEN | 930 | 25 |
| 1100-RECEIVE-SCREEN-EXIT | 956 | 3 |
| 1200-EDIT-INPUTS | 960 | 17 |
| 1200-EDIT-INPUTS-EXIT | 978 | 3 |
| 1210-EDIT-ARRAY | 982 | 72 |
| 1210-EDIT-ARRAY-EXIT | 1055 | 3 |
| 1211-EDIT-ARRAY-DESC | 1060 | 31 |
| 1211-EDIT-ARRAY-DESC-EXIT | 1092 | 3 |
| 1220-EDIT-TYPECD | 1096 | 28 |
| 1220-EDIT-TYPECD-EXIT | 1125 | 16 |
| 1230-EDIT-DESC | 1142 | 23 |
| 1230-EDIT-DESC-EXIT | 1165 | 14 |
| 1240-EDIT-ALPHANUM-REQD | 1181 | 54 |
| 1240-EDIT-ALPHANUM-REQD-EXIT | 1235 | 3 |
| 1290-CROSS-EDITS | 1239 | 30 |
| 1290-CROSS-EDITS-EXIT | 1269 | 3 |
| 2000-SEND-MAP | 1274 | 15 |
| 2000-SEND-MAP-EXIT | 1290 | 3 |
| 2100-SCREEN-INIT | 1293 | 31 |
| 2100-SCREEN-INIT-EXIT | 1325 | 3 |
| 2200-SETUP-ARRAY-ATTRIBS | 1329 | 46 |
| 2200-SETUP-ARRAY-ATTRIBS-EXIT | 1377 | 3 |
| 2300-SCREEN-ARRAY-INIT | 1383 | 49 |
| 2300-SCREEN-ARRAY-INIT-EXIT | 1433 | 3 |
| 2400-SETUP-SCREEN-ATTRS | 1438 | 61 |
| 2400-SETUP-SCREEN-ATTRS-EXIT | 1499 | 3 |
| 2500-SETUP-MESSAGE | 1504 | 78 |
| 2500-SETUP-MESSAGE-EXIT | 1582 | 3 |
| 2600-SEND-SCREEN | 1587 | 10 |
| 2600-SEND-SCREEN-EXIT | 1597 | 3 |
| 8000-READ-FORWARD | 1603 | 121 |
| 8000-READ-FORWARD-EXIT | 1724 | 3 |
| 8100-READ-BACKWARDS | 1727 | 66 |
| 8100-READ-BACKWARDS-EXIT | 1794 | 6 |
| 9100-CHECK-FILTERS | 1801 | 33 |
| 9100-CHECK-FILTERS-EXIT | 1834 | 3 |
| 9200-UPDATE-RECORD | 1837 | 54 |
| 9200-UPDATE-RECORD-EXIT | 1892 | 3 |
| 9300-DELETE-RECORD | 1896 | 41 |
| 9300-DELETE-RECORD-EXIT | 1938 | 3 |
| 9400-OPEN-FORWARD-CURSOR | 1942 | 23 |
| 9400-OPEN-FORWARD-CURSOR-EXIT | 1965 | 3 |
| 9450-CLOSE-FORWARD-CURSOR | 1970 | 23 |
| 9450-CLOSE-FORWARD-CURSOR-EXIT | 1993 | 3 |
| 9500-OPEN-BACKWARD-CURSOR | 1997 | 24 |
| 9500-OPEN-BACKWARD-CURSOR-EXIT | 2021 | 3 |
| 9550-CLOSE-BACK-CURSOR | 2026 | 23 |
| 9550-CLOSE-BACK-CURSOR-EXIT | 2049 | 13 |
| SEND-PLAIN-TEXT | 2066 | 11 |
| SEND-PLAIN-TEXT-EXIT | 2077 | 3 |
| SEND-LONG-TEXT | 2085 | 11 |
| SEND-LONG-TEXT-EXIT | 2096 | 3 |

## Deliverable

One complete Java file for src/main/java/com/gitgalaxy/modernized/service/CotrtlicService.java: the same package, class name and public method signatures, with runTask ported -- what the proof runs -- and helper methods it calls added; every other generated method left as generated (#4255).

The port is laid over the generated project as an overlay and proven by the equivalence harness (tests/tools/equivalence.py in GitGalaxy): the original runs under GnuCOBOL, the port on the same inputs, and every output record is compared field by field; a person approves the port with that report in hand.

## Source listings (numbered, columns 1-72)

- `app/app-transaction-type-db2/cbl/COTRTLIC.cbl`: [sources/app/app-transaction-type-db2/cbl/COTRTLIC.cbl.lst](sources/app/app-transaction-type-db2/cbl/COTRTLIC.cbl.lst)
- `app/app-transaction-type-db2/cpy-bms/COTRTLI.cpy`: [sources/app/app-transaction-type-db2/cpy-bms/COTRTLI.cpy.lst](sources/app/app-transaction-type-db2/cpy-bms/COTRTLI.cpy.lst)
- `app/app-transaction-type-db2/cpy/CSDB2RPY.cpy`: [sources/app/app-transaction-type-db2/cpy/CSDB2RPY.cpy.lst](sources/app/app-transaction-type-db2/cpy/CSDB2RPY.cpy.lst)
- `app/app-transaction-type-db2/cpy/CSDB2RWY.cpy`: [sources/app/app-transaction-type-db2/cpy/CSDB2RWY.cpy.lst](sources/app/app-transaction-type-db2/cpy/CSDB2RWY.cpy.lst)
- `app/app-transaction-type-db2/dcl/DCLTRTYP.dcl`: [sources/app/app-transaction-type-db2/dcl/DCLTRTYP.dcl.lst](sources/app/app-transaction-type-db2/dcl/DCLTRTYP.dcl.lst)
- `app/cpy/COCOM01Y.cpy`: [sources/app/cpy/COCOM01Y.cpy.lst](sources/app/cpy/COCOM01Y.cpy.lst)
- `app/cpy/COTTL01Y.cpy`: [sources/app/cpy/COTTL01Y.cpy.lst](sources/app/cpy/COTTL01Y.cpy.lst)
- `app/cpy/CSDAT01Y.cpy`: [sources/app/cpy/CSDAT01Y.cpy.lst](sources/app/cpy/CSDAT01Y.cpy.lst)
- `app/cpy/CSMSG01Y.cpy`: [sources/app/cpy/CSMSG01Y.cpy.lst](sources/app/cpy/CSMSG01Y.cpy.lst)
- `app/cpy/CSSTRPFY.cpy`: [sources/app/cpy/CSSTRPFY.cpy.lst](sources/app/cpy/CSSTRPFY.cpy.lst)
- `app/cpy/CSUSR01Y.cpy`: [sources/app/cpy/CSUSR01Y.cpy.lst](sources/app/cpy/CSUSR01Y.cpy.lst)
- `app/cpy/CVACT02Y.cpy`: [sources/app/cpy/CVACT02Y.cpy.lst](sources/app/cpy/CVACT02Y.cpy.lst)
- `app/cpy/CVCRD01Y.cpy`: [sources/app/cpy/CVCRD01Y.cpy.lst](sources/app/cpy/CVCRD01Y.cpy.lst)
