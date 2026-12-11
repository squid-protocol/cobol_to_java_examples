// gitgalaxy-det-port: COBOL CREACC (CREACC.cbl), translated by rule, statement for statement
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
import com.gitgalaxy.modernized.repository.db2.ControlRepository;
import com.gitgalaxy.modernized.repository.db2.ProctranRepository;
import java.math.BigDecimal;
import java.nio.charset.Charset;
import java.util.Base64;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * CREACC: a deterministic port (gitgalaxy/tools/cobol_to_java/det). Storage is the program's own bytes;
 * each statement is the runtime's (cobolrt) rule for it; untranslated statements throw Hole.
 * Statements: 292, translated 292, holes 0.
 */
@Service
public class CreaccService extends DetProgram implements CreaccServicePort {

    private static final Charset CS = Cobol.recordCharset(CobolRecords.charset());
    public static final String COBOLRT_VERSION = "0.1.0";
    public static final CobolProfile PROFILE = new CobolProfile(CobolProfile.TruncMode.STD, CobolProfile.NumprocMode.NOPFD, CobolProfile.ArithMode.COMPAT, false, false, false, "IBM037", CobolProfile.ZonedataMode.PFD);
    private static final BigDecimal D0 = new BigDecimal("0");
    private static final BigDecimal D9 = new BigDecimal("9");
    private static final BigDecimal D1 = new BigDecimal("1");
    private static final BigDecimal D20 = new BigDecimal("20");
    private static final BigDecimal D3 = new BigDecimal("3");
    private static final BigDecimal D5 = new BigDecimal("5");
    private static final BigDecimal D7 = new BigDecimal("7");
    private static final BigDecimal D8 = new BigDecimal("8");
    private static final BigDecimal D10 = new BigDecimal("10");
    private static final BigDecimal D12 = new BigDecimal("12");
    private static final BigDecimal D4 = new BigDecimal("4");
    private static final BigDecimal D6 = new BigDecimal("6");
    private static final BigDecimal D11 = new BigDecimal("11");
    private static final BigDecimal D2 = new BigDecimal("2");
    private static final BigDecimal D100 = new BigDecimal("100");
    private static final BigDecimal D400 = new BigDecimal("400");
    private final Cobol.Dc DC_30 = new Cobol.Dc("30");
    private final Cobol.Dc DC_28 = new Cobol.Dc("28");

    private static final byte[] IMAGE_s_SORTCODE = Base64.getDecoder().decode(String.join("",
            "OTg3NjU0"));
    private static final byte[] IMAGE_s_HOST_ACCOUNT_ROW = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgAAAADCAgICAgICAgICAAAAAAICAgICAgICAgICAgICAgICAgICAAAAAAAAAMAAAAAAAADA=="));
    private static final byte[] IMAGE_s_SQLCODE_DISPLAY = Base64.getDecoder().decode(String.join("",
            "KzAwMDAwMDAw"));
    private static final byte[] IMAGE_s_HOST_PROCTRAN_ROW = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAAAAAAAAAM"));
    private static final byte[] IMAGE_s_HOST_CONTROL_ROW = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAAAAAAICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_SQLCA = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAAAAAAAAAAAAAAICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAICAgICAgICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_PROCTRAN_AREA = Base64.getDecoder().decode(String.join("",
            "ICAgIDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgMDAwMDAwMDAwMDAw"));
    private static final byte[] IMAGE_s_WS_CICS_WORK_AREA = Base64.getDecoder().decode(String.join("",
            "AAAAAAAAAAArMDAwMDAwMDA="));
    private static final byte[] IMAGE_s_OUTPUT_DATA = Base64.getDecoder().decode(String.join("",
            "ICAgIDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMCAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDA="));
    private static final byte[] IMAGE_s_OUTPUTC_DATA = Base64.getDecoder().decode(String.join("",
            "ICAgIDAwMDAwMDAwMDAwMDAwMDAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMA=="));
    private static final byte[] IMAGE_s_RETURN_DATA = Base64.getDecoder().decode(String.join("",
            "ICAgIDAwMDAwMDAwMDAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgMDAwMDAwMDA="));
    private static final byte[] IMAGE_s_CUSTOMER_KY = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDAwMDAwMDAwMA=="));
    private static final byte[] IMAGE_s_ACCOUNT_KY = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDAwMDAwMDA="));
    private static final byte[] IMAGE_s_NCS_ACC_NO_STUFF = Base64.getDecoder().decode(String.join("",
            "Q0JTQUFDQ1QgICAgICAgIAAAAAAAAAAAAAAAAAAAAAAwMA=="));
    private static final byte[] IMAGE_s_WS_U_TIME = Base64.getDecoder().decode(String.join("",
            "AAAAAAAAAAw="));
    private static final byte[] IMAGE_s_WS_ORIG_DATE = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_LEAP_YEAR = Base64.getDecoder().decode(String.join("",
            "AAAAAA=="));
    private static final byte[] IMAGE_s_WS_ORIG_DATE_GRP_X = Base64.getDecoder().decode(String.join("",
            "ICAuICAuICAgIA=="));
    private static final byte[] IMAGE_s_WS_STDT_X = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICA="));
    private static final byte[] IMAGE_s_WS_FUTURE_DATE = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDA="));
    private static final byte[] IMAGE_s_WS_FUTURE_CONV = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDA="));
    private static final byte[] IMAGE_s_NCS_ACC_NO_DISP = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDAwMDAwMDAwMA=="));
    private static final byte[] IMAGE_s_STORED_LST_STMT = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICA="));
    private static final byte[] IMAGE_s_STORED_NXT_STMT = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICA="));
    private static final byte[] IMAGE_s_WS_EIBTASKN12 = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDAwMDAw"));
    private static final byte[] IMAGE_s_ACCOUNT_KY3 = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDAwMDAwMDA="));
    private static final byte[] IMAGE_s_INQCUST_COMMAREA = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgIDAwMDAwMDAwMDAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMCAgAAAAAAAAAAA="));
    private static final byte[] IMAGE_s_INQACCCU_COMMAREA = Base64.getDecoder().decode(String.join("",
            "AAAAADAwMDAwMDAwMDAgICAAAAAAAAAAACAgICAgICAgICAgICAgICAgICAgMDAwMDAwMDAgICAgICAgIDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwICAgICAgICAgICAgICAgICAgICAwMDAwMDAwMCAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAgICAgICAgICAgICAgICAgICAgIDAwMDAwMDAwICAgICAgICAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAw",
            "MDAwMDAwMDAwMDAwMDAwMDAwMCAgICAgICAgICAgICAgICAgICAgMDAwMDAwMDAgICAgICAgIDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwICAgICAgICAgICAgICAgICAgICAwMDAwMDAwMCAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAgICAgICAgICAgICAgICAgICAgIDAwMDAwMDAwICAgICAgICAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAw",
            "MDAwMDAwMDAwMDAwMCAgICAgICAgICAgICAgICAgICAgMDAwMDAwMDAgICAgICAgIDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwICAgICAgICAgICAgICAgICAgICAwMDAwMDAwMCAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAgICAgICAgICAgICAgICAgICAgIDAwMDAwMDAwICAgICAgICAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAw",
            "MDAwMDAwMCAgICAgICAgICAgICAgICAgICAgMDAwMDAwMDAgICAgICAgIDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwICAgICAgICAgICAgICAgICAgICAwMDAwMDAwMCAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAgICAgICAgICAgICAgICAgICAgIDAwMDAwMDAwICAgICAgICAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAw",
            "MCAgICAgICAgICAgICAgICAgICAgMDAwMDAwMDAgICAgICAgIDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwICAgICAgICAgICAgICAgICAgICAwMDAwMDAwMCAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAgICAgICAgICAgICAgICAgICAgIDAwMDAwMDAwICAgICAgICAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMCAgICAg",
            "ICAgICAgICAgICAgICAgMDAwMDAwMDAgICAgICAgIDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwICAgICAgICAgICAgICAgICAgICAwMDAwMDAwMCAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAgICAgICAgICAgICAgICAgICAgIDAwMDAwMDAwICAgICAgICAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMCAgICAgICAgICAg",
            "ICAgICAgICAgMDAwMDAwMDAgICAgICAgIDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwICAgICAgICAgICAgICAgICAgICAwMDAwMDAwMCAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDA="));
    private static final byte[] IMAGE_s_ACCOUNT_CONTROL = Base64.getDecoder().decode(String.join("",
            "ICAgIDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAgIDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwICA="));
    private static final byte[] IMAGE_s_WS_TIME_DATA = Base64.getDecoder().decode(String.join("",
            "MDAwMDAw"));
    private static final byte[] IMAGE_s_ABNDINFO_REC = Base64.getDecoder().decode(String.join("",
            "AAAAAAAAAAwwMDAwICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgKzAwMDAwMDAwKzAwMDAwMDAwKzAwMDAwMDAwICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_DFHCOMMAREA = Base64.getDecoder().decode(String.join("",
            "ICAgIDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMCAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAgIAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA",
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
    private final Storage s_SQLCODE_DISPLAY = new Storage(IMAGE_s_SQLCODE_DISPLAY.length);
    private final Storage s_HOST_PROCTRAN_ROW = new Storage(IMAGE_s_HOST_PROCTRAN_ROW.length);
    private final Storage s_HOST_CONTROL_ROW = new Storage(IMAGE_s_HOST_CONTROL_ROW.length);
    private final Storage s_SQLCA = new Storage(IMAGE_s_SQLCA.length);
    private final Storage s_PROCTRAN_AREA = new Storage(IMAGE_s_PROCTRAN_AREA.length);
    private final Storage s_WS_CICS_WORK_AREA = new Storage(IMAGE_s_WS_CICS_WORK_AREA.length);
    private final Storage s_OUTPUT_DATA = new Storage(IMAGE_s_OUTPUT_DATA.length);
    private final Storage s_OUTPUTC_DATA = new Storage(IMAGE_s_OUTPUTC_DATA.length);
    private final Storage s_RETURN_DATA = new Storage(IMAGE_s_RETURN_DATA.length);
    private final Storage s_CUSTOMER_KY = new Storage(IMAGE_s_CUSTOMER_KY.length);
    private final Storage s_ACCOUNT_KY = new Storage(IMAGE_s_ACCOUNT_KY.length);
    private final Storage s_NCS_ACC_NO_STUFF = new Storage(IMAGE_s_NCS_ACC_NO_STUFF.length);
    private final Storage s_WS_U_TIME = new Storage(IMAGE_s_WS_U_TIME.length);
    private final Storage s_WS_ORIG_DATE = new Storage(IMAGE_s_WS_ORIG_DATE.length);
    private final Storage s_LEAP_YEAR = new Storage(IMAGE_s_LEAP_YEAR.length);
    private final Storage s_WS_ORIG_DATE_GRP_X = new Storage(IMAGE_s_WS_ORIG_DATE_GRP_X.length);
    private final Storage s_WS_STDT_X = new Storage(IMAGE_s_WS_STDT_X.length);
    private final Storage s_WS_FUTURE_DATE = new Storage(IMAGE_s_WS_FUTURE_DATE.length);
    private final Storage s_WS_FUTURE_CONV = new Storage(IMAGE_s_WS_FUTURE_CONV.length);
    private final Storage s_NCS_ACC_NO_DISP = new Storage(IMAGE_s_NCS_ACC_NO_DISP.length);
    private final Storage s_STORED_LST_STMT = new Storage(IMAGE_s_STORED_LST_STMT.length);
    private final Storage s_STORED_NXT_STMT = new Storage(IMAGE_s_STORED_NXT_STMT.length);
    private final Storage s_WS_EIBTASKN12 = new Storage(IMAGE_s_WS_EIBTASKN12.length);
    private final Storage s_ACCOUNT_KY3 = new Storage(IMAGE_s_ACCOUNT_KY3.length);
    private final Storage s_INQCUST_COMMAREA = new Storage(IMAGE_s_INQCUST_COMMAREA.length);
    private final Storage s_INQACCCU_COMMAREA = new Storage(IMAGE_s_INQACCCU_COMMAREA.length);
    private final Storage s_ACCOUNT_CONTROL = new Storage(IMAGE_s_ACCOUNT_CONTROL.length);
    private final Storage s_WS_TIME_DATA = new Storage(IMAGE_s_WS_TIME_DATA.length);
    private final Storage s_ABNDINFO_REC = new Storage(IMAGE_s_ABNDINFO_REC.length);
    private final Storage s_DFHCOMMAREA = new Storage(IMAGE_s_DFHCOMMAREA.length);
    private final Storage s_DFHEIBLK = new Storage(IMAGE_s_DFHEIBLK.length);
    private final Storage s_GG_RETURN_CODE = new Storage(IMAGE_s_GG_RETURN_CODE.length);

    private final Field sortcode = Field.zoned(s_SORTCODE, 0, 6, 0, false, false, false);
    private final Field hostAccountRow = Field.group(s_HOST_ACCOUNT_ROW, 0, 88);
    private final Field hvAccountEyecatcher = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 0, 4, false);
    private final Field hvAccountCustNo = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 4, 10, false);
    private final Field hvAccountSortcode = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 14, 6, false);
    private final Field hvAccountAccNo = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 20, 8, false);
    private final Field hvAccountAccType = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 28, 8, false);
    private final Field hvAccountIntRate = Field.packed(s_HOST_ACCOUNT_ROW, 36, 6, 2, true);
    private final Field hvAccountOpened = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 40, 10, false);
    private final Field hvAccountOpenedGroup = Field.group(s_HOST_ACCOUNT_ROW, 40, 10);
    private final Field hvAccountOpenedDay = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 40, 2, false);
    private final Field hvAccountOpenedDelim1 = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 42, 1, false);
    private final Field hvAccountOpenedMonth = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 43, 2, false);
    private final Field hvAccountOpenedDelim2 = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 45, 1, false);
    private final Field hvAccountOpenedYear = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 46, 4, false);
    private final Field hvAccountOverdraftLim = Field.binary(s_HOST_ACCOUNT_ROW, 50, 9, 0, true, false);
    private final Field hvAccountLastStmt = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 54, 10, false);
    private final Field hvAccountLastStmtGroup = Field.group(s_HOST_ACCOUNT_ROW, 54, 10);
    private final Field hvAccountLastStmtDay = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 54, 2, false);
    private final Field hvAccountLastStmtDelim1 = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 56, 1, false);
    private final Field hvAccountLastStmtMonth = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 57, 2, false);
    private final Field hvAccountLastStmtDelim2 = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 59, 1, false);
    private final Field hvAccountLastStmtYear = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 60, 4, false);
    private final Field hvAccountNextStmt = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 64, 10, false);
    private final Field hvAccountNextStmtGroup = Field.group(s_HOST_ACCOUNT_ROW, 64, 10);
    private final Field hvAccountNextStmtDay = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 64, 2, false);
    private final Field hvAccountNextStmtDelim1 = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 66, 1, false);
    private final Field hvAccountNextStmtMonth = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 67, 2, false);
    private final Field hvAccountNextStmtDelim2 = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 69, 1, false);
    private final Field hvAccountNextStmtYear = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 70, 4, false);
    private final Field hvAccountAvailBal = Field.packed(s_HOST_ACCOUNT_ROW, 74, 12, 2, true);
    private final Field hvAccountActualBal = Field.packed(s_HOST_ACCOUNT_ROW, 81, 12, 2, true);
    private final Field sqlcodeDisplay = Field.zoned(s_SQLCODE_DISPLAY, 0, 8, 0, true, true, true);
    private final Field hostProctranRow = Field.group(s_HOST_PROCTRAN_ROW, 0, 96);
    private final Field hvProctranEyecatcher = Field.alphanumeric(s_HOST_PROCTRAN_ROW, 0, 4, false);
    private final Field hvProctranSortCode = Field.alphanumeric(s_HOST_PROCTRAN_ROW, 4, 6, false);
    private final Field hvProctranAccNumber = Field.alphanumeric(s_HOST_PROCTRAN_ROW, 10, 8, false);
    private final Field hvProctranDate = Field.alphanumeric(s_HOST_PROCTRAN_ROW, 18, 10, false);
    private final Field hvProctranTime = Field.alphanumeric(s_HOST_PROCTRAN_ROW, 28, 6, false);
    private final Field hvProctranRef = Field.alphanumeric(s_HOST_PROCTRAN_ROW, 34, 12, false);
    private final Field hvProctranType = Field.alphanumeric(s_HOST_PROCTRAN_ROW, 46, 3, false);
    private final Field hvProctranDesc = Field.alphanumeric(s_HOST_PROCTRAN_ROW, 49, 40, false);
    private final Field hvProctranAmount = Field.packed(s_HOST_PROCTRAN_ROW, 89, 12, 2, true);
    private final Field hostControlRow = Field.group(s_HOST_CONTROL_ROW, 0, 76);
    private final Field hvControlName = Field.alphanumeric(s_HOST_CONTROL_ROW, 0, 32, false);
    private final Field hvControlValueNum = Field.binary(s_HOST_CONTROL_ROW, 32, 9, 0, true, false);
    private final Field hvControlValueStr = Field.alphanumeric(s_HOST_CONTROL_ROW, 36, 40, false);
    private final Field sqlca = Field.group(s_SQLCA, 0, 136);
    private final Field sqlerrm = Field.group(s_SQLCA, 16, 72);
    private final Field sqlerrd = Field.binary(s_SQLCA, 96, 9, 0, true, true);
    private final Field sqlwarn = Field.group(s_SQLCA, 120, 11);
    private final Field proctranArea = Field.group(s_PROCTRAN_AREA, 0, 99);
    private final Field procTranData = Field.group(s_PROCTRAN_AREA, 0, 99);
    private final Field procTranEyeCatcher = Field.alphanumeric(s_PROCTRAN_AREA, 0, 4, false);
    private final Field procTranLogicalDeleteArea = Field.group(s_PROCTRAN_AREA, 0, 4);
    private final Field procTranLogicalDeleteFlag = Field.alphanumeric(s_PROCTRAN_AREA, 0, 1, false);
    private final Field filler76 = Field.alphanumeric(s_PROCTRAN_AREA, 1, 3, false);
    private final Field procTranId = Field.group(s_PROCTRAN_AREA, 4, 14);
    private final Field procTranDate = Field.zoned(s_PROCTRAN_AREA, 18, 8, 0, false, false, false);
    private final Field procTranDateGrp = Field.group(s_PROCTRAN_AREA, 18, 8);
    private final Field procTranDateGrpYyyy = Field.zoned(s_PROCTRAN_AREA, 18, 4, 0, false, false, false);
    private final Field procTranDateGrpMm = Field.zoned(s_PROCTRAN_AREA, 22, 2, 0, false, false, false);
    private final Field procTranDateGrpDd = Field.zoned(s_PROCTRAN_AREA, 24, 2, 0, false, false, false);
    private final Field procTranTime = Field.zoned(s_PROCTRAN_AREA, 26, 6, 0, false, false, false);
    private final Field procTranTimeGrp = Field.group(s_PROCTRAN_AREA, 26, 6);
    private final Field procTranTimeGrpHh = Field.zoned(s_PROCTRAN_AREA, 26, 2, 0, false, false, false);
    private final Field procTranTimeGrpMm = Field.zoned(s_PROCTRAN_AREA, 28, 2, 0, false, false, false);
    private final Field procTranTimeGrpSs = Field.zoned(s_PROCTRAN_AREA, 30, 2, 0, false, false, false);
    private final Field procTranDesc = Field.alphanumeric(s_PROCTRAN_AREA, 47, 40, false);
    private final Field procTranDescXfr = Field.group(s_PROCTRAN_AREA, 47, 40);
    private final Field procTranDescXfrHeader = Field.alphanumeric(s_PROCTRAN_AREA, 47, 26, false);
    private final Field procTranDescXfrSortcode = Field.zoned(s_PROCTRAN_AREA, 73, 6, 0, false, false, false);
    private final Field procTranDescXfrAccount = Field.zoned(s_PROCTRAN_AREA, 79, 8, 0, false, false, false);
    private final Field procTranDescDelacc = Field.group(s_PROCTRAN_AREA, 47, 40);
    private final Field procDescDelaccCustomer = Field.zoned(s_PROCTRAN_AREA, 47, 10, 0, false, false, false);
    private final Field procDescDelaccAcctype = Field.alphanumeric(s_PROCTRAN_AREA, 57, 8, false);
    private final Field procDescDelaccLastDd = Field.zoned(s_PROCTRAN_AREA, 65, 2, 0, false, false, false);
    private final Field procDescDelaccLastMm = Field.zoned(s_PROCTRAN_AREA, 67, 2, 0, false, false, false);
    private final Field procDescDelaccLastYyyy = Field.zoned(s_PROCTRAN_AREA, 69, 4, 0, false, false, false);
    private final Field procDescDelaccNextDd = Field.zoned(s_PROCTRAN_AREA, 73, 2, 0, false, false, false);
    private final Field procDescDelaccNextMm = Field.zoned(s_PROCTRAN_AREA, 75, 2, 0, false, false, false);
    private final Field procDescDelaccNextYyyy = Field.zoned(s_PROCTRAN_AREA, 77, 4, 0, false, false, false);
    private final Field procDescDelaccFooter = Field.alphanumeric(s_PROCTRAN_AREA, 81, 6, false);
    private final Field procTranDescCreacc = Field.group(s_PROCTRAN_AREA, 47, 40);
    private final Field procDescCreaccCustomer = Field.zoned(s_PROCTRAN_AREA, 47, 10, 0, false, false, false);
    private final Field procDescCreaccAcctype = Field.alphanumeric(s_PROCTRAN_AREA, 57, 8, false);
    private final Field procDescCreaccLastDd = Field.zoned(s_PROCTRAN_AREA, 65, 2, 0, false, false, false);
    private final Field procDescCreaccLastMm = Field.zoned(s_PROCTRAN_AREA, 67, 2, 0, false, false, false);
    private final Field procDescCreaccLastYyyy = Field.zoned(s_PROCTRAN_AREA, 69, 4, 0, false, false, false);
    private final Field procDescCreaccNextDd = Field.zoned(s_PROCTRAN_AREA, 73, 2, 0, false, false, false);
    private final Field procDescCreaccNextMm = Field.zoned(s_PROCTRAN_AREA, 75, 2, 0, false, false, false);
    private final Field procDescCreaccNextYyyy = Field.zoned(s_PROCTRAN_AREA, 77, 4, 0, false, false, false);
    private final Field procDescCreaccFooter = Field.alphanumeric(s_PROCTRAN_AREA, 81, 6, false);
    private final Field procTranDescDelcus = Field.group(s_PROCTRAN_AREA, 47, 40);
    private final Field procDescDelcusSortcode = Field.zoned(s_PROCTRAN_AREA, 47, 6, 0, false, false, false);
    private final Field procDescDelcusCustomer = Field.zoned(s_PROCTRAN_AREA, 53, 10, 0, false, false, false);
    private final Field procDescDelcusName = Field.alphanumeric(s_PROCTRAN_AREA, 63, 14, false);
    private final Field procDescDelcusDobYyyy = Field.zoned(s_PROCTRAN_AREA, 77, 4, 0, false, false, false);
    private final Field procDescDelcusFiller = Field.alphanumeric(s_PROCTRAN_AREA, 81, 1, false);
    private final Field procDescDelcusDobMm = Field.zoned(s_PROCTRAN_AREA, 82, 2, 0, false, false, false);
    private final Field procDescDelcusFiller2 = Field.alphanumeric(s_PROCTRAN_AREA, 84, 1, false);
    private final Field procDescDelcusDobDd = Field.zoned(s_PROCTRAN_AREA, 85, 2, 0, false, false, false);
    private final Field procTranDescCrecus = Field.group(s_PROCTRAN_AREA, 47, 40);
    private final Field procDescCrecusSortcode = Field.zoned(s_PROCTRAN_AREA, 47, 6, 0, false, false, false);
    private final Field procDescCrecusCustomer = Field.zoned(s_PROCTRAN_AREA, 53, 10, 0, false, false, false);
    private final Field procDescCrecusName = Field.alphanumeric(s_PROCTRAN_AREA, 63, 14, false);
    private final Field procDescCrecusDobYyyy = Field.zoned(s_PROCTRAN_AREA, 77, 4, 0, false, false, false);
    private final Field procDescCrecusFiller = Field.alphanumeric(s_PROCTRAN_AREA, 81, 1, false);
    private final Field procDescCrecusDobMm = Field.zoned(s_PROCTRAN_AREA, 82, 2, 0, false, false, false);
    private final Field procDescCrecusFiller2 = Field.alphanumeric(s_PROCTRAN_AREA, 84, 1, false);
    private final Field procDescCrecusDobDd = Field.zoned(s_PROCTRAN_AREA, 85, 2, 0, false, false, false);
    private final Field wsCicsWorkArea = Field.group(s_WS_CICS_WORK_AREA, 0, 17);
    private final Field wsCicsResp = Field.binary(s_WS_CICS_WORK_AREA, 0, 8, 0, true, false);
    private final Field wsCicsResp2 = Field.binary(s_WS_CICS_WORK_AREA, 4, 8, 0, true, false);
    private final Field outputData = Field.group(s_OUTPUT_DATA, 0, 98);
    private final Field accountData = Field.group(s_OUTPUT_DATA, 0, 98);
    private final Field accountCustNo = Field.zoned(s_OUTPUT_DATA, 4, 10, 0, false, false, false);
    private final Field accountKey = Field.group(s_OUTPUT_DATA, 14, 14);
    private final Field accountSortCode = Field.zoned(s_OUTPUT_DATA, 14, 6, 0, false, false, false);
    private final Field accountNumber = Field.zoned(s_OUTPUT_DATA, 20, 8, 0, false, false, false);
    private final Field accountInterestRate = Field.zoned(s_OUTPUT_DATA, 36, 6, 2, false, false, false);
    private final Field accountOpened = Field.zoned(s_OUTPUT_DATA, 42, 8, 0, false, false, false);
    private final Field accountOpenedGroup = Field.group(s_OUTPUT_DATA, 42, 8);
    private final Field accountOpenedDay = Field.zoned(s_OUTPUT_DATA, 42, 2, 0, false, false, false);
    private final Field accountOpenedMonth = Field.zoned(s_OUTPUT_DATA, 44, 2, 0, false, false, false);
    private final Field accountOpenedYear = Field.zoned(s_OUTPUT_DATA, 46, 4, 0, false, false, false);
    private final Field accountOverdraftLimit = Field.zoned(s_OUTPUT_DATA, 50, 8, 0, false, false, false);
    private final Field accountLastStmtDate = Field.zoned(s_OUTPUT_DATA, 58, 8, 0, false, false, false);
    private final Field accountLastStmtGroup = Field.group(s_OUTPUT_DATA, 58, 8);
    private final Field accountLastStmtDay = Field.zoned(s_OUTPUT_DATA, 58, 2, 0, false, false, false);
    private final Field accountLastStmtMonth = Field.zoned(s_OUTPUT_DATA, 60, 2, 0, false, false, false);
    private final Field accountLastStmtYear = Field.zoned(s_OUTPUT_DATA, 62, 4, 0, false, false, false);
    private final Field accountNextStmtDate = Field.zoned(s_OUTPUT_DATA, 66, 8, 0, false, false, false);
    private final Field accountNextStmtGroup = Field.group(s_OUTPUT_DATA, 66, 8);
    private final Field accountNextStmtDay = Field.zoned(s_OUTPUT_DATA, 66, 2, 0, false, false, false);
    private final Field accountNextStmtMonth = Field.zoned(s_OUTPUT_DATA, 68, 2, 0, false, false, false);
    private final Field accountNextStmtYear = Field.zoned(s_OUTPUT_DATA, 70, 4, 0, false, false, false);
    private final Field accountAvailableBalance = Field.zoned(s_OUTPUT_DATA, 74, 12, 2, true, false, false);
    private final Field accountActualBalance = Field.zoned(s_OUTPUT_DATA, 86, 12, 2, true, false, false);
    private final Field outputcData = Field.group(s_OUTPUTC_DATA, 0, 259);
    private final Field customerRecord = Field.group(s_OUTPUTC_DATA, 0, 259);
    private final Field customerKey = Field.group(s_OUTPUTC_DATA, 4, 16);
    private final Field customerNumber = Field.zoned(s_OUTPUTC_DATA, 10, 10, 0, false, false, false);
    private final Field customerDateOfBirth = Field.zoned(s_OUTPUTC_DATA, 240, 8, 0, false, false, false);
    private final Field customerDobGroup = Field.group(s_OUTPUTC_DATA, 240, 8);
    private final Field customerBirthDay = Field.zoned(s_OUTPUTC_DATA, 240, 2, 0, false, false, false);
    private final Field customerBirthMonth = Field.zoned(s_OUTPUTC_DATA, 242, 2, 0, false, false, false);
    private final Field customerBirthYear = Field.zoned(s_OUTPUTC_DATA, 244, 4, 0, false, false, false);
    private final Field customerCsReviewDate = Field.zoned(s_OUTPUTC_DATA, 251, 8, 0, false, false, false);
    private final Field customerCsGroup = Field.group(s_OUTPUTC_DATA, 251, 8);
    private final Field customerCsReviewDay = Field.zoned(s_OUTPUTC_DATA, 251, 2, 0, false, false, false);
    private final Field customerCsReviewMonth = Field.zoned(s_OUTPUTC_DATA, 253, 2, 0, false, false, false);
    private final Field customerCsReviewYear = Field.zoned(s_OUTPUTC_DATA, 255, 4, 0, false, false, false);
    private final Field returnData = Field.group(s_RETURN_DATA, 0, 242);
    private final Field customerKy = Field.group(s_CUSTOMER_KY, 0, 16);
    private final Field requiredSortCode = Field.zoned(s_CUSTOMER_KY, 0, 6, 0, false, false, false);
    private final Field accountKy = Field.group(s_ACCOUNT_KY, 0, 14);
    private final Field ncsAccNoStuff = Field.group(s_NCS_ACC_NO_STUFF, 0, 34);
    private final Field ncsAccNoName = Field.group(s_NCS_ACC_NO_STUFF, 0, 16);
    private final Field ncsAccNoInc = Field.binary(s_NCS_ACC_NO_STUFF, 16, 16, 0, false, false);
    private final Field ncsAccNoValue = Field.binary(s_NCS_ACC_NO_STUFF, 24, 16, 0, false, false);
    private final Field wsUTime = Field.packed(s_WS_U_TIME, 0, 15, 0, true);
    private final Field wsOrigDate = Field.alphanumeric(s_WS_ORIG_DATE, 0, 10, false);
    private final Field wsOrigDateGrp = Field.group(s_WS_ORIG_DATE, 0, 10);
    private final Field wsOrigDateDd = Field.zoned(s_WS_ORIG_DATE, 0, 2, 0, false, false, false);
    private final Field filler225 = Field.alphanumeric(s_WS_ORIG_DATE, 2, 1, false);
    private final Field wsOrigDateMm = Field.zoned(s_WS_ORIG_DATE, 3, 2, 0, false, false, false);
    private final Field filler227 = Field.alphanumeric(s_WS_ORIG_DATE, 5, 1, false);
    private final Field wsOrigDateYyyy = Field.zoned(s_WS_ORIG_DATE, 6, 4, 0, false, false, false);
    private final Field leapYear = Field.binary(s_LEAP_YEAR, 0, 8, 0, false, false);
    private final Field wsOrigDateGrpX = Field.group(s_WS_ORIG_DATE_GRP_X, 0, 10);
    private final Field filler233 = Field.alphanumeric(s_WS_ORIG_DATE_GRP_X, 2, 1, false);
    private final Field filler235 = Field.alphanumeric(s_WS_ORIG_DATE_GRP_X, 5, 1, false);
    private final Field wsStdtX = Field.alphanumeric(s_WS_STDT_X, 0, 8, false);
    private final Field wsStdt9 = Field.group(s_WS_STDT_X, 0, 8);
    private final Field wsStdt9Num = Field.zoned(s_WS_STDT_X, 0, 8, 0, false, false, false);
    private final Field wsFutureDate = Field.zoned(s_WS_FUTURE_DATE, 0, 8, 0, false, false, false);
    private final Field wsFut = Field.group(s_WS_FUTURE_DATE, 0, 8);
    private final Field wsFutureYy = Field.zoned(s_WS_FUTURE_DATE, 0, 4, 0, false, false, false);
    private final Field wsFutureMm = Field.zoned(s_WS_FUTURE_DATE, 4, 2, 0, false, false, false);
    private final Field wsFutureDd = Field.zoned(s_WS_FUTURE_DATE, 6, 2, 0, false, false, false);
    private final Field wsFutureConv = Field.group(s_WS_FUTURE_CONV, 0, 8);
    private final Field wsFut9 = Field.zoned(s_WS_FUTURE_CONV, 0, 8, 0, false, false, false);
    private final Field wsFutX = Field.group(s_WS_FUTURE_CONV, 0, 8);
    private final Field wsFutXYy = Field.alphanumeric(s_WS_FUTURE_CONV, 0, 4, false);
    private final Field wsFutXMm = Field.alphanumeric(s_WS_FUTURE_CONV, 4, 2, false);
    private final Field wsFutXDd = Field.alphanumeric(s_WS_FUTURE_CONV, 6, 2, false);
    private final Field ncsAccNoDisp = Field.zoned(s_NCS_ACC_NO_DISP, 0, 16, 0, false, false, false);
    private final Field storedLstStmt = Field.alphanumeric(s_STORED_LST_STMT, 0, 8, false);
    private final Field storedNxtStmt = Field.alphanumeric(s_STORED_NXT_STMT, 0, 8, false);
    private final Field wsEibtaskn12 = Field.zoned(s_WS_EIBTASKN12, 0, 12, 0, false, false, false);
    private final Field accountKy3 = Field.group(s_ACCOUNT_KY3, 0, 14);
    private final Field requiredSortCode3 = Field.zoned(s_ACCOUNT_KY3, 0, 6, 0, false, false, false);
    private final Field requiredAcctNumber3 = Field.zoned(s_ACCOUNT_KY3, 6, 8, 0, false, false, false);
    private final Field accountKy3Bytes = Field.alphanumeric(s_ACCOUNT_KY3, 0, 14, false);
    private final Field inqcustCommarea = Field.group(s_INQCUST_COMMAREA, 0, 269);
    private final Field inqcustEye = Field.alphanumeric(s_INQCUST_COMMAREA, 0, 4, false);
    private final Field inqcustScode = Field.alphanumeric(s_INQCUST_COMMAREA, 4, 6, false);
    private final Field inqcustCustno = Field.zoned(s_INQCUST_COMMAREA, 10, 10, 0, false, false, false);
    private final Field inqcustName = Field.alphanumeric(s_INQCUST_COMMAREA, 20, 60, false);
    private final Field inqcustAddr = Field.alphanumeric(s_INQCUST_COMMAREA, 80, 160, false);
    private final Field inqcustDob = Field.group(s_INQCUST_COMMAREA, 240, 8);
    private final Field inqcustDobDd = Field.zoned(s_INQCUST_COMMAREA, 240, 2, 0, false, false, false);
    private final Field inqcustDobMm = Field.zoned(s_INQCUST_COMMAREA, 242, 2, 0, false, false, false);
    private final Field inqcustDobYyyy = Field.zoned(s_INQCUST_COMMAREA, 244, 4, 0, false, false, false);
    private final Field inqcustCreditScore = Field.zoned(s_INQCUST_COMMAREA, 248, 3, 0, false, false, false);
    private final Field inqcustCsReviewDt = Field.group(s_INQCUST_COMMAREA, 251, 8);
    private final Field inqcustCsReviewDd = Field.zoned(s_INQCUST_COMMAREA, 251, 2, 0, false, false, false);
    private final Field inqcustCsReviewMm = Field.zoned(s_INQCUST_COMMAREA, 253, 2, 0, false, false, false);
    private final Field inqcustCsReviewYyyy = Field.zoned(s_INQCUST_COMMAREA, 255, 4, 0, false, false, false);
    private final Field inqcustInqSuccess = Field.alphanumeric(s_INQCUST_COMMAREA, 259, 1, false);
    private final Field inqcustInqFailCd = Field.alphanumeric(s_INQCUST_COMMAREA, 260, 1, false);
    private final Field inqcustPcbPointer = Field.group(s_INQCUST_COMMAREA, 261, 8);
    private final Field inqacccuCommarea = Field.group(s_INQACCCU_COMMAREA, 0, 1985);
    private final Field numberOfAccounts = Field.binary(s_INQACCCU_COMMAREA, 0, 8, 0, true, false);
    private final Field customerNumber2 = Field.zoned(s_INQACCCU_COMMAREA, 4, 10, 0, false, false, false);
    private final Field commSuccess = Field.alphanumeric(s_INQACCCU_COMMAREA, 14, 1, false);
    private final Field commFailCode = Field.alphanumeric(s_INQACCCU_COMMAREA, 15, 1, false);
    private final Field customerFound = Field.alphanumeric(s_INQACCCU_COMMAREA, 16, 1, false);
    private final Field commPcbPointer = Field.group(s_INQACCCU_COMMAREA, 17, 8);
    private final Field accountDetails = Field.group(s_INQACCCU_COMMAREA, 25, 98);
    private final Field commEye = Field.alphanumeric(s_INQACCCU_COMMAREA, 25, 4, false);
    private final Field commCustno = Field.alphanumeric(s_INQACCCU_COMMAREA, 29, 10, false);
    private final Field commScode = Field.alphanumeric(s_INQACCCU_COMMAREA, 39, 6, false);
    private final Field commAccno = Field.zoned(s_INQACCCU_COMMAREA, 45, 8, 0, false, false, false);
    private final Field commAccType = Field.alphanumeric(s_INQACCCU_COMMAREA, 53, 8, false);
    private final Field commIntRate = Field.zoned(s_INQACCCU_COMMAREA, 61, 6, 2, false, false, false);
    private final Field commOpened = Field.zoned(s_INQACCCU_COMMAREA, 67, 8, 0, false, false, false);
    private final Field commOpenedGroup = Field.group(s_INQACCCU_COMMAREA, 67, 8);
    private final Field commOpenedDay = Field.zoned(s_INQACCCU_COMMAREA, 67, 2, 0, false, false, false);
    private final Field commOpenedMonth = Field.zoned(s_INQACCCU_COMMAREA, 69, 2, 0, false, false, false);
    private final Field commOpenedYear = Field.zoned(s_INQACCCU_COMMAREA, 71, 4, 0, false, false, false);
    private final Field commOverdraft = Field.zoned(s_INQACCCU_COMMAREA, 75, 8, 0, false, false, false);
    private final Field commLastStmtDt = Field.zoned(s_INQACCCU_COMMAREA, 83, 8, 0, false, false, false);
    private final Field commLastStmtGroup = Field.group(s_INQACCCU_COMMAREA, 83, 8);
    private final Field commLastStmtDay = Field.zoned(s_INQACCCU_COMMAREA, 83, 2, 0, false, false, false);
    private final Field commLastStmtMonth = Field.zoned(s_INQACCCU_COMMAREA, 85, 2, 0, false, false, false);
    private final Field commLastStmtYear = Field.zoned(s_INQACCCU_COMMAREA, 87, 4, 0, false, false, false);
    private final Field commNextStmtDt = Field.zoned(s_INQACCCU_COMMAREA, 91, 8, 0, false, false, false);
    private final Field commNextStmtGroup = Field.group(s_INQACCCU_COMMAREA, 91, 8);
    private final Field commNextStmtDay = Field.zoned(s_INQACCCU_COMMAREA, 91, 2, 0, false, false, false);
    private final Field commNextStmtMonth = Field.zoned(s_INQACCCU_COMMAREA, 93, 2, 0, false, false, false);
    private final Field commNextStmtYear = Field.zoned(s_INQACCCU_COMMAREA, 95, 4, 0, false, false, false);
    private final Field commAvailBal = Field.zoned(s_INQACCCU_COMMAREA, 99, 12, 2, true, false, false);
    private final Field commActualBal = Field.zoned(s_INQACCCU_COMMAREA, 111, 12, 2, true, false, false);
    private final Field accountControl = Field.group(s_ACCOUNT_CONTROL, 0, 98);
    private final Field accountControlRecord = Field.group(s_ACCOUNT_CONTROL, 0, 98);
    private final Field filler319 = Field.zoned(s_ACCOUNT_CONTROL, 4, 10, 0, false, false, false);
    private final Field accountControlKey = Field.group(s_ACCOUNT_CONTROL, 14, 14);
    private final Field numberOfAccounts2 = Field.zoned(s_ACCOUNT_CONTROL, 28, 8, 0, false, false, false);
    private final Field filler327 = Field.zoned(s_ACCOUNT_CONTROL, 46, 6, 2, false, false, false);
    private final Field filler328 = Field.zoned(s_ACCOUNT_CONTROL, 52, 8, 0, false, false, false);
    private final Field filler329 = Field.zoned(s_ACCOUNT_CONTROL, 60, 8, 0, false, false, false);
    private final Field filler330 = Field.zoned(s_ACCOUNT_CONTROL, 68, 8, 0, false, false, false);
    private final Field filler331 = Field.zoned(s_ACCOUNT_CONTROL, 76, 8, 0, false, false, false);
    private final Field filler332 = Field.zoned(s_ACCOUNT_CONTROL, 84, 12, 2, true, false, false);
    private final Field filler333 = Field.alphanumeric(s_ACCOUNT_CONTROL, 96, 2, false);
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
    private final Field dfhcommarea = Field.group(s_DFHCOMMAREA, 0, 100);
    private final Field commEyecatcher = Field.alphanumeric(s_DFHCOMMAREA, 0, 4, false);
    private final Field commCustno2 = Field.zoned(s_DFHCOMMAREA, 4, 10, 0, false, false, false);
    private final Field commKey = Field.group(s_DFHCOMMAREA, 14, 14);
    private final Field commSortcode = Field.zoned(s_DFHCOMMAREA, 14, 6, 0, false, false, false);
    private final Field commNumber = Field.zoned(s_DFHCOMMAREA, 20, 8, 0, false, false, false);
    private final Field commAccType2 = Field.alphanumeric(s_DFHCOMMAREA, 28, 8, false);
    private final Field commIntRt = Field.zoned(s_DFHCOMMAREA, 36, 6, 2, false, false, false);
    private final Field commOpened2 = Field.zoned(s_DFHCOMMAREA, 42, 8, 0, false, false, false);
    private final Field commOpenedGroup2 = Field.group(s_DFHCOMMAREA, 42, 8);
    private final Field commOpenedDay2 = Field.zoned(s_DFHCOMMAREA, 42, 2, 0, false, false, false);
    private final Field commOpenedMonth2 = Field.zoned(s_DFHCOMMAREA, 44, 2, 0, false, false, false);
    private final Field commOpenedYear2 = Field.zoned(s_DFHCOMMAREA, 46, 4, 0, false, false, false);
    private final Field commOverdrLim = Field.zoned(s_DFHCOMMAREA, 50, 8, 0, false, false, false);
    private final Field commLastStmtDt2 = Field.zoned(s_DFHCOMMAREA, 58, 8, 0, false, false, false);
    private final Field commLastStmntGroup = Field.group(s_DFHCOMMAREA, 58, 8);
    private final Field commLaststDay = Field.zoned(s_DFHCOMMAREA, 58, 2, 0, false, false, false);
    private final Field commLaststMonth = Field.zoned(s_DFHCOMMAREA, 60, 2, 0, false, false, false);
    private final Field commLaststYear = Field.zoned(s_DFHCOMMAREA, 62, 4, 0, false, false, false);
    private final Field commNextStmtDt2 = Field.zoned(s_DFHCOMMAREA, 66, 8, 0, false, false, false);
    private final Field commNextStmntGroup = Field.group(s_DFHCOMMAREA, 66, 8);
    private final Field commNextstDay = Field.zoned(s_DFHCOMMAREA, 66, 2, 0, false, false, false);
    private final Field commNextstMonth = Field.zoned(s_DFHCOMMAREA, 68, 2, 0, false, false, false);
    private final Field commNextstYear = Field.zoned(s_DFHCOMMAREA, 70, 4, 0, false, false, false);
    private final Field commAvailBal2 = Field.zoned(s_DFHCOMMAREA, 74, 12, 2, true, false, false);
    private final Field commActBal = Field.zoned(s_DFHCOMMAREA, 86, 12, 2, true, false, false);
    private final Field commSuccess2 = Field.alphanumeric(s_DFHCOMMAREA, 98, 1, false);
    private final Field commFailCode2 = Field.alphanumeric(s_DFHCOMMAREA, 99, 1, false);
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
    private BigDecimal procTranSortCode;  // PROC-TRAN-SORT-CODE PIC 9(6) DISPLAY
    private BigDecimal procTranNumber;  // PROC-TRAN-NUMBER PIC 9(8) DISPLAY
    private BigDecimal procTranRef;  // PROC-TRAN-REF PIC 9(12) DISPLAY
    private String procTranType;  // PROC-TRAN-TYPE PIC X(3)
    private BigDecimal procTranAmount;  // PROC-TRAN-AMOUNT PIC S9(10)V99 DISPLAY
    private long proctranRidfld;  // PROCTRAN-RIDFLD PIC S9(8) BINARY
    private BigDecimal proctranRetry;  // PROCTRAN-RETRY PIC 999 DISPLAY
    private String wsExitRetryLoop;  // WS-EXIT-RETRY-LOOP PIC X
    private BigDecimal wsEibrespDisplay;  // WS-EIBRESP-DISPLAY PIC S9(8) DISPLAY
    private BigDecimal wsCustomerNoNum;  // WS-CUSTOMER-NO-NUM PIC 9(10) DISPLAY
    private BigDecimal fileRetry;  // FILE-RETRY PIC 999 DISPLAY
    private String accountEyeCatcher;  // ACCOUNT-EYE-CATCHER PIC X(4)
    private String accountType;  // ACCOUNT-TYPE PIC X(8)
    private String customerEyecatcher;  // CUSTOMER-EYECATCHER PIC X(4)
    private BigDecimal customerSortcode;  // CUSTOMER-SORTCODE PIC 9(6) DISPLAY
    private String customerName;  // CUSTOMER-NAME PIC X(60)
    private String customerAddress;  // CUSTOMER-ADDRESS PIC X(160)
    private BigDecimal customerCreditScore;  // CUSTOMER-CREDIT-SCORE PIC 999 DISPLAY
    private String returnDataEyecatcher;  // RETURN-DATA-EYECATCHER PIC X(4)
    private BigDecimal returnDataNumber;  // RETURN-DATA-NUMBER PIC 9(10) DISPLAY
    private String returnDataName;  // RETURN-DATA-NAME PIC X(60)
    private String returnDataAddress;  // RETURN-DATA-ADDRESS PIC X(160)
    private BigDecimal returnDataDateOfBirth;  // RETURN-DATA-DATE-OF-BIRTH PIC 9(8) DISPLAY
    private BigDecimal requiredCustNumber;  // REQUIRED-CUST-NUMBER PIC 9(10) DISPLAY
    private BigDecimal requiredAccNumber;  // REQUIRED-ACC-NUMBER PIC 9(8) DISPLAY
    private BigDecimal randomCustomer;  // RANDOM-CUSTOMER PIC 9(10) DISPLAY
    private BigDecimal highestCustNumber;  // HIGHEST-CUST-NUMBER PIC 9(10) DISPLAY
    private String exitVsamRead;  // EXIT-VSAM-READ PIC X
    private String exitDb2Read;  // EXIT-DB2-READ PIC X
    private String wsVRetried;  // WS-V-RETRIED PIC X
    private String wsDRetried;  // WS-D-RETRIED PIC X
    private String wsError;  // WS-ERROR PIC X(40)
    private String ncsAccNoActName;  // NCS-ACC-NO-ACT-NAME PIC X(8)
    private String ncsAccNoTestSort;  // NCS-ACC-NO-TEST-SORT PIC X(6)
    private String ncsAccNoFill;  // NCS-ACC-NO-FILL PIC XX
    private String ncsAccNoResp;  // NCS-ACC-NO-RESP PIC XX
    private BigDecimal wsDispCustNoVal;  // WS-DISP-CUST-NO-VAL PIC S9(18) DISPLAY
    private long wsAccRecLen;  // WS-ACC-REC-LEN PIC S9(4) BINARY
    private String ncsUpdated;  // NCS-UPDATED PIC X
    private long dontCare;  // DONT-CARE PIC 9(8) BINARY
    private String wsOrigDateDdX;  // WS-ORIG-DATE-DD-X PIC XX
    private String wsOrigDateMmX;  // WS-ORIG-DATE-MM-X PIC XX
    private String wsOrigDateYyyyX;  // WS-ORIG-DATE-YYYY-X PIC X(4)
    private BigDecimal wsStdt9Numeric;  // WS-STDT-9-NUMERIC PIC 9(8) DISPLAY
    private long wsInteger;  // WS-INTEGER PIC S9(9) BINARY
    private String storedCustno;  // STORED-CUSTNO PIC X(10)
    private String storedAcctype;  // STORED-ACCTYPE PIC X(8)
    private String storedAccno;  // STORED-ACCNO PIC X(8)
    private String stormDrainCondition;  // STORM-DRAIN-CONDITION PIC X(20)
    private String accountControlEyeCatcher;  // ACCOUNT-CONTROL-EYE-CATCHER PIC X(4)
    private BigDecimal accountControlSortCode;  // ACCOUNT-CONTROL-SORT-CODE PIC 9(6) DISPLAY
    private BigDecimal accountControlNumber;  // ACCOUNT-CONTROL-NUMBER PIC 9(8) DISPLAY
    private BigDecimal lastAccountNumber;  // LAST-ACCOUNT-NUMBER PIC 9(8) DISPLAY
    private String accountControlSuccessFlag;  // ACCOUNT-CONTROL-SUCCESS-FLAG PIC X
    private String accountControlFailCode;  // ACCOUNT-CONTROL-FAIL-CODE PIC X
    private String wsAbendPgm;  // WS-ABEND-PGM PIC X(8)
    /** OUTPUT-DATA's bytes, its typed fields written into them first. */
    private Field pack_outputData() {
        Cobol.putText(Field.alphanumeric(s_OUTPUT_DATA, 0, 4, false), accountEyeCatcher, CS);
        Cobol.putText(Field.alphanumeric(s_OUTPUT_DATA, 28, 8, false), accountType, CS);
        return outputData;
    }

    /** OUTPUT-DATA's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_outputData() {
        accountEyeCatcher = Cobol.text(Field.alphanumeric(s_OUTPUT_DATA, 0, 4, false), CS);
        accountType = Cobol.text(Field.alphanumeric(s_OUTPUT_DATA, 28, 8, false), CS);
    }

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

    /** NCS-ACC-NO-NAME's bytes, its typed fields written into them first. */
    private Field pack_ncsAccNoName() {
        Cobol.putText(Field.alphanumeric(s_NCS_ACC_NO_STUFF, 0, 8, false), ncsAccNoActName, CS);
        Cobol.putText(Field.alphanumeric(s_NCS_ACC_NO_STUFF, 8, 6, false), ncsAccNoTestSort, CS);
        Cobol.putText(Field.alphanumeric(s_NCS_ACC_NO_STUFF, 14, 2, false), ncsAccNoFill, CS);
        return ncsAccNoName;
    }

    /** NCS-ACC-NO-NAME's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_ncsAccNoName() {
        ncsAccNoActName = Cobol.text(Field.alphanumeric(s_NCS_ACC_NO_STUFF, 0, 8, false), CS);
        ncsAccNoTestSort = Cobol.text(Field.alphanumeric(s_NCS_ACC_NO_STUFF, 8, 6, false), CS);
        ncsAccNoFill = Cobol.text(Field.alphanumeric(s_NCS_ACC_NO_STUFF, 14, 2, false), CS);
    }

    /** WS-ORIG-DATE-GRP-X's bytes, its typed fields written into them first. */
    private Field pack_wsOrigDateGrpX() {
        Cobol.putText(Field.alphanumeric(s_WS_ORIG_DATE_GRP_X, 0, 2, false), wsOrigDateDdX, CS);
        Cobol.putText(Field.alphanumeric(s_WS_ORIG_DATE_GRP_X, 3, 2, false), wsOrigDateMmX, CS);
        Cobol.putText(Field.alphanumeric(s_WS_ORIG_DATE_GRP_X, 6, 4, false), wsOrigDateYyyyX, CS);
        return wsOrigDateGrpX;
    }

    /** WS-ORIG-DATE-GRP-X's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_wsOrigDateGrpX() {
        wsOrigDateDdX = Cobol.text(Field.alphanumeric(s_WS_ORIG_DATE_GRP_X, 0, 2, false), CS);
        wsOrigDateMmX = Cobol.text(Field.alphanumeric(s_WS_ORIG_DATE_GRP_X, 3, 2, false), CS);
        wsOrigDateYyyyX = Cobol.text(Field.alphanumeric(s_WS_ORIG_DATE_GRP_X, 6, 4, false), CS);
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
            java.util.Map.entry("PTD2999", 35),
            java.util.Map.entry("PTD2010", 34),
            java.util.Map.entry("POPULATE-TIME-DATE2", 33),
            java.util.Map.entry("ATC999", 32),
            java.util.Map.entry("ATC010", 31),
            java.util.Map.entry("ACCOUNT-TYPE-CHECK", 30),
            java.util.Map.entry("CD999", 29),
            java.util.Map.entry("CD010", 28),
            java.util.Map.entry("CALCULATE-DATES", 27),
            java.util.Map.entry("CAC999", 26),
            java.util.Map.entry("CAC010", 25),
            java.util.Map.entry("CUSTOMER-ACCOUNT-COUNT", 24),
            java.util.Map.entry("GMOFH999", 23),
            java.util.Map.entry("GMOFH010", 22),
            java.util.Map.entry("GET-ME-OUT-OF-HERE", 21),
            java.util.Map.entry("WPD999", 20),
            java.util.Map.entry("WPD010", 19),
            java.util.Map.entry("WRITE-PROCTRAN-DB2", 18),
            java.util.Map.entry("WP999", 17),
            java.util.Map.entry("WP010", 16),
            java.util.Map.entry("WRITE-PROCTRAN", 15),
            java.util.Map.entry("WAD999", 14),
            java.util.Map.entry("WAD010", 13),
            java.util.Map.entry("WRITE-ACCOUNT-DB2", 12),
            java.util.Map.entry("FNA999", 11),
            java.util.Map.entry("FNA010", 10),
            java.util.Map.entry("FIND-NEXT-ACCOUNT", 9),
            java.util.Map.entry("DNC999", 8),
            java.util.Map.entry("DNC010", 7),
            java.util.Map.entry("DEQ-NAMED-COUNTER", 6),
            java.util.Map.entry("ENC999", 5),
            java.util.Map.entry("ENC010", 4),
            java.util.Map.entry("ENQ-NAMED-COUNTER", 3),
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

    private void in_CreaccDfhcommarea(CreaccDfhcommarea d, Storage s, int base) {
        if (d == null) {
            return;
        }
        Cobol.move(d.getSubpgmEyecatcher() == null ? "" : d.getSubpgmEyecatcher(), Field.alphanumeric(s, base + 0, 4, false), CS);
        Cobol.move(d.getSubpgmCustno() == null ? BigDecimal.ZERO : new BigDecimal(d.getSubpgmCustno().toString()), Field.zoned(s, base + 4, 10, 0, false, false, false), CS);
        Cobol.move(d.getSubpgmSortcode() == null ? BigDecimal.ZERO : new BigDecimal(d.getSubpgmSortcode().toString()), Field.zoned(s, base + 14, 6, 0, false, false, false), CS);
        Cobol.move(d.getSubpgmNumber() == null ? BigDecimal.ZERO : new BigDecimal(d.getSubpgmNumber().toString()), Field.zoned(s, base + 20, 8, 0, false, false, false), CS);
        Cobol.move(d.getSubpgmAccType() == null ? "" : d.getSubpgmAccType(), Field.alphanumeric(s, base + 28, 8, false), CS);
        Cobol.move(d.getSubpgmIntRt() == null ? BigDecimal.ZERO : new BigDecimal(d.getSubpgmIntRt().toString()), Field.zoned(s, base + 36, 6, 2, false, false, false), CS);
        Cobol.move(d.getSubpgmOpened() == null ? BigDecimal.ZERO : new BigDecimal(d.getSubpgmOpened().toString()), Field.zoned(s, base + 42, 8, 0, false, false, false), CS);
        Cobol.move(d.getSubpgmOverdrLim() == null ? BigDecimal.ZERO : new BigDecimal(d.getSubpgmOverdrLim().toString()), Field.zoned(s, base + 50, 8, 0, false, false, false), CS);
        Cobol.move(d.getSubpgmLastStmtDt() == null ? BigDecimal.ZERO : new BigDecimal(d.getSubpgmLastStmtDt().toString()), Field.zoned(s, base + 58, 8, 0, false, false, false), CS);
        Cobol.move(d.getSubpgmNextStmtDt() == null ? BigDecimal.ZERO : new BigDecimal(d.getSubpgmNextStmtDt().toString()), Field.zoned(s, base + 66, 8, 0, false, false, false), CS);
        Cobol.move(d.getSubpgmAvailBal() == null ? BigDecimal.ZERO : new BigDecimal(d.getSubpgmAvailBal().toString()), Field.zoned(s, base + 74, 12, 2, true, false, false), CS);
        Cobol.move(d.getSubpgmActBal() == null ? BigDecimal.ZERO : new BigDecimal(d.getSubpgmActBal().toString()), Field.zoned(s, base + 86, 12, 2, true, false, false), CS);
        Cobol.move(d.getSubpgmSuccess() == null ? "" : d.getSubpgmSuccess(), Field.alphanumeric(s, base + 98, 1, false), CS);
        Cobol.move(d.getSubpgmFailCode() == null ? "" : d.getSubpgmFailCode(), Field.alphanumeric(s, base + 99, 1, false), CS);
    }

    private void fill_CreaccDfhcommarea(CreaccDfhcommarea d, Storage s, int base) {
        d.setSubpgmEyecatcher(Cobol.text(Field.alphanumeric(s, base + 0, 4, false), CS));
        d.setSubpgmCustno(Cobol.num(Field.zoned(s, base + 4, 10, 0, false, false, false), CS).longValue());
        d.setSubpgmSortcode(Cobol.num(Field.zoned(s, base + 14, 6, 0, false, false, false), CS).intValue());
        d.setSubpgmNumber(Cobol.num(Field.zoned(s, base + 20, 8, 0, false, false, false), CS).intValue());
        d.setSubpgmAccType(Cobol.text(Field.alphanumeric(s, base + 28, 8, false), CS));
        d.setSubpgmIntRt(Cobol.num(Field.zoned(s, base + 36, 6, 2, false, false, false), CS));
        d.setSubpgmOpened(Cobol.num(Field.zoned(s, base + 42, 8, 0, false, false, false), CS).intValue());
        d.setSubpgmOverdrLim(Cobol.num(Field.zoned(s, base + 50, 8, 0, false, false, false), CS).intValue());
        d.setSubpgmLastStmtDt(Cobol.num(Field.zoned(s, base + 58, 8, 0, false, false, false), CS).intValue());
        d.setSubpgmNextStmtDt(Cobol.num(Field.zoned(s, base + 66, 8, 0, false, false, false), CS).intValue());
        d.setSubpgmAvailBal(Cobol.num(Field.zoned(s, base + 74, 12, 2, true, false, false), CS));
        d.setSubpgmActBal(Cobol.num(Field.zoned(s, base + 86, 12, 2, true, false, false), CS));
        d.setSubpgmSuccess(Cobol.text(Field.alphanumeric(s, base + 98, 1, false), CS));
        d.setSubpgmFailCode(Cobol.text(Field.alphanumeric(s, base + 99, 1, false), CS));
    }

    private CreaccDfhcommarea out_CreaccDfhcommarea(Storage s, int base) {
        CreaccDfhcommarea d = new CreaccDfhcommarea();
        fill_CreaccDfhcommarea(d, s, base);
        return d;
    }


    private final ControlRepository controlRepository;
    private final AccountRepository accountRepository;
    private final ProctranRepository proctranRepository;
    private final DatasetResolver datasets;
    private final CobolFiles files;
    private final MainframeClock clock;

    public CreaccService(ControlRepository controlRepository, AccountRepository accountRepository, ProctranRepository proctranRepository, DatasetResolver datasets, CobolFiles files, MainframeClock clock) {
        this.controlRepository = controlRepository;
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
        System.arraycopy(IMAGE_s_SQLCODE_DISPLAY, 0, s_SQLCODE_DISPLAY.bytes, 0, IMAGE_s_SQLCODE_DISPLAY.length);
        System.arraycopy(IMAGE_s_HOST_PROCTRAN_ROW, 0, s_HOST_PROCTRAN_ROW.bytes, 0, IMAGE_s_HOST_PROCTRAN_ROW.length);
        System.arraycopy(IMAGE_s_HOST_CONTROL_ROW, 0, s_HOST_CONTROL_ROW.bytes, 0, IMAGE_s_HOST_CONTROL_ROW.length);
        System.arraycopy(IMAGE_s_SQLCA, 0, s_SQLCA.bytes, 0, IMAGE_s_SQLCA.length);
        System.arraycopy(IMAGE_s_PROCTRAN_AREA, 0, s_PROCTRAN_AREA.bytes, 0, IMAGE_s_PROCTRAN_AREA.length);
        System.arraycopy(IMAGE_s_WS_CICS_WORK_AREA, 0, s_WS_CICS_WORK_AREA.bytes, 0, IMAGE_s_WS_CICS_WORK_AREA.length);
        System.arraycopy(IMAGE_s_OUTPUT_DATA, 0, s_OUTPUT_DATA.bytes, 0, IMAGE_s_OUTPUT_DATA.length);
        System.arraycopy(IMAGE_s_OUTPUTC_DATA, 0, s_OUTPUTC_DATA.bytes, 0, IMAGE_s_OUTPUTC_DATA.length);
        System.arraycopy(IMAGE_s_RETURN_DATA, 0, s_RETURN_DATA.bytes, 0, IMAGE_s_RETURN_DATA.length);
        System.arraycopy(IMAGE_s_CUSTOMER_KY, 0, s_CUSTOMER_KY.bytes, 0, IMAGE_s_CUSTOMER_KY.length);
        System.arraycopy(IMAGE_s_ACCOUNT_KY, 0, s_ACCOUNT_KY.bytes, 0, IMAGE_s_ACCOUNT_KY.length);
        System.arraycopy(IMAGE_s_NCS_ACC_NO_STUFF, 0, s_NCS_ACC_NO_STUFF.bytes, 0, IMAGE_s_NCS_ACC_NO_STUFF.length);
        System.arraycopy(IMAGE_s_WS_U_TIME, 0, s_WS_U_TIME.bytes, 0, IMAGE_s_WS_U_TIME.length);
        System.arraycopy(IMAGE_s_WS_ORIG_DATE, 0, s_WS_ORIG_DATE.bytes, 0, IMAGE_s_WS_ORIG_DATE.length);
        System.arraycopy(IMAGE_s_LEAP_YEAR, 0, s_LEAP_YEAR.bytes, 0, IMAGE_s_LEAP_YEAR.length);
        System.arraycopy(IMAGE_s_WS_ORIG_DATE_GRP_X, 0, s_WS_ORIG_DATE_GRP_X.bytes, 0, IMAGE_s_WS_ORIG_DATE_GRP_X.length);
        System.arraycopy(IMAGE_s_WS_STDT_X, 0, s_WS_STDT_X.bytes, 0, IMAGE_s_WS_STDT_X.length);
        System.arraycopy(IMAGE_s_WS_FUTURE_DATE, 0, s_WS_FUTURE_DATE.bytes, 0, IMAGE_s_WS_FUTURE_DATE.length);
        System.arraycopy(IMAGE_s_WS_FUTURE_CONV, 0, s_WS_FUTURE_CONV.bytes, 0, IMAGE_s_WS_FUTURE_CONV.length);
        System.arraycopy(IMAGE_s_NCS_ACC_NO_DISP, 0, s_NCS_ACC_NO_DISP.bytes, 0, IMAGE_s_NCS_ACC_NO_DISP.length);
        System.arraycopy(IMAGE_s_STORED_LST_STMT, 0, s_STORED_LST_STMT.bytes, 0, IMAGE_s_STORED_LST_STMT.length);
        System.arraycopy(IMAGE_s_STORED_NXT_STMT, 0, s_STORED_NXT_STMT.bytes, 0, IMAGE_s_STORED_NXT_STMT.length);
        System.arraycopy(IMAGE_s_WS_EIBTASKN12, 0, s_WS_EIBTASKN12.bytes, 0, IMAGE_s_WS_EIBTASKN12.length);
        System.arraycopy(IMAGE_s_ACCOUNT_KY3, 0, s_ACCOUNT_KY3.bytes, 0, IMAGE_s_ACCOUNT_KY3.length);
        System.arraycopy(IMAGE_s_INQCUST_COMMAREA, 0, s_INQCUST_COMMAREA.bytes, 0, IMAGE_s_INQCUST_COMMAREA.length);
        System.arraycopy(IMAGE_s_INQACCCU_COMMAREA, 0, s_INQACCCU_COMMAREA.bytes, 0, IMAGE_s_INQACCCU_COMMAREA.length);
        System.arraycopy(IMAGE_s_ACCOUNT_CONTROL, 0, s_ACCOUNT_CONTROL.bytes, 0, IMAGE_s_ACCOUNT_CONTROL.length);
        System.arraycopy(IMAGE_s_WS_TIME_DATA, 0, s_WS_TIME_DATA.bytes, 0, IMAGE_s_WS_TIME_DATA.length);
        System.arraycopy(IMAGE_s_ABNDINFO_REC, 0, s_ABNDINFO_REC.bytes, 0, IMAGE_s_ABNDINFO_REC.length);
        System.arraycopy(IMAGE_s_DFHCOMMAREA, 0, s_DFHCOMMAREA.bytes, 0, IMAGE_s_DFHCOMMAREA.length);
        System.arraycopy(IMAGE_s_DFHEIBLK, 0, s_DFHEIBLK.bytes, 0, IMAGE_s_DFHEIBLK.length);
        System.arraycopy(IMAGE_s_GG_RETURN_CODE, 0, s_GG_RETURN_CODE.bytes, 0, IMAGE_s_GG_RETURN_CODE.length);
        sysiderrRetry = new BigDecimal("0");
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
        procTranSortCode = new BigDecimal("0");
        procTranNumber = new BigDecimal("0");
        procTranRef = new BigDecimal("0");
        procTranType = "   ";
        procTranAmount = new BigDecimal("0");
        proctranRidfld = 0L;
        proctranRetry = new BigDecimal("0");
        wsExitRetryLoop = " ";
        wsEibrespDisplay = new BigDecimal("0");
        wsCustomerNoNum = new BigDecimal("0");
        fileRetry = new BigDecimal("0");
        accountEyeCatcher = "    ";
        accountType = "        ";
        customerEyecatcher = "    ";
        customerSortcode = new BigDecimal("0");
        customerName = "                                                            ";
        customerAddress = "                                                                                                                                                                ";
        customerCreditScore = new BigDecimal("0");
        returnDataEyecatcher = "    ";
        returnDataNumber = new BigDecimal("0");
        returnDataName = "                                                            ";
        returnDataAddress = "                                                                                                                                                                ";
        returnDataDateOfBirth = new BigDecimal("0");
        requiredCustNumber = new BigDecimal("0");
        requiredAccNumber = new BigDecimal("0");
        randomCustomer = new BigDecimal("0");
        highestCustNumber = new BigDecimal("0");
        exitVsamRead = "N";
        exitDb2Read = "N";
        wsVRetried = "N";
        wsDRetried = "N";
        wsError = "########################################";
        ncsAccNoActName = "CBSAACCT";
        ncsAccNoTestSort = "      ";
        ncsAccNoFill = "  ";
        ncsAccNoResp = "00";
        wsDispCustNoVal = new BigDecimal("0");
        wsAccRecLen = 0L;
        ncsUpdated = "N";
        dontCare = 0L;
        wsOrigDateDdX = "  ";
        wsOrigDateMmX = "  ";
        wsOrigDateYyyyX = "    ";
        wsStdt9Numeric = new BigDecimal("0");
        wsInteger = 0L;
        storedCustno = "          ";
        storedAcctype = "        ";
        storedAccno = "        ";
        stormDrainCondition = "                    ";
        accountControlEyeCatcher = "    ";
        accountControlSortCode = new BigDecimal("0");
        accountControlNumber = new BigDecimal("0");
        lastAccountNumber = new BigDecimal("0");
        accountControlSuccessFlag = " ";
        accountControlFailCode = " ";
        wsAbendPgm = "ABNDPROC";
        DC_30.reset();
        DC_28.reset();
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
            if (ca instanceof CreaccDfhcommarea x) {
                in_CreaccDfhcommarea(x, s_DFHCOMMAREA, 0);
                caBack = () -> fill_CreaccDfhcommarea(x, s_DFHCOMMAREA, 0);
                calen = DetCics.eibCalen(task, 100);
            } else if (ca instanceof AbndprocDfhcommarea x) {
                in_AbndprocDfhcommarea(x, s_DFHCOMMAREA, 0);
                caBack = () -> fill_AbndprocDfhcommarea(x, s_DFHCOMMAREA, 0);
                calen = DetCics.eibCalen(task, 681);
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

    public CreaccDfhcommarea handleLink(CreaccDfhcommarea request) {
        CicsTask.Region region = CicsTask.region();
        CicsTask task = region.linked("CREACC", request);
        region.run(task, "CREACC", this::runTask);
        return request;
    }

    public CreaccDfhcommarea handleLink(CreaccDfhcommarea request, byte[] area) {
        CicsTask.Region region = CicsTask.region();
        CicsTask task = region.linked("CREACC", request, area);
        region.run(task, "CREACC", this::runTask);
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
        enc010();
        dnc010();
        fna010();
        wad010();
        wp010();
        wpd010();
        gmofh010();
        cac010();
        cd010();
        atc010();
        ptd2010();
    }

    /** PREMIERE. */
    private void premiere() {

    }

    /** P010. */
    private void p010() {
        // MOVE SORTCODE TO REQUIRED-SORT-CODE REQUIRED-SORT-CODE2
        Cobol.move(sortcode, requiredSortCode, CS);
        BigDecimal requiredSortCode2 = Cobol.zoned(Cobol.num(sortcode, CS), 6, 0, false, false, CS);
        // MOVE ZERO TO ACCOUNT-NUMBER
        Cobol.moveFigurative(Figurative.ZEROS, accountNumber, CS);
        // INITIALIZE INQCUST-COMMAREA
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(inqcustCommarea.storage(), inqcustCommarea.offset() + 0, 4, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(inqcustCommarea.storage(), inqcustCommarea.offset() + 4, 6, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(inqcustCommarea.storage(), inqcustCommarea.offset() + 10, 10, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(inqcustCommarea.storage(), inqcustCommarea.offset() + 20, 60, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(inqcustCommarea.storage(), inqcustCommarea.offset() + 80, 160, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(inqcustCommarea.storage(), inqcustCommarea.offset() + 240, 2, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(inqcustCommarea.storage(), inqcustCommarea.offset() + 242, 2, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(inqcustCommarea.storage(), inqcustCommarea.offset() + 244, 4, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(inqcustCommarea.storage(), inqcustCommarea.offset() + 248, 3, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(inqcustCommarea.storage(), inqcustCommarea.offset() + 251, 2, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(inqcustCommarea.storage(), inqcustCommarea.offset() + 253, 2, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(inqcustCommarea.storage(), inqcustCommarea.offset() + 255, 4, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(inqcustCommarea.storage(), inqcustCommarea.offset() + 259, 1, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(inqcustCommarea.storage(), inqcustCommarea.offset() + 260, 1, false), CS);
        Cobol.moveFigurative(Figurative.LOW_VALUES, Field.group(inqcustCommarea.storage(), inqcustCommarea.offset() + 261, 8), CS);
        // MOVE COMM-CUSTNO IN DFHCOMMAREA TO INQCUST-CUSTNO
        Cobol.move(commCustno2, inqcustCustno, CS);
        // EXEC CICS LINK PROGRAM('INQCUST ') COMMAREA(INQCUST-COMMAREA) RESP(WS-CICS-RESP) END-EXEC
        Storage cw3 = Cobol.commarea(inqcustCommarea, 269);
        InqcustDfhcommarea ca2 = out_InqcustDfhcommarea(Cobol.commarea(inqcustCommarea, 269), 0);
        String lr1 = task.link("INQCUST ".strip(), ca2, 269, cw3.bytes);
        if ("NORMAL".equals(lr1)) {
            if (!task.linkAreaBack()) { in_InqcustDfhcommarea(ca2, cw3, 0); }
            Cobol.commareaBack(cw3, inqcustCommarea);
        }
        String exit4 = task.abendExit();
        if (exit4 != null) throw new IllegalStateException("a HANDLE exit in a program without HANDLE");
        if (task.ended()) throw abended();
        Cobol.store(eibresp, BigDecimal.valueOf(DetCics.resp(lr1)), false, CS);
        Cobol.store(eibresp2, BigDecimal.valueOf(task.transferResp2()), false, CS);
        Cobol.store(wsCicsResp, BigDecimal.valueOf(DetCics.resp(lr1)), false, CS);
        // IF EIBRESP IS NOT EQUAL TO DFHRESP(NORMAL) OR INQCUST-INQ-SUCCESS IS NOT EQUAL TO 'Y'
        if ((!(Cobol.num(eibresp, CS).compareTo(D0) == 0) || !(Cobol.compare(inqcustInqSuccess, "Y", CS) == 0))) {
            // MOVE 'N' TO COMM-SUCCESS IN DFHCOMMAREA
            Cobol.move("N", commSuccess2, CS);
            // MOVE '1' TO COMM-FAIL-CODE IN DFHCOMMAREA
            Cobol.move("1", commFailCode2, CS);
            // PERFORM GET-ME-OUT-OF-HERE
            gmofh010();
        }
        // PERFORM CUSTOMER-ACCOUNT-COUNT
        cac010();
        // IF WS-CICS-RESP IS NOT EQUAL TO DFHRESP(NORMAL)
        if (!(Cobol.num(wsCicsResp, CS).compareTo(D0) == 0)) {
            // DISPLAY 'Error counting accounts'
            Sysout.display("Error counting accounts");
            // MOVE 'N' to COMM-SUCCESS IN DFHCOMMAREA
            Cobol.move("N", commSuccess2, CS);
            // MOVE 'N' to COMM-SUCCESS IN INQACCCU-COMMAREA
            Cobol.move("N", commSuccess, CS);
            // MOVE '9' TO COMM-FAIL-CODE IN DFHCOMMAREA
            Cobol.move("9", commFailCode2, CS);
            // PERFORM GET-ME-OUT-OF-HERE
            gmofh010();
        }
        // IF COMM-SUCCESS IN INQACCCU-COMMAREA = 'N'
        if (Cobol.compare(commSuccess, "N", CS) == 0) {
            // DISPLAY 'Error counting accounts'
            Sysout.display("Error counting accounts");
            // MOVE 'N' to COMM-SUCCESS IN DFHCOMMAREA
            Cobol.move("N", commSuccess2, CS);
            // MOVE '9' TO COMM-FAIL-CODE IN DFHCOMMAREA
            Cobol.move("9", commFailCode2, CS);
            // PERFORM GET-ME-OUT-OF-HERE
            gmofh010();
        }
        // IF NUMBER-OF-ACCOUNTS IN INQACCCU-COMMAREA > 9
        if (Cobol.num(numberOfAccounts, CS).compareTo(D9) > 0) {
            // MOVE 'N' TO COMM-SUCCESS IN DFHCOMMAREA
            Cobol.move("N", commSuccess2, CS);
            // MOVE '8' TO COMM-FAIL-CODE IN DFHCOMMAREA
            Cobol.move("8", commFailCode2, CS);
            // PERFORM GET-ME-OUT-OF-HERE
            gmofh010();
        }
        // PERFORM ACCOUNT-TYPE-CHECK
        atc010();
        // IF COMM-SUCCESS OF DFHCOMMAREA = 'N'
        if (Cobol.compare(commSuccess2, "N", CS) == 0) {
            // PERFORM GET-ME-OUT-OF-HERE
            gmofh010();
        }
        // PERFORM ENQ-NAMED-COUNTER
        enc010();
        // PERFORM FIND-NEXT-ACCOUNT
        fna010();
        // PERFORM WRITE-ACCOUNT-DB2
        wad010();
        // PERFORM GET-ME-OUT-OF-HERE
        gmofh010();
    }

    /** P999. */
    private void p999() {
        // EXIT
    }

    /** ENQ-NAMED-COUNTER. */
    private void enqNamedCounter() {

    }

    /** ENC010. */
    private void enc010() {
        // MOVE SORTCODE TO NCS-ACC-NO-TEST-SORT
        ncsAccNoTestSort = Cobol.moveText(sortcode, 6, CS);
        // EXEC CICS ENQ RESOURCE(NCS-ACC-NO-NAME) LENGTH(16) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
        int[] enq5 = task.enqChecked("NCS-ACC-NO-NAME", false, Integer.valueOf(16), null);
        Cobol.store(eibresp, BigDecimal.valueOf(enq5[0]), false, CS);
        Cobol.store(eibresp2, BigDecimal.valueOf(enq5[1]), false, CS);
        Cobol.store(wsCicsResp, BigDecimal.valueOf(enq5[0]), false, CS);
        Cobol.store(wsCicsResp2, BigDecimal.valueOf(enq5[1]), false, CS);
        // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
        if (!(Cobol.num(wsCicsResp, CS).compareTo(D0) == 0)) {
            // MOVE 'N' TO COMM-SUCCESS IN DFHCOMMAREA
            Cobol.move("N", commSuccess2, CS);
            // MOVE '3' TO COMM-FAIL-CODE IN DFHCOMMAREA
            Cobol.move("3", commFailCode2, CS);
            // PERFORM GET-ME-OUT-OF-HERE
            gmofh010();
        }
    }

    /** ENC999. */
    private void enc999() {
        // EXIT
    }

    /** DEQ-NAMED-COUNTER. */
    private void deqNamedCounter() {

    }

    /** DNC010. */
    private void dnc010() {
        // MOVE SORTCODE TO NCS-ACC-NO-TEST-SORT
        ncsAccNoTestSort = Cobol.moveText(sortcode, 6, CS);
        // EXEC CICS DEQ RESOURCE(NCS-ACC-NO-NAME) LENGTH(16) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
        Cobol.store(eibresp, BigDecimal.valueOf(0), false, CS);
        Cobol.store(eibresp2, BigDecimal.valueOf(0), false, CS);
        Cobol.store(wsCicsResp, BigDecimal.valueOf(0), false, CS);
        Cobol.store(wsCicsResp2, BigDecimal.valueOf(0), false, CS);
        // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
        if (!(Cobol.num(wsCicsResp, CS).compareTo(D0) == 0)) {
            // MOVE 'N' TO COMM-SUCCESS IN DFHCOMMAREA
            Cobol.move("N", commSuccess2, CS);
            // MOVE '5' TO COMM-FAIL-CODE IN DFHCOMMAREA
            Cobol.move("5", commFailCode2, CS);
            // PERFORM GET-ME-OUT-OF-HERE
            gmofh010();
        }
    }

    /** DNC999. */
    private void dnc999() {
        // EXIT
    }

    /** FIND-NEXT-ACCOUNT. */
    private void findNextAccount() {

    }

    /** FNA010. */
    private void fna010() {
        // MOVE 1 TO NCS-ACC-NO-INC
        Cobol.move(D1, ncsAccNoInc, CS);
        // INITIALIZE OUTPUT-DATA
        pack_outputData();
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(outputData.storage(), outputData.offset() + 0, 4, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(outputData.storage(), outputData.offset() + 4, 10, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(outputData.storage(), outputData.offset() + 14, 6, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(outputData.storage(), outputData.offset() + 20, 8, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(outputData.storage(), outputData.offset() + 28, 8, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(outputData.storage(), outputData.offset() + 36, 6, 2, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(outputData.storage(), outputData.offset() + 42, 8, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(outputData.storage(), outputData.offset() + 50, 8, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(outputData.storage(), outputData.offset() + 58, 8, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(outputData.storage(), outputData.offset() + 66, 8, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(outputData.storage(), outputData.offset() + 74, 12, 2, true, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(outputData.storage(), outputData.offset() + 86, 12, 2, true, false, false), CS);
        unpack_outputData();
        // MOVE SPACES TO HV-CONTROL-NAME
        Cobol.moveFigurative(Figurative.SPACES, hvControlName, CS);
        // MOVE ZERO TO HV-CONTROL-VALUE-NUM
        Cobol.moveFigurative(Figurative.ZEROS, hvControlValueNum, CS);
        // MOVE SPACES TO HV-CONTROL-VALUE-STR
        Cobol.moveFigurative(Figurative.SPACES, hvControlValueStr, CS);
        // STRING REQUIRED-SORT-CODE DELIMITED BY SIZE '-' DELIMITED BY SIZE 'ACCOUNT-LAST' DELIMITED BY SIZE INTO HV-CONTROL-NAME
        Cobol.string(hvControlName, null, CS, Cobol.StringPart.size(requiredSortCode), Cobol.StringPart.size("-", CS), Cobol.StringPart.size("ACCOUNT-LAST", CS));
        // EXEC SQL SELECT CONTROL_NAME, CONTROL_VALUE_NUM, CONTROL_VALUE_STR INTO :HV-CONTROL-NAME, :HV-CONTROL-VALUE-NUM, :HV-CONTROL-VALUE-STR FROM CONTROL WH
        pack_sqlca();
        java.util.Map<String, Object> sqlParams6 = new java.util.HashMap<>();
        sqlParams6.put("hvControlName", DetSql.charIn(hvControlName, CS));
        java.util.Map<String, Object> sqlRow7 = DetSql.selectOne(sqlca, "CREACC:444", () -> controlRepository.selectL444Creacc(sqlParams6), CS);
        if (sqlRow7 != null) {
            DetSql.into(sqlca, sqlRow7, "XNX", new Field[] {hvControlName, hvControlValueNum, hvControlValueStr}, new Field[] {null, null, null}, null, CS);
        }
        unpack_sqlca();
        // IF SQLCODE IS NOT EQUAL TO ZERO
        if (!(sqlcode == 0L)) {
            // MOVE SQLCODE TO SQLCODE-DISPLAY
            Cobol.move(BigDecimal.valueOf(sqlcode), sqlcodeDisplay, CS);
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
            // PERFORM POPULATE-TIME-DATE2
            ptd2010();
            // MOVE WS-ORIG-DATE TO ABND-DATE
            Cobol.move(wsOrigDate, abndDate, CS);
            // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
            Cobol.string(abndTime, null, CS, Cobol.StringPart.size(wsTimeNowGrpHh), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(wsTimeNowGrpMm), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(wsTimeNowGrpMm));
            // MOVE WS-U-TIME TO ABND-UTIME-KEY
            Cobol.move(wsUTime, abndUtimeKey, CS);
            // MOVE 'HNCS' TO ABND-CODE
            Cobol.move("HNCS", abndCode, CS);
            // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
            DetCics.putText(abndProgram, "CREACC  ", CS);
            // MOVE SQLCODE-DISPLAY TO ABND-SQLCODE
            Cobol.move(sqlcodeDisplay, abndSqlcode, CS);
            // STRING 'FNAND010 - ACCOUNT NCS ' DELIMITED BY SIZE, NCS-ACC-NO-NAME DELIMITED BY SIZE, ' Cannot be accessed and DB2 SELECT failed.' DELIMITED BY SIZE,
            pack_ncsAccNoName();
            Cobol.string(abndFreeform, null, CS, Cobol.StringPart.size("FNAND010 - ACCOUNT NCS ", CS), Cobol.StringPart.size(ncsAccNoName), Cobol.StringPart.size(" Cannot be accessed and DB2 SELECT failed.", CS), Cobol.StringPart.size(" EIBRESP=", CS), Cobol.StringPart.size(abndRespcode), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(abndResp2code));
            unpack_ncsAccNoName();
            // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
            Storage cw10 = Cobol.commarea(abndinfoRec, 681);
            AbndprocDfhcommarea ca9 = out_AbndprocDfhcommarea(Cobol.commarea(abndinfoRec, 681), 0);
            String lr8 = task.link(wsAbendPgm.strip(), ca9, 681, cw10.bytes);
            if ("NORMAL".equals(lr8)) {
                if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca9, cw10, 0); }
                Cobol.commareaBack(cw10, abndinfoRec);
            }
            String exit11 = task.abendExit();
            if (exit11 != null) throw new IllegalStateException("a HANDLE exit in a program without HANDLE");
            if (task.ended()) throw abended();
            Cobol.store(eibresp, BigDecimal.valueOf(DetCics.resp(lr8)), false, CS);
            Cobol.store(eibresp2, BigDecimal.valueOf(task.transferResp2()), false, CS);
            if (DetCics.resp(lr8) != 0) {
                int to = condition(DetCics.condition(DetCics.resp(lr8)));
                if (to >= 0) throw new IllegalStateException("a HANDLE exit in a program without HANDLE");
            }
            // DISPLAY 'CREACC - ACCOUNT NCS ' NCS-ACC-NO-NAME ' CANNOT BE ACCESSED AND DB2 SELECT FAILED. SQLCODE=' SQLCODE-DISPLAY
            pack_ncsAccNoName();
            Sysout.display("CREACC - ACCOUNT NCS ", Cobol.displayText(ncsAccNoName, CS), " CANNOT BE ACCESSED AND DB2 SELECT FAILED. SQLCODE=", Cobol.displayText(sqlcodeDisplay, CS));
            unpack_ncsAccNoName();
            // EXEC CICS ABEND ABCODE('HNCS') NODUMP END-EXEC
            String exit12 = task.abend("HNCS".strip());
            if (exit12 == null) throw abended();
            if (true) throw new IllegalStateException("a HANDLE exit in a program without HANDLE");
        } else {
            // ADD 1 TO HV-CONTROL-VALUE-NUM GIVING COMM-NUMBER ACCOUNT-NUMBER REQUIRED-ACCT-NUMBER3 NCS-ACC-NO-VALUE HV-CONTROL-VALUE-NUM
            BigDecimal v13 = D1.add(Cobol.num(hvControlValueNum, CS));
            Cobol.store(commNumber, v13, false, CS);
            Cobol.store(accountNumber, v13, false, CS);
            Cobol.store(requiredAcctNumber3, v13, false, CS);
            Cobol.store(ncsAccNoValue, v13, false, CS);
            Cobol.store(hvControlValueNum, v13, false, CS);
            // EXEC SQL UPDATE CONTROL SET CONTROL_VALUE_NUM = :HV-CONTROL-VALUE-NUM WHERE (CONTROL_NAME = :HV-CONTROL-NAME) END-EXEC
            pack_sqlca();
            java.util.Map<String, Object> sqlParams14 = new java.util.HashMap<>();
            sqlParams14.put("hvControlValueNum", DetSql.numIn(hvControlValueNum, CS));
            sqlParams14.put("hvControlName", DetSql.charIn(hvControlName, CS));
            DetSql.update(sqlca, "CREACC:529", () -> controlRepository.updateL529Creacc(sqlParams14), true, CS);
            unpack_sqlca();
            // IF SQLCODE IS NOT EQUAL TO ZERO
            if (!(sqlcode == 0L)) {
                // MOVE SQLCODE TO SQLCODE-DISPLAY
                Cobol.move(BigDecimal.valueOf(sqlcode), sqlcodeDisplay, CS);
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
                // PERFORM POPULATE-TIME-DATE2
                ptd2010();
                // MOVE WS-ORIG-DATE TO ABND-DATE
                Cobol.move(wsOrigDate, abndDate, CS);
                // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
                Cobol.string(abndTime, null, CS, Cobol.StringPart.size(wsTimeNowGrpHh), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(wsTimeNowGrpMm), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(wsTimeNowGrpMm));
                // MOVE WS-U-TIME TO ABND-UTIME-KEY
                Cobol.move(wsUTime, abndUtimeKey, CS);
                // MOVE 'HNCS' TO ABND-CODE
                Cobol.move("HNCS", abndCode, CS);
                // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
                DetCics.putText(abndProgram, "CREACC  ", CS);
                // MOVE SQLCODE-DISPLAY TO ABND-SQLCODE
                Cobol.move(sqlcodeDisplay, abndSqlcode, CS);
                // STRING 'FNAND010(2) - ACCOUNT NCS ' DELIMITED BY SIZE, NCS-ACC-NO-NAME DELIMITED BY SIZE, ' Cannot be accessed and DB2 UPDATE failed.' DELIMITED BY SI
                pack_ncsAccNoName();
                Cobol.string(abndFreeform, null, CS, Cobol.StringPart.size("FNAND010(2) - ACCOUNT NCS ", CS), Cobol.StringPart.size(ncsAccNoName), Cobol.StringPart.size(" Cannot be accessed and DB2 UPDATE failed.", CS), Cobol.StringPart.size(" EIBRESP=", CS), Cobol.StringPart.size(abndRespcode), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(abndResp2code));
                unpack_ncsAccNoName();
                // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
                Storage cw17 = Cobol.commarea(abndinfoRec, 681);
                AbndprocDfhcommarea ca16 = out_AbndprocDfhcommarea(Cobol.commarea(abndinfoRec, 681), 0);
                String lr15 = task.link(wsAbendPgm.strip(), ca16, 681, cw17.bytes);
                if ("NORMAL".equals(lr15)) {
                    if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca16, cw17, 0); }
                    Cobol.commareaBack(cw17, abndinfoRec);
                }
                String exit18 = task.abendExit();
                if (exit18 != null) throw new IllegalStateException("a HANDLE exit in a program without HANDLE");
                if (task.ended()) throw abended();
                Cobol.store(eibresp, BigDecimal.valueOf(DetCics.resp(lr15)), false, CS);
                Cobol.store(eibresp2, BigDecimal.valueOf(task.transferResp2()), false, CS);
                if (DetCics.resp(lr15) != 0) {
                    int to = condition(DetCics.condition(DetCics.resp(lr15)));
                    if (to >= 0) throw new IllegalStateException("a HANDLE exit in a program without HANDLE");
                }
                // DISPLAY 'CREACC - ACCOUNT NCS ' NCS-ACC-NO-NAME ' CANNOT BE ACCESSED AND DB2 UPDATE FAILED. SQLCODE=' SQLCODE-DISPLAY
                pack_ncsAccNoName();
                Sysout.display("CREACC - ACCOUNT NCS ", Cobol.displayText(ncsAccNoName, CS), " CANNOT BE ACCESSED AND DB2 UPDATE FAILED. SQLCODE=", Cobol.displayText(sqlcodeDisplay, CS));
                unpack_ncsAccNoName();
                // EXEC CICS ABEND ABCODE('HNCS') NODUMP END-EXEC
                String exit19 = task.abend("HNCS".strip());
                if (exit19 == null) throw abended();
                if (true) throw new IllegalStateException("a HANDLE exit in a program without HANDLE");
            }
        }
        // MOVE NCS-ACC-NO-VALUE TO COMM-NUMBER ACCOUNT-NUMBER REQUIRED-ACCT-NUMBER3
        Cobol.move(ncsAccNoValue, commNumber, CS);
        Cobol.move(ncsAccNoValue, accountNumber, CS);
        Cobol.move(ncsAccNoValue, requiredAcctNumber3, CS);
        // MOVE SPACES TO HV-CONTROL-NAME
        Cobol.moveFigurative(Figurative.SPACES, hvControlName, CS);
        // MOVE ZERO TO HV-CONTROL-VALUE-NUM
        Cobol.moveFigurative(Figurative.ZEROS, hvControlValueNum, CS);
        // MOVE SPACES TO HV-CONTROL-VALUE-STR
        Cobol.moveFigurative(Figurative.SPACES, hvControlValueStr, CS);
        // STRING SORTCODE DELIMITED BY SIZE '-' DELIMITED BY SIZE 'ACCOUNT-COUNT' DELIMITED BY SIZE INTO HV-CONTROL-NAME
        Cobol.string(hvControlName, null, CS, Cobol.StringPart.size(sortcode), Cobol.StringPart.size("-", CS), Cobol.StringPart.size("ACCOUNT-COUNT", CS));
        // EXEC SQL SELECT CONTROL_NAME, CONTROL_VALUE_NUM, CONTROL_VALUE_STR INTO :HV-CONTROL-NAME, :HV-CONTROL-VALUE-NUM, :HV-CONTROL-VALUE-STR FROM CONTROL WH
        pack_sqlca();
        java.util.Map<String, Object> sqlParams20 = new java.util.HashMap<>();
        sqlParams20.put("hvControlName", DetSql.charIn(hvControlName, CS));
        java.util.Map<String, Object> sqlRow21 = DetSql.selectOne(sqlca, "CREACC:611", () -> controlRepository.selectL611Creacc(sqlParams20), CS);
        if (sqlRow21 != null) {
            DetSql.into(sqlca, sqlRow21, "XNX", new Field[] {hvControlName, hvControlValueNum, hvControlValueStr}, new Field[] {null, null, null}, null, CS);
        }
        unpack_sqlca();
        // IF SQLCODE IS NOT EQUAL TO ZERO
        if (!(sqlcode == 0L)) {
            // MOVE SQLCODE TO SQLCODE-DISPLAY
            Cobol.move(BigDecimal.valueOf(sqlcode), sqlcodeDisplay, CS);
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
            // PERFORM POPULATE-TIME-DATE2
            ptd2010();
            // MOVE WS-ORIG-DATE TO ABND-DATE
            Cobol.move(wsOrigDate, abndDate, CS);
            // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
            Cobol.string(abndTime, null, CS, Cobol.StringPart.size(wsTimeNowGrpHh), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(wsTimeNowGrpMm), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(wsTimeNowGrpMm));
            // MOVE WS-U-TIME TO ABND-UTIME-KEY
            Cobol.move(wsUTime, abndUtimeKey, CS);
            // MOVE 'HNCS' TO ABND-CODE
            Cobol.move("HNCS", abndCode, CS);
            // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
            DetCics.putText(abndProgram, "CREACC  ", CS);
            // MOVE SQLCODE-DISPLAY TO ABND-SQLCODE
            Cobol.move(sqlcodeDisplay, abndSqlcode, CS);
            // STRING 'FNAND010(3) - ACCOUNT NCS ' DELIMITED BY SIZE, NCS-ACC-NO-NAME DELIMITED BY SIZE, ' Cannot be accessed and DB2 SELECT failed.' DELIMITED BY SI
            pack_ncsAccNoName();
            Cobol.string(abndFreeform, null, CS, Cobol.StringPart.size("FNAND010(3) - ACCOUNT NCS ", CS), Cobol.StringPart.size(ncsAccNoName), Cobol.StringPart.size(" Cannot be accessed and DB2 SELECT failed.", CS), Cobol.StringPart.size(" EIBRESP=", CS), Cobol.StringPart.size(abndRespcode), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(abndResp2code));
            unpack_ncsAccNoName();
            // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
            Storage cw24 = Cobol.commarea(abndinfoRec, 681);
            AbndprocDfhcommarea ca23 = out_AbndprocDfhcommarea(Cobol.commarea(abndinfoRec, 681), 0);
            String lr22 = task.link(wsAbendPgm.strip(), ca23, 681, cw24.bytes);
            if ("NORMAL".equals(lr22)) {
                if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca23, cw24, 0); }
                Cobol.commareaBack(cw24, abndinfoRec);
            }
            String exit25 = task.abendExit();
            if (exit25 != null) throw new IllegalStateException("a HANDLE exit in a program without HANDLE");
            if (task.ended()) throw abended();
            Cobol.store(eibresp, BigDecimal.valueOf(DetCics.resp(lr22)), false, CS);
            Cobol.store(eibresp2, BigDecimal.valueOf(task.transferResp2()), false, CS);
            if (DetCics.resp(lr22) != 0) {
                int to = condition(DetCics.condition(DetCics.resp(lr22)));
                if (to >= 0) throw new IllegalStateException("a HANDLE exit in a program without HANDLE");
            }
            // DISPLAY 'CREACC - ACCOUNT NCS ' NCS-ACC-NO-NAME ' CANNOT BE ACCESSED AND DB2 SELECT FAILED. SQLCODE=' SQLCODE-DISPLAY
            pack_ncsAccNoName();
            Sysout.display("CREACC - ACCOUNT NCS ", Cobol.displayText(ncsAccNoName, CS), " CANNOT BE ACCESSED AND DB2 SELECT FAILED. SQLCODE=", Cobol.displayText(sqlcodeDisplay, CS));
            unpack_ncsAccNoName();
            // EXEC CICS ABEND ABCODE('HNCS') NODUMP END-EXEC
            String exit26 = task.abend("HNCS".strip());
            if (exit26 == null) throw abended();
            if (true) throw new IllegalStateException("a HANDLE exit in a program without HANDLE");
        } else {
            // ADD 1 TO HV-CONTROL-VALUE-NUM GIVING HV-CONTROL-VALUE-NUM
            BigDecimal v27 = D1.add(Cobol.num(hvControlValueNum, CS));
            Cobol.store(hvControlValueNum, v27, false, CS);
            // EXEC SQL UPDATE CONTROL SET CONTROL_VALUE_NUM = :HV-CONTROL-VALUE-NUM WHERE (CONTROL_NAME = :HV-CONTROL-NAME) END-EXEC
            pack_sqlca();
            java.util.Map<String, Object> sqlParams28 = new java.util.HashMap<>();
            sqlParams28.put("hvControlValueNum", DetSql.numIn(hvControlValueNum, CS));
            sqlParams28.put("hvControlName", DetSql.charIn(hvControlName, CS));
            DetSql.update(sqlca, "CREACC:694", () -> controlRepository.updateL694Creacc(sqlParams28), true, CS);
            unpack_sqlca();
            // IF SQLCODE IS NOT EQUAL TO ZERO
            if (!(sqlcode == 0L)) {
                // MOVE SQLCODE TO SQLCODE-DISPLAY
                Cobol.move(BigDecimal.valueOf(sqlcode), sqlcodeDisplay, CS);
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
                // PERFORM POPULATE-TIME-DATE2
                ptd2010();
                // MOVE WS-ORIG-DATE TO ABND-DATE
                Cobol.move(wsOrigDate, abndDate, CS);
                // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
                Cobol.string(abndTime, null, CS, Cobol.StringPart.size(wsTimeNowGrpHh), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(wsTimeNowGrpMm), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(wsTimeNowGrpMm));
                // MOVE WS-U-TIME TO ABND-UTIME-KEY
                Cobol.move(wsUTime, abndUtimeKey, CS);
                // MOVE 'HNCS' TO ABND-CODE
                Cobol.move("HNCS", abndCode, CS);
                // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
                DetCics.putText(abndProgram, "CREACC  ", CS);
                // MOVE SQLCODE-DISPLAY TO ABND-SQLCODE
                Cobol.move(sqlcodeDisplay, abndSqlcode, CS);
                // STRING 'FNAND010(4) - ACCOUNT NCS ' DELIMITED BY SIZE, NCS-ACC-NO-NAME DELIMITED BY SIZE, ' Cannot be accessed and DB2 UPDATE failed.' DELIMITED BY SI
                pack_ncsAccNoName();
                Cobol.string(abndFreeform, null, CS, Cobol.StringPart.size("FNAND010(4) - ACCOUNT NCS ", CS), Cobol.StringPart.size(ncsAccNoName), Cobol.StringPart.size(" Cannot be accessed and DB2 UPDATE failed.", CS), Cobol.StringPart.size(" EIBRESP=", CS), Cobol.StringPart.size(abndRespcode), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(abndResp2code));
                unpack_ncsAccNoName();
                // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
                Storage cw31 = Cobol.commarea(abndinfoRec, 681);
                AbndprocDfhcommarea ca30 = out_AbndprocDfhcommarea(Cobol.commarea(abndinfoRec, 681), 0);
                String lr29 = task.link(wsAbendPgm.strip(), ca30, 681, cw31.bytes);
                if ("NORMAL".equals(lr29)) {
                    if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca30, cw31, 0); }
                    Cobol.commareaBack(cw31, abndinfoRec);
                }
                String exit32 = task.abendExit();
                if (exit32 != null) throw new IllegalStateException("a HANDLE exit in a program without HANDLE");
                if (task.ended()) throw abended();
                Cobol.store(eibresp, BigDecimal.valueOf(DetCics.resp(lr29)), false, CS);
                Cobol.store(eibresp2, BigDecimal.valueOf(task.transferResp2()), false, CS);
                if (DetCics.resp(lr29) != 0) {
                    int to = condition(DetCics.condition(DetCics.resp(lr29)));
                    if (to >= 0) throw new IllegalStateException("a HANDLE exit in a program without HANDLE");
                }
                // DISPLAY 'CREACC - ACCOUNT NCS ' NCS-ACC-NO-NAME ' CANNOT BE ACCESSED AND DB2 UPDATE FAILED. SQLCODE=' SQLCODE-DISPLAY
                pack_ncsAccNoName();
                Sysout.display("CREACC - ACCOUNT NCS ", Cobol.displayText(ncsAccNoName, CS), " CANNOT BE ACCESSED AND DB2 UPDATE FAILED. SQLCODE=", Cobol.displayText(sqlcodeDisplay, CS));
                unpack_ncsAccNoName();
                // EXEC CICS ABEND ABCODE('HNCS') NODUMP END-EXEC
                String exit33 = task.abend("HNCS".strip());
                if (exit33 == null) throw abended();
                if (true) throw new IllegalStateException("a HANDLE exit in a program without HANDLE");
            }
        }
    }

    /** FNA999. */
    private void fna999() {
        // EXIT
    }

    /** WRITE-ACCOUNT-DB2. */
    private void writeAccountDb2() {

    }

    /** WAD010. */
    private void wad010() {
        // INITIALIZE HOST-ACCOUNT-ROW
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(hostAccountRow.storage(), hostAccountRow.offset() + 0, 4, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(hostAccountRow.storage(), hostAccountRow.offset() + 4, 10, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(hostAccountRow.storage(), hostAccountRow.offset() + 14, 6, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(hostAccountRow.storage(), hostAccountRow.offset() + 20, 8, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(hostAccountRow.storage(), hostAccountRow.offset() + 28, 8, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.packed(hostAccountRow.storage(), hostAccountRow.offset() + 36, 6, 2, true), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(hostAccountRow.storage(), hostAccountRow.offset() + 40, 10, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.binary(hostAccountRow.storage(), hostAccountRow.offset() + 50, 9, 0, true, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(hostAccountRow.storage(), hostAccountRow.offset() + 54, 10, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(hostAccountRow.storage(), hostAccountRow.offset() + 64, 10, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.packed(hostAccountRow.storage(), hostAccountRow.offset() + 74, 12, 2, true), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.packed(hostAccountRow.storage(), hostAccountRow.offset() + 81, 12, 2, true), CS);
        // MOVE 'ACCT' TO HV-ACCOUNT-EYECATCHER
        Cobol.move("ACCT", hvAccountEyecatcher, CS);
        // MOVE COMM-CUSTNO IN DFHCOMMAREA TO HV-ACCOUNT-CUST-NO
        Cobol.move(commCustno2, hvAccountCustNo, CS);
        // MOVE SORTCODE TO HV-ACCOUNT-SORTCODE
        Cobol.move(sortcode, hvAccountSortcode, CS);
        // MOVE NCS-ACC-NO-VALUE TO NCS-ACC-NO-DISP
        Cobol.move(ncsAccNoValue, ncsAccNoDisp, CS);
        // MOVE NCS-ACC-NO-DISP(9:8) TO HV-ACCOUNT-ACC-NO
        Cobol.move(ncsAccNoDisp.ref(9, Integer.valueOf(8)), hvAccountAccNo, CS);
        // MOVE COMM-ACC-TYPE IN DFHCOMMAREA TO HV-ACCOUNT-ACC-TYPE
        Cobol.move(commAccType2, hvAccountAccType, CS);
        // MOVE COMM-INT-RT TO HV-ACCOUNT-INT-RATE
        Cobol.move(commIntRt, hvAccountIntRate, CS);
        // MOVE COMM-OVERDR-LIM TO HV-ACCOUNT-OVERDRAFT-LIM
        Cobol.move(commOverdrLim, hvAccountOverdraftLim, CS);
        // MOVE COMM-AVAIL-BAL IN DFHCOMMAREA TO HV-ACCOUNT-AVAIL-BAL
        Cobol.move(commAvailBal2, hvAccountAvailBal, CS);
        // MOVE COMM-ACT-BAL TO HV-ACCOUNT-ACTUAL-BAL
        Cobol.move(commActBal, hvAccountActualBal, CS);
        // PERFORM CALCULATE-DATES
        cd010();
        // STRING WS-ORIG-DATE-YYYY DELIMITED BY SIZE, WS-ORIG-DATE-MM DELIMITED BY SIZE, WS-ORIG-DATE-DD DELIMITED BY SIZE INTO WS-STDT-X
        Cobol.string(wsStdtX, null, CS, Cobol.StringPart.size(wsOrigDateYyyy), Cobol.StringPart.size(wsOrigDateMm), Cobol.StringPart.size(wsOrigDateDd));
        // MOVE WS-STDT-9-NUM TO WS-STDT-9-NUMERIC
        wsStdt9Numeric = Cobol.zoned(Cobol.num(wsStdt9Num, CS), 8, 0, false, false, CS);
        // COMPUTE WS-INTEGER = FUNCTION INTEGER-OF-DATE(WS-STDT-9-NUMERIC)
        BigDecimal v34 = Funcs.integerOfDate(wsStdt9Numeric);
        wsInteger = Cobol.binary(v34, 9, true, false, CS);
        // COMPUTE WS-INTEGER = WS-INTEGER + 30
        BigDecimal v35 = Cobol.add(BigDecimal.valueOf(wsInteger), DC_30);
        wsInteger = Cobol.binary(v35, 9, true, false, CS);
        // COMPUTE WS-FUTURE-DATE = FUNCTION DATE-OF-INTEGER (WS-INTEGER)
        BigDecimal v36 = Funcs.dateOfInteger(BigDecimal.valueOf(wsInteger));
        Cobol.store(wsFutureDate, v36, false, CS);
        // MOVE WS-FUTURE-DATE TO WS-FUT-9
        Cobol.move(wsFutureDate, wsFut9, CS);
        // MOVE WS-FUT-X-YY TO HV-ACCOUNT-NEXT-STMT-YEAR
        Cobol.move(wsFutXYy, hvAccountNextStmtYear, CS);
        // MOVE '.' TO HV-ACCOUNT-NEXT-STMT-DELIM2
        Cobol.move(".", hvAccountNextStmtDelim2, CS);
        // MOVE WS-FUT-X-MM TO HV-ACCOUNT-NEXT-STMT-MONTH
        Cobol.move(wsFutXMm, hvAccountNextStmtMonth, CS);
        // MOVE '.' TO HV-ACCOUNT-NEXT-STMT-DELIM1
        Cobol.move(".", hvAccountNextStmtDelim1, CS);
        // MOVE WS-FUT-X-DD TO HV-ACCOUNT-NEXT-STMT-DAY
        Cobol.move(wsFutXDd, hvAccountNextStmtDay, CS);
        // EXEC SQL INSERT INTO ACCOUNT (ACCOUNT_EYECATCHER, ACCOUNT_CUSTOMER_NUMBER, ACCOUNT_SORTCODE, ACCOUNT_NUMBER, ACCOUNT_TYPE, ACCOUNT_INTEREST_RATE, ACCO
        pack_sqlca();
        java.util.Map<String, Object> sqlParams37 = new java.util.HashMap<>();
        sqlParams37.put("hvAccountEyecatcher", DetSql.charIn(hvAccountEyecatcher, CS));
        sqlParams37.put("hvAccountCustNo", DetSql.charIn(hvAccountCustNo, CS));
        sqlParams37.put("hvAccountSortcode", DetSql.charIn(hvAccountSortcode, CS));
        sqlParams37.put("hvAccountAccNo", DetSql.charIn(hvAccountAccNo, CS));
        sqlParams37.put("hvAccountAccType", DetSql.charIn(hvAccountAccType, CS));
        sqlParams37.put("hvAccountIntRate", DetSql.numIn(hvAccountIntRate, CS));
        sqlParams37.put("hvAccountOpened", DetSql.charIn(hvAccountOpened, CS));
        sqlParams37.put("hvAccountOverdraftLim", DetSql.numIn(hvAccountOverdraftLim, CS));
        sqlParams37.put("hvAccountLastStmt", DetSql.charIn(hvAccountLastStmt, CS));
        sqlParams37.put("hvAccountNextStmt", DetSql.charIn(hvAccountNextStmt, CS));
        sqlParams37.put("hvAccountAvailBal", DetSql.numIn(hvAccountAvailBal, CS));
        sqlParams37.put("hvAccountActualBal", DetSql.numIn(hvAccountActualBal, CS));
        DetSql.update(sqlca, "CREACC:826", () -> accountRepository.insertL826Creacc(sqlParams37), false, CS);
        unpack_sqlca();
        // IF SQLCODE NOT = 0
        if (!(sqlcode == 0L)) {
            // MOVE SQLCODE TO SQLCODE-DISPLAY
            Cobol.move(BigDecimal.valueOf(sqlcode), sqlcodeDisplay, CS);
            // MOVE 'N' TO COMM-SUCCESS IN DFHCOMMAREA
            Cobol.move("N", commSuccess2, CS);
            // MOVE '7' TO COMM-FAIL-CODE IN DFHCOMMAREA
            Cobol.move("7", commFailCode2, CS);
            // PERFORM DEQ-NAMED-COUNTER
            dnc010();
            // MOVE SQLCODE TO SQLCODE-DISPLAY
            Cobol.move(BigDecimal.valueOf(sqlcode), sqlcodeDisplay, CS);
            // PERFORM GET-ME-OUT-OF-HERE
            gmofh010();
        }
        // MOVE HV-ACCOUNT-SORTCODE TO STORED-SORTCODE
        String storedSortcode = Cobol.moveText(hvAccountSortcode, 6, CS);
        // MOVE HV-ACCOUNT-ACC-NO TO STORED-ACCNO
        storedAccno = Cobol.moveText(hvAccountAccNo, 8, CS);
        // MOVE HV-ACCOUNT-CUST-NO TO STORED-CUSTNO
        storedCustno = Cobol.moveText(hvAccountCustNo, 10, CS);
        // MOVE HV-ACCOUNT-ACC-TYPE TO STORED-ACCTYPE
        storedAcctype = Cobol.moveText(hvAccountAccType, 8, CS);
        // MOVE HV-ACCOUNT-LAST-STMT(1:2) TO STORED-LST-STMT(1:2)
        Cobol.move(hvAccountLastStmt.ref(1, Integer.valueOf(2)), storedLstStmt.ref(1, Integer.valueOf(2)), CS);
        // MOVE HV-ACCOUNT-LAST-STMT(4:2) TO STORED-LST-STMT(3:2)
        Cobol.move(hvAccountLastStmt.ref(4, Integer.valueOf(2)), storedLstStmt.ref(3, Integer.valueOf(2)), CS);
        // MOVE HV-ACCOUNT-LAST-STMT(7:4) TO STORED-LST-STMT(5:4)
        Cobol.move(hvAccountLastStmt.ref(7, Integer.valueOf(4)), storedLstStmt.ref(5, Integer.valueOf(4)), CS);
        // MOVE HV-ACCOUNT-NEXT-STMT(1:2) TO STORED-NXT-STMT(1:2)
        Cobol.move(hvAccountNextStmt.ref(1, Integer.valueOf(2)), storedNxtStmt.ref(1, Integer.valueOf(2)), CS);
        // MOVE HV-ACCOUNT-NEXT-STMT(4:2) TO STORED-NXT-STMT(3:2)
        Cobol.move(hvAccountNextStmt.ref(4, Integer.valueOf(2)), storedNxtStmt.ref(3, Integer.valueOf(2)), CS);
        // MOVE HV-ACCOUNT-NEXT-STMT(7:4) TO STORED-NXT-STMT(5:4)
        Cobol.move(hvAccountNextStmt.ref(7, Integer.valueOf(4)), storedNxtStmt.ref(5, Integer.valueOf(4)), CS);
        // PERFORM WRITE-PROCTRAN
        wp010();
        // PERFORM DEQ-NAMED-COUNTER
        dnc010();
        // MOVE HV-ACCOUNT-SORTCODE TO COMM-SORTCODE
        Cobol.move(hvAccountSortcode, commSortcode, CS);
        // MOVE HV-ACCOUNT-ACC-NO TO COMM-NUMBER
        Cobol.move(hvAccountAccNo, commNumber, CS);
        // MOVE HV-ACCOUNT-OPENED-DAY(1:2) TO COMM-OPENED IN DFHCOMMAREA(1:2)
        Cobol.move(hvAccountOpenedDay.ref(1, Integer.valueOf(2)), commOpened2.ref(1, Integer.valueOf(2)), CS);
        // MOVE HV-ACCOUNT-OPENED-MONTH(1:2) TO COMM-OPENED IN DFHCOMMAREA(3:2)
        Cobol.move(hvAccountOpenedMonth.ref(1, Integer.valueOf(2)), commOpened2.ref(3, Integer.valueOf(2)), CS);
        // MOVE HV-ACCOUNT-OPENED-YEAR(1:4) TO COMM-OPENED IN DFHCOMMAREA(5:4)
        Cobol.move(hvAccountOpenedYear.ref(1, Integer.valueOf(4)), commOpened2.ref(5, Integer.valueOf(4)), CS);
        // MOVE HV-ACCOUNT-LAST-STMT-DAY(1:2) TO COMM-LAST-STMT-DT IN DFHCOMMAREA(1:2)
        Cobol.move(hvAccountLastStmtDay.ref(1, Integer.valueOf(2)), commLastStmtDt2.ref(1, Integer.valueOf(2)), CS);
        // MOVE HV-ACCOUNT-LAST-STMT-MONTH(1:2) TO COMM-LAST-STMT-DT IN DFHCOMMAREA(3:2)
        Cobol.move(hvAccountLastStmtMonth.ref(1, Integer.valueOf(2)), commLastStmtDt2.ref(3, Integer.valueOf(2)), CS);
        // MOVE HV-ACCOUNT-LAST-STMT-YEAR(1:4) TO COMM-LAST-STMT-DT IN DFHCOMMAREA(5:4)
        Cobol.move(hvAccountLastStmtYear.ref(1, Integer.valueOf(4)), commLastStmtDt2.ref(5, Integer.valueOf(4)), CS);
        // MOVE HV-ACCOUNT-NEXT-STMT-DAY(1:2) TO COMM-NEXT-STMT-DT IN DFHCOMMAREA(1:2)
        Cobol.move(hvAccountNextStmtDay.ref(1, Integer.valueOf(2)), commNextStmtDt2.ref(1, Integer.valueOf(2)), CS);
        // MOVE HV-ACCOUNT-NEXT-STMT-MONTH(1:2) TO COMM-NEXT-STMT-DT IN DFHCOMMAREA(3:2)
        Cobol.move(hvAccountNextStmtMonth.ref(1, Integer.valueOf(2)), commNextStmtDt2.ref(3, Integer.valueOf(2)), CS);
        // MOVE HV-ACCOUNT-NEXT-STMT-YEAR(1:4) TO COMM-NEXT-STMT-DT IN DFHCOMMAREA(5:4)
        Cobol.move(hvAccountNextStmtYear.ref(1, Integer.valueOf(4)), commNextStmtDt2.ref(5, Integer.valueOf(4)), CS);
        // MOVE 'ACCT' TO COMM-EYECATCHER
        Cobol.move("ACCT", commEyecatcher, CS);
        // MOVE 'Y' TO COMM-SUCCESS IN DFHCOMMAREA
        Cobol.move("Y", commSuccess2, CS);
        // MOVE ' ' TO COMM-FAIL-CODE IN DFHCOMMAREA
        Cobol.move(" ", commFailCode2, CS);
    }

    /** WAD999. */
    private void wad999() {
        // EXIT
    }

    /** WRITE-PROCTRAN. */
    private void writeProctran() {

    }

    /** WP010. */
    private void wp010() {
        // PERFORM WRITE-PROCTRAN-DB2
        wpd010();
    }

    /** WP999. */
    private void wp999() {
        // EXIT
    }

    /** WRITE-PROCTRAN-DB2. */
    private void writeProctranDb2() {

    }

    /** WPD010. */
    private void wpd010() {
        // INITIALIZE HOST-PROCTRAN-ROW
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(hostProctranRow.storage(), hostProctranRow.offset() + 0, 4, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(hostProctranRow.storage(), hostProctranRow.offset() + 4, 6, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(hostProctranRow.storage(), hostProctranRow.offset() + 10, 8, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(hostProctranRow.storage(), hostProctranRow.offset() + 18, 10, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(hostProctranRow.storage(), hostProctranRow.offset() + 28, 6, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(hostProctranRow.storage(), hostProctranRow.offset() + 34, 12, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(hostProctranRow.storage(), hostProctranRow.offset() + 46, 3, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(hostProctranRow.storage(), hostProctranRow.offset() + 49, 40, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.packed(hostProctranRow.storage(), hostProctranRow.offset() + 89, 12, 2, true), CS);
        // INITIALIZE WS-EIBTASKN12
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(wsEibtaskn12.storage(), wsEibtaskn12.offset() + 0, 12, 0, false, false, false), CS);
        // MOVE 'PRTR' TO HV-PROCTRAN-EYECATCHER
        Cobol.move("PRTR", hvProctranEyecatcher, CS);
        // MOVE SORTCODE TO HV-PROCTRAN-SORT-CODE
        Cobol.move(sortcode, hvProctranSortCode, CS);
        // MOVE STORED-ACCNO TO HV-PROCTRAN-ACC-NUMBER
        Cobol.move(storedAccno, hvProctranAccNumber, CS);
        // MOVE EIBTASKN TO WS-EIBTASKN12
        Cobol.move(eibtaskn, wsEibtaskn12, CS);
        // MOVE WS-EIBTASKN12 TO HV-PROCTRAN-REF
        Cobol.move(wsEibtaskn12, hvProctranRef, CS);
        // EXEC CICS ASKTIME ABSTIME(WS-U-TIME) END-EXEC
        Cobol.store(wsUTime, BigDecimal.valueOf(task.asktime()), false, CS);
        // EXEC CICS FORMATTIME ABSTIME(WS-U-TIME) DDMMYYYY(WS-ORIG-DATE) TIME(HV-PROCTRAN-TIME) DATESEP('.') END-EXEC
        Cobol.move(CicsTask.formatDate(Cobol.num(wsUTime, CS).longValue(), "DDMMYYYY", "."), wsOrigDate, CS);
        Cobol.move(CicsTask.formatTime(Cobol.num(wsUTime, CS).longValue(), ""), hvProctranTime, CS);
        // MOVE WS-ORIG-DATE TO WS-ORIG-DATE-GRP-X
        pack_wsOrigDateGrpX();
        Cobol.move(wsOrigDate, wsOrigDateGrpX, CS);
        unpack_wsOrigDateGrpX();
        // MOVE WS-ORIG-DATE-GRP-X TO HV-PROCTRAN-DATE
        pack_wsOrigDateGrpX();
        Cobol.move(wsOrigDateGrpX, hvProctranDate, CS);
        // MOVE STORED-CUSTNO TO HV-PROCTRAN-DESC(1:10)
        Cobol.move(storedCustno, hvProctranDesc.ref(1, Integer.valueOf(10)), CS);
        // MOVE STORED-ACCTYPE TO HV-PROCTRAN-DESC(11:8)
        Cobol.move(storedAcctype, hvProctranDesc.ref(11, Integer.valueOf(8)), CS);
        // MOVE STORED-LST-STMT TO HV-PROCTRAN-DESC(19:8)
        Cobol.move(storedLstStmt, hvProctranDesc.ref(19, Integer.valueOf(8)), CS);
        // MOVE STORED-NXT-STMT TO HV-PROCTRAN-DESC(27:8)
        Cobol.move(storedNxtStmt, hvProctranDesc.ref(27, Integer.valueOf(8)), CS);
        // MOVE SPACES TO HV-PROCTRAN-DESC(35:6)
        Cobol.moveFigurative(Figurative.SPACES, hvProctranDesc.ref(35, Integer.valueOf(6)), CS);
        // MOVE 'OCA' TO HV-PROCTRAN-TYPE
        Cobol.move("OCA", hvProctranType, CS);
        // MOVE 0 TO HV-PROCTRAN-AMOUNT
        Cobol.move(D0, hvProctranAmount, CS);
        // EXEC SQL INSERT INTO PROCTRAN ( PROCTRAN_EYECATCHER, PROCTRAN_SORTCODE, PROCTRAN_NUMBER, PROCTRAN_DATE, PROCTRAN_TIME, PROCTRAN_REF, PROCTRAN_TYPE, PR
        pack_sqlca();
        java.util.Map<String, Object> sqlParams38 = new java.util.HashMap<>();
        sqlParams38.put("hvProctranEyecatcher", DetSql.charIn(hvProctranEyecatcher, CS));
        sqlParams38.put("hvProctranSortCode", DetSql.charIn(hvProctranSortCode, CS));
        sqlParams38.put("hvProctranAccNumber", DetSql.charIn(hvProctranAccNumber, CS));
        sqlParams38.put("hvProctranDate", DetSql.charIn(hvProctranDate, CS));
        sqlParams38.put("hvProctranTime", DetSql.charIn(hvProctranTime, CS));
        sqlParams38.put("hvProctranRef", DetSql.charIn(hvProctranRef, CS));
        sqlParams38.put("hvProctranType", DetSql.charIn(hvProctranType, CS));
        sqlParams38.put("hvProctranDesc", DetSql.charIn(hvProctranDesc, CS));
        sqlParams38.put("hvProctranAmount", DetSql.numIn(hvProctranAmount, CS));
        DetSql.update(sqlca, "CREACC:969", () -> proctranRepository.insertL969Creacc(sqlParams38), false, CS);
        unpack_sqlca();
        // IF SQLCODE NOT = 0
        if (!(sqlcode == 0L)) {
            // DISPLAY 'In CREACC (WPD010) ' 'UNABLE TO WRITE TO PROCTRAN ROW DATASTORE' ' RESP CODE=' WS-CICS-RESP, ' RESP2=' WS-CICS-RESP2 'WITH THE FOLLOWING DATA
            Sysout.display("In CREACC (WPD010) ", "UNABLE TO WRITE TO PROCTRAN ROW DATASTORE", " RESP CODE=", Cobol.displayText(wsCicsResp, CS), " RESP2=", Cobol.displayText(wsCicsResp2, CS), "WITH THE FOLLOWING DATA:", Cobol.displayText(hostProctranRow, CS));
            // PERFORM DEQ-NAMED-COUNTER
            dnc010();
            // MOVE SQLCODE TO SQLCODE-DISPLAY
            Cobol.move(BigDecimal.valueOf(sqlcode), sqlcodeDisplay, CS);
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
            // PERFORM POPULATE-TIME-DATE2
            ptd2010();
            // MOVE WS-ORIG-DATE TO ABND-DATE
            Cobol.move(wsOrigDate, abndDate, CS);
            // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
            Cobol.string(abndTime, null, CS, Cobol.StringPart.size(wsTimeNowGrpHh), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(wsTimeNowGrpMm), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(wsTimeNowGrpMm));
            // MOVE WS-U-TIME TO ABND-UTIME-KEY
            Cobol.move(wsUTime, abndUtimeKey, CS);
            // MOVE 'HWPT' TO ABND-CODE
            Cobol.move("HWPT", abndCode, CS);
            // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
            DetCics.putText(abndProgram, "CREACC  ", CS);
            // MOVE SQLCODE-DISPLAY TO ABND-SQLCODE
            Cobol.move(sqlcodeDisplay, abndSqlcode, CS);
            // STRING 'WPD010 - PROCTRAN DB2 INSERT issue.' DELIMITED BY SIZE, ' EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY
            Cobol.string(abndFreeform, null, CS, Cobol.StringPart.size("WPD010  - PROCTRAN DB2 INSERT issue.", CS), Cobol.StringPart.size(" EIBRESP=", CS), Cobol.StringPart.size(abndRespcode), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(abndResp2code));
            // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
            Storage cw41 = Cobol.commarea(abndinfoRec, 681);
            AbndprocDfhcommarea ca40 = out_AbndprocDfhcommarea(Cobol.commarea(abndinfoRec, 681), 0);
            String lr39 = task.link(wsAbendPgm.strip(), ca40, 681, cw41.bytes);
            if ("NORMAL".equals(lr39)) {
                if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca40, cw41, 0); }
                Cobol.commareaBack(cw41, abndinfoRec);
            }
            String exit42 = task.abendExit();
            if (exit42 != null) throw new IllegalStateException("a HANDLE exit in a program without HANDLE");
            if (task.ended()) throw abended();
            Cobol.store(eibresp, BigDecimal.valueOf(DetCics.resp(lr39)), false, CS);
            Cobol.store(eibresp2, BigDecimal.valueOf(task.transferResp2()), false, CS);
            if (DetCics.resp(lr39) != 0) {
                int to = condition(DetCics.condition(DetCics.resp(lr39)));
                if (to >= 0) throw new IllegalStateException("a HANDLE exit in a program without HANDLE");
            }
            // EXEC CICS ABEND ABCODE ('HWPT') END-EXEC
            String exit43 = task.abend("HWPT".strip());
            if (exit43 == null) throw abended();
            if (true) throw new IllegalStateException("a HANDLE exit in a program without HANDLE");
        }
    }

    /** WPD999. */
    private void wpd999() {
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

    /** CUSTOMER-ACCOUNT-COUNT. */
    private void customerAccountCount() {

    }

    /** CAC010. */
    private void cac010() {
        // MOVE 20 TO NUMBER-OF-ACCOUNTS IN INQACCCU-COMMAREA
        Cobol.move(D20, numberOfAccounts, CS);
        // MOVE COMM-CUSTNO IN DFHCOMMAREA TO CUSTOMER-NUMBER IN INQACCCU-COMMAREA
        Cobol.move(commCustno2, customerNumber2, CS);
        // SET COMM-PCB-POINTER TO NULL
        Cobol.moveFigurative(Figurative.LOW_VALUES, commPcbPointer, CS);
        // EXEC CICS LINK PROGRAM('INQACCCU') COMMAREA(INQACCCU-COMMAREA) RESP(WS-CICS-RESP) SYNCONRETURN END-EXEC
        Storage cw46 = Cobol.commarea(inqacccuCommarea, 1985);
        InqacccuDfhcommarea ca45 = out_InqacccuDfhcommarea(Cobol.commarea(inqacccuCommarea, 1985), 0);
        String lr44 = task.link("INQACCCU".strip(), ca45, 1985, cw46.bytes);
        if ("NORMAL".equals(lr44)) {
            if (!task.linkAreaBack()) { in_InqacccuDfhcommarea(ca45, cw46, 0); }
            Cobol.commareaBack(cw46, inqacccuCommarea);
        }
        String exit47 = task.abendExit();
        if (exit47 != null) throw new IllegalStateException("a HANDLE exit in a program without HANDLE");
        if (task.ended()) throw abended();
        Cobol.store(eibresp, BigDecimal.valueOf(DetCics.resp(lr44)), false, CS);
        Cobol.store(eibresp2, BigDecimal.valueOf(task.transferResp2()), false, CS);
        Cobol.store(wsCicsResp, BigDecimal.valueOf(DetCics.resp(lr44)), false, CS);
    }

    /** CAC999. */
    private void cac999() {
        // EXIT
    }

    /** CALCULATE-DATES. */
    private void calculateDates() {

    }

    /** CD010. */
    private void cd010() {
        // EXEC CICS ASKTIME ABSTIME(WS-U-TIME) END-EXEC
        Cobol.store(wsUTime, BigDecimal.valueOf(task.asktime()), false, CS);
        // EXEC CICS FORMATTIME ABSTIME(WS-U-TIME) DDMMYYYY(WS-ORIG-DATE) TIME(PROC-TRAN-TIME OF PROCTRAN-AREA) DATESEP END-EXEC
        Cobol.move(CicsTask.formatDate(Cobol.num(wsUTime, CS).longValue(), "DDMMYYYY", "/"), wsOrigDate, CS);
        Cobol.move(CicsTask.formatTime(Cobol.num(wsUTime, CS).longValue(), ""), procTranTime, CS);
        // STRING WS-ORIG-DATE-YYYY DELIMITED BY SIZE, WS-ORIG-DATE-MM DELIMITED BY SIZE, WS-ORIG-DATE-DD DELIMITED BY SIZE INTO WS-STDT-X
        Cobol.string(wsStdtX, null, CS, Cobol.StringPart.size(wsOrigDateYyyy), Cobol.StringPart.size(wsOrigDateMm), Cobol.StringPart.size(wsOrigDateDd));
        // MOVE WS-STDT-9-NUM TO WS-STDT-9-NUMERIC
        wsStdt9Numeric = Cobol.zoned(Cobol.num(wsStdt9Num, CS), 8, 0, false, false, CS);
        // COMPUTE WS-INTEGER = FUNCTION INTEGER-OF-DATE(WS-STDT-9-NUMERIC)
        BigDecimal v48 = Funcs.integerOfDate(wsStdt9Numeric);
        wsInteger = Cobol.binary(v48, 9, true, false, CS);
        // EVALUATE WS-ORIG-DATE-MM
        if ((Cobol.cmpNum(wsOrigDateMm, CS).compareTo(D1) == 0) || (Cobol.cmpNum(wsOrigDateMm, CS).compareTo(D3) == 0) || (Cobol.cmpNum(wsOrigDateMm, CS).compareTo(D5) == 0) || (Cobol.cmpNum(wsOrigDateMm, CS).compareTo(D7) == 0) || (Cobol.cmpNum(wsOrigDateMm, CS).compareTo(D8) == 0) || (Cobol.cmpNum(wsOrigDateMm, CS).compareTo(D10) == 0) || (Cobol.cmpNum(wsOrigDateMm, CS).compareTo(D12) == 0)) {
            // COMPUTE WS-INTEGER = WS-INTEGER + 30
            BigDecimal v49 = Cobol.add(BigDecimal.valueOf(wsInteger), DC_30);
            wsInteger = Cobol.binary(v49, 9, true, false, CS);
        } else if ((Cobol.cmpNum(wsOrigDateMm, CS).compareTo(D9) == 0) || (Cobol.cmpNum(wsOrigDateMm, CS).compareTo(D4) == 0) || (Cobol.cmpNum(wsOrigDateMm, CS).compareTo(D6) == 0) || (Cobol.cmpNum(wsOrigDateMm, CS).compareTo(D11) == 0)) {
            // COMPUTE WS-INTEGER = WS-INTEGER + 30
            BigDecimal v50 = Cobol.add(BigDecimal.valueOf(wsInteger), DC_30);
            wsInteger = Cobol.binary(v50, 9, true, false, CS);
        } else if ((Cobol.cmpNum(wsOrigDateMm, CS).compareTo(D2) == 0)) {
            // COMPUTE WS-INTEGER = WS-INTEGER + 28
            BigDecimal v51 = Cobol.add(BigDecimal.valueOf(wsInteger), DC_28);
            wsInteger = Cobol.binary(v51, 9, true, false, CS);
            // DIVIDE WS-ORIG-DATE-YYYY BY 4 GIVING DONT-CARE REMAINDER LEAP-YEAR
            BigDecimal v52 = Cobol.divide(Cobol.num(wsOrigDateYyyy, CS), D4);
            if (!Cobol.isNan(v52)) dontCare = Cobol.binary(v52, 8, false, false, CS);
            Cobol.store(leapYear, Cobol.remainder(Cobol.num(wsOrigDateYyyy, CS), v52, D4, 0), false, CS);
            // IF LEAP-YEAR = ZERO
            if (Cobol.num(leapYear, CS).compareTo(BigDecimal.ZERO) == 0) {
                // DIVIDE WS-ORIG-DATE-YYYY BY 100 GIVING DONT-CARE REMAINDER LEAP-YEAR
                BigDecimal v53 = Cobol.divide(Cobol.num(wsOrigDateYyyy, CS), D100);
                if (!Cobol.isNan(v53)) dontCare = Cobol.binary(v53, 8, false, false, CS);
                Cobol.store(leapYear, Cobol.remainder(Cobol.num(wsOrigDateYyyy, CS), v53, D100, 0), false, CS);
                // IF LEAP-YEAR > 0
                if (Cobol.num(leapYear, CS).compareTo(D0) > 0) {
                    // ADD 1 TO WS-INTEGER GIVING WS-INTEGER
                    BigDecimal v54 = D1.add(BigDecimal.valueOf(wsInteger));
                    wsInteger = Cobol.binary(v54, 9, true, false, CS);
                } else {
                    // DIVIDE WS-ORIG-DATE-YYYY BY 400 GIVING DONT-CARE REMAINDER LEAP-YEAR
                    BigDecimal v55 = Cobol.divide(Cobol.num(wsOrigDateYyyy, CS), D400);
                    if (!Cobol.isNan(v55)) dontCare = Cobol.binary(v55, 8, false, false, CS);
                    Cobol.store(leapYear, Cobol.remainder(Cobol.num(wsOrigDateYyyy, CS), v55, D400, 0), false, CS);
                    // IF LEAP-YEAR = ZERO
                    if (Cobol.num(leapYear, CS).compareTo(BigDecimal.ZERO) == 0) {
                        // ADD 1 TO WS-INTEGER GIVING WS-INTEGER
                        BigDecimal v56 = D1.add(BigDecimal.valueOf(wsInteger));
                        wsInteger = Cobol.binary(v56, 9, true, false, CS);
                    }
                }
            }
        }
        // COMPUTE WS-FUTURE-DATE = FUNCTION DATE-OF-INTEGER (WS-INTEGER)
        BigDecimal v57 = Funcs.dateOfInteger(BigDecimal.valueOf(wsInteger));
        Cobol.store(wsFutureDate, v57, false, CS);
        // MOVE WS-FUTURE-DATE(1:4) TO ACCOUNT-NEXT-STMT-DATE(5:4)
        Cobol.move(wsFutureDate.ref(1, Integer.valueOf(4)), accountNextStmtDate.ref(5, Integer.valueOf(4)), CS);
        // MOVE WS-FUTURE-DATE(5:2) TO ACCOUNT-NEXT-STMT-DATE(3:2)
        Cobol.move(wsFutureDate.ref(5, Integer.valueOf(2)), accountNextStmtDate.ref(3, Integer.valueOf(2)), CS);
        // MOVE WS-FUTURE-DATE(7:2) TO ACCOUNT-NEXT-STMT-DATE(1:2)
        Cobol.move(wsFutureDate.ref(7, Integer.valueOf(2)), accountNextStmtDate.ref(1, Integer.valueOf(2)), CS);
        // MOVE WS-ORIG-DATE-DD TO ACCOUNT-OPENED(1:2)
        Cobol.move(wsOrigDateDd, accountOpened.ref(1, Integer.valueOf(2)), CS);
        // MOVE WS-ORIG-DATE-MM TO ACCOUNT-OPENED(3:2)
        Cobol.move(wsOrigDateMm, accountOpened.ref(3, Integer.valueOf(2)), CS);
        // MOVE WS-ORIG-DATE-YYYY TO ACCOUNT-OPENED(5:4)
        Cobol.move(wsOrigDateYyyy, accountOpened.ref(5, Integer.valueOf(4)), CS);
        // MOVE ACCOUNT-OPENED TO ACCOUNT-LAST-STMT-DATE
        Cobol.move(accountOpened, accountLastStmtDate, CS);
        // MOVE WS-ORIG-DATE-DD TO HV-ACCOUNT-OPENED-DAY
        Cobol.move(wsOrigDateDd, hvAccountOpenedDay, CS);
        // MOVE '.' TO HV-ACCOUNT-OPENED-DELIM1
        Cobol.move(".", hvAccountOpenedDelim1, CS);
        // MOVE WS-ORIG-DATE-MM TO HV-ACCOUNT-OPENED-MONTH
        Cobol.move(wsOrigDateMm, hvAccountOpenedMonth, CS);
        // MOVE '.' TO HV-ACCOUNT-OPENED-DELIM2
        Cobol.move(".", hvAccountOpenedDelim2, CS);
        // MOVE WS-ORIG-DATE-YYYY TO HV-ACCOUNT-OPENED-YEAR
        Cobol.move(wsOrigDateYyyy, hvAccountOpenedYear, CS);
        // MOVE WS-ORIG-DATE-DD TO HV-ACCOUNT-LAST-STMT-DAY
        Cobol.move(wsOrigDateDd, hvAccountLastStmtDay, CS);
        // MOVE '.' TO HV-ACCOUNT-LAST-STMT-DELIM1
        Cobol.move(".", hvAccountLastStmtDelim1, CS);
        // MOVE WS-ORIG-DATE-MM TO HV-ACCOUNT-LAST-STMT-MONTH
        Cobol.move(wsOrigDateMm, hvAccountLastStmtMonth, CS);
        // MOVE '.' TO HV-ACCOUNT-LAST-STMT-DELIM2
        Cobol.move(".", hvAccountLastStmtDelim2, CS);
        // MOVE WS-ORIG-DATE-YYYY TO HV-ACCOUNT-LAST-STMT-YEAR
        Cobol.move(wsOrigDateYyyy, hvAccountLastStmtYear, CS);
    }

    /** CD999. */
    private void cd999() {
        // EXIT
    }

    /** ACCOUNT-TYPE-CHECK. */
    private void accountTypeCheck() {

    }

    /** ATC010. */
    private void atc010() {
        // EVALUATE TRUE
        if ((Cobol.compare(commAccType2.ref(1, Integer.valueOf(3)), "ISA", CS) == 0) || (Cobol.compare(commAccType2.ref(1, Integer.valueOf(8)), "MORTGAGE", CS) == 0) || (Cobol.compare(commAccType2.ref(1, Integer.valueOf(6)), "SAVING", CS) == 0) || (Cobol.compare(commAccType2.ref(1, Integer.valueOf(7)), "CURRENT", CS) == 0) || (Cobol.compare(commAccType2.ref(1, Integer.valueOf(4)), "LOAN", CS) == 0)) {
            // MOVE 'Y' TO COMM-SUCCESS OF DFHCOMMAREA
            Cobol.move("Y", commSuccess2, CS);
        } else if (true) {
            // MOVE 'N' TO COMM-SUCCESS OF DFHCOMMAREA
            Cobol.move("N", commSuccess2, CS);
            // MOVE 'A' TO COMM-FAIL-CODE IN DFHCOMMAREA
            Cobol.move("A", commFailCode2, CS);
        }
    }

    /** ATC999. */
    private void atc999() {
        // EXIT
    }

    /** POPULATE-TIME-DATE2. */
    private void populateTimeDate2() {

    }

    /** PTD2010. */
    private void ptd2010() {
        // EXEC CICS ASKTIME ABSTIME(WS-U-TIME) END-EXEC
        Cobol.store(wsUTime, BigDecimal.valueOf(task.asktime()), false, CS);
        // EXEC CICS FORMATTIME ABSTIME(WS-U-TIME) DDMMYYYY(WS-ORIG-DATE) TIME(WS-TIME-NOW) DATESEP END-EXEC
        Cobol.move(CicsTask.formatDate(Cobol.num(wsUTime, CS).longValue(), "DDMMYYYY", "/"), wsOrigDate, CS);
        Cobol.move(CicsTask.formatTime(Cobol.num(wsUTime, CS).longValue(), ""), wsTimeNow, CS);
    }

    /** PTD2999. */
    private void ptd2999() {
        // EXIT
    }

}
