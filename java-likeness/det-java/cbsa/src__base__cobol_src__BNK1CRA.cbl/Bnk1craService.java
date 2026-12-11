// gitgalaxy-det-port: COBOL BNK1CRA (BNK1CRA.cbl), translated by rule, statement for statement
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
 * BNK1CRA: a deterministic port (gitgalaxy/tools/cobol_to_java/det). Storage is the program's own bytes;
 * each statement is the runtime's (cobolrt) rule for it; untranslated statements throw Hole.
 * Statements: 317, translated 317, holes 0.
 */
@Service
public class Bnk1craService extends DetProgram implements Bnk1craServicePort {

    private static final Charset CS = Cobol.recordCharset(CobolRecords.charset());
    public static final String COBOLRT_VERSION = "0.1.0";
    public static final CobolProfile PROFILE = new CobolProfile(CobolProfile.TruncMode.STD, CobolProfile.NumprocMode.NOPFD, CobolProfile.ArithMode.COMPAT, false, false, false, "IBM037", CobolProfile.ZonedataMode.PFD);
    private static final BigDecimal DM1 = new BigDecimal("-1");
    private static final BigDecimal D8 = new BigDecimal("8");
    private static final BigDecimal D1 = new BigDecimal("1");
    private static final BigDecimal D0 = new BigDecimal("0");
    private static final BigDecimal D2 = new BigDecimal("2");

    private static final byte[] IMAGE_s_WS_CICS_WORK_AREA = Base64.getDecoder().decode(String.join("",
            "AAAAAAAAAAA="));
    private static final byte[] IMAGE_s_WS_FAIL_INFO = Base64.getDecoder().decode(String.join("",
            "Qk5LMUNSQSAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICBSRVNQPTAwMDAwMDAwMDAgUkVTUDI9MDAwMDAwMDAwMCBBQkVORElORyBUQVNLLg=="));
    private static final byte[] IMAGE_s_SWITCHES = Base64.getDecoder().decode(String.join("",
            "WQ=="));
    private static final byte[] IMAGE_s_FLAGS = Base64.getDecoder().decode(String.join("",
            "IA=="));
    private static final byte[] IMAGE_s_ACTION_ALPHA = Base64.getDecoder().decode(String.join("",
            "MA=="));
    private static final byte[] IMAGE_s_END_OF_SESSION_MESSAGE = Base64.getDecoder().decode(String.join("",
            "U2Vzc2lvbiBFbmRlZA=="));
    private static final byte[] IMAGE_s_BNK1CDI = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgAAAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgAAAgICAgICAgICAgICAgIAAAICAgICAgIAAAICAgICAgICAgICAgICAgICAgIAAAICAgICAgICAgICAgAAAgICAgICAgICAgICAgICAgICAgIAAAICAgICAgICAgICAgICAgICAgICAAACAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAAACAgICAgICA="));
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
    private static final byte[] IMAGE_s_WS_AMOUNT_UNSTR = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_WS_AMOUNT_UNSTR_REVERSE = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_WS_STUFF1 = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDAwMDAw"));
    private static final byte[] IMAGE_s_WS_STUFF3 = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDAwMDAw"));
    private static final byte[] IMAGE_s_WS_STUFF5 = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDAwMDAw"));
    private static final byte[] IMAGE_s_WS_COMM_AREA = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgMDAwMDAwMDAwMDAw"));
    private static final byte[] IMAGE_s_WS_CONVERSIONA = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_WS_CONVERSIONB = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_SUBPGM_PARMS = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgIAAAAAAgICAgICA="));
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
            "ICAgICAgICAgMDAwMDAwMDAwMDAwAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA",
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
    private final Storage s_BNK1CDI = new Storage(IMAGE_s_BNK1CDI.length);
    private final Storage s_DFHAID = new Storage(IMAGE_s_DFHAID.length);
    private final Storage s_WS_AMOUNT_AS_FLOAT = new Storage(IMAGE_s_WS_AMOUNT_AS_FLOAT.length);
    private final Storage s_WS_NUM_COUNT_TOTAL = new Storage(IMAGE_s_WS_NUM_COUNT_TOTAL.length);
    private final Storage s_WS_NUM_COUNT_POINT = new Storage(IMAGE_s_WS_NUM_COUNT_POINT.length);
    private final Storage s_WS_NUM_COUNT_SPACE = new Storage(IMAGE_s_WS_NUM_COUNT_SPACE.length);
    private final Storage s_WS_AMOUNT_UNSTR = new Storage(IMAGE_s_WS_AMOUNT_UNSTR.length);
    private final Storage s_WS_AMOUNT_UNSTR_REVERSE = new Storage(IMAGE_s_WS_AMOUNT_UNSTR_REVERSE.length);
    private final Storage s_WS_STUFF1 = new Storage(IMAGE_s_WS_STUFF1.length);
    private final Storage s_WS_STUFF3 = new Storage(IMAGE_s_WS_STUFF3.length);
    private final Storage s_WS_STUFF5 = new Storage(IMAGE_s_WS_STUFF5.length);
    private final Storage s_WS_COMM_AREA = new Storage(IMAGE_s_WS_COMM_AREA.length);
    private final Storage s_WS_CONVERSIONA = new Storage(IMAGE_s_WS_CONVERSIONA.length);
    private final Storage s_WS_CONVERSIONB = new Storage(IMAGE_s_WS_CONVERSIONB.length);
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
    private final Field f21_BNK1CDI = Field.group(s_BNK1CDI, 0, 278);
    private final Field f23_COMPANYL = Field.binary(s_BNK1CDI, 12, 4, 0, true, false);
    private final Field f26_COMPANYA = Field.alphanumeric(s_BNK1CDI, 14, 1, false);
    private final Field f28_COMPANYI = Field.alphanumeric(s_BNK1CDI, 20, 58, false);
    private final Field f29_ACCNOL = Field.binary(s_BNK1CDI, 78, 4, 0, true, false);
    private final Field f32_ACCNOA = Field.alphanumeric(s_BNK1CDI, 80, 1, false);
    private final Field f34_ACCNOI = Field.alphanumeric(s_BNK1CDI, 86, 8, false);
    private final Field f35_SIGNL = Field.binary(s_BNK1CDI, 94, 4, 0, true, false);
    private final Field f38_SIGNA = Field.alphanumeric(s_BNK1CDI, 96, 1, false);
    private final Field f40_SIGNI = Field.alphanumeric(s_BNK1CDI, 102, 1, false);
    private final Field f41_AMTL = Field.binary(s_BNK1CDI, 103, 4, 0, true, false);
    private final Field f44_AMTA = Field.alphanumeric(s_BNK1CDI, 105, 1, false);
    private final Field f46_AMTI = Field.alphanumeric(s_BNK1CDI, 111, 13, false);
    private final Field f47_SORTCL = Field.binary(s_BNK1CDI, 124, 4, 0, true, false);
    private final Field f50_SORTCA = Field.alphanumeric(s_BNK1CDI, 126, 1, false);
    private final Field f52_SORTCI = Field.alphanumeric(s_BNK1CDI, 132, 6, false);
    private final Field f53_AVBALL = Field.binary(s_BNK1CDI, 138, 4, 0, true, false);
    private final Field f56_AVBALA = Field.alphanumeric(s_BNK1CDI, 140, 1, false);
    private final Field f58_AVBALI = Field.alphanumeric(s_BNK1CDI, 146, 14, false);
    private final Field f59_ACTBALL = Field.binary(s_BNK1CDI, 160, 4, 0, true, false);
    private final Field f62_ACTBALA = Field.alphanumeric(s_BNK1CDI, 162, 1, false);
    private final Field f64_ACTBALI = Field.alphanumeric(s_BNK1CDI, 168, 14, false);
    private final Field f65_MESSAGEL = Field.binary(s_BNK1CDI, 182, 4, 0, true, false);
    private final Field f68_MESSAGEA = Field.alphanumeric(s_BNK1CDI, 184, 1, false);
    private final Field f70_MESSAGEI = Field.alphanumeric(s_BNK1CDI, 190, 79, false);
    private final Field f71_DUMMYL = Field.binary(s_BNK1CDI, 269, 4, 0, true, false);
    private final Field f74_DUMMYA = Field.alphanumeric(s_BNK1CDI, 271, 1, false);
    private final Field f76_DUMMYI = Field.alphanumeric(s_BNK1CDI, 277, 1, false);
    private final Field f77_BNK1CDO = Field.group(s_BNK1CDI, 0, 278);
    private final Field f80_COMPANYC = Field.alphanumeric(s_BNK1CDI, 15, 1, false);
    private final Field f82_COMPANYH = Field.alphanumeric(s_BNK1CDI, 17, 1, false);
    private final Field f85_COMPANYO = Field.alphanumeric(s_BNK1CDI, 20, 58, false);
    private final Field f87_ACCNOC = Field.alphanumeric(s_BNK1CDI, 81, 1, false);
    private final Field f89_ACCNOH = Field.alphanumeric(s_BNK1CDI, 83, 1, false);
    private final Field f92_ACCNOO = Field.alphanumeric(s_BNK1CDI, 86, 8, false);
    private final Field f94_SIGNC = Field.alphanumeric(s_BNK1CDI, 97, 1, false);
    private final Field f96_SIGNH = Field.alphanumeric(s_BNK1CDI, 99, 1, false);
    private final Field f99_SIGNO = Field.alphanumeric(s_BNK1CDI, 102, 1, false);
    private final Field f101_AMTC = Field.alphanumeric(s_BNK1CDI, 106, 1, false);
    private final Field f103_AMTH = Field.alphanumeric(s_BNK1CDI, 108, 1, false);
    private final Field f106_AMTO = Field.alphanumeric(s_BNK1CDI, 111, 13, false);
    private final Field f108_SORTCC = Field.alphanumeric(s_BNK1CDI, 127, 1, false);
    private final Field f110_SORTCH = Field.alphanumeric(s_BNK1CDI, 129, 1, false);
    private final Field f113_SORTCO = Field.alphanumeric(s_BNK1CDI, 132, 6, false);
    private final Field f115_AVBALC = Field.alphanumeric(s_BNK1CDI, 141, 1, false);
    private final Field f117_AVBALH = Field.alphanumeric(s_BNK1CDI, 143, 1, false);
    private final Field f120_AVBALO = Field.alphanumeric(s_BNK1CDI, 146, 14, false);
    private final Field f122_ACTBALC = Field.alphanumeric(s_BNK1CDI, 163, 1, false);
    private final Field f124_ACTBALH = Field.alphanumeric(s_BNK1CDI, 165, 1, false);
    private final Field f127_ACTBALO = Field.alphanumeric(s_BNK1CDI, 168, 14, false);
    private final Field f129_MESSAGEC = Field.alphanumeric(s_BNK1CDI, 185, 1, false);
    private final Field f131_MESSAGEH = Field.alphanumeric(s_BNK1CDI, 187, 1, false);
    private final Field f134_MESSAGEO = Field.alphanumeric(s_BNK1CDI, 190, 79, false);
    private final Field f136_DUMMYC = Field.alphanumeric(s_BNK1CDI, 272, 1, false);
    private final Field f138_DUMMYH = Field.alphanumeric(s_BNK1CDI, 274, 1, false);
    private final Field f141_DUMMYO = Field.alphanumeric(s_BNK1CDI, 277, 1, false);
    private final Field f142_DFHAID = Field.group(s_DFHAID, 0, 36);
    private final Field f143_DFHNULL = Field.alphanumeric(s_DFHAID, 0, 1, false);
    private final Field f144_DFHENTER = Field.alphanumeric(s_DFHAID, 1, 1, false);
    private final Field f145_DFHCLEAR = Field.alphanumeric(s_DFHAID, 2, 1, false);
    private final Field f146_DFHCLRP = Field.alphanumeric(s_DFHAID, 3, 1, false);
    private final Field f147_DFHPEN = Field.alphanumeric(s_DFHAID, 4, 1, false);
    private final Field f148_DFHOPID = Field.alphanumeric(s_DFHAID, 5, 1, false);
    private final Field f149_DFHMSRE = Field.alphanumeric(s_DFHAID, 6, 1, false);
    private final Field f150_DFHSTRF = Field.alphanumeric(s_DFHAID, 7, 1, false);
    private final Field f151_DFHTRIG = Field.alphanumeric(s_DFHAID, 8, 1, false);
    private final Field f152_DFHPA1 = Field.alphanumeric(s_DFHAID, 9, 1, false);
    private final Field f153_DFHPA2 = Field.alphanumeric(s_DFHAID, 10, 1, false);
    private final Field f154_DFHPA3 = Field.alphanumeric(s_DFHAID, 11, 1, false);
    private final Field f155_DFHPF1 = Field.alphanumeric(s_DFHAID, 12, 1, false);
    private final Field f156_DFHPF2 = Field.alphanumeric(s_DFHAID, 13, 1, false);
    private final Field f157_DFHPF3 = Field.alphanumeric(s_DFHAID, 14, 1, false);
    private final Field f158_DFHPF4 = Field.alphanumeric(s_DFHAID, 15, 1, false);
    private final Field f159_DFHPF5 = Field.alphanumeric(s_DFHAID, 16, 1, false);
    private final Field f160_DFHPF6 = Field.alphanumeric(s_DFHAID, 17, 1, false);
    private final Field f161_DFHPF7 = Field.alphanumeric(s_DFHAID, 18, 1, false);
    private final Field f162_DFHPF8 = Field.alphanumeric(s_DFHAID, 19, 1, false);
    private final Field f163_DFHPF9 = Field.alphanumeric(s_DFHAID, 20, 1, false);
    private final Field f164_DFHPF10 = Field.alphanumeric(s_DFHAID, 21, 1, false);
    private final Field f165_DFHPF11 = Field.alphanumeric(s_DFHAID, 22, 1, false);
    private final Field f166_DFHPF12 = Field.alphanumeric(s_DFHAID, 23, 1, false);
    private final Field f167_DFHPF13 = Field.alphanumeric(s_DFHAID, 24, 1, false);
    private final Field f168_DFHPF14 = Field.alphanumeric(s_DFHAID, 25, 1, false);
    private final Field f169_DFHPF15 = Field.alphanumeric(s_DFHAID, 26, 1, false);
    private final Field f170_DFHPF16 = Field.alphanumeric(s_DFHAID, 27, 1, false);
    private final Field f171_DFHPF17 = Field.alphanumeric(s_DFHAID, 28, 1, false);
    private final Field f172_DFHPF18 = Field.alphanumeric(s_DFHAID, 29, 1, false);
    private final Field f173_DFHPF19 = Field.alphanumeric(s_DFHAID, 30, 1, false);
    private final Field f174_DFHPF20 = Field.alphanumeric(s_DFHAID, 31, 1, false);
    private final Field f175_DFHPF21 = Field.alphanumeric(s_DFHAID, 32, 1, false);
    private final Field f176_DFHPF22 = Field.alphanumeric(s_DFHAID, 33, 1, false);
    private final Field f177_DFHPF23 = Field.alphanumeric(s_DFHAID, 34, 1, false);
    private final Field f178_DFHPF24 = Field.alphanumeric(s_DFHAID, 35, 1, false);
    private final Field f180_WS_AMOUNT_AS_FLOAT = Field.hfp(s_WS_AMOUNT_AS_FLOAT, 0, true);
    private final Field f181_WS_NUM_COUNT_TOTAL = Field.binary(s_WS_NUM_COUNT_TOTAL, 0, 8, 0, true, false);
    private final Field f182_WS_NUM_COUNT_POINT = Field.binary(s_WS_NUM_COUNT_POINT, 0, 8, 0, true, false);
    private final Field f183_WS_NUM_COUNT_SPACE = Field.binary(s_WS_NUM_COUNT_SPACE, 0, 8, 0, true, false);
    private final Field f184_WS_AMOUNT_UNSTR = Field.alphanumeric(s_WS_AMOUNT_UNSTR, 0, 13, false);
    private final Field f186_WS_AMOUNT_UNSTR_REVERSE = Field.alphanumeric(s_WS_AMOUNT_UNSTR_REVERSE, 0, 13, false);
    private final Field f199_WS_COMM_AREA = Field.group(s_WS_COMM_AREA, 0, 21);
    private final Field f219_SUBPGM_PARMS = Field.group(s_SUBPGM_PARMS, 0, 92);
    private final Field f220_SUBPGM_ACCNO = Field.alphanumeric(s_SUBPGM_PARMS, 0, 8, false);
    private final Field f221_SUBPGM_AMT = Field.zoned(s_SUBPGM_PARMS, 8, 12, 2, true, false, false);
    private final Field f222_SUBPGM_SORTC = Field.zoned(s_SUBPGM_PARMS, 20, 6, 0, false, false, false);
    private final Field f223_SUBPGM_AV_BAL = Field.zoned(s_SUBPGM_PARMS, 26, 12, 2, true, false, false);
    private final Field f224_SUBPGM_ACT_BAL = Field.zoned(s_SUBPGM_PARMS, 38, 12, 2, true, false, false);
    private final Field f226_SUBPGM_APPLID = Field.alphanumeric(s_SUBPGM_PARMS, 50, 8, false);
    private final Field f227_SUBPGM_USERID = Field.alphanumeric(s_SUBPGM_PARMS, 58, 8, false);
    private final Field f228_SUBPGM_FACILITY_NAME = Field.alphanumeric(s_SUBPGM_PARMS, 66, 8, false);
    private final Field f229_SUBPGM_NETWRK_ID = Field.alphanumeric(s_SUBPGM_PARMS, 74, 8, false);
    private final Field f230_SUBPGM_FACILTYPE = Field.binary(s_SUBPGM_PARMS, 82, 8, 0, true, false);
    private final Field f232_SUBPGM_SUCCESS = Field.alphanumeric(s_SUBPGM_PARMS, 90, 1, false);
    private final Field f233_SUBPGM_FAIL_CODE = Field.alphanumeric(s_SUBPGM_PARMS, 91, 1, false);
    private final Field f235_AVAILABLE_BALANCE_DISPLAY = Field.numericEdited(s_AVAILABLE_BALANCE_DISPLAY, 0, 14, "+9999999999.99", false);
    private final Field f236_ACTUAL_BALANCE_DISPLAY = Field.numericEdited(s_ACTUAL_BALANCE_DISPLAY, 0, 14, "+9999999999.99", false);
    private final Field f237_WS_U_TIME = Field.packed(s_WS_U_TIME, 0, 15, 0, true);
    private final Field f238_WS_ORIG_DATE = Field.alphanumeric(s_WS_ORIG_DATE, 0, 10, false);
    private final Field f252_WS_TIME_NOW = Field.zoned(s_WS_TIME_DATA, 0, 6, 0, false, false, false);
    private final Field f254_WS_TIME_NOW_GRP_HH = Field.zoned(s_WS_TIME_DATA, 0, 2, 0, false, false, false);
    private final Field f255_WS_TIME_NOW_GRP_MM = Field.zoned(s_WS_TIME_DATA, 2, 2, 0, false, false, false);
    private final Field f258_ABNDINFO_REC = Field.group(s_ABNDINFO_REC, 0, 681);
    private final Field f260_ABND_UTIME_KEY = Field.packed(s_ABNDINFO_REC, 0, 15, 0, true);
    private final Field f261_ABND_TASKNO_KEY = Field.zoned(s_ABNDINFO_REC, 8, 4, 0, false, false, false);
    private final Field f262_ABND_APPLID = Field.alphanumeric(s_ABNDINFO_REC, 12, 8, false);
    private final Field f263_ABND_TRANID = Field.alphanumeric(s_ABNDINFO_REC, 20, 4, false);
    private final Field f264_ABND_DATE = Field.alphanumeric(s_ABNDINFO_REC, 24, 10, false);
    private final Field f265_ABND_TIME = Field.alphanumeric(s_ABNDINFO_REC, 34, 8, false);
    private final Field f266_ABND_CODE = Field.alphanumeric(s_ABNDINFO_REC, 42, 4, false);
    private final Field f267_ABND_PROGRAM = Field.alphanumeric(s_ABNDINFO_REC, 46, 8, false);
    private final Field f268_ABND_RESPCODE = Field.zoned(s_ABNDINFO_REC, 54, 8, 0, true, true, true);
    private final Field f269_ABND_RESP2CODE = Field.zoned(s_ABNDINFO_REC, 63, 8, 0, true, true, true);
    private final Field f270_ABND_SQLCODE = Field.zoned(s_ABNDINFO_REC, 72, 8, 0, true, true, true);
    private final Field f271_ABND_FREEFORM = Field.alphanumeric(s_ABNDINFO_REC, 81, 600, false);
    private final Field f273_COMM_ACCNO = Field.alphanumeric(s_DFHCOMMAREA, 0, 8, false);
    private final Field f274_COMM_SIGN = Field.alphanumeric(s_DFHCOMMAREA, 8, 1, false);
    private final Field f275_COMM_AMT = Field.zoned(s_DFHCOMMAREA, 9, 12, 0, false, false, false);
    private final Field f277_EIBTIME = Field.packed(s_DFHEIBLK, 0, 7, 0, true);
    private final Field f278_EIBDATE = Field.packed(s_DFHEIBLK, 4, 7, 0, true);
    private final Field f279_EIBTRNID = Field.alphanumeric(s_DFHEIBLK, 8, 4, false);
    private final Field f280_EIBTASKN = Field.packed(s_DFHEIBLK, 12, 7, 0, true);
    private final Field f281_EIBTRMID = Field.alphanumeric(s_DFHEIBLK, 16, 4, false);
    private final Field f284_EIBCALEN = Field.binary(s_DFHEIBLK, 24, 4, 0, true, false);
    private final Field f285_EIBAID = Field.alphanumeric(s_DFHEIBLK, 26, 1, false);
    private final Field f305_EIBRESP = Field.binary(s_DFHEIBLK, 76, 8, 0, true, false);
    private final Field f306_EIBRESP2 = Field.binary(s_DFHEIBLK, 80, 8, 0, true, false);
    private final Field f308_GG_RETURN_CODE = Field.binary(s_GG_RETURN_CODE, 0, 4, 0, true, false);
    private long f2_WS_CICS_RESP;  // WS-CICS-RESP PIC S9(8) BINARY
    private long f3_WS_CICS_RESP2;  // WS-CICS-RESP2 PIC S9(8) BINARY
    private String f6_WS_CICS_FAIL_MSG;  // WS-CICS-FAIL-MSG PIC X(70)
    private String f13_VALID_DATA_SW;  // VALID-DATA-SW PIC X
    private String f15_SEND_FLAG;  // SEND-FLAG PIC X
    private BigDecimal f17_ACTION_NUM;  // ACTION-NUM PIC 9 DISPLAY
    private long f19_RESPONSE_CODE;  // RESPONSE-CODE PIC S9(8) BINARY
    private String f20_COMMUNICATION_AREA;  // COMMUNICATION-AREA PIC X
    private BigDecimal f179_AMTI9;  // AMTI9 PIC 9(12) DISPLAY
    private long f185_WS_AMOUNT_UNSTR_L;  // WS-AMOUNT-UNSTR-L PIC S9(8) BINARY
    private String f200_WS_COMM_ACCNO;  // WS-COMM-ACCNO PIC X(8)
    private String f201_WS_COMM_SIGN;  // WS-COMM-SIGN PIC X
    private BigDecimal f202_WS_COMM_AMT;  // WS-COMM-AMT PIC 9(12) DISPLAY
    private BigDecimal f215_WS_CONVERTED_VAL1;  // WS-CONVERTED-VAL1 PIC S9(10)V99 DISPLAY
    private BigDecimal f216_WS_CONVERTED_VAL2;  // WS-CONVERTED-VAL2 PIC S9(10)V99 DISPLAY
    private BigDecimal f217_WS_CONVERTED_VAL3;  // WS-CONVERTED-VAL3 PIC S9(10)V99 DISPLAY
    private BigDecimal f218_WS_CONVERTED_VAL4;  // WS-CONVERTED-VAL4 PIC S9(10)V99 DISPLAY
    private String f234_COMPANY_NAME_FULL;  // COMPANY-NAME-FULL PIC X(32)
    private String f246_WS_ORIG_DATE_DD_X;  // WS-ORIG-DATE-DD-X PIC XX
    private String f248_WS_ORIG_DATE_MM_X;  // WS-ORIG-DATE-MM-X PIC XX
    private String f250_WS_ORIG_DATE_YYYY_X;  // WS-ORIG-DATE-YYYY-X PIC X(4)
    private String f257_WS_ABEND_PGM;  // WS-ABEND-PGM PIC X(8)
    /** WS-COMM-AREA's bytes, its typed fields written into them first. */
    private Field pack_f199_WS_COMM_AREA() {
        Cobol.putText(Field.alphanumeric(s_WS_COMM_AREA, 0, 8, false), f200_WS_COMM_ACCNO, CS);
        Cobol.putText(Field.alphanumeric(s_WS_COMM_AREA, 8, 1, false), f201_WS_COMM_SIGN, CS);
        Cobol.store(Field.zoned(s_WS_COMM_AREA, 9, 12, 0, false, false, false), f202_WS_COMM_AMT, false, CS);
        return f199_WS_COMM_AREA;
    }

    /** WS-COMM-AREA's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_f199_WS_COMM_AREA() {
        f200_WS_COMM_ACCNO = Cobol.text(Field.alphanumeric(s_WS_COMM_AREA, 0, 8, false), CS);
        f201_WS_COMM_SIGN = Cobol.text(Field.alphanumeric(s_WS_COMM_AREA, 8, 1, false), CS);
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
            java.util.Map.entry("UCD999", 14),
            java.util.Map.entry("UCD010", 13),
            java.util.Map.entry("UPD-CRED-DATA", 12),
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

    private void in_Bnk1craWsCommArea(Bnk1craWsCommArea d, Storage s, int base) {
        if (d == null) {
            return;
        }
        Cobol.move(d.getWsCommAccno() == null ? "" : d.getWsCommAccno(), Field.alphanumeric(s, base + 0, 8, false), CS);
        Cobol.move(d.getWsCommSign() == null ? "" : d.getWsCommSign(), Field.alphanumeric(s, base + 8, 1, false), CS);
        Cobol.move(d.getWsCommAmt() == null ? BigDecimal.ZERO : new BigDecimal(d.getWsCommAmt().toString()), Field.zoned(s, base + 9, 12, 0, false, false, false), CS);
    }

    private void fill_Bnk1craWsCommArea(Bnk1craWsCommArea d, Storage s, int base) {
        d.setWsCommAccno(Cobol.text(Field.alphanumeric(s, base + 0, 8, false), CS));
        d.setWsCommSign(Cobol.text(Field.alphanumeric(s, base + 8, 1, false), CS));
        d.setWsCommAmt(Cobol.num(Field.zoned(s, base + 9, 12, 0, false, false, false), CS).longValue());
    }

    private Bnk1craWsCommArea out_Bnk1craWsCommArea(Storage s, int base) {
        Bnk1craWsCommArea d = new Bnk1craWsCommArea();
        fill_Bnk1craWsCommArea(d, s, base);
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

    private void in_DbcrfunDfhcommarea(DbcrfunDfhcommarea d, Storage s, int base) {
        if (d == null) {
            return;
        }
        Cobol.move(d.getSubpgmAccno() == null ? "" : d.getSubpgmAccno(), Field.alphanumeric(s, base + 0, 8, false), CS);
        Cobol.move(d.getSubpgmAmt() == null ? BigDecimal.ZERO : new BigDecimal(d.getSubpgmAmt().toString()), Field.zoned(s, base + 8, 12, 2, true, false, false), CS);
        Cobol.move(d.getSubpgmSortc() == null ? BigDecimal.ZERO : new BigDecimal(d.getSubpgmSortc().toString()), Field.zoned(s, base + 20, 6, 0, false, false, false), CS);
        Cobol.move(d.getSubpgmAvBal() == null ? BigDecimal.ZERO : new BigDecimal(d.getSubpgmAvBal().toString()), Field.zoned(s, base + 26, 12, 2, true, false, false), CS);
        Cobol.move(d.getSubpgmActBal() == null ? BigDecimal.ZERO : new BigDecimal(d.getSubpgmActBal().toString()), Field.zoned(s, base + 38, 12, 2, true, false, false), CS);
        Cobol.move(d.getSubpgmApplid() == null ? "" : d.getSubpgmApplid(), Field.alphanumeric(s, base + 50, 8, false), CS);
        Cobol.move(d.getSubpgmUserid() == null ? "" : d.getSubpgmUserid(), Field.alphanumeric(s, base + 58, 8, false), CS);
        Cobol.move(d.getSubpgmFacilityName() == null ? "" : d.getSubpgmFacilityName(), Field.alphanumeric(s, base + 66, 8, false), CS);
        Cobol.move(d.getSubpgmNetwrkId() == null ? "" : d.getSubpgmNetwrkId(), Field.alphanumeric(s, base + 74, 8, false), CS);
        Cobol.move(d.getSubpgmFaciltype() == null ? BigDecimal.ZERO : new BigDecimal(d.getSubpgmFaciltype().toString()), Field.binary(s, base + 82, 8, 0, true, false), CS);
        Cobol.move(d.getSubpgmSuccess() == null ? "" : d.getSubpgmSuccess(), Field.alphanumeric(s, base + 90, 1, false), CS);
        Cobol.move(d.getSubpgmFailCode() == null ? "" : d.getSubpgmFailCode(), Field.alphanumeric(s, base + 91, 1, false), CS);
    }

    private void fill_DbcrfunDfhcommarea(DbcrfunDfhcommarea d, Storage s, int base) {
        d.setSubpgmAccno(Cobol.text(Field.alphanumeric(s, base + 0, 8, false), CS));
        d.setSubpgmAmt(Cobol.num(Field.zoned(s, base + 8, 12, 2, true, false, false), CS));
        d.setSubpgmSortc(Cobol.num(Field.zoned(s, base + 20, 6, 0, false, false, false), CS).intValue());
        d.setSubpgmAvBal(Cobol.num(Field.zoned(s, base + 26, 12, 2, true, false, false), CS));
        d.setSubpgmActBal(Cobol.num(Field.zoned(s, base + 38, 12, 2, true, false, false), CS));
        d.setSubpgmApplid(Cobol.text(Field.alphanumeric(s, base + 50, 8, false), CS));
        d.setSubpgmUserid(Cobol.text(Field.alphanumeric(s, base + 58, 8, false), CS));
        d.setSubpgmFacilityName(Cobol.text(Field.alphanumeric(s, base + 66, 8, false), CS));
        d.setSubpgmNetwrkId(Cobol.text(Field.alphanumeric(s, base + 74, 8, false), CS));
        d.setSubpgmFaciltype(Cobol.num(Field.binary(s, base + 82, 8, 0, true, false), CS).intValue());
        d.setSubpgmSuccess(Cobol.text(Field.alphanumeric(s, base + 90, 1, false), CS));
        d.setSubpgmFailCode(Cobol.text(Field.alphanumeric(s, base + 91, 1, false), CS));
    }

    private DbcrfunDfhcommarea out_DbcrfunDfhcommarea(Storage s, int base) {
        DbcrfunDfhcommarea d = new DbcrfunDfhcommarea();
        fill_DbcrfunDfhcommarea(d, s, base);
        return d;
    }


    private final DatasetResolver datasets;
    private final CobolFiles files;
    private final MainframeClock clock;

    public Bnk1craService(DatasetResolver datasets, CobolFiles files, MainframeClock clock) {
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
        System.arraycopy(IMAGE_s_BNK1CDI, 0, s_BNK1CDI.bytes, 0, IMAGE_s_BNK1CDI.length);
        System.arraycopy(IMAGE_s_DFHAID, 0, s_DFHAID.bytes, 0, IMAGE_s_DFHAID.length);
        System.arraycopy(IMAGE_s_WS_AMOUNT_AS_FLOAT, 0, s_WS_AMOUNT_AS_FLOAT.bytes, 0, IMAGE_s_WS_AMOUNT_AS_FLOAT.length);
        System.arraycopy(IMAGE_s_WS_NUM_COUNT_TOTAL, 0, s_WS_NUM_COUNT_TOTAL.bytes, 0, IMAGE_s_WS_NUM_COUNT_TOTAL.length);
        System.arraycopy(IMAGE_s_WS_NUM_COUNT_POINT, 0, s_WS_NUM_COUNT_POINT.bytes, 0, IMAGE_s_WS_NUM_COUNT_POINT.length);
        System.arraycopy(IMAGE_s_WS_NUM_COUNT_SPACE, 0, s_WS_NUM_COUNT_SPACE.bytes, 0, IMAGE_s_WS_NUM_COUNT_SPACE.length);
        System.arraycopy(IMAGE_s_WS_AMOUNT_UNSTR, 0, s_WS_AMOUNT_UNSTR.bytes, 0, IMAGE_s_WS_AMOUNT_UNSTR.length);
        System.arraycopy(IMAGE_s_WS_AMOUNT_UNSTR_REVERSE, 0, s_WS_AMOUNT_UNSTR_REVERSE.bytes, 0, IMAGE_s_WS_AMOUNT_UNSTR_REVERSE.length);
        System.arraycopy(IMAGE_s_WS_STUFF1, 0, s_WS_STUFF1.bytes, 0, IMAGE_s_WS_STUFF1.length);
        System.arraycopy(IMAGE_s_WS_STUFF3, 0, s_WS_STUFF3.bytes, 0, IMAGE_s_WS_STUFF3.length);
        System.arraycopy(IMAGE_s_WS_STUFF5, 0, s_WS_STUFF5.bytes, 0, IMAGE_s_WS_STUFF5.length);
        System.arraycopy(IMAGE_s_WS_COMM_AREA, 0, s_WS_COMM_AREA.bytes, 0, IMAGE_s_WS_COMM_AREA.length);
        System.arraycopy(IMAGE_s_WS_CONVERSIONA, 0, s_WS_CONVERSIONA.bytes, 0, IMAGE_s_WS_CONVERSIONA.length);
        System.arraycopy(IMAGE_s_WS_CONVERSIONB, 0, s_WS_CONVERSIONB.bytes, 0, IMAGE_s_WS_CONVERSIONB.length);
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
        f179_AMTI9 = new BigDecimal("0");
        f185_WS_AMOUNT_UNSTR_L = 0L;
        f200_WS_COMM_ACCNO = "        ";
        f201_WS_COMM_SIGN = " ";
        f202_WS_COMM_AMT = new BigDecimal("0");
        f215_WS_CONVERTED_VAL1 = new BigDecimal("0");
        f216_WS_CONVERTED_VAL2 = new BigDecimal("0");
        f217_WS_CONVERTED_VAL3 = new BigDecimal("0");
        f218_WS_CONVERTED_VAL4 = new BigDecimal("0");
        f234_COMPANY_NAME_FULL = "                                ";
        f246_WS_ORIG_DATE_DD_X = "  ";
        f248_WS_ORIG_DATE_MM_X = "  ";
        f250_WS_ORIG_DATE_YYYY_X = "    ";
        f257_WS_ABEND_PGM = "ABNDPROC";
        Cobol.moveFigurative(Figurative.ZEROS, f235_AVAILABLE_BALANCE_DISPLAY, CS);
        Cobol.moveFigurative(Figurative.ZEROS, f236_ACTUAL_BALANCE_DISPLAY, CS);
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
        return Cobol.num(f308_GG_RETURN_CODE, CS).intValue();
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
            Cobol.move(task.transid(), f279_EIBTRNID, CS);
            Cobol.move(task.termid() == null ? "" : task.termid(), f281_EIBTRMID, CS);
            Cobol.store(f280_EIBTASKN, BigDecimal.valueOf(task.taskNumber()), false, CS);
            java.time.LocalDateTime now = task.now();
            Cobol.store(f278_EIBDATE, BigDecimal.valueOf((now.getYear() - 1900) * 1000L + now.getDayOfYear()), false, CS);
            Cobol.store(f277_EIBTIME, BigDecimal.valueOf(now.getHour() * 10000L + now.getMinute() * 100L + now.getSecond()), false, CS);
            switch (task.aid() == null ? "" : task.aid()) {
                case "NULL" -> Cobol.move(f143_DFHNULL, f285_EIBAID, CS);
                case "ENTER" -> Cobol.move(f144_DFHENTER, f285_EIBAID, CS);
                case "CLEAR" -> Cobol.move(f145_DFHCLEAR, f285_EIBAID, CS);
                case "CLRP" -> Cobol.move(f146_DFHCLRP, f285_EIBAID, CS);
                case "PEN" -> Cobol.move(f147_DFHPEN, f285_EIBAID, CS);
                case "OPID" -> Cobol.move(f148_DFHOPID, f285_EIBAID, CS);
                case "MSRE" -> Cobol.move(f149_DFHMSRE, f285_EIBAID, CS);
                case "STRF" -> Cobol.move(f150_DFHSTRF, f285_EIBAID, CS);
                case "TRIG" -> Cobol.move(f151_DFHTRIG, f285_EIBAID, CS);
                case "PA1" -> Cobol.move(f152_DFHPA1, f285_EIBAID, CS);
                case "PA2" -> Cobol.move(f153_DFHPA2, f285_EIBAID, CS);
                case "PA3" -> Cobol.move(f154_DFHPA3, f285_EIBAID, CS);
                case "PF1" -> Cobol.move(f155_DFHPF1, f285_EIBAID, CS);
                case "PF2" -> Cobol.move(f156_DFHPF2, f285_EIBAID, CS);
                case "PF3" -> Cobol.move(f157_DFHPF3, f285_EIBAID, CS);
                case "PF4" -> Cobol.move(f158_DFHPF4, f285_EIBAID, CS);
                case "PF5" -> Cobol.move(f159_DFHPF5, f285_EIBAID, CS);
                case "PF6" -> Cobol.move(f160_DFHPF6, f285_EIBAID, CS);
                case "PF7" -> Cobol.move(f161_DFHPF7, f285_EIBAID, CS);
                case "PF8" -> Cobol.move(f162_DFHPF8, f285_EIBAID, CS);
                case "PF9" -> Cobol.move(f163_DFHPF9, f285_EIBAID, CS);
                case "PF10" -> Cobol.move(f164_DFHPF10, f285_EIBAID, CS);
                case "PF11" -> Cobol.move(f165_DFHPF11, f285_EIBAID, CS);
                case "PF12" -> Cobol.move(f166_DFHPF12, f285_EIBAID, CS);
                case "PF13" -> Cobol.move(f167_DFHPF13, f285_EIBAID, CS);
                case "PF14" -> Cobol.move(f168_DFHPF14, f285_EIBAID, CS);
                case "PF15" -> Cobol.move(f169_DFHPF15, f285_EIBAID, CS);
                case "PF16" -> Cobol.move(f170_DFHPF16, f285_EIBAID, CS);
                case "PF17" -> Cobol.move(f171_DFHPF17, f285_EIBAID, CS);
                case "PF18" -> Cobol.move(f172_DFHPF18, f285_EIBAID, CS);
                case "PF19" -> Cobol.move(f173_DFHPF19, f285_EIBAID, CS);
                case "PF20" -> Cobol.move(f174_DFHPF20, f285_EIBAID, CS);
                case "PF21" -> Cobol.move(f175_DFHPF21, f285_EIBAID, CS);
                case "PF22" -> Cobol.move(f176_DFHPF22, f285_EIBAID, CS);
                case "PF23" -> Cobol.move(f177_DFHPF23, f285_EIBAID, CS);
                case "PF24" -> Cobol.move(f178_DFHPF24, f285_EIBAID, CS);
                default -> { }
            }
            Object ca = task.hasCommarea() ? task.commarea(Object.class) : null;
            int calen = 0;
            if (ca instanceof Bnk1craWsCommArea x) {
                in_Bnk1craWsCommArea(x, s_DFHCOMMAREA, 0);
                caBack = () -> fill_Bnk1craWsCommArea(x, s_DFHCOMMAREA, 0);
                calen = DetCics.eibCalen(task, 21);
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
            Cobol.store(f284_EIBCALEN, BigDecimal.valueOf(calen), false, CS);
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

    public Bnk1craWsCommArea handleTransaction(String transid, Bnk1craWsCommArea request) {
        CicsTask.Region region = CicsTask.region();
        CicsTask task = region.transaction(transid, request);
        region.run(task, "BNK1CRA", this::runTask);
        return task.returned(Bnk1craWsCommArea.class);
    }

    public Bnk1craWsCommArea handleTransaction(String transid, Bnk1craWsCommArea request, byte[] area) {
        CicsTask.Region region = CicsTask.region();
        CicsTask task = region.transaction(transid, request, area);
        region.run(task, "BNK1CRA", this::runTask);
        lastAnswerBytes = task.returnedBytes();
        return task.returned(Bnk1craWsCommArea.class);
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
                perform(0, 29);
            } catch (Goback g) {
                // the program ended
            }
            return Cobol.num(f308_GG_RETURN_CODE, CS).intValue();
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
        if ((Cobol.num(f284_EIBCALEN, CS).compareTo(BigDecimal.ZERO) == 0)) {
            // MOVE LOW-VALUE TO BNK1CDO
            Cobol.moveFigurative(Figurative.LOW_VALUES, f77_BNK1CDO, CS);
            // MOVE -1 TO ACCNOL
            Cobol.move(DM1, f29_ACCNOL, CS);
            // SET SEND-ERASE TO TRUE
            f15_SEND_FLAG = "1";
            // PERFORM SEND-MAP
            perform(15, 17);
        } else if ((((Cobol.compare(f285_EIBAID, f152_DFHPA1, CS) == 0 || Cobol.compare(f285_EIBAID, f153_DFHPA2, CS) == 0) || Cobol.compare(f285_EIBAID, f154_DFHPA3, CS) == 0))) {
            // CONTINUE
        } else if ((Cobol.compare(f285_EIBAID, f157_DFHPF3, CS) == 0)) {
            // EXEC CICS RETURN TRANSID('OMEN') IMMEDIATE RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
            int[] rr1 = task.returnImmediate("OMEN".strip(), null, null);
            if (rr1[0] == 0) { caBack.run(); throw new Goback(); }
            Cobol.store(f305_EIBRESP, BigDecimal.valueOf(rr1[0]), false, CS);
            Cobol.store(f306_EIBRESP2, BigDecimal.valueOf(rr1[1]), false, CS);
            f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(rr1[0]), 8, true, false, CS);
            f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(rr1[1]), 8, true, false, CS);
        } else if (((Cobol.compare(f285_EIBAID, f142_DFHAID, CS) == 0 || Cobol.compare(f285_EIBAID, f166_DFHPF12, CS) == 0))) {
            // PERFORM SEND-TERMINATION-MSG
            perform(18, 20);
            // EXEC CICS RETURN END-EXEC
            caBack.run();
            task.returnTransid(null, null);
            if (true) throw new Goback();
        } else if ((Cobol.compare(f285_EIBAID, f145_DFHCLEAR, CS) == 0)) {
            // EXEC CICS SEND CONTROL ERASE FREEKB END-EXEC
            task.sendControl(null, "ERASE", "FREEKB");
            Cobol.store(f305_EIBRESP, BigDecimal.valueOf(0), false, CS);
            Cobol.store(f306_EIBRESP2, BigDecimal.valueOf(0), false, CS);
            if (0 != 0) {
                int to = condition(DetCics.condition(0));
                if (to >= 0) return GOTO | to;
            }
            // EXEC CICS RETURN END-EXEC
            caBack.run();
            task.returnTransid(null, null);
            if (true) throw new Goback();
        } else if ((Cobol.compare(f285_EIBAID, f144_DFHENTER, CS) == 0)) {
            // PERFORM PROCESS-MAP
            perform(3, 5);
        } else if (true) {
            // MOVE LOW-VALUES TO BNK1CDO
            Cobol.moveFigurative(Figurative.LOW_VALUES, f77_BNK1CDO, CS);
            // MOVE 'Invalid key pressed.' TO MESSAGEO
            Cobol.move("Invalid key pressed.", f134_MESSAGEO, CS);
            // MOVE 8 TO ACCNOL
            Cobol.move(D8, f29_ACCNOL, CS);
            // SET SEND-DATAONLY-ALARM TO TRUE
            f15_SEND_FLAG = "3";
            // PERFORM SEND-MAP
            perform(15, 17);
        }
        // IF EIBCALEN NOT = ZERO
        if (!(Cobol.num(f284_EIBCALEN, CS).compareTo(BigDecimal.ZERO) == 0)) {
            // MOVE COMM-ACCNO TO WS-COMM-ACCNO
            f200_WS_COMM_ACCNO = Cobol.moveText(f273_COMM_ACCNO, 8, CS);
            // MOVE COMM-SIGN TO WS-COMM-SIGN
            f201_WS_COMM_SIGN = Cobol.moveText(f274_COMM_SIGN, 1, CS);
            // MOVE COMM-AMT TO WS-COMM-AMT
            f202_WS_COMM_AMT = Cobol.zoned(Cobol.num(f275_COMM_AMT, CS), 12, 0, false, false, CS);
        }
        // EXEC CICS RETURN TRANSID('OCRA') COMMAREA(WS-COMM-AREA) LENGTH(21) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
        pack_f199_WS_COMM_AREA();
        int[] rr2 = task.returnTransidResp("OCRA".strip(), out_Bnk1craWsCommArea(f199_WS_COMM_AREA.storage(), f199_WS_COMM_AREA.offset()), 21, Cobol.commarea(f199_WS_COMM_AREA, 21).bytes);
        if (rr2[0] == 0) { caBack.run(); throw new Goback(); }
        Cobol.store(f305_EIBRESP, BigDecimal.valueOf(rr2[0]), false, CS);
        Cobol.store(f306_EIBRESP2, BigDecimal.valueOf(rr2[1]), false, CS);
        f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(rr2[0]), 8, true, false, CS);
        f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(rr2[1]), 8, true, false, CS);
        // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
        if (!(f2_WS_CICS_RESP == 0L)) {
            // INITIALIZE ABNDINFO-REC
            Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 12, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 20, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 24, 10, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 34, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 42, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 46, 8, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 81, 600, false), CS);
            // MOVE EIBRESP TO ABND-RESPCODE
            Cobol.move(f305_EIBRESP, f268_ABND_RESPCODE, CS);
            // MOVE EIBRESP2 TO ABND-RESP2CODE
            Cobol.move(f306_EIBRESP2, f269_ABND_RESP2CODE, CS);
            // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
            DetCics.putText(f262_ABND_APPLID, task.assignApplid(), CS);
            // MOVE EIBTASKN TO ABND-TASKNO-KEY
            Cobol.move(f280_EIBTASKN, f261_ABND_TASKNO_KEY, CS);
            // MOVE EIBTRNID TO ABND-TRANID
            Cobol.move(f279_EIBTRNID, f263_ABND_TRANID, CS);
            // PERFORM POPULATE-TIME-DATE
            perform(27, 29);
            // MOVE WS-ORIG-DATE TO ABND-DATE
            Cobol.move(f238_WS_ORIG_DATE, f264_ABND_DATE, CS);
            // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
            Cobol.string(f265_ABND_TIME, null, CS, Cobol.StringPart.size(f254_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f255_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f255_WS_TIME_NOW_GRP_MM));
            // MOVE WS-U-TIME TO ABND-UTIME-KEY
            Cobol.move(f237_WS_U_TIME, f260_ABND_UTIME_KEY, CS);
            // MOVE 'HBNK' TO ABND-CODE
            Cobol.move("HBNK", f266_ABND_CODE, CS);
            // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
            DetCics.putText(f267_ABND_PROGRAM, "BNK1CRA ", CS);
            // MOVE ZEROS TO ABND-SQLCODE
            Cobol.moveFigurative(Figurative.ZEROS, f270_ABND_SQLCODE, CS);
            // STRING 'A010 - RETURN TRANSID(OCRA) FAIL.' DELIMITED BY SIZE, 'EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY SI
            Cobol.string(f271_ABND_FREEFORM, null, CS, Cobol.StringPart.size("A010 - RETURN TRANSID(OCRA) FAIL.", CS), Cobol.StringPart.size("EIBRESP=", CS), Cobol.StringPart.size(f268_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f269_ABND_RESP2CODE));
            // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
            Storage cw5 = Cobol.commarea(f258_ABNDINFO_REC, 681);
            AbndprocDfhcommarea ca4 = out_AbndprocDfhcommarea(Cobol.commarea(f258_ABNDINFO_REC, 681), 0);
            String lr3 = task.link(f257_WS_ABEND_PGM.strip(), ca4, 681, cw5.bytes);
            if ("NORMAL".equals(lr3)) {
                if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca4, cw5, 0); }
                Cobol.commareaBack(cw5, f258_ABNDINFO_REC);
            }
            String exit6 = task.abendExit();
            if (exit6 != null) return GOTO | paragraph(exit6);
            if (task.ended()) throw abended();
            Cobol.store(f305_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr3)), false, CS);
            Cobol.store(f306_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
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
            // MOVE 'BNK1CRA - A010 - RETURN TRANSID(OCRA) FAIL' TO WS-CICS-FAIL-MSG
            f6_WS_CICS_FAIL_MSG = "BNK1CRA - A010 - RETURN TRANSID(OCRA) FAIL                            ";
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
            // PERFORM UPD-CRED-DATA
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
        // EXEC CICS RECEIVE MAP('BNK1CD') MAPSET('BNK1CDM') INTO(BNK1CDI) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
        int[] planned10 = task.planned("RECEIVE-MAP", "BNK1CD");
        java.util.Optional<Bnk1cdScreen> received7 = planned10[0] != 0 ? java.util.Optional.empty() : task.receive("BNK1CD", "BNK1CDM", Bnk1cdScreen.class);
        int resp9 = planned10[0] != 0 ? planned10[0] : received7.isPresent() ? 0 : 36;
        if (received7.isPresent()) {
            java.util.Arrays.fill(f21_BNK1CDI.storage().bytes, f21_BNK1CDI.offset(), f21_BNK1CDI.offset() + f21_BNK1CDI.length(), (byte) 0);
            java.util.Map<String, String> typed8 = received7.get().screenValues();
            if (typed8.get("COMPANY") != null) {
                DetCics.typed(f28_COMPANYI, f23_COMPANYL, typed8.get("COMPANY"), CS);
            }
            if (typed8.get("ACCNO") != null) {
                com.gitgalaxy.modernized.cobolrt.cics.DetJustify.place(f34_ACCNOI, f29_ACCNOL, typed8.get("ACCNO"), CS, "RIGHT,ZERO");
            }
            if (typed8.get("SIGN") != null) {
                DetCics.typed(f40_SIGNI, f35_SIGNL, typed8.get("SIGN"), CS);
            }
            if (typed8.get("AMT") != null) {
                DetCics.typed(f46_AMTI, f41_AMTL, typed8.get("AMT"), CS);
            }
            if (typed8.get("SORTC") != null) {
                com.gitgalaxy.modernized.cobolrt.cics.DetJustify.place(f52_SORTCI, f47_SORTCL, typed8.get("SORTC"), CS, "RIGHT,ZERO");
            }
            if (typed8.get("AVBAL") != null) {
                DetCics.typed(f58_AVBALI, f53_AVBALL, typed8.get("AVBAL"), CS);
            }
            if (typed8.get("ACTBAL") != null) {
                DetCics.typed(f64_ACTBALI, f59_ACTBALL, typed8.get("ACTBAL"), CS);
            }
            if (typed8.get("MESSAGE") != null) {
                DetCics.typed(f70_MESSAGEI, f65_MESSAGEL, typed8.get("MESSAGE"), CS);
            }
            if (typed8.get("DUMMY") != null) {
                DetCics.typed(f76_DUMMYI, f71_DUMMYL, typed8.get("DUMMY"), CS);
            }
        }
        Cobol.store(f305_EIBRESP, BigDecimal.valueOf(resp9), false, CS);
        Cobol.store(f306_EIBRESP2, BigDecimal.valueOf(0), false, CS);
        f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(resp9), 8, true, false, CS);
        f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(0), 8, true, false, CS);
        // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
        if (!(f2_WS_CICS_RESP == 0L)) {
            // INITIALIZE ABNDINFO-REC
            Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 12, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 20, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 24, 10, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 34, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 42, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 46, 8, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 81, 600, false), CS);
            // MOVE EIBRESP TO ABND-RESPCODE
            Cobol.move(f305_EIBRESP, f268_ABND_RESPCODE, CS);
            // MOVE EIBRESP2 TO ABND-RESP2CODE
            Cobol.move(f306_EIBRESP2, f269_ABND_RESP2CODE, CS);
            // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
            DetCics.putText(f262_ABND_APPLID, task.assignApplid(), CS);
            // MOVE EIBTASKN TO ABND-TASKNO-KEY
            Cobol.move(f280_EIBTASKN, f261_ABND_TASKNO_KEY, CS);
            // MOVE EIBTRNID TO ABND-TRANID
            Cobol.move(f279_EIBTRNID, f263_ABND_TRANID, CS);
            // PERFORM POPULATE-TIME-DATE
            perform(27, 29);
            // MOVE WS-ORIG-DATE TO ABND-DATE
            Cobol.move(f238_WS_ORIG_DATE, f264_ABND_DATE, CS);
            // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
            Cobol.string(f265_ABND_TIME, null, CS, Cobol.StringPart.size(f254_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f255_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f255_WS_TIME_NOW_GRP_MM));
            // MOVE WS-U-TIME TO ABND-UTIME-KEY
            Cobol.move(f237_WS_U_TIME, f260_ABND_UTIME_KEY, CS);
            // MOVE 'HBNK' TO ABND-CODE
            Cobol.move("HBNK", f266_ABND_CODE, CS);
            // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
            DetCics.putText(f267_ABND_PROGRAM, "BNK1CRA ", CS);
            // MOVE ZEROS TO ABND-SQLCODE
            Cobol.moveFigurative(Figurative.ZEROS, f270_ABND_SQLCODE, CS);
            // STRING 'RM010 - RECEIVE MAP FAIL.' DELIMITED BY SIZE, 'EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY SIZE, ABND
            Cobol.string(f271_ABND_FREEFORM, null, CS, Cobol.StringPart.size("RM010 - RECEIVE MAP FAIL.", CS), Cobol.StringPart.size("EIBRESP=", CS), Cobol.StringPart.size(f268_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f269_ABND_RESP2CODE));
            // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
            Storage cw13 = Cobol.commarea(f258_ABNDINFO_REC, 681);
            AbndprocDfhcommarea ca12 = out_AbndprocDfhcommarea(Cobol.commarea(f258_ABNDINFO_REC, 681), 0);
            String lr11 = task.link(f257_WS_ABEND_PGM.strip(), ca12, 681, cw13.bytes);
            if ("NORMAL".equals(lr11)) {
                if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca12, cw13, 0); }
                Cobol.commareaBack(cw13, f258_ABNDINFO_REC);
            }
            String exit14 = task.abendExit();
            if (exit14 != null) return GOTO | paragraph(exit14);
            if (task.ended()) throw abended();
            Cobol.store(f305_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr11)), false, CS);
            Cobol.store(f306_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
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
        // EXEC CICS BIF DEEDIT FIELD(ACCNOI) END-EXEC
        int resp15 = CicsTask.deeditResp(f34_ACCNOI.length());
        if (resp15 == 0) DetCics.deedit(f34_ACCNOI, f34_ACCNOI.length(), CS, REGION);
        Cobol.store(f305_EIBRESP, BigDecimal.valueOf(resp15), false, CS);
        Cobol.store(f306_EIBRESP2, BigDecimal.valueOf(0), false, CS);
        if (resp15 != 0) {
            int to = condition(DetCics.condition(resp15));
            if (to >= 0) return GOTO | to;
        }
        // IF ACCNOI NOT NUMERIC
        if (!(Cobol.isNumeric(f34_ACCNOI, CS))) {
            // MOVE 'Please enter an account number. ' TO MESSAGEO
            Cobol.move("Please enter an account number.  ", f134_MESSAGEO, CS);
            // MOVE 'N' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "N";
            // GO TO ED999
            if (true) return GOTO | 11;
        }
        // IF ACCNOI = ZERO
        if (Cobol.compareFigurative(f34_ACCNOI, Figurative.ZEROS, CS) == 0) {
            // MOVE 'Please enter a non zero account number. ' TO MESSAGEO
            Cobol.move("Please enter a non zero account number.   ", f134_MESSAGEO, CS);
            // MOVE 'N' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "N";
            // GO TO ED999
            if (true) return GOTO | 11;
        }
        // IF SIGNI NOT = '+' AND SIGNI NOT = '-' AND SIGNL = 1
        if (((!(Cobol.compare(f40_SIGNI, "+", CS) == 0) && !(Cobol.compare(f40_SIGNI, "-", CS) == 0)) && Cobol.num(f35_SIGNL, CS).compareTo(D1) == 0)) {
            // MOVE 'Please enter + or - preceding the amount ' TO MESSAGEO
            Cobol.move("Please enter + or - preceding the amount ", f134_MESSAGEO, CS);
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

    /** UPD-CRED-DATA. */
    private int p12() {

        return 13;
    }

    /** UCD010. */
    private int p13() {
        // INITIALIZE SUBPGM-PARMS
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f219_SUBPGM_PARMS.storage(), f219_SUBPGM_PARMS.offset() + 0, 8, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f219_SUBPGM_PARMS.storage(), f219_SUBPGM_PARMS.offset() + 8, 12, 2, true, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f219_SUBPGM_PARMS.storage(), f219_SUBPGM_PARMS.offset() + 20, 6, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f219_SUBPGM_PARMS.storage(), f219_SUBPGM_PARMS.offset() + 26, 12, 2, true, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f219_SUBPGM_PARMS.storage(), f219_SUBPGM_PARMS.offset() + 38, 12, 2, true, false, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f219_SUBPGM_PARMS.storage(), f219_SUBPGM_PARMS.offset() + 50, 8, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f219_SUBPGM_PARMS.storage(), f219_SUBPGM_PARMS.offset() + 58, 8, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f219_SUBPGM_PARMS.storage(), f219_SUBPGM_PARMS.offset() + 66, 8, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f219_SUBPGM_PARMS.storage(), f219_SUBPGM_PARMS.offset() + 74, 8, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.binary(f219_SUBPGM_PARMS.storage(), f219_SUBPGM_PARMS.offset() + 82, 8, 0, true, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f219_SUBPGM_PARMS.storage(), f219_SUBPGM_PARMS.offset() + 90, 1, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f219_SUBPGM_PARMS.storage(), f219_SUBPGM_PARMS.offset() + 91, 1, false), CS);
        // MOVE ACCNOI TO SUBPGM-ACCNO
        Cobol.move(f34_ACCNOI, f220_SUBPGM_ACCNO, CS);
        // MOVE 0 TO SUBPGM-AMT
        Cobol.move(D0, f221_SUBPGM_AMT, CS);
        // IF SIGNI = '-'
        if (Cobol.compare(f40_SIGNI, "-", CS) == 0) {
            // COMPUTE WS-AMOUNT-AS-FLOAT = WS-AMOUNT-AS-FLOAT * -1
            BigDecimal v16 = Hfp.multiply(Cobol.num(f180_WS_AMOUNT_AS_FLOAT, CS), Hfp.of(DM1), true);
            Cobol.store(f180_WS_AMOUNT_AS_FLOAT, v16, false, CS);
        }
        // MOVE WS-AMOUNT-AS-FLOAT TO SUBPGM-AMT
        Cobol.move(f180_WS_AMOUNT_AS_FLOAT, f221_SUBPGM_AMT, CS);
        // EXEC CICS INQUIRE ASSOCIATION(EIBTASKN) ODAPPLID(SUBPGM-APPLID) ODUSERID(SUBPGM-USERID) ODFACILNAME(SUBPGM-FACILITY-NAME) ODNETWORKID(SUBPGM-NETWRK-ID
        CicsTask.Origin assoc17 = task.inquireAssociation();
        DetCics.putText(f226_SUBPGM_APPLID, assoc17.applid(), CS);
        DetCics.putText(f227_SUBPGM_USERID, assoc17.userid(), CS);
        DetCics.putText(f228_SUBPGM_FACILITY_NAME, assoc17.facilname(), CS);
        DetCics.putText(f229_SUBPGM_NETWRK_ID, assoc17.networkid(), CS);
        Cobol.store(f230_SUBPGM_FACILTYPE, BigDecimal.valueOf(assoc17.faciltype()), false, CS);
        Cobol.store(f305_EIBRESP, BigDecimal.valueOf(0), false, CS);
        Cobol.store(f306_EIBRESP2, BigDecimal.valueOf(0), false, CS);
        if (0 != 0) {
            int to = condition(DetCics.condition(0));
            if (to >= 0) return GOTO | to;
        }
        // EXEC CICS LINK PROGRAM('DBCRFUN') COMMAREA(SUBPGM-PARMS) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) SYNCONRETURN END-EXEC
        Storage cw20 = Cobol.commarea(f219_SUBPGM_PARMS, 92);
        DbcrfunDfhcommarea ca19 = out_DbcrfunDfhcommarea(Cobol.commarea(f219_SUBPGM_PARMS, 92), 0);
        String lr18 = task.link("DBCRFUN".strip(), ca19, 92, cw20.bytes);
        if ("NORMAL".equals(lr18)) {
            if (!task.linkAreaBack()) { in_DbcrfunDfhcommarea(ca19, cw20, 0); }
            Cobol.commareaBack(cw20, f219_SUBPGM_PARMS);
        }
        String exit21 = task.abendExit();
        if (exit21 != null) return GOTO | paragraph(exit21);
        if (task.ended()) throw abended();
        Cobol.store(f305_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr18)), false, CS);
        Cobol.store(f306_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
        f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(DetCics.resp(lr18)), 8, true, false, CS);
        f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(task.transferResp2()), 8, true, false, CS);
        // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
        if (!(f2_WS_CICS_RESP == 0L)) {
            // INITIALIZE ABNDINFO-REC
            Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 12, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 20, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 24, 10, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 34, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 42, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 46, 8, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 81, 600, false), CS);
            // MOVE EIBRESP TO ABND-RESPCODE
            Cobol.move(f305_EIBRESP, f268_ABND_RESPCODE, CS);
            // MOVE EIBRESP2 TO ABND-RESP2CODE
            Cobol.move(f306_EIBRESP2, f269_ABND_RESP2CODE, CS);
            // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
            DetCics.putText(f262_ABND_APPLID, task.assignApplid(), CS);
            // MOVE EIBTASKN TO ABND-TASKNO-KEY
            Cobol.move(f280_EIBTASKN, f261_ABND_TASKNO_KEY, CS);
            // MOVE EIBTRNID TO ABND-TRANID
            Cobol.move(f279_EIBTRNID, f263_ABND_TRANID, CS);
            // PERFORM POPULATE-TIME-DATE
            perform(27, 29);
            // MOVE WS-ORIG-DATE TO ABND-DATE
            Cobol.move(f238_WS_ORIG_DATE, f264_ABND_DATE, CS);
            // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
            Cobol.string(f265_ABND_TIME, null, CS, Cobol.StringPart.size(f254_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f255_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f255_WS_TIME_NOW_GRP_MM));
            // MOVE WS-U-TIME TO ABND-UTIME-KEY
            Cobol.move(f237_WS_U_TIME, f260_ABND_UTIME_KEY, CS);
            // MOVE 'HBNK' TO ABND-CODE
            Cobol.move("HBNK", f266_ABND_CODE, CS);
            // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
            DetCics.putText(f267_ABND_PROGRAM, "BNK1CRA ", CS);
            // MOVE ZEROS TO ABND-SQLCODE
            Cobol.moveFigurative(Figurative.ZEROS, f270_ABND_SQLCODE, CS);
            // STRING 'UCD010 - LINK DBCRFUN FAIL.' DELIMITED BY SIZE, 'EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY SIZE, AB
            Cobol.string(f271_ABND_FREEFORM, null, CS, Cobol.StringPart.size("UCD010 - LINK DBCRFUN FAIL.", CS), Cobol.StringPart.size("EIBRESP=", CS), Cobol.StringPart.size(f268_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f269_ABND_RESP2CODE));
            // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
            Storage cw24 = Cobol.commarea(f258_ABNDINFO_REC, 681);
            AbndprocDfhcommarea ca23 = out_AbndprocDfhcommarea(Cobol.commarea(f258_ABNDINFO_REC, 681), 0);
            String lr22 = task.link(f257_WS_ABEND_PGM.strip(), ca23, 681, cw24.bytes);
            if ("NORMAL".equals(lr22)) {
                if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca23, cw24, 0); }
                Cobol.commareaBack(cw24, f258_ABNDINFO_REC);
            }
            String exit25 = task.abendExit();
            if (exit25 != null) return GOTO | paragraph(exit25);
            if (task.ended()) throw abended();
            Cobol.store(f305_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr22)), false, CS);
            Cobol.store(f306_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
            if (DetCics.resp(lr22) != 0) {
                int to = condition(DetCics.condition(DetCics.resp(lr22)));
                if (to >= 0) return GOTO | to;
            }
            // INITIALIZE WS-FAIL-INFO
            pack_f4_WS_FAIL_INFO();
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 9, 70, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 85, 10, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 102, 10, 0, false, false, false), CS);
            unpack_f4_WS_FAIL_INFO();
            // MOVE 'BNK1CRA - UCD010 - LINK DBCRFUN FAIL ' TO WS-CICS-FAIL-MSG
            f6_WS_CICS_FAIL_MSG = "BNK1CRA - UCD010 - LINK DBCRFUN  FAIL                                 ";
            // MOVE WS-CICS-RESP TO WS-CICS-RESP-DISP
            Cobol.move(BigDecimal.valueOf(f2_WS_CICS_RESP), f8_WS_CICS_RESP_DISP, CS);
            // MOVE WS-CICS-RESP2 TO WS-CICS-RESP2-DISP
            Cobol.move(BigDecimal.valueOf(f3_WS_CICS_RESP2), f10_WS_CICS_RESP2_DISP, CS);
            // PERFORM ABEND-THIS-TASK
            perform(21, 23);
        }
        // IF SUBPGM-SUCCESS = 'N'
        if (Cobol.compare(f232_SUBPGM_SUCCESS, "N", CS) == 0) {
            // MOVE 'N' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "N";
            // EVALUATE SUBPGM-FAIL-CODE
            if ((Cobol.compare(f233_SUBPGM_FAIL_CODE, "1", CS) == 0)) {
                // MOVE SPACES TO MESSAGEO
                Cobol.moveFigurative(Figurative.SPACES, f134_MESSAGEO, CS);
                // STRING 'Sorry but the ACCOUNT no was not found' ' for SORTCODE ' SUBPGM-SORTC ' . Amount not applied. ' DELIMITED BY SIZE INTO MESSAGEO
                Cobol.string(f134_MESSAGEO, null, CS, Cobol.StringPart.size("Sorry but the ACCOUNT no was not found", CS), Cobol.StringPart.size(" for SORTCODE ", CS), Cobol.StringPart.size(f222_SUBPGM_SORTC), Cobol.StringPart.size(" . Amount not applied. ", CS));
                // GO TO UCD999
                if (true) return GOTO | 14;
            } else if ((Cobol.compare(f233_SUBPGM_FAIL_CODE, "2", CS) == 0)) {
                // MOVE SPACES TO MESSAGEO
                Cobol.moveFigurative(Figurative.SPACES, f134_MESSAGEO, CS);
                // STRING 'Sorry but the AMOUNT could not be applied' ' due to an unexpected error.' DELIMITED BY SIZE INTO MESSAGEO
                Cobol.string(f134_MESSAGEO, null, CS, Cobol.StringPart.size("Sorry but the AMOUNT could not be applied", CS), Cobol.StringPart.size(" due to an unexpected error.", CS));
                // GO TO UCD999
                if (true) return GOTO | 14;
            } else if ((Cobol.compare(f233_SUBPGM_FAIL_CODE, "3", CS) == 0)) {
                // MOVE SPACES TO MESSAGEO
                Cobol.moveFigurative(Figurative.SPACES, f134_MESSAGEO, CS);
                // STRING 'Sorry insufficient funds available to pro' 'cess the request. ' DELIMITED BY SIZE INTO MESSAGEO
                Cobol.string(f134_MESSAGEO, null, CS, Cobol.StringPart.size("Sorry insufficient funds available to pro", CS), Cobol.StringPart.size("cess the request.           ", CS));
                // GO TO UCD999
                if (true) return GOTO | 14;
            } else if (true) {
                // MOVE SPACES TO MESSAGEO
                Cobol.moveFigurative(Figurative.SPACES, f134_MESSAGEO, CS);
                // STRING 'Sorry but the AMOUNT could not be applied' ' due to an unexpected error. ' SUBPGM-FAIL-CODE DELIMITED BY SIZE INTO MESSAGEO
                Cobol.string(f134_MESSAGEO, null, CS, Cobol.StringPart.size("Sorry but the AMOUNT could not be applied", CS), Cobol.StringPart.size(" due to an unexpected error. ", CS), Cobol.StringPart.size(f233_SUBPGM_FAIL_CODE));
                // GO TO UCD999
                if (true) return GOTO | 14;
            }
        } else {
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f134_MESSAGEO, CS);
            // MOVE 'Amount successfully applied to the account.' TO MESSAGEO
            Cobol.move("Amount successfully applied to the account.", f134_MESSAGEO, CS);
        }
        // MOVE SUBPGM-ACCNO TO ACCNOO
        Cobol.move(f220_SUBPGM_ACCNO, f92_ACCNOO, CS);
        // MOVE SUBPGM-SORTC TO SORTCO
        Cobol.move(f222_SUBPGM_SORTC, f113_SORTCO, CS);
        // MOVE SUBPGM-ACT-BAL TO ACTUAL-BALANCE-DISPLAY
        Cobol.move(f224_SUBPGM_ACT_BAL, f236_ACTUAL_BALANCE_DISPLAY, CS);
        // MOVE SUBPGM-AV-BAL TO AVAILABLE-BALANCE-DISPLAY
        Cobol.move(f223_SUBPGM_AV_BAL, f235_AVAILABLE_BALANCE_DISPLAY, CS);
        // MOVE ACTUAL-BALANCE-DISPLAY TO ACTBALO
        Cobol.move(f236_ACTUAL_BALANCE_DISPLAY, f127_ACTBALO, CS);
        // MOVE AVAILABLE-BALANCE-DISPLAY TO AVBALO
        Cobol.move(f235_AVAILABLE_BALANCE_DISPLAY, f120_AVBALO, CS);
        return 14;
    }

    /** UCD999. */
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
            // EXEC CICS SEND MAP('BNK1CD') MAPSET('BNK1CDM') FROM(BNK1CDO) ERASE RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
            java.util.Map<String, String> values26 = new java.util.LinkedHashMap<>();
            CicsTask.MapSubfields sub27 = new CicsTask.MapSubfields();
            values26.put("COMPANY", Cobol.text(f85_COMPANYO, CS));
            DetCics.subfields(sub27, "COMPANY", f23_COMPANYL, f26_COMPANYA, f80_COMPANYC, f82_COMPANYH, CS);
            values26.put("ACCNO", Cobol.text(f92_ACCNOO, CS));
            DetCics.subfields(sub27, "ACCNO", f29_ACCNOL, f32_ACCNOA, f87_ACCNOC, f89_ACCNOH, CS);
            values26.put("SIGN", Cobol.text(f99_SIGNO, CS));
            DetCics.subfields(sub27, "SIGN", f35_SIGNL, f38_SIGNA, f94_SIGNC, f96_SIGNH, CS);
            values26.put("AMT", Cobol.text(f106_AMTO, CS));
            DetCics.subfields(sub27, "AMT", f41_AMTL, f44_AMTA, f101_AMTC, f103_AMTH, CS);
            values26.put("SORTC", Cobol.text(f113_SORTCO, CS));
            DetCics.subfields(sub27, "SORTC", f47_SORTCL, f50_SORTCA, f108_SORTCC, f110_SORTCH, CS);
            values26.put("AVBAL", Cobol.text(f120_AVBALO, CS));
            DetCics.subfields(sub27, "AVBAL", f53_AVBALL, f56_AVBALA, f115_AVBALC, f117_AVBALH, CS);
            values26.put("ACTBAL", Cobol.text(f127_ACTBALO, CS));
            DetCics.subfields(sub27, "ACTBAL", f59_ACTBALL, f62_ACTBALA, f122_ACTBALC, f124_ACTBALH, CS);
            values26.put("MESSAGE", Cobol.text(f134_MESSAGEO, CS));
            DetCics.subfields(sub27, "MESSAGE", f65_MESSAGEL, f68_MESSAGEA, f129_MESSAGEC, f131_MESSAGEH, CS);
            values26.put("DUMMY", Cobol.text(f141_DUMMYO, CS));
            DetCics.subfields(sub27, "DUMMY", f71_DUMMYL, f74_DUMMYA, f136_DUMMYC, f138_DUMMYH, CS);
            Bnk1cdScreen screen28 = Bnk1cdScreen.fromValues(values26);
            int[] planned29 = task.planned("SEND-MAP", "BNK1CD");
            if (planned29[0] == 0) task.sendMap("BNK1CD", "BNK1CDM", screen28, sub27, "ERASE");
            Cobol.store(f305_EIBRESP, BigDecimal.valueOf(planned29[0]), false, CS);
            Cobol.store(f306_EIBRESP2, BigDecimal.valueOf(planned29[1]), false, CS);
            f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(planned29[0]), 8, true, false, CS);
            f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(planned29[1]), 8, true, false, CS);
            // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
            if (!(f2_WS_CICS_RESP == 0L)) {
                // INITIALIZE ABNDINFO-REC
                Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 12, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 20, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 24, 10, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 34, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 42, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 46, 8, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 81, 600, false), CS);
                // MOVE EIBRESP TO ABND-RESPCODE
                Cobol.move(f305_EIBRESP, f268_ABND_RESPCODE, CS);
                // MOVE EIBRESP2 TO ABND-RESP2CODE
                Cobol.move(f306_EIBRESP2, f269_ABND_RESP2CODE, CS);
                // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
                DetCics.putText(f262_ABND_APPLID, task.assignApplid(), CS);
                // MOVE EIBTASKN TO ABND-TASKNO-KEY
                Cobol.move(f280_EIBTASKN, f261_ABND_TASKNO_KEY, CS);
                // MOVE EIBTRNID TO ABND-TRANID
                Cobol.move(f279_EIBTRNID, f263_ABND_TRANID, CS);
                // PERFORM POPULATE-TIME-DATE
                perform(27, 29);
                // MOVE WS-ORIG-DATE TO ABND-DATE
                Cobol.move(f238_WS_ORIG_DATE, f264_ABND_DATE, CS);
                // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
                Cobol.string(f265_ABND_TIME, null, CS, Cobol.StringPart.size(f254_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f255_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f255_WS_TIME_NOW_GRP_MM));
                // MOVE WS-U-TIME TO ABND-UTIME-KEY
                Cobol.move(f237_WS_U_TIME, f260_ABND_UTIME_KEY, CS);
                // MOVE 'HBNK' TO ABND-CODE
                Cobol.move("HBNK", f266_ABND_CODE, CS);
                // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
                DetCics.putText(f267_ABND_PROGRAM, "BNK1CRA ", CS);
                // MOVE ZEROS TO ABND-SQLCODE
                Cobol.moveFigurative(Figurative.ZEROS, f270_ABND_SQLCODE, CS);
                // STRING 'SM010 - SEND MAP ERASE FAIL.' DELIMITED BY SIZE, 'EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY SIZE, A
                Cobol.string(f271_ABND_FREEFORM, null, CS, Cobol.StringPart.size("SM010 - SEND MAP ERASE FAIL.", CS), Cobol.StringPart.size("EIBRESP=", CS), Cobol.StringPart.size(f268_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f269_ABND_RESP2CODE));
                // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
                Storage cw32 = Cobol.commarea(f258_ABNDINFO_REC, 681);
                AbndprocDfhcommarea ca31 = out_AbndprocDfhcommarea(Cobol.commarea(f258_ABNDINFO_REC, 681), 0);
                String lr30 = task.link(f257_WS_ABEND_PGM.strip(), ca31, 681, cw32.bytes);
                if ("NORMAL".equals(lr30)) {
                    if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca31, cw32, 0); }
                    Cobol.commareaBack(cw32, f258_ABNDINFO_REC);
                }
                String exit33 = task.abendExit();
                if (exit33 != null) return GOTO | paragraph(exit33);
                if (task.ended()) throw abended();
                Cobol.store(f305_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr30)), false, CS);
                Cobol.store(f306_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
                if (DetCics.resp(lr30) != 0) {
                    int to = condition(DetCics.condition(DetCics.resp(lr30)));
                    if (to >= 0) return GOTO | to;
                }
                // INITIALIZE WS-FAIL-INFO
                pack_f4_WS_FAIL_INFO();
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 9, 70, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 85, 10, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 102, 10, 0, false, false, false), CS);
                unpack_f4_WS_FAIL_INFO();
                // MOVE 'BNK1CRA - SM010 - SEND MAP ERASE FAIL ' TO WS-CICS-FAIL-MSG
                f6_WS_CICS_FAIL_MSG = "BNK1CRA - SM010 - SEND MAP ERASE FAIL                                 ";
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
            // EXEC CICS SEND MAP('BNK1CD') MAPSET('BNK1CDM') FROM(BNK1CDO) DATAONLY RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
            java.util.Map<String, String> values34 = new java.util.LinkedHashMap<>();
            CicsTask.MapSubfields sub35 = new CicsTask.MapSubfields();
            values34.put("COMPANY", Cobol.text(f85_COMPANYO, CS));
            DetCics.subfields(sub35, "COMPANY", f23_COMPANYL, f26_COMPANYA, f80_COMPANYC, f82_COMPANYH, CS);
            values34.put("ACCNO", Cobol.text(f92_ACCNOO, CS));
            DetCics.subfields(sub35, "ACCNO", f29_ACCNOL, f32_ACCNOA, f87_ACCNOC, f89_ACCNOH, CS);
            values34.put("SIGN", Cobol.text(f99_SIGNO, CS));
            DetCics.subfields(sub35, "SIGN", f35_SIGNL, f38_SIGNA, f94_SIGNC, f96_SIGNH, CS);
            values34.put("AMT", Cobol.text(f106_AMTO, CS));
            DetCics.subfields(sub35, "AMT", f41_AMTL, f44_AMTA, f101_AMTC, f103_AMTH, CS);
            values34.put("SORTC", Cobol.text(f113_SORTCO, CS));
            DetCics.subfields(sub35, "SORTC", f47_SORTCL, f50_SORTCA, f108_SORTCC, f110_SORTCH, CS);
            values34.put("AVBAL", Cobol.text(f120_AVBALO, CS));
            DetCics.subfields(sub35, "AVBAL", f53_AVBALL, f56_AVBALA, f115_AVBALC, f117_AVBALH, CS);
            values34.put("ACTBAL", Cobol.text(f127_ACTBALO, CS));
            DetCics.subfields(sub35, "ACTBAL", f59_ACTBALL, f62_ACTBALA, f122_ACTBALC, f124_ACTBALH, CS);
            values34.put("MESSAGE", Cobol.text(f134_MESSAGEO, CS));
            DetCics.subfields(sub35, "MESSAGE", f65_MESSAGEL, f68_MESSAGEA, f129_MESSAGEC, f131_MESSAGEH, CS);
            values34.put("DUMMY", Cobol.text(f141_DUMMYO, CS));
            DetCics.subfields(sub35, "DUMMY", f71_DUMMYL, f74_DUMMYA, f136_DUMMYC, f138_DUMMYH, CS);
            Bnk1cdScreen screen36 = Bnk1cdScreen.fromValues(values34);
            int[] planned37 = task.planned("SEND-MAP", "BNK1CD");
            if (planned37[0] == 0) task.sendMap("BNK1CD", "BNK1CDM", screen36, sub35, "DATAONLY");
            Cobol.store(f305_EIBRESP, BigDecimal.valueOf(planned37[0]), false, CS);
            Cobol.store(f306_EIBRESP2, BigDecimal.valueOf(planned37[1]), false, CS);
            f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(planned37[0]), 8, true, false, CS);
            f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(planned37[1]), 8, true, false, CS);
            // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
            if (!(f2_WS_CICS_RESP == 0L)) {
                // INITIALIZE ABNDINFO-REC
                Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 12, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 20, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 24, 10, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 34, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 42, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 46, 8, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 81, 600, false), CS);
                // MOVE EIBRESP TO ABND-RESPCODE
                Cobol.move(f305_EIBRESP, f268_ABND_RESPCODE, CS);
                // MOVE EIBRESP2 TO ABND-RESP2CODE
                Cobol.move(f306_EIBRESP2, f269_ABND_RESP2CODE, CS);
                // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
                DetCics.putText(f262_ABND_APPLID, task.assignApplid(), CS);
                // MOVE EIBTASKN TO ABND-TASKNO-KEY
                Cobol.move(f280_EIBTASKN, f261_ABND_TASKNO_KEY, CS);
                // MOVE EIBTRNID TO ABND-TRANID
                Cobol.move(f279_EIBTRNID, f263_ABND_TRANID, CS);
                // PERFORM POPULATE-TIME-DATE
                perform(27, 29);
                // MOVE WS-ORIG-DATE TO ABND-DATE
                Cobol.move(f238_WS_ORIG_DATE, f264_ABND_DATE, CS);
                // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
                Cobol.string(f265_ABND_TIME, null, CS, Cobol.StringPart.size(f254_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f255_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f255_WS_TIME_NOW_GRP_MM));
                // MOVE WS-U-TIME TO ABND-UTIME-KEY
                Cobol.move(f237_WS_U_TIME, f260_ABND_UTIME_KEY, CS);
                // MOVE 'HBNK' TO ABND-CODE
                Cobol.move("HBNK", f266_ABND_CODE, CS);
                // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
                DetCics.putText(f267_ABND_PROGRAM, "BNK1CRA ", CS);
                // MOVE ZEROS TO ABND-SQLCODE
                Cobol.moveFigurative(Figurative.ZEROS, f270_ABND_SQLCODE, CS);
                // STRING 'SM010 - SEND MAP DATAONLY FAIL.' DELIMITED BY SIZE, 'EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY SIZE
                Cobol.string(f271_ABND_FREEFORM, null, CS, Cobol.StringPart.size("SM010 - SEND MAP DATAONLY FAIL.", CS), Cobol.StringPart.size("EIBRESP=", CS), Cobol.StringPart.size(f268_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f269_ABND_RESP2CODE));
                // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
                Storage cw40 = Cobol.commarea(f258_ABNDINFO_REC, 681);
                AbndprocDfhcommarea ca39 = out_AbndprocDfhcommarea(Cobol.commarea(f258_ABNDINFO_REC, 681), 0);
                String lr38 = task.link(f257_WS_ABEND_PGM.strip(), ca39, 681, cw40.bytes);
                if ("NORMAL".equals(lr38)) {
                    if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca39, cw40, 0); }
                    Cobol.commareaBack(cw40, f258_ABNDINFO_REC);
                }
                String exit41 = task.abendExit();
                if (exit41 != null) return GOTO | paragraph(exit41);
                if (task.ended()) throw abended();
                Cobol.store(f305_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr38)), false, CS);
                Cobol.store(f306_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
                if (DetCics.resp(lr38) != 0) {
                    int to = condition(DetCics.condition(DetCics.resp(lr38)));
                    if (to >= 0) return GOTO | to;
                }
                // INITIALIZE WS-FAIL-INFO
                pack_f4_WS_FAIL_INFO();
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 9, 70, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 85, 10, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 102, 10, 0, false, false, false), CS);
                unpack_f4_WS_FAIL_INFO();
                // MOVE 'BNK1CRA - SM010 - SEND MAP DATAONLY FAIL ' TO WS-CICS-FAIL-MSG
                f6_WS_CICS_FAIL_MSG = "BNK1CRA - SM010 - SEND MAP DATAONLY FAIL                              ";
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
            // EXEC CICS SEND MAP('BNK1CD') MAPSET('BNK1CDM') FROM(BNK1CDO) DATAONLY ALARM RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
            java.util.Map<String, String> values42 = new java.util.LinkedHashMap<>();
            CicsTask.MapSubfields sub43 = new CicsTask.MapSubfields();
            values42.put("COMPANY", Cobol.text(f85_COMPANYO, CS));
            DetCics.subfields(sub43, "COMPANY", f23_COMPANYL, f26_COMPANYA, f80_COMPANYC, f82_COMPANYH, CS);
            values42.put("ACCNO", Cobol.text(f92_ACCNOO, CS));
            DetCics.subfields(sub43, "ACCNO", f29_ACCNOL, f32_ACCNOA, f87_ACCNOC, f89_ACCNOH, CS);
            values42.put("SIGN", Cobol.text(f99_SIGNO, CS));
            DetCics.subfields(sub43, "SIGN", f35_SIGNL, f38_SIGNA, f94_SIGNC, f96_SIGNH, CS);
            values42.put("AMT", Cobol.text(f106_AMTO, CS));
            DetCics.subfields(sub43, "AMT", f41_AMTL, f44_AMTA, f101_AMTC, f103_AMTH, CS);
            values42.put("SORTC", Cobol.text(f113_SORTCO, CS));
            DetCics.subfields(sub43, "SORTC", f47_SORTCL, f50_SORTCA, f108_SORTCC, f110_SORTCH, CS);
            values42.put("AVBAL", Cobol.text(f120_AVBALO, CS));
            DetCics.subfields(sub43, "AVBAL", f53_AVBALL, f56_AVBALA, f115_AVBALC, f117_AVBALH, CS);
            values42.put("ACTBAL", Cobol.text(f127_ACTBALO, CS));
            DetCics.subfields(sub43, "ACTBAL", f59_ACTBALL, f62_ACTBALA, f122_ACTBALC, f124_ACTBALH, CS);
            values42.put("MESSAGE", Cobol.text(f134_MESSAGEO, CS));
            DetCics.subfields(sub43, "MESSAGE", f65_MESSAGEL, f68_MESSAGEA, f129_MESSAGEC, f131_MESSAGEH, CS);
            values42.put("DUMMY", Cobol.text(f141_DUMMYO, CS));
            DetCics.subfields(sub43, "DUMMY", f71_DUMMYL, f74_DUMMYA, f136_DUMMYC, f138_DUMMYH, CS);
            Bnk1cdScreen screen44 = Bnk1cdScreen.fromValues(values42);
            int[] planned45 = task.planned("SEND-MAP", "BNK1CD");
            if (planned45[0] == 0) task.sendMap("BNK1CD", "BNK1CDM", screen44, sub43, "ALARM", "DATAONLY");
            Cobol.store(f305_EIBRESP, BigDecimal.valueOf(planned45[0]), false, CS);
            Cobol.store(f306_EIBRESP2, BigDecimal.valueOf(planned45[1]), false, CS);
            f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(planned45[0]), 8, true, false, CS);
            f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(planned45[1]), 8, true, false, CS);
            // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
            if (!(f2_WS_CICS_RESP == 0L)) {
                // INITIALIZE ABNDINFO-REC
                Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 12, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 20, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 24, 10, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 34, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 42, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 46, 8, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 81, 600, false), CS);
                // MOVE EIBRESP TO ABND-RESPCODE
                Cobol.move(f305_EIBRESP, f268_ABND_RESPCODE, CS);
                // MOVE EIBRESP2 TO ABND-RESP2CODE
                Cobol.move(f306_EIBRESP2, f269_ABND_RESP2CODE, CS);
                // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
                DetCics.putText(f262_ABND_APPLID, task.assignApplid(), CS);
                // MOVE EIBTASKN TO ABND-TASKNO-KEY
                Cobol.move(f280_EIBTASKN, f261_ABND_TASKNO_KEY, CS);
                // MOVE EIBTRNID TO ABND-TRANID
                Cobol.move(f279_EIBTRNID, f263_ABND_TRANID, CS);
                // PERFORM POPULATE-TIME-DATE
                perform(27, 29);
                // MOVE WS-ORIG-DATE TO ABND-DATE
                Cobol.move(f238_WS_ORIG_DATE, f264_ABND_DATE, CS);
                // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
                Cobol.string(f265_ABND_TIME, null, CS, Cobol.StringPart.size(f254_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f255_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f255_WS_TIME_NOW_GRP_MM));
                // MOVE WS-U-TIME TO ABND-UTIME-KEY
                Cobol.move(f237_WS_U_TIME, f260_ABND_UTIME_KEY, CS);
                // MOVE 'HBNK' TO ABND-CODE
                Cobol.move("HBNK", f266_ABND_CODE, CS);
                // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
                DetCics.putText(f267_ABND_PROGRAM, "BNK1CRA ", CS);
                // MOVE ZEROS TO ABND-SQLCODE
                Cobol.moveFigurative(Figurative.ZEROS, f270_ABND_SQLCODE, CS);
                // STRING 'SM010 - SEND MAP DATAONLY ALARM FAIL.' DELIMITED BY SIZE, 'EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED B
                Cobol.string(f271_ABND_FREEFORM, null, CS, Cobol.StringPart.size("SM010 - SEND MAP DATAONLY ALARM FAIL.", CS), Cobol.StringPart.size("EIBRESP=", CS), Cobol.StringPart.size(f268_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f269_ABND_RESP2CODE));
                // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
                Storage cw48 = Cobol.commarea(f258_ABNDINFO_REC, 681);
                AbndprocDfhcommarea ca47 = out_AbndprocDfhcommarea(Cobol.commarea(f258_ABNDINFO_REC, 681), 0);
                String lr46 = task.link(f257_WS_ABEND_PGM.strip(), ca47, 681, cw48.bytes);
                if ("NORMAL".equals(lr46)) {
                    if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca47, cw48, 0); }
                    Cobol.commareaBack(cw48, f258_ABNDINFO_REC);
                }
                String exit49 = task.abendExit();
                if (exit49 != null) return GOTO | paragraph(exit49);
                if (task.ended()) throw abended();
                Cobol.store(f305_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr46)), false, CS);
                Cobol.store(f306_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
                if (DetCics.resp(lr46) != 0) {
                    int to = condition(DetCics.condition(DetCics.resp(lr46)));
                    if (to >= 0) return GOTO | to;
                }
                // INITIALIZE WS-FAIL-INFO
                pack_f4_WS_FAIL_INFO();
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 9, 70, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 85, 10, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 102, 10, 0, false, false, false), CS);
                unpack_f4_WS_FAIL_INFO();
                // MOVE 'BNK1CRA - SM010 - SEND MAP DATAONLY ALARM FAIL ' TO WS-CICS-FAIL-MSG
                f6_WS_CICS_FAIL_MSG = "BNK1CRA - SM010 - SEND MAP DATAONLY ALARM FAIL                        ";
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
        String text50 = Cobol.text(f18_END_OF_SESSION_MESSAGE, CS);
        int[] planned51 = task.planned("SEND-TEXT", "-");
        if (planned51[0] == 0) task.sendText(text50.substring(0, Math.min(text50.length(), 13)), 13, "ERASE", "FREEKB");
        Cobol.store(f305_EIBRESP, BigDecimal.valueOf(planned51[0]), false, CS);
        Cobol.store(f306_EIBRESP2, BigDecimal.valueOf(planned51[1]), false, CS);
        f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(planned51[0]), 8, true, false, CS);
        f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(planned51[1]), 8, true, false, CS);
        // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
        if (!(f2_WS_CICS_RESP == 0L)) {
            // INITIALIZE ABNDINFO-REC
            Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 12, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 20, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 24, 10, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 34, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 42, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 46, 8, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f258_ABNDINFO_REC.storage(), f258_ABNDINFO_REC.offset() + 81, 600, false), CS);
            // MOVE EIBRESP TO ABND-RESPCODE
            Cobol.move(f305_EIBRESP, f268_ABND_RESPCODE, CS);
            // MOVE EIBRESP2 TO ABND-RESP2CODE
            Cobol.move(f306_EIBRESP2, f269_ABND_RESP2CODE, CS);
            // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
            DetCics.putText(f262_ABND_APPLID, task.assignApplid(), CS);
            // MOVE EIBTASKN TO ABND-TASKNO-KEY
            Cobol.move(f280_EIBTASKN, f261_ABND_TASKNO_KEY, CS);
            // MOVE EIBTRNID TO ABND-TRANID
            Cobol.move(f279_EIBTRNID, f263_ABND_TRANID, CS);
            // PERFORM POPULATE-TIME-DATE
            perform(27, 29);
            // MOVE WS-ORIG-DATE TO ABND-DATE
            Cobol.move(f238_WS_ORIG_DATE, f264_ABND_DATE, CS);
            // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
            Cobol.string(f265_ABND_TIME, null, CS, Cobol.StringPart.size(f254_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f255_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f255_WS_TIME_NOW_GRP_MM));
            // MOVE WS-U-TIME TO ABND-UTIME-KEY
            Cobol.move(f237_WS_U_TIME, f260_ABND_UTIME_KEY, CS);
            // MOVE 'HBNK' TO ABND-CODE
            Cobol.move("HBNK", f266_ABND_CODE, CS);
            // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
            DetCics.putText(f267_ABND_PROGRAM, "BNK1CRA ", CS);
            // MOVE ZEROS TO ABND-SQLCODE
            Cobol.moveFigurative(Figurative.ZEROS, f270_ABND_SQLCODE, CS);
            // STRING 'STM010 - SEND TEXT FAIL.' DELIMITED BY SIZE, 'EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY SIZE, ABND-
            Cobol.string(f271_ABND_FREEFORM, null, CS, Cobol.StringPart.size("STM010 - SEND TEXT FAIL.", CS), Cobol.StringPart.size("EIBRESP=", CS), Cobol.StringPart.size(f268_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f269_ABND_RESP2CODE));
            // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
            Storage cw54 = Cobol.commarea(f258_ABNDINFO_REC, 681);
            AbndprocDfhcommarea ca53 = out_AbndprocDfhcommarea(Cobol.commarea(f258_ABNDINFO_REC, 681), 0);
            String lr52 = task.link(f257_WS_ABEND_PGM.strip(), ca53, 681, cw54.bytes);
            if ("NORMAL".equals(lr52)) {
                if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca53, cw54, 0); }
                Cobol.commareaBack(cw54, f258_ABNDINFO_REC);
            }
            String exit55 = task.abendExit();
            if (exit55 != null) return GOTO | paragraph(exit55);
            if (task.ended()) throw abended();
            Cobol.store(f305_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr52)), false, CS);
            Cobol.store(f306_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
            if (DetCics.resp(lr52) != 0) {
                int to = condition(DetCics.condition(DetCics.resp(lr52)));
                if (to >= 0) return GOTO | to;
            }
            // INITIALIZE WS-FAIL-INFO
            pack_f4_WS_FAIL_INFO();
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 9, 70, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 85, 10, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 102, 10, 0, false, false, false), CS);
            unpack_f4_WS_FAIL_INFO();
            // MOVE 'BNK1CRA - STM010 - SEND TEXT FAIL' TO WS-CICS-FAIL-MSG
            f6_WS_CICS_FAIL_MSG = "BNK1CRA - STM010 - SEND TEXT FAIL                                     ";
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
        String exit56 = task.abend("HBNK".strip());
        if (exit56 == null) throw abended();
        if (true) return GOTO | paragraph(exit56);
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
        // MOVE 0 TO WS-AMOUNT-AS-FLOAT
        Cobol.move(D0, f180_WS_AMOUNT_AS_FLOAT, CS);
        // IF AMTL = ZERO
        if (Cobol.num(f41_AMTL, CS).compareTo(BigDecimal.ZERO) == 0) {
            // MOVE 'The Amount entered must be numeric.' TO MESSAGEO
            Cobol.move("The Amount entered must be numeric.", f134_MESSAGEO, CS);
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
            BigDecimal v57 = Hfp.numval(Cobol.text(f46_AMTI.ref(1, Integer.valueOf(Cobol.num(f41_AMTL, CS).intValue())), CS), false);
            Cobol.store(f180_WS_AMOUNT_AS_FLOAT, v57, false, CS);
            // MOVE 'Y' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "Y";
            // GO TO VA999
            if (true) return GOTO | 26;
        }
        // MOVE ZERO TO WS-NUM-COUNT-TOTAL
        Cobol.moveFigurative(Figurative.ZEROS, f181_WS_NUM_COUNT_TOTAL, CS);
        // INSPECT AMTI(1:AMTL) TALLYING WS-NUM-COUNT-TOTAL FOR LEADING SPACES
        Cobol.inspect(f46_AMTI.ref(1, Integer.valueOf(Cobol.num(f41_AMTL, CS).intValue())), CS, Cobol.Clause.tally(f181_WS_NUM_COUNT_TOTAL, Cobol.Mode.LEADING, " ", CS));
        // IF WS-NUM-COUNT-TOTAL = AMTL
        if (Cobol.num(f181_WS_NUM_COUNT_TOTAL, CS).compareTo(Cobol.num(f41_AMTL, CS)) == 0) {
            // MOVE 'The Amount entered must be numeric.' TO MESSAGEO
            Cobol.move("The Amount entered must be numeric.", f134_MESSAGEO, CS);
            // MOVE 'N' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "N";
            // MOVE -1 TO AMTL
            Cobol.move(DM1, f41_AMTL, CS);
            // GO TO VA999
            if (true) return GOTO | 26;
        }
        // COMPUTE WS-AMOUNT-UNSTR-L = AMTL - WS-NUM-COUNT-TOTAL
        BigDecimal v58 = Cobol.num(f41_AMTL, CS).subtract(Cobol.num(f181_WS_NUM_COUNT_TOTAL, CS));
        f185_WS_AMOUNT_UNSTR_L = Cobol.binary(v58, 8, true, false, CS);
        // IF WS-NUM-COUNT-TOTAL = ZERO
        if (Cobol.num(f181_WS_NUM_COUNT_TOTAL, CS).compareTo(BigDecimal.ZERO) == 0) {
            // MOVE SPACES TO WS-AMOUNT-UNSTR
            Cobol.moveFigurative(Figurative.SPACES, f184_WS_AMOUNT_UNSTR, CS);
            // UNSTRING AMTI(1:AMTL) INTO WS-AMOUNT-UNSTR
            Cobol.unstring(f46_AMTI.ref(1, Integer.valueOf(Cobol.num(f41_AMTL, CS).intValue())), null, null, java.util.List.of(), CS, Cobol.Into.of(f184_WS_AMOUNT_UNSTR));
        } else {
            // MOVE SPACES TO WS-AMOUNT-UNSTR
            Cobol.moveFigurative(Figurative.SPACES, f184_WS_AMOUNT_UNSTR, CS);
            // ADD 1 TO WS-NUM-COUNT-TOTAL GIVING WS-NUM-COUNT-TOTAL
            BigDecimal v59 = D1.add(Cobol.num(f181_WS_NUM_COUNT_TOTAL, CS));
            Cobol.store(f181_WS_NUM_COUNT_TOTAL, v59, false, CS);
            // UNSTRING AMTI(WS-NUM-COUNT-TOTAL:AMTL) INTO WS-AMOUNT-UNSTR
            Cobol.unstring(f46_AMTI.ref(Cobol.num(f181_WS_NUM_COUNT_TOTAL, CS).intValue(), Integer.valueOf(Cobol.num(f41_AMTL, CS).intValue())), null, null, java.util.List.of(), CS, Cobol.Into.of(f184_WS_AMOUNT_UNSTR));
        }
        // MOVE ZERO TO WS-NUM-COUNT-TOTAL
        Cobol.moveFigurative(Figurative.ZEROS, f181_WS_NUM_COUNT_TOTAL, CS);
        // MOVE FUNCTION REVERSE(WS-AMOUNT-UNSTR(1:WS-AMOUNT-UNSTR-L)) TO WS-AMOUNT-UNSTR-REVERSE
        Cobol.move(Funcs.reverse(Cobol.text(f184_WS_AMOUNT_UNSTR.ref(1, Integer.valueOf(BigDecimal.valueOf(f185_WS_AMOUNT_UNSTR_L).intValue())), CS)), f186_WS_AMOUNT_UNSTR_REVERSE, CS);
        // INSPECT WS-AMOUNT-UNSTR-REVERSE TALLYING WS-NUM-COUNT-TOTAL FOR LEADING SPACES
        Cobol.inspect(f186_WS_AMOUNT_UNSTR_REVERSE, CS, Cobol.Clause.tally(f181_WS_NUM_COUNT_TOTAL, Cobol.Mode.LEADING, " ", CS));
        // SUBTRACT WS-NUM-COUNT-TOTAL FROM WS-AMOUNT-UNSTR-L GIVING WS-AMOUNT-UNSTR-L
        BigDecimal v60 = BigDecimal.valueOf(f185_WS_AMOUNT_UNSTR_L).subtract(Cobol.num(f181_WS_NUM_COUNT_TOTAL, CS));
        f185_WS_AMOUNT_UNSTR_L = Cobol.binary(v60, 8, true, false, CS);
        // MOVE ZERO TO WS-NUM-COUNT-TOTAL WS-NUM-COUNT-SPACE
        Cobol.moveFigurative(Figurative.ZEROS, f181_WS_NUM_COUNT_TOTAL, CS);
        Cobol.moveFigurative(Figurative.ZEROS, f183_WS_NUM_COUNT_SPACE, CS);
        // INSPECT WS-AMOUNT-UNSTR(1:WS-AMOUNT-UNSTR-L) TALLYING WS-NUM-COUNT-TOTAL FOR ALL '0' WS-NUM-COUNT-TOTAL FOR ALL '1' WS-NUM-COUNT-TOTAL FOR ALL '2' WS-
        Cobol.inspect(f184_WS_AMOUNT_UNSTR.ref(1, Integer.valueOf(BigDecimal.valueOf(f185_WS_AMOUNT_UNSTR_L).intValue())), CS, Cobol.Clause.tally(f181_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "0", CS), Cobol.Clause.tally(f181_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "1", CS), Cobol.Clause.tally(f181_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "2", CS), Cobol.Clause.tally(f181_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "3", CS), Cobol.Clause.tally(f181_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "4", CS), Cobol.Clause.tally(f181_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "5", CS), Cobol.Clause.tally(f181_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "6", CS), Cobol.Clause.tally(f181_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "7", CS), Cobol.Clause.tally(f181_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "8", CS), Cobol.Clause.tally(f181_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "9", CS), Cobol.Clause.tally(f181_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, ".", CS), Cobol.Clause.tally(f183_WS_NUM_COUNT_SPACE, Cobol.Mode.ALL, " ", CS));
        // IF WS-NUM-COUNT-SPACE > 0
        if (Cobol.num(f183_WS_NUM_COUNT_SPACE, CS).compareTo(D0) > 0) {
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f134_MESSAGEO, CS);
            // STRING 'Please supply a numeric amount without embedded' DELIMITED BY SIZE, ' spaces.' DELIMITED BY SPACES INTO MESSAGEO
            Cobol.string(f134_MESSAGEO, null, CS, Cobol.StringPart.size("Please supply a numeric amount without embedded", CS), Cobol.StringPart.delimited(" spaces.", " ", CS));
            // MOVE 'N' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "N";
            // MOVE -1 TO AMTL
            Cobol.move(DM1, f41_AMTL, CS);
            // GO TO VA999
            if (true) return GOTO | 26;
        }
        // IF WS-NUM-COUNT-TOTAL < WS-AMOUNT-UNSTR-L
        if (BigDecimal.valueOf(f185_WS_AMOUNT_UNSTR_L).compareTo(Cobol.num(f181_WS_NUM_COUNT_TOTAL, CS)) > 0) {
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f134_MESSAGEO, CS);
            // STRING 'Please supply a numeric amount.' DELIMITED BY SIZE, INTO MESSAGEO
            Cobol.string(f134_MESSAGEO, null, CS, Cobol.StringPart.size("Please supply a numeric amount.", CS));
            // MOVE 'N' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "N";
            // MOVE -1 TO AMTL
            Cobol.move(DM1, f41_AMTL, CS);
            // GO TO VA999
            if (true) return GOTO | 26;
        }
        // MOVE ZERO TO WS-NUM-COUNT-POINT
        Cobol.moveFigurative(Figurative.ZEROS, f182_WS_NUM_COUNT_POINT, CS);
        // INSPECT WS-AMOUNT-UNSTR(1:WS-AMOUNT-UNSTR-L) TALLYING WS-NUM-COUNT-POINT FOR ALL '.'
        Cobol.inspect(f184_WS_AMOUNT_UNSTR.ref(1, Integer.valueOf(BigDecimal.valueOf(f185_WS_AMOUNT_UNSTR_L).intValue())), CS, Cobol.Clause.tally(f182_WS_NUM_COUNT_POINT, Cobol.Mode.ALL, ".", CS));
        // IF WS-NUM-COUNT-POINT > 1
        if (Cobol.num(f182_WS_NUM_COUNT_POINT, CS).compareTo(D1) > 0) {
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f134_MESSAGEO, CS);
            // STRING 'Use one decimal point for amount only.' DELIMITED BY SIZE, INTO MESSAGEO
            Cobol.string(f134_MESSAGEO, null, CS, Cobol.StringPart.size("Use one decimal point for amount only.", CS));
            // MOVE 'N' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "N";
            // MOVE -1 TO AMTL
            Cobol.move(DM1, f41_AMTL, CS);
            // GO TO VA999
            if (true) return GOTO | 26;
        }
        // IF WS-NUM-COUNT-POINT = 1
        if (Cobol.num(f182_WS_NUM_COUNT_POINT, CS).compareTo(D1) == 0) {
            // MOVE ZERO TO WS-NUM-COUNT-TOTAL
            Cobol.moveFigurative(Figurative.ZEROS, f181_WS_NUM_COUNT_TOTAL, CS);
            // INSPECT WS-AMOUNT-UNSTR(1:WS-AMOUNT-UNSTR-L) TALLYING WS-NUM-COUNT-TOTAL FOR CHARACTERS AFTER '.'
            Cobol.inspect(f184_WS_AMOUNT_UNSTR.ref(1, Integer.valueOf(BigDecimal.valueOf(f185_WS_AMOUNT_UNSTR_L).intValue())), CS, Cobol.Clause.tally(f181_WS_NUM_COUNT_TOTAL, Cobol.Mode.CHARACTERS, null, CS).after(".", CS));
            // IF WS-NUM-COUNT-TOTAL > 2
            if (Cobol.num(f181_WS_NUM_COUNT_TOTAL, CS).compareTo(D2) > 0) {
                // MOVE ZERO TO WS-NUM-COUNT-TOTAL WS-NUM-COUNT-POINT
                Cobol.moveFigurative(Figurative.ZEROS, f181_WS_NUM_COUNT_TOTAL, CS);
                Cobol.moveFigurative(Figurative.ZEROS, f182_WS_NUM_COUNT_POINT, CS);
                // INSPECT WS-AMOUNT-UNSTR(1:WS-AMOUNT-UNSTR-L) TALLYING WS-NUM-COUNT-POINT FOR CHARACTERS BEFORE '.'
                Cobol.inspect(f184_WS_AMOUNT_UNSTR.ref(1, Integer.valueOf(BigDecimal.valueOf(f185_WS_AMOUNT_UNSTR_L).intValue())), CS, Cobol.Clause.tally(f182_WS_NUM_COUNT_POINT, Cobol.Mode.CHARACTERS, null, CS).before(".", CS));
                // ADD 2 TO WS-NUM-COUNT-POINT GIVING WS-NUM-COUNT-POINT
                BigDecimal v61 = D2.add(Cobol.num(f182_WS_NUM_COUNT_POINT, CS));
                Cobol.store(f182_WS_NUM_COUNT_POINT, v61, false, CS);
                // INSPECT WS-AMOUNT-UNSTR(WS-NUM-COUNT-POINT:WS-AMOUNT-UNSTR-L) TALLYING WS-NUM-COUNT-TOTAL FOR ALL '0' WS-NUM-COUNT-TOTAL FOR ALL '1' WS-NUM-COUNT-TOTA
                Cobol.inspect(f184_WS_AMOUNT_UNSTR.ref(Cobol.num(f182_WS_NUM_COUNT_POINT, CS).intValue(), Integer.valueOf(BigDecimal.valueOf(f185_WS_AMOUNT_UNSTR_L).intValue())), CS, Cobol.Clause.tally(f181_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "0", CS), Cobol.Clause.tally(f181_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "1", CS), Cobol.Clause.tally(f181_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "2", CS), Cobol.Clause.tally(f181_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "3", CS), Cobol.Clause.tally(f181_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "4", CS), Cobol.Clause.tally(f181_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "5", CS), Cobol.Clause.tally(f181_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "6", CS), Cobol.Clause.tally(f181_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "7", CS), Cobol.Clause.tally(f181_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "8", CS), Cobol.Clause.tally(f181_WS_NUM_COUNT_TOTAL, Cobol.Mode.ALL, "9", CS).after(".", CS));
                // IF WS-NUM-COUNT-TOTAL > 2
                if (Cobol.num(f181_WS_NUM_COUNT_TOTAL, CS).compareTo(D2) > 0) {
                    // MOVE SPACES TO MESSAGEO
                    Cobol.moveFigurative(Figurative.SPACES, f134_MESSAGEO, CS);
                    // STRING 'Only up to two decimal places are supported.' DELIMITED BY SIZE, INTO MESSAGEO
                    Cobol.string(f134_MESSAGEO, null, CS, Cobol.StringPart.size("Only up to two decimal places are supported.", CS));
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
        BigDecimal v62 = Hfp.numval(Cobol.text(f184_WS_AMOUNT_UNSTR.ref(1, Integer.valueOf(BigDecimal.valueOf(f185_WS_AMOUNT_UNSTR_L).intValue())), CS), false);
        Cobol.store(f180_WS_AMOUNT_AS_FLOAT, v62, false, CS);
        // IF WS-AMOUNT-AS-FLOAT = ZERO
        if (Cobol.num(f180_WS_AMOUNT_AS_FLOAT, CS).compareTo(BigDecimal.ZERO) == 0) {
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f134_MESSAGEO, CS);
            // STRING 'Please supply a non-zero amount.' DELIMITED BY SIZE, INTO MESSAGEO
            Cobol.string(f134_MESSAGEO, null, CS, Cobol.StringPart.size("Please supply a non-zero amount.", CS));
            // MOVE 'N' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "N";
            // MOVE -1 TO AMTL
            Cobol.move(DM1, f41_AMTL, CS);
            // GO TO VA999
            if (true) return GOTO | 26;
        }
        // MOVE SPACES TO MESSAGEO
        Cobol.moveFigurative(Figurative.SPACES, f134_MESSAGEO, CS);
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
        Cobol.store(f237_WS_U_TIME, BigDecimal.valueOf(task.asktime()), false, CS);
        // EXEC CICS FORMATTIME ABSTIME(WS-U-TIME) DDMMYYYY(WS-ORIG-DATE) TIME(WS-TIME-NOW) DATESEP END-EXEC
        Cobol.move(CicsTask.formatDate(Cobol.num(f237_WS_U_TIME, CS).longValue(), "DDMMYYYY", "/"), f238_WS_ORIG_DATE, CS);
        Cobol.move(CicsTask.formatTime(Cobol.num(f237_WS_U_TIME, CS).longValue(), ""), f252_WS_TIME_NOW, CS);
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
