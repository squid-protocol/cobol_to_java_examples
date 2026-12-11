// gitgalaxy-det-port: COBOL BNK1UAC (BNK1UAC.cbl), translated by rule, statement for statement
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
import com.gitgalaxy.modernized.cobolrt.Hfp;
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
 * BNK1UAC: a deterministic port (gitgalaxy/tools/cobol_to_java/det). Storage is the program's own bytes;
 * each statement is the runtime's (cobolrt) rule for it; untranslated statements throw Hole.
 * Statements: 441, translated 441, holes 0.
 */
@Service
public class Bnk1uacService extends DetProgram implements Bnk1uacServicePort {

    private static final Charset CS = Cobol.recordCharset(CobolRecords.charset());
    public static final String COBOLRT_VERSION = "0.1.0";
    public static final CobolProfile PROFILE = new CobolProfile(CobolProfile.TruncMode.STD, CobolProfile.NumprocMode.NOPFD, CobolProfile.ArithMode.COMPAT, false, false, false, "IBM037", CobolProfile.ZonedataMode.PFD);
    private static final BigDecimal DM1 = new BigDecimal("-1");
    private static final BigDecimal D1 = new BigDecimal("1");
    private static final BigDecimal D2 = new BigDecimal("2");
    private static final BigDecimal D0 = new BigDecimal("0");
    private static final BigDecimal D9999_99 = new BigDecimal("9999.99");
    private static final BigDecimal D31 = new BigDecimal("31");
    private static final BigDecimal D12 = new BigDecimal("12");
    private static final BigDecimal D9 = new BigDecimal("9");
    private static final BigDecimal D4 = new BigDecimal("4");
    private static final BigDecimal D6 = new BigDecimal("6");
    private static final BigDecimal D11 = new BigDecimal("11");
    private static final BigDecimal D29 = new BigDecimal("29");
    private final Cobol.Dc DC_100 = new Cobol.Dc("100");

    private static final byte[] IMAGE_s_WS_CICS_WORK_AREA = Base64.getDecoder().decode(String.join("",
            "AAAAAAAAAAA="));
    private static final byte[] IMAGE_s_WS_FAIL_INFO = Base64.getDecoder().decode(String.join("",
            "Qk5LMVVBQyAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICBSRVNQPTAwMDAwMDAwMDAgUkVTUDI9MDAwMDAwMDAwMCBBQkVORElORyBUQVNLLg=="));
    private static final byte[] IMAGE_s_SWITCHES = Base64.getDecoder().decode(String.join("",
            "WQ=="));
    private static final byte[] IMAGE_s_FLAGS = Base64.getDecoder().decode(String.join("",
            "IA=="));
    private static final byte[] IMAGE_s_ACTION_ALPHA = Base64.getDecoder().decode(String.join("",
            "MA=="));
    private static final byte[] IMAGE_s_END_OF_SESSION_MESSAGE = Base64.getDecoder().decode(String.join("",
            "U2Vzc2lvbiBFbmRlZA=="));
    private static final byte[] IMAGE_s_BNK1UAI = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgAAAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgAAAgICAgICAgICAgICAgIAAAICAgICAgICAgICAgICAgIAAAICAgICAgICAgICAgAAAgICAgICAgICAgICAgIAAAICAgICAgICAgICAgICAAACAgICAgICAgICAgICAAACAgICAgICAgAAAgICAgICAgIAAAICAgICAgICAgIAAAICAgICAgICAgICAgICAAACAgICAgICAgAAAgICAgICAgIAAAICAgICAgICAgIAAAICAgICAgICAAACAgICAgICAgAAAgICAgICAgICAgAAAgICAgICAgICAgICAgICAgICAg",
            "IAAAICAgICAgICAgICAgICAgICAgICAAACAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAAACAgICAgICA="));
    private static final byte[] IMAGE_s_DFHAID = Base64.getDecoder().decode(String.join("",
            "ACdfaj1XWGgiJT4sMTIzNDU2Nzg5OiNAQUJDREVGR0hJWy48"));
    private static final byte[] IMAGE_s_WS_STUFF1 = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDAwMDAw"));
    private static final byte[] IMAGE_s_WS_STUFF3 = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDAwMDAw"));
    private static final byte[] IMAGE_s_WS_STUFF5 = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDAwMDAw"));
    private static final byte[] IMAGE_s_WS_LSTMTDDI = Base64.getDecoder().decode(String.join("",
            "MDA="));
    private static final byte[] IMAGE_s_WS_LSTMTMMI = Base64.getDecoder().decode(String.join("",
            "MDA="));
    private static final byte[] IMAGE_s_WS_LSTMTYYI = Base64.getDecoder().decode(String.join("",
            "MDAwMA=="));
    private static final byte[] IMAGE_s_WS_NSTMTDDI = Base64.getDecoder().decode(String.join("",
            "MDA="));
    private static final byte[] IMAGE_s_WS_NSTMTMMI = Base64.getDecoder().decode(String.join("",
            "MDA="));
    private static final byte[] IMAGE_s_WS_NSTMTYYI = Base64.getDecoder().decode(String.join("",
            "MDAwMA=="));
    private static final byte[] IMAGE_s_WS_DATE_SPLIT = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDA="));
    private static final byte[] IMAGE_s_WS_CONVERSION = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_INT_RT_CONVERT = Base64.getDecoder().decode(String.join("",
            "ICAgICAg"));
    private static final byte[] IMAGE_s_WS_COMM_AREA = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAwMDAwMDAwMCAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAg"));
    private static final byte[] IMAGE_s_INTRTI_COMP_1 = Base64.getDecoder().decode(String.join("",
            "AAAAAA=="));
    private static final byte[] IMAGE_s_INTRT_PIC9 = Base64.getDecoder().decode(String.join("",
            "ICAgICAgIA=="));
    private static final byte[] IMAGE_s_WS_NUM_COUNT_POINT = Base64.getDecoder().decode(String.join("",
            "AAAAAA=="));
    private static final byte[] IMAGE_s_WS_NUM_COUNT_TOTAL = Base64.getDecoder().decode(String.join("",
            "AAAAAA=="));
    private static final byte[] IMAGE_s_AVAILABLE_BALANCE_DISPLAY = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_ACTUAL_BALANCE_DISPLAY = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICA="));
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
    private final Storage s_WS_CICS_WORK_AREA = new Storage(IMAGE_s_WS_CICS_WORK_AREA.length);
    private final Storage s_WS_FAIL_INFO = new Storage(IMAGE_s_WS_FAIL_INFO.length);
    private final Storage s_SWITCHES = new Storage(IMAGE_s_SWITCHES.length);
    private final Storage s_FLAGS = new Storage(IMAGE_s_FLAGS.length);
    private final Storage s_ACTION_ALPHA = new Storage(IMAGE_s_ACTION_ALPHA.length);
    private final Storage s_END_OF_SESSION_MESSAGE = new Storage(IMAGE_s_END_OF_SESSION_MESSAGE.length);
    private final Storage s_BNK1UAI = new Storage(IMAGE_s_BNK1UAI.length);
    private final Storage s_DFHAID = new Storage(IMAGE_s_DFHAID.length);
    private final Storage s_WS_STUFF1 = new Storage(IMAGE_s_WS_STUFF1.length);
    private final Storage s_WS_STUFF3 = new Storage(IMAGE_s_WS_STUFF3.length);
    private final Storage s_WS_STUFF5 = new Storage(IMAGE_s_WS_STUFF5.length);
    private final Storage s_WS_LSTMTDDI = new Storage(IMAGE_s_WS_LSTMTDDI.length);
    private final Storage s_WS_LSTMTMMI = new Storage(IMAGE_s_WS_LSTMTMMI.length);
    private final Storage s_WS_LSTMTYYI = new Storage(IMAGE_s_WS_LSTMTYYI.length);
    private final Storage s_WS_NSTMTDDI = new Storage(IMAGE_s_WS_NSTMTDDI.length);
    private final Storage s_WS_NSTMTMMI = new Storage(IMAGE_s_WS_NSTMTMMI.length);
    private final Storage s_WS_NSTMTYYI = new Storage(IMAGE_s_WS_NSTMTYYI.length);
    private final Storage s_WS_DATE_SPLIT = new Storage(IMAGE_s_WS_DATE_SPLIT.length);
    private final Storage s_WS_CONVERSION = new Storage(IMAGE_s_WS_CONVERSION.length);
    private final Storage s_INT_RT_CONVERT = new Storage(IMAGE_s_INT_RT_CONVERT.length);
    private final Storage s_WS_COMM_AREA = new Storage(IMAGE_s_WS_COMM_AREA.length);
    private final Storage s_INTRTI_COMP_1 = new Storage(IMAGE_s_INTRTI_COMP_1.length);
    private final Storage s_INTRT_PIC9 = new Storage(IMAGE_s_INTRT_PIC9.length);
    private final Storage s_WS_NUM_COUNT_POINT = new Storage(IMAGE_s_WS_NUM_COUNT_POINT.length);
    private final Storage s_WS_NUM_COUNT_TOTAL = new Storage(IMAGE_s_WS_NUM_COUNT_TOTAL.length);
    private final Storage s_AVAILABLE_BALANCE_DISPLAY = new Storage(IMAGE_s_AVAILABLE_BALANCE_DISPLAY.length);
    private final Storage s_ACTUAL_BALANCE_DISPLAY = new Storage(IMAGE_s_ACTUAL_BALANCE_DISPLAY.length);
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
    private final Field f21_BNK1UAI = Field.group(s_BNK1UAI, 0, 419);
    private final Field f23_COMPANYL = Field.binary(s_BNK1UAI, 12, 4, 0, true, false);
    private final Field f26_COMPANYA = Field.alphanumeric(s_BNK1UAI, 14, 1, false);
    private final Field f28_COMPANYI = Field.alphanumeric(s_BNK1UAI, 20, 52, false);
    private final Field f29_ACCNOL = Field.binary(s_BNK1UAI, 72, 4, 0, true, false);
    private final Field f32_ACCNOA = Field.alphanumeric(s_BNK1UAI, 74, 1, false);
    private final Field f34_ACCNOI = Field.alphanumeric(s_BNK1UAI, 80, 8, false);
    private final Field f35_CUSTNOL = Field.binary(s_BNK1UAI, 88, 4, 0, true, false);
    private final Field f38_CUSTNOA = Field.alphanumeric(s_BNK1UAI, 90, 1, false);
    private final Field f40_CUSTNOI = Field.alphanumeric(s_BNK1UAI, 96, 10, false);
    private final Field f41_SORTCL = Field.binary(s_BNK1UAI, 106, 4, 0, true, false);
    private final Field f44_SORTCA = Field.alphanumeric(s_BNK1UAI, 108, 1, false);
    private final Field f46_SORTCI = Field.alphanumeric(s_BNK1UAI, 114, 6, false);
    private final Field f47_ACCNO2L = Field.binary(s_BNK1UAI, 120, 4, 0, true, false);
    private final Field f50_ACCNO2A = Field.alphanumeric(s_BNK1UAI, 122, 1, false);
    private final Field f52_ACCNO2I = Field.alphanumeric(s_BNK1UAI, 128, 8, false);
    private final Field f53_ACTYPEL = Field.binary(s_BNK1UAI, 136, 4, 0, true, false);
    private final Field f56_ACTYPEA = Field.alphanumeric(s_BNK1UAI, 138, 1, false);
    private final Field f58_ACTYPEI = Field.alphanumeric(s_BNK1UAI, 144, 8, false);
    private final Field f59_INTRTL = Field.binary(s_BNK1UAI, 152, 4, 0, true, false);
    private final Field f62_INTRTA = Field.alphanumeric(s_BNK1UAI, 154, 1, false);
    private final Field f64_INTRTI = Field.alphanumeric(s_BNK1UAI, 160, 7, false);
    private final Field f65_OPENDDL = Field.binary(s_BNK1UAI, 167, 4, 0, true, false);
    private final Field f68_OPENDDA = Field.alphanumeric(s_BNK1UAI, 169, 1, false);
    private final Field f70_OPENDDI = Field.alphanumeric(s_BNK1UAI, 175, 2, false);
    private final Field f71_OPENMML = Field.binary(s_BNK1UAI, 177, 4, 0, true, false);
    private final Field f74_OPENMMA = Field.alphanumeric(s_BNK1UAI, 179, 1, false);
    private final Field f76_OPENMMI = Field.alphanumeric(s_BNK1UAI, 185, 2, false);
    private final Field f77_OPENYYL = Field.binary(s_BNK1UAI, 187, 4, 0, true, false);
    private final Field f80_OPENYYA = Field.alphanumeric(s_BNK1UAI, 189, 1, false);
    private final Field f82_OPENYYI = Field.alphanumeric(s_BNK1UAI, 195, 4, false);
    private final Field f83_OVERDRL = Field.binary(s_BNK1UAI, 199, 4, 0, true, false);
    private final Field f86_OVERDRA = Field.alphanumeric(s_BNK1UAI, 201, 1, false);
    private final Field f88_OVERDRI = Field.alphanumeric(s_BNK1UAI, 207, 8, false);
    private final Field f89_LSTMTDDL = Field.binary(s_BNK1UAI, 215, 4, 0, true, false);
    private final Field f92_LSTMTDDA = Field.alphanumeric(s_BNK1UAI, 217, 1, false);
    private final Field f94_LSTMTDDI = Field.alphanumeric(s_BNK1UAI, 223, 2, false);
    private final Field f95_LSTMTMML = Field.binary(s_BNK1UAI, 225, 4, 0, true, false);
    private final Field f98_LSTMTMMA = Field.alphanumeric(s_BNK1UAI, 227, 1, false);
    private final Field f100_LSTMTMMI = Field.alphanumeric(s_BNK1UAI, 233, 2, false);
    private final Field f101_LSTMTYYL = Field.binary(s_BNK1UAI, 235, 4, 0, true, false);
    private final Field f104_LSTMTYYA = Field.alphanumeric(s_BNK1UAI, 237, 1, false);
    private final Field f106_LSTMTYYI = Field.alphanumeric(s_BNK1UAI, 243, 4, false);
    private final Field f107_NSTMTDDL = Field.binary(s_BNK1UAI, 247, 4, 0, true, false);
    private final Field f110_NSTMTDDA = Field.alphanumeric(s_BNK1UAI, 249, 1, false);
    private final Field f112_NSTMTDDI = Field.alphanumeric(s_BNK1UAI, 255, 2, false);
    private final Field f113_NSTMTMML = Field.binary(s_BNK1UAI, 257, 4, 0, true, false);
    private final Field f116_NSTMTMMA = Field.alphanumeric(s_BNK1UAI, 259, 1, false);
    private final Field f118_NSTMTMMI = Field.alphanumeric(s_BNK1UAI, 265, 2, false);
    private final Field f119_NSTMTYYL = Field.binary(s_BNK1UAI, 267, 4, 0, true, false);
    private final Field f122_NSTMTYYA = Field.alphanumeric(s_BNK1UAI, 269, 1, false);
    private final Field f124_NSTMTYYI = Field.alphanumeric(s_BNK1UAI, 275, 4, false);
    private final Field f125_AVBALL = Field.binary(s_BNK1UAI, 279, 4, 0, true, false);
    private final Field f128_AVBALA = Field.alphanumeric(s_BNK1UAI, 281, 1, false);
    private final Field f130_AVBALI = Field.alphanumeric(s_BNK1UAI, 287, 14, false);
    private final Field f131_ACTBALL = Field.binary(s_BNK1UAI, 301, 4, 0, true, false);
    private final Field f134_ACTBALA = Field.alphanumeric(s_BNK1UAI, 303, 1, false);
    private final Field f136_ACTBALI = Field.alphanumeric(s_BNK1UAI, 309, 14, false);
    private final Field f137_MESSAGEL = Field.binary(s_BNK1UAI, 323, 4, 0, true, false);
    private final Field f140_MESSAGEA = Field.alphanumeric(s_BNK1UAI, 325, 1, false);
    private final Field f142_MESSAGEI = Field.alphanumeric(s_BNK1UAI, 331, 79, false);
    private final Field f143_DUMMYL = Field.binary(s_BNK1UAI, 410, 4, 0, true, false);
    private final Field f146_DUMMYA = Field.alphanumeric(s_BNK1UAI, 412, 1, false);
    private final Field f148_DUMMYI = Field.alphanumeric(s_BNK1UAI, 418, 1, false);
    private final Field f149_BNK1UAO = Field.group(s_BNK1UAI, 0, 419);
    private final Field f152_COMPANYC = Field.alphanumeric(s_BNK1UAI, 15, 1, false);
    private final Field f154_COMPANYH = Field.alphanumeric(s_BNK1UAI, 17, 1, false);
    private final Field f157_COMPANYO = Field.alphanumeric(s_BNK1UAI, 20, 52, false);
    private final Field f159_ACCNOC = Field.alphanumeric(s_BNK1UAI, 75, 1, false);
    private final Field f161_ACCNOH = Field.alphanumeric(s_BNK1UAI, 77, 1, false);
    private final Field f164_ACCNOO = Field.alphanumeric(s_BNK1UAI, 80, 8, false);
    private final Field f166_CUSTNOC = Field.alphanumeric(s_BNK1UAI, 91, 1, false);
    private final Field f168_CUSTNOH = Field.alphanumeric(s_BNK1UAI, 93, 1, false);
    private final Field f171_CUSTNOO = Field.alphanumeric(s_BNK1UAI, 96, 10, false);
    private final Field f173_SORTCC = Field.alphanumeric(s_BNK1UAI, 109, 1, false);
    private final Field f175_SORTCH = Field.alphanumeric(s_BNK1UAI, 111, 1, false);
    private final Field f178_SORTCO = Field.alphanumeric(s_BNK1UAI, 114, 6, false);
    private final Field f180_ACCNO2C = Field.alphanumeric(s_BNK1UAI, 123, 1, false);
    private final Field f182_ACCNO2H = Field.alphanumeric(s_BNK1UAI, 125, 1, false);
    private final Field f185_ACCNO2O = Field.alphanumeric(s_BNK1UAI, 128, 8, false);
    private final Field f187_ACTYPEC = Field.alphanumeric(s_BNK1UAI, 139, 1, false);
    private final Field f189_ACTYPEH = Field.alphanumeric(s_BNK1UAI, 141, 1, false);
    private final Field f192_ACTYPEO = Field.alphanumeric(s_BNK1UAI, 144, 8, false);
    private final Field f194_INTRTC = Field.alphanumeric(s_BNK1UAI, 155, 1, false);
    private final Field f196_INTRTH = Field.alphanumeric(s_BNK1UAI, 157, 1, false);
    private final Field f199_INTRTO = Field.numericEdited(s_BNK1UAI, 160, 7, "9999.99", false);
    private final Field f201_OPENDDC = Field.alphanumeric(s_BNK1UAI, 170, 1, false);
    private final Field f203_OPENDDH = Field.alphanumeric(s_BNK1UAI, 172, 1, false);
    private final Field f206_OPENDDO = Field.alphanumeric(s_BNK1UAI, 175, 2, false);
    private final Field f208_OPENMMC = Field.alphanumeric(s_BNK1UAI, 180, 1, false);
    private final Field f210_OPENMMH = Field.alphanumeric(s_BNK1UAI, 182, 1, false);
    private final Field f213_OPENMMO = Field.alphanumeric(s_BNK1UAI, 185, 2, false);
    private final Field f215_OPENYYC = Field.alphanumeric(s_BNK1UAI, 190, 1, false);
    private final Field f217_OPENYYH = Field.alphanumeric(s_BNK1UAI, 192, 1, false);
    private final Field f220_OPENYYO = Field.alphanumeric(s_BNK1UAI, 195, 4, false);
    private final Field f222_OVERDRC = Field.alphanumeric(s_BNK1UAI, 202, 1, false);
    private final Field f224_OVERDRH = Field.alphanumeric(s_BNK1UAI, 204, 1, false);
    private final Field f227_OVERDRO = Field.alphanumeric(s_BNK1UAI, 207, 8, false);
    private final Field f229_LSTMTDDC = Field.alphanumeric(s_BNK1UAI, 218, 1, false);
    private final Field f231_LSTMTDDH = Field.alphanumeric(s_BNK1UAI, 220, 1, false);
    private final Field f234_LSTMTDDO = Field.alphanumeric(s_BNK1UAI, 223, 2, false);
    private final Field f236_LSTMTMMC = Field.alphanumeric(s_BNK1UAI, 228, 1, false);
    private final Field f238_LSTMTMMH = Field.alphanumeric(s_BNK1UAI, 230, 1, false);
    private final Field f241_LSTMTMMO = Field.alphanumeric(s_BNK1UAI, 233, 2, false);
    private final Field f243_LSTMTYYC = Field.alphanumeric(s_BNK1UAI, 238, 1, false);
    private final Field f245_LSTMTYYH = Field.alphanumeric(s_BNK1UAI, 240, 1, false);
    private final Field f248_LSTMTYYO = Field.alphanumeric(s_BNK1UAI, 243, 4, false);
    private final Field f250_NSTMTDDC = Field.alphanumeric(s_BNK1UAI, 250, 1, false);
    private final Field f252_NSTMTDDH = Field.alphanumeric(s_BNK1UAI, 252, 1, false);
    private final Field f255_NSTMTDDO = Field.alphanumeric(s_BNK1UAI, 255, 2, false);
    private final Field f257_NSTMTMMC = Field.alphanumeric(s_BNK1UAI, 260, 1, false);
    private final Field f259_NSTMTMMH = Field.alphanumeric(s_BNK1UAI, 262, 1, false);
    private final Field f262_NSTMTMMO = Field.alphanumeric(s_BNK1UAI, 265, 2, false);
    private final Field f264_NSTMTYYC = Field.alphanumeric(s_BNK1UAI, 270, 1, false);
    private final Field f266_NSTMTYYH = Field.alphanumeric(s_BNK1UAI, 272, 1, false);
    private final Field f269_NSTMTYYO = Field.alphanumeric(s_BNK1UAI, 275, 4, false);
    private final Field f271_AVBALC = Field.alphanumeric(s_BNK1UAI, 282, 1, false);
    private final Field f273_AVBALH = Field.alphanumeric(s_BNK1UAI, 284, 1, false);
    private final Field f276_AVBALO = Field.alphanumeric(s_BNK1UAI, 287, 14, false);
    private final Field f278_ACTBALC = Field.alphanumeric(s_BNK1UAI, 304, 1, false);
    private final Field f280_ACTBALH = Field.alphanumeric(s_BNK1UAI, 306, 1, false);
    private final Field f283_ACTBALO = Field.alphanumeric(s_BNK1UAI, 309, 14, false);
    private final Field f285_MESSAGEC = Field.alphanumeric(s_BNK1UAI, 326, 1, false);
    private final Field f287_MESSAGEH = Field.alphanumeric(s_BNK1UAI, 328, 1, false);
    private final Field f290_MESSAGEO = Field.alphanumeric(s_BNK1UAI, 331, 79, false);
    private final Field f292_DUMMYC = Field.alphanumeric(s_BNK1UAI, 413, 1, false);
    private final Field f294_DUMMYH = Field.alphanumeric(s_BNK1UAI, 415, 1, false);
    private final Field f297_DUMMYO = Field.alphanumeric(s_BNK1UAI, 418, 1, false);
    private final Field f298_DFHAID = Field.group(s_DFHAID, 0, 36);
    private final Field f299_DFHNULL = Field.alphanumeric(s_DFHAID, 0, 1, false);
    private final Field f300_DFHENTER = Field.alphanumeric(s_DFHAID, 1, 1, false);
    private final Field f301_DFHCLEAR = Field.alphanumeric(s_DFHAID, 2, 1, false);
    private final Field f302_DFHCLRP = Field.alphanumeric(s_DFHAID, 3, 1, false);
    private final Field f303_DFHPEN = Field.alphanumeric(s_DFHAID, 4, 1, false);
    private final Field f304_DFHOPID = Field.alphanumeric(s_DFHAID, 5, 1, false);
    private final Field f305_DFHMSRE = Field.alphanumeric(s_DFHAID, 6, 1, false);
    private final Field f306_DFHSTRF = Field.alphanumeric(s_DFHAID, 7, 1, false);
    private final Field f307_DFHTRIG = Field.alphanumeric(s_DFHAID, 8, 1, false);
    private final Field f308_DFHPA1 = Field.alphanumeric(s_DFHAID, 9, 1, false);
    private final Field f309_DFHPA2 = Field.alphanumeric(s_DFHAID, 10, 1, false);
    private final Field f310_DFHPA3 = Field.alphanumeric(s_DFHAID, 11, 1, false);
    private final Field f311_DFHPF1 = Field.alphanumeric(s_DFHAID, 12, 1, false);
    private final Field f312_DFHPF2 = Field.alphanumeric(s_DFHAID, 13, 1, false);
    private final Field f313_DFHPF3 = Field.alphanumeric(s_DFHAID, 14, 1, false);
    private final Field f314_DFHPF4 = Field.alphanumeric(s_DFHAID, 15, 1, false);
    private final Field f315_DFHPF5 = Field.alphanumeric(s_DFHAID, 16, 1, false);
    private final Field f316_DFHPF6 = Field.alphanumeric(s_DFHAID, 17, 1, false);
    private final Field f317_DFHPF7 = Field.alphanumeric(s_DFHAID, 18, 1, false);
    private final Field f318_DFHPF8 = Field.alphanumeric(s_DFHAID, 19, 1, false);
    private final Field f319_DFHPF9 = Field.alphanumeric(s_DFHAID, 20, 1, false);
    private final Field f320_DFHPF10 = Field.alphanumeric(s_DFHAID, 21, 1, false);
    private final Field f321_DFHPF11 = Field.alphanumeric(s_DFHAID, 22, 1, false);
    private final Field f322_DFHPF12 = Field.alphanumeric(s_DFHAID, 23, 1, false);
    private final Field f323_DFHPF13 = Field.alphanumeric(s_DFHAID, 24, 1, false);
    private final Field f324_DFHPF14 = Field.alphanumeric(s_DFHAID, 25, 1, false);
    private final Field f325_DFHPF15 = Field.alphanumeric(s_DFHAID, 26, 1, false);
    private final Field f326_DFHPF16 = Field.alphanumeric(s_DFHAID, 27, 1, false);
    private final Field f327_DFHPF17 = Field.alphanumeric(s_DFHAID, 28, 1, false);
    private final Field f328_DFHPF18 = Field.alphanumeric(s_DFHAID, 29, 1, false);
    private final Field f329_DFHPF19 = Field.alphanumeric(s_DFHAID, 30, 1, false);
    private final Field f330_DFHPF20 = Field.alphanumeric(s_DFHAID, 31, 1, false);
    private final Field f331_DFHPF21 = Field.alphanumeric(s_DFHAID, 32, 1, false);
    private final Field f332_DFHPF22 = Field.alphanumeric(s_DFHAID, 33, 1, false);
    private final Field f333_DFHPF23 = Field.alphanumeric(s_DFHAID, 34, 1, false);
    private final Field f334_DFHPF24 = Field.alphanumeric(s_DFHAID, 35, 1, false);
    private final Field f348_WS_LSTMTDDI = Field.zoned(s_WS_LSTMTDDI, 0, 2, 0, false, false, false);
    private final Field f349_WS_LSTMTMMI = Field.zoned(s_WS_LSTMTMMI, 0, 2, 0, false, false, false);
    private final Field f350_WS_LSTMTYYI = Field.zoned(s_WS_LSTMTYYI, 0, 4, 0, false, false, false);
    private final Field f351_WS_NSTMTDDI = Field.zoned(s_WS_NSTMTDDI, 0, 2, 0, false, false, false);
    private final Field f352_WS_NSTMTMMI = Field.zoned(s_WS_NSTMTMMI, 0, 2, 0, false, false, false);
    private final Field f353_WS_NSTMTYYI = Field.zoned(s_WS_NSTMTYYI, 0, 4, 0, false, false, false);
    private final Field f354_WS_DATE_SPLIT = Field.group(s_WS_DATE_SPLIT, 0, 8);
    private final Field f355_WS_DATE_SPLIT_DD = Field.zoned(s_WS_DATE_SPLIT, 0, 2, 0, false, false, false);
    private final Field f356_WS_DATE_SPLIT_MM = Field.zoned(s_WS_DATE_SPLIT, 2, 2, 0, false, false, false);
    private final Field f357_WS_DATE_SPLIT_YY = Field.zoned(s_WS_DATE_SPLIT, 4, 4, 0, false, false, false);
    private final Field f359_WS_CONVERT_PICX = Field.alphanumeric(s_WS_CONVERSION, 0, 14, false);
    private final Field f361_WS_CONVERT_SIGN = Field.alphanumeric(s_WS_CONVERSION, 0, 1, false);
    private final Field f362_WS_CONVERT_DEC = Field.zoned(s_WS_CONVERSION, 1, 10, 0, false, false, false);
    private final Field f364_WS_CONVERT_REMAIN = Field.zoned(s_WS_CONVERSION, 12, 2, 0, false, false, false);
    private final Field f372_INT_RT_9 = Field.zoned(s_INT_RT_CONVERT, 0, 6, 2, false, false, false);
    private final Field f373_WS_COMM_AREA = Field.group(s_WS_COMM_AREA, 0, 99);
    private final Field f377_WS_COMM_ACCNO = Field.zoned(s_WS_COMM_AREA, 20, 8, 0, false, false, false);
    private final Field f379_WS_COMM_INT_RATE = Field.zoned(s_WS_COMM_AREA, 36, 6, 2, false, false, false);
    private final Field f380_WS_COMM_OPENED = Field.zoned(s_WS_COMM_AREA, 42, 8, 0, false, false, false);
    private final Field f381_WS_COMM_OVERDRAFT = Field.zoned(s_WS_COMM_AREA, 50, 8, 0, false, false, false);
    private final Field f382_WS_COMM_LAST_STMT_DT = Field.zoned(s_WS_COMM_AREA, 58, 8, 0, false, false, false);
    private final Field f383_WS_COMM_NEXT_STMT_DT = Field.zoned(s_WS_COMM_AREA, 66, 8, 0, false, false, false);
    private final Field f384_WS_COMM_AVAIL_BAL = Field.zoned(s_WS_COMM_AREA, 74, 12, 2, true, false, false);
    private final Field f385_WS_COMM_ACTUAL_BAL = Field.zoned(s_WS_COMM_AREA, 86, 12, 2, true, false, false);
    private final Field f388_INTRTI_COMP_1 = Field.hfp(s_INTRTI_COMP_1, 0, false);
    private final Field f389_INTRT_PIC9 = Field.numericEdited(s_INTRT_PIC9, 0, 7, "9999.99", false);
    private final Field f390_WS_NUM_COUNT_POINT = Field.binary(s_WS_NUM_COUNT_POINT, 0, 8, 0, true, false);
    private final Field f391_WS_NUM_COUNT_TOTAL = Field.binary(s_WS_NUM_COUNT_TOTAL, 0, 8, 0, true, false);
    private final Field f392_AVAILABLE_BALANCE_DISPLAY = Field.numericEdited(s_AVAILABLE_BALANCE_DISPLAY, 0, 14, "+9999999999.99", false);
    private final Field f393_ACTUAL_BALANCE_DISPLAY = Field.numericEdited(s_ACTUAL_BALANCE_DISPLAY, 0, 14, "+9999999999.99", false);
    private final Field f394_WS_U_TIME = Field.packed(s_WS_U_TIME, 0, 15, 0, true);
    private final Field f395_WS_ORIG_DATE = Field.alphanumeric(s_WS_ORIG_DATE, 0, 10, false);
    private final Field f409_WS_TIME_NOW = Field.zoned(s_WS_TIME_DATA, 0, 6, 0, false, false, false);
    private final Field f411_WS_TIME_NOW_GRP_HH = Field.zoned(s_WS_TIME_DATA, 0, 2, 0, false, false, false);
    private final Field f412_WS_TIME_NOW_GRP_MM = Field.zoned(s_WS_TIME_DATA, 2, 2, 0, false, false, false);
    private final Field f415_ABNDINFO_REC = Field.group(s_ABNDINFO_REC, 0, 681);
    private final Field f417_ABND_UTIME_KEY = Field.packed(s_ABNDINFO_REC, 0, 15, 0, true);
    private final Field f418_ABND_TASKNO_KEY = Field.zoned(s_ABNDINFO_REC, 8, 4, 0, false, false, false);
    private final Field f419_ABND_APPLID = Field.alphanumeric(s_ABNDINFO_REC, 12, 8, false);
    private final Field f420_ABND_TRANID = Field.alphanumeric(s_ABNDINFO_REC, 20, 4, false);
    private final Field f421_ABND_DATE = Field.alphanumeric(s_ABNDINFO_REC, 24, 10, false);
    private final Field f422_ABND_TIME = Field.alphanumeric(s_ABNDINFO_REC, 34, 8, false);
    private final Field f423_ABND_CODE = Field.alphanumeric(s_ABNDINFO_REC, 42, 4, false);
    private final Field f424_ABND_PROGRAM = Field.alphanumeric(s_ABNDINFO_REC, 46, 8, false);
    private final Field f425_ABND_RESPCODE = Field.zoned(s_ABNDINFO_REC, 54, 8, 0, true, true, true);
    private final Field f426_ABND_RESP2CODE = Field.zoned(s_ABNDINFO_REC, 63, 8, 0, true, true, true);
    private final Field f427_ABND_SQLCODE = Field.zoned(s_ABNDINFO_REC, 72, 8, 0, true, true, true);
    private final Field f428_ABND_FREEFORM = Field.alphanumeric(s_ABNDINFO_REC, 81, 600, false);
    private final Field f429_DFHCOMMAREA = Field.group(s_DFHCOMMAREA, 0, 107);
    private final Field f430_COMM_EYE = Field.alphanumeric(s_DFHCOMMAREA, 0, 4, false);
    private final Field f431_COMM_CUSTNO = Field.alphanumeric(s_DFHCOMMAREA, 4, 10, false);
    private final Field f432_COMM_SCODE = Field.alphanumeric(s_DFHCOMMAREA, 14, 6, false);
    private final Field f433_COMM_ACCNO = Field.zoned(s_DFHCOMMAREA, 20, 8, 0, false, false, false);
    private final Field f434_COMM_ACC_TYPE = Field.alphanumeric(s_DFHCOMMAREA, 28, 8, false);
    private final Field f435_COMM_INT_RATE = Field.zoned(s_DFHCOMMAREA, 36, 6, 2, false, false, false);
    private final Field f436_COMM_OPENED = Field.zoned(s_DFHCOMMAREA, 42, 8, 0, false, false, false);
    private final Field f437_COMM_OVERDRAFT = Field.zoned(s_DFHCOMMAREA, 50, 8, 0, false, false, false);
    private final Field f438_COMM_LAST_STMT_DT = Field.zoned(s_DFHCOMMAREA, 58, 8, 0, false, false, false);
    private final Field f439_COMM_NEXT_STMT_DT = Field.zoned(s_DFHCOMMAREA, 66, 8, 0, false, false, false);
    private final Field f440_COMM_AVAIL_BAL = Field.zoned(s_DFHCOMMAREA, 74, 12, 2, true, false, false);
    private final Field f441_COMM_ACTUAL_BAL = Field.zoned(s_DFHCOMMAREA, 86, 12, 2, true, false, false);
    private final Field f442_COMM_SUCCESS = Field.alphanumeric(s_DFHCOMMAREA, 98, 1, false);
    private final Field f443_COMM_PCB1_POINTER = Field.group(s_DFHCOMMAREA, 99, 8);
    private final Field f445_EIBTIME = Field.packed(s_DFHEIBLK, 0, 7, 0, true);
    private final Field f446_EIBDATE = Field.packed(s_DFHEIBLK, 4, 7, 0, true);
    private final Field f447_EIBTRNID = Field.alphanumeric(s_DFHEIBLK, 8, 4, false);
    private final Field f448_EIBTASKN = Field.packed(s_DFHEIBLK, 12, 7, 0, true);
    private final Field f449_EIBTRMID = Field.alphanumeric(s_DFHEIBLK, 16, 4, false);
    private final Field f452_EIBCALEN = Field.binary(s_DFHEIBLK, 24, 4, 0, true, false);
    private final Field f453_EIBAID = Field.alphanumeric(s_DFHEIBLK, 26, 1, false);
    private final Field f473_EIBRESP = Field.binary(s_DFHEIBLK, 76, 8, 0, true, false);
    private final Field f474_EIBRESP2 = Field.binary(s_DFHEIBLK, 80, 8, 0, true, false);
    private final Field f476_GG_RETURN_CODE = Field.binary(s_GG_RETURN_CODE, 0, 4, 0, true, false);
    private long f2_WS_CICS_RESP;  // WS-CICS-RESP PIC S9(8) BINARY
    private long f3_WS_CICS_RESP2;  // WS-CICS-RESP2 PIC S9(8) BINARY
    private String f6_WS_CICS_FAIL_MSG;  // WS-CICS-FAIL-MSG PIC X(70)
    private String f13_VALID_DATA_SW;  // VALID-DATA-SW PIC X
    private String f15_SEND_FLAG;  // SEND-FLAG PIC X
    private BigDecimal f17_ACTION_NUM;  // ACTION-NUM PIC 9 DISPLAY
    private long f19_RESPONSE_CODE;  // RESPONSE-CODE PIC S9(8) BINARY
    private String f20_COMMUNICATION_AREA;  // COMMUNICATION-AREA PIC X
    private BigDecimal f335_AMTI9;  // AMTI9 PIC 9(12) DISPLAY
    private BigDecimal f365_WS_CONVERTED_VAL1;  // WS-CONVERTED-VAL1 PIC S9(10)V99 DISPLAY
    private BigDecimal f366_WS_CONVERTED_VAL2;  // WS-CONVERTED-VAL2 PIC S9(10)V99 DISPLAY
    private BigDecimal f367_WS_CONVERTED_VAL3;  // WS-CONVERTED-VAL3 PIC S9(10)V99 DISPLAY
    private BigDecimal f368_WS_CONVERTED_VAL4;  // WS-CONVERTED-VAL4 PIC S9(10)V99 DISPLAY
    private String f374_WS_COMM_EYE;  // WS-COMM-EYE PIC X(4)
    private String f375_WS_COMM_CUSTNO;  // WS-COMM-CUSTNO PIC X(10)
    private String f376_WS_COMM_SCODE;  // WS-COMM-SCODE PIC X(6)
    private String f378_WS_COMM_ACC_TYPE;  // WS-COMM-ACC-TYPE PIC X(8)
    private String f386_WS_COMM_SUCCESS;  // WS-COMM-SUCCESS PIC X
    private String f387_COMPANY_NAME_FULL;  // COMPANY-NAME-FULL PIC X(32)
    private String f403_WS_ORIG_DATE_DD_X;  // WS-ORIG-DATE-DD-X PIC XX
    private String f405_WS_ORIG_DATE_MM_X;  // WS-ORIG-DATE-MM-X PIC XX
    private String f407_WS_ORIG_DATE_YYYY_X;  // WS-ORIG-DATE-YYYY-X PIC X(4)
    private String f414_WS_ABEND_PGM;  // WS-ABEND-PGM PIC X(8)
    /** WS-COMM-AREA's bytes, its typed fields written into them first. */
    private Field pack_f373_WS_COMM_AREA() {
        Cobol.putText(Field.alphanumeric(s_WS_COMM_AREA, 0, 4, false), f374_WS_COMM_EYE, CS);
        Cobol.putText(Field.alphanumeric(s_WS_COMM_AREA, 4, 10, false), f375_WS_COMM_CUSTNO, CS);
        Cobol.putText(Field.alphanumeric(s_WS_COMM_AREA, 14, 6, false), f376_WS_COMM_SCODE, CS);
        Cobol.putText(Field.alphanumeric(s_WS_COMM_AREA, 28, 8, false), f378_WS_COMM_ACC_TYPE, CS);
        Cobol.putText(Field.alphanumeric(s_WS_COMM_AREA, 98, 1, false), f386_WS_COMM_SUCCESS, CS);
        return f373_WS_COMM_AREA;
    }

    /** WS-COMM-AREA's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_f373_WS_COMM_AREA() {
        f374_WS_COMM_EYE = Cobol.text(Field.alphanumeric(s_WS_COMM_AREA, 0, 4, false), CS);
        f375_WS_COMM_CUSTNO = Cobol.text(Field.alphanumeric(s_WS_COMM_AREA, 4, 10, false), CS);
        f376_WS_COMM_SCODE = Cobol.text(Field.alphanumeric(s_WS_COMM_AREA, 14, 6, false), CS);
        f378_WS_COMM_ACC_TYPE = Cobol.text(Field.alphanumeric(s_WS_COMM_AREA, 28, 8, false), CS);
        f386_WS_COMM_SUCCESS = Cobol.text(Field.alphanumeric(s_WS_COMM_AREA, 98, 1, false), CS);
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
            java.util.Map.entry("PTD999", 32),
            java.util.Map.entry("PTD010", 31),
            java.util.Map.entry("POPULATE-TIME-DATE", 30),
            java.util.Map.entry("ATT999", 29),
            java.util.Map.entry("ATT010", 28),
            java.util.Map.entry("ABEND-THIS-TASK", 27),
            java.util.Map.entry("STM999", 26),
            java.util.Map.entry("STM010", 25),
            java.util.Map.entry("SEND-TERMINATION-MSG", 24),
            java.util.Map.entry("SM999", 23),
            java.util.Map.entry("SM010", 22),
            java.util.Map.entry("SEND-MAP", 21),
            java.util.Map.entry("UAD999", 20),
            java.util.Map.entry("UAD010", 19),
            java.util.Map.entry("UPD-ACC-DATA", 18),
            java.util.Map.entry("IAD999", 17),
            java.util.Map.entry("IAD010", 16),
            java.util.Map.entry("INQ-ACC-DATA", 15),
            java.util.Map.entry("VD999", 14),
            java.util.Map.entry("VD010", 13),
            java.util.Map.entry("VALIDATE-DATA", 12),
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

    private void in_Bnk1cacWsCommArea(Bnk1cacWsCommArea d, Storage s, int base) {
        if (d == null) {
            return;
        }
        Cobol.move(d.getWsCommCustno() == null ? BigDecimal.ZERO : new BigDecimal(d.getWsCommCustno().toString()), Field.zoned(s, base + 0, 10, 0, false, false, false), CS);
        Cobol.move(d.getWsCommAcctype() == null ? "" : d.getWsCommAcctype(), Field.alphanumeric(s, base + 10, 8, false), CS);
        Cobol.move(d.getWsCommIntrt() == null ? BigDecimal.ZERO : new BigDecimal(d.getWsCommIntrt().toString()), Field.zoned(s, base + 18, 6, 2, false, false, false), CS);
        Cobol.move(d.getWsCommOverdr() == null ? BigDecimal.ZERO : new BigDecimal(d.getWsCommOverdr().toString()), Field.zoned(s, base + 24, 8, 0, false, false, false), CS);
    }

    private void fill_Bnk1cacWsCommArea(Bnk1cacWsCommArea d, Storage s, int base) {
        d.setWsCommCustno(Cobol.num(Field.zoned(s, base + 0, 10, 0, false, false, false), CS).longValue());
        d.setWsCommAcctype(Cobol.text(Field.alphanumeric(s, base + 10, 8, false), CS));
        d.setWsCommIntrt(Cobol.num(Field.zoned(s, base + 18, 6, 2, false, false, false), CS));
        d.setWsCommOverdr(Cobol.num(Field.zoned(s, base + 24, 8, 0, false, false, false), CS).intValue());
    }

    private Bnk1cacWsCommArea out_Bnk1cacWsCommArea(Storage s, int base) {
        Bnk1cacWsCommArea d = new Bnk1cacWsCommArea();
        fill_Bnk1cacWsCommArea(d, s, base);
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

    private void in_InqaccDfhcommarea(InqaccDfhcommarea d, Storage s, int base) {
        if (d == null) {
            return;
        }
        Cobol.move(d.getInqaccEye() == null ? "" : d.getInqaccEye(), Field.alphanumeric(s, base + 0, 4, false), CS);
        Cobol.move(d.getInqaccCustno() == null ? BigDecimal.ZERO : new BigDecimal(d.getInqaccCustno().toString()), Field.zoned(s, base + 4, 10, 0, false, false, false), CS);
        Cobol.move(d.getInqaccScode() == null ? BigDecimal.ZERO : new BigDecimal(d.getInqaccScode().toString()), Field.zoned(s, base + 14, 6, 0, false, false, false), CS);
        Cobol.move(d.getInqaccAccno() == null ? BigDecimal.ZERO : new BigDecimal(d.getInqaccAccno().toString()), Field.zoned(s, base + 20, 8, 0, false, false, false), CS);
        Cobol.move(d.getInqaccAccType() == null ? "" : d.getInqaccAccType(), Field.alphanumeric(s, base + 28, 8, false), CS);
        Cobol.move(d.getInqaccIntRate() == null ? BigDecimal.ZERO : new BigDecimal(d.getInqaccIntRate().toString()), Field.zoned(s, base + 36, 6, 2, false, false, false), CS);
        Cobol.move(d.getInqaccOpened() == null ? BigDecimal.ZERO : new BigDecimal(d.getInqaccOpened().toString()), Field.zoned(s, base + 42, 8, 0, false, false, false), CS);
        Cobol.move(d.getInqaccOverdraft() == null ? BigDecimal.ZERO : new BigDecimal(d.getInqaccOverdraft().toString()), Field.zoned(s, base + 50, 8, 0, false, false, false), CS);
        Cobol.move(d.getInqaccLastStmtDt() == null ? BigDecimal.ZERO : new BigDecimal(d.getInqaccLastStmtDt().toString()), Field.zoned(s, base + 58, 8, 0, false, false, false), CS);
        Cobol.move(d.getInqaccNextStmtDt() == null ? BigDecimal.ZERO : new BigDecimal(d.getInqaccNextStmtDt().toString()), Field.zoned(s, base + 66, 8, 0, false, false, false), CS);
        Cobol.move(d.getInqaccAvailBal() == null ? BigDecimal.ZERO : new BigDecimal(d.getInqaccAvailBal().toString()), Field.zoned(s, base + 74, 12, 2, true, false, false), CS);
        Cobol.move(d.getInqaccActualBal() == null ? BigDecimal.ZERO : new BigDecimal(d.getInqaccActualBal().toString()), Field.zoned(s, base + 86, 12, 2, true, false, false), CS);
        Cobol.move(d.getInqaccSuccess() == null ? "" : d.getInqaccSuccess(), Field.alphanumeric(s, base + 98, 1, false), CS);
        DetCics.pointerIn(d.getInqaccPcb1Pointer(), s, base + 99, 8);
    }

    private void fill_InqaccDfhcommarea(InqaccDfhcommarea d, Storage s, int base) {
        d.setInqaccEye(Cobol.text(Field.alphanumeric(s, base + 0, 4, false), CS));
        d.setInqaccCustno(Cobol.num(Field.zoned(s, base + 4, 10, 0, false, false, false), CS).longValue());
        d.setInqaccScode(Cobol.num(Field.zoned(s, base + 14, 6, 0, false, false, false), CS).intValue());
        d.setInqaccAccno(Cobol.num(Field.zoned(s, base + 20, 8, 0, false, false, false), CS).intValue());
        d.setInqaccAccType(Cobol.text(Field.alphanumeric(s, base + 28, 8, false), CS));
        d.setInqaccIntRate(Cobol.num(Field.zoned(s, base + 36, 6, 2, false, false, false), CS));
        d.setInqaccOpened(Cobol.num(Field.zoned(s, base + 42, 8, 0, false, false, false), CS).intValue());
        d.setInqaccOverdraft(Cobol.num(Field.zoned(s, base + 50, 8, 0, false, false, false), CS).intValue());
        d.setInqaccLastStmtDt(Cobol.num(Field.zoned(s, base + 58, 8, 0, false, false, false), CS).intValue());
        d.setInqaccNextStmtDt(Cobol.num(Field.zoned(s, base + 66, 8, 0, false, false, false), CS).intValue());
        d.setInqaccAvailBal(Cobol.num(Field.zoned(s, base + 74, 12, 2, true, false, false), CS));
        d.setInqaccActualBal(Cobol.num(Field.zoned(s, base + 86, 12, 2, true, false, false), CS));
        d.setInqaccSuccess(Cobol.text(Field.alphanumeric(s, base + 98, 1, false), CS));
        d.setInqaccPcb1Pointer(DetCics.pointerOut(s, base + 99, 8));
    }

    private InqaccDfhcommarea out_InqaccDfhcommarea(Storage s, int base) {
        InqaccDfhcommarea d = new InqaccDfhcommarea();
        fill_InqaccDfhcommarea(d, s, base);
        return d;
    }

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

    private void in_Bnk1uacDfhcommarea(Bnk1uacDfhcommarea d, Storage s, int base) {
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
        DetCics.pointerIn(d.getCommPcb1Pointer(), s, base + 99, 8);
    }

    private void fill_Bnk1uacDfhcommarea(Bnk1uacDfhcommarea d, Storage s, int base) {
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
        d.setCommPcb1Pointer(DetCics.pointerOut(s, base + 99, 8));
    }

    private Bnk1uacDfhcommarea out_Bnk1uacDfhcommarea(Storage s, int base) {
        Bnk1uacDfhcommarea d = new Bnk1uacDfhcommarea();
        fill_Bnk1uacDfhcommarea(d, s, base);
        return d;
    }


    private final DatasetResolver datasets;
    private final CobolFiles files;
    private final MainframeClock clock;

    public Bnk1uacService(DatasetResolver datasets, CobolFiles files, MainframeClock clock) {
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
        System.arraycopy(IMAGE_s_BNK1UAI, 0, s_BNK1UAI.bytes, 0, IMAGE_s_BNK1UAI.length);
        System.arraycopy(IMAGE_s_DFHAID, 0, s_DFHAID.bytes, 0, IMAGE_s_DFHAID.length);
        System.arraycopy(IMAGE_s_WS_STUFF1, 0, s_WS_STUFF1.bytes, 0, IMAGE_s_WS_STUFF1.length);
        System.arraycopy(IMAGE_s_WS_STUFF3, 0, s_WS_STUFF3.bytes, 0, IMAGE_s_WS_STUFF3.length);
        System.arraycopy(IMAGE_s_WS_STUFF5, 0, s_WS_STUFF5.bytes, 0, IMAGE_s_WS_STUFF5.length);
        System.arraycopy(IMAGE_s_WS_LSTMTDDI, 0, s_WS_LSTMTDDI.bytes, 0, IMAGE_s_WS_LSTMTDDI.length);
        System.arraycopy(IMAGE_s_WS_LSTMTMMI, 0, s_WS_LSTMTMMI.bytes, 0, IMAGE_s_WS_LSTMTMMI.length);
        System.arraycopy(IMAGE_s_WS_LSTMTYYI, 0, s_WS_LSTMTYYI.bytes, 0, IMAGE_s_WS_LSTMTYYI.length);
        System.arraycopy(IMAGE_s_WS_NSTMTDDI, 0, s_WS_NSTMTDDI.bytes, 0, IMAGE_s_WS_NSTMTDDI.length);
        System.arraycopy(IMAGE_s_WS_NSTMTMMI, 0, s_WS_NSTMTMMI.bytes, 0, IMAGE_s_WS_NSTMTMMI.length);
        System.arraycopy(IMAGE_s_WS_NSTMTYYI, 0, s_WS_NSTMTYYI.bytes, 0, IMAGE_s_WS_NSTMTYYI.length);
        System.arraycopy(IMAGE_s_WS_DATE_SPLIT, 0, s_WS_DATE_SPLIT.bytes, 0, IMAGE_s_WS_DATE_SPLIT.length);
        System.arraycopy(IMAGE_s_WS_CONVERSION, 0, s_WS_CONVERSION.bytes, 0, IMAGE_s_WS_CONVERSION.length);
        System.arraycopy(IMAGE_s_INT_RT_CONVERT, 0, s_INT_RT_CONVERT.bytes, 0, IMAGE_s_INT_RT_CONVERT.length);
        System.arraycopy(IMAGE_s_WS_COMM_AREA, 0, s_WS_COMM_AREA.bytes, 0, IMAGE_s_WS_COMM_AREA.length);
        System.arraycopy(IMAGE_s_INTRTI_COMP_1, 0, s_INTRTI_COMP_1.bytes, 0, IMAGE_s_INTRTI_COMP_1.length);
        System.arraycopy(IMAGE_s_INTRT_PIC9, 0, s_INTRT_PIC9.bytes, 0, IMAGE_s_INTRT_PIC9.length);
        System.arraycopy(IMAGE_s_WS_NUM_COUNT_POINT, 0, s_WS_NUM_COUNT_POINT.bytes, 0, IMAGE_s_WS_NUM_COUNT_POINT.length);
        System.arraycopy(IMAGE_s_WS_NUM_COUNT_TOTAL, 0, s_WS_NUM_COUNT_TOTAL.bytes, 0, IMAGE_s_WS_NUM_COUNT_TOTAL.length);
        System.arraycopy(IMAGE_s_AVAILABLE_BALANCE_DISPLAY, 0, s_AVAILABLE_BALANCE_DISPLAY.bytes, 0, IMAGE_s_AVAILABLE_BALANCE_DISPLAY.length);
        System.arraycopy(IMAGE_s_ACTUAL_BALANCE_DISPLAY, 0, s_ACTUAL_BALANCE_DISPLAY.bytes, 0, IMAGE_s_ACTUAL_BALANCE_DISPLAY.length);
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
        f335_AMTI9 = new BigDecimal("0");
        f365_WS_CONVERTED_VAL1 = new BigDecimal("0");
        f366_WS_CONVERTED_VAL2 = new BigDecimal("0");
        f367_WS_CONVERTED_VAL3 = new BigDecimal("0");
        f368_WS_CONVERTED_VAL4 = new BigDecimal("0");
        f374_WS_COMM_EYE = "    ";
        f375_WS_COMM_CUSTNO = "          ";
        f376_WS_COMM_SCODE = "      ";
        f378_WS_COMM_ACC_TYPE = "        ";
        f386_WS_COMM_SUCCESS = " ";
        f387_COMPANY_NAME_FULL = "                                ";
        f403_WS_ORIG_DATE_DD_X = "  ";
        f405_WS_ORIG_DATE_MM_X = "  ";
        f407_WS_ORIG_DATE_YYYY_X = "    ";
        f414_WS_ABEND_PGM = "ABNDPROC";
        Cobol.moveFigurative(Figurative.ZEROS, f389_INTRT_PIC9, CS);
        Cobol.moveFigurative(Figurative.ZEROS, f392_AVAILABLE_BALANCE_DISPLAY, CS);
        Cobol.moveFigurative(Figurative.ZEROS, f393_ACTUAL_BALANCE_DISPLAY, CS);
        DC_100.reset();
    }

    /** The program run on its own (no JCL step, no CICS task, no caller): the PROCEDURE DIVISION from its
     *  initial storage; RETURN-CODE. */
    public int runProgram() {
        initialState();
        resetPerform();
        try {
            perform(0, 32);
        } catch (Goback g) {
            // the program ended
        }
        return Cobol.num(f476_GG_RETURN_CODE, CS).intValue();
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
            Cobol.move(task.transid(), f447_EIBTRNID, CS);
            Cobol.move(task.termid() == null ? "" : task.termid(), f449_EIBTRMID, CS);
            Cobol.store(f448_EIBTASKN, BigDecimal.valueOf(task.taskNumber()), false, CS);
            java.time.LocalDateTime now = task.now();
            Cobol.store(f446_EIBDATE, BigDecimal.valueOf((now.getYear() - 1900) * 1000L + now.getDayOfYear()), false, CS);
            Cobol.store(f445_EIBTIME, BigDecimal.valueOf(now.getHour() * 10000L + now.getMinute() * 100L + now.getSecond()), false, CS);
            switch (task.aid() == null ? "" : task.aid()) {
                case "NULL" -> Cobol.move(f299_DFHNULL, f453_EIBAID, CS);
                case "ENTER" -> Cobol.move(f300_DFHENTER, f453_EIBAID, CS);
                case "CLEAR" -> Cobol.move(f301_DFHCLEAR, f453_EIBAID, CS);
                case "CLRP" -> Cobol.move(f302_DFHCLRP, f453_EIBAID, CS);
                case "PEN" -> Cobol.move(f303_DFHPEN, f453_EIBAID, CS);
                case "OPID" -> Cobol.move(f304_DFHOPID, f453_EIBAID, CS);
                case "MSRE" -> Cobol.move(f305_DFHMSRE, f453_EIBAID, CS);
                case "STRF" -> Cobol.move(f306_DFHSTRF, f453_EIBAID, CS);
                case "TRIG" -> Cobol.move(f307_DFHTRIG, f453_EIBAID, CS);
                case "PA1" -> Cobol.move(f308_DFHPA1, f453_EIBAID, CS);
                case "PA2" -> Cobol.move(f309_DFHPA2, f453_EIBAID, CS);
                case "PA3" -> Cobol.move(f310_DFHPA3, f453_EIBAID, CS);
                case "PF1" -> Cobol.move(f311_DFHPF1, f453_EIBAID, CS);
                case "PF2" -> Cobol.move(f312_DFHPF2, f453_EIBAID, CS);
                case "PF3" -> Cobol.move(f313_DFHPF3, f453_EIBAID, CS);
                case "PF4" -> Cobol.move(f314_DFHPF4, f453_EIBAID, CS);
                case "PF5" -> Cobol.move(f315_DFHPF5, f453_EIBAID, CS);
                case "PF6" -> Cobol.move(f316_DFHPF6, f453_EIBAID, CS);
                case "PF7" -> Cobol.move(f317_DFHPF7, f453_EIBAID, CS);
                case "PF8" -> Cobol.move(f318_DFHPF8, f453_EIBAID, CS);
                case "PF9" -> Cobol.move(f319_DFHPF9, f453_EIBAID, CS);
                case "PF10" -> Cobol.move(f320_DFHPF10, f453_EIBAID, CS);
                case "PF11" -> Cobol.move(f321_DFHPF11, f453_EIBAID, CS);
                case "PF12" -> Cobol.move(f322_DFHPF12, f453_EIBAID, CS);
                case "PF13" -> Cobol.move(f323_DFHPF13, f453_EIBAID, CS);
                case "PF14" -> Cobol.move(f324_DFHPF14, f453_EIBAID, CS);
                case "PF15" -> Cobol.move(f325_DFHPF15, f453_EIBAID, CS);
                case "PF16" -> Cobol.move(f326_DFHPF16, f453_EIBAID, CS);
                case "PF17" -> Cobol.move(f327_DFHPF17, f453_EIBAID, CS);
                case "PF18" -> Cobol.move(f328_DFHPF18, f453_EIBAID, CS);
                case "PF19" -> Cobol.move(f329_DFHPF19, f453_EIBAID, CS);
                case "PF20" -> Cobol.move(f330_DFHPF20, f453_EIBAID, CS);
                case "PF21" -> Cobol.move(f331_DFHPF21, f453_EIBAID, CS);
                case "PF22" -> Cobol.move(f332_DFHPF22, f453_EIBAID, CS);
                case "PF23" -> Cobol.move(f333_DFHPF23, f453_EIBAID, CS);
                case "PF24" -> Cobol.move(f334_DFHPF24, f453_EIBAID, CS);
                default -> { }
            }
            Object ca = task.hasCommarea() ? task.commarea(Object.class) : null;
            int calen = 0;
            if (ca instanceof Bnk1uacDfhcommarea x) {
                in_Bnk1uacDfhcommarea(x, s_DFHCOMMAREA, 0);
                caBack = () -> fill_Bnk1uacDfhcommarea(x, s_DFHCOMMAREA, 0);
                calen = DetCics.eibCalen(task, 107);
            } else if (ca instanceof AbndprocDfhcommarea x) {
                in_AbndprocDfhcommarea(x, s_DFHCOMMAREA, 0);
                caBack = () -> fill_AbndprocDfhcommarea(x, s_DFHCOMMAREA, 0);
                calen = DetCics.eibCalen(task, 681);
            } else if (ca instanceof Bnk1cacWsCommArea x) {
                in_Bnk1cacWsCommArea(x, s_DFHCOMMAREA, 0);
                caBack = () -> fill_Bnk1cacWsCommArea(x, s_DFHCOMMAREA, 0);
                calen = DetCics.eibCalen(task, 32);
            } else if (ca instanceof InqaccDfhcommarea x) {
                in_InqaccDfhcommarea(x, s_DFHCOMMAREA, 0);
                caBack = () -> fill_InqaccDfhcommarea(x, s_DFHCOMMAREA, 0);
                calen = DetCics.eibCalen(task, 107);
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
            Cobol.store(f452_EIBCALEN, BigDecimal.valueOf(calen), false, CS);
            try {
                try {
                    perform(0, 32);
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

    public Bnk1uacDfhcommarea handleTransaction(String transid, Bnk1uacDfhcommarea request) {
        CicsTask.Region region = CicsTask.region();
        CicsTask task = region.transaction(transid, request);
        region.run(task, "BNK1UAC", this::runTask);
        if (task.returned(Object.class) instanceof byte[] wide) {
            Bnk1uacDfhcommarea read = wideAnswer(wide, Bnk1uacDfhcommarea.class);
            if (read == null) {
                read = codecAnswer(wide, Bnk1uacDfhcommarea.class);
            }
            if (read != null) {
                return read;
            }
        }
        return task.returned(Bnk1uacDfhcommarea.class);
    }

    public Bnk1uacDfhcommarea handleTransaction(String transid, Bnk1uacDfhcommarea request, byte[] area) {
        CicsTask.Region region = CicsTask.region();
        CicsTask task = region.transaction(transid, request, area);
        region.run(task, "BNK1UAC", this::runTask);
        lastAnswerBytes = task.returnedBytes();
        if (task.returned(Object.class) instanceof byte[] wide) {
            Bnk1uacDfhcommarea read = wideAnswer(wide, Bnk1uacDfhcommarea.class);
            if (read == null) {
                read = codecAnswer(wide, Bnk1uacDfhcommarea.class);
            }
            if (read != null) {
                return read;
            }
        }
        return task.returned(Bnk1uacDfhcommarea.class);
    }

    // @facade-helper: a handleTransaction answer read from the COMMAREA bytes a RETURN passed (#4695)
    /** #4695: the COMMAREA bytes a RETURN passed with a LENGTH past the DTO (the region's EBCDIC), read through
     *  `type`'s layout (fromCommarea, #4449) in this port's page; null when `type` has no layout or the bytes are
     *  shorter than its record. @facade-helper */
    private static <T> T wideAnswer(byte[] ebcdic, Class<T> type) {
        try {
            return type.cast(type.getMethod("fromCommarea", byte[].class).invoke(null, (Object) DetCics.commareaIn(ebcdic, CS)));
        } catch (ReflectiveOperationException e) {
            return null;
        }
    }

    // @facade-helper: a handleTransaction answer read through the storage codec (#5089)
    /** #5089: the COMMAREA bytes a RETURN passed with a LENGTH that differs from the record, read through the
     *  program's own codec: the bytes past the record are storage no one defined and are dropped, a POINTER the
     *  LENGTH stops short of reads NULL; null when the bytes stop short of the non-POINTER properties or the
     *  type has no codec. @facade-helper */
    private <T> T codecAnswer(byte[] ebcdic, Class<T> type) {
        if (type == Bnk1cacWsCommArea.class) {
            return ebcdic.length < 32 ? null : type.cast(out_Bnk1cacWsCommArea(wideStorage(ebcdic, 32), 0));
        }
        if (type == AbndprocDfhcommarea.class) {
            return ebcdic.length < 681 ? null : type.cast(out_AbndprocDfhcommarea(wideStorage(ebcdic, 681), 0));
        }
        if (type == InqaccDfhcommarea.class) {
            return ebcdic.length < 99 ? null : type.cast(out_InqaccDfhcommarea(wideStorage(ebcdic, 107), 0));
        }
        if (type == UpdaccDfhcommarea.class) {
            return ebcdic.length < 99 ? null : type.cast(out_UpdaccDfhcommarea(wideStorage(ebcdic, 99), 0));
        }
        if (type == Bnk1uacDfhcommarea.class) {
            return ebcdic.length < 99 ? null : type.cast(out_Bnk1uacDfhcommarea(wideStorage(ebcdic, 107), 0));
        }
        return null;
    }

    private static Storage wideStorage(byte[] ebcdic, int extent) {
        byte[] page = DetCics.commareaIn(ebcdic, CS);
        Storage s = new Storage(extent);
        System.arraycopy(page, 0, s.bytes, 0, Math.min(page.length, extent));
        return s;
    }

    private static boolean wideSame(Storage s, byte[] ebcdic) {
        byte[] page = DetCics.commareaIn(ebcdic, CS);
        int n = Math.min(page.length, s.bytes.length);
        return java.util.Arrays.equals(java.util.Arrays.copyOf(s.bytes, n), java.util.Arrays.copyOf(page, n));
    }

    /** #5089: whether `dto` is the record the COMMAREA bytes a RETURN passed hold: the DTO written back through the
     *  codec over the passed bytes and compared with the bytes over the span both define (a record past LENGTH was never passed, bytes
     *  past the record are undefined). @facade-helper */
    public boolean wideSame(byte[] ebcdic, Object dto) {
        if (dto instanceof Bnk1cacWsCommArea d) {
            Storage s = wideStorage(ebcdic, 32);  // bytes no property names (FILLER) stay as passed
            in_Bnk1cacWsCommArea(d, s, 0);
            return wideSame(s, ebcdic);
        }
        if (dto instanceof AbndprocDfhcommarea d) {
            Storage s = wideStorage(ebcdic, 681);  // bytes no property names (FILLER) stay as passed
            in_AbndprocDfhcommarea(d, s, 0);
            return wideSame(s, ebcdic);
        }
        if (dto instanceof InqaccDfhcommarea d) {
            Storage s = wideStorage(ebcdic, 107);  // bytes no property names (FILLER) stay as passed
            in_InqaccDfhcommarea(d, s, 0);
            return wideSame(s, ebcdic);
        }
        if (dto instanceof UpdaccDfhcommarea d) {
            Storage s = wideStorage(ebcdic, 99);  // bytes no property names (FILLER) stay as passed
            in_UpdaccDfhcommarea(d, s, 0);
            return wideSame(s, ebcdic);
        }
        if (dto instanceof Bnk1uacDfhcommarea d) {
            Storage s = wideStorage(ebcdic, 107);  // bytes no property names (FILLER) stay as passed
            in_Bnk1uacDfhcommarea(d, s, 0);
            return wideSame(s, ebcdic);
        }
        return false;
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
                perform(0, 32);
            } catch (Goback g) {
                // the program ended
            }
            return Cobol.num(f476_GG_RETURN_CODE, CS).intValue();
        } finally {
            Cobol.swapTruncBinary(truncBefore);
            Cobol.swapNumprocPfd(pfdBefore);
        }
    }

    @Override
    protected int paragraphCount() { return 33; }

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
        if ((Cobol.num(f452_EIBCALEN, CS).compareTo(BigDecimal.ZERO) == 0)) {
            // MOVE LOW-VALUE TO BNK1UAO
            Cobol.moveFigurative(Figurative.LOW_VALUES, f149_BNK1UAO, CS);
            // MOVE -1 TO ACCNOL
            Cobol.move(DM1, f29_ACCNOL, CS);
            // SET SEND-ERASE TO TRUE
            f15_SEND_FLAG = "1";
            // INITIALIZE WS-COMM-AREA
            pack_f373_WS_COMM_AREA();
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f373_WS_COMM_AREA.storage(), f373_WS_COMM_AREA.offset() + 0, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f373_WS_COMM_AREA.storage(), f373_WS_COMM_AREA.offset() + 4, 10, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f373_WS_COMM_AREA.storage(), f373_WS_COMM_AREA.offset() + 14, 6, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f373_WS_COMM_AREA.storage(), f373_WS_COMM_AREA.offset() + 20, 8, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f373_WS_COMM_AREA.storage(), f373_WS_COMM_AREA.offset() + 28, 8, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f373_WS_COMM_AREA.storage(), f373_WS_COMM_AREA.offset() + 36, 6, 2, false, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f373_WS_COMM_AREA.storage(), f373_WS_COMM_AREA.offset() + 42, 8, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f373_WS_COMM_AREA.storage(), f373_WS_COMM_AREA.offset() + 50, 8, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f373_WS_COMM_AREA.storage(), f373_WS_COMM_AREA.offset() + 58, 8, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f373_WS_COMM_AREA.storage(), f373_WS_COMM_AREA.offset() + 66, 8, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f373_WS_COMM_AREA.storage(), f373_WS_COMM_AREA.offset() + 74, 12, 2, true, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f373_WS_COMM_AREA.storage(), f373_WS_COMM_AREA.offset() + 86, 12, 2, true, false, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f373_WS_COMM_AREA.storage(), f373_WS_COMM_AREA.offset() + 98, 1, false), CS);
            unpack_f373_WS_COMM_AREA();
            // PERFORM SEND-MAP
            perform(21, 23);
        } else if ((((Cobol.compare(f453_EIBAID, f308_DFHPA1, CS) == 0 || Cobol.compare(f453_EIBAID, f309_DFHPA2, CS) == 0) || Cobol.compare(f453_EIBAID, f310_DFHPA3, CS) == 0))) {
            // CONTINUE
        } else if ((Cobol.compare(f453_EIBAID, f313_DFHPF3, CS) == 0)) {
            // EXEC CICS RETURN TRANSID('OMEN') IMMEDIATE RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
            int[] rr1 = task.returnImmediate("OMEN".strip(), null, null);
            if (rr1[0] == 0) { caBack.run(); throw new Goback(); }
            Cobol.store(f473_EIBRESP, BigDecimal.valueOf(rr1[0]), false, CS);
            Cobol.store(f474_EIBRESP2, BigDecimal.valueOf(rr1[1]), false, CS);
            f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(rr1[0]), 8, true, false, CS);
            f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(rr1[1]), 8, true, false, CS);
        } else if (((Cobol.compare(f453_EIBAID, f298_DFHAID, CS) == 0 || Cobol.compare(f453_EIBAID, f322_DFHPF12, CS) == 0))) {
            // PERFORM SEND-TERMINATION-MSG
            perform(24, 26);
            // EXEC CICS RETURN END-EXEC
            caBack.run();
            task.returnTransid(null, null);
            if (true) throw new Goback();
        } else if ((Cobol.compare(f453_EIBAID, f301_DFHCLEAR, CS) == 0)) {
            // EXEC CICS SEND CONTROL ERASE FREEKB END-EXEC
            task.sendControl(null, "ERASE", "FREEKB");
            Cobol.store(f473_EIBRESP, BigDecimal.valueOf(0), false, CS);
            Cobol.store(f474_EIBRESP2, BigDecimal.valueOf(0), false, CS);
            if (0 != 0) {
                int to = condition(DetCics.condition(0));
                if (to >= 0) return GOTO | to;
            }
            // EXEC CICS RETURN END-EXEC
            caBack.run();
            task.returnTransid(null, null);
            if (true) throw new Goback();
        } else if ((Cobol.compare(f453_EIBAID, f300_DFHENTER, CS) == 0)) {
            // PERFORM PROCESS-MAP
            perform(3, 5);
        } else if ((Cobol.compare(f453_EIBAID, f315_DFHPF5, CS) == 0)) {
            // PERFORM PROCESS-MAP
            perform(3, 5);
        } else if (true) {
            // MOVE LOW-VALUES TO BNK1UAO
            Cobol.moveFigurative(Figurative.LOW_VALUES, f149_BNK1UAO, CS);
            // MOVE 'Invalid key pressed.' TO MESSAGEO
            Cobol.move("Invalid key pressed.", f290_MESSAGEO, CS);
            // MOVE -1 TO ACCNOL
            Cobol.move(DM1, f29_ACCNOL, CS);
            // SET SEND-DATAONLY-ALARM TO TRUE
            f15_SEND_FLAG = "3";
            // PERFORM SEND-MAP
            perform(21, 23);
        }
        // IF EIBCALEN NOT = ZERO
        if (!(Cobol.num(f452_EIBCALEN, CS).compareTo(BigDecimal.ZERO) == 0)) {
            // MOVE COMM-EYE TO WS-COMM-EYE
            f374_WS_COMM_EYE = Cobol.moveText(f430_COMM_EYE, 4, CS);
            // MOVE COMM-CUSTNO TO WS-COMM-CUSTNO
            f375_WS_COMM_CUSTNO = Cobol.moveText(f431_COMM_CUSTNO, 10, CS);
            // MOVE COMM-SCODE TO WS-COMM-SCODE
            f376_WS_COMM_SCODE = Cobol.moveText(f432_COMM_SCODE, 6, CS);
            // MOVE COMM-ACCNO TO WS-COMM-ACCNO
            Cobol.move(f433_COMM_ACCNO, f377_WS_COMM_ACCNO, CS);
            // MOVE COMM-ACC-TYPE TO WS-COMM-ACC-TYPE
            f378_WS_COMM_ACC_TYPE = Cobol.moveText(f434_COMM_ACC_TYPE, 8, CS);
            // MOVE COMM-INT-RATE TO WS-COMM-INT-RATE
            Cobol.move(f435_COMM_INT_RATE, f379_WS_COMM_INT_RATE, CS);
            // MOVE COMM-OPENED TO WS-COMM-OPENED
            Cobol.move(f436_COMM_OPENED, f380_WS_COMM_OPENED, CS);
            // MOVE COMM-OVERDRAFT TO WS-COMM-OVERDRAFT
            Cobol.move(f437_COMM_OVERDRAFT, f381_WS_COMM_OVERDRAFT, CS);
            // MOVE COMM-LAST-STMT-DT TO WS-COMM-LAST-STMT-DT
            Cobol.move(f438_COMM_LAST_STMT_DT, f382_WS_COMM_LAST_STMT_DT, CS);
            // MOVE COMM-NEXT-STMT-DT TO WS-COMM-NEXT-STMT-DT
            Cobol.move(f439_COMM_NEXT_STMT_DT, f383_WS_COMM_NEXT_STMT_DT, CS);
            // MOVE COMM-AVAIL-BAL TO WS-COMM-AVAIL-BAL
            Cobol.move(f440_COMM_AVAIL_BAL, f384_WS_COMM_AVAIL_BAL, CS);
            // MOVE COMM-ACTUAL-BAL TO WS-COMM-ACTUAL-BAL
            Cobol.move(f441_COMM_ACTUAL_BAL, f385_WS_COMM_ACTUAL_BAL, CS);
        }
        // EXEC CICS RETURN TRANSID('OUAC') COMMAREA(WS-COMM-AREA) LENGTH(99) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
        pack_f373_WS_COMM_AREA();
        int[] rr2 = task.returnTransidResp("OUAC".strip(), DetCics.commareaOut(out_Bnk1cacWsCommArea(f373_WS_COMM_AREA.storage(), f373_WS_COMM_AREA.offset()), f373_WS_COMM_AREA, 99, 32, CS), 99);
        if (rr2[0] == 0) { caBack.run(); throw new Goback(); }
        Cobol.store(f473_EIBRESP, BigDecimal.valueOf(rr2[0]), false, CS);
        Cobol.store(f474_EIBRESP2, BigDecimal.valueOf(rr2[1]), false, CS);
        f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(rr2[0]), 8, true, false, CS);
        f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(rr2[1]), 8, true, false, CS);
        // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
        if (!(f2_WS_CICS_RESP == 0L)) {
            // INITIALIZE ABNDINFO-REC
            Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 12, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 20, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 24, 10, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 34, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 42, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 46, 8, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 81, 600, false), CS);
            // MOVE EIBRESP TO ABND-RESPCODE
            Cobol.move(f473_EIBRESP, f425_ABND_RESPCODE, CS);
            // MOVE EIBRESP2 TO ABND-RESP2CODE
            Cobol.move(f474_EIBRESP2, f426_ABND_RESP2CODE, CS);
            // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
            DetCics.putText(f419_ABND_APPLID, task.assignApplid(), CS);
            // MOVE EIBTASKN TO ABND-TASKNO-KEY
            Cobol.move(f448_EIBTASKN, f418_ABND_TASKNO_KEY, CS);
            // MOVE EIBTRNID TO ABND-TRANID
            Cobol.move(f447_EIBTRNID, f420_ABND_TRANID, CS);
            // PERFORM POPULATE-TIME-DATE
            perform(30, 32);
            // MOVE WS-ORIG-DATE TO ABND-DATE
            Cobol.move(f395_WS_ORIG_DATE, f421_ABND_DATE, CS);
            // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
            Cobol.string(f422_ABND_TIME, null, CS, Cobol.StringPart.size(f411_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f412_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f412_WS_TIME_NOW_GRP_MM));
            // MOVE WS-U-TIME TO ABND-UTIME-KEY
            Cobol.move(f394_WS_U_TIME, f417_ABND_UTIME_KEY, CS);
            // MOVE 'HBNK' TO ABND-CODE
            Cobol.move("HBNK", f423_ABND_CODE, CS);
            // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
            DetCics.putText(f424_ABND_PROGRAM, "BNK1UAC ", CS);
            // MOVE ZEROS TO ABND-SQLCODE
            Cobol.moveFigurative(Figurative.ZEROS, f427_ABND_SQLCODE, CS);
            // STRING 'A010 - RETURN TRANSID(OUAC) FAIL.' DELIMITED BY SIZE, ' EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY S
            Cobol.string(f428_ABND_FREEFORM, null, CS, Cobol.StringPart.size("A010 - RETURN TRANSID(OUAC) FAIL.", CS), Cobol.StringPart.size(" EIBRESP=", CS), Cobol.StringPart.size(f425_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f426_ABND_RESP2CODE));
            // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
            Storage cw5 = Cobol.commarea(f415_ABNDINFO_REC, 681);
            AbndprocDfhcommarea ca4 = out_AbndprocDfhcommarea(Cobol.commarea(f415_ABNDINFO_REC, 681), 0);
            String lr3 = task.link(f414_WS_ABEND_PGM.strip(), ca4, 681, cw5.bytes);
            if ("NORMAL".equals(lr3)) {
                if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca4, cw5, 0); }
                Cobol.commareaBack(cw5, f415_ABNDINFO_REC);
            }
            String exit6 = task.abendExit();
            if (exit6 != null) return GOTO | paragraph(exit6);
            if (task.ended()) throw abended();
            Cobol.store(f473_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr3)), false, CS);
            Cobol.store(f474_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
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
            // MOVE 'BNK1UAC - A010 - RETURN TRANSID(OUAC) FAIL' TO WS-CICS-FAIL-MSG
            f6_WS_CICS_FAIL_MSG = "BNK1UAC - A010 - RETURN TRANSID(OUAC) FAIL                            ";
            // MOVE WS-CICS-RESP TO WS-CICS-RESP-DISP
            Cobol.move(BigDecimal.valueOf(f2_WS_CICS_RESP), f8_WS_CICS_RESP_DISP, CS);
            // MOVE WS-CICS-RESP2 TO WS-CICS-RESP2-DISP
            Cobol.move(BigDecimal.valueOf(f3_WS_CICS_RESP2), f10_WS_CICS_RESP2_DISP, CS);
            // PERFORM ABEND-THIS-TASK
            perform(27, 29);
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
        // MOVE 'Y' TO VALID-DATA-SW
        f13_VALID_DATA_SW = "Y";
        // IF EIBAID = DFHENTER
        if (Cobol.compare(f453_EIBAID, f300_DFHENTER, CS) == 0) {
            // PERFORM EDIT-DATA
            perform(9, 11);
            // IF VALID-DATA-SW = 'Y'
            if (f13_VALID_DATA_SW.equals("Y")) {
                // PERFORM INQ-ACC-DATA
                perform(15, 17);
            }
        }
        // IF EIBAID = DFHPF5
        if (Cobol.compare(f453_EIBAID, f315_DFHPF5, CS) == 0) {
            // PERFORM VALIDATE-DATA
            perform(12, 14);
            // IF VALID-DATA-SW = 'Y'
            if (f13_VALID_DATA_SW.equals("Y")) {
                // PERFORM UPD-ACC-DATA
                perform(18, 20);
            }
        }
        // SET SEND-DATAONLY-ALARM TO TRUE
        f15_SEND_FLAG = "3";
        // PERFORM SEND-MAP
        perform(21, 23);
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
        // EXEC CICS RECEIVE MAP('BNK1UA') MAPSET('BNK1UAM') INTO(BNK1UAI) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
        int[] planned10 = task.planned("RECEIVE-MAP", "BNK1UA");
        java.util.Optional<Bnk1uaScreen> received7 = planned10[0] != 0 ? java.util.Optional.empty() : task.receive("BNK1UA", "BNK1UAM", Bnk1uaScreen.class);
        int resp9 = planned10[0] != 0 ? planned10[0] : received7.isPresent() ? 0 : 36;
        if (received7.isPresent()) {
            java.util.Arrays.fill(f21_BNK1UAI.storage().bytes, f21_BNK1UAI.offset(), f21_BNK1UAI.offset() + f21_BNK1UAI.length(), (byte) 0);
            java.util.Map<String, String> typed8 = received7.get().screenValues();
            if (typed8.get("COMPANY") != null) {
                DetCics.typed(f28_COMPANYI, f23_COMPANYL, typed8.get("COMPANY"), CS);
            }
            if (typed8.get("ACCNO") != null) {
                com.gitgalaxy.modernized.cobolrt.cics.DetJustify.place(f34_ACCNOI, f29_ACCNOL, typed8.get("ACCNO"), CS, "RIGHT,ZERO");
            }
            if (typed8.get("CUSTNO") != null) {
                DetCics.typed(f40_CUSTNOI, f35_CUSTNOL, typed8.get("CUSTNO"), CS);
            }
            if (typed8.get("SORTC") != null) {
                DetCics.typed(f46_SORTCI, f41_SORTCL, typed8.get("SORTC"), CS);
            }
            if (typed8.get("ACCNO2") != null) {
                DetCics.typed(f52_ACCNO2I, f47_ACCNO2L, typed8.get("ACCNO2"), CS);
            }
            if (typed8.get("ACTYPE") != null) {
                DetCics.typed(f58_ACTYPEI, f53_ACTYPEL, typed8.get("ACTYPE"), CS);
            }
            if (typed8.get("INTRT") != null) {
                DetCics.typed(f64_INTRTI, f59_INTRTL, typed8.get("INTRT"), CS);
            }
            if (typed8.get("OPENDD") != null) {
                DetCics.typed(f70_OPENDDI, f65_OPENDDL, typed8.get("OPENDD"), CS);
            }
            if (typed8.get("OPENMM") != null) {
                DetCics.typed(f76_OPENMMI, f71_OPENMML, typed8.get("OPENMM"), CS);
            }
            if (typed8.get("OPENYY") != null) {
                DetCics.typed(f82_OPENYYI, f77_OPENYYL, typed8.get("OPENYY"), CS);
            }
            if (typed8.get("OVERDR") != null) {
                DetCics.typed(f88_OVERDRI, f83_OVERDRL, typed8.get("OVERDR"), CS);
            }
            if (typed8.get("LSTMTDD") != null) {
                DetCics.typed(f94_LSTMTDDI, f89_LSTMTDDL, typed8.get("LSTMTDD"), CS);
            }
            if (typed8.get("LSTMTMM") != null) {
                DetCics.typed(f100_LSTMTMMI, f95_LSTMTMML, typed8.get("LSTMTMM"), CS);
            }
            if (typed8.get("LSTMTYY") != null) {
                DetCics.typed(f106_LSTMTYYI, f101_LSTMTYYL, typed8.get("LSTMTYY"), CS);
            }
            if (typed8.get("NSTMTDD") != null) {
                DetCics.typed(f112_NSTMTDDI, f107_NSTMTDDL, typed8.get("NSTMTDD"), CS);
            }
            if (typed8.get("NSTMTMM") != null) {
                DetCics.typed(f118_NSTMTMMI, f113_NSTMTMML, typed8.get("NSTMTMM"), CS);
            }
            if (typed8.get("NSTMTYY") != null) {
                DetCics.typed(f124_NSTMTYYI, f119_NSTMTYYL, typed8.get("NSTMTYY"), CS);
            }
            if (typed8.get("AVBAL") != null) {
                DetCics.typed(f130_AVBALI, f125_AVBALL, typed8.get("AVBAL"), CS);
            }
            if (typed8.get("ACTBAL") != null) {
                DetCics.typed(f136_ACTBALI, f131_ACTBALL, typed8.get("ACTBAL"), CS);
            }
            if (typed8.get("MESSAGE") != null) {
                DetCics.typed(f142_MESSAGEI, f137_MESSAGEL, typed8.get("MESSAGE"), CS);
            }
            if (typed8.get("DUMMY") != null) {
                DetCics.typed(f148_DUMMYI, f143_DUMMYL, typed8.get("DUMMY"), CS);
            }
        }
        Cobol.store(f473_EIBRESP, BigDecimal.valueOf(resp9), false, CS);
        Cobol.store(f474_EIBRESP2, BigDecimal.valueOf(0), false, CS);
        f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(resp9), 8, true, false, CS);
        f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(0), 8, true, false, CS);
        // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
        if (!(f2_WS_CICS_RESP == 0L)) {
            // INITIALIZE ABNDINFO-REC
            Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 12, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 20, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 24, 10, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 34, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 42, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 46, 8, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 81, 600, false), CS);
            // MOVE EIBRESP TO ABND-RESPCODE
            Cobol.move(f473_EIBRESP, f425_ABND_RESPCODE, CS);
            // MOVE EIBRESP2 TO ABND-RESP2CODE
            Cobol.move(f474_EIBRESP2, f426_ABND_RESP2CODE, CS);
            // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
            DetCics.putText(f419_ABND_APPLID, task.assignApplid(), CS);
            // MOVE EIBTASKN TO ABND-TASKNO-KEY
            Cobol.move(f448_EIBTASKN, f418_ABND_TASKNO_KEY, CS);
            // MOVE EIBTRNID TO ABND-TRANID
            Cobol.move(f447_EIBTRNID, f420_ABND_TRANID, CS);
            // PERFORM POPULATE-TIME-DATE
            perform(30, 32);
            // MOVE WS-ORIG-DATE TO ABND-DATE
            Cobol.move(f395_WS_ORIG_DATE, f421_ABND_DATE, CS);
            // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
            Cobol.string(f422_ABND_TIME, null, CS, Cobol.StringPart.size(f411_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f412_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f412_WS_TIME_NOW_GRP_MM));
            // MOVE WS-U-TIME TO ABND-UTIME-KEY
            Cobol.move(f394_WS_U_TIME, f417_ABND_UTIME_KEY, CS);
            // MOVE 'HBNK' TO ABND-CODE
            Cobol.move("HBNK", f423_ABND_CODE, CS);
            // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
            DetCics.putText(f424_ABND_PROGRAM, "BNK1UAC ", CS);
            // MOVE ZEROS TO ABND-SQLCODE
            Cobol.moveFigurative(Figurative.ZEROS, f427_ABND_SQLCODE, CS);
            // STRING 'RM010 - RECEIVE MAP FAIL.' DELIMITED BY SIZE, ' EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY SIZE, ABN
            Cobol.string(f428_ABND_FREEFORM, null, CS, Cobol.StringPart.size("RM010 - RECEIVE MAP FAIL.", CS), Cobol.StringPart.size(" EIBRESP=", CS), Cobol.StringPart.size(f425_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f426_ABND_RESP2CODE));
            // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
            Storage cw13 = Cobol.commarea(f415_ABNDINFO_REC, 681);
            AbndprocDfhcommarea ca12 = out_AbndprocDfhcommarea(Cobol.commarea(f415_ABNDINFO_REC, 681), 0);
            String lr11 = task.link(f414_WS_ABEND_PGM.strip(), ca12, 681, cw13.bytes);
            if ("NORMAL".equals(lr11)) {
                if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca12, cw13, 0); }
                Cobol.commareaBack(cw13, f415_ABNDINFO_REC);
            }
            String exit14 = task.abendExit();
            if (exit14 != null) return GOTO | paragraph(exit14);
            if (task.ended()) throw abended();
            Cobol.store(f473_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr11)), false, CS);
            Cobol.store(f474_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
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
            // MOVE 'BNKUAC - RM010 - RECEIVE MAP FAIL ' TO WS-CICS-FAIL-MSG
            f6_WS_CICS_FAIL_MSG = "BNKUAC - RM010 - RECEIVE MAP FAIL                                     ";
            // MOVE WS-CICS-RESP TO WS-CICS-RESP-DISP
            Cobol.move(BigDecimal.valueOf(f2_WS_CICS_RESP), f8_WS_CICS_RESP_DISP, CS);
            // MOVE WS-CICS-RESP2 TO WS-CICS-RESP2-DISP
            Cobol.move(BigDecimal.valueOf(f3_WS_CICS_RESP2), f10_WS_CICS_RESP2_DISP, CS);
            // PERFORM ABEND-THIS-TASK
            perform(27, 29);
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
        // IF ACCNOI NOT NUMERIC
        if (!(Cobol.isNumeric(f34_ACCNOI, CS))) {
            // MOVE 'Please enter an account number. ' TO MESSAGEO
            Cobol.move("Please enter an account number.   ", f290_MESSAGEO, CS);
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

    /** VALIDATE-DATA. */
    private int p12() {

        return 13;
    }

    /** VD010. */
    private int p13() {
        // IF ACTYPEI NOT = 'CURRENT ' AND ACTYPEI NOT = 'SAVING ' AND ACTYPEI NOT = 'LOAN ' AND ACTYPEI NOT = 'MORTGAGE' AND ACTYPEI NOT = 'ISA '
        if (((((!(Cobol.compare(f58_ACTYPEI, "CURRENT ", CS) == 0) && !(Cobol.compare(f58_ACTYPEI, "SAVING  ", CS) == 0)) && !(Cobol.compare(f58_ACTYPEI, "LOAN    ", CS) == 0)) && !(Cobol.compare(f58_ACTYPEI, "MORTGAGE", CS) == 0)) && !(Cobol.compare(f58_ACTYPEI, "ISA     ", CS) == 0))) {
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f290_MESSAGEO, CS);
            // STRING 'Account Type must be CURRENT, SAVING, LOAN, ' 'MORTGAGE or ISA' DELIMITED BY SIZE, '. Then press PF5.' DELIMITED BY SIZE INTO MESSAGEO
            Cobol.string(f290_MESSAGEO, null, CS, Cobol.StringPart.size("Account Type must be CURRENT, SAVING, LOAN, ", CS), Cobol.StringPart.size("MORTGAGE or ISA", CS), Cobol.StringPart.size(". Then press PF5.", CS));
            // MOVE -1 to ACTYPEL
            Cobol.move(DM1, f53_ACTYPEL, CS);
            // MOVE 'N' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "N";
        }
        // IF INTRTL = ZERO
        if (Cobol.num(f59_INTRTL, CS).compareTo(BigDecimal.ZERO) == 0) {
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f290_MESSAGEO, CS);
            // STRING 'Please supply a numeric interest rate ' 'then press PF5.' DELIMITED BY SIZE INTO MESSAGEO
            Cobol.string(f290_MESSAGEO, null, CS, Cobol.StringPart.size("Please supply a numeric interest rate ", CS), Cobol.StringPart.size("then press PF5.", CS));
            // MOVE 'N' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "N";
            // MOVE -1 TO INTRTL
            Cobol.move(DM1, f59_INTRTL, CS);
            // GO TO VD999
            if (true) return GOTO | 14;
        }
        // IF INTRTI(1:INTRTL) IS NOT NUMERIC
        if (!(Cobol.isNumeric(f64_INTRTI.ref(1, Integer.valueOf(Cobol.num(f59_INTRTL, CS).intValue())), CS))) {
            // MOVE ZERO TO WS-NUM-COUNT-TOTAL
            Cobol.moveFigurative(Figurative.ZEROS, f391_WS_NUM_COUNT_TOTAL, CS);
            // INSPECT INTRTI(1:INTRTL) TALLYING WS-NUM-COUNT-TOTAL for ALL '0' WS-NUM-COUNT-TOTAL for ALL '1' WS-NUM-COUNT-TOTAL for ALL '2' WS-NUM-COUNT-TOTAL for 
            Cobol.inspect(f64_INTRTI.ref(1, Integer.valueOf(Cobol.num(f59_INTRTL, CS).intValue())), CS, Cobol.Clause.tally(f391_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "0", CS), Cobol.Clause.tally(f391_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "1", CS), Cobol.Clause.tally(f391_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "2", CS), Cobol.Clause.tally(f391_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "3", CS), Cobol.Clause.tally(f391_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "4", CS), Cobol.Clause.tally(f391_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "5", CS), Cobol.Clause.tally(f391_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "6", CS), Cobol.Clause.tally(f391_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "7", CS), Cobol.Clause.tally(f391_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "8", CS), Cobol.Clause.tally(f391_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "9", CS), Cobol.Clause.tally(f391_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, ".", CS), Cobol.Clause.tally(f391_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "-", CS), Cobol.Clause.tally(f391_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "+", CS), Cobol.Clause.tally(f391_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, " ", CS));
            // IF WS-NUM-COUNT-TOTAL < INTRTL
            if (Cobol.num(f391_WS_NUM_COUNT_TOTAL, CS).compareTo(Cobol.num(f59_INTRTL, CS)) < 0) {
                // MOVE SPACES TO MESSAGEO
                Cobol.moveFigurative(Figurative.SPACES, f290_MESSAGEO, CS);
                // STRING 'Please supply a numeric interest rate' DELIMITED BY SIZE, INTO MESSAGEO
                Cobol.string(f290_MESSAGEO, null, CS, Cobol.StringPart.size("Please supply a numeric interest rate", CS));
                // MOVE 'N' TO VALID-DATA-SW
                f13_VALID_DATA_SW = "N";
                // MOVE -1 TO INTRTL
                Cobol.move(DM1, f59_INTRTL, CS);
                // GO TO VD999
                if (true) return GOTO | 14;
            }
            // MOVE ZERO TO WS-NUM-COUNT-POINT
            Cobol.moveFigurative(Figurative.ZEROS, f390_WS_NUM_COUNT_POINT, CS);
            // INSPECT INTRTI(1:INTRTL) TALLYING WS-NUM-COUNT-POINT FOR ALL '.'
            Cobol.inspect(f64_INTRTI.ref(1, Integer.valueOf(Cobol.num(f59_INTRTL, CS).intValue())), CS, Cobol.Clause.tally(f390_WS_NUM_COUNT_POINT, Cobol.Mode.ALL, ".", CS));
            // IF WS-NUM-COUNT-POINT > 1
            if (Cobol.num(f390_WS_NUM_COUNT_POINT, CS).compareTo(D1) > 0) {
                // STRING 'Use one decimal point for interest rate ' DELIMITED BY SIZE, 'only' DELIMITED BY SIZE, INTO MESSAGEO
                Cobol.string(f290_MESSAGEO, null, CS, Cobol.StringPart.size("Use one decimal point for interest rate ", CS), Cobol.StringPart.size("only", CS));
                // MOVE 'N' TO VALID-DATA-SW
                f13_VALID_DATA_SW = "N";
                // MOVE -1 TO INTRTL
                Cobol.move(DM1, f59_INTRTL, CS);
                // GO TO VD999
                if (true) return GOTO | 14;
            }
            // IF WS-NUM-COUNT-POINT = 1
            if (Cobol.num(f390_WS_NUM_COUNT_POINT, CS).compareTo(D1) == 0) {
                // MOVE ZERO TO WS-NUM-COUNT-TOTAL
                Cobol.moveFigurative(Figurative.ZEROS, f391_WS_NUM_COUNT_TOTAL, CS);
                // INSPECT INTRTI(1:INTRTL) TALLYING WS-NUM-COUNT-TOTAL FOR CHARACTERS AFTER '.'
                Cobol.inspect(f64_INTRTI.ref(1, Integer.valueOf(Cobol.num(f59_INTRTL, CS).intValue())), CS, Cobol.Clause.tally(f391_WS_NUM_COUNT_TOTAL, Cobol.Mode.CHARACTERS, null, CS).after(".", CS));
                // IF WS-NUM-COUNT-TOTAL > 2
                if (Cobol.num(f391_WS_NUM_COUNT_TOTAL, CS).compareTo(D2) > 0) {
                    // MOVE ZERO TO WS-NUM-COUNT-TOTAL WS-NUM-COUNT-POINT
                    Cobol.moveFigurative(Figurative.ZEROS, f391_WS_NUM_COUNT_TOTAL, CS);
                    Cobol.moveFigurative(Figurative.ZEROS, f390_WS_NUM_COUNT_POINT, CS);
                    // INSPECT INTRTI(1:INTRTL) TALLYING WS-NUM-COUNT-POINT FOR CHARACTERS BEFORE '.'
                    Cobol.inspect(f64_INTRTI.ref(1, Integer.valueOf(Cobol.num(f59_INTRTL, CS).intValue())), CS, Cobol.Clause.tally(f390_WS_NUM_COUNT_POINT, Cobol.Mode.CHARACTERS, null, CS).before(".", CS));
                    // ADD 2 TO WS-NUM-COUNT-POINT GIVING WS-NUM-COUNT-POINT
                    BigDecimal v15 = D2.add(Cobol.num(f390_WS_NUM_COUNT_POINT, CS));
                    Cobol.store(f390_WS_NUM_COUNT_POINT, v15, false, CS);
                    // INSPECT INTRTI(WS-NUM-COUNT-POINT:INTRTL) TALLYING WS-NUM-COUNT-TOTAL for ALL '0' WS-NUM-COUNT-TOTAL for ALL '1' WS-NUM-COUNT-TOTAL for ALL '2' WS-NUM
                    Cobol.inspect(f64_INTRTI.ref(Cobol.num(f390_WS_NUM_COUNT_POINT, CS).intValue(), Integer.valueOf(Cobol.num(f59_INTRTL, CS).intValue())), CS, Cobol.Clause.tally(f391_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "0", CS), Cobol.Clause.tally(f391_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "1", CS), Cobol.Clause.tally(f391_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "2", CS), Cobol.Clause.tally(f391_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "3", CS), Cobol.Clause.tally(f391_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "4", CS), Cobol.Clause.tally(f391_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "5", CS), Cobol.Clause.tally(f391_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "6", CS), Cobol.Clause.tally(f391_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "7", CS), Cobol.Clause.tally(f391_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "8", CS), Cobol.Clause.tally(f391_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "9", CS), Cobol.Clause.tally(f391_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "-", CS), Cobol.Clause.tally(f391_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "+", CS).after(".", CS));
                    // IF WS-NUM-COUNT-TOTAL > 2
                    if (Cobol.num(f391_WS_NUM_COUNT_TOTAL, CS).compareTo(D2) > 0) {
                        // MOVE SPACES TO MESSAGEO
                        Cobol.moveFigurative(Figurative.SPACES, f290_MESSAGEO, CS);
                        // STRING 'Only up to two decimal places ' DELIMITED BY SIZE, 'are supported' DELIMITED BY SIZE, INTO MESSAGEO
                        Cobol.string(f290_MESSAGEO, null, CS, Cobol.StringPart.size("Only up to two decimal places ", CS), Cobol.StringPart.size("are supported", CS));
                        // MOVE 'N' TO VALID-DATA-SW
                        f13_VALID_DATA_SW = "N";
                        // MOVE -1 TO INTRTL
                        Cobol.move(DM1, f59_INTRTL, CS);
                        // GO TO VD999
                        if (true) return GOTO | 14;
                    }
                }
            }
        }
        // COMPUTE INTRTI-COMP-1 = FUNCTION NUMVAL(INTRTI)
        BigDecimal v16 = Hfp.numval(Cobol.text(f64_INTRTI, CS), false);
        Cobol.store(f388_INTRTI_COMP_1, v16, false, CS);
        // IF INTRTI-COMP-1 < 0
        if (Cobol.num(f388_INTRTI_COMP_1, CS).compareTo(Hfp.of(D0)) < 0) {
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f290_MESSAGEO, CS);
            // STRING 'Please supply a zero or positive interest rate' DELIMITED BY SIZE, INTO MESSAGEO
            Cobol.string(f290_MESSAGEO, null, CS, Cobol.StringPart.size("Please supply a zero or positive interest rate", CS));
            // MOVE 'N' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "N";
            // MOVE -1 TO INTRTL
            Cobol.move(DM1, f59_INTRTL, CS);
            // GO TO VD999
            if (true) return GOTO | 14;
        }
        // IF INTRTI-COMP-1 > 9999.99
        if (Cobol.num(f388_INTRTI_COMP_1, CS).compareTo(Hfp.of(D9999_99)) > 0) {
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f290_MESSAGEO, CS);
            // STRING 'Please supply an interest rate less than ' DELIMITED BY SIZE, '9999.99%' DELIMITED BY SIZE INTO MESSAGEO
            Cobol.string(f290_MESSAGEO, null, CS, Cobol.StringPart.size("Please supply an interest rate less than ", CS), Cobol.StringPart.size("9999.99%", CS));
            // MOVE 'N' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "N";
            // MOVE -1 TO INTRTL
            Cobol.move(DM1, f59_INTRTL, CS);
            // GO TO VD999
            if (true) return GOTO | 14;
        }
        // IF (ACTYPEI = 'LOAN ' AND INTRTI = '0000.00') OR (ACTYPEI = 'MORTGAGE' AND INTRTI = '0000.00')
        if (((Cobol.compare(f58_ACTYPEI, "LOAN    ", CS) == 0 && Cobol.compare(f64_INTRTI, "0000.00", CS) == 0) || (Cobol.compare(f58_ACTYPEI, "MORTGAGE", CS) == 0 && Cobol.compare(f64_INTRTI, "0000.00", CS) == 0))) {
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f290_MESSAGEO, CS);
            // STRING 'Interest rate cannot be 0 with this account type.' ' Correct and press PF5.' delimited by size into MESSAGEO
            Cobol.string(f290_MESSAGEO, null, CS, Cobol.StringPart.size("Interest rate cannot be 0 with this account type.", CS), Cobol.StringPart.size(" Correct and press PF5.", CS));
            // MOVE 'N' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "N";
            // MOVE -1 TO INTRTL
            Cobol.move(DM1, f59_INTRTL, CS);
            // GO TO VD999
            if (true) return GOTO | 14;
        }
        // IF(OVERDRL = ZERO OR OVERDRI(1:OVERDRL) IS NOT NUMERIC)
        if ((Cobol.num(f83_OVERDRL, CS).compareTo(BigDecimal.ZERO) == 0 || !(Cobol.isNumeric(f88_OVERDRI.ref(1, Integer.valueOf(Cobol.num(f83_OVERDRL, CS).intValue())), CS)))) {
            // MOVE 'Overdraft must be numeric. Correct and press PF5.' TO MESSAGEO
            Cobol.move("Overdraft must be numeric. Correct and press PF5.", f290_MESSAGEO, CS);
            // MOVE 'N' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "N";
            // MOVE -1 TO OVERDRL
            Cobol.move(DM1, f83_OVERDRL, CS);
            // GO TO VD999
            if (true) return GOTO | 14;
        }
        // IF LSTMTDDI NOT NUMERIC OR LSTMTMMI NOT NUMERIC OR LSTMTYYI NOT NUMERIC
        if (((!(Cobol.isNumeric(f94_LSTMTDDI, CS)) || !(Cobol.isNumeric(f100_LSTMTMMI, CS))) || !(Cobol.isNumeric(f106_LSTMTYYI, CS)))) {
            // MOVE 'Last statement date must be numeric ' TO MESSAGEO
            Cobol.move("Last statement date must be numeric      ", f290_MESSAGEO, CS);
            // MOVE 'N' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "N";
            // GO TO VD999
            if (true) return GOTO | 14;
        }
        // IF NSTMTDDI NOT NUMERIC OR NSTMTMMI NOT NUMERIC OR NSTMTYYI NOT NUMERIC
        if (((!(Cobol.isNumeric(f112_NSTMTDDI, CS)) || !(Cobol.isNumeric(f118_NSTMTMMI, CS))) || !(Cobol.isNumeric(f124_NSTMTYYI, CS)))) {
            // MOVE 'Next statement date must be numeric ' TO MESSAGEO
            Cobol.move("Next statement date must be numeric      ", f290_MESSAGEO, CS);
            // MOVE 'N' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "N";
            // GO TO VD999
            if (true) return GOTO | 14;
        }
        // MOVE LSTMTDDI TO WS-LSTMTDDI
        Cobol.move(f94_LSTMTDDI, f348_WS_LSTMTDDI, CS);
        // MOVE LSTMTMMI TO WS-LSTMTMMI
        Cobol.move(f100_LSTMTMMI, f349_WS_LSTMTMMI, CS);
        // MOVE LSTMTYYI TO WS-LSTMTYYI
        Cobol.move(f106_LSTMTYYI, f350_WS_LSTMTYYI, CS);
        // IF WS-LSTMTDDI > 31 OR WS-LSTMTDDI = 0 OR WS-LSTMTMMI > 12 OR WS-LSTMTMMI = 0
        if ((((Cobol.cmpNum(f348_WS_LSTMTDDI, CS).compareTo(D31) > 0 || Cobol.cmpNum(f348_WS_LSTMTDDI, CS).compareTo(D0) == 0) || Cobol.cmpNum(f349_WS_LSTMTMMI, CS).compareTo(D12) > 0) || Cobol.cmpNum(f349_WS_LSTMTMMI, CS).compareTo(D0) == 0)) {
            // MOVE 'Incorrect date for LAST STATEMENT. ' TO MESSAGEO
            Cobol.move("Incorrect date for LAST STATEMENT.      ", f290_MESSAGEO, CS);
            // MOVE 'N' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "N";
        }
        // IF (WS-LSTMTDDI = 31 AND WS-LSTMTMMI = 9) OR (WS-LSTMTDDI = 31 AND WS-LSTMTMMI = 4) OR (WS-LSTMTDDI = 31 AND WS-LSTMTMMI = 6) OR (WS-LSTMTDDI = 31 AND
        if ((((((Cobol.cmpNum(f348_WS_LSTMTDDI, CS).compareTo(D31) == 0 && Cobol.cmpNum(f349_WS_LSTMTMMI, CS).compareTo(D9) == 0) || (Cobol.cmpNum(f348_WS_LSTMTDDI, CS).compareTo(D31) == 0 && Cobol.cmpNum(f349_WS_LSTMTMMI, CS).compareTo(D4) == 0)) || (Cobol.cmpNum(f348_WS_LSTMTDDI, CS).compareTo(D31) == 0 && Cobol.cmpNum(f349_WS_LSTMTMMI, CS).compareTo(D6) == 0)) || (Cobol.cmpNum(f348_WS_LSTMTDDI, CS).compareTo(D31) == 0 && Cobol.cmpNum(f349_WS_LSTMTMMI, CS).compareTo(D11) == 0)) || (Cobol.cmpNum(f348_WS_LSTMTDDI, CS).compareTo(D29) > 0 && Cobol.cmpNum(f349_WS_LSTMTMMI, CS).compareTo(D2) == 0))) {
            // MOVE 'Incorrect date for LAST STATEMENT. ' TO MESSAGEO
            Cobol.move("Incorrect date for LAST STATEMENT.      ", f290_MESSAGEO, CS);
            // MOVE 'N' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "N";
        }
        // MOVE NSTMTDDI TO WS-NSTMTDDI
        Cobol.move(f112_NSTMTDDI, f351_WS_NSTMTDDI, CS);
        // MOVE NSTMTMMI TO WS-NSTMTMMI
        Cobol.move(f118_NSTMTMMI, f352_WS_NSTMTMMI, CS);
        // MOVE NSTMTYYI TO WS-NSTMTYYI
        Cobol.move(f124_NSTMTYYI, f353_WS_NSTMTYYI, CS);
        // IF (WS-NSTMTDDI = 31 AND WS-NSTMTMMI = 9) OR (WS-NSTMTDDI = 31 AND WS-NSTMTMMI = 4) OR (WS-NSTMTDDI = 31 AND WS-NSTMTMMI = 6) OR (WS-NSTMTDDI = 31 AND
        if ((((((Cobol.cmpNum(f351_WS_NSTMTDDI, CS).compareTo(D31) == 0 && Cobol.cmpNum(f352_WS_NSTMTMMI, CS).compareTo(D9) == 0) || (Cobol.cmpNum(f351_WS_NSTMTDDI, CS).compareTo(D31) == 0 && Cobol.cmpNum(f352_WS_NSTMTMMI, CS).compareTo(D4) == 0)) || (Cobol.cmpNum(f351_WS_NSTMTDDI, CS).compareTo(D31) == 0 && Cobol.cmpNum(f352_WS_NSTMTMMI, CS).compareTo(D6) == 0)) || (Cobol.cmpNum(f351_WS_NSTMTDDI, CS).compareTo(D31) == 0 && Cobol.cmpNum(f352_WS_NSTMTMMI, CS).compareTo(D11) == 0)) || (Cobol.cmpNum(f351_WS_NSTMTDDI, CS).compareTo(D29) > 0 && Cobol.cmpNum(f352_WS_NSTMTMMI, CS).compareTo(D2) == 0))) {
            // MOVE 'Incorrect date for NEXT STATEMENT. ' TO MESSAGEO
            Cobol.move("Incorrect date for NEXT STATEMENT.      ", f290_MESSAGEO, CS);
            // MOVE 'N' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "N";
        }
        // IF (WS-NSTMTDDI = 31 AND WS-NSTMTMMI = 9) OR (WS-NSTMTDDI = 31 AND WS-NSTMTMMI = 4) OR (WS-NSTMTDDI = 31 AND WS-NSTMTMMI = 6) OR (WS-NSTMTDDI = 31 AND
        if ((((((Cobol.cmpNum(f351_WS_NSTMTDDI, CS).compareTo(D31) == 0 && Cobol.cmpNum(f352_WS_NSTMTMMI, CS).compareTo(D9) == 0) || (Cobol.cmpNum(f351_WS_NSTMTDDI, CS).compareTo(D31) == 0 && Cobol.cmpNum(f352_WS_NSTMTMMI, CS).compareTo(D4) == 0)) || (Cobol.cmpNum(f351_WS_NSTMTDDI, CS).compareTo(D31) == 0 && Cobol.cmpNum(f352_WS_NSTMTMMI, CS).compareTo(D6) == 0)) || (Cobol.cmpNum(f351_WS_NSTMTDDI, CS).compareTo(D31) == 0 && Cobol.cmpNum(f352_WS_NSTMTMMI, CS).compareTo(D11) == 0)) || (Cobol.cmpNum(f351_WS_NSTMTDDI, CS).compareTo(D29) > 0 && Cobol.cmpNum(f352_WS_NSTMTMMI, CS).compareTo(D2) == 0))) {
            // MOVE 'Incorrect date for NEXT STATEMENT. ' TO MESSAGEO
            Cobol.move("Incorrect date for NEXT STATEMENT.      ", f290_MESSAGEO, CS);
            // MOVE 'N' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "N";
        }
        return 14;
    }

    /** VD999. */
    private int p14() {
        // EXIT
        return 15;
    }

    /** INQ-ACC-DATA. */
    private int p15() {

        return 16;
    }

    /** IAD010. */
    private int p16() {
        // INITIALIZE DFHCOMMAREA
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f429_DFHCOMMAREA.storage(), f429_DFHCOMMAREA.offset() + 0, 4, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f429_DFHCOMMAREA.storage(), f429_DFHCOMMAREA.offset() + 4, 10, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f429_DFHCOMMAREA.storage(), f429_DFHCOMMAREA.offset() + 14, 6, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f429_DFHCOMMAREA.storage(), f429_DFHCOMMAREA.offset() + 20, 8, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f429_DFHCOMMAREA.storage(), f429_DFHCOMMAREA.offset() + 28, 8, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f429_DFHCOMMAREA.storage(), f429_DFHCOMMAREA.offset() + 36, 6, 2, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f429_DFHCOMMAREA.storage(), f429_DFHCOMMAREA.offset() + 42, 8, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f429_DFHCOMMAREA.storage(), f429_DFHCOMMAREA.offset() + 50, 8, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f429_DFHCOMMAREA.storage(), f429_DFHCOMMAREA.offset() + 58, 8, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f429_DFHCOMMAREA.storage(), f429_DFHCOMMAREA.offset() + 66, 8, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f429_DFHCOMMAREA.storage(), f429_DFHCOMMAREA.offset() + 74, 12, 2, true, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f429_DFHCOMMAREA.storage(), f429_DFHCOMMAREA.offset() + 86, 12, 2, true, false, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f429_DFHCOMMAREA.storage(), f429_DFHCOMMAREA.offset() + 98, 1, false), CS);
        Cobol.moveFigurative(Figurative.LOW_VALUES, Field.group(f429_DFHCOMMAREA.storage(), f429_DFHCOMMAREA.offset() + 99, 8), CS);
        // MOVE ACCNOI TO COMM-ACCNO
        Cobol.move(f34_ACCNOI, f433_COMM_ACCNO, CS);
        // SET COMM-PCB1-POINTER TO NULL
        Cobol.moveFigurative(Figurative.LOW_VALUES, f443_COMM_PCB1_POINTER, CS);
        // EXEC CICS LINK PROGRAM('INQACC') COMMAREA(DFHCOMMAREA) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) SYNCONRETURN END-EXEC
        Storage cw19 = Cobol.commarea(f429_DFHCOMMAREA, 107);
        InqaccDfhcommarea ca18 = out_InqaccDfhcommarea(Cobol.commarea(f429_DFHCOMMAREA, 107), 0);
        String lr17 = task.link("INQACC".strip(), ca18, 107, cw19.bytes);
        if ("NORMAL".equals(lr17)) {
            if (!task.linkAreaBack()) { in_InqaccDfhcommarea(ca18, cw19, 0); }
            Cobol.commareaBack(cw19, f429_DFHCOMMAREA);
        }
        String exit20 = task.abendExit();
        if (exit20 != null) return GOTO | paragraph(exit20);
        if (task.ended()) throw abended();
        Cobol.store(f473_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr17)), false, CS);
        Cobol.store(f474_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
        f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(DetCics.resp(lr17)), 8, true, false, CS);
        f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(task.transferResp2()), 8, true, false, CS);
        // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
        if (!(f2_WS_CICS_RESP == 0L)) {
            // INITIALIZE ABNDINFO-REC
            Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 12, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 20, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 24, 10, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 34, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 42, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 46, 8, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 81, 600, false), CS);
            // MOVE EIBRESP TO ABND-RESPCODE
            Cobol.move(f473_EIBRESP, f425_ABND_RESPCODE, CS);
            // MOVE EIBRESP2 TO ABND-RESP2CODE
            Cobol.move(f474_EIBRESP2, f426_ABND_RESP2CODE, CS);
            // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
            DetCics.putText(f419_ABND_APPLID, task.assignApplid(), CS);
            // MOVE EIBTASKN TO ABND-TASKNO-KEY
            Cobol.move(f448_EIBTASKN, f418_ABND_TASKNO_KEY, CS);
            // MOVE EIBTRNID TO ABND-TRANID
            Cobol.move(f447_EIBTRNID, f420_ABND_TRANID, CS);
            // PERFORM POPULATE-TIME-DATE
            perform(30, 32);
            // MOVE WS-ORIG-DATE TO ABND-DATE
            Cobol.move(f395_WS_ORIG_DATE, f421_ABND_DATE, CS);
            // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
            Cobol.string(f422_ABND_TIME, null, CS, Cobol.StringPart.size(f411_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f412_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f412_WS_TIME_NOW_GRP_MM));
            // MOVE WS-U-TIME TO ABND-UTIME-KEY
            Cobol.move(f394_WS_U_TIME, f417_ABND_UTIME_KEY, CS);
            // MOVE 'HBNK' TO ABND-CODE
            Cobol.move("HBNK", f423_ABND_CODE, CS);
            // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
            DetCics.putText(f424_ABND_PROGRAM, "BNK1UAC ", CS);
            // MOVE ZEROS TO ABND-SQLCODE
            Cobol.moveFigurative(Figurative.ZEROS, f427_ABND_SQLCODE, CS);
            // STRING 'IAD010 - LINK INQACC FAIL.' DELIMITED BY SIZE, ' EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY SIZE, AB
            Cobol.string(f428_ABND_FREEFORM, null, CS, Cobol.StringPart.size("IAD010  - LINK INQACC FAIL.", CS), Cobol.StringPart.size(" EIBRESP=", CS), Cobol.StringPart.size(f425_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f426_ABND_RESP2CODE));
            // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
            Storage cw23 = Cobol.commarea(f415_ABNDINFO_REC, 681);
            AbndprocDfhcommarea ca22 = out_AbndprocDfhcommarea(Cobol.commarea(f415_ABNDINFO_REC, 681), 0);
            String lr21 = task.link(f414_WS_ABEND_PGM.strip(), ca22, 681, cw23.bytes);
            if ("NORMAL".equals(lr21)) {
                if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca22, cw23, 0); }
                Cobol.commareaBack(cw23, f415_ABNDINFO_REC);
            }
            String exit24 = task.abendExit();
            if (exit24 != null) return GOTO | paragraph(exit24);
            if (task.ended()) throw abended();
            Cobol.store(f473_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr21)), false, CS);
            Cobol.store(f474_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
            if (DetCics.resp(lr21) != 0) {
                int to = condition(DetCics.condition(DetCics.resp(lr21)));
                if (to >= 0) return GOTO | to;
            }
            // INITIALIZE WS-FAIL-INFO
            pack_f4_WS_FAIL_INFO();
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 9, 70, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 85, 10, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 102, 10, 0, false, false, false), CS);
            unpack_f4_WS_FAIL_INFO();
            // MOVE 'BNK1UAC - IAD010 - LINK INQACC FAIL ' TO WS-CICS-FAIL-MSG
            f6_WS_CICS_FAIL_MSG = "BNK1UAC - IAD010 - LINK INQACC  FAIL                                  ";
            // MOVE WS-CICS-RESP TO WS-CICS-RESP-DISP
            Cobol.move(BigDecimal.valueOf(f2_WS_CICS_RESP), f8_WS_CICS_RESP_DISP, CS);
            // MOVE WS-CICS-RESP2 TO WS-CICS-RESP2-DISP
            Cobol.move(BigDecimal.valueOf(f3_WS_CICS_RESP2), f10_WS_CICS_RESP2_DISP, CS);
            // PERFORM ABEND-THIS-TASK
            perform(27, 29);
        }
        // IF COMM-ACC-TYPE = SPACES AND COMM-LAST-STMT-DT = ZERO
        if ((Cobol.compareFigurative(f434_COMM_ACC_TYPE, Figurative.SPACES, CS) == 0 && Cobol.cmpNum(f438_COMM_LAST_STMT_DT, CS).compareTo(BigDecimal.ZERO) == 0)) {
            // MOVE 'N' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "N";
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f290_MESSAGEO, CS);
            // MOVE 'This account number could not be found' TO MESSAGEO
            Cobol.move("This account number could not be found", f290_MESSAGEO, CS);
            // MOVE -1 TO ACCNOL
            Cobol.move(DM1, f29_ACCNOL, CS);
        } else {
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f290_MESSAGEO, CS);
            // MOVE 'Please amend fields and hit <pf5> to apply changes' TO MESSAGEO
            Cobol.move("Please amend fields and hit <pf5> to apply changes", f290_MESSAGEO, CS);
            // MOVE COMM-ACCNO TO ACCNO2O
            Cobol.move(f433_COMM_ACCNO, f185_ACCNO2O, CS);
            // MOVE COMM-CUSTNO TO CUSTNOO
            Cobol.move(f431_COMM_CUSTNO, f171_CUSTNOO, CS);
            // MOVE COMM-SCODE TO SORTCO
            Cobol.move(f432_COMM_SCODE, f178_SORTCO, CS);
            // MOVE COMM-ACC-TYPE TO ACTYPEO
            Cobol.move(f434_COMM_ACC_TYPE, f192_ACTYPEO, CS);
            // MOVE COMM-INT-RATE TO INTRT-PIC9
            Cobol.move(f435_COMM_INT_RATE, f389_INTRT_PIC9, CS);
            // MOVE INTRT-PIC9 TO INTRTO
            Cobol.move(f389_INTRT_PIC9, f199_INTRTO, CS);
            // MOVE COMM-OPENED TO WS-DATE-SPLIT
            Cobol.move(f436_COMM_OPENED, f354_WS_DATE_SPLIT, CS);
            // MOVE WS-DATE-SPLIT-DD TO OPENDDO
            Cobol.move(f355_WS_DATE_SPLIT_DD, f206_OPENDDO, CS);
            // MOVE WS-DATE-SPLIT-MM TO OPENMMO
            Cobol.move(f356_WS_DATE_SPLIT_MM, f213_OPENMMO, CS);
            // MOVE WS-DATE-SPLIT-YY TO OPENYYO
            Cobol.move(f357_WS_DATE_SPLIT_YY, f220_OPENYYO, CS);
            // MOVE COMM-LAST-STMT-DT TO WS-DATE-SPLIT
            Cobol.move(f438_COMM_LAST_STMT_DT, f354_WS_DATE_SPLIT, CS);
            // MOVE WS-DATE-SPLIT-DD TO LSTMTDDO
            Cobol.move(f355_WS_DATE_SPLIT_DD, f234_LSTMTDDO, CS);
            // MOVE WS-DATE-SPLIT-MM TO LSTMTMMO
            Cobol.move(f356_WS_DATE_SPLIT_MM, f241_LSTMTMMO, CS);
            // MOVE WS-DATE-SPLIT-YY TO LSTMTYYO
            Cobol.move(f357_WS_DATE_SPLIT_YY, f248_LSTMTYYO, CS);
            // MOVE COMM-NEXT-STMT-DT TO WS-DATE-SPLIT
            Cobol.move(f439_COMM_NEXT_STMT_DT, f354_WS_DATE_SPLIT, CS);
            // MOVE WS-DATE-SPLIT-DD TO NSTMTDDO
            Cobol.move(f355_WS_DATE_SPLIT_DD, f255_NSTMTDDO, CS);
            // MOVE WS-DATE-SPLIT-MM TO NSTMTMMO
            Cobol.move(f356_WS_DATE_SPLIT_MM, f262_NSTMTMMO, CS);
            // MOVE WS-DATE-SPLIT-YY TO NSTMTYYO
            Cobol.move(f357_WS_DATE_SPLIT_YY, f269_NSTMTYYO, CS);
            // MOVE COMM-OVERDRAFT TO OVERDRO
            Cobol.move(f437_COMM_OVERDRAFT, f227_OVERDRO, CS);
            // MOVE COMM-AVAIL-BAL TO AVAILABLE-BALANCE-DISPLAY
            Cobol.move(f440_COMM_AVAIL_BAL, f392_AVAILABLE_BALANCE_DISPLAY, CS);
            // MOVE COMM-ACTUAL-BAL TO ACTUAL-BALANCE-DISPLAY
            Cobol.move(f441_COMM_ACTUAL_BAL, f393_ACTUAL_BALANCE_DISPLAY, CS);
            // MOVE AVAILABLE-BALANCE-DISPLAY TO AVBALO
            Cobol.move(f392_AVAILABLE_BALANCE_DISPLAY, f276_AVBALO, CS);
            // MOVE ACTUAL-BALANCE-DISPLAY TO ACTBALO
            Cobol.move(f393_ACTUAL_BALANCE_DISPLAY, f283_ACTBALO, CS);
            // MOVE -1 TO ACCNOL
            Cobol.move(DM1, f29_ACCNOL, CS);
        }
        return 17;
    }

    /** IAD999. */
    private int p17() {
        // EXIT
        return 18;
    }

    /** UPD-ACC-DATA. */
    private int p18() {

        return 19;
    }

    /** UAD010. */
    private int p19() {
        // INITIALIZE DFHCOMMAREA
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f429_DFHCOMMAREA.storage(), f429_DFHCOMMAREA.offset() + 0, 4, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f429_DFHCOMMAREA.storage(), f429_DFHCOMMAREA.offset() + 4, 10, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f429_DFHCOMMAREA.storage(), f429_DFHCOMMAREA.offset() + 14, 6, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f429_DFHCOMMAREA.storage(), f429_DFHCOMMAREA.offset() + 20, 8, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f429_DFHCOMMAREA.storage(), f429_DFHCOMMAREA.offset() + 28, 8, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f429_DFHCOMMAREA.storage(), f429_DFHCOMMAREA.offset() + 36, 6, 2, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f429_DFHCOMMAREA.storage(), f429_DFHCOMMAREA.offset() + 42, 8, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f429_DFHCOMMAREA.storage(), f429_DFHCOMMAREA.offset() + 50, 8, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f429_DFHCOMMAREA.storage(), f429_DFHCOMMAREA.offset() + 58, 8, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f429_DFHCOMMAREA.storage(), f429_DFHCOMMAREA.offset() + 66, 8, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f429_DFHCOMMAREA.storage(), f429_DFHCOMMAREA.offset() + 74, 12, 2, true, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f429_DFHCOMMAREA.storage(), f429_DFHCOMMAREA.offset() + 86, 12, 2, true, false, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f429_DFHCOMMAREA.storage(), f429_DFHCOMMAREA.offset() + 98, 1, false), CS);
        Cobol.moveFigurative(Figurative.LOW_VALUES, Field.group(f429_DFHCOMMAREA.storage(), f429_DFHCOMMAREA.offset() + 99, 8), CS);
        // MOVE ACCNOI TO COMM-ACCNO
        Cobol.move(f34_ACCNOI, f433_COMM_ACCNO, CS);
        // IF ACCNOI = 99999999
        if (Cobol.compare(f34_ACCNOI, "99999999", CS) == 0) {
            // MOVE ACCNO2I TO COMM-ACCNO
            Cobol.move(f52_ACCNO2I, f433_COMM_ACCNO, CS);
        }
        // MOVE CUSTNOI TO COMM-CUSTNO
        Cobol.move(f40_CUSTNOI, f431_COMM_CUSTNO, CS);
        // MOVE SORTCI TO COMM-SCODE
        Cobol.move(f46_SORTCI, f432_COMM_SCODE, CS);
        // MOVE ACTYPEI TO COMM-ACC-TYPE
        Cobol.move(f58_ACTYPEI, f434_COMM_ACC_TYPE, CS);
        // COMPUTE INTRTI-COMP-1 = FUNCTION NUMVAL(INTRTI)
        BigDecimal v25 = Hfp.numval(Cobol.text(f64_INTRTI, CS), false);
        Cobol.store(f388_INTRTI_COMP_1, v25, false, CS);
        // MOVE INTRTI-COMP-1 TO INT-RT-9
        Cobol.move(f388_INTRTI_COMP_1, f372_INT_RT_9, CS);
        // MOVE INT-RT-9 TO COMM-INT-RATE
        Cobol.move(f372_INT_RT_9, f435_COMM_INT_RATE, CS);
        // MOVE OPENDDI TO WS-DATE-SPLIT-DD
        Cobol.move(f70_OPENDDI, f355_WS_DATE_SPLIT_DD, CS);
        // MOVE OPENMMI TO WS-DATE-SPLIT-MM
        Cobol.move(f76_OPENMMI, f356_WS_DATE_SPLIT_MM, CS);
        // MOVE OPENYYI TO WS-DATE-SPLIT-YY
        Cobol.move(f82_OPENYYI, f357_WS_DATE_SPLIT_YY, CS);
        // MOVE WS-DATE-SPLIT TO COMM-OPENED
        Cobol.move(f354_WS_DATE_SPLIT, f436_COMM_OPENED, CS);
        // COMPUTE COMM-OVERDRAFT = FUNCTION NUMVAL(OVERDRI(1:OVERDRL))
        BigDecimal v26 = Hfp.numval(Cobol.text(f88_OVERDRI.ref(1, Integer.valueOf(Cobol.num(f83_OVERDRL, CS).intValue())), CS), false);
        Cobol.store(f437_COMM_OVERDRAFT, Hfp.fixedStore(v26, 0, false), false, CS);
        // MOVE LSTMTDDI TO WS-DATE-SPLIT-DD
        Cobol.move(f94_LSTMTDDI, f355_WS_DATE_SPLIT_DD, CS);
        // MOVE LSTMTMMI TO WS-DATE-SPLIT-MM
        Cobol.move(f100_LSTMTMMI, f356_WS_DATE_SPLIT_MM, CS);
        // MOVE LSTMTYYI TO WS-DATE-SPLIT-YY
        Cobol.move(f106_LSTMTYYI, f357_WS_DATE_SPLIT_YY, CS);
        // MOVE WS-DATE-SPLIT TO COMM-LAST-STMT-DT
        Cobol.move(f354_WS_DATE_SPLIT, f438_COMM_LAST_STMT_DT, CS);
        // MOVE NSTMTDDI TO WS-DATE-SPLIT-DD
        Cobol.move(f112_NSTMTDDI, f355_WS_DATE_SPLIT_DD, CS);
        // MOVE NSTMTMMI TO WS-DATE-SPLIT-MM
        Cobol.move(f118_NSTMTMMI, f356_WS_DATE_SPLIT_MM, CS);
        // MOVE NSTMTYYI TO WS-DATE-SPLIT-YY
        Cobol.move(f124_NSTMTYYI, f357_WS_DATE_SPLIT_YY, CS);
        // MOVE WS-DATE-SPLIT TO COMM-NEXT-STMT-DT
        Cobol.move(f354_WS_DATE_SPLIT, f439_COMM_NEXT_STMT_DT, CS);
        // MOVE 0 TO WS-CONVERTED-VAL1
        f365_WS_CONVERTED_VAL1 = Cobol.zoned(D0, 12, 2, true, false, CS);
        // MOVE 0 TO WS-CONVERTED-VAL2
        f366_WS_CONVERTED_VAL2 = Cobol.zoned(D0, 12, 2, true, false, CS);
        // MOVE 0 TO WS-CONVERTED-VAL3
        f367_WS_CONVERTED_VAL3 = Cobol.zoned(D0, 12, 2, true, false, CS);
        // MOVE 0 TO WS-CONVERTED-VAL4
        f368_WS_CONVERTED_VAL4 = Cobol.zoned(D0, 12, 2, true, false, CS);
        // MOVE AVBALI TO WS-CONVERT-PICX
        Cobol.move(f130_AVBALI, f359_WS_CONVERT_PICX, CS);
        // COMPUTE WS-CONVERTED-VAL1 = WS-CONVERT-REMAIN / 100
        BigDecimal v27 = Cobol.divide(Cobol.num(f364_WS_CONVERT_REMAIN, CS), DC_100);
        if (!Cobol.isNan(v27)) f365_WS_CONVERTED_VAL1 = Cobol.zoned(v27, 12, 2, true, false, CS);
        // COMPUTE WS-CONVERTED-VAL2 = WS-CONVERT-DEC
        BigDecimal v28 = Cobol.num(f362_WS_CONVERT_DEC, CS);
        f366_WS_CONVERTED_VAL2 = Cobol.zoned(v28, 12, 2, true, false, CS);
        // COMPUTE WS-CONVERTED-VAL3 = WS-CONVERTED-VAL1 + WS-CONVERTED-VAL2
        BigDecimal v29 = f365_WS_CONVERTED_VAL1.add(f366_WS_CONVERTED_VAL2);
        f367_WS_CONVERTED_VAL3 = Cobol.zoned(v29, 12, 2, true, false, CS);
        // IF WS-CONVERT-SIGN = '-'
        if (Cobol.compare(f361_WS_CONVERT_SIGN, "-", CS) == 0) {
            // COMPUTE WS-CONVERTED-VAL4 = 0 - WS-CONVERTED-VAL3
            BigDecimal v30 = D0.subtract(f367_WS_CONVERTED_VAL3);
            f368_WS_CONVERTED_VAL4 = Cobol.zoned(v30, 12, 2, true, false, CS);
        } else {
            // COMPUTE WS-CONVERTED-VAL4 = 0 + WS-CONVERTED-VAL3
            BigDecimal v31 = D0.add(f367_WS_CONVERTED_VAL3);
            f368_WS_CONVERTED_VAL4 = Cobol.zoned(v31, 12, 2, true, false, CS);
        }
        // MOVE WS-CONVERTED-VAL4 TO COMM-AVAIL-BAL
        Cobol.move(f368_WS_CONVERTED_VAL4, f440_COMM_AVAIL_BAL, CS);
        // MOVE ACTBALI TO WS-CONVERT-PICX
        Cobol.move(f136_ACTBALI, f359_WS_CONVERT_PICX, CS);
        // COMPUTE WS-CONVERTED-VAL1 = WS-CONVERT-REMAIN / 100
        BigDecimal v32 = Cobol.divide(Cobol.num(f364_WS_CONVERT_REMAIN, CS), DC_100);
        if (!Cobol.isNan(v32)) f365_WS_CONVERTED_VAL1 = Cobol.zoned(v32, 12, 2, true, false, CS);
        // COMPUTE WS-CONVERTED-VAL2 = WS-CONVERT-DEC
        BigDecimal v33 = Cobol.num(f362_WS_CONVERT_DEC, CS);
        f366_WS_CONVERTED_VAL2 = Cobol.zoned(v33, 12, 2, true, false, CS);
        // COMPUTE WS-CONVERTED-VAL3 = WS-CONVERTED-VAL1 + WS-CONVERTED-VAL2
        BigDecimal v34 = f365_WS_CONVERTED_VAL1.add(f366_WS_CONVERTED_VAL2);
        f367_WS_CONVERTED_VAL3 = Cobol.zoned(v34, 12, 2, true, false, CS);
        // IF WS-CONVERT-SIGN = '-'
        if (Cobol.compare(f361_WS_CONVERT_SIGN, "-", CS) == 0) {
            // COMPUTE WS-CONVERTED-VAL4 = 0 - WS-CONVERTED-VAL3
            BigDecimal v35 = D0.subtract(f367_WS_CONVERTED_VAL3);
            f368_WS_CONVERTED_VAL4 = Cobol.zoned(v35, 12, 2, true, false, CS);
        } else {
            // COMPUTE WS-CONVERTED-VAL4 = 0 + WS-CONVERTED-VAL3
            BigDecimal v36 = D0.add(f367_WS_CONVERTED_VAL3);
            f368_WS_CONVERTED_VAL4 = Cobol.zoned(v36, 12, 2, true, false, CS);
        }
        // MOVE WS-CONVERTED-VAL4 TO COMM-ACTUAL-BAL
        Cobol.move(f368_WS_CONVERTED_VAL4, f441_COMM_ACTUAL_BAL, CS);
        // MOVE ' ' TO COMM-SUCCESS
        Cobol.move(" ", f442_COMM_SUCCESS, CS);
        // EXEC CICS LINK PROGRAM('UPDACC') COMMAREA(DFHCOMMAREA) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) SYNCONRETURN END-EXEC
        Storage cw39 = Cobol.commarea(f429_DFHCOMMAREA, 99);
        UpdaccDfhcommarea ca38 = out_UpdaccDfhcommarea(Cobol.commarea(f429_DFHCOMMAREA, 99), 0);
        String lr37 = task.link("UPDACC".strip(), ca38, 107, cw39.bytes);
        if ("NORMAL".equals(lr37)) {
            if (!task.linkAreaBack()) { in_UpdaccDfhcommarea(ca38, cw39, 0); }
            Cobol.commareaBack(cw39, f429_DFHCOMMAREA);
        }
        String exit40 = task.abendExit();
        if (exit40 != null) return GOTO | paragraph(exit40);
        if (task.ended()) throw abended();
        Cobol.store(f473_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr37)), false, CS);
        Cobol.store(f474_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
        f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(DetCics.resp(lr37)), 8, true, false, CS);
        f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(task.transferResp2()), 8, true, false, CS);
        // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
        if (!(f2_WS_CICS_RESP == 0L)) {
            // INITIALIZE ABNDINFO-REC
            Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 12, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 20, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 24, 10, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 34, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 42, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 46, 8, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 81, 600, false), CS);
            // MOVE EIBRESP TO ABND-RESPCODE
            Cobol.move(f473_EIBRESP, f425_ABND_RESPCODE, CS);
            // MOVE EIBRESP2 TO ABND-RESP2CODE
            Cobol.move(f474_EIBRESP2, f426_ABND_RESP2CODE, CS);
            // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
            DetCics.putText(f419_ABND_APPLID, task.assignApplid(), CS);
            // MOVE EIBTASKN TO ABND-TASKNO-KEY
            Cobol.move(f448_EIBTASKN, f418_ABND_TASKNO_KEY, CS);
            // MOVE EIBTRNID TO ABND-TRANID
            Cobol.move(f447_EIBTRNID, f420_ABND_TRANID, CS);
            // PERFORM POPULATE-TIME-DATE
            perform(30, 32);
            // MOVE WS-ORIG-DATE TO ABND-DATE
            Cobol.move(f395_WS_ORIG_DATE, f421_ABND_DATE, CS);
            // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
            Cobol.string(f422_ABND_TIME, null, CS, Cobol.StringPart.size(f411_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f412_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f412_WS_TIME_NOW_GRP_MM));
            // MOVE WS-U-TIME TO ABND-UTIME-KEY
            Cobol.move(f394_WS_U_TIME, f417_ABND_UTIME_KEY, CS);
            // MOVE 'HBNK' TO ABND-CODE
            Cobol.move("HBNK", f423_ABND_CODE, CS);
            // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
            DetCics.putText(f424_ABND_PROGRAM, "BNK1UAC ", CS);
            // MOVE ZEROS TO ABND-SQLCODE
            Cobol.moveFigurative(Figurative.ZEROS, f427_ABND_SQLCODE, CS);
            // STRING 'UAD010 - LINK UPDACC FAIL.' DELIMITED BY SIZE, ' EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY SIZE, AB
            Cobol.string(f428_ABND_FREEFORM, null, CS, Cobol.StringPart.size("UAD010  - LINK UPDACC FAIL.", CS), Cobol.StringPart.size(" EIBRESP=", CS), Cobol.StringPart.size(f425_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f426_ABND_RESP2CODE));
            // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
            Storage cw43 = Cobol.commarea(f415_ABNDINFO_REC, 681);
            AbndprocDfhcommarea ca42 = out_AbndprocDfhcommarea(Cobol.commarea(f415_ABNDINFO_REC, 681), 0);
            String lr41 = task.link(f414_WS_ABEND_PGM.strip(), ca42, 681, cw43.bytes);
            if ("NORMAL".equals(lr41)) {
                if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca42, cw43, 0); }
                Cobol.commareaBack(cw43, f415_ABNDINFO_REC);
            }
            String exit44 = task.abendExit();
            if (exit44 != null) return GOTO | paragraph(exit44);
            if (task.ended()) throw abended();
            Cobol.store(f473_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr41)), false, CS);
            Cobol.store(f474_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
            if (DetCics.resp(lr41) != 0) {
                int to = condition(DetCics.condition(DetCics.resp(lr41)));
                if (to >= 0) return GOTO | to;
            }
            // INITIALIZE WS-FAIL-INFO
            pack_f4_WS_FAIL_INFO();
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 9, 70, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 85, 10, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 102, 10, 0, false, false, false), CS);
            unpack_f4_WS_FAIL_INFO();
            // MOVE 'BNK1UAC - UAD010 - LINK UPDACC FAIL ' TO WS-CICS-FAIL-MSG
            f6_WS_CICS_FAIL_MSG = "BNK1UAC - UAD010 - LINK UPDACC  FAIL                                  ";
            // MOVE WS-CICS-RESP TO WS-CICS-RESP-DISP
            Cobol.move(BigDecimal.valueOf(f2_WS_CICS_RESP), f8_WS_CICS_RESP_DISP, CS);
            // MOVE WS-CICS-RESP2 TO WS-CICS-RESP2-DISP
            Cobol.move(BigDecimal.valueOf(f3_WS_CICS_RESP2), f10_WS_CICS_RESP2_DISP, CS);
            // PERFORM ABEND-THIS-TASK
            perform(27, 29);
        }
        // IF COMM-SUCCESS = 'N'
        if (Cobol.compare(f442_COMM_SUCCESS, "N", CS) == 0) {
            // MOVE 'N' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "N";
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f290_MESSAGEO, CS);
            // MOVE 'Update unsuccessful, try again later. ' TO MESSAGEO
            Cobol.move("Update unsuccessful, try again later.    ", f290_MESSAGEO, CS);
        } else {
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f290_MESSAGEO, CS);
            // MOVE 'Account update successfully applied. ' TO MESSAGEO
            Cobol.move("Account update successfully applied.     ", f290_MESSAGEO, CS);
            // MOVE COMM-ACCNO TO ACCNO2O
            Cobol.move(f433_COMM_ACCNO, f185_ACCNO2O, CS);
            // MOVE COMM-CUSTNO TO CUSTNOO
            Cobol.move(f431_COMM_CUSTNO, f171_CUSTNOO, CS);
            // MOVE COMM-SCODE TO SORTCO
            Cobol.move(f432_COMM_SCODE, f178_SORTCO, CS);
            // MOVE COMM-ACC-TYPE TO ACTYPEO
            Cobol.move(f434_COMM_ACC_TYPE, f192_ACTYPEO, CS);
            // MOVE COMM-INT-RATE TO INTRT-PIC9
            Cobol.move(f435_COMM_INT_RATE, f389_INTRT_PIC9, CS);
            // MOVE INTRT-PIC9 TO INTRTO
            Cobol.move(f389_INTRT_PIC9, f199_INTRTO, CS);
            // MOVE COMM-OPENED TO WS-DATE-SPLIT
            Cobol.move(f436_COMM_OPENED, f354_WS_DATE_SPLIT, CS);
            // MOVE WS-DATE-SPLIT-DD TO OPENDDO
            Cobol.move(f355_WS_DATE_SPLIT_DD, f206_OPENDDO, CS);
            // MOVE WS-DATE-SPLIT-MM TO OPENMMO
            Cobol.move(f356_WS_DATE_SPLIT_MM, f213_OPENMMO, CS);
            // MOVE WS-DATE-SPLIT-YY TO OPENYYO
            Cobol.move(f357_WS_DATE_SPLIT_YY, f220_OPENYYO, CS);
            // MOVE COMM-LAST-STMT-DT TO WS-DATE-SPLIT
            Cobol.move(f438_COMM_LAST_STMT_DT, f354_WS_DATE_SPLIT, CS);
            // MOVE WS-DATE-SPLIT-DD TO LSTMTDDO
            Cobol.move(f355_WS_DATE_SPLIT_DD, f234_LSTMTDDO, CS);
            // MOVE WS-DATE-SPLIT-MM TO LSTMTMMO
            Cobol.move(f356_WS_DATE_SPLIT_MM, f241_LSTMTMMO, CS);
            // MOVE WS-DATE-SPLIT-YY TO LSTMTYYO
            Cobol.move(f357_WS_DATE_SPLIT_YY, f248_LSTMTYYO, CS);
            // MOVE COMM-NEXT-STMT-DT TO WS-DATE-SPLIT
            Cobol.move(f439_COMM_NEXT_STMT_DT, f354_WS_DATE_SPLIT, CS);
            // MOVE WS-DATE-SPLIT-DD TO NSTMTDDO
            Cobol.move(f355_WS_DATE_SPLIT_DD, f255_NSTMTDDO, CS);
            // MOVE WS-DATE-SPLIT-MM TO NSTMTMMO
            Cobol.move(f356_WS_DATE_SPLIT_MM, f262_NSTMTMMO, CS);
            // MOVE WS-DATE-SPLIT-YY TO NSTMTYYO
            Cobol.move(f357_WS_DATE_SPLIT_YY, f269_NSTMTYYO, CS);
            // MOVE COMM-OVERDRAFT TO OVERDRO
            Cobol.move(f437_COMM_OVERDRAFT, f227_OVERDRO, CS);
            // MOVE COMM-AVAIL-BAL TO AVAILABLE-BALANCE-DISPLAY
            Cobol.move(f440_COMM_AVAIL_BAL, f392_AVAILABLE_BALANCE_DISPLAY, CS);
            // MOVE COMM-ACTUAL-BAL TO ACTUAL-BALANCE-DISPLAY
            Cobol.move(f441_COMM_ACTUAL_BAL, f393_ACTUAL_BALANCE_DISPLAY, CS);
            // MOVE AVAILABLE-BALANCE-DISPLAY TO AVBALO
            Cobol.move(f392_AVAILABLE_BALANCE_DISPLAY, f276_AVBALO, CS);
            // MOVE ACTUAL-BALANCE-DISPLAY TO ACTBALO
            Cobol.move(f393_ACTUAL_BALANCE_DISPLAY, f283_ACTBALO, CS);
        }
        return 20;
    }

    /** UAD999. */
    private int p20() {
        // EXIT
        return 21;
    }

    /** SEND-MAP. */
    private int p21() {

        return 22;
    }

    /** SM010. */
    private int p22() {
        // IF SEND-ERASE
        if (isSendErase()) {
            // EXEC CICS SEND MAP('BNK1UA') MAPSET('BNK1UAM') FROM(BNK1UAO) ERASE CURSOR RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
            java.util.Map<String, String> values45 = new java.util.LinkedHashMap<>();
            CicsTask.MapSubfields sub46 = new CicsTask.MapSubfields();
            values45.put("COMPANY", Cobol.text(f157_COMPANYO, CS));
            DetCics.subfields(sub46, "COMPANY", f23_COMPANYL, f26_COMPANYA, f152_COMPANYC, f154_COMPANYH, CS);
            values45.put("ACCNO", Cobol.text(f164_ACCNOO, CS));
            DetCics.subfields(sub46, "ACCNO", f29_ACCNOL, f32_ACCNOA, f159_ACCNOC, f161_ACCNOH, CS);
            values45.put("CUSTNO", Cobol.text(f171_CUSTNOO, CS));
            DetCics.subfields(sub46, "CUSTNO", f35_CUSTNOL, f38_CUSTNOA, f166_CUSTNOC, f168_CUSTNOH, CS);
            values45.put("SORTC", Cobol.text(f178_SORTCO, CS));
            DetCics.subfields(sub46, "SORTC", f41_SORTCL, f44_SORTCA, f173_SORTCC, f175_SORTCH, CS);
            values45.put("ACCNO2", Cobol.text(f185_ACCNO2O, CS));
            DetCics.subfields(sub46, "ACCNO2", f47_ACCNO2L, f50_ACCNO2A, f180_ACCNO2C, f182_ACCNO2H, CS);
            values45.put("ACTYPE", Cobol.text(f192_ACTYPEO, CS));
            DetCics.subfields(sub46, "ACTYPE", f53_ACTYPEL, f56_ACTYPEA, f187_ACTYPEC, f189_ACTYPEH, CS);
            values45.put("INTRT", Cobol.text(f199_INTRTO, CS));
            DetCics.subfields(sub46, "INTRT", f59_INTRTL, f62_INTRTA, f194_INTRTC, f196_INTRTH, CS);
            values45.put("OPENDD", Cobol.text(f206_OPENDDO, CS));
            DetCics.subfields(sub46, "OPENDD", f65_OPENDDL, f68_OPENDDA, f201_OPENDDC, f203_OPENDDH, CS);
            values45.put("OPENMM", Cobol.text(f213_OPENMMO, CS));
            DetCics.subfields(sub46, "OPENMM", f71_OPENMML, f74_OPENMMA, f208_OPENMMC, f210_OPENMMH, CS);
            values45.put("OPENYY", Cobol.text(f220_OPENYYO, CS));
            DetCics.subfields(sub46, "OPENYY", f77_OPENYYL, f80_OPENYYA, f215_OPENYYC, f217_OPENYYH, CS);
            values45.put("OVERDR", Cobol.text(f227_OVERDRO, CS));
            DetCics.subfields(sub46, "OVERDR", f83_OVERDRL, f86_OVERDRA, f222_OVERDRC, f224_OVERDRH, CS);
            values45.put("LSTMTDD", Cobol.text(f234_LSTMTDDO, CS));
            DetCics.subfields(sub46, "LSTMTDD", f89_LSTMTDDL, f92_LSTMTDDA, f229_LSTMTDDC, f231_LSTMTDDH, CS);
            values45.put("LSTMTMM", Cobol.text(f241_LSTMTMMO, CS));
            DetCics.subfields(sub46, "LSTMTMM", f95_LSTMTMML, f98_LSTMTMMA, f236_LSTMTMMC, f238_LSTMTMMH, CS);
            values45.put("LSTMTYY", Cobol.text(f248_LSTMTYYO, CS));
            DetCics.subfields(sub46, "LSTMTYY", f101_LSTMTYYL, f104_LSTMTYYA, f243_LSTMTYYC, f245_LSTMTYYH, CS);
            values45.put("NSTMTDD", Cobol.text(f255_NSTMTDDO, CS));
            DetCics.subfields(sub46, "NSTMTDD", f107_NSTMTDDL, f110_NSTMTDDA, f250_NSTMTDDC, f252_NSTMTDDH, CS);
            values45.put("NSTMTMM", Cobol.text(f262_NSTMTMMO, CS));
            DetCics.subfields(sub46, "NSTMTMM", f113_NSTMTMML, f116_NSTMTMMA, f257_NSTMTMMC, f259_NSTMTMMH, CS);
            values45.put("NSTMTYY", Cobol.text(f269_NSTMTYYO, CS));
            DetCics.subfields(sub46, "NSTMTYY", f119_NSTMTYYL, f122_NSTMTYYA, f264_NSTMTYYC, f266_NSTMTYYH, CS);
            values45.put("AVBAL", Cobol.text(f276_AVBALO, CS));
            DetCics.subfields(sub46, "AVBAL", f125_AVBALL, f128_AVBALA, f271_AVBALC, f273_AVBALH, CS);
            values45.put("ACTBAL", Cobol.text(f283_ACTBALO, CS));
            DetCics.subfields(sub46, "ACTBAL", f131_ACTBALL, f134_ACTBALA, f278_ACTBALC, f280_ACTBALH, CS);
            values45.put("MESSAGE", Cobol.text(f290_MESSAGEO, CS));
            DetCics.subfields(sub46, "MESSAGE", f137_MESSAGEL, f140_MESSAGEA, f285_MESSAGEC, f287_MESSAGEH, CS);
            values45.put("DUMMY", Cobol.text(f297_DUMMYO, CS));
            DetCics.subfields(sub46, "DUMMY", f143_DUMMYL, f146_DUMMYA, f292_DUMMYC, f294_DUMMYH, CS);
            Bnk1uaScreen screen47 = Bnk1uaScreen.fromValues(values45);
            int[] planned48 = task.planned("SEND-MAP", "BNK1UA");
            if (planned48[0] == 0) task.sendMap("BNK1UA", "BNK1UAM", screen47, sub46, "ERASE", "CURSOR");
            Cobol.store(f473_EIBRESP, BigDecimal.valueOf(planned48[0]), false, CS);
            Cobol.store(f474_EIBRESP2, BigDecimal.valueOf(planned48[1]), false, CS);
            f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(planned48[0]), 8, true, false, CS);
            f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(planned48[1]), 8, true, false, CS);
            // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
            if (!(f2_WS_CICS_RESP == 0L)) {
                // INITIALIZE ABNDINFO-REC
                Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 12, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 20, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 24, 10, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 34, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 42, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 46, 8, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 81, 600, false), CS);
                // MOVE EIBRESP TO ABND-RESPCODE
                Cobol.move(f473_EIBRESP, f425_ABND_RESPCODE, CS);
                // MOVE EIBRESP2 TO ABND-RESP2CODE
                Cobol.move(f474_EIBRESP2, f426_ABND_RESP2CODE, CS);
                // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
                DetCics.putText(f419_ABND_APPLID, task.assignApplid(), CS);
                // MOVE EIBTASKN TO ABND-TASKNO-KEY
                Cobol.move(f448_EIBTASKN, f418_ABND_TASKNO_KEY, CS);
                // MOVE EIBTRNID TO ABND-TRANID
                Cobol.move(f447_EIBTRNID, f420_ABND_TRANID, CS);
                // PERFORM POPULATE-TIME-DATE
                perform(30, 32);
                // MOVE WS-ORIG-DATE TO ABND-DATE
                Cobol.move(f395_WS_ORIG_DATE, f421_ABND_DATE, CS);
                // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
                Cobol.string(f422_ABND_TIME, null, CS, Cobol.StringPart.size(f411_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f412_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f412_WS_TIME_NOW_GRP_MM));
                // MOVE WS-U-TIME TO ABND-UTIME-KEY
                Cobol.move(f394_WS_U_TIME, f417_ABND_UTIME_KEY, CS);
                // MOVE 'HBNK' TO ABND-CODE
                Cobol.move("HBNK", f423_ABND_CODE, CS);
                // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
                DetCics.putText(f424_ABND_PROGRAM, "BNK1UAC ", CS);
                // MOVE ZEROS TO ABND-SQLCODE
                Cobol.moveFigurative(Figurative.ZEROS, f427_ABND_SQLCODE, CS);
                // STRING 'SM010 - SEND MAP ERASE FAIL.' DELIMITED BY SIZE, ' EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY SIZE, 
                Cobol.string(f428_ABND_FREEFORM, null, CS, Cobol.StringPart.size("SM010 - SEND MAP ERASE FAIL.", CS), Cobol.StringPart.size(" EIBRESP=", CS), Cobol.StringPart.size(f425_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f426_ABND_RESP2CODE));
                // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
                Storage cw51 = Cobol.commarea(f415_ABNDINFO_REC, 681);
                AbndprocDfhcommarea ca50 = out_AbndprocDfhcommarea(Cobol.commarea(f415_ABNDINFO_REC, 681), 0);
                String lr49 = task.link(f414_WS_ABEND_PGM.strip(), ca50, 681, cw51.bytes);
                if ("NORMAL".equals(lr49)) {
                    if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca50, cw51, 0); }
                    Cobol.commareaBack(cw51, f415_ABNDINFO_REC);
                }
                String exit52 = task.abendExit();
                if (exit52 != null) return GOTO | paragraph(exit52);
                if (task.ended()) throw abended();
                Cobol.store(f473_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr49)), false, CS);
                Cobol.store(f474_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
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
                // MOVE 'BNK1UAC - SM010 - SEND MAP ERASE FAIL ' TO WS-CICS-FAIL-MSG
                f6_WS_CICS_FAIL_MSG = "BNK1UAC - SM010 - SEND MAP ERASE FAIL                                 ";
                // MOVE WS-CICS-RESP TO WS-CICS-RESP-DISP
                Cobol.move(BigDecimal.valueOf(f2_WS_CICS_RESP), f8_WS_CICS_RESP_DISP, CS);
                // MOVE WS-CICS-RESP2 TO WS-CICS-RESP2-DISP
                Cobol.move(BigDecimal.valueOf(f3_WS_CICS_RESP2), f10_WS_CICS_RESP2_DISP, CS);
                // PERFORM ABEND-THIS-TASK
                perform(27, 29);
            }
            // GO TO SM999
            if (true) return GOTO | 23;
        }
        // IF SEND-DATAONLY
        if (isSendDataonly()) {
            // EXEC CICS SEND MAP('BNK1UA') MAPSET('BNK1UAM') FROM(BNK1UAO) DATAONLY CURSOR RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
            java.util.Map<String, String> values53 = new java.util.LinkedHashMap<>();
            CicsTask.MapSubfields sub54 = new CicsTask.MapSubfields();
            values53.put("COMPANY", Cobol.text(f157_COMPANYO, CS));
            DetCics.subfields(sub54, "COMPANY", f23_COMPANYL, f26_COMPANYA, f152_COMPANYC, f154_COMPANYH, CS);
            values53.put("ACCNO", Cobol.text(f164_ACCNOO, CS));
            DetCics.subfields(sub54, "ACCNO", f29_ACCNOL, f32_ACCNOA, f159_ACCNOC, f161_ACCNOH, CS);
            values53.put("CUSTNO", Cobol.text(f171_CUSTNOO, CS));
            DetCics.subfields(sub54, "CUSTNO", f35_CUSTNOL, f38_CUSTNOA, f166_CUSTNOC, f168_CUSTNOH, CS);
            values53.put("SORTC", Cobol.text(f178_SORTCO, CS));
            DetCics.subfields(sub54, "SORTC", f41_SORTCL, f44_SORTCA, f173_SORTCC, f175_SORTCH, CS);
            values53.put("ACCNO2", Cobol.text(f185_ACCNO2O, CS));
            DetCics.subfields(sub54, "ACCNO2", f47_ACCNO2L, f50_ACCNO2A, f180_ACCNO2C, f182_ACCNO2H, CS);
            values53.put("ACTYPE", Cobol.text(f192_ACTYPEO, CS));
            DetCics.subfields(sub54, "ACTYPE", f53_ACTYPEL, f56_ACTYPEA, f187_ACTYPEC, f189_ACTYPEH, CS);
            values53.put("INTRT", Cobol.text(f199_INTRTO, CS));
            DetCics.subfields(sub54, "INTRT", f59_INTRTL, f62_INTRTA, f194_INTRTC, f196_INTRTH, CS);
            values53.put("OPENDD", Cobol.text(f206_OPENDDO, CS));
            DetCics.subfields(sub54, "OPENDD", f65_OPENDDL, f68_OPENDDA, f201_OPENDDC, f203_OPENDDH, CS);
            values53.put("OPENMM", Cobol.text(f213_OPENMMO, CS));
            DetCics.subfields(sub54, "OPENMM", f71_OPENMML, f74_OPENMMA, f208_OPENMMC, f210_OPENMMH, CS);
            values53.put("OPENYY", Cobol.text(f220_OPENYYO, CS));
            DetCics.subfields(sub54, "OPENYY", f77_OPENYYL, f80_OPENYYA, f215_OPENYYC, f217_OPENYYH, CS);
            values53.put("OVERDR", Cobol.text(f227_OVERDRO, CS));
            DetCics.subfields(sub54, "OVERDR", f83_OVERDRL, f86_OVERDRA, f222_OVERDRC, f224_OVERDRH, CS);
            values53.put("LSTMTDD", Cobol.text(f234_LSTMTDDO, CS));
            DetCics.subfields(sub54, "LSTMTDD", f89_LSTMTDDL, f92_LSTMTDDA, f229_LSTMTDDC, f231_LSTMTDDH, CS);
            values53.put("LSTMTMM", Cobol.text(f241_LSTMTMMO, CS));
            DetCics.subfields(sub54, "LSTMTMM", f95_LSTMTMML, f98_LSTMTMMA, f236_LSTMTMMC, f238_LSTMTMMH, CS);
            values53.put("LSTMTYY", Cobol.text(f248_LSTMTYYO, CS));
            DetCics.subfields(sub54, "LSTMTYY", f101_LSTMTYYL, f104_LSTMTYYA, f243_LSTMTYYC, f245_LSTMTYYH, CS);
            values53.put("NSTMTDD", Cobol.text(f255_NSTMTDDO, CS));
            DetCics.subfields(sub54, "NSTMTDD", f107_NSTMTDDL, f110_NSTMTDDA, f250_NSTMTDDC, f252_NSTMTDDH, CS);
            values53.put("NSTMTMM", Cobol.text(f262_NSTMTMMO, CS));
            DetCics.subfields(sub54, "NSTMTMM", f113_NSTMTMML, f116_NSTMTMMA, f257_NSTMTMMC, f259_NSTMTMMH, CS);
            values53.put("NSTMTYY", Cobol.text(f269_NSTMTYYO, CS));
            DetCics.subfields(sub54, "NSTMTYY", f119_NSTMTYYL, f122_NSTMTYYA, f264_NSTMTYYC, f266_NSTMTYYH, CS);
            values53.put("AVBAL", Cobol.text(f276_AVBALO, CS));
            DetCics.subfields(sub54, "AVBAL", f125_AVBALL, f128_AVBALA, f271_AVBALC, f273_AVBALH, CS);
            values53.put("ACTBAL", Cobol.text(f283_ACTBALO, CS));
            DetCics.subfields(sub54, "ACTBAL", f131_ACTBALL, f134_ACTBALA, f278_ACTBALC, f280_ACTBALH, CS);
            values53.put("MESSAGE", Cobol.text(f290_MESSAGEO, CS));
            DetCics.subfields(sub54, "MESSAGE", f137_MESSAGEL, f140_MESSAGEA, f285_MESSAGEC, f287_MESSAGEH, CS);
            values53.put("DUMMY", Cobol.text(f297_DUMMYO, CS));
            DetCics.subfields(sub54, "DUMMY", f143_DUMMYL, f146_DUMMYA, f292_DUMMYC, f294_DUMMYH, CS);
            Bnk1uaScreen screen55 = Bnk1uaScreen.fromValues(values53);
            int[] planned56 = task.planned("SEND-MAP", "BNK1UA");
            if (planned56[0] == 0) task.sendMap("BNK1UA", "BNK1UAM", screen55, sub54, "CURSOR", "DATAONLY");
            Cobol.store(f473_EIBRESP, BigDecimal.valueOf(planned56[0]), false, CS);
            Cobol.store(f474_EIBRESP2, BigDecimal.valueOf(planned56[1]), false, CS);
            f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(planned56[0]), 8, true, false, CS);
            f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(planned56[1]), 8, true, false, CS);
            // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
            if (!(f2_WS_CICS_RESP == 0L)) {
                // INITIALIZE ABNDINFO-REC
                Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 12, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 20, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 24, 10, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 34, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 42, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 46, 8, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 81, 600, false), CS);
                // MOVE EIBRESP TO ABND-RESPCODE
                Cobol.move(f473_EIBRESP, f425_ABND_RESPCODE, CS);
                // MOVE EIBRESP2 TO ABND-RESP2CODE
                Cobol.move(f474_EIBRESP2, f426_ABND_RESP2CODE, CS);
                // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
                DetCics.putText(f419_ABND_APPLID, task.assignApplid(), CS);
                // MOVE EIBTASKN TO ABND-TASKNO-KEY
                Cobol.move(f448_EIBTASKN, f418_ABND_TASKNO_KEY, CS);
                // MOVE EIBTRNID TO ABND-TRANID
                Cobol.move(f447_EIBTRNID, f420_ABND_TRANID, CS);
                // PERFORM POPULATE-TIME-DATE
                perform(30, 32);
                // MOVE WS-ORIG-DATE TO ABND-DATE
                Cobol.move(f395_WS_ORIG_DATE, f421_ABND_DATE, CS);
                // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
                Cobol.string(f422_ABND_TIME, null, CS, Cobol.StringPart.size(f411_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f412_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f412_WS_TIME_NOW_GRP_MM));
                // MOVE WS-U-TIME TO ABND-UTIME-KEY
                Cobol.move(f394_WS_U_TIME, f417_ABND_UTIME_KEY, CS);
                // MOVE 'HBNK' TO ABND-CODE
                Cobol.move("HBNK", f423_ABND_CODE, CS);
                // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
                DetCics.putText(f424_ABND_PROGRAM, "BNK1UAC ", CS);
                // MOVE ZEROS TO ABND-SQLCODE
                Cobol.moveFigurative(Figurative.ZEROS, f427_ABND_SQLCODE, CS);
                // STRING 'SM010 - SEND MAP DATAONLY FAIL.' DELIMITED BY SIZE, ' EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY SIZ
                Cobol.string(f428_ABND_FREEFORM, null, CS, Cobol.StringPart.size("SM010 - SEND MAP DATAONLY FAIL.", CS), Cobol.StringPart.size(" EIBRESP=", CS), Cobol.StringPart.size(f425_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f426_ABND_RESP2CODE));
                // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
                Storage cw59 = Cobol.commarea(f415_ABNDINFO_REC, 681);
                AbndprocDfhcommarea ca58 = out_AbndprocDfhcommarea(Cobol.commarea(f415_ABNDINFO_REC, 681), 0);
                String lr57 = task.link(f414_WS_ABEND_PGM.strip(), ca58, 681, cw59.bytes);
                if ("NORMAL".equals(lr57)) {
                    if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca58, cw59, 0); }
                    Cobol.commareaBack(cw59, f415_ABNDINFO_REC);
                }
                String exit60 = task.abendExit();
                if (exit60 != null) return GOTO | paragraph(exit60);
                if (task.ended()) throw abended();
                Cobol.store(f473_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr57)), false, CS);
                Cobol.store(f474_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
                if (DetCics.resp(lr57) != 0) {
                    int to = condition(DetCics.condition(DetCics.resp(lr57)));
                    if (to >= 0) return GOTO | to;
                }
                // INITIALIZE WS-FAIL-INFO
                pack_f4_WS_FAIL_INFO();
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 9, 70, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 85, 10, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 102, 10, 0, false, false, false), CS);
                unpack_f4_WS_FAIL_INFO();
                // MOVE 'BNK1UAC - SM010 - SEND MAP DATAONLY FAIL ' TO WS-CICS-FAIL-MSG
                f6_WS_CICS_FAIL_MSG = "BNK1UAC - SM010 - SEND MAP DATAONLY FAIL                              ";
                // MOVE WS-CICS-RESP TO WS-CICS-RESP-DISP
                Cobol.move(BigDecimal.valueOf(f2_WS_CICS_RESP), f8_WS_CICS_RESP_DISP, CS);
                // MOVE WS-CICS-RESP2 TO WS-CICS-RESP2-DISP
                Cobol.move(BigDecimal.valueOf(f3_WS_CICS_RESP2), f10_WS_CICS_RESP2_DISP, CS);
                // PERFORM ABEND-THIS-TASK
                perform(27, 29);
            }
            // GO TO SM999
            if (true) return GOTO | 23;
        }
        // IF SEND-DATAONLY-ALARM
        if (isSendDataonlyAlarm()) {
            // EXEC CICS SEND MAP('BNK1UA') MAPSET('BNK1UAM') FROM(BNK1UAO) DATAONLY ALARM CURSOR RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
            java.util.Map<String, String> values61 = new java.util.LinkedHashMap<>();
            CicsTask.MapSubfields sub62 = new CicsTask.MapSubfields();
            values61.put("COMPANY", Cobol.text(f157_COMPANYO, CS));
            DetCics.subfields(sub62, "COMPANY", f23_COMPANYL, f26_COMPANYA, f152_COMPANYC, f154_COMPANYH, CS);
            values61.put("ACCNO", Cobol.text(f164_ACCNOO, CS));
            DetCics.subfields(sub62, "ACCNO", f29_ACCNOL, f32_ACCNOA, f159_ACCNOC, f161_ACCNOH, CS);
            values61.put("CUSTNO", Cobol.text(f171_CUSTNOO, CS));
            DetCics.subfields(sub62, "CUSTNO", f35_CUSTNOL, f38_CUSTNOA, f166_CUSTNOC, f168_CUSTNOH, CS);
            values61.put("SORTC", Cobol.text(f178_SORTCO, CS));
            DetCics.subfields(sub62, "SORTC", f41_SORTCL, f44_SORTCA, f173_SORTCC, f175_SORTCH, CS);
            values61.put("ACCNO2", Cobol.text(f185_ACCNO2O, CS));
            DetCics.subfields(sub62, "ACCNO2", f47_ACCNO2L, f50_ACCNO2A, f180_ACCNO2C, f182_ACCNO2H, CS);
            values61.put("ACTYPE", Cobol.text(f192_ACTYPEO, CS));
            DetCics.subfields(sub62, "ACTYPE", f53_ACTYPEL, f56_ACTYPEA, f187_ACTYPEC, f189_ACTYPEH, CS);
            values61.put("INTRT", Cobol.text(f199_INTRTO, CS));
            DetCics.subfields(sub62, "INTRT", f59_INTRTL, f62_INTRTA, f194_INTRTC, f196_INTRTH, CS);
            values61.put("OPENDD", Cobol.text(f206_OPENDDO, CS));
            DetCics.subfields(sub62, "OPENDD", f65_OPENDDL, f68_OPENDDA, f201_OPENDDC, f203_OPENDDH, CS);
            values61.put("OPENMM", Cobol.text(f213_OPENMMO, CS));
            DetCics.subfields(sub62, "OPENMM", f71_OPENMML, f74_OPENMMA, f208_OPENMMC, f210_OPENMMH, CS);
            values61.put("OPENYY", Cobol.text(f220_OPENYYO, CS));
            DetCics.subfields(sub62, "OPENYY", f77_OPENYYL, f80_OPENYYA, f215_OPENYYC, f217_OPENYYH, CS);
            values61.put("OVERDR", Cobol.text(f227_OVERDRO, CS));
            DetCics.subfields(sub62, "OVERDR", f83_OVERDRL, f86_OVERDRA, f222_OVERDRC, f224_OVERDRH, CS);
            values61.put("LSTMTDD", Cobol.text(f234_LSTMTDDO, CS));
            DetCics.subfields(sub62, "LSTMTDD", f89_LSTMTDDL, f92_LSTMTDDA, f229_LSTMTDDC, f231_LSTMTDDH, CS);
            values61.put("LSTMTMM", Cobol.text(f241_LSTMTMMO, CS));
            DetCics.subfields(sub62, "LSTMTMM", f95_LSTMTMML, f98_LSTMTMMA, f236_LSTMTMMC, f238_LSTMTMMH, CS);
            values61.put("LSTMTYY", Cobol.text(f248_LSTMTYYO, CS));
            DetCics.subfields(sub62, "LSTMTYY", f101_LSTMTYYL, f104_LSTMTYYA, f243_LSTMTYYC, f245_LSTMTYYH, CS);
            values61.put("NSTMTDD", Cobol.text(f255_NSTMTDDO, CS));
            DetCics.subfields(sub62, "NSTMTDD", f107_NSTMTDDL, f110_NSTMTDDA, f250_NSTMTDDC, f252_NSTMTDDH, CS);
            values61.put("NSTMTMM", Cobol.text(f262_NSTMTMMO, CS));
            DetCics.subfields(sub62, "NSTMTMM", f113_NSTMTMML, f116_NSTMTMMA, f257_NSTMTMMC, f259_NSTMTMMH, CS);
            values61.put("NSTMTYY", Cobol.text(f269_NSTMTYYO, CS));
            DetCics.subfields(sub62, "NSTMTYY", f119_NSTMTYYL, f122_NSTMTYYA, f264_NSTMTYYC, f266_NSTMTYYH, CS);
            values61.put("AVBAL", Cobol.text(f276_AVBALO, CS));
            DetCics.subfields(sub62, "AVBAL", f125_AVBALL, f128_AVBALA, f271_AVBALC, f273_AVBALH, CS);
            values61.put("ACTBAL", Cobol.text(f283_ACTBALO, CS));
            DetCics.subfields(sub62, "ACTBAL", f131_ACTBALL, f134_ACTBALA, f278_ACTBALC, f280_ACTBALH, CS);
            values61.put("MESSAGE", Cobol.text(f290_MESSAGEO, CS));
            DetCics.subfields(sub62, "MESSAGE", f137_MESSAGEL, f140_MESSAGEA, f285_MESSAGEC, f287_MESSAGEH, CS);
            values61.put("DUMMY", Cobol.text(f297_DUMMYO, CS));
            DetCics.subfields(sub62, "DUMMY", f143_DUMMYL, f146_DUMMYA, f292_DUMMYC, f294_DUMMYH, CS);
            Bnk1uaScreen screen63 = Bnk1uaScreen.fromValues(values61);
            int[] planned64 = task.planned("SEND-MAP", "BNK1UA");
            if (planned64[0] == 0) task.sendMap("BNK1UA", "BNK1UAM", screen63, sub62, "ALARM", "CURSOR", "DATAONLY");
            Cobol.store(f473_EIBRESP, BigDecimal.valueOf(planned64[0]), false, CS);
            Cobol.store(f474_EIBRESP2, BigDecimal.valueOf(planned64[1]), false, CS);
            f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(planned64[0]), 8, true, false, CS);
            f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(planned64[1]), 8, true, false, CS);
            // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
            if (!(f2_WS_CICS_RESP == 0L)) {
                // INITIALIZE ABNDINFO-REC
                Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 12, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 20, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 24, 10, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 34, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 42, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 46, 8, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 81, 600, false), CS);
                // MOVE EIBRESP TO ABND-RESPCODE
                Cobol.move(f473_EIBRESP, f425_ABND_RESPCODE, CS);
                // MOVE EIBRESP2 TO ABND-RESP2CODE
                Cobol.move(f474_EIBRESP2, f426_ABND_RESP2CODE, CS);
                // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
                DetCics.putText(f419_ABND_APPLID, task.assignApplid(), CS);
                // MOVE EIBTASKN TO ABND-TASKNO-KEY
                Cobol.move(f448_EIBTASKN, f418_ABND_TASKNO_KEY, CS);
                // MOVE EIBTRNID TO ABND-TRANID
                Cobol.move(f447_EIBTRNID, f420_ABND_TRANID, CS);
                // PERFORM POPULATE-TIME-DATE
                perform(30, 32);
                // MOVE WS-ORIG-DATE TO ABND-DATE
                Cobol.move(f395_WS_ORIG_DATE, f421_ABND_DATE, CS);
                // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
                Cobol.string(f422_ABND_TIME, null, CS, Cobol.StringPart.size(f411_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f412_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f412_WS_TIME_NOW_GRP_MM));
                // MOVE WS-U-TIME TO ABND-UTIME-KEY
                Cobol.move(f394_WS_U_TIME, f417_ABND_UTIME_KEY, CS);
                // MOVE 'HBNK' TO ABND-CODE
                Cobol.move("HBNK", f423_ABND_CODE, CS);
                // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
                DetCics.putText(f424_ABND_PROGRAM, "BNK1UAC ", CS);
                // MOVE ZEROS TO ABND-SQLCODE
                Cobol.moveFigurative(Figurative.ZEROS, f427_ABND_SQLCODE, CS);
                // STRING 'SM010 - SEND MAP DATAONLY ALARM FAIL.' DELIMITED BY SIZE, ' EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED 
                Cobol.string(f428_ABND_FREEFORM, null, CS, Cobol.StringPart.size("SM010 - SEND MAP DATAONLY ALARM FAIL.", CS), Cobol.StringPart.size(" EIBRESP=", CS), Cobol.StringPart.size(f425_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f426_ABND_RESP2CODE));
                // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
                Storage cw67 = Cobol.commarea(f415_ABNDINFO_REC, 681);
                AbndprocDfhcommarea ca66 = out_AbndprocDfhcommarea(Cobol.commarea(f415_ABNDINFO_REC, 681), 0);
                String lr65 = task.link(f414_WS_ABEND_PGM.strip(), ca66, 681, cw67.bytes);
                if ("NORMAL".equals(lr65)) {
                    if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca66, cw67, 0); }
                    Cobol.commareaBack(cw67, f415_ABNDINFO_REC);
                }
                String exit68 = task.abendExit();
                if (exit68 != null) return GOTO | paragraph(exit68);
                if (task.ended()) throw abended();
                Cobol.store(f473_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr65)), false, CS);
                Cobol.store(f474_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
                if (DetCics.resp(lr65) != 0) {
                    int to = condition(DetCics.condition(DetCics.resp(lr65)));
                    if (to >= 0) return GOTO | to;
                }
                // INITIALIZE WS-FAIL-INFO
                pack_f4_WS_FAIL_INFO();
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 9, 70, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 85, 10, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 102, 10, 0, false, false, false), CS);
                unpack_f4_WS_FAIL_INFO();
                // MOVE 'BNK1UAC - SM010 - SEND MAP DATAONLY ALARM FAIL ' TO WS-CICS-FAIL-MSG
                f6_WS_CICS_FAIL_MSG = "BNK1UAC - SM010 - SEND MAP DATAONLY ALARM FAIL                        ";
                // MOVE WS-CICS-RESP TO WS-CICS-RESP-DISP
                Cobol.move(BigDecimal.valueOf(f2_WS_CICS_RESP), f8_WS_CICS_RESP_DISP, CS);
                // MOVE WS-CICS-RESP2 TO WS-CICS-RESP2-DISP
                Cobol.move(BigDecimal.valueOf(f3_WS_CICS_RESP2), f10_WS_CICS_RESP2_DISP, CS);
                // PERFORM ABEND-THIS-TASK
                perform(27, 29);
            }
        }
        return 23;
    }

    /** SM999. */
    private int p23() {
        // EXIT
        return 24;
    }

    /** SEND-TERMINATION-MSG. */
    private int p24() {

        return 25;
    }

    /** STM010. */
    private int p25() {
        // EXEC CICS SEND TEXT FROM(END-OF-SESSION-MESSAGE) ERASE FREEKB RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
        String text69 = Cobol.text(f18_END_OF_SESSION_MESSAGE, CS);
        int[] planned70 = task.planned("SEND-TEXT", "-");
        if (planned70[0] == 0) task.sendText(text69.substring(0, Math.min(text69.length(), 13)), 13, "ERASE", "FREEKB");
        Cobol.store(f473_EIBRESP, BigDecimal.valueOf(planned70[0]), false, CS);
        Cobol.store(f474_EIBRESP2, BigDecimal.valueOf(planned70[1]), false, CS);
        f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(planned70[0]), 8, true, false, CS);
        f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(planned70[1]), 8, true, false, CS);
        // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
        if (!(f2_WS_CICS_RESP == 0L)) {
            // INITIALIZE ABNDINFO-REC
            Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 12, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 20, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 24, 10, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 34, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 42, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 46, 8, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f415_ABNDINFO_REC.storage(), f415_ABNDINFO_REC.offset() + 81, 600, false), CS);
            // MOVE EIBRESP TO ABND-RESPCODE
            Cobol.move(f473_EIBRESP, f425_ABND_RESPCODE, CS);
            // MOVE EIBRESP2 TO ABND-RESP2CODE
            Cobol.move(f474_EIBRESP2, f426_ABND_RESP2CODE, CS);
            // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
            DetCics.putText(f419_ABND_APPLID, task.assignApplid(), CS);
            // MOVE EIBTASKN TO ABND-TASKNO-KEY
            Cobol.move(f448_EIBTASKN, f418_ABND_TASKNO_KEY, CS);
            // MOVE EIBTRNID TO ABND-TRANID
            Cobol.move(f447_EIBTRNID, f420_ABND_TRANID, CS);
            // PERFORM POPULATE-TIME-DATE
            perform(30, 32);
            // MOVE WS-ORIG-DATE TO ABND-DATE
            Cobol.move(f395_WS_ORIG_DATE, f421_ABND_DATE, CS);
            // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
            Cobol.string(f422_ABND_TIME, null, CS, Cobol.StringPart.size(f411_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f412_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f412_WS_TIME_NOW_GRP_MM));
            // MOVE WS-U-TIME TO ABND-UTIME-KEY
            Cobol.move(f394_WS_U_TIME, f417_ABND_UTIME_KEY, CS);
            // MOVE 'HBNK' TO ABND-CODE
            Cobol.move("HBNK", f423_ABND_CODE, CS);
            // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
            DetCics.putText(f424_ABND_PROGRAM, "BNK1UAC ", CS);
            // MOVE ZEROS TO ABND-SQLCODE
            Cobol.moveFigurative(Figurative.ZEROS, f427_ABND_SQLCODE, CS);
            // STRING 'STM010 - SEND TEXT FAIL.' DELIMITED BY SIZE, ' EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY SIZE, ABND
            Cobol.string(f428_ABND_FREEFORM, null, CS, Cobol.StringPart.size("STM010 - SEND TEXT FAIL.", CS), Cobol.StringPart.size(" EIBRESP=", CS), Cobol.StringPart.size(f425_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f426_ABND_RESP2CODE));
            // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
            Storage cw73 = Cobol.commarea(f415_ABNDINFO_REC, 681);
            AbndprocDfhcommarea ca72 = out_AbndprocDfhcommarea(Cobol.commarea(f415_ABNDINFO_REC, 681), 0);
            String lr71 = task.link(f414_WS_ABEND_PGM.strip(), ca72, 681, cw73.bytes);
            if ("NORMAL".equals(lr71)) {
                if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca72, cw73, 0); }
                Cobol.commareaBack(cw73, f415_ABNDINFO_REC);
            }
            String exit74 = task.abendExit();
            if (exit74 != null) return GOTO | paragraph(exit74);
            if (task.ended()) throw abended();
            Cobol.store(f473_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr71)), false, CS);
            Cobol.store(f474_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
            if (DetCics.resp(lr71) != 0) {
                int to = condition(DetCics.condition(DetCics.resp(lr71)));
                if (to >= 0) return GOTO | to;
            }
            // INITIALIZE WS-FAIL-INFO
            pack_f4_WS_FAIL_INFO();
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 9, 70, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 85, 10, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 102, 10, 0, false, false, false), CS);
            unpack_f4_WS_FAIL_INFO();
            // MOVE 'BNK1UAC - STM010 - SEND TEXT FAIL' TO WS-CICS-FAIL-MSG
            f6_WS_CICS_FAIL_MSG = "BNK1UAC - STM010 - SEND TEXT FAIL                                     ";
            // MOVE WS-CICS-RESP TO WS-CICS-RESP-DISP
            Cobol.move(BigDecimal.valueOf(f2_WS_CICS_RESP), f8_WS_CICS_RESP_DISP, CS);
            // MOVE WS-CICS-RESP2 TO WS-CICS-RESP2-DISP
            Cobol.move(BigDecimal.valueOf(f3_WS_CICS_RESP2), f10_WS_CICS_RESP2_DISP, CS);
            // PERFORM ABEND-THIS-TASK
            perform(27, 29);
        }
        return 26;
    }

    /** STM999. */
    private int p26() {
        // EXIT
        return 27;
    }

    /** ABEND-THIS-TASK. */
    private int p27() {

        return 28;
    }

    /** ATT010. */
    private int p28() {
        // DISPLAY WS-FAIL-INFO
        pack_f4_WS_FAIL_INFO();
        Sysout.display(Cobol.displayText(f4_WS_FAIL_INFO, CS));
        unpack_f4_WS_FAIL_INFO();
        // EXEC CICS ABEND ABCODE('HBNK') NODUMP END-EXEC
        String exit75 = task.abend("HBNK".strip());
        if (exit75 == null) throw abended();
        if (true) return GOTO | paragraph(exit75);
        return 29;
    }

    /** ATT999. */
    private int p29() {
        // EXIT
        return 30;
    }

    /** POPULATE-TIME-DATE. */
    private int p30() {

        return 31;
    }

    /** PTD010. */
    private int p31() {
        // EXEC CICS ASKTIME ABSTIME(WS-U-TIME) END-EXEC
        Cobol.store(f394_WS_U_TIME, BigDecimal.valueOf(task.asktime()), false, CS);
        // EXEC CICS FORMATTIME ABSTIME(WS-U-TIME) DDMMYYYY(WS-ORIG-DATE) TIME(WS-TIME-NOW) DATESEP END-EXEC
        Cobol.move(CicsTask.formatDate(Cobol.num(f394_WS_U_TIME, CS).longValue(), "DDMMYYYY", "/"), f395_WS_ORIG_DATE, CS);
        Cobol.move(CicsTask.formatTime(Cobol.num(f394_WS_U_TIME, CS).longValue(), ""), f409_WS_TIME_NOW, CS);
        return 32;
    }

    /** PTD999. */
    private int p32() {
        // EXIT
        return 33;
    }

    /** 88 SEND-ERASE of SEND-FLAG. */
    private boolean isSendErase() { return f15_SEND_FLAG.equals("1"); }

    /** 88 SEND-DATAONLY of SEND-FLAG. */
    private boolean isSendDataonly() { return f15_SEND_FLAG.equals("2"); }

    /** 88 SEND-DATAONLY-ALARM of SEND-FLAG. */
    private boolean isSendDataonlyAlarm() { return f15_SEND_FLAG.equals("3"); }

}
