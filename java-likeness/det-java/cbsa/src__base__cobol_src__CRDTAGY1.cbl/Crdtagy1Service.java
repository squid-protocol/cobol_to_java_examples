// gitgalaxy-det-port: COBOL CRDTAGY1 (CRDTAGY1.cbl), translated by rule, statement for statement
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
import java.math.BigDecimal;
import java.nio.charset.Charset;
import java.util.Base64;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * CRDTAGY1: a deterministic port (gitgalaxy/tools/cobol_to_java/det). Storage is the program's own bytes;
 * each statement is the runtime's (cobolrt) rule for it; untranslated statements throw Hole.
 * Statements: 44, translated 44, holes 0.
 */
@Service
public class Crdtagy1Service extends DetProgram implements Crdtagy1ServicePort {

    private static final Charset CS = Cobol.recordCharset(CobolRecords.charset());
    public static final String COBOLRT_VERSION = "0.1.0";
    public static final CobolProfile PROFILE = new CobolProfile(CobolProfile.TruncMode.STD, CobolProfile.NumprocMode.NOPFD, CobolProfile.ArithMode.COMPAT, false, false, false, "IBM037", CobolProfile.ZonedataMode.PFD);
    private static final BigDecimal D2 = new BigDecimal("2");
    private static final BigDecimal D0 = new BigDecimal("0");
    private static final BigDecimal D998 = new BigDecimal("998");
    private final Cobol.Dc DC_1 = new Cobol.Dc("1");

    private static final byte[] IMAGE_s_WS_CONT_IN = Base64.getDecoder().decode(String.join("",
            "ICAgIDAwMDAwMDAwMDAwMDAwMDAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMCAg"));
    private static final byte[] IMAGE_s_WS_CICS_WORK_AREA = Base64.getDecoder().decode(String.join("",
            "AAAAAAAAAAA="));
    private static final byte[] IMAGE_s_WS_CONTAINER_LEN = Base64.getDecoder().decode(String.join("",
            "AAAAAA=="));
    private static final byte[] IMAGE_s_WS_SEED = Base64.getDecoder().decode(String.join("",
            "AAAAAAAAAAA="));
    private static final byte[] IMAGE_s_WS_U_TIME = Base64.getDecoder().decode(String.join("",
            "AAAAAAAAAAw="));
    private static final byte[] IMAGE_s_WS_ORIG_DATE = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_WS_ORIG_DATE_GRP_X = Base64.getDecoder().decode(String.join("",
            "ICAuICAuICAgIA=="));
    private static final byte[] IMAGE_s_WS_TIME_DATA = Base64.getDecoder().decode(String.join("",
            "MDAwMDAw"));
    private static final byte[] IMAGE_s_ABNDINFO_REC = Base64.getDecoder().decode(String.join("",
            "AAAAAAAAAAwwMDAwICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgKzAwMDAwMDAwKzAwMDAwMDAwKzAwMDAwMDAwICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_DFHEIBLK = Base64.getDecoder().decode(String.join("",
            "AAAADAAAAAwgICAgAAAADCAgICAAAAAAAAAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgIAAAAAAAAAAAIA=="));
    private static final byte[] IMAGE_s_GG_RETURN_CODE = Base64.getDecoder().decode(String.join("",
            "AAA="));
    private final Storage s_WS_CONT_IN = new Storage(IMAGE_s_WS_CONT_IN.length);
    private final Storage s_WS_CICS_WORK_AREA = new Storage(IMAGE_s_WS_CICS_WORK_AREA.length);
    private final Storage s_WS_CONTAINER_LEN = new Storage(IMAGE_s_WS_CONTAINER_LEN.length);
    private final Storage s_WS_SEED = new Storage(IMAGE_s_WS_SEED.length);
    private final Storage s_WS_U_TIME = new Storage(IMAGE_s_WS_U_TIME.length);
    private final Storage s_WS_ORIG_DATE = new Storage(IMAGE_s_WS_ORIG_DATE.length);
    private final Storage s_WS_ORIG_DATE_GRP_X = new Storage(IMAGE_s_WS_ORIG_DATE_GRP_X.length);
    private final Storage s_WS_TIME_DATA = new Storage(IMAGE_s_WS_TIME_DATA.length);
    private final Storage s_ABNDINFO_REC = new Storage(IMAGE_s_ABNDINFO_REC.length);
    private final Storage s_DFHEIBLK = new Storage(IMAGE_s_DFHEIBLK.length);
    private final Storage s_GG_RETURN_CODE = new Storage(IMAGE_s_GG_RETURN_CODE.length);

    private final Field wsContIn = Field.group(s_WS_CONT_IN, 0, 261);
    private final Field wsContInKey = Field.group(s_WS_CONT_IN, 4, 16);
    private final Field wsContInSortcode = Field.zoned(s_WS_CONT_IN, 4, 6, 0, false, false, false);
    private final Field wsContInNumber = Field.zoned(s_WS_CONT_IN, 10, 10, 0, false, false, false);
    private final Field wsContInDateOfBirth = Field.zoned(s_WS_CONT_IN, 240, 8, 0, false, false, false);
    private final Field wsContInDobGroup = Field.group(s_WS_CONT_IN, 240, 8);
    private final Field wsContInBirthDay = Field.zoned(s_WS_CONT_IN, 240, 2, 0, false, false, false);
    private final Field wsContInBirthMonth = Field.zoned(s_WS_CONT_IN, 242, 2, 0, false, false, false);
    private final Field wsContInBirthYear = Field.zoned(s_WS_CONT_IN, 244, 4, 0, false, false, false);
    private final Field wsContInCreditScore = Field.zoned(s_WS_CONT_IN, 248, 3, 0, false, false, false);
    private final Field wsContInCsReviewDate = Field.zoned(s_WS_CONT_IN, 251, 8, 0, false, false, false);
    private final Field wsCicsWorkArea = Field.group(s_WS_CICS_WORK_AREA, 0, 8);
    private final Field wsCicsResp = Field.binary(s_WS_CICS_WORK_AREA, 0, 8, 0, true, false);
    private final Field wsCicsResp2 = Field.binary(s_WS_CICS_WORK_AREA, 4, 8, 0, true, false);
    private final Field wsContainerLen = Field.binary(s_WS_CONTAINER_LEN, 0, 8, 0, true, false);
    private final Field wsSeed = Field.binary(s_WS_SEED, 0, 15, 0, true, false);
    private final Field wsUTime = Field.packed(s_WS_U_TIME, 0, 15, 0, true);
    private final Field wsOrigDate = Field.alphanumeric(s_WS_ORIG_DATE, 0, 10, false);
    private final Field wsOrigDateGrp = Field.group(s_WS_ORIG_DATE, 0, 10);
    private final Field wsOrigDateDd = Field.zoned(s_WS_ORIG_DATE, 0, 2, 0, false, false, false);
    private final Field filler31 = Field.alphanumeric(s_WS_ORIG_DATE, 2, 1, false);
    private final Field wsOrigDateMm = Field.zoned(s_WS_ORIG_DATE, 3, 2, 0, false, false, false);
    private final Field filler33 = Field.alphanumeric(s_WS_ORIG_DATE, 5, 1, false);
    private final Field wsOrigDateYyyy = Field.zoned(s_WS_ORIG_DATE, 6, 4, 0, false, false, false);
    private final Field wsOrigDateGrpX = Field.group(s_WS_ORIG_DATE_GRP_X, 0, 10);
    private final Field filler37 = Field.alphanumeric(s_WS_ORIG_DATE_GRP_X, 2, 1, false);
    private final Field filler39 = Field.alphanumeric(s_WS_ORIG_DATE_GRP_X, 5, 1, false);
    private final Field wsTimeData = Field.group(s_WS_TIME_DATA, 0, 6);
    private final Field wsTimeNow = Field.zoned(s_WS_TIME_DATA, 0, 6, 0, false, false, false);
    private final Field wsTimeNowGrp = Field.group(s_WS_TIME_DATA, 0, 6);
    private final Field wsTimeNowGrpHh = Field.zoned(s_WS_TIME_DATA, 0, 2, 0, false, false, false);
    private final Field wsTimeNowGrpMm = Field.zoned(s_WS_TIME_DATA, 2, 2, 0, false, false, false);
    private final Field wsTimeNowGrpSs = Field.zoned(s_WS_TIME_DATA, 4, 2, 0, false, false, false);
    private final Field abndinfoRec = Field.group(s_ABNDINFO_REC, 0, 681);
    private final Field abndVsamKey = Field.group(s_ABNDINFO_REC, 0, 12);
    private final Field abndUtimeKey = Field.packed(s_ABNDINFO_REC, 0, 15, 0, true);
    private final Field abndTasknoKey = Field.zoned(s_ABNDINFO_REC, 8, 4, 0, false, false, false);
    private final Field abndApplid = Field.alphanumeric(s_ABNDINFO_REC, 12, 8, false);
    private final Field abndTranid = Field.alphanumeric(s_ABNDINFO_REC, 20, 4, false);
    private final Field abndDate = Field.alphanumeric(s_ABNDINFO_REC, 24, 10, false);
    private final Field abndTime = Field.alphanumeric(s_ABNDINFO_REC, 34, 8, false);
    private final Field abndCode = Field.alphanumeric(s_ABNDINFO_REC, 42, 4, false);
    private final Field abndProgram = Field.alphanumeric(s_ABNDINFO_REC, 46, 8, false);
    private final Field abndRespcode = Field.zoned(s_ABNDINFO_REC, 54, 8, 0, true, true, true);
    private final Field abndResp2code = Field.zoned(s_ABNDINFO_REC, 63, 8, 0, true, true, true);
    private final Field abndSqlcode = Field.zoned(s_ABNDINFO_REC, 72, 8, 0, true, true, true);
    private final Field abndFreeform = Field.alphanumeric(s_ABNDINFO_REC, 81, 600, false);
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
    private BigDecimal sortcode;  // SORTCODE PIC 9(6) DISPLAY
    private String wsContInEyecatcher;  // WS-CONT-IN-EYECATCHER PIC X(4)
    private String wsContInName;  // WS-CONT-IN-NAME PIC X(60)
    private String wsContInAddress;  // WS-CONT-IN-ADDRESS PIC X(160)
    private String wsContInSuccess;  // WS-CONT-IN-SUCCESS PIC X
    private String wsContInFailCode;  // WS-CONT-IN-FAIL-CODE PIC X
    private String wsOrigDateDdX;  // WS-ORIG-DATE-DD-X PIC XX
    private String wsOrigDateMmX;  // WS-ORIG-DATE-MM-X PIC XX
    private String wsOrigDateYyyyX;  // WS-ORIG-DATE-YYYY-X PIC X(4)
    private String wsAbendPgm;  // WS-ABEND-PGM PIC X(8)
    /** WS-CONT-IN's bytes, its typed fields written into them first. */
    private Field pack_wsContIn() {
        Cobol.putText(Field.alphanumeric(s_WS_CONT_IN, 0, 4, false), wsContInEyecatcher, CS);
        Cobol.putText(Field.alphanumeric(s_WS_CONT_IN, 20, 60, false), wsContInName, CS);
        Cobol.putText(Field.alphanumeric(s_WS_CONT_IN, 80, 160, false), wsContInAddress, CS);
        Cobol.putText(Field.alphanumeric(s_WS_CONT_IN, 259, 1, false), wsContInSuccess, CS);
        Cobol.putText(Field.alphanumeric(s_WS_CONT_IN, 260, 1, false), wsContInFailCode, CS);
        return wsContIn;
    }

    /** WS-CONT-IN's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_wsContIn() {
        wsContInEyecatcher = Cobol.text(Field.alphanumeric(s_WS_CONT_IN, 0, 4, false), CS);
        wsContInName = Cobol.text(Field.alphanumeric(s_WS_CONT_IN, 20, 60, false), CS);
        wsContInAddress = Cobol.text(Field.alphanumeric(s_WS_CONT_IN, 80, 160, false), CS);
        wsContInSuccess = Cobol.text(Field.alphanumeric(s_WS_CONT_IN, 259, 1, false), CS);
        wsContInFailCode = Cobol.text(Field.alphanumeric(s_WS_CONT_IN, 260, 1, false), CS);
    }


    private CicsTask task;
    private final java.util.Map<String, Integer> handlers = new java.util.HashMap<>();
    private final java.util.Map<String, DetCics.Store<?>> stores = new java.util.HashMap<>();
    private final java.util.Map<String, byte[]> heldKey = new java.util.HashMap<>();
    /** Writes the COMMAREA's bytes back into the object the task carries (a LINKed program's is its caller's). */
    private Runnable caBack = () -> { };

    /** The program ends because of an abend: a LINKed program's COMMAREA writes stay its caller's. */
    private Goback abended() { return DetCics.abended(task, caBack, Goback::new); }

    private <E> DetCics.Store<E> store(String name) { return DetCics.noStore(task, name, CS); }

    private static final java.util.Map<String, Integer> PARAGRAPHS = java.util.Map.ofEntries(
            java.util.Map.entry("PTD999", 8),
            java.util.Map.entry("PTD010", 7),
            java.util.Map.entry("POPULATE-TIME-DATE", 6),
            java.util.Map.entry("GMOFH999", 5),
            java.util.Map.entry("GMOFH010", 4),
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

    private final Funcs.Random funcRandom = new Funcs.Random();

    private final DatasetResolver datasets;
    private final CobolFiles files;
    private final MainframeClock clock;

    public Crdtagy1Service(DatasetResolver datasets, CobolFiles files, MainframeClock clock) {
        this.datasets = datasets;
        this.files = files;
        this.clock = clock;
    }

    /** WORKING-STORAGE (and every storage) as its VALUE clauses set it: each entry point starts from here. */
    private void initialState() {
        System.arraycopy(IMAGE_s_WS_CONT_IN, 0, s_WS_CONT_IN.bytes, 0, IMAGE_s_WS_CONT_IN.length);
        System.arraycopy(IMAGE_s_WS_CICS_WORK_AREA, 0, s_WS_CICS_WORK_AREA.bytes, 0, IMAGE_s_WS_CICS_WORK_AREA.length);
        System.arraycopy(IMAGE_s_WS_CONTAINER_LEN, 0, s_WS_CONTAINER_LEN.bytes, 0, IMAGE_s_WS_CONTAINER_LEN.length);
        System.arraycopy(IMAGE_s_WS_SEED, 0, s_WS_SEED.bytes, 0, IMAGE_s_WS_SEED.length);
        System.arraycopy(IMAGE_s_WS_U_TIME, 0, s_WS_U_TIME.bytes, 0, IMAGE_s_WS_U_TIME.length);
        System.arraycopy(IMAGE_s_WS_ORIG_DATE, 0, s_WS_ORIG_DATE.bytes, 0, IMAGE_s_WS_ORIG_DATE.length);
        System.arraycopy(IMAGE_s_WS_ORIG_DATE_GRP_X, 0, s_WS_ORIG_DATE_GRP_X.bytes, 0, IMAGE_s_WS_ORIG_DATE_GRP_X.length);
        System.arraycopy(IMAGE_s_WS_TIME_DATA, 0, s_WS_TIME_DATA.bytes, 0, IMAGE_s_WS_TIME_DATA.length);
        System.arraycopy(IMAGE_s_ABNDINFO_REC, 0, s_ABNDINFO_REC.bytes, 0, IMAGE_s_ABNDINFO_REC.length);
        System.arraycopy(IMAGE_s_DFHEIBLK, 0, s_DFHEIBLK.bytes, 0, IMAGE_s_DFHEIBLK.length);
        System.arraycopy(IMAGE_s_GG_RETURN_CODE, 0, s_GG_RETURN_CODE.bytes, 0, IMAGE_s_GG_RETURN_CODE.length);
        sortcode = new BigDecimal("987654");
        wsContInEyecatcher = "    ";
        wsContInName = "                                                            ";
        wsContInAddress = "                                                                                                                                                                ";
        wsContInSuccess = " ";
        wsContInFailCode = " ";
        wsOrigDateDdX = "  ";
        wsOrigDateMmX = "  ";
        wsOrigDateYyyyX = "    ";
        wsAbendPgm = "ABNDPROC";
        funcRandom.reset();
        DC_1.reset();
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
            if (ca instanceof AbndprocDfhcommarea) {
                calen = DetCics.eibCalen(task, 681);
            } else if (ca instanceof AcctctrlDfhcommarea) {
                calen = DetCics.eibCalen(task, 98);
            } else if (ca instanceof Bnk1cacWsCommArea) {
                calen = DetCics.eibCalen(task, 32);
            } else if (ca instanceof Bnk1tfnWsCommarea) {
                calen = DetCics.eibCalen(task, 28);
            } else if (ca instanceof BnkmenuCommunicationArea) {
                calen = DetCics.eibCalen(task, 1);
            } else if (ca instanceof Crdtagy1WsContIn) {
                calen = DetCics.eibCalen(task, 261);
            } else if (ca instanceof CreaccDfhcommarea) {
                calen = DetCics.eibCalen(task, 100);
            } else if (ca instanceof DelaccDfhcommarea) {
                calen = DetCics.eibCalen(task, 134);
            } else if (ca instanceof DelcusDfhcommarea) {
                calen = DetCics.eibCalen(task, 261);
            } else if (ca instanceof InqaccDfhcommarea) {
                calen = DetCics.eibCalen(task, 107);
            } else if (ca instanceof InqacccuDfhcommarea) {
                calen = DetCics.eibCalen(task, 1985);
            } else if (ca instanceof InqcustDfhcommarea) {
                calen = DetCics.eibCalen(task, 269);
            } else if (ca instanceof UpdcustDfhcommarea) {
                calen = DetCics.eibCalen(task, 261);
            }
            if (calen == 0 && task.linkArea() != null) {
                calen = DetCics.eibCalen(task, task.linkArea().length);
            }
            Cobol.store(eibcalen, BigDecimal.valueOf(calen), false, CS);
            try {
                runAll();
            } catch (Goback g) {
                // RETURN / XCTL / an abend ended the program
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

    public Crdtagy1ChannelOut handleTransaction(String transid, Crdtagy1ChannelIn request) {
        throw new UnsupportedOperationException("handleTransaction: the program has no task facade (a channel program); it runs as runTask");
    }


    private static Dd dd(List<Dd> dds, String name) {
        return dds.stream().filter(d -> name.equals(d.name())).findFirst().orElse(null);
    }

    /** The batch entry. */
    public int runBatch(List<Dd> dds, String parm) {
        boolean truncBefore = Cobol.swapTruncBinary(true);  // TRUNC(STD)
        boolean pfdBefore = Cobol.swapNumprocPfd(false);  // NUMPROC(NOPFD)
        try {
            initialState();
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
        gmofh010();
        ptd010();
    }

    /** PREMIERE. */
    private void premiere() {

    }

    /** A010. */
    private void a010() {
        // MOVE 'CIPA ' TO WS-CONTAINER-NAME
        String wsContainerName = "CIPA            ";
        // MOVE 'CIPCREDCHANN ' TO WS-CHANNEL-NAME
        String wsChannelName = "CIPCREDCHANN    ";
        // MOVE EIBTASKN TO WS-SEED
        Cobol.move(eibtaskn, wsSeed, CS);
        // COMPUTE WS-DELAY-AMT = ((3 - 1) * FUNCTION RANDOM(WS-SEED)) + 1
        BigDecimal v1 = Cobol.add(D2.multiply(funcRandom.next(Cobol.num(wsSeed, CS))), DC_1);
        long wsDelayAmt = Cobol.binary(v1, 8, true, false, CS);
        // EXEC CICS DELAY FOR SECONDS(WS-DELAY-AMT) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
        int[] planned2 = task.planned("DELAY", "-");
        if (planned2[0] == 0) planned2 = task.delayOrInvreq(CicsTask.delayMillis(null, null, null, Long.valueOf(BigDecimal.valueOf(wsDelayAmt).intValue()), null), CicsTask.delayRange(null, null, null, Long.valueOf(BigDecimal.valueOf(wsDelayAmt).intValue()), null), "DELAY out of range");
        Cobol.store(eibresp, BigDecimal.valueOf(planned2[0]), false, CS);
        Cobol.store(eibresp2, BigDecimal.valueOf(planned2[1]), false, CS);
        Cobol.store(wsCicsResp, BigDecimal.valueOf(planned2[0]), false, CS);
        Cobol.store(wsCicsResp2, BigDecimal.valueOf(planned2[1]), false, CS);
        // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
        if (!(Cobol.num(wsCicsResp, CS).compareTo(D0) == 0)) {
            // INITIALIZE ABNDINFO-REC
            Cobol.moveFigurative(Figurative.ZEROS, Field.packed(abndinfoRec.storage(), abndinfoRec.offset() + 0, 15, 0, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(abndinfoRec.storage(), abndinfoRec.offset() + 8, 4, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(abndinfoRec.storage(), abndinfoRec.offset() + 12, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(abndinfoRec.storage(), abndinfoRec.offset() + 20, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(abndinfoRec.storage(), abndinfoRec.offset() + 24, 10, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(abndinfoRec.storage(), abndinfoRec.offset() + 34, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(abndinfoRec.storage(), abndinfoRec.offset() + 42, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(abndinfoRec.storage(), abndinfoRec.offset() + 46, 8, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(abndinfoRec.storage(), abndinfoRec.offset() + 54, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(abndinfoRec.storage(), abndinfoRec.offset() + 63, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(abndinfoRec.storage(), abndinfoRec.offset() + 72, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(abndinfoRec.storage(), abndinfoRec.offset() + 81, 600, false), CS);
            // MOVE EIBRESP TO ABND-RESPCODE
            Cobol.move(eibresp, abndRespcode, CS);
            // MOVE EIBRESP2 TO ABND-RESP2CODE
            Cobol.move(eibresp2, abndResp2code, CS);
            // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
            DetCics.putText(abndApplid, task.assignApplid(), CS);
            // MOVE EIBTASKN TO ABND-TASKNO-KEY
            Cobol.move(eibtaskn, abndTasknoKey, CS);
            // MOVE EIBTRNID TO ABND-TRANID
            Cobol.move(eibtrnid, abndTranid, CS);
            // PERFORM POPULATE-TIME-DATE
            ptd010();
            // MOVE WS-ORIG-DATE TO ABND-DATE
            Cobol.move(wsOrigDate, abndDate, CS);
            // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
            Cobol.string(abndTime, null, CS, Cobol.StringPart.size(wsTimeNowGrpHh), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(wsTimeNowGrpMm), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(wsTimeNowGrpMm));
            // MOVE WS-U-TIME TO ABND-UTIME-KEY
            Cobol.move(wsUTime, abndUtimeKey, CS);
            // MOVE 'PLOP' TO ABND-CODE
            Cobol.move("PLOP", abndCode, CS);
            // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
            DetCics.putText(abndProgram, "CRDTAGY1", CS);
            // MOVE ZEROS TO ABND-SQLCODE
            Cobol.moveFigurative(Figurative.ZEROS, abndSqlcode, CS);
            // STRING 'A010 - *** The delay messed up! ***' DELIMITED BY SIZE, ' EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY
            Cobol.string(abndFreeform, null, CS, Cobol.StringPart.size("A010  - *** The delay messed up! ***", CS), Cobol.StringPart.size(" EIBRESP=", CS), Cobol.StringPart.size(abndRespcode), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(abndResp2code));
            // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
            Storage cw5 = Cobol.commarea(abndinfoRec, 681);
            AbndprocDfhcommarea ca4 = out_AbndprocDfhcommarea(Cobol.commarea(abndinfoRec, 681), 0);
            String lr3 = task.link(wsAbendPgm.strip(), ca4, 681, cw5.bytes);
            if ("NORMAL".equals(lr3)) {
                if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca4, cw5, 0); }
                Cobol.commareaBack(cw5, abndinfoRec);
            }
            String exit6 = task.abendExit();
            if (exit6 != null) throw new IllegalStateException("a HANDLE exit in a program without HANDLE");
            if (task.ended()) throw abended();
            Cobol.store(eibresp, BigDecimal.valueOf(DetCics.resp(lr3)), false, CS);
            Cobol.store(eibresp2, BigDecimal.valueOf(task.transferResp2()), false, CS);
            if (DetCics.resp(lr3) != 0) {
                int to = condition(DetCics.condition(DetCics.resp(lr3)));
                if (to >= 0) throw new IllegalStateException("a HANDLE exit in a program without HANDLE");
            }
            // DISPLAY '*** The delay messed up ! ***'
            Sysout.display("*** The delay messed up ! ***");
            // EXEC CICS ABEND ABCODE('PLOP') END-EXEC
            String exit7 = task.abend("PLOP".strip());
            if (exit7 == null) throw abended();
            if (true) throw new IllegalStateException("a HANDLE exit in a program without HANDLE");
        }
        // COMPUTE WS-CONTAINER-LEN = LENGTH OF WS-CONT-IN
        BigDecimal v8 = BigDecimal.valueOf(261);
        Cobol.store(wsContainerLen, v8, false, CS);
        // EXEC CICS GET CONTAINER(WS-CONTAINER-NAME) CHANNEL(WS-CHANNEL-NAME) INTO(WS-CONT-IN) FLENGTH(WS-CONTAINER-LEN) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2)
        pack_wsContIn();
        CicsTask.ContainerResult cont9 = task.getContainer(wsChannelName.strip(), wsContainerName.strip(), DetCics.containerLimit(wsContIn, Cobol.num(wsContainerLen, CS).intValue()));
        if (cont9.data() != null) DetCics.put(wsContIn, cont9.data());
        if (cont9.length() >= 0) Cobol.store(wsContainerLen, BigDecimal.valueOf(cont9.length()), false, CS);
        Cobol.store(eibresp, BigDecimal.valueOf(DetCics.resp(cont9.resp())), false, CS);
        Cobol.store(eibresp2, BigDecimal.valueOf(cont9.resp2()), false, CS);
        Cobol.store(wsCicsResp, BigDecimal.valueOf(DetCics.resp(cont9.resp())), false, CS);
        Cobol.store(wsCicsResp2, BigDecimal.valueOf(cont9.resp2()), false, CS);
        unpack_wsContIn();
        // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
        if (!(Cobol.num(wsCicsResp, CS).compareTo(D0) == 0)) {
            // DISPLAY 'CRDTAGY1 - UNABLE TO GET CONTAINER. RESP=' WS-CICS-RESP ', RESP2=' WS-CICS-RESP2
            Sysout.display("CRDTAGY1 - UNABLE TO GET CONTAINER. RESP=", Cobol.displayText(wsCicsResp, CS), ", RESP2=", Cobol.displayText(wsCicsResp2, CS));
            // DISPLAY 'CONTAINER=' WS-CONTAINER-NAME ' CHANNEL=' WS-CHANNEL-NAME ' FLENGTH=' WS-CONTAINER-LEN
            Sysout.display("CONTAINER=", wsContainerName, " CHANNEL=", wsChannelName, " FLENGTH=", Cobol.displayText(wsContainerLen, CS));
            // PERFORM GET-ME-OUT-OF-HERE
            gmofh010();
        }
        // COMPUTE WS-NEW-CREDSCORE = ((999 - 1) * FUNCTION RANDOM) + 1
        BigDecimal v10 = Cobol.add(D998.multiply(funcRandom.next()), DC_1);
        BigDecimal wsNewCredscore = Cobol.zoned(v10, 3, 0, false, false, CS);
        // MOVE WS-NEW-CREDSCORE TO WS-CONT-IN-CREDIT-SCORE
        Cobol.move(wsNewCredscore, wsContInCreditScore, CS);
        // COMPUTE WS-CONTAINER-LEN = LENGTH OF WS-CONT-IN
        BigDecimal v11 = BigDecimal.valueOf(261);
        Cobol.store(wsContainerLen, v11, false, CS);
        // EXEC CICS PUT CONTAINER(WS-CONTAINER-NAME) FROM(WS-CONT-IN) FLENGTH(WS-CONTAINER-LEN) CHANNEL(WS-CHANNEL-NAME) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2)
        pack_wsContIn();
        int flen13 = Cobol.num(wsContainerLen, CS).intValue();
        CicsTask.ContainerResult cont12 = task.putContainer(wsChannelName.strip(), wsContainerName.strip(), DetCics.containerData(wsContIn, flen13), flen13, null, false);
        Cobol.store(eibresp, BigDecimal.valueOf(DetCics.resp(cont12.resp())), false, CS);
        Cobol.store(eibresp2, BigDecimal.valueOf(cont12.resp2()), false, CS);
        Cobol.store(wsCicsResp, BigDecimal.valueOf(DetCics.resp(cont12.resp())), false, CS);
        Cobol.store(wsCicsResp2, BigDecimal.valueOf(cont12.resp2()), false, CS);
        // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
        if (!(Cobol.num(wsCicsResp, CS).compareTo(D0) == 0)) {
            // DISPLAY 'CRDTAGY1 - UNABLE TO PUT CONTAINER. RESP=' WS-CICS-RESP ', RESP2=' WS-CICS-RESP2
            Sysout.display("CRDTAGY1 - UNABLE TO PUT CONTAINER. RESP=", Cobol.displayText(wsCicsResp, CS), ", RESP2=", Cobol.displayText(wsCicsResp2, CS));
            // DISPLAY 'CONTAINER=' WS-CONTAINER-NAME ' CHANNEL=' WS-CHANNEL-NAME ' FLENGTH=' WS-CONTAINER-LEN
            Sysout.display("CONTAINER=", wsContainerName, " CHANNEL=", wsChannelName, " FLENGTH=", Cobol.displayText(wsContainerLen, CS));
            // PERFORM GET-ME-OUT-OF-HERE
            gmofh010();
        }
        // PERFORM GET-ME-OUT-OF-HERE
        gmofh010();
    }

    /** A999. */
    private void a999() {
        // EXIT
    }

    /** GET-ME-OUT-OF-HERE. */
    private void getMeOutOfHere() {

    }

    /** GMOFH010. */
    private void gmofh010() {
        // EXEC CICS RETURN END-EXEC
        caBack.run();
        task.returnTransid(null, null);
        if (true) throw new Goback();
    }

    /** GMOFH999. */
    private void gmofh999() {
        // EXIT
    }

    /** POPULATE-TIME-DATE. */
    private void populateTimeDate() {

    }

    /** PTD010. */
    private void ptd010() {
        // EXEC CICS ASKTIME ABSTIME(WS-U-TIME) END-EXEC
        Cobol.store(wsUTime, BigDecimal.valueOf(task.asktime()), false, CS);
        // EXEC CICS FORMATTIME ABSTIME(WS-U-TIME) DDMMYYYY(WS-ORIG-DATE) TIME(WS-TIME-NOW) DATESEP END-EXEC
        Cobol.move(CicsTask.formatDate(Cobol.num(wsUTime, CS).longValue(), "DDMMYYYY", "/"), wsOrigDate, CS);
        Cobol.move(CicsTask.formatTime(Cobol.num(wsUTime, CS).longValue(), ""), wsTimeNow, CS);
    }

    /** PTD999. */
    private void ptd999() {
        // EXIT
    }

}
