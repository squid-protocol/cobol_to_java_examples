// gitgalaxy-det-port: COBOL DELACC (DELACC.cbl), translated by rule, statement for statement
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
import com.gitgalaxy.modernized.repository.db2.ProctranRepository;
import java.math.BigDecimal;
import java.nio.charset.Charset;
import java.util.Base64;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * DELACC: a deterministic port (gitgalaxy/tools/cobol_to_java/det). Storage is the program's own bytes;
 * each statement is the runtime's (cobolrt) rule for it; untranslated statements throw Hole.
 * Statements: 134, translated 134, holes 0.
 */
@Service
public class DelaccService extends DetProgram implements DelaccServicePort {

    private static final Charset CS = Cobol.recordCharset(CobolRecords.charset());
    public static final String COBOLRT_VERSION = "0.1.0";
    public static final CobolProfile PROFILE = new CobolProfile(CobolProfile.TruncMode.STD, CobolProfile.NumprocMode.NOPFD, CobolProfile.ArithMode.COMPAT, false, false, false, "IBM037", CobolProfile.ZonedataMode.PFD);

    private static final byte[] IMAGE_s_SORTCODE = Base64.getDecoder().decode(String.join("",
            "OTg3NjU0"));
    private static final byte[] IMAGE_s_HOST_ACCOUNT_ROW = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgAAAADCAgICAgICAgICAAAAAAICAgICAgICAgICAgICAgICAgICAAAAAAAAAMAAAAAAAADA=="));
    private static final byte[] IMAGE_s_HOST_PROCTRAN_ROW = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAAAAAAAAAM"));
    private static final byte[] IMAGE_s_SQLCA = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAAAAAAAAAAAAAAICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAICAgICAgICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_SQLCODE_DISPLAY = Base64.getDecoder().decode(String.join("",
            "KzAwMDAwMDAw"));
    private static final byte[] IMAGE_s_WS_CICS_WORK_AREA = Base64.getDecoder().decode(String.join("",
            "AAAAAAAAAAArMDAwMDAwMDA="));
    private static final byte[] IMAGE_s_OUTPUT_DATA = Base64.getDecoder().decode(String.join("",
            "ICAgIDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMCAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDA="));
    private static final byte[] IMAGE_s_PROCTRAN_AREA = Base64.getDecoder().decode(String.join("",
            "ICAgIDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgMDAwMDAwMDAwMDAw"));
    private static final byte[] IMAGE_s_ACCOUNT_ACT_BAL_STORE = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDAwMDB7"));
    private static final byte[] IMAGE_s_RETURNED_DATA = Base64.getDecoder().decode(String.join("",
            "ICAgIDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMCAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDA="));
    private static final byte[] IMAGE_s_DESIRED_KEY = Base64.getDecoder().decode(String.join("",
            "AAAAAAAAAAA="));
    private static final byte[] IMAGE_s_DB2_DATE_REFORMAT = Base64.getDecoder().decode(String.join("",
            "MDAwMCAwMCAwMA=="));
    private static final byte[] IMAGE_s_WS_EIBTASKN12 = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDAwMDAw"));
    private static final byte[] IMAGE_s_ACCOUNT_KEY_RID = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDAwMDAwMDA="));
    private static final byte[] IMAGE_s_WS_U_TIME = Base64.getDecoder().decode(String.join("",
            "AAAAAAAAAAw="));
    private static final byte[] IMAGE_s_WS_ORIG_DATE = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_WS_ORIG_DATE_GRP_X = Base64.getDecoder().decode(String.join("",
            "ICAuICAuICAgIA=="));
    private static final byte[] IMAGE_s_ACCOUNT_CONTROL = Base64.getDecoder().decode(String.join("",
            "ICAgIDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAgIDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwICA="));
    private static final byte[] IMAGE_s_WS_TIME_DATA = Base64.getDecoder().decode(String.join("",
            "MDAwMDAw"));
    private static final byte[] IMAGE_s_ABNDINFO_REC = Base64.getDecoder().decode(String.join("",
            "AAAAAAAAAAwwMDAwICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgKzAwMDAwMDAwKzAwMDAwMDAwKzAwMDAwMDAwICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_DFHCOMMAREA = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAwMDAwMDAwMCAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAgICAgICAgICAgICAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA",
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
    private final Storage s_HOST_PROCTRAN_ROW = new Storage(IMAGE_s_HOST_PROCTRAN_ROW.length);
    private final Storage s_SQLCA = new Storage(IMAGE_s_SQLCA.length);
    private final Storage s_SQLCODE_DISPLAY = new Storage(IMAGE_s_SQLCODE_DISPLAY.length);
    private final Storage s_WS_CICS_WORK_AREA = new Storage(IMAGE_s_WS_CICS_WORK_AREA.length);
    private final Storage s_OUTPUT_DATA = new Storage(IMAGE_s_OUTPUT_DATA.length);
    private final Storage s_PROCTRAN_AREA = new Storage(IMAGE_s_PROCTRAN_AREA.length);
    private final Storage s_ACCOUNT_ACT_BAL_STORE = new Storage(IMAGE_s_ACCOUNT_ACT_BAL_STORE.length);
    private final Storage s_RETURNED_DATA = new Storage(IMAGE_s_RETURNED_DATA.length);
    private final Storage s_DESIRED_KEY = new Storage(IMAGE_s_DESIRED_KEY.length);
    private final Storage s_DB2_DATE_REFORMAT = new Storage(IMAGE_s_DB2_DATE_REFORMAT.length);
    private final Storage s_WS_EIBTASKN12 = new Storage(IMAGE_s_WS_EIBTASKN12.length);
    private final Storage s_ACCOUNT_KEY_RID = new Storage(IMAGE_s_ACCOUNT_KEY_RID.length);
    private final Storage s_WS_U_TIME = new Storage(IMAGE_s_WS_U_TIME.length);
    private final Storage s_WS_ORIG_DATE = new Storage(IMAGE_s_WS_ORIG_DATE.length);
    private final Storage s_WS_ORIG_DATE_GRP_X = new Storage(IMAGE_s_WS_ORIG_DATE_GRP_X.length);
    private final Storage s_ACCOUNT_CONTROL = new Storage(IMAGE_s_ACCOUNT_CONTROL.length);
    private final Storage s_WS_TIME_DATA = new Storage(IMAGE_s_WS_TIME_DATA.length);
    private final Storage s_ABNDINFO_REC = new Storage(IMAGE_s_ABNDINFO_REC.length);
    private final Storage s_DFHCOMMAREA = new Storage(IMAGE_s_DFHCOMMAREA.length);
    private final Storage s_DFHEIBLK = new Storage(IMAGE_s_DFHEIBLK.length);
    private final Storage s_GG_RETURN_CODE = new Storage(IMAGE_s_GG_RETURN_CODE.length);

    private final Field f1_SORTCODE = Field.zoned(s_SORTCODE, 0, 6, 0, false, false, false);
    private final Field f6_HV_ACCOUNT_EYECATCHER = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 0, 4, false);
    private final Field f7_HV_ACCOUNT_CUST_NO = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 4, 10, false);
    private final Field f8_HV_ACCOUNT_SORTCODE = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 14, 6, false);
    private final Field f9_HV_ACCOUNT_ACC_NO = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 20, 8, false);
    private final Field f10_HV_ACCOUNT_ACC_TYPE = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 28, 8, false);
    private final Field f11_HV_ACCOUNT_INT_RATE = Field.packed(s_HOST_ACCOUNT_ROW, 36, 6, 2, true);
    private final Field f12_HV_ACCOUNT_OPENED = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 40, 10, false);
    private final Field f13_HV_ACCOUNT_OVERDRAFT_LIM = Field.binary(s_HOST_ACCOUNT_ROW, 50, 9, 0, true, false);
    private final Field f14_HV_ACCOUNT_LAST_STMT = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 54, 10, false);
    private final Field f15_HV_ACCOUNT_NEXT_STMT = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 64, 10, false);
    private final Field f16_HV_ACCOUNT_AVAIL_BAL = Field.packed(s_HOST_ACCOUNT_ROW, 74, 12, 2, true);
    private final Field f17_HV_ACCOUNT_ACTUAL_BAL = Field.packed(s_HOST_ACCOUNT_ROW, 81, 12, 2, true);
    private final Field f18_HOST_PROCTRAN_ROW = Field.group(s_HOST_PROCTRAN_ROW, 0, 96);
    private final Field f19_HV_PROCTRAN_EYECATCHER = Field.alphanumeric(s_HOST_PROCTRAN_ROW, 0, 4, false);
    private final Field f20_HV_PROCTRAN_SORT_CODE = Field.alphanumeric(s_HOST_PROCTRAN_ROW, 4, 6, false);
    private final Field f21_HV_PROCTRAN_ACC_NUMBER = Field.alphanumeric(s_HOST_PROCTRAN_ROW, 10, 8, false);
    private final Field f22_HV_PROCTRAN_DATE = Field.alphanumeric(s_HOST_PROCTRAN_ROW, 18, 10, false);
    private final Field f23_HV_PROCTRAN_TIME = Field.alphanumeric(s_HOST_PROCTRAN_ROW, 28, 6, false);
    private final Field f24_HV_PROCTRAN_REF = Field.alphanumeric(s_HOST_PROCTRAN_ROW, 34, 12, false);
    private final Field f25_HV_PROCTRAN_TYPE = Field.alphanumeric(s_HOST_PROCTRAN_ROW, 46, 3, false);
    private final Field f26_HV_PROCTRAN_DESC = Field.alphanumeric(s_HOST_PROCTRAN_ROW, 49, 40, false);
    private final Field f27_HV_PROCTRAN_AMOUNT = Field.packed(s_HOST_PROCTRAN_ROW, 89, 12, 2, true);
    private final Field f28_SQLCA = Field.group(s_SQLCA, 0, 136);
    private final Field f50_SQLCODE_DISPLAY = Field.zoned(s_SQLCODE_DISPLAY, 0, 8, 0, true, true, true);
    private final Field f57_OUTPUT_DATA = Field.group(s_OUTPUT_DATA, 0, 98);
    private final Field f60_ACCOUNT_CUST_NO = Field.zoned(s_OUTPUT_DATA, 4, 10, 0, false, false, false);
    private final Field f62_ACCOUNT_SORT_CODE = Field.zoned(s_OUTPUT_DATA, 14, 6, 0, false, false, false);
    private final Field f63_ACCOUNT_NUMBER = Field.zoned(s_OUTPUT_DATA, 20, 8, 0, false, false, false);
    private final Field f65_ACCOUNT_INTEREST_RATE = Field.zoned(s_OUTPUT_DATA, 36, 6, 2, false, false, false);
    private final Field f66_ACCOUNT_OPENED = Field.zoned(s_OUTPUT_DATA, 42, 8, 0, false, false, false);
    private final Field f68_ACCOUNT_OPENED_DAY = Field.zoned(s_OUTPUT_DATA, 42, 2, 0, false, false, false);
    private final Field f69_ACCOUNT_OPENED_MONTH = Field.zoned(s_OUTPUT_DATA, 44, 2, 0, false, false, false);
    private final Field f70_ACCOUNT_OPENED_YEAR = Field.zoned(s_OUTPUT_DATA, 46, 4, 0, false, false, false);
    private final Field f71_ACCOUNT_OVERDRAFT_LIMIT = Field.zoned(s_OUTPUT_DATA, 50, 8, 0, false, false, false);
    private final Field f72_ACCOUNT_LAST_STMT_DATE = Field.zoned(s_OUTPUT_DATA, 58, 8, 0, false, false, false);
    private final Field f74_ACCOUNT_LAST_STMT_DAY = Field.zoned(s_OUTPUT_DATA, 58, 2, 0, false, false, false);
    private final Field f75_ACCOUNT_LAST_STMT_MONTH = Field.zoned(s_OUTPUT_DATA, 60, 2, 0, false, false, false);
    private final Field f76_ACCOUNT_LAST_STMT_YEAR = Field.zoned(s_OUTPUT_DATA, 62, 4, 0, false, false, false);
    private final Field f77_ACCOUNT_NEXT_STMT_DATE = Field.zoned(s_OUTPUT_DATA, 66, 8, 0, false, false, false);
    private final Field f79_ACCOUNT_NEXT_STMT_DAY = Field.zoned(s_OUTPUT_DATA, 66, 2, 0, false, false, false);
    private final Field f80_ACCOUNT_NEXT_STMT_MONTH = Field.zoned(s_OUTPUT_DATA, 68, 2, 0, false, false, false);
    private final Field f81_ACCOUNT_NEXT_STMT_YEAR = Field.zoned(s_OUTPUT_DATA, 70, 4, 0, false, false, false);
    private final Field f82_ACCOUNT_AVAILABLE_BALANCE = Field.zoned(s_OUTPUT_DATA, 74, 12, 2, true, false, false);
    private final Field f83_ACCOUNT_ACTUAL_BALANCE = Field.zoned(s_OUTPUT_DATA, 86, 12, 2, true, false, false);
    private final Field f105_PROC_TRAN_DESC = Field.alphanumeric(s_PROCTRAN_AREA, 47, 40, false);
    private final Field f111_PROC_DESC_DELACC_CUSTOMER = Field.zoned(s_PROCTRAN_AREA, 47, 10, 0, false, false, false);
    private final Field f112_PROC_DESC_DELACC_ACCTYPE = Field.alphanumeric(s_PROCTRAN_AREA, 57, 8, false);
    private final Field f113_PROC_DESC_DELACC_LAST_DD = Field.zoned(s_PROCTRAN_AREA, 65, 2, 0, false, false, false);
    private final Field f114_PROC_DESC_DELACC_LAST_MM = Field.zoned(s_PROCTRAN_AREA, 67, 2, 0, false, false, false);
    private final Field f115_PROC_DESC_DELACC_LAST_YYYY = Field.zoned(s_PROCTRAN_AREA, 69, 4, 0, false, false, false);
    private final Field f116_PROC_DESC_DELACC_NEXT_DD = Field.zoned(s_PROCTRAN_AREA, 73, 2, 0, false, false, false);
    private final Field f117_PROC_DESC_DELACC_NEXT_MM = Field.zoned(s_PROCTRAN_AREA, 75, 2, 0, false, false, false);
    private final Field f118_PROC_DESC_DELACC_NEXT_YYYY = Field.zoned(s_PROCTRAN_AREA, 77, 4, 0, false, false, false);
    private final Field f119_PROC_DESC_DELACC_FOOTER = Field.alphanumeric(s_PROCTRAN_AREA, 81, 6, false);
    private final Field f151_ACCOUNT_ACT_BAL_STORE = Field.zoned(s_ACCOUNT_ACT_BAL_STORE, 0, 12, 2, true, false, false);
    private final Field f167_DB2_DATE_REFORMAT = Field.group(s_DB2_DATE_REFORMAT, 0, 10);
    private final Field f168_DB2_DATE_REF_YR = Field.zoned(s_DB2_DATE_REFORMAT, 0, 4, 0, false, false, false);
    private final Field f170_DB2_DATE_REF_MNTH = Field.zoned(s_DB2_DATE_REFORMAT, 5, 2, 0, false, false, false);
    private final Field f172_DB2_DATE_REF_DAY = Field.zoned(s_DB2_DATE_REFORMAT, 8, 2, 0, false, false, false);
    private final Field f177_WS_EIBTASKN12 = Field.zoned(s_WS_EIBTASKN12, 0, 12, 0, false, false, false);
    private final Field f185_WS_U_TIME = Field.packed(s_WS_U_TIME, 0, 15, 0, true);
    private final Field f186_WS_ORIG_DATE = Field.alphanumeric(s_WS_ORIG_DATE, 0, 10, false);
    private final Field f193_WS_ORIG_DATE_GRP_X = Field.group(s_WS_ORIG_DATE_GRP_X, 0, 10);
    private final Field f220_WS_TIME_NOW = Field.zoned(s_WS_TIME_DATA, 0, 6, 0, false, false, false);
    private final Field f222_WS_TIME_NOW_GRP_HH = Field.zoned(s_WS_TIME_DATA, 0, 2, 0, false, false, false);
    private final Field f223_WS_TIME_NOW_GRP_MM = Field.zoned(s_WS_TIME_DATA, 2, 2, 0, false, false, false);
    private final Field f226_ABNDINFO_REC = Field.group(s_ABNDINFO_REC, 0, 681);
    private final Field f228_ABND_UTIME_KEY = Field.packed(s_ABNDINFO_REC, 0, 15, 0, true);
    private final Field f229_ABND_TASKNO_KEY = Field.zoned(s_ABNDINFO_REC, 8, 4, 0, false, false, false);
    private final Field f230_ABND_APPLID = Field.alphanumeric(s_ABNDINFO_REC, 12, 8, false);
    private final Field f231_ABND_TRANID = Field.alphanumeric(s_ABNDINFO_REC, 20, 4, false);
    private final Field f232_ABND_DATE = Field.alphanumeric(s_ABNDINFO_REC, 24, 10, false);
    private final Field f233_ABND_TIME = Field.alphanumeric(s_ABNDINFO_REC, 34, 8, false);
    private final Field f234_ABND_CODE = Field.alphanumeric(s_ABNDINFO_REC, 42, 4, false);
    private final Field f235_ABND_PROGRAM = Field.alphanumeric(s_ABNDINFO_REC, 46, 8, false);
    private final Field f236_ABND_RESPCODE = Field.zoned(s_ABNDINFO_REC, 54, 8, 0, true, true, true);
    private final Field f237_ABND_RESP2CODE = Field.zoned(s_ABNDINFO_REC, 63, 8, 0, true, true, true);
    private final Field f238_ABND_SQLCODE = Field.zoned(s_ABNDINFO_REC, 72, 8, 0, true, true, true);
    private final Field f239_ABND_FREEFORM = Field.alphanumeric(s_ABNDINFO_REC, 81, 600, false);
    private final Field f241_DELACC_EYE = Field.alphanumeric(s_DFHCOMMAREA, 0, 4, false);
    private final Field f242_DELACC_CUSTNO = Field.alphanumeric(s_DFHCOMMAREA, 4, 10, false);
    private final Field f243_DELACC_SCODE = Field.alphanumeric(s_DFHCOMMAREA, 14, 6, false);
    private final Field f244_DELACC_ACCNO = Field.zoned(s_DFHCOMMAREA, 20, 8, 0, false, false, false);
    private final Field f245_DELACC_ACC_TYPE = Field.alphanumeric(s_DFHCOMMAREA, 28, 8, false);
    private final Field f246_DELACC_INT_RATE = Field.zoned(s_DFHCOMMAREA, 36, 6, 2, false, false, false);
    private final Field f247_DELACC_OPENED = Field.zoned(s_DFHCOMMAREA, 42, 8, 0, false, false, false);
    private final Field f252_DELACC_OVERDRAFT = Field.zoned(s_DFHCOMMAREA, 50, 8, 0, false, false, false);
    private final Field f253_DELACC_LAST_STMT_DT = Field.zoned(s_DFHCOMMAREA, 58, 8, 0, false, false, false);
    private final Field f258_DELACC_NEXT_STMT_DT = Field.zoned(s_DFHCOMMAREA, 66, 8, 0, false, false, false);
    private final Field f263_DELACC_AVAIL_BAL = Field.zoned(s_DFHCOMMAREA, 74, 12, 2, true, false, false);
    private final Field f264_DELACC_ACTUAL_BAL = Field.zoned(s_DFHCOMMAREA, 86, 12, 2, true, false, false);
    private final Field f265_DELACC_SUCCESS = Field.alphanumeric(s_DFHCOMMAREA, 98, 1, false);
    private final Field f267_DELACC_DEL_SUCCESS = Field.alphanumeric(s_DFHCOMMAREA, 100, 1, false);
    private final Field f268_DELACC_DEL_FAIL_CD = Field.alphanumeric(s_DFHCOMMAREA, 101, 1, false);
    private final Field f274_EIBTIME = Field.packed(s_DFHEIBLK, 0, 7, 0, true);
    private final Field f275_EIBDATE = Field.packed(s_DFHEIBLK, 4, 7, 0, true);
    private final Field f276_EIBTRNID = Field.alphanumeric(s_DFHEIBLK, 8, 4, false);
    private final Field f277_EIBTASKN = Field.packed(s_DFHEIBLK, 12, 7, 0, true);
    private final Field f278_EIBTRMID = Field.alphanumeric(s_DFHEIBLK, 16, 4, false);
    private final Field f281_EIBCALEN = Field.binary(s_DFHEIBLK, 24, 4, 0, true, false);
    private final Field f302_EIBRESP = Field.binary(s_DFHEIBLK, 76, 8, 0, true, false);
    private final Field f303_EIBRESP2 = Field.binary(s_DFHEIBLK, 80, 8, 0, true, false);
    private final Field f305_GG_RETURN_CODE = Field.binary(s_GG_RETURN_CODE, 0, 4, 0, true, false);
    private BigDecimal f2_SYSIDERR_RETRY;  // SYSIDERR-RETRY PIC 999 DISPLAY
    private BigDecimal f3_FILE_RETRY;  // FILE-RETRY PIC 999 DISPLAY
    private String f4_WS_EXIT_RETRY_LOOP;  // WS-EXIT-RETRY-LOOP PIC X
    private String f29_SQLCAID;  // SQLCAID PIC X(8)
    private long f30_SQLCABC;  // SQLCABC PIC S9(9) COMP-5
    private long f31_SQLCODE;  // SQLCODE PIC S9(9) COMP-5
    private long f33_SQLERRML;  // SQLERRML PIC S9(4) COMP-5
    private String f34_SQLERRMC;  // SQLERRMC PIC X(70)
    private String f35_SQLERRP;  // SQLERRP PIC X(8)
    private String f38_SQLWARN0;  // SQLWARN0 PIC X
    private String f39_SQLWARN1;  // SQLWARN1 PIC X
    private String f40_SQLWARN2;  // SQLWARN2 PIC X
    private String f41_SQLWARN3;  // SQLWARN3 PIC X
    private String f42_SQLWARN4;  // SQLWARN4 PIC X
    private String f43_SQLWARN5;  // SQLWARN5 PIC X
    private String f44_SQLWARN6;  // SQLWARN6 PIC X
    private String f45_SQLWARN7;  // SQLWARN7 PIC X
    private String f46_SQLWARN8;  // SQLWARN8 PIC X
    private String f47_SQLWARN9;  // SQLWARN9 PIC X
    private String f48_SQLWARNA;  // SQLWARNA PIC X
    private String f49_SQLSTATE;  // SQLSTATE PIC X(5)
    private long f52_WS_CICS_RESP;  // WS-CICS-RESP PIC S9(8) BINARY
    private long f53_WS_CICS_RESP2;  // WS-CICS-RESP2 PIC S9(8) BINARY
    private BigDecimal f54_WS_EIBRESP_DISPLAY;  // WS-EIBRESP-DISPLAY PIC S9(8) DISPLAY
    private String f55_WS_APPLID;  // WS-APPLID PIC X(8)
    private String f56_EXIT_BROWSE_LOOP;  // EXIT-BROWSE-LOOP PIC X
    private String f59_ACCOUNT_EYE_CATCHER;  // ACCOUNT-EYE-CATCHER PIC X(4)
    private String f64_ACCOUNT_TYPE;  // ACCOUNT-TYPE PIC X(8)
    private BigDecimal f91_PROC_TRAN_SORT_CODE;  // PROC-TRAN-SORT-CODE PIC 9(6) DISPLAY
    private BigDecimal f92_PROC_TRAN_NUMBER;  // PROC-TRAN-NUMBER PIC 9(8) DISPLAY
    private BigDecimal f103_PROC_TRAN_REF;  // PROC-TRAN-REF PIC 9(12) DISPLAY
    private String f104_PROC_TRAN_TYPE;  // PROC-TRAN-TYPE PIC X(3)
    private BigDecimal f148_PROC_TRAN_AMOUNT;  // PROC-TRAN-AMOUNT PIC S9(10)V99 DISPLAY
    private long f149_PROCTRAN_RIDFLD;  // PROCTRAN-RIDFLD PIC S9(8) BINARY
    private BigDecimal f150_PROCTRAN_RETRY;  // PROCTRAN-RETRY PIC 999 DISPLAY
    private String f153_RETURNED_EYE_CATCHER;  // RETURNED-EYE-CATCHER PIC X(4)
    private BigDecimal f154_RETURNED_CUST_NO;  // RETURNED-CUST-NO PIC 9(10) DISPLAY
    private BigDecimal f156_RETURNED_SORT_CODE;  // RETURNED-SORT-CODE PIC 9(6) DISPLAY
    private BigDecimal f157_RETURNED_NUMBER;  // RETURNED-NUMBER PIC 9(8) DISPLAY
    private String f158_RETURNED_TYPE;  // RETURNED-TYPE PIC X(8)
    private BigDecimal f159_RETURNED_INTEREST_RATE;  // RETURNED-INTEREST-RATE PIC 9(4)V99 DISPLAY
    private BigDecimal f160_RETURNED_OPENED;  // RETURNED-OPENED PIC 9(8) DISPLAY
    private BigDecimal f161_RETURNED_OVERDRAFT_LIMIT;  // RETURNED-OVERDRAFT-LIMIT PIC 9(8) DISPLAY
    private BigDecimal f162_RETURNED_LAST_STMT_DATE;  // RETURNED-LAST-STMT-DATE PIC 9(8) DISPLAY
    private BigDecimal f163_RETURNED_NEXT_STMT_DATE;  // RETURNED-NEXT-STMT-DATE PIC 9(8) DISPLAY
    private BigDecimal f164_RETURNED_AVAILABLE_BALANCE;  // RETURNED-AVAILABLE-BALANCE PIC S9(10)V99 DISPLAY
    private BigDecimal f165_RETURNED_ACTUAL_BALANCE;  // RETURNED-ACTUAL-BALANCE PIC S9(10)V99 DISPLAY
    private String f173_DATA_STORE_TYPE;  // DATA-STORE-TYPE PIC X
    private String f174_DB2_EXIT_LOOP;  // DB2-EXIT-LOOP PIC X
    private long f175_FETCH_DATA_CNT;  // FETCH-DATA-CNT PIC 9(4) BINARY
    private long f176_WS_CUST_ALT_KEY_LEN;  // WS-CUST-ALT-KEY-LEN PIC S9(4) BINARY
    private BigDecimal f179_REQUIRED_SORT_CODE;  // REQUIRED-SORT-CODE PIC 9(6) DISPLAY
    private BigDecimal f180_REQUIRED_ACC_NUM;  // REQUIRED-ACC-NUM PIC 9(8) DISPLAY
    private long f181_MY_TCB;  // MY-TCB PIC S9(8) BINARY
    private String f182_MY_TCB_STRING;  // MY-TCB-STRING PIC X(8)
    private long f183_WS_ACC_KEY_LEN;  // WS-ACC-KEY-LEN PIC S9(4) BINARY
    private long f184_WS_ACC_NUM;  // WS-ACC-NUM PIC S9(4) BINARY
    private String f194_WS_ORIG_DATE_DD_X;  // WS-ORIG-DATE-DD-X PIC XX
    private String f196_WS_ORIG_DATE_MM_X;  // WS-ORIG-DATE-MM-X PIC XX
    private String f198_WS_ORIG_DATE_YYYY_X;  // WS-ORIG-DATE-YYYY-X PIC X(4)
    private long f199_WS_TOKEN;  // WS-TOKEN PIC S9(8) BINARY
    private String f200_STORM_DRAIN_CONDITION;  // STORM-DRAIN-CONDITION PIC X(20)
    private String f203_ACCOUNT_CONTROL_EYE_CATCHER;  // ACCOUNT-CONTROL-EYE-CATCHER PIC X(4)
    private BigDecimal f206_ACCOUNT_CONTROL_SORT_CODE;  // ACCOUNT-CONTROL-SORT-CODE PIC 9(6) DISPLAY
    private BigDecimal f207_ACCOUNT_CONTROL_NUMBER;  // ACCOUNT-CONTROL-NUMBER PIC 9(8) DISPLAY
    private BigDecimal f208_NUMBER_OF_ACCOUNTS;  // NUMBER-OF-ACCOUNTS PIC 9(8) DISPLAY
    private BigDecimal f209_LAST_ACCOUNT_NUMBER;  // LAST-ACCOUNT-NUMBER PIC 9(8) DISPLAY
    private String f210_ACCOUNT_CONTROL_SUCCESS_FLAG;  // ACCOUNT-CONTROL-SUCCESS-FLAG PIC X
    private String f211_ACCOUNT_CONTROL_FAIL_CODE;  // ACCOUNT-CONTROL-FAIL-CODE PIC X
    private String f225_WS_ABEND_PGM;  // WS-ABEND-PGM PIC X(8)
    /** SQLCA's bytes, its typed fields written into them first. */
    private Field pack_f28_SQLCA() {
        Cobol.putText(Field.alphanumeric(s_SQLCA, 0, 8, false), f29_SQLCAID, CS);
        Cobol.putBinary(Field.binary(s_SQLCA, 8, 9, 0, true, true), f30_SQLCABC);
        Cobol.putBinary(Field.binary(s_SQLCA, 12, 9, 0, true, true), f31_SQLCODE);
        Cobol.putBinary(Field.binary(s_SQLCA, 16, 4, 0, true, true), f33_SQLERRML);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 18, 70, false), f34_SQLERRMC, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 88, 8, false), f35_SQLERRP, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 120, 1, false), f38_SQLWARN0, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 121, 1, false), f39_SQLWARN1, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 122, 1, false), f40_SQLWARN2, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 123, 1, false), f41_SQLWARN3, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 124, 1, false), f42_SQLWARN4, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 125, 1, false), f43_SQLWARN5, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 126, 1, false), f44_SQLWARN6, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 127, 1, false), f45_SQLWARN7, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 128, 1, false), f46_SQLWARN8, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 129, 1, false), f47_SQLWARN9, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 130, 1, false), f48_SQLWARNA, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 131, 5, false), f49_SQLSTATE, CS);
        return f28_SQLCA;
    }

    /** SQLCA's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_f28_SQLCA() {
        f29_SQLCAID = Cobol.text(Field.alphanumeric(s_SQLCA, 0, 8, false), CS);
        f30_SQLCABC = Cobol.num(Field.binary(s_SQLCA, 8, 9, 0, true, true), CS).longValue();
        f31_SQLCODE = Cobol.num(Field.binary(s_SQLCA, 12, 9, 0, true, true), CS).longValue();
        f33_SQLERRML = Cobol.num(Field.binary(s_SQLCA, 16, 4, 0, true, true), CS).longValue();
        f34_SQLERRMC = Cobol.text(Field.alphanumeric(s_SQLCA, 18, 70, false), CS);
        f35_SQLERRP = Cobol.text(Field.alphanumeric(s_SQLCA, 88, 8, false), CS);
        f38_SQLWARN0 = Cobol.text(Field.alphanumeric(s_SQLCA, 120, 1, false), CS);
        f39_SQLWARN1 = Cobol.text(Field.alphanumeric(s_SQLCA, 121, 1, false), CS);
        f40_SQLWARN2 = Cobol.text(Field.alphanumeric(s_SQLCA, 122, 1, false), CS);
        f41_SQLWARN3 = Cobol.text(Field.alphanumeric(s_SQLCA, 123, 1, false), CS);
        f42_SQLWARN4 = Cobol.text(Field.alphanumeric(s_SQLCA, 124, 1, false), CS);
        f43_SQLWARN5 = Cobol.text(Field.alphanumeric(s_SQLCA, 125, 1, false), CS);
        f44_SQLWARN6 = Cobol.text(Field.alphanumeric(s_SQLCA, 126, 1, false), CS);
        f45_SQLWARN7 = Cobol.text(Field.alphanumeric(s_SQLCA, 127, 1, false), CS);
        f46_SQLWARN8 = Cobol.text(Field.alphanumeric(s_SQLCA, 128, 1, false), CS);
        f47_SQLWARN9 = Cobol.text(Field.alphanumeric(s_SQLCA, 129, 1, false), CS);
        f48_SQLWARNA = Cobol.text(Field.alphanumeric(s_SQLCA, 130, 1, false), CS);
        f49_SQLSTATE = Cobol.text(Field.alphanumeric(s_SQLCA, 131, 5, false), CS);
    }

    /** OUTPUT-DATA's bytes, its typed fields written into them first. */
    private Field pack_f57_OUTPUT_DATA() {
        Cobol.putText(Field.alphanumeric(s_OUTPUT_DATA, 0, 4, false), f59_ACCOUNT_EYE_CATCHER, CS);
        Cobol.putText(Field.alphanumeric(s_OUTPUT_DATA, 28, 8, false), f64_ACCOUNT_TYPE, CS);
        return f57_OUTPUT_DATA;
    }

    /** OUTPUT-DATA's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_f57_OUTPUT_DATA() {
        f59_ACCOUNT_EYE_CATCHER = Cobol.text(Field.alphanumeric(s_OUTPUT_DATA, 0, 4, false), CS);
        f64_ACCOUNT_TYPE = Cobol.text(Field.alphanumeric(s_OUTPUT_DATA, 28, 8, false), CS);
    }

    /** WS-ORIG-DATE-GRP-X's bytes, its typed fields written into them first. */
    private Field pack_f193_WS_ORIG_DATE_GRP_X() {
        Cobol.putText(Field.alphanumeric(s_WS_ORIG_DATE_GRP_X, 0, 2, false), f194_WS_ORIG_DATE_DD_X, CS);
        Cobol.putText(Field.alphanumeric(s_WS_ORIG_DATE_GRP_X, 3, 2, false), f196_WS_ORIG_DATE_MM_X, CS);
        Cobol.putText(Field.alphanumeric(s_WS_ORIG_DATE_GRP_X, 6, 4, false), f198_WS_ORIG_DATE_YYYY_X, CS);
        return f193_WS_ORIG_DATE_GRP_X;
    }

    /** WS-ORIG-DATE-GRP-X's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_f193_WS_ORIG_DATE_GRP_X() {
        f194_WS_ORIG_DATE_DD_X = Cobol.text(Field.alphanumeric(s_WS_ORIG_DATE_GRP_X, 0, 2, false), CS);
        f196_WS_ORIG_DATE_MM_X = Cobol.text(Field.alphanumeric(s_WS_ORIG_DATE_GRP_X, 3, 2, false), CS);
        f198_WS_ORIG_DATE_YYYY_X = Cobol.text(Field.alphanumeric(s_WS_ORIG_DATE_GRP_X, 6, 4, false), CS);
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
            java.util.Map.entry("PTD999", 20),
            java.util.Map.entry("PTD010", 19),
            java.util.Map.entry("POPULATE-TIME-DATE", 18),
            java.util.Map.entry("GMOFH999", 17),
            java.util.Map.entry("GMOFH010", 16),
            java.util.Map.entry("GET-ME-OUT-OF-HERE", 15),
            java.util.Map.entry("WPD999", 14),
            java.util.Map.entry("WPD010", 13),
            java.util.Map.entry("WRITE-PROCTRAN-DB2", 12),
            java.util.Map.entry("WP999", 11),
            java.util.Map.entry("WP010", 10),
            java.util.Map.entry("WRITE-PROCTRAN", 9),
            java.util.Map.entry("DADB999", 8),
            java.util.Map.entry("DADB010", 7),
            java.util.Map.entry("DEL-ACCOUNT-DB2", 6),
            java.util.Map.entry("RAD999", 5),
            java.util.Map.entry("RAD010", 4),
            java.util.Map.entry("READ-ACCOUNT-DB2", 3),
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

    private void in_DelaccDfhcommarea(DelaccDfhcommarea d, Storage s, int base) {
        if (d == null) {
            return;
        }
        Cobol.move(d.getParmsSubpgmEye() == null ? "" : d.getParmsSubpgmEye(), Field.alphanumeric(s, base + 0, 4, false), CS);
        Cobol.move(d.getParmsSubpgmCustno() == null ? "" : d.getParmsSubpgmCustno(), Field.alphanumeric(s, base + 4, 10, false), CS);
        Cobol.move(d.getParmsSubpgmScode() == null ? "" : d.getParmsSubpgmScode(), Field.alphanumeric(s, base + 14, 6, false), CS);
        Cobol.move(d.getParmsSubpgmAccno() == null ? BigDecimal.ZERO : new BigDecimal(d.getParmsSubpgmAccno().toString()), Field.zoned(s, base + 20, 8, 0, false, false, false), CS);
        Cobol.move(d.getParmsSubpgmAccType() == null ? "" : d.getParmsSubpgmAccType(), Field.alphanumeric(s, base + 28, 8, false), CS);
        Cobol.move(d.getParmsSubpgmIntRate() == null ? BigDecimal.ZERO : new BigDecimal(d.getParmsSubpgmIntRate().toString()), Field.zoned(s, base + 36, 6, 2, false, false, false), CS);
        Cobol.move(d.getParmsSubpgmOpened() == null ? BigDecimal.ZERO : new BigDecimal(d.getParmsSubpgmOpened().toString()), Field.zoned(s, base + 42, 8, 0, false, false, false), CS);
        Cobol.move(d.getParmsSubpgmOverdraft() == null ? BigDecimal.ZERO : new BigDecimal(d.getParmsSubpgmOverdraft().toString()), Field.zoned(s, base + 50, 8, 0, false, false, false), CS);
        Cobol.move(d.getParmsSubpgmLastStmtDt() == null ? BigDecimal.ZERO : new BigDecimal(d.getParmsSubpgmLastStmtDt().toString()), Field.zoned(s, base + 58, 8, 0, false, false, false), CS);
        Cobol.move(d.getParmsSubpgmNextStmtDt() == null ? BigDecimal.ZERO : new BigDecimal(d.getParmsSubpgmNextStmtDt().toString()), Field.zoned(s, base + 66, 8, 0, false, false, false), CS);
        Cobol.move(d.getParmsSubpgmAvailBal() == null ? BigDecimal.ZERO : new BigDecimal(d.getParmsSubpgmAvailBal().toString()), Field.zoned(s, base + 74, 12, 2, true, false, false), CS);
        Cobol.move(d.getParmsSubpgmActualBal() == null ? BigDecimal.ZERO : new BigDecimal(d.getParmsSubpgmActualBal().toString()), Field.zoned(s, base + 86, 12, 2, true, false, false), CS);
        Cobol.move(d.getParmsSubpgmSuccess() == null ? "" : d.getParmsSubpgmSuccess(), Field.alphanumeric(s, base + 98, 1, false), CS);
        Cobol.move(d.getParmsSubpgmFailCd() == null ? "" : d.getParmsSubpgmFailCd(), Field.alphanumeric(s, base + 99, 1, false), CS);
        Cobol.move(d.getParmsSubpgmDelSuccess() == null ? "" : d.getParmsSubpgmDelSuccess(), Field.alphanumeric(s, base + 100, 1, false), CS);
        Cobol.move(d.getParmsSubpgmDelFailCd() == null ? "" : d.getParmsSubpgmDelFailCd(), Field.alphanumeric(s, base + 101, 1, false), CS);
        Cobol.move(d.getParmsSubpgmDelApplid() == null ? "" : d.getParmsSubpgmDelApplid(), Field.alphanumeric(s, base + 102, 8, false), CS);
        DetCics.pointerIn(d.getParmsSubpgmDelPcb1(), s, base + 110, 8);
        DetCics.pointerIn(d.getParmsSubpgmDelPcb2(), s, base + 118, 8);
        DetCics.pointerIn(d.getParmsSubpgmDelPcb3(), s, base + 126, 8);
    }

    private void fill_DelaccDfhcommarea(DelaccDfhcommarea d, Storage s, int base) {
        d.setParmsSubpgmEye(Cobol.text(Field.alphanumeric(s, base + 0, 4, false), CS));
        d.setParmsSubpgmCustno(Cobol.text(Field.alphanumeric(s, base + 4, 10, false), CS));
        d.setParmsSubpgmScode(Cobol.text(Field.alphanumeric(s, base + 14, 6, false), CS));
        d.setParmsSubpgmAccno(Cobol.num(Field.zoned(s, base + 20, 8, 0, false, false, false), CS).intValue());
        d.setParmsSubpgmAccType(Cobol.text(Field.alphanumeric(s, base + 28, 8, false), CS));
        d.setParmsSubpgmIntRate(Cobol.num(Field.zoned(s, base + 36, 6, 2, false, false, false), CS));
        d.setParmsSubpgmOpened(Cobol.num(Field.zoned(s, base + 42, 8, 0, false, false, false), CS).intValue());
        d.setParmsSubpgmOverdraft(Cobol.num(Field.zoned(s, base + 50, 8, 0, false, false, false), CS).intValue());
        d.setParmsSubpgmLastStmtDt(Cobol.num(Field.zoned(s, base + 58, 8, 0, false, false, false), CS).intValue());
        d.setParmsSubpgmNextStmtDt(Cobol.num(Field.zoned(s, base + 66, 8, 0, false, false, false), CS).intValue());
        d.setParmsSubpgmAvailBal(Cobol.num(Field.zoned(s, base + 74, 12, 2, true, false, false), CS));
        d.setParmsSubpgmActualBal(Cobol.num(Field.zoned(s, base + 86, 12, 2, true, false, false), CS));
        d.setParmsSubpgmSuccess(Cobol.text(Field.alphanumeric(s, base + 98, 1, false), CS));
        d.setParmsSubpgmFailCd(Cobol.text(Field.alphanumeric(s, base + 99, 1, false), CS));
        d.setParmsSubpgmDelSuccess(Cobol.text(Field.alphanumeric(s, base + 100, 1, false), CS));
        d.setParmsSubpgmDelFailCd(Cobol.text(Field.alphanumeric(s, base + 101, 1, false), CS));
        d.setParmsSubpgmDelApplid(Cobol.text(Field.alphanumeric(s, base + 102, 8, false), CS));
        d.setParmsSubpgmDelPcb1(DetCics.pointerOut(s, base + 110, 8));
        d.setParmsSubpgmDelPcb2(DetCics.pointerOut(s, base + 118, 8));
        d.setParmsSubpgmDelPcb3(DetCics.pointerOut(s, base + 126, 8));
    }

    private DelaccDfhcommarea out_DelaccDfhcommarea(Storage s, int base) {
        DelaccDfhcommarea d = new DelaccDfhcommarea();
        fill_DelaccDfhcommarea(d, s, base);
        return d;
    }


    private final AccountRepository accountRepository;
    private final ProctranRepository proctranRepository;
    private final DatasetResolver datasets;
    private final CobolFiles files;
    private final MainframeClock clock;

    public DelaccService(AccountRepository accountRepository, ProctranRepository proctranRepository, DatasetResolver datasets, CobolFiles files, MainframeClock clock) {
        this.accountRepository = accountRepository;
        this.proctranRepository = proctranRepository;
        this.datasets = datasets;
        this.files = files;
        this.clock = clock;
    }

    /** WORKING-STORAGE (and every storage) as its VALUE clauses set it: each entry point starts from here. */
    private void initialState() {
        System.arraycopy(IMAGE_s_SORTCODE, 0, s_SORTCODE.bytes, 0, IMAGE_s_SORTCODE.length);
        System.arraycopy(IMAGE_s_HOST_ACCOUNT_ROW, 0, s_HOST_ACCOUNT_ROW.bytes, 0, IMAGE_s_HOST_ACCOUNT_ROW.length);
        System.arraycopy(IMAGE_s_HOST_PROCTRAN_ROW, 0, s_HOST_PROCTRAN_ROW.bytes, 0, IMAGE_s_HOST_PROCTRAN_ROW.length);
        System.arraycopy(IMAGE_s_SQLCA, 0, s_SQLCA.bytes, 0, IMAGE_s_SQLCA.length);
        System.arraycopy(IMAGE_s_SQLCODE_DISPLAY, 0, s_SQLCODE_DISPLAY.bytes, 0, IMAGE_s_SQLCODE_DISPLAY.length);
        System.arraycopy(IMAGE_s_WS_CICS_WORK_AREA, 0, s_WS_CICS_WORK_AREA.bytes, 0, IMAGE_s_WS_CICS_WORK_AREA.length);
        System.arraycopy(IMAGE_s_OUTPUT_DATA, 0, s_OUTPUT_DATA.bytes, 0, IMAGE_s_OUTPUT_DATA.length);
        System.arraycopy(IMAGE_s_PROCTRAN_AREA, 0, s_PROCTRAN_AREA.bytes, 0, IMAGE_s_PROCTRAN_AREA.length);
        System.arraycopy(IMAGE_s_ACCOUNT_ACT_BAL_STORE, 0, s_ACCOUNT_ACT_BAL_STORE.bytes, 0, IMAGE_s_ACCOUNT_ACT_BAL_STORE.length);
        System.arraycopy(IMAGE_s_RETURNED_DATA, 0, s_RETURNED_DATA.bytes, 0, IMAGE_s_RETURNED_DATA.length);
        System.arraycopy(IMAGE_s_DESIRED_KEY, 0, s_DESIRED_KEY.bytes, 0, IMAGE_s_DESIRED_KEY.length);
        System.arraycopy(IMAGE_s_DB2_DATE_REFORMAT, 0, s_DB2_DATE_REFORMAT.bytes, 0, IMAGE_s_DB2_DATE_REFORMAT.length);
        System.arraycopy(IMAGE_s_WS_EIBTASKN12, 0, s_WS_EIBTASKN12.bytes, 0, IMAGE_s_WS_EIBTASKN12.length);
        System.arraycopy(IMAGE_s_ACCOUNT_KEY_RID, 0, s_ACCOUNT_KEY_RID.bytes, 0, IMAGE_s_ACCOUNT_KEY_RID.length);
        System.arraycopy(IMAGE_s_WS_U_TIME, 0, s_WS_U_TIME.bytes, 0, IMAGE_s_WS_U_TIME.length);
        System.arraycopy(IMAGE_s_WS_ORIG_DATE, 0, s_WS_ORIG_DATE.bytes, 0, IMAGE_s_WS_ORIG_DATE.length);
        System.arraycopy(IMAGE_s_WS_ORIG_DATE_GRP_X, 0, s_WS_ORIG_DATE_GRP_X.bytes, 0, IMAGE_s_WS_ORIG_DATE_GRP_X.length);
        System.arraycopy(IMAGE_s_ACCOUNT_CONTROL, 0, s_ACCOUNT_CONTROL.bytes, 0, IMAGE_s_ACCOUNT_CONTROL.length);
        System.arraycopy(IMAGE_s_WS_TIME_DATA, 0, s_WS_TIME_DATA.bytes, 0, IMAGE_s_WS_TIME_DATA.length);
        System.arraycopy(IMAGE_s_ABNDINFO_REC, 0, s_ABNDINFO_REC.bytes, 0, IMAGE_s_ABNDINFO_REC.length);
        System.arraycopy(IMAGE_s_DFHCOMMAREA, 0, s_DFHCOMMAREA.bytes, 0, IMAGE_s_DFHCOMMAREA.length);
        System.arraycopy(IMAGE_s_DFHEIBLK, 0, s_DFHEIBLK.bytes, 0, IMAGE_s_DFHEIBLK.length);
        System.arraycopy(IMAGE_s_GG_RETURN_CODE, 0, s_GG_RETURN_CODE.bytes, 0, IMAGE_s_GG_RETURN_CODE.length);
        f2_SYSIDERR_RETRY = new BigDecimal("0");
        f3_FILE_RETRY = new BigDecimal("0");
        f4_WS_EXIT_RETRY_LOOP = " ";
        f29_SQLCAID = "        ";
        f30_SQLCABC = 0L;
        f31_SQLCODE = 0L;
        f33_SQLERRML = 0L;
        f34_SQLERRMC = "                                                                      ";
        f35_SQLERRP = "        ";
        f38_SQLWARN0 = " ";
        f39_SQLWARN1 = " ";
        f40_SQLWARN2 = " ";
        f41_SQLWARN3 = " ";
        f42_SQLWARN4 = " ";
        f43_SQLWARN5 = " ";
        f44_SQLWARN6 = " ";
        f45_SQLWARN7 = " ";
        f46_SQLWARN8 = " ";
        f47_SQLWARN9 = " ";
        f48_SQLWARNA = " ";
        f49_SQLSTATE = "     ";
        f52_WS_CICS_RESP = 0L;
        f53_WS_CICS_RESP2 = 0L;
        f54_WS_EIBRESP_DISPLAY = new BigDecimal("0");
        f55_WS_APPLID = "        ";
        f56_EXIT_BROWSE_LOOP = "N";
        f59_ACCOUNT_EYE_CATCHER = "    ";
        f64_ACCOUNT_TYPE = "        ";
        f91_PROC_TRAN_SORT_CODE = new BigDecimal("0");
        f92_PROC_TRAN_NUMBER = new BigDecimal("0");
        f103_PROC_TRAN_REF = new BigDecimal("0");
        f104_PROC_TRAN_TYPE = "   ";
        f148_PROC_TRAN_AMOUNT = new BigDecimal("0");
        f149_PROCTRAN_RIDFLD = 0L;
        f150_PROCTRAN_RETRY = new BigDecimal("0");
        f153_RETURNED_EYE_CATCHER = "    ";
        f154_RETURNED_CUST_NO = new BigDecimal("0");
        f156_RETURNED_SORT_CODE = new BigDecimal("0");
        f157_RETURNED_NUMBER = new BigDecimal("0");
        f158_RETURNED_TYPE = "        ";
        f159_RETURNED_INTEREST_RATE = new BigDecimal("0");
        f160_RETURNED_OPENED = new BigDecimal("0");
        f161_RETURNED_OVERDRAFT_LIMIT = new BigDecimal("0");
        f162_RETURNED_LAST_STMT_DATE = new BigDecimal("0");
        f163_RETURNED_NEXT_STMT_DATE = new BigDecimal("0");
        f164_RETURNED_AVAILABLE_BALANCE = new BigDecimal("0");
        f165_RETURNED_ACTUAL_BALANCE = new BigDecimal("0");
        f173_DATA_STORE_TYPE = " ";
        f174_DB2_EXIT_LOOP = " ";
        f175_FETCH_DATA_CNT = 0L;
        f176_WS_CUST_ALT_KEY_LEN = 10L;
        f179_REQUIRED_SORT_CODE = new BigDecimal("0");
        f180_REQUIRED_ACC_NUM = new BigDecimal("0");
        f181_MY_TCB = 0L;
        f182_MY_TCB_STRING = "        ";
        f183_WS_ACC_KEY_LEN = 14L;
        f184_WS_ACC_NUM = 0L;
        f194_WS_ORIG_DATE_DD_X = "  ";
        f196_WS_ORIG_DATE_MM_X = "  ";
        f198_WS_ORIG_DATE_YYYY_X = "    ";
        f199_WS_TOKEN = 0L;
        f200_STORM_DRAIN_CONDITION = "                    ";
        f203_ACCOUNT_CONTROL_EYE_CATCHER = "    ";
        f206_ACCOUNT_CONTROL_SORT_CODE = new BigDecimal("0");
        f207_ACCOUNT_CONTROL_NUMBER = new BigDecimal("0");
        f208_NUMBER_OF_ACCOUNTS = new BigDecimal("0");
        f209_LAST_ACCOUNT_NUMBER = new BigDecimal("0");
        f210_ACCOUNT_CONTROL_SUCCESS_FLAG = " ";
        f211_ACCOUNT_CONTROL_FAIL_CODE = " ";
        f225_WS_ABEND_PGM = "ABNDPROC";
    }

    /** The program run on its own (no JCL step, no CICS task, no caller): the PROCEDURE DIVISION from its
     *  initial storage; RETURN-CODE. */
    public int runProgram() {
        initialState();
        resetPerform();
        try {
            perform(0, 20);
        } catch (Goback g) {
            // the program ended
        }
        return Cobol.num(f305_GG_RETURN_CODE, CS).intValue();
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
            Cobol.move(task.transid(), f276_EIBTRNID, CS);
            Cobol.move(task.termid() == null ? "" : task.termid(), f278_EIBTRMID, CS);
            Cobol.store(f277_EIBTASKN, BigDecimal.valueOf(task.taskNumber()), false, CS);
            java.time.LocalDateTime now = task.now();
            Cobol.store(f275_EIBDATE, BigDecimal.valueOf((now.getYear() - 1900) * 1000L + now.getDayOfYear()), false, CS);
            Cobol.store(f274_EIBTIME, BigDecimal.valueOf(now.getHour() * 10000L + now.getMinute() * 100L + now.getSecond()), false, CS);
            switch (task.aid() == null ? "" : task.aid()) {
                default -> { }
            }
            Object ca = task.hasCommarea() ? task.commarea(Object.class) : null;
            int calen = 0;
            if (ca instanceof DelaccDfhcommarea x) {
                in_DelaccDfhcommarea(x, s_DFHCOMMAREA, 0);
                caBack = () -> fill_DelaccDfhcommarea(x, s_DFHCOMMAREA, 0);
                calen = DetCics.eibCalen(task, 134);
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
            Cobol.store(f281_EIBCALEN, BigDecimal.valueOf(calen), false, CS);
            try {
                try {
                    perform(0, 20);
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

    public DelaccDfhcommarea handleLink(DelaccDfhcommarea request) {
        CicsTask.Region region = CicsTask.region();
        CicsTask task = region.linked("DELACC", request);
        region.run(task, "DELACC", this::runTask);
        return request;
    }

    public DelaccDfhcommarea handleLink(DelaccDfhcommarea request, byte[] area) {
        CicsTask.Region region = CicsTask.region();
        CicsTask task = region.linked("DELACC", request, area);
        region.run(task, "DELACC", this::runTask);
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
                perform(0, 20);
            } catch (Goback g) {
                // the program ended
            }
            return Cobol.num(f305_GG_RETURN_CODE, CS).intValue();
        } finally {
            Cobol.swapTruncBinary(truncBefore);
            Cobol.swapNumprocPfd(pfdBefore);
        }
    }

    @Override
    protected int paragraphCount() { return 21; }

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
            default: throw new IllegalStateException("paragraph " + i);
        }
    }

    /** PREMIERE. */
    private int p0() {

        return 1;
    }

    /** A010. */
    private int p1() {
        // MOVE SORTCODE TO REQUIRED-SORT-CODE OF ACCOUNT-KEY-RID
        f179_REQUIRED_SORT_CODE = Cobol.zoned(Cobol.num(f1_SORTCODE, CS), 6, 0, false, false, CS);
        // PERFORM READ-ACCOUNT-DB2
        perform(3, 5);
        // IF DELACC-DEL-SUCCESS = 'Y'
        if (Cobol.compare(f267_DELACC_DEL_SUCCESS, "Y", CS) == 0) {
            // PERFORM DEL-ACCOUNT-DB2
            perform(6, 8);
            // IF DELACC-DEL-SUCCESS = 'Y'
            if (Cobol.compare(f267_DELACC_DEL_SUCCESS, "Y", CS) == 0) {
                // PERFORM WRITE-PROCTRAN
                perform(9, 11);
            }
        }
        // PERFORM GET-ME-OUT-OF-HERE
        perform(15, 17);
        return 2;
    }

    /** A999. */
    private int p2() {
        // EXIT
        return 3;
    }

    /** READ-ACCOUNT-DB2. */
    private int p3() {

        return 4;
    }

    /** RAD010. */
    private int p4() {
        // MOVE DELACC-ACCNO TO HV-ACCOUNT-ACC-NO
        Cobol.move(f244_DELACC_ACCNO, f9_HV_ACCOUNT_ACC_NO, CS);
        // MOVE SORTCODE TO HV-ACCOUNT-SORTCODE
        Cobol.move(f1_SORTCODE, f8_HV_ACCOUNT_SORTCODE, CS);
        // EXEC SQL SELECT ACCOUNT_EYECATCHER, ACCOUNT_CUSTOMER_NUMBER, ACCOUNT_SORTCODE, ACCOUNT_NUMBER, ACCOUNT_TYPE, ACCOUNT_INTEREST_RATE, ACCOUNT_OPENED, AC
        pack_f28_SQLCA();
        java.util.Map<String, Object> sqlParams1 = new java.util.HashMap<>();
        sqlParams1.put("hvAccountAccNo", DetSql.charIn(f9_HV_ACCOUNT_ACC_NO, CS));
        sqlParams1.put("hvAccountSortcode", DetSql.charIn(f8_HV_ACCOUNT_SORTCODE, CS));
        java.util.Map<String, Object> sqlRow2 = DetSql.selectOne(f28_SQLCA, "DELACC:248", () -> accountRepository.selectL248Delacc(sqlParams1), CS);
        if (sqlRow2 != null) {
            DetSql.into(f28_SQLCA, sqlRow2, "XXXXXNXNXXNN", new Field[] {f6_HV_ACCOUNT_EYECATCHER, f7_HV_ACCOUNT_CUST_NO, f8_HV_ACCOUNT_SORTCODE, f9_HV_ACCOUNT_ACC_NO, f10_HV_ACCOUNT_ACC_TYPE, f11_HV_ACCOUNT_INT_RATE, f12_HV_ACCOUNT_OPENED, f13_HV_ACCOUNT_OVERDRAFT_LIM, f14_HV_ACCOUNT_LAST_STMT, f15_HV_ACCOUNT_NEXT_STMT, f16_HV_ACCOUNT_AVAIL_BAL, f17_HV_ACCOUNT_ACTUAL_BAL}, new Field[] {null, null, null, null, null, null, null, null, null, null, null, null}, null, CS);
        }
        unpack_f28_SQLCA();
        // IF SQLCODE NOT = 0 AND SQLCODE NOT = +100
        if ((!(f31_SQLCODE == 0L) && !(f31_SQLCODE == 100L))) {
            // MOVE SQLCODE TO SQLCODE-DISPLAY
            Cobol.move(BigDecimal.valueOf(f31_SQLCODE), f50_SQLCODE_DISPLAY, CS);
            // INITIALIZE ABNDINFO-REC
            Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f226_ABNDINFO_REC.storage(), f226_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f226_ABNDINFO_REC.storage(), f226_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f226_ABNDINFO_REC.storage(), f226_ABNDINFO_REC.offset() + 12, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f226_ABNDINFO_REC.storage(), f226_ABNDINFO_REC.offset() + 20, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f226_ABNDINFO_REC.storage(), f226_ABNDINFO_REC.offset() + 24, 10, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f226_ABNDINFO_REC.storage(), f226_ABNDINFO_REC.offset() + 34, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f226_ABNDINFO_REC.storage(), f226_ABNDINFO_REC.offset() + 42, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f226_ABNDINFO_REC.storage(), f226_ABNDINFO_REC.offset() + 46, 8, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f226_ABNDINFO_REC.storage(), f226_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f226_ABNDINFO_REC.storage(), f226_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f226_ABNDINFO_REC.storage(), f226_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f226_ABNDINFO_REC.storage(), f226_ABNDINFO_REC.offset() + 81, 600, false), CS);
            // MOVE ZERO TO ABND-RESPCODE
            Cobol.moveFigurative(Figurative.ZEROS, f236_ABND_RESPCODE, CS);
            // MOVE ZERO TO ABND-RESP2CODE
            Cobol.moveFigurative(Figurative.ZEROS, f237_ABND_RESP2CODE, CS);
            // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
            DetCics.putText(f230_ABND_APPLID, task.assignApplid(), CS);
            // MOVE EIBTASKN TO ABND-TASKNO-KEY
            Cobol.move(f277_EIBTASKN, f229_ABND_TASKNO_KEY, CS);
            // MOVE EIBTRNID TO ABND-TRANID
            Cobol.move(f276_EIBTRNID, f231_ABND_TRANID, CS);
            // PERFORM POPULATE-TIME-DATE
            perform(18, 20);
            // MOVE WS-ORIG-DATE TO ABND-DATE
            Cobol.move(f186_WS_ORIG_DATE, f232_ABND_DATE, CS);
            // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
            Cobol.string(f233_ABND_TIME, null, CS, Cobol.StringPart.size(f222_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f223_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f223_WS_TIME_NOW_GRP_MM));
            // MOVE WS-U-TIME TO ABND-UTIME-KEY
            Cobol.move(f185_WS_U_TIME, f228_ABND_UTIME_KEY, CS);
            // MOVE 'HRAC' TO ABND-CODE
            Cobol.move("HRAC", f234_ABND_CODE, CS);
            // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
            DetCics.putText(f235_ABND_PROGRAM, "DELACC  ", CS);
            // MOVE SQLCODE-DISPLAY TO ABND-SQLCODE
            Cobol.move(f50_SQLCODE_DISPLAY, f238_ABND_SQLCODE, CS);
            // STRING 'RAD010 - Issue with ACCOUNT row select, for ' DELIMITED BY SIZE, 'Account ' HV-ACCOUNT-ACC-NO DELIMITED BY SIZE, 'and SORTCODE ' HV-ACCOUNT-SO
            Cobol.string(f239_ABND_FREEFORM, null, CS, Cobol.StringPart.size("RAD010 - Issue with ACCOUNT row select, for ", CS), Cobol.StringPart.size("Account ", CS), Cobol.StringPart.size(f9_HV_ACCOUNT_ACC_NO), Cobol.StringPart.size("and SORTCODE ", CS), Cobol.StringPart.size(f8_HV_ACCOUNT_SORTCODE), Cobol.StringPart.size(" EIBRESP=", CS), Cobol.StringPart.size(f236_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS));
            // DISPLAY 'Issue with ACCOUNT row select. SQLCODE=' SQLCODE-DISPLAY ' . For Account ' HV-ACCOUNT-ACC-NO ' and Sortcode' HV-ACCOUNT-SORTCODE
            Sysout.display("Issue with ACCOUNT row select. SQLCODE=", Cobol.displayText(f50_SQLCODE_DISPLAY, CS), " . For Account ", Cobol.displayText(f9_HV_ACCOUNT_ACC_NO, CS), " and Sortcode", Cobol.displayText(f8_HV_ACCOUNT_SORTCODE, CS));
            // EXEC CICS ABEND ABCODE('HRAC') NODUMP END-EXEC
            String exit3 = task.abend("HRAC".strip());
            if (exit3 == null) throw abended();
            if (true) return GOTO | paragraph(exit3);
        }
        // IF SQLCODE = +100
        if (f31_SQLCODE == 100L) {
            // INITIALIZE OUTPUT-DATA
            pack_f57_OUTPUT_DATA();
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f57_OUTPUT_DATA.storage(), f57_OUTPUT_DATA.offset() + 0, 4, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f57_OUTPUT_DATA.storage(), f57_OUTPUT_DATA.offset() + 4, 10, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f57_OUTPUT_DATA.storage(), f57_OUTPUT_DATA.offset() + 14, 6, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f57_OUTPUT_DATA.storage(), f57_OUTPUT_DATA.offset() + 20, 8, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f57_OUTPUT_DATA.storage(), f57_OUTPUT_DATA.offset() + 28, 8, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f57_OUTPUT_DATA.storage(), f57_OUTPUT_DATA.offset() + 36, 6, 2, false, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f57_OUTPUT_DATA.storage(), f57_OUTPUT_DATA.offset() + 42, 8, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f57_OUTPUT_DATA.storage(), f57_OUTPUT_DATA.offset() + 50, 8, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f57_OUTPUT_DATA.storage(), f57_OUTPUT_DATA.offset() + 58, 8, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f57_OUTPUT_DATA.storage(), f57_OUTPUT_DATA.offset() + 66, 8, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f57_OUTPUT_DATA.storage(), f57_OUTPUT_DATA.offset() + 74, 12, 2, true, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f57_OUTPUT_DATA.storage(), f57_OUTPUT_DATA.offset() + 86, 12, 2, true, false, false), CS);
            unpack_f57_OUTPUT_DATA();
            // MOVE SORTCODE TO ACCOUNT-SORT-CODE OF OUTPUT-DATA
            Cobol.move(f1_SORTCODE, f62_ACCOUNT_SORT_CODE, CS);
            // MOVE DELACC-ACCNO TO ACCOUNT-NUMBER OF OUTPUT-DATA
            Cobol.move(f244_DELACC_ACCNO, f63_ACCOUNT_NUMBER, CS);
            // MOVE 'N' TO DELACC-DEL-SUCCESS
            Cobol.move("N", f267_DELACC_DEL_SUCCESS, CS);
            // MOVE '1' TO DELACC-DEL-FAIL-CD
            Cobol.move("1", f268_DELACC_DEL_FAIL_CD, CS);
            // GO TO RAD999
            if (true) return GOTO | 5;
        }
        // IF SQLCODE = 0
        if (f31_SQLCODE == 0L) {
            // MOVE ' ' TO DELACC-SUCCESS
            Cobol.move(" ", f265_DELACC_SUCCESS, CS);
            // MOVE 'Y' TO DELACC-DEL-SUCCESS
            Cobol.move("Y", f267_DELACC_DEL_SUCCESS, CS);
            // MOVE ' ' TO DELACC-DEL-FAIL-CD
            Cobol.move(" ", f268_DELACC_DEL_FAIL_CD, CS);
        }
        // MOVE HV-ACCOUNT-EYECATCHER TO ACCOUNT-EYE-CATCHER OF OUTPUT-DATA
        f59_ACCOUNT_EYE_CATCHER = Cobol.moveText(f6_HV_ACCOUNT_EYECATCHER, 4, CS);
        // MOVE HV-ACCOUNT-CUST-NO TO ACCOUNT-CUST-NO OF OUTPUT-DATA
        Cobol.move(f7_HV_ACCOUNT_CUST_NO, f60_ACCOUNT_CUST_NO, CS);
        // MOVE HV-ACCOUNT-SORTCODE TO ACCOUNT-SORT-CODE OF OUTPUT-DATA
        Cobol.move(f8_HV_ACCOUNT_SORTCODE, f62_ACCOUNT_SORT_CODE, CS);
        // MOVE HV-ACCOUNT-ACC-NO TO ACCOUNT-NUMBER OF OUTPUT-DATA
        Cobol.move(f9_HV_ACCOUNT_ACC_NO, f63_ACCOUNT_NUMBER, CS);
        // MOVE HV-ACCOUNT-ACC-TYPE TO ACCOUNT-TYPE OF OUTPUT-DATA
        f64_ACCOUNT_TYPE = Cobol.moveText(f10_HV_ACCOUNT_ACC_TYPE, 8, CS);
        // MOVE HV-ACCOUNT-INT-RATE TO ACCOUNT-INTEREST-RATE OF OUTPUT-DATA
        Cobol.move(f11_HV_ACCOUNT_INT_RATE, f65_ACCOUNT_INTEREST_RATE, CS);
        // MOVE HV-ACCOUNT-OPENED TO DB2-DATE-REFORMAT
        Cobol.move(f12_HV_ACCOUNT_OPENED, f167_DB2_DATE_REFORMAT, CS);
        // MOVE DB2-DATE-REF-DAY TO ACCOUNT-OPENED-DAY OF OUTPUT-DATA
        Cobol.move(f172_DB2_DATE_REF_DAY, f68_ACCOUNT_OPENED_DAY, CS);
        // MOVE DB2-DATE-REF-MNTH TO ACCOUNT-OPENED-MONTH OF OUTPUT-DATA
        Cobol.move(f170_DB2_DATE_REF_MNTH, f69_ACCOUNT_OPENED_MONTH, CS);
        // MOVE DB2-DATE-REF-YR TO ACCOUNT-OPENED-YEAR OF OUTPUT-DATA
        Cobol.move(f168_DB2_DATE_REF_YR, f70_ACCOUNT_OPENED_YEAR, CS);
        // MOVE HV-ACCOUNT-OVERDRAFT-LIM TO ACCOUNT-OVERDRAFT-LIMIT OF OUTPUT-DATA
        Cobol.move(f13_HV_ACCOUNT_OVERDRAFT_LIM, f71_ACCOUNT_OVERDRAFT_LIMIT, CS);
        // MOVE HV-ACCOUNT-LAST-STMT TO DB2-DATE-REFORMAT
        Cobol.move(f14_HV_ACCOUNT_LAST_STMT, f167_DB2_DATE_REFORMAT, CS);
        // MOVE DB2-DATE-REF-DAY TO ACCOUNT-LAST-STMT-DAY OF OUTPUT-DATA
        Cobol.move(f172_DB2_DATE_REF_DAY, f74_ACCOUNT_LAST_STMT_DAY, CS);
        // MOVE DB2-DATE-REF-MNTH TO ACCOUNT-LAST-STMT-MONTH OF OUTPUT-DATA
        Cobol.move(f170_DB2_DATE_REF_MNTH, f75_ACCOUNT_LAST_STMT_MONTH, CS);
        // MOVE DB2-DATE-REF-YR TO ACCOUNT-LAST-STMT-YEAR OF OUTPUT-DATA
        Cobol.move(f168_DB2_DATE_REF_YR, f76_ACCOUNT_LAST_STMT_YEAR, CS);
        // MOVE HV-ACCOUNT-NEXT-STMT TO DB2-DATE-REFORMAT
        Cobol.move(f15_HV_ACCOUNT_NEXT_STMT, f167_DB2_DATE_REFORMAT, CS);
        // MOVE DB2-DATE-REF-DAY TO ACCOUNT-NEXT-STMT-DAY OF OUTPUT-DATA
        Cobol.move(f172_DB2_DATE_REF_DAY, f79_ACCOUNT_NEXT_STMT_DAY, CS);
        // MOVE DB2-DATE-REF-MNTH TO ACCOUNT-NEXT-STMT-MONTH OF OUTPUT-DATA
        Cobol.move(f170_DB2_DATE_REF_MNTH, f80_ACCOUNT_NEXT_STMT_MONTH, CS);
        // MOVE DB2-DATE-REF-YR TO ACCOUNT-NEXT-STMT-YEAR OF OUTPUT-DATA
        Cobol.move(f168_DB2_DATE_REF_YR, f81_ACCOUNT_NEXT_STMT_YEAR, CS);
        // MOVE HV-ACCOUNT-AVAIL-BAL TO ACCOUNT-AVAILABLE-BALANCE OF OUTPUT-DATA
        Cobol.move(f16_HV_ACCOUNT_AVAIL_BAL, f82_ACCOUNT_AVAILABLE_BALANCE, CS);
        // MOVE HV-ACCOUNT-ACTUAL-BAL TO ACCOUNT-ACTUAL-BALANCE OF OUTPUT-DATA
        Cobol.move(f17_HV_ACCOUNT_ACTUAL_BAL, f83_ACCOUNT_ACTUAL_BALANCE, CS);
        // MOVE HV-ACCOUNT-ACTUAL-BAL TO ACCOUNT-ACT-BAL-STORE
        Cobol.move(f17_HV_ACCOUNT_ACTUAL_BAL, f151_ACCOUNT_ACT_BAL_STORE, CS);
        // MOVE ACCOUNT-EYE-CATCHER TO DELACC-EYE
        Cobol.move(f59_ACCOUNT_EYE_CATCHER, f241_DELACC_EYE, CS);
        // MOVE ACCOUNT-CUST-NO TO DELACC-CUSTNO
        Cobol.move(f60_ACCOUNT_CUST_NO, f242_DELACC_CUSTNO, CS);
        // MOVE ACCOUNT-SORT-CODE TO DELACC-SCODE
        Cobol.move(f62_ACCOUNT_SORT_CODE, f243_DELACC_SCODE, CS);
        // MOVE ACCOUNT-NUMBER TO DELACC-ACCNO
        Cobol.move(f63_ACCOUNT_NUMBER, f244_DELACC_ACCNO, CS);
        // MOVE ACCOUNT-TYPE TO DELACC-ACC-TYPE
        Cobol.move(f64_ACCOUNT_TYPE, f245_DELACC_ACC_TYPE, CS);
        // MOVE ACCOUNT-INTEREST-RATE TO DELACC-INT-RATE
        Cobol.move(f65_ACCOUNT_INTEREST_RATE, f246_DELACC_INT_RATE, CS);
        // MOVE ACCOUNT-OPENED TO DELACC-OPENED
        Cobol.move(f66_ACCOUNT_OPENED, f247_DELACC_OPENED, CS);
        // MOVE ACCOUNT-OVERDRAFT-LIMIT TO DELACC-OVERDRAFT
        Cobol.move(f71_ACCOUNT_OVERDRAFT_LIMIT, f252_DELACC_OVERDRAFT, CS);
        // MOVE ACCOUNT-LAST-STMT-DATE TO DELACC-LAST-STMT-DT
        Cobol.move(f72_ACCOUNT_LAST_STMT_DATE, f253_DELACC_LAST_STMT_DT, CS);
        // MOVE ACCOUNT-NEXT-STMT-DATE TO DELACC-NEXT-STMT-DT
        Cobol.move(f77_ACCOUNT_NEXT_STMT_DATE, f258_DELACC_NEXT_STMT_DT, CS);
        // MOVE ACCOUNT-AVAILABLE-BALANCE TO DELACC-AVAIL-BAL
        Cobol.move(f82_ACCOUNT_AVAILABLE_BALANCE, f263_DELACC_AVAIL_BAL, CS);
        // MOVE ACCOUNT-ACTUAL-BALANCE TO DELACC-ACTUAL-BAL
        Cobol.move(f83_ACCOUNT_ACTUAL_BALANCE, f264_DELACC_ACTUAL_BAL, CS);
        // MOVE ACCOUNT-ACTUAL-BALANCE TO ACCOUNT-ACT-BAL-STORE
        Cobol.move(f83_ACCOUNT_ACTUAL_BALANCE, f151_ACCOUNT_ACT_BAL_STORE, CS);
        return 5;
    }

    /** RAD999. */
    private int p5() {
        // EXIT
        return 6;
    }

    /** DEL-ACCOUNT-DB2. */
    private int p6() {

        return 7;
    }

    /** DADB010. */
    private int p7() {
        // EXEC SQL DELETE FROM ACCOUNT WHERE ACCOUNT_SORTCODE = :HV-ACCOUNT-SORTCODE AND ACCOUNT_NUMBER = :HV-ACCOUNT-ACC-NO END-EXEC
        pack_f28_SQLCA();
        java.util.Map<String, Object> sqlParams4 = new java.util.HashMap<>();
        sqlParams4.put("hvAccountSortcode", DetSql.charIn(f8_HV_ACCOUNT_SORTCODE, CS));
        sqlParams4.put("hvAccountAccNo", DetSql.charIn(f9_HV_ACCOUNT_ACC_NO, CS));
        DetSql.update(f28_SQLCA, "DELACC:438", () -> accountRepository.deleteL438Delacc(sqlParams4), true, CS);
        unpack_f28_SQLCA();
        // IF SQLCODE NOT = 0
        if (!(f31_SQLCODE == 0L)) {
            // MOVE ' ' TO DELACC-SUCCESS
            Cobol.move(" ", f265_DELACC_SUCCESS, CS);
            // MOVE 'N' TO DELACC-DEL-SUCCESS
            Cobol.move("N", f267_DELACC_DEL_SUCCESS, CS);
            // MOVE '3' TO DELACC-DEL-FAIL-CD
            Cobol.move("3", f268_DELACC_DEL_FAIL_CD, CS);
        }
        return 8;
    }

    /** DADB999. */
    private int p8() {
        // EXIT
        return 9;
    }

    /** WRITE-PROCTRAN. */
    private int p9() {

        return 10;
    }

    /** WP010. */
    private int p10() {
        // PERFORM WRITE-PROCTRAN-DB2
        perform(12, 14);
        return 11;
    }

    /** WP999. */
    private int p11() {
        // EXIT
        return 12;
    }

    /** WRITE-PROCTRAN-DB2. */
    private int p12() {

        return 13;
    }

    /** WPD010. */
    private int p13() {
        // INITIALIZE HOST-PROCTRAN-ROW
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f18_HOST_PROCTRAN_ROW.storage(), f18_HOST_PROCTRAN_ROW.offset() + 0, 4, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f18_HOST_PROCTRAN_ROW.storage(), f18_HOST_PROCTRAN_ROW.offset() + 4, 6, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f18_HOST_PROCTRAN_ROW.storage(), f18_HOST_PROCTRAN_ROW.offset() + 10, 8, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f18_HOST_PROCTRAN_ROW.storage(), f18_HOST_PROCTRAN_ROW.offset() + 18, 10, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f18_HOST_PROCTRAN_ROW.storage(), f18_HOST_PROCTRAN_ROW.offset() + 28, 6, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f18_HOST_PROCTRAN_ROW.storage(), f18_HOST_PROCTRAN_ROW.offset() + 34, 12, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f18_HOST_PROCTRAN_ROW.storage(), f18_HOST_PROCTRAN_ROW.offset() + 46, 3, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f18_HOST_PROCTRAN_ROW.storage(), f18_HOST_PROCTRAN_ROW.offset() + 49, 40, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f18_HOST_PROCTRAN_ROW.storage(), f18_HOST_PROCTRAN_ROW.offset() + 89, 12, 2, true), CS);
        // INITIALIZE WS-EIBTASKN12
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f177_WS_EIBTASKN12.storage(), f177_WS_EIBTASKN12.offset() + 0, 12, 0, false, false, false), CS);
        // MOVE 'PRTR' TO HV-PROCTRAN-EYECATCHER
        Cobol.move("PRTR", f19_HV_PROCTRAN_EYECATCHER, CS);
        // MOVE ACCOUNT-SORT-CODE TO HV-PROCTRAN-SORT-CODE
        Cobol.move(f62_ACCOUNT_SORT_CODE, f20_HV_PROCTRAN_SORT_CODE, CS);
        // MOVE ACCOUNT-NUMBER TO HV-PROCTRAN-ACC-NUMBER
        Cobol.move(f63_ACCOUNT_NUMBER, f21_HV_PROCTRAN_ACC_NUMBER, CS);
        // MOVE EIBTASKN TO WS-EIBTASKN12
        Cobol.move(f277_EIBTASKN, f177_WS_EIBTASKN12, CS);
        // MOVE WS-EIBTASKN12 TO HV-PROCTRAN-REF
        Cobol.move(f177_WS_EIBTASKN12, f24_HV_PROCTRAN_REF, CS);
        // EXEC CICS ASKTIME ABSTIME(WS-U-TIME) END-EXEC
        Cobol.store(f185_WS_U_TIME, BigDecimal.valueOf(task.asktime()), false, CS);
        // EXEC CICS FORMATTIME ABSTIME(WS-U-TIME) DDMMYYYY(WS-ORIG-DATE) TIME(HV-PROCTRAN-TIME) DATESEP('.') END-EXEC
        Cobol.move(CicsTask.formatDate(Cobol.num(f185_WS_U_TIME, CS).longValue(), "DDMMYYYY", "."), f186_WS_ORIG_DATE, CS);
        Cobol.move(CicsTask.formatTime(Cobol.num(f185_WS_U_TIME, CS).longValue(), ""), f23_HV_PROCTRAN_TIME, CS);
        // MOVE WS-ORIG-DATE TO WS-ORIG-DATE-GRP-X
        pack_f193_WS_ORIG_DATE_GRP_X();
        Cobol.move(f186_WS_ORIG_DATE, f193_WS_ORIG_DATE_GRP_X, CS);
        unpack_f193_WS_ORIG_DATE_GRP_X();
        // MOVE WS-ORIG-DATE-GRP-X TO HV-PROCTRAN-DATE
        pack_f193_WS_ORIG_DATE_GRP_X();
        Cobol.move(f193_WS_ORIG_DATE_GRP_X, f22_HV_PROCTRAN_DATE, CS);
        // MOVE ACCOUNT-CUST-NO TO PROC-DESC-DELACC-CUSTOMER OF PROCTRAN-AREA
        Cobol.move(f60_ACCOUNT_CUST_NO, f111_PROC_DESC_DELACC_CUSTOMER, CS);
        // MOVE ACCOUNT-TYPE TO PROC-DESC-DELACC-ACCTYPE OF PROCTRAN-AREA
        Cobol.move(f64_ACCOUNT_TYPE, f112_PROC_DESC_DELACC_ACCTYPE, CS);
        // MOVE ACCOUNT-LAST-STMT-DAY TO PROC-DESC-DELACC-LAST-DD OF PROCTRAN-AREA
        Cobol.move(f74_ACCOUNT_LAST_STMT_DAY, f113_PROC_DESC_DELACC_LAST_DD, CS);
        // MOVE ACCOUNT-LAST-STMT-MONTH TO PROC-DESC-DELACC-LAST-MM OF PROCTRAN-AREA
        Cobol.move(f75_ACCOUNT_LAST_STMT_MONTH, f114_PROC_DESC_DELACC_LAST_MM, CS);
        // MOVE ACCOUNT-LAST-STMT-YEAR TO PROC-DESC-DELACC-LAST-YYYY OF PROCTRAN-AREA
        Cobol.move(f76_ACCOUNT_LAST_STMT_YEAR, f115_PROC_DESC_DELACC_LAST_YYYY, CS);
        // MOVE ACCOUNT-NEXT-STMT-DAY TO PROC-DESC-DELACC-NEXT-DD OF PROCTRAN-AREA
        Cobol.move(f79_ACCOUNT_NEXT_STMT_DAY, f116_PROC_DESC_DELACC_NEXT_DD, CS);
        // MOVE ACCOUNT-NEXT-STMT-MONTH TO PROC-DESC-DELACC-NEXT-MM OF PROCTRAN-AREA
        Cobol.move(f80_ACCOUNT_NEXT_STMT_MONTH, f117_PROC_DESC_DELACC_NEXT_MM, CS);
        // MOVE ACCOUNT-NEXT-STMT-YEAR TO PROC-DESC-DELACC-NEXT-YYYY OF PROCTRAN-AREA
        Cobol.move(f81_ACCOUNT_NEXT_STMT_YEAR, f118_PROC_DESC_DELACC_NEXT_YYYY, CS);
        // SET PROC-DESC-DELACC-FLAG OF PROCTRAN-AREA TO TRUE
        Cobol.move("DELETE", f119_PROC_DESC_DELACC_FOOTER, CS);
        // SET PROC-TY-BRANCH-DELETE-ACCOUNT OF PROCTRAN-AREA TO TRUE
        f104_PROC_TRAN_TYPE = "ODA";
        // MOVE PROC-TRAN-DESC OF PROCTRAN-AREA TO HV-PROCTRAN-DESC
        Cobol.move(f105_PROC_TRAN_DESC, f26_HV_PROCTRAN_DESC, CS);
        // MOVE PROC-TRAN-TYPE OF PROCTRAN-AREA TO HV-PROCTRAN-TYPE
        Cobol.move(f104_PROC_TRAN_TYPE, f25_HV_PROCTRAN_TYPE, CS);
        // MOVE ACCOUNT-ACT-BAL-STORE TO HV-PROCTRAN-AMOUNT
        Cobol.move(f151_ACCOUNT_ACT_BAL_STORE, f27_HV_PROCTRAN_AMOUNT, CS);
        // EXEC SQL INSERT INTO PROCTRAN ( PROCTRAN_EYECATCHER, PROCTRAN_SORTCODE, PROCTRAN_NUMBER, PROCTRAN_DATE, PROCTRAN_TIME, PROCTRAN_REF, PROCTRAN_TYPE, PR
        pack_f28_SQLCA();
        java.util.Map<String, Object> sqlParams5 = new java.util.HashMap<>();
        sqlParams5.put("hvProctranEyecatcher", DetSql.charIn(f19_HV_PROCTRAN_EYECATCHER, CS));
        sqlParams5.put("hvProctranSortCode", DetSql.charIn(f20_HV_PROCTRAN_SORT_CODE, CS));
        sqlParams5.put("hvProctranAccNumber", DetSql.charIn(f21_HV_PROCTRAN_ACC_NUMBER, CS));
        sqlParams5.put("hvProctranDate", DetSql.charIn(f22_HV_PROCTRAN_DATE, CS));
        sqlParams5.put("hvProctranTime", DetSql.charIn(f23_HV_PROCTRAN_TIME, CS));
        sqlParams5.put("hvProctranRef", DetSql.charIn(f24_HV_PROCTRAN_REF, CS));
        sqlParams5.put("hvProctranType", DetSql.charIn(f25_HV_PROCTRAN_TYPE, CS));
        sqlParams5.put("hvProctranDesc", DetSql.charIn(f26_HV_PROCTRAN_DESC, CS));
        sqlParams5.put("hvProctranAmount", DetSql.numIn(f27_HV_PROCTRAN_AMOUNT, CS));
        DetSql.update(f28_SQLCA, "DELACC:521", () -> proctranRepository.insertL521Delacc(sqlParams5), false, CS);
        unpack_f28_SQLCA();
        // IF SQLCODE NOT = 0
        if (!(f31_SQLCODE == 0L)) {
            // MOVE SQLCODE TO SQLCODE-DISPLAY
            Cobol.move(BigDecimal.valueOf(f31_SQLCODE), f50_SQLCODE_DISPLAY, CS);
            // INITIALIZE ABNDINFO-REC
            Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f226_ABNDINFO_REC.storage(), f226_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f226_ABNDINFO_REC.storage(), f226_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f226_ABNDINFO_REC.storage(), f226_ABNDINFO_REC.offset() + 12, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f226_ABNDINFO_REC.storage(), f226_ABNDINFO_REC.offset() + 20, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f226_ABNDINFO_REC.storage(), f226_ABNDINFO_REC.offset() + 24, 10, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f226_ABNDINFO_REC.storage(), f226_ABNDINFO_REC.offset() + 34, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f226_ABNDINFO_REC.storage(), f226_ABNDINFO_REC.offset() + 42, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f226_ABNDINFO_REC.storage(), f226_ABNDINFO_REC.offset() + 46, 8, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f226_ABNDINFO_REC.storage(), f226_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f226_ABNDINFO_REC.storage(), f226_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f226_ABNDINFO_REC.storage(), f226_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f226_ABNDINFO_REC.storage(), f226_ABNDINFO_REC.offset() + 81, 600, false), CS);
            // MOVE EIBRESP TO ABND-RESPCODE
            Cobol.move(f302_EIBRESP, f236_ABND_RESPCODE, CS);
            // MOVE EIBRESP2 TO ABND-RESP2CODE
            Cobol.move(f303_EIBRESP2, f237_ABND_RESP2CODE, CS);
            // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
            DetCics.putText(f230_ABND_APPLID, task.assignApplid(), CS);
            // MOVE EIBTASKN TO ABND-TASKNO-KEY
            Cobol.move(f277_EIBTASKN, f229_ABND_TASKNO_KEY, CS);
            // MOVE EIBTRNID TO ABND-TRANID
            Cobol.move(f276_EIBTRNID, f231_ABND_TRANID, CS);
            // PERFORM POPULATE-TIME-DATE
            perform(18, 20);
            // MOVE WS-ORIG-DATE TO ABND-DATE
            Cobol.move(f186_WS_ORIG_DATE, f232_ABND_DATE, CS);
            // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
            Cobol.string(f233_ABND_TIME, null, CS, Cobol.StringPart.size(f222_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f223_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f223_WS_TIME_NOW_GRP_MM));
            // MOVE WS-U-TIME TO ABND-UTIME-KEY
            Cobol.move(f185_WS_U_TIME, f228_ABND_UTIME_KEY, CS);
            // MOVE 'HWPT' TO ABND-CODE
            Cobol.move("HWPT", f234_ABND_CODE, CS);
            // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
            DetCics.putText(f235_ABND_PROGRAM, "DELACC  ", CS);
            // MOVE SQLCODE-DISPLAY TO ABND-SQLCODE
            Cobol.move(f50_SQLCODE_DISPLAY, f238_ABND_SQLCODE, CS);
            // STRING 'WPD010 - Unable to WRITE to PROCTRAN row ' DELIMITED BY SIZE, 'datastore with the following data:' DELIMITED BY SIZE, HOST-PROCTRAN-ROW DELIMI
            Cobol.string(f239_ABND_FREEFORM, null, CS, Cobol.StringPart.size("WPD010 - Unable to  WRITE to PROCTRAN row ", CS), Cobol.StringPart.size("datastore with the following data:", CS), Cobol.StringPart.size(f18_HOST_PROCTRAN_ROW), Cobol.StringPart.size(" EIBRESP=", CS), Cobol.StringPart.size(f236_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f237_ABND_RESP2CODE));
            // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
            Storage cw8 = Cobol.commarea(f226_ABNDINFO_REC, 681);
            AbndprocDfhcommarea ca7 = out_AbndprocDfhcommarea(Cobol.commarea(f226_ABNDINFO_REC, 681), 0);
            String lr6 = task.link(f225_WS_ABEND_PGM.strip(), ca7, 681, cw8.bytes);
            if ("NORMAL".equals(lr6)) {
                if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca7, cw8, 0); }
                Cobol.commareaBack(cw8, f226_ABNDINFO_REC);
            }
            String exit9 = task.abendExit();
            if (exit9 != null) return GOTO | paragraph(exit9);
            if (task.ended()) throw abended();
            Cobol.store(f302_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr6)), false, CS);
            Cobol.store(f303_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
            if (DetCics.resp(lr6) != 0) {
                int to = condition(DetCics.condition(DetCics.resp(lr6)));
                if (to >= 0) return GOTO | to;
            }
            // DISPLAY 'In DELACC (WPD010) ' 'UNABLE TO WRITE TO PROCTRAN ROW DATASTORE' ' SQLCODE=' SQLCODE-DISPLAY 'WITH THE FOLLOWING DATA:' HOST-PROCTRAN-ROW
            Sysout.display("In DELACC (WPD010) ", "UNABLE TO WRITE TO PROCTRAN ROW DATASTORE", " SQLCODE=", Cobol.displayText(f50_SQLCODE_DISPLAY, CS), "WITH THE FOLLOWING DATA:", Cobol.displayText(f18_HOST_PROCTRAN_ROW, CS));
            // EXEC CICS ABEND ABCODE ('HWPT') END-EXEC
            String exit10 = task.abend("HWPT".strip());
            if (exit10 == null) throw abended();
            if (true) return GOTO | paragraph(exit10);
        }
        return 14;
    }

    /** WPD999. */
    private int p14() {
        // EXIT
        return 15;
    }

    /** GET-ME-OUT-OF-HERE. */
    private int p15() {

        return 16;
    }

    /** GMOFH010. */
    private int p16() {
        // GOBACK
        if (true) throw new Goback();
        return 17;
    }

    /** GMOFH999. */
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
        Cobol.store(f185_WS_U_TIME, BigDecimal.valueOf(task.asktime()), false, CS);
        // EXEC CICS FORMATTIME ABSTIME(WS-U-TIME) DDMMYYYY(WS-ORIG-DATE) TIME(WS-TIME-NOW) DATESEP END-EXEC
        Cobol.move(CicsTask.formatDate(Cobol.num(f185_WS_U_TIME, CS).longValue(), "DDMMYYYY", "/"), f186_WS_ORIG_DATE, CS);
        Cobol.move(CicsTask.formatTime(Cobol.num(f185_WS_U_TIME, CS).longValue(), ""), f220_WS_TIME_NOW, CS);
        return 20;
    }

    /** PTD999. */
    private int p20() {
        // EXIT
        return 21;
    }

}
