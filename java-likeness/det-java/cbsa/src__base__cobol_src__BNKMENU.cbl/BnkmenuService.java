// gitgalaxy-det-port: COBOL BNKMENU (BNKMENU.cbl), translated by rule, statement for statement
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
 * BNKMENU: a deterministic port (gitgalaxy/tools/cobol_to_java/det). Storage is the program's own bytes;
 * each statement is the runtime's (cobolrt) rule for it; untranslated statements throw Hole.
 * Statements: 366, translated 366, holes 0.
 */
@Service
public class BnkmenuService extends DetProgram implements BnkmenuServicePort {

    private static final Charset CS = Cobol.recordCharset(CobolRecords.charset());
    public static final String COBOLRT_VERSION = "0.1.0";
    public static final CobolProfile PROFILE = new CobolProfile(CobolProfile.TruncMode.STD, CobolProfile.NumprocMode.NOPFD, CobolProfile.ArithMode.COMPAT, false, false, false, "IBM037", CobolProfile.ZonedataMode.PFD);
    private static final BigDecimal DM1 = new BigDecimal("-1");

    private static final byte[] IMAGE_s_WS_CICS_WORK_AREA = Base64.getDecoder().decode(String.join("",
            "AAAAAAAAAAA="));
    private static final byte[] IMAGE_s_WS_FAIL_INFO = Base64.getDecoder().decode(String.join("",
            "Qk5LTUVOVSAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICBSRVNQPTAwMDAwMDAwMDAgUkVTUDI9MDAwMDAwMDAwMCBBQkVORElORyBUQVNLLg=="));
    private static final byte[] IMAGE_s_SWITCHES = Base64.getDecoder().decode(String.join("",
            "WQ=="));
    private static final byte[] IMAGE_s_FLAGS = Base64.getDecoder().decode(String.join("",
            "IA=="));
    private static final byte[] IMAGE_s_ACTION_ALPHA = Base64.getDecoder().decode(String.join("",
            "IA=="));
    private static final byte[] IMAGE_s_END_OF_SESSION_MESSAGE = Base64.getDecoder().decode(String.join("",
            "U2Vzc2lvbiBFbmRlZA=="));
    private static final byte[] IMAGE_s_COMMUNICATION_AREA = Base64.getDecoder().decode(String.join("",
            "IA=="));
    private static final byte[] IMAGE_s_BNK1MEI = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgAAAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgAAAgICAgICAgAAAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgAAAgICAgICAg"));
    private static final byte[] IMAGE_s_DFHAID = Base64.getDecoder().decode(String.join("",
            "ACdfaj1XWGgiJT4sMTIzNDU2Nzg5OiNAQUJDREVGR0hJWy48"));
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
            "IAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA",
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
    private final Storage s_COMMUNICATION_AREA = new Storage(IMAGE_s_COMMUNICATION_AREA.length);
    private final Storage s_BNK1MEI = new Storage(IMAGE_s_BNK1MEI.length);
    private final Storage s_DFHAID = new Storage(IMAGE_s_DFHAID.length);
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
    private final Field f16_ACTION_ALPHA = Field.group(s_ACTION_ALPHA, 0, 1);
    private final Field f18_END_OF_SESSION_MESSAGE = Field.alphanumeric(s_END_OF_SESSION_MESSAGE, 0, 13, false);
    private final Field f20_COMMUNICATION_AREA = Field.alphanumeric(s_COMMUNICATION_AREA, 0, 1, false);
    private final Field f21_BNK1MEI = Field.group(s_BNK1MEI, 0, 165);
    private final Field f23_COMPANYL = Field.binary(s_BNK1MEI, 12, 4, 0, true, false);
    private final Field f26_COMPANYA = Field.alphanumeric(s_BNK1MEI, 14, 1, false);
    private final Field f28_COMPANYI = Field.alphanumeric(s_BNK1MEI, 20, 40, false);
    private final Field f29_ACTIONL = Field.binary(s_BNK1MEI, 60, 4, 0, true, false);
    private final Field f32_ACTIONA = Field.alphanumeric(s_BNK1MEI, 62, 1, false);
    private final Field f34_ACTIONI = Field.alphanumeric(s_BNK1MEI, 68, 1, false);
    private final Field f35_MESSAGEL = Field.binary(s_BNK1MEI, 69, 4, 0, true, false);
    private final Field f38_MESSAGEA = Field.alphanumeric(s_BNK1MEI, 71, 1, false);
    private final Field f40_MESSAGEI = Field.alphanumeric(s_BNK1MEI, 77, 79, false);
    private final Field f41_DUMMYL = Field.binary(s_BNK1MEI, 156, 4, 0, true, false);
    private final Field f44_DUMMYA = Field.alphanumeric(s_BNK1MEI, 158, 1, false);
    private final Field f46_DUMMYI = Field.alphanumeric(s_BNK1MEI, 164, 1, false);
    private final Field f47_BNK1MEO = Field.group(s_BNK1MEI, 0, 165);
    private final Field f50_COMPANYC = Field.alphanumeric(s_BNK1MEI, 15, 1, false);
    private final Field f52_COMPANYH = Field.alphanumeric(s_BNK1MEI, 17, 1, false);
    private final Field f55_COMPANYO = Field.alphanumeric(s_BNK1MEI, 20, 40, false);
    private final Field f57_ACTIONC = Field.alphanumeric(s_BNK1MEI, 63, 1, false);
    private final Field f59_ACTIONH = Field.alphanumeric(s_BNK1MEI, 65, 1, false);
    private final Field f62_ACTIONO = Field.alphanumeric(s_BNK1MEI, 68, 1, false);
    private final Field f64_MESSAGEC = Field.alphanumeric(s_BNK1MEI, 72, 1, false);
    private final Field f66_MESSAGEH = Field.alphanumeric(s_BNK1MEI, 74, 1, false);
    private final Field f69_MESSAGEO = Field.alphanumeric(s_BNK1MEI, 77, 79, false);
    private final Field f71_DUMMYC = Field.alphanumeric(s_BNK1MEI, 159, 1, false);
    private final Field f73_DUMMYH = Field.alphanumeric(s_BNK1MEI, 161, 1, false);
    private final Field f76_DUMMYO = Field.alphanumeric(s_BNK1MEI, 164, 1, false);
    private final Field f78_DFHNULL = Field.alphanumeric(s_DFHAID, 0, 1, false);
    private final Field f79_DFHENTER = Field.alphanumeric(s_DFHAID, 1, 1, false);
    private final Field f80_DFHCLEAR = Field.alphanumeric(s_DFHAID, 2, 1, false);
    private final Field f81_DFHCLRP = Field.alphanumeric(s_DFHAID, 3, 1, false);
    private final Field f82_DFHPEN = Field.alphanumeric(s_DFHAID, 4, 1, false);
    private final Field f83_DFHOPID = Field.alphanumeric(s_DFHAID, 5, 1, false);
    private final Field f84_DFHMSRE = Field.alphanumeric(s_DFHAID, 6, 1, false);
    private final Field f85_DFHSTRF = Field.alphanumeric(s_DFHAID, 7, 1, false);
    private final Field f86_DFHTRIG = Field.alphanumeric(s_DFHAID, 8, 1, false);
    private final Field f87_DFHPA1 = Field.alphanumeric(s_DFHAID, 9, 1, false);
    private final Field f88_DFHPA2 = Field.alphanumeric(s_DFHAID, 10, 1, false);
    private final Field f89_DFHPA3 = Field.alphanumeric(s_DFHAID, 11, 1, false);
    private final Field f90_DFHPF1 = Field.alphanumeric(s_DFHAID, 12, 1, false);
    private final Field f91_DFHPF2 = Field.alphanumeric(s_DFHAID, 13, 1, false);
    private final Field f92_DFHPF3 = Field.alphanumeric(s_DFHAID, 14, 1, false);
    private final Field f93_DFHPF4 = Field.alphanumeric(s_DFHAID, 15, 1, false);
    private final Field f94_DFHPF5 = Field.alphanumeric(s_DFHAID, 16, 1, false);
    private final Field f95_DFHPF6 = Field.alphanumeric(s_DFHAID, 17, 1, false);
    private final Field f96_DFHPF7 = Field.alphanumeric(s_DFHAID, 18, 1, false);
    private final Field f97_DFHPF8 = Field.alphanumeric(s_DFHAID, 19, 1, false);
    private final Field f98_DFHPF9 = Field.alphanumeric(s_DFHAID, 20, 1, false);
    private final Field f99_DFHPF10 = Field.alphanumeric(s_DFHAID, 21, 1, false);
    private final Field f100_DFHPF11 = Field.alphanumeric(s_DFHAID, 22, 1, false);
    private final Field f101_DFHPF12 = Field.alphanumeric(s_DFHAID, 23, 1, false);
    private final Field f102_DFHPF13 = Field.alphanumeric(s_DFHAID, 24, 1, false);
    private final Field f103_DFHPF14 = Field.alphanumeric(s_DFHAID, 25, 1, false);
    private final Field f104_DFHPF15 = Field.alphanumeric(s_DFHAID, 26, 1, false);
    private final Field f105_DFHPF16 = Field.alphanumeric(s_DFHAID, 27, 1, false);
    private final Field f106_DFHPF17 = Field.alphanumeric(s_DFHAID, 28, 1, false);
    private final Field f107_DFHPF18 = Field.alphanumeric(s_DFHAID, 29, 1, false);
    private final Field f108_DFHPF19 = Field.alphanumeric(s_DFHAID, 30, 1, false);
    private final Field f109_DFHPF20 = Field.alphanumeric(s_DFHAID, 31, 1, false);
    private final Field f110_DFHPF21 = Field.alphanumeric(s_DFHAID, 32, 1, false);
    private final Field f111_DFHPF22 = Field.alphanumeric(s_DFHAID, 33, 1, false);
    private final Field f112_DFHPF23 = Field.alphanumeric(s_DFHAID, 34, 1, false);
    private final Field f113_DFHPF24 = Field.alphanumeric(s_DFHAID, 35, 1, false);
    private final Field f114_WS_U_TIME = Field.packed(s_WS_U_TIME, 0, 15, 0, true);
    private final Field f115_WS_ORIG_DATE = Field.alphanumeric(s_WS_ORIG_DATE, 0, 10, false);
    private final Field f129_WS_TIME_NOW = Field.zoned(s_WS_TIME_DATA, 0, 6, 0, false, false, false);
    private final Field f131_WS_TIME_NOW_GRP_HH = Field.zoned(s_WS_TIME_DATA, 0, 2, 0, false, false, false);
    private final Field f132_WS_TIME_NOW_GRP_MM = Field.zoned(s_WS_TIME_DATA, 2, 2, 0, false, false, false);
    private final Field f135_ABNDINFO_REC = Field.group(s_ABNDINFO_REC, 0, 681);
    private final Field f137_ABND_UTIME_KEY = Field.packed(s_ABNDINFO_REC, 0, 15, 0, true);
    private final Field f138_ABND_TASKNO_KEY = Field.zoned(s_ABNDINFO_REC, 8, 4, 0, false, false, false);
    private final Field f139_ABND_APPLID = Field.alphanumeric(s_ABNDINFO_REC, 12, 8, false);
    private final Field f140_ABND_TRANID = Field.alphanumeric(s_ABNDINFO_REC, 20, 4, false);
    private final Field f141_ABND_DATE = Field.alphanumeric(s_ABNDINFO_REC, 24, 10, false);
    private final Field f142_ABND_TIME = Field.alphanumeric(s_ABNDINFO_REC, 34, 8, false);
    private final Field f143_ABND_CODE = Field.alphanumeric(s_ABNDINFO_REC, 42, 4, false);
    private final Field f144_ABND_PROGRAM = Field.alphanumeric(s_ABNDINFO_REC, 46, 8, false);
    private final Field f145_ABND_RESPCODE = Field.zoned(s_ABNDINFO_REC, 54, 8, 0, true, true, true);
    private final Field f146_ABND_RESP2CODE = Field.zoned(s_ABNDINFO_REC, 63, 8, 0, true, true, true);
    private final Field f147_ABND_SQLCODE = Field.zoned(s_ABNDINFO_REC, 72, 8, 0, true, true, true);
    private final Field f148_ABND_FREEFORM = Field.alphanumeric(s_ABNDINFO_REC, 81, 600, false);
    private final Field f151_EIBTIME = Field.packed(s_DFHEIBLK, 0, 7, 0, true);
    private final Field f152_EIBDATE = Field.packed(s_DFHEIBLK, 4, 7, 0, true);
    private final Field f153_EIBTRNID = Field.alphanumeric(s_DFHEIBLK, 8, 4, false);
    private final Field f154_EIBTASKN = Field.packed(s_DFHEIBLK, 12, 7, 0, true);
    private final Field f155_EIBTRMID = Field.alphanumeric(s_DFHEIBLK, 16, 4, false);
    private final Field f158_EIBCALEN = Field.binary(s_DFHEIBLK, 24, 4, 0, true, false);
    private final Field f159_EIBAID = Field.alphanumeric(s_DFHEIBLK, 26, 1, false);
    private final Field f179_EIBRESP = Field.binary(s_DFHEIBLK, 76, 8, 0, true, false);
    private final Field f180_EIBRESP2 = Field.binary(s_DFHEIBLK, 80, 8, 0, true, false);
    private final Field f182_GG_RETURN_CODE = Field.binary(s_GG_RETURN_CODE, 0, 4, 0, true, false);
    private long f2_WS_CICS_RESP;  // WS-CICS-RESP PIC S9(8) BINARY
    private long f3_WS_CICS_RESP2;  // WS-CICS-RESP2 PIC S9(8) BINARY
    private String f6_WS_CICS_FAIL_MSG;  // WS-CICS-FAIL-MSG PIC X(70)
    private String f13_VALID_DATA_SW;  // VALID-DATA-SW PIC X
    private String f15_SEND_FLAG;  // SEND-FLAG PIC X
    private String f17_ACTION_CHAR;  // ACTION-CHAR PIC X
    private long f19_RESPONSE_CODE;  // RESPONSE-CODE PIC S9(8) BINARY
    private String f123_WS_ORIG_DATE_DD_X;  // WS-ORIG-DATE-DD-X PIC XX
    private String f125_WS_ORIG_DATE_MM_X;  // WS-ORIG-DATE-MM-X PIC XX
    private String f127_WS_ORIG_DATE_YYYY_X;  // WS-ORIG-DATE-YYYY-X PIC X(4)
    private String f134_WS_ABEND_PGM;  // WS-ABEND-PGM PIC X(8)
    /** WS-FAIL-INFO's bytes, its typed fields written into them first. */
    private Field pack_f4_WS_FAIL_INFO() {
        Cobol.putText(Field.alphanumeric(s_WS_FAIL_INFO, 9, 70, false), f6_WS_CICS_FAIL_MSG, CS);
        return f4_WS_FAIL_INFO;
    }

    /** WS-FAIL-INFO's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_f4_WS_FAIL_INFO() {
        f6_WS_CICS_FAIL_MSG = Cobol.text(Field.alphanumeric(s_WS_FAIL_INFO, 9, 70, false), CS);
    }

    /** ACTION-ALPHA's bytes, its typed fields written into them first. */
    private Field pack_f16_ACTION_ALPHA() {
        Cobol.putText(Field.alphanumeric(s_ACTION_ALPHA, 0, 1, false), f17_ACTION_CHAR, CS);
        return f16_ACTION_ALPHA;
    }

    /** ACTION-ALPHA's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_f16_ACTION_ALPHA() {
        f17_ACTION_CHAR = Cobol.text(Field.alphanumeric(s_ACTION_ALPHA, 0, 1, false), CS);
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
            java.util.Map.entry("SMM999", 17),
            java.util.Map.entry("SMM010", 16),
            java.util.Map.entry("SEND-MAP", 15),
            java.util.Map.entry("IOT999", 14),
            java.util.Map.entry("IOT010", 13),
            java.util.Map.entry("INVOKE-OTHER-TXNS", 12),
            java.util.Map.entry("EMD999", 11),
            java.util.Map.entry("EMD010", 10),
            java.util.Map.entry("EDIT-MENU-DATA", 9),
            java.util.Map.entry("RMM999", 8),
            java.util.Map.entry("RMM010", 7),
            java.util.Map.entry("RECEIVE-MENU-MAP", 6),
            java.util.Map.entry("PMM999", 5),
            java.util.Map.entry("PMM010", 4),
            java.util.Map.entry("PROCESS-MENU-MAP", 3),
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

    private void in_BnkmenuCommunicationArea(BnkmenuCommunicationArea d, Storage s, int base) {
        if (d == null) {
            return;
        }
        Cobol.move(d.getCommunicationArea() == null ? "" : d.getCommunicationArea(), Field.alphanumeric(s, base + 0, 1, false), CS);
    }

    private void fill_BnkmenuCommunicationArea(BnkmenuCommunicationArea d, Storage s, int base) {
        d.setCommunicationArea(Cobol.text(Field.alphanumeric(s, base + 0, 1, false), CS));
    }

    private BnkmenuCommunicationArea out_BnkmenuCommunicationArea(Storage s, int base) {
        BnkmenuCommunicationArea d = new BnkmenuCommunicationArea();
        fill_BnkmenuCommunicationArea(d, s, base);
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


    private final DatasetResolver datasets;
    private final CobolFiles files;
    private final MainframeClock clock;

    public BnkmenuService(DatasetResolver datasets, CobolFiles files, MainframeClock clock) {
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
        System.arraycopy(IMAGE_s_COMMUNICATION_AREA, 0, s_COMMUNICATION_AREA.bytes, 0, IMAGE_s_COMMUNICATION_AREA.length);
        System.arraycopy(IMAGE_s_BNK1MEI, 0, s_BNK1MEI.bytes, 0, IMAGE_s_BNK1MEI.length);
        System.arraycopy(IMAGE_s_DFHAID, 0, s_DFHAID.bytes, 0, IMAGE_s_DFHAID.length);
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
        f17_ACTION_CHAR = " ";
        f19_RESPONSE_CODE = 0L;
        f123_WS_ORIG_DATE_DD_X = "  ";
        f125_WS_ORIG_DATE_MM_X = "  ";
        f127_WS_ORIG_DATE_YYYY_X = "    ";
        f134_WS_ABEND_PGM = "ABNDPROC";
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
        return Cobol.num(f182_GG_RETURN_CODE, CS).intValue();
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
            Cobol.move(task.transid(), f153_EIBTRNID, CS);
            Cobol.move(task.termid() == null ? "" : task.termid(), f155_EIBTRMID, CS);
            Cobol.store(f154_EIBTASKN, BigDecimal.valueOf(task.taskNumber()), false, CS);
            java.time.LocalDateTime now = task.now();
            Cobol.store(f152_EIBDATE, BigDecimal.valueOf((now.getYear() - 1900) * 1000L + now.getDayOfYear()), false, CS);
            Cobol.store(f151_EIBTIME, BigDecimal.valueOf(now.getHour() * 10000L + now.getMinute() * 100L + now.getSecond()), false, CS);
            switch (task.aid() == null ? "" : task.aid()) {
                case "NULL" -> Cobol.move(f78_DFHNULL, f159_EIBAID, CS);
                case "ENTER" -> Cobol.move(f79_DFHENTER, f159_EIBAID, CS);
                case "CLEAR" -> Cobol.move(f80_DFHCLEAR, f159_EIBAID, CS);
                case "CLRP" -> Cobol.move(f81_DFHCLRP, f159_EIBAID, CS);
                case "PEN" -> Cobol.move(f82_DFHPEN, f159_EIBAID, CS);
                case "OPID" -> Cobol.move(f83_DFHOPID, f159_EIBAID, CS);
                case "MSRE" -> Cobol.move(f84_DFHMSRE, f159_EIBAID, CS);
                case "STRF" -> Cobol.move(f85_DFHSTRF, f159_EIBAID, CS);
                case "TRIG" -> Cobol.move(f86_DFHTRIG, f159_EIBAID, CS);
                case "PA1" -> Cobol.move(f87_DFHPA1, f159_EIBAID, CS);
                case "PA2" -> Cobol.move(f88_DFHPA2, f159_EIBAID, CS);
                case "PA3" -> Cobol.move(f89_DFHPA3, f159_EIBAID, CS);
                case "PF1" -> Cobol.move(f90_DFHPF1, f159_EIBAID, CS);
                case "PF2" -> Cobol.move(f91_DFHPF2, f159_EIBAID, CS);
                case "PF3" -> Cobol.move(f92_DFHPF3, f159_EIBAID, CS);
                case "PF4" -> Cobol.move(f93_DFHPF4, f159_EIBAID, CS);
                case "PF5" -> Cobol.move(f94_DFHPF5, f159_EIBAID, CS);
                case "PF6" -> Cobol.move(f95_DFHPF6, f159_EIBAID, CS);
                case "PF7" -> Cobol.move(f96_DFHPF7, f159_EIBAID, CS);
                case "PF8" -> Cobol.move(f97_DFHPF8, f159_EIBAID, CS);
                case "PF9" -> Cobol.move(f98_DFHPF9, f159_EIBAID, CS);
                case "PF10" -> Cobol.move(f99_DFHPF10, f159_EIBAID, CS);
                case "PF11" -> Cobol.move(f100_DFHPF11, f159_EIBAID, CS);
                case "PF12" -> Cobol.move(f101_DFHPF12, f159_EIBAID, CS);
                case "PF13" -> Cobol.move(f102_DFHPF13, f159_EIBAID, CS);
                case "PF14" -> Cobol.move(f103_DFHPF14, f159_EIBAID, CS);
                case "PF15" -> Cobol.move(f104_DFHPF15, f159_EIBAID, CS);
                case "PF16" -> Cobol.move(f105_DFHPF16, f159_EIBAID, CS);
                case "PF17" -> Cobol.move(f106_DFHPF17, f159_EIBAID, CS);
                case "PF18" -> Cobol.move(f107_DFHPF18, f159_EIBAID, CS);
                case "PF19" -> Cobol.move(f108_DFHPF19, f159_EIBAID, CS);
                case "PF20" -> Cobol.move(f109_DFHPF20, f159_EIBAID, CS);
                case "PF21" -> Cobol.move(f110_DFHPF21, f159_EIBAID, CS);
                case "PF22" -> Cobol.move(f111_DFHPF22, f159_EIBAID, CS);
                case "PF23" -> Cobol.move(f112_DFHPF23, f159_EIBAID, CS);
                case "PF24" -> Cobol.move(f113_DFHPF24, f159_EIBAID, CS);
                default -> { }
            }
            Object ca = task.hasCommarea() ? task.commarea(Object.class) : null;
            int calen = 0;
            if (ca instanceof BnkmenuCommunicationArea x) {
                in_BnkmenuCommunicationArea(x, s_DFHCOMMAREA, 0);
                caBack = () -> fill_BnkmenuCommunicationArea(x, s_DFHCOMMAREA, 0);
                calen = DetCics.eibCalen(task, 1);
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
            Cobol.store(f158_EIBCALEN, BigDecimal.valueOf(calen), false, CS);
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

    public BnkmenuCommunicationArea handleTransaction(String transid, BnkmenuCommunicationArea request) {
        CicsTask.Region region = CicsTask.region();
        CicsTask task = region.transaction(transid, request);
        region.run(task, "BNKMENU", this::runTask);
        return task.returned(BnkmenuCommunicationArea.class);
    }

    public BnkmenuCommunicationArea handleTransaction(String transid, BnkmenuCommunicationArea request, byte[] area) {
        CicsTask.Region region = CicsTask.region();
        CicsTask task = region.transaction(transid, request, area);
        region.run(task, "BNKMENU", this::runTask);
        lastAnswerBytes = task.returnedBytes();
        return task.returned(BnkmenuCommunicationArea.class);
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
            return Cobol.num(f182_GG_RETURN_CODE, CS).intValue();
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
        if ((Cobol.num(f158_EIBCALEN, CS).compareTo(BigDecimal.ZERO) == 0)) {
            // MOVE LOW-VALUE TO BNK1MEO
            Cobol.moveFigurative(Figurative.LOW_VALUES, f47_BNK1MEO, CS);
            // MOVE -1 TO ACTIONL
            Cobol.move(DM1, f29_ACTIONL, CS);
            // SET SEND-ERASE TO TRUE
            f15_SEND_FLAG = "1";
            // PERFORM SEND-MAP
            perform(15, 17);
        } else if ((((Cobol.compare(f159_EIBAID, f87_DFHPA1, CS) == 0 || Cobol.compare(f159_EIBAID, f88_DFHPA2, CS) == 0) || Cobol.compare(f159_EIBAID, f89_DFHPA3, CS) == 0))) {
            // CONTINUE
        } else if (((Cobol.compare(f159_EIBAID, f92_DFHPF3, CS) == 0 || Cobol.compare(f159_EIBAID, f101_DFHPF12, CS) == 0))) {
            // PERFORM SEND-TERMINATION-MSG
            perform(18, 20);
            // EXEC CICS RETURN END-EXEC
            caBack.run();
            task.returnTransid(null, null);
            if (true) throw new Goback();
        } else if ((Cobol.compare(f159_EIBAID, f80_DFHCLEAR, CS) == 0)) {
            // EXEC CICS SEND CONTROL ERASE FREEKB END-EXEC
            task.sendControl(null, "ERASE", "FREEKB");
            Cobol.store(f179_EIBRESP, BigDecimal.valueOf(0), false, CS);
            Cobol.store(f180_EIBRESP2, BigDecimal.valueOf(0), false, CS);
            if (0 != 0) {
                int to = condition(DetCics.condition(0));
                if (to >= 0) return GOTO | to;
            }
            // EXEC CICS RETURN END-EXEC
            caBack.run();
            task.returnTransid(null, null);
            if (true) throw new Goback();
        } else if ((Cobol.compare(f159_EIBAID, f79_DFHENTER, CS) == 0)) {
            // PERFORM PROCESS-MENU-MAP
            perform(3, 5);
        } else if (true) {
            // MOVE LOW-VALUES TO BNK1MEO
            Cobol.moveFigurative(Figurative.LOW_VALUES, f47_BNK1MEO, CS);
            // MOVE 'Invalid key pressed.' TO MESSAGEO
            Cobol.move("Invalid key pressed.", f69_MESSAGEO, CS);
            // MOVE -1 TO ACTIONL
            Cobol.move(DM1, f29_ACTIONL, CS);
            // SET SEND-DATAONLY-ALARM TO TRUE
            f15_SEND_FLAG = "3";
            // PERFORM SEND-MAP
            perform(15, 17);
        }
        // EXEC CICS RETURN TRANSID('OMEN') COMMAREA(COMMUNICATION-AREA) LENGTH(1) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
        int[] rr1 = task.returnTransidResp("OMEN".strip(), out_BnkmenuCommunicationArea(f20_COMMUNICATION_AREA.storage(), f20_COMMUNICATION_AREA.offset()), 1, Cobol.commarea(f20_COMMUNICATION_AREA, 1).bytes);
        if (rr1[0] == 0) { caBack.run(); throw new Goback(); }
        Cobol.store(f179_EIBRESP, BigDecimal.valueOf(rr1[0]), false, CS);
        Cobol.store(f180_EIBRESP2, BigDecimal.valueOf(rr1[1]), false, CS);
        f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(rr1[0]), 8, true, false, CS);
        f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(rr1[1]), 8, true, false, CS);
        // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
        if (!(f2_WS_CICS_RESP == 0L)) {
            // INITIALIZE ABNDINFO-REC
            Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 12, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 20, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 24, 10, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 34, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 42, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 46, 8, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 81, 600, false), CS);
            // MOVE EIBRESP TO ABND-RESPCODE
            Cobol.move(f179_EIBRESP, f145_ABND_RESPCODE, CS);
            // MOVE EIBRESP2 TO ABND-RESP2CODE
            Cobol.move(f180_EIBRESP2, f146_ABND_RESP2CODE, CS);
            // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
            DetCics.putText(f139_ABND_APPLID, task.assignApplid(), CS);
            // MOVE EIBTASKN TO ABND-TASKNO-KEY
            Cobol.move(f154_EIBTASKN, f138_ABND_TASKNO_KEY, CS);
            // MOVE EIBTRNID TO ABND-TRANID
            Cobol.move(f153_EIBTRNID, f140_ABND_TRANID, CS);
            // PERFORM POPULATE-TIME-DATE
            perform(24, 26);
            // MOVE WS-ORIG-DATE TO ABND-DATE
            Cobol.move(f115_WS_ORIG_DATE, f141_ABND_DATE, CS);
            // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
            Cobol.string(f142_ABND_TIME, null, CS, Cobol.StringPart.size(f131_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f132_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f132_WS_TIME_NOW_GRP_MM));
            // MOVE WS-U-TIME TO ABND-UTIME-KEY
            Cobol.move(f114_WS_U_TIME, f137_ABND_UTIME_KEY, CS);
            // MOVE 'HBNK' TO ABND-CODE
            Cobol.move("HBNK", f143_ABND_CODE, CS);
            // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
            DetCics.putText(f144_ABND_PROGRAM, "BNKMENU ", CS);
            // MOVE ZEROS TO ABND-SQLCODE
            Cobol.moveFigurative(Figurative.ZEROS, f147_ABND_SQLCODE, CS);
            // STRING 'A010 - RETURN TRANSID(MENU) FAIL.' DELIMITED BY SIZE, ' EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY S
            Cobol.string(f148_ABND_FREEFORM, null, CS, Cobol.StringPart.size("A010 - RETURN TRANSID(MENU) FAIL.", CS), Cobol.StringPart.size(" EIBRESP=", CS), Cobol.StringPart.size(f145_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f146_ABND_RESP2CODE));
            // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
            Storage cw4 = Cobol.commarea(f135_ABNDINFO_REC, 681);
            AbndprocDfhcommarea ca3 = out_AbndprocDfhcommarea(Cobol.commarea(f135_ABNDINFO_REC, 681), 0);
            String lr2 = task.link(f134_WS_ABEND_PGM.strip(), ca3, 681, cw4.bytes);
            if ("NORMAL".equals(lr2)) {
                if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca3, cw4, 0); }
                Cobol.commareaBack(cw4, f135_ABNDINFO_REC);
            }
            String exit5 = task.abendExit();
            if (exit5 != null) return GOTO | paragraph(exit5);
            if (task.ended()) throw abended();
            Cobol.store(f179_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr2)), false, CS);
            Cobol.store(f180_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
            if (DetCics.resp(lr2) != 0) {
                int to = condition(DetCics.condition(DetCics.resp(lr2)));
                if (to >= 0) return GOTO | to;
            }
            // INITIALIZE WS-FAIL-INFO
            pack_f4_WS_FAIL_INFO();
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 9, 70, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 85, 10, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 102, 10, 0, false, false, false), CS);
            unpack_f4_WS_FAIL_INFO();
            // MOVE 'BNKMENU - A010 - RETURN TRANSID(MENU) FAIL' TO WS-CICS-FAIL-MSG
            f6_WS_CICS_FAIL_MSG = "BNKMENU - A010 - RETURN TRANSID(MENU) FAIL                            ";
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

    /** PROCESS-MENU-MAP. */
    private int p3() {

        return 4;
    }

    /** PMM010. */
    private int p4() {
        // PERFORM RECEIVE-MENU-MAP
        perform(6, 8);
        // PERFORM EDIT-MENU-DATA
        perform(9, 11);
        // IF VALID-DATA
        if (isValidData()) {
            // PERFORM INVOKE-OTHER-TXNS
            perform(12, 14);
        }
        // SET SEND-DATAONLY-ALARM TO TRUE
        f15_SEND_FLAG = "3";
        // PERFORM SEND-MAP
        perform(15, 17);
        return 5;
    }

    /** PMM999. */
    private int p5() {
        // EXIT
        return 6;
    }

    /** RECEIVE-MENU-MAP. */
    private int p6() {

        return 7;
    }

    /** RMM010. */
    private int p7() {
        // EXEC CICS RECEIVE MAP('BNK1ME') MAPSET('BNK1MAI') INTO(BNK1MEI) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
        int[] planned9 = task.planned("RECEIVE-MAP", "BNK1ME");
        java.util.Optional<Bnk1meScreen> received6 = planned9[0] != 0 ? java.util.Optional.empty() : task.receive("BNK1ME", "BNK1MAI", Bnk1meScreen.class);
        int resp8 = planned9[0] != 0 ? planned9[0] : received6.isPresent() ? 0 : 36;
        if (received6.isPresent()) {
            java.util.Arrays.fill(f21_BNK1MEI.storage().bytes, f21_BNK1MEI.offset(), f21_BNK1MEI.offset() + f21_BNK1MEI.length(), (byte) 0);
            java.util.Map<String, String> typed7 = received6.get().screenValues();
            if (typed7.get("COMPANY") != null) {
                DetCics.typed(f28_COMPANYI, f23_COMPANYL, typed7.get("COMPANY"), CS);
            }
            if (typed7.get("ACTION") != null) {
                DetCics.typed(f34_ACTIONI, f29_ACTIONL, typed7.get("ACTION"), CS);
            }
            if (typed7.get("MESSAGE") != null) {
                DetCics.typed(f40_MESSAGEI, f35_MESSAGEL, typed7.get("MESSAGE"), CS);
            }
            if (typed7.get("DUMMY") != null) {
                DetCics.typed(f46_DUMMYI, f41_DUMMYL, typed7.get("DUMMY"), CS);
            }
        }
        Cobol.store(f179_EIBRESP, BigDecimal.valueOf(resp8), false, CS);
        Cobol.store(f180_EIBRESP2, BigDecimal.valueOf(0), false, CS);
        f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(resp8), 8, true, false, CS);
        f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(0), 8, true, false, CS);
        // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
        if (!(f2_WS_CICS_RESP == 0L)) {
            // IF WS-CICS-RESP = DFHRESP(MAPFAIL)
            if (f2_WS_CICS_RESP == 36L) {
                // MOVE LOW-VALUES TO BNK1MEO
                Cobol.moveFigurative(Figurative.LOW_VALUES, f47_BNK1MEO, CS);
                // MOVE -1 TO ACTIONL
                Cobol.move(DM1, f29_ACTIONL, CS);
                // SET SEND-ERASE TO TRUE
                f15_SEND_FLAG = "1";
                // PERFORM SEND-MAP
                perform(15, 17);
            } else {
                // INITIALIZE ABNDINFO-REC
                Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 12, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 20, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 24, 10, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 34, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 42, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 46, 8, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 81, 600, false), CS);
                // MOVE EIBRESP TO ABND-RESPCODE
                Cobol.move(f179_EIBRESP, f145_ABND_RESPCODE, CS);
                // MOVE EIBRESP2 TO ABND-RESP2CODE
                Cobol.move(f180_EIBRESP2, f146_ABND_RESP2CODE, CS);
                // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
                DetCics.putText(f139_ABND_APPLID, task.assignApplid(), CS);
                // MOVE EIBTASKN TO ABND-TASKNO-KEY
                Cobol.move(f154_EIBTASKN, f138_ABND_TASKNO_KEY, CS);
                // MOVE EIBTRNID TO ABND-TRANID
                Cobol.move(f153_EIBTRNID, f140_ABND_TRANID, CS);
                // PERFORM POPULATE-TIME-DATE
                perform(24, 26);
                // MOVE WS-ORIG-DATE TO ABND-DATE
                Cobol.move(f115_WS_ORIG_DATE, f141_ABND_DATE, CS);
                // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
                Cobol.string(f142_ABND_TIME, null, CS, Cobol.StringPart.size(f131_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f132_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f132_WS_TIME_NOW_GRP_MM));
                // MOVE WS-U-TIME TO ABND-UTIME-KEY
                Cobol.move(f114_WS_U_TIME, f137_ABND_UTIME_KEY, CS);
                // MOVE 'HBNK' TO ABND-CODE
                Cobol.move("HBNK", f143_ABND_CODE, CS);
                // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
                DetCics.putText(f144_ABND_PROGRAM, "BNKMENU ", CS);
                // MOVE ZEROS TO ABND-SQLCODE
                Cobol.moveFigurative(Figurative.ZEROS, f147_ABND_SQLCODE, CS);
                // STRING 'RMM010 - RECEIVE MAP FAIL.' DELIMITED BY SIZE, ' EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY SIZE, AB
                Cobol.string(f148_ABND_FREEFORM, null, CS, Cobol.StringPart.size("RMM010  - RECEIVE MAP FAIL.", CS), Cobol.StringPart.size(" EIBRESP=", CS), Cobol.StringPart.size(f145_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f146_ABND_RESP2CODE));
                // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
                Storage cw12 = Cobol.commarea(f135_ABNDINFO_REC, 681);
                AbndprocDfhcommarea ca11 = out_AbndprocDfhcommarea(Cobol.commarea(f135_ABNDINFO_REC, 681), 0);
                String lr10 = task.link(f134_WS_ABEND_PGM.strip(), ca11, 681, cw12.bytes);
                if ("NORMAL".equals(lr10)) {
                    if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca11, cw12, 0); }
                    Cobol.commareaBack(cw12, f135_ABNDINFO_REC);
                }
                String exit13 = task.abendExit();
                if (exit13 != null) return GOTO | paragraph(exit13);
                if (task.ended()) throw abended();
                Cobol.store(f179_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr10)), false, CS);
                Cobol.store(f180_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
                if (DetCics.resp(lr10) != 0) {
                    int to = condition(DetCics.condition(DetCics.resp(lr10)));
                    if (to >= 0) return GOTO | to;
                }
                // INITIALIZE WS-FAIL-INFO
                pack_f4_WS_FAIL_INFO();
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 9, 70, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 85, 10, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 102, 10, 0, false, false, false), CS);
                unpack_f4_WS_FAIL_INFO();
                // MOVE 'BNKMENU - RMM010 - RECEIVE MAP FAIL' TO WS-CICS-FAIL-MSG
                f6_WS_CICS_FAIL_MSG = "BNKMENU - RMM010 - RECEIVE MAP FAIL                                   ";
                // MOVE WS-CICS-RESP TO WS-CICS-RESP-DISP
                Cobol.move(BigDecimal.valueOf(f2_WS_CICS_RESP), f8_WS_CICS_RESP_DISP, CS);
                // MOVE WS-CICS-RESP2 TO WS-CICS-RESP2-DISP
                Cobol.move(BigDecimal.valueOf(f3_WS_CICS_RESP2), f10_WS_CICS_RESP2_DISP, CS);
                // PERFORM ABEND-THIS-TASK
                perform(21, 23);
            }
        }
        return 8;
    }

    /** RMM999. */
    private int p8() {
        // EXIT
        return 9;
    }

    /** EDIT-MENU-DATA. */
    private int p9() {

        return 10;
    }

    /** EMD010. */
    private int p10() {
        // IF ACTIONI NOT = '1' AND ACTIONI NOT = '2' AND ACTIONI NOT = '3' AND ACTIONI NOT = '4' AND ACTIONI NOT = '5' AND ACTIONI NOT = '6' AND ACTIONI NOT = '
        if ((((((((!(Cobol.compare(f34_ACTIONI, "1", CS) == 0) && !(Cobol.compare(f34_ACTIONI, "2", CS) == 0)) && !(Cobol.compare(f34_ACTIONI, "3", CS) == 0)) && !(Cobol.compare(f34_ACTIONI, "4", CS) == 0)) && !(Cobol.compare(f34_ACTIONI, "5", CS) == 0)) && !(Cobol.compare(f34_ACTIONI, "6", CS) == 0)) && !(Cobol.compare(f34_ACTIONI, "7", CS) == 0)) && !(Cobol.compare(f34_ACTIONI, "A", CS) == 0))) {
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f69_MESSAGEO, CS);
            // MOVE 'You must enter a valid value (1-7 or A).' TO MESSAGEO
            Cobol.move("You must enter a valid value (1-7 or A).", f69_MESSAGEO, CS);
            // MOVE 'N' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "N";
        } else {
            // MOVE ACTIONI TO ACTION-ALPHA
            pack_f16_ACTION_ALPHA();
            Cobol.move(f34_ACTIONI, f16_ACTION_ALPHA, CS);
            unpack_f16_ACTION_ALPHA();
        }
        return 11;
    }

    /** EMD999. */
    private int p11() {
        // EXIT
        return 12;
    }

    /** INVOKE-OTHER-TXNS. */
    private int p12() {

        return 13;
    }

    /** IOT010. */
    private int p13() {
        // IF ACTIONI = '1'
        if (Cobol.compare(f34_ACTIONI, "1", CS) == 0) {
            // EXEC CICS RETURN TRANSID('ODCS') IMMEDIATE RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
            int[] rr14 = task.returnImmediate("ODCS".strip(), null, null);
            if (rr14[0] == 0) { caBack.run(); throw new Goback(); }
            Cobol.store(f179_EIBRESP, BigDecimal.valueOf(rr14[0]), false, CS);
            Cobol.store(f180_EIBRESP2, BigDecimal.valueOf(rr14[1]), false, CS);
            f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(rr14[0]), 8, true, false, CS);
            f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(rr14[1]), 8, true, false, CS);
            // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
            if (!(f2_WS_CICS_RESP == 0L)) {
                // INITIALIZE ABNDINFO-REC
                Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 12, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 20, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 24, 10, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 34, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 42, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 46, 8, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 81, 600, false), CS);
                // MOVE EIBRESP TO ABND-RESPCODE
                Cobol.move(f179_EIBRESP, f145_ABND_RESPCODE, CS);
                // MOVE EIBRESP2 TO ABND-RESP2CODE
                Cobol.move(f180_EIBRESP2, f146_ABND_RESP2CODE, CS);
                // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
                DetCics.putText(f139_ABND_APPLID, task.assignApplid(), CS);
                // MOVE EIBTASKN TO ABND-TASKNO-KEY
                Cobol.move(f154_EIBTASKN, f138_ABND_TASKNO_KEY, CS);
                // MOVE EIBTRNID TO ABND-TRANID
                Cobol.move(f153_EIBTRNID, f140_ABND_TRANID, CS);
                // PERFORM POPULATE-TIME-DATE
                perform(24, 26);
                // MOVE WS-ORIG-DATE TO ABND-DATE
                Cobol.move(f115_WS_ORIG_DATE, f141_ABND_DATE, CS);
                // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
                Cobol.string(f142_ABND_TIME, null, CS, Cobol.StringPart.size(f131_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f132_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f132_WS_TIME_NOW_GRP_MM));
                // MOVE WS-U-TIME TO ABND-UTIME-KEY
                Cobol.move(f114_WS_U_TIME, f137_ABND_UTIME_KEY, CS);
                // MOVE 'HBNK' TO ABND-CODE
                Cobol.move("HBNK", f143_ABND_CODE, CS);
                // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
                DetCics.putText(f144_ABND_PROGRAM, "BNKMENU ", CS);
                // MOVE ZEROS TO ABND-SQLCODE
                Cobol.moveFigurative(Figurative.ZEROS, f147_ABND_SQLCODE, CS);
                // STRING 'IOT010 - RETURN TRANSID(ODCS) FAIL.' DELIMITED BY SIZE, ' EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY
                Cobol.string(f148_ABND_FREEFORM, null, CS, Cobol.StringPart.size("IOT010 - RETURN TRANSID(ODCS) FAIL.", CS), Cobol.StringPart.size(" EIBRESP=", CS), Cobol.StringPart.size(f145_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f146_ABND_RESP2CODE));
                // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
                Storage cw17 = Cobol.commarea(f135_ABNDINFO_REC, 681);
                AbndprocDfhcommarea ca16 = out_AbndprocDfhcommarea(Cobol.commarea(f135_ABNDINFO_REC, 681), 0);
                String lr15 = task.link(f134_WS_ABEND_PGM.strip(), ca16, 681, cw17.bytes);
                if ("NORMAL".equals(lr15)) {
                    if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca16, cw17, 0); }
                    Cobol.commareaBack(cw17, f135_ABNDINFO_REC);
                }
                String exit18 = task.abendExit();
                if (exit18 != null) return GOTO | paragraph(exit18);
                if (task.ended()) throw abended();
                Cobol.store(f179_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr15)), false, CS);
                Cobol.store(f180_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
                if (DetCics.resp(lr15) != 0) {
                    int to = condition(DetCics.condition(DetCics.resp(lr15)));
                    if (to >= 0) return GOTO | to;
                }
                // INITIALIZE WS-FAIL-INFO
                pack_f4_WS_FAIL_INFO();
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 9, 70, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 85, 10, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 102, 10, 0, false, false, false), CS);
                unpack_f4_WS_FAIL_INFO();
                // MOVE 'BNKMENU - IOT010 - RETURN TRANSID(ODCS) FAIL' TO WS-CICS-FAIL-MSG
                f6_WS_CICS_FAIL_MSG = "BNKMENU - IOT010 - RETURN TRANSID(ODCS) FAIL                          ";
                // MOVE WS-CICS-RESP TO WS-CICS-RESP-DISP
                Cobol.move(BigDecimal.valueOf(f2_WS_CICS_RESP), f8_WS_CICS_RESP_DISP, CS);
                // MOVE WS-CICS-RESP2 TO WS-CICS-RESP2-DISP
                Cobol.move(BigDecimal.valueOf(f3_WS_CICS_RESP2), f10_WS_CICS_RESP2_DISP, CS);
                // PERFORM ABEND-THIS-TASK
                perform(21, 23);
            }
        }
        // IF ACTIONI = '2'
        if (Cobol.compare(f34_ACTIONI, "2", CS) == 0) {
            // EXEC CICS RETURN TRANSID('ODAC') IMMEDIATE RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
            int[] rr19 = task.returnImmediate("ODAC".strip(), null, null);
            if (rr19[0] == 0) { caBack.run(); throw new Goback(); }
            Cobol.store(f179_EIBRESP, BigDecimal.valueOf(rr19[0]), false, CS);
            Cobol.store(f180_EIBRESP2, BigDecimal.valueOf(rr19[1]), false, CS);
            f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(rr19[0]), 8, true, false, CS);
            f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(rr19[1]), 8, true, false, CS);
            // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
            if (!(f2_WS_CICS_RESP == 0L)) {
                // INITIALIZE ABNDINFO-REC
                Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 12, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 20, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 24, 10, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 34, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 42, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 46, 8, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 81, 600, false), CS);
                // MOVE EIBRESP TO ABND-RESPCODE
                Cobol.move(f179_EIBRESP, f145_ABND_RESPCODE, CS);
                // MOVE EIBRESP2 TO ABND-RESP2CODE
                Cobol.move(f180_EIBRESP2, f146_ABND_RESP2CODE, CS);
                // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
                DetCics.putText(f139_ABND_APPLID, task.assignApplid(), CS);
                // MOVE EIBTASKN TO ABND-TASKNO-KEY
                Cobol.move(f154_EIBTASKN, f138_ABND_TASKNO_KEY, CS);
                // MOVE EIBTRNID TO ABND-TRANID
                Cobol.move(f153_EIBTRNID, f140_ABND_TRANID, CS);
                // PERFORM POPULATE-TIME-DATE
                perform(24, 26);
                // MOVE WS-ORIG-DATE TO ABND-DATE
                Cobol.move(f115_WS_ORIG_DATE, f141_ABND_DATE, CS);
                // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
                Cobol.string(f142_ABND_TIME, null, CS, Cobol.StringPart.size(f131_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f132_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f132_WS_TIME_NOW_GRP_MM));
                // MOVE WS-U-TIME TO ABND-UTIME-KEY
                Cobol.move(f114_WS_U_TIME, f137_ABND_UTIME_KEY, CS);
                // MOVE 'HBNK' TO ABND-CODE
                Cobol.move("HBNK", f143_ABND_CODE, CS);
                // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
                DetCics.putText(f144_ABND_PROGRAM, "BNKMENU ", CS);
                // MOVE ZEROS TO ABND-SQLCODE
                Cobol.moveFigurative(Figurative.ZEROS, f147_ABND_SQLCODE, CS);
                // STRING 'IOT010 - RETURN TRANSID(ODAC) FAIL.' DELIMITED BY SIZE, ' EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY
                Cobol.string(f148_ABND_FREEFORM, null, CS, Cobol.StringPart.size("IOT010 - RETURN TRANSID(ODAC) FAIL.", CS), Cobol.StringPart.size(" EIBRESP=", CS), Cobol.StringPart.size(f145_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f146_ABND_RESP2CODE));
                // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
                Storage cw22 = Cobol.commarea(f135_ABNDINFO_REC, 681);
                AbndprocDfhcommarea ca21 = out_AbndprocDfhcommarea(Cobol.commarea(f135_ABNDINFO_REC, 681), 0);
                String lr20 = task.link(f134_WS_ABEND_PGM.strip(), ca21, 681, cw22.bytes);
                if ("NORMAL".equals(lr20)) {
                    if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca21, cw22, 0); }
                    Cobol.commareaBack(cw22, f135_ABNDINFO_REC);
                }
                String exit23 = task.abendExit();
                if (exit23 != null) return GOTO | paragraph(exit23);
                if (task.ended()) throw abended();
                Cobol.store(f179_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr20)), false, CS);
                Cobol.store(f180_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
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
                // MOVE 'BNKMENU - IOT010 - RETURN TRANSID(ODAC) FAIL' TO WS-CICS-FAIL-MSG
                f6_WS_CICS_FAIL_MSG = "BNKMENU - IOT010 - RETURN TRANSID(ODAC) FAIL                          ";
                // MOVE WS-CICS-RESP TO WS-CICS-RESP-DISP
                Cobol.move(BigDecimal.valueOf(f2_WS_CICS_RESP), f8_WS_CICS_RESP_DISP, CS);
                // MOVE WS-CICS-RESP2 TO WS-CICS-RESP2-DISP
                Cobol.move(BigDecimal.valueOf(f3_WS_CICS_RESP2), f10_WS_CICS_RESP2_DISP, CS);
                // PERFORM ABEND-THIS-TASK
                perform(21, 23);
            }
        }
        // IF ACTIONI = '3'
        if (Cobol.compare(f34_ACTIONI, "3", CS) == 0) {
            // EXEC CICS RETURN TRANSID('OCCS') IMMEDIATE RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
            int[] rr24 = task.returnImmediate("OCCS".strip(), null, null);
            if (rr24[0] == 0) { caBack.run(); throw new Goback(); }
            Cobol.store(f179_EIBRESP, BigDecimal.valueOf(rr24[0]), false, CS);
            Cobol.store(f180_EIBRESP2, BigDecimal.valueOf(rr24[1]), false, CS);
            f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(rr24[0]), 8, true, false, CS);
            f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(rr24[1]), 8, true, false, CS);
            // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
            if (!(f2_WS_CICS_RESP == 0L)) {
                // INITIALIZE ABNDINFO-REC
                Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 12, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 20, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 24, 10, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 34, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 42, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 46, 8, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 81, 600, false), CS);
                // MOVE EIBRESP TO ABND-RESPCODE
                Cobol.move(f179_EIBRESP, f145_ABND_RESPCODE, CS);
                // MOVE EIBRESP2 TO ABND-RESP2CODE
                Cobol.move(f180_EIBRESP2, f146_ABND_RESP2CODE, CS);
                // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
                DetCics.putText(f139_ABND_APPLID, task.assignApplid(), CS);
                // MOVE EIBTASKN TO ABND-TASKNO-KEY
                Cobol.move(f154_EIBTASKN, f138_ABND_TASKNO_KEY, CS);
                // MOVE EIBTRNID TO ABND-TRANID
                Cobol.move(f153_EIBTRNID, f140_ABND_TRANID, CS);
                // PERFORM POPULATE-TIME-DATE
                perform(24, 26);
                // MOVE WS-ORIG-DATE TO ABND-DATE
                Cobol.move(f115_WS_ORIG_DATE, f141_ABND_DATE, CS);
                // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
                Cobol.string(f142_ABND_TIME, null, CS, Cobol.StringPart.size(f131_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f132_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f132_WS_TIME_NOW_GRP_MM));
                // MOVE WS-U-TIME TO ABND-UTIME-KEY
                Cobol.move(f114_WS_U_TIME, f137_ABND_UTIME_KEY, CS);
                // MOVE 'HBNK' TO ABND-CODE
                Cobol.move("HBNK", f143_ABND_CODE, CS);
                // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
                DetCics.putText(f144_ABND_PROGRAM, "BNKMENU ", CS);
                // MOVE ZEROS TO ABND-SQLCODE
                Cobol.moveFigurative(Figurative.ZEROS, f147_ABND_SQLCODE, CS);
                // STRING 'IOT010 - RETURN TRANSID(OCCS) FAIL.' DELIMITED BY SIZE, ' EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY
                Cobol.string(f148_ABND_FREEFORM, null, CS, Cobol.StringPart.size("IOT010 - RETURN TRANSID(OCCS) FAIL.", CS), Cobol.StringPart.size(" EIBRESP=", CS), Cobol.StringPart.size(f145_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f146_ABND_RESP2CODE));
                // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
                Storage cw27 = Cobol.commarea(f135_ABNDINFO_REC, 681);
                AbndprocDfhcommarea ca26 = out_AbndprocDfhcommarea(Cobol.commarea(f135_ABNDINFO_REC, 681), 0);
                String lr25 = task.link(f134_WS_ABEND_PGM.strip(), ca26, 681, cw27.bytes);
                if ("NORMAL".equals(lr25)) {
                    if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca26, cw27, 0); }
                    Cobol.commareaBack(cw27, f135_ABNDINFO_REC);
                }
                String exit28 = task.abendExit();
                if (exit28 != null) return GOTO | paragraph(exit28);
                if (task.ended()) throw abended();
                Cobol.store(f179_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr25)), false, CS);
                Cobol.store(f180_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
                if (DetCics.resp(lr25) != 0) {
                    int to = condition(DetCics.condition(DetCics.resp(lr25)));
                    if (to >= 0) return GOTO | to;
                }
                // INITIALIZE WS-FAIL-INFO
                pack_f4_WS_FAIL_INFO();
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 9, 70, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 85, 10, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 102, 10, 0, false, false, false), CS);
                unpack_f4_WS_FAIL_INFO();
                // MOVE 'BNKMENU - IOT010 - RETURN TRANSID(OCCS) FAIL' TO WS-CICS-FAIL-MSG
                f6_WS_CICS_FAIL_MSG = "BNKMENU - IOT010 - RETURN TRANSID(OCCS) FAIL                          ";
                // MOVE WS-CICS-RESP TO WS-CICS-RESP-DISP
                Cobol.move(BigDecimal.valueOf(f2_WS_CICS_RESP), f8_WS_CICS_RESP_DISP, CS);
                // MOVE WS-CICS-RESP2 TO WS-CICS-RESP2-DISP
                Cobol.move(BigDecimal.valueOf(f3_WS_CICS_RESP2), f10_WS_CICS_RESP2_DISP, CS);
                // PERFORM ABEND-THIS-TASK
                perform(21, 23);
            }
        }
        // IF ACTIONI = '4'
        if (Cobol.compare(f34_ACTIONI, "4", CS) == 0) {
            // EXEC CICS RETURN TRANSID('OCAC') IMMEDIATE RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
            int[] rr29 = task.returnImmediate("OCAC".strip(), null, null);
            if (rr29[0] == 0) { caBack.run(); throw new Goback(); }
            Cobol.store(f179_EIBRESP, BigDecimal.valueOf(rr29[0]), false, CS);
            Cobol.store(f180_EIBRESP2, BigDecimal.valueOf(rr29[1]), false, CS);
            f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(rr29[0]), 8, true, false, CS);
            f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(rr29[1]), 8, true, false, CS);
            // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
            if (!(f2_WS_CICS_RESP == 0L)) {
                // INITIALIZE ABNDINFO-REC
                Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 12, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 20, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 24, 10, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 34, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 42, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 46, 8, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 81, 600, false), CS);
                // MOVE EIBRESP TO ABND-RESPCODE
                Cobol.move(f179_EIBRESP, f145_ABND_RESPCODE, CS);
                // MOVE EIBRESP2 TO ABND-RESP2CODE
                Cobol.move(f180_EIBRESP2, f146_ABND_RESP2CODE, CS);
                // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
                DetCics.putText(f139_ABND_APPLID, task.assignApplid(), CS);
                // MOVE EIBTASKN TO ABND-TASKNO-KEY
                Cobol.move(f154_EIBTASKN, f138_ABND_TASKNO_KEY, CS);
                // MOVE EIBTRNID TO ABND-TRANID
                Cobol.move(f153_EIBTRNID, f140_ABND_TRANID, CS);
                // PERFORM POPULATE-TIME-DATE
                perform(24, 26);
                // MOVE WS-ORIG-DATE TO ABND-DATE
                Cobol.move(f115_WS_ORIG_DATE, f141_ABND_DATE, CS);
                // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
                Cobol.string(f142_ABND_TIME, null, CS, Cobol.StringPart.size(f131_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f132_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f132_WS_TIME_NOW_GRP_MM));
                // MOVE WS-U-TIME TO ABND-UTIME-KEY
                Cobol.move(f114_WS_U_TIME, f137_ABND_UTIME_KEY, CS);
                // MOVE 'HBNK' TO ABND-CODE
                Cobol.move("HBNK", f143_ABND_CODE, CS);
                // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
                DetCics.putText(f144_ABND_PROGRAM, "BNKMENU ", CS);
                // MOVE ZEROS TO ABND-SQLCODE
                Cobol.moveFigurative(Figurative.ZEROS, f147_ABND_SQLCODE, CS);
                // STRING 'IOT010 - RETURN TRANSID(OCAC) FAIL.' DELIMITED BY SIZE, ' EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY
                Cobol.string(f148_ABND_FREEFORM, null, CS, Cobol.StringPart.size("IOT010 - RETURN TRANSID(OCAC) FAIL.", CS), Cobol.StringPart.size(" EIBRESP=", CS), Cobol.StringPart.size(f145_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f146_ABND_RESP2CODE));
                // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
                Storage cw32 = Cobol.commarea(f135_ABNDINFO_REC, 681);
                AbndprocDfhcommarea ca31 = out_AbndprocDfhcommarea(Cobol.commarea(f135_ABNDINFO_REC, 681), 0);
                String lr30 = task.link(f134_WS_ABEND_PGM.strip(), ca31, 681, cw32.bytes);
                if ("NORMAL".equals(lr30)) {
                    if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca31, cw32, 0); }
                    Cobol.commareaBack(cw32, f135_ABNDINFO_REC);
                }
                String exit33 = task.abendExit();
                if (exit33 != null) return GOTO | paragraph(exit33);
                if (task.ended()) throw abended();
                Cobol.store(f179_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr30)), false, CS);
                Cobol.store(f180_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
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
                // MOVE 'BNKMENU - IOT010 - RETURN TRANSID(OCAC) FAIL' TO WS-CICS-FAIL-MSG
                f6_WS_CICS_FAIL_MSG = "BNKMENU - IOT010 - RETURN TRANSID(OCAC) FAIL                          ";
                // MOVE WS-CICS-RESP TO WS-CICS-RESP-DISP
                Cobol.move(BigDecimal.valueOf(f2_WS_CICS_RESP), f8_WS_CICS_RESP_DISP, CS);
                // MOVE WS-CICS-RESP2 TO WS-CICS-RESP2-DISP
                Cobol.move(BigDecimal.valueOf(f3_WS_CICS_RESP2), f10_WS_CICS_RESP2_DISP, CS);
                // PERFORM ABEND-THIS-TASK
                perform(21, 23);
            }
        }
        // IF ACTIONI = '5'
        if (Cobol.compare(f34_ACTIONI, "5", CS) == 0) {
            // EXEC CICS RETURN TRANSID('OUAC') IMMEDIATE RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
            int[] rr34 = task.returnImmediate("OUAC".strip(), null, null);
            if (rr34[0] == 0) { caBack.run(); throw new Goback(); }
            Cobol.store(f179_EIBRESP, BigDecimal.valueOf(rr34[0]), false, CS);
            Cobol.store(f180_EIBRESP2, BigDecimal.valueOf(rr34[1]), false, CS);
            f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(rr34[0]), 8, true, false, CS);
            f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(rr34[1]), 8, true, false, CS);
            // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
            if (!(f2_WS_CICS_RESP == 0L)) {
                // INITIALIZE ABNDINFO-REC
                Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 12, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 20, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 24, 10, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 34, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 42, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 46, 8, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 81, 600, false), CS);
                // MOVE EIBRESP TO ABND-RESPCODE
                Cobol.move(f179_EIBRESP, f145_ABND_RESPCODE, CS);
                // MOVE EIBRESP2 TO ABND-RESP2CODE
                Cobol.move(f180_EIBRESP2, f146_ABND_RESP2CODE, CS);
                // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
                DetCics.putText(f139_ABND_APPLID, task.assignApplid(), CS);
                // MOVE EIBTASKN TO ABND-TASKNO-KEY
                Cobol.move(f154_EIBTASKN, f138_ABND_TASKNO_KEY, CS);
                // MOVE EIBTRNID TO ABND-TRANID
                Cobol.move(f153_EIBTRNID, f140_ABND_TRANID, CS);
                // PERFORM POPULATE-TIME-DATE
                perform(24, 26);
                // MOVE WS-ORIG-DATE TO ABND-DATE
                Cobol.move(f115_WS_ORIG_DATE, f141_ABND_DATE, CS);
                // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
                Cobol.string(f142_ABND_TIME, null, CS, Cobol.StringPart.size(f131_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f132_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f132_WS_TIME_NOW_GRP_MM));
                // MOVE WS-U-TIME TO ABND-UTIME-KEY
                Cobol.move(f114_WS_U_TIME, f137_ABND_UTIME_KEY, CS);
                // MOVE 'HBNK' TO ABND-CODE
                Cobol.move("HBNK", f143_ABND_CODE, CS);
                // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
                DetCics.putText(f144_ABND_PROGRAM, "BNKMENU ", CS);
                // MOVE ZEROS TO ABND-SQLCODE
                Cobol.moveFigurative(Figurative.ZEROS, f147_ABND_SQLCODE, CS);
                // STRING 'IOT010 - RETURN TRANSID(OUAC) FAIL.' DELIMITED BY SIZE, ' EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY
                Cobol.string(f148_ABND_FREEFORM, null, CS, Cobol.StringPart.size("IOT010 - RETURN TRANSID(OUAC) FAIL.", CS), Cobol.StringPart.size(" EIBRESP=", CS), Cobol.StringPart.size(f145_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f146_ABND_RESP2CODE));
                // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
                Storage cw37 = Cobol.commarea(f135_ABNDINFO_REC, 681);
                AbndprocDfhcommarea ca36 = out_AbndprocDfhcommarea(Cobol.commarea(f135_ABNDINFO_REC, 681), 0);
                String lr35 = task.link(f134_WS_ABEND_PGM.strip(), ca36, 681, cw37.bytes);
                if ("NORMAL".equals(lr35)) {
                    if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca36, cw37, 0); }
                    Cobol.commareaBack(cw37, f135_ABNDINFO_REC);
                }
                String exit38 = task.abendExit();
                if (exit38 != null) return GOTO | paragraph(exit38);
                if (task.ended()) throw abended();
                Cobol.store(f179_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr35)), false, CS);
                Cobol.store(f180_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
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
                // MOVE 'BNKMENU - IOT010 - RETURN TRANSID(OUAC) FAIL' TO WS-CICS-FAIL-MSG
                f6_WS_CICS_FAIL_MSG = "BNKMENU - IOT010 - RETURN TRANSID(OUAC) FAIL                          ";
                // MOVE WS-CICS-RESP TO WS-CICS-RESP-DISP
                Cobol.move(BigDecimal.valueOf(f2_WS_CICS_RESP), f8_WS_CICS_RESP_DISP, CS);
                // MOVE WS-CICS-RESP2 TO WS-CICS-RESP2-DISP
                Cobol.move(BigDecimal.valueOf(f3_WS_CICS_RESP2), f10_WS_CICS_RESP2_DISP, CS);
                // PERFORM ABEND-THIS-TASK
                perform(21, 23);
            }
        }
        // IF ACTIONI = '6'
        if (Cobol.compare(f34_ACTIONI, "6", CS) == 0) {
            // EXEC CICS RETURN TRANSID('OCRA') IMMEDIATE RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
            int[] rr39 = task.returnImmediate("OCRA".strip(), null, null);
            if (rr39[0] == 0) { caBack.run(); throw new Goback(); }
            Cobol.store(f179_EIBRESP, BigDecimal.valueOf(rr39[0]), false, CS);
            Cobol.store(f180_EIBRESP2, BigDecimal.valueOf(rr39[1]), false, CS);
            f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(rr39[0]), 8, true, false, CS);
            f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(rr39[1]), 8, true, false, CS);
            // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
            if (!(f2_WS_CICS_RESP == 0L)) {
                // INITIALIZE ABNDINFO-REC
                Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 12, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 20, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 24, 10, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 34, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 42, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 46, 8, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 81, 600, false), CS);
                // MOVE EIBRESP TO ABND-RESPCODE
                Cobol.move(f179_EIBRESP, f145_ABND_RESPCODE, CS);
                // MOVE EIBRESP2 TO ABND-RESP2CODE
                Cobol.move(f180_EIBRESP2, f146_ABND_RESP2CODE, CS);
                // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
                DetCics.putText(f139_ABND_APPLID, task.assignApplid(), CS);
                // MOVE EIBTASKN TO ABND-TASKNO-KEY
                Cobol.move(f154_EIBTASKN, f138_ABND_TASKNO_KEY, CS);
                // MOVE EIBTRNID TO ABND-TRANID
                Cobol.move(f153_EIBTRNID, f140_ABND_TRANID, CS);
                // PERFORM POPULATE-TIME-DATE
                perform(24, 26);
                // MOVE WS-ORIG-DATE TO ABND-DATE
                Cobol.move(f115_WS_ORIG_DATE, f141_ABND_DATE, CS);
                // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
                Cobol.string(f142_ABND_TIME, null, CS, Cobol.StringPart.size(f131_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f132_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f132_WS_TIME_NOW_GRP_MM));
                // MOVE WS-U-TIME TO ABND-UTIME-KEY
                Cobol.move(f114_WS_U_TIME, f137_ABND_UTIME_KEY, CS);
                // MOVE 'HBNK' TO ABND-CODE
                Cobol.move("HBNK", f143_ABND_CODE, CS);
                // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
                DetCics.putText(f144_ABND_PROGRAM, "BNKMENU ", CS);
                // MOVE ZEROS TO ABND-SQLCODE
                Cobol.moveFigurative(Figurative.ZEROS, f147_ABND_SQLCODE, CS);
                // STRING 'IOT010 - RETURN TRANSID(OCRA) FAIL.' DELIMITED BY SIZE, ' EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY
                Cobol.string(f148_ABND_FREEFORM, null, CS, Cobol.StringPart.size("IOT010 - RETURN TRANSID(OCRA) FAIL.", CS), Cobol.StringPart.size(" EIBRESP=", CS), Cobol.StringPart.size(f145_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f146_ABND_RESP2CODE));
                // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
                Storage cw42 = Cobol.commarea(f135_ABNDINFO_REC, 681);
                AbndprocDfhcommarea ca41 = out_AbndprocDfhcommarea(Cobol.commarea(f135_ABNDINFO_REC, 681), 0);
                String lr40 = task.link(f134_WS_ABEND_PGM.strip(), ca41, 681, cw42.bytes);
                if ("NORMAL".equals(lr40)) {
                    if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca41, cw42, 0); }
                    Cobol.commareaBack(cw42, f135_ABNDINFO_REC);
                }
                String exit43 = task.abendExit();
                if (exit43 != null) return GOTO | paragraph(exit43);
                if (task.ended()) throw abended();
                Cobol.store(f179_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr40)), false, CS);
                Cobol.store(f180_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
                if (DetCics.resp(lr40) != 0) {
                    int to = condition(DetCics.condition(DetCics.resp(lr40)));
                    if (to >= 0) return GOTO | to;
                }
                // INITIALIZE WS-FAIL-INFO
                pack_f4_WS_FAIL_INFO();
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 9, 70, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 85, 10, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 102, 10, 0, false, false, false), CS);
                unpack_f4_WS_FAIL_INFO();
                // MOVE 'BNKMENU - IOT010 - RETURN TRANSID(OCRA) FAIL' TO WS-CICS-FAIL-MSG
                f6_WS_CICS_FAIL_MSG = "BNKMENU - IOT010 - RETURN TRANSID(OCRA) FAIL                          ";
                // MOVE WS-CICS-RESP TO WS-CICS-RESP-DISP
                Cobol.move(BigDecimal.valueOf(f2_WS_CICS_RESP), f8_WS_CICS_RESP_DISP, CS);
                // MOVE WS-CICS-RESP2 TO WS-CICS-RESP2-DISP
                Cobol.move(BigDecimal.valueOf(f3_WS_CICS_RESP2), f10_WS_CICS_RESP2_DISP, CS);
                // PERFORM ABEND-THIS-TASK
                perform(21, 23);
            }
        }
        // IF ACTIONI = '7'
        if (Cobol.compare(f34_ACTIONI, "7", CS) == 0) {
            // EXEC CICS RETURN TRANSID('OTFN') IMMEDIATE RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
            int[] rr44 = task.returnImmediate("OTFN".strip(), null, null);
            if (rr44[0] == 0) { caBack.run(); throw new Goback(); }
            Cobol.store(f179_EIBRESP, BigDecimal.valueOf(rr44[0]), false, CS);
            Cobol.store(f180_EIBRESP2, BigDecimal.valueOf(rr44[1]), false, CS);
            f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(rr44[0]), 8, true, false, CS);
            f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(rr44[1]), 8, true, false, CS);
            // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
            if (!(f2_WS_CICS_RESP == 0L)) {
                // INITIALIZE ABNDINFO-REC
                Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 12, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 20, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 24, 10, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 34, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 42, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 46, 8, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 81, 600, false), CS);
                // MOVE EIBRESP TO ABND-RESPCODE
                Cobol.move(f179_EIBRESP, f145_ABND_RESPCODE, CS);
                // MOVE EIBRESP2 TO ABND-RESP2CODE
                Cobol.move(f180_EIBRESP2, f146_ABND_RESP2CODE, CS);
                // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
                DetCics.putText(f139_ABND_APPLID, task.assignApplid(), CS);
                // MOVE EIBTASKN TO ABND-TASKNO-KEY
                Cobol.move(f154_EIBTASKN, f138_ABND_TASKNO_KEY, CS);
                // MOVE EIBTRNID TO ABND-TRANID
                Cobol.move(f153_EIBTRNID, f140_ABND_TRANID, CS);
                // PERFORM POPULATE-TIME-DATE
                perform(24, 26);
                // MOVE WS-ORIG-DATE TO ABND-DATE
                Cobol.move(f115_WS_ORIG_DATE, f141_ABND_DATE, CS);
                // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
                Cobol.string(f142_ABND_TIME, null, CS, Cobol.StringPart.size(f131_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f132_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f132_WS_TIME_NOW_GRP_MM));
                // MOVE WS-U-TIME TO ABND-UTIME-KEY
                Cobol.move(f114_WS_U_TIME, f137_ABND_UTIME_KEY, CS);
                // MOVE 'HBNK' TO ABND-CODE
                Cobol.move("HBNK", f143_ABND_CODE, CS);
                // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
                DetCics.putText(f144_ABND_PROGRAM, "BNKMENU ", CS);
                // MOVE ZEROS TO ABND-SQLCODE
                Cobol.moveFigurative(Figurative.ZEROS, f147_ABND_SQLCODE, CS);
                // STRING 'IOT010 - RETURN TRANSID(OTFN) FAIL.' DELIMITED BY SIZE, ' EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY
                Cobol.string(f148_ABND_FREEFORM, null, CS, Cobol.StringPart.size("IOT010 - RETURN TRANSID(OTFN) FAIL.", CS), Cobol.StringPart.size(" EIBRESP=", CS), Cobol.StringPart.size(f145_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f146_ABND_RESP2CODE));
                // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
                Storage cw47 = Cobol.commarea(f135_ABNDINFO_REC, 681);
                AbndprocDfhcommarea ca46 = out_AbndprocDfhcommarea(Cobol.commarea(f135_ABNDINFO_REC, 681), 0);
                String lr45 = task.link(f134_WS_ABEND_PGM.strip(), ca46, 681, cw47.bytes);
                if ("NORMAL".equals(lr45)) {
                    if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca46, cw47, 0); }
                    Cobol.commareaBack(cw47, f135_ABNDINFO_REC);
                }
                String exit48 = task.abendExit();
                if (exit48 != null) return GOTO | paragraph(exit48);
                if (task.ended()) throw abended();
                Cobol.store(f179_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr45)), false, CS);
                Cobol.store(f180_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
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
                // MOVE 'BNKMENU - IOT010 - RETURN TRANSID(OTFN) FAIL' TO WS-CICS-FAIL-MSG
                f6_WS_CICS_FAIL_MSG = "BNKMENU - IOT010 - RETURN TRANSID(OTFN) FAIL                          ";
                // MOVE WS-CICS-RESP TO WS-CICS-RESP-DISP
                Cobol.move(BigDecimal.valueOf(f2_WS_CICS_RESP), f8_WS_CICS_RESP_DISP, CS);
                // MOVE WS-CICS-RESP2 TO WS-CICS-RESP2-DISP
                Cobol.move(BigDecimal.valueOf(f3_WS_CICS_RESP2), f10_WS_CICS_RESP2_DISP, CS);
                // PERFORM ABEND-THIS-TASK
                perform(21, 23);
            }
        }
        // IF ACTIONI = 'A'
        if (Cobol.compare(f34_ACTIONI, "A", CS) == 0) {
            // EXEC CICS RETURN TRANSID('OCCA') IMMEDIATE RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
            int[] rr49 = task.returnImmediate("OCCA".strip(), null, null);
            if (rr49[0] == 0) { caBack.run(); throw new Goback(); }
            Cobol.store(f179_EIBRESP, BigDecimal.valueOf(rr49[0]), false, CS);
            Cobol.store(f180_EIBRESP2, BigDecimal.valueOf(rr49[1]), false, CS);
            f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(rr49[0]), 8, true, false, CS);
            f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(rr49[1]), 8, true, false, CS);
            // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
            if (!(f2_WS_CICS_RESP == 0L)) {
                // INITIALIZE ABNDINFO-REC
                Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 12, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 20, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 24, 10, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 34, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 42, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 46, 8, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 81, 600, false), CS);
                // MOVE EIBRESP TO ABND-RESPCODE
                Cobol.move(f179_EIBRESP, f145_ABND_RESPCODE, CS);
                // MOVE EIBRESP2 TO ABND-RESP2CODE
                Cobol.move(f180_EIBRESP2, f146_ABND_RESP2CODE, CS);
                // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
                DetCics.putText(f139_ABND_APPLID, task.assignApplid(), CS);
                // MOVE EIBTASKN TO ABND-TASKNO-KEY
                Cobol.move(f154_EIBTASKN, f138_ABND_TASKNO_KEY, CS);
                // MOVE EIBTRNID TO ABND-TRANID
                Cobol.move(f153_EIBTRNID, f140_ABND_TRANID, CS);
                // PERFORM POPULATE-TIME-DATE
                perform(24, 26);
                // MOVE WS-ORIG-DATE TO ABND-DATE
                Cobol.move(f115_WS_ORIG_DATE, f141_ABND_DATE, CS);
                // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
                Cobol.string(f142_ABND_TIME, null, CS, Cobol.StringPart.size(f131_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f132_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f132_WS_TIME_NOW_GRP_MM));
                // MOVE WS-U-TIME TO ABND-UTIME-KEY
                Cobol.move(f114_WS_U_TIME, f137_ABND_UTIME_KEY, CS);
                // MOVE 'HBNK' TO ABND-CODE
                Cobol.move("HBNK", f143_ABND_CODE, CS);
                // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
                DetCics.putText(f144_ABND_PROGRAM, "BNKMENU ", CS);
                // MOVE ZEROS TO ABND-SQLCODE
                Cobol.moveFigurative(Figurative.ZEROS, f147_ABND_SQLCODE, CS);
                // STRING 'IOT010 - RETURN TRANSID(OCCA) FAIL.' DELIMITED BY SIZE, ' EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY
                Cobol.string(f148_ABND_FREEFORM, null, CS, Cobol.StringPart.size("IOT010 - RETURN TRANSID(OCCA) FAIL.", CS), Cobol.StringPart.size(" EIBRESP=", CS), Cobol.StringPart.size(f145_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f146_ABND_RESP2CODE));
                // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
                Storage cw52 = Cobol.commarea(f135_ABNDINFO_REC, 681);
                AbndprocDfhcommarea ca51 = out_AbndprocDfhcommarea(Cobol.commarea(f135_ABNDINFO_REC, 681), 0);
                String lr50 = task.link(f134_WS_ABEND_PGM.strip(), ca51, 681, cw52.bytes);
                if ("NORMAL".equals(lr50)) {
                    if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca51, cw52, 0); }
                    Cobol.commareaBack(cw52, f135_ABNDINFO_REC);
                }
                String exit53 = task.abendExit();
                if (exit53 != null) return GOTO | paragraph(exit53);
                if (task.ended()) throw abended();
                Cobol.store(f179_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr50)), false, CS);
                Cobol.store(f180_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
                if (DetCics.resp(lr50) != 0) {
                    int to = condition(DetCics.condition(DetCics.resp(lr50)));
                    if (to >= 0) return GOTO | to;
                }
                // INITIALIZE WS-FAIL-INFO
                pack_f4_WS_FAIL_INFO();
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 9, 70, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 85, 10, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 102, 10, 0, false, false, false), CS);
                unpack_f4_WS_FAIL_INFO();
                // MOVE 'BNKMENU - IOT010 - RETURN TRANSID(OCCA) FAIL' TO WS-CICS-FAIL-MSG
                f6_WS_CICS_FAIL_MSG = "BNKMENU - IOT010 - RETURN TRANSID(OCCA) FAIL                          ";
                // MOVE WS-CICS-RESP TO WS-CICS-RESP-DISP
                Cobol.move(BigDecimal.valueOf(f2_WS_CICS_RESP), f8_WS_CICS_RESP_DISP, CS);
                // MOVE WS-CICS-RESP2 TO WS-CICS-RESP2-DISP
                Cobol.move(BigDecimal.valueOf(f3_WS_CICS_RESP2), f10_WS_CICS_RESP2_DISP, CS);
                // PERFORM ABEND-THIS-TASK
                perform(21, 23);
            }
        }
        return 14;
    }

    /** IOT999. */
    private int p14() {
        // EXIT
        return 15;
    }

    /** SEND-MAP. */
    private int p15() {

        return 16;
    }

    /** SMM010. */
    private int p16() {
        // IF SEND-ERASE
        if (isSendErase()) {
            // EXEC CICS SEND MAP('BNK1ME') MAPSET('BNK1MAI') FROM(BNK1MEO) ERASE RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
            java.util.Map<String, String> values54 = new java.util.LinkedHashMap<>();
            CicsTask.MapSubfields sub55 = new CicsTask.MapSubfields();
            values54.put("COMPANY", Cobol.text(f55_COMPANYO, CS));
            DetCics.subfields(sub55, "COMPANY", f23_COMPANYL, f26_COMPANYA, f50_COMPANYC, f52_COMPANYH, CS);
            values54.put("ACTION", Cobol.text(f62_ACTIONO, CS));
            DetCics.subfields(sub55, "ACTION", f29_ACTIONL, f32_ACTIONA, f57_ACTIONC, f59_ACTIONH, CS);
            values54.put("MESSAGE", Cobol.text(f69_MESSAGEO, CS));
            DetCics.subfields(sub55, "MESSAGE", f35_MESSAGEL, f38_MESSAGEA, f64_MESSAGEC, f66_MESSAGEH, CS);
            values54.put("DUMMY", Cobol.text(f76_DUMMYO, CS));
            DetCics.subfields(sub55, "DUMMY", f41_DUMMYL, f44_DUMMYA, f71_DUMMYC, f73_DUMMYH, CS);
            Bnk1meScreen screen56 = Bnk1meScreen.fromValues(values54);
            int[] planned57 = task.planned("SEND-MAP", "BNK1ME");
            if (planned57[0] == 0) task.sendMap("BNK1ME", "BNK1MAI", screen56, sub55, "ERASE");
            Cobol.store(f179_EIBRESP, BigDecimal.valueOf(planned57[0]), false, CS);
            Cobol.store(f180_EIBRESP2, BigDecimal.valueOf(planned57[1]), false, CS);
            f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(planned57[0]), 8, true, false, CS);
            f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(planned57[1]), 8, true, false, CS);
            // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
            if (!(f2_WS_CICS_RESP == 0L)) {
                // INITIALIZE ABNDINFO-REC
                Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 12, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 20, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 24, 10, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 34, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 42, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 46, 8, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 81, 600, false), CS);
                // MOVE EIBRESP TO ABND-RESPCODE
                Cobol.move(f179_EIBRESP, f145_ABND_RESPCODE, CS);
                // MOVE EIBRESP2 TO ABND-RESP2CODE
                Cobol.move(f180_EIBRESP2, f146_ABND_RESP2CODE, CS);
                // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
                DetCics.putText(f139_ABND_APPLID, task.assignApplid(), CS);
                // MOVE EIBTASKN TO ABND-TASKNO-KEY
                Cobol.move(f154_EIBTASKN, f138_ABND_TASKNO_KEY, CS);
                // MOVE EIBTRNID TO ABND-TRANID
                Cobol.move(f153_EIBTRNID, f140_ABND_TRANID, CS);
                // PERFORM POPULATE-TIME-DATE
                perform(24, 26);
                // MOVE WS-ORIG-DATE TO ABND-DATE
                Cobol.move(f115_WS_ORIG_DATE, f141_ABND_DATE, CS);
                // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
                Cobol.string(f142_ABND_TIME, null, CS, Cobol.StringPart.size(f131_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f132_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f132_WS_TIME_NOW_GRP_MM));
                // MOVE WS-U-TIME TO ABND-UTIME-KEY
                Cobol.move(f114_WS_U_TIME, f137_ABND_UTIME_KEY, CS);
                // MOVE 'HBNK' TO ABND-CODE
                Cobol.move("HBNK", f143_ABND_CODE, CS);
                // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
                DetCics.putText(f144_ABND_PROGRAM, "BNKMENU ", CS);
                // MOVE ZEROS TO ABND-SQLCODE
                Cobol.moveFigurative(Figurative.ZEROS, f147_ABND_SQLCODE, CS);
                // STRING 'SMM010 - SEND MAP ERASE FAIL.' DELIMITED BY SIZE, ' EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY SIZE,
                Cobol.string(f148_ABND_FREEFORM, null, CS, Cobol.StringPart.size("SMM010 - SEND MAP ERASE FAIL.", CS), Cobol.StringPart.size(" EIBRESP=", CS), Cobol.StringPart.size(f145_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f146_ABND_RESP2CODE));
                // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
                Storage cw60 = Cobol.commarea(f135_ABNDINFO_REC, 681);
                AbndprocDfhcommarea ca59 = out_AbndprocDfhcommarea(Cobol.commarea(f135_ABNDINFO_REC, 681), 0);
                String lr58 = task.link(f134_WS_ABEND_PGM.strip(), ca59, 681, cw60.bytes);
                if ("NORMAL".equals(lr58)) {
                    if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca59, cw60, 0); }
                    Cobol.commareaBack(cw60, f135_ABNDINFO_REC);
                }
                String exit61 = task.abendExit();
                if (exit61 != null) return GOTO | paragraph(exit61);
                if (task.ended()) throw abended();
                Cobol.store(f179_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr58)), false, CS);
                Cobol.store(f180_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
                if (DetCics.resp(lr58) != 0) {
                    int to = condition(DetCics.condition(DetCics.resp(lr58)));
                    if (to >= 0) return GOTO | to;
                }
                // INITIALIZE WS-FAIL-INFO
                pack_f4_WS_FAIL_INFO();
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 9, 70, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 85, 10, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 102, 10, 0, false, false, false), CS);
                unpack_f4_WS_FAIL_INFO();
                // MOVE 'BNKMENU - SMM010 - SEND MAP ERASE FAIL' TO WS-CICS-FAIL-MSG
                f6_WS_CICS_FAIL_MSG = "BNKMENU - SMM010 - SEND MAP ERASE FAIL                                ";
                // MOVE WS-CICS-RESP TO WS-CICS-RESP-DISP
                Cobol.move(BigDecimal.valueOf(f2_WS_CICS_RESP), f8_WS_CICS_RESP_DISP, CS);
                // MOVE WS-CICS-RESP2 TO WS-CICS-RESP2-DISP
                Cobol.move(BigDecimal.valueOf(f3_WS_CICS_RESP2), f10_WS_CICS_RESP2_DISP, CS);
                // PERFORM ABEND-THIS-TASK
                perform(21, 23);
            }
            // GO TO SMM999
            if (true) return GOTO | 17;
        }
        // IF SEND-DATAONLY
        if (isSendDataonly()) {
            // EXEC CICS SEND MAP('BNK1ME') MAPSET('BNK1MAI') FROM(BNK1MEO) DATAONLY RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
            java.util.Map<String, String> values62 = new java.util.LinkedHashMap<>();
            CicsTask.MapSubfields sub63 = new CicsTask.MapSubfields();
            values62.put("COMPANY", Cobol.text(f55_COMPANYO, CS));
            DetCics.subfields(sub63, "COMPANY", f23_COMPANYL, f26_COMPANYA, f50_COMPANYC, f52_COMPANYH, CS);
            values62.put("ACTION", Cobol.text(f62_ACTIONO, CS));
            DetCics.subfields(sub63, "ACTION", f29_ACTIONL, f32_ACTIONA, f57_ACTIONC, f59_ACTIONH, CS);
            values62.put("MESSAGE", Cobol.text(f69_MESSAGEO, CS));
            DetCics.subfields(sub63, "MESSAGE", f35_MESSAGEL, f38_MESSAGEA, f64_MESSAGEC, f66_MESSAGEH, CS);
            values62.put("DUMMY", Cobol.text(f76_DUMMYO, CS));
            DetCics.subfields(sub63, "DUMMY", f41_DUMMYL, f44_DUMMYA, f71_DUMMYC, f73_DUMMYH, CS);
            Bnk1meScreen screen64 = Bnk1meScreen.fromValues(values62);
            int[] planned65 = task.planned("SEND-MAP", "BNK1ME");
            if (planned65[0] == 0) task.sendMap("BNK1ME", "BNK1MAI", screen64, sub63, "DATAONLY");
            Cobol.store(f179_EIBRESP, BigDecimal.valueOf(planned65[0]), false, CS);
            Cobol.store(f180_EIBRESP2, BigDecimal.valueOf(planned65[1]), false, CS);
            f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(planned65[0]), 8, true, false, CS);
            f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(planned65[1]), 8, true, false, CS);
            // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
            if (!(f2_WS_CICS_RESP == 0L)) {
                // INITIALIZE ABNDINFO-REC
                Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 12, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 20, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 24, 10, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 34, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 42, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 46, 8, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 81, 600, false), CS);
                // MOVE EIBRESP TO ABND-RESPCODE
                Cobol.move(f179_EIBRESP, f145_ABND_RESPCODE, CS);
                // MOVE EIBRESP2 TO ABND-RESP2CODE
                Cobol.move(f180_EIBRESP2, f146_ABND_RESP2CODE, CS);
                // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
                DetCics.putText(f139_ABND_APPLID, task.assignApplid(), CS);
                // MOVE EIBTASKN TO ABND-TASKNO-KEY
                Cobol.move(f154_EIBTASKN, f138_ABND_TASKNO_KEY, CS);
                // MOVE EIBTRNID TO ABND-TRANID
                Cobol.move(f153_EIBTRNID, f140_ABND_TRANID, CS);
                // PERFORM POPULATE-TIME-DATE
                perform(24, 26);
                // MOVE WS-ORIG-DATE TO ABND-DATE
                Cobol.move(f115_WS_ORIG_DATE, f141_ABND_DATE, CS);
                // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
                Cobol.string(f142_ABND_TIME, null, CS, Cobol.StringPart.size(f131_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f132_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f132_WS_TIME_NOW_GRP_MM));
                // MOVE WS-U-TIME TO ABND-UTIME-KEY
                Cobol.move(f114_WS_U_TIME, f137_ABND_UTIME_KEY, CS);
                // MOVE 'HBNK' TO ABND-CODE
                Cobol.move("HBNK", f143_ABND_CODE, CS);
                // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
                DetCics.putText(f144_ABND_PROGRAM, "BNKMENU ", CS);
                // MOVE ZEROS TO ABND-SQLCODE
                Cobol.moveFigurative(Figurative.ZEROS, f147_ABND_SQLCODE, CS);
                // STRING 'SMM010 - SEND MAP DATAONLY FAIL.' DELIMITED BY SIZE, ' EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY SI
                Cobol.string(f148_ABND_FREEFORM, null, CS, Cobol.StringPart.size("SMM010 - SEND MAP DATAONLY FAIL.", CS), Cobol.StringPart.size(" EIBRESP=", CS), Cobol.StringPart.size(f145_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f146_ABND_RESP2CODE));
                // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
                Storage cw68 = Cobol.commarea(f135_ABNDINFO_REC, 681);
                AbndprocDfhcommarea ca67 = out_AbndprocDfhcommarea(Cobol.commarea(f135_ABNDINFO_REC, 681), 0);
                String lr66 = task.link(f134_WS_ABEND_PGM.strip(), ca67, 681, cw68.bytes);
                if ("NORMAL".equals(lr66)) {
                    if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca67, cw68, 0); }
                    Cobol.commareaBack(cw68, f135_ABNDINFO_REC);
                }
                String exit69 = task.abendExit();
                if (exit69 != null) return GOTO | paragraph(exit69);
                if (task.ended()) throw abended();
                Cobol.store(f179_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr66)), false, CS);
                Cobol.store(f180_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
                if (DetCics.resp(lr66) != 0) {
                    int to = condition(DetCics.condition(DetCics.resp(lr66)));
                    if (to >= 0) return GOTO | to;
                }
                // INITIALIZE WS-FAIL-INFO
                pack_f4_WS_FAIL_INFO();
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 9, 70, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 85, 10, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 102, 10, 0, false, false, false), CS);
                unpack_f4_WS_FAIL_INFO();
                // MOVE 'BNKMENU - SMM010 - SEND MAP DATAONLY FAIL' TO WS-CICS-FAIL-MSG
                f6_WS_CICS_FAIL_MSG = "BNKMENU - SMM010 - SEND MAP DATAONLY FAIL                             ";
                // MOVE WS-CICS-RESP TO WS-CICS-RESP-DISP
                Cobol.move(BigDecimal.valueOf(f2_WS_CICS_RESP), f8_WS_CICS_RESP_DISP, CS);
                // MOVE WS-CICS-RESP2 TO WS-CICS-RESP2-DISP
                Cobol.move(BigDecimal.valueOf(f3_WS_CICS_RESP2), f10_WS_CICS_RESP2_DISP, CS);
                // PERFORM ABEND-THIS-TASK
                perform(21, 23);
            }
            // GO TO SMM999
            if (true) return GOTO | 17;
        }
        // IF SEND-DATAONLY-ALARM
        if (isSendDataonlyAlarm()) {
            // EXEC CICS SEND MAP('BNK1ME') MAPSET('BNK1MAI') FROM(BNK1MEO) DATAONLY ALARM RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
            java.util.Map<String, String> values70 = new java.util.LinkedHashMap<>();
            CicsTask.MapSubfields sub71 = new CicsTask.MapSubfields();
            values70.put("COMPANY", Cobol.text(f55_COMPANYO, CS));
            DetCics.subfields(sub71, "COMPANY", f23_COMPANYL, f26_COMPANYA, f50_COMPANYC, f52_COMPANYH, CS);
            values70.put("ACTION", Cobol.text(f62_ACTIONO, CS));
            DetCics.subfields(sub71, "ACTION", f29_ACTIONL, f32_ACTIONA, f57_ACTIONC, f59_ACTIONH, CS);
            values70.put("MESSAGE", Cobol.text(f69_MESSAGEO, CS));
            DetCics.subfields(sub71, "MESSAGE", f35_MESSAGEL, f38_MESSAGEA, f64_MESSAGEC, f66_MESSAGEH, CS);
            values70.put("DUMMY", Cobol.text(f76_DUMMYO, CS));
            DetCics.subfields(sub71, "DUMMY", f41_DUMMYL, f44_DUMMYA, f71_DUMMYC, f73_DUMMYH, CS);
            Bnk1meScreen screen72 = Bnk1meScreen.fromValues(values70);
            int[] planned73 = task.planned("SEND-MAP", "BNK1ME");
            if (planned73[0] == 0) task.sendMap("BNK1ME", "BNK1MAI", screen72, sub71, "ALARM", "DATAONLY");
            Cobol.store(f179_EIBRESP, BigDecimal.valueOf(planned73[0]), false, CS);
            Cobol.store(f180_EIBRESP2, BigDecimal.valueOf(planned73[1]), false, CS);
            f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(planned73[0]), 8, true, false, CS);
            f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(planned73[1]), 8, true, false, CS);
            // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
            if (!(f2_WS_CICS_RESP == 0L)) {
                // INITIALIZE ABNDINFO-REC
                Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 12, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 20, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 24, 10, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 34, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 42, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 46, 8, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 81, 600, false), CS);
                // MOVE EIBRESP TO ABND-RESPCODE
                Cobol.move(f179_EIBRESP, f145_ABND_RESPCODE, CS);
                // MOVE EIBRESP2 TO ABND-RESP2CODE
                Cobol.move(f180_EIBRESP2, f146_ABND_RESP2CODE, CS);
                // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
                DetCics.putText(f139_ABND_APPLID, task.assignApplid(), CS);
                // MOVE EIBTASKN TO ABND-TASKNO-KEY
                Cobol.move(f154_EIBTASKN, f138_ABND_TASKNO_KEY, CS);
                // MOVE EIBTRNID TO ABND-TRANID
                Cobol.move(f153_EIBTRNID, f140_ABND_TRANID, CS);
                // PERFORM POPULATE-TIME-DATE
                perform(24, 26);
                // MOVE WS-ORIG-DATE TO ABND-DATE
                Cobol.move(f115_WS_ORIG_DATE, f141_ABND_DATE, CS);
                // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
                Cobol.string(f142_ABND_TIME, null, CS, Cobol.StringPart.size(f131_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f132_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f132_WS_TIME_NOW_GRP_MM));
                // MOVE WS-U-TIME TO ABND-UTIME-KEY
                Cobol.move(f114_WS_U_TIME, f137_ABND_UTIME_KEY, CS);
                // MOVE 'HBNK' TO ABND-CODE
                Cobol.move("HBNK", f143_ABND_CODE, CS);
                // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
                DetCics.putText(f144_ABND_PROGRAM, "BNKMENU ", CS);
                // MOVE ZEROS TO ABND-SQLCODE
                Cobol.moveFigurative(Figurative.ZEROS, f147_ABND_SQLCODE, CS);
                // STRING 'SMM010 - SEND MAP DATAONLY ALARM FAIL.' DELIMITED BY SIZE, ' EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED
                Cobol.string(f148_ABND_FREEFORM, null, CS, Cobol.StringPart.size("SMM010 - SEND MAP DATAONLY ALARM FAIL.", CS), Cobol.StringPart.size(" EIBRESP=", CS), Cobol.StringPart.size(f145_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f146_ABND_RESP2CODE));
                // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
                Storage cw76 = Cobol.commarea(f135_ABNDINFO_REC, 681);
                AbndprocDfhcommarea ca75 = out_AbndprocDfhcommarea(Cobol.commarea(f135_ABNDINFO_REC, 681), 0);
                String lr74 = task.link(f134_WS_ABEND_PGM.strip(), ca75, 681, cw76.bytes);
                if ("NORMAL".equals(lr74)) {
                    if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca75, cw76, 0); }
                    Cobol.commareaBack(cw76, f135_ABNDINFO_REC);
                }
                String exit77 = task.abendExit();
                if (exit77 != null) return GOTO | paragraph(exit77);
                if (task.ended()) throw abended();
                Cobol.store(f179_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr74)), false, CS);
                Cobol.store(f180_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
                if (DetCics.resp(lr74) != 0) {
                    int to = condition(DetCics.condition(DetCics.resp(lr74)));
                    if (to >= 0) return GOTO | to;
                }
                // INITIALIZE WS-FAIL-INFO
                pack_f4_WS_FAIL_INFO();
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 9, 70, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 85, 10, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 102, 10, 0, false, false, false), CS);
                unpack_f4_WS_FAIL_INFO();
                // MOVE 'BNKMENU - SMM010 - SEND MAP DATAONLY ALARM FAIL' TO WS-CICS-FAIL-MSG
                f6_WS_CICS_FAIL_MSG = "BNKMENU - SMM010 - SEND MAP DATAONLY ALARM FAIL                       ";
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

    /** SMM999. */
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
        String text78 = Cobol.text(f18_END_OF_SESSION_MESSAGE, CS);
        int[] planned79 = task.planned("SEND-TEXT", "-");
        if (planned79[0] == 0) task.sendText(text78.substring(0, Math.min(text78.length(), 13)), 13, "ERASE", "FREEKB");
        Cobol.store(f179_EIBRESP, BigDecimal.valueOf(planned79[0]), false, CS);
        Cobol.store(f180_EIBRESP2, BigDecimal.valueOf(planned79[1]), false, CS);
        f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(planned79[0]), 8, true, false, CS);
        f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(planned79[1]), 8, true, false, CS);
        // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
        if (!(f2_WS_CICS_RESP == 0L)) {
            // INITIALIZE ABNDINFO-REC
            Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 12, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 20, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 24, 10, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 34, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 42, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 46, 8, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f135_ABNDINFO_REC.storage(), f135_ABNDINFO_REC.offset() + 81, 600, false), CS);
            // MOVE EIBRESP TO ABND-RESPCODE
            Cobol.move(f179_EIBRESP, f145_ABND_RESPCODE, CS);
            // MOVE EIBRESP2 TO ABND-RESP2CODE
            Cobol.move(f180_EIBRESP2, f146_ABND_RESP2CODE, CS);
            // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
            DetCics.putText(f139_ABND_APPLID, task.assignApplid(), CS);
            // MOVE EIBTASKN TO ABND-TASKNO-KEY
            Cobol.move(f154_EIBTASKN, f138_ABND_TASKNO_KEY, CS);
            // MOVE EIBTRNID TO ABND-TRANID
            Cobol.move(f153_EIBTRNID, f140_ABND_TRANID, CS);
            // PERFORM POPULATE-TIME-DATE
            perform(24, 26);
            // MOVE WS-ORIG-DATE TO ABND-DATE
            Cobol.move(f115_WS_ORIG_DATE, f141_ABND_DATE, CS);
            // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
            Cobol.string(f142_ABND_TIME, null, CS, Cobol.StringPart.size(f131_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f132_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f132_WS_TIME_NOW_GRP_MM));
            // MOVE WS-U-TIME TO ABND-UTIME-KEY
            Cobol.move(f114_WS_U_TIME, f137_ABND_UTIME_KEY, CS);
            // MOVE 'HBNK' TO ABND-CODE
            Cobol.move("HBNK", f143_ABND_CODE, CS);
            // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
            DetCics.putText(f144_ABND_PROGRAM, "BNKMENU ", CS);
            // MOVE ZEROS TO ABND-SQLCODE
            Cobol.moveFigurative(Figurative.ZEROS, f147_ABND_SQLCODE, CS);
            // STRING 'STM010 - SEND TEXT FAIL.' DELIMITED BY SIZE, ' EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY SIZE, ABND
            Cobol.string(f148_ABND_FREEFORM, null, CS, Cobol.StringPart.size("STM010 - SEND TEXT FAIL.", CS), Cobol.StringPart.size(" EIBRESP=", CS), Cobol.StringPart.size(f145_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f146_ABND_RESP2CODE));
            // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
            Storage cw82 = Cobol.commarea(f135_ABNDINFO_REC, 681);
            AbndprocDfhcommarea ca81 = out_AbndprocDfhcommarea(Cobol.commarea(f135_ABNDINFO_REC, 681), 0);
            String lr80 = task.link(f134_WS_ABEND_PGM.strip(), ca81, 681, cw82.bytes);
            if ("NORMAL".equals(lr80)) {
                if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca81, cw82, 0); }
                Cobol.commareaBack(cw82, f135_ABNDINFO_REC);
            }
            String exit83 = task.abendExit();
            if (exit83 != null) return GOTO | paragraph(exit83);
            if (task.ended()) throw abended();
            Cobol.store(f179_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr80)), false, CS);
            Cobol.store(f180_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
            if (DetCics.resp(lr80) != 0) {
                int to = condition(DetCics.condition(DetCics.resp(lr80)));
                if (to >= 0) return GOTO | to;
            }
            // INITIALIZE WS-FAIL-INFO
            pack_f4_WS_FAIL_INFO();
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 9, 70, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 85, 10, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 102, 10, 0, false, false, false), CS);
            unpack_f4_WS_FAIL_INFO();
            // MOVE 'BNKMENU - STM010 - SEND TEXT FAIL' TO WS-CICS-FAIL-MSG
            f6_WS_CICS_FAIL_MSG = "BNKMENU - STM010 - SEND TEXT FAIL                                     ";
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
        String exit84 = task.abend("HBNK".strip());
        if (exit84 == null) throw abended();
        if (true) return GOTO | paragraph(exit84);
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
        Cobol.store(f114_WS_U_TIME, BigDecimal.valueOf(task.asktime()), false, CS);
        // EXEC CICS FORMATTIME ABSTIME(WS-U-TIME) DDMMYYYY(WS-ORIG-DATE) TIME(WS-TIME-NOW) DATESEP END-EXEC
        Cobol.move(CicsTask.formatDate(Cobol.num(f114_WS_U_TIME, CS).longValue(), "DDMMYYYY", "/"), f115_WS_ORIG_DATE, CS);
        Cobol.move(CicsTask.formatTime(Cobol.num(f114_WS_U_TIME, CS).longValue(), ""), f129_WS_TIME_NOW, CS);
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
