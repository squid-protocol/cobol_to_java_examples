// gitgalaxy-det-port: COBOL BANKDATA (BANKDATA.cbl), translated by rule, statement for statement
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
import com.gitgalaxy.modernized.cobolrt.sql.DetSql;
import com.gitgalaxy.modernized.entity.vsam.*;
import com.gitgalaxy.modernized.entity.vsam.OutputData;
import com.gitgalaxy.modernized.repository.db2.AccountRepository;
import com.gitgalaxy.modernized.repository.db2.ControlRepository;
import com.gitgalaxy.modernized.repository.vsam.OutputDataRepository;
import java.math.BigDecimal;
import java.nio.charset.Charset;
import java.util.Base64;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * BANKDATA: a deterministic port (gitgalaxy/tools/cobol_to_java/det). Storage is the program's own bytes;
 * each statement is the runtime's (cobolrt) rule for it; untranslated statements throw Hole.
 * Statements: 464, translated 464, holes 0.
 */
@Service
public class BankdataService extends DetProgram implements BankdataServicePort {

    private static final Charset CS = Cobol.recordCharset(CobolRecords.charset());
    public static final String COBOLRT_VERSION = "0.1.0";
    public static final CobolProfile PROFILE = new CobolProfile(CobolProfile.TruncMode.STD, CobolProfile.NumprocMode.NOPFD, CobolProfile.ArithMode.COMPAT, false, false, false, "IBM037", CobolProfile.ZonedataMode.PFD);
    private static final BigDecimal D12 = new BigDecimal("12");
    private static final BigDecimal D1 = new BigDecimal("1");
    private static final BigDecimal D35 = new BigDecimal("35");
    private static final BigDecimal D99 = new BigDecimal("99");
    private static final BigDecimal D27 = new BigDecimal("27");
    private static final BigDecimal D11 = new BigDecimal("11");
    private static final BigDecimal D100 = new BigDecimal("100");
    private static final BigDecimal D998 = new BigDecimal("998");
    private static final BigDecimal D20 = new BigDecimal("20");
    private static final BigDecimal D4 = new BigDecimal("4");
    private static final BigDecimal D0 = new BigDecimal("0");
    private static final BigDecimal D999998 = new BigDecimal("999998");
    private static final BigDecimal D13172878 = new BigDecimal("13172878");
    private static final BigDecimal D13172872 = new BigDecimal("13172872");
    private static final BigDecimal D2014 = new BigDecimal("2014");
    private static final BigDecimal D2_10 = new BigDecimal("2.10");
    private static final BigDecimal D1_75 = new BigDecimal("1.75");
    private static final BigDecimal D17_90 = new BigDecimal("17.90");
    private static final BigDecimal D5_25 = new BigDecimal("5.25");
    private static final BigDecimal D7 = new BigDecimal("7");
    private final Cobol.Dc DC_1 = new Cobol.Dc("1");
    private final Cobol.Dc DC_1900 = new Cobol.Dc("1900");

    private static final byte[] IMAGE_s_CUSTOMER_RECORD_STRUCTURE = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_WS_ACCOUNT_OPENED_DAY = Base64.getDecoder().decode(String.join("",
            "MDA="));
    private static final byte[] IMAGE_s_WS_ACCOUNT_OPENED_MONTH = Base64.getDecoder().decode(String.join("",
            "MDA="));
    private static final byte[] IMAGE_s_WS_ACCOUNT_OPENED_YEAR = Base64.getDecoder().decode(String.join("",
            "MDAwMA=="));
    private static final byte[] IMAGE_s_HOST_ACCOUNT_ROW = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgAAAADCAgICAgICAgICAAAAAAICAgICAgICAgICAgICAgICAgICAAAAAAAAAMAAAAAAAADA=="));
    private static final byte[] IMAGE_s_SQLCA = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAAAAAAAAAAAAAAICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAICAgICAgICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_DISP_LOT = Base64.getDecoder().decode(String.join("",
            "IDAwMDA="));
    private static final byte[] IMAGE_s_START_KEY = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDAwMA=="));
    private static final byte[] IMAGE_s_END_KEY = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDAwMA=="));
    private static final byte[] IMAGE_s_STEP_KEY = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDAwMA=="));
    private static final byte[] IMAGE_s_CUSTOMER_VSAM_STATUS = Base64.getDecoder().decode(String.join("",
            "ICA="));
    private static final byte[] IMAGE_s_NEXT_KEY = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDAwMA=="));
    private static final byte[] IMAGE_s_FORENAMES = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_STREET_NAME_TREES = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_STREET_NAME_ROADS = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_TOWNS = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_INITIALS = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_TITLE_WORDS = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_TITLE_ALPHABET = Base64.getDecoder().decode(String.join("",
            "TXIgICAgICAgTXJzICAgICAgTWlzcyAgICAgTXMgICAgICAgTXIgICAgICAgTXJzICAgICAgTWlzcyAgICAgTXMgICAgICAgTXIgICAgICAgTXJzICAgICAgTWlzcyAgICAgTXMgICAgICAgTXIgICAgICAgTXJzICAgICAgTWlzcyAgICAgTXMgICAgICAgTXIgICAgICAgTXJzICAgICAgTWlzcyAgICAgTXMgICAgICAgRHIgICAgICAgRHJzICAgICAgRHIgICAgICAgTXMgICAgICAgRHIgICAgICAgTXMgICAgICAgRHIgICAgICAgTXMgICAgICAgUHJvZmVzc29yUHJvZmVzc29yUHJvZmVzc29yTG9yZCAgICAgU2lyICAgICAgU2ly",
            "ICAgICAgTGFkeSAgICAgTGFkeSAgICAg"));
    private static final byte[] IMAGE_s_HOUSE_NUMBER = Base64.getDecoder().decode(String.join("",
            "MDA="));
    private static final byte[] IMAGE_s_SURNAMES = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_RDATE = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_RANDOM_SEED = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_WS_CNT = Base64.getDecoder().decode(String.join("",
            "MA=="));
    private static final byte[] IMAGE_s_SORTCODE = Base64.getDecoder().decode(String.join("",
            "OTg3NjU0"));
    private static final byte[] IMAGE_s_WS_ACCOUNT_NUMBER = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDE="));
    private static final byte[] IMAGE_s_WS_ACCOUNT_TYPES = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_WS_ACCOUNT_INT_RATES = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAw"));
    private static final byte[] IMAGE_s_WS_ACCOUNT_OVERDRAFT_LIMS = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMA=="));
    private static final byte[] IMAGE_s_WS_OVERDRAFT_CONVERSION = Base64.getDecoder().decode(String.join("",
            "AAAAAA=="));
    private static final byte[] IMAGE_s_WS_SQLCODE_DISPLAY = Base64.getDecoder().decode(String.join("",
            "KzAwMDAwMDAw"));
    private static final byte[] IMAGE_s_TIME_DATA = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgIAAAAAAAAAAAMDAwMDAwMDAwMDAwMDAAAAAAAAAAAAAAAAAAAAABICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAAACAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_WS_CURRENT_DATE_DATA = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDAwMDAwMDAwMDAwMDA="));
    private static final byte[] IMAGE_s_WS_CURRENT_DATE_9 = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDA="));
    private static final byte[] IMAGE_s_WS_NEW_REVIEW_YYYYMMDD = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDA="));
    private static final byte[] IMAGE_s_CUSTOMER_CONTROL = Base64.getDecoder().decode(String.join("",
            "ICAgIDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMCAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMA=="));
    private static final byte[] IMAGE_s_ACCOUNT_CONTROL = Base64.getDecoder().decode(String.join("",
            "ICAgIDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAgIDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwICA="));
    private static final byte[] IMAGE_s_HOST_CONTROL_ROW = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAAAAAAICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_WS_WEEKDAYS = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_WS_DT_REM = Base64.getDecoder().decode(String.join("",
            "AAAAAA=="));
    private static final byte[] IMAGE_s_PARM_BUFFER = Base64.getDecoder().decode(String.join("",
            "AAAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_GG_RETURN_CODE = Base64.getDecoder().decode(String.join("",
            "AAA="));
    private final Storage s_CUSTOMER_RECORD_STRUCTURE = new Storage(IMAGE_s_CUSTOMER_RECORD_STRUCTURE.length);
    private final Storage s_WS_ACCOUNT_OPENED_DAY = new Storage(IMAGE_s_WS_ACCOUNT_OPENED_DAY.length);
    private final Storage s_WS_ACCOUNT_OPENED_MONTH = new Storage(IMAGE_s_WS_ACCOUNT_OPENED_MONTH.length);
    private final Storage s_WS_ACCOUNT_OPENED_YEAR = new Storage(IMAGE_s_WS_ACCOUNT_OPENED_YEAR.length);
    private final Storage s_HOST_ACCOUNT_ROW = new Storage(IMAGE_s_HOST_ACCOUNT_ROW.length);
    private final Storage s_SQLCA = new Storage(IMAGE_s_SQLCA.length);
    private final Storage s_DISP_LOT = new Storage(IMAGE_s_DISP_LOT.length);
    private final Storage s_START_KEY = new Storage(IMAGE_s_START_KEY.length);
    private final Storage s_END_KEY = new Storage(IMAGE_s_END_KEY.length);
    private final Storage s_STEP_KEY = new Storage(IMAGE_s_STEP_KEY.length);
    private final Storage s_CUSTOMER_VSAM_STATUS = new Storage(IMAGE_s_CUSTOMER_VSAM_STATUS.length);
    private final Storage s_NEXT_KEY = new Storage(IMAGE_s_NEXT_KEY.length);
    private final Storage s_FORENAMES = new Storage(IMAGE_s_FORENAMES.length);
    private final Storage s_STREET_NAME_TREES = new Storage(IMAGE_s_STREET_NAME_TREES.length);
    private final Storage s_STREET_NAME_ROADS = new Storage(IMAGE_s_STREET_NAME_ROADS.length);
    private final Storage s_TOWNS = new Storage(IMAGE_s_TOWNS.length);
    private final Storage s_INITIALS = new Storage(IMAGE_s_INITIALS.length);
    private final Storage s_TITLE_WORDS = new Storage(IMAGE_s_TITLE_WORDS.length);
    private final Storage s_TITLE_ALPHABET = new Storage(IMAGE_s_TITLE_ALPHABET.length);
    private final Storage s_HOUSE_NUMBER = new Storage(IMAGE_s_HOUSE_NUMBER.length);
    private final Storage s_SURNAMES = new Storage(IMAGE_s_SURNAMES.length);
    private final Storage s_RDATE = new Storage(IMAGE_s_RDATE.length);
    private final Storage s_RANDOM_SEED = new Storage(IMAGE_s_RANDOM_SEED.length);
    private final Storage s_WS_CNT = new Storage(IMAGE_s_WS_CNT.length);
    private final Storage s_SORTCODE = new Storage(IMAGE_s_SORTCODE.length);
    private final Storage s_WS_ACCOUNT_NUMBER = new Storage(IMAGE_s_WS_ACCOUNT_NUMBER.length);
    private final Storage s_WS_ACCOUNT_TYPES = new Storage(IMAGE_s_WS_ACCOUNT_TYPES.length);
    private final Storage s_WS_ACCOUNT_INT_RATES = new Storage(IMAGE_s_WS_ACCOUNT_INT_RATES.length);
    private final Storage s_WS_ACCOUNT_OVERDRAFT_LIMS = new Storage(IMAGE_s_WS_ACCOUNT_OVERDRAFT_LIMS.length);
    private final Storage s_WS_OVERDRAFT_CONVERSION = new Storage(IMAGE_s_WS_OVERDRAFT_CONVERSION.length);
    private final Storage s_WS_SQLCODE_DISPLAY = new Storage(IMAGE_s_WS_SQLCODE_DISPLAY.length);
    private final Storage s_TIME_DATA = new Storage(IMAGE_s_TIME_DATA.length);
    private final Storage s_WS_CURRENT_DATE_DATA = new Storage(IMAGE_s_WS_CURRENT_DATE_DATA.length);
    private final Storage s_WS_CURRENT_DATE_9 = new Storage(IMAGE_s_WS_CURRENT_DATE_9.length);
    private final Storage s_WS_NEW_REVIEW_YYYYMMDD = new Storage(IMAGE_s_WS_NEW_REVIEW_YYYYMMDD.length);
    private final Storage s_CUSTOMER_CONTROL = new Storage(IMAGE_s_CUSTOMER_CONTROL.length);
    private final Storage s_ACCOUNT_CONTROL = new Storage(IMAGE_s_ACCOUNT_CONTROL.length);
    private final Storage s_HOST_CONTROL_ROW = new Storage(IMAGE_s_HOST_CONTROL_ROW.length);
    private final Storage s_WS_WEEKDAYS = new Storage(IMAGE_s_WS_WEEKDAYS.length);
    private final Storage s_WS_DT_REM = new Storage(IMAGE_s_WS_DT_REM.length);
    private final Storage s_PARM_BUFFER = new Storage(IMAGE_s_PARM_BUFFER.length);
    private final Storage s_GG_RETURN_CODE = new Storage(IMAGE_s_GG_RETURN_CODE.length);

    private final Field f2_CUSTOMER_RECORD = Field.group(s_CUSTOMER_RECORD_STRUCTURE, 0, 259);
    private final Field f3_CUSTOMER_EYECATCHER = Field.alphanumeric(s_CUSTOMER_RECORD_STRUCTURE, 0, 4, false);
    private final Field f5_CUSTOMER_SORTCODE = Field.zoned(s_CUSTOMER_RECORD_STRUCTURE, 4, 6, 0, false, false, false);
    private final Field f6_CUSTOMER_NUMBER = Field.zoned(s_CUSTOMER_RECORD_STRUCTURE, 10, 10, 0, false, false, false);
    private final Field f7_CUSTOMER_NAME = Field.alphanumeric(s_CUSTOMER_RECORD_STRUCTURE, 20, 60, false);
    private final Field f8_CUSTOMER_ADDRESS = Field.alphanumeric(s_CUSTOMER_RECORD_STRUCTURE, 80, 160, false);
    private final Field f11_CUSTOMER_BIRTH_DAY = Field.zoned(s_CUSTOMER_RECORD_STRUCTURE, 240, 2, 0, false, false, false);
    private final Field f12_CUSTOMER_BIRTH_MONTH = Field.zoned(s_CUSTOMER_RECORD_STRUCTURE, 242, 2, 0, false, false, false);
    private final Field f13_CUSTOMER_BIRTH_YEAR = Field.zoned(s_CUSTOMER_RECORD_STRUCTURE, 244, 4, 0, false, false, false);
    private final Field f14_CUSTOMER_CREDIT_SCORE = Field.zoned(s_CUSTOMER_RECORD_STRUCTURE, 248, 3, 0, false, false, false);
    private final Field f17_CUSTOMER_CS_REVIEW_DAY = Field.zoned(s_CUSTOMER_RECORD_STRUCTURE, 251, 2, 0, false, false, false);
    private final Field f18_CUSTOMER_CS_REVIEW_MONTH = Field.zoned(s_CUSTOMER_RECORD_STRUCTURE, 253, 2, 0, false, false, false);
    private final Field f19_CUSTOMER_CS_REVIEW_YEAR = Field.zoned(s_CUSTOMER_RECORD_STRUCTURE, 255, 4, 0, false, false, false);
    private final Field f20_WS_ACCOUNT_OPENED_DAY = Field.zoned(s_WS_ACCOUNT_OPENED_DAY, 0, 2, 0, false, false, false);
    private final Field f21_WS_ACCOUNT_OPENED_MONTH = Field.zoned(s_WS_ACCOUNT_OPENED_MONTH, 0, 2, 0, false, false, false);
    private final Field f22_WS_ACCOUNT_OPENED_YEAR = Field.zoned(s_WS_ACCOUNT_OPENED_YEAR, 0, 4, 0, false, false, false);
    private final Field f25_HV_ACCOUNT_EYECATCHER = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 0, 4, false);
    private final Field f26_HV_ACCOUNT_CUST_NO = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 4, 10, false);
    private final Field f28_HV_ACCOUNT_SORT_CODE = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 14, 6, false);
    private final Field f29_HV_ACCOUNT_NUMBER = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 20, 8, false);
    private final Field f30_HV_ACCOUNT_TYPE = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 28, 8, false);
    private final Field f31_HV_ACCOUNT_INTEREST_RATE = Field.packed(s_HOST_ACCOUNT_ROW, 36, 6, 2, true);
    private final Field f32_HV_ACCOUNT_OPENED = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 40, 10, false);
    private final Field f34_HV_ACCOUNT_OPENED_DAY = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 40, 2, false);
    private final Field f35_HV_ACCOUNT_OPENED_DELIM1 = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 42, 1, false);
    private final Field f36_HV_ACCOUNT_OPENED_MONTH = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 43, 2, false);
    private final Field f37_HV_ACCOUNT_OPENED_DELIM2 = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 45, 1, false);
    private final Field f38_HV_ACCOUNT_OPENED_YEAR = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 46, 4, false);
    private final Field f39_HV_ACCOUNT_OVERDRAFT_LIMIT = Field.binary(s_HOST_ACCOUNT_ROW, 50, 9, 0, true, false);
    private final Field f40_HV_ACCOUNT_LAST_STMT_DATE = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 54, 10, false);
    private final Field f42_HV_ACCOUNT_LAST_STMT_DAY = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 54, 2, false);
    private final Field f43_HV_ACCOUNT_LAST_STMT_DELIM1 = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 56, 1, false);
    private final Field f44_HV_ACCOUNT_LAST_STMT_MONTH = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 57, 2, false);
    private final Field f45_HV_ACCOUNT_LAST_STMT_DELIM2 = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 59, 1, false);
    private final Field f46_HV_ACCOUNT_LAST_STMT_YEAR = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 60, 4, false);
    private final Field f47_HV_ACCOUNT_NEXT_STMT_DATE = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 64, 10, false);
    private final Field f49_HV_ACCOUNT_NEXT_STMT_DAY = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 64, 2, false);
    private final Field f50_HV_ACCOUNT_NEXT_STMT_DELIM1 = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 66, 1, false);
    private final Field f51_HV_ACCOUNT_NEXT_STMT_MONTH = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 67, 2, false);
    private final Field f52_HV_ACCOUNT_NEXT_STMT_DELIM2 = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 69, 1, false);
    private final Field f53_HV_ACCOUNT_NEXT_STMT_YEAR = Field.alphanumeric(s_HOST_ACCOUNT_ROW, 70, 4, false);
    private final Field f54_HV_ACCOUNT_AVAILABLE_BALANCE = Field.packed(s_HOST_ACCOUNT_ROW, 74, 12, 2, true);
    private final Field f55_HV_ACCOUNT_ACTUAL_BALANCE = Field.packed(s_HOST_ACCOUNT_ROW, 81, 12, 2, true);
    private final Field f56_SQLCA = Field.group(s_SQLCA, 0, 136);
    private final Field f62_SQLERRMC = Field.alphanumeric(s_SQLCA, 18, 70, false);
    private final Field f64_SQLERRD = Field.binary(s_SQLCA, 96, 9, 0, true, true);
    private final Field f78_DISP_LOT = Field.group(s_DISP_LOT, 0, 5);
    private final Field f80_DISP_SQLCD = Field.zoned(s_DISP_LOT, 1, 4, 0, false, false, false);
    private final Field f82_START_KEY = Field.zoned(s_START_KEY, 0, 10, 0, false, false, false);
    private final Field f83_END_KEY = Field.zoned(s_END_KEY, 0, 10, 0, false, false, false);
    private final Field f84_STEP_KEY = Field.zoned(s_STEP_KEY, 0, 10, 0, false, false, false);
    private final Field f86_CUSTOMER_VSAM_STATUS = Field.group(s_CUSTOMER_VSAM_STATUS, 0, 2);
    private final Field f89_NEXT_KEY = Field.zoned(s_NEXT_KEY, 0, 10, 0, false, false, false);
    private final Field f91_FORENAME = Field.alphanumeric(s_FORENAMES, 0, 20, false);
    private final Field f95_STREET_NAME_TREE = Field.alphanumeric(s_STREET_NAME_TREES, 0, 20, false);
    private final Field f99_STREET_NAME_ROAD = Field.alphanumeric(s_STREET_NAME_ROADS, 0, 20, false);
    private final Field f103_TOWN = Field.alphanumeric(s_TOWNS, 0, 20, false);
    private final Field f106_INITIALS = Field.group(s_INITIALS, 0, 30);
    private final Field f107_INITIAL_CHARACTER = Field.alphanumeric(s_INITIALS, 0, 1, false);
    private final Field f110_TITLE_WORDS = Field.group(s_TITLE_WORDS, 0, 324);
    private final Field f111_TITLE_WORD = Field.alphanumeric(s_TITLE_WORDS, 0, 9, false);
    private final Field f112_TITLE_ALPHABET = Field.group(s_TITLE_ALPHABET, 0, 324);
    private final Field f150_HOUSE_NUMBER = Field.zoned(s_HOUSE_NUMBER, 0, 2, 0, false, false, false);
    private final Field f152_SURNAME = Field.alphanumeric(s_SURNAMES, 0, 20, false);
    private final Field f157_RANDOM_SEED = Field.alphanumeric(s_RANDOM_SEED, 0, 16, false);
    private final Field f158_RANDOM_SEED_NUMERIC = Field.zoned(s_RANDOM_SEED, 0, 16, 0, false, false, false);
    private final Field f159_WS_CNT = Field.zoned(s_WS_CNT, 0, 1, 0, false, false, false);
    private final Field f160_SORTCODE = Field.zoned(s_SORTCODE, 0, 6, 0, false, false, false);
    private final Field f161_WS_ACCOUNT_NUMBER = Field.zoned(s_WS_ACCOUNT_NUMBER, 0, 8, 0, false, false, false);
    private final Field f163_WS_ACCOUNT_TYPE = Field.alphanumeric(s_WS_ACCOUNT_TYPES, 0, 8, false);
    private final Field f167_WS_ACCOUNT_INT_RATE = Field.zoned(s_WS_ACCOUNT_INT_RATES, 0, 6, 2, false, false, false);
    private final Field f171_WS_ACCOUNT_OVERDRAFT_LIM = Field.zoned(s_WS_ACCOUNT_OVERDRAFT_LIMS, 0, 8, 0, false, false, false);
    private final Field f175_WS_OVERDRAFT_CONVERSION = Field.binary(s_WS_OVERDRAFT_CONVERSION, 0, 9, 0, true, false);
    private final Field f177_WS_SQLCODE_DISPLAY = Field.zoned(s_WS_SQLCODE_DISPLAY, 0, 8, 0, true, true, true);
    private final Field f184_PERIOD_NEXT = Field.hfp(s_TIME_DATA, 34, true);
    private final Field f185_PERIOD_NEXT_F = Field.zoned(s_TIME_DATA, 42, 14, 0, false, false, false);
    private final Field f186_GMT_LILIAN = Field.binary(s_TIME_DATA, 56, 8, 0, true, false);
    private final Field f187_GMT_SECONDS = Field.hfp(s_TIME_DATA, 60, true);
    private final Field f189_FC = Field.alphanumeric(s_TIME_DATA, 72, 12, false);
    private final Field f190_DATM_CONV = Field.alphanumeric(s_TIME_DATA, 84, 80, false);
    private final Field f191_DATM_PICTURE = Field.group(s_TIME_DATA, 164, 16);
    private final Field f195_WS_CURRENT_DATE_DATA = Field.group(s_WS_CURRENT_DATE_DATA, 0, 20);
    private final Field f206_WS_CURRENT_DATE_9 = Field.zoned(s_WS_CURRENT_DATE_9, 0, 8, 0, false, false, false);
    private final Field f210_WS_NEW_REVIEW_YYYYMMDD = Field.zoned(s_WS_NEW_REVIEW_YYYYMMDD, 0, 8, 0, false, false, false);
    private final Field f212_CUSTOMER_CONTROL_RECORD = Field.group(s_CUSTOMER_CONTROL, 0, 259);
    private final Field f215_CUSTOMER_CONTROL_SORTCODE = Field.zoned(s_CUSTOMER_CONTROL, 4, 6, 0, false, false, false);
    private final Field f216_CUSTOMER_CONTROL_NUMBER = Field.zoned(s_CUSTOMER_CONTROL, 10, 10, 0, false, false, false);
    private final Field f245_HV_CONTROL_NAME = Field.alphanumeric(s_HOST_CONTROL_ROW, 0, 32, false);
    private final Field f246_HV_CONTROL_VALUE_NUM = Field.binary(s_HOST_CONTROL_ROW, 32, 9, 0, true, false);
    private final Field f247_HV_CONTROL_VALUE_STR = Field.alphanumeric(s_HOST_CONTROL_ROW, 36, 40, false);
    private final Field f248_WS_WEEKDAYS = Field.alphanumeric(s_WS_WEEKDAYS, 0, 63, false);
    private final Field f250_WS_WEEKDAY = Field.alphanumeric(s_WS_WEEKDAYS, 0, 9, false);
    private final Field f252_WS_DT_REM = Field.binary(s_WS_DT_REM, 0, 9, 0, true, false);
    private final Field f257_PARM_LENGTH = Field.binary(s_PARM_BUFFER, 0, 4, 0, false, false);
    private final Field f258_PARM = Field.alphanumeric(s_PARM_BUFFER, 2, 256, false);
    private final Field f259_GG_RETURN_CODE = Field.binary(s_GG_RETURN_CODE, 0, 4, 0, true, false);
    private String f57_SQLCAID;  // SQLCAID PIC X(8)
    private long f58_SQLCABC;  // SQLCABC PIC S9(9) COMP-5
    private long f59_SQLCODE;  // SQLCODE PIC S9(9) COMP-5
    private long f61_SQLERRML;  // SQLERRML PIC S9(4) COMP-5
    private String f63_SQLERRP;  // SQLERRP PIC X(8)
    private String f66_SQLWARN0;  // SQLWARN0 PIC X
    private String f67_SQLWARN1;  // SQLWARN1 PIC X
    private String f68_SQLWARN2;  // SQLWARN2 PIC X
    private String f69_SQLWARN3;  // SQLWARN3 PIC X
    private String f70_SQLWARN4;  // SQLWARN4 PIC X
    private String f71_SQLWARN5;  // SQLWARN5 PIC X
    private String f72_SQLWARN6;  // SQLWARN6 PIC X
    private String f73_SQLWARN7;  // SQLWARN7 PIC X
    private String f74_SQLWARN8;  // SQLWARN8 PIC X
    private String f75_SQLWARN9;  // SQLWARN9 PIC X
    private String f76_SQLWARNA;  // SQLWARNA PIC X
    private String f77_SQLSTATE;  // SQLSTATE PIC X(5)
    private String f79_DISP_SIGN;  // DISP-SIGN PIC X
    private String f81_DISP_REASON_CODE;  // DISP-REASON-CODE PIC X(18)
    private BigDecimal f85_TESTNM;  // TESTNM PIC 9(4) DISPLAY
    private String f87_VSAM_STATUS1;  // VSAM-STATUS1 PIC X
    private String f88_VSAM_STATUS2;  // VSAM-STATUS2 PIC X
    private long f92_FORENAMES_CNT;  // FORENAMES-CNT PIC 9(8) BINARY
    private long f93_FORENAMES_PTR;  // FORENAMES-PTR PIC 9(8) BINARY
    private long f96_STREET_NAME_T_CNT;  // STREET-NAME-T-CNT PIC 9(8) BINARY
    private long f97_STREET_NAME_T_PTR;  // STREET-NAME-T-PTR PIC 9(8) BINARY
    private long f100_STREET_NAME_R_CNT;  // STREET-NAME-R-CNT PIC 9(8) BINARY
    private long f101_STREET_NAME_R_PTR;  // STREET-NAME-R-PTR PIC 9(8) BINARY
    private long f104_TOWN_COUNT;  // TOWN-COUNT PIC 9(8) BINARY
    private long f105_TOWN_PTR;  // TOWN-PTR PIC 9(8) BINARY
    private long f108_INITIALS_CNT;  // INITIALS-CNT PIC 9(8) BINARY
    private long f109_INITIALS_PTR;  // INITIALS-PTR PIC 9(8) BINARY
    private long f149_TITLE_NUMBER;  // TITLE-NUMBER PIC S9(9) BINARY
    private long f153_SURNAMES_CNT;  // SURNAMES-CNT PIC 9(8) BINARY
    private long f154_SURNAMES_PTR;  // SURNAMES-PTR PIC 9(8) BINARY
    private long f164_ACCOUNT_TYPES_COUNT;  // ACCOUNT-TYPES-COUNT PIC 9(8) BINARY
    private long f165_ACCOUNT_TYPES_PTR;  // ACCOUNT-TYPES-PTR PIC 9(8) BINARY
    private long f168_ACCOUNT_INT_RATES_COUNT;  // ACCOUNT-INT-RATES-COUNT PIC 9(8) BINARY
    private long f169_ACCOUNT_INT_RATES_PTR;  // ACCOUNT-INT-RATES-PTR PIC 9(8) BINARY
    private long f172_ACCOUNT_OVERDRAFT_COUNT;  // ACCOUNT-OVERDRAFT-COUNT PIC 9(8) BINARY
    private long f173_ACCOUNT_OVERDRAFT_PTR;  // ACCOUNT-OVERDRAFT-PTR PIC 9(8) BINARY
    private long f174_NO_OF_ACCOUNTS;  // NO-OF-ACCOUNTS PIC 9(8) BINARY
    private String f176_WS_PGM_NAME;  // WS-PGM-NAME PIC X(8)
    private BigDecimal f178_OPENED_DATE_ATTEMPTS;  // OPENED-DATE-ATTEMPTS PIC S9(8) DISPLAY
    private String f179_OPENED_DATE_VALID;  // OPENED-DATE-VALID PIC X
    private long f180_COMMIT_COUNT;  // COMMIT-COUNT PIC S9(8) BINARY
    private String f182_TOD_CLOCK;  // TOD-CLOCK PIC X(20)
    private String f183_PERIOD_START;  // PERIOD-START PIC X(14)
    private long f188_DELAY_INTERVAL;  // DELAY-INTERVAL PIC S9(9) BINARY
    private long f192_DATM_LENGTH;  // DATM-LENGTH PIC 9999 BINARY
    private String f193_DATM_FORMAT;  // DATM-FORMAT PIC X(14)
    private String f194_TIMESTAMP_FUNCTION;  // TIMESTAMP-FUNCTION PIC X(40)
    private BigDecimal f207_WS_TODAY_INT;  // WS-TODAY-INT PIC 9(8) DISPLAY
    private BigDecimal f208_WS_REVIEW_DATE_ADD;  // WS-REVIEW-DATE-ADD PIC 99 DISPLAY
    private BigDecimal f209_WS_NEW_REVIEW_DATE_INT;  // WS-NEW-REVIEW-DATE-INT PIC 9(8) DISPLAY
    private String f213_CUSTOMER_CONTROL_EYECATCHER;  // CUSTOMER-CONTROL-EYECATCHER PIC X(4)
    private BigDecimal f217_NUMBER_OF_CUSTOMERS;  // NUMBER-OF-CUSTOMERS PIC 9(10) DISPLAY
    private BigDecimal f218_LAST_CUSTOMER_NUMBER;  // LAST-CUSTOMER-NUMBER PIC 9(10) DISPLAY
    private String f219_CUSTOMER_CONTROL_SUCCESS_FLAG;  // CUSTOMER-CONTROL-SUCCESS-FLAG PIC X
    private String f220_CUSTOMER_CONTROL_FAIL_CODE;  // CUSTOMER-CONTROL-FAIL-CODE PIC X
    private String f228_ACCOUNT_CONTROL_EYE_CATCHER;  // ACCOUNT-CONTROL-EYE-CATCHER PIC X(4)
    private BigDecimal f231_ACCOUNT_CONTROL_SORT_CODE;  // ACCOUNT-CONTROL-SORT-CODE PIC 9(6) DISPLAY
    private BigDecimal f232_ACCOUNT_CONTROL_NUMBER;  // ACCOUNT-CONTROL-NUMBER PIC 9(8) DISPLAY
    private BigDecimal f233_NUMBER_OF_ACCOUNTS;  // NUMBER-OF-ACCOUNTS PIC 9(8) DISPLAY
    private BigDecimal f234_LAST_ACCOUNT_NUMBER;  // LAST-ACCOUNT-NUMBER PIC 9(8) DISPLAY
    private String f235_ACCOUNT_CONTROL_SUCCESS_FLAG;  // ACCOUNT-CONTROL-SUCCESS-FLAG PIC X
    private String f236_ACCOUNT_CONTROL_FAIL_CODE;  // ACCOUNT-CONTROL-FAIL-CODE PIC X
    private BigDecimal f251_WS_DT;  // WS-DT PIC 9(8) DISPLAY
    private BigDecimal f253_WS_DAY_OF_WEEK_VAL;  // WS-DAY-OF-WEEK-VAL PIC 9 DISPLAY
    private String f254_WS_DAY_TODAY;  // WS-DAY-TODAY PIC X(9)
    private BigDecimal f255_SQLCODE_DISPLAY;  // SQLCODE-DISPLAY PIC S9(8) DISPLAY
    /** CUSTOMER-VSAM-STATUS's bytes, its typed fields written into them first. */
    private Field pack_f86_CUSTOMER_VSAM_STATUS() {
        Cobol.putText(Field.alphanumeric(s_CUSTOMER_VSAM_STATUS, 0, 1, false), f87_VSAM_STATUS1, CS);
        Cobol.putText(Field.alphanumeric(s_CUSTOMER_VSAM_STATUS, 1, 1, false), f88_VSAM_STATUS2, CS);
        return f86_CUSTOMER_VSAM_STATUS;
    }

    /** CUSTOMER-VSAM-STATUS's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_f86_CUSTOMER_VSAM_STATUS() {
        f87_VSAM_STATUS1 = Cobol.text(Field.alphanumeric(s_CUSTOMER_VSAM_STATUS, 0, 1, false), CS);
        f88_VSAM_STATUS2 = Cobol.text(Field.alphanumeric(s_CUSTOMER_VSAM_STATUS, 1, 1, false), CS);
    }

    /** SQLCA's bytes, its typed fields written into them first. */
    private Field pack_f56_SQLCA() {
        Cobol.putText(Field.alphanumeric(s_SQLCA, 0, 8, false), f57_SQLCAID, CS);
        Cobol.putBinary(Field.binary(s_SQLCA, 8, 9, 0, true, true), f58_SQLCABC);
        Cobol.putBinary(Field.binary(s_SQLCA, 12, 9, 0, true, true), f59_SQLCODE);
        Cobol.putBinary(Field.binary(s_SQLCA, 16, 4, 0, true, true), f61_SQLERRML);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 88, 8, false), f63_SQLERRP, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 120, 1, false), f66_SQLWARN0, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 121, 1, false), f67_SQLWARN1, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 122, 1, false), f68_SQLWARN2, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 123, 1, false), f69_SQLWARN3, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 124, 1, false), f70_SQLWARN4, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 125, 1, false), f71_SQLWARN5, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 126, 1, false), f72_SQLWARN6, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 127, 1, false), f73_SQLWARN7, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 128, 1, false), f74_SQLWARN8, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 129, 1, false), f75_SQLWARN9, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 130, 1, false), f76_SQLWARNA, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 131, 5, false), f77_SQLSTATE, CS);
        return f56_SQLCA;
    }

    /** SQLCA's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_f56_SQLCA() {
        f57_SQLCAID = Cobol.text(Field.alphanumeric(s_SQLCA, 0, 8, false), CS);
        f58_SQLCABC = Cobol.num(Field.binary(s_SQLCA, 8, 9, 0, true, true), CS).longValue();
        f59_SQLCODE = Cobol.num(Field.binary(s_SQLCA, 12, 9, 0, true, true), CS).longValue();
        f61_SQLERRML = Cobol.num(Field.binary(s_SQLCA, 16, 4, 0, true, true), CS).longValue();
        f63_SQLERRP = Cobol.text(Field.alphanumeric(s_SQLCA, 88, 8, false), CS);
        f66_SQLWARN0 = Cobol.text(Field.alphanumeric(s_SQLCA, 120, 1, false), CS);
        f67_SQLWARN1 = Cobol.text(Field.alphanumeric(s_SQLCA, 121, 1, false), CS);
        f68_SQLWARN2 = Cobol.text(Field.alphanumeric(s_SQLCA, 122, 1, false), CS);
        f69_SQLWARN3 = Cobol.text(Field.alphanumeric(s_SQLCA, 123, 1, false), CS);
        f70_SQLWARN4 = Cobol.text(Field.alphanumeric(s_SQLCA, 124, 1, false), CS);
        f71_SQLWARN5 = Cobol.text(Field.alphanumeric(s_SQLCA, 125, 1, false), CS);
        f72_SQLWARN6 = Cobol.text(Field.alphanumeric(s_SQLCA, 126, 1, false), CS);
        f73_SQLWARN7 = Cobol.text(Field.alphanumeric(s_SQLCA, 127, 1, false), CS);
        f74_SQLWARN8 = Cobol.text(Field.alphanumeric(s_SQLCA, 128, 1, false), CS);
        f75_SQLWARN9 = Cobol.text(Field.alphanumeric(s_SQLCA, 129, 1, false), CS);
        f76_SQLWARNA = Cobol.text(Field.alphanumeric(s_SQLCA, 130, 1, false), CS);
        f77_SQLSTATE = Cobol.text(Field.alphanumeric(s_SQLCA, 131, 5, false), CS);
    }

    /** CUSTOMER-CONTROL-RECORD's bytes, its typed fields written into them first. */
    private Field pack_f212_CUSTOMER_CONTROL_RECORD() {
        Cobol.putText(Field.alphanumeric(s_CUSTOMER_CONTROL, 0, 4, false), f213_CUSTOMER_CONTROL_EYECATCHER, CS);
        Cobol.store(Field.zoned(s_CUSTOMER_CONTROL, 20, 10, 0, false, false, false), f217_NUMBER_OF_CUSTOMERS, false, CS);
        Cobol.store(Field.zoned(s_CUSTOMER_CONTROL, 30, 10, 0, false, false, false), f218_LAST_CUSTOMER_NUMBER, false, CS);
        Cobol.putText(Field.alphanumeric(s_CUSTOMER_CONTROL, 40, 1, false), f219_CUSTOMER_CONTROL_SUCCESS_FLAG, CS);
        Cobol.putText(Field.alphanumeric(s_CUSTOMER_CONTROL, 41, 1, false), f220_CUSTOMER_CONTROL_FAIL_CODE, CS);
        return f212_CUSTOMER_CONTROL_RECORD;
    }

    /** CUSTOMER-CONTROL-RECORD's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_f212_CUSTOMER_CONTROL_RECORD() {
        f213_CUSTOMER_CONTROL_EYECATCHER = Cobol.text(Field.alphanumeric(s_CUSTOMER_CONTROL, 0, 4, false), CS);
        f219_CUSTOMER_CONTROL_SUCCESS_FLAG = Cobol.text(Field.alphanumeric(s_CUSTOMER_CONTROL, 40, 1, false), CS);
        f220_CUSTOMER_CONTROL_FAIL_CODE = Cobol.text(Field.alphanumeric(s_CUSTOMER_CONTROL, 41, 1, false), CS);
    }

    /** DISP-LOT's bytes, its typed fields written into them first. */
    private Field pack_f78_DISP_LOT() {
        Cobol.putText(Field.alphanumeric(s_DISP_LOT, 0, 1, false), f79_DISP_SIGN, CS);
        return f78_DISP_LOT;
    }

    /** DISP-LOT's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_f78_DISP_LOT() {
        f79_DISP_SIGN = Cobol.text(Field.alphanumeric(s_DISP_LOT, 0, 1, false), CS);
    }

    /** DATM-PICTURE's bytes, its typed fields written into them first. */
    private Field pack_f191_DATM_PICTURE() {
        Cobol.putBinary(Field.binary(s_TIME_DATA, 164, 4, 0, false, false), f192_DATM_LENGTH);
        Cobol.putText(Field.alphanumeric(s_TIME_DATA, 166, 14, false), f193_DATM_FORMAT, CS);
        return f191_DATM_PICTURE;
    }

    /** DATM-PICTURE's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_f191_DATM_PICTURE() {
        f192_DATM_LENGTH = Cobol.num(Field.binary(s_TIME_DATA, 164, 4, 0, false, false), CS).longValue();
        f193_DATM_FORMAT = Cobol.text(Field.alphanumeric(s_TIME_DATA, 166, 14, false), CS);
    }


    private static OutputDataKey id_OutputData(byte[] rec) {
        Storage s = Storage.of(rec);
        OutputDataKey k = new OutputDataKey();
        k.setCustomerSortcode(Cobol.num(Field.zoned(s, 4, 6, 0, false, false, false), CS).intValue());
        k.setCustomerNumber(Cobol.num(Field.zoned(s, 10, 10, 0, false, false, false), CS).longValue());
        return k;
    }

    private DetFiles.DetFile CUSTOMER_FILE;
    private final Funcs.Random funcRandom = new Funcs.Random();

    private final OutputDataRepository outputDataRepository;
    private final ControlRepository controlRepository;
    private final AccountRepository accountRepository;
    private final DatasetResolver datasets;
    private final CobolFiles files;
    private final MainframeClock clock;

    public BankdataService(OutputDataRepository outputDataRepository, ControlRepository controlRepository, AccountRepository accountRepository, DatasetResolver datasets, CobolFiles files, MainframeClock clock) {
        this.outputDataRepository = outputDataRepository;
        this.controlRepository = controlRepository;
        this.accountRepository = accountRepository;
        this.datasets = datasets;
        this.files = files;
        this.clock = clock;
    }

    /** WORKING-STORAGE (and every storage) as its VALUE clauses set it: each entry point starts from here. */
    private void initialState() {
        System.arraycopy(IMAGE_s_CUSTOMER_RECORD_STRUCTURE, 0, s_CUSTOMER_RECORD_STRUCTURE.bytes, 0, IMAGE_s_CUSTOMER_RECORD_STRUCTURE.length);
        System.arraycopy(IMAGE_s_WS_ACCOUNT_OPENED_DAY, 0, s_WS_ACCOUNT_OPENED_DAY.bytes, 0, IMAGE_s_WS_ACCOUNT_OPENED_DAY.length);
        System.arraycopy(IMAGE_s_WS_ACCOUNT_OPENED_MONTH, 0, s_WS_ACCOUNT_OPENED_MONTH.bytes, 0, IMAGE_s_WS_ACCOUNT_OPENED_MONTH.length);
        System.arraycopy(IMAGE_s_WS_ACCOUNT_OPENED_YEAR, 0, s_WS_ACCOUNT_OPENED_YEAR.bytes, 0, IMAGE_s_WS_ACCOUNT_OPENED_YEAR.length);
        System.arraycopy(IMAGE_s_HOST_ACCOUNT_ROW, 0, s_HOST_ACCOUNT_ROW.bytes, 0, IMAGE_s_HOST_ACCOUNT_ROW.length);
        System.arraycopy(IMAGE_s_SQLCA, 0, s_SQLCA.bytes, 0, IMAGE_s_SQLCA.length);
        System.arraycopy(IMAGE_s_DISP_LOT, 0, s_DISP_LOT.bytes, 0, IMAGE_s_DISP_LOT.length);
        System.arraycopy(IMAGE_s_START_KEY, 0, s_START_KEY.bytes, 0, IMAGE_s_START_KEY.length);
        System.arraycopy(IMAGE_s_END_KEY, 0, s_END_KEY.bytes, 0, IMAGE_s_END_KEY.length);
        System.arraycopy(IMAGE_s_STEP_KEY, 0, s_STEP_KEY.bytes, 0, IMAGE_s_STEP_KEY.length);
        System.arraycopy(IMAGE_s_CUSTOMER_VSAM_STATUS, 0, s_CUSTOMER_VSAM_STATUS.bytes, 0, IMAGE_s_CUSTOMER_VSAM_STATUS.length);
        System.arraycopy(IMAGE_s_NEXT_KEY, 0, s_NEXT_KEY.bytes, 0, IMAGE_s_NEXT_KEY.length);
        System.arraycopy(IMAGE_s_FORENAMES, 0, s_FORENAMES.bytes, 0, IMAGE_s_FORENAMES.length);
        System.arraycopy(IMAGE_s_STREET_NAME_TREES, 0, s_STREET_NAME_TREES.bytes, 0, IMAGE_s_STREET_NAME_TREES.length);
        System.arraycopy(IMAGE_s_STREET_NAME_ROADS, 0, s_STREET_NAME_ROADS.bytes, 0, IMAGE_s_STREET_NAME_ROADS.length);
        System.arraycopy(IMAGE_s_TOWNS, 0, s_TOWNS.bytes, 0, IMAGE_s_TOWNS.length);
        System.arraycopy(IMAGE_s_INITIALS, 0, s_INITIALS.bytes, 0, IMAGE_s_INITIALS.length);
        System.arraycopy(IMAGE_s_TITLE_WORDS, 0, s_TITLE_WORDS.bytes, 0, IMAGE_s_TITLE_WORDS.length);
        System.arraycopy(IMAGE_s_TITLE_ALPHABET, 0, s_TITLE_ALPHABET.bytes, 0, IMAGE_s_TITLE_ALPHABET.length);
        System.arraycopy(IMAGE_s_HOUSE_NUMBER, 0, s_HOUSE_NUMBER.bytes, 0, IMAGE_s_HOUSE_NUMBER.length);
        System.arraycopy(IMAGE_s_SURNAMES, 0, s_SURNAMES.bytes, 0, IMAGE_s_SURNAMES.length);
        System.arraycopy(IMAGE_s_RDATE, 0, s_RDATE.bytes, 0, IMAGE_s_RDATE.length);
        System.arraycopy(IMAGE_s_RANDOM_SEED, 0, s_RANDOM_SEED.bytes, 0, IMAGE_s_RANDOM_SEED.length);
        System.arraycopy(IMAGE_s_WS_CNT, 0, s_WS_CNT.bytes, 0, IMAGE_s_WS_CNT.length);
        System.arraycopy(IMAGE_s_SORTCODE, 0, s_SORTCODE.bytes, 0, IMAGE_s_SORTCODE.length);
        System.arraycopy(IMAGE_s_WS_ACCOUNT_NUMBER, 0, s_WS_ACCOUNT_NUMBER.bytes, 0, IMAGE_s_WS_ACCOUNT_NUMBER.length);
        System.arraycopy(IMAGE_s_WS_ACCOUNT_TYPES, 0, s_WS_ACCOUNT_TYPES.bytes, 0, IMAGE_s_WS_ACCOUNT_TYPES.length);
        System.arraycopy(IMAGE_s_WS_ACCOUNT_INT_RATES, 0, s_WS_ACCOUNT_INT_RATES.bytes, 0, IMAGE_s_WS_ACCOUNT_INT_RATES.length);
        System.arraycopy(IMAGE_s_WS_ACCOUNT_OVERDRAFT_LIMS, 0, s_WS_ACCOUNT_OVERDRAFT_LIMS.bytes, 0, IMAGE_s_WS_ACCOUNT_OVERDRAFT_LIMS.length);
        System.arraycopy(IMAGE_s_WS_OVERDRAFT_CONVERSION, 0, s_WS_OVERDRAFT_CONVERSION.bytes, 0, IMAGE_s_WS_OVERDRAFT_CONVERSION.length);
        System.arraycopy(IMAGE_s_WS_SQLCODE_DISPLAY, 0, s_WS_SQLCODE_DISPLAY.bytes, 0, IMAGE_s_WS_SQLCODE_DISPLAY.length);
        System.arraycopy(IMAGE_s_TIME_DATA, 0, s_TIME_DATA.bytes, 0, IMAGE_s_TIME_DATA.length);
        System.arraycopy(IMAGE_s_WS_CURRENT_DATE_DATA, 0, s_WS_CURRENT_DATE_DATA.bytes, 0, IMAGE_s_WS_CURRENT_DATE_DATA.length);
        System.arraycopy(IMAGE_s_WS_CURRENT_DATE_9, 0, s_WS_CURRENT_DATE_9.bytes, 0, IMAGE_s_WS_CURRENT_DATE_9.length);
        System.arraycopy(IMAGE_s_WS_NEW_REVIEW_YYYYMMDD, 0, s_WS_NEW_REVIEW_YYYYMMDD.bytes, 0, IMAGE_s_WS_NEW_REVIEW_YYYYMMDD.length);
        System.arraycopy(IMAGE_s_CUSTOMER_CONTROL, 0, s_CUSTOMER_CONTROL.bytes, 0, IMAGE_s_CUSTOMER_CONTROL.length);
        System.arraycopy(IMAGE_s_ACCOUNT_CONTROL, 0, s_ACCOUNT_CONTROL.bytes, 0, IMAGE_s_ACCOUNT_CONTROL.length);
        System.arraycopy(IMAGE_s_HOST_CONTROL_ROW, 0, s_HOST_CONTROL_ROW.bytes, 0, IMAGE_s_HOST_CONTROL_ROW.length);
        System.arraycopy(IMAGE_s_WS_WEEKDAYS, 0, s_WS_WEEKDAYS.bytes, 0, IMAGE_s_WS_WEEKDAYS.length);
        System.arraycopy(IMAGE_s_WS_DT_REM, 0, s_WS_DT_REM.bytes, 0, IMAGE_s_WS_DT_REM.length);
        System.arraycopy(IMAGE_s_PARM_BUFFER, 0, s_PARM_BUFFER.bytes, 0, IMAGE_s_PARM_BUFFER.length);
        System.arraycopy(IMAGE_s_GG_RETURN_CODE, 0, s_GG_RETURN_CODE.bytes, 0, IMAGE_s_GG_RETURN_CODE.length);
        f57_SQLCAID = "        ";
        f58_SQLCABC = 0L;
        f59_SQLCODE = 0L;
        f61_SQLERRML = 0L;
        f63_SQLERRP = "        ";
        f66_SQLWARN0 = " ";
        f67_SQLWARN1 = " ";
        f68_SQLWARN2 = " ";
        f69_SQLWARN3 = " ";
        f70_SQLWARN4 = " ";
        f71_SQLWARN5 = " ";
        f72_SQLWARN6 = " ";
        f73_SQLWARN7 = " ";
        f74_SQLWARN8 = " ";
        f75_SQLWARN9 = " ";
        f76_SQLWARNA = " ";
        f77_SQLSTATE = "     ";
        f79_DISP_SIGN = " ";
        f81_DISP_REASON_CODE = "                  ";
        f85_TESTNM = new BigDecimal("0");
        f87_VSAM_STATUS1 = " ";
        f88_VSAM_STATUS2 = " ";
        f92_FORENAMES_CNT = 0L;
        f93_FORENAMES_PTR = 0L;
        f96_STREET_NAME_T_CNT = 0L;
        f97_STREET_NAME_T_PTR = 0L;
        f100_STREET_NAME_R_CNT = 0L;
        f101_STREET_NAME_R_PTR = 0L;
        f104_TOWN_COUNT = 0L;
        f105_TOWN_PTR = 0L;
        f108_INITIALS_CNT = 0L;
        f109_INITIALS_PTR = 0L;
        f149_TITLE_NUMBER = 0L;
        f153_SURNAMES_CNT = 0L;
        f154_SURNAMES_PTR = 0L;
        f164_ACCOUNT_TYPES_COUNT = 0L;
        f165_ACCOUNT_TYPES_PTR = 0L;
        f168_ACCOUNT_INT_RATES_COUNT = 0L;
        f169_ACCOUNT_INT_RATES_PTR = 0L;
        f172_ACCOUNT_OVERDRAFT_COUNT = 0L;
        f173_ACCOUNT_OVERDRAFT_PTR = 0L;
        f174_NO_OF_ACCOUNTS = 0L;
        f176_WS_PGM_NAME = "        ";
        f178_OPENED_DATE_ATTEMPTS = new BigDecimal("0");
        f179_OPENED_DATE_VALID = "N";
        f180_COMMIT_COUNT = 0L;
        f182_TOD_CLOCK = "                    ";
        f183_PERIOD_START = "              ";
        f188_DELAY_INTERVAL = 1L;
        f192_DATM_LENGTH = 0L;
        f193_DATM_FORMAT = "              ";
        f194_TIMESTAMP_FUNCTION = "                                        ";
        f207_WS_TODAY_INT = new BigDecimal("0");
        f208_WS_REVIEW_DATE_ADD = new BigDecimal("0");
        f209_WS_NEW_REVIEW_DATE_INT = new BigDecimal("0");
        f213_CUSTOMER_CONTROL_EYECATCHER = "    ";
        f217_NUMBER_OF_CUSTOMERS = new BigDecimal("0");
        f218_LAST_CUSTOMER_NUMBER = new BigDecimal("0");
        f219_CUSTOMER_CONTROL_SUCCESS_FLAG = " ";
        f220_CUSTOMER_CONTROL_FAIL_CODE = " ";
        f228_ACCOUNT_CONTROL_EYE_CATCHER = "    ";
        f231_ACCOUNT_CONTROL_SORT_CODE = new BigDecimal("0");
        f232_ACCOUNT_CONTROL_NUMBER = new BigDecimal("0");
        f233_NUMBER_OF_ACCOUNTS = new BigDecimal("0");
        f234_LAST_ACCOUNT_NUMBER = new BigDecimal("0");
        f235_ACCOUNT_CONTROL_SUCCESS_FLAG = " ";
        f236_ACCOUNT_CONTROL_FAIL_CODE = " ";
        f251_WS_DT = new BigDecimal("0");
        f253_WS_DAY_OF_WEEK_VAL = new BigDecimal("0");
        f254_WS_DAY_TODAY = "         ";
        f255_SQLCODE_DISPLAY = new BigDecimal("0");
        funcRandom.reset();
        DC_1.reset();
        DC_1900.reset();
    }

    /** The program run on its own (no JCL step, no CICS task, no caller): the PROCEDURE DIVISION from its
     *  initial storage; RETURN-CODE. */
    public int runProgram() {
        initialState();
        resetPerform();
        try {
            perform(0, 27);
        } catch (Goback g) {
            // the program ended
        }
        return Cobol.num(f259_GG_RETURN_CODE, CS).intValue();
    }


    private static Dd dd(List<Dd> dds, String name) {
        return dds.stream().filter(d -> name.equals(d.name())).findFirst().orElse(null);
    }

    /** The batch entry. */
    public int runBatch(List<Dd> dds, String parm) {
        boolean truncBefore = Cobol.swapTruncBinary(true);  // TRUNC(STD)
        boolean pfdBefore = Cobol.swapNumprocPfd(false);  // NUMPROC(NOPFD)
        try {
            DetSql.closeAll();  // a step's cursors are its own
            initialState();
            byte[] parmText = (parm == null ? "" : parm).getBytes(CS);
            s_PARM_BUFFER.bytes[0] = (byte) (parmText.length >> 8);
            s_PARM_BUFFER.bytes[1] = (byte) parmText.length;
            System.arraycopy(parmText, 0, s_PARM_BUFFER.bytes, 2, Math.min(parmText.length, s_PARM_BUFFER.bytes.length - 2));
            CUSTOMER_FILE = new DetFiles.Indexed<OutputData>(files, "VSAM", s_CUSTOMER_RECORD_STRUCTURE, 0, 259, 4, 16, outputDataRepository::findAll, e -> e.toRecord(CS), b -> OutputData.fromRecord(b, CS), outputDataRepository::save, CS).withFindById(rec -> outputDataRepository.findById(id_OutputData(rec)));
            try {
                perform(0, 27);
            } catch (Goback g) {
                // the program ended
            }
            return Cobol.num(f259_GG_RETURN_CODE, CS).intValue();
        } finally {
            Cobol.swapTruncBinary(truncBefore);
            Cobol.swapNumprocPfd(pfdBefore);
        }
    }

    @Override
    protected int paragraphCount() { return 28; }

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
            default: throw new IllegalStateException("paragraph " + i);
        }
    }

    /** PREMIERE. */
    private int p0() {

        return 1;
    }

    /** A010. */
    private int p1() {
        // MOVE 'Starting BANKDATA' to TIMESTAMP-FUNCTION
        f194_TIMESTAMP_FUNCTION = "Starting BANKDATA                       ";
        // perform TIMESTAMP
        perform(27, 27);
        // PERFORM INITIALISE-ARRAYS
        perform(15, 17);
        // UNSTRING PARM(1:PARM-LENGTH) DELIMITED BY SPACE OR ',' INTO START-KEY END-KEY STEP-KEY RANDOM-SEED
        Cobol.unstring(f258_PARM.ref(1, Integer.valueOf(Cobol.num(f257_PARM_LENGTH, CS).intValue())), null, null, java.util.List.of(Cobol.Delim.of(" ", false, CS), Cobol.Delim.of(",", false, CS)), CS, Cobol.Into.of(f82_START_KEY), Cobol.Into.of(f83_END_KEY), Cobol.Into.of(f84_STEP_KEY), Cobol.Into.of(f157_RANDOM_SEED));
        // IF END-KEY < START-KEY
        if (Cobol.cmpNum(f83_END_KEY, CS).compareTo(Cobol.cmpNum(f82_START_KEY, CS)) < 0) {
            // MOVE 12 TO RETURN-CODE
            Cobol.move(D12, f259_GG_RETURN_CODE, CS);
            // DISPLAY 'Final customer number cannot be smaller than ' 'first customer number'
            Sysout.display("Final customer number cannot be smaller than ", "first customer number");
            // GOBACK
            if (true) throw new Goback();
        }
        // IF step-key = zero
        if (Cobol.cmpNum(f84_STEP_KEY, CS).compareTo(BigDecimal.ZERO) == 0) {
            // MOVE 12 TO RETURN-CODE
            Cobol.move(D12, f259_GG_RETURN_CODE, CS);
            // DISPLAY 'Gap between customers cannot be zero'
            Sysout.display("Gap between customers cannot be zero");
            // GOBACK
            if (true) throw new Goback();
        }
        // PERFORM GET-TODAYS-DATE
        perform(21, 23);
        // PERFORM DELETE-DB2-ROWS
        perform(18, 20);
        // COMPUTE FORENAMES-PTR = FORENAMES-CNT * FUNCTION RANDOM(RANDOM-SEED-NUMERIC)
        BigDecimal v1 = BigDecimal.valueOf(f92_FORENAMES_CNT).multiply(funcRandom.next(Cobol.num(f158_RANDOM_SEED_NUMERIC, CS)));
        f93_FORENAMES_PTR = Cobol.binary(v1, 8, false, false, CS);
        // COMPUTE INITIALS-PTR = INITIALS-CNT * FUNCTION RANDOM
        BigDecimal v2 = BigDecimal.valueOf(f108_INITIALS_CNT).multiply(funcRandom.next());
        f109_INITIALS_PTR = Cobol.binary(v2, 8, false, false, CS);
        // COMPUTE SURNAMES-PTR = SURNAMES-CNT * FUNCTION RANDOM
        BigDecimal v3 = BigDecimal.valueOf(f153_SURNAMES_CNT).multiply(funcRandom.next());
        f154_SURNAMES_PTR = Cobol.binary(v3, 8, false, false, CS);
        // COMPUTE TOWN-PTR = TOWN-COUNT * FUNCTION RANDOM
        BigDecimal v4 = BigDecimal.valueOf(f104_TOWN_COUNT).multiply(funcRandom.next());
        f105_TOWN_PTR = Cobol.binary(v4, 8, false, false, CS);
        // COMPUTE STREET-NAME-R-PTR = STREET-NAME-R-CNT * FUNCTION RANDOM
        BigDecimal v5 = BigDecimal.valueOf(f100_STREET_NAME_R_CNT).multiply(funcRandom.next());
        f101_STREET_NAME_R_PTR = Cobol.binary(v5, 8, false, false, CS);
        // COMPUTE STREET-NAME-T-PTR = STREET-NAME-T-CNT * FUNCTION RANDOM
        BigDecimal v6 = BigDecimal.valueOf(f96_STREET_NAME_T_CNT).multiply(funcRandom.next());
        f97_STREET_NAME_T_PTR = Cobol.binary(v6, 8, false, false, CS);
        // COMPUTE ACCOUNT-TYPES-PTR = ACCOUNT-TYPES-COUNT * FUNCTION RANDOM
        BigDecimal v7 = BigDecimal.valueOf(f164_ACCOUNT_TYPES_COUNT).multiply(funcRandom.next());
        f165_ACCOUNT_TYPES_PTR = Cobol.binary(v7, 8, false, false, CS);
        // OPEN OUTPUT CUSTOMER-FILE
        pack_f86_CUSTOMER_VSAM_STATUS();
        String st8 = CUSTOMER_FILE.open("OUTPUT");
        Cobol.move(st8, f86_CUSTOMER_VSAM_STATUS, CS);
        unpack_f86_CUSTOMER_VSAM_STATUS();
        // IF CUSTOMER-VSAM-STATUS NOT EQUAL '00' THEN
        if (!(Cobol.compare(pack_f86_CUSTOMER_VSAM_STATUS(), "00", CS) == 0)) {
            // DISPLAY 'Error opening CUSTOMER file, status=' CUSTOMER-VSAM-STATUS
            pack_f86_CUSTOMER_VSAM_STATUS();
            Sysout.display("Error opening CUSTOMER file, status=", Cobol.displayText(f86_CUSTOMER_VSAM_STATUS, CS));
            unpack_f86_CUSTOMER_VSAM_STATUS();
            // MOVE 12 TO RETURN-CODE
            Cobol.move(D12, f259_GG_RETURN_CODE, CS);
            // PERFORM PROGRAM-DONE
            perform(3, 5);
        }
        // MOVE 'Populating Customer + Account files' to TIMESTAMP-FUNCTION
        f194_TIMESTAMP_FUNCTION = "Populating Customer + Account files     ";
        // perform TIMESTAMP
        perform(27, 27);
        // MOVE ZERO TO COMMIT-COUNT
        f180_COMMIT_COUNT = 0L;
        // MOVE ZERO TO LAST-CUSTOMER-NUMBER NUMBER-OF-CUSTOMERS
        f218_LAST_CUSTOMER_NUMBER = BigDecimal.ZERO;
        f217_NUMBER_OF_CUSTOMERS = BigDecimal.ZERO;
        // MOVE ZERO TO LAST-ACCOUNT-NUMBER NUMBER-OF-ACCOUNTS
        f234_LAST_ACCOUNT_NUMBER = BigDecimal.ZERO;
        f233_NUMBER_OF_ACCOUNTS = BigDecimal.ZERO;
        // PERFORM TEST BEFORE VARYING NEXT-KEY FROM START-KEY BY STEP-KEY UNTIL NEXT-KEY > END-KEY
        Cobol.move(f82_START_KEY, f89_NEXT_KEY, CS);
        while (!(Cobol.cmpNum(f89_NEXT_KEY, CS).compareTo(Cobol.cmpNum(f83_END_KEY, CS)) > 0)) {
            // INITIALIZE CUSTOMER-RECORD IN CUSTOMER-RECORD-STRUCTURE
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f2_CUSTOMER_RECORD.storage(), f2_CUSTOMER_RECORD.offset() + 0, 4, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f2_CUSTOMER_RECORD.storage(), f2_CUSTOMER_RECORD.offset() + 4, 6, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f2_CUSTOMER_RECORD.storage(), f2_CUSTOMER_RECORD.offset() + 10, 10, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f2_CUSTOMER_RECORD.storage(), f2_CUSTOMER_RECORD.offset() + 20, 60, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(f2_CUSTOMER_RECORD.storage(), f2_CUSTOMER_RECORD.offset() + 80, 160, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f2_CUSTOMER_RECORD.storage(), f2_CUSTOMER_RECORD.offset() + 240, 8, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f2_CUSTOMER_RECORD.storage(), f2_CUSTOMER_RECORD.offset() + 248, 3, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(f2_CUSTOMER_RECORD.storage(), f2_CUSTOMER_RECORD.offset() + 251, 8, 0, false, false, false), CS);
            // SET CUSTOMER-EYECATCHER-VALUE TO TRUE
            Cobol.move("CUST", f3_CUSTOMER_EYECATCHER, CS);
            // MOVE NEXT-KEY TO CUSTOMER-NUMBER
            Cobol.move(f89_NEXT_KEY, f6_CUSTOMER_NUMBER, CS);
            // MOVE NEXT-KEY TO LAST-CUSTOMER-NUMBER
            f218_LAST_CUSTOMER_NUMBER = Cobol.zoned(Cobol.num(f89_NEXT_KEY, CS), 10, 0, false, false, CS);
            // ADD 1 TO NUMBER-OF-CUSTOMERS GIVING NUMBER-OF-CUSTOMERS
            BigDecimal v9 = D1.add(f217_NUMBER_OF_CUSTOMERS);
            f217_NUMBER_OF_CUSTOMERS = Cobol.zoned(v9, 10, 0, false, false, CS);
            // COMPUTE TITLE-NUMBER = ((36 - 1) * FUNCTION RANDOM) + 1
            BigDecimal v10 = Cobol.add(D35.multiply(funcRandom.next()), DC_1);
            f149_TITLE_NUMBER = Cobol.binary(v10, 9, true, false, CS);
            // COMPUTE FORENAMES-PTR = ((FORENAMES-CNT - 1) * FUNCTION RANDOM) + 1
            BigDecimal v11 = Cobol.add(Cobol.align(Cobol.subtract(BigDecimal.valueOf(f92_FORENAMES_CNT), DC_1), 0).multiply(funcRandom.next()), DC_1);
            f93_FORENAMES_PTR = Cobol.binary(v11, 8, false, false, CS);
            // COMPUTE INITIALS-PTR = ((INITIALS-CNT - 1) * FUNCTION RANDOM) + 1
            BigDecimal v12 = Cobol.add(Cobol.align(Cobol.subtract(BigDecimal.valueOf(f108_INITIALS_CNT), DC_1), 0).multiply(funcRandom.next()), DC_1);
            f109_INITIALS_PTR = Cobol.binary(v12, 8, false, false, CS);
            // COMPUTE SURNAMES-PTR = ((SURNAMES-CNT - 1) * FUNCTION RANDOM) + 1
            BigDecimal v13 = Cobol.add(Cobol.align(Cobol.subtract(BigDecimal.valueOf(f153_SURNAMES_CNT), DC_1), 0).multiply(funcRandom.next()), DC_1);
            f154_SURNAMES_PTR = Cobol.binary(v13, 8, false, false, CS);
            // COMPUTE HOUSE-NUMBER = (99 * FUNCTION RANDOM) + 1
            BigDecimal v14 = Cobol.add(D99.multiply(funcRandom.next()), DC_1);
            Cobol.store(f150_HOUSE_NUMBER, v14, false, CS);
            // COMPUTE STREET-NAME-T-PTR = ((STREET-NAME-T-CNT - 1) * FUNCTION RANDOM) + 1
            BigDecimal v15 = Cobol.add(Cobol.align(Cobol.subtract(BigDecimal.valueOf(f96_STREET_NAME_T_CNT), DC_1), 0).multiply(funcRandom.next()), DC_1);
            f97_STREET_NAME_T_PTR = Cobol.binary(v15, 8, false, false, CS);
            // COMPUTE STREET-NAME-R-PTR = ((STREET-NAME-R-CNT - 1) * FUNCTION RANDOM) + 1
            BigDecimal v16 = Cobol.add(Cobol.align(Cobol.subtract(BigDecimal.valueOf(f100_STREET_NAME_R_CNT), DC_1), 0).multiply(funcRandom.next()), DC_1);
            f101_STREET_NAME_R_PTR = Cobol.binary(v16, 8, false, false, CS);
            // COMPUTE TOWN-PTR = ((TOWN-COUNT - 1) * FUNCTION RANDOM) + 1
            BigDecimal v17 = Cobol.add(Cobol.align(Cobol.subtract(BigDecimal.valueOf(f104_TOWN_COUNT), DC_1), 0).multiply(funcRandom.next()), DC_1);
            f105_TOWN_PTR = Cobol.binary(v17, 8, false, false, CS);
            // MOVE SPACES TO CUSTOMER-NAME
            Cobol.moveFigurative(Figurative.SPACES, f7_CUSTOMER_NAME, CS);
            // STRING TITLE-WORD(TITLE-NUMBER) DELIMITED BY SPACE ' ' DELIMITED BY SIZE FORENAME(FORENAMES-PTR) DELIMITED BY SPACE ' ' DELIMITED BY SIZE INITIAL-CHAR
            Cobol.string(f7_CUSTOMER_NAME, null, CS, Cobol.StringPart.delimited(f111_TITLE_WORD.at(BigDecimal.valueOf(f149_TITLE_NUMBER).intValue(), 9), " ", CS), Cobol.StringPart.size(" ", CS), Cobol.StringPart.delimited(f91_FORENAME.at(BigDecimal.valueOf(f93_FORENAMES_PTR).intValue(), 20), " ", CS), Cobol.StringPart.size(" ", CS), Cobol.StringPart.delimited(f107_INITIAL_CHARACTER.at(BigDecimal.valueOf(f109_INITIALS_PTR).intValue(), 1), " ", CS), Cobol.StringPart.size(" ", CS), Cobol.StringPart.size(f152_SURNAME.at(BigDecimal.valueOf(f154_SURNAMES_PTR).intValue(), 20)));
            // MOVE SPACES TO CUSTOMER-ADDRESS
            Cobol.moveFigurative(Figurative.SPACES, f8_CUSTOMER_ADDRESS, CS);
            // STRING HOUSE-NUMBER DELIMITED BY SIZE ' ' DELIMITED BY SIZE STREET-NAME-TREE(STREET-NAME-T-PTR) DELIMITED BY SPACE ' ' DELIMITED BY SIZE STREET-NAME-R
            Cobol.string(f8_CUSTOMER_ADDRESS, null, CS, Cobol.StringPart.size(f150_HOUSE_NUMBER), Cobol.StringPart.size(" ", CS), Cobol.StringPart.delimited(f95_STREET_NAME_TREE.at(BigDecimal.valueOf(f97_STREET_NAME_T_PTR).intValue(), 20), " ", CS), Cobol.StringPart.size(" ", CS), Cobol.StringPart.delimited(f99_STREET_NAME_ROAD.at(BigDecimal.valueOf(f101_STREET_NAME_R_PTR).intValue(), 20), " ", CS), Cobol.StringPart.size(", ", CS), Cobol.StringPart.delimited(f103_TOWN.at(BigDecimal.valueOf(f105_TOWN_PTR).intValue(), 20), " ", CS));
            // COMPUTE CUSTOMER-BIRTH-DAY = ((28 - 1) * FUNCTION RANDOM) + 1
            BigDecimal v18 = Cobol.add(D27.multiply(funcRandom.next()), DC_1);
            Cobol.store(f11_CUSTOMER_BIRTH_DAY, v18, false, CS);
            // COMPUTE CUSTOMER-BIRTH-MONTH = ((12 - 1) * FUNCTION RANDOM) + 1
            BigDecimal v19 = Cobol.add(D11.multiply(funcRandom.next()), DC_1);
            Cobol.store(f12_CUSTOMER_BIRTH_MONTH, v19, false, CS);
            // COMPUTE CUSTOMER-BIRTH-YEAR = ((2000 - 1900) * FUNCTION RANDOM) + 1900
            BigDecimal v20 = Cobol.add(D100.multiply(funcRandom.next()), DC_1900);
            Cobol.store(f13_CUSTOMER_BIRTH_YEAR, v20, false, CS);
            // MOVE SORTCODE TO CUSTOMER-SORTCODE
            Cobol.move(f160_SORTCODE, f5_CUSTOMER_SORTCODE, CS);
            // COMPUTE CUSTOMER-CREDIT-SCORE = ((999 - 1) * FUNCTION RANDOM) + 1
            BigDecimal v21 = Cobol.add(D998.multiply(funcRandom.next()), DC_1);
            Cobol.store(f14_CUSTOMER_CREDIT_SCORE, v21, false, CS);
            // COMPUTE WS-REVIEW-DATE-ADD = ((21 - 1) * FUNCTION RANDOM) + 1
            BigDecimal v22 = Cobol.add(D20.multiply(funcRandom.next()), DC_1);
            f208_WS_REVIEW_DATE_ADD = Cobol.zoned(v22, 2, 0, false, false, CS);
            // COMPUTE WS-NEW-REVIEW-DATE-INT = WS-TODAY-INT + WS-REVIEW-DATE-ADD
            BigDecimal v23 = f207_WS_TODAY_INT.add(f208_WS_REVIEW_DATE_ADD);
            f209_WS_NEW_REVIEW_DATE_INT = Cobol.zoned(v23, 8, 0, false, false, CS);
            // COMPUTE WS-NEW-REVIEW-YYYYMMDD = FUNCTION DATE-OF-INTEGER (WS-NEW-REVIEW-DATE-INT)
            BigDecimal v24 = Funcs.dateOfInteger(f209_WS_NEW_REVIEW_DATE_INT);
            Cobol.store(f210_WS_NEW_REVIEW_YYYYMMDD, v24, false, CS);
            // MOVE WS-NEW-REVIEW-YYYYMMDD(1:4) TO CUSTOMER-CS-REVIEW-YEAR
            Cobol.move(f210_WS_NEW_REVIEW_YYYYMMDD.ref(1, Integer.valueOf(4)), f19_CUSTOMER_CS_REVIEW_YEAR, CS);
            // MOVE WS-NEW-REVIEW-YYYYMMDD(5:2) TO CUSTOMER-CS-REVIEW-MONTH
            Cobol.move(f210_WS_NEW_REVIEW_YYYYMMDD.ref(5, Integer.valueOf(2)), f18_CUSTOMER_CS_REVIEW_MONTH, CS);
            // MOVE WS-NEW-REVIEW-YYYYMMDD(7:2) TO CUSTOMER-CS-REVIEW-DAY
            Cobol.move(f210_WS_NEW_REVIEW_YYYYMMDD.ref(7, Integer.valueOf(2)), f17_CUSTOMER_CS_REVIEW_DAY, CS);
            // WRITE CUSTOMER-RECORD-STRUCTURE
            pack_f86_CUSTOMER_VSAM_STATUS();
            String st25 = CUSTOMER_FILE.write(259);
            Cobol.move(st25, f86_CUSTOMER_VSAM_STATUS, CS);
            unpack_f86_CUSTOMER_VSAM_STATUS();
            // IF CUSTOMER-VSAM-STATUS NOT EQUAL '00' THEN
            if (!(Cobol.compare(pack_f86_CUSTOMER_VSAM_STATUS(), "00", CS) == 0)) {
                // DISPLAY 'Error writing to VSAM file, status=' CUSTOMER-VSAM-STATUS
                pack_f86_CUSTOMER_VSAM_STATUS();
                Sysout.display("Error writing to VSAM file, status=", Cobol.displayText(f86_CUSTOMER_VSAM_STATUS, CS));
                unpack_f86_CUSTOMER_VSAM_STATUS();
                // MOVE 12 TO RETURN-CODE
                Cobol.move(D12, f259_GG_RETURN_CODE, CS);
                // PERFORM PROGRAM-DONE
                perform(3, 5);
            }
            // PERFORM DEFINE-ACC
            perform(6, 8);
            // ADD 1 TO COMMIT-COUNT GIVING COMMIT-COUNT
            BigDecimal v26 = D1.add(BigDecimal.valueOf(f180_COMMIT_COUNT));
            f180_COMMIT_COUNT = Cobol.binary(v26, 8, true, false, CS);
            // IF COMMIT-COUNT > 1000
            if (f180_COMMIT_COUNT > 1000L) {
                // EXEC SQL COMMIT WORK END-EXEC
                pack_f56_SQLCA();
                DetSql.commit(f56_SQLCA, "BANKDATA:581", CS);
                unpack_f56_SQLCA();
                // MOVE ZERO TO COMMIT-COUNT
                f180_COMMIT_COUNT = 0L;
            }
            Cobol.store(f89_NEXT_KEY, Cobol.receiverNum(f89_NEXT_KEY, CS).add(Cobol.num(f84_STEP_KEY, CS)), false, CS);
        }
        // MOVE '000000' TO CUSTOMER-CONTROL-SORTCODE
        Cobol.move("000000", f215_CUSTOMER_CONTROL_SORTCODE, CS);
        // MOVE '9999999999' TO CUSTOMER-CONTROL-NUMBER
        Cobol.move("9999999999", f216_CUSTOMER_CONTROL_NUMBER, CS);
        // SET CUSTOMER-CONTROL-EYECATCHER-V TO TRUE
        f213_CUSTOMER_CONTROL_EYECATCHER = "CTRL";
        // MOVE CUSTOMER-CONTROL-RECORD TO CUSTOMER-RECORD IN CUSTOMER-RECORD-STRUCTURE
        pack_f212_CUSTOMER_CONTROL_RECORD();
        Cobol.move(f212_CUSTOMER_CONTROL_RECORD, f2_CUSTOMER_RECORD, CS);
        // WRITE CUSTOMER-RECORD-STRUCTURE
        pack_f86_CUSTOMER_VSAM_STATUS();
        String st27 = CUSTOMER_FILE.write(259);
        Cobol.move(st27, f86_CUSTOMER_VSAM_STATUS, CS);
        unpack_f86_CUSTOMER_VSAM_STATUS();
        // IF CUSTOMER-VSAM-STATUS NOT EQUAL '00' THEN
        if (!(Cobol.compare(pack_f86_CUSTOMER_VSAM_STATUS(), "00", CS) == 0)) {
            // DISPLAY 'Error writing CUSTOMER-CONTROL-RECORD file' ', status=' CUSTOMER-VSAM-STATUS
            pack_f86_CUSTOMER_VSAM_STATUS();
            Sysout.display("Error writing CUSTOMER-CONTROL-RECORD file", ", status=", Cobol.displayText(f86_CUSTOMER_VSAM_STATUS, CS));
            unpack_f86_CUSTOMER_VSAM_STATUS();
            // MOVE 12 TO RETURN-CODE
            Cobol.move(D12, f259_GG_RETURN_CODE, CS);
            // PERFORM PROGRAM-DONE
            perform(3, 5);
        }
        // MOVE SPACES TO HV-CONTROL-NAME
        Cobol.moveFigurative(Figurative.SPACES, f245_HV_CONTROL_NAME, CS);
        // MOVE LAST-ACCOUNT-NUMBER TO HV-CONTROL-VALUE-NUM
        Cobol.move(f234_LAST_ACCOUNT_NUMBER, f246_HV_CONTROL_VALUE_NUM, CS);
        // MOVE SPACES TO HV-CONTROL-VALUE-STR
        Cobol.moveFigurative(Figurative.SPACES, f247_HV_CONTROL_VALUE_STR, CS);
        // STRING SORTCODE DELIMITED BY SIZE '-' DELIMITED BY SIZE 'ACCOUNT-LAST' DELIMITED BY SIZE INTO HV-CONTROL-NAME
        Cobol.string(f245_HV_CONTROL_NAME, null, CS, Cobol.StringPart.size(f160_SORTCODE), Cobol.StringPart.size("-", CS), Cobol.StringPart.size("ACCOUNT-LAST", CS));
        // EXEC SQL INSERT INTO CONTROL (CONTROL_NAME, CONTROL_VALUE_NUM, CONTROL_VALUE_STR ) VALUES (:HV-CONTROL-NAME, :HV-CONTROL-VALUE-NUM, :HV-CONTROL-VALUE-
        pack_f56_SQLCA();
        java.util.Map<String, Object> sqlParams28 = new java.util.HashMap<>();
        sqlParams28.put("hvControlName", DetSql.charIn(f245_HV_CONTROL_NAME, CS));
        sqlParams28.put("hvControlValueNum", DetSql.numIn(f246_HV_CONTROL_VALUE_NUM, CS));
        sqlParams28.put("hvControlValueStr", DetSql.charIn(f247_HV_CONTROL_VALUE_STR, CS));
        DetSql.update(f56_SQLCA, "BANKDATA:613", () -> controlRepository.insertL613Bankdata(sqlParams28), false, CS);
        unpack_f56_SQLCA();
        // IF SQLCODE IS NOT EQUAL TO ZERO
        if (!(f59_SQLCODE == 0L)) {
            // MOVE SQLCODE TO WS-SQLCODE-DISPLAY
            Cobol.move(BigDecimal.valueOf(f59_SQLCODE), f177_WS_SQLCODE_DISPLAY, CS);
            // DISPLAY 'Error inserting last account control record ' ws-sqlcode-display '.' HV-CONTROL-NAME, ',' HV-CONTROL-VALUE-NUM
            Sysout.display("Error inserting last account control record ", Cobol.displayText(f177_WS_SQLCODE_DISPLAY, CS), ".", Cobol.displayText(f245_HV_CONTROL_NAME, CS), ",", Cobol.displayText(f246_HV_CONTROL_VALUE_NUM, CS));
        }
        // MOVE SPACES TO HV-CONTROL-NAME
        Cobol.moveFigurative(Figurative.SPACES, f245_HV_CONTROL_NAME, CS);
        // MOVE NUMBER-OF-ACCOUNTS TO HV-CONTROL-VALUE-NUM
        Cobol.move(f233_NUMBER_OF_ACCOUNTS, f246_HV_CONTROL_VALUE_NUM, CS);
        // MOVE SPACES TO HV-CONTROL-VALUE-STR
        Cobol.moveFigurative(Figurative.SPACES, f247_HV_CONTROL_VALUE_STR, CS);
        // STRING SORTCODE DELIMITED BY SIZE '-' DELIMITED BY SIZE 'ACCOUNT-COUNT' DELIMITED BY SIZE INTO HV-CONTROL-NAME
        Cobol.string(f245_HV_CONTROL_NAME, null, CS, Cobol.StringPart.size(f160_SORTCODE), Cobol.StringPart.size("-", CS), Cobol.StringPart.size("ACCOUNT-COUNT", CS));
        // EXEC SQL INSERT INTO CONTROL (CONTROL_NAME, CONTROL_VALUE_NUM, CONTROL_VALUE_STR ) VALUES (:HV-CONTROL-NAME, :HV-CONTROL-VALUE-NUM, :HV-CONTROL-VALUE-
        pack_f56_SQLCA();
        java.util.Map<String, Object> sqlParams29 = new java.util.HashMap<>();
        sqlParams29.put("hvControlName", DetSql.charIn(f245_HV_CONTROL_NAME, CS));
        sqlParams29.put("hvControlValueNum", DetSql.numIn(f246_HV_CONTROL_VALUE_NUM, CS));
        sqlParams29.put("hvControlValueStr", DetSql.charIn(f247_HV_CONTROL_VALUE_STR, CS));
        DetSql.update(f56_SQLCA, "BANKDATA:642", () -> controlRepository.insertL642Bankdata(sqlParams29), false, CS);
        unpack_f56_SQLCA();
        // IF SQLCODE IS NOT EQUAL TO ZERO
        if (!(f59_SQLCODE == 0L)) {
            // MOVE SQLCODE TO WS-SQLCODE-DISPLAY
            Cobol.move(BigDecimal.valueOf(f59_SQLCODE), f177_WS_SQLCODE_DISPLAY, CS);
            // DISPLAY 'Error inserting account count control record ' ws-sqlcode-display '.' HV-CONTROL-NAME, ',' HV-CONTROL-VALUE-NUM
            Sysout.display("Error inserting account count control record ", Cobol.displayText(f177_WS_SQLCODE_DISPLAY, CS), ".", Cobol.displayText(f245_HV_CONTROL_NAME, CS), ",", Cobol.displayText(f246_HV_CONTROL_VALUE_NUM, CS));
        }
        // CLOSE CUSTOMER-FILE
        pack_f86_CUSTOMER_VSAM_STATUS();
        String st30 = CUSTOMER_FILE.close();
        Cobol.move(st30, f86_CUSTOMER_VSAM_STATUS, CS);
        unpack_f86_CUSTOMER_VSAM_STATUS();
        // MOVE 'Finishing BANKDATA' to TIMESTAMP-FUNCTION
        f194_TIMESTAMP_FUNCTION = "Finishing BANKDATA                      ";
        // perform TIMESTAMP
        perform(27, 27);
        return 2;
    }

    /** A999. */
    private int p2() {
        // EXIT
        return 3;
    }

    /** PROGRAM-DONE. */
    private int p3() {

        return 4;
    }

    /** PD010. */
    private int p4() {
        // GOBACK
        if (true) throw new Goback();
        return 5;
    }

    /** PD999. */
    private int p5() {
        // EXIT
        return 6;
    }

    /** DEFINE-ACC. */
    private int p6() {

        return 7;
    }

    /** DA010. */
    private int p7() {
        // COMPUTE NO-OF-ACCOUNTS = ((5 - 1) * FUNCTION RANDOM) + 1
        BigDecimal v31 = Cobol.add(D4.multiply(funcRandom.next()), DC_1);
        f174_NO_OF_ACCOUNTS = Cobol.binary(v31, 8, false, false, CS);
        // PERFORM POPULATE-ACC VARYING WS-CNT FROM 1 BY 1 UNTIL WS-CNT > NO-OF-ACCOUNTS
        Cobol.move(D1, f159_WS_CNT, CS);
        while (!(BigDecimal.valueOf(f174_NO_OF_ACCOUNTS).compareTo(Cobol.num(f159_WS_CNT, CS)) < 0)) {
            perform(9, 11);
            Cobol.store(f159_WS_CNT, Cobol.receiverNum(f159_WS_CNT, CS).add(D1), false, CS);
        }
        // EXEC SQL COMMIT WORK END-EXEC
        pack_f56_SQLCA();
        DetSql.commit(f56_SQLCA, "BANKDATA:706", CS);
        unpack_f56_SQLCA();
        return 8;
    }

    /** DA999. */
    private int p8() {
        // EXIT
        return 9;
    }

    /** POPULATE-ACC. */
    private int p9() {

        return 10;
    }

    /** PA010. */
    private int p10() {
        // MOVE 0 TO HV-ACCOUNT-OPENED-DAY HV-ACCOUNT-OPENED-MONTH HV-ACCOUNT-OPENED-YEAR
        Cobol.move("0", f34_HV_ACCOUNT_OPENED_DAY, CS);
        Cobol.move("0", f36_HV_ACCOUNT_OPENED_MONTH, CS);
        Cobol.move("0", f38_HV_ACCOUNT_OPENED_YEAR, CS);
        // MOVE 0 TO OPENED-DATE-ATTEMPTS
        f178_OPENED_DATE_ATTEMPTS = Cobol.zoned(D0, 8, 0, true, false, CS);
        // MOVE 'N' TO OPENED-DATE-VALID
        f179_OPENED_DATE_VALID = "N";
        // PERFORM GENERATE-OPENED-DATE UNTIL OPENED-DATE-VALID = 'Y'
        while (!(f179_OPENED_DATE_VALID.equals("Y"))) {
            perform(12, 14);
        }
        // MOVE 'ACCT' TO HV-ACCOUNT-EYECATCHER OF HOST-ACCOUNT-ROW
        Cobol.move("ACCT", f25_HV_ACCOUNT_EYECATCHER, CS);
        // MOVE CUSTOMER-NUMBER TO HV-ACCOUNT-CUST-NO OF HOST-ACCOUNT-ROW
        Cobol.move(f6_CUSTOMER_NUMBER, f26_HV_ACCOUNT_CUST_NO, CS);
        // MOVE SORTCODE TO HV-ACCOUNT-SORT-CODE OF HOST-ACCOUNT-ROW
        Cobol.move(f160_SORTCODE, f28_HV_ACCOUNT_SORT_CODE, CS);
        // MOVE WS-ACCOUNT-NUMBER TO HV-ACCOUNT-NUMBER OF HOST-ACCOUNT-ROW
        Cobol.move(f161_WS_ACCOUNT_NUMBER, f29_HV_ACCOUNT_NUMBER, CS);
        // MOVE WS-ACCOUNT-NUMBER TO LAST-ACCOUNT-NUMBER
        f234_LAST_ACCOUNT_NUMBER = Cobol.zoned(Cobol.num(f161_WS_ACCOUNT_NUMBER, CS), 8, 0, false, false, CS);
        // MOVE WS-ACCOUNT-TYPE(WS-CNT) TO HV-ACCOUNT-TYPE OF HOST-ACCOUNT-ROW
        Cobol.move(f163_WS_ACCOUNT_TYPE.at(Cobol.num(f159_WS_CNT, CS).intValue(), 8), f30_HV_ACCOUNT_TYPE, CS);
        // MOVE WS-ACCOUNT-INT-RATE(WS-CNT) TO HV-ACCOUNT-INTEREST-RATE OF HOST-ACCOUNT-ROW
        Cobol.move(f167_WS_ACCOUNT_INT_RATE.at(Cobol.num(f159_WS_CNT, CS).intValue(), 6), f31_HV_ACCOUNT_INTEREST_RATE, CS);
        // MOVE '.' TO HV-ACCOUNT-OPENED-DELIM1
        Cobol.move(".", f35_HV_ACCOUNT_OPENED_DELIM1, CS);
        // MOVE '.' TO HV-ACCOUNT-OPENED-DELIM2
        Cobol.move(".", f37_HV_ACCOUNT_OPENED_DELIM2, CS);
        // MOVE WS-ACCOUNT-OVERDRAFT-LIM(WS-CNT) TO WS-OVERDRAFT-CONVERSION
        Cobol.move(f171_WS_ACCOUNT_OVERDRAFT_LIM.at(Cobol.num(f159_WS_CNT, CS).intValue(), 8), f175_WS_OVERDRAFT_CONVERSION, CS);
        // MOVE WS-OVERDRAFT-CONVERSION TO HV-ACCOUNT-OVERDRAFT-LIMIT OF HOST-ACCOUNT-ROW
        Cobol.move(f175_WS_OVERDRAFT_CONVERSION, f39_HV_ACCOUNT_OVERDRAFT_LIMIT, CS);
        // MOVE '2021' TO HV-ACCOUNT-LAST-STMT-YEAR OF HOST-ACCOUNT-ROW
        Cobol.move("2021", f46_HV_ACCOUNT_LAST_STMT_YEAR, CS);
        // MOVE '.' TO HV-ACCOUNT-LAST-STMT-DELIM1
        Cobol.move(".", f43_HV_ACCOUNT_LAST_STMT_DELIM1, CS);
        // MOVE '07' TO HV-ACCOUNT-LAST-STMT-MONTH OF HOST-ACCOUNT-ROW
        Cobol.move("07", f44_HV_ACCOUNT_LAST_STMT_MONTH, CS);
        // MOVE '.' TO HV-ACCOUNT-LAST-STMT-DELIM2
        Cobol.move(".", f45_HV_ACCOUNT_LAST_STMT_DELIM2, CS);
        // MOVE '01' TO HV-ACCOUNT-LAST-STMT-DAY OF HOST-ACCOUNT-ROW
        Cobol.move("01", f42_HV_ACCOUNT_LAST_STMT_DAY, CS);
        // MOVE '2021' TO HV-ACCOUNT-NEXT-STMT-YEAR OF HOST-ACCOUNT-ROW
        Cobol.move("2021", f53_HV_ACCOUNT_NEXT_STMT_YEAR, CS);
        // MOVE '.' TO HV-ACCOUNT-NEXT-STMT-DELIM1
        Cobol.move(".", f50_HV_ACCOUNT_NEXT_STMT_DELIM1, CS);
        // MOVE '08' TO HV-ACCOUNT-NEXT-STMT-MONTH OF HOST-ACCOUNT-ROW
        Cobol.move("08", f51_HV_ACCOUNT_NEXT_STMT_MONTH, CS);
        // MOVE '.' TO HV-ACCOUNT-NEXT-STMT-DELIM2
        Cobol.move(".", f52_HV_ACCOUNT_NEXT_STMT_DELIM2, CS);
        // MOVE '01' TO HV-ACCOUNT-NEXT-STMT-DAY OF HOST-ACCOUNT-ROW
        Cobol.move("01", f49_HV_ACCOUNT_NEXT_STMT_DAY, CS);
        // COMPUTE HV-ACCOUNT-AVAILABLE-BALANCE = ((999999 - 1) * FUNCTION RANDOM) + 1
        BigDecimal v32 = Cobol.add(D999998.multiply(funcRandom.next()), DC_1);
        Cobol.store(f54_HV_ACCOUNT_AVAILABLE_BALANCE, v32, false, CS);
        // MOVE HV-ACCOUNT-AVAILABLE-BALANCE TO HV-ACCOUNT-ACTUAL-BALANCE
        Cobol.move(f54_HV_ACCOUNT_AVAILABLE_BALANCE, f55_HV_ACCOUNT_ACTUAL_BALANCE, CS);
        // IF HV-ACCOUNT-TYPE OF HOST-ACCOUNT-ROW = 'LOAN ' OR HV-ACCOUNT-TYPE OF HOST-ACCOUNT-ROW = 'MORTGAGE'
        if ((Cobol.compare(f30_HV_ACCOUNT_TYPE, "LOAN    ", CS) == 0 || Cobol.compare(f30_HV_ACCOUNT_TYPE, "MORTGAGE", CS) == 0)) {
            // COMPUTE HV-ACCOUNT-ACTUAL-BALANCE = 0 - HV-ACCOUNT-ACTUAL-BALANCE OF HOST-ACCOUNT-ROW
            BigDecimal v33 = D0.subtract(Cobol.num(f55_HV_ACCOUNT_ACTUAL_BALANCE, CS));
            Cobol.store(f55_HV_ACCOUNT_ACTUAL_BALANCE, v33, false, CS);
            // COMPUTE HV-ACCOUNT-AVAILABLE-BALANCE OF HOST-ACCOUNT-ROW = 0 - HV-ACCOUNT-AVAILABLE-BALANCE OF HOST-ACCOUNT-ROW
            BigDecimal v34 = D0.subtract(Cobol.num(f54_HV_ACCOUNT_AVAILABLE_BALANCE, CS));
            Cobol.store(f54_HV_ACCOUNT_AVAILABLE_BALANCE, v34, false, CS);
        }
        // EXEC SQL INSERT INTO ACCOUNT (ACCOUNT_EYECATCHER, ACCOUNT_CUSTOMER_NUMBER, ACCOUNT_SORTCODE, ACCOUNT_NUMBER, ACCOUNT_TYPE, ACCOUNT_INTEREST_RATE, ACCO
        pack_f56_SQLCA();
        java.util.Map<String, Object> sqlParams35 = new java.util.HashMap<>();
        sqlParams35.put("hvAccountEyecatcher", DetSql.charIn(f25_HV_ACCOUNT_EYECATCHER, CS));
        sqlParams35.put("hvAccountCustNo", DetSql.charIn(f26_HV_ACCOUNT_CUST_NO, CS));
        sqlParams35.put("hvAccountSortCode", DetSql.charIn(f28_HV_ACCOUNT_SORT_CODE, CS));
        sqlParams35.put("hvAccountNumber", DetSql.charIn(f29_HV_ACCOUNT_NUMBER, CS));
        sqlParams35.put("hvAccountType", DetSql.charIn(f30_HV_ACCOUNT_TYPE, CS));
        sqlParams35.put("hvAccountInterestRate", DetSql.numIn(f31_HV_ACCOUNT_INTEREST_RATE, CS));
        sqlParams35.put("hvAccountOpened", DetSql.charIn(f32_HV_ACCOUNT_OPENED, CS));
        sqlParams35.put("hvAccountOverdraftLimit", DetSql.numIn(f39_HV_ACCOUNT_OVERDRAFT_LIMIT, CS));
        sqlParams35.put("hvAccountLastStmtDate", DetSql.charIn(f40_HV_ACCOUNT_LAST_STMT_DATE, CS));
        sqlParams35.put("hvAccountNextStmtDate", DetSql.charIn(f47_HV_ACCOUNT_NEXT_STMT_DATE, CS));
        sqlParams35.put("hvAccountAvailableBalance", DetSql.numIn(f54_HV_ACCOUNT_AVAILABLE_BALANCE, CS));
        sqlParams35.put("hvAccountActualBalance", DetSql.numIn(f55_HV_ACCOUNT_ACTUAL_BALANCE, CS));
        DetSql.update(f56_SQLCA, "BANKDATA:808", () -> accountRepository.insertL808Bankdata(sqlParams35), false, CS);
        unpack_f56_SQLCA();
        // IF SQLCODE NOT = 0
        if (!(f59_SQLCODE == 0L)) {
            // MOVE SQLCODE TO WS-SQLCODE-DISPLAY
            Cobol.move(BigDecimal.valueOf(f59_SQLCODE), f177_WS_SQLCODE_DISPLAY, CS);
            // EVALUATE TRUE
            if ((Cobol.num(f64_SQLERRD.at(3, 4), CS).compareTo(D13172878) == 0)) {
                // MOVE 'TIMEOUT (00C900E)' TO DISP-REASON-CODE
                f81_DISP_REASON_CODE = "TIMEOUT  (00C900E)";
            } else if ((Cobol.num(f64_SQLERRD.at(3, 4), CS).compareTo(D13172872) == 0)) {
                // MOVE 'DEADLOCK (00C9088)' TO DISP-REASON-CODE
                f81_DISP_REASON_CODE = "DEADLOCK (00C9088)";
            } else if (true) {
                // MOVE 'Unknown ReasonCode' TO DISP-REASON-CODE
                f81_DISP_REASON_CODE = "Unknown ReasonCode";
            }
            // DISPLAY DISP-REASON-CODE
            Sysout.display(f81_DISP_REASON_CODE);
            // DISPLAY 'Error inserting rows on ACCOUNT table.' 'For ACC no=' HV-ACCOUNT-NUMBER ' for SORTCODE=' HV-ACCOUNT-SORT-CODE 'SQLCODE=' WS-SQLCODE-DISPLAY '
            Sysout.display("Error inserting rows on ACCOUNT table.", "For ACC no=", Cobol.displayText(f29_HV_ACCOUNT_NUMBER, CS), " for SORTCODE=", Cobol.displayText(f28_HV_ACCOUNT_SORT_CODE, CS), "SQLCODE=", Cobol.displayText(f177_WS_SQLCODE_DISPLAY, CS), ",SQLSTATE=", f77_SQLSTATE, ",SQLERRMC=", Cobol.displayText(f62_SQLERRMC.ref(1, Integer.valueOf(BigDecimal.valueOf(f61_SQLERRML).intValue())), CS), ",sqlerrd(1)=", Cobol.displayText(f64_SQLERRD.at(1, 4), CS), ",sqlerrd(2)=", Cobol.displayText(f64_SQLERRD.at(2, 4), CS), ",sqlerrd(3)=", Cobol.displayText(f64_SQLERRD.at(3, 4), CS), ",sqlerrd(4)=", Cobol.displayText(f64_SQLERRD.at(4, 4), CS), ",sqlerrd(5)=", Cobol.displayText(f64_SQLERRD.at(5, 4), CS), ",sqlerrd(6)=", Cobol.displayText(f64_SQLERRD.at(6, 4), CS));
            // MOVE 12 TO RETURN-CODE
            Cobol.move(D12, f259_GG_RETURN_CODE, CS);
            // PERFORM PROGRAM-DONE
            perform(3, 5);
        }
        // MOVE WS-ACCOUNT-NUMBER TO LAST-ACCOUNT-NUMBER
        f234_LAST_ACCOUNT_NUMBER = Cobol.zoned(Cobol.num(f161_WS_ACCOUNT_NUMBER, CS), 8, 0, false, false, CS);
        // ADD 1 TO NUMBER-OF-ACCOUNTS GIVING NUMBER-OF-ACCOUNTS
        BigDecimal v36 = D1.add(f233_NUMBER_OF_ACCOUNTS);
        f233_NUMBER_OF_ACCOUNTS = Cobol.zoned(v36, 8, 0, false, false, CS);
        // ADD 1 TO WS-ACCOUNT-NUMBER
        BigDecimal t37 = D1;
        Cobol.store(f161_WS_ACCOUNT_NUMBER, Cobol.receiverNum(f161_WS_ACCOUNT_NUMBER, CS).add(t37), false, CS);
        return 11;
    }

    /** PA999. */
    private int p11() {
        // EXIT
        return 12;
    }

    /** GENERATE-OPENED-DATE. */
    private int p12() {

        return 13;
    }

    /** GOD010. */
    private int p13() {
        // COMPUTE WS-ACCOUNT-OPENED-DAY = ((28 - 1) * FUNCTION RANDOM) + 1
        BigDecimal v39 = Cobol.add(D27.multiply(funcRandom.next()), DC_1);
        Cobol.store(f20_WS_ACCOUNT_OPENED_DAY, v39, false, CS);
        // MOVE WS-ACCOUNT-OPENED-DAY TO HV-ACCOUNT-OPENED-DAY
        Cobol.move(f20_WS_ACCOUNT_OPENED_DAY, f34_HV_ACCOUNT_OPENED_DAY, CS);
        // COMPUTE WS-ACCOUNT-OPENED-MONTH = ((12 - 1) * FUNCTION RANDOM) + 1
        BigDecimal v40 = Cobol.add(D11.multiply(funcRandom.next()), DC_1);
        Cobol.store(f21_WS_ACCOUNT_OPENED_MONTH, v40, false, CS);
        // MOVE WS-ACCOUNT-OPENED-MONTH TO HV-ACCOUNT-OPENED-MONTH
        Cobol.move(f21_WS_ACCOUNT_OPENED_MONTH, f36_HV_ACCOUNT_OPENED_MONTH, CS);
        // COMPUTE WS-ACCOUNT-OPENED-YEAR = ((2014 - CUSTOMER-BIRTH-YEAR) * FUNCTION RANDOM) + CUSTOMER-BIRTH-YEAR
        BigDecimal v41 = Cobol.align(Cobol.align(D2014.subtract(Cobol.num(f13_CUSTOMER_BIRTH_YEAR, CS)), 0).multiply(funcRandom.next()), 0).add(Cobol.num(f13_CUSTOMER_BIRTH_YEAR, CS));
        Cobol.store(f22_WS_ACCOUNT_OPENED_YEAR, v41, false, CS);
        // MOVE WS-ACCOUNT-OPENED-YEAR TO HV-ACCOUNT-OPENED-YEAR
        Cobol.move(f22_WS_ACCOUNT_OPENED_YEAR, f38_HV_ACCOUNT_OPENED_YEAR, CS);
        // ADD 1 TO OPENED-DATE-ATTEMPTS GIVING OPENED-DATE-ATTEMPTS
        BigDecimal v42 = D1.add(f178_OPENED_DATE_ATTEMPTS);
        f178_OPENED_DATE_ATTEMPTS = Cobol.zoned(v42, 8, 0, true, false, CS);
        // IF HV-ACCOUNT-OPENED-YEAR > CUSTOMER-BIRTH-YEAR
        if (Cobol.compare(f38_HV_ACCOUNT_OPENED_YEAR, f13_CUSTOMER_BIRTH_YEAR, CS) > 0) {
            // MOVE 'Y' TO OPENED-DATE-VALID
            f179_OPENED_DATE_VALID = "Y";
            // GO TO GOD999
            if (true) return GOTO | 14;
        }
        // IF OPENED-DATE-ATTEMPTS > 100
        if (f178_OPENED_DATE_ATTEMPTS.compareTo(D100) > 0) {
            // MOVE 'Y' TO OPENED-DATE-VALID
            f179_OPENED_DATE_VALID = "Y";
            // MOVE CUSTOMER-BIRTH-DAY TO HV-ACCOUNT-OPENED-DAY
            Cobol.move(f11_CUSTOMER_BIRTH_DAY, f34_HV_ACCOUNT_OPENED_DAY, CS);
            // MOVE CUSTOMER-BIRTH-MONTH TO HV-ACCOUNT-OPENED-MONTH
            Cobol.move(f12_CUSTOMER_BIRTH_MONTH, f36_HV_ACCOUNT_OPENED_MONTH, CS);
            // MOVE CUSTOMER-BIRTH-YEAR TO HV-ACCOUNT-OPENED-YEAR
            Cobol.move(f13_CUSTOMER_BIRTH_YEAR, f38_HV_ACCOUNT_OPENED_YEAR, CS);
        }
        return 14;
    }

    /** GOD999. */
    private int p14() {
        // EXIT
        return 15;
    }

    /** INITIALISE-ARRAYS. */
    private int p15() {

        return 16;
    }

    /** IA010. */
    private int p16() {
        // MOVE TITLE-ALPHABET TO TITLE-WORDS
        Cobol.move(f112_TITLE_ALPHABET, f110_TITLE_WORDS, CS);
        // MOVE 50 TO FORENAMES-CNT
        f92_FORENAMES_CNT = 50L;
        // MOVE 'Michael' TO FORENAME(01)
        Cobol.move("Michael", f91_FORENAME.at(1, 20), CS);
        // MOVE 'Will' TO FORENAME(02)
        Cobol.move("Will", f91_FORENAME.at(2, 20), CS);
        // MOVE 'Geoff' TO FORENAME(03)
        Cobol.move("Geoff", f91_FORENAME.at(3, 20), CS);
        // MOVE 'Chris' TO FORENAME(04)
        Cobol.move("Chris", f91_FORENAME.at(4, 20), CS);
        // MOVE 'Dave' TO FORENAME(05)
        Cobol.move("Dave", f91_FORENAME.at(5, 20), CS);
        // MOVE 'Luke' TO FORENAME(06)
        Cobol.move("Luke", f91_FORENAME.at(6, 20), CS);
        // MOVE 'Adam' TO FORENAME(07)
        Cobol.move("Adam", f91_FORENAME.at(7, 20), CS);
        // MOVE 'Giuseppe' TO FORENAME(08)
        Cobol.move("Giuseppe", f91_FORENAME.at(8, 20), CS);
        // MOVE 'James' TO FORENAME(09)
        Cobol.move("James", f91_FORENAME.at(9, 20), CS);
        // MOVE 'Jon' TO FORENAME(10)
        Cobol.move("Jon", f91_FORENAME.at(10, 20), CS);
        // MOVE 'Andy' TO FORENAME(11)
        Cobol.move("Andy", f91_FORENAME.at(11, 20), CS);
        // MOVE 'Lou' TO FORENAME(12)
        Cobol.move("Lou", f91_FORENAME.at(12, 20), CS);
        // MOVE 'Robert' TO FORENAME(13)
        Cobol.move("Robert", f91_FORENAME.at(13, 20), CS);
        // MOVE 'Sam' TO FORENAME(14)
        Cobol.move("Sam", f91_FORENAME.at(14, 20), CS);
        // MOVE 'Frederick' TO FORENAME(15)
        Cobol.move("Frederick", f91_FORENAME.at(15, 20), CS);
        // MOVE 'Buford' TO FORENAME(16)
        Cobol.move("Buford", f91_FORENAME.at(16, 20), CS);
        // MOVE 'William' TO FORENAME(17)
        Cobol.move("William", f91_FORENAME.at(17, 20), CS);
        // MOVE 'Howard' TO FORENAME(18)
        Cobol.move("Howard", f91_FORENAME.at(18, 20), CS);
        // MOVE 'Anthony' TO FORENAME(19)
        Cobol.move("Anthony", f91_FORENAME.at(19, 20), CS);
        // MOVE 'Bruce' TO FORENAME(20)
        Cobol.move("Bruce", f91_FORENAME.at(20, 20), CS);
        // MOVE 'Peter' TO FORENAME(21)
        Cobol.move("Peter", f91_FORENAME.at(21, 20), CS);
        // MOVE 'Stephen' TO FORENAME(22)
        Cobol.move("Stephen", f91_FORENAME.at(22, 20), CS);
        // MOVE 'Donald' TO FORENAME(23)
        Cobol.move("Donald", f91_FORENAME.at(23, 20), CS);
        // MOVE 'Dennis' TO FORENAME(24)
        Cobol.move("Dennis", f91_FORENAME.at(24, 20), CS);
        // MOVE 'Harold' TO FORENAME(25)
        Cobol.move("Harold", f91_FORENAME.at(25, 20), CS);
        // MOVE 'Amy' TO FORENAME(26)
        Cobol.move("Amy", f91_FORENAME.at(26, 20), CS);
        // MOVE 'Belinda' TO FORENAME(27)
        Cobol.move("Belinda", f91_FORENAME.at(27, 20), CS);
        // MOVE 'Charlotte' TO FORENAME(28)
        Cobol.move("Charlotte", f91_FORENAME.at(28, 20), CS);
        // MOVE 'Donna' TO FORENAME(29)
        Cobol.move("Donna", f91_FORENAME.at(29, 20), CS);
        // MOVE 'Felicia' TO FORENAME(30)
        Cobol.move("Felicia", f91_FORENAME.at(30, 20), CS);
        // MOVE 'Gretchen' TO FORENAME(31)
        Cobol.move("Gretchen", f91_FORENAME.at(31, 20), CS);
        // MOVE 'Henrietta' TO FORENAME(32)
        Cobol.move("Henrietta", f91_FORENAME.at(32, 20), CS);
        // MOVE 'Imogen' TO FORENAME(33)
        Cobol.move("Imogen", f91_FORENAME.at(33, 20), CS);
        // MOVE 'Josephine' TO FORENAME(34)
        Cobol.move("Josephine", f91_FORENAME.at(34, 20), CS);
        // MOVE 'Kimberley' TO FORENAME(35)
        Cobol.move("Kimberley", f91_FORENAME.at(35, 20), CS);
        // MOVE 'Lucy' TO FORENAME(36)
        Cobol.move("Lucy", f91_FORENAME.at(36, 20), CS);
        // MOVE 'Monica' TO FORENAME(37)
        Cobol.move("Monica", f91_FORENAME.at(37, 20), CS);
        // MOVE 'Natalie' TO FORENAME(38)
        Cobol.move("Natalie", f91_FORENAME.at(38, 20), CS);
        // MOVE 'Ophelia' TO FORENAME(39)
        Cobol.move("Ophelia", f91_FORENAME.at(39, 20), CS);
        // MOVE 'Patricia' TO FORENAME(40)
        Cobol.move("Patricia", f91_FORENAME.at(40, 20), CS);
        // MOVE 'Querida' TO FORENAME(41)
        Cobol.move("Querida", f91_FORENAME.at(41, 20), CS);
        // MOVE 'Rachel' TO FORENAME(42)
        Cobol.move("Rachel", f91_FORENAME.at(42, 20), CS);
        // MOVE 'Samantha' TO FORENAME(43)
        Cobol.move("Samantha", f91_FORENAME.at(43, 20), CS);
        // MOVE 'Tanya' TO FORENAME(44)
        Cobol.move("Tanya", f91_FORENAME.at(44, 20), CS);
        // MOVE 'Ulrika' TO FORENAME(45)
        Cobol.move("Ulrika", f91_FORENAME.at(45, 20), CS);
        // MOVE 'Virginia' TO FORENAME(46)
        Cobol.move("Virginia", f91_FORENAME.at(46, 20), CS);
        // MOVE 'Wendy' TO FORENAME(47)
        Cobol.move("Wendy", f91_FORENAME.at(47, 20), CS);
        // MOVE 'Xaviera' TO FORENAME(48)
        Cobol.move("Xaviera", f91_FORENAME.at(48, 20), CS);
        // MOVE 'Yvonne' TO FORENAME(49)
        Cobol.move("Yvonne", f91_FORENAME.at(49, 20), CS);
        // MOVE 'Zsa Zsa' TO FORENAME(50)
        Cobol.move("Zsa Zsa", f91_FORENAME.at(50, 20), CS);
        // MOVE 30 TO INITIALS-CNT
        f108_INITIALS_CNT = 30L;
        // MOVE 'ABCDEFGHIJLKMNOPQRSTUVWXYZ ' TO INITIALS
        Cobol.move("ABCDEFGHIJLKMNOPQRSTUVWXYZ    ", f106_INITIALS, CS);
        // MOVE 50 TO SURNAMES-CNT
        f153_SURNAMES_CNT = 50L;
        // MOVE 'Jones' TO SURNAME(01)
        Cobol.move("Jones", f152_SURNAME.at(1, 20), CS);
        // MOVE 'Davidson' TO SURNAME(02)
        Cobol.move("Davidson", f152_SURNAME.at(2, 20), CS);
        // MOVE 'Baker' TO SURNAME(03)
        Cobol.move("Baker", f152_SURNAME.at(3, 20), CS);
        // MOVE 'Smith' TO SURNAME(04)
        Cobol.move("Smith", f152_SURNAME.at(4, 20), CS);
        // MOVE 'Taylor' TO SURNAME(05)
        Cobol.move("Taylor", f152_SURNAME.at(5, 20), CS);
        // MOVE 'Evans' TO SURNAME(06)
        Cobol.move("Evans", f152_SURNAME.at(6, 20), CS);
        // MOVE 'Roberts' TO SURNAME(07)
        Cobol.move("Roberts", f152_SURNAME.at(7, 20), CS);
        // MOVE 'Wright' TO SURNAME(08)
        Cobol.move("Wright", f152_SURNAME.at(8, 20), CS);
        // MOVE 'Walker' TO SURNAME(09)
        Cobol.move("Walker", f152_SURNAME.at(9, 20), CS);
        // MOVE 'Green' TO SURNAME(10)
        Cobol.move("Green", f152_SURNAME.at(10, 20), CS);
        // MOVE 'Price' TO SURNAME(11)
        Cobol.move("Price", f152_SURNAME.at(11, 20), CS);
        // MOVE 'Downton' TO SURNAME(12)
        Cobol.move("Downton", f152_SURNAME.at(12, 20), CS);
        // MOVE 'Gatting' TO SURNAME(13)
        Cobol.move("Gatting", f152_SURNAME.at(13, 20), CS);
        // MOVE 'Robinson' TO SURNAME(14)
        Cobol.move("Robinson", f152_SURNAME.at(14, 20), CS);
        // MOVE 'Justice' TO SURNAME(15)
        Cobol.move("Justice", f152_SURNAME.at(15, 20), CS);
        // MOVE 'Tell' TO SURNAME(16)
        Cobol.move("Tell", f152_SURNAME.at(16, 20), CS);
        // MOVE 'Stark' TO SURNAME(17)
        Cobol.move("Stark", f152_SURNAME.at(17, 20), CS);
        // MOVE 'Strange' TO SURNAME(18)
        Cobol.move("Strange", f152_SURNAME.at(18, 20), CS);
        // MOVE 'Parker' TO SURNAME(19)
        Cobol.move("Parker", f152_SURNAME.at(19, 20), CS);
        // MOVE 'Blake' TO SURNAME(20)
        Cobol.move("Blake", f152_SURNAME.at(20, 20), CS);
        // MOVE 'Jackson' TO SURNAME(21)
        Cobol.move("Jackson", f152_SURNAME.at(21, 20), CS);
        // MOVE 'Groves' TO SURNAME(22)
        Cobol.move("Groves", f152_SURNAME.at(22, 20), CS);
        // MOVE 'Palmer' TO SURNAME(23)
        Cobol.move("Palmer", f152_SURNAME.at(23, 20), CS);
        // MOVE 'Ramsbottom' TO SURNAME(24)
        Cobol.move("Ramsbottom", f152_SURNAME.at(24, 20), CS);
        // MOVE 'Lloyd' TO SURNAME(24)
        Cobol.move("Lloyd", f152_SURNAME.at(24, 20), CS);
        // MOVE 'Hughes' TO SURNAME(25)
        Cobol.move("Hughes", f152_SURNAME.at(25, 20), CS);
        // MOVE 'Briggs' TO SURNAME(26)
        Cobol.move("Briggs", f152_SURNAME.at(26, 20), CS);
        // MOVE 'Higins' TO SURNAME(27)
        Cobol.move("Higins", f152_SURNAME.at(27, 20), CS);
        // MOVE 'Goodwin' TO SURNAME(28)
        Cobol.move("Goodwin", f152_SURNAME.at(28, 20), CS);
        // MOVE 'Valmont' TO SURNAME(29)
        Cobol.move("Valmont", f152_SURNAME.at(29, 20), CS);
        // MOVE 'Brown' TO SURNAME(30)
        Cobol.move("Brown", f152_SURNAME.at(30, 20), CS);
        // MOVE 'Hopkins' TO SURNAME(31)
        Cobol.move("Hopkins", f152_SURNAME.at(31, 20), CS);
        // MOVE 'Bonney' TO SURNAME(32)
        Cobol.move("Bonney", f152_SURNAME.at(32, 20), CS);
        // MOVE 'Jenkins' TO SURNAME(33)
        Cobol.move("Jenkins", f152_SURNAME.at(33, 20), CS);
        // MOVE 'Lloyd' TO SURNAME(34)
        Cobol.move("Lloyd", f152_SURNAME.at(34, 20), CS);
        // MOVE 'Wilmore' TO SURNAME(35)
        Cobol.move("Wilmore", f152_SURNAME.at(35, 20), CS);
        // MOVE 'Franklin' TO SURNAME(36)
        Cobol.move("Franklin", f152_SURNAME.at(36, 20), CS);
        // MOVE 'Renton' TO SURNAME(37)
        Cobol.move("Renton", f152_SURNAME.at(37, 20), CS);
        // MOVE 'Seward' TO SURNAME(38)
        Cobol.move("Seward", f152_SURNAME.at(38, 20), CS);
        // MOVE 'Morris' TO SURNAME(39)
        Cobol.move("Morris", f152_SURNAME.at(39, 20), CS);
        // MOVE 'Johnson' TO SURNAME(40)
        Cobol.move("Johnson", f152_SURNAME.at(40, 20), CS);
        // MOVE 'Brennan' TO SURNAME(41)
        Cobol.move("Brennan", f152_SURNAME.at(41, 20), CS);
        // MOVE 'Thomson' TO SURNAME(42)
        Cobol.move("Thomson", f152_SURNAME.at(42, 20), CS);
        // MOVE 'Barker' TO SURNAME(43)
        Cobol.move("Barker", f152_SURNAME.at(43, 20), CS);
        // MOVE 'Corbett' TO SURNAME(44)
        Cobol.move("Corbett", f152_SURNAME.at(44, 20), CS);
        // MOVE 'Weber' TO SURNAME(45)
        Cobol.move("Weber", f152_SURNAME.at(45, 20), CS);
        // MOVE 'Leigh' TO SURNAME(46)
        Cobol.move("Leigh", f152_SURNAME.at(46, 20), CS);
        // MOVE 'Croft' TO SURNAME(47)
        Cobol.move("Croft", f152_SURNAME.at(47, 20), CS);
        // MOVE 'Walken' TO SURNAME(48)
        Cobol.move("Walken", f152_SURNAME.at(48, 20), CS);
        // MOVE 'Dubois' TO SURNAME(49)
        Cobol.move("Dubois", f152_SURNAME.at(49, 20), CS);
        // MOVE 'Stephens' TO SURNAME(50)
        Cobol.move("Stephens", f152_SURNAME.at(50, 20), CS);
        // MOVE 26 TO STREET-NAME-T-CNT
        f96_STREET_NAME_T_CNT = 26L;
        // MOVE 19 TO STREET-NAME-R-CNT
        f100_STREET_NAME_R_CNT = 19L;
        // MOVE 'Acacia' to STREET-NAME-TREE(1)
        Cobol.move("Acacia", f95_STREET_NAME_TREE.at(1, 20), CS);
        // MOVE 'Birch' to STREET-NAME-TREE(2)
        Cobol.move("Birch", f95_STREET_NAME_TREE.at(2, 20), CS);
        // MOVE 'Cypress' to STREET-NAME-TREE(3)
        Cobol.move("Cypress", f95_STREET_NAME_TREE.at(3, 20), CS);
        // MOVE 'Douglas' to STREET-NAME-TREE(4)
        Cobol.move("Douglas", f95_STREET_NAME_TREE.at(4, 20), CS);
        // MOVE 'Elm' to STREET-NAME-TREE(5)
        Cobol.move("Elm", f95_STREET_NAME_TREE.at(5, 20), CS);
        // MOVE 'Fir' to STREET-NAME-TREE(6)
        Cobol.move("Fir", f95_STREET_NAME_TREE.at(6, 20), CS);
        // MOVE 'Gorse' to STREET-NAME-TREE(7)
        Cobol.move("Gorse", f95_STREET_NAME_TREE.at(7, 20), CS);
        // MOVE 'Holly' to STREET-NAME-TREE(8)
        Cobol.move("Holly", f95_STREET_NAME_TREE.at(8, 20), CS);
        // MOVE 'Ironwood' to STREET-NAME-TREE(9)
        Cobol.move("Ironwood", f95_STREET_NAME_TREE.at(9, 20), CS);
        // MOVE 'Joshua' to STREET-NAME-TREE(10)
        Cobol.move("Joshua", f95_STREET_NAME_TREE.at(10, 20), CS);
        // MOVE 'Kapok' to STREET-NAME-TREE(11)
        Cobol.move("Kapok", f95_STREET_NAME_TREE.at(11, 20), CS);
        // MOVE 'Laburnam' to STREET-NAME-TREE(12)
        Cobol.move("Laburnam", f95_STREET_NAME_TREE.at(12, 20), CS);
        // MOVE 'Maple' to STREET-NAME-TREE(13)
        Cobol.move("Maple", f95_STREET_NAME_TREE.at(13, 20), CS);
        // MOVE 'Nutmeg' to STREET-NAME-TREE(14)
        Cobol.move("Nutmeg", f95_STREET_NAME_TREE.at(14, 20), CS);
        // MOVE 'Oak' to STREET-NAME-TREE(15)
        Cobol.move("Oak", f95_STREET_NAME_TREE.at(15, 20), CS);
        // MOVE 'Pine' to STREET-NAME-TREE(16)
        Cobol.move("Pine", f95_STREET_NAME_TREE.at(16, 20), CS);
        // MOVE 'Quercine' to STREET-NAME-TREE(17)
        Cobol.move("Quercine", f95_STREET_NAME_TREE.at(17, 20), CS);
        // MOVE 'Rowan' to STREET-NAME-TREE(18)
        Cobol.move("Rowan", f95_STREET_NAME_TREE.at(18, 20), CS);
        // MOVE 'Sycamore' to STREET-NAME-TREE(19)
        Cobol.move("Sycamore", f95_STREET_NAME_TREE.at(19, 20), CS);
        // MOVE 'Thorn' to STREET-NAME-TREE(20)
        Cobol.move("Thorn", f95_STREET_NAME_TREE.at(20, 20), CS);
        // MOVE 'Ulmus' to STREET-NAME-TREE(21)
        Cobol.move("Ulmus", f95_STREET_NAME_TREE.at(21, 20), CS);
        // MOVE 'Viburnum' to STREET-NAME-TREE(22)
        Cobol.move("Viburnum", f95_STREET_NAME_TREE.at(22, 20), CS);
        // MOVE 'Willow' to STREET-NAME-TREE(23)
        Cobol.move("Willow", f95_STREET_NAME_TREE.at(23, 20), CS);
        // MOVE 'Xylophone' to STREET-NAME-TREE(24)
        Cobol.move("Xylophone", f95_STREET_NAME_TREE.at(24, 20), CS);
        // MOVE 'Yew' to STREET-NAME-TREE(25)
        Cobol.move("Yew", f95_STREET_NAME_TREE.at(25, 20), CS);
        // MOVE 'Zebratree' to STREET-NAME-TREE(26)
        Cobol.move("Zebratree", f95_STREET_NAME_TREE.at(26, 20), CS);
        // MOVE 'Avenue' to STREET-NAME-ROAD(1)
        Cobol.move("Avenue", f99_STREET_NAME_ROAD.at(1, 20), CS);
        // MOVE 'Boulevard' to STREET-NAME-ROAD(2)
        Cobol.move("Boulevard", f99_STREET_NAME_ROAD.at(2, 20), CS);
        // MOVE 'Close' to STREET-NAME-ROAD(3)
        Cobol.move("Close", f99_STREET_NAME_ROAD.at(3, 20), CS);
        // MOVE 'Crescent' to STREET-NAME-ROAD(4)
        Cobol.move("Crescent", f99_STREET_NAME_ROAD.at(4, 20), CS);
        // MOVE 'Drive' to STREET-NAME-ROAD(5)
        Cobol.move("Drive", f99_STREET_NAME_ROAD.at(5, 20), CS);
        // MOVE 'Escalade' to STREET-NAME-ROAD(6)
        Cobol.move("Escalade", f99_STREET_NAME_ROAD.at(6, 20), CS);
        // MOVE 'Frontage' to STREET-NAME-ROAD(7)
        Cobol.move("Frontage", f99_STREET_NAME_ROAD.at(7, 20), CS);
        // MOVE 'Lane' to STREET-NAME-ROAD(8)
        Cobol.move("Lane", f99_STREET_NAME_ROAD.at(8, 20), CS);
        // MOVE 'Mews' to STREET-NAME-ROAD(9)
        Cobol.move("Mews", f99_STREET_NAME_ROAD.at(9, 20), CS);
        // MOVE 'Rise' to STREET-NAME-ROAD(10)
        Cobol.move("Rise", f99_STREET_NAME_ROAD.at(10, 20), CS);
        // MOVE 'Court' to STREET-NAME-ROAD(11)
        Cobol.move("Court", f99_STREET_NAME_ROAD.at(11, 20), CS);
        // MOVE 'Opening' to STREET-NAME-ROAD(12)
        Cobol.move("Opening", f99_STREET_NAME_ROAD.at(12, 20), CS);
        // MOVE 'Loke' to STREET-NAME-ROAD(13)
        Cobol.move("Loke", f99_STREET_NAME_ROAD.at(13, 20), CS);
        // MOVE 'Square' to STREET-NAME-ROAD(14)
        Cobol.move("Square", f99_STREET_NAME_ROAD.at(14, 20), CS);
        // MOVE 'Houses' to STREET-NAME-ROAD(15)
        Cobol.move("Houses", f99_STREET_NAME_ROAD.at(15, 20), CS);
        // MOVE 'Gate' to STREET-NAME-ROAD(16)
        Cobol.move("Gate", f99_STREET_NAME_ROAD.at(16, 20), CS);
        // MOVE 'Street' to STREET-NAME-ROAD(17)
        Cobol.move("Street", f99_STREET_NAME_ROAD.at(17, 20), CS);
        // MOVE 'Grove' to STREET-NAME-ROAD(18)
        Cobol.move("Grove", f99_STREET_NAME_ROAD.at(18, 20), CS);
        // MOVE 'March' to STREET-NAME-ROAD(19)
        Cobol.move("March", f99_STREET_NAME_ROAD.at(19, 20), CS);
        // MOVE 50 TO TOWN-COUNT
        f104_TOWN_COUNT = 50L;
        // MOVE 'Norwich' TO TOWN(01)
        Cobol.move("Norwich", f103_TOWN.at(1, 20), CS);
        // MOVE 'Acle ' TO TOWN(02)
        Cobol.move("Acle   ", f103_TOWN.at(2, 20), CS);
        // MOVE 'Aylsham' TO TOWN(03)
        Cobol.move("Aylsham", f103_TOWN.at(3, 20), CS);
        // MOVE 'Wymondham' TO TOWN(04)
        Cobol.move("Wymondham", f103_TOWN.at(4, 20), CS);
        // MOVE 'Attleborough' TO TOWN(05)
        Cobol.move("Attleborough", f103_TOWN.at(5, 20), CS);
        // MOVE 'Cromer ' TO TOWN(06)
        Cobol.move("Cromer ", f103_TOWN.at(6, 20), CS);
        // MOVE 'Cambridge' TO TOWN(07)
        Cobol.move("Cambridge", f103_TOWN.at(7, 20), CS);
        // MOVE 'Peterborough' TO TOWN(08)
        Cobol.move("Peterborough", f103_TOWN.at(8, 20), CS);
        // MOVE 'Weobley' TO TOWN(09)
        Cobol.move("Weobley", f103_TOWN.at(9, 20), CS);
        // MOVE 'Wembley' TO TOWN(10)
        Cobol.move("Wembley", f103_TOWN.at(10, 20), CS);
        // MOVE 'Hereford' TO TOWN(11)
        Cobol.move("Hereford", f103_TOWN.at(11, 20), CS);
        // MOVE 'Ross-on-Wye' TO TOWN(12)
        Cobol.move("Ross-on-Wye", f103_TOWN.at(12, 20), CS);
        // MOVE 'Hay-on-Wye' TO TOWN(13)
        Cobol.move("Hay-on-Wye", f103_TOWN.at(13, 20), CS);
        // MOVE 'Nottingham' TO TOWN(14)
        Cobol.move("Nottingham", f103_TOWN.at(14, 20), CS);
        // MOVE 'Northampton' TO TOWN(15)
        Cobol.move("Northampton", f103_TOWN.at(15, 20), CS);
        // MOVE 'Nuneaton' TO TOWN(16)
        Cobol.move("Nuneaton", f103_TOWN.at(16, 20), CS);
        // MOVE 'Oxford' TO TOWN(17)
        Cobol.move("Oxford", f103_TOWN.at(17, 20), CS);
        // MOVE 'Oswestry' TO TOWN(18)
        Cobol.move("Oswestry", f103_TOWN.at(18, 20), CS);
        // MOVE 'Ormskirk' TO TOWN(19)
        Cobol.move("Ormskirk", f103_TOWN.at(19, 20), CS);
        // MOVE 'Royston' TO TOWN(20)
        Cobol.move("Royston", f103_TOWN.at(20, 20), CS);
        // MOVE 'Chilcomb' TO TOWN(21)
        Cobol.move("Chilcomb", f103_TOWN.at(21, 20), CS);
        // MOVE 'Winchester' TO TOWN(22)
        Cobol.move("Winchester", f103_TOWN.at(22, 20), CS);
        // MOVE 'Wrexham' TO TOWN(23)
        Cobol.move("Wrexham", f103_TOWN.at(23, 20), CS);
        // MOVE 'Crewe ' TO TOWN(24)
        Cobol.move("Crewe  ", f103_TOWN.at(24, 20), CS);
        // MOVE 'Plymouth' TO TOWN(25)
        Cobol.move("Plymouth", f103_TOWN.at(25, 20), CS);
        // MOVE 'Portsmouth' TO TOWN(26)
        Cobol.move("Portsmouth", f103_TOWN.at(26, 20), CS);
        // MOVE 'Forfar ' TO TOWN(27)
        Cobol.move("Forfar ", f103_TOWN.at(27, 20), CS);
        // MOVE 'Fife ' TO TOWN(28)
        Cobol.move("Fife   ", f103_TOWN.at(28, 20), CS);
        // MOVE 'Aberdeen' TO TOWN(29)
        Cobol.move("Aberdeen", f103_TOWN.at(29, 20), CS);
        // MOVE 'Glasgow' TO TOWN(30)
        Cobol.move("Glasgow", f103_TOWN.at(30, 20), CS);
        // MOVE 'Birmingham' TO TOWN(31)
        Cobol.move("Birmingham", f103_TOWN.at(31, 20), CS);
        // MOVE 'Bolton' TO TOWN(32)
        Cobol.move("Bolton", f103_TOWN.at(32, 20), CS);
        // MOVE 'Whitby ' TO TOWN(33)
        Cobol.move("Whitby ", f103_TOWN.at(33, 20), CS);
        // MOVE 'Manchester' TO TOWN(34)
        Cobol.move("Manchester", f103_TOWN.at(34, 20), CS);
        // MOVE 'Chester ' TO TOWN(35)
        Cobol.move("Chester ", f103_TOWN.at(35, 20), CS);
        // MOVE 'Leicester' TO TOWN(36)
        Cobol.move("Leicester", f103_TOWN.at(36, 20), CS);
        // MOVE 'Lowestoft' TO TOWN(37)
        Cobol.move("Lowestoft", f103_TOWN.at(37, 20), CS);
        // MOVE 'Ipswich' TO TOWN(38)
        Cobol.move("Ipswich", f103_TOWN.at(38, 20), CS);
        // MOVE 'Colchester' TO TOWN(39)
        Cobol.move("Colchester", f103_TOWN.at(39, 20), CS);
        // MOVE 'Dover ' TO TOWN(40)
        Cobol.move("Dover  ", f103_TOWN.at(40, 20), CS);
        // MOVE 'Brighton' TO TOWN(41)
        Cobol.move("Brighton", f103_TOWN.at(41, 20), CS);
        // MOVE 'Salisbury' TO TOWN(42)
        Cobol.move("Salisbury", f103_TOWN.at(42, 20), CS);
        // MOVE 'Bristol' TO TOWN(43)
        Cobol.move("Bristol", f103_TOWN.at(43, 20), CS);
        // MOVE 'Bath ' TO TOWN(44)
        Cobol.move("Bath   ", f103_TOWN.at(44, 20), CS);
        // MOVE 'Gloucester' TO TOWN(45)
        Cobol.move("Gloucester", f103_TOWN.at(45, 20), CS);
        // MOVE 'Cheltenham' TO TOWN(46)
        Cobol.move("Cheltenham", f103_TOWN.at(46, 20), CS);
        // MOVE 'Durham ' TO TOWN(47)
        Cobol.move("Durham ", f103_TOWN.at(47, 20), CS);
        // MOVE 'Carlisle' TO TOWN(48)
        Cobol.move("Carlisle", f103_TOWN.at(48, 20), CS);
        // MOVE 'York ' TO TOWN(49)
        Cobol.move("York   ", f103_TOWN.at(49, 20), CS);
        // MOVE 'Exeter ' TO TOWN(50)
        Cobol.move("Exeter ", f103_TOWN.at(50, 20), CS);
        // MOVE 5 TO ACCOUNT-TYPES-COUNT
        f164_ACCOUNT_TYPES_COUNT = 5L;
        // MOVE 'ISA ' TO WS-ACCOUNT-TYPE(1)
        Cobol.move("ISA     ", f163_WS_ACCOUNT_TYPE.at(1, 8), CS);
        // MOVE 'SAVING ' TO WS-ACCOUNT-TYPE(2)
        Cobol.move("SAVING  ", f163_WS_ACCOUNT_TYPE.at(2, 8), CS);
        // MOVE 'CURRENT ' TO WS-ACCOUNT-TYPE(3)
        Cobol.move("CURRENT ", f163_WS_ACCOUNT_TYPE.at(3, 8), CS);
        // MOVE 'LOAN ' TO WS-ACCOUNT-TYPE(4)
        Cobol.move("LOAN    ", f163_WS_ACCOUNT_TYPE.at(4, 8), CS);
        // MOVE 'MORTGAGE' TO WS-ACCOUNT-TYPE(5)
        Cobol.move("MORTGAGE", f163_WS_ACCOUNT_TYPE.at(5, 8), CS);
        // MOVE 5 TO ACCOUNT-INT-RATES-COUNT
        f168_ACCOUNT_INT_RATES_COUNT = 5L;
        // MOVE 2.10 TO WS-ACCOUNT-INT-RATE(1)
        Cobol.move(D2_10, f167_WS_ACCOUNT_INT_RATE.at(1, 6), CS);
        // MOVE 1.75 TO WS-ACCOUNT-INT-RATE(2)
        Cobol.move(D1_75, f167_WS_ACCOUNT_INT_RATE.at(2, 6), CS);
        // MOVE 000000 TO WS-ACCOUNT-INT-RATE(3)
        Cobol.move(D0, f167_WS_ACCOUNT_INT_RATE.at(3, 6), CS);
        // MOVE 17.90 TO WS-ACCOUNT-INT-RATE(4)
        Cobol.move(D17_90, f167_WS_ACCOUNT_INT_RATE.at(4, 6), CS);
        // MOVE 5.25 TO WS-ACCOUNT-INT-RATE(5)
        Cobol.move(D5_25, f167_WS_ACCOUNT_INT_RATE.at(5, 6), CS);
        // MOVE 5 TO ACCOUNT-OVERDRAFT-COUNT
        f172_ACCOUNT_OVERDRAFT_COUNT = 5L;
        // MOVE 0 TO WS-ACCOUNT-OVERDRAFT-LIM(1)
        Cobol.move(D0, f171_WS_ACCOUNT_OVERDRAFT_LIM.at(1, 8), CS);
        // MOVE 0 TO WS-ACCOUNT-OVERDRAFT-LIM(2)
        Cobol.move(D0, f171_WS_ACCOUNT_OVERDRAFT_LIM.at(2, 8), CS);
        // MOVE 00000100 TO WS-ACCOUNT-OVERDRAFT-LIM(3)
        Cobol.move(D100, f171_WS_ACCOUNT_OVERDRAFT_LIM.at(3, 8), CS);
        // MOVE 0 TO WS-ACCOUNT-OVERDRAFT-LIM(4)
        Cobol.move(D0, f171_WS_ACCOUNT_OVERDRAFT_LIM.at(4, 8), CS);
        // MOVE 0 TO WS-ACCOUNT-OVERDRAFT-LIM(5)
        Cobol.move(D0, f171_WS_ACCOUNT_OVERDRAFT_LIM.at(5, 8), CS);
        return 17;
    }

    /** IA999. */
    private int p17() {
        // EXIT
        return 18;
    }

    /** DELETE-DB2-ROWS. */
    private int p18() {

        return 19;
    }

    /** DBR010. */
    private int p19() {
        // MOVE SORTCODE TO HV-ACCOUNT-SORT-CODE
        Cobol.move(f160_SORTCODE, f28_HV_ACCOUNT_SORT_CODE, CS);
        // MOVE 'Deleting from ACCOUNT table' to TIMESTAMP-FUNCTION
        f194_TIMESTAMP_FUNCTION = "Deleting from ACCOUNT table             ";
        // perform TIMESTAMP
        perform(27, 27);
        // EXEC SQL DELETE FROM ACCOUNT WHERE ACCOUNT_SORTCODE = :HV-ACCOUNT-SORT-CODE END-EXEC
        pack_f56_SQLCA();
        java.util.Map<String, Object> sqlParams43 = new java.util.HashMap<>();
        sqlParams43.put("hvAccountSortCode", DetSql.charIn(f28_HV_ACCOUNT_SORT_CODE, CS));
        DetSql.update(f56_SQLCA, "BANKDATA:1192", () -> accountRepository.deleteL1192Bankdata(sqlParams43), true, CS);
        unpack_f56_SQLCA();
        // MOVE 'Deleting from ACCOUNT table COMPLETE' to TIMESTAMP-FUNCTION
        f194_TIMESTAMP_FUNCTION = "Deleting from ACCOUNT table COMPLETE    ";
        // perform TIMESTAMP
        perform(27, 27);
        // IF SQLCODE NOT = +100 AND SQLCODE NOT = 0
        if ((!(f59_SQLCODE == 100L) && !(f59_SQLCODE == 0L))) {
            // MOVE SQLCODE TO DISP-SQLCD
            Cobol.move(BigDecimal.valueOf(f59_SQLCODE), f80_DISP_SQLCD, CS);
            // IF SQLCODE < 0
            if (f59_SQLCODE < 0L) {
                // MOVE '-' TO DISP-SIGN
                f79_DISP_SIGN = "-";
            } else {
                // MOVE '+' TO DISP-SIGN
                f79_DISP_SIGN = "+";
            }
            // EVALUATE TRUE
            if ((Cobol.num(f64_SQLERRD.at(3, 4), CS).compareTo(D13172878) == 0)) {
                // MOVE 'TIMEOUT (00C900E)' TO DISP-REASON-CODE
                f81_DISP_REASON_CODE = "TIMEOUT  (00C900E)";
            } else if ((Cobol.num(f64_SQLERRD.at(3, 4), CS).compareTo(D13172872) == 0)) {
                // MOVE 'DEADLOCK (00C9088)' TO DISP-REASON-CODE
                f81_DISP_REASON_CODE = "DEADLOCK (00C9088)";
            } else if (true) {
                // MOVE 'Unknown ReasonCode' TO DISP-REASON-CODE
                f81_DISP_REASON_CODE = "Unknown ReasonCode";
            }
            // DISPLAY 'Error deleting rows from ACCOUNT table. For' ' SORTCODE=' HV-ACCOUNT-SORT-CODE ' SQLCODE=' DISP-LOT ' SQLREASON=' DISP-REASON-CODE ' ( ' SQLE
            pack_f78_DISP_LOT();
            Sysout.display("Error deleting rows from ACCOUNT table. For", " SORTCODE=", Cobol.displayText(f28_HV_ACCOUNT_SORT_CODE, CS), " SQLCODE=", Cobol.displayText(f78_DISP_LOT, CS), " SQLREASON=", f81_DISP_REASON_CODE, " ( ", Cobol.displayText(f64_SQLERRD.at(3, 4), CS), ")", ",SQLSTATE=", f77_SQLSTATE, ",SQLERRMC=", Cobol.displayText(f62_SQLERRMC.ref(1, Integer.valueOf(BigDecimal.valueOf(f61_SQLERRML).intValue())), CS), ",sqlerrd(1)=", Cobol.displayText(f64_SQLERRD.at(1, 4), CS), ",sqlerrd(2)=", Cobol.displayText(f64_SQLERRD.at(2, 4), CS), ",sqlerrd(3)=", Cobol.displayText(f64_SQLERRD.at(3, 4), CS), ",sqlerrd(4)=", Cobol.displayText(f64_SQLERRD.at(4, 4), CS), ",sqlerrd(5)=", Cobol.displayText(f64_SQLERRD.at(5, 4), CS), ",sqlerrd(6)=", Cobol.displayText(f64_SQLERRD.at(6, 4), CS));
            unpack_f78_DISP_LOT();
            // MOVE 12 TO RETURN-CODE
            Cobol.move(D12, f259_GG_RETURN_CODE, CS);
            // PERFORM PROGRAM-DONE
            perform(3, 5);
        }
        // MOVE SPACES TO HV-CONTROL-NAME
        Cobol.moveFigurative(Figurative.SPACES, f245_HV_CONTROL_NAME, CS);
        // STRING SORTCODE DELIMITED BY SIZE '-' DELIMITED BY SIZE 'ACCOUNT-LAST' DELIMITED BY SIZE INTO HV-CONTROL-NAME
        Cobol.string(f245_HV_CONTROL_NAME, null, CS, Cobol.StringPart.size(f160_SORTCODE), Cobol.StringPart.size("-", CS), Cobol.StringPart.size("ACCOUNT-LAST", CS));
        // MOVE 'Deleting from CONTROL table' to TIMESTAMP-FUNCTION
        f194_TIMESTAMP_FUNCTION = "Deleting from CONTROL table             ";
        // PERFORM TIMESTAMP
        perform(27, 27);
        // EXEC SQL DELETE FROM CONTROL WHERE CONTROL_NAME = :HV-CONTROL-NAME END-EXEC
        pack_f56_SQLCA();
        java.util.Map<String, Object> sqlParams44 = new java.util.HashMap<>();
        sqlParams44.put("hvControlName", DetSql.charIn(f245_HV_CONTROL_NAME, CS));
        DetSql.update(f56_SQLCA, "BANKDATA:1256", () -> controlRepository.deleteL1256Bankdata(sqlParams44), true, CS);
        unpack_f56_SQLCA();
        // MOVE 'Deleting from CONTROL table COMPLETE' to TIMESTAMP-FUNCTION
        f194_TIMESTAMP_FUNCTION = "Deleting from CONTROL table COMPLETE    ";
        // PERFORM TIMESTAMP
        perform(27, 27);
        // IF SQLCODE NOT = +100 AND SQLCODE NOT = 0
        if ((!(f59_SQLCODE == 100L) && !(f59_SQLCODE == 0L))) {
            // MOVE SQLCODE TO DISP-SQLCD
            Cobol.move(BigDecimal.valueOf(f59_SQLCODE), f80_DISP_SQLCD, CS);
            // IF SQLCODE < 0
            if (f59_SQLCODE < 0L) {
                // MOVE '-' TO DISP-SIGN
                f79_DISP_SIGN = "-";
            } else {
                // MOVE '+' TO DISP-SIGN
                f79_DISP_SIGN = "+";
            }
            // EVALUATE TRUE
            if ((Cobol.num(f64_SQLERRD.at(3, 4), CS).compareTo(D13172878) == 0)) {
                // MOVE 'TIMEOUT (00C900E)' TO DISP-REASON-CODE
                f81_DISP_REASON_CODE = "TIMEOUT  (00C900E)";
            } else if ((Cobol.num(f64_SQLERRD.at(3, 4), CS).compareTo(D13172872) == 0)) {
                // MOVE 'DEADLOCK (00C9088)' TO DISP-REASON-CODE
                f81_DISP_REASON_CODE = "DEADLOCK (00C9088)";
            } else if (true) {
                // MOVE 'Unknown ReasonCode' TO DISP-REASON-CODE
                f81_DISP_REASON_CODE = "Unknown ReasonCode";
            }
            // DISPLAY 'Error deleting rows from CONTROL table. For' ' CONTROL_NAME=' HV-CONTROL-NAME ' SQLCODE=' DISP-LOT ' SQLREASON=' DISP-REASON-CODE ' ( ' SQLER
            pack_f78_DISP_LOT();
            Sysout.display("Error deleting rows from CONTROL table. For", " CONTROL_NAME=", Cobol.displayText(f245_HV_CONTROL_NAME, CS), " SQLCODE=", Cobol.displayText(f78_DISP_LOT, CS), " SQLREASON=", f81_DISP_REASON_CODE, " ( ", Cobol.displayText(f64_SQLERRD.at(3, 4), CS), ")", ",SQLSTATE=", f77_SQLSTATE, ",SQLERRMC=", Cobol.displayText(f62_SQLERRMC.ref(1, Integer.valueOf(BigDecimal.valueOf(f61_SQLERRML).intValue())), CS), ",sqlerrd(1)=", Cobol.displayText(f64_SQLERRD.at(1, 4), CS), ",sqlerrd(2)=", Cobol.displayText(f64_SQLERRD.at(2, 4), CS), ",sqlerrd(3)=", Cobol.displayText(f64_SQLERRD.at(3, 4), CS), ",sqlerrd(4)=", Cobol.displayText(f64_SQLERRD.at(4, 4), CS), ",sqlerrd(5)=", Cobol.displayText(f64_SQLERRD.at(5, 4), CS), ",sqlerrd(6)=", Cobol.displayText(f64_SQLERRD.at(6, 4), CS));
            unpack_f78_DISP_LOT();
            // MOVE 12 TO RETURN-CODE
            Cobol.move(D12, f259_GG_RETURN_CODE, CS);
            // PERFORM PROGRAM-DONE
            perform(3, 5);
        }
        // MOVE SPACES TO HV-CONTROL-NAME
        Cobol.moveFigurative(Figurative.SPACES, f245_HV_CONTROL_NAME, CS);
        // STRING SORTCODE DELIMITED BY SIZE '-' DELIMITED BY SIZE 'ACCOUNT-COUNT' DELIMITED BY SIZE INTO HV-CONTROL-NAME
        Cobol.string(f245_HV_CONTROL_NAME, null, CS, Cobol.StringPart.size(f160_SORTCODE), Cobol.StringPart.size("-", CS), Cobol.StringPart.size("ACCOUNT-COUNT", CS));
        // MOVE 'Deleting from CONTROL table' to TIMESTAMP-FUNCTION
        f194_TIMESTAMP_FUNCTION = "Deleting from CONTROL table             ";
        // PERFORM TIMESTAMP
        perform(27, 27);
        // EXEC SQL DELETE FROM CONTROL WHERE CONTROL_NAME = :HV-CONTROL-NAME END-EXEC
        pack_f56_SQLCA();
        java.util.Map<String, Object> sqlParams45 = new java.util.HashMap<>();
        sqlParams45.put("hvControlName", DetSql.charIn(f245_HV_CONTROL_NAME, CS));
        DetSql.update(f56_SQLCA, "BANKDATA:1322", () -> controlRepository.deleteL1322Bankdata(sqlParams45), true, CS);
        unpack_f56_SQLCA();
        // MOVE 'Deleting from CONTROL table COMPLETE' to TIMESTAMP-FUNCTION
        f194_TIMESTAMP_FUNCTION = "Deleting from CONTROL table COMPLETE    ";
        // PERFORM TIMESTAMP
        perform(27, 27);
        // IF SQLCODE NOT = +100 AND SQLCODE NOT = 0
        if ((!(f59_SQLCODE == 100L) && !(f59_SQLCODE == 0L))) {
            // MOVE SQLCODE TO DISP-SQLCD
            Cobol.move(BigDecimal.valueOf(f59_SQLCODE), f80_DISP_SQLCD, CS);
            // IF SQLCODE < 0
            if (f59_SQLCODE < 0L) {
                // MOVE '-' TO DISP-SIGN
                f79_DISP_SIGN = "-";
            } else {
                // MOVE '+' TO DISP-SIGN
                f79_DISP_SIGN = "+";
            }
            // EVALUATE TRUE
            if ((Cobol.num(f64_SQLERRD.at(3, 4), CS).compareTo(D13172878) == 0)) {
                // MOVE 'TIMEOUT (00C900E)' TO DISP-REASON-CODE
                f81_DISP_REASON_CODE = "TIMEOUT  (00C900E)";
            } else if ((Cobol.num(f64_SQLERRD.at(3, 4), CS).compareTo(D13172872) == 0)) {
                // MOVE 'DEADLOCK (00C9088)' TO DISP-REASON-CODE
                f81_DISP_REASON_CODE = "DEADLOCK (00C9088)";
            } else if (true) {
                // MOVE 'Unknown ReasonCode' TO DISP-REASON-CODE
                f81_DISP_REASON_CODE = "Unknown ReasonCode";
            }
            // DISPLAY 'Error deleting rows from CONTROL table. For' ' CONTROL_NAME=' HV-CONTROL-NAME ' SQLCODE=' DISP-LOT ' SQLREASON=' DISP-REASON-CODE ' ( ' SQLER
            pack_f78_DISP_LOT();
            Sysout.display("Error deleting rows from CONTROL table. For", " CONTROL_NAME=", Cobol.displayText(f245_HV_CONTROL_NAME, CS), " SQLCODE=", Cobol.displayText(f78_DISP_LOT, CS), " SQLREASON=", f81_DISP_REASON_CODE, " ( ", Cobol.displayText(f64_SQLERRD.at(3, 4), CS), ")", ",SQLSTATE=", f77_SQLSTATE, ",SQLERRMC=", Cobol.displayText(f62_SQLERRMC.ref(1, Integer.valueOf(BigDecimal.valueOf(f61_SQLERRML).intValue())), CS), ",sqlerrd(1)=", Cobol.displayText(f64_SQLERRD.at(1, 4), CS), ",sqlerrd(2)=", Cobol.displayText(f64_SQLERRD.at(2, 4), CS), ",sqlerrd(3)=", Cobol.displayText(f64_SQLERRD.at(3, 4), CS), ",sqlerrd(4)=", Cobol.displayText(f64_SQLERRD.at(4, 4), CS), ",sqlerrd(5)=", Cobol.displayText(f64_SQLERRD.at(5, 4), CS), ",sqlerrd(6)=", Cobol.displayText(f64_SQLERRD.at(6, 4), CS));
            unpack_f78_DISP_LOT();
            // MOVE 12 TO RETURN-CODE
            Cobol.move(D12, f259_GG_RETURN_CODE, CS);
            // PERFORM PROGRAM-DONE
            perform(3, 5);
        }
        // EXEC SQL COMMIT WORK END-EXEC
        pack_f56_SQLCA();
        DetSql.commit(f56_SQLCA, "BANKDATA:1375", CS);
        unpack_f56_SQLCA();
        return 20;
    }

    /** DBR999. */
    private int p20() {
        // EXIT
        return 21;
    }

    /** GET-TODAYS-DATE. */
    private int p21() {

        return 22;
    }

    /** GTD010. */
    private int p22() {
        // MOVE FUNCTION CURRENT-DATE TO WS-CURRENT-DATE-DATA
        Cobol.move(clock.currentDate(), f195_WS_CURRENT_DATE_DATA, CS);
        // MOVE WS-CURRENT-DATE-DATA (1:8) TO WS-CURRENT-DATE-9
        Cobol.move(f195_WS_CURRENT_DATE_DATA.ref(1, Integer.valueOf(8)), f206_WS_CURRENT_DATE_9, CS);
        // COMPUTE WS-TODAY-INT = FUNCTION INTEGER-OF-DATE (WS-CURRENT-DATE-9)
        BigDecimal v46 = Funcs.integerOfDate(Cobol.num(f206_WS_CURRENT_DATE_9, CS));
        f207_WS_TODAY_INT = Cobol.zoned(v46, 8, 0, false, false, CS);
        return 23;
    }

    /** GTD999. */
    private int p23() {
        // EXIT
        return 24;
    }

    /** CALC-DAY-OF-WEEK. */
    private int p24() {

        return 25;
    }

    /** CDW010. */
    private int p25() {
        // STRING 'MONDAY TUESDAY WEDNESDAYTHURSDAY FRIDAY ' DELIMITED BY SIZE 'SATURDAY SUNDAY ' DELIMITED BY SIZE INTO WS-WEEKDAYS
        Cobol.string(f248_WS_WEEKDAYS, null, CS, Cobol.StringPart.size("MONDAY   TUESDAY  WEDNESDAYTHURSDAY FRIDAY   ", CS), Cobol.StringPart.size("SATURDAY SUNDAY   ", CS));
        // DIVIDE WS-CURRENT-DATE-9 BY 7 GIVING WS-DT REMAINDER WS-DT-REM
        BigDecimal v47 = Cobol.divide(Cobol.num(f206_WS_CURRENT_DATE_9, CS), D7);
        if (!Cobol.isNan(v47)) f251_WS_DT = Cobol.zoned(v47, 8, 0, false, false, CS);
        Cobol.store(f252_WS_DT_REM, Cobol.remainder(Cobol.num(f206_WS_CURRENT_DATE_9, CS), v47, D7, 0), false, CS);
        // IF WS-DT-REM = 0
        if (Cobol.num(f252_WS_DT_REM, CS).compareTo(D0) == 0) {
            // MOVE 7 TO WS-DT-REM
            Cobol.move(D7, f252_WS_DT_REM, CS);
        }
        // MOVE WS-WEEKDAY(WS-DT-REM) TO WS-DAY-TODAY
        f254_WS_DAY_TODAY = Cobol.moveText(f250_WS_WEEKDAY.at(Cobol.num(f252_WS_DT_REM, CS).intValue(), 9), 9, CS);
        return 26;
    }

    /** CDW999. */
    private int p26() {
        // EXIT
        return 27;
    }

    /** TIMESTAMP. */
    private int p27() {
        // CALL 'CEEGMT' USING BY REFERENCE gmt-lilian BY REFERENCE gmt-seconds BY REFERENCE fc
        com.gitgalaxy.modernized.cobolrt.le.Ceegmt.call(clock.currentDate(), f186_GMT_LILIAN, f187_GMT_SECONDS, f189_FC, CS);
        // MOVE gmt-seconds TO period-next-f
        Cobol.move(f187_GMT_SECONDS, f185_PERIOD_NEXT_F, CS);
        // COMPUTE period-next = period-next-f
        BigDecimal v48 = Hfp.of(Cobol.num(f185_PERIOD_NEXT_F, CS));
        Cobol.store(f184_PERIOD_NEXT, v48, false, CS);
        // MOVE 14 TO datm-length
        f192_DATM_LENGTH = 14L;
        // MOVE 'YYYYMMDDHHMISS' TO datm-format
        f193_DATM_FORMAT = "YYYYMMDDHHMISS";
        // CALL 'CEEDATM' USING BY REFERENCE period-next BY REFERENCE datm-picture BY REFERENCE datm-conv BY REFERENCE fc
        pack_f191_DATM_PICTURE();
        com.gitgalaxy.modernized.cobolrt.le.Ceedatm.call(f184_PERIOD_NEXT, f191_DATM_PICTURE, f190_DATM_CONV, f189_FC, CS);
        unpack_f191_DATM_PICTURE();
        // EXIT
        return 28;
    }

}
