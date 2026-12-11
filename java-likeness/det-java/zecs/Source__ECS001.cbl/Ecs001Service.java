// gitgalaxy-det-port: COBOL ECS001 (ECS001.cbl), translated by rule, statement for statement
package com.gitgalaxy.modernized.service;

import com.gitgalaxy.modernized.cobolrt.standalone.CobolAbend;
import com.gitgalaxy.modernized.cobolrt.standalone.Sysout;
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
import com.gitgalaxy.modernized.dto.contract.*;
import com.gitgalaxy.modernized.entity.vsam.*;
import com.gitgalaxy.modernized.repository.vsam.*;
import java.math.BigDecimal;
import java.nio.charset.Charset;
import java.util.Base64;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * ECS001: a deterministic port (gitgalaxy/tools/cobol_to_java/det). Storage is the program's own bytes;
 * each statement is the runtime's (cobolrt) rule for it; untranslated statements throw Hole.
 * Statements: 105, translated 105, holes 0.
 */
@Service
public class Ecs001Service extends DetProgram implements Ecs001ServicePort {

    private static final Charset CS = Cobol.recordCharset(CobolRecords.charset());
    public static final String COBOLRT_VERSION = "0.1.0";
    public static final CobolProfile PROFILE = new CobolProfile(CobolProfile.TruncMode.STD, CobolProfile.NumprocMode.NOPFD, CobolProfile.ArithMode.COMPAT, false, false, false, "IBM037", CobolProfile.ZonedataMode.PFD);
    private static final BigDecimal D0 = new BigDecimal("0");
    private static final BigDecimal D6 = new BigDecimal("6");
    private static final BigDecimal D1 = new BigDecimal("1");
    private static final BigDecimal DM1 = new BigDecimal("-1");
    private static final BigDecimal D2 = new BigDecimal("2");
    private static final BigDecimal D24 = new BigDecimal("24");
    private final Cobol.Dc DC_2 = new Cobol.Dc("2");

    private static final byte[] IMAGE_s_SESSION_TOKEN = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICA="));
    private static final byte[] IMAGE_s_ECS_KEY = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_ECS_KEY_LEN = Base64.getDecoder().decode(String.join("",
            "AAAAAA=="));
    private static final byte[] IMAGE_s_TERM_DATA_LEN = Base64.getDecoder().decode(String.join("",
            "AAA="));
    private static final byte[] IMAGE_s_BODY_DATA = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_BODY_DATA_LEN = Base64.getDecoder().decode(String.join("",
            "AAAAAA=="));
    private static final byte[] IMAGE_s_ECS_DATA = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_ECS_DATA_LEN = Base64.getDecoder().decode(String.join("",
            "AAAAAA=="));
    private static final byte[] IMAGE_s_PATH_NAME = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_PATH_NAME_LEN = Base64.getDecoder().decode(String.join("",
            "AAAAAA=="));
    private static final byte[] IMAGE_s_HTTP_STATUS_LEN = Base64.getDecoder().decode(String.join("",
            "AAAAAA=="));
    private static final byte[] IMAGE_s_HTTP_STATUS_TEXT = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_I = Base64.getDecoder().decode(String.join("",
            "AAA="));
    private static final byte[] IMAGE_s_MEDIA_TYPE = Base64.getDecoder().decode(String.join("",
            "dGV4dC9wbGFpbiAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_INPUT_PARMS = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_TERM_DATA = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_CICS_MSG = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICBFSUJSRVNQPTAwMDAgRUlCUkVTUDI9MDAwMA=="));
    private static final byte[] IMAGE_s_CICS_MSG2 = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgSFRUUD0wMDA6ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_DFHEIBLK = Base64.getDecoder().decode(String.join("",
            "AAAADAAAAAwgICAgAAAADCAgICAAAAAAAAAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgIAAAAAAAAAAAIA=="));
    private static final byte[] IMAGE_s_GG_RETURN_CODE = Base64.getDecoder().decode(String.join("",
            "AAA="));
    private static final byte[] IMAGE_s_TERM_IDX = Base64.getDecoder().decode(String.join("",
            "AAAAAQ=="));
    private final Storage s_SESSION_TOKEN = new Storage(IMAGE_s_SESSION_TOKEN.length);
    private final Storage s_ECS_KEY = new Storage(IMAGE_s_ECS_KEY.length);
    private final Storage s_ECS_KEY_LEN = new Storage(IMAGE_s_ECS_KEY_LEN.length);
    private final Storage s_TERM_DATA_LEN = new Storage(IMAGE_s_TERM_DATA_LEN.length);
    private final Storage s_BODY_DATA = new Storage(IMAGE_s_BODY_DATA.length);
    private final Storage s_BODY_DATA_LEN = new Storage(IMAGE_s_BODY_DATA_LEN.length);
    private final Storage s_ECS_DATA = new Storage(IMAGE_s_ECS_DATA.length);
    private final Storage s_ECS_DATA_LEN = new Storage(IMAGE_s_ECS_DATA_LEN.length);
    private final Storage s_PATH_NAME = new Storage(IMAGE_s_PATH_NAME.length);
    private final Storage s_PATH_NAME_LEN = new Storage(IMAGE_s_PATH_NAME_LEN.length);
    private final Storage s_HTTP_STATUS_LEN = new Storage(IMAGE_s_HTTP_STATUS_LEN.length);
    private final Storage s_HTTP_STATUS_TEXT = new Storage(IMAGE_s_HTTP_STATUS_TEXT.length);
    private final Storage s_I = new Storage(IMAGE_s_I.length);
    private final Storage s_MEDIA_TYPE = new Storage(IMAGE_s_MEDIA_TYPE.length);
    private final Storage s_INPUT_PARMS = new Storage(IMAGE_s_INPUT_PARMS.length);
    private final Storage s_TERM_DATA = new Storage(IMAGE_s_TERM_DATA.length);
    private final Storage s_CICS_MSG = new Storage(IMAGE_s_CICS_MSG.length);
    private final Storage s_CICS_MSG2 = new Storage(IMAGE_s_CICS_MSG2.length);
    private final Storage s_DFHEIBLK = new Storage(IMAGE_s_DFHEIBLK.length);
    private final Storage s_GG_RETURN_CODE = new Storage(IMAGE_s_GG_RETURN_CODE.length);
    private final Storage s_TERM_IDX = new Storage(IMAGE_s_TERM_IDX.length);

    private final Field f2_SESSION_TOKEN = Field.alphanumeric(s_SESSION_TOKEN, 0, 8, false);
    private final Field f3_ECS_KEY = Field.alphanumeric(s_ECS_KEY, 0, 80, false);
    private final Field f4_ECS_KEY_LEN = Field.binary(s_ECS_KEY_LEN, 0, 9, 0, false, false);
    private final Field f5_TERM_DATA_LEN = Field.binary(s_TERM_DATA_LEN, 0, 4, 0, false, false);
    private final Field f6_BODY_DATA = Field.alphanumeric(s_BODY_DATA, 0, 3000, false);
    private final Field f7_BODY_DATA_LEN = Field.binary(s_BODY_DATA_LEN, 0, 9, 0, false, false);
    private final Field f8_ECS_DATA = Field.alphanumeric(s_ECS_DATA, 0, 3000, false);
    private final Field f9_ECS_DATA_LEN = Field.binary(s_ECS_DATA_LEN, 0, 9, 0, false, false);
    private final Field f10_PATH_NAME = Field.alphanumeric(s_PATH_NAME, 0, 400, false);
    private final Field f11_PATH_NAME_LEN = Field.binary(s_PATH_NAME_LEN, 0, 9, 0, false, false);
    private final Field f13_HTTP_STATUS_LEN = Field.binary(s_HTTP_STATUS_LEN, 0, 9, 0, false, false);
    private final Field f14_HTTP_STATUS_TEXT = Field.alphanumeric(s_HTTP_STATUS_TEXT, 0, 100, false);
    private final Field f16_I = Field.binary(s_I, 0, 4, 0, false, false);
    private final Field f17_MEDIA_TYPE = Field.alphanumeric(s_MEDIA_TYPE, 0, 56, false);
    private final Field f18_INPUT_PARMS = Field.group(s_INPUT_PARMS, 0, 160);
    private final Field f19_INPUT_PARM1 = Field.alphanumeric(s_INPUT_PARMS, 0, 80, false);
    private final Field f20_INPUT_PARM2 = Field.alphanumeric(s_INPUT_PARMS, 80, 80, false);
    private final Field f21_TERM_DATA = Field.group(s_TERM_DATA, 0, 1920);
    private final Field f22_TERM_LINES = Field.alphanumeric(s_TERM_DATA, 0, 80, false);
    private final Field f23_CICS_MSG = Field.group(s_CICS_MSG, 0, 61);
    private final Field f29_CICS_MSG2 = Field.group(s_CICS_MSG2, 0, 61);
    private final Field f36_EIBTIME = Field.packed(s_DFHEIBLK, 0, 7, 0, true);
    private final Field f37_EIBDATE = Field.packed(s_DFHEIBLK, 4, 7, 0, true);
    private final Field f38_EIBTRNID = Field.alphanumeric(s_DFHEIBLK, 8, 4, false);
    private final Field f39_EIBTASKN = Field.packed(s_DFHEIBLK, 12, 7, 0, true);
    private final Field f40_EIBTRMID = Field.alphanumeric(s_DFHEIBLK, 16, 4, false);
    private final Field f43_EIBCALEN = Field.binary(s_DFHEIBLK, 24, 4, 0, true, false);
    private final Field f64_EIBRESP = Field.binary(s_DFHEIBLK, 76, 8, 0, true, false);
    private final Field f65_EIBRESP2 = Field.binary(s_DFHEIBLK, 80, 8, 0, true, false);
    private final Field f67_GG_RETURN_CODE = Field.binary(s_GG_RETURN_CODE, 0, 4, 0, true, false);
    private final Field f68_TERM_IDX = Field.binary(s_TERM_IDX, 0, 9, 0, true, false);
    private String f1_URIMAP_NAME;  // URIMAP-NAME PIC X(08)
    private long f12_HTTP_STATUS_CODE;  // HTTP-STATUS-CODE PIC 9(04) BINARY
    private long f15_METHOD_CDVA;  // METHOD-CDVA PIC 9(09) BINARY
    private String f24_CICS_MSG_TEXT;  // CICS-MSG-TEXT PIC X(34)
    private BigDecimal f26_CICS_MSG_RESP;  // CICS-MSG-RESP PIC 9(04) DISPLAY
    private BigDecimal f28_CICS_MSG_RESP2;  // CICS-MSG-RESP2 PIC 9(04) DISPLAY
    private String f30_CICS_MSG_HTTP;  // CICS-MSG-HTTP PIC X(20)
    private BigDecimal f32_CICS_MSG_CODE;  // CICS-MSG-CODE PIC 9(03) DISPLAY
    private String f34_CICS_MSG_STATUS;  // CICS-MSG-STATUS PIC X(31)
    /** CICS-MSG's bytes, its typed fields written into them first. */
    private Field pack_f23_CICS_MSG() {
        Cobol.putText(Field.alphanumeric(s_CICS_MSG, 0, 34, false), f24_CICS_MSG_TEXT, CS);
        Cobol.store(Field.zoned(s_CICS_MSG, 43, 4, 0, false, false, false), f26_CICS_MSG_RESP, false, CS);
        Cobol.store(Field.zoned(s_CICS_MSG, 57, 4, 0, false, false, false), f28_CICS_MSG_RESP2, false, CS);
        return f23_CICS_MSG;
    }

    /** CICS-MSG's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_f23_CICS_MSG() {
        f24_CICS_MSG_TEXT = Cobol.text(Field.alphanumeric(s_CICS_MSG, 0, 34, false), CS);
    }

    /** CICS-MSG2's bytes, its typed fields written into them first. */
    private Field pack_f29_CICS_MSG2() {
        Cobol.putText(Field.alphanumeric(s_CICS_MSG2, 0, 20, false), f30_CICS_MSG_HTTP, CS);
        Cobol.store(Field.zoned(s_CICS_MSG2, 26, 3, 0, false, false, false), f32_CICS_MSG_CODE, false, CS);
        Cobol.putText(Field.alphanumeric(s_CICS_MSG2, 30, 31, false), f34_CICS_MSG_STATUS, CS);
        return f29_CICS_MSG2;
    }

    /** CICS-MSG2's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_f29_CICS_MSG2() {
        f30_CICS_MSG_HTTP = Cobol.text(Field.alphanumeric(s_CICS_MSG2, 0, 20, false), CS);
        f34_CICS_MSG_STATUS = Cobol.text(Field.alphanumeric(s_CICS_MSG2, 30, 31, false), CS);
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
            java.util.Map.entry("Z1000-EXIT", 16),
            java.util.Map.entry("Z1000-EXIT-PROGRAM", 15),
            java.util.Map.entry("A6000-EXIT", 14),
            java.util.Map.entry("A6000-DISPLAY-RESULTS", 13),
            java.util.Map.entry("A5000-EXIT", 12),
            java.util.Map.entry("A5000-CLOSE-CONNECTION", 11),
            java.util.Map.entry("A4100-EXIT", 10),
            java.util.Map.entry("A4100-GET-EXISTING-PATH", 9),
            java.util.Map.entry("A4000-EXIT", 8),
            java.util.Map.entry("A4000-EXECUTE-SERVICE", 7),
            java.util.Map.entry("A3000-EXIT", 6),
            java.util.Map.entry("A3000-OPEN-CONNECTION", 5),
            java.util.Map.entry("A2000-EXIT", 4),
            java.util.Map.entry("A2000-SETUP-ECS-REQUEST", 3),
            java.util.Map.entry("A1000-EXIT", 2),
            java.util.Map.entry("A1000-GET-INPUT-REQUEST", 1),
            java.util.Map.entry("(MAIN)", 0)
    );

    private static int paragraph(String name) { return DetCics.paragraph(PARAGRAPHS, name); }

    /** A condition the command did not return in RESP: its HANDLE CONDITION label, or -1 (go on) when IGNOREd
     *  (#4414); else CICS's default action -- -1 for one whose default is to ignore it (#4413: EOC); else the
     *  ERROR label (#4502: IBM, HANDLE CONDITION: "if the default action for such a condition terminates the
     *  task abnormally, and the condition ERROR has been specified, the action for ERROR is taken"); else an
     *  abend, to this program's HANDLE ABEND exit or ending the task. */
    private int condition(String cond) { return DetCics.resolveCondition(handlers, task, cond, PARAGRAPHS, this::abended); }



    public Ecs001Service() {
    }

    /** WORKING-STORAGE (and every storage) as its VALUE clauses set it: each entry point starts from here. */
    private void initialState() {
        System.arraycopy(IMAGE_s_SESSION_TOKEN, 0, s_SESSION_TOKEN.bytes, 0, IMAGE_s_SESSION_TOKEN.length);
        System.arraycopy(IMAGE_s_ECS_KEY, 0, s_ECS_KEY.bytes, 0, IMAGE_s_ECS_KEY.length);
        System.arraycopy(IMAGE_s_ECS_KEY_LEN, 0, s_ECS_KEY_LEN.bytes, 0, IMAGE_s_ECS_KEY_LEN.length);
        System.arraycopy(IMAGE_s_TERM_DATA_LEN, 0, s_TERM_DATA_LEN.bytes, 0, IMAGE_s_TERM_DATA_LEN.length);
        System.arraycopy(IMAGE_s_BODY_DATA, 0, s_BODY_DATA.bytes, 0, IMAGE_s_BODY_DATA.length);
        System.arraycopy(IMAGE_s_BODY_DATA_LEN, 0, s_BODY_DATA_LEN.bytes, 0, IMAGE_s_BODY_DATA_LEN.length);
        System.arraycopy(IMAGE_s_ECS_DATA, 0, s_ECS_DATA.bytes, 0, IMAGE_s_ECS_DATA.length);
        System.arraycopy(IMAGE_s_ECS_DATA_LEN, 0, s_ECS_DATA_LEN.bytes, 0, IMAGE_s_ECS_DATA_LEN.length);
        System.arraycopy(IMAGE_s_PATH_NAME, 0, s_PATH_NAME.bytes, 0, IMAGE_s_PATH_NAME.length);
        System.arraycopy(IMAGE_s_PATH_NAME_LEN, 0, s_PATH_NAME_LEN.bytes, 0, IMAGE_s_PATH_NAME_LEN.length);
        System.arraycopy(IMAGE_s_HTTP_STATUS_LEN, 0, s_HTTP_STATUS_LEN.bytes, 0, IMAGE_s_HTTP_STATUS_LEN.length);
        System.arraycopy(IMAGE_s_HTTP_STATUS_TEXT, 0, s_HTTP_STATUS_TEXT.bytes, 0, IMAGE_s_HTTP_STATUS_TEXT.length);
        System.arraycopy(IMAGE_s_I, 0, s_I.bytes, 0, IMAGE_s_I.length);
        System.arraycopy(IMAGE_s_MEDIA_TYPE, 0, s_MEDIA_TYPE.bytes, 0, IMAGE_s_MEDIA_TYPE.length);
        System.arraycopy(IMAGE_s_INPUT_PARMS, 0, s_INPUT_PARMS.bytes, 0, IMAGE_s_INPUT_PARMS.length);
        System.arraycopy(IMAGE_s_TERM_DATA, 0, s_TERM_DATA.bytes, 0, IMAGE_s_TERM_DATA.length);
        System.arraycopy(IMAGE_s_CICS_MSG, 0, s_CICS_MSG.bytes, 0, IMAGE_s_CICS_MSG.length);
        System.arraycopy(IMAGE_s_CICS_MSG2, 0, s_CICS_MSG2.bytes, 0, IMAGE_s_CICS_MSG2.length);
        System.arraycopy(IMAGE_s_DFHEIBLK, 0, s_DFHEIBLK.bytes, 0, IMAGE_s_DFHEIBLK.length);
        System.arraycopy(IMAGE_s_GG_RETURN_CODE, 0, s_GG_RETURN_CODE.bytes, 0, IMAGE_s_GG_RETURN_CODE.length);
        System.arraycopy(IMAGE_s_TERM_IDX, 0, s_TERM_IDX.bytes, 0, IMAGE_s_TERM_IDX.length);
        f1_URIMAP_NAME = "ECS001  ";
        f12_HTTP_STATUS_CODE = 0L;
        f15_METHOD_CDVA = 0L;
        f24_CICS_MSG_TEXT = "                                  ";
        f26_CICS_MSG_RESP = new BigDecimal("0");
        f28_CICS_MSG_RESP2 = new BigDecimal("0");
        f30_CICS_MSG_HTTP = "                    ";
        f32_CICS_MSG_CODE = new BigDecimal("0");
        f34_CICS_MSG_STATUS = "                               ";
        DC_2.reset();
    }

    /** The program run on its own (no JCL step, no CICS task, no caller): the PROCEDURE DIVISION from its
     *  initial storage; RETURN-CODE. */
    public int runProgram() {
        initialState();
        resetPerform();
        try {
            perform(0, 16);
        } catch (Goback g) {
            // the program ended
        }
        return Cobol.num(f67_GG_RETURN_CODE, CS).intValue();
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
            Cobol.move(task.transid(), f38_EIBTRNID, CS);
            Cobol.move(task.termid() == null ? "" : task.termid(), f40_EIBTRMID, CS);
            Cobol.store(f39_EIBTASKN, BigDecimal.valueOf(task.taskNumber()), false, CS);
            java.time.LocalDateTime now = task.now();
            Cobol.store(f37_EIBDATE, BigDecimal.valueOf((now.getYear() - 1900) * 1000L + now.getDayOfYear()), false, CS);
            Cobol.store(f36_EIBTIME, BigDecimal.valueOf(now.getHour() * 10000L + now.getMinute() * 100L + now.getSecond()), false, CS);
            switch (task.aid() == null ? "" : task.aid()) {
                default -> { }
            }
            Object ca = task.hasCommarea() ? task.commarea(Object.class) : null;
            int calen = 0;
            if (ca instanceof Zecs000Dfhcommarea) {
                calen = DetCics.eibCalen(task, 1);
            } else if (ca instanceof Zecs003Dfhcommarea) {
                calen = DetCics.eibCalen(task, 13);
            }
            if (calen == 0 && task.linkArea() != null) {
                calen = DetCics.eibCalen(task, task.linkArea().length);
            }
            Cobol.store(f43_EIBCALEN, BigDecimal.valueOf(calen), false, CS);
            try {
                perform(0, 16);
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

    public void handleLink() {
        CicsTask.Region region = CicsTask.region();
        CicsTask task = region.linked("ECS001", null);
        region.run(task, "ECS001", this::runTask);
    }


    @Override
    protected int paragraphCount() { return 17; }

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
            default: throw new IllegalStateException("paragraph " + i);
        }
    }

    /** (MAIN). */
    private int p0() {
        // PERFORM A1000-GET-INPUT-REQUEST THRU A1000-EXIT
        perform(1, 2);
        // PERFORM A2000-SETUP-ECS-REQUEST THRU A2000-EXIT
        perform(3, 4);
        // PERFORM A3000-OPEN-CONNECTION THRU A3000-EXIT
        perform(5, 6);
        // PERFORM A4000-EXECUTE-SERVICE THRU A4000-EXIT
        perform(7, 8);
        // PERFORM A5000-CLOSE-CONNECTION THRU A5000-EXIT
        perform(11, 12);
        // PERFORM A6000-DISPLAY-RESULTS THRU A6000-EXIT
        perform(13, 14);
        // PERFORM Z1000-EXIT-PROGRAM THRU Z1000-EXIT
        perform(15, 16);
        return 1;
    }

    /** A1000-GET-INPUT-REQUEST. */
    private int p1() {
        // MOVE LENGTH OF TERM-DATA TO TERM-DATA-LEN
        Cobol.move(BigDecimal.valueOf(1920), f5_TERM_DATA_LEN, CS);
        // EXEC CICS RECEIVE INTO ( TERM-DATA ) LENGTH ( TERM-DATA-LEN ) MAXLENGTH ( TERM-DATA-LEN ) NOHANDLE END-EXEC
        CicsTask.Received received1 = task.receive(Cobol.num(f5_TERM_DATA_LEN, CS).intValue(), false);
        DetCics.received(f21_TERM_DATA, received1.data(), CS);
        Cobol.store(f5_TERM_DATA_LEN, BigDecimal.valueOf(received1.length()), false, CS);
        Cobol.store(f64_EIBRESP, BigDecimal.valueOf(DetCics.resp(received1.resp())), false, CS);
        Cobol.store(f65_EIBRESP2, BigDecimal.valueOf(0), false, CS);
        // IF EIBRESP = DFHRESP(NORMAL) OR 6
        if ((Cobol.num(f64_EIBRESP, CS).compareTo(D0) == 0 || Cobol.num(f64_EIBRESP, CS).compareTo(D6) == 0)) {
            // GO TO A1000-EXIT
            if (true) return GOTO | 2;
        }
        // MOVE SPACES TO TERM-DATA
        Cobol.moveFigurative(Figurative.SPACES, f21_TERM_DATA, CS);
        // MOVE EIBRESP TO CICS-MSG-RESP
        f26_CICS_MSG_RESP = Cobol.zoned(Cobol.num(f64_EIBRESP, CS), 4, 0, false, false, CS);
        // MOVE EIBRESP2 TO CICS-MSG-RESP2
        f28_CICS_MSG_RESP2 = Cobol.zoned(Cobol.num(f65_EIBRESP2, CS), 4, 0, false, false, CS);
        // MOVE 'A1000: RECEIVE ERROR:' TO CICS-MSG-TEXT
        f24_CICS_MSG_TEXT = "A1000: RECEIVE ERROR:             ";
        // MOVE CICS-MSG TO TERM-LINES(1)
        pack_f23_CICS_MSG();
        Cobol.move(f23_CICS_MSG, f22_TERM_LINES.at(1, 80), CS);
        // PERFORM Z1000-EXIT-PROGRAM THRU Z1000-EXIT
        perform(15, 16);
        return 2;
    }

    /** A1000-EXIT. */
    private int p2() {
        // EXIT
        return 3;
    }

    /** A2000-SETUP-ECS-REQUEST. */
    private int p3() {
        // MOVE SPACES TO INPUT-PARMS
        Cobol.moveFigurative(Figurative.SPACES, f18_INPUT_PARMS, CS);
        // MOVE ZEROS TO ECS-KEY-LEN
        Cobol.moveFigurative(Figurative.ZEROS, f4_ECS_KEY_LEN, CS);
        // UNSTRING TERM-LINES(1) DELIMITED BY ALL SPACES INTO INPUT-PARM1, INPUT-PARM2, ECS-KEY COUNT IN ECS-KEY-LEN
        Cobol.unstring(f22_TERM_LINES.at(1, 80), null, null, java.util.List.of(Cobol.Delim.of(" ", true, CS)), CS, Cobol.Into.of(f19_INPUT_PARM1), Cobol.Into.of(f20_INPUT_PARM2), Cobol.Into.of(f3_ECS_KEY).countIn(f4_ECS_KEY_LEN));
        // MOVE FUNCTION UPPER-CASE(INPUT-PARM2) TO INPUT-PARM2
        Cobol.move(Funcs.upperCase(Cobol.text(f20_INPUT_PARM2, CS)), f20_INPUT_PARM2, CS);
        // EVALUATE INPUT-PARM2
        if ((Cobol.compare(f20_INPUT_PARM2, "GET", CS) == 0)) {
            // MOVE DFHVALUE(GET) TO METHOD-CDVA
            f15_METHOD_CDVA = 748L;
        } else if ((Cobol.compare(f20_INPUT_PARM2, "PUT", CS) == 0)) {
            // MOVE DFHVALUE(PUT) TO METHOD-CDVA
            f15_METHOD_CDVA = 749L;
        } else if ((Cobol.compare(f20_INPUT_PARM2, "DEL", CS) == 0)) {
            // MOVE DFHVALUE(DELETE) TO METHOD-CDVA
            f15_METHOD_CDVA = 292L;
        } else if (true) {
            // MOVE SPACES TO TERM-DATA
            Cobol.moveFigurative(Figurative.SPACES, f21_TERM_DATA, CS);
            // MOVE 'Invalid command option, expecting GET,PUT or DEL' TO TERM-LINES(1)
            Cobol.move("Invalid command option, expecting GET,PUT or DEL", f22_TERM_LINES.at(1, 80), CS);
            // PERFORM Z1000-EXIT-PROGRAM THRU Z1000-EXIT
            perform(15, 16);
        }
        // MOVE 1 TO BODY-DATA-LEN
        Cobol.move(D1, f7_BODY_DATA_LEN, CS);
        // PERFORM VARYING TERM-IDX FROM 2 BY 1 UNTIL TERM-IDX > 24
        Cobol.move(D2, f68_TERM_IDX, CS);
        while (!(Cobol.num(f68_TERM_IDX, CS).compareTo(D24) > 0)) {
            // IF TERM-LINES(TERM-IDX) > SPACES
            if (Cobol.compareFigurative(f22_TERM_LINES.at(Cobol.num(f68_TERM_IDX, CS).intValue(), 80), Figurative.SPACES, CS) > 0) {
                // PERFORM VARYING I FROM LENGTH OF TERM-LINES(1) BY -1 UNTIL I < 1 OR TERM-LINES(TERM-IDX)(I:1) > SPACES
                Cobol.move(BigDecimal.valueOf(80), f16_I, CS);
                while (!((Cobol.num(f16_I, CS).compareTo(D1) < 0 || Cobol.compareFigurative(f22_TERM_LINES.at(Cobol.num(f68_TERM_IDX, CS).intValue(), 80).ref(Cobol.num(f16_I, CS).intValue(), Integer.valueOf(1)), Figurative.SPACES, CS) > 0))) {
                    Cobol.store(f16_I, Cobol.receiverNum(f16_I, CS).add(DM1), false, CS);
                }
                // STRING TERM-LINES(TERM-IDX)(1:I) DELIMITED BY SIZE X'0D25' DELIMITED BY SIZE INTO BODY-DATA WITH POINTER BODY-DATA-LEN
                Cobol.string(f6_BODY_DATA, f7_BODY_DATA_LEN, CS, Cobol.StringPart.size(f22_TERM_LINES.at(Cobol.num(f68_TERM_IDX, CS).intValue(), 80).ref(1, Integer.valueOf(Cobol.num(f16_I, CS).intValue()))), Cobol.StringPart.size(Cobol.hex("\015%", CS), CS));
            }
            Cobol.store(f68_TERM_IDX, Cobol.receiverNum(f68_TERM_IDX, CS).add(D1), false, CS);
        }
        // SUBTRACT 1 FROM BODY-DATA-LEN
        BigDecimal t2 = D1;
        Cobol.storeNative(f7_BODY_DATA_LEN, Cobol.num(f7_BODY_DATA_LEN, CS).subtract(t2), CS);
        return 4;
    }

    /** A2000-EXIT. */
    private int p4() {
        // EXIT
        return 5;
    }

    /** A3000-OPEN-CONNECTION. */
    private int p5() {
        // EXEC CICS WEB OPEN SESSTOKEN( SESSION-TOKEN ) URIMAP ( URIMAP-NAME ) NOHANDLE END-EXEC
        CicsTask.WebOpened web4 = task.webOpenUrimap(f1_URIMAP_NAME.strip());
        if (web4.resp() == 0) DetCics.putText(f2_SESSION_TOKEN, web4.sesstoken(), CS);
        Cobol.store(f64_EIBRESP, BigDecimal.valueOf(web4.resp()), false, CS);
        Cobol.store(f65_EIBRESP2, BigDecimal.valueOf(web4.resp2()), false, CS);
        // IF EIBRESP = DFHRESP(NORMAL)
        if (Cobol.num(f64_EIBRESP, CS).compareTo(D0) == 0) {
            // GO TO A3000-EXIT
            if (true) return GOTO | 6;
        }
        // MOVE SPACES TO TERM-DATA
        Cobol.moveFigurative(Figurative.SPACES, f21_TERM_DATA, CS);
        // MOVE EIBRESP TO CICS-MSG-RESP
        f26_CICS_MSG_RESP = Cobol.zoned(Cobol.num(f64_EIBRESP, CS), 4, 0, false, false, CS);
        // MOVE EIBRESP2 TO CICS-MSG-RESP2
        f28_CICS_MSG_RESP2 = Cobol.zoned(Cobol.num(f65_EIBRESP2, CS), 4, 0, false, false, CS);
        // MOVE 'A3000: WEB_OPEN ERROR:' TO CICS-MSG-TEXT
        f24_CICS_MSG_TEXT = "A3000: WEB_OPEN ERROR:            ";
        // MOVE CICS-MSG TO TERM-LINES(1)
        pack_f23_CICS_MSG();
        Cobol.move(f23_CICS_MSG, f22_TERM_LINES.at(1, 80), CS);
        // PERFORM Z1000-EXIT-PROGRAM THRU Z1000-EXIT
        perform(15, 16);
        return 6;
    }

    /** A3000-EXIT. */
    private int p6() {
        // EXIT
        return 7;
    }

    /** A4000-EXECUTE-SERVICE. */
    private int p7() {
        // MOVE LENGTH OF HTTP-STATUS-TEXT TO HTTP-STATUS-LEN
        Cobol.move(BigDecimal.valueOf(100), f13_HTTP_STATUS_LEN, CS);
        // MOVE LENGTH OF ECS-DATA TO ECS-DATA-LEN
        Cobol.move(BigDecimal.valueOf(3000), f9_ECS_DATA_LEN, CS);
        // MOVE LENGTH OF PATH-NAME TO PATH-NAME-LEN
        Cobol.move(BigDecimal.valueOf(400), f11_PATH_NAME_LEN, CS);
        // MOVE SPACES TO HTTP-STATUS-TEXT, ECS-DATA, PATH-NAME
        Cobol.moveFigurative(Figurative.SPACES, f14_HTTP_STATUS_TEXT, CS);
        Cobol.moveFigurative(Figurative.SPACES, f8_ECS_DATA, CS);
        Cobol.moveFigurative(Figurative.SPACES, f10_PATH_NAME, CS);
        // PERFORM A4100-GET-EXISTING-PATH THRU A4100-EXIT
        perform(9, 10);
        // IF METHOD-CDVA = DFHVALUE(PUT)
        if (f15_METHOD_CDVA == 749L) {
            // EXEC CICS WEB CONVERSE SESSTOKEN ( SESSION-TOKEN ) METHOD ( METHOD-CDVA ) PATH ( PATH-NAME ) PATHLENGTH ( PATH-NAME-LEN ) FROM ( BODY-DATA ) FROMLENGT
            CicsTask.WebResponse web5 = task.webConverse(Cobol.text(f2_SESSION_TOKEN, CS), null, BigDecimal.valueOf(f15_METHOD_CDVA).intValue(), Cobol.text(f10_PATH_NAME, CS), Cobol.num(f11_PATH_NAME_LEN, CS).intValue(), null, 0, Cobol.text(f6_BODY_DATA, CS), Cobol.num(f7_BODY_DATA_LEN, CS).intValue(), Cobol.text(f17_MEDIA_TYPE, CS), 3000, Cobol.num(f13_HTTP_STATUS_LEN, CS).intValue(), CS);
            if (web5.body() != null) {
                if (web5.body().length > f8_ECS_DATA.length()) throw new DetCics.PastFrom("WEB CONVERSE INTO beyond its area: not modelled"); DetCics.put(f8_ECS_DATA, web5.body());
                Cobol.store(f9_ECS_DATA_LEN, BigDecimal.valueOf(web5.toLength()), false, CS);
                f12_HTTP_STATUS_CODE = Cobol.binary(BigDecimal.valueOf(web5.status()), 4, false, false, CS);
                if (web5.statusText().getBytes(CS).length > f14_HTTP_STATUS_TEXT.length()) throw new DetCics.PastFrom("WEB CONVERSE STATUSTEXT beyond its area: not modelled"); DetCics.put(f14_HTTP_STATUS_TEXT, web5.statusText().getBytes(CS));
                DetCics.putText(f17_MEDIA_TYPE, web5.mediaType(), CS);
            }
            Cobol.store(f64_EIBRESP, BigDecimal.valueOf(web5.resp()), false, CS);
            Cobol.store(f65_EIBRESP2, BigDecimal.valueOf(web5.resp2()), false, CS);
        } else {
            // EXEC CICS WEB CONVERSE SESSTOKEN ( SESSION-TOKEN ) METHOD ( METHOD-CDVA ) PATH ( PATH-NAME ) PATHLENGTH ( PATH-NAME-LEN ) INTO ( ECS-DATA ) TOLENGTH (
            CicsTask.WebResponse web6 = task.webConverse(Cobol.text(f2_SESSION_TOKEN, CS), null, BigDecimal.valueOf(f15_METHOD_CDVA).intValue(), Cobol.text(f10_PATH_NAME, CS), Cobol.num(f11_PATH_NAME_LEN, CS).intValue(), null, 0, null, 0, null, 3000, Cobol.num(f13_HTTP_STATUS_LEN, CS).intValue(), CS);
            if (web6.body() != null) {
                if (web6.body().length > f8_ECS_DATA.length()) throw new DetCics.PastFrom("WEB CONVERSE INTO beyond its area: not modelled"); DetCics.put(f8_ECS_DATA, web6.body());
                Cobol.store(f9_ECS_DATA_LEN, BigDecimal.valueOf(web6.toLength()), false, CS);
                f12_HTTP_STATUS_CODE = Cobol.binary(BigDecimal.valueOf(web6.status()), 4, false, false, CS);
                if (web6.statusText().getBytes(CS).length > f14_HTTP_STATUS_TEXT.length()) throw new DetCics.PastFrom("WEB CONVERSE STATUSTEXT beyond its area: not modelled"); DetCics.put(f14_HTTP_STATUS_TEXT, web6.statusText().getBytes(CS));
            }
            Cobol.store(f64_EIBRESP, BigDecimal.valueOf(web6.resp()), false, CS);
            Cobol.store(f65_EIBRESP2, BigDecimal.valueOf(web6.resp2()), false, CS);
        }
        // IF EIBRESP = DFHRESP(NORMAL) AND HTTP-STATUS-CODE = 200
        if ((Cobol.num(f64_EIBRESP, CS).compareTo(D0) == 0 && f12_HTTP_STATUS_CODE == 200L)) {
            // GO TO A4000-EXIT
            if (true) return GOTO | 8;
        }
        // MOVE SPACES TO TERM-DATA
        Cobol.moveFigurative(Figurative.SPACES, f21_TERM_DATA, CS);
        // MOVE EIBRESP TO CICS-MSG-RESP
        f26_CICS_MSG_RESP = Cobol.zoned(Cobol.num(f64_EIBRESP, CS), 4, 0, false, false, CS);
        // MOVE EIBRESP2 TO CICS-MSG-RESP2
        f28_CICS_MSG_RESP2 = Cobol.zoned(Cobol.num(f65_EIBRESP2, CS), 4, 0, false, false, CS);
        // MOVE 'A4000: WEB_CONVERSE ERROR:' TO CICS-MSG-TEXT
        f24_CICS_MSG_TEXT = "A4000: WEB_CONVERSE ERROR:        ";
        // MOVE CICS-MSG TO TERM-LINES(1)
        pack_f23_CICS_MSG();
        Cobol.move(f23_CICS_MSG, f22_TERM_LINES.at(1, 80), CS);
        // IF EIBRESP = DFHRESP(NORMAL)
        if (Cobol.num(f64_EIBRESP, CS).compareTo(D0) == 0) {
            // MOVE HTTP-STATUS-CODE TO CICS-MSG-CODE
            f32_CICS_MSG_CODE = Cobol.zoned(BigDecimal.valueOf(f12_HTTP_STATUS_CODE), 3, 0, false, false, CS);
            // MOVE HTTP-STATUS-TEXT TO CICS-MSG-STATUS
            f34_CICS_MSG_STATUS = Cobol.moveText(f14_HTTP_STATUS_TEXT, 31, CS);
            // MOVE 'A4000: HTTP ERROR' TO CICS-MSG-HTTP
            f30_CICS_MSG_HTTP = "A4000: HTTP ERROR   ";
            // MOVE CICS-MSG2 TO TERM-LINES(1)
            pack_f29_CICS_MSG2();
            Cobol.move(f29_CICS_MSG2, f22_TERM_LINES.at(1, 80), CS);
        }
        // PERFORM Z1000-EXIT-PROGRAM THRU Z1000-EXIT
        perform(15, 16);
        return 8;
    }

    /** A4000-EXIT. */
    private int p8() {
        // EXIT
        return 9;
    }

    /** A4100-GET-EXISTING-PATH. */
    private int p9() {
        sentence0: {
            // EXEC CICS INQUIRE URIMAP ( URIMAP-NAME ) PATH ( PATH-NAME ) NOHANDLE END-EXEC
            int[] urimap7 = task.inquireUrimap(f1_URIMAP_NAME.strip());
            if (urimap7[0] == 0) {
                DetCics.putText(f10_PATH_NAME, task.urimapPath(), CS);
            }
            Cobol.store(f64_EIBRESP, BigDecimal.valueOf(urimap7[0]), false, CS);
            Cobol.store(f65_EIBRESP2, BigDecimal.valueOf(urimap7[1]), false, CS);
        }
        sentence1: {
            // IF EIBRESP = DFHRESP(NORMAL)
            if (Cobol.num(f64_EIBRESP, CS).compareTo(D0) == 0) {
                // NEXT SENTENCE
                if (true) break sentence1;
            } else {
                // MOVE SPACES TO TERM-DATA
                Cobol.moveFigurative(Figurative.SPACES, f21_TERM_DATA, CS);
                // MOVE EIBRESP TO CICS-MSG-RESP
                f26_CICS_MSG_RESP = Cobol.zoned(Cobol.num(f64_EIBRESP, CS), 4, 0, false, false, CS);
                // MOVE EIBRESP2 TO CICS-MSG-RESP2
                f28_CICS_MSG_RESP2 = Cobol.zoned(Cobol.num(f65_EIBRESP2, CS), 4, 0, false, false, CS);
                // MOVE 'A4000: INQUIRE_URIMAP ERROR:' TO CICS-MSG-TEXT
                f24_CICS_MSG_TEXT = "A4000: INQUIRE_URIMAP ERROR:      ";
                // MOVE CICS-MSG TO TERM-LINES(1)
                pack_f23_CICS_MSG();
                Cobol.move(f23_CICS_MSG, f22_TERM_LINES.at(1, 80), CS);
                // PERFORM Z1000-EXIT-PROGRAM THRU Z1000-EXIT
                perform(15, 16);
            }
        }
        sentence2: {
            // PERFORM VARYING PATH-NAME-LEN FROM LENGTH OF PATH-NAME BY -1 UNTIL PATH-NAME-LEN < 1 OR PATH-NAME(PATH-NAME-LEN:1) > SPACES
            Cobol.move(BigDecimal.valueOf(400), f11_PATH_NAME_LEN, CS);
            while (!((Cobol.num(f11_PATH_NAME_LEN, CS).compareTo(D1) < 0 || Cobol.compareFigurative(f10_PATH_NAME.ref(Cobol.num(f11_PATH_NAME_LEN, CS).intValue(), Integer.valueOf(1)), Figurative.SPACES, CS) > 0))) {
                Cobol.store(f11_PATH_NAME_LEN, Cobol.receiverNum(f11_PATH_NAME_LEN, CS).add(DM1), false, CS);
            }
        }
        sentence3: {
            // MOVE ECS-KEY TO PATH-NAME(PATH-NAME-LEN + 1:)
            Cobol.move(f3_ECS_KEY, f10_PATH_NAME.ref(Cobol.num(f11_PATH_NAME_LEN, CS).add(D1).intValue(), null), CS);
        }
        sentence4: {
            // ADD ECS-KEY-LEN TO PATH-NAME-LEN
            BigDecimal t8 = Cobol.num(f4_ECS_KEY_LEN, CS);
            Cobol.storeNative(f11_PATH_NAME_LEN, Cobol.num(f11_PATH_NAME_LEN, CS).add(t8), CS);
        }
        return 10;
    }

    /** A4100-EXIT. */
    private int p10() {
        // EXIT
        return 11;
    }

    /** A5000-CLOSE-CONNECTION. */
    private int p11() {
        // EXEC CICS WEB CLOSE SESSTOKEN( SESSION-TOKEN ) NOHANDLE END-EXEC
        int[] web10 = task.webClose(Cobol.text(f2_SESSION_TOKEN, CS));
        Cobol.store(f64_EIBRESP, BigDecimal.valueOf(web10[0]), false, CS);
        Cobol.store(f65_EIBRESP2, BigDecimal.valueOf(web10[1]), false, CS);
        // IF EIBRESP = DFHRESP(NORMAL)
        if (Cobol.num(f64_EIBRESP, CS).compareTo(D0) == 0) {
            // GO TO A5000-EXIT
            if (true) return GOTO | 12;
        }
        // MOVE SPACES TO TERM-DATA
        Cobol.moveFigurative(Figurative.SPACES, f21_TERM_DATA, CS);
        // MOVE EIBRESP TO CICS-MSG-RESP
        f26_CICS_MSG_RESP = Cobol.zoned(Cobol.num(f64_EIBRESP, CS), 4, 0, false, false, CS);
        // MOVE EIBRESP2 TO CICS-MSG-RESP2
        f28_CICS_MSG_RESP2 = Cobol.zoned(Cobol.num(f65_EIBRESP2, CS), 4, 0, false, false, CS);
        // MOVE 'A5000: WEB_CLOSE ERROR:' TO CICS-MSG-TEXT
        f24_CICS_MSG_TEXT = "A5000: WEB_CLOSE ERROR:           ";
        // MOVE CICS-MSG TO TERM-LINES(1)
        pack_f23_CICS_MSG();
        Cobol.move(f23_CICS_MSG, f22_TERM_LINES.at(1, 80), CS);
        // PERFORM Z1000-EXIT-PROGRAM THRU Z1000-EXIT
        perform(15, 16);
        return 12;
    }

    /** A5000-EXIT. */
    private int p12() {
        // EXIT
        return 13;
    }

    /** A6000-DISPLAY-RESULTS. */
    private int p13() {
        // MOVE SPACES TO TERM-DATA
        Cobol.moveFigurative(Figurative.SPACES, f21_TERM_DATA, CS);
        // MOVE 'Command successfully processed.' TO TERM-LINES(1)
        Cobol.move("Command successfully processed.", f22_TERM_LINES.at(1, 80), CS);
        // SET TERM-IDX TO 2
        Cobol.move(D2, f68_TERM_IDX, CS);
        // MOVE 1 TO I
        Cobol.move(D1, f16_I, CS);
        // PERFORM UNTIL TERM-IDX > 24 OR I >= LENGTH OF ECS-DATA
        while (!((Cobol.num(f68_TERM_IDX, CS).compareTo(D24) > 0 || Cobol.num(f16_I, CS).compareTo(BigDecimal.valueOf(3000)) >= 0))) {
            // MOVE ZEROS TO BODY-DATA-LEN
            Cobol.moveFigurative(Figurative.ZEROS, f7_BODY_DATA_LEN, CS);
            // MOVE SPACES TO TERM-LINES(TERM-IDX)
            Cobol.moveFigurative(Figurative.SPACES, f22_TERM_LINES.at(Cobol.num(f68_TERM_IDX, CS).intValue(), 80), CS);
            // UNSTRING ECS-DATA(I:) DELIMITED BY X'0D25' INTO TERM-LINES(TERM-IDX) COUNT IN BODY-DATA-LEN
            Cobol.unstring(f8_ECS_DATA.ref(Cobol.num(f16_I, CS).intValue(), null), null, null, java.util.List.of(Cobol.Delim.of(Cobol.hex("\015%", CS), false, CS)), CS, Cobol.Into.of(f22_TERM_LINES.at(Cobol.num(f68_TERM_IDX, CS).intValue(), 80)).countIn(f7_BODY_DATA_LEN));
            // ADD BODY-DATA-LEN, 2 TO I
            BigDecimal t11 = Cobol.align(Cobol.add(Cobol.num(f7_BODY_DATA_LEN, CS), DC_2), 0);
            Cobol.store(f16_I, Cobol.receiverNum(f16_I, CS).add(t11), false, CS);
            // SET TERM-IDX UP BY 1
            Cobol.store(f68_TERM_IDX, Cobol.receiverNum(f68_TERM_IDX, CS).add(D1), false, CS);
        }
        return 14;
    }

    /** A6000-EXIT. */
    private int p14() {
        // EXIT
        return 15;
    }

    /** Z1000-EXIT-PROGRAM. */
    private int p15() {
        // EXEC CICS SEND FROM ( TERM-DATA ) LENGTH( LENGTH OF TERM-DATA ) ERASE NOHANDLE END-EXEC
        String text13 = Cobol.text(f21_TERM_DATA, CS);
        int[] planned14 = task.planned("SEND-TEXT", "-");
        if (planned14[0] == 0) task.sendText(text13.substring(0, Math.min(text13.length(), BigDecimal.valueOf(1920).intValue())), BigDecimal.valueOf(1920).intValue(), "ERASE");
        Cobol.store(f64_EIBRESP, BigDecimal.valueOf(planned14[0]), false, CS);
        Cobol.store(f65_EIBRESP2, BigDecimal.valueOf(planned14[1]), false, CS);
        // EXEC CICS RETURN END-EXEC
        caBack.run();
        task.returnTransid(null, null);
        if (true) throw new Goback();
        return 16;
    }

    /** Z1000-EXIT. */
    private int p16() {
        // EXIT
        return 17;
    }

}
