// gitgalaxy-det-port: COBOL BNK1CCA (BNK1CCA.cbl), translated by rule, statement for statement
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
import java.math.BigDecimal;
import java.nio.charset.Charset;
import java.util.Base64;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * BNK1CCA: a deterministic port (gitgalaxy/tools/cobol_to_java/det). Storage is the program's own bytes;
 * each statement is the runtime's (cobolrt) rule for it; untranslated statements throw Hole.
 * Statements: 234, translated 234, holes 0.
 */
@Service
public class Bnk1ccaService extends DetProgram implements Bnk1ccaServicePort {

    private static final Charset CS = Cobol.recordCharset(CobolRecords.charset());
    public static final String COBOLRT_VERSION = "0.1.0";
    public static final CobolProfile PROFILE = new CobolProfile(CobolProfile.TruncMode.STD, CobolProfile.NumprocMode.NOPFD, CobolProfile.ArithMode.COMPAT, false, false, false, "IBM037", CobolProfile.ZonedataMode.PFD);
    private static final BigDecimal DM1 = new BigDecimal("-1");
    private static final BigDecimal D20 = new BigDecimal("20");
    private static final BigDecimal D1 = new BigDecimal("1");
    private static final BigDecimal D10 = new BigDecimal("10");
    private static final BigDecimal D0 = new BigDecimal("0");

    private static final byte[] IMAGE_s_WS_CICS_WORK_AREA = Base64.getDecoder().decode(String.join("",
            "AAAAAAAAAAA="));
    private static final byte[] IMAGE_s_WS_FAIL_INFO = Base64.getDecoder().decode(String.join("",
            "Qk5LMUNDQSAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICBSRVNQPTAwMDAwMDAwMDAgUkVTUDI9MDAwMDAwMDAwMCBBQkVORElORyBUQVNLLg=="));
    private static final byte[] IMAGE_s_SWITCHES = Base64.getDecoder().decode(String.join("",
            "WQ=="));
    private static final byte[] IMAGE_s_FLAGS = Base64.getDecoder().decode(String.join("",
            "IA=="));
    private static final byte[] IMAGE_s_ACTION_ALPHA = Base64.getDecoder().decode(String.join("",
            "MA=="));
    private static final byte[] IMAGE_s_END_OF_SESSION_MESSAGE = Base64.getDecoder().decode(String.join("",
            "U2Vzc2lvbiBFbmRlZA=="));
    private static final byte[] IMAGE_s_BNK1ACCI = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgAAAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAAACAgICAgICAgICAgICAgICAAACAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAAACAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAAACAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAAACAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAAACAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAAACAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAAACAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAAACAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAAACAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAAACAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAAACAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAAACAgICAgICA="));
    private static final byte[] IMAGE_s_DFHAID = Base64.getDecoder().decode(String.join("",
            "ACdfaj1XWGgiJT4sMTIzNDU2Nzg5OiNAQUJDREVGR0hJWy48"));
    private static final byte[] IMAGE_s_COMM_DOB_SPLIT = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDA="));
    private static final byte[] IMAGE_s_COMM_ADDR_SPLIT = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_WS_COMM_AREA = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgMDAwMDAwMDA="));
    private static final byte[] IMAGE_s_WS_CONVERSION = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAw"));
    private static final byte[] IMAGE_s_INQACCCU_COMMAREA = Base64.getDecoder().decode(String.join("",
            "AAAAADAwMDAwMDAwMDAgICAAAAAAAAAAACAgICAgICAgICAgICAgICAgICAgMDAwMDAwMDAgICAgICAgIDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwICAgICAgICAgICAgICAgICAgICAwMDAwMDAwMCAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAgICAgICAgICAgICAgICAgICAgIDAwMDAwMDAwICAgICAgICAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAw",
            "MDAwMDAwMDAwMDAwMDAwMDAwMCAgICAgICAgICAgICAgICAgICAgMDAwMDAwMDAgICAgICAgIDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwICAgICAgICAgICAgICAgICAgICAwMDAwMDAwMCAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAgICAgICAgICAgICAgICAgICAgIDAwMDAwMDAwICAgICAgICAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAw",
            "MDAwMDAwMDAwMDAwMCAgICAgICAgICAgICAgICAgICAgMDAwMDAwMDAgICAgICAgIDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwICAgICAgICAgICAgICAgICAgICAwMDAwMDAwMCAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAgICAgICAgICAgICAgICAgICAgIDAwMDAwMDAwICAgICAgICAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAw",
            "MDAwMDAwMCAgICAgICAgICAgICAgICAgICAgMDAwMDAwMDAgICAgICAgIDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwICAgICAgICAgICAgICAgICAgICAwMDAwMDAwMCAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAgICAgICAgICAgICAgICAgICAgIDAwMDAwMDAwICAgICAgICAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAw",
            "MCAgICAgICAgICAgICAgICAgICAgMDAwMDAwMDAgICAgICAgIDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwICAgICAgICAgICAgICAgICAgICAwMDAwMDAwMCAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAgICAgICAgICAgICAgICAgICAgIDAwMDAwMDAwICAgICAgICAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMCAgICAg",
            "ICAgICAgICAgICAgICAgMDAwMDAwMDAgICAgICAgIDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwICAgICAgICAgICAgICAgICAgICAwMDAwMDAwMCAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAgICAgICAgICAgICAgICAgICAgIDAwMDAwMDAwICAgICAgICAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMCAgICAgICAgICAg",
            "ICAgICAgICAgMDAwMDAwMDAgICAgICAgIDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwICAgICAgICAgICAgICAgICAgICAwMDAwMDAwMCAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDA="));
    private static final byte[] IMAGE_s_WS_INDEX = Base64.getDecoder().decode(String.join("",
            "AAAAAA=="));
    private static final byte[] IMAGE_s_SCODE_CHAR = Base64.getDecoder().decode(String.join("",
            "ICAgICAg"));
    private static final byte[] IMAGE_s_ACCNO_CHAR = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICA="));
    private static final byte[] IMAGE_s_NUMBER_OF_ACCOUNTS_DISPLAY = Base64.getDecoder().decode(String.join("",
            "ICA="));
    private static final byte[] IMAGE_s_WS_AVAIL_BAL_SIGN = Base64.getDecoder().decode(String.join("",
            "IA=="));
    private static final byte[] IMAGE_s_WS_ACT_BAL_SIGN = Base64.getDecoder().decode(String.join("",
            "IA=="));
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
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgMDAwMDAwMDAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA",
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
    private final Storage s_WS_CICS_WORK_AREA = new Storage(IMAGE_s_WS_CICS_WORK_AREA.length);
    private final Storage s_WS_FAIL_INFO = new Storage(IMAGE_s_WS_FAIL_INFO.length);
    private final Storage s_SWITCHES = new Storage(IMAGE_s_SWITCHES.length);
    private final Storage s_FLAGS = new Storage(IMAGE_s_FLAGS.length);
    private final Storage s_ACTION_ALPHA = new Storage(IMAGE_s_ACTION_ALPHA.length);
    private final Storage s_END_OF_SESSION_MESSAGE = new Storage(IMAGE_s_END_OF_SESSION_MESSAGE.length);
    private final Storage s_BNK1ACCI = new Storage(IMAGE_s_BNK1ACCI.length);
    private final Storage s_DFHAID = new Storage(IMAGE_s_DFHAID.length);
    private final Storage s_COMM_DOB_SPLIT = new Storage(IMAGE_s_COMM_DOB_SPLIT.length);
    private final Storage s_COMM_ADDR_SPLIT = new Storage(IMAGE_s_COMM_ADDR_SPLIT.length);
    private final Storage s_WS_COMM_AREA = new Storage(IMAGE_s_WS_COMM_AREA.length);
    private final Storage s_WS_CONVERSION = new Storage(IMAGE_s_WS_CONVERSION.length);
    private final Storage s_INQACCCU_COMMAREA = new Storage(IMAGE_s_INQACCCU_COMMAREA.length);
    private final Storage s_WS_INDEX = new Storage(IMAGE_s_WS_INDEX.length);
    private final Storage s_SCODE_CHAR = new Storage(IMAGE_s_SCODE_CHAR.length);
    private final Storage s_ACCNO_CHAR = new Storage(IMAGE_s_ACCNO_CHAR.length);
    private final Storage s_NUMBER_OF_ACCOUNTS_DISPLAY = new Storage(IMAGE_s_NUMBER_OF_ACCOUNTS_DISPLAY.length);
    private final Storage s_WS_AVAIL_BAL_SIGN = new Storage(IMAGE_s_WS_AVAIL_BAL_SIGN.length);
    private final Storage s_WS_ACT_BAL_SIGN = new Storage(IMAGE_s_WS_ACT_BAL_SIGN.length);
    private final Storage s_WS_U_TIME = new Storage(IMAGE_s_WS_U_TIME.length);
    private final Storage s_WS_ORIG_DATE = new Storage(IMAGE_s_WS_ORIG_DATE.length);
    private final Storage s_WS_ORIG_DATE_GRP_X = new Storage(IMAGE_s_WS_ORIG_DATE_GRP_X.length);
    private final Storage s_WS_TIME_DATA = new Storage(IMAGE_s_WS_TIME_DATA.length);
    private final Storage s_ABNDINFO_REC = new Storage(IMAGE_s_ABNDINFO_REC.length);
    private final Storage s_DFHCOMMAREA = new Storage(IMAGE_s_DFHCOMMAREA.length);
    private final Storage s_DFHEIBLK = new Storage(IMAGE_s_DFHEIBLK.length);
    private final Storage s_GG_RETURN_CODE = new Storage(IMAGE_s_GG_RETURN_CODE.length);

    private final Field f4_WS_FAIL_INFO = Field.group(s_WS_FAIL_INFO, 0, 127);
    private final Field f8_WS_CICS_RESP_DISP = Field.zoned(s_WS_FAIL_INFO, 85, 10, 0, false, false, false);
    private final Field f10_WS_CICS_RESP2_DISP = Field.zoned(s_WS_FAIL_INFO, 102, 10, 0, false, false, false);
    private final Field f18_END_OF_SESSION_MESSAGE = Field.alphanumeric(s_END_OF_SESSION_MESSAGE, 0, 13, false);
    private final Field f21_BNK1ACCI = Field.group(s_BNK1ACCI, 0, 1064);
    private final Field f23_COMPANYL = Field.binary(s_BNK1ACCI, 12, 4, 0, true, false);
    private final Field f26_COMPANYA = Field.alphanumeric(s_BNK1ACCI, 14, 1, false);
    private final Field f28_COMPANYI = Field.alphanumeric(s_BNK1ACCI, 20, 60, false);
    private final Field f29_CUSTNOL = Field.binary(s_BNK1ACCI, 80, 4, 0, true, false);
    private final Field f32_CUSTNOA = Field.alphanumeric(s_BNK1ACCI, 82, 1, false);
    private final Field f34_CUSTNOI = Field.alphanumeric(s_BNK1ACCI, 88, 10, false);
    private final Field f36_ACCOUNTL = Field.binary(s_BNK1ACCI, 98, 4, 0, true, false);
    private final Field f39_ACCOUNTA = Field.alphanumeric(s_BNK1ACCI, 100, 1, false);
    private final Field f41_ACCOUNTI = Field.alphanumeric(s_BNK1ACCI, 106, 79, false);
    private final Field f42_MESSAGEL = Field.binary(s_BNK1ACCI, 968, 4, 0, true, false);
    private final Field f45_MESSAGEA = Field.alphanumeric(s_BNK1ACCI, 970, 1, false);
    private final Field f47_MESSAGEI = Field.alphanumeric(s_BNK1ACCI, 976, 79, false);
    private final Field f48_DUMMYL = Field.binary(s_BNK1ACCI, 1055, 4, 0, true, false);
    private final Field f51_DUMMYA = Field.alphanumeric(s_BNK1ACCI, 1057, 1, false);
    private final Field f53_DUMMYI = Field.alphanumeric(s_BNK1ACCI, 1063, 1, false);
    private final Field f54_BNK1ACCO = Field.group(s_BNK1ACCI, 0, 1064);
    private final Field f57_COMPANYC = Field.alphanumeric(s_BNK1ACCI, 15, 1, false);
    private final Field f59_COMPANYH = Field.alphanumeric(s_BNK1ACCI, 17, 1, false);
    private final Field f62_COMPANYO = Field.alphanumeric(s_BNK1ACCI, 20, 60, false);
    private final Field f64_CUSTNOC = Field.alphanumeric(s_BNK1ACCI, 83, 1, false);
    private final Field f66_CUSTNOH = Field.alphanumeric(s_BNK1ACCI, 85, 1, false);
    private final Field f69_CUSTNOO = Field.alphanumeric(s_BNK1ACCI, 88, 10, false);
    private final Field f72_ACCOUNTC = Field.alphanumeric(s_BNK1ACCI, 101, 1, false);
    private final Field f74_ACCOUNTH = Field.alphanumeric(s_BNK1ACCI, 103, 1, false);
    private final Field f77_ACCOUNTO = Field.alphanumeric(s_BNK1ACCI, 106, 79, false);
    private final Field f79_MESSAGEC = Field.alphanumeric(s_BNK1ACCI, 971, 1, false);
    private final Field f81_MESSAGEH = Field.alphanumeric(s_BNK1ACCI, 973, 1, false);
    private final Field f84_MESSAGEO = Field.alphanumeric(s_BNK1ACCI, 976, 79, false);
    private final Field f86_DUMMYC = Field.alphanumeric(s_BNK1ACCI, 1058, 1, false);
    private final Field f88_DUMMYH = Field.alphanumeric(s_BNK1ACCI, 1060, 1, false);
    private final Field f91_DUMMYO = Field.alphanumeric(s_BNK1ACCI, 1063, 1, false);
    private final Field f92_DFHAID = Field.group(s_DFHAID, 0, 36);
    private final Field f93_DFHNULL = Field.alphanumeric(s_DFHAID, 0, 1, false);
    private final Field f94_DFHENTER = Field.alphanumeric(s_DFHAID, 1, 1, false);
    private final Field f95_DFHCLEAR = Field.alphanumeric(s_DFHAID, 2, 1, false);
    private final Field f96_DFHCLRP = Field.alphanumeric(s_DFHAID, 3, 1, false);
    private final Field f97_DFHPEN = Field.alphanumeric(s_DFHAID, 4, 1, false);
    private final Field f98_DFHOPID = Field.alphanumeric(s_DFHAID, 5, 1, false);
    private final Field f99_DFHMSRE = Field.alphanumeric(s_DFHAID, 6, 1, false);
    private final Field f100_DFHSTRF = Field.alphanumeric(s_DFHAID, 7, 1, false);
    private final Field f101_DFHTRIG = Field.alphanumeric(s_DFHAID, 8, 1, false);
    private final Field f102_DFHPA1 = Field.alphanumeric(s_DFHAID, 9, 1, false);
    private final Field f103_DFHPA2 = Field.alphanumeric(s_DFHAID, 10, 1, false);
    private final Field f104_DFHPA3 = Field.alphanumeric(s_DFHAID, 11, 1, false);
    private final Field f105_DFHPF1 = Field.alphanumeric(s_DFHAID, 12, 1, false);
    private final Field f106_DFHPF2 = Field.alphanumeric(s_DFHAID, 13, 1, false);
    private final Field f107_DFHPF3 = Field.alphanumeric(s_DFHAID, 14, 1, false);
    private final Field f108_DFHPF4 = Field.alphanumeric(s_DFHAID, 15, 1, false);
    private final Field f109_DFHPF5 = Field.alphanumeric(s_DFHAID, 16, 1, false);
    private final Field f110_DFHPF6 = Field.alphanumeric(s_DFHAID, 17, 1, false);
    private final Field f111_DFHPF7 = Field.alphanumeric(s_DFHAID, 18, 1, false);
    private final Field f112_DFHPF8 = Field.alphanumeric(s_DFHAID, 19, 1, false);
    private final Field f113_DFHPF9 = Field.alphanumeric(s_DFHAID, 20, 1, false);
    private final Field f114_DFHPF10 = Field.alphanumeric(s_DFHAID, 21, 1, false);
    private final Field f115_DFHPF11 = Field.alphanumeric(s_DFHAID, 22, 1, false);
    private final Field f116_DFHPF12 = Field.alphanumeric(s_DFHAID, 23, 1, false);
    private final Field f117_DFHPF13 = Field.alphanumeric(s_DFHAID, 24, 1, false);
    private final Field f118_DFHPF14 = Field.alphanumeric(s_DFHAID, 25, 1, false);
    private final Field f119_DFHPF15 = Field.alphanumeric(s_DFHAID, 26, 1, false);
    private final Field f120_DFHPF16 = Field.alphanumeric(s_DFHAID, 27, 1, false);
    private final Field f121_DFHPF17 = Field.alphanumeric(s_DFHAID, 28, 1, false);
    private final Field f122_DFHPF18 = Field.alphanumeric(s_DFHAID, 29, 1, false);
    private final Field f123_DFHPF19 = Field.alphanumeric(s_DFHAID, 30, 1, false);
    private final Field f124_DFHPF20 = Field.alphanumeric(s_DFHAID, 31, 1, false);
    private final Field f125_DFHPF21 = Field.alphanumeric(s_DFHAID, 32, 1, false);
    private final Field f126_DFHPF22 = Field.alphanumeric(s_DFHAID, 33, 1, false);
    private final Field f127_DFHPF23 = Field.alphanumeric(s_DFHAID, 34, 1, false);
    private final Field f128_DFHPF24 = Field.alphanumeric(s_DFHAID, 35, 1, false);
    private final Field f137_WS_COMM_AREA = Field.group(s_WS_COMM_AREA, 0, 248);
    private final Field f145_WS_AVAIL_BAL_9 = Field.zoned(s_WS_CONVERSION, 0, 12, 2, false, false, false);
    private final Field f147_WS_AVAIL_BAL_X_PND = Field.alphanumeric(s_WS_CONVERSION, 0, 10, false);
    private final Field f148_WS_AVAIL_BAL_X_PNCE = Field.alphanumeric(s_WS_CONVERSION, 10, 2, false);
    private final Field f149_WS_ACT_BAL_9 = Field.zoned(s_WS_CONVERSION, 12, 12, 2, false, false, false);
    private final Field f151_WS_ACT_BAL_X_PND = Field.alphanumeric(s_WS_CONVERSION, 12, 10, false);
    private final Field f152_WS_ACT_BAL_X_PNCE = Field.alphanumeric(s_WS_CONVERSION, 22, 2, false);
    private final Field f154_INQACCCU_COMMAREA = Field.group(s_INQACCCU_COMMAREA, 0, 1985);
    private final Field f155_NUMBER_OF_ACCOUNTS = Field.binary(s_INQACCCU_COMMAREA, 0, 8, 0, true, false);
    private final Field f156_CUSTOMER_NUMBER = Field.zoned(s_INQACCCU_COMMAREA, 4, 10, 0, false, false, false);
    private final Field f157_COMM_SUCCESS = Field.alphanumeric(s_INQACCCU_COMMAREA, 14, 1, false);
    private final Field f159_CUSTOMER_FOUND = Field.alphanumeric(s_INQACCCU_COMMAREA, 16, 1, false);
    private final Field f160_COMM_PCB_POINTER = Field.group(s_INQACCCU_COMMAREA, 17, 8);
    private final Field f164_COMM_SCODE = Field.alphanumeric(s_INQACCCU_COMMAREA, 39, 6, false);
    private final Field f165_COMM_ACCNO = Field.zoned(s_INQACCCU_COMMAREA, 45, 8, 0, false, false, false);
    private final Field f166_COMM_ACC_TYPE = Field.alphanumeric(s_INQACCCU_COMMAREA, 53, 8, false);
    private final Field f184_COMM_AVAIL_BAL = Field.zoned(s_INQACCCU_COMMAREA, 99, 12, 2, true, false, false);
    private final Field f185_COMM_ACTUAL_BAL = Field.zoned(s_INQACCCU_COMMAREA, 111, 12, 2, true, false, false);
    private final Field f186_WS_INDEX = Field.binary(s_WS_INDEX, 0, 8, 0, true, false);
    private final Field f187_SCODE_CHAR = Field.alphanumeric(s_SCODE_CHAR, 0, 6, false);
    private final Field f188_ACCNO_CHAR = Field.alphanumeric(s_ACCNO_CHAR, 0, 8, false);
    private final Field f189_NUMBER_OF_ACCOUNTS_DISPLAY = Field.numericEdited(s_NUMBER_OF_ACCOUNTS_DISPLAY, 0, 2, "Z9", false);
    private final Field f190_WS_AVAIL_BAL_SIGN = Field.alphanumeric(s_WS_AVAIL_BAL_SIGN, 0, 1, false);
    private final Field f191_WS_ACT_BAL_SIGN = Field.alphanumeric(s_WS_ACT_BAL_SIGN, 0, 1, false);
    private final Field f194_WS_U_TIME = Field.packed(s_WS_U_TIME, 0, 15, 0, true);
    private final Field f195_WS_ORIG_DATE = Field.alphanumeric(s_WS_ORIG_DATE, 0, 10, false);
    private final Field f209_WS_TIME_NOW = Field.zoned(s_WS_TIME_DATA, 0, 6, 0, false, false, false);
    private final Field f211_WS_TIME_NOW_GRP_HH = Field.zoned(s_WS_TIME_DATA, 0, 2, 0, false, false, false);
    private final Field f212_WS_TIME_NOW_GRP_MM = Field.zoned(s_WS_TIME_DATA, 2, 2, 0, false, false, false);
    private final Field f215_ABNDINFO_REC = Field.group(s_ABNDINFO_REC, 0, 681);
    private final Field f217_ABND_UTIME_KEY = Field.packed(s_ABNDINFO_REC, 0, 15, 0, true);
    private final Field f218_ABND_TASKNO_KEY = Field.zoned(s_ABNDINFO_REC, 8, 4, 0, false, false, false);
    private final Field f219_ABND_APPLID = Field.alphanumeric(s_ABNDINFO_REC, 12, 8, false);
    private final Field f220_ABND_TRANID = Field.alphanumeric(s_ABNDINFO_REC, 20, 4, false);
    private final Field f221_ABND_DATE = Field.alphanumeric(s_ABNDINFO_REC, 24, 10, false);
    private final Field f222_ABND_TIME = Field.alphanumeric(s_ABNDINFO_REC, 34, 8, false);
    private final Field f223_ABND_CODE = Field.alphanumeric(s_ABNDINFO_REC, 42, 4, false);
    private final Field f224_ABND_PROGRAM = Field.alphanumeric(s_ABNDINFO_REC, 46, 8, false);
    private final Field f225_ABND_RESPCODE = Field.zoned(s_ABNDINFO_REC, 54, 8, 0, true, true, true);
    private final Field f226_ABND_RESP2CODE = Field.zoned(s_ABNDINFO_REC, 63, 8, 0, true, true, true);
    private final Field f227_ABND_SQLCODE = Field.zoned(s_ABNDINFO_REC, 72, 8, 0, true, true, true);
    private final Field f228_ABND_FREEFORM = Field.alphanumeric(s_ABNDINFO_REC, 81, 600, false);
    private final Field f237_EIBTIME = Field.packed(s_DFHEIBLK, 0, 7, 0, true);
    private final Field f238_EIBDATE = Field.packed(s_DFHEIBLK, 4, 7, 0, true);
    private final Field f239_EIBTRNID = Field.alphanumeric(s_DFHEIBLK, 8, 4, false);
    private final Field f240_EIBTASKN = Field.packed(s_DFHEIBLK, 12, 7, 0, true);
    private final Field f241_EIBTRMID = Field.alphanumeric(s_DFHEIBLK, 16, 4, false);
    private final Field f244_EIBCALEN = Field.binary(s_DFHEIBLK, 24, 4, 0, true, false);
    private final Field f245_EIBAID = Field.alphanumeric(s_DFHEIBLK, 26, 1, false);
    private final Field f265_EIBRESP = Field.binary(s_DFHEIBLK, 76, 8, 0, true, false);
    private final Field f266_EIBRESP2 = Field.binary(s_DFHEIBLK, 80, 8, 0, true, false);
    private final Field f268_GG_RETURN_CODE = Field.binary(s_GG_RETURN_CODE, 0, 4, 0, true, false);
    private long f2_WS_CICS_RESP;  // WS-CICS-RESP PIC S9(8) BINARY
    private long f3_WS_CICS_RESP2;  // WS-CICS-RESP2 PIC S9(8) BINARY
    private String f6_WS_CICS_FAIL_MSG;  // WS-CICS-FAIL-MSG PIC X(70)
    private String f13_VALID_DATA_SW;  // VALID-DATA-SW PIC X
    private String f15_SEND_FLAG;  // SEND-FLAG PIC X
    private BigDecimal f17_ACTION_NUM;  // ACTION-NUM PIC 9 DISPLAY
    private long f19_RESPONSE_CODE;  // RESPONSE-CODE PIC S9(8) BINARY
    private String f20_COMMUNICATION_AREA;  // COMMUNICATION-AREA PIC X
    private BigDecimal f130_COMM_DOB_SPLIT_DD;  // COMM-DOB-SPLIT-DD PIC 99 DISPLAY
    private BigDecimal f131_COMM_DOB_SPLIT_MM;  // COMM-DOB-SPLIT-MM PIC 99 DISPLAY
    private BigDecimal f132_COMM_DOB_SPLIT_YYYY;  // COMM-DOB-SPLIT-YYYY PIC 9999 DISPLAY
    private String f134_COMM_ADDR_SPLIT1;  // COMM-ADDR-SPLIT1 PIC X(60)
    private String f135_COMM_ADDR_SPLIT2;  // COMM-ADDR-SPLIT2 PIC X(60)
    private String f136_COMM_ADDR_SPLIT3;  // COMM-ADDR-SPLIT3 PIC X(40)
    private String f138_WS_COMM_EYE;  // WS-COMM-EYE PIC X(4)
    private String f139_WS_COMM_SCODE;  // WS-COMM-SCODE PIC X(6)
    private String f140_WS_COMM_CUSTNO;  // WS-COMM-CUSTNO PIC X(10)
    private String f141_WS_COMM_NAME;  // WS-COMM-NAME PIC X(60)
    private String f142_WS_COMM_ADDR;  // WS-COMM-ADDR PIC X(160)
    private BigDecimal f143_WS_COMM_DOB;  // WS-COMM-DOB PIC 9(8) DISPLAY
    private String f153_INQACCCU_PROGRAM;  // INQACCCU-PROGRAM PIC X(8)
    private String f192_DUMP_TITLE;  // DUMP-TITLE PIC X(16)
    private String f193_COMPANY_NAME_FULL;  // COMPANY-NAME-FULL PIC X(32)
    private String f203_WS_ORIG_DATE_DD_X;  // WS-ORIG-DATE-DD-X PIC XX
    private String f205_WS_ORIG_DATE_MM_X;  // WS-ORIG-DATE-MM-X PIC XX
    private String f207_WS_ORIG_DATE_YYYY_X;  // WS-ORIG-DATE-YYYY-X PIC X(4)
    private String f214_WS_ABEND_PGM;  // WS-ABEND-PGM PIC X(8)
    /** WS-COMM-AREA's bytes, its typed fields written into them first. */
    private Field pack_f137_WS_COMM_AREA() {
        Cobol.putText(Field.alphanumeric(s_WS_COMM_AREA, 0, 4, false), f138_WS_COMM_EYE, CS);
        Cobol.putText(Field.alphanumeric(s_WS_COMM_AREA, 4, 6, false), f139_WS_COMM_SCODE, CS);
        Cobol.putText(Field.alphanumeric(s_WS_COMM_AREA, 10, 10, false), f140_WS_COMM_CUSTNO, CS);
        Cobol.putText(Field.alphanumeric(s_WS_COMM_AREA, 20, 60, false), f141_WS_COMM_NAME, CS);
        Cobol.putText(Field.alphanumeric(s_WS_COMM_AREA, 80, 160, false), f142_WS_COMM_ADDR, CS);
        Cobol.store(Field.zoned(s_WS_COMM_AREA, 240, 8, 0, false, false, false), f143_WS_COMM_DOB, false, CS);
        return f137_WS_COMM_AREA;
    }

    /** WS-COMM-AREA's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_f137_WS_COMM_AREA() {
        f138_WS_COMM_EYE = Cobol.text(Field.alphanumeric(s_WS_COMM_AREA, 0, 4, false), CS);
        f139_WS_COMM_SCODE = Cobol.text(Field.alphanumeric(s_WS_COMM_AREA, 4, 6, false), CS);
        f140_WS_COMM_CUSTNO = Cobol.text(Field.alphanumeric(s_WS_COMM_AREA, 10, 10, false), CS);
        f141_WS_COMM_NAME = Cobol.text(Field.alphanumeric(s_WS_COMM_AREA, 20, 60, false), CS);
        f142_WS_COMM_ADDR = Cobol.text(Field.alphanumeric(s_WS_COMM_AREA, 80, 160, false), CS);
    }

    /** WS-FAIL-INFO's bytes, its typed fields written into them first. */
    private Field pack_f4_WS_FAIL_INFO() {
        Cobol.putText(Field.alphanumeric(s_WS_FAIL_INFO, 9, 70, false), f6_WS_CICS_FAIL_MSG, CS);
        return f4_WS_FAIL_INFO;
    }

    /** WS-FAIL-INFO's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_f4_WS_FAIL_INFO() {
        f6_WS_CICS_FAIL_MSG = Cobol.text(Field.alphanumeric(s_WS_FAIL_INFO, 9, 70, false), CS);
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
            java.util.Map.entry("PTD999", 26),
            java.util.Map.entry("PTD010", 25),
            java.util.Map.entry("POPULATE-TIME-DATE", 24),
            java.util.Map.entry("ATT999", 23),
            java.util.Map.entry("ATT010", 22),
            java.util.Map.entry("ABEND-THIS-TASK", 21),
            java.util.Map.entry("STM999", 20),
            java.util.Map.entry("STM010", 19),
            java.util.Map.entry("SEND-TERMINATION-MSG", 18),
            java.util.Map.entry("SM999", 17),
            java.util.Map.entry("SM010", 16),
            java.util.Map.entry("SEND-MAP", 15),
            java.util.Map.entry("GCD999", 14),
            java.util.Map.entry("GCD010", 13),
            java.util.Map.entry("GET-CUST-DATA", 12),
            java.util.Map.entry("ED999", 11),
            java.util.Map.entry("ED010", 10),
            java.util.Map.entry("EDIT-DATA", 9),
            java.util.Map.entry("RM999", 8),
            java.util.Map.entry("RM010", 7),
            java.util.Map.entry("RECEIVE-MAP", 6),
            java.util.Map.entry("PM999", 5),
            java.util.Map.entry("PM010", 4),
            java.util.Map.entry("PROCESS-MAP", 3),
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

    private void in_Bnk1ccaWsCommArea(Bnk1ccaWsCommArea d, Storage s, int base) {
        if (d == null) {
            return;
        }
        Cobol.move(d.getWsCommEye() == null ? "" : d.getWsCommEye(), Field.alphanumeric(s, base + 0, 4, false), CS);
        Cobol.move(d.getWsCommScode() == null ? "" : d.getWsCommScode(), Field.alphanumeric(s, base + 4, 6, false), CS);
        Cobol.move(d.getWsCommCustno() == null ? "" : d.getWsCommCustno(), Field.alphanumeric(s, base + 10, 10, false), CS);
        Cobol.move(d.getWsCommName() == null ? "" : d.getWsCommName(), Field.alphanumeric(s, base + 20, 60, false), CS);
        Cobol.move(d.getWsCommAddr() == null ? "" : d.getWsCommAddr(), Field.alphanumeric(s, base + 80, 160, false), CS);
        Cobol.move(d.getWsCommDob() == null ? BigDecimal.ZERO : new BigDecimal(d.getWsCommDob().toString()), Field.zoned(s, base + 240, 8, 0, false, false, false), CS);
    }

    private void fill_Bnk1ccaWsCommArea(Bnk1ccaWsCommArea d, Storage s, int base) {
        d.setWsCommEye(Cobol.text(Field.alphanumeric(s, base + 0, 4, false), CS));
        d.setWsCommScode(Cobol.text(Field.alphanumeric(s, base + 4, 6, false), CS));
        d.setWsCommCustno(Cobol.text(Field.alphanumeric(s, base + 10, 10, false), CS));
        d.setWsCommName(Cobol.text(Field.alphanumeric(s, base + 20, 60, false), CS));
        d.setWsCommAddr(Cobol.text(Field.alphanumeric(s, base + 80, 160, false), CS));
        d.setWsCommDob(Cobol.num(Field.zoned(s, base + 240, 8, 0, false, false, false), CS).intValue());
    }

    private Bnk1ccaWsCommArea out_Bnk1ccaWsCommArea(Storage s, int base) {
        Bnk1ccaWsCommArea d = new Bnk1ccaWsCommArea();
        fill_Bnk1ccaWsCommArea(d, s, base);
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


    private final DatasetResolver datasets;
    private final CobolFiles files;
    private final MainframeClock clock;

    public Bnk1ccaService(DatasetResolver datasets, CobolFiles files, MainframeClock clock) {
        this.datasets = datasets;
        this.files = files;
        this.clock = clock;
    }

    /** WORKING-STORAGE (and every storage) as its VALUE clauses set it: each entry point starts from here. */
    private void initialState() {
        System.arraycopy(IMAGE_s_WS_CICS_WORK_AREA, 0, s_WS_CICS_WORK_AREA.bytes, 0, IMAGE_s_WS_CICS_WORK_AREA.length);
        System.arraycopy(IMAGE_s_WS_FAIL_INFO, 0, s_WS_FAIL_INFO.bytes, 0, IMAGE_s_WS_FAIL_INFO.length);
        System.arraycopy(IMAGE_s_SWITCHES, 0, s_SWITCHES.bytes, 0, IMAGE_s_SWITCHES.length);
        System.arraycopy(IMAGE_s_FLAGS, 0, s_FLAGS.bytes, 0, IMAGE_s_FLAGS.length);
        System.arraycopy(IMAGE_s_ACTION_ALPHA, 0, s_ACTION_ALPHA.bytes, 0, IMAGE_s_ACTION_ALPHA.length);
        System.arraycopy(IMAGE_s_END_OF_SESSION_MESSAGE, 0, s_END_OF_SESSION_MESSAGE.bytes, 0, IMAGE_s_END_OF_SESSION_MESSAGE.length);
        System.arraycopy(IMAGE_s_BNK1ACCI, 0, s_BNK1ACCI.bytes, 0, IMAGE_s_BNK1ACCI.length);
        System.arraycopy(IMAGE_s_DFHAID, 0, s_DFHAID.bytes, 0, IMAGE_s_DFHAID.length);
        System.arraycopy(IMAGE_s_COMM_DOB_SPLIT, 0, s_COMM_DOB_SPLIT.bytes, 0, IMAGE_s_COMM_DOB_SPLIT.length);
        System.arraycopy(IMAGE_s_COMM_ADDR_SPLIT, 0, s_COMM_ADDR_SPLIT.bytes, 0, IMAGE_s_COMM_ADDR_SPLIT.length);
        System.arraycopy(IMAGE_s_WS_COMM_AREA, 0, s_WS_COMM_AREA.bytes, 0, IMAGE_s_WS_COMM_AREA.length);
        System.arraycopy(IMAGE_s_WS_CONVERSION, 0, s_WS_CONVERSION.bytes, 0, IMAGE_s_WS_CONVERSION.length);
        System.arraycopy(IMAGE_s_INQACCCU_COMMAREA, 0, s_INQACCCU_COMMAREA.bytes, 0, IMAGE_s_INQACCCU_COMMAREA.length);
        System.arraycopy(IMAGE_s_WS_INDEX, 0, s_WS_INDEX.bytes, 0, IMAGE_s_WS_INDEX.length);
        System.arraycopy(IMAGE_s_SCODE_CHAR, 0, s_SCODE_CHAR.bytes, 0, IMAGE_s_SCODE_CHAR.length);
        System.arraycopy(IMAGE_s_ACCNO_CHAR, 0, s_ACCNO_CHAR.bytes, 0, IMAGE_s_ACCNO_CHAR.length);
        System.arraycopy(IMAGE_s_NUMBER_OF_ACCOUNTS_DISPLAY, 0, s_NUMBER_OF_ACCOUNTS_DISPLAY.bytes, 0, IMAGE_s_NUMBER_OF_ACCOUNTS_DISPLAY.length);
        System.arraycopy(IMAGE_s_WS_AVAIL_BAL_SIGN, 0, s_WS_AVAIL_BAL_SIGN.bytes, 0, IMAGE_s_WS_AVAIL_BAL_SIGN.length);
        System.arraycopy(IMAGE_s_WS_ACT_BAL_SIGN, 0, s_WS_ACT_BAL_SIGN.bytes, 0, IMAGE_s_WS_ACT_BAL_SIGN.length);
        System.arraycopy(IMAGE_s_WS_U_TIME, 0, s_WS_U_TIME.bytes, 0, IMAGE_s_WS_U_TIME.length);
        System.arraycopy(IMAGE_s_WS_ORIG_DATE, 0, s_WS_ORIG_DATE.bytes, 0, IMAGE_s_WS_ORIG_DATE.length);
        System.arraycopy(IMAGE_s_WS_ORIG_DATE_GRP_X, 0, s_WS_ORIG_DATE_GRP_X.bytes, 0, IMAGE_s_WS_ORIG_DATE_GRP_X.length);
        System.arraycopy(IMAGE_s_WS_TIME_DATA, 0, s_WS_TIME_DATA.bytes, 0, IMAGE_s_WS_TIME_DATA.length);
        System.arraycopy(IMAGE_s_ABNDINFO_REC, 0, s_ABNDINFO_REC.bytes, 0, IMAGE_s_ABNDINFO_REC.length);
        System.arraycopy(IMAGE_s_DFHCOMMAREA, 0, s_DFHCOMMAREA.bytes, 0, IMAGE_s_DFHCOMMAREA.length);
        System.arraycopy(IMAGE_s_DFHEIBLK, 0, s_DFHEIBLK.bytes, 0, IMAGE_s_DFHEIBLK.length);
        System.arraycopy(IMAGE_s_GG_RETURN_CODE, 0, s_GG_RETURN_CODE.bytes, 0, IMAGE_s_GG_RETURN_CODE.length);
        f2_WS_CICS_RESP = 0L;
        f3_WS_CICS_RESP2 = 0L;
        f6_WS_CICS_FAIL_MSG = "                                                                      ";
        f13_VALID_DATA_SW = "Y";
        f15_SEND_FLAG = " ";
        f17_ACTION_NUM = new BigDecimal("0");
        f19_RESPONSE_CODE = 0L;
        f20_COMMUNICATION_AREA = " ";
        f130_COMM_DOB_SPLIT_DD = new BigDecimal("0");
        f131_COMM_DOB_SPLIT_MM = new BigDecimal("0");
        f132_COMM_DOB_SPLIT_YYYY = new BigDecimal("0");
        f134_COMM_ADDR_SPLIT1 = "                                                            ";
        f135_COMM_ADDR_SPLIT2 = "                                                            ";
        f136_COMM_ADDR_SPLIT3 = "                                        ";
        f138_WS_COMM_EYE = "    ";
        f139_WS_COMM_SCODE = "      ";
        f140_WS_COMM_CUSTNO = "          ";
        f141_WS_COMM_NAME = "                                                            ";
        f142_WS_COMM_ADDR = "                                                                                                                                                                ";
        f143_WS_COMM_DOB = new BigDecimal("0");
        f153_INQACCCU_PROGRAM = "INQACCCU";
        f192_DUMP_TITLE = "BNK1CCA DUMP NOW";
        f193_COMPANY_NAME_FULL = "                                ";
        f203_WS_ORIG_DATE_DD_X = "  ";
        f205_WS_ORIG_DATE_MM_X = "  ";
        f207_WS_ORIG_DATE_YYYY_X = "    ";
        f214_WS_ABEND_PGM = "ABNDPROC";
        Cobol.moveFigurative(Figurative.ZEROS, f189_NUMBER_OF_ACCOUNTS_DISPLAY, CS);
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
        return Cobol.num(f268_GG_RETURN_CODE, CS).intValue();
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
            Cobol.move(task.transid(), f239_EIBTRNID, CS);
            Cobol.move(task.termid() == null ? "" : task.termid(), f241_EIBTRMID, CS);
            Cobol.store(f240_EIBTASKN, BigDecimal.valueOf(task.taskNumber()), false, CS);
            java.time.LocalDateTime now = task.now();
            Cobol.store(f238_EIBDATE, BigDecimal.valueOf((now.getYear() - 1900) * 1000L + now.getDayOfYear()), false, CS);
            Cobol.store(f237_EIBTIME, BigDecimal.valueOf(now.getHour() * 10000L + now.getMinute() * 100L + now.getSecond()), false, CS);
            switch (task.aid() == null ? "" : task.aid()) {
                case "NULL" -> Cobol.move(f93_DFHNULL, f245_EIBAID, CS);
                case "ENTER" -> Cobol.move(f94_DFHENTER, f245_EIBAID, CS);
                case "CLEAR" -> Cobol.move(f95_DFHCLEAR, f245_EIBAID, CS);
                case "CLRP" -> Cobol.move(f96_DFHCLRP, f245_EIBAID, CS);
                case "PEN" -> Cobol.move(f97_DFHPEN, f245_EIBAID, CS);
                case "OPID" -> Cobol.move(f98_DFHOPID, f245_EIBAID, CS);
                case "MSRE" -> Cobol.move(f99_DFHMSRE, f245_EIBAID, CS);
                case "STRF" -> Cobol.move(f100_DFHSTRF, f245_EIBAID, CS);
                case "TRIG" -> Cobol.move(f101_DFHTRIG, f245_EIBAID, CS);
                case "PA1" -> Cobol.move(f102_DFHPA1, f245_EIBAID, CS);
                case "PA2" -> Cobol.move(f103_DFHPA2, f245_EIBAID, CS);
                case "PA3" -> Cobol.move(f104_DFHPA3, f245_EIBAID, CS);
                case "PF1" -> Cobol.move(f105_DFHPF1, f245_EIBAID, CS);
                case "PF2" -> Cobol.move(f106_DFHPF2, f245_EIBAID, CS);
                case "PF3" -> Cobol.move(f107_DFHPF3, f245_EIBAID, CS);
                case "PF4" -> Cobol.move(f108_DFHPF4, f245_EIBAID, CS);
                case "PF5" -> Cobol.move(f109_DFHPF5, f245_EIBAID, CS);
                case "PF6" -> Cobol.move(f110_DFHPF6, f245_EIBAID, CS);
                case "PF7" -> Cobol.move(f111_DFHPF7, f245_EIBAID, CS);
                case "PF8" -> Cobol.move(f112_DFHPF8, f245_EIBAID, CS);
                case "PF9" -> Cobol.move(f113_DFHPF9, f245_EIBAID, CS);
                case "PF10" -> Cobol.move(f114_DFHPF10, f245_EIBAID, CS);
                case "PF11" -> Cobol.move(f115_DFHPF11, f245_EIBAID, CS);
                case "PF12" -> Cobol.move(f116_DFHPF12, f245_EIBAID, CS);
                case "PF13" -> Cobol.move(f117_DFHPF13, f245_EIBAID, CS);
                case "PF14" -> Cobol.move(f118_DFHPF14, f245_EIBAID, CS);
                case "PF15" -> Cobol.move(f119_DFHPF15, f245_EIBAID, CS);
                case "PF16" -> Cobol.move(f120_DFHPF16, f245_EIBAID, CS);
                case "PF17" -> Cobol.move(f121_DFHPF17, f245_EIBAID, CS);
                case "PF18" -> Cobol.move(f122_DFHPF18, f245_EIBAID, CS);
                case "PF19" -> Cobol.move(f123_DFHPF19, f245_EIBAID, CS);
                case "PF20" -> Cobol.move(f124_DFHPF20, f245_EIBAID, CS);
                case "PF21" -> Cobol.move(f125_DFHPF21, f245_EIBAID, CS);
                case "PF22" -> Cobol.move(f126_DFHPF22, f245_EIBAID, CS);
                case "PF23" -> Cobol.move(f127_DFHPF23, f245_EIBAID, CS);
                case "PF24" -> Cobol.move(f128_DFHPF24, f245_EIBAID, CS);
                default -> { }
            }
            Object ca = task.hasCommarea() ? task.commarea(Object.class) : null;
            int calen = 0;
            if (ca instanceof Bnk1ccaWsCommArea x) {
                in_Bnk1ccaWsCommArea(x, s_DFHCOMMAREA, 0);
                caBack = () -> fill_Bnk1ccaWsCommArea(x, s_DFHCOMMAREA, 0);
                calen = DetCics.eibCalen(task, 248);
            } else if (ca instanceof AbndprocDfhcommarea x) {
                in_AbndprocDfhcommarea(x, s_DFHCOMMAREA, 0);
                caBack = () -> fill_AbndprocDfhcommarea(x, s_DFHCOMMAREA, 0);
                calen = DetCics.eibCalen(task, 681);
            } else if (ca instanceof InqacccuDfhcommarea x) {
                in_InqacccuDfhcommarea(x, s_DFHCOMMAREA, 0);
                caBack = () -> fill_InqacccuDfhcommarea(x, s_DFHCOMMAREA, 0);
                calen = DetCics.eibCalen(task, 1985);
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
            Cobol.store(f244_EIBCALEN, BigDecimal.valueOf(calen), false, CS);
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

    public Bnk1ccaWsCommArea handleTransaction(String transid, Bnk1ccaWsCommArea request) {
        CicsTask.Region region = CicsTask.region();
        CicsTask task = region.transaction(transid, request);
        region.run(task, "BNK1CCA", this::runTask);
        return task.returned(Bnk1ccaWsCommArea.class);
    }

    public Bnk1ccaWsCommArea handleTransaction(String transid, Bnk1ccaWsCommArea request, byte[] area) {
        CicsTask.Region region = CicsTask.region();
        CicsTask task = region.transaction(transid, request, area);
        region.run(task, "BNK1CCA", this::runTask);
        lastAnswerBytes = task.returnedBytes();
        return task.returned(Bnk1ccaWsCommArea.class);
    }

    // @facade-helper: the bytes the last byte-carrying handleTransaction answered
    private byte[] lastAnswerBytes;

    /** The bytes the last byte-carrying handleTransaction's RETURN passed on (a copy; null: none).
     *  @facade-helper */
    public byte[] lastAnswerBytes() { return DetCics.copyBytes(lastAnswerBytes); }


    private static Dd dd(List<Dd> dds, String name) {
        return dds.stream().filter(d -> name.equals(d.name())).findFirst().orElse(null);
    }

    /** The batch entry. */
    public int runBatch(List<Dd> dds, String parm) {
        boolean truncBefore = Cobol.swapTruncBinary(true);  // TRUNC(STD)
        boolean pfdBefore = Cobol.swapNumprocPfd(false);  // NUMPROC(NOPFD)
        try {
            initialState();
            try {
                perform(0, 26);
            } catch (Goback g) {
                // the program ended
            }
            return Cobol.num(f268_GG_RETURN_CODE, CS).intValue();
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

    /** A010. */
    private int p1() {
        // EVALUATE TRUE
        if ((Cobol.num(f244_EIBCALEN, CS).compareTo(BigDecimal.ZERO) == 0)) {
            // MOVE LOW-VALUE TO BNK1ACCO
            Cobol.moveFigurative(Figurative.LOW_VALUES, f54_BNK1ACCO, CS);
            // MOVE -1 TO CUSTNOL
            Cobol.move(DM1, f29_CUSTNOL, CS);
            // SET SEND-ERASE TO TRUE
            f15_SEND_FLAG = "1";
            // PERFORM SEND-MAP
            perform(15, 17);
        } else if ((((Cobol.compare(f245_EIBAID, f102_DFHPA1, CS) == 0 || Cobol.compare(f245_EIBAID, f103_DFHPA2, CS) == 0) || Cobol.compare(f245_EIBAID, f104_DFHPA3, CS) == 0))) {
            // CONTINUE
        } else if ((Cobol.compare(f245_EIBAID, f107_DFHPF3, CS) == 0)) {
            // EXEC CICS RETURN TRANSID('OMEN') IMMEDIATE RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
            int[] rr1 = task.returnImmediate("OMEN".strip(), null, null);
            if (rr1[0] == 0) { caBack.run(); throw new Goback(); }
            Cobol.store(f265_EIBRESP, BigDecimal.valueOf(rr1[0]), false, CS);
            Cobol.store(f266_EIBRESP2, BigDecimal.valueOf(rr1[1]), false, CS);
            f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(rr1[0]), 8, true, false, CS);
            f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(rr1[1]), 8, true, false, CS);
        } else if (((Cobol.compare(f245_EIBAID, f92_DFHAID, CS) == 0 || Cobol.compare(f245_EIBAID, f116_DFHPF12, CS) == 0))) {
            // PERFORM SEND-TERMINATION-MSG
            perform(18, 20);
            // EXEC CICS RETURN END-EXEC
            caBack.run();
            task.returnTransid(null, null);
            if (true) throw new Goback();
        } else if ((Cobol.compare(f245_EIBAID, f95_DFHCLEAR, CS) == 0)) {
            // EXEC CICS SEND CONTROL ERASE FREEKB END-EXEC
            task.sendControl(null, "ERASE", "FREEKB");
            Cobol.store(f265_EIBRESP, BigDecimal.valueOf(0), false, CS);
            Cobol.store(f266_EIBRESP2, BigDecimal.valueOf(0), false, CS);
            if (0 != 0) {
                int to = condition(DetCics.condition(0));
                if (to >= 0) return GOTO | to;
            }
            // EXEC CICS RETURN END-EXEC
            caBack.run();
            task.returnTransid(null, null);
            if (true) throw new Goback();
        } else if ((Cobol.compare(f245_EIBAID, f94_DFHENTER, CS) == 0)) {
            // PERFORM PROCESS-MAP
            perform(3, 5);
        } else if (true) {
            // MOVE LOW-VALUES TO BNK1ACCO
            Cobol.moveFigurative(Figurative.LOW_VALUES, f54_BNK1ACCO, CS);
            // MOVE 'Invalid key pressed.' TO MESSAGEO
            Cobol.move("Invalid key pressed.", f84_MESSAGEO, CS);
            // MOVE -1 TO CUSTNOL
            Cobol.move(DM1, f29_CUSTNOL, CS);
            // SET SEND-DATAONLY-ALARM TO TRUE
            f15_SEND_FLAG = "3";
            // PERFORM SEND-MAP
            perform(15, 17);
        }
        // EXEC CICS RETURN TRANSID('OCCA') COMMAREA(WS-COMM-AREA) LENGTH(248) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
        pack_f137_WS_COMM_AREA();
        int[] rr2 = task.returnTransidResp("OCCA".strip(), out_Bnk1ccaWsCommArea(f137_WS_COMM_AREA.storage(), f137_WS_COMM_AREA.offset()), 248, Cobol.commarea(f137_WS_COMM_AREA, 248).bytes);
        if (rr2[0] == 0) { caBack.run(); throw new Goback(); }
        Cobol.store(f265_EIBRESP, BigDecimal.valueOf(rr2[0]), false, CS);
        Cobol.store(f266_EIBRESP2, BigDecimal.valueOf(rr2[1]), false, CS);
        f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(rr2[0]), 8, true, false, CS);
        f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(rr2[1]), 8, true, false, CS);
        // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
        if (!(f2_WS_CICS_RESP == 0L)) {
            // INITIALIZE ABNDINFO-REC
            Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 12, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 20, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 24, 10, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 34, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 42, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 46, 8, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 81, 600, false), CS);
            // MOVE EIBRESP TO ABND-RESPCODE
            Cobol.move(f265_EIBRESP, f225_ABND_RESPCODE, CS);
            // MOVE EIBRESP2 TO ABND-RESP2CODE
            Cobol.move(f266_EIBRESP2, f226_ABND_RESP2CODE, CS);
            // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
            DetCics.putText(f219_ABND_APPLID, task.assignApplid(), CS);
            // MOVE EIBTASKN TO ABND-TASKNO-KEY
            Cobol.move(f240_EIBTASKN, f218_ABND_TASKNO_KEY, CS);
            // MOVE EIBTRNID TO ABND-TRANID
            Cobol.move(f239_EIBTRNID, f220_ABND_TRANID, CS);
            // PERFORM POPULATE-TIME-DATE
            perform(24, 26);
            // MOVE WS-ORIG-DATE TO ABND-DATE
            Cobol.move(f195_WS_ORIG_DATE, f221_ABND_DATE, CS);
            // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
            Cobol.string(f222_ABND_TIME, null, CS, Cobol.StringPart.size(f211_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f212_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f212_WS_TIME_NOW_GRP_MM));
            // MOVE WS-U-TIME TO ABND-UTIME-KEY
            Cobol.move(f194_WS_U_TIME, f217_ABND_UTIME_KEY, CS);
            // MOVE 'HBNK' TO ABND-CODE
            Cobol.move("HBNK", f223_ABND_CODE, CS);
            // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
            DetCics.putText(f224_ABND_PROGRAM, "BNK1CCA ", CS);
            // MOVE ZEROS TO ABND-SQLCODE
            Cobol.moveFigurative(Figurative.ZEROS, f227_ABND_SQLCODE, CS);
            // STRING 'A010 - RETURN TRANSID(OCCA) FAIL' DELIMITED BY SIZE, 'EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY SIZ
            Cobol.string(f228_ABND_FREEFORM, null, CS, Cobol.StringPart.size("A010 - RETURN TRANSID(OCCA) FAIL", CS), Cobol.StringPart.size("EIBRESP=", CS), Cobol.StringPart.size(f225_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f226_ABND_RESP2CODE));
            // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
            Storage cw5 = Cobol.commarea(f215_ABNDINFO_REC, 681);
            AbndprocDfhcommarea ca4 = out_AbndprocDfhcommarea(Cobol.commarea(f215_ABNDINFO_REC, 681), 0);
            String lr3 = task.link(f214_WS_ABEND_PGM.strip(), ca4, 681, cw5.bytes);
            if ("NORMAL".equals(lr3)) {
                if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca4, cw5, 0); }
                Cobol.commareaBack(cw5, f215_ABNDINFO_REC);
            }
            String exit6 = task.abendExit();
            if (exit6 != null) return GOTO | paragraph(exit6);
            if (task.ended()) throw abended();
            Cobol.store(f265_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr3)), false, CS);
            Cobol.store(f266_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
            if (DetCics.resp(lr3) != 0) {
                int to = condition(DetCics.condition(DetCics.resp(lr3)));
                if (to >= 0) return GOTO | to;
            }
            // INITIALIZE WS-FAIL-INFO
            pack_f4_WS_FAIL_INFO();
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 9, 70, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 85, 10, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 102, 10, 0, false, false, false), CS);
            unpack_f4_WS_FAIL_INFO();
            // MOVE 'BNK1CCA - A010 - RETURN TRANSID(OCCA) FAIL' TO WS-CICS-FAIL-MSG
            f6_WS_CICS_FAIL_MSG = "BNK1CCA - A010 - RETURN TRANSID(OCCA) FAIL                            ";
            // MOVE WS-CICS-RESP TO WS-CICS-RESP-DISP
            Cobol.move(BigDecimal.valueOf(f2_WS_CICS_RESP), f8_WS_CICS_RESP_DISP, CS);
            // MOVE WS-CICS-RESP2 TO WS-CICS-RESP2-DISP
            Cobol.move(BigDecimal.valueOf(f3_WS_CICS_RESP2), f10_WS_CICS_RESP2_DISP, CS);
            // PERFORM ABEND-THIS-TASK
            perform(21, 23);
        }
        return 2;
    }

    /** A999. */
    private int p2() {
        // EXIT
        return 3;
    }

    /** PROCESS-MAP. */
    private int p3() {

        return 4;
    }

    /** PM010. */
    private int p4() {
        // PERFORM RECEIVE-MAP
        perform(6, 8);
        // PERFORM EDIT-DATA
        perform(9, 11);
        // IF VALID-DATA
        if (isValidData()) {
            // PERFORM GET-CUST-DATA
            perform(12, 14);
        }
        // SET SEND-DATAONLY-ALARM TO TRUE
        f15_SEND_FLAG = "3";
        // PERFORM SEND-MAP
        perform(15, 17);
        return 5;
    }

    /** PM999. */
    private int p5() {
        // EXIT
        return 6;
    }

    /** RECEIVE-MAP. */
    private int p6() {

        return 7;
    }

    /** RM010. */
    private int p7() {
        // INITIALIZE BNK1ACCI
        Cobol.moveFigurative(Figurative.ZEROS, Field.binary(f21_BNK1ACCI.storage(), f21_BNK1ACCI.offset() + 12, 4, 0, true, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f21_BNK1ACCI.storage(), f21_BNK1ACCI.offset() + 14, 1, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f21_BNK1ACCI.storage(), f21_BNK1ACCI.offset() + 20, 60, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.binary(f21_BNK1ACCI.storage(), f21_BNK1ACCI.offset() + 80, 4, 0, true, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f21_BNK1ACCI.storage(), f21_BNK1ACCI.offset() + 82, 1, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f21_BNK1ACCI.storage(), f21_BNK1ACCI.offset() + 88, 10, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.binary(f21_BNK1ACCI.storage(), f21_BNK1ACCI.offset() + 98, 4, 0, true, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f21_BNK1ACCI.storage(), f21_BNK1ACCI.offset() + 100, 1, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f21_BNK1ACCI.storage(), f21_BNK1ACCI.offset() + 100, 1, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f21_BNK1ACCI.storage(), f21_BNK1ACCI.offset() + 106, 79, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.binary(f21_BNK1ACCI.storage(), f21_BNK1ACCI.offset() + 185, 4, 0, true, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f21_BNK1ACCI.storage(), f21_BNK1ACCI.offset() + 187, 1, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f21_BNK1ACCI.storage(), f21_BNK1ACCI.offset() + 187, 1, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f21_BNK1ACCI.storage(), f21_BNK1ACCI.offset() + 193, 79, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.binary(f21_BNK1ACCI.storage(), f21_BNK1ACCI.offset() + 272, 4, 0, true, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f21_BNK1ACCI.storage(), f21_BNK1ACCI.offset() + 274, 1, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f21_BNK1ACCI.storage(), f21_BNK1ACCI.offset() + 274, 1, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f21_BNK1ACCI.storage(), f21_BNK1ACCI.offset() + 280, 79, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.binary(f21_BNK1ACCI.storage(), f21_BNK1ACCI.offset() + 359, 4, 0, true, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f21_BNK1ACCI.storage(), f21_BNK1ACCI.offset() + 361, 1, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f21_BNK1ACCI.storage(), f21_BNK1ACCI.offset() + 361, 1, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f21_BNK1ACCI.storage(), f21_BNK1ACCI.offset() + 367, 79, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.binary(f21_BNK1ACCI.storage(), f21_BNK1ACCI.offset() + 446, 4, 0, true, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f21_BNK1ACCI.storage(), f21_BNK1ACCI.offset() + 448, 1, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f21_BNK1ACCI.storage(), f21_BNK1ACCI.offset() + 448, 1, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f21_BNK1ACCI.storage(), f21_BNK1ACCI.offset() + 454, 79, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.binary(f21_BNK1ACCI.storage(), f21_BNK1ACCI.offset() + 533, 4, 0, true, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f21_BNK1ACCI.storage(), f21_BNK1ACCI.offset() + 535, 1, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f21_BNK1ACCI.storage(), f21_BNK1ACCI.offset() + 535, 1, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f21_BNK1ACCI.storage(), f21_BNK1ACCI.offset() + 541, 79, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.binary(f21_BNK1ACCI.storage(), f21_BNK1ACCI.offset() + 620, 4, 0, true, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f21_BNK1ACCI.storage(), f21_BNK1ACCI.offset() + 622, 1, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f21_BNK1ACCI.storage(), f21_BNK1ACCI.offset() + 622, 1, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f21_BNK1ACCI.storage(), f21_BNK1ACCI.offset() + 628, 79, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.binary(f21_BNK1ACCI.storage(), f21_BNK1ACCI.offset() + 707, 4, 0, true, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f21_BNK1ACCI.storage(), f21_BNK1ACCI.offset() + 709, 1, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f21_BNK1ACCI.storage(), f21_BNK1ACCI.offset() + 709, 1, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f21_BNK1ACCI.storage(), f21_BNK1ACCI.offset() + 715, 79, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.binary(f21_BNK1ACCI.storage(), f21_BNK1ACCI.offset() + 794, 4, 0, true, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f21_BNK1ACCI.storage(), f21_BNK1ACCI.offset() + 796, 1, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f21_BNK1ACCI.storage(), f21_BNK1ACCI.offset() + 796, 1, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f21_BNK1ACCI.storage(), f21_BNK1ACCI.offset() + 802, 79, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.binary(f21_BNK1ACCI.storage(), f21_BNK1ACCI.offset() + 881, 4, 0, true, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f21_BNK1ACCI.storage(), f21_BNK1ACCI.offset() + 883, 1, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f21_BNK1ACCI.storage(), f21_BNK1ACCI.offset() + 883, 1, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f21_BNK1ACCI.storage(), f21_BNK1ACCI.offset() + 889, 79, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.binary(f21_BNK1ACCI.storage(), f21_BNK1ACCI.offset() + 968, 4, 0, true, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f21_BNK1ACCI.storage(), f21_BNK1ACCI.offset() + 970, 1, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f21_BNK1ACCI.storage(), f21_BNK1ACCI.offset() + 976, 79, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.binary(f21_BNK1ACCI.storage(), f21_BNK1ACCI.offset() + 1055, 4, 0, true, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f21_BNK1ACCI.storage(), f21_BNK1ACCI.offset() + 1057, 1, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f21_BNK1ACCI.storage(), f21_BNK1ACCI.offset() + 1063, 1, false), CS);
        // EXEC CICS RECEIVE MAP('BNK1ACC') MAPSET('BNK1ACC') INTO(BNK1ACCI) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
        int[] planned10 = task.planned("RECEIVE-MAP", "BNK1ACC");
        java.util.Optional<Bnk1accScreen> received7 = planned10[0] != 0 ? java.util.Optional.empty() : task.receive("BNK1ACC", "BNK1ACC", Bnk1accScreen.class);
        int resp9 = planned10[0] != 0 ? planned10[0] : received7.isPresent() ? 0 : 36;
        if (received7.isPresent()) {
            java.util.Arrays.fill(f21_BNK1ACCI.storage().bytes, f21_BNK1ACCI.offset(), f21_BNK1ACCI.offset() + f21_BNK1ACCI.length(), (byte) 0);
            java.util.Map<String, String> typed8 = received7.get().screenValues();
            if (typed8.get("COMPANY") != null) {
                DetCics.typed(f28_COMPANYI, f23_COMPANYL, typed8.get("COMPANY"), CS);
            }
            if (typed8.get("CUSTNO") != null) {
                com.gitgalaxy.modernized.cobolrt.cics.DetJustify.place(f34_CUSTNOI, f29_CUSTNOL, typed8.get("CUSTNO"), CS, "RIGHT,ZERO");
            }
            if (typed8.get("ACCOUNT.1") != null) {
                DetCics.typed(f41_ACCOUNTI.at(1, 87), f36_ACCOUNTL.at(1, 87), typed8.get("ACCOUNT.1"), CS);
            }
            if (typed8.get("ACCOUNT.2") != null) {
                DetCics.typed(f41_ACCOUNTI.at(2, 87), f36_ACCOUNTL.at(2, 87), typed8.get("ACCOUNT.2"), CS);
            }
            if (typed8.get("ACCOUNT.3") != null) {
                DetCics.typed(f41_ACCOUNTI.at(3, 87), f36_ACCOUNTL.at(3, 87), typed8.get("ACCOUNT.3"), CS);
            }
            if (typed8.get("ACCOUNT.4") != null) {
                DetCics.typed(f41_ACCOUNTI.at(4, 87), f36_ACCOUNTL.at(4, 87), typed8.get("ACCOUNT.4"), CS);
            }
            if (typed8.get("ACCOUNT.5") != null) {
                DetCics.typed(f41_ACCOUNTI.at(5, 87), f36_ACCOUNTL.at(5, 87), typed8.get("ACCOUNT.5"), CS);
            }
            if (typed8.get("ACCOUNT.6") != null) {
                DetCics.typed(f41_ACCOUNTI.at(6, 87), f36_ACCOUNTL.at(6, 87), typed8.get("ACCOUNT.6"), CS);
            }
            if (typed8.get("ACCOUNT.7") != null) {
                DetCics.typed(f41_ACCOUNTI.at(7, 87), f36_ACCOUNTL.at(7, 87), typed8.get("ACCOUNT.7"), CS);
            }
            if (typed8.get("ACCOUNT.8") != null) {
                DetCics.typed(f41_ACCOUNTI.at(8, 87), f36_ACCOUNTL.at(8, 87), typed8.get("ACCOUNT.8"), CS);
            }
            if (typed8.get("ACCOUNT.9") != null) {
                DetCics.typed(f41_ACCOUNTI.at(9, 87), f36_ACCOUNTL.at(9, 87), typed8.get("ACCOUNT.9"), CS);
            }
            if (typed8.get("ACCOUNT.10") != null) {
                DetCics.typed(f41_ACCOUNTI.at(10, 87), f36_ACCOUNTL.at(10, 87), typed8.get("ACCOUNT.10"), CS);
            }
            if (typed8.get("MESSAGE") != null) {
                DetCics.typed(f47_MESSAGEI, f42_MESSAGEL, typed8.get("MESSAGE"), CS);
            }
            if (typed8.get("DUMMY") != null) {
                DetCics.typed(f53_DUMMYI, f48_DUMMYL, typed8.get("DUMMY"), CS);
            }
        }
        Cobol.store(f265_EIBRESP, BigDecimal.valueOf(resp9), false, CS);
        Cobol.store(f266_EIBRESP2, BigDecimal.valueOf(0), false, CS);
        f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(resp9), 8, true, false, CS);
        f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(0), 8, true, false, CS);
        // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
        if (!(f2_WS_CICS_RESP == 0L)) {
            // INITIALIZE ABNDINFO-REC
            Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 12, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 20, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 24, 10, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 34, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 42, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 46, 8, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 81, 600, false), CS);
            // MOVE EIBRESP TO ABND-RESPCODE
            Cobol.move(f265_EIBRESP, f225_ABND_RESPCODE, CS);
            // MOVE EIBRESP2 TO ABND-RESP2CODE
            Cobol.move(f266_EIBRESP2, f226_ABND_RESP2CODE, CS);
            // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
            DetCics.putText(f219_ABND_APPLID, task.assignApplid(), CS);
            // MOVE EIBTASKN TO ABND-TASKNO-KEY
            Cobol.move(f240_EIBTASKN, f218_ABND_TASKNO_KEY, CS);
            // MOVE EIBTRNID TO ABND-TRANID
            Cobol.move(f239_EIBTRNID, f220_ABND_TRANID, CS);
            // PERFORM POPULATE-TIME-DATE
            perform(24, 26);
            // MOVE WS-ORIG-DATE TO ABND-DATE
            Cobol.move(f195_WS_ORIG_DATE, f221_ABND_DATE, CS);
            // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
            Cobol.string(f222_ABND_TIME, null, CS, Cobol.StringPart.size(f211_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f212_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f212_WS_TIME_NOW_GRP_MM));
            // MOVE WS-U-TIME TO ABND-UTIME-KEY
            Cobol.move(f194_WS_U_TIME, f217_ABND_UTIME_KEY, CS);
            // MOVE 'HBNK' TO ABND-CODE
            Cobol.move("HBNK", f223_ABND_CODE, CS);
            // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
            DetCics.putText(f224_ABND_PROGRAM, "BNK1CCA ", CS);
            // MOVE ZEROS TO ABND-SQLCODE
            Cobol.moveFigurative(Figurative.ZEROS, f227_ABND_SQLCODE, CS);
            // STRING 'RM010 - RECEIVE MAP FAIL.' DELIMITED BY SIZE, 'EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY SIZE, ABND
            Cobol.string(f228_ABND_FREEFORM, null, CS, Cobol.StringPart.size("RM010 - RECEIVE MAP FAIL.", CS), Cobol.StringPart.size("EIBRESP=", CS), Cobol.StringPart.size(f225_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f226_ABND_RESP2CODE));
            // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
            Storage cw13 = Cobol.commarea(f215_ABNDINFO_REC, 681);
            AbndprocDfhcommarea ca12 = out_AbndprocDfhcommarea(Cobol.commarea(f215_ABNDINFO_REC, 681), 0);
            String lr11 = task.link(f214_WS_ABEND_PGM.strip(), ca12, 681, cw13.bytes);
            if ("NORMAL".equals(lr11)) {
                if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca12, cw13, 0); }
                Cobol.commareaBack(cw13, f215_ABNDINFO_REC);
            }
            String exit14 = task.abendExit();
            if (exit14 != null) return GOTO | paragraph(exit14);
            if (task.ended()) throw abended();
            Cobol.store(f265_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr11)), false, CS);
            Cobol.store(f266_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
            if (DetCics.resp(lr11) != 0) {
                int to = condition(DetCics.condition(DetCics.resp(lr11)));
                if (to >= 0) return GOTO | to;
            }
            // INITIALIZE WS-FAIL-INFO
            pack_f4_WS_FAIL_INFO();
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 9, 70, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 85, 10, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 102, 10, 0, false, false, false), CS);
            unpack_f4_WS_FAIL_INFO();
            // MOVE 'BNKMENU - RM010 - RECEIVE MAP FAIL ' TO WS-CICS-FAIL-MSG
            f6_WS_CICS_FAIL_MSG = "BNKMENU - RM010 - RECEIVE MAP FAIL                                    ";
            // MOVE WS-CICS-RESP TO WS-CICS-RESP-DISP
            Cobol.move(BigDecimal.valueOf(f2_WS_CICS_RESP), f8_WS_CICS_RESP_DISP, CS);
            // MOVE WS-CICS-RESP2 TO WS-CICS-RESP2-DISP
            Cobol.move(BigDecimal.valueOf(f3_WS_CICS_RESP2), f10_WS_CICS_RESP2_DISP, CS);
            // PERFORM ABEND-THIS-TASK
            perform(21, 23);
        }
        return 8;
    }

    /** RM999. */
    private int p8() {
        // EXIT
        return 9;
    }

    /** EDIT-DATA. */
    private int p9() {

        return 10;
    }

    /** ED010. */
    private int p10() {
        // IF CUSTNOI NOT NUMERIC
        if (!(Cobol.isNumeric(f34_CUSTNOI, CS))) {
            // MOVE 'Please enter a customer number.' TO MESSAGEO
            Cobol.move("Please enter a customer number.", f84_MESSAGEO, CS);
            // MOVE 'N' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "N";
        }
        return 11;
    }

    /** ED999. */
    private int p11() {
        // EXIT
        return 12;
    }

    /** GET-CUST-DATA. */
    private int p12() {

        return 13;
    }

    /** GCD010. */
    private int p13() {
        // MOVE 20 TO NUMBER-OF-ACCOUNTS
        Cobol.move(D20, f155_NUMBER_OF_ACCOUNTS, CS);
        // MOVE 'N' TO COMM-SUCCESS OF INQACCCU-COMMAREA
        Cobol.move("N", f157_COMM_SUCCESS, CS);
        // MOVE CUSTNOI TO CUSTOMER-NUMBER OF INQACCCU-COMMAREA
        Cobol.move(f34_CUSTNOI, f156_CUSTOMER_NUMBER, CS);
        // SET COMM-PCB-POINTER TO NULL
        Cobol.moveFigurative(Figurative.LOW_VALUES, f160_COMM_PCB_POINTER, CS);
        // EXEC CICS LINK PROGRAM(INQACCCU-PROGRAM) COMMAREA(INQACCCU-COMMAREA) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) SYNCONRETURN END-EXEC
        Storage cw17 = Cobol.commarea(f154_INQACCCU_COMMAREA, 1985);
        InqacccuDfhcommarea ca16 = out_InqacccuDfhcommarea(Cobol.commarea(f154_INQACCCU_COMMAREA, 1985), 0);
        String lr15 = task.link(f153_INQACCCU_PROGRAM.strip(), ca16, 1985, cw17.bytes);
        if ("NORMAL".equals(lr15)) {
            if (!task.linkAreaBack()) { in_InqacccuDfhcommarea(ca16, cw17, 0); }
            Cobol.commareaBack(cw17, f154_INQACCCU_COMMAREA);
        }
        String exit18 = task.abendExit();
        if (exit18 != null) return GOTO | paragraph(exit18);
        if (task.ended()) throw abended();
        Cobol.store(f265_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr15)), false, CS);
        Cobol.store(f266_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
        f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(DetCics.resp(lr15)), 8, true, false, CS);
        f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(task.transferResp2()), 8, true, false, CS);
        // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
        if (!(f2_WS_CICS_RESP == 0L)) {
            // INITIALIZE ABNDINFO-REC
            Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 12, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 20, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 24, 10, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 34, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 42, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 46, 8, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 81, 600, false), CS);
            // MOVE EIBRESP TO ABND-RESPCODE
            Cobol.move(f265_EIBRESP, f225_ABND_RESPCODE, CS);
            // MOVE EIBRESP2 TO ABND-RESP2CODE
            Cobol.move(f266_EIBRESP2, f226_ABND_RESP2CODE, CS);
            // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
            DetCics.putText(f219_ABND_APPLID, task.assignApplid(), CS);
            // MOVE EIBTASKN TO ABND-TASKNO-KEY
            Cobol.move(f240_EIBTASKN, f218_ABND_TASKNO_KEY, CS);
            // MOVE EIBTRNID TO ABND-TRANID
            Cobol.move(f239_EIBTRNID, f220_ABND_TRANID, CS);
            // PERFORM POPULATE-TIME-DATE
            perform(24, 26);
            // MOVE WS-ORIG-DATE TO ABND-DATE
            Cobol.move(f195_WS_ORIG_DATE, f221_ABND_DATE, CS);
            // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
            Cobol.string(f222_ABND_TIME, null, CS, Cobol.StringPart.size(f211_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f212_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f212_WS_TIME_NOW_GRP_MM));
            // MOVE WS-U-TIME TO ABND-UTIME-KEY
            Cobol.move(f194_WS_U_TIME, f217_ABND_UTIME_KEY, CS);
            // MOVE 'HBNK' TO ABND-CODE
            Cobol.move("HBNK", f223_ABND_CODE, CS);
            // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
            DetCics.putText(f224_ABND_PROGRAM, "BNK1CCA ", CS);
            // MOVE ZEROS TO ABND-SQLCODE
            Cobol.moveFigurative(Figurative.ZEROS, f227_ABND_SQLCODE, CS);
            // STRING 'GCD010 - LINK INQACCCU FAIL.' DELIMITED BY SIZE, 'EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY SIZE, A
            Cobol.string(f228_ABND_FREEFORM, null, CS, Cobol.StringPart.size("GCD010 - LINK INQACCCU FAIL.", CS), Cobol.StringPart.size("EIBRESP=", CS), Cobol.StringPart.size(f225_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f226_ABND_RESP2CODE));
            // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
            Storage cw21 = Cobol.commarea(f215_ABNDINFO_REC, 681);
            AbndprocDfhcommarea ca20 = out_AbndprocDfhcommarea(Cobol.commarea(f215_ABNDINFO_REC, 681), 0);
            String lr19 = task.link(f214_WS_ABEND_PGM.strip(), ca20, 681, cw21.bytes);
            if ("NORMAL".equals(lr19)) {
                if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca20, cw21, 0); }
                Cobol.commareaBack(cw21, f215_ABNDINFO_REC);
            }
            String exit22 = task.abendExit();
            if (exit22 != null) return GOTO | paragraph(exit22);
            if (task.ended()) throw abended();
            Cobol.store(f265_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr19)), false, CS);
            Cobol.store(f266_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
            if (DetCics.resp(lr19) != 0) {
                int to = condition(DetCics.condition(DetCics.resp(lr19)));
                if (to >= 0) return GOTO | to;
            }
            // INITIALIZE WS-FAIL-INFO
            pack_f4_WS_FAIL_INFO();
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 9, 70, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 85, 10, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 102, 10, 0, false, false, false), CS);
            unpack_f4_WS_FAIL_INFO();
            // MOVE 'BNK1CCA - GCD010 - LINK INQACCCU FAIL ' TO WS-CICS-FAIL-MSG
            f6_WS_CICS_FAIL_MSG = "BNK1CCA - GCD010 - LINK INQACCCU  FAIL                                ";
            // MOVE WS-CICS-RESP TO WS-CICS-RESP-DISP
            Cobol.move(BigDecimal.valueOf(f2_WS_CICS_RESP), f8_WS_CICS_RESP_DISP, CS);
            // MOVE WS-CICS-RESP2 TO WS-CICS-RESP2-DISP
            Cobol.move(BigDecimal.valueOf(f3_WS_CICS_RESP2), f10_WS_CICS_RESP2_DISP, CS);
            // PERFORM ABEND-THIS-TASK
            perform(21, 23);
        }
        // IF CUSTOMER-FOUND = 'N'
        if (Cobol.compare(f159_CUSTOMER_FOUND, "N", CS) == 0) {
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f84_MESSAGEO, CS);
            // STRING 'Unable to find customer ' CUSTOMER-NUMBER DELIMITED BY SIZE INTO MESSAGEO
            Cobol.string(f84_MESSAGEO, null, CS, Cobol.StringPart.size("Unable to find customer ", CS), Cobol.StringPart.size(f156_CUSTOMER_NUMBER));
            // PERFORM VARYING WS-INDEX FROM 1 BY 1 UNTIL WS-INDEX > 10
            Cobol.move(D1, f186_WS_INDEX, CS);
            while (!(Cobol.num(f186_WS_INDEX, CS).compareTo(D10) > 0)) {
                // MOVE SPACES TO ACCOUNTO(WS-INDEX)
                Cobol.moveFigurative(Figurative.SPACES, f77_ACCOUNTO.at(Cobol.num(f186_WS_INDEX, CS).intValue(), 87), CS);
                Cobol.store(f186_WS_INDEX, Cobol.receiverNum(f186_WS_INDEX, CS).add(D1), false, CS);
            }
            // GO TO GCD999
            if (true) return GOTO | 14;
        }
        // PERFORM VARYING WS-INDEX FROM 1 BY 1 UNTIL WS-INDEX > 10
        Cobol.move(D1, f186_WS_INDEX, CS);
        while (!(Cobol.num(f186_WS_INDEX, CS).compareTo(D10) > 0)) {
            // MOVE SPACES to ACCOUNTO(ws-index)
            Cobol.moveFigurative(Figurative.SPACES, f77_ACCOUNTO.at(Cobol.num(f186_WS_INDEX, CS).intValue(), 87), CS);
            Cobol.store(f186_WS_INDEX, Cobol.receiverNum(f186_WS_INDEX, CS).add(D1), false, CS);
        }
        // IF NUMBER-OF-ACCOUNTS = ZERO
        if (Cobol.num(f155_NUMBER_OF_ACCOUNTS, CS).compareTo(BigDecimal.ZERO) == 0) {
            // MOVE 'No accounts found for customer' to MESSAGEO
            Cobol.move("No accounts found for customer", f84_MESSAGEO, CS);
        } else {
            // ELSE IF COMM-SUCCESS = 'N'
            if (Cobol.compare(f157_COMM_SUCCESS, "N", CS) == 0) {
                // MOVE SPACES TO MESSAGEO
                Cobol.moveFigurative(Figurative.SPACES, f84_MESSAGEO, CS);
                // STRING 'Error accessing accounts for customer ' CUSTOMER-NUMBER '.' DELIMITED BY SIZE INTO MESSAGEO
                Cobol.string(f84_MESSAGEO, null, CS, Cobol.StringPart.size("Error accessing accounts for customer ", CS), Cobol.StringPart.size(f156_CUSTOMER_NUMBER), Cobol.StringPart.size(".", CS));
            } else {
                // MOVE NUMBER-OF-ACCOUNTS TO NUMBER-OF-ACCOUNTS-DISPLAY
                Cobol.move(f155_NUMBER_OF_ACCOUNTS, f189_NUMBER_OF_ACCOUNTS_DISPLAY, CS);
                // MOVE SPACES TO MESSAGEO
                Cobol.moveFigurative(Figurative.SPACES, f84_MESSAGEO, CS);
                // STRING NUMBER-OF-ACCOUNTS-DISPLAY DELIMITED BY SIZE, ' accounts found' DELIMITED BY SIZE INTO MESSAGEO
                Cobol.string(f84_MESSAGEO, null, CS, Cobol.StringPart.size(f189_NUMBER_OF_ACCOUNTS_DISPLAY), Cobol.StringPart.size(" accounts found", CS));
            }
            // PERFORM VARYING WS-INDEX FROM 1 BY 1 UNTIL WS-INDEX > NUMBER-OF-ACCOUNTS OR WS-INDEX > 10
            Cobol.move(D1, f186_WS_INDEX, CS);
            while (!((Cobol.num(f186_WS_INDEX, CS).compareTo(Cobol.num(f155_NUMBER_OF_ACCOUNTS, CS)) > 0 || Cobol.num(f186_WS_INDEX, CS).compareTo(D10) > 0))) {
                // MOVE COMM-SCODE OF INQACCCU-COMMAREA(WS-INDEX) TO SCODE-CHAR
                Cobol.move(f164_COMM_SCODE.at(Cobol.num(f186_WS_INDEX, CS).intValue(), 98), f187_SCODE_CHAR, CS);
                // MOVE COMM-ACCNO(WS-INDEX) TO ACCNO-CHAR
                Cobol.move(f165_COMM_ACCNO.at(Cobol.num(f186_WS_INDEX, CS).intValue(), 98), f188_ACCNO_CHAR, CS);
                // MOVE SPACES TO ACCOUNTO(WS-INDEX)
                Cobol.moveFigurative(Figurative.SPACES, f77_ACCOUNTO.at(Cobol.num(f186_WS_INDEX, CS).intValue(), 87), CS);
                // MOVE ' ' TO WS-AVAIL-BAL-SIGN
                Cobol.move(" ", f190_WS_AVAIL_BAL_SIGN, CS);
                // MOVE ' ' TO WS-ACT-BAL-SIGN
                Cobol.move(" ", f191_WS_ACT_BAL_SIGN, CS);
                // IF COMM-AVAIL-BAL(WS-INDEX) < 0
                if (Cobol.cmpNum(f184_COMM_AVAIL_BAL.at(Cobol.num(f186_WS_INDEX, CS).intValue(), 98), CS).compareTo(D0) < 0) {
                    // MOVE '-' TO WS-AVAIL-BAL-SIGN
                    Cobol.move("-", f190_WS_AVAIL_BAL_SIGN, CS);
                } else {
                    // MOVE '+' TO WS-AVAIL-BAL-SIGN
                    Cobol.move("+", f190_WS_AVAIL_BAL_SIGN, CS);
                }
                // IF COMM-ACTUAL-BAL(WS-INDEX) < 0
                if (Cobol.cmpNum(f185_COMM_ACTUAL_BAL.at(Cobol.num(f186_WS_INDEX, CS).intValue(), 98), CS).compareTo(D0) < 0) {
                    // MOVE '-' TO WS-ACT-BAL-SIGN
                    Cobol.move("-", f191_WS_ACT_BAL_SIGN, CS);
                } else {
                    // MOVE '+' TO WS-ACT-BAL-SIGN
                    Cobol.move("+", f191_WS_ACT_BAL_SIGN, CS);
                }
                // MOVE COMM-AVAIL-BAL(WS-INDEX) TO WS-AVAIL-BAL-9
                Cobol.move(f184_COMM_AVAIL_BAL.at(Cobol.num(f186_WS_INDEX, CS).intValue(), 98), f145_WS_AVAIL_BAL_9, CS);
                // MOVE COMM-ACTUAL-BAL(WS-INDEX) TO WS-ACT-BAL-9
                Cobol.move(f185_COMM_ACTUAL_BAL.at(Cobol.num(f186_WS_INDEX, CS).intValue(), 98), f149_WS_ACT_BAL_9, CS);
                // STRING SCODE-CHAR DELIMITED BY SIZE ' ' DELIMITED BY SIZE ACCNO-CHAR DELIMITED BY SIZE ' ' DELIMITED BY SIZE COMM-ACC-TYPE(WS-INDEX) DELIMITED BY SIZE
                Cobol.string(f77_ACCOUNTO.at(Cobol.num(f186_WS_INDEX, CS).intValue(), 87), null, CS, Cobol.StringPart.size(f187_SCODE_CHAR), Cobol.StringPart.size("      ", CS), Cobol.StringPart.size(f188_ACCNO_CHAR), Cobol.StringPart.size("         ", CS), Cobol.StringPart.size(f166_COMM_ACC_TYPE.at(Cobol.num(f186_WS_INDEX, CS).intValue(), 98)), Cobol.StringPart.size("       ", CS), Cobol.StringPart.size(f190_WS_AVAIL_BAL_SIGN), Cobol.StringPart.size(f147_WS_AVAIL_BAL_X_PND), Cobol.StringPart.size(".", CS), Cobol.StringPart.size(f148_WS_AVAIL_BAL_X_PNCE), Cobol.StringPart.size("  ", CS), Cobol.StringPart.size(f191_WS_ACT_BAL_SIGN), Cobol.StringPart.size(f151_WS_ACT_BAL_X_PND), Cobol.StringPart.size(".", CS), Cobol.StringPart.size(f152_WS_ACT_BAL_X_PNCE));
                Cobol.store(f186_WS_INDEX, Cobol.receiverNum(f186_WS_INDEX, CS).add(D1), false, CS);
            }
        }
        return 14;
    }

    /** GCD999. */
    private int p14() {
        // EXIT
        return 15;
    }

    /** SEND-MAP. */
    private int p15() {

        return 16;
    }

    /** SM010. */
    private int p16() {
        // IF SEND-ERASE
        if (isSendErase()) {
            // EXEC CICS SEND MAP('BNK1ACC') MAPSET('BNK1ACC') FROM(BNK1ACCO) ERASE RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
            java.util.Map<String, String> values23 = new java.util.LinkedHashMap<>();
            CicsTask.MapSubfields sub24 = new CicsTask.MapSubfields();
            values23.put("COMPANY", Cobol.text(f62_COMPANYO, CS));
            DetCics.subfields(sub24, "COMPANY", f23_COMPANYL, f26_COMPANYA, f57_COMPANYC, f59_COMPANYH, CS);
            values23.put("CUSTNO", Cobol.text(f69_CUSTNOO, CS));
            DetCics.subfields(sub24, "CUSTNO", f29_CUSTNOL, f32_CUSTNOA, f64_CUSTNOC, f66_CUSTNOH, CS);
            values23.put("ACCOUNT.1", Cobol.text(f77_ACCOUNTO.at(1, 87), CS));
            DetCics.subfields(sub24, "ACCOUNT.1", f36_ACCOUNTL.at(1, 87), f39_ACCOUNTA.at(1, 87), f72_ACCOUNTC.at(1, 87), f74_ACCOUNTH.at(1, 87), CS);
            values23.put("ACCOUNT.2", Cobol.text(f77_ACCOUNTO.at(2, 87), CS));
            DetCics.subfields(sub24, "ACCOUNT.2", f36_ACCOUNTL.at(2, 87), f39_ACCOUNTA.at(2, 87), f72_ACCOUNTC.at(2, 87), f74_ACCOUNTH.at(2, 87), CS);
            values23.put("ACCOUNT.3", Cobol.text(f77_ACCOUNTO.at(3, 87), CS));
            DetCics.subfields(sub24, "ACCOUNT.3", f36_ACCOUNTL.at(3, 87), f39_ACCOUNTA.at(3, 87), f72_ACCOUNTC.at(3, 87), f74_ACCOUNTH.at(3, 87), CS);
            values23.put("ACCOUNT.4", Cobol.text(f77_ACCOUNTO.at(4, 87), CS));
            DetCics.subfields(sub24, "ACCOUNT.4", f36_ACCOUNTL.at(4, 87), f39_ACCOUNTA.at(4, 87), f72_ACCOUNTC.at(4, 87), f74_ACCOUNTH.at(4, 87), CS);
            values23.put("ACCOUNT.5", Cobol.text(f77_ACCOUNTO.at(5, 87), CS));
            DetCics.subfields(sub24, "ACCOUNT.5", f36_ACCOUNTL.at(5, 87), f39_ACCOUNTA.at(5, 87), f72_ACCOUNTC.at(5, 87), f74_ACCOUNTH.at(5, 87), CS);
            values23.put("ACCOUNT.6", Cobol.text(f77_ACCOUNTO.at(6, 87), CS));
            DetCics.subfields(sub24, "ACCOUNT.6", f36_ACCOUNTL.at(6, 87), f39_ACCOUNTA.at(6, 87), f72_ACCOUNTC.at(6, 87), f74_ACCOUNTH.at(6, 87), CS);
            values23.put("ACCOUNT.7", Cobol.text(f77_ACCOUNTO.at(7, 87), CS));
            DetCics.subfields(sub24, "ACCOUNT.7", f36_ACCOUNTL.at(7, 87), f39_ACCOUNTA.at(7, 87), f72_ACCOUNTC.at(7, 87), f74_ACCOUNTH.at(7, 87), CS);
            values23.put("ACCOUNT.8", Cobol.text(f77_ACCOUNTO.at(8, 87), CS));
            DetCics.subfields(sub24, "ACCOUNT.8", f36_ACCOUNTL.at(8, 87), f39_ACCOUNTA.at(8, 87), f72_ACCOUNTC.at(8, 87), f74_ACCOUNTH.at(8, 87), CS);
            values23.put("ACCOUNT.9", Cobol.text(f77_ACCOUNTO.at(9, 87), CS));
            DetCics.subfields(sub24, "ACCOUNT.9", f36_ACCOUNTL.at(9, 87), f39_ACCOUNTA.at(9, 87), f72_ACCOUNTC.at(9, 87), f74_ACCOUNTH.at(9, 87), CS);
            values23.put("ACCOUNT.10", Cobol.text(f77_ACCOUNTO.at(10, 87), CS));
            DetCics.subfields(sub24, "ACCOUNT.10", f36_ACCOUNTL.at(10, 87), f39_ACCOUNTA.at(10, 87), f72_ACCOUNTC.at(10, 87), f74_ACCOUNTH.at(10, 87), CS);
            values23.put("MESSAGE", Cobol.text(f84_MESSAGEO, CS));
            DetCics.subfields(sub24, "MESSAGE", f42_MESSAGEL, f45_MESSAGEA, f79_MESSAGEC, f81_MESSAGEH, CS);
            values23.put("DUMMY", Cobol.text(f91_DUMMYO, CS));
            DetCics.subfields(sub24, "DUMMY", f48_DUMMYL, f51_DUMMYA, f86_DUMMYC, f88_DUMMYH, CS);
            Bnk1accScreen screen25 = Bnk1accScreen.fromValues(values23);
            int[] planned26 = task.planned("SEND-MAP", "BNK1ACC");
            if (planned26[0] == 0) task.sendMap("BNK1ACC", "BNK1ACC", screen25, sub24, "ERASE");
            Cobol.store(f265_EIBRESP, BigDecimal.valueOf(planned26[0]), false, CS);
            Cobol.store(f266_EIBRESP2, BigDecimal.valueOf(planned26[1]), false, CS);
            f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(planned26[0]), 8, true, false, CS);
            f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(planned26[1]), 8, true, false, CS);
            // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
            if (!(f2_WS_CICS_RESP == 0L)) {
                // INITIALIZE ABNDINFO-REC
                Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 12, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 20, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 24, 10, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 34, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 42, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 46, 8, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 81, 600, false), CS);
                // MOVE EIBRESP TO ABND-RESPCODE
                Cobol.move(f265_EIBRESP, f225_ABND_RESPCODE, CS);
                // MOVE EIBRESP2 TO ABND-RESP2CODE
                Cobol.move(f266_EIBRESP2, f226_ABND_RESP2CODE, CS);
                // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
                DetCics.putText(f219_ABND_APPLID, task.assignApplid(), CS);
                // MOVE EIBTASKN TO ABND-TASKNO-KEY
                Cobol.move(f240_EIBTASKN, f218_ABND_TASKNO_KEY, CS);
                // MOVE EIBTRNID TO ABND-TRANID
                Cobol.move(f239_EIBTRNID, f220_ABND_TRANID, CS);
                // PERFORM POPULATE-TIME-DATE
                perform(24, 26);
                // MOVE WS-ORIG-DATE TO ABND-DATE
                Cobol.move(f195_WS_ORIG_DATE, f221_ABND_DATE, CS);
                // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
                Cobol.string(f222_ABND_TIME, null, CS, Cobol.StringPart.size(f211_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f212_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f212_WS_TIME_NOW_GRP_MM));
                // MOVE WS-U-TIME TO ABND-UTIME-KEY
                Cobol.move(f194_WS_U_TIME, f217_ABND_UTIME_KEY, CS);
                // MOVE 'HBNK' TO ABND-CODE
                Cobol.move("HBNK", f223_ABND_CODE, CS);
                // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
                DetCics.putText(f224_ABND_PROGRAM, "BNK1CCA ", CS);
                // MOVE ZEROS TO ABND-SQLCODE
                Cobol.moveFigurative(Figurative.ZEROS, f227_ABND_SQLCODE, CS);
                // STRING 'SM010 - SEND MAP ERASE FAIL.' DELIMITED BY SIZE, 'EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY SIZE, A
                Cobol.string(f228_ABND_FREEFORM, null, CS, Cobol.StringPart.size("SM010 - SEND MAP ERASE FAIL.", CS), Cobol.StringPart.size("EIBRESP=", CS), Cobol.StringPart.size(f225_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f226_ABND_RESP2CODE));
                // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
                Storage cw29 = Cobol.commarea(f215_ABNDINFO_REC, 681);
                AbndprocDfhcommarea ca28 = out_AbndprocDfhcommarea(Cobol.commarea(f215_ABNDINFO_REC, 681), 0);
                String lr27 = task.link(f214_WS_ABEND_PGM.strip(), ca28, 681, cw29.bytes);
                if ("NORMAL".equals(lr27)) {
                    if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca28, cw29, 0); }
                    Cobol.commareaBack(cw29, f215_ABNDINFO_REC);
                }
                String exit30 = task.abendExit();
                if (exit30 != null) return GOTO | paragraph(exit30);
                if (task.ended()) throw abended();
                Cobol.store(f265_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr27)), false, CS);
                Cobol.store(f266_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
                if (DetCics.resp(lr27) != 0) {
                    int to = condition(DetCics.condition(DetCics.resp(lr27)));
                    if (to >= 0) return GOTO | to;
                }
                // INITIALIZE WS-FAIL-INFO
                pack_f4_WS_FAIL_INFO();
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 9, 70, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 85, 10, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 102, 10, 0, false, false, false), CS);
                unpack_f4_WS_FAIL_INFO();
                // MOVE 'BNK1CCA - SM010 - SEND MAP ERASE FAIL ' TO WS-CICS-FAIL-MSG
                f6_WS_CICS_FAIL_MSG = "BNK1CCA - SM010 - SEND MAP ERASE FAIL                                 ";
                // MOVE WS-CICS-RESP TO WS-CICS-RESP-DISP
                Cobol.move(BigDecimal.valueOf(f2_WS_CICS_RESP), f8_WS_CICS_RESP_DISP, CS);
                // MOVE WS-CICS-RESP2 TO WS-CICS-RESP2-DISP
                Cobol.move(BigDecimal.valueOf(f3_WS_CICS_RESP2), f10_WS_CICS_RESP2_DISP, CS);
                // PERFORM ABEND-THIS-TASK
                perform(21, 23);
            }
            // GO TO SM999
            if (true) return GOTO | 17;
        }
        // IF SEND-DATAONLY
        if (isSendDataonly()) {
            // EXEC CICS SEND MAP('BNK1ACC') MAPSET('BNK1ACC') FROM(BNK1ACCO) DATAONLY RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
            java.util.Map<String, String> values31 = new java.util.LinkedHashMap<>();
            CicsTask.MapSubfields sub32 = new CicsTask.MapSubfields();
            values31.put("COMPANY", Cobol.text(f62_COMPANYO, CS));
            DetCics.subfields(sub32, "COMPANY", f23_COMPANYL, f26_COMPANYA, f57_COMPANYC, f59_COMPANYH, CS);
            values31.put("CUSTNO", Cobol.text(f69_CUSTNOO, CS));
            DetCics.subfields(sub32, "CUSTNO", f29_CUSTNOL, f32_CUSTNOA, f64_CUSTNOC, f66_CUSTNOH, CS);
            values31.put("ACCOUNT.1", Cobol.text(f77_ACCOUNTO.at(1, 87), CS));
            DetCics.subfields(sub32, "ACCOUNT.1", f36_ACCOUNTL.at(1, 87), f39_ACCOUNTA.at(1, 87), f72_ACCOUNTC.at(1, 87), f74_ACCOUNTH.at(1, 87), CS);
            values31.put("ACCOUNT.2", Cobol.text(f77_ACCOUNTO.at(2, 87), CS));
            DetCics.subfields(sub32, "ACCOUNT.2", f36_ACCOUNTL.at(2, 87), f39_ACCOUNTA.at(2, 87), f72_ACCOUNTC.at(2, 87), f74_ACCOUNTH.at(2, 87), CS);
            values31.put("ACCOUNT.3", Cobol.text(f77_ACCOUNTO.at(3, 87), CS));
            DetCics.subfields(sub32, "ACCOUNT.3", f36_ACCOUNTL.at(3, 87), f39_ACCOUNTA.at(3, 87), f72_ACCOUNTC.at(3, 87), f74_ACCOUNTH.at(3, 87), CS);
            values31.put("ACCOUNT.4", Cobol.text(f77_ACCOUNTO.at(4, 87), CS));
            DetCics.subfields(sub32, "ACCOUNT.4", f36_ACCOUNTL.at(4, 87), f39_ACCOUNTA.at(4, 87), f72_ACCOUNTC.at(4, 87), f74_ACCOUNTH.at(4, 87), CS);
            values31.put("ACCOUNT.5", Cobol.text(f77_ACCOUNTO.at(5, 87), CS));
            DetCics.subfields(sub32, "ACCOUNT.5", f36_ACCOUNTL.at(5, 87), f39_ACCOUNTA.at(5, 87), f72_ACCOUNTC.at(5, 87), f74_ACCOUNTH.at(5, 87), CS);
            values31.put("ACCOUNT.6", Cobol.text(f77_ACCOUNTO.at(6, 87), CS));
            DetCics.subfields(sub32, "ACCOUNT.6", f36_ACCOUNTL.at(6, 87), f39_ACCOUNTA.at(6, 87), f72_ACCOUNTC.at(6, 87), f74_ACCOUNTH.at(6, 87), CS);
            values31.put("ACCOUNT.7", Cobol.text(f77_ACCOUNTO.at(7, 87), CS));
            DetCics.subfields(sub32, "ACCOUNT.7", f36_ACCOUNTL.at(7, 87), f39_ACCOUNTA.at(7, 87), f72_ACCOUNTC.at(7, 87), f74_ACCOUNTH.at(7, 87), CS);
            values31.put("ACCOUNT.8", Cobol.text(f77_ACCOUNTO.at(8, 87), CS));
            DetCics.subfields(sub32, "ACCOUNT.8", f36_ACCOUNTL.at(8, 87), f39_ACCOUNTA.at(8, 87), f72_ACCOUNTC.at(8, 87), f74_ACCOUNTH.at(8, 87), CS);
            values31.put("ACCOUNT.9", Cobol.text(f77_ACCOUNTO.at(9, 87), CS));
            DetCics.subfields(sub32, "ACCOUNT.9", f36_ACCOUNTL.at(9, 87), f39_ACCOUNTA.at(9, 87), f72_ACCOUNTC.at(9, 87), f74_ACCOUNTH.at(9, 87), CS);
            values31.put("ACCOUNT.10", Cobol.text(f77_ACCOUNTO.at(10, 87), CS));
            DetCics.subfields(sub32, "ACCOUNT.10", f36_ACCOUNTL.at(10, 87), f39_ACCOUNTA.at(10, 87), f72_ACCOUNTC.at(10, 87), f74_ACCOUNTH.at(10, 87), CS);
            values31.put("MESSAGE", Cobol.text(f84_MESSAGEO, CS));
            DetCics.subfields(sub32, "MESSAGE", f42_MESSAGEL, f45_MESSAGEA, f79_MESSAGEC, f81_MESSAGEH, CS);
            values31.put("DUMMY", Cobol.text(f91_DUMMYO, CS));
            DetCics.subfields(sub32, "DUMMY", f48_DUMMYL, f51_DUMMYA, f86_DUMMYC, f88_DUMMYH, CS);
            Bnk1accScreen screen33 = Bnk1accScreen.fromValues(values31);
            int[] planned34 = task.planned("SEND-MAP", "BNK1ACC");
            if (planned34[0] == 0) task.sendMap("BNK1ACC", "BNK1ACC", screen33, sub32, "DATAONLY");
            Cobol.store(f265_EIBRESP, BigDecimal.valueOf(planned34[0]), false, CS);
            Cobol.store(f266_EIBRESP2, BigDecimal.valueOf(planned34[1]), false, CS);
            f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(planned34[0]), 8, true, false, CS);
            f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(planned34[1]), 8, true, false, CS);
            // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
            if (!(f2_WS_CICS_RESP == 0L)) {
                // INITIALIZE ABNDINFO-REC
                Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 12, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 20, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 24, 10, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 34, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 42, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 46, 8, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 81, 600, false), CS);
                // MOVE EIBRESP TO ABND-RESPCODE
                Cobol.move(f265_EIBRESP, f225_ABND_RESPCODE, CS);
                // MOVE EIBRESP2 TO ABND-RESP2CODE
                Cobol.move(f266_EIBRESP2, f226_ABND_RESP2CODE, CS);
                // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
                DetCics.putText(f219_ABND_APPLID, task.assignApplid(), CS);
                // MOVE EIBTASKN TO ABND-TASKNO-KEY
                Cobol.move(f240_EIBTASKN, f218_ABND_TASKNO_KEY, CS);
                // MOVE EIBTRNID TO ABND-TRANID
                Cobol.move(f239_EIBTRNID, f220_ABND_TRANID, CS);
                // PERFORM POPULATE-TIME-DATE
                perform(24, 26);
                // MOVE WS-ORIG-DATE TO ABND-DATE
                Cobol.move(f195_WS_ORIG_DATE, f221_ABND_DATE, CS);
                // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
                Cobol.string(f222_ABND_TIME, null, CS, Cobol.StringPart.size(f211_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f212_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f212_WS_TIME_NOW_GRP_MM));
                // MOVE WS-U-TIME TO ABND-UTIME-KEY
                Cobol.move(f194_WS_U_TIME, f217_ABND_UTIME_KEY, CS);
                // MOVE 'HBNK' TO ABND-CODE
                Cobol.move("HBNK", f223_ABND_CODE, CS);
                // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
                DetCics.putText(f224_ABND_PROGRAM, "BNK1CCA ", CS);
                // MOVE ZEROS TO ABND-SQLCODE
                Cobol.moveFigurative(Figurative.ZEROS, f227_ABND_SQLCODE, CS);
                // STRING 'SM010 - SEND MAP DATAONLY FAIL.' DELIMITED BY SIZE, 'EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY SIZE
                Cobol.string(f228_ABND_FREEFORM, null, CS, Cobol.StringPart.size("SM010 - SEND MAP DATAONLY FAIL.", CS), Cobol.StringPart.size("EIBRESP=", CS), Cobol.StringPart.size(f225_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f226_ABND_RESP2CODE));
                // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
                Storage cw37 = Cobol.commarea(f215_ABNDINFO_REC, 681);
                AbndprocDfhcommarea ca36 = out_AbndprocDfhcommarea(Cobol.commarea(f215_ABNDINFO_REC, 681), 0);
                String lr35 = task.link(f214_WS_ABEND_PGM.strip(), ca36, 681, cw37.bytes);
                if ("NORMAL".equals(lr35)) {
                    if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca36, cw37, 0); }
                    Cobol.commareaBack(cw37, f215_ABNDINFO_REC);
                }
                String exit38 = task.abendExit();
                if (exit38 != null) return GOTO | paragraph(exit38);
                if (task.ended()) throw abended();
                Cobol.store(f265_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr35)), false, CS);
                Cobol.store(f266_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
                if (DetCics.resp(lr35) != 0) {
                    int to = condition(DetCics.condition(DetCics.resp(lr35)));
                    if (to >= 0) return GOTO | to;
                }
                // INITIALIZE WS-FAIL-INFO
                pack_f4_WS_FAIL_INFO();
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 9, 70, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 85, 10, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 102, 10, 0, false, false, false), CS);
                unpack_f4_WS_FAIL_INFO();
                // MOVE 'BNK1CCA - SM010 - SEND MAP DATAONLY FAIL ' TO WS-CICS-FAIL-MSG
                f6_WS_CICS_FAIL_MSG = "BNK1CCA - SM010 - SEND MAP DATAONLY FAIL                              ";
                // MOVE WS-CICS-RESP TO WS-CICS-RESP-DISP
                Cobol.move(BigDecimal.valueOf(f2_WS_CICS_RESP), f8_WS_CICS_RESP_DISP, CS);
                // MOVE WS-CICS-RESP2 TO WS-CICS-RESP2-DISP
                Cobol.move(BigDecimal.valueOf(f3_WS_CICS_RESP2), f10_WS_CICS_RESP2_DISP, CS);
                // PERFORM ABEND-THIS-TASK
                perform(21, 23);
            }
            // GO TO SM999
            if (true) return GOTO | 17;
        }
        // IF SEND-DATAONLY-ALARM
        if (isSendDataonlyAlarm()) {
            // EXEC CICS SEND MAP('BNK1ACC') MAPSET('BNK1ACC') FROM(BNK1ACCO) DATAONLY ALARM RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
            java.util.Map<String, String> values39 = new java.util.LinkedHashMap<>();
            CicsTask.MapSubfields sub40 = new CicsTask.MapSubfields();
            values39.put("COMPANY", Cobol.text(f62_COMPANYO, CS));
            DetCics.subfields(sub40, "COMPANY", f23_COMPANYL, f26_COMPANYA, f57_COMPANYC, f59_COMPANYH, CS);
            values39.put("CUSTNO", Cobol.text(f69_CUSTNOO, CS));
            DetCics.subfields(sub40, "CUSTNO", f29_CUSTNOL, f32_CUSTNOA, f64_CUSTNOC, f66_CUSTNOH, CS);
            values39.put("ACCOUNT.1", Cobol.text(f77_ACCOUNTO.at(1, 87), CS));
            DetCics.subfields(sub40, "ACCOUNT.1", f36_ACCOUNTL.at(1, 87), f39_ACCOUNTA.at(1, 87), f72_ACCOUNTC.at(1, 87), f74_ACCOUNTH.at(1, 87), CS);
            values39.put("ACCOUNT.2", Cobol.text(f77_ACCOUNTO.at(2, 87), CS));
            DetCics.subfields(sub40, "ACCOUNT.2", f36_ACCOUNTL.at(2, 87), f39_ACCOUNTA.at(2, 87), f72_ACCOUNTC.at(2, 87), f74_ACCOUNTH.at(2, 87), CS);
            values39.put("ACCOUNT.3", Cobol.text(f77_ACCOUNTO.at(3, 87), CS));
            DetCics.subfields(sub40, "ACCOUNT.3", f36_ACCOUNTL.at(3, 87), f39_ACCOUNTA.at(3, 87), f72_ACCOUNTC.at(3, 87), f74_ACCOUNTH.at(3, 87), CS);
            values39.put("ACCOUNT.4", Cobol.text(f77_ACCOUNTO.at(4, 87), CS));
            DetCics.subfields(sub40, "ACCOUNT.4", f36_ACCOUNTL.at(4, 87), f39_ACCOUNTA.at(4, 87), f72_ACCOUNTC.at(4, 87), f74_ACCOUNTH.at(4, 87), CS);
            values39.put("ACCOUNT.5", Cobol.text(f77_ACCOUNTO.at(5, 87), CS));
            DetCics.subfields(sub40, "ACCOUNT.5", f36_ACCOUNTL.at(5, 87), f39_ACCOUNTA.at(5, 87), f72_ACCOUNTC.at(5, 87), f74_ACCOUNTH.at(5, 87), CS);
            values39.put("ACCOUNT.6", Cobol.text(f77_ACCOUNTO.at(6, 87), CS));
            DetCics.subfields(sub40, "ACCOUNT.6", f36_ACCOUNTL.at(6, 87), f39_ACCOUNTA.at(6, 87), f72_ACCOUNTC.at(6, 87), f74_ACCOUNTH.at(6, 87), CS);
            values39.put("ACCOUNT.7", Cobol.text(f77_ACCOUNTO.at(7, 87), CS));
            DetCics.subfields(sub40, "ACCOUNT.7", f36_ACCOUNTL.at(7, 87), f39_ACCOUNTA.at(7, 87), f72_ACCOUNTC.at(7, 87), f74_ACCOUNTH.at(7, 87), CS);
            values39.put("ACCOUNT.8", Cobol.text(f77_ACCOUNTO.at(8, 87), CS));
            DetCics.subfields(sub40, "ACCOUNT.8", f36_ACCOUNTL.at(8, 87), f39_ACCOUNTA.at(8, 87), f72_ACCOUNTC.at(8, 87), f74_ACCOUNTH.at(8, 87), CS);
            values39.put("ACCOUNT.9", Cobol.text(f77_ACCOUNTO.at(9, 87), CS));
            DetCics.subfields(sub40, "ACCOUNT.9", f36_ACCOUNTL.at(9, 87), f39_ACCOUNTA.at(9, 87), f72_ACCOUNTC.at(9, 87), f74_ACCOUNTH.at(9, 87), CS);
            values39.put("ACCOUNT.10", Cobol.text(f77_ACCOUNTO.at(10, 87), CS));
            DetCics.subfields(sub40, "ACCOUNT.10", f36_ACCOUNTL.at(10, 87), f39_ACCOUNTA.at(10, 87), f72_ACCOUNTC.at(10, 87), f74_ACCOUNTH.at(10, 87), CS);
            values39.put("MESSAGE", Cobol.text(f84_MESSAGEO, CS));
            DetCics.subfields(sub40, "MESSAGE", f42_MESSAGEL, f45_MESSAGEA, f79_MESSAGEC, f81_MESSAGEH, CS);
            values39.put("DUMMY", Cobol.text(f91_DUMMYO, CS));
            DetCics.subfields(sub40, "DUMMY", f48_DUMMYL, f51_DUMMYA, f86_DUMMYC, f88_DUMMYH, CS);
            Bnk1accScreen screen41 = Bnk1accScreen.fromValues(values39);
            int[] planned42 = task.planned("SEND-MAP", "BNK1ACC");
            if (planned42[0] == 0) task.sendMap("BNK1ACC", "BNK1ACC", screen41, sub40, "ALARM", "DATAONLY");
            Cobol.store(f265_EIBRESP, BigDecimal.valueOf(planned42[0]), false, CS);
            Cobol.store(f266_EIBRESP2, BigDecimal.valueOf(planned42[1]), false, CS);
            f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(planned42[0]), 8, true, false, CS);
            f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(planned42[1]), 8, true, false, CS);
            // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
            if (!(f2_WS_CICS_RESP == 0L)) {
                // INITIALIZE ABNDINFO-REC
                Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 12, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 20, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 24, 10, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 34, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 42, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 46, 8, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 81, 600, false), CS);
                // MOVE EIBRESP TO ABND-RESPCODE
                Cobol.move(f265_EIBRESP, f225_ABND_RESPCODE, CS);
                // MOVE EIBRESP2 TO ABND-RESP2CODE
                Cobol.move(f266_EIBRESP2, f226_ABND_RESP2CODE, CS);
                // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
                DetCics.putText(f219_ABND_APPLID, task.assignApplid(), CS);
                // MOVE EIBTASKN TO ABND-TASKNO-KEY
                Cobol.move(f240_EIBTASKN, f218_ABND_TASKNO_KEY, CS);
                // MOVE EIBTRNID TO ABND-TRANID
                Cobol.move(f239_EIBTRNID, f220_ABND_TRANID, CS);
                // PERFORM POPULATE-TIME-DATE
                perform(24, 26);
                // MOVE WS-ORIG-DATE TO ABND-DATE
                Cobol.move(f195_WS_ORIG_DATE, f221_ABND_DATE, CS);
                // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
                Cobol.string(f222_ABND_TIME, null, CS, Cobol.StringPart.size(f211_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f212_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f212_WS_TIME_NOW_GRP_MM));
                // MOVE WS-U-TIME TO ABND-UTIME-KEY
                Cobol.move(f194_WS_U_TIME, f217_ABND_UTIME_KEY, CS);
                // MOVE 'HBNK' TO ABND-CODE
                Cobol.move("HBNK", f223_ABND_CODE, CS);
                // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
                DetCics.putText(f224_ABND_PROGRAM, "BNK1CCA ", CS);
                // MOVE ZEROS TO ABND-SQLCODE
                Cobol.moveFigurative(Figurative.ZEROS, f227_ABND_SQLCODE, CS);
                // STRING 'SM010 - SEND MAP DATAONLY ALARM FAIL.' DELIMITED BY SIZE, 'EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED B
                Cobol.string(f228_ABND_FREEFORM, null, CS, Cobol.StringPart.size("SM010 - SEND MAP DATAONLY ALARM FAIL.", CS), Cobol.StringPart.size("EIBRESP=", CS), Cobol.StringPart.size(f225_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f226_ABND_RESP2CODE));
                // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
                Storage cw45 = Cobol.commarea(f215_ABNDINFO_REC, 681);
                AbndprocDfhcommarea ca44 = out_AbndprocDfhcommarea(Cobol.commarea(f215_ABNDINFO_REC, 681), 0);
                String lr43 = task.link(f214_WS_ABEND_PGM.strip(), ca44, 681, cw45.bytes);
                if ("NORMAL".equals(lr43)) {
                    if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca44, cw45, 0); }
                    Cobol.commareaBack(cw45, f215_ABNDINFO_REC);
                }
                String exit46 = task.abendExit();
                if (exit46 != null) return GOTO | paragraph(exit46);
                if (task.ended()) throw abended();
                Cobol.store(f265_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr43)), false, CS);
                Cobol.store(f266_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
                if (DetCics.resp(lr43) != 0) {
                    int to = condition(DetCics.condition(DetCics.resp(lr43)));
                    if (to >= 0) return GOTO | to;
                }
                // INITIALIZE WS-FAIL-INFO
                pack_f4_WS_FAIL_INFO();
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 9, 70, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 85, 10, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 102, 10, 0, false, false, false), CS);
                unpack_f4_WS_FAIL_INFO();
                // MOVE 'BNK1CCA - SM010 - SEND MAP DATAONLY ALARM FAIL ' TO WS-CICS-FAIL-MSG
                f6_WS_CICS_FAIL_MSG = "BNK1CCA - SM010 - SEND MAP DATAONLY ALARM FAIL                        ";
                // MOVE WS-CICS-RESP TO WS-CICS-RESP-DISP
                Cobol.move(BigDecimal.valueOf(f2_WS_CICS_RESP), f8_WS_CICS_RESP_DISP, CS);
                // MOVE WS-CICS-RESP2 TO WS-CICS-RESP2-DISP
                Cobol.move(BigDecimal.valueOf(f3_WS_CICS_RESP2), f10_WS_CICS_RESP2_DISP, CS);
                // PERFORM ABEND-THIS-TASK
                perform(21, 23);
            }
        }
        return 17;
    }

    /** SM999. */
    private int p17() {
        // EXIT
        return 18;
    }

    /** SEND-TERMINATION-MSG. */
    private int p18() {

        return 19;
    }

    /** STM010. */
    private int p19() {
        // EXEC CICS SEND TEXT FROM(END-OF-SESSION-MESSAGE) ERASE FREEKB RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
        String text47 = Cobol.text(f18_END_OF_SESSION_MESSAGE, CS);
        int[] planned48 = task.planned("SEND-TEXT", "-");
        if (planned48[0] == 0) task.sendText(text47.substring(0, Math.min(text47.length(), 13)), 13, "ERASE", "FREEKB");
        Cobol.store(f265_EIBRESP, BigDecimal.valueOf(planned48[0]), false, CS);
        Cobol.store(f266_EIBRESP2, BigDecimal.valueOf(planned48[1]), false, CS);
        f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(planned48[0]), 8, true, false, CS);
        f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(planned48[1]), 8, true, false, CS);
        // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
        if (!(f2_WS_CICS_RESP == 0L)) {
            // INITIALIZE ABNDINFO-REC
            Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 12, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 20, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 24, 10, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 34, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 42, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 46, 8, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f215_ABNDINFO_REC.storage(), f215_ABNDINFO_REC.offset() + 81, 600, false), CS);
            // MOVE EIBRESP TO ABND-RESPCODE
            Cobol.move(f265_EIBRESP, f225_ABND_RESPCODE, CS);
            // MOVE EIBRESP2 TO ABND-RESP2CODE
            Cobol.move(f266_EIBRESP2, f226_ABND_RESP2CODE, CS);
            // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
            DetCics.putText(f219_ABND_APPLID, task.assignApplid(), CS);
            // MOVE EIBTASKN TO ABND-TASKNO-KEY
            Cobol.move(f240_EIBTASKN, f218_ABND_TASKNO_KEY, CS);
            // MOVE EIBTRNID TO ABND-TRANID
            Cobol.move(f239_EIBTRNID, f220_ABND_TRANID, CS);
            // PERFORM POPULATE-TIME-DATE
            perform(24, 26);
            // MOVE WS-ORIG-DATE TO ABND-DATE
            Cobol.move(f195_WS_ORIG_DATE, f221_ABND_DATE, CS);
            // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
            Cobol.string(f222_ABND_TIME, null, CS, Cobol.StringPart.size(f211_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f212_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f212_WS_TIME_NOW_GRP_MM));
            // MOVE WS-U-TIME TO ABND-UTIME-KEY
            Cobol.move(f194_WS_U_TIME, f217_ABND_UTIME_KEY, CS);
            // MOVE 'HBNK' TO ABND-CODE
            Cobol.move("HBNK", f223_ABND_CODE, CS);
            // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
            DetCics.putText(f224_ABND_PROGRAM, "BNK1CCA ", CS);
            // MOVE ZEROS TO ABND-SQLCODE
            Cobol.moveFigurative(Figurative.ZEROS, f227_ABND_SQLCODE, CS);
            // STRING 'STM010 - SEND TEXT FAIL.' DELIMITED BY SIZE, 'EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY SIZE, ABND-
            Cobol.string(f228_ABND_FREEFORM, null, CS, Cobol.StringPart.size("STM010 - SEND TEXT FAIL.", CS), Cobol.StringPart.size("EIBRESP=", CS), Cobol.StringPart.size(f225_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f226_ABND_RESP2CODE));
            // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
            Storage cw51 = Cobol.commarea(f215_ABNDINFO_REC, 681);
            AbndprocDfhcommarea ca50 = out_AbndprocDfhcommarea(Cobol.commarea(f215_ABNDINFO_REC, 681), 0);
            String lr49 = task.link(f214_WS_ABEND_PGM.strip(), ca50, 681, cw51.bytes);
            if ("NORMAL".equals(lr49)) {
                if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca50, cw51, 0); }
                Cobol.commareaBack(cw51, f215_ABNDINFO_REC);
            }
            String exit52 = task.abendExit();
            if (exit52 != null) return GOTO | paragraph(exit52);
            if (task.ended()) throw abended();
            Cobol.store(f265_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr49)), false, CS);
            Cobol.store(f266_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
            if (DetCics.resp(lr49) != 0) {
                int to = condition(DetCics.condition(DetCics.resp(lr49)));
                if (to >= 0) return GOTO | to;
            }
            // INITIALIZE WS-FAIL-INFO
            pack_f4_WS_FAIL_INFO();
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 9, 70, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 85, 10, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 102, 10, 0, false, false, false), CS);
            unpack_f4_WS_FAIL_INFO();
            // MOVE 'BNK1CCA - STM010 - SEND TEXT FAIL' TO WS-CICS-FAIL-MSG
            f6_WS_CICS_FAIL_MSG = "BNK1CCA - STM010 - SEND TEXT FAIL                                     ";
            // MOVE WS-CICS-RESP TO WS-CICS-RESP-DISP
            Cobol.move(BigDecimal.valueOf(f2_WS_CICS_RESP), f8_WS_CICS_RESP_DISP, CS);
            // MOVE WS-CICS-RESP2 TO WS-CICS-RESP2-DISP
            Cobol.move(BigDecimal.valueOf(f3_WS_CICS_RESP2), f10_WS_CICS_RESP2_DISP, CS);
            // PERFORM ABEND-THIS-TASK
            perform(21, 23);
        }
        return 20;
    }

    /** STM999. */
    private int p20() {
        // EXIT
        return 21;
    }

    /** ABEND-THIS-TASK. */
    private int p21() {

        return 22;
    }

    /** ATT010. */
    private int p22() {
        // DISPLAY WS-FAIL-INFO
        pack_f4_WS_FAIL_INFO();
        Sysout.display(Cobol.displayText(f4_WS_FAIL_INFO, CS));
        unpack_f4_WS_FAIL_INFO();
        // EXEC CICS ABEND ABCODE('HBNK') NODUMP END-EXEC
        String exit53 = task.abend("HBNK".strip());
        if (exit53 == null) throw abended();
        if (true) return GOTO | paragraph(exit53);
        return 23;
    }

    /** ATT999. */
    private int p23() {
        // EXIT
        return 24;
    }

    /** POPULATE-TIME-DATE. */
    private int p24() {

        return 25;
    }

    /** PTD010. */
    private int p25() {
        // EXEC CICS ASKTIME ABSTIME(WS-U-TIME) END-EXEC
        Cobol.store(f194_WS_U_TIME, BigDecimal.valueOf(task.asktime()), false, CS);
        // EXEC CICS FORMATTIME ABSTIME(WS-U-TIME) DDMMYYYY(WS-ORIG-DATE) TIME(WS-TIME-NOW) DATESEP END-EXEC
        Cobol.move(CicsTask.formatDate(Cobol.num(f194_WS_U_TIME, CS).longValue(), "DDMMYYYY", "/"), f195_WS_ORIG_DATE, CS);
        Cobol.move(CicsTask.formatTime(Cobol.num(f194_WS_U_TIME, CS).longValue(), ""), f209_WS_TIME_NOW, CS);
        return 26;
    }

    /** PTD999. */
    private int p26() {
        // EXIT
        return 27;
    }

    /** 88 VALID-DATA of VALID-DATA-SW. */
    private boolean isValidData() { return f13_VALID_DATA_SW.equals("Y"); }

    /** 88 SEND-ERASE of SEND-FLAG. */
    private boolean isSendErase() { return f15_SEND_FLAG.equals("1"); }

    /** 88 SEND-DATAONLY of SEND-FLAG. */
    private boolean isSendDataonly() { return f15_SEND_FLAG.equals("2"); }

    /** 88 SEND-DATAONLY-ALARM of SEND-FLAG. */
    private boolean isSendDataonlyAlarm() { return f15_SEND_FLAG.equals("3"); }

}
