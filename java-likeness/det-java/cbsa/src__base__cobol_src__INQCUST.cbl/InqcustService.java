// gitgalaxy-det-port: COBOL INQCUST (INQCUST.cbl), translated by rule, statement for statement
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
 * INQCUST: a deterministic port (gitgalaxy/tools/cobol_to_java/det). Storage is the program's own bytes;
 * each statement is the runtime's (cobolrt) rule for it; untranslated statements throw Hole.
 * Statements: 162, translated 162, holes 0.
 */
@Service
public class InqcustService extends DetProgram implements InqcustServicePort {

    private static final Charset CS = Cobol.recordCharset(CobolRecords.charset());
    public static final String COBOLRT_VERSION = "0.1.0";
    public static final CobolProfile PROFILE = new CobolProfile(CobolProfile.TruncMode.STD, CobolProfile.NumprocMode.NOPFD, CobolProfile.ArithMode.COMPAT, false, false, false, "IBM037", CobolProfile.ZonedataMode.PFD);
    private static final BigDecimal D0 = new BigDecimal("0");
    private static final BigDecimal D9999999999 = new BigDecimal("9999999999");
    private static final BigDecimal D53 = new BigDecimal("53");
    private static final BigDecimal D1 = new BigDecimal("1");
    private static final BigDecimal D100 = new BigDecimal("100");
    private static final BigDecimal D13 = new BigDecimal("13");
    private static final BigDecimal D1000 = new BigDecimal("1000");
    private final Cobol.Dc DC_1 = new Cobol.Dc("1");

    private static final byte[] IMAGE_s_SYSIDERR_RETRY = Base64.getDecoder().decode(String.join("",
            "MDAw"));
    private static final byte[] IMAGE_s_WS_CICS_WORK_AREA = Base64.getDecoder().decode(String.join("",
            "AAAAAAAAAAA="));
    private static final byte[] IMAGE_s_OUTPUT_DATA = Base64.getDecoder().decode(String.join("",
            "ICAgIDAwMDAwMDAwMDAwMDAwMDAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMA=="));
    private static final byte[] IMAGE_s_CUSTOMER_KY = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDAwMDAwMDAwMA=="));
    private static final byte[] IMAGE_s_CUSTOMER_KY2 = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDAwMDAwMDAwMA=="));
    private static final byte[] IMAGE_s_NCS_CUST_NO_STUFF = Base64.getDecoder().decode(String.join("",
            "SEJOS0NVU1QgICAgICAgIAAAAAAAAAAAAAAAAAAAAAAwMA=="));
    private static final byte[] IMAGE_s_WS_PASSED_DATA = Base64.getDecoder().decode(String.join("",
            "ICAgIDAwMDAwMCAgIA=="));
    private static final byte[] IMAGE_s_WS_SORT_DIV = Base64.getDecoder().decode(String.join("",
            "ICAgICAg"));
    private static final byte[] IMAGE_s_VAR_REMIX = Base64.getDecoder().decode(String.join("",
            "ICAgICAg"));
    private static final byte[] IMAGE_s_VAR_REMIX2 = Base64.getDecoder().decode(String.join("",
            "ICAg"));
    private static final byte[] IMAGE_s_MY_ABEND_CODE = Base64.getDecoder().decode(String.join("",
            "ICAgIA=="));
    private static final byte[] IMAGE_s_WS_POINTER = Base64.getDecoder().decode(String.join("",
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
    private static final byte[] IMAGE_s_DFHCOMMAREA = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgIDAwMDAwMDAwMDAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMCAgAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA",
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
    private final Storage s_WS_CICS_WORK_AREA = new Storage(IMAGE_s_WS_CICS_WORK_AREA.length);
    private final Storage s_OUTPUT_DATA = new Storage(IMAGE_s_OUTPUT_DATA.length);
    private final Storage s_CUSTOMER_KY = new Storage(IMAGE_s_CUSTOMER_KY.length);
    private final Storage s_CUSTOMER_KY2 = new Storage(IMAGE_s_CUSTOMER_KY2.length);
    private final Storage s_NCS_CUST_NO_STUFF = new Storage(IMAGE_s_NCS_CUST_NO_STUFF.length);
    private final Storage s_WS_PASSED_DATA = new Storage(IMAGE_s_WS_PASSED_DATA.length);
    private final Storage s_WS_SORT_DIV = new Storage(IMAGE_s_WS_SORT_DIV.length);
    private final Storage s_VAR_REMIX = new Storage(IMAGE_s_VAR_REMIX.length);
    private final Storage s_VAR_REMIX2 = new Storage(IMAGE_s_VAR_REMIX2.length);
    private final Storage s_MY_ABEND_CODE = new Storage(IMAGE_s_MY_ABEND_CODE.length);
    private final Storage s_WS_POINTER = new Storage(IMAGE_s_WS_POINTER.length);
    private final Storage s_WS_U_TIME = new Storage(IMAGE_s_WS_U_TIME.length);
    private final Storage s_WS_ORIG_DATE = new Storage(IMAGE_s_WS_ORIG_DATE.length);
    private final Storage s_WS_ORIG_DATE_GRP_X = new Storage(IMAGE_s_WS_ORIG_DATE_GRP_X.length);
    private final Storage s_WS_TIME_DATA = new Storage(IMAGE_s_WS_TIME_DATA.length);
    private final Storage s_ABNDINFO_REC = new Storage(IMAGE_s_ABNDINFO_REC.length);
    private final Storage s_DFHCOMMAREA = new Storage(IMAGE_s_DFHCOMMAREA.length);
    private final Storage s_DFHEIBLK = new Storage(IMAGE_s_DFHEIBLK.length);
    private final Storage s_GG_RETURN_CODE = new Storage(IMAGE_s_GG_RETURN_CODE.length);

    private final Field f1_SYSIDERR_RETRY = Field.zoned(s_SYSIDERR_RETRY, 0, 3, 0, false, false, false);
    private final Field f4_WS_CICS_RESP = Field.binary(s_WS_CICS_WORK_AREA, 0, 8, 0, true, false);
    private final Field f5_WS_CICS_RESP2 = Field.binary(s_WS_CICS_WORK_AREA, 4, 8, 0, true, false);
    private final Field f7_OUTPUT_DATA = Field.group(s_OUTPUT_DATA, 0, 259);
    private final Field f9_CUSTOMER_EYECATCHER = Field.alphanumeric(s_OUTPUT_DATA, 0, 4, false);
    private final Field f11_CUSTOMER_SORTCODE = Field.zoned(s_OUTPUT_DATA, 4, 6, 0, false, false, false);
    private final Field f12_CUSTOMER_NUMBER = Field.zoned(s_OUTPUT_DATA, 10, 10, 0, false, false, false);
    private final Field f13_CUSTOMER_NAME = Field.alphanumeric(s_OUTPUT_DATA, 20, 60, false);
    private final Field f14_CUSTOMER_ADDRESS = Field.alphanumeric(s_OUTPUT_DATA, 80, 160, false);
    private final Field f15_CUSTOMER_DATE_OF_BIRTH = Field.zoned(s_OUTPUT_DATA, 240, 8, 0, false, false, false);
    private final Field f20_CUSTOMER_CREDIT_SCORE = Field.zoned(s_OUTPUT_DATA, 248, 3, 0, false, false, false);
    private final Field f21_CUSTOMER_CS_REVIEW_DATE = Field.zoned(s_OUTPUT_DATA, 251, 8, 0, false, false, false);
    private final Field f26_CUSTOMER_KY = Field.group(s_CUSTOMER_KY, 0, 16);
    private final Field f27_REQUIRED_SORT_CODE = Field.zoned(s_CUSTOMER_KY, 0, 6, 0, false, false, false);
    private final Field f28_REQUIRED_CUST_NUMBER = Field.zoned(s_CUSTOMER_KY, 6, 10, 0, false, false, false);
    private final Field f29_CUSTOMER_KY2 = Field.group(s_CUSTOMER_KY2, 0, 16);
    private final Field f31_REQUIRED_CUST_NUMBER2 = Field.zoned(s_CUSTOMER_KY2, 6, 10, 0, false, false, false);
    private final Field f46_NCS_CUST_NO_VALUE = Field.binary(s_NCS_CUST_NO_STUFF, 24, 16, 0, false, false);
    private final Field f68_MY_ABEND_CODE = Field.alphanumeric(s_MY_ABEND_CODE, 0, 4, false);
    private final Field f77_WS_U_TIME = Field.packed(s_WS_U_TIME, 0, 15, 0, true);
    private final Field f78_WS_ORIG_DATE = Field.alphanumeric(s_WS_ORIG_DATE, 0, 10, false);
    private final Field f92_WS_TIME_NOW = Field.zoned(s_WS_TIME_DATA, 0, 6, 0, false, false, false);
    private final Field f94_WS_TIME_NOW_GRP_HH = Field.zoned(s_WS_TIME_DATA, 0, 2, 0, false, false, false);
    private final Field f95_WS_TIME_NOW_GRP_MM = Field.zoned(s_WS_TIME_DATA, 2, 2, 0, false, false, false);
    private final Field f98_ABNDINFO_REC = Field.group(s_ABNDINFO_REC, 0, 681);
    private final Field f100_ABND_UTIME_KEY = Field.packed(s_ABNDINFO_REC, 0, 15, 0, true);
    private final Field f101_ABND_TASKNO_KEY = Field.zoned(s_ABNDINFO_REC, 8, 4, 0, false, false, false);
    private final Field f102_ABND_APPLID = Field.alphanumeric(s_ABNDINFO_REC, 12, 8, false);
    private final Field f103_ABND_TRANID = Field.alphanumeric(s_ABNDINFO_REC, 20, 4, false);
    private final Field f104_ABND_DATE = Field.alphanumeric(s_ABNDINFO_REC, 24, 10, false);
    private final Field f105_ABND_TIME = Field.alphanumeric(s_ABNDINFO_REC, 34, 8, false);
    private final Field f106_ABND_CODE = Field.alphanumeric(s_ABNDINFO_REC, 42, 4, false);
    private final Field f107_ABND_PROGRAM = Field.alphanumeric(s_ABNDINFO_REC, 46, 8, false);
    private final Field f108_ABND_RESPCODE = Field.zoned(s_ABNDINFO_REC, 54, 8, 0, true, true, true);
    private final Field f109_ABND_RESP2CODE = Field.zoned(s_ABNDINFO_REC, 63, 8, 0, true, true, true);
    private final Field f110_ABND_SQLCODE = Field.zoned(s_ABNDINFO_REC, 72, 8, 0, true, true, true);
    private final Field f111_ABND_FREEFORM = Field.alphanumeric(s_ABNDINFO_REC, 81, 600, false);
    private final Field f113_INQCUST_EYE = Field.alphanumeric(s_DFHCOMMAREA, 0, 4, false);
    private final Field f114_INQCUST_SCODE = Field.alphanumeric(s_DFHCOMMAREA, 4, 6, false);
    private final Field f115_INQCUST_CUSTNO = Field.zoned(s_DFHCOMMAREA, 10, 10, 0, false, false, false);
    private final Field f116_INQCUST_NAME = Field.alphanumeric(s_DFHCOMMAREA, 20, 60, false);
    private final Field f117_INQCUST_ADDR = Field.alphanumeric(s_DFHCOMMAREA, 80, 160, false);
    private final Field f118_INQCUST_DOB = Field.group(s_DFHCOMMAREA, 240, 8);
    private final Field f122_INQCUST_CREDIT_SCORE = Field.zoned(s_DFHCOMMAREA, 248, 3, 0, false, false, false);
    private final Field f123_INQCUST_CS_REVIEW_DT = Field.group(s_DFHCOMMAREA, 251, 8);
    private final Field f127_INQCUST_INQ_SUCCESS = Field.alphanumeric(s_DFHCOMMAREA, 259, 1, false);
    private final Field f128_INQCUST_INQ_FAIL_CD = Field.alphanumeric(s_DFHCOMMAREA, 260, 1, false);
    private final Field f131_EIBTIME = Field.packed(s_DFHEIBLK, 0, 7, 0, true);
    private final Field f132_EIBDATE = Field.packed(s_DFHEIBLK, 4, 7, 0, true);
    private final Field f133_EIBTRNID = Field.alphanumeric(s_DFHEIBLK, 8, 4, false);
    private final Field f134_EIBTASKN = Field.packed(s_DFHEIBLK, 12, 7, 0, true);
    private final Field f135_EIBTRMID = Field.alphanumeric(s_DFHEIBLK, 16, 4, false);
    private final Field f138_EIBCALEN = Field.binary(s_DFHEIBLK, 24, 4, 0, true, false);
    private final Field f159_EIBRESP = Field.binary(s_DFHEIBLK, 76, 8, 0, true, false);
    private final Field f160_EIBRESP2 = Field.binary(s_DFHEIBLK, 80, 8, 0, true, false);
    private final Field f162_GG_RETURN_CODE = Field.binary(s_GG_RETURN_CODE, 0, 4, 0, true, false);
    private BigDecimal f2_INQCUST_RETRY;  // INQCUST-RETRY PIC 9999 DISPLAY
    private BigDecimal f6_SORTCODE;  // SORTCODE PIC 9(6) DISPLAY
    private BigDecimal f32_RANDOM_CUSTOMER;  // RANDOM-CUSTOMER PIC 9(10) DISPLAY
    private BigDecimal f33_HIGHEST_CUST_NUMBER;  // HIGHEST-CUST-NUMBER PIC 9(10) DISPLAY
    private String f34_EXIT_VSAM_READ;  // EXIT-VSAM-READ PIC X
    private String f35_EXIT_DB2_READ;  // EXIT-DB2-READ PIC X
    private String f36_EXIT_IMS_READ;  // EXIT-IMS-READ PIC X
    private String f37_WS_V_RETRIED;  // WS-V-RETRIED PIC X
    private String f38_WS_D_RETRIED;  // WS-D-RETRIED PIC X
    private String f39_WS_PROGRAM;  // WS-PROGRAM PIC X(8)
    private String f42_NCS_CUST_NO_ACT_NAME;  // NCS-CUST-NO-ACT-NAME PIC X(8)
    private String f43_NCS_CUST_NO_TEST_SORT;  // NCS-CUST-NO-TEST-SORT PIC X(6)
    private String f44_NCS_CUST_NO_FILL;  // NCS-CUST-NO-FILL PIC XX
    private String f47_NCS_CUST_NO_RESP;  // NCS-CUST-NO-RESP PIC XX
    private String f49_WS_TEST_KEY;  // WS-TEST-KEY PIC X(4)
    private BigDecimal f50_WS_SORT_CODE;  // WS-SORT-CODE PIC 9(6) DISPLAY
    private String f52_WS_CUSTOMER_RANGE_TOP;  // WS-CUSTOMER-RANGE-TOP PIC X
    private String f53_WS_CUSTOMER_RANGE_MIDDLE;  // WS-CUSTOMER-RANGE-MIDDLE PIC X
    private String f54_WS_CUSTOMER_RANGE_BOTTOM;  // WS-CUSTOMER-RANGE-BOTTOM PIC X
    private String f56_WS_SORT_DIV1;  // WS-SORT-DIV1 PIC XX
    private String f57_WS_SORT_DIV2;  // WS-SORT-DIV2 PIC XX
    private String f58_WS_SORT_DIV3;  // WS-SORT-DIV3 PIC XX
    private BigDecimal f59_WS_DISP_CUST_NO_VAL;  // WS-DISP-CUST-NO-VAL PIC S9(18) DISPLAY
    private String f69_WS_STORM_DRAIN;  // WS-STORM-DRAIN PIC X
    private String f70_STORM_DRAIN_CONDITION;  // STORM-DRAIN-CONDITION PIC X(20)
    private BigDecimal f71_SQLCODE_DISPLAY;  // SQLCODE-DISPLAY PIC S9(8) DISPLAY
    private String f72_WS_INVOKING_PROGRAM;  // WS-INVOKING-PROGRAM PIC X(8)
    private BigDecimal f76_WS_POINTER_NUMBER_DISPLAY;  // WS-POINTER-NUMBER-DISPLAY PIC 9(8) DISPLAY
    private String f86_WS_ORIG_DATE_DD_X;  // WS-ORIG-DATE-DD-X PIC XX
    private String f88_WS_ORIG_DATE_MM_X;  // WS-ORIG-DATE-MM-X PIC XX
    private String f90_WS_ORIG_DATE_YYYY_X;  // WS-ORIG-DATE-YYYY-X PIC X(4)
    private String f97_WS_ABEND_PGM;  // WS-ABEND-PGM PIC X(8)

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
            java.util.Map.entry("GRCA99", 26),
            java.util.Map.entry("GRCA10", 25),
            java.util.Map.entry("GENERATE-RANDOM-CUSTOMER-AGAIN", 24),
            java.util.Map.entry("GRC999", 23),
            java.util.Map.entry("GRC010", 22),
            java.util.Map.entry("GENERATE-RANDOM-CUSTOMER", 21),
            java.util.Map.entry("PTD999", 20),
            java.util.Map.entry("PTD010", 19),
            java.util.Map.entry("POPULATE-TIME-DATE", 18),
            java.util.Map.entry("GLCVE999", 17),
            java.util.Map.entry("GLCV010", 16),
            java.util.Map.entry("GET-LAST-CUSTOMER-VSAM", 15),
            java.util.Map.entry("AH999", 14),
            java.util.Map.entry("AH010", 13),
            java.util.Map.entry("ABEND-HANDLING", 12),
            java.util.Map.entry("GMOFH999", 11),
            java.util.Map.entry("GMOFH010", 10),
            java.util.Map.entry("GET-ME-OUT-OF-HERE", 9),
            java.util.Map.entry("RCV999", 8),
            java.util.Map.entry("RCV010", 7),
            java.util.Map.entry("READ-CUSTOMER-VSAM", 6),
            java.util.Map.entry("RCN999", 5),
            java.util.Map.entry("RCN010", 4),
            java.util.Map.entry("READ-CUSTOMER-NCS", 3),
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

    private void in_InqcustDfhcommarea(InqcustDfhcommarea d, Storage s, int base) {
        if (d == null) {
            return;
        }
        Cobol.move(d.getInqcustEye() == null ? "" : d.getInqcustEye(), Field.alphanumeric(s, base + 0, 4, false), CS);
        Cobol.move(d.getInqcustScode() == null ? "" : d.getInqcustScode(), Field.alphanumeric(s, base + 4, 6, false), CS);
        Cobol.move(d.getInqcustCustno() == null ? BigDecimal.ZERO : new BigDecimal(d.getInqcustCustno().toString()), Field.zoned(s, base + 10, 10, 0, false, false, false), CS);
        Cobol.move(d.getInqcustName() == null ? "" : d.getInqcustName(), Field.alphanumeric(s, base + 20, 60, false), CS);
        Cobol.move(d.getInqcustAddr() == null ? "" : d.getInqcustAddr(), Field.alphanumeric(s, base + 80, 160, false), CS);
        Cobol.move(d.getInqcustDobDd() == null ? BigDecimal.ZERO : new BigDecimal(d.getInqcustDobDd().toString()), Field.zoned(s, base + 240, 2, 0, false, false, false), CS);
        Cobol.move(d.getInqcustDobMm() == null ? BigDecimal.ZERO : new BigDecimal(d.getInqcustDobMm().toString()), Field.zoned(s, base + 242, 2, 0, false, false, false), CS);
        Cobol.move(d.getInqcustDobYyyy() == null ? BigDecimal.ZERO : new BigDecimal(d.getInqcustDobYyyy().toString()), Field.zoned(s, base + 244, 4, 0, false, false, false), CS);
        Cobol.move(d.getInqcustCreditScore() == null ? BigDecimal.ZERO : new BigDecimal(d.getInqcustCreditScore().toString()), Field.zoned(s, base + 248, 3, 0, false, false, false), CS);
        Cobol.move(d.getInqcustCsReviewDd() == null ? BigDecimal.ZERO : new BigDecimal(d.getInqcustCsReviewDd().toString()), Field.zoned(s, base + 251, 2, 0, false, false, false), CS);
        Cobol.move(d.getInqcustCsReviewMm() == null ? BigDecimal.ZERO : new BigDecimal(d.getInqcustCsReviewMm().toString()), Field.zoned(s, base + 253, 2, 0, false, false, false), CS);
        Cobol.move(d.getInqcustCsReviewYyyy() == null ? BigDecimal.ZERO : new BigDecimal(d.getInqcustCsReviewYyyy().toString()), Field.zoned(s, base + 255, 4, 0, false, false, false), CS);
        Cobol.move(d.getInqcustInqSuccess() == null ? "" : d.getInqcustInqSuccess(), Field.alphanumeric(s, base + 259, 1, false), CS);
        Cobol.move(d.getInqcustInqFailCd() == null ? "" : d.getInqcustInqFailCd(), Field.alphanumeric(s, base + 260, 1, false), CS);
        DetCics.pointerIn(d.getInqcustPcbPointer(), s, base + 261, 8);
    }

    private void fill_InqcustDfhcommarea(InqcustDfhcommarea d, Storage s, int base) {
        d.setInqcustEye(Cobol.text(Field.alphanumeric(s, base + 0, 4, false), CS));
        d.setInqcustScode(Cobol.text(Field.alphanumeric(s, base + 4, 6, false), CS));
        d.setInqcustCustno(Cobol.num(Field.zoned(s, base + 10, 10, 0, false, false, false), CS).longValue());
        d.setInqcustName(Cobol.text(Field.alphanumeric(s, base + 20, 60, false), CS));
        d.setInqcustAddr(Cobol.text(Field.alphanumeric(s, base + 80, 160, false), CS));
        d.setInqcustDobDd(Cobol.num(Field.zoned(s, base + 240, 2, 0, false, false, false), CS).intValue());
        d.setInqcustDobMm(Cobol.num(Field.zoned(s, base + 242, 2, 0, false, false, false), CS).intValue());
        d.setInqcustDobYyyy(Cobol.num(Field.zoned(s, base + 244, 4, 0, false, false, false), CS).intValue());
        d.setInqcustCreditScore(Cobol.num(Field.zoned(s, base + 248, 3, 0, false, false, false), CS).intValue());
        d.setInqcustCsReviewDd(Cobol.num(Field.zoned(s, base + 251, 2, 0, false, false, false), CS).intValue());
        d.setInqcustCsReviewMm(Cobol.num(Field.zoned(s, base + 253, 2, 0, false, false, false), CS).intValue());
        d.setInqcustCsReviewYyyy(Cobol.num(Field.zoned(s, base + 255, 4, 0, false, false, false), CS).intValue());
        d.setInqcustInqSuccess(Cobol.text(Field.alphanumeric(s, base + 259, 1, false), CS));
        d.setInqcustInqFailCd(Cobol.text(Field.alphanumeric(s, base + 260, 1, false), CS));
        d.setInqcustPcbPointer(DetCics.pointerOut(s, base + 261, 8));
    }

    private InqcustDfhcommarea out_InqcustDfhcommarea(Storage s, int base) {
        InqcustDfhcommarea d = new InqcustDfhcommarea();
        fill_InqcustDfhcommarea(d, s, base);
        return d;
    }

    private final Funcs.Random funcRandom = new Funcs.Random();

    private final OutputDataRepository outputDataRepository;
    private final DatasetResolver datasets;
    private final CobolFiles files;
    private final MainframeClock clock;

    public InqcustService(OutputDataRepository outputDataRepository, DatasetResolver datasets, CobolFiles files, MainframeClock clock) {
        this.outputDataRepository = outputDataRepository;
        this.datasets = datasets;
        this.files = files;
        this.clock = clock;
    }

    /** WORKING-STORAGE (and every storage) as its VALUE clauses set it: each entry point starts from here. */
    private void initialState() {
        System.arraycopy(IMAGE_s_SYSIDERR_RETRY, 0, s_SYSIDERR_RETRY.bytes, 0, IMAGE_s_SYSIDERR_RETRY.length);
        System.arraycopy(IMAGE_s_WS_CICS_WORK_AREA, 0, s_WS_CICS_WORK_AREA.bytes, 0, IMAGE_s_WS_CICS_WORK_AREA.length);
        System.arraycopy(IMAGE_s_OUTPUT_DATA, 0, s_OUTPUT_DATA.bytes, 0, IMAGE_s_OUTPUT_DATA.length);
        System.arraycopy(IMAGE_s_CUSTOMER_KY, 0, s_CUSTOMER_KY.bytes, 0, IMAGE_s_CUSTOMER_KY.length);
        System.arraycopy(IMAGE_s_CUSTOMER_KY2, 0, s_CUSTOMER_KY2.bytes, 0, IMAGE_s_CUSTOMER_KY2.length);
        System.arraycopy(IMAGE_s_NCS_CUST_NO_STUFF, 0, s_NCS_CUST_NO_STUFF.bytes, 0, IMAGE_s_NCS_CUST_NO_STUFF.length);
        System.arraycopy(IMAGE_s_WS_PASSED_DATA, 0, s_WS_PASSED_DATA.bytes, 0, IMAGE_s_WS_PASSED_DATA.length);
        System.arraycopy(IMAGE_s_WS_SORT_DIV, 0, s_WS_SORT_DIV.bytes, 0, IMAGE_s_WS_SORT_DIV.length);
        System.arraycopy(IMAGE_s_VAR_REMIX, 0, s_VAR_REMIX.bytes, 0, IMAGE_s_VAR_REMIX.length);
        System.arraycopy(IMAGE_s_VAR_REMIX2, 0, s_VAR_REMIX2.bytes, 0, IMAGE_s_VAR_REMIX2.length);
        System.arraycopy(IMAGE_s_MY_ABEND_CODE, 0, s_MY_ABEND_CODE.bytes, 0, IMAGE_s_MY_ABEND_CODE.length);
        System.arraycopy(IMAGE_s_WS_POINTER, 0, s_WS_POINTER.bytes, 0, IMAGE_s_WS_POINTER.length);
        System.arraycopy(IMAGE_s_WS_U_TIME, 0, s_WS_U_TIME.bytes, 0, IMAGE_s_WS_U_TIME.length);
        System.arraycopy(IMAGE_s_WS_ORIG_DATE, 0, s_WS_ORIG_DATE.bytes, 0, IMAGE_s_WS_ORIG_DATE.length);
        System.arraycopy(IMAGE_s_WS_ORIG_DATE_GRP_X, 0, s_WS_ORIG_DATE_GRP_X.bytes, 0, IMAGE_s_WS_ORIG_DATE_GRP_X.length);
        System.arraycopy(IMAGE_s_WS_TIME_DATA, 0, s_WS_TIME_DATA.bytes, 0, IMAGE_s_WS_TIME_DATA.length);
        System.arraycopy(IMAGE_s_ABNDINFO_REC, 0, s_ABNDINFO_REC.bytes, 0, IMAGE_s_ABNDINFO_REC.length);
        System.arraycopy(IMAGE_s_DFHCOMMAREA, 0, s_DFHCOMMAREA.bytes, 0, IMAGE_s_DFHCOMMAREA.length);
        System.arraycopy(IMAGE_s_DFHEIBLK, 0, s_DFHEIBLK.bytes, 0, IMAGE_s_DFHEIBLK.length);
        System.arraycopy(IMAGE_s_GG_RETURN_CODE, 0, s_GG_RETURN_CODE.bytes, 0, IMAGE_s_GG_RETURN_CODE.length);
        f2_INQCUST_RETRY = new BigDecimal("0");
        f6_SORTCODE = new BigDecimal("987654");
        f32_RANDOM_CUSTOMER = new BigDecimal("0");
        f33_HIGHEST_CUST_NUMBER = new BigDecimal("0");
        f34_EXIT_VSAM_READ = "N";
        f35_EXIT_DB2_READ = "N";
        f36_EXIT_IMS_READ = "N";
        f37_WS_V_RETRIED = "N";
        f38_WS_D_RETRIED = "N";
        f39_WS_PROGRAM = "        ";
        f42_NCS_CUST_NO_ACT_NAME = "HBNKCUST";
        f43_NCS_CUST_NO_TEST_SORT = "      ";
        f44_NCS_CUST_NO_FILL = "  ";
        f47_NCS_CUST_NO_RESP = "00";
        f49_WS_TEST_KEY = "    ";
        f50_WS_SORT_CODE = new BigDecimal("0");
        f52_WS_CUSTOMER_RANGE_TOP = " ";
        f53_WS_CUSTOMER_RANGE_MIDDLE = " ";
        f54_WS_CUSTOMER_RANGE_BOTTOM = " ";
        f56_WS_SORT_DIV1 = "  ";
        f57_WS_SORT_DIV2 = "  ";
        f58_WS_SORT_DIV3 = "  ";
        f59_WS_DISP_CUST_NO_VAL = new BigDecimal("0");
        f69_WS_STORM_DRAIN = "N";
        f70_STORM_DRAIN_CONDITION = "                    ";
        f71_SQLCODE_DISPLAY = new BigDecimal("0");
        f72_WS_INVOKING_PROGRAM = "        ";
        f76_WS_POINTER_NUMBER_DISPLAY = new BigDecimal("0");
        f86_WS_ORIG_DATE_DD_X = "  ";
        f88_WS_ORIG_DATE_MM_X = "  ";
        f90_WS_ORIG_DATE_YYYY_X = "    ";
        f97_WS_ABEND_PGM = "ABNDPROC";
        funcRandom.reset();
        DC_1.reset();
    }

    /** The program run on its own (no JCL step, no CICS task, no caller): the PROCEDURE DIVISION from its
     *  initial storage; RETURN-CODE. */
    public int runProgram() {
        initialState();
        resetPerform();
        try {
            perform(0, 26);
        } catch (Goback g) {
            // the program ended
        }
        return Cobol.num(f162_GG_RETURN_CODE, CS).intValue();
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
            Cobol.move(task.transid(), f133_EIBTRNID, CS);
            Cobol.move(task.termid() == null ? "" : task.termid(), f135_EIBTRMID, CS);
            Cobol.store(f134_EIBTASKN, BigDecimal.valueOf(task.taskNumber()), false, CS);
            java.time.LocalDateTime now = task.now();
            Cobol.store(f132_EIBDATE, BigDecimal.valueOf((now.getYear() - 1900) * 1000L + now.getDayOfYear()), false, CS);
            Cobol.store(f131_EIBTIME, BigDecimal.valueOf(now.getHour() * 10000L + now.getMinute() * 100L + now.getSecond()), false, CS);
            switch (task.aid() == null ? "" : task.aid()) {
                default -> { }
            }
            Object ca = task.hasCommarea() ? task.commarea(Object.class) : null;
            int calen = 0;
            if (ca instanceof InqcustDfhcommarea x) {
                in_InqcustDfhcommarea(x, s_DFHCOMMAREA, 0);
                caBack = () -> fill_InqcustDfhcommarea(x, s_DFHCOMMAREA, 0);
                calen = DetCics.eibCalen(task, 269);
            } else if (ca instanceof AbndprocDfhcommarea x) {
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
            Cobol.store(f138_EIBCALEN, BigDecimal.valueOf(calen), false, CS);
            try {
                try {
                    perform(0, 26);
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

    public InqcustDfhcommarea handleLink(InqcustDfhcommarea request) {
        CicsTask.Region region = CicsTask.region();
        CicsTask task = region.linked("INQCUST", request);
        region.run(task, "INQCUST", this::runTask);
        return request;
    }

    public InqcustDfhcommarea handleLink(InqcustDfhcommarea request, byte[] area) {
        CicsTask.Region region = CicsTask.region();
        CicsTask task = region.linked("INQCUST", request, area);
        region.run(task, "INQCUST", this::runTask);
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
                perform(0, 26);
            } catch (Goback g) {
                // the program ended
            }
            return Cobol.num(f162_GG_RETURN_CODE, CS).intValue();
        } finally {
            Cobol.swapTruncBinary(truncBefore);
            Cobol.swapNumprocPfd(pfdBefore);
        }
    }

    @Override
    protected int paragraphCount() { return 27; }

    @Override
    protected int run(int i) {
        switch (i) {
            case 0: return p0();
            case 1: return p1();
            case 2: return p2();
            case 3: return p3();
            case 4: return p4();
            case 5: return p5();
            case 6: return p6();
            case 7: return p7();
            case 8: return p8();
            case 9: return p9();
            case 10: return p10();
            case 11: return p11();
            case 12: return p12();
            case 13: return p13();
            case 14: return p14();
            case 15: return p15();
            case 16: return p16();
            case 17: return p17();
            case 18: return p18();
            case 19: return p19();
            case 20: return p20();
            case 21: return p21();
            case 22: return p22();
            case 23: return p23();
            case 24: return p24();
            case 25: return p25();
            case 26: return p26();
            default: throw new IllegalStateException("paragraph " + i);
        }
    }

    /** PREMIERE. */
    private int p0() {

        return 1;
    }

    /** P010. */
    private int p1() {
        // EXEC CICS HANDLE ABEND LABEL(ABEND-HANDLING) END-EXEC
        task.handleAbend("ABEND-HANDLING");
        // MOVE 'N' TO INQCUST-INQ-SUCCESS
        Cobol.move("N", f127_INQCUST_INQ_SUCCESS, CS);
        // MOVE '0' TO INQCUST-INQ-FAIL-CD
        Cobol.move("0", f128_INQCUST_INQ_FAIL_CD, CS);
        // MOVE SORTCODE TO REQUIRED-SORT-CODE
        Cobol.move(f6_SORTCODE, f27_REQUIRED_SORT_CODE, CS);
        // MOVE INQCUST-CUSTNO TO REQUIRED-CUST-NUMBER
        Cobol.move(f115_INQCUST_CUSTNO, f28_REQUIRED_CUST_NUMBER, CS);
        // IF INQCUST-CUSTNO = 0000000000 OR INQCUST-CUSTNO = 9999999999
        if ((Cobol.cmpNum(f115_INQCUST_CUSTNO, CS).compareTo(D0) == 0 || Cobol.cmpNum(f115_INQCUST_CUSTNO, CS).compareTo(D9999999999) == 0)) {
            // PERFORM READ-CUSTOMER-NCS
            perform(3, 5);
            // IF INQCUST-INQ-SUCCESS = 'Y'
            if (Cobol.compare(f127_INQCUST_INQ_SUCCESS, "Y", CS) == 0) {
                // MOVE NCS-CUST-NO-VALUE TO REQUIRED-CUST-NUMBER
                Cobol.move(f46_NCS_CUST_NO_VALUE, f28_REQUIRED_CUST_NUMBER, CS);
            } else {
                // PERFORM GET-ME-OUT-OF-HERE
                perform(9, 11);
            }
        }
        // IF INQCUST-CUSTNO = 0000000000
        if (Cobol.cmpNum(f115_INQCUST_CUSTNO, CS).compareTo(D0) == 0) {
            // PERFORM GENERATE-RANDOM-CUSTOMER
            perform(21, 23);
            // MOVE RANDOM-CUSTOMER TO REQUIRED-CUST-NUMBER
            Cobol.move(f32_RANDOM_CUSTOMER, f28_REQUIRED_CUST_NUMBER, CS);
        }
        // MOVE 'N' TO EXIT-VSAM-READ
        f34_EXIT_VSAM_READ = "N";
        // MOVE 'N' TO EXIT-DB2-READ
        f35_EXIT_DB2_READ = "N";
        // MOVE 'N' TO WS-D-RETRIED
        f38_WS_D_RETRIED = "N";
        // MOVE 'N' TO WS-V-RETRIED
        f37_WS_V_RETRIED = "N";
        // PERFORM READ-CUSTOMER-VSAM UNTIL EXIT-VSAM-READ = 'Y'
        while (!(f34_EXIT_VSAM_READ.equals("Y"))) {
            perform(6, 8);
        }
        // IF INQCUST-INQ-SUCCESS = 'Y'
        if (Cobol.compare(f127_INQCUST_INQ_SUCCESS, "Y", CS) == 0) {
            // MOVE '0' TO INQCUST-INQ-FAIL-CD
            Cobol.move("0", f128_INQCUST_INQ_FAIL_CD, CS);
            // MOVE CUSTOMER-EYECATCHER OF OUTPUT-DATA TO INQCUST-EYE
            Cobol.move(f9_CUSTOMER_EYECATCHER, f113_INQCUST_EYE, CS);
            // MOVE CUSTOMER-SORTCODE OF OUTPUT-DATA TO INQCUST-SCODE
            Cobol.move(f11_CUSTOMER_SORTCODE, f114_INQCUST_SCODE, CS);
            // MOVE CUSTOMER-NUMBER OF OUTPUT-DATA TO INQCUST-CUSTNO
            Cobol.move(f12_CUSTOMER_NUMBER, f115_INQCUST_CUSTNO, CS);
            // MOVE CUSTOMER-NAME OF OUTPUT-DATA TO INQCUST-NAME
            Cobol.move(f13_CUSTOMER_NAME, f116_INQCUST_NAME, CS);
            // MOVE CUSTOMER-ADDRESS OF OUTPUT-DATA TO INQCUST-ADDR
            Cobol.move(f14_CUSTOMER_ADDRESS, f117_INQCUST_ADDR, CS);
            // MOVE CUSTOMER-DATE-OF-BIRTH OF OUTPUT-DATA TO INQCUST-DOB
            Cobol.move(f15_CUSTOMER_DATE_OF_BIRTH, f118_INQCUST_DOB, CS);
            // MOVE CUSTOMER-CREDIT-SCORE OF OUTPUT-DATA TO INQCUST-CREDIT-SCORE
            Cobol.move(f20_CUSTOMER_CREDIT_SCORE, f122_INQCUST_CREDIT_SCORE, CS);
            // MOVE CUSTOMER-CS-REVIEW-DATE OF OUTPUT-DATA TO INQCUST-CS-REVIEW-DT
            Cobol.move(f21_CUSTOMER_CS_REVIEW_DATE, f123_INQCUST_CS_REVIEW_DT, CS);
        }
        // PERFORM GET-ME-OUT-OF-HERE
        perform(9, 11);
        return 2;
    }

    /** P999. */
    private int p2() {
        // EXIT
        return 3;
    }

    /** READ-CUSTOMER-NCS. */
    private int p3() {

        return 4;
    }

    /** RCN010. */
    private int p4() {
        // PERFORM GET-LAST-CUSTOMER-VSAM
        perform(15, 17);
        // IF INQCUST-INQ-SUCCESS = 'Y'
        if (Cobol.compare(f127_INQCUST_INQ_SUCCESS, "Y", CS) == 0) {
            // MOVE REQUIRED-CUST-NUMBER2 TO NCS-CUST-NO-VALUE
            Cobol.move(f31_REQUIRED_CUST_NUMBER2, f46_NCS_CUST_NO_VALUE, CS);
        }
        return 5;
    }

    /** RCN999. */
    private int p5() {
        // EXIT
        return 6;
    }

    /** READ-CUSTOMER-VSAM. */
    private int p6() {

        return 7;
    }

    /** RCV010. */
    private int p7() {
        // INITIALIZE OUTPUT-DATA
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f7_OUTPUT_DATA.storage(), f7_OUTPUT_DATA.offset() + 0, 4, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f7_OUTPUT_DATA.storage(), f7_OUTPUT_DATA.offset() + 4, 6, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f7_OUTPUT_DATA.storage(), f7_OUTPUT_DATA.offset() + 10, 10, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f7_OUTPUT_DATA.storage(), f7_OUTPUT_DATA.offset() + 20, 60, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f7_OUTPUT_DATA.storage(), f7_OUTPUT_DATA.offset() + 80, 160, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f7_OUTPUT_DATA.storage(), f7_OUTPUT_DATA.offset() + 240, 8, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f7_OUTPUT_DATA.storage(), f7_OUTPUT_DATA.offset() + 248, 3, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f7_OUTPUT_DATA.storage(), f7_OUTPUT_DATA.offset() + 251, 8, 0, false, false, false), CS);
        // EXEC CICS READ FILE('CUSTOMER') RIDFLD(CUSTOMER-KY) INTO(OUTPUT-DATA) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
        byte[] rec2 = DetCics.bytes(f26_CUSTOMER_KY);
        CicsTask.FileRead<byte[]> read1 = task.read("CUSTOMER".stripTrailing(), () -> store("CUSTOMER".stripTrailing()).find(rec2));
        if (read1.record() != null) {
            DetCics.put(f7_OUTPUT_DATA, read1.record());
        }
        Cobol.store(f159_EIBRESP, BigDecimal.valueOf(read1.resp()), false, CS);
        Cobol.store(f160_EIBRESP2, BigDecimal.valueOf(read1.resp2()), false, CS);
        Cobol.store(f4_WS_CICS_RESP, BigDecimal.valueOf(read1.resp()), false, CS);
        Cobol.store(f5_WS_CICS_RESP2, BigDecimal.valueOf(read1.resp2()), false, CS);
        String exit3 = task.abendExit();
        if (exit3 != null) return GOTO | paragraph(exit3);
        if (task.ended()) throw abended();
        // IF WS-CICS-RESP = DFHRESP(NORMAL)
        if (Cobol.num(f4_WS_CICS_RESP, CS).compareTo(D0) == 0) {
            // MOVE 'Y' TO EXIT-VSAM-READ
            f34_EXIT_VSAM_READ = "Y";
            // MOVE 'Y' TO INQCUST-INQ-SUCCESS
            Cobol.move("Y", f127_INQCUST_INQ_SUCCESS, CS);
            // GO TO RCV999
            if (true) return GOTO | 8;
        }
        // IF WS-CICS-RESP = DFHRESP(SYSIDERR)
        if (Cobol.num(f4_WS_CICS_RESP, CS).compareTo(D53) == 0) {
            // PERFORM VARYING SYSIDERR-RETRY FROM 1 BY 1 UNTIL SYSIDERR-RETRY > 100 OR WS-CICS-RESP IS NOT EQUAL TO DFHRESP(SYSIDERR)
            Cobol.move(D1, f1_SYSIDERR_RETRY, CS);
            while (!((Cobol.cmpNum(f1_SYSIDERR_RETRY, CS).compareTo(D100) > 0 || !(Cobol.num(f4_WS_CICS_RESP, CS).compareTo(D53) == 0)))) {
                // EXEC CICS DELAY FOR SECONDS(3) END-EXEC
                int[] planned4 = task.planned("DELAY", "-");
                if (planned4[0] == 0) planned4 = task.delayOrInvreq(CicsTask.delayMillis(null, null, null, Long.valueOf(3), null), CicsTask.delayRange(null, null, null, Long.valueOf(3), null), "DELAY out of range");
                Cobol.store(f159_EIBRESP, BigDecimal.valueOf(planned4[0]), false, CS);
                Cobol.store(f160_EIBRESP2, BigDecimal.valueOf(planned4[1]), false, CS);
                if (planned4[0] != 0) {
                    int to = condition(DetCics.condition(planned4[0]));
                    if (to >= 0) return GOTO | to;
                }
                // EXEC CICS READ FILE('CUSTOMER') RIDFLD(CUSTOMER-KY) INTO(OUTPUT-DATA) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
                byte[] rec6 = DetCics.bytes(f26_CUSTOMER_KY);
                CicsTask.FileRead<byte[]> read5 = task.read("CUSTOMER".stripTrailing(), () -> store("CUSTOMER".stripTrailing()).find(rec6));
                if (read5.record() != null) {
                    DetCics.put(f7_OUTPUT_DATA, read5.record());
                }
                Cobol.store(f159_EIBRESP, BigDecimal.valueOf(read5.resp()), false, CS);
                Cobol.store(f160_EIBRESP2, BigDecimal.valueOf(read5.resp2()), false, CS);
                Cobol.store(f4_WS_CICS_RESP, BigDecimal.valueOf(read5.resp()), false, CS);
                Cobol.store(f5_WS_CICS_RESP2, BigDecimal.valueOf(read5.resp2()), false, CS);
                String exit7 = task.abendExit();
                if (exit7 != null) return GOTO | paragraph(exit7);
                if (task.ended()) throw abended();
                // IF WS-CICS-RESP = DFHRESP(NORMAL)
                if (Cobol.num(f4_WS_CICS_RESP, CS).compareTo(D0) == 0) {
                    // MOVE 'Y' TO EXIT-VSAM-READ
                    f34_EXIT_VSAM_READ = "Y";
                    // MOVE 'Y' TO INQCUST-INQ-SUCCESS
                    Cobol.move("Y", f127_INQCUST_INQ_SUCCESS, CS);
                    // GO TO RCV999
                    if (true) return GOTO | 8;
                }
                Cobol.store(f1_SYSIDERR_RETRY, Cobol.receiverNum(f1_SYSIDERR_RETRY, CS).add(D1), false, CS);
            }
        }
        // IF WS-CICS-RESP = DFHRESP(NOTFND) AND INQCUST-CUSTNO = 0000000000
        if ((Cobol.num(f4_WS_CICS_RESP, CS).compareTo(D13) == 0 && Cobol.cmpNum(f115_INQCUST_CUSTNO, CS).compareTo(D0) == 0)) {
            // IF INQCUST-RETRY < 1000
            if (f2_INQCUST_RETRY.compareTo(D1000) < 0) {
                // PERFORM GENERATE-RANDOM-CUSTOMER-AGAIN
                perform(24, 26);
                // MOVE RANDOM-CUSTOMER TO REQUIRED-CUST-NUMBER
                Cobol.move(f32_RANDOM_CUSTOMER, f28_REQUIRED_CUST_NUMBER, CS);
                // GO TO RCV999
                if (true) return GOTO | 8;
            } else {
                // MOVE 'Y' TO EXIT-VSAM-READ
                f34_EXIT_VSAM_READ = "Y";
                // MOVE 'N' TO INQCUST-INQ-SUCCESS
                Cobol.move("N", f127_INQCUST_INQ_SUCCESS, CS);
                // MOVE '1' TO INQCUST-INQ-FAIL-CD
                Cobol.move("1", f128_INQCUST_INQ_FAIL_CD, CS);
                // GO TO RCV999
                if (true) return GOTO | 8;
            }
        }
        // IF WS-CICS-RESP = DFHRESP(NOTFND) AND INQCUST-CUSTNO = 9999999999 AND WS-V-RETRIED = 'N'
        if (((Cobol.num(f4_WS_CICS_RESP, CS).compareTo(D13) == 0 && Cobol.cmpNum(f115_INQCUST_CUSTNO, CS).compareTo(D9999999999) == 0) && f37_WS_V_RETRIED.equals("N"))) {
            // PERFORM GET-LAST-CUSTOMER-VSAM
            perform(15, 17);
            // MOVE NCS-CUST-NO-VALUE TO REQUIRED-CUST-NUMBER
            Cobol.move(f46_NCS_CUST_NO_VALUE, f28_REQUIRED_CUST_NUMBER, CS);
            // MOVE 'Y' TO WS-V-RETRIED
            f37_WS_V_RETRIED = "Y";
            // GO TO RCV999
            if (true) return GOTO | 8;
        }
        // IF (WS-CICS-RESP = DFHRESP(NOTFND) AND INQCUST-CUSTNO NOT = 9999999999) AND (WS-CICS-RESP = DFHRESP(NOTFND) AND INQCUST-CUSTNO NOT = 0000000000)
        if (((Cobol.num(f4_WS_CICS_RESP, CS).compareTo(D13) == 0 && !(Cobol.cmpNum(f115_INQCUST_CUSTNO, CS).compareTo(D9999999999) == 0)) && (Cobol.num(f4_WS_CICS_RESP, CS).compareTo(D13) == 0 && !(Cobol.cmpNum(f115_INQCUST_CUSTNO, CS).compareTo(D0) == 0)))) {
            // MOVE REQUIRED-CUST-NUMBER TO CUSTOMER-NUMBER OF OUTPUT-DATA
            Cobol.move(f28_REQUIRED_CUST_NUMBER, f12_CUSTOMER_NUMBER, CS);
            // MOVE 'Y' TO EXIT-VSAM-READ
            f34_EXIT_VSAM_READ = "Y";
            // MOVE 'N' TO INQCUST-INQ-SUCCESS
            Cobol.move("N", f127_INQCUST_INQ_SUCCESS, CS);
            // MOVE '1' TO INQCUST-INQ-FAIL-CD
            Cobol.move("1", f128_INQCUST_INQ_FAIL_CD, CS);
            // MOVE SPACES TO INQCUST-ADDR
            Cobol.moveFigurative(Figurative.SPACES, f117_INQCUST_ADDR, CS);
            // MOVE SPACES TO INQCUST-NAME
            Cobol.moveFigurative(Figurative.SPACES, f116_INQCUST_NAME, CS);
            // GO TO RCV999
            if (true) return GOTO | 8;
        }
        // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
        if (!(Cobol.num(f4_WS_CICS_RESP, CS).compareTo(D0) == 0)) {
            // INITIALIZE ABNDINFO-REC
            Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f98_ABNDINFO_REC.storage(), f98_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f98_ABNDINFO_REC.storage(), f98_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f98_ABNDINFO_REC.storage(), f98_ABNDINFO_REC.offset() + 12, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f98_ABNDINFO_REC.storage(), f98_ABNDINFO_REC.offset() + 20, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f98_ABNDINFO_REC.storage(), f98_ABNDINFO_REC.offset() + 24, 10, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f98_ABNDINFO_REC.storage(), f98_ABNDINFO_REC.offset() + 34, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f98_ABNDINFO_REC.storage(), f98_ABNDINFO_REC.offset() + 42, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f98_ABNDINFO_REC.storage(), f98_ABNDINFO_REC.offset() + 46, 8, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f98_ABNDINFO_REC.storage(), f98_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f98_ABNDINFO_REC.storage(), f98_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f98_ABNDINFO_REC.storage(), f98_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f98_ABNDINFO_REC.storage(), f98_ABNDINFO_REC.offset() + 81, 600, false), CS);
            // MOVE EIBRESP TO ABND-RESPCODE
            Cobol.move(f159_EIBRESP, f108_ABND_RESPCODE, CS);
            // MOVE EIBRESP2 TO ABND-RESP2CODE
            Cobol.move(f160_EIBRESP2, f109_ABND_RESP2CODE, CS);
            // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
            DetCics.putText(f102_ABND_APPLID, task.assignApplid(), CS);
            // MOVE EIBTASKN TO ABND-TASKNO-KEY
            Cobol.move(f134_EIBTASKN, f101_ABND_TASKNO_KEY, CS);
            // MOVE EIBTRNID TO ABND-TRANID
            Cobol.move(f133_EIBTRNID, f103_ABND_TRANID, CS);
            // PERFORM POPULATE-TIME-DATE
            perform(18, 20);
            // MOVE WS-ORIG-DATE TO ABND-DATE
            Cobol.move(f78_WS_ORIG_DATE, f104_ABND_DATE, CS);
            // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
            Cobol.string(f105_ABND_TIME, null, CS, Cobol.StringPart.size(f94_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f95_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f95_WS_TIME_NOW_GRP_MM));
            // MOVE WS-U-TIME TO ABND-UTIME-KEY
            Cobol.move(f77_WS_U_TIME, f100_ABND_UTIME_KEY, CS);
            // MOVE 'CVR1' TO ABND-CODE
            Cobol.move("CVR1", f106_ABND_CODE, CS);
            // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
            DetCics.putText(f107_ABND_PROGRAM, "INQCUST ", CS);
            // MOVE ZEROS TO ABND-SQLCODE
            Cobol.moveFigurative(Figurative.ZEROS, f110_ABND_SQLCODE, CS);
            // STRING 'RCV010 - CUSTOMER VSAM RECORD KEY=' DELIMITED BY SIZE, CUSTOMER-KY DELIMITED SIZE, ' GAVE VSAM RC=' DELIMITED BY SIZE, ' EIBRESP=' DELIMITED B
            Cobol.string(f111_ABND_FREEFORM, null, CS, Cobol.StringPart.size("RCV010 - CUSTOMER VSAM RECORD KEY=", CS), Cobol.StringPart.size(f26_CUSTOMER_KY), Cobol.StringPart.size(" GAVE VSAM RC=", CS), Cobol.StringPart.size(" EIBRESP=", CS), Cobol.StringPart.size(f108_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f109_ABND_RESP2CODE));
            // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
            Storage cw10 = Cobol.commarea(f98_ABNDINFO_REC, 681);
            AbndprocDfhcommarea ca9 = out_AbndprocDfhcommarea(Cobol.commarea(f98_ABNDINFO_REC, 681), 0);
            String lr8 = task.link(f97_WS_ABEND_PGM.strip(), ca9, 681, cw10.bytes);
            if ("NORMAL".equals(lr8)) {
                if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca9, cw10, 0); }
                Cobol.commareaBack(cw10, f98_ABNDINFO_REC);
            }
            String exit11 = task.abendExit();
            if (exit11 != null) return GOTO | paragraph(exit11);
            if (task.ended()) throw abended();
            Cobol.store(f159_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr8)), false, CS);
            Cobol.store(f160_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
            if (DetCics.resp(lr8) != 0) {
                int to = condition(DetCics.condition(DetCics.resp(lr8)));
                if (to >= 0) return GOTO | to;
            }
            // DISPLAY 'CUSTOMER VSAM RECORD KEY=' CUSTOMER-KY ' GAVE VSAM RC=' WS-CICS-RESP
            Sysout.display("CUSTOMER VSAM RECORD KEY=", Cobol.displayText(f26_CUSTOMER_KY, CS), " GAVE VSAM RC=", Cobol.displayText(f4_WS_CICS_RESP, CS));
            // IF WS-V-RETRIED = 'Y'
            if (f37_WS_V_RETRIED.equals("Y")) {
                // DISPLAY 'ON A RETRY'
                Sysout.display("ON A RETRY");
            }
            // EXEC CICS ABEND ABCODE('CVR1') CANCEL END-EXEC
            String exit12 = task.abendCancel("CVR1".strip());
            if (exit12 == null) throw abended();
            if (true) return GOTO | paragraph(exit12);
        }
        return 8;
    }

    /** RCV999. */
    private int p8() {
        // EXIT
        return 9;
    }

    /** GET-ME-OUT-OF-HERE. */
    private int p9() {

        return 10;
    }

    /** GMOFH010. */
    private int p10() {
        // EXEC CICS RETURN END-EXEC
        caBack.run();
        task.returnTransid(null, null);
        if (true) throw new Goback();
        return 11;
    }

    /** GMOFH999. */
    private int p11() {
        // EXIT
        return 12;
    }

    /** ABEND-HANDLING. */
    private int p12() {

        return 13;
    }

    /** AH010. */
    private int p13() {
        // EXEC CICS ASSIGN ABCODE(MY-ABEND-CODE) END-EXEC
        DetCics.putText(f68_MY_ABEND_CODE, task.abcode(), CS);
        // EVALUATE MY-ABEND-CODE
        if ((Cobol.compare(f68_MY_ABEND_CODE, "AFCR", CS) == 0) || (Cobol.compare(f68_MY_ABEND_CODE, "AFCS", CS) == 0) || (Cobol.compare(f68_MY_ABEND_CODE, "AFCT", CS) == 0)) {
            // MOVE 'Y' TO WS-STORM-DRAIN
            f69_WS_STORM_DRAIN = "Y";
            // DISPLAY 'INQCUST: Check-For-Storm-Drain-VSAM: Storm ' 'Drain condition (Abend ' MY-ABEND-CODE ') ' 'has been met.'
            Sysout.display("INQCUST: Check-For-Storm-Drain-VSAM: Storm ", "Drain condition (Abend ", Cobol.displayText(f68_MY_ABEND_CODE, CS), ") ", "has been met.");
            // EXEC CICS SYNCPOINT ROLLBACK RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
            int[] planned13 = task.planned("ROLLBACK", "-");
            if (planned13[0] == 0) task.rollback();
            Cobol.store(f159_EIBRESP, BigDecimal.valueOf(planned13[0]), false, CS);
            Cobol.store(f160_EIBRESP2, BigDecimal.valueOf(planned13[1]), false, CS);
            Cobol.store(f4_WS_CICS_RESP, BigDecimal.valueOf(planned13[0]), false, CS);
            Cobol.store(f5_WS_CICS_RESP2, BigDecimal.valueOf(planned13[1]), false, CS);
            // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
            if (!(Cobol.num(f4_WS_CICS_RESP, CS).compareTo(D0) == 0)) {
                // INITIALIZE ABNDINFO-REC
                Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f98_ABNDINFO_REC.storage(), f98_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f98_ABNDINFO_REC.storage(), f98_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f98_ABNDINFO_REC.storage(), f98_ABNDINFO_REC.offset() + 12, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f98_ABNDINFO_REC.storage(), f98_ABNDINFO_REC.offset() + 20, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f98_ABNDINFO_REC.storage(), f98_ABNDINFO_REC.offset() + 24, 10, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f98_ABNDINFO_REC.storage(), f98_ABNDINFO_REC.offset() + 34, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f98_ABNDINFO_REC.storage(), f98_ABNDINFO_REC.offset() + 42, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f98_ABNDINFO_REC.storage(), f98_ABNDINFO_REC.offset() + 46, 8, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f98_ABNDINFO_REC.storage(), f98_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f98_ABNDINFO_REC.storage(), f98_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f98_ABNDINFO_REC.storage(), f98_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f98_ABNDINFO_REC.storage(), f98_ABNDINFO_REC.offset() + 81, 600, false), CS);
                // MOVE EIBRESP TO ABND-RESPCODE
                Cobol.move(f159_EIBRESP, f108_ABND_RESPCODE, CS);
                // MOVE EIBRESP2 TO ABND-RESP2CODE
                Cobol.move(f160_EIBRESP2, f109_ABND_RESP2CODE, CS);
                // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
                DetCics.putText(f102_ABND_APPLID, task.assignApplid(), CS);
                // MOVE EIBTASKN TO ABND-TASKNO-KEY
                Cobol.move(f134_EIBTASKN, f101_ABND_TASKNO_KEY, CS);
                // MOVE EIBTRNID TO ABND-TRANID
                Cobol.move(f133_EIBTRNID, f103_ABND_TRANID, CS);
                // PERFORM POPULATE-TIME-DATE
                perform(18, 20);
                // MOVE WS-ORIG-DATE TO ABND-DATE
                Cobol.move(f78_WS_ORIG_DATE, f104_ABND_DATE, CS);
                // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
                Cobol.string(f105_ABND_TIME, null, CS, Cobol.StringPart.size(f94_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f95_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f95_WS_TIME_NOW_GRP_MM));
                // MOVE WS-U-TIME TO ABND-UTIME-KEY
                Cobol.move(f77_WS_U_TIME, f100_ABND_UTIME_KEY, CS);
                // MOVE 'HROL' TO ABND-CODE
                Cobol.move("HROL", f106_ABND_CODE, CS);
                // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
                DetCics.putText(f107_ABND_PROGRAM, "INQCUST ", CS);
                // MOVE 0 TO ABND-SQLCODE
                Cobol.move(D0, f110_ABND_SQLCODE, CS);
                // STRING 'AH010 -Unable to perform SYNCPOINT ROLLBACK.' DELIMITED BY SIZE, ' Possible integrity issue following VSAM RLS ' DELIMITED BY SIZE, ' abend.' 
                Cobol.string(f111_ABND_FREEFORM, null, CS, Cobol.StringPart.size("AH010 -Unable to perform SYNCPOINT ROLLBACK.", CS), Cobol.StringPart.size(" Possible integrity issue following VSAM RLS ", CS), Cobol.StringPart.size(" abend.", CS), Cobol.StringPart.size(" EIBRESP=", CS), Cobol.StringPart.size(f108_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f109_ABND_RESP2CODE));
                // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
                Storage cw16 = Cobol.commarea(f98_ABNDINFO_REC, 681);
                AbndprocDfhcommarea ca15 = out_AbndprocDfhcommarea(Cobol.commarea(f98_ABNDINFO_REC, 681), 0);
                String lr14 = task.link(f97_WS_ABEND_PGM.strip(), ca15, 681, cw16.bytes);
                if ("NORMAL".equals(lr14)) {
                    if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca15, cw16, 0); }
                    Cobol.commareaBack(cw16, f98_ABNDINFO_REC);
                }
                String exit17 = task.abendExit();
                if (exit17 != null) return GOTO | paragraph(exit17);
                if (task.ended()) throw abended();
                Cobol.store(f159_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr14)), false, CS);
                Cobol.store(f160_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
                if (DetCics.resp(lr14) != 0) {
                    int to = condition(DetCics.condition(DetCics.resp(lr14)));
                    if (to >= 0) return GOTO | to;
                }
                // DISPLAY 'INQCUST: Unable to perform Synpoint Rollback.' ' Possible Integrity issue following VSAM RLS abend' ' RESP CODE=' WS-CICS-RESP ' RESP2 CODE='
                Sysout.display("INQCUST: Unable to perform Synpoint Rollback.", " Possible Integrity issue following VSAM RLS abend", " RESP CODE=", Cobol.displayText(f4_WS_CICS_RESP, CS), " RESP2 CODE=", Cobol.displayText(f5_WS_CICS_RESP2, CS));
                // EXEC CICS ABEND ABCODE ('HROL') CANCEL END-EXEC
                String exit18 = task.abendCancel("HROL".strip());
                if (exit18 == null) throw abended();
                if (true) return GOTO | paragraph(exit18);
            }
            // MOVE 'N' TO INQCUST-INQ-SUCCESS
            Cobol.move("N", f127_INQCUST_INQ_SUCCESS, CS);
            // MOVE '2' TO INQCUST-INQ-FAIL-CD
            Cobol.move("2", f128_INQCUST_INQ_FAIL_CD, CS);
            // EXEC CICS RETURN END-EXEC
            caBack.run();
            task.returnTransid(null, null);
            if (true) throw new Goback();
        }
        // IF WS-STORM-DRAIN = 'N'
        if (f69_WS_STORM_DRAIN.equals("N")) {
            // EXEC CICS ABEND ABCODE( MY-ABEND-CODE) NODUMP END-EXEC
            String exit19 = task.abend(Cobol.text(f68_MY_ABEND_CODE, CS).strip());
            if (exit19 == null) throw abended();
            if (true) return GOTO | paragraph(exit19);
        }
        return 14;
    }

    /** AH999. */
    private int p14() {
        // EXIT
        return 15;
    }

    /** GET-LAST-CUSTOMER-VSAM. */
    private int p15() {

        return 16;
    }

    /** GLCV010. */
    private int p16() {
        // INITIALIZE OUTPUT-DATA
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f7_OUTPUT_DATA.storage(), f7_OUTPUT_DATA.offset() + 0, 4, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f7_OUTPUT_DATA.storage(), f7_OUTPUT_DATA.offset() + 4, 6, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f7_OUTPUT_DATA.storage(), f7_OUTPUT_DATA.offset() + 10, 10, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f7_OUTPUT_DATA.storage(), f7_OUTPUT_DATA.offset() + 20, 60, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f7_OUTPUT_DATA.storage(), f7_OUTPUT_DATA.offset() + 80, 160, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f7_OUTPUT_DATA.storage(), f7_OUTPUT_DATA.offset() + 240, 8, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f7_OUTPUT_DATA.storage(), f7_OUTPUT_DATA.offset() + 248, 3, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f7_OUTPUT_DATA.storage(), f7_OUTPUT_DATA.offset() + 251, 8, 0, false, false, false), CS);
        // MOVE HIGH-VALUES TO CUSTOMER-KY2
        Cobol.moveFigurative(Figurative.HIGH_VALUES, f29_CUSTOMER_KY2, CS);
        // EXEC CICS STARTBR FILE('CUSTOMER') RIDFLD(CUSTOMER-KY2) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
        int resp20 = task.startbr("CUSTOMER".stripTrailing(), new String(DetCics.bytes(f29_CUSTOMER_KY2), CS), false, () -> store("CUSTOMER".stripTrailing()).keys());
        Cobol.store(f159_EIBRESP, BigDecimal.valueOf(resp20), false, CS);
        Cobol.store(f160_EIBRESP2, BigDecimal.valueOf(task.resp2()), false, CS);
        Cobol.store(f4_WS_CICS_RESP, BigDecimal.valueOf(resp20), false, CS);
        Cobol.store(f5_WS_CICS_RESP2, BigDecimal.valueOf(task.resp2()), false, CS);
        String exit21 = task.abendExit();
        if (exit21 != null) return GOTO | paragraph(exit21);
        if (task.ended()) throw abended();
        // IF WS-CICS-RESP = DFHRESP(SYSIDERR)
        if (Cobol.num(f4_WS_CICS_RESP, CS).compareTo(D53) == 0) {
            // PERFORM VARYING SYSIDERR-RETRY FROM 1 BY 1 UNTIL SYSIDERR-RETRY > 100 OR WS-CICS-RESP = DFHRESP(NORMAL) OR WS-CICS-RESP IS NOT EQUAL TO DFHRESP(SYSIDE
            Cobol.move(D1, f1_SYSIDERR_RETRY, CS);
            while (!(((Cobol.cmpNum(f1_SYSIDERR_RETRY, CS).compareTo(D100) > 0 || Cobol.num(f4_WS_CICS_RESP, CS).compareTo(D0) == 0) || !(Cobol.num(f4_WS_CICS_RESP, CS).compareTo(D53) == 0)))) {
                // EXEC CICS DELAY FOR SECONDS(3) END-EXEC
                int[] planned22 = task.planned("DELAY", "-");
                if (planned22[0] == 0) planned22 = task.delayOrInvreq(CicsTask.delayMillis(null, null, null, Long.valueOf(3), null), CicsTask.delayRange(null, null, null, Long.valueOf(3), null), "DELAY out of range");
                Cobol.store(f159_EIBRESP, BigDecimal.valueOf(planned22[0]), false, CS);
                Cobol.store(f160_EIBRESP2, BigDecimal.valueOf(planned22[1]), false, CS);
                if (planned22[0] != 0) {
                    int to = condition(DetCics.condition(planned22[0]));
                    if (to >= 0) return GOTO | to;
                }
                // EXEC CICS STARTBR FILE('CUSTOMER') RIDFLD(CUSTOMER-KY2) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
                int resp23 = task.startbr("CUSTOMER".stripTrailing(), new String(DetCics.bytes(f29_CUSTOMER_KY2), CS), false, () -> store("CUSTOMER".stripTrailing()).keys());
                Cobol.store(f159_EIBRESP, BigDecimal.valueOf(resp23), false, CS);
                Cobol.store(f160_EIBRESP2, BigDecimal.valueOf(task.resp2()), false, CS);
                Cobol.store(f4_WS_CICS_RESP, BigDecimal.valueOf(resp23), false, CS);
                Cobol.store(f5_WS_CICS_RESP2, BigDecimal.valueOf(task.resp2()), false, CS);
                String exit24 = task.abendExit();
                if (exit24 != null) return GOTO | paragraph(exit24);
                if (task.ended()) throw abended();
                Cobol.store(f1_SYSIDERR_RETRY, Cobol.receiverNum(f1_SYSIDERR_RETRY, CS).add(D1), false, CS);
            }
        }
        // IF WS-CICS-RESP IS NOT EQUAL TO DFHRESP(NORMAL)
        if (!(Cobol.num(f4_WS_CICS_RESP, CS).compareTo(D0) == 0)) {
            // MOVE 'N' TO INQCUST-INQ-SUCCESS
            Cobol.move("N", f127_INQCUST_INQ_SUCCESS, CS);
            // MOVE '9' TO INQCUST-INQ-FAIL-CD
            Cobol.move("9", f128_INQCUST_INQ_FAIL_CD, CS);
            // GO TO GLCVE999
            if (true) return GOTO | 17;
        }
        // EXEC CICS READPREV FILE('CUSTOMER') RIDFLD(CUSTOMER-KY2) INTO(OUTPUT-DATA) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
        CicsTask.Browsed read25 = task.readprev("CUSTOMER".stripTrailing(), new String(DetCics.bytes(f29_CUSTOMER_KY2), CS));
        if (read25.normal()) {
            DetCics.put(f29_CUSTOMER_KY2, read25.key().getBytes(CS));
            store("CUSTOMER".stripTrailing()).find(read25.key().getBytes(CS)).ifPresent(b -> DetCics.put(f7_OUTPUT_DATA, b));
        }
        Cobol.store(f159_EIBRESP, BigDecimal.valueOf(read25.resp()), false, CS);
        Cobol.store(f160_EIBRESP2, BigDecimal.valueOf(read25.resp2()), false, CS);
        Cobol.store(f4_WS_CICS_RESP, BigDecimal.valueOf(read25.resp()), false, CS);
        Cobol.store(f5_WS_CICS_RESP2, BigDecimal.valueOf(read25.resp2()), false, CS);
        String exit27 = task.abendExit();
        if (exit27 != null) return GOTO | paragraph(exit27);
        if (task.ended()) throw abended();
        // IF WS-CICS-RESP = DFHRESP(SYSIDERR)
        if (Cobol.num(f4_WS_CICS_RESP, CS).compareTo(D53) == 0) {
            // PERFORM VARYING SYSIDERR-RETRY FROM 1 BY 1 UNTIL SYSIDERR-RETRY > 100 OR WS-CICS-RESP = DFHRESP(NORMAL) OR WS-CICS-RESP IS NOT EQUAL TO DFHRESP(SYSIDE
            Cobol.move(D1, f1_SYSIDERR_RETRY, CS);
            while (!(((Cobol.cmpNum(f1_SYSIDERR_RETRY, CS).compareTo(D100) > 0 || Cobol.num(f4_WS_CICS_RESP, CS).compareTo(D0) == 0) || !(Cobol.num(f4_WS_CICS_RESP, CS).compareTo(D53) == 0)))) {
                // EXEC CICS DELAY FOR SECONDS(3) END-EXEC
                int[] planned28 = task.planned("DELAY", "-");
                if (planned28[0] == 0) planned28 = task.delayOrInvreq(CicsTask.delayMillis(null, null, null, Long.valueOf(3), null), CicsTask.delayRange(null, null, null, Long.valueOf(3), null), "DELAY out of range");
                Cobol.store(f159_EIBRESP, BigDecimal.valueOf(planned28[0]), false, CS);
                Cobol.store(f160_EIBRESP2, BigDecimal.valueOf(planned28[1]), false, CS);
                if (planned28[0] != 0) {
                    int to = condition(DetCics.condition(planned28[0]));
                    if (to >= 0) return GOTO | to;
                }
                // EXEC CICS READPREV FILE('CUSTOMER') RIDFLD(CUSTOMER-KY2) INTO(OUTPUT-DATA) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
                CicsTask.Browsed read29 = task.readprev("CUSTOMER".stripTrailing(), new String(DetCics.bytes(f29_CUSTOMER_KY2), CS));
                if (read29.normal()) {
                    DetCics.put(f29_CUSTOMER_KY2, read29.key().getBytes(CS));
                    store("CUSTOMER".stripTrailing()).find(read29.key().getBytes(CS)).ifPresent(b -> DetCics.put(f7_OUTPUT_DATA, b));
                }
                Cobol.store(f159_EIBRESP, BigDecimal.valueOf(read29.resp()), false, CS);
                Cobol.store(f160_EIBRESP2, BigDecimal.valueOf(read29.resp2()), false, CS);
                Cobol.store(f4_WS_CICS_RESP, BigDecimal.valueOf(read29.resp()), false, CS);
                Cobol.store(f5_WS_CICS_RESP2, BigDecimal.valueOf(read29.resp2()), false, CS);
                String exit31 = task.abendExit();
                if (exit31 != null) return GOTO | paragraph(exit31);
                if (task.ended()) throw abended();
                Cobol.store(f1_SYSIDERR_RETRY, Cobol.receiverNum(f1_SYSIDERR_RETRY, CS).add(D1), false, CS);
            }
        }
        // IF WS-CICS-RESP IS NOT EQUAL TO DFHRESP(NORMAL)
        if (!(Cobol.num(f4_WS_CICS_RESP, CS).compareTo(D0) == 0)) {
            // MOVE 'N' TO INQCUST-INQ-SUCCESS
            Cobol.move("N", f127_INQCUST_INQ_SUCCESS, CS);
            // MOVE '9' TO INQCUST-INQ-FAIL-CD
            Cobol.move("9", f128_INQCUST_INQ_FAIL_CD, CS);
            // GO TO GLCVE999
            if (true) return GOTO | 17;
        }
        // EXEC CICS ENDBR FILE('CUSTOMER') RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
        int resp32 = task.endbr("CUSTOMER".stripTrailing());
        Cobol.store(f159_EIBRESP, BigDecimal.valueOf(resp32), false, CS);
        Cobol.store(f160_EIBRESP2, BigDecimal.valueOf(task.resp2()), false, CS);
        Cobol.store(f4_WS_CICS_RESP, BigDecimal.valueOf(resp32), false, CS);
        Cobol.store(f5_WS_CICS_RESP2, BigDecimal.valueOf(task.resp2()), false, CS);
        String exit33 = task.abendExit();
        if (exit33 != null) return GOTO | paragraph(exit33);
        if (task.ended()) throw abended();
        // IF WS-CICS-RESP = DFHRESP(SYSIDERR)
        if (Cobol.num(f4_WS_CICS_RESP, CS).compareTo(D53) == 0) {
            // PERFORM VARYING SYSIDERR-RETRY FROM 1 BY 1 UNTIL SYSIDERR-RETRY > 100 OR WS-CICS-RESP = DFHRESP(NORMAL) OR WS-CICS-RESP IS NOT EQUAL TO DFHRESP(SYSIDE
            Cobol.move(D1, f1_SYSIDERR_RETRY, CS);
            while (!(((Cobol.cmpNum(f1_SYSIDERR_RETRY, CS).compareTo(D100) > 0 || Cobol.num(f4_WS_CICS_RESP, CS).compareTo(D0) == 0) || !(Cobol.num(f4_WS_CICS_RESP, CS).compareTo(D53) == 0)))) {
                // EXEC CICS DELAY FOR SECONDS(3) END-EXEC
                int[] planned34 = task.planned("DELAY", "-");
                if (planned34[0] == 0) planned34 = task.delayOrInvreq(CicsTask.delayMillis(null, null, null, Long.valueOf(3), null), CicsTask.delayRange(null, null, null, Long.valueOf(3), null), "DELAY out of range");
                Cobol.store(f159_EIBRESP, BigDecimal.valueOf(planned34[0]), false, CS);
                Cobol.store(f160_EIBRESP2, BigDecimal.valueOf(planned34[1]), false, CS);
                if (planned34[0] != 0) {
                    int to = condition(DetCics.condition(planned34[0]));
                    if (to >= 0) return GOTO | to;
                }
                // EXEC CICS ENDBR FILE('CUSTOMER') RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
                int resp35 = task.endbr("CUSTOMER".stripTrailing());
                Cobol.store(f159_EIBRESP, BigDecimal.valueOf(resp35), false, CS);
                Cobol.store(f160_EIBRESP2, BigDecimal.valueOf(task.resp2()), false, CS);
                Cobol.store(f4_WS_CICS_RESP, BigDecimal.valueOf(resp35), false, CS);
                Cobol.store(f5_WS_CICS_RESP2, BigDecimal.valueOf(task.resp2()), false, CS);
                String exit36 = task.abendExit();
                if (exit36 != null) return GOTO | paragraph(exit36);
                if (task.ended()) throw abended();
                Cobol.store(f1_SYSIDERR_RETRY, Cobol.receiverNum(f1_SYSIDERR_RETRY, CS).add(D1), false, CS);
            }
            // IF WS-CICS-RESP IS NOT EQUAL TO DFHRESP(NORMAL)
            if (!(Cobol.num(f4_WS_CICS_RESP, CS).compareTo(D0) == 0)) {
                // MOVE 'N' TO INQCUST-INQ-SUCCESS
                Cobol.move("N", f127_INQCUST_INQ_SUCCESS, CS);
                // MOVE '9' TO INQCUST-INQ-FAIL-CD
                Cobol.move("9", f128_INQCUST_INQ_FAIL_CD, CS);
                // GO TO GLCVE999
                if (true) return GOTO | 17;
            }
        }
        // MOVE 'Y' TO INQCUST-INQ-SUCCESS
        Cobol.move("Y", f127_INQCUST_INQ_SUCCESS, CS);
        return 17;
    }

    /** GLCVE999. */
    private int p17() {
        // EXIT
        return 18;
    }

    /** POPULATE-TIME-DATE. */
    private int p18() {

        return 19;
    }

    /** PTD010. */
    private int p19() {
        // EXEC CICS ASKTIME ABSTIME(WS-U-TIME) END-EXEC
        Cobol.store(f77_WS_U_TIME, BigDecimal.valueOf(task.asktime()), false, CS);
        // EXEC CICS FORMATTIME ABSTIME(WS-U-TIME) DDMMYYYY(WS-ORIG-DATE) TIME(WS-TIME-NOW) DATESEP END-EXEC
        Cobol.move(CicsTask.formatDate(Cobol.num(f77_WS_U_TIME, CS).longValue(), "DDMMYYYY", "/"), f78_WS_ORIG_DATE, CS);
        Cobol.move(CicsTask.formatTime(Cobol.num(f77_WS_U_TIME, CS).longValue(), ""), f92_WS_TIME_NOW, CS);
        return 20;
    }

    /** PTD999. */
    private int p20() {
        // EXIT
        return 21;
    }

    /** GENERATE-RANDOM-CUSTOMER. */
    private int p21() {

        return 22;
    }

    /** GRC010. */
    private int p22() {
        // MOVE ZERO TO INQCUST-RETRY
        f2_INQCUST_RETRY = BigDecimal.ZERO;
        // COMPUTE RANDOM-CUSTOMER = ((NCS-CUST-NO-VALUE - 1) * FUNCTION RANDOM(EIBTASKN)) + 1
        BigDecimal v37 = Cobol.add(Cobol.align(Cobol.subtract(Cobol.num(f46_NCS_CUST_NO_VALUE, CS), DC_1), 0).multiply(funcRandom.next(Cobol.num(f134_EIBTASKN, CS))), DC_1);
        f32_RANDOM_CUSTOMER = Cobol.zoned(v37, 10, 0, false, false, CS);
        return 23;
    }

    /** GRC999. */
    private int p23() {
        // EXIT
        return 24;
    }

    /** GENERATE-RANDOM-CUSTOMER-AGAIN. */
    private int p24() {

        return 25;
    }

    /** GRCA10. */
    private int p25() {
        // ADD 1 TO INQCUST-RETRY GIVING INQCUST-RETRY
        BigDecimal v38 = D1.add(f2_INQCUST_RETRY);
        f2_INQCUST_RETRY = Cobol.zoned(v38, 4, 0, false, false, CS);
        // COMPUTE RANDOM-CUSTOMER = ((NCS-CUST-NO-VALUE - 1) * FUNCTION RANDOM) + 1
        BigDecimal v39 = Cobol.add(Cobol.align(Cobol.subtract(Cobol.num(f46_NCS_CUST_NO_VALUE, CS), DC_1), 0).multiply(funcRandom.next()), DC_1);
        f32_RANDOM_CUSTOMER = Cobol.zoned(v39, 10, 0, false, false, CS);
        return 26;
    }

    /** GRCA99. */
    private int p26() {
        // EXIT
        return 27;
    }

}
