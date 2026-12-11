// gitgalaxy-det-port: COBOL INQACCCU (INQACCCU.cbl), translated by rule, statement for statement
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
 * INQACCCU: a deterministic port (gitgalaxy/tools/cobol_to_java/det). Storage is the program's own bytes;
 * each statement is the runtime's (cobolrt) rule for it; untranslated statements throw Hole.
 * Statements: 186, translated 186, holes 0.
 */
@Service
public class InqacccuService extends DetProgram implements InqacccuServicePort {

    private static final Charset CS = Cobol.recordCharset(CobolRecords.charset());
    public static final String COBOLRT_VERSION = "0.1.0";
    public static final CobolProfile PROFILE = new CobolProfile(CobolProfile.TruncMode.STD, CobolProfile.NumprocMode.NOPFD, CobolProfile.ArithMode.COMPAT, false, false, false, "IBM037", CobolProfile.ZonedataMode.PFD);
    private static final BigDecimal D0 = new BigDecimal("0");
    private static final BigDecimal D100 = new BigDecimal("100");
    private static final BigDecimal D1 = new BigDecimal("1");
    private static final BigDecimal D20 = new BigDecimal("20");
    private static final BigDecimal D923 = new BigDecimal("923");

    private static final byte[] IMAGE_s_SORTCODE = Base64.getDecoder().decode(String.join("",
            "OTg3NjU0"));
    private static final byte[] IMAGE_s_HOST_ACCOUNT_ROW = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgAAAADCAgICAgICAgICAAAAAAICAgICAgICAgICAgICAgICAgICAAAAAAAAAMAAAAAAAADA=="));
    private static final byte[] IMAGE_s_EIBRCODE_NICE = Base64.getDecoder().decode(String.join("",
            "ICAgICAg"));
    private static final byte[] IMAGE_s_SQLCA = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAAAAAAAAAAAAAAICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAICAgICAgICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_WS_CICS_WORK_AREA = Base64.getDecoder().decode(String.join("",
            "AAAAAAAAAAAgICAgICAgICA="));
    private static final byte[] IMAGE_s_OUTPUT_DATA = Base64.getDecoder().decode(String.join("",
            "ICAgIDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMCAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDA="));
    private static final byte[] IMAGE_s_RETURNED_DATA = Base64.getDecoder().decode(String.join("",
            "ICAgIDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMCAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDA="));
    private static final byte[] IMAGE_s_DESIRED_KEY = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDAwMDAwMDAwMA=="));
    private static final byte[] IMAGE_s_DB2_DATE_REFORMAT = Base64.getDecoder().decode(String.join("",
            "MDAwMCAwMCAwMA=="));
    private static final byte[] IMAGE_s_CUSTOMER_KY = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDAwMDAwMDA="));
    private static final byte[] IMAGE_s_SQLCODE_DISPLAY = Base64.getDecoder().decode(String.join("",
            "KzAwMDAwMDAw"));
    private static final byte[] IMAGE_s_MY_ABEND_CODE = Base64.getDecoder().decode(String.join("",
            "ICAgIA=="));
    private static final byte[] IMAGE_s_CUSTOMER_AREA = Base64.getDecoder().decode(String.join("",
            "ICAgIDAwMDAwMDAwMDAwMDAwMDAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMA=="));
    private static final byte[] IMAGE_s_INQCUST_COMMAREA = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgIDAwMDAwMDAwMDAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMCAgAAAAAAAAAAA="));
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
            "AAAAADAwMDAwMDAwMDAgICAAAAAAAAAAACAgICAgICAgICAgICAgICAgICAgMDAwMDAwMDAgICAgICAgIDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwICAgICAgICAgICAgICAgICAgICAwMDAwMDAwMCAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAgICAgICAgICAgICAgICAgICAgIDAwMDAwMDAwICAgICAgICAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAw",
            "MDAwMDAwMDAwMDAwMDAwMDAwMCAgICAgICAgICAgICAgICAgICAgMDAwMDAwMDAgICAgICAgIDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwICAgICAgICAgICAgICAgICAgICAwMDAwMDAwMCAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAgICAgICAgICAgICAgICAgICAgIDAwMDAwMDAwICAgICAgICAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAw",
            "MDAwMDAwMDAwMDAwMCAgICAgICAgICAgICAgICAgICAgMDAwMDAwMDAgICAgICAgIDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwICAgICAgICAgICAgICAgICAgICAwMDAwMDAwMCAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAgICAgICAgICAgICAgICAgICAgIDAwMDAwMDAwICAgICAgICAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAw",
            "MDAwMDAwMCAgICAgICAgICAgICAgICAgICAgMDAwMDAwMDAgICAgICAgIDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwICAgICAgICAgICAgICAgICAgICAwMDAwMDAwMCAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAgICAgICAgICAgICAgICAgICAgIDAwMDAwMDAwICAgICAgICAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAw",
            "MCAgICAgICAgICAgICAgICAgICAgMDAwMDAwMDAgICAgICAgIDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwICAgICAgICAgICAgICAgICAgICAwMDAwMDAwMCAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAgICAgICAgICAgICAgICAgICAgIDAwMDAwMDAwICAgICAgICAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMCAgICAg",
            "ICAgICAgICAgICAgICAgMDAwMDAwMDAgICAgICAgIDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwICAgICAgICAgICAgICAgICAgICAwMDAwMDAwMCAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAgICAgICAgICAgICAgICAgICAgIDAwMDAwMDAwICAgICAgICAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMCAgICAgICAgICAg",
            "ICAgICAgICAgMDAwMDAwMDAgICAgICAgIDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwICAgICAgICAgICAgICAgICAgICAwMDAwMDAwMCAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDA="));
    private static final byte[] IMAGE_s_DFHEIBLK = Base64.getDecoder().decode(String.join("",
            "AAAADAAAAAwgICAgAAAADCAgICAAAAAAAAAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgIAAAAAAAAAAAIA=="));
    private static final byte[] IMAGE_s_GG_RETURN_CODE = Base64.getDecoder().decode(String.join("",
            "AAA="));
    private final Storage s_SORTCODE = new Storage(IMAGE_s_SORTCODE.length);
    private final Storage s_HOST_ACCOUNT_ROW = new Storage(IMAGE_s_HOST_ACCOUNT_ROW.length);
    private final Storage s_EIBRCODE_NICE = new Storage(IMAGE_s_EIBRCODE_NICE.length);
    private final Storage s_SQLCA = new Storage(IMAGE_s_SQLCA.length);
    private final Storage s_WS_CICS_WORK_AREA = new Storage(IMAGE_s_WS_CICS_WORK_AREA.length);
    private final Storage s_OUTPUT_DATA = new Storage(IMAGE_s_OUTPUT_DATA.length);
    private final Storage s_RETURNED_DATA = new Storage(IMAGE_s_RETURNED_DATA.length);
    private final Storage s_DESIRED_KEY = new Storage(IMAGE_s_DESIRED_KEY.length);
    private final Storage s_DB2_DATE_REFORMAT = new Storage(IMAGE_s_DB2_DATE_REFORMAT.length);
    private final Storage s_CUSTOMER_KY = new Storage(IMAGE_s_CUSTOMER_KY.length);
    private final Storage s_SQLCODE_DISPLAY = new Storage(IMAGE_s_SQLCODE_DISPLAY.length);
    private final Storage s_MY_ABEND_CODE = new Storage(IMAGE_s_MY_ABEND_CODE.length);
    private final Storage s_CUSTOMER_AREA = new Storage(IMAGE_s_CUSTOMER_AREA.length);
    private final Storage s_INQCUST_COMMAREA = new Storage(IMAGE_s_INQCUST_COMMAREA.length);
    private final Storage s_WS_U_TIME = new Storage(IMAGE_s_WS_U_TIME.length);
    private final Storage s_WS_ORIG_DATE = new Storage(IMAGE_s_WS_ORIG_DATE.length);
    private final Storage s_WS_ORIG_DATE_GRP_X = new Storage(IMAGE_s_WS_ORIG_DATE_GRP_X.length);
    private final Storage s_WS_TIME_DATA = new Storage(IMAGE_s_WS_TIME_DATA.length);
    private final Storage s_ABNDINFO_REC = new Storage(IMAGE_s_ABNDINFO_REC.length);
    private final Storage s_DFHCOMMAREA = new Storage(IMAGE_s_DFHCOMMAREA.length);
    private final Storage s_DFHEIBLK = new Storage(IMAGE_s_DFHEIBLK.length);
    private final Storage s_GG_RETURN_CODE = new Storage(IMAGE_s_GG_RETURN_CODE.length);

    private final Field f1_SORTCODE = Field.zoned(s_SORTCODE, 0, 6, 0, false, false, false);
    private final Field f3_HV_ACCOUNT_EYECATCHER = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 0, 4, false);
    private final Field f4_HV_ACCOUNT_CUST_NO = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 4, 10, false);
    private final Field f5_HV_ACCOUNT_SORTCODE = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 14, 6, false);
    private final Field f6_HV_ACCOUNT_ACC_NO = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 20, 8, false);
    private final Field f7_HV_ACCOUNT_ACC_TYPE = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 28, 8, false);
    private final Field f8_HV_ACCOUNT_INT_RATE = Field.packed(s_HOST_ACCOUNT_ROW, 36, 6, 2, true);
    private final Field f9_HV_ACCOUNT_OPENED = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 40, 10, false);
    private final Field f10_HV_ACCOUNT_OVERDRAFT_LIM = Field.binary(s_HOST_ACCOUNT_ROW, 50, 9, 0, true, false);
    private final Field f11_HV_ACCOUNT_LAST_STMT = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 54, 10, false);
    private final Field f12_HV_ACCOUNT_NEXT_STMT = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 64, 10, false);
    private final Field f13_HV_ACCOUNT_AVAIL_BAL = Field.packed(s_HOST_ACCOUNT_ROW, 74, 12, 2, true);
    private final Field f14_HV_ACCOUNT_ACTUAL_BAL = Field.packed(s_HOST_ACCOUNT_ROW, 81, 12, 2, true);
    private final Field f22_SQLCA = Field.group(s_SQLCA, 0, 136);
    private final Field f25_SQLCODE = Field.binary(s_SQLCA, 12, 9, 0, true, true);
    private final Field f27_SQLERRML = Field.binary(s_SQLCA, 16, 4, 0, true, true);
    private final Field f28_SQLERRMC = Field.alphanumeric(s_SQLCA, 18, 70, false);
    private final Field f30_SQLERRD = Field.binary(s_SQLCA, 96, 9, 0, true, true);
    private final Field f43_SQLSTATE = Field.alphanumeric(s_SQLCA, 131, 5, false);
    private final Field f45_WS_CICS_RESP = Field.binary(s_WS_CICS_WORK_AREA, 0, 8, 0, true, false);
    private final Field f46_WS_CICS_RESP2 = Field.binary(s_WS_CICS_WORK_AREA, 4, 8, 0, true, false);
    private final Field f47_WS_CICS_RESP_DISPLAY = Field.numericEdited(s_WS_CICS_WORK_AREA, 8, 9, "+99999999", false);
    private final Field f93_DB2_DATE_REFORMAT = Field.group(s_DB2_DATE_REFORMAT, 0, 10);
    private final Field f94_DB2_DATE_REF_YR = Field.zoned(s_DB2_DATE_REFORMAT, 0, 4, 0, false, false, false);
    private final Field f96_DB2_DATE_REF_MNTH = Field.zoned(s_DB2_DATE_REFORMAT, 5, 2, 0, false, false, false);
    private final Field f98_DB2_DATE_REF_DAY = Field.zoned(s_DB2_DATE_REFORMAT, 8, 2, 0, false, false, false);
    private final Field f106_SQLCODE_DISPLAY = Field.zoned(s_SQLCODE_DISPLAY, 0, 8, 0, true, true, true);
    private final Field f107_MY_ABEND_CODE = Field.alphanumeric(s_MY_ABEND_CODE, 0, 4, false);
    private final Field f129_INQCUST_COMMAREA = Field.group(s_INQCUST_COMMAREA, 0, 269);
    private final Field f132_INQCUST_CUSTNO = Field.zoned(s_INQCUST_COMMAREA, 10, 10, 0, false, false, false);
    private final Field f144_INQCUST_INQ_SUCCESS = Field.alphanumeric(s_INQCUST_COMMAREA, 259, 1, false);
    private final Field f147_WS_U_TIME = Field.packed(s_WS_U_TIME, 0, 15, 0, true);
    private final Field f148_WS_ORIG_DATE = Field.alphanumeric(s_WS_ORIG_DATE, 0, 10, false);
    private final Field f162_WS_TIME_NOW = Field.zoned(s_WS_TIME_DATA, 0, 6, 0, false, false, false);
    private final Field f164_WS_TIME_NOW_GRP_HH = Field.zoned(s_WS_TIME_DATA, 0, 2, 0, false, false, false);
    private final Field f165_WS_TIME_NOW_GRP_MM = Field.zoned(s_WS_TIME_DATA, 2, 2, 0, false, false, false);
    private final Field f168_ABNDINFO_REC = Field.group(s_ABNDINFO_REC, 0, 681);
    private final Field f170_ABND_UTIME_KEY = Field.packed(s_ABNDINFO_REC, 0, 15, 0, true);
    private final Field f171_ABND_TASKNO_KEY = Field.zoned(s_ABNDINFO_REC, 8, 4, 0, false, false, false);
    private final Field f172_ABND_APPLID = Field.alphanumeric(s_ABNDINFO_REC, 12, 8, false);
    private final Field f173_ABND_TRANID = Field.alphanumeric(s_ABNDINFO_REC, 20, 4, false);
    private final Field f174_ABND_DATE = Field.alphanumeric(s_ABNDINFO_REC, 24, 10, false);
    private final Field f175_ABND_TIME = Field.alphanumeric(s_ABNDINFO_REC, 34, 8, false);
    private final Field f176_ABND_CODE = Field.alphanumeric(s_ABNDINFO_REC, 42, 4, false);
    private final Field f177_ABND_PROGRAM = Field.alphanumeric(s_ABNDINFO_REC, 46, 8, false);
    private final Field f178_ABND_RESPCODE = Field.zoned(s_ABNDINFO_REC, 54, 8, 0, true, true, true);
    private final Field f179_ABND_RESP2CODE = Field.zoned(s_ABNDINFO_REC, 63, 8, 0, true, true, true);
    private final Field f180_ABND_SQLCODE = Field.zoned(s_ABNDINFO_REC, 72, 8, 0, true, true, true);
    private final Field f181_ABND_FREEFORM = Field.alphanumeric(s_ABNDINFO_REC, 81, 600, false);
    private final Field f183_NUMBER_OF_ACCOUNTS = Field.binary(s_DFHCOMMAREA, 0, 8, 0, true, false);
    private final Field f184_CUSTOMER_NUMBER = Field.zoned(s_DFHCOMMAREA, 4, 10, 0, false, false, false);
    private final Field f185_COMM_SUCCESS = Field.alphanumeric(s_DFHCOMMAREA, 14, 1, false);
    private final Field f186_COMM_FAIL_CODE = Field.alphanumeric(s_DFHCOMMAREA, 15, 1, false);
    private final Field f187_CUSTOMER_FOUND = Field.alphanumeric(s_DFHCOMMAREA, 16, 1, false);
    private final Field f190_COMM_EYE = Field.alphanumeric(s_DFHCOMMAREA, 25, 4, false);
    private final Field f191_COMM_CUSTNO = Field.alphanumeric(s_DFHCOMMAREA, 29, 10, false);
    private final Field f192_COMM_SCODE = Field.alphanumeric(s_DFHCOMMAREA, 39, 6, false);
    private final Field f193_COMM_ACCNO = Field.zoned(s_DFHCOMMAREA, 45, 8, 0, false, false, false);
    private final Field f194_COMM_ACC_TYPE = Field.alphanumeric(s_DFHCOMMAREA, 53, 8, false);
    private final Field f195_COMM_INT_RATE = Field.zoned(s_DFHCOMMAREA, 61, 6, 2, false, false, false);
    private final Field f196_COMM_OPENED = Field.zoned(s_DFHCOMMAREA, 67, 8, 0, false, false, false);
    private final Field f201_COMM_OVERDRAFT = Field.zoned(s_DFHCOMMAREA, 75, 8, 0, false, false, false);
    private final Field f202_COMM_LAST_STMT_DT = Field.zoned(s_DFHCOMMAREA, 83, 8, 0, false, false, false);
    private final Field f207_COMM_NEXT_STMT_DT = Field.zoned(s_DFHCOMMAREA, 91, 8, 0, false, false, false);
    private final Field f212_COMM_AVAIL_BAL = Field.zoned(s_DFHCOMMAREA, 99, 12, 2, true, false, false);
    private final Field f213_COMM_ACTUAL_BAL = Field.zoned(s_DFHCOMMAREA, 111, 12, 2, true, false, false);
    private final Field f215_EIBTIME = Field.packed(s_DFHEIBLK, 0, 7, 0, true);
    private final Field f216_EIBDATE = Field.packed(s_DFHEIBLK, 4, 7, 0, true);
    private final Field f217_EIBTRNID = Field.alphanumeric(s_DFHEIBLK, 8, 4, false);
    private final Field f218_EIBTASKN = Field.packed(s_DFHEIBLK, 12, 7, 0, true);
    private final Field f219_EIBTRMID = Field.alphanumeric(s_DFHEIBLK, 16, 4, false);
    private final Field f222_EIBCALEN = Field.binary(s_DFHEIBLK, 24, 4, 0, true, false);
    private final Field f243_EIBRESP = Field.binary(s_DFHEIBLK, 76, 8, 0, true, false);
    private final Field f244_EIBRESP2 = Field.binary(s_DFHEIBLK, 80, 8, 0, true, false);
    private final Field f246_GG_RETURN_CODE = Field.binary(s_GG_RETURN_CODE, 0, 4, 0, true, false);
    private String f16_EIBRCODE_FIRST;  // EIBRCODE-FIRST PIC X
    private String f17_EIBRCODE_SECOND;  // EIBRCODE-SECOND PIC X
    private String f18_EIBRCODE_THIRD;  // EIBRCODE-THIRD PIC X
    private String f19_EIBRCODE_FOURTH;  // EIBRCODE-FOURTH PIC X
    private String f20_EIBRCODE_FIFTH;  // EIBRCODE-FIFTH PIC X
    private String f21_EIBRCODE_SIXTH;  // EIBRCODE-SIXTH PIC X
    private String f48_EXIT_BROWSE_LOOP;  // EXIT-BROWSE-LOOP PIC X
    private String f51_ACCOUNT_EYE_CATCHER;  // ACCOUNT-EYE-CATCHER PIC X(4)
    private BigDecimal f52_ACCOUNT_CUST_NO;  // ACCOUNT-CUST-NO PIC 9(10) DISPLAY
    private BigDecimal f54_ACCOUNT_SORT_CODE;  // ACCOUNT-SORT-CODE PIC 9(6) DISPLAY
    private BigDecimal f55_ACCOUNT_NUMBER;  // ACCOUNT-NUMBER PIC 9(8) DISPLAY
    private String f56_ACCOUNT_TYPE;  // ACCOUNT-TYPE PIC X(8)
    private BigDecimal f57_ACCOUNT_INTEREST_RATE;  // ACCOUNT-INTEREST-RATE PIC 9(4)V99 DISPLAY
    private BigDecimal f63_ACCOUNT_OVERDRAFT_LIMIT;  // ACCOUNT-OVERDRAFT-LIMIT PIC 9(8) DISPLAY
    private BigDecimal f74_ACCOUNT_AVAILABLE_BALANCE;  // ACCOUNT-AVAILABLE-BALANCE PIC S9(10)V99 DISPLAY
    private BigDecimal f75_ACCOUNT_ACTUAL_BALANCE;  // ACCOUNT-ACTUAL-BALANCE PIC S9(10)V99 DISPLAY
    private String f77_RETURNED_EYE_CATCHER;  // RETURNED-EYE-CATCHER PIC X(4)
    private BigDecimal f78_RETURNED_CUST_NO;  // RETURNED-CUST-NO PIC 9(10) DISPLAY
    private BigDecimal f80_RETURNED_SORT_CODE;  // RETURNED-SORT-CODE PIC 9(6) DISPLAY
    private BigDecimal f81_RETURNED_NUMBER;  // RETURNED-NUMBER PIC 9(8) DISPLAY
    private String f82_RETURNED_TYPE;  // RETURNED-TYPE PIC X(8)
    private BigDecimal f83_RETURNED_INTEREST_RATE;  // RETURNED-INTEREST-RATE PIC 9(4)V99 DISPLAY
    private BigDecimal f84_RETURNED_OPENED;  // RETURNED-OPENED PIC 9(8) DISPLAY
    private BigDecimal f85_RETURNED_OVERDRAFT_LIMIT;  // RETURNED-OVERDRAFT-LIMIT PIC 9(8) DISPLAY
    private BigDecimal f86_RETURNED_LAST_STMT_DATE;  // RETURNED-LAST-STMT-DATE PIC 9(8) DISPLAY
    private BigDecimal f87_RETURNED_NEXT_STMT_DATE;  // RETURNED-NEXT-STMT-DATE PIC 9(8) DISPLAY
    private BigDecimal f88_RETURNED_AVAILABLE_BALANCE;  // RETURNED-AVAILABLE-BALANCE PIC S9(10)V99 DISPLAY
    private BigDecimal f89_RETURNED_ACTUAL_BALANCE;  // RETURNED-ACTUAL-BALANCE PIC S9(10)V99 DISPLAY
    private BigDecimal f91_DESIRED_KEY_CUSTOMER;  // DESIRED-KEY-CUSTOMER PIC 9(10) DISPLAY
    private BigDecimal f92_DESIRED_KEY_SORTCODE;  // DESIRED-KEY-SORTCODE PIC 9(6) DISPLAY
    private String f99_DATA_STORE_TYPE;  // DATA-STORE-TYPE PIC X
    private String f100_DB2_EXIT_LOOP;  // DB2-EXIT-LOOP PIC X
    private long f101_FETCH_DATA_CNT;  // FETCH-DATA-CNT PIC 9(4) BINARY
    private long f102_WS_CUST_ALT_KEY_LEN;  // WS-CUST-ALT-KEY-LEN PIC S9(4) BINARY
    private BigDecimal f104_REQUIRED_SORT_CODE;  // REQUIRED-SORT-CODE PIC 9(6) DISPLAY
    private BigDecimal f105_REQUIRED_ACC_NUM;  // REQUIRED-ACC-NUM PIC 9(8) DISPLAY
    private String f108_WS_STORM_DRAIN;  // WS-STORM-DRAIN PIC X
    private String f109_STORM_DRAIN_CONDITION;  // STORM-DRAIN-CONDITION PIC X(20)
    private String f112_CUSTOMER_EYECATCHER;  // CUSTOMER-EYECATCHER PIC X(4)
    private BigDecimal f114_CUSTOMER_SORTCODE;  // CUSTOMER-SORTCODE PIC 9(6) DISPLAY
    private String f116_CUSTOMER_NAME;  // CUSTOMER-NAME PIC X(60)
    private String f117_CUSTOMER_ADDRESS;  // CUSTOMER-ADDRESS PIC X(160)
    private BigDecimal f123_CUSTOMER_CREDIT_SCORE;  // CUSTOMER-CREDIT-SCORE PIC 999 DISPLAY
    private String f156_WS_ORIG_DATE_DD_X;  // WS-ORIG-DATE-DD-X PIC XX
    private String f158_WS_ORIG_DATE_MM_X;  // WS-ORIG-DATE-MM-X PIC XX
    private String f160_WS_ORIG_DATE_YYYY_X;  // WS-ORIG-DATE-YYYY-X PIC X(4)
    private String f167_WS_ABEND_PGM;  // WS-ABEND-PGM PIC X(8)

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
            java.util.Map.entry("PTD999", 23),
            java.util.Map.entry("PTD010", 22),
            java.util.Map.entry("POPULATE-TIME-DATE", 21),
            java.util.Map.entry("CC999", 20),
            java.util.Map.entry("CC010", 19),
            java.util.Map.entry("CUSTOMER-CHECK", 18),
            java.util.Map.entry("AH999", 17),
            java.util.Map.entry("AH010", 16),
            java.util.Map.entry("ABEND-HANDLING", 15),
            java.util.Map.entry("CFSDD999", 14),
            java.util.Map.entry("CFSDD010", 13),
            java.util.Map.entry("CHECK-FOR-STORM-DRAIN-DB2", 12),
            java.util.Map.entry("GMOFH999", 11),
            java.util.Map.entry("GMOFH010", 10),
            java.util.Map.entry("GET-ME-OUT-OF-HERE", 9),
            java.util.Map.entry("FD999", 8),
            java.util.Map.entry("FD010", 7),
            java.util.Map.entry("FETCH-DATA", 6),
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

    private void in_InqacccuDfhcommarea(InqacccuDfhcommarea d, Storage s, int base) {
        if (d == null) {
            return;
        }
        Cobol.move(d.getNumberOfAccounts() == null ? BigDecimal.ZERO : new BigDecimal(d.getNumberOfAccounts().toString()), Field.binary(s, base + 0, 8, 0, true, false), CS);
        Cobol.move(d.getCustomerNumber() == null ? BigDecimal.ZERO : new BigDecimal(d.getCustomerNumber().toString()), Field.zoned(s, base + 4, 10, 0, false, false, false), CS);
        Cobol.move(d.getCommSuccess() == null ? "" : d.getCommSuccess(), Field.alphanumeric(s, base + 14, 1, false), CS);
        Cobol.move(d.getCommFailCode() == null ? "" : d.getCommFailCode(), Field.alphanumeric(s, base + 15, 1, false), CS);
        Cobol.move(d.getCustomerFound() == null ? "" : d.getCustomerFound(), Field.alphanumeric(s, base + 16, 1, false), CS);
        DetCics.pointerIn(d.getCommPcbPointer(), s, base + 17, 8);
        Cobol.move(d.getCommEye() == null ? "" : d.getCommEye(), Field.alphanumeric(s, base + 25, 4, false), CS);
        Cobol.move(d.getCommCustno() == null ? "" : d.getCommCustno(), Field.alphanumeric(s, base + 29, 10, false), CS);
        Cobol.move(d.getCommScode() == null ? "" : d.getCommScode(), Field.alphanumeric(s, base + 39, 6, false), CS);
        Cobol.move(d.getCommAccno() == null ? BigDecimal.ZERO : new BigDecimal(d.getCommAccno().toString()), Field.zoned(s, base + 45, 8, 0, false, false, false), CS);
        Cobol.move(d.getCommAccType() == null ? "" : d.getCommAccType(), Field.alphanumeric(s, base + 53, 8, false), CS);
        Cobol.move(d.getCommIntRate() == null ? BigDecimal.ZERO : new BigDecimal(d.getCommIntRate().toString()), Field.zoned(s, base + 61, 6, 2, false, false, false), CS);
        Cobol.move(d.getCommOpened() == null ? BigDecimal.ZERO : new BigDecimal(d.getCommOpened().toString()), Field.zoned(s, base + 67, 8, 0, false, false, false), CS);
        Cobol.move(d.getCommOverdraft() == null ? BigDecimal.ZERO : new BigDecimal(d.getCommOverdraft().toString()), Field.zoned(s, base + 75, 8, 0, false, false, false), CS);
        Cobol.move(d.getCommLastStmtDt() == null ? BigDecimal.ZERO : new BigDecimal(d.getCommLastStmtDt().toString()), Field.zoned(s, base + 83, 8, 0, false, false, false), CS);
        Cobol.move(d.getCommNextStmtDt() == null ? BigDecimal.ZERO : new BigDecimal(d.getCommNextStmtDt().toString()), Field.zoned(s, base + 91, 8, 0, false, false, false), CS);
        Cobol.move(d.getCommAvailBal() == null ? BigDecimal.ZERO : new BigDecimal(d.getCommAvailBal().toString()), Field.zoned(s, base + 99, 12, 2, true, false, false), CS);
        Cobol.move(d.getCommActualBal() == null ? BigDecimal.ZERO : new BigDecimal(d.getCommActualBal().toString()), Field.zoned(s, base + 111, 12, 2, true, false, false), CS);
    }

    private void fill_InqacccuDfhcommarea(InqacccuDfhcommarea d, Storage s, int base) {
        d.setNumberOfAccounts(Cobol.num(Field.binary(s, base + 0, 8, 0, true, false), CS).intValue());
        d.setCustomerNumber(Cobol.num(Field.zoned(s, base + 4, 10, 0, false, false, false), CS).longValue());
        d.setCommSuccess(Cobol.text(Field.alphanumeric(s, base + 14, 1, false), CS));
        d.setCommFailCode(Cobol.text(Field.alphanumeric(s, base + 15, 1, false), CS));
        d.setCustomerFound(Cobol.text(Field.alphanumeric(s, base + 16, 1, false), CS));
        d.setCommPcbPointer(DetCics.pointerOut(s, base + 17, 8));
        d.setCommEye(Cobol.text(Field.alphanumeric(s, base + 25, 4, false), CS));
        d.setCommCustno(Cobol.text(Field.alphanumeric(s, base + 29, 10, false), CS));
        d.setCommScode(Cobol.text(Field.alphanumeric(s, base + 39, 6, false), CS));
        d.setCommAccno(Cobol.num(Field.zoned(s, base + 45, 8, 0, false, false, false), CS).intValue());
        d.setCommAccType(Cobol.text(Field.alphanumeric(s, base + 53, 8, false), CS));
        d.setCommIntRate(Cobol.num(Field.zoned(s, base + 61, 6, 2, false, false, false), CS));
        d.setCommOpened(Cobol.num(Field.zoned(s, base + 67, 8, 0, false, false, false), CS).intValue());
        d.setCommOverdraft(Cobol.num(Field.zoned(s, base + 75, 8, 0, false, false, false), CS).intValue());
        d.setCommLastStmtDt(Cobol.num(Field.zoned(s, base + 83, 8, 0, false, false, false), CS).intValue());
        d.setCommNextStmtDt(Cobol.num(Field.zoned(s, base + 91, 8, 0, false, false, false), CS).intValue());
        d.setCommAvailBal(Cobol.num(Field.zoned(s, base + 99, 12, 2, true, false, false), CS));
        d.setCommActualBal(Cobol.num(Field.zoned(s, base + 111, 12, 2, true, false, false), CS));
    }

    private InqacccuDfhcommarea out_InqacccuDfhcommarea(Storage s, int base) {
        InqacccuDfhcommarea d = new InqacccuDfhcommarea();
        fill_InqacccuDfhcommarea(d, s, base);
        return d;
    }


    private final AccountRepository accountRepository;
    private final DatasetResolver datasets;
    private final CobolFiles files;
    private final MainframeClock clock;

    public InqacccuService(AccountRepository accountRepository, DatasetResolver datasets, CobolFiles files, MainframeClock clock) {
        this.accountRepository = accountRepository;
        this.datasets = datasets;
        this.files = files;
        this.clock = clock;
    }

    /** WORKING-STORAGE (and every storage) as its VALUE clauses set it: each entry point starts from here. */
    private void initialState() {
        System.arraycopy(IMAGE_s_SORTCODE, 0, s_SORTCODE.bytes, 0, IMAGE_s_SORTCODE.length);
        System.arraycopy(IMAGE_s_HOST_ACCOUNT_ROW, 0, s_HOST_ACCOUNT_ROW.bytes, 0, IMAGE_s_HOST_ACCOUNT_ROW.length);
        System.arraycopy(IMAGE_s_EIBRCODE_NICE, 0, s_EIBRCODE_NICE.bytes, 0, IMAGE_s_EIBRCODE_NICE.length);
        System.arraycopy(IMAGE_s_SQLCA, 0, s_SQLCA.bytes, 0, IMAGE_s_SQLCA.length);
        System.arraycopy(IMAGE_s_WS_CICS_WORK_AREA, 0, s_WS_CICS_WORK_AREA.bytes, 0, IMAGE_s_WS_CICS_WORK_AREA.length);
        System.arraycopy(IMAGE_s_OUTPUT_DATA, 0, s_OUTPUT_DATA.bytes, 0, IMAGE_s_OUTPUT_DATA.length);
        System.arraycopy(IMAGE_s_RETURNED_DATA, 0, s_RETURNED_DATA.bytes, 0, IMAGE_s_RETURNED_DATA.length);
        System.arraycopy(IMAGE_s_DESIRED_KEY, 0, s_DESIRED_KEY.bytes, 0, IMAGE_s_DESIRED_KEY.length);
        System.arraycopy(IMAGE_s_DB2_DATE_REFORMAT, 0, s_DB2_DATE_REFORMAT.bytes, 0, IMAGE_s_DB2_DATE_REFORMAT.length);
        System.arraycopy(IMAGE_s_CUSTOMER_KY, 0, s_CUSTOMER_KY.bytes, 0, IMAGE_s_CUSTOMER_KY.length);
        System.arraycopy(IMAGE_s_SQLCODE_DISPLAY, 0, s_SQLCODE_DISPLAY.bytes, 0, IMAGE_s_SQLCODE_DISPLAY.length);
        System.arraycopy(IMAGE_s_MY_ABEND_CODE, 0, s_MY_ABEND_CODE.bytes, 0, IMAGE_s_MY_ABEND_CODE.length);
        System.arraycopy(IMAGE_s_CUSTOMER_AREA, 0, s_CUSTOMER_AREA.bytes, 0, IMAGE_s_CUSTOMER_AREA.length);
        System.arraycopy(IMAGE_s_INQCUST_COMMAREA, 0, s_INQCUST_COMMAREA.bytes, 0, IMAGE_s_INQCUST_COMMAREA.length);
        System.arraycopy(IMAGE_s_WS_U_TIME, 0, s_WS_U_TIME.bytes, 0, IMAGE_s_WS_U_TIME.length);
        System.arraycopy(IMAGE_s_WS_ORIG_DATE, 0, s_WS_ORIG_DATE.bytes, 0, IMAGE_s_WS_ORIG_DATE.length);
        System.arraycopy(IMAGE_s_WS_ORIG_DATE_GRP_X, 0, s_WS_ORIG_DATE_GRP_X.bytes, 0, IMAGE_s_WS_ORIG_DATE_GRP_X.length);
        System.arraycopy(IMAGE_s_WS_TIME_DATA, 0, s_WS_TIME_DATA.bytes, 0, IMAGE_s_WS_TIME_DATA.length);
        System.arraycopy(IMAGE_s_ABNDINFO_REC, 0, s_ABNDINFO_REC.bytes, 0, IMAGE_s_ABNDINFO_REC.length);
        System.arraycopy(IMAGE_s_DFHCOMMAREA, 0, s_DFHCOMMAREA.bytes, 0, IMAGE_s_DFHCOMMAREA.length);
        System.arraycopy(IMAGE_s_DFHEIBLK, 0, s_DFHEIBLK.bytes, 0, IMAGE_s_DFHEIBLK.length);
        System.arraycopy(IMAGE_s_GG_RETURN_CODE, 0, s_GG_RETURN_CODE.bytes, 0, IMAGE_s_GG_RETURN_CODE.length);
        f16_EIBRCODE_FIRST = " ";
        f17_EIBRCODE_SECOND = " ";
        f18_EIBRCODE_THIRD = " ";
        f19_EIBRCODE_FOURTH = " ";
        f20_EIBRCODE_FIFTH = " ";
        f21_EIBRCODE_SIXTH = " ";
        f48_EXIT_BROWSE_LOOP = "N";
        f51_ACCOUNT_EYE_CATCHER = "    ";
        f52_ACCOUNT_CUST_NO = new BigDecimal("0");
        f54_ACCOUNT_SORT_CODE = new BigDecimal("0");
        f55_ACCOUNT_NUMBER = new BigDecimal("0");
        f56_ACCOUNT_TYPE = "        ";
        f57_ACCOUNT_INTEREST_RATE = new BigDecimal("0");
        f63_ACCOUNT_OVERDRAFT_LIMIT = new BigDecimal("0");
        f74_ACCOUNT_AVAILABLE_BALANCE = new BigDecimal("0");
        f75_ACCOUNT_ACTUAL_BALANCE = new BigDecimal("0");
        f77_RETURNED_EYE_CATCHER = "    ";
        f78_RETURNED_CUST_NO = new BigDecimal("0");
        f80_RETURNED_SORT_CODE = new BigDecimal("0");
        f81_RETURNED_NUMBER = new BigDecimal("0");
        f82_RETURNED_TYPE = "        ";
        f83_RETURNED_INTEREST_RATE = new BigDecimal("0");
        f84_RETURNED_OPENED = new BigDecimal("0");
        f85_RETURNED_OVERDRAFT_LIMIT = new BigDecimal("0");
        f86_RETURNED_LAST_STMT_DATE = new BigDecimal("0");
        f87_RETURNED_NEXT_STMT_DATE = new BigDecimal("0");
        f88_RETURNED_AVAILABLE_BALANCE = new BigDecimal("0");
        f89_RETURNED_ACTUAL_BALANCE = new BigDecimal("0");
        f91_DESIRED_KEY_CUSTOMER = new BigDecimal("0");
        f92_DESIRED_KEY_SORTCODE = new BigDecimal("0");
        f99_DATA_STORE_TYPE = " ";
        f100_DB2_EXIT_LOOP = " ";
        f101_FETCH_DATA_CNT = 0L;
        f102_WS_CUST_ALT_KEY_LEN = 10L;
        f104_REQUIRED_SORT_CODE = new BigDecimal("0");
        f105_REQUIRED_ACC_NUM = new BigDecimal("0");
        f108_WS_STORM_DRAIN = "N";
        f109_STORM_DRAIN_CONDITION = "                    ";
        f112_CUSTOMER_EYECATCHER = "    ";
        f114_CUSTOMER_SORTCODE = new BigDecimal("0");
        f116_CUSTOMER_NAME = "                                                            ";
        f117_CUSTOMER_ADDRESS = "                                                                                                                                                                ";
        f123_CUSTOMER_CREDIT_SCORE = new BigDecimal("0");
        f156_WS_ORIG_DATE_DD_X = "  ";
        f158_WS_ORIG_DATE_MM_X = "  ";
        f160_WS_ORIG_DATE_YYYY_X = "    ";
        f167_WS_ABEND_PGM = "ABNDPROC";
        Cobol.moveFigurative(Figurative.ZEROS, f47_WS_CICS_RESP_DISPLAY, CS);
    }

    /** The program run on its own (no JCL step, no CICS task, no caller): the PROCEDURE DIVISION from its
     *  initial storage; RETURN-CODE. */
    public int runProgram() {
        initialState();
        resetPerform();
        try {
            perform(0, 23);
        } catch (Goback g) {
            // the program ended
        }
        return Cobol.num(f246_GG_RETURN_CODE, CS).intValue();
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
            Cobol.move(task.transid(), f217_EIBTRNID, CS);
            Cobol.move(task.termid() == null ? "" : task.termid(), f219_EIBTRMID, CS);
            Cobol.store(f218_EIBTASKN, BigDecimal.valueOf(task.taskNumber()), false, CS);
            java.time.LocalDateTime now = task.now();
            Cobol.store(f216_EIBDATE, BigDecimal.valueOf((now.getYear() - 1900) * 1000L + now.getDayOfYear()), false, CS);
            Cobol.store(f215_EIBTIME, BigDecimal.valueOf(now.getHour() * 10000L + now.getMinute() * 100L + now.getSecond()), false, CS);
            switch (task.aid() == null ? "" : task.aid()) {
                default -> { }
            }
            Object ca = task.hasCommarea() ? task.commarea(Object.class) : null;
            int calen = 0;
            if (ca instanceof InqacccuDfhcommarea x) {
                in_InqacccuDfhcommarea(x, s_DFHCOMMAREA, 0);
                caBack = () -> fill_InqacccuDfhcommarea(x, s_DFHCOMMAREA, 0);
                calen = DetCics.eibCalen(task, 1985);
            } else if (ca instanceof AbndprocDfhcommarea x) {
                in_AbndprocDfhcommarea(x, s_DFHCOMMAREA, 0);
                caBack = () -> fill_AbndprocDfhcommarea(x, s_DFHCOMMAREA, 0);
                calen = DetCics.eibCalen(task, 681);
            } else if (ca instanceof InqcustDfhcommarea x) {
                in_InqcustDfhcommarea(x, s_DFHCOMMAREA, 0);
                caBack = () -> fill_InqcustDfhcommarea(x, s_DFHCOMMAREA, 0);
                calen = DetCics.eibCalen(task, 269);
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
            Cobol.store(f222_EIBCALEN, BigDecimal.valueOf(calen), false, CS);
            try {
                try {
                    perform(0, 23);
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

    public InqacccuDfhcommarea handleLink(InqacccuDfhcommarea request) {
        CicsTask.Region region = CicsTask.region();
        CicsTask task = region.linked("INQACCCU", request);
        region.run(task, "INQACCCU", this::runTask);
        return request;
    }

    public InqacccuDfhcommarea handleLink(InqacccuDfhcommarea request, byte[] area) {
        CicsTask.Region region = CicsTask.region();
        CicsTask task = region.linked("INQACCCU", request, area);
        region.run(task, "INQACCCU", this::runTask);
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
                perform(0, 23);
            } catch (Goback g) {
                // the program ended
            }
            return Cobol.num(f246_GG_RETURN_CODE, CS).intValue();
        } finally {
            Cobol.swapTruncBinary(truncBefore);
            Cobol.swapNumprocPfd(pfdBefore);
        }
    }

    @Override
    protected int paragraphCount() { return 24; }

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
            default: throw new IllegalStateException("paragraph " + i);
        }
    }

    /** PREMIERE. */
    private int p0() {

        return 1;
    }

    /** A010. */
    private int p1() {
        // MOVE 'N' TO COMM-SUCCESS
        Cobol.move("N", f185_COMM_SUCCESS, CS);
        // MOVE '0' TO COMM-FAIL-CODE
        Cobol.move("0", f186_COMM_FAIL_CODE, CS);
        // EXEC CICS HANDLE ABEND LABEL(ABEND-HANDLING) END-EXEC
        task.handleAbend("ABEND-HANDLING");
        // MOVE SORTCODE TO REQUIRED-SORT-CODE OF CUSTOMER-KY
        f104_REQUIRED_SORT_CODE = Cobol.zoned(Cobol.num(f1_SORTCODE, CS), 6, 0, false, false, CS);
        // PERFORM CUSTOMER-CHECK
        perform(18, 20);
        // IF CUSTOMER-FOUND = 'N'
        if (Cobol.compare(f187_CUSTOMER_FOUND, "N", CS) == 0) {
            // MOVE 'N' TO COMM-SUCCESS
            Cobol.move("N", f185_COMM_SUCCESS, CS);
            // MOVE '1' TO COMM-FAIL-CODE
            Cobol.move("1", f186_COMM_FAIL_CODE, CS);
            // PERFORM GET-ME-OUT-OF-HERE
            perform(9, 11);
        }
        // PERFORM READ-ACCOUNT-DB2
        perform(3, 5);
        // PERFORM GET-ME-OUT-OF-HERE
        perform(9, 11);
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
        // MOVE CUSTOMER-NUMBER IN DFHCOMMAREA TO HV-ACCOUNT-CUST-NO
        Cobol.move(f184_CUSTOMER_NUMBER, f4_HV_ACCOUNT_CUST_NO, CS);
        // MOVE SORTCODE TO HV-ACCOUNT-SORTCODE
        Cobol.move(f1_SORTCODE, f5_HV_ACCOUNT_SORTCODE, CS);
        // EXEC SQL OPEN ACC-CURSOR END-EXEC
        java.util.Map<String, Object> sqlParams1 = new java.util.HashMap<>();
        sqlParams1.put("hvAccountCustNo", DetSql.charIn(f4_HV_ACCOUNT_CUST_NO, CS));
        sqlParams1.put("hvAccountSortcode", DetSql.charIn(f5_HV_ACCOUNT_SORTCODE, CS));
        DetSql.open(f22_SQLCA, "INQACCCU:246", "ACC-CURSOR", () -> accountRepository.cursorAccCursorL74Inqacccu(sqlParams1), CS);
        task.planned("SQL", "INQACCCU:246");
        String exit2 = task.abendExit();
        if (exit2 != null) return GOTO | paragraph(exit2);
        if (task.ended()) throw abended();
        // MOVE SQLCODE TO SQLCODE-DISPLAY
        Cobol.move(f25_SQLCODE, f106_SQLCODE_DISPLAY, CS);
        // IF SQLCODE NOT = 0
        if (!(Cobol.num(f25_SQLCODE, CS).compareTo(D0) == 0)) {
            // MOVE SQLCODE TO SQLCODE-DISPLAY
            Cobol.move(f25_SQLCODE, f106_SQLCODE_DISPLAY, CS);
            // PERFORM CHECK-FOR-STORM-DRAIN-DB2
            perform(12, 14);
            // MOVE 'N' TO COMM-SUCCESS
            Cobol.move("N", f185_COMM_SUCCESS, CS);
            // MOVE 'N' TO CUSTOMER-FOUND
            Cobol.move("N", f187_CUSTOMER_FOUND, CS);
            // MOVE '2' TO COMM-FAIL-CODE
            Cobol.move("2", f186_COMM_FAIL_CODE, CS);
            // MOVE ZERO TO NUMBER-OF-ACCOUNTS
            Cobol.moveFigurative(Figurative.ZEROS, f183_NUMBER_OF_ACCOUNTS, CS);
            // EXEC CICS SYNCPOINT ROLLBACK RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
            int[] planned3 = task.planned("ROLLBACK", "-");
            if (planned3[0] == 0) task.rollback();
            Cobol.store(f243_EIBRESP, BigDecimal.valueOf(planned3[0]), false, CS);
            Cobol.store(f244_EIBRESP2, BigDecimal.valueOf(planned3[1]), false, CS);
            Cobol.store(f45_WS_CICS_RESP, BigDecimal.valueOf(planned3[0]), false, CS);
            Cobol.store(f46_WS_CICS_RESP2, BigDecimal.valueOf(planned3[1]), false, CS);
            // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
            if (!(Cobol.num(f45_WS_CICS_RESP, CS).compareTo(D0) == 0)) {
                // INITIALIZE ABNDINFO-REC
                Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f168_ABNDINFO_REC.storage(), f168_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f168_ABNDINFO_REC.storage(), f168_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f168_ABNDINFO_REC.storage(), f168_ABNDINFO_REC.offset() + 12, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f168_ABNDINFO_REC.storage(), f168_ABNDINFO_REC.offset() + 20, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f168_ABNDINFO_REC.storage(), f168_ABNDINFO_REC.offset() + 24, 10, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f168_ABNDINFO_REC.storage(), f168_ABNDINFO_REC.offset() + 34, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f168_ABNDINFO_REC.storage(), f168_ABNDINFO_REC.offset() + 42, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f168_ABNDINFO_REC.storage(), f168_ABNDINFO_REC.offset() + 46, 8, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f168_ABNDINFO_REC.storage(), f168_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f168_ABNDINFO_REC.storage(), f168_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f168_ABNDINFO_REC.storage(), f168_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f168_ABNDINFO_REC.storage(), f168_ABNDINFO_REC.offset() + 81, 600, false), CS);
                // MOVE EIBRESP TO ABND-RESPCODE
                Cobol.move(f243_EIBRESP, f178_ABND_RESPCODE, CS);
                // MOVE EIBRESP2 TO ABND-RESP2CODE
                Cobol.move(f244_EIBRESP2, f179_ABND_RESP2CODE, CS);
                // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
                DetCics.putText(f172_ABND_APPLID, task.assignApplid(), CS);
                // MOVE EIBTASKN TO ABND-TASKNO-KEY
                Cobol.move(f218_EIBTASKN, f171_ABND_TASKNO_KEY, CS);
                // MOVE EIBTRNID TO ABND-TRANID
                Cobol.move(f217_EIBTRNID, f173_ABND_TRANID, CS);
                // PERFORM POPULATE-TIME-DATE
                perform(21, 23);
                // MOVE WS-ORIG-DATE TO ABND-DATE
                Cobol.move(f148_WS_ORIG_DATE, f174_ABND_DATE, CS);
                // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
                Cobol.string(f175_ABND_TIME, null, CS, Cobol.StringPart.size(f164_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f165_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f165_WS_TIME_NOW_GRP_MM));
                // MOVE WS-U-TIME TO ABND-UTIME-KEY
                Cobol.move(f147_WS_U_TIME, f170_ABND_UTIME_KEY, CS);
                // MOVE 'HROL' TO ABND-CODE
                Cobol.move("HROL", f176_ABND_CODE, CS);
                // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
                DetCics.putText(f177_ABND_PROGRAM, "INQACCCU", CS);
                // MOVE ZEROS TO ABND-SQLCODE
                Cobol.moveFigurative(Figurative.ZEROS, f180_ABND_SQLCODE, CS);
                // STRING 'RAD010 - Unable to perform Synpoint Rollback' DELIMITED BY SIZE, '. Possible Integrity issue following DB2 ' DELIMITED BY SIZE, 'CURSOR OPEN' 
                Cobol.string(f181_ABND_FREEFORM, null, CS, Cobol.StringPart.size("RAD010 - Unable to perform Synpoint Rollback", CS), Cobol.StringPart.size(". Possible Integrity issue following DB2 ", CS), Cobol.StringPart.size("CURSOR OPEN", CS), Cobol.StringPart.size("EIBRESP=", CS), Cobol.StringPart.size(f178_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f179_ABND_RESP2CODE));
                // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
                Storage cw6 = Cobol.commarea(f168_ABNDINFO_REC, 681);
                AbndprocDfhcommarea ca5 = out_AbndprocDfhcommarea(Cobol.commarea(f168_ABNDINFO_REC, 681), 0);
                String lr4 = task.link(f167_WS_ABEND_PGM.strip(), ca5, 681, cw6.bytes);
                if ("NORMAL".equals(lr4)) {
                    if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca5, cw6, 0); }
                    Cobol.commareaBack(cw6, f168_ABNDINFO_REC);
                }
                String exit7 = task.abendExit();
                if (exit7 != null) return GOTO | paragraph(exit7);
                if (task.ended()) throw abended();
                Cobol.store(f243_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr4)), false, CS);
                Cobol.store(f244_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
                if (DetCics.resp(lr4) != 0) {
                    int to = condition(DetCics.condition(DetCics.resp(lr4)));
                    if (to >= 0) return GOTO | to;
                }
                // DISPLAY 'INQACCCU: Unable to perform Synpoint Rollback' '. Possible Integrity issue following DB2 CURSOR OPEN' ' SQLCODE=' SQLCODE-DISPLAY ',RESP=' WS
                Sysout.display("INQACCCU: Unable to perform Synpoint Rollback", ". Possible Integrity issue following DB2 CURSOR OPEN", " SQLCODE=", Cobol.displayText(f106_SQLCODE_DISPLAY, CS), ",RESP=", Cobol.displayText(f45_WS_CICS_RESP, CS), ",RESP2=", Cobol.displayText(f46_WS_CICS_RESP2, CS));
                // EXEC CICS ABEND ABCODE ('HROL') CANCEL END-EXEC
                String exit8 = task.abendCancel("HROL".strip());
                if (exit8 == null) throw abended();
                if (true) return GOTO | paragraph(exit8);
            }
            // GO TO RAD999
            if (true) return GOTO | 5;
        }
        // PERFORM FETCH-DATA
        perform(6, 8);
        // EXEC SQL CLOSE ACC-CURSOR END-EXEC
        DetSql.close(f22_SQLCA, "INQACCCU:348", "ACC-CURSOR", CS);
        task.planned("SQL", "INQACCCU:348");
        String exit10 = task.abendExit();
        if (exit10 != null) return GOTO | paragraph(exit10);
        if (task.ended()) throw abended();
        // IF SQLCODE NOT = 0
        if (!(Cobol.num(f25_SQLCODE, CS).compareTo(D0) == 0)) {
            // MOVE SQLCODE TO SQLCODE-DISPLAY
            Cobol.move(f25_SQLCODE, f106_SQLCODE_DISPLAY, CS);
            // DISPLAY 'Failure when attempting to close the DB2 CURSOR' ' ACC-CURSOR. With SQL code=' SQLCODE-DISPLAY
            Sysout.display("Failure when attempting to close the DB2 CURSOR", " ACC-CURSOR. With SQL code=", Cobol.displayText(f106_SQLCODE_DISPLAY, CS));
            // PERFORM CHECK-FOR-STORM-DRAIN-DB2
            perform(12, 14);
            // MOVE 'N' TO COMM-SUCCESS
            Cobol.move("N", f185_COMM_SUCCESS, CS);
            // MOVE 'N' TO CUSTOMER-FOUND
            Cobol.move("N", f187_CUSTOMER_FOUND, CS);
            // MOVE '4' TO COMM-FAIL-CODE
            Cobol.move("4", f186_COMM_FAIL_CODE, CS);
            // EXEC CICS SYNCPOINT ROLLBACK RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
            int[] planned11 = task.planned("ROLLBACK", "-");
            if (planned11[0] == 0) task.rollback();
            Cobol.store(f243_EIBRESP, BigDecimal.valueOf(planned11[0]), false, CS);
            Cobol.store(f244_EIBRESP2, BigDecimal.valueOf(planned11[1]), false, CS);
            Cobol.store(f45_WS_CICS_RESP, BigDecimal.valueOf(planned11[0]), false, CS);
            Cobol.store(f46_WS_CICS_RESP2, BigDecimal.valueOf(planned11[1]), false, CS);
            // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
            if (!(Cobol.num(f45_WS_CICS_RESP, CS).compareTo(D0) == 0)) {
                // INITIALIZE ABNDINFO-REC
                Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f168_ABNDINFO_REC.storage(), f168_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f168_ABNDINFO_REC.storage(), f168_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f168_ABNDINFO_REC.storage(), f168_ABNDINFO_REC.offset() + 12, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f168_ABNDINFO_REC.storage(), f168_ABNDINFO_REC.offset() + 20, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f168_ABNDINFO_REC.storage(), f168_ABNDINFO_REC.offset() + 24, 10, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f168_ABNDINFO_REC.storage(), f168_ABNDINFO_REC.offset() + 34, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f168_ABNDINFO_REC.storage(), f168_ABNDINFO_REC.offset() + 42, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f168_ABNDINFO_REC.storage(), f168_ABNDINFO_REC.offset() + 46, 8, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f168_ABNDINFO_REC.storage(), f168_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f168_ABNDINFO_REC.storage(), f168_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f168_ABNDINFO_REC.storage(), f168_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f168_ABNDINFO_REC.storage(), f168_ABNDINFO_REC.offset() + 81, 600, false), CS);
                // MOVE EIBRESP TO ABND-RESPCODE
                Cobol.move(f243_EIBRESP, f178_ABND_RESPCODE, CS);
                // MOVE EIBRESP2 TO ABND-RESP2CODE
                Cobol.move(f244_EIBRESP2, f179_ABND_RESP2CODE, CS);
                // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
                DetCics.putText(f172_ABND_APPLID, task.assignApplid(), CS);
                // MOVE EIBTASKN TO ABND-TASKNO-KEY
                Cobol.move(f218_EIBTASKN, f171_ABND_TASKNO_KEY, CS);
                // MOVE EIBTRNID TO ABND-TRANID
                Cobol.move(f217_EIBTRNID, f173_ABND_TRANID, CS);
                // PERFORM POPULATE-TIME-DATE
                perform(21, 23);
                // MOVE WS-ORIG-DATE TO ABND-DATE
                Cobol.move(f148_WS_ORIG_DATE, f174_ABND_DATE, CS);
                // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
                Cobol.string(f175_ABND_TIME, null, CS, Cobol.StringPart.size(f164_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f165_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f165_WS_TIME_NOW_GRP_MM));
                // MOVE WS-U-TIME TO ABND-UTIME-KEY
                Cobol.move(f147_WS_U_TIME, f170_ABND_UTIME_KEY, CS);
                // MOVE 'HROL' TO ABND-CODE
                Cobol.move("HROL", f176_ABND_CODE, CS);
                // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
                DetCics.putText(f177_ABND_PROGRAM, "INQACCCU", CS);
                // MOVE ZEROS TO ABND-SQLCODE
                Cobol.moveFigurative(Figurative.ZEROS, f180_ABND_SQLCODE, CS);
                // STRING 'RAD010(2)- Unable to perform Syncpoint' DELIMITED BY SIZE, 'Rollback. Possible Integrity issue following' DELIMITED BY SIZE, 'CURSOR CLOSE' DE
                Cobol.string(f181_ABND_FREEFORM, null, CS, Cobol.StringPart.size("RAD010(2)- Unable to perform Syncpoint", CS), Cobol.StringPart.size("Rollback. Possible Integrity issue following", CS), Cobol.StringPart.size("CURSOR CLOSE", CS), Cobol.StringPart.size("EIBRESP=", CS), Cobol.StringPart.size(f178_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f179_ABND_RESP2CODE));
                // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
                Storage cw14 = Cobol.commarea(f168_ABNDINFO_REC, 681);
                AbndprocDfhcommarea ca13 = out_AbndprocDfhcommarea(Cobol.commarea(f168_ABNDINFO_REC, 681), 0);
                String lr12 = task.link(f167_WS_ABEND_PGM.strip(), ca13, 681, cw14.bytes);
                if ("NORMAL".equals(lr12)) {
                    if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca13, cw14, 0); }
                    Cobol.commareaBack(cw14, f168_ABNDINFO_REC);
                }
                String exit15 = task.abendExit();
                if (exit15 != null) return GOTO | paragraph(exit15);
                if (task.ended()) throw abended();
                Cobol.store(f243_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr12)), false, CS);
                Cobol.store(f244_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
                if (DetCics.resp(lr12) != 0) {
                    int to = condition(DetCics.condition(DetCics.resp(lr12)));
                    if (to >= 0) return GOTO | to;
                }
                // DISPLAY 'INQACCCU:Unable to perform Synpoint ROLLBACK' '. Possible Integrity issue following ' 'DB2 CURSOR OPEN SQLCODE=' SQLCODE-DISPLAY ',RESP=' WS-
                Sysout.display("INQACCCU:Unable to perform Synpoint ROLLBACK", ". Possible Integrity issue following ", "DB2 CURSOR OPEN SQLCODE=", Cobol.displayText(f106_SQLCODE_DISPLAY, CS), ",RESP=", Cobol.displayText(f45_WS_CICS_RESP, CS), ",RESP2=", Cobol.displayText(f46_WS_CICS_RESP2, CS));
                // EXEC CICS ABEND ABCODE ('HROL') CANCEL END-EXEC
                String exit16 = task.abendCancel("HROL".strip());
                if (exit16 == null) throw abended();
                if (true) return GOTO | paragraph(exit16);
            }
            // GO TO RAD999
            if (true) return GOTO | 5;
        }
        // MOVE 'Y' TO COMM-SUCCESS
        Cobol.move("Y", f185_COMM_SUCCESS, CS);
        return 5;
    }

    /** RAD999. */
    private int p5() {
        // EXIT
        return 6;
    }

    /** FETCH-DATA. */
    private int p6() {

        return 7;
    }

    /** FD010. */
    private int p7() {
        // MOVE ZERO TO NUMBER-OF-ACCOUNTS
        Cobol.moveFigurative(Figurative.ZEROS, f183_NUMBER_OF_ACCOUNTS, CS);
        // PERFORM UNTIL SQLCODE NOT = 0 OR NUMBER-OF-ACCOUNTS = 20
        while (!((!(Cobol.num(f25_SQLCODE, CS).compareTo(D0) == 0) || Cobol.num(f183_NUMBER_OF_ACCOUNTS, CS).compareTo(D20) == 0))) {
            // EXEC SQL FETCH FROM ACC-CURSOR INTO :HV-ACCOUNT-EYECATCHER, :HV-ACCOUNT-CUST-NO, :HV-ACCOUNT-SORTCODE, :HV-ACCOUNT-ACC-NO, :HV-ACCOUNT-ACC-TYPE, :HV-A
            java.util.Map<String, Object> sqlRow18 = DetSql.fetch(f22_SQLCA, "INQACCCU:466", "ACC-CURSOR", CS);
            if (sqlRow18 != null) {
                DetSql.into(f22_SQLCA, sqlRow18, "XXXXXNXNXXNN", new Field[] {f3_HV_ACCOUNT_EYECATCHER, f4_HV_ACCOUNT_CUST_NO, f5_HV_ACCOUNT_SORTCODE, f6_HV_ACCOUNT_ACC_NO, f7_HV_ACCOUNT_ACC_TYPE, f8_HV_ACCOUNT_INT_RATE, f9_HV_ACCOUNT_OPENED, f10_HV_ACCOUNT_OVERDRAFT_LIM, f11_HV_ACCOUNT_LAST_STMT, f12_HV_ACCOUNT_NEXT_STMT, f13_HV_ACCOUNT_AVAIL_BAL, f14_HV_ACCOUNT_ACTUAL_BAL}, new Field[] {null, null, null, null, null, null, null, null, null, null, null, null}, null, CS);
            }
            task.planned("SQL", "INQACCCU:466");
            String exit19 = task.abendExit();
            if (exit19 != null) return GOTO | paragraph(exit19);
            if (task.ended()) throw abended();
            // IF SQLCODE = +100
            if (Cobol.num(f25_SQLCODE, CS).compareTo(D100) == 0) {
                // MOVE 'Y' TO COMM-SUCCESS
                Cobol.move("Y", f185_COMM_SUCCESS, CS);
                // GO TO FD999
                if (true) return GOTO | 8;
            }
            // IF SQLCODE NOT = 0
            if (!(Cobol.num(f25_SQLCODE, CS).compareTo(D0) == 0)) {
                // MOVE SQLCODE TO SQLCODE-DISPLAY
                Cobol.move(f25_SQLCODE, f106_SQLCODE_DISPLAY, CS);
                // DISPLAY 'Failure when attempting to FETCH from the' ' DB2 CURSOR ACC-CURSOR. With SQL code=' SQLCODE-DISPLAY
                Sysout.display("Failure when attempting to FETCH from the", " DB2 CURSOR ACC-CURSOR. With SQL code=", Cobol.displayText(f106_SQLCODE_DISPLAY, CS));
                // PERFORM CHECK-FOR-STORM-DRAIN-DB2
                perform(12, 14);
                // MOVE 'N' TO COMM-SUCCESS
                Cobol.move("N", f185_COMM_SUCCESS, CS);
                // MOVE 'N' TO CUSTOMER-FOUND
                Cobol.move("N", f187_CUSTOMER_FOUND, CS);
                // MOVE ZERO TO NUMBER-OF-ACCOUNTS
                Cobol.moveFigurative(Figurative.ZEROS, f183_NUMBER_OF_ACCOUNTS, CS);
                // MOVE '3' TO COMM-FAIL-CODE
                Cobol.move("3", f186_COMM_FAIL_CODE, CS);
                // EXEC CICS SYNCPOINT ROLLBACK RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
                int[] planned20 = task.planned("ROLLBACK", "-");
                if (planned20[0] == 0) task.rollback();
                Cobol.store(f243_EIBRESP, BigDecimal.valueOf(planned20[0]), false, CS);
                Cobol.store(f244_EIBRESP2, BigDecimal.valueOf(planned20[1]), false, CS);
                Cobol.store(f45_WS_CICS_RESP, BigDecimal.valueOf(planned20[0]), false, CS);
                Cobol.store(f46_WS_CICS_RESP2, BigDecimal.valueOf(planned20[1]), false, CS);
                // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
                if (!(Cobol.num(f45_WS_CICS_RESP, CS).compareTo(D0) == 0)) {
                    // INITIALIZE ABNDINFO-REC
                    Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f168_ABNDINFO_REC.storage(), f168_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
                    Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f168_ABNDINFO_REC.storage(), f168_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
                    Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f168_ABNDINFO_REC.storage(), f168_ABNDINFO_REC.offset() + 12, 8, false), CS);
                    Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f168_ABNDINFO_REC.storage(), f168_ABNDINFO_REC.offset() + 20, 4, false), CS);
                    Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f168_ABNDINFO_REC.storage(), f168_ABNDINFO_REC.offset() + 24, 10, false), CS);
                    Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f168_ABNDINFO_REC.storage(), f168_ABNDINFO_REC.offset() + 34, 8, false), CS);
                    Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f168_ABNDINFO_REC.storage(), f168_ABNDINFO_REC.offset() + 42, 4, false), CS);
                    Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f168_ABNDINFO_REC.storage(), f168_ABNDINFO_REC.offset() + 46, 8, false), CS);
                    Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f168_ABNDINFO_REC.storage(), f168_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
                    Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f168_ABNDINFO_REC.storage(), f168_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
                    Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f168_ABNDINFO_REC.storage(), f168_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
                    Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f168_ABNDINFO_REC.storage(), f168_ABNDINFO_REC.offset() + 81, 600, false), CS);
                    // MOVE EIBRESP TO ABND-RESPCODE
                    Cobol.move(f243_EIBRESP, f178_ABND_RESPCODE, CS);
                    // MOVE EIBRESP2 TO ABND-RESP2CODE
                    Cobol.move(f244_EIBRESP2, f179_ABND_RESP2CODE, CS);
                    // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
                    DetCics.putText(f172_ABND_APPLID, task.assignApplid(), CS);
                    // MOVE EIBTASKN TO ABND-TASKNO-KEY
                    Cobol.move(f218_EIBTASKN, f171_ABND_TASKNO_KEY, CS);
                    // MOVE EIBTRNID TO ABND-TRANID
                    Cobol.move(f217_EIBTRNID, f173_ABND_TRANID, CS);
                    // PERFORM POPULATE-TIME-DATE
                    perform(21, 23);
                    // MOVE WS-ORIG-DATE TO ABND-DATE
                    Cobol.move(f148_WS_ORIG_DATE, f174_ABND_DATE, CS);
                    // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
                    Cobol.string(f175_ABND_TIME, null, CS, Cobol.StringPart.size(f164_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f165_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f165_WS_TIME_NOW_GRP_MM));
                    // MOVE WS-U-TIME TO ABND-UTIME-KEY
                    Cobol.move(f147_WS_U_TIME, f170_ABND_UTIME_KEY, CS);
                    // MOVE 'HROL' TO ABND-CODE
                    Cobol.move("HROL", f176_ABND_CODE, CS);
                    // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
                    DetCics.putText(f177_ABND_PROGRAM, "INQACCCU", CS);
                    // MOVE ZEROS TO ABND-SQLCODE
                    Cobol.moveFigurative(Figurative.ZEROS, f180_ABND_SQLCODE, CS);
                    // STRING 'FD010 - Unable to perform Syncpoint' DELIMITED BY SIZE, 'Rollback. Possible Integrity issue following' DELIMITED BY SIZE, 'DB2 FETCH' DELIMITE
                    Cobol.string(f181_ABND_FREEFORM, null, CS, Cobol.StringPart.size("FD010 - Unable to perform Syncpoint", CS), Cobol.StringPart.size("Rollback. Possible Integrity issue following", CS), Cobol.StringPart.size("DB2 FETCH", CS), Cobol.StringPart.size("EIBRESP=", CS), Cobol.StringPart.size(f178_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f179_ABND_RESP2CODE));
                    // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
                    Storage cw23 = Cobol.commarea(f168_ABNDINFO_REC, 681);
                    AbndprocDfhcommarea ca22 = out_AbndprocDfhcommarea(Cobol.commarea(f168_ABNDINFO_REC, 681), 0);
                    String lr21 = task.link(f167_WS_ABEND_PGM.strip(), ca22, 681, cw23.bytes);
                    if ("NORMAL".equals(lr21)) {
                        if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca22, cw23, 0); }
                        Cobol.commareaBack(cw23, f168_ABNDINFO_REC);
                    }
                    String exit24 = task.abendExit();
                    if (exit24 != null) return GOTO | paragraph(exit24);
                    if (task.ended()) throw abended();
                    Cobol.store(f243_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr21)), false, CS);
                    Cobol.store(f244_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
                    if (DetCics.resp(lr21) != 0) {
                        int to = condition(DetCics.condition(DetCics.resp(lr21)));
                        if (to >= 0) return GOTO | to;
                    }
                    // DISPLAY 'INQACCCU: Unable to perform Syncpoint ' 'ROLLBACK. Possible Integrity issue following' ' DB2 FETCH. SQLCODE=' SQLCODE-DISPLAY ',RESP=' WS-CIC
                    Sysout.display("INQACCCU: Unable to perform Syncpoint ", "ROLLBACK. Possible Integrity issue following", " DB2 FETCH. SQLCODE=", Cobol.displayText(f106_SQLCODE_DISPLAY, CS), ",RESP=", Cobol.displayText(f45_WS_CICS_RESP, CS), ",RESP2=", Cobol.displayText(f46_WS_CICS_RESP2, CS));
                    // EXEC CICS ABEND ABCODE ('HROL') CANCEL END-EXEC
                    String exit25 = task.abendCancel("HROL".strip());
                    if (exit25 == null) throw abended();
                    if (true) return GOTO | paragraph(exit25);
                }
                // GO TO FD999
                if (true) return GOTO | 8;
            }
            // ADD 1 TO NUMBER-OF-ACCOUNTS GIVING NUMBER-OF-ACCOUNTS
            BigDecimal v26 = D1.add(Cobol.num(f183_NUMBER_OF_ACCOUNTS, CS));
            Cobol.store(f183_NUMBER_OF_ACCOUNTS, v26, false, CS);
            // MOVE HV-ACCOUNT-EYECATCHER TO COMM-EYE(NUMBER-OF-ACCOUNTS)
            Cobol.move(f3_HV_ACCOUNT_EYECATCHER, f190_COMM_EYE.at(Cobol.num(f183_NUMBER_OF_ACCOUNTS, CS).intValue(), 98), CS);
            // MOVE HV-ACCOUNT-CUST-NO TO COMM-CUSTNO(NUMBER-OF-ACCOUNTS)
            Cobol.move(f4_HV_ACCOUNT_CUST_NO, f191_COMM_CUSTNO.at(Cobol.num(f183_NUMBER_OF_ACCOUNTS, CS).intValue(), 98), CS);
            // MOVE HV-ACCOUNT-SORTCODE TO COMM-SCODE(NUMBER-OF-ACCOUNTS)
            Cobol.move(f5_HV_ACCOUNT_SORTCODE, f192_COMM_SCODE.at(Cobol.num(f183_NUMBER_OF_ACCOUNTS, CS).intValue(), 98), CS);
            // MOVE HV-ACCOUNT-ACC-NO TO COMM-ACCNO(NUMBER-OF-ACCOUNTS)
            Cobol.move(f6_HV_ACCOUNT_ACC_NO, f193_COMM_ACCNO.at(Cobol.num(f183_NUMBER_OF_ACCOUNTS, CS).intValue(), 98), CS);
            // MOVE HV-ACCOUNT-ACC-TYPE TO COMM-ACC-TYPE(NUMBER-OF-ACCOUNTS)
            Cobol.move(f7_HV_ACCOUNT_ACC_TYPE, f194_COMM_ACC_TYPE.at(Cobol.num(f183_NUMBER_OF_ACCOUNTS, CS).intValue(), 98), CS);
            // MOVE HV-ACCOUNT-INT-RATE TO COMM-INT-RATE(NUMBER-OF-ACCOUNTS)
            Cobol.move(f8_HV_ACCOUNT_INT_RATE, f195_COMM_INT_RATE.at(Cobol.num(f183_NUMBER_OF_ACCOUNTS, CS).intValue(), 98), CS);
            // MOVE HV-ACCOUNT-OPENED TO DB2-DATE-REFORMAT
            Cobol.move(f9_HV_ACCOUNT_OPENED, f93_DB2_DATE_REFORMAT, CS);
            // STRING DB2-DATE-REF-DAY DB2-DATE-REF-MNTH DB2-DATE-REF-YR DELIMITED BY SIZE INTO COMM-OPENED(NUMBER-OF-ACCOUNTS)
            Cobol.string(f196_COMM_OPENED.at(Cobol.num(f183_NUMBER_OF_ACCOUNTS, CS).intValue(), 98), null, CS, Cobol.StringPart.size(f98_DB2_DATE_REF_DAY), Cobol.StringPart.size(f96_DB2_DATE_REF_MNTH), Cobol.StringPart.size(f94_DB2_DATE_REF_YR));
            // MOVE HV-ACCOUNT-OVERDRAFT-LIM TO COMM-OVERDRAFT(NUMBER-OF-ACCOUNTS)
            Cobol.move(f10_HV_ACCOUNT_OVERDRAFT_LIM, f201_COMM_OVERDRAFT.at(Cobol.num(f183_NUMBER_OF_ACCOUNTS, CS).intValue(), 98), CS);
            // MOVE HV-ACCOUNT-LAST-STMT TO DB2-DATE-REFORMAT
            Cobol.move(f11_HV_ACCOUNT_LAST_STMT, f93_DB2_DATE_REFORMAT, CS);
            // STRING DB2-DATE-REF-DAY DB2-DATE-REF-MNTH DB2-DATE-REF-YR DELIMITED BY SIZE INTO COMM-LAST-STMT-DT(NUMBER-OF-ACCOUNTS)
            Cobol.string(f202_COMM_LAST_STMT_DT.at(Cobol.num(f183_NUMBER_OF_ACCOUNTS, CS).intValue(), 98), null, CS, Cobol.StringPart.size(f98_DB2_DATE_REF_DAY), Cobol.StringPart.size(f96_DB2_DATE_REF_MNTH), Cobol.StringPart.size(f94_DB2_DATE_REF_YR));
            // MOVE HV-ACCOUNT-NEXT-STMT TO DB2-DATE-REFORMAT
            Cobol.move(f12_HV_ACCOUNT_NEXT_STMT, f93_DB2_DATE_REFORMAT, CS);
            // STRING DB2-DATE-REF-DAY DB2-DATE-REF-MNTH DB2-DATE-REF-YR DELIMITED BY SIZE INTO COMM-NEXT-STMT-DT(NUMBER-OF-ACCOUNTS)
            Cobol.string(f207_COMM_NEXT_STMT_DT.at(Cobol.num(f183_NUMBER_OF_ACCOUNTS, CS).intValue(), 98), null, CS, Cobol.StringPart.size(f98_DB2_DATE_REF_DAY), Cobol.StringPart.size(f96_DB2_DATE_REF_MNTH), Cobol.StringPart.size(f94_DB2_DATE_REF_YR));
            // MOVE HV-ACCOUNT-ACTUAL-BAL TO COMM-ACTUAL-BAL(NUMBER-OF-ACCOUNTS)
            Cobol.move(f14_HV_ACCOUNT_ACTUAL_BAL, f213_COMM_ACTUAL_BAL.at(Cobol.num(f183_NUMBER_OF_ACCOUNTS, CS).intValue(), 98), CS);
            // MOVE HV-ACCOUNT-AVAIL-BAL TO COMM-AVAIL-BAL(NUMBER-OF-ACCOUNTS)
            Cobol.move(f13_HV_ACCOUNT_AVAIL_BAL, f212_COMM_AVAIL_BAL.at(Cobol.num(f183_NUMBER_OF_ACCOUNTS, CS).intValue(), 98), CS);
        }
        return 8;
    }

    /** FD999. */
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
        // GOBACK
        if (true) throw new Goback();
        return 11;
    }

    /** GMOFH999. */
    private int p11() {
        // EXIT
        return 12;
    }

    /** CHECK-FOR-STORM-DRAIN-DB2. */
    private int p12() {

        return 13;
    }

    /** CFSDD010. */
    private int p13() {
        // EVALUATE SQLCODE
        if ((Cobol.num(f25_SQLCODE, CS).compareTo(D923) == 0)) {
            // MOVE 'DB2 Connection lost ' TO STORM-DRAIN-CONDITION
            f109_STORM_DRAIN_CONDITION = "DB2 Connection lost ";
        } else if (true) {
            // MOVE 'Not Storm Drain ' TO STORM-DRAIN-CONDITION
            f109_STORM_DRAIN_CONDITION = "Not Storm Drain     ";
        }
        // IF STORM-DRAIN-CONDITION NOT EQUAL 'Not Storm Drain '
        if (!(f109_STORM_DRAIN_CONDITION.equals("Not Storm Drain     "))) {
            // DISPLAY 'INQACCCU: Check-For-Storm-Drain-DB2: Storm ' 'Drain condition (' STORM-DRAIN-CONDITION ') ' 'has been met (' SQLCODE-DISPLAY ').'
            Sysout.display("INQACCCU: Check-For-Storm-Drain-DB2: Storm ", "Drain condition (", f109_STORM_DRAIN_CONDITION, ") ", "has been met (", Cobol.displayText(f106_SQLCODE_DISPLAY, CS), ").");
        } else {
            // CONTINUE
        }
        return 14;
    }

    /** CFSDD999. */
    private int p14() {
        // EXIT
        return 15;
    }

    /** ABEND-HANDLING. */
    private int p15() {

        return 16;
    }

    /** AH010. */
    private int p16() {
        // EXEC CICS ASSIGN ABCODE(MY-ABEND-CODE) END-EXEC
        DetCics.putText(f107_MY_ABEND_CODE, task.abcode(), CS);
        // EVALUATE MY-ABEND-CODE
        if ((Cobol.compare(f107_MY_ABEND_CODE, "AD2Z", CS) == 0)) {
            // MOVE SQLCODE TO SQLCODE-DISPLAY
            Cobol.move(f25_SQLCODE, f106_SQLCODE_DISPLAY, CS);
            // DISPLAY 'DB2 DEADLOCK DETECTED IN INQACCCU, SQLCODE=' SQLCODE-DISPLAY
            Sysout.display("DB2 DEADLOCK DETECTED IN INQACCCU, SQLCODE=", Cobol.displayText(f106_SQLCODE_DISPLAY, CS));
            // DISPLAY 'DB2 DEADLOCK FOR ACCOUNT ' HV-ACCOUNT-ACC-NO
            Sysout.display("DB2 DEADLOCK FOR ACCOUNT ", Cobol.displayText(f6_HV_ACCOUNT_ACC_NO, CS));
            // DISPLAY 'SQLSTATE=' SQLSTATE ',SQLERRMC=' sqlerrmc(1:sqlerrmL) ',sqlerrd(1)=' sqlerrd(1) ',sqlerrd(2)=' sqlerrd(2) ',sqlerrd(3)=' sqlerrd(3) ',sqlerrd
            Sysout.display("SQLSTATE=", Cobol.displayText(f43_SQLSTATE, CS), ",SQLERRMC=", Cobol.displayText(f28_SQLERRMC.ref(1, Integer.valueOf(Cobol.num(f27_SQLERRML, CS).intValue())), CS), ",sqlerrd(1)=", Cobol.displayText(f30_SQLERRD.at(1, 4), CS), ",sqlerrd(2)=", Cobol.displayText(f30_SQLERRD.at(2, 4), CS), ",sqlerrd(3)=", Cobol.displayText(f30_SQLERRD.at(3, 4), CS), ",sqlerrd(4)=", Cobol.displayText(f30_SQLERRD.at(4, 4), CS), ",sqlerrd(5)=", Cobol.displayText(f30_SQLERRD.at(5, 4), CS), ",sqlerrd(6)=", Cobol.displayText(f30_SQLERRD.at(6, 4), CS));
        } else if ((Cobol.compare(f107_MY_ABEND_CODE, "AFCR", CS) == 0) || (Cobol.compare(f107_MY_ABEND_CODE, "AFCS", CS) == 0) || (Cobol.compare(f107_MY_ABEND_CODE, "AFCT", CS) == 0)) {
            // MOVE 'Y' TO WS-STORM-DRAIN
            f108_WS_STORM_DRAIN = "Y";
            // DISPLAY 'INQACCCU: Check-For-Storm-Drain-VSAM: Storm ' 'Drain condition (Abend ' MY-ABEND-CODE ') ' 'has been met.'
            Sysout.display("INQACCCU: Check-For-Storm-Drain-VSAM: Storm ", "Drain condition (Abend ", Cobol.displayText(f107_MY_ABEND_CODE, CS), ") ", "has been met.");
            // EXEC CICS SYNCPOINT ROLLBACK RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
            int[] planned27 = task.planned("ROLLBACK", "-");
            if (planned27[0] == 0) task.rollback();
            Cobol.store(f243_EIBRESP, BigDecimal.valueOf(planned27[0]), false, CS);
            Cobol.store(f244_EIBRESP2, BigDecimal.valueOf(planned27[1]), false, CS);
            Cobol.store(f45_WS_CICS_RESP, BigDecimal.valueOf(planned27[0]), false, CS);
            Cobol.store(f46_WS_CICS_RESP2, BigDecimal.valueOf(planned27[1]), false, CS);
            // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
            if (!(Cobol.num(f45_WS_CICS_RESP, CS).compareTo(D0) == 0)) {
                // INITIALIZE ABNDINFO-REC
                Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f168_ABNDINFO_REC.storage(), f168_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f168_ABNDINFO_REC.storage(), f168_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f168_ABNDINFO_REC.storage(), f168_ABNDINFO_REC.offset() + 12, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f168_ABNDINFO_REC.storage(), f168_ABNDINFO_REC.offset() + 20, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f168_ABNDINFO_REC.storage(), f168_ABNDINFO_REC.offset() + 24, 10, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f168_ABNDINFO_REC.storage(), f168_ABNDINFO_REC.offset() + 34, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f168_ABNDINFO_REC.storage(), f168_ABNDINFO_REC.offset() + 42, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f168_ABNDINFO_REC.storage(), f168_ABNDINFO_REC.offset() + 46, 8, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f168_ABNDINFO_REC.storage(), f168_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f168_ABNDINFO_REC.storage(), f168_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f168_ABNDINFO_REC.storage(), f168_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f168_ABNDINFO_REC.storage(), f168_ABNDINFO_REC.offset() + 81, 600, false), CS);
                // MOVE EIBRESP TO ABND-RESPCODE
                Cobol.move(f243_EIBRESP, f178_ABND_RESPCODE, CS);
                // MOVE EIBRESP2 TO ABND-RESP2CODE
                Cobol.move(f244_EIBRESP2, f179_ABND_RESP2CODE, CS);
                // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
                DetCics.putText(f172_ABND_APPLID, task.assignApplid(), CS);
                // MOVE EIBTASKN TO ABND-TASKNO-KEY
                Cobol.move(f218_EIBTASKN, f171_ABND_TASKNO_KEY, CS);
                // MOVE EIBTRNID TO ABND-TRANID
                Cobol.move(f217_EIBTRNID, f173_ABND_TRANID, CS);
                // PERFORM POPULATE-TIME-DATE
                perform(21, 23);
                // MOVE WS-ORIG-DATE TO ABND-DATE
                Cobol.move(f148_WS_ORIG_DATE, f174_ABND_DATE, CS);
                // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
                Cobol.string(f175_ABND_TIME, null, CS, Cobol.StringPart.size(f164_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f165_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f165_WS_TIME_NOW_GRP_MM));
                // MOVE WS-U-TIME TO ABND-UTIME-KEY
                Cobol.move(f147_WS_U_TIME, f170_ABND_UTIME_KEY, CS);
                // MOVE 'HROL' TO ABND-CODE
                Cobol.move("HROL", f176_ABND_CODE, CS);
                // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
                DetCics.putText(f177_ABND_PROGRAM, "INQACCCU", CS);
                // MOVE 0 TO ABND-SQLCODE
                Cobol.move(D0, f180_ABND_SQLCODE, CS);
                // STRING 'AH010 -Unable to perform SYNCPOINT ' DELIMITED BY SIZE, 'ROLLBACK' DELIMITED BY SIZE, ' Possible integrity issue following VSAM RLS ' DELIMITE
                Cobol.string(f181_ABND_FREEFORM, null, CS, Cobol.StringPart.size("AH010 -Unable to perform SYNCPOINT ", CS), Cobol.StringPart.size("ROLLBACK", CS), Cobol.StringPart.size(" Possible integrity issue following VSAM RLS ", CS), Cobol.StringPart.size(" abend.", CS), Cobol.StringPart.size("EIBRESP=", CS), Cobol.StringPart.size(f178_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f179_ABND_RESP2CODE));
                // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
                Storage cw30 = Cobol.commarea(f168_ABNDINFO_REC, 681);
                AbndprocDfhcommarea ca29 = out_AbndprocDfhcommarea(Cobol.commarea(f168_ABNDINFO_REC, 681), 0);
                String lr28 = task.link(f167_WS_ABEND_PGM.strip(), ca29, 681, cw30.bytes);
                if ("NORMAL".equals(lr28)) {
                    if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca29, cw30, 0); }
                    Cobol.commareaBack(cw30, f168_ABNDINFO_REC);
                }
                String exit31 = task.abendExit();
                if (exit31 != null) return GOTO | paragraph(exit31);
                if (task.ended()) throw abended();
                Cobol.store(f243_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr28)), false, CS);
                Cobol.store(f244_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
                if (DetCics.resp(lr28) != 0) {
                    int to = condition(DetCics.condition(DetCics.resp(lr28)));
                    if (to >= 0) return GOTO | to;
                }
                // DISPLAY 'INQACCC: Unable to perform Syncpoint.' ' Rollback. Possible Integrity issue following ' ' VSAM RLS abend RESP CODE=' WS-CICS-RESP ' RESP2 COD
                Sysout.display("INQACCC: Unable to perform Syncpoint.", " Rollback. Possible Integrity issue following ", " VSAM RLS abend RESP CODE=", Cobol.displayText(f45_WS_CICS_RESP, CS), " RESP2 CODE=", Cobol.displayText(f46_WS_CICS_RESP2, CS));
                // EXEC CICS ABEND ABCODE ('HROL') CANCEL END-EXEC
                String exit32 = task.abendCancel("HROL".strip());
                if (exit32 == null) throw abended();
                if (true) return GOTO | paragraph(exit32);
            }
            // MOVE 'N' TO COMM-SUCCESS
            Cobol.move("N", f185_COMM_SUCCESS, CS);
            // EXEC CICS RETURN END-EXEC
            caBack.run();
            task.returnTransid(null, null);
            if (true) throw new Goback();
        }
        // IF WS-STORM-DRAIN = 'N'
        if (f108_WS_STORM_DRAIN.equals("N")) {
            // EXEC CICS ABEND ABCODE( MY-ABEND-CODE) NODUMP CANCEL END-EXEC
            String exit33 = task.abendCancel(Cobol.text(f107_MY_ABEND_CODE, CS).strip());
            if (exit33 == null) throw abended();
            if (true) return GOTO | paragraph(exit33);
        }
        return 17;
    }

    /** AH999. */
    private int p17() {
        // EXIT
        return 18;
    }

    /** CUSTOMER-CHECK. */
    private int p18() {

        return 19;
    }

    /** CC010. */
    private int p19() {
        // IF CUSTOMER-NUMBER IN DFHCOMMAREA = ZERO
        if (Cobol.cmpNum(f184_CUSTOMER_NUMBER, CS).compareTo(BigDecimal.ZERO) == 0) {
            // MOVE 'N' TO CUSTOMER-FOUND
            Cobol.move("N", f187_CUSTOMER_FOUND, CS);
            // MOVE ZERO TO NUMBER-OF-ACCOUNTS
            Cobol.moveFigurative(Figurative.ZEROS, f183_NUMBER_OF_ACCOUNTS, CS);
            // GO TO CC999
            if (true) return GOTO | 20;
        }
        // IF CUSTOMER-NUMBER IN DFHCOMMAREA = '9999999999'
        if (Cobol.compare(f184_CUSTOMER_NUMBER, "9999999999", CS) == 0) {
            // MOVE 'N' TO CUSTOMER-FOUND
            Cobol.move("N", f187_CUSTOMER_FOUND, CS);
            // MOVE ZERO TO NUMBER-OF-ACCOUNTS
            Cobol.moveFigurative(Figurative.ZEROS, f183_NUMBER_OF_ACCOUNTS, CS);
            // GO TO CC999
            if (true) return GOTO | 20;
        }
        // INITIALIZE INQCUST-COMMAREA
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f129_INQCUST_COMMAREA.storage(), f129_INQCUST_COMMAREA.offset() + 0, 4, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f129_INQCUST_COMMAREA.storage(), f129_INQCUST_COMMAREA.offset() + 4, 6, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f129_INQCUST_COMMAREA.storage(), f129_INQCUST_COMMAREA.offset() + 10, 10, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f129_INQCUST_COMMAREA.storage(), f129_INQCUST_COMMAREA.offset() + 20, 60, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f129_INQCUST_COMMAREA.storage(), f129_INQCUST_COMMAREA.offset() + 80, 160, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f129_INQCUST_COMMAREA.storage(), f129_INQCUST_COMMAREA.offset() + 240, 2, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f129_INQCUST_COMMAREA.storage(), f129_INQCUST_COMMAREA.offset() + 242, 2, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f129_INQCUST_COMMAREA.storage(), f129_INQCUST_COMMAREA.offset() + 244, 4, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f129_INQCUST_COMMAREA.storage(), f129_INQCUST_COMMAREA.offset() + 248, 3, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f129_INQCUST_COMMAREA.storage(), f129_INQCUST_COMMAREA.offset() + 251, 2, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f129_INQCUST_COMMAREA.storage(), f129_INQCUST_COMMAREA.offset() + 253, 2, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f129_INQCUST_COMMAREA.storage(), f129_INQCUST_COMMAREA.offset() + 255, 4, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f129_INQCUST_COMMAREA.storage(), f129_INQCUST_COMMAREA.offset() + 259, 1, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f129_INQCUST_COMMAREA.storage(), f129_INQCUST_COMMAREA.offset() + 260, 1, false), CS);
        Cobol.moveFigurative(Figurative.LOW_VALUES, Field.group(f129_INQCUST_COMMAREA.storage(), f129_INQCUST_COMMAREA.offset() + 261, 8), CS);
        // MOVE CUSTOMER-NUMBER IN DFHCOMMAREA TO INQCUST-CUSTNO
        Cobol.move(f184_CUSTOMER_NUMBER, f132_INQCUST_CUSTNO, CS);
        // EXEC CICS LINK PROGRAM('INQCUST ') COMMAREA(INQCUST-COMMAREA) END-EXEC
        Storage cw36 = Cobol.commarea(f129_INQCUST_COMMAREA, 269);
        InqcustDfhcommarea ca35 = out_InqcustDfhcommarea(Cobol.commarea(f129_INQCUST_COMMAREA, 269), 0);
        String lr34 = task.link("INQCUST ".strip(), ca35, 269, cw36.bytes);
        if ("NORMAL".equals(lr34)) {
            if (!task.linkAreaBack()) { in_InqcustDfhcommarea(ca35, cw36, 0); }
            Cobol.commareaBack(cw36, f129_INQCUST_COMMAREA);
        }
        String exit37 = task.abendExit();
        if (exit37 != null) return GOTO | paragraph(exit37);
        if (task.ended()) throw abended();
        Cobol.store(f243_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr34)), false, CS);
        Cobol.store(f244_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
        if (DetCics.resp(lr34) != 0) {
            int to = condition(DetCics.condition(DetCics.resp(lr34)));
            if (to >= 0) return GOTO | to;
        }
        // IF INQCUST-INQ-SUCCESS = 'Y'
        if (Cobol.compare(f144_INQCUST_INQ_SUCCESS, "Y", CS) == 0) {
            // MOVE 'Y' TO CUSTOMER-FOUND
            Cobol.move("Y", f187_CUSTOMER_FOUND, CS);
        } else {
            // MOVE 'N' TO CUSTOMER-FOUND
            Cobol.move("N", f187_CUSTOMER_FOUND, CS);
            // MOVE ZERO TO NUMBER-OF-ACCOUNTS
            Cobol.moveFigurative(Figurative.ZEROS, f183_NUMBER_OF_ACCOUNTS, CS);
        }
        return 20;
    }

    /** CC999. */
    private int p20() {
        // EXIT
        return 21;
    }

    /** POPULATE-TIME-DATE. */
    private int p21() {

        return 22;
    }

    /** PTD010. */
    private int p22() {
        // EXEC CICS ASKTIME ABSTIME(WS-U-TIME) END-EXEC
        Cobol.store(f147_WS_U_TIME, BigDecimal.valueOf(task.asktime()), false, CS);
        // EXEC CICS FORMATTIME ABSTIME(WS-U-TIME) DDMMYYYY(WS-ORIG-DATE) TIME(WS-TIME-NOW) DATESEP END-EXEC
        Cobol.move(CicsTask.formatDate(Cobol.num(f147_WS_U_TIME, CS).longValue(), "DDMMYYYY", "/"), f148_WS_ORIG_DATE, CS);
        Cobol.move(CicsTask.formatTime(Cobol.num(f147_WS_U_TIME, CS).longValue(), ""), f162_WS_TIME_NOW, CS);
        return 23;
    }

    /** PTD999. */
    private int p23() {
        // EXIT
        return 24;
    }

}
