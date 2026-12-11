// gitgalaxy-det-port: COBOL COPAUS2C (COPAUS2C.cbl), translated by rule, statement for statement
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
import com.gitgalaxy.modernized.cobolrt.sql.DetSql;
import com.gitgalaxy.modernized.repository.db2.AuthfrdsRepository;
import java.math.BigDecimal;
import java.nio.charset.Charset;
import java.util.Base64;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * COPAUS2C: a deterministic port (gitgalaxy/tools/cobol_to_java/det). Storage is the program's own bytes;
 * each statement is the runtime's (cobolrt) rule for it; untranslated statements throw Hole.
 * Statements: 56, translated 56, holes 0.
 */
@Service
public class Copaus2cService extends DetProgram implements Copaus2cServicePort {

    private static final Charset CS = Cobol.recordCharset(CobolRecords.charset());
    public static final String COBOLRT_VERSION = "0.1.0";
    public static final CobolProfile PROFILE = new CobolProfile(CobolProfile.TruncMode.STD, CobolProfile.NumprocMode.NOPFD, CobolProfile.ArithMode.COMPAT, false, false, false, "IBM037", CobolProfile.ZonedataMode.PFD);
    private static final BigDecimal D999999999 = new BigDecimal("999999999");

    private static final byte[] IMAGE_s_WS_VARIABLES = Base64.getDecoder().decode(String.join("",
            "Q09QQVVTMkMAADAwMDAwMDAwMCAgLSAgLSAgICAgLiAgLiAgICAgMDAwTiAgICAgICAgICAgICAgICAgAAAAAAAAAAwgICAgICAgIA=="));
    private static final byte[] IMAGE_s_SQLCA = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAAAAAAAAAAAAAAICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAICAgICAgICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_DCLAUTHFRDS = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAAAAAAAAAMAAAAAAAADCAgICAgICAAACAgICAgICAgICAgICAgIAAAICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgIAAAAAAADAAAAAAM"));
    private static final byte[] IMAGE_s_DFHCOMMAREA = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDAwMDAwMDAwMDAwMDAAAAwAAAAADCAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgIDAwMDAwMAAAAAAAAAwAAAAAAAAMICAgICAgIDAwICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA",
            "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA",
            "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA",
            "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA",
            "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA",
            "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA",
            "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA",
            "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA",
            "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA",
            "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA",
            "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA",
            "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA",
            "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA",
            "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA=="));
    private static final byte[] IMAGE_s_DFHEIBLK = Base64.getDecoder().decode(String.join("",
            "AAAADAAAAAwgICAgAAAADCAgICAAAAAAAAAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgIAAAAAAAAAAAIA=="));
    private static final byte[] IMAGE_s_GG_RETURN_CODE = Base64.getDecoder().decode(String.join("",
            "AAA="));
    private final Storage s_WS_VARIABLES = new Storage(IMAGE_s_WS_VARIABLES.length);
    private final Storage s_SQLCA = new Storage(IMAGE_s_SQLCA.length);
    private final Storage s_DCLAUTHFRDS = new Storage(IMAGE_s_DCLAUTHFRDS.length);
    private final Storage s_DFHCOMMAREA = new Storage(IMAGE_s_DFHCOMMAREA.length);
    private final Storage s_DFHEIBLK = new Storage(IMAGE_s_DFHEIBLK.length);
    private final Storage s_GG_RETURN_CODE = new Storage(IMAGE_s_GG_RETURN_CODE.length);

    private final Field wsVariables = Field.group(s_WS_VARIABLES, 0, 76);
    private final Field wsAuthTime = Field.zoned(s_WS_VARIABLES, 10, 9, 0, false, false, false);
    private final Field wsAuthTimeAn = Field.alphanumeric(s_WS_VARIABLES, 10, 9, false);
    private final Field wsAuthTs = Field.group(s_WS_VARIABLES, 19, 23);
    private final Field filler8 = Field.alphanumeric(s_WS_VARIABLES, 21, 1, false);
    private final Field filler10 = Field.alphanumeric(s_WS_VARIABLES, 24, 1, false);
    private final Field filler12 = Field.alphanumeric(s_WS_VARIABLES, 27, 1, false);
    private final Field filler14 = Field.alphanumeric(s_WS_VARIABLES, 30, 1, false);
    private final Field filler16 = Field.alphanumeric(s_WS_VARIABLES, 33, 1, false);
    private final Field filler19 = Field.alphanumeric(s_WS_VARIABLES, 39, 3, false);
    private final Field wsSqlcode = Field.numericEdited(s_WS_VARIABLES, 43, 7, "+999999", false);
    private final Field wsSqlstate = Field.numericEdited(s_WS_VARIABLES, 50, 10, "+999999999", false);
    private final Field wsAbsTime = Field.packed(s_WS_VARIABLES, 60, 15, 0, true);
    private final Field wsCurDate = Field.alphanumeric(s_WS_VARIABLES, 68, 8, false);
    private final Field sqlca = Field.group(s_SQLCA, 0, 136);
    private final Field sqlerrm = Field.group(s_SQLCA, 16, 72);
    private final Field sqlerrd = Field.binary(s_SQLCA, 96, 9, 0, true, true);
    private final Field sqlwarn = Field.group(s_SQLCA, 120, 11);
    private final Field dclauthfrds = Field.group(s_DCLAUTHFRDS, 0, 204);
    private final Field cardNum = Field.alphanumeric(s_DCLAUTHFRDS, 0, 16, false);
    private final Field authTs = Field.alphanumeric(s_DCLAUTHFRDS, 16, 26, false);
    private final Field authType = Field.alphanumeric(s_DCLAUTHFRDS, 42, 4, false);
    private final Field cardExpiryDate = Field.alphanumeric(s_DCLAUTHFRDS, 46, 4, false);
    private final Field messageType = Field.alphanumeric(s_DCLAUTHFRDS, 50, 6, false);
    private final Field messageSource = Field.alphanumeric(s_DCLAUTHFRDS, 56, 6, false);
    private final Field authIdCode = Field.alphanumeric(s_DCLAUTHFRDS, 62, 6, false);
    private final Field authRespCode = Field.alphanumeric(s_DCLAUTHFRDS, 68, 2, false);
    private final Field authRespReason = Field.alphanumeric(s_DCLAUTHFRDS, 70, 4, false);
    private final Field processingCode = Field.alphanumeric(s_DCLAUTHFRDS, 74, 6, false);
    private final Field transactionAmt = Field.packed(s_DCLAUTHFRDS, 80, 12, 2, true);
    private final Field approvedAmt = Field.packed(s_DCLAUTHFRDS, 87, 12, 2, true);
    private final Field merchantCatagoryCode = Field.alphanumeric(s_DCLAUTHFRDS, 94, 4, false);
    private final Field acqrCountryCode = Field.alphanumeric(s_DCLAUTHFRDS, 98, 3, false);
    private final Field posEntryMode = Field.binary(s_DCLAUTHFRDS, 101, 4, 0, true, false);
    private final Field merchantId = Field.alphanumeric(s_DCLAUTHFRDS, 103, 15, false);
    private final Field merchantName = Field.group(s_DCLAUTHFRDS, 118, 24);
    private final Field merchantNameLen = Field.binary(s_DCLAUTHFRDS, 118, 4, 0, true, false);
    private final Field merchantNameText = Field.alphanumeric(s_DCLAUTHFRDS, 120, 22, false);
    private final Field merchantCity = Field.alphanumeric(s_DCLAUTHFRDS, 142, 13, false);
    private final Field merchantState = Field.alphanumeric(s_DCLAUTHFRDS, 155, 2, false);
    private final Field merchantZip = Field.alphanumeric(s_DCLAUTHFRDS, 157, 9, false);
    private final Field transactionId = Field.alphanumeric(s_DCLAUTHFRDS, 166, 15, false);
    private final Field matchStatus = Field.alphanumeric(s_DCLAUTHFRDS, 181, 1, false);
    private final Field authFraud = Field.alphanumeric(s_DCLAUTHFRDS, 182, 1, false);
    private final Field acctId = Field.packed(s_DCLAUTHFRDS, 193, 11, 0, true);
    private final Field custId = Field.packed(s_DCLAUTHFRDS, 199, 9, 0, true);
    private final Field dfhcommarea = Field.group(s_DFHCOMMAREA, 0, 272);
    private final Field wsAcctId = Field.zoned(s_DFHCOMMAREA, 0, 11, 0, false, false, false);
    private final Field wsCustId = Field.zoned(s_DFHCOMMAREA, 11, 9, 0, false, false, false);
    private final Field wsFraudAuthRecord = Field.group(s_DFHCOMMAREA, 20, 200);
    private final Field paAuthorizationKey = Field.group(s_DFHCOMMAREA, 20, 8);
    private final Field paAuthDate9c = Field.packed(s_DFHCOMMAREA, 20, 5, 0, true);
    private final Field paAuthTime9c = Field.packed(s_DFHCOMMAREA, 23, 9, 0, true);
    private final Field paAuthOrigDate = Field.alphanumeric(s_DFHCOMMAREA, 28, 6, false);
    private final Field paAuthOrigTime = Field.alphanumeric(s_DFHCOMMAREA, 34, 6, false);
    private final Field paCardNum = Field.alphanumeric(s_DFHCOMMAREA, 40, 16, false);
    private final Field paAuthType = Field.alphanumeric(s_DFHCOMMAREA, 56, 4, false);
    private final Field paCardExpiryDate = Field.alphanumeric(s_DFHCOMMAREA, 60, 4, false);
    private final Field paMessageType = Field.alphanumeric(s_DFHCOMMAREA, 64, 6, false);
    private final Field paMessageSource = Field.alphanumeric(s_DFHCOMMAREA, 70, 6, false);
    private final Field paAuthIdCode = Field.alphanumeric(s_DFHCOMMAREA, 76, 6, false);
    private final Field paAuthRespCode = Field.alphanumeric(s_DFHCOMMAREA, 82, 2, false);
    private final Field paAuthRespReason = Field.alphanumeric(s_DFHCOMMAREA, 84, 4, false);
    private final Field paProcessingCode = Field.zoned(s_DFHCOMMAREA, 88, 6, 0, false, false, false);
    private final Field paTransactionAmt = Field.packed(s_DFHCOMMAREA, 94, 12, 2, true);
    private final Field paApprovedAmt = Field.packed(s_DFHCOMMAREA, 101, 12, 2, true);
    private final Field paMerchantCatagoryCode = Field.alphanumeric(s_DFHCOMMAREA, 108, 4, false);
    private final Field paAcqrCountryCode = Field.alphanumeric(s_DFHCOMMAREA, 112, 3, false);
    private final Field paPosEntryMode = Field.zoned(s_DFHCOMMAREA, 115, 2, 0, false, false, false);
    private final Field paMerchantId = Field.alphanumeric(s_DFHCOMMAREA, 117, 15, false);
    private final Field paMerchantName = Field.alphanumeric(s_DFHCOMMAREA, 132, 22, false);
    private final Field paMerchantCity = Field.alphanumeric(s_DFHCOMMAREA, 154, 13, false);
    private final Field paMerchantState = Field.alphanumeric(s_DFHCOMMAREA, 167, 2, false);
    private final Field paMerchantZip = Field.alphanumeric(s_DFHCOMMAREA, 169, 9, false);
    private final Field paTransactionId = Field.alphanumeric(s_DFHCOMMAREA, 178, 15, false);
    private final Field paMatchStatus = Field.alphanumeric(s_DFHCOMMAREA, 193, 1, false);
    private final Field paAuthFraud = Field.alphanumeric(s_DFHCOMMAREA, 194, 1, false);
    private final Field paFraudRptDate = Field.alphanumeric(s_DFHCOMMAREA, 195, 8, false);
    private final Field filler108 = Field.alphanumeric(s_DFHCOMMAREA, 203, 17, false);
    private final Field wsFraudStatusRecord = Field.group(s_DFHCOMMAREA, 220, 52);
    private final Field wsFrdAction = Field.alphanumeric(s_DFHCOMMAREA, 220, 1, false);
    private final Field wsFrdUpdateStatus = Field.alphanumeric(s_DFHCOMMAREA, 221, 1, false);
    private final Field wsFrdActMsg = Field.alphanumeric(s_DFHCOMMAREA, 222, 50, false);
    private final Field dfheiblk = Field.group(s_DFHEIBLK, 0, 85);
    private final Field eibtime = Field.packed(s_DFHEIBLK, 0, 7, 0, true);
    private final Field eibdate = Field.packed(s_DFHEIBLK, 4, 7, 0, true);
    private final Field eibtrnid = Field.alphanumeric(s_DFHEIBLK, 8, 4, false);
    private final Field eibtaskn = Field.packed(s_DFHEIBLK, 12, 7, 0, true);
    private final Field eibtrmid = Field.alphanumeric(s_DFHEIBLK, 16, 4, false);
    private final Field dfheigdi = Field.binary(s_DFHEIBLK, 20, 4, 0, true, false);
    private final Field eibcposn = Field.binary(s_DFHEIBLK, 22, 4, 0, true, false);
    private final Field eibcalen = Field.binary(s_DFHEIBLK, 24, 4, 0, true, false);
    private final Field eibaid = Field.alphanumeric(s_DFHEIBLK, 26, 1, false);
    private final Field eibfn = Field.alphanumeric(s_DFHEIBLK, 27, 2, false);
    private final Field eibrcode = Field.alphanumeric(s_DFHEIBLK, 29, 6, false);
    private final Field eibds = Field.alphanumeric(s_DFHEIBLK, 35, 8, false);
    private final Field eibreqid = Field.alphanumeric(s_DFHEIBLK, 43, 8, false);
    private final Field eibrsrce = Field.alphanumeric(s_DFHEIBLK, 51, 8, false);
    private final Field eibsync = Field.alphanumeric(s_DFHEIBLK, 59, 1, false);
    private final Field eibfree = Field.alphanumeric(s_DFHEIBLK, 60, 1, false);
    private final Field eibrecv = Field.alphanumeric(s_DFHEIBLK, 61, 1, false);
    private final Field eibsend = Field.alphanumeric(s_DFHEIBLK, 62, 1, false);
    private final Field eibatt = Field.alphanumeric(s_DFHEIBLK, 63, 1, false);
    private final Field eibeoc = Field.alphanumeric(s_DFHEIBLK, 64, 1, false);
    private final Field eibfmh = Field.alphanumeric(s_DFHEIBLK, 65, 1, false);
    private final Field eibcompl = Field.alphanumeric(s_DFHEIBLK, 66, 1, false);
    private final Field eibsig = Field.alphanumeric(s_DFHEIBLK, 67, 1, false);
    private final Field eibconf = Field.alphanumeric(s_DFHEIBLK, 68, 1, false);
    private final Field eiberr = Field.alphanumeric(s_DFHEIBLK, 69, 1, false);
    private final Field eiberrcd = Field.alphanumeric(s_DFHEIBLK, 70, 4, false);
    private final Field eibsynrb = Field.alphanumeric(s_DFHEIBLK, 74, 1, false);
    private final Field eibnodat = Field.alphanumeric(s_DFHEIBLK, 75, 1, false);
    private final Field eibresp = Field.binary(s_DFHEIBLK, 76, 8, 0, true, false);
    private final Field eibresp2 = Field.binary(s_DFHEIBLK, 80, 8, 0, true, false);
    private final Field eibrldbk = Field.alphanumeric(s_DFHEIBLK, 84, 1, false);
    private final Field ggReturnCode = Field.binary(s_GG_RETURN_CODE, 0, 4, 0, true, false);
    private String wsPgmname;  // WS-PGMNAME PIC X(08)
    private long wsLength;  // WS-LENGTH PIC S9(4) BINARY
    private String wsAuthYy;  // WS-AUTH-YY PIC X(02)
    private String wsAuthMm;  // WS-AUTH-MM PIC X(02)
    private String wsAuthDd;  // WS-AUTH-DD PIC X(02)
    private String wsAuthHh;  // WS-AUTH-HH PIC X(02)
    private String wsAuthMi;  // WS-AUTH-MI PIC X(02)
    private String wsAuthSs;  // WS-AUTH-SS PIC X(02)
    private String wsAuthSss;  // WS-AUTH-SSS PIC X(03)
    private String wsErrFlg;  // WS-ERR-FLG PIC X(01)
    private String sqlcaid;  // SQLCAID PIC X(8)
    private long sqlcabc;  // SQLCABC PIC S9(9) COMP-5
    private long sqlcode;  // SQLCODE PIC S9(9) COMP-5
    private long sqlerrml;  // SQLERRML PIC S9(4) COMP-5
    private String sqlerrmc;  // SQLERRMC PIC X(70)
    private String sqlerrp;  // SQLERRP PIC X(8)
    private String sqlwarn0;  // SQLWARN0 PIC X
    private String sqlwarn1;  // SQLWARN1 PIC X
    private String sqlwarn2;  // SQLWARN2 PIC X
    private String sqlwarn3;  // SQLWARN3 PIC X
    private String sqlwarn4;  // SQLWARN4 PIC X
    private String sqlwarn5;  // SQLWARN5 PIC X
    private String sqlwarn6;  // SQLWARN6 PIC X
    private String sqlwarn7;  // SQLWARN7 PIC X
    private String sqlwarn8;  // SQLWARN8 PIC X
    private String sqlwarn9;  // SQLWARN9 PIC X
    private String sqlwarna;  // SQLWARNA PIC X
    private String sqlstate;  // SQLSTATE PIC X(5)
    private String fraudRptDate;  // FRAUD-RPT-DATE PIC X(10)
    /** WS-AUTH-TS's bytes, its typed fields written into them first. */
    private Field pack_wsAuthTs() {
        Cobol.putText(Field.alphanumeric(s_WS_VARIABLES, 19, 2, false), wsAuthYy, CS);
        Cobol.putText(Field.alphanumeric(s_WS_VARIABLES, 22, 2, false), wsAuthMm, CS);
        Cobol.putText(Field.alphanumeric(s_WS_VARIABLES, 25, 2, false), wsAuthDd, CS);
        Cobol.putText(Field.alphanumeric(s_WS_VARIABLES, 28, 2, false), wsAuthHh, CS);
        Cobol.putText(Field.alphanumeric(s_WS_VARIABLES, 31, 2, false), wsAuthMi, CS);
        Cobol.putText(Field.alphanumeric(s_WS_VARIABLES, 34, 2, false), wsAuthSs, CS);
        Cobol.putText(Field.alphanumeric(s_WS_VARIABLES, 36, 3, false), wsAuthSss, CS);
        return wsAuthTs;
    }

    /** WS-AUTH-TS's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_wsAuthTs() {
        wsAuthYy = Cobol.text(Field.alphanumeric(s_WS_VARIABLES, 19, 2, false), CS);
        wsAuthMm = Cobol.text(Field.alphanumeric(s_WS_VARIABLES, 22, 2, false), CS);
        wsAuthDd = Cobol.text(Field.alphanumeric(s_WS_VARIABLES, 25, 2, false), CS);
        wsAuthHh = Cobol.text(Field.alphanumeric(s_WS_VARIABLES, 28, 2, false), CS);
        wsAuthMi = Cobol.text(Field.alphanumeric(s_WS_VARIABLES, 31, 2, false), CS);
        wsAuthSs = Cobol.text(Field.alphanumeric(s_WS_VARIABLES, 34, 2, false), CS);
        wsAuthSss = Cobol.text(Field.alphanumeric(s_WS_VARIABLES, 36, 3, false), CS);
    }

    /** SQLCA's bytes, its typed fields written into them first. */
    private Field pack_sqlca() {
        Cobol.putText(Field.alphanumeric(s_SQLCA, 0, 8, false), sqlcaid, CS);
        Cobol.putBinary(Field.binary(s_SQLCA, 8, 9, 0, true, true), sqlcabc);
        Cobol.putBinary(Field.binary(s_SQLCA, 12, 9, 0, true, true), sqlcode);
        Cobol.putBinary(Field.binary(s_SQLCA, 16, 4, 0, true, true), sqlerrml);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 18, 70, false), sqlerrmc, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 88, 8, false), sqlerrp, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 120, 1, false), sqlwarn0, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 121, 1, false), sqlwarn1, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 122, 1, false), sqlwarn2, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 123, 1, false), sqlwarn3, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 124, 1, false), sqlwarn4, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 125, 1, false), sqlwarn5, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 126, 1, false), sqlwarn6, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 127, 1, false), sqlwarn7, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 128, 1, false), sqlwarn8, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 129, 1, false), sqlwarn9, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 130, 1, false), sqlwarna, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 131, 5, false), sqlstate, CS);
        return sqlca;
    }

    /** SQLCA's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_sqlca() {
        sqlcaid = Cobol.text(Field.alphanumeric(s_SQLCA, 0, 8, false), CS);
        sqlcabc = Cobol.num(Field.binary(s_SQLCA, 8, 9, 0, true, true), CS).longValue();
        sqlcode = Cobol.num(Field.binary(s_SQLCA, 12, 9, 0, true, true), CS).longValue();
        sqlerrml = Cobol.num(Field.binary(s_SQLCA, 16, 4, 0, true, true), CS).longValue();
        sqlerrmc = Cobol.text(Field.alphanumeric(s_SQLCA, 18, 70, false), CS);
        sqlerrp = Cobol.text(Field.alphanumeric(s_SQLCA, 88, 8, false), CS);
        sqlwarn0 = Cobol.text(Field.alphanumeric(s_SQLCA, 120, 1, false), CS);
        sqlwarn1 = Cobol.text(Field.alphanumeric(s_SQLCA, 121, 1, false), CS);
        sqlwarn2 = Cobol.text(Field.alphanumeric(s_SQLCA, 122, 1, false), CS);
        sqlwarn3 = Cobol.text(Field.alphanumeric(s_SQLCA, 123, 1, false), CS);
        sqlwarn4 = Cobol.text(Field.alphanumeric(s_SQLCA, 124, 1, false), CS);
        sqlwarn5 = Cobol.text(Field.alphanumeric(s_SQLCA, 125, 1, false), CS);
        sqlwarn6 = Cobol.text(Field.alphanumeric(s_SQLCA, 126, 1, false), CS);
        sqlwarn7 = Cobol.text(Field.alphanumeric(s_SQLCA, 127, 1, false), CS);
        sqlwarn8 = Cobol.text(Field.alphanumeric(s_SQLCA, 128, 1, false), CS);
        sqlwarn9 = Cobol.text(Field.alphanumeric(s_SQLCA, 129, 1, false), CS);
        sqlwarna = Cobol.text(Field.alphanumeric(s_SQLCA, 130, 1, false), CS);
        sqlstate = Cobol.text(Field.alphanumeric(s_SQLCA, 131, 5, false), CS);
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
            java.util.Map.entry("FRAUD-UPDATE", 1),
            java.util.Map.entry("MAIN-PARA", 0)
    );

    private static int paragraph(String name) { return DetCics.paragraph(PARAGRAPHS, name); }

    /** A condition the command did not return in RESP: its HANDLE CONDITION label, or -1 (go on) when IGNOREd
     *  (#4414); else CICS's default action -- -1 for one whose default is to ignore it (#4413: EOC); else the
     *  ERROR label (#4502: IBM, HANDLE CONDITION: "if the default action for such a condition terminates the
     *  task abnormally, and the condition ERROR has been specified, the action for ERROR is taken"); else an
     *  abend, to this program's HANDLE ABEND exit or ending the task. */
    private int condition(String cond) { return DetCics.resolveCondition(handlers, task, cond, PARAGRAPHS, this::abended); }

    private void in_Copaus2cDfhcommarea(Copaus2cDfhcommarea d, Storage s, int base) {
        if (d == null) {
            return;
        }
        Cobol.move(d.getWsAcctId() == null ? BigDecimal.ZERO : new BigDecimal(d.getWsAcctId().toString()), Field.zoned(s, base + 0, 11, 0, false, false, false), CS);
        Cobol.move(d.getWsCustId() == null ? BigDecimal.ZERO : new BigDecimal(d.getWsCustId().toString()), Field.zoned(s, base + 11, 9, 0, false, false, false), CS);
        Cobol.move(d.getPaAuthDate9C() == null ? BigDecimal.ZERO : new BigDecimal(d.getPaAuthDate9C().toString()), Field.packed(s, base + 20, 5, 0, true), CS);
        Cobol.move(d.getPaAuthTime9C() == null ? BigDecimal.ZERO : new BigDecimal(d.getPaAuthTime9C().toString()), Field.packed(s, base + 23, 9, 0, true), CS);
        Cobol.move(d.getPaAuthOrigDate() == null ? "" : d.getPaAuthOrigDate(), Field.alphanumeric(s, base + 28, 6, false), CS);
        Cobol.move(d.getPaAuthOrigTime() == null ? "" : d.getPaAuthOrigTime(), Field.alphanumeric(s, base + 34, 6, false), CS);
        Cobol.move(d.getPaCardNum() == null ? "" : d.getPaCardNum(), Field.alphanumeric(s, base + 40, 16, false), CS);
        Cobol.move(d.getPaAuthType() == null ? "" : d.getPaAuthType(), Field.alphanumeric(s, base + 56, 4, false), CS);
        Cobol.move(d.getPaCardExpiryDate() == null ? "" : d.getPaCardExpiryDate(), Field.alphanumeric(s, base + 60, 4, false), CS);
        Cobol.move(d.getPaMessageType() == null ? "" : d.getPaMessageType(), Field.alphanumeric(s, base + 64, 6, false), CS);
        Cobol.move(d.getPaMessageSource() == null ? "" : d.getPaMessageSource(), Field.alphanumeric(s, base + 70, 6, false), CS);
        Cobol.move(d.getPaAuthIdCode() == null ? "" : d.getPaAuthIdCode(), Field.alphanumeric(s, base + 76, 6, false), CS);
        Cobol.move(d.getPaAuthRespCode() == null ? "" : d.getPaAuthRespCode(), Field.alphanumeric(s, base + 82, 2, false), CS);
        Cobol.move(d.getPaAuthRespReason() == null ? "" : d.getPaAuthRespReason(), Field.alphanumeric(s, base + 84, 4, false), CS);
        Cobol.move(d.getPaProcessingCode() == null ? BigDecimal.ZERO : new BigDecimal(d.getPaProcessingCode().toString()), Field.zoned(s, base + 88, 6, 0, false, false, false), CS);
        Cobol.move(d.getPaTransactionAmt() == null ? BigDecimal.ZERO : new BigDecimal(d.getPaTransactionAmt().toString()), Field.packed(s, base + 94, 12, 2, true), CS);
        Cobol.move(d.getPaApprovedAmt() == null ? BigDecimal.ZERO : new BigDecimal(d.getPaApprovedAmt().toString()), Field.packed(s, base + 101, 12, 2, true), CS);
        Cobol.move(d.getPaMerchantCatagoryCode() == null ? "" : d.getPaMerchantCatagoryCode(), Field.alphanumeric(s, base + 108, 4, false), CS);
        Cobol.move(d.getPaAcqrCountryCode() == null ? "" : d.getPaAcqrCountryCode(), Field.alphanumeric(s, base + 112, 3, false), CS);
        Cobol.move(d.getPaPosEntryMode() == null ? BigDecimal.ZERO : new BigDecimal(d.getPaPosEntryMode().toString()), Field.zoned(s, base + 115, 2, 0, false, false, false), CS);
        Cobol.move(d.getPaMerchantId() == null ? "" : d.getPaMerchantId(), Field.alphanumeric(s, base + 117, 15, false), CS);
        Cobol.move(d.getPaMerchantName() == null ? "" : d.getPaMerchantName(), Field.alphanumeric(s, base + 132, 22, false), CS);
        Cobol.move(d.getPaMerchantCity() == null ? "" : d.getPaMerchantCity(), Field.alphanumeric(s, base + 154, 13, false), CS);
        Cobol.move(d.getPaMerchantState() == null ? "" : d.getPaMerchantState(), Field.alphanumeric(s, base + 167, 2, false), CS);
        Cobol.move(d.getPaMerchantZip() == null ? "" : d.getPaMerchantZip(), Field.alphanumeric(s, base + 169, 9, false), CS);
        Cobol.move(d.getPaTransactionId() == null ? "" : d.getPaTransactionId(), Field.alphanumeric(s, base + 178, 15, false), CS);
        Cobol.move(d.getPaMatchStatus() == null ? "" : d.getPaMatchStatus(), Field.alphanumeric(s, base + 193, 1, false), CS);
        Cobol.move(d.getPaAuthFraud() == null ? "" : d.getPaAuthFraud(), Field.alphanumeric(s, base + 194, 1, false), CS);
        Cobol.move(d.getPaFraudRptDate() == null ? "" : d.getPaFraudRptDate(), Field.alphanumeric(s, base + 195, 8, false), CS);
        Cobol.move(d.getWsFrdAction() == null ? "" : d.getWsFrdAction(), Field.alphanumeric(s, base + 220, 1, false), CS);
        Cobol.move(d.getWsFrdUpdateStatus() == null ? "" : d.getWsFrdUpdateStatus(), Field.alphanumeric(s, base + 221, 1, false), CS);
        Cobol.move(d.getWsFrdActMsg() == null ? "" : d.getWsFrdActMsg(), Field.alphanumeric(s, base + 222, 50, false), CS);
    }

    private void fill_Copaus2cDfhcommarea(Copaus2cDfhcommarea d, Storage s, int base) {
        d.setWsAcctId(Cobol.num(Field.zoned(s, base + 0, 11, 0, false, false, false), CS).longValue());
        d.setWsCustId(Cobol.num(Field.zoned(s, base + 11, 9, 0, false, false, false), CS).intValue());
        d.setPaAuthDate9C(Cobol.num(Field.packed(s, base + 20, 5, 0, true), CS).intValue());
        d.setPaAuthTime9C(Cobol.num(Field.packed(s, base + 23, 9, 0, true), CS).intValue());
        d.setPaAuthOrigDate(Cobol.text(Field.alphanumeric(s, base + 28, 6, false), CS));
        d.setPaAuthOrigTime(Cobol.text(Field.alphanumeric(s, base + 34, 6, false), CS));
        d.setPaCardNum(Cobol.text(Field.alphanumeric(s, base + 40, 16, false), CS));
        d.setPaAuthType(Cobol.text(Field.alphanumeric(s, base + 56, 4, false), CS));
        d.setPaCardExpiryDate(Cobol.text(Field.alphanumeric(s, base + 60, 4, false), CS));
        d.setPaMessageType(Cobol.text(Field.alphanumeric(s, base + 64, 6, false), CS));
        d.setPaMessageSource(Cobol.text(Field.alphanumeric(s, base + 70, 6, false), CS));
        d.setPaAuthIdCode(Cobol.text(Field.alphanumeric(s, base + 76, 6, false), CS));
        d.setPaAuthRespCode(Cobol.text(Field.alphanumeric(s, base + 82, 2, false), CS));
        d.setPaAuthRespReason(Cobol.text(Field.alphanumeric(s, base + 84, 4, false), CS));
        d.setPaProcessingCode(Cobol.num(Field.zoned(s, base + 88, 6, 0, false, false, false), CS).intValue());
        d.setPaTransactionAmt(Cobol.num(Field.packed(s, base + 94, 12, 2, true), CS));
        d.setPaApprovedAmt(Cobol.num(Field.packed(s, base + 101, 12, 2, true), CS));
        d.setPaMerchantCatagoryCode(Cobol.text(Field.alphanumeric(s, base + 108, 4, false), CS));
        d.setPaAcqrCountryCode(Cobol.text(Field.alphanumeric(s, base + 112, 3, false), CS));
        d.setPaPosEntryMode(Cobol.num(Field.zoned(s, base + 115, 2, 0, false, false, false), CS).intValue());
        d.setPaMerchantId(Cobol.text(Field.alphanumeric(s, base + 117, 15, false), CS));
        d.setPaMerchantName(Cobol.text(Field.alphanumeric(s, base + 132, 22, false), CS));
        d.setPaMerchantCity(Cobol.text(Field.alphanumeric(s, base + 154, 13, false), CS));
        d.setPaMerchantState(Cobol.text(Field.alphanumeric(s, base + 167, 2, false), CS));
        d.setPaMerchantZip(Cobol.text(Field.alphanumeric(s, base + 169, 9, false), CS));
        d.setPaTransactionId(Cobol.text(Field.alphanumeric(s, base + 178, 15, false), CS));
        d.setPaMatchStatus(Cobol.text(Field.alphanumeric(s, base + 193, 1, false), CS));
        d.setPaAuthFraud(Cobol.text(Field.alphanumeric(s, base + 194, 1, false), CS));
        d.setPaFraudRptDate(Cobol.text(Field.alphanumeric(s, base + 195, 8, false), CS));
        d.setWsFrdAction(Cobol.text(Field.alphanumeric(s, base + 220, 1, false), CS));
        d.setWsFrdUpdateStatus(Cobol.text(Field.alphanumeric(s, base + 221, 1, false), CS));
        d.setWsFrdActMsg(Cobol.text(Field.alphanumeric(s, base + 222, 50, false), CS));
    }

    private Copaus2cDfhcommarea out_Copaus2cDfhcommarea(Storage s, int base) {
        Copaus2cDfhcommarea d = new Copaus2cDfhcommarea();
        fill_Copaus2cDfhcommarea(d, s, base);
        return d;
    }


    private final AuthfrdsRepository authfrdsRepository;
    private final DatasetResolver datasets;
    private final CobolFiles files;
    private final MainframeClock clock;

    public Copaus2cService(AuthfrdsRepository authfrdsRepository, DatasetResolver datasets, CobolFiles files, MainframeClock clock) {
        this.authfrdsRepository = authfrdsRepository;
        this.datasets = datasets;
        this.files = files;
        this.clock = clock;
    }

    /** WORKING-STORAGE (and every storage) as its VALUE clauses set it: each entry point starts from here. */
    private void initialState() {
        System.arraycopy(IMAGE_s_WS_VARIABLES, 0, s_WS_VARIABLES.bytes, 0, IMAGE_s_WS_VARIABLES.length);
        System.arraycopy(IMAGE_s_SQLCA, 0, s_SQLCA.bytes, 0, IMAGE_s_SQLCA.length);
        System.arraycopy(IMAGE_s_DCLAUTHFRDS, 0, s_DCLAUTHFRDS.bytes, 0, IMAGE_s_DCLAUTHFRDS.length);
        System.arraycopy(IMAGE_s_DFHCOMMAREA, 0, s_DFHCOMMAREA.bytes, 0, IMAGE_s_DFHCOMMAREA.length);
        System.arraycopy(IMAGE_s_DFHEIBLK, 0, s_DFHEIBLK.bytes, 0, IMAGE_s_DFHEIBLK.length);
        System.arraycopy(IMAGE_s_GG_RETURN_CODE, 0, s_GG_RETURN_CODE.bytes, 0, IMAGE_s_GG_RETURN_CODE.length);
        wsPgmname = "COPAUS2C";
        wsLength = 0L;
        wsAuthYy = "  ";
        wsAuthMm = "  ";
        wsAuthDd = "  ";
        wsAuthHh = "  ";
        wsAuthMi = "  ";
        wsAuthSs = "  ";
        wsAuthSss = "   ";
        wsErrFlg = "N";
        sqlcaid = "        ";
        sqlcabc = 0L;
        sqlcode = 0L;
        sqlerrml = 0L;
        sqlerrmc = "                                                                      ";
        sqlerrp = "        ";
        sqlwarn0 = " ";
        sqlwarn1 = " ";
        sqlwarn2 = " ";
        sqlwarn3 = " ";
        sqlwarn4 = " ";
        sqlwarn5 = " ";
        sqlwarn6 = " ";
        sqlwarn7 = " ";
        sqlwarn8 = " ";
        sqlwarn9 = " ";
        sqlwarna = " ";
        sqlstate = "     ";
        fraudRptDate = "          ";
        Cobol.moveFigurative(Figurative.ZEROS, wsSqlcode, CS);
        Cobol.moveFigurative(Figurative.ZEROS, wsSqlstate, CS);
    }

    /** The program run on its own (no JCL step, no CICS task, no caller): the PROCEDURE DIVISION from its
     *  initial storage; RETURN-CODE. */
    public int runProgram() {
        initialState();
        try {
            runAll();
        } catch (Goback g) {
            // the program ended
        }
        return Cobol.num(ggReturnCode, CS).intValue();
    }

    /** One task of the program: the EIB and COMMAREA from the task, then the PROCEDURE DIVISION. */
    public void runTask(CicsTask task) {
        boolean truncBefore = Cobol.swapTruncBinary(true);  // TRUNC(STD)
        boolean pfdBefore = Cobol.swapNumprocPfd(false);  // NUMPROC(NOPFD)
        try {
            this.task = task;
            DetSql.closeAll();  // a task's cursors are its own
            caBack = () -> { };
            handlers.clear();
            heldKey.clear();
            initialState();
            Cobol.move(task.transid(), eibtrnid, CS);
            Cobol.move(task.termid() == null ? "" : task.termid(), eibtrmid, CS);
            Cobol.store(eibtaskn, BigDecimal.valueOf(task.taskNumber()), false, CS);
            java.time.LocalDateTime now = task.now();
            Cobol.store(eibdate, BigDecimal.valueOf((now.getYear() - 1900) * 1000L + now.getDayOfYear()), false, CS);
            Cobol.store(eibtime, BigDecimal.valueOf(now.getHour() * 10000L + now.getMinute() * 100L + now.getSecond()), false, CS);
            switch (task.aid() == null ? "" : task.aid()) {
                default -> { }
            }
            Object ca = task.hasCommarea() ? task.commarea(Object.class) : null;
            int calen = 0;
            if (ca instanceof Copaus2cDfhcommarea x) {
                in_Copaus2cDfhcommarea(x, s_DFHCOMMAREA, 0);
                caBack = () -> fill_Copaus2cDfhcommarea(x, s_DFHCOMMAREA, 0);
                calen = DetCics.eibCalen(task, 272);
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
            Cobol.store(eibcalen, BigDecimal.valueOf(calen), false, CS);
            try {
                try {
                    runAll();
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

    public Copaus2cDfhcommarea handleLink(Copaus2cDfhcommarea request) {
        CicsTask.Region region = CicsTask.region();
        CicsTask task = region.linked("COPAUS2C", request);
        region.run(task, "COPAUS2C", this::runTask);
        return request;
    }

    public Copaus2cDfhcommarea handleLink(Copaus2cDfhcommarea request, byte[] area) {
        CicsTask.Region region = CicsTask.region();
        CicsTask task = region.linked("COPAUS2C", request, area);
        region.run(task, "COPAUS2C", this::runTask);
        byte[] left = task.linkAreaView();
        lastLinkBytes = task.linkAreaTaken() && left != null ? java.util.Arrays.copyOf(left, left.length) : null;
        return request;
    }

    // @facade-helper: the bytes the last byte-carrying handleLink's program left in the COMMAREA
    private byte[] lastLinkBytes;

    /** The bytes the last byte-carrying handleLink's program left in the LINK COMMAREA (a copy; null: it
     *  took none -- its DTO is the COMMAREA). @facade-helper */
    public byte[] lastLinkBytes() { return DetCics.copyBytes(lastLinkBytes); }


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
            try {
                runAll();
            } catch (Goback g) {
                // the program ended
            }
            return Cobol.num(ggReturnCode, CS).intValue();
        } finally {
            Cobol.swapTruncBinary(truncBefore);
            Cobol.swapNumprocPfd(pfdBefore);
        }
    }

    /** The PROCEDURE DIVISION: its paragraphs in order (each falls into the next). */
    private void runAll() {
        mainPara();
        fraudUpdate();
    }

    /** MAIN-PARA. */
    private void mainPara() {
        // EXEC CICS ASKTIME NOHANDLE ABSTIME(WS-ABS-TIME) NOHANDLE END-EXEC
        Cobol.store(wsAbsTime, BigDecimal.valueOf(task.asktime()), false, CS);
        // EXEC CICS FORMATTIME ABSTIME(WS-ABS-TIME) MMDDYY(WS-CUR-DATE) DATESEP NOHANDLE END-EXEC
        Cobol.move(CicsTask.formatDate(Cobol.num(wsAbsTime, CS).longValue(), "MMDDYY", "/"), wsCurDate, CS);
        // MOVE WS-CUR-DATE TO PA-FRAUD-RPT-DATE
        Cobol.move(wsCurDate, paFraudRptDate, CS);
        // MOVE PA-AUTH-ORIG-DATE(1:2) TO WS-AUTH-YY
        wsAuthYy = Cobol.moveText(paAuthOrigDate.ref(1, Integer.valueOf(2)), 2, CS);
        // MOVE PA-AUTH-ORIG-DATE(3:2) TO WS-AUTH-MM
        wsAuthMm = Cobol.moveText(paAuthOrigDate.ref(3, Integer.valueOf(2)), 2, CS);
        // MOVE PA-AUTH-ORIG-DATE(5:2) TO WS-AUTH-DD
        wsAuthDd = Cobol.moveText(paAuthOrigDate.ref(5, Integer.valueOf(2)), 2, CS);
        // COMPUTE WS-AUTH-TIME = 999999999 - PA-AUTH-TIME-9C
        BigDecimal v1 = D999999999.subtract(Cobol.num(paAuthTime9c, CS));
        Cobol.store(wsAuthTime, v1, false, CS);
        // MOVE WS-AUTH-TIME-AN(1:2) TO WS-AUTH-HH
        wsAuthHh = Cobol.moveText(wsAuthTimeAn.ref(1, Integer.valueOf(2)), 2, CS);
        // MOVE WS-AUTH-TIME-AN(3:2) TO WS-AUTH-MI
        wsAuthMi = Cobol.moveText(wsAuthTimeAn.ref(3, Integer.valueOf(2)), 2, CS);
        // MOVE WS-AUTH-TIME-AN(5:2) TO WS-AUTH-SS
        wsAuthSs = Cobol.moveText(wsAuthTimeAn.ref(5, Integer.valueOf(2)), 2, CS);
        // MOVE WS-AUTH-TIME-AN(7:3) TO WS-AUTH-SSS
        wsAuthSss = Cobol.moveText(wsAuthTimeAn.ref(7, Integer.valueOf(3)), 3, CS);
        // MOVE PA-CARD-NUM TO CARD-NUM
        Cobol.move(paCardNum, cardNum, CS);
        // MOVE WS-AUTH-TS TO AUTH-TS
        pack_wsAuthTs();
        Cobol.move(wsAuthTs, authTs, CS);
        // MOVE PA-AUTH-TYPE TO AUTH-TYPE
        Cobol.move(paAuthType, authType, CS);
        // MOVE PA-CARD-EXPIRY-DATE TO CARD-EXPIRY-DATE
        Cobol.move(paCardExpiryDate, cardExpiryDate, CS);
        // MOVE PA-MESSAGE-TYPE TO MESSAGE-TYPE
        Cobol.move(paMessageType, messageType, CS);
        // MOVE PA-MESSAGE-SOURCE TO MESSAGE-SOURCE
        Cobol.move(paMessageSource, messageSource, CS);
        // MOVE PA-AUTH-ID-CODE TO AUTH-ID-CODE
        Cobol.move(paAuthIdCode, authIdCode, CS);
        // MOVE PA-AUTH-RESP-CODE TO AUTH-RESP-CODE
        Cobol.move(paAuthRespCode, authRespCode, CS);
        // MOVE PA-AUTH-RESP-REASON TO AUTH-RESP-REASON
        Cobol.move(paAuthRespReason, authRespReason, CS);
        // MOVE PA-PROCESSING-CODE TO PROCESSING-CODE
        Cobol.move(paProcessingCode, processingCode, CS);
        // MOVE PA-TRANSACTION-AMT TO TRANSACTION-AMT
        Cobol.move(paTransactionAmt, transactionAmt, CS);
        // MOVE PA-APPROVED-AMT TO APPROVED-AMT
        Cobol.move(paApprovedAmt, approvedAmt, CS);
        // MOVE PA-MERCHANT-CATAGORY-CODE TO MERCHANT-CATAGORY-CODE
        Cobol.move(paMerchantCatagoryCode, merchantCatagoryCode, CS);
        // MOVE PA-ACQR-COUNTRY-CODE TO ACQR-COUNTRY-CODE
        Cobol.move(paAcqrCountryCode, acqrCountryCode, CS);
        // MOVE PA-POS-ENTRY-MODE TO POS-ENTRY-MODE
        Cobol.move(paPosEntryMode, posEntryMode, CS);
        // MOVE PA-MERCHANT-ID TO MERCHANT-ID
        Cobol.move(paMerchantId, merchantId, CS);
        // MOVE LENGTH OF PA-MERCHANT-NAME TO MERCHANT-NAME-LEN
        Cobol.move(BigDecimal.valueOf(22), merchantNameLen, CS);
        // MOVE PA-MERCHANT-NAME TO MERCHANT-NAME-TEXT
        Cobol.move(paMerchantName, merchantNameText, CS);
        // MOVE PA-MERCHANT-CITY TO MERCHANT-CITY
        Cobol.move(paMerchantCity, merchantCity, CS);
        // MOVE PA-MERCHANT-STATE TO MERCHANT-STATE
        Cobol.move(paMerchantState, merchantState, CS);
        // MOVE PA-MERCHANT-ZIP TO MERCHANT-ZIP
        Cobol.move(paMerchantZip, merchantZip, CS);
        // MOVE PA-TRANSACTION-ID TO TRANSACTION-ID
        Cobol.move(paTransactionId, transactionId, CS);
        // MOVE PA-MATCH-STATUS TO MATCH-STATUS
        Cobol.move(paMatchStatus, matchStatus, CS);
        // MOVE WS-FRD-ACTION TO AUTH-FRAUD
        Cobol.move(wsFrdAction, authFraud, CS);
        // MOVE WS-ACCT-ID TO ACCT-ID
        Cobol.move(wsAcctId, acctId, CS);
        // MOVE WS-CUST-ID TO CUST-ID
        Cobol.move(wsCustId, custId, CS);
        // EXEC SQL INSERT INTO CARDDEMO.AUTHFRDS (CARD_NUM ,AUTH_TS ,AUTH_TYPE ,CARD_EXPIRY_DATE ,MESSAGE_TYPE ,MESSAGE_SOURCE ,AUTH_ID_CODE ,AUTH_RESP_CODE ,AU
        pack_sqlca();
        java.util.Map<String, Object> sqlParams2 = new java.util.HashMap<>();
        sqlParams2.put("cardNum", DetSql.charIn(cardNum, CS));
        sqlParams2.put("authTs", DetSql.charIn(authTs, CS));
        sqlParams2.put("authType", DetSql.charIn(authType, CS));
        sqlParams2.put("cardExpiryDate", DetSql.charIn(cardExpiryDate, CS));
        sqlParams2.put("messageType", DetSql.charIn(messageType, CS));
        sqlParams2.put("messageSource", DetSql.charIn(messageSource, CS));
        sqlParams2.put("authIdCode", DetSql.charIn(authIdCode, CS));
        sqlParams2.put("authRespCode", DetSql.charIn(authRespCode, CS));
        sqlParams2.put("authRespReason", DetSql.charIn(authRespReason, CS));
        sqlParams2.put("processingCode", DetSql.charIn(processingCode, CS));
        sqlParams2.put("transactionAmt", DetSql.numIn(transactionAmt, CS));
        sqlParams2.put("approvedAmt", DetSql.numIn(approvedAmt, CS));
        sqlParams2.put("merchantCatagoryCode", DetSql.charIn(merchantCatagoryCode, CS));
        sqlParams2.put("acqrCountryCode", DetSql.charIn(acqrCountryCode, CS));
        sqlParams2.put("posEntryMode", DetSql.numIn(posEntryMode, CS));
        sqlParams2.put("merchantId", DetSql.charIn(merchantId, CS));
        sqlParams2.put("merchantName", DetSql.varcharIn(merchantNameLen, merchantNameText, CS));
        sqlParams2.put("merchantCity", DetSql.charIn(merchantCity, CS));
        sqlParams2.put("merchantState", DetSql.charIn(merchantState, CS));
        sqlParams2.put("merchantZip", DetSql.charIn(merchantZip, CS));
        sqlParams2.put("transactionId", DetSql.charIn(transactionId, CS));
        sqlParams2.put("matchStatus", DetSql.charIn(matchStatus, CS));
        sqlParams2.put("authFraud", DetSql.charIn(authFraud, CS));
        sqlParams2.put("acctId", DetSql.numIn(acctId, CS));
        sqlParams2.put("custId", DetSql.numIn(custId, CS));
        DetSql.update(sqlca, "COPAUS2C:141", () -> authfrdsRepository.insertL141Copaus2c(sqlParams2), false, CS);
        unpack_sqlca();
        // IF SQLCODE = ZERO
        if (sqlcode == 0L) {
            // SET WS-FRD-UPDT-SUCCESS TO TRUE
            Cobol.move("S", wsFrdUpdateStatus, CS);
            // MOVE 'ADD SUCCESS' TO WS-FRD-ACT-MSG
            Cobol.move("ADD SUCCESS", wsFrdActMsg, CS);
        } else {
            // ELSE IF SQLCODE = -803
            if (sqlcode == -803L) {
                // PERFORM FRAUD-UPDATE
                fraudUpdate();
            } else {
                // SET WS-FRD-UPDT-FAILED TO TRUE
                Cobol.move("F", wsFrdUpdateStatus, CS);
                // MOVE SQLCODE TO WS-SQLCODE
                Cobol.move(BigDecimal.valueOf(sqlcode), wsSqlcode, CS);
                // MOVE SQLSTATE TO WS-SQLSTATE
                Cobol.move(sqlstate, wsSqlstate, CS);
                // STRING ' SYSTEM ERROR DB2: CODE:' WS-SQLCODE ', STATE: ' WS-SQLSTATE DELIMITED BY SIZE INTO WS-FRD-ACT-MSG
                Cobol.string(wsFrdActMsg, null, CS, Cobol.StringPart.size(" SYSTEM ERROR DB2: CODE:", CS), Cobol.StringPart.size(wsSqlcode), Cobol.StringPart.size(", STATE: ", CS), Cobol.StringPart.size(wsSqlstate));
            }
        }
        // EXEC CICS RETURN END-EXEC
        caBack.run();
        task.returnTransid(null, null);
        if (true) throw new Goback();
    }

    /** FRAUD-UPDATE. */
    private void fraudUpdate() {
        // EXEC SQL UPDATE CARDDEMO.AUTHFRDS SET AUTH_FRAUD = :AUTH-FRAUD, FRAUD_RPT_DATE = CURRENT DATE WHERE CARD_NUM = :CARD-NUM AND AUTH_TS = TIMESTAMP_FORMA
        pack_sqlca();
        java.util.Map<String, Object> sqlParams3 = new java.util.HashMap<>();
        sqlParams3.put("authFraud", DetSql.charIn(authFraud, CS));
        sqlParams3.put("cardNum", DetSql.charIn(cardNum, CS));
        sqlParams3.put("authTs", DetSql.charIn(authTs, CS));
        DetSql.update(sqlca, "COPAUS2C:222", () -> authfrdsRepository.updateL222Copaus2c(sqlParams3), true, CS);
        unpack_sqlca();
        // IF SQLCODE = ZERO
        if (sqlcode == 0L) {
            // SET WS-FRD-UPDT-SUCCESS TO TRUE
            Cobol.move("S", wsFrdUpdateStatus, CS);
            // MOVE 'UPDT SUCCESS' TO WS-FRD-ACT-MSG
            Cobol.move("UPDT SUCCESS", wsFrdActMsg, CS);
        } else {
            // SET WS-FRD-UPDT-FAILED TO TRUE
            Cobol.move("F", wsFrdUpdateStatus, CS);
            // MOVE SQLCODE TO WS-SQLCODE
            Cobol.move(BigDecimal.valueOf(sqlcode), wsSqlcode, CS);
            // MOVE SQLSTATE TO WS-SQLSTATE
            Cobol.move(sqlstate, wsSqlstate, CS);
            // STRING ' UPDT ERROR DB2: CODE:' WS-SQLCODE ', STATE: ' WS-SQLSTATE DELIMITED BY SIZE INTO WS-FRD-ACT-MSG
            Cobol.string(wsFrdActMsg, null, CS, Cobol.StringPart.size(" UPDT ERROR DB2: CODE:", CS), Cobol.StringPart.size(wsSqlcode), Cobol.StringPart.size(", STATE: ", CS), Cobol.StringPart.size(wsSqlstate));
        }
    }

}
