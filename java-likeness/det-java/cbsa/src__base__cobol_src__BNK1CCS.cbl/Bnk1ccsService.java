// gitgalaxy-det-port: COBOL BNK1CCS (BNK1CCS.cbl), translated by rule, statement for statement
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
 * BNK1CCS: a deterministic port (gitgalaxy/tools/cobol_to_java/det). Storage is the program's own bytes;
 * each statement is the runtime's (cobolrt) rule for it; untranslated statements throw Hole.
 * Statements: 573, translated 573, holes 0.
 */
@Service
public class Bnk1ccsService extends DetProgram implements Bnk1ccsServicePort {

    private static final Charset CS = Cobol.recordCharset(CobolRecords.charset());
    public static final String COBOLRT_VERSION = "0.1.0";
    public static final CobolProfile PROFILE = new CobolProfile(CobolProfile.TruncMode.STD, CobolProfile.NumprocMode.NOPFD, CobolProfile.ArithMode.COMPAT, false, false, false, "IBM037", CobolProfile.ZonedataMode.PFD);
    private static final BigDecimal DM1 = new BigDecimal("-1");
    private static final BigDecimal D0 = new BigDecimal("0");
    private static final BigDecimal D1 = new BigDecimal("1");
    private static final BigDecimal D4 = new BigDecimal("4");
    private static final BigDecimal D31 = new BigDecimal("31");
    private static final BigDecimal D12 = new BigDecimal("12");

    private static final byte[] IMAGE_s_WS_CICS_WORK_AREA = Base64.getDecoder().decode(String.join("",
            "AAAAAAAAAAA="));
    private static final byte[] IMAGE_s_WS_FAIL_INFO = Base64.getDecoder().decode(String.join("",
            "Qk5LMUNDUyAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICBSRVNQPTAwMDAwMDAwMDAgUkVTUDI9MDAwMDAwMDAwMCBBQkVORElORyBUQVNLLg=="));
    private static final byte[] IMAGE_s_SWITCHES = Base64.getDecoder().decode(String.join("",
            "WQ=="));
    private static final byte[] IMAGE_s_FLAGS = Base64.getDecoder().decode(String.join("",
            "IA=="));
    private static final byte[] IMAGE_s_ACTION_ALPHA = Base64.getDecoder().decode(String.join("",
            "MA=="));
    private static final byte[] IMAGE_s_END_OF_SESSION_MESSAGE = Base64.getDecoder().decode(String.join("",
            "U2Vzc2lvbiBFbmRlZA=="));
    private static final byte[] IMAGE_s_BNK1CCI = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgAAAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgAAAgICAgICAgICAgICAgICAgAAAgICAgICAgICAgICAgICAgICAgICAgICAgIAAAICAgICAgICAAACAgICAgICAgICAgICAgICAgICAgICAgICAgAAAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAAACAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgIAAAICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgIAAAICAgICAgICAAACAgICAgICAgAAAgICAgICAgICAgAAAgICAgICAgICAgICAAACAgICAgICAgICAgICAgICAAACAgICAgICAgIAAAICAgICAgICAAACAgICAgICAgAAAgICAgICAgICAgAAAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgAAAgICAgICAg"));
    private static final byte[] IMAGE_s_DFHAID = Base64.getDecoder().decode(String.join("",
            "ACdfaj1XWGgiJT4sMTIzNDU2Nzg5OiNAQUJDREVGR0hJWy48"));
    private static final byte[] IMAGE_s_COMM_DOB_SPLIT = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDA="));
    private static final byte[] IMAGE_s_COMM_ADDR_SPLIT = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_WS_COMM_AREA = Base64.getDecoder().decode(String.join("",
            "IAAAAAA="));
    private static final byte[] IMAGE_s_DATE_REFORMED = Base64.getDecoder().decode(String.join("",
            "ICAgICAg"));
    private static final byte[] IMAGE_s_WS_ABCODE = Base64.getDecoder().decode(String.join("",
            "ICAgIA=="));
    private static final byte[] IMAGE_s_WS_ADDR_SPLIT = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_SUBPGM_PARMS = Base64.getDecoder().decode(String.join("",
            "ICAgIDAwMDAwMDAwMDAwMDAwMDAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMCAg"));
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
            "ICAgICAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA",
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
    private final Storage s_BNK1CCI = new Storage(IMAGE_s_BNK1CCI.length);
    private final Storage s_DFHAID = new Storage(IMAGE_s_DFHAID.length);
    private final Storage s_COMM_DOB_SPLIT = new Storage(IMAGE_s_COMM_DOB_SPLIT.length);
    private final Storage s_COMM_ADDR_SPLIT = new Storage(IMAGE_s_COMM_ADDR_SPLIT.length);
    private final Storage s_WS_COMM_AREA = new Storage(IMAGE_s_WS_COMM_AREA.length);
    private final Storage s_DATE_REFORMED = new Storage(IMAGE_s_DATE_REFORMED.length);
    private final Storage s_WS_ABCODE = new Storage(IMAGE_s_WS_ABCODE.length);
    private final Storage s_WS_ADDR_SPLIT = new Storage(IMAGE_s_WS_ADDR_SPLIT.length);
    private final Storage s_SUBPGM_PARMS = new Storage(IMAGE_s_SUBPGM_PARMS.length);
    private final Storage s_WS_U_TIME = new Storage(IMAGE_s_WS_U_TIME.length);
    private final Storage s_WS_ORIG_DATE = new Storage(IMAGE_s_WS_ORIG_DATE.length);
    private final Storage s_WS_ORIG_DATE_GRP_X = new Storage(IMAGE_s_WS_ORIG_DATE_GRP_X.length);
    private final Storage s_WS_TIME_DATA = new Storage(IMAGE_s_WS_TIME_DATA.length);
    private final Storage s_ABNDINFO_REC = new Storage(IMAGE_s_ABNDINFO_REC.length);
    private final Storage s_DFHCOMMAREA = new Storage(IMAGE_s_DFHCOMMAREA.length);
    private final Storage s_DFHEIBLK = new Storage(IMAGE_s_DFHEIBLK.length);
    private final Storage s_GG_RETURN_CODE = new Storage(IMAGE_s_GG_RETURN_CODE.length);

    private final Field f6_WS_FAIL_INFO = Field.group(s_WS_FAIL_INFO, 0, 127);
    private final Field f10_WS_CICS_RESP_DISP = Field.zoned(s_WS_FAIL_INFO, 85, 10, 0, false, false, false);
    private final Field f12_WS_CICS_RESP2_DISP = Field.zoned(s_WS_FAIL_INFO, 102, 10, 0, false, false, false);
    private final Field f20_END_OF_SESSION_MESSAGE = Field.alphanumeric(s_END_OF_SESSION_MESSAGE, 0, 13, false);
    private final Field f23_BNK1CCI = Field.group(s_BNK1CCI, 0, 543);
    private final Field f25_COMPANYL = Field.binary(s_BNK1CCI, 12, 4, 0, true, false);
    private final Field f28_COMPANYA = Field.alphanumeric(s_BNK1CCI, 14, 1, false);
    private final Field f30_COMPANYI = Field.alphanumeric(s_BNK1CCI, 20, 52, false);
    private final Field f31_CUSTTITL = Field.binary(s_BNK1CCI, 72, 4, 0, true, false);
    private final Field f34_CUSTTITA = Field.alphanumeric(s_BNK1CCI, 74, 1, false);
    private final Field f36_CUSTTITI = Field.alphanumeric(s_BNK1CCI, 80, 10, false);
    private final Field f37_CHRISTNL = Field.binary(s_BNK1CCI, 90, 4, 0, true, false);
    private final Field f40_CHRISTNA = Field.alphanumeric(s_BNK1CCI, 92, 1, false);
    private final Field f42_CHRISTNI = Field.alphanumeric(s_BNK1CCI, 98, 20, false);
    private final Field f43_CUSTINSL = Field.binary(s_BNK1CCI, 118, 4, 0, true, false);
    private final Field f46_CUSTINSA = Field.alphanumeric(s_BNK1CCI, 120, 1, false);
    private final Field f48_CUSTINSI = Field.alphanumeric(s_BNK1CCI, 126, 2, false);
    private final Field f49_CUSTSNL = Field.binary(s_BNK1CCI, 128, 4, 0, true, false);
    private final Field f52_CUSTSNA = Field.alphanumeric(s_BNK1CCI, 130, 1, false);
    private final Field f54_CUSTSNI = Field.alphanumeric(s_BNK1CCI, 136, 20, false);
    private final Field f55_CUSTAD1L = Field.binary(s_BNK1CCI, 156, 4, 0, true, false);
    private final Field f58_CUSTAD1A = Field.alphanumeric(s_BNK1CCI, 158, 1, false);
    private final Field f60_CUSTAD1I = Field.alphanumeric(s_BNK1CCI, 164, 60, false);
    private final Field f61_CUSTAD2L = Field.binary(s_BNK1CCI, 224, 4, 0, true, false);
    private final Field f64_CUSTAD2A = Field.alphanumeric(s_BNK1CCI, 226, 1, false);
    private final Field f66_CUSTAD2I = Field.alphanumeric(s_BNK1CCI, 232, 60, false);
    private final Field f67_CUSTAD3L = Field.binary(s_BNK1CCI, 292, 4, 0, true, false);
    private final Field f70_CUSTAD3A = Field.alphanumeric(s_BNK1CCI, 294, 1, false);
    private final Field f72_CUSTAD3I = Field.alphanumeric(s_BNK1CCI, 300, 40, false);
    private final Field f73_DOBDDL = Field.binary(s_BNK1CCI, 340, 4, 0, true, false);
    private final Field f76_DOBDDA = Field.alphanumeric(s_BNK1CCI, 342, 1, false);
    private final Field f78_DOBDDI = Field.alphanumeric(s_BNK1CCI, 348, 2, false);
    private final Field f79_DOBMML = Field.binary(s_BNK1CCI, 350, 4, 0, true, false);
    private final Field f82_DOBMMA = Field.alphanumeric(s_BNK1CCI, 352, 1, false);
    private final Field f84_DOBMMI = Field.alphanumeric(s_BNK1CCI, 358, 2, false);
    private final Field f85_DOBYYL = Field.binary(s_BNK1CCI, 360, 4, 0, true, false);
    private final Field f88_DOBYYA = Field.alphanumeric(s_BNK1CCI, 362, 1, false);
    private final Field f90_DOBYYI = Field.alphanumeric(s_BNK1CCI, 368, 4, false);
    private final Field f91_SORTCL = Field.binary(s_BNK1CCI, 372, 4, 0, true, false);
    private final Field f94_SORTCA = Field.alphanumeric(s_BNK1CCI, 374, 1, false);
    private final Field f96_SORTCI = Field.alphanumeric(s_BNK1CCI, 380, 6, false);
    private final Field f97_CUSTNO2L = Field.binary(s_BNK1CCI, 386, 4, 0, true, false);
    private final Field f100_CUSTNO2A = Field.alphanumeric(s_BNK1CCI, 388, 1, false);
    private final Field f102_CUSTNO2I = Field.alphanumeric(s_BNK1CCI, 394, 10, false);
    private final Field f103_CREDSCL = Field.binary(s_BNK1CCI, 404, 4, 0, true, false);
    private final Field f106_CREDSCA = Field.alphanumeric(s_BNK1CCI, 406, 1, false);
    private final Field f108_CREDSCI = Field.alphanumeric(s_BNK1CCI, 412, 3, false);
    private final Field f109_SCRDTDDL = Field.binary(s_BNK1CCI, 415, 4, 0, true, false);
    private final Field f112_SCRDTDDA = Field.alphanumeric(s_BNK1CCI, 417, 1, false);
    private final Field f114_SCRDTDDI = Field.alphanumeric(s_BNK1CCI, 423, 2, false);
    private final Field f115_SCRDTMML = Field.binary(s_BNK1CCI, 425, 4, 0, true, false);
    private final Field f118_SCRDTMMA = Field.alphanumeric(s_BNK1CCI, 427, 1, false);
    private final Field f120_SCRDTMMI = Field.alphanumeric(s_BNK1CCI, 433, 2, false);
    private final Field f121_SCRDTYYL = Field.binary(s_BNK1CCI, 435, 4, 0, true, false);
    private final Field f124_SCRDTYYA = Field.alphanumeric(s_BNK1CCI, 437, 1, false);
    private final Field f126_SCRDTYYI = Field.alphanumeric(s_BNK1CCI, 443, 4, false);
    private final Field f127_MESSAGEL = Field.binary(s_BNK1CCI, 447, 4, 0, true, false);
    private final Field f130_MESSAGEA = Field.alphanumeric(s_BNK1CCI, 449, 1, false);
    private final Field f132_MESSAGEI = Field.alphanumeric(s_BNK1CCI, 455, 79, false);
    private final Field f133_DUMMYL = Field.binary(s_BNK1CCI, 534, 4, 0, true, false);
    private final Field f136_DUMMYA = Field.alphanumeric(s_BNK1CCI, 536, 1, false);
    private final Field f138_DUMMYI = Field.alphanumeric(s_BNK1CCI, 542, 1, false);
    private final Field f139_BNK1CCO = Field.group(s_BNK1CCI, 0, 543);
    private final Field f142_COMPANYC = Field.alphanumeric(s_BNK1CCI, 15, 1, false);
    private final Field f144_COMPANYH = Field.alphanumeric(s_BNK1CCI, 17, 1, false);
    private final Field f147_COMPANYO = Field.alphanumeric(s_BNK1CCI, 20, 52, false);
    private final Field f149_CUSTTITC = Field.alphanumeric(s_BNK1CCI, 75, 1, false);
    private final Field f151_CUSTTITH = Field.alphanumeric(s_BNK1CCI, 77, 1, false);
    private final Field f154_CUSTTITO = Field.alphanumeric(s_BNK1CCI, 80, 10, false);
    private final Field f156_CHRISTNC = Field.alphanumeric(s_BNK1CCI, 93, 1, false);
    private final Field f158_CHRISTNH = Field.alphanumeric(s_BNK1CCI, 95, 1, false);
    private final Field f161_CHRISTNO = Field.alphanumeric(s_BNK1CCI, 98, 20, false);
    private final Field f163_CUSTINSC = Field.alphanumeric(s_BNK1CCI, 121, 1, false);
    private final Field f165_CUSTINSH = Field.alphanumeric(s_BNK1CCI, 123, 1, false);
    private final Field f168_CUSTINSO = Field.alphanumeric(s_BNK1CCI, 126, 2, false);
    private final Field f170_CUSTSNC = Field.alphanumeric(s_BNK1CCI, 131, 1, false);
    private final Field f172_CUSTSNH = Field.alphanumeric(s_BNK1CCI, 133, 1, false);
    private final Field f175_CUSTSNO = Field.alphanumeric(s_BNK1CCI, 136, 20, false);
    private final Field f177_CUSTAD1C = Field.alphanumeric(s_BNK1CCI, 159, 1, false);
    private final Field f179_CUSTAD1H = Field.alphanumeric(s_BNK1CCI, 161, 1, false);
    private final Field f182_CUSTAD1O = Field.alphanumeric(s_BNK1CCI, 164, 60, false);
    private final Field f184_CUSTAD2C = Field.alphanumeric(s_BNK1CCI, 227, 1, false);
    private final Field f186_CUSTAD2H = Field.alphanumeric(s_BNK1CCI, 229, 1, false);
    private final Field f189_CUSTAD2O = Field.alphanumeric(s_BNK1CCI, 232, 60, false);
    private final Field f191_CUSTAD3C = Field.alphanumeric(s_BNK1CCI, 295, 1, false);
    private final Field f193_CUSTAD3H = Field.alphanumeric(s_BNK1CCI, 297, 1, false);
    private final Field f196_CUSTAD3O = Field.alphanumeric(s_BNK1CCI, 300, 40, false);
    private final Field f198_DOBDDC = Field.alphanumeric(s_BNK1CCI, 343, 1, false);
    private final Field f200_DOBDDH = Field.alphanumeric(s_BNK1CCI, 345, 1, false);
    private final Field f203_DOBDDO = Field.alphanumeric(s_BNK1CCI, 348, 2, false);
    private final Field f205_DOBMMC = Field.alphanumeric(s_BNK1CCI, 353, 1, false);
    private final Field f207_DOBMMH = Field.alphanumeric(s_BNK1CCI, 355, 1, false);
    private final Field f210_DOBMMO = Field.alphanumeric(s_BNK1CCI, 358, 2, false);
    private final Field f212_DOBYYC = Field.alphanumeric(s_BNK1CCI, 363, 1, false);
    private final Field f214_DOBYYH = Field.alphanumeric(s_BNK1CCI, 365, 1, false);
    private final Field f217_DOBYYO = Field.alphanumeric(s_BNK1CCI, 368, 4, false);
    private final Field f219_SORTCC = Field.alphanumeric(s_BNK1CCI, 375, 1, false);
    private final Field f221_SORTCH = Field.alphanumeric(s_BNK1CCI, 377, 1, false);
    private final Field f224_SORTCO = Field.alphanumeric(s_BNK1CCI, 380, 6, false);
    private final Field f226_CUSTNO2C = Field.alphanumeric(s_BNK1CCI, 389, 1, false);
    private final Field f228_CUSTNO2H = Field.alphanumeric(s_BNK1CCI, 391, 1, false);
    private final Field f231_CUSTNO2O = Field.alphanumeric(s_BNK1CCI, 394, 10, false);
    private final Field f233_CREDSCC = Field.alphanumeric(s_BNK1CCI, 407, 1, false);
    private final Field f235_CREDSCH = Field.alphanumeric(s_BNK1CCI, 409, 1, false);
    private final Field f238_CREDSCO = Field.alphanumeric(s_BNK1CCI, 412, 3, false);
    private final Field f240_SCRDTDDC = Field.alphanumeric(s_BNK1CCI, 418, 1, false);
    private final Field f242_SCRDTDDH = Field.alphanumeric(s_BNK1CCI, 420, 1, false);
    private final Field f245_SCRDTDDO = Field.alphanumeric(s_BNK1CCI, 423, 2, false);
    private final Field f247_SCRDTMMC = Field.alphanumeric(s_BNK1CCI, 428, 1, false);
    private final Field f249_SCRDTMMH = Field.alphanumeric(s_BNK1CCI, 430, 1, false);
    private final Field f252_SCRDTMMO = Field.alphanumeric(s_BNK1CCI, 433, 2, false);
    private final Field f254_SCRDTYYC = Field.alphanumeric(s_BNK1CCI, 438, 1, false);
    private final Field f256_SCRDTYYH = Field.alphanumeric(s_BNK1CCI, 440, 1, false);
    private final Field f259_SCRDTYYO = Field.alphanumeric(s_BNK1CCI, 443, 4, false);
    private final Field f261_MESSAGEC = Field.alphanumeric(s_BNK1CCI, 450, 1, false);
    private final Field f263_MESSAGEH = Field.alphanumeric(s_BNK1CCI, 452, 1, false);
    private final Field f266_MESSAGEO = Field.alphanumeric(s_BNK1CCI, 455, 79, false);
    private final Field f268_DUMMYC = Field.alphanumeric(s_BNK1CCI, 537, 1, false);
    private final Field f270_DUMMYH = Field.alphanumeric(s_BNK1CCI, 539, 1, false);
    private final Field f273_DUMMYO = Field.alphanumeric(s_BNK1CCI, 542, 1, false);
    private final Field f275_DFHNULL = Field.alphanumeric(s_DFHAID, 0, 1, false);
    private final Field f276_DFHENTER = Field.alphanumeric(s_DFHAID, 1, 1, false);
    private final Field f277_DFHCLEAR = Field.alphanumeric(s_DFHAID, 2, 1, false);
    private final Field f278_DFHCLRP = Field.alphanumeric(s_DFHAID, 3, 1, false);
    private final Field f279_DFHPEN = Field.alphanumeric(s_DFHAID, 4, 1, false);
    private final Field f280_DFHOPID = Field.alphanumeric(s_DFHAID, 5, 1, false);
    private final Field f281_DFHMSRE = Field.alphanumeric(s_DFHAID, 6, 1, false);
    private final Field f282_DFHSTRF = Field.alphanumeric(s_DFHAID, 7, 1, false);
    private final Field f283_DFHTRIG = Field.alphanumeric(s_DFHAID, 8, 1, false);
    private final Field f284_DFHPA1 = Field.alphanumeric(s_DFHAID, 9, 1, false);
    private final Field f285_DFHPA2 = Field.alphanumeric(s_DFHAID, 10, 1, false);
    private final Field f286_DFHPA3 = Field.alphanumeric(s_DFHAID, 11, 1, false);
    private final Field f287_DFHPF1 = Field.alphanumeric(s_DFHAID, 12, 1, false);
    private final Field f288_DFHPF2 = Field.alphanumeric(s_DFHAID, 13, 1, false);
    private final Field f289_DFHPF3 = Field.alphanumeric(s_DFHAID, 14, 1, false);
    private final Field f290_DFHPF4 = Field.alphanumeric(s_DFHAID, 15, 1, false);
    private final Field f291_DFHPF5 = Field.alphanumeric(s_DFHAID, 16, 1, false);
    private final Field f292_DFHPF6 = Field.alphanumeric(s_DFHAID, 17, 1, false);
    private final Field f293_DFHPF7 = Field.alphanumeric(s_DFHAID, 18, 1, false);
    private final Field f294_DFHPF8 = Field.alphanumeric(s_DFHAID, 19, 1, false);
    private final Field f295_DFHPF9 = Field.alphanumeric(s_DFHAID, 20, 1, false);
    private final Field f296_DFHPF10 = Field.alphanumeric(s_DFHAID, 21, 1, false);
    private final Field f297_DFHPF11 = Field.alphanumeric(s_DFHAID, 22, 1, false);
    private final Field f298_DFHPF12 = Field.alphanumeric(s_DFHAID, 23, 1, false);
    private final Field f299_DFHPF13 = Field.alphanumeric(s_DFHAID, 24, 1, false);
    private final Field f300_DFHPF14 = Field.alphanumeric(s_DFHAID, 25, 1, false);
    private final Field f301_DFHPF15 = Field.alphanumeric(s_DFHAID, 26, 1, false);
    private final Field f302_DFHPF16 = Field.alphanumeric(s_DFHAID, 27, 1, false);
    private final Field f303_DFHPF17 = Field.alphanumeric(s_DFHAID, 28, 1, false);
    private final Field f304_DFHPF18 = Field.alphanumeric(s_DFHAID, 29, 1, false);
    private final Field f305_DFHPF19 = Field.alphanumeric(s_DFHAID, 30, 1, false);
    private final Field f306_DFHPF20 = Field.alphanumeric(s_DFHAID, 31, 1, false);
    private final Field f307_DFHPF21 = Field.alphanumeric(s_DFHAID, 32, 1, false);
    private final Field f308_DFHPF22 = Field.alphanumeric(s_DFHAID, 33, 1, false);
    private final Field f309_DFHPF23 = Field.alphanumeric(s_DFHAID, 34, 1, false);
    private final Field f310_DFHPF24 = Field.alphanumeric(s_DFHAID, 35, 1, false);
    private final Field f319_WS_COMM_AREA = Field.group(s_WS_COMM_AREA, 0, 5);
    private final Field f323_DOBDDI_CHAR = Field.alphanumeric(s_DATE_REFORMED, 0, 2, false);
    private final Field f325_DOBDDI_NUM = Field.zoned(s_DATE_REFORMED, 0, 2, 0, false, false, false);
    private final Field f326_DOBMMI_CHAR = Field.alphanumeric(s_DATE_REFORMED, 2, 2, false);
    private final Field f328_DOBMMI_NUM = Field.zoned(s_DATE_REFORMED, 2, 2, 0, false, false, false);
    private final Field f332_WS_ABCODE = Field.alphanumeric(s_WS_ABCODE, 0, 4, false);
    private final Field f333_WS_ADDR_SPLIT = Field.group(s_WS_ADDR_SPLIT, 0, 160);
    private final Field f337_SUBPGM_PARMS = Field.group(s_SUBPGM_PARMS, 0, 261);
    private final Field f338_SUBPGM_EYECATCHER = Field.alphanumeric(s_SUBPGM_PARMS, 0, 4, false);
    private final Field f340_SUBPGM_SORTCODE = Field.zoned(s_SUBPGM_PARMS, 4, 6, 0, false, false, false);
    private final Field f341_SUBPGM_NUMBER = Field.zoned(s_SUBPGM_PARMS, 10, 10, 0, false, false, false);
    private final Field f342_SUBPGM_NAME = Field.alphanumeric(s_SUBPGM_PARMS, 20, 60, false);
    private final Field f343_SUBPGM_ADDRESS = Field.alphanumeric(s_SUBPGM_PARMS, 80, 160, false);
    private final Field f346_SUBPGM_BIRTH_DAY = Field.zoned(s_SUBPGM_PARMS, 240, 2, 0, false, false, false);
    private final Field f347_SUBPGM_BIRTH_MONTH = Field.zoned(s_SUBPGM_PARMS, 242, 2, 0, false, false, false);
    private final Field f348_SUBPGM_BIRTH_YEAR = Field.zoned(s_SUBPGM_PARMS, 244, 4, 0, false, false, false);
    private final Field f349_SUBPGM_CREDIT_SCORE = Field.zoned(s_SUBPGM_PARMS, 248, 3, 0, false, false, false);
    private final Field f350_SUBPGM_CS_REVIEW_DATE = Field.zoned(s_SUBPGM_PARMS, 251, 8, 0, false, false, false);
    private final Field f351_SUBPGM_SUCCESS = Field.alphanumeric(s_SUBPGM_PARMS, 259, 1, false);
    private final Field f352_SUBPGM_FAIL_CODE = Field.alphanumeric(s_SUBPGM_PARMS, 260, 1, false);
    private final Field f355_WS_U_TIME = Field.packed(s_WS_U_TIME, 0, 15, 0, true);
    private final Field f356_WS_ORIG_DATE = Field.alphanumeric(s_WS_ORIG_DATE, 0, 10, false);
    private final Field f370_WS_TIME_NOW = Field.zoned(s_WS_TIME_DATA, 0, 6, 0, false, false, false);
    private final Field f372_WS_TIME_NOW_GRP_HH = Field.zoned(s_WS_TIME_DATA, 0, 2, 0, false, false, false);
    private final Field f373_WS_TIME_NOW_GRP_MM = Field.zoned(s_WS_TIME_DATA, 2, 2, 0, false, false, false);
    private final Field f376_ABNDINFO_REC = Field.group(s_ABNDINFO_REC, 0, 681);
    private final Field f378_ABND_UTIME_KEY = Field.packed(s_ABNDINFO_REC, 0, 15, 0, true);
    private final Field f379_ABND_TASKNO_KEY = Field.zoned(s_ABNDINFO_REC, 8, 4, 0, false, false, false);
    private final Field f380_ABND_APPLID = Field.alphanumeric(s_ABNDINFO_REC, 12, 8, false);
    private final Field f381_ABND_TRANID = Field.alphanumeric(s_ABNDINFO_REC, 20, 4, false);
    private final Field f382_ABND_DATE = Field.alphanumeric(s_ABNDINFO_REC, 24, 10, false);
    private final Field f383_ABND_TIME = Field.alphanumeric(s_ABNDINFO_REC, 34, 8, false);
    private final Field f384_ABND_CODE = Field.alphanumeric(s_ABNDINFO_REC, 42, 4, false);
    private final Field f385_ABND_PROGRAM = Field.alphanumeric(s_ABNDINFO_REC, 46, 8, false);
    private final Field f386_ABND_RESPCODE = Field.zoned(s_ABNDINFO_REC, 54, 8, 0, true, true, true);
    private final Field f387_ABND_RESP2CODE = Field.zoned(s_ABNDINFO_REC, 63, 8, 0, true, true, true);
    private final Field f388_ABND_SQLCODE = Field.zoned(s_ABNDINFO_REC, 72, 8, 0, true, true, true);
    private final Field f389_ABND_FREEFORM = Field.alphanumeric(s_ABNDINFO_REC, 81, 600, false);
    private final Field f390_DFHCOMMAREA = Field.group(s_DFHCOMMAREA, 0, 5);
    private final Field f393_EIBTIME = Field.packed(s_DFHEIBLK, 0, 7, 0, true);
    private final Field f394_EIBDATE = Field.packed(s_DFHEIBLK, 4, 7, 0, true);
    private final Field f395_EIBTRNID = Field.alphanumeric(s_DFHEIBLK, 8, 4, false);
    private final Field f396_EIBTASKN = Field.packed(s_DFHEIBLK, 12, 7, 0, true);
    private final Field f397_EIBTRMID = Field.alphanumeric(s_DFHEIBLK, 16, 4, false);
    private final Field f400_EIBCALEN = Field.binary(s_DFHEIBLK, 24, 4, 0, true, false);
    private final Field f401_EIBAID = Field.alphanumeric(s_DFHEIBLK, 26, 1, false);
    private final Field f421_EIBRESP = Field.binary(s_DFHEIBLK, 76, 8, 0, true, false);
    private final Field f422_EIBRESP2 = Field.binary(s_DFHEIBLK, 80, 8, 0, true, false);
    private final Field f424_GG_RETURN_CODE = Field.binary(s_GG_RETURN_CODE, 0, 4, 0, true, false);
    private long f1_WS_UCTRANS;  // WS-UCTRANS PIC S9(8) BINARY
    private long f2_STORED_UCTRANS;  // STORED-UCTRANS PIC S9(8) BINARY
    private long f4_WS_CICS_RESP;  // WS-CICS-RESP PIC S9(8) BINARY
    private long f5_WS_CICS_RESP2;  // WS-CICS-RESP2 PIC S9(8) BINARY
    private String f8_WS_CICS_FAIL_MSG;  // WS-CICS-FAIL-MSG PIC X(70)
    private String f15_VALID_DATA_SW;  // VALID-DATA-SW PIC X
    private String f17_SEND_FLAG;  // SEND-FLAG PIC X
    private BigDecimal f19_ACTION_NUM;  // ACTION-NUM PIC 9 DISPLAY
    private long f21_RESPONSE_CODE;  // RESPONSE-CODE PIC S9(8) BINARY
    private String f22_COMMUNICATION_AREA;  // COMMUNICATION-AREA PIC X
    private BigDecimal f312_COMM_DOB_SPLIT_DD;  // COMM-DOB-SPLIT-DD PIC 99 DISPLAY
    private BigDecimal f313_COMM_DOB_SPLIT_MM;  // COMM-DOB-SPLIT-MM PIC 99 DISPLAY
    private BigDecimal f314_COMM_DOB_SPLIT_YYYY;  // COMM-DOB-SPLIT-YYYY PIC 9999 DISPLAY
    private String f316_COMM_ADDR_SPLIT1;  // COMM-ADDR-SPLIT1 PIC X(60)
    private String f317_COMM_ADDR_SPLIT2;  // COMM-ADDR-SPLIT2 PIC X(60)
    private String f318_COMM_ADDR_SPLIT3;  // COMM-ADDR-SPLIT3 PIC X(40)
    private String f320_WS_COMM_DATA;  // WS-COMM-DATA PIC X
    private long f321_WS_COMM_TERM;  // WS-COMM-TERM PIC S9(8) BINARY
    private String f334_WS_ADDR_SPLIT1;  // WS-ADDR-SPLIT1 PIC X(60)
    private String f335_WS_ADDR_SPLIT2;  // WS-ADDR-SPLIT2 PIC X(60)
    private String f336_WS_ADDR_SPLIT3;  // WS-ADDR-SPLIT3 PIC X(40)
    private String f353_COMPANY_NAME_FULL;  // COMPANY-NAME-FULL PIC X(32)
    private long f354_CURSOR_POSITION;  // CURSOR-POSITION PIC S9(4) BINARY
    private String f364_WS_ORIG_DATE_DD_X;  // WS-ORIG-DATE-DD-X PIC XX
    private String f366_WS_ORIG_DATE_MM_X;  // WS-ORIG-DATE-MM-X PIC XX
    private String f368_WS_ORIG_DATE_YYYY_X;  // WS-ORIG-DATE-YYYY-X PIC X(4)
    private String f375_WS_ABEND_PGM;  // WS-ABEND-PGM PIC X(8)
    /** WS-COMM-AREA's bytes, its typed fields written into them first. */
    private Field pack_f319_WS_COMM_AREA() {
        Cobol.putText(Field.alphanumeric(s_WS_COMM_AREA, 0, 1, false), f320_WS_COMM_DATA, CS);
        Cobol.putBinary(Field.binary(s_WS_COMM_AREA, 1, 8, 0, true, false), f321_WS_COMM_TERM);
        return f319_WS_COMM_AREA;
    }

    /** WS-COMM-AREA's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_f319_WS_COMM_AREA() {
        f320_WS_COMM_DATA = Cobol.text(Field.alphanumeric(s_WS_COMM_AREA, 0, 1, false), CS);
        f321_WS_COMM_TERM = Cobol.num(Field.binary(s_WS_COMM_AREA, 1, 8, 0, true, false), CS).longValue();
    }

    /** WS-FAIL-INFO's bytes, its typed fields written into them first. */
    private Field pack_f6_WS_FAIL_INFO() {
        Cobol.putText(Field.alphanumeric(s_WS_FAIL_INFO, 9, 70, false), f8_WS_CICS_FAIL_MSG, CS);
        return f6_WS_FAIL_INFO;
    }

    /** WS-FAIL-INFO's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_f6_WS_FAIL_INFO() {
        f8_WS_CICS_FAIL_MSG = Cobol.text(Field.alphanumeric(s_WS_FAIL_INFO, 9, 70, false), CS);
    }

    /** WS-ADDR-SPLIT's bytes, its typed fields written into them first. */
    private Field pack_f333_WS_ADDR_SPLIT() {
        Cobol.putText(Field.alphanumeric(s_WS_ADDR_SPLIT, 0, 60, false), f334_WS_ADDR_SPLIT1, CS);
        Cobol.putText(Field.alphanumeric(s_WS_ADDR_SPLIT, 60, 60, false), f335_WS_ADDR_SPLIT2, CS);
        Cobol.putText(Field.alphanumeric(s_WS_ADDR_SPLIT, 120, 40, false), f336_WS_ADDR_SPLIT3, CS);
        return f333_WS_ADDR_SPLIT;
    }

    /** WS-ADDR-SPLIT's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_f333_WS_ADDR_SPLIT() {
        f334_WS_ADDR_SPLIT1 = Cobol.text(Field.alphanumeric(s_WS_ADDR_SPLIT, 0, 60, false), CS);
        f335_WS_ADDR_SPLIT2 = Cobol.text(Field.alphanumeric(s_WS_ADDR_SPLIT, 60, 60, false), CS);
        f336_WS_ADDR_SPLIT3 = Cobol.text(Field.alphanumeric(s_WS_ADDR_SPLIT, 120, 40, false), CS);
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
            java.util.Map.entry("HA999", 35),
            java.util.Map.entry("HA010", 34),
            java.util.Map.entry("HANDLE-ABEND", 33),
            java.util.Map.entry("PTD999", 32),
            java.util.Map.entry("PTD10", 31),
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
            java.util.Map.entry("RTD999", 20),
            java.util.Map.entry("RTD010", 19),
            java.util.Map.entry("RESTORE-TERM-DEF", 18),
            java.util.Map.entry("STD999", 17),
            java.util.Map.entry("STD010", 16),
            java.util.Map.entry("STORE-TERM-DEF", 15),
            java.util.Map.entry("CCD999", 14),
            java.util.Map.entry("CCD010", 13),
            java.util.Map.entry("CRE-CUST-DATA", 12),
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

    private void in_Bnk1ccsWsCommArea(Bnk1ccsWsCommArea d, Storage s, int base) {
        if (d == null) {
            return;
        }
        Cobol.move(d.getWsCommData() == null ? "" : d.getWsCommData(), Field.alphanumeric(s, base + 0, 1, false), CS);
        Cobol.move(d.getWsCommTerm() == null ? BigDecimal.ZERO : new BigDecimal(d.getWsCommTerm().toString()), Field.binary(s, base + 1, 8, 0, true, false), CS);
    }

    private void fill_Bnk1ccsWsCommArea(Bnk1ccsWsCommArea d, Storage s, int base) {
        d.setWsCommData(Cobol.text(Field.alphanumeric(s, base + 0, 1, false), CS));
        d.setWsCommTerm(Cobol.num(Field.binary(s, base + 1, 8, 0, true, false), CS).intValue());
    }

    private Bnk1ccsWsCommArea out_Bnk1ccsWsCommArea(Storage s, int base) {
        Bnk1ccsWsCommArea d = new Bnk1ccsWsCommArea();
        fill_Bnk1ccsWsCommArea(d, s, base);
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


    private final DatasetResolver datasets;
    private final CobolFiles files;
    private final MainframeClock clock;

    public Bnk1ccsService(DatasetResolver datasets, CobolFiles files, MainframeClock clock) {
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
        System.arraycopy(IMAGE_s_BNK1CCI, 0, s_BNK1CCI.bytes, 0, IMAGE_s_BNK1CCI.length);
        System.arraycopy(IMAGE_s_DFHAID, 0, s_DFHAID.bytes, 0, IMAGE_s_DFHAID.length);
        System.arraycopy(IMAGE_s_COMM_DOB_SPLIT, 0, s_COMM_DOB_SPLIT.bytes, 0, IMAGE_s_COMM_DOB_SPLIT.length);
        System.arraycopy(IMAGE_s_COMM_ADDR_SPLIT, 0, s_COMM_ADDR_SPLIT.bytes, 0, IMAGE_s_COMM_ADDR_SPLIT.length);
        System.arraycopy(IMAGE_s_WS_COMM_AREA, 0, s_WS_COMM_AREA.bytes, 0, IMAGE_s_WS_COMM_AREA.length);
        System.arraycopy(IMAGE_s_DATE_REFORMED, 0, s_DATE_REFORMED.bytes, 0, IMAGE_s_DATE_REFORMED.length);
        System.arraycopy(IMAGE_s_WS_ABCODE, 0, s_WS_ABCODE.bytes, 0, IMAGE_s_WS_ABCODE.length);
        System.arraycopy(IMAGE_s_WS_ADDR_SPLIT, 0, s_WS_ADDR_SPLIT.bytes, 0, IMAGE_s_WS_ADDR_SPLIT.length);
        System.arraycopy(IMAGE_s_SUBPGM_PARMS, 0, s_SUBPGM_PARMS.bytes, 0, IMAGE_s_SUBPGM_PARMS.length);
        System.arraycopy(IMAGE_s_WS_U_TIME, 0, s_WS_U_TIME.bytes, 0, IMAGE_s_WS_U_TIME.length);
        System.arraycopy(IMAGE_s_WS_ORIG_DATE, 0, s_WS_ORIG_DATE.bytes, 0, IMAGE_s_WS_ORIG_DATE.length);
        System.arraycopy(IMAGE_s_WS_ORIG_DATE_GRP_X, 0, s_WS_ORIG_DATE_GRP_X.bytes, 0, IMAGE_s_WS_ORIG_DATE_GRP_X.length);
        System.arraycopy(IMAGE_s_WS_TIME_DATA, 0, s_WS_TIME_DATA.bytes, 0, IMAGE_s_WS_TIME_DATA.length);
        System.arraycopy(IMAGE_s_ABNDINFO_REC, 0, s_ABNDINFO_REC.bytes, 0, IMAGE_s_ABNDINFO_REC.length);
        System.arraycopy(IMAGE_s_DFHCOMMAREA, 0, s_DFHCOMMAREA.bytes, 0, IMAGE_s_DFHCOMMAREA.length);
        System.arraycopy(IMAGE_s_DFHEIBLK, 0, s_DFHEIBLK.bytes, 0, IMAGE_s_DFHEIBLK.length);
        System.arraycopy(IMAGE_s_GG_RETURN_CODE, 0, s_GG_RETURN_CODE.bytes, 0, IMAGE_s_GG_RETURN_CODE.length);
        f1_WS_UCTRANS = 0L;
        f2_STORED_UCTRANS = 0L;
        f4_WS_CICS_RESP = 0L;
        f5_WS_CICS_RESP2 = 0L;
        f8_WS_CICS_FAIL_MSG = "                                                                      ";
        f15_VALID_DATA_SW = "Y";
        f17_SEND_FLAG = " ";
        f19_ACTION_NUM = new BigDecimal("0");
        f21_RESPONSE_CODE = 0L;
        f22_COMMUNICATION_AREA = " ";
        f312_COMM_DOB_SPLIT_DD = new BigDecimal("0");
        f313_COMM_DOB_SPLIT_MM = new BigDecimal("0");
        f314_COMM_DOB_SPLIT_YYYY = new BigDecimal("0");
        f316_COMM_ADDR_SPLIT1 = "                                                            ";
        f317_COMM_ADDR_SPLIT2 = "                                                            ";
        f318_COMM_ADDR_SPLIT3 = "                                        ";
        f320_WS_COMM_DATA = " ";
        f321_WS_COMM_TERM = 0L;
        f334_WS_ADDR_SPLIT1 = "                                                            ";
        f335_WS_ADDR_SPLIT2 = "                                                            ";
        f336_WS_ADDR_SPLIT3 = "                                        ";
        f353_COMPANY_NAME_FULL = "                                ";
        f354_CURSOR_POSITION = 0L;
        f364_WS_ORIG_DATE_DD_X = "  ";
        f366_WS_ORIG_DATE_MM_X = "  ";
        f368_WS_ORIG_DATE_YYYY_X = "    ";
        f375_WS_ABEND_PGM = "ABNDPROC";
    }

    /** The program run on its own (no JCL step, no CICS task, no caller): the PROCEDURE DIVISION from its
     *  initial storage; RETURN-CODE. */
    public int runProgram() {
        initialState();
        resetPerform();
        try {
            perform(0, 35);
        } catch (Goback g) {
            // the program ended
        }
        return Cobol.num(f424_GG_RETURN_CODE, CS).intValue();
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
            Cobol.move(task.transid(), f395_EIBTRNID, CS);
            Cobol.move(task.termid() == null ? "" : task.termid(), f397_EIBTRMID, CS);
            Cobol.store(f396_EIBTASKN, BigDecimal.valueOf(task.taskNumber()), false, CS);
            java.time.LocalDateTime now = task.now();
            Cobol.store(f394_EIBDATE, BigDecimal.valueOf((now.getYear() - 1900) * 1000L + now.getDayOfYear()), false, CS);
            Cobol.store(f393_EIBTIME, BigDecimal.valueOf(now.getHour() * 10000L + now.getMinute() * 100L + now.getSecond()), false, CS);
            switch (task.aid() == null ? "" : task.aid()) {
                case "NULL" -> Cobol.move(f275_DFHNULL, f401_EIBAID, CS);
                case "ENTER" -> Cobol.move(f276_DFHENTER, f401_EIBAID, CS);
                case "CLEAR" -> Cobol.move(f277_DFHCLEAR, f401_EIBAID, CS);
                case "CLRP" -> Cobol.move(f278_DFHCLRP, f401_EIBAID, CS);
                case "PEN" -> Cobol.move(f279_DFHPEN, f401_EIBAID, CS);
                case "OPID" -> Cobol.move(f280_DFHOPID, f401_EIBAID, CS);
                case "MSRE" -> Cobol.move(f281_DFHMSRE, f401_EIBAID, CS);
                case "STRF" -> Cobol.move(f282_DFHSTRF, f401_EIBAID, CS);
                case "TRIG" -> Cobol.move(f283_DFHTRIG, f401_EIBAID, CS);
                case "PA1" -> Cobol.move(f284_DFHPA1, f401_EIBAID, CS);
                case "PA2" -> Cobol.move(f285_DFHPA2, f401_EIBAID, CS);
                case "PA3" -> Cobol.move(f286_DFHPA3, f401_EIBAID, CS);
                case "PF1" -> Cobol.move(f287_DFHPF1, f401_EIBAID, CS);
                case "PF2" -> Cobol.move(f288_DFHPF2, f401_EIBAID, CS);
                case "PF3" -> Cobol.move(f289_DFHPF3, f401_EIBAID, CS);
                case "PF4" -> Cobol.move(f290_DFHPF4, f401_EIBAID, CS);
                case "PF5" -> Cobol.move(f291_DFHPF5, f401_EIBAID, CS);
                case "PF6" -> Cobol.move(f292_DFHPF6, f401_EIBAID, CS);
                case "PF7" -> Cobol.move(f293_DFHPF7, f401_EIBAID, CS);
                case "PF8" -> Cobol.move(f294_DFHPF8, f401_EIBAID, CS);
                case "PF9" -> Cobol.move(f295_DFHPF9, f401_EIBAID, CS);
                case "PF10" -> Cobol.move(f296_DFHPF10, f401_EIBAID, CS);
                case "PF11" -> Cobol.move(f297_DFHPF11, f401_EIBAID, CS);
                case "PF12" -> Cobol.move(f298_DFHPF12, f401_EIBAID, CS);
                case "PF13" -> Cobol.move(f299_DFHPF13, f401_EIBAID, CS);
                case "PF14" -> Cobol.move(f300_DFHPF14, f401_EIBAID, CS);
                case "PF15" -> Cobol.move(f301_DFHPF15, f401_EIBAID, CS);
                case "PF16" -> Cobol.move(f302_DFHPF16, f401_EIBAID, CS);
                case "PF17" -> Cobol.move(f303_DFHPF17, f401_EIBAID, CS);
                case "PF18" -> Cobol.move(f304_DFHPF18, f401_EIBAID, CS);
                case "PF19" -> Cobol.move(f305_DFHPF19, f401_EIBAID, CS);
                case "PF20" -> Cobol.move(f306_DFHPF20, f401_EIBAID, CS);
                case "PF21" -> Cobol.move(f307_DFHPF21, f401_EIBAID, CS);
                case "PF22" -> Cobol.move(f308_DFHPF22, f401_EIBAID, CS);
                case "PF23" -> Cobol.move(f309_DFHPF23, f401_EIBAID, CS);
                case "PF24" -> Cobol.move(f310_DFHPF24, f401_EIBAID, CS);
                default -> { }
            }
            Object ca = task.hasCommarea() ? task.commarea(Object.class) : null;
            int calen = 0;
            if (ca instanceof Bnk1ccsWsCommArea x) {
                in_Bnk1ccsWsCommArea(x, s_DFHCOMMAREA, 0);
                caBack = () -> fill_Bnk1ccsWsCommArea(x, s_DFHCOMMAREA, 0);
                calen = DetCics.eibCalen(task, 5);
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
            Cobol.store(f400_EIBCALEN, BigDecimal.valueOf(calen), false, CS);
            try {
                try {
                    perform(0, 35);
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

    public Bnk1ccsWsCommArea handleTransaction(String transid, Bnk1ccsWsCommArea request) {
        CicsTask.Region region = CicsTask.region();
        CicsTask task = region.transaction(transid, request);
        region.run(task, "BNK1CCS", this::runTask);
        if (task.returned(Object.class) instanceof byte[] wide) {
            Bnk1ccsWsCommArea read = wideAnswer(wide, Bnk1ccsWsCommArea.class);
            if (read == null) {
                read = codecAnswer(wide, Bnk1ccsWsCommArea.class);
            }
            if (read != null) {
                return read;
            }
        }
        return task.returned(Bnk1ccsWsCommArea.class);
    }

    public Bnk1ccsWsCommArea handleTransaction(String transid, Bnk1ccsWsCommArea request, byte[] area) {
        CicsTask.Region region = CicsTask.region();
        CicsTask task = region.transaction(transid, request, area);
        region.run(task, "BNK1CCS", this::runTask);
        lastAnswerBytes = task.returnedBytes();
        if (task.returned(Object.class) instanceof byte[] wide) {
            Bnk1ccsWsCommArea read = wideAnswer(wide, Bnk1ccsWsCommArea.class);
            if (read == null) {
                read = codecAnswer(wide, Bnk1ccsWsCommArea.class);
            }
            if (read != null) {
                return read;
            }
        }
        return task.returned(Bnk1ccsWsCommArea.class);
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
        if (type == Bnk1ccsWsCommArea.class) {
            return ebcdic.length < 5 ? null : type.cast(out_Bnk1ccsWsCommArea(wideStorage(ebcdic, 5), 0));
        }
        if (type == AbndprocDfhcommarea.class) {
            return ebcdic.length < 681 ? null : type.cast(out_AbndprocDfhcommarea(wideStorage(ebcdic, 681), 0));
        }
        if (type == CrecustDfhcommarea.class) {
            return ebcdic.length < 261 ? null : type.cast(out_CrecustDfhcommarea(wideStorage(ebcdic, 261), 0));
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
        if (dto instanceof Bnk1ccsWsCommArea d) {
            Storage s = wideStorage(ebcdic, 5);  // bytes no property names (FILLER) stay as passed
            in_Bnk1ccsWsCommArea(d, s, 0);
            return wideSame(s, ebcdic);
        }
        if (dto instanceof AbndprocDfhcommarea d) {
            Storage s = wideStorage(ebcdic, 681);  // bytes no property names (FILLER) stay as passed
            in_AbndprocDfhcommarea(d, s, 0);
            return wideSame(s, ebcdic);
        }
        if (dto instanceof CrecustDfhcommarea d) {
            Storage s = wideStorage(ebcdic, 261);  // bytes no property names (FILLER) stay as passed
            in_CrecustDfhcommarea(d, s, 0);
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
                perform(0, 35);
            } catch (Goback g) {
                // the program ended
            }
            return Cobol.num(f424_GG_RETURN_CODE, CS).intValue();
        } finally {
            Cobol.swapTruncBinary(truncBefore);
            Cobol.swapNumprocPfd(pfdBefore);
        }
    }

    @Override
    protected int paragraphCount() { return 36; }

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
            default: throw new IllegalStateException("paragraph " + i);
        }
    }

    /** PREMIERE. */
    private int p0() {

        return 1;
    }

    /** A010. */
    private int p1() {
        // EXEC CICS HANDLE ABEND LABEL(HANDLE-ABEND) END-EXEC
        task.handleAbend("HANDLE-ABEND");
        // EVALUATE TRUE
        if ((Cobol.num(f400_EIBCALEN, CS).compareTo(BigDecimal.ZERO) == 0)) {
            // MOVE LOW-VALUE TO BNK1CCO
            Cobol.moveFigurative(Figurative.LOW_VALUES, f139_BNK1CCO, CS);
            // MOVE SPACES TO CUSTTITO
            Cobol.moveFigurative(Figurative.SPACES, f154_CUSTTITO, CS);
            // MOVE SPACES TO CHRISTNO
            Cobol.moveFigurative(Figurative.SPACES, f161_CHRISTNO, CS);
            // MOVE SPACES TO CUSTINSO
            Cobol.moveFigurative(Figurative.SPACES, f168_CUSTINSO, CS);
            // MOVE SPACES TO CUSTSNO
            Cobol.moveFigurative(Figurative.SPACES, f175_CUSTSNO, CS);
            // MOVE SPACES TO CUSTAD1O
            Cobol.moveFigurative(Figurative.SPACES, f182_CUSTAD1O, CS);
            // MOVE SPACES TO CUSTAD2O
            Cobol.moveFigurative(Figurative.SPACES, f189_CUSTAD2O, CS);
            // MOVE SPACES TO CUSTAD3O
            Cobol.moveFigurative(Figurative.SPACES, f196_CUSTAD3O, CS);
            // MOVE -1 TO CUSTTITL
            Cobol.move(DM1, f31_CUSTTITL, CS);
            // SET SEND-ERASE TO TRUE
            f17_SEND_FLAG = "1";
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f266_MESSAGEO, CS);
            // PERFORM STORE-TERM-DEF
            perform(15, 17);
            // PERFORM SEND-MAP
            perform(21, 23);
            // MOVE ' ' TO WS-COMM-AREA
            pack_f319_WS_COMM_AREA();
            Cobol.move(" ", f319_WS_COMM_AREA, CS);
            unpack_f319_WS_COMM_AREA();
            // MOVE STORED-UCTRANS TO WS-COMM-TERM
            f321_WS_COMM_TERM = Cobol.binary(BigDecimal.valueOf(f2_STORED_UCTRANS), 8, true, false, CS);
        } else if ((((Cobol.compare(f401_EIBAID, f284_DFHPA1, CS) == 0 || Cobol.compare(f401_EIBAID, f285_DFHPA2, CS) == 0) || Cobol.compare(f401_EIBAID, f286_DFHPA3, CS) == 0))) {
            // CONTINUE
        } else if ((Cobol.compare(f401_EIBAID, f289_DFHPF3, CS) == 0)) {
            // PERFORM RESTORE-TERM-DEF
            perform(18, 20);
            // EXEC CICS RETURN TRANSID('OMEN') IMMEDIATE RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
            int[] rr1 = task.returnImmediate("OMEN".strip(), null, null);
            if (rr1[0] == 0) { caBack.run(); throw new Goback(); }
            Cobol.store(f421_EIBRESP, BigDecimal.valueOf(rr1[0]), false, CS);
            Cobol.store(f422_EIBRESP2, BigDecimal.valueOf(rr1[1]), false, CS);
            f4_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(rr1[0]), 8, true, false, CS);
            f5_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(rr1[1]), 8, true, false, CS);
        } else if ((Cobol.compare(f401_EIBAID, f298_DFHPF12, CS) == 0)) {
            // PERFORM SEND-TERMINATION-MSG
            perform(24, 26);
            // PERFORM RESTORE-TERM-DEF
            perform(18, 20);
            // EXEC CICS RETURN END-EXEC
            caBack.run();
            task.returnTransid(null, null);
            if (true) throw new Goback();
        } else if ((Cobol.compare(f401_EIBAID, f277_DFHCLEAR, CS) == 0)) {
            // EXEC CICS SEND MAP('BNK1CCM') MAPONLY ERASE FREEKB END-EXEC
            String exit2 = task.abendMapNotFound("BNK1CCM", "BNK1CCM");
            if (exit2 == null) throw abended();
            if (true) return GOTO | paragraph(exit2);
            // PERFORM RESTORE-TERM-DEF
            perform(18, 20);
            // EXEC CICS RETURN TRANSID('OCCS') COMMAREA(WS-COMM-AREA) END-EXEC
            pack_f319_WS_COMM_AREA();
            caBack.run();
            task.returnTransid("OCCS".strip(), out_Bnk1ccsWsCommArea(f319_WS_COMM_AREA.storage(), f319_WS_COMM_AREA.offset()), (Integer) null, Cobol.commarea(f319_WS_COMM_AREA, 5).bytes);
            if (true) throw new Goback();
        } else if ((Cobol.compare(f401_EIBAID, f276_DFHENTER, CS) == 0)) {
            // PERFORM PROCESS-MAP
            perform(3, 5);
        } else if (true) {
            // MOVE DFHCOMMAREA TO WS-COMM-AREA
            pack_f319_WS_COMM_AREA();
            Cobol.move(f390_DFHCOMMAREA, f319_WS_COMM_AREA, CS);
            unpack_f319_WS_COMM_AREA();
            // MOVE LOW-VALUES TO BNK1CCO
            Cobol.moveFigurative(Figurative.LOW_VALUES, f139_BNK1CCO, CS);
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f266_MESSAGEO, CS);
            // MOVE 'Invalid key pressed.' TO MESSAGEO
            Cobol.move("Invalid key pressed.", f266_MESSAGEO, CS);
            // SET SEND-DATAONLY-ALARM TO TRUE
            f17_SEND_FLAG = "3";
            // PERFORM SEND-MAP
            perform(21, 23);
        }
        // EXEC CICS RETURN TRANSID('OCCS') COMMAREA(WS-COMM-AREA) LENGTH(248) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
        pack_f319_WS_COMM_AREA();
        int[] rr3 = task.returnTransidResp("OCCS".strip(), DetCics.commareaOut(out_Bnk1ccsWsCommArea(f319_WS_COMM_AREA.storage(), f319_WS_COMM_AREA.offset()), f319_WS_COMM_AREA, 248, 5, CS), 248);
        if (rr3[0] == 0) { caBack.run(); throw new Goback(); }
        Cobol.store(f421_EIBRESP, BigDecimal.valueOf(rr3[0]), false, CS);
        Cobol.store(f422_EIBRESP2, BigDecimal.valueOf(rr3[1]), false, CS);
        f4_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(rr3[0]), 8, true, false, CS);
        f5_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(rr3[1]), 8, true, false, CS);
        // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
        if (!(f4_WS_CICS_RESP == 0L)) {
            // INITIALIZE ABNDINFO-REC
            Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 12, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 20, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 24, 10, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 34, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 42, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 46, 8, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 81, 600, false), CS);
            // MOVE EIBRESP TO ABND-RESPCODE
            Cobol.move(f421_EIBRESP, f386_ABND_RESPCODE, CS);
            // MOVE EIBRESP2 TO ABND-RESP2CODE
            Cobol.move(f422_EIBRESP2, f387_ABND_RESP2CODE, CS);
            // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
            DetCics.putText(f380_ABND_APPLID, task.assignApplid(), CS);
            // MOVE EIBTASKN TO ABND-TASKNO-KEY
            Cobol.move(f396_EIBTASKN, f379_ABND_TASKNO_KEY, CS);
            // MOVE EIBTRNID TO ABND-TRANID
            Cobol.move(f395_EIBTRNID, f381_ABND_TRANID, CS);
            // PERFORM POPULATE-TIME-DATE
            perform(30, 32);
            // MOVE WS-ORIG-DATE TO ABND-DATE
            Cobol.move(f356_WS_ORIG_DATE, f382_ABND_DATE, CS);
            // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
            Cobol.string(f383_ABND_TIME, null, CS, Cobol.StringPart.size(f372_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f373_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f373_WS_TIME_NOW_GRP_MM));
            // MOVE WS-U-TIME TO ABND-UTIME-KEY
            Cobol.move(f355_WS_U_TIME, f378_ABND_UTIME_KEY, CS);
            // MOVE 'HBNK' TO ABND-CODE
            Cobol.move("HBNK", f384_ABND_CODE, CS);
            // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
            DetCics.putText(f385_ABND_PROGRAM, "BNK1CCS ", CS);
            // MOVE ZEROS TO ABND-SQLCODE
            Cobol.moveFigurative(Figurative.ZEROS, f388_ABND_SQLCODE, CS);
            // STRING 'A010 -RETURN TRANSID(OCCS) FAIL' DELIMITED BY SIZE, 'EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY SIZE
            Cobol.string(f389_ABND_FREEFORM, null, CS, Cobol.StringPart.size("A010 -RETURN TRANSID(OCCS) FAIL", CS), Cobol.StringPart.size("EIBRESP=", CS), Cobol.StringPart.size(f386_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f387_ABND_RESP2CODE));
            // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
            Storage cw6 = Cobol.commarea(f376_ABNDINFO_REC, 681);
            AbndprocDfhcommarea ca5 = out_AbndprocDfhcommarea(Cobol.commarea(f376_ABNDINFO_REC, 681), 0);
            String lr4 = task.link(f375_WS_ABEND_PGM.strip(), ca5, 681, cw6.bytes);
            if ("NORMAL".equals(lr4)) {
                if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca5, cw6, 0); }
                Cobol.commareaBack(cw6, f376_ABNDINFO_REC);
            }
            String exit7 = task.abendExit();
            if (exit7 != null) return GOTO | paragraph(exit7);
            if (task.ended()) throw abended();
            Cobol.store(f421_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr4)), false, CS);
            Cobol.store(f422_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
            if (DetCics.resp(lr4) != 0) {
                int to = condition(DetCics.condition(DetCics.resp(lr4)));
                if (to >= 0) return GOTO | to;
            }
            // INITIALIZE WS-FAIL-INFO
            pack_f6_WS_FAIL_INFO();
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f6_WS_FAIL_INFO.storage(), f6_WS_FAIL_INFO.offset() + 9, 70, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f6_WS_FAIL_INFO.storage(), f6_WS_FAIL_INFO.offset() + 85, 10, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f6_WS_FAIL_INFO.storage(), f6_WS_FAIL_INFO.offset() + 102, 10, 0, false, false, false), CS);
            unpack_f6_WS_FAIL_INFO();
            // MOVE 'BNK1CCS - A010 - RETURN TRANSID(OCCS) FAIL' TO WS-CICS-FAIL-MSG
            f8_WS_CICS_FAIL_MSG = "BNK1CCS - A010 - RETURN TRANSID(OCCS) FAIL                            ";
            // MOVE WS-CICS-RESP TO WS-CICS-RESP-DISP
            Cobol.move(BigDecimal.valueOf(f4_WS_CICS_RESP), f10_WS_CICS_RESP_DISP, CS);
            // MOVE WS-CICS-RESP2 TO WS-CICS-RESP2-DISP
            Cobol.move(BigDecimal.valueOf(f5_WS_CICS_RESP2), f12_WS_CICS_RESP2_DISP, CS);
            // PERFORM RESTORE-TERM-DEF
            perform(18, 20);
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
        // MOVE DFHCOMMAREA TO WS-COMM-AREA
        pack_f319_WS_COMM_AREA();
        Cobol.move(f390_DFHCOMMAREA, f319_WS_COMM_AREA, CS);
        unpack_f319_WS_COMM_AREA();
        // PERFORM RECEIVE-MAP
        perform(6, 8);
        // PERFORM EDIT-DATA
        perform(9, 11);
        // IF VALID-DATA
        if (isValidData()) {
            // PERFORM CRE-CUST-DATA
            perform(12, 14);
        }
        // SET SEND-DATAONLY-ALARM TO TRUE
        f17_SEND_FLAG = "3";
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
        // EXEC CICS INQUIRE TERMINAL(EIBTRMID) UCTRANST(WS-UCTRANS) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
        int[] term8 = task.planned("INQ-TERMINAL", "-"); if (term8[0] == 0) term8 = task.inquireUctranst(Cobol.text(f397_EIBTRMID, CS).strip());
        if (term8[0] == 0) f1_WS_UCTRANS = Cobol.binary(BigDecimal.valueOf(term8[2]), 8, true, false, CS);
        Cobol.store(f421_EIBRESP, BigDecimal.valueOf(term8[0]), false, CS);
        Cobol.store(f422_EIBRESP2, BigDecimal.valueOf(term8[1]), false, CS);
        f4_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(term8[0]), 8, true, false, CS);
        f5_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(term8[1]), 8, true, false, CS);
        // IF WS-UCTRANS = DFHVALUE(UCTRAN) OR WS-UCTRANS = DFHVALUE(TRANIDONLY)
        if ((f1_WS_UCTRANS == 450L || f1_WS_UCTRANS == 452L)) {
            // MOVE DFHVALUE(NOUCTRAN) TO WS-UCTRANS
            f1_WS_UCTRANS = 451L;
            // EXEC CICS SET TERMINAL(EIBTRMID) UCTRANST(WS-UCTRANS) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
            int[] term9 = task.planned("SET-TERMINAL", "-"); if (term9[0] == 0) term9 = task.setUctranst(Cobol.text(f397_EIBTRMID, CS).strip(), BigDecimal.valueOf(f1_WS_UCTRANS).intValue());
            Cobol.store(f421_EIBRESP, BigDecimal.valueOf(term9[0]), false, CS);
            Cobol.store(f422_EIBRESP2, BigDecimal.valueOf(term9[1]), false, CS);
            f4_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(term9[0]), 8, true, false, CS);
            f5_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(term9[1]), 8, true, false, CS);
            // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
            if (!(f4_WS_CICS_RESP == 0L)) {
                // INITIALIZE ABNDINFO-REC
                Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 12, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 20, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 24, 10, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 34, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 42, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 46, 8, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 81, 600, false), CS);
                // MOVE EIBRESP TO ABND-RESPCODE
                Cobol.move(f421_EIBRESP, f386_ABND_RESPCODE, CS);
                // MOVE EIBRESP2 TO ABND-RESP2CODE
                Cobol.move(f422_EIBRESP2, f387_ABND_RESP2CODE, CS);
                // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
                DetCics.putText(f380_ABND_APPLID, task.assignApplid(), CS);
                // MOVE EIBTASKN TO ABND-TASKNO-KEY
                Cobol.move(f396_EIBTASKN, f379_ABND_TASKNO_KEY, CS);
                // MOVE EIBTRNID TO ABND-TRANID
                Cobol.move(f395_EIBTRNID, f381_ABND_TRANID, CS);
                // PERFORM POPULATE-TIME-DATE
                perform(30, 32);
                // MOVE WS-ORIG-DATE TO ABND-DATE
                Cobol.move(f356_WS_ORIG_DATE, f382_ABND_DATE, CS);
                // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
                Cobol.string(f383_ABND_TIME, null, CS, Cobol.StringPart.size(f372_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f373_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f373_WS_TIME_NOW_GRP_MM));
                // MOVE WS-U-TIME TO ABND-UTIME-KEY
                Cobol.move(f355_WS_U_TIME, f378_ABND_UTIME_KEY, CS);
                // MOVE 'HBNK' TO ABND-CODE
                Cobol.move("HBNK", f384_ABND_CODE, CS);
                // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
                DetCics.putText(f385_ABND_PROGRAM, "BNK1CCS ", CS);
                // MOVE ZEROS TO ABND-SQLCODE
                Cobol.moveFigurative(Figurative.ZEROS, f388_ABND_SQLCODE, CS);
                // STRING 'RM010 -RM010 (1) - SET TERMINAL ' DELIMITED BY SIZE, 'EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY SIZ
                Cobol.string(f389_ABND_FREEFORM, null, CS, Cobol.StringPart.size("RM010 -RM010 (1) - SET TERMINAL ", CS), Cobol.StringPart.size("EIBRESP=", CS), Cobol.StringPart.size(f386_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f387_ABND_RESP2CODE));
                // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
                Storage cw12 = Cobol.commarea(f376_ABNDINFO_REC, 681);
                AbndprocDfhcommarea ca11 = out_AbndprocDfhcommarea(Cobol.commarea(f376_ABNDINFO_REC, 681), 0);
                String lr10 = task.link(f375_WS_ABEND_PGM.strip(), ca11, 681, cw12.bytes);
                if ("NORMAL".equals(lr10)) {
                    if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca11, cw12, 0); }
                    Cobol.commareaBack(cw12, f376_ABNDINFO_REC);
                }
                String exit13 = task.abendExit();
                if (exit13 != null) return GOTO | paragraph(exit13);
                if (task.ended()) throw abended();
                Cobol.store(f421_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr10)), false, CS);
                Cobol.store(f422_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
                if (DetCics.resp(lr10) != 0) {
                    int to = condition(DetCics.condition(DetCics.resp(lr10)));
                    if (to >= 0) return GOTO | to;
                }
                // INITIALIZE WS-FAIL-INFO
                pack_f6_WS_FAIL_INFO();
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f6_WS_FAIL_INFO.storage(), f6_WS_FAIL_INFO.offset() + 9, 70, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f6_WS_FAIL_INFO.storage(), f6_WS_FAIL_INFO.offset() + 85, 10, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f6_WS_FAIL_INFO.storage(), f6_WS_FAIL_INFO.offset() + 102, 10, 0, false, false, false), CS);
                unpack_f6_WS_FAIL_INFO();
                // MOVE 'BNK1CCS - RM010 (1) - SET TERMINAL UC FAIL ' TO WS-CICS-FAIL-MSG
                f8_WS_CICS_FAIL_MSG = "BNK1CCS - RM010 (1) - SET TERMINAL UC FAIL                            ";
                // MOVE WS-CICS-RESP TO WS-CICS-RESP-DISP
                Cobol.move(BigDecimal.valueOf(f4_WS_CICS_RESP), f10_WS_CICS_RESP_DISP, CS);
                // MOVE WS-CICS-RESP2 TO WS-CICS-RESP2-DISP
                Cobol.move(BigDecimal.valueOf(f5_WS_CICS_RESP2), f12_WS_CICS_RESP2_DISP, CS);
                // PERFORM RESTORE-TERM-DEF
                perform(18, 20);
                // PERFORM ABEND-THIS-TASK
                perform(27, 29);
            }
        }
        // MOVE LOW-VALUES TO BNK1CCI
        Cobol.moveFigurative(Figurative.LOW_VALUES, f23_BNK1CCI, CS);
        // MOVE SPACES TO CUSTTITI
        Cobol.moveFigurative(Figurative.SPACES, f36_CUSTTITI, CS);
        // MOVE SPACES TO CHRISTNI
        Cobol.moveFigurative(Figurative.SPACES, f42_CHRISTNI, CS);
        // MOVE SPACES TO CUSTINSI
        Cobol.moveFigurative(Figurative.SPACES, f48_CUSTINSI, CS);
        // MOVE SPACES TO CUSTSNI
        Cobol.moveFigurative(Figurative.SPACES, f54_CUSTSNI, CS);
        // MOVE SPACES TO CUSTAD1I
        Cobol.moveFigurative(Figurative.SPACES, f60_CUSTAD1I, CS);
        // MOVE SPACES TO CUSTAD2I
        Cobol.moveFigurative(Figurative.SPACES, f66_CUSTAD2I, CS);
        // MOVE SPACES TO CUSTAD3I
        Cobol.moveFigurative(Figurative.SPACES, f72_CUSTAD3I, CS);
        // MOVE 0 TO DOBDDI
        Cobol.move("0", f78_DOBDDI, CS);
        // MOVE 0 TO DOBMMI
        Cobol.move("0", f84_DOBMMI, CS);
        // MOVE 0 TO DOBYYI
        Cobol.move("0", f90_DOBYYI, CS);
        // MOVE 0 TO SORTCI
        Cobol.move("0", f96_SORTCI, CS);
        // MOVE 0 TO CUSTNO2I
        Cobol.move("0", f102_CUSTNO2I, CS);
        // MOVE 0 TO CREDSCI
        Cobol.move("0", f108_CREDSCI, CS);
        // MOVE 0 TO SCRDTDDI
        Cobol.move("0", f114_SCRDTDDI, CS);
        // MOVE 0 TO SCRDTMMI
        Cobol.move("0", f120_SCRDTMMI, CS);
        // MOVE 0 TO SCRDTYYI
        Cobol.move("0", f126_SCRDTYYI, CS);
        // MOVE SPACES TO MESSAGEI
        Cobol.moveFigurative(Figurative.SPACES, f132_MESSAGEI, CS);
        // EXEC CICS RECEIVE MAP('BNK1CC') MAPSET('BNK1CCM') INTO(BNK1CCI) TERMINAL ASIS RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
        int[] planned17 = task.planned("RECEIVE-MAP", "BNK1CC");
        java.util.Optional<Bnk1ccScreen> received14 = planned17[0] != 0 ? java.util.Optional.empty() : task.receive("BNK1CC", "BNK1CCM", Bnk1ccScreen.class);
        int resp16 = planned17[0] != 0 ? planned17[0] : received14.isPresent() ? 0 : 36;
        if (received14.isPresent()) {
            java.util.Arrays.fill(f23_BNK1CCI.storage().bytes, f23_BNK1CCI.offset(), f23_BNK1CCI.offset() + f23_BNK1CCI.length(), (byte) 0);
            java.util.Map<String, String> typed15 = received14.get().screenValues();
            if (typed15.get("COMPANY") != null) {
                DetCics.typed(f30_COMPANYI, f25_COMPANYL, typed15.get("COMPANY"), CS);
            }
            if (typed15.get("CUSTTIT") != null) {
                DetCics.typed(f36_CUSTTITI, f31_CUSTTITL, typed15.get("CUSTTIT"), CS);
            }
            if (typed15.get("CHRISTN") != null) {
                DetCics.typed(f42_CHRISTNI, f37_CHRISTNL, typed15.get("CHRISTN"), CS);
            }
            if (typed15.get("CUSTINS") != null) {
                DetCics.typed(f48_CUSTINSI, f43_CUSTINSL, typed15.get("CUSTINS"), CS);
            }
            if (typed15.get("CUSTSN") != null) {
                DetCics.typed(f54_CUSTSNI, f49_CUSTSNL, typed15.get("CUSTSN"), CS);
            }
            if (typed15.get("CUSTAD1") != null) {
                DetCics.typed(f60_CUSTAD1I, f55_CUSTAD1L, typed15.get("CUSTAD1"), CS);
            }
            if (typed15.get("CUSTAD2") != null) {
                DetCics.typed(f66_CUSTAD2I, f61_CUSTAD2L, typed15.get("CUSTAD2"), CS);
            }
            if (typed15.get("CUSTAD3") != null) {
                DetCics.typed(f72_CUSTAD3I, f67_CUSTAD3L, typed15.get("CUSTAD3"), CS);
            }
            if (typed15.get("DOBDD") != null) {
                com.gitgalaxy.modernized.cobolrt.cics.DetJustify.place(f78_DOBDDI, f73_DOBDDL, typed15.get("DOBDD"), CS, "RIGHT,ZERO");
            }
            if (typed15.get("DOBMM") != null) {
                com.gitgalaxy.modernized.cobolrt.cics.DetJustify.place(f84_DOBMMI, f79_DOBMML, typed15.get("DOBMM"), CS, "RIGHT,ZERO");
            }
            if (typed15.get("DOBYY") != null) {
                com.gitgalaxy.modernized.cobolrt.cics.DetJustify.place(f90_DOBYYI, f85_DOBYYL, typed15.get("DOBYY"), CS, "RIGHT,ZERO");
            }
            if (typed15.get("SORTC") != null) {
                com.gitgalaxy.modernized.cobolrt.cics.DetJustify.place(f96_SORTCI, f91_SORTCL, typed15.get("SORTC"), CS, "RIGHT,ZERO");
            }
            if (typed15.get("CUSTNO2") != null) {
                com.gitgalaxy.modernized.cobolrt.cics.DetJustify.place(f102_CUSTNO2I, f97_CUSTNO2L, typed15.get("CUSTNO2"), CS, "RIGHT,ZERO");
            }
            if (typed15.get("CREDSC") != null) {
                com.gitgalaxy.modernized.cobolrt.cics.DetJustify.place(f108_CREDSCI, f103_CREDSCL, typed15.get("CREDSC"), CS, "RIGHT,ZERO");
            }
            if (typed15.get("SCRDTDD") != null) {
                com.gitgalaxy.modernized.cobolrt.cics.DetJustify.place(f114_SCRDTDDI, f109_SCRDTDDL, typed15.get("SCRDTDD"), CS, "RIGHT,ZERO");
            }
            if (typed15.get("SCRDTMM") != null) {
                com.gitgalaxy.modernized.cobolrt.cics.DetJustify.place(f120_SCRDTMMI, f115_SCRDTMML, typed15.get("SCRDTMM"), CS, "RIGHT,ZERO");
            }
            if (typed15.get("SCRDTYY") != null) {
                com.gitgalaxy.modernized.cobolrt.cics.DetJustify.place(f126_SCRDTYYI, f121_SCRDTYYL, typed15.get("SCRDTYY"), CS, "RIGHT,ZERO");
            }
            if (typed15.get("MESSAGE") != null) {
                DetCics.typed(f132_MESSAGEI, f127_MESSAGEL, typed15.get("MESSAGE"), CS);
            }
            if (typed15.get("DUMMY") != null) {
                DetCics.typed(f138_DUMMYI, f133_DUMMYL, typed15.get("DUMMY"), CS);
            }
        }
        Cobol.store(f421_EIBRESP, BigDecimal.valueOf(resp16), false, CS);
        Cobol.store(f422_EIBRESP2, BigDecimal.valueOf(0), false, CS);
        f4_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(resp16), 8, true, false, CS);
        f5_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(0), 8, true, false, CS);
        // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
        if (!(f4_WS_CICS_RESP == 0L)) {
            // INITIALIZE ABNDINFO-REC
            Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 12, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 20, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 24, 10, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 34, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 42, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 46, 8, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 81, 600, false), CS);
            // MOVE EIBRESP TO ABND-RESPCODE
            Cobol.move(f421_EIBRESP, f386_ABND_RESPCODE, CS);
            // MOVE EIBRESP2 TO ABND-RESP2CODE
            Cobol.move(f422_EIBRESP2, f387_ABND_RESP2CODE, CS);
            // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
            DetCics.putText(f380_ABND_APPLID, task.assignApplid(), CS);
            // MOVE EIBTASKN TO ABND-TASKNO-KEY
            Cobol.move(f396_EIBTASKN, f379_ABND_TASKNO_KEY, CS);
            // MOVE EIBTRNID TO ABND-TRANID
            Cobol.move(f395_EIBTRNID, f381_ABND_TRANID, CS);
            // PERFORM POPULATE-TIME-DATE
            perform(30, 32);
            // MOVE WS-ORIG-DATE TO ABND-DATE
            Cobol.move(f356_WS_ORIG_DATE, f382_ABND_DATE, CS);
            // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
            Cobol.string(f383_ABND_TIME, null, CS, Cobol.StringPart.size(f372_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f373_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f373_WS_TIME_NOW_GRP_MM));
            // MOVE WS-U-TIME TO ABND-UTIME-KEY
            Cobol.move(f355_WS_U_TIME, f378_ABND_UTIME_KEY, CS);
            // MOVE 'HBNK' TO ABND-CODE
            Cobol.move("HBNK", f384_ABND_CODE, CS);
            // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
            DetCics.putText(f385_ABND_PROGRAM, "BNK1CCS ", CS);
            // MOVE ZEROS TO ABND-SQLCODE
            Cobol.moveFigurative(Figurative.ZEROS, f388_ABND_SQLCODE, CS);
            // STRING 'RM010 - RM010 (2) - RECEIVE MAP FAIL ' DELIMITED BY SIZE, 'EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED B
            Cobol.string(f389_ABND_FREEFORM, null, CS, Cobol.StringPart.size("RM010 - RM010 (2) - RECEIVE MAP FAIL ", CS), Cobol.StringPart.size("EIBRESP=", CS), Cobol.StringPart.size(f386_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f387_ABND_RESP2CODE));
            // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
            Storage cw20 = Cobol.commarea(f376_ABNDINFO_REC, 681);
            AbndprocDfhcommarea ca19 = out_AbndprocDfhcommarea(Cobol.commarea(f376_ABNDINFO_REC, 681), 0);
            String lr18 = task.link(f375_WS_ABEND_PGM.strip(), ca19, 681, cw20.bytes);
            if ("NORMAL".equals(lr18)) {
                if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca19, cw20, 0); }
                Cobol.commareaBack(cw20, f376_ABNDINFO_REC);
            }
            String exit21 = task.abendExit();
            if (exit21 != null) return GOTO | paragraph(exit21);
            if (task.ended()) throw abended();
            Cobol.store(f421_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr18)), false, CS);
            Cobol.store(f422_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
            if (DetCics.resp(lr18) != 0) {
                int to = condition(DetCics.condition(DetCics.resp(lr18)));
                if (to >= 0) return GOTO | to;
            }
            // INITIALIZE WS-FAIL-INFO
            pack_f6_WS_FAIL_INFO();
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f6_WS_FAIL_INFO.storage(), f6_WS_FAIL_INFO.offset() + 9, 70, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f6_WS_FAIL_INFO.storage(), f6_WS_FAIL_INFO.offset() + 85, 10, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f6_WS_FAIL_INFO.storage(), f6_WS_FAIL_INFO.offset() + 102, 10, 0, false, false, false), CS);
            unpack_f6_WS_FAIL_INFO();
            // MOVE 'BNK1CCS - RM010 (2) - RECEIVE MAP FAIL ' TO WS-CICS-FAIL-MSG
            f8_WS_CICS_FAIL_MSG = "BNK1CCS - RM010 (2) - RECEIVE MAP FAIL                                ";
            // MOVE WS-CICS-RESP TO WS-CICS-RESP-DISP
            Cobol.move(BigDecimal.valueOf(f4_WS_CICS_RESP), f10_WS_CICS_RESP_DISP, CS);
            // MOVE WS-CICS-RESP2 TO WS-CICS-RESP2-DISP
            Cobol.move(BigDecimal.valueOf(f5_WS_CICS_RESP2), f12_WS_CICS_RESP2_DISP, CS);
            // PERFORM RESTORE-TERM-DEF
            perform(18, 20);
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
        // IF CUSTNO2L > 0
        if (Cobol.num(f97_CUSTNO2L, CS).compareTo(D0) > 0) {
            // MOVE 'Please clear screen before creating new user' TO MESSAGEO
            Cobol.move("Please clear screen before creating new user", f266_MESSAGEO, CS);
            // MOVE -1 TO CUSTTITL
            Cobol.move(DM1, f31_CUSTTITL, CS);
            // MOVE 'N' TO VALID-DATA-SW
            f15_VALID_DATA_SW = "N";
            // GO TO ED999
            if (true) return GOTO | 11;
        }
        // IF CUSTTITL < 1 OR CUSTTITI = SPACES OR CUSTTITI = LOW-VALUES
        if (((Cobol.num(f31_CUSTTITL, CS).compareTo(D1) < 0 || Cobol.compareFigurative(f36_CUSTTITI, Figurative.SPACES, CS) == 0) || Cobol.compareFigurative(f36_CUSTTITI, Figurative.LOW_VALUES, CS) == 0)) {
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f266_MESSAGEO, CS);
            // STRING 'Valid titles are: Mr,Mrs,Miss,Ms,Dr,Professor,' DELIMITED BY SIZE, 'Drs,Lord,Sir,Lady' DELIMITED BY SIZE INTO MESSAGEO
            Cobol.string(f266_MESSAGEO, null, CS, Cobol.StringPart.size("Valid titles are: Mr,Mrs,Miss,Ms,Dr,Professor,", CS), Cobol.StringPart.size("Drs,Lord,Sir,Lady", CS));
            // MOVE -1 TO CUSTTITL
            Cobol.move(DM1, f31_CUSTTITL, CS);
            // MOVE 'N' TO VALID-DATA-SW
            f15_VALID_DATA_SW = "N";
            // GO TO ED999
            if (true) return GOTO | 11;
        }
        // MOVE SPACES TO MESSAGEO
        Cobol.moveFigurative(Figurative.SPACES, f266_MESSAGEO, CS);
        // IF CUSTTITL > 0
        if (Cobol.num(f31_CUSTTITL, CS).compareTo(D0) > 0) {
            // EVALUATE CUSTTITI
            if ((Cobol.compare(f36_CUSTTITI, "MR________", CS) == 0)) {
                // MOVE 'Mr' TO CUSTTITI
                Cobol.move("Mr", f36_CUSTTITI, CS);
                // CONTINUE
            } else if ((Cobol.compare(f36_CUSTTITI, "Mr________", CS) == 0)) {
                // MOVE 'Mr' TO CUSTTITI
                Cobol.move("Mr", f36_CUSTTITI, CS);
                // CONTINUE
            } else if ((Cobol.compare(f36_CUSTTITI, "MR        ", CS) == 0)) {
                // MOVE 'Mr' TO CUSTTITI
                Cobol.move("Mr", f36_CUSTTITI, CS);
                // CONTINUE
            } else if ((Cobol.compare(f36_CUSTTITI, "Mr         ", CS) == 0)) {
                // CONTINUE
            } else if ((Cobol.compare(f36_CUSTTITI, "mr________", CS) == 0)) {
                // MOVE 'Mr' TO CUSTTITI
                Cobol.move("Mr", f36_CUSTTITI, CS);
                // CONTINUE
            } else if ((Cobol.compare(f36_CUSTTITI, "MRS_______", CS) == 0)) {
                // MOVE 'Mrs' TO CUSTTITI
                Cobol.move("Mrs", f36_CUSTTITI, CS);
                // CONTINUE
            } else if ((Cobol.compare(f36_CUSTTITI, "Mrs_______", CS) == 0)) {
                // MOVE 'Mrs' TO CUSTTITI
                Cobol.move("Mrs", f36_CUSTTITI, CS);
                // CONTINUE
            } else if ((Cobol.compare(f36_CUSTTITI, "MRS       ", CS) == 0)) {
                // MOVE 'Mrs' TO CUSTTITI
                Cobol.move("Mrs", f36_CUSTTITI, CS);
                // CONTINUE
            } else if ((Cobol.compare(f36_CUSTTITI, "Mrs       ", CS) == 0)) {
                // CONTINUE
            } else if ((Cobol.compare(f36_CUSTTITI, "mrs_______", CS) == 0)) {
                // MOVE 'Mrs' TO CUSTTITI
                Cobol.move("Mrs", f36_CUSTTITI, CS);
                // CONTINUE
            } else if ((Cobol.compare(f36_CUSTTITI, "MISS______", CS) == 0)) {
                // MOVE 'Miss' TO CUSTTITI
                Cobol.move("Miss", f36_CUSTTITI, CS);
                // CONTINUE
            } else if ((Cobol.compare(f36_CUSTTITI, "Miss______", CS) == 0)) {
                // MOVE 'Miss' TO CUSTTITI
                Cobol.move("Miss", f36_CUSTTITI, CS);
                // CONTINUE
            } else if ((Cobol.compare(f36_CUSTTITI, "MISS      ", CS) == 0)) {
                // MOVE 'Miss' TO CUSTTITI
                Cobol.move("Miss", f36_CUSTTITI, CS);
                // CONTINUE
            } else if ((Cobol.compare(f36_CUSTTITI, "Miss      ", CS) == 0)) {
                // MOVE 'Miss' TO CUSTTITI
                Cobol.move("Miss", f36_CUSTTITI, CS);
                // CONTINUE
            } else if ((Cobol.compare(f36_CUSTTITI, "miss______", CS) == 0)) {
                // MOVE 'Miss' TO CUSTTITI
                Cobol.move("Miss", f36_CUSTTITI, CS);
                // CONTINUE
            } else if ((Cobol.compare(f36_CUSTTITI, "MS________", CS) == 0)) {
                // MOVE 'Ms' TO CUSTTITI
                Cobol.move("Ms", f36_CUSTTITI, CS);
                // CONTINUE
            } else if ((Cobol.compare(f36_CUSTTITI, "Ms________", CS) == 0)) {
                // MOVE 'Ms' TO CUSTTITI
                Cobol.move("Ms", f36_CUSTTITI, CS);
                // CONTINUE
            } else if ((Cobol.compare(f36_CUSTTITI, "ms________", CS) == 0)) {
                // MOVE 'Ms' TO CUSTTITI
                Cobol.move("Ms", f36_CUSTTITI, CS);
                // CONTINUE
            } else if ((Cobol.compare(f36_CUSTTITI, "MS        ", CS) == 0)) {
                // MOVE 'Ms' TO CUSTTITI
                Cobol.move("Ms", f36_CUSTTITI, CS);
                // CONTINUE
            } else if ((Cobol.compare(f36_CUSTTITI, "Ms        ", CS) == 0)) {
                // MOVE 'Ms' TO CUSTTITI
                Cobol.move("Ms", f36_CUSTTITI, CS);
                // CONTINUE
            } else if ((Cobol.compare(f36_CUSTTITI, "ms        ", CS) == 0)) {
                // MOVE 'Ms' TO CUSTTITI
                Cobol.move("Ms", f36_CUSTTITI, CS);
                // CONTINUE
            } else if ((Cobol.compare(f36_CUSTTITI, "DR________", CS) == 0)) {
                // MOVE 'Dr' TO CUSTTITI
                Cobol.move("Dr", f36_CUSTTITI, CS);
                // CONTINUE
            } else if ((Cobol.compare(f36_CUSTTITI, "Dr________", CS) == 0)) {
                // MOVE 'Dr' TO CUSTTITI
                Cobol.move("Dr", f36_CUSTTITI, CS);
                // CONTINUE
            } else if ((Cobol.compare(f36_CUSTTITI, "DR        ", CS) == 0)) {
                // MOVE 'Dr' TO CUSTTITI
                Cobol.move("Dr", f36_CUSTTITI, CS);
                // CONTINUE
            } else if ((Cobol.compare(f36_CUSTTITI, "Dr        ", CS) == 0)) {
                // MOVE 'Dr' TO CUSTTITI
                Cobol.move("Dr", f36_CUSTTITI, CS);
                // CONTINUE
            } else if ((Cobol.compare(f36_CUSTTITI, "dr        ", CS) == 0)) {
                // MOVE 'Dr' TO CUSTTITI
                Cobol.move("Dr", f36_CUSTTITI, CS);
                // CONTINUE
            } else if ((Cobol.compare(f36_CUSTTITI, "dr________", CS) == 0)) {
                // MOVE 'Dr' TO CUSTTITI
                Cobol.move("Dr", f36_CUSTTITI, CS);
                // CONTINUE
            } else if ((Cobol.compare(f36_CUSTTITI, "DRS_______", CS) == 0)) {
                // MOVE 'Drs' TO CUSTTITI
                Cobol.move("Drs", f36_CUSTTITI, CS);
                // CONTINUE
            } else if ((Cobol.compare(f36_CUSTTITI, "Drs_______", CS) == 0)) {
                // MOVE 'Drs' TO CUSTTITI
                Cobol.move("Drs", f36_CUSTTITI, CS);
                // CONTINUE
            } else if ((Cobol.compare(f36_CUSTTITI, "DRS       ", CS) == 0)) {
                // MOVE 'Drs' TO CUSTTITI
                Cobol.move("Drs", f36_CUSTTITI, CS);
                // CONTINUE
            } else if ((Cobol.compare(f36_CUSTTITI, "Drs       ", CS) == 0)) {
                // MOVE 'Drs' TO CUSTTITI
                Cobol.move("Drs", f36_CUSTTITI, CS);
                // CONTINUE
            } else if ((Cobol.compare(f36_CUSTTITI, "drs       ", CS) == 0)) {
                // MOVE 'Drs' TO CUSTTITI
                Cobol.move("Drs", f36_CUSTTITI, CS);
                // CONTINUE
            } else if ((Cobol.compare(f36_CUSTTITI, "drs_______", CS) == 0)) {
                // MOVE 'Drs' TO CUSTTITI
                Cobol.move("Drs", f36_CUSTTITI, CS);
                // CONTINUE
            } else if ((Cobol.compare(f36_CUSTTITI, "PROFESSOR_", CS) == 0)) {
                // MOVE 'Professor' TO CUSTTITI
                Cobol.move("Professor", f36_CUSTTITI, CS);
                // CONTINUE
            } else if ((Cobol.compare(f36_CUSTTITI, "Professor_", CS) == 0)) {
                // MOVE 'Professor' TO CUSTTITI
                Cobol.move("Professor", f36_CUSTTITI, CS);
                // CONTINUE
            } else if ((Cobol.compare(f36_CUSTTITI, "PROFESSOR ", CS) == 0)) {
                // MOVE 'Professor' TO CUSTTITI
                Cobol.move("Professor", f36_CUSTTITI, CS);
                // CONTINUE
            } else if ((Cobol.compare(f36_CUSTTITI, "Professor ", CS) == 0)) {
                // MOVE 'Professor' TO CUSTTITI
                Cobol.move("Professor", f36_CUSTTITI, CS);
                // CONTINUE
            } else if ((Cobol.compare(f36_CUSTTITI, "LORD______", CS) == 0)) {
                // MOVE 'Lord' TO CUSTTITI
                Cobol.move("Lord", f36_CUSTTITI, CS);
                // CONTINUE
            } else if ((Cobol.compare(f36_CUSTTITI, "Lord______", CS) == 0)) {
                // MOVE 'Lord' TO CUSTTITI
                Cobol.move("Lord", f36_CUSTTITI, CS);
                // CONTINUE
            } else if ((Cobol.compare(f36_CUSTTITI, "LORD      ", CS) == 0)) {
                // MOVE 'Lord' TO CUSTTITI
                Cobol.move("Lord", f36_CUSTTITI, CS);
                // CONTINUE
            } else if ((Cobol.compare(f36_CUSTTITI, "Lord      ", CS) == 0)) {
                // MOVE 'Lord' TO CUSTTITI
                Cobol.move("Lord", f36_CUSTTITI, CS);
                // CONTINUE
            } else if ((Cobol.compare(f36_CUSTTITI, "lord      ", CS) == 0)) {
                // MOVE 'Lord' TO CUSTTITI
                Cobol.move("Lord", f36_CUSTTITI, CS);
                // CONTINUE
            } else if ((Cobol.compare(f36_CUSTTITI, "lord______", CS) == 0)) {
                // MOVE 'Lord' TO CUSTTITI
                Cobol.move("Lord", f36_CUSTTITI, CS);
                // CONTINUE
            } else if ((Cobol.compare(f36_CUSTTITI, "LADY______", CS) == 0)) {
                // MOVE 'Lady' TO CUSTTITI
                Cobol.move("Lady", f36_CUSTTITI, CS);
                // CONTINUE
            } else if ((Cobol.compare(f36_CUSTTITI, "Lady______", CS) == 0)) {
                // MOVE 'Lady' TO CUSTTITI
                Cobol.move("Lady", f36_CUSTTITI, CS);
                // CONTINUE
            } else if ((Cobol.compare(f36_CUSTTITI, "LADY      ", CS) == 0)) {
                // MOVE 'Lady' TO CUSTTITI
                Cobol.move("Lady", f36_CUSTTITI, CS);
                // CONTINUE
            } else if ((Cobol.compare(f36_CUSTTITI, "Lady      ", CS) == 0)) {
                // MOVE 'Lady' TO CUSTTITI
                Cobol.move("Lady", f36_CUSTTITI, CS);
                // CONTINUE
            } else if ((Cobol.compare(f36_CUSTTITI, "lady      ", CS) == 0)) {
                // MOVE 'Lady' TO CUSTTITI
                Cobol.move("Lady", f36_CUSTTITI, CS);
                // CONTINUE
            } else if ((Cobol.compare(f36_CUSTTITI, "lady______", CS) == 0)) {
                // MOVE 'Lady' TO CUSTTITI
                Cobol.move("Lady", f36_CUSTTITI, CS);
                // CONTINUE
            } else if ((Cobol.compare(f36_CUSTTITI, "SIR_______", CS) == 0)) {
                // MOVE 'Sir' TO CUSTTITI
                Cobol.move("Sir", f36_CUSTTITI, CS);
                // CONTINUE
            } else if ((Cobol.compare(f36_CUSTTITI, "Sir_______", CS) == 0)) {
                // MOVE 'Sir' TO CUSTTITI
                Cobol.move("Sir", f36_CUSTTITI, CS);
                // CONTINUE
            } else if ((Cobol.compare(f36_CUSTTITI, "SIR       ", CS) == 0)) {
                // MOVE 'Sir' TO CUSTTITI
                Cobol.move("Sir", f36_CUSTTITI, CS);
                // CONTINUE
            } else if ((Cobol.compare(f36_CUSTTITI, "Sir       ", CS) == 0)) {
                // MOVE 'Sir' TO CUSTTITI
                Cobol.move("Sir", f36_CUSTTITI, CS);
                // CONTINUE
            } else if ((Cobol.compare(f36_CUSTTITI, "sir       ", CS) == 0)) {
                // MOVE 'Sir' TO CUSTTITI
                Cobol.move("Sir", f36_CUSTTITI, CS);
                // CONTINUE
            } else if ((Cobol.compare(f36_CUSTTITI, "sir_______", CS) == 0)) {
                // MOVE 'Sir' TO CUSTTITI
                Cobol.move("Sir", f36_CUSTTITI, CS);
                // CONTINUE
            } else if (true) {
                // MOVE SPACES TO MESSAGEO
                Cobol.moveFigurative(Figurative.SPACES, f266_MESSAGEO, CS);
                // STRING 'Valid titles are: Mr,Mrs,Miss,Ms,Dr,Drs,' DELIMITED BY SIZE, 'Professor,Lord,Sir,Lady' DELIMITED BY SIZE INTO MESSAGEO
                Cobol.string(f266_MESSAGEO, null, CS, Cobol.StringPart.size("Valid titles are: Mr,Mrs,Miss,Ms,Dr,Drs,", CS), Cobol.StringPart.size("Professor,Lord,Sir,Lady", CS));
                // MOVE 'N' TO VALID-DATA-SW
                f15_VALID_DATA_SW = "N";
                // MOVE -1 TO CUSTTITL
                Cobol.move(DM1, f31_CUSTTITL, CS);
                // GO TO ED999
                if (true) return GOTO | 11;
            }
        }
        // IF CHRISTNL < 1 OR CHRISTNI = '____________________' OR CHRISTNI = SPACES
        if (((Cobol.num(f37_CHRISTNL, CS).compareTo(D1) < 0 || Cobol.compare(f42_CHRISTNI, "____________________", CS) == 0) || Cobol.compareFigurative(f42_CHRISTNI, Figurative.SPACES, CS) == 0)) {
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f266_MESSAGEO, CS);
            // MOVE 'Please supply a valid First Name ' TO MESSAGEO
            Cobol.move("Please supply a valid First Name  ", f266_MESSAGEO, CS);
            // MOVE -1 TO CHRISTNL
            Cobol.move(DM1, f37_CHRISTNL, CS);
            // MOVE 'N' TO VALID-DATA-SW
            f15_VALID_DATA_SW = "N";
            // GO TO ED999
            if (true) return GOTO | 11;
        }
        // IF CUSTSNL < 1 OR CUSTSNI = '____________________' OR CUSTSNI = SPACES
        if (((Cobol.num(f49_CUSTSNL, CS).compareTo(D1) < 0 || Cobol.compare(f54_CUSTSNI, "____________________", CS) == 0) || Cobol.compareFigurative(f54_CUSTSNI, Figurative.SPACES, CS) == 0)) {
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f266_MESSAGEO, CS);
            // MOVE 'Please supply a valid Surname ' TO MESSAGEO
            Cobol.move("Please supply a valid Surname ", f266_MESSAGEO, CS);
            // MOVE -1 TO CUSTSNL
            Cobol.move(DM1, f49_CUSTSNL, CS);
            // MOVE 'N' TO VALID-DATA-SW
            f15_VALID_DATA_SW = "N";
            // GO TO ED999
            if (true) return GOTO | 11;
        }
        // IF CUSTAD1I(1:1)= '_' OR CUSTAD1L < 1 OR CUSTAD1I = SPACES
        if (((Cobol.compare(f60_CUSTAD1I.ref(1, Integer.valueOf(1)), "_", CS) == 0 || Cobol.num(f55_CUSTAD1L, CS).compareTo(D1) < 0) || Cobol.compareFigurative(f60_CUSTAD1I, Figurative.SPACES, CS) == 0)) {
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f266_MESSAGEO, CS);
            // MOVE 'Please supply a valid Address Line 1 ' TO MESSAGEO
            Cobol.move("Please supply a valid Address Line 1 ", f266_MESSAGEO, CS);
            // MOVE 'N' TO VALID-DATA-SW
            f15_VALID_DATA_SW = "N";
            // MOVE -1 TO CUSTAD1L
            Cobol.move(DM1, f55_CUSTAD1L, CS);
            // GO TO ED999
            if (true) return GOTO | 11;
        }
        // IF DOBDDL < 1 OR DOBDDI = '__'
        if ((Cobol.num(f73_DOBDDL, CS).compareTo(D1) < 0 || Cobol.compare(f78_DOBDDI, "__", CS) == 0)) {
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f266_MESSAGEO, CS);
            // MOVE 'Please supply a valid Date of Birth DD' TO MESSAGEO
            Cobol.move("Please supply a valid Date of Birth DD", f266_MESSAGEO, CS);
            // MOVE 'N' TO VALID-DATA-SW
            f15_VALID_DATA_SW = "N";
            // MOVE -1 TO DOBDDL
            Cobol.move(DM1, f73_DOBDDL, CS);
            // GO TO ED999
            if (true) return GOTO | 11;
        }
        // IF DOBMML < 1 OR DOBMMI = '__'
        if ((Cobol.num(f79_DOBMML, CS).compareTo(D1) < 0 || Cobol.compare(f84_DOBMMI, "__", CS) == 0)) {
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f266_MESSAGEO, CS);
            // MOVE 'Please supply a valid Date of Birth MM' TO MESSAGEO
            Cobol.move("Please supply a valid Date of Birth MM", f266_MESSAGEO, CS);
            // MOVE 'N' TO VALID-DATA-SW
            f15_VALID_DATA_SW = "N";
            // MOVE -1 TO DOBMML
            Cobol.move(DM1, f79_DOBMML, CS);
            // GO TO ED999
            if (true) return GOTO | 11;
        }
        // IF DOBYYL < 4 OR DOBYYI = '____'
        if ((Cobol.num(f85_DOBYYL, CS).compareTo(D4) < 0 || Cobol.compare(f90_DOBYYI, "____", CS) == 0)) {
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f266_MESSAGEO, CS);
            // MOVE 'Please supply a valid Date of Birth YYYY' TO MESSAGEO
            Cobol.move("Please supply a valid Date of Birth YYYY", f266_MESSAGEO, CS);
            // MOVE 'N' TO VALID-DATA-SW
            f15_VALID_DATA_SW = "N";
            // MOVE -1 TO DOBYYL
            Cobol.move(DM1, f85_DOBYYL, CS);
            // GO TO ED999
            if (true) return GOTO | 11;
        }
        // IF DOBDDI NOT NUMERIC
        if (!(Cobol.isNumeric(f78_DOBDDI, CS))) {
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f266_MESSAGEO, CS);
            // MOVE 'Non numeric Date of Birth DD entered ' TO MESSAGEO
            Cobol.move("Non numeric Date of Birth DD entered      ", f266_MESSAGEO, CS);
            // MOVE 'N' TO VALID-DATA-SW
            f15_VALID_DATA_SW = "N";
            // MOVE -1 TO DOBDDL
            Cobol.move(DM1, f73_DOBDDL, CS);
            // GO TO ED999
            if (true) return GOTO | 11;
        }
        // IF DOBMMI NOT NUMERIC
        if (!(Cobol.isNumeric(f84_DOBMMI, CS))) {
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f266_MESSAGEO, CS);
            // MOVE 'Non numeric Date of Birth MM entered ' TO MESSAGEO
            Cobol.move("Non numeric Date of Birth MM entered      ", f266_MESSAGEO, CS);
            // MOVE 'N' TO VALID-DATA-SW
            f15_VALID_DATA_SW = "N";
            // MOVE -1 TO DOBMML
            Cobol.move(DM1, f79_DOBMML, CS);
            // GO TO ED999
            if (true) return GOTO | 11;
        }
        // IF DOBYYI NOT NUMERIC
        if (!(Cobol.isNumeric(f90_DOBYYI, CS))) {
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f266_MESSAGEO, CS);
            // MOVE 'Non numeric Date of Birth YYYY entered ' TO MESSAGEO
            Cobol.move("Non numeric Date of Birth YYYY entered  ", f266_MESSAGEO, CS);
            // MOVE 'N' TO VALID-DATA-SW
            f15_VALID_DATA_SW = "N";
            // MOVE -1 TO DOBYYL
            Cobol.move(DM1, f85_DOBYYL, CS);
            // GO TO ED999
            if (true) return GOTO | 11;
        }
        // MOVE DOBDDI TO DOBDDI-CHAR
        Cobol.move(f78_DOBDDI, f323_DOBDDI_CHAR, CS);
        // IF DOBDDI-NUM < 01 OR DOBDDI-NUM > 31
        if ((Cobol.cmpNum(f325_DOBDDI_NUM, CS).compareTo(D1) < 0 || Cobol.cmpNum(f325_DOBDDI_NUM, CS).compareTo(D31) > 0)) {
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f266_MESSAGEO, CS);
            // MOVE 'Please supply a valid Date of Birth (DD) ' TO MESSAGEO
            Cobol.move("Please supply a valid Date of Birth (DD)    ", f266_MESSAGEO, CS);
            // MOVE 'N' TO VALID-DATA-SW
            f15_VALID_DATA_SW = "N";
            // MOVE -1 TO DOBDDL
            Cobol.move(DM1, f73_DOBDDL, CS);
            // GO TO ED999
            if (true) return GOTO | 11;
        }
        // MOVE DOBMMI TO DOBMMI-CHAR
        Cobol.move(f84_DOBMMI, f326_DOBMMI_CHAR, CS);
        // IF DOBMMI-NUM < 01 OR DOBMMI-NUM > 12
        if ((Cobol.cmpNum(f328_DOBMMI_NUM, CS).compareTo(D1) < 0 || Cobol.cmpNum(f328_DOBMMI_NUM, CS).compareTo(D12) > 0)) {
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f266_MESSAGEO, CS);
            // MOVE 'Please supply a valid Date of Birth (MM) ' TO MESSAGEO
            Cobol.move("Please supply a valid Date of Birth (MM)    ", f266_MESSAGEO, CS);
            // MOVE 'N' TO VALID-DATA-SW
            f15_VALID_DATA_SW = "N";
            // MOVE -1 TO DOBMML
            Cobol.move(DM1, f79_DOBMML, CS);
            // GO TO ED999
            if (true) return GOTO | 11;
        }
        // IF CUSTTITL < 1 OR CHRISTNL < 1 OR CUSTSNL < 1 OR CUSTAD1L < 1 OR DOBDDL < 1 OR DOBMML < 1 OR DOBYYL < 1
        if (((((((Cobol.num(f31_CUSTTITL, CS).compareTo(D1) < 0 || Cobol.num(f37_CHRISTNL, CS).compareTo(D1) < 0) || Cobol.num(f49_CUSTSNL, CS).compareTo(D1) < 0) || Cobol.num(f55_CUSTAD1L, CS).compareTo(D1) < 0) || Cobol.num(f73_DOBDDL, CS).compareTo(D1) < 0) || Cobol.num(f79_DOBMML, CS).compareTo(D1) < 0) || Cobol.num(f85_DOBYYL, CS).compareTo(D1) < 0)) {
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f266_MESSAGEO, CS);
            // MOVE 'Missing expected data. ' TO MESSAGEO
            Cobol.move("Missing expected data.               ", f266_MESSAGEO, CS);
            // EVALUATE TRUE
            if ((Cobol.num(f31_CUSTTITL, CS).compareTo(D1) < 0)) {
                // MOVE -1 TO CUSTTITL
                Cobol.move(DM1, f31_CUSTTITL, CS);
            } else if ((Cobol.num(f37_CHRISTNL, CS).compareTo(D1) < 0)) {
                // MOVE -1 TO CHRISTNL
                Cobol.move(DM1, f37_CHRISTNL, CS);
            } else if ((Cobol.num(f49_CUSTSNL, CS).compareTo(D1) < 0)) {
                // MOVE -1 TO CUSTSNL
                Cobol.move(DM1, f49_CUSTSNL, CS);
            } else if ((Cobol.num(f55_CUSTAD1L, CS).compareTo(D1) < 0)) {
                // MOVE -1 TO CUSTAD1L
                Cobol.move(DM1, f55_CUSTAD1L, CS);
            } else if ((Cobol.num(f73_DOBDDL, CS).compareTo(D1) < 0)) {
                // MOVE -1 TO DOBDDL
                Cobol.move(DM1, f73_DOBDDL, CS);
            } else if ((Cobol.num(f79_DOBMML, CS).compareTo(D1) < 0)) {
                // MOVE -1 TO DOBMML
                Cobol.move(DM1, f79_DOBMML, CS);
            } else if ((Cobol.num(f85_DOBYYL, CS).compareTo(D1) < 0)) {
                // MOVE -1 TO DOBYYL
                Cobol.move(DM1, f85_DOBYYL, CS);
            }
            // MOVE 'N' TO VALID-DATA-SW
            f15_VALID_DATA_SW = "N";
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

    /** CRE-CUST-DATA. */
    private int p12() {

        return 13;
    }

    /** CCD010. */
    private int p13() {
        // INITIALIZE SUBPGM-PARMS
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f337_SUBPGM_PARMS.storage(), f337_SUBPGM_PARMS.offset() + 0, 4, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f337_SUBPGM_PARMS.storage(), f337_SUBPGM_PARMS.offset() + 4, 6, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f337_SUBPGM_PARMS.storage(), f337_SUBPGM_PARMS.offset() + 10, 10, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f337_SUBPGM_PARMS.storage(), f337_SUBPGM_PARMS.offset() + 20, 60, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f337_SUBPGM_PARMS.storage(), f337_SUBPGM_PARMS.offset() + 80, 160, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f337_SUBPGM_PARMS.storage(), f337_SUBPGM_PARMS.offset() + 240, 8, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f337_SUBPGM_PARMS.storage(), f337_SUBPGM_PARMS.offset() + 248, 3, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f337_SUBPGM_PARMS.storage(), f337_SUBPGM_PARMS.offset() + 251, 8, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f337_SUBPGM_PARMS.storage(), f337_SUBPGM_PARMS.offset() + 259, 1, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f337_SUBPGM_PARMS.storage(), f337_SUBPGM_PARMS.offset() + 260, 1, false), CS);
        // MOVE 'CUST' TO SUBPGM-EYECATCHER
        Cobol.move("CUST", f338_SUBPGM_EYECATCHER, CS);
        // MOVE 'N' TO SUBPGM-SUCCESS
        Cobol.move("N", f351_SUBPGM_SUCCESS, CS);
        // INSPECT CUSTTITI REPLACING ALL '_' BY ' '
        Cobol.inspect(f36_CUSTTITI, CS, Cobol.Clause.replace(Cobol.Mode.ALL, "_", " ", CS));
        // INSPECT CHRISTNI REPLACING ALL '_' BY ' '
        Cobol.inspect(f42_CHRISTNI, CS, Cobol.Clause.replace(Cobol.Mode.ALL, "_", " ", CS));
        // INSPECT CUSTINSI REPLACING ALL '_' BY ' '
        Cobol.inspect(f48_CUSTINSI, CS, Cobol.Clause.replace(Cobol.Mode.ALL, "_", " ", CS));
        // INSPECT CUSTSNI REPLACING ALL '_' BY ' '
        Cobol.inspect(f54_CUSTSNI, CS, Cobol.Clause.replace(Cobol.Mode.ALL, "_", " ", CS));
        // STRING CUSTTITI DELIMITED BY SPACE, ' ' DELIMITED BY SIZE, CHRISTNI DELIMITED BY SPACE, ' ' DELIMITED BY SIZE, CUSTINSI DELIMITED BY SPACE, ' ' DELIMI
        Cobol.string(f342_SUBPGM_NAME, null, CS, Cobol.StringPart.delimited(f36_CUSTTITI, " ", CS), Cobol.StringPart.size(" ", CS), Cobol.StringPart.delimited(f42_CHRISTNI, " ", CS), Cobol.StringPart.size(" ", CS), Cobol.StringPart.delimited(f48_CUSTINSI, " ", CS), Cobol.StringPart.size(" ", CS), Cobol.StringPart.size(f54_CUSTSNI));
        // INSPECT CUSTAD1I REPLACING ALL '_' BY ' '
        Cobol.inspect(f60_CUSTAD1I, CS, Cobol.Clause.replace(Cobol.Mode.ALL, "_", " ", CS));
        // INSPECT CUSTAD2I REPLACING ALL '_' BY ' '
        Cobol.inspect(f66_CUSTAD2I, CS, Cobol.Clause.replace(Cobol.Mode.ALL, "_", " ", CS));
        // INSPECT CUSTAD3I REPLACING ALL '_' BY ' '
        Cobol.inspect(f72_CUSTAD3I, CS, Cobol.Clause.replace(Cobol.Mode.ALL, "_", " ", CS));
        // STRING CUSTAD1I DELIMITED BY SIZE, CUSTAD2I DELIMITED BY SIZE, CUSTAD3I DELIMITED BY SIZE INTO SUBPGM-ADDRESS
        Cobol.string(f343_SUBPGM_ADDRESS, null, CS, Cobol.StringPart.size(f60_CUSTAD1I), Cobol.StringPart.size(f66_CUSTAD2I), Cobol.StringPart.size(f72_CUSTAD3I));
        // MOVE DOBDDI TO SUBPGM-BIRTH-DAY
        Cobol.move(f78_DOBDDI, f346_SUBPGM_BIRTH_DAY, CS);
        // MOVE DOBMMI TO SUBPGM-BIRTH-MONTH
        Cobol.move(f84_DOBMMI, f347_SUBPGM_BIRTH_MONTH, CS);
        // MOVE DOBYYI TO SUBPGM-BIRTH-YEAR
        Cobol.move(f90_DOBYYI, f348_SUBPGM_BIRTH_YEAR, CS);
        // EXEC CICS LINK PROGRAM('CRECUST') COMMAREA(SUBPGM-PARMS) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) SYNCONRETURN END-EXEC
        Storage cw24 = Cobol.commarea(f337_SUBPGM_PARMS, 261);
        CrecustDfhcommarea ca23 = out_CrecustDfhcommarea(Cobol.commarea(f337_SUBPGM_PARMS, 261), 0);
        String lr22 = task.link("CRECUST".strip(), ca23, 261, cw24.bytes);
        if ("NORMAL".equals(lr22)) {
            if (!task.linkAreaBack()) { in_CrecustDfhcommarea(ca23, cw24, 0); }
            Cobol.commareaBack(cw24, f337_SUBPGM_PARMS);
        }
        String exit25 = task.abendExit();
        if (exit25 != null) return GOTO | paragraph(exit25);
        if (task.ended()) throw abended();
        Cobol.store(f421_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr22)), false, CS);
        Cobol.store(f422_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
        f4_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(DetCics.resp(lr22)), 8, true, false, CS);
        f5_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(task.transferResp2()), 8, true, false, CS);
        // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
        if (!(f4_WS_CICS_RESP == 0L)) {
            // INITIALIZE ABNDINFO-REC
            Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 12, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 20, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 24, 10, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 34, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 42, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 46, 8, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 81, 600, false), CS);
            // MOVE EIBRESP TO ABND-RESPCODE
            Cobol.move(f421_EIBRESP, f386_ABND_RESPCODE, CS);
            // MOVE EIBRESP2 TO ABND-RESP2CODE
            Cobol.move(f422_EIBRESP2, f387_ABND_RESP2CODE, CS);
            // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
            DetCics.putText(f380_ABND_APPLID, task.assignApplid(), CS);
            // MOVE EIBTASKN TO ABND-TASKNO-KEY
            Cobol.move(f396_EIBTASKN, f379_ABND_TASKNO_KEY, CS);
            // MOVE EIBTRNID TO ABND-TRANID
            Cobol.move(f395_EIBTRNID, f381_ABND_TRANID, CS);
            // PERFORM POPULATE-TIME-DATE
            perform(30, 32);
            // MOVE WS-ORIG-DATE TO ABND-DATE
            Cobol.move(f356_WS_ORIG_DATE, f382_ABND_DATE, CS);
            // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
            Cobol.string(f383_ABND_TIME, null, CS, Cobol.StringPart.size(f372_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f373_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f373_WS_TIME_NOW_GRP_MM));
            // MOVE WS-U-TIME TO ABND-UTIME-KEY
            Cobol.move(f355_WS_U_TIME, f378_ABND_UTIME_KEY, CS);
            // MOVE 'HBNK' TO ABND-CODE
            Cobol.move("HBNK", f384_ABND_CODE, CS);
            // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
            DetCics.putText(f385_ABND_PROGRAM, "BNK1CCS ", CS);
            // MOVE ZEROS TO ABND-SQLCODE
            Cobol.moveFigurative(Figurative.ZEROS, f388_ABND_SQLCODE, CS);
            // STRING 'CCD010 - LINK CRECUST FAIL ' DELIMITED BY SIZE, 'EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY SIZE, AB
            Cobol.string(f389_ABND_FREEFORM, null, CS, Cobol.StringPart.size("CCD010 - LINK CRECUST FAIL  ", CS), Cobol.StringPart.size("EIBRESP=", CS), Cobol.StringPart.size(f386_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f387_ABND_RESP2CODE));
            // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
            Storage cw28 = Cobol.commarea(f376_ABNDINFO_REC, 681);
            AbndprocDfhcommarea ca27 = out_AbndprocDfhcommarea(Cobol.commarea(f376_ABNDINFO_REC, 681), 0);
            String lr26 = task.link(f375_WS_ABEND_PGM.strip(), ca27, 681, cw28.bytes);
            if ("NORMAL".equals(lr26)) {
                if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca27, cw28, 0); }
                Cobol.commareaBack(cw28, f376_ABNDINFO_REC);
            }
            String exit29 = task.abendExit();
            if (exit29 != null) return GOTO | paragraph(exit29);
            if (task.ended()) throw abended();
            Cobol.store(f421_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr26)), false, CS);
            Cobol.store(f422_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
            if (DetCics.resp(lr26) != 0) {
                int to = condition(DetCics.condition(DetCics.resp(lr26)));
                if (to >= 0) return GOTO | to;
            }
            // INITIALIZE WS-FAIL-INFO
            pack_f6_WS_FAIL_INFO();
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f6_WS_FAIL_INFO.storage(), f6_WS_FAIL_INFO.offset() + 9, 70, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f6_WS_FAIL_INFO.storage(), f6_WS_FAIL_INFO.offset() + 85, 10, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f6_WS_FAIL_INFO.storage(), f6_WS_FAIL_INFO.offset() + 102, 10, 0, false, false, false), CS);
            unpack_f6_WS_FAIL_INFO();
            // MOVE 'BNK1CCS - CCD010 - LINK CRECUST FAIL ' TO WS-CICS-FAIL-MSG
            f8_WS_CICS_FAIL_MSG = "BNK1CCS - CCD010 - LINK CRECUST FAIL                                  ";
            // MOVE WS-CICS-RESP TO WS-CICS-RESP-DISP
            Cobol.move(BigDecimal.valueOf(f4_WS_CICS_RESP), f10_WS_CICS_RESP_DISP, CS);
            // MOVE WS-CICS-RESP2 TO WS-CICS-RESP2-DISP
            Cobol.move(BigDecimal.valueOf(f5_WS_CICS_RESP2), f12_WS_CICS_RESP2_DISP, CS);
            // PERFORM RESTORE-TERM-DEF
            perform(18, 20);
            // PERFORM ABEND-THIS-TASK
            perform(27, 29);
        }
        // IF SUBPGM-SUCCESS = 'N'
        if (Cobol.compare(f351_SUBPGM_SUCCESS, "N", CS) == 0) {
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f266_MESSAGEO, CS);
            // MOVE 'Sorry but unable to create Customer record ' TO MESSAGEO
            Cobol.move("Sorry but unable to create Customer record ", f266_MESSAGEO, CS);
            // IF SUBPGM-FAIL-CODE = 'O'
            if (Cobol.compare(f352_SUBPGM_FAIL_CODE, "O", CS) == 0) {
                // MOVE 'Sorry, customer is too old. Please check D.O.B.' to messageo
                Cobol.move("Sorry, customer is too old. Please check D.O.B.", f266_MESSAGEO, CS);
            }
            // IF SUBPGM-FAIL-CODE = 'Y'
            if (Cobol.compare(f352_SUBPGM_FAIL_CODE, "Y", CS) == 0) {
                // MOVE 'Sorry, customer D.O.B. is in the future.' to messageo
                Cobol.move("Sorry, customer D.O.B. is in the future.", f266_MESSAGEO, CS);
            }
            // IF SUBPGM-FAIL-CODE = 'Z'
            if (Cobol.compare(f352_SUBPGM_FAIL_CODE, "Z", CS) == 0) {
                // MOVE 'Sorry, customer D.O.B. is invalid.' to messageo
                Cobol.move("Sorry, customer D.O.B. is invalid.", f266_MESSAGEO, CS);
            }
            // MOVE 'N' TO VALID-DATA-SW
            f15_VALID_DATA_SW = "N";
        }
        // IF SUBPGM-SUCCESS = 'Y'
        if (Cobol.compare(f351_SUBPGM_SUCCESS, "Y", CS) == 0) {
            // MOVE SPACES TO MESSAGEO
            Cobol.moveFigurative(Figurative.SPACES, f266_MESSAGEO, CS);
            // MOVE 'The Customer record has been successfully created' TO MESSAGEO
            Cobol.move("The Customer record has been successfully created", f266_MESSAGEO, CS);
            // MOVE SUBPGM-SORTCODE TO SORTCO
            Cobol.move(f340_SUBPGM_SORTCODE, f224_SORTCO, CS);
            // MOVE SUBPGM-NUMBER TO CUSTNO2O
            Cobol.move(f341_SUBPGM_NUMBER, f231_CUSTNO2O, CS);
        }
        // MOVE SUBPGM-BIRTH-YEAR TO DOBYYO
        Cobol.move(f348_SUBPGM_BIRTH_YEAR, f217_DOBYYO, CS);
        // MOVE SUBPGM-BIRTH-MONTH TO DOBMMO
        Cobol.move(f347_SUBPGM_BIRTH_MONTH, f210_DOBMMO, CS);
        // MOVE SUBPGM-BIRTH-DAY TO DOBDDO
        Cobol.move(f346_SUBPGM_BIRTH_DAY, f203_DOBDDO, CS);
        // MOVE SUBPGM-ADDRESS TO WS-ADDR-SPLIT
        pack_f333_WS_ADDR_SPLIT();
        Cobol.move(f343_SUBPGM_ADDRESS, f333_WS_ADDR_SPLIT, CS);
        unpack_f333_WS_ADDR_SPLIT();
        // MOVE WS-ADDR-SPLIT1 TO CUSTAD1O
        Cobol.move(f334_WS_ADDR_SPLIT1, f182_CUSTAD1O, CS);
        // MOVE WS-ADDR-SPLIT2 TO CUSTAD2O
        Cobol.move(f335_WS_ADDR_SPLIT2, f189_CUSTAD2O, CS);
        // MOVE WS-ADDR-SPLIT3 TO CUSTAD3O
        Cobol.move(f336_WS_ADDR_SPLIT3, f196_CUSTAD3O, CS);
        // MOVE SUBPGM-CREDIT-SCORE TO CREDSCO
        Cobol.move(f349_SUBPGM_CREDIT_SCORE, f238_CREDSCO, CS);
        // MOVE SUBPGM-CS-REVIEW-DATE(1:2) TO SCRDTDDO
        Cobol.move(f350_SUBPGM_CS_REVIEW_DATE.ref(1, Integer.valueOf(2)), f245_SCRDTDDO, CS);
        // MOVE SUBPGM-CS-REVIEW-DATE(3:2) TO SCRDTMMO
        Cobol.move(f350_SUBPGM_CS_REVIEW_DATE.ref(3, Integer.valueOf(2)), f252_SCRDTMMO, CS);
        // MOVE SUBPGM-CS-REVIEW-DATE(5:4) TO SCRDTYYO
        Cobol.move(f350_SUBPGM_CS_REVIEW_DATE.ref(5, Integer.valueOf(4)), f259_SCRDTYYO, CS);
        return 14;
    }

    /** CCD999. */
    private int p14() {
        // EXIT
        return 15;
    }

    /** STORE-TERM-DEF. */
    private int p15() {

        return 16;
    }

    /** STD010. */
    private int p16() {
        // EXEC CICS INQUIRE TERMINAL(EIBTRMID) UCTRANST(WS-UCTRANS) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
        int[] term30 = task.planned("INQ-TERMINAL", "-"); if (term30[0] == 0) term30 = task.inquireUctranst(Cobol.text(f397_EIBTRMID, CS).strip());
        if (term30[0] == 0) f1_WS_UCTRANS = Cobol.binary(BigDecimal.valueOf(term30[2]), 8, true, false, CS);
        Cobol.store(f421_EIBRESP, BigDecimal.valueOf(term30[0]), false, CS);
        Cobol.store(f422_EIBRESP2, BigDecimal.valueOf(term30[1]), false, CS);
        f4_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(term30[0]), 8, true, false, CS);
        f5_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(term30[1]), 8, true, false, CS);
        // MOVE WS-UCTRANS TO STORED-UCTRANS
        f2_STORED_UCTRANS = Cobol.binary(BigDecimal.valueOf(f1_WS_UCTRANS), 8, true, false, CS);
        // IF WS-UCTRANS = DFHVALUE(UCTRAN) OR WS-UCTRANS = DFHVALUE(TRANIDONLY)
        if ((f1_WS_UCTRANS == 450L || f1_WS_UCTRANS == 452L)) {
            // MOVE DFHVALUE(NOUCTRAN) TO WS-UCTRANS
            f1_WS_UCTRANS = 451L;
            // EXEC CICS SET TERMINAL(EIBTRMID) UCTRANST(WS-UCTRANS) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
            int[] term31 = task.planned("SET-TERMINAL", "-"); if (term31[0] == 0) term31 = task.setUctranst(Cobol.text(f397_EIBTRMID, CS).strip(), BigDecimal.valueOf(f1_WS_UCTRANS).intValue());
            Cobol.store(f421_EIBRESP, BigDecimal.valueOf(term31[0]), false, CS);
            Cobol.store(f422_EIBRESP2, BigDecimal.valueOf(term31[1]), false, CS);
            f4_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(term31[0]), 8, true, false, CS);
            f5_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(term31[1]), 8, true, false, CS);
            // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
            if (!(f4_WS_CICS_RESP == 0L)) {
                // INITIALIZE ABNDINFO-REC
                Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 12, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 20, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 24, 10, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 34, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 42, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 46, 8, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 81, 600, false), CS);
                // MOVE EIBRESP TO ABND-RESPCODE
                Cobol.move(f421_EIBRESP, f386_ABND_RESPCODE, CS);
                // MOVE EIBRESP2 TO ABND-RESP2CODE
                Cobol.move(f422_EIBRESP2, f387_ABND_RESP2CODE, CS);
                // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
                DetCics.putText(f380_ABND_APPLID, task.assignApplid(), CS);
                // MOVE EIBTASKN TO ABND-TASKNO-KEY
                Cobol.move(f396_EIBTASKN, f379_ABND_TASKNO_KEY, CS);
                // MOVE EIBTRNID TO ABND-TRANID
                Cobol.move(f395_EIBTRNID, f381_ABND_TRANID, CS);
                // PERFORM POPULATE-TIME-DATE
                perform(30, 32);
                // MOVE WS-ORIG-DATE TO ABND-DATE
                Cobol.move(f356_WS_ORIG_DATE, f382_ABND_DATE, CS);
                // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
                Cobol.string(f383_ABND_TIME, null, CS, Cobol.StringPart.size(f372_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f373_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f373_WS_TIME_NOW_GRP_MM));
                // MOVE WS-U-TIME TO ABND-UTIME-KEY
                Cobol.move(f355_WS_U_TIME, f378_ABND_UTIME_KEY, CS);
                // MOVE 'HBNK' TO ABND-CODE
                Cobol.move("HBNK", f384_ABND_CODE, CS);
                // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
                DetCics.putText(f385_ABND_PROGRAM, "BNK1CCS ", CS);
                // MOVE ZEROS TO ABND-SQLCODE
                Cobol.moveFigurative(Figurative.ZEROS, f388_ABND_SQLCODE, CS);
                // STRING 'STD010 - SET TERMINAL UC FAIL ' DELIMITED BY SIZE, 'EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY SIZE,
                Cobol.string(f389_ABND_FREEFORM, null, CS, Cobol.StringPart.size("STD010 - SET TERMINAL UC FAIL ", CS), Cobol.StringPart.size("EIBRESP=", CS), Cobol.StringPart.size(f386_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f387_ABND_RESP2CODE));
                // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
                Storage cw34 = Cobol.commarea(f376_ABNDINFO_REC, 681);
                AbndprocDfhcommarea ca33 = out_AbndprocDfhcommarea(Cobol.commarea(f376_ABNDINFO_REC, 681), 0);
                String lr32 = task.link(f375_WS_ABEND_PGM.strip(), ca33, 681, cw34.bytes);
                if ("NORMAL".equals(lr32)) {
                    if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca33, cw34, 0); }
                    Cobol.commareaBack(cw34, f376_ABNDINFO_REC);
                }
                String exit35 = task.abendExit();
                if (exit35 != null) return GOTO | paragraph(exit35);
                if (task.ended()) throw abended();
                Cobol.store(f421_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr32)), false, CS);
                Cobol.store(f422_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
                if (DetCics.resp(lr32) != 0) {
                    int to = condition(DetCics.condition(DetCics.resp(lr32)));
                    if (to >= 0) return GOTO | to;
                }
                // INITIALIZE WS-FAIL-INFO
                pack_f6_WS_FAIL_INFO();
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f6_WS_FAIL_INFO.storage(), f6_WS_FAIL_INFO.offset() + 9, 70, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f6_WS_FAIL_INFO.storage(), f6_WS_FAIL_INFO.offset() + 85, 10, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f6_WS_FAIL_INFO.storage(), f6_WS_FAIL_INFO.offset() + 102, 10, 0, false, false, false), CS);
                unpack_f6_WS_FAIL_INFO();
                // MOVE 'BNK1CCS - STD010 - SET TERMINAL UC FAIL ' TO WS-CICS-FAIL-MSG
                f8_WS_CICS_FAIL_MSG = "BNK1CCS - STD010 - SET TERMINAL UC FAIL                               ";
                // MOVE WS-CICS-RESP TO WS-CICS-RESP-DISP
                Cobol.move(BigDecimal.valueOf(f4_WS_CICS_RESP), f10_WS_CICS_RESP_DISP, CS);
                // MOVE WS-CICS-RESP2 TO WS-CICS-RESP2-DISP
                Cobol.move(BigDecimal.valueOf(f5_WS_CICS_RESP2), f12_WS_CICS_RESP2_DISP, CS);
                // PERFORM RESTORE-TERM-DEF
                perform(18, 20);
                // PERFORM ABEND-THIS-TASK
                perform(27, 29);
            }
        }
        return 17;
    }

    /** STD999. */
    private int p17() {
        // EXIT
        return 18;
    }

    /** RESTORE-TERM-DEF. */
    private int p18() {

        return 19;
    }

    /** RTD010. */
    private int p19() {
        // MOVE DFHCOMMAREA TO WS-COMM-AREA
        pack_f319_WS_COMM_AREA();
        Cobol.move(f390_DFHCOMMAREA, f319_WS_COMM_AREA, CS);
        unpack_f319_WS_COMM_AREA();
        // MOVE WS-COMM-TERM TO WS-UCTRANS
        f1_WS_UCTRANS = Cobol.binary(BigDecimal.valueOf(f321_WS_COMM_TERM), 8, true, false, CS);
        // EXEC CICS SET TERMINAL(EIBTRMID) UCTRANST(WS-UCTRANS) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
        int[] term36 = task.planned("SET-TERMINAL", "-"); if (term36[0] == 0) term36 = task.setUctranst(Cobol.text(f397_EIBTRMID, CS).strip(), BigDecimal.valueOf(f1_WS_UCTRANS).intValue());
        Cobol.store(f421_EIBRESP, BigDecimal.valueOf(term36[0]), false, CS);
        Cobol.store(f422_EIBRESP2, BigDecimal.valueOf(term36[1]), false, CS);
        f4_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(term36[0]), 8, true, false, CS);
        f5_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(term36[1]), 8, true, false, CS);
        // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
        if (!(f4_WS_CICS_RESP == 0L)) {
            // INITIALIZE ABNDINFO-REC
            Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 12, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 20, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 24, 10, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 34, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 42, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 46, 8, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 81, 600, false), CS);
            // MOVE EIBRESP TO ABND-RESPCODE
            Cobol.move(f421_EIBRESP, f386_ABND_RESPCODE, CS);
            // MOVE EIBRESP2 TO ABND-RESP2CODE
            Cobol.move(f422_EIBRESP2, f387_ABND_RESP2CODE, CS);
            // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
            DetCics.putText(f380_ABND_APPLID, task.assignApplid(), CS);
            // MOVE EIBTASKN TO ABND-TASKNO-KEY
            Cobol.move(f396_EIBTASKN, f379_ABND_TASKNO_KEY, CS);
            // MOVE EIBTRNID TO ABND-TRANID
            Cobol.move(f395_EIBTRNID, f381_ABND_TRANID, CS);
            // PERFORM POPULATE-TIME-DATE
            perform(30, 32);
            // MOVE WS-ORIG-DATE TO ABND-DATE
            Cobol.move(f356_WS_ORIG_DATE, f382_ABND_DATE, CS);
            // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
            Cobol.string(f383_ABND_TIME, null, CS, Cobol.StringPart.size(f372_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f373_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f373_WS_TIME_NOW_GRP_MM));
            // MOVE WS-U-TIME TO ABND-UTIME-KEY
            Cobol.move(f355_WS_U_TIME, f378_ABND_UTIME_KEY, CS);
            // MOVE 'HBNK' TO ABND-CODE
            Cobol.move("HBNK", f384_ABND_CODE, CS);
            // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
            DetCics.putText(f385_ABND_PROGRAM, "BNK1CCS ", CS);
            // MOVE ZEROS TO ABND-SQLCODE
            Cobol.moveFigurative(Figurative.ZEROS, f388_ABND_SQLCODE, CS);
            // STRING 'RTD010 - SET TERMINAL UC FAIL ' DELIMITED BY SIZE, 'EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY SIZE,
            Cobol.string(f389_ABND_FREEFORM, null, CS, Cobol.StringPart.size("RTD010 - SET TERMINAL UC FAIL ", CS), Cobol.StringPart.size("EIBRESP=", CS), Cobol.StringPart.size(f386_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f387_ABND_RESP2CODE));
            // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
            Storage cw39 = Cobol.commarea(f376_ABNDINFO_REC, 681);
            AbndprocDfhcommarea ca38 = out_AbndprocDfhcommarea(Cobol.commarea(f376_ABNDINFO_REC, 681), 0);
            String lr37 = task.link(f375_WS_ABEND_PGM.strip(), ca38, 681, cw39.bytes);
            if ("NORMAL".equals(lr37)) {
                if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca38, cw39, 0); }
                Cobol.commareaBack(cw39, f376_ABNDINFO_REC);
            }
            String exit40 = task.abendExit();
            if (exit40 != null) return GOTO | paragraph(exit40);
            if (task.ended()) throw abended();
            Cobol.store(f421_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr37)), false, CS);
            Cobol.store(f422_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
            if (DetCics.resp(lr37) != 0) {
                int to = condition(DetCics.condition(DetCics.resp(lr37)));
                if (to >= 0) return GOTO | to;
            }
            // INITIALIZE WS-FAIL-INFO
            pack_f6_WS_FAIL_INFO();
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f6_WS_FAIL_INFO.storage(), f6_WS_FAIL_INFO.offset() + 9, 70, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f6_WS_FAIL_INFO.storage(), f6_WS_FAIL_INFO.offset() + 85, 10, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f6_WS_FAIL_INFO.storage(), f6_WS_FAIL_INFO.offset() + 102, 10, 0, false, false, false), CS);
            unpack_f6_WS_FAIL_INFO();
            // MOVE 'BNK1CCS - RTD010 - SET TERMINAL UC FAIL ' TO WS-CICS-FAIL-MSG
            f8_WS_CICS_FAIL_MSG = "BNK1CCS - RTD010 - SET TERMINAL UC FAIL                               ";
            // MOVE WS-CICS-RESP TO WS-CICS-RESP-DISP
            Cobol.move(BigDecimal.valueOf(f4_WS_CICS_RESP), f10_WS_CICS_RESP_DISP, CS);
            // MOVE WS-CICS-RESP2 TO WS-CICS-RESP2-DISP
            Cobol.move(BigDecimal.valueOf(f5_WS_CICS_RESP2), f12_WS_CICS_RESP2_DISP, CS);
            // PERFORM ABEND-THIS-TASK
            perform(27, 29);
        }
        return 20;
    }

    /** RTD999. */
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
            // EXEC CICS SEND MAP('BNK1CC') MAPSET('BNK1CCM') FROM(BNK1CCO) ERASE CURSOR RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
            java.util.Map<String, String> values41 = new java.util.LinkedHashMap<>();
            CicsTask.MapSubfields sub42 = new CicsTask.MapSubfields();
            values41.put("COMPANY", Cobol.text(f147_COMPANYO, CS));
            DetCics.subfields(sub42, "COMPANY", f25_COMPANYL, f28_COMPANYA, f142_COMPANYC, f144_COMPANYH, CS);
            values41.put("CUSTTIT", Cobol.text(f154_CUSTTITO, CS));
            DetCics.subfields(sub42, "CUSTTIT", f31_CUSTTITL, f34_CUSTTITA, f149_CUSTTITC, f151_CUSTTITH, CS);
            values41.put("CHRISTN", Cobol.text(f161_CHRISTNO, CS));
            DetCics.subfields(sub42, "CHRISTN", f37_CHRISTNL, f40_CHRISTNA, f156_CHRISTNC, f158_CHRISTNH, CS);
            values41.put("CUSTINS", Cobol.text(f168_CUSTINSO, CS));
            DetCics.subfields(sub42, "CUSTINS", f43_CUSTINSL, f46_CUSTINSA, f163_CUSTINSC, f165_CUSTINSH, CS);
            values41.put("CUSTSN", Cobol.text(f175_CUSTSNO, CS));
            DetCics.subfields(sub42, "CUSTSN", f49_CUSTSNL, f52_CUSTSNA, f170_CUSTSNC, f172_CUSTSNH, CS);
            values41.put("CUSTAD1", Cobol.text(f182_CUSTAD1O, CS));
            DetCics.subfields(sub42, "CUSTAD1", f55_CUSTAD1L, f58_CUSTAD1A, f177_CUSTAD1C, f179_CUSTAD1H, CS);
            values41.put("CUSTAD2", Cobol.text(f189_CUSTAD2O, CS));
            DetCics.subfields(sub42, "CUSTAD2", f61_CUSTAD2L, f64_CUSTAD2A, f184_CUSTAD2C, f186_CUSTAD2H, CS);
            values41.put("CUSTAD3", Cobol.text(f196_CUSTAD3O, CS));
            DetCics.subfields(sub42, "CUSTAD3", f67_CUSTAD3L, f70_CUSTAD3A, f191_CUSTAD3C, f193_CUSTAD3H, CS);
            values41.put("DOBDD", Cobol.text(f203_DOBDDO, CS));
            DetCics.subfields(sub42, "DOBDD", f73_DOBDDL, f76_DOBDDA, f198_DOBDDC, f200_DOBDDH, CS);
            values41.put("DOBMM", Cobol.text(f210_DOBMMO, CS));
            DetCics.subfields(sub42, "DOBMM", f79_DOBMML, f82_DOBMMA, f205_DOBMMC, f207_DOBMMH, CS);
            values41.put("DOBYY", Cobol.text(f217_DOBYYO, CS));
            DetCics.subfields(sub42, "DOBYY", f85_DOBYYL, f88_DOBYYA, f212_DOBYYC, f214_DOBYYH, CS);
            values41.put("SORTC", Cobol.text(f224_SORTCO, CS));
            DetCics.subfields(sub42, "SORTC", f91_SORTCL, f94_SORTCA, f219_SORTCC, f221_SORTCH, CS);
            values41.put("CUSTNO2", Cobol.text(f231_CUSTNO2O, CS));
            DetCics.subfields(sub42, "CUSTNO2", f97_CUSTNO2L, f100_CUSTNO2A, f226_CUSTNO2C, f228_CUSTNO2H, CS);
            values41.put("CREDSC", Cobol.text(f238_CREDSCO, CS));
            DetCics.subfields(sub42, "CREDSC", f103_CREDSCL, f106_CREDSCA, f233_CREDSCC, f235_CREDSCH, CS);
            values41.put("SCRDTDD", Cobol.text(f245_SCRDTDDO, CS));
            DetCics.subfields(sub42, "SCRDTDD", f109_SCRDTDDL, f112_SCRDTDDA, f240_SCRDTDDC, f242_SCRDTDDH, CS);
            values41.put("SCRDTMM", Cobol.text(f252_SCRDTMMO, CS));
            DetCics.subfields(sub42, "SCRDTMM", f115_SCRDTMML, f118_SCRDTMMA, f247_SCRDTMMC, f249_SCRDTMMH, CS);
            values41.put("SCRDTYY", Cobol.text(f259_SCRDTYYO, CS));
            DetCics.subfields(sub42, "SCRDTYY", f121_SCRDTYYL, f124_SCRDTYYA, f254_SCRDTYYC, f256_SCRDTYYH, CS);
            values41.put("MESSAGE", Cobol.text(f266_MESSAGEO, CS));
            DetCics.subfields(sub42, "MESSAGE", f127_MESSAGEL, f130_MESSAGEA, f261_MESSAGEC, f263_MESSAGEH, CS);
            values41.put("DUMMY", Cobol.text(f273_DUMMYO, CS));
            DetCics.subfields(sub42, "DUMMY", f133_DUMMYL, f136_DUMMYA, f268_DUMMYC, f270_DUMMYH, CS);
            Bnk1ccScreen screen43 = Bnk1ccScreen.fromValues(values41);
            int[] planned44 = task.planned("SEND-MAP", "BNK1CC");
            if (planned44[0] == 0) task.sendMap("BNK1CC", "BNK1CCM", screen43, sub42, "ERASE", "CURSOR");
            Cobol.store(f421_EIBRESP, BigDecimal.valueOf(planned44[0]), false, CS);
            Cobol.store(f422_EIBRESP2, BigDecimal.valueOf(planned44[1]), false, CS);
            f4_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(planned44[0]), 8, true, false, CS);
            f5_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(planned44[1]), 8, true, false, CS);
            // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
            if (!(f4_WS_CICS_RESP == 0L)) {
                // INITIALIZE ABNDINFO-REC
                Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 12, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 20, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 24, 10, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 34, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 42, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 46, 8, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 81, 600, false), CS);
                // MOVE EIBRESP TO ABND-RESPCODE
                Cobol.move(f421_EIBRESP, f386_ABND_RESPCODE, CS);
                // MOVE EIBRESP2 TO ABND-RESP2CODE
                Cobol.move(f422_EIBRESP2, f387_ABND_RESP2CODE, CS);
                // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
                DetCics.putText(f380_ABND_APPLID, task.assignApplid(), CS);
                // MOVE EIBTASKN TO ABND-TASKNO-KEY
                Cobol.move(f396_EIBTASKN, f379_ABND_TASKNO_KEY, CS);
                // MOVE EIBTRNID TO ABND-TRANID
                Cobol.move(f395_EIBTRNID, f381_ABND_TRANID, CS);
                // PERFORM POPULATE-TIME-DATE
                perform(30, 32);
                // MOVE WS-ORIG-DATE TO ABND-DATE
                Cobol.move(f356_WS_ORIG_DATE, f382_ABND_DATE, CS);
                // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
                Cobol.string(f383_ABND_TIME, null, CS, Cobol.StringPart.size(f372_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f373_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f373_WS_TIME_NOW_GRP_MM));
                // MOVE WS-U-TIME TO ABND-UTIME-KEY
                Cobol.move(f355_WS_U_TIME, f378_ABND_UTIME_KEY, CS);
                // MOVE 'HBNK' TO ABND-CODE
                Cobol.move("HBNK", f384_ABND_CODE, CS);
                // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
                DetCics.putText(f385_ABND_PROGRAM, "BNK1CCS ", CS);
                // MOVE ZEROS TO ABND-SQLCODE
                Cobol.moveFigurative(Figurative.ZEROS, f388_ABND_SQLCODE, CS);
                // STRING 'SM010 - SEND MAP ERASE FAIL ' DELIMITED BY SIZE, 'EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY SIZE, A
                Cobol.string(f389_ABND_FREEFORM, null, CS, Cobol.StringPart.size("SM010 - SEND MAP ERASE FAIL ", CS), Cobol.StringPart.size("EIBRESP=", CS), Cobol.StringPart.size(f386_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f387_ABND_RESP2CODE));
                // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
                Storage cw47 = Cobol.commarea(f376_ABNDINFO_REC, 681);
                AbndprocDfhcommarea ca46 = out_AbndprocDfhcommarea(Cobol.commarea(f376_ABNDINFO_REC, 681), 0);
                String lr45 = task.link(f375_WS_ABEND_PGM.strip(), ca46, 681, cw47.bytes);
                if ("NORMAL".equals(lr45)) {
                    if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca46, cw47, 0); }
                    Cobol.commareaBack(cw47, f376_ABNDINFO_REC);
                }
                String exit48 = task.abendExit();
                if (exit48 != null) return GOTO | paragraph(exit48);
                if (task.ended()) throw abended();
                Cobol.store(f421_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr45)), false, CS);
                Cobol.store(f422_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
                if (DetCics.resp(lr45) != 0) {
                    int to = condition(DetCics.condition(DetCics.resp(lr45)));
                    if (to >= 0) return GOTO | to;
                }
                // INITIALIZE WS-FAIL-INFO
                pack_f6_WS_FAIL_INFO();
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f6_WS_FAIL_INFO.storage(), f6_WS_FAIL_INFO.offset() + 9, 70, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f6_WS_FAIL_INFO.storage(), f6_WS_FAIL_INFO.offset() + 85, 10, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f6_WS_FAIL_INFO.storage(), f6_WS_FAIL_INFO.offset() + 102, 10, 0, false, false, false), CS);
                unpack_f6_WS_FAIL_INFO();
                // MOVE 'BNK1CCS - SM010 - SEND MAP ERASE FAIL ' TO WS-CICS-FAIL-MSG
                f8_WS_CICS_FAIL_MSG = "BNK1CCS - SM010 - SEND MAP ERASE FAIL                                 ";
                // MOVE WS-CICS-RESP TO WS-CICS-RESP-DISP
                Cobol.move(BigDecimal.valueOf(f4_WS_CICS_RESP), f10_WS_CICS_RESP_DISP, CS);
                // MOVE WS-CICS-RESP2 TO WS-CICS-RESP2-DISP
                Cobol.move(BigDecimal.valueOf(f5_WS_CICS_RESP2), f12_WS_CICS_RESP2_DISP, CS);
                // PERFORM RESTORE-TERM-DEF
                perform(18, 20);
                // PERFORM ABEND-THIS-TASK
                perform(27, 29);
            }
            // GO TO SM999
            if (true) return GOTO | 23;
        }
        // IF SEND-DATAONLY
        if (isSendDataonly()) {
            // EXEC CICS SEND MAP('BNK1CC') MAPSET('BNK1CCM') FROM(BNK1CCO) DATAONLY CURSOR RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
            java.util.Map<String, String> values49 = new java.util.LinkedHashMap<>();
            CicsTask.MapSubfields sub50 = new CicsTask.MapSubfields();
            values49.put("COMPANY", Cobol.text(f147_COMPANYO, CS));
            DetCics.subfields(sub50, "COMPANY", f25_COMPANYL, f28_COMPANYA, f142_COMPANYC, f144_COMPANYH, CS);
            values49.put("CUSTTIT", Cobol.text(f154_CUSTTITO, CS));
            DetCics.subfields(sub50, "CUSTTIT", f31_CUSTTITL, f34_CUSTTITA, f149_CUSTTITC, f151_CUSTTITH, CS);
            values49.put("CHRISTN", Cobol.text(f161_CHRISTNO, CS));
            DetCics.subfields(sub50, "CHRISTN", f37_CHRISTNL, f40_CHRISTNA, f156_CHRISTNC, f158_CHRISTNH, CS);
            values49.put("CUSTINS", Cobol.text(f168_CUSTINSO, CS));
            DetCics.subfields(sub50, "CUSTINS", f43_CUSTINSL, f46_CUSTINSA, f163_CUSTINSC, f165_CUSTINSH, CS);
            values49.put("CUSTSN", Cobol.text(f175_CUSTSNO, CS));
            DetCics.subfields(sub50, "CUSTSN", f49_CUSTSNL, f52_CUSTSNA, f170_CUSTSNC, f172_CUSTSNH, CS);
            values49.put("CUSTAD1", Cobol.text(f182_CUSTAD1O, CS));
            DetCics.subfields(sub50, "CUSTAD1", f55_CUSTAD1L, f58_CUSTAD1A, f177_CUSTAD1C, f179_CUSTAD1H, CS);
            values49.put("CUSTAD2", Cobol.text(f189_CUSTAD2O, CS));
            DetCics.subfields(sub50, "CUSTAD2", f61_CUSTAD2L, f64_CUSTAD2A, f184_CUSTAD2C, f186_CUSTAD2H, CS);
            values49.put("CUSTAD3", Cobol.text(f196_CUSTAD3O, CS));
            DetCics.subfields(sub50, "CUSTAD3", f67_CUSTAD3L, f70_CUSTAD3A, f191_CUSTAD3C, f193_CUSTAD3H, CS);
            values49.put("DOBDD", Cobol.text(f203_DOBDDO, CS));
            DetCics.subfields(sub50, "DOBDD", f73_DOBDDL, f76_DOBDDA, f198_DOBDDC, f200_DOBDDH, CS);
            values49.put("DOBMM", Cobol.text(f210_DOBMMO, CS));
            DetCics.subfields(sub50, "DOBMM", f79_DOBMML, f82_DOBMMA, f205_DOBMMC, f207_DOBMMH, CS);
            values49.put("DOBYY", Cobol.text(f217_DOBYYO, CS));
            DetCics.subfields(sub50, "DOBYY", f85_DOBYYL, f88_DOBYYA, f212_DOBYYC, f214_DOBYYH, CS);
            values49.put("SORTC", Cobol.text(f224_SORTCO, CS));
            DetCics.subfields(sub50, "SORTC", f91_SORTCL, f94_SORTCA, f219_SORTCC, f221_SORTCH, CS);
            values49.put("CUSTNO2", Cobol.text(f231_CUSTNO2O, CS));
            DetCics.subfields(sub50, "CUSTNO2", f97_CUSTNO2L, f100_CUSTNO2A, f226_CUSTNO2C, f228_CUSTNO2H, CS);
            values49.put("CREDSC", Cobol.text(f238_CREDSCO, CS));
            DetCics.subfields(sub50, "CREDSC", f103_CREDSCL, f106_CREDSCA, f233_CREDSCC, f235_CREDSCH, CS);
            values49.put("SCRDTDD", Cobol.text(f245_SCRDTDDO, CS));
            DetCics.subfields(sub50, "SCRDTDD", f109_SCRDTDDL, f112_SCRDTDDA, f240_SCRDTDDC, f242_SCRDTDDH, CS);
            values49.put("SCRDTMM", Cobol.text(f252_SCRDTMMO, CS));
            DetCics.subfields(sub50, "SCRDTMM", f115_SCRDTMML, f118_SCRDTMMA, f247_SCRDTMMC, f249_SCRDTMMH, CS);
            values49.put("SCRDTYY", Cobol.text(f259_SCRDTYYO, CS));
            DetCics.subfields(sub50, "SCRDTYY", f121_SCRDTYYL, f124_SCRDTYYA, f254_SCRDTYYC, f256_SCRDTYYH, CS);
            values49.put("MESSAGE", Cobol.text(f266_MESSAGEO, CS));
            DetCics.subfields(sub50, "MESSAGE", f127_MESSAGEL, f130_MESSAGEA, f261_MESSAGEC, f263_MESSAGEH, CS);
            values49.put("DUMMY", Cobol.text(f273_DUMMYO, CS));
            DetCics.subfields(sub50, "DUMMY", f133_DUMMYL, f136_DUMMYA, f268_DUMMYC, f270_DUMMYH, CS);
            Bnk1ccScreen screen51 = Bnk1ccScreen.fromValues(values49);
            int[] planned52 = task.planned("SEND-MAP", "BNK1CC");
            if (planned52[0] == 0) task.sendMap("BNK1CC", "BNK1CCM", screen51, sub50, "CURSOR", "DATAONLY");
            Cobol.store(f421_EIBRESP, BigDecimal.valueOf(planned52[0]), false, CS);
            Cobol.store(f422_EIBRESP2, BigDecimal.valueOf(planned52[1]), false, CS);
            f4_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(planned52[0]), 8, true, false, CS);
            f5_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(planned52[1]), 8, true, false, CS);
            // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
            if (!(f4_WS_CICS_RESP == 0L)) {
                // INITIALIZE ABNDINFO-REC
                Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 12, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 20, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 24, 10, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 34, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 42, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 46, 8, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 81, 600, false), CS);
                // MOVE EIBRESP TO ABND-RESPCODE
                Cobol.move(f421_EIBRESP, f386_ABND_RESPCODE, CS);
                // MOVE EIBRESP2 TO ABND-RESP2CODE
                Cobol.move(f422_EIBRESP2, f387_ABND_RESP2CODE, CS);
                // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
                DetCics.putText(f380_ABND_APPLID, task.assignApplid(), CS);
                // MOVE EIBTASKN TO ABND-TASKNO-KEY
                Cobol.move(f396_EIBTASKN, f379_ABND_TASKNO_KEY, CS);
                // MOVE EIBTRNID TO ABND-TRANID
                Cobol.move(f395_EIBTRNID, f381_ABND_TRANID, CS);
                // PERFORM POPULATE-TIME-DATE
                perform(30, 32);
                // MOVE WS-ORIG-DATE TO ABND-DATE
                Cobol.move(f356_WS_ORIG_DATE, f382_ABND_DATE, CS);
                // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
                Cobol.string(f383_ABND_TIME, null, CS, Cobol.StringPart.size(f372_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f373_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f373_WS_TIME_NOW_GRP_MM));
                // MOVE WS-U-TIME TO ABND-UTIME-KEY
                Cobol.move(f355_WS_U_TIME, f378_ABND_UTIME_KEY, CS);
                // MOVE 'HBNK' TO ABND-CODE
                Cobol.move("HBNK", f384_ABND_CODE, CS);
                // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
                DetCics.putText(f385_ABND_PROGRAM, "BNK1CCS ", CS);
                // MOVE ZEROS TO ABND-SQLCODE
                Cobol.moveFigurative(Figurative.ZEROS, f388_ABND_SQLCODE, CS);
                // STRING 'SM010 - SEND MAP DATAONLY FAIL ' DELIMITED BY SIZE, 'EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY SIZE
                Cobol.string(f389_ABND_FREEFORM, null, CS, Cobol.StringPart.size("SM010 - SEND MAP DATAONLY FAIL ", CS), Cobol.StringPart.size("EIBRESP=", CS), Cobol.StringPart.size(f386_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f387_ABND_RESP2CODE));
                // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
                Storage cw55 = Cobol.commarea(f376_ABNDINFO_REC, 681);
                AbndprocDfhcommarea ca54 = out_AbndprocDfhcommarea(Cobol.commarea(f376_ABNDINFO_REC, 681), 0);
                String lr53 = task.link(f375_WS_ABEND_PGM.strip(), ca54, 681, cw55.bytes);
                if ("NORMAL".equals(lr53)) {
                    if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca54, cw55, 0); }
                    Cobol.commareaBack(cw55, f376_ABNDINFO_REC);
                }
                String exit56 = task.abendExit();
                if (exit56 != null) return GOTO | paragraph(exit56);
                if (task.ended()) throw abended();
                Cobol.store(f421_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr53)), false, CS);
                Cobol.store(f422_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
                if (DetCics.resp(lr53) != 0) {
                    int to = condition(DetCics.condition(DetCics.resp(lr53)));
                    if (to >= 0) return GOTO | to;
                }
                // INITIALIZE WS-FAIL-INFO
                pack_f6_WS_FAIL_INFO();
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f6_WS_FAIL_INFO.storage(), f6_WS_FAIL_INFO.offset() + 9, 70, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f6_WS_FAIL_INFO.storage(), f6_WS_FAIL_INFO.offset() + 85, 10, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f6_WS_FAIL_INFO.storage(), f6_WS_FAIL_INFO.offset() + 102, 10, 0, false, false, false), CS);
                unpack_f6_WS_FAIL_INFO();
                // MOVE 'BNK1CCS - SM010 - SEND MAP DATAONLY FAIL ' TO WS-CICS-FAIL-MSG
                f8_WS_CICS_FAIL_MSG = "BNK1CCS - SM010 - SEND MAP DATAONLY FAIL                              ";
                // MOVE WS-CICS-RESP TO WS-CICS-RESP-DISP
                Cobol.move(BigDecimal.valueOf(f4_WS_CICS_RESP), f10_WS_CICS_RESP_DISP, CS);
                // MOVE WS-CICS-RESP2 TO WS-CICS-RESP2-DISP
                Cobol.move(BigDecimal.valueOf(f5_WS_CICS_RESP2), f12_WS_CICS_RESP2_DISP, CS);
                // PERFORM RESTORE-TERM-DEF
                perform(18, 20);
                // PERFORM ABEND-THIS-TASK
                perform(27, 29);
            }
            // GO TO SM999
            if (true) return GOTO | 23;
        }
        // IF SEND-DATAONLY-ALARM
        if (isSendDataonlyAlarm()) {
            // EXEC CICS SEND MAP('BNK1CC') MAPSET('BNK1CCM') FROM(BNK1CCO) ALARM DATAONLY CURSOR RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
            java.util.Map<String, String> values57 = new java.util.LinkedHashMap<>();
            CicsTask.MapSubfields sub58 = new CicsTask.MapSubfields();
            values57.put("COMPANY", Cobol.text(f147_COMPANYO, CS));
            DetCics.subfields(sub58, "COMPANY", f25_COMPANYL, f28_COMPANYA, f142_COMPANYC, f144_COMPANYH, CS);
            values57.put("CUSTTIT", Cobol.text(f154_CUSTTITO, CS));
            DetCics.subfields(sub58, "CUSTTIT", f31_CUSTTITL, f34_CUSTTITA, f149_CUSTTITC, f151_CUSTTITH, CS);
            values57.put("CHRISTN", Cobol.text(f161_CHRISTNO, CS));
            DetCics.subfields(sub58, "CHRISTN", f37_CHRISTNL, f40_CHRISTNA, f156_CHRISTNC, f158_CHRISTNH, CS);
            values57.put("CUSTINS", Cobol.text(f168_CUSTINSO, CS));
            DetCics.subfields(sub58, "CUSTINS", f43_CUSTINSL, f46_CUSTINSA, f163_CUSTINSC, f165_CUSTINSH, CS);
            values57.put("CUSTSN", Cobol.text(f175_CUSTSNO, CS));
            DetCics.subfields(sub58, "CUSTSN", f49_CUSTSNL, f52_CUSTSNA, f170_CUSTSNC, f172_CUSTSNH, CS);
            values57.put("CUSTAD1", Cobol.text(f182_CUSTAD1O, CS));
            DetCics.subfields(sub58, "CUSTAD1", f55_CUSTAD1L, f58_CUSTAD1A, f177_CUSTAD1C, f179_CUSTAD1H, CS);
            values57.put("CUSTAD2", Cobol.text(f189_CUSTAD2O, CS));
            DetCics.subfields(sub58, "CUSTAD2", f61_CUSTAD2L, f64_CUSTAD2A, f184_CUSTAD2C, f186_CUSTAD2H, CS);
            values57.put("CUSTAD3", Cobol.text(f196_CUSTAD3O, CS));
            DetCics.subfields(sub58, "CUSTAD3", f67_CUSTAD3L, f70_CUSTAD3A, f191_CUSTAD3C, f193_CUSTAD3H, CS);
            values57.put("DOBDD", Cobol.text(f203_DOBDDO, CS));
            DetCics.subfields(sub58, "DOBDD", f73_DOBDDL, f76_DOBDDA, f198_DOBDDC, f200_DOBDDH, CS);
            values57.put("DOBMM", Cobol.text(f210_DOBMMO, CS));
            DetCics.subfields(sub58, "DOBMM", f79_DOBMML, f82_DOBMMA, f205_DOBMMC, f207_DOBMMH, CS);
            values57.put("DOBYY", Cobol.text(f217_DOBYYO, CS));
            DetCics.subfields(sub58, "DOBYY", f85_DOBYYL, f88_DOBYYA, f212_DOBYYC, f214_DOBYYH, CS);
            values57.put("SORTC", Cobol.text(f224_SORTCO, CS));
            DetCics.subfields(sub58, "SORTC", f91_SORTCL, f94_SORTCA, f219_SORTCC, f221_SORTCH, CS);
            values57.put("CUSTNO2", Cobol.text(f231_CUSTNO2O, CS));
            DetCics.subfields(sub58, "CUSTNO2", f97_CUSTNO2L, f100_CUSTNO2A, f226_CUSTNO2C, f228_CUSTNO2H, CS);
            values57.put("CREDSC", Cobol.text(f238_CREDSCO, CS));
            DetCics.subfields(sub58, "CREDSC", f103_CREDSCL, f106_CREDSCA, f233_CREDSCC, f235_CREDSCH, CS);
            values57.put("SCRDTDD", Cobol.text(f245_SCRDTDDO, CS));
            DetCics.subfields(sub58, "SCRDTDD", f109_SCRDTDDL, f112_SCRDTDDA, f240_SCRDTDDC, f242_SCRDTDDH, CS);
            values57.put("SCRDTMM", Cobol.text(f252_SCRDTMMO, CS));
            DetCics.subfields(sub58, "SCRDTMM", f115_SCRDTMML, f118_SCRDTMMA, f247_SCRDTMMC, f249_SCRDTMMH, CS);
            values57.put("SCRDTYY", Cobol.text(f259_SCRDTYYO, CS));
            DetCics.subfields(sub58, "SCRDTYY", f121_SCRDTYYL, f124_SCRDTYYA, f254_SCRDTYYC, f256_SCRDTYYH, CS);
            values57.put("MESSAGE", Cobol.text(f266_MESSAGEO, CS));
            DetCics.subfields(sub58, "MESSAGE", f127_MESSAGEL, f130_MESSAGEA, f261_MESSAGEC, f263_MESSAGEH, CS);
            values57.put("DUMMY", Cobol.text(f273_DUMMYO, CS));
            DetCics.subfields(sub58, "DUMMY", f133_DUMMYL, f136_DUMMYA, f268_DUMMYC, f270_DUMMYH, CS);
            Bnk1ccScreen screen59 = Bnk1ccScreen.fromValues(values57);
            int[] planned60 = task.planned("SEND-MAP", "BNK1CC");
            if (planned60[0] == 0) task.sendMap("BNK1CC", "BNK1CCM", screen59, sub58, "ALARM", "CURSOR", "DATAONLY");
            Cobol.store(f421_EIBRESP, BigDecimal.valueOf(planned60[0]), false, CS);
            Cobol.store(f422_EIBRESP2, BigDecimal.valueOf(planned60[1]), false, CS);
            f4_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(planned60[0]), 8, true, false, CS);
            f5_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(planned60[1]), 8, true, false, CS);
            // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
            if (!(f4_WS_CICS_RESP == 0L)) {
                // INITIALIZE ABNDINFO-REC
                Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 12, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 20, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 24, 10, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 34, 8, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 42, 4, false), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 46, 8, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 81, 600, false), CS);
                // MOVE EIBRESP TO ABND-RESPCODE
                Cobol.move(f421_EIBRESP, f386_ABND_RESPCODE, CS);
                // MOVE EIBRESP2 TO ABND-RESP2CODE
                Cobol.move(f422_EIBRESP2, f387_ABND_RESP2CODE, CS);
                // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
                DetCics.putText(f380_ABND_APPLID, task.assignApplid(), CS);
                // MOVE EIBTASKN TO ABND-TASKNO-KEY
                Cobol.move(f396_EIBTASKN, f379_ABND_TASKNO_KEY, CS);
                // MOVE EIBTRNID TO ABND-TRANID
                Cobol.move(f395_EIBTRNID, f381_ABND_TRANID, CS);
                // PERFORM POPULATE-TIME-DATE
                perform(30, 32);
                // MOVE WS-ORIG-DATE TO ABND-DATE
                Cobol.move(f356_WS_ORIG_DATE, f382_ABND_DATE, CS);
                // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
                Cobol.string(f383_ABND_TIME, null, CS, Cobol.StringPart.size(f372_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f373_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f373_WS_TIME_NOW_GRP_MM));
                // MOVE WS-U-TIME TO ABND-UTIME-KEY
                Cobol.move(f355_WS_U_TIME, f378_ABND_UTIME_KEY, CS);
                // MOVE 'HBNK' TO ABND-CODE
                Cobol.move("HBNK", f384_ABND_CODE, CS);
                // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
                DetCics.putText(f385_ABND_PROGRAM, "BNK1CCS ", CS);
                // MOVE ZEROS TO ABND-SQLCODE
                Cobol.moveFigurative(Figurative.ZEROS, f388_ABND_SQLCODE, CS);
                // STRING 'SM010 - SEND MAP DATAONLY ALARM FAIL ' DELIMITED BY SIZE, 'EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED B
                Cobol.string(f389_ABND_FREEFORM, null, CS, Cobol.StringPart.size("SM010 - SEND MAP DATAONLY ALARM FAIL ", CS), Cobol.StringPart.size("EIBRESP=", CS), Cobol.StringPart.size(f386_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f387_ABND_RESP2CODE));
                // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
                Storage cw63 = Cobol.commarea(f376_ABNDINFO_REC, 681);
                AbndprocDfhcommarea ca62 = out_AbndprocDfhcommarea(Cobol.commarea(f376_ABNDINFO_REC, 681), 0);
                String lr61 = task.link(f375_WS_ABEND_PGM.strip(), ca62, 681, cw63.bytes);
                if ("NORMAL".equals(lr61)) {
                    if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca62, cw63, 0); }
                    Cobol.commareaBack(cw63, f376_ABNDINFO_REC);
                }
                String exit64 = task.abendExit();
                if (exit64 != null) return GOTO | paragraph(exit64);
                if (task.ended()) throw abended();
                Cobol.store(f421_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr61)), false, CS);
                Cobol.store(f422_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
                if (DetCics.resp(lr61) != 0) {
                    int to = condition(DetCics.condition(DetCics.resp(lr61)));
                    if (to >= 0) return GOTO | to;
                }
                // INITIALIZE WS-FAIL-INFO
                pack_f6_WS_FAIL_INFO();
                Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f6_WS_FAIL_INFO.storage(), f6_WS_FAIL_INFO.offset() + 9, 70, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f6_WS_FAIL_INFO.storage(), f6_WS_FAIL_INFO.offset() + 85, 10, 0, false, false, false), CS);
                Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f6_WS_FAIL_INFO.storage(), f6_WS_FAIL_INFO.offset() + 102, 10, 0, false, false, false), CS);
                unpack_f6_WS_FAIL_INFO();
                // MOVE 'BNK1CCS - SM010 - SEND MAP DATAONLY ALARM FAIL ' TO WS-CICS-FAIL-MSG
                f8_WS_CICS_FAIL_MSG = "BNK1CCS - SM010 - SEND MAP DATAONLY ALARM FAIL                        ";
                // MOVE WS-CICS-RESP TO WS-CICS-RESP-DISP
                Cobol.move(BigDecimal.valueOf(f4_WS_CICS_RESP), f10_WS_CICS_RESP_DISP, CS);
                // MOVE WS-CICS-RESP2 TO WS-CICS-RESP2-DISP
                Cobol.move(BigDecimal.valueOf(f5_WS_CICS_RESP2), f12_WS_CICS_RESP2_DISP, CS);
                // PERFORM RESTORE-TERM-DEF
                perform(18, 20);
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
        String text65 = Cobol.text(f20_END_OF_SESSION_MESSAGE, CS);
        int[] planned66 = task.planned("SEND-TEXT", "-");
        if (planned66[0] == 0) task.sendText(text65.substring(0, Math.min(text65.length(), 13)), 13, "ERASE", "FREEKB");
        Cobol.store(f421_EIBRESP, BigDecimal.valueOf(planned66[0]), false, CS);
        Cobol.store(f422_EIBRESP2, BigDecimal.valueOf(planned66[1]), false, CS);
        f4_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(planned66[0]), 8, true, false, CS);
        f5_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(planned66[1]), 8, true, false, CS);
        // IF WS-CICS-RESP NOT = DFHRESP(NORMAL)
        if (!(f4_WS_CICS_RESP == 0L)) {
            // INITIALIZE ABNDINFO-REC
            Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 0, 15, 0, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 8, 4, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 12, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 20, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 24, 10, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 34, 8, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 42, 4, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 46, 8, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 54, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 63, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 72, 8, 0, true, true, true), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f376_ABNDINFO_REC.storage(), f376_ABNDINFO_REC.offset() + 81, 600, false), CS);
            // MOVE EIBRESP TO ABND-RESPCODE
            Cobol.move(f421_EIBRESP, f386_ABND_RESPCODE, CS);
            // MOVE EIBRESP2 TO ABND-RESP2CODE
            Cobol.move(f422_EIBRESP2, f387_ABND_RESP2CODE, CS);
            // EXEC CICS ASSIGN APPLID(ABND-APPLID) END-EXEC
            DetCics.putText(f380_ABND_APPLID, task.assignApplid(), CS);
            // MOVE EIBTASKN TO ABND-TASKNO-KEY
            Cobol.move(f396_EIBTASKN, f379_ABND_TASKNO_KEY, CS);
            // MOVE EIBTRNID TO ABND-TRANID
            Cobol.move(f395_EIBTRNID, f381_ABND_TRANID, CS);
            // PERFORM POPULATE-TIME-DATE
            perform(30, 32);
            // MOVE WS-ORIG-DATE TO ABND-DATE
            Cobol.move(f356_WS_ORIG_DATE, f382_ABND_DATE, CS);
            // STRING WS-TIME-NOW-GRP-HH DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DELIMITED BY SIZE, ':' DELIMITED BY SIZE, WS-TIME-NOW-GRP-MM DE
            Cobol.string(f383_ABND_TIME, null, CS, Cobol.StringPart.size(f372_WS_TIME_NOW_GRP_HH), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f373_WS_TIME_NOW_GRP_MM), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(f373_WS_TIME_NOW_GRP_MM));
            // MOVE WS-U-TIME TO ABND-UTIME-KEY
            Cobol.move(f355_WS_U_TIME, f378_ABND_UTIME_KEY, CS);
            // MOVE 'HBNK' TO ABND-CODE
            Cobol.move("HBNK", f384_ABND_CODE, CS);
            // EXEC CICS ASSIGN PROGRAM(ABND-PROGRAM) END-EXEC
            DetCics.putText(f385_ABND_PROGRAM, "BNK1CCS ", CS);
            // MOVE ZEROS TO ABND-SQLCODE
            Cobol.moveFigurative(Figurative.ZEROS, f388_ABND_SQLCODE, CS);
            // STRING 'STM010 - SEND TEXT FAIL' DELIMITED BY SIZE, 'EIBRESP=' DELIMITED BY SIZE, ABND-RESPCODE DELIMITED BY SIZE, ' RESP2=' DELIMITED BY SIZE, ABND-R
            Cobol.string(f389_ABND_FREEFORM, null, CS, Cobol.StringPart.size("STM010 - SEND TEXT FAIL", CS), Cobol.StringPart.size("EIBRESP=", CS), Cobol.StringPart.size(f386_ABND_RESPCODE), Cobol.StringPart.size(" RESP2=", CS), Cobol.StringPart.size(f387_ABND_RESP2CODE));
            // EXEC CICS LINK PROGRAM(WS-ABEND-PGM) COMMAREA(ABNDINFO-REC) END-EXEC
            Storage cw69 = Cobol.commarea(f376_ABNDINFO_REC, 681);
            AbndprocDfhcommarea ca68 = out_AbndprocDfhcommarea(Cobol.commarea(f376_ABNDINFO_REC, 681), 0);
            String lr67 = task.link(f375_WS_ABEND_PGM.strip(), ca68, 681, cw69.bytes);
            if ("NORMAL".equals(lr67)) {
                if (!task.linkAreaBack()) { in_AbndprocDfhcommarea(ca68, cw69, 0); }
                Cobol.commareaBack(cw69, f376_ABNDINFO_REC);
            }
            String exit70 = task.abendExit();
            if (exit70 != null) return GOTO | paragraph(exit70);
            if (task.ended()) throw abended();
            Cobol.store(f421_EIBRESP, BigDecimal.valueOf(DetCics.resp(lr67)), false, CS);
            Cobol.store(f422_EIBRESP2, BigDecimal.valueOf(task.transferResp2()), false, CS);
            if (DetCics.resp(lr67) != 0) {
                int to = condition(DetCics.condition(DetCics.resp(lr67)));
                if (to >= 0) return GOTO | to;
            }
            // INITIALIZE WS-FAIL-INFO
            pack_f6_WS_FAIL_INFO();
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f6_WS_FAIL_INFO.storage(), f6_WS_FAIL_INFO.offset() + 9, 70, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f6_WS_FAIL_INFO.storage(), f6_WS_FAIL_INFO.offset() + 85, 10, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f6_WS_FAIL_INFO.storage(), f6_WS_FAIL_INFO.offset() + 102, 10, 0, false, false, false), CS);
            unpack_f6_WS_FAIL_INFO();
            // MOVE 'BNK1CCS - STM010 - SEND TEXT FAIL' TO WS-CICS-FAIL-MSG
            f8_WS_CICS_FAIL_MSG = "BNK1CCS - STM010 - SEND TEXT FAIL                                     ";
            // MOVE WS-CICS-RESP TO WS-CICS-RESP-DISP
            Cobol.move(BigDecimal.valueOf(f4_WS_CICS_RESP), f10_WS_CICS_RESP_DISP, CS);
            // MOVE WS-CICS-RESP2 TO WS-CICS-RESP2-DISP
            Cobol.move(BigDecimal.valueOf(f5_WS_CICS_RESP2), f12_WS_CICS_RESP2_DISP, CS);
            // PERFORM RESTORE-TERM-DEF
            perform(18, 20);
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
        // MOVE DFHCOMMAREA TO WS-COMM-AREA
        pack_f319_WS_COMM_AREA();
        Cobol.move(f390_DFHCOMMAREA, f319_WS_COMM_AREA, CS);
        unpack_f319_WS_COMM_AREA();
        // MOVE WS-COMM-TERM TO WS-UCTRANS
        f1_WS_UCTRANS = Cobol.binary(BigDecimal.valueOf(f321_WS_COMM_TERM), 8, true, false, CS);
        // EXEC CICS SET TERMINAL(EIBTRMID) UCTRANST(WS-UCTRANS) RESP(WS-CICS-RESP) RESP2(WS-CICS-RESP2) END-EXEC
        int[] term71 = task.planned("SET-TERMINAL", "-"); if (term71[0] == 0) term71 = task.setUctranst(Cobol.text(f397_EIBTRMID, CS).strip(), BigDecimal.valueOf(f1_WS_UCTRANS).intValue());
        Cobol.store(f421_EIBRESP, BigDecimal.valueOf(term71[0]), false, CS);
        Cobol.store(f422_EIBRESP2, BigDecimal.valueOf(term71[1]), false, CS);
        f4_WS_CICS_RESP = Cobol.binary(BigDecimal.valueOf(term71[0]), 8, true, false, CS);
        f5_WS_CICS_RESP2 = Cobol.binary(BigDecimal.valueOf(term71[1]), 8, true, false, CS);
        // DISPLAY WS-FAIL-INFO
        pack_f6_WS_FAIL_INFO();
        Sysout.display(Cobol.displayText(f6_WS_FAIL_INFO, CS));
        unpack_f6_WS_FAIL_INFO();
        // EXEC CICS ABEND ABCODE('HBNK') NODUMP CANCEL END-EXEC
        String exit72 = task.abendCancel("HBNK".strip());
        if (exit72 == null) throw abended();
        if (true) return GOTO | paragraph(exit72);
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

    /** PTD10. */
    private int p31() {
        // EXEC CICS ASKTIME ABSTIME(WS-U-TIME) END-EXEC
        Cobol.store(f355_WS_U_TIME, BigDecimal.valueOf(task.asktime()), false, CS);
        // EXEC CICS FORMATTIME ABSTIME(WS-U-TIME) DDMMYYYY(WS-ORIG-DATE) TIME(WS-TIME-NOW) DATESEP END-EXEC
        Cobol.move(CicsTask.formatDate(Cobol.num(f355_WS_U_TIME, CS).longValue(), "DDMMYYYY", "/"), f356_WS_ORIG_DATE, CS);
        Cobol.move(CicsTask.formatTime(Cobol.num(f355_WS_U_TIME, CS).longValue(), ""), f370_WS_TIME_NOW, CS);
        return 32;
    }

    /** PTD999. */
    private int p32() {
        // EXIT
        return 33;
    }

    /** HANDLE-ABEND. */
    private int p33() {

        return 34;
    }

    /** HA010. */
    private int p34() {
        // PERFORM RESTORE-TERM-DEF
        perform(18, 20);
        // EXEC CICS ASSIGN ABCODE(WS-ABCODE) END-EXEC
        DetCics.putText(f332_WS_ABCODE, task.abcode(), CS);
        // EXEC CICS HANDLE ABEND CANCEL END-EXEC
        task.handleAbendCancel();
        // EXEC CICS ABEND ABCODE(WS-ABCODE) NODUMP END-EXEC
        String exit73 = task.abend(Cobol.text(f332_WS_ABCODE, CS).strip());
        if (exit73 == null) throw abended();
        if (true) return GOTO | paragraph(exit73);
        return 35;
    }

    /** HA999. */
    private int p35() {
        // EXIT
        return 36;
    }

    /** 88 VALID-DATA of VALID-DATA-SW. */
    private boolean isValidData() { return f15_VALID_DATA_SW.equals("Y"); }

    /** 88 SEND-ERASE of SEND-FLAG. */
    private boolean isSendErase() { return f17_SEND_FLAG.equals("1"); }

    /** 88 SEND-DATAONLY of SEND-FLAG. */
    private boolean isSendDataonly() { return f17_SEND_FLAG.equals("2"); }

    /** 88 SEND-DATAONLY-ALARM of SEND-FLAG. */
    private boolean isSendDataonlyAlarm() { return f17_SEND_FLAG.equals("3"); }

}
