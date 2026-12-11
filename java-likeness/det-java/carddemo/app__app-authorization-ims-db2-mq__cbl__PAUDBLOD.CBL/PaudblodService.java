// gitgalaxy-det-port: COBOL PAUDBLOD (PAUDBLOD.CBL), translated by rule, statement for statement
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
import com.gitgalaxy.modernized.cobolrt.Accept;
import com.gitgalaxy.modernized.cobolrt.CobolProfile;
import com.gitgalaxy.modernized.cobolrt.Funcs;
import com.gitgalaxy.modernized.cobolrt.DetProgram;
import com.gitgalaxy.modernized.cobolrt.Hole;
import com.gitgalaxy.modernized.cobolrt.Storage;
import com.gitgalaxy.modernized.entity.vsam.CobolRecords;
import com.gitgalaxy.modernized.cobolrt.dli.DetDli;
import java.math.BigDecimal;
import java.nio.charset.Charset;
import java.util.Base64;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * PAUDBLOD: a deterministic port (gitgalaxy/tools/cobol_to_java/det). Storage is the program's own bytes;
 * each statement is the runtime's (cobolrt) rule for it; untranslated statements throw Hole.
 * Statements: 88, translated 88, holes 0.
 */
@Service
public class PaudblodService extends DetProgram implements PaudblodServicePort {

    private static final Charset CS = Cobol.recordCharset(CobolRecords.charset());
    public static final String COBOLRT_VERSION = "0.1.0";
    public static final CobolProfile PROFILE = new CobolProfile(CobolProfile.TruncMode.STD, CobolProfile.NumprocMode.NOPFD, CobolProfile.ArithMode.COMPAT, true, false, false, "IBM037", CobolProfile.ZonedataMode.PFD);
    private static final BigDecimal D16 = new BigDecimal("16");

    private static final byte[] IMAGE_s_INFIL1_REC = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_INFIL2_REC = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_WS_VARIABLES = Base64.getDecoder().decode(String.join("",
            "SU1TVU5MT0QwMDAwMDAwMDAwMDAwMDAwAAAAAAAAMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwAAAAAAAAAAAAAAAAAAAAAAAAAABOTk4gICAgICAgICAgICBSTUFEMDAwMA=="));
    private static final byte[] IMAGE_s_WS_IMS_VARIABLES = Base64.getDecoder().decode(String.join("",
            "ICAg"));
    private static final byte[] IMAGE_s_ROOT_QUAL_SSA = Base64.getDecoder().decode(String.join("",
            "UEFVVFNVTTAoQUNDTlRJRCBFUQAAAAAADCk="));
    private static final byte[] IMAGE_s_ROOT_UNQUAL_SSA = Base64.getDecoder().decode(String.join("",
            "UEFVVFNVTTAg"));
    private static final byte[] IMAGE_s_CHILD_UNQUAL_SSA = Base64.getDecoder().decode(String.join("",
            "UEFVVERUTDEg"));
    private static final byte[] IMAGE_s_PRM_INFO = Base64.getDecoder().decode(String.join("",
            "MDAgICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_FUNC_CODES = Base64.getDecoder().decode(String.join("",
            "R1UgIEdIVSBHTiAgR0hOIEdOUCBHSE5QUkVQTElTUlRETEVUAAAABA=="));
    private static final byte[] IMAGE_s_PENDING_AUTH_SUMMARY = Base64.getDecoder().decode(String.join("",
            "AAAAAAAMMDAwMDAwMDAwICAgICAgICAgICAAAAAAAAwAAAAAAAwAAAAAAAwAAAAAAAwAAAAAAAAAAAAMAAAAAAAMICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_PENDING_AUTH_DETAILS = Base64.getDecoder().decode(String.join("",
            "AAAMAAAAAAwgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAwMDAwMDAAAAAAAAAMAAAAAAAADCAgICAgICAwMCAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_IO_PCB_MASK = Base64.getDecoder().decode(String.join("",
            "IA=="));
    private static final byte[] IMAGE_s_PAUTBPCB = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgIAAAAAAgICAgICAgIAAAAAAAAAAAICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_GG_RETURN_CODE = Base64.getDecoder().decode(String.join("",
            "AAA="));
    private final Storage s_INFIL1_REC = new Storage(IMAGE_s_INFIL1_REC.length);
    private final Storage s_INFIL2_REC = new Storage(IMAGE_s_INFIL2_REC.length);
    private final Storage s_WS_VARIABLES = new Storage(IMAGE_s_WS_VARIABLES.length);
    private final Storage s_WS_IMS_VARIABLES = new Storage(IMAGE_s_WS_IMS_VARIABLES.length);
    private final Storage s_ROOT_QUAL_SSA = new Storage(IMAGE_s_ROOT_QUAL_SSA.length);
    private final Storage s_ROOT_UNQUAL_SSA = new Storage(IMAGE_s_ROOT_UNQUAL_SSA.length);
    private final Storage s_CHILD_UNQUAL_SSA = new Storage(IMAGE_s_CHILD_UNQUAL_SSA.length);
    private final Storage s_PRM_INFO = new Storage(IMAGE_s_PRM_INFO.length);
    private final Storage s_FUNC_CODES = new Storage(IMAGE_s_FUNC_CODES.length);
    private final Storage s_PENDING_AUTH_SUMMARY = new Storage(IMAGE_s_PENDING_AUTH_SUMMARY.length);
    private final Storage s_PENDING_AUTH_DETAILS = new Storage(IMAGE_s_PENDING_AUTH_DETAILS.length);
    private final Storage s_IO_PCB_MASK = new Storage(IMAGE_s_IO_PCB_MASK.length);
    private final Storage s_PAUTBPCB = new Storage(IMAGE_s_PAUTBPCB.length);
    private final Storage s_GG_RETURN_CODE = new Storage(IMAGE_s_GG_RETURN_CODE.length);

    private final Field infil1Rec = Field.alphanumeric(s_INFIL1_REC, 0, 100, false);
    private final Field infil2Rec = Field.group(s_INFIL2_REC, 0, 206);
    private final Field rootSegKey = Field.packed(s_INFIL2_REC, 0, 11, 0, true);
    private final Field childSegRec = Field.alphanumeric(s_INFIL2_REC, 6, 200, false);
    private final Field wsVariables = Field.group(s_WS_VARIABLES, 0, 100);
    private final Field currentDate = Field.zoned(s_WS_VARIABLES, 8, 6, 0, false, false, false);
    private final Field currentYyddd = Field.zoned(s_WS_VARIABLES, 14, 5, 0, false, false, false);
    private final Field wsInfil1Status = Field.alphanumeric(s_WS_VARIABLES, 84, 2, false);
    private final Field wsInfil2Status = Field.alphanumeric(s_WS_VARIABLES, 86, 2, false);
    private final Field wkChkptId = Field.group(s_WS_VARIABLES, 92, 8);
    private final Field filler33 = Field.alphanumeric(s_WS_VARIABLES, 92, 4, false);
    private final Field wsImsVariables = Field.group(s_WS_IMS_VARIABLES, 0, 3);
    private final Field rootQualSsa = Field.group(s_ROOT_QUAL_SSA, 0, 26);
    private final Field filler40 = Field.alphanumeric(s_ROOT_QUAL_SSA, 8, 1, false);
    private final Field qualSsaKeyValue = Field.packed(s_ROOT_QUAL_SSA, 19, 11, 0, true);
    private final Field filler44 = Field.alphanumeric(s_ROOT_QUAL_SSA, 25, 1, false);
    private final Field rootUnqualSsa = Field.group(s_ROOT_UNQUAL_SSA, 0, 9);
    private final Field filler46 = Field.alphanumeric(s_ROOT_UNQUAL_SSA, 0, 8, false);
    private final Field filler47 = Field.alphanumeric(s_ROOT_UNQUAL_SSA, 8, 1, false);
    private final Field childUnqualSsa = Field.group(s_CHILD_UNQUAL_SSA, 0, 9);
    private final Field filler49 = Field.alphanumeric(s_CHILD_UNQUAL_SSA, 0, 8, false);
    private final Field filler50 = Field.alphanumeric(s_CHILD_UNQUAL_SSA, 8, 1, false);
    private final Field prmInfo = Field.group(s_PRM_INFO, 0, 17);
    private final Field filler53 = Field.alphanumeric(s_PRM_INFO, 2, 1, false);
    private final Field filler55 = Field.alphanumeric(s_PRM_INFO, 8, 1, false);
    private final Field filler57 = Field.alphanumeric(s_PRM_INFO, 14, 1, false);
    private final Field filler59 = Field.alphanumeric(s_PRM_INFO, 16, 1, false);
    private final Field funcCodes = Field.group(s_FUNC_CODES, 0, 40);
    private final Field funcGu = Field.alphanumeric(s_FUNC_CODES, 0, 4, false);
    private final Field funcIsrt = Field.alphanumeric(s_FUNC_CODES, 28, 4, false);
    private final Field pendingAuthSummary = Field.group(s_PENDING_AUTH_SUMMARY, 0, 100);
    private final Field paAcctId = Field.packed(s_PENDING_AUTH_SUMMARY, 0, 11, 0, true);
    private final Field paCustId = Field.zoned(s_PENDING_AUTH_SUMMARY, 6, 9, 0, false, false, false);
    private final Field paAccountStatus = Field.alphanumeric(s_PENDING_AUTH_SUMMARY, 16, 2, false);
    private final Field paCreditLimit = Field.packed(s_PENDING_AUTH_SUMMARY, 26, 11, 2, true);
    private final Field paCashLimit = Field.packed(s_PENDING_AUTH_SUMMARY, 32, 11, 2, true);
    private final Field paCreditBalance = Field.packed(s_PENDING_AUTH_SUMMARY, 38, 11, 2, true);
    private final Field paCashBalance = Field.packed(s_PENDING_AUTH_SUMMARY, 44, 11, 2, true);
    private final Field paApprovedAuthAmt = Field.packed(s_PENDING_AUTH_SUMMARY, 54, 11, 2, true);
    private final Field paDeclinedAuthAmt = Field.packed(s_PENDING_AUTH_SUMMARY, 60, 11, 2, true);
    private final Field filler84 = Field.alphanumeric(s_PENDING_AUTH_SUMMARY, 66, 34, false);
    private final Field pendingAuthDetails = Field.group(s_PENDING_AUTH_DETAILS, 0, 200);
    private final Field paAuthorizationKey = Field.group(s_PENDING_AUTH_DETAILS, 0, 8);
    private final Field paAuthDate9c = Field.packed(s_PENDING_AUTH_DETAILS, 0, 5, 0, true);
    private final Field paAuthTime9c = Field.packed(s_PENDING_AUTH_DETAILS, 3, 9, 0, true);
    private final Field paProcessingCode = Field.zoned(s_PENDING_AUTH_DETAILS, 68, 6, 0, false, false, false);
    private final Field paTransactionAmt = Field.packed(s_PENDING_AUTH_DETAILS, 74, 12, 2, true);
    private final Field paApprovedAmt = Field.packed(s_PENDING_AUTH_DETAILS, 81, 12, 2, true);
    private final Field paPosEntryMode = Field.zoned(s_PENDING_AUTH_DETAILS, 95, 2, 0, false, false, false);
    private final Field filler114 = Field.alphanumeric(s_PENDING_AUTH_DETAILS, 183, 17, false);
    private final Field ioPcbMask = Field.alphanumeric(s_IO_PCB_MASK, 0, 1, false);
    private final Field pautbpcb = Field.group(s_PAUTBPCB, 0, 291);
    private final Field pautDbdname = Field.alphanumeric(s_PAUTBPCB, 0, 8, false);
    private final Field pautSegLevel = Field.alphanumeric(s_PAUTBPCB, 8, 2, false);
    private final Field pautPcbStatus = Field.alphanumeric(s_PAUTBPCB, 10, 2, false);
    private final Field pautPcbProcopt = Field.alphanumeric(s_PAUTBPCB, 12, 4, false);
    private final Field filler121 = Field.binary(s_PAUTBPCB, 16, 5, 0, true, false);
    private final Field pautSegName = Field.alphanumeric(s_PAUTBPCB, 20, 8, false);
    private final Field pautKeyfbName = Field.binary(s_PAUTBPCB, 28, 5, 0, true, false);
    private final Field pautNumSensegs = Field.binary(s_PAUTBPCB, 32, 5, 0, true, false);
    private final Field pautKeyfb = Field.alphanumeric(s_PAUTBPCB, 36, 255, false);
    private final Field ggReturnCode = Field.binary(s_GG_RETURN_CODE, 0, 4, 0, true, false);
    private String wsPgmname;  // WS-PGMNAME PIC X(08)
    private BigDecimal wsAuthDate;  // WS-AUTH-DATE PIC 9(05) DISPLAY
    private long wsExpiryDays;  // WS-EXPIRY-DAYS PIC S9(4) BINARY
    private long wsDayDiff;  // WS-DAY-DIFF PIC S9(4) BINARY
    private long idx;  // IDX PIC S9(4) BINARY
    private BigDecimal wsCurrAppId;  // WS-CURR-APP-ID PIC 9(11) DISPLAY
    private BigDecimal wsNoChkp;  // WS-NO-CHKP PIC 9(8) DISPLAY
    private BigDecimal wsAuthSmryProcCnt;  // WS-AUTH-SMRY-PROC-CNT PIC 9(8) DISPLAY
    private long wsTotRecWritten;  // WS-TOT-REC-WRITTEN PIC S9(8) BINARY
    private long wsNoSumryRead;  // WS-NO-SUMRY-READ PIC S9(8) BINARY
    private long wsNoSumryDeleted;  // WS-NO-SUMRY-DELETED PIC S9(8) BINARY
    private long wsNoDtlRead;  // WS-NO-DTL-READ PIC S9(8) BINARY
    private long wsNoDtlDeleted;  // WS-NO-DTL-DELETED PIC S9(8) BINARY
    private String wsErrFlg;  // WS-ERR-FLG PIC X(01)
    private String wsEndOfAuthdbFlag;  // WS-END-OF-AUTHDB-FLAG PIC X(01)
    private String wsMoreAuthsFlag;  // WS-MORE-AUTHS-FLAG PIC X(01)
    private String wsEndOfInfile1;  // WS-END-OF-INFILE1 PIC X(01)
    private String wsEndOfInfile2;  // WS-END-OF-INFILE2 PIC X(01)
    private String wsInfileStatus;  // WS-INFILE-STATUS PIC X(02)
    private String endRootSegFile;  // END-ROOT-SEG-FILE PIC X(01)
    private String endChildSegFile;  // END-CHILD-SEG-FILE PIC X(01)
    private String wsCustidStatus;  // WS-CUSTID-STATUS PIC X(02)
    private BigDecimal wkChkptIdCtr;  // WK-CHKPT-ID-CTR PIC 9(04) DISPLAY
    private String imsReturnCode;  // IMS-RETURN-CODE PIC X(02)
    private String wsImsPsbSchdFlg;  // WS-IMS-PSB-SCHD-FLG PIC X(1)
    private String qualSsaSegName;  // QUAL-SSA-SEG-NAME PIC X(08)
    private String qualSsaKeyField;  // QUAL-SSA-KEY-FIELD PIC X(08)
    private String qualSsaRelOper;  // QUAL-SSA-REL-OPER PIC X(02)
    private BigDecimal pExpiryDays;  // P-EXPIRY-DAYS PIC 9(02) DISPLAY
    private String pChkpFreq;  // P-CHKP-FREQ PIC X(05)
    private String pChkpDisFreq;  // P-CHKP-DIS-FREQ PIC X(05)
    private String pDebugFlag;  // P-DEBUG-FLAG PIC X(01)
    private String funcGhu;  // FUNC-GHU PIC X(04)
    private String funcGn;  // FUNC-GN PIC X(04)
    private String funcGhn;  // FUNC-GHN PIC X(04)
    private String funcGnp;  // FUNC-GNP PIC X(04)
    private String funcGhnp;  // FUNC-GHNP PIC X(04)
    private String funcRepl;  // FUNC-REPL PIC X(04)
    private String funcDlet;  // FUNC-DLET PIC X(04)
    private long parmcount;  // PARMCOUNT PIC S9(05) COMP-5
    private String paAuthStatus;  // PA-AUTH-STATUS PIC X(01)
    private long paApprovedAuthCnt;  // PA-APPROVED-AUTH-CNT PIC S9(04) BINARY
    private long paDeclinedAuthCnt;  // PA-DECLINED-AUTH-CNT PIC S9(04) BINARY
    private String paAuthOrigDate;  // PA-AUTH-ORIG-DATE PIC X(06)
    private String paAuthOrigTime;  // PA-AUTH-ORIG-TIME PIC X(06)
    private String paCardNum;  // PA-CARD-NUM PIC X(16)
    private String paAuthType;  // PA-AUTH-TYPE PIC X(04)
    private String paCardExpiryDate;  // PA-CARD-EXPIRY-DATE PIC X(04)
    private String paMessageType;  // PA-MESSAGE-TYPE PIC X(06)
    private String paMessageSource;  // PA-MESSAGE-SOURCE PIC X(06)
    private String paAuthIdCode;  // PA-AUTH-ID-CODE PIC X(06)
    private String paAuthRespCode;  // PA-AUTH-RESP-CODE PIC X(02)
    private String paAuthRespReason;  // PA-AUTH-RESP-REASON PIC X(04)
    private String paMerchantCatagoryCode;  // PA-MERCHANT-CATAGORY-CODE PIC X(04)
    private String paAcqrCountryCode;  // PA-ACQR-COUNTRY-CODE PIC X(03)
    private String paMerchantId;  // PA-MERCHANT-ID PIC X(15)
    private String paMerchantName;  // PA-MERCHANT-NAME PIC X(22)
    private String paMerchantCity;  // PA-MERCHANT-CITY PIC X(13)
    private String paMerchantState;  // PA-MERCHANT-STATE PIC X(02)
    private String paMerchantZip;  // PA-MERCHANT-ZIP PIC X(09)
    private String paTransactionId;  // PA-TRANSACTION-ID PIC X(15)
    private String paMatchStatus;  // PA-MATCH-STATUS PIC X(01)
    private String paAuthFraud;  // PA-AUTH-FRAUD PIC X(01)
    private String paFraudRptDate;  // PA-FRAUD-RPT-DATE PIC X(08)
    /** PENDING-AUTH-SUMMARY's bytes, its typed fields written into them first. */
    private Field pack_pendingAuthSummary() {
        Cobol.putText(Field.alphanumeric(s_PENDING_AUTH_SUMMARY, 15, 1, false), paAuthStatus, CS);
        Cobol.putBinary(Field.binary(s_PENDING_AUTH_SUMMARY, 50, 4, 0, true, false), paApprovedAuthCnt);
        Cobol.putBinary(Field.binary(s_PENDING_AUTH_SUMMARY, 52, 4, 0, true, false), paDeclinedAuthCnt);
        return pendingAuthSummary;
    }

    /** PENDING-AUTH-SUMMARY's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_pendingAuthSummary() {
        paAuthStatus = Cobol.text(Field.alphanumeric(s_PENDING_AUTH_SUMMARY, 15, 1, false), CS);
        paApprovedAuthCnt = Cobol.num(Field.binary(s_PENDING_AUTH_SUMMARY, 50, 4, 0, true, false), CS).longValue();
        paDeclinedAuthCnt = Cobol.num(Field.binary(s_PENDING_AUTH_SUMMARY, 52, 4, 0, true, false), CS).longValue();
    }

    /** PENDING-AUTH-DETAILS's bytes, its typed fields written into them first. */
    private Field pack_pendingAuthDetails() {
        Cobol.putText(Field.alphanumeric(s_PENDING_AUTH_DETAILS, 8, 6, false), paAuthOrigDate, CS);
        Cobol.putText(Field.alphanumeric(s_PENDING_AUTH_DETAILS, 14, 6, false), paAuthOrigTime, CS);
        Cobol.putText(Field.alphanumeric(s_PENDING_AUTH_DETAILS, 20, 16, false), paCardNum, CS);
        Cobol.putText(Field.alphanumeric(s_PENDING_AUTH_DETAILS, 36, 4, false), paAuthType, CS);
        Cobol.putText(Field.alphanumeric(s_PENDING_AUTH_DETAILS, 40, 4, false), paCardExpiryDate, CS);
        Cobol.putText(Field.alphanumeric(s_PENDING_AUTH_DETAILS, 44, 6, false), paMessageType, CS);
        Cobol.putText(Field.alphanumeric(s_PENDING_AUTH_DETAILS, 50, 6, false), paMessageSource, CS);
        Cobol.putText(Field.alphanumeric(s_PENDING_AUTH_DETAILS, 56, 6, false), paAuthIdCode, CS);
        Cobol.putText(Field.alphanumeric(s_PENDING_AUTH_DETAILS, 62, 2, false), paAuthRespCode, CS);
        Cobol.putText(Field.alphanumeric(s_PENDING_AUTH_DETAILS, 64, 4, false), paAuthRespReason, CS);
        Cobol.putText(Field.alphanumeric(s_PENDING_AUTH_DETAILS, 88, 4, false), paMerchantCatagoryCode, CS);
        Cobol.putText(Field.alphanumeric(s_PENDING_AUTH_DETAILS, 92, 3, false), paAcqrCountryCode, CS);
        Cobol.putText(Field.alphanumeric(s_PENDING_AUTH_DETAILS, 97, 15, false), paMerchantId, CS);
        Cobol.putText(Field.alphanumeric(s_PENDING_AUTH_DETAILS, 112, 22, false), paMerchantName, CS);
        Cobol.putText(Field.alphanumeric(s_PENDING_AUTH_DETAILS, 134, 13, false), paMerchantCity, CS);
        Cobol.putText(Field.alphanumeric(s_PENDING_AUTH_DETAILS, 147, 2, false), paMerchantState, CS);
        Cobol.putText(Field.alphanumeric(s_PENDING_AUTH_DETAILS, 149, 9, false), paMerchantZip, CS);
        Cobol.putText(Field.alphanumeric(s_PENDING_AUTH_DETAILS, 158, 15, false), paTransactionId, CS);
        Cobol.putText(Field.alphanumeric(s_PENDING_AUTH_DETAILS, 173, 1, false), paMatchStatus, CS);
        Cobol.putText(Field.alphanumeric(s_PENDING_AUTH_DETAILS, 174, 1, false), paAuthFraud, CS);
        Cobol.putText(Field.alphanumeric(s_PENDING_AUTH_DETAILS, 175, 8, false), paFraudRptDate, CS);
        return pendingAuthDetails;
    }

    /** PENDING-AUTH-DETAILS's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_pendingAuthDetails() {
        paAuthOrigDate = Cobol.text(Field.alphanumeric(s_PENDING_AUTH_DETAILS, 8, 6, false), CS);
        paAuthOrigTime = Cobol.text(Field.alphanumeric(s_PENDING_AUTH_DETAILS, 14, 6, false), CS);
        paCardNum = Cobol.text(Field.alphanumeric(s_PENDING_AUTH_DETAILS, 20, 16, false), CS);
        paAuthType = Cobol.text(Field.alphanumeric(s_PENDING_AUTH_DETAILS, 36, 4, false), CS);
        paCardExpiryDate = Cobol.text(Field.alphanumeric(s_PENDING_AUTH_DETAILS, 40, 4, false), CS);
        paMessageType = Cobol.text(Field.alphanumeric(s_PENDING_AUTH_DETAILS, 44, 6, false), CS);
        paMessageSource = Cobol.text(Field.alphanumeric(s_PENDING_AUTH_DETAILS, 50, 6, false), CS);
        paAuthIdCode = Cobol.text(Field.alphanumeric(s_PENDING_AUTH_DETAILS, 56, 6, false), CS);
        paAuthRespCode = Cobol.text(Field.alphanumeric(s_PENDING_AUTH_DETAILS, 62, 2, false), CS);
        paAuthRespReason = Cobol.text(Field.alphanumeric(s_PENDING_AUTH_DETAILS, 64, 4, false), CS);
        paMerchantCatagoryCode = Cobol.text(Field.alphanumeric(s_PENDING_AUTH_DETAILS, 88, 4, false), CS);
        paAcqrCountryCode = Cobol.text(Field.alphanumeric(s_PENDING_AUTH_DETAILS, 92, 3, false), CS);
        paMerchantId = Cobol.text(Field.alphanumeric(s_PENDING_AUTH_DETAILS, 97, 15, false), CS);
        paMerchantName = Cobol.text(Field.alphanumeric(s_PENDING_AUTH_DETAILS, 112, 22, false), CS);
        paMerchantCity = Cobol.text(Field.alphanumeric(s_PENDING_AUTH_DETAILS, 134, 13, false), CS);
        paMerchantState = Cobol.text(Field.alphanumeric(s_PENDING_AUTH_DETAILS, 147, 2, false), CS);
        paMerchantZip = Cobol.text(Field.alphanumeric(s_PENDING_AUTH_DETAILS, 149, 9, false), CS);
        paTransactionId = Cobol.text(Field.alphanumeric(s_PENDING_AUTH_DETAILS, 158, 15, false), CS);
        paMatchStatus = Cobol.text(Field.alphanumeric(s_PENDING_AUTH_DETAILS, 173, 1, false), CS);
        paAuthFraud = Cobol.text(Field.alphanumeric(s_PENDING_AUTH_DETAILS, 174, 1, false), CS);
        paFraudRptDate = Cobol.text(Field.alphanumeric(s_PENDING_AUTH_DETAILS, 175, 8, false), CS);
    }

    /** ROOT-QUAL-SSA's bytes, its typed fields written into them first. */
    private Field pack_rootQualSsa() {
        Cobol.putText(Field.alphanumeric(s_ROOT_QUAL_SSA, 0, 8, false), qualSsaSegName, CS);
        Cobol.putText(Field.alphanumeric(s_ROOT_QUAL_SSA, 9, 8, false), qualSsaKeyField, CS);
        Cobol.putText(Field.alphanumeric(s_ROOT_QUAL_SSA, 17, 2, false), qualSsaRelOper, CS);
        return rootQualSsa;
    }

    /** ROOT-QUAL-SSA's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_rootQualSsa() {
        qualSsaSegName = Cobol.text(Field.alphanumeric(s_ROOT_QUAL_SSA, 0, 8, false), CS);
        qualSsaKeyField = Cobol.text(Field.alphanumeric(s_ROOT_QUAL_SSA, 9, 8, false), CS);
        qualSsaRelOper = Cobol.text(Field.alphanumeric(s_ROOT_QUAL_SSA, 17, 2, false), CS);
    }


    private DetFiles.DetFile INFILE1;
    private DetFiles.DetFile INFILE2;

    private final DatasetResolver datasets;
    private final CobolFiles files;
    private final MainframeClock clock;

    public PaudblodService(DatasetResolver datasets, CobolFiles files, MainframeClock clock) {
        this.datasets = datasets;
        this.files = files;
        this.clock = clock;
    }

    /** WORKING-STORAGE (and every storage) as its VALUE clauses set it: each entry point starts from here. */
    private void initialState() {
        System.arraycopy(IMAGE_s_INFIL1_REC, 0, s_INFIL1_REC.bytes, 0, IMAGE_s_INFIL1_REC.length);
        System.arraycopy(IMAGE_s_INFIL2_REC, 0, s_INFIL2_REC.bytes, 0, IMAGE_s_INFIL2_REC.length);
        System.arraycopy(IMAGE_s_WS_VARIABLES, 0, s_WS_VARIABLES.bytes, 0, IMAGE_s_WS_VARIABLES.length);
        System.arraycopy(IMAGE_s_WS_IMS_VARIABLES, 0, s_WS_IMS_VARIABLES.bytes, 0, IMAGE_s_WS_IMS_VARIABLES.length);
        System.arraycopy(IMAGE_s_ROOT_QUAL_SSA, 0, s_ROOT_QUAL_SSA.bytes, 0, IMAGE_s_ROOT_QUAL_SSA.length);
        System.arraycopy(IMAGE_s_ROOT_UNQUAL_SSA, 0, s_ROOT_UNQUAL_SSA.bytes, 0, IMAGE_s_ROOT_UNQUAL_SSA.length);
        System.arraycopy(IMAGE_s_CHILD_UNQUAL_SSA, 0, s_CHILD_UNQUAL_SSA.bytes, 0, IMAGE_s_CHILD_UNQUAL_SSA.length);
        System.arraycopy(IMAGE_s_PRM_INFO, 0, s_PRM_INFO.bytes, 0, IMAGE_s_PRM_INFO.length);
        System.arraycopy(IMAGE_s_FUNC_CODES, 0, s_FUNC_CODES.bytes, 0, IMAGE_s_FUNC_CODES.length);
        System.arraycopy(IMAGE_s_PENDING_AUTH_SUMMARY, 0, s_PENDING_AUTH_SUMMARY.bytes, 0, IMAGE_s_PENDING_AUTH_SUMMARY.length);
        System.arraycopy(IMAGE_s_PENDING_AUTH_DETAILS, 0, s_PENDING_AUTH_DETAILS.bytes, 0, IMAGE_s_PENDING_AUTH_DETAILS.length);
        System.arraycopy(IMAGE_s_IO_PCB_MASK, 0, s_IO_PCB_MASK.bytes, 0, IMAGE_s_IO_PCB_MASK.length);
        System.arraycopy(IMAGE_s_PAUTBPCB, 0, s_PAUTBPCB.bytes, 0, IMAGE_s_PAUTBPCB.length);
        System.arraycopy(IMAGE_s_GG_RETURN_CODE, 0, s_GG_RETURN_CODE.bytes, 0, IMAGE_s_GG_RETURN_CODE.length);
        wsPgmname = "IMSUNLOD";
        wsAuthDate = new BigDecimal("0");
        wsExpiryDays = 0L;
        wsDayDiff = 0L;
        idx = 0L;
        wsCurrAppId = new BigDecimal("0");
        wsNoChkp = new BigDecimal("0");
        wsAuthSmryProcCnt = new BigDecimal("0");
        wsTotRecWritten = 0L;
        wsNoSumryRead = 0L;
        wsNoSumryDeleted = 0L;
        wsNoDtlRead = 0L;
        wsNoDtlDeleted = 0L;
        wsErrFlg = "N";
        wsEndOfAuthdbFlag = "N";
        wsMoreAuthsFlag = "N";
        wsEndOfInfile1 = " ";
        wsEndOfInfile2 = " ";
        wsInfileStatus = "  ";
        endRootSegFile = " ";
        endChildSegFile = " ";
        wsCustidStatus = "  ";
        wkChkptIdCtr = new BigDecimal("0");
        imsReturnCode = "  ";
        wsImsPsbSchdFlg = " ";
        qualSsaSegName = "PAUTSUM0";
        qualSsaKeyField = "ACCNTID ";
        qualSsaRelOper = "EQ";
        pExpiryDays = new BigDecimal("0");
        pChkpFreq = "     ";
        pChkpDisFreq = "     ";
        pDebugFlag = " ";
        funcGhu = "GHU ";
        funcGn = "GN  ";
        funcGhn = "GHN ";
        funcGnp = "GNP ";
        funcGhnp = "GHNP";
        funcRepl = "REPL";
        funcDlet = "DLET";
        parmcount = 4L;
        paAuthStatus = " ";
        paApprovedAuthCnt = 0L;
        paDeclinedAuthCnt = 0L;
        paAuthOrigDate = "      ";
        paAuthOrigTime = "      ";
        paCardNum = "                ";
        paAuthType = "    ";
        paCardExpiryDate = "    ";
        paMessageType = "      ";
        paMessageSource = "      ";
        paAuthIdCode = "      ";
        paAuthRespCode = "  ";
        paAuthRespReason = "    ";
        paMerchantCatagoryCode = "    ";
        paAcqrCountryCode = "   ";
        paMerchantId = "               ";
        paMerchantName = "                      ";
        paMerchantCity = "             ";
        paMerchantState = "  ";
        paMerchantZip = "         ";
        paTransactionId = "               ";
        paMatchStatus = " ";
        paAuthFraud = " ";
        paFraudRptDate = "        ";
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


    private static Dd dd(List<Dd> dds, String name) {
        return dds.stream().filter(d -> name.equals(d.name())).findFirst().orElse(null);
    }

    /** The batch entry. */
    public int runBatch(List<Dd> dds, String parm) {
        boolean truncBefore = Cobol.swapTruncBinary(true);  // TRUNC(STD)
        boolean comp5Before = Cobol.swapZosComp5(true);  // COMP-5 as z/OS holds it (big-endian)
        boolean pfdBefore = Cobol.swapNumprocPfd(false);  // NUMPROC(NOPFD)
        try {
            initialState();
            DetDli.enterBmp(ioPcbMask, pautbpcb);
            INFILE1 = new DetFiles.Sequential(files, "INFILE1", () -> datasets.path(dd(dds, "INFILE1")), s_INFIL1_REC, 0, 100);
            INFILE2 = new DetFiles.Sequential(files, "INFILE2", () -> datasets.path(dd(dds, "INFILE2")), s_INFIL2_REC, 0, 206);
            try {
                runAll();
            } catch (Goback g) {
                // the program ended
            }
            DetDli.leave();  // the step ended: its databases, as it left them
            return Cobol.num(ggReturnCode, CS).intValue();
        } finally {
            Cobol.swapZosComp5(comp5Before);
            Cobol.swapTruncBinary(truncBefore);
            Cobol.swapNumprocPfd(pfdBefore);
        }
    }

    /** The PROCEDURE DIVISION: its paragraphs in order (each falls into the next). */
    private void runAll() {
        mainPara();
        p1000Initialize();
        p2000ReadRootSegFile();
        p2100InsertRootSeg();
        p3000ReadChildSegFile();
        p3100InsertChildSeg();
        p3200InsertImsCall();
        p4000FileClose();
        p9999Abend();
    }

    /** MAIN-PARA. */
    private void mainPara() {
        // ENTRY 'DLITCBL' USING PAUTBPCB
        // DISPLAY 'STARTING PAUDBLOD'
        Sysout.display("STARTING PAUDBLOD");
        // PERFORM 1000-INITIALIZE THRU 1000-EXIT
        p1000Initialize();
        // PERFORM 2000-READ-ROOT-SEG-FILE THRU 2000-EXIT UNTIL END-ROOT-SEG-FILE = 'Y'
        while (!(endRootSegFile.equals("Y"))) {
            p2000ReadRootSegFile();
        }
        // PERFORM 3000-READ-CHILD-SEG-FILE THRU 3000-EXIT UNTIL END-CHILD-SEG-FILE = 'Y'
        while (!(endChildSegFile.equals("Y"))) {
            p3000ReadChildSegFile();
        }
        // PERFORM 4000-FILE-CLOSE THRU 4000-EXIT
        p4000FileClose();
        // GOBACK
        if (true) throw new Goback();
    }

    /** 1000-INITIALIZE. */
    private void p1000Initialize() {
        // ACCEPT CURRENT-DATE FROM DATE
        Cobol.move(Accept.from(clock.currentDate(), "DATE"), currentDate, CS);
        // ACCEPT CURRENT-YYDDD FROM DAY
        Cobol.move(Accept.from(clock.currentDate(), "DAY"), currentYyddd, CS);
        // DISPLAY '*-------------------------------------*'
        Sysout.display("*-------------------------------------*");
        // DISPLAY 'TODAYS DATE :' CURRENT-DATE
        Sysout.display("TODAYS DATE            :", Cobol.displayText(currentDate, CS));
        // DISPLAY ' '
        Sysout.display(" ");
        // OPEN INPUT INFILE1
        String st1 = INFILE1.open("INPUT");
        Cobol.move(st1, wsInfil1Status, CS);
        // IF WS-INFIL1-STATUS = SPACES OR '00'
        if ((Cobol.compareFigurative(wsInfil1Status, Figurative.SPACES, CS) == 0 || Cobol.compare(wsInfil1Status, "00", CS) == 0)) {
            // CONTINUE
        } else {
            // DISPLAY 'ERROR IN OPENING INFILE1:' WS-INFIL1-STATUS
            Sysout.display("ERROR IN OPENING INFILE1:", Cobol.displayText(wsInfil1Status, CS));
            // PERFORM 9999-ABEND
            p9999Abend();
        }
        // OPEN INPUT INFILE2
        String st2 = INFILE2.open("INPUT");
        Cobol.move(st2, wsInfil2Status, CS);
        // IF WS-INFIL2-STATUS = SPACES OR '00'
        if ((Cobol.compareFigurative(wsInfil2Status, Figurative.SPACES, CS) == 0 || Cobol.compare(wsInfil2Status, "00", CS) == 0)) {
            // CONTINUE
        } else {
            // DISPLAY 'ERROR IN OPENING INFILE2:' WS-INFIL2-STATUS
            Sysout.display("ERROR IN OPENING INFILE2:", Cobol.displayText(wsInfil2Status, CS));
            // PERFORM 9999-ABEND
            p9999Abend();
        }
    }

    /** 1000-EXIT. */
    private void p1000Exit() {
        // EXIT
    }

    /** 2000-READ-ROOT-SEG-FILE. */
    private void p2000ReadRootSegFile() {
        // READ INFILE1
        String st3 = INFILE1.readNext();
        Cobol.move(st3, wsInfil1Status, CS);
        // IF WS-INFIL1-STATUS = SPACES OR '00'
        if ((Cobol.compareFigurative(wsInfil1Status, Figurative.SPACES, CS) == 0 || Cobol.compare(wsInfil1Status, "00", CS) == 0)) {
            // MOVE INFIL1-REC TO PENDING-AUTH-SUMMARY
            pack_pendingAuthSummary();
            Cobol.move(infil1Rec, pendingAuthSummary, CS);
            unpack_pendingAuthSummary();
            // PERFORM 2100-INSERT-ROOT-SEG THRU 2100-EXIT
            p2100InsertRootSeg();
        } else {
            // ELSE IF WS-INFIL1-STATUS = '10'
            if (Cobol.compare(wsInfil1Status, "10", CS) == 0) {
                // MOVE 'Y' TO END-ROOT-SEG-FILE
                endRootSegFile = "Y";
            } else {
                // DISPLAY 'ERROR READING ROOT SEG INFILE'
                Sysout.display("ERROR READING ROOT SEG INFILE");
            }
        }
    }

    /** 2000-EXIT. */
    private void p2000Exit() {
        // EXIT
    }

    /** 2100-INSERT-ROOT-SEG. */
    private void p2100InsertRootSeg() {
        // CALL 'CBLTDLI' USING FUNC-ISRT PAUTBPCB PENDING-AUTH-SUMMARY ROOT-UNQUAL-SSA
        pack_pendingAuthSummary();
        DetDli.call(funcIsrt, pautbpcb, pendingAuthSummary, rootUnqualSsa);
        Cobol.store(ggReturnCode, BigDecimal.ZERO, false, CS);
        unpack_pendingAuthSummary();
        // DISPLAY ' *******************************'
        Sysout.display(" *******************************");
        // DISPLAY ' *******************************'
        Sysout.display(" *******************************");
        // IF PAUT-PCB-STATUS = SPACES
        if (Cobol.compareFigurative(pautPcbStatus, Figurative.SPACES, CS) == 0) {
            // DISPLAY 'ROOT INSERT SUCCESS '
            Sysout.display("ROOT INSERT SUCCESS    ");
        }
        // IF PAUT-PCB-STATUS = 'II'
        if (Cobol.compare(pautPcbStatus, "II", CS) == 0) {
            // DISPLAY 'ROOT SEGMENT ALREADY IN DB'
            Sysout.display("ROOT SEGMENT ALREADY IN DB");
        }
        // IF PAUT-PCB-STATUS NOT EQUAL TO SPACES AND 'II'
        if ((!(Cobol.compareFigurative(pautPcbStatus, Figurative.SPACES, CS) == 0) && !(Cobol.compare(pautPcbStatus, "II", CS) == 0))) {
            // DISPLAY 'ROOT INSERT FAILED :' PAUT-PCB-STATUS
            Sysout.display("ROOT INSERT FAILED  :", Cobol.displayText(pautPcbStatus, CS));
            // PERFORM 9999-ABEND
            p9999Abend();
        }
    }

    /** 2100-EXIT. */
    private void p2100Exit() {
        // EXIT
    }

    /** 3000-READ-CHILD-SEG-FILE. */
    private void p3000ReadChildSegFile() {
        // READ INFILE2
        String st4 = INFILE2.readNext();
        Cobol.move(st4, wsInfil2Status, CS);
        // IF WS-INFIL2-STATUS = SPACES OR '00'
        if ((Cobol.compareFigurative(wsInfil2Status, Figurative.SPACES, CS) == 0 || Cobol.compare(wsInfil2Status, "00", CS) == 0)) {
            // IF ROOT-SEG-KEY IS NUMERIC
            if (Cobol.isNumeric(rootSegKey, CS)) {
                // MOVE ROOT-SEG-KEY TO QUAL-SSA-KEY-VALUE
                Cobol.move(rootSegKey, qualSsaKeyValue, CS);
                // MOVE CHILD-SEG-REC TO PENDING-AUTH-DETAILS
                pack_pendingAuthDetails();
                Cobol.move(childSegRec, pendingAuthDetails, CS);
                unpack_pendingAuthDetails();
                // PERFORM 3100-INSERT-CHILD-SEG THRU 3100-EXIT
                p3100InsertChildSeg();
            }
        } else {
            // ELSE IF WS-INFIL2-STATUS = '10'
            if (Cobol.compare(wsInfil2Status, "10", CS) == 0) {
                // MOVE 'Y' TO END-CHILD-SEG-FILE
                endChildSegFile = "Y";
            } else {
                // DISPLAY 'ERROR READING CHILD SEG INFILE'
                Sysout.display("ERROR READING CHILD SEG INFILE");
            }
        }
    }

    /** 3000-EXIT. */
    private void p3000Exit() {
        // EXIT
    }

    /** 3100-INSERT-CHILD-SEG. */
    private void p3100InsertChildSeg() {
        // INITIALIZE PAUT-PCB-STATUS
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(pautPcbStatus.storage(), pautPcbStatus.offset() + 0, 2, false), CS);
        // CALL 'CBLTDLI' USING FUNC-GU PAUTBPCB PENDING-AUTH-SUMMARY ROOT-QUAL-SSA
        pack_pendingAuthSummary();
        pack_rootQualSsa();
        DetDli.call(funcGu, pautbpcb, pendingAuthSummary, rootQualSsa);
        Cobol.store(ggReturnCode, BigDecimal.ZERO, false, CS);
        unpack_pendingAuthSummary();
        unpack_rootQualSsa();
        // DISPLAY '***************************'
        Sysout.display("***************************");
        // DISPLAY '***************************'
        Sysout.display("***************************");
        // IF PAUT-PCB-STATUS = SPACES
        if (Cobol.compareFigurative(pautPcbStatus, Figurative.SPACES, CS) == 0) {
            // DISPLAY 'GU CALL TO ROOT SEG SUCCESS'
            Sysout.display("GU CALL TO ROOT SEG SUCCESS");
            // PERFORM 3200-INSERT-IMS-CALL THRU 3200-EXIT
            p3200InsertImsCall();
            // IF PAUT-PCB-STATUS NOT EQUAL TO SPACES AND 'II'
            if ((!(Cobol.compareFigurative(pautPcbStatus, Figurative.SPACES, CS) == 0) && !(Cobol.compare(pautPcbStatus, "II", CS) == 0))) {
                // DISPLAY 'ROOT GU CALL FAIL:' PAUT-PCB-STATUS
                Sysout.display("ROOT GU CALL FAIL:", Cobol.displayText(pautPcbStatus, CS));
                // DISPLAY 'KFB AREA IN CHILD:' PAUT-KEYFB
                Sysout.display("KFB AREA IN CHILD:", Cobol.displayText(pautKeyfb, CS));
                // PERFORM 9999-ABEND
                p9999Abend();
            }
        }
    }

    /** 3100-EXIT. */
    private void p3100Exit() {
        // EXIT
    }

    /** 3200-INSERT-IMS-CALL. */
    private void p3200InsertImsCall() {
        // CALL 'CBLTDLI' USING FUNC-ISRT PAUTBPCB PENDING-AUTH-DETAILS CHILD-UNQUAL-SSA
        pack_pendingAuthDetails();
        DetDli.call(funcIsrt, pautbpcb, pendingAuthDetails, childUnqualSsa);
        Cobol.store(ggReturnCode, BigDecimal.ZERO, false, CS);
        unpack_pendingAuthDetails();
        // IF PAUT-PCB-STATUS = SPACES
        if (Cobol.compareFigurative(pautPcbStatus, Figurative.SPACES, CS) == 0) {
            // DISPLAY 'CHILD SEGMENT INSERTED SUCCESS'
            Sysout.display("CHILD SEGMENT INSERTED SUCCESS");
        }
        // IF PAUT-PCB-STATUS = 'II'
        if (Cobol.compare(pautPcbStatus, "II", CS) == 0) {
            // DISPLAY 'CHILD SEGMENT ALREADY IN DB'
            Sysout.display("CHILD SEGMENT ALREADY IN DB");
        }
        // IF PAUT-PCB-STATUS NOT EQUAL TO SPACES AND 'II'
        if ((!(Cobol.compareFigurative(pautPcbStatus, Figurative.SPACES, CS) == 0) && !(Cobol.compare(pautPcbStatus, "II", CS) == 0))) {
            // DISPLAY 'INSERT CALL FAIL FOR CHILD:' PAUT-PCB-STATUS
            Sysout.display("INSERT CALL FAIL FOR CHILD:", Cobol.displayText(pautPcbStatus, CS));
            // DISPLAY 'KFB AREA IN CHILD:' PAUT-KEYFB
            Sysout.display("KFB AREA IN CHILD:", Cobol.displayText(pautKeyfb, CS));
            // PERFORM 9999-ABEND
            p9999Abend();
        }
    }

    /** 3200-EXIT. */
    private void p3200Exit() {
        // EXIT
    }

    /** 4000-FILE-CLOSE. */
    private void p4000FileClose() {
        // DISPLAY 'CLOSING THE FILE'
        Sysout.display("CLOSING THE FILE");
        // CLOSE INFILE1
        String st5 = INFILE1.close();
        Cobol.move(st5, wsInfil1Status, CS);
        // IF WS-INFIL1-STATUS = SPACES OR '00'
        if ((Cobol.compareFigurative(wsInfil1Status, Figurative.SPACES, CS) == 0 || Cobol.compare(wsInfil1Status, "00", CS) == 0)) {
            // CONTINUE
        } else {
            // DISPLAY 'ERROR IN CLOSING 1ST FILE:'WS-INFIL1-STATUS
            Sysout.display("ERROR IN CLOSING 1ST FILE:", Cobol.displayText(wsInfil1Status, CS));
        }
        // CLOSE INFILE2
        String st6 = INFILE2.close();
        Cobol.move(st6, wsInfil2Status, CS);
        // IF WS-INFIL2-STATUS = SPACES OR '00'
        if ((Cobol.compareFigurative(wsInfil2Status, Figurative.SPACES, CS) == 0 || Cobol.compare(wsInfil2Status, "00", CS) == 0)) {
            // CONTINUE
        } else {
            // DISPLAY 'ERROR IN CLOSING 2ND FILE:'WS-INFIL2-STATUS
            Sysout.display("ERROR IN CLOSING 2ND FILE:", Cobol.displayText(wsInfil2Status, CS));
        }
    }

    /** 4000-EXIT. */
    private void p4000Exit() {
        // EXIT
    }

    /** 9999-ABEND. */
    private void p9999Abend() {
        // DISPLAY 'IMS LOAD ABENDING ...'
        Sysout.display("IMS LOAD ABENDING ...");
        // MOVE 16 TO RETURN-CODE
        Cobol.move(D16, ggReturnCode, CS);
        // GOBACK
        if (true) throw new Goback();
    }

    /** 9999-EXIT. */
    private void p9999Exit() {
        // EXIT
    }

}
