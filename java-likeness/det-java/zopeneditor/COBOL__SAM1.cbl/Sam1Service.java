// gitgalaxy-det-port: COBOL SAM1 (SAM1.cbl), translated by rule, statement for statement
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
import com.gitgalaxy.modernized.cobolrt.Accept;
import com.gitgalaxy.modernized.cobolrt.CobolProfile;
import com.gitgalaxy.modernized.cobolrt.Funcs;
import com.gitgalaxy.modernized.cobolrt.DetProgram;
import com.gitgalaxy.modernized.cobolrt.Hole;
import com.gitgalaxy.modernized.cobolrt.Storage;
import com.gitgalaxy.modernized.entity.vsam.CobolRecords;
import java.math.BigDecimal;
import java.nio.charset.Charset;
import java.util.Base64;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * SAM1: a deterministic port (gitgalaxy/tools/cobol_to_java/det). Storage is the program's own bytes;
 * each statement is the runtime's (cobolrt) rule for it; untranslated statements throw Hole.
 * Statements: 163, translated 151, holes 12.
 */
@Service
public class Sam1Service extends DetProgram implements Sam1ServicePort {

    private static final Charset CS = Cobol.recordCharset(CobolRecords.charset());
    public static final String COBOLRT_VERSION = "0.1.0";
    public static final CobolProfile PROFILE = new CobolProfile(CobolProfile.TruncMode.STD, CobolProfile.NumprocMode.NOPFD, CobolProfile.ArithMode.COMPAT, false, false, false, "IBM037", CobolProfile.ZonedataMode.PFD);
    private static final BigDecimal D1 = new BigDecimal("1");
    private static final BigDecimal D0 = new BigDecimal("0");
    private static final BigDecimal D12 = new BigDecimal("12");
    private static final BigDecimal D16 = new BigDecimal("16");
    private final Cobol.Dc DC_1 = new Cobol.Dc("1");

    private static final byte[] IMAGE_s_CUST_REC = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_CSTOUT_REC = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_TRANSACTION_RECORD = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_REPORT_RECORD = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_SYSTEM_DATE_AND_TIME = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDAwMDAwMDA="));
    private static final byte[] IMAGE_s_REPORT_TOTALS = Base64.getDecoder().decode(String.join("",
            "AAAAAAwAAAAADAAAAAAMAAAAAAwAAAAADAAAAAAMAAAAAAwAAAAADAAAAAAMAAAAAAwAAAAADAAAAAAMAAAAAAwAAAAADA=="));
    private static final byte[] IMAGE_s_WS_FIELDS = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgTk5OICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAAAAAAAAAAAAAAAAAAMDAwMDAwMDAwMDAwMDAwU0FNMiAgICA="));
    private static final byte[] IMAGE_s_WORK_VARIABLES = Base64.getDecoder().decode(String.join("",
            "AAAAAAwAAAAA"));
    private static final byte[] IMAGE_s_WS_CUST_REC = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAwMDAwMDAwMDAwMDAwMCAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_WS_CUST_CONTACT_REC = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_ERR_MSG_BAD_TRAN = Base64.getDecoder().decode(String.join("",
            "RXJyb3IgUHJvY2Vzc2luZyBUcmFuc2FjdGlvbi4gICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_ERR_MSG_BAD_TRAN_2 = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_MSG_TRAN_SCALE_1 = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgMSAgICAxICAgIDIgICAgMiAgICAzICAgIDMgICAgNCAgICA0ICAgIDUgICAgNSAgICA2ICAgIDYgICAgNyAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_MSG_TRAN_SCALE_2 = Base64.getDecoder().decode(String.join("",
            "IFRyYW5zYWN0aW9uIFJlY29yZDogLi4uLjUuLi4uMC4uLi41Li4uLjAuLi4uNS4uLi4wLi4uLjUuLi4uMC4uLi41Li4uLjAuLi4uNS4uLi4wLi4uLjUuLi4uMCAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_RPT_HEADER1 = Base64.getDecoder().decode(String.join("",
            "Q1VTVE9NRVIgRklMRSBVUERBVEUgUkVQT1JUICAgICAgIERBVEU6IDAwLzAwLzAwIChtbS9kZC95eSkgICBUSU1FOiAwMDowMDowMCAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_RPT_TRAN_DETAIL1 = Base64.getDecoder().decode(String.join("",
            "ICAgICAgIFRyYW5zYWN0aW9uIHByb2Nlc3NlZDogICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_RPT_STATS_HDR1 = Base64.getDecoder().decode(String.join("",
            "VHJhbnNhY3Rpb24gVG90YWxzOiAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_RPT_STATS_HDR2 = Base64.getDecoder().decode(String.join("",
            "VHJhbnNhY3Rpb24gICAgICBOdW1iZXIgb2YgICAgICAgIE51bWJlciAgICAgICAgTnVtYmVyICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_RPT_STATS_HDR3 = Base64.getDecoder().decode(String.join("",
            "VHlwZSAgICAgICAgICBUcmFuc2FjdGlvbnMgICAgIFByb2Nlc3NlZCAgICAgIEluIEVycm9yICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_RPT_STATS_HDR4 = Base64.getDecoder().decode(String.join("",
            "LS0tLS0tLS0tLS0gICAtLS0tLS0tLS0tLS0gICAtLS0tLS0tLS0tLSAgIC0tLS0tLS0tLS0tICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_RPT_STATS_DETAIL = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_GG_RETURN_CODE = Base64.getDecoder().decode(String.join("",
            "AAA="));
    private final Storage s_CUST_REC = new Storage(IMAGE_s_CUST_REC.length);
    private final Storage s_CSTOUT_REC = new Storage(IMAGE_s_CSTOUT_REC.length);
    private final Storage s_TRANSACTION_RECORD = new Storage(IMAGE_s_TRANSACTION_RECORD.length);
    private final Storage s_REPORT_RECORD = new Storage(IMAGE_s_REPORT_RECORD.length);
    private final Storage s_SYSTEM_DATE_AND_TIME = new Storage(IMAGE_s_SYSTEM_DATE_AND_TIME.length);
    private final Storage s_REPORT_TOTALS = new Storage(IMAGE_s_REPORT_TOTALS.length);
    private final Storage s_WS_FIELDS = new Storage(IMAGE_s_WS_FIELDS.length);
    private final Storage s_WORK_VARIABLES = new Storage(IMAGE_s_WORK_VARIABLES.length);
    private final Storage s_WS_CUST_REC = new Storage(IMAGE_s_WS_CUST_REC.length);
    private final Storage s_WS_CUST_CONTACT_REC = new Storage(IMAGE_s_WS_CUST_CONTACT_REC.length);
    private final Storage s_ERR_MSG_BAD_TRAN = new Storage(IMAGE_s_ERR_MSG_BAD_TRAN.length);
    private final Storage s_ERR_MSG_BAD_TRAN_2 = new Storage(IMAGE_s_ERR_MSG_BAD_TRAN_2.length);
    private final Storage s_MSG_TRAN_SCALE_1 = new Storage(IMAGE_s_MSG_TRAN_SCALE_1.length);
    private final Storage s_MSG_TRAN_SCALE_2 = new Storage(IMAGE_s_MSG_TRAN_SCALE_2.length);
    private final Storage s_RPT_HEADER1 = new Storage(IMAGE_s_RPT_HEADER1.length);
    private final Storage s_RPT_TRAN_DETAIL1 = new Storage(IMAGE_s_RPT_TRAN_DETAIL1.length);
    private final Storage s_RPT_STATS_HDR1 = new Storage(IMAGE_s_RPT_STATS_HDR1.length);
    private final Storage s_RPT_STATS_HDR2 = new Storage(IMAGE_s_RPT_STATS_HDR2.length);
    private final Storage s_RPT_STATS_HDR3 = new Storage(IMAGE_s_RPT_STATS_HDR3.length);
    private final Storage s_RPT_STATS_HDR4 = new Storage(IMAGE_s_RPT_STATS_HDR4.length);
    private final Storage s_RPT_STATS_DETAIL = new Storage(IMAGE_s_RPT_STATS_DETAIL.length);
    private final Storage s_GG_RETURN_CODE = new Storage(IMAGE_s_GG_RETURN_CODE.length);

    private final Field custRec = Field.group(s_CUST_REC, 0, 387);
    private final Field custKey = Field.group(s_CUST_REC, 0, 6);
    private final Field custId = Field.alphanumeric(s_CUST_REC, 0, 5, false);
    private final Field custRecType = Field.alphanumeric(s_CUST_REC, 5, 1, false);
    private final Field custName = Field.alphanumeric(s_CUST_REC, 6, 17, false);
    private final Field custAcctBalance = Field.zoned(s_CUST_REC, 23, 9, 2, false, false, false);
    private final Field custOrdersYtd = Field.zoned(s_CUST_REC, 32, 5, 0, false, false, false);
    private final Field custAddr = Field.alphanumeric(s_CUST_REC, 37, 20, false);
    private final Field custCity = Field.alphanumeric(s_CUST_REC, 57, 14, false);
    private final Field custState = Field.alphanumeric(s_CUST_REC, 71, 2, false);
    private final Field custCountry = Field.alphanumeric(s_CUST_REC, 73, 11, false);
    private final Field custMonth = Field.zoned(s_CUST_REC, 84, 9, 2, false, false, false);
    private final Field custOccupation = Field.alphanumeric(s_CUST_REC, 192, 30, false);
    private final Field custNotes = Field.alphanumeric(s_CUST_REC, 222, 120, false);
    private final Field custData1 = Field.alphanumeric(s_CUST_REC, 342, 5, false);
    private final Field custData2 = Field.alphanumeric(s_CUST_REC, 347, 40, false);
    private final Field custContactRec = Field.group(s_CUST_REC, 0, 69);
    private final Field custContactKey = Field.group(s_CUST_REC, 0, 6);
    private final Field custContactId = Field.alphanumeric(s_CUST_REC, 0, 5, false);
    private final Field custContactRecType = Field.alphanumeric(s_CUST_REC, 5, 1, false);
    private final Field custContactName = Field.alphanumeric(s_CUST_REC, 6, 17, false);
    private final Field custDescription = Field.alphanumeric(s_CUST_REC, 23, 10, false);
    private final Field custContactInfo = Field.alphanumeric(s_CUST_REC, 33, 20, false);
    private final Field custData3 = Field.alphanumeric(s_CUST_REC, 53, 5, false);
    private final Field custData4 = Field.alphanumeric(s_CUST_REC, 58, 5, false);
    private final Field custData5 = Field.alphanumeric(s_CUST_REC, 63, 5, false);
    private final Field custData6 = Field.alphanumeric(s_CUST_REC, 68, 1, false);
    private final Field cstoutRec = Field.group(s_CSTOUT_REC, 0, 387);
    private final Field cstoutKey = Field.group(s_CSTOUT_REC, 0, 6);
    private final Field cstoutId = Field.alphanumeric(s_CSTOUT_REC, 0, 5, false);
    private final Field cstoutRecType = Field.alphanumeric(s_CSTOUT_REC, 5, 1, false);
    private final Field cstoutName = Field.alphanumeric(s_CSTOUT_REC, 6, 17, false);
    private final Field cstoutAcctBalance = Field.zoned(s_CSTOUT_REC, 23, 9, 2, false, false, false);
    private final Field cstoutOrdersYtd = Field.zoned(s_CSTOUT_REC, 32, 5, 0, false, false, false);
    private final Field cstoutAddr = Field.alphanumeric(s_CSTOUT_REC, 37, 20, false);
    private final Field cstoutCity = Field.alphanumeric(s_CSTOUT_REC, 57, 14, false);
    private final Field cstoutState = Field.alphanumeric(s_CSTOUT_REC, 71, 2, false);
    private final Field cstoutCountry = Field.alphanumeric(s_CSTOUT_REC, 73, 11, false);
    private final Field cstoutMonth = Field.zoned(s_CSTOUT_REC, 84, 9, 2, false, false, false);
    private final Field cstoutOccupation = Field.alphanumeric(s_CSTOUT_REC, 192, 30, false);
    private final Field cstoutNotes = Field.alphanumeric(s_CSTOUT_REC, 222, 120, false);
    private final Field cstoutData1 = Field.alphanumeric(s_CSTOUT_REC, 342, 5, false);
    private final Field cstoutData2 = Field.alphanumeric(s_CSTOUT_REC, 347, 40, false);
    private final Field cstoutContactRec = Field.group(s_CSTOUT_REC, 0, 69);
    private final Field cstoutContactKey = Field.group(s_CSTOUT_REC, 0, 6);
    private final Field cstoutContactId = Field.alphanumeric(s_CSTOUT_REC, 0, 5, false);
    private final Field cstoutContactRecType = Field.alphanumeric(s_CSTOUT_REC, 5, 1, false);
    private final Field cstoutContactName = Field.alphanumeric(s_CSTOUT_REC, 6, 17, false);
    private final Field cstoutDescription = Field.alphanumeric(s_CSTOUT_REC, 23, 10, false);
    private final Field cstoutContactInfo = Field.alphanumeric(s_CSTOUT_REC, 33, 20, false);
    private final Field cstoutData3 = Field.alphanumeric(s_CSTOUT_REC, 53, 5, false);
    private final Field cstoutData4 = Field.alphanumeric(s_CSTOUT_REC, 58, 5, false);
    private final Field cstoutData5 = Field.alphanumeric(s_CSTOUT_REC, 63, 5, false);
    private final Field cstoutData6 = Field.alphanumeric(s_CSTOUT_REC, 68, 1, false);
    private final Field transactionRecord = Field.group(s_TRANSACTION_RECORD, 0, 80);
    private final Field tranCode = Field.alphanumeric(s_TRANSACTION_RECORD, 0, 6, false);
    private final Field filler57 = Field.group(s_TRANSACTION_RECORD, 0, 6);
    private final Field tranComment = Field.alphanumeric(s_TRANSACTION_RECORD, 0, 1, false);
    private final Field filler59 = Field.alphanumeric(s_TRANSACTION_RECORD, 1, 5, false);
    private final Field filler60 = Field.alphanumeric(s_TRANSACTION_RECORD, 6, 1, false);
    private final Field tranParms = Field.group(s_TRANSACTION_RECORD, 7, 73);
    private final Field tranKey = Field.alphanumeric(s_TRANSACTION_RECORD, 7, 6, false);
    private final Field filler63 = Field.alphanumeric(s_TRANSACTION_RECORD, 13, 8, false);
    private final Field tranAction = Field.alphanumeric(s_TRANSACTION_RECORD, 21, 8, false);
    private final Field filler65 = Field.alphanumeric(s_TRANSACTION_RECORD, 29, 1, false);
    private final Field tranFieldName = Field.alphanumeric(s_TRANSACTION_RECORD, 30, 10, false);
    private final Field filler67 = Field.alphanumeric(s_TRANSACTION_RECORD, 40, 1, false);
    private final Field tranFieldSs = Field.zoned(s_TRANSACTION_RECORD, 41, 2, 0, false, false, false);
    private final Field filler69 = Field.alphanumeric(s_TRANSACTION_RECORD, 43, 1, false);
    private final Field tranUpdateData = Field.alphanumeric(s_TRANSACTION_RECORD, 44, 36, false);
    private final Field filler71 = Field.group(s_TRANSACTION_RECORD, 44, 36);
    private final Field tranUpdateNum = Field.zoned(s_TRANSACTION_RECORD, 44, 9, 2, false, false, false);
    private final Field filler73 = Field.alphanumeric(s_TRANSACTION_RECORD, 53, 27, false);
    private final Field filler74 = Field.group(s_TRANSACTION_RECORD, 44, 36);
    private final Field tranUpdateNumx = Field.group(s_TRANSACTION_RECORD, 44, 7);
    private final Field tranUpdateNumx1 = Field.alphanumeric(s_TRANSACTION_RECORD, 44, 1, false);
    private final Field tranUpdateNumx27 = Field.alphanumeric(s_TRANSACTION_RECORD, 45, 6, false);
    private final Field tranUpdateNumHh = Field.zoned(s_TRANSACTION_RECORD, 51, 2, 0, false, false, false);
    private final Field filler79 = Field.alphanumeric(s_TRANSACTION_RECORD, 53, 27, false);
    private final Field crunchParms = Field.group(s_TRANSACTION_RECORD, 7, 73);
    private final Field crunchKey = Field.alphanumeric(s_TRANSACTION_RECORD, 7, 6, false);
    private final Field filler82 = Field.alphanumeric(s_TRANSACTION_RECORD, 13, 1, false);
    private final Field crunchCpuLoops = Field.zoned(s_TRANSACTION_RECORD, 14, 9, 0, false, false, false);
    private final Field filler84 = Field.alphanumeric(s_TRANSACTION_RECORD, 23, 57, false);
    private final Field reportRecord = Field.alphanumeric(s_REPORT_RECORD, 0, 132, false);
    private final Field systemDateAndTime = Field.group(s_SYSTEM_DATE_AND_TIME, 0, 14);
    private final Field currentDate = Field.group(s_SYSTEM_DATE_AND_TIME, 0, 6);
    private final Field currentYear = Field.zoned(s_SYSTEM_DATE_AND_TIME, 0, 2, 0, false, false, false);
    private final Field currentMonth = Field.zoned(s_SYSTEM_DATE_AND_TIME, 2, 2, 0, false, false, false);
    private final Field currentDay = Field.zoned(s_SYSTEM_DATE_AND_TIME, 4, 2, 0, false, false, false);
    private final Field currentTime = Field.group(s_SYSTEM_DATE_AND_TIME, 6, 8);
    private final Field currentHour = Field.zoned(s_SYSTEM_DATE_AND_TIME, 6, 2, 0, false, false, false);
    private final Field currentMinute = Field.zoned(s_SYSTEM_DATE_AND_TIME, 8, 2, 0, false, false, false);
    private final Field currentSecond = Field.zoned(s_SYSTEM_DATE_AND_TIME, 10, 2, 0, false, false, false);
    private final Field currentHndsec = Field.zoned(s_SYSTEM_DATE_AND_TIME, 12, 2, 0, false, false, false);
    private final Field reportTotals = Field.group(s_REPORT_TOTALS, 0, 70);
    private final Field wsFields = Field.group(s_WS_FIELDS, 0, 98);
    private final Field wsTranfileStatus = Field.alphanumeric(s_WS_FIELDS, 4, 2, false);
    private final Field wsReportStatus = Field.alphanumeric(s_WS_FIELDS, 6, 2, false);
    private final Field workVariables = Field.group(s_WORK_VARIABLES, 0, 9);
    private final Field i = Field.packed(s_WORK_VARIABLES, 0, 9, 0, true);
    private final Field wsCustRec = Field.group(s_WS_CUST_REC, 0, 387);
    private final Field wsCustKey = Field.group(s_WS_CUST_REC, 0, 6);
    private final Field wsCustAcctBalance = Field.zoned(s_WS_CUST_REC, 23, 9, 2, false, false, false);
    private final Field wsCustOrdersYtd = Field.zoned(s_WS_CUST_REC, 32, 5, 0, false, false, false);
    private final Field wsCustMonth = Field.zoned(s_WS_CUST_REC, 84, 9, 2, false, false, false);
    private final Field wsCustContactRec = Field.group(s_WS_CUST_CONTACT_REC, 0, 69);
    private final Field wsCustContactKey = Field.group(s_WS_CUST_CONTACT_REC, 0, 6);
    private final Field errMsgBadTran = Field.group(s_ERR_MSG_BAD_TRAN, 0, 132);
    private final Field filler157 = Field.alphanumeric(s_ERR_MSG_BAD_TRAN, 0, 31, false);
    private final Field errMsgBadTran2 = Field.group(s_ERR_MSG_BAD_TRAN_2, 0, 132);
    private final Field filler161 = Field.alphanumeric(s_ERR_MSG_BAD_TRAN_2, 0, 21, false);
    private final Field filler163 = Field.alphanumeric(s_ERR_MSG_BAD_TRAN_2, 101, 31, false);
    private final Field msgTranScale1 = Field.group(s_MSG_TRAN_SCALE_1, 0, 132);
    private final Field filler165 = Field.alphanumeric(s_MSG_TRAN_SCALE_1, 0, 21, false);
    private final Field filler166 = Field.alphanumeric(s_MSG_TRAN_SCALE_1, 21, 35, false);
    private final Field filler167 = Field.alphanumeric(s_MSG_TRAN_SCALE_1, 56, 35, false);
    private final Field filler168 = Field.alphanumeric(s_MSG_TRAN_SCALE_1, 91, 41, false);
    private final Field msgTranScale2 = Field.group(s_MSG_TRAN_SCALE_2, 0, 132);
    private final Field filler170 = Field.alphanumeric(s_MSG_TRAN_SCALE_2, 0, 21, false);
    private final Field filler171 = Field.alphanumeric(s_MSG_TRAN_SCALE_2, 21, 35, false);
    private final Field filler172 = Field.alphanumeric(s_MSG_TRAN_SCALE_2, 56, 35, false);
    private final Field filler173 = Field.alphanumeric(s_MSG_TRAN_SCALE_2, 91, 41, false);
    private final Field rptHeader1 = Field.group(s_RPT_HEADER1, 0, 131);
    private final Field filler175 = Field.alphanumeric(s_RPT_HEADER1, 0, 40, false);
    private final Field filler177 = Field.alphanumeric(s_RPT_HEADER1, 42, 1, false);
    private final Field filler179 = Field.alphanumeric(s_RPT_HEADER1, 45, 1, false);
    private final Field filler181 = Field.alphanumeric(s_RPT_HEADER1, 48, 20, false);
    private final Field filler183 = Field.alphanumeric(s_RPT_HEADER1, 70, 1, false);
    private final Field filler185 = Field.alphanumeric(s_RPT_HEADER1, 73, 1, false);
    private final Field filler187 = Field.alphanumeric(s_RPT_HEADER1, 76, 55, false);
    private final Field rptTranDetail1 = Field.group(s_RPT_TRAN_DETAIL1, 0, 132);
    private final Field filler191 = Field.alphanumeric(s_RPT_TRAN_DETAIL1, 111, 21, false);
    private final Field rptStatsHdr1 = Field.group(s_RPT_STATS_HDR1, 0, 133);
    private final Field filler193 = Field.alphanumeric(s_RPT_STATS_HDR1, 0, 26, false);
    private final Field filler194 = Field.alphanumeric(s_RPT_STATS_HDR1, 26, 107, false);
    private final Field rptStatsHdr2 = Field.group(s_RPT_STATS_HDR2, 0, 133);
    private final Field filler196 = Field.alphanumeric(s_RPT_STATS_HDR2, 0, 26, false);
    private final Field filler197 = Field.alphanumeric(s_RPT_STATS_HDR2, 26, 28, false);
    private final Field filler198 = Field.alphanumeric(s_RPT_STATS_HDR2, 54, 79, false);
    private final Field rptStatsHdr3 = Field.group(s_RPT_STATS_HDR3, 0, 133);
    private final Field filler200 = Field.alphanumeric(s_RPT_STATS_HDR3, 0, 26, false);
    private final Field filler201 = Field.alphanumeric(s_RPT_STATS_HDR3, 26, 28, false);
    private final Field filler202 = Field.alphanumeric(s_RPT_STATS_HDR3, 54, 79, false);
    private final Field rptStatsHdr4 = Field.group(s_RPT_STATS_HDR4, 0, 133);
    private final Field filler204 = Field.alphanumeric(s_RPT_STATS_HDR4, 0, 26, false);
    private final Field filler205 = Field.alphanumeric(s_RPT_STATS_HDR4, 26, 28, false);
    private final Field filler206 = Field.alphanumeric(s_RPT_STATS_HDR4, 54, 79, false);
    private final Field rptStatsDetail = Field.group(s_RPT_STATS_DETAIL, 0, 133);
    private final Field filler209 = Field.alphanumeric(s_RPT_STATS_DETAIL, 10, 4, false);
    private final Field rptNumTrans = Field.numericEdited(s_RPT_STATS_DETAIL, 14, 11, "ZZZ,ZZZ,ZZ9", false);
    private final Field filler211 = Field.alphanumeric(s_RPT_STATS_DETAIL, 25, 3, false);
    private final Field rptNumTranProc = Field.numericEdited(s_RPT_STATS_DETAIL, 28, 11, "ZZZ,ZZZ,ZZ9", false);
    private final Field filler213 = Field.alphanumeric(s_RPT_STATS_DETAIL, 39, 3, false);
    private final Field rptNumTranErr = Field.numericEdited(s_RPT_STATS_DETAIL, 42, 11, "ZZZ,ZZZ,ZZ9", false);
    private final Field filler215 = Field.alphanumeric(s_RPT_STATS_DETAIL, 53, 80, false);
    private final Field ggReturnCode = Field.binary(s_GG_RETURN_CODE, 0, 4, 0, true, false);
    private BigDecimal numTranRecs;  // NUM-TRAN-RECS PIC S9(9) PACKED
    private BigDecimal numTranErrors;  // NUM-TRAN-ERRORS PIC S9(9) PACKED
    private BigDecimal numAddRequests;  // NUM-ADD-REQUESTS PIC S9(9) PACKED
    private BigDecimal numAddProcessed;  // NUM-ADD-PROCESSED PIC S9(9) PACKED
    private BigDecimal numUpdateRequests;  // NUM-UPDATE-REQUESTS PIC S9(9) PACKED
    private BigDecimal numUpdateProcessed;  // NUM-UPDATE-PROCESSED PIC S9(9) PACKED
    private BigDecimal numDeleteRequests;  // NUM-DELETE-REQUESTS PIC S9(9) PACKED
    private BigDecimal numDeleteProcessed;  // NUM-DELETE-PROCESSED PIC S9(9) PACKED
    private BigDecimal numCrunchRequests;  // NUM-CRUNCH-REQUESTS PIC S9(9) PACKED
    private BigDecimal numCrunchProcessed;  // NUM-CRUNCH-PROCESSED PIC S9(9) PACKED
    private BigDecimal numRptallRequests;  // NUM-RPTALL-REQUESTS PIC S9(9) PACKED
    private BigDecimal numRptallProcessed;  // NUM-RPTALL-PROCESSED PIC S9(9) PACKED
    private BigDecimal numGenRequests;  // NUM-GEN-REQUESTS PIC S9(9) PACKED
    private BigDecimal numGenProcessed;  // NUM-GEN-PROCESSED PIC S9(9) PACKED
    private String wsCustfileStatus;  // WS-CUSTFILE-STATUS PIC X(2)
    private String wsCustoutStatus;  // WS-CUSTOUT-STATUS PIC X(2)
    private String wsTranEof;  // WS-TRAN-EOF PIC X
    private String wsTranOk;  // WS-TRAN-OK PIC X
    private String wsCustFileOk;  // WS-CUST-FILE-OK PIC X
    private String wsCustFileEof;  // WS-CUST-FILE-EOF PIC X
    private String wsTranMsg;  // WS-TRAN-MSG PIC X(50)
    private String wsPrevTranKey;  // WS-PREV-TRAN-KEY PIC X(13)
    private BigDecimal incrCustId;  // INCR-CUST-ID PIC 9(5) DISPLAY
    private BigDecimal startCustId;  // START-CUST-ID PIC 9(5) DISPLAY
    private BigDecimal maxCustId;  // MAX-CUST-ID PIC 9(5) DISPLAY
    private String sam2;  // SAM2 PIC X(8)
    private long workNum;  // WORK-NUM PIC S9(8) BINARY
    private String wsCustId;  // WS-CUST-ID PIC X(5)
    private String wsCustRecType;  // WS-CUST-REC-TYPE PIC X
    private String wsCustName;  // WS-CUST-NAME PIC X(17)
    private String wsCustAddr;  // WS-CUST-ADDR PIC X(20)
    private String wsCustCity;  // WS-CUST-CITY PIC X(14)
    private String wsCustState;  // WS-CUST-STATE PIC X(02)
    private String wsCustCountry;  // WS-CUST-COUNTRY PIC X(11)
    private String wsCustOccupation;  // WS-CUST-OCCUPATION PIC X(30)
    private String wsCustNotes;  // WS-CUST-NOTES PIC X(120)
    private String wsCustData1;  // WS-CUST-DATA-1 PIC X(05)
    private String wsCustData2;  // WS-CUST-DATA-2 PIC X(40)
    private String wsCustContactId;  // WS-CUST-CONTACT-ID PIC X(5)
    private String wsCustContactRecType;  // WS-CUST-CONTACT-REC-TYPE PIC X
    private String wsCustContactName;  // WS-CUST-CONTACT-NAME PIC X(17)
    private String wsCustDescription;  // WS-CUST-DESCRIPTION PIC X(10)
    private String wsCustContactInfo;  // WS-CUST-CONTACT-INFO PIC X(20)
    private String wsCustData3;  // WS-CUST-DATA-3 PIC X(05)
    private String wsCustData4;  // WS-CUST-DATA-4 PIC X(05)
    private String wsCustData5;  // WS-CUST-DATA-5 PIC X(05)
    private String wsCustData6;  // WS-CUST-DATA-6 PIC X
    private String errMsgData1;  // ERR-MSG-DATA1 PIC X(35)
    private String errMsgData2;  // ERR-MSG-DATA2 PIC X(66)
    private String errMsgData3;  // ERR-MSG-DATA3 PIC X(80)
    private String rptTranMsg1;  // RPT-TRAN-MSG1 PIC X(31)
    private String rptTranRecord;  // RPT-TRAN-RECORD PIC X(80)
    private String rptTran;  // RPT-TRAN PIC X(10)
    /** WS-CUST-REC's bytes, its typed fields written into them first. */
    private Field pack_wsCustRec() {
        Cobol.putText(Field.alphanumeric(s_WS_CUST_REC, 0, 5, false), wsCustId, CS);
        Cobol.putText(Field.alphanumeric(s_WS_CUST_REC, 5, 1, false), wsCustRecType, CS);
        Cobol.putText(Field.alphanumeric(s_WS_CUST_REC, 6, 17, false), wsCustName, CS);
        Cobol.putText(Field.alphanumeric(s_WS_CUST_REC, 37, 20, false), wsCustAddr, CS);
        Cobol.putText(Field.alphanumeric(s_WS_CUST_REC, 57, 14, false), wsCustCity, CS);
        Cobol.putText(Field.alphanumeric(s_WS_CUST_REC, 71, 2, false), wsCustState, CS);
        Cobol.putText(Field.alphanumeric(s_WS_CUST_REC, 73, 11, false), wsCustCountry, CS);
        Cobol.putText(Field.alphanumeric(s_WS_CUST_REC, 192, 30, false), wsCustOccupation, CS);
        Cobol.putText(Field.alphanumeric(s_WS_CUST_REC, 222, 120, false), wsCustNotes, CS);
        Cobol.putText(Field.alphanumeric(s_WS_CUST_REC, 342, 5, false), wsCustData1, CS);
        Cobol.putText(Field.alphanumeric(s_WS_CUST_REC, 347, 40, false), wsCustData2, CS);
        return wsCustRec;
    }

    /** WS-CUST-REC's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_wsCustRec() {
        wsCustId = Cobol.text(Field.alphanumeric(s_WS_CUST_REC, 0, 5, false), CS);
        wsCustRecType = Cobol.text(Field.alphanumeric(s_WS_CUST_REC, 5, 1, false), CS);
        wsCustName = Cobol.text(Field.alphanumeric(s_WS_CUST_REC, 6, 17, false), CS);
        wsCustAddr = Cobol.text(Field.alphanumeric(s_WS_CUST_REC, 37, 20, false), CS);
        wsCustCity = Cobol.text(Field.alphanumeric(s_WS_CUST_REC, 57, 14, false), CS);
        wsCustState = Cobol.text(Field.alphanumeric(s_WS_CUST_REC, 71, 2, false), CS);
        wsCustCountry = Cobol.text(Field.alphanumeric(s_WS_CUST_REC, 73, 11, false), CS);
        wsCustOccupation = Cobol.text(Field.alphanumeric(s_WS_CUST_REC, 192, 30, false), CS);
        wsCustNotes = Cobol.text(Field.alphanumeric(s_WS_CUST_REC, 222, 120, false), CS);
        wsCustData1 = Cobol.text(Field.alphanumeric(s_WS_CUST_REC, 342, 5, false), CS);
        wsCustData2 = Cobol.text(Field.alphanumeric(s_WS_CUST_REC, 347, 40, false), CS);
    }

    /** WS-CUST-KEY's bytes, its typed fields written into them first. */
    private Field pack_wsCustKey() {
        Cobol.putText(Field.alphanumeric(s_WS_CUST_REC, 0, 5, false), wsCustId, CS);
        Cobol.putText(Field.alphanumeric(s_WS_CUST_REC, 5, 1, false), wsCustRecType, CS);
        return wsCustKey;
    }

    /** WS-CUST-KEY's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_wsCustKey() {
        wsCustId = Cobol.text(Field.alphanumeric(s_WS_CUST_REC, 0, 5, false), CS);
        wsCustRecType = Cobol.text(Field.alphanumeric(s_WS_CUST_REC, 5, 1, false), CS);
    }

    /** ERR-MSG-BAD-TRAN-2's bytes, its typed fields written into them first. */
    private Field pack_errMsgBadTran2() {
        Cobol.putText(Field.alphanumeric(s_ERR_MSG_BAD_TRAN_2, 21, 80, false), errMsgData3, CS);
        return errMsgBadTran2;
    }

    /** ERR-MSG-BAD-TRAN-2's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_errMsgBadTran2() {
        errMsgData3 = Cobol.text(Field.alphanumeric(s_ERR_MSG_BAD_TRAN_2, 21, 80, false), CS);
    }

    /** WS-CUST-CONTACT-REC's bytes, its typed fields written into them first. */
    private Field pack_wsCustContactRec() {
        Cobol.putText(Field.alphanumeric(s_WS_CUST_CONTACT_REC, 0, 5, false), wsCustContactId, CS);
        Cobol.putText(Field.alphanumeric(s_WS_CUST_CONTACT_REC, 5, 1, false), wsCustContactRecType, CS);
        Cobol.putText(Field.alphanumeric(s_WS_CUST_CONTACT_REC, 6, 17, false), wsCustContactName, CS);
        Cobol.putText(Field.alphanumeric(s_WS_CUST_CONTACT_REC, 23, 10, false), wsCustDescription, CS);
        Cobol.putText(Field.alphanumeric(s_WS_CUST_CONTACT_REC, 33, 20, false), wsCustContactInfo, CS);
        Cobol.putText(Field.alphanumeric(s_WS_CUST_CONTACT_REC, 53, 5, false), wsCustData3, CS);
        Cobol.putText(Field.alphanumeric(s_WS_CUST_CONTACT_REC, 58, 5, false), wsCustData4, CS);
        Cobol.putText(Field.alphanumeric(s_WS_CUST_CONTACT_REC, 63, 5, false), wsCustData5, CS);
        Cobol.putText(Field.alphanumeric(s_WS_CUST_CONTACT_REC, 68, 1, false), wsCustData6, CS);
        return wsCustContactRec;
    }

    /** WS-CUST-CONTACT-REC's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_wsCustContactRec() {
        wsCustContactId = Cobol.text(Field.alphanumeric(s_WS_CUST_CONTACT_REC, 0, 5, false), CS);
        wsCustContactRecType = Cobol.text(Field.alphanumeric(s_WS_CUST_CONTACT_REC, 5, 1, false), CS);
        wsCustContactName = Cobol.text(Field.alphanumeric(s_WS_CUST_CONTACT_REC, 6, 17, false), CS);
        wsCustDescription = Cobol.text(Field.alphanumeric(s_WS_CUST_CONTACT_REC, 23, 10, false), CS);
        wsCustContactInfo = Cobol.text(Field.alphanumeric(s_WS_CUST_CONTACT_REC, 33, 20, false), CS);
        wsCustData3 = Cobol.text(Field.alphanumeric(s_WS_CUST_CONTACT_REC, 53, 5, false), CS);
        wsCustData4 = Cobol.text(Field.alphanumeric(s_WS_CUST_CONTACT_REC, 58, 5, false), CS);
        wsCustData5 = Cobol.text(Field.alphanumeric(s_WS_CUST_CONTACT_REC, 63, 5, false), CS);
        wsCustData6 = Cobol.text(Field.alphanumeric(s_WS_CUST_CONTACT_REC, 68, 1, false), CS);
    }

    /** RPT-TRAN-DETAIL1's bytes, its typed fields written into them first. */
    private Field pack_rptTranDetail1() {
        Cobol.putText(Field.alphanumeric(s_RPT_TRAN_DETAIL1, 0, 31, false), rptTranMsg1, CS);
        Cobol.putText(Field.alphanumeric(s_RPT_TRAN_DETAIL1, 31, 80, false), rptTranRecord, CS);
        return rptTranDetail1;
    }

    /** RPT-TRAN-DETAIL1's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_rptTranDetail1() {
        rptTranMsg1 = Cobol.text(Field.alphanumeric(s_RPT_TRAN_DETAIL1, 0, 31, false), CS);
        rptTranRecord = Cobol.text(Field.alphanumeric(s_RPT_TRAN_DETAIL1, 31, 80, false), CS);
    }

    /** RPT-STATS-DETAIL's bytes, its typed fields written into them first. */
    private Field pack_rptStatsDetail() {
        Cobol.putText(Field.alphanumeric(s_RPT_STATS_DETAIL, 0, 10, false), rptTran, CS);
        return rptStatsDetail;
    }

    /** RPT-STATS-DETAIL's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_rptStatsDetail() {
        rptTran = Cobol.text(Field.alphanumeric(s_RPT_STATS_DETAIL, 0, 10, false), CS);
    }


    private DetFiles.DetFile TRANSACTION_FILE;
    private DetFiles.DetFile REPORT_FILE;

    private final DatasetResolver datasets;
    private final CobolFiles files;
    private final MainframeClock clock;

    public Sam1Service(DatasetResolver datasets, CobolFiles files, MainframeClock clock) {
        this.datasets = datasets;
        this.files = files;
        this.clock = clock;
    }

    /** WORKING-STORAGE (and every storage) as its VALUE clauses set it: each entry point starts from here. */
    private void initialState() {
        System.arraycopy(IMAGE_s_CUST_REC, 0, s_CUST_REC.bytes, 0, IMAGE_s_CUST_REC.length);
        System.arraycopy(IMAGE_s_CSTOUT_REC, 0, s_CSTOUT_REC.bytes, 0, IMAGE_s_CSTOUT_REC.length);
        System.arraycopy(IMAGE_s_TRANSACTION_RECORD, 0, s_TRANSACTION_RECORD.bytes, 0, IMAGE_s_TRANSACTION_RECORD.length);
        System.arraycopy(IMAGE_s_REPORT_RECORD, 0, s_REPORT_RECORD.bytes, 0, IMAGE_s_REPORT_RECORD.length);
        System.arraycopy(IMAGE_s_SYSTEM_DATE_AND_TIME, 0, s_SYSTEM_DATE_AND_TIME.bytes, 0, IMAGE_s_SYSTEM_DATE_AND_TIME.length);
        System.arraycopy(IMAGE_s_REPORT_TOTALS, 0, s_REPORT_TOTALS.bytes, 0, IMAGE_s_REPORT_TOTALS.length);
        System.arraycopy(IMAGE_s_WS_FIELDS, 0, s_WS_FIELDS.bytes, 0, IMAGE_s_WS_FIELDS.length);
        System.arraycopy(IMAGE_s_WORK_VARIABLES, 0, s_WORK_VARIABLES.bytes, 0, IMAGE_s_WORK_VARIABLES.length);
        System.arraycopy(IMAGE_s_WS_CUST_REC, 0, s_WS_CUST_REC.bytes, 0, IMAGE_s_WS_CUST_REC.length);
        System.arraycopy(IMAGE_s_WS_CUST_CONTACT_REC, 0, s_WS_CUST_CONTACT_REC.bytes, 0, IMAGE_s_WS_CUST_CONTACT_REC.length);
        System.arraycopy(IMAGE_s_ERR_MSG_BAD_TRAN, 0, s_ERR_MSG_BAD_TRAN.bytes, 0, IMAGE_s_ERR_MSG_BAD_TRAN.length);
        System.arraycopy(IMAGE_s_ERR_MSG_BAD_TRAN_2, 0, s_ERR_MSG_BAD_TRAN_2.bytes, 0, IMAGE_s_ERR_MSG_BAD_TRAN_2.length);
        System.arraycopy(IMAGE_s_MSG_TRAN_SCALE_1, 0, s_MSG_TRAN_SCALE_1.bytes, 0, IMAGE_s_MSG_TRAN_SCALE_1.length);
        System.arraycopy(IMAGE_s_MSG_TRAN_SCALE_2, 0, s_MSG_TRAN_SCALE_2.bytes, 0, IMAGE_s_MSG_TRAN_SCALE_2.length);
        System.arraycopy(IMAGE_s_RPT_HEADER1, 0, s_RPT_HEADER1.bytes, 0, IMAGE_s_RPT_HEADER1.length);
        System.arraycopy(IMAGE_s_RPT_TRAN_DETAIL1, 0, s_RPT_TRAN_DETAIL1.bytes, 0, IMAGE_s_RPT_TRAN_DETAIL1.length);
        System.arraycopy(IMAGE_s_RPT_STATS_HDR1, 0, s_RPT_STATS_HDR1.bytes, 0, IMAGE_s_RPT_STATS_HDR1.length);
        System.arraycopy(IMAGE_s_RPT_STATS_HDR2, 0, s_RPT_STATS_HDR2.bytes, 0, IMAGE_s_RPT_STATS_HDR2.length);
        System.arraycopy(IMAGE_s_RPT_STATS_HDR3, 0, s_RPT_STATS_HDR3.bytes, 0, IMAGE_s_RPT_STATS_HDR3.length);
        System.arraycopy(IMAGE_s_RPT_STATS_HDR4, 0, s_RPT_STATS_HDR4.bytes, 0, IMAGE_s_RPT_STATS_HDR4.length);
        System.arraycopy(IMAGE_s_RPT_STATS_DETAIL, 0, s_RPT_STATS_DETAIL.bytes, 0, IMAGE_s_RPT_STATS_DETAIL.length);
        System.arraycopy(IMAGE_s_GG_RETURN_CODE, 0, s_GG_RETURN_CODE.bytes, 0, IMAGE_s_GG_RETURN_CODE.length);
        numTranRecs = new BigDecimal("0");
        numTranErrors = new BigDecimal("0");
        numAddRequests = new BigDecimal("0");
        numAddProcessed = new BigDecimal("0");
        numUpdateRequests = new BigDecimal("0");
        numUpdateProcessed = new BigDecimal("0");
        numDeleteRequests = new BigDecimal("0");
        numDeleteProcessed = new BigDecimal("0");
        numCrunchRequests = new BigDecimal("0");
        numCrunchProcessed = new BigDecimal("0");
        numRptallRequests = new BigDecimal("0");
        numRptallProcessed = new BigDecimal("0");
        numGenRequests = new BigDecimal("0");
        numGenProcessed = new BigDecimal("0");
        wsCustfileStatus = "  ";
        wsCustoutStatus = "  ";
        wsTranEof = " ";
        wsTranOk = "N";
        wsCustFileOk = "N";
        wsCustFileEof = "N";
        wsTranMsg = "                                                  ";
        wsPrevTranKey = "\000\000\000\000\000\000\000\000\000\000\000\000\000";
        incrCustId = new BigDecimal("0");
        startCustId = new BigDecimal("0");
        maxCustId = new BigDecimal("0");
        sam2 = "SAM2    ";
        workNum = 0L;
        wsCustId = "     ";
        wsCustRecType = " ";
        wsCustName = "                 ";
        wsCustAddr = "                    ";
        wsCustCity = "              ";
        wsCustState = "  ";
        wsCustCountry = "           ";
        wsCustOccupation = "                              ";
        wsCustNotes = "                                                                                                                        ";
        wsCustData1 = "     ";
        wsCustData2 = "                                        ";
        wsCustContactId = "     ";
        wsCustContactRecType = " ";
        wsCustContactName = "                 ";
        wsCustDescription = "          ";
        wsCustContactInfo = "                    ";
        wsCustData3 = "     ";
        wsCustData4 = "     ";
        wsCustData5 = "     ";
        wsCustData6 = " ";
        errMsgData1 = "                                   ";
        errMsgData2 = "                                                                  ";
        errMsgData3 = "                                                                                ";
        rptTranMsg1 = "       Transaction processed:  ";
        rptTranRecord = "                                                                                ";
        rptTran = "          ";
        Cobol.moveFigurative(Figurative.ZEROS, rptNumTrans, CS);
        Cobol.moveFigurative(Figurative.ZEROS, rptNumTranProc, CS);
        Cobol.moveFigurative(Figurative.ZEROS, rptNumTranErr, CS);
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


    private static Dd dd(List<Dd> dds, String name) {
        return dds.stream().filter(d -> name.equals(d.name())).findFirst().orElse(null);
    }

    /** The batch entry. */
    public int runBatch(List<Dd> dds, String parm) {
        boolean truncBefore = Cobol.swapTruncBinary(true);  // TRUNC(STD)
        boolean pfdBefore = Cobol.swapNumprocPfd(false);  // NUMPROC(NOPFD)
        try {
            initialState();
            TRANSACTION_FILE = new DetFiles.Sequential(files, "TRANFILE", () -> datasets.path(dd(dds, "TRANFILE")), s_TRANSACTION_RECORD, 0, 80);
            REPORT_FILE = new DetFiles.Sequential(files, "CUSTRPT", () -> datasets.path(dd(dds, "CUSTRPT")), s_REPORT_RECORD, 0, 132);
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
        p000Main();
        p100ProcessTransactions();
        p200ProcessUpdateTran();
        p210ProcessAddTran();
        p220ProcessDeleteTran();
        p299ReportBadTran();
        p700OpenFiles(wsCustfileStatus, wsCustoutStatus);
        p710ReadTranFile();
        p720PositionCustFile();
        p721CopyRecords();
        p730ReadCustomerFile();
        p740WriteCustoutFile();
        p790CloseFiles();
        p800InitReport();
        p830ReportTranProcessed();
        p850ReportTranStats(numAddRequests, numAddProcessed, numUpdateRequests, numUpdateProcessed);
    }

    /** 000-MAIN. */
    private void p000Main() {
        // ACCEPT CURRENT-DATE FROM DATE
        Cobol.move(Accept.from(clock.currentDate(), "DATE"), currentDate, CS);
        // ACCEPT CURRENT-TIME FROM TIME
        Cobol.move(Accept.from(clock.currentDate(), "TIME"), currentTime, CS);
        // DISPLAY 'SAM1 STARTED DATE = ' CURRENT-MONTH '/' CURRENT-DAY '/' CURRENT-YEAR ' (mm/dd/yy)'
        Sysout.display("SAM1 STARTED DATE = ", Cobol.displayText(currentMonth, CS), "/", Cobol.displayText(currentDay, CS), "/", Cobol.displayText(currentYear, CS), "  (mm/dd/yy)");
        // DISPLAY ' TIME = ' CURRENT-HOUR ':' CURRENT-MINUTE ':' CURRENT-SECOND
        Sysout.display("             TIME = ", Cobol.displayText(currentHour, CS), ":", Cobol.displayText(currentMinute, CS), ":", Cobol.displayText(currentSecond, CS));
        // PERFORM 700-OPEN-FILES
        p700OpenFiles(wsCustfileStatus, wsCustoutStatus);
        // PERFORM 800-INIT-REPORT
        p800InitReport();
        // PERFORM 730-READ-CUSTOMER-FILE
        p730ReadCustomerFile();
        // PERFORM 100-PROCESS-TRANSACTIONS UNTIL WS-TRAN-EOF = 'Y'
        while (!(wsTranEof.equals("Y"))) {
            p100ProcessTransactions();
        }
        // PERFORM 850-REPORT-TRAN-STATS
        p850ReportTranStats(numAddRequests, numAddProcessed, numUpdateRequests, numUpdateProcessed);
        // PERFORM 790-CLOSE-FILES
        p790CloseFiles();
        // ACCEPT CURRENT-DATE FROM DATE
        Cobol.move(Accept.from(clock.currentDate(), "DATE"), currentDate, CS);
        // ACCEPT CURRENT-TIME FROM TIME
        Cobol.move(Accept.from(clock.currentDate(), "TIME"), currentTime, CS);
        // DISPLAY 'SAM1 STOPPED DATE = ' CURRENT-MONTH '/' CURRENT-DAY '/' CURRENT-YEAR ' (mm/dd/yy)'
        Sysout.display("SAM1 STOPPED DATE = ", Cobol.displayText(currentMonth, CS), "/", Cobol.displayText(currentDay, CS), "/", Cobol.displayText(currentYear, CS), "  (mm/dd/yy)");
        // DISPLAY ' TIME = ' CURRENT-HOUR ':' CURRENT-MINUTE ':' CURRENT-SECOND
        Sysout.display("             TIME = ", Cobol.displayText(currentHour, CS), ":", Cobol.displayText(currentMinute, CS), ":", Cobol.displayText(currentSecond, CS));
        // GOBACK
        if (true) throw new Goback();
    }

    /** 100-PROCESS-TRANSACTIONS. */
    private void p100ProcessTransactions() {
        // PERFORM 710-READ-TRAN-FILE
        p710ReadTranFile();
        // IF WS-TRAN-EOF NOT = 'Y'
        if (!(wsTranEof.equals("Y"))) {
            // COMPUTE NUM-TRAN-RECS = NUM-TRAN-RECS + 1
            BigDecimal v1 = Cobol.add(numTranRecs, DC_1);
            numTranRecs = Cobol.packed(v1, 9, 0, true, false, CS);
            // MOVE 'Y' TO WS-TRAN-OK
            wsTranOk = "Y";
            // IF TRAN-KEY < WS-PREV-TRAN-KEY AND TRAN-COMMENT NOT = '*'
            if ((Cobol.compare(tranKey, wsPrevTranKey, CS) < 0 && !(Cobol.compare(tranComment, "*", CS) == 0))) {
                // MOVE 'TRANSACTION OUT OF SEQUENCE' TO ERR-MSG-DATA1
                errMsgData1 = "TRANSACTION OUT OF SEQUENCE        ";
                // MOVE SPACES TO ERR-MSG-DATA2
                errMsgData2 = "                                                                  ";
                // PERFORM 299-REPORT-BAD-TRAN
                p299ReportBadTran();
            } else {
                // EVALUATE TRAN-CODE
                if ((Cobol.compare(tranCode, "UPDATE", CS) == 0)) {
                    // PERFORM 200-PROCESS-UPDATE-TRAN
                    p200ProcessUpdateTran();
                } else if ((Cobol.compare(tranCode, "ADD   ", CS) == 0)) {
                    // PERFORM 210-PROCESS-ADD-TRAN
                    p210ProcessAddTran();
                } else if ((Cobol.compare(tranCode, "DELETE", CS) == 0)) {
                    // PERFORM 220-PROCESS-DELETE-TRAN
                    p220ProcessDeleteTran();
                } else if (true) {
                    // IF TRAN-COMMENT NOT = '*'
                    if (!(Cobol.compare(tranComment, "*", CS) == 0)) {
                        // MOVE 'INVALID TRAN CODE:' TO ERR-MSG-DATA1
                        errMsgData1 = "INVALID TRAN CODE:                 ";
                        // MOVE TRAN-CODE TO ERR-MSG-DATA2
                        errMsgData2 = Cobol.moveText(tranCode, 66, CS);
                        // PERFORM 299-REPORT-BAD-TRAN
                        p299ReportBadTran();
                    }
                }
            }
            // MOVE TRAN-KEY TO WS-PREV-TRAN-KEY
            wsPrevTranKey = Cobol.moveText(tranKey, 13, CS);
            // IF WS-TRAN-OK = 'Y'
            if (wsTranOk.equals("Y")) {
                // PERFORM 830-REPORT-TRAN-PROCESSED
                p830ReportTranProcessed();
            }
        }
    }

    /** 200-PROCESS-UPDATE-TRAN. */
    private void p200ProcessUpdateTran() {
        // ADD +1 TO NUM-UPDATE-REQUESTS
        BigDecimal t2 = D1;
        numUpdateRequests = Cobol.packed(numUpdateRequests.add(t2), 9, 0, true, false, CS);
        // PERFORM 720-POSITION-CUST-FILE
        p720PositionCustFile();
        // IF CUST-KEY NOT = TRAN-KEY OR WS-CUST-FILE-EOF = 'Y'
        if ((!(Cobol.compare(custKey, tranKey, CS) == 0) || wsCustFileEof.equals("Y"))) {
            // MOVE 'NO MATCHING KEY: ' TO ERR-MSG-DATA1
            errMsgData1 = "NO MATCHING KEY:                   ";
            // MOVE TRAN-KEY TO ERR-MSG-DATA2
            errMsgData2 = Cobol.moveText(tranKey, 66, CS);
            // PERFORM 299-REPORT-BAD-TRAN
            p299ReportBadTran();
        } else {
            // CALL SAM2 USING CUST-REC, TRANSACTION-RECORD, WS-TRAN-OK, WS-TRAN-MSG
            if (true) throw new Hole("line 304: CALL SAM2: no program of that name with a CALL entry in the estate");
            // IF WS-TRAN-OK NOT = 'Y'
            if (!(wsTranOk.equals("Y"))) {
                // MOVE WS-TRAN-MSG TO ERR-MSG-DATA1
                errMsgData1 = Cobol.fit(wsTranMsg, 35);
                // MOVE SPACES TO ERR-MSG-DATA2
                errMsgData2 = "                                                                  ";
                // PERFORM 299-REPORT-BAD-TRAN
                p299ReportBadTran();
            } else {
                // ADD +1 TO NUM-UPDATE-PROCESSED
                BigDecimal t4 = D1;
                numUpdateProcessed = Cobol.packed(numUpdateProcessed.add(t4), 9, 0, true, false, CS);
            }
        }
    }

    /** 210-PROCESS-ADD-TRAN. */
    private void p210ProcessAddTran() {
        // ADD +1 TO NUM-ADD-REQUESTS
        BigDecimal t6 = D1;
        numAddRequests = Cobol.packed(numAddRequests.add(t6), 9, 0, true, false, CS);
        // PERFORM 720-POSITION-CUST-FILE
        p720PositionCustFile();
        // IF CUST-KEY = TRAN-KEY
        if (Cobol.compare(custKey, tranKey, CS) == 0) {
            // MOVE 'DUPLICATE KEY: ' TO ERR-MSG-DATA1
            errMsgData1 = "DUPLICATE KEY:                     ";
            // MOVE TRAN-KEY TO ERR-MSG-DATA2
            errMsgData2 = Cobol.moveText(tranKey, 66, CS);
            // PERFORM 299-REPORT-BAD-TRAN
            p299ReportBadTran();
        } else {
            // MOVE SPACES TO WS-CUST-REC
            pack_wsCustRec();
            Cobol.moveFigurative(Figurative.SPACES, wsCustRec, CS);
            unpack_wsCustRec();
            // MOVE TRAN-KEY TO WS-CUST-KEY
            pack_wsCustKey();
            Cobol.move(tranKey, wsCustKey, CS);
            unpack_wsCustKey();
            // MOVE +0 TO WS-CUST-ACCT-BALANCE
            Cobol.move(D0, wsCustAcctBalance, CS);
            // MOVE +0 TO WS-CUST-ORDERS-YTD
            Cobol.move(D0, wsCustOrdersYtd, CS);
            // PERFORM TEST AFTER VARYING I FROM 1 BY 1 UNTIL I > 12
            Cobol.move(D1, i, CS);
            while (true) {
                // MOVE +0 TO WS-CUST-MONTH(I)
                Cobol.move(D0, wsCustMonth.at(Cobol.num(i, CS).intValue(), 9), CS);
                if (Cobol.num(i, CS).compareTo(D12) > 0) break;
                Cobol.store(i, Cobol.receiverNum(i, CS).add(D1), false, CS);
            }
            // PERFORM 740-WRITE-CUSTOUT-FILE
            p740WriteCustoutFile();
            // ADD +1 TO NUM-ADD-PROCESSED
            BigDecimal t8 = D1;
            numAddProcessed = Cobol.packed(numAddProcessed.add(t8), 9, 0, true, false, CS);
        }
    }

    /** 220-PROCESS-DELETE-TRAN. */
    private void p220ProcessDeleteTran() {
        // ADD +1 TO NUM-DELETE-REQUESTS
        BigDecimal t10 = D1;
        numDeleteRequests = Cobol.packed(numDeleteRequests.add(t10), 9, 0, true, false, CS);
        // PERFORM 720-POSITION-CUST-FILE
        p720PositionCustFile();
        // IF CUST-KEY NOT = TRAN-KEY OR WS-CUST-FILE-EOF = 'Y'
        if ((!(Cobol.compare(custKey, tranKey, CS) == 0) || wsCustFileEof.equals("Y"))) {
            // MOVE 'NO MATCHING KEY: ' TO ERR-MSG-DATA1
            errMsgData1 = "NO MATCHING KEY:                   ";
            // MOVE TRAN-KEY TO ERR-MSG-DATA2
            errMsgData2 = Cobol.moveText(tranKey, 66, CS);
            // PERFORM 299-REPORT-BAD-TRAN
            p299ReportBadTran();
        } else {
            // ADD +1 TO NUM-DELETE-PROCESSED
            BigDecimal t12 = D1;
            numDeleteProcessed = Cobol.packed(numDeleteProcessed.add(t12), 9, 0, true, false, CS);
            // PERFORM 730-READ-CUSTOMER-FILE
            p730ReadCustomerFile();
        }
    }

    /** 299-REPORT-BAD-TRAN. */
    private void p299ReportBadTran() {
        // ADD +1 TO NUM-TRAN-ERRORS
        BigDecimal t14 = D1;
        numTranErrors = Cobol.packed(numTranErrors.add(t14), 9, 0, true, false, CS);
        // MOVE 'N' TO WS-TRAN-OK
        wsTranOk = "N";
        // WRITE REPORT-RECORD FROM ERR-MSG-BAD-TRAN AFTER 2
        if (true) throw new Hole("line 350: HOLE WRITE AFTER without ADVANCING");
        // WRITE REPORT-RECORD FROM MSG-TRAN-SCALE-1
        Cobol.move(msgTranScale1, reportRecord, CS);
        String st16 = REPORT_FILE.write(132);
        Cobol.move(st16, wsReportStatus, CS);
        // WRITE REPORT-RECORD FROM MSG-TRAN-SCALE-2
        Cobol.move(msgTranScale2, reportRecord, CS);
        String st17 = REPORT_FILE.write(132);
        Cobol.move(st17, wsReportStatus, CS);
        // MOVE TRANSACTION-RECORD TO ERR-MSG-DATA3
        errMsgData3 = Cobol.moveText(transactionRecord, 80, CS);
        // WRITE REPORT-RECORD FROM ERR-MSG-BAD-TRAN-2
        pack_errMsgBadTran2();
        Cobol.move(errMsgBadTran2, reportRecord, CS);
        String st18 = REPORT_FILE.write(132);
        Cobol.move(st18, wsReportStatus, CS);
    }

    /** 700-OPEN-FILES. */
    private void p700OpenFiles(String wsCustfileStatus, String wsCustoutStatus) {
        // OPEN INPUT TRANSACTION-FILE CUSTOMER-FILE OUTPUT CUSTOMER-FILE-OUT REPORT-FILE
        if (true) throw new Hole("line 357: OPEN CUSTOMER-FILE: variable-length records without RECORD VARYING ... DEPENDING ON");
        // IF WS-CUSTFILE-STATUS NOT = '00'
        if (!(wsCustfileStatus.equals("00"))) {
            // DISPLAY 'ERROR OPENING CUSTOMER INPUT FILE. RC:' WS-CUSTFILE-STATUS
            Sysout.display("ERROR OPENING CUSTOMER INPUT FILE. RC:", wsCustfileStatus);
            // DISPLAY 'Terminating Program due to File Error'
            Sysout.display("Terminating Program due to File Error");
            // MOVE 16 TO RETURN-CODE
            Cobol.move(D16, ggReturnCode, CS);
            // MOVE 'Y' TO WS-TRAN-EOF
            wsTranEof = "Y";
        }
        // IF WS-CUSTOUT-STATUS NOT = '00'
        if (!(wsCustoutStatus.equals("00"))) {
            // DISPLAY 'ERROR OPENING CUSTOMER OUTPUT FILE. RC:' WS-CUSTOUT-STATUS
            Sysout.display("ERROR OPENING CUSTOMER OUTPUT FILE. RC:", wsCustoutStatus);
            // DISPLAY 'Terminating Program due to File Error'
            Sysout.display("Terminating Program due to File Error");
            // MOVE 16 TO RETURN-CODE
            Cobol.move(D16, ggReturnCode, CS);
            // MOVE 'Y' TO WS-TRAN-EOF
            wsTranEof = "Y";
        }
        // IF WS-TRANFILE-STATUS NOT = '00'
        if (!(Cobol.compare(wsTranfileStatus, "00", CS) == 0)) {
            // DISPLAY 'ERROR OPENING TRAN FILE. RC:' WS-TRANFILE-STATUS
            Sysout.display("ERROR OPENING TRAN FILE. RC:", Cobol.displayText(wsTranfileStatus, CS));
            // DISPLAY 'Terminating Program due to File Error'
            Sysout.display("Terminating Program due to File Error");
            // MOVE 16 TO RETURN-CODE
            Cobol.move(D16, ggReturnCode, CS);
            // MOVE 'Y' TO WS-TRAN-EOF
            wsTranEof = "Y";
        }
        // IF WS-REPORT-STATUS NOT = '00'
        if (!(Cobol.compare(wsReportStatus, "00", CS) == 0)) {
            // DISPLAY 'ERROR OPENING REPT FILE. RC:' WS-REPORT-STATUS
            Sysout.display("ERROR OPENING REPT FILE. RC:", Cobol.displayText(wsReportStatus, CS));
            // DISPLAY 'Terminating Program due to File Error'
            Sysout.display("Terminating Program due to File Error");
            // MOVE 16 TO RETURN-CODE
            Cobol.move(D16, ggReturnCode, CS);
            // MOVE 'Y' TO WS-TRAN-EOF
            wsTranEof = "Y";
        }
    }

    /** 710-READ-TRAN-FILE. */
    private void p710ReadTranFile() {
        // READ TRANSACTION-FILE
        String st21 = TRANSACTION_FILE.readNext();
        Cobol.move(st21, wsTranfileStatus, CS);
        if (st21.equals("10")) {
            // MOVE 'Y' TO WS-TRAN-EOF
            wsTranEof = "Y";
        }
        // EVALUATE WS-TRANFILE-STATUS
        if ((Cobol.compare(wsTranfileStatus, "00", CS) == 0)) {
            // CONTINUE
        } else if ((Cobol.compare(wsTranfileStatus, "10", CS) == 0)) {
            // MOVE 'Y' TO WS-TRAN-EOF
            wsTranEof = "Y";
        } else if (true) {
            // MOVE 'Error on tran file read. Code:' TO ERR-MSG-DATA1
            errMsgData1 = "Error on tran file read.  Code:    ";
            // MOVE WS-CUSTFILE-STATUS TO ERR-MSG-DATA2
            errMsgData2 = Cobol.fit(wsCustfileStatus, 66);
            // PERFORM 299-REPORT-BAD-TRAN
            p299ReportBadTran();
            // MOVE 'Y' TO WS-TRAN-EOF
            wsTranEof = "Y";
        }
        // IF WS-TRAN-EOF = 'Y'
        if (wsTranEof.equals("Y")) {
            // PERFORM 721-COPY-RECORDS UNTIL WS-CUST-FILE-EOF = 'Y'
            while (!(wsCustFileEof.equals("Y"))) {
                p721CopyRecords();
            }
        }
    }

    /** 720-POSITION-CUST-FILE. */
    private void p720PositionCustFile() {
        // IF CUST-KEY < TRAN-KEY
        if (Cobol.compare(custKey, tranKey, CS) < 0) {
            // IF WS-CUST-FILE-EOF NOT = 'Y'
            if (!(wsCustFileEof.equals("Y"))) {
                // PERFORM 721-COPY-RECORDS UNTIL CUST-KEY >= TRAN-KEY OR WS-CUST-FILE-EOF = 'Y'
                while (!((Cobol.compare(custKey, tranKey, CS) >= 0 || wsCustFileEof.equals("Y")))) {
                    p721CopyRecords();
                }
            }
        }
    }

    /** 721-COPY-RECORDS. */
    private void p721CopyRecords() {
        // MOVE CUST-REC TO WS-CUST-REC
        pack_wsCustRec();
        Cobol.move(custRec, wsCustRec, CS);
        unpack_wsCustRec();
        // PERFORM 740-WRITE-CUSTOUT-FILE
        p740WriteCustoutFile();
        // PERFORM 730-READ-CUSTOMER-FILE
        p730ReadCustomerFile();
    }

    /** 730-READ-CUSTOMER-FILE. */
    private void p730ReadCustomerFile() {
        // READ CUSTOMER-FILE
        if (true) throw new Hole("line 424: READ CUSTOMER-FILE: variable-length records without RECORD VARYING ... DEPENDING ON");
        // EVALUATE WS-CUSTFILE-STATUS
        if ((wsCustfileStatus.equals("00")) || (wsCustfileStatus.equals("04"))) {
            // CONTINUE
        } else if ((wsCustfileStatus.equals("10"))) {
            // MOVE 'Y' TO WS-CUST-FILE-EOF
            wsCustFileEof = "Y";
        } else if (true) {
            // MOVE 'Customer input File I/O Error on Read. RC: ' TO ERR-MSG-DATA1
            errMsgData1 = "Customer input File I/O Error on Re";
            // MOVE WS-CUSTFILE-STATUS TO ERR-MSG-DATA2
            errMsgData2 = Cobol.fit(wsCustfileStatus, 66);
            // PERFORM 299-REPORT-BAD-TRAN
            p299ReportBadTran();
        }
    }

    /** 740-WRITE-CUSTOUT-FILE. */
    private void p740WriteCustoutFile() {
        // IF WS-CUST-REC-TYPE = 'A'
        if (wsCustRecType.equals("A")) {
            // WRITE CSTOUT-REC FROM WS-CUST-REC
            if (true) throw new Hole("line 442: WRITE CUSTOMER-FILE-OUT: variable-length records without RECORD VARYING ... DEPENDING ON");
        } else {
            // MOVE WS-CUST-REC TO WS-CUST-CONTACT-REC
            pack_wsCustContactRec();
            pack_wsCustRec();
            Cobol.move(wsCustRec, wsCustContactRec, CS);
            unpack_wsCustContactRec();
            // WRITE CSTOUT-CONTACT-REC FROM WS-CUST-CONTACT-REC
            if (true) throw new Hole("line 445: WRITE CUSTOMER-FILE-OUT: variable-length records without RECORD VARYING ... DEPENDING ON");
        }
        // EVALUATE WS-CUSTOUT-STATUS
        if ((wsCustoutStatus.equals("00"))) {
            // CONTINUE
        } else if (true) {
            // MOVE 'CUSTOMER OUTPUT FILE I/O ERROR ON WRITE. RC: ' TO ERR-MSG-DATA1
            errMsgData1 = "CUSTOMER OUTPUT FILE I/O ERROR ON W";
            // MOVE WS-CUSTFILE-STATUS TO ERR-MSG-DATA2
            errMsgData2 = Cobol.fit(wsCustfileStatus, 66);
            // PERFORM 299-REPORT-BAD-TRAN
            p299ReportBadTran();
        }
    }

    /** 790-CLOSE-FILES. */
    private void p790CloseFiles() {
        // CLOSE TRANSACTION-FILE
        String st22 = TRANSACTION_FILE.close();
        Cobol.move(st22, wsTranfileStatus, CS);
        // CLOSE REPORT-FILE
        String st23 = REPORT_FILE.close();
        Cobol.move(st23, wsReportStatus, CS);
        // CLOSE CUSTOMER-FILE
        if (true) throw new Hole("line 460: CLOSE CUSTOMER-FILE: variable-length records without RECORD VARYING ... DEPENDING ON");
    }

    /** 800-INIT-REPORT. */
    private void p800InitReport() {
        // MOVE CURRENT-YEAR TO RPT-YY
        BigDecimal rptYy = Cobol.zoned(Cobol.num(currentYear, CS), 2, 0, false, false, CS);
        // MOVE CURRENT-MONTH TO RPT-MM
        BigDecimal rptMm = Cobol.zoned(Cobol.num(currentMonth, CS), 2, 0, false, false, CS);
        // MOVE CURRENT-DAY TO RPT-DD
        BigDecimal rptDd = Cobol.zoned(Cobol.num(currentDay, CS), 2, 0, false, false, CS);
        // MOVE CURRENT-HOUR TO RPT-HH
        BigDecimal rptHh = Cobol.zoned(Cobol.num(currentHour, CS), 2, 0, false, false, CS);
        // MOVE CURRENT-MINUTE TO RPT-MIN
        BigDecimal rptMin = Cobol.zoned(Cobol.num(currentMinute, CS), 2, 0, false, false, CS);
        // MOVE CURRENT-SECOND TO RPT-SS
        BigDecimal rptSs = Cobol.zoned(Cobol.num(currentSecond, CS), 2, 0, false, false, CS);
        // WRITE REPORT-RECORD FROM RPT-HEADER1 AFTER PAGE
        if (true) throw new Hole("line 469: HOLE WRITE AFTER without ADVANCING");
    }

    /** 830-REPORT-TRAN-PROCESSED. */
    private void p830ReportTranProcessed() {
        // MOVE TRANSACTION-RECORD TO RPT-TRAN-RECORD
        rptTranRecord = Cobol.moveText(transactionRecord, 80, CS);
        // IF TRAN-COMMENT = '*'
        if (Cobol.compare(tranComment, "*", CS) == 0) {
            // MOVE SPACES TO RPT-TRAN-MSG1
            rptTranMsg1 = "                               ";
        } else {
            // MOVE ' Transaction processed: ' TO RPT-TRAN-MSG1
            rptTranMsg1 = "       Transaction processed:  ";
        }
        // WRITE REPORT-RECORD FROM RPT-TRAN-DETAIL1
        pack_rptTranDetail1();
        Cobol.move(rptTranDetail1, reportRecord, CS);
        String st25 = REPORT_FILE.write(132);
        Cobol.move(st25, wsReportStatus, CS);
    }

    /** 850-REPORT-TRAN-STATS. */
    private void p850ReportTranStats(BigDecimal numAddRequests, BigDecimal numAddProcessed, BigDecimal numUpdateRequests, BigDecimal numUpdateProcessed) {
        // WRITE REPORT-RECORD FROM RPT-STATS-HDR1 AFTER 2
        if (true) throw new Hole("line 481: HOLE WRITE AFTER without ADVANCING");
        // WRITE REPORT-RECORD FROM RPT-STATS-HDR2 AFTER 2
        if (true) throw new Hole("line 482: HOLE WRITE AFTER without ADVANCING");
        // WRITE REPORT-RECORD FROM RPT-STATS-HDR3 AFTER 1
        if (true) throw new Hole("line 483: HOLE WRITE AFTER without ADVANCING");
        // WRITE REPORT-RECORD FROM RPT-STATS-HDR4 AFTER 1
        if (true) throw new Hole("line 484: HOLE WRITE AFTER without ADVANCING");
        // MOVE 'ADD ' TO RPT-TRAN
        rptTran = "ADD       ";
        // MOVE NUM-ADD-REQUESTS TO RPT-NUM-TRANS
        Cobol.move(numAddRequests, rptNumTrans, CS);
        // MOVE NUM-ADD-PROCESSED TO RPT-NUM-TRAN-PROC
        Cobol.move(numAddProcessed, rptNumTranProc, CS);
        // COMPUTE RPT-NUM-TRAN-ERR = NUM-ADD-REQUESTS - NUM-ADD-PROCESSED
        BigDecimal v26 = numAddRequests.subtract(numAddProcessed);
        Cobol.store(rptNumTranErr, v26, false, CS);
        // WRITE REPORT-RECORD FROM RPT-STATS-DETAIL
        pack_rptStatsDetail();
        Cobol.move(rptStatsDetail, reportRecord, CS);
        String st27 = REPORT_FILE.write(132);
        Cobol.move(st27, wsReportStatus, CS);
        // MOVE 'DELETE ' TO RPT-TRAN
        rptTran = "DELETE    ";
        // MOVE NUM-DELETE-REQUESTS TO RPT-NUM-TRANS
        Cobol.move(numDeleteRequests, rptNumTrans, CS);
        // MOVE NUM-DELETE-PROCESSED TO RPT-NUM-TRAN-PROC
        Cobol.move(numDeleteProcessed, rptNumTranProc, CS);
        // COMPUTE RPT-NUM-TRAN-ERR = NUM-DELETE-REQUESTS - NUM-DELETE-PROCESSED
        BigDecimal v28 = numDeleteRequests.subtract(numDeleteProcessed);
        Cobol.store(rptNumTranErr, v28, false, CS);
        // WRITE REPORT-RECORD FROM RPT-STATS-DETAIL
        pack_rptStatsDetail();
        Cobol.move(rptStatsDetail, reportRecord, CS);
        String st29 = REPORT_FILE.write(132);
        Cobol.move(st29, wsReportStatus, CS);
        // MOVE 'UPDATE ' TO RPT-TRAN
        rptTran = "UPDATE    ";
        // MOVE NUM-UPDATE-REQUESTS TO RPT-NUM-TRANS
        Cobol.move(numUpdateRequests, rptNumTrans, CS);
        // MOVE NUM-UPDATE-PROCESSED TO RPT-NUM-TRAN-PROC
        Cobol.move(numUpdateProcessed, rptNumTranProc, CS);
        // COMPUTE RPT-NUM-TRAN-ERR = NUM-UPDATE-REQUESTS - NUM-UPDATE-PROCESSED
        BigDecimal v30 = numUpdateRequests.subtract(numUpdateProcessed);
        Cobol.store(rptNumTranErr, v30, false, CS);
        // WRITE REPORT-RECORD FROM RPT-STATS-DETAIL
        pack_rptStatsDetail();
        Cobol.move(rptStatsDetail, reportRecord, CS);
        String st31 = REPORT_FILE.write(132);
        Cobol.move(st31, wsReportStatus, CS);
    }

}
