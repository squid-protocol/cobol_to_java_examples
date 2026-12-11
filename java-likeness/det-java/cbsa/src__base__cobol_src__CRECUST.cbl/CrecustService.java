// gitgalaxy-det-port: COBOL CRECUST (CRECUST.cbl), translated by rule, statement for statement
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
 * CRECUST: a deterministic port (gitgalaxy/tools/cobol_to_java/det). Storage is the program's own bytes;
 * each statement is the runtime's (cobolrt) rule for it; untranslated statements throw Hole.
 * Statements: 321, translated 321, holes 0.
 */
@Service
public class CrecustService extends DetProgram implements CrecustServicePort {

    private static final Charset CS = Cobol.recordCharset(CobolRecords.charset());
    public static final String COBOLRT_VERSION = "0.1.0";
    public static final CobolProfile PROFILE = new CobolProfile(CobolProfile.TruncMode.STD, CobolProfile.NumprocMode.NOPFD, CobolProfile.ArithMode.COMPAT, false, false, false, "IBM037", CobolProfile.ZonedataMode.PFD);
    private static final BigDecimal D0 = new BigDecimal("0");
    private static final BigDecimal D1 = new BigDecimal("1");
    private static final BigDecimal D2 = new BigDecimal("2");
    private static final BigDecimal D3 = new BigDecimal("3");
    private static final BigDecimal D4 = new BigDecimal("4");
    private static final BigDecimal D5 = new BigDecimal("5");
    private static final BigDecimal D6 = new BigDecimal("6");
    private static final BigDecimal D7 = new BigDecimal("7");
    private static final BigDecimal D8 = new BigDecimal("8");
    private static final BigDecimal D9 = new BigDecimal("9");
    private static final BigDecimal D113 = new BigDecimal("113");
    private static final BigDecimal D52 = new BigDecimal("52");
    private static final BigDecimal D20 = new BigDecimal("20");
    private static final BigDecimal D16 = new BigDecimal("16");
    private static final BigDecimal D13 = new BigDecimal("13");
    private static final BigDecimal D53 = new BigDecimal("53");
    private static final BigDecimal D100 = new BigDecimal("100");
    private static final BigDecimal D1601 = new BigDecimal("1601");
    private static final BigDecimal D150 = new BigDecimal("150");
    private final Cobol.Dc DC_1 = new Cobol.Dc("1");

    private static final byte[] IMAGE_s_SORTCODE = Base64.getDecoder().decode(String.join("",
            "OTg3NjU0"));
    private static final byte[] IMAGE_s_SYSIDERR_RETRY = Base64.getDecoder().decode(String.join("",
            "MDAw"));
    private static final byte[] IMAGE_s_HOST_PROCTRAN_ROW = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAAAAAAAAAM"));
    private static final byte[] IMAGE_s_SQLCA = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAAAAAAAAAAAAAAICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAICAgICAgICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_PROCTRAN_AREA = Base64.getDecoder().decode(String.join("",
            "ICAgIDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgMDAwMDAwMDAwMDAw"));
    private static final byte[] IMAGE_s_WS_CICS_WORK_AREA = Base64.getDecoder().decode(String.join("",
            "AAAAAAAAAAA="));
    private static final byte[] IMAGE_s_WS_TIME_DATA = Base64.getDecoder().decode(String.join("",
            "MDAwMDAw"));
    private static final byte[] IMAGE_s_ABNDINFO_REC = Base64.getDecoder().decode(String.join("",
            "AAAAAAAAAAwwMDAwICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgKzAwMDAwMDAwKzAwMDAwMDAwKzAwMDAwMDAwICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_OUTPUT_DATA = Base64.getDecoder().decode(String.join("",
            "ICAgIDAwMDAwMDAwMDAwMDAwMDAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMA=="));
    private static final byte[] IMAGE_s_RETURN_DATA = Base64.getDecoder().decode(String.join("",
            "ICAgIDAwMDAwMDAwMDAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgMDAwMDAwMDA="));
    private static final byte[] IMAGE_s_CUSTOMER_KY = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDAwMDAwMDAwMA=="));
    private static final byte[] IMAGE_s_HIGHEST_CUST_NUMBER = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDAwMA=="));
    private static final byte[] IMAGE_s_SQLCODE_DISPLAY = Base64.getDecoder().decode(String.join("",
            "KzAwMDAwMDAw"));
    private static final byte[] IMAGE_s_NCS_CUST_NO_STUFF = Base64.getDecoder().decode(String.join("",
            "Q0JTQUNVU1QgICAgICAgIAAAAAAAAAAAAAAAAAAAAAAwMA=="));
    private static final byte[] IMAGE_s_WS_U_TIME = Base64.getDecoder().decode(String.join("",
            "AAAAAAAAAAw="));
    private static final byte[] IMAGE_s_WS_ORIG_DATE = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_WS_ORIG_DATE_GRP_X = Base64.getDecoder().decode(String.join("",
            "ICAuICAuICAgIA=="));
    private static final byte[] IMAGE_s_STORED_DOB = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_WS_EIBTASKN12 = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDAwMDAw"));
    private static final byte[] IMAGE_s_CUSTOMER_KY2 = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDAwMDAwMDAwMA=="));
    private static final byte[] IMAGE_s_WS_CC_CNT = Base64.getDecoder().decode(String.join("",
            "MA=="));
    private static final byte[] IMAGE_s_WS_CHILD_TOKENS = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_WS_ANY_CHILD_FETCH_CHAN = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_WS_ANY_CHILD_FETCH_ABCODE = Base64.getDecoder().decode(String.join("",
            "ICAgIA=="));
    private static final byte[] IMAGE_s_WS_CHILD_ARRAY = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_WS_RECEIVE_CHILD_ARRAY = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_WS_CHILD_DATA = Base64.getDecoder().decode(String.join("",
            "ICAgIDAwMDAwMDAwMDAwMDAwMDAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMCAg"));
    private static final byte[] IMAGE_s_WS_RUN_TRANSID = Base64.getDecoder().decode(String.join("",
            "ICAgIA=="));
    private static final byte[] IMAGE_s_WS_CICSTS_LEVEL_DATA = Base64.getDecoder().decode(String.join("",
            "ICAgICAg"));
    private static final byte[] IMAGE_s_WS_CURRENT_DATE_DATA = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDAwMDAwMDAwMDAwMDA="));
    private static final byte[] IMAGE_s_WS_CURRENT_DATE_9 = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDA="));
    private static final byte[] IMAGE_s_WS_NEW_REVIEW_YYYYMMDD = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDA="));
    private static final byte[] IMAGE_s_WS_PUT_CONT_LEN = Base64.getDecoder().decode(String.join("",
            "AAAAAA=="));
    private static final byte[] IMAGE_s_WS_SEED = Base64.getDecoder().decode(String.join("",
            "AAAAAAAAAAA="));
    private static final byte[] IMAGE_s_WS_DATE_OF_BIRTH_LILLIAN = Base64.getDecoder().decode(String.join("",
            "AAAAAA=="));
    private static final byte[] IMAGE_s_DATE_OF_BIRTH_FORMAT = Base64.getDecoder().decode(String.join("",
            "AApZWVlZTU1ERA=="));
    private static final byte[] IMAGE_s_DATE_OF_BIRTH_FOR_CEEDAYS = Base64.getDecoder().decode(String.join("",
            "AAowMDAwMDAwMA=="));
    private static final byte[] IMAGE_s_FC = Base64.getDecoder().decode(String.join("",
            "AAAAACAgICAAAAAA"));
    private static final byte[] IMAGE_s_WS_TODAY_LILLIAN = Base64.getDecoder().decode(String.join("",
            "AAAAAA=="));
    private static final byte[] IMAGE_s_WS_TODAY_SECONDS = Base64.getDecoder().decode(String.join("",
            "AAAAAAAAAAA="));
    private static final byte[] IMAGE_s_WS_TODAY_GREGORIAN = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDAwMDAwMDAwMDA="));
    private static final byte[] IMAGE_s_CHRDATE = Base64.getDecoder().decode(String.join("",
            "AAAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_PICSTR = Base64.getDecoder().decode(String.join("",
            "AAAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_CUSTOMER_CONTROL = Base64.getDecoder().decode(String.join("",
            "ICAgIDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMCAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMA=="));
    private static final byte[] IMAGE_s_DFHCOMMAREA = Base64.getDecoder().decode(String.join("",
            "ICAgIDAwMDAwMDAwMDAwMDAwMDAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMCAgAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA",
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
    private final Storage s_SYSIDERR_RETRY = new Storage(IMAGE_s_SYSIDERR_RETRY.length);
    private final Storage s_HOST_PROCTRAN_ROW = new Storage(IMAGE_s_HOST_PROCTRAN_ROW.length);
    private final Storage s_SQLCA = new Storage(IMAGE_s_SQLCA.length);
    private final Storage s_PROCTRAN_AREA = new Storage(IMAGE_s_PROCTRAN_AREA.length);
    private final Storage s_WS_CICS_WORK_AREA = new Storage(IMAGE_s_WS_CICS_WORK_AREA.length);
    private final Storage s_WS_TIME_DATA = new Storage(IMAGE_s_WS_TIME_DATA.length);
    private final Storage s_ABNDINFO_REC = new Storage(IMAGE_s_ABNDINFO_REC.length);
    private final Storage s_OUTPUT_DATA = new Storage(IMAGE_s_OUTPUT_DATA.length);
    private final Storage s_RETURN_DATA = new Storage(IMAGE_s_RETURN_DATA.length);
    private final Storage s_CUSTOMER_KY = new Storage(IMAGE_s_CUSTOMER_KY.length);
    private final Storage s_HIGHEST_CUST_NUMBER = new Storage(IMAGE_s_HIGHEST_CUST_NUMBER.length);
    private final Storage s_SQLCODE_DISPLAY = new Storage(IMAGE_s_SQLCODE_DISPLAY.length);
    private final Storage s_NCS_CUST_NO_STUFF = new Storage(IMAGE_s_NCS_CUST_NO_STUFF.length);
    private final Storage s_WS_U_TIME = new Storage(IMAGE_s_WS_U_TIME.length);
    private final Storage s_WS_ORIG_DATE = new Storage(IMAGE_s_WS_ORIG_DATE.length);
    private final Storage s_WS_ORIG_DATE_GRP_X = new Storage(IMAGE_s_WS_ORIG_DATE_GRP_X.length);
    private final Storage s_STORED_DOB = new Storage(IMAGE_s_STORED_DOB.length);
    private final Storage s_WS_EIBTASKN12 = new Storage(IMAGE_s_WS_EIBTASKN12.length);
    private final Storage s_CUSTOMER_KY2 = new Storage(IMAGE_s_CUSTOMER_KY2.length);
    private final Storage s_WS_CC_CNT = new Storage(IMAGE_s_WS_CC_CNT.length);
    private final Storage s_WS_CHILD_TOKENS = new Storage(IMAGE_s_WS_CHILD_TOKENS.length);
    private final Storage s_WS_ANY_CHILD_FETCH_CHAN = new Storage(IMAGE_s_WS_ANY_CHILD_FETCH_CHAN.length);
    private final Storage s_WS_ANY_CHILD_FETCH_ABCODE = new Storage(IMAGE_s_WS_ANY_CHILD_FETCH_ABCODE.length);
    private final Storage s_WS_CHILD_ARRAY = new Storage(IMAGE_s_WS_CHILD_ARRAY.length);
    private final Storage s_WS_RECEIVE_CHILD_ARRAY = new Storage(IMAGE_s_WS_RECEIVE_CHILD_ARRAY.length);
    private final Storage s_WS_CHILD_DATA = new Storage(IMAGE_s_WS_CHILD_DATA.length);
    private final Storage s_WS_RUN_TRANSID = new Storage(IMAGE_s_WS_RUN_TRANSID.length);
    private final Storage s_WS_CICSTS_LEVEL_DATA = new Storage(IMAGE_s_WS_CICSTS_LEVEL_DATA.length);
    private final Storage s_WS_CURRENT_DATE_DATA = new Storage(IMAGE_s_WS_CURRENT_DATE_DATA.length);
    private final Storage s_WS_CURRENT_DATE_9 = new Storage(IMAGE_s_WS_CURRENT_DATE_9.length);
    private final Storage s_WS_NEW_REVIEW_YYYYMMDD = new Storage(IMAGE_s_WS_NEW_REVIEW_YYYYMMDD.length);
    private final Storage s_WS_PUT_CONT_LEN = new Storage(IMAGE_s_WS_PUT_CONT_LEN.length);
    private final Storage s_WS_SEED = new Storage(IMAGE_s_WS_SEED.length);
    private final Storage s_WS_DATE_OF_BIRTH_LILLIAN = new Storage(IMAGE_s_WS_DATE_OF_BIRTH_LILLIAN.length);
    private final Storage s_DATE_OF_BIRTH_FORMAT = new Storage(IMAGE_s_DATE_OF_BIRTH_FORMAT.length);
    private final Storage s_DATE_OF_BIRTH_FOR_CEEDAYS = new Storage(IMAGE_s_DATE_OF_BIRTH_FOR_CEEDAYS.length);
    private final Storage s_FC = new Storage(IMAGE_s_FC.length);
    private final Storage s_WS_TODAY_LILLIAN = new Storage(IMAGE_s_WS_TODAY_LILLIAN.length);
    private final Storage s_WS_TODAY_SECONDS = new Storage(IMAGE_s_WS_TODAY_SECONDS.length);
    private final Storage s_WS_TODAY_GREGORIAN = new Storage(IMAGE_s_WS_TODAY_GREGORIAN.length);
    private final Storage s_CHRDATE = new Storage(IMAGE_s_CHRDATE.length);
    private final Storage s_PICSTR = new Storage(IMAGE_s_PICSTR.length);
    private final Storage s_CUSTOMER_CONTROL = new Storage(IMAGE_s_CUSTOMER_CONTROL.length);
    private final Storage s_DFHCOMMAREA = new Storage(IMAGE_s_DFHCOMMAREA.length);
    private final Storage s_DFHEIBLK = new Storage(IMAGE_s_DFHEIBLK.length);
    private final Storage s_GG_RETURN_CODE = new Storage(IMAGE_s_GG_RETURN_CODE.length);

    private final Field f1_SORTCODE = Field.zoned(s_SORTCODE, 0, 6, 0, false, false, false);
    private final Field f2_SYSIDERR_RETRY = Field.zoned(s_SYSIDERR_RETRY, 0, 3, 0, false, false, false);
    private final Field f3_HOST_PROCTRAN_ROW = Field.group(s_HOST_PROCTRAN_ROW, 0, 96);
    private final Field f4_HV_PROCTRAN_EYECATCHER = Field.alphanumeric(s_HOST_PROCTRAN_ROW, 0, 4, false);
    private final Field f5_HV_PROCTRAN_SORT_CODE = Field.alphanumeric(s_HOST_PROCTRAN_ROW, 4, 6, false);
    private final Field f6_HV_PROCTRAN_ACC_NUMBER = Field.alphanumeric(s_HOST_PROCTRAN_ROW, 10, 8, false);
    private final Field f7_HV_PROCTRAN_DATE = Field.alphanumeric(s_HOST_PROCTRAN_ROW, 18, 10, false);
    private final Field f8_HV_PROCTRAN_TIME = Field.alphanumeric(s_HOST_PROCTRAN_ROW, 28, 6, false);
    private final Field f9_HV_PROCTRAN_REF = Field.alphanumeric(s_HOST_PROCTRAN_ROW, 34, 12, false);
    private final Field f10_HV_PROCTRAN_TYPE = Field.alphanumeric(s_HOST_PROCTRAN_ROW, 46, 3, false);
    private final Field f11_HV_PROCTRAN_DESC = Field.alphanumeric(s_HOST_PROCTRAN_ROW, 49, 40, false);
    private final Field f12_HV_PROCTRAN_AMOUNT = Field.packed(s_HOST_PROCTRAN_ROW, 89, 12, 2, true);
    private final Field f13_SQLCA = Field.group(s_SQLCA, 0, 136);
    private final Field f49_PROC_TRAN_TIME = Field.zoned(s_PROCTRAN_AREA, 26, 6, 0, false, false, false);
    private final Field f102_WS_CICS_RESP = Field.binary(s_WS_CICS_WORK_AREA, 0, 8, 0, true, false);
    private final Field f103_WS_CICS_RESP2 = Field.binary(s_WS_CICS_WORK_AREA, 4, 8, 0, true, false);
    private final Field f106_WS_TIME_NOW = Field.zoned(s_WS_TIME_DATA, 0, 6, 0, false, false, false);
    private final Field f108_WS_TIME_NOW_GRP_HH = Field.zoned(s_WS_TIME_DATA, 0, 2, 0, false, false, false);
    private final Field f109_WS_TIME_NOW_GRP_MM = Field.zoned(s_WS_TIME_DATA, 2, 2, 0, false, false, false);
    private final Field f112_ABNDINFO_REC = Field.group(s_ABNDINFO_REC, 0, 681);
    private final Field f114_ABND_UTIME_KEY = Field.packed(s_ABNDINFO_REC, 0, 15, 0, true);
    private final Field f115_ABND_TASKNO_KEY = Field.zoned(s_ABNDINFO_REC, 8, 4, 0, false, false, false);
    private final Field f116_ABND_APPLID = Field.alphanumeric(s_ABNDINFO_REC, 12, 8, false);
    private final Field f117_ABND_TRANID = Field.alphanumeric(s_ABNDINFO_REC, 20, 4, false);
    private final Field f118_ABND_DATE = Field.alphanumeric(s_ABNDINFO_REC, 24, 10, false);
    private final Field f119_ABND_TIME = Field.alphanumeric(s_ABNDINFO_REC, 34, 8, false);
    private final Field f120_ABND_CODE = Field.alphanumeric(s_ABNDINFO_REC, 42, 4, false);
    private final Field f121_ABND_PROGRAM = Field.alphanumeric(s_ABNDINFO_REC, 46, 8, false);
    private final Field f122_ABND_RESPCODE = Field.zoned(s_ABNDINFO_REC, 54, 8, 0, true, true, true);
    private final Field f123_ABND_RESP2CODE = Field.zoned(s_ABNDINFO_REC, 63, 8, 0, true, true, true);
    private final Field f124_ABND_SQLCODE = Field.zoned(s_ABNDINFO_REC, 72, 8, 0, true, true, true);
    private final Field f125_ABND_FREEFORM = Field.alphanumeric(s_ABNDINFO_REC, 81, 600, false);
    private final Field f128_OUTPUT_DATA = Field.group(s_OUTPUT_DATA, 0, 259);
    private final Field f131_CUSTOMER_KEY = Field.group(s_OUTPUT_DATA, 4, 16);
    private final Field f132_CUSTOMER_SORTCODE = Field.zoned(s_OUTPUT_DATA, 4, 6, 0, false, false, false);
    private final Field f133_CUSTOMER_NUMBER = Field.zoned(s_OUTPUT_DATA, 10, 10, 0, false, false, false);
    private final Field f136_CUSTOMER_DATE_OF_BIRTH = Field.zoned(s_OUTPUT_DATA, 240, 8, 0, false, false, false);
    private final Field f141_CUSTOMER_CREDIT_SCORE = Field.zoned(s_OUTPUT_DATA, 248, 3, 0, false, false, false);
    private final Field f142_CUSTOMER_CS_REVIEW_DATE = Field.zoned(s_OUTPUT_DATA, 251, 8, 0, false, false, false);
    private final Field f162_SQLCODE_DISPLAY = Field.zoned(s_SQLCODE_DISPLAY, 0, 8, 0, true, true, true);
    private final Field f168_NCS_CUST_NO_INC = Field.binary(s_NCS_CUST_NO_STUFF, 16, 16, 0, false, false);
    private final Field f169_NCS_CUST_NO_VALUE = Field.binary(s_NCS_CUST_NO_STUFF, 24, 16, 0, false, false);
    private final Field f174_WS_U_TIME = Field.packed(s_WS_U_TIME, 0, 15, 0, true);
    private final Field f175_WS_ORIG_DATE = Field.alphanumeric(s_WS_ORIG_DATE, 0, 10, false);
    private final Field f177_WS_ORIG_DATE_DD = Field.zoned(s_WS_ORIG_DATE, 0, 2, 0, false, false, false);
    private final Field f179_WS_ORIG_DATE_MM = Field.zoned(s_WS_ORIG_DATE, 3, 2, 0, false, false, false);
    private final Field f181_WS_ORIG_DATE_YYYY = Field.zoned(s_WS_ORIG_DATE, 6, 4, 0, false, false, false);
    private final Field f182_WS_ORIG_DATE_GRP_X = Field.group(s_WS_ORIG_DATE_GRP_X, 0, 10);
    private final Field f191_STORED_DOB = Field.alphanumeric(s_STORED_DOB, 0, 10, false);
    private final Field f192_WS_EIBTASKN12 = Field.zoned(s_WS_EIBTASKN12, 0, 12, 0, false, false, false);
    private final Field f196_REQUIRED_CUST_NUMBER2 = Field.zoned(s_CUSTOMER_KY2, 6, 10, 0, false, false, false);
    private final Field f199_WS_CC_CNT = Field.zoned(s_WS_CC_CNT, 0, 1, 0, false, false, false);
    private final Field f207_WS_ANY_CHILD_TKN = Field.alphanumeric(s_WS_CHILD_TOKENS, 0, 16, false);
    private final Field f208_WS_ANY_CHILD_FETCH_TKN = Field.alphanumeric(s_WS_CHILD_TOKENS, 16, 16, false);
    private final Field f209_WS_ANY_CHILD_FETCH_CHAN = Field.alphanumeric(s_WS_ANY_CHILD_FETCH_CHAN, 0, 16, false);
    private final Field f210_WS_ANY_CHILD_FETCH_ABCODE = Field.alphanumeric(s_WS_ANY_CHILD_FETCH_ABCODE, 0, 4, false);
    private final Field f214_WS_CHILD_CHAN = Field.alphanumeric(s_WS_CHILD_ARRAY, 0, 16, false);
    private final Field f215_WS_CHILD_TKN = Field.alphanumeric(s_WS_CHILD_ARRAY, 16, 16, false);
    private final Field f221_WS_CHILD_DATA = Field.group(s_WS_CHILD_DATA, 0, 261);
    private final Field f233_WS_CHILD_DATA_CREDIT_SCORE = Field.zoned(s_WS_CHILD_DATA, 248, 3, 0, false, false, false);
    private final Field f239_WS_RUN_TRANSID = Field.alphanumeric(s_WS_RUN_TRANSID, 0, 4, false);
    private final Field f247_WS_CURRENT_DATE_DATA = Field.group(s_WS_CURRENT_DATE_DATA, 0, 20);
    private final Field f258_WS_CURRENT_DATE_9 = Field.zoned(s_WS_CURRENT_DATE_9, 0, 8, 0, false, false, false);
    private final Field f262_WS_NEW_REVIEW_YYYYMMDD = Field.zoned(s_WS_NEW_REVIEW_YYYYMMDD, 0, 8, 0, false, false, false);
    private final Field f264_WS_PUT_CONT_LEN = Field.binary(s_WS_PUT_CONT_LEN, 0, 8, 0, true, false);
    private final Field f265_WS_SEED = Field.binary(s_WS_SEED, 0, 15, 0, true, false);
    private final Field f268_WS_DATE_OF_BIRTH_LILLIAN = Field.binary(s_WS_DATE_OF_BIRTH_LILLIAN, 0, 9, 0, true, false);
    private final Field f269_DATE_OF_BIRTH_FORMAT = Field.group(s_DATE_OF_BIRTH_FORMAT, 0, 10);
    private final Field f272_DATE_OF_BIRTH_FOR_CEEDAYS = Field.group(s_DATE_OF_BIRTH_FOR_CEEDAYS, 0, 10);
    private final Field f274_CEEDAYS_YEAR = Field.zoned(s_DATE_OF_BIRTH_FOR_CEEDAYS, 2, 4, 0, false, false, false);
    private final Field f275_CEEDAYS_MONTH = Field.zoned(s_DATE_OF_BIRTH_FOR_CEEDAYS, 6, 2, 0, false, false, false);
    private final Field f276_CEEDAYS_DAY = Field.zoned(s_DATE_OF_BIRTH_FOR_CEEDAYS, 8, 2, 0, false, false, false);
    private final Field f277_FC = Field.group(s_FC, 0, 12);
    private final Field f278_CONDITION_TOKEN_VALUE = Field.group(s_FC, 0, 8);
    private final Field f281_MSG_NO = Field.binary(s_FC, 2, 4, 0, true, false);
    private final Field f288_WS_TODAY_LILLIAN = Field.binary(s_WS_TODAY_LILLIAN, 0, 9, 0, true, false);
    private final Field f289_WS_TODAY_SECONDS = Field.hfp(s_WS_TODAY_SECONDS, 0, true);
    private final Field f290_WS_TODAY_GREGORIAN = Field.group(s_WS_TODAY_GREGORIAN, 0, 17);
    private final Field f291_WS_TODAY_G_YEAR = Field.zoned(s_WS_TODAY_GREGORIAN, 0, 4, 0, false, false, false);
    private final Field f308_CUSTOMER_CONTROL = Field.group(s_CUSTOMER_CONTROL, 0, 259);
    private final Field f311_CUSTOMER_CONTROL_KEY = Field.group(s_CUSTOMER_CONTROL, 4, 16);
    private final Field f312_CUSTOMER_CONTROL_SORTCODE = Field.zoned(s_CUSTOMER_CONTROL, 4, 6, 0, false, false, false);
    private final Field f313_CUSTOMER_CONTROL_NUMBER = Field.zoned(s_CUSTOMER_CONTROL, 10, 10, 0, false, false, false);
    private final Field f314_NUMBER_OF_CUSTOMERS = Field.zoned(s_CUSTOMER_CONTROL, 20, 10, 0, false, false, false);
    private final Field f315_LAST_CUSTOMER_NUMBER = Field.zoned(s_CUSTOMER_CONTROL, 30, 10, 0, false, false, false);
    private final Field f323_DFHCOMMAREA = Field.group(s_DFHCOMMAREA, 0, 261);
    private final Field f324_COMM_EYECATCHER = Field.alphanumeric(s_DFHCOMMAREA, 0, 4, false);
    private final Field f326_COMM_SORTCODE = Field.zoned(s_DFHCOMMAREA, 4, 6, 0, false, false, false);
    private final Field f327_COMM_NUMBER = Field.zoned(s_DFHCOMMAREA, 10, 10, 0, false, false, false);
    private final Field f328_COMM_NAME = Field.alphanumeric(s_DFHCOMMAREA, 20, 60, false);
    private final Field f329_COMM_ADDRESS = Field.alphanumeric(s_DFHCOMMAREA, 80, 160, false);
    private final Field f330_COMM_DATE_OF_BIRTH = Field.zoned(s_DFHCOMMAREA, 240, 8, 0, false, false, false);
    private final Field f332_COMM_BIRTH_DAY = Field.zoned(s_DFHCOMMAREA, 240, 2, 0, false, false, false);
    private final Field f333_COMM_BIRTH_MONTH = Field.zoned(s_DFHCOMMAREA, 242, 2, 0, false, false, false);
    private final Field f334_COMM_BIRTH_YEAR = Field.zoned(s_DFHCOMMAREA, 244, 4, 0, false, false, false);
    private final Field f335_COMM_CREDIT_SCORE = Field.zoned(s_DFHCOMMAREA, 248, 3, 0, false, false, false);
    private final Field f336_COMM_CS_REVIEW_DATE = Field.zoned(s_DFHCOMMAREA, 251, 8, 0, false, false, false);
    private final Field f341_COMM_SUCCESS = Field.alphanumeric(s_DFHCOMMAREA, 259, 1, false);
    private final Field f342_COMM_FAIL_CODE = Field.alphanumeric(s_DFHCOMMAREA, 260, 1, false);
    private final Field f344_EIBTIME = Field.packed(s_DFHEIBLK, 0, 7, 0, true);
    private final Field f345_EIBDATE = Field.packed(s_DFHEIBLK, 4, 7, 0, true);
    private final Field f346_EIBTRNID = Field.alphanumeric(s_DFHEIBLK, 8, 4, false);
    private final Field f347_EIBTASKN = Field.packed(s_DFHEIBLK, 12, 7, 0, true);
    private final Field f348_EIBTRMID = Field.alphanumeric(s_DFHEIBLK, 16, 4, false);
    private final Field f351_EIBCALEN = Field.binary(s_DFHEIBLK, 24, 4, 0, true, false);
    private final Field f372_EIBRESP = Field.binary(s_DFHEIBLK, 76, 8, 0, true, false);
    private final Field f373_EIBRESP2 = Field.binary(s_DFHEIBLK, 80, 8, 0, true, false);
    private final Field f375_GG_RETURN_CODE = Field.binary(s_GG_RETURN_CODE, 0, 4, 0, true, false);
    private String f14_SQLCAID;  // SQLCAID PIC X(8)
    private long f15_SQLCABC;  // SQLCABC PIC S9(9) COMP-5
    private long f16_SQLCODE;  // SQLCODE PIC S9(9) COMP-5
    private long f18_SQLERRML;  // SQLERRML PIC S9(4) COMP-5
    private String f19_SQLERRMC;  // SQLERRMC PIC X(70)
    private String f20_SQLERRP;  // SQLERRP PIC X(8)
    private String f23_SQLWARN0;  // SQLWARN0 PIC X
    private String f24_SQLWARN1;  // SQLWARN1 PIC X
    private String f25_SQLWARN2;  // SQLWARN2 PIC X
    private String f26_SQLWARN3;  // SQLWARN3 PIC X
    private String f27_SQLWARN4;  // SQLWARN4 PIC X
    private String f28_SQLWARN5;  // SQLWARN5 PIC X
    private String f29_SQLWARN6;  // SQLWARN6 PIC X
    private String f30_SQLWARN7;  // SQLWARN7 PIC X
    private String f31_SQLWARN8;  // SQLWARN8 PIC X
    private String f32_SQLWARN9;  // SQLWARN9 PIC X
    private String f33_SQLWARNA;  // SQLWARNA PIC X
    private String f34_SQLSTATE;  // SQLSTATE PIC X(5)
    private BigDecimal f42_PROC_TRAN_SORT_CODE;  // PROC-TRAN-SORT-CODE PIC 9(6) DISPLAY
    private BigDecimal f43_PROC_TRAN_NUMBER;  // PROC-TRAN-NUMBER PIC 9(8) DISPLAY
    private BigDecimal f54_PROC_TRAN_REF;  // PROC-TRAN-REF PIC 9(12) DISPLAY
    private String f55_PROC_TRAN_TYPE;  // PROC-TRAN-TYPE PIC X(3)
    private BigDecimal f99_PROC_TRAN_AMOUNT;  // PROC-TRAN-AMOUNT PIC S9(10)V99 DISPLAY
    private long f100_PROCTRAN_RIDFLD;  // PROCTRAN-RIDFLD PIC S9(8) BINARY
    private BigDecimal f104_WS_CUSTOMER_NO_NUM;  // WS-CUSTOMER-NO-NUM PIC 9(10) DISPLAY
    private String f111_WS_ABEND_PGM;  // WS-ABEND-PGM PIC X(8)
    private BigDecimal f126_FILE_RETRY;  // FILE-RETRY PIC 999 DISPLAY
    private String f127_WS_EXIT_RETRY_LOOP;  // WS-EXIT-RETRY-LOOP PIC X
    private String f130_CUSTOMER_EYECATCHER;  // CUSTOMER-EYECATCHER PIC X(4)
    private String f134_CUSTOMER_NAME;  // CUSTOMER-NAME PIC X(60)
    private String f135_CUSTOMER_ADDRESS;  // CUSTOMER-ADDRESS PIC X(160)
    private String f148_RETURN_DATA_EYECATCHER;  // RETURN-DATA-EYECATCHER PIC X(4)
    private BigDecimal f149_RETURN_DATA_NUMBER;  // RETURN-DATA-NUMBER PIC 9(10) DISPLAY
    private String f150_RETURN_DATA_NAME;  // RETURN-DATA-NAME PIC X(60)
    private String f151_RETURN_DATA_ADDRESS;  // RETURN-DATA-ADDRESS PIC X(160)
    private BigDecimal f152_RETURN_DATA_DATE_OF_BIRTH;  // RETURN-DATA-DATE-OF-BIRTH PIC 9(8) DISPLAY
    private BigDecimal f154_REQUIRED_SORT_CODE;  // REQUIRED-SORT-CODE PIC 9(6) DISPLAY
    private BigDecimal f155_REQUIRED_CUST_NUMBER;  // REQUIRED-CUST-NUMBER PIC 9(10) DISPLAY
    private BigDecimal f156_RANDOM_CUSTOMER;  // RANDOM-CUSTOMER PIC 9(10) DISPLAY
    private String f158_EXIT_VSAM_READ;  // EXIT-VSAM-READ PIC X
    private String f159_EXIT_DB2_READ;  // EXIT-DB2-READ PIC X
    private String f160_WS_V_RETRIED;  // WS-V-RETRIED PIC X
    private String f161_WS_D_RETRIED;  // WS-D-RETRIED PIC X
    private String f165_NCS_CUST_NO_ACT_NAME;  // NCS-CUST-NO-ACT-NAME PIC X(8)
    private String f166_NCS_CUST_NO_TEST_SORT;  // NCS-CUST-NO-TEST-SORT PIC X(6)
    private String f167_NCS_CUST_NO_FILL;  // NCS-CUST-NO-FILL PIC XX
    private String f170_NCS_CUST_NO_RESP;  // NCS-CUST-NO-RESP PIC XX
    private BigDecimal f171_WS_DISP_CUST_NO_VAL;  // WS-DISP-CUST-NO-VAL PIC S9(18) DISPLAY
    private long f172_WS_CUST_REC_LEN;  // WS-CUST-REC-LEN PIC S9(4) BINARY
    private String f173_NCS_UPDATED;  // NCS-UPDATED PIC X
    private String f183_WS_ORIG_DATE_DD_X;  // WS-ORIG-DATE-DD-X PIC XX
    private String f185_WS_ORIG_DATE_MM_X;  // WS-ORIG-DATE-MM-X PIC XX
    private String f187_WS_ORIG_DATE_YYYY_X;  // WS-ORIG-DATE-YYYY-X PIC X(4)
    private String f188_STORED_SORTCODE;  // STORED-SORTCODE PIC X(6)
    private String f189_STORED_CUSTNO;  // STORED-CUSTNO PIC X(10)
    private String f190_STORED_NAME;  // STORED-NAME PIC X(60)
    private BigDecimal f193_PROCTRAN_RETRY;  // PROCTRAN-RETRY PIC 999 DISPLAY
    private String f200_WS_FINISHED_FETCHING;  // WS-FINISHED-FETCHING PIC X
    private BigDecimal f201_WS_RETRIEVED_CNT;  // WS-RETRIEVED-CNT PIC 9 DISPLAY
    private String f202_WS_CHANNEL_NAME;  // WS-CHANNEL-NAME PIC X(16)
    private String f203_WS_CREDIT_CHECK_ERROR;  // WS-CREDIT-CHECK-ERROR PIC X
    private BigDecimal f204_WS_ACTUAL_CS_SCR;  // WS-ACTUAL-CS-SCR PIC 9(6) DISPLAY
    private BigDecimal f205_WS_TOTAL_CS_SCR;  // WS-TOTAL-CS-SCR PIC 9(6) DISPLAY
    private BigDecimal f211_WS_CHILD_ISSUED_CNT;  // WS-CHILD-ISSUED-CNT PIC 9 DISPLAY
    private BigDecimal f216_WS_CHILD_RECEIVED_CNT;  // WS-CHILD-RECEIVED-CNT PIC 9 DISPLAY
    private long f220_WS_CHILD_FETCH_COMPST;  // WS-CHILD-FETCH-COMPST PIC S9(8) BINARY
    private String f222_WS_CHILD_DATA_EYECATCHER;  // WS-CHILD-DATA-EYECATCHER PIC X(4)
    private String f226_WS_CHILD_DATA_NAME;  // WS-CHILD-DATA-NAME PIC X(60)
    private String f227_WS_CHILD_DATA_ADDRESS;  // WS-CHILD-DATA-ADDRESS PIC X(160)
    private String f235_WS_CHILD_DATA_SUCCESS;  // WS-CHILD-DATA-SUCCESS PIC X
    private String f236_WS_CHILD_DATA_FAIL_CODE;  // WS-CHILD-DATA-FAIL-CODE PIC X
    private String f237_WS_CONTAINER_NAME;  // WS-CONTAINER-NAME PIC X(16)
    private long f238_WS_CHILD_CONTAINER_LEN;  // WS-CHILD-CONTAINER-LEN PIC S9(8) BINARY
    private String f240_CICSTSLEVEL;  // CICSTSLEVEL PIC X(6)
    private BigDecimal f259_WS_TODAY_INT;  // WS-TODAY-INT PIC 9(8) DISPLAY
    private BigDecimal f260_WS_REVIEW_DATE_ADD;  // WS-REVIEW-DATE-ADD PIC 99 DISPLAY
    private BigDecimal f261_WS_NEW_REVIEW_DATE_INT;  // WS-NEW-REVIEW-DATE-INT PIC 9(8) DISPLAY
    private String f263_WS_PUT_CONT_NAME;  // WS-PUT-CONT-NAME PIC X(16)
    private String f266_STORM_DRAIN_CONDITION;  // STORM-DRAIN-CONDITION PIC X(20)
    private String f267_WS_DATE_OF_BIRTH_ERROR;  // WS-DATE-OF-BIRTH-ERROR PIC X
    private long f270_DATE_OF_BIRTH_FORMAT_LENGTH;  // DATE-OF-BIRTH-FORMAT-LENGTH PIC S9(4) BINARY
    private String f271_DATE_OF_BIRTH_FORMAT_TEXT;  // DATE-OF-BIRTH-FORMAT-TEXT PIC X(8)
    private long f273_DATE_OF_BIRTH_CEEDAYS_LENGTH;  // DATE-OF-BIRTH-CEEDAYS-LENGTH PIC S9(4) BINARY
    private String f285_CASE_SEV_CTL;  // CASE-SEV-CTL PIC X
    private String f286_FACILITY_ID;  // FACILITY-ID PIC XXX
    private long f287_I_S_INFO;  // I-S-INFO PIC S9(9) BINARY
    private long f306_LILIAN;  // LILIAN PIC S9(9) BINARY
    private BigDecimal f307_WS_CUSTOMER_AGE;  // WS-CUSTOMER-AGE PIC S9999 DISPLAY
    /** WS-CHILD-DATA's bytes, its typed fields written into them first. */
    private Field pack_f221_WS_CHILD_DATA() {
        Cobol.putText(Field.alphanumeric(s_WS_CHILD_DATA, 0, 4, false), f222_WS_CHILD_DATA_EYECATCHER, CS);
        Cobol.putText(Field.alphanumeric(s_WS_CHILD_DATA, 20, 60, false), f226_WS_CHILD_DATA_NAME, CS);
        Cobol.putText(Field.alphanumeric(s_WS_CHILD_DATA, 80, 160, false), f227_WS_CHILD_DATA_ADDRESS, CS);
        Cobol.putText(Field.alphanumeric(s_WS_CHILD_DATA, 259, 1, false), f235_WS_CHILD_DATA_SUCCESS, CS);
        Cobol.putText(Field.alphanumeric(s_WS_CHILD_DATA, 260, 1, false), f236_WS_CHILD_DATA_FAIL_CODE, CS);
        return f221_WS_CHILD_DATA;
    }

    /** WS-CHILD-DATA's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_f221_WS_CHILD_DATA() {
        f222_WS_CHILD_DATA_EYECATCHER = Cobol.text(Field.alphanumeric(s_WS_CHILD_DATA, 0, 4, false), CS);
        f226_WS_CHILD_DATA_NAME = Cobol.text(Field.alphanumeric(s_WS_CHILD_DATA, 20, 60, false), CS);
        f227_WS_CHILD_DATA_ADDRESS = Cobol.text(Field.alphanumeric(s_WS_CHILD_DATA, 80, 160, false), CS);
        f235_WS_CHILD_DATA_SUCCESS = Cobol.text(Field.alphanumeric(s_WS_CHILD_DATA, 259, 1, false), CS);
        f236_WS_CHILD_DATA_FAIL_CODE = Cobol.text(Field.alphanumeric(s_WS_CHILD_DATA, 260, 1, false), CS);
    }

    /** OUTPUT-DATA's bytes, its typed fields written into them first. */
    private Field pack_f128_OUTPUT_DATA() {
        Cobol.putText(Field.alphanumeric(s_OUTPUT_DATA, 0, 4, false), f130_CUSTOMER_EYECATCHER, CS);
        Cobol.putText(Field.alphanumeric(s_OUTPUT_DATA, 20, 60, false), f134_CUSTOMER_NAME, CS);
        Cobol.putText(Field.alphanumeric(s_OUTPUT_DATA, 80, 160, false), f135_CUSTOMER_ADDRESS, CS);
        return f128_OUTPUT_DATA;
    }

    /** OUTPUT-DATA's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_f128_OUTPUT_DATA() {
        f130_CUSTOMER_EYECATCHER = Cobol.text(Field.alphanumeric(s_OUTPUT_DATA, 0, 4, false), CS);
        f134_CUSTOMER_NAME = Cobol.text(Field.alphanumeric(s_OUTPUT_DATA, 20, 60, false), CS);
        f135_CUSTOMER_ADDRESS = Cobol.text(Field.alphanumeric(s_OUTPUT_DATA, 80, 160, false), CS);
    }

    /** WS-ORIG-DATE-GRP-X's bytes, its typed fields written into them first. */
    private Field pack_f182_WS_ORIG_DATE_GRP_X() {
        Cobol.putText(Field.alphanumeric(s_WS_ORIG_DATE_GRP_X, 0, 2, false), f183_WS_ORIG_DATE_DD_X, CS);
        Cobol.putText(Field.alphanumeric(s_WS_ORIG_DATE_GRP_X, 3, 2, false), f185_WS_ORIG_DATE_MM_X, CS);
        Cobol.putText(Field.alphanumeric(s_WS_ORIG_DATE_GRP_X, 6, 4, false), f187_WS_ORIG_DATE_YYYY_X, CS);
        return f182_WS_ORIG_DATE_GRP_X;
    }

    /** WS-ORIG-DATE-GRP-X's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_f182_WS_ORIG_DATE_GRP_X() {
        f183_WS_ORIG_DATE_DD_X = Cobol.text(Field.alphanumeric(s_WS_ORIG_DATE_GRP_X, 0, 2, false), CS);
        f185_WS_ORIG_DATE_MM_X = Cobol.text(Field.alphanumeric(s_WS_ORIG_DATE_GRP_X, 3, 2, false), CS);
        f187_WS_ORIG_DATE_YYYY_X = Cobol.text(Field.alphanumeric(s_WS_ORIG_DATE_GRP_X, 6, 4, false), CS);
    }

    /** SQLCA's bytes, its typed fields written into them first. */
    private Field pack_f13_SQLCA() {
        Cobol.putText(Field.alphanumeric(s_SQLCA, 0, 8, false), f14_SQLCAID, CS);
        Cobol.putBinary(Field.binary(s_SQLCA, 8, 9, 0, true, true), f15_SQLCABC);
        Cobol.putBinary(Field.binary(s_SQLCA, 12, 9, 0, true, true), f16_SQLCODE);
        Cobol.putBinary(Field.binary(s_SQLCA, 16, 4, 0, true, true), f18_SQLERRML);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 18, 70, false), f19_SQLERRMC, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 88, 8, false), f20_SQLERRP, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 120, 1, false), f23_SQLWARN0, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 121, 1, false), f24_SQLWARN1, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 122, 1, false), f25_SQLWARN2, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 123, 1, false), f26_SQLWARN3, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 124, 1, false), f27_SQLWARN4, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 125, 1, false), f28_SQLWARN5, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 126, 1, false), f29_SQLWARN6, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 127, 1, false), f30_SQLWARN7, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 128, 1, false), f31_SQLWARN8, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 129, 1, false), f32_SQLWARN9, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 130, 1, false), f33_SQLWARNA, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 131, 5, false), f34_SQLSTATE, CS);
        return f13_SQLCA;
    }

    /** SQLCA's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_f13_SQLCA() {
        f14_SQLCAID = Cobol.text(Field.alphanumeric(s_SQLCA, 0, 8, false), CS);
        f15_SQLCABC = Cobol.num(Field.binary(s_SQLCA, 8, 9, 0, true, true), CS).longValue();
        f16_SQLCODE = Cobol.num(Field.binary(s_SQLCA, 12, 9, 0, true, true), CS).longValue();
        f18_SQLERRML = Cobol.num(Field.binary(s_SQLCA, 16, 4, 0, true, true), CS).longValue();
        f19_SQLERRMC = Cobol.text(Field.alphanumeric(s_SQLCA, 18, 70, false), CS);
        f20_SQLERRP = Cobol.text(Field.alphanumeric(s_SQLCA, 88, 8, false), CS);
        f23_SQLWARN0 = Cobol.text(Field.alphanumeric(s_SQLCA, 120, 1, false), CS);
        f24_SQLWARN1 = Cobol.text(Field.alphanumeric(s_SQLCA, 121, 1, false), CS);
        f25_SQLWARN2 = Cobol.text(Field.alphanumeric(s_SQLCA, 122, 1, false), CS);
        f26_SQLWARN3 = Cobol.text(Field.alphanumeric(s_SQLCA, 123, 1, false), CS);
        f27_SQLWARN4 = Cobol.text(Field.alphanumeric(s_SQLCA, 124, 1, false), CS);
        f28_SQLWARN5 = Cobol.text(Field.alphanumeric(s_SQLCA, 125, 1, false), CS);
        f29_SQLWARN6 = Cobol.text(Field.alphanumeric(s_SQLCA, 126, 1, false), CS);
        f30_SQLWARN7 = Cobol.text(Field.alphanumeric(s_SQLCA, 127, 1, false), CS);
        f31_SQLWARN8 = Cobol.text(Field.alphanumeric(s_SQLCA, 128, 1, false), CS);
        f32_SQLWARN9 = Cobol.text(Field.alphanumeric(s_SQLCA, 129, 1, false), CS);
        f33_SQLWARNA = Cobol.text(Field.alphanumeric(s_SQLCA, 130, 1, false), CS);
        f34_SQLSTATE = Cobol.text(Field.alphanumeric(s_SQLCA, 131, 5, false), CS);
    }

    /** DATE-OF-BIRTH-FOR-CEEDAYS's bytes, its typed fields written into them first. */
    private Field pack_f272_DATE_OF_BIRTH_FOR_CEEDAYS() {
        Cobol.putBinary(Field.binary(s_DATE_OF_BIRTH_FOR_CEEDAYS, 0, 4, 0, true, false), f273_DATE_OF_BIRTH_CEEDAYS_LENGTH);
        return f272_DATE_OF_BIRTH_FOR_CEEDAYS;
    }

    /** DATE-OF-BIRTH-FOR-CEEDAYS's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_f272_DATE_OF_BIRTH_FOR_CEEDAYS() {
        f273_DATE_OF_BIRTH_CEEDAYS_LENGTH = Cobol.num(Field.binary(s_DATE_OF_BIRTH_FOR_CEEDAYS, 0, 4, 0, true, false), CS).longValue();
    }

    /** DATE-OF-BIRTH-FORMAT's bytes, its typed fields written into them first. */
    private Field pack_f269_DATE_OF_BIRTH_FORMAT() {
        Cobol.putBinary(Field.binary(s_DATE_OF_BIRTH_FORMAT, 0, 4, 0, true, false), f270_DATE_OF_BIRTH_FORMAT_LENGTH);
        Cobol.putText(Field.alphanumeric(s_DATE_OF_BIRTH_FORMAT, 2, 8, false), f271_DATE_OF_BIRTH_FORMAT_TEXT, CS);
        return f269_DATE_OF_BIRTH_FORMAT;
    }

    /** DATE-OF-BIRTH-FORMAT's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_f269_DATE_OF_BIRTH_FORMAT() {
        f270_DATE_OF_BIRTH_FORMAT_LENGTH = Cobol.num(Field.binary(s_DATE_OF_BIRTH_FORMAT, 0, 4, 0, true, false), CS).longValue();
        f271_DATE_OF_BIRTH_FORMAT_TEXT = Cobol.text(Field.alphanumeric(s_DATE_OF_BIRTH_FORMAT, 2, 8, false), CS);
    }

    /** FC's bytes, its typed fields written into them first. */
    private Field pack_f277_FC() {
        Cobol.putText(Field.alphanumeric(s_FC, 4, 1, false), f285_CASE_SEV_CTL, CS);
        Cobol.putText(Field.alphanumeric(s_FC, 5, 3, false), f286_FACILITY_ID, CS);
        Cobol.putBinary(Field.binary(s_FC, 8, 9, 0, true, false), f287_I_S_INFO);
        return f277_FC;
    }

    /** FC's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_f277_FC() {
        f285_CASE_SEV_CTL = Cobol.text(Field.alphanumeric(s_FC, 4, 1, false), CS);
        f286_FACILITY_ID = Cobol.text(Field.alphanumeric(s_FC, 5, 3, false), CS);
        f287_I_S_INFO = Cobol.num(Field.binary(s_FC, 8, 9, 0, true, false), CS).longValue();
    }

    /** CONDITION-TOKEN-VALUE's bytes, its typed fields written into them first. */
    private Field pack_f278_CONDITION_TOKEN_VALUE() {
        Cobol.putText(Field.alphanumeric(s_FC, 4, 1, false), f285_CASE_SEV_CTL, CS);
        Cobol.putText(Field.alphanumeric(s_FC, 5, 3, false), f286_FACILITY_ID, CS);
        return f278_CONDITION_TOKEN_VALUE;
    }

    /** CONDITION-TOKEN-VALUE's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_f278_CONDITION_TOKEN_VALUE() {
        f285_CASE_SEV_CTL = Cobol.text(Field.alphanumeric(s_FC, 4, 1, false), CS);
        f286_FACILITY_ID = Cobol.text(Field.alphanumeric(s_FC, 5, 3, false), CS);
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
            java.util.Map.entry("PTD2999", 38),
            java.util.Map.entry("PTD2010", 37),
            java.util.Map.entry("POPULATE-TIME-DATE2", 36),
            java.util.Map.entry("DOBC999", 35),
            java.util.Map.entry("DOBC010", 34),
            java.util.Map.entry("DATE-OF-BIRTH-CHECK", 33),
            java.util.Map.entry("GLCV999", 32),
            java.util.Map.entry("GLCV010", 31),
            java.util.Map.entry("GET-LAST-CUSTOMER-VSAM", 30),
            java.util.Map.entry("GMOFH999", 29),
            java.util.Map.entry("GMOFH010", 28),
            java.util.Map.entry("GET-ME-OUT-OF-HERE", 27),
            java.util.Map.entry("WPD999", 26),
            java.util.Map.entry("WPD010", 25),
            java.util.Map.entry("WRITE-PROCTRAN-DB2", 24),
            java.util.Map.entry("WP999", 23),
            java.util.Map.entry("WP010", 22),
            java.util.Map.entry("WRITE-PROCTRAN", 21),
            java.util.Map.entry("WCV999", 20),
            java.util.Map.entry("WCV010", 19),
            java.util.Map.entry("WRITE-CUSTOMER-VSAM", 18),
            java.util.Map.entry("CC999", 17),
            java.util.Map.entry("CC010", 16),
            java.util.Map.entry("CREDIT-CHECK", 15),
            java.util.Map.entry("UN999", 14),
            java.util.Map.entry("UN010", 13),
            java.util.Map.entry("UPD-NCS", 12),
            java.util.Map.entry("DNC999", 11),
            java.util.Map.entry("DNC010", 10),
            java.util.Map.entry("DEQ-NAMED-COUNTER", 9),
            java.util.Map.entry("ENC999", 8),
            java.util.Map.entry("ENC010", 7),
            java.util.Map.entry("ENQ-NAMED-COUNTER", 6),
            java.util.Map.entry("PTD999", 5),
            java.util.Map.entry("PTD010", 4),
            java.util.Map.entry("POPULATE-TIME-DATE", 3),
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

    private void in_CrecustDfhcommarea(CrecustDfhcommarea d, Storage s, int base) {
        if (d == null) {
            return;
        }
        Cobol.move(d.getSubpgmEyecatcher() == null ? "" : d.getSubpgmEyecatcher(), Field.alphanumeric(s, base + 0, 4, false), CS);
        Cobol.move(d.getSubpgmSortcode() == null ? BigDecimal.ZERO : new BigDecimal(d.getSubpgmSortcode().toString()), Field.zoned(s, base + 4, 6, 0, false, false, false), CS);
        Cobol.move(d.getSubpgmNumber() == null ? BigDecimal.ZERO : new BigDecimal(d.getSubpgmNumber().toString()), Field.zoned(s, base + 10, 10, 0, false, false, false), CS);
        Cobol.move(d.getSubpgmName() == null ? "" : d.getSubpgmName(), Field.alphanumeric(s, base + 20, 60, false), CS);
        Cobol.move(d.getSubpgmAddress() == null ? "" : d.getSubpgmAddress(), Field.alphanumeric(s, base + 80, 160, false), CS);
        Cobol.move(d.getSubpgmDateOfBirth() == null ? BigDecimal.ZERO : new BigDecimal(d.getSubpgmDateOfBirth().toString()), Field.zoned(s, base + 240, 8, 0, false, false, false), CS);
        Cobol.move(d.getSubpgmCreditScore() == null ? BigDecimal.ZERO : new BigDecimal(d.getSubpgmCreditScore().toString()), Field.zoned(s, base + 248, 3, 0, false, false, false), CS);
        Cobol.move(d.getSubpgmCsReviewDate() == null ? BigDecimal.ZERO : new BigDecimal(d.getSubpgmCsReviewDate().toString()), Field.zoned(s, base + 251, 8, 0, false, false, false), CS);
        Cobol.move(d.getSubpgmSuccess() == null ? "" : d.getSubpgmSuccess(), Field.alphanumeric(s, base + 259, 1, false), CS);
        Cobol.move(d.getSubpgmFailCode() == null ? "" : d.getSubpgmFailCode(), Field.alphanumeric(s, base + 260, 1, false), CS);
    }

    private void fill_CrecustDfhcommarea(CrecustDfhcommarea d, Storage s, int base) {
        d.setSubpgmEyecatcher(Cobol.text(Field.alphanumeric(s, base + 0, 4, false), CS));
        d.setSubpgmSortcode(Cobol.num(Field.zoned(s, base + 4, 6, 0, false, false, false), CS).intValue());
        d.setSubpgmNumber(Cobol.num(Field.zoned(s, base + 10, 10, 0, false, false, false), CS).longValue());
        d.setSubpgmName(Cobol.text(Field.alphanumeric(s, base + 20, 60, false), CS));
        d.setSubpgmAddress(Cobol.text(Field.alphanumeric(s, base + 80, 160, false), CS));
        d.setSubpgmDateOfBirth(Cobol.num(Field.zoned(s, base + 240, 8, 0, false, false, false), CS).intValue());
        d.setSubpgmCreditScore(Cobol.num(Field.zoned(s, base + 248, 3, 0, false, false, false), CS).intValue());
        d.setSubpgmCsReviewDate(Cobol.num(Field.zoned(s, base + 251, 8, 0, false, false, false), CS).intValue());
        d.setSubpgmSuccess(Cobol.text(Field.alphanumeric(s, base + 259, 1, false), CS));
        d.setSubpgmFailCode(Cobol.text(Field.alphanumeric(s, base + 260, 1, false), CS));
    }

    private CrecustDfhcommarea out_CrecustDfhcommarea(Storage s, int base) {
        CrecustDfhcommarea d = new CrecustDfhcommarea();
        fill_CrecustDfhcommarea(d, s, base);
        return d;
    }

    private final Funcs.Random funcRandom = new Funcs.Random();

    private final OutputDataRepository outputDataRepository;
    private final ProctranRepository proctranRepository;
    private final DatasetResolver datasets;
    private final CobolFiles files;
    private final MainframeClock clock;

    public CrecustService(OutputDataRepository outputDataRepository, ProctranRepository proctranRepository, DatasetResolver datasets, CobolFiles files, MainframeClock clock) {
        this.outputDataRepository = outputDataRepository;
        this.proctranRepository = proctranRepository;
        this.datasets = datasets;
        this.files = files;
        this.clock = clock;
    }

    /** WORKING-STORAGE (and every storage) as its VALUE clauses set it: each entry point starts from here. */
    private void initialState() {
        System.arraycopy(IMAGE_s_SORTCODE, 0, s_SORTCODE.bytes, 0, IMAGE_s_SORTCODE.length);
        System.arraycopy(IMAGE_s_SYSIDERR_RETRY, 0, s_SYSIDERR_RETRY.bytes, 0, IMAGE_s_SYSIDERR_RETRY.length);
        System.arraycopy(IMAGE_s_HOST_PROCTRAN_ROW, 0, s_HOST_PROCTRAN_ROW.bytes, 0, IMAGE_s_HOST_PROCTRAN_ROW.length);
        System.arraycopy(IMAGE_s_SQLCA, 0, s_SQLCA.bytes, 0, IMAGE_s_SQLCA.length);
        System.arraycopy(IMAGE_s_PROCTRAN_AREA, 0, s_PROCTRAN_AREA.bytes, 0, IMAGE_s_PROCTRAN_AREA.length);
        System.arraycopy(IMAGE_s_WS_CICS_WORK_AREA, 0, s_WS_CICS_WORK_AREA.bytes, 0, IMAGE_s_WS_CICS_WORK_AREA.length);
        System.arraycopy(IMAGE_s_WS_TIME_DATA, 0, s_WS_TIME_DATA.bytes, 0, IMAGE_s_WS_TIME_DATA.length);
        System.arraycopy(IMAGE_s_ABNDINFO_REC, 0, s_ABNDINFO_REC.bytes, 0, IMAGE_s_ABNDINFO_REC.length);
        System.arraycopy(IMAGE_s_OUTPUT_DATA, 0, s_OUTPUT_DATA.bytes, 0, IMAGE_s_OUTPUT_DATA.length);
        System.arraycopy(IMAGE_s_RETURN_DATA, 0, s_RETURN_DATA.bytes, 0, IMAGE_s_RETURN_DATA.length);
        System.arraycopy(IMAGE_s_CUSTOMER_KY, 0, s_CUSTOMER_KY.bytes, 0, IMAGE_s_CUSTOMER_KY.length);
        System.arraycopy(IMAGE_s_HIGHEST_CUST_NUMBER, 0, s_HIGHEST_CUST_NUMBER.bytes, 0, IMAGE_s_HIGHEST_CUST_NUMBER.length);
        System.arraycopy(IMAGE_s_SQLCODE_DISPLAY, 0, s_SQLCODE_DISPLAY.bytes, 0, IMAGE_s_SQLCODE_DISPLAY.length);
        System.arraycopy(IMAGE_s_NCS_CUST_NO_STUFF, 0, s_NCS_CUST_NO_STUFF.bytes, 0, IMAGE_s_NCS_CUST_NO_STUFF.length);
        System.arraycopy(IMAGE_s_WS_U_TIME, 0, s_WS_U_TIME.bytes, 0, IMAGE_s_WS_U_TIME.length);
        System.arraycopy(IMAGE_s_WS_ORIG_DATE, 0, s_WS_ORIG_DATE.bytes, 0, IMAGE_s_WS_ORIG_DATE.length);
        System.arraycopy(IMAGE_s_WS_ORIG_DATE_GRP_X, 0, s_WS_ORIG_DATE_GRP_X.bytes, 0, IMAGE_s_WS_ORIG_DATE_GRP_X.length);
        System.arraycopy(IMAGE_s_STORED_DOB, 0, s_STORED_DOB.bytes, 0, IMAGE_s_STORED_DOB.length);
        System.arraycopy(IMAGE_s_WS_EIBTASKN12, 0, s_WS_EIBTASKN12.bytes, 0, IMAGE_s_WS_EIBTASKN12.length);
        System.arraycopy(IMAGE_s_CUSTOMER_KY2, 0, s_CUSTOMER_KY2.bytes, 0, IMAGE_s_CUSTOMER_KY2.length);
        System.arraycopy(IMAGE_s_WS_CC_CNT, 0, s_WS_CC_CNT.bytes, 0, IMAGE_s_WS_CC_CNT.length);
        System.arraycopy(IMAGE_s_WS_CHILD_TOKENS, 0, s_WS_CHILD_TOKENS.bytes, 0, IMAGE_s_WS_CHILD_TOKENS.length);
        System.arraycopy(IMAGE_s_WS_ANY_CHILD_FETCH_CHAN, 0, s_WS_ANY_CHILD_FETCH_CHAN.bytes, 0, IMAGE_s_WS_ANY_CHILD_FETCH_CHAN.length);
        System.arraycopy(IMAGE_s_WS_ANY_CHILD_FETCH_ABCODE, 0, s_WS_ANY_CHILD_FETCH_ABCODE.bytes, 0, IMAGE_s_WS_ANY_CHILD_FETCH_ABCODE.length);
        System.arraycopy(IMAGE_s_WS_CHILD_ARRAY, 0, s_WS_CHILD_ARRAY.bytes, 0, IMAGE_s_WS_CHILD_ARRAY.length);
        System.arraycopy(IMAGE_s_WS_RECEIVE_CHILD_ARRAY, 0, s_WS_RECEIVE_CHILD_ARRAY.bytes, 0, IMAGE_s_WS_RECEIVE_CHILD_ARRAY.length);
        System.arraycopy(IMAGE_s_WS_CHILD_DATA, 0, s_WS_CHILD_DATA.bytes, 0, IMAGE_s_WS_CHILD_DATA.length);
        System.arraycopy(IMAGE_s_WS_RUN_TRANSID, 0, s_WS_RUN_TRANSID.bytes, 0, IMAGE_s_WS_RUN_TRANSID.length);
        System.arraycopy(IMAGE_s_WS_CICSTS_LEVEL_DATA, 0, s_WS_CICSTS_LEVEL_DATA.bytes, 0, IMAGE_s_WS_CICSTS_LEVEL_DATA.length);
        System.arraycopy(IMAGE_s_WS_CURRENT_DATE_DATA, 0, s_WS_CURRENT_DATE_DATA.bytes, 0, IMAGE_s_WS_CURRENT_DATE_DATA.length);
        System.arraycopy(IMAGE_s_WS_CURRENT_DATE_9, 0, s_WS_CURRENT_DATE_9.bytes, 0, IMAGE_s_WS_CURRENT_DATE_9.length);
        System.arraycopy(IMAGE_s_WS_NEW_REVIEW_YYYYMMDD, 0, s_WS_NEW_REVIEW_YYYYMMDD.bytes, 0, IMAGE_s_WS_NEW_REVIEW_YYYYMMDD.length);
        System.arraycopy(IMAGE_s_WS_PUT_CONT_LEN, 0, s_WS_PUT_CONT_LEN.bytes, 0, IMAGE_s_WS_PUT_CONT_LEN.length);
        System.arraycopy(IMAGE_s_WS_SEED, 0, s_WS_SEED.bytes, 0, IMAGE_s_WS_SEED.length);
        System.arraycopy(IMAGE_s_WS_DATE_OF_BIRTH_LILLIAN, 0, s_WS_DATE_OF_BIRTH_LILLIAN.bytes, 0, IMAGE_s_WS_DATE_OF_BIRTH_LILLIAN.length);
        System.arraycopy(IMAGE_s_DATE_OF_BIRTH_FORMAT, 0, s_DATE_OF_BIRTH_FORMAT.bytes, 0, IMAGE_s_DATE_OF_BIRTH_FORMAT.length);
        System.arraycopy(IMAGE_s_DATE_OF_BIRTH_FOR_CEEDAYS, 0, s_DATE_OF_BIRTH_FOR_CEEDAYS.bytes, 0, IMAGE_s_DATE_OF_BIRTH_FOR_CEEDAYS.length);
        System.arraycopy(IMAGE_s_FC, 0, s_FC.bytes, 0, IMAGE_s_FC.length);
        System.arraycopy(IMAGE_s_WS_TODAY_LILLIAN, 0, s_WS_TODAY_LILLIAN.bytes, 0, IMAGE_s_WS_TODAY_LILLIAN.length);
        System.arraycopy(IMAGE_s_WS_TODAY_SECONDS, 0, s_WS_TODAY_SECONDS.bytes, 0, IMAGE_s_WS_TODAY_SECONDS.length);
        System.arraycopy(IMAGE_s_WS_TODAY_GREGORIAN, 0, s_WS_TODAY_GREGORIAN.bytes, 0, IMAGE_s_WS_TODAY_GREGORIAN.length);
        System.arraycopy(IMAGE_s_CHRDATE, 0, s_CHRDATE.bytes, 0, IMAGE_s_CHRDATE.length);
        System.arraycopy(IMAGE_s_PICSTR, 0, s_PICSTR.bytes, 0, IMAGE_s_PICSTR.length);
        System.arraycopy(IMAGE_s_CUSTOMER_CONTROL, 0, s_CUSTOMER_CONTROL.bytes, 0, IMAGE_s_CUSTOMER_CONTROL.length);
        System.arraycopy(IMAGE_s_DFHCOMMAREA, 0, s_DFHCOMMAREA.bytes, 0, IMAGE_s_DFHCOMMAREA.length);
        System.arraycopy(IMAGE_s_DFHEIBLK, 0, s_DFHEIBLK.bytes, 0, IMAGE_s_DFHEIBLK.length);
        System.arraycopy(IMAGE_s_GG_RETURN_CODE, 0, s_GG_RETURN_CODE.bytes, 0, IMAGE_s_GG_RETURN_CODE.length);
        f14_SQLCAID = "        ";
        f15_SQLCABC = 0L;
        f16_SQLCODE = 0L;
        f18_SQLERRML = 0L;
        f19_SQLERRMC = "                                                                      ";
        f20_SQLERRP = "        ";
        f23_SQLWARN0 = " ";
        f24_SQLWARN1 = " ";
        f25_SQLWARN2 = " ";
        f26_SQLWARN3 = " ";
        f27_SQLWARN4 = " ";
        f28_SQLWARN5 = " ";
        f29_SQLWARN6 = " ";
        f30_SQLWARN7 = " ";
        f31_SQLWARN8 = " ";
        f32_SQLWARN9 = " ";
        f33_SQLWARNA = " ";
        f34_SQLSTATE = "     ";
        f42_PROC_TRAN_SORT_CODE = new BigDecimal("0");
        f43_PROC_TRAN_NUMBER = new BigDecimal("0");
        f54_PROC_TRAN_REF = new BigDecimal("0");
        f55_PROC_TRAN_TYPE = "   ";
        f99_PROC_TRAN_AMOUNT = new BigDecimal("0");
        f100_PROCTRAN_RIDFLD = 0L;
        f104_WS_CUSTOMER_NO_NUM = new BigDecimal("0");
        f111_WS_ABEND_PGM = "ABNDPROC";
        f126_FILE_RETRY = new BigDecimal("0");
        f127_WS_EXIT_RETRY_LOOP = " ";
        f130_CUSTOMER_EYECATCHER = "    ";
        f134_CUSTOMER_NAME = "                                                            ";
        f135_CUSTOMER_ADDRESS = "                                                                                                                                                                ";
        f148_RETURN_DATA_EYECATCHER = "    ";
        f149_RETURN_DATA_NUMBER = new BigDecimal("0");
        f150_RETURN_DATA_NAME = "                                                            ";
        f151_RETURN_DATA_ADDRESS = "                                                                                                                                                                ";
        f152_RETURN_DATA_DATE_OF_BIRTH = new BigDecimal("0");
        f154_REQUIRED_SORT_CODE = new BigDecimal("0");
        f155_REQUIRED_CUST_NUMBER = new BigDecimal("0");
        f156_RANDOM_CUSTOMER = new BigDecimal("0");
        f158_EXIT_VSAM_READ = "N";
        f159_EXIT_DB2_READ = "N";
        f160_WS_V_RETRIED = "N";
        f161_WS_D_RETRIED = "N";
        f165_NCS_CUST_NO_ACT_NAME = "CBSACUST";
        f166_NCS_CUST_NO_TEST_SORT = "      ";
        f167_NCS_CUST_NO_FILL = "  ";
        f170_NCS_CUST_NO_RESP = "00";
        f171_WS_DISP_CUST_NO_VAL = new BigDecimal("0");
        f172_WS_CUST_REC_LEN = 0L;
        f173_NCS_UPDATED = "N";
        f183_WS_ORIG_DATE_DD_X = "  ";
        f185_WS_ORIG_DATE_MM_X = "  ";
        f187_WS_ORIG_DATE_YYYY_X = "    ";
        f188_STORED_SORTCODE = "      ";
        f189_STORED_CUSTNO = "          ";
        f190_STORED_NAME = "                                                            ";
        f193_PROCTRAN_RETRY = new BigDecimal("0");
        f200_WS_FINISHED_FETCHING = "N";
        f201_WS_RETRIEVED_CNT = new BigDecimal("0");
        f202_WS_CHANNEL_NAME = "                ";
        f203_WS_CREDIT_CHECK_ERROR = "N";
        f204_WS_ACTUAL_CS_SCR = new BigDecimal("0");
        f205_WS_TOTAL_CS_SCR = new BigDecimal("0");
        f211_WS_CHILD_ISSUED_CNT = new BigDecimal("0");
        f216_WS_CHILD_RECEIVED_CNT = new BigDecimal("0");
        f220_WS_CHILD_FETCH_COMPST = 0L;
        f222_WS_CHILD_DATA_EYECATCHER = "    ";
        f226_WS_CHILD_DATA_NAME = "                                                            ";
        f227_WS_CHILD_DATA_ADDRESS = "                                                                                                                                                                ";
        f235_WS_CHILD_DATA_SUCCESS = " ";
        f236_WS_CHILD_DATA_FAIL_CODE = " ";
        f237_WS_CONTAINER_NAME = "                ";
        f238_WS_CHILD_CONTAINER_LEN = 0L;
        f240_CICSTSLEVEL = "      ";
        f259_WS_TODAY_INT = new BigDecimal("0");
        f260_WS_REVIEW_DATE_ADD = new BigDecimal("0");
        f261_WS_NEW_REVIEW_DATE_INT = new BigDecimal("0");
        f263_WS_PUT_CONT_NAME = "                ";
        f266_STORM_DRAIN_CONDITION = "                    ";
        f267_WS_DATE_OF_BIRTH_ERROR = "N";
        f270_DATE_OF_BIRTH_FORMAT_LENGTH = 10L;
        f271_DATE_OF_BIRTH_FORMAT_TEXT = "YYYYMMDD";
        f273_DATE_OF_BIRTH_CEEDAYS_LENGTH = 10L;
        f285_CASE_SEV_CTL = " ";
        f286_FACILITY_ID = "   ";
        f287_I_S_INFO = 0L;
        f306_LILIAN = 0L;
        f307_WS_CUSTOMER_AGE = new BigDecimal("0");
        funcRandom.reset();
        DC_1.reset();
    }

    /** The program run on its own (no JCL step, no CICS task, no caller): the PROCEDURE DIVISION from its
     *  initial storage; RETURN-CODE. */
    public int runProgram() {
        initialState();
        resetPerform();
        try {
            perform(0, 38);
        } catch (Goback g) {
            // the program ended
        }
        return Cobol.num(f375_GG_RETURN_CODE, CS).intValue();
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
            Cobol.move(task.transid(), f346_EIBTRNID, CS);
            Cobol.move(task.termid() == null ? "" : task.termid(), f348_EIBTRMID, CS);
            Cobol.store(f347_EIBTASKN, BigDecimal.valueOf(task.taskNumber()), false, CS);
            java.time.LocalDateTime now = task.now();
            Cobol.store(f345_EIBDATE, BigDecimal.valueOf((now.getYear() - 1900) * 1000L + now.getDayOfYear()), false, CS);
            Cobol.store(f344_EIBTIME, BigDecimal.valueOf(now.getHour() * 10000L + now.getMinute() * 100L + now.getSecond()), false, CS);
            switch (task.aid() == null ? "" : task.aid()) {
                default -> { }
            }
            Object ca = task.hasCommarea() ? task.commarea(Object.class) : null;
            int calen = 0;
            if (ca instanceof CrecustDfhcommarea x) {
                in_CrecustDfhcommarea(x, s_DFHCOMMAREA, 0);
                caBack = () -> fill_CrecustDfhcommarea(x, s_DFHCOMMAREA, 0);
                calen = DetCics.eibCalen(task, 261);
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
            Cobol.store(f351_EIBCALEN, BigDecimal.valueOf(calen), false, CS);
            try {
                try {
                    perform(0, 38);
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

    public CrecustDfhcommarea handleLink(CrecustDfhcommarea request) {
        CicsTask.Region region = CicsTask.region();
        CicsTask task = region.linked("CRECUST", request);
        region.run(task, "CRECUST", this::runTask);
        return request;
    }

    public CrecustDfhcommarea handleLink(CrecustDfhcommarea request, byte[] area) {
        CicsTask.Region region = CicsTask.region();
        CicsTask task = region.linked("CRECUST", request, area);
        region.run(task, "CRECUST", this::runTask);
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
                perform(0, 38);
            } catch (Goback g) {
                // the program ended
            }
            return Cobol.num(f375_GG_RETURN_CODE, CS).intValue();
        } finally {
            Cobol.swapTruncBinary(truncBefore);
            Cobol.swapNumprocPfd(pfdBefore);
        }
    }

    @Override
    protected int paragraphCount() { return 39; }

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
            case 27: return p27();
            case 28: return p28();
            case 29: return p29();
            case 30: return p30();
            case 31: return p31();
            case 32: return p32();
            case 33: return p33();
            case 34: return p34();
            case 35: return p35();
            case 36: return p36();
            case 37: return p37();
            case 38: return p38();
            default: throw new IllegalStateException("paragraph " + i);
        }
    }

    /** PREMIERE. */
    private int p0() {

        return 1;
    }

    /** P010. */
    private int p1() {
        // MOVE SORTCODE TO REQUIRED-SORT-CODE
        f154_REQUIRED_SORT_CODE = Cobol.zoned(Cobol.num(f1_SORTCODE, CS), 6, 0, false, false, CS);
        // PERFORM POPULATE-TIME-DATE
        perform(3, 5);
        // PERFORM CREDIT-CHECK
        perform(15, 17);
        // IF WS-CREDIT-CHECK-ERROR = 'Y'
        if (f203_WS_CREDIT_CHECK_ERROR.equals("Y")) {
            // MOVE 0 TO COMM-CREDIT-SCORE
            Cobol.move(D0, f335_COMM_CREDIT_SCORE, CS);
            // STRING WS-ORIG-DATE-DD DELIMITED BY SIZE, WS-ORIG-DATE-MM DELIMITED BY SIZE, WS-ORIG-DATE-YYYY DELIMITED BY SIZE INTO COMM-CS-REVIEW-DATE
            Cobol.string(f336_COMM_CS_REVIEW_DATE, null, CS, Cobol.StringPart.size(f177_WS_ORIG_DATE_DD), Cobol.StringPart.size(f179_WS_ORIG_DATE_MM), Cobol.StringPart.size(f181_WS_ORIG_DATE_YYYY));
            // MOVE 'N' TO COMM-SUCCESS
            Cobol.move("N", f341_COMM_SUCCESS, CS);
            // MOVE 'G' TO COMM-FAIL-CODE
            Cobol.move("G", f342_COMM_FAIL_CODE, CS);
            // DISPLAY 'WS-CREDIT-CHECK-ERROR = Y, ' ' RESP=' WS-CICS-RESP ' RESP2=' WS-CICS-RESP2
            Sysout.display("WS-CREDIT-CHECK-ERROR = Y, ", " RESP=", Cobol.displayText(f102_WS_CICS_RESP, CS), " RESP2=", Cobol.displayText(f103_WS_CICS_RESP2, CS));
            // DISPLAY ' Exiting CRECUST. COMMAREA=' DFHCOMMAREA
            Sysout.display("   Exiting CRECUST. COMMAREA=", Cobol.displayText(f323_DFHCOMMAREA, CS));
            // PERFORM GET-ME-OUT-OF-HERE
            perform(27, 29);
        }
        // PERFORM DATE-OF-BIRTH-CHECK
        perform(33, 35);
        // IF WS-DATE-OF-BIRTH-ERROR = 'Y'
        if (f267_WS_DATE_OF_BIRTH_ERROR.equals("Y")) {
            // MOVE 'N' TO COMM-SUCCESS
            Cobol.move("N", f341_COMM_SUCCESS, CS);
            // PERFORM GET-ME-OUT-OF-HERE
            perform(27, 29);
        }
        // PERFORM ENQ-NAMED-COUNTER
        perform(6, 8);
        // PERFORM UPD-NCS
        perform(12, 14);
        // PERFORM WRITE-CUSTOMER-VSAM
        perform(18, 20);
        // PERFORM GET-ME-OUT-OF-HERE
        perform(27, 29);
        return 2;
    }

    /** P999. */
    private int p2() {
        // EXIT
        return 3;
    }

    /** POPULATE-TIME-DATE. */
    private int p3() {

        return 4;
    }

    /** PTD010. */
    private int p4() {
        // EXEC CICS ASKTIME ABSTIME(WS-U-TIME) END-EXEC
        Cobol.store(f174_WS_U_TIME, BigDecimal.valueOf(task.asktime()), false, CS);
        // EXEC CICS FORMATTIME ABSTIME(WS-U-TIME) DDMMYYYY(WS-ORIG-DATE) TIME(PROC-TRAN-TIME OF PROCTRAN-AREA ) DATESEP END-EXEC
        Cobol.move(CicsTask.formatDate(Cobol.num(f174_WS_U_TIME, CS).longValue(), "DDMMYYYY", "/"), f175_WS_ORIG_DATE, CS);
        Cobol.move(CicsTask.formatTime(Cobol.num(f174_WS_U_TIME, CS).longValue(), ""), f49_PROC_TRAN_TIME, CS);
        return 5;
    }

    /** PTD999. */
    private int p5() {
        // EXIT
        return 6;
    }

    /** ENQ-NAMED-COUNTER. */
    private int p6() {

        return 7;
    }

    /** ENC010. */
    private int p7() {
        // MOVE SORTCODE TO NCS-CUST-NO-TEST-SORT
        f166_NCS_CUST_NO_TEST_SORT = Cobol.moveText(f1_SORTCODE, 6, CS);
        // EXEC CICS ENQ RESOURCE(NCS-CUST-NO-NAME) LENGTH(16) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
        int[] enq1 = task.enqChecked("NCS-CUST-NO-NAME", false, Integer.valueOf(16), null);
        Cobol.store(f372_EIBRESP, BigDecimal.valueOf(enq1[0]), false, CS);
        Cobol.store(f373_EIBRESP2, BigDecimal.valueOf(enq1[1]), false, CS);
        Cobol.store(f102_WS_CICS_RESP, BigDecimal.valueOf(enq1[0]), false, CS);
        Cobol.store(f103_WS_CICS_RESP2, BigDecimal.valueOf(enq1[1]), false, CS);
        // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
        if (!(Cobol.num(f102_WS_CICS_RESP, CS).compareTo(D0) == 0)) {
            // MOVE 'N' TO COMM-SUCCESS
            Cobol.move("N", f341_COMM_SUCCESS, CS);
            // MOVE '3' TO COMM-FAIL-CODE
            Cobol.move("3", f342_COMM_FAIL_CODE, CS);
            // PERFORM GET-ME-OUT-OF-HERE
            perform(27, 29);
        }
        return 8;
    }

    /** ENC999. */
    private int p8() {
        // EXIT
        return 9;
    }

    /** DEQ-NAMED-COUNTER. */
    private int p9() {

        return 10;
    }

    /** DNC010. */
    private int p10() {
        // MOVE SORTCODE TO NCS-CUST-NO-TEST-SORT
        f166_NCS_CUST_NO_TEST_SORT = Cobol.moveText(f1_SORTCODE, 6, CS);
        // EXEC CICS DEQ RESOURCE(NCS-CUST-NO-NAME) LENGTH(16) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
        Cobol.store(f372_EIBRESP, BigDecimal.valueOf(0), false, CS);
        Cobol.store(f373_EIBRESP2, BigDecimal.valueOf(0), false, CS);
        Cobol.store(f102_WS_CICS_RESP, BigDecimal.valueOf(0), false, CS);
        Cobol.store(f103_WS_CICS_RESP2, BigDecimal.valueOf(0), false, CS);
        // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
        if (!(Cobol.num(f102_WS_CICS_RESP, CS).compareTo(D0) == 0)) {
            // MOVE 'N' TO COMM-SUCCESS
            Cobol.move("N", f341_COMM_SUCCESS, CS);
            // MOVE '5' TO COMM-FAIL-CODE
            Cobol.move("5", f342_COMM_FAIL_CODE, CS);
            // PERFORM GET-ME-OUT-OF-HERE
            perform(27, 29);
        }
        return 11;
    }

    /** DNC999. */
    private int p11() {
        // EXIT
        return 12;
    }

    /** UPD-NCS. */
    private int p12() {

        return 13;
    }

    /** UN010. */
    private int p13() {
        // MOVE 1 TO NCS-CUST-NO-INC
        Cobol.move(D1, f168_NCS_CUST_NO_INC, CS);
        // PERFORM GET-LAST-CUSTOMER-VSAM
        perform(30, 32);
        // MOVE 'Y' TO NCS-UPDATED
        f173_NCS_UPDATED = "Y";
        return 14;
    }

    /** UN999. */
    private int p14() {
        // EXIT
        return 15;
    }

    /** CREDIT-CHECK. */
    private int p15() {

        return 16;
    }

    /** CC010. */
    private int p16() {
        // MOVE 'CIPCREDCHANN ' TO WS-CHANNEL-NAME
        f202_WS_CHANNEL_NAME = "CIPCREDCHANN    ";
        // MOVE 0 TO WS-CHILD-ISSUED-CNT
        f211_WS_CHILD_ISSUED_CNT = Cobol.zoned(D0, 1, 0, false, false, CS);
        // COMPUTE WS-PUT-CONT-LEN = LENGTH OF DFHCOMMAREA
        BigDecimal v2 = BigDecimal.valueOf(261);
        Cobol.store(f264_WS_PUT_CONT_LEN, v2, false, CS);
        // PERFORM VARYING WS-CC-CNT FROM 1 BY 1 UNTIL WS-CC-CNT > 5
        Cobol.move(D1, f199_WS_CC_CNT, CS);
        while (!(Cobol.cmpNum(f199_WS_CC_CNT, CS).compareTo(D5) > 0)) {
            // STRING 'OCR' DELIMITED BY SIZE, WS-CC-CNT DELIMITED BY SIZE INTO WS-RUN-TRANSID
            Cobol.string(f239_WS_RUN_TRANSID, null, CS, Cobol.StringPart.size("OCR", CS), Cobol.StringPart.size(f199_WS_CC_CNT));
            // EVALUATE WS-CC-CNT
            if ((Cobol.cmpNum(f199_WS_CC_CNT, CS).compareTo(D1) == 0)) {
                // MOVE 'CIPA ' TO WS-PUT-CONT-NAME
                f263_WS_PUT_CONT_NAME = "CIPA            ";
            } else if ((Cobol.cmpNum(f199_WS_CC_CNT, CS).compareTo(D2) == 0)) {
                // MOVE 'CIPB ' TO WS-PUT-CONT-NAME
                f263_WS_PUT_CONT_NAME = "CIPB            ";
            } else if ((Cobol.cmpNum(f199_WS_CC_CNT, CS).compareTo(D3) == 0)) {
                // MOVE 'CIPC ' TO WS-PUT-CONT-NAME
                f263_WS_PUT_CONT_NAME = "CIPC            ";
            } else if ((Cobol.cmpNum(f199_WS_CC_CNT, CS).compareTo(D4) == 0)) {
                // MOVE 'CIPD ' TO WS-PUT-CONT-NAME
                f263_WS_PUT_CONT_NAME = "CIPD            ";
            } else if ((Cobol.cmpNum(f199_WS_CC_CNT, CS).compareTo(D5) == 0)) {
                // MOVE 'CIPE ' TO WS-PUT-CONT-NAME
                f263_WS_PUT_CONT_NAME = "CIPE            ";
            } else if ((Cobol.cmpNum(f199_WS_CC_CNT, CS).compareTo(D6) == 0)) {
                // MOVE 'CIPF ' TO WS-PUT-CONT-NAME
                f263_WS_PUT_CONT_NAME = "CIPF            ";
            } else if ((Cobol.cmpNum(f199_WS_CC_CNT, CS).compareTo(D7) == 0)) {
                // MOVE 'CIPG ' TO WS-PUT-CONT-NAME
                f263_WS_PUT_CONT_NAME = "CIPG            ";
            } else if ((Cobol.cmpNum(f199_WS_CC_CNT, CS).compareTo(D8) == 0)) {
                // MOVE 'CIPH ' TO WS-PUT-CONT-NAME
                f263_WS_PUT_CONT_NAME = "CIPH            ";
            } else if ((Cobol.cmpNum(f199_WS_CC_CNT, CS).compareTo(D9) == 0)) {
                // MOVE 'CIPI ' TO WS-PUT-CONT-NAME
                f263_WS_PUT_CONT_NAME = "CIPI            ";
            }
            // EXEC CICS PUT CONTAINER(WS-PUT-CONT-NAME) FROM(DFHCOMMAREA) FLENGTH(WS-PUT-CONT-LEN) CHANNEL(WS-CHANNEL-NAME) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) 
            int flen4 = Cobol.num(f264_WS_PUT_CONT_LEN, CS).intValue();
            CicsTask.ContainerResult cont3 = task.putContainer(f202_WS_CHANNEL_NAME.strip(), f263_WS_PUT_CONT_NAME.strip(), DetCics.containerData(f323_DFHCOMMAREA, flen4), flen4, null, false);
            Cobol.store(f372_EIBRESP, BigDecimal.valueOf(DetCics.resp(cont3.resp())), false, CS);
            Cobol.store(f373_EIBRESP2, BigDecimal.valueOf(cont3.resp2()), false, CS);
            Cobol.store(f102_WS_CICS_RESP, BigDecimal.valueOf(DetCics.resp(cont3.resp())), false, CS);
            Cobol.store(f103_WS_CICS_RESP2, BigDecimal.valueOf(cont3.resp2()), false, CS);
            // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
            if (!(Cobol.num(f102_WS_CICS_RESP, CS).compareTo(D0) == 0)) {
                // MOVE 'N' TO COMM-SUCCESS
                Cobol.move("N", f341_COMM_SUCCESS, CS);
                // MOVE 'A' TO COMM-FAIL-CODE
                Cobol.move("A", f342_COMM_FAIL_CODE, CS);
                // DISPLAY 'Unsuccessful attempt to PUT CONTAINER. ' 'CONTAINER=' WS-PUT-CONT-NAME 'CHANNEL=' WS-CHANNEL-NAME '. FLENGTH =' WS-PUT-CONT-LEN '.'
                Sysout.display("Unsuccessful attempt to PUT CONTAINER. ", "CONTAINER=", f263_WS_PUT_CONT_NAME, "CHANNEL=", f202_WS_CHANNEL_NAME, ". FLENGTH =", Cobol.displayText(f264_WS_PUT_CONT_LEN, CS), ".");
                // DISPLAY ' RESP=' WS-CICS-RESP ' RESP2=' WS-CICS-RESP2
                Sysout.display("    RESP=", Cobol.displayText(f102_WS_CICS_RESP, CS), " RESP2=", Cobol.displayText(f103_WS_CICS_RESP2, CS));
                // PERFORM GET-ME-OUT-OF-HERE
                perform(27, 29);
            }
            // EXEC CICS RUN TRANSID(WS-RUN-TRANSID) CHANNEL(WS-CHANNEL-NAME) CHILD(WS-ANY-CHILD-TKN) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
            CicsTask.RunResult run5 = task.runTransid(Cobol.text(f239_WS_RUN_TRANSID, CS).strip(), f202_WS_CHANNEL_NAME.strip());
            if (run5.child() != null) DetCics.putPadded(f207_WS_ANY_CHILD_TKN, run5.child(), CS);
            Cobol.store(f372_EIBRESP, BigDecimal.valueOf(DetCics.resp(run5.resp())), false, CS);
            Cobol.store(f373_EIBRESP2, BigDecimal.valueOf(run5.resp2()), false, CS);
            Cobol.store(f102_WS_CICS_RESP, BigDecimal.valueOf(DetCics.resp(run5.resp())), false, CS);
            Cobol.store(f103_WS_CICS_RESP2, BigDecimal.valueOf(run5.resp2()), false, CS);
            // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
            if (!(Cobol.num(f102_WS_CICS_RESP, CS).compareTo(D0) == 0)) {
                // MOVE 'N' TO COMM-SUCCESS
                Cobol.move("N", f341_COMM_SUCCESS, CS);
                // MOVE 'B' TO COMM-FAIL-CODE
                Cobol.move("B", f342_COMM_FAIL_CODE, CS);
                // DISPLAY 'Unsuccessful attempt to RUN TRANSID. ' 'TRANSID=' WS-RUN-TRANSID 'CHANNEL=' WS-CHANNEL-NAME '. TOKEN=' WS-ANY-CHILD-TKN
                Sysout.display("Unsuccessful attempt to RUN TRANSID. ", "TRANSID=", Cobol.displayText(f239_WS_RUN_TRANSID, CS), "CHANNEL=", f202_WS_CHANNEL_NAME, ". TOKEN=", Cobol.displayText(f207_WS_ANY_CHILD_TKN, CS));
                // DISPLAY ' RESP=' WS-CICS-RESP ' RESP2=' WS-CICS-RESP2
                Sysout.display("    RESP=", Cobol.displayText(f102_WS_CICS_RESP, CS), " RESP2=", Cobol.displayText(f103_WS_CICS_RESP2, CS));
                // PERFORM GET-ME-OUT-OF-HERE
                perform(27, 29);
            }
            // ADD 1 TO WS-CHILD-ISSUED-CNT
            BigDecimal t6 = D1;
            f211_WS_CHILD_ISSUED_CNT = Cobol.zoned(f211_WS_CHILD_ISSUED_CNT.add(t6), 1, 0, false, false, CS);
            // MOVE WS-CHANNEL-NAME TO WS-CHILD-CHAN (WS-CHILD-ISSUED-CNT)
            Cobol.move(f202_WS_CHANNEL_NAME, f214_WS_CHILD_CHAN.at(f211_WS_CHILD_ISSUED_CNT.intValue(), 32), CS);
            // MOVE WS-ANY-CHILD-TKN TO WS-CHILD-TKN (WS-CHILD-ISSUED-CNT)
            Cobol.move(f207_WS_ANY_CHILD_TKN, f215_WS_CHILD_TKN.at(f211_WS_CHILD_ISSUED_CNT.intValue(), 32), CS);
            Cobol.store(f199_WS_CC_CNT, Cobol.receiverNum(f199_WS_CC_CNT, CS).add(D1), false, CS);
        }
        // EXEC CICS DELAY FOR SECONDS(3) END-EXEC
        int[] planned8 = task.planned("DELAY", "-");
        if (planned8[0] == 0) planned8 = task.delayOrInvreq(CicsTask.delayMillis(null, null, null, Long.valueOf(3), null), CicsTask.delayRange(null, null, null, Long.valueOf(3), null), "DELAY out of range");
        Cobol.store(f372_EIBRESP, BigDecimal.valueOf(planned8[0]), false, CS);
        Cobol.store(f373_EIBRESP2, BigDecimal.valueOf(planned8[1]), false, CS);
        if (planned8[0] != 0) {
            int to = condition(DetCics.condition(planned8[0]));
            if (to >= 0) return GOTO | to;
        }
        // MOVE 'N' TO WS-FINISHED-FETCHING
        f200_WS_FINISHED_FETCHING = "N";
        // MOVE 0 TO WS-RETRIEVED-CNT
        f201_WS_RETRIEVED_CNT = Cobol.zoned(D0, 1, 0, false, false, CS);
        // MOVE 0 TO WS-TOTAL-CS-SCR
        f205_WS_TOTAL_CS_SCR = Cobol.zoned(D0, 6, 0, false, false, CS);
        // PERFORM UNTIL WS-FINISHED-FETCHING = 'Y'
        while (!(f200_WS_FINISHED_FETCHING.equals("Y"))) {
            // MOVE SPACES TO WS-ANY-CHILD-FETCH-ABCODE
            Cobol.moveFigurative(Figurative.SPACES, f210_WS_ANY_CHILD_FETCH_ABCODE, CS);
            // EXEC CICS FETCH ANY(WS-ANY-CHILD-FETCH-TKN) CHANNEL(WS-ANY-CHILD-FETCH-CHAN) NOSUSPEND COMPSTATUS(WS-CHILD-FETCH-COMPST) ABCODE(WS-ANY-CHILD-FETCH-ABC
            CicsTask.FetchResult fetch9 = task.fetch(null, "NOSUSPEND", 0, true);
            if (fetch9.child() != null) {
                DetCics.putPadded(f208_WS_ANY_CHILD_FETCH_TKN, fetch9.child(), CS);
                DetCics.putPadded(f209_WS_ANY_CHILD_FETCH_CHAN, fetch9.channel(), CS);
                if (fetch9.abcode() != null) DetCics.putPadded(f210_WS_ANY_CHILD_FETCH_ABCODE, fetch9.abcode(), CS);
                f220_WS_CHILD_FETCH_COMPST = Cobol.binary(BigDecimal.valueOf(fetch9.compstatus()), 8, true, false, CS);
            }
            Cobol.store(f372_EIBRESP, BigDecimal.valueOf(DetCics.resp(fetch9.resp())), false, CS);
            Cobol.store(f373_EIBRESP2, BigDecimal.valueOf(fetch9.resp2()), false, CS);
            Cobol.store(f102_WS_CICS_RESP, BigDecimal.valueOf(DetCics.resp(fetch9.resp())), false, CS);
            Cobol.store(f103_WS_CICS_RESP2, BigDecimal.valueOf(fetch9.resp2()), false, CS);
            // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
            if (!(Cobol.num(f102_WS_CICS_RESP, CS).compareTo(D0) == 0)) {
                // IF WS-CICS-RESP = DFHRESP(NOTFINISHED) AND WS-CICS-RESP2 = 52
                if ((Cobol.num(f102_WS_CICS_RESP, CS).compareTo(D113) == 0 && Cobol.num(f103_WS_CICS_RESP2, CS).compareTo(D52) == 0)) {
                    // IF WS-RETRIEVED-CNT = 0
                    if (f201_WS_RETRIEVED_CNT.compareTo(D0) == 0) {
                        // MOVE 'Y' TO WS-FINISHED-FETCHING
                        f200_WS_FINISHED_FETCHING = "Y";
                        // MOVE 0 TO COMM-CREDIT-SCORE
                        Cobol.move(D0, f335_COMM_CREDIT_SCORE, CS);
                        // MOVE 'Y' TO WS-CREDIT-CHECK-ERROR
                        f203_WS_CREDIT_CHECK_ERROR = "Y";
                        // STRING WS-ORIG-DATE-DD DELIMITED BY SIZE, WS-ORIG-DATE-MM DELIMITED BY SIZE, WS-ORIG-DATE-YYYY DELIMITED BY SIZE INTO COMM-CS-REVIEW-DATE
                        Cobol.string(f336_COMM_CS_REVIEW_DATE, null, CS, Cobol.StringPart.size(f177_WS_ORIG_DATE_DD), Cobol.StringPart.size(f179_WS_ORIG_DATE_MM), Cobol.StringPart.size(f181_WS_ORIG_DATE_YYYY));
                        // MOVE 'N' TO COMM-SUCCESS
                        Cobol.move("N", f341_COMM_SUCCESS, CS);
                        // MOVE 'C' TO COMM-FAIL-CODE
                        Cobol.move("C", f342_COMM_FAIL_CODE, CS);
                        // DISPLAY 'EXEC CICS FETCH ANY failed. RESP=' WS-CICS-RESP ' RESP2=' WS-CICS-RESP2
                        Sysout.display("EXEC CICS FETCH ANY failed. RESP=", Cobol.displayText(f102_WS_CICS_RESP, CS), " RESP2=", Cobol.displayText(f103_WS_CICS_RESP2, CS));
                        // DISPLAY ' NOTFINISHED (no data) was returned'
                        Sysout.display("   NOTFINISHED (no data) was returned");
                        // DISPLAY ' Exiting CRECUST. COMMAREA=' DFHCOMMAREA
                        Sysout.display("   Exiting CRECUST. COMMAREA=", Cobol.displayText(f323_DFHCOMMAREA, CS));
                        // PERFORM GET-ME-OUT-OF-HERE
                        perform(27, 29);
                    } else {
                        // MOVE 'Y' TO WS-FINISHED-FETCHING
                        f200_WS_FINISHED_FETCHING = "Y";
                        // MOVE 'N' TO WS-CREDIT-CHECK-ERROR
                        f203_WS_CREDIT_CHECK_ERROR = "N";
                        // COMPUTE WS-ACTUAL-CS-SCR = WS-TOTAL-CS-SCR / WS-RETRIEVED-CNT
                        BigDecimal v10 = Cobol.divide(f205_WS_TOTAL_CS_SCR, f201_WS_RETRIEVED_CNT);
                        if (!Cobol.isNan(v10)) f204_WS_ACTUAL_CS_SCR = Cobol.zoned(v10, 6, 0, false, false, CS);
                        // MOVE WS-ACTUAL-CS-SCR TO COMM-CREDIT-SCORE
                        Cobol.move(f204_WS_ACTUAL_CS_SCR, f335_COMM_CREDIT_SCORE, CS);
                        // MOVE FUNCTION CURRENT-DATE TO WS-CURRENT-DATE-DATA
                        Cobol.move(DetCics.currentDate(task.now()), f247_WS_CURRENT_DATE_DATA, CS);
                        // MOVE WS-CURRENT-DATE-DATA (1:8) TO WS-CURRENT-DATE-9
                        Cobol.move(f247_WS_CURRENT_DATE_DATA.ref(1, Integer.valueOf(8)), f258_WS_CURRENT_DATE_9, CS);
                        // COMPUTE WS-TODAY-INT = FUNCTION INTEGER-OF-DATE (WS-CURRENT-DATE-9)
                        BigDecimal v11 = Funcs.integerOfDate(Cobol.num(f258_WS_CURRENT_DATE_9, CS));
                        f259_WS_TODAY_INT = Cobol.zoned(v11, 8, 0, false, false, CS);
                        // MOVE EIBTASKN TO WS-SEED
                        Cobol.move(f347_EIBTASKN, f265_WS_SEED, CS);
                        // COMPUTE WS-REVIEW-DATE-ADD = ((21 - 1) * FUNCTION RANDOM(WS-SEED)) + 1
                        BigDecimal v12 = Cobol.add(D20.multiply(funcRandom.next(Cobol.num(f265_WS_SEED, CS))), DC_1);
                        f260_WS_REVIEW_DATE_ADD = Cobol.zoned(v12, 2, 0, false, false, CS);
                        // COMPUTE WS-NEW-REVIEW-DATE-INT = WS-TODAY-INT + WS-REVIEW-DATE-ADD
                        BigDecimal v13 = f259_WS_TODAY_INT.add(f260_WS_REVIEW_DATE_ADD);
                        f261_WS_NEW_REVIEW_DATE_INT = Cobol.zoned(v13, 8, 0, false, false, CS);
                        // COMPUTE WS-NEW-REVIEW-YYYYMMDD = FUNCTION DATE-OF-INTEGER (WS-NEW-REVIEW-DATE-INT)
                        BigDecimal v14 = Funcs.dateOfInteger(f261_WS_NEW_REVIEW_DATE_INT);
                        Cobol.store(f262_WS_NEW_REVIEW_YYYYMMDD, v14, false, CS);
                        // MOVE WS-NEW-REVIEW-YYYYMMDD(1:4) TO COMM-CS-REVIEW-DATE(5:4)
                        Cobol.move(f262_WS_NEW_REVIEW_YYYYMMDD.ref(1, Integer.valueOf(4)), f336_COMM_CS_REVIEW_DATE.ref(5, Integer.valueOf(4)), CS);
                        // MOVE WS-NEW-REVIEW-YYYYMMDD(5:2) TO COMM-CS-REVIEW-DATE(3:2)
                        Cobol.move(f262_WS_NEW_REVIEW_YYYYMMDD.ref(5, Integer.valueOf(2)), f336_COMM_CS_REVIEW_DATE.ref(3, Integer.valueOf(2)), CS);
                        // MOVE WS-NEW-REVIEW-YYYYMMDD(7:2) TO COMM-CS-REVIEW-DATE(1:2)
                        Cobol.move(f262_WS_NEW_REVIEW_YYYYMMDD.ref(7, Integer.valueOf(2)), f336_COMM_CS_REVIEW_DATE.ref(1, Integer.valueOf(2)), CS);
                    }
                }
                // IF WS-CICS-RESP = DFHRESP(INVREQ) AND WS-CICS-RESP2 = 1
                if ((Cobol.num(f102_WS_CICS_RESP, CS).compareTo(D16) == 0 && Cobol.num(f103_WS_CICS_RESP2, CS).compareTo(D1) == 0)) {
                    // MOVE 0 TO COMM-CREDIT-SCORE
                    Cobol.move(D0, f335_COMM_CREDIT_SCORE, CS);
                    // STRING WS-ORIG-DATE-DD DELIMITED BY SIZE, WS-ORIG-DATE-MM DELIMITED BY SIZE, WS-ORIG-DATE-YYYY DELIMITED BY SIZE INTO COMM-CS-REVIEW-DATE
                    Cobol.string(f336_COMM_CS_REVIEW_DATE, null, CS, Cobol.StringPart.size(f177_WS_ORIG_DATE_DD), Cobol.StringPart.size(f179_WS_ORIG_DATE_MM), Cobol.StringPart.size(f181_WS_ORIG_DATE_YYYY));
                    // MOVE 'N' TO COMM-SUCCESS
                    Cobol.move("N", f341_COMM_SUCCESS, CS);
                    // MOVE 'D' TO COMM-FAIL-CODE
                    Cobol.move("D", f342_COMM_FAIL_CODE, CS);
                    // DISPLAY 'EXEC CICS FETCH ANY failed. RESP=' WS-CICS-RESP ' RESP2=' WS-CICS-RESP2
                    Sysout.display("EXEC CICS FETCH ANY failed. RESP=", Cobol.displayText(f102_WS_CICS_RESP, CS), " RESP2=", Cobol.displayText(f103_WS_CICS_RESP2, CS));
                    // DISPLAY ' INVREQ (no data) was returned'
                    Sysout.display("   INVREQ (no data) was returned");
                    // DISPLAY ' Exiting CRECUST. COMMAREA=' DFHCOMMAREA
                    Sysout.display("   Exiting CRECUST. COMMAREA=", Cobol.displayText(f323_DFHCOMMAREA, CS));
                    // PERFORM GET-ME-OUT-OF-HERE
                    perform(27, 29);
                }
                // IF WS-CICS-RESP = DFHRESP(NOTFND) AND WS-CICS-RESP2 = 1
                if ((Cobol.num(f102_WS_CICS_RESP, CS).compareTo(D13) == 0 && Cobol.num(f103_WS_CICS_RESP2, CS).compareTo(D1) == 0)) {
                    // IF WS-RETRIEVED-CNT = 0
                    if (f201_WS_RETRIEVED_CNT.compareTo(D0) == 0) {
                        // MOVE 'Y' TO WS-FINISHED-FETCHING
                        f200_WS_FINISHED_FETCHING = "Y";
                        // MOVE 0 TO COMM-CREDIT-SCORE
                        Cobol.move(D0, f335_COMM_CREDIT_SCORE, CS);
                        // STRING WS-ORIG-DATE-DD DELIMITED BY SIZE, WS-ORIG-DATE-MM DELIMITED BY SIZE, WS-ORIG-DATE-YYYY DELIMITED BY SIZE INTO COMM-CS-REVIEW-DATE
                        Cobol.string(f336_COMM_CS_REVIEW_DATE, null, CS, Cobol.StringPart.size(f177_WS_ORIG_DATE_DD), Cobol.StringPart.size(f179_WS_ORIG_DATE_MM), Cobol.StringPart.size(f181_WS_ORIG_DATE_YYYY));
                        // MOVE 'Y' TO WS-CREDIT-CHECK-ERROR
                        f203_WS_CREDIT_CHECK_ERROR = "Y";
                    } else {
                        // MOVE 'Y' TO WS-FINISHED-FETCHING
                        f200_WS_FINISHED_FETCHING = "Y";
                        // MOVE 'N' TO WS-CREDIT-CHECK-ERROR
                        f203_WS_CREDIT_CHECK_ERROR = "N";
                        // COMPUTE WS-ACTUAL-CS-SCR = WS-TOTAL-CS-SCR / WS-RETRIEVED-CNT
                        BigDecimal v15 = Cobol.divide(f205_WS_TOTAL_CS_SCR, f201_WS_RETRIEVED_CNT);
                        if (!Cobol.isNan(v15)) f204_WS_ACTUAL_CS_SCR = Cobol.zoned(v15, 6, 0, false, false, CS);
                        // MOVE WS-ACTUAL-CS-SCR TO COMM-CREDIT-SCORE
                        Cobol.move(f204_WS_ACTUAL_CS_SCR, f335_COMM_CREDIT_SCORE, CS);
                        // MOVE FUNCTION CURRENT-DATE TO WS-CURRENT-DATE-DATA
                        Cobol.move(DetCics.currentDate(task.now()), f247_WS_CURRENT_DATE_DATA, CS);
                        // MOVE WS-CURRENT-DATE-DATA (1:8) TO WS-CURRENT-DATE-9
                        Cobol.move(f247_WS_CURRENT_DATE_DATA.ref(1, Integer.valueOf(8)), f258_WS_CURRENT_DATE_9, CS);
                        // COMPUTE WS-TODAY-INT = FUNCTION INTEGER-OF-DATE (WS-CURRENT-DATE-9)
                        BigDecimal v16 = Funcs.integerOfDate(Cobol.num(f258_WS_CURRENT_DATE_9, CS));
                        f259_WS_TODAY_INT = Cobol.zoned(v16, 8, 0, false, false, CS);
                        // MOVE EIBTASKN TO WS-SEED
                        Cobol.move(f347_EIBTASKN, f265_WS_SEED, CS);
                        // COMPUTE WS-REVIEW-DATE-ADD = ((21 - 1) * FUNCTION RANDOM(WS-SEED)) + 1
                        BigDecimal v17 = Cobol.add(D20.multiply(funcRandom.next(Cobol.num(f265_WS_SEED, CS))), DC_1);
                        f260_WS_REVIEW_DATE_ADD = Cobol.zoned(v17, 2, 0, false, false, CS);
                        // COMPUTE WS-NEW-REVIEW-DATE-INT = WS-TODAY-INT + WS-REVIEW-DATE-ADD
                        BigDecimal v18 = f259_WS_TODAY_INT.add(f260_WS_REVIEW_DATE_ADD);
                        f261_WS_NEW_REVIEW_DATE_INT = Cobol.zoned(v18, 8, 0, false, false, CS);
                        // COMPUTE WS-NEW-REVIEW-YYYYMMDD = FUNCTION DATE-OF-INTEGER (WS-NEW-REVIEW-DATE-INT)
                        BigDecimal v19 = Funcs.dateOfInteger(f261_WS_NEW_REVIEW_DATE_INT);
                        Cobol.store(f262_WS_NEW_REVIEW_YYYYMMDD, v19, false, CS);
                        // MOVE WS-NEW-REVIEW-YYYYMMDD(1:4) TO COMM-CS-REVIEW-DATE(5:4)
                        Cobol.move(f262_WS_NEW_REVIEW_YYYYMMDD.ref(1, Integer.valueOf(4)), f336_COMM_CS_REVIEW_DATE.ref(5, Integer.valueOf(4)), CS);
                        // MOVE WS-NEW-REVIEW-YYYYMMDD(5:2) TO COMM-CS-REVIEW-DATE(3:2)
                        Cobol.move(f262_WS_NEW_REVIEW_YYYYMMDD.ref(5, Integer.valueOf(2)), f336_COMM_CS_REVIEW_DATE.ref(3, Integer.valueOf(2)), CS);
                        // MOVE WS-NEW-REVIEW-YYYYMMDD(7:2) TO COMM-CS-REVIEW-DATE(1:2)
                        Cobol.move(f262_WS_NEW_REVIEW_YYYYMMDD.ref(7, Integer.valueOf(2)), f336_COMM_CS_REVIEW_DATE.ref(1, Integer.valueOf(2)), CS);
                    }
                }
            } else {
                // EVALUATE WS-CHILD-FETCH-COMPST
                if ((f220_WS_CHILD_FETCH_COMPST == 1016L)) {
                    // EVALUATE WS-ANY-CHILD-FETCH-TKN
                    if ((Cobol.compare(f208_WS_ANY_CHILD_FETCH_TKN, f215_WS_CHILD_TKN.at(1, 32), CS) == 0)) {
                        // MOVE 'CIPA ' TO WS-CONTAINER-NAME
                        f237_WS_CONTAINER_NAME = "CIPA            ";
                    } else if ((Cobol.compare(f208_WS_ANY_CHILD_FETCH_TKN, f215_WS_CHILD_TKN.at(2, 32), CS) == 0)) {
                        // MOVE 'CIPB ' TO WS-CONTAINER-NAME
                        f237_WS_CONTAINER_NAME = "CIPB            ";
                    } else if ((Cobol.compare(f208_WS_ANY_CHILD_FETCH_TKN, f215_WS_CHILD_TKN.at(3, 32), CS) == 0)) {
                        // MOVE 'CIPC ' TO WS-CONTAINER-NAME
                        f237_WS_CONTAINER_NAME = "CIPC            ";
                    } else if ((Cobol.compare(f208_WS_ANY_CHILD_FETCH_TKN, f215_WS_CHILD_TKN.at(4, 32), CS) == 0)) {
                        // MOVE 'CIPD ' TO WS-CONTAINER-NAME
                        f237_WS_CONTAINER_NAME = "CIPD            ";
                    } else if ((Cobol.compare(f208_WS_ANY_CHILD_FETCH_TKN, f215_WS_CHILD_TKN.at(5, 32), CS) == 0)) {
                        // MOVE 'CIPE ' TO WS-CONTAINER-NAME
                        f237_WS_CONTAINER_NAME = "CIPE            ";
                    } else if ((Cobol.compare(f208_WS_ANY_CHILD_FETCH_TKN, f215_WS_CHILD_TKN.at(6, 32), CS) == 0)) {
                        // MOVE 'CIPF ' TO WS-CONTAINER-NAME
                        f237_WS_CONTAINER_NAME = "CIPF            ";
                    } else if ((Cobol.compare(f208_WS_ANY_CHILD_FETCH_TKN, f215_WS_CHILD_TKN.at(7, 32), CS) == 0)) {
                        // MOVE 'CIPG ' TO WS-CONTAINER-NAME
                        f237_WS_CONTAINER_NAME = "CIPG            ";
                    } else if ((Cobol.compare(f208_WS_ANY_CHILD_FETCH_TKN, f215_WS_CHILD_TKN.at(8, 32), CS) == 0)) {
                        // MOVE 'CIPH ' TO WS-CONTAINER-NAME
                        f237_WS_CONTAINER_NAME = "CIPH            ";
                    } else if ((Cobol.compare(f208_WS_ANY_CHILD_FETCH_TKN, f215_WS_CHILD_TKN.at(9, 32), CS) == 0)) {
                        // MOVE 'CIPI ' TO WS-CONTAINER-NAME
                        f237_WS_CONTAINER_NAME = "CIPI            ";
                    }
                    // MOVE 261 TO WS-CHILD-CONTAINER-LEN
                    f238_WS_CHILD_CONTAINER_LEN = 261L;
                    // EXEC CICS GET CONTAINER(WS-CONTAINER-NAME) CHANNEL(WS-ANY-CHILD-FETCH-CHAN) INTO(WS-CHILD-DATA) FLENGTH(WS-CHILD-CONTAINER-LEN) RESP(WS-CICS-RESP) RES
                    pack_f221_WS_CHILD_DATA();
                    CicsTask.ContainerResult cont20 = task.getContainer(Cobol.text(f209_WS_ANY_CHILD_FETCH_CHAN, CS).strip(), f237_WS_CONTAINER_NAME.strip(), DetCics.containerLimit(f221_WS_CHILD_DATA, BigDecimal.valueOf(f238_WS_CHILD_CONTAINER_LEN).intValue()));
                    if (cont20.data() != null) DetCics.put(f221_WS_CHILD_DATA, cont20.data());
                    if (cont20.length() >= 0) f238_WS_CHILD_CONTAINER_LEN = Cobol.binary(BigDecimal.valueOf(cont20.length()), 8, true, false, CS);
                    Cobol.store(f372_EIBRESP, BigDecimal.valueOf(DetCics.resp(cont20.resp())), false, CS);
                    Cobol.store(f373_EIBRESP2, BigDecimal.valueOf(cont20.resp2()), false, CS);
                    Cobol.store(f102_WS_CICS_RESP, BigDecimal.valueOf(DetCics.resp(cont20.resp())), false, CS);
                    Cobol.store(f103_WS_CICS_RESP2, BigDecimal.valueOf(cont20.resp2()), false, CS);
                    unpack_f221_WS_CHILD_DATA();
                    // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
                    if (!(Cobol.num(f102_WS_CICS_RESP, CS).compareTo(D0) == 0)) {
                        // MOVE 0 TO COMM-CREDIT-SCORE
                        Cobol.move(D0, f335_COMM_CREDIT_SCORE, CS);
                        // STRING WS-ORIG-DATE-DD DELIMITED BY SIZE, WS-ORIG-DATE-MM DELIMITED BY SIZE, WS-ORIG-DATE-YYYY DELIMITED BY SIZE INTO COMM-CS-REVIEW-DATE
                        Cobol.string(f336_COMM_CS_REVIEW_DATE, null, CS, Cobol.StringPart.size(f177_WS_ORIG_DATE_DD), Cobol.StringPart.size(f179_WS_ORIG_DATE_MM), Cobol.StringPart.size(f181_WS_ORIG_DATE_YYYY));
                        // MOVE 'N' TO COMM-SUCCESS
                        Cobol.move("N", f341_COMM_SUCCESS, CS);
                        // MOVE 'E' TO COMM-FAIL-CODE
                        Cobol.move("E", f342_COMM_FAIL_CODE, CS);
                        // DISPLAY 'EXEC CICS FETCH ANY worked, ' 'but GET CONTAINER failed.' ' CONTAINER=' WS-CONTAINER-NAME ' CHANNEL=' WS-ANY-CHILD-FETCH-CHAN ' RESP=' WS-CIC
                        Sysout.display("EXEC CICS FETCH ANY worked, ", "but GET CONTAINER failed.", " CONTAINER=", f237_WS_CONTAINER_NAME, " CHANNEL=", Cobol.displayText(f209_WS_ANY_CHILD_FETCH_CHAN, CS), " RESP=", Cobol.displayText(f102_WS_CICS_RESP, CS), " RESP2=", Cobol.displayText(f103_WS_CICS_RESP2, CS));
                        // DISPLAY ' Exiting CRECUST. COMMAREA=' DFHCOMMAREA
                        Sysout.display("   Exiting CRECUST. COMMAREA=", Cobol.displayText(f323_DFHCOMMAREA, CS));
                        // PERFORM GET-ME-OUT-OF-HERE
                        perform(27, 29);
                    }
                    // COMPUTE WS-RETRIEVED-CNT = WS-RETRIEVED-CNT + 1
                    BigDecimal v21 = Cobol.add(f201_WS_RETRIEVED_CNT, DC_1);
                    f201_WS_RETRIEVED_CNT = Cobol.zoned(v21, 1, 0, false, false, CS);
                    // COMPUTE WS-TOTAL-CS-SCR = WS-TOTAL-CS-SCR + WS-CHILD-DATA-CREDIT-SCORE
                    BigDecimal v22 = f205_WS_TOTAL_CS_SCR.add(Cobol.num(f233_WS_CHILD_DATA_CREDIT_SCORE, CS));
                    f205_WS_TOTAL_CS_SCR = Cobol.zoned(v22, 6, 0, false, false, CS);
                } else if ((f220_WS_CHILD_FETCH_COMPST == 900L)) {
                    // MOVE 0 TO COMM-CREDIT-SCORE
                    Cobol.move(D0, f335_COMM_CREDIT_SCORE, CS);
                    // STRING WS-ORIG-DATE-DD DELIMITED BY SIZE, WS-ORIG-DATE-MM DELIMITED BY SIZE, WS-ORIG-DATE-YYYY DELIMITED BY SIZE INTO COMM-CS-REVIEW-DATE
                    Cobol.string(f336_COMM_CS_REVIEW_DATE, null, CS, Cobol.StringPart.size(f177_WS_ORIG_DATE_DD), Cobol.StringPart.size(f179_WS_ORIG_DATE_MM), Cobol.StringPart.size(f181_WS_ORIG_DATE_YYYY));
                    // MOVE 'N' TO COMM-SUCCESS
                    Cobol.move("N", f341_COMM_SUCCESS, CS);
                    // MOVE 'F' TO COMM-FAIL-CODE
                    Cobol.move("F", f342_COMM_FAIL_CODE, CS);
                    // PERFORM GET-ME-OUT-OF-HERE
                    perform(27, 29);
                } else if ((f220_WS_CHILD_FETCH_COMPST == 1214L)) {
                    // MOVE 0 TO COMM-CREDIT-SCORE
                    Cobol.move(D0, f335_COMM_CREDIT_SCORE, CS);
                    // STRING WS-ORIG-DATE-DD DELIMITED BY SIZE, WS-ORIG-DATE-MM DELIMITED BY SIZE, WS-ORIG-DATE-YYYY DELIMITED BY SIZE INTO COMM-CS-REVIEW-DATE
                    Cobol.string(f336_COMM_CS_REVIEW_DATE, null, CS, Cobol.StringPart.size(f177_WS_ORIG_DATE_DD), Cobol.StringPart.size(f179_WS_ORIG_DATE_MM), Cobol.StringPart.size(f181_WS_ORIG_DATE_YYYY));
                    // MOVE 'N' TO COMM-SUCCESS
                    Cobol.move("N", f341_COMM_SUCCESS, CS);
                    // MOVE 'G' TO COMM-FAIL-CODE
                    Cobol.move("G", f342_COMM_FAIL_CODE, CS);
                    // DISPLAY 'EXEC CICS FETCH ANY worked, ' 'but COMP-STATUS = SECERROR.' ' RESP=' WS-CICS-RESP ' RESP2=' WS-CICS-RESP2
                    Sysout.display("EXEC CICS FETCH ANY worked, ", "but COMP-STATUS = SECERROR.", " RESP=", Cobol.displayText(f102_WS_CICS_RESP, CS), " RESP2=", Cobol.displayText(f103_WS_CICS_RESP2, CS));
                    // DISPLAY ' Exiting CRECUST. COMMAREA=' DFHCOMMAREA
                    Sysout.display("   Exiting CRECUST. COMMAREA=", Cobol.displayText(f323_DFHCOMMAREA, CS));
                    // PERFORM GET-ME-OUT-OF-HERE
                    perform(27, 29);
                } else if (true) {
                    // MOVE 0 TO COMM-CREDIT-SCORE
                    Cobol.move(D0, f335_COMM_CREDIT_SCORE, CS);
                    // STRING WS-ORIG-DATE-DD DELIMITED BY SIZE, WS-ORIG-DATE-MM DELIMITED BY SIZE, WS-ORIG-DATE-YYYY DELIMITED BY SIZE INTO COMM-CS-REVIEW-DATE
                    Cobol.string(f336_COMM_CS_REVIEW_DATE, null, CS, Cobol.StringPart.size(f177_WS_ORIG_DATE_DD), Cobol.StringPart.size(f179_WS_ORIG_DATE_MM), Cobol.StringPart.size(f181_WS_ORIG_DATE_YYYY));
                    // MOVE 'N' TO COMM-SUCCESS
                    Cobol.move("N", f341_COMM_SUCCESS, CS);
                    // MOVE 'H' TO COMM-FAIL-CODE
                    Cobol.move("H", f342_COMM_FAIL_CODE, CS);
                    // DISPLAY 'EXEC CICS FETCH ANY worked, ' 'but COMP-STATUS IS UNKNOWN.' ' RESP=' WS-CICS-RESP ' RESP2=' WS-CICS-RESP2
                    Sysout.display("EXEC CICS FETCH ANY worked, ", "but COMP-STATUS IS UNKNOWN.", " RESP=", Cobol.displayText(f102_WS_CICS_RESP, CS), " RESP2=", Cobol.displayText(f103_WS_CICS_RESP2, CS));
                    // DISPLAY ' Exiting CRECUST. COMMAREA=' DFHCOMMAREA
                    Sysout.display("   Exiting CRECUST. COMMAREA=", Cobol.displayText(f323_DFHCOMMAREA, CS));
                    // PERFORM GET-ME-OUT-OF-HERE
                    perform(27, 29);
                }
            }
        }
        return 17;
    }

    /** CC999. */
    private int p17() {
        // EXIT
        return 18;
    }

    /** WRITE-CUSTOMER-VSAM. */
    private int p18() {

        return 19;
    }

    /** WCV010. */
    private int p19() {
        // INITIALIZE OUTPUT-DATA
        pack_f128_OUTPUT_DATA();
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f128_OUTPUT_DATA.storage(), f128_OUTPUT_DATA.offset() + 0, 4, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f128_OUTPUT_DATA.storage(), f128_OUTPUT_DATA.offset() + 4, 6, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f128_OUTPUT_DATA.storage(), f128_OUTPUT_DATA.offset() + 10, 10, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f128_OUTPUT_DATA.storage(), f128_OUTPUT_DATA.offset() + 20, 60, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f128_OUTPUT_DATA.storage(), f128_OUTPUT_DATA.offset() + 80, 160, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f128_OUTPUT_DATA.storage(), f128_OUTPUT_DATA.offset() + 240, 8, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f128_OUTPUT_DATA.storage(), f128_OUTPUT_DATA.offset() + 248, 3, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f128_OUTPUT_DATA.storage(), f128_OUTPUT_DATA.offset() + 251, 8, 0, false, false, false), CS);
        unpack_f128_OUTPUT_DATA();
        // MOVE 'CUST' TO CUSTOMER-EYECATCHER
        f130_CUSTOMER_EYECATCHER = "CUST";
        // MOVE SORTCODE TO CUSTOMER-SORTCODE
        Cobol.move(f1_SORTCODE, f132_CUSTOMER_SORTCODE, CS);
        // MOVE NCS-CUST-NO-VALUE TO CUSTOMER-NUMBER
        Cobol.move(f169_NCS_CUST_NO_VALUE, f133_CUSTOMER_NUMBER, CS);
        // MOVE COMM-NAME TO CUSTOMER-NAME
        f134_CUSTOMER_NAME = Cobol.moveText(f328_COMM_NAME, 60, CS);
        // MOVE COMM-ADDRESS TO CUSTOMER-ADDRESS
        f135_CUSTOMER_ADDRESS = Cobol.moveText(f329_COMM_ADDRESS, 160, CS);
        // MOVE COMM-DATE-OF-BIRTH TO CUSTOMER-DATE-OF-BIRTH
        Cobol.move(f330_COMM_DATE_OF_BIRTH, f136_CUSTOMER_DATE_OF_BIRTH, CS);
        // MOVE COMM-CREDIT-SCORE TO CUSTOMER-CREDIT-SCORE
        Cobol.move(f335_COMM_CREDIT_SCORE, f141_CUSTOMER_CREDIT_SCORE, CS);
        // MOVE COMM-CS-REVIEW-DATE TO CUSTOMER-CS-REVIEW-DATE
        Cobol.move(f336_COMM_CS_REVIEW_DATE, f142_CUSTOMER_CS_REVIEW_DATE, CS);
        // COMPUTE WS-CUST-REC-LEN = LENGTH OF OUTPUT-DATA
        BigDecimal v23 = BigDecimal.valueOf(259);
        f172_WS_CUST_REC_LEN = Cobol.binary(v23, 4, true, false, CS);
        // EXEC CICS WRITE FILE('CUSTOMER') FROM(OUTPUT-DATA) RIDFLD(CUSTOMER-KEY) LENGTH(WS-CUST-REC-LEN) KEYLENGTH(16) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) 
        pack_f128_OUTPUT_DATA();
        int resp24 = task.write("CUSTOMER".stripTrailing(), store("CUSTOMER".stripTrailing()).exists(DetCics.bytes(f131_CUSTOMER_KEY)), () -> store("CUSTOMER".stripTrailing()).store(DetCics.bytes(f128_OUTPUT_DATA, BigDecimal.valueOf(f172_WS_CUST_REC_LEN).intValue())));
        Cobol.store(f372_EIBRESP, BigDecimal.valueOf(resp24), false, CS);
        Cobol.store(f373_EIBRESP2, BigDecimal.valueOf(task.resp2()), false, CS);
        Cobol.store(f102_WS_CICS_RESP, BigDecimal.valueOf(resp24), false, CS);
        Cobol.store(f103_WS_CICS_RESP2, BigDecimal.valueOf(task.resp2()), false, CS);
        // IF WS-CICS-RESP = DFHRESP(SYSIDERR)
        if (Cobol.num(f102_WS_CICS_RESP, CS).compareTo(D53) == 0) {
            // PERFORM VARYING SYSIDERR-RETRY FROM 1 BY 1 UNTIL SYSIDERR-RETRY > 100 OR WS-CICS-RESP = DFHRESP(NORMAL) OR WS-CICS-RESP IS NOT EQUAL TO DFHRESP(SYSIDE
            Cobol.move(D1, f2_SYSIDERR_RETRY, CS);
            while (!(((Cobol.cmpNum(f2_SYSIDERR_RETRY, CS).compareTo(D100) > 0 || Cobol.num(f102_WS_CICS_RESP, CS).compareTo(D0) == 0) || !(Cobol.num(f102_WS_CICS_RESP, CS).compareTo(D53) == 0)))) {
                // EXEC CICS DELAY FOR SECONDS(3) END-EXEC
                int[] planned25 = task.planned("DELAY", "-");
                if (planned25[0] == 0) planned25 = task.delayOrInvreq(CicsTask.delayMillis(null, null, null, Long.valueOf(3), null), CicsTask.delayRange(null, null, null, Long.valueOf(3), null), "DELAY out of range");
                Cobol.store(f372_EIBRESP, BigDecimal.valueOf(planned25[0]), false, CS);
                Cobol.store(f373_EIBRESP2, BigDecimal.valueOf(planned25[1]), false, CS);
                if (planned25[0] != 0) {
                    int to = condition(DetCics.condition(planned25[0]));
                    if (to >= 0) return GOTO | to;
                }
                // EXEC CICS WRITE FILE('CUSTOMER') FROM(OUTPUT-DATA) RIDFLD(CUSTOMER-KEY) LENGTH(WS-CUST-REC-LEN) KEYLENGTH(16) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) 
                pack_f128_OUTPUT_DATA();
                int resp26 = task.write("CUSTOMER".stripTrailing(), store("CUSTOMER".stripTrailing()).exists(DetCics.bytes(f131_CUSTOMER_KEY)), () -> store("CUSTOMER".stripTrailing()).store(DetCics.bytes(f128_OUTPUT_DATA, BigDecimal.valueOf(f172_WS_CUST_REC_LEN).intValue())));
                Cobol.store(f372_EIBRESP, BigDecimal.valueOf(resp26), false, CS);
                Cobol.store(f373_EIBRESP2, BigDecimal.valueOf(task.resp2()), false, CS);
                Cobol.store(f102_WS_CICS_RESP, BigDecimal.valueOf(resp26), false, CS);
                Cobol.store(f103_WS_CICS_RESP2, BigDecimal.valueOf(task.resp2()), false, CS);
                Cobol.store(f2_SYSIDERR_RETRY, Cobol.receiverNum(f2_SYSIDERR_RETRY, CS).add(D1), false, CS);
            }
        }
        // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
        if (!(Cobol.num(f102_WS_CICS_RESP, CS).compareTo(D0) == 0)) {
            // MOVE 'N' TO COMM-SUCCESS
            Cobol.move("N", f341_COMM_SUCCESS, CS);
            // MOVE '1' TO COMM-FAIL-CODE
            Cobol.move("1", f342_COMM_FAIL_CODE, CS);
            // PERFORM DEQ-NAMED-COUNTER
            perform(9, 11);
            // PERFORM GET-ME-OUT-OF-HERE
            perform(27, 29);
        }
        // INITIALIZE CUSTOMER-CONTROL
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f308_CUSTOMER_CONTROL.storage(), f308_CUSTOMER_CONTROL.offset() + 0, 4, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f308_CUSTOMER_CONTROL.storage(), f308_CUSTOMER_CONTROL.offset() + 4, 6, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f308_CUSTOMER_CONTROL.storage(), f308_CUSTOMER_CONTROL.offset() + 10, 10, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f308_CUSTOMER_CONTROL.storage(), f308_CUSTOMER_CONTROL.offset() + 20, 10, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f308_CUSTOMER_CONTROL.storage(), f308_CUSTOMER_CONTROL.offset() + 30, 10, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f308_CUSTOMER_CONTROL.storage(), f308_CUSTOMER_CONTROL.offset() + 40, 1, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f308_CUSTOMER_CONTROL.storage(), f308_CUSTOMER_CONTROL.offset() + 41, 1, false), CS);
        // MOVE ZERO TO CUSTOMER-CONTROL-SORTCODE
        Cobol.moveFigurative(Figurative.ZEROS, f312_CUSTOMER_CONTROL_SORTCODE, CS);
        // MOVE ALL '9' TO CUSTOMER-CONTROL-NUMBER
        Cobol.moveAll("9", f313_CUSTOMER_CONTROL_NUMBER, CS);
        // EXEC CICS READ FILE('CUSTOMER') RIDFLD(CUSTOMER-CONTROL-KEY) INTO(CUSTOMER-CONTROL) UPDATE END-EXEC
        byte[] rec28 = DetCics.bytes(f311_CUSTOMER_CONTROL_KEY);
        CicsTask.FileRead<byte[]> read27 = task.readForUpdate("CUSTOMER".stripTrailing(), () -> store("CUSTOMER".stripTrailing()).find(rec28));
        if (read27.record() != null) {
            DetCics.put(f308_CUSTOMER_CONTROL, read27.record());
            heldKey.put("CUSTOMER".stripTrailing(), rec28);
        }
        Cobol.store(f372_EIBRESP, BigDecimal.valueOf(read27.resp()), false, CS);
        Cobol.store(f373_EIBRESP2, BigDecimal.valueOf(read27.resp2()), false, CS);
        if (read27.resp() != 0) {
            int to = condition(DetCics.condition(read27.resp()));
            if (to >= 0) return GOTO | to;
        }
        // ADD 1 TO NUMBER-OF-CUSTOMERS IN CUSTOMER-CONTROL-RECORD GIVING NUMBER-OF-CUSTOMERS IN CUSTOMER-CONTROL-RECORD
        BigDecimal v29 = D1.add(Cobol.num(f314_NUMBER_OF_CUSTOMERS, CS));
        Cobol.store(f314_NUMBER_OF_CUSTOMERS, v29, false, CS);
        // MOVE CUSTOMER-NUMBER OF CUSTOMER-RECORD TO LAST-CUSTOMER-NUMBER IN CUSTOMER-CONTROL-RECORD
        Cobol.move(f133_CUSTOMER_NUMBER, f315_LAST_CUSTOMER_NUMBER, CS);
        // EXEC CICS REWRITE FILE('CUSTOMER') FROM(CUSTOMER-CONTROL) END-EXEC
        int resp30 = task.rewrite("CUSTOMER".stripTrailing(), () -> store("CUSTOMER".stripTrailing()).store(DetCics.bytes(f308_CUSTOMER_CONTROL)));
        Cobol.store(f372_EIBRESP, BigDecimal.valueOf(resp30), false, CS);
        Cobol.store(f373_EIBRESP2, BigDecimal.valueOf(task.resp2()), false, CS);
        if (resp30 != 0) {
            int to = condition(DetCics.condition(resp30));
            if (to >= 0) return GOTO | to;
        }
        // MOVE CUSTOMER-SORTCODE OF OUTPUT-DATA TO STORED-SORTCODE
        f188_STORED_SORTCODE = Cobol.moveText(f132_CUSTOMER_SORTCODE, 6, CS);
        // MOVE CUSTOMER-NUMBER OF OUTPUT-DATA TO STORED-CUSTNO
        f189_STORED_CUSTNO = Cobol.moveText(f133_CUSTOMER_NUMBER, 10, CS);
        // MOVE CUSTOMER-NAME TO STORED-NAME
        f190_STORED_NAME = f134_CUSTOMER_NAME;
        // MOVE CUSTOMER-DATE-OF-BIRTH(1:2) TO STORED-DOB(1:2)
        Cobol.move(f136_CUSTOMER_DATE_OF_BIRTH.ref(1, Integer.valueOf(2)), f191_STORED_DOB.ref(1, Integer.valueOf(2)), CS);
        // MOVE '/' TO STORED-DOB(3:1)
        Cobol.move("/", f191_STORED_DOB.ref(3, Integer.valueOf(1)), CS);
        // MOVE CUSTOMER-DATE-OF-BIRTH(3:2) TO STORED-DOB(4:2)
        Cobol.move(f136_CUSTOMER_DATE_OF_BIRTH.ref(3, Integer.valueOf(2)), f191_STORED_DOB.ref(4, Integer.valueOf(2)), CS);
        // MOVE '/' TO STORED-DOB(6:1)
        Cobol.move("/", f191_STORED_DOB.ref(6, Integer.valueOf(1)), CS);
        // MOVE CUSTOMER-DATE-OF-BIRTH(5:4) TO STORED-DOB(7:4)
        Cobol.move(f136_CUSTOMER_DATE_OF_BIRTH.ref(5, Integer.valueOf(4)), f191_STORED_DOB.ref(7, Integer.valueOf(4)), CS);
        // PERFORM WRITE-PROCTRAN
        perform(21, 23);
        // PERFORM DEQ-NAMED-COUNTER
        perform(9, 11);
        // MOVE CUSTOMER-SORTCODE OF OUTPUT-DATA TO COMM-SORTCODE
        Cobol.move(f132_CUSTOMER_SORTCODE, f326_COMM_SORTCODE, CS);
        // MOVE CUSTOMER-NUMBER OF OUTPUT-DATA TO COMM-NUMBER
        Cobol.move(f133_CUSTOMER_NUMBER, f327_COMM_NUMBER, CS);
        // MOVE 'CUST' TO COMM-EYECATCHER
        Cobol.move("CUST", f324_COMM_EYECATCHER, CS);
        // MOVE 'Y' TO COMM-SUCCESS
        Cobol.move("Y", f341_COMM_SUCCESS, CS);
        // MOVE ' ' TO COMM-FAIL-CODE
        Cobol.move(" ", f342_COMM_FAIL_CODE, CS);
        return 20;
    }

    /** WCV999. */
    private int p20() {
        // EXIT
        return 21;
    }

    /** WRITE-PROCTRAN. */
    private int p21() {

        return 22;
    }

    /** WP010. */
    private int p22() {
        // PERFORM WRITE-PROCTRAN-DB2
        perform(24, 26);
        return 23;
    }

    /** WP999. */
    private int p23() {
        // EXIT
        return 24;
    }

    /** WRITE-PROCTRAN-DB2. */
    private int p24() {

        return 25;
    }

    /** WPD010. */
    private int p25() {
        // INITIALIZE HOST-PROCTRAN-ROW
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f3_HOST_PROCTRAN_ROW.storage(), f3_HOST_PROCTRAN_ROW.offset() + 0, 4, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f3_HOST_PROCTRAN_ROW.storage(), f3_HOST_PROCTRAN_ROW.offset() + 4, 6, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f3_HOST_PROCTRAN_ROW.storage(), f3_HOST_PROCTRAN_ROW.offset() + 10, 8, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f3_HOST_PROCTRAN_ROW.storage(), f3_HOST_PROCTRAN_ROW.offset() + 18, 10, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f3_HOST_PROCTRAN_ROW.storage(), f3_HOST_PROCTRAN_ROW.offset() + 28, 6, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f3_HOST_PROCTRAN_ROW.storage(), f3_HOST_PROCTRAN_ROW.offset() + 34, 12, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f3_HOST_PROCTRAN_ROW.storage(), f3_HOST_PROCTRAN_ROW.offset() + 46, 3, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f3_HOST_PROCTRAN_ROW.storage(), f3_HOST_PROCTRAN_ROW.offset() + 49, 40, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f3_HOST_PROCTRAN_ROW.storage(), f3_HOST_PROCTRAN_ROW.offset() + 89, 12, 2, true), CS);
        // INITIALIZE WS-EIBTASKN12
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f192_WS_EIBTASKN12.storage(), f192_WS_EIBTASKN12.offset() + 0, 12, 0, false, false, false), CS);
        // MOVE 'PRTR' TO HV-PROCTRAN-EYECATCHER
        Cobol.move("PRTR", f4_HV_PROCTRAN_EYECATCHER, CS);
        // MOVE SORTCODE TO HV-PROCTRAN-SORT-CODE
        Cobol.move(f1_SORTCODE, f5_HV_PROCTRAN_SORT_CODE, CS);
        // MOVE ZEROS TO HV-PROCTRAN-ACC-NUMBER
        Cobol.moveFigurative(Figurative.ZEROS, f6_HV_PROCTRAN_ACC_NUMBER, CS);
        // MOVE EIBTASKN TO WS-EIBTASKN12
        Cobol.move(f347_EIBTASKN, f192_WS_EIBTASKN12, CS);
        // MOVE WS-EIBTASKN12 TO HV-PROCTRAN-REF
        Cobol.move(f192_WS_EIBTASKN12, f9_HV_PROCTRAN_REF, CS);
        // EXEC CICS ASKTIME ABSTIME(WS-U-TIME) END-EXEC
        Cobol.store(f174_WS_U_TIME, BigDecimal.valueOf(task.asktime()), false, CS);
        // EXEC CICS FORMATTIME ABSTIME(WS-U-TIME) DDMMYYYY(WS-ORIG-DATE) TIME(HV-PROCTRAN-TIME) DATESEP('.') END-EXEC
        Cobol.move(CicsTask.formatDate(Cobol.num(f174_WS_U_TIME, CS).longValue(), "DDMMYYYY", "."), f175_WS_ORIG_DATE, CS);
        Cobol.move(CicsTask.formatTime(Cobol.num(f174_WS_U_TIME, CS).longValue(), ""), f8_HV_PROCTRAN_TIME, CS);
        // MOVE WS-ORIG-DATE TO WS-ORIG-DATE-GRP-X
        pack_f182_WS_ORIG_DATE_GRP_X();
        Cobol.move(f175_WS_ORIG_DATE, f182_WS_ORIG_DATE_GRP_X, CS);
        unpack_f182_WS_ORIG_DATE_GRP_X();
        // MOVE WS-ORIG-DATE-GRP-X TO HV-PROCTRAN-DATE
        pack_f182_WS_ORIG_DATE_GRP_X();
        Cobol.move(f182_WS_ORIG_DATE_GRP_X, f7_HV_PROCTRAN_DATE, CS);
        // MOVE STORED-SORTCODE TO HV-PROCTRAN-DESC(1:6)
        Cobol.move(f188_STORED_SORTCODE, f11_HV_PROCTRAN_DESC.ref(1, Integer.valueOf(6)), CS);
        // MOVE STORED-CUSTNO TO HV-PROCTRAN-DESC(7:10)
        Cobol.move(f189_STORED_CUSTNO, f11_HV_PROCTRAN_DESC.ref(7, Integer.valueOf(10)), CS);
        // MOVE STORED-NAME TO HV-PROCTRAN-DESC(17:14)
        Cobol.move(f190_STORED_NAME, f11_HV_PROCTRAN_DESC.ref(17, Integer.valueOf(14)), CS);
        // MOVE STORED-DOB TO HV-PROCTRAN-DESC(31:10)
        Cobol.move(f191_STORED_DOB, f11_HV_PROCTRAN_DESC.ref(31, Integer.valueOf(10)), CS);
        // MOVE 'OCC' TO HV-PROCTRAN-TYPE
        Cobol.move("OCC", f10_HV_PROCTRAN_TYPE, CS);
        // MOVE ZEROS TO HV-PROCTRAN-AMOUNT
        Cobol.moveFigurative(Figurative.ZEROS, f12_HV_PROCTRAN_AMOUNT, CS);
        // EXEC SQL INSERT INTO PROCTRAN ( PROCTRAN_EYECATCHER, PROCTRAN_SORTCODE, PROCTRAN_NUMBER, PROCTRAN_DATE, PROCTRAN_TIME, PROCTRAN_REF, PROCTRAN_TYPE, PR
        pack_f13_SQLCA();
        java.util.Map<String, Object> sqlParams31 = new java.util.HashMap<>();
        sqlParams31.put("hvProctranEyecatcher", DetSql.charIn(f4_HV_PROCTRAN_EYECATCHER, CS));
        sqlParams31.put("hvProctranSortCode", DetSql.charIn(f5_HV_PROCTRAN_SORT_CODE, CS));
        sqlParams31.put("hvProctranAccNumber", DetSql.charIn(f6_HV_PROCTRAN_ACC_NUMBER, CS));
        sqlParams31.put("hvProctranDate", DetSql.charIn(f7_HV_PROCTRAN_DATE, CS));
        sqlParams31.put("hvProctranTime", DetSql.charIn(f8_HV_PROCTRAN_TIME, CS));
        sqlParams31.put("hvProctranRef", DetSql.charIn(f9_HV_PROCTRAN_REF, CS));
        sqlParams31.put("hvProctranType", DetSql.charIn(f10_HV_PROCTRAN_TYPE, CS));
        sqlParams31.put("hvProctranDesc", DetSql.charIn(f11_HV_PROCTRAN_DESC, CS));
        sqlParams31.put("hvProctranAmount", DetSql.numIn(f12_HV_PROCTRAN_AMOUNT, CS));
        DetSql.update(f13_SQLCA, "CRECUST:1168", () -> proctranRepository.insertL1168Crecust(sqlParams31), false, CS);
        unpack_f13_SQLCA();
        // IF SQLCODE NOT = 0
        if (!(f16_SQLCODE == 0L)) {
            // MOVE SQLCODE TO SQLCODE-DISPLAY
            Cobol.move(BigDecimal.valueOf(f16_SQLCODE), f162_SQLCODE_DISPLAY, CS);
            // INITIALIZE ABNDINFO-REC
            Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f112_ABNDINFO_REC.storage(), f112_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f112_ABNDINFO_REC.storage(), f112_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f112_ABNDINFO_REC.storage(), f112_ABNDINFO_REC.offset() + 12, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f112_ABNDINFO_REC.storage(), f112_ABNDINFO_REC.offset() + 20, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f112_ABNDINFO_REC.storage(), f112_ABNDINFO_REC.offset() + 24, 10, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f112_ABNDINFO_REC.storage(), f112_ABNDINFO_REC.offset() + 34, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f112_ABNDINFO_REC.storage(), f112_ABNDINFO_REC.offset() + 42, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f112_ABNDINFO_REC.storage(), f112_ABNDINFO_REC.offset() + 46, 8, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f112_ABNDINFO_REC.storage(), f112_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f112_ABNDINFO_REC.storage(), f112_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f112_ABNDINFO_REC.storage(), f112_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f112_ABNDINFO_REC.storage(), f112_ABNDINFO_REC.offset() + 81, 600, false), CS);
            // MOVE EIBRESP TO ABND-RESPCODE
            Cobol.move(f372_EIBRESP, f122_ABND_RESPCODE, CS);
            // MOVE EIBRESP2 TO ABND-RESP2CODE
            Cobol.move(f373_EIBRESP2, f123_ABND_RESP2CODE, CS);
            // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
            DetCics.putText(f116_ABND_APPLID, task.assignApplid(), CS);
            // MOVE EIBTASKN TO ABND-TASKNO-KEY
            Cobol.move(f347_EIBTASKN, f115_ABND_TASKNO_KEY, CS);
            // MOVE EIBTRNID TO ABND-TRANID
            Cobol.move(f346_EIBTRNID, f117_ABND_TRANID, CS);
            // PERFORM POPULATE-TIME-DATE2
            perform(36, 38);
            // MOVE WS-ORIG-DATE TO ABND-DATE
            Cobol.move(f175_WS_ORIG_DATE, f118_ABND_DATE, CS);
            // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
            Cobol.string(f119_ABND_TIME, null, CS, Cobol.StringPart.size(f108_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f109_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f109_WS_TIME_NOW_GRP_MM));
            // MOVE WS-U-TIME TO ABND-UTIME-KEY
            Cobol.move(f174_WS_U_TIME, f114_ABND_UTIME_KEY, CS);
            // MOVE 'HWPT' TO ABND-CODE
            Cobol.move("HWPT", f120_ABND_CODE, CS);
            // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
            DetCics.putText(f121_ABND_PROGRAM, "CRECUST ", CS);
            // MOVE SQLCODE-DISPLAY TO ABND-SQLCODE
            Cobol.move(f162_SQLCODE_DISPLAY, f124_ABND_SQLCODE, CS);
            // STRING 'WPD010 - Unable to write to PROCTRAN DB2 ' DELIMITED BY SIZE, 'datastore with the following data:' DELIMITED BY SIZE, HOST-PROCTRAN-ROW DELIMI
            Cobol.string(f125_ABND_FREEFORM, null, CS, Cobol.StringPart.size("WPD010  - Unable to write to PROCTRAN DB2 ", CS), Cobol.StringPart.size("datastore with the following data:", CS), Cobol.StringPart.size(f3_HOST_PROCTRAN_ROW), Cobol.StringPart.size(" EIBRESP=", CS), Cobol.StringPart.size(f122_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f123_ABND_RESP2CODE));
            // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
            Storage cw34 = Cobol.commarea(f112_ABNDINFO_REC, 681);
            AbndprocDfhcommarea ca33 = out_AbndprocDfhcommarea(Cobol.commarea(f112_ABNDINFO_REC, 681), 0);
            String lr32 = task.link(f111_WS_ABEND_PGM.strip(), ca33, 681, cw34.bytes);
            if ("NORMAL".equals(lr32)) {
                if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca33, cw34, 0); }
                Cobol.commareaBack(cw34, f112_ABNDINFO_REC);
            }
            String exit35 = task.abendExit();
            if (exit35 != null) return GOTO | paragraph(exit35);
            if (task.ended()) throw abended();
            Cobol.store(f372_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr32)), false, CS);
            Cobol.store(f373_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
            if (DetCics.resp(lr32) != 0) {
                int to = condition(DetCics.condition(DetCics.resp(lr32)));
                if (to >= 0) return GOTO | to;
            }
            // DISPLAY 'In CRECUST(WPD010) ' 'UNABLE TO WRITE TO PROCTRAN DB2 DATASTORE' ' SQLCODE=' SQLCODE-DISPLAY 'WITH THE FOLLOWING DATA:' HOST-PROCTRAN-ROW
            Sysout.display("In CRECUST(WPD010) ", "UNABLE TO WRITE TO PROCTRAN DB2 DATASTORE", " SQLCODE=", Cobol.displayText(f162_SQLCODE_DISPLAY, CS), "WITH THE FOLLOWING DATA:", Cobol.displayText(f3_HOST_PROCTRAN_ROW, CS));
            // PERFORM DEQ-NAMED-COUNTER
            perform(9, 11);
            // EXEC CICS ABEND ABCODE ('HWPT') END-EXEC
            String exit36 = task.abend("HWPT".strip());
            if (exit36 == null) throw abended();
            if (true) return GOTO | paragraph(exit36);
        }
        return 26;
    }

    /** WPD999. */
    private int p26() {
        // EXIT
        return 27;
    }

    /** GET-ME-OUT-OF-HERE. */
    private int p27() {

        return 28;
    }

    /** GMOFH010. */
    private int p28() {
        // EXEC CICS RETURN END-EXEC
        caBack.run();
        task.returnTransid(null, null);
        if (true) throw new Goback();
        return 29;
    }

    /** GMOFH999. */
    private int p29() {
        // EXIT
        return 30;
    }

    /** GET-LAST-CUSTOMER-VSAM. */
    private int p30() {

        return 31;
    }

    /** GLCV010. */
    private int p31() {
        // INITIALIZE CUSTOMER-CONTROL
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f308_CUSTOMER_CONTROL.storage(), f308_CUSTOMER_CONTROL.offset() + 0, 4, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f308_CUSTOMER_CONTROL.storage(), f308_CUSTOMER_CONTROL.offset() + 4, 6, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f308_CUSTOMER_CONTROL.storage(), f308_CUSTOMER_CONTROL.offset() + 10, 10, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f308_CUSTOMER_CONTROL.storage(), f308_CUSTOMER_CONTROL.offset() + 20, 10, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f308_CUSTOMER_CONTROL.storage(), f308_CUSTOMER_CONTROL.offset() + 30, 10, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f308_CUSTOMER_CONTROL.storage(), f308_CUSTOMER_CONTROL.offset() + 40, 1, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f308_CUSTOMER_CONTROL.storage(), f308_CUSTOMER_CONTROL.offset() + 41, 1, false), CS);
        // MOVE ZERO TO CUSTOMER-CONTROL-SORTCODE
        Cobol.moveFigurative(Figurative.ZEROS, f312_CUSTOMER_CONTROL_SORTCODE, CS);
        // MOVE ALL '9' TO CUSTOMER-CONTROL-NUMBER
        Cobol.moveAll("9", f313_CUSTOMER_CONTROL_NUMBER, CS);
        // EXEC CICS READ FILE('CUSTOMER') RIDFLD(CUSTOMER-CONTROL-KEY) UPDATE INTO(CUSTOMER-CONTROL) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
        byte[] rec38 = DetCics.bytes(f311_CUSTOMER_CONTROL_KEY);
        CicsTask.FileRead<byte[]> read37 = task.readForUpdate("CUSTOMER".stripTrailing(), () -> store("CUSTOMER".stripTrailing()).find(rec38));
        if (read37.record() != null) {
            DetCics.put(f308_CUSTOMER_CONTROL, read37.record());
            heldKey.put("CUSTOMER".stripTrailing(), rec38);
        }
        Cobol.store(f372_EIBRESP, BigDecimal.valueOf(read37.resp()), false, CS);
        Cobol.store(f373_EIBRESP2, BigDecimal.valueOf(read37.resp2()), false, CS);
        Cobol.store(f102_WS_CICS_RESP, BigDecimal.valueOf(read37.resp()), false, CS);
        Cobol.store(f103_WS_CICS_RESP2, BigDecimal.valueOf(read37.resp2()), false, CS);
        // IF WS-CICS-RESP = DFHRESP(SYSIDERR)
        if (Cobol.num(f102_WS_CICS_RESP, CS).compareTo(D53) == 0) {
            // PERFORM VARYING SYSIDERR-RETRY FROM 1 BY 1 UNTIL SYSIDERR-RETRY > 100 OR WS-CICS-RESP = DFHRESP(NORMAL) OR WS-CICS-RESP IS NOT EQUAL TO DFHRESP(SYSIDE
            Cobol.move(D1, f2_SYSIDERR_RETRY, CS);
            while (!(((Cobol.cmpNum(f2_SYSIDERR_RETRY, CS).compareTo(D100) > 0 || Cobol.num(f102_WS_CICS_RESP, CS).compareTo(D0) == 0) || !(Cobol.num(f102_WS_CICS_RESP, CS).compareTo(D53) == 0)))) {
                // EXEC CICS DELAY FOR SECONDS(3) END-EXEC
                int[] planned39 = task.planned("DELAY", "-");
                if (planned39[0] == 0) planned39 = task.delayOrInvreq(CicsTask.delayMillis(null, null, null, Long.valueOf(3), null), CicsTask.delayRange(null, null, null, Long.valueOf(3), null), "DELAY out of range");
                Cobol.store(f372_EIBRESP, BigDecimal.valueOf(planned39[0]), false, CS);
                Cobol.store(f373_EIBRESP2, BigDecimal.valueOf(planned39[1]), false, CS);
                if (planned39[0] != 0) {
                    int to = condition(DetCics.condition(planned39[0]));
                    if (to >= 0) return GOTO | to;
                }
                // EXEC CICS READ FILE('CUSTOMER') RIDFLD(CUSTOMER-CONTROL-KEY) UPDATE INTO(CUSTOMER-CONTROL) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
                byte[] rec41 = DetCics.bytes(f311_CUSTOMER_CONTROL_KEY);
                CicsTask.FileRead<byte[]> read40 = task.readForUpdate("CUSTOMER".stripTrailing(), () -> store("CUSTOMER".stripTrailing()).find(rec41));
                if (read40.record() != null) {
                    DetCics.put(f308_CUSTOMER_CONTROL, read40.record());
                    heldKey.put("CUSTOMER".stripTrailing(), rec41);
                }
                Cobol.store(f372_EIBRESP, BigDecimal.valueOf(read40.resp()), false, CS);
                Cobol.store(f373_EIBRESP2, BigDecimal.valueOf(read40.resp2()), false, CS);
                Cobol.store(f102_WS_CICS_RESP, BigDecimal.valueOf(read40.resp()), false, CS);
                Cobol.store(f103_WS_CICS_RESP2, BigDecimal.valueOf(read40.resp2()), false, CS);
                Cobol.store(f2_SYSIDERR_RETRY, Cobol.receiverNum(f2_SYSIDERR_RETRY, CS).add(D1), false, CS);
            }
        } else {
            // ELSE IF WS-CICS-RESP IS NOT = DFHRESP(NORMAL)
            if (!(Cobol.num(f102_WS_CICS_RESP, CS).compareTo(D0) == 0)) {
                // MOVE 'N' TO COMM-SUCCESS
                Cobol.move("N", f341_COMM_SUCCESS, CS);
                // MOVE '4' TO COMM-FAIL-CODE
                Cobol.move("4", f342_COMM_FAIL_CODE, CS);
                // PERFORM DEQ-NAMED-COUNTER
                perform(9, 11);
                // PERFORM GET-ME-OUT-OF-HERE
                perform(27, 29);
            }
        }
        // ADD 1 TO LAST-CUSTOMER-NUMBER IN CUSTOMER-CONTROL GIVING LAST-CUSTOMER-NUMBER IN CUSTOMER-CONTROL
        BigDecimal v42 = D1.add(Cobol.num(f315_LAST_CUSTOMER_NUMBER, CS));
        Cobol.store(f315_LAST_CUSTOMER_NUMBER, v42, false, CS);
        // EXEC CICS REWRITE FILE('CUSTOMER') FROM(CUSTOMER-CONTROL) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
        int resp43 = task.rewrite("CUSTOMER".stripTrailing(), () -> store("CUSTOMER".stripTrailing()).store(DetCics.bytes(f308_CUSTOMER_CONTROL)));
        Cobol.store(f372_EIBRESP, BigDecimal.valueOf(resp43), false, CS);
        Cobol.store(f373_EIBRESP2, BigDecimal.valueOf(task.resp2()), false, CS);
        Cobol.store(f102_WS_CICS_RESP, BigDecimal.valueOf(resp43), false, CS);
        Cobol.store(f103_WS_CICS_RESP2, BigDecimal.valueOf(task.resp2()), false, CS);
        // IF WS-CICS-RESP = DFHRESP(SYSIDERR)
        if (Cobol.num(f102_WS_CICS_RESP, CS).compareTo(D53) == 0) {
            // PERFORM VARYING SYSIDERR-RETRY FROM 1 BY 1 UNTIL SYSIDERR-RETRY > 100 OR WS-CICS-RESP = DFHRESP(NORMAL) OR WS-CICS-RESP IS NOT EQUAL TO DFHRESP(SYSIDE
            Cobol.move(D1, f2_SYSIDERR_RETRY, CS);
            while (!(((Cobol.cmpNum(f2_SYSIDERR_RETRY, CS).compareTo(D100) > 0 || Cobol.num(f102_WS_CICS_RESP, CS).compareTo(D0) == 0) || !(Cobol.num(f102_WS_CICS_RESP, CS).compareTo(D53) == 0)))) {
                // EXEC CICS DELAY FOR SECONDS(3) END-EXEC
                int[] planned44 = task.planned("DELAY", "-");
                if (planned44[0] == 0) planned44 = task.delayOrInvreq(CicsTask.delayMillis(null, null, null, Long.valueOf(3), null), CicsTask.delayRange(null, null, null, Long.valueOf(3), null), "DELAY out of range");
                Cobol.store(f372_EIBRESP, BigDecimal.valueOf(planned44[0]), false, CS);
                Cobol.store(f373_EIBRESP2, BigDecimal.valueOf(planned44[1]), false, CS);
                if (planned44[0] != 0) {
                    int to = condition(DetCics.condition(planned44[0]));
                    if (to >= 0) return GOTO | to;
                }
                // EXEC CICS REWRITE FILE('CUSTOMER') FROM(CUSTOMER-CONTROL) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
                int resp45 = task.rewrite("CUSTOMER".stripTrailing(), () -> store("CUSTOMER".stripTrailing()).store(DetCics.bytes(f308_CUSTOMER_CONTROL)));
                Cobol.store(f372_EIBRESP, BigDecimal.valueOf(resp45), false, CS);
                Cobol.store(f373_EIBRESP2, BigDecimal.valueOf(task.resp2()), false, CS);
                Cobol.store(f102_WS_CICS_RESP, BigDecimal.valueOf(resp45), false, CS);
                Cobol.store(f103_WS_CICS_RESP2, BigDecimal.valueOf(task.resp2()), false, CS);
                Cobol.store(f2_SYSIDERR_RETRY, Cobol.receiverNum(f2_SYSIDERR_RETRY, CS).add(D1), false, CS);
            }
        } else {
            // ELSE IF WS-CICS-RESP IS NOT EQUAL TO DFHRESP(NORMAL)
            if (!(Cobol.num(f102_WS_CICS_RESP, CS).compareTo(D0) == 0)) {
                // MOVE 'N' TO COMM-SUCCESS
                Cobol.move("N", f341_COMM_SUCCESS, CS);
                // MOVE '4' TO COMM-FAIL-CODE
                Cobol.move("4", f342_COMM_FAIL_CODE, CS);
                // PERFORM DEQ-NAMED-COUNTER
                perform(9, 11);
                // PERFORM GET-ME-OUT-OF-HERE
                perform(27, 29);
            }
        }
        // MOVE LAST-CUSTOMER-NUMBER OF CUSTOMER-CONTROL TO COMM-NUMBER CUSTOMER-NUMBER REQUIRED-CUST-NUMBER2 NCS-CUST-NO-VALUE
        Cobol.move(f315_LAST_CUSTOMER_NUMBER, f327_COMM_NUMBER, CS);
        Cobol.move(f315_LAST_CUSTOMER_NUMBER, f133_CUSTOMER_NUMBER, CS);
        Cobol.move(f315_LAST_CUSTOMER_NUMBER, f196_REQUIRED_CUST_NUMBER2, CS);
        Cobol.move(f315_LAST_CUSTOMER_NUMBER, f169_NCS_CUST_NO_VALUE, CS);
        return 32;
    }

    /** GLCV999. */
    private int p32() {
        // EXIT
        return 33;
    }

    /** DATE-OF-BIRTH-CHECK. */
    private int p33() {

        return 34;
    }

    /** DOBC010. */
    private int p34() {
        // IF COMM-BIRTH-YEAR < 1601
        if (Cobol.cmpNum(f334_COMM_BIRTH_YEAR, CS).compareTo(D1601) < 0) {
            // MOVE 'Y' TO WS-DATE-OF-BIRTH-ERROR
            f267_WS_DATE_OF_BIRTH_ERROR = "Y";
            // MOVE 'O' TO COMM-FAIL-CODE
            Cobol.move("O", f342_COMM_FAIL_CODE, CS);
            // GO TO DOBC999
            if (true) return GOTO | 35;
        }
        // MOVE COMM-BIRTH-YEAR TO CEEDAYS-YEAR
        Cobol.move(f334_COMM_BIRTH_YEAR, f274_CEEDAYS_YEAR, CS);
        // MOVE COMM-BIRTH-MONTH TO CEEDAYS-MONTH
        Cobol.move(f333_COMM_BIRTH_MONTH, f275_CEEDAYS_MONTH, CS);
        // MOVE COMM-BIRTH-DAY TO CEEDAYS-DAY
        Cobol.move(f332_COMM_BIRTH_DAY, f276_CEEDAYS_DAY, CS);
        // CALL "CEEDAYS" USING DATE-OF-BIRTH-FOR-CEEDAYS DATE-OF-BIRTH-FORMAT, WS-DATE-OF-BIRTH-LILLIAN, FC
        pack_f272_DATE_OF_BIRTH_FOR_CEEDAYS();
        pack_f269_DATE_OF_BIRTH_FORMAT();
        pack_f277_FC();
        com.gitgalaxy.modernized.cobolrt.le.Ceedays.call(f272_DATE_OF_BIRTH_FOR_CEEDAYS, f269_DATE_OF_BIRTH_FORMAT, f268_WS_DATE_OF_BIRTH_LILLIAN, f277_FC);
        unpack_f272_DATE_OF_BIRTH_FOR_CEEDAYS();
        unpack_f269_DATE_OF_BIRTH_FORMAT();
        unpack_f277_FC();
        // IF NOT CEE000 OF FC THEN
        if (!(isCee000())) {
            // MOVE 'Y' TO WS-DATE-OF-BIRTH-ERROR
            f267_WS_DATE_OF_BIRTH_ERROR = "Y";
            // MOVE 'Z' TO COMM-FAIL-CODE
            Cobol.move("Z", f342_COMM_FAIL_CODE, CS);
            // DISPLAY 'CEEDAYS failed, FORMAT LENGTH 10 with msg ' MSG-NO OF FC ' for date YYYYMMDD' DATE-OF-BIRTH-FOR-CEEDAYS
            pack_f272_DATE_OF_BIRTH_FOR_CEEDAYS();
            Sysout.display("CEEDAYS failed, FORMAT LENGTH 10 with msg ", Cobol.displayText(f281_MSG_NO, CS), " for date YYYYMMDD", Cobol.displayText(f272_DATE_OF_BIRTH_FOR_CEEDAYS, CS));
            unpack_f272_DATE_OF_BIRTH_FOR_CEEDAYS();
            // GO TO DOBC999
            if (true) return GOTO | 35;
        }
        // CALL "CEELOCT" USING WS-TODAY-LILLIAN, WS-TODAY-SECONDS, WS-TODAY-GREGORIAN, FC
        pack_f277_FC();
        int[] plan46 = task.planned("CALL-CEELOCT", "-");
        if (plan46[0] != 0) { com.gitgalaxy.modernized.cobolrt.le.Ceeloct.fail(f277_FC, plan46[0]); }
        else { com.gitgalaxy.modernized.cobolrt.le.Ceeloct.call(DetCics.currentDate(task.now()), f288_WS_TODAY_LILLIAN, f289_WS_TODAY_SECONDS, f290_WS_TODAY_GREGORIAN, f277_FC, CS); }
        unpack_f277_FC();
        // IF NOT CEE000 OF FC THEN
        if (!(isCee000())) {
            // MOVE 'Y' TO WS-DATE-OF-BIRTH-ERROR
            f267_WS_DATE_OF_BIRTH_ERROR = "Y";
            // DISPLAY 'CEEDLOCT failed with msg ' MSG-NO OF FC
            Sysout.display("CEEDLOCT failed with msg ", Cobol.displayText(f281_MSG_NO, CS));
            // GO TO DOBC999
            if (true) return GOTO | 35;
        }
        // SUBTRACT COMM-BIRTH-YEAR FROM WS-TODAY-G-YEAR GIVING WS-CUSTOMER-AGE
        BigDecimal v47 = Cobol.num(f291_WS_TODAY_G_YEAR, CS).subtract(Cobol.num(f334_COMM_BIRTH_YEAR, CS));
        f307_WS_CUSTOMER_AGE = Cobol.zoned(v47, 4, 0, true, false, CS);
        // IF WS-CUSTOMER-AGE > 150
        if (f307_WS_CUSTOMER_AGE.compareTo(D150) > 0) {
            // MOVE 'Y' TO WS-DATE-OF-BIRTH-ERROR
            f267_WS_DATE_OF_BIRTH_ERROR = "Y";
            // MOVE 'O' TO COMM-FAIL-CODE
            Cobol.move("O", f342_COMM_FAIL_CODE, CS);
            // GO TO DOBC999
            if (true) return GOTO | 35;
        }
        // IF WS-TODAY-LILLIAN < WS-DATE-OF-BIRTH-LILLIAN
        if (Cobol.num(f288_WS_TODAY_LILLIAN, CS).compareTo(Cobol.num(f268_WS_DATE_OF_BIRTH_LILLIAN, CS)) < 0) {
            // MOVE 'Y' TO WS-DATE-OF-BIRTH-ERROR
            f267_WS_DATE_OF_BIRTH_ERROR = "Y";
            // MOVE 'Y' TO COMM-FAIL-CODE
            Cobol.move("Y", f342_COMM_FAIL_CODE, CS);
        }
        return 35;
    }

    /** DOBC999. */
    private int p35() {
        // EXIT
        return 36;
    }

    /** POPULATE-TIME-DATE2. */
    private int p36() {

        return 37;
    }

    /** PTD2010. */
    private int p37() {
        // EXEC CICS ASKTIME ABSTIME(WS-U-TIME) END-EXEC
        Cobol.store(f174_WS_U_TIME, BigDecimal.valueOf(task.asktime()), false, CS);
        // EXEC CICS FORMATTIME ABSTIME(WS-U-TIME) DDMMYYYY(WS-ORIG-DATE) TIME(WS-TIME-NOW) DATESEP END-EXEC
        Cobol.move(CicsTask.formatDate(Cobol.num(f174_WS_U_TIME, CS).longValue(), "DDMMYYYY", "/"), f175_WS_ORIG_DATE, CS);
        Cobol.move(CicsTask.formatTime(Cobol.num(f174_WS_U_TIME, CS).longValue(), ""), f106_WS_TIME_NOW, CS);
        return 38;
    }

    /** PTD2999. */
    private int p38() {
        // EXIT
        return 39;
    }

    /** 88 CEE000 of CONDITION-TOKEN-VALUE. */
    private boolean isCee000() { return Cobol.compare(f278_CONDITION_TOKEN_VALUE, Cobol.hex("\000\000\000\000\000\000\000\000", CS), CS) == 0; }

}
