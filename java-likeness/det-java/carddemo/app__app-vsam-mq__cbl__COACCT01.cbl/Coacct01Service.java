// gitgalaxy-det-port: COBOL COACCT01 (COACCT01.cbl), translated by rule, statement for statement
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
import com.gitgalaxy.modernized.repository.vsam.AccountRecordRepository;
import java.math.BigDecimal;
import java.nio.charset.Charset;
import java.util.Base64;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * COACCT01: a deterministic port (gitgalaxy/tools/cobol_to_java/det). Storage is the program's own bytes;
 * each statement is the runtime's (cobolrt) rule for it; untranslated statements throw Hole.
 * Statements: 205, translated 205, holes 0.
 */
@Service
public class Coacct01Service extends DetProgram implements Coacct01ServicePort {

    private static final Charset CS = Cobol.recordCharset(CobolRecords.charset());
    public static final String COBOLRT_VERSION = "0.1.0";
    public static final CobolProfile PROFILE = new CobolProfile(CobolProfile.TruncMode.STD, CobolProfile.NumprocMode.NOPFD, CobolProfile.ArithMode.COMPAT, false, false, false, "IBM037", CobolProfile.ZonedataMode.PFD);
    private static final BigDecimal D1000 = new BigDecimal("1000");
    private static final BigDecimal D1 = new BigDecimal("1");

    private static final byte[] IMAGE_s_WS_CICS_RESP_CDS = Base64.getDecoder().decode(String.join("",
            "AAAAAAAAAAAwMDAwMDAwMDAwMDAwMDAw"));
    private static final byte[] IMAGE_s_WS_DATE_TIME = Base64.getDecoder().decode(String.join("",
            "AAAAAAAAAAwgICAgICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_MQ_HCONN = Base64.getDecoder().decode(String.join("",
            "AAAAAA=="));
    private static final byte[] IMAGE_s_MQ_CONDITION_CODE = Base64.getDecoder().decode(String.join("",
            "AAAAAA=="));
    private static final byte[] IMAGE_s_MQ_REASON_CODE = Base64.getDecoder().decode(String.join("",
            "AAAAAA=="));
    private static final byte[] IMAGE_s_MQ_HOBJ = Base64.getDecoder().decode(String.join("",
            "AAAAAA=="));
    private static final byte[] IMAGE_s_MQ_OPTIONS = Base64.getDecoder().decode(String.join("",
            "AAAAAA=="));
    private static final byte[] IMAGE_s_MQ_BUFFER_LENGTH = Base64.getDecoder().decode(String.join("",
            "AAAAAA=="));
    private static final byte[] IMAGE_s_MQ_BUFFER = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_MQ_DATA_LENGTH = Base64.getDecoder().decode(String.join("",
            "AAAAAA=="));
    private static final byte[] IMAGE_s_MQ_ERR_DISPLAY = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgMDAgIDAwMDAwICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_MQ_GET_MESSAGE_OPTIONS = Base64.getDecoder().decode(String.join("",
            "R01PIAAAAAEAAAAAAAAAAAAAAAAAAAAAICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_MQ_PUT_MESSAGE_OPTIONS = Base64.getDecoder().decode(String.join("",
            "UE1PIAAAAAEAAAAA/////wAAAAAAAAAAAAAAAAAAAAAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_MQ_MESSAGE_DESCRIPTOR = Base64.getDecoder().decode(String.join("",
            "TUQgIAAAAAEAAAAAAAAACP////8AAAAAAAADEQAAAAAgICAgICAgIP////8AAAACAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAACAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgIAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAAAAAAICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_MQ_OBJECT_DESCRIPTOR = Base64.getDecoder().decode(String.join("",
            "T0QgIAAAAAEAAAABICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgQ1NRLiogICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_MQ_CONSTANTS = Base64.getDecoder().decode(String.join("",
            "AAAAAAAAAAEAAAACAAAAAAAAB9UAAAfjAAAH8QAAB/UAAAf3AAAH/gAACB8AAAggAAAIJQAAAAEAAAACAAAABAAAABAAAACAAAABAAAAAgAAACAAAAAAAAAAAAEAAAACAAAABAAAAEAAACAAAABAAAAAAAIAAAAEAAAAIAAAIAAAAEAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAACAgICAgICAgTVFTVFIgICAAAAAAAAAAAQAAAAIAAAAIAAAAAQAAAAAAAAABAAAAAg=="));
    private static final byte[] IMAGE_s_MQ_GET_QUEUE_MESSAGE = Base64.getDecoder().decode(String.join("",
            "VE0gIAAAAAEgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgAAAAACAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_QUEUE_INFO = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_INPUT_QUEUE_HANDLE = Base64.getDecoder().decode(String.join("",
            "AAAAAA=="));
    private static final byte[] IMAGE_s_OUTPUT_QUEUE_HANDLE = Base64.getDecoder().decode(String.join("",
            "AAAAAA=="));
    private static final byte[] IMAGE_s_ERROR_QUEUE_HANDLE = Base64.getDecoder().decode(String.join("",
            "AAAAAA=="));
    private static final byte[] IMAGE_s_QMGR_HANDLE_CONN = Base64.getDecoder().decode(String.join("",
            "AAAAAA=="));
    private static final byte[] IMAGE_s_REPLY_MESSAGE = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_REQUEST_MSG_COPY = Base64.getDecoder().decode(String.join("",
            "ICAgIDAwMDAwMDAwMDAwICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_WS_VARIABLES = Base64.getDecoder().decode(String.join("",
            "QUNDVERBVCAAAAAAAAAAACAgICAgICAgICAgICAgICAwMDAwMDAwMDAwMDAwMDAwMDAwMA=="));
    private static final byte[] IMAGE_s_WS_ACCT_RESPONSE = Base64.getDecoder().decode(String.join("",
            "QUNDT1VOVCBJRCA6IDAwMDAwMDAwMDAwQUNDT1VOVCBTVEFUVVMgOiAgQkFMQU5DRSA6IDAwMDAwMDAwMDAwMENSRURJVCBMSU1JVCA6IDAwMDAwMDAwMDAwMENBU0ggTElNSVQgOiAwMDAwMDAwMDAwMDBPUEVOIERBVEUgOiAgICAgICAgICAgRVhQUiBEQVRFIDogICAgICAgICAgIFJFSVMgREFURSA6ICAgICAgICAgICBDUkVESVQgQkFMIDogMDAwMDAwMDAwMDAwREVCSVQgQkFMIDogMDAwMDAwMDAwMDAwR1JPVVAgSUQgOiAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_ACCOUNT_RECORD = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDAwMDAgMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_DFHEIBLK = Base64.getDecoder().decode(String.join("",
            "AAAADAAAAAwgICAgAAAADCAgICAAAAAAAAAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgIAAAAAAAAAAAIA=="));
    private static final byte[] IMAGE_s_GG_RETURN_CODE = Base64.getDecoder().decode(String.join("",
            "AAA="));
    private final Storage s_WS_CICS_RESP_CDS = new Storage(IMAGE_s_WS_CICS_RESP_CDS.length);
    private final Storage s_WS_DATE_TIME = new Storage(IMAGE_s_WS_DATE_TIME.length);
    private final Storage s_MQ_HCONN = new Storage(IMAGE_s_MQ_HCONN.length);
    private final Storage s_MQ_CONDITION_CODE = new Storage(IMAGE_s_MQ_CONDITION_CODE.length);
    private final Storage s_MQ_REASON_CODE = new Storage(IMAGE_s_MQ_REASON_CODE.length);
    private final Storage s_MQ_HOBJ = new Storage(IMAGE_s_MQ_HOBJ.length);
    private final Storage s_MQ_OPTIONS = new Storage(IMAGE_s_MQ_OPTIONS.length);
    private final Storage s_MQ_BUFFER_LENGTH = new Storage(IMAGE_s_MQ_BUFFER_LENGTH.length);
    private final Storage s_MQ_BUFFER = new Storage(IMAGE_s_MQ_BUFFER.length);
    private final Storage s_MQ_DATA_LENGTH = new Storage(IMAGE_s_MQ_DATA_LENGTH.length);
    private final Storage s_MQ_ERR_DISPLAY = new Storage(IMAGE_s_MQ_ERR_DISPLAY.length);
    private final Storage s_MQ_GET_MESSAGE_OPTIONS = new Storage(IMAGE_s_MQ_GET_MESSAGE_OPTIONS.length);
    private final Storage s_MQ_PUT_MESSAGE_OPTIONS = new Storage(IMAGE_s_MQ_PUT_MESSAGE_OPTIONS.length);
    private final Storage s_MQ_MESSAGE_DESCRIPTOR = new Storage(IMAGE_s_MQ_MESSAGE_DESCRIPTOR.length);
    private final Storage s_MQ_OBJECT_DESCRIPTOR = new Storage(IMAGE_s_MQ_OBJECT_DESCRIPTOR.length);
    private final Storage s_MQ_CONSTANTS = new Storage(IMAGE_s_MQ_CONSTANTS.length);
    private final Storage s_MQ_GET_QUEUE_MESSAGE = new Storage(IMAGE_s_MQ_GET_QUEUE_MESSAGE.length);
    private final Storage s_QUEUE_INFO = new Storage(IMAGE_s_QUEUE_INFO.length);
    private final Storage s_INPUT_QUEUE_HANDLE = new Storage(IMAGE_s_INPUT_QUEUE_HANDLE.length);
    private final Storage s_OUTPUT_QUEUE_HANDLE = new Storage(IMAGE_s_OUTPUT_QUEUE_HANDLE.length);
    private final Storage s_ERROR_QUEUE_HANDLE = new Storage(IMAGE_s_ERROR_QUEUE_HANDLE.length);
    private final Storage s_QMGR_HANDLE_CONN = new Storage(IMAGE_s_QMGR_HANDLE_CONN.length);
    private final Storage s_REPLY_MESSAGE = new Storage(IMAGE_s_REPLY_MESSAGE.length);
    private final Storage s_REQUEST_MSG_COPY = new Storage(IMAGE_s_REQUEST_MSG_COPY.length);
    private final Storage s_WS_VARIABLES = new Storage(IMAGE_s_WS_VARIABLES.length);
    private final Storage s_WS_ACCT_RESPONSE = new Storage(IMAGE_s_WS_ACCT_RESPONSE.length);
    private final Storage s_ACCOUNT_RECORD = new Storage(IMAGE_s_ACCOUNT_RECORD.length);
    private final Storage s_DFHEIBLK = new Storage(IMAGE_s_DFHEIBLK.length);
    private final Storage s_GG_RETURN_CODE = new Storage(IMAGE_s_GG_RETURN_CODE.length);

    private final Field f8_WS_CICS_RESP1_CD_D = Field.zoned(s_WS_CICS_RESP_CDS, 8, 8, 0, false, false, false);
    private final Field f9_WS_CICS_RESP2_CD_D = Field.zoned(s_WS_CICS_RESP_CDS, 16, 8, 0, false, false, false);
    private final Field f10_WS_DATE_TIME = Field.group(s_WS_DATE_TIME, 0, 26);
    private final Field f16_MQ_HCONN = Field.binary(s_MQ_HCONN, 0, 9, 0, true, false);
    private final Field f17_MQ_CONDITION_CODE = Field.binary(s_MQ_CONDITION_CODE, 0, 9, 0, true, false);
    private final Field f18_MQ_REASON_CODE = Field.binary(s_MQ_REASON_CODE, 0, 9, 0, true, false);
    private final Field f19_MQ_HOBJ = Field.binary(s_MQ_HOBJ, 0, 9, 0, true, false);
    private final Field f20_MQ_OPTIONS = Field.binary(s_MQ_OPTIONS, 0, 9, 0, true, false);
    private final Field f21_MQ_BUFFER_LENGTH = Field.binary(s_MQ_BUFFER_LENGTH, 0, 9, 0, true, false);
    private final Field f22_MQ_BUFFER = Field.alphanumeric(s_MQ_BUFFER, 0, 1000, false);
    private final Field f23_MQ_DATA_LENGTH = Field.binary(s_MQ_DATA_LENGTH, 0, 9, 0, true, false);
    private final Field f30_MQ_ERR_DISPLAY = Field.group(s_MQ_ERR_DISPLAY, 0, 113);
    private final Field f33_MQ_APPL_RETURN_MESSAGE = Field.alphanumeric(s_MQ_ERR_DISPLAY, 27, 25, false);
    private final Field f35_MQ_APPL_CONDITION_CODE = Field.zoned(s_MQ_ERR_DISPLAY, 54, 2, 0, false, false, false);
    private final Field f37_MQ_APPL_REASON_CODE = Field.zoned(s_MQ_ERR_DISPLAY, 58, 5, 0, false, false, false);
    private final Field f40_MQ_GET_MESSAGE_OPTIONS = Field.group(s_MQ_GET_MESSAGE_OPTIONS, 0, 72);
    private final Field f49_MQ_PUT_MESSAGE_OPTIONS = Field.group(s_MQ_PUT_MESSAGE_OPTIONS, 0, 128);
    private final Field f61_MQ_MESSAGE_DESCRIPTOR = Field.group(s_MQ_MESSAGE_DESCRIPTOR, 0, 324);
    private final Field f87_MQ_OBJECT_DESCRIPTOR = Field.group(s_MQ_OBJECT_DESCRIPTOR, 0, 168);
    private final Field f144_MQTM = Field.group(s_MQ_GET_QUEUE_MESSAGE, 0, 684);
    private final Field f159_INPUT_QUEUE_HANDLE = Field.binary(s_INPUT_QUEUE_HANDLE, 0, 9, 0, true, false);
    private final Field f160_OUTPUT_QUEUE_HANDLE = Field.binary(s_OUTPUT_QUEUE_HANDLE, 0, 9, 0, true, false);
    private final Field f161_ERROR_QUEUE_HANDLE = Field.binary(s_ERROR_QUEUE_HANDLE, 0, 9, 0, true, false);
    private final Field f162_QMGR_HANDLE_CONN = Field.binary(s_QMGR_HANDLE_CONN, 0, 9, 0, true, false);
    private final Field f165_REPLY_MESSAGE = Field.alphanumeric(s_REPLY_MESSAGE, 0, 1000, false);
    private final Field f167_REQUEST_MSG_COPY = Field.group(s_REQUEST_MSG_COPY, 0, 1000);
    private final Field f168_WS_FUNC = Field.alphanumeric(s_REQUEST_MSG_COPY, 0, 4, false);
    private final Field f169_WS_KEY = Field.zoned(s_REQUEST_MSG_COPY, 4, 11, 0, false, false, false);
    private final Field f179_WS_CARD_RID_ACCT_ID = Field.zoned(s_WS_VARIABLES, 41, 11, 0, false, false, false);
    private final Field f180_WS_CARD_RID_ACCT_ID_X = Field.alphanumeric(s_WS_VARIABLES, 41, 11, false);
    private final Field f181_WS_ACCT_RESPONSE = Field.group(s_WS_ACCT_RESPONSE, 0, 252);
    private final Field f187_WS_ACCT_CURR_BAL = Field.zoned(s_WS_ACCT_RESPONSE, 52, 12, 2, true, false, false);
    private final Field f189_WS_ACCT_CREDIT_LIMIT = Field.zoned(s_WS_ACCT_RESPONSE, 79, 12, 2, true, false, false);
    private final Field f191_WS_ACCT_CASH_CREDIT_LIMIT = Field.zoned(s_WS_ACCT_RESPONSE, 104, 12, 2, true, false, false);
    private final Field f199_WS_ACCT_CURR_CYC_CREDIT = Field.zoned(s_WS_ACCT_RESPONSE, 195, 12, 2, true, false, false);
    private final Field f201_WS_ACCT_CURR_CYC_DEBIT = Field.zoned(s_WS_ACCT_RESPONSE, 219, 12, 2, true, false, false);
    private final Field f204_ACCOUNT_RECORD = Field.group(s_ACCOUNT_RECORD, 0, 300);
    private final Field f205_ACCT_ID = Field.zoned(s_ACCOUNT_RECORD, 0, 11, 0, false, false, false);
    private final Field f207_ACCT_CURR_BAL = Field.zoned(s_ACCOUNT_RECORD, 12, 12, 2, true, false, false);
    private final Field f208_ACCT_CREDIT_LIMIT = Field.zoned(s_ACCOUNT_RECORD, 24, 12, 2, true, false, false);
    private final Field f209_ACCT_CASH_CREDIT_LIMIT = Field.zoned(s_ACCOUNT_RECORD, 36, 12, 2, true, false, false);
    private final Field f213_ACCT_CURR_CYC_CREDIT = Field.zoned(s_ACCOUNT_RECORD, 78, 12, 2, true, false, false);
    private final Field f214_ACCT_CURR_CYC_DEBIT = Field.zoned(s_ACCOUNT_RECORD, 90, 12, 2, true, false, false);
    private final Field f219_EIBTIME = Field.packed(s_DFHEIBLK, 0, 7, 0, true);
    private final Field f220_EIBDATE = Field.packed(s_DFHEIBLK, 4, 7, 0, true);
    private final Field f221_EIBTRNID = Field.alphanumeric(s_DFHEIBLK, 8, 4, false);
    private final Field f222_EIBTASKN = Field.packed(s_DFHEIBLK, 12, 7, 0, true);
    private final Field f223_EIBTRMID = Field.alphanumeric(s_DFHEIBLK, 16, 4, false);
    private final Field f226_EIBCALEN = Field.binary(s_DFHEIBLK, 24, 4, 0, true, false);
    private final Field f247_EIBRESP = Field.binary(s_DFHEIBLK, 76, 8, 0, true, false);
    private final Field f248_EIBRESP2 = Field.binary(s_DFHEIBLK, 80, 8, 0, true, false);
    private final Field f250_GG_RETURN_CODE = Field.binary(s_GG_RETURN_CODE, 0, 4, 0, true, false);
    private String f1_WS_MQ_MSG_FLAG;  // WS-MQ-MSG-FLAG PIC X(01)
    private String f2_WS_RESP_QUEUE_STS;  // WS-RESP-QUEUE-STS PIC X(01)
    private String f3_WS_ERR_QUEUE_STS;  // WS-ERR-QUEUE-STS PIC X(01)
    private String f4_WS_REPLY_QUEUE_STS;  // WS-REPLY-QUEUE-STS PIC X(01)
    private long f6_WS_CICS_RESP1_CD;  // WS-CICS-RESP1-CD PIC S9(08) BINARY
    private long f7_WS_CICS_RESP2_CD;  // WS-CICS-RESP2-CD PIC S9(08) BINARY
    private String f12_WS_MMDDYYYY;  // WS-MMDDYYYY PIC X(10)
    private String f13_WS_TIME;  // WS-TIME PIC X(8)
    private String f14_MQ_QUEUE;  // MQ-QUEUE PIC X(48)
    private String f15_MQ_QUEUE_REPLY;  // MQ-QUEUE-REPLY PIC X(48)
    private String f24_MQ_CORRELID;  // MQ-CORRELID PIC X(24)
    private String f25_MQ_MSG_ID;  // MQ-MSG-ID PIC X(24)
    private BigDecimal f26_MQ_MSG_COUNT;  // MQ-MSG-COUNT PIC 9(09) DISPLAY
    private String f27_SAVE_CORELID;  // SAVE-CORELID PIC X(24)
    private String f28_SAVE_MSGID;  // SAVE-MSGID PIC X(24)
    private String f29_SAVE_REPLY2Q;  // SAVE-REPLY2Q PIC X(48)
    private String f31_MQ_ERROR_PARA;  // MQ-ERROR-PARA PIC X(25)
    private String f39_MQ_APPL_QUEUE_NAME;  // MQ-APPL-QUEUE-NAME PIC X(48)
    private String f42_MQGMO_STRUCID;  // MQGMO-STRUCID PIC X(4)
    private long f43_MQGMO_VERSION;  // MQGMO-VERSION PIC S9(9) BINARY
    private long f44_MQGMO_OPTIONS;  // MQGMO-OPTIONS PIC S9(9) BINARY
    private long f45_MQGMO_WAITINTERVAL;  // MQGMO-WAITINTERVAL PIC S9(9) BINARY
    private long f46_MQGMO_SIGNAL1;  // MQGMO-SIGNAL1 PIC S9(9) BINARY
    private long f47_MQGMO_SIGNAL2;  // MQGMO-SIGNAL2 PIC S9(9) BINARY
    private String f48_MQGMO_RESOLVEDQNAME;  // MQGMO-RESOLVEDQNAME PIC X(48)
    private String f51_MQPMO_STRUCID;  // MQPMO-STRUCID PIC X(4)
    private long f52_MQPMO_VERSION;  // MQPMO-VERSION PIC S9(9) BINARY
    private long f53_MQPMO_OPTIONS;  // MQPMO-OPTIONS PIC S9(9) BINARY
    private long f54_MQPMO_TIMEOUT;  // MQPMO-TIMEOUT PIC S9(9) BINARY
    private long f55_MQPMO_CONTEXT;  // MQPMO-CONTEXT PIC S9(9) BINARY
    private long f56_MQPMO_KNOWNDESTCOUNT;  // MQPMO-KNOWNDESTCOUNT PIC S9(9) BINARY
    private long f57_MQPMO_UNKNOWNDESTCOUNT;  // MQPMO-UNKNOWNDESTCOUNT PIC S9(9) BINARY
    private long f58_MQPMO_INVALIDDESTCOUNT;  // MQPMO-INVALIDDESTCOUNT PIC S9(9) BINARY
    private String f59_MQPMO_RESOLVEDQNAME;  // MQPMO-RESOLVEDQNAME PIC X(48)
    private String f60_MQPMO_RESOLVEDQMGRNAME;  // MQPMO-RESOLVEDQMGRNAME PIC X(48)
    private String f63_MQMD_STRUCID;  // MQMD-STRUCID PIC X(4)
    private long f64_MQMD_VERSION;  // MQMD-VERSION PIC S9(9) BINARY
    private long f65_MQMD_REPORT;  // MQMD-REPORT PIC S9(9) BINARY
    private long f66_MQMD_MSGTYPE;  // MQMD-MSGTYPE PIC S9(9) BINARY
    private long f67_MQMD_EXPIRY;  // MQMD-EXPIRY PIC S9(9) BINARY
    private long f68_MQMD_FEEDBACK;  // MQMD-FEEDBACK PIC S9(9) BINARY
    private long f69_MQMD_ENCODING;  // MQMD-ENCODING PIC S9(9) BINARY
    private long f70_MQMD_CODEDCHARSETID;  // MQMD-CODEDCHARSETID PIC S9(9) BINARY
    private String f71_MQMD_FORMAT;  // MQMD-FORMAT PIC X(8)
    private long f72_MQMD_PRIORITY;  // MQMD-PRIORITY PIC S9(9) BINARY
    private long f73_MQMD_PERSISTENCE;  // MQMD-PERSISTENCE PIC S9(9) BINARY
    private String f74_MQMD_MSGID;  // MQMD-MSGID PIC X(24)
    private String f75_MQMD_CORRELID;  // MQMD-CORRELID PIC X(24)
    private long f76_MQMD_BACKOUTCOUNT;  // MQMD-BACKOUTCOUNT PIC S9(9) BINARY
    private String f77_MQMD_REPLYTOQ;  // MQMD-REPLYTOQ PIC X(48)
    private String f78_MQMD_REPLYTOQMGR;  // MQMD-REPLYTOQMGR PIC X(48)
    private String f79_MQMD_USERIDENTIFIER;  // MQMD-USERIDENTIFIER PIC X(12)
    private String f80_MQMD_ACCOUNTINGTOKEN;  // MQMD-ACCOUNTINGTOKEN PIC X(32)
    private String f81_MQMD_APPLIDENTITYDATA;  // MQMD-APPLIDENTITYDATA PIC X(32)
    private long f82_MQMD_PUTAPPLTYPE;  // MQMD-PUTAPPLTYPE PIC S9(9) BINARY
    private String f83_MQMD_PUTAPPLNAME;  // MQMD-PUTAPPLNAME PIC X(28)
    private String f84_MQMD_PUTDATE;  // MQMD-PUTDATE PIC X(8)
    private String f85_MQMD_PUTTIME;  // MQMD-PUTTIME PIC X(8)
    private String f86_MQMD_APPLORIGINDATA;  // MQMD-APPLORIGINDATA PIC X(4)
    private String f89_MQOD_STRUCID;  // MQOD-STRUCID PIC X(4)
    private long f90_MQOD_VERSION;  // MQOD-VERSION PIC S9(9) BINARY
    private long f91_MQOD_OBJECTTYPE;  // MQOD-OBJECTTYPE PIC S9(9) BINARY
    private String f92_MQOD_OBJECTNAME;  // MQOD-OBJECTNAME PIC X(48)
    private String f93_MQOD_OBJECTQMGRNAME;  // MQOD-OBJECTQMGRNAME PIC X(48)
    private String f94_MQOD_DYNAMICQNAME;  // MQOD-DYNAMICQNAME PIC X(48)
    private String f95_MQOD_ALTERNATEUSERID;  // MQOD-ALTERNATEUSERID PIC X(12)
    private long f97_MQCC_OK;  // MQCC-OK PIC S9(9) BINARY
    private long f98_MQCC_WARNING;  // MQCC-WARNING PIC S9(9) BINARY
    private long f99_MQCC_FAILED;  // MQCC-FAILED PIC S9(9) BINARY
    private long f100_MQRC_NONE;  // MQRC-NONE PIC S9(9) BINARY
    private long f101_MQRC_BUFFER_LENGTH_ERROR;  // MQRC-BUFFER-LENGTH-ERROR PIC S9(9) BINARY
    private long f102_MQRC_HOBJ_ERROR;  // MQRC-HOBJ-ERROR PIC S9(9) BINARY
    private long f103_MQRC_NO_MSG_AVAILABLE;  // MQRC-NO-MSG-AVAILABLE PIC S9(9) BINARY
    private long f104_MQRC_NOT_OPEN_FOR_INPUT;  // MQRC-NOT-OPEN-FOR-INPUT PIC S9(9) BINARY
    private long f105_MQRC_NOT_OPEN_FOR_OUTPUT;  // MQRC-NOT-OPEN-FOR-OUTPUT PIC S9(9) BINARY
    private long f106_MQRC_OPTIONS_ERROR;  // MQRC-OPTIONS-ERROR PIC S9(9) BINARY
    private long f107_MQRC_TRUNCATED_MSG_ACCEPTED;  // MQRC-TRUNCATED-MSG-ACCEPTED PIC S9(9) BINARY
    private long f108_MQRC_TRUNCATED_MSG_FAILED;  // MQRC-TRUNCATED-MSG-FAILED PIC S9(9) BINARY
    private long f109_MQRC_UNKNOWN_OBJECT_NAME;  // MQRC-UNKNOWN-OBJECT-NAME PIC S9(9) BINARY
    private long f110_MQOO_INPUT_AS_Q_DEF;  // MQOO-INPUT-AS-Q-DEF PIC S9(9) BINARY
    private long f111_MQOO_INPUT_SHARED;  // MQOO-INPUT-SHARED PIC S9(9) BINARY
    private long f112_MQOO_INPUT_EXCLUSIVE;  // MQOO-INPUT-EXCLUSIVE PIC S9(9) BINARY
    private long f113_MQOO_OUTPUT;  // MQOO-OUTPUT PIC S9(9) BINARY
    private long f114_MQOO_SAVE_ALL_CONTEXT;  // MQOO-SAVE-ALL-CONTEXT PIC S9(9) BINARY
    private long f115_MQOO_PASS_IDENTITY_CONTEXT;  // MQOO-PASS-IDENTITY-CONTEXT PIC S9(9) BINARY
    private long f116_MQOO_PASS_ALL_CONTEXT;  // MQOO-PASS-ALL-CONTEXT PIC S9(9) BINARY
    private long f117_MQOO_FAIL_IF_QUIESCING;  // MQOO-FAIL-IF-QUIESCING PIC S9(9) BINARY
    private long f118_MQGMO_NO_WAIT;  // MQGMO-NO-WAIT PIC S9(9) BINARY
    private long f119_MQGMO_WAIT;  // MQGMO-WAIT PIC S9(9) BINARY
    private long f120_MQGMO_SYNCPOINT;  // MQGMO-SYNCPOINT PIC S9(9) BINARY
    private long f121_MQGMO_NO_SYNCPOINT;  // MQGMO-NO-SYNCPOINT PIC S9(9) BINARY
    private long f122_MQGMO_ACCEPT_TRUNCATED_MSG;  // MQGMO-ACCEPT-TRUNCATED-MSG PIC S9(9) BINARY
    private long f123_MQGMO_FAIL_IF_QUIESCING;  // MQGMO-FAIL-IF-QUIESCING PIC S9(9) BINARY
    private long f124_MQGMO_CONVERT;  // MQGMO-CONVERT PIC S9(9) BINARY
    private long f125_MQPMO_SYNCPOINT;  // MQPMO-SYNCPOINT PIC S9(9) BINARY
    private long f126_MQPMO_NO_SYNCPOINT;  // MQPMO-NO-SYNCPOINT PIC S9(9) BINARY
    private long f127_MQPMO_DEFAULT_CONTEXT;  // MQPMO-DEFAULT-CONTEXT PIC S9(9) BINARY
    private long f128_MQPMO_FAIL_IF_QUIESCING;  // MQPMO-FAIL-IF-QUIESCING PIC S9(9) BINARY
    private long f129_MQPMO_NO_CONTEXT;  // MQPMO-NO-CONTEXT PIC S9(9) BINARY
    private long f130_MQCO_NONE;  // MQCO-NONE PIC S9(9) BINARY
    private String f131_MQMI_NONE;  // MQMI-NONE PIC X(24)
    private String f132_MQCI_NONE;  // MQCI-NONE PIC X(24)
    private String f133_MQFMT_NONE;  // MQFMT-NONE PIC X(8)
    private String f134_MQFMT_STRING;  // MQFMT-STRING PIC X(8)
    private long f135_MQCCSI_Q_MGR;  // MQCCSI-Q-MGR PIC S9(9) BINARY
    private long f136_MQMT_REQUEST;  // MQMT-REQUEST PIC S9(9) BINARY
    private long f137_MQMT_REPLY;  // MQMT-REPLY PIC S9(9) BINARY
    private long f138_MQMT_DATAGRAM;  // MQMT-DATAGRAM PIC S9(9) BINARY
    private long f139_MQOT_Q;  // MQOT-Q PIC S9(9) BINARY
    private long f140_MQPER_NOT_PERSISTENT;  // MQPER-NOT-PERSISTENT PIC S9(9) BINARY
    private long f141_MQPER_PERSISTENT;  // MQPER-PERSISTENT PIC S9(9) BINARY
    private long f142_MQPER_PERSISTENCE_AS_Q_DEF;  // MQPER-PERSISTENCE-AS-Q-DEF PIC S9(9) BINARY
    private String f145_MQTM_STRUCID;  // MQTM-STRUCID PIC X(4)
    private long f146_MQTM_VERSION;  // MQTM-VERSION PIC S9(9) BINARY
    private String f147_MQTM_QNAME;  // MQTM-QNAME PIC X(48)
    private String f148_MQTM_PROCESSNAME;  // MQTM-PROCESSNAME PIC X(48)
    private String f149_MQTM_TRIGGERDATA;  // MQTM-TRIGGERDATA PIC X(64)
    private long f150_MQTM_APPLTYPE;  // MQTM-APPLTYPE PIC S9(9) BINARY
    private String f151_MQTM_APPLID;  // MQTM-APPLID PIC X(256)
    private String f152_MQTM_ENVDATA;  // MQTM-ENVDATA PIC X(128)
    private String f153_MQTM_USERDATA;  // MQTM-USERDATA PIC X(128)
    private String f155_QMGR_NAME;  // QMGR-NAME PIC X(48)
    private String f156_INPUT_QUEUE_NAME;  // INPUT-QUEUE-NAME PIC X(48)
    private String f157_REPLY_QUEUE_NAME;  // REPLY-QUEUE-NAME PIC X(48)
    private String f158_ERROR_QUEUE_NAME;  // ERROR-QUEUE-NAME PIC X(48)
    private String f163_QUEUE_MESSAGE;  // QUEUE-MESSAGE PIC X(1000)
    private String f164_REQUEST_MESSAGE;  // REQUEST-MESSAGE PIC X(1000)
    private String f166_ERROR_MESSAGE;  // ERROR-MESSAGE PIC X(1000)
    private String f170_WS_FILLER;  // WS-FILLER PIC X(985)
    private String f172_LIT_ACCTFILENAME;  // LIT-ACCTFILENAME PIC X(8)
    private long f173_WS_RESP_CD;  // WS-RESP-CD PIC S9(09) BINARY
    private long f174_WS_REAS_CD;  // WS-REAS-CD PIC S9(09) BINARY
    private String f176_WS_CARD_RID_CARDNUM;  // WS-CARD-RID-CARDNUM PIC X(16)
    private String f182_WS_ACCT_LBL;  // WS-ACCT-LBL PIC X(13)
    private BigDecimal f183_WS_ACCT_ID;  // WS-ACCT-ID PIC 9(11) DISPLAY
    private String f184_WS_STATUS_LBL;  // WS-STATUS-LBL PIC X(17)
    private String f185_WS_ACCT_ACTIVE_STATUS;  // WS-ACCT-ACTIVE-STATUS PIC X(01)
    private String f186_WS_CURR_BAL_LBL;  // WS-CURR-BAL-LBL PIC X(10)
    private String f188_WS_CRDT_LMT_LBL;  // WS-CRDT-LMT-LBL PIC X(15)
    private String f190_WS_CASH_LIMIT_LBL;  // WS-CASH-LIMIT-LBL PIC X(13)
    private String f192_WS_OPEN_DATE_LBL;  // WS-OPEN-DATE-LBL PIC X(12)
    private String f193_WS_ACCT_OPEN_DATE;  // WS-ACCT-OPEN-DATE PIC X(10)
    private String f194_WS_EXPR_DATE_LBL;  // WS-EXPR-DATE-LBL PIC X(12)
    private String f195_WS_ACCT_EXPIRAION_DATE;  // WS-ACCT-EXPIRAION-DATE PIC X(10)
    private String f196_WS_REISSUE_DT_LBL;  // WS-REISSUE-DT-LBL PIC X(12)
    private String f197_WS_ACCT_REISSUE_DATE;  // WS-ACCT-REISSUE-DATE PIC X(10)
    private String f198_WS_CURR_CYC_CREDIT_LBL;  // WS-CURR-CYC-CREDIT-LBL PIC X(13)
    private String f200_WS_CURR_CYC_DEBIT_LBL;  // WS-CURR-CYC-DEBIT-LBL PIC X(12)
    private String f202_WS_ACCT_GRP_LBL;  // WS-ACCT-GRP-LBL PIC X(11)
    private String f203_WS_ACCT_GROUP_ID;  // WS-ACCT-GROUP-ID PIC X(10)
    private String f206_ACCT_ACTIVE_STATUS;  // ACCT-ACTIVE-STATUS PIC X(01)
    private String f210_ACCT_OPEN_DATE;  // ACCT-OPEN-DATE PIC X(10)
    private String f211_ACCT_EXPIRAION_DATE;  // ACCT-EXPIRAION-DATE PIC X(10)
    private String f212_ACCT_REISSUE_DATE;  // ACCT-REISSUE-DATE PIC X(10)
    private String f215_ACCT_ADDR_ZIP;  // ACCT-ADDR-ZIP PIC X(10)
    private String f216_ACCT_GROUP_ID;  // ACCT-GROUP-ID PIC X(10)
    /** MQ-ERR-DISPLAY's bytes, its typed fields written into them first. */
    private Field pack_f30_MQ_ERR_DISPLAY() {
        Cobol.putText(Field.alphanumeric(s_MQ_ERR_DISPLAY, 0, 25, false), f31_MQ_ERROR_PARA, CS);
        Cobol.putText(Field.alphanumeric(s_MQ_ERR_DISPLAY, 65, 48, false), f39_MQ_APPL_QUEUE_NAME, CS);
        return f30_MQ_ERR_DISPLAY;
    }

    /** MQ-ERR-DISPLAY's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_f30_MQ_ERR_DISPLAY() {
        f31_MQ_ERROR_PARA = Cobol.text(Field.alphanumeric(s_MQ_ERR_DISPLAY, 0, 25, false), CS);
        f39_MQ_APPL_QUEUE_NAME = Cobol.text(Field.alphanumeric(s_MQ_ERR_DISPLAY, 65, 48, false), CS);
    }

    /** MQTM's bytes, its typed fields written into them first. */
    private Field pack_f144_MQTM() {
        Cobol.putText(Field.alphanumeric(s_MQ_GET_QUEUE_MESSAGE, 0, 4, false), f145_MQTM_STRUCID, CS);
        Cobol.putBinary(Field.binary(s_MQ_GET_QUEUE_MESSAGE, 4, 9, 0, true, false), f146_MQTM_VERSION);
        Cobol.putText(Field.alphanumeric(s_MQ_GET_QUEUE_MESSAGE, 8, 48, false), f147_MQTM_QNAME, CS);
        Cobol.putText(Field.alphanumeric(s_MQ_GET_QUEUE_MESSAGE, 56, 48, false), f148_MQTM_PROCESSNAME, CS);
        Cobol.putText(Field.alphanumeric(s_MQ_GET_QUEUE_MESSAGE, 104, 64, false), f149_MQTM_TRIGGERDATA, CS);
        Cobol.putBinary(Field.binary(s_MQ_GET_QUEUE_MESSAGE, 168, 9, 0, true, false), f150_MQTM_APPLTYPE);
        Cobol.putText(Field.alphanumeric(s_MQ_GET_QUEUE_MESSAGE, 172, 256, false), f151_MQTM_APPLID, CS);
        Cobol.putText(Field.alphanumeric(s_MQ_GET_QUEUE_MESSAGE, 428, 128, false), f152_MQTM_ENVDATA, CS);
        Cobol.putText(Field.alphanumeric(s_MQ_GET_QUEUE_MESSAGE, 556, 128, false), f153_MQTM_USERDATA, CS);
        return f144_MQTM;
    }

    /** MQTM's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_f144_MQTM() {
        f145_MQTM_STRUCID = Cobol.text(Field.alphanumeric(s_MQ_GET_QUEUE_MESSAGE, 0, 4, false), CS);
        f146_MQTM_VERSION = Cobol.num(Field.binary(s_MQ_GET_QUEUE_MESSAGE, 4, 9, 0, true, false), CS).longValue();
        f147_MQTM_QNAME = Cobol.text(Field.alphanumeric(s_MQ_GET_QUEUE_MESSAGE, 8, 48, false), CS);
        f148_MQTM_PROCESSNAME = Cobol.text(Field.alphanumeric(s_MQ_GET_QUEUE_MESSAGE, 56, 48, false), CS);
        f149_MQTM_TRIGGERDATA = Cobol.text(Field.alphanumeric(s_MQ_GET_QUEUE_MESSAGE, 104, 64, false), CS);
        f150_MQTM_APPLTYPE = Cobol.num(Field.binary(s_MQ_GET_QUEUE_MESSAGE, 168, 9, 0, true, false), CS).longValue();
        f151_MQTM_APPLID = Cobol.text(Field.alphanumeric(s_MQ_GET_QUEUE_MESSAGE, 172, 256, false), CS);
        f152_MQTM_ENVDATA = Cobol.text(Field.alphanumeric(s_MQ_GET_QUEUE_MESSAGE, 428, 128, false), CS);
        f153_MQTM_USERDATA = Cobol.text(Field.alphanumeric(s_MQ_GET_QUEUE_MESSAGE, 556, 128, false), CS);
    }

    /** MQ-OBJECT-DESCRIPTOR's bytes, its typed fields written into them first. */
    private Field pack_f87_MQ_OBJECT_DESCRIPTOR() {
        Cobol.putText(Field.alphanumeric(s_MQ_OBJECT_DESCRIPTOR, 0, 4, false), f89_MQOD_STRUCID, CS);
        Cobol.putBinary(Field.binary(s_MQ_OBJECT_DESCRIPTOR, 4, 9, 0, true, false), f90_MQOD_VERSION);
        Cobol.putBinary(Field.binary(s_MQ_OBJECT_DESCRIPTOR, 8, 9, 0, true, false), f91_MQOD_OBJECTTYPE);
        Cobol.putText(Field.alphanumeric(s_MQ_OBJECT_DESCRIPTOR, 12, 48, false), f92_MQOD_OBJECTNAME, CS);
        Cobol.putText(Field.alphanumeric(s_MQ_OBJECT_DESCRIPTOR, 60, 48, false), f93_MQOD_OBJECTQMGRNAME, CS);
        Cobol.putText(Field.alphanumeric(s_MQ_OBJECT_DESCRIPTOR, 108, 48, false), f94_MQOD_DYNAMICQNAME, CS);
        Cobol.putText(Field.alphanumeric(s_MQ_OBJECT_DESCRIPTOR, 156, 12, false), f95_MQOD_ALTERNATEUSERID, CS);
        return f87_MQ_OBJECT_DESCRIPTOR;
    }

    /** MQ-OBJECT-DESCRIPTOR's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_f87_MQ_OBJECT_DESCRIPTOR() {
        f89_MQOD_STRUCID = Cobol.text(Field.alphanumeric(s_MQ_OBJECT_DESCRIPTOR, 0, 4, false), CS);
        f90_MQOD_VERSION = Cobol.num(Field.binary(s_MQ_OBJECT_DESCRIPTOR, 4, 9, 0, true, false), CS).longValue();
        f91_MQOD_OBJECTTYPE = Cobol.num(Field.binary(s_MQ_OBJECT_DESCRIPTOR, 8, 9, 0, true, false), CS).longValue();
        f92_MQOD_OBJECTNAME = Cobol.text(Field.alphanumeric(s_MQ_OBJECT_DESCRIPTOR, 12, 48, false), CS);
        f93_MQOD_OBJECTQMGRNAME = Cobol.text(Field.alphanumeric(s_MQ_OBJECT_DESCRIPTOR, 60, 48, false), CS);
        f94_MQOD_DYNAMICQNAME = Cobol.text(Field.alphanumeric(s_MQ_OBJECT_DESCRIPTOR, 108, 48, false), CS);
        f95_MQOD_ALTERNATEUSERID = Cobol.text(Field.alphanumeric(s_MQ_OBJECT_DESCRIPTOR, 156, 12, false), CS);
    }

    /** REQUEST-MSG-COPY's bytes, its typed fields written into them first. */
    private Field pack_f167_REQUEST_MSG_COPY() {
        Cobol.putText(Field.alphanumeric(s_REQUEST_MSG_COPY, 15, 985, false), f170_WS_FILLER, CS);
        return f167_REQUEST_MSG_COPY;
    }

    /** REQUEST-MSG-COPY's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_f167_REQUEST_MSG_COPY() {
        f170_WS_FILLER = Cobol.text(Field.alphanumeric(s_REQUEST_MSG_COPY, 15, 985, false), CS);
    }

    /** MQ-MESSAGE-DESCRIPTOR's bytes, its typed fields written into them first. */
    private Field pack_f61_MQ_MESSAGE_DESCRIPTOR() {
        Cobol.putText(Field.alphanumeric(s_MQ_MESSAGE_DESCRIPTOR, 0, 4, false), f63_MQMD_STRUCID, CS);
        Cobol.putBinary(Field.binary(s_MQ_MESSAGE_DESCRIPTOR, 4, 9, 0, true, false), f64_MQMD_VERSION);
        Cobol.putBinary(Field.binary(s_MQ_MESSAGE_DESCRIPTOR, 8, 9, 0, true, false), f65_MQMD_REPORT);
        Cobol.putBinary(Field.binary(s_MQ_MESSAGE_DESCRIPTOR, 12, 9, 0, true, false), f66_MQMD_MSGTYPE);
        Cobol.putBinary(Field.binary(s_MQ_MESSAGE_DESCRIPTOR, 16, 9, 0, true, false), f67_MQMD_EXPIRY);
        Cobol.putBinary(Field.binary(s_MQ_MESSAGE_DESCRIPTOR, 20, 9, 0, true, false), f68_MQMD_FEEDBACK);
        Cobol.putBinary(Field.binary(s_MQ_MESSAGE_DESCRIPTOR, 24, 9, 0, true, false), f69_MQMD_ENCODING);
        Cobol.putBinary(Field.binary(s_MQ_MESSAGE_DESCRIPTOR, 28, 9, 0, true, false), f70_MQMD_CODEDCHARSETID);
        Cobol.putText(Field.alphanumeric(s_MQ_MESSAGE_DESCRIPTOR, 32, 8, false), f71_MQMD_FORMAT, CS);
        Cobol.putBinary(Field.binary(s_MQ_MESSAGE_DESCRIPTOR, 40, 9, 0, true, false), f72_MQMD_PRIORITY);
        Cobol.putBinary(Field.binary(s_MQ_MESSAGE_DESCRIPTOR, 44, 9, 0, true, false), f73_MQMD_PERSISTENCE);
        Cobol.putText(Field.alphanumeric(s_MQ_MESSAGE_DESCRIPTOR, 48, 24, false), f74_MQMD_MSGID, CS);
        Cobol.putText(Field.alphanumeric(s_MQ_MESSAGE_DESCRIPTOR, 72, 24, false), f75_MQMD_CORRELID, CS);
        Cobol.putBinary(Field.binary(s_MQ_MESSAGE_DESCRIPTOR, 96, 9, 0, true, false), f76_MQMD_BACKOUTCOUNT);
        Cobol.putText(Field.alphanumeric(s_MQ_MESSAGE_DESCRIPTOR, 100, 48, false), f77_MQMD_REPLYTOQ, CS);
        Cobol.putText(Field.alphanumeric(s_MQ_MESSAGE_DESCRIPTOR, 148, 48, false), f78_MQMD_REPLYTOQMGR, CS);
        Cobol.putText(Field.alphanumeric(s_MQ_MESSAGE_DESCRIPTOR, 196, 12, false), f79_MQMD_USERIDENTIFIER, CS);
        Cobol.putText(Field.alphanumeric(s_MQ_MESSAGE_DESCRIPTOR, 208, 32, false), f80_MQMD_ACCOUNTINGTOKEN, CS);
        Cobol.putText(Field.alphanumeric(s_MQ_MESSAGE_DESCRIPTOR, 240, 32, false), f81_MQMD_APPLIDENTITYDATA, CS);
        Cobol.putBinary(Field.binary(s_MQ_MESSAGE_DESCRIPTOR, 272, 9, 0, true, false), f82_MQMD_PUTAPPLTYPE);
        Cobol.putText(Field.alphanumeric(s_MQ_MESSAGE_DESCRIPTOR, 276, 28, false), f83_MQMD_PUTAPPLNAME, CS);
        Cobol.putText(Field.alphanumeric(s_MQ_MESSAGE_DESCRIPTOR, 304, 8, false), f84_MQMD_PUTDATE, CS);
        Cobol.putText(Field.alphanumeric(s_MQ_MESSAGE_DESCRIPTOR, 312, 8, false), f85_MQMD_PUTTIME, CS);
        Cobol.putText(Field.alphanumeric(s_MQ_MESSAGE_DESCRIPTOR, 320, 4, false), f86_MQMD_APPLORIGINDATA, CS);
        return f61_MQ_MESSAGE_DESCRIPTOR;
    }

    /** MQ-MESSAGE-DESCRIPTOR's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_f61_MQ_MESSAGE_DESCRIPTOR() {
        f63_MQMD_STRUCID = Cobol.text(Field.alphanumeric(s_MQ_MESSAGE_DESCRIPTOR, 0, 4, false), CS);
        f64_MQMD_VERSION = Cobol.num(Field.binary(s_MQ_MESSAGE_DESCRIPTOR, 4, 9, 0, true, false), CS).longValue();
        f65_MQMD_REPORT = Cobol.num(Field.binary(s_MQ_MESSAGE_DESCRIPTOR, 8, 9, 0, true, false), CS).longValue();
        f66_MQMD_MSGTYPE = Cobol.num(Field.binary(s_MQ_MESSAGE_DESCRIPTOR, 12, 9, 0, true, false), CS).longValue();
        f67_MQMD_EXPIRY = Cobol.num(Field.binary(s_MQ_MESSAGE_DESCRIPTOR, 16, 9, 0, true, false), CS).longValue();
        f68_MQMD_FEEDBACK = Cobol.num(Field.binary(s_MQ_MESSAGE_DESCRIPTOR, 20, 9, 0, true, false), CS).longValue();
        f69_MQMD_ENCODING = Cobol.num(Field.binary(s_MQ_MESSAGE_DESCRIPTOR, 24, 9, 0, true, false), CS).longValue();
        f70_MQMD_CODEDCHARSETID = Cobol.num(Field.binary(s_MQ_MESSAGE_DESCRIPTOR, 28, 9, 0, true, false), CS).longValue();
        f71_MQMD_FORMAT = Cobol.text(Field.alphanumeric(s_MQ_MESSAGE_DESCRIPTOR, 32, 8, false), CS);
        f72_MQMD_PRIORITY = Cobol.num(Field.binary(s_MQ_MESSAGE_DESCRIPTOR, 40, 9, 0, true, false), CS).longValue();
        f73_MQMD_PERSISTENCE = Cobol.num(Field.binary(s_MQ_MESSAGE_DESCRIPTOR, 44, 9, 0, true, false), CS).longValue();
        f74_MQMD_MSGID = Cobol.text(Field.alphanumeric(s_MQ_MESSAGE_DESCRIPTOR, 48, 24, false), CS);
        f75_MQMD_CORRELID = Cobol.text(Field.alphanumeric(s_MQ_MESSAGE_DESCRIPTOR, 72, 24, false), CS);
        f76_MQMD_BACKOUTCOUNT = Cobol.num(Field.binary(s_MQ_MESSAGE_DESCRIPTOR, 96, 9, 0, true, false), CS).longValue();
        f77_MQMD_REPLYTOQ = Cobol.text(Field.alphanumeric(s_MQ_MESSAGE_DESCRIPTOR, 100, 48, false), CS);
        f78_MQMD_REPLYTOQMGR = Cobol.text(Field.alphanumeric(s_MQ_MESSAGE_DESCRIPTOR, 148, 48, false), CS);
        f79_MQMD_USERIDENTIFIER = Cobol.text(Field.alphanumeric(s_MQ_MESSAGE_DESCRIPTOR, 196, 12, false), CS);
        f80_MQMD_ACCOUNTINGTOKEN = Cobol.text(Field.alphanumeric(s_MQ_MESSAGE_DESCRIPTOR, 208, 32, false), CS);
        f81_MQMD_APPLIDENTITYDATA = Cobol.text(Field.alphanumeric(s_MQ_MESSAGE_DESCRIPTOR, 240, 32, false), CS);
        f82_MQMD_PUTAPPLTYPE = Cobol.num(Field.binary(s_MQ_MESSAGE_DESCRIPTOR, 272, 9, 0, true, false), CS).longValue();
        f83_MQMD_PUTAPPLNAME = Cobol.text(Field.alphanumeric(s_MQ_MESSAGE_DESCRIPTOR, 276, 28, false), CS);
        f84_MQMD_PUTDATE = Cobol.text(Field.alphanumeric(s_MQ_MESSAGE_DESCRIPTOR, 304, 8, false), CS);
        f85_MQMD_PUTTIME = Cobol.text(Field.alphanumeric(s_MQ_MESSAGE_DESCRIPTOR, 312, 8, false), CS);
        f86_MQMD_APPLORIGINDATA = Cobol.text(Field.alphanumeric(s_MQ_MESSAGE_DESCRIPTOR, 320, 4, false), CS);
    }

    /** MQ-GET-MESSAGE-OPTIONS's bytes, its typed fields written into them first. */
    private Field pack_f40_MQ_GET_MESSAGE_OPTIONS() {
        Cobol.putText(Field.alphanumeric(s_MQ_GET_MESSAGE_OPTIONS, 0, 4, false), f42_MQGMO_STRUCID, CS);
        Cobol.putBinary(Field.binary(s_MQ_GET_MESSAGE_OPTIONS, 4, 9, 0, true, false), f43_MQGMO_VERSION);
        Cobol.putBinary(Field.binary(s_MQ_GET_MESSAGE_OPTIONS, 8, 9, 0, true, false), f44_MQGMO_OPTIONS);
        Cobol.putBinary(Field.binary(s_MQ_GET_MESSAGE_OPTIONS, 12, 9, 0, true, false), f45_MQGMO_WAITINTERVAL);
        Cobol.putBinary(Field.binary(s_MQ_GET_MESSAGE_OPTIONS, 16, 9, 0, true, false), f46_MQGMO_SIGNAL1);
        Cobol.putBinary(Field.binary(s_MQ_GET_MESSAGE_OPTIONS, 20, 9, 0, true, false), f47_MQGMO_SIGNAL2);
        Cobol.putText(Field.alphanumeric(s_MQ_GET_MESSAGE_OPTIONS, 24, 48, false), f48_MQGMO_RESOLVEDQNAME, CS);
        return f40_MQ_GET_MESSAGE_OPTIONS;
    }

    /** MQ-GET-MESSAGE-OPTIONS's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_f40_MQ_GET_MESSAGE_OPTIONS() {
        f42_MQGMO_STRUCID = Cobol.text(Field.alphanumeric(s_MQ_GET_MESSAGE_OPTIONS, 0, 4, false), CS);
        f43_MQGMO_VERSION = Cobol.num(Field.binary(s_MQ_GET_MESSAGE_OPTIONS, 4, 9, 0, true, false), CS).longValue();
        f44_MQGMO_OPTIONS = Cobol.num(Field.binary(s_MQ_GET_MESSAGE_OPTIONS, 8, 9, 0, true, false), CS).longValue();
        f45_MQGMO_WAITINTERVAL = Cobol.num(Field.binary(s_MQ_GET_MESSAGE_OPTIONS, 12, 9, 0, true, false), CS).longValue();
        f46_MQGMO_SIGNAL1 = Cobol.num(Field.binary(s_MQ_GET_MESSAGE_OPTIONS, 16, 9, 0, true, false), CS).longValue();
        f47_MQGMO_SIGNAL2 = Cobol.num(Field.binary(s_MQ_GET_MESSAGE_OPTIONS, 20, 9, 0, true, false), CS).longValue();
        f48_MQGMO_RESOLVEDQNAME = Cobol.text(Field.alphanumeric(s_MQ_GET_MESSAGE_OPTIONS, 24, 48, false), CS);
    }

    /** WS-DATE-TIME's bytes, its typed fields written into them first. */
    private Field pack_f10_WS_DATE_TIME() {
        Cobol.putText(Field.alphanumeric(s_WS_DATE_TIME, 8, 10, false), f12_WS_MMDDYYYY, CS);
        Cobol.putText(Field.alphanumeric(s_WS_DATE_TIME, 18, 8, false), f13_WS_TIME, CS);
        return f10_WS_DATE_TIME;
    }

    /** WS-DATE-TIME's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_f10_WS_DATE_TIME() {
        f12_WS_MMDDYYYY = Cobol.text(Field.alphanumeric(s_WS_DATE_TIME, 8, 10, false), CS);
        f13_WS_TIME = Cobol.text(Field.alphanumeric(s_WS_DATE_TIME, 18, 8, false), CS);
    }

    /** ACCOUNT-RECORD's bytes, its typed fields written into them first. */
    private Field pack_f204_ACCOUNT_RECORD() {
        Cobol.putText(Field.alphanumeric(s_ACCOUNT_RECORD, 11, 1, false), f206_ACCT_ACTIVE_STATUS, CS);
        Cobol.putText(Field.alphanumeric(s_ACCOUNT_RECORD, 48, 10, false), f210_ACCT_OPEN_DATE, CS);
        Cobol.putText(Field.alphanumeric(s_ACCOUNT_RECORD, 58, 10, false), f211_ACCT_EXPIRAION_DATE, CS);
        Cobol.putText(Field.alphanumeric(s_ACCOUNT_RECORD, 68, 10, false), f212_ACCT_REISSUE_DATE, CS);
        Cobol.putText(Field.alphanumeric(s_ACCOUNT_RECORD, 102, 10, false), f215_ACCT_ADDR_ZIP, CS);
        Cobol.putText(Field.alphanumeric(s_ACCOUNT_RECORD, 112, 10, false), f216_ACCT_GROUP_ID, CS);
        return f204_ACCOUNT_RECORD;
    }

    /** ACCOUNT-RECORD's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_f204_ACCOUNT_RECORD() {
        f206_ACCT_ACTIVE_STATUS = Cobol.text(Field.alphanumeric(s_ACCOUNT_RECORD, 11, 1, false), CS);
        f210_ACCT_OPEN_DATE = Cobol.text(Field.alphanumeric(s_ACCOUNT_RECORD, 48, 10, false), CS);
        f211_ACCT_EXPIRAION_DATE = Cobol.text(Field.alphanumeric(s_ACCOUNT_RECORD, 58, 10, false), CS);
        f212_ACCT_REISSUE_DATE = Cobol.text(Field.alphanumeric(s_ACCOUNT_RECORD, 68, 10, false), CS);
        f215_ACCT_ADDR_ZIP = Cobol.text(Field.alphanumeric(s_ACCOUNT_RECORD, 102, 10, false), CS);
        f216_ACCT_GROUP_ID = Cobol.text(Field.alphanumeric(s_ACCOUNT_RECORD, 112, 10, false), CS);
    }

    /** WS-ACCT-RESPONSE's bytes, its typed fields written into them first. */
    private Field pack_f181_WS_ACCT_RESPONSE() {
        Cobol.putText(Field.alphanumeric(s_WS_ACCT_RESPONSE, 0, 13, false), f182_WS_ACCT_LBL, CS);
        Cobol.store(Field.zoned(s_WS_ACCT_RESPONSE, 13, 11, 0, false, false, false), f183_WS_ACCT_ID, false, CS);
        Cobol.putText(Field.alphanumeric(s_WS_ACCT_RESPONSE, 24, 17, false), f184_WS_STATUS_LBL, CS);
        Cobol.putText(Field.alphanumeric(s_WS_ACCT_RESPONSE, 41, 1, false), f185_WS_ACCT_ACTIVE_STATUS, CS);
        Cobol.putText(Field.alphanumeric(s_WS_ACCT_RESPONSE, 42, 10, false), f186_WS_CURR_BAL_LBL, CS);
        Cobol.putText(Field.alphanumeric(s_WS_ACCT_RESPONSE, 64, 15, false), f188_WS_CRDT_LMT_LBL, CS);
        Cobol.putText(Field.alphanumeric(s_WS_ACCT_RESPONSE, 91, 13, false), f190_WS_CASH_LIMIT_LBL, CS);
        Cobol.putText(Field.alphanumeric(s_WS_ACCT_RESPONSE, 116, 12, false), f192_WS_OPEN_DATE_LBL, CS);
        Cobol.putText(Field.alphanumeric(s_WS_ACCT_RESPONSE, 128, 10, false), f193_WS_ACCT_OPEN_DATE, CS);
        Cobol.putText(Field.alphanumeric(s_WS_ACCT_RESPONSE, 138, 12, false), f194_WS_EXPR_DATE_LBL, CS);
        Cobol.putText(Field.alphanumeric(s_WS_ACCT_RESPONSE, 150, 10, false), f195_WS_ACCT_EXPIRAION_DATE, CS);
        Cobol.putText(Field.alphanumeric(s_WS_ACCT_RESPONSE, 160, 12, false), f196_WS_REISSUE_DT_LBL, CS);
        Cobol.putText(Field.alphanumeric(s_WS_ACCT_RESPONSE, 172, 10, false), f197_WS_ACCT_REISSUE_DATE, CS);
        Cobol.putText(Field.alphanumeric(s_WS_ACCT_RESPONSE, 182, 13, false), f198_WS_CURR_CYC_CREDIT_LBL, CS);
        Cobol.putText(Field.alphanumeric(s_WS_ACCT_RESPONSE, 207, 12, false), f200_WS_CURR_CYC_DEBIT_LBL, CS);
        Cobol.putText(Field.alphanumeric(s_WS_ACCT_RESPONSE, 231, 11, false), f202_WS_ACCT_GRP_LBL, CS);
        Cobol.putText(Field.alphanumeric(s_WS_ACCT_RESPONSE, 242, 10, false), f203_WS_ACCT_GROUP_ID, CS);
        return f181_WS_ACCT_RESPONSE;
    }

    /** WS-ACCT-RESPONSE's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_f181_WS_ACCT_RESPONSE() {
        f182_WS_ACCT_LBL = Cobol.text(Field.alphanumeric(s_WS_ACCT_RESPONSE, 0, 13, false), CS);
        f184_WS_STATUS_LBL = Cobol.text(Field.alphanumeric(s_WS_ACCT_RESPONSE, 24, 17, false), CS);
        f185_WS_ACCT_ACTIVE_STATUS = Cobol.text(Field.alphanumeric(s_WS_ACCT_RESPONSE, 41, 1, false), CS);
        f186_WS_CURR_BAL_LBL = Cobol.text(Field.alphanumeric(s_WS_ACCT_RESPONSE, 42, 10, false), CS);
        f188_WS_CRDT_LMT_LBL = Cobol.text(Field.alphanumeric(s_WS_ACCT_RESPONSE, 64, 15, false), CS);
        f190_WS_CASH_LIMIT_LBL = Cobol.text(Field.alphanumeric(s_WS_ACCT_RESPONSE, 91, 13, false), CS);
        f192_WS_OPEN_DATE_LBL = Cobol.text(Field.alphanumeric(s_WS_ACCT_RESPONSE, 116, 12, false), CS);
        f193_WS_ACCT_OPEN_DATE = Cobol.text(Field.alphanumeric(s_WS_ACCT_RESPONSE, 128, 10, false), CS);
        f194_WS_EXPR_DATE_LBL = Cobol.text(Field.alphanumeric(s_WS_ACCT_RESPONSE, 138, 12, false), CS);
        f195_WS_ACCT_EXPIRAION_DATE = Cobol.text(Field.alphanumeric(s_WS_ACCT_RESPONSE, 150, 10, false), CS);
        f196_WS_REISSUE_DT_LBL = Cobol.text(Field.alphanumeric(s_WS_ACCT_RESPONSE, 160, 12, false), CS);
        f197_WS_ACCT_REISSUE_DATE = Cobol.text(Field.alphanumeric(s_WS_ACCT_RESPONSE, 172, 10, false), CS);
        f198_WS_CURR_CYC_CREDIT_LBL = Cobol.text(Field.alphanumeric(s_WS_ACCT_RESPONSE, 182, 13, false), CS);
        f200_WS_CURR_CYC_DEBIT_LBL = Cobol.text(Field.alphanumeric(s_WS_ACCT_RESPONSE, 207, 12, false), CS);
        f202_WS_ACCT_GRP_LBL = Cobol.text(Field.alphanumeric(s_WS_ACCT_RESPONSE, 231, 11, false), CS);
        f203_WS_ACCT_GROUP_ID = Cobol.text(Field.alphanumeric(s_WS_ACCT_RESPONSE, 242, 10, false), CS);
    }

    /** MQ-PUT-MESSAGE-OPTIONS's bytes, its typed fields written into them first. */
    private Field pack_f49_MQ_PUT_MESSAGE_OPTIONS() {
        Cobol.putText(Field.alphanumeric(s_MQ_PUT_MESSAGE_OPTIONS, 0, 4, false), f51_MQPMO_STRUCID, CS);
        Cobol.putBinary(Field.binary(s_MQ_PUT_MESSAGE_OPTIONS, 4, 9, 0, true, false), f52_MQPMO_VERSION);
        Cobol.putBinary(Field.binary(s_MQ_PUT_MESSAGE_OPTIONS, 8, 9, 0, true, false), f53_MQPMO_OPTIONS);
        Cobol.putBinary(Field.binary(s_MQ_PUT_MESSAGE_OPTIONS, 12, 9, 0, true, false), f54_MQPMO_TIMEOUT);
        Cobol.putBinary(Field.binary(s_MQ_PUT_MESSAGE_OPTIONS, 16, 9, 0, true, false), f55_MQPMO_CONTEXT);
        Cobol.putBinary(Field.binary(s_MQ_PUT_MESSAGE_OPTIONS, 20, 9, 0, true, false), f56_MQPMO_KNOWNDESTCOUNT);
        Cobol.putBinary(Field.binary(s_MQ_PUT_MESSAGE_OPTIONS, 24, 9, 0, true, false), f57_MQPMO_UNKNOWNDESTCOUNT);
        Cobol.putBinary(Field.binary(s_MQ_PUT_MESSAGE_OPTIONS, 28, 9, 0, true, false), f58_MQPMO_INVALIDDESTCOUNT);
        Cobol.putText(Field.alphanumeric(s_MQ_PUT_MESSAGE_OPTIONS, 32, 48, false), f59_MQPMO_RESOLVEDQNAME, CS);
        Cobol.putText(Field.alphanumeric(s_MQ_PUT_MESSAGE_OPTIONS, 80, 48, false), f60_MQPMO_RESOLVEDQMGRNAME, CS);
        return f49_MQ_PUT_MESSAGE_OPTIONS;
    }

    /** MQ-PUT-MESSAGE-OPTIONS's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_f49_MQ_PUT_MESSAGE_OPTIONS() {
        f51_MQPMO_STRUCID = Cobol.text(Field.alphanumeric(s_MQ_PUT_MESSAGE_OPTIONS, 0, 4, false), CS);
        f52_MQPMO_VERSION = Cobol.num(Field.binary(s_MQ_PUT_MESSAGE_OPTIONS, 4, 9, 0, true, false), CS).longValue();
        f53_MQPMO_OPTIONS = Cobol.num(Field.binary(s_MQ_PUT_MESSAGE_OPTIONS, 8, 9, 0, true, false), CS).longValue();
        f54_MQPMO_TIMEOUT = Cobol.num(Field.binary(s_MQ_PUT_MESSAGE_OPTIONS, 12, 9, 0, true, false), CS).longValue();
        f55_MQPMO_CONTEXT = Cobol.num(Field.binary(s_MQ_PUT_MESSAGE_OPTIONS, 16, 9, 0, true, false), CS).longValue();
        f56_MQPMO_KNOWNDESTCOUNT = Cobol.num(Field.binary(s_MQ_PUT_MESSAGE_OPTIONS, 20, 9, 0, true, false), CS).longValue();
        f57_MQPMO_UNKNOWNDESTCOUNT = Cobol.num(Field.binary(s_MQ_PUT_MESSAGE_OPTIONS, 24, 9, 0, true, false), CS).longValue();
        f58_MQPMO_INVALIDDESTCOUNT = Cobol.num(Field.binary(s_MQ_PUT_MESSAGE_OPTIONS, 28, 9, 0, true, false), CS).longValue();
        f59_MQPMO_RESOLVEDQNAME = Cobol.text(Field.alphanumeric(s_MQ_PUT_MESSAGE_OPTIONS, 32, 48, false), CS);
        f60_MQPMO_RESOLVEDQMGRNAME = Cobol.text(Field.alphanumeric(s_MQ_PUT_MESSAGE_OPTIONS, 80, 48, false), CS);
    }


    private static Long id_AccountRecord(byte[] rec) {
        Storage s = Storage.of(rec);
        return Cobol.num(Field.zoned(s, 0, 11, 0, false, false, false), CS).longValue();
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

    @SuppressWarnings("unchecked")
    private <E> DetCics.Store<E> store(String name) {
        if (CicsTask.undefinableFile(name) || task.undefinedInRegion(name)) {
            return DetCics.Store.undefined(CS);
        }
        return (DetCics.Store<E>) stores.computeIfAbsent(name, n -> switch (n) {
            case "ACCTDAT" -> new DetCics.Store<AccountRecord>(accountRecordRepository::findAll, e -> e.toRecord(CS), b -> AccountRecord.fromRecord(b, CS), e -> task.write("ACCTDAT", () -> accountRecordRepository.save(e)), e -> task.write("ACCTDAT", () -> accountRecordRepository.delete(e)), 0, 11, CS).withFindById(rec -> accountRecordRepository.findById(id_AccountRecord(rec))).withLengths(CicsTask.recordLengths("AccountRecord"));
            default -> throw new Hole("CICS file " + n + ": no store in the generated project");
        });
    }

    private static final java.util.Map<String, Integer> PARAGRAPHS = java.util.Map.ofEntries(
            java.util.Map.entry("5200-CLOSE-ERROR-QUEUE", 12),
            java.util.Map.entry("5100-CLOSE-OUTPUT-QUEUE", 11),
            java.util.Map.entry("5000-CLOSE-INPUT-QUEUE", 10),
            java.util.Map.entry("8000-TERMINATION", 9),
            java.util.Map.entry("9000-ERROR", 8),
            java.util.Map.entry("4100-PUT-REPLY", 7),
            java.util.Map.entry("4000-PROCESS-REQUEST-REPLY", 6),
            java.util.Map.entry("3000-GET-REQUEST", 5),
            java.util.Map.entry("4000-MAIN-PROCESS", 4),
            java.util.Map.entry("2100-OPEN-ERROR-QUEUE", 3),
            java.util.Map.entry("2400-OPEN-OUTPUT-QUEUE", 2),
            java.util.Map.entry("2300-OPEN-INPUT-QUEUE", 1),
            java.util.Map.entry("1000-CONTROL", 0)
    );

    private static int paragraph(String name) { return DetCics.paragraph(PARAGRAPHS, name); }

    /** A condition the command did not return in RESP: its HANDLE CONDITION label, or -1 (go on) when IGNOREd
     *  (#4414); else CICS's default action -- -1 for one whose default is to ignore it (#4413: EOC); else the
     *  ERROR label (#4502: IBM, HANDLE CONDITION: "if the default action for such a condition terminates the
     *  task abnormally, and the condition ERROR has been specified, the action for ERROR is taken"); else an
     *  abend, to this program's HANDLE ABEND exit or ending the task. */
    private int condition(String cond) { return DetCics.resolveCondition(handlers, task, cond, PARAGRAPHS, this::abended); }


    private final AccountRecordRepository accountRecordRepository;
    private final DatasetResolver datasets;
    private final CobolFiles files;
    private final MainframeClock clock;

    public Coacct01Service(AccountRecordRepository accountRecordRepository, DatasetResolver datasets, CobolFiles files, MainframeClock clock) {
        this.accountRecordRepository = accountRecordRepository;
        this.datasets = datasets;
        this.files = files;
        this.clock = clock;
    }

    /** WORKING-STORAGE (and every storage) as its VALUE clauses set it: each entry point starts from here. */
    private void initialState() {
        System.arraycopy(IMAGE_s_WS_CICS_RESP_CDS, 0, s_WS_CICS_RESP_CDS.bytes, 0, IMAGE_s_WS_CICS_RESP_CDS.length);
        System.arraycopy(IMAGE_s_WS_DATE_TIME, 0, s_WS_DATE_TIME.bytes, 0, IMAGE_s_WS_DATE_TIME.length);
        System.arraycopy(IMAGE_s_MQ_HCONN, 0, s_MQ_HCONN.bytes, 0, IMAGE_s_MQ_HCONN.length);
        System.arraycopy(IMAGE_s_MQ_CONDITION_CODE, 0, s_MQ_CONDITION_CODE.bytes, 0, IMAGE_s_MQ_CONDITION_CODE.length);
        System.arraycopy(IMAGE_s_MQ_REASON_CODE, 0, s_MQ_REASON_CODE.bytes, 0, IMAGE_s_MQ_REASON_CODE.length);
        System.arraycopy(IMAGE_s_MQ_HOBJ, 0, s_MQ_HOBJ.bytes, 0, IMAGE_s_MQ_HOBJ.length);
        System.arraycopy(IMAGE_s_MQ_OPTIONS, 0, s_MQ_OPTIONS.bytes, 0, IMAGE_s_MQ_OPTIONS.length);
        System.arraycopy(IMAGE_s_MQ_BUFFER_LENGTH, 0, s_MQ_BUFFER_LENGTH.bytes, 0, IMAGE_s_MQ_BUFFER_LENGTH.length);
        System.arraycopy(IMAGE_s_MQ_BUFFER, 0, s_MQ_BUFFER.bytes, 0, IMAGE_s_MQ_BUFFER.length);
        System.arraycopy(IMAGE_s_MQ_DATA_LENGTH, 0, s_MQ_DATA_LENGTH.bytes, 0, IMAGE_s_MQ_DATA_LENGTH.length);
        System.arraycopy(IMAGE_s_MQ_ERR_DISPLAY, 0, s_MQ_ERR_DISPLAY.bytes, 0, IMAGE_s_MQ_ERR_DISPLAY.length);
        System.arraycopy(IMAGE_s_MQ_GET_MESSAGE_OPTIONS, 0, s_MQ_GET_MESSAGE_OPTIONS.bytes, 0, IMAGE_s_MQ_GET_MESSAGE_OPTIONS.length);
        System.arraycopy(IMAGE_s_MQ_PUT_MESSAGE_OPTIONS, 0, s_MQ_PUT_MESSAGE_OPTIONS.bytes, 0, IMAGE_s_MQ_PUT_MESSAGE_OPTIONS.length);
        System.arraycopy(IMAGE_s_MQ_MESSAGE_DESCRIPTOR, 0, s_MQ_MESSAGE_DESCRIPTOR.bytes, 0, IMAGE_s_MQ_MESSAGE_DESCRIPTOR.length);
        System.arraycopy(IMAGE_s_MQ_OBJECT_DESCRIPTOR, 0, s_MQ_OBJECT_DESCRIPTOR.bytes, 0, IMAGE_s_MQ_OBJECT_DESCRIPTOR.length);
        System.arraycopy(IMAGE_s_MQ_CONSTANTS, 0, s_MQ_CONSTANTS.bytes, 0, IMAGE_s_MQ_CONSTANTS.length);
        System.arraycopy(IMAGE_s_MQ_GET_QUEUE_MESSAGE, 0, s_MQ_GET_QUEUE_MESSAGE.bytes, 0, IMAGE_s_MQ_GET_QUEUE_MESSAGE.length);
        System.arraycopy(IMAGE_s_QUEUE_INFO, 0, s_QUEUE_INFO.bytes, 0, IMAGE_s_QUEUE_INFO.length);
        System.arraycopy(IMAGE_s_INPUT_QUEUE_HANDLE, 0, s_INPUT_QUEUE_HANDLE.bytes, 0, IMAGE_s_INPUT_QUEUE_HANDLE.length);
        System.arraycopy(IMAGE_s_OUTPUT_QUEUE_HANDLE, 0, s_OUTPUT_QUEUE_HANDLE.bytes, 0, IMAGE_s_OUTPUT_QUEUE_HANDLE.length);
        System.arraycopy(IMAGE_s_ERROR_QUEUE_HANDLE, 0, s_ERROR_QUEUE_HANDLE.bytes, 0, IMAGE_s_ERROR_QUEUE_HANDLE.length);
        System.arraycopy(IMAGE_s_QMGR_HANDLE_CONN, 0, s_QMGR_HANDLE_CONN.bytes, 0, IMAGE_s_QMGR_HANDLE_CONN.length);
        System.arraycopy(IMAGE_s_REPLY_MESSAGE, 0, s_REPLY_MESSAGE.bytes, 0, IMAGE_s_REPLY_MESSAGE.length);
        System.arraycopy(IMAGE_s_REQUEST_MSG_COPY, 0, s_REQUEST_MSG_COPY.bytes, 0, IMAGE_s_REQUEST_MSG_COPY.length);
        System.arraycopy(IMAGE_s_WS_VARIABLES, 0, s_WS_VARIABLES.bytes, 0, IMAGE_s_WS_VARIABLES.length);
        System.arraycopy(IMAGE_s_WS_ACCT_RESPONSE, 0, s_WS_ACCT_RESPONSE.bytes, 0, IMAGE_s_WS_ACCT_RESPONSE.length);
        System.arraycopy(IMAGE_s_ACCOUNT_RECORD, 0, s_ACCOUNT_RECORD.bytes, 0, IMAGE_s_ACCOUNT_RECORD.length);
        System.arraycopy(IMAGE_s_DFHEIBLK, 0, s_DFHEIBLK.bytes, 0, IMAGE_s_DFHEIBLK.length);
        System.arraycopy(IMAGE_s_GG_RETURN_CODE, 0, s_GG_RETURN_CODE.bytes, 0, IMAGE_s_GG_RETURN_CODE.length);
        f1_WS_MQ_MSG_FLAG = "N";
        f2_WS_RESP_QUEUE_STS = "N";
        f3_WS_ERR_QUEUE_STS = "N";
        f4_WS_REPLY_QUEUE_STS = "N";
        f6_WS_CICS_RESP1_CD = 0L;
        f7_WS_CICS_RESP2_CD = 0L;
        f12_WS_MMDDYYYY = "          ";
        f13_WS_TIME = "        ";
        f14_MQ_QUEUE = "                                                ";
        f15_MQ_QUEUE_REPLY = "                                                ";
        f24_MQ_CORRELID = "                        ";
        f25_MQ_MSG_ID = "                        ";
        f26_MQ_MSG_COUNT = new BigDecimal("0");
        f27_SAVE_CORELID = "                        ";
        f28_SAVE_MSGID = "                        ";
        f29_SAVE_REPLY2Q = "                                                ";
        f31_MQ_ERROR_PARA = "                         ";
        f39_MQ_APPL_QUEUE_NAME = "                                                ";
        f42_MQGMO_STRUCID = "GMO ";
        f43_MQGMO_VERSION = 1L;
        f44_MQGMO_OPTIONS = 0L;
        f45_MQGMO_WAITINTERVAL = 0L;
        f46_MQGMO_SIGNAL1 = 0L;
        f47_MQGMO_SIGNAL2 = 0L;
        f48_MQGMO_RESOLVEDQNAME = "                                                ";
        f51_MQPMO_STRUCID = "PMO ";
        f52_MQPMO_VERSION = 1L;
        f53_MQPMO_OPTIONS = 0L;
        f54_MQPMO_TIMEOUT = -1L;
        f55_MQPMO_CONTEXT = 0L;
        f56_MQPMO_KNOWNDESTCOUNT = 0L;
        f57_MQPMO_UNKNOWNDESTCOUNT = 0L;
        f58_MQPMO_INVALIDDESTCOUNT = 0L;
        f59_MQPMO_RESOLVEDQNAME = "                                                ";
        f60_MQPMO_RESOLVEDQMGRNAME = "                                                ";
        f63_MQMD_STRUCID = "MD  ";
        f64_MQMD_VERSION = 1L;
        f65_MQMD_REPORT = 0L;
        f66_MQMD_MSGTYPE = 8L;
        f67_MQMD_EXPIRY = -1L;
        f68_MQMD_FEEDBACK = 0L;
        f69_MQMD_ENCODING = 785L;
        f70_MQMD_CODEDCHARSETID = 0L;
        f71_MQMD_FORMAT = "        ";
        f72_MQMD_PRIORITY = -1L;
        f73_MQMD_PERSISTENCE = 2L;
        f74_MQMD_MSGID = "\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000";
        f75_MQMD_CORRELID = "\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000";
        f76_MQMD_BACKOUTCOUNT = 0L;
        f77_MQMD_REPLYTOQ = "                                                ";
        f78_MQMD_REPLYTOQMGR = "                                                ";
        f79_MQMD_USERIDENTIFIER = "            ";
        f80_MQMD_ACCOUNTINGTOKEN = "\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000";
        f81_MQMD_APPLIDENTITYDATA = "                                ";
        f82_MQMD_PUTAPPLTYPE = 0L;
        f83_MQMD_PUTAPPLNAME = "                            ";
        f84_MQMD_PUTDATE = "        ";
        f85_MQMD_PUTTIME = "        ";
        f86_MQMD_APPLORIGINDATA = "    ";
        f89_MQOD_STRUCID = "OD  ";
        f90_MQOD_VERSION = 1L;
        f91_MQOD_OBJECTTYPE = 1L;
        f92_MQOD_OBJECTNAME = "                                                ";
        f93_MQOD_OBJECTQMGRNAME = "                                                ";
        f94_MQOD_DYNAMICQNAME = "CSQ.*                                           ";
        f95_MQOD_ALTERNATEUSERID = "            ";
        f97_MQCC_OK = 0L;
        f98_MQCC_WARNING = 1L;
        f99_MQCC_FAILED = 2L;
        f100_MQRC_NONE = 0L;
        f101_MQRC_BUFFER_LENGTH_ERROR = 2005L;
        f102_MQRC_HOBJ_ERROR = 2019L;
        f103_MQRC_NO_MSG_AVAILABLE = 2033L;
        f104_MQRC_NOT_OPEN_FOR_INPUT = 2037L;
        f105_MQRC_NOT_OPEN_FOR_OUTPUT = 2039L;
        f106_MQRC_OPTIONS_ERROR = 2046L;
        f107_MQRC_TRUNCATED_MSG_ACCEPTED = 2079L;
        f108_MQRC_TRUNCATED_MSG_FAILED = 2080L;
        f109_MQRC_UNKNOWN_OBJECT_NAME = 2085L;
        f110_MQOO_INPUT_AS_Q_DEF = 1L;
        f111_MQOO_INPUT_SHARED = 2L;
        f112_MQOO_INPUT_EXCLUSIVE = 4L;
        f113_MQOO_OUTPUT = 16L;
        f114_MQOO_SAVE_ALL_CONTEXT = 128L;
        f115_MQOO_PASS_IDENTITY_CONTEXT = 256L;
        f116_MQOO_PASS_ALL_CONTEXT = 512L;
        f117_MQOO_FAIL_IF_QUIESCING = 8192L;
        f118_MQGMO_NO_WAIT = 0L;
        f119_MQGMO_WAIT = 1L;
        f120_MQGMO_SYNCPOINT = 2L;
        f121_MQGMO_NO_SYNCPOINT = 4L;
        f122_MQGMO_ACCEPT_TRUNCATED_MSG = 64L;
        f123_MQGMO_FAIL_IF_QUIESCING = 8192L;
        f124_MQGMO_CONVERT = 16384L;
        f125_MQPMO_SYNCPOINT = 2L;
        f126_MQPMO_NO_SYNCPOINT = 4L;
        f127_MQPMO_DEFAULT_CONTEXT = 32L;
        f128_MQPMO_FAIL_IF_QUIESCING = 8192L;
        f129_MQPMO_NO_CONTEXT = 16384L;
        f130_MQCO_NONE = 0L;
        f131_MQMI_NONE = "\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000";
        f132_MQCI_NONE = "\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000";
        f133_MQFMT_NONE = "        ";
        f134_MQFMT_STRING = "MQSTR   ";
        f135_MQCCSI_Q_MGR = 0L;
        f136_MQMT_REQUEST = 1L;
        f137_MQMT_REPLY = 2L;
        f138_MQMT_DATAGRAM = 8L;
        f139_MQOT_Q = 1L;
        f140_MQPER_NOT_PERSISTENT = 0L;
        f141_MQPER_PERSISTENT = 1L;
        f142_MQPER_PERSISTENCE_AS_Q_DEF = 2L;
        f145_MQTM_STRUCID = "TM  ";
        f146_MQTM_VERSION = 1L;
        f147_MQTM_QNAME = "                                                ";
        f148_MQTM_PROCESSNAME = "                                                ";
        f149_MQTM_TRIGGERDATA = "                                                                ";
        f150_MQTM_APPLTYPE = 0L;
        f151_MQTM_APPLID = "                                                                                                                                                                                                                                                                ";
        f152_MQTM_ENVDATA = "                                                                                                                                ";
        f153_MQTM_USERDATA = "                                                                                                                                ";
        f155_QMGR_NAME = "                                                ";
        f156_INPUT_QUEUE_NAME = "                                                ";
        f157_REPLY_QUEUE_NAME = "                                                ";
        f158_ERROR_QUEUE_NAME = "                                                ";
        f163_QUEUE_MESSAGE = "                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        ";
        f164_REQUEST_MESSAGE = "                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        ";
        f166_ERROR_MESSAGE = "                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        ";
        f170_WS_FILLER = "                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         ";
        f172_LIT_ACCTFILENAME = "ACCTDAT ";
        f173_WS_RESP_CD = 0L;
        f174_WS_REAS_CD = 0L;
        f176_WS_CARD_RID_CARDNUM = "                ";
        f182_WS_ACCT_LBL = "ACCOUNT ID : ";
        f183_WS_ACCT_ID = new BigDecimal("0");
        f184_WS_STATUS_LBL = "ACCOUNT STATUS : ";
        f185_WS_ACCT_ACTIVE_STATUS = " ";
        f186_WS_CURR_BAL_LBL = "BALANCE : ";
        f188_WS_CRDT_LMT_LBL = "CREDIT LIMIT : ";
        f190_WS_CASH_LIMIT_LBL = "CASH LIMIT : ";
        f192_WS_OPEN_DATE_LBL = "OPEN DATE : ";
        f193_WS_ACCT_OPEN_DATE = "          ";
        f194_WS_EXPR_DATE_LBL = "EXPR DATE : ";
        f195_WS_ACCT_EXPIRAION_DATE = "          ";
        f196_WS_REISSUE_DT_LBL = "REIS DATE : ";
        f197_WS_ACCT_REISSUE_DATE = "          ";
        f198_WS_CURR_CYC_CREDIT_LBL = "CREDIT BAL : ";
        f200_WS_CURR_CYC_DEBIT_LBL = "DEBIT BAL : ";
        f202_WS_ACCT_GRP_LBL = "GROUP ID : ";
        f203_WS_ACCT_GROUP_ID = "          ";
        f206_ACCT_ACTIVE_STATUS = " ";
        f210_ACCT_OPEN_DATE = "          ";
        f211_ACCT_EXPIRAION_DATE = "          ";
        f212_ACCT_REISSUE_DATE = "          ";
        f215_ACCT_ADDR_ZIP = "          ";
        f216_ACCT_GROUP_ID = "          ";
    }

    /** The program run on its own (no JCL step, no CICS task, no caller): the PROCEDURE DIVISION from its
     *  initial storage; RETURN-CODE. */
    public int runProgram() {
        initialState();
        resetPerform();
        try {
            perform(0, 12);
        } catch (Goback g) {
            // the program ended
        }
        return Cobol.num(f250_GG_RETURN_CODE, CS).intValue();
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
            Cobol.move(task.transid(), f221_EIBTRNID, CS);
            Cobol.move(task.termid() == null ? "" : task.termid(), f223_EIBTRMID, CS);
            Cobol.store(f222_EIBTASKN, BigDecimal.valueOf(task.taskNumber()), false, CS);
            java.time.LocalDateTime now = task.now();
            Cobol.store(f220_EIBDATE, BigDecimal.valueOf((now.getYear() - 1900) * 1000L + now.getDayOfYear()), false, CS);
            Cobol.store(f219_EIBTIME, BigDecimal.valueOf(now.getHour() * 10000L + now.getMinute() * 100L + now.getSecond()), false, CS);
            switch (task.aid() == null ? "" : task.aid()) {
                default -> { }
            }
            Object ca = task.hasCommarea() ? task.commarea(Object.class) : null;
            int calen = 0;
            if (ca instanceof CarddemoCommarea) {
                calen = DetCics.eibCalen(task, 160);
            } else if (ca instanceof Cbstm03bLkM03bArea) {
                calen = DetCics.eibCalen(task, 1040);
            } else if (ca instanceof CoactupcWsThisProgcommarea) {
                calen = DetCics.eibCalen(task, 873);
            } else if (ca instanceof Copaua0cDfhcommarea) {
                calen = DetCics.eibCalen(task, 4096);
            }
            if (calen == 0 && task.linkArea() != null) {
                calen = DetCics.eibCalen(task, task.linkArea().length);
            }
            Cobol.store(f226_EIBCALEN, BigDecimal.valueOf(calen), false, CS);
            try {
                perform(0, 12);
            } catch (Goback g) {
                // RETURN / XCTL / an abend ended the program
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

    public void handleTransaction(String transid) {
        CicsTask.Region region = CicsTask.region();
        CicsTask task = region.transaction(transid, null);
        region.run(task, "COACCT01", this::runTask);
    }

    public void handleTransaction(String transid, byte[] area) {
        CicsTask.Region region = CicsTask.region();
        CicsTask task = region.transaction(transid, null, area);
        region.run(task, "COACCT01", this::runTask);
        lastAnswerBytes = task.returnedBytes();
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
                perform(0, 12);
            } catch (Goback g) {
                // the program ended
            }
            return Cobol.num(f250_GG_RETURN_CODE, CS).intValue();
        } finally {
            Cobol.swapTruncBinary(truncBefore);
            Cobol.swapNumprocPfd(pfdBefore);
        }
    }

    @Override
    protected int paragraphCount() { return 13; }

    {
        performLimit = 255;  // C20: a PERFORM nested past GnuCOBOL's stack check stops the run
    }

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
            default: throw new IllegalStateException("paragraph " + i);
        }
    }

    /** 1000-CONTROL. */
    private int p0() {
        // MOVE SPACES TO INPUT-QUEUE-NAME QMGR-NAME QUEUE-MESSAGE
        f156_INPUT_QUEUE_NAME = "                                                ";
        f155_QMGR_NAME = "                                                ";
        f163_QUEUE_MESSAGE = "                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        ";
        // INITIALIZE MQ-ERR-DISPLAY
        pack_f30_MQ_ERR_DISPLAY();
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f30_MQ_ERR_DISPLAY.storage(), f30_MQ_ERR_DISPLAY.offset() + 0, 25, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f30_MQ_ERR_DISPLAY.storage(), f30_MQ_ERR_DISPLAY.offset() + 27, 25, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f30_MQ_ERR_DISPLAY.storage(), f30_MQ_ERR_DISPLAY.offset() + 54, 2, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f30_MQ_ERR_DISPLAY.storage(), f30_MQ_ERR_DISPLAY.offset() + 58, 5, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f30_MQ_ERR_DISPLAY.storage(), f30_MQ_ERR_DISPLAY.offset() + 65, 48, false), CS);
        unpack_f30_MQ_ERR_DISPLAY();
        // PERFORM 2100-OPEN-ERROR-QUEUE
        perform(3, 3);
        // EXEC CICS RETRIEVE INTO(MQTM) RESP(WS-CICS-RESP1-CD) RESP2(WS-CICS-RESP2-CD) END-EXEC
        pack_f144_MQTM();
        CicsTask.RetrieveResult retrieved1 = task.retrieve(684, false, false, false);
        if (retrieved1.data() != null) DetCics.put(f144_MQTM, DetCics.fromRegion(retrieved1.data(), REGION, CS));
        Cobol.store(f247_EIBRESP, BigDecimal.valueOf(DetCics.resp(retrieved1.resp())), false, CS);
        Cobol.store(f248_EIBRESP2, BigDecimal.valueOf(0), false, CS);
        f6_WS_CICS_RESP1_CD = Cobol.binary(BigDecimal.valueOf(DetCics.resp(retrieved1.resp())), 8, true, false, CS);
        f7_WS_CICS_RESP2_CD = Cobol.binary(BigDecimal.valueOf(0), 8, true, false, CS);
        unpack_f144_MQTM();
        // IF WS-CICS-RESP1-CD = DFHRESP(NORMAL)
        if (f6_WS_CICS_RESP1_CD == 0L) {
            // MOVE MQTM-QNAME TO INPUT-QUEUE-NAME
            f156_INPUT_QUEUE_NAME = f147_MQTM_QNAME;
            // MOVE 'CARD.DEMO.REPLY.ACCT' TO REPLY-QUEUE-NAME
            f157_REPLY_QUEUE_NAME = "CARD.DEMO.REPLY.ACCT                            ";
        } else {
            // MOVE 'CICS RETREIVE' TO MQ-ERROR-PARA
            f31_MQ_ERROR_PARA = "CICS RETREIVE            ";
            // MOVE WS-CICS-RESP1-CD TO WS-CICS-RESP1-CD-D
            Cobol.move(BigDecimal.valueOf(f6_WS_CICS_RESP1_CD), f8_WS_CICS_RESP1_CD_D, CS);
            // MOVE WS-CICS-RESP2-CD TO WS-CICS-RESP2-CD
            f7_WS_CICS_RESP2_CD = Cobol.binary(BigDecimal.valueOf(f7_WS_CICS_RESP2_CD), 8, true, false, CS);
            // STRING 'RESP: ', WS-CICS-RESP1-CD-D , WS-CICS-RESP2-CD-D, 'END' DELIMITED BY SIZE INTO MQ-APPL-RETURN-MESSAGE
            Cobol.string(f33_MQ_APPL_RETURN_MESSAGE, null, CS, Cobol.StringPart.size("RESP: ", CS), Cobol.StringPart.size(f8_WS_CICS_RESP1_CD_D), Cobol.StringPart.size(f9_WS_CICS_RESP2_CD_D), Cobol.StringPart.size("END", CS));
            // PERFORM 9000-ERROR
            perform(8, 8);
            // PERFORM 8000-TERMINATION
            perform(9, 9);
        }
        // PERFORM 2300-OPEN-INPUT-QUEUE
        perform(1, 1);
        // PERFORM 2400-OPEN-OUTPUT-QUEUE
        perform(2, 2);
        // PERFORM 3000-GET-REQUEST
        perform(5, 5);
        // PERFORM 4000-MAIN-PROCESS UNTIL NO-MORE-MSGS
        while (!(isNoMoreMsgs())) {
            perform(4, 4);
        }
        // PERFORM 8000-TERMINATION
        perform(9, 9);
        return 1;
    }

    /** 2300-OPEN-INPUT-QUEUE. */
    private int p1() {
        // MOVE SPACES TO MQOD-OBJECTQMGRNAME
        f93_MQOD_OBJECTQMGRNAME = "                                                ";
        // MOVE INPUT-QUEUE-NAME TO MQOD-OBJECTNAME
        f92_MQOD_OBJECTNAME = f156_INPUT_QUEUE_NAME;
        // COMPUTE MQ-OPTIONS = MQOO-INPUT-SHARED + MQOO-SAVE-ALL-CONTEXT + MQOO-FAIL-IF-QUIESCING
        BigDecimal v2 = Cobol.align(BigDecimal.valueOf(f111_MQOO_INPUT_SHARED).add(BigDecimal.valueOf(f114_MQOO_SAVE_ALL_CONTEXT)), 0).add(BigDecimal.valueOf(f117_MQOO_FAIL_IF_QUIESCING));
        Cobol.store(f20_MQ_OPTIONS, v2, false, CS);
        // CALL 'MQOPEN' USING QMGR-HANDLE-CONN MQ-OBJECT-DESCRIPTOR MQ-OPTIONS MQ-HOBJ MQ-CONDITION-CODE MQ-REASON-CODE
        pack_f87_MQ_OBJECT_DESCRIPTOR();
        com.gitgalaxy.modernized.cobolrt.cics.DetMq.mqopen(task, f162_QMGR_HANDLE_CONN, f87_MQ_OBJECT_DESCRIPTOR, f20_MQ_OPTIONS, f19_MQ_HOBJ, f17_MQ_CONDITION_CODE, f18_MQ_REASON_CODE);
        unpack_f87_MQ_OBJECT_DESCRIPTOR();
        // EVALUATE MQ-CONDITION-CODE
        if ((BigDecimal.valueOf(f97_MQCC_OK).compareTo(Cobol.num(f17_MQ_CONDITION_CODE, CS)) == 0)) {
            // MOVE MQ-CONDITION-CODE TO MQ-APPL-CONDITION-CODE
            Cobol.move(f17_MQ_CONDITION_CODE, f35_MQ_APPL_CONDITION_CODE, CS);
            // MOVE MQ-REASON-CODE TO MQ-APPL-REASON-CODE
            Cobol.move(f18_MQ_REASON_CODE, f37_MQ_APPL_REASON_CODE, CS);
            // MOVE MQ-HOBJ TO INPUT-QUEUE-HANDLE
            Cobol.move(f19_MQ_HOBJ, f159_INPUT_QUEUE_HANDLE, CS);
            // SET REPLY-QUEUE-OPEN TO TRUE
            f4_WS_REPLY_QUEUE_STS = "Y";
        } else if (true) {
            // MOVE MQ-CONDITION-CODE TO MQ-APPL-CONDITION-CODE
            Cobol.move(f17_MQ_CONDITION_CODE, f35_MQ_APPL_CONDITION_CODE, CS);
            // MOVE MQ-REASON-CODE TO MQ-APPL-REASON-CODE
            Cobol.move(f18_MQ_REASON_CODE, f37_MQ_APPL_REASON_CODE, CS);
            // MOVE INPUT-QUEUE-NAME TO MQ-APPL-QUEUE-NAME
            f39_MQ_APPL_QUEUE_NAME = f156_INPUT_QUEUE_NAME;
            // MOVE 'INP MQOPEN ERR' TO MQ-APPL-RETURN-MESSAGE
            Cobol.move("INP MQOPEN ERR", f33_MQ_APPL_RETURN_MESSAGE, CS);
            // PERFORM 9000-ERROR
            perform(8, 8);
            // PERFORM 8000-TERMINATION
            perform(9, 9);
        }
        return 2;
    }

    /** 2400-OPEN-OUTPUT-QUEUE. */
    private int p2() {
        // MOVE SPACES TO MQOD-OBJECTQMGRNAME
        f93_MQOD_OBJECTQMGRNAME = "                                                ";
        // MOVE REPLY-QUEUE-NAME TO MQOD-OBJECTNAME
        f92_MQOD_OBJECTNAME = f157_REPLY_QUEUE_NAME;
        // COMPUTE MQ-OPTIONS = MQOO-OUTPUT + MQOO-PASS-ALL-CONTEXT + MQOO-FAIL-IF-QUIESCING
        BigDecimal v3 = Cobol.align(BigDecimal.valueOf(f113_MQOO_OUTPUT).add(BigDecimal.valueOf(f116_MQOO_PASS_ALL_CONTEXT)), 0).add(BigDecimal.valueOf(f117_MQOO_FAIL_IF_QUIESCING));
        Cobol.store(f20_MQ_OPTIONS, v3, false, CS);
        // CALL 'MQOPEN' USING QMGR-HANDLE-CONN MQ-OBJECT-DESCRIPTOR MQ-OPTIONS MQ-HOBJ MQ-CONDITION-CODE MQ-REASON-CODE
        pack_f87_MQ_OBJECT_DESCRIPTOR();
        com.gitgalaxy.modernized.cobolrt.cics.DetMq.mqopen(task, f162_QMGR_HANDLE_CONN, f87_MQ_OBJECT_DESCRIPTOR, f20_MQ_OPTIONS, f19_MQ_HOBJ, f17_MQ_CONDITION_CODE, f18_MQ_REASON_CODE);
        unpack_f87_MQ_OBJECT_DESCRIPTOR();
        // EVALUATE MQ-CONDITION-CODE
        if ((BigDecimal.valueOf(f97_MQCC_OK).compareTo(Cobol.num(f17_MQ_CONDITION_CODE, CS)) == 0)) {
            // MOVE MQ-CONDITION-CODE TO MQ-APPL-CONDITION-CODE
            Cobol.move(f17_MQ_CONDITION_CODE, f35_MQ_APPL_CONDITION_CODE, CS);
            // MOVE MQ-REASON-CODE TO MQ-APPL-REASON-CODE
            Cobol.move(f18_MQ_REASON_CODE, f37_MQ_APPL_REASON_CODE, CS);
            // MOVE MQ-HOBJ TO OUTPUT-QUEUE-HANDLE
            Cobol.move(f19_MQ_HOBJ, f160_OUTPUT_QUEUE_HANDLE, CS);
            // SET RESP-QUEUE-OPEN TO TRUE
            f2_WS_RESP_QUEUE_STS = "Y";
        } else if (true) {
            // MOVE MQ-CONDITION-CODE TO MQ-APPL-CONDITION-CODE
            Cobol.move(f17_MQ_CONDITION_CODE, f35_MQ_APPL_CONDITION_CODE, CS);
            // MOVE MQ-REASON-CODE TO MQ-APPL-REASON-CODE
            Cobol.move(f18_MQ_REASON_CODE, f37_MQ_APPL_REASON_CODE, CS);
            // MOVE REPLY-QUEUE-NAME TO MQ-APPL-QUEUE-NAME
            f39_MQ_APPL_QUEUE_NAME = f157_REPLY_QUEUE_NAME;
            // MOVE 'OUT MQOPEN ERR' TO MQ-APPL-RETURN-MESSAGE
            Cobol.move("OUT MQOPEN ERR", f33_MQ_APPL_RETURN_MESSAGE, CS);
            // PERFORM 9000-ERROR
            perform(8, 8);
            // PERFORM 8000-TERMINATION
            perform(9, 9);
        }
        return 3;
    }

    /** 2100-OPEN-ERROR-QUEUE. */
    private int p3() {
        // MOVE 'CARD.DEMO.ERROR' TO ERROR-QUEUE-NAME
        f158_ERROR_QUEUE_NAME = "CARD.DEMO.ERROR                                 ";
        // MOVE SPACES TO MQOD-OBJECTQMGRNAME
        f93_MQOD_OBJECTQMGRNAME = "                                                ";
        // MOVE ERROR-QUEUE-NAME TO MQOD-OBJECTNAME
        f92_MQOD_OBJECTNAME = f158_ERROR_QUEUE_NAME;
        // COMPUTE MQ-OPTIONS = MQOO-OUTPUT + MQOO-PASS-ALL-CONTEXT + MQOO-FAIL-IF-QUIESCING
        BigDecimal v4 = Cobol.align(BigDecimal.valueOf(f113_MQOO_OUTPUT).add(BigDecimal.valueOf(f116_MQOO_PASS_ALL_CONTEXT)), 0).add(BigDecimal.valueOf(f117_MQOO_FAIL_IF_QUIESCING));
        Cobol.store(f20_MQ_OPTIONS, v4, false, CS);
        // CALL 'MQOPEN' USING QMGR-HANDLE-CONN MQ-OBJECT-DESCRIPTOR MQ-OPTIONS MQ-HOBJ MQ-CONDITION-CODE MQ-REASON-CODE
        pack_f87_MQ_OBJECT_DESCRIPTOR();
        com.gitgalaxy.modernized.cobolrt.cics.DetMq.mqopen(task, f162_QMGR_HANDLE_CONN, f87_MQ_OBJECT_DESCRIPTOR, f20_MQ_OPTIONS, f19_MQ_HOBJ, f17_MQ_CONDITION_CODE, f18_MQ_REASON_CODE);
        unpack_f87_MQ_OBJECT_DESCRIPTOR();
        // EVALUATE MQ-CONDITION-CODE
        if ((BigDecimal.valueOf(f97_MQCC_OK).compareTo(Cobol.num(f17_MQ_CONDITION_CODE, CS)) == 0)) {
            // MOVE MQ-CONDITION-CODE TO MQ-APPL-CONDITION-CODE
            Cobol.move(f17_MQ_CONDITION_CODE, f35_MQ_APPL_CONDITION_CODE, CS);
            // MOVE MQ-REASON-CODE TO MQ-APPL-REASON-CODE
            Cobol.move(f18_MQ_REASON_CODE, f37_MQ_APPL_REASON_CODE, CS);
            // MOVE MQ-HOBJ TO ERROR-QUEUE-HANDLE
            Cobol.move(f19_MQ_HOBJ, f161_ERROR_QUEUE_HANDLE, CS);
            // SET ERR-QUEUE-OPEN TO TRUE
            f3_WS_ERR_QUEUE_STS = "Y";
        } else if (true) {
            // MOVE MQ-CONDITION-CODE TO MQ-APPL-CONDITION-CODE
            Cobol.move(f17_MQ_CONDITION_CODE, f35_MQ_APPL_CONDITION_CODE, CS);
            // MOVE MQ-REASON-CODE TO MQ-APPL-REASON-CODE
            Cobol.move(f18_MQ_REASON_CODE, f37_MQ_APPL_REASON_CODE, CS);
            // MOVE ERROR-QUEUE-NAME TO MQ-APPL-QUEUE-NAME
            f39_MQ_APPL_QUEUE_NAME = f158_ERROR_QUEUE_NAME;
            // MOVE 'ERR MQOPEN ERR' TO MQ-APPL-RETURN-MESSAGE
            Cobol.move("ERR MQOPEN ERR", f33_MQ_APPL_RETURN_MESSAGE, CS);
            // DISPLAY MQ-ERR-DISPLAY
            pack_f30_MQ_ERR_DISPLAY();
            Sysout.display(Cobol.displayText(f30_MQ_ERR_DISPLAY, CS));
            unpack_f30_MQ_ERR_DISPLAY();
            // PERFORM 8000-TERMINATION
            perform(9, 9);
        }
        return 4;
    }

    /** 4000-MAIN-PROCESS. */
    private int p4() {
        // EXEC CICS SYNCPOINT END-EXEC
        int[] planned5 = task.planned("SYNCPOINT", "-");
        if (planned5[0] == 0) task.syncpoint();
        Cobol.store(f247_EIBRESP, BigDecimal.valueOf(planned5[0]), false, CS);
        Cobol.store(f248_EIBRESP2, BigDecimal.valueOf(planned5[1]), false, CS);
        if (planned5[0] != 0) {
            int to = condition(DetCics.condition(planned5[0]));
            if (to >= 0) return GOTO | to;
        }
        // PERFORM 3000-GET-REQUEST
        perform(5, 5);
        return 5;
    }

    /** 3000-GET-REQUEST. */
    private int p5() {
        // MOVE 5000 TO MQGMO-WAITINTERVAL
        f45_MQGMO_WAITINTERVAL = 5000L;
        // MOVE SPACES TO MQ-CORRELID
        f24_MQ_CORRELID = "                        ";
        // MOVE SPACES TO MQ-MSG-ID
        f25_MQ_MSG_ID = "                        ";
        // MOVE INPUT-QUEUE-NAME TO MQ-QUEUE
        f14_MQ_QUEUE = f156_INPUT_QUEUE_NAME;
        // MOVE INPUT-QUEUE-HANDLE TO MQ-HOBJ
        Cobol.move(f159_INPUT_QUEUE_HANDLE, f19_MQ_HOBJ, CS);
        // MOVE 1000 TO MQ-BUFFER-LENGTH
        Cobol.move(D1000, f21_MQ_BUFFER_LENGTH, CS);
        // MOVE MQMI-NONE TO MQMD-MSGID
        f74_MQMD_MSGID = f131_MQMI_NONE;
        // MOVE MQCI-NONE TO MQMD-CORRELID
        f75_MQMD_CORRELID = f132_MQCI_NONE;
        // INITIALIZE REQUEST-MSG-COPY REPLACING NUMERIC BY ZEROES
        pack_f167_REQUEST_MSG_COPY();
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f167_REQUEST_MSG_COPY.storage(), f167_REQUEST_MSG_COPY.offset() + 4, 11, 0, false, false, false), CS);
        unpack_f167_REQUEST_MSG_COPY();
        // COMPUTE MQGMO-OPTIONS = MQGMO-SYNCPOINT + MQGMO-FAIL-IF-QUIESCING + MQGMO-CONVERT + MQGMO-WAIT
        BigDecimal v6 = Cobol.align(Cobol.align(BigDecimal.valueOf(f120_MQGMO_SYNCPOINT).add(BigDecimal.valueOf(f123_MQGMO_FAIL_IF_QUIESCING)), 0).add(BigDecimal.valueOf(f124_MQGMO_CONVERT)), 0).add(BigDecimal.valueOf(f119_MQGMO_WAIT));
        f44_MQGMO_OPTIONS = Cobol.binary(v6, 9, true, false, CS);
        // CALL 'MQGET' USING MQ-HCONN MQ-HOBJ MQ-MESSAGE-DESCRIPTOR MQ-GET-MESSAGE-OPTIONS MQ-BUFFER-LENGTH MQ-BUFFER MQ-DATA-LENGTH MQ-CONDITION-CODE MQ-REASON
        pack_f61_MQ_MESSAGE_DESCRIPTOR();
        pack_f40_MQ_GET_MESSAGE_OPTIONS();
        com.gitgalaxy.modernized.cobolrt.cics.DetMq.mqget(task, f16_MQ_HCONN, f19_MQ_HOBJ, f61_MQ_MESSAGE_DESCRIPTOR, f40_MQ_GET_MESSAGE_OPTIONS, f21_MQ_BUFFER_LENGTH, f22_MQ_BUFFER, f23_MQ_DATA_LENGTH, f17_MQ_CONDITION_CODE, f18_MQ_REASON_CODE);
        unpack_f61_MQ_MESSAGE_DESCRIPTOR();
        unpack_f40_MQ_GET_MESSAGE_OPTIONS();
        // IF MQ-CONDITION-CODE = MQCC-OK
        if (BigDecimal.valueOf(f97_MQCC_OK).compareTo(Cobol.num(f17_MQ_CONDITION_CODE, CS)) == 0) {
            // MOVE MQMD-MSGID TO MQ-MSG-ID
            f25_MQ_MSG_ID = f74_MQMD_MSGID;
            // MOVE MQMD-CORRELID TO MQ-CORRELID
            f24_MQ_CORRELID = f75_MQMD_CORRELID;
            // MOVE MQMD-REPLYTOQ TO MQ-QUEUE-REPLY
            f15_MQ_QUEUE_REPLY = f77_MQMD_REPLYTOQ;
            // MOVE MQ-CONDITION-CODE TO MQ-APPL-CONDITION-CODE
            Cobol.move(f17_MQ_CONDITION_CODE, f35_MQ_APPL_CONDITION_CODE, CS);
            // MOVE MQ-REASON-CODE TO MQ-APPL-REASON-CODE
            Cobol.move(f18_MQ_REASON_CODE, f37_MQ_APPL_REASON_CODE, CS);
            // MOVE MQ-BUFFER TO REQUEST-MESSAGE
            f164_REQUEST_MESSAGE = Cobol.moveText(f22_MQ_BUFFER, 1000, CS);
            // MOVE MQ-CORRELID TO SAVE-CORELID
            f27_SAVE_CORELID = f24_MQ_CORRELID;
            // MOVE MQ-QUEUE-REPLY TO SAVE-REPLY2Q
            f29_SAVE_REPLY2Q = f15_MQ_QUEUE_REPLY;
            // MOVE MQ-MSG-ID TO SAVE-MSGID
            f28_SAVE_MSGID = f25_MQ_MSG_ID;
            // MOVE REQUEST-MESSAGE TO REQUEST-MSG-COPY
            pack_f167_REQUEST_MSG_COPY();
            Cobol.move(f164_REQUEST_MESSAGE, f167_REQUEST_MSG_COPY, CS);
            unpack_f167_REQUEST_MSG_COPY();
            // PERFORM 4000-PROCESS-REQUEST-REPLY
            perform(6, 6);
            // ADD 1 TO MQ-MSG-COUNT
            BigDecimal t7 = D1;
            f26_MQ_MSG_COUNT = Cobol.zoned(f26_MQ_MSG_COUNT.add(t7), 9, 0, false, false, CS);
        } else {
            // ELSE IF MQ-REASON-CODE = MQRC-NO-MSG-AVAILABLE
            if (BigDecimal.valueOf(f103_MQRC_NO_MSG_AVAILABLE).compareTo(Cobol.num(f18_MQ_REASON_CODE, CS)) == 0) {
                // SET NO-MORE-MSGS TO TRUE
                f1_WS_MQ_MSG_FLAG = "Y";
            } else {
                // MOVE MQ-CONDITION-CODE TO MQ-APPL-CONDITION-CODE
                Cobol.move(f17_MQ_CONDITION_CODE, f35_MQ_APPL_CONDITION_CODE, CS);
                // MOVE MQ-REASON-CODE TO MQ-APPL-REASON-CODE
                Cobol.move(f18_MQ_REASON_CODE, f37_MQ_APPL_REASON_CODE, CS);
                // MOVE INPUT-QUEUE-NAME TO MQ-APPL-QUEUE-NAME
                f39_MQ_APPL_QUEUE_NAME = f156_INPUT_QUEUE_NAME;
                // MOVE 'INP MQGET ERR:' TO MQ-APPL-RETURN-MESSAGE
                Cobol.move("INP MQGET ERR:", f33_MQ_APPL_RETURN_MESSAGE, CS);
                // PERFORM 9000-ERROR
                perform(8, 8);
                // PERFORM 8000-TERMINATION
                perform(9, 9);
            }
        }
        return 6;
    }

    /** 4000-PROCESS-REQUEST-REPLY. */
    private int p6() {
        // MOVE SPACES TO REPLY-MESSAGE
        Cobol.moveFigurative(Figurative.SPACES, f165_REPLY_MESSAGE, CS);
        // INITIALIZE WS-DATE-TIME REPLACING NUMERIC BY ZEROES
        pack_f10_WS_DATE_TIME();
        Cobol.moveFigurative(Figurative.ZEROS, Field.packed(f10_WS_DATE_TIME.storage(), f10_WS_DATE_TIME.offset() + 0, 15, 0, true), CS);
        unpack_f10_WS_DATE_TIME();
        // IF WS-FUNC = 'INQA' AND WS-KEY > ZEROES
        if ((Cobol.compare(f168_WS_FUNC, "INQA", CS) == 0 && Cobol.cmpNum(f169_WS_KEY, CS).compareTo(BigDecimal.ZERO) > 0)) {
            // MOVE WS-KEY TO WS-CARD-RID-ACCT-ID
            Cobol.move(f169_WS_KEY, f179_WS_CARD_RID_ACCT_ID, CS);
            // EXEC CICS READ DATASET (LIT-ACCTFILENAME) RIDFLD (WS-CARD-RID-ACCT-ID-X) KEYLENGTH (LENGTH OF WS-CARD-RID-ACCT-ID-X) INTO (ACCOUNT-RECORD) LENGTH (LEN
            pack_f204_ACCOUNT_RECORD();
            byte[] rec10 = DetCics.bytes(f180_WS_CARD_RID_ACCT_ID_X);
            CicsTask.FileRead<byte[]> read9 = task.read(f172_LIT_ACCTFILENAME.stripTrailing(), () -> store(f172_LIT_ACCTFILENAME.stripTrailing()).find(rec10));
            if (read9.record() != null) {
                DetCics.put(f204_ACCOUNT_RECORD, read9.record());
            }
            Cobol.store(f247_EIBRESP, BigDecimal.valueOf(read9.resp()), false, CS);
            Cobol.store(f248_EIBRESP2, BigDecimal.valueOf(read9.resp2()), false, CS);
            f173_WS_RESP_CD = Cobol.binary(BigDecimal.valueOf(read9.resp()), 9, true, false, CS);
            f174_WS_REAS_CD = Cobol.binary(BigDecimal.valueOf(read9.resp2()), 9, true, false, CS);
            unpack_f204_ACCOUNT_RECORD();
            // EVALUATE WS-RESP-CD
            if ((f173_WS_RESP_CD == 0L)) {
                // MOVE ACCT-ID TO WS-ACCT-ID
                f183_WS_ACCT_ID = Cobol.zoned(Cobol.num(f205_ACCT_ID, CS), 11, 0, false, false, CS);
                // MOVE ACCT-ACTIVE-STATUS TO WS-ACCT-ACTIVE-STATUS
                f185_WS_ACCT_ACTIVE_STATUS = f206_ACCT_ACTIVE_STATUS;
                // MOVE ACCT-CURR-BAL TO WS-ACCT-CURR-BAL
                Cobol.move(f207_ACCT_CURR_BAL, f187_WS_ACCT_CURR_BAL, CS);
                // MOVE ACCT-CREDIT-LIMIT TO WS-ACCT-CREDIT-LIMIT
                Cobol.move(f208_ACCT_CREDIT_LIMIT, f189_WS_ACCT_CREDIT_LIMIT, CS);
                // MOVE ACCT-CASH-CREDIT-LIMIT TO WS-ACCT-CASH-CREDIT-LIMIT
                Cobol.move(f209_ACCT_CASH_CREDIT_LIMIT, f191_WS_ACCT_CASH_CREDIT_LIMIT, CS);
                // MOVE ACCT-OPEN-DATE TO WS-ACCT-OPEN-DATE
                f193_WS_ACCT_OPEN_DATE = f210_ACCT_OPEN_DATE;
                // MOVE ACCT-EXPIRAION-DATE TO WS-ACCT-EXPIRAION-DATE
                f195_WS_ACCT_EXPIRAION_DATE = f211_ACCT_EXPIRAION_DATE;
                // MOVE ACCT-REISSUE-DATE TO WS-ACCT-REISSUE-DATE
                f197_WS_ACCT_REISSUE_DATE = f212_ACCT_REISSUE_DATE;
                // MOVE ACCT-CURR-CYC-CREDIT TO WS-ACCT-CURR-CYC-CREDIT
                Cobol.move(f213_ACCT_CURR_CYC_CREDIT, f199_WS_ACCT_CURR_CYC_CREDIT, CS);
                // MOVE ACCT-CURR-CYC-DEBIT TO WS-ACCT-CURR-CYC-DEBIT
                Cobol.move(f214_ACCT_CURR_CYC_DEBIT, f201_WS_ACCT_CURR_CYC_DEBIT, CS);
                // MOVE ACCT-GROUP-ID TO WS-ACCT-GROUP-ID
                f203_WS_ACCT_GROUP_ID = f216_ACCT_GROUP_ID;
                // MOVE WS-ACCT-RESPONSE TO REPLY-MESSAGE
                pack_f181_WS_ACCT_RESPONSE();
                Cobol.move(f181_WS_ACCT_RESPONSE, f165_REPLY_MESSAGE, CS);
                // PERFORM 4100-PUT-REPLY
                perform(7, 7);
            } else if ((f173_WS_RESP_CD == 13L)) {
                // STRING 'INVALID REQUEST PARAMETERS ' 'ACCT ID : 'WS-KEY DELIMITED BY SIZE INTO REPLY-MESSAGE
                Cobol.string(f165_REPLY_MESSAGE, null, CS, Cobol.StringPart.size("INVALID REQUEST PARAMETERS ", CS), Cobol.StringPart.size("ACCT ID : ", CS), Cobol.StringPart.size(f169_WS_KEY));
                // PERFORM 4100-PUT-REPLY
                perform(7, 7);
            } else if (true) {
                // MOVE WS-RESP-CD TO MQ-APPL-CONDITION-CODE
                Cobol.move(BigDecimal.valueOf(f173_WS_RESP_CD), f35_MQ_APPL_CONDITION_CODE, CS);
                // MOVE WS-REAS-CD TO MQ-APPL-REASON-CODE
                Cobol.move(BigDecimal.valueOf(f174_WS_REAS_CD), f37_MQ_APPL_REASON_CODE, CS);
                // MOVE INPUT-QUEUE-NAME TO MQ-APPL-QUEUE-NAME
                f39_MQ_APPL_QUEUE_NAME = f156_INPUT_QUEUE_NAME;
                // MOVE 'ERROR WHILE READING ACCTFILE' TO MQ-APPL-RETURN-MESSAGE
                Cobol.move("ERROR WHILE READING ACCTFILE", f33_MQ_APPL_RETURN_MESSAGE, CS);
                // PERFORM 9000-ERROR
                perform(8, 8);
                // PERFORM 8000-TERMINATION
                perform(9, 9);
            }
        } else {
            // STRING 'INVALID REQUEST PARAMETERS ' 'ACCT ID : 'WS-KEY 'FUNCTION : 'WS-FUNC DELIMITED BY SIZE INTO REPLY-MESSAGE
            Cobol.string(f165_REPLY_MESSAGE, null, CS, Cobol.StringPart.size("INVALID REQUEST PARAMETERS ", CS), Cobol.StringPart.size("ACCT ID : ", CS), Cobol.StringPart.size(f169_WS_KEY), Cobol.StringPart.size("FUNCTION : ", CS), Cobol.StringPart.size(f168_WS_FUNC));
            // PERFORM 4100-PUT-REPLY
            perform(7, 7);
        }
        return 7;
    }

    /** 4100-PUT-REPLY. */
    private int p7() {
        // MOVE REPLY-MESSAGE TO MQ-BUFFER
        Cobol.move(f165_REPLY_MESSAGE, f22_MQ_BUFFER, CS);
        // MOVE 1000 TO MQ-BUFFER-LENGTH
        Cobol.move(D1000, f21_MQ_BUFFER_LENGTH, CS);
        // MOVE SAVE-MSGID TO MQMD-MSGID
        f74_MQMD_MSGID = f28_SAVE_MSGID;
        // MOVE SAVE-CORELID TO MQMD-CORRELID
        f75_MQMD_CORRELID = f27_SAVE_CORELID;
        // MOVE MQFMT-STRING TO MQMD-FORMAT
        f71_MQMD_FORMAT = f134_MQFMT_STRING;
        // COMPUTE MQMD-CODEDCHARSETID = MQCCSI-Q-MGR
        BigDecimal v11 = BigDecimal.valueOf(f135_MQCCSI_Q_MGR);
        f70_MQMD_CODEDCHARSETID = Cobol.binary(v11, 9, true, false, CS);
        // COMPUTE MQPMO-OPTIONS = MQPMO-SYNCPOINT + MQPMO-DEFAULT-CONTEXT + MQPMO-FAIL-IF-QUIESCING
        BigDecimal v12 = Cobol.align(BigDecimal.valueOf(f125_MQPMO_SYNCPOINT).add(BigDecimal.valueOf(f127_MQPMO_DEFAULT_CONTEXT)), 0).add(BigDecimal.valueOf(f128_MQPMO_FAIL_IF_QUIESCING));
        f53_MQPMO_OPTIONS = Cobol.binary(v12, 9, true, false, CS);
        // CALL 'MQPUT' USING MQ-HCONN OUTPUT-QUEUE-HANDLE MQ-MESSAGE-DESCRIPTOR MQ-PUT-MESSAGE-OPTIONS MQ-BUFFER-LENGTH MQ-BUFFER MQ-CONDITION-CODE MQ-REASON-CO
        pack_f61_MQ_MESSAGE_DESCRIPTOR();
        pack_f49_MQ_PUT_MESSAGE_OPTIONS();
        com.gitgalaxy.modernized.cobolrt.cics.DetMq.mqput(task, f16_MQ_HCONN, f160_OUTPUT_QUEUE_HANDLE, f61_MQ_MESSAGE_DESCRIPTOR, f49_MQ_PUT_MESSAGE_OPTIONS, f21_MQ_BUFFER_LENGTH, f22_MQ_BUFFER, f17_MQ_CONDITION_CODE, f18_MQ_REASON_CODE);
        unpack_f61_MQ_MESSAGE_DESCRIPTOR();
        unpack_f49_MQ_PUT_MESSAGE_OPTIONS();
        // EVALUATE MQ-CONDITION-CODE
        if ((BigDecimal.valueOf(f97_MQCC_OK).compareTo(Cobol.num(f17_MQ_CONDITION_CODE, CS)) == 0)) {
            // MOVE MQ-CONDITION-CODE TO MQ-APPL-CONDITION-CODE
            Cobol.move(f17_MQ_CONDITION_CODE, f35_MQ_APPL_CONDITION_CODE, CS);
            // MOVE MQ-REASON-CODE TO MQ-APPL-REASON-CODE
            Cobol.move(f18_MQ_REASON_CODE, f37_MQ_APPL_REASON_CODE, CS);
        } else if (true) {
            // MOVE MQ-CONDITION-CODE TO MQ-APPL-CONDITION-CODE
            Cobol.move(f17_MQ_CONDITION_CODE, f35_MQ_APPL_CONDITION_CODE, CS);
            // MOVE MQ-REASON-CODE TO MQ-APPL-REASON-CODE
            Cobol.move(f18_MQ_REASON_CODE, f37_MQ_APPL_REASON_CODE, CS);
            // MOVE REPLY-QUEUE-NAME TO MQ-APPL-QUEUE-NAME
            f39_MQ_APPL_QUEUE_NAME = f157_REPLY_QUEUE_NAME;
            // MOVE 'MQPUT ERR' TO MQ-APPL-RETURN-MESSAGE
            Cobol.move("MQPUT ERR", f33_MQ_APPL_RETURN_MESSAGE, CS);
            // PERFORM 9000-ERROR
            perform(8, 8);
            // PERFORM 8000-TERMINATION
            perform(9, 9);
        }
        return 8;
    }

    /** 9000-ERROR. */
    private int p8() {
        // MOVE MQ-ERR-DISPLAY TO ERROR-MESSAGE
        pack_f30_MQ_ERR_DISPLAY();
        f166_ERROR_MESSAGE = Cobol.moveText(f30_MQ_ERR_DISPLAY, 1000, CS);
        // MOVE ERROR-MESSAGE TO MQ-BUFFER
        Cobol.move(f166_ERROR_MESSAGE, f22_MQ_BUFFER, CS);
        // MOVE 1000 TO MQ-BUFFER-LENGTH
        Cobol.move(D1000, f21_MQ_BUFFER_LENGTH, CS);
        // MOVE MQFMT-STRING TO MQMD-FORMAT
        f71_MQMD_FORMAT = f134_MQFMT_STRING;
        // COMPUTE MQMD-CODEDCHARSETID = MQCCSI-Q-MGR
        BigDecimal v13 = BigDecimal.valueOf(f135_MQCCSI_Q_MGR);
        f70_MQMD_CODEDCHARSETID = Cobol.binary(v13, 9, true, false, CS);
        // COMPUTE MQPMO-OPTIONS = MQPMO-SYNCPOINT + MQPMO-DEFAULT-CONTEXT + MQPMO-FAIL-IF-QUIESCING
        BigDecimal v14 = Cobol.align(BigDecimal.valueOf(f125_MQPMO_SYNCPOINT).add(BigDecimal.valueOf(f127_MQPMO_DEFAULT_CONTEXT)), 0).add(BigDecimal.valueOf(f128_MQPMO_FAIL_IF_QUIESCING));
        f53_MQPMO_OPTIONS = Cobol.binary(v14, 9, true, false, CS);
        // CALL 'MQPUT' USING MQ-HCONN ERROR-QUEUE-HANDLE MQ-MESSAGE-DESCRIPTOR MQ-PUT-MESSAGE-OPTIONS MQ-BUFFER-LENGTH MQ-BUFFER MQ-CONDITION-CODE MQ-REASON-COD
        pack_f61_MQ_MESSAGE_DESCRIPTOR();
        pack_f49_MQ_PUT_MESSAGE_OPTIONS();
        com.gitgalaxy.modernized.cobolrt.cics.DetMq.mqput(task, f16_MQ_HCONN, f161_ERROR_QUEUE_HANDLE, f61_MQ_MESSAGE_DESCRIPTOR, f49_MQ_PUT_MESSAGE_OPTIONS, f21_MQ_BUFFER_LENGTH, f22_MQ_BUFFER, f17_MQ_CONDITION_CODE, f18_MQ_REASON_CODE);
        unpack_f61_MQ_MESSAGE_DESCRIPTOR();
        unpack_f49_MQ_PUT_MESSAGE_OPTIONS();
        // EVALUATE MQ-CONDITION-CODE
        if ((BigDecimal.valueOf(f97_MQCC_OK).compareTo(Cobol.num(f17_MQ_CONDITION_CODE, CS)) == 0)) {
            // MOVE MQ-CONDITION-CODE TO MQ-APPL-CONDITION-CODE
            Cobol.move(f17_MQ_CONDITION_CODE, f35_MQ_APPL_CONDITION_CODE, CS);
            // MOVE MQ-REASON-CODE TO MQ-APPL-REASON-CODE
            Cobol.move(f18_MQ_REASON_CODE, f37_MQ_APPL_REASON_CODE, CS);
        } else if (true) {
            // MOVE MQ-CONDITION-CODE TO MQ-APPL-CONDITION-CODE
            Cobol.move(f17_MQ_CONDITION_CODE, f35_MQ_APPL_CONDITION_CODE, CS);
            // MOVE MQ-REASON-CODE TO MQ-APPL-REASON-CODE
            Cobol.move(f18_MQ_REASON_CODE, f37_MQ_APPL_REASON_CODE, CS);
            // MOVE ERROR-QUEUE-NAME TO MQ-APPL-QUEUE-NAME
            f39_MQ_APPL_QUEUE_NAME = f158_ERROR_QUEUE_NAME;
            // MOVE 'MQPUT ERR' TO MQ-APPL-RETURN-MESSAGE
            Cobol.move("MQPUT ERR", f33_MQ_APPL_RETURN_MESSAGE, CS);
            // DISPLAY MQ-ERR-DISPLAY
            pack_f30_MQ_ERR_DISPLAY();
            Sysout.display(Cobol.displayText(f30_MQ_ERR_DISPLAY, CS));
            unpack_f30_MQ_ERR_DISPLAY();
            // PERFORM 8000-TERMINATION
            perform(9, 9);
        }
        return 9;
    }

    /** 8000-TERMINATION. */
    private int p9() {
        // IF REPLY-QUEUE-OPEN
        if (isReplyQueueOpen()) {
            // PERFORM 5000-CLOSE-INPUT-QUEUE
            perform(10, 10);
        }
        // IF RESP-QUEUE-OPEN
        if (isRespQueueOpen()) {
            // PERFORM 5100-CLOSE-OUTPUT-QUEUE
            perform(11, 11);
        }
        // IF ERR-QUEUE-OPEN
        if (isErrQueueOpen()) {
            // PERFORM 5200-CLOSE-ERROR-QUEUE
            perform(12, 12);
        }
        // EXEC CICS RETURN END-EXEC
        caBack.run();
        task.returnTransid(null, null);
        if (true) throw new Goback();
        // GOBACK
        if (true) throw new Goback();
        return 10;
    }

    /** 5000-CLOSE-INPUT-QUEUE. */
    private int p10() {
        // MOVE INPUT-QUEUE-NAME TO MQ-QUEUE
        f14_MQ_QUEUE = f156_INPUT_QUEUE_NAME;
        // MOVE INPUT-QUEUE-HANDLE TO MQ-HOBJ
        Cobol.move(f159_INPUT_QUEUE_HANDLE, f19_MQ_HOBJ, CS);
        // COMPUTE MQ-OPTIONS = MQCO-NONE
        BigDecimal v15 = BigDecimal.valueOf(f130_MQCO_NONE);
        Cobol.store(f20_MQ_OPTIONS, v15, false, CS);
        // CALL 'MQCLOSE' USING MQ-HCONN MQ-HOBJ MQ-OPTIONS MQ-CONDITION-CODE MQ-REASON-CODE
        com.gitgalaxy.modernized.cobolrt.cics.DetMq.mqclose(task, f16_MQ_HCONN, f19_MQ_HOBJ, f20_MQ_OPTIONS, f17_MQ_CONDITION_CODE, f18_MQ_REASON_CODE);
        // EVALUATE MQ-CONDITION-CODE
        if ((BigDecimal.valueOf(f97_MQCC_OK).compareTo(Cobol.num(f17_MQ_CONDITION_CODE, CS)) == 0)) {
            // MOVE MQ-CONDITION-CODE TO MQ-APPL-CONDITION-CODE
            Cobol.move(f17_MQ_CONDITION_CODE, f35_MQ_APPL_CONDITION_CODE, CS);
            // MOVE MQ-REASON-CODE TO MQ-APPL-REASON-CODE
            Cobol.move(f18_MQ_REASON_CODE, f37_MQ_APPL_REASON_CODE, CS);
        } else if (true) {
            // MOVE MQ-CONDITION-CODE TO MQ-APPL-CONDITION-CODE
            Cobol.move(f17_MQ_CONDITION_CODE, f35_MQ_APPL_CONDITION_CODE, CS);
            // MOVE MQ-REASON-CODE TO MQ-APPL-REASON-CODE
            Cobol.move(f18_MQ_REASON_CODE, f37_MQ_APPL_REASON_CODE, CS);
            // MOVE INPUT-QUEUE-NAME TO MQ-APPL-QUEUE-NAME
            f39_MQ_APPL_QUEUE_NAME = f156_INPUT_QUEUE_NAME;
            // MOVE 'MQCLOSE ERR' TO MQ-APPL-RETURN-MESSAGE
            Cobol.move("MQCLOSE ERR", f33_MQ_APPL_RETURN_MESSAGE, CS);
            // PERFORM 8000-TERMINATION
            perform(9, 9);
        }
        return 11;
    }

    /** 5100-CLOSE-OUTPUT-QUEUE. */
    private int p11() {
        // MOVE REPLY-QUEUE-NAME TO MQ-QUEUE
        f14_MQ_QUEUE = f157_REPLY_QUEUE_NAME;
        // MOVE OUTPUT-QUEUE-HANDLE TO MQ-HOBJ
        Cobol.move(f160_OUTPUT_QUEUE_HANDLE, f19_MQ_HOBJ, CS);
        // COMPUTE MQ-OPTIONS = MQCO-NONE
        BigDecimal v16 = BigDecimal.valueOf(f130_MQCO_NONE);
        Cobol.store(f20_MQ_OPTIONS, v16, false, CS);
        // CALL 'MQCLOSE' USING MQ-HCONN MQ-HOBJ MQ-OPTIONS MQ-CONDITION-CODE MQ-REASON-CODE
        com.gitgalaxy.modernized.cobolrt.cics.DetMq.mqclose(task, f16_MQ_HCONN, f19_MQ_HOBJ, f20_MQ_OPTIONS, f17_MQ_CONDITION_CODE, f18_MQ_REASON_CODE);
        // EVALUATE MQ-CONDITION-CODE
        if ((BigDecimal.valueOf(f97_MQCC_OK).compareTo(Cobol.num(f17_MQ_CONDITION_CODE, CS)) == 0)) {
            // MOVE MQ-CONDITION-CODE TO MQ-APPL-CONDITION-CODE
            Cobol.move(f17_MQ_CONDITION_CODE, f35_MQ_APPL_CONDITION_CODE, CS);
            // MOVE MQ-REASON-CODE TO MQ-APPL-REASON-CODE
            Cobol.move(f18_MQ_REASON_CODE, f37_MQ_APPL_REASON_CODE, CS);
        } else if (true) {
            // MOVE MQ-CONDITION-CODE TO MQ-APPL-CONDITION-CODE
            Cobol.move(f17_MQ_CONDITION_CODE, f35_MQ_APPL_CONDITION_CODE, CS);
            // MOVE MQ-REASON-CODE TO MQ-APPL-REASON-CODE
            Cobol.move(f18_MQ_REASON_CODE, f37_MQ_APPL_REASON_CODE, CS);
            // MOVE INPUT-QUEUE-NAME TO MQ-APPL-QUEUE-NAME
            f39_MQ_APPL_QUEUE_NAME = f156_INPUT_QUEUE_NAME;
            // MOVE 'MQCLOSE ERR' TO MQ-APPL-RETURN-MESSAGE
            Cobol.move("MQCLOSE ERR", f33_MQ_APPL_RETURN_MESSAGE, CS);
            // PERFORM 8000-TERMINATION
            perform(9, 9);
        }
        return 12;
    }

    /** 5200-CLOSE-ERROR-QUEUE. */
    private int p12() {
        // MOVE ERROR-QUEUE-NAME TO MQ-QUEUE
        f14_MQ_QUEUE = f158_ERROR_QUEUE_NAME;
        // MOVE ERROR-QUEUE-HANDLE TO MQ-HOBJ
        Cobol.move(f161_ERROR_QUEUE_HANDLE, f19_MQ_HOBJ, CS);
        // COMPUTE MQ-OPTIONS = MQCO-NONE
        BigDecimal v17 = BigDecimal.valueOf(f130_MQCO_NONE);
        Cobol.store(f20_MQ_OPTIONS, v17, false, CS);
        // CALL 'MQCLOSE' USING MQ-HCONN MQ-HOBJ MQ-OPTIONS MQ-CONDITION-CODE MQ-REASON-CODE
        com.gitgalaxy.modernized.cobolrt.cics.DetMq.mqclose(task, f16_MQ_HCONN, f19_MQ_HOBJ, f20_MQ_OPTIONS, f17_MQ_CONDITION_CODE, f18_MQ_REASON_CODE);
        // EVALUATE MQ-CONDITION-CODE
        if ((BigDecimal.valueOf(f97_MQCC_OK).compareTo(Cobol.num(f17_MQ_CONDITION_CODE, CS)) == 0)) {
            // MOVE MQ-CONDITION-CODE TO MQ-APPL-CONDITION-CODE
            Cobol.move(f17_MQ_CONDITION_CODE, f35_MQ_APPL_CONDITION_CODE, CS);
            // MOVE MQ-REASON-CODE TO MQ-APPL-REASON-CODE
            Cobol.move(f18_MQ_REASON_CODE, f37_MQ_APPL_REASON_CODE, CS);
        } else if (true) {
            // MOVE MQ-CONDITION-CODE TO MQ-APPL-CONDITION-CODE
            Cobol.move(f17_MQ_CONDITION_CODE, f35_MQ_APPL_CONDITION_CODE, CS);
            // MOVE MQ-REASON-CODE TO MQ-APPL-REASON-CODE
            Cobol.move(f18_MQ_REASON_CODE, f37_MQ_APPL_REASON_CODE, CS);
            // MOVE ERROR-QUEUE-NAME TO MQ-APPL-QUEUE-NAME
            f39_MQ_APPL_QUEUE_NAME = f158_ERROR_QUEUE_NAME;
            // MOVE 'MQCLOSE ERR' TO MQ-APPL-RETURN-MESSAGE
            Cobol.move("MQCLOSE ERR", f33_MQ_APPL_RETURN_MESSAGE, CS);
            // PERFORM 9000-ERROR
            perform(8, 8);
            // PERFORM 8000-TERMINATION
            perform(9, 9);
        }
        return 13;
    }

    /** 88 NO-MORE-MSGS of WS-MQ-MSG-FLAG. */
    private boolean isNoMoreMsgs() { return f1_WS_MQ_MSG_FLAG.equals("Y"); }

    /** 88 REPLY-QUEUE-OPEN of WS-REPLY-QUEUE-STS. */
    private boolean isReplyQueueOpen() { return f4_WS_REPLY_QUEUE_STS.equals("Y"); }

    /** 88 RESP-QUEUE-OPEN of WS-RESP-QUEUE-STS. */
    private boolean isRespQueueOpen() { return f2_WS_RESP_QUEUE_STS.equals("Y"); }

    /** 88 ERR-QUEUE-OPEN of WS-ERR-QUEUE-STS. */
    private boolean isErrQueueOpen() { return f3_WS_ERR_QUEUE_STS.equals("Y"); }

}
