// gitgalaxy-det-port: COBOL BNK1DAC (BNK1DAC.cbl), translated by rule, statement for statement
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
 * BNK1DAC: a deterministic port (gitgalaxy/tools/cobol_to_java/det). Storage is the program's own bytes;
 * each statement is the runtime's (cobolrt) rule for it; untranslated statements throw Hole.
 * Statements: 345, translated 345, holes 0.
 */
@Service
public class Bnk1dacService extends DetProgram implements Bnk1dacServicePort {

    private static final Charset CS = Cobol.recordCharset(CobolRecords.charset());
    public static final String COBOLRT_VERSION = "0.1.0";
    public static final CobolProfile PROFILE = new CobolProfile(CobolProfile.TruncMode.STD, CobolProfile.NumprocMode.NOPFD, CobolProfile.ArithMode.COMPAT, false, false, false, "IBM037", CobolProfile.ZonedataMode.PFD);
    private static final BigDecimal DM1 = new BigDecimal("-1");
    private static final BigDecimal D0 = new BigDecimal("0");

    private static final byte[] IMAGE_s_WS_CICS_WORK_AREA = Base64.getDecoder().decode(String.join("",
            "AAAAAAAAAAA="));
    private static final byte[] IMAGE_s_WS_FAIL_INFO = Base64.getDecoder().decode(String.join("",
            "Qk5LMURBQyAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICBSRVNQPTAwMDAwMDAwMDAgUkVTUDI9MDAwMDAwMDAwMCBBQkVORElORyBUQVNLLg=="));
    private static final byte[] IMAGE_s_SWITCHES = Base64.getDecoder().decode(String.join("",
            "WQ=="));
    private static final byte[] IMAGE_s_FLAGS = Base64.getDecoder().decode(String.join("",
            "IA=="));
    private static final byte[] IMAGE_s_ACTION_ALPHA = Base64.getDecoder().decode(String.join("",
            "MA=="));
    private static final byte[] IMAGE_s_END_OF_SESSION_MESSAGE = Base64.getDecoder().decode(String.join("",
            "U2Vzc2lvbiBFbmRlZA=="));
    private static final byte[] IMAGE_s_BNK1DAI = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgAAAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgAAAgICAgICAgICAgICAgIAAAICAgICAgICAgICAgICAgIAAAICAgICAgICAgICAgAAAgICAgICAgICAgICAgICAgAAAgICAgICAgICAgICAgIAAAICAgICAgICAgICAgIAAAICAgICAgICAAACAgICAgICAgAAAgICAgICAgICAgAAAgICAgICAgICAgICAgIAAAICAgICAgICAAACAgICAgICAgAAAgICAgICAgICAgAAAgICAgICAgIAAAICAgICAgICAAACAgICAgICAgICAAACAgICAgICAgICAgICAgICAg",
            "ICAgAAAgICAgICAgICAgICAgICAgICAgIAAAICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgIAAAICAgICAgIA=="));
    private static final byte[] IMAGE_s_DFHAID = Base64.getDecoder().decode(String.join("",
            "ACdfaj1XWGgiJT4sMTIzNDU2Nzg5OiNAQUJDREVGR0hJWy48"));
    private static final byte[] IMAGE_s_COMM_OPENED_SPLIT = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDA="));
    private static final byte[] IMAGE_s_COMM_LAST_ST_SPLIT = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDA="));
    private static final byte[] IMAGE_s_COMM_NEXT_ST_SPLIT = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDA="));
    private static final byte[] IMAGE_s_PARMS_SUBPGM = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAwMDAwMDAwMCAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAgICAgICAgICAgICAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA="));
    private static final byte[] IMAGE_s_INQACC_COMMAREA = Base64.getDecoder().decode(String.join("",
            "ICAgIDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMCAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAgAAAAAAAAAAA="));
    private static final byte[] IMAGE_s_WS_COMM_AREA = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAwMDAwMDAwMCAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAgICAg"));
    private static final byte[] IMAGE_s_WS_STUFF = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAw"));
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
            "ICAgICAgICAgICAgICAgICAgICAwMDAwMDAwMCAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAgICAgAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA",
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
    private final Storage s_BNK1DAI = new Storage(IMAGE_s_BNK1DAI.length);
    private final Storage s_DFHAID = new Storage(IMAGE_s_DFHAID.length);
    private final Storage s_COMM_OPENED_SPLIT = new Storage(IMAGE_s_COMM_OPENED_SPLIT.length);
    private final Storage s_COMM_LAST_ST_SPLIT = new Storage(IMAGE_s_COMM_LAST_ST_SPLIT.length);
    private final Storage s_COMM_NEXT_ST_SPLIT = new Storage(IMAGE_s_COMM_NEXT_ST_SPLIT.length);
    private final Storage s_PARMS_SUBPGM = new Storage(IMAGE_s_PARMS_SUBPGM.length);
    private final Storage s_INQACC_COMMAREA = new Storage(IMAGE_s_INQACC_COMMAREA.length);
    private final Storage s_WS_COMM_AREA = new Storage(IMAGE_s_WS_COMM_AREA.length);
    private final Storage s_WS_STUFF = new Storage(IMAGE_s_WS_STUFF.length);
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
    private final Field f21_BNK1DAI = Field.group(s_BNK1DAI, 0, 421);
    private final Field f23_COMPANYL = Field.binary(s_BNK1DAI, 12, 4, 0, true, false);
    private final Field f26_COMPANYA = Field.alphanumeric(s_BNK1DAI, 14, 1, false);
    private final Field f28_COMPANYI = Field.alphanumeric(s_BNK1DAI, 20, 52, false);
    private final Field f29_ACCNOL = Field.binary(s_BNK1DAI, 72, 4, 0, true, false);
    private final Field f32_ACCNOA = Field.alphanumeric(s_BNK1DAI, 74, 1, false);
    private final Field f34_ACCNOI = Field.alphanumeric(s_BNK1DAI, 80, 8, false);
    private final Field f35_CUSTNOL = Field.binary(s_BNK1DAI, 88, 4, 0, true, false);
    private final Field f38_CUSTNOA = Field.alphanumeric(s_BNK1DAI, 90, 1, false);
    private final Field f40_CUSTNOI = Field.alphanumeric(s_BNK1DAI, 96, 10, false);
    private final Field f41_SORTCL = Field.binary(s_BNK1DAI, 106, 4, 0, true, false);
    private final Field f44_SORTCA = Field.alphanumeric(s_BNK1DAI, 108, 1, false);
    private final Field f46_SORTCI = Field.alphanumeric(s_BNK1DAI, 114, 6, false);
    private final Field f47_ACCNO2L = Field.binary(s_BNK1DAI, 120, 4, 0, true, false);
    private final Field f50_ACCNO2A = Field.alphanumeric(s_BNK1DAI, 122, 1, false);
    private final Field f52_ACCNO2I = Field.alphanumeric(s_BNK1DAI, 128, 10, false);
    private final Field f53_ACTYPEL = Field.binary(s_BNK1DAI, 138, 4, 0, true, false);
    private final Field f56_ACTYPEA = Field.alphanumeric(s_BNK1DAI, 140, 1, false);
    private final Field f58_ACTYPEI = Field.alphanumeric(s_BNK1DAI, 146, 8, false);
    private final Field f59_INTRTL = Field.binary(s_BNK1DAI, 154, 4, 0, true, false);
    private final Field f62_INTRTA = Field.alphanumeric(s_BNK1DAI, 156, 1, false);
    private final Field f64_INTRTI = Field.alphanumeric(s_BNK1DAI, 162, 7, false);
    private final Field f65_OPENDDL = Field.binary(s_BNK1DAI, 169, 4, 0, true, false);
    private final Field f68_OPENDDA = Field.alphanumeric(s_BNK1DAI, 171, 1, false);
    private final Field f70_OPENDDI = Field.alphanumeric(s_BNK1DAI, 177, 2, false);
    private final Field f71_OPENMML = Field.binary(s_BNK1DAI, 179, 4, 0, true, false);
    private final Field f74_OPENMMA = Field.alphanumeric(s_BNK1DAI, 181, 1, false);
    private final Field f76_OPENMMI = Field.alphanumeric(s_BNK1DAI, 187, 2, false);
    private final Field f77_OPENYYL = Field.binary(s_BNK1DAI, 189, 4, 0, true, false);
    private final Field f80_OPENYYA = Field.alphanumeric(s_BNK1DAI, 191, 1, false);
    private final Field f82_OPENYYI = Field.alphanumeric(s_BNK1DAI, 197, 4, false);
    private final Field f83_OVERDRL = Field.binary(s_BNK1DAI, 201, 4, 0, true, false);
    private final Field f86_OVERDRA = Field.alphanumeric(s_BNK1DAI, 203, 1, false);
    private final Field f88_OVERDRI = Field.alphanumeric(s_BNK1DAI, 209, 8, false);
    private final Field f89_LSTMTDDL = Field.binary(s_BNK1DAI, 217, 4, 0, true, false);
    private final Field f92_LSTMTDDA = Field.alphanumeric(s_BNK1DAI, 219, 1, false);
    private final Field f94_LSTMTDDI = Field.alphanumeric(s_BNK1DAI, 225, 2, false);
    private final Field f95_LSTMTMML = Field.binary(s_BNK1DAI, 227, 4, 0, true, false);
    private final Field f98_LSTMTMMA = Field.alphanumeric(s_BNK1DAI, 229, 1, false);
    private final Field f100_LSTMTMMI = Field.alphanumeric(s_BNK1DAI, 235, 2, false);
    private final Field f101_LSTMTYYL = Field.binary(s_BNK1DAI, 237, 4, 0, true, false);
    private final Field f104_LSTMTYYA = Field.alphanumeric(s_BNK1DAI, 239, 1, false);
    private final Field f106_LSTMTYYI = Field.alphanumeric(s_BNK1DAI, 245, 4, false);
    private final Field f107_NSTMTDDL = Field.binary(s_BNK1DAI, 249, 4, 0, true, false);
    private final Field f110_NSTMTDDA = Field.alphanumeric(s_BNK1DAI, 251, 1, false);
    private final Field f112_NSTMTDDI = Field.alphanumeric(s_BNK1DAI, 257, 2, false);
    private final Field f113_NSTMTMML = Field.binary(s_BNK1DAI, 259, 4, 0, true, false);
    private final Field f116_NSTMTMMA = Field.alphanumeric(s_BNK1DAI, 261, 1, false);
    private final Field f118_NSTMTMMI = Field.alphanumeric(s_BNK1DAI, 267, 2, false);
    private final Field f119_NSTMTYYL = Field.binary(s_BNK1DAI, 269, 4, 0, true, false);
    private final Field f122_NSTMTYYA = Field.alphanumeric(s_BNK1DAI, 271, 1, false);
    private final Field f124_NSTMTYYI = Field.alphanumeric(s_BNK1DAI, 277, 4, false);
    private final Field f125_AVBALL = Field.binary(s_BNK1DAI, 281, 4, 0, true, false);
    private final Field f128_AVBALA = Field.alphanumeric(s_BNK1DAI, 283, 1, false);
    private final Field f130_AVBALI = Field.alphanumeric(s_BNK1DAI, 289, 14, false);
    private final Field f131_ACTBALL = Field.binary(s_BNK1DAI, 303, 4, 0, true, false);
    private final Field f134_ACTBALA = Field.alphanumeric(s_BNK1DAI, 305, 1, false);
    private final Field f136_ACTBALI = Field.alphanumeric(s_BNK1DAI, 311, 14, false);
    private final Field f137_MESSAGEL = Field.binary(s_BNK1DAI, 325, 4, 0, true, false);
    private final Field f140_MESSAGEA = Field.alphanumeric(s_BNK1DAI, 327, 1, false);
    private final Field f142_MESSAGEI = Field.alphanumeric(s_BNK1DAI, 333, 79, false);
    private final Field f143_DUMMYL = Field.binary(s_BNK1DAI, 412, 4, 0, true, false);
    private final Field f146_DUMMYA = Field.alphanumeric(s_BNK1DAI, 414, 1, false);
    private final Field f148_DUMMYI = Field.alphanumeric(s_BNK1DAI, 420, 1, false);
    private final Field f149_BNK1DAO = Field.group(s_BNK1DAI, 0, 421);
    private final Field f152_COMPANYC = Field.alphanumeric(s_BNK1DAI, 15, 1, false);
    private final Field f154_COMPANYH = Field.alphanumeric(s_BNK1DAI, 17, 1, false);
    private final Field f157_COMPANYO = Field.alphanumeric(s_BNK1DAI, 20, 52, false);
    private final Field f159_ACCNOC = Field.alphanumeric(s_BNK1DAI, 75, 1, false);
    private final Field f161_ACCNOH = Field.alphanumeric(s_BNK1DAI, 77, 1, false);
    private final Field f164_ACCNOO = Field.alphanumeric(s_BNK1DAI, 80, 8, false);
    private final Field f166_CUSTNOC = Field.alphanumeric(s_BNK1DAI, 91, 1, false);
    private final Field f168_CUSTNOH = Field.alphanumeric(s_BNK1DAI, 93, 1, false);
    private final Field f171_CUSTNOO = Field.alphanumeric(s_BNK1DAI, 96, 10, false);
    private final Field f173_SORTCC = Field.alphanumeric(s_BNK1DAI, 109, 1, false);
    private final Field f175_SORTCH = Field.alphanumeric(s_BNK1DAI, 111, 1, false);
    private final Field f178_SORTCO = Field.alphanumeric(s_BNK1DAI, 114, 6, false);
    private final Field f180_ACCNO2C = Field.alphanumeric(s_BNK1DAI, 123, 1, false);
    private final Field f182_ACCNO2H = Field.alphanumeric(s_BNK1DAI, 125, 1, false);
    private final Field f185_ACCNO2O = Field.alphanumeric(s_BNK1DAI, 128, 10, false);
    private final Field f187_ACTYPEC = Field.alphanumeric(s_BNK1DAI, 141, 1, false);
    private final Field f189_ACTYPEH = Field.alphanumeric(s_BNK1DAI, 143, 1, false);
    private final Field f192_ACTYPEO = Field.alphanumeric(s_BNK1DAI, 146, 8, false);
    private final Field f194_INTRTC = Field.alphanumeric(s_BNK1DAI, 157, 1, false);
    private final Field f196_INTRTH = Field.alphanumeric(s_BNK1DAI, 159, 1, false);
    private final Field f199_INTRTO = Field.numericEdited(s_BNK1DAI, 162, 7, "9999.99", false);
    private final Field f201_OPENDDC = Field.alphanumeric(s_BNK1DAI, 172, 1, false);
    private final Field f203_OPENDDH = Field.alphanumeric(s_BNK1DAI, 174, 1, false);
    private final Field f206_OPENDDO = Field.alphanumeric(s_BNK1DAI, 177, 2, false);
    private final Field f208_OPENMMC = Field.alphanumeric(s_BNK1DAI, 182, 1, false);
    private final Field f210_OPENMMH = Field.alphanumeric(s_BNK1DAI, 184, 1, false);
    private final Field f213_OPENMMO = Field.alphanumeric(s_BNK1DAI, 187, 2, false);
    private final Field f215_OPENYYC = Field.alphanumeric(s_BNK1DAI, 192, 1, false);
    private final Field f217_OPENYYH = Field.alphanumeric(s_BNK1DAI, 194, 1, false);
    private final Field f220_OPENYYO = Field.alphanumeric(s_BNK1DAI, 197, 4, false);
    private final Field f222_OVERDRC = Field.alphanumeric(s_BNK1DAI, 204, 1, false);
    private final Field f224_OVERDRH = Field.alphanumeric(s_BNK1DAI, 206, 1, false);
    private final Field f227_OVERDRO = Field.alphanumeric(s_BNK1DAI, 209, 8, false);
    private final Field f229_LSTMTDDC = Field.alphanumeric(s_BNK1DAI, 220, 1, false);
    private final Field f231_LSTMTDDH = Field.alphanumeric(s_BNK1DAI, 222, 1, false);
    private final Field f234_LSTMTDDO = Field.alphanumeric(s_BNK1DAI, 225, 2, false);
    private final Field f236_LSTMTMMC = Field.alphanumeric(s_BNK1DAI, 230, 1, false);
    private final Field f238_LSTMTMMH = Field.alphanumeric(s_BNK1DAI, 232, 1, false);
    private final Field f241_LSTMTMMO = Field.alphanumeric(s_BNK1DAI, 235, 2, false);
    private final Field f243_LSTMTYYC = Field.alphanumeric(s_BNK1DAI, 240, 1, false);
    private final Field f245_LSTMTYYH = Field.alphanumeric(s_BNK1DAI, 242, 1, false);
    private final Field f248_LSTMTYYO = Field.alphanumeric(s_BNK1DAI, 245, 4, false);
    private final Field f250_NSTMTDDC = Field.alphanumeric(s_BNK1DAI, 252, 1, false);
    private final Field f252_NSTMTDDH = Field.alphanumeric(s_BNK1DAI, 254, 1, false);
    private final Field f255_NSTMTDDO = Field.alphanumeric(s_BNK1DAI, 257, 2, false);
    private final Field f257_NSTMTMMC = Field.alphanumeric(s_BNK1DAI, 262, 1, false);
    private final Field f259_NSTMTMMH = Field.alphanumeric(s_BNK1DAI, 264, 1, false);
    private final Field f262_NSTMTMMO = Field.alphanumeric(s_BNK1DAI, 267, 2, false);
    private final Field f264_NSTMTYYC = Field.alphanumeric(s_BNK1DAI, 272, 1, false);
    private final Field f266_NSTMTYYH = Field.alphanumeric(s_BNK1DAI, 274, 1, false);
    private final Field f269_NSTMTYYO = Field.alphanumeric(s_BNK1DAI, 277, 4, false);
    private final Field f271_AVBALC = Field.alphanumeric(s_BNK1DAI, 284, 1, false);
    private final Field f273_AVBALH = Field.alphanumeric(s_BNK1DAI, 286, 1, false);
    private final Field f276_AVBALO = Field.alphanumeric(s_BNK1DAI, 289, 14, false);
    private final Field f278_ACTBALC = Field.alphanumeric(s_BNK1DAI, 306, 1, false);
    private final Field f280_ACTBALH = Field.alphanumeric(s_BNK1DAI, 308, 1, false);
    private final Field f283_ACTBALO = Field.alphanumeric(s_BNK1DAI, 311, 14, false);
    private final Field f285_MESSAGEC = Field.alphanumeric(s_BNK1DAI, 328, 1, false);
    private final Field f287_MESSAGEH = Field.alphanumeric(s_BNK1DAI, 330, 1, false);
    private final Field f290_MESSAGEO = Field.alphanumeric(s_BNK1DAI, 333, 79, false);
    private final Field f292_DUMMYC = Field.alphanumeric(s_BNK1DAI, 415, 1, false);
    private final Field f294_DUMMYH = Field.alphanumeric(s_BNK1DAI, 417, 1, false);
    private final Field f297_DUMMYO = Field.alphanumeric(s_BNK1DAI, 420, 1, false);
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
    private final Field f335_COMM_OPENED_SPLIT = Field.group(s_COMM_OPENED_SPLIT, 0, 8);
    private final Field f336_COMM_OPENED_SPLIT_DD = Field.zoned(s_COMM_OPENED_SPLIT, 0, 2, 0, false, false, false);
    private final Field f337_COMM_OPENED_SPLIT_MM = Field.zoned(s_COMM_OPENED_SPLIT, 2, 2, 0, false, false, false);
    private final Field f338_COMM_OPENED_SPLIT_YY = Field.zoned(s_COMM_OPENED_SPLIT, 4, 4, 0, false, false, false);
    private final Field f339_COMM_LAST_ST_SPLIT = Field.group(s_COMM_LAST_ST_SPLIT, 0, 8);
    private final Field f340_COMM_LAST_ST_DD = Field.zoned(s_COMM_LAST_ST_SPLIT, 0, 2, 0, false, false, false);
    private final Field f341_COMM_LAST_ST_MM = Field.zoned(s_COMM_LAST_ST_SPLIT, 2, 2, 0, false, false, false);
    private final Field f342_COMM_LAST_ST_YY = Field.zoned(s_COMM_LAST_ST_SPLIT, 4, 4, 0, false, false, false);
    private final Field f343_COMM_NEXT_ST_SPLIT = Field.group(s_COMM_NEXT_ST_SPLIT, 0, 8);
    private final Field f344_COMM_NEXT_ST_DD = Field.zoned(s_COMM_NEXT_ST_SPLIT, 0, 2, 0, false, false, false);
    private final Field f345_COMM_NEXT_ST_MM = Field.zoned(s_COMM_NEXT_ST_SPLIT, 2, 2, 0, false, false, false);
    private final Field f346_COMM_NEXT_ST_YY = Field.zoned(s_COMM_NEXT_ST_SPLIT, 4, 4, 0, false, false, false);
    private final Field f347_PARMS_SUBPGM = Field.group(s_PARMS_SUBPGM, 0, 134);
    private final Field f350_PARMS_SUBPGM_SCODE = Field.alphanumeric(s_PARMS_SUBPGM, 14, 6, false);
    private final Field f351_PARMS_SUBPGM_ACCNO = Field.zoned(s_PARMS_SUBPGM, 20, 8, 0, false, false, false);
    private final Field f362_PARMS_SUBPGM_DEL_SUCCESS = Field.alphanumeric(s_PARMS_SUBPGM, 100, 1, false);
    private final Field f363_PARMS_SUBPGM_DEL_FAIL_CD = Field.alphanumeric(s_PARMS_SUBPGM, 101, 1, false);
    private final Field f365_PARMS_SUBPGM_DEL_PCB1 = Field.group(s_PARMS_SUBPGM, 110, 8);
    private final Field f366_PARMS_SUBPGM_DEL_PCB2 = Field.group(s_PARMS_SUBPGM, 118, 8);
    private final Field f367_PARMS_SUBPGM_DEL_PCB3 = Field.group(s_PARMS_SUBPGM, 126, 8);
    private final Field f368_INQACC_COMMAREA = Field.group(s_INQACC_COMMAREA, 0, 107);
    private final Field f369_INQACC_EYE = Field.alphanumeric(s_INQACC_COMMAREA, 0, 4, false);
    private final Field f370_INQACC_CUSTNO = Field.zoned(s_INQACC_COMMAREA, 4, 10, 0, false, false, false);
    private final Field f371_INQACC_SCODE = Field.zoned(s_INQACC_COMMAREA, 14, 6, 0, false, false, false);
    private final Field f372_INQACC_ACCNO = Field.zoned(s_INQACC_COMMAREA, 20, 8, 0, false, false, false);
    private final Field f373_INQACC_ACC_TYPE = Field.alphanumeric(s_INQACC_COMMAREA, 28, 8, false);
    private final Field f374_INQACC_INT_RATE = Field.zoned(s_INQACC_COMMAREA, 36, 6, 2, false, false, false);
    private final Field f375_INQACC_OPENED = Field.zoned(s_INQACC_COMMAREA, 42, 8, 0, false, false, false);
    private final Field f380_INQACC_OVERDRAFT = Field.zoned(s_INQACC_COMMAREA, 50, 8, 0, false, false, false);
    private final Field f381_INQACC_LAST_STMT_DT = Field.zoned(s_INQACC_COMMAREA, 58, 8, 0, false, false, false);
    private final Field f386_INQACC_NEXT_STMT_DT = Field.zoned(s_INQACC_COMMAREA, 66, 8, 0, false, false, false);
    private final Field f391_INQACC_AVAIL_BAL = Field.zoned(s_INQACC_COMMAREA, 74, 12, 2, true, false, false);
    private final Field f392_INQACC_ACTUAL_BAL = Field.zoned(s_INQACC_COMMAREA, 86, 12, 2, true, false, false);
    private final Field f393_INQACC_SUCCESS = Field.alphanumeric(s_INQACC_COMMAREA, 98, 1, false);
    private final Field f394_INQACC_PCB1_POINTER = Field.group(s_INQACC_COMMAREA, 99, 8);
    private final Field f395_WS_COMM_AREA = Field.group(s_WS_COMM_AREA, 0, 102);
    private final Field f399_WS_COMM_ACCNO = Field.zoned(s_WS_COMM_AREA, 20, 8, 0, false, false, false);
    private final Field f401_WS_COMM_INT_RATE = Field.zoned(s_WS_COMM_AREA, 36, 6, 2, false, false, false);
    private final Field f402_WS_COMM_OPENED = Field.zoned(s_WS_COMM_AREA, 42, 8, 0, false, false, false);
    private final Field f403_WS_COMM_OVERDRAFT = Field.zoned(s_WS_COMM_AREA, 50, 8, 0, false, false, false);
    private final Field f404_WS_COMM_LAST_STMT_DT = Field.zoned(s_WS_COMM_AREA, 58, 8, 0, false, false, false);
    private final Field f405_WS_COMM_NEXT_STMT_DT = Field.zoned(s_WS_COMM_AREA, 66, 8, 0, false, false, false);
    private final Field f406_WS_COMM_AVAIL_BAL = Field.zoned(s_WS_COMM_AREA, 74, 12, 2, true, false, false);
    private final Field f407_WS_COMM_ACTUAL_BAL = Field.zoned(s_WS_COMM_AREA, 86, 12, 2, true, false, false);
    private final Field f418_AVAILABLE_BALANCE_DISPLAY = Field.numericEdited(s_AVAILABLE_BALANCE_DISPLAY, 0, 14, "+9999999999.99", false);
    private final Field f419_ACTUAL_BALANCE_DISPLAY = Field.numericEdited(s_ACTUAL_BALANCE_DISPLAY, 0, 14, "+9999999999.99", false);
    private final Field f420_WS_U_TIME = Field.packed(s_WS_U_TIME, 0, 15, 0, true);
    private final Field f421_WS_ORIG_DATE = Field.alphanumeric(s_WS_ORIG_DATE, 0, 10, false);
    private final Field f435_WS_TIME_NOW = Field.zoned(s_WS_TIME_DATA, 0, 6, 0, false, false, false);
    private final Field f437_WS_TIME_NOW_GRP_HH = Field.zoned(s_WS_TIME_DATA, 0, 2, 0, false, false, false);
    private final Field f438_WS_TIME_NOW_GRP_MM = Field.zoned(s_WS_TIME_DATA, 2, 2, 0, false, false, false);
    private final Field f441_ABNDINFO_REC = Field.group(s_ABNDINFO_REC, 0, 681);
    private final Field f443_ABND_UTIME_KEY = Field.packed(s_ABNDINFO_REC, 0, 15, 0, true);
    private final Field f444_ABND_TASKNO_KEY = Field.zoned(s_ABNDINFO_REC, 8, 4, 0, false, false, false);
    private final Field f445_ABND_APPLID = Field.alphanumeric(s_ABNDINFO_REC, 12, 8, false);
    private final Field f446_ABND_TRANID = Field.alphanumeric(s_ABNDINFO_REC, 20, 4, false);
    private final Field f447_ABND_DATE = Field.alphanumeric(s_ABNDINFO_REC, 24, 10, false);
    private final Field f448_ABND_TIME = Field.alphanumeric(s_ABNDINFO_REC, 34, 8, false);
    private final Field f449_ABND_CODE = Field.alphanumeric(s_ABNDINFO_REC, 42, 4, false);
    private final Field f450_ABND_PROGRAM = Field.alphanumeric(s_ABNDINFO_REC, 46, 8, false);
    private final Field f451_ABND_RESPCODE = Field.zoned(s_ABNDINFO_REC, 54, 8, 0, true, true, true);
    private final Field f452_ABND_RESP2CODE = Field.zoned(s_ABNDINFO_REC, 63, 8, 0, true, true, true);
    private final Field f453_ABND_SQLCODE = Field.zoned(s_ABNDINFO_REC, 72, 8, 0, true, true, true);
    private final Field f454_ABND_FREEFORM = Field.alphanumeric(s_ABNDINFO_REC, 81, 600, false);
    private final Field f458_COMM_SCODE = Field.alphanumeric(s_DFHCOMMAREA, 14, 6, false);
    private final Field f459_COMM_ACCNO = Field.zoned(s_DFHCOMMAREA, 20, 8, 0, false, false, false);
    private final Field f473_EIBTIME = Field.packed(s_DFHEIBLK, 0, 7, 0, true);
    private final Field f474_EIBDATE = Field.packed(s_DFHEIBLK, 4, 7, 0, true);
    private final Field f475_EIBTRNID = Field.alphanumeric(s_DFHEIBLK, 8, 4, false);
    private final Field f476_EIBTASKN = Field.packed(s_DFHEIBLK, 12, 7, 0, true);
    private final Field f477_EIBTRMID = Field.alphanumeric(s_DFHEIBLK, 16, 4, false);
    private final Field f480_EIBCALEN = Field.binary(s_DFHEIBLK, 24, 4, 0, true, false);
    private final Field f481_EIBAID = Field.alphanumeric(s_DFHEIBLK, 26, 1, false);
    private final Field f501_EIBRESP = Field.binary(s_DFHEIBLK, 76, 8, 0, true, false);
    private final Field f502_EIBRESP2 = Field.binary(s_DFHEIBLK, 80, 8, 0, true, false);
    private final Field f504_GG_RETURN_CODE = Field.binary(s_GG_RETURN_CODE, 0, 4, 0, true, false);
    private long f2_WS_CICS_RESP;  // WS-CICS-RESP PIC S9(8) BINARY
    private long f3_WS_CICS_RESP2;  // WS-CICS-RESP2 PIC S9(8) BINARY
    private String f6_WS_CICS_FAIL_MSG;  // WS-CICS-FAIL-MSG PIC X(70)
    private String f13_VALID_DATA_SW;  // VALID-DATA-SW PIC X
    private String f15_SEND_FLAG;  // SEND-FLAG PIC X
    private BigDecimal f17_ACTION_NUM;  // ACTION-NUM PIC 9 DISPLAY
    private long f19_RESPONSE_CODE;  // RESPONSE-CODE PIC S9(8) BINARY
    private String f20_COMMUNICATION_AREA;  // COMMUNICATION-AREA PIC X
    private String f396_WS_COMM_EYE;  // WS-COMM-EYE PIC X(4)
    private String f397_WS_COMM_CUSTNO;  // WS-COMM-CUSTNO PIC X(10)
    private String f398_WS_COMM_SCODE;  // WS-COMM-SCODE PIC X(6)
    private String f400_WS_COMM_ACC_TYPE;  // WS-COMM-ACC-TYPE PIC X(8)
    private String f408_WS_COMM_SUCCESS;  // WS-COMM-SUCCESS PIC X
    private String f409_WS_COMM_FAIL_CD;  // WS-COMM-FAIL-CD PIC X
    private String f410_WS_COMM_DEL_SUCCESS;  // WS-COMM-DEL-SUCCESS PIC X
    private String f411_WS_COMM_DEL_FAIL_CD;  // WS-COMM-DEL-FAIL-CD PIC X
    private BigDecimal f412_COMM_AVAIL_BAL_DISP;  // COMM-AVAIL-BAL-DISP PIC 9(12) DISPLAY
    private BigDecimal f413_COMM_ACT_BAL_DISP;  // COMM-ACT-BAL-DISP PIC 9(12) DISPLAY
    private BigDecimal f415_WS_AVAIL_BAL_UNSIGN;  // WS-AVAIL-BAL-UNSIGN PIC 9(12) DISPLAY
    private BigDecimal f416_WS_ACT_BAL_UNSIGN;  // WS-ACT-BAL-UNSIGN PIC 9(12) DISPLAY
    private String f417_COMPANY_NAME_FULL;  // COMPANY-NAME-FULL PIC X(32)
    private String f429_WS_ORIG_DATE_DD_X;  // WS-ORIG-DATE-DD-X PIC XX
    private String f431_WS_ORIG_DATE_MM_X;  // WS-ORIG-DATE-MM-X PIC XX
    private String f433_WS_ORIG_DATE_YYYY_X;  // WS-ORIG-DATE-YYYY-X PIC X(4)
    private String f440_WS_ABEND_PGM;  // WS-ABEND-PGM PIC X(8)
    /** WS-COMM-AREA's bytes, its typed fields written into them first. */
    private Field pack_f395_WS_COMM_AREA() {
        Cobol.putText(Field.alphanumeric(s_WS_COMM_AREA, 0, 4, false), f396_WS_COMM_EYE, CS);
        Cobol.putText(Field.alphanumeric(s_WS_COMM_AREA, 4, 10, false), f397_WS_COMM_CUSTNO, CS);
        Cobol.putText(Field.alphanumeric(s_WS_COMM_AREA, 14, 6, false), f398_WS_COMM_SCODE, CS);
        Cobol.putText(Field.alphanumeric(s_WS_COMM_AREA, 28, 8, false), f400_WS_COMM_ACC_TYPE, CS);
        Cobol.putText(Field.alphanumeric(s_WS_COMM_AREA, 98, 1, false), f408_WS_COMM_SUCCESS, CS);
        Cobol.putText(Field.alphanumeric(s_WS_COMM_AREA, 99, 1, false), f409_WS_COMM_FAIL_CD, CS);
        Cobol.putText(Field.alphanumeric(s_WS_COMM_AREA, 100, 1, false), f410_WS_COMM_DEL_SUCCESS, CS);
        Cobol.putText(Field.alphanumeric(s_WS_COMM_AREA, 101, 1, false), f411_WS_COMM_DEL_FAIL_CD, CS);
        return f395_WS_COMM_AREA;
    }

    /** WS-COMM-AREA's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_f395_WS_COMM_AREA() {
        f396_WS_COMM_EYE = Cobol.text(Field.alphanumeric(s_WS_COMM_AREA, 0, 4, false), CS);
        f397_WS_COMM_CUSTNO = Cobol.text(Field.alphanumeric(s_WS_COMM_AREA, 4, 10, false), CS);
        f398_WS_COMM_SCODE = Cobol.text(Field.alphanumeric(s_WS_COMM_AREA, 14, 6, false), CS);
        f400_WS_COMM_ACC_TYPE = Cobol.text(Field.alphanumeric(s_WS_COMM_AREA, 28, 8, false), CS);
        f408_WS_COMM_SUCCESS = Cobol.text(Field.alphanumeric(s_WS_COMM_AREA, 98, 1, false), CS);
        f409_WS_COMM_FAIL_CD = Cobol.text(Field.alphanumeric(s_WS_COMM_AREA, 99, 1, false), CS);
        f410_WS_COMM_DEL_SUCCESS = Cobol.text(Field.alphanumeric(s_WS_COMM_AREA, 100, 1, false), CS);
        f411_WS_COMM_DEL_FAIL_CD = Cobol.text(Field.alphanumeric(s_WS_COMM_AREA, 101, 1, false), CS);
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
            java.util.Map.entry("DAD999", 20),
            java.util.Map.entry("DAD010", 19),
            java.util.Map.entry("DEL-ACC-DATA", 18),
            java.util.Map.entry("GAD999", 17),
            java.util.Map.entry("GAD010", 16),
            java.util.Map.entry("GET-ACC-DATA", 15),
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

    private void in_Bnk1dacWsCommArea(Bnk1dacWsCommArea d, Storage s, int base) {
        if (d == null) {
            return;
        }
        Cobol.move(d.getWsCommEye() == null ? "" : d.getWsCommEye(), Field.alphanumeric(s, base + 0, 4, false), CS);
        Cobol.move(d.getWsCommCustno() == null ? "" : d.getWsCommCustno(), Field.alphanumeric(s, base + 4, 10, false), CS);
        Cobol.move(d.getWsCommScode() == null ? "" : d.getWsCommScode(), Field.alphanumeric(s, base + 14, 6, false), CS);
        Cobol.move(d.getWsCommAccno() == null ? BigDecimal.ZERO : new BigDecimal(d.getWsCommAccno().toString()), Field.zoned(s, base + 20, 8, 0, false, false, false), CS);
        Cobol.move(d.getWsCommAccType() == null ? "" : d.getWsCommAccType(), Field.alphanumeric(s, base + 28, 8, false), CS);
        Cobol.move(d.getWsCommIntRate() == null ? BigDecimal.ZERO : new BigDecimal(d.getWsCommIntRate().toString()), Field.zoned(s, base + 36, 6, 2, false, false, false), CS);
        Cobol.move(d.getWsCommOpened() == null ? BigDecimal.ZERO : new BigDecimal(d.getWsCommOpened().toString()), Field.zoned(s, base + 42, 8, 0, false, false, false), CS);
        Cobol.move(d.getWsCommOverdraft() == null ? BigDecimal.ZERO : new BigDecimal(d.getWsCommOverdraft().toString()), Field.zoned(s, base + 50, 8, 0, false, false, false), CS);
        Cobol.move(d.getWsCommLastStmtDt() == null ? BigDecimal.ZERO : new BigDecimal(d.getWsCommLastStmtDt().toString()), Field.zoned(s, base + 58, 8, 0, false, false, false), CS);
        Cobol.move(d.getWsCommNextStmtDt() == null ? BigDecimal.ZERO : new BigDecimal(d.getWsCommNextStmtDt().toString()), Field.zoned(s, base + 66, 8, 0, false, false, false), CS);
        Cobol.move(d.getWsCommAvailBal() == null ? BigDecimal.ZERO : new BigDecimal(d.getWsCommAvailBal().toString()), Field.zoned(s, base + 74, 12, 2, true, false, false), CS);
        Cobol.move(d.getWsCommActualBal() == null ? BigDecimal.ZERO : new BigDecimal(d.getWsCommActualBal().toString()), Field.zoned(s, base + 86, 12, 2, true, false, false), CS);
        Cobol.move(d.getWsCommSuccess() == null ? "" : d.getWsCommSuccess(), Field.alphanumeric(s, base + 98, 1, false), CS);
        Cobol.move(d.getWsCommFailCd() == null ? "" : d.getWsCommFailCd(), Field.alphanumeric(s, base + 99, 1, false), CS);
        Cobol.move(d.getWsCommDelSuccess() == null ? "" : d.getWsCommDelSuccess(), Field.alphanumeric(s, base + 100, 1, false), CS);
        Cobol.move(d.getWsCommDelFailCd() == null ? "" : d.getWsCommDelFailCd(), Field.alphanumeric(s, base + 101, 1, false), CS);
    }

    private void fill_Bnk1dacWsCommArea(Bnk1dacWsCommArea d, Storage s, int base) {
        d.setWsCommEye(Cobol.text(Field.alphanumeric(s, base + 0, 4, false), CS));
        d.setWsCommCustno(Cobol.text(Field.alphanumeric(s, base + 4, 10, false), CS));
        d.setWsCommScode(Cobol.text(Field.alphanumeric(s, base + 14, 6, false), CS));
        d.setWsCommAccno(Cobol.num(Field.zoned(s, base + 20, 8, 0, false, false, false), CS).intValue());
        d.setWsCommAccType(Cobol.text(Field.alphanumeric(s, base + 28, 8, false), CS));
        d.setWsCommIntRate(Cobol.num(Field.zoned(s, base + 36, 6, 2, false, false, false), CS));
        d.setWsCommOpened(Cobol.num(Field.zoned(s, base + 42, 8, 0, false, false, false), CS).intValue());
        d.setWsCommOverdraft(Cobol.num(Field.zoned(s, base + 50, 8, 0, false, false, false), CS).intValue());
        d.setWsCommLastStmtDt(Cobol.num(Field.zoned(s, base + 58, 8, 0, false, false, false), CS).intValue());
        d.setWsCommNextStmtDt(Cobol.num(Field.zoned(s, base + 66, 8, 0, false, false, false), CS).intValue());
        d.setWsCommAvailBal(Cobol.num(Field.zoned(s, base + 74, 12, 2, true, false, false), CS));
        d.setWsCommActualBal(Cobol.num(Field.zoned(s, base + 86, 12, 2, true, false, false), CS));
        d.setWsCommSuccess(Cobol.text(Field.alphanumeric(s, base + 98, 1, false), CS));
        d.setWsCommFailCd(Cobol.text(Field.alphanumeric(s, base + 99, 1, false), CS));
        d.setWsCommDelSuccess(Cobol.text(Field.alphanumeric(s, base + 100, 1, false), CS));
        d.setWsCommDelFailCd(Cobol.text(Field.alphanumeric(s, base + 101, 1, false), CS));
    }

    private Bnk1dacWsCommArea out_Bnk1dacWsCommArea(Storage s, int base) {
        Bnk1dacWsCommArea d = new Bnk1dacWsCommArea();
        fill_Bnk1dacWsCommArea(d, s, base);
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


    private final DatasetResolver datasets;
    private final CobolFiles files;
    private final MainframeClock clock;

    public Bnk1dacService(DatasetResolver datasets, CobolFiles files, MainframeClock clock) {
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
        System.arraycopy(IMAGE_s_BNK1DAI, 0, s_BNK1DAI.bytes, 0, IMAGE_s_BNK1DAI.length);
        System.arraycopy(IMAGE_s_DFHAID, 0, s_DFHAID.bytes, 0, IMAGE_s_DFHAID.length);
        System.arraycopy(IMAGE_s_COMM_OPENED_SPLIT, 0, s_COMM_OPENED_SPLIT.bytes, 0, IMAGE_s_COMM_OPENED_SPLIT.length);
        System.arraycopy(IMAGE_s_COMM_LAST_ST_SPLIT, 0, s_COMM_LAST_ST_SPLIT.bytes, 0, IMAGE_s_COMM_LAST_ST_SPLIT.length);
        System.arraycopy(IMAGE_s_COMM_NEXT_ST_SPLIT, 0, s_COMM_NEXT_ST_SPLIT.bytes, 0, IMAGE_s_COMM_NEXT_ST_SPLIT.length);
        System.arraycopy(IMAGE_s_PARMS_SUBPGM, 0, s_PARMS_SUBPGM.bytes, 0, IMAGE_s_PARMS_SUBPGM.length);
        System.arraycopy(IMAGE_s_INQACC_COMMAREA, 0, s_INQACC_COMMAREA.bytes, 0, IMAGE_s_INQACC_COMMAREA.length);
        System.arraycopy(IMAGE_s_WS_COMM_AREA, 0, s_WS_COMM_AREA.bytes, 0, IMAGE_s_WS_COMM_AREA.length);
        System.arraycopy(IMAGE_s_WS_STUFF, 0, s_WS_STUFF.bytes, 0, IMAGE_s_WS_STUFF.length);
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
        f396_WS_COMM_EYE = "    ";
        f397_WS_COMM_CUSTNO = "          ";
        f398_WS_COMM_SCODE = "      ";
        f400_WS_COMM_ACC_TYPE = "        ";
        f408_WS_COMM_SUCCESS = " ";
        f409_WS_COMM_FAIL_CD = " ";
        f410_WS_COMM_DEL_SUCCESS = " ";
        f411_WS_COMM_DEL_FAIL_CD = " ";
        f412_COMM_AVAIL_BAL_DISP = new BigDecimal("0");
        f413_COMM_ACT_BAL_DISP = new BigDecimal("0");
        f415_WS_AVAIL_BAL_UNSIGN = new BigDecimal("0");
        f416_WS_ACT_BAL_UNSIGN = new BigDecimal("0");
        f417_COMPANY_NAME_FULL = "                                ";
        f429_WS_ORIG_DATE_DD_X = "  ";
        f431_WS_ORIG_DATE_MM_X = "  ";
        f433_WS_ORIG_DATE_YYYY_X = "    ";
        f440_WS_ABEND_PGM = "ABNDPROC";
        Cobol.moveFigurative(Figurative.ZEROS, f418_AVAILABLE_BALANCE_DISPLAY, CS);
        Cobol.moveFigurative(Figurative.ZEROS, f419_ACTUAL_BALANCE_DISPLAY, CS);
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
        return Cobol.num(f504_GG_RETURN_CODE, CS).intValue();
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
            Cobol.move(task.transid(), f475_EIBTRNID, CS);
            Cobol.move(task.termid() == null ? "" : task.termid(), f477_EIBTRMID, CS);
            Cobol.store(f476_EIBTASKN, BigDecimal.valueOf(task.taskNumber()), false, CS);
            java.time.LocalDateTime now = task.now();
            Cobol.store(f474_EIBDATE, BigDecimal.valueOf((now.getYear() - 1900) * 1000L + now.getDayOfYear()), false, CS);
            Cobol.store(f473_EIBTIME, BigDecimal.valueOf(now.getHour() * 10000L + now.getMinute() * 100L + now.getSecond()), false, CS);
            switch (task.aid() == null ? "" : task.aid()) {
                case "NULL" -> Cobol.move(f299_DFHNULL, f481_EIBAID, CS);
                case "ENTER" -> Cobol.move(f300_DFHENTER, f481_EIBAID, CS);
                case "CLEAR" -> Cobol.move(f301_DFHCLEAR, f481_EIBAID, CS);
                case "CLRP" -> Cobol.move(f302_DFHCLRP, f481_EIBAID, CS);
                case "PEN" -> Cobol.move(f303_DFHPEN, f481_EIBAID, CS);
                case "OPID" -> Cobol.move(f304_DFHOPID, f481_EIBAID, CS);
                case "MSRE" -> Cobol.move(f305_DFHMSRE, f481_EIBAID, CS);
                case "STRF" -> Cobol.move(f306_DFHSTRF, f481_EIBAID, CS);
                case "TRIG" -> Cobol.move(f307_DFHTRIG, f481_EIBAID, CS);
                case "PA1" -> Cobol.move(f308_DFHPA1, f481_EIBAID, CS);
                case "PA2" -> Cobol.move(f309_DFHPA2, f481_EIBAID, CS);
                case "PA3" -> Cobol.move(f310_DFHPA3, f481_EIBAID, CS);
                case "PF1" -> Cobol.move(f311_DFHPF1, f481_EIBAID, CS);
                case "PF2" -> Cobol.move(f312_DFHPF2, f481_EIBAID, CS);
                case "PF3" -> Cobol.move(f313_DFHPF3, f481_EIBAID, CS);
                case "PF4" -> Cobol.move(f314_DFHPF4, f481_EIBAID, CS);
                case "PF5" -> Cobol.move(f315_DFHPF5, f481_EIBAID, CS);
                case "PF6" -> Cobol.move(f316_DFHPF6, f481_EIBAID, CS);
                case "PF7" -> Cobol.move(f317_DFHPF7, f481_EIBAID, CS);
                case "PF8" -> Cobol.move(f318_DFHPF8, f481_EIBAID, CS);
                case "PF9" -> Cobol.move(f319_DFHPF9, f481_EIBAID, CS);
                case "PF10" -> Cobol.move(f320_DFHPF10, f481_EIBAID, CS);
                case "PF11" -> Cobol.move(f321_DFHPF11, f481_EIBAID, CS);
                case "PF12" -> Cobol.move(f322_DFHPF12, f481_EIBAID, CS);
                case "PF13" -> Cobol.move(f323_DFHPF13, f481_EIBAID, CS);
                case "PF14" -> Cobol.move(f324_DFHPF14, f481_EIBAID, CS);
                case "PF15" -> Cobol.move(f325_DFHPF15, f481_EIBAID, CS);
                case "PF16" -> Cobol.move(f326_DFHPF16, f481_EIBAID, CS);
                case "PF17" -> Cobol.move(f327_DFHPF17, f481_EIBAID, CS);
                case "PF18" -> Cobol.move(f328_DFHPF18, f481_EIBAID, CS);
                case "PF19" -> Cobol.move(f329_DFHPF19, f481_EIBAID, CS);
                case "PF20" -> Cobol.move(f330_DFHPF20, f481_EIBAID, CS);
                case "PF21" -> Cobol.move(f331_DFHPF21, f481_EIBAID, CS);
                case "PF22" -> Cobol.move(f332_DFHPF22, f481_EIBAID, CS);
                case "PF23" -> Cobol.move(f333_DFHPF23, f481_EIBAID, CS);
                case "PF24" -> Cobol.move(f334_DFHPF24, f481_EIBAID, CS);
                default -> { }
            }
            Object ca = task.hasCommarea() ? task.commarea(Object.class) : null;
            int calen = 0;
            if (ca instanceof Bnk1dacWsCommArea x) {
                in_Bnk1dacWsCommArea(x, s_DFHCOMMAREA, 0);
                caBack = () -> fill_Bnk1dacWsCommArea(x, s_DFHCOMMAREA, 0);
                calen = DetCics.eibCalen(task, 102);
            } else if (ca instanceof AbndprocDfhcommarea x) {
                in_AbndprocDfhcommarea(x, s_DFHCOMMAREA, 0);
                caBack = () -> fill_AbndprocDfhcommarea(x, s_DFHCOMMAREA, 0);
                calen = DetCics.eibCalen(task, 681);
            } else if (ca instanceof DelaccDfhcommarea x) {
                in_DelaccDfhcommarea(x, s_DFHCOMMAREA, 0);
                caBack = () -> fill_DelaccDfhcommarea(x, s_DFHCOMMAREA, 0);
                calen = DetCics.eibCalen(task, 134);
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
            Cobol.store(f480_EIBCALEN, BigDecimal.valueOf(calen), false, CS);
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

    public Bnk1dacWsCommArea handleTransaction(String transid, Bnk1dacWsCommArea request) {
        CicsTask.Region region = CicsTask.region();
        CicsTask task = region.transaction(transid, request);
        region.run(task, "BNK1DAC", this::runTask);
        return task.returned(Bnk1dacWsCommArea.class);
    }

    public Bnk1dacWsCommArea handleTransaction(String transid, Bnk1dacWsCommArea request, byte[] area) {
        CicsTask.Region region = CicsTask.region();
        CicsTask task = region.transaction(transid, request, area);
        region.run(task, "BNK1DAC", this::runTask);
        lastAnswerBytes = task.returnedBytes();
        return task.returned(Bnk1dacWsCommArea.class);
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
            return Cobol.num(f504_GG_RETURN_CODE, CS).intValue();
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
        if ((Cobol.num(f480_EIBCALEN, CS).compareTo(BigDecimal.ZERO) == 0)) {
            // MOVE LOW-VALUE TO BNK1DAO
            Cobol.moveFigurative(Figurative.LOW_VALUES, f149_BNK1DAO, CS);
            // MOVE -1 TO ACCNOL
            Cobol.move(DM1, f29_ACCNOL, CS);
            // SET SEND-ERASE TO TRUE
            f15_SEND_FLAG = "1";
            // INITIALIZE WS-COMM-AREA
            pack_f395_WS_COMM_AREA();
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f395_WS_COMM_AREA.storage(), f395_WS_COMM_AREA.offset() + 0, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f395_WS_COMM_AREA.storage(), f395_WS_COMM_AREA.offset() + 4, 10, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f395_WS_COMM_AREA.storage(), f395_WS_COMM_AREA.offset() + 14, 6, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f395_WS_COMM_AREA.storage(), f395_WS_COMM_AREA.offset() + 20, 8, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f395_WS_COMM_AREA.storage(), f395_WS_COMM_AREA.offset() + 28, 8, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f395_WS_COMM_AREA.storage(), f395_WS_COMM_AREA.offset() + 36, 6, 2, false, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f395_WS_COMM_AREA.storage(), f395_WS_COMM_AREA.offset() + 42, 8, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f395_WS_COMM_AREA.storage(), f395_WS_COMM_AREA.offset() + 50, 8, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f395_WS_COMM_AREA.storage(), f395_WS_COMM_AREA.offset() + 58, 8, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f395_WS_COMM_AREA.storage(), f395_WS_COMM_AREA.offset() + 66, 8, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f395_WS_COMM_AREA.storage(), f395_WS_COMM_AREA.offset() + 74, 12, 2, true, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f395_WS_COMM_AREA.storage(), f395_WS_COMM_AREA.offset() + 86, 12, 2, true, false, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f395_WS_COMM_AREA.storage(), f395_WS_COMM_AREA.offset() + 98, 1, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f395_WS_COMM_AREA.storage(), f395_WS_COMM_AREA.offset() + 99, 1, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f395_WS_COMM_AREA.storage(), f395_WS_COMM_AREA.offset() + 100, 1, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f395_WS_COMM_AREA.storage(), f395_WS_COMM_AREA.offset() + 101, 1, false), CS);
            unpack_f395_WS_COMM_AREA();
            // PERFORM SEND-MAP
            perform(21, 23);
        } else if ((((Cobol.compare(f481_EIBAID, f308_DFHPA1, CS) == 0 || Cobol.compare(f481_EIBAID, f309_DFHPA2, CS) == 0) || Cobol.compare(f481_EIBAID, f310_DFHPA3, CS) == 0))) {
            // CONTINUE
        } else if ((Cobol.compare(f481_EIBAID, f313_DFHPF3, CS) == 0)) {
            // EXEC CICS RETURN TRANSID('OMEN') IMMEDIATE RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
            int[] rr1 = task.returnImmediate("OMEN".strip(), null, null);
            if (rr1[0] == 0) { caBack.run(); throw new Goback(); }
            Cobol.store(f501_EIBRESP, BigDecimal.valueOf(rr1[0]), false, CS);
            Cobol.store(f502_EIBRESP2, BigDecimal.valueOf(rr1[1]), false, CS);
            f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(rr1[0]), 8, true, false, CS);
            f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(rr1[1]), 8, true, false, CS);
        } else if ((Cobol.compare(f481_EIBAID, f315_DFHPF5, CS) == 0)) {
            // PERFORM PROCESS-MAP
            perform(3, 5);
        } else if ((Cobol.compare(f481_EIBAID, f322_DFHPF12, CS) == 0)) {
            // PERFORM SEND-TERMINATION-MSG
            perform(24, 26);
            // EXEC CICS RETURN END-EXEC
            caBack.run();
            task.returnTransid(null, null);
            if (true) throw new Goback();
        } else if ((Cobol.compare(f481_EIBAID, f301_DFHCLEAR, CS) == 0)) {
            // EXEC CICS SEND CONTROL ERASE FREEKB END-EXEC
            task.sendControl(null, "ERASE", "FREEKB");
            Cobol.store(f501_EIBRESP, BigDecimal.valueOf(0), false, CS);
            Cobol.store(f502_EIBRESP2, BigDecimal.valueOf(0), false, CS);
            if (0 != 0) {
                int to = condition(DetCics.condition(0));
                if (to >= 0) return GOTO | to;
            }
            // EXEC CICS RETURN END-EXEC
            caBack.run();
            task.returnTransid(null, null);
            if (true) throw new Goback();
        } else if ((Cobol.compare(f481_EIBAID, f300_DFHENTER, CS) == 0)) {
            // PERFORM PROCESS-MAP
            perform(3, 5);
        } else if (true) {
            // MOVE LOW-VALUES TO BNK1DAO
            Cobol.moveFigurative(Figurative.LOW_VALUES, f149_BNK1DAO, CS);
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
        if (!(Cobol.num(f480_EIBCALEN, CS).compareTo(BigDecimal.ZERO) == 0)) {
            // IF INQACC-EYE = 'ACCT'
            if (Cobol.compare(f369_INQACC_EYE, "ACCT", CS) == 0) {
                // MOVE INQACC-EYE TO WS-COMM-EYE
                f396_WS_COMM_EYE = Cobol.moveText(f369_INQACC_EYE, 4, CS);
                // MOVE INQACC-CUSTNO TO WS-COMM-CUSTNO
                f397_WS_COMM_CUSTNO = Cobol.moveText(f370_INQACC_CUSTNO, 10, CS);
                // MOVE INQACC-SCODE TO WS-COMM-SCODE
                f398_WS_COMM_SCODE = Cobol.moveText(f371_INQACC_SCODE, 6, CS);
                // MOVE INQACC-ACCNO TO WS-COMM-ACCNO
                Cobol.move(f372_INQACC_ACCNO, f399_WS_COMM_ACCNO, CS);
                // MOVE INQACC-ACC-TYPE TO WS-COMM-ACC-TYPE
                f400_WS_COMM_ACC_TYPE = Cobol.moveText(f373_INQACC_ACC_TYPE, 8, CS);
                // MOVE INQACC-INT-RATE TO WS-COMM-INT-RATE
                Cobol.move(f374_INQACC_INT_RATE, f401_WS_COMM_INT_RATE, CS);
                // MOVE INQACC-OPENED TO WS-COMM-OPENED
                Cobol.move(f375_INQACC_OPENED, f402_WS_COMM_OPENED, CS);
                // MOVE INQACC-OVERDRAFT TO WS-COMM-OVERDRAFT
                Cobol.move(f380_INQACC_OVERDRAFT, f403_WS_COMM_OVERDRAFT, CS);
                // MOVE INQACC-LAST-STMT-DT TO WS-COMM-LAST-STMT-DT
                Cobol.move(f381_INQACC_LAST_STMT_DT, f404_WS_COMM_LAST_STMT_DT, CS);
                // MOVE INQACC-NEXT-STMT-DT TO WS-COMM-NEXT-STMT-DT
                Cobol.move(f386_INQACC_NEXT_STMT_DT, f405_WS_COMM_NEXT_STMT_DT, CS);
                // MOVE INQACC-AVAIL-BAL TO WS-COMM-AVAIL-BAL
                Cobol.move(f391_INQACC_AVAIL_BAL, f406_WS_COMM_AVAIL_BAL, CS);
                // MOVE INQACC-ACTUAL-BAL TO WS-COMM-ACTUAL-BAL
                Cobol.move(f392_INQACC_ACTUAL_BAL, f407_WS_COMM_ACTUAL_BAL, CS);
                // MOVE INQACC-SUCCESS TO WS-COMM-SUCCESS
                f408_WS_COMM_SUCCESS = Cobol.moveText(f393_INQACC_SUCCESS, 1, CS);
            } else {
                // INITIALIZE WS-COMM-AREA
                pack_f395_WS_COMM_AREA();
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f395_WS_COMM_AREA.storage(), f395_WS_COMM_AREA.offset() + 0, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f395_WS_COMM_AREA.storage(), f395_WS_COMM_AREA.offset() + 4, 10, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f395_WS_COMM_AREA.storage(), f395_WS_COMM_AREA.offset() + 14, 6, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f395_WS_COMM_AREA.storage(), f395_WS_COMM_AREA.offset() + 20, 8, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f395_WS_COMM_AREA.storage(), f395_WS_COMM_AREA.offset() + 28, 8, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f395_WS_COMM_AREA.storage(), f395_WS_COMM_AREA.offset() + 36, 6, 2, false, false, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f395_WS_COMM_AREA.storage(), f395_WS_COMM_AREA.offset() + 42, 8, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f395_WS_COMM_AREA.storage(), f395_WS_COMM_AREA.offset() + 50, 8, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f395_WS_COMM_AREA.storage(), f395_WS_COMM_AREA.offset() + 58, 8, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f395_WS_COMM_AREA.storage(), f395_WS_COMM_AREA.offset() + 66, 8, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f395_WS_COMM_AREA.storage(), f395_WS_COMM_AREA.offset() + 74, 12, 2, true, false, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f395_WS_COMM_AREA.storage(), f395_WS_COMM_AREA.offset() + 86, 12, 2, true, false, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f395_WS_COMM_AREA.storage(), f395_WS_COMM_AREA.offset() + 98, 1, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f395_WS_COMM_AREA.storage(), f395_WS_COMM_AREA.offset() + 99, 1, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f395_WS_COMM_AREA.storage(), f395_WS_COMM_AREA.offset() + 100, 1, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f395_WS_COMM_AREA.storage(), f395_WS_COMM_AREA.offset() + 101, 1, false), CS);
                unpack_f395_WS_COMM_AREA();
            }
        }
        // EXEC CICS RETURN TRANSID('ODAC') COMMAREA(WS-COMM-AREA) LENGTH(102) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
        pack_f395_WS_COMM_AREA();
        int[] rr2 = task.returnTransidResp("ODAC".strip(), out_Bnk1dacWsCommArea(f395_WS_COMM_AREA.storage(), f395_WS_COMM_AREA.offset()), 102, Cobol.commarea(f395_WS_COMM_AREA, 102).bytes);
        if (rr2[0] == 0) { caBack.run(); throw new Goback(); }
        Cobol.store(f501_EIBRESP, BigDecimal.valueOf(rr2[0]), false, CS);
        Cobol.store(f502_EIBRESP2, BigDecimal.valueOf(rr2[1]), false, CS);
        f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(rr2[0]), 8, true, false, CS);
        f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(rr2[1]), 8, true, false, CS);
        // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
        if (!(f2_WS_CICS_RESP == 0L)) {
            // INITIALIZE ABNDINFO-REC
            Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 12, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 20, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 24, 10, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 34, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 42, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 46, 8, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 81, 600, false), CS);
            // MOVE EIBRESP TO ABND-RESPCODE
            Cobol.move(f501_EIBRESP, f451_ABND_RESPCODE, CS);
            // MOVE EIBRESP2 TO ABND-RESP2CODE
            Cobol.move(f502_EIBRESP2, f452_ABND_RESP2CODE, CS);
            // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
            DetCics.putText(f445_ABND_APPLID, task.assignApplid(), CS);
            // MOVE EIBTASKN TO ABND-TASKNO-KEY
            Cobol.move(f476_EIBTASKN, f444_ABND_TASKNO_KEY, CS);
            // MOVE EIBTRNID TO ABND-TRANID
            Cobol.move(f475_EIBTRNID, f446_ABND_TRANID, CS);
            // PERFORM POPULATE-TIME-DATE
            perform(30, 32);
            // MOVE WS-ORIG-DATE TO ABND-DATE
            Cobol.move(f421_WS_ORIG_DATE, f447_ABND_DATE, CS);
            // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
            Cobol.string(f448_ABND_TIME, null, CS, Cobol.StringPart.size(f437_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f438_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f438_WS_TIME_NOW_GRP_MM));
            // MOVE WS-U-TIME TO ABND-UTIME-KEY
            Cobol.move(f420_WS_U_TIME, f443_ABND_UTIME_KEY, CS);
            // MOVE 'HBNK' TO ABND-CODE
            Cobol.move("HBNK", f449_ABND_CODE, CS);
            // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
            DetCics.putText(f450_ABND_PROGRAM, "BNK1DAC ", CS);
            // MOVE ZEROS TO ABND-SQLCODE
            Cobol.moveFigurative(Figurative.ZEROS, f453_ABND_SQLCODE, CS);
            // STRING 'A010 - RETURN TRANSID(ODAC) FAIL.' DELIMITED BY SIZE, 'EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY SI
            Cobol.string(f454_ABND_FREEFORM, null, CS, Cobol.StringPart.size("A010 - RETURN TRANSID(ODAC) FAIL.", CS), Cobol.StringPart.size("EIBRESP=", CS), Cobol.StringPart.size(f451_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f452_ABND_RESP2CODE));
            // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
            Storage cw5 = Cobol.commarea(f441_ABNDINFO_REC, 681);
            AbndprocDfhcommarea ca4 = out_AbndprocDfhcommarea(Cobol.commarea(f441_ABNDINFO_REC, 681), 0);
            String lr3 = task.link(f440_WS_ABEND_PGM.strip(), ca4, 681, cw5.bytes);
            if ("NORMAL".equals(lr3)) {
                if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca4, cw5, 0); }
                Cobol.commareaBack(cw5, f441_ABNDINFO_REC);
            }
            String exit6 = task.abendExit();
            if (exit6 != null) return GOTO | paragraph(exit6);
            if (task.ended()) throw abended();
            Cobol.store(f501_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr3)), false, CS);
            Cobol.store(f502_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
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
            // MOVE 'BNK1DAC - A010 - RETURN TRANSID(ODAC) FAIL' TO WS-CICS-FAIL-MSG
            f6_WS_CICS_FAIL_MSG = "BNK1DAC - A010 - RETURN TRANSID(ODAC) FAIL                            ";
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
        // IF EIBAID = DFHENTER
        if (Cobol.compare(f481_EIBAID, f300_DFHENTER, CS) == 0) {
            // PERFORM EDIT-DATA
            perform(9, 11);
            // IF VALID-DATA
            if (isValidData()) {
                // PERFORM GET-ACC-DATA
                perform(15, 17);
            } else {
                // INITIALIZE PARMS-SUBPGM
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f347_PARMS_SUBPGM.storage(), f347_PARMS_SUBPGM.offset() + 0, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f347_PARMS_SUBPGM.storage(), f347_PARMS_SUBPGM.offset() + 4, 10, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f347_PARMS_SUBPGM.storage(), f347_PARMS_SUBPGM.offset() + 14, 6, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f347_PARMS_SUBPGM.storage(), f347_PARMS_SUBPGM.offset() + 20, 8, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f347_PARMS_SUBPGM.storage(), f347_PARMS_SUBPGM.offset() + 28, 8, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f347_PARMS_SUBPGM.storage(), f347_PARMS_SUBPGM.offset() + 36, 6, 2, false, false, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f347_PARMS_SUBPGM.storage(), f347_PARMS_SUBPGM.offset() + 42, 8, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f347_PARMS_SUBPGM.storage(), f347_PARMS_SUBPGM.offset() + 50, 8, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f347_PARMS_SUBPGM.storage(), f347_PARMS_SUBPGM.offset() + 58, 8, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f347_PARMS_SUBPGM.storage(), f347_PARMS_SUBPGM.offset() + 66, 8, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f347_PARMS_SUBPGM.storage(), f347_PARMS_SUBPGM.offset() + 74, 12, 2, true, false, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f347_PARMS_SUBPGM.storage(), f347_PARMS_SUBPGM.offset() + 86, 12, 2, true, false, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f347_PARMS_SUBPGM.storage(), f347_PARMS_SUBPGM.offset() + 98, 1, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f347_PARMS_SUBPGM.storage(), f347_PARMS_SUBPGM.offset() + 99, 1, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f347_PARMS_SUBPGM.storage(), f347_PARMS_SUBPGM.offset() + 100, 1, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f347_PARMS_SUBPGM.storage(), f347_PARMS_SUBPGM.offset() + 101, 1, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f347_PARMS_SUBPGM.storage(), f347_PARMS_SUBPGM.offset() + 102, 8, false), CS);
                Cobol.moveFigurative(Figurative.LOW_VALUES, Field.group(f347_PARMS_SUBPGM.storage(), f347_PARMS_SUBPGM.offset() + 110, 8), CS);
                Cobol.moveFigurative(Figurative.LOW_VALUES, Field.group(f347_PARMS_SUBPGM.storage(), f347_PARMS_SUBPGM.offset() + 118, 8), CS);
                Cobol.moveFigurative(Figurative.LOW_VALUES, Field.group(f347_PARMS_SUBPGM.storage(), f347_PARMS_SUBPGM.offset() + 126, 8), CS);
            }
        }
        // IF EIBAID = DFHPF5
        if (Cobol.compare(f481_EIBAID, f315_DFHPF5, CS) == 0) {
            // PERFORM VALIDATE-DATA
            perform(12, 14);
            // IF VALID-DATA
            if (isValidData()) {
                // PERFORM DEL-ACC-DATA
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
        // EXEC CICS RECEIVE MAP('BNK1DA') MAPSET('BNK1DAM') INTO(BNK1DAI) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
        int[] planned10 = task.planned("RECEIVE-MAP", "BNK1DA");
        java.util.Optional<Bnk1daScreen> received7 = planned10[0] != 0 ? java.util.Optional.empty() : task.receive("BNK1DA", "BNK1DAM", Bnk1daScreen.class);
        int resp9 = planned10[0] != 0 ? planned10[0] : received7.isPresent() ? 0 : 36;
        if (received7.isPresent()) {
            java.util.Arrays.fill(f21_BNK1DAI.storage().bytes, f21_BNK1DAI.offset(), f21_BNK1DAI.offset() + f21_BNK1DAI.length(), (byte) 0);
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
        Cobol.store(f501_EIBRESP, BigDecimal.valueOf(resp9), false, CS);
        Cobol.store(f502_EIBRESP2, BigDecimal.valueOf(0), false, CS);
        f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(resp9), 8, true, false, CS);
        f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(0), 8, true, false, CS);
        // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
        if (!(f2_WS_CICS_RESP == 0L)) {
            // INITIALIZE ABNDINFO-REC
            Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 12, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 20, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 24, 10, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 34, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 42, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 46, 8, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 81, 600, false), CS);
            // MOVE EIBRESP TO ABND-RESPCODE
            Cobol.move(f501_EIBRESP, f451_ABND_RESPCODE, CS);
            // MOVE EIBRESP2 TO ABND-RESP2CODE
            Cobol.move(f502_EIBRESP2, f452_ABND_RESP2CODE, CS);
            // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
            DetCics.putText(f445_ABND_APPLID, task.assignApplid(), CS);
            // MOVE EIBTASKN TO ABND-TASKNO-KEY
            Cobol.move(f476_EIBTASKN, f444_ABND_TASKNO_KEY, CS);
            // MOVE EIBTRNID TO ABND-TRANID
            Cobol.move(f475_EIBTRNID, f446_ABND_TRANID, CS);
            // PERFORM POPULATE-TIME-DATE
            perform(30, 32);
            // MOVE WS-ORIG-DATE TO ABND-DATE
            Cobol.move(f421_WS_ORIG_DATE, f447_ABND_DATE, CS);
            // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
            Cobol.string(f448_ABND_TIME, null, CS, Cobol.StringPart.size(f437_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f438_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f438_WS_TIME_NOW_GRP_MM));
            // MOVE WS-U-TIME TO ABND-UTIME-KEY
            Cobol.move(f420_WS_U_TIME, f443_ABND_UTIME_KEY, CS);
            // MOVE 'HBNK' TO ABND-CODE
            Cobol.move("HBNK", f449_ABND_CODE, CS);
            // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
            DetCics.putText(f450_ABND_PROGRAM, "BNK1DAC ", CS);
            // MOVE ZEROS TO ABND-SQLCODE
            Cobol.moveFigurative(Figurative.ZEROS, f453_ABND_SQLCODE, CS);
            // STRING 'RM010 - RECEIVE MAP FAIL.' DELIMITED BY SIZE, 'EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY SIZE, ABND
            Cobol.string(f454_ABND_FREEFORM, null, CS, Cobol.StringPart.size("RM010 - RECEIVE MAP FAIL.", CS), Cobol.StringPart.size("EIBRESP=", CS), Cobol.StringPart.size(f451_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f452_ABND_RESP2CODE));
            // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
            Storage cw13 = Cobol.commarea(f441_ABNDINFO_REC, 681);
            AbndprocDfhcommarea ca12 = out_AbndprocDfhcommarea(Cobol.commarea(f441_ABNDINFO_REC, 681), 0);
            String lr11 = task.link(f440_WS_ABEND_PGM.strip(), ca12, 681, cw13.bytes);
            if ("NORMAL".equals(lr11)) {
                if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca12, cw13, 0); }
                Cobol.commareaBack(cw13, f441_ABNDINFO_REC);
            }
            String exit14 = task.abendExit();
            if (exit14 != null) return GOTO | paragraph(exit14);
            if (task.ended()) throw abended();
            Cobol.store(f501_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr11)), false, CS);
            Cobol.store(f502_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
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
            // MOVE 'BNK1DAC - RM010 - RECEIVE MAP FAIL ' TO WS-CICS-FAIL-MSG
            f6_WS_CICS_FAIL_MSG = "BNK1DAC - RM010 - RECEIVE MAP FAIL                                    ";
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
        // IF ACCNOI = LOW-VALUES OR ACCNOL = 0
        if ((Cobol.compareFigurative(f34_ACCNOI, Figurative.LOW_VALUES, CS) == 0 || Cobol.num(f29_ACCNOL, CS).compareTo(D0) == 0)) {
            // MOVE 'Please enter an account number.' TO MESSAGEO
            Cobol.move("Please enter an account number.", f290_MESSAGEO, CS);
            // MOVE 'N' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "N";
            // GO TO ED999
            if (true) return GOTO | 11;
        }
        // EXEC CICS BIF DEEDIT FIELD(ACCNOI) END-EXEC
        int resp15 = CicsTask.deeditResp(f34_ACCNOI.length());
        if (resp15 == 0) DetCics.deedit(f34_ACCNOI, f34_ACCNOI.length(), CS, REGION);
        Cobol.store(f501_EIBRESP, BigDecimal.valueOf(resp15), false, CS);
        Cobol.store(f502_EIBRESP2, BigDecimal.valueOf(0), false, CS);
        if (resp15 != 0) {
            int to = condition(DetCics.condition(resp15));
            if (to >= 0) return GOTO | to;
        }
        // IF ACCNOI NOT NUMERIC
        if (!(Cobol.isNumeric(f34_ACCNOI, CS))) {
            // MOVE 'Please enter an account number.' TO MESSAGEO
            Cobol.move("Please enter an account number.", f290_MESSAGEO, CS);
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
        // IF COMM-SCODE = ZEROES OR LOW-VALUES OR COMM-ACCNO = ZEROES OR LOW-VALUES
        if ((((Cobol.compareFigurative(f458_COMM_SCODE, Figurative.ZEROS, CS) == 0 || Cobol.compareFigurative(f458_COMM_SCODE, Figurative.LOW_VALUES, CS) == 0) || Cobol.cmpNum(f459_COMM_ACCNO, CS).compareTo(BigDecimal.ZERO) == 0) || Cobol.compareFigurative(f459_COMM_ACCNO, Figurative.LOW_VALUES, CS) == 0)) {
            // MOVE 'N' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "N";
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f290_MESSAGEO, CS);
            // STRING 'Please enter an account number.' DELIMITED BY SIZE, INTO MESSAGEO
            Cobol.string(f290_MESSAGEO, null, CS, Cobol.StringPart.size("Please enter an account number.", CS));
            // MOVE -1 TO ACCNOL
            Cobol.move(DM1, f29_ACCNOL, CS);
        }
        return 14;
    }

    /** VD999. */
    private int p14() {
        // EXIT
        return 15;
    }

    /** GET-ACC-DATA. */
    private int p15() {

        return 16;
    }

    /** GAD010. */
    private int p16() {
        // INITIALIZE PARMS-SUBPGM INQACC-COMMAREA
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f347_PARMS_SUBPGM.storage(), f347_PARMS_SUBPGM.offset() + 0, 4, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f347_PARMS_SUBPGM.storage(), f347_PARMS_SUBPGM.offset() + 4, 10, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f347_PARMS_SUBPGM.storage(), f347_PARMS_SUBPGM.offset() + 14, 6, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f347_PARMS_SUBPGM.storage(), f347_PARMS_SUBPGM.offset() + 20, 8, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f347_PARMS_SUBPGM.storage(), f347_PARMS_SUBPGM.offset() + 28, 8, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f347_PARMS_SUBPGM.storage(), f347_PARMS_SUBPGM.offset() + 36, 6, 2, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f347_PARMS_SUBPGM.storage(), f347_PARMS_SUBPGM.offset() + 42, 8, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f347_PARMS_SUBPGM.storage(), f347_PARMS_SUBPGM.offset() + 50, 8, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f347_PARMS_SUBPGM.storage(), f347_PARMS_SUBPGM.offset() + 58, 8, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f347_PARMS_SUBPGM.storage(), f347_PARMS_SUBPGM.offset() + 66, 8, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f347_PARMS_SUBPGM.storage(), f347_PARMS_SUBPGM.offset() + 74, 12, 2, true, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f347_PARMS_SUBPGM.storage(), f347_PARMS_SUBPGM.offset() + 86, 12, 2, true, false, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f347_PARMS_SUBPGM.storage(), f347_PARMS_SUBPGM.offset() + 98, 1, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f347_PARMS_SUBPGM.storage(), f347_PARMS_SUBPGM.offset() + 99, 1, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f347_PARMS_SUBPGM.storage(), f347_PARMS_SUBPGM.offset() + 100, 1, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f347_PARMS_SUBPGM.storage(), f347_PARMS_SUBPGM.offset() + 101, 1, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f347_PARMS_SUBPGM.storage(), f347_PARMS_SUBPGM.offset() + 102, 8, false), CS);
        Cobol.moveFigurative(Figurative.LOW_VALUES, Field.group(f347_PARMS_SUBPGM.storage(), f347_PARMS_SUBPGM.offset() + 110, 8), CS);
        Cobol.moveFigurative(Figurative.LOW_VALUES, Field.group(f347_PARMS_SUBPGM.storage(), f347_PARMS_SUBPGM.offset() + 118, 8), CS);
        Cobol.moveFigurative(Figurative.LOW_VALUES, Field.group(f347_PARMS_SUBPGM.storage(), f347_PARMS_SUBPGM.offset() + 126, 8), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f368_INQACC_COMMAREA.storage(), f368_INQACC_COMMAREA.offset() + 0, 4, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f368_INQACC_COMMAREA.storage(), f368_INQACC_COMMAREA.offset() + 4, 10, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f368_INQACC_COMMAREA.storage(), f368_INQACC_COMMAREA.offset() + 14, 6, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f368_INQACC_COMMAREA.storage(), f368_INQACC_COMMAREA.offset() + 20, 8, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f368_INQACC_COMMAREA.storage(), f368_INQACC_COMMAREA.offset() + 28, 8, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f368_INQACC_COMMAREA.storage(), f368_INQACC_COMMAREA.offset() + 36, 6, 2, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f368_INQACC_COMMAREA.storage(), f368_INQACC_COMMAREA.offset() + 42, 8, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f368_INQACC_COMMAREA.storage(), f368_INQACC_COMMAREA.offset() + 50, 8, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f368_INQACC_COMMAREA.storage(), f368_INQACC_COMMAREA.offset() + 58, 8, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f368_INQACC_COMMAREA.storage(), f368_INQACC_COMMAREA.offset() + 66, 8, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f368_INQACC_COMMAREA.storage(), f368_INQACC_COMMAREA.offset() + 74, 12, 2, true, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f368_INQACC_COMMAREA.storage(), f368_INQACC_COMMAREA.offset() + 86, 12, 2, true, false, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f368_INQACC_COMMAREA.storage(), f368_INQACC_COMMAREA.offset() + 98, 1, false), CS);
        Cobol.moveFigurative(Figurative.LOW_VALUES, Field.group(f368_INQACC_COMMAREA.storage(), f368_INQACC_COMMAREA.offset() + 99, 8), CS);
        // SET INQACC-PCB1-POINTER TO NULL
        Cobol.moveFigurative(Figurative.LOW_VALUES, f394_INQACC_PCB1_POINTER, CS);
        // MOVE ACCNOI TO PARMS-SUBPGM-ACCNO INQACC-ACCNO
        Cobol.move(f34_ACCNOI, f351_PARMS_SUBPGM_ACCNO, CS);
        Cobol.move(f34_ACCNOI, f372_INQACC_ACCNO, CS);
        // EXEC CICS LINK PROGRAM('INQACC') COMMAREA(INQACC-COMMAREA) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) SYNCONRETURN END-EXEC
        Storage cw18 = Cobol.commarea(f368_INQACC_COMMAREA, 107);
        InqaccDfhcommarea ca17 = out_InqaccDfhcommarea(Cobol.commarea(f368_INQACC_COMMAREA, 107), 0);
        String lr16 = task.link("INQACC".strip(), ca17, 107, cw18.bytes);
        if ("NORMAL".equals(lr16)) {
            if (!task.linkAreaBack()) { in_InqaccDfhcommarea(ca17, cw18, 0); }
            Cobol.commareaBack(cw18, f368_INQACC_COMMAREA);
        }
        String exit19 = task.abendExit();
        if (exit19 != null) return GOTO | paragraph(exit19);
        if (task.ended()) throw abended();
        Cobol.store(f501_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr16)), false, CS);
        Cobol.store(f502_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
        f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(DetCics.resp(lr16)), 8, true, false, CS);
        f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(task.transferResp2()), 8, true, false, CS);
        // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
        if (!(f2_WS_CICS_RESP == 0L)) {
            // INITIALIZE ABNDINFO-REC
            Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 12, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 20, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 24, 10, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 34, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 42, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 46, 8, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 81, 600, false), CS);
            // MOVE EIBRESP TO ABND-RESPCODE
            Cobol.move(f501_EIBRESP, f451_ABND_RESPCODE, CS);
            // MOVE EIBRESP2 TO ABND-RESP2CODE
            Cobol.move(f502_EIBRESP2, f452_ABND_RESP2CODE, CS);
            // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
            DetCics.putText(f445_ABND_APPLID, task.assignApplid(), CS);
            // MOVE EIBTASKN TO ABND-TASKNO-KEY
            Cobol.move(f476_EIBTASKN, f444_ABND_TASKNO_KEY, CS);
            // MOVE EIBTRNID TO ABND-TRANID
            Cobol.move(f475_EIBTRNID, f446_ABND_TRANID, CS);
            // PERFORM POPULATE-TIME-DATE
            perform(30, 32);
            // MOVE WS-ORIG-DATE TO ABND-DATE
            Cobol.move(f421_WS_ORIG_DATE, f447_ABND_DATE, CS);
            // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
            Cobol.string(f448_ABND_TIME, null, CS, Cobol.StringPart.size(f437_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f438_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f438_WS_TIME_NOW_GRP_MM));
            // MOVE WS-U-TIME TO ABND-UTIME-KEY
            Cobol.move(f420_WS_U_TIME, f443_ABND_UTIME_KEY, CS);
            // MOVE 'HBNK' TO ABND-CODE
            Cobol.move("HBNK", f449_ABND_CODE, CS);
            // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
            DetCics.putText(f450_ABND_PROGRAM, "BNK1DAC ", CS);
            // MOVE ZEROS TO ABND-SQLCODE
            Cobol.moveFigurative(Figurative.ZEROS, f453_ABND_SQLCODE, CS);
            // STRING 'GAD010 - LINK INQACC FAIL.' DELIMITED BY SIZE, 'EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY SIZE, ABN
            Cobol.string(f454_ABND_FREEFORM, null, CS, Cobol.StringPart.size("GAD010  - LINK INQACC FAIL.", CS), Cobol.StringPart.size("EIBRESP=", CS), Cobol.StringPart.size(f451_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f452_ABND_RESP2CODE));
            // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
            Storage cw22 = Cobol.commarea(f441_ABNDINFO_REC, 681);
            AbndprocDfhcommarea ca21 = out_AbndprocDfhcommarea(Cobol.commarea(f441_ABNDINFO_REC, 681), 0);
            String lr20 = task.link(f440_WS_ABEND_PGM.strip(), ca21, 681, cw22.bytes);
            if ("NORMAL".equals(lr20)) {
                if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca21, cw22, 0); }
                Cobol.commareaBack(cw22, f441_ABNDINFO_REC);
            }
            String exit23 = task.abendExit();
            if (exit23 != null) return GOTO | paragraph(exit23);
            if (task.ended()) throw abended();
            Cobol.store(f501_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr20)), false, CS);
            Cobol.store(f502_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
            if (DetCics.resp(lr20) != 0) {
                int to = condition(DetCics.condition(DetCics.resp(lr20)));
                if (to >= 0) return GOTO | to;
            }
            // INITIALIZE WS-FAIL-INFO
            pack_f4_WS_FAIL_INFO();
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 9, 70, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 85, 10, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 102, 10, 0, false, false, false), CS);
            unpack_f4_WS_FAIL_INFO();
            // MOVE 'BNK1DAC - GAD010 - LINK INQACC FAIL ' TO WS-CICS-FAIL-MSG
            f6_WS_CICS_FAIL_MSG = "BNK1DAC - GAD010 - LINK INQACC  FAIL                                  ";
            // MOVE WS-CICS-RESP TO WS-CICS-RESP-DISP
            Cobol.move(BigDecimal.valueOf(f2_WS_CICS_RESP), f8_WS_CICS_RESP_DISP, CS);
            // MOVE WS-CICS-RESP2 TO WS-CICS-RESP2-DISP
            Cobol.move(BigDecimal.valueOf(f3_WS_CICS_RESP2), f10_WS_CICS_RESP2_DISP, CS);
            // PERFORM ABEND-THIS-TASK
            perform(27, 29);
        }
        // IF INQACC-ACC-TYPE = SPACES AND INQACC-INT-RATE = 0 AND INQACC-SUCCESS = 'N'
        if (((Cobol.compareFigurative(f373_INQACC_ACC_TYPE, Figurative.SPACES, CS) == 0 && Cobol.cmpNum(f374_INQACC_INT_RATE, CS).compareTo(D0) == 0) && Cobol.compare(f393_INQACC_SUCCESS, "N", CS) == 0)) {
            // MOVE 'Sorry, but that account number was not found.' TO MESSAGEO
            Cobol.move("Sorry, but that account number was not found.", f290_MESSAGEO, CS);
            // MOVE 'N' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "N";
            // MOVE SPACES TO SORTCO
            Cobol.moveFigurative(Figurative.SPACES, f178_SORTCO, CS);
            // MOVE SPACES TO CUSTNOO
            Cobol.moveFigurative(Figurative.SPACES, f171_CUSTNOO, CS);
            // MOVE SPACES TO ACCNO2O
            Cobol.moveFigurative(Figurative.SPACES, f185_ACCNO2O, CS);
            // MOVE SPACES TO ACTYPEO
            Cobol.moveFigurative(Figurative.SPACES, f192_ACTYPEO, CS);
            // MOVE zero TO INTRTO
            Cobol.moveFigurative(Figurative.ZEROS, f199_INTRTO, CS);
            // MOVE SPACES TO COMM-OPENED-SPLIT
            Cobol.moveFigurative(Figurative.SPACES, f335_COMM_OPENED_SPLIT, CS);
            // MOVE SPACES TO OPENDDO
            Cobol.moveFigurative(Figurative.SPACES, f206_OPENDDO, CS);
            // MOVE SPACES TO OPENMMO
            Cobol.moveFigurative(Figurative.SPACES, f213_OPENMMO, CS);
            // MOVE SPACES TO OPENYYO
            Cobol.moveFigurative(Figurative.SPACES, f220_OPENYYO, CS);
            // MOVE SPACES TO OVERDRO
            Cobol.moveFigurative(Figurative.SPACES, f227_OVERDRO, CS);
            // MOVE SPACES TO COMM-LAST-ST-SPLIT
            Cobol.moveFigurative(Figurative.SPACES, f339_COMM_LAST_ST_SPLIT, CS);
            // MOVE SPACES TO LSTMTDDO
            Cobol.moveFigurative(Figurative.SPACES, f234_LSTMTDDO, CS);
            // MOVE SPACES TO LSTMTMMO
            Cobol.moveFigurative(Figurative.SPACES, f241_LSTMTMMO, CS);
            // MOVE SPACES TO LSTMTYYO
            Cobol.moveFigurative(Figurative.SPACES, f248_LSTMTYYO, CS);
            // MOVE SPACES TO COMM-NEXT-ST-SPLIT
            Cobol.moveFigurative(Figurative.SPACES, f343_COMM_NEXT_ST_SPLIT, CS);
            // MOVE SPACES TO NSTMTDDO
            Cobol.moveFigurative(Figurative.SPACES, f255_NSTMTDDO, CS);
            // MOVE SPACES TO NSTMTMMO
            Cobol.moveFigurative(Figurative.SPACES, f262_NSTMTMMO, CS);
            // MOVE SPACES TO NSTMTYYO
            Cobol.moveFigurative(Figurative.SPACES, f269_NSTMTYYO, CS);
            // MOVE zero TO AVAILABLE-BALANCE-DISPLAY
            Cobol.moveFigurative(Figurative.ZEROS, f418_AVAILABLE_BALANCE_DISPLAY, CS);
            // MOVE zero TO ACTUAL-BALANCE-DISPLAY
            Cobol.moveFigurative(Figurative.ZEROS, f419_ACTUAL_BALANCE_DISPLAY, CS);
            // MOVE available-balance-display TO AVBALO
            Cobol.move(f418_AVAILABLE_BALANCE_DISPLAY, f276_AVBALO, CS);
            // MOVE actual-balance-display TO ACTBALO
            Cobol.move(f419_ACTUAL_BALANCE_DISPLAY, f283_ACTBALO, CS);
            // GO TO GAD999
            if (true) return GOTO | 17;
        }
        // MOVE INQACC-SCODE TO SORTCO
        Cobol.move(f371_INQACC_SCODE, f178_SORTCO, CS);
        // MOVE INQACC-CUSTNO TO CUSTNOO
        Cobol.move(f370_INQACC_CUSTNO, f171_CUSTNOO, CS);
        // MOVE INQACC-ACCNO TO ACCNO2O
        Cobol.move(f372_INQACC_ACCNO, f185_ACCNO2O, CS);
        // MOVE INQACC-ACC-TYPE TO ACTYPEO
        Cobol.move(f373_INQACC_ACC_TYPE, f192_ACTYPEO, CS);
        // MOVE INQACC-INT-RATE TO INTRTO
        Cobol.move(f374_INQACC_INT_RATE, f199_INTRTO, CS);
        // MOVE INQACC-OPENED TO COMM-OPENED-SPLIT
        Cobol.move(f375_INQACC_OPENED, f335_COMM_OPENED_SPLIT, CS);
        // MOVE COMM-OPENED-SPLIT-DD TO OPENDDO
        Cobol.move(f336_COMM_OPENED_SPLIT_DD, f206_OPENDDO, CS);
        // MOVE COMM-OPENED-SPLIT-MM TO OPENMMO
        Cobol.move(f337_COMM_OPENED_SPLIT_MM, f213_OPENMMO, CS);
        // MOVE COMM-OPENED-SPLIT-YY TO OPENYYO
        Cobol.move(f338_COMM_OPENED_SPLIT_YY, f220_OPENYYO, CS);
        // MOVE INQACC-OVERDRAFT TO OVERDRO
        Cobol.move(f380_INQACC_OVERDRAFT, f227_OVERDRO, CS);
        // MOVE INQACC-LAST-STMT-DT TO COMM-LAST-ST-SPLIT
        Cobol.move(f381_INQACC_LAST_STMT_DT, f339_COMM_LAST_ST_SPLIT, CS);
        // MOVE COMM-LAST-ST-DD TO LSTMTDDO
        Cobol.move(f340_COMM_LAST_ST_DD, f234_LSTMTDDO, CS);
        // MOVE COMM-LAST-ST-MM TO LSTMTMMO
        Cobol.move(f341_COMM_LAST_ST_MM, f241_LSTMTMMO, CS);
        // MOVE COMM-LAST-ST-YY TO LSTMTYYO
        Cobol.move(f342_COMM_LAST_ST_YY, f248_LSTMTYYO, CS);
        // MOVE INQACC-NEXT-STMT-DT TO COMM-NEXT-ST-SPLIT
        Cobol.move(f386_INQACC_NEXT_STMT_DT, f343_COMM_NEXT_ST_SPLIT, CS);
        // MOVE COMM-NEXT-ST-DD TO NSTMTDDO
        Cobol.move(f344_COMM_NEXT_ST_DD, f255_NSTMTDDO, CS);
        // MOVE COMM-NEXT-ST-MM TO NSTMTMMO
        Cobol.move(f345_COMM_NEXT_ST_MM, f262_NSTMTMMO, CS);
        // MOVE COMM-NEXT-ST-YY TO NSTMTYYO
        Cobol.move(f346_COMM_NEXT_ST_YY, f269_NSTMTYYO, CS);
        // MOVE INQACC-AVAIL-BAL TO AVAILABLE-BALANCE-DISPLAY
        Cobol.move(f391_INQACC_AVAIL_BAL, f418_AVAILABLE_BALANCE_DISPLAY, CS);
        // MOVE INQACC-ACTUAL-BAL TO ACTual-balance-display
        Cobol.move(f392_INQACC_ACTUAL_BAL, f419_ACTUAL_BALANCE_DISPLAY, CS);
        // MOVE available-balance-display TO AVBALO
        Cobol.move(f418_AVAILABLE_BALANCE_DISPLAY, f276_AVBALO, CS);
        // MOVE actual-balance-display TO ACTBALO
        Cobol.move(f419_ACTUAL_BALANCE_DISPLAY, f283_ACTBALO, CS);
        // MOVE SPACES TO MESSAGEO
        Cobol.moveFigurative(Figurative.SPACES, f290_MESSAGEO, CS);
        // STRING 'If you wish to delete the Account press <PF5>.' DELIMITED BY SIZE, ' ' DELIMITED BY SIZE INTO MESSAGEO
        Cobol.string(f290_MESSAGEO, null, CS, Cobol.StringPart.size("If you wish to delete the Account press <PF5>.", CS), Cobol.StringPart.size(" ", CS));
        return 17;
    }

    /** GAD999. */
    private int p17() {
        // EXIT
        return 18;
    }

    /** DEL-ACC-DATA. */
    private int p18() {

        return 19;
    }

    /** DAD010. */
    private int p19() {
        // INITIALIZE PARMS-SUBPGM
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f347_PARMS_SUBPGM.storage(), f347_PARMS_SUBPGM.offset() + 0, 4, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f347_PARMS_SUBPGM.storage(), f347_PARMS_SUBPGM.offset() + 4, 10, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f347_PARMS_SUBPGM.storage(), f347_PARMS_SUBPGM.offset() + 14, 6, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f347_PARMS_SUBPGM.storage(), f347_PARMS_SUBPGM.offset() + 20, 8, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f347_PARMS_SUBPGM.storage(), f347_PARMS_SUBPGM.offset() + 28, 8, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f347_PARMS_SUBPGM.storage(), f347_PARMS_SUBPGM.offset() + 36, 6, 2, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f347_PARMS_SUBPGM.storage(), f347_PARMS_SUBPGM.offset() + 42, 8, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f347_PARMS_SUBPGM.storage(), f347_PARMS_SUBPGM.offset() + 50, 8, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f347_PARMS_SUBPGM.storage(), f347_PARMS_SUBPGM.offset() + 58, 8, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f347_PARMS_SUBPGM.storage(), f347_PARMS_SUBPGM.offset() + 66, 8, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f347_PARMS_SUBPGM.storage(), f347_PARMS_SUBPGM.offset() + 74, 12, 2, true, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f347_PARMS_SUBPGM.storage(), f347_PARMS_SUBPGM.offset() + 86, 12, 2, true, false, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f347_PARMS_SUBPGM.storage(), f347_PARMS_SUBPGM.offset() + 98, 1, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f347_PARMS_SUBPGM.storage(), f347_PARMS_SUBPGM.offset() + 99, 1, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f347_PARMS_SUBPGM.storage(), f347_PARMS_SUBPGM.offset() + 100, 1, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f347_PARMS_SUBPGM.storage(), f347_PARMS_SUBPGM.offset() + 101, 1, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f347_PARMS_SUBPGM.storage(), f347_PARMS_SUBPGM.offset() + 102, 8, false), CS);
        Cobol.moveFigurative(Figurative.LOW_VALUES, Field.group(f347_PARMS_SUBPGM.storage(), f347_PARMS_SUBPGM.offset() + 110, 8), CS);
        Cobol.moveFigurative(Figurative.LOW_VALUES, Field.group(f347_PARMS_SUBPGM.storage(), f347_PARMS_SUBPGM.offset() + 118, 8), CS);
        Cobol.moveFigurative(Figurative.LOW_VALUES, Field.group(f347_PARMS_SUBPGM.storage(), f347_PARMS_SUBPGM.offset() + 126, 8), CS);
        // COMPUTE PARMS-SUBPGM-ACCNO = FUNCTION NUMVAL(ACCNO2I)
        BigDecimal v24 = Hfp.numval(Cobol.text(f52_ACCNO2I, CS), false);
        Cobol.store(f351_PARMS_SUBPGM_ACCNO, Hfp.fixedStore(v24, 0, false), false, CS);
        // SET PARMS-SUBPGM-DEL-PCB1 TO NULL
        Cobol.moveFigurative(Figurative.LOW_VALUES, f365_PARMS_SUBPGM_DEL_PCB1, CS);
        // SET PARMS-SUBPGM-DEL-PCB2 TO NULL
        Cobol.moveFigurative(Figurative.LOW_VALUES, f366_PARMS_SUBPGM_DEL_PCB2, CS);
        // SET PARMS-SUBPGM-DEL-PCB3 TO NULL
        Cobol.moveFigurative(Figurative.LOW_VALUES, f367_PARMS_SUBPGM_DEL_PCB3, CS);
        // EXEC CICS LINK PROGRAM('DELACC') COMMAREA(PARMS-SUBPGM) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) SYNCONRETURN END-EXEC
        Storage cw27 = Cobol.commarea(f347_PARMS_SUBPGM, 134);
        DelaccDfhcommarea ca26 = out_DelaccDfhcommarea(Cobol.commarea(f347_PARMS_SUBPGM, 134), 0);
        String lr25 = task.link("DELACC".strip(), ca26, 134, cw27.bytes);
        if ("NORMAL".equals(lr25)) {
            if (!task.linkAreaBack()) { in_DelaccDfhcommarea(ca26, cw27, 0); }
            Cobol.commareaBack(cw27, f347_PARMS_SUBPGM);
        }
        String exit28 = task.abendExit();
        if (exit28 != null) return GOTO | paragraph(exit28);
        if (task.ended()) throw abended();
        Cobol.store(f501_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr25)), false, CS);
        Cobol.store(f502_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
        f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(DetCics.resp(lr25)), 8, true, false, CS);
        f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(task.transferResp2()), 8, true, false, CS);
        // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
        if (!(f2_WS_CICS_RESP == 0L)) {
            // INITIALIZE WS-FAIL-INFO
            pack_f4_WS_FAIL_INFO();
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 9, 70, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 85, 10, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 102, 10, 0, false, false, false), CS);
            unpack_f4_WS_FAIL_INFO();
            // MOVE 'BNK1DAC - DAD010 - LINK DELACC FAIL ' TO WS-CICS-FAIL-MSG
            f6_WS_CICS_FAIL_MSG = "BNK1DAC - DAD010 - LINK DELACC  FAIL                                  ";
            // MOVE WS-CICS-RESP TO WS-CICS-RESP-DISP
            Cobol.move(BigDecimal.valueOf(f2_WS_CICS_RESP), f8_WS_CICS_RESP_DISP, CS);
            // MOVE WS-CICS-RESP2 TO WS-CICS-RESP2-DISP
            Cobol.move(BigDecimal.valueOf(f3_WS_CICS_RESP2), f10_WS_CICS_RESP2_DISP, CS);
            // PERFORM ABEND-THIS-TASK
            perform(27, 29);
        }
        // IF PARMS-SUBPGM-DEL-SUCCESS = 'N' AND PARMS-SUBPGM-DEL-FAIL-CD = '1'
        if ((Cobol.compare(f362_PARMS_SUBPGM_DEL_SUCCESS, "N", CS) == 0 && Cobol.compare(f363_PARMS_SUBPGM_DEL_FAIL_CD, "1", CS) == 0)) {
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f290_MESSAGEO, CS);
            // STRING 'Sorry, but that account number was not found.' DELIMITED BY SIZE, ' Account NOT deleted.' DELIMITED BY SIZE INTO MESSAGEO
            Cobol.string(f290_MESSAGEO, null, CS, Cobol.StringPart.size("Sorry, but that account number was not found.", CS), Cobol.StringPart.size(" Account NOT deleted.", CS));
            // MOVE 'N' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "N";
            // MOVE PARMS-SUBPGM-SCODE TO SORTCO
            Cobol.move(f350_PARMS_SUBPGM_SCODE, f178_SORTCO, CS);
            // GO TO DAD999
            if (true) return GOTO | 20;
        }
        // IF PARMS-SUBPGM-DEL-SUCCESS = 'N' AND PARMS-SUBPGM-DEL-FAIL-CD = '2'
        if ((Cobol.compare(f362_PARMS_SUBPGM_DEL_SUCCESS, "N", CS) == 0 && Cobol.compare(f363_PARMS_SUBPGM_DEL_FAIL_CD, "2", CS) == 0)) {
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f290_MESSAGEO, CS);
            // STRING 'Sorry, but a datastore error occurred.' DELIMITED BY SIZE, ' Account NOT deleted.' DELIMITED BY SIZE INTO MESSAGEO
            Cobol.string(f290_MESSAGEO, null, CS, Cobol.StringPart.size("Sorry, but a datastore error occurred.", CS), Cobol.StringPart.size(" Account NOT deleted.", CS));
            // MOVE 'N' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "N";
            // MOVE PARMS-SUBPGM-SCODE TO SORTCO
            Cobol.move(f350_PARMS_SUBPGM_SCODE, f178_SORTCO, CS);
            // GO TO DAD999
            if (true) return GOTO | 20;
        }
        // IF PARMS-SUBPGM-DEL-SUCCESS = 'N' AND PARMS-SUBPGM-DEL-FAIL-CD = '3'
        if ((Cobol.compare(f362_PARMS_SUBPGM_DEL_SUCCESS, "N", CS) == 0 && Cobol.compare(f363_PARMS_SUBPGM_DEL_FAIL_CD, "3", CS) == 0)) {
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f290_MESSAGEO, CS);
            // STRING 'Sorry, but a delete error occurred.' DELIMITED BY SIZE, ' Account NOT deleted.' DELIMITED BY SIZE INTO MESSAGEO
            Cobol.string(f290_MESSAGEO, null, CS, Cobol.StringPart.size("Sorry, but a delete error occurred.", CS), Cobol.StringPart.size(" Account NOT deleted.", CS));
            // MOVE 'N' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "N";
            // MOVE PARMS-SUBPGM-SCODE TO SORTCO
            Cobol.move(f350_PARMS_SUBPGM_SCODE, f178_SORTCO, CS);
            // GO TO DAD999
            if (true) return GOTO | 20;
        }
        // IF PARMS-SUBPGM-DEL-SUCCESS = 'N'
        if (Cobol.compare(f362_PARMS_SUBPGM_DEL_SUCCESS, "N", CS) == 0) {
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f290_MESSAGEO, CS);
            // STRING 'Sorry, but a delete error occurred.' DELIMITED BY SIZE, ' Account NOT deleted.' DELIMITED BY SIZE INTO MESSAGEO
            Cobol.string(f290_MESSAGEO, null, CS, Cobol.StringPart.size("Sorry, but a delete error occurred.", CS), Cobol.StringPart.size(" Account NOT deleted.", CS));
            // MOVE 'N' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "N";
            // MOVE PARMS-SUBPGM-SCODE TO SORTCO
            Cobol.move(f350_PARMS_SUBPGM_SCODE, f178_SORTCO, CS);
            // GO TO DAD999
            if (true) return GOTO | 20;
        }
        // MOVE SPACES TO SORTCO
        Cobol.moveFigurative(Figurative.SPACES, f178_SORTCO, CS);
        // MOVE SPACES TO CUSTNOO
        Cobol.moveFigurative(Figurative.SPACES, f171_CUSTNOO, CS);
        // MOVE SPACES TO ACCNO2O
        Cobol.moveFigurative(Figurative.SPACES, f185_ACCNO2O, CS);
        // MOVE SPACES TO ACTYPEO
        Cobol.moveFigurative(Figurative.SPACES, f192_ACTYPEO, CS);
        // MOVE ZERO TO INTRTO
        Cobol.moveFigurative(Figurative.ZEROS, f199_INTRTO, CS);
        // MOVE SPACES TO OPENDDO
        Cobol.moveFigurative(Figurative.SPACES, f206_OPENDDO, CS);
        // MOVE SPACES TO OPENMMO
        Cobol.moveFigurative(Figurative.SPACES, f213_OPENMMO, CS);
        // MOVE SPACES TO OPENYYO
        Cobol.moveFigurative(Figurative.SPACES, f220_OPENYYO, CS);
        // MOVE SPACES TO OVERDRO
        Cobol.moveFigurative(Figurative.SPACES, f227_OVERDRO, CS);
        // MOVE SPACES TO LSTMTDDO
        Cobol.moveFigurative(Figurative.SPACES, f234_LSTMTDDO, CS);
        // MOVE SPACES TO LSTMTMMO
        Cobol.moveFigurative(Figurative.SPACES, f241_LSTMTMMO, CS);
        // MOVE SPACES TO LSTMTYYO
        Cobol.moveFigurative(Figurative.SPACES, f248_LSTMTYYO, CS);
        // MOVE SPACES TO NSTMTDDO
        Cobol.moveFigurative(Figurative.SPACES, f255_NSTMTDDO, CS);
        // MOVE SPACES TO NSTMTMMO
        Cobol.moveFigurative(Figurative.SPACES, f262_NSTMTMMO, CS);
        // MOVE SPACES TO NSTMTYYO
        Cobol.moveFigurative(Figurative.SPACES, f269_NSTMTYYO, CS);
        // MOVE ZERO TO AVAILABLE-BALANCE-DISPLAY
        Cobol.moveFigurative(Figurative.ZEROS, f418_AVAILABLE_BALANCE_DISPLAY, CS);
        // MOVE ZERO TO ACTUAL-BALANCE-DISPLAY
        Cobol.moveFigurative(Figurative.ZEROS, f419_ACTUAL_BALANCE_DISPLAY, CS);
        // MOVE AVAILABLE-BALANCE-DISPLAY TO AVBALO
        Cobol.move(f418_AVAILABLE_BALANCE_DISPLAY, f276_AVBALO, CS);
        // MOVE ACTUAL-BALANCE-DISPLAY TO ACTBALO
        Cobol.move(f419_ACTUAL_BALANCE_DISPLAY, f283_ACTBALO, CS);
        // MOVE SPACES TO MESSAGEO
        Cobol.moveFigurative(Figurative.SPACES, f290_MESSAGEO, CS);
        // STRING 'Account ' DELIMITED BY SIZE, PARMS-SUBPGM-ACCNO DELIMITED BY SIZE, ' was successfully deleted.' DELIMITED BY SIZE, INTO MESSAGEO
        Cobol.string(f290_MESSAGEO, null, CS, Cobol.StringPart.size("Account ", CS), Cobol.StringPart.size(f351_PARMS_SUBPGM_ACCNO), Cobol.StringPart.size(" was successfully deleted.", CS));
        return 20;
    }

    /** DAD999. */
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
            // EXEC CICS SEND MAP('BNK1DA') MAPSET('BNK1DAM') FROM(BNK1DAO) ERASE RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
            java.util.Map<String, String> values29 = new java.util.LinkedHashMap<>();
            CicsTask.MapSubfields sub30 = new CicsTask.MapSubfields();
            values29.put("COMPANY", Cobol.text(f157_COMPANYO, CS));
            DetCics.subfields(sub30, "COMPANY", f23_COMPANYL, f26_COMPANYA, f152_COMPANYC, f154_COMPANYH, CS);
            values29.put("ACCNO", Cobol.text(f164_ACCNOO, CS));
            DetCics.subfields(sub30, "ACCNO", f29_ACCNOL, f32_ACCNOA, f159_ACCNOC, f161_ACCNOH, CS);
            values29.put("CUSTNO", Cobol.text(f171_CUSTNOO, CS));
            DetCics.subfields(sub30, "CUSTNO", f35_CUSTNOL, f38_CUSTNOA, f166_CUSTNOC, f168_CUSTNOH, CS);
            values29.put("SORTC", Cobol.text(f178_SORTCO, CS));
            DetCics.subfields(sub30, "SORTC", f41_SORTCL, f44_SORTCA, f173_SORTCC, f175_SORTCH, CS);
            values29.put("ACCNO2", Cobol.text(f185_ACCNO2O, CS));
            DetCics.subfields(sub30, "ACCNO2", f47_ACCNO2L, f50_ACCNO2A, f180_ACCNO2C, f182_ACCNO2H, CS);
            values29.put("ACTYPE", Cobol.text(f192_ACTYPEO, CS));
            DetCics.subfields(sub30, "ACTYPE", f53_ACTYPEL, f56_ACTYPEA, f187_ACTYPEC, f189_ACTYPEH, CS);
            values29.put("INTRT", Cobol.text(f199_INTRTO, CS));
            DetCics.subfields(sub30, "INTRT", f59_INTRTL, f62_INTRTA, f194_INTRTC, f196_INTRTH, CS);
            values29.put("OPENDD", Cobol.text(f206_OPENDDO, CS));
            DetCics.subfields(sub30, "OPENDD", f65_OPENDDL, f68_OPENDDA, f201_OPENDDC, f203_OPENDDH, CS);
            values29.put("OPENMM", Cobol.text(f213_OPENMMO, CS));
            DetCics.subfields(sub30, "OPENMM", f71_OPENMML, f74_OPENMMA, f208_OPENMMC, f210_OPENMMH, CS);
            values29.put("OPENYY", Cobol.text(f220_OPENYYO, CS));
            DetCics.subfields(sub30, "OPENYY", f77_OPENYYL, f80_OPENYYA, f215_OPENYYC, f217_OPENYYH, CS);
            values29.put("OVERDR", Cobol.text(f227_OVERDRO, CS));
            DetCics.subfields(sub30, "OVERDR", f83_OVERDRL, f86_OVERDRA, f222_OVERDRC, f224_OVERDRH, CS);
            values29.put("LSTMTDD", Cobol.text(f234_LSTMTDDO, CS));
            DetCics.subfields(sub30, "LSTMTDD", f89_LSTMTDDL, f92_LSTMTDDA, f229_LSTMTDDC, f231_LSTMTDDH, CS);
            values29.put("LSTMTMM", Cobol.text(f241_LSTMTMMO, CS));
            DetCics.subfields(sub30, "LSTMTMM", f95_LSTMTMML, f98_LSTMTMMA, f236_LSTMTMMC, f238_LSTMTMMH, CS);
            values29.put("LSTMTYY", Cobol.text(f248_LSTMTYYO, CS));
            DetCics.subfields(sub30, "LSTMTYY", f101_LSTMTYYL, f104_LSTMTYYA, f243_LSTMTYYC, f245_LSTMTYYH, CS);
            values29.put("NSTMTDD", Cobol.text(f255_NSTMTDDO, CS));
            DetCics.subfields(sub30, "NSTMTDD", f107_NSTMTDDL, f110_NSTMTDDA, f250_NSTMTDDC, f252_NSTMTDDH, CS);
            values29.put("NSTMTMM", Cobol.text(f262_NSTMTMMO, CS));
            DetCics.subfields(sub30, "NSTMTMM", f113_NSTMTMML, f116_NSTMTMMA, f257_NSTMTMMC, f259_NSTMTMMH, CS);
            values29.put("NSTMTYY", Cobol.text(f269_NSTMTYYO, CS));
            DetCics.subfields(sub30, "NSTMTYY", f119_NSTMTYYL, f122_NSTMTYYA, f264_NSTMTYYC, f266_NSTMTYYH, CS);
            values29.put("AVBAL", Cobol.text(f276_AVBALO, CS));
            DetCics.subfields(sub30, "AVBAL", f125_AVBALL, f128_AVBALA, f271_AVBALC, f273_AVBALH, CS);
            values29.put("ACTBAL", Cobol.text(f283_ACTBALO, CS));
            DetCics.subfields(sub30, "ACTBAL", f131_ACTBALL, f134_ACTBALA, f278_ACTBALC, f280_ACTBALH, CS);
            values29.put("MESSAGE", Cobol.text(f290_MESSAGEO, CS));
            DetCics.subfields(sub30, "MESSAGE", f137_MESSAGEL, f140_MESSAGEA, f285_MESSAGEC, f287_MESSAGEH, CS);
            values29.put("DUMMY", Cobol.text(f297_DUMMYO, CS));
            DetCics.subfields(sub30, "DUMMY", f143_DUMMYL, f146_DUMMYA, f292_DUMMYC, f294_DUMMYH, CS);
            Bnk1daScreen screen31 = Bnk1daScreen.fromValues(values29);
            int[] planned32 = task.planned("SEND-MAP", "BNK1DA");
            if (planned32[0] == 0) task.sendMap("BNK1DA", "BNK1DAM", screen31, sub30, "ERASE");
            Cobol.store(f501_EIBRESP, BigDecimal.valueOf(planned32[0]), false, CS);
            Cobol.store(f502_EIBRESP2, BigDecimal.valueOf(planned32[1]), false, CS);
            f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(planned32[0]), 8, true, false, CS);
            f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(planned32[1]), 8, true, false, CS);
            // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
            if (!(f2_WS_CICS_RESP == 0L)) {
                // INITIALIZE ABNDINFO-REC
                Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 12, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 20, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 24, 10, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 34, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 42, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 46, 8, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 81, 600, false), CS);
                // MOVE EIBRESP TO ABND-RESPCODE
                Cobol.move(f501_EIBRESP, f451_ABND_RESPCODE, CS);
                // MOVE EIBRESP2 TO ABND-RESP2CODE
                Cobol.move(f502_EIBRESP2, f452_ABND_RESP2CODE, CS);
                // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
                DetCics.putText(f445_ABND_APPLID, task.assignApplid(), CS);
                // MOVE EIBTASKN TO ABND-TASKNO-KEY
                Cobol.move(f476_EIBTASKN, f444_ABND_TASKNO_KEY, CS);
                // MOVE EIBTRNID TO ABND-TRANID
                Cobol.move(f475_EIBTRNID, f446_ABND_TRANID, CS);
                // PERFORM POPULATE-TIME-DATE
                perform(30, 32);
                // MOVE WS-ORIG-DATE TO ABND-DATE
                Cobol.move(f421_WS_ORIG_DATE, f447_ABND_DATE, CS);
                // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
                Cobol.string(f448_ABND_TIME, null, CS, Cobol.StringPart.size(f437_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f438_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f438_WS_TIME_NOW_GRP_MM));
                // MOVE WS-U-TIME TO ABND-UTIME-KEY
                Cobol.move(f420_WS_U_TIME, f443_ABND_UTIME_KEY, CS);
                // MOVE 'HBNK' TO ABND-CODE
                Cobol.move("HBNK", f449_ABND_CODE, CS);
                // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
                DetCics.putText(f450_ABND_PROGRAM, "BNK1DAC ", CS);
                // MOVE ZEROS TO ABND-SQLCODE
                Cobol.moveFigurative(Figurative.ZEROS, f453_ABND_SQLCODE, CS);
                // STRING 'SM010 - SEND MAP ERASE FAIL.' DELIMITED BY SIZE, 'EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY SIZE, A
                Cobol.string(f454_ABND_FREEFORM, null, CS, Cobol.StringPart.size("SM010 - SEND MAP ERASE FAIL.", CS), Cobol.StringPart.size("EIBRESP=", CS), Cobol.StringPart.size(f451_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f452_ABND_RESP2CODE));
                // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
                Storage cw35 = Cobol.commarea(f441_ABNDINFO_REC, 681);
                AbndprocDfhcommarea ca34 = out_AbndprocDfhcommarea(Cobol.commarea(f441_ABNDINFO_REC, 681), 0);
                String lr33 = task.link(f440_WS_ABEND_PGM.strip(), ca34, 681, cw35.bytes);
                if ("NORMAL".equals(lr33)) {
                    if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca34, cw35, 0); }
                    Cobol.commareaBack(cw35, f441_ABNDINFO_REC);
                }
                String exit36 = task.abendExit();
                if (exit36 != null) return GOTO | paragraph(exit36);
                if (task.ended()) throw abended();
                Cobol.store(f501_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr33)), false, CS);
                Cobol.store(f502_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
                if (DetCics.resp(lr33) != 0) {
                    int to = condition(DetCics.condition(DetCics.resp(lr33)));
                    if (to >= 0) return GOTO | to;
                }
                // INITIALIZE WS-FAIL-INFO
                pack_f4_WS_FAIL_INFO();
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 9, 70, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 85, 10, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 102, 10, 0, false, false, false), CS);
                unpack_f4_WS_FAIL_INFO();
                // MOVE 'BNK1DAC - SM010 - SEND MAP ERASE FAIL ' TO WS-CICS-FAIL-MSG
                f6_WS_CICS_FAIL_MSG = "BNK1DAC - SM010 - SEND MAP ERASE FAIL                                 ";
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
            // IF MESSAGEO IS NOT EQUAL SPACES AND MESSAGEO IS NOT EQUAL LOW-VALUES
            if ((!(Cobol.compareFigurative(f290_MESSAGEO, Figurative.SPACES, CS) == 0) && !(Cobol.compareFigurative(f290_MESSAGEO, Figurative.LOW_VALUES, CS) == 0))) {
                // MOVE 'Account lookup successful.' TO MESSAGEO
                Cobol.move("Account lookup successful.", f290_MESSAGEO, CS);
            }
            // EXEC CICS SEND MAP('BNK1DA') MAPSET('BNK1DAM') FROM(BNK1DAO) DATAONLY RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
            java.util.Map<String, String> values37 = new java.util.LinkedHashMap<>();
            CicsTask.MapSubfields sub38 = new CicsTask.MapSubfields();
            values37.put("COMPANY", Cobol.text(f157_COMPANYO, CS));
            DetCics.subfields(sub38, "COMPANY", f23_COMPANYL, f26_COMPANYA, f152_COMPANYC, f154_COMPANYH, CS);
            values37.put("ACCNO", Cobol.text(f164_ACCNOO, CS));
            DetCics.subfields(sub38, "ACCNO", f29_ACCNOL, f32_ACCNOA, f159_ACCNOC, f161_ACCNOH, CS);
            values37.put("CUSTNO", Cobol.text(f171_CUSTNOO, CS));
            DetCics.subfields(sub38, "CUSTNO", f35_CUSTNOL, f38_CUSTNOA, f166_CUSTNOC, f168_CUSTNOH, CS);
            values37.put("SORTC", Cobol.text(f178_SORTCO, CS));
            DetCics.subfields(sub38, "SORTC", f41_SORTCL, f44_SORTCA, f173_SORTCC, f175_SORTCH, CS);
            values37.put("ACCNO2", Cobol.text(f185_ACCNO2O, CS));
            DetCics.subfields(sub38, "ACCNO2", f47_ACCNO2L, f50_ACCNO2A, f180_ACCNO2C, f182_ACCNO2H, CS);
            values37.put("ACTYPE", Cobol.text(f192_ACTYPEO, CS));
            DetCics.subfields(sub38, "ACTYPE", f53_ACTYPEL, f56_ACTYPEA, f187_ACTYPEC, f189_ACTYPEH, CS);
            values37.put("INTRT", Cobol.text(f199_INTRTO, CS));
            DetCics.subfields(sub38, "INTRT", f59_INTRTL, f62_INTRTA, f194_INTRTC, f196_INTRTH, CS);
            values37.put("OPENDD", Cobol.text(f206_OPENDDO, CS));
            DetCics.subfields(sub38, "OPENDD", f65_OPENDDL, f68_OPENDDA, f201_OPENDDC, f203_OPENDDH, CS);
            values37.put("OPENMM", Cobol.text(f213_OPENMMO, CS));
            DetCics.subfields(sub38, "OPENMM", f71_OPENMML, f74_OPENMMA, f208_OPENMMC, f210_OPENMMH, CS);
            values37.put("OPENYY", Cobol.text(f220_OPENYYO, CS));
            DetCics.subfields(sub38, "OPENYY", f77_OPENYYL, f80_OPENYYA, f215_OPENYYC, f217_OPENYYH, CS);
            values37.put("OVERDR", Cobol.text(f227_OVERDRO, CS));
            DetCics.subfields(sub38, "OVERDR", f83_OVERDRL, f86_OVERDRA, f222_OVERDRC, f224_OVERDRH, CS);
            values37.put("LSTMTDD", Cobol.text(f234_LSTMTDDO, CS));
            DetCics.subfields(sub38, "LSTMTDD", f89_LSTMTDDL, f92_LSTMTDDA, f229_LSTMTDDC, f231_LSTMTDDH, CS);
            values37.put("LSTMTMM", Cobol.text(f241_LSTMTMMO, CS));
            DetCics.subfields(sub38, "LSTMTMM", f95_LSTMTMML, f98_LSTMTMMA, f236_LSTMTMMC, f238_LSTMTMMH, CS);
            values37.put("LSTMTYY", Cobol.text(f248_LSTMTYYO, CS));
            DetCics.subfields(sub38, "LSTMTYY", f101_LSTMTYYL, f104_LSTMTYYA, f243_LSTMTYYC, f245_LSTMTYYH, CS);
            values37.put("NSTMTDD", Cobol.text(f255_NSTMTDDO, CS));
            DetCics.subfields(sub38, "NSTMTDD", f107_NSTMTDDL, f110_NSTMTDDA, f250_NSTMTDDC, f252_NSTMTDDH, CS);
            values37.put("NSTMTMM", Cobol.text(f262_NSTMTMMO, CS));
            DetCics.subfields(sub38, "NSTMTMM", f113_NSTMTMML, f116_NSTMTMMA, f257_NSTMTMMC, f259_NSTMTMMH, CS);
            values37.put("NSTMTYY", Cobol.text(f269_NSTMTYYO, CS));
            DetCics.subfields(sub38, "NSTMTYY", f119_NSTMTYYL, f122_NSTMTYYA, f264_NSTMTYYC, f266_NSTMTYYH, CS);
            values37.put("AVBAL", Cobol.text(f276_AVBALO, CS));
            DetCics.subfields(sub38, "AVBAL", f125_AVBALL, f128_AVBALA, f271_AVBALC, f273_AVBALH, CS);
            values37.put("ACTBAL", Cobol.text(f283_ACTBALO, CS));
            DetCics.subfields(sub38, "ACTBAL", f131_ACTBALL, f134_ACTBALA, f278_ACTBALC, f280_ACTBALH, CS);
            values37.put("MESSAGE", Cobol.text(f290_MESSAGEO, CS));
            DetCics.subfields(sub38, "MESSAGE", f137_MESSAGEL, f140_MESSAGEA, f285_MESSAGEC, f287_MESSAGEH, CS);
            values37.put("DUMMY", Cobol.text(f297_DUMMYO, CS));
            DetCics.subfields(sub38, "DUMMY", f143_DUMMYL, f146_DUMMYA, f292_DUMMYC, f294_DUMMYH, CS);
            Bnk1daScreen screen39 = Bnk1daScreen.fromValues(values37);
            int[] planned40 = task.planned("SEND-MAP", "BNK1DA");
            if (planned40[0] == 0) task.sendMap("BNK1DA", "BNK1DAM", screen39, sub38, "DATAONLY");
            Cobol.store(f501_EIBRESP, BigDecimal.valueOf(planned40[0]), false, CS);
            Cobol.store(f502_EIBRESP2, BigDecimal.valueOf(planned40[1]), false, CS);
            f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(planned40[0]), 8, true, false, CS);
            f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(planned40[1]), 8, true, false, CS);
            // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
            if (!(f2_WS_CICS_RESP == 0L)) {
                // INITIALIZE ABNDINFO-REC
                Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 12, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 20, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 24, 10, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 34, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 42, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 46, 8, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 81, 600, false), CS);
                // MOVE EIBRESP TO ABND-RESPCODE
                Cobol.move(f501_EIBRESP, f451_ABND_RESPCODE, CS);
                // MOVE EIBRESP2 TO ABND-RESP2CODE
                Cobol.move(f502_EIBRESP2, f452_ABND_RESP2CODE, CS);
                // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
                DetCics.putText(f445_ABND_APPLID, task.assignApplid(), CS);
                // MOVE EIBTASKN TO ABND-TASKNO-KEY
                Cobol.move(f476_EIBTASKN, f444_ABND_TASKNO_KEY, CS);
                // MOVE EIBTRNID TO ABND-TRANID
                Cobol.move(f475_EIBTRNID, f446_ABND_TRANID, CS);
                // PERFORM POPULATE-TIME-DATE
                perform(30, 32);
                // MOVE WS-ORIG-DATE TO ABND-DATE
                Cobol.move(f421_WS_ORIG_DATE, f447_ABND_DATE, CS);
                // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
                Cobol.string(f448_ABND_TIME, null, CS, Cobol.StringPart.size(f437_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f438_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f438_WS_TIME_NOW_GRP_MM));
                // MOVE WS-U-TIME TO ABND-UTIME-KEY
                Cobol.move(f420_WS_U_TIME, f443_ABND_UTIME_KEY, CS);
                // MOVE 'HBNK' TO ABND-CODE
                Cobol.move("HBNK", f449_ABND_CODE, CS);
                // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
                DetCics.putText(f450_ABND_PROGRAM, "BNK1DAC ", CS);
                // MOVE ZEROS TO ABND-SQLCODE
                Cobol.moveFigurative(Figurative.ZEROS, f453_ABND_SQLCODE, CS);
                // STRING 'SM010 - SEND MAP DATAONLY FAIL.' DELIMITED BY SIZE, 'EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY SIZE
                Cobol.string(f454_ABND_FREEFORM, null, CS, Cobol.StringPart.size("SM010 - SEND MAP DATAONLY FAIL.", CS), Cobol.StringPart.size("EIBRESP=", CS), Cobol.StringPart.size(f451_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f452_ABND_RESP2CODE));
                // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
                Storage cw43 = Cobol.commarea(f441_ABNDINFO_REC, 681);
                AbndprocDfhcommarea ca42 = out_AbndprocDfhcommarea(Cobol.commarea(f441_ABNDINFO_REC, 681), 0);
                String lr41 = task.link(f440_WS_ABEND_PGM.strip(), ca42, 681, cw43.bytes);
                if ("NORMAL".equals(lr41)) {
                    if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca42, cw43, 0); }
                    Cobol.commareaBack(cw43, f441_ABNDINFO_REC);
                }
                String exit44 = task.abendExit();
                if (exit44 != null) return GOTO | paragraph(exit44);
                if (task.ended()) throw abended();
                Cobol.store(f501_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr41)), false, CS);
                Cobol.store(f502_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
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
                // MOVE 'BNK1DAC - SM010 - SEND MAP DATAONLY FAIL ' TO WS-CICS-FAIL-MSG
                f6_WS_CICS_FAIL_MSG = "BNK1DAC - SM010 - SEND MAP DATAONLY FAIL                              ";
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
            // EXEC CICS SEND MAP('BNK1DA') MAPSET('BNK1DAM') FROM(BNK1DAO) DATAONLY ALARM RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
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
            Bnk1daScreen screen47 = Bnk1daScreen.fromValues(values45);
            int[] planned48 = task.planned("SEND-MAP", "BNK1DA");
            if (planned48[0] == 0) task.sendMap("BNK1DA", "BNK1DAM", screen47, sub46, "ALARM", "DATAONLY");
            Cobol.store(f501_EIBRESP, BigDecimal.valueOf(planned48[0]), false, CS);
            Cobol.store(f502_EIBRESP2, BigDecimal.valueOf(planned48[1]), false, CS);
            f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(planned48[0]), 8, true, false, CS);
            f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(planned48[1]), 8, true, false, CS);
            // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
            if (!(f2_WS_CICS_RESP == 0L)) {
                // INITIALIZE ABNDINFO-REC
                Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 12, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 20, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 24, 10, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 34, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 42, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 46, 8, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 81, 600, false), CS);
                // MOVE EIBRESP TO ABND-RESPCODE
                Cobol.move(f501_EIBRESP, f451_ABND_RESPCODE, CS);
                // MOVE EIBRESP2 TO ABND-RESP2CODE
                Cobol.move(f502_EIBRESP2, f452_ABND_RESP2CODE, CS);
                // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
                DetCics.putText(f445_ABND_APPLID, task.assignApplid(), CS);
                // MOVE EIBTASKN TO ABND-TASKNO-KEY
                Cobol.move(f476_EIBTASKN, f444_ABND_TASKNO_KEY, CS);
                // MOVE EIBTRNID TO ABND-TRANID
                Cobol.move(f475_EIBTRNID, f446_ABND_TRANID, CS);
                // PERFORM POPULATE-TIME-DATE
                perform(30, 32);
                // MOVE WS-ORIG-DATE TO ABND-DATE
                Cobol.move(f421_WS_ORIG_DATE, f447_ABND_DATE, CS);
                // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
                Cobol.string(f448_ABND_TIME, null, CS, Cobol.StringPart.size(f437_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f438_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f438_WS_TIME_NOW_GRP_MM));
                // MOVE WS-U-TIME TO ABND-UTIME-KEY
                Cobol.move(f420_WS_U_TIME, f443_ABND_UTIME_KEY, CS);
                // MOVE 'HBNK' TO ABND-CODE
                Cobol.move("HBNK", f449_ABND_CODE, CS);
                // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
                DetCics.putText(f450_ABND_PROGRAM, "BNK1DAC ", CS);
                // MOVE ZEROS TO ABND-SQLCODE
                Cobol.moveFigurative(Figurative.ZEROS, f453_ABND_SQLCODE, CS);
                // STRING 'SM010 - SEND MAP DATAONLY ALARM FAIL.' DELIMITED BY SIZE, 'EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED B
                Cobol.string(f454_ABND_FREEFORM, null, CS, Cobol.StringPart.size("SM010 - SEND MAP DATAONLY ALARM FAIL.", CS), Cobol.StringPart.size("EIBRESP=", CS), Cobol.StringPart.size(f451_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f452_ABND_RESP2CODE));
                // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
                Storage cw51 = Cobol.commarea(f441_ABNDINFO_REC, 681);
                AbndprocDfhcommarea ca50 = out_AbndprocDfhcommarea(Cobol.commarea(f441_ABNDINFO_REC, 681), 0);
                String lr49 = task.link(f440_WS_ABEND_PGM.strip(), ca50, 681, cw51.bytes);
                if ("NORMAL".equals(lr49)) {
                    if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca50, cw51, 0); }
                    Cobol.commareaBack(cw51, f441_ABNDINFO_REC);
                }
                String exit52 = task.abendExit();
                if (exit52 != null) return GOTO | paragraph(exit52);
                if (task.ended()) throw abended();
                Cobol.store(f501_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr49)), false, CS);
                Cobol.store(f502_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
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
                // MOVE 'BNK1DAC - SM010 - SEND MAP DATAONLY ALARM FAIL ' TO WS-CICS-FAIL-MSG
                f6_WS_CICS_FAIL_MSG = "BNK1DAC - SM010 - SEND MAP DATAONLY ALARM FAIL                        ";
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
        String text53 = Cobol.text(f18_END_OF_SESSION_MESSAGE, CS);
        int[] planned54 = task.planned("SEND-TEXT", "-");
        if (planned54[0] == 0) task.sendText(text53.substring(0, Math.min(text53.length(), 13)), 13, "ERASE", "FREEKB");
        Cobol.store(f501_EIBRESP, BigDecimal.valueOf(planned54[0]), false, CS);
        Cobol.store(f502_EIBRESP2, BigDecimal.valueOf(planned54[1]), false, CS);
        f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(planned54[0]), 8, true, false, CS);
        f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(planned54[1]), 8, true, false, CS);
        // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
        if (!(f2_WS_CICS_RESP == 0L)) {
            // INITIALIZE ABNDINFO-REC
            Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 12, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 20, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 24, 10, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 34, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 42, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 46, 8, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f441_ABNDINFO_REC.storage(), f441_ABNDINFO_REC.offset() + 81, 600, false), CS);
            // MOVE EIBRESP TO ABND-RESPCODE
            Cobol.move(f501_EIBRESP, f451_ABND_RESPCODE, CS);
            // MOVE EIBRESP2 TO ABND-RESP2CODE
            Cobol.move(f502_EIBRESP2, f452_ABND_RESP2CODE, CS);
            // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
            DetCics.putText(f445_ABND_APPLID, task.assignApplid(), CS);
            // MOVE EIBTASKN TO ABND-TASKNO-KEY
            Cobol.move(f476_EIBTASKN, f444_ABND_TASKNO_KEY, CS);
            // MOVE EIBTRNID TO ABND-TRANID
            Cobol.move(f475_EIBTRNID, f446_ABND_TRANID, CS);
            // PERFORM POPULATE-TIME-DATE
            perform(30, 32);
            // MOVE WS-ORIG-DATE TO ABND-DATE
            Cobol.move(f421_WS_ORIG_DATE, f447_ABND_DATE, CS);
            // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
            Cobol.string(f448_ABND_TIME, null, CS, Cobol.StringPart.size(f437_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f438_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f438_WS_TIME_NOW_GRP_MM));
            // MOVE WS-U-TIME TO ABND-UTIME-KEY
            Cobol.move(f420_WS_U_TIME, f443_ABND_UTIME_KEY, CS);
            // MOVE 'HBNK' TO ABND-CODE
            Cobol.move("HBNK", f449_ABND_CODE, CS);
            // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
            DetCics.putText(f450_ABND_PROGRAM, "BNK1DAC ", CS);
            // MOVE ZEROS TO ABND-SQLCODE
            Cobol.moveFigurative(Figurative.ZEROS, f453_ABND_SQLCODE, CS);
            // STRING 'STM010 - SEND TEXT FAIL.' DELIMITED BY SIZE, 'EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY SIZE, ABND-
            Cobol.string(f454_ABND_FREEFORM, null, CS, Cobol.StringPart.size("STM010 - SEND TEXT FAIL.", CS), Cobol.StringPart.size("EIBRESP=", CS), Cobol.StringPart.size(f451_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f452_ABND_RESP2CODE));
            // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
            Storage cw57 = Cobol.commarea(f441_ABNDINFO_REC, 681);
            AbndprocDfhcommarea ca56 = out_AbndprocDfhcommarea(Cobol.commarea(f441_ABNDINFO_REC, 681), 0);
            String lr55 = task.link(f440_WS_ABEND_PGM.strip(), ca56, 681, cw57.bytes);
            if ("NORMAL".equals(lr55)) {
                if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca56, cw57, 0); }
                Cobol.commareaBack(cw57, f441_ABNDINFO_REC);
            }
            String exit58 = task.abendExit();
            if (exit58 != null) return GOTO | paragraph(exit58);
            if (task.ended()) throw abended();
            Cobol.store(f501_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr55)), false, CS);
            Cobol.store(f502_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
            if (DetCics.resp(lr55) != 0) {
                int to = condition(DetCics.condition(DetCics.resp(lr55)));
                if (to >= 0) return GOTO | to;
            }
            // INITIALIZE WS-FAIL-INFO
            pack_f4_WS_FAIL_INFO();
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 9, 70, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 85, 10, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 102, 10, 0, false, false, false), CS);
            unpack_f4_WS_FAIL_INFO();
            // MOVE 'BNK1DAC - STM010 - SEND TEXT FAIL' TO WS-CICS-FAIL-MSG
            f6_WS_CICS_FAIL_MSG = "BNK1DAC - STM010 - SEND TEXT FAIL                                     ";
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
        // EXEC CICS ABEND ABCODE('HBNK') NODUMP END-EXEC
        String exit59 = task.abend("HBNK".strip());
        if (exit59 == null) throw abended();
        if (true) return GOTO | paragraph(exit59);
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
        Cobol.store(f420_WS_U_TIME, BigDecimal.valueOf(task.asktime()), false, CS);
        // EXEC CICS FORMATTIME ABSTIME(WS-U-TIME) DDMMYYYY(WS-ORIG-DATE) TIME(WS-TIME-NOW) DATESEP END-EXEC
        Cobol.move(CicsTask.formatDate(Cobol.num(f420_WS_U_TIME, CS).longValue(), "DDMMYYYY", "/"), f421_WS_ORIG_DATE, CS);
        Cobol.move(CicsTask.formatTime(Cobol.num(f420_WS_U_TIME, CS).longValue(), ""), f435_WS_TIME_NOW, CS);
        return 32;
    }

    /** PTD999. */
    private int p32() {
        // EXIT
        return 33;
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
