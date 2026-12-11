// gitgalaxy-det-port: COBOL BNK1CAC (BNK1CAC.cbl), translated by rule, statement for statement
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
 * BNK1CAC: a deterministic port (gitgalaxy/tools/cobol_to_java/det). Storage is the program's own bytes;
 * each statement is the runtime's (cobolrt) rule for it; untranslated statements throw Hole.
 * Statements: 389, translated 389, holes 0.
 */
@Service
public class Bnk1cacService extends DetProgram implements Bnk1cacServicePort {

    private static final Charset CS = Cobol.recordCharset(CobolRecords.charset());
    public static final String COBOLRT_VERSION = "0.1.0";
    public static final CobolProfile PROFILE = new CobolProfile(CobolProfile.TruncMode.STD, CobolProfile.NumprocMode.NOPFD, CobolProfile.ArithMode.COMPAT, false, false, false, "IBM037", CobolProfile.ZonedataMode.PFD);
    private static final BigDecimal DM1 = new BigDecimal("-1");
    private static final BigDecimal D0 = new BigDecimal("0");
    private static final BigDecimal D1 = new BigDecimal("1");
    private static final BigDecimal D2 = new BigDecimal("2");
    private static final BigDecimal D9999_99 = new BigDecimal("9999.99");

    private static final byte[] IMAGE_s_WS_CICS_WORK_AREA = Base64.getDecoder().decode(String.join("",
            "AAAAAAAAAAA="));
    private static final byte[] IMAGE_s_WS_FAIL_INFO = Base64.getDecoder().decode(String.join("",
            "Qk5LMUNBQyAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICBSRVNQPTAwMDAwMDAwMDAgUkVTUDI9MDAwMDAwMDAwMCBBQkVORElORyBUQVNLLg=="));
    private static final byte[] IMAGE_s_SWITCHES = Base64.getDecoder().decode(String.join("",
            "WQ=="));
    private static final byte[] IMAGE_s_FLAGS = Base64.getDecoder().decode(String.join("",
            "IA=="));
    private static final byte[] IMAGE_s_ACTION_ALPHA = Base64.getDecoder().decode(String.join("",
            "MA=="));
    private static final byte[] IMAGE_s_END_OF_SESSION_MESSAGE = Base64.getDecoder().decode(String.join("",
            "U2Vzc2lvbiBFbmRlZA=="));
    private static final byte[] IMAGE_s_BNK1CAI = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgAAAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgAAAgICAgICAgICAgICAgICAgAAAgICAgICAgICAgICAgIAAAICAgICAgICAgICAgIAAAICAgICAgICAgICAgICAAACAgICAgICAgICAgICAgAAAgICAgICAgICAgICAAACAgICAgICAgAAAgICAgICAgIAAAICAgICAgICAgIAAAICAgICAgICAAACAgICAgICAgAAAgICAgICAgICAgAAAgICAgICAgIAAAICAgICAgICAAACAgICAgICAgICAAACAgICAgICAgICAgICAgICAgICAgAAAgICAgICAg",
            "ICAgICAgICAgICAgIAAAICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgIAAAICAgICAgIA=="));
    private static final byte[] IMAGE_s_DFHAID = Base64.getDecoder().decode(String.join("",
            "ACdfaj1XWGgiJT4sMTIzNDU2Nzg5OiNAQUJDREVGR0hJWy48"));
    private static final byte[] IMAGE_s_COMM_DOB_SPLIT = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDA="));
    private static final byte[] IMAGE_s_WS_COMM_AREA = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDAwMCAgICAgICAgMDAwMDAwMDAwMDAwMDA="));
    private static final byte[] IMAGE_s_DATE_REFORMED = Base64.getDecoder().decode(String.join("",
            "ICAgICAg"));
    private static final byte[] IMAGE_s_MORE_STRING_CONVS = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICA="));
    private static final byte[] IMAGE_s_INTRTI_COMP_1 = Base64.getDecoder().decode(String.join("",
            "AAAAAA=="));
    private static final byte[] IMAGE_s_INTRT_PIC9 = Base64.getDecoder().decode(String.join("",
            "ICAgICAgIA=="));
    private static final byte[] IMAGE_s_WS_NUM_COUNT_POINT = Base64.getDecoder().decode(String.join("",
            "AAAAAA=="));
    private static final byte[] IMAGE_s_WS_NUM_COUNT_TOTAL = Base64.getDecoder().decode(String.join("",
            "AAAAAA=="));
    private static final byte[] IMAGE_s_WS_REVERSE = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICA="));
    private static final byte[] IMAGE_s_SUBPGM_PARMS = Base64.getDecoder().decode(String.join("",
            "ICAgIDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMCAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAgIA=="));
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
            "MDAwMDAwMDAwMCAgICAgICAgMDAwMDAwMDAwMDAwMDAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA",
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
    private final Storage s_BNK1CAI = new Storage(IMAGE_s_BNK1CAI.length);
    private final Storage s_DFHAID = new Storage(IMAGE_s_DFHAID.length);
    private final Storage s_COMM_DOB_SPLIT = new Storage(IMAGE_s_COMM_DOB_SPLIT.length);
    private final Storage s_WS_COMM_AREA = new Storage(IMAGE_s_WS_COMM_AREA.length);
    private final Storage s_DATE_REFORMED = new Storage(IMAGE_s_DATE_REFORMED.length);
    private final Storage s_MORE_STRING_CONVS = new Storage(IMAGE_s_MORE_STRING_CONVS.length);
    private final Storage s_INTRTI_COMP_1 = new Storage(IMAGE_s_INTRTI_COMP_1.length);
    private final Storage s_INTRT_PIC9 = new Storage(IMAGE_s_INTRT_PIC9.length);
    private final Storage s_WS_NUM_COUNT_POINT = new Storage(IMAGE_s_WS_NUM_COUNT_POINT.length);
    private final Storage s_WS_NUM_COUNT_TOTAL = new Storage(IMAGE_s_WS_NUM_COUNT_TOTAL.length);
    private final Storage s_WS_REVERSE = new Storage(IMAGE_s_WS_REVERSE.length);
    private final Storage s_SUBPGM_PARMS = new Storage(IMAGE_s_SUBPGM_PARMS.length);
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
    private final Field f21_BNK1CAI = Field.group(s_BNK1CAI, 0, 409);
    private final Field f23_COMPANYL = Field.binary(s_BNK1CAI, 12, 4, 0, true, false);
    private final Field f26_COMPANYA = Field.alphanumeric(s_BNK1CAI, 14, 1, false);
    private final Field f28_COMPANYI = Field.alphanumeric(s_BNK1CAI, 20, 58, false);
    private final Field f29_CUSTNOL = Field.binary(s_BNK1CAI, 78, 4, 0, true, false);
    private final Field f32_CUSTNOA = Field.alphanumeric(s_BNK1CAI, 80, 1, false);
    private final Field f34_CUSTNOI = Field.alphanumeric(s_BNK1CAI, 86, 10, false);
    private final Field f35_ACCTYPL = Field.binary(s_BNK1CAI, 96, 4, 0, true, false);
    private final Field f38_ACCTYPA = Field.alphanumeric(s_BNK1CAI, 98, 1, false);
    private final Field f40_ACCTYPI = Field.alphanumeric(s_BNK1CAI, 104, 8, false);
    private final Field f41_INTRTL = Field.binary(s_BNK1CAI, 112, 4, 0, true, false);
    private final Field f44_INTRTA = Field.alphanumeric(s_BNK1CAI, 114, 1, false);
    private final Field f46_INTRTI = Field.alphanumeric(s_BNK1CAI, 120, 7, false);
    private final Field f47_OVERDRL = Field.binary(s_BNK1CAI, 127, 4, 0, true, false);
    private final Field f50_OVERDRA = Field.alphanumeric(s_BNK1CAI, 129, 1, false);
    private final Field f52_OVERDRI = Field.alphanumeric(s_BNK1CAI, 135, 8, false);
    private final Field f53_ACCNOL = Field.binary(s_BNK1CAI, 143, 4, 0, true, false);
    private final Field f56_ACCNOA = Field.alphanumeric(s_BNK1CAI, 145, 1, false);
    private final Field f58_ACCNOI = Field.alphanumeric(s_BNK1CAI, 151, 8, false);
    private final Field f59_SRTCDL = Field.binary(s_BNK1CAI, 159, 4, 0, true, false);
    private final Field f62_SRTCDA = Field.alphanumeric(s_BNK1CAI, 161, 1, false);
    private final Field f64_SRTCDI = Field.alphanumeric(s_BNK1CAI, 167, 6, false);
    private final Field f65_OPENDDL = Field.binary(s_BNK1CAI, 173, 4, 0, true, false);
    private final Field f68_OPENDDA = Field.alphanumeric(s_BNK1CAI, 175, 1, false);
    private final Field f70_OPENDDI = Field.alphanumeric(s_BNK1CAI, 181, 2, false);
    private final Field f71_OPENMML = Field.binary(s_BNK1CAI, 183, 4, 0, true, false);
    private final Field f74_OPENMMA = Field.alphanumeric(s_BNK1CAI, 185, 1, false);
    private final Field f76_OPENMMI = Field.alphanumeric(s_BNK1CAI, 191, 2, false);
    private final Field f77_OPENYYL = Field.binary(s_BNK1CAI, 193, 4, 0, true, false);
    private final Field f80_OPENYYA = Field.alphanumeric(s_BNK1CAI, 195, 1, false);
    private final Field f82_OPENYYI = Field.alphanumeric(s_BNK1CAI, 201, 4, false);
    private final Field f83_LSTMDDL = Field.binary(s_BNK1CAI, 205, 4, 0, true, false);
    private final Field f86_LSTMDDA = Field.alphanumeric(s_BNK1CAI, 207, 1, false);
    private final Field f88_LSTMDDI = Field.alphanumeric(s_BNK1CAI, 213, 2, false);
    private final Field f89_LSTMMML = Field.binary(s_BNK1CAI, 215, 4, 0, true, false);
    private final Field f92_LSTMMMA = Field.alphanumeric(s_BNK1CAI, 217, 1, false);
    private final Field f94_LSTMMMI = Field.alphanumeric(s_BNK1CAI, 223, 2, false);
    private final Field f95_LSTMYYL = Field.binary(s_BNK1CAI, 225, 4, 0, true, false);
    private final Field f98_LSTMYYA = Field.alphanumeric(s_BNK1CAI, 227, 1, false);
    private final Field f100_LSTMYYI = Field.alphanumeric(s_BNK1CAI, 233, 4, false);
    private final Field f101_NSTMTDDL = Field.binary(s_BNK1CAI, 237, 4, 0, true, false);
    private final Field f104_NSTMTDDA = Field.alphanumeric(s_BNK1CAI, 239, 1, false);
    private final Field f106_NSTMTDDI = Field.alphanumeric(s_BNK1CAI, 245, 2, false);
    private final Field f107_NSTMTMML = Field.binary(s_BNK1CAI, 247, 4, 0, true, false);
    private final Field f110_NSTMTMMA = Field.alphanumeric(s_BNK1CAI, 249, 1, false);
    private final Field f112_NSTMTMMI = Field.alphanumeric(s_BNK1CAI, 255, 2, false);
    private final Field f113_NSTMTYYL = Field.binary(s_BNK1CAI, 257, 4, 0, true, false);
    private final Field f116_NSTMTYYA = Field.alphanumeric(s_BNK1CAI, 259, 1, false);
    private final Field f118_NSTMTYYI = Field.alphanumeric(s_BNK1CAI, 265, 4, false);
    private final Field f119_AVAILL = Field.binary(s_BNK1CAI, 269, 4, 0, true, false);
    private final Field f122_AVAILA = Field.alphanumeric(s_BNK1CAI, 271, 1, false);
    private final Field f124_AVAILI = Field.alphanumeric(s_BNK1CAI, 277, 14, false);
    private final Field f125_ACTBALL = Field.binary(s_BNK1CAI, 291, 4, 0, true, false);
    private final Field f128_ACTBALA = Field.alphanumeric(s_BNK1CAI, 293, 1, false);
    private final Field f130_ACTBALI = Field.alphanumeric(s_BNK1CAI, 299, 14, false);
    private final Field f131_MESSAGEL = Field.binary(s_BNK1CAI, 313, 4, 0, true, false);
    private final Field f134_MESSAGEA = Field.alphanumeric(s_BNK1CAI, 315, 1, false);
    private final Field f136_MESSAGEI = Field.alphanumeric(s_BNK1CAI, 321, 79, false);
    private final Field f137_DUMMYL = Field.binary(s_BNK1CAI, 400, 4, 0, true, false);
    private final Field f140_DUMMYA = Field.alphanumeric(s_BNK1CAI, 402, 1, false);
    private final Field f142_DUMMYI = Field.alphanumeric(s_BNK1CAI, 408, 1, false);
    private final Field f143_BNK1CAO = Field.group(s_BNK1CAI, 0, 409);
    private final Field f146_COMPANYC = Field.alphanumeric(s_BNK1CAI, 15, 1, false);
    private final Field f148_COMPANYH = Field.alphanumeric(s_BNK1CAI, 17, 1, false);
    private final Field f151_COMPANYO = Field.alphanumeric(s_BNK1CAI, 20, 58, false);
    private final Field f153_CUSTNOC = Field.alphanumeric(s_BNK1CAI, 81, 1, false);
    private final Field f155_CUSTNOH = Field.alphanumeric(s_BNK1CAI, 83, 1, false);
    private final Field f158_CUSTNOO = Field.alphanumeric(s_BNK1CAI, 86, 10, false);
    private final Field f160_ACCTYPC = Field.alphanumeric(s_BNK1CAI, 99, 1, false);
    private final Field f162_ACCTYPH = Field.alphanumeric(s_BNK1CAI, 101, 1, false);
    private final Field f165_ACCTYPO = Field.alphanumeric(s_BNK1CAI, 104, 8, false);
    private final Field f167_INTRTC = Field.alphanumeric(s_BNK1CAI, 115, 1, false);
    private final Field f169_INTRTH = Field.alphanumeric(s_BNK1CAI, 117, 1, false);
    private final Field f172_INTRTO = Field.alphanumeric(s_BNK1CAI, 120, 7, false);
    private final Field f174_OVERDRC = Field.alphanumeric(s_BNK1CAI, 130, 1, false);
    private final Field f176_OVERDRH = Field.alphanumeric(s_BNK1CAI, 132, 1, false);
    private final Field f179_OVERDRO = Field.alphanumeric(s_BNK1CAI, 135, 8, false);
    private final Field f181_ACCNOC = Field.alphanumeric(s_BNK1CAI, 146, 1, false);
    private final Field f183_ACCNOH = Field.alphanumeric(s_BNK1CAI, 148, 1, false);
    private final Field f186_ACCNOO = Field.alphanumeric(s_BNK1CAI, 151, 8, false);
    private final Field f188_SRTCDC = Field.alphanumeric(s_BNK1CAI, 162, 1, false);
    private final Field f190_SRTCDH = Field.alphanumeric(s_BNK1CAI, 164, 1, false);
    private final Field f193_SRTCDO = Field.alphanumeric(s_BNK1CAI, 167, 6, false);
    private final Field f195_OPENDDC = Field.alphanumeric(s_BNK1CAI, 176, 1, false);
    private final Field f197_OPENDDH = Field.alphanumeric(s_BNK1CAI, 178, 1, false);
    private final Field f200_OPENDDO = Field.alphanumeric(s_BNK1CAI, 181, 2, false);
    private final Field f202_OPENMMC = Field.alphanumeric(s_BNK1CAI, 186, 1, false);
    private final Field f204_OPENMMH = Field.alphanumeric(s_BNK1CAI, 188, 1, false);
    private final Field f207_OPENMMO = Field.alphanumeric(s_BNK1CAI, 191, 2, false);
    private final Field f209_OPENYYC = Field.alphanumeric(s_BNK1CAI, 196, 1, false);
    private final Field f211_OPENYYH = Field.alphanumeric(s_BNK1CAI, 198, 1, false);
    private final Field f214_OPENYYO = Field.alphanumeric(s_BNK1CAI, 201, 4, false);
    private final Field f216_LSTMDDC = Field.alphanumeric(s_BNK1CAI, 208, 1, false);
    private final Field f218_LSTMDDH = Field.alphanumeric(s_BNK1CAI, 210, 1, false);
    private final Field f221_LSTMDDO = Field.alphanumeric(s_BNK1CAI, 213, 2, false);
    private final Field f223_LSTMMMC = Field.alphanumeric(s_BNK1CAI, 218, 1, false);
    private final Field f225_LSTMMMH = Field.alphanumeric(s_BNK1CAI, 220, 1, false);
    private final Field f228_LSTMMMO = Field.alphanumeric(s_BNK1CAI, 223, 2, false);
    private final Field f230_LSTMYYC = Field.alphanumeric(s_BNK1CAI, 228, 1, false);
    private final Field f232_LSTMYYH = Field.alphanumeric(s_BNK1CAI, 230, 1, false);
    private final Field f235_LSTMYYO = Field.alphanumeric(s_BNK1CAI, 233, 4, false);
    private final Field f237_NSTMTDDC = Field.alphanumeric(s_BNK1CAI, 240, 1, false);
    private final Field f239_NSTMTDDH = Field.alphanumeric(s_BNK1CAI, 242, 1, false);
    private final Field f242_NSTMTDDO = Field.alphanumeric(s_BNK1CAI, 245, 2, false);
    private final Field f244_NSTMTMMC = Field.alphanumeric(s_BNK1CAI, 250, 1, false);
    private final Field f246_NSTMTMMH = Field.alphanumeric(s_BNK1CAI, 252, 1, false);
    private final Field f249_NSTMTMMO = Field.alphanumeric(s_BNK1CAI, 255, 2, false);
    private final Field f251_NSTMTYYC = Field.alphanumeric(s_BNK1CAI, 260, 1, false);
    private final Field f253_NSTMTYYH = Field.alphanumeric(s_BNK1CAI, 262, 1, false);
    private final Field f256_NSTMTYYO = Field.alphanumeric(s_BNK1CAI, 265, 4, false);
    private final Field f258_AVAILC = Field.alphanumeric(s_BNK1CAI, 272, 1, false);
    private final Field f260_AVAILH = Field.alphanumeric(s_BNK1CAI, 274, 1, false);
    private final Field f263_AVAILO = Field.alphanumeric(s_BNK1CAI, 277, 14, false);
    private final Field f265_ACTBALC = Field.alphanumeric(s_BNK1CAI, 294, 1, false);
    private final Field f267_ACTBALH = Field.alphanumeric(s_BNK1CAI, 296, 1, false);
    private final Field f270_ACTBALO = Field.alphanumeric(s_BNK1CAI, 299, 14, false);
    private final Field f272_MESSAGEC = Field.alphanumeric(s_BNK1CAI, 316, 1, false);
    private final Field f274_MESSAGEH = Field.alphanumeric(s_BNK1CAI, 318, 1, false);
    private final Field f277_MESSAGEO = Field.alphanumeric(s_BNK1CAI, 321, 79, false);
    private final Field f279_DUMMYC = Field.alphanumeric(s_BNK1CAI, 403, 1, false);
    private final Field f281_DUMMYH = Field.alphanumeric(s_BNK1CAI, 405, 1, false);
    private final Field f284_DUMMYO = Field.alphanumeric(s_BNK1CAI, 408, 1, false);
    private final Field f285_DFHAID = Field.group(s_DFHAID, 0, 36);
    private final Field f286_DFHNULL = Field.alphanumeric(s_DFHAID, 0, 1, false);
    private final Field f287_DFHENTER = Field.alphanumeric(s_DFHAID, 1, 1, false);
    private final Field f288_DFHCLEAR = Field.alphanumeric(s_DFHAID, 2, 1, false);
    private final Field f289_DFHCLRP = Field.alphanumeric(s_DFHAID, 3, 1, false);
    private final Field f290_DFHPEN = Field.alphanumeric(s_DFHAID, 4, 1, false);
    private final Field f291_DFHOPID = Field.alphanumeric(s_DFHAID, 5, 1, false);
    private final Field f292_DFHMSRE = Field.alphanumeric(s_DFHAID, 6, 1, false);
    private final Field f293_DFHSTRF = Field.alphanumeric(s_DFHAID, 7, 1, false);
    private final Field f294_DFHTRIG = Field.alphanumeric(s_DFHAID, 8, 1, false);
    private final Field f295_DFHPA1 = Field.alphanumeric(s_DFHAID, 9, 1, false);
    private final Field f296_DFHPA2 = Field.alphanumeric(s_DFHAID, 10, 1, false);
    private final Field f297_DFHPA3 = Field.alphanumeric(s_DFHAID, 11, 1, false);
    private final Field f298_DFHPF1 = Field.alphanumeric(s_DFHAID, 12, 1, false);
    private final Field f299_DFHPF2 = Field.alphanumeric(s_DFHAID, 13, 1, false);
    private final Field f300_DFHPF3 = Field.alphanumeric(s_DFHAID, 14, 1, false);
    private final Field f301_DFHPF4 = Field.alphanumeric(s_DFHAID, 15, 1, false);
    private final Field f302_DFHPF5 = Field.alphanumeric(s_DFHAID, 16, 1, false);
    private final Field f303_DFHPF6 = Field.alphanumeric(s_DFHAID, 17, 1, false);
    private final Field f304_DFHPF7 = Field.alphanumeric(s_DFHAID, 18, 1, false);
    private final Field f305_DFHPF8 = Field.alphanumeric(s_DFHAID, 19, 1, false);
    private final Field f306_DFHPF9 = Field.alphanumeric(s_DFHAID, 20, 1, false);
    private final Field f307_DFHPF10 = Field.alphanumeric(s_DFHAID, 21, 1, false);
    private final Field f308_DFHPF11 = Field.alphanumeric(s_DFHAID, 22, 1, false);
    private final Field f309_DFHPF12 = Field.alphanumeric(s_DFHAID, 23, 1, false);
    private final Field f310_DFHPF13 = Field.alphanumeric(s_DFHAID, 24, 1, false);
    private final Field f311_DFHPF14 = Field.alphanumeric(s_DFHAID, 25, 1, false);
    private final Field f312_DFHPF15 = Field.alphanumeric(s_DFHAID, 26, 1, false);
    private final Field f313_DFHPF16 = Field.alphanumeric(s_DFHAID, 27, 1, false);
    private final Field f314_DFHPF17 = Field.alphanumeric(s_DFHAID, 28, 1, false);
    private final Field f315_DFHPF18 = Field.alphanumeric(s_DFHAID, 29, 1, false);
    private final Field f316_DFHPF19 = Field.alphanumeric(s_DFHAID, 30, 1, false);
    private final Field f317_DFHPF20 = Field.alphanumeric(s_DFHAID, 31, 1, false);
    private final Field f318_DFHPF21 = Field.alphanumeric(s_DFHAID, 32, 1, false);
    private final Field f319_DFHPF22 = Field.alphanumeric(s_DFHAID, 33, 1, false);
    private final Field f320_DFHPF23 = Field.alphanumeric(s_DFHAID, 34, 1, false);
    private final Field f321_DFHPF24 = Field.alphanumeric(s_DFHAID, 35, 1, false);
    private final Field f326_WS_COMM_AREA = Field.group(s_WS_COMM_AREA, 0, 32);
    private final Field f327_WS_COMM_CUSTNO = Field.zoned(s_WS_COMM_AREA, 0, 10, 0, false, false, false);
    private final Field f329_WS_COMM_INTRT = Field.zoned(s_WS_COMM_AREA, 18, 6, 2, false, false, false);
    private final Field f330_WS_COMM_OVERDR = Field.zoned(s_WS_COMM_AREA, 24, 8, 0, false, false, false);
    private final Field f345_INTRTI_COMP_1 = Field.hfp(s_INTRTI_COMP_1, 0, false);
    private final Field f346_INTRT_PIC9 = Field.numericEdited(s_INTRT_PIC9, 0, 7, "9999.99", false);
    private final Field f347_WS_NUM_COUNT_POINT = Field.binary(s_WS_NUM_COUNT_POINT, 0, 8, 0, true, false);
    private final Field f348_WS_NUM_COUNT_TOTAL = Field.binary(s_WS_NUM_COUNT_TOTAL, 0, 8, 0, true, false);
    private final Field f349_WS_REVERSE = Field.alphanumeric(s_WS_REVERSE, 0, 8, false);
    private final Field f350_SUBPGM_PARMS = Field.group(s_SUBPGM_PARMS, 0, 100);
    private final Field f351_SUBPGM_EYECATCHER = Field.alphanumeric(s_SUBPGM_PARMS, 0, 4, false);
    private final Field f352_SUBPGM_CUSTNO = Field.zoned(s_SUBPGM_PARMS, 4, 10, 0, false, false, false);
    private final Field f354_SUBPGM_SORTCODE = Field.zoned(s_SUBPGM_PARMS, 14, 6, 0, false, false, false);
    private final Field f355_SUBPGM_NUMBER = Field.zoned(s_SUBPGM_PARMS, 20, 8, 0, false, false, false);
    private final Field f356_SUBPGM_ACC_TYPE = Field.alphanumeric(s_SUBPGM_PARMS, 28, 8, false);
    private final Field f357_SUBPGM_INT_RT = Field.zoned(s_SUBPGM_PARMS, 36, 6, 2, false, false, false);
    private final Field f358_SUBPGM_OPENED = Field.zoned(s_SUBPGM_PARMS, 42, 8, 0, false, false, false);
    private final Field f359_SUBPGM_OVERDR_LIM = Field.zoned(s_SUBPGM_PARMS, 50, 8, 0, false, false, false);
    private final Field f360_SUBPGM_LAST_STMT_DT = Field.zoned(s_SUBPGM_PARMS, 58, 8, 0, false, false, false);
    private final Field f361_SUBPGM_NEXT_STMT_DT = Field.zoned(s_SUBPGM_PARMS, 66, 8, 0, false, false, false);
    private final Field f362_SUBPGM_AVAIL_BAL = Field.zoned(s_SUBPGM_PARMS, 74, 12, 2, true, false, false);
    private final Field f363_SUBPGM_ACT_BAL = Field.zoned(s_SUBPGM_PARMS, 86, 12, 2, true, false, false);
    private final Field f364_SUBPGM_SUCCESS = Field.alphanumeric(s_SUBPGM_PARMS, 98, 1, false);
    private final Field f365_SUBPGM_FAIL_CODE = Field.alphanumeric(s_SUBPGM_PARMS, 99, 1, false);
    private final Field f367_AVAILABLE_BALANCE_DISPLAY = Field.numericEdited(s_AVAILABLE_BALANCE_DISPLAY, 0, 14, "+9999999999.99", false);
    private final Field f368_ACTUAL_BALANCE_DISPLAY = Field.numericEdited(s_ACTUAL_BALANCE_DISPLAY, 0, 14, "+9999999999.99", false);
    private final Field f369_WS_U_TIME = Field.packed(s_WS_U_TIME, 0, 15, 0, true);
    private final Field f370_WS_ORIG_DATE = Field.alphanumeric(s_WS_ORIG_DATE, 0, 10, false);
    private final Field f384_WS_TIME_NOW = Field.zoned(s_WS_TIME_DATA, 0, 6, 0, false, false, false);
    private final Field f386_WS_TIME_NOW_GRP_HH = Field.zoned(s_WS_TIME_DATA, 0, 2, 0, false, false, false);
    private final Field f387_WS_TIME_NOW_GRP_MM = Field.zoned(s_WS_TIME_DATA, 2, 2, 0, false, false, false);
    private final Field f390_ABNDINFO_REC = Field.group(s_ABNDINFO_REC, 0, 681);
    private final Field f392_ABND_UTIME_KEY = Field.packed(s_ABNDINFO_REC, 0, 15, 0, true);
    private final Field f393_ABND_TASKNO_KEY = Field.zoned(s_ABNDINFO_REC, 8, 4, 0, false, false, false);
    private final Field f394_ABND_APPLID = Field.alphanumeric(s_ABNDINFO_REC, 12, 8, false);
    private final Field f395_ABND_TRANID = Field.alphanumeric(s_ABNDINFO_REC, 20, 4, false);
    private final Field f396_ABND_DATE = Field.alphanumeric(s_ABNDINFO_REC, 24, 10, false);
    private final Field f397_ABND_TIME = Field.alphanumeric(s_ABNDINFO_REC, 34, 8, false);
    private final Field f398_ABND_CODE = Field.alphanumeric(s_ABNDINFO_REC, 42, 4, false);
    private final Field f399_ABND_PROGRAM = Field.alphanumeric(s_ABNDINFO_REC, 46, 8, false);
    private final Field f400_ABND_RESPCODE = Field.zoned(s_ABNDINFO_REC, 54, 8, 0, true, true, true);
    private final Field f401_ABND_RESP2CODE = Field.zoned(s_ABNDINFO_REC, 63, 8, 0, true, true, true);
    private final Field f402_ABND_SQLCODE = Field.zoned(s_ABNDINFO_REC, 72, 8, 0, true, true, true);
    private final Field f403_ABND_FREEFORM = Field.alphanumeric(s_ABNDINFO_REC, 81, 600, false);
    private final Field f410_EIBTIME = Field.packed(s_DFHEIBLK, 0, 7, 0, true);
    private final Field f411_EIBDATE = Field.packed(s_DFHEIBLK, 4, 7, 0, true);
    private final Field f412_EIBTRNID = Field.alphanumeric(s_DFHEIBLK, 8, 4, false);
    private final Field f413_EIBTASKN = Field.packed(s_DFHEIBLK, 12, 7, 0, true);
    private final Field f414_EIBTRMID = Field.alphanumeric(s_DFHEIBLK, 16, 4, false);
    private final Field f417_EIBCALEN = Field.binary(s_DFHEIBLK, 24, 4, 0, true, false);
    private final Field f418_EIBAID = Field.alphanumeric(s_DFHEIBLK, 26, 1, false);
    private final Field f438_EIBRESP = Field.binary(s_DFHEIBLK, 76, 8, 0, true, false);
    private final Field f439_EIBRESP2 = Field.binary(s_DFHEIBLK, 80, 8, 0, true, false);
    private final Field f441_GG_RETURN_CODE = Field.binary(s_GG_RETURN_CODE, 0, 4, 0, true, false);
    private long f2_WS_CICS_RESP;  // WS-CICS-RESP PIC S9(8) BINARY
    private long f3_WS_CICS_RESP2;  // WS-CICS-RESP2 PIC S9(8) BINARY
    private String f6_WS_CICS_FAIL_MSG;  // WS-CICS-FAIL-MSG PIC X(70)
    private String f13_VALID_DATA_SW;  // VALID-DATA-SW PIC X
    private String f15_SEND_FLAG;  // SEND-FLAG PIC X
    private BigDecimal f17_ACTION_NUM;  // ACTION-NUM PIC 9 DISPLAY
    private long f19_RESPONSE_CODE;  // RESPONSE-CODE PIC S9(8) BINARY
    private String f20_COMMUNICATION_AREA;  // COMMUNICATION-AREA PIC X
    private BigDecimal f323_COMM_DOB_SPLIT_DD;  // COMM-DOB-SPLIT-DD PIC 99 DISPLAY
    private BigDecimal f324_COMM_DOB_SPLIT_MM;  // COMM-DOB-SPLIT-MM PIC 99 DISPLAY
    private BigDecimal f325_COMM_DOB_SPLIT_YYYY;  // COMM-DOB-SPLIT-YYYY PIC 9999 DISPLAY
    private String f328_WS_COMM_ACCTYPE;  // WS-COMM-ACCTYPE PIC X(8)
    private String f366_COMPANY_NAME_FULL;  // COMPANY-NAME-FULL PIC X(32)
    private String f378_WS_ORIG_DATE_DD_X;  // WS-ORIG-DATE-DD-X PIC XX
    private String f380_WS_ORIG_DATE_MM_X;  // WS-ORIG-DATE-MM-X PIC XX
    private String f382_WS_ORIG_DATE_YYYY_X;  // WS-ORIG-DATE-YYYY-X PIC X(4)
    private String f389_WS_ABEND_PGM;  // WS-ABEND-PGM PIC X(8)
    /** WS-COMM-AREA's bytes, its typed fields written into them first. */
    private Field pack_f326_WS_COMM_AREA() {
        Cobol.putText(Field.alphanumeric(s_WS_COMM_AREA, 10, 8, false), f328_WS_COMM_ACCTYPE, CS);
        return f326_WS_COMM_AREA;
    }

    /** WS-COMM-AREA's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_f326_WS_COMM_AREA() {
        f328_WS_COMM_ACCTYPE = Cobol.text(Field.alphanumeric(s_WS_COMM_AREA, 10, 8, false), CS);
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
    private static final Charset REGION = DetCics.region("IBM037");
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
            java.util.Map.entry("CAD999", 14),
            java.util.Map.entry("CAD010", 13),
            java.util.Map.entry("CRE-ACC-DATA", 12),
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


    private final DatasetResolver datasets;
    private final CobolFiles files;
    private final MainframeClock clock;

    public Bnk1cacService(DatasetResolver datasets, CobolFiles files, MainframeClock clock) {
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
        System.arraycopy(IMAGE_s_BNK1CAI, 0, s_BNK1CAI.bytes, 0, IMAGE_s_BNK1CAI.length);
        System.arraycopy(IMAGE_s_DFHAID, 0, s_DFHAID.bytes, 0, IMAGE_s_DFHAID.length);
        System.arraycopy(IMAGE_s_COMM_DOB_SPLIT, 0, s_COMM_DOB_SPLIT.bytes, 0, IMAGE_s_COMM_DOB_SPLIT.length);
        System.arraycopy(IMAGE_s_WS_COMM_AREA, 0, s_WS_COMM_AREA.bytes, 0, IMAGE_s_WS_COMM_AREA.length);
        System.arraycopy(IMAGE_s_DATE_REFORMED, 0, s_DATE_REFORMED.bytes, 0, IMAGE_s_DATE_REFORMED.length);
        System.arraycopy(IMAGE_s_MORE_STRING_CONVS, 0, s_MORE_STRING_CONVS.bytes, 0, IMAGE_s_MORE_STRING_CONVS.length);
        System.arraycopy(IMAGE_s_INTRTI_COMP_1, 0, s_INTRTI_COMP_1.bytes, 0, IMAGE_s_INTRTI_COMP_1.length);
        System.arraycopy(IMAGE_s_INTRT_PIC9, 0, s_INTRT_PIC9.bytes, 0, IMAGE_s_INTRT_PIC9.length);
        System.arraycopy(IMAGE_s_WS_NUM_COUNT_POINT, 0, s_WS_NUM_COUNT_POINT.bytes, 0, IMAGE_s_WS_NUM_COUNT_POINT.length);
        System.arraycopy(IMAGE_s_WS_NUM_COUNT_TOTAL, 0, s_WS_NUM_COUNT_TOTAL.bytes, 0, IMAGE_s_WS_NUM_COUNT_TOTAL.length);
        System.arraycopy(IMAGE_s_WS_REVERSE, 0, s_WS_REVERSE.bytes, 0, IMAGE_s_WS_REVERSE.length);
        System.arraycopy(IMAGE_s_SUBPGM_PARMS, 0, s_SUBPGM_PARMS.bytes, 0, IMAGE_s_SUBPGM_PARMS.length);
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
        f323_COMM_DOB_SPLIT_DD = new BigDecimal("0");
        f324_COMM_DOB_SPLIT_MM = new BigDecimal("0");
        f325_COMM_DOB_SPLIT_YYYY = new BigDecimal("0");
        f328_WS_COMM_ACCTYPE = "        ";
        f366_COMPANY_NAME_FULL = "                                ";
        f378_WS_ORIG_DATE_DD_X = "  ";
        f380_WS_ORIG_DATE_MM_X = "  ";
        f382_WS_ORIG_DATE_YYYY_X = "    ";
        f389_WS_ABEND_PGM = "ABNDPROC";
        Cobol.moveFigurative(Figurative.ZEROS, f346_INTRT_PIC9, CS);
        Cobol.moveFigurative(Figurative.ZEROS, f367_AVAILABLE_BALANCE_DISPLAY, CS);
        Cobol.moveFigurative(Figurative.ZEROS, f368_ACTUAL_BALANCE_DISPLAY, CS);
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
        return Cobol.num(f441_GG_RETURN_CODE, CS).intValue();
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
            Cobol.move(task.transid(), f412_EIBTRNID, CS);
            Cobol.move(task.termid() == null ? "" : task.termid(), f414_EIBTRMID, CS);
            Cobol.store(f413_EIBTASKN, BigDecimal.valueOf(task.taskNumber()), false, CS);
            java.time.LocalDateTime now = task.now();
            Cobol.store(f411_EIBDATE, BigDecimal.valueOf((now.getYear() - 1900) * 1000L + now.getDayOfYear()), false, CS);
            Cobol.store(f410_EIBTIME, BigDecimal.valueOf(now.getHour() * 10000L + now.getMinute() * 100L + now.getSecond()), false, CS);
            switch (task.aid() == null ? "" : task.aid()) {
                case "NULL" -> Cobol.move(f286_DFHNULL, f418_EIBAID, CS);
                case "ENTER" -> Cobol.move(f287_DFHENTER, f418_EIBAID, CS);
                case "CLEAR" -> Cobol.move(f288_DFHCLEAR, f418_EIBAID, CS);
                case "CLRP" -> Cobol.move(f289_DFHCLRP, f418_EIBAID, CS);
                case "PEN" -> Cobol.move(f290_DFHPEN, f418_EIBAID, CS);
                case "OPID" -> Cobol.move(f291_DFHOPID, f418_EIBAID, CS);
                case "MSRE" -> Cobol.move(f292_DFHMSRE, f418_EIBAID, CS);
                case "STRF" -> Cobol.move(f293_DFHSTRF, f418_EIBAID, CS);
                case "TRIG" -> Cobol.move(f294_DFHTRIG, f418_EIBAID, CS);
                case "PA1" -> Cobol.move(f295_DFHPA1, f418_EIBAID, CS);
                case "PA2" -> Cobol.move(f296_DFHPA2, f418_EIBAID, CS);
                case "PA3" -> Cobol.move(f297_DFHPA3, f418_EIBAID, CS);
                case "PF1" -> Cobol.move(f298_DFHPF1, f418_EIBAID, CS);
                case "PF2" -> Cobol.move(f299_DFHPF2, f418_EIBAID, CS);
                case "PF3" -> Cobol.move(f300_DFHPF3, f418_EIBAID, CS);
                case "PF4" -> Cobol.move(f301_DFHPF4, f418_EIBAID, CS);
                case "PF5" -> Cobol.move(f302_DFHPF5, f418_EIBAID, CS);
                case "PF6" -> Cobol.move(f303_DFHPF6, f418_EIBAID, CS);
                case "PF7" -> Cobol.move(f304_DFHPF7, f418_EIBAID, CS);
                case "PF8" -> Cobol.move(f305_DFHPF8, f418_EIBAID, CS);
                case "PF9" -> Cobol.move(f306_DFHPF9, f418_EIBAID, CS);
                case "PF10" -> Cobol.move(f307_DFHPF10, f418_EIBAID, CS);
                case "PF11" -> Cobol.move(f308_DFHPF11, f418_EIBAID, CS);
                case "PF12" -> Cobol.move(f309_DFHPF12, f418_EIBAID, CS);
                case "PF13" -> Cobol.move(f310_DFHPF13, f418_EIBAID, CS);
                case "PF14" -> Cobol.move(f311_DFHPF14, f418_EIBAID, CS);
                case "PF15" -> Cobol.move(f312_DFHPF15, f418_EIBAID, CS);
                case "PF16" -> Cobol.move(f313_DFHPF16, f418_EIBAID, CS);
                case "PF17" -> Cobol.move(f314_DFHPF17, f418_EIBAID, CS);
                case "PF18" -> Cobol.move(f315_DFHPF18, f418_EIBAID, CS);
                case "PF19" -> Cobol.move(f316_DFHPF19, f418_EIBAID, CS);
                case "PF20" -> Cobol.move(f317_DFHPF20, f418_EIBAID, CS);
                case "PF21" -> Cobol.move(f318_DFHPF21, f418_EIBAID, CS);
                case "PF22" -> Cobol.move(f319_DFHPF22, f418_EIBAID, CS);
                case "PF23" -> Cobol.move(f320_DFHPF23, f418_EIBAID, CS);
                case "PF24" -> Cobol.move(f321_DFHPF24, f418_EIBAID, CS);
                default -> { }
            }
            Object ca = task.hasCommarea() ? task.commarea(Object.class) : null;
            int calen = 0;
            if (ca instanceof Bnk1cacWsCommArea x) {
                in_Bnk1cacWsCommArea(x, s_DFHCOMMAREA, 0);
                caBack = () -> fill_Bnk1cacWsCommArea(x, s_DFHCOMMAREA, 0);
                calen = DetCics.eibCalen(task, 32);
            } else if (ca instanceof AbndprocDfhcommarea x) {
                in_AbndprocDfhcommarea(x, s_DFHCOMMAREA, 0);
                caBack = () -> fill_AbndprocDfhcommarea(x, s_DFHCOMMAREA, 0);
                calen = DetCics.eibCalen(task, 681);
            } else if (ca instanceof CreaccDfhcommarea x) {
                in_CreaccDfhcommarea(x, s_DFHCOMMAREA, 0);
                caBack = () -> fill_CreaccDfhcommarea(x, s_DFHCOMMAREA, 0);
                calen = DetCics.eibCalen(task, 100);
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
            Cobol.store(f417_EIBCALEN, BigDecimal.valueOf(calen), false, CS);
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

    public Bnk1cacWsCommArea handleTransaction(String transid, Bnk1cacWsCommArea request) {
        CicsTask.Region region = CicsTask.region();
        CicsTask task = region.transaction(transid, request);
        region.run(task, "BNK1CAC", this::runTask);
        return task.returned(Bnk1cacWsCommArea.class);
    }

    public Bnk1cacWsCommArea handleTransaction(String transid, Bnk1cacWsCommArea request, byte[] area) {
        CicsTask.Region region = CicsTask.region();
        CicsTask task = region.transaction(transid, request, area);
        region.run(task, "BNK1CAC", this::runTask);
        lastAnswerBytes = task.returnedBytes();
        return task.returned(Bnk1cacWsCommArea.class);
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
            byte[] parmText = (parm == null ? "" : parm).getBytes(CS);
            s_DFHCOMMAREA.bytes[0] = (byte) (parmText.length >> 8);
            s_DFHCOMMAREA.bytes[1] = (byte) parmText.length;
            System.arraycopy(parmText, 0, s_DFHCOMMAREA.bytes, 2, Math.min(parmText.length, s_DFHCOMMAREA.bytes.length - 2));
            try {
                perform(0, 26);
            } catch (Goback g) {
                // the program ended
            }
            return Cobol.num(f441_GG_RETURN_CODE, CS).intValue();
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
        if ((Cobol.num(f417_EIBCALEN, CS).compareTo(BigDecimal.ZERO) == 0)) {
            // MOVE LOW-VALUE TO BNK1CAO
            Cobol.moveFigurative(Figurative.LOW_VALUES, f143_BNK1CAO, CS);
            // MOVE -1 TO CUSTNOL
            Cobol.move(DM1, f29_CUSTNOL, CS);
            // SET SEND-ERASE TO TRUE
            f15_SEND_FLAG = "1";
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f277_MESSAGEO, CS);
            // PERFORM SEND-MAP
            perform(15, 17);
        } else if ((((Cobol.compare(f418_EIBAID, f295_DFHPA1, CS) == 0 || Cobol.compare(f418_EIBAID, f296_DFHPA2, CS) == 0) || Cobol.compare(f418_EIBAID, f297_DFHPA3, CS) == 0))) {
            // CONTINUE
        } else if ((Cobol.compare(f418_EIBAID, f300_DFHPF3, CS) == 0)) {
            // EXEC CICS RETURN TRANSID('OMEN') IMMEDIATE RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
            int[] rr1 = task.returnImmediate("OMEN".strip(), null, null);
            if (rr1[0] == 0) { caBack.run(); throw new Goback(); }
            Cobol.store(f438_EIBRESP, BigDecimal.valueOf(rr1[0]), false, CS);
            Cobol.store(f439_EIBRESP2, BigDecimal.valueOf(rr1[1]), false, CS);
            f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(rr1[0]), 8, true, false, CS);
            f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(rr1[1]), 8, true, false, CS);
        } else if (((Cobol.compare(f418_EIBAID, f285_DFHAID, CS) == 0 || Cobol.compare(f418_EIBAID, f309_DFHPF12, CS) == 0))) {
            // PERFORM SEND-TERMINATION-MSG
            perform(18, 20);
            // EXEC CICS RETURN END-EXEC
            caBack.run();
            task.returnTransid(null, null);
            if (true) throw new Goback();
        } else if ((Cobol.compare(f418_EIBAID, f288_DFHCLEAR, CS) == 0)) {
            // EXEC CICS SEND CONTROL ERASE FREEKB END-EXEC
            task.sendControl(null, "ERASE", "FREEKB");
            Cobol.store(f438_EIBRESP, BigDecimal.valueOf(0), false, CS);
            Cobol.store(f439_EIBRESP2, BigDecimal.valueOf(0), false, CS);
            if (0 != 0) {
                int to = condition(DetCics.condition(0));
                if (to >= 0) return GOTO | to;
            }
            // EXEC CICS RETURN END-EXEC
            caBack.run();
            task.returnTransid(null, null);
            if (true) throw new Goback();
        } else if ((Cobol.compare(f418_EIBAID, f287_DFHENTER, CS) == 0)) {
            // PERFORM PROCESS-MAP
            perform(3, 5);
        } else if (true) {
            // MOVE LOW-VALUES TO BNK1CAO
            Cobol.moveFigurative(Figurative.LOW_VALUES, f143_BNK1CAO, CS);
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f277_MESSAGEO, CS);
            // MOVE 'Invalid key pressed.' TO MESSAGEO
            Cobol.move("Invalid key pressed.", f277_MESSAGEO, CS);
            // SET SEND-DATAONLY-ALARM TO TRUE
            f15_SEND_FLAG = "3";
            // PERFORM SEND-MAP
            perform(15, 17);
        }
        // IF EIBCALEN NOT = 0
        if (!(Cobol.num(f417_EIBCALEN, CS).compareTo(D0) == 0)) {
            // MOVE SUBPGM-CUSTNO TO WS-COMM-CUSTNO
            Cobol.move(f352_SUBPGM_CUSTNO, f327_WS_COMM_CUSTNO, CS);
            // MOVE SUBPGM-ACC-TYPE TO WS-COMM-ACCTYPE
            f328_WS_COMM_ACCTYPE = Cobol.moveText(f356_SUBPGM_ACC_TYPE, 8, CS);
            // MOVE SUBPGM-INT-RT TO WS-COMM-INTRT
            Cobol.move(f357_SUBPGM_INT_RT, f329_WS_COMM_INTRT, CS);
            // MOVE SUBPGM-OVERDR-LIM TO WS-COMM-OVERDR
            Cobol.move(f359_SUBPGM_OVERDR_LIM, f330_WS_COMM_OVERDR, CS);
        } else {
            // INITIALIZE WS-COMM-AREA
            pack_f326_WS_COMM_AREA();
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f326_WS_COMM_AREA.storage(), f326_WS_COMM_AREA.offset() + 0, 10, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f326_WS_COMM_AREA.storage(), f326_WS_COMM_AREA.offset() + 10, 8, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f326_WS_COMM_AREA.storage(), f326_WS_COMM_AREA.offset() + 18, 6, 2, false, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f326_WS_COMM_AREA.storage(), f326_WS_COMM_AREA.offset() + 24, 8, 0, false, false, false), CS);
            unpack_f326_WS_COMM_AREA();
        }
        // EXEC CICS RETURN TRANSID('OCAC') COMMAREA(WS-COMM-AREA) LENGTH(32) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
        pack_f326_WS_COMM_AREA();
        int[] rr2 = task.returnTransidResp("OCAC".strip(), out_Bnk1cacWsCommArea(f326_WS_COMM_AREA.storage(), f326_WS_COMM_AREA.offset()), 32, Cobol.commarea(f326_WS_COMM_AREA, 32).bytes);
        if (rr2[0] == 0) { caBack.run(); throw new Goback(); }
        Cobol.store(f438_EIBRESP, BigDecimal.valueOf(rr2[0]), false, CS);
        Cobol.store(f439_EIBRESP2, BigDecimal.valueOf(rr2[1]), false, CS);
        f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(rr2[0]), 8, true, false, CS);
        f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(rr2[1]), 8, true, false, CS);
        // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
        if (!(f2_WS_CICS_RESP == 0L)) {
            // INITIALIZE WS-FAIL-INFO
            pack_f4_WS_FAIL_INFO();
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 9, 70, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 85, 10, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 102, 10, 0, false, false, false), CS);
            unpack_f4_WS_FAIL_INFO();
            // MOVE 'BNK1CAC - A010 - RETURN TRANSID(OCAC) FAIL' TO WS-CICS-FAIL-MSG
            f6_WS_CICS_FAIL_MSG = "BNK1CAC - A010 - RETURN TRANSID(OCAC) FAIL                            ";
            // MOVE WS-CICS-RESP TO WS-CICS-RESP-DISP
            Cobol.move(BigDecimal.valueOf(f2_WS_CICS_RESP), f8_WS_CICS_RESP_DISP, CS);
            // MOVE WS-CICS-RESP2 TO WS-CICS-RESP2-DISP
            Cobol.move(BigDecimal.valueOf(f3_WS_CICS_RESP2), f10_WS_CICS_RESP2_DISP, CS);
            // INITIALIZE ABNDINFO-REC
            Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 12, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 20, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 24, 10, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 34, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 42, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 46, 8, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 81, 600, false), CS);
            // MOVE EIBRESP TO ABND-RESPCODE
            Cobol.move(f438_EIBRESP, f400_ABND_RESPCODE, CS);
            // MOVE EIBRESP2 TO ABND-RESP2CODE
            Cobol.move(f439_EIBRESP2, f401_ABND_RESP2CODE, CS);
            // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
            DetCics.putText(f394_ABND_APPLID, task.assignApplid(), CS);
            // MOVE EIBTASKN TO ABND-TASKNO-KEY
            Cobol.move(f413_EIBTASKN, f393_ABND_TASKNO_KEY, CS);
            // MOVE EIBTRNID TO ABND-TRANID
            Cobol.move(f412_EIBTRNID, f395_ABND_TRANID, CS);
            // PERFORM POPULATE-TIME-DATE
            perform(24, 26);
            // MOVE WS-ORIG-DATE TO ABND-DATE
            Cobol.move(f370_WS_ORIG_DATE, f396_ABND_DATE, CS);
            // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
            Cobol.string(f397_ABND_TIME, null, CS, Cobol.StringPart.size(f386_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f387_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f387_WS_TIME_NOW_GRP_MM));
            // MOVE WS-U-TIME TO ABND-UTIME-KEY
            Cobol.move(f369_WS_U_TIME, f392_ABND_UTIME_KEY, CS);
            // MOVE 'HBNK' TO ABND-CODE
            Cobol.move("HBNK", f398_ABND_CODE, CS);
            // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
            DetCics.putText(f399_ABND_PROGRAM, "BNK1CAC ", CS);
            // MOVE ZEROS TO ABND-SQLCODE
            Cobol.moveFigurative(Figurative.ZEROS, f402_ABND_SQLCODE, CS);
            // STRING 'A010- RETURN TRANSID(OCAC) ' DELIMITED BY SIZE, ' EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY SIZE, A
            Cobol.string(f403_ABND_FREEFORM, null, CS, Cobol.StringPart.size("A010- RETURN TRANSID(OCAC) ", CS), Cobol.StringPart.size(" EIBRESP=", CS), Cobol.StringPart.size(f400_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f401_ABND_RESP2CODE));
            // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
            Storage cw5 = Cobol.commarea(f390_ABNDINFO_REC, 681);
            AbndprocDfhcommarea ca4 = out_AbndprocDfhcommarea(Cobol.commarea(f390_ABNDINFO_REC, 681), 0);
            String lr3 = task.link(f389_WS_ABEND_PGM.strip(), ca4, 681, cw5.bytes);
            if ("NORMAL".equals(lr3)) {
                if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca4, cw5, 0); }
                Cobol.commareaBack(cw5, f390_ABNDINFO_REC);
            }
            String exit6 = task.abendExit();
            if (exit6 != null) return GOTO | paragraph(exit6);
            if (task.ended()) throw abended();
            Cobol.store(f438_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr3)), false, CS);
            Cobol.store(f439_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
            if (DetCics.resp(lr3) != 0) {
                int to = condition(DetCics.condition(DetCics.resp(lr3)));
                if (to >= 0) return GOTO | to;
            }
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
            // PERFORM CRE-ACC-DATA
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
        // EXEC CICS RECEIVE MAP('BNK1CA') MAPSET('BNK1CAM') INTO(BNK1CAI) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
        int[] planned10 = task.planned("RECEIVE-MAP", "BNK1CA");
        java.util.Optional<Bnk1caScreen> received7 = planned10[0] != 0 ? java.util.Optional.empty() : task.receive("BNK1CA", "BNK1CAM", Bnk1caScreen.class);
        int resp9 = planned10[0] != 0 ? planned10[0] : received7.isPresent() ? 0 : 36;
        if (received7.isPresent()) {
            java.util.Arrays.fill(f21_BNK1CAI.storage().bytes, f21_BNK1CAI.offset(), f21_BNK1CAI.offset() + f21_BNK1CAI.length(), (byte) 0);
            java.util.Map<String, String> typed8 = received7.get().screenValues();
            if (typed8.get("COMPANY") != null) {
                DetCics.typed(f28_COMPANYI, f23_COMPANYL, typed8.get("COMPANY"), CS);
            }
            if (typed8.get("CUSTNO") != null) {
                com.gitgalaxy.modernized.cobolrt.cics.DetJustify.place(f34_CUSTNOI, f29_CUSTNOL, typed8.get("CUSTNO"), CS, "RIGHT,ZERO");
            }
            if (typed8.get("ACCTYP") != null) {
                DetCics.typed(f40_ACCTYPI, f35_ACCTYPL, typed8.get("ACCTYP"), CS);
            }
            if (typed8.get("INTRT") != null) {
                com.gitgalaxy.modernized.cobolrt.cics.DetJustify.place(f46_INTRTI, f41_INTRTL, typed8.get("INTRT"), CS, "RIGHT,ZERO");
            }
            if (typed8.get("OVERDR") != null) {
                com.gitgalaxy.modernized.cobolrt.cics.DetJustify.place(f52_OVERDRI, f47_OVERDRL, typed8.get("OVERDR"), CS, "RIGHT");
            }
            if (typed8.get("ACCNO") != null) {
                DetCics.typed(f58_ACCNOI, f53_ACCNOL, typed8.get("ACCNO"), CS);
            }
            if (typed8.get("SRTCD") != null) {
                DetCics.typed(f64_SRTCDI, f59_SRTCDL, typed8.get("SRTCD"), CS);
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
            if (typed8.get("LSTMDD") != null) {
                DetCics.typed(f88_LSTMDDI, f83_LSTMDDL, typed8.get("LSTMDD"), CS);
            }
            if (typed8.get("LSTMMM") != null) {
                DetCics.typed(f94_LSTMMMI, f89_LSTMMML, typed8.get("LSTMMM"), CS);
            }
            if (typed8.get("LSTMYY") != null) {
                DetCics.typed(f100_LSTMYYI, f95_LSTMYYL, typed8.get("LSTMYY"), CS);
            }
            if (typed8.get("NSTMTDD") != null) {
                DetCics.typed(f106_NSTMTDDI, f101_NSTMTDDL, typed8.get("NSTMTDD"), CS);
            }
            if (typed8.get("NSTMTMM") != null) {
                DetCics.typed(f112_NSTMTMMI, f107_NSTMTMML, typed8.get("NSTMTMM"), CS);
            }
            if (typed8.get("NSTMTYY") != null) {
                DetCics.typed(f118_NSTMTYYI, f113_NSTMTYYL, typed8.get("NSTMTYY"), CS);
            }
            if (typed8.get("AVAIL") != null) {
                DetCics.typed(f124_AVAILI, f119_AVAILL, typed8.get("AVAIL"), CS);
            }
            if (typed8.get("ACTBAL") != null) {
                DetCics.typed(f130_ACTBALI, f125_ACTBALL, typed8.get("ACTBAL"), CS);
            }
            if (typed8.get("MESSAGE") != null) {
                DetCics.typed(f136_MESSAGEI, f131_MESSAGEL, typed8.get("MESSAGE"), CS);
            }
            if (typed8.get("DUMMY") != null) {
                DetCics.typed(f142_DUMMYI, f137_DUMMYL, typed8.get("DUMMY"), CS);
            }
        }
        Cobol.store(f438_EIBRESP, BigDecimal.valueOf(resp9), false, CS);
        Cobol.store(f439_EIBRESP2, BigDecimal.valueOf(0), false, CS);
        f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(resp9), 8, true, false, CS);
        f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(0), 8, true, false, CS);
        // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
        if (!(f2_WS_CICS_RESP == 0L)) {
            // INITIALIZE WS-FAIL-INFO
            pack_f4_WS_FAIL_INFO();
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 9, 70, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 85, 10, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 102, 10, 0, false, false, false), CS);
            unpack_f4_WS_FAIL_INFO();
            // MOVE 'BNK1CAC - RM010 - RECEIVE MAP FAIL ' TO WS-CICS-FAIL-MSG
            f6_WS_CICS_FAIL_MSG = "BNK1CAC - RM010 - RECEIVE MAP FAIL                                    ";
            // MOVE WS-CICS-RESP TO WS-CICS-RESP-DISP
            Cobol.move(BigDecimal.valueOf(f2_WS_CICS_RESP), f8_WS_CICS_RESP_DISP, CS);
            // MOVE WS-CICS-RESP2 TO WS-CICS-RESP2-DISP
            Cobol.move(BigDecimal.valueOf(f3_WS_CICS_RESP2), f10_WS_CICS_RESP2_DISP, CS);
            // INITIALIZE ABNDINFO-REC
            Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 12, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 20, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 24, 10, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 34, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 42, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 46, 8, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 81, 600, false), CS);
            // MOVE EIBRESP TO ABND-RESPCODE
            Cobol.move(f438_EIBRESP, f400_ABND_RESPCODE, CS);
            // MOVE EIBRESP2 TO ABND-RESP2CODE
            Cobol.move(f439_EIBRESP2, f401_ABND_RESP2CODE, CS);
            // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
            DetCics.putText(f394_ABND_APPLID, task.assignApplid(), CS);
            // MOVE EIBTASKN TO ABND-TASKNO-KEY
            Cobol.move(f413_EIBTASKN, f393_ABND_TASKNO_KEY, CS);
            // MOVE EIBTRNID TO ABND-TRANID
            Cobol.move(f412_EIBTRNID, f395_ABND_TRANID, CS);
            // PERFORM POPULATE-TIME-DATE
            perform(24, 26);
            // MOVE WS-ORIG-DATE TO ABND-DATE
            Cobol.move(f370_WS_ORIG_DATE, f396_ABND_DATE, CS);
            // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
            Cobol.string(f397_ABND_TIME, null, CS, Cobol.StringPart.size(f386_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f387_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f387_WS_TIME_NOW_GRP_MM));
            // MOVE WS-U-TIME TO ABND-UTIME-KEY
            Cobol.move(f369_WS_U_TIME, f392_ABND_UTIME_KEY, CS);
            // MOVE 'HBNK' TO ABND-CODE
            Cobol.move("HBNK", f398_ABND_CODE, CS);
            // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
            DetCics.putText(f399_ABND_PROGRAM, "BNK1CAC ", CS);
            // MOVE ZEROS TO ABND-SQLCODE
            Cobol.moveFigurative(Figurative.ZEROS, f402_ABND_SQLCODE, CS);
            // STRING 'RM010 - RECEIVE MAP FAIL ' DELIMITED BY SIZE, ' EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY SIZE, ABN
            Cobol.string(f403_ABND_FREEFORM, null, CS, Cobol.StringPart.size("RM010 - RECEIVE MAP FAIL ", CS), Cobol.StringPart.size(" EIBRESP=", CS), Cobol.StringPart.size(f400_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f401_ABND_RESP2CODE));
            // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
            Storage cw13 = Cobol.commarea(f390_ABNDINFO_REC, 681);
            AbndprocDfhcommarea ca12 = out_AbndprocDfhcommarea(Cobol.commarea(f390_ABNDINFO_REC, 681), 0);
            String lr11 = task.link(f389_WS_ABEND_PGM.strip(), ca12, 681, cw13.bytes);
            if ("NORMAL".equals(lr11)) {
                if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca12, cw13, 0); }
                Cobol.commareaBack(cw13, f390_ABNDINFO_REC);
            }
            String exit14 = task.abendExit();
            if (exit14 != null) return GOTO | paragraph(exit14);
            if (task.ended()) throw abended();
            Cobol.store(f438_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr11)), false, CS);
            Cobol.store(f439_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
            if (DetCics.resp(lr11) != 0) {
                int to = condition(DetCics.condition(DetCics.resp(lr11)));
                if (to >= 0) return GOTO | to;
            }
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
        // EXEC CICS BIF DEEDIT FIELD(CUSTNOI) END-EXEC
        int resp15 = CicsTask.deeditResp(f34_CUSTNOI.length());
        if (resp15 == 0) DetCics.deedit(f34_CUSTNOI, f34_CUSTNOI.length(), CS, REGION);
        Cobol.store(f438_EIBRESP, BigDecimal.valueOf(resp15), false, CS);
        Cobol.store(f439_EIBRESP2, BigDecimal.valueOf(0), false, CS);
        if (resp15 != 0) {
            int to = condition(DetCics.condition(resp15));
            if (to >= 0) return GOTO | to;
        }
        // IF CUSTNOL < 1 OR CUSTNOI = '__________'
        if ((Cobol.num(f29_CUSTNOL, CS).compareTo(D1) < 0 || Cobol.compare(f34_CUSTNOI, "__________", CS) == 0)) {
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f277_MESSAGEO, CS);
            // STRING 'Please enter a 10 digit Customer Number ' DELIMITED BY SIZE, ' ' DELIMITED BY SIZE INTO MESSAGEO
            Cobol.string(f277_MESSAGEO, null, CS, Cobol.StringPart.size("Please enter a 10 digit Customer Number ", CS), Cobol.StringPart.size(" ", CS));
            // MOVE 'N' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "N";
            // MOVE -1 TO CUSTNOL
            Cobol.move(DM1, f29_CUSTNOL, CS);
            // GO TO ED999
            if (true) return GOTO | 11;
        }
        // IF CUSTNOI NOT NUMERIC
        if (!(Cobol.isNumeric(f34_CUSTNOI, CS))) {
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f277_MESSAGEO, CS);
            // STRING 'Please enter a numeric Customer number ' DELIMITED BY SIZE, ' ' DELIMITED BY SIZE INTO MESSAGEO
            Cobol.string(f277_MESSAGEO, null, CS, Cobol.StringPart.size("Please enter a numeric Customer number ", CS), Cobol.StringPart.size(" ", CS));
            // MOVE 'N' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "N";
            // MOVE -1 TO CUSTNOL
            Cobol.move(DM1, f29_CUSTNOL, CS);
            // GO TO ED999
            if (true) return GOTO | 11;
        }
        // IF ACCTYPI = '________' OR ACCTYPL < 1
        if ((Cobol.compare(f40_ACCTYPI, "________", CS) == 0 || Cobol.num(f35_ACCTYPL, CS).compareTo(D1) < 0)) {
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f277_MESSAGEO, CS);
            // STRING 'Account Type should be ISA,CURRENT,LOAN,' DELIMITED BY SIZE, 'SAVING or MORTGAGE' DELIMITED BY SIZE INTO MESSAGEO
            Cobol.string(f277_MESSAGEO, null, CS, Cobol.StringPart.size("Account Type should be ISA,CURRENT,LOAN,", CS), Cobol.StringPart.size("SAVING or MORTGAGE", CS));
            // MOVE 'N' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "N";
            // move -1 to acctypl
            Cobol.move(DM1, f35_ACCTYPL, CS);
            // GO TO ED999
            if (true) return GOTO | 11;
        }
        // MOVE SPACES TO MESSAGEO
        Cobol.moveFigurative(Figurative.SPACES, f277_MESSAGEO, CS);
        // IF ACCTYPL > 0
        if (Cobol.num(f35_ACCTYPL, CS).compareTo(D0) > 0) {
            // EVALUATE ACCTYPI
            if ((Cobol.compare(f40_ACCTYPI, "ISA_____", CS) == 0)) {
                // MOVE 'ISA ' TO ACCTYPI
                Cobol.move("ISA     ", f40_ACCTYPI, CS);
                // CONTINUE
            } else if ((Cobol.compare(f40_ACCTYPI, "isa_____", CS) == 0)) {
                // MOVE 'ISA ' TO ACCTYPI
                Cobol.move("ISA     ", f40_ACCTYPI, CS);
                // CONTINUE
            } else if ((Cobol.compare(f40_ACCTYPI, "ISA     ", CS) == 0)) {
                // CONTINUE
            } else if ((Cobol.compare(f40_ACCTYPI, "isa     ", CS) == 0)) {
                // MOVE 'ISA ' TO ACCTYPI
                Cobol.move("ISA     ", f40_ACCTYPI, CS);
                // CONTINUE
            } else if ((Cobol.compare(f40_ACCTYPI, "CURRENT_", CS) == 0)) {
                // MOVE 'CURRENT ' TO ACCTYPI
                Cobol.move("CURRENT ", f40_ACCTYPI, CS);
                // CONTINUE
            } else if ((Cobol.compare(f40_ACCTYPI, "current_", CS) == 0)) {
                // MOVE 'CURRENT ' TO ACCTYPI
                Cobol.move("CURRENT ", f40_ACCTYPI, CS);
                // CONTINUE
            } else if ((Cobol.compare(f40_ACCTYPI, "CURRENT ", CS) == 0)) {
                // CONTINUE
            } else if ((Cobol.compare(f40_ACCTYPI, "current ", CS) == 0)) {
                // MOVE 'CURRENT ' TO ACCTYPI
                Cobol.move("CURRENT ", f40_ACCTYPI, CS);
                // CONTINUE
            } else if ((Cobol.compare(f40_ACCTYPI, "LOAN____", CS) == 0)) {
                // MOVE 'LOAN ' TO ACCTYPI
                Cobol.move("LOAN    ", f40_ACCTYPI, CS);
                // CONTINUE
            } else if ((Cobol.compare(f40_ACCTYPI, "loan____", CS) == 0)) {
                // MOVE 'LOAN ' TO ACCTYPI
                Cobol.move("LOAN    ", f40_ACCTYPI, CS);
                // CONTINUE
            } else if ((Cobol.compare(f40_ACCTYPI, "loan    ", CS) == 0)) {
                // MOVE 'LOAN ' TO ACCTYPI
                Cobol.move("LOAN    ", f40_ACCTYPI, CS);
                // CONTINUE
            } else if ((Cobol.compare(f40_ACCTYPI, "LOAN    ", CS) == 0)) {
                // CONTINUE
            } else if ((Cobol.compare(f40_ACCTYPI, "SAVING__", CS) == 0)) {
                // MOVE 'SAVING ' TO ACCTYPI
                Cobol.move("SAVING  ", f40_ACCTYPI, CS);
                // CONTINUE
            } else if ((Cobol.compare(f40_ACCTYPI, "saving__", CS) == 0)) {
                // MOVE 'SAVING ' TO ACCTYPI
                Cobol.move("SAVING  ", f40_ACCTYPI, CS);
                // CONTINUE
            } else if ((Cobol.compare(f40_ACCTYPI, "saving  ", CS) == 0)) {
                // MOVE 'SAVING ' TO ACCTYPI
                Cobol.move("SAVING  ", f40_ACCTYPI, CS);
                // CONTINUE
            } else if ((Cobol.compare(f40_ACCTYPI, "SAVING  ", CS) == 0)) {
                // CONTINUE
            } else if ((Cobol.compare(f40_ACCTYPI, "MORTGAGE", CS) == 0)) {
                // CONTINUE
            } else if ((Cobol.compare(f40_ACCTYPI, "mortgage", CS) == 0)) {
                // MOVE 'MORTGAGE' TO ACCTYPI
                Cobol.move("MORTGAGE", f40_ACCTYPI, CS);
                // CONTINUE
            } else if (true) {
                // MOVE SPACES TO MESSAGEO
                Cobol.moveFigurative(Figurative.SPACES, f277_MESSAGEO, CS);
                // STRING 'Account Type should be ISA,CURRENT,LOAN,' DELIMITED BY SIZE, 'SAVING or MORTGAGE' DELIMITED BY SIZE INTO MESSAGEO
                Cobol.string(f277_MESSAGEO, null, CS, Cobol.StringPart.size("Account Type should be ISA,CURRENT,LOAN,", CS), Cobol.StringPart.size("SAVING or MORTGAGE", CS));
                // MOVE 'N' TO VALID-DATA-SW
                f13_VALID_DATA_SW = "N";
                // MOVE -1 TO ACCTYPL
                Cobol.move(DM1, f35_ACCTYPL, CS);
                // GO TO ED999
                if (true) return GOTO | 11;
            }
        }
        // IF INTRTL = ZERO
        if (Cobol.num(f41_INTRTL, CS).compareTo(BigDecimal.ZERO) == 0) {
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f277_MESSAGEO, CS);
            // STRING 'Please supply a numeric interest rate' DELIMITED BY SIZE, INTO MESSAGEO
            Cobol.string(f277_MESSAGEO, null, CS, Cobol.StringPart.size("Please supply a numeric interest rate", CS));
            // MOVE 'N' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "N";
            // MOVE -1 TO INTRTL
            Cobol.move(DM1, f41_INTRTL, CS);
            // GO TO ED999
            if (true) return GOTO | 11;
        }
        // IF INTRTI(1:INTRTL) IS NOT NUMERIC
        if (!(Cobol.isNumeric(f46_INTRTI.ref(1, Integer.valueOf(Cobol.num(f41_INTRTL, CS).intValue())), CS))) {
            // MOVE ZERO TO WS-NUM-COUNT-TOTAL
            Cobol.moveFigurative(Figurative.ZEROS, f348_WS_NUM_COUNT_TOTAL, CS);
            // INSPECT INTRTI(1:INTRTL) TALLYING WS-NUM-COUNT-TOTAL FOR ALL '0' WS-NUM-COUNT-TOTAL FOR ALL '1' WS-NUM-COUNT-TOTAL FOR ALL '2' WS-NUM-COUNT-TOTAL FOR 
            Cobol.inspect(f46_INTRTI.ref(1, Integer.valueOf(Cobol.num(f41_INTRTL, CS).intValue())), CS, Cobol.Clause.tally(f348_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "0", CS), Cobol.Clause.tally(f348_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "1", CS), Cobol.Clause.tally(f348_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "2", CS), Cobol.Clause.tally(f348_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "3", CS), Cobol.Clause.tally(f348_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "4", CS), Cobol.Clause.tally(f348_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "5", CS), Cobol.Clause.tally(f348_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "6", CS), Cobol.Clause.tally(f348_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "7", CS), Cobol.Clause.tally(f348_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "8", CS), Cobol.Clause.tally(f348_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "9", CS), Cobol.Clause.tally(f348_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, ".", CS), Cobol.Clause.tally(f348_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "-", CS), Cobol.Clause.tally(f348_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "+", CS), Cobol.Clause.tally(f348_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, " ", CS));
            // IF WS-NUM-COUNT-TOTAL < INTRTL
            if (Cobol.num(f348_WS_NUM_COUNT_TOTAL, CS).compareTo(Cobol.num(f41_INTRTL, CS)) < 0) {
                // MOVE SPACES TO MESSAGEO
                Cobol.moveFigurative(Figurative.SPACES, f277_MESSAGEO, CS);
                // STRING 'Please supply a numeric interest rate' DELIMITED BY SIZE, INTO MESSAGEO
                Cobol.string(f277_MESSAGEO, null, CS, Cobol.StringPart.size("Please supply a numeric interest rate", CS));
                // MOVE 'N' TO VALID-DATA-SW
                f13_VALID_DATA_SW = "N";
                // MOVE -1 TO INTRTL
                Cobol.move(DM1, f41_INTRTL, CS);
                // GO TO ED999
                if (true) return GOTO | 11;
            }
            // MOVE ZERO TO WS-NUM-COUNT-POINT
            Cobol.moveFigurative(Figurative.ZEROS, f347_WS_NUM_COUNT_POINT, CS);
            // INSPECT INTRTI(1:INTRTL) TALLYING WS-NUM-COUNT-POINT for ALL '.'
            Cobol.inspect(f46_INTRTI.ref(1, Integer.valueOf(Cobol.num(f41_INTRTL, CS).intValue())), CS, Cobol.Clause.tally(f347_WS_NUM_COUNT_POINT, Cobol.Mode.ALL, ".", CS));
            // IF WS-NUM-COUNT-POINT > 1
            if (Cobol.num(f347_WS_NUM_COUNT_POINT, CS).compareTo(D1) > 0) {
                // MOVE SPACES TO MESSAGEO
                Cobol.moveFigurative(Figurative.SPACES, f277_MESSAGEO, CS);
                // STRING 'Use one decimal point for interest rate only' DELIMITED BY SIZE, INTO MESSAGEO
                Cobol.string(f277_MESSAGEO, null, CS, Cobol.StringPart.size("Use one decimal point for interest rate only", CS));
                // MOVE 'N' TO VALID-DATA-SW
                f13_VALID_DATA_SW = "N";
                // MOVE -1 TO INTRTL
                Cobol.move(DM1, f41_INTRTL, CS);
                // GO TO ED999
                if (true) return GOTO | 11;
            }
            // IF WS-NUM-COUNT-POINT = 1
            if (Cobol.num(f347_WS_NUM_COUNT_POINT, CS).compareTo(D1) == 0) {
                // MOVE ZERO TO WS-NUM-COUNT-TOTAL
                Cobol.moveFigurative(Figurative.ZEROS, f348_WS_NUM_COUNT_TOTAL, CS);
                // INSPECT INTRTI(1:INTRTL) TALLYING WS-NUM-COUNT-TOTAL FOR CHARACTERS AFTER '.'
                Cobol.inspect(f46_INTRTI.ref(1, Integer.valueOf(Cobol.num(f41_INTRTL, CS).intValue())), CS, Cobol.Clause.tally(f348_WS_NUM_COUNT_TOTAL, Cobol.Mode.CHARACTERS, null, CS).after(".", CS));
                // IF WS-NUM-COUNT-TOTAL > 2
                if (Cobol.num(f348_WS_NUM_COUNT_TOTAL, CS).compareTo(D2) > 0) {
                    // MOVE ZERO TO WS-NUM-COUNT-TOTAL WS-NUM-COUNT-POINT
                    Cobol.moveFigurative(Figurative.ZEROS, f348_WS_NUM_COUNT_TOTAL, CS);
                    Cobol.moveFigurative(Figurative.ZEROS, f347_WS_NUM_COUNT_POINT, CS);
                    // INSPECT INTRTI(1:INTRTL) TALLYING WS-NUM-COUNT-POINT FOR CHARACTERS BEFORE '.'
                    Cobol.inspect(f46_INTRTI.ref(1, Integer.valueOf(Cobol.num(f41_INTRTL, CS).intValue())), CS, Cobol.Clause.tally(f347_WS_NUM_COUNT_POINT, Cobol.Mode.CHARACTERS, null, CS).before(".", CS));
                    // ADD 2 TO WS-NUM-COUNT-POINT GIVING WS-NUM-COUNT-POINT
                    BigDecimal v16 = D2.add(Cobol.num(f347_WS_NUM_COUNT_POINT, CS));
                    Cobol.store(f347_WS_NUM_COUNT_POINT, v16, false, CS);
                    // INSPECT INTRTI(WS-NUM-COUNT-POINT:INTRTL) TALLYING WS-NUM-COUNT-TOTAL FOR ALL '0' WS-NUM-COUNT-TOTAL FOR ALL '1' WS-NUM-COUNT-TOTAL FOR ALL '2' WS-NUM
                    Cobol.inspect(f46_INTRTI.ref(Cobol.num(f347_WS_NUM_COUNT_POINT, CS).intValue(), Integer.valueOf(Cobol.num(f41_INTRTL, CS).intValue())), CS, Cobol.Clause.tally(f348_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "0", CS), Cobol.Clause.tally(f348_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "1", CS), Cobol.Clause.tally(f348_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "2", CS), Cobol.Clause.tally(f348_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "3", CS), Cobol.Clause.tally(f348_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "4", CS), Cobol.Clause.tally(f348_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "5", CS), Cobol.Clause.tally(f348_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "6", CS), Cobol.Clause.tally(f348_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "7", CS), Cobol.Clause.tally(f348_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "8", CS), Cobol.Clause.tally(f348_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "9", CS), Cobol.Clause.tally(f348_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "-", CS), Cobol.Clause.tally(f348_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "+", CS).after(".", CS));
                    // IF WS-NUM-COUNT-TOTAL > 2
                    if (Cobol.num(f348_WS_NUM_COUNT_TOTAL, CS).compareTo(D2) > 0) {
                        // MOVE SPACES TO MESSAGEO
                        Cobol.moveFigurative(Figurative.SPACES, f277_MESSAGEO, CS);
                        // STRING 'Only up to two decimal places are supported' DELIMITED BY SIZE, INTO MESSAGEO
                        Cobol.string(f277_MESSAGEO, null, CS, Cobol.StringPart.size("Only up to two decimal places are supported", CS));
                        // MOVE 'N' TO VALID-DATA-SW
                        f13_VALID_DATA_SW = "N";
                        // MOVE -1 TO INTRTL
                        Cobol.move(DM1, f41_INTRTL, CS);
                        // GO TO ED999
                        if (true) return GOTO | 11;
                    }
                }
            }
        }
        // COMPUTE INTRTI-COMP-1 = FUNCTION NUMVAL(INTRTI)
        BigDecimal v17 = Hfp.numval(Cobol.text(f46_INTRTI, CS), false);
        Cobol.store(f345_INTRTI_COMP_1, v17, false, CS);
        // IF INTRTI-COMP-1 < 0
        if (Cobol.num(f345_INTRTI_COMP_1, CS).compareTo(Hfp.of(D0)) < 0) {
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f277_MESSAGEO, CS);
            // STRING 'Please supply a zero or positive interest rate' DELIMITED BY SIZE, INTO MESSAGEO
            Cobol.string(f277_MESSAGEO, null, CS, Cobol.StringPart.size("Please supply a zero or positive interest rate", CS));
            // MOVE 'N' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "N";
            // MOVE -1 TO INTRTL
            Cobol.move(DM1, f41_INTRTL, CS);
            // GO TO ED999
            if (true) return GOTO | 11;
        }
        // IF INTRTI-COMP-1 > 9999.99
        if (Cobol.num(f345_INTRTI_COMP_1, CS).compareTo(Hfp.of(D9999_99)) > 0) {
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f277_MESSAGEO, CS);
            // STRING 'Please supply an interest rate less than 9999.99%' DELIMITED BY SIZE, INTO MESSAGEO
            Cobol.string(f277_MESSAGEO, null, CS, Cobol.StringPart.size("Please supply an interest rate less than 9999.99%", CS));
            // MOVE 'N' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "N";
            // MOVE -1 TO INTRTL
            Cobol.move(DM1, f41_INTRTL, CS);
            // GO TO ED999
            if (true) return GOTO | 11;
        }
        // MOVE FUNCTION REVERSE(OVERDRI) TO WS-REVERSE
        Cobol.move(Funcs.reverse(Cobol.text(f52_OVERDRI, CS)), f349_WS_REVERSE, CS);
        // MOVE ZERO TO WS-NUM-COUNT-TOTAL
        Cobol.moveFigurative(Figurative.ZEROS, f348_WS_NUM_COUNT_TOTAL, CS);
        // INSPECT WS-REVERSE TALLYING WS-NUM-COUNT-TOTAL FOR LEADING SPACES
        Cobol.inspect(f349_WS_REVERSE, CS, Cobol.Clause.tally(f348_WS_NUM_COUNT_TOTAL, Cobol.Mode.LEADING, " ", CS));
        // SUBTRACT WS-NUM-COUNT-TOTAL FROM OVERDRL GIVING OVERDRL
        BigDecimal v18 = Cobol.num(f47_OVERDRL, CS).subtract(Cobol.num(f348_WS_NUM_COUNT_TOTAL, CS));
        Cobol.store(f47_OVERDRL, v18, false, CS);
        // MOVE ZERO TO WS-NUM-COUNT-TOTAL
        Cobol.moveFigurative(Figurative.ZEROS, f348_WS_NUM_COUNT_TOTAL, CS);
        // INSPECT OVERDRI(1:OVERDRL) TALLYING WS-NUM-COUNT-TOTAL FOR ALL '0' WS-NUM-COUNT-TOTAL FOR ALL '1' WS-NUM-COUNT-TOTAL FOR ALL '2' WS-NUM-COUNT-TOTAL FO
        Cobol.inspect(f52_OVERDRI.ref(1, Integer.valueOf(Cobol.num(f47_OVERDRL, CS).intValue())), CS, Cobol.Clause.tally(f348_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "0", CS), Cobol.Clause.tally(f348_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "1", CS), Cobol.Clause.tally(f348_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "2", CS), Cobol.Clause.tally(f348_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "3", CS), Cobol.Clause.tally(f348_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "4", CS), Cobol.Clause.tally(f348_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "5", CS), Cobol.Clause.tally(f348_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "6", CS), Cobol.Clause.tally(f348_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "7", CS), Cobol.Clause.tally(f348_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "8", CS), Cobol.Clause.tally(f348_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "9", CS));
        // IF WS-NUM-COUNT-TOTAL < OVERDRL
        if (Cobol.num(f348_WS_NUM_COUNT_TOTAL, CS).compareTo(Cobol.num(f47_OVERDRL, CS)) < 0) {
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f277_MESSAGEO, CS);
            // MOVE 'Overdraft Limit must be numeric positive int' TO MESSAGEO
            Cobol.move("Overdraft Limit must be numeric positive int", f277_MESSAGEO, CS);
            // MOVE 'N' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "N";
            // MOVE -1 TO OVERDRL
            Cobol.move(DM1, f47_OVERDRL, CS);
            // GO TO ED999
            if (true) return GOTO | 11;
        }
        // EXEC CICS BIF DEEDIT FIELD(OVERDRI) END-EXEC
        int resp19 = CicsTask.deeditResp(f52_OVERDRI.length());
        if (resp19 == 0) DetCics.deedit(f52_OVERDRI, f52_OVERDRI.length(), CS, REGION);
        Cobol.store(f438_EIBRESP, BigDecimal.valueOf(resp19), false, CS);
        Cobol.store(f439_EIBRESP2, BigDecimal.valueOf(0), false, CS);
        if (resp19 != 0) {
            int to = condition(DetCics.condition(resp19));
            if (to >= 0) return GOTO | to;
        }
        // IF OVERDRL < 1 OR OVERDRI = '________' or overdri = spaces
        if (((Cobol.num(f47_OVERDRL, CS).compareTo(D1) < 0 || Cobol.compare(f52_OVERDRI, "________", CS) == 0) || Cobol.compareFigurative(f52_OVERDRI, Figurative.SPACES, CS) == 0)) {
            // MOVE ZERO TO OVERDRI
            Cobol.moveFigurative(Figurative.ZEROS, f52_OVERDRI, CS);
        }
        // IF OVERDRI NOT NUMERIC
        if (!(Cobol.isNumeric(f52_OVERDRI, CS))) {
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f277_MESSAGEO, CS);
            // MOVE 'The Overdraft Limit must be numeric ' TO MESSAGEO
            Cobol.move("The Overdraft Limit must be numeric ", f277_MESSAGEO, CS);
            // MOVE 'N' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "N";
            // MOVE -1 TO OVERDRL
            Cobol.move(DM1, f47_OVERDRL, CS);
            // GO TO ED999
            if (true) return GOTO | 11;
        }
        // IF CUSTNOL < 1 OR ACCTYPL < 1
        if ((Cobol.num(f29_CUSTNOL, CS).compareTo(D1) < 0 || Cobol.num(f35_ACCTYPL, CS).compareTo(D1) < 0)) {
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f277_MESSAGEO, CS);
            // MOVE 'Missing expected data. ' TO MESSAGEO
            Cobol.move("Missing expected data.               ", f277_MESSAGEO, CS);
            // MOVE 'N' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "N";
            // GO TO ED999
            if (true) return GOTO | 11;
        }
        return 11;
    }

    /** ED999. */
    private int p11() {
        // EXIT
        return 12;
    }

    /** CRE-ACC-DATA. */
    private int p12() {

        return 13;
    }

    /** CAD010. */
    private int p13() {
        // INITIALIZE SUBPGM-PARMS
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f350_SUBPGM_PARMS.storage(), f350_SUBPGM_PARMS.offset() + 0, 4, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f350_SUBPGM_PARMS.storage(), f350_SUBPGM_PARMS.offset() + 4, 10, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f350_SUBPGM_PARMS.storage(), f350_SUBPGM_PARMS.offset() + 14, 6, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f350_SUBPGM_PARMS.storage(), f350_SUBPGM_PARMS.offset() + 20, 8, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f350_SUBPGM_PARMS.storage(), f350_SUBPGM_PARMS.offset() + 28, 8, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f350_SUBPGM_PARMS.storage(), f350_SUBPGM_PARMS.offset() + 36, 6, 2, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f350_SUBPGM_PARMS.storage(), f350_SUBPGM_PARMS.offset() + 42, 8, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f350_SUBPGM_PARMS.storage(), f350_SUBPGM_PARMS.offset() + 50, 8, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f350_SUBPGM_PARMS.storage(), f350_SUBPGM_PARMS.offset() + 58, 8, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f350_SUBPGM_PARMS.storage(), f350_SUBPGM_PARMS.offset() + 66, 8, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f350_SUBPGM_PARMS.storage(), f350_SUBPGM_PARMS.offset() + 74, 12, 2, true, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f350_SUBPGM_PARMS.storage(), f350_SUBPGM_PARMS.offset() + 86, 12, 2, true, false, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f350_SUBPGM_PARMS.storage(), f350_SUBPGM_PARMS.offset() + 98, 1, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f350_SUBPGM_PARMS.storage(), f350_SUBPGM_PARMS.offset() + 99, 1, false), CS);
        // MOVE 'ACCT' TO SUBPGM-EYECATCHER
        Cobol.move("ACCT", f351_SUBPGM_EYECATCHER, CS);
        // MOVE 'N' TO SUBPGM-SUCCESS
        Cobol.move("N", f364_SUBPGM_SUCCESS, CS);
        // MOVE CUSTNOI TO SUBPGM-CUSTNO
        Cobol.move(f34_CUSTNOI, f352_SUBPGM_CUSTNO, CS);
        // MOVE ZEROS TO SUBPGM-SORTCODE
        Cobol.moveFigurative(Figurative.ZEROS, f354_SUBPGM_SORTCODE, CS);
        // MOVE ZEROS TO SUBPGM-NUMBER
        Cobol.moveFigurative(Figurative.ZEROS, f355_SUBPGM_NUMBER, CS);
        // MOVE ACCTYPI TO SUBPGM-ACC-TYPE
        Cobol.move(f40_ACCTYPI, f356_SUBPGM_ACC_TYPE, CS);
        // COMPUTE INTRTI-COMP-1 = FUNCTION NUMVAL(INTRTI)
        BigDecimal v20 = Hfp.numval(Cobol.text(f46_INTRTI, CS), false);
        Cobol.store(f345_INTRTI_COMP_1, v20, false, CS);
        // MOVE INTRTI-COMP-1 TO SUBPGM-INT-RT
        Cobol.move(f345_INTRTI_COMP_1, f357_SUBPGM_INT_RT, CS);
        // MOVE ZEROS TO SUBPGM-OPENED
        Cobol.moveFigurative(Figurative.ZEROS, f358_SUBPGM_OPENED, CS);
        // MOVE OVERDRI TO SUBPGM-OVERDR-LIM
        Cobol.move(f52_OVERDRI, f359_SUBPGM_OVERDR_LIM, CS);
        // MOVE ZEROS TO SUBPGM-LAST-STMT-DT
        Cobol.moveFigurative(Figurative.ZEROS, f360_SUBPGM_LAST_STMT_DT, CS);
        // MOVE ZEROS TO SUBPGM-NEXT-STMT-DT
        Cobol.moveFigurative(Figurative.ZEROS, f361_SUBPGM_NEXT_STMT_DT, CS);
        // MOVE ZEROS TO SUBPGM-AVAIL-BAL
        Cobol.moveFigurative(Figurative.ZEROS, f362_SUBPGM_AVAIL_BAL, CS);
        // MOVE ZEROS TO SUBPGM-ACT-BAL
        Cobol.moveFigurative(Figurative.ZEROS, f363_SUBPGM_ACT_BAL, CS);
        // MOVE ' ' TO SUBPGM-FAIL-CODE
        Cobol.move(" ", f365_SUBPGM_FAIL_CODE, CS);
        // EXEC CICS LINK PROGRAM('CREACC') COMMAREA(SUBPGM-PARMS) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) SYNCONRETURN END-EXEC
        Storage cw23 = Cobol.commarea(f350_SUBPGM_PARMS, 100);
        CreaccDfhcommarea ca22 = out_CreaccDfhcommarea(Cobol.commarea(f350_SUBPGM_PARMS, 100), 0);
        String lr21 = task.link("CREACC".strip(), ca22, 100, cw23.bytes);
        if ("NORMAL".equals(lr21)) {
            if (!task.linkAreaBack()) { in_CreaccDfhcommarea(ca22, cw23, 0); }
            Cobol.commareaBack(cw23, f350_SUBPGM_PARMS);
        }
        String exit24 = task.abendExit();
        if (exit24 != null) return GOTO | paragraph(exit24);
        if (task.ended()) throw abended();
        Cobol.store(f438_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr21)), false, CS);
        Cobol.store(f439_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
        f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(DetCics.resp(lr21)), 8, true, false, CS);
        f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(task.transferResp2()), 8, true, false, CS);
        // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
        if (!(f2_WS_CICS_RESP == 0L)) {
            // INITIALIZE WS-FAIL-INFO
            pack_f4_WS_FAIL_INFO();
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 9, 70, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 85, 10, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 102, 10, 0, false, false, false), CS);
            unpack_f4_WS_FAIL_INFO();
            // MOVE 'BNK1CAC - CAD010 - LINK CREACC FAILED ' TO WS-CICS-FAIL-MSG
            f6_WS_CICS_FAIL_MSG = "BNK1CAC - CAD010 - LINK CREACC FAILED                                 ";
            // MOVE WS-CICS-RESP TO WS-CICS-RESP-DISP
            Cobol.move(BigDecimal.valueOf(f2_WS_CICS_RESP), f8_WS_CICS_RESP_DISP, CS);
            // MOVE WS-CICS-RESP2 TO WS-CICS-RESP2-DISP
            Cobol.move(BigDecimal.valueOf(f3_WS_CICS_RESP2), f10_WS_CICS_RESP2_DISP, CS);
            // INITIALIZE ABNDINFO-REC
            Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 12, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 20, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 24, 10, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 34, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 42, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 46, 8, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 81, 600, false), CS);
            // MOVE EIBRESP TO ABND-RESPCODE
            Cobol.move(f438_EIBRESP, f400_ABND_RESPCODE, CS);
            // MOVE EIBRESP2 TO ABND-RESP2CODE
            Cobol.move(f439_EIBRESP2, f401_ABND_RESP2CODE, CS);
            // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
            DetCics.putText(f394_ABND_APPLID, task.assignApplid(), CS);
            // MOVE EIBTASKN TO ABND-TASKNO-KEY
            Cobol.move(f413_EIBTASKN, f393_ABND_TASKNO_KEY, CS);
            // MOVE EIBTRNID TO ABND-TRANID
            Cobol.move(f412_EIBTRNID, f395_ABND_TRANID, CS);
            // PERFORM POPULATE-TIME-DATE
            perform(24, 26);
            // MOVE WS-ORIG-DATE TO ABND-DATE
            Cobol.move(f370_WS_ORIG_DATE, f396_ABND_DATE, CS);
            // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
            Cobol.string(f397_ABND_TIME, null, CS, Cobol.StringPart.size(f386_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f387_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f387_WS_TIME_NOW_GRP_MM));
            // MOVE WS-U-TIME TO ABND-UTIME-KEY
            Cobol.move(f369_WS_U_TIME, f392_ABND_UTIME_KEY, CS);
            // MOVE 'HBNK' TO ABND-CODE
            Cobol.move("HBNK", f398_ABND_CODE, CS);
            // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
            DetCics.putText(f399_ABND_PROGRAM, "BNK1CAC ", CS);
            // MOVE ZEROS TO ABND-SQLCODE
            Cobol.moveFigurative(Figurative.ZEROS, f402_ABND_SQLCODE, CS);
            // STRING 'CAD010 - LINK CREACC FAILED ' DELIMITED BY SIZE, ' EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY SIZE, 
            Cobol.string(f403_ABND_FREEFORM, null, CS, Cobol.StringPart.size("CAD010 - LINK CREACC FAILED ", CS), Cobol.StringPart.size(" EIBRESP=", CS), Cobol.StringPart.size(f400_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f401_ABND_RESP2CODE));
            // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
            Storage cw27 = Cobol.commarea(f390_ABNDINFO_REC, 681);
            AbndprocDfhcommarea ca26 = out_AbndprocDfhcommarea(Cobol.commarea(f390_ABNDINFO_REC, 681), 0);
            String lr25 = task.link(f389_WS_ABEND_PGM.strip(), ca26, 681, cw27.bytes);
            if ("NORMAL".equals(lr25)) {
                if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca26, cw27, 0); }
                Cobol.commareaBack(cw27, f390_ABNDINFO_REC);
            }
            String exit28 = task.abendExit();
            if (exit28 != null) return GOTO | paragraph(exit28);
            if (task.ended()) throw abended();
            Cobol.store(f438_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr25)), false, CS);
            Cobol.store(f439_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
            if (DetCics.resp(lr25) != 0) {
                int to = condition(DetCics.condition(DetCics.resp(lr25)));
                if (to >= 0) return GOTO | to;
            }
            // PERFORM ABEND-THIS-TASK
            perform(21, 23);
        }
        // IF SUBPGM-SUCCESS = 'N'
        if (Cobol.compare(f364_SUBPGM_SUCCESS, "N", CS) == 0) {
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f277_MESSAGEO, CS);
            // MOVE 'N' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "N";
            // EVALUATE SUBPGM-FAIL-CODE
            if ((Cobol.compare(f365_SUBPGM_FAIL_CODE, "1", CS) == 0)) {
                // MOVE 'The supplied customer number does not exist.' TO MESSAGEO
                Cobol.move("The supplied customer number does not exist.", f277_MESSAGEO, CS);
            } else if ((Cobol.compare(f365_SUBPGM_FAIL_CODE, "2", CS) == 0)) {
                // STRING 'The customer data cannot be accessed, ' DELIMITED BY SIZE, ' unable to create account.' DELIMITED BY SIZE INTO MESSAGEO
                Cobol.string(f277_MESSAGEO, null, CS, Cobol.StringPart.size("The customer data cannot be accessed, ", CS), Cobol.StringPart.size(" unable to create account.", CS));
            } else if ((Cobol.compare(f365_SUBPGM_FAIL_CODE, "3", CS) == 0)) {
                // STRING 'Account record creation failed.' DELIMITED BY SIZE, ' (unable to ENQ ACCOUNT NC).' DELIMITED BY SIZE INTO MESSAGEO
                Cobol.string(f277_MESSAGEO, null, CS, Cobol.StringPart.size("Account record creation failed.", CS), Cobol.StringPart.size(" (unable to ENQ ACCOUNT NC).", CS));
            } else if ((Cobol.compare(f365_SUBPGM_FAIL_CODE, "4", CS) == 0)) {
                // STRING 'Account record creation failed,' DELIMITED BY SIZE, ' (unable to increment ACCOUNT NC).' DELIMITED BY SIZE INTO MESSAGEO
                Cobol.string(f277_MESSAGEO, null, CS, Cobol.StringPart.size("Account record creation failed,", CS), Cobol.StringPart.size(" (unable to increment ACCOUNT NC).", CS));
            } else if ((Cobol.compare(f365_SUBPGM_FAIL_CODE, "5", CS) == 0)) {
                // STRING 'Account record creation failed,' DELIMITED BY SIZE, ' (unable to restore ACCOUNT NC).' DELIMITED BY SIZE INTO MESSAGEO
                Cobol.string(f277_MESSAGEO, null, CS, Cobol.StringPart.size("Account record creation failed,", CS), Cobol.StringPart.size(" (unable to restore ACCOUNT NC).", CS));
            } else if ((Cobol.compare(f365_SUBPGM_FAIL_CODE, "6", CS) == 0)) {
                // STRING 'Account record creation failed,' DELIMITED BY SIZE, ' (unable to WRITE to ACCOUNT file).' DELIMITED BY SIZE INTO MESSAGEO
                Cobol.string(f277_MESSAGEO, null, CS, Cobol.StringPart.size("Account record creation failed,", CS), Cobol.StringPart.size(" (unable to WRITE to ACCOUNT file).", CS));
            } else if ((Cobol.compare(f365_SUBPGM_FAIL_CODE, "7", CS) == 0)) {
                // STRING 'Account record creation failed,' DELIMITED BY SIZE, ' (unable to INSERT into ACCOUNT).' DELIMITED BY SIZE INTO MESSAGEO
                Cobol.string(f277_MESSAGEO, null, CS, Cobol.StringPart.size("Account record creation failed,", CS), Cobol.StringPart.size(" (unable to INSERT into ACCOUNT).", CS));
            } else if ((Cobol.compare(f365_SUBPGM_FAIL_CODE, "8", CS) == 0)) {
                // STRING 'Account record creation failed,' DELIMITED BY SIZE, ' (too many accounts).' DELIMITED BY SIZE INTO MESSAGEO
                Cobol.string(f277_MESSAGEO, null, CS, Cobol.StringPart.size("Account record creation failed,", CS), Cobol.StringPart.size(" (too many accounts).", CS));
            } else if ((Cobol.compare(f365_SUBPGM_FAIL_CODE, "9", CS) == 0)) {
                // STRING 'Account record creation failed, ' DELIMITED BY SIZE, ' unable to count accounts.' DELIMITED BY SIZE INTO MESSAGEO
                Cobol.string(f277_MESSAGEO, null, CS, Cobol.StringPart.size("Account record creation failed, ", CS), Cobol.StringPart.size(" unable to count accounts.", CS));
            } else if ((Cobol.compare(f365_SUBPGM_FAIL_CODE, "A", CS) == 0)) {
                // STRING 'Account record creation failed, ' DELIMITED BY SIZE, ' account type unsupported.' DELIMITED BY SIZE INTO MESSAGEO
                Cobol.string(f277_MESSAGEO, null, CS, Cobol.StringPart.size("Account record creation failed, ", CS), Cobol.StringPart.size(" account type unsupported.", CS));
            } else if (true) {
                // MOVE 'The account was not created.' TO MESSAGEO
                Cobol.move("The account was not created.", f277_MESSAGEO, CS);
            }
        } else {
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f277_MESSAGEO, CS);
            // MOVE 'The Account has been successfully created' TO MESSAGEO
            Cobol.move("The Account has been successfully created", f277_MESSAGEO, CS);
            // MOVE SUBPGM-SORTCODE TO SRTCDO
            Cobol.move(f354_SUBPGM_SORTCODE, f193_SRTCDO, CS);
            // MOVE SUBPGM-NUMBER TO ACCNOO
            Cobol.move(f355_SUBPGM_NUMBER, f186_ACCNOO, CS);
            // MOVE SUBPGM-OPENED(1:2) TO OPENDDO
            Cobol.move(f358_SUBPGM_OPENED.ref(1, Integer.valueOf(2)), f200_OPENDDO, CS);
            // MOVE SUBPGM-OPENED(3:2) TO OPENMMO
            Cobol.move(f358_SUBPGM_OPENED.ref(3, Integer.valueOf(2)), f207_OPENMMO, CS);
            // MOVE SUBPGM-OPENED(5:4) TO OPENYYO
            Cobol.move(f358_SUBPGM_OPENED.ref(5, Integer.valueOf(4)), f214_OPENYYO, CS);
            // MOVE SUBPGM-NEXT-STMT-DT(1:2) TO NSTMTDDO
            Cobol.move(f361_SUBPGM_NEXT_STMT_DT.ref(1, Integer.valueOf(2)), f242_NSTMTDDO, CS);
            // MOVE SUBPGM-NEXT-STMT-DT(3:2) TO NSTMTMMO
            Cobol.move(f361_SUBPGM_NEXT_STMT_DT.ref(3, Integer.valueOf(2)), f249_NSTMTMMO, CS);
            // MOVE SUBPGM-NEXT-STMT-DT(5:4) TO NSTMTYYO
            Cobol.move(f361_SUBPGM_NEXT_STMT_DT.ref(5, Integer.valueOf(4)), f256_NSTMTYYO, CS);
            // MOVE SUBPGM-LAST-STMT-DT(1:2) TO LSTMDDO
            Cobol.move(f360_SUBPGM_LAST_STMT_DT.ref(1, Integer.valueOf(2)), f221_LSTMDDO, CS);
            // MOVE SUBPGM-LAST-STMT-DT(3:2) TO LSTMMMO
            Cobol.move(f360_SUBPGM_LAST_STMT_DT.ref(3, Integer.valueOf(2)), f228_LSTMMMO, CS);
            // MOVE SUBPGM-LAST-STMT-DT(5:4) TO LSTMYYO
            Cobol.move(f360_SUBPGM_LAST_STMT_DT.ref(5, Integer.valueOf(4)), f235_LSTMYYO, CS);
            // MOVE SUBPGM-AVAIL-BAL TO AVAILABLE-BALANCE-DISPLAY
            Cobol.move(f362_SUBPGM_AVAIL_BAL, f367_AVAILABLE_BALANCE_DISPLAY, CS);
            // MOVE SUBPGM-ACT-BAL TO ACTUAL-BALANCE-DISPLAY
            Cobol.move(f363_SUBPGM_ACT_BAL, f368_ACTUAL_BALANCE_DISPLAY, CS);
            // MOVE AVAILABLE-BALANCE-DISPLAY TO AVAILO
            Cobol.move(f367_AVAILABLE_BALANCE_DISPLAY, f263_AVAILO, CS);
            // MOVE ACTUAL-BALANCE-DISPLAY TO ACTBALO
            Cobol.move(f368_ACTUAL_BALANCE_DISPLAY, f270_ACTBALO, CS);
        }
        // MOVE SUBPGM-CUSTNO TO CUSTNOO
        Cobol.move(f352_SUBPGM_CUSTNO, f158_CUSTNOO, CS);
        // MOVE SUBPGM-ACC-TYPE TO ACCTYPO
        Cobol.move(f356_SUBPGM_ACC_TYPE, f165_ACCTYPO, CS);
        // MOVE SUBPGM-INT-RT TO INTRT-PIC9
        Cobol.move(f357_SUBPGM_INT_RT, f346_INTRT_PIC9, CS);
        // MOVE INTRT-PIC9 TO INTRTO
        Cobol.move(f346_INTRT_PIC9, f172_INTRTO, CS);
        // MOVE SUBPGM-OVERDR-LIM TO OVERDRO
        Cobol.move(f359_SUBPGM_OVERDR_LIM, f179_OVERDRO, CS);
        return 14;
    }

    /** CAD999. */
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
            // EXEC CICS SEND MAP('BNK1CA') MAPSET('BNK1CAM') FROM(BNK1CAO) ERASE CURSOR RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
            java.util.Map<String, String> values29 = new java.util.LinkedHashMap<>();
            CicsTask.MapSubfields sub30 = new CicsTask.MapSubfields();
            values29.put("COMPANY", Cobol.text(f151_COMPANYO, CS));
            DetCics.subfields(sub30, "COMPANY", f23_COMPANYL, f26_COMPANYA, f146_COMPANYC, f148_COMPANYH, CS);
            values29.put("CUSTNO", Cobol.text(f158_CUSTNOO, CS));
            DetCics.subfields(sub30, "CUSTNO", f29_CUSTNOL, f32_CUSTNOA, f153_CUSTNOC, f155_CUSTNOH, CS);
            values29.put("ACCTYP", Cobol.text(f165_ACCTYPO, CS));
            DetCics.subfields(sub30, "ACCTYP", f35_ACCTYPL, f38_ACCTYPA, f160_ACCTYPC, f162_ACCTYPH, CS);
            values29.put("INTRT", Cobol.text(f172_INTRTO, CS));
            DetCics.subfields(sub30, "INTRT", f41_INTRTL, f44_INTRTA, f167_INTRTC, f169_INTRTH, CS);
            values29.put("OVERDR", Cobol.text(f179_OVERDRO, CS));
            DetCics.subfields(sub30, "OVERDR", f47_OVERDRL, f50_OVERDRA, f174_OVERDRC, f176_OVERDRH, CS);
            values29.put("ACCNO", Cobol.text(f186_ACCNOO, CS));
            DetCics.subfields(sub30, "ACCNO", f53_ACCNOL, f56_ACCNOA, f181_ACCNOC, f183_ACCNOH, CS);
            values29.put("SRTCD", Cobol.text(f193_SRTCDO, CS));
            DetCics.subfields(sub30, "SRTCD", f59_SRTCDL, f62_SRTCDA, f188_SRTCDC, f190_SRTCDH, CS);
            values29.put("OPENDD", Cobol.text(f200_OPENDDO, CS));
            DetCics.subfields(sub30, "OPENDD", f65_OPENDDL, f68_OPENDDA, f195_OPENDDC, f197_OPENDDH, CS);
            values29.put("OPENMM", Cobol.text(f207_OPENMMO, CS));
            DetCics.subfields(sub30, "OPENMM", f71_OPENMML, f74_OPENMMA, f202_OPENMMC, f204_OPENMMH, CS);
            values29.put("OPENYY", Cobol.text(f214_OPENYYO, CS));
            DetCics.subfields(sub30, "OPENYY", f77_OPENYYL, f80_OPENYYA, f209_OPENYYC, f211_OPENYYH, CS);
            values29.put("LSTMDD", Cobol.text(f221_LSTMDDO, CS));
            DetCics.subfields(sub30, "LSTMDD", f83_LSTMDDL, f86_LSTMDDA, f216_LSTMDDC, f218_LSTMDDH, CS);
            values29.put("LSTMMM", Cobol.text(f228_LSTMMMO, CS));
            DetCics.subfields(sub30, "LSTMMM", f89_LSTMMML, f92_LSTMMMA, f223_LSTMMMC, f225_LSTMMMH, CS);
            values29.put("LSTMYY", Cobol.text(f235_LSTMYYO, CS));
            DetCics.subfields(sub30, "LSTMYY", f95_LSTMYYL, f98_LSTMYYA, f230_LSTMYYC, f232_LSTMYYH, CS);
            values29.put("NSTMTDD", Cobol.text(f242_NSTMTDDO, CS));
            DetCics.subfields(sub30, "NSTMTDD", f101_NSTMTDDL, f104_NSTMTDDA, f237_NSTMTDDC, f239_NSTMTDDH, CS);
            values29.put("NSTMTMM", Cobol.text(f249_NSTMTMMO, CS));
            DetCics.subfields(sub30, "NSTMTMM", f107_NSTMTMML, f110_NSTMTMMA, f244_NSTMTMMC, f246_NSTMTMMH, CS);
            values29.put("NSTMTYY", Cobol.text(f256_NSTMTYYO, CS));
            DetCics.subfields(sub30, "NSTMTYY", f113_NSTMTYYL, f116_NSTMTYYA, f251_NSTMTYYC, f253_NSTMTYYH, CS);
            values29.put("AVAIL", Cobol.text(f263_AVAILO, CS));
            DetCics.subfields(sub30, "AVAIL", f119_AVAILL, f122_AVAILA, f258_AVAILC, f260_AVAILH, CS);
            values29.put("ACTBAL", Cobol.text(f270_ACTBALO, CS));
            DetCics.subfields(sub30, "ACTBAL", f125_ACTBALL, f128_ACTBALA, f265_ACTBALC, f267_ACTBALH, CS);
            values29.put("MESSAGE", Cobol.text(f277_MESSAGEO, CS));
            DetCics.subfields(sub30, "MESSAGE", f131_MESSAGEL, f134_MESSAGEA, f272_MESSAGEC, f274_MESSAGEH, CS);
            values29.put("DUMMY", Cobol.text(f284_DUMMYO, CS));
            DetCics.subfields(sub30, "DUMMY", f137_DUMMYL, f140_DUMMYA, f279_DUMMYC, f281_DUMMYH, CS);
            Bnk1caScreen screen31 = Bnk1caScreen.fromValues(values29);
            int[] planned32 = task.planned("SEND-MAP", "BNK1CA");
            if (planned32[0] == 0) task.sendMap("BNK1CA", "BNK1CAM", screen31, sub30, "ERASE", "CURSOR");
            Cobol.store(f438_EIBRESP, BigDecimal.valueOf(planned32[0]), false, CS);
            Cobol.store(f439_EIBRESP2, BigDecimal.valueOf(planned32[1]), false, CS);
            f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(planned32[0]), 8, true, false, CS);
            f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(planned32[1]), 8, true, false, CS);
            // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
            if (!(f2_WS_CICS_RESP == 0L)) {
                // INITIALIZE WS-FAIL-INFO
                pack_f4_WS_FAIL_INFO();
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 9, 70, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 85, 10, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 102, 10, 0, false, false, false), CS);
                unpack_f4_WS_FAIL_INFO();
                // MOVE 'BNK1CAC - SM010 - SEND MAP ERASE FAIL ' TO WS-CICS-FAIL-MSG
                f6_WS_CICS_FAIL_MSG = "BNK1CAC - SM010 - SEND MAP ERASE FAIL                                 ";
                // MOVE WS-CICS-RESP TO WS-CICS-RESP-DISP
                Cobol.move(BigDecimal.valueOf(f2_WS_CICS_RESP), f8_WS_CICS_RESP_DISP, CS);
                // MOVE WS-CICS-RESP2 TO WS-CICS-RESP2-DISP
                Cobol.move(BigDecimal.valueOf(f3_WS_CICS_RESP2), f10_WS_CICS_RESP2_DISP, CS);
                // INITIALIZE ABNDINFO-REC
                Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 12, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 20, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 24, 10, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 34, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 42, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 46, 8, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 81, 600, false), CS);
                // MOVE EIBRESP TO ABND-RESPCODE
                Cobol.move(f438_EIBRESP, f400_ABND_RESPCODE, CS);
                // MOVE EIBRESP2 TO ABND-RESP2CODE
                Cobol.move(f439_EIBRESP2, f401_ABND_RESP2CODE, CS);
                // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
                DetCics.putText(f394_ABND_APPLID, task.assignApplid(), CS);
                // MOVE EIBTASKN TO ABND-TASKNO-KEY
                Cobol.move(f413_EIBTASKN, f393_ABND_TASKNO_KEY, CS);
                // MOVE EIBTRNID TO ABND-TRANID
                Cobol.move(f412_EIBTRNID, f395_ABND_TRANID, CS);
                // PERFORM POPULATE-TIME-DATE
                perform(24, 26);
                // MOVE WS-ORIG-DATE TO ABND-DATE
                Cobol.move(f370_WS_ORIG_DATE, f396_ABND_DATE, CS);
                // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
                Cobol.string(f397_ABND_TIME, null, CS, Cobol.StringPart.size(f386_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f387_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f387_WS_TIME_NOW_GRP_MM));
                // MOVE WS-U-TIME TO ABND-UTIME-KEY
                Cobol.move(f369_WS_U_TIME, f392_ABND_UTIME_KEY, CS);
                // MOVE 'HBNK' TO ABND-CODE
                Cobol.move("HBNK", f398_ABND_CODE, CS);
                // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
                DetCics.putText(f399_ABND_PROGRAM, "BNK1CAC ", CS);
                // MOVE ZEROS TO ABND-SQLCODE
                Cobol.moveFigurative(Figurative.ZEROS, f402_ABND_SQLCODE, CS);
                // STRING 'SM010 -SEND MAP ERASE FAIL' DELIMITED BY SIZE, ' EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY SIZE, AB
                Cobol.string(f403_ABND_FREEFORM, null, CS, Cobol.StringPart.size("SM010 -SEND MAP ERASE FAIL", CS), Cobol.StringPart.size(" EIBRESP=", CS), Cobol.StringPart.size(f400_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f401_ABND_RESP2CODE));
                // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
                Storage cw35 = Cobol.commarea(f390_ABNDINFO_REC, 681);
                AbndprocDfhcommarea ca34 = out_AbndprocDfhcommarea(Cobol.commarea(f390_ABNDINFO_REC, 681), 0);
                String lr33 = task.link(f389_WS_ABEND_PGM.strip(), ca34, 681, cw35.bytes);
                if ("NORMAL".equals(lr33)) {
                    if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca34, cw35, 0); }
                    Cobol.commareaBack(cw35, f390_ABNDINFO_REC);
                }
                String exit36 = task.abendExit();
                if (exit36 != null) return GOTO | paragraph(exit36);
                if (task.ended()) throw abended();
                Cobol.store(f438_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr33)), false, CS);
                Cobol.store(f439_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
                if (DetCics.resp(lr33) != 0) {
                    int to = condition(DetCics.condition(DetCics.resp(lr33)));
                    if (to >= 0) return GOTO | to;
                }
                // PERFORM ABEND-THIS-TASK
                perform(21, 23);
            }
            // GO TO SM999
            if (true) return GOTO | 17;
        }
        // IF SEND-DATAONLY
        if (isSendDataonly()) {
            // EXEC CICS SEND MAP('BNK1CA') MAPSET('BNK1CAM') FROM(BNK1CAO) DATAONLY CURSOR RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
            java.util.Map<String, String> values37 = new java.util.LinkedHashMap<>();
            CicsTask.MapSubfields sub38 = new CicsTask.MapSubfields();
            values37.put("COMPANY", Cobol.text(f151_COMPANYO, CS));
            DetCics.subfields(sub38, "COMPANY", f23_COMPANYL, f26_COMPANYA, f146_COMPANYC, f148_COMPANYH, CS);
            values37.put("CUSTNO", Cobol.text(f158_CUSTNOO, CS));
            DetCics.subfields(sub38, "CUSTNO", f29_CUSTNOL, f32_CUSTNOA, f153_CUSTNOC, f155_CUSTNOH, CS);
            values37.put("ACCTYP", Cobol.text(f165_ACCTYPO, CS));
            DetCics.subfields(sub38, "ACCTYP", f35_ACCTYPL, f38_ACCTYPA, f160_ACCTYPC, f162_ACCTYPH, CS);
            values37.put("INTRT", Cobol.text(f172_INTRTO, CS));
            DetCics.subfields(sub38, "INTRT", f41_INTRTL, f44_INTRTA, f167_INTRTC, f169_INTRTH, CS);
            values37.put("OVERDR", Cobol.text(f179_OVERDRO, CS));
            DetCics.subfields(sub38, "OVERDR", f47_OVERDRL, f50_OVERDRA, f174_OVERDRC, f176_OVERDRH, CS);
            values37.put("ACCNO", Cobol.text(f186_ACCNOO, CS));
            DetCics.subfields(sub38, "ACCNO", f53_ACCNOL, f56_ACCNOA, f181_ACCNOC, f183_ACCNOH, CS);
            values37.put("SRTCD", Cobol.text(f193_SRTCDO, CS));
            DetCics.subfields(sub38, "SRTCD", f59_SRTCDL, f62_SRTCDA, f188_SRTCDC, f190_SRTCDH, CS);
            values37.put("OPENDD", Cobol.text(f200_OPENDDO, CS));
            DetCics.subfields(sub38, "OPENDD", f65_OPENDDL, f68_OPENDDA, f195_OPENDDC, f197_OPENDDH, CS);
            values37.put("OPENMM", Cobol.text(f207_OPENMMO, CS));
            DetCics.subfields(sub38, "OPENMM", f71_OPENMML, f74_OPENMMA, f202_OPENMMC, f204_OPENMMH, CS);
            values37.put("OPENYY", Cobol.text(f214_OPENYYO, CS));
            DetCics.subfields(sub38, "OPENYY", f77_OPENYYL, f80_OPENYYA, f209_OPENYYC, f211_OPENYYH, CS);
            values37.put("LSTMDD", Cobol.text(f221_LSTMDDO, CS));
            DetCics.subfields(sub38, "LSTMDD", f83_LSTMDDL, f86_LSTMDDA, f216_LSTMDDC, f218_LSTMDDH, CS);
            values37.put("LSTMMM", Cobol.text(f228_LSTMMMO, CS));
            DetCics.subfields(sub38, "LSTMMM", f89_LSTMMML, f92_LSTMMMA, f223_LSTMMMC, f225_LSTMMMH, CS);
            values37.put("LSTMYY", Cobol.text(f235_LSTMYYO, CS));
            DetCics.subfields(sub38, "LSTMYY", f95_LSTMYYL, f98_LSTMYYA, f230_LSTMYYC, f232_LSTMYYH, CS);
            values37.put("NSTMTDD", Cobol.text(f242_NSTMTDDO, CS));
            DetCics.subfields(sub38, "NSTMTDD", f101_NSTMTDDL, f104_NSTMTDDA, f237_NSTMTDDC, f239_NSTMTDDH, CS);
            values37.put("NSTMTMM", Cobol.text(f249_NSTMTMMO, CS));
            DetCics.subfields(sub38, "NSTMTMM", f107_NSTMTMML, f110_NSTMTMMA, f244_NSTMTMMC, f246_NSTMTMMH, CS);
            values37.put("NSTMTYY", Cobol.text(f256_NSTMTYYO, CS));
            DetCics.subfields(sub38, "NSTMTYY", f113_NSTMTYYL, f116_NSTMTYYA, f251_NSTMTYYC, f253_NSTMTYYH, CS);
            values37.put("AVAIL", Cobol.text(f263_AVAILO, CS));
            DetCics.subfields(sub38, "AVAIL", f119_AVAILL, f122_AVAILA, f258_AVAILC, f260_AVAILH, CS);
            values37.put("ACTBAL", Cobol.text(f270_ACTBALO, CS));
            DetCics.subfields(sub38, "ACTBAL", f125_ACTBALL, f128_ACTBALA, f265_ACTBALC, f267_ACTBALH, CS);
            values37.put("MESSAGE", Cobol.text(f277_MESSAGEO, CS));
            DetCics.subfields(sub38, "MESSAGE", f131_MESSAGEL, f134_MESSAGEA, f272_MESSAGEC, f274_MESSAGEH, CS);
            values37.put("DUMMY", Cobol.text(f284_DUMMYO, CS));
            DetCics.subfields(sub38, "DUMMY", f137_DUMMYL, f140_DUMMYA, f279_DUMMYC, f281_DUMMYH, CS);
            Bnk1caScreen screen39 = Bnk1caScreen.fromValues(values37);
            int[] planned40 = task.planned("SEND-MAP", "BNK1CA");
            if (planned40[0] == 0) task.sendMap("BNK1CA", "BNK1CAM", screen39, sub38, "CURSOR", "DATAONLY");
            Cobol.store(f438_EIBRESP, BigDecimal.valueOf(planned40[0]), false, CS);
            Cobol.store(f439_EIBRESP2, BigDecimal.valueOf(planned40[1]), false, CS);
            f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(planned40[0]), 8, true, false, CS);
            f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(planned40[1]), 8, true, false, CS);
            // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
            if (!(f2_WS_CICS_RESP == 0L)) {
                // INITIALIZE WS-FAIL-INFO
                pack_f4_WS_FAIL_INFO();
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 9, 70, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 85, 10, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 102, 10, 0, false, false, false), CS);
                unpack_f4_WS_FAIL_INFO();
                // MOVE 'BNK1CAC - SM010 - SEND MAP DATAONLY FAIL ' TO WS-CICS-FAIL-MSG
                f6_WS_CICS_FAIL_MSG = "BNK1CAC - SM010 - SEND MAP DATAONLY FAIL                              ";
                // MOVE WS-CICS-RESP TO WS-CICS-RESP-DISP
                Cobol.move(BigDecimal.valueOf(f2_WS_CICS_RESP), f8_WS_CICS_RESP_DISP, CS);
                // MOVE WS-CICS-RESP2 TO WS-CICS-RESP2-DISP
                Cobol.move(BigDecimal.valueOf(f3_WS_CICS_RESP2), f10_WS_CICS_RESP2_DISP, CS);
                // INITIALIZE ABNDINFO-REC
                Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 12, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 20, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 24, 10, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 34, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 42, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 46, 8, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 81, 600, false), CS);
                // MOVE EIBRESP TO ABND-RESPCODE
                Cobol.move(f438_EIBRESP, f400_ABND_RESPCODE, CS);
                // MOVE EIBRESP2 TO ABND-RESP2CODE
                Cobol.move(f439_EIBRESP2, f401_ABND_RESP2CODE, CS);
                // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
                DetCics.putText(f394_ABND_APPLID, task.assignApplid(), CS);
                // MOVE EIBTASKN TO ABND-TASKNO-KEY
                Cobol.move(f413_EIBTASKN, f393_ABND_TASKNO_KEY, CS);
                // MOVE EIBTRNID TO ABND-TRANID
                Cobol.move(f412_EIBTRNID, f395_ABND_TRANID, CS);
                // PERFORM POPULATE-TIME-DATE
                perform(24, 26);
                // MOVE WS-ORIG-DATE TO ABND-DATE
                Cobol.move(f370_WS_ORIG_DATE, f396_ABND_DATE, CS);
                // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
                Cobol.string(f397_ABND_TIME, null, CS, Cobol.StringPart.size(f386_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f387_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f387_WS_TIME_NOW_GRP_MM));
                // MOVE WS-U-TIME TO ABND-UTIME-KEY
                Cobol.move(f369_WS_U_TIME, f392_ABND_UTIME_KEY, CS);
                // MOVE 'HBNK' TO ABND-CODE
                Cobol.move("HBNK", f398_ABND_CODE, CS);
                // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
                DetCics.putText(f399_ABND_PROGRAM, "BNK1CAC ", CS);
                // MOVE ZEROS TO ABND-SQLCODE
                Cobol.moveFigurative(Figurative.ZEROS, f402_ABND_SQLCODE, CS);
                // STRING 'SM010 - SEND MAP DATAONLY Fail' DELIMITED BY SIZE, ' EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY SIZE
                Cobol.string(f403_ABND_FREEFORM, null, CS, Cobol.StringPart.size("SM010 - SEND MAP DATAONLY Fail", CS), Cobol.StringPart.size(" EIBRESP=", CS), Cobol.StringPart.size(f400_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f401_ABND_RESP2CODE));
                // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
                Storage cw43 = Cobol.commarea(f390_ABNDINFO_REC, 681);
                AbndprocDfhcommarea ca42 = out_AbndprocDfhcommarea(Cobol.commarea(f390_ABNDINFO_REC, 681), 0);
                String lr41 = task.link(f389_WS_ABEND_PGM.strip(), ca42, 681, cw43.bytes);
                if ("NORMAL".equals(lr41)) {
                    if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca42, cw43, 0); }
                    Cobol.commareaBack(cw43, f390_ABNDINFO_REC);
                }
                String exit44 = task.abendExit();
                if (exit44 != null) return GOTO | paragraph(exit44);
                if (task.ended()) throw abended();
                Cobol.store(f438_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr41)), false, CS);
                Cobol.store(f439_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
                if (DetCics.resp(lr41) != 0) {
                    int to = condition(DetCics.condition(DetCics.resp(lr41)));
                    if (to >= 0) return GOTO | to;
                }
                // PERFORM ABEND-THIS-TASK
                perform(21, 23);
            }
            // GO TO SM999
            if (true) return GOTO | 17;
        }
        // IF SEND-DATAONLY-ALARM
        if (isSendDataonlyAlarm()) {
            // EXEC CICS SEND MAP('BNK1CA') MAPSET('BNK1CAM') FROM(BNK1CAO) DATAONLY ALARM CURSOR RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
            java.util.Map<String, String> values45 = new java.util.LinkedHashMap<>();
            CicsTask.MapSubfields sub46 = new CicsTask.MapSubfields();
            values45.put("COMPANY", Cobol.text(f151_COMPANYO, CS));
            DetCics.subfields(sub46, "COMPANY", f23_COMPANYL, f26_COMPANYA, f146_COMPANYC, f148_COMPANYH, CS);
            values45.put("CUSTNO", Cobol.text(f158_CUSTNOO, CS));
            DetCics.subfields(sub46, "CUSTNO", f29_CUSTNOL, f32_CUSTNOA, f153_CUSTNOC, f155_CUSTNOH, CS);
            values45.put("ACCTYP", Cobol.text(f165_ACCTYPO, CS));
            DetCics.subfields(sub46, "ACCTYP", f35_ACCTYPL, f38_ACCTYPA, f160_ACCTYPC, f162_ACCTYPH, CS);
            values45.put("INTRT", Cobol.text(f172_INTRTO, CS));
            DetCics.subfields(sub46, "INTRT", f41_INTRTL, f44_INTRTA, f167_INTRTC, f169_INTRTH, CS);
            values45.put("OVERDR", Cobol.text(f179_OVERDRO, CS));
            DetCics.subfields(sub46, "OVERDR", f47_OVERDRL, f50_OVERDRA, f174_OVERDRC, f176_OVERDRH, CS);
            values45.put("ACCNO", Cobol.text(f186_ACCNOO, CS));
            DetCics.subfields(sub46, "ACCNO", f53_ACCNOL, f56_ACCNOA, f181_ACCNOC, f183_ACCNOH, CS);
            values45.put("SRTCD", Cobol.text(f193_SRTCDO, CS));
            DetCics.subfields(sub46, "SRTCD", f59_SRTCDL, f62_SRTCDA, f188_SRTCDC, f190_SRTCDH, CS);
            values45.put("OPENDD", Cobol.text(f200_OPENDDO, CS));
            DetCics.subfields(sub46, "OPENDD", f65_OPENDDL, f68_OPENDDA, f195_OPENDDC, f197_OPENDDH, CS);
            values45.put("OPENMM", Cobol.text(f207_OPENMMO, CS));
            DetCics.subfields(sub46, "OPENMM", f71_OPENMML, f74_OPENMMA, f202_OPENMMC, f204_OPENMMH, CS);
            values45.put("OPENYY", Cobol.text(f214_OPENYYO, CS));
            DetCics.subfields(sub46, "OPENYY", f77_OPENYYL, f80_OPENYYA, f209_OPENYYC, f211_OPENYYH, CS);
            values45.put("LSTMDD", Cobol.text(f221_LSTMDDO, CS));
            DetCics.subfields(sub46, "LSTMDD", f83_LSTMDDL, f86_LSTMDDA, f216_LSTMDDC, f218_LSTMDDH, CS);
            values45.put("LSTMMM", Cobol.text(f228_LSTMMMO, CS));
            DetCics.subfields(sub46, "LSTMMM", f89_LSTMMML, f92_LSTMMMA, f223_LSTMMMC, f225_LSTMMMH, CS);
            values45.put("LSTMYY", Cobol.text(f235_LSTMYYO, CS));
            DetCics.subfields(sub46, "LSTMYY", f95_LSTMYYL, f98_LSTMYYA, f230_LSTMYYC, f232_LSTMYYH, CS);
            values45.put("NSTMTDD", Cobol.text(f242_NSTMTDDO, CS));
            DetCics.subfields(sub46, "NSTMTDD", f101_NSTMTDDL, f104_NSTMTDDA, f237_NSTMTDDC, f239_NSTMTDDH, CS);
            values45.put("NSTMTMM", Cobol.text(f249_NSTMTMMO, CS));
            DetCics.subfields(sub46, "NSTMTMM", f107_NSTMTMML, f110_NSTMTMMA, f244_NSTMTMMC, f246_NSTMTMMH, CS);
            values45.put("NSTMTYY", Cobol.text(f256_NSTMTYYO, CS));
            DetCics.subfields(sub46, "NSTMTYY", f113_NSTMTYYL, f116_NSTMTYYA, f251_NSTMTYYC, f253_NSTMTYYH, CS);
            values45.put("AVAIL", Cobol.text(f263_AVAILO, CS));
            DetCics.subfields(sub46, "AVAIL", f119_AVAILL, f122_AVAILA, f258_AVAILC, f260_AVAILH, CS);
            values45.put("ACTBAL", Cobol.text(f270_ACTBALO, CS));
            DetCics.subfields(sub46, "ACTBAL", f125_ACTBALL, f128_ACTBALA, f265_ACTBALC, f267_ACTBALH, CS);
            values45.put("MESSAGE", Cobol.text(f277_MESSAGEO, CS));
            DetCics.subfields(sub46, "MESSAGE", f131_MESSAGEL, f134_MESSAGEA, f272_MESSAGEC, f274_MESSAGEH, CS);
            values45.put("DUMMY", Cobol.text(f284_DUMMYO, CS));
            DetCics.subfields(sub46, "DUMMY", f137_DUMMYL, f140_DUMMYA, f279_DUMMYC, f281_DUMMYH, CS);
            Bnk1caScreen screen47 = Bnk1caScreen.fromValues(values45);
            int[] planned48 = task.planned("SEND-MAP", "BNK1CA");
            if (planned48[0] == 0) task.sendMap("BNK1CA", "BNK1CAM", screen47, sub46, "ALARM", "CURSOR", "DATAONLY");
            Cobol.store(f438_EIBRESP, BigDecimal.valueOf(planned48[0]), false, CS);
            Cobol.store(f439_EIBRESP2, BigDecimal.valueOf(planned48[1]), false, CS);
            f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(planned48[0]), 8, true, false, CS);
            f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(planned48[1]), 8, true, false, CS);
            // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
            if (!(f2_WS_CICS_RESP == 0L)) {
                // INITIALIZE WS-FAIL-INFO
                pack_f4_WS_FAIL_INFO();
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 9, 70, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 85, 10, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 102, 10, 0, false, false, false), CS);
                unpack_f4_WS_FAIL_INFO();
                // MOVE 'BNK1CAC - SM010 - SEND MAP DATAONLY ALARM FAIL ' TO WS-CICS-FAIL-MSG
                f6_WS_CICS_FAIL_MSG = "BNK1CAC - SM010 - SEND MAP DATAONLY ALARM FAIL                        ";
                // MOVE WS-CICS-RESP TO WS-CICS-RESP-DISP
                Cobol.move(BigDecimal.valueOf(f2_WS_CICS_RESP), f8_WS_CICS_RESP_DISP, CS);
                // MOVE WS-CICS-RESP2 TO WS-CICS-RESP2-DISP
                Cobol.move(BigDecimal.valueOf(f3_WS_CICS_RESP2), f10_WS_CICS_RESP2_DISP, CS);
                // INITIALIZE ABNDINFO-REC
                Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 12, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 20, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 24, 10, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 34, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 42, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 46, 8, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 81, 600, false), CS);
                // MOVE EIBRESP TO ABND-RESPCODE
                Cobol.move(f438_EIBRESP, f400_ABND_RESPCODE, CS);
                // MOVE EIBRESP2 TO ABND-RESP2CODE
                Cobol.move(f439_EIBRESP2, f401_ABND_RESP2CODE, CS);
                // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
                DetCics.putText(f394_ABND_APPLID, task.assignApplid(), CS);
                // MOVE EIBTASKN TO ABND-TASKNO-KEY
                Cobol.move(f413_EIBTASKN, f393_ABND_TASKNO_KEY, CS);
                // MOVE EIBTRNID TO ABND-TRANID
                Cobol.move(f412_EIBTRNID, f395_ABND_TRANID, CS);
                // PERFORM POPULATE-TIME-DATE
                perform(24, 26);
                // MOVE WS-ORIG-DATE TO ABND-DATE
                Cobol.move(f370_WS_ORIG_DATE, f396_ABND_DATE, CS);
                // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
                Cobol.string(f397_ABND_TIME, null, CS, Cobol.StringPart.size(f386_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f387_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f387_WS_TIME_NOW_GRP_MM));
                // MOVE WS-U-TIME TO ABND-UTIME-KEY
                Cobol.move(f369_WS_U_TIME, f392_ABND_UTIME_KEY, CS);
                // MOVE 'HBNK' TO ABND-CODE
                Cobol.move("HBNK", f398_ABND_CODE, CS);
                // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
                DetCics.putText(f399_ABND_PROGRAM, "BNK1CAC ", CS);
                // MOVE ZEROS TO ABND-SQLCODE
                Cobol.moveFigurative(Figurative.ZEROS, f402_ABND_SQLCODE, CS);
                // STRING 'SM010 - SEND MAP DATAONLY ALARM fail' DELIMITED BY SIZE, ' EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED B
                Cobol.string(f403_ABND_FREEFORM, null, CS, Cobol.StringPart.size("SM010 - SEND MAP DATAONLY ALARM fail", CS), Cobol.StringPart.size(" EIBRESP=", CS), Cobol.StringPart.size(f400_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f401_ABND_RESP2CODE));
                // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
                Storage cw51 = Cobol.commarea(f390_ABNDINFO_REC, 681);
                AbndprocDfhcommarea ca50 = out_AbndprocDfhcommarea(Cobol.commarea(f390_ABNDINFO_REC, 681), 0);
                String lr49 = task.link(f389_WS_ABEND_PGM.strip(), ca50, 681, cw51.bytes);
                if ("NORMAL".equals(lr49)) {
                    if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca50, cw51, 0); }
                    Cobol.commareaBack(cw51, f390_ABNDINFO_REC);
                }
                String exit52 = task.abendExit();
                if (exit52 != null) return GOTO | paragraph(exit52);
                if (task.ended()) throw abended();
                Cobol.store(f438_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr49)), false, CS);
                Cobol.store(f439_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
                if (DetCics.resp(lr49) != 0) {
                    int to = condition(DetCics.condition(DetCics.resp(lr49)));
                    if (to >= 0) return GOTO | to;
                }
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
        String text53 = Cobol.text(f18_END_OF_SESSION_MESSAGE, CS);
        int[] planned54 = task.planned("SEND-TEXT", "-");
        if (planned54[0] == 0) task.sendText(text53.substring(0, Math.min(text53.length(), 13)), 13, "ERASE", "FREEKB");
        Cobol.store(f438_EIBRESP, BigDecimal.valueOf(planned54[0]), false, CS);
        Cobol.store(f439_EIBRESP2, BigDecimal.valueOf(planned54[1]), false, CS);
        f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(planned54[0]), 8, true, false, CS);
        f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(planned54[1]), 8, true, false, CS);
        // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
        if (!(f2_WS_CICS_RESP == 0L)) {
            // INITIALIZE WS-FAIL-INFO
            pack_f4_WS_FAIL_INFO();
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 9, 70, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 85, 10, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 102, 10, 0, false, false, false), CS);
            unpack_f4_WS_FAIL_INFO();
            // MOVE 'BNK1CAC - STM010 - SEND TEXT FAIL' TO WS-CICS-FAIL-MSG
            f6_WS_CICS_FAIL_MSG = "BNK1CAC - STM010 - SEND TEXT FAIL                                     ";
            // MOVE WS-CICS-RESP TO WS-CICS-RESP-DISP
            Cobol.move(BigDecimal.valueOf(f2_WS_CICS_RESP), f8_WS_CICS_RESP_DISP, CS);
            // MOVE WS-CICS-RESP2 TO WS-CICS-RESP2-DISP
            Cobol.move(BigDecimal.valueOf(f3_WS_CICS_RESP2), f10_WS_CICS_RESP2_DISP, CS);
            // INITIALIZE ABNDINFO-REC
            Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 12, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 20, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 24, 10, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 34, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 42, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 46, 8, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f390_ABNDINFO_REC.storage(), f390_ABNDINFO_REC.offset() + 81, 600, false), CS);
            // MOVE EIBRESP TO ABND-RESPCODE
            Cobol.move(f438_EIBRESP, f400_ABND_RESPCODE, CS);
            // MOVE EIBRESP2 TO ABND-RESP2CODE
            Cobol.move(f439_EIBRESP2, f401_ABND_RESP2CODE, CS);
            // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
            DetCics.putText(f394_ABND_APPLID, task.assignApplid(), CS);
            // MOVE EIBTASKN TO ABND-TASKNO-KEY
            Cobol.move(f413_EIBTASKN, f393_ABND_TASKNO_KEY, CS);
            // MOVE EIBTRNID TO ABND-TRANID
            Cobol.move(f412_EIBTRNID, f395_ABND_TRANID, CS);
            // PERFORM POPULATE-TIME-DATE
            perform(24, 26);
            // MOVE WS-ORIG-DATE TO ABND-DATE
            Cobol.move(f370_WS_ORIG_DATE, f396_ABND_DATE, CS);
            // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
            Cobol.string(f397_ABND_TIME, null, CS, Cobol.StringPart.size(f386_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f387_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f387_WS_TIME_NOW_GRP_MM));
            // MOVE WS-U-TIME TO ABND-UTIME-KEY
            Cobol.move(f369_WS_U_TIME, f392_ABND_UTIME_KEY, CS);
            // MOVE 'HBNK' TO ABND-CODE
            Cobol.move("HBNK", f398_ABND_CODE, CS);
            // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
            DetCics.putText(f399_ABND_PROGRAM, "BNK1CAC ", CS);
            // MOVE ZEROS TO ABND-SQLCODE
            Cobol.moveFigurative(Figurative.ZEROS, f402_ABND_SQLCODE, CS);
            // STRING 'STM010 - SEND TEXT FAIL' DELIMITED BY SIZE, ' EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY SIZE, ABND-
            Cobol.string(f403_ABND_FREEFORM, null, CS, Cobol.StringPart.size("STM010 - SEND TEXT FAIL", CS), Cobol.StringPart.size(" EIBRESP=", CS), Cobol.StringPart.size(f400_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f401_ABND_RESP2CODE));
            // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
            Storage cw57 = Cobol.commarea(f390_ABNDINFO_REC, 681);
            AbndprocDfhcommarea ca56 = out_AbndprocDfhcommarea(Cobol.commarea(f390_ABNDINFO_REC, 681), 0);
            String lr55 = task.link(f389_WS_ABEND_PGM.strip(), ca56, 681, cw57.bytes);
            if ("NORMAL".equals(lr55)) {
                if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca56, cw57, 0); }
                Cobol.commareaBack(cw57, f390_ABNDINFO_REC);
            }
            String exit58 = task.abendExit();
            if (exit58 != null) return GOTO | paragraph(exit58);
            if (task.ended()) throw abended();
            Cobol.store(f438_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr55)), false, CS);
            Cobol.store(f439_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
            if (DetCics.resp(lr55) != 0) {
                int to = condition(DetCics.condition(DetCics.resp(lr55)));
                if (to >= 0) return GOTO | to;
            }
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
        String exit59 = task.abend("HBNK".strip());
        if (exit59 == null) throw abended();
        if (true) return GOTO | paragraph(exit59);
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
        Cobol.store(f369_WS_U_TIME, BigDecimal.valueOf(task.asktime()), false, CS);
        // EXEC CICS FORMATTIME ABSTIME(WS-U-TIME) DDMMYYYY(WS-ORIG-DATE) TIME(WS-TIME-NOW) DATESEP END-EXEC
        Cobol.move(CicsTask.formatDate(Cobol.num(f369_WS_U_TIME, CS).longValue(), "DDMMYYYY", "/"), f370_WS_ORIG_DATE, CS);
        Cobol.move(CicsTask.formatTime(Cobol.num(f369_WS_U_TIME, CS).longValue(), ""), f384_WS_TIME_NOW, CS);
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
