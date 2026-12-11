// gitgalaxy-det-port: COBOL CUSTCTRL (CUSTCTRL.cbl), translated by rule, statement for statement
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
import com.gitgalaxy.modernized.repository.vsam.OutputDataRepository;
import java.math.BigDecimal;
import java.nio.charset.Charset;
import java.util.Base64;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * CUSTCTRL: a deterministic port (gitgalaxy/tools/cobol_to_java/det). Storage is the program's own bytes;
 * each statement is the runtime's (cobolrt) rule for it; untranslated statements throw Hole.
 * Statements: 21, translated 21, holes 0.
 */
@Service
public class CustctrlService extends DetProgram implements CustctrlServicePort {

    private static final Charset CS = Cobol.recordCharset(CobolRecords.charset());
    public static final String COBOLRT_VERSION = "0.1.0";
    public static final CobolProfile PROFILE = new CobolProfile(CobolProfile.TruncMode.STD, CobolProfile.NumprocMode.NOPFD, CobolProfile.ArithMode.COMPAT, false, false, false, "IBM037", CobolProfile.ZonedataMode.PFD);
    private static final BigDecimal D1 = new BigDecimal("1");
    private static final BigDecimal D100 = new BigDecimal("100");

    private static final byte[] IMAGE_s_SYSIDERR_RETRY = Base64.getDecoder().decode(String.join("",
            "MDAw"));
    private static final byte[] IMAGE_s_CUSTOMER_KY = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDAwMDAwMDAwMA=="));
    private static final byte[] IMAGE_s_WS_PASSED_DATA = Base64.getDecoder().decode(String.join("",
            "ICAgIDAwMDAwMCAgIA=="));
    private static final byte[] IMAGE_s_WS_SORT_DIV = Base64.getDecoder().decode(String.join("",
            "ICAgICAg"));
    private static final byte[] IMAGE_s_CUSTOMER_KY2 = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDAwMDAwMDAwMA=="));
    private static final byte[] IMAGE_s_SQLCA = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAAAAAAAAAAAAAAICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAICAgICAgICAgICAgICAgIA=="));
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
    private static final byte[] IMAGE_s_DFHCOMMAREA = Base64.getDecoder().decode(String.join("",
            "ICAgIDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMCAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA",
            "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA",
            "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA",
            "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA",
            "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA",
            "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA",
            "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA="));
    private static final byte[] IMAGE_s_DFHEIBLK = Base64.getDecoder().decode(String.join("",
            "AAAADAAAAAwgICAgAAAADCAgICAAAAAAAAAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgIAAAAAAAAAAAIA=="));
    private static final byte[] IMAGE_s_GG_RETURN_CODE = Base64.getDecoder().decode(String.join("",
            "AAA="));
    private final Storage s_SYSIDERR_RETRY = new Storage(IMAGE_s_SYSIDERR_RETRY.length);
    private final Storage s_CUSTOMER_KY = new Storage(IMAGE_s_CUSTOMER_KY.length);
    private final Storage s_WS_PASSED_DATA = new Storage(IMAGE_s_WS_PASSED_DATA.length);
    private final Storage s_WS_SORT_DIV = new Storage(IMAGE_s_WS_SORT_DIV.length);
    private final Storage s_CUSTOMER_KY2 = new Storage(IMAGE_s_CUSTOMER_KY2.length);
    private final Storage s_SQLCA = new Storage(IMAGE_s_SQLCA.length);
    private final Storage s_WS_U_TIME = new Storage(IMAGE_s_WS_U_TIME.length);
    private final Storage s_WS_ORIG_DATE = new Storage(IMAGE_s_WS_ORIG_DATE.length);
    private final Storage s_WS_ORIG_DATE_GRP_X = new Storage(IMAGE_s_WS_ORIG_DATE_GRP_X.length);
    private final Storage s_WS_TIME_DATA = new Storage(IMAGE_s_WS_TIME_DATA.length);
    private final Storage s_ABNDINFO_REC = new Storage(IMAGE_s_ABNDINFO_REC.length);
    private final Storage s_DFHCOMMAREA = new Storage(IMAGE_s_DFHCOMMAREA.length);
    private final Storage s_DFHEIBLK = new Storage(IMAGE_s_DFHEIBLK.length);
    private final Storage s_GG_RETURN_CODE = new Storage(IMAGE_s_GG_RETURN_CODE.length);

    private final Field sysiderrRetry = Field.zoned(s_SYSIDERR_RETRY, 0, 3, 0, false, false, false);
    private final Field customerKy = Field.group(s_CUSTOMER_KY, 0, 16);
    private final Field wsPassedData = Field.group(s_WS_PASSED_DATA, 0, 13);
    private final Field wsCustomerRange = Field.group(s_WS_PASSED_DATA, 10, 3);
    private final Field wsSortDiv = Field.group(s_WS_SORT_DIV, 0, 6);
    private final Field customerKy2 = Field.group(s_CUSTOMER_KY2, 0, 16);
    private final Field requiredSortCode2 = Field.zoned(s_CUSTOMER_KY2, 0, 6, 0, false, false, false);
    private final Field requiredCustNumber2 = Field.zoned(s_CUSTOMER_KY2, 6, 10, 0, false, false, false);
    private final Field customerKy2Bytes = Field.alphanumeric(s_CUSTOMER_KY2, 0, 16, false);
    private final Field sqlca = Field.group(s_SQLCA, 0, 136);
    private final Field sqlerrm = Field.group(s_SQLCA, 16, 72);
    private final Field sqlerrd = Field.binary(s_SQLCA, 96, 9, 0, true, true);
    private final Field sqlwarn = Field.group(s_SQLCA, 120, 11);
    private final Field wsUTime = Field.packed(s_WS_U_TIME, 0, 15, 0, true);
    private final Field wsOrigDate = Field.alphanumeric(s_WS_ORIG_DATE, 0, 10, false);
    private final Field wsOrigDateGrp = Field.group(s_WS_ORIG_DATE, 0, 10);
    private final Field wsOrigDateDd = Field.zoned(s_WS_ORIG_DATE, 0, 2, 0, false, false, false);
    private final Field filler62 = Field.alphanumeric(s_WS_ORIG_DATE, 2, 1, false);
    private final Field wsOrigDateMm = Field.zoned(s_WS_ORIG_DATE, 3, 2, 0, false, false, false);
    private final Field filler64 = Field.alphanumeric(s_WS_ORIG_DATE, 5, 1, false);
    private final Field wsOrigDateYyyy = Field.zoned(s_WS_ORIG_DATE, 6, 4, 0, false, false, false);
    private final Field wsOrigDateGrpX = Field.group(s_WS_ORIG_DATE_GRP_X, 0, 10);
    private final Field filler68 = Field.alphanumeric(s_WS_ORIG_DATE_GRP_X, 2, 1, false);
    private final Field filler70 = Field.alphanumeric(s_WS_ORIG_DATE_GRP_X, 5, 1, false);
    private final Field wsTimeData = Field.group(s_WS_TIME_DATA, 0, 6);
    private final Field wsTimeNow = Field.zoned(s_WS_TIME_DATA, 0, 6, 0, false, false, false);
    private final Field wsTimeNowGrp = Field.group(s_WS_TIME_DATA, 0, 6);
    private final Field wsTimeNowGrpHh = Field.zoned(s_WS_TIME_DATA, 0, 2, 0, false, false, false);
    private final Field wsTimeNowGrpMm = Field.zoned(s_WS_TIME_DATA, 2, 2, 0, false, false, false);
    private final Field wsTimeNowGrpSs = Field.zoned(s_WS_TIME_DATA, 4, 2, 0, false, false, false);
    private final Field abndinfoRec = Field.group(s_ABNDINFO_REC, 0, 681);
    private final Field abndVsamKey = Field.group(s_ABNDINFO_REC, 0, 12);
    private final Field dfhcommarea = Field.group(s_DFHCOMMAREA, 0, 259);
    private final Field customerControlRecord = Field.group(s_DFHCOMMAREA, 0, 259);
    private final Field customerControlEyecatcher = Field.alphanumeric(s_DFHCOMMAREA, 0, 4, false);
    private final Field customerControlKey = Field.group(s_DFHCOMMAREA, 4, 16);
    private final Field customerControlSortcode = Field.zoned(s_DFHCOMMAREA, 4, 6, 0, false, false, false);
    private final Field customerControlNumber = Field.zoned(s_DFHCOMMAREA, 10, 10, 0, false, false, false);
    private final Field numberOfCustomers = Field.zoned(s_DFHCOMMAREA, 20, 10, 0, false, false, false);
    private final Field lastCustomerNumber = Field.zoned(s_DFHCOMMAREA, 30, 10, 0, false, false, false);
    private final Field customerControlSuccessFlag = Field.alphanumeric(s_DFHCOMMAREA, 40, 1, false);
    private final Field customerControlFailCode = Field.alphanumeric(s_DFHCOMMAREA, 41, 1, false);
    private final Field filler103 = Field.alphanumeric(s_DFHCOMMAREA, 42, 38, false);
    private final Field filler104 = Field.alphanumeric(s_DFHCOMMAREA, 80, 160, false);
    private final Field filler105 = Field.zoned(s_DFHCOMMAREA, 240, 8, 0, false, false, false);
    private final Field filler106 = Field.zoned(s_DFHCOMMAREA, 248, 3, 0, false, false, false);
    private final Field filler107 = Field.zoned(s_DFHCOMMAREA, 251, 8, 0, false, false, false);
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
    private BigDecimal requiredCustNumber;  // REQUIRED-CUST-NUMBER PIC 9(10) DISPLAY
    private String exitVsamRead;  // EXIT-VSAM-READ PIC X
    private String exitDb2Read;  // EXIT-DB2-READ PIC X
    private String wsVRetried;  // WS-V-RETRIED PIC X
    private String wsDRetried;  // WS-D-RETRIED PIC X
    private BigDecimal sqlcodeDisplay;  // SQLCODE-DISPLAY PIC S9(8) DISPLAY
    private String wsTestKey;  // WS-TEST-KEY PIC X(4)
    private BigDecimal wsSortCode;  // WS-SORT-CODE PIC 9(6) DISPLAY
    private String wsCustomerRangeTop;  // WS-CUSTOMER-RANGE-TOP PIC X
    private String wsCustomerRangeMiddle;  // WS-CUSTOMER-RANGE-MIDDLE PIC X
    private String wsCustomerRangeBottom;  // WS-CUSTOMER-RANGE-BOTTOM PIC X
    private String wsSortDiv1;  // WS-SORT-DIV1 PIC XX
    private String wsSortDiv2;  // WS-SORT-DIV2 PIC XX
    private String wsSortDiv3;  // WS-SORT-DIV3 PIC XX
    private BigDecimal wsDispCustNoVal;  // WS-DISP-CUST-NO-VAL PIC S9(18) DISPLAY
    private long wsCustRecLen;  // WS-CUST-REC-LEN PIC S9(4) BINARY
    private String ncsUpdated;  // NCS-UPDATED PIC X
    private BigDecimal wsEibtaskn12;  // WS-EIBTASKN12 PIC 9(12) DISPLAY
    private BigDecimal proctranRetry;  // PROCTRAN-RETRY PIC 999 DISPLAY
    private BigDecimal highestCustNumber;  // HIGHEST-CUST-NUMBER PIC 9(10) DISPLAY
    private String sqlcaid;  // SQLCAID PIC X(8)
    private long sqlcabc;  // SQLCABC PIC S9(9) COMP-5
    private long sqlcode;  // SQLCODE PIC S9(9) COMP-5
    private long sqlerrml;  // SQLERRML PIC S9(4) COMP-5
    private String sqlerrmc;  // SQLERRMC PIC X(70)
    private String sqlerrp;  // SQLERRP PIC X(8)
    private String sqlwarn0;  // SQLWARN0 PIC X
    private String sqlwarn1;  // SQLWARN1 PIC X
    private String sqlwarn2;  // SQLWARN2 PIC X
    private String sqlwarn3;  // SQLWARN3 PIC X
    private String sqlwarn4;  // SQLWARN4 PIC X
    private String sqlwarn5;  // SQLWARN5 PIC X
    private String sqlwarn6;  // SQLWARN6 PIC X
    private String sqlwarn7;  // SQLWARN7 PIC X
    private String sqlwarn8;  // SQLWARN8 PIC X
    private String sqlwarn9;  // SQLWARN9 PIC X
    private String sqlwarna;  // SQLWARNA PIC X
    private String sqlstate;  // SQLSTATE PIC X(5)
    private long hvNumberOfCustomers;  // HV-NUMBER-OF-CUSTOMERS PIC S9(8) BINARY
    private String hvCustomerSortcode;  // HV-CUSTOMER-SORTCODE PIC X(6)
    private String wsOrigDateDdX;  // WS-ORIG-DATE-DD-X PIC XX
    private String wsOrigDateMmX;  // WS-ORIG-DATE-MM-X PIC XX
    private String wsOrigDateYyyyX;  // WS-ORIG-DATE-YYYY-X PIC X(4)
    private String wsAbendPgm;  // WS-ABEND-PGM PIC X(8)
    private BigDecimal abndUtimeKey;  // ABND-UTIME-KEY PIC S9(15) PACKED
    private BigDecimal abndTasknoKey;  // ABND-TASKNO-KEY PIC 9(4) DISPLAY
    private String abndApplid;  // ABND-APPLID PIC X(8)
    private String abndTranid;  // ABND-TRANID PIC X(4)
    private String abndDate;  // ABND-DATE PIC X(10)
    private String abndTime;  // ABND-TIME PIC X(8)
    private String abndCode;  // ABND-CODE PIC X(4)
    private String abndProgram;  // ABND-PROGRAM PIC X(8)
    private BigDecimal abndRespcode;  // ABND-RESPCODE PIC S9(8) DISPLAY
    private BigDecimal abndResp2code;  // ABND-RESP2CODE PIC S9(8) DISPLAY
    private BigDecimal abndSqlcode;  // ABND-SQLCODE PIC S9(8) DISPLAY
    private String abndFreeform;  // ABND-FREEFORM PIC X(600)

    private static OutputDataKey id_OutputData(byte[] rec) {
        Storage s = Storage.of(rec);
        OutputDataKey k = new OutputDataKey();
        k.setCustomerSortcode(Cobol.num(Field.zoned(s, 4, 6, 0, false, false, false), CS).intValue());
        k.setCustomerNumber(Cobol.num(Field.zoned(s, 10, 10, 0, false, false, false), CS).longValue());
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
            case "CUSTOMER" -> new DetCics.Store<OutputData>(outputDataRepository::findAll, e -> e.toRecord(CS), b -> OutputData.fromRecord(b, CS), e -> task.write("CUSTOMER", () -> outputDataRepository.save(e)), e -> task.write("CUSTOMER", () -> outputDataRepository.delete(e)), 4, 16, CS).withFindById(rec -> outputDataRepository.findById(id_OutputData(rec))).withLengths(CicsTask.recordLengths("OutputData"));
            default -> throw new Hole("CICS file " + n + ": no store in the generated project");
        });
    }

    private static final java.util.Map<String, Integer> PARAGRAPHS = java.util.Map.ofEntries(
            java.util.Map.entry("PTD999", 11),
            java.util.Map.entry("PTD010", 10),
            java.util.Map.entry("POPULATE-TIME-DATE", 9),
            java.util.Map.entry("GMOFH999", 8),
            java.util.Map.entry("GMOFH010", 7),
            java.util.Map.entry("GET-ME-OUT-OF-HERE", 6),
            java.util.Map.entry("WCV999", 5),
            java.util.Map.entry("WCV010", 4),
            java.util.Map.entry("GET-NUMBER-OF-CUSTOMERS-VSAM", 3),
            java.util.Map.entry("P999", 2),
            java.util.Map.entry("P010", 1),
            java.util.Map.entry("PREMIERE", 0)
    );

    private static int paragraph(String name) { return DetCics.paragraph(PARAGRAPHS, name); }

    /** A condition the command did not return in RESP: its HANDLE CONDITION label, or -1 (go on) when IGNOREd
     *  (#4414); else CICS's default action -- -1 for one whose default is to ignore it (#4413: EOC); else the
     *  ERROR label (#4502: IBM, HANDLE CONDITION: "if the default action for such a condition terminates the
     *  task abnormally, and the condition ERROR has been specified, the action for ERROR is taken"); else an
     *  abend, to this program's HANDLE ABEND exit or ending the task. */
    private int condition(String cond) { return DetCics.resolveCondition(handlers, task, cond, PARAGRAPHS, this::abended); }

    private void in_CustctrlDfhcommarea(CustctrlDfhcommarea d, Storage s, int base) {
        if (d == null) {
            return;
        }
        Cobol.move(d.getCustomerControlEyecatcher() == null ? "" : d.getCustomerControlEyecatcher(), Field.alphanumeric(s, base + 0, 4, false), CS);
        Cobol.move(d.getCustomerControlSortcode() == null ? BigDecimal.ZERO : new BigDecimal(d.getCustomerControlSortcode().toString()), Field.zoned(s, base + 4, 6, 0, false, false, false), CS);
        Cobol.move(d.getCustomerControlNumber() == null ? BigDecimal.ZERO : new BigDecimal(d.getCustomerControlNumber().toString()), Field.zoned(s, base + 10, 10, 0, false, false, false), CS);
        Cobol.move(d.getNumberOfCustomers() == null ? BigDecimal.ZERO : new BigDecimal(d.getNumberOfCustomers().toString()), Field.zoned(s, base + 20, 10, 0, false, false, false), CS);
        Cobol.move(d.getLastCustomerNumber() == null ? BigDecimal.ZERO : new BigDecimal(d.getLastCustomerNumber().toString()), Field.zoned(s, base + 30, 10, 0, false, false, false), CS);
        Cobol.move(d.getCustomerControlSuccessFlag() == null ? "" : d.getCustomerControlSuccessFlag(), Field.alphanumeric(s, base + 40, 1, false), CS);
        Cobol.move(d.getCustomerControlFailCode() == null ? "" : d.getCustomerControlFailCode(), Field.alphanumeric(s, base + 41, 1, false), CS);
    }

    private void fill_CustctrlDfhcommarea(CustctrlDfhcommarea d, Storage s, int base) {
        d.setCustomerControlEyecatcher(Cobol.text(Field.alphanumeric(s, base + 0, 4, false), CS));
        d.setCustomerControlSortcode(Cobol.num(Field.zoned(s, base + 4, 6, 0, false, false, false), CS).intValue());
        d.setCustomerControlNumber(Cobol.num(Field.zoned(s, base + 10, 10, 0, false, false, false), CS).longValue());
        d.setNumberOfCustomers(Cobol.num(Field.zoned(s, base + 20, 10, 0, false, false, false), CS).longValue());
        d.setLastCustomerNumber(Cobol.num(Field.zoned(s, base + 30, 10, 0, false, false, false), CS).longValue());
        d.setCustomerControlSuccessFlag(Cobol.text(Field.alphanumeric(s, base + 40, 1, false), CS));
        d.setCustomerControlFailCode(Cobol.text(Field.alphanumeric(s, base + 41, 1, false), CS));
    }

    private CustctrlDfhcommarea out_CustctrlDfhcommarea(Storage s, int base) {
        CustctrlDfhcommarea d = new CustctrlDfhcommarea();
        fill_CustctrlDfhcommarea(d, s, base);
        return d;
    }


    private final OutputDataRepository outputDataRepository;
    private final DatasetResolver datasets;
    private final CobolFiles files;
    private final MainframeClock clock;

    public CustctrlService(OutputDataRepository outputDataRepository, DatasetResolver datasets, CobolFiles files, MainframeClock clock) {
        this.outputDataRepository = outputDataRepository;
        this.datasets = datasets;
        this.files = files;
        this.clock = clock;
    }

    /** WORKING-STORAGE (and every storage) as its VALUE clauses set it: each entry point starts from here. */
    private void initialState() {
        System.arraycopy(IMAGE_s_SYSIDERR_RETRY, 0, s_SYSIDERR_RETRY.bytes, 0, IMAGE_s_SYSIDERR_RETRY.length);
        System.arraycopy(IMAGE_s_CUSTOMER_KY, 0, s_CUSTOMER_KY.bytes, 0, IMAGE_s_CUSTOMER_KY.length);
        System.arraycopy(IMAGE_s_WS_PASSED_DATA, 0, s_WS_PASSED_DATA.bytes, 0, IMAGE_s_WS_PASSED_DATA.length);
        System.arraycopy(IMAGE_s_WS_SORT_DIV, 0, s_WS_SORT_DIV.bytes, 0, IMAGE_s_WS_SORT_DIV.length);
        System.arraycopy(IMAGE_s_CUSTOMER_KY2, 0, s_CUSTOMER_KY2.bytes, 0, IMAGE_s_CUSTOMER_KY2.length);
        System.arraycopy(IMAGE_s_SQLCA, 0, s_SQLCA.bytes, 0, IMAGE_s_SQLCA.length);
        System.arraycopy(IMAGE_s_WS_U_TIME, 0, s_WS_U_TIME.bytes, 0, IMAGE_s_WS_U_TIME.length);
        System.arraycopy(IMAGE_s_WS_ORIG_DATE, 0, s_WS_ORIG_DATE.bytes, 0, IMAGE_s_WS_ORIG_DATE.length);
        System.arraycopy(IMAGE_s_WS_ORIG_DATE_GRP_X, 0, s_WS_ORIG_DATE_GRP_X.bytes, 0, IMAGE_s_WS_ORIG_DATE_GRP_X.length);
        System.arraycopy(IMAGE_s_WS_TIME_DATA, 0, s_WS_TIME_DATA.bytes, 0, IMAGE_s_WS_TIME_DATA.length);
        System.arraycopy(IMAGE_s_ABNDINFO_REC, 0, s_ABNDINFO_REC.bytes, 0, IMAGE_s_ABNDINFO_REC.length);
        System.arraycopy(IMAGE_s_DFHCOMMAREA, 0, s_DFHCOMMAREA.bytes, 0, IMAGE_s_DFHCOMMAREA.length);
        System.arraycopy(IMAGE_s_DFHEIBLK, 0, s_DFHEIBLK.bytes, 0, IMAGE_s_DFHEIBLK.length);
        System.arraycopy(IMAGE_s_GG_RETURN_CODE, 0, s_GG_RETURN_CODE.bytes, 0, IMAGE_s_GG_RETURN_CODE.length);
        sortcode = new BigDecimal("987654");
        requiredCustNumber = new BigDecimal("0");
        exitVsamRead = "N";
        exitDb2Read = "N";
        wsVRetried = "N";
        wsDRetried = "N";
        sqlcodeDisplay = new BigDecimal("0");
        wsTestKey = "    ";
        wsSortCode = new BigDecimal("0");
        wsCustomerRangeTop = " ";
        wsCustomerRangeMiddle = " ";
        wsCustomerRangeBottom = " ";
        wsSortDiv1 = "  ";
        wsSortDiv2 = "  ";
        wsSortDiv3 = "  ";
        wsDispCustNoVal = new BigDecimal("0");
        wsCustRecLen = 0L;
        ncsUpdated = "N";
        wsEibtaskn12 = new BigDecimal("0");
        proctranRetry = new BigDecimal("0");
        highestCustNumber = new BigDecimal("0");
        sqlcaid = "        ";
        sqlcabc = 0L;
        sqlcode = 0L;
        sqlerrml = 0L;
        sqlerrmc = "                                                                      ";
        sqlerrp = "        ";
        sqlwarn0 = " ";
        sqlwarn1 = " ";
        sqlwarn2 = " ";
        sqlwarn3 = " ";
        sqlwarn4 = " ";
        sqlwarn5 = " ";
        sqlwarn6 = " ";
        sqlwarn7 = " ";
        sqlwarn8 = " ";
        sqlwarn9 = " ";
        sqlwarna = " ";
        sqlstate = "     ";
        hvNumberOfCustomers = 0L;
        hvCustomerSortcode = "      ";
        wsOrigDateDdX = "  ";
        wsOrigDateMmX = "  ";
        wsOrigDateYyyyX = "    ";
        wsAbendPgm = "ABNDPROC";
        abndUtimeKey = new BigDecimal("0");
        abndTasknoKey = new BigDecimal("0");
        abndApplid = "        ";
        abndTranid = "    ";
        abndDate = "          ";
        abndTime = "        ";
        abndCode = "    ";
        abndProgram = "        ";
        abndRespcode = new BigDecimal("0");
        abndResp2code = new BigDecimal("0");
        abndSqlcode = new BigDecimal("0");
        abndFreeform = "                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        ";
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
            if (ca instanceof CustctrlDfhcommarea x) {
                in_CustctrlDfhcommarea(x, s_DFHCOMMAREA, 0);
                caBack = () -> fill_CustctrlDfhcommarea(x, s_DFHCOMMAREA, 0);
                calen = DetCics.eibCalen(task, 259);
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

    public CustctrlDfhcommarea handleLink(CustctrlDfhcommarea request) {
        CicsTask.Region region = CicsTask.region();
        CicsTask task = region.linked("CUSTCTRL", request);
        region.run(task, "CUSTCTRL", this::runTask);
        return request;
    }

    public CustctrlDfhcommarea handleLink(CustctrlDfhcommarea request, byte[] area) {
        CicsTask.Region region = CicsTask.region();
        CicsTask task = region.linked("CUSTCTRL", request, area);
        region.run(task, "CUSTCTRL", this::runTask);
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
        p010();
        wcv010();
        gmofh010();
        ptd010();
    }

    /** PREMIERE. */
    private void premiere() {

    }

    /** P010. */
    private void p010() {
        // MOVE SORTCODE TO REQUIRED-SORT-CODE
        BigDecimal requiredSortCode = Cobol.zoned(sortcode, 6, 0, false, false, CS);
        // PERFORM GET-NUMBER-OF-CUSTOMERS-VSAM
        wcv010();
        // PERFORM GET-ME-OUT-OF-HERE
        gmofh010();
    }

    /** P999. */
    private void p999() {
        // EXIT
    }

    /** GET-NUMBER-OF-CUSTOMERS-VSAM. */
    private void getNumberOfCustomersVsam() {

    }

    /** WCV010. */
    private void wcv010() {
        // INITIALIZE DFHCOMMAREA
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(dfhcommarea.storage(), dfhcommarea.offset() + 0, 4, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(dfhcommarea.storage(), dfhcommarea.offset() + 4, 6, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(dfhcommarea.storage(), dfhcommarea.offset() + 10, 10, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(dfhcommarea.storage(), dfhcommarea.offset() + 20, 10, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(dfhcommarea.storage(), dfhcommarea.offset() + 30, 10, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(dfhcommarea.storage(), dfhcommarea.offset() + 40, 1, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(dfhcommarea.storage(), dfhcommarea.offset() + 41, 1, false), CS);
        // MOVE ZERO TO CUSTOMER-CONTROL-SORTCODE
        Cobol.moveFigurative(Figurative.ZEROS, customerControlSortcode, CS);
        // MOVE ALL '9' TO CUSTOMER-CONTROL-NUMBER
        Cobol.moveAll("9", customerControlNumber, CS);
        // EXEC CICS READ FILE('CUSTOMER') INTO(DFHCOMMAREA) RIDFLD(CUSTOMER-CONTROL-KEY) KEYLENGTH(16) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
        byte[] rec2 = DetCics.bytes(customerControlKey);
        CicsTask.FileRead<byte[]> read1 = task.read("CUSTOMER".stripTrailing(), () -> store("CUSTOMER".stripTrailing()).find(rec2));
        if (read1.record() != null) {
            DetCics.put(dfhcommarea, read1.record());
        }
        Cobol.store(eibresp, BigDecimal.valueOf(read1.resp()), false, CS);
        Cobol.store(eibresp2, BigDecimal.valueOf(read1.resp2()), false, CS);
        long wsCicsResp = Cobol.binary(BigDecimal.valueOf(read1.resp()), 8, true, false, CS);
        long wsCicsResp2 = Cobol.binary(BigDecimal.valueOf(read1.resp2()), 8, true, false, CS);
        // if ws-cics-resp = dfhresp(sysiderr)
        if (wsCicsResp == 53L) {
            // perform varying SYSIDERR-RETRY from 1 by 1 until SYSIDERR-RETRY > 100 or ws-cics-resp = dfhresp(normal) or ws-cics-resp is not equal to dfhresp(syside
            Cobol.move(D1, sysiderrRetry, CS);
            while (!(((Cobol.cmpNum(sysiderrRetry, CS).compareTo(D100) > 0 || wsCicsResp == 0L) || !(wsCicsResp == 53L)))) {
                // exec cics delay for seconds(3) end-exec
                int[] planned3 = task.planned("DELAY", "-");
                if (planned3[0] == 0) planned3 = task.delayOrInvreq(CicsTask.delayMillis(null, null, null, Long.valueOf(3), null), CicsTask.delayRange(null, null, null, Long.valueOf(3), null), "DELAY out of range");
                Cobol.store(eibresp, BigDecimal.valueOf(planned3[0]), false, CS);
                Cobol.store(eibresp2, BigDecimal.valueOf(planned3[1]), false, CS);
                if (planned3[0] != 0) {
                    int to = condition(DetCics.condition(planned3[0]));
                    if (to >= 0) throw new IllegalStateException("a HANDLE exit in a program without HANDLE");
                }
                // EXEC CICS READ FILE('CUSTOMER') INTO(DFHCOMMAREA) RIDFLD(CUSTOMER-CONTROL-KEY) KEYLENGTH(16) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
                byte[] rec5 = DetCics.bytes(customerControlKey);
                CicsTask.FileRead<byte[]> read4 = task.read("CUSTOMER".stripTrailing(), () -> store("CUSTOMER".stripTrailing()).find(rec5));
                if (read4.record() != null) {
                    DetCics.put(dfhcommarea, read4.record());
                }
                Cobol.store(eibresp, BigDecimal.valueOf(read4.resp()), false, CS);
                Cobol.store(eibresp2, BigDecimal.valueOf(read4.resp2()), false, CS);
                wsCicsResp = Cobol.binary(BigDecimal.valueOf(read4.resp()), 8, true, false, CS);
                wsCicsResp2 = Cobol.binary(BigDecimal.valueOf(read4.resp2()), 8, true, false, CS);
                Cobol.store(sysiderrRetry, Cobol.receiverNum(sysiderrRetry, CS).add(D1), false, CS);
            }
        }
        // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
        if (!(wsCicsResp == 0L)) {
            // MOVE 'N' TO CUSTOMER-CONTROL-SUCCESS-FLAG
            Cobol.move("N", customerControlSuccessFlag, CS);
            // MOVE '1' TO CUSTOMER-CONTROL-FAIL-CODE
            Cobol.move("1", customerControlFailCode, CS);
        }
    }

    /** WCV999. */
    private void wcv999() {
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
