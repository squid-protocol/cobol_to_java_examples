// gitgalaxy-det-port: COBOL ABNDPROC (ABNDPROC.cbl), translated by rule, statement for statement
package com.gitgalaxy.modernized.service;

import com.gitgalaxy.modernized.batch.CobolAbend;
import com.gitgalaxy.modernized.batch.CobolFiles;
import com.gitgalaxy.modernized.batch.DatasetResolver;
import com.gitgalaxy.modernized.batch.Dd;
import com.gitgalaxy.modernized.batch.MainframeClock;
import com.gitgalaxy.modernized.batch.Sysout;
import com.gitgalaxy.modernized.cobolrt.batch.DetFiles;
import com.gitgalaxy.modernized.cobolrt.Cobol;
import com.gitgalaxy.modernized.cobolrt.Field;
import com.gitgalaxy.modernized.cobolrt.Figurative;
import com.gitgalaxy.modernized.cobolrt.CobolProfile;
import com.gitgalaxy.modernized.cobolrt.Funcs;
import com.gitgalaxy.modernized.cobolrt.DetProgram;
import com.gitgalaxy.modernized.cobolrt.Hole;
import com.gitgalaxy.modernized.cobolrt.Storage;
import com.gitgalaxy.modernized.entity.vsam.CobolRecords;
import com.gitgalaxy.modernized.cics.CicsTask;
import com.gitgalaxy.modernized.cobolrt.cics.DetCics;
import com.gitgalaxy.modernized.dto.screen.*;
import com.gitgalaxy.modernized.dto.contract.*;
import com.gitgalaxy.modernized.entity.vsam.*;
import com.gitgalaxy.modernized.repository.vsam.*;
import com.gitgalaxy.modernized.repository.vsam.WsAbndAreaRepository;
import java.math.BigDecimal;
import java.nio.charset.Charset;
import java.util.Base64;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * ABNDPROC: a deterministic port (gitgalaxy/tools/cobol_to_java/det). Storage is the program's own bytes;
 * each statement is the runtime's (cobolrt) rule for it; untranslated statements throw Hole.
 * Statements: 13, translated 13, holes 0.
 */
@Service
public class AbndprocService extends DetProgram implements AbndprocServicePort {

    private static final Charset CS = Cobol.recordCharset(CobolRecords.charset());
    public static final String COBOLRT_VERSION = "0.1.0";
    public static final CobolProfile PROFILE = new CobolProfile(CobolProfile.TruncMode.STD, CobolProfile.NumprocMode.NOPFD, CobolProfile.ArithMode.COMPAT, false, false, false, "IBM037", CobolProfile.ZonedataMode.PFD);
    private static final BigDecimal D0 = new BigDecimal("0");

    private static final byte[] IMAGE_s_WS_CICS_WORK_AREA = Base64.getDecoder().decode(String.join("",
            "AAAAAAAAAAA="));
    private static final byte[] IMAGE_s_WS_ABND_AREA = Base64.getDecoder().decode(String.join("",
            "AAAAAAAAAAwwMDAwICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgKzAwMDAwMDAwKzAwMDAwMDAwKzAwMDAwMDAwICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_DB2_DATE_REFORMAT = Base64.getDecoder().decode(String.join("",
            "MDAwMCAwMCAwMA=="));
    private static final byte[] IMAGE_s_WS_ORIG_DATE = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_WS_ORIG_DATE_GRP_X = Base64.getDecoder().decode(String.join("",
            "ICAuICAuICAgIA=="));
    private static final byte[] IMAGE_s_WS_PASSED_DATA = Base64.getDecoder().decode(String.join("",
            "ICAgIDAwMDAwMCAgIA=="));
    private static final byte[] IMAGE_s_WS_SORT_DIV = Base64.getDecoder().decode(String.join("",
            "ICAgICAg"));
    private static final byte[] IMAGE_s_CUSTOMER_KY = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDAwMDAwMDA="));
    private static final byte[] IMAGE_s_DFHCOMMAREA = Base64.getDecoder().decode(String.join("",
            "AAAAAAAAAAwwMDAwICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgKzAwMDAwMDAwKzAwMDAwMDAwKzAwMDAwMDAwICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA",
            "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA",
            "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA",
            "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA",
            "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA="));
    private static final byte[] IMAGE_s_DFHEIBLK = Base64.getDecoder().decode(String.join("",
            "AAAADAAAAAwgICAgAAAADCAgICAAAAAAAAAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgIAAAAAAAAAAAIA=="));
    private static final byte[] IMAGE_s_GG_RETURN_CODE = Base64.getDecoder().decode(String.join("",
            "AAA="));
    private final Storage s_WS_CICS_WORK_AREA = new Storage(IMAGE_s_WS_CICS_WORK_AREA.length);
    private final Storage s_WS_ABND_AREA = new Storage(IMAGE_s_WS_ABND_AREA.length);
    private final Storage s_DB2_DATE_REFORMAT = new Storage(IMAGE_s_DB2_DATE_REFORMAT.length);
    private final Storage s_WS_ORIG_DATE = new Storage(IMAGE_s_WS_ORIG_DATE.length);
    private final Storage s_WS_ORIG_DATE_GRP_X = new Storage(IMAGE_s_WS_ORIG_DATE_GRP_X.length);
    private final Storage s_WS_PASSED_DATA = new Storage(IMAGE_s_WS_PASSED_DATA.length);
    private final Storage s_WS_SORT_DIV = new Storage(IMAGE_s_WS_SORT_DIV.length);
    private final Storage s_CUSTOMER_KY = new Storage(IMAGE_s_CUSTOMER_KY.length);
    private final Storage s_DFHCOMMAREA = new Storage(IMAGE_s_DFHCOMMAREA.length);
    private final Storage s_DFHEIBLK = new Storage(IMAGE_s_DFHEIBLK.length);
    private final Storage s_GG_RETURN_CODE = new Storage(IMAGE_s_GG_RETURN_CODE.length);

    private final Field wsCicsWorkArea = Field.group(s_WS_CICS_WORK_AREA, 0, 8);
    private final Field wsCicsResp = Field.binary(s_WS_CICS_WORK_AREA, 0, 8, 0, true, false);
    private final Field wsCicsResp2 = Field.binary(s_WS_CICS_WORK_AREA, 4, 8, 0, true, false);
    private final Field wsAbndArea = Field.group(s_WS_ABND_AREA, 0, 681);
    private final Field abndVsamKey = Field.group(s_WS_ABND_AREA, 0, 12);
    private final Field abndUtimeKey = Field.packed(s_WS_ABND_AREA, 0, 15, 0, true);
    private final Field abndTasknoKey = Field.zoned(s_WS_ABND_AREA, 8, 4, 0, false, false, false);
    private final Field abndRespcode = Field.zoned(s_WS_ABND_AREA, 54, 8, 0, true, true, true);
    private final Field abndResp2code = Field.zoned(s_WS_ABND_AREA, 63, 8, 0, true, true, true);
    private final Field abndSqlcode = Field.zoned(s_WS_ABND_AREA, 72, 8, 0, true, true, true);
    private final Field db2DateReformat = Field.group(s_DB2_DATE_REFORMAT, 0, 10);
    private final Field filler21 = Field.alphanumeric(s_DB2_DATE_REFORMAT, 4, 1, false);
    private final Field filler23 = Field.alphanumeric(s_DB2_DATE_REFORMAT, 7, 1, false);
    private final Field wsOrigDate = Field.alphanumeric(s_WS_ORIG_DATE, 0, 10, false);
    private final Field wsOrigDateGrp = Field.group(s_WS_ORIG_DATE, 0, 10);
    private final Field wsOrigDateDd = Field.zoned(s_WS_ORIG_DATE, 0, 2, 0, false, false, false);
    private final Field filler32 = Field.alphanumeric(s_WS_ORIG_DATE, 2, 1, false);
    private final Field wsOrigDateMm = Field.zoned(s_WS_ORIG_DATE, 3, 2, 0, false, false, false);
    private final Field filler34 = Field.alphanumeric(s_WS_ORIG_DATE, 5, 1, false);
    private final Field wsOrigDateYyyy = Field.zoned(s_WS_ORIG_DATE, 6, 4, 0, false, false, false);
    private final Field wsOrigDateGrpX = Field.group(s_WS_ORIG_DATE_GRP_X, 0, 10);
    private final Field filler38 = Field.alphanumeric(s_WS_ORIG_DATE_GRP_X, 2, 1, false);
    private final Field filler40 = Field.alphanumeric(s_WS_ORIG_DATE_GRP_X, 5, 1, false);
    private final Field wsPassedData = Field.group(s_WS_PASSED_DATA, 0, 13);
    private final Field wsCustomerRange = Field.group(s_WS_PASSED_DATA, 10, 3);
    private final Field wsSortDiv = Field.group(s_WS_SORT_DIV, 0, 6);
    private final Field customerKy = Field.group(s_CUSTOMER_KY, 0, 14);
    private final Field dfhcommarea = Field.group(s_DFHCOMMAREA, 0, 681);
    private final Field commVsamKey = Field.group(s_DFHCOMMAREA, 0, 12);
    private final Field commUtimeKey = Field.packed(s_DFHCOMMAREA, 0, 15, 0, true);
    private final Field commTasknoKey = Field.zoned(s_DFHCOMMAREA, 8, 4, 0, false, false, false);
    private final Field commApplid = Field.alphanumeric(s_DFHCOMMAREA, 12, 8, false);
    private final Field commTranid = Field.alphanumeric(s_DFHCOMMAREA, 20, 4, false);
    private final Field commDate = Field.alphanumeric(s_DFHCOMMAREA, 24, 10, false);
    private final Field commTime = Field.alphanumeric(s_DFHCOMMAREA, 34, 8, false);
    private final Field commCode = Field.alphanumeric(s_DFHCOMMAREA, 42, 4, false);
    private final Field commProgram = Field.alphanumeric(s_DFHCOMMAREA, 46, 8, false);
    private final Field commRespcode = Field.zoned(s_DFHCOMMAREA, 54, 8, 0, true, true, true);
    private final Field commResp2code = Field.zoned(s_DFHCOMMAREA, 63, 8, 0, true, true, true);
    private final Field commSqlcode = Field.zoned(s_DFHCOMMAREA, 72, 8, 0, true, true, true);
    private final Field commFreeform = Field.alphanumeric(s_DFHCOMMAREA, 81, 600, false);
    private final Field dfheiblk = Field.group(s_DFHEIBLK, 0, 85);
    private final Field eibtime = Field.packed(s_DFHEIBLK, 0, 7, 0, true);
    private final Field eibdate = Field.packed(s_DFHEIBLK, 4, 7, 0, true);
    private final Field eibtrnid = Field.alphanumeric(s_DFHEIBLK, 8, 4, false);
    private final Field eibtaskn = Field.packed(s_DFHEIBLK, 12, 7, 0, true);
    private final Field eibtrmid = Field.alphanumeric(s_DFHEIBLK, 16, 4, false);
    private final Field dfheigdi = Field.binary(s_DFHEIBLK, 20, 4, 0, true, false);
    private final Field eibcposn = Field.binary(s_DFHEIBLK, 22, 4, 0, true, false);
    private final Field eibcalen = Field.binary(s_DFHEIBLK, 24, 4, 0, true, false);
    private final Field eibaid = Field.alphanumeric(s_DFHEIBLK, 26, 1, false);
    private final Field eibfn = Field.alphanumeric(s_DFHEIBLK, 27, 2, false);
    private final Field eibrcode = Field.alphanumeric(s_DFHEIBLK, 29, 6, false);
    private final Field eibds = Field.alphanumeric(s_DFHEIBLK, 35, 8, false);
    private final Field eibreqid = Field.alphanumeric(s_DFHEIBLK, 43, 8, false);
    private final Field eibrsrce = Field.alphanumeric(s_DFHEIBLK, 51, 8, false);
    private final Field eibsync = Field.alphanumeric(s_DFHEIBLK, 59, 1, false);
    private final Field eibfree = Field.alphanumeric(s_DFHEIBLK, 60, 1, false);
    private final Field eibrecv = Field.alphanumeric(s_DFHEIBLK, 61, 1, false);
    private final Field eibsend = Field.alphanumeric(s_DFHEIBLK, 62, 1, false);
    private final Field eibatt = Field.alphanumeric(s_DFHEIBLK, 63, 1, false);
    private final Field eibeoc = Field.alphanumeric(s_DFHEIBLK, 64, 1, false);
    private final Field eibfmh = Field.alphanumeric(s_DFHEIBLK, 65, 1, false);
    private final Field eibcompl = Field.alphanumeric(s_DFHEIBLK, 66, 1, false);
    private final Field eibsig = Field.alphanumeric(s_DFHEIBLK, 67, 1, false);
    private final Field eibconf = Field.alphanumeric(s_DFHEIBLK, 68, 1, false);
    private final Field eiberr = Field.alphanumeric(s_DFHEIBLK, 69, 1, false);
    private final Field eiberrcd = Field.alphanumeric(s_DFHEIBLK, 70, 4, false);
    private final Field eibsynrb = Field.alphanumeric(s_DFHEIBLK, 74, 1, false);
    private final Field eibnodat = Field.alphanumeric(s_DFHEIBLK, 75, 1, false);
    private final Field eibresp = Field.binary(s_DFHEIBLK, 76, 8, 0, true, false);
    private final Field eibresp2 = Field.binary(s_DFHEIBLK, 80, 8, 0, true, false);
    private final Field eibrldbk = Field.alphanumeric(s_DFHEIBLK, 84, 1, false);
    private final Field ggReturnCode = Field.binary(s_GG_RETURN_CODE, 0, 4, 0, true, false);
    private String abndApplid;  // ABND-APPLID PIC X(8)
    private String abndTranid;  // ABND-TRANID PIC X(4)
    private String abndDate;  // ABND-DATE PIC X(10)
    private String abndTime;  // ABND-TIME PIC X(8)
    private String abndCode;  // ABND-CODE PIC X(4)
    private String abndProgram;  // ABND-PROGRAM PIC X(8)
    private String abndFreeform;  // ABND-FREEFORM PIC X(600)
    private long wsAbndKeyLen;  // WS-ABND-KEY-LEN PIC S9(8) BINARY
    private BigDecimal db2DateRefYr;  // DB2-DATE-REF-YR PIC 9(4) DISPLAY
    private BigDecimal db2DateRefMnth;  // DB2-DATE-REF-MNTH PIC 99 DISPLAY
    private BigDecimal db2DateRefDay;  // DB2-DATE-REF-DAY PIC 99 DISPLAY
    private String dataStoreType;  // DATA-STORE-TYPE PIC X
    private BigDecimal wsEibtaskn12;  // WS-EIBTASKN12 PIC 9(12) DISPLAY
    private BigDecimal wsSqlcodeDisp;  // WS-SQLCODE-DISP PIC 9(9) DISPLAY
    private BigDecimal wsUTime;  // WS-U-TIME PIC S9(15) PACKED
    private String wsOrigDateDdX;  // WS-ORIG-DATE-DD-X PIC XX
    private String wsOrigDateMmX;  // WS-ORIG-DATE-MM-X PIC XX
    private String wsOrigDateYyyyX;  // WS-ORIG-DATE-YYYY-X PIC X(4)
    private String wsTestKey;  // WS-TEST-KEY PIC X(4)
    private BigDecimal wsSortCode;  // WS-SORT-CODE PIC 9(6) DISPLAY
    private String wsCustomerRangeTop;  // WS-CUSTOMER-RANGE-TOP PIC X
    private String wsCustomerRangeMiddle;  // WS-CUSTOMER-RANGE-MIDDLE PIC X
    private String wsCustomerRangeBottom;  // WS-CUSTOMER-RANGE-BOTTOM PIC X
    private String wsSortDiv1;  // WS-SORT-DIV1 PIC XX
    private String wsSortDiv2;  // WS-SORT-DIV2 PIC XX
    private String wsSortDiv3;  // WS-SORT-DIV3 PIC XX
    private BigDecimal requiredSortCode;  // REQUIRED-SORT-CODE PIC 9(6) DISPLAY
    private BigDecimal requiredAccNum;  // REQUIRED-ACC-NUM PIC 9(8) DISPLAY
    private long proctranRidfld;  // PROCTRAN-RIDFLD PIC S9(8) BINARY
    private BigDecimal sqlcodeDisplay;  // SQLCODE-DISPLAY PIC S9(8) DISPLAY
    private String myAbendCode;  // MY-ABEND-CODE PIC XXXX
    /** WS-ABND-AREA's bytes, its typed fields written into them first. */
    private Field pack_wsAbndArea() {
        Cobol.putText(Field.alphanumeric(s_WS_ABND_AREA, 12, 8, false), abndApplid, CS);
        Cobol.putText(Field.alphanumeric(s_WS_ABND_AREA, 20, 4, false), abndTranid, CS);
        Cobol.putText(Field.alphanumeric(s_WS_ABND_AREA, 24, 10, false), abndDate, CS);
        Cobol.putText(Field.alphanumeric(s_WS_ABND_AREA, 34, 8, false), abndTime, CS);
        Cobol.putText(Field.alphanumeric(s_WS_ABND_AREA, 42, 4, false), abndCode, CS);
        Cobol.putText(Field.alphanumeric(s_WS_ABND_AREA, 46, 8, false), abndProgram, CS);
        Cobol.putText(Field.alphanumeric(s_WS_ABND_AREA, 81, 600, false), abndFreeform, CS);
        return wsAbndArea;
    }

    /** WS-ABND-AREA's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_wsAbndArea() {
        abndApplid = Cobol.text(Field.alphanumeric(s_WS_ABND_AREA, 12, 8, false), CS);
        abndTranid = Cobol.text(Field.alphanumeric(s_WS_ABND_AREA, 20, 4, false), CS);
        abndDate = Cobol.text(Field.alphanumeric(s_WS_ABND_AREA, 24, 10, false), CS);
        abndTime = Cobol.text(Field.alphanumeric(s_WS_ABND_AREA, 34, 8, false), CS);
        abndCode = Cobol.text(Field.alphanumeric(s_WS_ABND_AREA, 42, 4, false), CS);
        abndProgram = Cobol.text(Field.alphanumeric(s_WS_ABND_AREA, 46, 8, false), CS);
        abndFreeform = Cobol.text(Field.alphanumeric(s_WS_ABND_AREA, 81, 600, false), CS);
    }


    private static WsAbndAreaKey id_WsAbndArea(byte[] rec) {
        Storage s = Storage.of(rec);
        WsAbndAreaKey k = new WsAbndAreaKey();
        k.setAbndUtimeKey(Cobol.num(Field.packed(s, 0, 15, 0, true), CS).longValue());
        k.setAbndTasknoKey(Cobol.num(Field.zoned(s, 8, 4, 0, false, false, false), CS).intValue());
        return k;
    }

    private CicsTask task;
    private final java.util.Map<String, Integer> handlers = new java.util.HashMap<>();
    private final java.util.Map<String, DetCics.Store<?>> stores = new java.util.HashMap<>();
    private final java.util.Map<String, byte[]> heldKey = new java.util.HashMap<>();
    /** Writes the COMMAREA's bytes back into the object the task carries (a LINKed program's is its caller's). */
    private Runnable caBack = () -> { };

    /** The program ends because of an abend: a LINKed program's COMMAREA writes stay its caller's. */
    private Goback abended() { return DetCics.abended(task, caBack, Goback::new); }

    @SuppressWarnings("unchecked")
    private <E> DetCics.Store<E> store(String name) {
        if (CicsTask.undefinableFile(name) || task.undefinedInRegion(name)) {
            return DetCics.Store.undefined(CS);
        }
        return (DetCics.Store<E>) stores.computeIfAbsent(name, n -> switch (n) {
            case "ABNDFILE" -> new DetCics.Store<WsAbndArea>(wsAbndAreaRepository::findAll, e -> e.toRecord(CS), b -> WsAbndArea.fromRecord(b, CS), e -> task.write("ABNDFILE", () -> wsAbndAreaRepository.save(e)), e -> task.write("ABNDFILE", () -> wsAbndAreaRepository.delete(e)), 0, 12, CS).withFindById(rec -> wsAbndAreaRepository.findById(id_WsAbndArea(rec))).withLengths(CicsTask.recordLengths("WsAbndArea"));
            default -> throw new Hole("CICS file " + n + ": no store in the generated project");
        });
    }

    private static final java.util.Map<String, Integer> PARAGRAPHS = java.util.Map.ofEntries(
            java.util.Map.entry("GMOOH999", 5),
            java.util.Map.entry("GMOOH010", 4),
            java.util.Map.entry("GET-ME-OUT-OF-HERE", 3),
            java.util.Map.entry("A999", 2),
            java.util.Map.entry("A010", 1),
            java.util.Map.entry("PREMIERE", 0)
    );

    private static int paragraph(String name) { return DetCics.paragraph(PARAGRAPHS, name); }

    /** A condition the command did not return in RESP: its HANDLE CONDITION label, or -1 (go on) when IGNOREd
     *  (#4414); else CICS's default action -- -1 for one whose default is to ignore it (#4413: EOC); else the
     *  ERROR label (#4502: IBM, HANDLE CONDITION: "if the default action for such a condition terminates the
     *  task abnormally, and the condition ERROR has been specified, the action for ERROR is taken"); else an
     *  abend, to this program's HANDLE ABEND exit or ending the task. */
    private int condition(String cond) { return DetCics.resolveCondition(handlers, task, cond, PARAGRAPHS, this::abended); }

    private void in_AbndprocDfhcommarea(AbndprocDfhcommarea d, Storage s, int base) {
        if (d == null) {
            return;
        }
        Cobol.move(d.getAbndUtimeKey() == null ? BigDecimal.ZERO : new BigDecimal(d.getAbndUtimeKey().toString()), Field.packed(s, base + 0, 15, 0, true), CS);
        Cobol.move(d.getAbndTasknoKey() == null ? BigDecimal.ZERO : new BigDecimal(d.getAbndTasknoKey().toString()), Field.zoned(s, base + 8, 4, 0, false, false, false), CS);
        Cobol.move(d.getAbndApplid() == null ? "" : d.getAbndApplid(), Field.alphanumeric(s, base + 12, 8, false), CS);
        Cobol.move(d.getAbndTranid() == null ? "" : d.getAbndTranid(), Field.alphanumeric(s, base + 20, 4, false), CS);
        Cobol.move(d.getAbndDate() == null ? "" : d.getAbndDate(), Field.alphanumeric(s, base + 24, 10, false), CS);
        Cobol.move(d.getAbndTime() == null ? "" : d.getAbndTime(), Field.alphanumeric(s, base + 34, 8, false), CS);
        Cobol.move(d.getAbndCode() == null ? "" : d.getAbndCode(), Field.alphanumeric(s, base + 42, 4, false), CS);
        Cobol.move(d.getAbndProgram() == null ? "" : d.getAbndProgram(), Field.alphanumeric(s, base + 46, 8, false), CS);
        Cobol.move(d.getAbndRespcode() == null ? BigDecimal.ZERO : new BigDecimal(d.getAbndRespcode().toString()), Field.zoned(s, base + 54, 8, 0, true, true, true), CS);
        Cobol.move(d.getAbndResp2Code() == null ? BigDecimal.ZERO : new BigDecimal(d.getAbndResp2Code().toString()), Field.zoned(s, base + 63, 8, 0, true, true, true), CS);
        Cobol.move(d.getAbndSqlcode() == null ? BigDecimal.ZERO : new BigDecimal(d.getAbndSqlcode().toString()), Field.zoned(s, base + 72, 8, 0, true, true, true), CS);
        Cobol.move(d.getAbndFreeform() == null ? "" : d.getAbndFreeform(), Field.alphanumeric(s, base + 81, 600, false), CS);
    }

    private void fill_AbndprocDfhcommarea(AbndprocDfhcommarea d, Storage s, int base) {
        d.setAbndUtimeKey(Cobol.num(Field.packed(s, base + 0, 15, 0, true), CS).longValue());
        d.setAbndTasknoKey(Cobol.num(Field.zoned(s, base + 8, 4, 0, false, false, false), CS).intValue());
        d.setAbndApplid(Cobol.text(Field.alphanumeric(s, base + 12, 8, false), CS));
        d.setAbndTranid(Cobol.text(Field.alphanumeric(s, base + 20, 4, false), CS));
        d.setAbndDate(Cobol.text(Field.alphanumeric(s, base + 24, 10, false), CS));
        d.setAbndTime(Cobol.text(Field.alphanumeric(s, base + 34, 8, false), CS));
        d.setAbndCode(Cobol.text(Field.alphanumeric(s, base + 42, 4, false), CS));
        d.setAbndProgram(Cobol.text(Field.alphanumeric(s, base + 46, 8, false), CS));
        d.setAbndRespcode(Cobol.num(Field.zoned(s, base + 54, 8, 0, true, true, true), CS).intValue());
        d.setAbndResp2Code(Cobol.num(Field.zoned(s, base + 63, 8, 0, true, true, true), CS).intValue());
        d.setAbndSqlcode(Cobol.num(Field.zoned(s, base + 72, 8, 0, true, true, true), CS).intValue());
        d.setAbndFreeform(Cobol.text(Field.alphanumeric(s, base + 81, 600, false), CS));
    }

    private AbndprocDfhcommarea out_AbndprocDfhcommarea(Storage s, int base) {
        AbndprocDfhcommarea d = new AbndprocDfhcommarea();
        fill_AbndprocDfhcommarea(d, s, base);
        return d;
    }


    private final WsAbndAreaRepository wsAbndAreaRepository;
    private final DatasetResolver datasets;
    private final CobolFiles files;
    private final MainframeClock clock;

    public AbndprocService(WsAbndAreaRepository wsAbndAreaRepository, DatasetResolver datasets, CobolFiles files, MainframeClock clock) {
        this.wsAbndAreaRepository = wsAbndAreaRepository;
        this.datasets = datasets;
        this.files = files;
        this.clock = clock;
    }

    /** WORKING-STORAGE (and every storage) as its VALUE clauses set it: each entry point starts from here. */
    private void initialState() {
        System.arraycopy(IMAGE_s_WS_CICS_WORK_AREA, 0, s_WS_CICS_WORK_AREA.bytes, 0, IMAGE_s_WS_CICS_WORK_AREA.length);
        System.arraycopy(IMAGE_s_WS_ABND_AREA, 0, s_WS_ABND_AREA.bytes, 0, IMAGE_s_WS_ABND_AREA.length);
        System.arraycopy(IMAGE_s_DB2_DATE_REFORMAT, 0, s_DB2_DATE_REFORMAT.bytes, 0, IMAGE_s_DB2_DATE_REFORMAT.length);
        System.arraycopy(IMAGE_s_WS_ORIG_DATE, 0, s_WS_ORIG_DATE.bytes, 0, IMAGE_s_WS_ORIG_DATE.length);
        System.arraycopy(IMAGE_s_WS_ORIG_DATE_GRP_X, 0, s_WS_ORIG_DATE_GRP_X.bytes, 0, IMAGE_s_WS_ORIG_DATE_GRP_X.length);
        System.arraycopy(IMAGE_s_WS_PASSED_DATA, 0, s_WS_PASSED_DATA.bytes, 0, IMAGE_s_WS_PASSED_DATA.length);
        System.arraycopy(IMAGE_s_WS_SORT_DIV, 0, s_WS_SORT_DIV.bytes, 0, IMAGE_s_WS_SORT_DIV.length);
        System.arraycopy(IMAGE_s_CUSTOMER_KY, 0, s_CUSTOMER_KY.bytes, 0, IMAGE_s_CUSTOMER_KY.length);
        System.arraycopy(IMAGE_s_DFHCOMMAREA, 0, s_DFHCOMMAREA.bytes, 0, IMAGE_s_DFHCOMMAREA.length);
        System.arraycopy(IMAGE_s_DFHEIBLK, 0, s_DFHEIBLK.bytes, 0, IMAGE_s_DFHEIBLK.length);
        System.arraycopy(IMAGE_s_GG_RETURN_CODE, 0, s_GG_RETURN_CODE.bytes, 0, IMAGE_s_GG_RETURN_CODE.length);
        abndApplid = "        ";
        abndTranid = "    ";
        abndDate = "          ";
        abndTime = "        ";
        abndCode = "    ";
        abndProgram = "        ";
        abndFreeform = "                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        ";
        wsAbndKeyLen = 12L;
        db2DateRefYr = new BigDecimal("0");
        db2DateRefMnth = new BigDecimal("0");
        db2DateRefDay = new BigDecimal("0");
        dataStoreType = " ";
        wsEibtaskn12 = new BigDecimal("0");
        wsSqlcodeDisp = new BigDecimal("0");
        wsUTime = new BigDecimal("0");
        wsOrigDateDdX = "  ";
        wsOrigDateMmX = "  ";
        wsOrigDateYyyyX = "    ";
        wsTestKey = "    ";
        wsSortCode = new BigDecimal("0");
        wsCustomerRangeTop = " ";
        wsCustomerRangeMiddle = " ";
        wsCustomerRangeBottom = " ";
        wsSortDiv1 = "  ";
        wsSortDiv2 = "  ";
        wsSortDiv3 = "  ";
        requiredSortCode = new BigDecimal("0");
        requiredAccNum = new BigDecimal("0");
        proctranRidfld = 0L;
        sqlcodeDisplay = new BigDecimal("0");
        myAbendCode = "    ";
    }

    /** The program run on its own (no JCL step, no CICS task, no caller): the PROCEDURE DIVISION from its
     *  initial storage; RETURN-CODE. */
    public int runProgram() {
        initialState();
        try {
            runAll();
        } catch (Goback g) {
            // the program ended
        }
        return Cobol.num(ggReturnCode, CS).intValue();
    }

    /** One task of the program: the EIB and COMMAREA from the task, then the PROCEDURE DIVISION. */
    public void runTask(CicsTask task) {
        boolean truncBefore = Cobol.swapTruncBinary(true);  // TRUNC(STD)
        boolean pfdBefore = Cobol.swapNumprocPfd(false);  // NUMPROC(NOPFD)
        try {
            this.task = task;
            caBack = () -> { };
            handlers.clear();
            heldKey.clear();
            initialState();
            Cobol.move(task.transid(), eibtrnid, CS);
            Cobol.move(task.termid() == null ? "" : task.termid(), eibtrmid, CS);
            Cobol.store(eibtaskn, BigDecimal.valueOf(task.taskNumber()), false, CS);
            java.time.LocalDateTime now = task.now();
            Cobol.store(eibdate, BigDecimal.valueOf((now.getYear() - 1900) * 1000L + now.getDayOfYear()), false, CS);
            Cobol.store(eibtime, BigDecimal.valueOf(now.getHour() * 10000L + now.getMinute() * 100L + now.getSecond()), false, CS);
            switch (task.aid() == null ? "" : task.aid()) {
                default -> { }
            }
            Object ca = task.hasCommarea() ? task.commarea(Object.class) : null;
            int calen = 0;
            if (ca instanceof AbndprocDfhcommarea x) {
                in_AbndprocDfhcommarea(x, s_DFHCOMMAREA, 0);
                caBack = () -> fill_AbndprocDfhcommarea(x, s_DFHCOMMAREA, 0);
                calen = DetCics.eibCalen(task, 681);
            }
            s_DFHCOMMAREA.beyond = null;
            if (ca instanceof byte[] cb0) {
                byte[] cb = DetCics.commareaIn(cb0, CS);
                DetCics.loadCommarea(s_DFHCOMMAREA, cb);
                calen = DetCics.eibCalen(task, cb.length);
            }
            byte[] raw = task.linkArea();
            if (raw != null) {
                DetCics.loadCommarea(s_DFHCOMMAREA, raw);
                int keep = s_DFHCOMMAREA.bytes.length;
                Runnable typed = caBack;
                caBack = () -> { System.arraycopy(s_DFHCOMMAREA.bytes, 0, raw, 0, Math.min(raw.length, keep)); if (s_DFHCOMMAREA.beyond != null) { System.arraycopy(s_DFHCOMMAREA.beyond, 0, raw, keep, raw.length - keep); } typed.run(); };
            }
            byte[] caWhole = null;
            if (task.exactCommarea() && calen < s_DFHCOMMAREA.bytes.length) {
                caWhole = s_DFHCOMMAREA.bytes;
                s_DFHCOMMAREA.bytes = java.util.Arrays.copyOf(caWhole, calen);
                Runnable typed = caBack;
                byte[] whole = caWhole;
                caBack = () -> { DetCics.restoreCommarea(s_DFHCOMMAREA, whole); typed.run(); };
            }
            Cobol.store(eibcalen, BigDecimal.valueOf(calen), false, CS);
            try {
                try {
                    runAll();
                } catch (Goback g) {
                    // RETURN / XCTL / an abend ended the program
                }
            } catch (IndexOutOfBoundsException e) {
                if (caWhole == null) {
                    throw e;
                }
                throw new DetCics.PastFrom("COMMAREA past EIBCALEN (" + calen + " bytes): not modelled");
            } finally {
                if (caWhole != null) {
                    DetCics.restoreCommarea(s_DFHCOMMAREA, caWhole);
                }
            }
            if (!task.ended()) {
                caBack.run();
                task.returnTransid(null, null);  // a GOBACK is a RETURN
            }
        } finally {
            Cobol.swapTruncBinary(truncBefore);
            Cobol.swapNumprocPfd(pfdBefore);
        }
    }

    public AbndprocDfhcommarea handleLink(AbndprocDfhcommarea request) {
        CicsTask.Region region = CicsTask.region();
        CicsTask task = region.linked("ABNDPROC", request);
        region.run(task, "ABNDPROC", this::runTask);
        return request;
    }

    public AbndprocDfhcommarea handleLink(AbndprocDfhcommarea request, byte[] area) {
        CicsTask.Region region = CicsTask.region();
        CicsTask task = region.linked("ABNDPROC", request, area);
        region.run(task, "ABNDPROC", this::runTask);
        byte[] left = task.linkAreaView();
        lastLinkBytes = task.linkAreaTaken() && left != null ? java.util.Arrays.copyOf(left, left.length) : null;
        return request;
    }

    // @facade-helper: the bytes the last byte-carrying handleLink's program left in the COMMAREA
    private byte[] lastLinkBytes;

    /** The bytes the last byte-carrying handleLink's program left in the LINK COMMAREA (a copy; null: it
     *  took none -- its DTO is the COMMAREA). @facade-helper */
    public byte[] lastLinkBytes() { return DetCics.copyBytes(lastLinkBytes); }


    private static Dd dd(List<Dd> dds, String name) {
        return dds.stream().filter(d -> name.equals(d.name())).findFirst().orElse(null);
    }

    /** The batch entry. */
    public int runBatch(List<Dd> dds, String parm) {
        boolean truncBefore = Cobol.swapTruncBinary(true);  // TRUNC(STD)
        boolean pfdBefore = Cobol.swapNumprocPfd(false);  // NUMPROC(NOPFD)
        try {
            initialState();
            byte[] parmText = (parm == null ? "" : parm).getBytes(CS);
            s_DFHCOMMAREA.bytes[0] = (byte) (parmText.length >> 8);
            s_DFHCOMMAREA.bytes[1] = (byte) parmText.length;
            System.arraycopy(parmText, 0, s_DFHCOMMAREA.bytes, 2, Math.min(parmText.length, s_DFHCOMMAREA.bytes.length - 2));
            try {
                runAll();
            } catch (Goback g) {
                // the program ended
            }
            return Cobol.num(ggReturnCode, CS).intValue();
        } finally {
            Cobol.swapTruncBinary(truncBefore);
            Cobol.swapNumprocPfd(pfdBefore);
        }
    }

    /** The PROCEDURE DIVISION: its paragraphs in order (each falls into the next). */
    private void runAll() {
        a010();
        gmooh010();
    }

    /** PREMIERE. */
    private void premiere() {

    }

    /** A010. */
    private void a010() {
        // MOVE DFHCOMMAREA TO WS-ABND-AREA
        pack_wsAbndArea();
        Cobol.move(dfhcommarea, wsAbndArea, CS);
        unpack_wsAbndArea();
        // EXEC CICS WRITE FILE('ABNDFILE') FROM(WS-ABND-AREA) RIDFLD(ABND-VSAM-KEY) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
        pack_wsAbndArea();
        int resp1 = task.write("ABNDFILE".stripTrailing(), store("ABNDFILE".stripTrailing()).exists(DetCics.bytes(abndVsamKey)), () -> store("ABNDFILE".stripTrailing()).store(DetCics.bytes(wsAbndArea)));
        Cobol.store(eibresp, BigDecimal.valueOf(resp1), false, CS);
        Cobol.store(eibresp2, BigDecimal.valueOf(task.resp2()), false, CS);
        Cobol.store(wsCicsResp, BigDecimal.valueOf(resp1), false, CS);
        Cobol.store(wsCicsResp2, BigDecimal.valueOf(task.resp2()), false, CS);
        // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
        if (!(Cobol.num(wsCicsResp, CS).compareTo(D0) == 0)) {
            // DISPLAY '*********************************************'
            Sysout.display("*********************************************");
            // DISPLAY '**** Unable to write to the file ABNDFILE !!!'
            Sysout.display("**** Unable to write to the file ABNDFILE !!!");
            // DISPLAY 'RESP=' WS-CICS-RESP ' RESP2=' WS-CICS-RESP2
            Sysout.display("RESP=", Cobol.displayText(wsCicsResp, CS), " RESP2=", Cobol.displayText(wsCicsResp2, CS));
            // DISPLAY '*********************************************'
            Sysout.display("*********************************************");
            // EXEC CICS RETURN END-EXEC
            caBack.run();
            task.returnTransid(null, null);
            if (true) throw new Goback();
        }
        // PERFORM GET-ME-OUT-OF-HERE
        gmooh010();
    }

    /** A999. */
    private void a999() {
        // EXIT
    }

    /** GET-ME-OUT-OF-HERE. */
    private void getMeOutOfHere() {

    }

    /** GMOOH010. */
    private void gmooh010() {
        // EXEC CICS RETURN END-EXEC
        caBack.run();
        task.returnTransid(null, null);
        if (true) throw new Goback();
        // GOBACK
        if (true) throw new Goback();
    }

    /** GMOOH999. */
    private void gmooh999() {
        // EXIT
    }

}
