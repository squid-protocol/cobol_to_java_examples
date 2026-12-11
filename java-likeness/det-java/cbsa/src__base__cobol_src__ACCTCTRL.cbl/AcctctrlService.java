// gitgalaxy-det-port: COBOL ACCTCTRL (ACCTCTRL.cbl), translated by rule, statement for statement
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
 * ACCTCTRL: a deterministic port (gitgalaxy/tools/cobol_to_java/det). Storage is the program's own bytes;
 * each statement is the runtime's (cobolrt) rule for it; untranslated statements throw Hole.
 * Statements: 18, translated 18, holes 0.
 */
@Service
public class AcctctrlService extends DetProgram implements AcctctrlServicePort {

    private static final Charset CS = Cobol.recordCharset(CobolRecords.charset());
    public static final String COBOLRT_VERSION = "0.1.0";
    public static final CobolProfile PROFILE = new CobolProfile(CobolProfile.TruncMode.STD, CobolProfile.NumprocMode.NOPFD, CobolProfile.ArithMode.COMPAT, false, false, false, "IBM037", CobolProfile.ZonedataMode.PFD);

    private static final byte[] IMAGE_s_ACCOUNT_KY = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDAwMDAwMDA="));
    private static final byte[] IMAGE_s_SQLCODE_DISPLAY = Base64.getDecoder().decode(String.join("",
            "KzAwMDAwMDAw"));
    private static final byte[] IMAGE_s_WS_PASSED_DATA = Base64.getDecoder().decode(String.join("",
            "ICAgIDAwMDAwMCAgIA=="));
    private static final byte[] IMAGE_s_WS_SORT_DIV = Base64.getDecoder().decode(String.join("",
            "ICAgICAg"));
    private static final byte[] IMAGE_s_ACCOUNT_KY2 = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDAwMDAwMDAwMA=="));
    private static final byte[] IMAGE_s_SQLCA = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAAAAAAAAAAAAAAICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAICAgICAgICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_HV_NUMBER_OF_ACCOUNTS = Base64.getDecoder().decode(String.join("",
            "AAAAAA=="));
    private static final byte[] IMAGE_s_HV_ACCOUNT_SORTCODE = Base64.getDecoder().decode(String.join("",
            "ICAgICAg"));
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
            "ICAgIDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAgIDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwICAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA",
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
    private final Storage s_ACCOUNT_KY = new Storage(IMAGE_s_ACCOUNT_KY.length);
    private final Storage s_SQLCODE_DISPLAY = new Storage(IMAGE_s_SQLCODE_DISPLAY.length);
    private final Storage s_WS_PASSED_DATA = new Storage(IMAGE_s_WS_PASSED_DATA.length);
    private final Storage s_WS_SORT_DIV = new Storage(IMAGE_s_WS_SORT_DIV.length);
    private final Storage s_ACCOUNT_KY2 = new Storage(IMAGE_s_ACCOUNT_KY2.length);
    private final Storage s_SQLCA = new Storage(IMAGE_s_SQLCA.length);
    private final Storage s_HV_NUMBER_OF_ACCOUNTS = new Storage(IMAGE_s_HV_NUMBER_OF_ACCOUNTS.length);
    private final Storage s_HV_ACCOUNT_SORTCODE = new Storage(IMAGE_s_HV_ACCOUNT_SORTCODE.length);
    private final Storage s_WS_U_TIME = new Storage(IMAGE_s_WS_U_TIME.length);
    private final Storage s_WS_ORIG_DATE = new Storage(IMAGE_s_WS_ORIG_DATE.length);
    private final Storage s_WS_ORIG_DATE_GRP_X = new Storage(IMAGE_s_WS_ORIG_DATE_GRP_X.length);
    private final Storage s_WS_TIME_DATA = new Storage(IMAGE_s_WS_TIME_DATA.length);
    private final Storage s_ABNDINFO_REC = new Storage(IMAGE_s_ABNDINFO_REC.length);
    private final Storage s_DFHCOMMAREA = new Storage(IMAGE_s_DFHCOMMAREA.length);
    private final Storage s_DFHEIBLK = new Storage(IMAGE_s_DFHEIBLK.length);
    private final Storage s_GG_RETURN_CODE = new Storage(IMAGE_s_GG_RETURN_CODE.length);

    private final Field accountKy = Field.group(s_ACCOUNT_KY, 0, 14);
    private final Field requiredSortCode = Field.zoned(s_ACCOUNT_KY, 0, 6, 0, false, false, false);
    private final Field sqlcodeDisplay = Field.zoned(s_SQLCODE_DISPLAY, 0, 8, 0, true, true, true);
    private final Field wsPassedData = Field.group(s_WS_PASSED_DATA, 0, 13);
    private final Field wsAccountRange = Field.group(s_WS_PASSED_DATA, 10, 3);
    private final Field wsSortDiv = Field.group(s_WS_SORT_DIV, 0, 6);
    private final Field accountKy2 = Field.group(s_ACCOUNT_KY2, 0, 16);
    private final Field requiredSortCode2 = Field.zoned(s_ACCOUNT_KY2, 0, 6, 0, false, false, false);
    private final Field requiredAcctNumber2 = Field.zoned(s_ACCOUNT_KY2, 6, 10, 0, false, false, false);
    private final Field accountKy2Bytes = Field.alphanumeric(s_ACCOUNT_KY2, 0, 16, false);
    private final Field sqlca = Field.group(s_SQLCA, 0, 136);
    private final Field sqlerrm = Field.group(s_SQLCA, 16, 72);
    private final Field sqlerrd = Field.binary(s_SQLCA, 96, 9, 0, true, true);
    private final Field sqlwarn = Field.group(s_SQLCA, 120, 11);
    private final Field hvNumberOfAccounts = Field.binary(s_HV_NUMBER_OF_ACCOUNTS, 0, 8, 0, true, false);
    private final Field hvAccountSortcode = Field.alphanumeric(s_HV_ACCOUNT_SORTCODE, 0, 6, false);
    private final Field wsUTime = Field.packed(s_WS_U_TIME, 0, 15, 0, true);
    private final Field wsOrigDate = Field.alphanumeric(s_WS_ORIG_DATE, 0, 10, false);
    private final Field wsOrigDateGrp = Field.group(s_WS_ORIG_DATE, 0, 10);
    private final Field wsOrigDateDd = Field.zoned(s_WS_ORIG_DATE, 0, 2, 0, false, false, false);
    private final Field filler61 = Field.alphanumeric(s_WS_ORIG_DATE, 2, 1, false);
    private final Field wsOrigDateMm = Field.zoned(s_WS_ORIG_DATE, 3, 2, 0, false, false, false);
    private final Field filler63 = Field.alphanumeric(s_WS_ORIG_DATE, 5, 1, false);
    private final Field wsOrigDateYyyy = Field.zoned(s_WS_ORIG_DATE, 6, 4, 0, false, false, false);
    private final Field wsOrigDateGrpX = Field.group(s_WS_ORIG_DATE_GRP_X, 0, 10);
    private final Field filler67 = Field.alphanumeric(s_WS_ORIG_DATE_GRP_X, 2, 1, false);
    private final Field filler69 = Field.alphanumeric(s_WS_ORIG_DATE_GRP_X, 5, 1, false);
    private final Field wsTimeData = Field.group(s_WS_TIME_DATA, 0, 6);
    private final Field wsTimeNow = Field.zoned(s_WS_TIME_DATA, 0, 6, 0, false, false, false);
    private final Field wsTimeNowGrp = Field.group(s_WS_TIME_DATA, 0, 6);
    private final Field wsTimeNowGrpHh = Field.zoned(s_WS_TIME_DATA, 0, 2, 0, false, false, false);
    private final Field wsTimeNowGrpMm = Field.zoned(s_WS_TIME_DATA, 2, 2, 0, false, false, false);
    private final Field wsTimeNowGrpSs = Field.zoned(s_WS_TIME_DATA, 4, 2, 0, false, false, false);
    private final Field abndinfoRec = Field.group(s_ABNDINFO_REC, 0, 681);
    private final Field abndVsamKey = Field.group(s_ABNDINFO_REC, 0, 12);
    private final Field dfhcommarea = Field.group(s_DFHCOMMAREA, 0, 98);
    private final Field accountControlRecord = Field.group(s_DFHCOMMAREA, 0, 98);
    private final Field accountControlEyeCatcher = Field.alphanumeric(s_DFHCOMMAREA, 0, 4, false);
    private final Field filler96 = Field.zoned(s_DFHCOMMAREA, 4, 10, 0, false, false, false);
    private final Field accountControlKey = Field.group(s_DFHCOMMAREA, 14, 14);
    private final Field accountControlSortCode = Field.zoned(s_DFHCOMMAREA, 14, 6, 0, false, false, false);
    private final Field accountControlNumber = Field.zoned(s_DFHCOMMAREA, 20, 8, 0, false, false, false);
    private final Field numberOfAccounts = Field.zoned(s_DFHCOMMAREA, 28, 8, 0, false, false, false);
    private final Field lastAccountNumber = Field.zoned(s_DFHCOMMAREA, 36, 8, 0, false, false, false);
    private final Field accountControlSuccessFlag = Field.alphanumeric(s_DFHCOMMAREA, 44, 1, false);
    private final Field accountControlFailCode = Field.alphanumeric(s_DFHCOMMAREA, 45, 1, false);
    private final Field filler104 = Field.zoned(s_DFHCOMMAREA, 46, 6, 2, false, false, false);
    private final Field filler105 = Field.zoned(s_DFHCOMMAREA, 52, 8, 0, false, false, false);
    private final Field filler106 = Field.zoned(s_DFHCOMMAREA, 60, 8, 0, false, false, false);
    private final Field filler107 = Field.zoned(s_DFHCOMMAREA, 68, 8, 0, false, false, false);
    private final Field filler108 = Field.zoned(s_DFHCOMMAREA, 76, 8, 0, false, false, false);
    private final Field filler109 = Field.zoned(s_DFHCOMMAREA, 84, 12, 2, true, false, false);
    private final Field filler110 = Field.alphanumeric(s_DFHCOMMAREA, 96, 2, false);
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
    private BigDecimal sysiderrRetry;  // SYSIDERR-RETRY PIC 999 DISPLAY
    private String dataStoreType;  // DATA-STORE-TYPE PIC X
    private BigDecimal requiredAcctNumber;  // REQUIRED-ACCT-NUMBER PIC 9(8) DISPLAY
    private String exitDb2Read;  // EXIT-DB2-READ PIC X
    private String wsVRetried;  // WS-V-RETRIED PIC X
    private String wsDRetried;  // WS-D-RETRIED PIC X
    private String wsTestKey;  // WS-TEST-KEY PIC X(4)
    private BigDecimal wsSortCode;  // WS-SORT-CODE PIC 9(6) DISPLAY
    private String wsAccountRangeTop;  // WS-ACCOUNT-RANGE-TOP PIC X
    private String wsAccountRangeMiddle;  // WS-ACCOUNT-RANGE-MIDDLE PIC X
    private String wsAccountRangeBottom;  // WS-ACCOUNT-RANGE-BOTTOM PIC X
    private String wsSortDiv1;  // WS-SORT-DIV1 PIC XX
    private String wsSortDiv2;  // WS-SORT-DIV2 PIC XX
    private String wsSortDiv3;  // WS-SORT-DIV3 PIC XX
    private BigDecimal wsDispAcctNoVal;  // WS-DISP-ACCT-NO-VAL PIC S9(18) DISPLAY
    private long wsAcctRecLen;  // WS-ACCT-REC-LEN PIC S9(4) BINARY
    private String ncsUpdated;  // NCS-UPDATED PIC X
    private BigDecimal wsEibtaskn12;  // WS-EIBTASKN12 PIC 9(12) DISPLAY
    private BigDecimal proctranRetry;  // PROCTRAN-RETRY PIC 999 DISPLAY
    private BigDecimal highestAcctNumber;  // HIGHEST-ACCT-NUMBER PIC 9(10) DISPLAY
    private long wsCicsResp;  // WS-CICS-RESP PIC S9(8) BINARY
    private long wsCicsResp2;  // WS-CICS-RESP2 PIC S9(8) BINARY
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
    private BigDecimal sortcode;  // SORTCODE PIC 9(6) DISPLAY
    /** SQLCA's bytes, its typed fields written into them first. */
    private Field pack_sqlca() {
        Cobol.putText(Field.alphanumeric(s_SQLCA, 0, 8, false), sqlcaid, CS);
        Cobol.putBinary(Field.binary(s_SQLCA, 8, 9, 0, true, true), sqlcabc);
        Cobol.putBinary(Field.binary(s_SQLCA, 12, 9, 0, true, true), sqlcode);
        Cobol.putBinary(Field.binary(s_SQLCA, 16, 4, 0, true, true), sqlerrml);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 18, 70, false), sqlerrmc, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 88, 8, false), sqlerrp, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 120, 1, false), sqlwarn0, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 121, 1, false), sqlwarn1, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 122, 1, false), sqlwarn2, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 123, 1, false), sqlwarn3, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 124, 1, false), sqlwarn4, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 125, 1, false), sqlwarn5, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 126, 1, false), sqlwarn6, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 127, 1, false), sqlwarn7, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 128, 1, false), sqlwarn8, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 129, 1, false), sqlwarn9, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 130, 1, false), sqlwarna, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 131, 5, false), sqlstate, CS);
        return sqlca;
    }

    /** SQLCA's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_sqlca() {
        sqlcaid = Cobol.text(Field.alphanumeric(s_SQLCA, 0, 8, false), CS);
        sqlcabc = Cobol.num(Field.binary(s_SQLCA, 8, 9, 0, true, true), CS).longValue();
        sqlcode = Cobol.num(Field.binary(s_SQLCA, 12, 9, 0, true, true), CS).longValue();
        sqlerrml = Cobol.num(Field.binary(s_SQLCA, 16, 4, 0, true, true), CS).longValue();
        sqlerrmc = Cobol.text(Field.alphanumeric(s_SQLCA, 18, 70, false), CS);
        sqlerrp = Cobol.text(Field.alphanumeric(s_SQLCA, 88, 8, false), CS);
        sqlwarn0 = Cobol.text(Field.alphanumeric(s_SQLCA, 120, 1, false), CS);
        sqlwarn1 = Cobol.text(Field.alphanumeric(s_SQLCA, 121, 1, false), CS);
        sqlwarn2 = Cobol.text(Field.alphanumeric(s_SQLCA, 122, 1, false), CS);
        sqlwarn3 = Cobol.text(Field.alphanumeric(s_SQLCA, 123, 1, false), CS);
        sqlwarn4 = Cobol.text(Field.alphanumeric(s_SQLCA, 124, 1, false), CS);
        sqlwarn5 = Cobol.text(Field.alphanumeric(s_SQLCA, 125, 1, false), CS);
        sqlwarn6 = Cobol.text(Field.alphanumeric(s_SQLCA, 126, 1, false), CS);
        sqlwarn7 = Cobol.text(Field.alphanumeric(s_SQLCA, 127, 1, false), CS);
        sqlwarn8 = Cobol.text(Field.alphanumeric(s_SQLCA, 128, 1, false), CS);
        sqlwarn9 = Cobol.text(Field.alphanumeric(s_SQLCA, 129, 1, false), CS);
        sqlwarna = Cobol.text(Field.alphanumeric(s_SQLCA, 130, 1, false), CS);
        sqlstate = Cobol.text(Field.alphanumeric(s_SQLCA, 131, 5, false), CS);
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
            java.util.Map.entry("GMOFH999", 11),
            java.util.Map.entry("GMOFH010", 10),
            java.util.Map.entry("GET-ME-OUT-OF-HERE", 9),
            java.util.Map.entry("PTD999", 8),
            java.util.Map.entry("PTD010", 7),
            java.util.Map.entry("POPULATE-TIME-DATE", 6),
            java.util.Map.entry("WCD999", 5),
            java.util.Map.entry("WCD010", 4),
            java.util.Map.entry("GET-NUMBER-OF-ACCOUNTS-DB2", 3),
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

    private void in_AcctctrlDfhcommarea(AcctctrlDfhcommarea d, Storage s, int base) {
        if (d == null) {
            return;
        }
        Cobol.move(d.getAccountControlEyeCatcher() == null ? "" : d.getAccountControlEyeCatcher(), Field.alphanumeric(s, base + 0, 4, false), CS);
        Cobol.move(d.getAccountControlSortCode() == null ? BigDecimal.ZERO : new BigDecimal(d.getAccountControlSortCode().toString()), Field.zoned(s, base + 14, 6, 0, false, false, false), CS);
        Cobol.move(d.getAccountControlNumber() == null ? BigDecimal.ZERO : new BigDecimal(d.getAccountControlNumber().toString()), Field.zoned(s, base + 20, 8, 0, false, false, false), CS);
        Cobol.move(d.getNumberOfAccounts() == null ? BigDecimal.ZERO : new BigDecimal(d.getNumberOfAccounts().toString()), Field.zoned(s, base + 28, 8, 0, false, false, false), CS);
        Cobol.move(d.getLastAccountNumber() == null ? BigDecimal.ZERO : new BigDecimal(d.getLastAccountNumber().toString()), Field.zoned(s, base + 36, 8, 0, false, false, false), CS);
        Cobol.move(d.getAccountControlSuccessFlag() == null ? "" : d.getAccountControlSuccessFlag(), Field.alphanumeric(s, base + 44, 1, false), CS);
        Cobol.move(d.getAccountControlFailCode() == null ? "" : d.getAccountControlFailCode(), Field.alphanumeric(s, base + 45, 1, false), CS);
    }

    private void fill_AcctctrlDfhcommarea(AcctctrlDfhcommarea d, Storage s, int base) {
        d.setAccountControlEyeCatcher(Cobol.text(Field.alphanumeric(s, base + 0, 4, false), CS));
        d.setAccountControlSortCode(Cobol.num(Field.zoned(s, base + 14, 6, 0, false, false, false), CS).intValue());
        d.setAccountControlNumber(Cobol.num(Field.zoned(s, base + 20, 8, 0, false, false, false), CS).intValue());
        d.setNumberOfAccounts(Cobol.num(Field.zoned(s, base + 28, 8, 0, false, false, false), CS).intValue());
        d.setLastAccountNumber(Cobol.num(Field.zoned(s, base + 36, 8, 0, false, false, false), CS).intValue());
        d.setAccountControlSuccessFlag(Cobol.text(Field.alphanumeric(s, base + 44, 1, false), CS));
        d.setAccountControlFailCode(Cobol.text(Field.alphanumeric(s, base + 45, 1, false), CS));
    }

    private AcctctrlDfhcommarea out_AcctctrlDfhcommarea(Storage s, int base) {
        AcctctrlDfhcommarea d = new AcctctrlDfhcommarea();
        fill_AcctctrlDfhcommarea(d, s, base);
        return d;
    }


    private final AccountRepository accountRepository;
    private final DatasetResolver datasets;
    private final CobolFiles files;
    private final MainframeClock clock;

    public AcctctrlService(AccountRepository accountRepository, DatasetResolver datasets, CobolFiles files, MainframeClock clock) {
        this.accountRepository = accountRepository;
        this.datasets = datasets;
        this.files = files;
        this.clock = clock;
    }

    /** WORKING-STORAGE (and every storage) as its VALUE clauses set it: each entry point starts from here. */
    private void initialState() {
        System.arraycopy(IMAGE_s_ACCOUNT_KY, 0, s_ACCOUNT_KY.bytes, 0, IMAGE_s_ACCOUNT_KY.length);
        System.arraycopy(IMAGE_s_SQLCODE_DISPLAY, 0, s_SQLCODE_DISPLAY.bytes, 0, IMAGE_s_SQLCODE_DISPLAY.length);
        System.arraycopy(IMAGE_s_WS_PASSED_DATA, 0, s_WS_PASSED_DATA.bytes, 0, IMAGE_s_WS_PASSED_DATA.length);
        System.arraycopy(IMAGE_s_WS_SORT_DIV, 0, s_WS_SORT_DIV.bytes, 0, IMAGE_s_WS_SORT_DIV.length);
        System.arraycopy(IMAGE_s_ACCOUNT_KY2, 0, s_ACCOUNT_KY2.bytes, 0, IMAGE_s_ACCOUNT_KY2.length);
        System.arraycopy(IMAGE_s_SQLCA, 0, s_SQLCA.bytes, 0, IMAGE_s_SQLCA.length);
        System.arraycopy(IMAGE_s_HV_NUMBER_OF_ACCOUNTS, 0, s_HV_NUMBER_OF_ACCOUNTS.bytes, 0, IMAGE_s_HV_NUMBER_OF_ACCOUNTS.length);
        System.arraycopy(IMAGE_s_HV_ACCOUNT_SORTCODE, 0, s_HV_ACCOUNT_SORTCODE.bytes, 0, IMAGE_s_HV_ACCOUNT_SORTCODE.length);
        System.arraycopy(IMAGE_s_WS_U_TIME, 0, s_WS_U_TIME.bytes, 0, IMAGE_s_WS_U_TIME.length);
        System.arraycopy(IMAGE_s_WS_ORIG_DATE, 0, s_WS_ORIG_DATE.bytes, 0, IMAGE_s_WS_ORIG_DATE.length);
        System.arraycopy(IMAGE_s_WS_ORIG_DATE_GRP_X, 0, s_WS_ORIG_DATE_GRP_X.bytes, 0, IMAGE_s_WS_ORIG_DATE_GRP_X.length);
        System.arraycopy(IMAGE_s_WS_TIME_DATA, 0, s_WS_TIME_DATA.bytes, 0, IMAGE_s_WS_TIME_DATA.length);
        System.arraycopy(IMAGE_s_ABNDINFO_REC, 0, s_ABNDINFO_REC.bytes, 0, IMAGE_s_ABNDINFO_REC.length);
        System.arraycopy(IMAGE_s_DFHCOMMAREA, 0, s_DFHCOMMAREA.bytes, 0, IMAGE_s_DFHCOMMAREA.length);
        System.arraycopy(IMAGE_s_DFHEIBLK, 0, s_DFHEIBLK.bytes, 0, IMAGE_s_DFHEIBLK.length);
        System.arraycopy(IMAGE_s_GG_RETURN_CODE, 0, s_GG_RETURN_CODE.bytes, 0, IMAGE_s_GG_RETURN_CODE.length);
        sysiderrRetry = new BigDecimal("0");
        dataStoreType = " ";
        requiredAcctNumber = new BigDecimal("0");
        exitDb2Read = "N";
        wsVRetried = "N";
        wsDRetried = "N";
        wsTestKey = "    ";
        wsSortCode = new BigDecimal("0");
        wsAccountRangeTop = " ";
        wsAccountRangeMiddle = " ";
        wsAccountRangeBottom = " ";
        wsSortDiv1 = "  ";
        wsSortDiv2 = "  ";
        wsSortDiv3 = "  ";
        wsDispAcctNoVal = new BigDecimal("0");
        wsAcctRecLen = 0L;
        ncsUpdated = "N";
        wsEibtaskn12 = new BigDecimal("0");
        proctranRetry = new BigDecimal("0");
        highestAcctNumber = new BigDecimal("0");
        wsCicsResp = 0L;
        wsCicsResp2 = 0L;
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
        sortcode = new BigDecimal("987654");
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
            DetSql.closeAll();  // a task's cursors are its own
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
            if (ca instanceof AcctctrlDfhcommarea x) {
                in_AcctctrlDfhcommarea(x, s_DFHCOMMAREA, 0);
                caBack = () -> fill_AcctctrlDfhcommarea(x, s_DFHCOMMAREA, 0);
                calen = DetCics.eibCalen(task, 98);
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

    public AcctctrlDfhcommarea handleLink(AcctctrlDfhcommarea request) {
        CicsTask.Region region = CicsTask.region();
        CicsTask task = region.linked("ACCTCTRL", request);
        region.run(task, "ACCTCTRL", this::runTask);
        return request;
    }

    public AcctctrlDfhcommarea handleLink(AcctctrlDfhcommarea request, byte[] area) {
        CicsTask.Region region = CicsTask.region();
        CicsTask task = region.linked("ACCTCTRL", request, area);
        region.run(task, "ACCTCTRL", this::runTask);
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
        wcd010();
        ptd010();
        gmofh010();
    }

    /** PREMIERE. */
    private void premiere() {

    }

    /** P010. */
    private void p010() {
        // MOVE SORTCODE TO REQUIRED-SORT-CODE
        Cobol.move(sortcode, requiredSortCode, CS);
        // PERFORM GET-NUMBER-OF-ACCOUNTS-DB2
        wcd010();
        // PERFORM GET-ME-OUT-OF-HERE
        gmofh010();
    }

    /** P999. */
    private void p999() {
        // EXIT
    }

    /** GET-NUMBER-OF-ACCOUNTS-DB2. */
    private void getNumberOfAccountsDb2() {

    }

    /** WCD010. */
    private void wcd010() {
        // INITIALIZE DFHCOMMAREA
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(dfhcommarea.storage(), dfhcommarea.offset() + 0, 4, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(dfhcommarea.storage(), dfhcommarea.offset() + 14, 6, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(dfhcommarea.storage(), dfhcommarea.offset() + 20, 8, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(dfhcommarea.storage(), dfhcommarea.offset() + 28, 8, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(dfhcommarea.storage(), dfhcommarea.offset() + 36, 8, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(dfhcommarea.storage(), dfhcommarea.offset() + 44, 1, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(dfhcommarea.storage(), dfhcommarea.offset() + 45, 1, false), CS);
        // MOVE REQUIRED-SORT-CODE TO HV-ACCOUNT-SORTCODE
        Cobol.move(requiredSortCode, hvAccountSortcode, CS);
        // EXEC SQL SELECT COUNT(*) INTO :HV-NUMBER-OF-ACCOUNTS FROM ACCOUNT WHERE ACCOUNT_SORTCODE = :HV-ACCOUNT-SORTCODE END-EXEC
        pack_sqlca();
        java.util.Map<String, Object> sqlParams1 = new java.util.HashMap<>();
        sqlParams1.put("hvAccountSortcode", DetSql.charIn(hvAccountSortcode, CS));
        java.util.Map<String, Object> sqlRow2 = DetSql.selectOne(sqlca, "ACCTCTRL:165", () -> accountRepository.selectL165Acctctrl(sqlParams1), CS);
        if (sqlRow2 != null) {
            DetSql.into(sqlca, sqlRow2, "N", new Field[] {hvNumberOfAccounts}, new Field[] {null}, null, CS);
        }
        unpack_sqlca();
        // IF SQLCODE = ZERO
        if (sqlcode == 0L) {
            // MOVE 'Y' TO ACCOUNT-CONTROL-SUCCESS-FLAG
            Cobol.move("Y", accountControlSuccessFlag, CS);
            // MOVE HV-NUMBER-OF-ACCOUNTS TO NUMBER-OF-ACCOUNTS
            Cobol.move(hvNumberOfAccounts, numberOfAccounts, CS);
        } else {
            // MOVE 'N' TO ACCOUNT-CONTROL-SUCCESS-FLAG
            Cobol.move("N", accountControlSuccessFlag, CS);
            // MOVE SQLCODE TO SQLCODE-DISPLAY
            Cobol.move(BigDecimal.valueOf(sqlcode), sqlcodeDisplay, CS);
        }
    }

    /** WCD999. */
    private void wcd999() {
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

}
