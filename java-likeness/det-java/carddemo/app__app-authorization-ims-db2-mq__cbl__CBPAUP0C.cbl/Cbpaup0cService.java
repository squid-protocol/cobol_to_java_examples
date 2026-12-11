// gitgalaxy-det-port: COBOL CBPAUP0C (CBPAUP0C.cbl), translated by rule, statement for statement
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
 * CBPAUP0C: a deterministic port (gitgalaxy/tools/cobol_to_java/det). Storage is the program's own bytes;
 * each statement is the runtime's (cobolrt) rule for it; untranslated statements throw Hole.
 * Statements: 110, translated 110, holes 0.
 */
@Service
public class Cbpaup0cService extends DetProgram implements Cbpaup0cServicePort {

    private static final Charset CS = Cobol.recordCharset(CobolRecords.charset());
    public static final String COBOLRT_VERSION = "0.1.0";
    public static final CobolProfile PROFILE = new CobolProfile(CobolProfile.TruncMode.STD, CobolProfile.NumprocMode.NOPFD, CobolProfile.ArithMode.COMPAT, false, false, false, "IBM037", CobolProfile.ZonedataMode.PFD);
    private static final BigDecimal D0 = new BigDecimal("0");
    private static final BigDecimal D5 = new BigDecimal("5");
    private static final BigDecimal D1 = new BigDecimal("1");
    private static final BigDecimal D99999 = new BigDecimal("99999");
    private static final BigDecimal D16 = new BigDecimal("16");

    private static final byte[] IMAGE_s_WS_VARIABLES = Base64.getDecoder().decode(String.join("",
            "Q0JQQVVQMEMwMDAwMDAwMDAwMDAwMDAwAAAAAAAAMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwAAAAAAAAAAAAAAAAAAAAAAAAAABOTk5OICAgIFJNQUQwMDAw"));
    private static final byte[] IMAGE_s_WS_IMS_VARIABLES = Base64.getDecoder().decode(String.join("",
            "UFNCUEFVVEIAAiAgIA=="));
    private static final byte[] IMAGE_s_PRM_INFO = Base64.getDecoder().decode(String.join("",
            "MDAgICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_PENDING_AUTH_SUMMARY = Base64.getDecoder().decode(String.join("",
            "AAAAAAAMMDAwMDAwMDAwICAgICAgICAgICAAAAAAAAwAAAAAAAwAAAAAAAwAAAAAAAwAAAAAAAAAAAAMAAAAAAAMICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_PENDING_AUTH_DETAILS = Base64.getDecoder().decode(String.join("",
            "AAAMAAAAAAwgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAwMDAwMDAAAAAAAAAMAAAAAAAADCAgICAgICAwMCAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_IO_PCB_MASK = Base64.getDecoder().decode(String.join("",
            "IA=="));
    private static final byte[] IMAGE_s_PGM_PCB_MASK = Base64.getDecoder().decode(String.join("",
            "IA=="));
    private static final byte[] IMAGE_s_GG_RETURN_CODE = Base64.getDecoder().decode(String.join("",
            "AAA="));
    private static final byte[] IMAGE_s_DIB = Base64.getDecoder().decode(String.join("",
            "ICAgIA=="));
    private final Storage s_WS_VARIABLES = new Storage(IMAGE_s_WS_VARIABLES.length);
    private final Storage s_WS_IMS_VARIABLES = new Storage(IMAGE_s_WS_IMS_VARIABLES.length);
    private final Storage s_PRM_INFO = new Storage(IMAGE_s_PRM_INFO.length);
    private final Storage s_PENDING_AUTH_SUMMARY = new Storage(IMAGE_s_PENDING_AUTH_SUMMARY.length);
    private final Storage s_PENDING_AUTH_DETAILS = new Storage(IMAGE_s_PENDING_AUTH_DETAILS.length);
    private final Storage s_IO_PCB_MASK = new Storage(IMAGE_s_IO_PCB_MASK.length);
    private final Storage s_PGM_PCB_MASK = new Storage(IMAGE_s_PGM_PCB_MASK.length);
    private final Storage s_GG_RETURN_CODE = new Storage(IMAGE_s_GG_RETURN_CODE.length);
    private final Storage s_DIB = new Storage(IMAGE_s_DIB.length);

    private final Field wsVariables = Field.group(s_WS_VARIABLES, 0, 93);
    private final Field currentDate = Field.zoned(s_WS_VARIABLES, 8, 6, 0, false, false, false);
    private final Field currentYyddd = Field.zoned(s_WS_VARIABLES, 14, 5, 0, false, false, false);
    private final Field wsExpiryDays = Field.binary(s_WS_VARIABLES, 24, 4, 0, true, false);
    private final Field wsCurrAppId = Field.zoned(s_WS_VARIABLES, 30, 11, 0, false, false, false);
    private final Field wsNoChkp = Field.zoned(s_WS_VARIABLES, 41, 8, 0, false, false, false);
    private final Field wsAuthSmryProcCnt = Field.zoned(s_WS_VARIABLES, 49, 8, 0, false, false, false);
    private final Field wsNoSumryRead = Field.binary(s_WS_VARIABLES, 61, 8, 0, true, false);
    private final Field wsNoSumryDeleted = Field.binary(s_WS_VARIABLES, 65, 8, 0, true, false);
    private final Field wsNoDtlRead = Field.binary(s_WS_VARIABLES, 69, 8, 0, true, false);
    private final Field wsNoDtlDeleted = Field.binary(s_WS_VARIABLES, 73, 8, 0, true, false);
    private final Field wkChkptId = Field.group(s_WS_VARIABLES, 85, 8);
    private final Field filler24 = Field.alphanumeric(s_WS_VARIABLES, 85, 4, false);
    private final Field wkChkptIdCtr = Field.zoned(s_WS_VARIABLES, 89, 4, 0, false, false, false);
    private final Field wsImsVariables = Field.group(s_WS_IMS_VARIABLES, 0, 13);
    private final Field pcbOffset = Field.group(s_WS_IMS_VARIABLES, 8, 2);
    private final Field prmInfo = Field.group(s_PRM_INFO, 0, 17);
    private final Field pExpiryDays = Field.zoned(s_PRM_INFO, 0, 2, 0, false, false, false);
    private final Field filler34 = Field.alphanumeric(s_PRM_INFO, 2, 1, false);
    private final Field pChkpFreq = Field.alphanumeric(s_PRM_INFO, 3, 5, false);
    private final Field filler36 = Field.alphanumeric(s_PRM_INFO, 8, 1, false);
    private final Field pChkpDisFreq = Field.alphanumeric(s_PRM_INFO, 9, 5, false);
    private final Field filler38 = Field.alphanumeric(s_PRM_INFO, 14, 1, false);
    private final Field filler40 = Field.alphanumeric(s_PRM_INFO, 16, 1, false);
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
    private final Field filler54 = Field.alphanumeric(s_PENDING_AUTH_SUMMARY, 66, 34, false);
    private final Field pendingAuthDetails = Field.group(s_PENDING_AUTH_DETAILS, 0, 200);
    private final Field paAuthorizationKey = Field.group(s_PENDING_AUTH_DETAILS, 0, 8);
    private final Field paAuthDate9c = Field.packed(s_PENDING_AUTH_DETAILS, 0, 5, 0, true);
    private final Field paAuthTime9c = Field.packed(s_PENDING_AUTH_DETAILS, 3, 9, 0, true);
    private final Field paProcessingCode = Field.zoned(s_PENDING_AUTH_DETAILS, 68, 6, 0, false, false, false);
    private final Field paTransactionAmt = Field.packed(s_PENDING_AUTH_DETAILS, 74, 12, 2, true);
    private final Field paApprovedAmt = Field.packed(s_PENDING_AUTH_DETAILS, 81, 12, 2, true);
    private final Field paPosEntryMode = Field.zoned(s_PENDING_AUTH_DETAILS, 95, 2, 0, false, false, false);
    private final Field filler84 = Field.alphanumeric(s_PENDING_AUTH_DETAILS, 183, 17, false);
    private final Field ioPcbMask = Field.alphanumeric(s_IO_PCB_MASK, 0, 1, false);
    private final Field pgmPcbMask = Field.alphanumeric(s_PGM_PCB_MASK, 0, 1, false);
    private final Field ggReturnCode = Field.binary(s_GG_RETURN_CODE, 0, 4, 0, true, false);
    private final Field dib = Field.group(s_DIB, 0, 4);
    private final Field filler89 = Field.alphanumeric(s_DIB, 0, 2, false);
    private final Field dibstat = Field.alphanumeric(s_DIB, 2, 2, false);
    private String wsPgmname;  // WS-PGMNAME PIC X(08)
    private long idx;  // IDX PIC S9(4) BINARY
    private long wsTotRecWritten;  // WS-TOT-REC-WRITTEN PIC S9(8) BINARY
    private String wsErrFlg;  // WS-ERR-FLG PIC X(01)
    private String wsEndOfAuthdbFlag;  // WS-END-OF-AUTHDB-FLAG PIC X(01)
    private String wsMoreAuthsFlag;  // WS-MORE-AUTHS-FLAG PIC X(01)
    private String wsQualifyDeleteFlag;  // WS-QUALIFY-DELETE-FLAG PIC X(01)
    private String wsInfileStatus;  // WS-INFILE-STATUS PIC X(02)
    private String wsCustidStatus;  // WS-CUSTID-STATUS PIC X(02)
    private String psbName;  // PSB-NAME PIC X(8)
    private long pautPcbNum;  // PAUT-PCB-NUM PIC S9(4) BINARY
    private String imsReturnCode;  // IMS-RETURN-CODE PIC X(02)
    private String wsImsPsbSchdFlg;  // WS-IMS-PSB-SCHD-FLG PIC X(1)
    private String pDebugFlag;  // P-DEBUG-FLAG PIC X(01)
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
    /** PRM-INFO's bytes, its typed fields written into them first. */
    private Field pack_prmInfo() {
        Cobol.putText(Field.alphanumeric(s_PRM_INFO, 15, 1, false), pDebugFlag, CS);
        return prmInfo;
    }

    /** PRM-INFO's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_prmInfo() {
        pDebugFlag = Cobol.text(Field.alphanumeric(s_PRM_INFO, 15, 1, false), CS);
    }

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



    private final DatasetResolver datasets;
    private final CobolFiles files;
    private final MainframeClock clock;

    public Cbpaup0cService(DatasetResolver datasets, CobolFiles files, MainframeClock clock) {
        this.datasets = datasets;
        this.files = files;
        this.clock = clock;
    }

    /** WORKING-STORAGE (and every storage) as its VALUE clauses set it: each entry point starts from here. */
    private void initialState() {
        System.arraycopy(IMAGE_s_WS_VARIABLES, 0, s_WS_VARIABLES.bytes, 0, IMAGE_s_WS_VARIABLES.length);
        System.arraycopy(IMAGE_s_WS_IMS_VARIABLES, 0, s_WS_IMS_VARIABLES.bytes, 0, IMAGE_s_WS_IMS_VARIABLES.length);
        System.arraycopy(IMAGE_s_PRM_INFO, 0, s_PRM_INFO.bytes, 0, IMAGE_s_PRM_INFO.length);
        System.arraycopy(IMAGE_s_PENDING_AUTH_SUMMARY, 0, s_PENDING_AUTH_SUMMARY.bytes, 0, IMAGE_s_PENDING_AUTH_SUMMARY.length);
        System.arraycopy(IMAGE_s_PENDING_AUTH_DETAILS, 0, s_PENDING_AUTH_DETAILS.bytes, 0, IMAGE_s_PENDING_AUTH_DETAILS.length);
        System.arraycopy(IMAGE_s_IO_PCB_MASK, 0, s_IO_PCB_MASK.bytes, 0, IMAGE_s_IO_PCB_MASK.length);
        System.arraycopy(IMAGE_s_PGM_PCB_MASK, 0, s_PGM_PCB_MASK.bytes, 0, IMAGE_s_PGM_PCB_MASK.length);
        System.arraycopy(IMAGE_s_GG_RETURN_CODE, 0, s_GG_RETURN_CODE.bytes, 0, IMAGE_s_GG_RETURN_CODE.length);
        System.arraycopy(IMAGE_s_DIB, 0, s_DIB.bytes, 0, IMAGE_s_DIB.length);
        wsPgmname = "CBPAUP0C";
        idx = 0L;
        wsTotRecWritten = 0L;
        wsErrFlg = "N";
        wsEndOfAuthdbFlag = "N";
        wsMoreAuthsFlag = "N";
        wsQualifyDeleteFlag = "N";
        wsInfileStatus = "  ";
        wsCustidStatus = "  ";
        psbName = "PSBPAUTB";
        pautPcbNum = 2L;
        imsReturnCode = "  ";
        wsImsPsbSchdFlg = " ";
        pDebugFlag = " ";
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
        boolean pfdBefore = Cobol.swapNumprocPfd(false);  // NUMPROC(NOPFD)
        try {
            initialState();
            DetDli.enterBmp(ioPcbMask, pgmPcbMask);
            try {
                runAll();
            } catch (Goback g) {
                // the program ended
            }
            DetDli.leave();  // the step ended: its databases, as it left them
            return Cobol.num(ggReturnCode, CS).intValue();
        } finally {
            Cobol.swapTruncBinary(truncBefore);
            Cobol.swapNumprocPfd(pfdBefore);
        }
    }

    /** The PROCEDURE DIVISION: its paragraphs in order (each falls into the next). */
    private void runAll() {
        mainPara();
        p1000Initialize();
        p2000FindNextAuthSummary();
        p3000FindNextAuthDtl();
        p4000CheckIfExpired(paAuthRespCode);
        p5000DeleteAuthDtl();
        p6000DeleteAuthSummary();
        p9000TakeCheckpoint();
        p9999Abend();
    }

    /** MAIN-PARA. */
    private void mainPara() {
        // PERFORM 1000-INITIALIZE THRU 1000-EXIT
        p1000Initialize();
        // PERFORM 2000-FIND-NEXT-AUTH-SUMMARY THRU 2000-EXIT
        p2000FindNextAuthSummary();
        // PERFORM UNTIL ERR-FLG-ON OR END-OF-AUTHDB
        while (!((isErrFlgOn() || isEndOfAuthdb()))) {
            // PERFORM 3000-FIND-NEXT-AUTH-DTL THRU 3000-EXIT
            p3000FindNextAuthDtl();
            // PERFORM UNTIL NO-MORE-AUTHS
            while (!(isNoMoreAuths())) {
                // PERFORM 4000-CHECK-IF-EXPIRED THRU 4000-EXIT
                p4000CheckIfExpired(paAuthRespCode);
                // IF QUALIFIED-FOR-DELETE
                if (isQualifiedForDelete()) {
                    // PERFORM 5000-DELETE-AUTH-DTL THRU 5000-EXIT
                    p5000DeleteAuthDtl();
                }
                // PERFORM 3000-FIND-NEXT-AUTH-DTL THRU 3000-EXIT
                p3000FindNextAuthDtl();
            }
            // IF PA-APPROVED-AUTH-CNT <= 0 AND PA-APPROVED-AUTH-CNT <= 0
            if ((paApprovedAuthCnt <= 0L && paApprovedAuthCnt <= 0L)) {
                // PERFORM 6000-DELETE-AUTH-SUMMARY THRU 6000-EXIT
                p6000DeleteAuthSummary();
            }
            // IF WS-AUTH-SMRY-PROC-CNT > P-CHKP-FREQ
            if (Cobol.compare(wsAuthSmryProcCnt, pChkpFreq, CS) > 0) {
                // PERFORM 9000-TAKE-CHECKPOINT THRU 9000-EXIT
                p9000TakeCheckpoint();
                // MOVE 0 TO WS-AUTH-SMRY-PROC-CNT
                Cobol.move(D0, wsAuthSmryProcCnt, CS);
            }
            // PERFORM 2000-FIND-NEXT-AUTH-SUMMARY THRU 2000-EXIT
            p2000FindNextAuthSummary();
        }
        // PERFORM 9000-TAKE-CHECKPOINT THRU 9000-EXIT
        p9000TakeCheckpoint();
        // DISPLAY ' '
        Sysout.display(" ");
        // DISPLAY '*-------------------------------------*'
        Sysout.display("*-------------------------------------*");
        // DISPLAY '# TOTAL SUMMARY READ :' WS-NO-SUMRY-READ
        Sysout.display("# TOTAL SUMMARY READ  :", Cobol.displayText(wsNoSumryRead, CS));
        // DISPLAY '# SUMMARY REC DELETED :' WS-NO-SUMRY-DELETED
        Sysout.display("# SUMMARY REC DELETED :", Cobol.displayText(wsNoSumryDeleted, CS));
        // DISPLAY '# TOTAL DETAILS READ :' WS-NO-DTL-READ
        Sysout.display("# TOTAL DETAILS READ  :", Cobol.displayText(wsNoDtlRead, CS));
        // DISPLAY '# DETAILS REC DELETED :' WS-NO-DTL-DELETED
        Sysout.display("# DETAILS REC DELETED :", Cobol.displayText(wsNoDtlDeleted, CS));
        // DISPLAY '*-------------------------------------*'
        Sysout.display("*-------------------------------------*");
        // DISPLAY ' '
        Sysout.display(" ");
        // GOBACK
        if (true) throw new Goback();
    }

    /** 1000-INITIALIZE. */
    private void p1000Initialize() {
        // ACCEPT CURRENT-DATE FROM DATE
        Cobol.move(Accept.from(clock.currentDate(), "DATE"), currentDate, CS);
        // ACCEPT CURRENT-YYDDD FROM DAY
        Cobol.move(Accept.from(clock.currentDate(), "DAY"), currentYyddd, CS);
        // ACCEPT PRM-INFO FROM SYSIN
        pack_prmInfo();
        Accept.sysin(prmInfo, CS);
        unpack_prmInfo();
        // DISPLAY 'STARTING PROGRAM CBPAUP0C::'
        Sysout.display("STARTING PROGRAM CBPAUP0C::");
        // DISPLAY '*-------------------------------------*'
        Sysout.display("*-------------------------------------*");
        // DISPLAY 'CBPAUP0C PARM RECEIVED :' PRM-INFO
        pack_prmInfo();
        Sysout.display("CBPAUP0C PARM RECEIVED :", Cobol.displayText(prmInfo, CS));
        unpack_prmInfo();
        // DISPLAY 'TODAYS DATE :' CURRENT-YYDDD
        Sysout.display("TODAYS DATE            :", Cobol.displayText(currentYyddd, CS));
        // DISPLAY ' '
        Sysout.display(" ");
        // IF P-EXPIRY-DAYS IS NUMERIC
        if (Cobol.isNumeric(pExpiryDays, CS)) {
            // MOVE P-EXPIRY-DAYS TO WS-EXPIRY-DAYS
            Cobol.move(pExpiryDays, wsExpiryDays, CS);
        } else {
            // MOVE 5 TO WS-EXPIRY-DAYS
            Cobol.move(D5, wsExpiryDays, CS);
        }
        // IF P-CHKP-FREQ = SPACES OR 0 OR LOW-VALUES
        if (((Cobol.compareFigurative(pChkpFreq, Figurative.SPACES, CS) == 0 || Cobol.compare(pChkpFreq, "0", CS) == 0) || Cobol.compareFigurative(pChkpFreq, Figurative.LOW_VALUES, CS) == 0)) {
            // MOVE 5 TO P-CHKP-FREQ
            Cobol.move("5", pChkpFreq, CS);
        }
        // IF P-CHKP-DIS-FREQ = SPACES OR 0 OR LOW-VALUES
        if (((Cobol.compareFigurative(pChkpDisFreq, Figurative.SPACES, CS) == 0 || Cobol.compare(pChkpDisFreq, "0", CS) == 0) || Cobol.compareFigurative(pChkpDisFreq, Figurative.LOW_VALUES, CS) == 0)) {
            // MOVE 10 TO P-CHKP-DIS-FREQ
            Cobol.move("10", pChkpDisFreq, CS);
        }
        // IF P-DEBUG-FLAG NOT = 'Y'
        if (!(pDebugFlag.equals("Y"))) {
            // MOVE 'N' TO P-DEBUG-FLAG
            pDebugFlag = "N";
        }
    }

    /** 1000-EXIT. */
    private void p1000Exit() {
        // EXIT
    }

    /** 2000-FIND-NEXT-AUTH-SUMMARY. */
    private void p2000FindNextAuthSummary() {
        // IF DEBUG-ON
        if (isDebugOn()) {
            // DISPLAY 'DEBUG: AUTH SMRY READ : ' WS-NO-SUMRY-READ
            Sysout.display("DEBUG: AUTH SMRY READ : ", Cobol.displayText(wsNoSumryRead, CS));
        }
        // EXEC DLI GN USING PCB(PAUT-PCB-NUM) SEGMENT (PAUTSUM0) INTO (PENDING-AUTH-SUMMARY) END-EXEC
        pack_pendingAuthSummary();
        Cobol.move(com.gitgalaxy.modernized.cobolrt.dli.DetDli.get("GN", BigDecimal.valueOf(pautPcbNum).intValue(), pendingAuthSummary, com.gitgalaxy.modernized.cobolrt.dli.DetDli.ssa("PAUTSUM0")), dibstat, CS);
        unpack_pendingAuthSummary();
        // EVALUATE DIBSTAT
        if ((Cobol.compare(dibstat, "  ", CS) == 0)) {
            // SET NOT-END-OF-AUTHDB TO TRUE
            wsEndOfAuthdbFlag = "N";
            // ADD 1 TO WS-NO-SUMRY-READ
            BigDecimal t1 = D1;
            Cobol.store(wsNoSumryRead, Cobol.receiverNum(wsNoSumryRead, CS).add(t1), false, CS);
            // ADD 1 TO WS-AUTH-SMRY-PROC-CNT
            BigDecimal t3 = D1;
            Cobol.store(wsAuthSmryProcCnt, Cobol.receiverNum(wsAuthSmryProcCnt, CS).add(t3), false, CS);
            // MOVE PA-ACCT-ID TO WS-CURR-APP-ID
            Cobol.move(paAcctId, wsCurrAppId, CS);
        } else if ((Cobol.compare(dibstat, "GB", CS) == 0)) {
            // SET END-OF-AUTHDB TO TRUE
            wsEndOfAuthdbFlag = "Y";
        } else if (true) {
            // DISPLAY 'AUTH SUMMARY READ FAILED :' DIBSTAT
            Sysout.display("AUTH SUMMARY READ FAILED  :", Cobol.displayText(dibstat, CS));
            // DISPLAY 'SUMMARY READ BEFORE ABEND :' WS-NO-SUMRY-READ
            Sysout.display("SUMMARY READ BEFORE ABEND :", Cobol.displayText(wsNoSumryRead, CS));
            // PERFORM 9999-ABEND
            p9999Abend();
        }
    }

    /** 2000-EXIT. */
    private void p2000Exit() {
        // EXIT
    }

    /** 3000-FIND-NEXT-AUTH-DTL. */
    private void p3000FindNextAuthDtl() {
        // IF DEBUG-ON
        if (isDebugOn()) {
            // DISPLAY 'DEBUG: AUTH DTL READ : ' WS-NO-DTL-READ
            Sysout.display("DEBUG: AUTH DTL READ : ", Cobol.displayText(wsNoDtlRead, CS));
        }
        // EXEC DLI GNP USING PCB(PAUT-PCB-NUM) SEGMENT (PAUTDTL1) INTO (PENDING-AUTH-DETAILS) END-EXEC
        pack_pendingAuthDetails();
        Cobol.move(com.gitgalaxy.modernized.cobolrt.dli.DetDli.get("GNP", BigDecimal.valueOf(pautPcbNum).intValue(), pendingAuthDetails, com.gitgalaxy.modernized.cobolrt.dli.DetDli.ssa("PAUTDTL1")), dibstat, CS);
        unpack_pendingAuthDetails();
        // EVALUATE DIBSTAT
        if ((Cobol.compare(dibstat, "  ", CS) == 0)) {
            // SET MORE-AUTHS TO TRUE
            wsMoreAuthsFlag = "Y";
            // ADD 1 TO WS-NO-DTL-READ
            BigDecimal t5 = D1;
            Cobol.store(wsNoDtlRead, Cobol.receiverNum(wsNoDtlRead, CS).add(t5), false, CS);
        } else if ((Cobol.compare(dibstat, "GE", CS) == 0) || (Cobol.compare(dibstat, "GB", CS) == 0)) {
            // SET NO-MORE-AUTHS TO TRUE
            wsMoreAuthsFlag = "N";
        } else if (true) {
            // DISPLAY 'AUTH DETAIL READ FAILED :' DIBSTAT
            Sysout.display("AUTH DETAIL READ FAILED  :", Cobol.displayText(dibstat, CS));
            // DISPLAY 'SUMMARY AUTH APP ID :' PA-ACCT-ID
            Sysout.display("SUMMARY AUTH APP ID      :", Cobol.displayText(paAcctId, CS));
            // DISPLAY 'DETAIL READ BEFORE ABEND :' WS-NO-DTL-READ
            Sysout.display("DETAIL READ BEFORE ABEND :", Cobol.displayText(wsNoDtlRead, CS));
            // PERFORM 9999-ABEND
            p9999Abend();
        }
    }

    /** 3000-EXIT. */
    private void p3000Exit() {
        // EXIT
    }

    /** 4000-CHECK-IF-EXPIRED. */
    private void p4000CheckIfExpired(String paAuthRespCode) {
        // COMPUTE WS-AUTH-DATE = 99999 - PA-AUTH-DATE-9C
        BigDecimal v7 = D99999.subtract(Cobol.num(paAuthDate9c, CS));
        BigDecimal wsAuthDate = Cobol.zoned(v7, 5, 0, false, false, CS);
        // COMPUTE WS-DAY-DIFF = CURRENT-YYDDD - WS-AUTH-DATE
        BigDecimal v8 = Cobol.num(currentYyddd, CS).subtract(wsAuthDate);
        long wsDayDiff = Cobol.binary(v8, 4, true, false, CS);
        // IF WS-DAY-DIFF >= WS-EXPIRY-DAYS
        if (BigDecimal.valueOf(wsDayDiff).compareTo(Cobol.num(wsExpiryDays, CS)) >= 0) {
            // SET QUALIFIED-FOR-DELETE TO TRUE
            wsQualifyDeleteFlag = "Y";
            // IF PA-AUTH-RESP-CODE = '00'
            if (paAuthRespCode.equals("00")) {
                // SUBTRACT 1 FROM PA-APPROVED-AUTH-CNT
                BigDecimal t9 = D1;
                paApprovedAuthCnt = Cobol.binary(BigDecimal.valueOf(paApprovedAuthCnt).subtract(t9), 4, true, false, CS);
                // SUBTRACT PA-APPROVED-AMT FROM PA-APPROVED-AUTH-AMT
                BigDecimal t11 = Cobol.num(paApprovedAmt, CS);
                Cobol.store(paApprovedAuthAmt, Cobol.receiverNum(paApprovedAuthAmt, CS).subtract(t11), false, CS);
            } else {
                // SUBTRACT 1 FROM PA-DECLINED-AUTH-CNT
                BigDecimal t13 = D1;
                paDeclinedAuthCnt = Cobol.binary(BigDecimal.valueOf(paDeclinedAuthCnt).subtract(t13), 4, true, false, CS);
                // SUBTRACT PA-TRANSACTION-AMT FROM PA-DECLINED-AUTH-AMT
                BigDecimal t15 = Cobol.num(paTransactionAmt, CS);
                Cobol.store(paDeclinedAuthAmt, Cobol.receiverNum(paDeclinedAuthAmt, CS).subtract(t15), false, CS);
            }
        } else {
            // SET NOT-QUALIFIED-FOR-DELETE TO TRUE
            wsQualifyDeleteFlag = "N";
        }
    }

    /** 4000-EXIT. */
    private void p4000Exit() {
        // EXIT
    }

    /** 5000-DELETE-AUTH-DTL. */
    private void p5000DeleteAuthDtl() {
        // IF DEBUG-ON
        if (isDebugOn()) {
            // DISPLAY 'DEBUG: AUTH DTL DLET : ' PA-ACCT-ID
            Sysout.display("DEBUG: AUTH DTL DLET : ", Cobol.displayText(paAcctId, CS));
        }
        // EXEC DLI DLET USING PCB(PAUT-PCB-NUM) SEGMENT (PAUTDTL1) FROM (PENDING-AUTH-DETAILS) END-EXEC
        pack_pendingAuthDetails();
        Cobol.move(com.gitgalaxy.modernized.cobolrt.dli.DetDli.execChange("DLET", BigDecimal.valueOf(pautPcbNum).intValue(), pendingAuthDetails, "PAUTDTL1"), dibstat, CS);
        // IF DIBSTAT = SPACES
        if (Cobol.compareFigurative(dibstat, Figurative.SPACES, CS) == 0) {
            // ADD 1 TO WS-NO-DTL-DELETED
            BigDecimal t17 = D1;
            Cobol.store(wsNoDtlDeleted, Cobol.receiverNum(wsNoDtlDeleted, CS).add(t17), false, CS);
        } else {
            // DISPLAY 'AUTH DETAIL DELETE FAILED :' DIBSTAT
            Sysout.display("AUTH DETAIL DELETE FAILED :", Cobol.displayText(dibstat, CS));
            // DISPLAY 'AUTH APP ID :' PA-ACCT-ID
            Sysout.display("AUTH APP ID               :", Cobol.displayText(paAcctId, CS));
            // PERFORM 9999-ABEND
            p9999Abend();
        }
    }

    /** 5000-EXIT. */
    private void p5000Exit() {
        // EXIT
    }

    /** 6000-DELETE-AUTH-SUMMARY. */
    private void p6000DeleteAuthSummary() {
        // IF DEBUG-ON
        if (isDebugOn()) {
            // DISPLAY 'DEBUG: AUTH SMRY DLET : ' PA-ACCT-ID
            Sysout.display("DEBUG: AUTH SMRY DLET : ", Cobol.displayText(paAcctId, CS));
        }
        // EXEC DLI DLET USING PCB(PAUT-PCB-NUM) SEGMENT (PAUTSUM0) FROM (PENDING-AUTH-SUMMARY) END-EXEC
        pack_pendingAuthSummary();
        Cobol.move(com.gitgalaxy.modernized.cobolrt.dli.DetDli.execChange("DLET", BigDecimal.valueOf(pautPcbNum).intValue(), pendingAuthSummary, "PAUTSUM0"), dibstat, CS);
        // IF DIBSTAT = SPACES
        if (Cobol.compareFigurative(dibstat, Figurative.SPACES, CS) == 0) {
            // ADD 1 TO WS-NO-SUMRY-DELETED
            BigDecimal t19 = D1;
            Cobol.store(wsNoSumryDeleted, Cobol.receiverNum(wsNoSumryDeleted, CS).add(t19), false, CS);
        } else {
            // DISPLAY 'AUTH SUMMARY DELETE FAILED :' DIBSTAT
            Sysout.display("AUTH SUMMARY DELETE FAILED :", Cobol.displayText(dibstat, CS));
            // DISPLAY 'AUTH APP ID :' PA-ACCT-ID
            Sysout.display("AUTH APP ID                :", Cobol.displayText(paAcctId, CS));
            // PERFORM 9999-ABEND
            p9999Abend();
        }
    }

    /** 6000-EXIT. */
    private void p6000Exit() {
        // EXIT
    }

    /** 9000-TAKE-CHECKPOINT. */
    private void p9000TakeCheckpoint() {
        // EXEC DLI CHKP ID(WK-CHKPT-ID) END-EXEC
        Cobol.move(com.gitgalaxy.modernized.cobolrt.dli.DetDli.checkpoint(wkChkptId), dibstat, CS);
        // IF DIBSTAT = SPACES
        if (Cobol.compareFigurative(dibstat, Figurative.SPACES, CS) == 0) {
            // ADD 1 TO WS-NO-CHKP
            BigDecimal t21 = D1;
            Cobol.store(wsNoChkp, Cobol.receiverNum(wsNoChkp, CS).add(t21), false, CS);
            // IF WS-NO-CHKP >= P-CHKP-DIS-FREQ
            if (Cobol.compare(wsNoChkp, pChkpDisFreq, CS) >= 0) {
                // MOVE 0 TO WS-NO-CHKP
                Cobol.move(D0, wsNoChkp, CS);
                // DISPLAY 'CHKP SUCCESS: AUTH COUNT - ' WS-NO-SUMRY-READ ', APP ID - ' WS-CURR-APP-ID
                Sysout.display("CHKP SUCCESS: AUTH COUNT - ", Cobol.displayText(wsNoSumryRead, CS), ", APP ID - ", Cobol.displayText(wsCurrAppId, CS));
            }
        } else {
            // DISPLAY 'CHKP FAILED: DIBSTAT - ' DIBSTAT ', REC COUNT - ' WS-NO-SUMRY-READ ', APP ID - ' WS-CURR-APP-ID
            Sysout.display("CHKP FAILED: DIBSTAT - ", Cobol.displayText(dibstat, CS), ", REC COUNT - ", Cobol.displayText(wsNoSumryRead, CS), ", APP ID - ", Cobol.displayText(wsCurrAppId, CS));
            // PERFORM 9999-ABEND
            p9999Abend();
        }
    }

    /** 9000-EXIT. */
    private void p9000Exit() {
        // EXIT
    }

    /** 9999-ABEND. */
    private void p9999Abend() {
        // DISPLAY 'CBPAUP0C ABENDING ...'
        Sysout.display("CBPAUP0C ABENDING ...");
        // MOVE 16 TO RETURN-CODE
        Cobol.move(D16, ggReturnCode, CS);
        // GOBACK
        if (true) throw new Goback();
    }

    /** 9999-EXIT. */
    private void p9999Exit() {
        // EXIT
    }

    /** 88 QUALIFIED-FOR-DELETE of WS-QUALIFY-DELETE-FLAG. */
    private boolean isQualifiedForDelete() { return wsQualifyDeleteFlag.equals("Y"); }

    /** 88 NO-MORE-AUTHS of WS-MORE-AUTHS-FLAG. */
    private boolean isNoMoreAuths() { return wsMoreAuthsFlag.equals("N"); }

    /** 88 ERR-FLG-ON of WS-ERR-FLG. */
    private boolean isErrFlgOn() { return wsErrFlg.equals("Y"); }

    /** 88 END-OF-AUTHDB of WS-END-OF-AUTHDB-FLAG. */
    private boolean isEndOfAuthdb() { return wsEndOfAuthdbFlag.equals("Y"); }

    /** 88 DEBUG-ON of P-DEBUG-FLAG. */
    private boolean isDebugOn() { return pDebugFlag.equals("Y"); }

}
