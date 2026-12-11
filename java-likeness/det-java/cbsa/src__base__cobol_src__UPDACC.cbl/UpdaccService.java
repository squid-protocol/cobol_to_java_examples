// gitgalaxy-det-port: COBOL UPDACC (UPDACC.cbl), translated by rule, statement for statement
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
import com.gitgalaxy.modernized.cobolrt.sql.DetSql;
import com.gitgalaxy.modernized.repository.db2.AccountRepository;
import java.math.BigDecimal;
import java.nio.charset.Charset;
import java.util.Base64;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * UPDACC: a deterministic port (gitgalaxy/tools/cobol_to_java/det). Storage is the program's own bytes;
 * each statement is the runtime's (cobolrt) rule for it; untranslated statements throw Hole.
 * Statements: 58, translated 58, holes 0.
 */
@Service
public class UpdaccService extends DetProgram implements UpdaccServicePort {

    private static final Charset CS = Cobol.recordCharset(CobolRecords.charset());
    public static final String COBOLRT_VERSION = "0.1.0";
    public static final CobolProfile PROFILE = new CobolProfile(CobolProfile.TruncMode.STD, CobolProfile.NumprocMode.NOPFD, CobolProfile.ArithMode.COMPAT, false, false, false, "IBM037", CobolProfile.ZonedataMode.PFD);

    private static final byte[] IMAGE_s_SORTCODE = Base64.getDecoder().decode(String.join("",
            "OTg3NjU0"));
    private static final byte[] IMAGE_s_HOST_ACCOUNT_ROW = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgAAAADCAgICAgICAgICAAAAAAICAgICAgICAgICAgICAgICAgICAAAAAAAAAMAAAAAAAADA=="));
    private static final byte[] IMAGE_s_SQLCA = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAAAAAAAAAAAAAAICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAICAgICAgICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_SQLCODE_DISPLAY = Base64.getDecoder().decode(String.join("",
            "KzAwMDAwMDAw"));
    private static final byte[] IMAGE_s_WS_CICS_WORK_AREA = Base64.getDecoder().decode(String.join("",
            "AAAAAAAAAAA="));
    private static final byte[] IMAGE_s_DB2_DATE_REFORMAT = Base64.getDecoder().decode(String.join("",
            "MDAwMCAwMCAwMA=="));
    private static final byte[] IMAGE_s_WS_ACC_DATA = Base64.getDecoder().decode(String.join("",
            "ICAgIDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMCAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDA="));
    private static final byte[] IMAGE_s_DESIRED_ACC_KEY = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDAwMDAwMDA="));
    private static final byte[] IMAGE_s_WS_U_TIME = Base64.getDecoder().decode(String.join("",
            "AAAAAAAAAAw="));
    private static final byte[] IMAGE_s_WS_ORIG_DATE = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_WS_ORIG_DATE_GRP_X = Base64.getDecoder().decode(String.join("",
            "ICAuICAuICAgIA=="));
    private static final byte[] IMAGE_s_CUSTOMER_KY = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDAwMDAwMDA="));
    private static final byte[] IMAGE_s_WS_TIME_DATA = Base64.getDecoder().decode(String.join("",
            "MDAwMDAw"));
    private static final byte[] IMAGE_s_ABNDINFO_REC = Base64.getDecoder().decode(String.join("",
            "AAAAAAAAAAwwMDAwICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgKzAwMDAwMDAwKzAwMDAwMDAwKzAwMDAwMDAwICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_DFHCOMMAREA = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAwMDAwMDAwMCAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAgAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA",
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
    private final Storage s_SORTCODE = new Storage(IMAGE_s_SORTCODE.length);
    private final Storage s_HOST_ACCOUNT_ROW = new Storage(IMAGE_s_HOST_ACCOUNT_ROW.length);
    private final Storage s_SQLCA = new Storage(IMAGE_s_SQLCA.length);
    private final Storage s_SQLCODE_DISPLAY = new Storage(IMAGE_s_SQLCODE_DISPLAY.length);
    private final Storage s_WS_CICS_WORK_AREA = new Storage(IMAGE_s_WS_CICS_WORK_AREA.length);
    private final Storage s_DB2_DATE_REFORMAT = new Storage(IMAGE_s_DB2_DATE_REFORMAT.length);
    private final Storage s_WS_ACC_DATA = new Storage(IMAGE_s_WS_ACC_DATA.length);
    private final Storage s_DESIRED_ACC_KEY = new Storage(IMAGE_s_DESIRED_ACC_KEY.length);
    private final Storage s_WS_U_TIME = new Storage(IMAGE_s_WS_U_TIME.length);
    private final Storage s_WS_ORIG_DATE = new Storage(IMAGE_s_WS_ORIG_DATE.length);
    private final Storage s_WS_ORIG_DATE_GRP_X = new Storage(IMAGE_s_WS_ORIG_DATE_GRP_X.length);
    private final Storage s_CUSTOMER_KY = new Storage(IMAGE_s_CUSTOMER_KY.length);
    private final Storage s_WS_TIME_DATA = new Storage(IMAGE_s_WS_TIME_DATA.length);
    private final Storage s_ABNDINFO_REC = new Storage(IMAGE_s_ABNDINFO_REC.length);
    private final Storage s_DFHCOMMAREA = new Storage(IMAGE_s_DFHCOMMAREA.length);
    private final Storage s_DFHEIBLK = new Storage(IMAGE_s_DFHEIBLK.length);
    private final Storage s_GG_RETURN_CODE = new Storage(IMAGE_s_GG_RETURN_CODE.length);

    private final Field f1_SORTCODE = Field.zoned(s_SORTCODE, 0, 6, 0, false, false, false);
    private final Field f4_HV_ACCOUNT_EYECATCHER = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 0, 4, false);
    private final Field f5_HV_ACCOUNT_CUST_NO = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 4, 10, false);
    private final Field f7_HV_ACCOUNT_SORTCODE = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 14, 6, false);
    private final Field f8_HV_ACCOUNT_ACC_NO = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 20, 8, false);
    private final Field f9_HV_ACCOUNT_ACC_TYPE = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 28, 8, false);
    private final Field f10_HV_ACCOUNT_INT_RATE = Field.packed(s_HOST_ACCOUNT_ROW, 36, 6, 2, true);
    private final Field f11_HV_ACCOUNT_OPENED = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 40, 10, false);
    private final Field f12_HV_ACCOUNT_OVERDRAFT_LIM = Field.binary(s_HOST_ACCOUNT_ROW, 50, 9, 0, true, false);
    private final Field f13_HV_ACCOUNT_LAST_STMT = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 54, 10, false);
    private final Field f14_HV_ACCOUNT_NEXT_STMT = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 64, 10, false);
    private final Field f15_HV_ACCOUNT_AVAIL_BAL = Field.packed(s_HOST_ACCOUNT_ROW, 74, 12, 2, true);
    private final Field f16_HV_ACCOUNT_ACTUAL_BAL = Field.packed(s_HOST_ACCOUNT_ROW, 81, 12, 2, true);
    private final Field f17_SQLCA = Field.group(s_SQLCA, 0, 136);
    private final Field f39_SQLCODE_DISPLAY = Field.zoned(s_SQLCODE_DISPLAY, 0, 8, 0, true, true, true);
    private final Field f43_DB2_DATE_REFORMAT = Field.group(s_DB2_DATE_REFORMAT, 0, 10);
    private final Field f44_DB2_DATE_REF_YR = Field.zoned(s_DB2_DATE_REFORMAT, 0, 4, 0, false, false, false);
    private final Field f46_DB2_DATE_REF_MNTH = Field.zoned(s_DB2_DATE_REFORMAT, 5, 2, 0, false, false, false);
    private final Field f48_DB2_DATE_REF_DAY = Field.zoned(s_DB2_DATE_REFORMAT, 8, 2, 0, false, false, false);
    private final Field f79_DESIRED_SORT_CODE = Field.zoned(s_DESIRED_ACC_KEY, 0, 6, 0, false, false, false);
    private final Field f80_DESIRED_ACC_NO = Field.zoned(s_DESIRED_ACC_KEY, 6, 8, 0, false, false, false);
    private final Field f84_WS_U_TIME = Field.packed(s_WS_U_TIME, 0, 15, 0, true);
    private final Field f85_WS_ORIG_DATE = Field.alphanumeric(s_WS_ORIG_DATE, 0, 10, false);
    private final Field f104_WS_TIME_NOW = Field.zoned(s_WS_TIME_DATA, 0, 6, 0, false, false, false);
    private final Field f125_COMM_EYE = Field.alphanumeric(s_DFHCOMMAREA, 0, 4, false);
    private final Field f126_COMM_CUSTNO = Field.alphanumeric(s_DFHCOMMAREA, 4, 10, false);
    private final Field f127_COMM_SCODE = Field.alphanumeric(s_DFHCOMMAREA, 14, 6, false);
    private final Field f128_COMM_ACCNO = Field.zoned(s_DFHCOMMAREA, 20, 8, 0, false, false, false);
    private final Field f129_COMM_ACC_TYPE = Field.alphanumeric(s_DFHCOMMAREA, 28, 8, false);
    private final Field f130_COMM_INT_RATE = Field.zoned(s_DFHCOMMAREA, 36, 6, 2, false, false, false);
    private final Field f133_COMM_OPENED_DAY = Field.zoned(s_DFHCOMMAREA, 42, 2, 0, false, false, false);
    private final Field f134_COMM_OPENED_MONTH = Field.zoned(s_DFHCOMMAREA, 44, 2, 0, false, false, false);
    private final Field f135_COMM_OPENED_YEAR = Field.zoned(s_DFHCOMMAREA, 46, 4, 0, false, false, false);
    private final Field f136_COMM_OVERDRAFT = Field.zoned(s_DFHCOMMAREA, 50, 8, 0, false, false, false);
    private final Field f139_COMM_LASTST_DAY = Field.zoned(s_DFHCOMMAREA, 58, 2, 0, false, false, false);
    private final Field f140_COMM_LASTST_MONTH = Field.zoned(s_DFHCOMMAREA, 60, 2, 0, false, false, false);
    private final Field f141_COMM_LASTST_YEAR = Field.zoned(s_DFHCOMMAREA, 62, 4, 0, false, false, false);
    private final Field f144_COMM_NEXTST_DAY = Field.zoned(s_DFHCOMMAREA, 66, 2, 0, false, false, false);
    private final Field f145_COMM_NEXTST_MONTH = Field.zoned(s_DFHCOMMAREA, 68, 2, 0, false, false, false);
    private final Field f146_COMM_NEXTST_YEAR = Field.zoned(s_DFHCOMMAREA, 70, 4, 0, false, false, false);
    private final Field f147_COMM_AVAIL_BAL = Field.zoned(s_DFHCOMMAREA, 74, 12, 2, true, false, false);
    private final Field f148_COMM_ACTUAL_BAL = Field.zoned(s_DFHCOMMAREA, 86, 12, 2, true, false, false);
    private final Field f149_COMM_SUCCESS = Field.alphanumeric(s_DFHCOMMAREA, 98, 1, false);
    private final Field f151_EIBTIME = Field.packed(s_DFHEIBLK, 0, 7, 0, true);
    private final Field f152_EIBDATE = Field.packed(s_DFHEIBLK, 4, 7, 0, true);
    private final Field f153_EIBTRNID = Field.alphanumeric(s_DFHEIBLK, 8, 4, false);
    private final Field f154_EIBTASKN = Field.packed(s_DFHEIBLK, 12, 7, 0, true);
    private final Field f155_EIBTRMID = Field.alphanumeric(s_DFHEIBLK, 16, 4, false);
    private final Field f158_EIBCALEN = Field.binary(s_DFHEIBLK, 24, 4, 0, true, false);
    private final Field f182_GG_RETURN_CODE = Field.binary(s_GG_RETURN_CODE, 0, 4, 0, true, false);
    private BigDecimal f2_SYSIDERR_RETRY;  // SYSIDERR-RETRY PIC 999 DISPLAY
    private String f18_SQLCAID;  // SQLCAID PIC X(8)
    private long f19_SQLCABC;  // SQLCABC PIC S9(9) COMP-5
    private long f20_SQLCODE;  // SQLCODE PIC S9(9) COMP-5
    private long f22_SQLERRML;  // SQLERRML PIC S9(4) COMP-5
    private String f23_SQLERRMC;  // SQLERRMC PIC X(70)
    private String f24_SQLERRP;  // SQLERRP PIC X(8)
    private String f27_SQLWARN0;  // SQLWARN0 PIC X
    private String f28_SQLWARN1;  // SQLWARN1 PIC X
    private String f29_SQLWARN2;  // SQLWARN2 PIC X
    private String f30_SQLWARN3;  // SQLWARN3 PIC X
    private String f31_SQLWARN4;  // SQLWARN4 PIC X
    private String f32_SQLWARN5;  // SQLWARN5 PIC X
    private String f33_SQLWARN6;  // SQLWARN6 PIC X
    private String f34_SQLWARN7;  // SQLWARN7 PIC X
    private String f35_SQLWARN8;  // SQLWARN8 PIC X
    private String f36_SQLWARN9;  // SQLWARN9 PIC X
    private String f37_SQLWARNA;  // SQLWARNA PIC X
    private String f38_SQLSTATE;  // SQLSTATE PIC X(5)
    private long f41_WS_CICS_RESP;  // WS-CICS-RESP PIC S9(8) BINARY
    private long f42_WS_CICS_RESP2;  // WS-CICS-RESP2 PIC S9(8) BINARY
    private String f51_ACCOUNT_EYE_CATCHER;  // ACCOUNT-EYE-CATCHER PIC X(4)
    private BigDecimal f52_ACCOUNT_CUST_NO;  // ACCOUNT-CUST-NO PIC 9(10) DISPLAY
    private BigDecimal f54_ACCOUNT_SORT_CODE;  // ACCOUNT-SORT-CODE PIC 9(6) DISPLAY
    private BigDecimal f55_ACCOUNT_NUMBER;  // ACCOUNT-NUMBER PIC 9(8) DISPLAY
    private String f56_ACCOUNT_TYPE;  // ACCOUNT-TYPE PIC X(8)
    private BigDecimal f57_ACCOUNT_INTEREST_RATE;  // ACCOUNT-INTEREST-RATE PIC 9(4)V99 DISPLAY
    private BigDecimal f63_ACCOUNT_OVERDRAFT_LIMIT;  // ACCOUNT-OVERDRAFT-LIMIT PIC 9(8) DISPLAY
    private BigDecimal f74_ACCOUNT_AVAILABLE_BALANCE;  // ACCOUNT-AVAILABLE-BALANCE PIC S9(10)V99 DISPLAY
    private BigDecimal f75_ACCOUNT_ACTUAL_BALANCE;  // ACCOUNT-ACTUAL-BALANCE PIC S9(10)V99 DISPLAY
    private BigDecimal f76_WS_EIBTASKN12;  // WS-EIBTASKN12 PIC 9(12) DISPLAY
    private BigDecimal f77_WS_SQLCODE_DISP;  // WS-SQLCODE-DISP PIC 9(9) DISPLAY
    private BigDecimal f81_NEW_ACCOUNT_AVAILABLE_BALANCE;  // NEW-ACCOUNT-AVAILABLE-BALANCE PIC S9(10)V99 DISPLAY
    private BigDecimal f82_NEW_ACCOUNT_ACTUAL_BALANCE;  // NEW-ACCOUNT-ACTUAL-BALANCE PIC S9(10)V99 DISPLAY
    private long f83_WS_ACC_REC_LEN;  // WS-ACC-REC-LEN PIC S9(4) BINARY
    private String f93_WS_ORIG_DATE_DD_X;  // WS-ORIG-DATE-DD-X PIC XX
    private String f95_WS_ORIG_DATE_MM_X;  // WS-ORIG-DATE-MM-X PIC XX
    private String f97_WS_ORIG_DATE_YYYY_X;  // WS-ORIG-DATE-YYYY-X PIC X(4)
    private String f98_REJ_REASON;  // REJ-REASON PIC XX
    private BigDecimal f100_REQUIRED_SORT_CODE;  // REQUIRED-SORT-CODE PIC 9(6) DISPLAY
    private BigDecimal f101_REQUIRED_ACC_NUM;  // REQUIRED-ACC-NUM PIC 9(8) DISPLAY
    private String f102_STORM_DRAIN_CONDITION;  // STORM-DRAIN-CONDITION PIC X(20)
    private String f109_WS_ABEND_PGM;  // WS-ABEND-PGM PIC X(8)
    private BigDecimal f112_ABND_UTIME_KEY;  // ABND-UTIME-KEY PIC S9(15) PACKED
    private BigDecimal f113_ABND_TASKNO_KEY;  // ABND-TASKNO-KEY PIC 9(4) DISPLAY
    private String f114_ABND_APPLID;  // ABND-APPLID PIC X(8)
    private String f115_ABND_TRANID;  // ABND-TRANID PIC X(4)
    private String f116_ABND_DATE;  // ABND-DATE PIC X(10)
    private String f117_ABND_TIME;  // ABND-TIME PIC X(8)
    private String f118_ABND_CODE;  // ABND-CODE PIC X(4)
    private String f119_ABND_PROGRAM;  // ABND-PROGRAM PIC X(8)
    private BigDecimal f120_ABND_RESPCODE;  // ABND-RESPCODE PIC S9(8) DISPLAY
    private BigDecimal f121_ABND_RESP2CODE;  // ABND-RESP2CODE PIC S9(8) DISPLAY
    private BigDecimal f122_ABND_SQLCODE;  // ABND-SQLCODE PIC S9(8) DISPLAY
    private String f123_ABND_FREEFORM;  // ABND-FREEFORM PIC X(600)
    /** SQLCA's bytes, its typed fields written into them first. */
    private Field pack_f17_SQLCA() {
        Cobol.putText(Field.alphanumeric(s_SQLCA, 0, 8, false), f18_SQLCAID, CS);
        Cobol.putBinary(Field.binary(s_SQLCA, 8, 9, 0, true, true), f19_SQLCABC);
        Cobol.putBinary(Field.binary(s_SQLCA, 12, 9, 0, true, true), f20_SQLCODE);
        Cobol.putBinary(Field.binary(s_SQLCA, 16, 4, 0, true, true), f22_SQLERRML);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 18, 70, false), f23_SQLERRMC, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 88, 8, false), f24_SQLERRP, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 120, 1, false), f27_SQLWARN0, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 121, 1, false), f28_SQLWARN1, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 122, 1, false), f29_SQLWARN2, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 123, 1, false), f30_SQLWARN3, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 124, 1, false), f31_SQLWARN4, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 125, 1, false), f32_SQLWARN5, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 126, 1, false), f33_SQLWARN6, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 127, 1, false), f34_SQLWARN7, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 128, 1, false), f35_SQLWARN8, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 129, 1, false), f36_SQLWARN9, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 130, 1, false), f37_SQLWARNA, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 131, 5, false), f38_SQLSTATE, CS);
        return f17_SQLCA;
    }

    /** SQLCA's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_f17_SQLCA() {
        f18_SQLCAID = Cobol.text(Field.alphanumeric(s_SQLCA, 0, 8, false), CS);
        f19_SQLCABC = Cobol.num(Field.binary(s_SQLCA, 8, 9, 0, true, true), CS).longValue();
        f20_SQLCODE = Cobol.num(Field.binary(s_SQLCA, 12, 9, 0, true, true), CS).longValue();
        f22_SQLERRML = Cobol.num(Field.binary(s_SQLCA, 16, 4, 0, true, true), CS).longValue();
        f23_SQLERRMC = Cobol.text(Field.alphanumeric(s_SQLCA, 18, 70, false), CS);
        f24_SQLERRP = Cobol.text(Field.alphanumeric(s_SQLCA, 88, 8, false), CS);
        f27_SQLWARN0 = Cobol.text(Field.alphanumeric(s_SQLCA, 120, 1, false), CS);
        f28_SQLWARN1 = Cobol.text(Field.alphanumeric(s_SQLCA, 121, 1, false), CS);
        f29_SQLWARN2 = Cobol.text(Field.alphanumeric(s_SQLCA, 122, 1, false), CS);
        f30_SQLWARN3 = Cobol.text(Field.alphanumeric(s_SQLCA, 123, 1, false), CS);
        f31_SQLWARN4 = Cobol.text(Field.alphanumeric(s_SQLCA, 124, 1, false), CS);
        f32_SQLWARN5 = Cobol.text(Field.alphanumeric(s_SQLCA, 125, 1, false), CS);
        f33_SQLWARN6 = Cobol.text(Field.alphanumeric(s_SQLCA, 126, 1, false), CS);
        f34_SQLWARN7 = Cobol.text(Field.alphanumeric(s_SQLCA, 127, 1, false), CS);
        f35_SQLWARN8 = Cobol.text(Field.alphanumeric(s_SQLCA, 128, 1, false), CS);
        f36_SQLWARN9 = Cobol.text(Field.alphanumeric(s_SQLCA, 129, 1, false), CS);
        f37_SQLWARNA = Cobol.text(Field.alphanumeric(s_SQLCA, 130, 1, false), CS);
        f38_SQLSTATE = Cobol.text(Field.alphanumeric(s_SQLCA, 131, 5, false), CS);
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
            java.util.Map.entry("PTD999", 11),
            java.util.Map.entry("PTD010", 10),
            java.util.Map.entry("POPULATE-TIME-DATE", 9),
            java.util.Map.entry("GMOOH999", 8),
            java.util.Map.entry("GMOOH010", 7),
            java.util.Map.entry("GET-ME-OUT-OF-HERE", 6),
            java.util.Map.entry("UAD999", 5),
            java.util.Map.entry("UAD010", 4),
            java.util.Map.entry("UPDATE-ACCOUNT-DB2", 3),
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

    private void in_UpdaccDfhcommarea(UpdaccDfhcommarea d, Storage s, int base) {
        if (d == null) {
            return;
        }
        Cobol.move(d.getCommEye() == null ? "" : d.getCommEye(), Field.alphanumeric(s, base + 0, 4, false), CS);
        Cobol.move(d.getCommCustno() == null ? "" : d.getCommCustno(), Field.alphanumeric(s, base + 4, 10, false), CS);
        Cobol.move(d.getCommScode() == null ? "" : d.getCommScode(), Field.alphanumeric(s, base + 14, 6, false), CS);
        Cobol.move(d.getCommAccno() == null ? BigDecimal.ZERO : new BigDecimal(d.getCommAccno().toString()), Field.zoned(s, base + 20, 8, 0, false, false, false), CS);
        Cobol.move(d.getCommAccType() == null ? "" : d.getCommAccType(), Field.alphanumeric(s, base + 28, 8, false), CS);
        Cobol.move(d.getCommIntRate() == null ? BigDecimal.ZERO : new BigDecimal(d.getCommIntRate().toString()), Field.zoned(s, base + 36, 6, 2, false, false, false), CS);
        Cobol.move(d.getCommOpened() == null ? BigDecimal.ZERO : new BigDecimal(d.getCommOpened().toString()), Field.zoned(s, base + 42, 8, 0, false, false, false), CS);
        Cobol.move(d.getCommOverdraft() == null ? BigDecimal.ZERO : new BigDecimal(d.getCommOverdraft().toString()), Field.zoned(s, base + 50, 8, 0, false, false, false), CS);
        Cobol.move(d.getCommLastStmtDt() == null ? BigDecimal.ZERO : new BigDecimal(d.getCommLastStmtDt().toString()), Field.zoned(s, base + 58, 8, 0, false, false, false), CS);
        Cobol.move(d.getCommNextStmtDt() == null ? BigDecimal.ZERO : new BigDecimal(d.getCommNextStmtDt().toString()), Field.zoned(s, base + 66, 8, 0, false, false, false), CS);
        Cobol.move(d.getCommAvailBal() == null ? BigDecimal.ZERO : new BigDecimal(d.getCommAvailBal().toString()), Field.zoned(s, base + 74, 12, 2, true, false, false), CS);
        Cobol.move(d.getCommActualBal() == null ? BigDecimal.ZERO : new BigDecimal(d.getCommActualBal().toString()), Field.zoned(s, base + 86, 12, 2, true, false, false), CS);
        Cobol.move(d.getCommSuccess() == null ? "" : d.getCommSuccess(), Field.alphanumeric(s, base + 98, 1, false), CS);
    }

    private void fill_UpdaccDfhcommarea(UpdaccDfhcommarea d, Storage s, int base) {
        d.setCommEye(Cobol.text(Field.alphanumeric(s, base + 0, 4, false), CS));
        d.setCommCustno(Cobol.text(Field.alphanumeric(s, base + 4, 10, false), CS));
        d.setCommScode(Cobol.text(Field.alphanumeric(s, base + 14, 6, false), CS));
        d.setCommAccno(Cobol.num(Field.zoned(s, base + 20, 8, 0, false, false, false), CS).intValue());
        d.setCommAccType(Cobol.text(Field.alphanumeric(s, base + 28, 8, false), CS));
        d.setCommIntRate(Cobol.num(Field.zoned(s, base + 36, 6, 2, false, false, false), CS));
        d.setCommOpened(Cobol.num(Field.zoned(s, base + 42, 8, 0, false, false, false), CS).intValue());
        d.setCommOverdraft(Cobol.num(Field.zoned(s, base + 50, 8, 0, false, false, false), CS).intValue());
        d.setCommLastStmtDt(Cobol.num(Field.zoned(s, base + 58, 8, 0, false, false, false), CS).intValue());
        d.setCommNextStmtDt(Cobol.num(Field.zoned(s, base + 66, 8, 0, false, false, false), CS).intValue());
        d.setCommAvailBal(Cobol.num(Field.zoned(s, base + 74, 12, 2, true, false, false), CS));
        d.setCommActualBal(Cobol.num(Field.zoned(s, base + 86, 12, 2, true, false, false), CS));
        d.setCommSuccess(Cobol.text(Field.alphanumeric(s, base + 98, 1, false), CS));
    }

    private UpdaccDfhcommarea out_UpdaccDfhcommarea(Storage s, int base) {
        UpdaccDfhcommarea d = new UpdaccDfhcommarea();
        fill_UpdaccDfhcommarea(d, s, base);
        return d;
    }


    private final AccountRepository accountRepository;
    private final DatasetResolver datasets;
    private final CobolFiles files;
    private final MainframeClock clock;

    public UpdaccService(AccountRepository accountRepository, DatasetResolver datasets, CobolFiles files, MainframeClock clock) {
        this.accountRepository = accountRepository;
        this.datasets = datasets;
        this.files = files;
        this.clock = clock;
    }

    /** WORKING-STORAGE (and every storage) as its VALUE clauses set it: each entry point starts from here. */
    private void initialState() {
        System.arraycopy(IMAGE_s_SORTCODE, 0, s_SORTCODE.bytes, 0, IMAGE_s_SORTCODE.length);
        System.arraycopy(IMAGE_s_HOST_ACCOUNT_ROW, 0, s_HOST_ACCOUNT_ROW.bytes, 0, IMAGE_s_HOST_ACCOUNT_ROW.length);
        System.arraycopy(IMAGE_s_SQLCA, 0, s_SQLCA.bytes, 0, IMAGE_s_SQLCA.length);
        System.arraycopy(IMAGE_s_SQLCODE_DISPLAY, 0, s_SQLCODE_DISPLAY.bytes, 0, IMAGE_s_SQLCODE_DISPLAY.length);
        System.arraycopy(IMAGE_s_WS_CICS_WORK_AREA, 0, s_WS_CICS_WORK_AREA.bytes, 0, IMAGE_s_WS_CICS_WORK_AREA.length);
        System.arraycopy(IMAGE_s_DB2_DATE_REFORMAT, 0, s_DB2_DATE_REFORMAT.bytes, 0, IMAGE_s_DB2_DATE_REFORMAT.length);
        System.arraycopy(IMAGE_s_WS_ACC_DATA, 0, s_WS_ACC_DATA.bytes, 0, IMAGE_s_WS_ACC_DATA.length);
        System.arraycopy(IMAGE_s_DESIRED_ACC_KEY, 0, s_DESIRED_ACC_KEY.bytes, 0, IMAGE_s_DESIRED_ACC_KEY.length);
        System.arraycopy(IMAGE_s_WS_U_TIME, 0, s_WS_U_TIME.bytes, 0, IMAGE_s_WS_U_TIME.length);
        System.arraycopy(IMAGE_s_WS_ORIG_DATE, 0, s_WS_ORIG_DATE.bytes, 0, IMAGE_s_WS_ORIG_DATE.length);
        System.arraycopy(IMAGE_s_WS_ORIG_DATE_GRP_X, 0, s_WS_ORIG_DATE_GRP_X.bytes, 0, IMAGE_s_WS_ORIG_DATE_GRP_X.length);
        System.arraycopy(IMAGE_s_CUSTOMER_KY, 0, s_CUSTOMER_KY.bytes, 0, IMAGE_s_CUSTOMER_KY.length);
        System.arraycopy(IMAGE_s_WS_TIME_DATA, 0, s_WS_TIME_DATA.bytes, 0, IMAGE_s_WS_TIME_DATA.length);
        System.arraycopy(IMAGE_s_ABNDINFO_REC, 0, s_ABNDINFO_REC.bytes, 0, IMAGE_s_ABNDINFO_REC.length);
        System.arraycopy(IMAGE_s_DFHCOMMAREA, 0, s_DFHCOMMAREA.bytes, 0, IMAGE_s_DFHCOMMAREA.length);
        System.arraycopy(IMAGE_s_DFHEIBLK, 0, s_DFHEIBLK.bytes, 0, IMAGE_s_DFHEIBLK.length);
        System.arraycopy(IMAGE_s_GG_RETURN_CODE, 0, s_GG_RETURN_CODE.bytes, 0, IMAGE_s_GG_RETURN_CODE.length);
        f2_SYSIDERR_RETRY = new BigDecimal("0");
        f18_SQLCAID = "        ";
        f19_SQLCABC = 0L;
        f20_SQLCODE = 0L;
        f22_SQLERRML = 0L;
        f23_SQLERRMC = "                                                                      ";
        f24_SQLERRP = "        ";
        f27_SQLWARN0 = " ";
        f28_SQLWARN1 = " ";
        f29_SQLWARN2 = " ";
        f30_SQLWARN3 = " ";
        f31_SQLWARN4 = " ";
        f32_SQLWARN5 = " ";
        f33_SQLWARN6 = " ";
        f34_SQLWARN7 = " ";
        f35_SQLWARN8 = " ";
        f36_SQLWARN9 = " ";
        f37_SQLWARNA = " ";
        f38_SQLSTATE = "     ";
        f41_WS_CICS_RESP = 0L;
        f42_WS_CICS_RESP2 = 0L;
        f51_ACCOUNT_EYE_CATCHER = "    ";
        f52_ACCOUNT_CUST_NO = new BigDecimal("0");
        f54_ACCOUNT_SORT_CODE = new BigDecimal("0");
        f55_ACCOUNT_NUMBER = new BigDecimal("0");
        f56_ACCOUNT_TYPE = "        ";
        f57_ACCOUNT_INTEREST_RATE = new BigDecimal("0");
        f63_ACCOUNT_OVERDRAFT_LIMIT = new BigDecimal("0");
        f74_ACCOUNT_AVAILABLE_BALANCE = new BigDecimal("0");
        f75_ACCOUNT_ACTUAL_BALANCE = new BigDecimal("0");
        f76_WS_EIBTASKN12 = new BigDecimal("0");
        f77_WS_SQLCODE_DISP = new BigDecimal("0");
        f81_NEW_ACCOUNT_AVAILABLE_BALANCE = new BigDecimal("0");
        f82_NEW_ACCOUNT_ACTUAL_BALANCE = new BigDecimal("0");
        f83_WS_ACC_REC_LEN = 0L;
        f93_WS_ORIG_DATE_DD_X = "  ";
        f95_WS_ORIG_DATE_MM_X = "  ";
        f97_WS_ORIG_DATE_YYYY_X = "    ";
        f98_REJ_REASON = "  ";
        f100_REQUIRED_SORT_CODE = new BigDecimal("0");
        f101_REQUIRED_ACC_NUM = new BigDecimal("0");
        f102_STORM_DRAIN_CONDITION = "                    ";
        f109_WS_ABEND_PGM = "ABNDPROC";
        f112_ABND_UTIME_KEY = new BigDecimal("0");
        f113_ABND_TASKNO_KEY = new BigDecimal("0");
        f114_ABND_APPLID = "        ";
        f115_ABND_TRANID = "    ";
        f116_ABND_DATE = "          ";
        f117_ABND_TIME = "        ";
        f118_ABND_CODE = "    ";
        f119_ABND_PROGRAM = "        ";
        f120_ABND_RESPCODE = new BigDecimal("0");
        f121_ABND_RESP2CODE = new BigDecimal("0");
        f122_ABND_SQLCODE = new BigDecimal("0");
        f123_ABND_FREEFORM = "                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        ";
    }

    /** The program run on its own (no JCL step, no CICS task, no caller): the PROCEDURE DIVISION from its
     *  initial storage; RETURN-CODE. */
    public int runProgram() {
        initialState();
        resetPerform();
        try {
            perform(0, 11);
        } catch (Goback g) {
            // the program ended
        }
        return Cobol.num(f182_GG_RETURN_CODE, CS).intValue();
    }

    /** One task of the program: the EIB and COMMAREA from the task, then the PROCEDURE DIVISION. */
    public void runTask(CicsTask task) {
        boolean truncBefore = Cobol.swapTruncBinary(true);  // TRUNC(STD)
        boolean pfdBefore = Cobol.swapNumprocPfd(false);  // NUMPROC(NOPFD)
        try {
            this.task = task;
            DetSql.closeAll();  // a task's cursors are its own
            caBack = () -> { };
            handlers.clear();
            heldKey.clear();
            initialState();
            Cobol.move(task.transid(), f153_EIBTRNID, CS);
            Cobol.move(task.termid() == null ? "" : task.termid(), f155_EIBTRMID, CS);
            Cobol.store(f154_EIBTASKN, BigDecimal.valueOf(task.taskNumber()), false, CS);
            java.time.LocalDateTime now = task.now();
            Cobol.store(f152_EIBDATE, BigDecimal.valueOf((now.getYear() - 1900) * 1000L + now.getDayOfYear()), false, CS);
            Cobol.store(f151_EIBTIME, BigDecimal.valueOf(now.getHour() * 10000L + now.getMinute() * 100L + now.getSecond()), false, CS);
            switch (task.aid() == null ? "" : task.aid()) {
                default -> { }
            }
            Object ca = task.hasCommarea() ? task.commarea(Object.class) : null;
            int calen = 0;
            if (ca instanceof UpdaccDfhcommarea x) {
                in_UpdaccDfhcommarea(x, s_DFHCOMMAREA, 0);
                caBack = () -> fill_UpdaccDfhcommarea(x, s_DFHCOMMAREA, 0);
                calen = DetCics.eibCalen(task, 99);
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
            Cobol.store(f158_EIBCALEN, BigDecimal.valueOf(calen), false, CS);
            try {
                try {
                    perform(0, 11);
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

    public UpdaccDfhcommarea handleLink(UpdaccDfhcommarea request) {
        CicsTask.Region region = CicsTask.region();
        CicsTask task = region.linked("UPDACC", request);
        region.run(task, "UPDACC", this::runTask);
        return request;
    }

    public UpdaccDfhcommarea handleLink(UpdaccDfhcommarea request, byte[] area) {
        CicsTask.Region region = CicsTask.region();
        CicsTask task = region.linked("UPDACC", request, area);
        region.run(task, "UPDACC", this::runTask);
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
            DetSql.closeAll();  // a step's cursors are its own
            initialState();
            try {
                perform(0, 11);
            } catch (Goback g) {
                // the program ended
            }
            return Cobol.num(f182_GG_RETURN_CODE, CS).intValue();
        } finally {
            Cobol.swapTruncBinary(truncBefore);
            Cobol.swapNumprocPfd(pfdBefore);
        }
    }

    @Override
    protected int paragraphCount() { return 12; }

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
            default: throw new IllegalStateException("paragraph " + i);
        }
    }

    /** PREMIERE. */
    private int p0() {

        return 1;
    }

    /** A010. */
    private int p1() {
        // MOVE SORTCODE TO COMM-SCODE
        Cobol.move(f1_SORTCODE, f127_COMM_SCODE, CS);
        // MOVE SORTCODE TO DESIRED-SORT-CODE
        Cobol.move(f1_SORTCODE, f79_DESIRED_SORT_CODE, CS);
        // PERFORM UPDATE-ACCOUNT-DB2
        perform(3, 5);
        // PERFORM GET-ME-OUT-OF-HERE
        perform(6, 8);
        return 2;
    }

    /** A999. */
    private int p2() {
        // EXIT
        return 3;
    }

    /** UPDATE-ACCOUNT-DB2. */
    private int p3() {

        return 4;
    }

    /** UAD010. */
    private int p4() {
        // MOVE COMM-ACCNO TO DESIRED-ACC-NO
        Cobol.move(f128_COMM_ACCNO, f80_DESIRED_ACC_NO, CS);
        // MOVE DESIRED-SORT-CODE TO HV-ACCOUNT-SORTCODE
        Cobol.move(f79_DESIRED_SORT_CODE, f7_HV_ACCOUNT_SORTCODE, CS);
        // MOVE DESIRED-ACC-NO TO HV-ACCOUNT-ACC-NO
        Cobol.move(f80_DESIRED_ACC_NO, f8_HV_ACCOUNT_ACC_NO, CS);
        // EXEC SQL SELECT ACCOUNT_EYECATCHER, ACCOUNT_CUSTOMER_NUMBER, ACCOUNT_SORTCODE, ACCOUNT_NUMBER, ACCOUNT_TYPE, ACCOUNT_INTEREST_RATE, ACCOUNT_OPENED, AC
        pack_f17_SQLCA();
        java.util.Map<String, Object> sqlParams1 = new java.util.HashMap<>();
        sqlParams1.put("hvAccountSortcode", DetSql.charIn(f7_HV_ACCOUNT_SORTCODE, CS));
        sqlParams1.put("hvAccountAccNo", DetSql.charIn(f8_HV_ACCOUNT_ACC_NO, CS));
        java.util.Map<String, Object> sqlRow2 = DetSql.selectOne(f17_SQLCA, "UPDACC:191", () -> accountRepository.selectL191Updacc(sqlParams1), CS);
        if (sqlRow2 != null) {
            DetSql.into(f17_SQLCA, sqlRow2, "XXXXXNXNXXNN", new Field[] {f4_HV_ACCOUNT_EYECATCHER, f5_HV_ACCOUNT_CUST_NO, f7_HV_ACCOUNT_SORTCODE, f8_HV_ACCOUNT_ACC_NO, f9_HV_ACCOUNT_ACC_TYPE, f10_HV_ACCOUNT_INT_RATE, f11_HV_ACCOUNT_OPENED, f12_HV_ACCOUNT_OVERDRAFT_LIM, f13_HV_ACCOUNT_LAST_STMT, f14_HV_ACCOUNT_NEXT_STMT, f15_HV_ACCOUNT_AVAIL_BAL, f16_HV_ACCOUNT_ACTUAL_BAL}, new Field[] {null, null, null, null, null, null, null, null, null, null, null, null}, null, CS);
        }
        unpack_f17_SQLCA();
        // IF SQLCODE NOT = 0
        if (!(f20_SQLCODE == 0L)) {
            // MOVE 'N' TO COMM-SUCCESS
            Cobol.move("N", f149_COMM_SUCCESS, CS);
            // MOVE SQLCODE TO SQLCODE-DISPLAY
            Cobol.move(BigDecimal.valueOf(f20_SQLCODE), f39_SQLCODE_DISPLAY, CS);
            // DISPLAY 'ERROR: UPDACC returned ' SQLCODE-DISPLAY ' on SELECT'
            Sysout.display("ERROR: UPDACC returned ", Cobol.displayText(f39_SQLCODE_DISPLAY, CS), " on SELECT");
            // GO TO UAD999
            if (true) return GOTO | 5;
        }
        // IF (COMM-ACC-TYPE = SPACES OR COMM-ACC-TYPE(1:1) = ' ')
        if ((Cobol.compareFigurative(f129_COMM_ACC_TYPE, Figurative.SPACES, CS) == 0 || Cobol.compare(f129_COMM_ACC_TYPE.ref(1, Integer.valueOf(1)), " ", CS) == 0)) {
            // MOVE 'N' TO COMM-SUCCESS
            Cobol.move("N", f149_COMM_SUCCESS, CS);
            // DISPLAY 'ERROR: UPDACC has invalid account-type'
            Sysout.display("ERROR: UPDACC has invalid account-type");
            // GO TO UAD999
            if (true) return GOTO | 5;
        }
        // MOVE COMM-ACC-TYPE TO HV-ACCOUNT-ACC-TYPE
        Cobol.move(f129_COMM_ACC_TYPE, f9_HV_ACCOUNT_ACC_TYPE, CS);
        // MOVE COMM-OVERDRAFT TO HV-ACCOUNT-OVERDRAFT-LIM
        Cobol.move(f136_COMM_OVERDRAFT, f12_HV_ACCOUNT_OVERDRAFT_LIM, CS);
        // MOVE COMM-INT-RATE TO HV-ACCOUNT-INT-RATE
        Cobol.move(f130_COMM_INT_RATE, f10_HV_ACCOUNT_INT_RATE, CS);
        // EXEC SQL UPDATE ACCOUNT SET ACCOUNT_TYPE = :HV-ACCOUNT-ACC-TYPE, ACCOUNT_INTEREST_RATE = :HV-ACCOUNT-INT-RATE, ACCOUNT_OVERDRAFT_LIMIT = :HV-ACCOUNT-O
        pack_f17_SQLCA();
        java.util.Map<String, Object> sqlParams3 = new java.util.HashMap<>();
        sqlParams3.put("hvAccountAccType", DetSql.charIn(f9_HV_ACCOUNT_ACC_TYPE, CS));
        sqlParams3.put("hvAccountIntRate", DetSql.numIn(f10_HV_ACCOUNT_INT_RATE, CS));
        sqlParams3.put("hvAccountOverdraftLim", DetSql.numIn(f12_HV_ACCOUNT_OVERDRAFT_LIM, CS));
        sqlParams3.put("hvAccountSortcode", DetSql.charIn(f7_HV_ACCOUNT_SORTCODE, CS));
        sqlParams3.put("hvAccountAccNo", DetSql.charIn(f8_HV_ACCOUNT_ACC_NO, CS));
        DetSql.update(f17_SQLCA, "UPDACC:278", () -> accountRepository.updateL278Updacc(sqlParams3), true, CS);
        unpack_f17_SQLCA();
        // IF SQLCODE NOT = 0
        if (!(f20_SQLCODE == 0L)) {
            // MOVE 'N' TO COMM-SUCCESS
            Cobol.move("N", f149_COMM_SUCCESS, CS);
            // MOVE SQLCODE TO SQLCODE-DISPLAY
            Cobol.move(BigDecimal.valueOf(f20_SQLCODE), f39_SQLCODE_DISPLAY, CS);
            // DISPLAY 'ERROR: UPDACC returned ' SQLCODE-DISPLAY ' on UPDATE'
            Sysout.display("ERROR: UPDACC returned ", Cobol.displayText(f39_SQLCODE_DISPLAY, CS), " on UPDATE");
            // GO TO UAD999
            if (true) return GOTO | 5;
        }
        // MOVE HV-ACCOUNT-EYECATCHER TO COMM-EYE
        Cobol.move(f4_HV_ACCOUNT_EYECATCHER, f125_COMM_EYE, CS);
        // MOVE HV-ACCOUNT-CUST-NO TO COMM-CUSTNO
        Cobol.move(f5_HV_ACCOUNT_CUST_NO, f126_COMM_CUSTNO, CS);
        // MOVE HV-ACCOUNT-SORTCODE TO COMM-SCODE
        Cobol.move(f7_HV_ACCOUNT_SORTCODE, f127_COMM_SCODE, CS);
        // MOVE HV-ACCOUNT-ACC-NO TO COMM-ACCNO
        Cobol.move(f8_HV_ACCOUNT_ACC_NO, f128_COMM_ACCNO, CS);
        // MOVE HV-ACCOUNT-ACC-TYPE TO COMM-ACC-TYPE
        Cobol.move(f9_HV_ACCOUNT_ACC_TYPE, f129_COMM_ACC_TYPE, CS);
        // MOVE HV-ACCOUNT-INT-RATE TO COMM-INT-RATE
        Cobol.move(f10_HV_ACCOUNT_INT_RATE, f130_COMM_INT_RATE, CS);
        // INITIALIZE DB2-DATE-REFORMAT
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f43_DB2_DATE_REFORMAT.storage(), f43_DB2_DATE_REFORMAT.offset() + 0, 4, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f43_DB2_DATE_REFORMAT.storage(), f43_DB2_DATE_REFORMAT.offset() + 5, 2, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f43_DB2_DATE_REFORMAT.storage(), f43_DB2_DATE_REFORMAT.offset() + 8, 2, 0, false, false, false), CS);
        // MOVE HV-ACCOUNT-OPENED TO DB2-DATE-REFORMAT
        Cobol.move(f11_HV_ACCOUNT_OPENED, f43_DB2_DATE_REFORMAT, CS);
        // MOVE DB2-DATE-REF-YR TO COMM-OPENED-YEAR
        Cobol.move(f44_DB2_DATE_REF_YR, f135_COMM_OPENED_YEAR, CS);
        // MOVE DB2-DATE-REF-MNTH TO COMM-OPENED-MONTH
        Cobol.move(f46_DB2_DATE_REF_MNTH, f134_COMM_OPENED_MONTH, CS);
        // MOVE DB2-DATE-REF-DAY TO COMM-OPENED-DAY
        Cobol.move(f48_DB2_DATE_REF_DAY, f133_COMM_OPENED_DAY, CS);
        // MOVE HV-ACCOUNT-OVERDRAFT-LIM TO COMM-OVERDRAFT
        Cobol.move(f12_HV_ACCOUNT_OVERDRAFT_LIM, f136_COMM_OVERDRAFT, CS);
        // INITIALIZE DB2-DATE-REFORMAT
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f43_DB2_DATE_REFORMAT.storage(), f43_DB2_DATE_REFORMAT.offset() + 0, 4, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f43_DB2_DATE_REFORMAT.storage(), f43_DB2_DATE_REFORMAT.offset() + 5, 2, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f43_DB2_DATE_REFORMAT.storage(), f43_DB2_DATE_REFORMAT.offset() + 8, 2, 0, false, false, false), CS);
        // MOVE HV-ACCOUNT-LAST-STMT TO DB2-DATE-REFORMAT
        Cobol.move(f13_HV_ACCOUNT_LAST_STMT, f43_DB2_DATE_REFORMAT, CS);
        // MOVE DB2-DATE-REF-YR TO COMM-LASTST-YEAR
        Cobol.move(f44_DB2_DATE_REF_YR, f141_COMM_LASTST_YEAR, CS);
        // MOVE DB2-DATE-REF-MNTH TO COMM-LASTST-MONTH
        Cobol.move(f46_DB2_DATE_REF_MNTH, f140_COMM_LASTST_MONTH, CS);
        // MOVE DB2-DATE-REF-DAY TO COMM-LASTST-DAY
        Cobol.move(f48_DB2_DATE_REF_DAY, f139_COMM_LASTST_DAY, CS);
        // INITIALIZE DB2-DATE-REFORMAT
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f43_DB2_DATE_REFORMAT.storage(), f43_DB2_DATE_REFORMAT.offset() + 0, 4, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f43_DB2_DATE_REFORMAT.storage(), f43_DB2_DATE_REFORMAT.offset() + 5, 2, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f43_DB2_DATE_REFORMAT.storage(), f43_DB2_DATE_REFORMAT.offset() + 8, 2, 0, false, false, false), CS);
        // MOVE HV-ACCOUNT-NEXT-STMT TO DB2-DATE-REFORMAT
        Cobol.move(f14_HV_ACCOUNT_NEXT_STMT, f43_DB2_DATE_REFORMAT, CS);
        // MOVE DB2-DATE-REF-YR TO COMM-NEXTST-YEAR
        Cobol.move(f44_DB2_DATE_REF_YR, f146_COMM_NEXTST_YEAR, CS);
        // MOVE DB2-DATE-REF-MNTH TO COMM-NEXTST-MONTH
        Cobol.move(f46_DB2_DATE_REF_MNTH, f145_COMM_NEXTST_MONTH, CS);
        // MOVE DB2-DATE-REF-DAY TO COMM-NEXTST-DAY
        Cobol.move(f48_DB2_DATE_REF_DAY, f144_COMM_NEXTST_DAY, CS);
        // MOVE HV-ACCOUNT-AVAIL-BAL TO COMM-AVAIL-BAL
        Cobol.move(f15_HV_ACCOUNT_AVAIL_BAL, f147_COMM_AVAIL_BAL, CS);
        // MOVE HV-ACCOUNT-ACTUAL-BAL TO COMM-ACTUAL-BAL
        Cobol.move(f16_HV_ACCOUNT_ACTUAL_BAL, f148_COMM_ACTUAL_BAL, CS);
        // MOVE 'Y' TO COMM-SUCCESS
        Cobol.move("Y", f149_COMM_SUCCESS, CS);
        return 5;
    }

    /** UAD999. */
    private int p5() {
        // EXIT
        return 6;
    }

    /** GET-ME-OUT-OF-HERE. */
    private int p6() {

        return 7;
    }

    /** GMOOH010. */
    private int p7() {
        // EXEC CICS RETURN END-EXEC
        caBack.run();
        task.returnTransid(null, null);
        if (true) throw new Goback();
        return 8;
    }

    /** GMOOH999. */
    private int p8() {
        // EXIT
        return 9;
    }

    /** POPULATE-TIME-DATE. */
    private int p9() {

        return 10;
    }

    /** PTD010. */
    private int p10() {
        // EXEC CICS ASKTIME ABSTIME(WS-U-TIME) END-EXEC
        Cobol.store(f84_WS_U_TIME, BigDecimal.valueOf(task.asktime()), false, CS);
        // EXEC CICS FORMATTIME ABSTIME(WS-U-TIME) DDMMYYYY(WS-ORIG-DATE) TIME(WS-TIME-NOW) DATESEP END-EXEC
        Cobol.move(CicsTask.formatDate(Cobol.num(f84_WS_U_TIME, CS).longValue(), "DDMMYYYY", "/"), f85_WS_ORIG_DATE, CS);
        Cobol.move(CicsTask.formatTime(Cobol.num(f84_WS_U_TIME, CS).longValue(), ""), f104_WS_TIME_NOW, CS);
        return 11;
    }

    /** PTD999. */
    private int p11() {
        // EXIT
        return 12;
    }

}
