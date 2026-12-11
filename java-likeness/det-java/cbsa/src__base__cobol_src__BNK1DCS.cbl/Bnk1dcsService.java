// gitgalaxy-det-port: COBOL BNK1DCS (BNK1DCS.cbl), translated by rule, statement for statement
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
 * BNK1DCS: a deterministic port (gitgalaxy/tools/cobol_to_java/det). Storage is the program's own bytes;
 * each statement is the runtime's (cobolrt) rule for it; untranslated statements throw Hole.
 * Statements: 648, translated 648, holes 0.
 */
@Service
public class Bnk1dcsService extends DetProgram implements Bnk1dcsServicePort {

    private static final Charset CS = Cobol.recordCharset(CobolRecords.charset());
    public static final String COBOLRT_VERSION = "0.1.0";
    public static final CobolProfile PROFILE = new CobolProfile(CobolProfile.TruncMode.STD, CobolProfile.NumprocMode.NOPFD, CobolProfile.ArithMode.COMPAT, false, false, false, "IBM037", CobolProfile.ZonedataMode.PFD);
    private static final BigDecimal DM1 = new BigDecimal("-1");
    private static final BigDecimal D450 = new BigDecimal("450");
    private static final BigDecimal D452 = new BigDecimal("452");
    private static final BigDecimal D451 = new BigDecimal("451");

    private static final byte[] IMAGE_s_WS_CICS_WORK_AREA = Base64.getDecoder().decode(String.join("",
            "AAAAAAAAAAA="));
    private static final byte[] IMAGE_s_WS_FAIL_INFO = Base64.getDecoder().decode(String.join("",
            "Qk5LMURDUyAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICBSRVNQPTAwMDAwMDAwMDAgUkVTUDI9MDAwMDAwMDAwMCBBQkVORElORyBUQVNLLg=="));
    private static final byte[] IMAGE_s_SWITCHES = Base64.getDecoder().decode(String.join("",
            "WQ=="));
    private static final byte[] IMAGE_s_FLAGS = Base64.getDecoder().decode(String.join("",
            "IA=="));
    private static final byte[] IMAGE_s_ACTION_ALPHA = Base64.getDecoder().decode(String.join("",
            "MA=="));
    private static final byte[] IMAGE_s_END_OF_SESSION_MESSAGE = Base64.getDecoder().decode(String.join("",
            "U2Vzc2lvbiBFbmRlZA=="));
    private static final byte[] IMAGE_s_BNK1DCI = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgAAAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgAAAgICAgICAgICAgICAgICAgAAAgICAgICAgICAgICAAACAgICAgICAgICAgICAgICAAACAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgIAAAICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgAAAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAAACAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAAACAgICAgICAgAAAgICAgICAgIAAAICAgICAgICAgIAAAICAgICAgICAgAAAgICAgICAgIAAAICAgICAgICAAACAgICAgICAgICAAACAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAAACAgICAgICA="));
    private static final byte[] IMAGE_s_DFHAID = Base64.getDecoder().decode(String.join("",
            "ACdfaj1XWGgiJT4sMTIzNDU2Nzg5OiNAQUJDREVGR0hJWy48"));
    private static final byte[] IMAGE_s_WS_UCTRANS = Base64.getDecoder().decode(String.join("",
            "AAAAAA=="));
    private static final byte[] IMAGE_s_STORED_UCTRANS = Base64.getDecoder().decode(String.join("",
            "AAAAAA=="));
    private static final byte[] IMAGE_s_COMM_DOB_SPLIT = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDA="));
    private static final byte[] IMAGE_s_COMM_ADDR_SPLIT = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_COMM_DOB_UPD_FORMAT = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICA="));
    private static final byte[] IMAGE_s_COMM_CS_REVIEW_UPD_FORMAT = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICA="));
    private static final byte[] IMAGE_s_CREDIT_SCORE_UPD_FORMAT = Base64.getDecoder().decode(String.join("",
            "ICAg"));
    private static final byte[] IMAGE_s_COMM_ADDR_UPD_SPLIT = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_INQCUST_COMMAREA = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgIDAwMDAwMDAwMDAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMCAgAAAAAAAAAAA="));
    private static final byte[] IMAGE_s_DELCUS_COMMAREA = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMCAg"));
    private static final byte[] IMAGE_s_UPDCUST_COMMAREA = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMCAg"));
    private static final byte[] IMAGE_s_WS_COMM_AREA = Base64.getDecoder().decode(String.join("",
            "AAAAACAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgIDAwMDAwMDAwMDAwMDAwMDAwMDAgICA="));
    private static final byte[] IMAGE_s_WS_VALIDATE_NAME = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_WS_UNSTR_TITLE = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAg"));
    private static final byte[] IMAGE_s_DFHBMSCA = Base64.getDecoder().decode(String.join("",
            "GRUMDfBAUGDITMFh8fiAAoIA/yhCQ0HAwcJGAD//APHy8/T19vcAAPHy9AQCBk3J0djZXehsAQUDBwABAgQIDwHw/w=="));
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
            "AAAAACAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgIDAwMDAwMDAwMDAwMDAwMDAwMDAgICAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA",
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
    private final Storage s_BNK1DCI = new Storage(IMAGE_s_BNK1DCI.length);
    private final Storage s_DFHAID = new Storage(IMAGE_s_DFHAID.length);
    private final Storage s_WS_UCTRANS = new Storage(IMAGE_s_WS_UCTRANS.length);
    private final Storage s_STORED_UCTRANS = new Storage(IMAGE_s_STORED_UCTRANS.length);
    private final Storage s_COMM_DOB_SPLIT = new Storage(IMAGE_s_COMM_DOB_SPLIT.length);
    private final Storage s_COMM_ADDR_SPLIT = new Storage(IMAGE_s_COMM_ADDR_SPLIT.length);
    private final Storage s_COMM_DOB_UPD_FORMAT = new Storage(IMAGE_s_COMM_DOB_UPD_FORMAT.length);
    private final Storage s_COMM_CS_REVIEW_UPD_FORMAT = new Storage(IMAGE_s_COMM_CS_REVIEW_UPD_FORMAT.length);
    private final Storage s_CREDIT_SCORE_UPD_FORMAT = new Storage(IMAGE_s_CREDIT_SCORE_UPD_FORMAT.length);
    private final Storage s_COMM_ADDR_UPD_SPLIT = new Storage(IMAGE_s_COMM_ADDR_UPD_SPLIT.length);
    private final Storage s_INQCUST_COMMAREA = new Storage(IMAGE_s_INQCUST_COMMAREA.length);
    private final Storage s_DELCUS_COMMAREA = new Storage(IMAGE_s_DELCUS_COMMAREA.length);
    private final Storage s_UPDCUST_COMMAREA = new Storage(IMAGE_s_UPDCUST_COMMAREA.length);
    private final Storage s_WS_COMM_AREA = new Storage(IMAGE_s_WS_COMM_AREA.length);
    private final Storage s_WS_VALIDATE_NAME = new Storage(IMAGE_s_WS_VALIDATE_NAME.length);
    private final Storage s_WS_UNSTR_TITLE = new Storage(IMAGE_s_WS_UNSTR_TITLE.length);
    private final Storage s_DFHBMSCA = new Storage(IMAGE_s_DFHBMSCA.length);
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
    private final Field f21_BNK1DCI = Field.group(s_BNK1DCI, 0, 545);
    private final Field f23_COMPANYL = Field.binary(s_BNK1DCI, 12, 4, 0, true, false);
    private final Field f26_COMPANYA = Field.alphanumeric(s_BNK1DCI, 14, 1, false);
    private final Field f28_COMPANYI = Field.alphanumeric(s_BNK1DCI, 20, 52, false);
    private final Field f29_CUSTNOL = Field.binary(s_BNK1DCI, 72, 4, 0, true, false);
    private final Field f32_CUSTNOA = Field.alphanumeric(s_BNK1DCI, 74, 1, false);
    private final Field f34_CUSTNOI = Field.alphanumeric(s_BNK1DCI, 80, 10, false);
    private final Field f35_SORTCL = Field.binary(s_BNK1DCI, 90, 4, 0, true, false);
    private final Field f38_SORTCA = Field.alphanumeric(s_BNK1DCI, 92, 1, false);
    private final Field f40_SORTCI = Field.alphanumeric(s_BNK1DCI, 98, 6, false);
    private final Field f41_CUSTNO2L = Field.binary(s_BNK1DCI, 104, 4, 0, true, false);
    private final Field f44_CUSTNO2A = Field.alphanumeric(s_BNK1DCI, 106, 1, false);
    private final Field f46_CUSTNO2I = Field.alphanumeric(s_BNK1DCI, 112, 10, false);
    private final Field f47_CUSTNAML = Field.binary(s_BNK1DCI, 122, 4, 0, true, false);
    private final Field f50_CUSTNAMA = Field.alphanumeric(s_BNK1DCI, 124, 1, false);
    private final Field f52_CUSTNAMI = Field.alphanumeric(s_BNK1DCI, 130, 60, false);
    private final Field f53_CUSTAD1L = Field.binary(s_BNK1DCI, 190, 4, 0, true, false);
    private final Field f56_CUSTAD1A = Field.alphanumeric(s_BNK1DCI, 192, 1, false);
    private final Field f58_CUSTAD1I = Field.alphanumeric(s_BNK1DCI, 198, 60, false);
    private final Field f59_CUSTAD2L = Field.binary(s_BNK1DCI, 258, 4, 0, true, false);
    private final Field f62_CUSTAD2A = Field.alphanumeric(s_BNK1DCI, 260, 1, false);
    private final Field f64_CUSTAD2I = Field.alphanumeric(s_BNK1DCI, 266, 60, false);
    private final Field f65_CUSTAD3L = Field.binary(s_BNK1DCI, 326, 4, 0, true, false);
    private final Field f68_CUSTAD3A = Field.alphanumeric(s_BNK1DCI, 328, 1, false);
    private final Field f70_CUSTAD3I = Field.alphanumeric(s_BNK1DCI, 334, 40, false);
    private final Field f71_DOBDDL = Field.binary(s_BNK1DCI, 374, 4, 0, true, false);
    private final Field f74_DOBDDA = Field.alphanumeric(s_BNK1DCI, 376, 1, false);
    private final Field f76_DOBDDI = Field.alphanumeric(s_BNK1DCI, 382, 2, false);
    private final Field f77_DOBMML = Field.binary(s_BNK1DCI, 384, 4, 0, true, false);
    private final Field f80_DOBMMA = Field.alphanumeric(s_BNK1DCI, 386, 1, false);
    private final Field f82_DOBMMI = Field.alphanumeric(s_BNK1DCI, 392, 2, false);
    private final Field f83_DOBYYL = Field.binary(s_BNK1DCI, 394, 4, 0, true, false);
    private final Field f86_DOBYYA = Field.alphanumeric(s_BNK1DCI, 396, 1, false);
    private final Field f88_DOBYYI = Field.alphanumeric(s_BNK1DCI, 402, 4, false);
    private final Field f89_CREDSCL = Field.binary(s_BNK1DCI, 406, 4, 0, true, false);
    private final Field f92_CREDSCA = Field.alphanumeric(s_BNK1DCI, 408, 1, false);
    private final Field f94_CREDSCI = Field.alphanumeric(s_BNK1DCI, 414, 3, false);
    private final Field f95_SCRDTDDL = Field.binary(s_BNK1DCI, 417, 4, 0, true, false);
    private final Field f98_SCRDTDDA = Field.alphanumeric(s_BNK1DCI, 419, 1, false);
    private final Field f100_SCRDTDDI = Field.alphanumeric(s_BNK1DCI, 425, 2, false);
    private final Field f101_SCRDTMML = Field.binary(s_BNK1DCI, 427, 4, 0, true, false);
    private final Field f104_SCRDTMMA = Field.alphanumeric(s_BNK1DCI, 429, 1, false);
    private final Field f106_SCRDTMMI = Field.alphanumeric(s_BNK1DCI, 435, 2, false);
    private final Field f107_SCRDTYYL = Field.binary(s_BNK1DCI, 437, 4, 0, true, false);
    private final Field f110_SCRDTYYA = Field.alphanumeric(s_BNK1DCI, 439, 1, false);
    private final Field f112_SCRDTYYI = Field.alphanumeric(s_BNK1DCI, 445, 4, false);
    private final Field f113_MESSAGEL = Field.binary(s_BNK1DCI, 449, 4, 0, true, false);
    private final Field f116_MESSAGEA = Field.alphanumeric(s_BNK1DCI, 451, 1, false);
    private final Field f118_MESSAGEI = Field.alphanumeric(s_BNK1DCI, 457, 79, false);
    private final Field f119_DUMMYL = Field.binary(s_BNK1DCI, 536, 4, 0, true, false);
    private final Field f122_DUMMYA = Field.alphanumeric(s_BNK1DCI, 538, 1, false);
    private final Field f124_DUMMYI = Field.alphanumeric(s_BNK1DCI, 544, 1, false);
    private final Field f125_BNK1DCO = Field.group(s_BNK1DCI, 0, 545);
    private final Field f128_COMPANYC = Field.alphanumeric(s_BNK1DCI, 15, 1, false);
    private final Field f130_COMPANYH = Field.alphanumeric(s_BNK1DCI, 17, 1, false);
    private final Field f133_COMPANYO = Field.alphanumeric(s_BNK1DCI, 20, 52, false);
    private final Field f135_CUSTNOC = Field.alphanumeric(s_BNK1DCI, 75, 1, false);
    private final Field f137_CUSTNOH = Field.alphanumeric(s_BNK1DCI, 77, 1, false);
    private final Field f140_CUSTNOO = Field.alphanumeric(s_BNK1DCI, 80, 10, false);
    private final Field f142_SORTCC = Field.alphanumeric(s_BNK1DCI, 93, 1, false);
    private final Field f144_SORTCH = Field.alphanumeric(s_BNK1DCI, 95, 1, false);
    private final Field f147_SORTCO = Field.alphanumeric(s_BNK1DCI, 98, 6, false);
    private final Field f149_CUSTNO2C = Field.alphanumeric(s_BNK1DCI, 107, 1, false);
    private final Field f151_CUSTNO2H = Field.alphanumeric(s_BNK1DCI, 109, 1, false);
    private final Field f154_CUSTNO2O = Field.alphanumeric(s_BNK1DCI, 112, 10, false);
    private final Field f156_CUSTNAMC = Field.alphanumeric(s_BNK1DCI, 125, 1, false);
    private final Field f158_CUSTNAMH = Field.alphanumeric(s_BNK1DCI, 127, 1, false);
    private final Field f161_CUSTNAMO = Field.alphanumeric(s_BNK1DCI, 130, 60, false);
    private final Field f163_CUSTAD1C = Field.alphanumeric(s_BNK1DCI, 193, 1, false);
    private final Field f165_CUSTAD1H = Field.alphanumeric(s_BNK1DCI, 195, 1, false);
    private final Field f168_CUSTAD1O = Field.alphanumeric(s_BNK1DCI, 198, 60, false);
    private final Field f170_CUSTAD2C = Field.alphanumeric(s_BNK1DCI, 261, 1, false);
    private final Field f172_CUSTAD2H = Field.alphanumeric(s_BNK1DCI, 263, 1, false);
    private final Field f175_CUSTAD2O = Field.alphanumeric(s_BNK1DCI, 266, 60, false);
    private final Field f177_CUSTAD3C = Field.alphanumeric(s_BNK1DCI, 329, 1, false);
    private final Field f179_CUSTAD3H = Field.alphanumeric(s_BNK1DCI, 331, 1, false);
    private final Field f182_CUSTAD3O = Field.alphanumeric(s_BNK1DCI, 334, 40, false);
    private final Field f184_DOBDDC = Field.alphanumeric(s_BNK1DCI, 377, 1, false);
    private final Field f186_DOBDDH = Field.alphanumeric(s_BNK1DCI, 379, 1, false);
    private final Field f189_DOBDDO = Field.alphanumeric(s_BNK1DCI, 382, 2, false);
    private final Field f191_DOBMMC = Field.alphanumeric(s_BNK1DCI, 387, 1, false);
    private final Field f193_DOBMMH = Field.alphanumeric(s_BNK1DCI, 389, 1, false);
    private final Field f196_DOBMMO = Field.alphanumeric(s_BNK1DCI, 392, 2, false);
    private final Field f198_DOBYYC = Field.alphanumeric(s_BNK1DCI, 397, 1, false);
    private final Field f200_DOBYYH = Field.alphanumeric(s_BNK1DCI, 399, 1, false);
    private final Field f203_DOBYYO = Field.alphanumeric(s_BNK1DCI, 402, 4, false);
    private final Field f205_CREDSCC = Field.alphanumeric(s_BNK1DCI, 409, 1, false);
    private final Field f207_CREDSCH = Field.alphanumeric(s_BNK1DCI, 411, 1, false);
    private final Field f210_CREDSCO = Field.alphanumeric(s_BNK1DCI, 414, 3, false);
    private final Field f212_SCRDTDDC = Field.alphanumeric(s_BNK1DCI, 420, 1, false);
    private final Field f214_SCRDTDDH = Field.alphanumeric(s_BNK1DCI, 422, 1, false);
    private final Field f217_SCRDTDDO = Field.alphanumeric(s_BNK1DCI, 425, 2, false);
    private final Field f219_SCRDTMMC = Field.alphanumeric(s_BNK1DCI, 430, 1, false);
    private final Field f221_SCRDTMMH = Field.alphanumeric(s_BNK1DCI, 432, 1, false);
    private final Field f224_SCRDTMMO = Field.alphanumeric(s_BNK1DCI, 435, 2, false);
    private final Field f226_SCRDTYYC = Field.alphanumeric(s_BNK1DCI, 440, 1, false);
    private final Field f228_SCRDTYYH = Field.alphanumeric(s_BNK1DCI, 442, 1, false);
    private final Field f231_SCRDTYYO = Field.alphanumeric(s_BNK1DCI, 445, 4, false);
    private final Field f233_MESSAGEC = Field.alphanumeric(s_BNK1DCI, 452, 1, false);
    private final Field f235_MESSAGEH = Field.alphanumeric(s_BNK1DCI, 454, 1, false);
    private final Field f238_MESSAGEO = Field.alphanumeric(s_BNK1DCI, 457, 79, false);
    private final Field f240_DUMMYC = Field.alphanumeric(s_BNK1DCI, 539, 1, false);
    private final Field f242_DUMMYH = Field.alphanumeric(s_BNK1DCI, 541, 1, false);
    private final Field f245_DUMMYO = Field.alphanumeric(s_BNK1DCI, 544, 1, false);
    private final Field f246_DFHAID = Field.group(s_DFHAID, 0, 36);
    private final Field f247_DFHNULL = Field.alphanumeric(s_DFHAID, 0, 1, false);
    private final Field f248_DFHENTER = Field.alphanumeric(s_DFHAID, 1, 1, false);
    private final Field f249_DFHCLEAR = Field.alphanumeric(s_DFHAID, 2, 1, false);
    private final Field f250_DFHCLRP = Field.alphanumeric(s_DFHAID, 3, 1, false);
    private final Field f251_DFHPEN = Field.alphanumeric(s_DFHAID, 4, 1, false);
    private final Field f252_DFHOPID = Field.alphanumeric(s_DFHAID, 5, 1, false);
    private final Field f253_DFHMSRE = Field.alphanumeric(s_DFHAID, 6, 1, false);
    private final Field f254_DFHSTRF = Field.alphanumeric(s_DFHAID, 7, 1, false);
    private final Field f255_DFHTRIG = Field.alphanumeric(s_DFHAID, 8, 1, false);
    private final Field f256_DFHPA1 = Field.alphanumeric(s_DFHAID, 9, 1, false);
    private final Field f257_DFHPA2 = Field.alphanumeric(s_DFHAID, 10, 1, false);
    private final Field f258_DFHPA3 = Field.alphanumeric(s_DFHAID, 11, 1, false);
    private final Field f259_DFHPF1 = Field.alphanumeric(s_DFHAID, 12, 1, false);
    private final Field f260_DFHPF2 = Field.alphanumeric(s_DFHAID, 13, 1, false);
    private final Field f261_DFHPF3 = Field.alphanumeric(s_DFHAID, 14, 1, false);
    private final Field f262_DFHPF4 = Field.alphanumeric(s_DFHAID, 15, 1, false);
    private final Field f263_DFHPF5 = Field.alphanumeric(s_DFHAID, 16, 1, false);
    private final Field f264_DFHPF6 = Field.alphanumeric(s_DFHAID, 17, 1, false);
    private final Field f265_DFHPF7 = Field.alphanumeric(s_DFHAID, 18, 1, false);
    private final Field f266_DFHPF8 = Field.alphanumeric(s_DFHAID, 19, 1, false);
    private final Field f267_DFHPF9 = Field.alphanumeric(s_DFHAID, 20, 1, false);
    private final Field f268_DFHPF10 = Field.alphanumeric(s_DFHAID, 21, 1, false);
    private final Field f269_DFHPF11 = Field.alphanumeric(s_DFHAID, 22, 1, false);
    private final Field f270_DFHPF12 = Field.alphanumeric(s_DFHAID, 23, 1, false);
    private final Field f271_DFHPF13 = Field.alphanumeric(s_DFHAID, 24, 1, false);
    private final Field f272_DFHPF14 = Field.alphanumeric(s_DFHAID, 25, 1, false);
    private final Field f273_DFHPF15 = Field.alphanumeric(s_DFHAID, 26, 1, false);
    private final Field f274_DFHPF16 = Field.alphanumeric(s_DFHAID, 27, 1, false);
    private final Field f275_DFHPF17 = Field.alphanumeric(s_DFHAID, 28, 1, false);
    private final Field f276_DFHPF18 = Field.alphanumeric(s_DFHAID, 29, 1, false);
    private final Field f277_DFHPF19 = Field.alphanumeric(s_DFHAID, 30, 1, false);
    private final Field f278_DFHPF20 = Field.alphanumeric(s_DFHAID, 31, 1, false);
    private final Field f279_DFHPF21 = Field.alphanumeric(s_DFHAID, 32, 1, false);
    private final Field f280_DFHPF22 = Field.alphanumeric(s_DFHAID, 33, 1, false);
    private final Field f281_DFHPF23 = Field.alphanumeric(s_DFHAID, 34, 1, false);
    private final Field f282_DFHPF24 = Field.alphanumeric(s_DFHAID, 35, 1, false);
    private final Field f283_WS_UCTRANS = Field.binary(s_WS_UCTRANS, 0, 8, 0, true, false);
    private final Field f284_STORED_UCTRANS = Field.binary(s_STORED_UCTRANS, 0, 8, 0, true, false);
    private final Field f285_COMM_DOB_SPLIT = Field.group(s_COMM_DOB_SPLIT, 0, 8);
    private final Field f286_COMM_DOB_SPLIT_DD = Field.zoned(s_COMM_DOB_SPLIT, 0, 2, 0, false, false, false);
    private final Field f287_COMM_DOB_SPLIT_MM = Field.zoned(s_COMM_DOB_SPLIT, 2, 2, 0, false, false, false);
    private final Field f288_COMM_DOB_SPLIT_YYYY = Field.zoned(s_COMM_DOB_SPLIT, 4, 4, 0, false, false, false);
    private final Field f289_COMM_ADDR_SPLIT = Field.group(s_COMM_ADDR_SPLIT, 0, 160);
    private final Field f295_COMM_DOBX_DD = Field.alphanumeric(s_COMM_DOB_UPD_FORMAT, 0, 2, false);
    private final Field f296_COMM_DOBX_MM = Field.alphanumeric(s_COMM_DOB_UPD_FORMAT, 2, 2, false);
    private final Field f297_COMM_DOBX_YYYY = Field.alphanumeric(s_COMM_DOB_UPD_FORMAT, 4, 4, false);
    private final Field f298_COMM_DOB_UPD_9 = Field.group(s_COMM_DOB_UPD_FORMAT, 0, 8);
    private final Field f304_COMM_CS_REVIEWX_DD = Field.alphanumeric(s_COMM_CS_REVIEW_UPD_FORMAT, 0, 2, false);
    private final Field f305_COMM_CS_REVIEWX_MM = Field.alphanumeric(s_COMM_CS_REVIEW_UPD_FORMAT, 2, 2, false);
    private final Field f306_COMM_CS_REVIEWX_YYYY = Field.alphanumeric(s_COMM_CS_REVIEW_UPD_FORMAT, 4, 4, false);
    private final Field f307_COMM_CS_REVIEW_UPD_9 = Field.group(s_COMM_CS_REVIEW_UPD_FORMAT, 0, 8);
    private final Field f313_CREDIT_SCORE_X = Field.alphanumeric(s_CREDIT_SCORE_UPD_FORMAT, 0, 3, false);
    private final Field f315_CREDIT_SCORE_9 = Field.zoned(s_CREDIT_SCORE_UPD_FORMAT, 0, 3, 0, false, false, false);
    private final Field f316_COMM_ADDR_UPD_SPLIT = Field.group(s_COMM_ADDR_UPD_SPLIT, 0, 160);
    private final Field f320_INQCUST_COMMAREA = Field.group(s_INQCUST_COMMAREA, 0, 269);
    private final Field f322_INQCUST_SCODE = Field.alphanumeric(s_INQCUST_COMMAREA, 4, 6, false);
    private final Field f323_INQCUST_CUSTNO = Field.zoned(s_INQCUST_COMMAREA, 10, 10, 0, false, false, false);
    private final Field f324_INQCUST_NAME = Field.alphanumeric(s_INQCUST_COMMAREA, 20, 60, false);
    private final Field f325_INQCUST_ADDR = Field.alphanumeric(s_INQCUST_COMMAREA, 80, 160, false);
    private final Field f326_INQCUST_DOB = Field.group(s_INQCUST_COMMAREA, 240, 8);
    private final Field f330_INQCUST_CREDIT_SCORE = Field.zoned(s_INQCUST_COMMAREA, 248, 3, 0, false, false, false);
    private final Field f332_INQCUST_CS_REVIEW_DD = Field.zoned(s_INQCUST_COMMAREA, 251, 2, 0, false, false, false);
    private final Field f333_INQCUST_CS_REVIEW_MM = Field.zoned(s_INQCUST_COMMAREA, 253, 2, 0, false, false, false);
    private final Field f334_INQCUST_CS_REVIEW_YYYY = Field.zoned(s_INQCUST_COMMAREA, 255, 4, 0, false, false, false);
    private final Field f337_INQCUST_PCB_POINTER = Field.group(s_INQCUST_COMMAREA, 261, 8);
    private final Field f338_DELCUS_COMMAREA = Field.group(s_DELCUS_COMMAREA, 0, 261);
    private final Field f340_COMM_SCODE = Field.alphanumeric(s_DELCUS_COMMAREA, 4, 6, false);
    private final Field f341_COMM_CUSTNO = Field.alphanumeric(s_DELCUS_COMMAREA, 10, 10, false);
    private final Field f355_COMM_DEL_SUCCESS = Field.alphanumeric(s_DELCUS_COMMAREA, 259, 1, false);
    private final Field f356_COMM_DEL_FAIL_CD = Field.alphanumeric(s_DELCUS_COMMAREA, 260, 1, false);
    private final Field f357_UPDCUST_COMMAREA = Field.group(s_UPDCUST_COMMAREA, 0, 261);
    private final Field f359_COMM_SCODE = Field.alphanumeric(s_UPDCUST_COMMAREA, 4, 6, false);
    private final Field f360_COMM_CUSTNO = Field.alphanumeric(s_UPDCUST_COMMAREA, 10, 10, false);
    private final Field f361_COMM_NAME = Field.alphanumeric(s_UPDCUST_COMMAREA, 20, 60, false);
    private final Field f362_COMM_ADDR = Field.alphanumeric(s_UPDCUST_COMMAREA, 80, 160, false);
    private final Field f363_COMM_DOB = Field.zoned(s_UPDCUST_COMMAREA, 240, 8, 0, false, false, false);
    private final Field f368_COMM_CREDIT_SCORE = Field.zoned(s_UPDCUST_COMMAREA, 248, 3, 0, false, false, false);
    private final Field f369_COMM_CS_REVIEW_DATE = Field.zoned(s_UPDCUST_COMMAREA, 251, 8, 0, false, false, false);
    private final Field f371_COMM_CS_DAY = Field.zoned(s_UPDCUST_COMMAREA, 251, 2, 0, false, false, false);
    private final Field f372_COMM_CS_MONTH = Field.zoned(s_UPDCUST_COMMAREA, 253, 2, 0, false, false, false);
    private final Field f373_COMM_CS_YEAR = Field.zoned(s_UPDCUST_COMMAREA, 255, 4, 0, false, false, false);
    private final Field f374_COMM_UPD_SUCCESS = Field.alphanumeric(s_UPDCUST_COMMAREA, 259, 1, false);
    private final Field f375_COMM_UPD_FAIL_CD = Field.alphanumeric(s_UPDCUST_COMMAREA, 260, 1, false);
    private final Field f376_WS_COMM_AREA = Field.group(s_WS_COMM_AREA, 0, 266);
    private final Field f377_WS_COMM_TERM = Field.binary(s_WS_COMM_AREA, 0, 8, 0, true, false);
    private final Field f383_WS_COMM_DOB = Field.zoned(s_WS_COMM_AREA, 244, 8, 0, false, false, false);
    private final Field f384_WS_COMM_CREDIT_SCORE = Field.zoned(s_WS_COMM_AREA, 252, 3, 0, false, false, false);
    private final Field f385_WS_COMM_CS_REVIEW_DATE = Field.zoned(s_WS_COMM_AREA, 255, 8, 0, false, false, false);
    private final Field f389_WS_VALIDATE_NAME = Field.alphanumeric(s_WS_VALIDATE_NAME, 0, 60, false);
    private final Field f390_WS_UNSTR_TITLE = Field.alphanumeric(s_WS_UNSTR_TITLE, 0, 9, false);
    private final Field f397_DFHBMASK = Field.alphanumeric(s_DFHBMSCA, 4, 1, false);
    private final Field f403_DFHBMFSE = Field.alphanumeric(s_DFHBMSCA, 10, 1, false);
    private final Field f404_DFHBMPRF = Field.alphanumeric(s_DFHBMSCA, 11, 1, false);
    private final Field f427_DFHGREEN = Field.alphanumeric(s_DFHBMSCA, 34, 1, false);
    private final Field f430_DFHNEUTR = Field.alphanumeric(s_DFHBMSCA, 37, 1, false);
    private final Field f435_DFHUNDLN = Field.alphanumeric(s_DFHBMSCA, 42, 1, false);
    private final Field f460_WS_U_TIME = Field.packed(s_WS_U_TIME, 0, 15, 0, true);
    private final Field f461_WS_ORIG_DATE = Field.alphanumeric(s_WS_ORIG_DATE, 0, 10, false);
    private final Field f475_WS_TIME_NOW = Field.zoned(s_WS_TIME_DATA, 0, 6, 0, false, false, false);
    private final Field f477_WS_TIME_NOW_GRP_HH = Field.zoned(s_WS_TIME_DATA, 0, 2, 0, false, false, false);
    private final Field f478_WS_TIME_NOW_GRP_MM = Field.zoned(s_WS_TIME_DATA, 2, 2, 0, false, false, false);
    private final Field f481_ABNDINFO_REC = Field.group(s_ABNDINFO_REC, 0, 681);
    private final Field f483_ABND_UTIME_KEY = Field.packed(s_ABNDINFO_REC, 0, 15, 0, true);
    private final Field f484_ABND_TASKNO_KEY = Field.zoned(s_ABNDINFO_REC, 8, 4, 0, false, false, false);
    private final Field f485_ABND_APPLID = Field.alphanumeric(s_ABNDINFO_REC, 12, 8, false);
    private final Field f486_ABND_TRANID = Field.alphanumeric(s_ABNDINFO_REC, 20, 4, false);
    private final Field f487_ABND_DATE = Field.alphanumeric(s_ABNDINFO_REC, 24, 10, false);
    private final Field f488_ABND_TIME = Field.alphanumeric(s_ABNDINFO_REC, 34, 8, false);
    private final Field f489_ABND_CODE = Field.alphanumeric(s_ABNDINFO_REC, 42, 4, false);
    private final Field f490_ABND_PROGRAM = Field.alphanumeric(s_ABNDINFO_REC, 46, 8, false);
    private final Field f491_ABND_RESPCODE = Field.zoned(s_ABNDINFO_REC, 54, 8, 0, true, true, true);
    private final Field f492_ABND_RESP2CODE = Field.zoned(s_ABNDINFO_REC, 63, 8, 0, true, true, true);
    private final Field f493_ABND_SQLCODE = Field.zoned(s_ABNDINFO_REC, 72, 8, 0, true, true, true);
    private final Field f494_ABND_FREEFORM = Field.alphanumeric(s_ABNDINFO_REC, 81, 600, false);
    private final Field f495_DFHCOMMAREA = Field.group(s_DFHCOMMAREA, 0, 266);
    private final Field f496_COMM_TERM = Field.binary(s_DFHCOMMAREA, 0, 8, 0, true, false);
    private final Field f497_COMM_EYE = Field.alphanumeric(s_DFHCOMMAREA, 4, 4, false);
    private final Field f498_COMM_SCODE = Field.alphanumeric(s_DFHCOMMAREA, 8, 6, false);
    private final Field f499_COMM_CUSTNO = Field.alphanumeric(s_DFHCOMMAREA, 14, 10, false);
    private final Field f500_COMM_NAME = Field.alphanumeric(s_DFHCOMMAREA, 24, 60, false);
    private final Field f501_COMM_ADDR = Field.alphanumeric(s_DFHCOMMAREA, 84, 160, false);
    private final Field f502_COMM_DOB = Field.zoned(s_DFHCOMMAREA, 244, 8, 0, false, false, false);
    private final Field f503_COMM_CREDIT_SCORE = Field.zoned(s_DFHCOMMAREA, 252, 3, 0, false, false, false);
    private final Field f504_COMM_CS_REVIEW_DATE = Field.zoned(s_DFHCOMMAREA, 255, 8, 0, false, false, false);
    private final Field f507_COMM_UPD = Field.alphanumeric(s_DFHCOMMAREA, 265, 1, false);
    private final Field f509_EIBTIME = Field.packed(s_DFHEIBLK, 0, 7, 0, true);
    private final Field f510_EIBDATE = Field.packed(s_DFHEIBLK, 4, 7, 0, true);
    private final Field f511_EIBTRNID = Field.alphanumeric(s_DFHEIBLK, 8, 4, false);
    private final Field f512_EIBTASKN = Field.packed(s_DFHEIBLK, 12, 7, 0, true);
    private final Field f513_EIBTRMID = Field.alphanumeric(s_DFHEIBLK, 16, 4, false);
    private final Field f516_EIBCALEN = Field.binary(s_DFHEIBLK, 24, 4, 0, true, false);
    private final Field f517_EIBAID = Field.alphanumeric(s_DFHEIBLK, 26, 1, false);
    private final Field f537_EIBRESP = Field.binary(s_DFHEIBLK, 76, 8, 0, true, false);
    private final Field f538_EIBRESP2 = Field.binary(s_DFHEIBLK, 80, 8, 0, true, false);
    private final Field f540_GG_RETURN_CODE = Field.binary(s_GG_RETURN_CODE, 0, 4, 0, true, false);
    private long f2_WS_CICS_RESP;  // WS-CICS-RESP PIC S9(8) BINARY
    private long f3_WS_CICS_RESP2;  // WS-CICS-RESP2 PIC S9(8) BINARY
    private String f6_WS_CICS_FAIL_MSG;  // WS-CICS-FAIL-MSG PIC X(70)
    private String f13_VALID_DATA_SW;  // VALID-DATA-SW PIC X
    private String f15_SEND_FLAG;  // SEND-FLAG PIC X
    private BigDecimal f17_ACTION_NUM;  // ACTION-NUM PIC 9 DISPLAY
    private long f19_RESPONSE_CODE;  // RESPONSE-CODE PIC S9(8) BINARY
    private String f20_COMMUNICATION_AREA;  // COMMUNICATION-AREA PIC X
    private String f290_COMM_ADDR_SPLIT1;  // COMM-ADDR-SPLIT1 PIC X(60)
    private String f291_COMM_ADDR_SPLIT2;  // COMM-ADDR-SPLIT2 PIC X(60)
    private String f292_COMM_ADDR_SPLIT3;  // COMM-ADDR-SPLIT3 PIC X(40)
    private String f317_COMM_ADDR_UPD1;  // COMM-ADDR-UPD1 PIC X(60)
    private String f318_COMM_ADDR_UPD2;  // COMM-ADDR-UPD2 PIC X(60)
    private String f319_COMM_ADDR_UPD3;  // COMM-ADDR-UPD3 PIC X(40)
    private String f378_WS_COMM_EYE;  // WS-COMM-EYE PIC X(4)
    private String f379_WS_COMM_SCODE;  // WS-COMM-SCODE PIC X(6)
    private String f380_WS_COMM_CUSTNO;  // WS-COMM-CUSTNO PIC X(10)
    private String f381_WS_COMM_NAME;  // WS-COMM-NAME PIC X(60)
    private String f382_WS_COMM_ADDR;  // WS-COMM-ADDR PIC X(160)
    private String f386_WS_COMM_DEL_SUCCESS;  // WS-COMM-DEL-SUCCESS PIC X
    private String f387_WS_COMM_DEL_FAIL_CD;  // WS-COMM-DEL-FAIL-CD PIC X
    private String f388_WS_COMM_UPDATE;  // WS-COMM-UPDATE PIC X
    private String f391_WS_TITLE_VALID;  // WS-TITLE-VALID PIC X
    private String f469_WS_ORIG_DATE_DD_X;  // WS-ORIG-DATE-DD-X PIC XX
    private String f471_WS_ORIG_DATE_MM_X;  // WS-ORIG-DATE-MM-X PIC XX
    private String f473_WS_ORIG_DATE_YYYY_X;  // WS-ORIG-DATE-YYYY-X PIC X(4)
    private String f480_WS_ABEND_PGM;  // WS-ABEND-PGM PIC X(8)
    /** WS-COMM-AREA's bytes, its typed fields written into them first. */
    private Field pack_f376_WS_COMM_AREA() {
        Cobol.putText(Field.alphanumeric(s_WS_COMM_AREA, 4, 4, false), f378_WS_COMM_EYE, CS);
        Cobol.putText(Field.alphanumeric(s_WS_COMM_AREA, 8, 6, false), f379_WS_COMM_SCODE, CS);
        Cobol.putText(Field.alphanumeric(s_WS_COMM_AREA, 14, 10, false), f380_WS_COMM_CUSTNO, CS);
        Cobol.putText(Field.alphanumeric(s_WS_COMM_AREA, 24, 60, false), f381_WS_COMM_NAME, CS);
        Cobol.putText(Field.alphanumeric(s_WS_COMM_AREA, 84, 160, false), f382_WS_COMM_ADDR, CS);
        Cobol.putText(Field.alphanumeric(s_WS_COMM_AREA, 263, 1, false), f386_WS_COMM_DEL_SUCCESS, CS);
        Cobol.putText(Field.alphanumeric(s_WS_COMM_AREA, 264, 1, false), f387_WS_COMM_DEL_FAIL_CD, CS);
        Cobol.putText(Field.alphanumeric(s_WS_COMM_AREA, 265, 1, false), f388_WS_COMM_UPDATE, CS);
        return f376_WS_COMM_AREA;
    }

    /** WS-COMM-AREA's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_f376_WS_COMM_AREA() {
        f378_WS_COMM_EYE = Cobol.text(Field.alphanumeric(s_WS_COMM_AREA, 4, 4, false), CS);
        f379_WS_COMM_SCODE = Cobol.text(Field.alphanumeric(s_WS_COMM_AREA, 8, 6, false), CS);
        f380_WS_COMM_CUSTNO = Cobol.text(Field.alphanumeric(s_WS_COMM_AREA, 14, 10, false), CS);
        f381_WS_COMM_NAME = Cobol.text(Field.alphanumeric(s_WS_COMM_AREA, 24, 60, false), CS);
        f382_WS_COMM_ADDR = Cobol.text(Field.alphanumeric(s_WS_COMM_AREA, 84, 160, false), CS);
        f386_WS_COMM_DEL_SUCCESS = Cobol.text(Field.alphanumeric(s_WS_COMM_AREA, 263, 1, false), CS);
        f387_WS_COMM_DEL_FAIL_CD = Cobol.text(Field.alphanumeric(s_WS_COMM_AREA, 264, 1, false), CS);
        f388_WS_COMM_UPDATE = Cobol.text(Field.alphanumeric(s_WS_COMM_AREA, 265, 1, false), CS);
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

    /** COMM-ADDR-SPLIT's bytes, its typed fields written into them first. */
    private Field pack_f289_COMM_ADDR_SPLIT() {
        Cobol.putText(Field.alphanumeric(s_COMM_ADDR_SPLIT, 0, 60, false), f290_COMM_ADDR_SPLIT1, CS);
        Cobol.putText(Field.alphanumeric(s_COMM_ADDR_SPLIT, 60, 60, false), f291_COMM_ADDR_SPLIT2, CS);
        Cobol.putText(Field.alphanumeric(s_COMM_ADDR_SPLIT, 120, 40, false), f292_COMM_ADDR_SPLIT3, CS);
        return f289_COMM_ADDR_SPLIT;
    }

    /** COMM-ADDR-SPLIT's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_f289_COMM_ADDR_SPLIT() {
        f290_COMM_ADDR_SPLIT1 = Cobol.text(Field.alphanumeric(s_COMM_ADDR_SPLIT, 0, 60, false), CS);
        f291_COMM_ADDR_SPLIT2 = Cobol.text(Field.alphanumeric(s_COMM_ADDR_SPLIT, 60, 60, false), CS);
        f292_COMM_ADDR_SPLIT3 = Cobol.text(Field.alphanumeric(s_COMM_ADDR_SPLIT, 120, 40, false), CS);
    }

    /** COMM-ADDR-UPD-SPLIT's bytes, its typed fields written into them first. */
    private Field pack_f316_COMM_ADDR_UPD_SPLIT() {
        Cobol.putText(Field.alphanumeric(s_COMM_ADDR_UPD_SPLIT, 0, 60, false), f317_COMM_ADDR_UPD1, CS);
        Cobol.putText(Field.alphanumeric(s_COMM_ADDR_UPD_SPLIT, 60, 60, false), f318_COMM_ADDR_UPD2, CS);
        Cobol.putText(Field.alphanumeric(s_COMM_ADDR_UPD_SPLIT, 120, 40, false), f319_COMM_ADDR_UPD3, CS);
        return f316_COMM_ADDR_UPD_SPLIT;
    }

    /** COMM-ADDR-UPD-SPLIT's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_f316_COMM_ADDR_UPD_SPLIT() {
        f317_COMM_ADDR_UPD1 = Cobol.text(Field.alphanumeric(s_COMM_ADDR_UPD_SPLIT, 0, 60, false), CS);
        f318_COMM_ADDR_UPD2 = Cobol.text(Field.alphanumeric(s_COMM_ADDR_UPD_SPLIT, 60, 60, false), CS);
        f319_COMM_ADDR_UPD3 = Cobol.text(Field.alphanumeric(s_COMM_ADDR_UPD_SPLIT, 120, 40, false), CS);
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
            java.util.Map.entry("AH999", 53),
            java.util.Map.entry("AH010", 52),
            java.util.Map.entry("ABEND-HANDLING", 51),
            java.util.Map.entry("PCD999", 50),
            java.util.Map.entry("PCD010", 49),
            java.util.Map.entry("PROT-CUST-DATA", 48),
            java.util.Map.entry("PTD999", 47),
            java.util.Map.entry("PTD10", 46),
            java.util.Map.entry("POPULATE-TIME-DATE", 45),
            java.util.Map.entry("ATT999", 44),
            java.util.Map.entry("ATT010", 43),
            java.util.Map.entry("ABEND-THIS-TASK", 42),
            java.util.Map.entry("STM999", 41),
            java.util.Map.entry("STM010", 40),
            java.util.Map.entry("SEND-TERMINATION-MSG", 39),
            java.util.Map.entry("RTD999", 38),
            java.util.Map.entry("RTD010", 37),
            java.util.Map.entry("RESTORE-TERM-DEF", 36),
            java.util.Map.entry("STD999", 35),
            java.util.Map.entry("STD010", 34),
            java.util.Map.entry("STORE-TERM-DEF", 33),
            java.util.Map.entry("SM999", 32),
            java.util.Map.entry("SM010", 31),
            java.util.Map.entry("SEND-MAP", 30),
            java.util.Map.entry("UCD999", 29),
            java.util.Map.entry("UCD010", 28),
            java.util.Map.entry("UNPROT-CUST-DATA", 27),
            java.util.Map.entry("UPDCD999", 26),
            java.util.Map.entry("UPDCD010", 25),
            java.util.Map.entry("UPDATE-CUST-DATA", 24),
            java.util.Map.entry("DCD999", 23),
            java.util.Map.entry("DCD010", 22),
            java.util.Map.entry("DEL-CUST-DATA", 21),
            java.util.Map.entry("GCD999", 20),
            java.util.Map.entry("GCD010", 19),
            java.util.Map.entry("GET-CUST-DATA", 18),
            java.util.Map.entry("VD999", 17),
            java.util.Map.entry("VD010", 16),
            java.util.Map.entry("VALIDATE-DATA", 15),
            java.util.Map.entry("ED2999", 14),
            java.util.Map.entry("ED2010", 13),
            java.util.Map.entry("EDIT-DATA2", 12),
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

    private void in_Bnk1dcsWsCommArea(Bnk1dcsWsCommArea d, Storage s, int base) {
        if (d == null) {
            return;
        }
        Cobol.move(d.getWsCommTerm() == null ? BigDecimal.ZERO : new BigDecimal(d.getWsCommTerm().toString()), Field.binary(s, base + 0, 8, 0, true, false), CS);
        Cobol.move(d.getWsCommEye() == null ? "" : d.getWsCommEye(), Field.alphanumeric(s, base + 4, 4, false), CS);
        Cobol.move(d.getWsCommScode() == null ? "" : d.getWsCommScode(), Field.alphanumeric(s, base + 8, 6, false), CS);
        Cobol.move(d.getWsCommCustno() == null ? "" : d.getWsCommCustno(), Field.alphanumeric(s, base + 14, 10, false), CS);
        Cobol.move(d.getWsCommName() == null ? "" : d.getWsCommName(), Field.alphanumeric(s, base + 24, 60, false), CS);
        Cobol.move(d.getWsCommAddr() == null ? "" : d.getWsCommAddr(), Field.alphanumeric(s, base + 84, 160, false), CS);
        Cobol.move(d.getWsCommDob() == null ? BigDecimal.ZERO : new BigDecimal(d.getWsCommDob().toString()), Field.zoned(s, base + 244, 8, 0, false, false, false), CS);
        Cobol.move(d.getWsCommCreditScore() == null ? BigDecimal.ZERO : new BigDecimal(d.getWsCommCreditScore().toString()), Field.zoned(s, base + 252, 3, 0, false, false, false), CS);
        Cobol.move(d.getWsCommCsReviewDate() == null ? BigDecimal.ZERO : new BigDecimal(d.getWsCommCsReviewDate().toString()), Field.zoned(s, base + 255, 8, 0, false, false, false), CS);
        Cobol.move(d.getWsCommDelSuccess() == null ? "" : d.getWsCommDelSuccess(), Field.alphanumeric(s, base + 263, 1, false), CS);
        Cobol.move(d.getWsCommDelFailCd() == null ? "" : d.getWsCommDelFailCd(), Field.alphanumeric(s, base + 264, 1, false), CS);
        Cobol.move(d.getWsCommUpdate() == null ? "" : d.getWsCommUpdate(), Field.alphanumeric(s, base + 265, 1, false), CS);
    }

    private void fill_Bnk1dcsWsCommArea(Bnk1dcsWsCommArea d, Storage s, int base) {
        d.setWsCommTerm(Cobol.num(Field.binary(s, base + 0, 8, 0, true, false), CS).intValue());
        d.setWsCommEye(Cobol.text(Field.alphanumeric(s, base + 4, 4, false), CS));
        d.setWsCommScode(Cobol.text(Field.alphanumeric(s, base + 8, 6, false), CS));
        d.setWsCommCustno(Cobol.text(Field.alphanumeric(s, base + 14, 10, false), CS));
        d.setWsCommName(Cobol.text(Field.alphanumeric(s, base + 24, 60, false), CS));
        d.setWsCommAddr(Cobol.text(Field.alphanumeric(s, base + 84, 160, false), CS));
        d.setWsCommDob(Cobol.num(Field.zoned(s, base + 244, 8, 0, false, false, false), CS).intValue());
        d.setWsCommCreditScore(Cobol.num(Field.zoned(s, base + 252, 3, 0, false, false, false), CS).intValue());
        d.setWsCommCsReviewDate(Cobol.num(Field.zoned(s, base + 255, 8, 0, false, false, false), CS).intValue());
        d.setWsCommDelSuccess(Cobol.text(Field.alphanumeric(s, base + 263, 1, false), CS));
        d.setWsCommDelFailCd(Cobol.text(Field.alphanumeric(s, base + 264, 1, false), CS));
        d.setWsCommUpdate(Cobol.text(Field.alphanumeric(s, base + 265, 1, false), CS));
    }

    private Bnk1dcsWsCommArea out_Bnk1dcsWsCommArea(Storage s, int base) {
        Bnk1dcsWsCommArea d = new Bnk1dcsWsCommArea();
        fill_Bnk1dcsWsCommArea(d, s, base);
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

    private void in_UpdcustDfhcommarea(UpdcustDfhcommarea d, Storage s, int base) {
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
        Cobol.move(d.getCommUpdSuccess() == null ? "" : d.getCommUpdSuccess(), Field.alphanumeric(s, base + 259, 1, false), CS);
        Cobol.move(d.getCommUpdFailCd() == null ? "" : d.getCommUpdFailCd(), Field.alphanumeric(s, base + 260, 1, false), CS);
    }

    private void fill_UpdcustDfhcommarea(UpdcustDfhcommarea d, Storage s, int base) {
        d.setCommEye(Cobol.text(Field.alphanumeric(s, base + 0, 4, false), CS));
        d.setCommScode(Cobol.text(Field.alphanumeric(s, base + 4, 6, false), CS));
        d.setCommCustno(Cobol.text(Field.alphanumeric(s, base + 10, 10, false), CS));
        d.setCommName(Cobol.text(Field.alphanumeric(s, base + 20, 60, false), CS));
        d.setCommAddr(Cobol.text(Field.alphanumeric(s, base + 80, 160, false), CS));
        d.setCommDob(Cobol.num(Field.zoned(s, base + 240, 8, 0, false, false, false), CS).intValue());
        d.setCommCreditScore(Cobol.num(Field.zoned(s, base + 248, 3, 0, false, false, false), CS).intValue());
        d.setCommCsReviewDate(Cobol.num(Field.zoned(s, base + 251, 8, 0, false, false, false), CS).intValue());
        d.setCommUpdSuccess(Cobol.text(Field.alphanumeric(s, base + 259, 1, false), CS));
        d.setCommUpdFailCd(Cobol.text(Field.alphanumeric(s, base + 260, 1, false), CS));
    }

    private UpdcustDfhcommarea out_UpdcustDfhcommarea(Storage s, int base) {
        UpdcustDfhcommarea d = new UpdcustDfhcommarea();
        fill_UpdcustDfhcommarea(d, s, base);
        return d;
    }


    private final DatasetResolver datasets;
    private final CobolFiles files;
    private final MainframeClock clock;

    public Bnk1dcsService(DatasetResolver datasets, CobolFiles files, MainframeClock clock) {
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
        System.arraycopy(IMAGE_s_BNK1DCI, 0, s_BNK1DCI.bytes, 0, IMAGE_s_BNK1DCI.length);
        System.arraycopy(IMAGE_s_DFHAID, 0, s_DFHAID.bytes, 0, IMAGE_s_DFHAID.length);
        System.arraycopy(IMAGE_s_WS_UCTRANS, 0, s_WS_UCTRANS.bytes, 0, IMAGE_s_WS_UCTRANS.length);
        System.arraycopy(IMAGE_s_STORED_UCTRANS, 0, s_STORED_UCTRANS.bytes, 0, IMAGE_s_STORED_UCTRANS.length);
        System.arraycopy(IMAGE_s_COMM_DOB_SPLIT, 0, s_COMM_DOB_SPLIT.bytes, 0, IMAGE_s_COMM_DOB_SPLIT.length);
        System.arraycopy(IMAGE_s_COMM_ADDR_SPLIT, 0, s_COMM_ADDR_SPLIT.bytes, 0, IMAGE_s_COMM_ADDR_SPLIT.length);
        System.arraycopy(IMAGE_s_COMM_DOB_UPD_FORMAT, 0, s_COMM_DOB_UPD_FORMAT.bytes, 0, IMAGE_s_COMM_DOB_UPD_FORMAT.length);
        System.arraycopy(IMAGE_s_COMM_CS_REVIEW_UPD_FORMAT, 0, s_COMM_CS_REVIEW_UPD_FORMAT.bytes, 0, IMAGE_s_COMM_CS_REVIEW_UPD_FORMAT.length);
        System.arraycopy(IMAGE_s_CREDIT_SCORE_UPD_FORMAT, 0, s_CREDIT_SCORE_UPD_FORMAT.bytes, 0, IMAGE_s_CREDIT_SCORE_UPD_FORMAT.length);
        System.arraycopy(IMAGE_s_COMM_ADDR_UPD_SPLIT, 0, s_COMM_ADDR_UPD_SPLIT.bytes, 0, IMAGE_s_COMM_ADDR_UPD_SPLIT.length);
        System.arraycopy(IMAGE_s_INQCUST_COMMAREA, 0, s_INQCUST_COMMAREA.bytes, 0, IMAGE_s_INQCUST_COMMAREA.length);
        System.arraycopy(IMAGE_s_DELCUS_COMMAREA, 0, s_DELCUS_COMMAREA.bytes, 0, IMAGE_s_DELCUS_COMMAREA.length);
        System.arraycopy(IMAGE_s_UPDCUST_COMMAREA, 0, s_UPDCUST_COMMAREA.bytes, 0, IMAGE_s_UPDCUST_COMMAREA.length);
        System.arraycopy(IMAGE_s_WS_COMM_AREA, 0, s_WS_COMM_AREA.bytes, 0, IMAGE_s_WS_COMM_AREA.length);
        System.arraycopy(IMAGE_s_WS_VALIDATE_NAME, 0, s_WS_VALIDATE_NAME.bytes, 0, IMAGE_s_WS_VALIDATE_NAME.length);
        System.arraycopy(IMAGE_s_WS_UNSTR_TITLE, 0, s_WS_UNSTR_TITLE.bytes, 0, IMAGE_s_WS_UNSTR_TITLE.length);
        System.arraycopy(IMAGE_s_DFHBMSCA, 0, s_DFHBMSCA.bytes, 0, IMAGE_s_DFHBMSCA.length);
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
        f290_COMM_ADDR_SPLIT1 = "                                                            ";
        f291_COMM_ADDR_SPLIT2 = "                                                            ";
        f292_COMM_ADDR_SPLIT3 = "                                        ";
        f317_COMM_ADDR_UPD1 = "                                                            ";
        f318_COMM_ADDR_UPD2 = "                                                            ";
        f319_COMM_ADDR_UPD3 = "                                        ";
        f378_WS_COMM_EYE = "    ";
        f379_WS_COMM_SCODE = "      ";
        f380_WS_COMM_CUSTNO = "          ";
        f381_WS_COMM_NAME = "                                                            ";
        f382_WS_COMM_ADDR = "                                                                                                                                                                ";
        f386_WS_COMM_DEL_SUCCESS = " ";
        f387_WS_COMM_DEL_FAIL_CD = " ";
        f388_WS_COMM_UPDATE = " ";
        f391_WS_TITLE_VALID = " ";
        f469_WS_ORIG_DATE_DD_X = "  ";
        f471_WS_ORIG_DATE_MM_X = "  ";
        f473_WS_ORIG_DATE_YYYY_X = "    ";
        f480_WS_ABEND_PGM = "ABNDPROC";
    }

    /** The program run on its own (no JCL step, no CICS task, no caller): the PROCEDURE DIVISION from its
     *  initial storage; RETURN-CODE. */
    public int runProgram() {
        initialState();
        resetPerform();
        try {
            perform(0, 53);
        } catch (Goback g) {
            // the program ended
        }
        return Cobol.num(f540_GG_RETURN_CODE, CS).intValue();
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
            Cobol.move(task.transid(), f511_EIBTRNID, CS);
            Cobol.move(task.termid() == null ? "" : task.termid(), f513_EIBTRMID, CS);
            Cobol.store(f512_EIBTASKN, BigDecimal.valueOf(task.taskNumber()), false, CS);
            java.time.LocalDateTime now = task.now();
            Cobol.store(f510_EIBDATE, BigDecimal.valueOf((now.getYear() - 1900) * 1000L + now.getDayOfYear()), false, CS);
            Cobol.store(f509_EIBTIME, BigDecimal.valueOf(now.getHour() * 10000L + now.getMinute() * 100L + now.getSecond()), false, CS);
            switch (task.aid() == null ? "" : task.aid()) {
                case "NULL" -> Cobol.move(f247_DFHNULL, f517_EIBAID, CS);
                case "ENTER" -> Cobol.move(f248_DFHENTER, f517_EIBAID, CS);
                case "CLEAR" -> Cobol.move(f249_DFHCLEAR, f517_EIBAID, CS);
                case "CLRP" -> Cobol.move(f250_DFHCLRP, f517_EIBAID, CS);
                case "PEN" -> Cobol.move(f251_DFHPEN, f517_EIBAID, CS);
                case "OPID" -> Cobol.move(f252_DFHOPID, f517_EIBAID, CS);
                case "MSRE" -> Cobol.move(f253_DFHMSRE, f517_EIBAID, CS);
                case "STRF" -> Cobol.move(f254_DFHSTRF, f517_EIBAID, CS);
                case "TRIG" -> Cobol.move(f255_DFHTRIG, f517_EIBAID, CS);
                case "PA1" -> Cobol.move(f256_DFHPA1, f517_EIBAID, CS);
                case "PA2" -> Cobol.move(f257_DFHPA2, f517_EIBAID, CS);
                case "PA3" -> Cobol.move(f258_DFHPA3, f517_EIBAID, CS);
                case "PF1" -> Cobol.move(f259_DFHPF1, f517_EIBAID, CS);
                case "PF2" -> Cobol.move(f260_DFHPF2, f517_EIBAID, CS);
                case "PF3" -> Cobol.move(f261_DFHPF3, f517_EIBAID, CS);
                case "PF4" -> Cobol.move(f262_DFHPF4, f517_EIBAID, CS);
                case "PF5" -> Cobol.move(f263_DFHPF5, f517_EIBAID, CS);
                case "PF6" -> Cobol.move(f264_DFHPF6, f517_EIBAID, CS);
                case "PF7" -> Cobol.move(f265_DFHPF7, f517_EIBAID, CS);
                case "PF8" -> Cobol.move(f266_DFHPF8, f517_EIBAID, CS);
                case "PF9" -> Cobol.move(f267_DFHPF9, f517_EIBAID, CS);
                case "PF10" -> Cobol.move(f268_DFHPF10, f517_EIBAID, CS);
                case "PF11" -> Cobol.move(f269_DFHPF11, f517_EIBAID, CS);
                case "PF12" -> Cobol.move(f270_DFHPF12, f517_EIBAID, CS);
                case "PF13" -> Cobol.move(f271_DFHPF13, f517_EIBAID, CS);
                case "PF14" -> Cobol.move(f272_DFHPF14, f517_EIBAID, CS);
                case "PF15" -> Cobol.move(f273_DFHPF15, f517_EIBAID, CS);
                case "PF16" -> Cobol.move(f274_DFHPF16, f517_EIBAID, CS);
                case "PF17" -> Cobol.move(f275_DFHPF17, f517_EIBAID, CS);
                case "PF18" -> Cobol.move(f276_DFHPF18, f517_EIBAID, CS);
                case "PF19" -> Cobol.move(f277_DFHPF19, f517_EIBAID, CS);
                case "PF20" -> Cobol.move(f278_DFHPF20, f517_EIBAID, CS);
                case "PF21" -> Cobol.move(f279_DFHPF21, f517_EIBAID, CS);
                case "PF22" -> Cobol.move(f280_DFHPF22, f517_EIBAID, CS);
                case "PF23" -> Cobol.move(f281_DFHPF23, f517_EIBAID, CS);
                case "PF24" -> Cobol.move(f282_DFHPF24, f517_EIBAID, CS);
                default -> { }
            }
            Object ca = task.hasCommarea() ? task.commarea(Object.class) : null;
            int calen = 0;
            if (ca instanceof Bnk1dcsWsCommArea x) {
                in_Bnk1dcsWsCommArea(x, s_DFHCOMMAREA, 0);
                caBack = () -> fill_Bnk1dcsWsCommArea(x, s_DFHCOMMAREA, 0);
                calen = DetCics.eibCalen(task, 266);
            } else if (ca instanceof AbndprocDfhcommarea x) {
                in_AbndprocDfhcommarea(x, s_DFHCOMMAREA, 0);
                caBack = () -> fill_AbndprocDfhcommarea(x, s_DFHCOMMAREA, 0);
                calen = DetCics.eibCalen(task, 681);
            } else if (ca instanceof DelcusDfhcommarea x) {
                in_DelcusDfhcommarea(x, s_DFHCOMMAREA, 0);
                caBack = () -> fill_DelcusDfhcommarea(x, s_DFHCOMMAREA, 0);
                calen = DetCics.eibCalen(task, 261);
            } else if (ca instanceof InqcustDfhcommarea x) {
                in_InqcustDfhcommarea(x, s_DFHCOMMAREA, 0);
                caBack = () -> fill_InqcustDfhcommarea(x, s_DFHCOMMAREA, 0);
                calen = DetCics.eibCalen(task, 269);
            } else if (ca instanceof UpdcustDfhcommarea x) {
                in_UpdcustDfhcommarea(x, s_DFHCOMMAREA, 0);
                caBack = () -> fill_UpdcustDfhcommarea(x, s_DFHCOMMAREA, 0);
                calen = DetCics.eibCalen(task, 261);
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
            Cobol.store(f516_EIBCALEN, BigDecimal.valueOf(calen), false, CS);
            try {
                try {
                    perform(0, 53);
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

    public Bnk1dcsWsCommArea handleTransaction(String transid, Bnk1dcsWsCommArea request) {
        CicsTask.Region region = CicsTask.region();
        CicsTask task = region.transaction(transid, request);
        region.run(task, "BNK1DCS", this::runTask);
        return task.returned(Bnk1dcsWsCommArea.class);
    }

    public Bnk1dcsWsCommArea handleTransaction(String transid, Bnk1dcsWsCommArea request, byte[] area) {
        CicsTask.Region region = CicsTask.region();
        CicsTask task = region.transaction(transid, request, area);
        region.run(task, "BNK1DCS", this::runTask);
        lastAnswerBytes = task.returnedBytes();
        return task.returned(Bnk1dcsWsCommArea.class);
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
                perform(0, 53);
            } catch (Goback g) {
                // the program ended
            }
            return Cobol.num(f540_GG_RETURN_CODE, CS).intValue();
        } finally {
            Cobol.swapTruncBinary(truncBefore);
            Cobol.swapNumprocPfd(pfdBefore);
        }
    }

    @Override
    protected int paragraphCount() { return 54; }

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
            case 39: return p39();
            case 40: return p40();
            case 41: return p41();
            case 42: return p42();
            case 43: return p43();
            case 44: return p44();
            case 45: return p45();
            case 46: return p46();
            case 47: return p47();
            case 48: return p48();
            case 49: return p49();
            case 50: return p50();
            case 51: return p51();
            case 52: return p52();
            case 53: return p53();
            default: throw new IllegalStateException("paragraph " + i);
        }
    }

    /** PREMIERE. */
    private int p0() {

        return 1;
    }

    /** A010. */
    private int p1() {
        // EXEC CICS HANDLE ABEND LABEL(ABEND-HANDLING) END-EXEC
        task.handleAbend("ABEND-HANDLING");
        // EVALUATE TRUE
        if ((Cobol.num(f516_EIBCALEN, CS).compareTo(BigDecimal.ZERO) == 0)) {
            // MOVE LOW-VALUE TO BNK1DCO
            Cobol.moveFigurative(Figurative.LOW_VALUES, f125_BNK1DCO, CS);
            // MOVE -1 TO CUSTNOL
            Cobol.move(DM1, f29_CUSTNOL, CS);
            // SET SEND-ERASE TO TRUE
            f15_SEND_FLAG = "1";
            // INITIALIZE WS-COMM-AREA
            pack_f376_WS_COMM_AREA();
            Cobol.moveFigurative(Figurative.ZEROS, Field.binary(f376_WS_COMM_AREA.storage(), f376_WS_COMM_AREA.offset() + 0, 8, 0, true, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_WS_COMM_AREA.storage(), f376_WS_COMM_AREA.offset() + 4, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_WS_COMM_AREA.storage(), f376_WS_COMM_AREA.offset() + 8, 6, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_WS_COMM_AREA.storage(), f376_WS_COMM_AREA.offset() + 14, 10, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_WS_COMM_AREA.storage(), f376_WS_COMM_AREA.offset() + 24, 60, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_WS_COMM_AREA.storage(), f376_WS_COMM_AREA.offset() + 84, 160, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f376_WS_COMM_AREA.storage(), f376_WS_COMM_AREA.offset() + 244, 8, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f376_WS_COMM_AREA.storage(), f376_WS_COMM_AREA.offset() + 252, 3, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f376_WS_COMM_AREA.storage(), f376_WS_COMM_AREA.offset() + 255, 8, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_WS_COMM_AREA.storage(), f376_WS_COMM_AREA.offset() + 263, 1, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_WS_COMM_AREA.storage(), f376_WS_COMM_AREA.offset() + 264, 1, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_WS_COMM_AREA.storage(), f376_WS_COMM_AREA.offset() + 265, 1, false), CS);
            unpack_f376_WS_COMM_AREA();
            // PERFORM STORE-TERM-DEF
            perform(33, 35);
            // MOVE STORED-UCTRANS TO WS-COMM-TERM
            Cobol.move(f284_STORED_UCTRANS, f377_WS_COMM_TERM, CS);
            // PERFORM SEND-MAP
            perform(30, 32);
        } else if ((((Cobol.compare(f517_EIBAID, f256_DFHPA1, CS) == 0 || Cobol.compare(f517_EIBAID, f257_DFHPA2, CS) == 0) || Cobol.compare(f517_EIBAID, f258_DFHPA3, CS) == 0))) {
            // CONTINUE
        } else if ((Cobol.compare(f517_EIBAID, f261_DFHPF3, CS) == 0)) {
            // PERFORM RESTORE-TERM-DEF
            perform(36, 38);
            // EXEC CICS RETURN TRANSID('OMEN') IMMEDIATE RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
            int[] rr1 = task.returnImmediate("OMEN".strip(), null, null);
            if (rr1[0] == 0) { caBack.run(); throw new Goback(); }
            Cobol.store(f537_EIBRESP, BigDecimal.valueOf(rr1[0]), false, CS);
            Cobol.store(f538_EIBRESP2, BigDecimal.valueOf(rr1[1]), false, CS);
            f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(rr1[0]), 8, true, false, CS);
            f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(rr1[1]), 8, true, false, CS);
        } else if ((Cobol.compare(f517_EIBAID, f263_DFHPF5, CS) == 0)) {
            // PERFORM PROCESS-MAP
            perform(3, 5);
        } else if ((Cobol.compare(f517_EIBAID, f268_DFHPF10, CS) == 0)) {
            // PERFORM PROCESS-MAP
            perform(3, 5);
        } else if (((Cobol.compare(f517_EIBAID, f246_DFHAID, CS) == 0 || Cobol.compare(f517_EIBAID, f270_DFHPF12, CS) == 0))) {
            // PERFORM RESTORE-TERM-DEF
            perform(36, 38);
            // PERFORM SEND-TERMINATION-MSG
            perform(39, 41);
            // EXEC CICS RETURN END-EXEC
            caBack.run();
            task.returnTransid(null, null);
            if (true) throw new Goback();
        } else if ((Cobol.compare(f517_EIBAID, f249_DFHCLEAR, CS) == 0)) {
            // PERFORM RESTORE-TERM-DEF
            perform(36, 38);
            // EXEC CICS SEND CONTROL ERASE FREEKB END-EXEC
            task.sendControl(null, "ERASE", "FREEKB");
            Cobol.store(f537_EIBRESP, BigDecimal.valueOf(0), false, CS);
            Cobol.store(f538_EIBRESP2, BigDecimal.valueOf(0), false, CS);
            if (0 != 0) {
                int to = condition(DetCics.condition(0));
                if (to >= 0) return GOTO | to;
            }
            // EXEC CICS RETURN END-EXEC
            caBack.run();
            task.returnTransid(null, null);
            if (true) throw new Goback();
        } else if ((Cobol.compare(f517_EIBAID, f248_DFHENTER, CS) == 0)) {
            // PERFORM PROCESS-MAP
            perform(3, 5);
        } else if (true) {
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f238_MESSAGEO, CS);
            // MOVE 'Invalid key pressed.' TO MESSAGEO
            Cobol.move("Invalid key pressed.", f238_MESSAGEO, CS);
            // MOVE -1 TO CUSTNOL
            Cobol.move(DM1, f29_CUSTNOL, CS);
            // SET SEND-DATAONLY-ALARM TO TRUE
            f15_SEND_FLAG = "3";
            // PERFORM SEND-MAP
            perform(30, 32);
        }
        // IF EIBCALEN NOT = ZERO
        if (!(Cobol.num(f516_EIBCALEN, CS).compareTo(BigDecimal.ZERO) == 0)) {
            // MOVE COMM-TERM OF DFHCOMMAREA TO WS-COMM-TERM
            Cobol.move(f496_COMM_TERM, f377_WS_COMM_TERM, CS);
            // MOVE COMM-EYE OF DFHCOMMAREA TO WS-COMM-EYE
            f378_WS_COMM_EYE = Cobol.moveText(f497_COMM_EYE, 4, CS);
            // MOVE COMM-SCODE OF DFHCOMMAREA TO WS-COMM-SCODE
            f379_WS_COMM_SCODE = Cobol.moveText(f498_COMM_SCODE, 6, CS);
            // MOVE COMM-CUSTNO OF DFHCOMMAREA TO WS-COMM-CUSTNO
            f380_WS_COMM_CUSTNO = Cobol.moveText(f499_COMM_CUSTNO, 10, CS);
            // MOVE COMM-NAME OF DFHCOMMAREA TO WS-COMM-NAME
            f381_WS_COMM_NAME = Cobol.moveText(f500_COMM_NAME, 60, CS);
            // MOVE COMM-ADDR OF DFHCOMMAREA TO WS-COMM-ADDR
            f382_WS_COMM_ADDR = Cobol.moveText(f501_COMM_ADDR, 160, CS);
            // MOVE COMM-DOB OF DFHCOMMAREA TO WS-COMM-DOB
            Cobol.move(f502_COMM_DOB, f383_WS_COMM_DOB, CS);
            // MOVE COMM-CREDIT-SCORE OF DFHCOMMAREA TO WS-COMM-CREDIT-SCORE
            Cobol.move(f503_COMM_CREDIT_SCORE, f384_WS_COMM_CREDIT_SCORE, CS);
            // MOVE COMM-CS-REVIEW-DATE OF DFHCOMMAREA TO WS-COMM-CS-REVIEW-DATE
            Cobol.move(f504_COMM_CS_REVIEW_DATE, f385_WS_COMM_CS_REVIEW_DATE, CS);
            // MOVE COMM-UPD OF DFHCOMMAREA TO WS-COMM-UPDATE
            f388_WS_COMM_UPDATE = Cobol.moveText(f507_COMM_UPD, 1, CS);
        }
        // EXEC CICS RETURN TRANSID('ODCS') COMMAREA(WS-COMM-AREA) LENGTH(266) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
        pack_f376_WS_COMM_AREA();
        int[] rr2 = task.returnTransidResp("ODCS".strip(), out_Bnk1dcsWsCommArea(f376_WS_COMM_AREA.storage(), f376_WS_COMM_AREA.offset()), 266, Cobol.commarea(f376_WS_COMM_AREA, 266).bytes);
        if (rr2[0] == 0) { caBack.run(); throw new Goback(); }
        Cobol.store(f537_EIBRESP, BigDecimal.valueOf(rr2[0]), false, CS);
        Cobol.store(f538_EIBRESP2, BigDecimal.valueOf(rr2[1]), false, CS);
        f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(rr2[0]), 8, true, false, CS);
        f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(rr2[1]), 8, true, false, CS);
        // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
        if (!(f2_WS_CICS_RESP == 0L)) {
            // INITIALIZE ABNDINFO-REC
            Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 12, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 20, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 24, 10, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 34, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 42, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 46, 8, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 81, 600, false), CS);
            // MOVE EIBRESP TO ABND-RESPCODE
            Cobol.move(f537_EIBRESP, f491_ABND_RESPCODE, CS);
            // MOVE EIBRESP2 TO ABND-RESP2CODE
            Cobol.move(f538_EIBRESP2, f492_ABND_RESP2CODE, CS);
            // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
            DetCics.putText(f485_ABND_APPLID, task.assignApplid(), CS);
            // MOVE EIBTASKN TO ABND-TASKNO-KEY
            Cobol.move(f512_EIBTASKN, f484_ABND_TASKNO_KEY, CS);
            // MOVE EIBTRNID TO ABND-TRANID
            Cobol.move(f511_EIBTRNID, f486_ABND_TRANID, CS);
            // PERFORM POPULATE-TIME-DATE
            perform(45, 47);
            // MOVE WS-ORIG-DATE TO ABND-DATE
            Cobol.move(f461_WS_ORIG_DATE, f487_ABND_DATE, CS);
            // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
            Cobol.string(f488_ABND_TIME, null, CS, Cobol.StringPart.size(f477_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f478_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f478_WS_TIME_NOW_GRP_MM));
            // MOVE WS-U-TIME TO ABND-UTIME-KEY
            Cobol.move(f460_WS_U_TIME, f483_ABND_UTIME_KEY, CS);
            // MOVE 'HBNK' TO ABND-CODE
            Cobol.move("HBNK", f489_ABND_CODE, CS);
            // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
            DetCics.putText(f490_ABND_PROGRAM, "BNK1DCS ", CS);
            // MOVE ZEROS TO ABND-SQLCODE
            Cobol.moveFigurative(Figurative.ZEROS, f493_ABND_SQLCODE, CS);
            // STRING 'A010 - RETURN TRANSID(ODCS) FAIL' DELIMITED BY SIZE, 'EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY SIZ
            Cobol.string(f494_ABND_FREEFORM, null, CS, Cobol.StringPart.size("A010 - RETURN TRANSID(ODCS) FAIL", CS), Cobol.StringPart.size("EIBRESP=", CS), Cobol.StringPart.size(f491_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f492_ABND_RESP2CODE));
            // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
            Storage cw5 = Cobol.commarea(f481_ABNDINFO_REC, 681);
            AbndprocDfhcommarea ca4 = out_AbndprocDfhcommarea(Cobol.commarea(f481_ABNDINFO_REC, 681), 0);
            String lr3 = task.link(f480_WS_ABEND_PGM.strip(), ca4, 681, cw5.bytes);
            if ("NORMAL".equals(lr3)) {
                if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca4, cw5, 0); }
                Cobol.commareaBack(cw5, f481_ABNDINFO_REC);
            }
            String exit6 = task.abendExit();
            if (exit6 != null) return GOTO | paragraph(exit6);
            if (task.ended()) throw abended();
            Cobol.store(f537_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr3)), false, CS);
            Cobol.store(f538_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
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
            // MOVE 'BNK1DCS - A010 - RETURN TRANSID(ODCS) FAIL' TO WS-CICS-FAIL-MSG
            f6_WS_CICS_FAIL_MSG = "BNK1DCS - A010 - RETURN TRANSID(ODCS) FAIL                            ";
            // MOVE WS-CICS-RESP TO WS-CICS-RESP-DISP
            Cobol.move(BigDecimal.valueOf(f2_WS_CICS_RESP), f8_WS_CICS_RESP_DISP, CS);
            // MOVE WS-CICS-RESP2 TO WS-CICS-RESP2-DISP
            Cobol.move(BigDecimal.valueOf(f3_WS_CICS_RESP2), f10_WS_CICS_RESP2_DISP, CS);
            // PERFORM RESTORE-TERM-DEF
            perform(36, 38);
            // PERFORM ABEND-THIS-TASK
            perform(42, 44);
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
        // IF EIBAID = DFHENTER AND COMM-UPD NOT = 'Y'
        if ((Cobol.compare(f517_EIBAID, f248_DFHENTER, CS) == 0 && !(Cobol.compare(f507_COMM_UPD, "Y", CS) == 0))) {
            // MOVE -1 TO CUSTNOL
            Cobol.move(DM1, f29_CUSTNOL, CS);
            // PERFORM EDIT-DATA
            perform(9, 11);
            // IF VALID-DATA
            if (isValidData()) {
                // PERFORM GET-CUST-DATA
                perform(18, 20);
            } else {
                // INITIALIZE INQCUST-COMMAREA
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f320_INQCUST_COMMAREA.storage(), f320_INQCUST_COMMAREA.offset() + 0, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f320_INQCUST_COMMAREA.storage(), f320_INQCUST_COMMAREA.offset() + 4, 6, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f320_INQCUST_COMMAREA.storage(), f320_INQCUST_COMMAREA.offset() + 10, 10, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f320_INQCUST_COMMAREA.storage(), f320_INQCUST_COMMAREA.offset() + 20, 60, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f320_INQCUST_COMMAREA.storage(), f320_INQCUST_COMMAREA.offset() + 80, 160, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f320_INQCUST_COMMAREA.storage(), f320_INQCUST_COMMAREA.offset() + 240, 2, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f320_INQCUST_COMMAREA.storage(), f320_INQCUST_COMMAREA.offset() + 242, 2, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f320_INQCUST_COMMAREA.storage(), f320_INQCUST_COMMAREA.offset() + 244, 4, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f320_INQCUST_COMMAREA.storage(), f320_INQCUST_COMMAREA.offset() + 248, 3, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f320_INQCUST_COMMAREA.storage(), f320_INQCUST_COMMAREA.offset() + 251, 2, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f320_INQCUST_COMMAREA.storage(), f320_INQCUST_COMMAREA.offset() + 253, 2, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f320_INQCUST_COMMAREA.storage(), f320_INQCUST_COMMAREA.offset() + 255, 4, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f320_INQCUST_COMMAREA.storage(), f320_INQCUST_COMMAREA.offset() + 259, 1, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f320_INQCUST_COMMAREA.storage(), f320_INQCUST_COMMAREA.offset() + 260, 1, false), CS);
                Cobol.moveFigurative(Figurative.LOW_VALUES, Field.group(f320_INQCUST_COMMAREA.storage(), f320_INQCUST_COMMAREA.offset() + 261, 8), CS);
                // SET INQCUST-PCB-POINTER TO NULL
                Cobol.moveFigurative(Figurative.LOW_VALUES, f337_INQCUST_PCB_POINTER, CS);
            }
        }
        // IF EIBAID = DFHENTER AND COMM-UPD = 'Y'
        if ((Cobol.compare(f517_EIBAID, f248_DFHENTER, CS) == 0 && Cobol.compare(f507_COMM_UPD, "Y", CS) == 0)) {
            // PERFORM EDIT-DATA2
            perform(12, 14);
            // IF VALID-DATA
            if (isValidData()) {
                // PERFORM UPDATE-CUST-DATA
                perform(24, 26);
            }
        }
        // IF EIBAID = DFHPF5
        if (Cobol.compare(f517_EIBAID, f263_DFHPF5, CS) == 0) {
            // PERFORM EDIT-DATA
            perform(9, 11);
            // PERFORM VALIDATE-DATA
            perform(15, 17);
            // IF VALID-DATA
            if (isValidData()) {
                // PERFORM DEL-CUST-DATA
                perform(21, 23);
            }
            // MOVE -1 TO CUSTNOL
            Cobol.move(DM1, f29_CUSTNOL, CS);
        }
        // IF EIBAID = DFHPF10
        if (Cobol.compare(f517_EIBAID, f268_DFHPF10, CS) == 0) {
            // PERFORM EDIT-DATA
            perform(9, 11);
            // PERFORM VALIDATE-DATA
            perform(15, 17);
            // IF VALID-DATA
            if (isValidData()) {
                // PERFORM UNPROT-CUST-DATA
                perform(27, 29);
                // MOVE SPACES TO MESSAGEO
                Cobol.moveFigurative(Figurative.SPACES, f238_MESSAGEO, CS);
                // STRING 'Amend data then press <ENTER>.' DELIMITED BY SIZE, ' ' DELIMITED BY SIZE INTO MESSAGEO
                Cobol.string(f238_MESSAGEO, null, CS, Cobol.StringPart.size("Amend data then press <ENTER>.", CS), Cobol.StringPart.size(" ", CS));
            }
        }
        // SET SEND-DATAONLY-ALARM TO TRUE
        f15_SEND_FLAG = "3";
        // PERFORM SEND-MAP
        perform(30, 32);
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
        // EXEC CICS INQUIRE TERMINAL(EIBTRMID) UCTRANST(WS-UCTRANS) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
        int[] term7 = task.planned("INQ-TERMINAL", "-"); if (term7[0] == 0) term7 = task.inquireUctranst(Cobol.text(f513_EIBTRMID, CS).strip());
        if (term7[0] == 0) Cobol.store(f283_WS_UCTRANS, BigDecimal.valueOf(term7[2]), false, CS);
        Cobol.store(f537_EIBRESP, BigDecimal.valueOf(term7[0]), false, CS);
        Cobol.store(f538_EIBRESP2, BigDecimal.valueOf(term7[1]), false, CS);
        f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(term7[0]), 8, true, false, CS);
        f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(term7[1]), 8, true, false, CS);
        // IF WS-UCTRANS = DFHVALUE(UCTRAN) OR WS-UCTRANS = DFHVALUE(TRANIDONLY)
        if ((Cobol.num(f283_WS_UCTRANS, CS).compareTo(D450) == 0 || Cobol.num(f283_WS_UCTRANS, CS).compareTo(D452) == 0)) {
            // MOVE DFHVALUE(NOUCTRAN) TO WS-UCTRANS
            Cobol.move(D451, f283_WS_UCTRANS, CS);
            // EXEC CICS SET TERMINAL(EIBTRMID) UCTRANST(WS-UCTRANS) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
            int[] term8 = task.planned("SET-TERMINAL", "-"); if (term8[0] == 0) term8 = task.setUctranst(Cobol.text(f513_EIBTRMID, CS).strip(), Cobol.num(f283_WS_UCTRANS, CS).intValue());
            Cobol.store(f537_EIBRESP, BigDecimal.valueOf(term8[0]), false, CS);
            Cobol.store(f538_EIBRESP2, BigDecimal.valueOf(term8[1]), false, CS);
            f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(term8[0]), 8, true, false, CS);
            f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(term8[1]), 8, true, false, CS);
            // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
            if (!(f2_WS_CICS_RESP == 0L)) {
                // INITIALIZE ABNDINFO-REC
                Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 12, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 20, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 24, 10, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 34, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 42, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 46, 8, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 81, 600, false), CS);
                // MOVE EIBRESP TO ABND-RESPCODE
                Cobol.move(f537_EIBRESP, f491_ABND_RESPCODE, CS);
                // MOVE EIBRESP2 TO ABND-RESP2CODE
                Cobol.move(f538_EIBRESP2, f492_ABND_RESP2CODE, CS);
                // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
                DetCics.putText(f485_ABND_APPLID, task.assignApplid(), CS);
                // MOVE EIBTASKN TO ABND-TASKNO-KEY
                Cobol.move(f512_EIBTASKN, f484_ABND_TASKNO_KEY, CS);
                // MOVE EIBTRNID TO ABND-TRANID
                Cobol.move(f511_EIBTRNID, f486_ABND_TRANID, CS);
                // PERFORM POPULATE-TIME-DATE
                perform(45, 47);
                // MOVE WS-ORIG-DATE TO ABND-DATE
                Cobol.move(f461_WS_ORIG_DATE, f487_ABND_DATE, CS);
                // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
                Cobol.string(f488_ABND_TIME, null, CS, Cobol.StringPart.size(f477_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f478_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f478_WS_TIME_NOW_GRP_MM));
                // MOVE WS-U-TIME TO ABND-UTIME-KEY
                Cobol.move(f460_WS_U_TIME, f483_ABND_UTIME_KEY, CS);
                // MOVE 'HBNK' TO ABND-CODE
                Cobol.move("HBNK", f489_ABND_CODE, CS);
                // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
                DetCics.putText(f490_ABND_PROGRAM, "BNK1DCS ", CS);
                // MOVE ZEROS TO ABND-SQLCODE
                Cobol.moveFigurative(Figurative.ZEROS, f493_ABND_SQLCODE, CS);
                // STRING 'RM010 (1) - SET TERMINAL UC FAIL ' DELIMITED BY SIZE, 'EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY SI
                Cobol.string(f494_ABND_FREEFORM, null, CS, Cobol.StringPart.size("RM010 (1) - SET TERMINAL UC FAIL ", CS), Cobol.StringPart.size("EIBRESP=", CS), Cobol.StringPart.size(f491_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f492_ABND_RESP2CODE));
                // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
                Storage cw11 = Cobol.commarea(f481_ABNDINFO_REC, 681);
                AbndprocDfhcommarea ca10 = out_AbndprocDfhcommarea(Cobol.commarea(f481_ABNDINFO_REC, 681), 0);
                String lr9 = task.link(f480_WS_ABEND_PGM.strip(), ca10, 681, cw11.bytes);
                if ("NORMAL".equals(lr9)) {
                    if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca10, cw11, 0); }
                    Cobol.commareaBack(cw11, f481_ABNDINFO_REC);
                }
                String exit12 = task.abendExit();
                if (exit12 != null) return GOTO | paragraph(exit12);
                if (task.ended()) throw abended();
                Cobol.store(f537_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr9)), false, CS);
                Cobol.store(f538_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
                if (DetCics.resp(lr9) != 0) {
                    int to = condition(DetCics.condition(DetCics.resp(lr9)));
                    if (to >= 0) return GOTO | to;
                }
                // INITIALIZE WS-FAIL-INFO
                pack_f4_WS_FAIL_INFO();
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 9, 70, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 85, 10, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 102, 10, 0, false, false, false), CS);
                unpack_f4_WS_FAIL_INFO();
                // MOVE 'BNK1DCS - RM010 (1) - SET TERMINAL UC FAIL ' TO WS-CICS-FAIL-MSG
                f6_WS_CICS_FAIL_MSG = "BNK1DCS - RM010 (1) - SET TERMINAL UC FAIL                            ";
                // MOVE WS-CICS-RESP TO WS-CICS-RESP-DISP
                Cobol.move(BigDecimal.valueOf(f2_WS_CICS_RESP), f8_WS_CICS_RESP_DISP, CS);
                // MOVE WS-CICS-RESP2 TO WS-CICS-RESP2-DISP
                Cobol.move(BigDecimal.valueOf(f3_WS_CICS_RESP2), f10_WS_CICS_RESP2_DISP, CS);
                // PERFORM RESTORE-TERM-DEF
                perform(36, 38);
                // PERFORM ABEND-THIS-TASK
                perform(42, 44);
            }
        }
        // EXEC CICS RECEIVE MAP('BNK1DC') MAPSET('BNK1DCM') INTO(BNK1DCI) TERMINAL ASIS RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
        int[] planned16 = task.planned("RECEIVE-MAP", "BNK1DC");
        java.util.Optional<Bnk1dcScreen> received13 = planned16[0] != 0 ? java.util.Optional.empty() : task.receive("BNK1DC", "BNK1DCM", Bnk1dcScreen.class);
        int resp15 = planned16[0] != 0 ? planned16[0] : received13.isPresent() ? 0 : 36;
        if (received13.isPresent()) {
            java.util.Arrays.fill(f21_BNK1DCI.storage().bytes, f21_BNK1DCI.offset(), f21_BNK1DCI.offset() + f21_BNK1DCI.length(), (byte) 0);
            java.util.Map<String, String> typed14 = received13.get().screenValues();
            if (typed14.get("COMPANY") != null) {
                DetCics.typed(f28_COMPANYI, f23_COMPANYL, typed14.get("COMPANY"), CS);
            }
            if (typed14.get("CUSTNO") != null) {
                DetCics.typed(f34_CUSTNOI, f29_CUSTNOL, typed14.get("CUSTNO"), CS);
            }
            if (typed14.get("SORTC") != null) {
                DetCics.typed(f40_SORTCI, f35_SORTCL, typed14.get("SORTC"), CS);
            }
            if (typed14.get("CUSTNO2") != null) {
                DetCics.typed(f46_CUSTNO2I, f41_CUSTNO2L, typed14.get("CUSTNO2"), CS);
            }
            if (typed14.get("CUSTNAM") != null) {
                DetCics.typed(f52_CUSTNAMI, f47_CUSTNAML, typed14.get("CUSTNAM"), CS);
            }
            if (typed14.get("CUSTAD1") != null) {
                DetCics.typed(f58_CUSTAD1I, f53_CUSTAD1L, typed14.get("CUSTAD1"), CS);
            }
            if (typed14.get("CUSTAD2") != null) {
                DetCics.typed(f64_CUSTAD2I, f59_CUSTAD2L, typed14.get("CUSTAD2"), CS);
            }
            if (typed14.get("CUSTAD3") != null) {
                DetCics.typed(f70_CUSTAD3I, f65_CUSTAD3L, typed14.get("CUSTAD3"), CS);
            }
            if (typed14.get("DOBDD") != null) {
                DetCics.typed(f76_DOBDDI, f71_DOBDDL, typed14.get("DOBDD"), CS);
            }
            if (typed14.get("DOBMM") != null) {
                DetCics.typed(f82_DOBMMI, f77_DOBMML, typed14.get("DOBMM"), CS);
            }
            if (typed14.get("DOBYY") != null) {
                DetCics.typed(f88_DOBYYI, f83_DOBYYL, typed14.get("DOBYY"), CS);
            }
            if (typed14.get("CREDSC") != null) {
                DetCics.typed(f94_CREDSCI, f89_CREDSCL, typed14.get("CREDSC"), CS);
            }
            if (typed14.get("SCRDTDD") != null) {
                DetCics.typed(f100_SCRDTDDI, f95_SCRDTDDL, typed14.get("SCRDTDD"), CS);
            }
            if (typed14.get("SCRDTMM") != null) {
                DetCics.typed(f106_SCRDTMMI, f101_SCRDTMML, typed14.get("SCRDTMM"), CS);
            }
            if (typed14.get("SCRDTYY") != null) {
                DetCics.typed(f112_SCRDTYYI, f107_SCRDTYYL, typed14.get("SCRDTYY"), CS);
            }
            if (typed14.get("MESSAGE") != null) {
                DetCics.typed(f118_MESSAGEI, f113_MESSAGEL, typed14.get("MESSAGE"), CS);
            }
            if (typed14.get("DUMMY") != null) {
                DetCics.typed(f124_DUMMYI, f119_DUMMYL, typed14.get("DUMMY"), CS);
            }
        }
        Cobol.store(f537_EIBRESP, BigDecimal.valueOf(resp15), false, CS);
        Cobol.store(f538_EIBRESP2, BigDecimal.valueOf(0), false, CS);
        f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(resp15), 8, true, false, CS);
        f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(0), 8, true, false, CS);
        // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
        if (!(f2_WS_CICS_RESP == 0L)) {
            // INITIALIZE ABNDINFO-REC
            Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 12, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 20, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 24, 10, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 34, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 42, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 46, 8, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 81, 600, false), CS);
            // MOVE EIBRESP TO ABND-RESPCODE
            Cobol.move(f537_EIBRESP, f491_ABND_RESPCODE, CS);
            // MOVE EIBRESP2 TO ABND-RESP2CODE
            Cobol.move(f538_EIBRESP2, f492_ABND_RESP2CODE, CS);
            // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
            DetCics.putText(f485_ABND_APPLID, task.assignApplid(), CS);
            // MOVE EIBTASKN TO ABND-TASKNO-KEY
            Cobol.move(f512_EIBTASKN, f484_ABND_TASKNO_KEY, CS);
            // MOVE EIBTRNID TO ABND-TRANID
            Cobol.move(f511_EIBTRNID, f486_ABND_TRANID, CS);
            // PERFORM POPULATE-TIME-DATE
            perform(45, 47);
            // MOVE WS-ORIG-DATE TO ABND-DATE
            Cobol.move(f461_WS_ORIG_DATE, f487_ABND_DATE, CS);
            // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
            Cobol.string(f488_ABND_TIME, null, CS, Cobol.StringPart.size(f477_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f478_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f478_WS_TIME_NOW_GRP_MM));
            // MOVE WS-U-TIME TO ABND-UTIME-KEY
            Cobol.move(f460_WS_U_TIME, f483_ABND_UTIME_KEY, CS);
            // MOVE 'HBNK' TO ABND-CODE
            Cobol.move("HBNK", f489_ABND_CODE, CS);
            // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
            DetCics.putText(f490_ABND_PROGRAM, "BNK1DCS ", CS);
            // MOVE ZEROS TO ABND-SQLCODE
            Cobol.moveFigurative(Figurative.ZEROS, f493_ABND_SQLCODE, CS);
            // STRING 'RM010 - RECEIVE MAP FAIL ' DELIMITED BY SIZE, 'EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY SIZE, ABND
            Cobol.string(f494_ABND_FREEFORM, null, CS, Cobol.StringPart.size("RM010 - RECEIVE MAP FAIL ", CS), Cobol.StringPart.size("EIBRESP=", CS), Cobol.StringPart.size(f491_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f492_ABND_RESP2CODE));
            // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
            Storage cw19 = Cobol.commarea(f481_ABNDINFO_REC, 681);
            AbndprocDfhcommarea ca18 = out_AbndprocDfhcommarea(Cobol.commarea(f481_ABNDINFO_REC, 681), 0);
            String lr17 = task.link(f480_WS_ABEND_PGM.strip(), ca18, 681, cw19.bytes);
            if ("NORMAL".equals(lr17)) {
                if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca18, cw19, 0); }
                Cobol.commareaBack(cw19, f481_ABNDINFO_REC);
            }
            String exit20 = task.abendExit();
            if (exit20 != null) return GOTO | paragraph(exit20);
            if (task.ended()) throw abended();
            Cobol.store(f537_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr17)), false, CS);
            Cobol.store(f538_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
            if (DetCics.resp(lr17) != 0) {
                int to = condition(DetCics.condition(DetCics.resp(lr17)));
                if (to >= 0) return GOTO | to;
            }
            // INITIALIZE WS-FAIL-INFO
            pack_f4_WS_FAIL_INFO();
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 9, 70, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 85, 10, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 102, 10, 0, false, false, false), CS);
            unpack_f4_WS_FAIL_INFO();
            // MOVE 'BNK1DCS - RM010 - RECEIVE MAP FAIL ' TO WS-CICS-FAIL-MSG
            f6_WS_CICS_FAIL_MSG = "BNK1DCS - RM010 - RECEIVE MAP FAIL                                    ";
            // MOVE WS-CICS-RESP TO WS-CICS-RESP-DISP
            Cobol.move(BigDecimal.valueOf(f2_WS_CICS_RESP), f8_WS_CICS_RESP_DISP, CS);
            // MOVE WS-CICS-RESP2 TO WS-CICS-RESP2-DISP
            Cobol.move(BigDecimal.valueOf(f3_WS_CICS_RESP2), f10_WS_CICS_RESP2_DISP, CS);
            // PERFORM RESTORE-TERM-DEF
            perform(36, 38);
            // PERFORM ABEND-THIS-TASK
            perform(42, 44);
        }
        // MOVE CUSTNOI TO INQCUST-CUSTNO
        Cobol.move(f34_CUSTNOI, f323_INQCUST_CUSTNO, CS);
        // MOVE SORTCI TO INQCUST-SCODE
        Cobol.move(f40_SORTCI, f322_INQCUST_SCODE, CS);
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
        // IF CUSTNOL = ZERO OR CUSTNOI = LOW-VALUES
        if ((Cobol.num(f29_CUSTNOL, CS).compareTo(BigDecimal.ZERO) == 0 || Cobol.compareFigurative(f34_CUSTNOI, Figurative.LOW_VALUES, CS) == 0)) {
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f238_MESSAGEO, CS);
            // MOVE 'Please enter a customer number.' TO MESSAGEO
            Cobol.move("Please enter a customer number.", f238_MESSAGEO, CS);
            // MOVE 'N' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "N";
            // MOVE -1 TO CUSTNOL
            Cobol.move(DM1, f29_CUSTNOL, CS);
            // GO TO ED999
            if (true) return GOTO | 11;
        }
        // EXEC CICS BIF DEEDIT FIELD(CUSTNOI) END-EXEC
        int resp21 = CicsTask.deeditResp(f34_CUSTNOI.length());
        if (resp21 == 0) DetCics.deedit(f34_CUSTNOI, f34_CUSTNOI.length(), CS, REGION);
        Cobol.store(f537_EIBRESP, BigDecimal.valueOf(resp21), false, CS);
        Cobol.store(f538_EIBRESP2, BigDecimal.valueOf(0), false, CS);
        if (resp21 != 0) {
            int to = condition(DetCics.condition(resp21));
            if (to >= 0) return GOTO | to;
        }
        // IF CUSTNOI NOT NUMERIC
        if (!(Cobol.isNumeric(f34_CUSTNOI, CS))) {
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f238_MESSAGEO, CS);
            // MOVE 'Please enter a customer number.' TO MESSAGEO
            Cobol.move("Please enter a customer number.", f238_MESSAGEO, CS);
            // MOVE 'N' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "N";
            // MOVE -1 TO CUSTNOL
            Cobol.move(DM1, f29_CUSTNOL, CS);
        }
        return 11;
    }

    /** ED999. */
    private int p11() {
        // EXIT
        return 12;
    }

    /** EDIT-DATA2. */
    private int p12() {

        return 13;
    }

    /** ED2010. */
    private int p13() {
        // MOVE CUSTNAMI TO WS-VALIDATE-NAME
        Cobol.move(f52_CUSTNAMI, f389_WS_VALIDATE_NAME, CS);
        // UNSTRING WS-VALIDATE-NAME DELIMITED BY SPACE INTO WS-UNSTR-TITLE
        Cobol.unstring(f389_WS_VALIDATE_NAME, null, null, java.util.List.of(Cobol.Delim.of(" ", false, CS)), CS, Cobol.Into.of(f390_WS_UNSTR_TITLE));
        // MOVE ' ' TO WS-TITLE-VALID
        f391_WS_TITLE_VALID = " ";
        // EVALUATE WS-UNSTR-TITLE
        if ((Cobol.compare(f390_WS_UNSTR_TITLE, "Professor", CS) == 0)) {
            // MOVE 'Y' TO WS-TITLE-VALID
            f391_WS_TITLE_VALID = "Y";
        } else if ((Cobol.compare(f390_WS_UNSTR_TITLE, "Mr       ", CS) == 0)) {
            // MOVE 'Y' TO WS-TITLE-VALID
            f391_WS_TITLE_VALID = "Y";
        } else if ((Cobol.compare(f390_WS_UNSTR_TITLE, "Mrs      ", CS) == 0)) {
            // MOVE 'Y' TO WS-TITLE-VALID
            f391_WS_TITLE_VALID = "Y";
        } else if ((Cobol.compare(f390_WS_UNSTR_TITLE, "Miss     ", CS) == 0)) {
            // MOVE 'Y' TO WS-TITLE-VALID
            f391_WS_TITLE_VALID = "Y";
        } else if ((Cobol.compare(f390_WS_UNSTR_TITLE, "Ms       ", CS) == 0)) {
            // MOVE 'Y' TO WS-TITLE-VALID
            f391_WS_TITLE_VALID = "Y";
        } else if ((Cobol.compare(f390_WS_UNSTR_TITLE, "Dr       ", CS) == 0)) {
            // MOVE 'Y' TO WS-TITLE-VALID
            f391_WS_TITLE_VALID = "Y";
        } else if ((Cobol.compare(f390_WS_UNSTR_TITLE, "Drs      ", CS) == 0)) {
            // MOVE 'Y' TO WS-TITLE-VALID
            f391_WS_TITLE_VALID = "Y";
        } else if ((Cobol.compare(f390_WS_UNSTR_TITLE, "Lord     ", CS) == 0)) {
            // MOVE 'Y' TO WS-TITLE-VALID
            f391_WS_TITLE_VALID = "Y";
        } else if ((Cobol.compare(f390_WS_UNSTR_TITLE, "Sir      ", CS) == 0)) {
            // MOVE 'Y' TO WS-TITLE-VALID
            f391_WS_TITLE_VALID = "Y";
        } else if ((Cobol.compare(f390_WS_UNSTR_TITLE, "Lady     ", CS) == 0)) {
            // MOVE 'Y' TO WS-TITLE-VALID
            f391_WS_TITLE_VALID = "Y";
        } else if (true) {
            // MOVE 'N' TO WS-TITLE-VALID
            f391_WS_TITLE_VALID = "N";
        }
        // IF WS-TITLE-VALID = 'N'
        if (f391_WS_TITLE_VALID.equals("N")) {
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f238_MESSAGEO, CS);
            // STRING 'Valid titles are: Mr,Mrs,Miss,Ms,Dr,Professor,' DELIMITED BY SIZE, 'Drs,Lord,Sir,Lady' DELIMITED BY SIZE INTO MESSAGEO
            Cobol.string(f238_MESSAGEO, null, CS, Cobol.StringPart.size("Valid titles are: Mr,Mrs,Miss,Ms,Dr,Professor,", CS), Cobol.StringPart.size("Drs,Lord,Sir,Lady", CS));
            // MOVE 'N' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "N";
            // move -1 to custnaml
            Cobol.move(DM1, f47_CUSTNAML, CS);
        }
        // IF CUSTAD1I = SPACES AND CUSTAD2I = SPACES AND CUSTAD3I = SPACES
        if (((Cobol.compareFigurative(f58_CUSTAD1I, Figurative.SPACES, CS) == 0 && Cobol.compareFigurative(f64_CUSTAD2I, Figurative.SPACES, CS) == 0) && Cobol.compareFigurative(f70_CUSTAD3I, Figurative.SPACES, CS) == 0)) {
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f238_MESSAGEO, CS);
            // STRING 'Address must not be all spaces' DELIMITED BY SIZE, ' - please reenter' DELIMITED BY SIZE INTO MESSAGEO
            Cobol.string(f238_MESSAGEO, null, CS, Cobol.StringPart.size("Address must not be all spaces", CS), Cobol.StringPart.size(" - please reenter", CS));
            // MOVE 'N' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "N";
            // move -1 to CUSTAD1L
            Cobol.move(DM1, f53_CUSTAD1L, CS);
        }
        return 14;
    }

    /** ED2999. */
    private int p14() {
        // EXIT
        return 15;
    }

    /** VALIDATE-DATA. */
    private int p15() {

        return 16;
    }

    /** VD010. */
    private int p16() {
        // IF INQCUST-SCODE = '000000'
        if (Cobol.compare(f322_INQCUST_SCODE, "000000", CS) == 0) {
            // MOVE 'N' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "N";
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f238_MESSAGEO, CS);
            // STRING 'The Sort code / Customer number combination is' DELIMITED BY SIZE, ' not VALID.' DELIMITED BY SIZE INTO MESSAGEO
            Cobol.string(f238_MESSAGEO, null, CS, Cobol.StringPart.size("The Sort code / Customer number combination is", CS), Cobol.StringPart.size(" not VALID.", CS));
        }
        // IF CUSTNOI = ZERO OR CUSTNOI = '9999999999'
        if ((Cobol.compareFigurative(f34_CUSTNOI, Figurative.ZEROS, CS) == 0 || Cobol.compare(f34_CUSTNOI, "9999999999", CS) == 0)) {
            // MOVE 'N' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "N";
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f238_MESSAGEO, CS);
            // STRING 'The customer number is' DELIMITED BY SIZE, ' not VALID.' DELIMITED BY SIZE INTO MESSAGEO
            Cobol.string(f238_MESSAGEO, null, CS, Cobol.StringPart.size("The customer number is", CS), Cobol.StringPart.size(" not VALID.", CS));
        }
        return 17;
    }

    /** VD999. */
    private int p17() {
        // EXIT
        return 18;
    }

    /** GET-CUST-DATA. */
    private int p18() {

        return 19;
    }

    /** GCD010. */
    private int p19() {
        // INITIALIZE INQCUST-COMMAREA
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f320_INQCUST_COMMAREA.storage(), f320_INQCUST_COMMAREA.offset() + 0, 4, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f320_INQCUST_COMMAREA.storage(), f320_INQCUST_COMMAREA.offset() + 4, 6, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f320_INQCUST_COMMAREA.storage(), f320_INQCUST_COMMAREA.offset() + 10, 10, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f320_INQCUST_COMMAREA.storage(), f320_INQCUST_COMMAREA.offset() + 20, 60, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f320_INQCUST_COMMAREA.storage(), f320_INQCUST_COMMAREA.offset() + 80, 160, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f320_INQCUST_COMMAREA.storage(), f320_INQCUST_COMMAREA.offset() + 240, 2, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f320_INQCUST_COMMAREA.storage(), f320_INQCUST_COMMAREA.offset() + 242, 2, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f320_INQCUST_COMMAREA.storage(), f320_INQCUST_COMMAREA.offset() + 244, 4, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f320_INQCUST_COMMAREA.storage(), f320_INQCUST_COMMAREA.offset() + 248, 3, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f320_INQCUST_COMMAREA.storage(), f320_INQCUST_COMMAREA.offset() + 251, 2, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f320_INQCUST_COMMAREA.storage(), f320_INQCUST_COMMAREA.offset() + 253, 2, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f320_INQCUST_COMMAREA.storage(), f320_INQCUST_COMMAREA.offset() + 255, 4, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f320_INQCUST_COMMAREA.storage(), f320_INQCUST_COMMAREA.offset() + 259, 1, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f320_INQCUST_COMMAREA.storage(), f320_INQCUST_COMMAREA.offset() + 260, 1, false), CS);
        Cobol.moveFigurative(Figurative.LOW_VALUES, Field.group(f320_INQCUST_COMMAREA.storage(), f320_INQCUST_COMMAREA.offset() + 261, 8), CS);
        // SET INQCUST-PCB-POINTER TO NULL
        Cobol.moveFigurative(Figurative.LOW_VALUES, f337_INQCUST_PCB_POINTER, CS);
        // MOVE CUSTNOI TO INQCUST-CUSTNO
        Cobol.move(f34_CUSTNOI, f323_INQCUST_CUSTNO, CS);
        // EXEC CICS LINK PROGRAM('INQCUST') COMMAREA(INQCUST-COMMAREA) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) SYNCONRETURN END-EXEC
        Storage cw24 = Cobol.commarea(f320_INQCUST_COMMAREA, 269);
        InqcustDfhcommarea ca23 = out_InqcustDfhcommarea(Cobol.commarea(f320_INQCUST_COMMAREA, 269), 0);
        String lr22 = task.link("INQCUST".strip(), ca23, 269, cw24.bytes);
        if ("NORMAL".equals(lr22)) {
            if (!task.linkAreaBack()) { in_InqcustDfhcommarea(ca23, cw24, 0); }
            Cobol.commareaBack(cw24, f320_INQCUST_COMMAREA);
        }
        String exit25 = task.abendExit();
        if (exit25 != null) return GOTO | paragraph(exit25);
        if (task.ended()) throw abended();
        Cobol.store(f537_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr22)), false, CS);
        Cobol.store(f538_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
        f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(DetCics.resp(lr22)), 8, true, false, CS);
        f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(task.transferResp2()), 8, true, false, CS);
        // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
        if (!(f2_WS_CICS_RESP == 0L)) {
            // INITIALIZE ABNDINFO-REC
            Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 12, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 20, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 24, 10, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 34, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 42, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 46, 8, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 81, 600, false), CS);
            // MOVE EIBRESP TO ABND-RESPCODE
            Cobol.move(f537_EIBRESP, f491_ABND_RESPCODE, CS);
            // MOVE EIBRESP2 TO ABND-RESP2CODE
            Cobol.move(f538_EIBRESP2, f492_ABND_RESP2CODE, CS);
            // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
            DetCics.putText(f485_ABND_APPLID, task.assignApplid(), CS);
            // MOVE EIBTASKN TO ABND-TASKNO-KEY
            Cobol.move(f512_EIBTASKN, f484_ABND_TASKNO_KEY, CS);
            // MOVE EIBTRNID TO ABND-TRANID
            Cobol.move(f511_EIBTRNID, f486_ABND_TRANID, CS);
            // PERFORM POPULATE-TIME-DATE
            perform(45, 47);
            // MOVE WS-ORIG-DATE TO ABND-DATE
            Cobol.move(f461_WS_ORIG_DATE, f487_ABND_DATE, CS);
            // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
            Cobol.string(f488_ABND_TIME, null, CS, Cobol.StringPart.size(f477_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f478_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f478_WS_TIME_NOW_GRP_MM));
            // MOVE WS-U-TIME TO ABND-UTIME-KEY
            Cobol.move(f460_WS_U_TIME, f483_ABND_UTIME_KEY, CS);
            // MOVE 'HBNK' TO ABND-CODE
            Cobol.move("HBNK", f489_ABND_CODE, CS);
            // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
            DetCics.putText(f490_ABND_PROGRAM, "BNK1DCS ", CS);
            // MOVE ZEROS TO ABND-SQLCODE
            Cobol.moveFigurative(Figurative.ZEROS, f493_ABND_SQLCODE, CS);
            // STRING 'GCD010 - LINK INQCUST FAIL ' DELIMITED BY SIZE, 'EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY SIZE, AB
            Cobol.string(f494_ABND_FREEFORM, null, CS, Cobol.StringPart.size("GCD010 - LINK INQCUST  FAIL ", CS), Cobol.StringPart.size("EIBRESP=", CS), Cobol.StringPart.size(f491_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f492_ABND_RESP2CODE));
            // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
            Storage cw28 = Cobol.commarea(f481_ABNDINFO_REC, 681);
            AbndprocDfhcommarea ca27 = out_AbndprocDfhcommarea(Cobol.commarea(f481_ABNDINFO_REC, 681), 0);
            String lr26 = task.link(f480_WS_ABEND_PGM.strip(), ca27, 681, cw28.bytes);
            if ("NORMAL".equals(lr26)) {
                if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca27, cw28, 0); }
                Cobol.commareaBack(cw28, f481_ABNDINFO_REC);
            }
            String exit29 = task.abendExit();
            if (exit29 != null) return GOTO | paragraph(exit29);
            if (task.ended()) throw abended();
            Cobol.store(f537_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr26)), false, CS);
            Cobol.store(f538_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
            if (DetCics.resp(lr26) != 0) {
                int to = condition(DetCics.condition(DetCics.resp(lr26)));
                if (to >= 0) return GOTO | to;
            }
            // INITIALIZE WS-FAIL-INFO
            pack_f4_WS_FAIL_INFO();
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 9, 70, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 85, 10, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 102, 10, 0, false, false, false), CS);
            unpack_f4_WS_FAIL_INFO();
            // MOVE 'BNK1DCS - GCD010 - LINK INQCUST FAIL ' TO WS-CICS-FAIL-MSG
            f6_WS_CICS_FAIL_MSG = "BNK1DCS - GCD010 - LINK INQCUST  FAIL                                 ";
            // MOVE WS-CICS-RESP TO WS-CICS-RESP-DISP
            Cobol.move(BigDecimal.valueOf(f2_WS_CICS_RESP), f8_WS_CICS_RESP_DISP, CS);
            // MOVE WS-CICS-RESP2 TO WS-CICS-RESP2-DISP
            Cobol.move(BigDecimal.valueOf(f3_WS_CICS_RESP2), f10_WS_CICS_RESP2_DISP, CS);
            // PERFORM RESTORE-TERM-DEF
            perform(36, 38);
            // PERFORM ABEND-THIS-TASK
            perform(42, 44);
        }
        // IF INQCUST-NAME = SPACES AND INQCUST-ADDR = SPACES
        if ((Cobol.compareFigurative(f324_INQCUST_NAME, Figurative.SPACES, CS) == 0 && Cobol.compareFigurative(f325_INQCUST_ADDR, Figurative.SPACES, CS) == 0)) {
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f238_MESSAGEO, CS);
            // MOVE 'Sorry, but that customer number was not found.' TO MESSAGEO
            Cobol.move("Sorry, but that customer number was not found.", f238_MESSAGEO, CS);
            // MOVE 'N' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "N";
            // MOVE SPACES TO SORTCO
            Cobol.moveFigurative(Figurative.SPACES, f147_SORTCO, CS);
            // MOVE SPACES TO CUSTNO2O CUSTNAMO
            Cobol.moveFigurative(Figurative.SPACES, f154_CUSTNO2O, CS);
            Cobol.moveFigurative(Figurative.SPACES, f161_CUSTNAMO, CS);
            // MOVE SPACES TO CUSTAD1O CUSTAD2O CUSTAD3O
            Cobol.moveFigurative(Figurative.SPACES, f168_CUSTAD1O, CS);
            Cobol.moveFigurative(Figurative.SPACES, f175_CUSTAD2O, CS);
            Cobol.moveFigurative(Figurative.SPACES, f182_CUSTAD3O, CS);
            // MOVE SPACES TO DOBDDO DOBMMO DOBYYO
            Cobol.moveFigurative(Figurative.SPACES, f189_DOBDDO, CS);
            Cobol.moveFigurative(Figurative.SPACES, f196_DOBMMO, CS);
            Cobol.moveFigurative(Figurative.SPACES, f203_DOBYYO, CS);
            // MOVE SPACES TO CREDSCO SCRDTDDO SCRDTMMO SCRDTYYO
            Cobol.moveFigurative(Figurative.SPACES, f210_CREDSCO, CS);
            Cobol.moveFigurative(Figurative.SPACES, f217_SCRDTDDO, CS);
            Cobol.moveFigurative(Figurative.SPACES, f224_SCRDTMMO, CS);
            Cobol.moveFigurative(Figurative.SPACES, f231_SCRDTYYO, CS);
            // move -1 to custnol
            Cobol.move(DM1, f29_CUSTNOL, CS);
            // GO TO GCD999
            if (true) return GOTO | 20;
        }
        // MOVE INQCUST-SCODE TO SORTCO
        Cobol.move(f322_INQCUST_SCODE, f147_SORTCO, CS);
        // MOVE INQCUST-CUSTNO TO CUSTNO2O
        Cobol.move(f323_INQCUST_CUSTNO, f154_CUSTNO2O, CS);
        // MOVE INQCUST-NAME TO CUSTNAMO
        Cobol.move(f324_INQCUST_NAME, f161_CUSTNAMO, CS);
        // MOVE INQCUST-ADDR TO COMM-ADDR-SPLIT
        pack_f289_COMM_ADDR_SPLIT();
        Cobol.move(f325_INQCUST_ADDR, f289_COMM_ADDR_SPLIT, CS);
        unpack_f289_COMM_ADDR_SPLIT();
        // MOVE COMM-ADDR-SPLIT1 TO CUSTAD1O
        Cobol.move(f290_COMM_ADDR_SPLIT1, f168_CUSTAD1O, CS);
        // MOVE COMM-ADDR-SPLIT2 TO CUSTAD2O
        Cobol.move(f291_COMM_ADDR_SPLIT2, f175_CUSTAD2O, CS);
        // MOVE COMM-ADDR-SPLIT3 TO CUSTAD3O
        Cobol.move(f292_COMM_ADDR_SPLIT3, f182_CUSTAD3O, CS);
        // MOVE INQCUST-DOB TO COMM-DOB-SPLIT
        Cobol.move(f326_INQCUST_DOB, f285_COMM_DOB_SPLIT, CS);
        // MOVE COMM-DOB-SPLIT-DD TO DOBDDO
        Cobol.move(f286_COMM_DOB_SPLIT_DD, f189_DOBDDO, CS);
        // MOVE COMM-DOB-SPLIT-MM TO DOBMMO
        Cobol.move(f287_COMM_DOB_SPLIT_MM, f196_DOBMMO, CS);
        // MOVE COMM-DOB-SPLIT-YYYY TO DOBYYO
        Cobol.move(f288_COMM_DOB_SPLIT_YYYY, f203_DOBYYO, CS);
        // MOVE INQCUST-CREDIT-SCORE TO CREDIT-SCORE-9
        Cobol.move(f330_INQCUST_CREDIT_SCORE, f315_CREDIT_SCORE_9, CS);
        // MOVE CREDIT-SCORE-X TO CREDSCO
        Cobol.move(f313_CREDIT_SCORE_X, f210_CREDSCO, CS);
        // MOVE INQCUST-CS-REVIEW-DD TO SCRDTDDO
        Cobol.move(f332_INQCUST_CS_REVIEW_DD, f217_SCRDTDDO, CS);
        // MOVE INQCUST-CS-REVIEW-MM TO SCRDTMMO
        Cobol.move(f333_INQCUST_CS_REVIEW_MM, f224_SCRDTMMO, CS);
        // MOVE INQCUST-CS-REVIEW-YYYY TO SCRDTYYO
        Cobol.move(f334_INQCUST_CS_REVIEW_YYYY, f231_SCRDTYYO, CS);
        // MOVE SPACES TO MESSAGEO
        Cobol.moveFigurative(Figurative.SPACES, f238_MESSAGEO, CS);
        // IF CUSTNOI = ZERO OR CUSTNOI = '9999999999'
        if ((Cobol.compareFigurative(f34_CUSTNOI, Figurative.ZEROS, CS) == 0 || Cobol.compare(f34_CUSTNOI, "9999999999", CS) == 0)) {
            // MOVE 'Customer lookup successful.' TO MESSAGEO
            Cobol.move("Customer lookup successful.", f238_MESSAGEO, CS);
        } else {
            // STRING 'Customer lookup successful. <PF5> to Delete. <PF10' DELIMITED BY SIZE, '> to Update. ' DELIMITED BY SIZE INTO MESSAGEO
            Cobol.string(f238_MESSAGEO, null, CS, Cobol.StringPart.size("Customer lookup successful. <PF5> to Delete. <PF10", CS), Cobol.StringPart.size("> to Update.                       ", CS));
        }
        return 20;
    }

    /** GCD999. */
    private int p20() {
        // EXIT
        return 21;
    }

    /** DEL-CUST-DATA. */
    private int p21() {

        return 22;
    }

    /** DCD010. */
    private int p22() {
        // INITIALIZE DELCUS-COMMAREA
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f338_DELCUS_COMMAREA.storage(), f338_DELCUS_COMMAREA.offset() + 0, 4, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f338_DELCUS_COMMAREA.storage(), f338_DELCUS_COMMAREA.offset() + 4, 6, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f338_DELCUS_COMMAREA.storage(), f338_DELCUS_COMMAREA.offset() + 10, 10, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f338_DELCUS_COMMAREA.storage(), f338_DELCUS_COMMAREA.offset() + 20, 60, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f338_DELCUS_COMMAREA.storage(), f338_DELCUS_COMMAREA.offset() + 80, 160, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f338_DELCUS_COMMAREA.storage(), f338_DELCUS_COMMAREA.offset() + 240, 8, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f338_DELCUS_COMMAREA.storage(), f338_DELCUS_COMMAREA.offset() + 248, 3, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f338_DELCUS_COMMAREA.storage(), f338_DELCUS_COMMAREA.offset() + 251, 8, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f338_DELCUS_COMMAREA.storage(), f338_DELCUS_COMMAREA.offset() + 259, 1, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f338_DELCUS_COMMAREA.storage(), f338_DELCUS_COMMAREA.offset() + 260, 1, false), CS);
        // MOVE CUSTNO2I TO COMM-CUSTNO OF DELCUS-COMMAREA
        Cobol.move(f46_CUSTNO2I, f341_COMM_CUSTNO, CS);
        // EXEC CICS LINK PROGRAM('DELCUS') COMMAREA(DELCUS-COMMAREA) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) SYNCONRETURN END-EXEC
        Storage cw32 = Cobol.commarea(f338_DELCUS_COMMAREA, 261);
        DelcusDfhcommarea ca31 = out_DelcusDfhcommarea(Cobol.commarea(f338_DELCUS_COMMAREA, 261), 0);
        String lr30 = task.link("DELCUS".strip(), ca31, 261, cw32.bytes);
        if ("NORMAL".equals(lr30)) {
            if (!task.linkAreaBack()) { in_DelcusDfhcommarea(ca31, cw32, 0); }
            Cobol.commareaBack(cw32, f338_DELCUS_COMMAREA);
        }
        String exit33 = task.abendExit();
        if (exit33 != null) return GOTO | paragraph(exit33);
        if (task.ended()) throw abended();
        Cobol.store(f537_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr30)), false, CS);
        Cobol.store(f538_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
        f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(DetCics.resp(lr30)), 8, true, false, CS);
        f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(task.transferResp2()), 8, true, false, CS);
        // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
        if (!(f2_WS_CICS_RESP == 0L)) {
            // INITIALIZE ABNDINFO-REC
            Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 12, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 20, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 24, 10, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 34, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 42, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 46, 8, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 81, 600, false), CS);
            // MOVE EIBRESP TO ABND-RESPCODE
            Cobol.move(f537_EIBRESP, f491_ABND_RESPCODE, CS);
            // MOVE EIBRESP2 TO ABND-RESP2CODE
            Cobol.move(f538_EIBRESP2, f492_ABND_RESP2CODE, CS);
            // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
            DetCics.putText(f485_ABND_APPLID, task.assignApplid(), CS);
            // MOVE EIBTASKN TO ABND-TASKNO-KEY
            Cobol.move(f512_EIBTASKN, f484_ABND_TASKNO_KEY, CS);
            // MOVE EIBTRNID TO ABND-TRANID
            Cobol.move(f511_EIBTRNID, f486_ABND_TRANID, CS);
            // PERFORM POPULATE-TIME-DATE
            perform(45, 47);
            // MOVE WS-ORIG-DATE TO ABND-DATE
            Cobol.move(f461_WS_ORIG_DATE, f487_ABND_DATE, CS);
            // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
            Cobol.string(f488_ABND_TIME, null, CS, Cobol.StringPart.size(f477_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f478_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f478_WS_TIME_NOW_GRP_MM));
            // MOVE WS-U-TIME TO ABND-UTIME-KEY
            Cobol.move(f460_WS_U_TIME, f483_ABND_UTIME_KEY, CS);
            // MOVE 'HBNK' TO ABND-CODE
            Cobol.move("HBNK", f489_ABND_CODE, CS);
            // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
            DetCics.putText(f490_ABND_PROGRAM, "BNK1DCS ", CS);
            // MOVE ZEROS TO ABND-SQLCODE
            Cobol.moveFigurative(Figurative.ZEROS, f493_ABND_SQLCODE, CS);
            // STRING 'DCD010 - LINK DELCUS FAIL ' DELIMITED BY SIZE, 'EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY SIZE, ABN
            Cobol.string(f494_ABND_FREEFORM, null, CS, Cobol.StringPart.size("DCD010 - LINK DELCUS  FAIL ", CS), Cobol.StringPart.size("EIBRESP=", CS), Cobol.StringPart.size(f491_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f492_ABND_RESP2CODE));
            // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
            Storage cw36 = Cobol.commarea(f481_ABNDINFO_REC, 681);
            AbndprocDfhcommarea ca35 = out_AbndprocDfhcommarea(Cobol.commarea(f481_ABNDINFO_REC, 681), 0);
            String lr34 = task.link(f480_WS_ABEND_PGM.strip(), ca35, 681, cw36.bytes);
            if ("NORMAL".equals(lr34)) {
                if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca35, cw36, 0); }
                Cobol.commareaBack(cw36, f481_ABNDINFO_REC);
            }
            String exit37 = task.abendExit();
            if (exit37 != null) return GOTO | paragraph(exit37);
            if (task.ended()) throw abended();
            Cobol.store(f537_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr34)), false, CS);
            Cobol.store(f538_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
            if (DetCics.resp(lr34) != 0) {
                int to = condition(DetCics.condition(DetCics.resp(lr34)));
                if (to >= 0) return GOTO | to;
            }
            // INITIALIZE WS-FAIL-INFO
            pack_f4_WS_FAIL_INFO();
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 9, 70, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 85, 10, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 102, 10, 0, false, false, false), CS);
            unpack_f4_WS_FAIL_INFO();
            // MOVE 'BNK1DCS - DCD010 - LINK DELCUS FAIL ' TO WS-CICS-FAIL-MSG
            f6_WS_CICS_FAIL_MSG = "BNK1DCS - DCD010 - LINK DELCUS  FAIL                                  ";
            // MOVE WS-CICS-RESP TO WS-CICS-RESP-DISP
            Cobol.move(BigDecimal.valueOf(f2_WS_CICS_RESP), f8_WS_CICS_RESP_DISP, CS);
            // MOVE WS-CICS-RESP2 TO WS-CICS-RESP2-DISP
            Cobol.move(BigDecimal.valueOf(f3_WS_CICS_RESP2), f10_WS_CICS_RESP2_DISP, CS);
            // PERFORM RESTORE-TERM-DEF
            perform(36, 38);
            // PERFORM ABEND-THIS-TASK
            perform(42, 44);
        }
        // IF COMM-DEL-SUCCESS OF DELCUS-COMMAREA = 'N' AND COMM-DEL-FAIL-CD OF DELCUS-COMMAREA = '1'
        if ((Cobol.compare(f355_COMM_DEL_SUCCESS, "N", CS) == 0 && Cobol.compare(f356_COMM_DEL_FAIL_CD, "1", CS) == 0)) {
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f238_MESSAGEO, CS);
            // STRING 'Sorry but that Cust no was not found.' DELIMITED BY SIZE, ' Customer NOT deleted.' DELIMITED BY SIZE INTO MESSAGEO
            Cobol.string(f238_MESSAGEO, null, CS, Cobol.StringPart.size("Sorry but that Cust no was not found.", CS), Cobol.StringPart.size(" Customer NOT deleted.", CS));
            // MOVE 'N' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "N";
            // MOVE -1 TO CUSTNO2L
            Cobol.move(DM1, f41_CUSTNO2L, CS);
            // MOVE COMM-SCODE OF DELCUS-COMMAREA TO SORTCO
            Cobol.move(f340_COMM_SCODE, f147_SORTCO, CS);
            // GO TO DCD999
            if (true) return GOTO | 23;
        }
        // IF COMM-DEL-SUCCESS OF DELCUS-COMMAREA = 'N' AND COMM-DEL-FAIL-CD OF DELCUS-COMMAREA = '2'
        if ((Cobol.compare(f355_COMM_DEL_SUCCESS, "N", CS) == 0 && Cobol.compare(f356_COMM_DEL_FAIL_CD, "2", CS) == 0)) {
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f238_MESSAGEO, CS);
            // STRING 'Sorry but a datastore error occurred.' DELIMITED BY SIZE, ' Action NOT applied. ' DELIMITED BY SIZE INTO MESSAGEO
            Cobol.string(f238_MESSAGEO, null, CS, Cobol.StringPart.size("Sorry but a datastore error occurred.", CS), Cobol.StringPart.size(" Action NOT applied.  ", CS));
            // MOVE 'N' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "N";
            // MOVE COMM-SCODE OF DELCUS-COMMAREA TO SORTCO
            Cobol.move(f340_COMM_SCODE, f147_SORTCO, CS);
            // GO TO DCD999
            if (true) return GOTO | 23;
        }
        // IF COMM-DEL-SUCCESS OF DELCUS-COMMAREA = 'N' AND COMM-DEL-FAIL-CD OF DELCUS-COMMAREA = '3'
        if ((Cobol.compare(f355_COMM_DEL_SUCCESS, "N", CS) == 0 && Cobol.compare(f356_COMM_DEL_FAIL_CD, "3", CS) == 0)) {
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f238_MESSAGEO, CS);
            // STRING 'Sorry but a delete error occurred.' DELIMITED BY SIZE, ' Customer NOT deleted.' DELIMITED BY SIZE INTO MESSAGEO
            Cobol.string(f238_MESSAGEO, null, CS, Cobol.StringPart.size("Sorry but a delete error occurred.", CS), Cobol.StringPart.size(" Customer NOT deleted.", CS));
            // MOVE 'N' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "N";
            // MOVE COMM-SCODE OF DELCUS-COMMAREA TO SORTCO
            Cobol.move(f340_COMM_SCODE, f147_SORTCO, CS);
            // GO TO DCD999
            if (true) return GOTO | 23;
        }
        // IF COMM-DEL-SUCCESS OF DELCUS-COMMAREA = 'N'
        if (Cobol.compare(f355_COMM_DEL_SUCCESS, "N", CS) == 0) {
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f238_MESSAGEO, CS);
            // STRING 'Sorry but an error occurred.' DELIMITED BY SIZE, ' Customer NOT deleted.' DELIMITED BY SIZE INTO MESSAGEO
            Cobol.string(f238_MESSAGEO, null, CS, Cobol.StringPart.size("Sorry but an error occurred.", CS), Cobol.StringPart.size(" Customer NOT deleted.", CS));
            // MOVE 'N' TO VALID-DATA-SW
            f13_VALID_DATA_SW = "N";
            // MOVE COMM-SCODE OF DELCUS-COMMAREA TO SORTCO
            Cobol.move(f340_COMM_SCODE, f147_SORTCO, CS);
            // GO TO DCD999
            if (true) return GOTO | 23;
        }
        // MOVE SPACES TO SORTCO
        Cobol.moveFigurative(Figurative.SPACES, f147_SORTCO, CS);
        // MOVE SPACES TO CUSTNO2O
        Cobol.moveFigurative(Figurative.SPACES, f154_CUSTNO2O, CS);
        // MOVE SPACES TO CUSTNAMO
        Cobol.moveFigurative(Figurative.SPACES, f161_CUSTNAMO, CS);
        // MOVE SPACES TO CUSTAD1O
        Cobol.moveFigurative(Figurative.SPACES, f168_CUSTAD1O, CS);
        // MOVE SPACES TO CUSTAD2O
        Cobol.moveFigurative(Figurative.SPACES, f175_CUSTAD2O, CS);
        // MOVE SPACES TO CUSTAD3O
        Cobol.moveFigurative(Figurative.SPACES, f182_CUSTAD3O, CS);
        // MOVE SPACES TO DOBDDO
        Cobol.moveFigurative(Figurative.SPACES, f189_DOBDDO, CS);
        // MOVE SPACES TO DOBMMO
        Cobol.moveFigurative(Figurative.SPACES, f196_DOBMMO, CS);
        // MOVE SPACES TO DOBYYO
        Cobol.moveFigurative(Figurative.SPACES, f203_DOBYYO, CS);
        // MOVE SPACES TO CREDSCO
        Cobol.moveFigurative(Figurative.SPACES, f210_CREDSCO, CS);
        // MOVE SPACES TO SCRDTDDO
        Cobol.moveFigurative(Figurative.SPACES, f217_SCRDTDDO, CS);
        // MOVE SPACES TO SCRDTMMO
        Cobol.moveFigurative(Figurative.SPACES, f224_SCRDTMMO, CS);
        // MOVE SPACES TO SCRDTYYO
        Cobol.moveFigurative(Figurative.SPACES, f231_SCRDTYYO, CS);
        // MOVE SPACES TO MESSAGEO
        Cobol.moveFigurative(Figurative.SPACES, f238_MESSAGEO, CS);
        // STRING 'Customer ' DELIMITED BY SIZE, COMM-CUSTNO OF DELCUS-COMMAREA DELIMITED BY SIZE, ' and associated accounts were successfully' DELIMITED BY SIZE
        Cobol.string(f238_MESSAGEO, null, CS, Cobol.StringPart.size("Customer ", CS), Cobol.StringPart.size(f341_COMM_CUSTNO), Cobol.StringPart.size(" and associated accounts were successfully", CS), Cobol.StringPart.size(" deleted.", CS));
        return 23;
    }

    /** DCD999. */
    private int p23() {
        // EXIT
        return 24;
    }

    /** UPDATE-CUST-DATA. */
    private int p24() {

        return 25;
    }

    /** UPDCD010. */
    private int p25() {
        // INITIALIZE UPDCUST-COMMAREA
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f357_UPDCUST_COMMAREA.storage(), f357_UPDCUST_COMMAREA.offset() + 0, 4, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f357_UPDCUST_COMMAREA.storage(), f357_UPDCUST_COMMAREA.offset() + 4, 6, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f357_UPDCUST_COMMAREA.storage(), f357_UPDCUST_COMMAREA.offset() + 10, 10, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f357_UPDCUST_COMMAREA.storage(), f357_UPDCUST_COMMAREA.offset() + 20, 60, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f357_UPDCUST_COMMAREA.storage(), f357_UPDCUST_COMMAREA.offset() + 80, 160, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f357_UPDCUST_COMMAREA.storage(), f357_UPDCUST_COMMAREA.offset() + 240, 8, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f357_UPDCUST_COMMAREA.storage(), f357_UPDCUST_COMMAREA.offset() + 248, 3, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f357_UPDCUST_COMMAREA.storage(), f357_UPDCUST_COMMAREA.offset() + 251, 8, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f357_UPDCUST_COMMAREA.storage(), f357_UPDCUST_COMMAREA.offset() + 259, 1, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f357_UPDCUST_COMMAREA.storage(), f357_UPDCUST_COMMAREA.offset() + 260, 1, false), CS);
        // MOVE SORTCI TO COMM-SCODE OF UPDCUST-COMMAREA
        Cobol.move(f40_SORTCI, f359_COMM_SCODE, CS);
        // MOVE CUSTNO2I TO COMM-CUSTNO OF UPDCUST-COMMAREA
        Cobol.move(f46_CUSTNO2I, f360_COMM_CUSTNO, CS);
        // MOVE CUSTNAMI TO COMM-NAME OF UPDCUST-COMMAREA
        Cobol.move(f52_CUSTNAMI, f361_COMM_NAME, CS);
        // STRING CUSTAD1I DELIMITED BY SIZE, CUSTAD2I DELIMITED BY SIZE, CUSTAD3I DELIMITED BY SIZE, INTO COMM-ADDR OF UPDCUST-COMMAREA
        Cobol.string(f362_COMM_ADDR, null, CS, Cobol.StringPart.size(f58_CUSTAD1I), Cobol.StringPart.size(f64_CUSTAD2I), Cobol.StringPart.size(f70_CUSTAD3I));
        // MOVE DOBDDI TO COMM-DOBX-DD
        Cobol.move(f76_DOBDDI, f295_COMM_DOBX_DD, CS);
        // MOVE DOBMMI TO COMM-DOBX-MM
        Cobol.move(f82_DOBMMI, f296_COMM_DOBX_MM, CS);
        // MOVE DOBYYI TO COMM-DOBX-YYYY
        Cobol.move(f88_DOBYYI, f297_COMM_DOBX_YYYY, CS);
        // MOVE COMM-DOB-UPD-9 TO COMM-DOB OF UPDCUST-COMMAREA
        Cobol.move(f298_COMM_DOB_UPD_9, f363_COMM_DOB, CS);
        // MOVE CREDSCI TO CREDIT-SCORE-X
        Cobol.move(f94_CREDSCI, f313_CREDIT_SCORE_X, CS);
        // MOVE CREDIT-SCORE-9 TO COMM-CREDIT-SCORE OF UPDCUST-COMMAREA
        Cobol.move(f315_CREDIT_SCORE_9, f368_COMM_CREDIT_SCORE, CS);
        // MOVE SCRDTDDI TO COMM-CS-REVIEWX-DD
        Cobol.move(f100_SCRDTDDI, f304_COMM_CS_REVIEWX_DD, CS);
        // MOVE SCRDTMMI TO COMM-CS-REVIEWX-MM
        Cobol.move(f106_SCRDTMMI, f305_COMM_CS_REVIEWX_MM, CS);
        // MOVE SCRDTYYI TO COMM-CS-REVIEWX-YYYY
        Cobol.move(f112_SCRDTYYI, f306_COMM_CS_REVIEWX_YYYY, CS);
        // MOVE COMM-CS-REVIEW-UPD-9 TO COMM-CS-REVIEW-DATE OF UPDCUST-COMMAREA
        Cobol.move(f307_COMM_CS_REVIEW_UPD_9, f369_COMM_CS_REVIEW_DATE, CS);
        // MOVE SPACE TO COMM-UPD-SUCCESS
        Cobol.moveFigurative(Figurative.SPACES, f374_COMM_UPD_SUCCESS, CS);
        // MOVE SPACE TO COMM-UPD-FAIL-CD
        Cobol.moveFigurative(Figurative.SPACES, f375_COMM_UPD_FAIL_CD, CS);
        // EXEC CICS LINK PROGRAM('UPDCUST') COMMAREA(UPDCUST-COMMAREA) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) SYNCONRETURN END-EXEC
        Storage cw40 = Cobol.commarea(f357_UPDCUST_COMMAREA, 261);
        UpdcustDfhcommarea ca39 = out_UpdcustDfhcommarea(Cobol.commarea(f357_UPDCUST_COMMAREA, 261), 0);
        String lr38 = task.link("UPDCUST".strip(), ca39, 261, cw40.bytes);
        if ("NORMAL".equals(lr38)) {
            if (!task.linkAreaBack()) { in_UpdcustDfhcommarea(ca39, cw40, 0); }
            Cobol.commareaBack(cw40, f357_UPDCUST_COMMAREA);
        }
        String exit41 = task.abendExit();
        if (exit41 != null) return GOTO | paragraph(exit41);
        if (task.ended()) throw abended();
        Cobol.store(f537_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr38)), false, CS);
        Cobol.store(f538_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
        f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(DetCics.resp(lr38)), 8, true, false, CS);
        f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(task.transferResp2()), 8, true, false, CS);
        // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
        if (!(f2_WS_CICS_RESP == 0L)) {
            // INITIALIZE ABNDINFO-REC
            Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 12, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 20, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 24, 10, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 34, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 42, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 46, 8, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 81, 600, false), CS);
            // MOVE EIBRESP TO ABND-RESPCODE
            Cobol.move(f537_EIBRESP, f491_ABND_RESPCODE, CS);
            // MOVE EIBRESP2 TO ABND-RESP2CODE
            Cobol.move(f538_EIBRESP2, f492_ABND_RESP2CODE, CS);
            // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
            DetCics.putText(f485_ABND_APPLID, task.assignApplid(), CS);
            // MOVE EIBTASKN TO ABND-TASKNO-KEY
            Cobol.move(f512_EIBTASKN, f484_ABND_TASKNO_KEY, CS);
            // MOVE EIBTRNID TO ABND-TRANID
            Cobol.move(f511_EIBTRNID, f486_ABND_TRANID, CS);
            // PERFORM POPULATE-TIME-DATE
            perform(45, 47);
            // MOVE WS-ORIG-DATE TO ABND-DATE
            Cobol.move(f461_WS_ORIG_DATE, f487_ABND_DATE, CS);
            // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
            Cobol.string(f488_ABND_TIME, null, CS, Cobol.StringPart.size(f477_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f478_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f478_WS_TIME_NOW_GRP_MM));
            // MOVE WS-U-TIME TO ABND-UTIME-KEY
            Cobol.move(f460_WS_U_TIME, f483_ABND_UTIME_KEY, CS);
            // MOVE 'HBNK' TO ABND-CODE
            Cobol.move("HBNK", f489_ABND_CODE, CS);
            // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
            DetCics.putText(f490_ABND_PROGRAM, "BNK1DCS ", CS);
            // MOVE ZEROS TO ABND-SQLCODE
            Cobol.moveFigurative(Figurative.ZEROS, f493_ABND_SQLCODE, CS);
            // STRING 'UAPDC010 - LINK UPDCUST FAIL' DELIMITED BY SIZE, 'EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY SIZE, A
            Cobol.string(f494_ABND_FREEFORM, null, CS, Cobol.StringPart.size("UAPDC010 - LINK UPDCUST  FAIL", CS), Cobol.StringPart.size("EIBRESP=", CS), Cobol.StringPart.size(f491_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f492_ABND_RESP2CODE));
            // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
            Storage cw44 = Cobol.commarea(f481_ABNDINFO_REC, 681);
            AbndprocDfhcommarea ca43 = out_AbndprocDfhcommarea(Cobol.commarea(f481_ABNDINFO_REC, 681), 0);
            String lr42 = task.link(f480_WS_ABEND_PGM.strip(), ca43, 681, cw44.bytes);
            if ("NORMAL".equals(lr42)) {
                if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca43, cw44, 0); }
                Cobol.commareaBack(cw44, f481_ABNDINFO_REC);
            }
            String exit45 = task.abendExit();
            if (exit45 != null) return GOTO | paragraph(exit45);
            if (task.ended()) throw abended();
            Cobol.store(f537_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr42)), false, CS);
            Cobol.store(f538_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
            if (DetCics.resp(lr42) != 0) {
                int to = condition(DetCics.condition(DetCics.resp(lr42)));
                if (to >= 0) return GOTO | to;
            }
            // INITIALIZE WS-FAIL-INFO
            pack_f4_WS_FAIL_INFO();
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 9, 70, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 85, 10, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 102, 10, 0, false, false, false), CS);
            unpack_f4_WS_FAIL_INFO();
            // MOVE 'BNK1DCS - UPDCD010 - LINK UPDCUST FAIL ' TO WS-CICS-FAIL-MSG
            f6_WS_CICS_FAIL_MSG = "BNK1DCS - UPDCD010 - LINK UPDCUST  FAIL                               ";
            // MOVE WS-CICS-RESP TO WS-CICS-RESP-DISP
            Cobol.move(BigDecimal.valueOf(f2_WS_CICS_RESP), f8_WS_CICS_RESP_DISP, CS);
            // MOVE WS-CICS-RESP2 TO WS-CICS-RESP2-DISP
            Cobol.move(BigDecimal.valueOf(f3_WS_CICS_RESP2), f10_WS_CICS_RESP2_DISP, CS);
            // PERFORM RESTORE-TERM-DEF
            perform(36, 38);
            // PERFORM ABEND-THIS-TASK
            perform(42, 44);
        }
        // IF COMM-UPD-SUCCESS = 'N'
        if (Cobol.compare(f374_COMM_UPD_SUCCESS, "N", CS) == 0) {
            // EVALUATE COMM-UPD-FAIL-CD
            if ((Cobol.compare(f375_COMM_UPD_FAIL_CD, "1", CS) == 0)) {
                // MOVE SPACES TO MESSAGEO
                Cobol.moveFigurative(Figurative.SPACES, f238_MESSAGEO, CS);
                // STRING 'Sorry but that Cust no was not found.' DELIMITED BY SIZE, ' Customer NOT updated.' DELIMITED BY SIZE INTO MESSAGEO
                Cobol.string(f238_MESSAGEO, null, CS, Cobol.StringPart.size("Sorry but that Cust no was not found.", CS), Cobol.StringPart.size(" Customer NOT updated.", CS));
                // MOVE 'N' TO VALID-DATA-SW
                f13_VALID_DATA_SW = "N";
                // MOVE -1 TO CUSTNO2L
                Cobol.move(DM1, f41_CUSTNO2L, CS);
                // MOVE COMM-SCODE OF UPDCUST-COMMAREA TO SORTCO
                Cobol.move(f359_COMM_SCODE, f147_SORTCO, CS);
                // GO TO UPDCD999
                if (true) return GOTO | 26;
            } else if ((Cobol.compare(f375_COMM_UPD_FAIL_CD, "2", CS) == 0)) {
                // MOVE SPACES TO MESSAGEO
                Cobol.moveFigurative(Figurative.SPACES, f238_MESSAGEO, CS);
                // STRING 'Sorry but a datastore error occurred.' DELIMITED BY SIZE, ' Customer NOT updated.' DELIMITED BY SIZE INTO MESSAGEO
                Cobol.string(f238_MESSAGEO, null, CS, Cobol.StringPart.size("Sorry but a datastore error occurred.", CS), Cobol.StringPart.size(" Customer NOT updated.", CS));
                // MOVE 'N' TO VALID-DATA-SW
                f13_VALID_DATA_SW = "N";
                // MOVE -1 TO CUSTNO2L
                Cobol.move(DM1, f41_CUSTNO2L, CS);
                // MOVE COMM-SCODE OF UPDCUST-COMMAREA TO SORTCO
                Cobol.move(f359_COMM_SCODE, f147_SORTCO, CS);
                // GO TO UPDCD999
                if (true) return GOTO | 26;
            } else if ((Cobol.compare(f375_COMM_UPD_FAIL_CD, "3", CS) == 0)) {
                // MOVE SPACES TO MESSAGEO
                Cobol.moveFigurative(Figurative.SPACES, f238_MESSAGEO, CS);
                // STRING 'Sorry but an update error occurred.' DELIMITED BY SIZE, ' Customer NOT updated.' DELIMITED BY SIZE INTO MESSAGEO
                Cobol.string(f238_MESSAGEO, null, CS, Cobol.StringPart.size("Sorry but an update error occurred.", CS), Cobol.StringPart.size(" Customer NOT updated.", CS));
                // MOVE 'N' TO VALID-DATA-SW
                f13_VALID_DATA_SW = "N";
                // MOVE COMM-SCODE OF UPDCUST-COMMAREA TO SORTCO
                Cobol.move(f359_COMM_SCODE, f147_SORTCO, CS);
                // MOVE -1 TO CUSTNO2L
                Cobol.move(DM1, f41_CUSTNO2L, CS);
                // GO TO UPDCD999
                if (true) return GOTO | 26;
            } else if (true) {
                // MOVE SPACES TO MESSAGEO
                Cobol.moveFigurative(Figurative.SPACES, f238_MESSAGEO, CS);
                // STRING 'Sorry but an unknown error occurred.' DELIMITED BY SIZE, ' Customer NOT updated.' DELIMITED BY SIZE INTO MESSAGEO
                Cobol.string(f238_MESSAGEO, null, CS, Cobol.StringPart.size("Sorry but an unknown error occurred.", CS), Cobol.StringPart.size(" Customer NOT updated.", CS));
                // MOVE 'N' TO VALID-DATA-SW
                f13_VALID_DATA_SW = "N";
                // MOVE COMM-SCODE OF UPDCUST-COMMAREA TO SORTCO
                Cobol.move(f359_COMM_SCODE, f147_SORTCO, CS);
                // MOVE -1 TO CUSTNO2L
                Cobol.move(DM1, f41_CUSTNO2L, CS);
                // GO TO UPDCD999
                if (true) return GOTO | 26;
            }
        }
        // MOVE COMM-SCODE OF UPDCUST-COMMAREA TO SORTCO
        Cobol.move(f359_COMM_SCODE, f147_SORTCO, CS);
        // MOVE COMM-CUSTNO OF UPDCUST-COMMAREA TO CUSTNO2O
        Cobol.move(f360_COMM_CUSTNO, f154_CUSTNO2O, CS);
        // MOVE COMM-NAME OF UPDCUST-COMMAREA TO CUSTNAMO
        Cobol.move(f361_COMM_NAME, f161_CUSTNAMO, CS);
        // MOVE COMM-ADDR OF UPDCUST-COMMAREA TO COMM-ADDR-SPLIT
        pack_f289_COMM_ADDR_SPLIT();
        Cobol.move(f362_COMM_ADDR, f289_COMM_ADDR_SPLIT, CS);
        unpack_f289_COMM_ADDR_SPLIT();
        // MOVE COMM-ADDR-SPLIT1 TO CUSTAD1O
        Cobol.move(f290_COMM_ADDR_SPLIT1, f168_CUSTAD1O, CS);
        // MOVE COMM-ADDR-SPLIT2 TO CUSTAD2O
        Cobol.move(f291_COMM_ADDR_SPLIT2, f175_CUSTAD2O, CS);
        // MOVE COMM-ADDR-SPLIT3 TO CUSTAD3O
        Cobol.move(f292_COMM_ADDR_SPLIT3, f182_CUSTAD3O, CS);
        // MOVE COMM-DOB OF UPDCUST-COMMAREA TO COMM-DOB-SPLIT
        Cobol.move(f363_COMM_DOB, f285_COMM_DOB_SPLIT, CS);
        // MOVE COMM-DOB-SPLIT-DD TO DOBDDO
        Cobol.move(f286_COMM_DOB_SPLIT_DD, f189_DOBDDO, CS);
        // MOVE COMM-DOB-SPLIT-MM TO DOBMMO
        Cobol.move(f287_COMM_DOB_SPLIT_MM, f196_DOBMMO, CS);
        // MOVE COMM-DOB-SPLIT-YYYY TO DOBYYO
        Cobol.move(f288_COMM_DOB_SPLIT_YYYY, f203_DOBYYO, CS);
        // MOVE COMM-CREDIT-SCORE OF UPDCUST-COMMAREA TO CREDIT-SCORE-9
        Cobol.move(f368_COMM_CREDIT_SCORE, f315_CREDIT_SCORE_9, CS);
        // MOVE CREDIT-SCORE-X TO CREDSCO
        Cobol.move(f313_CREDIT_SCORE_X, f210_CREDSCO, CS);
        // MOVE COMM-CS-DAY OF UPDCUST-COMMAREA TO SCRDTDDO
        Cobol.move(f371_COMM_CS_DAY, f217_SCRDTDDO, CS);
        // MOVE COMM-CS-MONTH OF UPDCUST-COMMAREA TO SCRDTMMO
        Cobol.move(f372_COMM_CS_MONTH, f224_SCRDTMMO, CS);
        // MOVE COMM-CS-YEAR OF UPDCUST-COMMAREA TO SCRDTYYO
        Cobol.move(f373_COMM_CS_YEAR, f231_SCRDTYYO, CS);
        // MOVE SPACES TO MESSAGEO
        Cobol.moveFigurative(Figurative.SPACES, f238_MESSAGEO, CS);
        // STRING 'Customer ' DELIMITED BY SIZE, COMM-CUSTNO OF UPDCUST-COMMAREA DELIMITED BY SIZE, ' was updated successfully' DELIMITED BY SIZE, INTO MESSAGEO
        Cobol.string(f238_MESSAGEO, null, CS, Cobol.StringPart.size("Customer ", CS), Cobol.StringPart.size(f360_COMM_CUSTNO), Cobol.StringPart.size(" was updated successfully", CS));
        // MOVE -1 TO CUSTNOL
        Cobol.move(DM1, f29_CUSTNOL, CS);
        // PERFORM PROT-CUST-DATA
        perform(48, 50);
        return 26;
    }

    /** UPDCD999. */
    private int p26() {
        // EXIT
        return 27;
    }

    /** UNPROT-CUST-DATA. */
    private int p27() {

        return 28;
    }

    /** UCD010. */
    private int p28() {
        // MOVE 'CUST' TO COMM-EYE OF DFHCOMMAREA
        Cobol.move("CUST", f497_COMM_EYE, CS);
        // MOVE SORTCO TO COMM-SCODE OF DFHCOMMAREA
        Cobol.move(f147_SORTCO, f498_COMM_SCODE, CS);
        // MOVE CUSTNO2O TO COMM-CUSTNO OF DFHCOMMAREA
        Cobol.move(f154_CUSTNO2O, f499_COMM_CUSTNO, CS);
        // MOVE CUSTNAMO TO COMM-NAME OF DFHCOMMAREA
        Cobol.move(f161_CUSTNAMO, f500_COMM_NAME, CS);
        // MOVE CUSTAD1O TO COMM-ADDR-UPD1
        f317_COMM_ADDR_UPD1 = Cobol.moveText(f168_CUSTAD1O, 60, CS);
        // MOVE CUSTAD2O TO COMM-ADDR-UPD2
        f318_COMM_ADDR_UPD2 = Cobol.moveText(f175_CUSTAD2O, 60, CS);
        // MOVE CUSTAD3O TO COMM-ADDR-UPD3
        f319_COMM_ADDR_UPD3 = Cobol.moveText(f182_CUSTAD3O, 40, CS);
        // MOVE COMM-ADDR-UPD-SPLIT TO COMM-ADDR OF DFHCOMMAREA
        pack_f316_COMM_ADDR_UPD_SPLIT();
        Cobol.move(f316_COMM_ADDR_UPD_SPLIT, f501_COMM_ADDR, CS);
        // MOVE DOBDDO TO COMM-DOBX-DD
        Cobol.move(f189_DOBDDO, f295_COMM_DOBX_DD, CS);
        // MOVE DOBMMO TO COMM-DOBX-MM
        Cobol.move(f196_DOBMMO, f296_COMM_DOBX_MM, CS);
        // MOVE DOBYYO TO COMM-DOBX-YYYY
        Cobol.move(f203_DOBYYO, f297_COMM_DOBX_YYYY, CS);
        // MOVE COMM-DOB-UPD-9 TO COMM-DOB OF DFHCOMMAREA
        Cobol.move(f298_COMM_DOB_UPD_9, f502_COMM_DOB, CS);
        // MOVE CREDSCO TO CREDIT-SCORE-X
        Cobol.move(f210_CREDSCO, f313_CREDIT_SCORE_X, CS);
        // MOVE CREDIT-SCORE-9 TO COMM-CREDIT-SCORE OF DFHCOMMAREA
        Cobol.move(f315_CREDIT_SCORE_9, f503_COMM_CREDIT_SCORE, CS);
        // MOVE SCRDTDDO TO COMM-CS-REVIEWX-DD
        Cobol.move(f217_SCRDTDDO, f304_COMM_CS_REVIEWX_DD, CS);
        // MOVE SCRDTMMO TO COMM-CS-REVIEWX-MM
        Cobol.move(f224_SCRDTMMO, f305_COMM_CS_REVIEWX_MM, CS);
        // MOVE SCRDTYYO TO COMM-CS-REVIEWX-YYYY
        Cobol.move(f231_SCRDTYYO, f306_COMM_CS_REVIEWX_YYYY, CS);
        // MOVE COMM-CS-REVIEW-UPD-9 TO COMM-CS-REVIEW-DATE OF DFHCOMMAREA
        Cobol.move(f307_COMM_CS_REVIEW_UPD_9, f504_COMM_CS_REVIEW_DATE, CS);
        // MOVE 'Y' TO COMM-UPD
        Cobol.move("Y", f507_COMM_UPD, CS);
        // MOVE DFHGREEN TO CUSTNAMC
        Cobol.move(f427_DFHGREEN, f156_CUSTNAMC, CS);
        // MOVE 'A' TO CUSTNAMA
        Cobol.move("A", f50_CUSTNAMA, CS);
        // MOVE DFHUNDLN TO CUSTNAMH
        Cobol.move(f435_DFHUNDLN, f158_CUSTNAMH, CS);
        // MOVE -1 TO CUSTNAML
        Cobol.move(DM1, f47_CUSTNAML, CS);
        // MOVE DFHGREEN TO CUSTAD1C
        Cobol.move(f427_DFHGREEN, f163_CUSTAD1C, CS);
        // MOVE 'A' TO CUSTAD1A
        Cobol.move("A", f56_CUSTAD1A, CS);
        // MOVE DFHUNDLN TO CUSTAD1H
        Cobol.move(f435_DFHUNDLN, f165_CUSTAD1H, CS);
        // MOVE DFHGREEN TO CUSTAD2C
        Cobol.move(f427_DFHGREEN, f170_CUSTAD2C, CS);
        // MOVE 'A' TO CUSTAD2A
        Cobol.move("A", f62_CUSTAD2A, CS);
        // MOVE DFHUNDLN TO CUSTAD2H
        Cobol.move(f435_DFHUNDLN, f172_CUSTAD2H, CS);
        // MOVE DFHGREEN TO CUSTAD3C
        Cobol.move(f427_DFHGREEN, f177_CUSTAD3C, CS);
        // MOVE 'A' TO CUSTAD3A
        Cobol.move("A", f68_CUSTAD3A, CS);
        // MOVE DFHUNDLN TO CUSTAD3H
        Cobol.move(f435_DFHUNDLN, f179_CUSTAD3H, CS);
        // MOVE DFHBMASK TO CUSTNOA
        Cobol.move(f397_DFHBMASK, f32_CUSTNOA, CS);
        // MOVE DFHNEUTR TO CUSTNOC
        Cobol.move(f430_DFHNEUTR, f135_CUSTNOC, CS);
        // MOVE HIGH-VALUES TO CUSTNOH
        Cobol.moveFigurative(Figurative.HIGH_VALUES, f137_CUSTNOH, CS);
        return 29;
    }

    /** UCD999. */
    private int p29() {
        // EXIT
        return 30;
    }

    /** SEND-MAP. */
    private int p30() {

        return 31;
    }

    /** SM010. */
    private int p31() {
        // IF SEND-ERASE
        if (isSendErase()) {
            // EXEC CICS SEND MAP('BNK1DC') MAPSET('BNK1DCM') FROM(BNK1DCO) ERASE CURSOR RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
            java.util.Map<String, String> values46 = new java.util.LinkedHashMap<>();
            CicsTask.MapSubfields sub47 = new CicsTask.MapSubfields();
            values46.put("COMPANY", Cobol.text(f133_COMPANYO, CS));
            DetCics.subfields(sub47, "COMPANY", f23_COMPANYL, f26_COMPANYA, f128_COMPANYC, f130_COMPANYH, CS);
            values46.put("CUSTNO", Cobol.text(f140_CUSTNOO, CS));
            DetCics.subfields(sub47, "CUSTNO", f29_CUSTNOL, f32_CUSTNOA, f135_CUSTNOC, f137_CUSTNOH, CS);
            values46.put("SORTC", Cobol.text(f147_SORTCO, CS));
            DetCics.subfields(sub47, "SORTC", f35_SORTCL, f38_SORTCA, f142_SORTCC, f144_SORTCH, CS);
            values46.put("CUSTNO2", Cobol.text(f154_CUSTNO2O, CS));
            DetCics.subfields(sub47, "CUSTNO2", f41_CUSTNO2L, f44_CUSTNO2A, f149_CUSTNO2C, f151_CUSTNO2H, CS);
            values46.put("CUSTNAM", Cobol.text(f161_CUSTNAMO, CS));
            DetCics.subfields(sub47, "CUSTNAM", f47_CUSTNAML, f50_CUSTNAMA, f156_CUSTNAMC, f158_CUSTNAMH, CS);
            values46.put("CUSTAD1", Cobol.text(f168_CUSTAD1O, CS));
            DetCics.subfields(sub47, "CUSTAD1", f53_CUSTAD1L, f56_CUSTAD1A, f163_CUSTAD1C, f165_CUSTAD1H, CS);
            values46.put("CUSTAD2", Cobol.text(f175_CUSTAD2O, CS));
            DetCics.subfields(sub47, "CUSTAD2", f59_CUSTAD2L, f62_CUSTAD2A, f170_CUSTAD2C, f172_CUSTAD2H, CS);
            values46.put("CUSTAD3", Cobol.text(f182_CUSTAD3O, CS));
            DetCics.subfields(sub47, "CUSTAD3", f65_CUSTAD3L, f68_CUSTAD3A, f177_CUSTAD3C, f179_CUSTAD3H, CS);
            values46.put("DOBDD", Cobol.text(f189_DOBDDO, CS));
            DetCics.subfields(sub47, "DOBDD", f71_DOBDDL, f74_DOBDDA, f184_DOBDDC, f186_DOBDDH, CS);
            values46.put("DOBMM", Cobol.text(f196_DOBMMO, CS));
            DetCics.subfields(sub47, "DOBMM", f77_DOBMML, f80_DOBMMA, f191_DOBMMC, f193_DOBMMH, CS);
            values46.put("DOBYY", Cobol.text(f203_DOBYYO, CS));
            DetCics.subfields(sub47, "DOBYY", f83_DOBYYL, f86_DOBYYA, f198_DOBYYC, f200_DOBYYH, CS);
            values46.put("CREDSC", Cobol.text(f210_CREDSCO, CS));
            DetCics.subfields(sub47, "CREDSC", f89_CREDSCL, f92_CREDSCA, f205_CREDSCC, f207_CREDSCH, CS);
            values46.put("SCRDTDD", Cobol.text(f217_SCRDTDDO, CS));
            DetCics.subfields(sub47, "SCRDTDD", f95_SCRDTDDL, f98_SCRDTDDA, f212_SCRDTDDC, f214_SCRDTDDH, CS);
            values46.put("SCRDTMM", Cobol.text(f224_SCRDTMMO, CS));
            DetCics.subfields(sub47, "SCRDTMM", f101_SCRDTMML, f104_SCRDTMMA, f219_SCRDTMMC, f221_SCRDTMMH, CS);
            values46.put("SCRDTYY", Cobol.text(f231_SCRDTYYO, CS));
            DetCics.subfields(sub47, "SCRDTYY", f107_SCRDTYYL, f110_SCRDTYYA, f226_SCRDTYYC, f228_SCRDTYYH, CS);
            values46.put("MESSAGE", Cobol.text(f238_MESSAGEO, CS));
            DetCics.subfields(sub47, "MESSAGE", f113_MESSAGEL, f116_MESSAGEA, f233_MESSAGEC, f235_MESSAGEH, CS);
            values46.put("DUMMY", Cobol.text(f245_DUMMYO, CS));
            DetCics.subfields(sub47, "DUMMY", f119_DUMMYL, f122_DUMMYA, f240_DUMMYC, f242_DUMMYH, CS);
            Bnk1dcScreen screen48 = Bnk1dcScreen.fromValues(values46);
            int[] planned49 = task.planned("SEND-MAP", "BNK1DC");
            if (planned49[0] == 0) task.sendMap("BNK1DC", "BNK1DCM", screen48, sub47, "ERASE", "CURSOR");
            Cobol.store(f537_EIBRESP, BigDecimal.valueOf(planned49[0]), false, CS);
            Cobol.store(f538_EIBRESP2, BigDecimal.valueOf(planned49[1]), false, CS);
            f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(planned49[0]), 8, true, false, CS);
            f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(planned49[1]), 8, true, false, CS);
            // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
            if (!(f2_WS_CICS_RESP == 0L)) {
                // INITIALIZE ABNDINFO-REC
                Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 12, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 20, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 24, 10, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 34, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 42, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 46, 8, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 81, 600, false), CS);
                // MOVE EIBRESP TO ABND-RESPCODE
                Cobol.move(f537_EIBRESP, f491_ABND_RESPCODE, CS);
                // MOVE EIBRESP2 TO ABND-RESP2CODE
                Cobol.move(f538_EIBRESP2, f492_ABND_RESP2CODE, CS);
                // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
                DetCics.putText(f485_ABND_APPLID, task.assignApplid(), CS);
                // MOVE EIBTASKN TO ABND-TASKNO-KEY
                Cobol.move(f512_EIBTASKN, f484_ABND_TASKNO_KEY, CS);
                // MOVE EIBTRNID TO ABND-TRANID
                Cobol.move(f511_EIBTRNID, f486_ABND_TRANID, CS);
                // PERFORM POPULATE-TIME-DATE
                perform(45, 47);
                // MOVE WS-ORIG-DATE TO ABND-DATE
                Cobol.move(f461_WS_ORIG_DATE, f487_ABND_DATE, CS);
                // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
                Cobol.string(f488_ABND_TIME, null, CS, Cobol.StringPart.size(f477_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f478_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f478_WS_TIME_NOW_GRP_MM));
                // MOVE WS-U-TIME TO ABND-UTIME-KEY
                Cobol.move(f460_WS_U_TIME, f483_ABND_UTIME_KEY, CS);
                // MOVE 'HBNK' TO ABND-CODE
                Cobol.move("HBNK", f489_ABND_CODE, CS);
                // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
                DetCics.putText(f490_ABND_PROGRAM, "BNK1DCS ", CS);
                // MOVE ZEROS TO ABND-SQLCODE
                Cobol.moveFigurative(Figurative.ZEROS, f493_ABND_SQLCODE, CS);
                // STRING 'SM010 - SEND MAP ERASE FAIL ' DELIMITED BY SIZE, 'EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY SIZE, A
                Cobol.string(f494_ABND_FREEFORM, null, CS, Cobol.StringPart.size("SM010 - SEND MAP ERASE FAIL ", CS), Cobol.StringPart.size("EIBRESP=", CS), Cobol.StringPart.size(f491_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f492_ABND_RESP2CODE));
                // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
                Storage cw52 = Cobol.commarea(f481_ABNDINFO_REC, 681);
                AbndprocDfhcommarea ca51 = out_AbndprocDfhcommarea(Cobol.commarea(f481_ABNDINFO_REC, 681), 0);
                String lr50 = task.link(f480_WS_ABEND_PGM.strip(), ca51, 681, cw52.bytes);
                if ("NORMAL".equals(lr50)) {
                    if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca51, cw52, 0); }
                    Cobol.commareaBack(cw52, f481_ABNDINFO_REC);
                }
                String exit53 = task.abendExit();
                if (exit53 != null) return GOTO | paragraph(exit53);
                if (task.ended()) throw abended();
                Cobol.store(f537_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr50)), false, CS);
                Cobol.store(f538_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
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
                // MOVE 'BNK1DCS - SM010 - SEND MAP ERASE FAIL ' TO WS-CICS-FAIL-MSG
                f6_WS_CICS_FAIL_MSG = "BNK1DCS - SM010 - SEND MAP ERASE FAIL                                 ";
                // MOVE WS-CICS-RESP TO WS-CICS-RESP-DISP
                Cobol.move(BigDecimal.valueOf(f2_WS_CICS_RESP), f8_WS_CICS_RESP_DISP, CS);
                // MOVE WS-CICS-RESP2 TO WS-CICS-RESP2-DISP
                Cobol.move(BigDecimal.valueOf(f3_WS_CICS_RESP2), f10_WS_CICS_RESP2_DISP, CS);
                // PERFORM RESTORE-TERM-DEF
                perform(36, 38);
                // PERFORM ABEND-THIS-TASK
                perform(42, 44);
            }
            // GO TO SM999
            if (true) return GOTO | 32;
        }
        // IF SEND-DATAONLY
        if (isSendDataonly()) {
            // EXEC CICS SEND MAP('BNK1DC') MAPSET('BNK1DCM') FROM(BNK1DCO) DATAONLY CURSOR RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
            java.util.Map<String, String> values54 = new java.util.LinkedHashMap<>();
            CicsTask.MapSubfields sub55 = new CicsTask.MapSubfields();
            values54.put("COMPANY", Cobol.text(f133_COMPANYO, CS));
            DetCics.subfields(sub55, "COMPANY", f23_COMPANYL, f26_COMPANYA, f128_COMPANYC, f130_COMPANYH, CS);
            values54.put("CUSTNO", Cobol.text(f140_CUSTNOO, CS));
            DetCics.subfields(sub55, "CUSTNO", f29_CUSTNOL, f32_CUSTNOA, f135_CUSTNOC, f137_CUSTNOH, CS);
            values54.put("SORTC", Cobol.text(f147_SORTCO, CS));
            DetCics.subfields(sub55, "SORTC", f35_SORTCL, f38_SORTCA, f142_SORTCC, f144_SORTCH, CS);
            values54.put("CUSTNO2", Cobol.text(f154_CUSTNO2O, CS));
            DetCics.subfields(sub55, "CUSTNO2", f41_CUSTNO2L, f44_CUSTNO2A, f149_CUSTNO2C, f151_CUSTNO2H, CS);
            values54.put("CUSTNAM", Cobol.text(f161_CUSTNAMO, CS));
            DetCics.subfields(sub55, "CUSTNAM", f47_CUSTNAML, f50_CUSTNAMA, f156_CUSTNAMC, f158_CUSTNAMH, CS);
            values54.put("CUSTAD1", Cobol.text(f168_CUSTAD1O, CS));
            DetCics.subfields(sub55, "CUSTAD1", f53_CUSTAD1L, f56_CUSTAD1A, f163_CUSTAD1C, f165_CUSTAD1H, CS);
            values54.put("CUSTAD2", Cobol.text(f175_CUSTAD2O, CS));
            DetCics.subfields(sub55, "CUSTAD2", f59_CUSTAD2L, f62_CUSTAD2A, f170_CUSTAD2C, f172_CUSTAD2H, CS);
            values54.put("CUSTAD3", Cobol.text(f182_CUSTAD3O, CS));
            DetCics.subfields(sub55, "CUSTAD3", f65_CUSTAD3L, f68_CUSTAD3A, f177_CUSTAD3C, f179_CUSTAD3H, CS);
            values54.put("DOBDD", Cobol.text(f189_DOBDDO, CS));
            DetCics.subfields(sub55, "DOBDD", f71_DOBDDL, f74_DOBDDA, f184_DOBDDC, f186_DOBDDH, CS);
            values54.put("DOBMM", Cobol.text(f196_DOBMMO, CS));
            DetCics.subfields(sub55, "DOBMM", f77_DOBMML, f80_DOBMMA, f191_DOBMMC, f193_DOBMMH, CS);
            values54.put("DOBYY", Cobol.text(f203_DOBYYO, CS));
            DetCics.subfields(sub55, "DOBYY", f83_DOBYYL, f86_DOBYYA, f198_DOBYYC, f200_DOBYYH, CS);
            values54.put("CREDSC", Cobol.text(f210_CREDSCO, CS));
            DetCics.subfields(sub55, "CREDSC", f89_CREDSCL, f92_CREDSCA, f205_CREDSCC, f207_CREDSCH, CS);
            values54.put("SCRDTDD", Cobol.text(f217_SCRDTDDO, CS));
            DetCics.subfields(sub55, "SCRDTDD", f95_SCRDTDDL, f98_SCRDTDDA, f212_SCRDTDDC, f214_SCRDTDDH, CS);
            values54.put("SCRDTMM", Cobol.text(f224_SCRDTMMO, CS));
            DetCics.subfields(sub55, "SCRDTMM", f101_SCRDTMML, f104_SCRDTMMA, f219_SCRDTMMC, f221_SCRDTMMH, CS);
            values54.put("SCRDTYY", Cobol.text(f231_SCRDTYYO, CS));
            DetCics.subfields(sub55, "SCRDTYY", f107_SCRDTYYL, f110_SCRDTYYA, f226_SCRDTYYC, f228_SCRDTYYH, CS);
            values54.put("MESSAGE", Cobol.text(f238_MESSAGEO, CS));
            DetCics.subfields(sub55, "MESSAGE", f113_MESSAGEL, f116_MESSAGEA, f233_MESSAGEC, f235_MESSAGEH, CS);
            values54.put("DUMMY", Cobol.text(f245_DUMMYO, CS));
            DetCics.subfields(sub55, "DUMMY", f119_DUMMYL, f122_DUMMYA, f240_DUMMYC, f242_DUMMYH, CS);
            Bnk1dcScreen screen56 = Bnk1dcScreen.fromValues(values54);
            int[] planned57 = task.planned("SEND-MAP", "BNK1DC");
            if (planned57[0] == 0) task.sendMap("BNK1DC", "BNK1DCM", screen56, sub55, "CURSOR", "DATAONLY");
            Cobol.store(f537_EIBRESP, BigDecimal.valueOf(planned57[0]), false, CS);
            Cobol.store(f538_EIBRESP2, BigDecimal.valueOf(planned57[1]), false, CS);
            f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(planned57[0]), 8, true, false, CS);
            f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(planned57[1]), 8, true, false, CS);
            // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
            if (!(f2_WS_CICS_RESP == 0L)) {
                // INITIALIZE ABNDINFO-REC
                Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 12, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 20, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 24, 10, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 34, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 42, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 46, 8, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 81, 600, false), CS);
                // MOVE EIBRESP TO ABND-RESPCODE
                Cobol.move(f537_EIBRESP, f491_ABND_RESPCODE, CS);
                // MOVE EIBRESP2 TO ABND-RESP2CODE
                Cobol.move(f538_EIBRESP2, f492_ABND_RESP2CODE, CS);
                // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
                DetCics.putText(f485_ABND_APPLID, task.assignApplid(), CS);
                // MOVE EIBTASKN TO ABND-TASKNO-KEY
                Cobol.move(f512_EIBTASKN, f484_ABND_TASKNO_KEY, CS);
                // MOVE EIBTRNID TO ABND-TRANID
                Cobol.move(f511_EIBTRNID, f486_ABND_TRANID, CS);
                // PERFORM POPULATE-TIME-DATE
                perform(45, 47);
                // MOVE WS-ORIG-DATE TO ABND-DATE
                Cobol.move(f461_WS_ORIG_DATE, f487_ABND_DATE, CS);
                // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
                Cobol.string(f488_ABND_TIME, null, CS, Cobol.StringPart.size(f477_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f478_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f478_WS_TIME_NOW_GRP_MM));
                // MOVE WS-U-TIME TO ABND-UTIME-KEY
                Cobol.move(f460_WS_U_TIME, f483_ABND_UTIME_KEY, CS);
                // MOVE 'HBNK' TO ABND-CODE
                Cobol.move("HBNK", f489_ABND_CODE, CS);
                // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
                DetCics.putText(f490_ABND_PROGRAM, "BNK1DCS ", CS);
                // MOVE ZEROS TO ABND-SQLCODE
                Cobol.moveFigurative(Figurative.ZEROS, f493_ABND_SQLCODE, CS);
                // STRING 'SM010 - SEND MAP DATAONLY FAIL ' DELIMITED BY SIZE, 'EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY SIZE
                Cobol.string(f494_ABND_FREEFORM, null, CS, Cobol.StringPart.size("SM010 - SEND MAP DATAONLY FAIL ", CS), Cobol.StringPart.size("EIBRESP=", CS), Cobol.StringPart.size(f491_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f492_ABND_RESP2CODE));
                // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
                Storage cw60 = Cobol.commarea(f481_ABNDINFO_REC, 681);
                AbndprocDfhcommarea ca59 = out_AbndprocDfhcommarea(Cobol.commarea(f481_ABNDINFO_REC, 681), 0);
                String lr58 = task.link(f480_WS_ABEND_PGM.strip(), ca59, 681, cw60.bytes);
                if ("NORMAL".equals(lr58)) {
                    if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca59, cw60, 0); }
                    Cobol.commareaBack(cw60, f481_ABNDINFO_REC);
                }
                String exit61 = task.abendExit();
                if (exit61 != null) return GOTO | paragraph(exit61);
                if (task.ended()) throw abended();
                Cobol.store(f537_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr58)), false, CS);
                Cobol.store(f538_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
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
                // MOVE 'BNK1DCS - SM010 - SEND MAP DATAONLY FAIL ' TO WS-CICS-FAIL-MSG
                f6_WS_CICS_FAIL_MSG = "BNK1DCS - SM010 - SEND MAP DATAONLY FAIL                              ";
                // MOVE WS-CICS-RESP TO WS-CICS-RESP-DISP
                Cobol.move(BigDecimal.valueOf(f2_WS_CICS_RESP), f8_WS_CICS_RESP_DISP, CS);
                // MOVE WS-CICS-RESP2 TO WS-CICS-RESP2-DISP
                Cobol.move(BigDecimal.valueOf(f3_WS_CICS_RESP2), f10_WS_CICS_RESP2_DISP, CS);
                // PERFORM RESTORE-TERM-DEF
                perform(36, 38);
                // PERFORM ABEND-THIS-TASK
                perform(42, 44);
            }
            // GO TO SM999
            if (true) return GOTO | 32;
        }
        // IF SEND-DATAONLY-ALARM
        if (isSendDataonlyAlarm()) {
            // EXEC CICS SEND MAP('BNK1DC') MAPSET('BNK1DCM') FROM(BNK1DCO) DATAONLY CURSOR ALARM RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
            java.util.Map<String, String> values62 = new java.util.LinkedHashMap<>();
            CicsTask.MapSubfields sub63 = new CicsTask.MapSubfields();
            values62.put("COMPANY", Cobol.text(f133_COMPANYO, CS));
            DetCics.subfields(sub63, "COMPANY", f23_COMPANYL, f26_COMPANYA, f128_COMPANYC, f130_COMPANYH, CS);
            values62.put("CUSTNO", Cobol.text(f140_CUSTNOO, CS));
            DetCics.subfields(sub63, "CUSTNO", f29_CUSTNOL, f32_CUSTNOA, f135_CUSTNOC, f137_CUSTNOH, CS);
            values62.put("SORTC", Cobol.text(f147_SORTCO, CS));
            DetCics.subfields(sub63, "SORTC", f35_SORTCL, f38_SORTCA, f142_SORTCC, f144_SORTCH, CS);
            values62.put("CUSTNO2", Cobol.text(f154_CUSTNO2O, CS));
            DetCics.subfields(sub63, "CUSTNO2", f41_CUSTNO2L, f44_CUSTNO2A, f149_CUSTNO2C, f151_CUSTNO2H, CS);
            values62.put("CUSTNAM", Cobol.text(f161_CUSTNAMO, CS));
            DetCics.subfields(sub63, "CUSTNAM", f47_CUSTNAML, f50_CUSTNAMA, f156_CUSTNAMC, f158_CUSTNAMH, CS);
            values62.put("CUSTAD1", Cobol.text(f168_CUSTAD1O, CS));
            DetCics.subfields(sub63, "CUSTAD1", f53_CUSTAD1L, f56_CUSTAD1A, f163_CUSTAD1C, f165_CUSTAD1H, CS);
            values62.put("CUSTAD2", Cobol.text(f175_CUSTAD2O, CS));
            DetCics.subfields(sub63, "CUSTAD2", f59_CUSTAD2L, f62_CUSTAD2A, f170_CUSTAD2C, f172_CUSTAD2H, CS);
            values62.put("CUSTAD3", Cobol.text(f182_CUSTAD3O, CS));
            DetCics.subfields(sub63, "CUSTAD3", f65_CUSTAD3L, f68_CUSTAD3A, f177_CUSTAD3C, f179_CUSTAD3H, CS);
            values62.put("DOBDD", Cobol.text(f189_DOBDDO, CS));
            DetCics.subfields(sub63, "DOBDD", f71_DOBDDL, f74_DOBDDA, f184_DOBDDC, f186_DOBDDH, CS);
            values62.put("DOBMM", Cobol.text(f196_DOBMMO, CS));
            DetCics.subfields(sub63, "DOBMM", f77_DOBMML, f80_DOBMMA, f191_DOBMMC, f193_DOBMMH, CS);
            values62.put("DOBYY", Cobol.text(f203_DOBYYO, CS));
            DetCics.subfields(sub63, "DOBYY", f83_DOBYYL, f86_DOBYYA, f198_DOBYYC, f200_DOBYYH, CS);
            values62.put("CREDSC", Cobol.text(f210_CREDSCO, CS));
            DetCics.subfields(sub63, "CREDSC", f89_CREDSCL, f92_CREDSCA, f205_CREDSCC, f207_CREDSCH, CS);
            values62.put("SCRDTDD", Cobol.text(f217_SCRDTDDO, CS));
            DetCics.subfields(sub63, "SCRDTDD", f95_SCRDTDDL, f98_SCRDTDDA, f212_SCRDTDDC, f214_SCRDTDDH, CS);
            values62.put("SCRDTMM", Cobol.text(f224_SCRDTMMO, CS));
            DetCics.subfields(sub63, "SCRDTMM", f101_SCRDTMML, f104_SCRDTMMA, f219_SCRDTMMC, f221_SCRDTMMH, CS);
            values62.put("SCRDTYY", Cobol.text(f231_SCRDTYYO, CS));
            DetCics.subfields(sub63, "SCRDTYY", f107_SCRDTYYL, f110_SCRDTYYA, f226_SCRDTYYC, f228_SCRDTYYH, CS);
            values62.put("MESSAGE", Cobol.text(f238_MESSAGEO, CS));
            DetCics.subfields(sub63, "MESSAGE", f113_MESSAGEL, f116_MESSAGEA, f233_MESSAGEC, f235_MESSAGEH, CS);
            values62.put("DUMMY", Cobol.text(f245_DUMMYO, CS));
            DetCics.subfields(sub63, "DUMMY", f119_DUMMYL, f122_DUMMYA, f240_DUMMYC, f242_DUMMYH, CS);
            Bnk1dcScreen screen64 = Bnk1dcScreen.fromValues(values62);
            int[] planned65 = task.planned("SEND-MAP", "BNK1DC");
            if (planned65[0] == 0) task.sendMap("BNK1DC", "BNK1DCM", screen64, sub63, "ALARM", "CURSOR", "DATAONLY");
            Cobol.store(f537_EIBRESP, BigDecimal.valueOf(planned65[0]), false, CS);
            Cobol.store(f538_EIBRESP2, BigDecimal.valueOf(planned65[1]), false, CS);
            f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(planned65[0]), 8, true, false, CS);
            f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(planned65[1]), 8, true, false, CS);
            // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
            if (!(f2_WS_CICS_RESP == 0L)) {
                // INITIALIZE ABNDINFO-REC
                Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 12, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 20, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 24, 10, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 34, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 42, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 46, 8, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 81, 600, false), CS);
                // MOVE EIBRESP TO ABND-RESPCODE
                Cobol.move(f537_EIBRESP, f491_ABND_RESPCODE, CS);
                // MOVE EIBRESP2 TO ABND-RESP2CODE
                Cobol.move(f538_EIBRESP2, f492_ABND_RESP2CODE, CS);
                // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
                DetCics.putText(f485_ABND_APPLID, task.assignApplid(), CS);
                // MOVE EIBTASKN TO ABND-TASKNO-KEY
                Cobol.move(f512_EIBTASKN, f484_ABND_TASKNO_KEY, CS);
                // MOVE EIBTRNID TO ABND-TRANID
                Cobol.move(f511_EIBTRNID, f486_ABND_TRANID, CS);
                // PERFORM POPULATE-TIME-DATE
                perform(45, 47);
                // MOVE WS-ORIG-DATE TO ABND-DATE
                Cobol.move(f461_WS_ORIG_DATE, f487_ABND_DATE, CS);
                // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
                Cobol.string(f488_ABND_TIME, null, CS, Cobol.StringPart.size(f477_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f478_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f478_WS_TIME_NOW_GRP_MM));
                // MOVE WS-U-TIME TO ABND-UTIME-KEY
                Cobol.move(f460_WS_U_TIME, f483_ABND_UTIME_KEY, CS);
                // MOVE 'HBNK' TO ABND-CODE
                Cobol.move("HBNK", f489_ABND_CODE, CS);
                // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
                DetCics.putText(f490_ABND_PROGRAM, "BNK1DCS ", CS);
                // MOVE ZEROS TO ABND-SQLCODE
                Cobol.moveFigurative(Figurative.ZEROS, f493_ABND_SQLCODE, CS);
                // STRING 'SM010 - SEND MAP DATAONLY ALARM FAIL ' DELIMITED BY SIZE, 'EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED B
                Cobol.string(f494_ABND_FREEFORM, null, CS, Cobol.StringPart.size("SM010 - SEND MAP DATAONLY ALARM FAIL ", CS), Cobol.StringPart.size("EIBRESP=", CS), Cobol.StringPart.size(f491_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f492_ABND_RESP2CODE));
                // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
                Storage cw68 = Cobol.commarea(f481_ABNDINFO_REC, 681);
                AbndprocDfhcommarea ca67 = out_AbndprocDfhcommarea(Cobol.commarea(f481_ABNDINFO_REC, 681), 0);
                String lr66 = task.link(f480_WS_ABEND_PGM.strip(), ca67, 681, cw68.bytes);
                if ("NORMAL".equals(lr66)) {
                    if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca67, cw68, 0); }
                    Cobol.commareaBack(cw68, f481_ABNDINFO_REC);
                }
                String exit69 = task.abendExit();
                if (exit69 != null) return GOTO | paragraph(exit69);
                if (task.ended()) throw abended();
                Cobol.store(f537_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr66)), false, CS);
                Cobol.store(f538_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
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
                // MOVE 'BNK1DCS - SM010 - SEND MAP DATAONLY ALARM FAIL ' TO WS-CICS-FAIL-MSG
                f6_WS_CICS_FAIL_MSG = "BNK1DCS - SM010 - SEND MAP DATAONLY ALARM FAIL                        ";
                // MOVE WS-CICS-RESP TO WS-CICS-RESP-DISP
                Cobol.move(BigDecimal.valueOf(f2_WS_CICS_RESP), f8_WS_CICS_RESP_DISP, CS);
                // MOVE WS-CICS-RESP2 TO WS-CICS-RESP2-DISP
                Cobol.move(BigDecimal.valueOf(f3_WS_CICS_RESP2), f10_WS_CICS_RESP2_DISP, CS);
                // PERFORM RESTORE-TERM-DEF
                perform(36, 38);
                // PERFORM ABEND-THIS-TASK
                perform(42, 44);
            }
        }
        return 32;
    }

    /** SM999. */
    private int p32() {
        // EXIT
        return 33;
    }

    /** STORE-TERM-DEF. */
    private int p33() {

        return 34;
    }

    /** STD010. */
    private int p34() {
        // EXEC CICS INQUIRE TERMINAL(EIBTRMID) UCTRANST(WS-UCTRANS) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
        int[] term70 = task.planned("INQ-TERMINAL", "-"); if (term70[0] == 0) term70 = task.inquireUctranst(Cobol.text(f513_EIBTRMID, CS).strip());
        if (term70[0] == 0) Cobol.store(f283_WS_UCTRANS, BigDecimal.valueOf(term70[2]), false, CS);
        Cobol.store(f537_EIBRESP, BigDecimal.valueOf(term70[0]), false, CS);
        Cobol.store(f538_EIBRESP2, BigDecimal.valueOf(term70[1]), false, CS);
        f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(term70[0]), 8, true, false, CS);
        f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(term70[1]), 8, true, false, CS);
        // MOVE WS-UCTRANS TO STORED-UCTRANS
        Cobol.move(f283_WS_UCTRANS, f284_STORED_UCTRANS, CS);
        // IF WS-UCTRANS = DFHVALUE(UCTRAN) OR WS-UCTRANS = DFHVALUE(TRANIDONLY)
        if ((Cobol.num(f283_WS_UCTRANS, CS).compareTo(D450) == 0 || Cobol.num(f283_WS_UCTRANS, CS).compareTo(D452) == 0)) {
            // MOVE DFHVALUE(NOUCTRAN) TO WS-UCTRANS
            Cobol.move(D451, f283_WS_UCTRANS, CS);
            // EXEC CICS SET TERMINAL(EIBTRMID) UCTRANST(WS-UCTRANS) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
            int[] term71 = task.planned("SET-TERMINAL", "-"); if (term71[0] == 0) term71 = task.setUctranst(Cobol.text(f513_EIBTRMID, CS).strip(), Cobol.num(f283_WS_UCTRANS, CS).intValue());
            Cobol.store(f537_EIBRESP, BigDecimal.valueOf(term71[0]), false, CS);
            Cobol.store(f538_EIBRESP2, BigDecimal.valueOf(term71[1]), false, CS);
            f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(term71[0]), 8, true, false, CS);
            f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(term71[1]), 8, true, false, CS);
            // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
            if (!(f2_WS_CICS_RESP == 0L)) {
                // INITIALIZE ABNDINFO-REC
                Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 12, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 20, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 24, 10, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 34, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 42, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 46, 8, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 81, 600, false), CS);
                // MOVE EIBRESP TO ABND-RESPCODE
                Cobol.move(f537_EIBRESP, f491_ABND_RESPCODE, CS);
                // MOVE EIBRESP2 TO ABND-RESP2CODE
                Cobol.move(f538_EIBRESP2, f492_ABND_RESP2CODE, CS);
                // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
                DetCics.putText(f485_ABND_APPLID, task.assignApplid(), CS);
                // MOVE EIBTASKN TO ABND-TASKNO-KEY
                Cobol.move(f512_EIBTASKN, f484_ABND_TASKNO_KEY, CS);
                // MOVE EIBTRNID TO ABND-TRANID
                Cobol.move(f511_EIBTRNID, f486_ABND_TRANID, CS);
                // PERFORM POPULATE-TIME-DATE
                perform(45, 47);
                // MOVE WS-ORIG-DATE TO ABND-DATE
                Cobol.move(f461_WS_ORIG_DATE, f487_ABND_DATE, CS);
                // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
                Cobol.string(f488_ABND_TIME, null, CS, Cobol.StringPart.size(f477_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f478_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f478_WS_TIME_NOW_GRP_MM));
                // MOVE WS-U-TIME TO ABND-UTIME-KEY
                Cobol.move(f460_WS_U_TIME, f483_ABND_UTIME_KEY, CS);
                // MOVE 'HBNK' TO ABND-CODE
                Cobol.move("HBNK", f489_ABND_CODE, CS);
                // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
                DetCics.putText(f490_ABND_PROGRAM, "BNK1DCS ", CS);
                // MOVE ZEROS TO ABND-SQLCODE
                Cobol.moveFigurative(Figurative.ZEROS, f493_ABND_SQLCODE, CS);
                // STRING 'STD010 - SET TERMINAL UC FAIL ' DELIMITED BY SIZE, 'EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY SIZE,
                Cobol.string(f494_ABND_FREEFORM, null, CS, Cobol.StringPart.size("STD010 - SET TERMINAL UC FAIL ", CS), Cobol.StringPart.size("EIBRESP=", CS), Cobol.StringPart.size(f491_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f492_ABND_RESP2CODE));
                // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
                Storage cw74 = Cobol.commarea(f481_ABNDINFO_REC, 681);
                AbndprocDfhcommarea ca73 = out_AbndprocDfhcommarea(Cobol.commarea(f481_ABNDINFO_REC, 681), 0);
                String lr72 = task.link(f480_WS_ABEND_PGM.strip(), ca73, 681, cw74.bytes);
                if ("NORMAL".equals(lr72)) {
                    if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca73, cw74, 0); }
                    Cobol.commareaBack(cw74, f481_ABNDINFO_REC);
                }
                String exit75 = task.abendExit();
                if (exit75 != null) return GOTO | paragraph(exit75);
                if (task.ended()) throw abended();
                Cobol.store(f537_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr72)), false, CS);
                Cobol.store(f538_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
                if (DetCics.resp(lr72) != 0) {
                    int to = condition(DetCics.condition(DetCics.resp(lr72)));
                    if (to >= 0) return GOTO | to;
                }
                // INITIALIZE WS-FAIL-INFO
                pack_f4_WS_FAIL_INFO();
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 9, 70, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 85, 10, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 102, 10, 0, false, false, false), CS);
                unpack_f4_WS_FAIL_INFO();
                // MOVE 'BNK1DCS - STD010 - SET TERMINAL UC FAIL ' TO WS-CICS-FAIL-MSG
                f6_WS_CICS_FAIL_MSG = "BNK1DCS - STD010 - SET TERMINAL UC FAIL                               ";
                // MOVE WS-CICS-RESP TO WS-CICS-RESP-DISP
                Cobol.move(BigDecimal.valueOf(f2_WS_CICS_RESP), f8_WS_CICS_RESP_DISP, CS);
                // MOVE WS-CICS-RESP2 TO WS-CICS-RESP2-DISP
                Cobol.move(BigDecimal.valueOf(f3_WS_CICS_RESP2), f10_WS_CICS_RESP2_DISP, CS);
                // PERFORM RESTORE-TERM-DEF
                perform(36, 38);
                // PERFORM ABEND-THIS-TASK
                perform(42, 44);
            }
        }
        return 35;
    }

    /** STD999. */
    private int p35() {
        // EXIT
        return 36;
    }

    /** RESTORE-TERM-DEF. */
    private int p36() {

        return 37;
    }

    /** RTD010. */
    private int p37() {
        // MOVE DFHCOMMAREA TO WS-COMM-AREA
        pack_f376_WS_COMM_AREA();
        Cobol.move(f495_DFHCOMMAREA, f376_WS_COMM_AREA, CS);
        unpack_f376_WS_COMM_AREA();
        // MOVE WS-COMM-TERM TO WS-UCTRANS
        Cobol.move(f377_WS_COMM_TERM, f283_WS_UCTRANS, CS);
        // EXEC CICS SET TERMINAL(EIBTRMID) UCTRANST(WS-UCTRANS) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
        int[] term76 = task.planned("SET-TERMINAL", "-"); if (term76[0] == 0) term76 = task.setUctranst(Cobol.text(f513_EIBTRMID, CS).strip(), Cobol.num(f283_WS_UCTRANS, CS).intValue());
        Cobol.store(f537_EIBRESP, BigDecimal.valueOf(term76[0]), false, CS);
        Cobol.store(f538_EIBRESP2, BigDecimal.valueOf(term76[1]), false, CS);
        f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(term76[0]), 8, true, false, CS);
        f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(term76[1]), 8, true, false, CS);
        // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
        if (!(f2_WS_CICS_RESP == 0L)) {
            // INITIALIZE ABNDINFO-REC
            Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 12, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 20, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 24, 10, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 34, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 42, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 46, 8, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 81, 600, false), CS);
            // MOVE EIBRESP TO ABND-RESPCODE
            Cobol.move(f537_EIBRESP, f491_ABND_RESPCODE, CS);
            // MOVE EIBRESP2 TO ABND-RESP2CODE
            Cobol.move(f538_EIBRESP2, f492_ABND_RESP2CODE, CS);
            // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
            DetCics.putText(f485_ABND_APPLID, task.assignApplid(), CS);
            // MOVE EIBTASKN TO ABND-TASKNO-KEY
            Cobol.move(f512_EIBTASKN, f484_ABND_TASKNO_KEY, CS);
            // MOVE EIBTRNID TO ABND-TRANID
            Cobol.move(f511_EIBTRNID, f486_ABND_TRANID, CS);
            // PERFORM POPULATE-TIME-DATE
            perform(45, 47);
            // MOVE WS-ORIG-DATE TO ABND-DATE
            Cobol.move(f461_WS_ORIG_DATE, f487_ABND_DATE, CS);
            // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
            Cobol.string(f488_ABND_TIME, null, CS, Cobol.StringPart.size(f477_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f478_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f478_WS_TIME_NOW_GRP_MM));
            // MOVE WS-U-TIME TO ABND-UTIME-KEY
            Cobol.move(f460_WS_U_TIME, f483_ABND_UTIME_KEY, CS);
            // MOVE 'HBNK' TO ABND-CODE
            Cobol.move("HBNK", f489_ABND_CODE, CS);
            // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
            DetCics.putText(f490_ABND_PROGRAM, "BNK1DCS ", CS);
            // MOVE ZEROS TO ABND-SQLCODE
            Cobol.moveFigurative(Figurative.ZEROS, f493_ABND_SQLCODE, CS);
            // STRING 'RTD010 - SET TERMINAL UC FAIL' DELIMITED BY SIZE, 'EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY SIZE, 
            Cobol.string(f494_ABND_FREEFORM, null, CS, Cobol.StringPart.size("RTD010 - SET TERMINAL UC FAIL", CS), Cobol.StringPart.size("EIBRESP=", CS), Cobol.StringPart.size(f491_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f492_ABND_RESP2CODE));
            // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
            Storage cw79 = Cobol.commarea(f481_ABNDINFO_REC, 681);
            AbndprocDfhcommarea ca78 = out_AbndprocDfhcommarea(Cobol.commarea(f481_ABNDINFO_REC, 681), 0);
            String lr77 = task.link(f480_WS_ABEND_PGM.strip(), ca78, 681, cw79.bytes);
            if ("NORMAL".equals(lr77)) {
                if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca78, cw79, 0); }
                Cobol.commareaBack(cw79, f481_ABNDINFO_REC);
            }
            String exit80 = task.abendExit();
            if (exit80 != null) return GOTO | paragraph(exit80);
            if (task.ended()) throw abended();
            Cobol.store(f537_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr77)), false, CS);
            Cobol.store(f538_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
            if (DetCics.resp(lr77) != 0) {
                int to = condition(DetCics.condition(DetCics.resp(lr77)));
                if (to >= 0) return GOTO | to;
            }
            // INITIALIZE WS-FAIL-INFO
            pack_f4_WS_FAIL_INFO();
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 9, 70, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 85, 10, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 102, 10, 0, false, false, false), CS);
            unpack_f4_WS_FAIL_INFO();
            // MOVE 'BNK1DCS - RTD010 - SET TERMINAL UC FAIL ' TO WS-CICS-FAIL-MSG
            f6_WS_CICS_FAIL_MSG = "BNK1DCS - RTD010 - SET TERMINAL UC FAIL                               ";
            // MOVE WS-CICS-RESP TO WS-CICS-RESP-DISP
            Cobol.move(BigDecimal.valueOf(f2_WS_CICS_RESP), f8_WS_CICS_RESP_DISP, CS);
            // MOVE WS-CICS-RESP2 TO WS-CICS-RESP2-DISP
            Cobol.move(BigDecimal.valueOf(f3_WS_CICS_RESP2), f10_WS_CICS_RESP2_DISP, CS);
            // PERFORM ABEND-THIS-TASK
            perform(42, 44);
        }
        return 38;
    }

    /** RTD999. */
    private int p38() {
        // EXIT
        return 39;
    }

    /** SEND-TERMINATION-MSG. */
    private int p39() {

        return 40;
    }

    /** STM010. */
    private int p40() {
        // EXEC CICS SEND TEXT FROM(END-OF-SESSION-MESSAGE) ERASE FREEKB RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
        String text81 = Cobol.text(f18_END_OF_SESSION_MESSAGE, CS);
        int[] planned82 = task.planned("SEND-TEXT", "-");
        if (planned82[0] == 0) task.sendText(text81.substring(0, Math.min(text81.length(), 13)), 13, "ERASE", "FREEKB");
        Cobol.store(f537_EIBRESP, BigDecimal.valueOf(planned82[0]), false, CS);
        Cobol.store(f538_EIBRESP2, BigDecimal.valueOf(planned82[1]), false, CS);
        f2_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(planned82[0]), 8, true, false, CS);
        f3_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(planned82[1]), 8, true, false, CS);
        // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
        if (!(f2_WS_CICS_RESP == 0L)) {
            // INITIALIZE ABNDINFO-REC
            Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 12, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 20, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 24, 10, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 34, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 42, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 46, 8, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f481_ABNDINFO_REC.storage(), f481_ABNDINFO_REC.offset() + 81, 600, false), CS);
            // MOVE EIBRESP TO ABND-RESPCODE
            Cobol.move(f537_EIBRESP, f491_ABND_RESPCODE, CS);
            // MOVE EIBRESP2 TO ABND-RESP2CODE
            Cobol.move(f538_EIBRESP2, f492_ABND_RESP2CODE, CS);
            // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
            DetCics.putText(f485_ABND_APPLID, task.assignApplid(), CS);
            // MOVE EIBTASKN TO ABND-TASKNO-KEY
            Cobol.move(f512_EIBTASKN, f484_ABND_TASKNO_KEY, CS);
            // MOVE EIBTRNID TO ABND-TRANID
            Cobol.move(f511_EIBTRNID, f486_ABND_TRANID, CS);
            // PERFORM POPULATE-TIME-DATE
            perform(45, 47);
            // MOVE WS-ORIG-DATE TO ABND-DATE
            Cobol.move(f461_WS_ORIG_DATE, f487_ABND_DATE, CS);
            // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
            Cobol.string(f488_ABND_TIME, null, CS, Cobol.StringPart.size(f477_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f478_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f478_WS_TIME_NOW_GRP_MM));
            // MOVE WS-U-TIME TO ABND-UTIME-KEY
            Cobol.move(f460_WS_U_TIME, f483_ABND_UTIME_KEY, CS);
            // MOVE 'HBNK' TO ABND-CODE
            Cobol.move("HBNK", f489_ABND_CODE, CS);
            // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
            DetCics.putText(f490_ABND_PROGRAM, "BNK1DCS ", CS);
            // MOVE ZEROS TO ABND-SQLCODE
            Cobol.moveFigurative(Figurative.ZEROS, f493_ABND_SQLCODE, CS);
            // STRING 'STM010 - SEND TEXT FAIL' DELIMITED BY SIZE, 'EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY SIZE, ABND-R
            Cobol.string(f494_ABND_FREEFORM, null, CS, Cobol.StringPart.size("STM010 - SEND TEXT FAIL", CS), Cobol.StringPart.size("EIBRESP=", CS), Cobol.StringPart.size(f491_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f492_ABND_RESP2CODE));
            // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
            Storage cw85 = Cobol.commarea(f481_ABNDINFO_REC, 681);
            AbndprocDfhcommarea ca84 = out_AbndprocDfhcommarea(Cobol.commarea(f481_ABNDINFO_REC, 681), 0);
            String lr83 = task.link(f480_WS_ABEND_PGM.strip(), ca84, 681, cw85.bytes);
            if ("NORMAL".equals(lr83)) {
                if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca84, cw85, 0); }
                Cobol.commareaBack(cw85, f481_ABNDINFO_REC);
            }
            String exit86 = task.abendExit();
            if (exit86 != null) return GOTO | paragraph(exit86);
            if (task.ended()) throw abended();
            Cobol.store(f537_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr83)), false, CS);
            Cobol.store(f538_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
            if (DetCics.resp(lr83) != 0) {
                int to = condition(DetCics.condition(DetCics.resp(lr83)));
                if (to >= 0) return GOTO | to;
            }
            // INITIALIZE WS-FAIL-INFO
            pack_f4_WS_FAIL_INFO();
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 9, 70, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 85, 10, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f4_WS_FAIL_INFO.storage(), f4_WS_FAIL_INFO.offset() + 102, 10, 0, false, false, false), CS);
            unpack_f4_WS_FAIL_INFO();
            // MOVE 'BNK1DCS - STM010 - SEND TEXT FAIL' TO WS-CICS-FAIL-MSG
            f6_WS_CICS_FAIL_MSG = "BNK1DCS - STM010 - SEND TEXT FAIL                                     ";
            // MOVE WS-CICS-RESP TO WS-CICS-RESP-DISP
            Cobol.move(BigDecimal.valueOf(f2_WS_CICS_RESP), f8_WS_CICS_RESP_DISP, CS);
            // MOVE WS-CICS-RESP2 TO WS-CICS-RESP2-DISP
            Cobol.move(BigDecimal.valueOf(f3_WS_CICS_RESP2), f10_WS_CICS_RESP2_DISP, CS);
            // PERFORM RESTORE-TERM-DEF
            perform(36, 38);
            // PERFORM ABEND-THIS-TASK
            perform(42, 44);
        }
        return 41;
    }

    /** STM999. */
    private int p41() {
        // EXIT
        return 42;
    }

    /** ABEND-THIS-TASK. */
    private int p42() {

        return 43;
    }

    /** ATT010. */
    private int p43() {
        // DISPLAY WS-FAIL-INFO
        pack_f4_WS_FAIL_INFO();
        Sysout.display(Cobol.displayText(f4_WS_FAIL_INFO, CS));
        unpack_f4_WS_FAIL_INFO();
        // EXEC CICS ABEND ABCODE('HBNK') NODUMP CANCEL END-EXEC
        String exit87 = task.abendCancel("HBNK".strip());
        if (exit87 == null) throw abended();
        if (true) return GOTO | paragraph(exit87);
        return 44;
    }

    /** ATT999. */
    private int p44() {
        // EXIT
        return 45;
    }

    /** POPULATE-TIME-DATE. */
    private int p45() {

        return 46;
    }

    /** PTD10. */
    private int p46() {
        // EXEC CICS ASKTIME ABSTIME(WS-U-TIME) END-EXEC
        Cobol.store(f460_WS_U_TIME, BigDecimal.valueOf(task.asktime()), false, CS);
        // EXEC CICS FORMATTIME ABSTIME(WS-U-TIME) DDMMYYYY(WS-ORIG-DATE) TIME(WS-TIME-NOW) DATESEP END-EXEC
        Cobol.move(CicsTask.formatDate(Cobol.num(f460_WS_U_TIME, CS).longValue(), "DDMMYYYY", "/"), f461_WS_ORIG_DATE, CS);
        Cobol.move(CicsTask.formatTime(Cobol.num(f460_WS_U_TIME, CS).longValue(), ""), f475_WS_TIME_NOW, CS);
        return 47;
    }

    /** PTD999. */
    private int p47() {
        // EXIT
        return 48;
    }

    /** PROT-CUST-DATA. */
    private int p48() {

        return 49;
    }

    /** PCD010. */
    private int p49() {
        // MOVE COMM-SCODE OF UPDCUST-COMMAREA TO SORTCO
        Cobol.move(f359_COMM_SCODE, f147_SORTCO, CS);
        // MOVE COMM-CUSTNO OF UPDCUST-COMMAREA TO CUSTNO2O
        Cobol.move(f360_COMM_CUSTNO, f154_CUSTNO2O, CS);
        // MOVE COMM-NAME OF UPDCUST-COMMAREA TO CUSTNAMO
        Cobol.move(f361_COMM_NAME, f161_CUSTNAMO, CS);
        // MOVE COMM-ADDR OF UPDCUST-COMMAREA TO COMM-ADDR-SPLIT
        pack_f289_COMM_ADDR_SPLIT();
        Cobol.move(f362_COMM_ADDR, f289_COMM_ADDR_SPLIT, CS);
        unpack_f289_COMM_ADDR_SPLIT();
        // MOVE COMM-ADDR-SPLIT1 TO CUSTAD1O
        Cobol.move(f290_COMM_ADDR_SPLIT1, f168_CUSTAD1O, CS);
        // MOVE COMM-ADDR-SPLIT2 TO CUSTAD2O
        Cobol.move(f291_COMM_ADDR_SPLIT2, f175_CUSTAD2O, CS);
        // MOVE COMM-ADDR-SPLIT3 TO CUSTAD3O
        Cobol.move(f292_COMM_ADDR_SPLIT3, f182_CUSTAD3O, CS);
        // MOVE COMM-DOB OF UPDCUST-COMMAREA TO COMM-DOB-SPLIT
        Cobol.move(f363_COMM_DOB, f285_COMM_DOB_SPLIT, CS);
        // MOVE COMM-DOB-SPLIT-DD TO DOBDDO
        Cobol.move(f286_COMM_DOB_SPLIT_DD, f189_DOBDDO, CS);
        // MOVE COMM-DOB-SPLIT-MM TO DOBMMO
        Cobol.move(f287_COMM_DOB_SPLIT_MM, f196_DOBMMO, CS);
        // MOVE COMM-DOB-SPLIT-YYYY TO DOBYYO
        Cobol.move(f288_COMM_DOB_SPLIT_YYYY, f203_DOBYYO, CS);
        // MOVE 'CUST' TO COMM-EYE OF DFHCOMMAREA
        Cobol.move("CUST", f497_COMM_EYE, CS);
        // MOVE SORTCO TO COMM-SCODE OF DFHCOMMAREA
        Cobol.move(f147_SORTCO, f498_COMM_SCODE, CS);
        // MOVE CUSTNO2O TO COMM-CUSTNO OF DFHCOMMAREA
        Cobol.move(f154_CUSTNO2O, f499_COMM_CUSTNO, CS);
        // MOVE CUSTNAMO TO COMM-NAME OF DFHCOMMAREA
        Cobol.move(f161_CUSTNAMO, f500_COMM_NAME, CS);
        // MOVE CUSTAD1O TO COMM-ADDR-UPD1
        f317_COMM_ADDR_UPD1 = Cobol.moveText(f168_CUSTAD1O, 60, CS);
        // MOVE CUSTAD2O TO COMM-ADDR-UPD2
        f318_COMM_ADDR_UPD2 = Cobol.moveText(f175_CUSTAD2O, 60, CS);
        // MOVE CUSTAD3O TO COMM-ADDR-UPD3
        f319_COMM_ADDR_UPD3 = Cobol.moveText(f182_CUSTAD3O, 40, CS);
        // MOVE COMM-ADDR-UPD-SPLIT TO COMM-ADDR OF DFHCOMMAREA
        pack_f316_COMM_ADDR_UPD_SPLIT();
        Cobol.move(f316_COMM_ADDR_UPD_SPLIT, f501_COMM_ADDR, CS);
        // MOVE DOBDDO TO COMM-DOBX-DD
        Cobol.move(f189_DOBDDO, f295_COMM_DOBX_DD, CS);
        // MOVE DOBMMO TO COMM-DOBX-MM
        Cobol.move(f196_DOBMMO, f296_COMM_DOBX_MM, CS);
        // MOVE DOBYYO TO COMM-DOBX-YYYY
        Cobol.move(f203_DOBYYO, f297_COMM_DOBX_YYYY, CS);
        // MOVE COMM-DOB-UPD-9 TO COMM-DOB OF DFHCOMMAREA
        Cobol.move(f298_COMM_DOB_UPD_9, f502_COMM_DOB, CS);
        // MOVE CREDSCO TO CREDIT-SCORE-X
        Cobol.move(f210_CREDSCO, f313_CREDIT_SCORE_X, CS);
        // MOVE CREDIT-SCORE-9 TO COMM-CREDIT-SCORE OF DFHCOMMAREA
        Cobol.move(f315_CREDIT_SCORE_9, f503_COMM_CREDIT_SCORE, CS);
        // MOVE SCRDTDDO TO COMM-CS-REVIEWX-DD
        Cobol.move(f217_SCRDTDDO, f304_COMM_CS_REVIEWX_DD, CS);
        // MOVE SCRDTMMO TO COMM-CS-REVIEWX-MM
        Cobol.move(f224_SCRDTMMO, f305_COMM_CS_REVIEWX_MM, CS);
        // MOVE SCRDTYYO TO COMM-CS-REVIEWX-YYYY
        Cobol.move(f231_SCRDTYYO, f306_COMM_CS_REVIEWX_YYYY, CS);
        // MOVE COMM-CS-REVIEW-UPD-9 TO COMM-CS-REVIEW-DATE OF DFHCOMMAREA
        Cobol.move(f307_COMM_CS_REVIEW_UPD_9, f504_COMM_CS_REVIEW_DATE, CS);
        // MOVE 'N' TO COMM-UPD
        Cobol.move("N", f507_COMM_UPD, CS);
        // MOVE DFHNEUTR TO CUSTNO2C
        Cobol.move(f430_DFHNEUTR, f149_CUSTNO2C, CS);
        // MOVE DFHBMPRF TO CUSTNO2A
        Cobol.move(f404_DFHBMPRF, f44_CUSTNO2A, CS);
        // MOVE DFHNEUTR TO CUSTNAMC
        Cobol.move(f430_DFHNEUTR, f156_CUSTNAMC, CS);
        // MOVE DFHBMPRF TO CUSTNAMA
        Cobol.move(f404_DFHBMPRF, f50_CUSTNAMA, CS);
        // MOVE HIGH-VALUES TO CUSTNAMH
        Cobol.moveFigurative(Figurative.HIGH_VALUES, f158_CUSTNAMH, CS);
        // MOVE -1 TO CUSTNOL
        Cobol.move(DM1, f29_CUSTNOL, CS);
        // MOVE DFHNEUTR TO CUSTAD1C
        Cobol.move(f430_DFHNEUTR, f163_CUSTAD1C, CS);
        // MOVE DFHBMPRF TO CUSTAD1A
        Cobol.move(f404_DFHBMPRF, f56_CUSTAD1A, CS);
        // MOVE HIGH-VALUES TO CUSTAD1H
        Cobol.moveFigurative(Figurative.HIGH_VALUES, f165_CUSTAD1H, CS);
        // MOVE DFHNEUTR TO CUSTAD2C
        Cobol.move(f430_DFHNEUTR, f170_CUSTAD2C, CS);
        // MOVE DFHBMPRF TO CUSTAD2A
        Cobol.move(f404_DFHBMPRF, f62_CUSTAD2A, CS);
        // MOVE HIGH-VALUES TO CUSTAD2H
        Cobol.moveFigurative(Figurative.HIGH_VALUES, f172_CUSTAD2H, CS);
        // MOVE DFHNEUTR TO CUSTAD3C
        Cobol.move(f430_DFHNEUTR, f177_CUSTAD3C, CS);
        // MOVE DFHBMPRF TO CUSTAD3A
        Cobol.move(f404_DFHBMPRF, f68_CUSTAD3A, CS);
        // MOVE HIGH-VALUES TO CUSTAD3H
        Cobol.moveFigurative(Figurative.HIGH_VALUES, f179_CUSTAD3H, CS);
        // MOVE DFHBMFSE TO CUSTNOA
        Cobol.move(f403_DFHBMFSE, f32_CUSTNOA, CS);
        // MOVE DFHGREEN TO CUSTNOC
        Cobol.move(f427_DFHGREEN, f135_CUSTNOC, CS);
        // MOVE DFHUNDLN TO CUSTNOH
        Cobol.move(f435_DFHUNDLN, f137_CUSTNOH, CS);
        // MOVE COMM-CUSTNO OF UPDCUST-COMMAREA TO CUSTNOO CUSTNO2O
        Cobol.move(f360_COMM_CUSTNO, f140_CUSTNOO, CS);
        Cobol.move(f360_COMM_CUSTNO, f154_CUSTNO2O, CS);
        return 50;
    }

    /** PCD999. */
    private int p50() {
        // EXIT
        return 51;
    }

    /** ABEND-HANDLING. */
    private int p51() {

        return 52;
    }

    /** AH010. */
    private int p52() {
        // PERFORM RESTORE-TERM-DEF
        perform(36, 38);
        // EXEC CICS HANDLE ABEND CANCEL END-EXEC
        task.handleAbendCancel();
        // PERFORM ABEND-THIS-TASK
        perform(42, 44);
        return 53;
    }

    /** AH999. */
    private int p53() {
        // EXIT
        return 54;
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
