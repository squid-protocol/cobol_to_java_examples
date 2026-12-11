// gitgalaxy-det-port: COBOL BNK1TFN (BNK1TFN.cbl), translated by rule, statement for statement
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
 * BNK1TFN: a deterministic port (gitgalaxy/tools/cobol_to_java/det). Storage is the program's own bytes;
 * each statement is the runtime's (cobolrt) rule for it; untranslated statements throw Hole.
 * Statements: 349, translated 349, holes 0.
 */
@Service
public class Bnk1tfnService extends DetProgram implements Bnk1tfnServicePort {

    private static final Charset CS = Cobol.recordCharset(CobolRecords.charset());
    public static final String COBOLRT_VERSION = "0.1.0";
    public static final CobolProfile PROFILE = new CobolProfile(CobolProfile.TruncMode.STD, CobolProfile.NumprocMode.NOPFD, CobolProfile.ArithMode.COMPAT, false, false, false, "IBM037", CobolProfile.ZonedataMode.PFD);
    private static final BigDecimal DM1 = new BigDecimal("-1");
    private static final BigDecimal D0 = new BigDecimal("0");
    private static final BigDecimal D1 = new BigDecimal("1");
    private static final BigDecimal D2 = new BigDecimal("2");

    private static final byte[] IMAGE_s_WS_CICS_WORK_AREA = Base64.getDecoder().decode(String.join("",
            "AAAAAAAAAAA="));
    private static final byte[] IMAGE_s_WS_FAIL_INFO = Base64.getDecoder().decode(String.join("",
            "Qk5LMVRGTiAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICBSRVNQPTAwMDAwMDAwMDAgUkVTUDI9MDAwMDAwMDAwMCBBQkVORElORyBUQVNLLg=="));
    private static final byte[] IMAGE_s_SWITCHES = Base64.getDecoder().decode(String.join("",
            "WQ=="));
    private static final byte[] IMAGE_s_FLAGS = Base64.getDecoder().decode(String.join("",
            "IA=="));
    private static final byte[] IMAGE_s_ACTION_ALPHA = Base64.getDecoder().decode(String.join("",
            "MA=="));
    private static final byte[] IMAGE_s_END_OF_SESSION_MESSAGE = Base64.getDecoder().decode(String.join("",
            "U2Vzc2lvbiBFbmRlZA=="));
    private static final byte[] IMAGE_s_BNK1TFI = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgAAAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgAAAgICAgICAgICAgICAgIAAAICAgICAgICAgICAgICAAACAgICAgICAgICAgICAgICAgICAAACAgICAgICAgICAgICAgAAAgICAgICAgICAgICAgIAAAICAgICAgICAgICAgAAAgICAgICAgICAgICAAACAgICAgICAgICAgICAgICAgICAgAAAgICAgICAgICAgICAgICAgICAgIAAAICAgICAgICAgICAgICAgICAgICAAACAgICAgICAgICAgICAgICAgICAgAAAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgAAAgICAgICAg"));
    private static final byte[] IMAGE_s_DFHAID = Base64.getDecoder().decode(String.join("",
            "ACdfaj1XWGgiJT4sMTIzNDU2Nzg5OiNAQUJDREVGR0hJWy48"));
    private static final byte[] IMAGE_s_WS_AMOUNT_AS_FLOAT = Base64.getDecoder().decode(String.join("",
            "AAAAAAAAAAA="));
    private static final byte[] IMAGE_s_WS_NUM_COUNT_TOTAL = Base64.getDecoder().decode(String.join("",
            "AAAAAA=="));
    private static final byte[] IMAGE_s_WS_NUM_COUNT_POINT = Base64.getDecoder().decode(String.join("",
            "AAAAAA=="));
    private static final byte[] IMAGE_s_WS_NUM_COUNT_SPACE = Base64.getDecoder().decode(String.join("",
            "AAAAAA=="));
    private static final byte[] IMAGE_s_WS_NUM_COUNT_MINUS = Base64.getDecoder().decode(String.join("",
            "AAAAAA=="));
    private static final byte[] IMAGE_s_WS_AMOUNT_UNSTR = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_WS_AMOUNT_UNSTR_REVERSE = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_COMM_DOB_SPLIT = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDA="));
    private static final byte[] IMAGE_s_COMM_ADDR_SPLIT = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_WS_CONVERSIONA = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_WS_CONVERSIONB = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_SUBPGM_PARMS = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMCAg"));
    private static final byte[] IMAGE_s_WS_COMMAREA = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMA=="));
    private static final byte[] IMAGE_s_FROM_AVAILABLE_BALANCE_DISPLAY = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_FROM_ACTUAL_BALANCE_DISPLAY = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_TO_AVAILABLE_BALANCE_DISPLAY = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_TO_ACTUAL_BALANCE_DISPLAY = Base64.getDecoder().decode(String.join("",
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
            "MDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA",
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
    private final Storage s_BNK1TFI = new Storage(IMAGE_s_BNK1TFI.length);
    private final Storage s_DFHAID = new Storage(IMAGE_s_DFHAID.length);
    private final Storage s_WS_AMOUNT_AS_FLOAT = new Storage(IMAGE_s_WS_AMOUNT_AS_FLOAT.length);
    private final Storage s_WS_NUM_COUNT_TOTAL = new Storage(IMAGE_s_WS_NUM_COUNT_TOTAL.length);
    private final Storage s_WS_NUM_COUNT_POINT = new Storage(IMAGE_s_WS_NUM_COUNT_POINT.length);
    private final Storage s_WS_NUM_COUNT_SPACE = new Storage(IMAGE_s_WS_NUM_COUNT_SPACE.length);
    private final Storage s_WS_NUM_COUNT_MINUS = new Storage(IMAGE_s_WS_NUM_COUNT_MINUS.length);
    private final Storage s_WS_AMOUNT_UNSTR = new Storage(IMAGE_s_WS_AMOUNT_UNSTR.length);
    private final Storage s_WS_AMOUNT_UNSTR_REVERSE = new Storage(IMAGE_s_WS_AMOUNT_UNSTR_REVERSE.length);
    private final Storage s_COMM_DOB_SPLIT = new Storage(IMAGE_s_COMM_DOB_SPLIT.length);
    private final Storage s_COMM_ADDR_SPLIT = new Storage(IMAGE_s_COMM_ADDR_SPLIT.length);
    private final Storage s_WS_CONVERSIONA = new Storage(IMAGE_s_WS_CONVERSIONA.length);
    private final Storage s_WS_CONVERSIONB = new Storage(IMAGE_s_WS_CONVERSIONB.length);
    private final Storage s_SUBPGM_PARMS = new Storage(IMAGE_s_SUBPGM_PARMS.length);
    private final Storage s_WS_COMMAREA = new Storage(IMAGE_s_WS_COMMAREA.length);
    private final Storage s_FROM_AVAILABLE_BALANCE_DISPLAY = new Storage(IMAGE_s_FROM_AVAILABLE_BALANCE_DISPLAY.length);
    private final Storage s_FROM_ACTUAL_BALANCE_DISPLAY = new Storage(IMAGE_s_FROM_ACTUAL_BALANCE_DISPLAY.length);
    private final Storage s_TO_AVAILABLE_BALANCE_DISPLAY = new Storage(IMAGE_s_TO_AVAILABLE_BALANCE_DISPLAY.length);
    private final Storage s_TO_ACTUAL_BALANCE_DISPLAY = new Storage(IMAGE_s_TO_ACTUAL_BALANCE_DISPLAY.length);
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
    private final Field f21_BNK1TFI = Field.group(s_BNK1TFI, 0, 375);
    private final Field f23_COMPANYL = Field.binary(s_BNK1TFI, 12, 4, 0, true, false);
    private final Field f26_COMPANYA = Field.alphanumeric(s_BNK1TFI, 14, 1, false);
    private final Field f28_COMPANYI = Field.alphanumeric(s_BNK1TFI, 20, 58, false);
    private final Field f29_FACCNOL = Field.binary(s_BNK1TFI, 78, 4, 0, true, false);
    private final Field f32_FACCNOA = Field.alphanumeric(s_BNK1TFI, 80, 1, false);
    private final Field f34_FACCNOI = Field.alphanumeric(s_BNK1TFI, 86, 8, false);
    private final Field f35_TACCNOL = Field.binary(s_BNK1TFI, 94, 4, 0, true, false);
    private final Field f38_TACCNOA = Field.alphanumeric(s_BNK1TFI, 96, 1, false);
    private final Field f40_TACCNOI = Field.alphanumeric(s_BNK1TFI, 102, 8, false);
    private final Field f41_AMTL = Field.binary(s_BNK1TFI, 110, 4, 0, true, false);
    private final Field f44_AMTA = Field.alphanumeric(s_BNK1TFI, 112, 1, false);
    private final Field f46_AMTI = Field.alphanumeric(s_BNK1TFI, 118, 13, false);
    private final Field f47_FACCNO2L = Field.binary(s_BNK1TFI, 131, 4, 0, true, false);
    private final Field f50_FACCNO2A = Field.alphanumeric(s_BNK1TFI, 133, 1, false);
    private final Field f52_FACCNO2I = Field.alphanumeric(s_BNK1TFI, 139, 8, false);
    private final Field f53_TACCNO2L = Field.binary(s_BNK1TFI, 147, 4, 0, true, false);
    private final Field f56_TACCNO2A = Field.alphanumeric(s_BNK1TFI, 149, 1, false);
    private final Field f58_TACCNO2I = Field.alphanumeric(s_BNK1TFI, 155, 8, false);
    private final Field f59_FSORTCL = Field.binary(s_BNK1TFI, 163, 4, 0, true, false);
    private final Field f62_FSORTCA = Field.alphanumeric(s_BNK1TFI, 165, 1, false);
    private final Field f64_FSORTCI = Field.alphanumeric(s_BNK1TFI, 171, 6, false);
    private final Field f65_TSORTCL = Field.binary(s_BNK1TFI, 177, 4, 0, true, false);
    private final Field f68_TSORTCA = Field.alphanumeric(s_BNK1TFI, 179, 1, false);
    private final Field f70_TSORTCI = Field.alphanumeric(s_BNK1TFI, 185, 6, false);
    private final Field f71_FACTBALL = Field.binary(s_BNK1TFI, 191, 4, 0, true, false);
    private final Field f74_FACTBALA = Field.alphanumeric(s_BNK1TFI, 193, 1, false);
    private final Field f76_FACTBALI = Field.alphanumeric(s_BNK1TFI, 199, 14, false);
    private final Field f77_TACTBALL = Field.binary(s_BNK1TFI, 213, 4, 0, true, false);
    private final Field f80_TACTBALA = Field.alphanumeric(s_BNK1TFI, 215, 1, false);
    private final Field f82_TACTBALI = Field.alphanumeric(s_BNK1TFI, 221, 14, false);
    private final Field f83_FAVBALL = Field.binary(s_BNK1TFI, 235, 4, 0, true, false);
    private final Field f86_FAVBALA = Field.alphanumeric(s_BNK1TFI, 237, 1, false);
    private final Field f88_FAVBALI = Field.alphanumeric(s_BNK1TFI, 243, 14, false);
    private final Field f89_TAVBALL = Field.binary(s_BNK1TFI, 257, 4, 0, true, false);
    private final Field f92_TAVBALA = Field.alphanumeric(s_BNK1TFI, 259, 1, false);
    private final Field f94_TAVBALI = Field.alphanumeric(s_BNK1TFI, 265, 14, false);
    private final Field f95_MESSAGEL = Field.binary(s_BNK1TFI, 279, 4, 0, true, false);
    private final Field f98_MESSAGEA = Field.alphanumeric(s_BNK1TFI, 281, 1, false);
    private final Field f100_MESSAGEI = Field.alphanumeric(s_BNK1TFI, 287, 79, false);
    private final Field f101_DUMMYL = Field.binary(s_BNK1TFI, 366, 4, 0, true, false);
    private final Field f104_DUMMYA = Field.alphanumeric(s_BNK1TFI, 368, 1, false);
    private final Field f106_DUMMYI = Field.alphanumeric(s_BNK1TFI, 374, 1, false);
    private final Field f107_BNK1TFO = Field.group(s_BNK1TFI, 0, 375);
    private final Field f110_COMPANYC = Field.alphanumeric(s_BNK1TFI, 15, 1, false);
    private final Field f112_COMPANYH = Field.alphanumeric(s_BNK1TFI, 17, 1, false);
    private final Field f115_COMPANYO = Field.alphanumeric(s_BNK1TFI, 20, 58, false);
    private final Field f117_FACCNOC = Field.alphanumeric(s_BNK1TFI, 81, 1, false);
    private final Field f119_FACCNOH = Field.alphanumeric(s_BNK1TFI, 83, 1, false);
    private final Field f122_FACCNOO = Field.alphanumeric(s_BNK1TFI, 86, 8, false);
    private final Field f124_TACCNOC = Field.alphanumeric(s_BNK1TFI, 97, 1, false);
    private final Field f126_TACCNOH = Field.alphanumeric(s_BNK1TFI, 99, 1, false);
    private final Field f129_TACCNOO = Field.alphanumeric(s_BNK1TFI, 102, 8, false);
    private final Field f131_AMTC = Field.alphanumeric(s_BNK1TFI, 113, 1, false);
    private final Field f133_AMTH = Field.alphanumeric(s_BNK1TFI, 115, 1, false);
    private final Field f136_AMTO = Field.alphanumeric(s_BNK1TFI, 118, 13, false);
    private final Field f138_FACCNO2C = Field.alphanumeric(s_BNK1TFI, 134, 1, false);
    private final Field f140_FACCNO2H = Field.alphanumeric(s_BNK1TFI, 136, 1, false);
    private final Field f143_FACCNO2O = Field.alphanumeric(s_BNK1TFI, 139, 8, false);
    private final Field f145_TACCNO2C = Field.alphanumeric(s_BNK1TFI, 150, 1, false);
    private final Field f147_TACCNO2H = Field.alphanumeric(s_BNK1TFI, 152, 1, false);
    private final Field f150_TACCNO2O = Field.alphanumeric(s_BNK1TFI, 155, 8, false);
    private final Field f152_FSORTCC = Field.alphanumeric(s_BNK1TFI, 166, 1, false);
    private final Field f154_FSORTCH = Field.alphanumeric(s_BNK1TFI, 168, 1, false);
    private final Field f157_FSORTCO = Field.alphanumeric(s_BNK1TFI, 171, 6, false);
    private final Field f159_TSORTCC = Field.alphanumeric(s_BNK1TFI, 180, 1, false);
    private final Field f161_TSORTCH = Field.alphanumeric(s_BNK1TFI, 182, 1, false);
    private final Field f164_TSORTCO = Field.alphanumeric(s_BNK1TFI, 185, 6, false);
    private final Field f166_FACTBALC = Field.alphanumeric(s_BNK1TFI, 194, 1, false);
    private final Field f168_FACTBALH = Field.alphanumeric(s_BNK1TFI, 196, 1, false);
    private final Field f171_FACTBALO = Field.alphanumeric(s_BNK1TFI, 199, 14, false);
    private final Field f173_TACTBALC = Field.alphanumeric(s_BNK1TFI, 216, 1, false);
    private final Field f175_TACTBALH = Field.alphanumeric(s_BNK1TFI, 218, 1, false);
    private final Field f178_TACTBALO = Field.alphanumeric(s_BNK1TFI, 221, 14, false);
    private final Field f180_FAVBALC = Field.alphanumeric(s_BNK1TFI, 238, 1, false);
    private final Field f182_FAVBALH = Field.alphanumeric(s_BNK1TFI, 240, 1, false);
    private final Field f185_FAVBALO = Field.alphanumeric(s_BNK1TFI, 243, 14, false);
    private final Field f187_TAVBALC = Field.alphanumeric(s_BNK1TFI, 260, 1, false);
    private final Field f189_TAVBALH = Field.alphanumeric(s_BNK1TFI, 262, 1, false);
    private final Field f192_TAVBALO = Field.alphanumeric(s_BNK1TFI, 265, 14, false);
    private final Field f194_MESSAGEC = Field.alphanumeric(s_BNK1TFI, 282, 1, false);
    private final Field f196_MESSAGEH = Field.alphanumeric(s_BNK1TFI, 284, 1, false);
    private final Field f199_MESSAGEO = Field.alphanumeric(s_BNK1TFI, 287, 79, false);
    private final Field f201_DUMMYC = Field.alphanumeric(s_BNK1TFI, 369, 1, false);
    private final Field f203_DUMMYH = Field.alphanumeric(s_BNK1TFI, 371, 1, false);
    private final Field f206_DUMMYO = Field.alphanumeric(s_BNK1TFI, 374, 1, false);
    private final Field f207_DFHAID = Field.group(s_DFHAID, 0, 36);
    private final Field f208_DFHNULL = Field.alphanumeric(s_DFHAID, 0, 1, false);
    private final Field f209_DFHENTER = Field.alphanumeric(s_DFHAID, 1, 1, false);
    private final Field f210_DFHCLEAR = Field.alphanumeric(s_DFHAID, 2, 1, false);
    private final Field f211_DFHCLRP = Field.alphanumeric(s_DFHAID, 3, 1, false);
    private final Field f212_DFHPEN = Field.alphanumeric(s_DFHAID, 4, 1, false);
    private final Field f213_DFHOPID = Field.alphanumeric(s_DFHAID, 5, 1, false);
    private final Field f214_DFHMSRE = Field.alphanumeric(s_DFHAID, 6, 1, false);
    private final Field f215_DFHSTRF = Field.alphanumeric(s_DFHAID, 7, 1, false);
    private final Field f216_DFHTRIG = Field.alphanumeric(s_DFHAID, 8, 1, false);
    private final Field f217_DFHPA1 = Field.alphanumeric(s_DFHAID, 9, 1, false);
    private final Field f218_DFHPA2 = Field.alphanumeric(s_DFHAID, 10, 1, false);
    private final Field f219_DFHPA3 = Field.alphanumeric(s_DFHAID, 11, 1, false);
    private final Field f220_DFHPF1 = Field.alphanumeric(s_DFHAID, 12, 1, false);
    private final Field f221_DFHPF2 = Field.alphanumeric(s_DFHAID, 13, 1, false);
    private final Field f222_DFHPF3 = Field.alphanumeric(s_DFHAID, 14, 1, false);
    private final Field f223_DFHPF4 = Field.alphanumeric(s_DFHAID, 15, 1, false);
    private final Field f224_DFHPF5 = Field.alphanumeric(s_DFHAID, 16, 1, false);
    private final Field f225_DFHPF6 = Field.alphanumeric(s_DFHAID, 17, 1, false);
    private final Field f226_DFHPF7 = Field.alphanumeric(s_DFHAID, 18, 1, false);
    private final Field f227_DFHPF8 = Field.alphanumeric(s_DFHAID, 19, 1, false);
    private final Field f228_DFHPF9 = Field.alphanumeric(s_DFHAID, 20, 1, false);
    private final Field f229_DFHPF10 = Field.alphanumeric(s_DFHAID, 21, 1, false);
    private final Field f230_DFHPF11 = Field.alphanumeric(s_DFHAID, 22, 1, false);
    private final Field f231_DFHPF12 = Field.alphanumeric(s_DFHAID, 23, 1, false);
    private final Field f232_DFHPF13 = Field.alphanumeric(s_DFHAID, 24, 1, false);
    private final Field f233_DFHPF14 = Field.alphanumeric(s_DFHAID, 25, 1, false);
    private final Field f234_DFHPF15 = Field.alphanumeric(s_DFHAID, 26, 1, false);
    private final Field f235_DFHPF16 = Field.alphanumeric(s_DFHAID, 27, 1, false);
    private final Field f236_DFHPF17 = Field.alphanumeric(s_DFHAID, 28, 1, false);
    private final Field f237_DFHPF18 = Field.alphanumeric(s_DFHAID, 29, 1, false);
    private final Field f238_DFHPF19 = Field.alphanumeric(s_DFHAID, 30, 1, false);
    private final Field f239_DFHPF20 = Field.alphanumeric(s_DFHAID, 31, 1, false);
    private final Field f240_DFHPF21 = Field.alphanumeric(s_DFHAID, 32, 1, false);
    private final Field f241_DFHPF22 = Field.alphanumeric(s_DFHAID, 33, 1, false);
    private final Field f242_DFHPF23 = Field.alphanumeric(s_DFHAID, 34, 1, false);
    private final Field f243_DFHPF24 = Field.alphanumeric(s_DFHAID, 35, 1, false);
    private final Field f244_WS_AMOUNT_AS_FLOAT = Field.hfp(s_WS_AMOUNT_AS_FLOAT, 0, true);
    private final Field f245_WS_NUM_COUNT_TOTAL = Field.binary(s_WS_NUM_COUNT_TOTAL, 0, 8, 0, true, false);
    private final Field f246_WS_NUM_COUNT_POINT = Field.binary(s_WS_NUM_COUNT_POINT, 0, 8, 0, true, false);
    private final Field f247_WS_NUM_COUNT_SPACE = Field.binary(s_WS_NUM_COUNT_SPACE, 0, 8, 0, true, false);
    private final Field f248_WS_NUM_COUNT_MINUS = Field.binary(s_WS_NUM_COUNT_MINUS, 0, 8, 0, true, false);
    private final Field f249_WS_AMOUNT_UNSTR = Field.alphanumeric(s_WS_AMOUNT_UNSTR, 0, 13, false);
    private final Field f251_WS_AMOUNT_UNSTR_REVERSE = Field.alphanumeric(s_WS_AMOUNT_UNSTR_REVERSE, 0, 13, false);
    private final Field f276_SUBPGM_PARMS = Field.group(s_SUBPGM_PARMS, 0, 90);
    private final Field f277_SUBPGM_FACCNO = Field.zoned(s_SUBPGM_PARMS, 0, 8, 0, false, false, false);
    private final Field f278_SUBPGM_FSCODE = Field.zoned(s_SUBPGM_PARMS, 8, 6, 0, false, false, false);
    private final Field f279_SUBPGM_TACCNO = Field.zoned(s_SUBPGM_PARMS, 14, 8, 0, false, false, false);
    private final Field f280_SUBPGM_TSCODE = Field.zoned(s_SUBPGM_PARMS, 22, 6, 0, false, false, false);
    private final Field f281_SUBPGM_AMT = Field.zoned(s_SUBPGM_PARMS, 28, 12, 2, true, false, false);
    private final Field f282_SUBPGM_FAVBAL = Field.zoned(s_SUBPGM_PARMS, 40, 12, 2, true, false, false);
    private final Field f283_SUBPGM_FACTBAL = Field.zoned(s_SUBPGM_PARMS, 52, 12, 2, true, false, false);
    private final Field f284_SUBPGM_TAVBAL = Field.zoned(s_SUBPGM_PARMS, 64, 12, 2, true, false, false);
    private final Field f285_SUBPGM_TACTBAL = Field.zoned(s_SUBPGM_PARMS, 76, 12, 2, true, false, false);
    private final Field f286_SUBPGM_FAIL_CODE = Field.alphanumeric(s_SUBPGM_PARMS, 88, 1, false);
    private final Field f287_SUBPGM_SUCCESS = Field.alphanumeric(s_SUBPGM_PARMS, 89, 1, false);
    private final Field f288_WS_COMMAREA = Field.group(s_WS_COMMAREA, 0, 28);
    private final Field f293_FROM_AVAILABLE_BALANCE_DISPLAY = Field.numericEdited(s_FROM_AVAILABLE_BALANCE_DISPLAY, 0, 14, "+9999999999.99", false);
    private final Field f294_FROM_ACTUAL_BALANCE_DISPLAY = Field.numericEdited(s_FROM_ACTUAL_BALANCE_DISPLAY, 0, 14, "+9999999999.99", false);
    private final Field f295_TO_AVAILABLE_BALANCE_DISPLAY = Field.numericEdited(s_TO_AVAILABLE_BALANCE_DISPLAY, 0, 14, "+9999999999.99", false);
    private final Field f296_TO_ACTUAL_BALANCE_DISPLAY = Field.numericEdited(s_TO_ACTUAL_BALANCE_DISPLAY, 0, 14, "+9999999999.99", false);
    private final Field f297_WS_U_TIME = Field.packed(s_WS_U_TIME, 0, 15, 0, true);
    private final Field f298_WS_ORIG_DATE = Field.alphanumeric(s_WS_ORIG_DATE, 0, 10, false);
    private final Field f312_WS_TIME_NOW = Field.zoned(s_WS_TIME_DATA, 0, 6, 0, false, false, false);
    private final Field f314_WS_TIME_NOW_GRP_HH = Field.zoned(s_WS_TIME_DATA, 0, 2, 0, false, false, false);
    private final Field f315_WS_TIME_NOW_GRP_MM = Field.zoned(s_WS_TIME_DATA, 2, 2, 0, false, false, false);
    private final Field f318_ABNDINFO_REC = Field.group(s_ABNDINFO_REC, 0, 681);
    private final Field f320_ABND_UTIME_KEY = Field.packed(s_ABNDINFO_REC, 0, 15, 0, true);
    private final Field f321_ABND_TASKNO_KEY = Field.zoned(s_ABNDINFO_REC, 8, 4, 0, false, false, false);
    private final Field f322_ABND_APPLID = Field.alphanumeric(s_ABNDINFO_REC, 12, 8, false);
    private final Field f323_ABND_TRANID = Field.alphanumeric(s_ABNDINFO_REC, 20, 4, false);
    private final Field f324_ABND_DATE = Field.alphanumeric(s_ABNDINFO_REC, 24, 10, false);
    private final Field f325_ABND_TIME = Field.alphanumeric(s_ABNDINFO_REC, 34, 8, false);
    private final Field f326_ABND_CODE = Field.alphanumeric(s_ABNDINFO_REC, 42, 4, false);
    private final Field f327_ABND_PROGRAM = Field.alphanumeric(s_ABNDINFO_REC, 46, 8, false);
    private final Field f328_ABND_RESPCODE = Field.zoned(s_ABNDINFO_REC, 54, 8, 0, true, true, true);
    private final Field f329_ABND_RESP2CODE = Field.zoned(s_ABNDINFO_REC, 63, 8, 0, true, true, true);
    private final Field f330_ABND_SQLCODE = Field.zoned(s_ABNDINFO_REC, 72, 8, 0, true, true, true);
    private final Field f331_ABND_FREEFORM = Field.alphanumeric(s_ABNDINFO_REC, 81, 600, false);
    private final Field f337_EIBTIME = Field.packed(s_DFHEIBLK, 0, 7, 0, true);
    private final Field f338_EIBDATE = Field.packed(s_DFHEIBLK, 4, 7, 0, true);
    private final Field f339_EIBTRNID = Field.alphanumeric(s_DFHEIBLK, 8, 4, false);
    private final Field f340_EIBTASKN = Field.packed(s_DFHEIBLK, 12, 7, 0, true);
    private final Field f341_EIBTRMID = Field.alphanumeric(s_DFHEIBLK, 16, 4, false);
    private final Field f344_EIBCALEN = Field.binary(s_DFHEIBLK, 24, 4, 0, true, false);
    private final Field f345_EIBAID = Field.alphanumeric(s_DFHEIBLK, 26, 1, false);
    private final Field f365_EIBRESP = Field.binary(s_DFHEIBLK, 76, 8, 0, true, false);
    private final Field f366_EIBRESP2 = Field.binary(s_DFHEIBLK, 80, 8, 0, true, false);
    private final Field f368_GG_RETURN_CODE = Field.binary(s_GG_RETURN_CODE, 0, 4, 0, true, false);
    private long f2_WS_CICS_RESP;  // WS-CICS-RESP PIC S9(8) BINARY
    private long f3_WS_CICS_RESP2;  // WS-CICS-RESP2 PIC S9(8) BINARY
    private String f6_WS_CICS_FAIL_MSG;  // WS-CICS-FAIL-MSG PIC X(70)
    private String f13_VALID_DATA_SW;  // VALID-DATA-SW PIC X
    private String f15_SEND_FLAG;  // SEND-FLAG PIC X
    private BigDecimal f17_ACTION_NUM;  // ACTION-NUM PIC 9 DISPLAY
    private long f19_RESPONSE_CODE;  // RESPONSE-CODE PIC S9(8) BINARY
    private String f20_COMMUNICATION_AREA;  // COMMUNICATION-AREA PIC X
    private long f250_WS_AMOUNT_UNSTR_L;  // WS-AMOUNT-UNSTR-L PIC S9(8) BINARY
    private BigDecimal f253_COMM_DOB_SPLIT_DD;  // COMM-DOB-SPLIT-DD PIC 99 DISPLAY
    private BigDecimal f254_COMM_DOB_SPLIT_MM;  // COMM-DOB-SPLIT-MM PIC 99 DISPLAY
    private BigDecimal f255_COMM_DOB_SPLIT_YYYY;  // COMM-DOB-SPLIT-YYYY PIC 9999 DISPLAY
    private String f257_COMM_ADDR_SPLIT1;  // COMM-ADDR-SPLIT1 PIC X(60)
    private String f258_COMM_ADDR_SPLIT2;  // COMM-ADDR-SPLIT2 PIC X(60)
    private String f259_COMM_ADDR_SPLIT3;  // COMM-ADDR-SPLIT3 PIC X(40)
    private BigDecimal f272_WS_CONVERTED_VAL1;  // WS-CONVERTED-VAL1 PIC S9(10)V99 DISPLAY
    private BigDecimal f273_WS_CONVERTED_VAL2;  // WS-CONVERTED-VAL2 PIC S9(10)V99 DISPLAY
    private BigDecimal f274_WS_CONVERTED_VAL3;  // WS-CONVERTED-VAL3 PIC S9(10)V99 DISPLAY
    private BigDecimal f275_WS_CONVERTED_VAL4;  // WS-CONVERTED-VAL4 PIC S9(10)V99 DISPLAY
    private BigDecimal f289_WS_COMMAREA_FACCNO;  // WS-COMMAREA-FACCNO PIC 9(8) DISPLAY
    private BigDecimal f290_WS_COMMAREA_TACCNO;  // WS-COMMAREA-TACCNO PIC 9(8) DISPLAY
    private BigDecimal f291_WS_COMMAREA_AMT;  // WS-COMMAREA-AMT PIC 9(12) DISPLAY
    private String f292_COMPANY_NAME_FULL;  // COMPANY-NAME-FULL PIC X(32)
    private String f306_WS_ORIG_DATE_DD_X;  // WS-ORIG-DATE-DD-X PIC XX
    private String f308_WS_ORIG_DATE_MM_X;  // WS-ORIG-DATE-MM-X PIC XX
    private String f310_WS_ORIG_DATE_YYYY_X;  // WS-ORIG-DATE-YYYY-X PIC X(4)
    private String f317_WS_ABEND_PGM;  // WS-ABEND-PGM PIC X(8)
    /** WS-COMMAREA's bytes, its typed fields written into them first. */
    private Field pack_f288_WS_COMMAREA() {
        Cobol.store(Field.zoned(s_WS_COMMAREA, 0, 8, 0, false, false, false), f289_WS_COMMAREA_FACCNO, false, CS);
        Cobol.store(Field.zoned(s_WS_COMMAREA, 8, 8, 0, false, false, false), f290_WS_COMMAREA_TACCNO, false, CS);
        Cobol.store(Field.zoned(s_WS_COMMAREA, 16, 12, 0, false, false, false), f291_WS_COMMAREA_AMT, false, CS);
        return f288_WS_COMMAREA;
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
            java.util.Map.entry("PTD999", 29),
            java.util.Map.entry("PTD010", 28),
            java.util.Map.entry("POPULATE-TIME-DATE", 27),
            java.util.Map.entry("VA999", 26),
            java.util.Map.entry("VA010", 25),
            java.util.Map.entry("VALIDATE-AMOUNT", 24),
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
            java.util.Map.entry("GET-ACC-DATA", 12),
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

    private void in_Bnk1tfnWsCommarea(Bnk1tfnWsCommarea d, Storage s, int base) {
        if (d == null) {
            return;
        }
        Cobol.move(d.getWsCommareaFaccno() == null ? BigDecimal.ZERO : new BigDecimal(d.getWsCommareaFaccno().toString()), Field.zoned(s, base + 0, 8, 0, false, false, false), CS);
        Cobol.move(d.getWsCommareaTaccno() == null ? BigDecimal.ZERO : new BigDecimal(d.getWsCommareaTaccno().toString()), Field.zoned(s, base + 8, 8, 0, false, false, false), CS);
        Cobol.move(d.getWsCommareaAmt() == null ? BigDecimal.ZERO : new BigDecimal(d.getWsCommareaAmt().toString()), Field.zoned(s, base + 16, 12, 0, false, false, false), CS);
    }

    private void fill_Bnk1tfnWsCommarea(Bnk1tfnWsCommarea d, Storage s, int base) {
        d.setWsCommareaFaccno(Cobol.num(Field.zoned(s, base + 0, 8, 0, false, false, false), CS).intValue());
        d.setWsCommareaTaccno(Cobol.num(Field.zoned(s, base + 8, 8, 0, false, false, false), CS).intValue());
        d.setWsCommareaAmt(Cobol.num(Field.zoned(s, base + 16, 12, 0, false, false, false), CS).longValue());
    }

    private Bnk1tfnWsCommarea out_Bnk1tfnWsCommarea(Storage s, int base) {
        Bnk1tfnWsCommarea d = new Bnk1tfnWsCommarea();
        fill_Bnk1tfnWsCommarea(d, s, base);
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

    private void in_XfrfunDfhcommarea(XfrfunDfhcommarea d, Storage s, int base) {
        if (d == null) {
            return;
        }
        Cobol.move(d.getSubpgmFaccno() == null ? BigDecimal.ZERO : new BigDecimal(d.getSubpgmFaccno().toString()), Field.zoned(s, base + 0, 8, 0, false, false, false), CS);
        Cobol.move(d.getSubpgmFscode() == null ? BigDecimal.ZERO : new BigDecimal(d.getSubpgmFscode().toString()), Field.zoned(s, base + 8, 6, 0, false, false, false), CS);
        Cobol.move(d.getSubpgmTaccno() == null ? BigDecimal.ZERO : new BigDecimal(d.getSubpgmTaccno().toString()), Field.zoned(s, base + 14, 8, 0, false, false, false), CS);
        Cobol.move(d.getSubpgmTscode() == null ? BigDecimal.ZERO : new BigDecimal(d.getSubpgmTscode().toString()), Field.zoned(s, base + 22, 6, 0, false, false, false), CS);
        Cobol.move(d.getSubpgmAmt() == null ? BigDecimal.ZERO : new BigDecimal(d.getSubpgmAmt().toString()), Field.zoned(s, base + 28, 12, 2, true, false, false), CS);
        Cobol.move(d.getSubpgmFavbal() == null ? BigDecimal.ZERO : new BigDecimal(d.getSubpgmFavbal().toString()), Field.zoned(s, base + 40, 12, 2, true, false, false), CS);
        Cobol.move(d.getSubpgmFactbal() == null ? BigDecimal.ZERO : new BigDecimal(d.getSubpgmFactbal().toString()), Field.zoned(s, base + 52, 12, 2, true, false, false), CS);
        Cobol.move(d.getSubpgmTavbal() == null ? BigDecimal.ZERO : new BigDecimal(d.getSubpgmTavbal().toString()), Field.zoned(s, base + 64, 12, 2, true, false, false), CS);
        Cobol.move(d.getSubpgmTactbal() == null ? BigDecimal.ZERO : new BigDecimal(d.getSubpgmTactbal().toString()), Field.zoned(s, base + 76, 12, 2, true, false, false), CS);
        Cobol.move(d.getSubpgmFailCode() == null ? "" : d.getSubpgmFailCode(), Field.alphanumeric(s, base + 88, 1, false), CS);
        Cobol.move(d.getSubpgmSuccess() == null ? "" : d.getSubpgmSuccess(), Field.alphanumeric(s, base + 89, 1, false), CS);
    }

    private void fill_XfrfunDfhcommarea(XfrfunDfhcommarea d, Storage s, int base) {
        d.setSubpgmFaccno(Cobol.num(Field.zoned(s, base + 0, 8, 0, false, false, false), CS).intValue());
        d.setSubpgmFscode(Cobol.num(Field.zoned(s, base + 8, 6, 0, false, false, false), CS).intValue());
        d.setSubpgmTaccno(Cobol.num(Field.zoned(s, base + 14, 8, 0, false, false, false), CS).intValue());
        d.setSubpgmTscode(Cobol.num(Field.zoned(s, base + 22, 6, 0, false, false, false), CS).intValue());
        d.setSubpgmAmt(Cobol.num(Field.zoned(s, base + 28, 12, 2, true, false, false), CS));
        d.setSubpgmFavbal(Cobol.num(Field.zoned(s, base + 40, 12, 2, true, false, false), CS));
        d.setSubpgmFactbal(Cobol.num(Field.zoned(s, base + 52, 12, 2, true, false, false), CS));
        d.setSubpgmTavbal(Cobol.num(Field.zoned(s, base + 64, 12, 2, true, false, false), CS));
        d.setSubpgmTactbal(Cobol.num(Field.zoned(s, base + 76, 12, 2, true, false, false), CS));
        d.setSubpgmFailCode(Cobol.text(Field.alphanumeric(s, base + 88, 1, false), CS));
        d.setSubpgmSuccess(Cobol.text(Field.alphanumeric(s, base + 89, 1, false), CS));
    }

    private XfrfunDfhcommarea out_XfrfunDfhcommarea(Storage s, int base) {
        XfrfunDfhcommarea d = new XfrfunDfhcommarea();
        fill_XfrfunDfhcommarea(d, s, base);
        return d;
    }


    private final DatasetResolver datasets;
    private final CobolFiles files;
    private final MainframeClock clock;

    public Bnk1tfnService(DatasetResolver datasets, CobolFiles files, MainframeClock clock) {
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
        System.arraycopy(IMAGE_s_BNK1TFI, 0, s_BNK1TFI.bytes, 0, IMAGE_s_BNK1TFI.length);
        System.arraycopy(IMAGE_s_DFHAID, 0, s_DFHAID.bytes, 0, IMAGE_s_DFHAID.length);
        System.arraycopy(IMAGE_s_WS_AMOUNT_AS_FLOAT, 0, s_WS_AMOUNT_AS_FLOAT.bytes, 0, IMAGE_s_WS_AMOUNT_AS_FLOAT.length);
        System.arraycopy(IMAGE_s_WS_NUM_COUNT_TOTAL, 0, s_WS_NUM_COUNT_TOTAL.bytes, 0, IMAGE_s_WS_NUM_COUNT_TOTAL.length);
        System.arraycopy(IMAGE_s_WS_NUM_COUNT_POINT, 0, s_WS_NUM_COUNT_POINT.bytes, 0, IMAGE_s_WS_NUM_COUNT_POINT.length);
        System.arraycopy(IMAGE_s_WS_NUM_COUNT_SPACE, 0, s_WS_NUM_COUNT_SPACE.bytes, 0, IMAGE_s_WS_NUM_COUNT_SPACE.length);
        System.arraycopy(IMAGE_s_WS_NUM_COUNT_MINUS, 0, s_WS_NUM_COUNT_MINUS.bytes, 0, IMAGE_s_WS_NUM_COUNT_MINUS.length);
        System.arraycopy(IMAGE_s_WS_AMOUNT_UNSTR, 0, s_WS_AMOUNT_UNSTR.bytes, 0, IMAGE_s_WS_AMOUNT_UNSTR.length);
        System.arraycopy(IMAGE_s_WS_AMOUNT_UNSTR_REVERSE, 0, s_WS_AMOUNT_UNSTR_REVERSE.bytes, 0, IMAGE_s_WS_AMOUNT_UNSTR_REVERSE.length);
        System.arraycopy(IMAGE_s_COMM_DOB_SPLIT, 0, s_COMM_DOB_SPLIT.bytes, 0, IMAGE_s_COMM_DOB_SPLIT.length);
        System.arraycopy(IMAGE_s_COMM_ADDR_SPLIT, 0, s_COMM_ADDR_SPLIT.bytes, 0, IMAGE_s_COMM_ADDR_SPLIT.length);
        System.arraycopy(IMAGE_s_WS_CONVERSIONA, 0, s_WS_CONVERSIONA.bytes, 0, IMAGE_s_WS_CONVERSIONA.length);
        System.arraycopy(IMAGE_s_WS_CONVERSIONB, 0, s_WS_CONVERSIONB.bytes, 0, IMAGE_s_WS_CONVERSIONB.length);
        System.arraycopy(IMAGE_s_SUBPGM_PARMS, 0, s_SUBPGM_PARMS.bytes, 0, IMAGE_s_SUBPGM_PARMS.length);
        System.arraycopy(IMAGE_s_WS_COMMAREA, 0, s_WS_COMMAREA.bytes, 0, IMAGE_s_WS_COMMAREA.length);
        System.arraycopy(IMAGE_s_FROM_AVAILABLE_BALANCE_DISPLAY, 0, s_FROM_AVAILABLE_BALANCE_DISPLAY.bytes, 0, IMAGE_s_FROM_AVAILABLE_BALANCE_DISPLAY.length);
        System.arraycopy(IMAGE_s_FROM_ACTUAL_BALANCE_DISPLAY, 0, s_FROM_ACTUAL_BALANCE_DISPLAY.bytes, 0, IMAGE_s_FROM_ACTUAL_BALANCE_DISPLAY.length);
        System.arraycopy(IMAGE_s_TO_AVAILABLE_BALANCE_DISPLAY, 0, s_TO_AVAILABLE_BALANCE_DISPLAY.bytes, 0, IMAGE_s_TO_AVAILABLE_BALANCE_DISPLAY.length);
        System.arraycopy(IMAGE_s_TO_ACTUAL_BALANCE_DISPLAY, 0, s_TO_ACTUAL_BALANCE_DISPLAY.bytes, 0, IMAGE_s_TO_ACTUAL_BALANCE_DISPLAY.length);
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
        f250_WS_AMOUNT_UNSTR_L = 0L;
        f253_COMM_DOB_SPLIT_DD = new BigDecimal("0");
        f254_COMM_DOB_SPLIT_MM = new BigDecimal("0");
        f255_COMM_DOB_SPLIT_YYYY = new BigDecimal("0");
        f257_COMM_ADDR_SPLIT1 = "                                                            ";
        f258_COMM_ADDR_SPLIT2 = "                                                            ";
        f259_COMM_ADDR_SPLIT3 = "                                        ";
        f272_WS_CONVERTED_VAL1 = new BigDecimal("0");
        f273_WS_CONVERTED_VAL2 = new BigDecimal("0");
        f274_WS_CONVERTED_VAL3 = new BigDecimal("0");
        f275_WS_CONVERTED_VAL4 = new BigDecimal("0");
        f289_WS_COMMAREA_FACCNO = new BigDecimal("0");
        f290_WS_COMMAREA_TACCNO = new BigDecimal("0");
        f291_WS_COMMAREA_AMT = new BigDecimal("0");
        f292_COMPANY_NAME_FULL = "                                ";
        f306_WS_ORIG_DATE_DD_X = "  ";
        f308_WS_ORIG_DATE_MM_X = "  ";
        f310_WS_ORIG_DATE_YYYY_X = "    ";
        f317_WS_ABEND_PGM = "ABNDPROC";
        Cobol.moveFigurative(Figurative.ZEROS, f293_FROM_AVAILABLE_BALANCE_DISPLAY, CS);
        Cobol.moveFigurative(Figurative.ZEROS, f294_FROM_ACTUAL_BALANCE_DISPLAY, CS);
        Cobol.moveFigurative(Figurative.ZEROS, f295_TO_AVAILABLE_BALANCE_DISPLAY, CS);
        Cobol.moveFigurative(Figurative.ZEROS, f296_TO_ACTUAL_BALANCE_DISPLAY, CS);
    }

    /** The program run on its own (no JCL step, no CICS task, no caller): the PROCEDURE DIVISION from its
     *  initial storage; RETURN-CODE. */
    public int runProgram() {
        initialState();
        resetPerform();
        try {
            perform(0, 29);
        } catch (Goback g) {
            // the program ended
        }
        return Cobol.num(f368_GG_RETURN_CODE, CS).intValue();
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
            Cobol.move(task.transid(), f339_EIBTRNID, CS);
            Cobol.move(task.termid() == null ? "" : task.termid(), f341_EIBTRMID, CS);
            Cobol.store(f340_EIBTASKN, BigDecimal.valueOf(task.taskNumber()), false, CS);
            java.time.LocalDateTime now = task.now();
            Cobol.store(f338_EIBDATE, BigDecimal.valueOf((now.getYear() - 1900) * 1000L + now.getDayOfYear()), false, CS);
            Cobol.store(f337_EIBTIME, BigDecimal.valueOf(now.getHour() * 10000L + now.getMinute() * 100L + now.getSecond()), false, CS);
            switch (task.aid() == null ? "" : task.aid()) {
                case "NULL" -> Cobol.move(f208_DFHNULL, f345_EIBAID, CS);
                case "ENTER" -> Cobol.move(f209_DFHENTER, f345_EIBAID, CS);
                case "CLEAR" -> Cobol.move(f210_DFHCLEAR, f345_EIBAID, CS);
                case "CLRP" -> Cobol.move(f211_DFHCLRP, f345_EIBAID, CS);
                case "PEN" -> Cobol.move(f212_DFHPEN, f345_EIBAID, CS);
                case "OPID" -> Cobol.move(f213_DFHOPID, f345_EIBAID, CS);
                case "MSRE" -> Cobol.move(f214_DFHMSRE, f345_EIBAID, CS);
                case "STRF" -> Cobol.move(f215_DFHSTRF, f345_EIBAID, CS);
                case "TRIG" -> Cobol.move(f216_DFHTRIG, f345_EIBAID, CS);
                case "PA1" -> Cobol.move(f217_DFHPA1, f345_EIBAID, CS);
                case "PA2" -> Cobol.move(f218_DFHPA2, f345_EIBAID, CS);
                case "PA3" -> Cobol.move(f219_DFHPA3, f345_EIBAID, CS);
                case "PF1" -> Cobol.move(f220_DFHPF1, f345_EIBAID, CS);
                case "PF2" -> Cobol.move(f221_DFHPF2, f345_EIBAID, CS);
                case "PF3" -> Cobol.move(f222_DFHPF3, f345_EIBAID, CS);
                case "PF4" -> Cobol.move(f223_DFHPF4, f345_EIBAID, CS);
                case "PF5" -> Cobol.move(f224_DFHPF5, f345_EIBAID, CS);
                case "PF6" -> Cobol.move(f225_DFHPF6, f345_EIBAID, CS);
                case "PF7" -> Cobol.move(f226_DFHPF7, f345_EIBAID, CS);
                case "PF8" -> Cobol.move(f227_DFHPF8, f345_EIBAID, CS);
                case "PF9" -> Cobol.move(f228_DFHPF9, f345_EIBAID, CS);
                case "PF10" -> Cobol.move(f229_DFHPF10, f345_EIBAID, CS);
                case "PF11" -> Cobol.move(f230_DFHPF11, f345_EIBAID, CS);
                case "PF12" -> Cobol.move(f231_DFHPF12, f345_EIBAID, CS);
                case "PF13" -> Cobol.move(f232_DFHPF13, f345_EIBAID, CS);
                case "PF14" -> Cobol.move(f233_DFHPF14, f345_EIBAID, CS);
                case "PF15" -> Cobol.move(f234_DFHPF15, f345_EIBAID, CS);
                case "PF16" -> Cobol.move(f235_DFHPF16, f345_EIBAID, CS);
                case "PF17" -> Cobol.move(f236_DFHPF17, f345_EIBAID, CS);
                case "PF18" -> Cobol.move(f237_DFHPF18, f345_EIBAID, CS);
                case "PF19" -> Cobol.move(f238_DFHPF19, f345_EIBAID, CS);
                case "PF20" -> Cobol.move(f239_DFHPF20, f345_EIBAID, CS);
                case "PF21" -> Cobol.move(f240_DFHPF21, f345_EIBAID, CS);
                case "PF22" -> Cobol.move(f241_DFHPF22, f345_EIBAID, CS);
                case "PF23" -> Cobol.move(f242_DFHPF23, f345_EIBAID, CS);
                case "PF24" -> Cobol.move(f243_DFHPF24, f345_EIBAID, CS);
                default -> { }
            }
            Object ca = task.hasCommarea() ? task.commarea(Object.class) : null;
            int calen = 0;
            if (ca instanceof Bnk1tfnWsCommarea x) {
                in_Bnk1tfnWsCommarea(x, s_DFHCOMMAREA, 0);
                caBack = () -> fill_Bnk1tfnWsCommarea(x, s_DFHCOMMAREA, 0);
                calen = DetCics.eibCalen(task, 28);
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
            Cobol.store(f344_EIBCALEN, BigDecimal.valueOf(calen), false, CS);
            try {
                try {
                    perform(0, 29);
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

    public Bnk1tfnWsCommarea handleTransaction(String transid, Bnk1tfnWsCommarea request) {
        CicsTask.Region region = CicsTask.region();
        CicsTask task = region.transaction(transid, request);
        region.run(task, "BNK1TFN", this::runTask);
        if (task.returned(Object.class) instanceof byte[] wide) {
            Bnk1tfnWsCommarea read = wideAnswer(wide, Bnk1tfnWsCommarea.class);
            if (read == null) {
                read = codecAnswer(wide, Bnk1tfnWsCommarea.class);
            }
            if (read != null) {
                return read;
            }
        }
        return task.returned(Bnk1tfnWsCommarea.class);
    }

    public Bnk1tfnWsCommarea handleTransaction(String transid, Bnk1tfnWsCommarea request, byte[] area) {
        CicsTask.Region region = CicsTask.region();
        CicsTask task = region.transaction(transid, request, area);
        region.run(task, "BNK1TFN", this::runTask);
        lastAnswerBytes = task.returnedBytes();
        if (task.returned(Object.class) instanceof byte[] wide) {
            Bnk1tfnWsCommarea read = wideAnswer(wide, Bnk1tfnWsCommarea.class);
            if (read == null) {
                read = codecAnswer(wide, Bnk1tfnWsCommarea.class);
            }
            if (read != null) {
                return read;
            }
        }
        return task.returned(Bnk1tfnWsCommarea.class);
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
        if (type == Bnk1tfnWsCommarea.class) {
            return ebcdic.length < 28 ? null : type.cast(out_Bnk1tfnWsCommarea(wideStorage(ebcdic, 28), 0));
        }
        if (type == AbndprocDfhcommarea.class) {
            return ebcdic.length < 681 ? null : type.cast(out_AbndprocDfhcommarea(wideStorage(ebcdic, 681), 0));
        }
        if (type == XfrfunDfhcommarea.class) {
            return ebcdic.length < 90 ? null : type.cast(out_XfrfunDfhcommarea(wideStorage(ebcdic, 90), 0));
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
        if (dto instanceof Bnk1tfnWsCommarea d) {
            Storage s = wideStorage(ebcdic, 28);  // bytes no property names (FILLER) stay as passed
            in_Bnk1tfnWsCommarea(d, s, 0);
            return wideSame(s, ebcdic);
        }
        if (dto instanceof AbndprocDfhcommarea d) {
            Storage s = wideStorage(ebcdic, 681);  // bytes no property names (FILLER) stay as passed
            in_AbndprocDfhcommarea(d, s, 0);
            return wideSame(s, ebcdic);
        }
        if (dto instanceof XfrfunDfhcommarea d) {
            Storage s = wideStorage(ebcdic, 90);  // bytes no property names (FILLER) stay as passed
            in_XfrfunDfhcommarea(d, s, 0);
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
                perform(0, 29);
            } catch (Goback g) {
                // the program ended
            }
            return Cobol.num(f368_GG_RETURN_CODE, CS).intValue();
        } finally {
            Cobol.swapTruncBinary(truncBefore);
            Cobol.swapNumprocPfd(pfdBefore);
        }
    }

    @Override
    protected int paragraphCount() { return 30; }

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
        if ((Cobol.num(f344_EIBCALEN, CS).compareTo(BigDecimal.ZERO) == 0)) {
            // MOVE LOW-VALUE TO BNK1TFO
            Cobol.moveFigurative(Figurative.LOW_VALUES, f107_BNK1TFO, CS);
            // SET SEND-ERASE TO TRUE
            f15_SEND_FLAG = "1";
            // PERFORM SEND-MAP
            perform(15, 17);
        } else if ((((Cobol.compare(f345_EIBAID, f217_DFHPA1, CS) == 0 || Cobol.compare(f345_EIBAID, f218_DFHPA2, CS) == 0) || Cobol.compare(f345_EIBAID, f219_DFHPA3, CS) == 0))) {
            // CONTINUE
        } else if ((Cobol.compare(f345_EIBAID, f222_DFHPF3, CS) == 0)) {
            // EXEC CICS RETURN TRANSID('OMEN') IMMEDIATE RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
            int[] rr1 = task.returnImmediate("OMEN".strip(), null, null);
            if (rr1[0] == 0) { caBack.run(); throw new Goback(); }
            Cobol.store(f365_EIBRESP, BigDecimal.valueOf(rr1[0]), false, CS);
            Cobol.store(f366_EIBRESP2, BigDecimal.valueOf(rr1[1]), false, CS);
            f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(rr1[0]), 8, true, false, CS);
            f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(rr1[1]), 8, true, false, CS);
        } else if (((Cobol.compare(f345_EIBAID, f207_DFHAID, CS) == 0 || Cobol.compare(f345_EIBAID, f231_DFHPF12, CS) == 0))) {
            // PERFORM SEND-TERMINATION-MSG
            perform(18, 20);
            // EXEC CICS RETURN END-EXEC
            caBack.run();
            task.returnTransid(null, null);
            if (true) throw new Goback();
        } else if ((Cobol.compare(f345_EIBAID, f210_DFHCLEAR, CS) == 0)) {
            // EXEC CICS SEND CONTROL ERASE FREEKB END-EXEC
            task.sendControl(null, "ERASE", "FREEKB");
            Cobol.store(f365_EIBRESP, BigDecimal.valueOf(0), false, CS);
            Cobol.store(f366_EIBRESP2, BigDecimal.valueOf(0), false, CS);
            if (0 != 0) {
                int to = condition(DetCics.condition(0));
                if (to >= 0) return GOTO | to;
            }
            // EXEC CICS RETURN END-EXEC
            caBack.run();
            task.returnTransid(null, null);
            if (true) throw new Goback();
        } else if ((Cobol.compare(f345_EIBAID, f209_DFHENTER, CS) == 0)) {
            // PERFORM PROCESS-MAP
            perform(3, 5);
        } else if (true) {
            // MOVE LOW-VALUES TO BNK1TFO
            Cobol.moveFigurative(Figurative.LOW_VALUES, f107_BNK1TFO, CS);
            // MOVE 'Invalid key pressed.' TO MESSAGEO
            Cobol.move("Invalid key pressed.", f199_MESSAGEO, CS);
            // SET SEND-DATAONLY-ALARM TO TRUE
            f15_SEND_FLAG = "3";
            // PERFORM SEND-MAP
            perform(15, 17);
        }
        // EXEC CICS RETURN TRANSID('OTFN') COMMAREA(WS-COMMAREA) LENGTH(29) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
        pack_f288_WS_COMMAREA();
        int[] rr2 = task.returnTransidResp("OTFN".strip(), DetCics.commareaOut(out_Bnk1tfnWsCommarea(f288_WS_COMMAREA.storage(), f288_WS_COMMAREA.offset()), f288_WS_COMMAREA, 29, 28, CS), 29);
        if (rr2[0] == 0) { caBack.run(); throw new Goback(); }
        Cobol.store(f365_EIBRESP, BigDecimal.valueOf(rr2[0]), false, CS);
        Cobol.store(f366_EIBRESP2, BigDecimal.valueOf(rr2[1]), false, CS);
        f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(rr2[0]), 8, true, false, CS);
        f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(rr2[1]), 8, true, false, CS);
        // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
        if (!(f2_WS_CICS_RESP == 0L)) {
            // INITIALIZE ABNDINFO-REC
            Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 12, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 20, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 24, 10, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 34, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 42, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 46, 8, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 81, 600, false), CS);
            // MOVE EIBRESP TO ABND-RESPCODE
            Cobol.move(f365_EIBRESP, f328_ABND_RESPCODE, CS);
            // MOVE EIBRESP2 TO ABND-RESP2CODE
            Cobol.move(f366_EIBRESP2, f329_ABND_RESP2CODE, CS);
            // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
            DetCics.putText(f322_ABND_APPLID, task.assignApplid(), CS);
            // MOVE EIBTASKN TO ABND-TASKNO-KEY
            Cobol.move(f340_EIBTASKN, f321_ABND_TASKNO_KEY, CS);
            // MOVE EIBTRNID TO ABND-TRANID
            Cobol.move(f339_EIBTRNID, f323_ABND_TRANID, CS);
            // PERFORM POPULATE-TIME-DATE
            perform(27, 29);
            // MOVE WS-ORIG-DATE TO ABND-DATE
            Cobol.move(f298_WS_ORIG_DATE, f324_ABND_DATE, CS);
            // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
            Cobol.string(f325_ABND_TIME, null, CS, Cobol.StringPart.size(f314_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f315_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f315_WS_TIME_NOW_GRP_MM));
            // MOVE WS-U-TIME TO ABND-UTIME-KEY
            Cobol.move(f297_WS_U_TIME, f320_ABND_UTIME_KEY, CS);
            // MOVE 'HBNK' TO ABND-CODE
            Cobol.move("HBNK", f326_ABND_CODE, CS);
            // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
            DetCics.putText(f327_ABND_PROGRAM, "BNK1TFN ", CS);
            // MOVE ZEROS TO ABND-SQLCODE
            Cobol.moveFigurative(Figurative.ZEROS, f330_ABND_SQLCODE, CS);
            // STRING 'A010 - RETURN TRANSID(OCCS) FAIL.' DELIMITED BY SIZE, ' EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY S
            Cobol.string(f331_ABND_FREEFORM, null, CS, Cobol.StringPart.size("A010 - RETURN TRANSID(OCCS) FAIL.", CS), Cobol.StringPart.size(" EIBRESP=", CS), Cobol.StringPart.size(f328_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f329_ABND_RESP2CODE));
            // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
            Storage cw5 = Cobol.commarea(f318_ABNDINFO_REC, 681);
            AbndprocDfhcommarea ca4 = out_AbndprocDfhcommarea(Cobol.commarea(f318_ABNDINFO_REC, 681), 0);
            String lr3 = task.link(f317_WS_ABEND_PGM.strip(), ca4, 681, cw5.bytes);
            if ("NORMAL".equals(lr3)) {
                if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca4, cw5, 0); }
                Cobol.commareaBack(cw5, f318_ABNDINFO_REC);
            }
            String exit6 = task.abendExit();
            if (exit6 != null) return GOTO | paragraph(exit6);
            if (task.ended()) throw abended();
            Cobol.store(f365_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr3)), false, CS);
            Cobol.store(f366_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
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
            // MOVE 'BNK1TFN - A010 - RETURN TRANSID(OCCS) FAIL' TO WS-CICS-FAIL-MSG
            f6_WS_CICS_FAIL_MSG = "BNK1TFN - A010 - RETURN TRANSID(OCCS) FAIL                            ";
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
            // PERFORM GET-ACC-DATA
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
        // EXEC CICS RECEIVE MAP('BNK1TF') MAPSET('BNK1TFM') INTO(BNK1TFI) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
        int[] planned10 = task.planned("RECEIVE-MAP", "BNK1TF");
        java.util.Optional<Bnk1tfScreen> received7 = planned10[0] != 0 ? java.util.Optional.empty() : task.receive("BNK1TF", "BNK1TFM", Bnk1tfScreen.class);
        int resp9 = planned10[0] != 0 ? planned10[0] : received7.isPresent() ? 0 : 36;
        if (received7.isPresent()) {
            java.util.Arrays.fill(f21_BNK1TFI.storage().bytes, f21_BNK1TFI.offset(), f21_BNK1TFI.offset() + f21_BNK1TFI.length(), (byte) 0);
            java.util.Map<String, String> typed8 = received7.get().screenValues();
            if (typed8.get("COMPANY") != null) {
                DetCics.typed(f28_COMPANYI, f23_COMPANYL, typed8.get("COMPANY"), CS);
            }
            if (typed8.get("FACCNO") != null) {
                com.gitgalaxy.modernized.cobolrt.cics.DetJustify.place(f34_FACCNOI, f29_FACCNOL, typed8.get("FACCNO"), CS, "RIGHT,ZERO");
            }
            if (typed8.get("TACCNO") != null) {
                com.gitgalaxy.modernized.cobolrt.cics.DetJustify.place(f40_TACCNOI, f35_TACCNOL, typed8.get("TACCNO"), CS, "RIGHT,ZERO");
            }
            if (typed8.get("AMT") != null) {
                DetCics.typed(f46_AMTI, f41_AMTL, typed8.get("AMT"), CS);
            }
            if (typed8.get("FACCNO2") != null) {
                com.gitgalaxy.modernized.cobolrt.cics.DetJustify.place(f52_FACCNO2I, f47_FACCNO2L, typed8.get("FACCNO2"), CS, "RIGHT,ZERO");
            }
            if (typed8.get("TACCNO2") != null) {
                DetCics.typed(f58_TACCNO2I, f53_TACCNO2L, typed8.get("TACCNO2"), CS);
            }
            if (typed8.get("FSORTC") != null) {
                com.gitgalaxy.modernized.cobolrt.cics.DetJustify.place(f64_FSORTCI, f59_FSORTCL, typed8.get("FSORTC"), CS, "RIGHT,ZERO");
            }
            if (typed8.get("TSORTC") != null) {
                com.gitgalaxy.modernized.cobolrt.cics.DetJustify.place(f70_TSORTCI, f65_TSORTCL, typed8.get("TSORTC"), CS, "RIGHT,ZERO");
            }
            if (typed8.get("FACTBAL") != null) {
                DetCics.typed(f76_FACTBALI, f71_FACTBALL, typed8.get("FACTBAL"), CS);
            }
            if (typed8.get("TACTBAL") != null) {
                DetCics.typed(f82_TACTBALI, f77_TACTBALL, typed8.get("TACTBAL"), CS);
            }
            if (typed8.get("FAVBAL") != null) {
                DetCics.typed(f88_FAVBALI, f83_FAVBALL, typed8.get("FAVBAL"), CS);
            }
            if (typed8.get("TAVBAL") != null) {
                DetCics.typed(f94_TAVBALI, f89_TAVBALL, typed8.get("TAVBAL"), CS);
            }
            if (typed8.get("MESSAGE") != null) {
                DetCics.typed(f100_MESSAGEI, f95_MESSAGEL, typed8.get("MESSAGE"), CS);
            }
            if (typed8.get("DUMMY") != null) {
                DetCics.typed(f106_DUMMYI, f101_DUMMYL, typed8.get("DUMMY"), CS);
            }
        }
        Cobol.store(f365_EIBRESP, BigDecimal.valueOf(resp9), false, CS);
        Cobol.store(f366_EIBRESP2, BigDecimal.valueOf(0), false, CS);
        f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(resp9), 8, true, false, CS);
        f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(0), 8, true, false, CS);
        // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
        if (!(f2_WS_CICS_RESP == 0L)) {
            // INITIALIZE ABNDINFO-REC
            Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 12, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 20, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 24, 10, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 34, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 42, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 46, 8, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 81, 600, false), CS);
            // MOVE EIBRESP TO ABND-RESPCODE
            Cobol.move(f365_EIBRESP, f328_ABND_RESPCODE, CS);
            // MOVE EIBRESP2 TO ABND-RESP2CODE
            Cobol.move(f366_EIBRESP2, f329_ABND_RESP2CODE, CS);
            // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
            DetCics.putText(f322_ABND_APPLID, task.assignApplid(), CS);
            // MOVE EIBTASKN TO ABND-TASKNO-KEY
            Cobol.move(f340_EIBTASKN, f321_ABND_TASKNO_KEY, CS);
            // MOVE EIBTRNID TO ABND-TRANID
            Cobol.move(f339_EIBTRNID, f323_ABND_TRANID, CS);
            // PERFORM POPULATE-TIME-DATE
            perform(27, 29);
            // MOVE WS-ORIG-DATE TO ABND-DATE
            Cobol.move(f298_WS_ORIG_DATE, f324_ABND_DATE, CS);
            // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
            Cobol.string(f325_ABND_TIME, null, CS, Cobol.StringPart.size(f314_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f315_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f315_WS_TIME_NOW_GRP_MM));
            // MOVE WS-U-TIME TO ABND-UTIME-KEY
            Cobol.move(f297_WS_U_TIME, f320_ABND_UTIME_KEY, CS);
            // MOVE 'HBNK' TO ABND-CODE
            Cobol.move("HBNK", f326_ABND_CODE, CS);
            // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
            DetCics.putText(f327_ABND_PROGRAM, "BNK1TFN ", CS);
            // MOVE ZEROS TO ABND-SQLCODE
            Cobol.moveFigurative(Figurative.ZEROS, f330_ABND_SQLCODE, CS);
            // STRING 'RM010 - RECEIVE MAP FAIL.' DELIMITED BY SIZE, ' EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY SIZE, ABN
            Cobol.string(f331_ABND_FREEFORM, null, CS, Cobol.StringPart.size("RM010 - RECEIVE MAP FAIL.", CS), Cobol.StringPart.size(" EIBRESP=", CS), Cobol.StringPart.size(f328_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f329_ABND_RESP2CODE));
            // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
            Storage cw13 = Cobol.commarea(f318_ABNDINFO_REC, 681);
            AbndprocDfhcommarea ca12 = out_AbndprocDfhcommarea(Cobol.commarea(f318_ABNDINFO_REC, 681), 0);
            String lr11 = task.link(f317_WS_ABEND_PGM.strip(), ca12, 681, cw13.bytes);
            if ("NORMAL".equals(lr11)) {
                if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca12, cw13, 0); }
                Cobol.commareaBack(cw13, f318_ABNDINFO_REC);
            }
            String exit14 = task.abendExit();
            if (exit14 != null) return GOTO | paragraph(exit14);
            if (task.ended()) throw abended();
            Cobol.store(f365_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr11)), false, CS);
            Cobol.store(f366_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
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
            // MOVE 'BNK1TFN - RM010 - RECEIVE MAP FAIL ' TO WS-CICS-FAIL-MSG
            f6_WS_CICS_FAIL_MSG = "BNK1TFN - RM010 - RECEIVE MAP FAIL                                    ";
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
        // EXEC CICS BIF DEEDIT FIELD(FACCNOI) END-EXEC
        int resp15 = CicsTask.deeditResp(f34_FACCNOI.length());
        if (resp15 == 0) DetCics.deedit(f34_FACCNOI, f34_FACCNOI.length(), CS, REGION);
        Cobol.store(f365_EIBRESP, BigDecimal.valueOf(resp15), false, CS);
        Cobol.store(f366_EIBRESP2, BigDecimal.valueOf(0), false, CS);
        if (resp15 != 0) {
            int to = condition(DetCics.condition(resp15));
            if (to >= 0) return GOTO | to;
        }
        // IF FACCNOI NOT NUMERIC
        if (!(Cobol.isNumeric(f34_FACCNOI, CS))) {
            // MOVE 'Please enter a FROM account no ' TO MESSAGEO
            Cobol.move("Please enter a FROM account no  ", f199_MESSAGEO, CS);
            // MOVE 'N' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "N";
            // GO TO ED999
            if (true) return GOTO | 11;
        }
        // EXEC CICS BIF DEEDIT FIELD(TACCNOI) END-EXEC
        int resp16 = CicsTask.deeditResp(f40_TACCNOI.length());
        if (resp16 == 0) DetCics.deedit(f40_TACCNOI, f40_TACCNOI.length(), CS, REGION);
        Cobol.store(f365_EIBRESP, BigDecimal.valueOf(resp16), false, CS);
        Cobol.store(f366_EIBRESP2, BigDecimal.valueOf(0), false, CS);
        if (resp16 != 0) {
            int to = condition(DetCics.condition(resp16));
            if (to >= 0) return GOTO | to;
        }
        // IF TACCNOI NOT NUMERIC
        if (!(Cobol.isNumeric(f40_TACCNOI, CS))) {
            // MOVE 'Please enter a TO account no ' TO MESSAGEO
            Cobol.move("Please enter a TO account no    ", f199_MESSAGEO, CS);
            // MOVE 'N' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "N";
            // GO TO ED999
            if (true) return GOTO | 11;
        }
        // IF FACCNOI = TACCNOI
        if (Cobol.compare(f34_FACCNOI, f40_TACCNOI, CS) == 0) {
            // MOVE 'The FROM & TO account should be different ' TO MESSAGEO
            Cobol.move("The FROM & TO account should be different ", f199_MESSAGEO, CS);
            // MOVE 'N' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "N";
            // GO TO ED999
            if (true) return GOTO | 11;
        }
        // IF FACCNOI = '00000000' OR TACCNOI = '00000000'
        if ((Cobol.compare(f34_FACCNOI, "00000000", CS) == 0 || Cobol.compare(f40_TACCNOI, "00000000", CS) == 0)) {
            // MOVE 'Account no 00000000 is not valid ' TO MESSAGEO
            Cobol.move("Account no 00000000 is not valid          ", f199_MESSAGEO, CS);
            // MOVE 'N' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "N";
            // GO TO ED999
            if (true) return GOTO | 11;
        }
        // PERFORM VALIDATE-AMOUNT
        perform(24, 26);
        return 11;
    }

    /** ED999. */
    private int p11() {
        // EXIT
        return 12;
    }

    /** GET-ACC-DATA. */
    private int p12() {

        return 13;
    }

    /** GCD010. */
    private int p13() {
        // INITIALIZE SUBPGM-PARMS
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f276_SUBPGM_PARMS.storage(), f276_SUBPGM_PARMS.offset() + 0, 8, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f276_SUBPGM_PARMS.storage(), f276_SUBPGM_PARMS.offset() + 8, 6, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f276_SUBPGM_PARMS.storage(), f276_SUBPGM_PARMS.offset() + 14, 8, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f276_SUBPGM_PARMS.storage(), f276_SUBPGM_PARMS.offset() + 22, 6, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f276_SUBPGM_PARMS.storage(), f276_SUBPGM_PARMS.offset() + 28, 12, 2, true, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f276_SUBPGM_PARMS.storage(), f276_SUBPGM_PARMS.offset() + 40, 12, 2, true, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f276_SUBPGM_PARMS.storage(), f276_SUBPGM_PARMS.offset() + 52, 12, 2, true, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f276_SUBPGM_PARMS.storage(), f276_SUBPGM_PARMS.offset() + 64, 12, 2, true, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f276_SUBPGM_PARMS.storage(), f276_SUBPGM_PARMS.offset() + 76, 12, 2, true, false, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f276_SUBPGM_PARMS.storage(), f276_SUBPGM_PARMS.offset() + 88, 1, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f276_SUBPGM_PARMS.storage(), f276_SUBPGM_PARMS.offset() + 89, 1, false), CS);
        // MOVE FACCNOI TO SUBPGM-FACCNO
        Cobol.move(f34_FACCNOI, f277_SUBPGM_FACCNO, CS);
        // MOVE TACCNOI TO SUBPGM-TACCNO
        Cobol.move(f40_TACCNOI, f279_SUBPGM_TACCNO, CS);
        // MOVE 'N' TO SUBPGM-SUCCESS
        Cobol.move("N", f287_SUBPGM_SUCCESS, CS);
        // MOVE WS-AMOUNT-AS-FLOAT TO SUBPGM-AMT
        Cobol.move(f244_WS_AMOUNT_AS_FLOAT, f281_SUBPGM_AMT, CS);
        // EXEC CICS LINK PROGRAM('XFRFUN') COMMAREA(SUBPGM-PARMS) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) SYNCONRETURN END-EXEC
        Storage cw19 = Cobol.commarea(f276_SUBPGM_PARMS, 90);
        XfrfunDfhcommarea ca18 = out_XfrfunDfhcommarea(Cobol.commarea(f276_SUBPGM_PARMS, 90), 0);
        String lr17 = task.link("XFRFUN".strip(), ca18, 90, cw19.bytes);
        if ("NORMAL".equals(lr17)) {
            if (!task.linkAreaBack()) { in_XfrfunDfhcommarea(ca18, cw19, 0); }
            Cobol.commareaBack(cw19, f276_SUBPGM_PARMS);
        }
        String exit20 = task.abendExit();
        if (exit20 != null) return GOTO | paragraph(exit20);
        if (task.ended()) throw abended();
        Cobol.store(f365_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr17)), false, CS);
        Cobol.store(f366_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
        f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(DetCics.resp(lr17)), 8, true, false, CS);
        f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(task.transferResp2()), 8, true, false, CS);
        // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
        if (!(f2_WS_CICS_RESP == 0L)) {
            // INITIALIZE ABNDINFO-REC
            Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 12, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 20, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 24, 10, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 34, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 42, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 46, 8, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 81, 600, false), CS);
            // MOVE EIBRESP TO ABND-RESPCODE
            Cobol.move(f365_EIBRESP, f328_ABND_RESPCODE, CS);
            // MOVE EIBRESP2 TO ABND-RESP2CODE
            Cobol.move(f366_EIBRESP2, f329_ABND_RESP2CODE, CS);
            // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
            DetCics.putText(f322_ABND_APPLID, task.assignApplid(), CS);
            // MOVE EIBTASKN TO ABND-TASKNO-KEY
            Cobol.move(f340_EIBTASKN, f321_ABND_TASKNO_KEY, CS);
            // MOVE EIBTRNID TO ABND-TRANID
            Cobol.move(f339_EIBTRNID, f323_ABND_TRANID, CS);
            // PERFORM POPULATE-TIME-DATE
            perform(27, 29);
            // MOVE WS-ORIG-DATE TO ABND-DATE
            Cobol.move(f298_WS_ORIG_DATE, f324_ABND_DATE, CS);
            // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
            Cobol.string(f325_ABND_TIME, null, CS, Cobol.StringPart.size(f314_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f315_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f315_WS_TIME_NOW_GRP_MM));
            // MOVE WS-U-TIME TO ABND-UTIME-KEY
            Cobol.move(f297_WS_U_TIME, f320_ABND_UTIME_KEY, CS);
            // MOVE 'HBNK' TO ABND-CODE
            Cobol.move("HBNK", f326_ABND_CODE, CS);
            // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
            DetCics.putText(f327_ABND_PROGRAM, "BNK1TFN ", CS);
            // MOVE ZEROS TO ABND-SQLCODE
            Cobol.moveFigurative(Figurative.ZEROS, f330_ABND_SQLCODE, CS);
            // STRING 'GCD010 - LINK XFRFUN FAIL.' DELIMITED BY SIZE, ' EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY SIZE, AB
            Cobol.string(f331_ABND_FREEFORM, null, CS, Cobol.StringPart.size("GCD010 - LINK XFRFUN FAIL.", CS), Cobol.StringPart.size(" EIBRESP=", CS), Cobol.StringPart.size(f328_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f329_ABND_RESP2CODE));
            // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
            Storage cw23 = Cobol.commarea(f318_ABNDINFO_REC, 681);
            AbndprocDfhcommarea ca22 = out_AbndprocDfhcommarea(Cobol.commarea(f318_ABNDINFO_REC, 681), 0);
            String lr21 = task.link(f317_WS_ABEND_PGM.strip(), ca22, 681, cw23.bytes);
            if ("NORMAL".equals(lr21)) {
                if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca22, cw23, 0); }
                Cobol.commareaBack(cw23, f318_ABNDINFO_REC);
            }
            String exit24 = task.abendExit();
            if (exit24 != null) return GOTO | paragraph(exit24);
            if (task.ended()) throw abended();
            Cobol.store(f365_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr21)), false, CS);
            Cobol.store(f366_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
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
            // MOVE 'BNK1TFN - GCD010 - LINK XFRFUN FAIL ' TO WS-CICS-FAIL-MSG
            f6_WS_CICS_FAIL_MSG = "BNK1TFN - GCD010 - LINK XFRFUN  FAIL                                  ";
            // MOVE WS-CICS-RESP TO WS-CICS-RESP-DISP
            Cobol.move(BigDecimal.valueOf(f2_WS_CICS_RESP), f8_WS_CICS_RESP_DISP, CS);
            // MOVE WS-CICS-RESP2 TO WS-CICS-RESP2-DISP
            Cobol.move(BigDecimal.valueOf(f3_WS_CICS_RESP2), f10_WS_CICS_RESP2_DISP, CS);
            // PERFORM ABEND-THIS-TASK
            perform(21, 23);
        }
        // MOVE SUBPGM-FACCNO TO FACCNO2O
        Cobol.move(f277_SUBPGM_FACCNO, f143_FACCNO2O, CS);
        // MOVE SUBPGM-FSCODE TO FSORTCO
        Cobol.move(f278_SUBPGM_FSCODE, f157_FSORTCO, CS);
        // MOVE SUBPGM-TACCNO TO TACCNO2O
        Cobol.move(f279_SUBPGM_TACCNO, f150_TACCNO2O, CS);
        // MOVE SUBPGM-TSCODE TO TSORTCO
        Cobol.move(f280_SUBPGM_TSCODE, f164_TSORTCO, CS);
        // MOVE ZERO TO FROM-ACTUAL-BALANCE-DISPLAY
        Cobol.moveFigurative(Figurative.ZEROS, f294_FROM_ACTUAL_BALANCE_DISPLAY, CS);
        // MOVE ZERO TO FROM-AVAILABLE-BALANCE-DISPLAY
        Cobol.moveFigurative(Figurative.ZEROS, f293_FROM_AVAILABLE_BALANCE_DISPLAY, CS);
        // MOVE ZERO TO TO-ACTUAL-BALANCE-DISPLAY
        Cobol.moveFigurative(Figurative.ZEROS, f296_TO_ACTUAL_BALANCE_DISPLAY, CS);
        // MOVE ZERO TO TO-AVAILABLE-BALANCE-DISPLAY
        Cobol.moveFigurative(Figurative.ZEROS, f295_TO_AVAILABLE_BALANCE_DISPLAY, CS);
        // MOVE FROM-ACTUAL-BALANCE-DISPLAY TO FACTBALO
        Cobol.move(f294_FROM_ACTUAL_BALANCE_DISPLAY, f171_FACTBALO, CS);
        // MOVE FROM-AVAILABLE-BALANCE-DISPLAY TO FAVBALO
        Cobol.move(f293_FROM_AVAILABLE_BALANCE_DISPLAY, f185_FAVBALO, CS);
        // MOVE TO-ACTUAL-BALANCE-DISPLAY TO TACTBALO
        Cobol.move(f296_TO_ACTUAL_BALANCE_DISPLAY, f178_TACTBALO, CS);
        // MOVE TO-AVAILABLE-BALANCE-DISPLAY TO TAVBALO
        Cobol.move(f295_TO_AVAILABLE_BALANCE_DISPLAY, f192_TAVBALO, CS);
        // IF SUBPGM-SUCCESS = 'N'
        if (Cobol.compare(f287_SUBPGM_SUCCESS, "N", CS) == 0) {
            // MOVE 'N' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "N";
            // EVALUATE SUBPGM-FAIL-CODE
            if ((Cobol.compare(f286_SUBPGM_FAIL_CODE, "1", CS) == 0)) {
                // MOVE SPACES TO MESSAGEO
                Cobol.moveFigurative(Figurative.SPACES, f199_MESSAGEO, CS);
                // STRING 'Sorry the FROM ACCOUNT no was not found' '. Transfer not applied. ' DELIMITED BY SIZE INTO MESSAGEO
                Cobol.string(f199_MESSAGEO, null, CS, Cobol.StringPart.size("Sorry the FROM ACCOUNT no was not found", CS), Cobol.StringPart.size(". Transfer not applied. ", CS));
                // GO TO GCD999
                if (true) return GOTO | 14;
            } else if ((Cobol.compare(f286_SUBPGM_FAIL_CODE, "2", CS) == 0)) {
                // MOVE SPACES TO MESSAGEO
                Cobol.moveFigurative(Figurative.SPACES, f199_MESSAGEO, CS);
                // STRING 'Sorry the TO ACCOUNT no was not found' '. Transfer not applied. ' DELIMITED BY SIZE INTO MESSAGEO
                Cobol.string(f199_MESSAGEO, null, CS, Cobol.StringPart.size("Sorry the TO ACCOUNT no was not found", CS), Cobol.StringPart.size(". Transfer not applied. ", CS));
                // GO TO GCD999
                if (true) return GOTO | 14;
            } else if ((Cobol.compare(f286_SUBPGM_FAIL_CODE, "3", CS) == 0)) {
                // MOVE SPACES TO MESSAGEO
                Cobol.moveFigurative(Figurative.SPACES, f199_MESSAGEO, CS);
                // STRING 'Sorry but the transfer could not be applied' ' due to an unexpected error.' DELIMITED BY SIZE INTO MESSAGEO
                Cobol.string(f199_MESSAGEO, null, CS, Cobol.StringPart.size("Sorry but the transfer could not be applied", CS), Cobol.StringPart.size(" due to an unexpected error.", CS));
            } else if ((Cobol.compare(f286_SUBPGM_FAIL_CODE, "4", CS) == 0)) {
                // MOVE SPACES TO MESSAGEO
                Cobol.moveFigurative(Figurative.SPACES, f199_MESSAGEO, CS);
                // STRING 'Please supply an amount greater than zero.' DELIMITED BY SIZE INTO MESSAGEO
                Cobol.string(f199_MESSAGEO, null, CS, Cobol.StringPart.size("Please supply an amount greater than zero.", CS));
                // GO TO GCD999
                if (true) return GOTO | 14;
            } else if (true) {
                // MOVE SPACES TO MESSAGEO
                Cobol.moveFigurative(Figurative.SPACES, f199_MESSAGEO, CS);
                // STRING 'Sorry but the transfer could not be applied' ' due to an error.' DELIMITED BY SIZE INTO MESSAGEO
                Cobol.string(f199_MESSAGEO, null, CS, Cobol.StringPart.size("Sorry but the transfer could not be applied", CS), Cobol.StringPart.size(" due to an error.", CS));
                // GO TO GCD999
                if (true) return GOTO | 14;
            }
        }
        // IF SUBPGM-SUCCESS NOT = 'Y'
        if (!(Cobol.compare(f287_SUBPGM_SUCCESS, "Y", CS) == 0)) {
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f199_MESSAGEO, CS);
            // STRING 'Sorry but the transfer could not be applied' ' unable to determine success.' DELIMITED BY SIZE INTO MESSAGEO
            Cobol.string(f199_MESSAGEO, null, CS, Cobol.StringPart.size("Sorry but the transfer could not be applied", CS), Cobol.StringPart.size(" unable to determine success.", CS));
            // GO TO GCD999
            if (true) return GOTO | 14;
        } else {
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f199_MESSAGEO, CS);
            // MOVE 'Transfer successfully applied. ' TO MESSAGEO
            Cobol.move("Transfer successfully applied.             ", f199_MESSAGEO, CS);
        }
        // MOVE SUBPGM-FACCNO TO FACCNO2O
        Cobol.move(f277_SUBPGM_FACCNO, f143_FACCNO2O, CS);
        // MOVE SUBPGM-FSCODE TO FSORTCO
        Cobol.move(f278_SUBPGM_FSCODE, f157_FSORTCO, CS);
        // MOVE SUBPGM-TACCNO TO TACCNO2O
        Cobol.move(f279_SUBPGM_TACCNO, f150_TACCNO2O, CS);
        // MOVE SUBPGM-TSCODE TO TSORTCO
        Cobol.move(f280_SUBPGM_TSCODE, f164_TSORTCO, CS);
        // MOVE SUBPGM-FACTBAL TO FROM-ACTUAL-BALANCE-DISPLAY
        Cobol.move(f283_SUBPGM_FACTBAL, f294_FROM_ACTUAL_BALANCE_DISPLAY, CS);
        // MOVE SUBPGM-FAVBAL TO FROM-AVAILABLE-BALANCE-DISPLAY
        Cobol.move(f282_SUBPGM_FAVBAL, f293_FROM_AVAILABLE_BALANCE_DISPLAY, CS);
        // MOVE SUBPGM-TACTBAL TO TO-ACTUAL-BALANCE-DISPLAY
        Cobol.move(f285_SUBPGM_TACTBAL, f296_TO_ACTUAL_BALANCE_DISPLAY, CS);
        // MOVE SUBPGM-TAVBAL TO TO-AVAILABLE-BALANCE-DISPLAY
        Cobol.move(f284_SUBPGM_TAVBAL, f295_TO_AVAILABLE_BALANCE_DISPLAY, CS);
        // MOVE FROM-ACTUAL-BALANCE-DISPLAY TO FACTBALO
        Cobol.move(f294_FROM_ACTUAL_BALANCE_DISPLAY, f171_FACTBALO, CS);
        // MOVE FROM-AVAILABLE-BALANCE-DISPLAY TO FAVBALO
        Cobol.move(f293_FROM_AVAILABLE_BALANCE_DISPLAY, f185_FAVBALO, CS);
        // MOVE TO-ACTUAL-BALANCE-DISPLAY TO TACTBALO
        Cobol.move(f296_TO_ACTUAL_BALANCE_DISPLAY, f178_TACTBALO, CS);
        // MOVE TO-AVAILABLE-BALANCE-DISPLAY TO TAVBALO
        Cobol.move(f295_TO_AVAILABLE_BALANCE_DISPLAY, f192_TAVBALO, CS);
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
            // EXEC CICS SEND MAP('BNK1TF') MAPSET('BNK1TFM') FROM(BNK1TFO) ERASE RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
            java.util.Map<String, String> values25 = new java.util.LinkedHashMap<>();
            CicsTask.MapSubfields sub26 = new CicsTask.MapSubfields();
            values25.put("COMPANY", Cobol.text(f115_COMPANYO, CS));
            DetCics.subfields(sub26, "COMPANY", f23_COMPANYL, f26_COMPANYA, f110_COMPANYC, f112_COMPANYH, CS);
            values25.put("FACCNO", Cobol.text(f122_FACCNOO, CS));
            DetCics.subfields(sub26, "FACCNO", f29_FACCNOL, f32_FACCNOA, f117_FACCNOC, f119_FACCNOH, CS);
            values25.put("TACCNO", Cobol.text(f129_TACCNOO, CS));
            DetCics.subfields(sub26, "TACCNO", f35_TACCNOL, f38_TACCNOA, f124_TACCNOC, f126_TACCNOH, CS);
            values25.put("AMT", Cobol.text(f136_AMTO, CS));
            DetCics.subfields(sub26, "AMT", f41_AMTL, f44_AMTA, f131_AMTC, f133_AMTH, CS);
            values25.put("FACCNO2", Cobol.text(f143_FACCNO2O, CS));
            DetCics.subfields(sub26, "FACCNO2", f47_FACCNO2L, f50_FACCNO2A, f138_FACCNO2C, f140_FACCNO2H, CS);
            values25.put("TACCNO2", Cobol.text(f150_TACCNO2O, CS));
            DetCics.subfields(sub26, "TACCNO2", f53_TACCNO2L, f56_TACCNO2A, f145_TACCNO2C, f147_TACCNO2H, CS);
            values25.put("FSORTC", Cobol.text(f157_FSORTCO, CS));
            DetCics.subfields(sub26, "FSORTC", f59_FSORTCL, f62_FSORTCA, f152_FSORTCC, f154_FSORTCH, CS);
            values25.put("TSORTC", Cobol.text(f164_TSORTCO, CS));
            DetCics.subfields(sub26, "TSORTC", f65_TSORTCL, f68_TSORTCA, f159_TSORTCC, f161_TSORTCH, CS);
            values25.put("FACTBAL", Cobol.text(f171_FACTBALO, CS));
            DetCics.subfields(sub26, "FACTBAL", f71_FACTBALL, f74_FACTBALA, f166_FACTBALC, f168_FACTBALH, CS);
            values25.put("TACTBAL", Cobol.text(f178_TACTBALO, CS));
            DetCics.subfields(sub26, "TACTBAL", f77_TACTBALL, f80_TACTBALA, f173_TACTBALC, f175_TACTBALH, CS);
            values25.put("FAVBAL", Cobol.text(f185_FAVBALO, CS));
            DetCics.subfields(sub26, "FAVBAL", f83_FAVBALL, f86_FAVBALA, f180_FAVBALC, f182_FAVBALH, CS);
            values25.put("TAVBAL", Cobol.text(f192_TAVBALO, CS));
            DetCics.subfields(sub26, "TAVBAL", f89_TAVBALL, f92_TAVBALA, f187_TAVBALC, f189_TAVBALH, CS);
            values25.put("MESSAGE", Cobol.text(f199_MESSAGEO, CS));
            DetCics.subfields(sub26, "MESSAGE", f95_MESSAGEL, f98_MESSAGEA, f194_MESSAGEC, f196_MESSAGEH, CS);
            values25.put("DUMMY", Cobol.text(f206_DUMMYO, CS));
            DetCics.subfields(sub26, "DUMMY", f101_DUMMYL, f104_DUMMYA, f201_DUMMYC, f203_DUMMYH, CS);
            Bnk1tfScreen screen27 = Bnk1tfScreen.fromValues(values25);
            int[] planned28 = task.planned("SEND-MAP", "BNK1TF");
            if (planned28[0] == 0) task.sendMap("BNK1TF", "BNK1TFM", screen27, sub26, "ERASE");
            Cobol.store(f365_EIBRESP, BigDecimal.valueOf(planned28[0]), false, CS);
            Cobol.store(f366_EIBRESP2, BigDecimal.valueOf(planned28[1]), false, CS);
            f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(planned28[0]), 8, true, false, CS);
            f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(planned28[1]), 8, true, false, CS);
            // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
            if (!(f2_WS_CICS_RESP == 0L)) {
                // INITIALIZE ABNDINFO-REC
                Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 12, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 20, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 24, 10, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 34, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 42, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 46, 8, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 81, 600, false), CS);
                // MOVE EIBRESP TO ABND-RESPCODE
                Cobol.move(f365_EIBRESP, f328_ABND_RESPCODE, CS);
                // MOVE EIBRESP2 TO ABND-RESP2CODE
                Cobol.move(f366_EIBRESP2, f329_ABND_RESP2CODE, CS);
                // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
                DetCics.putText(f322_ABND_APPLID, task.assignApplid(), CS);
                // MOVE EIBTASKN TO ABND-TASKNO-KEY
                Cobol.move(f340_EIBTASKN, f321_ABND_TASKNO_KEY, CS);
                // MOVE EIBTRNID TO ABND-TRANID
                Cobol.move(f339_EIBTRNID, f323_ABND_TRANID, CS);
                // PERFORM POPULATE-TIME-DATE
                perform(27, 29);
                // MOVE WS-ORIG-DATE TO ABND-DATE
                Cobol.move(f298_WS_ORIG_DATE, f324_ABND_DATE, CS);
                // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
                Cobol.string(f325_ABND_TIME, null, CS, Cobol.StringPart.size(f314_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f315_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f315_WS_TIME_NOW_GRP_MM));
                // MOVE WS-U-TIME TO ABND-UTIME-KEY
                Cobol.move(f297_WS_U_TIME, f320_ABND_UTIME_KEY, CS);
                // MOVE 'HBNK' TO ABND-CODE
                Cobol.move("HBNK", f326_ABND_CODE, CS);
                // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
                DetCics.putText(f327_ABND_PROGRAM, "BNK1TFN ", CS);
                // MOVE ZEROS TO ABND-SQLCODE
                Cobol.moveFigurative(Figurative.ZEROS, f330_ABND_SQLCODE, CS);
                // STRING 'SM010 - SEND MAP ERASE FAIL.' DELIMITED BY SIZE, ' EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY SIZE, 
                Cobol.string(f331_ABND_FREEFORM, null, CS, Cobol.StringPart.size("SM010 - SEND MAP ERASE FAIL.", CS), Cobol.StringPart.size(" EIBRESP=", CS), Cobol.StringPart.size(f328_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f329_ABND_RESP2CODE));
                // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
                Storage cw31 = Cobol.commarea(f318_ABNDINFO_REC, 681);
                AbndprocDfhcommarea ca30 = out_AbndprocDfhcommarea(Cobol.commarea(f318_ABNDINFO_REC, 681), 0);
                String lr29 = task.link(f317_WS_ABEND_PGM.strip(), ca30, 681, cw31.bytes);
                if ("NORMAL".equals(lr29)) {
                    if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca30, cw31, 0); }
                    Cobol.commareaBack(cw31, f318_ABNDINFO_REC);
                }
                String exit32 = task.abendExit();
                if (exit32 != null) return GOTO | paragraph(exit32);
                if (task.ended()) throw abended();
                Cobol.store(f365_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr29)), false, CS);
                Cobol.store(f366_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
                if (DetCics.resp(lr29) != 0) {
                    int to = condition(DetCics.condition(DetCics.resp(lr29)));
                    if (to >= 0) return GOTO | to;
                }
                // INITIALIZE WS-FAIL-INFO
                pack_f4_WS_FAIL_INFO();
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 9, 70, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 85, 10, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 102, 10, 0, false, false, false), CS);
                unpack_f4_WS_FAIL_INFO();
                // MOVE 'BNK1TFN - SM010 - SEND MAP ERASE FAIL ' TO WS-CICS-FAIL-MSG
                f6_WS_CICS_FAIL_MSG = "BNK1TFN - SM010 - SEND MAP ERASE FAIL                                 ";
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
            // EXEC CICS SEND MAP('BNK1TF') MAPSET('BNK1TFM') FROM(BNK1TFO) DATAONLY RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
            java.util.Map<String, String> values33 = new java.util.LinkedHashMap<>();
            CicsTask.MapSubfields sub34 = new CicsTask.MapSubfields();
            values33.put("COMPANY", Cobol.text(f115_COMPANYO, CS));
            DetCics.subfields(sub34, "COMPANY", f23_COMPANYL, f26_COMPANYA, f110_COMPANYC, f112_COMPANYH, CS);
            values33.put("FACCNO", Cobol.text(f122_FACCNOO, CS));
            DetCics.subfields(sub34, "FACCNO", f29_FACCNOL, f32_FACCNOA, f117_FACCNOC, f119_FACCNOH, CS);
            values33.put("TACCNO", Cobol.text(f129_TACCNOO, CS));
            DetCics.subfields(sub34, "TACCNO", f35_TACCNOL, f38_TACCNOA, f124_TACCNOC, f126_TACCNOH, CS);
            values33.put("AMT", Cobol.text(f136_AMTO, CS));
            DetCics.subfields(sub34, "AMT", f41_AMTL, f44_AMTA, f131_AMTC, f133_AMTH, CS);
            values33.put("FACCNO2", Cobol.text(f143_FACCNO2O, CS));
            DetCics.subfields(sub34, "FACCNO2", f47_FACCNO2L, f50_FACCNO2A, f138_FACCNO2C, f140_FACCNO2H, CS);
            values33.put("TACCNO2", Cobol.text(f150_TACCNO2O, CS));
            DetCics.subfields(sub34, "TACCNO2", f53_TACCNO2L, f56_TACCNO2A, f145_TACCNO2C, f147_TACCNO2H, CS);
            values33.put("FSORTC", Cobol.text(f157_FSORTCO, CS));
            DetCics.subfields(sub34, "FSORTC", f59_FSORTCL, f62_FSORTCA, f152_FSORTCC, f154_FSORTCH, CS);
            values33.put("TSORTC", Cobol.text(f164_TSORTCO, CS));
            DetCics.subfields(sub34, "TSORTC", f65_TSORTCL, f68_TSORTCA, f159_TSORTCC, f161_TSORTCH, CS);
            values33.put("FACTBAL", Cobol.text(f171_FACTBALO, CS));
            DetCics.subfields(sub34, "FACTBAL", f71_FACTBALL, f74_FACTBALA, f166_FACTBALC, f168_FACTBALH, CS);
            values33.put("TACTBAL", Cobol.text(f178_TACTBALO, CS));
            DetCics.subfields(sub34, "TACTBAL", f77_TACTBALL, f80_TACTBALA, f173_TACTBALC, f175_TACTBALH, CS);
            values33.put("FAVBAL", Cobol.text(f185_FAVBALO, CS));
            DetCics.subfields(sub34, "FAVBAL", f83_FAVBALL, f86_FAVBALA, f180_FAVBALC, f182_FAVBALH, CS);
            values33.put("TAVBAL", Cobol.text(f192_TAVBALO, CS));
            DetCics.subfields(sub34, "TAVBAL", f89_TAVBALL, f92_TAVBALA, f187_TAVBALC, f189_TAVBALH, CS);
            values33.put("MESSAGE", Cobol.text(f199_MESSAGEO, CS));
            DetCics.subfields(sub34, "MESSAGE", f95_MESSAGEL, f98_MESSAGEA, f194_MESSAGEC, f196_MESSAGEH, CS);
            values33.put("DUMMY", Cobol.text(f206_DUMMYO, CS));
            DetCics.subfields(sub34, "DUMMY", f101_DUMMYL, f104_DUMMYA, f201_DUMMYC, f203_DUMMYH, CS);
            Bnk1tfScreen screen35 = Bnk1tfScreen.fromValues(values33);
            int[] planned36 = task.planned("SEND-MAP", "BNK1TF");
            if (planned36[0] == 0) task.sendMap("BNK1TF", "BNK1TFM", screen35, sub34, "DATAONLY");
            Cobol.store(f365_EIBRESP, BigDecimal.valueOf(planned36[0]), false, CS);
            Cobol.store(f366_EIBRESP2, BigDecimal.valueOf(planned36[1]), false, CS);
            f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(planned36[0]), 8, true, false, CS);
            f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(planned36[1]), 8, true, false, CS);
            // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
            if (!(f2_WS_CICS_RESP == 0L)) {
                // INITIALIZE ABNDINFO-REC
                Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 12, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 20, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 24, 10, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 34, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 42, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 46, 8, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 81, 600, false), CS);
                // MOVE EIBRESP TO ABND-RESPCODE
                Cobol.move(f365_EIBRESP, f328_ABND_RESPCODE, CS);
                // MOVE EIBRESP2 TO ABND-RESP2CODE
                Cobol.move(f366_EIBRESP2, f329_ABND_RESP2CODE, CS);
                // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
                DetCics.putText(f322_ABND_APPLID, task.assignApplid(), CS);
                // MOVE EIBTASKN TO ABND-TASKNO-KEY
                Cobol.move(f340_EIBTASKN, f321_ABND_TASKNO_KEY, CS);
                // MOVE EIBTRNID TO ABND-TRANID
                Cobol.move(f339_EIBTRNID, f323_ABND_TRANID, CS);
                // PERFORM POPULATE-TIME-DATE
                perform(27, 29);
                // MOVE WS-ORIG-DATE TO ABND-DATE
                Cobol.move(f298_WS_ORIG_DATE, f324_ABND_DATE, CS);
                // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
                Cobol.string(f325_ABND_TIME, null, CS, Cobol.StringPart.size(f314_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f315_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f315_WS_TIME_NOW_GRP_MM));
                // MOVE WS-U-TIME TO ABND-UTIME-KEY
                Cobol.move(f297_WS_U_TIME, f320_ABND_UTIME_KEY, CS);
                // MOVE 'HBNK' TO ABND-CODE
                Cobol.move("HBNK", f326_ABND_CODE, CS);
                // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
                DetCics.putText(f327_ABND_PROGRAM, "BNK1TFN ", CS);
                // MOVE ZEROS TO ABND-SQLCODE
                Cobol.moveFigurative(Figurative.ZEROS, f330_ABND_SQLCODE, CS);
                // STRING 'SM010 - SEND MAP DATAONLY FAIL.' DELIMITED BY SIZE, ' EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY SIZ
                Cobol.string(f331_ABND_FREEFORM, null, CS, Cobol.StringPart.size("SM010 - SEND MAP DATAONLY FAIL.", CS), Cobol.StringPart.size(" EIBRESP=", CS), Cobol.StringPart.size(f328_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f329_ABND_RESP2CODE));
                // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
                Storage cw39 = Cobol.commarea(f318_ABNDINFO_REC, 681);
                AbndprocDfhcommarea ca38 = out_AbndprocDfhcommarea(Cobol.commarea(f318_ABNDINFO_REC, 681), 0);
                String lr37 = task.link(f317_WS_ABEND_PGM.strip(), ca38, 681, cw39.bytes);
                if ("NORMAL".equals(lr37)) {
                    if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca38, cw39, 0); }
                    Cobol.commareaBack(cw39, f318_ABNDINFO_REC);
                }
                String exit40 = task.abendExit();
                if (exit40 != null) return GOTO | paragraph(exit40);
                if (task.ended()) throw abended();
                Cobol.store(f365_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr37)), false, CS);
                Cobol.store(f366_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
                if (DetCics.resp(lr37) != 0) {
                    int to = condition(DetCics.condition(DetCics.resp(lr37)));
                    if (to >= 0) return GOTO | to;
                }
                // INITIALIZE WS-FAIL-INFO
                pack_f4_WS_FAIL_INFO();
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 9, 70, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 85, 10, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 102, 10, 0, false, false, false), CS);
                unpack_f4_WS_FAIL_INFO();
                // MOVE 'BNK1TFN - SM010 - SEND MAP DATAONLY FAIL ' TO WS-CICS-FAIL-MSG
                f6_WS_CICS_FAIL_MSG = "BNK1TFN - SM010 - SEND MAP DATAONLY FAIL                              ";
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
            // EXEC CICS SEND MAP('BNK1TF') MAPSET('BNK1TFM') FROM(BNK1TFO) DATAONLY ALARM RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
            java.util.Map<String, String> values41 = new java.util.LinkedHashMap<>();
            CicsTask.MapSubfields sub42 = new CicsTask.MapSubfields();
            values41.put("COMPANY", Cobol.text(f115_COMPANYO, CS));
            DetCics.subfields(sub42, "COMPANY", f23_COMPANYL, f26_COMPANYA, f110_COMPANYC, f112_COMPANYH, CS);
            values41.put("FACCNO", Cobol.text(f122_FACCNOO, CS));
            DetCics.subfields(sub42, "FACCNO", f29_FACCNOL, f32_FACCNOA, f117_FACCNOC, f119_FACCNOH, CS);
            values41.put("TACCNO", Cobol.text(f129_TACCNOO, CS));
            DetCics.subfields(sub42, "TACCNO", f35_TACCNOL, f38_TACCNOA, f124_TACCNOC, f126_TACCNOH, CS);
            values41.put("AMT", Cobol.text(f136_AMTO, CS));
            DetCics.subfields(sub42, "AMT", f41_AMTL, f44_AMTA, f131_AMTC, f133_AMTH, CS);
            values41.put("FACCNO2", Cobol.text(f143_FACCNO2O, CS));
            DetCics.subfields(sub42, "FACCNO2", f47_FACCNO2L, f50_FACCNO2A, f138_FACCNO2C, f140_FACCNO2H, CS);
            values41.put("TACCNO2", Cobol.text(f150_TACCNO2O, CS));
            DetCics.subfields(sub42, "TACCNO2", f53_TACCNO2L, f56_TACCNO2A, f145_TACCNO2C, f147_TACCNO2H, CS);
            values41.put("FSORTC", Cobol.text(f157_FSORTCO, CS));
            DetCics.subfields(sub42, "FSORTC", f59_FSORTCL, f62_FSORTCA, f152_FSORTCC, f154_FSORTCH, CS);
            values41.put("TSORTC", Cobol.text(f164_TSORTCO, CS));
            DetCics.subfields(sub42, "TSORTC", f65_TSORTCL, f68_TSORTCA, f159_TSORTCC, f161_TSORTCH, CS);
            values41.put("FACTBAL", Cobol.text(f171_FACTBALO, CS));
            DetCics.subfields(sub42, "FACTBAL", f71_FACTBALL, f74_FACTBALA, f166_FACTBALC, f168_FACTBALH, CS);
            values41.put("TACTBAL", Cobol.text(f178_TACTBALO, CS));
            DetCics.subfields(sub42, "TACTBAL", f77_TACTBALL, f80_TACTBALA, f173_TACTBALC, f175_TACTBALH, CS);
            values41.put("FAVBAL", Cobol.text(f185_FAVBALO, CS));
            DetCics.subfields(sub42, "FAVBAL", f83_FAVBALL, f86_FAVBALA, f180_FAVBALC, f182_FAVBALH, CS);
            values41.put("TAVBAL", Cobol.text(f192_TAVBALO, CS));
            DetCics.subfields(sub42, "TAVBAL", f89_TAVBALL, f92_TAVBALA, f187_TAVBALC, f189_TAVBALH, CS);
            values41.put("MESSAGE", Cobol.text(f199_MESSAGEO, CS));
            DetCics.subfields(sub42, "MESSAGE", f95_MESSAGEL, f98_MESSAGEA, f194_MESSAGEC, f196_MESSAGEH, CS);
            values41.put("DUMMY", Cobol.text(f206_DUMMYO, CS));
            DetCics.subfields(sub42, "DUMMY", f101_DUMMYL, f104_DUMMYA, f201_DUMMYC, f203_DUMMYH, CS);
            Bnk1tfScreen screen43 = Bnk1tfScreen.fromValues(values41);
            int[] planned44 = task.planned("SEND-MAP", "BNK1TF");
            if (planned44[0] == 0) task.sendMap("BNK1TF", "BNK1TFM", screen43, sub42, "ALARM", "DATAONLY");
            Cobol.store(f365_EIBRESP, BigDecimal.valueOf(planned44[0]), false, CS);
            Cobol.store(f366_EIBRESP2, BigDecimal.valueOf(planned44[1]), false, CS);
            f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(planned44[0]), 8, true, false, CS);
            f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(planned44[1]), 8, true, false, CS);
            // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
            if (!(f2_WS_CICS_RESP == 0L)) {
                // INITIALIZE ABNDINFO-REC
                Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 12, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 20, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 24, 10, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 34, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 42, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 46, 8, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 81, 600, false), CS);
                // MOVE EIBRESP TO ABND-RESPCODE
                Cobol.move(f365_EIBRESP, f328_ABND_RESPCODE, CS);
                // MOVE EIBRESP2 TO ABND-RESP2CODE
                Cobol.move(f366_EIBRESP2, f329_ABND_RESP2CODE, CS);
                // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
                DetCics.putText(f322_ABND_APPLID, task.assignApplid(), CS);
                // MOVE EIBTASKN TO ABND-TASKNO-KEY
                Cobol.move(f340_EIBTASKN, f321_ABND_TASKNO_KEY, CS);
                // MOVE EIBTRNID TO ABND-TRANID
                Cobol.move(f339_EIBTRNID, f323_ABND_TRANID, CS);
                // PERFORM POPULATE-TIME-DATE
                perform(27, 29);
                // MOVE WS-ORIG-DATE TO ABND-DATE
                Cobol.move(f298_WS_ORIG_DATE, f324_ABND_DATE, CS);
                // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
                Cobol.string(f325_ABND_TIME, null, CS, Cobol.StringPart.size(f314_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f315_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f315_WS_TIME_NOW_GRP_MM));
                // MOVE WS-U-TIME TO ABND-UTIME-KEY
                Cobol.move(f297_WS_U_TIME, f320_ABND_UTIME_KEY, CS);
                // MOVE 'HBNK' TO ABND-CODE
                Cobol.move("HBNK", f326_ABND_CODE, CS);
                // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
                DetCics.putText(f327_ABND_PROGRAM, "BNK1TFN ", CS);
                // MOVE ZEROS TO ABND-SQLCODE
                Cobol.moveFigurative(Figurative.ZEROS, f330_ABND_SQLCODE, CS);
                // STRING 'SM010 - SEND MAP DATAONLY ALARM FAIL.' DELIMITED BY SIZE, ' EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED 
                Cobol.string(f331_ABND_FREEFORM, null, CS, Cobol.StringPart.size("SM010 - SEND MAP DATAONLY ALARM FAIL.", CS), Cobol.StringPart.size(" EIBRESP=", CS), Cobol.StringPart.size(f328_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f329_ABND_RESP2CODE));
                // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
                Storage cw47 = Cobol.commarea(f318_ABNDINFO_REC, 681);
                AbndprocDfhcommarea ca46 = out_AbndprocDfhcommarea(Cobol.commarea(f318_ABNDINFO_REC, 681), 0);
                String lr45 = task.link(f317_WS_ABEND_PGM.strip(), ca46, 681, cw47.bytes);
                if ("NORMAL".equals(lr45)) {
                    if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca46, cw47, 0); }
                    Cobol.commareaBack(cw47, f318_ABNDINFO_REC);
                }
                String exit48 = task.abendExit();
                if (exit48 != null) return GOTO | paragraph(exit48);
                if (task.ended()) throw abended();
                Cobol.store(f365_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr45)), false, CS);
                Cobol.store(f366_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
                if (DetCics.resp(lr45) != 0) {
                    int to = condition(DetCics.condition(DetCics.resp(lr45)));
                    if (to >= 0) return GOTO | to;
                }
                // INITIALIZE WS-FAIL-INFO
                pack_f4_WS_FAIL_INFO();
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 9, 70, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 85, 10, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 102, 10, 0, false, false, false), CS);
                unpack_f4_WS_FAIL_INFO();
                // MOVE 'BNK1TFN - SM010 - SEND MAP DATAONLY ALARM FAIL ' TO WS-CICS-FAIL-MSG
                f6_WS_CICS_FAIL_MSG = "BNK1TFN - SM010 - SEND MAP DATAONLY ALARM FAIL                        ";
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
        String text49 = Cobol.text(f18_END_OF_SESSION_MESSAGE, CS);
        int[] planned50 = task.planned("SEND-TEXT", "-");
        if (planned50[0] == 0) task.sendText(text49.substring(0, Math.min(text49.length(), 13)), 13, "ERASE", "FREEKB");
        Cobol.store(f365_EIBRESP, BigDecimal.valueOf(planned50[0]), false, CS);
        Cobol.store(f366_EIBRESP2, BigDecimal.valueOf(planned50[1]), false, CS);
        f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(planned50[0]), 8, true, false, CS);
        f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(planned50[1]), 8, true, false, CS);
        // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
        if (!(f2_WS_CICS_RESP == 0L)) {
            // INITIALIZE ABNDINFO-REC
            Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 12, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 20, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 24, 10, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 34, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 42, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 46, 8, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f318_ABNDINFO_REC.storage(), f318_ABNDINFO_REC.offset() + 81, 600, false), CS);
            // MOVE EIBRESP TO ABND-RESPCODE
            Cobol.move(f365_EIBRESP, f328_ABND_RESPCODE, CS);
            // MOVE EIBRESP2 TO ABND-RESP2CODE
            Cobol.move(f366_EIBRESP2, f329_ABND_RESP2CODE, CS);
            // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
            DetCics.putText(f322_ABND_APPLID, task.assignApplid(), CS);
            // MOVE EIBTASKN TO ABND-TASKNO-KEY
            Cobol.move(f340_EIBTASKN, f321_ABND_TASKNO_KEY, CS);
            // MOVE EIBTRNID TO ABND-TRANID
            Cobol.move(f339_EIBTRNID, f323_ABND_TRANID, CS);
            // PERFORM POPULATE-TIME-DATE
            perform(27, 29);
            // MOVE WS-ORIG-DATE TO ABND-DATE
            Cobol.move(f298_WS_ORIG_DATE, f324_ABND_DATE, CS);
            // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
            Cobol.string(f325_ABND_TIME, null, CS, Cobol.StringPart.size(f314_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f315_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f315_WS_TIME_NOW_GRP_MM));
            // MOVE WS-U-TIME TO ABND-UTIME-KEY
            Cobol.move(f297_WS_U_TIME, f320_ABND_UTIME_KEY, CS);
            // MOVE 'HBNK' TO ABND-CODE
            Cobol.move("HBNK", f326_ABND_CODE, CS);
            // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
            DetCics.putText(f327_ABND_PROGRAM, "BNK1TFN ", CS);
            // MOVE ZEROS TO ABND-SQLCODE
            Cobol.moveFigurative(Figurative.ZEROS, f330_ABND_SQLCODE, CS);
            // STRING 'STM010 - SEND TEXT FAIL.' DELIMITED BY SIZE, ' EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY SIZE, ABND
            Cobol.string(f331_ABND_FREEFORM, null, CS, Cobol.StringPart.size("STM010 - SEND TEXT FAIL.", CS), Cobol.StringPart.size(" EIBRESP=", CS), Cobol.StringPart.size(f328_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f329_ABND_RESP2CODE));
            // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
            Storage cw53 = Cobol.commarea(f318_ABNDINFO_REC, 681);
            AbndprocDfhcommarea ca52 = out_AbndprocDfhcommarea(Cobol.commarea(f318_ABNDINFO_REC, 681), 0);
            String lr51 = task.link(f317_WS_ABEND_PGM.strip(), ca52, 681, cw53.bytes);
            if ("NORMAL".equals(lr51)) {
                if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca52, cw53, 0); }
                Cobol.commareaBack(cw53, f318_ABNDINFO_REC);
            }
            String exit54 = task.abendExit();
            if (exit54 != null) return GOTO | paragraph(exit54);
            if (task.ended()) throw abended();
            Cobol.store(f365_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr51)), false, CS);
            Cobol.store(f366_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
            if (DetCics.resp(lr51) != 0) {
                int to = condition(DetCics.condition(DetCics.resp(lr51)));
                if (to >= 0) return GOTO | to;
            }
            // INITIALIZE WS-FAIL-INFO
            pack_f4_WS_FAIL_INFO();
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 9, 70, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 85, 10, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 102, 10, 0, false, false, false), CS);
            unpack_f4_WS_FAIL_INFO();
            // MOVE 'BNK1TFN - STM010 - SEND TEXT FAIL' TO WS-CICS-FAIL-MSG
            f6_WS_CICS_FAIL_MSG = "BNK1TFN - STM010 - SEND TEXT FAIL                                     ";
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
        String exit55 = task.abend("HBNK".strip());
        if (exit55 == null) throw abended();
        if (true) return GOTO | paragraph(exit55);
        return 23;
    }

    /** ATT999. */
    private int p23() {
        // EXIT
        return 24;
    }

    /** VALIDATE-AMOUNT. */
    private int p24() {

        return 25;
    }

    /** VA010. */
    private int p25() {
        // IF AMTL = ZERO
        if (Cobol.num(f41_AMTL, CS).compareTo(BigDecimal.ZERO) == 0) {
            // MOVE 'The Amount entered must be numeric.' TO MESSAGEO
            Cobol.move("The Amount entered must be numeric.", f199_MESSAGEO, CS);
            // MOVE 'N' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "N";
            // MOVE -1 TO AMTL
            Cobol.move(DM1, f41_AMTL, CS);
            // GO TO VA999
            if (true) return GOTO | 26;
        }
        // IF AMTI(1:AMTL) IS NUMERIC
        if (Cobol.isNumeric(f46_AMTI.ref(1, Integer.valueOf(Cobol.num(f41_AMTL, CS).intValue())), CS)) {
            // COMPUTE WS-AMOUNT-AS-FLOAT = FUNCTION NUMVAL(AMTI(1:AMTL))
            BigDecimal v56 = Hfp.numval(Cobol.text(f46_AMTI.ref(1, Integer.valueOf(Cobol.num(f41_AMTL, CS).intValue())), CS), false);
            Cobol.store(f244_WS_AMOUNT_AS_FLOAT, v56, false, CS);
            // IF WS-AMOUNT-AS-FLOAT <= 0
            if (Cobol.num(f244_WS_AMOUNT_AS_FLOAT, CS).compareTo(Hfp.of(D0)) <= 0) {
                // MOVE SPACES TO MESSAGEO
                Cobol.moveFigurative(Figurative.SPACES, f199_MESSAGEO, CS);
                // STRING 'Please supply a positive amount.' DELIMITED BY SIZE, INTO MESSAGEO
                Cobol.string(f199_MESSAGEO, null, CS, Cobol.StringPart.size("Please supply a positive amount.", CS));
                // MOVE 'N' TO VALID-DATA-SW
                f13_VALID_DATA_SW = "N";
                // MOVE -1 TO AMTL
                Cobol.move(DM1, f41_AMTL, CS);
                // GO TO VA999
                if (true) return GOTO | 26;
            }
            // MOVE 'Y' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "Y";
            // GO TO VA999
            if (true) return GOTO | 26;
        }
        // MOVE ZERO TO WS-NUM-COUNT-TOTAL
        Cobol.moveFigurative(Figurative.ZEROS, f245_WS_NUM_COUNT_TOTAL, CS);
        // INSPECT AMTI(1:AMTL) TALLYING WS-NUM-COUNT-TOTAL FOR LEADING SPACES
        Cobol.inspect(f46_AMTI.ref(1, Integer.valueOf(Cobol.num(f41_AMTL, CS).intValue())), CS, Cobol.Clause.tally(f245_WS_NUM_COUNT_TOTAL, Cobol.Mode.LEADING, " ", CS));
        // IF WS-NUM-COUNT-TOTAL = AMTL
        if (Cobol.num(f245_WS_NUM_COUNT_TOTAL, CS).compareTo(Cobol.num(f41_AMTL, CS)) == 0) {
            // MOVE 'The Amount entered must be numeric.' TO MESSAGEO
            Cobol.move("The Amount entered must be numeric.", f199_MESSAGEO, CS);
            // MOVE 'N' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "N";
            // MOVE -1 TO AMTL
            Cobol.move(DM1, f41_AMTL, CS);
            // GO TO VA999
            if (true) return GOTO | 26;
        }
        // COMPUTE WS-AMOUNT-UNSTR-L = AMTL - WS-NUM-COUNT-TOTAL
        BigDecimal v57 = Cobol.num(f41_AMTL, CS).subtract(Cobol.num(f245_WS_NUM_COUNT_TOTAL, CS));
        f250_WS_AMOUNT_UNSTR_L = Cobol.binary(v57, 8, true, false, CS);
        // IF WS-NUM-COUNT-TOTAL = ZERO
        if (Cobol.num(f245_WS_NUM_COUNT_TOTAL, CS).compareTo(BigDecimal.ZERO) == 0) {
            // MOVE SPACES TO WS-AMOUNT-UNSTR
            Cobol.moveFigurative(Figurative.SPACES, f249_WS_AMOUNT_UNSTR, CS);
            // UNSTRING AMTI(1:AMTL) INTO WS-AMOUNT-UNSTR
            Cobol.unstring(f46_AMTI.ref(1, Integer.valueOf(Cobol.num(f41_AMTL, CS).intValue())), null, null, java.util.List.of(), CS, Cobol.Into.of(f249_WS_AMOUNT_UNSTR));
        } else {
            // MOVE SPACES TO WS-AMOUNT-UNSTR
            Cobol.moveFigurative(Figurative.SPACES, f249_WS_AMOUNT_UNSTR, CS);
            // ADD 1 TO WS-NUM-COUNT-TOTAL GIVING WS-NUM-COUNT-TOTAL
            BigDecimal v58 = D1.add(Cobol.num(f245_WS_NUM_COUNT_TOTAL, CS));
            Cobol.store(f245_WS_NUM_COUNT_TOTAL, v58, false, CS);
            // UNSTRING AMTI(WS-NUM-COUNT-TOTAL:AMTL) INTO WS-AMOUNT-UNSTR
            Cobol.unstring(f46_AMTI.ref(Cobol.num(f245_WS_NUM_COUNT_TOTAL, CS).intValue(), Integer.valueOf(Cobol.num(f41_AMTL, CS).intValue())), null, null, java.util.List.of(), CS, Cobol.Into.of(f249_WS_AMOUNT_UNSTR));
        }
        // MOVE ZERO TO WS-NUM-COUNT-TOTAL
        Cobol.moveFigurative(Figurative.ZEROS, f245_WS_NUM_COUNT_TOTAL, CS);
        // MOVE FUNCTION REVERSE(WS-AMOUNT-UNSTR(1:WS-AMOUNT-UNSTR-L)) TO WS-AMOUNT-UNSTR-REVERSE
        Cobol.move(Funcs.reverse(Cobol.text(f249_WS_AMOUNT_UNSTR.ref(1, Integer.valueOf(BigDecimal.valueOf(f250_WS_AMOUNT_UNSTR_L).intValue())), CS)), f251_WS_AMOUNT_UNSTR_REVERSE, CS);
        // INSPECT WS-AMOUNT-UNSTR-REVERSE TALLYING WS-NUM-COUNT-TOTAL FOR LEADING SPACES
        Cobol.inspect(f251_WS_AMOUNT_UNSTR_REVERSE, CS, Cobol.Clause.tally(f245_WS_NUM_COUNT_TOTAL, Cobol.Mode.LEADING, " ", CS));
        // SUBTRACT WS-NUM-COUNT-TOTAL FROM WS-AMOUNT-UNSTR-L GIVING WS-AMOUNT-UNSTR-L
        BigDecimal v59 = BigDecimal.valueOf(f250_WS_AMOUNT_UNSTR_L).subtract(Cobol.num(f245_WS_NUM_COUNT_TOTAL, CS));
        f250_WS_AMOUNT_UNSTR_L = Cobol.binary(v59, 8, true, false, CS);
        // MOVE ZERO TO WS-NUM-COUNT-TOTAL WS-NUM-COUNT-SPACE WS-NUM-COUNT-MINUS
        Cobol.moveFigurative(Figurative.ZEROS, f245_WS_NUM_COUNT_TOTAL, CS);
        Cobol.moveFigurative(Figurative.ZEROS, f247_WS_NUM_COUNT_SPACE, CS);
        Cobol.moveFigurative(Figurative.ZEROS, f248_WS_NUM_COUNT_MINUS, CS);
        // INSPECT WS-AMOUNT-UNSTR(1:WS-AMOUNT-UNSTR-L) TALLYING WS-NUM-COUNT-TOTAL FOR ALL '0' WS-NUM-COUNT-TOTAL FOR ALL '1' WS-NUM-COUNT-TOTAL FOR ALL '2' WS-
        Cobol.inspect(f249_WS_AMOUNT_UNSTR.ref(1, Integer.valueOf(BigDecimal.valueOf(f250_WS_AMOUNT_UNSTR_L).intValue())), CS, Cobol.Clause.tally(f245_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "0", CS), Cobol.Clause.tally(f245_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "1", CS), Cobol.Clause.tally(f245_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "2", CS), Cobol.Clause.tally(f245_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "3", CS), Cobol.Clause.tally(f245_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "4", CS), Cobol.Clause.tally(f245_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "5", CS), Cobol.Clause.tally(f245_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "6", CS), Cobol.Clause.tally(f245_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "7", CS), Cobol.Clause.tally(f245_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "8", CS), Cobol.Clause.tally(f245_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "9", CS), Cobol.Clause.tally(f245_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, ".", CS), Cobol.Clause.tally(f247_WS_NUM_COUNT_SPACE, Cobol.Mode.ALL, " ", CS), Cobol.Clause.tally(f248_WS_NUM_COUNT_MINUS, Cobol.Mode.ALL, "-", CS));
        // IF WS-NUM-COUNT-MINUS > 0
        if (Cobol.num(f248_WS_NUM_COUNT_MINUS, CS).compareTo(D0) > 0) {
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f199_MESSAGEO, CS);
            // STRING 'Please supply a positive amount.' DELIMITED BY SIZE, INTO MESSAGEO
            Cobol.string(f199_MESSAGEO, null, CS, Cobol.StringPart.size("Please supply a positive amount.", CS));
            // MOVE 'N' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "N";
            // MOVE -1 TO AMTL
            Cobol.move(DM1, f41_AMTL, CS);
            // GO TO VA999
            if (true) return GOTO | 26;
        }
        // IF WS-NUM-COUNT-SPACE > 0
        if (Cobol.num(f247_WS_NUM_COUNT_SPACE, CS).compareTo(D0) > 0) {
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f199_MESSAGEO, CS);
            // STRING 'Please supply a numeric amount without embedded' DELIMITED BY SIZE, ' spaces.' DELIMITED BY SIZE INTO MESSAGEO
            Cobol.string(f199_MESSAGEO, null, CS, Cobol.StringPart.size("Please supply a numeric amount without embedded", CS), Cobol.StringPart.size("  spaces.", CS));
            // MOVE 'N' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "N";
            // MOVE -1 TO AMTL
            Cobol.move(DM1, f41_AMTL, CS);
            // GO TO VA999
            if (true) return GOTO | 26;
        }
        // IF WS-NUM-COUNT-TOTAL < WS-AMOUNT-UNSTR-L
        if (BigDecimal.valueOf(f250_WS_AMOUNT_UNSTR_L).compareTo(Cobol.num(f245_WS_NUM_COUNT_TOTAL, CS)) > 0) {
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f199_MESSAGEO, CS);
            // STRING 'Please supply a numeric amount.' DELIMITED BY SIZE, INTO MESSAGEO
            Cobol.string(f199_MESSAGEO, null, CS, Cobol.StringPart.size("Please supply a numeric amount.", CS));
            // MOVE 'N' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "N";
            // MOVE -1 TO AMTL
            Cobol.move(DM1, f41_AMTL, CS);
            // GO TO VA999
            if (true) return GOTO | 26;
        }
        // MOVE ZERO TO WS-NUM-COUNT-POINT
        Cobol.moveFigurative(Figurative.ZEROS, f246_WS_NUM_COUNT_POINT, CS);
        // INSPECT WS-AMOUNT-UNSTR(1:WS-AMOUNT-UNSTR-L) TALLYING WS-NUM-COUNT-POINT FOR ALL '.'
        Cobol.inspect(f249_WS_AMOUNT_UNSTR.ref(1, Integer.valueOf(BigDecimal.valueOf(f250_WS_AMOUNT_UNSTR_L).intValue())), CS, Cobol.Clause.tally(f246_WS_NUM_COUNT_POINT, Cobol.Mode.ALL, ".", CS));
        // IF WS-NUM-COUNT-POINT > 1
        if (Cobol.num(f246_WS_NUM_COUNT_POINT, CS).compareTo(D1) > 0) {
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f199_MESSAGEO, CS);
            // STRING 'Use one decimal point for amount only.' DELIMITED BY SIZE, INTO MESSAGEO
            Cobol.string(f199_MESSAGEO, null, CS, Cobol.StringPart.size("Use one decimal point for amount only.", CS));
            // MOVE 'N' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "N";
            // MOVE -1 TO AMTL
            Cobol.move(DM1, f41_AMTL, CS);
            // GO TO VA999
            if (true) return GOTO | 26;
        }
        // IF WS-NUM-COUNT-POINT = 1
        if (Cobol.num(f246_WS_NUM_COUNT_POINT, CS).compareTo(D1) == 0) {
            // MOVE ZERO TO WS-NUM-COUNT-TOTAL
            Cobol.moveFigurative(Figurative.ZEROS, f245_WS_NUM_COUNT_TOTAL, CS);
            // INSPECT WS-AMOUNT-UNSTR(1:WS-AMOUNT-UNSTR-L) TALLYING WS-NUM-COUNT-TOTAL FOR CHARACTERS AFTER '.'
            Cobol.inspect(f249_WS_AMOUNT_UNSTR.ref(1, Integer.valueOf(BigDecimal.valueOf(f250_WS_AMOUNT_UNSTR_L).intValue())), CS, Cobol.Clause.tally(f245_WS_NUM_COUNT_TOTAL, Cobol.Mode.CHARACTERS, null, CS).after(".", CS));
            // IF WS-NUM-COUNT-TOTAL > 2
            if (Cobol.num(f245_WS_NUM_COUNT_TOTAL, CS).compareTo(D2) > 0) {
                // MOVE ZERO TO WS-NUM-COUNT-TOTAL WS-NUM-COUNT-POINT
                Cobol.moveFigurative(Figurative.ZEROS, f245_WS_NUM_COUNT_TOTAL, CS);
                Cobol.moveFigurative(Figurative.ZEROS, f246_WS_NUM_COUNT_POINT, CS);
                // INSPECT WS-AMOUNT-UNSTR(1:WS-AMOUNT-UNSTR-L) TALLYING WS-NUM-COUNT-POINT FOR CHARACTERS BEFORE '.'
                Cobol.inspect(f249_WS_AMOUNT_UNSTR.ref(1, Integer.valueOf(BigDecimal.valueOf(f250_WS_AMOUNT_UNSTR_L).intValue())), CS, Cobol.Clause.tally(f246_WS_NUM_COUNT_POINT, Cobol.Mode.CHARACTERS, null, CS).before(".", CS));
                // ADD 2 TO WS-NUM-COUNT-POINT GIVING WS-NUM-COUNT-POINT
                BigDecimal v60 = D2.add(Cobol.num(f246_WS_NUM_COUNT_POINT, CS));
                Cobol.store(f246_WS_NUM_COUNT_POINT, v60, false, CS);
                // INSPECT WS-AMOUNT-UNSTR (WS-NUM-COUNT-POINT:WS-AMOUNT-UNSTR-L) TALLYING WS-NUM-COUNT-TOTAL FOR ALL '0' WS-NUM-COUNT-TOTAL FOR ALL '1' WS-NUM-COUNT-TOT
                Cobol.inspect(f249_WS_AMOUNT_UNSTR.ref(Cobol.num(f246_WS_NUM_COUNT_POINT, CS).intValue(), Integer.valueOf(BigDecimal.valueOf(f250_WS_AMOUNT_UNSTR_L).intValue())), CS, Cobol.Clause.tally(f245_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "0", CS), Cobol.Clause.tally(f245_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "1", CS), Cobol.Clause.tally(f245_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "2", CS), Cobol.Clause.tally(f245_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "3", CS), Cobol.Clause.tally(f245_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "4", CS), Cobol.Clause.tally(f245_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "5", CS), Cobol.Clause.tally(f245_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "6", CS), Cobol.Clause.tally(f245_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "7", CS), Cobol.Clause.tally(f245_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "8", CS), Cobol.Clause.tally(f245_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "9", CS).after(".", CS));
                // IF WS-NUM-COUNT-TOTAL > 2
                if (Cobol.num(f245_WS_NUM_COUNT_TOTAL, CS).compareTo(D2) > 0) {
                    // MOVE SPACES TO MESSAGEO
                    Cobol.moveFigurative(Figurative.SPACES, f199_MESSAGEO, CS);
                    // STRING 'Only up to two decimal places are supported.' DELIMITED BY SIZE, INTO MESSAGEO
                    Cobol.string(f199_MESSAGEO, null, CS, Cobol.StringPart.size("Only up to two decimal places are supported.", CS));
                    // MOVE 'N' TO VALID-DATA-SW
                    f13_VALID_DATA_SW = "N";
                    // MOVE -1 TO AMTL
                    Cobol.move(DM1, f41_AMTL, CS);
                    // GO TO VA999
                    if (true) return GOTO | 26;
                }
            }
        }
        // COMPUTE WS-AMOUNT-AS-FLOAT = FUNCTION NUMVAL(WS-AMOUNT-UNSTR(1:WS-AMOUNT-UNSTR-L))
        BigDecimal v61 = Hfp.numval(Cobol.text(f249_WS_AMOUNT_UNSTR.ref(1, Integer.valueOf(BigDecimal.valueOf(f250_WS_AMOUNT_UNSTR_L).intValue())), CS), false);
        Cobol.store(f244_WS_AMOUNT_AS_FLOAT, v61, false, CS);
        // IF WS-AMOUNT-AS-FLOAT = ZERO
        if (Cobol.num(f244_WS_AMOUNT_AS_FLOAT, CS).compareTo(BigDecimal.ZERO) == 0) {
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f199_MESSAGEO, CS);
            // STRING 'Please supply a non-zero amount.' DELIMITED BY SIZE, INTO MESSAGEO
            Cobol.string(f199_MESSAGEO, null, CS, Cobol.StringPart.size("Please supply a non-zero amount.", CS));
            // MOVE 'N' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "N";
            // MOVE -1 TO AMTL
            Cobol.move(DM1, f41_AMTL, CS);
            // GO TO VA999
            if (true) return GOTO | 26;
        }
        // MOVE SPACES TO MESSAGEO
        Cobol.moveFigurative(Figurative.SPACES, f199_MESSAGEO, CS);
        // MOVE 'Y' TO VALID-DATA-SW
        f13_VALID_DATA_SW = "Y";
        return 26;
    }

    /** VA999. */
    private int p26() {
        // EXIT
        return 27;
    }

    /** POPULATE-TIME-DATE. */
    private int p27() {

        return 28;
    }

    /** PTD010. */
    private int p28() {
        // EXEC CICS ASKTIME ABSTIME(WS-U-TIME) END-EXEC
        Cobol.store(f297_WS_U_TIME, BigDecimal.valueOf(task.asktime()), false, CS);
        // EXEC CICS FORMATTIME ABSTIME(WS-U-TIME) DDMMYYYY(WS-ORIG-DATE) TIME(WS-TIME-NOW) DATESEP END-EXEC
        Cobol.move(CicsTask.formatDate(Cobol.num(f297_WS_U_TIME, CS).longValue(), "DDMMYYYY", "/"), f298_WS_ORIG_DATE, CS);
        Cobol.move(CicsTask.formatTime(Cobol.num(f297_WS_U_TIME, CS).longValue(), ""), f312_WS_TIME_NOW, CS);
        return 29;
    }

    /** PTD999. */
    private int p29() {
        // EXIT
        return 30;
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
