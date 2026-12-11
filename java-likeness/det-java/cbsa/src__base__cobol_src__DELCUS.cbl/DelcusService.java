// gitgalaxy-det-port: COBOL DELCUS (DELCUS.cbl), translated by rule, statement for statement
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
import com.gitgalaxy.modernized.repository.db2.ProctranRepository;
import com.gitgalaxy.modernized.repository.vsam.OutputDataRepository;
import java.math.BigDecimal;
import java.nio.charset.Charset;
import java.util.Base64;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * DELCUS: a deterministic port (gitgalaxy/tools/cobol_to_java/det). Storage is the program's own bytes;
 * each statement is the runtime's (cobolrt) rule for it; untranslated statements throw Hole.
 * Statements: 140, translated 140, holes 0.
 */
@Service
public class DelcusService extends DetProgram implements DelcusServicePort {

    private static final Charset CS = Cobol.recordCharset(CobolRecords.charset());
    public static final String COBOLRT_VERSION = "0.1.0";
    public static final CobolProfile PROFILE = new CobolProfile(CobolProfile.TruncMode.STD, CobolProfile.NumprocMode.NOPFD, CobolProfile.ArithMode.COMPAT, false, false, false, "IBM037", CobolProfile.ZonedataMode.PFD);
    private static final BigDecimal D0 = new BigDecimal("0");
    private static final BigDecimal D1 = new BigDecimal("1");
    private static final BigDecimal D20 = new BigDecimal("20");
    private static final BigDecimal D53 = new BigDecimal("53");
    private static final BigDecimal D100 = new BigDecimal("100");
    private static final BigDecimal D13 = new BigDecimal("13");

    private static final byte[] IMAGE_s_SYSIDERR_RETRY = Base64.getDecoder().decode(String.join("",
            "MDAw"));
    private static final byte[] IMAGE_s_HOST_PROCTRAN_ROW = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAAAAAAAAAM"));
    private static final byte[] IMAGE_s_SQLCA = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAAAAAAAAAAAAAAICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAICAgICAgICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_WS_CICS_WORK_AREA = Base64.getDecoder().decode(String.join("",
            "AAAAAAAAAAA="));
    private static final byte[] IMAGE_s_OUTPUT_DATA = Base64.getDecoder().decode(String.join("",
            "ICAgIDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMCAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDA="));
    private static final byte[] IMAGE_s_OUTPUT_CUST_DATA = Base64.getDecoder().decode(String.join("",
            "ICAgIDAwMDAwMDAwMDAwMDAwMDAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMA=="));
    private static final byte[] IMAGE_s_PROCTRAN_AREA = Base64.getDecoder().decode(String.join("",
            "ICAgIDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgMDAwMDAwMDAwMDAw"));
    private static final byte[] IMAGE_s_RETURNED_DATA = Base64.getDecoder().decode(String.join("",
            "ICAgIDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMCAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDA="));
    private static final byte[] IMAGE_s_ACCTCUST_DESIRED_KEY = Base64.getDecoder().decode(String.join("",
            "AAAAAAAAAAA="));
    private static final byte[] IMAGE_s_DB2_DATE_REFORMAT = Base64.getDecoder().decode(String.join("",
            "MDAwMCAwMCAwMA=="));
    private static final byte[] IMAGE_s_WS_EIBTASKN12 = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDAwMDAw"));
    private static final byte[] IMAGE_s_CUSTOMER_KY = Base64.getDecoder().decode(String.join("",
            "MDAwMDAw"));
    private static final byte[] IMAGE_s_DESIRED_KEY_ACCTCUST = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDAwMDAwMDAwMA=="));
    private static final byte[] IMAGE_s_DESIRED_KEY = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDAwMDAwMDAwMA=="));
    private static final byte[] IMAGE_s_WS_U_TIME = Base64.getDecoder().decode(String.join("",
            "AAAAAAAAAAw="));
    private static final byte[] IMAGE_s_WS_ORIG_DATE = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_WS_ORIG_DATE_GRP_X = Base64.getDecoder().decode(String.join("",
            "ICAuICAuICAgIA=="));
    private static final byte[] IMAGE_s_VAR_REMIX = Base64.getDecoder().decode(String.join("",
            "MDAwMDAw"));
    private static final byte[] IMAGE_s_WS_STOREDC_CUSTOMER = Base64.getDecoder().decode(String.join("",
            "ICAgIDAwMDAwMDAwMDAwMDAwMDAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgIDAwMCAgICAgICAgICA="));
    private static final byte[] IMAGE_s_SQLCODE_DISPLAY = Base64.getDecoder().decode(String.join("",
            "KzAwMDAwMDAw"));
    private static final byte[] IMAGE_s_DELACC_COMMAREA = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAwMDAwMDAwMCAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAgICAgICAgICAgICAAAAAAAAAAAAAAAAAAAAAA"));
    private static final byte[] IMAGE_s_WS_INDEX = Base64.getDecoder().decode(String.join("",
            "AAAAAA=="));
    private static final byte[] IMAGE_s_INQACCCU_COMMAREA = Base64.getDecoder().decode(String.join("",
            "AAAAADAwMDAwMDAwMDAgICAAAAAAAAAAACAgICAgICAgICAgICAgICAgICAgMDAwMDAwMDAgICAgICAgIDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwICAgICAgICAgICAgICAgICAgICAwMDAwMDAwMCAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAgICAgICAgICAgICAgICAgICAgIDAwMDAwMDAwICAgICAgICAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAw",
            "MDAwMDAwMDAwMDAwMDAwMDAwMCAgICAgICAgICAgICAgICAgICAgMDAwMDAwMDAgICAgICAgIDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwICAgICAgICAgICAgICAgICAgICAwMDAwMDAwMCAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAgICAgICAgICAgICAgICAgICAgIDAwMDAwMDAwICAgICAgICAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAw",
            "MDAwMDAwMDAwMDAwMCAgICAgICAgICAgICAgICAgICAgMDAwMDAwMDAgICAgICAgIDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwICAgICAgICAgICAgICAgICAgICAwMDAwMDAwMCAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAgICAgICAgICAgICAgICAgICAgIDAwMDAwMDAwICAgICAgICAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAw",
            "MDAwMDAwMCAgICAgICAgICAgICAgICAgICAgMDAwMDAwMDAgICAgICAgIDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwICAgICAgICAgICAgICAgICAgICAwMDAwMDAwMCAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAgICAgICAgICAgICAgICAgICAgIDAwMDAwMDAwICAgICAgICAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAw",
            "MCAgICAgICAgICAgICAgICAgICAgMDAwMDAwMDAgICAgICAgIDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwICAgICAgICAgICAgICAgICAgICAwMDAwMDAwMCAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAgICAgICAgICAgICAgICAgICAgIDAwMDAwMDAwICAgICAgICAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMCAgICAg",
            "ICAgICAgICAgICAgICAgMDAwMDAwMDAgICAgICAgIDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwICAgICAgICAgICAgICAgICAgICAwMDAwMDAwMCAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAgICAgICAgICAgICAgICAgICAgIDAwMDAwMDAwICAgICAgICAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMCAgICAgICAgICAg",
            "ICAgICAgICAgMDAwMDAwMDAgICAgICAgIDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwICAgICAgICAgICAgICAgICAgICAwMDAwMDAwMCAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDA="));
    private static final byte[] IMAGE_s_INQCUST_COMMAREA = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgIDAwMDAwMDAwMDAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMCAgAAAAAAAAAAA="));
    private static final byte[] IMAGE_s_WS_TIME_DATA = Base64.getDecoder().decode(String.join("",
            "MDAwMDAw"));
    private static final byte[] IMAGE_s_ABNDINFO_REC = Base64.getDecoder().decode(String.join("",
            "AAAAAAAAAAwwMDAwICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgKzAwMDAwMDAwKzAwMDAwMDAwKzAwMDAwMDAwICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_DFHCOMMAREA = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMCAgAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA",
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
    private final Storage s_HOST_PROCTRAN_ROW = new Storage(IMAGE_s_HOST_PROCTRAN_ROW.length);
    private final Storage s_SQLCA = new Storage(IMAGE_s_SQLCA.length);
    private final Storage s_WS_CICS_WORK_AREA = new Storage(IMAGE_s_WS_CICS_WORK_AREA.length);
    private final Storage s_OUTPUT_DATA = new Storage(IMAGE_s_OUTPUT_DATA.length);
    private final Storage s_OUTPUT_CUST_DATA = new Storage(IMAGE_s_OUTPUT_CUST_DATA.length);
    private final Storage s_PROCTRAN_AREA = new Storage(IMAGE_s_PROCTRAN_AREA.length);
    private final Storage s_RETURNED_DATA = new Storage(IMAGE_s_RETURNED_DATA.length);
    private final Storage s_ACCTCUST_DESIRED_KEY = new Storage(IMAGE_s_ACCTCUST_DESIRED_KEY.length);
    private final Storage s_DB2_DATE_REFORMAT = new Storage(IMAGE_s_DB2_DATE_REFORMAT.length);
    private final Storage s_WS_EIBTASKN12 = new Storage(IMAGE_s_WS_EIBTASKN12.length);
    private final Storage s_CUSTOMER_KY = new Storage(IMAGE_s_CUSTOMER_KY.length);
    private final Storage s_DESIRED_KEY_ACCTCUST = new Storage(IMAGE_s_DESIRED_KEY_ACCTCUST.length);
    private final Storage s_DESIRED_KEY = new Storage(IMAGE_s_DESIRED_KEY.length);
    private final Storage s_WS_U_TIME = new Storage(IMAGE_s_WS_U_TIME.length);
    private final Storage s_WS_ORIG_DATE = new Storage(IMAGE_s_WS_ORIG_DATE.length);
    private final Storage s_WS_ORIG_DATE_GRP_X = new Storage(IMAGE_s_WS_ORIG_DATE_GRP_X.length);
    private final Storage s_VAR_REMIX = new Storage(IMAGE_s_VAR_REMIX.length);
    private final Storage s_WS_STOREDC_CUSTOMER = new Storage(IMAGE_s_WS_STOREDC_CUSTOMER.length);
    private final Storage s_SQLCODE_DISPLAY = new Storage(IMAGE_s_SQLCODE_DISPLAY.length);
    private final Storage s_DELACC_COMMAREA = new Storage(IMAGE_s_DELACC_COMMAREA.length);
    private final Storage s_WS_INDEX = new Storage(IMAGE_s_WS_INDEX.length);
    private final Storage s_INQACCCU_COMMAREA = new Storage(IMAGE_s_INQACCCU_COMMAREA.length);
    private final Storage s_INQCUST_COMMAREA = new Storage(IMAGE_s_INQCUST_COMMAREA.length);
    private final Storage s_WS_TIME_DATA = new Storage(IMAGE_s_WS_TIME_DATA.length);
    private final Storage s_ABNDINFO_REC = new Storage(IMAGE_s_ABNDINFO_REC.length);
    private final Storage s_DFHCOMMAREA = new Storage(IMAGE_s_DFHCOMMAREA.length);
    private final Storage s_DFHEIBLK = new Storage(IMAGE_s_DFHEIBLK.length);
    private final Storage s_GG_RETURN_CODE = new Storage(IMAGE_s_GG_RETURN_CODE.length);

    private final Field f2_SYSIDERR_RETRY = Field.zoned(s_SYSIDERR_RETRY, 0, 3, 0, false, false, false);
    private final Field f5_HOST_PROCTRAN_ROW = Field.group(s_HOST_PROCTRAN_ROW, 0, 96);
    private final Field f6_HV_PROCTRAN_EYECATCHER = Field.alphanumeric(s_HOST_PROCTRAN_ROW, 0, 4, false);
    private final Field f7_HV_PROCTRAN_SORT_CODE = Field.alphanumeric(s_HOST_PROCTRAN_ROW, 4, 6, false);
    private final Field f8_HV_PROCTRAN_ACC_NUMBER = Field.alphanumeric(s_HOST_PROCTRAN_ROW, 10, 8, false);
    private final Field f9_HV_PROCTRAN_DATE = Field.alphanumeric(s_HOST_PROCTRAN_ROW, 18, 10, false);
    private final Field f10_HV_PROCTRAN_TIME = Field.alphanumeric(s_HOST_PROCTRAN_ROW, 28, 6, false);
    private final Field f11_HV_PROCTRAN_REF = Field.alphanumeric(s_HOST_PROCTRAN_ROW, 34, 12, false);
    private final Field f12_HV_PROCTRAN_TYPE = Field.alphanumeric(s_HOST_PROCTRAN_ROW, 46, 3, false);
    private final Field f13_HV_PROCTRAN_DESC = Field.alphanumeric(s_HOST_PROCTRAN_ROW, 49, 40, false);
    private final Field f14_HV_PROCTRAN_AMOUNT = Field.packed(s_HOST_PROCTRAN_ROW, 89, 12, 2, true);
    private final Field f15_SQLCA = Field.group(s_SQLCA, 0, 136);
    private final Field f38_WS_CICS_RESP = Field.binary(s_WS_CICS_WORK_AREA, 0, 8, 0, true, false);
    private final Field f39_WS_CICS_RESP2 = Field.binary(s_WS_CICS_WORK_AREA, 4, 8, 0, true, false);
    private final Field f68_OUTPUT_CUST_DATA = Field.group(s_OUTPUT_CUST_DATA, 0, 259);
    private final Field f72_CUSTOMER_SORTCODE = Field.zoned(s_OUTPUT_CUST_DATA, 4, 6, 0, false, false, false);
    private final Field f73_CUSTOMER_NUMBER = Field.zoned(s_OUTPUT_CUST_DATA, 10, 10, 0, false, false, false);
    private final Field f76_CUSTOMER_DATE_OF_BIRTH = Field.zoned(s_OUTPUT_CUST_DATA, 240, 8, 0, false, false, false);
    private final Field f81_CUSTOMER_CREDIT_SCORE = Field.zoned(s_OUTPUT_CUST_DATA, 248, 3, 0, false, false, false);
    private final Field f82_CUSTOMER_CS_REVIEW_DATE = Field.zoned(s_OUTPUT_CUST_DATA, 251, 8, 0, false, false, false);
    private final Field f179_WS_EIBTASKN12 = Field.zoned(s_WS_EIBTASKN12, 0, 12, 0, false, false, false);
    private final Field f190_DESIRED_KEY = Field.group(s_DESIRED_KEY, 0, 16);
    private final Field f191_DESIRED_KEY_SORTCODE = Field.zoned(s_DESIRED_KEY, 0, 6, 0, false, false, false);
    private final Field f192_DESIRED_KEY_CUSTOMER = Field.zoned(s_DESIRED_KEY, 6, 10, 0, false, false, false);
    private final Field f193_WS_U_TIME = Field.packed(s_WS_U_TIME, 0, 15, 0, true);
    private final Field f194_WS_ORIG_DATE = Field.alphanumeric(s_WS_ORIG_DATE, 0, 10, false);
    private final Field f201_WS_ORIG_DATE_GRP_X = Field.group(s_WS_ORIG_DATE_GRP_X, 0, 10);
    private final Field f215_WS_STOREDC_SORTCODE = Field.zoned(s_WS_STOREDC_CUSTOMER, 4, 6, 0, false, false, false);
    private final Field f216_WS_STOREDC_NUMBER = Field.zoned(s_WS_STOREDC_CUSTOMER, 10, 10, 0, false, false, false);
    private final Field f219_WS_STOREDC_DATE_OF_BIRTH = Field.alphanumeric(s_WS_STOREDC_CUSTOMER, 240, 10, false);
    private final Field f221_WS_STOREDC_CS_REVIEW_DATE = Field.alphanumeric(s_WS_STOREDC_CUSTOMER, 253, 10, false);
    private final Field f224_SQLCODE_DISPLAY = Field.zoned(s_SQLCODE_DISPLAY, 0, 8, 0, true, true, true);
    private final Field f225_DELACC_COMMAREA = Field.group(s_DELACC_COMMAREA, 0, 126);
    private final Field f229_DELACC_COMM_ACCNO = Field.zoned(s_DELACC_COMMAREA, 20, 8, 0, false, false, false);
    private final Field f242_DELACC_COMM_APPLID = Field.alphanumeric(s_DELACC_COMMAREA, 102, 8, false);
    private final Field f243_DELACC_COMM_PCB1 = Field.group(s_DELACC_COMMAREA, 110, 8);
    private final Field f246_WS_INDEX = Field.binary(s_WS_INDEX, 0, 8, 0, true, false);
    private final Field f248_INQACCCU_COMMAREA = Field.group(s_INQACCCU_COMMAREA, 0, 1985);
    private final Field f249_NUMBER_OF_ACCOUNTS = Field.binary(s_INQACCCU_COMMAREA, 0, 8, 0, true, false);
    private final Field f250_CUSTOMER_NUMBER = Field.zoned(s_INQACCCU_COMMAREA, 4, 10, 0, false, false, false);
    private final Field f254_COMM_PCB_POINTER = Field.group(s_INQACCCU_COMMAREA, 17, 8);
    private final Field f259_COMM_ACCNO = Field.zoned(s_INQACCCU_COMMAREA, 45, 8, 0, false, false, false);
    private final Field f282_INQCUST_COMMAREA = Field.group(s_INQCUST_COMMAREA, 0, 269);
    private final Field f285_INQCUST_CUSTNO = Field.zoned(s_INQCUST_COMMAREA, 10, 10, 0, false, false, false);
    private final Field f297_INQCUST_INQ_SUCCESS = Field.alphanumeric(s_INQCUST_COMMAREA, 259, 1, false);
    private final Field f298_INQCUST_INQ_FAIL_CD = Field.alphanumeric(s_INQCUST_COMMAREA, 260, 1, false);
    private final Field f301_WS_TIME_NOW = Field.zoned(s_WS_TIME_DATA, 0, 6, 0, false, false, false);
    private final Field f303_WS_TIME_NOW_GRP_HH = Field.zoned(s_WS_TIME_DATA, 0, 2, 0, false, false, false);
    private final Field f304_WS_TIME_NOW_GRP_MM = Field.zoned(s_WS_TIME_DATA, 2, 2, 0, false, false, false);
    private final Field f307_ABNDINFO_REC = Field.group(s_ABNDINFO_REC, 0, 681);
    private final Field f309_ABND_UTIME_KEY = Field.packed(s_ABNDINFO_REC, 0, 15, 0, true);
    private final Field f310_ABND_TASKNO_KEY = Field.zoned(s_ABNDINFO_REC, 8, 4, 0, false, false, false);
    private final Field f311_ABND_APPLID = Field.alphanumeric(s_ABNDINFO_REC, 12, 8, false);
    private final Field f312_ABND_TRANID = Field.alphanumeric(s_ABNDINFO_REC, 20, 4, false);
    private final Field f313_ABND_DATE = Field.alphanumeric(s_ABNDINFO_REC, 24, 10, false);
    private final Field f314_ABND_TIME = Field.alphanumeric(s_ABNDINFO_REC, 34, 8, false);
    private final Field f315_ABND_CODE = Field.alphanumeric(s_ABNDINFO_REC, 42, 4, false);
    private final Field f316_ABND_PROGRAM = Field.alphanumeric(s_ABNDINFO_REC, 46, 8, false);
    private final Field f317_ABND_RESPCODE = Field.zoned(s_ABNDINFO_REC, 54, 8, 0, true, true, true);
    private final Field f318_ABND_RESP2CODE = Field.zoned(s_ABNDINFO_REC, 63, 8, 0, true, true, true);
    private final Field f319_ABND_SQLCODE = Field.zoned(s_ABNDINFO_REC, 72, 8, 0, true, true, true);
    private final Field f320_ABND_FREEFORM = Field.alphanumeric(s_ABNDINFO_REC, 81, 600, false);
    private final Field f322_COMM_EYE = Field.alphanumeric(s_DFHCOMMAREA, 0, 4, false);
    private final Field f323_COMM_SCODE = Field.alphanumeric(s_DFHCOMMAREA, 4, 6, false);
    private final Field f324_COMM_CUSTNO = Field.alphanumeric(s_DFHCOMMAREA, 10, 10, false);
    private final Field f325_COMM_NAME = Field.alphanumeric(s_DFHCOMMAREA, 20, 60, false);
    private final Field f326_COMM_ADDR = Field.alphanumeric(s_DFHCOMMAREA, 80, 160, false);
    private final Field f329_COMM_BIRTH_DAY = Field.zoned(s_DFHCOMMAREA, 240, 2, 0, false, false, false);
    private final Field f330_COMM_BIRTH_MONTH = Field.zoned(s_DFHCOMMAREA, 242, 2, 0, false, false, false);
    private final Field f331_COMM_BIRTH_YEAR = Field.zoned(s_DFHCOMMAREA, 244, 4, 0, false, false, false);
    private final Field f332_COMM_CREDIT_SCORE = Field.zoned(s_DFHCOMMAREA, 248, 3, 0, false, false, false);
    private final Field f335_COMM_CS_REVIEW_DD = Field.zoned(s_DFHCOMMAREA, 251, 2, 0, false, false, false);
    private final Field f336_COMM_CS_REVIEW_MM = Field.zoned(s_DFHCOMMAREA, 253, 2, 0, false, false, false);
    private final Field f337_COMM_CS_REVIEW_YYYY = Field.zoned(s_DFHCOMMAREA, 255, 4, 0, false, false, false);
    private final Field f338_COMM_DEL_SUCCESS = Field.alphanumeric(s_DFHCOMMAREA, 259, 1, false);
    private final Field f339_COMM_DEL_FAIL_CD = Field.alphanumeric(s_DFHCOMMAREA, 260, 1, false);
    private final Field f341_EIBTIME = Field.packed(s_DFHEIBLK, 0, 7, 0, true);
    private final Field f342_EIBDATE = Field.packed(s_DFHEIBLK, 4, 7, 0, true);
    private final Field f343_EIBTRNID = Field.alphanumeric(s_DFHEIBLK, 8, 4, false);
    private final Field f344_EIBTASKN = Field.packed(s_DFHEIBLK, 12, 7, 0, true);
    private final Field f345_EIBTRMID = Field.alphanumeric(s_DFHEIBLK, 16, 4, false);
    private final Field f348_EIBCALEN = Field.binary(s_DFHEIBLK, 24, 4, 0, true, false);
    private final Field f369_EIBRESP = Field.binary(s_DFHEIBLK, 76, 8, 0, true, false);
    private final Field f370_EIBRESP2 = Field.binary(s_DFHEIBLK, 80, 8, 0, true, false);
    private final Field f372_GG_RETURN_CODE = Field.binary(s_GG_RETURN_CODE, 0, 4, 0, true, false);
    private BigDecimal f1_SORTCODE;  // SORTCODE PIC 9(6) DISPLAY
    private BigDecimal f3_FILE_RETRY;  // FILE-RETRY PIC 999 DISPLAY
    private String f4_WS_EXIT_RETRY_LOOP;  // WS-EXIT-RETRY-LOOP PIC X
    private String f16_SQLCAID;  // SQLCAID PIC X(8)
    private long f17_SQLCABC;  // SQLCABC PIC S9(9) COMP-5
    private long f18_SQLCODE;  // SQLCODE PIC S9(9) COMP-5
    private long f20_SQLERRML;  // SQLERRML PIC S9(4) COMP-5
    private String f21_SQLERRMC;  // SQLERRMC PIC X(70)
    private String f22_SQLERRP;  // SQLERRP PIC X(8)
    private String f25_SQLWARN0;  // SQLWARN0 PIC X
    private String f26_SQLWARN1;  // SQLWARN1 PIC X
    private String f27_SQLWARN2;  // SQLWARN2 PIC X
    private String f28_SQLWARN3;  // SQLWARN3 PIC X
    private String f29_SQLWARN4;  // SQLWARN4 PIC X
    private String f30_SQLWARN5;  // SQLWARN5 PIC X
    private String f31_SQLWARN6;  // SQLWARN6 PIC X
    private String f32_SQLWARN7;  // SQLWARN7 PIC X
    private String f33_SQLWARN8;  // SQLWARN8 PIC X
    private String f34_SQLWARN9;  // SQLWARN9 PIC X
    private String f35_SQLWARNA;  // SQLWARNA PIC X
    private String f36_SQLSTATE;  // SQLSTATE PIC X(5)
    private String f40_EXIT_BROWSE_LOOP;  // EXIT-BROWSE-LOOP PIC X
    private String f43_ACCOUNT_EYE_CATCHER;  // ACCOUNT-EYE-CATCHER PIC X(4)
    private BigDecimal f44_ACCOUNT_CUST_NO;  // ACCOUNT-CUST-NO PIC 9(10) DISPLAY
    private BigDecimal f46_ACCOUNT_SORT_CODE;  // ACCOUNT-SORT-CODE PIC 9(6) DISPLAY
    private BigDecimal f47_ACCOUNT_NUMBER;  // ACCOUNT-NUMBER PIC 9(8) DISPLAY
    private String f48_ACCOUNT_TYPE;  // ACCOUNT-TYPE PIC X(8)
    private BigDecimal f49_ACCOUNT_INTEREST_RATE;  // ACCOUNT-INTEREST-RATE PIC 9(4)V99 DISPLAY
    private BigDecimal f55_ACCOUNT_OVERDRAFT_LIMIT;  // ACCOUNT-OVERDRAFT-LIMIT PIC 9(8) DISPLAY
    private BigDecimal f66_ACCOUNT_AVAILABLE_BALANCE;  // ACCOUNT-AVAILABLE-BALANCE PIC S9(10)V99 DISPLAY
    private BigDecimal f67_ACCOUNT_ACTUAL_BALANCE;  // ACCOUNT-ACTUAL-BALANCE PIC S9(10)V99 DISPLAY
    private String f70_CUSTOMER_EYECATCHER;  // CUSTOMER-EYECATCHER PIC X(4)
    private String f74_CUSTOMER_NAME;  // CUSTOMER-NAME PIC X(60)
    private String f75_CUSTOMER_ADDRESS;  // CUSTOMER-ADDRESS PIC X(160)
    private BigDecimal f94_PROC_TRAN_SORT_CODE;  // PROC-TRAN-SORT-CODE PIC 9(6) DISPLAY
    private BigDecimal f95_PROC_TRAN_NUMBER;  // PROC-TRAN-NUMBER PIC 9(8) DISPLAY
    private BigDecimal f106_PROC_TRAN_REF;  // PROC-TRAN-REF PIC 9(12) DISPLAY
    private String f107_PROC_TRAN_TYPE;  // PROC-TRAN-TYPE PIC X(3)
    private BigDecimal f151_PROC_TRAN_AMOUNT;  // PROC-TRAN-AMOUNT PIC S9(10)V99 DISPLAY
    private long f152_PROCTRAN_RIDFLD;  // PROCTRAN-RIDFLD PIC S9(8) BINARY
    private BigDecimal f153_PROCTRAN_RETRY;  // PROCTRAN-RETRY PIC 999 DISPLAY
    private BigDecimal f154_ACCOUNT_ACT_BAL_STORE;  // ACCOUNT-ACT-BAL-STORE PIC S9(10)V99 DISPLAY
    private String f156_RETURNED_EYE_CATCHER;  // RETURNED-EYE-CATCHER PIC X(4)
    private BigDecimal f157_RETURNED_CUST_NO;  // RETURNED-CUST-NO PIC 9(10) DISPLAY
    private BigDecimal f159_RETURNED_SORT_CODE;  // RETURNED-SORT-CODE PIC 9(6) DISPLAY
    private BigDecimal f160_RETURNED_NUMBER;  // RETURNED-NUMBER PIC 9(8) DISPLAY
    private String f161_RETURNED_TYPE;  // RETURNED-TYPE PIC X(8)
    private BigDecimal f162_RETURNED_INTEREST_RATE;  // RETURNED-INTEREST-RATE PIC 9(4)V99 DISPLAY
    private BigDecimal f163_RETURNED_OPENED;  // RETURNED-OPENED PIC 9(8) DISPLAY
    private BigDecimal f164_RETURNED_OVERDRAFT_LIMIT;  // RETURNED-OVERDRAFT-LIMIT PIC 9(8) DISPLAY
    private BigDecimal f165_RETURNED_LAST_STMT_DATE;  // RETURNED-LAST-STMT-DATE PIC 9(8) DISPLAY
    private BigDecimal f166_RETURNED_NEXT_STMT_DATE;  // RETURNED-NEXT-STMT-DATE PIC 9(8) DISPLAY
    private BigDecimal f167_RETURNED_AVAILABLE_BALANCE;  // RETURNED-AVAILABLE-BALANCE PIC S9(10)V99 DISPLAY
    private BigDecimal f168_RETURNED_ACTUAL_BALANCE;  // RETURNED-ACTUAL-BALANCE PIC S9(10)V99 DISPLAY
    private BigDecimal f171_DB2_DATE_REF_YR;  // DB2-DATE-REF-YR PIC 9(4) DISPLAY
    private BigDecimal f173_DB2_DATE_REF_MNTH;  // DB2-DATE-REF-MNTH PIC 99 DISPLAY
    private BigDecimal f175_DB2_DATE_REF_DAY;  // DB2-DATE-REF-DAY PIC 99 DISPLAY
    private String f176_DB2_EXIT_LOOP;  // DB2-EXIT-LOOP PIC X
    private long f177_FETCH_DATA_CNT;  // FETCH-DATA-CNT PIC 9(4) BINARY
    private long f178_WS_CUST_ALT_KEY_LEN;  // WS-CUST-ALT-KEY-LEN PIC S9(4) BINARY
    private long f180_WS_CNT;  // WS-CNT PIC S9(4) BINARY
    private BigDecimal f182_REQUIRED_SORT_CODE;  // REQUIRED-SORT-CODE PIC 9(6) DISPLAY
    private long f183_WS_ACC_KEY_LEN;  // WS-ACC-KEY-LEN PIC S9(4) BINARY
    private long f184_WS_ACC_NUM;  // WS-ACC-NUM PIC S9(4) BINARY
    private long f185_WS_CUST_KEY_LEN;  // WS-CUST-KEY-LEN PIC S9(4) BINARY
    private long f186_WS_CUST_NUM;  // WS-CUST-NUM PIC S9(4) BINARY
    private BigDecimal f188_DESIRED_KEY_CUSTOMER_ACCTCUST;  // DESIRED-KEY-CUSTOMER-ACCTCUST PIC 9(10) DISPLAY
    private BigDecimal f189_DESIRED_KEY_SORTCODE_ACCTCUST;  // DESIRED-KEY-SORTCODE-ACCTCUST PIC 9(6) DISPLAY
    private String f202_WS_ORIG_DATE_DD_X;  // WS-ORIG-DATE-DD-X PIC XX
    private String f204_WS_ORIG_DATE_MM_X;  // WS-ORIG-DATE-MM-X PIC XX
    private String f206_WS_ORIG_DATE_YYYY_X;  // WS-ORIG-DATE-YYYY-X PIC X(4)
    private BigDecimal f207_REMIX_STMT_DATE;  // REMIX-STMT-DATE PIC 9(8) DISPLAY
    private String f208_WS_APPLID;  // WS-APPLID PIC X(8)
    private String f214_WS_STOREDC_EYECATCHER;  // WS-STOREDC-EYECATCHER PIC X(4)
    private String f217_WS_STOREDC_NAME;  // WS-STOREDC-NAME PIC X(60)
    private String f218_WS_STOREDC_ADDRESS;  // WS-STOREDC-ADDRESS PIC X(160)
    private BigDecimal f220_WS_STOREDC_CREDIT_SCORE;  // WS-STOREDC-CREDIT-SCORE PIC 9(3) DISPLAY
    private String f222_WS_NONE_LEFT;  // WS-NONE-LEFT PIC X
    private String f223_WS_EXIT_FETCH;  // WS-EXIT-FETCH PIC X
    private long f245_WS_TOKEN;  // WS-TOKEN PIC S9(8) BINARY
    private String f247_INQACCCU_PROGRAM;  // INQACCCU-PROGRAM PIC X(8)
    private String f280_STORM_DRAIN_CONDITION;  // STORM-DRAIN-CONDITION PIC X(20)
    private String f281_INQCUST_PROGRAM;  // INQCUST-PROGRAM PIC X(8)
    private String f306_WS_ABEND_PGM;  // WS-ABEND-PGM PIC X(8)
    /** OUTPUT-CUST-DATA's bytes, its typed fields written into them first. */
    private Field pack_f68_OUTPUT_CUST_DATA() {
        Cobol.putText(Field.alphanumeric(s_OUTPUT_CUST_DATA, 0, 4, false), f70_CUSTOMER_EYECATCHER, CS);
        Cobol.putText(Field.alphanumeric(s_OUTPUT_CUST_DATA, 20, 60, false), f74_CUSTOMER_NAME, CS);
        Cobol.putText(Field.alphanumeric(s_OUTPUT_CUST_DATA, 80, 160, false), f75_CUSTOMER_ADDRESS, CS);
        return f68_OUTPUT_CUST_DATA;
    }

    /** OUTPUT-CUST-DATA's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_f68_OUTPUT_CUST_DATA() {
        f70_CUSTOMER_EYECATCHER = Cobol.text(Field.alphanumeric(s_OUTPUT_CUST_DATA, 0, 4, false), CS);
        f74_CUSTOMER_NAME = Cobol.text(Field.alphanumeric(s_OUTPUT_CUST_DATA, 20, 60, false), CS);
        f75_CUSTOMER_ADDRESS = Cobol.text(Field.alphanumeric(s_OUTPUT_CUST_DATA, 80, 160, false), CS);
    }

    /** WS-ORIG-DATE-GRP-X's bytes, its typed fields written into them first. */
    private Field pack_f201_WS_ORIG_DATE_GRP_X() {
        Cobol.putText(Field.alphanumeric(s_WS_ORIG_DATE_GRP_X, 0, 2, false), f202_WS_ORIG_DATE_DD_X, CS);
        Cobol.putText(Field.alphanumeric(s_WS_ORIG_DATE_GRP_X, 3, 2, false), f204_WS_ORIG_DATE_MM_X, CS);
        Cobol.putText(Field.alphanumeric(s_WS_ORIG_DATE_GRP_X, 6, 4, false), f206_WS_ORIG_DATE_YYYY_X, CS);
        return f201_WS_ORIG_DATE_GRP_X;
    }

    /** WS-ORIG-DATE-GRP-X's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_f201_WS_ORIG_DATE_GRP_X() {
        f202_WS_ORIG_DATE_DD_X = Cobol.text(Field.alphanumeric(s_WS_ORIG_DATE_GRP_X, 0, 2, false), CS);
        f204_WS_ORIG_DATE_MM_X = Cobol.text(Field.alphanumeric(s_WS_ORIG_DATE_GRP_X, 3, 2, false), CS);
        f206_WS_ORIG_DATE_YYYY_X = Cobol.text(Field.alphanumeric(s_WS_ORIG_DATE_GRP_X, 6, 4, false), CS);
    }

    /** SQLCA's bytes, its typed fields written into them first. */
    private Field pack_f15_SQLCA() {
        Cobol.putText(Field.alphanumeric(s_SQLCA, 0, 8, false), f16_SQLCAID, CS);
        Cobol.putBinary(Field.binary(s_SQLCA, 8, 9, 0, true, true), f17_SQLCABC);
        Cobol.putBinary(Field.binary(s_SQLCA, 12, 9, 0, true, true), f18_SQLCODE);
        Cobol.putBinary(Field.binary(s_SQLCA, 16, 4, 0, true, true), f20_SQLERRML);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 18, 70, false), f21_SQLERRMC, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 88, 8, false), f22_SQLERRP, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 120, 1, false), f25_SQLWARN0, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 121, 1, false), f26_SQLWARN1, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 122, 1, false), f27_SQLWARN2, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 123, 1, false), f28_SQLWARN3, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 124, 1, false), f29_SQLWARN4, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 125, 1, false), f30_SQLWARN5, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 126, 1, false), f31_SQLWARN6, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 127, 1, false), f32_SQLWARN7, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 128, 1, false), f33_SQLWARN8, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 129, 1, false), f34_SQLWARN9, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 130, 1, false), f35_SQLWARNA, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 131, 5, false), f36_SQLSTATE, CS);
        return f15_SQLCA;
    }

    /** SQLCA's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_f15_SQLCA() {
        f16_SQLCAID = Cobol.text(Field.alphanumeric(s_SQLCA, 0, 8, false), CS);
        f17_SQLCABC = Cobol.num(Field.binary(s_SQLCA, 8, 9, 0, true, true), CS).longValue();
        f18_SQLCODE = Cobol.num(Field.binary(s_SQLCA, 12, 9, 0, true, true), CS).longValue();
        f20_SQLERRML = Cobol.num(Field.binary(s_SQLCA, 16, 4, 0, true, true), CS).longValue();
        f21_SQLERRMC = Cobol.text(Field.alphanumeric(s_SQLCA, 18, 70, false), CS);
        f22_SQLERRP = Cobol.text(Field.alphanumeric(s_SQLCA, 88, 8, false), CS);
        f25_SQLWARN0 = Cobol.text(Field.alphanumeric(s_SQLCA, 120, 1, false), CS);
        f26_SQLWARN1 = Cobol.text(Field.alphanumeric(s_SQLCA, 121, 1, false), CS);
        f27_SQLWARN2 = Cobol.text(Field.alphanumeric(s_SQLCA, 122, 1, false), CS);
        f28_SQLWARN3 = Cobol.text(Field.alphanumeric(s_SQLCA, 123, 1, false), CS);
        f29_SQLWARN4 = Cobol.text(Field.alphanumeric(s_SQLCA, 124, 1, false), CS);
        f30_SQLWARN5 = Cobol.text(Field.alphanumeric(s_SQLCA, 125, 1, false), CS);
        f31_SQLWARN6 = Cobol.text(Field.alphanumeric(s_SQLCA, 126, 1, false), CS);
        f32_SQLWARN7 = Cobol.text(Field.alphanumeric(s_SQLCA, 127, 1, false), CS);
        f33_SQLWARN8 = Cobol.text(Field.alphanumeric(s_SQLCA, 128, 1, false), CS);
        f34_SQLWARN9 = Cobol.text(Field.alphanumeric(s_SQLCA, 129, 1, false), CS);
        f35_SQLWARNA = Cobol.text(Field.alphanumeric(s_SQLCA, 130, 1, false), CS);
        f36_SQLSTATE = Cobol.text(Field.alphanumeric(s_SQLCA, 131, 5, false), CS);
    }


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
            java.util.Map.entry("PTD999", 23),
            java.util.Map.entry("PTD010", 22),
            java.util.Map.entry("POPULATE-TIME-DATE", 21),
            java.util.Map.entry("GMOFH999", 20),
            java.util.Map.entry("GMOFH010", 19),
            java.util.Map.entry("GET-ME-OUT-OF-HERE", 18),
            java.util.Map.entry("WPCD999", 17),
            java.util.Map.entry("WPCD010", 16),
            java.util.Map.entry("WRITE-PROCTRAN-CUST-DB2", 15),
            java.util.Map.entry("WPC999", 14),
            java.util.Map.entry("WPC010", 13),
            java.util.Map.entry("WRITE-PROCTRAN-CUST", 12),
            java.util.Map.entry("DCV999", 11),
            java.util.Map.entry("DCV010", 10),
            java.util.Map.entry("DEL-CUST-VSAM", 9),
            java.util.Map.entry("GAC999", 8),
            java.util.Map.entry("GAC010", 7),
            java.util.Map.entry("GET-ACCOUNTS", 6),
            java.util.Map.entry("DA999", 5),
            java.util.Map.entry("DA010", 4),
            java.util.Map.entry("DELETE-ACCOUNTS", 3),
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

    private void in_DelcusDfhcommarea(DelcusDfhcommarea d, Storage s, int base) {
        if (d == null) {
            return;
        }
        Cobol.move(d.getCommEye() == null ? "" : d.getCommEye(), Field.alphanumeric(s, base + 0, 4, false), CS);
        Cobol.move(d.getCommScode() == null ? "" : d.getCommScode(), Field.alphanumeric(s, base + 4, 6, false), CS);
        Cobol.move(d.getCommCustno() == null ? "" : d.getCommCustno(), Field.alphanumeric(s, base + 10, 10, false), CS);
        Cobol.move(d.getCommName() == null ? "" : d.getCommName(), Field.alphanumeric(s, base + 20, 60, false), CS);
        Cobol.move(d.getCommAddr() == null ? "" : d.getCommAddr(), Field.alphanumeric(s, base + 80, 160, false), CS);
        Cobol.move(d.getCommDob() == null ? BigDecimal.ZERO : new BigDecimal(d.getCommDob().toString()), Field.zoned(s, base + 240, 8, 0, false, false, false), CS);
        Cobol.move(d.getCommCreditScore() == null ? BigDecimal.ZERO : new BigDecimal(d.getCommCreditScore().toString()), Field.zoned(s, base + 248, 3, 0, false, false, false), CS);
        Cobol.move(d.getCommCsReviewDate() == null ? BigDecimal.ZERO : new BigDecimal(d.getCommCsReviewDate().toString()), Field.zoned(s, base + 251, 8, 0, false, false, false), CS);
        Cobol.move(d.getCommDelSuccess() == null ? "" : d.getCommDelSuccess(), Field.alphanumeric(s, base + 259, 1, false), CS);
        Cobol.move(d.getCommDelFailCd() == null ? "" : d.getCommDelFailCd(), Field.alphanumeric(s, base + 260, 1, false), CS);
    }

    private void fill_DelcusDfhcommarea(DelcusDfhcommarea d, Storage s, int base) {
        d.setCommEye(Cobol.text(Field.alphanumeric(s, base + 0, 4, false), CS));
        d.setCommScode(Cobol.text(Field.alphanumeric(s, base + 4, 6, false), CS));
        d.setCommCustno(Cobol.text(Field.alphanumeric(s, base + 10, 10, false), CS));
        d.setCommName(Cobol.text(Field.alphanumeric(s, base + 20, 60, false), CS));
        d.setCommAddr(Cobol.text(Field.alphanumeric(s, base + 80, 160, false), CS));
        d.setCommDob(Cobol.num(Field.zoned(s, base + 240, 8, 0, false, false, false), CS).intValue());
        d.setCommCreditScore(Cobol.num(Field.zoned(s, base + 248, 3, 0, false, false, false), CS).intValue());
        d.setCommCsReviewDate(Cobol.num(Field.zoned(s, base + 251, 8, 0, false, false, false), CS).intValue());
        d.setCommDelSuccess(Cobol.text(Field.alphanumeric(s, base + 259, 1, false), CS));
        d.setCommDelFailCd(Cobol.text(Field.alphanumeric(s, base + 260, 1, false), CS));
    }

    private DelcusDfhcommarea out_DelcusDfhcommarea(Storage s, int base) {
        DelcusDfhcommarea d = new DelcusDfhcommarea();
        fill_DelcusDfhcommarea(d, s, base);
        return d;
    }


    private final OutputDataRepository outputDataRepository;
    private final ProctranRepository proctranRepository;
    private final DatasetResolver datasets;
    private final CobolFiles files;
    private final MainframeClock clock;

    public DelcusService(OutputDataRepository outputDataRepository, ProctranRepository proctranRepository, DatasetResolver datasets, CobolFiles files, MainframeClock clock) {
        this.outputDataRepository = outputDataRepository;
        this.proctranRepository = proctranRepository;
        this.datasets = datasets;
        this.files = files;
        this.clock = clock;
    }

    /** WORKING-STORAGE (and every storage) as its VALUE clauses set it: each entry point starts from here. */
    private void initialState() {
        System.arraycopy(IMAGE_s_SYSIDERR_RETRY, 0, s_SYSIDERR_RETRY.bytes, 0, IMAGE_s_SYSIDERR_RETRY.length);
        System.arraycopy(IMAGE_s_HOST_PROCTRAN_ROW, 0, s_HOST_PROCTRAN_ROW.bytes, 0, IMAGE_s_HOST_PROCTRAN_ROW.length);
        System.arraycopy(IMAGE_s_SQLCA, 0, s_SQLCA.bytes, 0, IMAGE_s_SQLCA.length);
        System.arraycopy(IMAGE_s_WS_CICS_WORK_AREA, 0, s_WS_CICS_WORK_AREA.bytes, 0, IMAGE_s_WS_CICS_WORK_AREA.length);
        System.arraycopy(IMAGE_s_OUTPUT_DATA, 0, s_OUTPUT_DATA.bytes, 0, IMAGE_s_OUTPUT_DATA.length);
        System.arraycopy(IMAGE_s_OUTPUT_CUST_DATA, 0, s_OUTPUT_CUST_DATA.bytes, 0, IMAGE_s_OUTPUT_CUST_DATA.length);
        System.arraycopy(IMAGE_s_PROCTRAN_AREA, 0, s_PROCTRAN_AREA.bytes, 0, IMAGE_s_PROCTRAN_AREA.length);
        System.arraycopy(IMAGE_s_RETURNED_DATA, 0, s_RETURNED_DATA.bytes, 0, IMAGE_s_RETURNED_DATA.length);
        System.arraycopy(IMAGE_s_ACCTCUST_DESIRED_KEY, 0, s_ACCTCUST_DESIRED_KEY.bytes, 0, IMAGE_s_ACCTCUST_DESIRED_KEY.length);
        System.arraycopy(IMAGE_s_DB2_DATE_REFORMAT, 0, s_DB2_DATE_REFORMAT.bytes, 0, IMAGE_s_DB2_DATE_REFORMAT.length);
        System.arraycopy(IMAGE_s_WS_EIBTASKN12, 0, s_WS_EIBTASKN12.bytes, 0, IMAGE_s_WS_EIBTASKN12.length);
        System.arraycopy(IMAGE_s_CUSTOMER_KY, 0, s_CUSTOMER_KY.bytes, 0, IMAGE_s_CUSTOMER_KY.length);
        System.arraycopy(IMAGE_s_DESIRED_KEY_ACCTCUST, 0, s_DESIRED_KEY_ACCTCUST.bytes, 0, IMAGE_s_DESIRED_KEY_ACCTCUST.length);
        System.arraycopy(IMAGE_s_DESIRED_KEY, 0, s_DESIRED_KEY.bytes, 0, IMAGE_s_DESIRED_KEY.length);
        System.arraycopy(IMAGE_s_WS_U_TIME, 0, s_WS_U_TIME.bytes, 0, IMAGE_s_WS_U_TIME.length);
        System.arraycopy(IMAGE_s_WS_ORIG_DATE, 0, s_WS_ORIG_DATE.bytes, 0, IMAGE_s_WS_ORIG_DATE.length);
        System.arraycopy(IMAGE_s_WS_ORIG_DATE_GRP_X, 0, s_WS_ORIG_DATE_GRP_X.bytes, 0, IMAGE_s_WS_ORIG_DATE_GRP_X.length);
        System.arraycopy(IMAGE_s_VAR_REMIX, 0, s_VAR_REMIX.bytes, 0, IMAGE_s_VAR_REMIX.length);
        System.arraycopy(IMAGE_s_WS_STOREDC_CUSTOMER, 0, s_WS_STOREDC_CUSTOMER.bytes, 0, IMAGE_s_WS_STOREDC_CUSTOMER.length);
        System.arraycopy(IMAGE_s_SQLCODE_DISPLAY, 0, s_SQLCODE_DISPLAY.bytes, 0, IMAGE_s_SQLCODE_DISPLAY.length);
        System.arraycopy(IMAGE_s_DELACC_COMMAREA, 0, s_DELACC_COMMAREA.bytes, 0, IMAGE_s_DELACC_COMMAREA.length);
        System.arraycopy(IMAGE_s_WS_INDEX, 0, s_WS_INDEX.bytes, 0, IMAGE_s_WS_INDEX.length);
        System.arraycopy(IMAGE_s_INQACCCU_COMMAREA, 0, s_INQACCCU_COMMAREA.bytes, 0, IMAGE_s_INQACCCU_COMMAREA.length);
        System.arraycopy(IMAGE_s_INQCUST_COMMAREA, 0, s_INQCUST_COMMAREA.bytes, 0, IMAGE_s_INQCUST_COMMAREA.length);
        System.arraycopy(IMAGE_s_WS_TIME_DATA, 0, s_WS_TIME_DATA.bytes, 0, IMAGE_s_WS_TIME_DATA.length);
        System.arraycopy(IMAGE_s_ABNDINFO_REC, 0, s_ABNDINFO_REC.bytes, 0, IMAGE_s_ABNDINFO_REC.length);
        System.arraycopy(IMAGE_s_DFHCOMMAREA, 0, s_DFHCOMMAREA.bytes, 0, IMAGE_s_DFHCOMMAREA.length);
        System.arraycopy(IMAGE_s_DFHEIBLK, 0, s_DFHEIBLK.bytes, 0, IMAGE_s_DFHEIBLK.length);
        System.arraycopy(IMAGE_s_GG_RETURN_CODE, 0, s_GG_RETURN_CODE.bytes, 0, IMAGE_s_GG_RETURN_CODE.length);
        f1_SORTCODE = new BigDecimal("987654");
        f3_FILE_RETRY = new BigDecimal("0");
        f4_WS_EXIT_RETRY_LOOP = " ";
        f16_SQLCAID = "        ";
        f17_SQLCABC = 0L;
        f18_SQLCODE = 0L;
        f20_SQLERRML = 0L;
        f21_SQLERRMC = "                                                                      ";
        f22_SQLERRP = "        ";
        f25_SQLWARN0 = " ";
        f26_SQLWARN1 = " ";
        f27_SQLWARN2 = " ";
        f28_SQLWARN3 = " ";
        f29_SQLWARN4 = " ";
        f30_SQLWARN5 = " ";
        f31_SQLWARN6 = " ";
        f32_SQLWARN7 = " ";
        f33_SQLWARN8 = " ";
        f34_SQLWARN9 = " ";
        f35_SQLWARNA = " ";
        f36_SQLSTATE = "     ";
        f40_EXIT_BROWSE_LOOP = "N";
        f43_ACCOUNT_EYE_CATCHER = "    ";
        f44_ACCOUNT_CUST_NO = new BigDecimal("0");
        f46_ACCOUNT_SORT_CODE = new BigDecimal("0");
        f47_ACCOUNT_NUMBER = new BigDecimal("0");
        f48_ACCOUNT_TYPE = "        ";
        f49_ACCOUNT_INTEREST_RATE = new BigDecimal("0");
        f55_ACCOUNT_OVERDRAFT_LIMIT = new BigDecimal("0");
        f66_ACCOUNT_AVAILABLE_BALANCE = new BigDecimal("0");
        f67_ACCOUNT_ACTUAL_BALANCE = new BigDecimal("0");
        f70_CUSTOMER_EYECATCHER = "    ";
        f74_CUSTOMER_NAME = "                                                            ";
        f75_CUSTOMER_ADDRESS = "                                                                                                                                                                ";
        f94_PROC_TRAN_SORT_CODE = new BigDecimal("0");
        f95_PROC_TRAN_NUMBER = new BigDecimal("0");
        f106_PROC_TRAN_REF = new BigDecimal("0");
        f107_PROC_TRAN_TYPE = "   ";
        f151_PROC_TRAN_AMOUNT = new BigDecimal("0");
        f152_PROCTRAN_RIDFLD = 0L;
        f153_PROCTRAN_RETRY = new BigDecimal("0");
        f154_ACCOUNT_ACT_BAL_STORE = new BigDecimal("0");
        f156_RETURNED_EYE_CATCHER = "    ";
        f157_RETURNED_CUST_NO = new BigDecimal("0");
        f159_RETURNED_SORT_CODE = new BigDecimal("0");
        f160_RETURNED_NUMBER = new BigDecimal("0");
        f161_RETURNED_TYPE = "        ";
        f162_RETURNED_INTEREST_RATE = new BigDecimal("0");
        f163_RETURNED_OPENED = new BigDecimal("0");
        f164_RETURNED_OVERDRAFT_LIMIT = new BigDecimal("0");
        f165_RETURNED_LAST_STMT_DATE = new BigDecimal("0");
        f166_RETURNED_NEXT_STMT_DATE = new BigDecimal("0");
        f167_RETURNED_AVAILABLE_BALANCE = new BigDecimal("0");
        f168_RETURNED_ACTUAL_BALANCE = new BigDecimal("0");
        f171_DB2_DATE_REF_YR = new BigDecimal("0");
        f173_DB2_DATE_REF_MNTH = new BigDecimal("0");
        f175_DB2_DATE_REF_DAY = new BigDecimal("0");
        f176_DB2_EXIT_LOOP = " ";
        f177_FETCH_DATA_CNT = 0L;
        f178_WS_CUST_ALT_KEY_LEN = 10L;
        f180_WS_CNT = 0L;
        f182_REQUIRED_SORT_CODE = new BigDecimal("0");
        f183_WS_ACC_KEY_LEN = 14L;
        f184_WS_ACC_NUM = 0L;
        f185_WS_CUST_KEY_LEN = 16L;
        f186_WS_CUST_NUM = 0L;
        f188_DESIRED_KEY_CUSTOMER_ACCTCUST = new BigDecimal("0");
        f189_DESIRED_KEY_SORTCODE_ACCTCUST = new BigDecimal("0");
        f202_WS_ORIG_DATE_DD_X = "  ";
        f204_WS_ORIG_DATE_MM_X = "  ";
        f206_WS_ORIG_DATE_YYYY_X = "    ";
        f207_REMIX_STMT_DATE = new BigDecimal("0");
        f208_WS_APPLID = "        ";
        f214_WS_STOREDC_EYECATCHER = "    ";
        f217_WS_STOREDC_NAME = "                                                            ";
        f218_WS_STOREDC_ADDRESS = "                                                                                                                                                                ";
        f220_WS_STOREDC_CREDIT_SCORE = new BigDecimal("0");
        f222_WS_NONE_LEFT = "N";
        f223_WS_EXIT_FETCH = "N";
        f245_WS_TOKEN = 0L;
        f247_INQACCCU_PROGRAM = "INQACCCU";
        f280_STORM_DRAIN_CONDITION = "                    ";
        f281_INQCUST_PROGRAM = "INQCUST ";
        f306_WS_ABEND_PGM = "ABNDPROC";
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
        return Cobol.num(f372_GG_RETURN_CODE, CS).intValue();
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
            Cobol.move(task.transid(), f343_EIBTRNID, CS);
            Cobol.move(task.termid() == null ? "" : task.termid(), f345_EIBTRMID, CS);
            Cobol.store(f344_EIBTASKN, BigDecimal.valueOf(task.taskNumber()), false, CS);
            java.time.LocalDateTime now = task.now();
            Cobol.store(f342_EIBDATE, BigDecimal.valueOf((now.getYear() - 1900) * 1000L + now.getDayOfYear()), false, CS);
            Cobol.store(f341_EIBTIME, BigDecimal.valueOf(now.getHour() * 10000L + now.getMinute() * 100L + now.getSecond()), false, CS);
            switch (task.aid() == null ? "" : task.aid()) {
                default -> { }
            }
            Object ca = task.hasCommarea() ? task.commarea(Object.class) : null;
            int calen = 0;
            if (ca instanceof DelcusDfhcommarea x) {
                in_DelcusDfhcommarea(x, s_DFHCOMMAREA, 0);
                caBack = () -> fill_DelcusDfhcommarea(x, s_DFHCOMMAREA, 0);
                calen = DetCics.eibCalen(task, 261);
            } else if (ca instanceof AbndprocDfhcommarea x) {
                in_AbndprocDfhcommarea(x, s_DFHCOMMAREA, 0);
                caBack = () -> fill_AbndprocDfhcommarea(x, s_DFHCOMMAREA, 0);
                calen = DetCics.eibCalen(task, 681);
            } else if (ca instanceof DelaccDfhcommarea x) {
                in_DelaccDfhcommarea(x, s_DFHCOMMAREA, 0);
                caBack = () -> fill_DelaccDfhcommarea(x, s_DFHCOMMAREA, 0);
                calen = DetCics.eibCalen(task, 134);
            } else if (ca instanceof InqacccuDfhcommarea x) {
                in_InqacccuDfhcommarea(x, s_DFHCOMMAREA, 0);
                caBack = () -> fill_InqacccuDfhcommarea(x, s_DFHCOMMAREA, 0);
                calen = DetCics.eibCalen(task, 1985);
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
            Cobol.store(f348_EIBCALEN, BigDecimal.valueOf(calen), false, CS);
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

    public DelcusDfhcommarea handleLink(DelcusDfhcommarea request) {
        CicsTask.Region region = CicsTask.region();
        CicsTask task = region.linked("DELCUS", request);
        region.run(task, "DELCUS", this::runTask);
        return request;
    }

    public DelcusDfhcommarea handleLink(DelcusDfhcommarea request, byte[] area) {
        CicsTask.Region region = CicsTask.region();
        CicsTask task = region.linked("DELCUS", request, area);
        region.run(task, "DELCUS", this::runTask);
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
            return Cobol.num(f372_GG_RETURN_CODE, CS).intValue();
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
        // MOVE SORTCODE TO REQUIRED-SORT-CODE REQUIRED-SORT-CODE OF CUSTOMER-KY DESIRED-KEY-SORTCODE
        f182_REQUIRED_SORT_CODE = Cobol.zoned(f1_SORTCODE, 6, 0, false, false, CS);
        f182_REQUIRED_SORT_CODE = Cobol.zoned(f1_SORTCODE, 6, 0, false, false, CS);
        Cobol.move(f1_SORTCODE, f191_DESIRED_KEY_SORTCODE, CS);
        // MOVE COMM-CUSTNO OF DFHCOMMAREA TO DESIRED-KEY-CUSTOMER
        Cobol.move(f324_COMM_CUSTNO, f192_DESIRED_KEY_CUSTOMER, CS);
        // INITIALIZE INQCUST-COMMAREA
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f282_INQCUST_COMMAREA.storage(), f282_INQCUST_COMMAREA.offset() + 0, 4, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f282_INQCUST_COMMAREA.storage(), f282_INQCUST_COMMAREA.offset() + 4, 6, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f282_INQCUST_COMMAREA.storage(), f282_INQCUST_COMMAREA.offset() + 10, 10, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f282_INQCUST_COMMAREA.storage(), f282_INQCUST_COMMAREA.offset() + 20, 60, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f282_INQCUST_COMMAREA.storage(), f282_INQCUST_COMMAREA.offset() + 80, 160, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f282_INQCUST_COMMAREA.storage(), f282_INQCUST_COMMAREA.offset() + 240, 2, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f282_INQCUST_COMMAREA.storage(), f282_INQCUST_COMMAREA.offset() + 242, 2, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f282_INQCUST_COMMAREA.storage(), f282_INQCUST_COMMAREA.offset() + 244, 4, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f282_INQCUST_COMMAREA.storage(), f282_INQCUST_COMMAREA.offset() + 248, 3, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f282_INQCUST_COMMAREA.storage(), f282_INQCUST_COMMAREA.offset() + 251, 2, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f282_INQCUST_COMMAREA.storage(), f282_INQCUST_COMMAREA.offset() + 253, 2, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f282_INQCUST_COMMAREA.storage(), f282_INQCUST_COMMAREA.offset() + 255, 4, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f282_INQCUST_COMMAREA.storage(), f282_INQCUST_COMMAREA.offset() + 259, 1, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f282_INQCUST_COMMAREA.storage(), f282_INQCUST_COMMAREA.offset() + 260, 1, false), CS);
        Cobol.moveFigurative(Figurative.LOW_VALUES, Field.group(f282_INQCUST_COMMAREA.storage(), f282_INQCUST_COMMAREA.offset() + 261, 8), CS);
        // MOVE COMM-CUSTNO OF DFHCOMMAREA TO INQCUST-CUSTNO
        Cobol.move(f324_COMM_CUSTNO, f285_INQCUST_CUSTNO, CS);
        // EXEC CICS LINK PROGRAM(INQCUST-PROGRAM) COMMAREA(INQCUST-COMMAREA) END-EXEC
        Storage cw3 = Cobol.commarea(f282_INQCUST_COMMAREA, 269);
        InqcustDfhcommarea ca2 = out_InqcustDfhcommarea(Cobol.commarea(f282_INQCUST_COMMAREA, 269), 0);
        String lr1 = task.link(f281_INQCUST_PROGRAM.strip(), ca2, 269, cw3.bytes);
        if ("NORMAL".equals(lr1)) {
            if (!task.linkAreaBack()) { in_InqcustDfhcommarea(ca2, cw3, 0); }
            Cobol.commareaBack(cw3, f282_INQCUST_COMMAREA);
        }
        String exit4 = task.abendExit();
        if (exit4 != null) return GOTO | paragraph(exit4);
        if (task.ended()) throw abended();
        Cobol.store(f369_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr1)), false, CS);
        Cobol.store(f370_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
        if (DetCics.resp(lr1) != 0) {
            int to = condition(DetCics.condition(DetCics.resp(lr1)));
            if (to >= 0) return GOTO | to;
        }
        // IF INQCUST-INQ-SUCCESS = 'N'
        if (Cobol.compare(f297_INQCUST_INQ_SUCCESS, "N", CS) == 0) {
            // MOVE 'N' TO COMM-DEL-SUCCESS
            Cobol.move("N", f338_COMM_DEL_SUCCESS, CS);
            // MOVE INQCUST-INQ-FAIL-CD TO COMM-DEL-FAIL-CD
            Cobol.move(f298_INQCUST_INQ_FAIL_CD, f339_COMM_DEL_FAIL_CD, CS);
            // EXEC CICS RETURN END-EXEC
            caBack.run();
            task.returnTransid(null, null);
            if (true) throw new Goback();
        }
        // PERFORM GET-ACCOUNTS
        perform(6, 8);
        // IF NUMBER-OF-ACCOUNTS > 0
        if (Cobol.num(f249_NUMBER_OF_ACCOUNTS, CS).compareTo(D0) > 0) {
            // PERFORM DELETE-ACCOUNTS
            perform(3, 5);
        }
        // PERFORM DEL-CUST-VSAM
        perform(9, 11);
        // MOVE 'Y' TO COMM-DEL-SUCCESS
        Cobol.move("Y", f338_COMM_DEL_SUCCESS, CS);
        // MOVE ' ' TO COMM-DEL-FAIL-CD
        Cobol.move(" ", f339_COMM_DEL_FAIL_CD, CS);
        // PERFORM GET-ME-OUT-OF-HERE
        perform(18, 20);
        return 2;
    }

    /** A999. */
    private int p2() {
        // EXIT
        return 3;
    }

    /** DELETE-ACCOUNTS. */
    private int p3() {

        return 4;
    }

    /** DA010. */
    private int p4() {
        // PERFORM VARYING WS-INDEX FROM 1 BY 1 UNTIL WS-INDEX > NUMBER-OF-ACCOUNTS
        Cobol.move(D1, f246_WS_INDEX, CS);
        while (!(Cobol.num(f246_WS_INDEX, CS).compareTo(Cobol.num(f249_NUMBER_OF_ACCOUNTS, CS)) > 0)) {
            // INITIALIZE DELACC-COMMAREA
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f225_DELACC_COMMAREA.storage(), f225_DELACC_COMMAREA.offset() + 0, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f225_DELACC_COMMAREA.storage(), f225_DELACC_COMMAREA.offset() + 4, 10, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f225_DELACC_COMMAREA.storage(), f225_DELACC_COMMAREA.offset() + 14, 6, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f225_DELACC_COMMAREA.storage(), f225_DELACC_COMMAREA.offset() + 20, 8, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f225_DELACC_COMMAREA.storage(), f225_DELACC_COMMAREA.offset() + 28, 8, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f225_DELACC_COMMAREA.storage(), f225_DELACC_COMMAREA.offset() + 36, 6, 2, false, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f225_DELACC_COMMAREA.storage(), f225_DELACC_COMMAREA.offset() + 42, 8, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f225_DELACC_COMMAREA.storage(), f225_DELACC_COMMAREA.offset() + 50, 8, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f225_DELACC_COMMAREA.storage(), f225_DELACC_COMMAREA.offset() + 58, 8, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f225_DELACC_COMMAREA.storage(), f225_DELACC_COMMAREA.offset() + 66, 8, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f225_DELACC_COMMAREA.storage(), f225_DELACC_COMMAREA.offset() + 74, 12, 2, true, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f225_DELACC_COMMAREA.storage(), f225_DELACC_COMMAREA.offset() + 86, 12, 2, true, false, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f225_DELACC_COMMAREA.storage(), f225_DELACC_COMMAREA.offset() + 98, 1, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f225_DELACC_COMMAREA.storage(), f225_DELACC_COMMAREA.offset() + 99, 1, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f225_DELACC_COMMAREA.storage(), f225_DELACC_COMMAREA.offset() + 100, 1, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f225_DELACC_COMMAREA.storage(), f225_DELACC_COMMAREA.offset() + 101, 1, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f225_DELACC_COMMAREA.storage(), f225_DELACC_COMMAREA.offset() + 102, 8, false), CS);
            Cobol.moveFigurative(Figurative.LOW_VALUES, Field.group(f225_DELACC_COMMAREA.storage(), f225_DELACC_COMMAREA.offset() + 110, 8), CS);
            Cobol.moveFigurative(Figurative.LOW_VALUES, Field.group(f225_DELACC_COMMAREA.storage(), f225_DELACC_COMMAREA.offset() + 118, 8), CS);
            // MOVE WS-APPLID TO DELACC-COMM-APPLID
            Cobol.move(f208_WS_APPLID, f242_DELACC_COMM_APPLID, CS);
            // MOVE COMM-ACCNO(WS-INDEX) TO DELACC-COMM-ACCNO
            Cobol.move(f259_COMM_ACCNO.at(Cobol.num(f246_WS_INDEX, CS).intValue(), 98), f229_DELACC_COMM_ACCNO, CS);
            // EXEC CICS LINK PROGRAM('DELACC ') COMMAREA(DELACC-COMMAREA) END-EXEC
            Storage cw7 = Cobol.commarea(f225_DELACC_COMMAREA, 134);
            DelaccDfhcommarea ca6 = out_DelaccDfhcommarea(Cobol.commarea(f225_DELACC_COMMAREA, 134), 0);
            String lr5 = task.link("DELACC  ".strip(), ca6, 126, cw7.bytes);
            if ("NORMAL".equals(lr5)) {
                if (!task.linkAreaBack()) { in_DelaccDfhcommarea(ca6, cw7, 0); }
                Cobol.commareaBack(cw7, f225_DELACC_COMMAREA);
            }
            String exit8 = task.abendExit();
            if (exit8 != null) return GOTO | paragraph(exit8);
            if (task.ended()) throw abended();
            Cobol.store(f369_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr5)), false, CS);
            Cobol.store(f370_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
            if (DetCics.resp(lr5) != 0) {
                int to = condition(DetCics.condition(DetCics.resp(lr5)));
                if (to >= 0) return GOTO | to;
            }
            Cobol.store(f246_WS_INDEX, Cobol.receiverNum(f246_WS_INDEX, CS).add(D1), false, CS);
        }
        return 5;
    }

    /** DA999. */
    private int p5() {
        // EXIT
        return 6;
    }

    /** GET-ACCOUNTS. */
    private int p6() {

        return 7;
    }

    /** GAC010. */
    private int p7() {
        // MOVE COMM-CUSTNO OF DFHCOMMAREA TO CUSTOMER-NUMBER OF INQACCCU-COMMAREA
        Cobol.move(f324_COMM_CUSTNO, f250_CUSTOMER_NUMBER, CS);
        // MOVE 20 TO NUMBER-OF-ACCOUNTS IN INQACCCU-COMMAREA
        Cobol.move(D20, f249_NUMBER_OF_ACCOUNTS, CS);
        // SET COMM-PCB-POINTER OF INQACCCU-COMMAREA TO DELACC-COMM-PCB1
        Cobol.move(f243_DELACC_COMM_PCB1, f254_COMM_PCB_POINTER, CS);
        // EXEC CICS LINK PROGRAM('INQACCCU') COMMAREA(INQACCCU-COMMAREA) SYNCONRETURN END-EXEC
        Storage cw11 = Cobol.commarea(f248_INQACCCU_COMMAREA, 1985);
        InqacccuDfhcommarea ca10 = out_InqacccuDfhcommarea(Cobol.commarea(f248_INQACCCU_COMMAREA, 1985), 0);
        String lr9 = task.link("INQACCCU".strip(), ca10, 1985, cw11.bytes);
        if ("NORMAL".equals(lr9)) {
            if (!task.linkAreaBack()) { in_InqacccuDfhcommarea(ca10, cw11, 0); }
            Cobol.commareaBack(cw11, f248_INQACCCU_COMMAREA);
        }
        String exit12 = task.abendExit();
        if (exit12 != null) return GOTO | paragraph(exit12);
        if (task.ended()) throw abended();
        Cobol.store(f369_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr9)), false, CS);
        Cobol.store(f370_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
        if (DetCics.resp(lr9) != 0) {
            int to = condition(DetCics.condition(DetCics.resp(lr9)));
            if (to >= 0) return GOTO | to;
        }
        return 8;
    }

    /** GAC999. */
    private int p8() {
        // EXIT
        return 9;
    }

    /** DEL-CUST-VSAM. */
    private int p9() {

        return 10;
    }

    /** DCV010. */
    private int p10() {
        // INITIALIZE OUTPUT-CUST-DATA
        pack_f68_OUTPUT_CUST_DATA();
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f68_OUTPUT_CUST_DATA.storage(), f68_OUTPUT_CUST_DATA.offset() + 0, 4, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f68_OUTPUT_CUST_DATA.storage(), f68_OUTPUT_CUST_DATA.offset() + 4, 6, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f68_OUTPUT_CUST_DATA.storage(), f68_OUTPUT_CUST_DATA.offset() + 10, 10, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f68_OUTPUT_CUST_DATA.storage(), f68_OUTPUT_CUST_DATA.offset() + 20, 60, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f68_OUTPUT_CUST_DATA.storage(), f68_OUTPUT_CUST_DATA.offset() + 80, 160, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f68_OUTPUT_CUST_DATA.storage(), f68_OUTPUT_CUST_DATA.offset() + 240, 8, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f68_OUTPUT_CUST_DATA.storage(), f68_OUTPUT_CUST_DATA.offset() + 248, 3, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f68_OUTPUT_CUST_DATA.storage(), f68_OUTPUT_CUST_DATA.offset() + 251, 8, 0, false, false, false), CS);
        unpack_f68_OUTPUT_CUST_DATA();
        // EXEC CICS READ FILE('CUSTOMER') RIDFLD(DESIRED-KEY) INTO(OUTPUT-CUST-DATA) UPDATE TOKEN(WS-TOKEN) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
        pack_f68_OUTPUT_CUST_DATA();
        byte[] rec14 = DetCics.bytes(f190_DESIRED_KEY);
        CicsTask.FileRead<byte[]> read13 = task.read("CUSTOMER".stripTrailing(), () -> store("CUSTOMER".stripTrailing()).find(rec14));
        if (read13.record() != null) {
            DetCics.put(f68_OUTPUT_CUST_DATA, read13.record());
            int tok15 = task.holdToken("CUSTOMER".stripTrailing(), store("CUSTOMER".stripTrailing()).keyOf(read13.record()));
            f245_WS_TOKEN = Cobol.binary(BigDecimal.valueOf(tok15), 8, true, false, CS);
        }
        Cobol.store(f369_EIBRESP, BigDecimal.valueOf(read13.resp()), false, CS);
        Cobol.store(f370_EIBRESP2, BigDecimal.valueOf(read13.resp2()), false, CS);
        Cobol.store(f38_WS_CICS_RESP, BigDecimal.valueOf(read13.resp()), false, CS);
        Cobol.store(f39_WS_CICS_RESP2, BigDecimal.valueOf(read13.resp2()), false, CS);
        unpack_f68_OUTPUT_CUST_DATA();
        // IF WS-CICS-RESP = DFHRESP(SYSIDERR)
        if (Cobol.num(f38_WS_CICS_RESP, CS).compareTo(D53) == 0) {
            // PERFORM VARYING SYSIDERR-RETRY FROM 1 BY 1 UNTIL SYSIDERR-RETRY > 100 OR WS-CICS-RESP = DFHRESP(NORMAL) OR WS-CICS-RESP IS NOT EQUAL TO DFHRESP(SYSIDE
            Cobol.move(D1, f2_SYSIDERR_RETRY, CS);
            while (!(((Cobol.cmpNum(f2_SYSIDERR_RETRY, CS).compareTo(D100) > 0 || Cobol.num(f38_WS_CICS_RESP, CS).compareTo(D0) == 0) || !(Cobol.num(f38_WS_CICS_RESP, CS).compareTo(D53) == 0)))) {
                // EXEC CICS DELAY FOR SECONDS(3) END-EXEC
                int[] planned16 = task.planned("DELAY", "-");
                if (planned16[0] == 0) planned16 = task.delayOrInvreq(CicsTask.delayMillis(null, null, null, Long.valueOf(3), null), CicsTask.delayRange(null, null, null, Long.valueOf(3), null), "DELAY out of range");
                Cobol.store(f369_EIBRESP, BigDecimal.valueOf(planned16[0]), false, CS);
                Cobol.store(f370_EIBRESP2, BigDecimal.valueOf(planned16[1]), false, CS);
                if (planned16[0] != 0) {
                    int to = condition(DetCics.condition(planned16[0]));
                    if (to >= 0) return GOTO | to;
                }
                // EXEC CICS READ FILE('CUSTOMER') RIDFLD(DESIRED-KEY) INTO(OUTPUT-CUST-DATA) UPDATE TOKEN(WS-TOKEN) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
                pack_f68_OUTPUT_CUST_DATA();
                byte[] rec18 = DetCics.bytes(f190_DESIRED_KEY);
                CicsTask.FileRead<byte[]> read17 = task.read("CUSTOMER".stripTrailing(), () -> store("CUSTOMER".stripTrailing()).find(rec18));
                if (read17.record() != null) {
                    DetCics.put(f68_OUTPUT_CUST_DATA, read17.record());
                    int tok19 = task.holdToken("CUSTOMER".stripTrailing(), store("CUSTOMER".stripTrailing()).keyOf(read17.record()));
                    f245_WS_TOKEN = Cobol.binary(BigDecimal.valueOf(tok19), 8, true, false, CS);
                }
                Cobol.store(f369_EIBRESP, BigDecimal.valueOf(read17.resp()), false, CS);
                Cobol.store(f370_EIBRESP2, BigDecimal.valueOf(read17.resp2()), false, CS);
                Cobol.store(f38_WS_CICS_RESP, BigDecimal.valueOf(read17.resp()), false, CS);
                Cobol.store(f39_WS_CICS_RESP2, BigDecimal.valueOf(read17.resp2()), false, CS);
                unpack_f68_OUTPUT_CUST_DATA();
                Cobol.store(f2_SYSIDERR_RETRY, Cobol.receiverNum(f2_SYSIDERR_RETRY, CS).add(D1), false, CS);
            }
        }
        // IF WS-CICS-RESP = DFHRESP(NOTFND)
        if (Cobol.num(f38_WS_CICS_RESP, CS).compareTo(D13) == 0) {
            // GO TO DCV999
            if (true) return GOTO | 11;
        }
        // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
        if (!(Cobol.num(f38_WS_CICS_RESP, CS).compareTo(D0) == 0)) {
            // INITIALIZE ABNDINFO-REC
            Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f307_ABNDINFO_REC.storage(), f307_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f307_ABNDINFO_REC.storage(), f307_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f307_ABNDINFO_REC.storage(), f307_ABNDINFO_REC.offset() + 12, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f307_ABNDINFO_REC.storage(), f307_ABNDINFO_REC.offset() + 20, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f307_ABNDINFO_REC.storage(), f307_ABNDINFO_REC.offset() + 24, 10, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f307_ABNDINFO_REC.storage(), f307_ABNDINFO_REC.offset() + 34, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f307_ABNDINFO_REC.storage(), f307_ABNDINFO_REC.offset() + 42, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f307_ABNDINFO_REC.storage(), f307_ABNDINFO_REC.offset() + 46, 8, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f307_ABNDINFO_REC.storage(), f307_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f307_ABNDINFO_REC.storage(), f307_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f307_ABNDINFO_REC.storage(), f307_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f307_ABNDINFO_REC.storage(), f307_ABNDINFO_REC.offset() + 81, 600, false), CS);
            // MOVE EIBRESP TO ABND-RESPCODE
            Cobol.move(f369_EIBRESP, f317_ABND_RESPCODE, CS);
            // MOVE EIBRESP2 TO ABND-RESP2CODE
            Cobol.move(f370_EIBRESP2, f318_ABND_RESP2CODE, CS);
            // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
            DetCics.putText(f311_ABND_APPLID, task.assignApplid(), CS);
            // MOVE EIBTASKN TO ABND-TASKNO-KEY
            Cobol.move(f344_EIBTASKN, f310_ABND_TASKNO_KEY, CS);
            // MOVE EIBTRNID TO ABND-TRANID
            Cobol.move(f343_EIBTRNID, f312_ABND_TRANID, CS);
            // PERFORM POPULATE-TIME-DATE
            perform(21, 23);
            // MOVE WS-ORIG-DATE TO ABND-DATE
            Cobol.move(f194_WS_ORIG_DATE, f313_ABND_DATE, CS);
            // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
            Cobol.string(f314_ABND_TIME, null, CS, Cobol.StringPart.size(f303_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f304_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f304_WS_TIME_NOW_GRP_MM));
            // MOVE WS-U-TIME TO ABND-UTIME-KEY
            Cobol.move(f193_WS_U_TIME, f309_ABND_UTIME_KEY, CS);
            // MOVE 'WPV6' TO ABND-CODE
            Cobol.move("WPV6", f315_ABND_CODE, CS);
            // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
            DetCics.putText(f316_ABND_PROGRAM, "DELCUS  ", CS);
            // MOVE ZEROS TO ABND-SQLCODE
            Cobol.moveFigurative(Figurative.ZEROS, f319_ABND_SQLCODE, CS);
            // STRING 'DCV010 - Unable to READ CUSTOMER VSAM rec ' DELIMITED BY SIZE, 'for key:' DESIRED-KEY DELIMITED BY SIZE, ' EIBRESP=' DELIMITED BY SIZE, ABND-R
            Cobol.string(f320_ABND_FREEFORM, null, CS, Cobol.StringPart.size("DCV010 - Unable to READ CUSTOMER VSAM rec ", CS), Cobol.StringPart.size("for key:", CS), Cobol.StringPart.size(f190_DESIRED_KEY), Cobol.StringPart.size(" EIBRESP=", CS), Cobol.StringPart.size(f317_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f318_ABND_RESP2CODE));
            // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
            Storage cw22 = Cobol.commarea(f307_ABNDINFO_REC, 681);
            AbndprocDfhcommarea ca21 = out_AbndprocDfhcommarea(Cobol.commarea(f307_ABNDINFO_REC, 681), 0);
            String lr20 = task.link(f306_WS_ABEND_PGM.strip(), ca21, 681, cw22.bytes);
            if ("NORMAL".equals(lr20)) {
                if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca21, cw22, 0); }
                Cobol.commareaBack(cw22, f307_ABNDINFO_REC);
            }
            String exit23 = task.abendExit();
            if (exit23 != null) return GOTO | paragraph(exit23);
            if (task.ended()) throw abended();
            Cobol.store(f369_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr20)), false, CS);
            Cobol.store(f370_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
            if (DetCics.resp(lr20) != 0) {
                int to = condition(DetCics.condition(DetCics.resp(lr20)));
                if (to >= 0) return GOTO | to;
            }
            // DISPLAY 'In DELCUS (DCV010) ' 'UNABLE TO READ CUSTOMER VSAM REC' ' RESP CODE=' WS-CICS-RESP, ' RESP2=' WS-CICS-RESP2 'FOR KEY=' DESIRED-KEY
            Sysout.display("In DELCUS (DCV010) ", "UNABLE TO READ CUSTOMER VSAM REC", " RESP CODE=", Cobol.displayText(f38_WS_CICS_RESP, CS), " RESP2=", Cobol.displayText(f39_WS_CICS_RESP2, CS), "FOR KEY=", Cobol.displayText(f190_DESIRED_KEY, CS));
            // EXEC CICS ABEND ABCODE ('WPV6') END-EXEC
            String exit24 = task.abend("WPV6".strip());
            if (exit24 == null) throw abended();
            if (true) return GOTO | paragraph(exit24);
        }
        // MOVE CUSTOMER-EYECATCHER TO WS-STOREDC-EYECATCHER COMM-EYE IN DFHCOMMAREA
        f214_WS_STOREDC_EYECATCHER = f70_CUSTOMER_EYECATCHER;
        Cobol.move(f70_CUSTOMER_EYECATCHER, f322_COMM_EYE, CS);
        // MOVE CUSTOMER-SORTCODE TO WS-STOREDC-SORTCODE COMM-SCODE IN DFHCOMMAREA
        Cobol.move(f72_CUSTOMER_SORTCODE, f215_WS_STOREDC_SORTCODE, CS);
        Cobol.move(f72_CUSTOMER_SORTCODE, f323_COMM_SCODE, CS);
        // MOVE CUSTOMER-NUMBER OF CUSTOMER-RECORD TO WS-STOREDC-NUMBER COMM-CUSTNO IN DFHCOMMAREA
        Cobol.move(f73_CUSTOMER_NUMBER, f216_WS_STOREDC_NUMBER, CS);
        Cobol.move(f73_CUSTOMER_NUMBER, f324_COMM_CUSTNO, CS);
        // MOVE CUSTOMER-NAME TO WS-STOREDC-NAME COMM-NAME IN DFHCOMMAREA
        f217_WS_STOREDC_NAME = f74_CUSTOMER_NAME;
        Cobol.move(f74_CUSTOMER_NAME, f325_COMM_NAME, CS);
        // MOVE CUSTOMER-ADDRESS TO WS-STOREDC-ADDRESS COMM-ADDR IN DFHCOMMAREA
        f218_WS_STOREDC_ADDRESS = f75_CUSTOMER_ADDRESS;
        Cobol.move(f75_CUSTOMER_ADDRESS, f326_COMM_ADDR, CS);
        // MOVE CUSTOMER-DATE-OF-BIRTH(1:2) TO WS-STOREDC-DATE-OF-BIRTH(1:2) COMM-BIRTH-DAY IN DFHCOMMAREA
        Cobol.move(f76_CUSTOMER_DATE_OF_BIRTH.ref(1, Integer.valueOf(2)), f219_WS_STOREDC_DATE_OF_BIRTH.ref(1, Integer.valueOf(2)), CS);
        Cobol.move(f76_CUSTOMER_DATE_OF_BIRTH.ref(1, Integer.valueOf(2)), f329_COMM_BIRTH_DAY, CS);
        // MOVE '/' TO WS-STOREDC-DATE-OF-BIRTH(3:1)
        Cobol.move("/", f219_WS_STOREDC_DATE_OF_BIRTH.ref(3, Integer.valueOf(1)), CS);
        // MOVE CUSTOMER-DATE-OF-BIRTH(3:2) TO WS-STOREDC-DATE-OF-BIRTH(4:2) COMM-BIRTH-MONTH IN DFHCOMMAREA
        Cobol.move(f76_CUSTOMER_DATE_OF_BIRTH.ref(3, Integer.valueOf(2)), f219_WS_STOREDC_DATE_OF_BIRTH.ref(4, Integer.valueOf(2)), CS);
        Cobol.move(f76_CUSTOMER_DATE_OF_BIRTH.ref(3, Integer.valueOf(2)), f330_COMM_BIRTH_MONTH, CS);
        // MOVE '/' TO WS-STOREDC-DATE-OF-BIRTH(6:1)
        Cobol.move("/", f219_WS_STOREDC_DATE_OF_BIRTH.ref(6, Integer.valueOf(1)), CS);
        // MOVE CUSTOMER-DATE-OF-BIRTH(5:4) TO WS-STOREDC-DATE-OF-BIRTH(7:4) COMM-BIRTH-YEAR IN DFHCOMMAREA
        Cobol.move(f76_CUSTOMER_DATE_OF_BIRTH.ref(5, Integer.valueOf(4)), f219_WS_STOREDC_DATE_OF_BIRTH.ref(7, Integer.valueOf(4)), CS);
        Cobol.move(f76_CUSTOMER_DATE_OF_BIRTH.ref(5, Integer.valueOf(4)), f331_COMM_BIRTH_YEAR, CS);
        // MOVE CUSTOMER-CREDIT-SCORE TO WS-STOREDC-CREDIT-SCORE COMM-CREDIT-SCORE
        f220_WS_STOREDC_CREDIT_SCORE = Cobol.zoned(Cobol.num(f81_CUSTOMER_CREDIT_SCORE, CS), 3, 0, false, false, CS);
        Cobol.move(f81_CUSTOMER_CREDIT_SCORE, f332_COMM_CREDIT_SCORE, CS);
        // MOVE CUSTOMER-CS-REVIEW-DATE(1:2) TO WS-STOREDC-CS-REVIEW-DATE(1:2) COMM-CS-REVIEW-DD IN DFHCOMMAREA
        Cobol.move(f82_CUSTOMER_CS_REVIEW_DATE.ref(1, Integer.valueOf(2)), f221_WS_STOREDC_CS_REVIEW_DATE.ref(1, Integer.valueOf(2)), CS);
        Cobol.move(f82_CUSTOMER_CS_REVIEW_DATE.ref(1, Integer.valueOf(2)), f335_COMM_CS_REVIEW_DD, CS);
        // MOVE '/' TO WS-STOREDC-CS-REVIEW-DATE(3:1)
        Cobol.move("/", f221_WS_STOREDC_CS_REVIEW_DATE.ref(3, Integer.valueOf(1)), CS);
        // MOVE CUSTOMER-CS-REVIEW-DATE(3:2) TO WS-STOREDC-CS-REVIEW-DATE(4:2) COMM-CS-REVIEW-MM IN DFHCOMMAREA
        Cobol.move(f82_CUSTOMER_CS_REVIEW_DATE.ref(3, Integer.valueOf(2)), f221_WS_STOREDC_CS_REVIEW_DATE.ref(4, Integer.valueOf(2)), CS);
        Cobol.move(f82_CUSTOMER_CS_REVIEW_DATE.ref(3, Integer.valueOf(2)), f336_COMM_CS_REVIEW_MM, CS);
        // MOVE '/' TO WS-STOREDC-CS-REVIEW-DATE(6:1)
        Cobol.move("/", f221_WS_STOREDC_CS_REVIEW_DATE.ref(6, Integer.valueOf(1)), CS);
        // MOVE CUSTOMER-CS-REVIEW-DATE(5:4) TO WS-STOREDC-CS-REVIEW-DATE(7:4) COMM-CS-REVIEW-YYYY IN DFHCOMMAREA
        Cobol.move(f82_CUSTOMER_CS_REVIEW_DATE.ref(5, Integer.valueOf(4)), f221_WS_STOREDC_CS_REVIEW_DATE.ref(7, Integer.valueOf(4)), CS);
        Cobol.move(f82_CUSTOMER_CS_REVIEW_DATE.ref(5, Integer.valueOf(4)), f337_COMM_CS_REVIEW_YYYY, CS);
        // EXEC CICS DELETE FILE ('CUSTOMER') TOKEN(WS-TOKEN) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
        int resp25 = task.deleteToken("CUSTOMER".stripTrailing(), BigDecimal.valueOf(f245_WS_TOKEN).intValue(), k -> store("CUSTOMER".stripTrailing()).remove(k));
        Cobol.store(f369_EIBRESP, BigDecimal.valueOf(resp25), false, CS);
        Cobol.store(f370_EIBRESP2, BigDecimal.valueOf(task.resp2()), false, CS);
        Cobol.store(f38_WS_CICS_RESP, BigDecimal.valueOf(resp25), false, CS);
        Cobol.store(f39_WS_CICS_RESP2, BigDecimal.valueOf(task.resp2()), false, CS);
        // IF WS-CICS-RESP = DFHRESP(SYSIDERR)
        if (Cobol.num(f38_WS_CICS_RESP, CS).compareTo(D53) == 0) {
            // PERFORM VARYING SYSIDERR-RETRY FROM 1 BY 1 UNTIL SYSIDERR-RETRY > 100 OR WS-CICS-RESP = DFHRESP(NORMAL) OR WS-CICS-RESP IS NOT EQUAL TO DFHRESP(SYSIDE
            Cobol.move(D1, f2_SYSIDERR_RETRY, CS);
            while (!(((Cobol.cmpNum(f2_SYSIDERR_RETRY, CS).compareTo(D100) > 0 || Cobol.num(f38_WS_CICS_RESP, CS).compareTo(D0) == 0) || !(Cobol.num(f38_WS_CICS_RESP, CS).compareTo(D53) == 0)))) {
                // EXEC CICS DELAY FOR SECONDS(3) END-EXEC
                int[] planned26 = task.planned("DELAY", "-");
                if (planned26[0] == 0) planned26 = task.delayOrInvreq(CicsTask.delayMillis(null, null, null, Long.valueOf(3), null), CicsTask.delayRange(null, null, null, Long.valueOf(3), null), "DELAY out of range");
                Cobol.store(f369_EIBRESP, BigDecimal.valueOf(planned26[0]), false, CS);
                Cobol.store(f370_EIBRESP2, BigDecimal.valueOf(planned26[1]), false, CS);
                if (planned26[0] != 0) {
                    int to = condition(DetCics.condition(planned26[0]));
                    if (to >= 0) return GOTO | to;
                }
                // EXEC CICS DELETE FILE ('CUSTOMER') TOKEN(WS-TOKEN) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
                int resp27 = task.deleteToken("CUSTOMER".stripTrailing(), BigDecimal.valueOf(f245_WS_TOKEN).intValue(), k -> store("CUSTOMER".stripTrailing()).remove(k));
                Cobol.store(f369_EIBRESP, BigDecimal.valueOf(resp27), false, CS);
                Cobol.store(f370_EIBRESP2, BigDecimal.valueOf(task.resp2()), false, CS);
                Cobol.store(f38_WS_CICS_RESP, BigDecimal.valueOf(resp27), false, CS);
                Cobol.store(f39_WS_CICS_RESP2, BigDecimal.valueOf(task.resp2()), false, CS);
                Cobol.store(f2_SYSIDERR_RETRY, Cobol.receiverNum(f2_SYSIDERR_RETRY, CS).add(D1), false, CS);
            }
        }
        // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
        if (!(Cobol.num(f38_WS_CICS_RESP, CS).compareTo(D0) == 0)) {
            // INITIALIZE ABNDINFO-REC
            Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f307_ABNDINFO_REC.storage(), f307_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f307_ABNDINFO_REC.storage(), f307_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f307_ABNDINFO_REC.storage(), f307_ABNDINFO_REC.offset() + 12, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f307_ABNDINFO_REC.storage(), f307_ABNDINFO_REC.offset() + 20, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f307_ABNDINFO_REC.storage(), f307_ABNDINFO_REC.offset() + 24, 10, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f307_ABNDINFO_REC.storage(), f307_ABNDINFO_REC.offset() + 34, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f307_ABNDINFO_REC.storage(), f307_ABNDINFO_REC.offset() + 42, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f307_ABNDINFO_REC.storage(), f307_ABNDINFO_REC.offset() + 46, 8, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f307_ABNDINFO_REC.storage(), f307_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f307_ABNDINFO_REC.storage(), f307_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f307_ABNDINFO_REC.storage(), f307_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f307_ABNDINFO_REC.storage(), f307_ABNDINFO_REC.offset() + 81, 600, false), CS);
            // MOVE EIBRESP TO ABND-RESPCODE
            Cobol.move(f369_EIBRESP, f317_ABND_RESPCODE, CS);
            // MOVE EIBRESP2 TO ABND-RESP2CODE
            Cobol.move(f370_EIBRESP2, f318_ABND_RESP2CODE, CS);
            // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
            DetCics.putText(f311_ABND_APPLID, task.assignApplid(), CS);
            // MOVE EIBTASKN TO ABND-TASKNO-KEY
            Cobol.move(f344_EIBTASKN, f310_ABND_TASKNO_KEY, CS);
            // MOVE EIBTRNID TO ABND-TRANID
            Cobol.move(f343_EIBTRNID, f312_ABND_TRANID, CS);
            // PERFORM POPULATE-TIME-DATE
            perform(21, 23);
            // MOVE WS-ORIG-DATE TO ABND-DATE
            Cobol.move(f194_WS_ORIG_DATE, f313_ABND_DATE, CS);
            // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
            Cobol.string(f314_ABND_TIME, null, CS, Cobol.StringPart.size(f303_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f304_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f304_WS_TIME_NOW_GRP_MM));
            // MOVE WS-U-TIME TO ABND-UTIME-KEY
            Cobol.move(f193_WS_U_TIME, f309_ABND_UTIME_KEY, CS);
            // MOVE 'WPV7' TO ABND-CODE
            Cobol.move("WPV7", f315_ABND_CODE, CS);
            // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
            DetCics.putText(f316_ABND_PROGRAM, "DELCUS  ", CS);
            // MOVE ZEROS TO ABND-SQLCODE
            Cobol.moveFigurative(Figurative.ZEROS, f319_ABND_SQLCODE, CS);
            // STRING 'DCV010(2) - Unbale to DELETE CUSTOMER VSAM rec ' DELIMITED BY SIZE, 'for key:' DESIRED-KEY DELIMITED BY SIZE, ' EIBRESP=' DELIMITED BY SIZE, A
            Cobol.string(f320_ABND_FREEFORM, null, CS, Cobol.StringPart.size("DCV010(2) - Unbale to DELETE CUSTOMER VSAM rec ", CS), Cobol.StringPart.size("for key:", CS), Cobol.StringPart.size(f190_DESIRED_KEY), Cobol.StringPart.size(" EIBRESP=", CS), Cobol.StringPart.size(f317_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f318_ABND_RESP2CODE));
            // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
            Storage cw30 = Cobol.commarea(f307_ABNDINFO_REC, 681);
            AbndprocDfhcommarea ca29 = out_AbndprocDfhcommarea(Cobol.commarea(f307_ABNDINFO_REC, 681), 0);
            String lr28 = task.link(f306_WS_ABEND_PGM.strip(), ca29, 681, cw30.bytes);
            if ("NORMAL".equals(lr28)) {
                if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca29, cw30, 0); }
                Cobol.commareaBack(cw30, f307_ABNDINFO_REC);
            }
            String exit31 = task.abendExit();
            if (exit31 != null) return GOTO | paragraph(exit31);
            if (task.ended()) throw abended();
            Cobol.store(f369_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr28)), false, CS);
            Cobol.store(f370_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
            if (DetCics.resp(lr28) != 0) {
                int to = condition(DetCics.condition(DetCics.resp(lr28)));
                if (to >= 0) return GOTO | to;
            }
            // DISPLAY 'In DELCUS (DCV010) ' 'UNABLE TO DELETE CUSTOMER VSAM REC' ' RESP CODE=' WS-CICS-RESP, ' RESP2=' WS-CICS-RESP2 'FOR KEY=' DESIRED-KEY
            Sysout.display("In DELCUS (DCV010) ", "UNABLE TO DELETE CUSTOMER VSAM REC", " RESP CODE=", Cobol.displayText(f38_WS_CICS_RESP, CS), " RESP2=", Cobol.displayText(f39_WS_CICS_RESP2, CS), "FOR KEY=", Cobol.displayText(f190_DESIRED_KEY, CS));
            // EXEC CICS ABEND ABCODE ('WPV7') END-EXEC
            String exit32 = task.abend("WPV7".strip());
            if (exit32 == null) throw abended();
            if (true) return GOTO | paragraph(exit32);
        }
        // PERFORM WRITE-PROCTRAN-CUST
        perform(12, 14);
        return 11;
    }

    /** DCV999. */
    private int p11() {
        // EXIT
        return 12;
    }

    /** WRITE-PROCTRAN-CUST. */
    private int p12() {

        return 13;
    }

    /** WPC010. */
    private int p13() {
        // PERFORM WRITE-PROCTRAN-CUST-DB2
        perform(15, 17);
        return 14;
    }

    /** WPC999. */
    private int p14() {
        // EXIT
        return 15;
    }

    /** WRITE-PROCTRAN-CUST-DB2. */
    private int p15() {

        return 16;
    }

    /** WPCD010. */
    private int p16() {
        // INITIALIZE HOST-PROCTRAN-ROW
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f5_HOST_PROCTRAN_ROW.storage(), f5_HOST_PROCTRAN_ROW.offset() + 0, 4, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f5_HOST_PROCTRAN_ROW.storage(), f5_HOST_PROCTRAN_ROW.offset() + 4, 6, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f5_HOST_PROCTRAN_ROW.storage(), f5_HOST_PROCTRAN_ROW.offset() + 10, 8, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f5_HOST_PROCTRAN_ROW.storage(), f5_HOST_PROCTRAN_ROW.offset() + 18, 10, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f5_HOST_PROCTRAN_ROW.storage(), f5_HOST_PROCTRAN_ROW.offset() + 28, 6, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f5_HOST_PROCTRAN_ROW.storage(), f5_HOST_PROCTRAN_ROW.offset() + 34, 12, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f5_HOST_PROCTRAN_ROW.storage(), f5_HOST_PROCTRAN_ROW.offset() + 46, 3, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f5_HOST_PROCTRAN_ROW.storage(), f5_HOST_PROCTRAN_ROW.offset() + 49, 40, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f5_HOST_PROCTRAN_ROW.storage(), f5_HOST_PROCTRAN_ROW.offset() + 89, 12, 2, true), CS);
        // INITIALIZE WS-EIBTASKN12
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f179_WS_EIBTASKN12.storage(), f179_WS_EIBTASKN12.offset() + 0, 12, 0, false, false, false), CS);
        // MOVE 'PRTR' TO HV-PROCTRAN-EYECATCHER
        Cobol.move("PRTR", f6_HV_PROCTRAN_EYECATCHER, CS);
        // MOVE WS-STOREDC-SORTCODE TO HV-PROCTRAN-SORT-CODE
        Cobol.move(f215_WS_STOREDC_SORTCODE, f7_HV_PROCTRAN_SORT_CODE, CS);
        // MOVE ZEROS TO HV-PROCTRAN-ACC-NUMBER
        Cobol.moveFigurative(Figurative.ZEROS, f8_HV_PROCTRAN_ACC_NUMBER, CS);
        // MOVE EIBTASKN TO WS-EIBTASKN12
        Cobol.move(f344_EIBTASKN, f179_WS_EIBTASKN12, CS);
        // MOVE WS-EIBTASKN12 TO HV-PROCTRAN-REF
        Cobol.move(f179_WS_EIBTASKN12, f11_HV_PROCTRAN_REF, CS);
        // EXEC CICS ASKTIME ABSTIME(WS-U-TIME) END-EXEC
        Cobol.store(f193_WS_U_TIME, BigDecimal.valueOf(task.asktime()), false, CS);
        // EXEC CICS FORMATTIME ABSTIME(WS-U-TIME) DDMMYYYY(WS-ORIG-DATE) TIME(HV-PROCTRAN-TIME) DATESEP('.') END-EXEC
        Cobol.move(CicsTask.formatDate(Cobol.num(f193_WS_U_TIME, CS).longValue(), "DDMMYYYY", "."), f194_WS_ORIG_DATE, CS);
        Cobol.move(CicsTask.formatTime(Cobol.num(f193_WS_U_TIME, CS).longValue(), ""), f10_HV_PROCTRAN_TIME, CS);
        // MOVE WS-ORIG-DATE TO WS-ORIG-DATE-GRP-X
        pack_f201_WS_ORIG_DATE_GRP_X();
        Cobol.move(f194_WS_ORIG_DATE, f201_WS_ORIG_DATE_GRP_X, CS);
        unpack_f201_WS_ORIG_DATE_GRP_X();
        // MOVE WS-ORIG-DATE-GRP-X TO HV-PROCTRAN-DATE
        pack_f201_WS_ORIG_DATE_GRP_X();
        Cobol.move(f201_WS_ORIG_DATE_GRP_X, f9_HV_PROCTRAN_DATE, CS);
        // MOVE WS-STOREDC-SORTCODE TO HV-PROCTRAN-DESC(1:6)
        Cobol.move(f215_WS_STOREDC_SORTCODE, f13_HV_PROCTRAN_DESC.ref(1, Integer.valueOf(6)), CS);
        // MOVE WS-STOREDC-NUMBER TO HV-PROCTRAN-DESC(7:10)
        Cobol.move(f216_WS_STOREDC_NUMBER, f13_HV_PROCTRAN_DESC.ref(7, Integer.valueOf(10)), CS);
        // MOVE WS-STOREDC-NAME TO HV-PROCTRAN-DESC(17:14)
        Cobol.move(f217_WS_STOREDC_NAME, f13_HV_PROCTRAN_DESC.ref(17, Integer.valueOf(14)), CS);
        // MOVE WS-STOREDC-DATE-OF-BIRTH TO HV-PROCTRAN-DESC(31:10)
        Cobol.move(f219_WS_STOREDC_DATE_OF_BIRTH, f13_HV_PROCTRAN_DESC.ref(31, Integer.valueOf(10)), CS);
        // MOVE 'ODC' TO HV-PROCTRAN-TYPE
        Cobol.move("ODC", f12_HV_PROCTRAN_TYPE, CS);
        // MOVE ZEROS TO HV-PROCTRAN-AMOUNT
        Cobol.moveFigurative(Figurative.ZEROS, f14_HV_PROCTRAN_AMOUNT, CS);
        // EXEC SQL INSERT INTO PROCTRAN ( PROCTRAN_EYECATCHER, PROCTRAN_SORTCODE, PROCTRAN_NUMBER, PROCTRAN_DATE, PROCTRAN_TIME, PROCTRAN_REF, PROCTRAN_TYPE, PR
        pack_f15_SQLCA();
        java.util.Map<String, Object> sqlParams33 = new java.util.HashMap<>();
        sqlParams33.put("hvProctranEyecatcher", DetSql.charIn(f6_HV_PROCTRAN_EYECATCHER, CS));
        sqlParams33.put("hvProctranSortCode", DetSql.charIn(f7_HV_PROCTRAN_SORT_CODE, CS));
        sqlParams33.put("hvProctranAccNumber", DetSql.charIn(f8_HV_PROCTRAN_ACC_NUMBER, CS));
        sqlParams33.put("hvProctranDate", DetSql.charIn(f9_HV_PROCTRAN_DATE, CS));
        sqlParams33.put("hvProctranTime", DetSql.charIn(f10_HV_PROCTRAN_TIME, CS));
        sqlParams33.put("hvProctranRef", DetSql.charIn(f11_HV_PROCTRAN_REF, CS));
        sqlParams33.put("hvProctranType", DetSql.charIn(f12_HV_PROCTRAN_TYPE, CS));
        sqlParams33.put("hvProctranDesc", DetSql.charIn(f13_HV_PROCTRAN_DESC, CS));
        sqlParams33.put("hvProctranAmount", DetSql.numIn(f14_HV_PROCTRAN_AMOUNT, CS));
        DetSql.update(f15_SQLCA, "DELCUS:636", () -> proctranRepository.insertL636Delcus(sqlParams33), false, CS);
        unpack_f15_SQLCA();
        // IF SQLCODE NOT = 0
        if (!(f18_SQLCODE == 0L)) {
            // MOVE SQLCODE TO SQLCODE-DISPLAY
            Cobol.move(BigDecimal.valueOf(f18_SQLCODE), f224_SQLCODE_DISPLAY, CS);
            // INITIALIZE ABNDINFO-REC
            Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f307_ABNDINFO_REC.storage(), f307_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f307_ABNDINFO_REC.storage(), f307_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f307_ABNDINFO_REC.storage(), f307_ABNDINFO_REC.offset() + 12, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f307_ABNDINFO_REC.storage(), f307_ABNDINFO_REC.offset() + 20, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f307_ABNDINFO_REC.storage(), f307_ABNDINFO_REC.offset() + 24, 10, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f307_ABNDINFO_REC.storage(), f307_ABNDINFO_REC.offset() + 34, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f307_ABNDINFO_REC.storage(), f307_ABNDINFO_REC.offset() + 42, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f307_ABNDINFO_REC.storage(), f307_ABNDINFO_REC.offset() + 46, 8, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f307_ABNDINFO_REC.storage(), f307_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f307_ABNDINFO_REC.storage(), f307_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f307_ABNDINFO_REC.storage(), f307_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f307_ABNDINFO_REC.storage(), f307_ABNDINFO_REC.offset() + 81, 600, false), CS);
            // MOVE EIBRESP TO ABND-RESPCODE
            Cobol.move(f369_EIBRESP, f317_ABND_RESPCODE, CS);
            // MOVE EIBRESP2 TO ABND-RESP2CODE
            Cobol.move(f370_EIBRESP2, f318_ABND_RESP2CODE, CS);
            // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
            DetCics.putText(f311_ABND_APPLID, task.assignApplid(), CS);
            // MOVE EIBTASKN TO ABND-TASKNO-KEY
            Cobol.move(f344_EIBTASKN, f310_ABND_TASKNO_KEY, CS);
            // MOVE EIBTRNID TO ABND-TRANID
            Cobol.move(f343_EIBTRNID, f312_ABND_TRANID, CS);
            // PERFORM POPULATE-TIME-DATE
            perform(21, 23);
            // MOVE WS-ORIG-DATE TO ABND-DATE
            Cobol.move(f194_WS_ORIG_DATE, f313_ABND_DATE, CS);
            // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
            Cobol.string(f314_ABND_TIME, null, CS, Cobol.StringPart.size(f303_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f304_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f304_WS_TIME_NOW_GRP_MM));
            // MOVE WS-U-TIME TO ABND-UTIME-KEY
            Cobol.move(f193_WS_U_TIME, f309_ABND_UTIME_KEY, CS);
            // MOVE 'HWPT' TO ABND-CODE
            Cobol.move("HWPT", f315_ABND_CODE, CS);
            // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
            DetCics.putText(f316_ABND_PROGRAM, "DELCUS  ", CS);
            // MOVE SQLCODE-DISPLAY TO ABND-SQLCODE
            Cobol.move(f224_SQLCODE_DISPLAY, f319_ABND_SQLCODE, CS);
            // STRING 'WPCD010 - Unable to WRITE to PROCTRAN DB2 ' DELIMITED BY SIZE, 'datastore with the following data:' DELIMITED BY SIZE, HOST-PROCTRAN-ROW DELIM
            Cobol.string(f320_ABND_FREEFORM, null, CS, Cobol.StringPart.size("WPCD010 - Unable to WRITE to PROCTRAN DB2 ", CS), Cobol.StringPart.size("datastore with the following data:", CS), Cobol.StringPart.size(f5_HOST_PROCTRAN_ROW), Cobol.StringPart.size(" EIBRESP=", CS), Cobol.StringPart.size(f317_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f318_ABND_RESP2CODE));
            // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
            Storage cw36 = Cobol.commarea(f307_ABNDINFO_REC, 681);
            AbndprocDfhcommarea ca35 = out_AbndprocDfhcommarea(Cobol.commarea(f307_ABNDINFO_REC, 681), 0);
            String lr34 = task.link(f306_WS_ABEND_PGM.strip(), ca35, 681, cw36.bytes);
            if ("NORMAL".equals(lr34)) {
                if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca35, cw36, 0); }
                Cobol.commareaBack(cw36, f307_ABNDINFO_REC);
            }
            String exit37 = task.abendExit();
            if (exit37 != null) return GOTO | paragraph(exit37);
            if (task.ended()) throw abended();
            Cobol.store(f369_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr34)), false, CS);
            Cobol.store(f370_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
            if (DetCics.resp(lr34) != 0) {
                int to = condition(DetCics.condition(DetCics.resp(lr34)));
                if (to >= 0) return GOTO | to;
            }
            // DISPLAY 'In DELCUS(WPCD010) ' 'UNABLE TO WRITE TO PROCTRAN DB2 DATASTORE' ' SQLCODE=' SQLCODE-DISPLAY 'WITH THE FOLLOWING DATA:' HOST-PROCTRAN-ROW
            Sysout.display("In DELCUS(WPCD010) ", "UNABLE TO WRITE TO PROCTRAN DB2 DATASTORE", " SQLCODE=", Cobol.displayText(f224_SQLCODE_DISPLAY, CS), "WITH THE FOLLOWING DATA:", Cobol.displayText(f5_HOST_PROCTRAN_ROW, CS));
            // EXEC CICS ABEND ABCODE('HWPT') NODUMP END-EXEC
            String exit38 = task.abend("HWPT".strip());
            if (exit38 == null) throw abended();
            if (true) return GOTO | paragraph(exit38);
        }
        return 17;
    }

    /** WPCD999. */
    private int p17() {
        // EXIT
        return 18;
    }

    /** GET-ME-OUT-OF-HERE. */
    private int p18() {

        return 19;
    }

    /** GMOFH010. */
    private int p19() {
        // GOBACK
        if (true) throw new Goback();
        return 20;
    }

    /** GMOFH999. */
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
        Cobol.store(f193_WS_U_TIME, BigDecimal.valueOf(task.asktime()), false, CS);
        // EXEC CICS FORMATTIME ABSTIME(WS-U-TIME) DDMMYYYY(WS-ORIG-DATE) TIME(WS-TIME-NOW) DATESEP END-EXEC
        Cobol.move(CicsTask.formatDate(Cobol.num(f193_WS_U_TIME, CS).longValue(), "DDMMYYYY", "/"), f194_WS_ORIG_DATE, CS);
        Cobol.move(CicsTask.formatTime(Cobol.num(f193_WS_U_TIME, CS).longValue(), ""), f301_WS_TIME_NOW, CS);
        return 23;
    }

    /** PTD999. */
    private int p23() {
        // EXIT
        return 24;
    }

}
