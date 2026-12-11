// gitgalaxy-det-port: COBOL CBIMPORT (CBIMPORT.cbl), translated by rule, statement for statement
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
import java.math.BigDecimal;
import java.nio.charset.Charset;
import java.util.Base64;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * CBIMPORT: a deterministic port (gitgalaxy/tools/cobol_to_java/det). Storage is the program's own bytes;
 * each statement is the runtime's (cobolrt) rule for it; untranslated statements throw Hole.
 * Statements: 175, translated 172, holes 3.
 */
@Service
public class CbimportService extends DetProgram implements CbimportServicePort {

    private static final Charset CS = Cobol.recordCharset(CobolRecords.charset());
    public static final String COBOLRT_VERSION = "0.1.0";
    public static final CobolProfile PROFILE = new CobolProfile(CobolProfile.TruncMode.STD, CobolProfile.NumprocMode.NOPFD, CobolProfile.ArithMode.COMPAT, false, false, false, "IBM037", CobolProfile.ZonedataMode.PFD);
    private static final BigDecimal D1 = new BigDecimal("1");

    private static final byte[] IMAGE_s_EXPORT_INPUT_RECORD = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_CUSTOMER_RECORD = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_ACCOUNT_RECORD = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_CARD_XREF_RECORD = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_TRAN_RECORD = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_CARD_RECORD = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_ERROR_OUTPUT_RECORD = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_EXPORT_RECORD = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgAAAAACAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_WS_FILE_STATUS_AREA = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_WS_IMPORT_CONTROL = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_WS_IMPORT_STATISTICS = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAw"));
    private static final byte[] IMAGE_s_WS_ERROR_RECORD = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICB8IHwwMDAwMDAwfCAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_GG_RETURN_CODE = Base64.getDecoder().decode(String.join("",
            "AAA="));
    private final Storage s_EXPORT_INPUT_RECORD = new Storage(IMAGE_s_EXPORT_INPUT_RECORD.length);
    private final Storage s_CUSTOMER_RECORD = new Storage(IMAGE_s_CUSTOMER_RECORD.length);
    private final Storage s_ACCOUNT_RECORD = new Storage(IMAGE_s_ACCOUNT_RECORD.length);
    private final Storage s_CARD_XREF_RECORD = new Storage(IMAGE_s_CARD_XREF_RECORD.length);
    private final Storage s_TRAN_RECORD = new Storage(IMAGE_s_TRAN_RECORD.length);
    private final Storage s_CARD_RECORD = new Storage(IMAGE_s_CARD_RECORD.length);
    private final Storage s_ERROR_OUTPUT_RECORD = new Storage(IMAGE_s_ERROR_OUTPUT_RECORD.length);
    private final Storage s_EXPORT_RECORD = new Storage(IMAGE_s_EXPORT_RECORD.length);
    private final Storage s_WS_FILE_STATUS_AREA = new Storage(IMAGE_s_WS_FILE_STATUS_AREA.length);
    private final Storage s_WS_IMPORT_CONTROL = new Storage(IMAGE_s_WS_IMPORT_CONTROL.length);
    private final Storage s_WS_IMPORT_STATISTICS = new Storage(IMAGE_s_WS_IMPORT_STATISTICS.length);
    private final Storage s_WS_ERROR_RECORD = new Storage(IMAGE_s_WS_ERROR_RECORD.length);
    private final Storage s_GG_RETURN_CODE = new Storage(IMAGE_s_GG_RETURN_CODE.length);

    private final Field exportInputRecord = Field.alphanumeric(s_EXPORT_INPUT_RECORD, 0, 500, false);
    private final Field customerRecord = Field.group(s_CUSTOMER_RECORD, 0, 500);
    private final Field custId = Field.zoned(s_CUSTOMER_RECORD, 0, 9, 0, false, false, false);
    private final Field custFirstName = Field.alphanumeric(s_CUSTOMER_RECORD, 9, 25, false);
    private final Field custMiddleName = Field.alphanumeric(s_CUSTOMER_RECORD, 34, 25, false);
    private final Field custLastName = Field.alphanumeric(s_CUSTOMER_RECORD, 59, 25, false);
    private final Field custAddrLine1 = Field.alphanumeric(s_CUSTOMER_RECORD, 84, 50, false);
    private final Field custAddrLine2 = Field.alphanumeric(s_CUSTOMER_RECORD, 134, 50, false);
    private final Field custAddrLine3 = Field.alphanumeric(s_CUSTOMER_RECORD, 184, 50, false);
    private final Field custAddrStateCd = Field.alphanumeric(s_CUSTOMER_RECORD, 234, 2, false);
    private final Field custAddrCountryCd = Field.alphanumeric(s_CUSTOMER_RECORD, 236, 3, false);
    private final Field custAddrZip = Field.alphanumeric(s_CUSTOMER_RECORD, 239, 10, false);
    private final Field custPhoneNum1 = Field.alphanumeric(s_CUSTOMER_RECORD, 249, 15, false);
    private final Field custPhoneNum2 = Field.alphanumeric(s_CUSTOMER_RECORD, 264, 15, false);
    private final Field custSsn = Field.zoned(s_CUSTOMER_RECORD, 279, 9, 0, false, false, false);
    private final Field custGovtIssuedId = Field.alphanumeric(s_CUSTOMER_RECORD, 288, 20, false);
    private final Field custDobYyyyMmDd = Field.alphanumeric(s_CUSTOMER_RECORD, 308, 10, false);
    private final Field custEftAccountId = Field.alphanumeric(s_CUSTOMER_RECORD, 318, 10, false);
    private final Field custPriCardHolderInd = Field.alphanumeric(s_CUSTOMER_RECORD, 328, 1, false);
    private final Field custFicoCreditScore = Field.zoned(s_CUSTOMER_RECORD, 329, 3, 0, false, false, false);
    private final Field filler21 = Field.alphanumeric(s_CUSTOMER_RECORD, 332, 168, false);
    private final Field accountRecord = Field.group(s_ACCOUNT_RECORD, 0, 300);
    private final Field acctId = Field.zoned(s_ACCOUNT_RECORD, 0, 11, 0, false, false, false);
    private final Field acctActiveStatus = Field.alphanumeric(s_ACCOUNT_RECORD, 11, 1, false);
    private final Field acctCurrBal = Field.zoned(s_ACCOUNT_RECORD, 12, 12, 2, true, false, false);
    private final Field acctCreditLimit = Field.zoned(s_ACCOUNT_RECORD, 24, 12, 2, true, false, false);
    private final Field acctCashCreditLimit = Field.zoned(s_ACCOUNT_RECORD, 36, 12, 2, true, false, false);
    private final Field acctOpenDate = Field.alphanumeric(s_ACCOUNT_RECORD, 48, 10, false);
    private final Field acctExpiraionDate = Field.alphanumeric(s_ACCOUNT_RECORD, 58, 10, false);
    private final Field acctReissueDate = Field.alphanumeric(s_ACCOUNT_RECORD, 68, 10, false);
    private final Field acctCurrCycCredit = Field.zoned(s_ACCOUNT_RECORD, 78, 12, 2, true, false, false);
    private final Field acctCurrCycDebit = Field.zoned(s_ACCOUNT_RECORD, 90, 12, 2, true, false, false);
    private final Field acctAddrZip = Field.alphanumeric(s_ACCOUNT_RECORD, 102, 10, false);
    private final Field acctGroupId = Field.alphanumeric(s_ACCOUNT_RECORD, 112, 10, false);
    private final Field filler35 = Field.alphanumeric(s_ACCOUNT_RECORD, 122, 178, false);
    private final Field cardXrefRecord = Field.group(s_CARD_XREF_RECORD, 0, 50);
    private final Field xrefCardNum = Field.alphanumeric(s_CARD_XREF_RECORD, 0, 16, false);
    private final Field xrefCustId = Field.zoned(s_CARD_XREF_RECORD, 16, 9, 0, false, false, false);
    private final Field xrefAcctId = Field.zoned(s_CARD_XREF_RECORD, 25, 11, 0, false, false, false);
    private final Field filler40 = Field.alphanumeric(s_CARD_XREF_RECORD, 36, 14, false);
    private final Field tranRecord = Field.group(s_TRAN_RECORD, 0, 350);
    private final Field tranId = Field.alphanumeric(s_TRAN_RECORD, 0, 16, false);
    private final Field tranTypeCd = Field.alphanumeric(s_TRAN_RECORD, 16, 2, false);
    private final Field tranCatCd = Field.zoned(s_TRAN_RECORD, 18, 4, 0, false, false, false);
    private final Field tranSource = Field.alphanumeric(s_TRAN_RECORD, 22, 10, false);
    private final Field tranDesc = Field.alphanumeric(s_TRAN_RECORD, 32, 100, false);
    private final Field tranAmt = Field.zoned(s_TRAN_RECORD, 132, 11, 2, true, false, false);
    private final Field tranMerchantId = Field.zoned(s_TRAN_RECORD, 143, 9, 0, false, false, false);
    private final Field tranMerchantName = Field.alphanumeric(s_TRAN_RECORD, 152, 50, false);
    private final Field tranMerchantCity = Field.alphanumeric(s_TRAN_RECORD, 202, 50, false);
    private final Field tranMerchantZip = Field.alphanumeric(s_TRAN_RECORD, 252, 10, false);
    private final Field tranCardNum = Field.alphanumeric(s_TRAN_RECORD, 262, 16, false);
    private final Field tranOrigTs = Field.alphanumeric(s_TRAN_RECORD, 278, 26, false);
    private final Field tranProcTs = Field.alphanumeric(s_TRAN_RECORD, 304, 26, false);
    private final Field filler55 = Field.alphanumeric(s_TRAN_RECORD, 330, 20, false);
    private final Field cardRecord = Field.group(s_CARD_RECORD, 0, 150);
    private final Field cardNum = Field.alphanumeric(s_CARD_RECORD, 0, 16, false);
    private final Field cardAcctId = Field.zoned(s_CARD_RECORD, 16, 11, 0, false, false, false);
    private final Field cardCvvCd = Field.zoned(s_CARD_RECORD, 27, 3, 0, false, false, false);
    private final Field cardEmbossedName = Field.alphanumeric(s_CARD_RECORD, 30, 50, false);
    private final Field cardExpiraionDate = Field.alphanumeric(s_CARD_RECORD, 80, 10, false);
    private final Field cardActiveStatus = Field.alphanumeric(s_CARD_RECORD, 90, 1, false);
    private final Field filler63 = Field.alphanumeric(s_CARD_RECORD, 91, 59, false);
    private final Field errorOutputRecord = Field.alphanumeric(s_ERROR_OUTPUT_RECORD, 0, 132, false);
    private final Field exportRecord = Field.group(s_EXPORT_RECORD, 0, 500);
    private final Field exportTimestamp = Field.alphanumeric(s_EXPORT_RECORD, 1, 26, false);
    private final Field exportTimestampR = Field.group(s_EXPORT_RECORD, 1, 26);
    private final Field exportDate = Field.alphanumeric(s_EXPORT_RECORD, 1, 10, false);
    private final Field exportDateTimeSep = Field.alphanumeric(s_EXPORT_RECORD, 11, 1, false);
    private final Field exportTime = Field.alphanumeric(s_EXPORT_RECORD, 12, 15, false);
    private final Field exportRecordData = Field.alphanumeric(s_EXPORT_RECORD, 40, 460, false);
    private final Field exportCustomerData = Field.group(s_EXPORT_RECORD, 40, 460);
    private final Field expCustId = Field.binary(s_EXPORT_RECORD, 40, 9, 0, false, false);
    private final Field expCustFirstName = Field.alphanumeric(s_EXPORT_RECORD, 44, 25, false);
    private final Field expCustMiddleName = Field.alphanumeric(s_EXPORT_RECORD, 69, 25, false);
    private final Field expCustLastName = Field.alphanumeric(s_EXPORT_RECORD, 94, 25, false);
    private final Field expCustAddrLines = Field.group(s_EXPORT_RECORD, 119, 50);
    private final Field expCustAddrLine = Field.alphanumeric(s_EXPORT_RECORD, 119, 50, false);
    private final Field expCustAddrStateCd = Field.alphanumeric(s_EXPORT_RECORD, 269, 2, false);
    private final Field expCustAddrCountryCd = Field.alphanumeric(s_EXPORT_RECORD, 271, 3, false);
    private final Field expCustAddrZip = Field.alphanumeric(s_EXPORT_RECORD, 274, 10, false);
    private final Field expCustPhoneNums = Field.group(s_EXPORT_RECORD, 284, 15);
    private final Field expCustPhoneNum = Field.alphanumeric(s_EXPORT_RECORD, 284, 15, false);
    private final Field expCustSsn = Field.zoned(s_EXPORT_RECORD, 314, 9, 0, false, false, false);
    private final Field expCustGovtIssuedId = Field.alphanumeric(s_EXPORT_RECORD, 323, 20, false);
    private final Field expCustDobYyyyMmDd = Field.alphanumeric(s_EXPORT_RECORD, 343, 10, false);
    private final Field expCustEftAccountId = Field.alphanumeric(s_EXPORT_RECORD, 353, 10, false);
    private final Field expCustPriCardHolderInd = Field.alphanumeric(s_EXPORT_RECORD, 363, 1, false);
    private final Field expCustFicoCreditScore = Field.packed(s_EXPORT_RECORD, 364, 3, 0, false);
    private final Field filler94 = Field.alphanumeric(s_EXPORT_RECORD, 366, 134, false);
    private final Field exportAccountData = Field.group(s_EXPORT_RECORD, 40, 460);
    private final Field expAcctId = Field.zoned(s_EXPORT_RECORD, 40, 11, 0, false, false, false);
    private final Field expAcctActiveStatus = Field.alphanumeric(s_EXPORT_RECORD, 51, 1, false);
    private final Field expAcctCurrBal = Field.packed(s_EXPORT_RECORD, 52, 12, 2, true);
    private final Field expAcctCreditLimit = Field.zoned(s_EXPORT_RECORD, 59, 12, 2, true, false, false);
    private final Field expAcctCashCreditLimit = Field.packed(s_EXPORT_RECORD, 71, 12, 2, true);
    private final Field expAcctOpenDate = Field.alphanumeric(s_EXPORT_RECORD, 78, 10, false);
    private final Field expAcctExpiraionDate = Field.alphanumeric(s_EXPORT_RECORD, 88, 10, false);
    private final Field expAcctReissueDate = Field.alphanumeric(s_EXPORT_RECORD, 98, 10, false);
    private final Field expAcctCurrCycCredit = Field.zoned(s_EXPORT_RECORD, 108, 12, 2, true, false, false);
    private final Field expAcctCurrCycDebit = Field.binary(s_EXPORT_RECORD, 120, 12, 2, true, false);
    private final Field expAcctAddrZip = Field.alphanumeric(s_EXPORT_RECORD, 128, 10, false);
    private final Field expAcctGroupId = Field.alphanumeric(s_EXPORT_RECORD, 138, 10, false);
    private final Field filler108 = Field.alphanumeric(s_EXPORT_RECORD, 148, 352, false);
    private final Field exportTransactionData = Field.group(s_EXPORT_RECORD, 40, 460);
    private final Field expTranId = Field.alphanumeric(s_EXPORT_RECORD, 40, 16, false);
    private final Field expTranTypeCd = Field.alphanumeric(s_EXPORT_RECORD, 56, 2, false);
    private final Field expTranCatCd = Field.zoned(s_EXPORT_RECORD, 58, 4, 0, false, false, false);
    private final Field expTranSource = Field.alphanumeric(s_EXPORT_RECORD, 62, 10, false);
    private final Field expTranDesc = Field.alphanumeric(s_EXPORT_RECORD, 72, 100, false);
    private final Field expTranAmt = Field.packed(s_EXPORT_RECORD, 172, 11, 2, true);
    private final Field expTranMerchantId = Field.binary(s_EXPORT_RECORD, 178, 9, 0, false, false);
    private final Field expTranMerchantName = Field.alphanumeric(s_EXPORT_RECORD, 182, 50, false);
    private final Field expTranMerchantCity = Field.alphanumeric(s_EXPORT_RECORD, 232, 50, false);
    private final Field expTranMerchantZip = Field.alphanumeric(s_EXPORT_RECORD, 282, 10, false);
    private final Field expTranCardNum = Field.alphanumeric(s_EXPORT_RECORD, 292, 16, false);
    private final Field expTranOrigTs = Field.alphanumeric(s_EXPORT_RECORD, 308, 26, false);
    private final Field expTranProcTs = Field.alphanumeric(s_EXPORT_RECORD, 334, 26, false);
    private final Field filler123 = Field.alphanumeric(s_EXPORT_RECORD, 360, 140, false);
    private final Field exportCardXrefData = Field.group(s_EXPORT_RECORD, 40, 460);
    private final Field expXrefCardNum = Field.alphanumeric(s_EXPORT_RECORD, 40, 16, false);
    private final Field expXrefCustId = Field.zoned(s_EXPORT_RECORD, 56, 9, 0, false, false, false);
    private final Field expXrefAcctId = Field.binary(s_EXPORT_RECORD, 65, 11, 0, false, false);
    private final Field filler128 = Field.alphanumeric(s_EXPORT_RECORD, 73, 427, false);
    private final Field exportCardData = Field.group(s_EXPORT_RECORD, 40, 460);
    private final Field expCardNum = Field.alphanumeric(s_EXPORT_RECORD, 40, 16, false);
    private final Field expCardAcctId = Field.binary(s_EXPORT_RECORD, 56, 11, 0, false, false);
    private final Field expCardCvvCd = Field.binary(s_EXPORT_RECORD, 64, 3, 0, false, false);
    private final Field expCardEmbossedName = Field.alphanumeric(s_EXPORT_RECORD, 66, 50, false);
    private final Field expCardExpiraionDate = Field.alphanumeric(s_EXPORT_RECORD, 116, 10, false);
    private final Field expCardActiveStatus = Field.alphanumeric(s_EXPORT_RECORD, 126, 1, false);
    private final Field filler136 = Field.alphanumeric(s_EXPORT_RECORD, 127, 373, false);
    private final Field wsFileStatusArea = Field.group(s_WS_FILE_STATUS_AREA, 0, 14);
    private final Field wsCustomerStatus = Field.alphanumeric(s_WS_FILE_STATUS_AREA, 2, 2, false);
    private final Field wsAccountStatus = Field.alphanumeric(s_WS_FILE_STATUS_AREA, 4, 2, false);
    private final Field wsXrefStatus = Field.alphanumeric(s_WS_FILE_STATUS_AREA, 6, 2, false);
    private final Field wsTransactionStatus = Field.alphanumeric(s_WS_FILE_STATUS_AREA, 8, 2, false);
    private final Field wsCardStatus = Field.alphanumeric(s_WS_FILE_STATUS_AREA, 10, 2, false);
    private final Field wsErrorStatus = Field.alphanumeric(s_WS_FILE_STATUS_AREA, 12, 2, false);
    private final Field wsImportControl = Field.group(s_WS_IMPORT_CONTROL, 0, 18);
    private final Field wsImportDate = Field.alphanumeric(s_WS_IMPORT_CONTROL, 0, 10, false);
    private final Field wsImportTime = Field.alphanumeric(s_WS_IMPORT_CONTROL, 10, 8, false);
    private final Field wsImportStatistics = Field.group(s_WS_IMPORT_STATISTICS, 0, 72);
    private final Field wsTotalRecordsRead = Field.zoned(s_WS_IMPORT_STATISTICS, 0, 9, 0, false, false, false);
    private final Field wsCustomerRecordsImported = Field.zoned(s_WS_IMPORT_STATISTICS, 9, 9, 0, false, false, false);
    private final Field wsAccountRecordsImported = Field.zoned(s_WS_IMPORT_STATISTICS, 18, 9, 0, false, false, false);
    private final Field wsXrefRecordsImported = Field.zoned(s_WS_IMPORT_STATISTICS, 27, 9, 0, false, false, false);
    private final Field wsTranRecordsImported = Field.zoned(s_WS_IMPORT_STATISTICS, 36, 9, 0, false, false, false);
    private final Field wsCardRecordsImported = Field.zoned(s_WS_IMPORT_STATISTICS, 45, 9, 0, false, false, false);
    private final Field wsErrorRecordsWritten = Field.zoned(s_WS_IMPORT_STATISTICS, 54, 9, 0, false, false, false);
    private final Field wsUnknownRecordTypeCount = Field.zoned(s_WS_IMPORT_STATISTICS, 63, 9, 0, false, false, false);
    private final Field wsErrorRecord = Field.group(s_WS_ERROR_RECORD, 0, 130);
    private final Field errTimestamp = Field.alphanumeric(s_WS_ERROR_RECORD, 0, 26, false);
    private final Field filler159 = Field.alphanumeric(s_WS_ERROR_RECORD, 26, 1, false);
    private final Field filler161 = Field.alphanumeric(s_WS_ERROR_RECORD, 28, 1, false);
    private final Field filler163 = Field.alphanumeric(s_WS_ERROR_RECORD, 36, 1, false);
    private final Field filler165 = Field.alphanumeric(s_WS_ERROR_RECORD, 87, 43, false);
    private final Field ggReturnCode = Field.binary(s_GG_RETURN_CODE, 0, 4, 0, true, false);
    private String exportRecType;  // EXPORT-REC-TYPE PIC X(1)
    private long exportSequenceNum;  // EXPORT-SEQUENCE-NUM PIC 9(9) BINARY
    private String exportBranchId;  // EXPORT-BRANCH-ID PIC X(4)
    private String exportRegionCode;  // EXPORT-REGION-CODE PIC X(5)
    private String wsExportStatus;  // WS-EXPORT-STATUS PIC X(02)
    private String errRecordType;  // ERR-RECORD-TYPE PIC X(01)
    private BigDecimal errSequence;  // ERR-SEQUENCE PIC 9(07) DISPLAY
    private String errMessage;  // ERR-MESSAGE PIC X(50)
    /** WS-ERROR-RECORD's bytes, its typed fields written into them first. */
    private Field pack_wsErrorRecord() {
        Cobol.putText(Field.alphanumeric(s_WS_ERROR_RECORD, 27, 1, false), errRecordType, CS);
        Cobol.store(Field.zoned(s_WS_ERROR_RECORD, 29, 7, 0, false, false, false), errSequence, false, CS);
        Cobol.putText(Field.alphanumeric(s_WS_ERROR_RECORD, 37, 50, false), errMessage, CS);
        return wsErrorRecord;
    }

    /** WS-ERROR-RECORD's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_wsErrorRecord() {
        errRecordType = Cobol.text(Field.alphanumeric(s_WS_ERROR_RECORD, 27, 1, false), CS);
        errMessage = Cobol.text(Field.alphanumeric(s_WS_ERROR_RECORD, 37, 50, false), CS);
    }


    private DetFiles.DetFile CUSTOMER_OUTPUT;
    private DetFiles.DetFile ACCOUNT_OUTPUT;
    private DetFiles.DetFile XREF_OUTPUT;
    private DetFiles.DetFile TRANSACTION_OUTPUT;
    private DetFiles.DetFile CARD_OUTPUT;
    private DetFiles.DetFile ERROR_OUTPUT;

    private final DatasetResolver datasets;
    private final CobolFiles files;
    private final MainframeClock clock;

    public CbimportService(DatasetResolver datasets, CobolFiles files, MainframeClock clock) {
        this.datasets = datasets;
        this.files = files;
        this.clock = clock;
    }

    /** WORKING-STORAGE (and every storage) as its VALUE clauses set it: each entry point starts from here. */
    private void initialState() {
        System.arraycopy(IMAGE_s_EXPORT_INPUT_RECORD, 0, s_EXPORT_INPUT_RECORD.bytes, 0, IMAGE_s_EXPORT_INPUT_RECORD.length);
        System.arraycopy(IMAGE_s_CUSTOMER_RECORD, 0, s_CUSTOMER_RECORD.bytes, 0, IMAGE_s_CUSTOMER_RECORD.length);
        System.arraycopy(IMAGE_s_ACCOUNT_RECORD, 0, s_ACCOUNT_RECORD.bytes, 0, IMAGE_s_ACCOUNT_RECORD.length);
        System.arraycopy(IMAGE_s_CARD_XREF_RECORD, 0, s_CARD_XREF_RECORD.bytes, 0, IMAGE_s_CARD_XREF_RECORD.length);
        System.arraycopy(IMAGE_s_TRAN_RECORD, 0, s_TRAN_RECORD.bytes, 0, IMAGE_s_TRAN_RECORD.length);
        System.arraycopy(IMAGE_s_CARD_RECORD, 0, s_CARD_RECORD.bytes, 0, IMAGE_s_CARD_RECORD.length);
        System.arraycopy(IMAGE_s_ERROR_OUTPUT_RECORD, 0, s_ERROR_OUTPUT_RECORD.bytes, 0, IMAGE_s_ERROR_OUTPUT_RECORD.length);
        System.arraycopy(IMAGE_s_EXPORT_RECORD, 0, s_EXPORT_RECORD.bytes, 0, IMAGE_s_EXPORT_RECORD.length);
        System.arraycopy(IMAGE_s_WS_FILE_STATUS_AREA, 0, s_WS_FILE_STATUS_AREA.bytes, 0, IMAGE_s_WS_FILE_STATUS_AREA.length);
        System.arraycopy(IMAGE_s_WS_IMPORT_CONTROL, 0, s_WS_IMPORT_CONTROL.bytes, 0, IMAGE_s_WS_IMPORT_CONTROL.length);
        System.arraycopy(IMAGE_s_WS_IMPORT_STATISTICS, 0, s_WS_IMPORT_STATISTICS.bytes, 0, IMAGE_s_WS_IMPORT_STATISTICS.length);
        System.arraycopy(IMAGE_s_WS_ERROR_RECORD, 0, s_WS_ERROR_RECORD.bytes, 0, IMAGE_s_WS_ERROR_RECORD.length);
        System.arraycopy(IMAGE_s_GG_RETURN_CODE, 0, s_GG_RETURN_CODE.bytes, 0, IMAGE_s_GG_RETURN_CODE.length);
        exportRecType = " ";
        exportSequenceNum = 0L;
        exportBranchId = "    ";
        exportRegionCode = "     ";
        wsExportStatus = "  ";
        errRecordType = " ";
        errSequence = new BigDecimal("0");
        errMessage = "                                                  ";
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
            CUSTOMER_OUTPUT = new DetFiles.Sequential(files, "CUSTOUT", () -> datasets.path(dd(dds, "CUSTOUT")), s_CUSTOMER_RECORD, 0, 500);
            ACCOUNT_OUTPUT = new DetFiles.Sequential(files, "ACCTOUT", () -> datasets.path(dd(dds, "ACCTOUT")), s_ACCOUNT_RECORD, 0, 300);
            XREF_OUTPUT = new DetFiles.Sequential(files, "XREFOUT", () -> datasets.path(dd(dds, "XREFOUT")), s_CARD_XREF_RECORD, 0, 50);
            TRANSACTION_OUTPUT = new DetFiles.Sequential(files, "TRNXOUT", () -> datasets.path(dd(dds, "TRNXOUT")), s_TRAN_RECORD, 0, 350);
            CARD_OUTPUT = new DetFiles.Sequential(files, "CARDOUT", () -> datasets.path(dd(dds, "CARDOUT")), s_CARD_RECORD, 0, 150);
            ERROR_OUTPUT = new DetFiles.Sequential(files, "ERROUT", () -> datasets.path(dd(dds, "ERROUT")), s_ERROR_OUTPUT_RECORD, 0, 132);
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
        p0000MainProcessing();
        p1000Initialize();
        p1100OpenFiles();
        p2000ProcessExportFile();
        p2100ReadExportRecord();
        p2200ProcessRecordByType();
        p2300ProcessCustomerRecord();
        p2400ProcessAccountRecord();
        p2500ProcessXrefRecord();
        p2600ProcessTranRecord();
        p2650ProcessCardRecord();
        p2700ProcessUnknownRecord();
        p2750WriteError();
        p3000ValidateImport();
        p4000Finalize();
        p9999AbendProgram();
    }

    /** 0000-MAIN-PROCESSING. */
    private void p0000MainProcessing() {
        // PERFORM 1000-INITIALIZE
        p1000Initialize();
        // PERFORM 2000-PROCESS-EXPORT-FILE
        p2000ProcessExportFile();
        // PERFORM 3000-VALIDATE-IMPORT
        p3000ValidateImport();
        // PERFORM 4000-FINALIZE
        p4000Finalize();
        // GOBACK
        if (true) throw new Goback();
    }

    /** 1000-INITIALIZE. */
    private void p1000Initialize() {
        // DISPLAY 'CBIMPORT: Starting Customer Data Import'
        Sysout.display("CBIMPORT: Starting Customer Data Import");
        // MOVE FUNCTION CURRENT-DATE(1:4) TO WS-IMPORT-DATE(1:4)
        Cobol.move(clock.currentDate().substring(1 - 1, 1 - 1 + 4), wsImportDate.ref(1, Integer.valueOf(4)), CS);
        // MOVE '-' TO WS-IMPORT-DATE(5:1)
        Cobol.move("-", wsImportDate.ref(5, Integer.valueOf(1)), CS);
        // MOVE FUNCTION CURRENT-DATE(5:2) TO WS-IMPORT-DATE(6:2)
        Cobol.move(clock.currentDate().substring(5 - 1, 5 - 1 + 2), wsImportDate.ref(6, Integer.valueOf(2)), CS);
        // MOVE '-' TO WS-IMPORT-DATE(8:1)
        Cobol.move("-", wsImportDate.ref(8, Integer.valueOf(1)), CS);
        // MOVE FUNCTION CURRENT-DATE(7:2) TO WS-IMPORT-DATE(9:2)
        Cobol.move(clock.currentDate().substring(7 - 1, 7 - 1 + 2), wsImportDate.ref(9, Integer.valueOf(2)), CS);
        // MOVE FUNCTION CURRENT-DATE(9:2) TO WS-IMPORT-TIME(1:2)
        Cobol.move(clock.currentDate().substring(9 - 1, 9 - 1 + 2), wsImportTime.ref(1, Integer.valueOf(2)), CS);
        // MOVE ':' TO WS-IMPORT-TIME(3:1)
        Cobol.move(":", wsImportTime.ref(3, Integer.valueOf(1)), CS);
        // MOVE FUNCTION CURRENT-DATE(11:2) TO WS-IMPORT-TIME(4:2)
        Cobol.move(clock.currentDate().substring(11 - 1, 11 - 1 + 2), wsImportTime.ref(4, Integer.valueOf(2)), CS);
        // MOVE ':' TO WS-IMPORT-TIME(6:1)
        Cobol.move(":", wsImportTime.ref(6, Integer.valueOf(1)), CS);
        // MOVE FUNCTION CURRENT-DATE(13:2) TO WS-IMPORT-TIME(7:2)
        Cobol.move(clock.currentDate().substring(13 - 1, 13 - 1 + 2), wsImportTime.ref(7, Integer.valueOf(2)), CS);
        // PERFORM 1100-OPEN-FILES
        p1100OpenFiles();
        // DISPLAY 'CBIMPORT: Import Date: ' WS-IMPORT-DATE
        Sysout.display("CBIMPORT: Import Date: ", Cobol.displayText(wsImportDate, CS));
        // DISPLAY 'CBIMPORT: Import Time: ' WS-IMPORT-TIME
        Sysout.display("CBIMPORT: Import Time: ", Cobol.displayText(wsImportTime, CS));
    }

    /** 1100-OPEN-FILES. */
    private void p1100OpenFiles() {
        // OPEN INPUT EXPORT-INPUT
        if (true) throw new Hole("line 198: OPEN EXPORT-INPUT: EXPORT-SEQUENCE-NUM is not defined in a record of file EXPORT-INPUT (IBM: a key item is in the file's own record)");
        // IF NOT WS-EXPORT-OK
        if (!(isWsExportOk())) {
            // DISPLAY 'ERROR: Cannot open EXPORT-INPUT, Status: ' WS-EXPORT-STATUS
            Sysout.display("ERROR: Cannot open EXPORT-INPUT, Status: ", wsExportStatus);
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // OPEN OUTPUT CUSTOMER-OUTPUT
        String st2 = CUSTOMER_OUTPUT.open("OUTPUT");
        Cobol.move(st2, wsCustomerStatus, CS);
        // IF NOT WS-CUSTOMER-OK
        if (!(isWsCustomerOk())) {
            // DISPLAY 'ERROR: Cannot open CUSTOMER-OUTPUT, Status: ' WS-CUSTOMER-STATUS
            Sysout.display("ERROR: Cannot open CUSTOMER-OUTPUT, Status: ", Cobol.displayText(wsCustomerStatus, CS));
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // OPEN OUTPUT ACCOUNT-OUTPUT
        String st3 = ACCOUNT_OUTPUT.open("OUTPUT");
        Cobol.move(st3, wsAccountStatus, CS);
        // IF NOT WS-ACCOUNT-OK
        if (!(isWsAccountOk())) {
            // DISPLAY 'ERROR: Cannot open ACCOUNT-OUTPUT, Status: ' WS-ACCOUNT-STATUS
            Sysout.display("ERROR: Cannot open ACCOUNT-OUTPUT, Status: ", Cobol.displayText(wsAccountStatus, CS));
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // OPEN OUTPUT XREF-OUTPUT
        String st4 = XREF_OUTPUT.open("OUTPUT");
        Cobol.move(st4, wsXrefStatus, CS);
        // IF NOT WS-XREF-OK
        if (!(isWsXrefOk())) {
            // DISPLAY 'ERROR: Cannot open XREF-OUTPUT, Status: ' WS-XREF-STATUS
            Sysout.display("ERROR: Cannot open XREF-OUTPUT, Status: ", Cobol.displayText(wsXrefStatus, CS));
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // OPEN OUTPUT TRANSACTION-OUTPUT
        String st5 = TRANSACTION_OUTPUT.open("OUTPUT");
        Cobol.move(st5, wsTransactionStatus, CS);
        // IF NOT WS-TRANSACTION-OK
        if (!(isWsTransactionOk())) {
            // DISPLAY 'ERROR: Cannot open TRANSACTION-OUTPUT, Status: ' WS-TRANSACTION-STATUS
            Sysout.display("ERROR: Cannot open TRANSACTION-OUTPUT, Status: ", Cobol.displayText(wsTransactionStatus, CS));
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // OPEN OUTPUT CARD-OUTPUT
        String st6 = CARD_OUTPUT.open("OUTPUT");
        Cobol.move(st6, wsCardStatus, CS);
        // IF NOT WS-CARD-OK
        if (!(isWsCardOk())) {
            // DISPLAY 'ERROR: Cannot open CARD-OUTPUT, Status: ' WS-CARD-STATUS
            Sysout.display("ERROR: Cannot open CARD-OUTPUT, Status: ", Cobol.displayText(wsCardStatus, CS));
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // OPEN OUTPUT ERROR-OUTPUT
        String st7 = ERROR_OUTPUT.open("OUTPUT");
        Cobol.move(st7, wsErrorStatus, CS);
        // IF NOT WS-ERROR-OK
        if (!(isWsErrorOk())) {
            // DISPLAY 'ERROR: Cannot open ERROR-OUTPUT, Status: ' WS-ERROR-STATUS
            Sysout.display("ERROR: Cannot open ERROR-OUTPUT, Status: ", Cobol.displayText(wsErrorStatus, CS));
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
    }

    /** 2000-PROCESS-EXPORT-FILE. */
    private void p2000ProcessExportFile() {
        // PERFORM 2100-READ-EXPORT-RECORD
        p2100ReadExportRecord();
        // PERFORM UNTIL WS-EXPORT-EOF
        while (!(isWsExportEof())) {
            // ADD 1 TO WS-TOTAL-RECORDS-READ
            BigDecimal t8 = D1;
            Cobol.store(wsTotalRecordsRead, Cobol.receiverNum(wsTotalRecordsRead, CS).add(t8), false, CS);
            // PERFORM 2200-PROCESS-RECORD-BY-TYPE
            p2200ProcessRecordByType();
            // PERFORM 2100-READ-EXPORT-RECORD
            p2100ReadExportRecord();
        }
    }

    /** 2100-READ-EXPORT-RECORD. */
    private void p2100ReadExportRecord() {
        // READ EXPORT-INPUT INTO EXPORT-RECORD
        if (true) throw new Hole("line 261: READ EXPORT-INPUT: EXPORT-SEQUENCE-NUM is not defined in a record of file EXPORT-INPUT (IBM: a key item is in the file's own record)");
        // IF NOT WS-EXPORT-OK AND NOT WS-EXPORT-EOF
        if ((!(isWsExportOk()) && !(isWsExportEof()))) {
            // DISPLAY 'ERROR: Reading EXPORT-INPUT, Status: ' WS-EXPORT-STATUS
            Sysout.display("ERROR: Reading EXPORT-INPUT, Status: ", wsExportStatus);
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
    }

    /** 2200-PROCESS-RECORD-BY-TYPE. */
    private void p2200ProcessRecordByType() {
        // EVALUATE EXPORT-REC-TYPE
        if ((exportRecType.equals("C"))) {
            // PERFORM 2300-PROCESS-CUSTOMER-RECORD
            p2300ProcessCustomerRecord();
        } else if ((exportRecType.equals("A"))) {
            // PERFORM 2400-PROCESS-ACCOUNT-RECORD
            p2400ProcessAccountRecord();
        } else if ((exportRecType.equals("X"))) {
            // PERFORM 2500-PROCESS-XREF-RECORD
            p2500ProcessXrefRecord();
        } else if ((exportRecType.equals("T"))) {
            // PERFORM 2600-PROCESS-TRAN-RECORD
            p2600ProcessTranRecord();
        } else if ((exportRecType.equals("D"))) {
            // PERFORM 2650-PROCESS-CARD-RECORD
            p2650ProcessCardRecord();
        } else if (true) {
            // PERFORM 2700-PROCESS-UNKNOWN-RECORD
            p2700ProcessUnknownRecord();
        }
    }

    /** 2300-PROCESS-CUSTOMER-RECORD. */
    private void p2300ProcessCustomerRecord() {
        // INITIALIZE CUSTOMER-RECORD
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(customerRecord.storage(), customerRecord.offset() + 0, 9, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(customerRecord.storage(), customerRecord.offset() + 9, 25, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(customerRecord.storage(), customerRecord.offset() + 34, 25, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(customerRecord.storage(), customerRecord.offset() + 59, 25, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(customerRecord.storage(), customerRecord.offset() + 84, 50, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(customerRecord.storage(), customerRecord.offset() + 134, 50, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(customerRecord.storage(), customerRecord.offset() + 184, 50, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(customerRecord.storage(), customerRecord.offset() + 234, 2, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(customerRecord.storage(), customerRecord.offset() + 236, 3, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(customerRecord.storage(), customerRecord.offset() + 239, 10, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(customerRecord.storage(), customerRecord.offset() + 249, 15, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(customerRecord.storage(), customerRecord.offset() + 264, 15, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(customerRecord.storage(), customerRecord.offset() + 279, 9, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(customerRecord.storage(), customerRecord.offset() + 288, 20, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(customerRecord.storage(), customerRecord.offset() + 308, 10, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(customerRecord.storage(), customerRecord.offset() + 318, 10, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(customerRecord.storage(), customerRecord.offset() + 328, 1, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(customerRecord.storage(), customerRecord.offset() + 329, 3, 0, false, false, false), CS);
        // MOVE EXP-CUST-ID TO CUST-ID
        Cobol.move(expCustId, custId, CS);
        // MOVE EXP-CUST-FIRST-NAME TO CUST-FIRST-NAME
        Cobol.move(expCustFirstName, custFirstName, CS);
        // MOVE EXP-CUST-MIDDLE-NAME TO CUST-MIDDLE-NAME
        Cobol.move(expCustMiddleName, custMiddleName, CS);
        // MOVE EXP-CUST-LAST-NAME TO CUST-LAST-NAME
        Cobol.move(expCustLastName, custLastName, CS);
        // MOVE EXP-CUST-ADDR-LINE(1) TO CUST-ADDR-LINE-1
        Cobol.move(expCustAddrLine.at(1, 50), custAddrLine1, CS);
        // MOVE EXP-CUST-ADDR-LINE(2) TO CUST-ADDR-LINE-2
        Cobol.move(expCustAddrLine.at(2, 50), custAddrLine2, CS);
        // MOVE EXP-CUST-ADDR-LINE(3) TO CUST-ADDR-LINE-3
        Cobol.move(expCustAddrLine.at(3, 50), custAddrLine3, CS);
        // MOVE EXP-CUST-ADDR-STATE-CD TO CUST-ADDR-STATE-CD
        Cobol.move(expCustAddrStateCd, custAddrStateCd, CS);
        // MOVE EXP-CUST-ADDR-COUNTRY-CD TO CUST-ADDR-COUNTRY-CD
        Cobol.move(expCustAddrCountryCd, custAddrCountryCd, CS);
        // MOVE EXP-CUST-ADDR-ZIP TO CUST-ADDR-ZIP
        Cobol.move(expCustAddrZip, custAddrZip, CS);
        // MOVE EXP-CUST-PHONE-NUM(1) TO CUST-PHONE-NUM-1
        Cobol.move(expCustPhoneNum.at(1, 15), custPhoneNum1, CS);
        // MOVE EXP-CUST-PHONE-NUM(2) TO CUST-PHONE-NUM-2
        Cobol.move(expCustPhoneNum.at(2, 15), custPhoneNum2, CS);
        // MOVE EXP-CUST-SSN TO CUST-SSN
        Cobol.move(expCustSsn, custSsn, CS);
        // MOVE EXP-CUST-GOVT-ISSUED-ID TO CUST-GOVT-ISSUED-ID
        Cobol.move(expCustGovtIssuedId, custGovtIssuedId, CS);
        // MOVE EXP-CUST-DOB-YYYY-MM-DD TO CUST-DOB-YYYY-MM-DD
        Cobol.move(expCustDobYyyyMmDd, custDobYyyyMmDd, CS);
        // MOVE EXP-CUST-EFT-ACCOUNT-ID TO CUST-EFT-ACCOUNT-ID
        Cobol.move(expCustEftAccountId, custEftAccountId, CS);
        // MOVE EXP-CUST-PRI-CARD-HOLDER-IND TO CUST-PRI-CARD-HOLDER-IND
        Cobol.move(expCustPriCardHolderInd, custPriCardHolderInd, CS);
        // MOVE EXP-CUST-FICO-CREDIT-SCORE TO CUST-FICO-CREDIT-SCORE
        Cobol.move(expCustFicoCreditScore, custFicoCreditScore, CS);
        // WRITE CUSTOMER-RECORD
        String st10 = CUSTOMER_OUTPUT.write(500);
        Cobol.move(st10, wsCustomerStatus, CS);
        // IF NOT WS-CUSTOMER-OK
        if (!(isWsCustomerOk())) {
            // DISPLAY 'ERROR: Writing customer record, Status: ' WS-CUSTOMER-STATUS
            Sysout.display("ERROR: Writing customer record, Status: ", Cobol.displayText(wsCustomerStatus, CS));
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // ADD 1 TO WS-CUSTOMER-RECORDS-IMPORTED
        BigDecimal t11 = D1;
        Cobol.store(wsCustomerRecordsImported, Cobol.receiverNum(wsCustomerRecordsImported, CS).add(t11), false, CS);
    }

    /** 2400-PROCESS-ACCOUNT-RECORD. */
    private void p2400ProcessAccountRecord() {
        // INITIALIZE ACCOUNT-RECORD
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(accountRecord.storage(), accountRecord.offset() + 0, 11, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(accountRecord.storage(), accountRecord.offset() + 11, 1, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(accountRecord.storage(), accountRecord.offset() + 12, 12, 2, true, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(accountRecord.storage(), accountRecord.offset() + 24, 12, 2, true, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(accountRecord.storage(), accountRecord.offset() + 36, 12, 2, true, false, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(accountRecord.storage(), accountRecord.offset() + 48, 10, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(accountRecord.storage(), accountRecord.offset() + 58, 10, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(accountRecord.storage(), accountRecord.offset() + 68, 10, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(accountRecord.storage(), accountRecord.offset() + 78, 12, 2, true, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(accountRecord.storage(), accountRecord.offset() + 90, 12, 2, true, false, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(accountRecord.storage(), accountRecord.offset() + 102, 10, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(accountRecord.storage(), accountRecord.offset() + 112, 10, false), CS);
        // MOVE EXP-ACCT-ID TO ACCT-ID
        Cobol.move(expAcctId, acctId, CS);
        // MOVE EXP-ACCT-ACTIVE-STATUS TO ACCT-ACTIVE-STATUS
        Cobol.move(expAcctActiveStatus, acctActiveStatus, CS);
        // MOVE EXP-ACCT-CURR-BAL TO ACCT-CURR-BAL
        Cobol.move(expAcctCurrBal, acctCurrBal, CS);
        // MOVE EXP-ACCT-CREDIT-LIMIT TO ACCT-CREDIT-LIMIT
        Cobol.move(expAcctCreditLimit, acctCreditLimit, CS);
        // MOVE EXP-ACCT-CASH-CREDIT-LIMIT TO ACCT-CASH-CREDIT-LIMIT
        Cobol.move(expAcctCashCreditLimit, acctCashCreditLimit, CS);
        // MOVE EXP-ACCT-OPEN-DATE TO ACCT-OPEN-DATE
        Cobol.move(expAcctOpenDate, acctOpenDate, CS);
        // MOVE EXP-ACCT-EXPIRAION-DATE TO ACCT-EXPIRAION-DATE
        Cobol.move(expAcctExpiraionDate, acctExpiraionDate, CS);
        // MOVE EXP-ACCT-REISSUE-DATE TO ACCT-REISSUE-DATE
        Cobol.move(expAcctReissueDate, acctReissueDate, CS);
        // MOVE EXP-ACCT-CURR-CYC-CREDIT TO ACCT-CURR-CYC-CREDIT
        Cobol.move(expAcctCurrCycCredit, acctCurrCycCredit, CS);
        // MOVE EXP-ACCT-CURR-CYC-DEBIT TO ACCT-CURR-CYC-DEBIT
        Cobol.move(expAcctCurrCycDebit, acctCurrCycDebit, CS);
        // MOVE EXP-ACCT-ADDR-ZIP TO ACCT-ADDR-ZIP
        Cobol.move(expAcctAddrZip, acctAddrZip, CS);
        // MOVE EXP-ACCT-GROUP-ID TO ACCT-GROUP-ID
        Cobol.move(expAcctGroupId, acctGroupId, CS);
        // WRITE ACCOUNT-RECORD
        String st13 = ACCOUNT_OUTPUT.write(300);
        Cobol.move(st13, wsAccountStatus, CS);
        // IF NOT WS-ACCOUNT-OK
        if (!(isWsAccountOk())) {
            // DISPLAY 'ERROR: Writing account record, Status: ' WS-ACCOUNT-STATUS
            Sysout.display("ERROR: Writing account record, Status: ", Cobol.displayText(wsAccountStatus, CS));
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // ADD 1 TO WS-ACCOUNT-RECORDS-IMPORTED
        BigDecimal t14 = D1;
        Cobol.store(wsAccountRecordsImported, Cobol.receiverNum(wsAccountRecordsImported, CS).add(t14), false, CS);
    }

    /** 2500-PROCESS-XREF-RECORD. */
    private void p2500ProcessXrefRecord() {
        // INITIALIZE CARD-XREF-RECORD
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(cardXrefRecord.storage(), cardXrefRecord.offset() + 0, 16, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(cardXrefRecord.storage(), cardXrefRecord.offset() + 16, 9, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(cardXrefRecord.storage(), cardXrefRecord.offset() + 25, 11, 0, false, false, false), CS);
        // MOVE EXP-XREF-CARD-NUM TO XREF-CARD-NUM
        Cobol.move(expXrefCardNum, xrefCardNum, CS);
        // MOVE EXP-XREF-CUST-ID TO XREF-CUST-ID
        Cobol.move(expXrefCustId, xrefCustId, CS);
        // MOVE EXP-XREF-ACCT-ID TO XREF-ACCT-ID
        Cobol.move(expXrefAcctId, xrefAcctId, CS);
        // WRITE CARD-XREF-RECORD
        String st16 = XREF_OUTPUT.write(50);
        Cobol.move(st16, wsXrefStatus, CS);
        // IF NOT WS-XREF-OK
        if (!(isWsXrefOk())) {
            // DISPLAY 'ERROR: Writing xref record, Status: ' WS-XREF-STATUS
            Sysout.display("ERROR: Writing xref record, Status: ", Cobol.displayText(wsXrefStatus, CS));
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // ADD 1 TO WS-XREF-RECORDS-IMPORTED
        BigDecimal t17 = D1;
        Cobol.store(wsXrefRecordsImported, Cobol.receiverNum(wsXrefRecordsImported, CS).add(t17), false, CS);
    }

    /** 2600-PROCESS-TRAN-RECORD. */
    private void p2600ProcessTranRecord() {
        // INITIALIZE TRAN-RECORD
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(tranRecord.storage(), tranRecord.offset() + 0, 16, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(tranRecord.storage(), tranRecord.offset() + 16, 2, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(tranRecord.storage(), tranRecord.offset() + 18, 4, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(tranRecord.storage(), tranRecord.offset() + 22, 10, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(tranRecord.storage(), tranRecord.offset() + 32, 100, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(tranRecord.storage(), tranRecord.offset() + 132, 11, 2, true, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(tranRecord.storage(), tranRecord.offset() + 143, 9, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(tranRecord.storage(), tranRecord.offset() + 152, 50, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(tranRecord.storage(), tranRecord.offset() + 202, 50, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(tranRecord.storage(), tranRecord.offset() + 252, 10, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(tranRecord.storage(), tranRecord.offset() + 262, 16, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(tranRecord.storage(), tranRecord.offset() + 278, 26, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(tranRecord.storage(), tranRecord.offset() + 304, 26, false), CS);
        // MOVE EXP-TRAN-ID TO TRAN-ID
        Cobol.move(expTranId, tranId, CS);
        // MOVE EXP-TRAN-TYPE-CD TO TRAN-TYPE-CD
        Cobol.move(expTranTypeCd, tranTypeCd, CS);
        // MOVE EXP-TRAN-CAT-CD TO TRAN-CAT-CD
        Cobol.move(expTranCatCd, tranCatCd, CS);
        // MOVE EXP-TRAN-SOURCE TO TRAN-SOURCE
        Cobol.move(expTranSource, tranSource, CS);
        // MOVE EXP-TRAN-DESC TO TRAN-DESC
        Cobol.move(expTranDesc, tranDesc, CS);
        // MOVE EXP-TRAN-AMT TO TRAN-AMT
        Cobol.move(expTranAmt, tranAmt, CS);
        // MOVE EXP-TRAN-MERCHANT-ID TO TRAN-MERCHANT-ID
        Cobol.move(expTranMerchantId, tranMerchantId, CS);
        // MOVE EXP-TRAN-MERCHANT-NAME TO TRAN-MERCHANT-NAME
        Cobol.move(expTranMerchantName, tranMerchantName, CS);
        // MOVE EXP-TRAN-MERCHANT-CITY TO TRAN-MERCHANT-CITY
        Cobol.move(expTranMerchantCity, tranMerchantCity, CS);
        // MOVE EXP-TRAN-MERCHANT-ZIP TO TRAN-MERCHANT-ZIP
        Cobol.move(expTranMerchantZip, tranMerchantZip, CS);
        // MOVE EXP-TRAN-CARD-NUM TO TRAN-CARD-NUM
        Cobol.move(expTranCardNum, tranCardNum, CS);
        // MOVE EXP-TRAN-ORIG-TS TO TRAN-ORIG-TS
        Cobol.move(expTranOrigTs, tranOrigTs, CS);
        // MOVE EXP-TRAN-PROC-TS TO TRAN-PROC-TS
        Cobol.move(expTranProcTs, tranProcTs, CS);
        // WRITE TRAN-RECORD
        String st19 = TRANSACTION_OUTPUT.write(350);
        Cobol.move(st19, wsTransactionStatus, CS);
        // IF NOT WS-TRANSACTION-OK
        if (!(isWsTransactionOk())) {
            // DISPLAY 'ERROR: Writing transaction record, Status: ' WS-TRANSACTION-STATUS
            Sysout.display("ERROR: Writing transaction record, Status: ", Cobol.displayText(wsTransactionStatus, CS));
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // ADD 1 TO WS-TRAN-RECORDS-IMPORTED
        BigDecimal t20 = D1;
        Cobol.store(wsTranRecordsImported, Cobol.receiverNum(wsTranRecordsImported, CS).add(t20), false, CS);
    }

    /** 2650-PROCESS-CARD-RECORD. */
    private void p2650ProcessCardRecord() {
        // INITIALIZE CARD-RECORD
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(cardRecord.storage(), cardRecord.offset() + 0, 16, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(cardRecord.storage(), cardRecord.offset() + 16, 11, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(cardRecord.storage(), cardRecord.offset() + 27, 3, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(cardRecord.storage(), cardRecord.offset() + 30, 50, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(cardRecord.storage(), cardRecord.offset() + 80, 10, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(cardRecord.storage(), cardRecord.offset() + 90, 1, false), CS);
        // MOVE EXP-CARD-NUM TO CARD-NUM
        Cobol.move(expCardNum, cardNum, CS);
        // MOVE EXP-CARD-ACCT-ID TO CARD-ACCT-ID
        Cobol.move(expCardAcctId, cardAcctId, CS);
        // MOVE EXP-CARD-CVV-CD TO CARD-CVV-CD
        Cobol.move(expCardCvvCd, cardCvvCd, CS);
        // MOVE EXP-CARD-EMBOSSED-NAME TO CARD-EMBOSSED-NAME
        Cobol.move(expCardEmbossedName, cardEmbossedName, CS);
        // MOVE EXP-CARD-EXPIRAION-DATE TO CARD-EXPIRAION-DATE
        Cobol.move(expCardExpiraionDate, cardExpiraionDate, CS);
        // MOVE EXP-CARD-ACTIVE-STATUS TO CARD-ACTIVE-STATUS
        Cobol.move(expCardActiveStatus, cardActiveStatus, CS);
        // WRITE CARD-RECORD
        String st22 = CARD_OUTPUT.write(150);
        Cobol.move(st22, wsCardStatus, CS);
        // IF NOT WS-CARD-OK
        if (!(isWsCardOk())) {
            // DISPLAY 'ERROR: Writing card record, Status: ' WS-CARD-STATUS
            Sysout.display("ERROR: Writing card record, Status: ", Cobol.displayText(wsCardStatus, CS));
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // ADD 1 TO WS-CARD-RECORDS-IMPORTED
        BigDecimal t23 = D1;
        Cobol.store(wsCardRecordsImported, Cobol.receiverNum(wsCardRecordsImported, CS).add(t23), false, CS);
    }

    /** 2700-PROCESS-UNKNOWN-RECORD. */
    private void p2700ProcessUnknownRecord() {
        // ADD 1 TO WS-UNKNOWN-RECORD-TYPE-COUNT
        BigDecimal t25 = D1;
        Cobol.store(wsUnknownRecordTypeCount, Cobol.receiverNum(wsUnknownRecordTypeCount, CS).add(t25), false, CS);
        // MOVE FUNCTION CURRENT-DATE TO ERR-TIMESTAMP
        Cobol.move(clock.currentDate(), errTimestamp, CS);
        // MOVE EXPORT-REC-TYPE TO ERR-RECORD-TYPE
        errRecordType = exportRecType;
        // MOVE EXPORT-SEQUENCE-NUM TO ERR-SEQUENCE
        errSequence = Cobol.zoned(BigDecimal.valueOf(exportSequenceNum), 7, 0, false, false, CS);
        // MOVE 'Unknown record type encountered' TO ERR-MESSAGE
        errMessage = "Unknown record type encountered                   ";
        // PERFORM 2750-WRITE-ERROR
        p2750WriteError();
    }

    /** 2750-WRITE-ERROR. */
    private void p2750WriteError() {
        // WRITE ERROR-OUTPUT-RECORD FROM WS-ERROR-RECORD
        pack_wsErrorRecord();
        Cobol.move(wsErrorRecord, errorOutputRecord, CS);
        String st27 = ERROR_OUTPUT.write(132);
        Cobol.move(st27, wsErrorStatus, CS);
        // IF NOT WS-ERROR-OK
        if (!(isWsErrorOk())) {
            // DISPLAY 'ERROR: Writing error record, Status: ' WS-ERROR-STATUS
            Sysout.display("ERROR: Writing error record, Status: ", Cobol.displayText(wsErrorStatus, CS));
        }
        // ADD 1 TO WS-ERROR-RECORDS-WRITTEN
        BigDecimal t28 = D1;
        Cobol.store(wsErrorRecordsWritten, Cobol.receiverNum(wsErrorRecordsWritten, CS).add(t28), false, CS);
    }

    /** 3000-VALIDATE-IMPORT. */
    private void p3000ValidateImport() {
        // DISPLAY 'CBIMPORT: Import validation completed'
        Sysout.display("CBIMPORT: Import validation completed");
        // DISPLAY 'CBIMPORT: No validation errors detected'
        Sysout.display("CBIMPORT: No validation errors detected");
    }

    /** 4000-FINALIZE. */
    private void p4000Finalize() {
        // CLOSE EXPORT-INPUT
        if (true) throw new Hole("line 457: CLOSE EXPORT-INPUT: EXPORT-SEQUENCE-NUM is not defined in a record of file EXPORT-INPUT (IBM: a key item is in the file's own record)");
        // CLOSE CUSTOMER-OUTPUT
        String st31 = CUSTOMER_OUTPUT.close();
        Cobol.move(st31, wsCustomerStatus, CS);
        // CLOSE ACCOUNT-OUTPUT
        String st32 = ACCOUNT_OUTPUT.close();
        Cobol.move(st32, wsAccountStatus, CS);
        // CLOSE XREF-OUTPUT
        String st33 = XREF_OUTPUT.close();
        Cobol.move(st33, wsXrefStatus, CS);
        // CLOSE TRANSACTION-OUTPUT
        String st34 = TRANSACTION_OUTPUT.close();
        Cobol.move(st34, wsTransactionStatus, CS);
        // CLOSE CARD-OUTPUT
        String st35 = CARD_OUTPUT.close();
        Cobol.move(st35, wsCardStatus, CS);
        // CLOSE ERROR-OUTPUT
        String st36 = ERROR_OUTPUT.close();
        Cobol.move(st36, wsErrorStatus, CS);
        // DISPLAY 'CBIMPORT: Import completed'
        Sysout.display("CBIMPORT: Import completed");
        // DISPLAY 'CBIMPORT: Total Records Read: ' WS-TOTAL-RECORDS-READ
        Sysout.display("CBIMPORT: Total Records Read: ", Cobol.displayText(wsTotalRecordsRead, CS));
        // DISPLAY 'CBIMPORT: Customers Imported: ' WS-CUSTOMER-RECORDS-IMPORTED
        Sysout.display("CBIMPORT: Customers Imported: ", Cobol.displayText(wsCustomerRecordsImported, CS));
        // DISPLAY 'CBIMPORT: Accounts Imported: ' WS-ACCOUNT-RECORDS-IMPORTED
        Sysout.display("CBIMPORT: Accounts Imported: ", Cobol.displayText(wsAccountRecordsImported, CS));
        // DISPLAY 'CBIMPORT: XRefs Imported: ' WS-XREF-RECORDS-IMPORTED
        Sysout.display("CBIMPORT: XRefs Imported: ", Cobol.displayText(wsXrefRecordsImported, CS));
        // DISPLAY 'CBIMPORT: Transactions Imported: ' WS-TRAN-RECORDS-IMPORTED
        Sysout.display("CBIMPORT: Transactions Imported: ", Cobol.displayText(wsTranRecordsImported, CS));
        // DISPLAY 'CBIMPORT: Cards Imported: ' WS-CARD-RECORDS-IMPORTED
        Sysout.display("CBIMPORT: Cards Imported: ", Cobol.displayText(wsCardRecordsImported, CS));
        // DISPLAY 'CBIMPORT: Errors Written: ' WS-ERROR-RECORDS-WRITTEN
        Sysout.display("CBIMPORT: Errors Written: ", Cobol.displayText(wsErrorRecordsWritten, CS));
        // DISPLAY 'CBIMPORT: Unknown Record Types: ' WS-UNKNOWN-RECORD-TYPE-COUNT
        Sysout.display("CBIMPORT: Unknown Record Types: ", Cobol.displayText(wsUnknownRecordTypeCount, CS));
    }

    /** 9999-ABEND-PROGRAM. */
    private void p9999AbendProgram() {
        // DISPLAY 'CBIMPORT: ABENDING PROGRAM'
        Sysout.display("CBIMPORT: ABENDING PROGRAM");
        // CALL 'CEE3ABD'
        if (true) throw CobolAbend.user(0, "CEE3ABD");
    }

    /** 88 WS-EXPORT-OK of WS-EXPORT-STATUS. */
    private boolean isWsExportOk() { return wsExportStatus.equals("00"); }

    /** 88 WS-CUSTOMER-OK of WS-CUSTOMER-STATUS. */
    private boolean isWsCustomerOk() { return Cobol.compare(wsCustomerStatus, "00", CS) == 0; }

    /** 88 WS-ACCOUNT-OK of WS-ACCOUNT-STATUS. */
    private boolean isWsAccountOk() { return Cobol.compare(wsAccountStatus, "00", CS) == 0; }

    /** 88 WS-XREF-OK of WS-XREF-STATUS. */
    private boolean isWsXrefOk() { return Cobol.compare(wsXrefStatus, "00", CS) == 0; }

    /** 88 WS-TRANSACTION-OK of WS-TRANSACTION-STATUS. */
    private boolean isWsTransactionOk() { return Cobol.compare(wsTransactionStatus, "00", CS) == 0; }

    /** 88 WS-CARD-OK of WS-CARD-STATUS. */
    private boolean isWsCardOk() { return Cobol.compare(wsCardStatus, "00", CS) == 0; }

    /** 88 WS-ERROR-OK of WS-ERROR-STATUS. */
    private boolean isWsErrorOk() { return Cobol.compare(wsErrorStatus, "00", CS) == 0; }

    /** 88 WS-EXPORT-EOF of WS-EXPORT-STATUS. */
    private boolean isWsExportEof() { return wsExportStatus.equals("10"); }

}
