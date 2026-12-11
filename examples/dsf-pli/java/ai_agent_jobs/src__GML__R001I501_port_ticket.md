# PORT-src__GML__R001I501: port src__GML__R001I501 (pli, `src/GML/R001I501.pli`, 3854 lines)

**Port order 169 of 438** -- 1 program(s) and job(s) call it, blast radius 0.479 ([port_order.md](port_order.md)).

Fill `src/main/java/com/gitgalaxy/modernized/service/SrcGmlR001i501Service.java` (SrcGmlR001i501Service); return it as `port/service/SrcGmlR001i501Service.java`.

## Methods to port

- `public void runTask(CicsTask task)`

The proof runs the port through `public void runTask(CicsTask task)` only.

Leave as generated (no proof runs them; port nothing into them):

- `public void onConditionErrorL1630(CicsConditionException e)`
- `public void onConditionDuprecL1631(CicsConditionException e)`
- `public void onConditionErrorL1728(CicsConditionException e)`
- `public void onConditionErrorL2127(CicsConditionException e)`
- `public void onConditionDuprecL2128(CicsConditionException e)`
- `public void onConditionErrorL2221(CicsConditionException e)`
- `public void onConditionErrorL2584(CicsConditionException e)`
- `public void onConditionErrorL3567(CicsConditionException e)`
- `public void onConditionDuprecL3568(CicsConditionException e)`
- `public void onConditionErrorL3831(CicsConditionException e)`
- `public void onConditionDuprecL3832(CicsConditionException e)`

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
26. EXEC CICS LINK PROGRAM(x) COMMAREA(area):  No generated DTO carries the COMMAREA of src/GML/R0013301.pli, src/GML/R0015602.pli, src/GML/R0019921.pli, src/GML/R001I601.pli: pass its area as a String or byte[]. (#10645)

## Alphanumeric relation conditions

| line | context | condition | operands | call |
|---:|---|---|---|---|
| 321 | IF | `FEIL_MELD_NR > 0` | unknown / numeric | operand class unresolved: check by hand |
| 326 | IF | `FEIL_MELD_NR > 0` | unknown / numeric | operand class unresolved: check by hand |
| 329 | IF | `FEILTYPE > 0` | unknown / numeric | operand class unresolved: check by hand |
| 338 | IF | `FEIL_MELD_NR > 0` | unknown / numeric | operand class unresolved: check by hand |
| 351 | IF | `FNR_ÅRH < 5` | unknown / numeric | operand class unresolved: check by hand |
| 357 | IF | `INNT_ALDER = 66` | unknown / numeric | operand class unresolved: check by hand |
| 360 | IF | `INNT_ALDER = 69` | unknown / numeric | operand class unresolved: check by hand |

## Worklist items for this program

- **WL-3213** (interface-call) `src/main/java/com/gitgalaxy/modernized/service/SrcGmlR001i501Service.java:86`: Implement or mock interface call to: PlitdliService
- **WL-3730** (business-logic) `src/main/java/com/gitgalaxy/modernized/service/SrcGmlR001i501Service.java:88`: port the PROCEDURE DIVISION: read task.hasCommarea() / task.commarea(..) / task.aid() / task.receive(map, ..), and record what the program does through the task -- sendMap, sendText, returnTransid, link, xctl, abend -- in the order it does it
- **WL-3731** (business-logic) `src/main/java/com/gitgalaxy/modernized/service/SrcGmlR001i501Service.java:94`: port the PROCEDURE DIVISION into this task
- **WL-3732** (business-logic) `src/main/java/com/gitgalaxy/modernized/service/SrcGmlR001i501Service.java:187`: port paragraph L110's logic
- **WL-3733** (business-logic) `src/main/java/com/gitgalaxy/modernized/service/SrcGmlR001i501Service.java:196`: port paragraph ALT_OK's logic
- **WL-3734** (business-logic) `src/main/java/com/gitgalaxy/modernized/service/SrcGmlR001i501Service.java:205`: port paragraph L115's logic
- **WL-3735** (business-logic) `src/main/java/com/gitgalaxy/modernized/service/SrcGmlR001i501Service.java:223`: port paragraph L120's logic
- **WL-3736** (business-logic) `src/main/java/com/gitgalaxy/modernized/service/SrcGmlR001i501Service.java:232`: port paragraph ALT_OK's logic
- **WL-3737** (business-logic) `src/main/java/com/gitgalaxy/modernized/service/SrcGmlR001i501Service.java:241`: port paragraph IKKE_FUNNET1's logic
- **WL-3738** (business-logic) `src/main/java/com/gitgalaxy/modernized/service/SrcGmlR001i501Service.java:250`: port paragraph IKKE_FUNNET2's logic
- **WL-3739** (business-logic) `src/main/java/com/gitgalaxy/modernized/service/SrcGmlR001i501Service.java:259`: port paragraph L125's logic
- **WL-3740** (business-logic) `src/main/java/com/gitgalaxy/modernized/service/SrcGmlR001i501Service.java:268`: port paragraph ALT_OK's logic
- **WL-3741** (business-logic) `src/main/java/com/gitgalaxy/modernized/service/SrcGmlR001i501Service.java:277`: port paragraph L105's logic
- **WL-3742** (business-logic) `src/main/java/com/gitgalaxy/modernized/service/SrcGmlR001i501Service.java:286`: port paragraph ALT_OK's logic

## Generated code it builds on

- `com.gitgalaxy.modernized.cics.CicsTask`
- `com.gitgalaxy.modernized.dto.contract.SrcGmlR0019921FeilStruc`
- `com.gitgalaxy.modernized.entity.vsam.FfuRec`
- `com.gitgalaxy.modernized.entity.vsam.KeyRecl`
- `com.gitgalaxy.modernized.entity.vsam.KeyfilRecl`
- `com.gitgalaxy.modernized.entity.vsam.KommnrRecl`
- `com.gitgalaxy.modernized.entity.vsam.OliRec`
- `com.gitgalaxy.modernized.repository.vsam.FfuRecRepository`
- `com.gitgalaxy.modernized.repository.vsam.KeyReclRepository`
- `com.gitgalaxy.modernized.repository.vsam.KeyfilReclRepository`
- `com.gitgalaxy.modernized.repository.vsam.KommnrReclRepository`
- `com.gitgalaxy.modernized.repository.vsam.OliRecRepository`

## LINK targets (EXEC CICS LINK)

| line | program | contract DTO | file |
|---:|---|---|---|
| 2048 | src/GML/R0013301.pli | none (String / byte[]) |  |
| 590 | src/GML/R0015602.pli | none (String / byte[]) |  |
| 1938 | src/GML/R0019921.pli | none (String / byte[]) |  |
| 365 | src/GML/R001I601.pli | none (String / byte[]) |  |

## Verified facts

- **call_contracts** (open): 1 facts
- **calls** (open): 22 facts
- **cics_file_lineage** (open): 5 facts
- **cics_resources** (open): 39 facts
- **cics_tasks** (open): 1 facts
- **commarea_contracts** (open): 5 facts
- **entry_points** (open): 1 facts
- **error_handlers** (field-tested): 11 facts
- **interface** (field-tested): 6 facts
- **navigation** (open): 5 facts
- **screen_bindings** (field-tested): 32 facts
- **unresolved_calls** (open): 17 facts
- **uow_handlers** (field-tested): 12 facts

## Paragraphs

| paragraph | line | lines |
|---|---:|---:|
| R001I50 | 65 | 360 |
| BEREGN_INNT_TYPE | 430 | 84 |
| P05_SJEKK_OM_DØD | 518 | 128 |
| P10_BEHANDLE_PINNTEKT | 648 | 868 |
| P15_LES_INNTEKT_GN | 1518 | 53 |
| P30_SKRIV_KEYFIL | 1579 | 66 |
| P40_SKRIV_KOMPREC | 1656 | 83 |
| P50_BEHANDLE_INNTEKTER_1 | 1741 | 20 |
| P60_BEHANDLE_INNTEKTER_2 | 1764 | 31 |
| P70_BEHANDLE_INNTEKTER_3 | 1798 | 20 |
| F100_FINN_TKNR | 1832 | 77 |
| SKRIV_FEILMELDING | 1913 | 139 |
| SKRIV_FFU_DATA | 2053 | 87 |
| SKRIV_BREV | 2145 | 1251 |
| SEND_UTLINJE_FØRSTE_GANG | 3399 | 10 |
| SEND_BLANKLINJE | 3413 | 12 |
| SEND_UTLINJE | 3428 | 9 |
| SKRIV_LISTEDATA | 3441 | 141 |
| SKRIV_LISTEDATA_KORR | 3584 | 261 |

## Deliverable

One complete Java file for src/main/java/com/gitgalaxy/modernized/service/SrcGmlR001i501Service.java: the same package, class name and public method signatures, with runTask ported -- what the proof runs -- and helper methods it calls added; every other generated method left as generated (#4255).

The port is laid over the generated project as an overlay and proven by the equivalence harness (tests/tools/equivalence.py in GitGalaxy): the original runs under GnuCOBOL, the port on the same inputs, and every output record is compared field by field; a person approves the port with that report in hand.

## Source listings (numbered, columns 1-72)

- `src/GML/R001I501.pli`: [sources/src/GML/R001I501.pli.lst](sources/src/GML/R001I501.pli.lst)
- `src/GML/R0019905.pli`: [sources/src/GML/R0019905.pli.lst](sources/src/GML/R0019905.pli.lst)
- `src/GML/R0019912.pli`: [sources/src/GML/R0019912.pli.lst](sources/src/GML/R0019912.pli.lst)
- `src/GML/R0019947.pli`: [sources/src/GML/R0019947.pli.lst](sources/src/GML/R0019947.pli.lst)
- `src/GML/R0019957.pli`: [sources/src/GML/R0019957.pli.lst](sources/src/GML/R0019957.pli.lst)
