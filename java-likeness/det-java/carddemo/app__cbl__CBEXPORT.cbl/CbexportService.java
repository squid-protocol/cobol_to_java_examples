// gitgalaxy-det-port: COBOL CBEXPORT (CBEXPORT.cbl), translated by rule, statement for statement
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
import com.gitgalaxy.modernized.entity.vsam.*;
import com.gitgalaxy.modernized.entity.vsam.AccountRecord;
import com.gitgalaxy.modernized.entity.vsam.CardRecord;
import com.gitgalaxy.modernized.entity.vsam.CardXrefRecord;
import com.gitgalaxy.modernized.entity.vsam.CustomerRecord;
import com.gitgalaxy.modernized.entity.vsam.TranRecord;
import com.gitgalaxy.modernized.repository.vsam.AccountRecordRepository;
import com.gitgalaxy.modernized.repository.vsam.CardRecordRepository;
import com.gitgalaxy.modernized.repository.vsam.CardXrefRecordRepository;
import com.gitgalaxy.modernized.repository.vsam.CustomerRecordRepository;
import com.gitgalaxy.modernized.repository.vsam.TranRecordRepository;
import java.math.BigDecimal;
import java.nio.charset.Charset;
import java.util.Base64;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * CBEXPORT: a deterministic port (gitgalaxy/tools/cobol_to_java/det). Storage is the program's own bytes;
 * each statement is the runtime's (cobolrt) rule for it; untranslated statements throw Hole.
 * Statements: 224, translated 217, holes 7.
 */
@Service
public class CbexportService extends DetProgram implements CbexportServicePort {

    private static final Charset CS = Cobol.recordCharset(CobolRecords.charset());
    public static final String COBOLRT_VERSION = "0.1.0";
    public static final CobolProfile PROFILE = new CobolProfile(CobolProfile.TruncMode.STD, CobolProfile.NumprocMode.NOPFD, CobolProfile.ArithMode.COMPAT, false, false, false, "IBM037", CobolProfile.ZonedataMode.PFD);
    private static final BigDecimal D1 = new BigDecimal("1");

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
    private static final byte[] IMAGE_s_EXPORT_OUTPUT_RECORD = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_EXPORT_RECORD = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgAAAAACAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_WS_FILE_STATUS_AREA = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_WS_EXPORT_CONTROL = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAwMDAwMDAwMDA="));
    private static final byte[] IMAGE_s_WS_TIMESTAMP_FIELDS = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDAwMDAwMDAwMA=="));
    private static final byte[] IMAGE_s_WS_EXPORT_STATISTICS = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAw"));
    private static final byte[] IMAGE_s_GG_RETURN_CODE = Base64.getDecoder().decode(String.join("",
            "AAA="));
    private final Storage s_CUSTOMER_RECORD = new Storage(IMAGE_s_CUSTOMER_RECORD.length);
    private final Storage s_ACCOUNT_RECORD = new Storage(IMAGE_s_ACCOUNT_RECORD.length);
    private final Storage s_CARD_XREF_RECORD = new Storage(IMAGE_s_CARD_XREF_RECORD.length);
    private final Storage s_TRAN_RECORD = new Storage(IMAGE_s_TRAN_RECORD.length);
    private final Storage s_CARD_RECORD = new Storage(IMAGE_s_CARD_RECORD.length);
    private final Storage s_EXPORT_OUTPUT_RECORD = new Storage(IMAGE_s_EXPORT_OUTPUT_RECORD.length);
    private final Storage s_EXPORT_RECORD = new Storage(IMAGE_s_EXPORT_RECORD.length);
    private final Storage s_WS_FILE_STATUS_AREA = new Storage(IMAGE_s_WS_FILE_STATUS_AREA.length);
    private final Storage s_WS_EXPORT_CONTROL = new Storage(IMAGE_s_WS_EXPORT_CONTROL.length);
    private final Storage s_WS_TIMESTAMP_FIELDS = new Storage(IMAGE_s_WS_TIMESTAMP_FIELDS.length);
    private final Storage s_WS_EXPORT_STATISTICS = new Storage(IMAGE_s_WS_EXPORT_STATISTICS.length);
    private final Storage s_GG_RETURN_CODE = new Storage(IMAGE_s_GG_RETURN_CODE.length);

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
    private final Field filler20 = Field.alphanumeric(s_CUSTOMER_RECORD, 332, 168, false);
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
    private final Field filler34 = Field.alphanumeric(s_ACCOUNT_RECORD, 122, 178, false);
    private final Field cardXrefRecord = Field.group(s_CARD_XREF_RECORD, 0, 50);
    private final Field xrefCardNum = Field.alphanumeric(s_CARD_XREF_RECORD, 0, 16, false);
    private final Field xrefCustId = Field.zoned(s_CARD_XREF_RECORD, 16, 9, 0, false, false, false);
    private final Field xrefAcctId = Field.zoned(s_CARD_XREF_RECORD, 25, 11, 0, false, false, false);
    private final Field filler39 = Field.alphanumeric(s_CARD_XREF_RECORD, 36, 14, false);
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
    private final Field filler54 = Field.alphanumeric(s_TRAN_RECORD, 330, 20, false);
    private final Field cardRecord = Field.group(s_CARD_RECORD, 0, 150);
    private final Field cardNum = Field.alphanumeric(s_CARD_RECORD, 0, 16, false);
    private final Field cardAcctId = Field.zoned(s_CARD_RECORD, 16, 11, 0, false, false, false);
    private final Field cardCvvCd = Field.zoned(s_CARD_RECORD, 27, 3, 0, false, false, false);
    private final Field cardEmbossedName = Field.alphanumeric(s_CARD_RECORD, 30, 50, false);
    private final Field cardExpiraionDate = Field.alphanumeric(s_CARD_RECORD, 80, 10, false);
    private final Field cardActiveStatus = Field.alphanumeric(s_CARD_RECORD, 90, 1, false);
    private final Field filler62 = Field.alphanumeric(s_CARD_RECORD, 91, 59, false);
    private final Field exportOutputRecord = Field.alphanumeric(s_EXPORT_OUTPUT_RECORD, 0, 500, false);
    private final Field exportRecord = Field.group(s_EXPORT_RECORD, 0, 500);
    private final Field exportTimestamp = Field.alphanumeric(s_EXPORT_RECORD, 1, 26, false);
    private final Field exportTimestampR = Field.group(s_EXPORT_RECORD, 1, 26);
    private final Field exportDate = Field.alphanumeric(s_EXPORT_RECORD, 1, 10, false);
    private final Field exportDateTimeSep = Field.alphanumeric(s_EXPORT_RECORD, 11, 1, false);
    private final Field exportTime = Field.alphanumeric(s_EXPORT_RECORD, 12, 15, false);
    private final Field exportSequenceNum = Field.binary(s_EXPORT_RECORD, 27, 9, 0, false, false);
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
    private final Field filler93 = Field.alphanumeric(s_EXPORT_RECORD, 366, 134, false);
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
    private final Field filler107 = Field.alphanumeric(s_EXPORT_RECORD, 148, 352, false);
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
    private final Field filler122 = Field.alphanumeric(s_EXPORT_RECORD, 360, 140, false);
    private final Field exportCardXrefData = Field.group(s_EXPORT_RECORD, 40, 460);
    private final Field expXrefCardNum = Field.alphanumeric(s_EXPORT_RECORD, 40, 16, false);
    private final Field expXrefCustId = Field.zoned(s_EXPORT_RECORD, 56, 9, 0, false, false, false);
    private final Field expXrefAcctId = Field.binary(s_EXPORT_RECORD, 65, 11, 0, false, false);
    private final Field filler127 = Field.alphanumeric(s_EXPORT_RECORD, 73, 427, false);
    private final Field exportCardData = Field.group(s_EXPORT_RECORD, 40, 460);
    private final Field expCardNum = Field.alphanumeric(s_EXPORT_RECORD, 40, 16, false);
    private final Field expCardAcctId = Field.binary(s_EXPORT_RECORD, 56, 11, 0, false, false);
    private final Field expCardCvvCd = Field.binary(s_EXPORT_RECORD, 64, 3, 0, false, false);
    private final Field expCardEmbossedName = Field.alphanumeric(s_EXPORT_RECORD, 66, 50, false);
    private final Field expCardExpiraionDate = Field.alphanumeric(s_EXPORT_RECORD, 116, 10, false);
    private final Field expCardActiveStatus = Field.alphanumeric(s_EXPORT_RECORD, 126, 1, false);
    private final Field filler135 = Field.alphanumeric(s_EXPORT_RECORD, 127, 373, false);
    private final Field wsFileStatusArea = Field.group(s_WS_FILE_STATUS_AREA, 0, 12);
    private final Field wsCustomerStatus = Field.alphanumeric(s_WS_FILE_STATUS_AREA, 0, 2, false);
    private final Field wsAccountStatus = Field.alphanumeric(s_WS_FILE_STATUS_AREA, 2, 2, false);
    private final Field wsXrefStatus = Field.alphanumeric(s_WS_FILE_STATUS_AREA, 4, 2, false);
    private final Field wsTransactionStatus = Field.alphanumeric(s_WS_FILE_STATUS_AREA, 6, 2, false);
    private final Field wsCardStatus = Field.alphanumeric(s_WS_FILE_STATUS_AREA, 8, 2, false);
    private final Field wsExportControl = Field.group(s_WS_EXPORT_CONTROL, 0, 53);
    private final Field wsExportDate = Field.alphanumeric(s_WS_EXPORT_CONTROL, 0, 10, false);
    private final Field wsExportTime = Field.alphanumeric(s_WS_EXPORT_CONTROL, 10, 8, false);
    private final Field wsFormattedTimestamp = Field.alphanumeric(s_WS_EXPORT_CONTROL, 18, 26, false);
    private final Field wsTimestampFields = Field.group(s_WS_TIMESTAMP_FIELDS, 0, 16);
    private final Field wsCurrentDate = Field.group(s_WS_TIMESTAMP_FIELDS, 0, 8);
    private final Field wsCurrYear = Field.zoned(s_WS_TIMESTAMP_FIELDS, 0, 4, 0, false, false, false);
    private final Field wsCurrMonth = Field.zoned(s_WS_TIMESTAMP_FIELDS, 4, 2, 0, false, false, false);
    private final Field wsCurrDay = Field.zoned(s_WS_TIMESTAMP_FIELDS, 6, 2, 0, false, false, false);
    private final Field wsCurrentTime = Field.group(s_WS_TIMESTAMP_FIELDS, 8, 8);
    private final Field wsCurrHour = Field.zoned(s_WS_TIMESTAMP_FIELDS, 8, 2, 0, false, false, false);
    private final Field wsCurrMinute = Field.zoned(s_WS_TIMESTAMP_FIELDS, 10, 2, 0, false, false, false);
    private final Field wsCurrSecond = Field.zoned(s_WS_TIMESTAMP_FIELDS, 12, 2, 0, false, false, false);
    private final Field wsCurrHundredth = Field.zoned(s_WS_TIMESTAMP_FIELDS, 14, 2, 0, false, false, false);
    private final Field wsExportStatistics = Field.group(s_WS_EXPORT_STATISTICS, 0, 54);
    private final Field wsCustomerRecordsExported = Field.zoned(s_WS_EXPORT_STATISTICS, 0, 9, 0, false, false, false);
    private final Field wsAccountRecordsExported = Field.zoned(s_WS_EXPORT_STATISTICS, 9, 9, 0, false, false, false);
    private final Field wsXrefRecordsExported = Field.zoned(s_WS_EXPORT_STATISTICS, 18, 9, 0, false, false, false);
    private final Field wsTranRecordsExported = Field.zoned(s_WS_EXPORT_STATISTICS, 27, 9, 0, false, false, false);
    private final Field wsCardRecordsExported = Field.zoned(s_WS_EXPORT_STATISTICS, 36, 9, 0, false, false, false);
    private final Field wsTotalRecordsExported = Field.zoned(s_WS_EXPORT_STATISTICS, 45, 9, 0, false, false, false);
    private final Field ggReturnCode = Field.binary(s_GG_RETURN_CODE, 0, 4, 0, true, false);
    private String exportRecType;  // EXPORT-REC-TYPE PIC X(1)
    private String exportBranchId;  // EXPORT-BRANCH-ID PIC X(4)
    private String exportRegionCode;  // EXPORT-REGION-CODE PIC X(5)
    private String wsExportStatus;  // WS-EXPORT-STATUS PIC X(02)
    private BigDecimal wsSequenceCounter;  // WS-SEQUENCE-COUNTER PIC 9(09) DISPLAY
    /** EXPORT-RECORD's bytes, its typed fields written into them first. */
    private Field pack_exportRecord() {
        Cobol.putText(Field.alphanumeric(s_EXPORT_RECORD, 0, 1, false), exportRecType, CS);
        Cobol.putText(Field.alphanumeric(s_EXPORT_RECORD, 31, 4, false), exportBranchId, CS);
        Cobol.putText(Field.alphanumeric(s_EXPORT_RECORD, 35, 5, false), exportRegionCode, CS);
        return exportRecord;
    }

    /** EXPORT-RECORD's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_exportRecord() {
        exportRecType = Cobol.text(Field.alphanumeric(s_EXPORT_RECORD, 0, 1, false), CS);
        exportBranchId = Cobol.text(Field.alphanumeric(s_EXPORT_RECORD, 31, 4, false), CS);
        exportRegionCode = Cobol.text(Field.alphanumeric(s_EXPORT_RECORD, 35, 5, false), CS);
    }


    private static Integer id_CustomerRecord(byte[] rec) {
        Storage s = Storage.of(rec);
        return Cobol.num(Field.zoned(s, 0, 9, 0, false, false, false), CS).intValue();
    }

    private static Long id_AccountRecord(byte[] rec) {
        Storage s = Storage.of(rec);
        return Cobol.num(Field.zoned(s, 0, 11, 0, false, false, false), CS).longValue();
    }

    private static String id_CardXrefRecord(byte[] rec) {
        Storage s = Storage.of(rec);
        return Cobol.text(Field.alphanumeric(s, 0, 16, false), CS);
    }

    private static String id_TranRecord(byte[] rec) {
        Storage s = Storage.of(rec);
        return Cobol.text(Field.alphanumeric(s, 0, 16, false), CS);
    }

    private static String id_CardRecord(byte[] rec) {
        Storage s = Storage.of(rec);
        return Cobol.text(Field.alphanumeric(s, 0, 16, false), CS);
    }

    private DetFiles.DetFile CUSTOMER_INPUT;
    private DetFiles.DetFile ACCOUNT_INPUT;
    private DetFiles.DetFile XREF_INPUT;
    private DetFiles.DetFile TRANSACTION_INPUT;
    private DetFiles.DetFile CARD_INPUT;

    private final CustomerRecordRepository customerRecordRepository;
    private final AccountRecordRepository accountRecordRepository;
    private final CardXrefRecordRepository cardXrefRecordRepository;
    private final TranRecordRepository tranRecordRepository;
    private final CardRecordRepository cardRecordRepository;
    private final DatasetResolver datasets;
    private final CobolFiles files;
    private final MainframeClock clock;

    public CbexportService(CustomerRecordRepository customerRecordRepository, AccountRecordRepository accountRecordRepository, CardXrefRecordRepository cardXrefRecordRepository, TranRecordRepository tranRecordRepository, CardRecordRepository cardRecordRepository, DatasetResolver datasets, CobolFiles files, MainframeClock clock) {
        this.customerRecordRepository = customerRecordRepository;
        this.accountRecordRepository = accountRecordRepository;
        this.cardXrefRecordRepository = cardXrefRecordRepository;
        this.tranRecordRepository = tranRecordRepository;
        this.cardRecordRepository = cardRecordRepository;
        this.datasets = datasets;
        this.files = files;
        this.clock = clock;
    }

    /** WORKING-STORAGE (and every storage) as its VALUE clauses set it: each entry point starts from here. */
    private void initialState() {
        System.arraycopy(IMAGE_s_CUSTOMER_RECORD, 0, s_CUSTOMER_RECORD.bytes, 0, IMAGE_s_CUSTOMER_RECORD.length);
        System.arraycopy(IMAGE_s_ACCOUNT_RECORD, 0, s_ACCOUNT_RECORD.bytes, 0, IMAGE_s_ACCOUNT_RECORD.length);
        System.arraycopy(IMAGE_s_CARD_XREF_RECORD, 0, s_CARD_XREF_RECORD.bytes, 0, IMAGE_s_CARD_XREF_RECORD.length);
        System.arraycopy(IMAGE_s_TRAN_RECORD, 0, s_TRAN_RECORD.bytes, 0, IMAGE_s_TRAN_RECORD.length);
        System.arraycopy(IMAGE_s_CARD_RECORD, 0, s_CARD_RECORD.bytes, 0, IMAGE_s_CARD_RECORD.length);
        System.arraycopy(IMAGE_s_EXPORT_OUTPUT_RECORD, 0, s_EXPORT_OUTPUT_RECORD.bytes, 0, IMAGE_s_EXPORT_OUTPUT_RECORD.length);
        System.arraycopy(IMAGE_s_EXPORT_RECORD, 0, s_EXPORT_RECORD.bytes, 0, IMAGE_s_EXPORT_RECORD.length);
        System.arraycopy(IMAGE_s_WS_FILE_STATUS_AREA, 0, s_WS_FILE_STATUS_AREA.bytes, 0, IMAGE_s_WS_FILE_STATUS_AREA.length);
        System.arraycopy(IMAGE_s_WS_EXPORT_CONTROL, 0, s_WS_EXPORT_CONTROL.bytes, 0, IMAGE_s_WS_EXPORT_CONTROL.length);
        System.arraycopy(IMAGE_s_WS_TIMESTAMP_FIELDS, 0, s_WS_TIMESTAMP_FIELDS.bytes, 0, IMAGE_s_WS_TIMESTAMP_FIELDS.length);
        System.arraycopy(IMAGE_s_WS_EXPORT_STATISTICS, 0, s_WS_EXPORT_STATISTICS.bytes, 0, IMAGE_s_WS_EXPORT_STATISTICS.length);
        System.arraycopy(IMAGE_s_GG_RETURN_CODE, 0, s_GG_RETURN_CODE.bytes, 0, IMAGE_s_GG_RETURN_CODE.length);
        exportRecType = " ";
        exportBranchId = "    ";
        exportRegionCode = "     ";
        wsExportStatus = "  ";
        wsSequenceCounter = new BigDecimal("0");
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
            CUSTOMER_INPUT = new DetFiles.Indexed<CustomerRecord>(files, "CUSTFILE", s_CUSTOMER_RECORD, 0, 500, 0, 9, customerRecordRepository::findAll, e -> e.toRecord(CS), b -> CustomerRecord.fromRecord(b, CS), customerRecordRepository::save, CS).withFindById(rec -> customerRecordRepository.findById(id_CustomerRecord(rec)));
            ACCOUNT_INPUT = new DetFiles.Indexed<AccountRecord>(files, "ACCTFILE", s_ACCOUNT_RECORD, 0, 300, 0, 11, accountRecordRepository::findAll, e -> e.toRecord(CS), b -> AccountRecord.fromRecord(b, CS), accountRecordRepository::save, CS).withFindById(rec -> accountRecordRepository.findById(id_AccountRecord(rec)));
            XREF_INPUT = new DetFiles.Indexed<CardXrefRecord>(files, "XREFFILE", s_CARD_XREF_RECORD, 0, 50, 0, 16, cardXrefRecordRepository::findAll, e -> e.toRecord(CS), b -> CardXrefRecord.fromRecord(b, CS), cardXrefRecordRepository::save, CS).withFindById(rec -> cardXrefRecordRepository.findById(id_CardXrefRecord(rec)));
            TRANSACTION_INPUT = new DetFiles.Indexed<TranRecord>(files, "TRANSACT", s_TRAN_RECORD, 0, 350, 0, 16, tranRecordRepository::findAll, e -> e.toRecord(CS), b -> TranRecord.fromRecord(b, CS), tranRecordRepository::save, CS).withFindById(rec -> tranRecordRepository.findById(id_TranRecord(rec)));
            CARD_INPUT = new DetFiles.Indexed<CardRecord>(files, "CARDFILE", s_CARD_RECORD, 0, 150, 0, 16, cardRecordRepository::findAll, e -> e.toRecord(CS), b -> CardRecord.fromRecord(b, CS), cardRecordRepository::save, CS).withFindById(rec -> cardRecordRepository.findById(id_CardRecord(rec)));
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
        p1050GenerateTimestamp();
        p1100OpenFiles();
        p2000ExportCustomers();
        p2100ReadCustomerRecord();
        p2200CreateCustomerExpRec();
        p3000ExportAccounts();
        p3100ReadAccountRecord();
        p3200CreateAccountExpRec();
        p4000ExportXrefs();
        p4100ReadXrefRecord();
        p4200CreateXrefExportRecord();
        p5000ExportTransactions();
        p5100ReadTransactionRecord();
        p5200CreateTranExpRec();
        p5500ExportCards();
        p5600ReadCardRecord();
        p5700CreateCardExportRecord();
        p6000Finalize();
        p9999AbendProgram();
    }

    /** 0000-MAIN-PROCESSING. */
    private void p0000MainProcessing() {
        // PERFORM 1000-INITIALIZE
        p1000Initialize();
        // PERFORM 2000-EXPORT-CUSTOMERS
        p2000ExportCustomers();
        // PERFORM 3000-EXPORT-ACCOUNTS
        p3000ExportAccounts();
        // PERFORM 4000-EXPORT-XREFS
        p4000ExportXrefs();
        // PERFORM 5000-EXPORT-TRANSACTIONS
        p5000ExportTransactions();
        // PERFORM 5500-EXPORT-CARDS
        p5500ExportCards();
        // PERFORM 6000-FINALIZE
        p6000Finalize();
        // GOBACK
        if (true) throw new Goback();
    }

    /** 1000-INITIALIZE. */
    private void p1000Initialize() {
        // DISPLAY 'CBEXPORT: Starting Customer Data Export'
        Sysout.display("CBEXPORT: Starting Customer Data Export");
        // PERFORM 1050-GENERATE-TIMESTAMP
        p1050GenerateTimestamp();
        // PERFORM 1100-OPEN-FILES
        p1100OpenFiles();
        // DISPLAY 'CBEXPORT: Export Date: ' WS-EXPORT-DATE
        Sysout.display("CBEXPORT: Export Date: ", Cobol.displayText(wsExportDate, CS));
        // DISPLAY 'CBEXPORT: Export Time: ' WS-EXPORT-TIME
        Sysout.display("CBEXPORT: Export Time: ", Cobol.displayText(wsExportTime, CS));
    }

    /** 1050-GENERATE-TIMESTAMP. */
    private void p1050GenerateTimestamp() {
        // ACCEPT WS-CURRENT-DATE FROM DATE YYYYMMDD
        Cobol.move(Accept.from(clock.currentDate(), "DATE YYYYMMDD"), wsCurrentDate, CS);
        // ACCEPT WS-CURRENT-TIME FROM TIME
        Cobol.move(Accept.from(clock.currentDate(), "TIME"), wsCurrentTime, CS);
        // STRING WS-CURR-YEAR '-' WS-CURR-MONTH '-' WS-CURR-DAY DELIMITED BY SIZE INTO WS-EXPORT-DATE
        Cobol.string(wsExportDate, null, CS, Cobol.StringPart.size(wsCurrYear), Cobol.StringPart.size("-", CS), Cobol.StringPart.size(wsCurrMonth), Cobol.StringPart.size("-", CS), Cobol.StringPart.size(wsCurrDay));
        // STRING WS-CURR-HOUR ':' WS-CURR-MINUTE ':' WS-CURR-SECOND DELIMITED BY SIZE INTO WS-EXPORT-TIME
        Cobol.string(wsExportTime, null, CS, Cobol.StringPart.size(wsCurrHour), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(wsCurrMinute), Cobol.StringPart.size(":", CS), Cobol.StringPart.size(wsCurrSecond));
        // STRING WS-EXPORT-DATE ' ' WS-EXPORT-TIME '.00' DELIMITED BY SIZE INTO WS-FORMATTED-TIMESTAMP
        Cobol.string(wsFormattedTimestamp, null, CS, Cobol.StringPart.size(wsExportDate), Cobol.StringPart.size(" ", CS), Cobol.StringPart.size(wsExportTime), Cobol.StringPart.size(".00", CS));
    }

    /** 1100-OPEN-FILES. */
    private void p1100OpenFiles() {
        // OPEN INPUT CUSTOMER-INPUT
        String st1 = CUSTOMER_INPUT.open("INPUT");
        Cobol.move(st1, wsCustomerStatus, CS);
        // IF NOT WS-CUSTOMER-OK
        if (!(isWsCustomerOk())) {
            // DISPLAY 'ERROR: Cannot open CUSTOMER-INPUT, Status: ' WS-CUSTOMER-STATUS
            Sysout.display("ERROR: Cannot open CUSTOMER-INPUT, Status: ", Cobol.displayText(wsCustomerStatus, CS));
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // OPEN INPUT ACCOUNT-INPUT
        String st2 = ACCOUNT_INPUT.open("INPUT");
        Cobol.move(st2, wsAccountStatus, CS);
        // IF NOT WS-ACCOUNT-OK
        if (!(isWsAccountOk())) {
            // DISPLAY 'ERROR: Cannot open ACCOUNT-INPUT, Status: ' WS-ACCOUNT-STATUS
            Sysout.display("ERROR: Cannot open ACCOUNT-INPUT, Status: ", Cobol.displayText(wsAccountStatus, CS));
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // OPEN INPUT XREF-INPUT
        String st3 = XREF_INPUT.open("INPUT");
        Cobol.move(st3, wsXrefStatus, CS);
        // IF NOT WS-XREF-OK
        if (!(isWsXrefOk())) {
            // DISPLAY 'ERROR: Cannot open XREF-INPUT, Status: ' WS-XREF-STATUS
            Sysout.display("ERROR: Cannot open XREF-INPUT, Status: ", Cobol.displayText(wsXrefStatus, CS));
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // OPEN INPUT TRANSACTION-INPUT
        String st4 = TRANSACTION_INPUT.open("INPUT");
        Cobol.move(st4, wsTransactionStatus, CS);
        // IF NOT WS-TRANSACTION-OK
        if (!(isWsTransactionOk())) {
            // DISPLAY 'ERROR: Cannot open TRANSACTION-INPUT, Status: ' WS-TRANSACTION-STATUS
            Sysout.display("ERROR: Cannot open TRANSACTION-INPUT, Status: ", Cobol.displayText(wsTransactionStatus, CS));
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // OPEN INPUT CARD-INPUT
        String st5 = CARD_INPUT.open("INPUT");
        Cobol.move(st5, wsCardStatus, CS);
        // IF NOT WS-CARD-OK
        if (!(isWsCardOk())) {
            // DISPLAY 'ERROR: Cannot open CARD-INPUT, Status: ' WS-CARD-STATUS
            Sysout.display("ERROR: Cannot open CARD-INPUT, Status: ", Cobol.displayText(wsCardStatus, CS));
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // OPEN OUTPUT EXPORT-OUTPUT
        if (true) throw new Hole("line 235: OPEN EXPORT-OUTPUT: EXPORT-SEQUENCE-NUM is not defined in a record of file EXPORT-OUTPUT (IBM: a key item is in the file's own record)");
        // IF NOT WS-EXPORT-OK
        if (!(isWsExportOk())) {
            // DISPLAY 'ERROR: Cannot open EXPORT-OUTPUT, Status: ' WS-EXPORT-STATUS
            Sysout.display("ERROR: Cannot open EXPORT-OUTPUT, Status: ", wsExportStatus);
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
    }

    /** 2000-EXPORT-CUSTOMERS. */
    private void p2000ExportCustomers() {
        // DISPLAY 'CBEXPORT: Processing customer records'
        Sysout.display("CBEXPORT: Processing customer records");
        // PERFORM 2100-READ-CUSTOMER-RECORD
        p2100ReadCustomerRecord();
        // PERFORM UNTIL WS-CUSTOMER-EOF
        while (!(isWsCustomerEof())) {
            // PERFORM 2200-CREATE-CUSTOMER-EXP-REC
            p2200CreateCustomerExpRec();
            // PERFORM 2100-READ-CUSTOMER-RECORD
            p2100ReadCustomerRecord();
        }
        // DISPLAY 'CBEXPORT: Customers exported: ' WS-CUSTOMER-RECORDS-EXPORTED
        Sysout.display("CBEXPORT: Customers exported: ", Cobol.displayText(wsCustomerRecordsExported, CS));
    }

    /** 2100-READ-CUSTOMER-RECORD. */
    private void p2100ReadCustomerRecord() {
        // READ CUSTOMER-INPUT
        String st7 = CUSTOMER_INPUT.readNext();
        Cobol.move(st7, wsCustomerStatus, CS);
        // IF NOT WS-CUSTOMER-OK AND NOT WS-CUSTOMER-EOF
        if ((!(isWsCustomerOk()) && !(isWsCustomerEof()))) {
            // DISPLAY 'ERROR: Reading CUSTOMER-INPUT, Status: ' WS-CUSTOMER-STATUS
            Sysout.display("ERROR: Reading CUSTOMER-INPUT, Status: ", Cobol.displayText(wsCustomerStatus, CS));
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
    }

    /** 2200-CREATE-CUSTOMER-EXP-REC. */
    private void p2200CreateCustomerExpRec() {
        // INITIALIZE EXPORT-RECORD
        pack_exportRecord();
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(exportRecord.storage(), exportRecord.offset() + 0, 1, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(exportRecord.storage(), exportRecord.offset() + 1, 26, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.binary(exportRecord.storage(), exportRecord.offset() + 27, 9, 0, false, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(exportRecord.storage(), exportRecord.offset() + 31, 4, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(exportRecord.storage(), exportRecord.offset() + 35, 5, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(exportRecord.storage(), exportRecord.offset() + 40, 460, false), CS);
        unpack_exportRecord();
        // MOVE 'C' TO EXPORT-REC-TYPE
        exportRecType = "C";
        // MOVE WS-FORMATTED-TIMESTAMP TO EXPORT-TIMESTAMP
        Cobol.move(wsFormattedTimestamp, exportTimestamp, CS);
        // ADD 1 TO WS-SEQUENCE-COUNTER
        BigDecimal t8 = D1;
        wsSequenceCounter = Cobol.zoned(wsSequenceCounter.add(t8), 9, 0, false, false, CS);
        // MOVE WS-SEQUENCE-COUNTER TO EXPORT-SEQUENCE-NUM
        Cobol.move(wsSequenceCounter, exportSequenceNum, CS);
        // MOVE '0001' TO EXPORT-BRANCH-ID
        exportBranchId = "0001";
        // MOVE 'NORTH' TO EXPORT-REGION-CODE
        exportRegionCode = "NORTH";
        // MOVE CUST-ID TO EXP-CUST-ID
        Cobol.move(custId, expCustId, CS);
        // MOVE CUST-FIRST-NAME TO EXP-CUST-FIRST-NAME
        Cobol.move(custFirstName, expCustFirstName, CS);
        // MOVE CUST-MIDDLE-NAME TO EXP-CUST-MIDDLE-NAME
        Cobol.move(custMiddleName, expCustMiddleName, CS);
        // MOVE CUST-LAST-NAME TO EXP-CUST-LAST-NAME
        Cobol.move(custLastName, expCustLastName, CS);
        // MOVE CUST-ADDR-LINE-1 TO EXP-CUST-ADDR-LINE(1)
        Cobol.move(custAddrLine1, expCustAddrLine.at(1, 50), CS);
        // MOVE CUST-ADDR-LINE-2 TO EXP-CUST-ADDR-LINE(2)
        Cobol.move(custAddrLine2, expCustAddrLine.at(2, 50), CS);
        // MOVE CUST-ADDR-LINE-3 TO EXP-CUST-ADDR-LINE(3)
        Cobol.move(custAddrLine3, expCustAddrLine.at(3, 50), CS);
        // MOVE CUST-ADDR-STATE-CD TO EXP-CUST-ADDR-STATE-CD
        Cobol.move(custAddrStateCd, expCustAddrStateCd, CS);
        // MOVE CUST-ADDR-COUNTRY-CD TO EXP-CUST-ADDR-COUNTRY-CD
        Cobol.move(custAddrCountryCd, expCustAddrCountryCd, CS);
        // MOVE CUST-ADDR-ZIP TO EXP-CUST-ADDR-ZIP
        Cobol.move(custAddrZip, expCustAddrZip, CS);
        // MOVE CUST-PHONE-NUM-1 TO EXP-CUST-PHONE-NUM(1)
        Cobol.move(custPhoneNum1, expCustPhoneNum.at(1, 15), CS);
        // MOVE CUST-PHONE-NUM-2 TO EXP-CUST-PHONE-NUM(2)
        Cobol.move(custPhoneNum2, expCustPhoneNum.at(2, 15), CS);
        // MOVE CUST-SSN TO EXP-CUST-SSN
        Cobol.move(custSsn, expCustSsn, CS);
        // MOVE CUST-GOVT-ISSUED-ID TO EXP-CUST-GOVT-ISSUED-ID
        Cobol.move(custGovtIssuedId, expCustGovtIssuedId, CS);
        // MOVE CUST-DOB-YYYY-MM-DD TO EXP-CUST-DOB-YYYY-MM-DD
        Cobol.move(custDobYyyyMmDd, expCustDobYyyyMmDd, CS);
        // MOVE CUST-EFT-ACCOUNT-ID TO EXP-CUST-EFT-ACCOUNT-ID
        Cobol.move(custEftAccountId, expCustEftAccountId, CS);
        // MOVE CUST-PRI-CARD-HOLDER-IND TO EXP-CUST-PRI-CARD-HOLDER-IND
        Cobol.move(custPriCardHolderInd, expCustPriCardHolderInd, CS);
        // MOVE CUST-FICO-CREDIT-SCORE TO EXP-CUST-FICO-CREDIT-SCORE
        Cobol.move(custFicoCreditScore, expCustFicoCreditScore, CS);
        // WRITE EXPORT-OUTPUT-RECORD FROM EXPORT-RECORD
        if (true) throw new Hole("line 301: WRITE EXPORT-OUTPUT: EXPORT-SEQUENCE-NUM is not defined in a record of file EXPORT-OUTPUT (IBM: a key item is in the file's own record)");
        // IF NOT WS-EXPORT-OK
        if (!(isWsExportOk())) {
            // DISPLAY 'ERROR: Writing export record, Status: ' WS-EXPORT-STATUS
            Sysout.display("ERROR: Writing export record, Status: ", wsExportStatus);
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // ADD 1 TO WS-CUSTOMER-RECORDS-EXPORTED
        BigDecimal t10 = D1;
        Cobol.store(wsCustomerRecordsExported, Cobol.receiverNum(wsCustomerRecordsExported, CS).add(t10), false, CS);
        // ADD 1 TO WS-TOTAL-RECORDS-EXPORTED
        BigDecimal t12 = D1;
        Cobol.store(wsTotalRecordsExported, Cobol.receiverNum(wsTotalRecordsExported, CS).add(t12), false, CS);
    }

    /** 3000-EXPORT-ACCOUNTS. */
    private void p3000ExportAccounts() {
        // DISPLAY 'CBEXPORT: Processing account records'
        Sysout.display("CBEXPORT: Processing account records");
        // PERFORM 3100-READ-ACCOUNT-RECORD
        p3100ReadAccountRecord();
        // PERFORM UNTIL WS-ACCOUNT-EOF
        while (!(isWsAccountEof())) {
            // PERFORM 3200-CREATE-ACCOUNT-EXP-REC
            p3200CreateAccountExpRec();
            // PERFORM 3100-READ-ACCOUNT-RECORD
            p3100ReadAccountRecord();
        }
        // DISPLAY 'CBEXPORT: Accounts exported: ' WS-ACCOUNT-RECORDS-EXPORTED
        Sysout.display("CBEXPORT: Accounts exported: ", Cobol.displayText(wsAccountRecordsExported, CS));
    }

    /** 3100-READ-ACCOUNT-RECORD. */
    private void p3100ReadAccountRecord() {
        // READ ACCOUNT-INPUT
        String st14 = ACCOUNT_INPUT.readNext();
        Cobol.move(st14, wsAccountStatus, CS);
        // IF NOT WS-ACCOUNT-OK AND NOT WS-ACCOUNT-EOF
        if ((!(isWsAccountOk()) && !(isWsAccountEof()))) {
            // DISPLAY 'ERROR: Reading ACCOUNT-INPUT, Status: ' WS-ACCOUNT-STATUS
            Sysout.display("ERROR: Reading ACCOUNT-INPUT, Status: ", Cobol.displayText(wsAccountStatus, CS));
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
    }

    /** 3200-CREATE-ACCOUNT-EXP-REC. */
    private void p3200CreateAccountExpRec() {
        // INITIALIZE EXPORT-RECORD
        pack_exportRecord();
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(exportRecord.storage(), exportRecord.offset() + 0, 1, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(exportRecord.storage(), exportRecord.offset() + 1, 26, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.binary(exportRecord.storage(), exportRecord.offset() + 27, 9, 0, false, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(exportRecord.storage(), exportRecord.offset() + 31, 4, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(exportRecord.storage(), exportRecord.offset() + 35, 5, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(exportRecord.storage(), exportRecord.offset() + 40, 460, false), CS);
        unpack_exportRecord();
        // MOVE 'A' TO EXPORT-REC-TYPE
        exportRecType = "A";
        // MOVE WS-FORMATTED-TIMESTAMP TO EXPORT-TIMESTAMP
        Cobol.move(wsFormattedTimestamp, exportTimestamp, CS);
        // ADD 1 TO WS-SEQUENCE-COUNTER
        BigDecimal t15 = D1;
        wsSequenceCounter = Cobol.zoned(wsSequenceCounter.add(t15), 9, 0, false, false, CS);
        // MOVE WS-SEQUENCE-COUNTER TO EXPORT-SEQUENCE-NUM
        Cobol.move(wsSequenceCounter, exportSequenceNum, CS);
        // MOVE '0001' TO EXPORT-BRANCH-ID
        exportBranchId = "0001";
        // MOVE 'NORTH' TO EXPORT-REGION-CODE
        exportRegionCode = "NORTH";
        // MOVE ACCT-ID TO EXP-ACCT-ID
        Cobol.move(acctId, expAcctId, CS);
        // MOVE ACCT-ACTIVE-STATUS TO EXP-ACCT-ACTIVE-STATUS
        Cobol.move(acctActiveStatus, expAcctActiveStatus, CS);
        // MOVE ACCT-CURR-BAL TO EXP-ACCT-CURR-BAL
        Cobol.move(acctCurrBal, expAcctCurrBal, CS);
        // MOVE ACCT-CREDIT-LIMIT TO EXP-ACCT-CREDIT-LIMIT
        Cobol.move(acctCreditLimit, expAcctCreditLimit, CS);
        // MOVE ACCT-CASH-CREDIT-LIMIT TO EXP-ACCT-CASH-CREDIT-LIMIT
        Cobol.move(acctCashCreditLimit, expAcctCashCreditLimit, CS);
        // MOVE ACCT-OPEN-DATE TO EXP-ACCT-OPEN-DATE
        Cobol.move(acctOpenDate, expAcctOpenDate, CS);
        // MOVE ACCT-EXPIRAION-DATE TO EXP-ACCT-EXPIRAION-DATE
        Cobol.move(acctExpiraionDate, expAcctExpiraionDate, CS);
        // MOVE ACCT-REISSUE-DATE TO EXP-ACCT-REISSUE-DATE
        Cobol.move(acctReissueDate, expAcctReissueDate, CS);
        // MOVE ACCT-CURR-CYC-CREDIT TO EXP-ACCT-CURR-CYC-CREDIT
        Cobol.move(acctCurrCycCredit, expAcctCurrCycCredit, CS);
        // MOVE ACCT-CURR-CYC-DEBIT TO EXP-ACCT-CURR-CYC-DEBIT
        Cobol.move(acctCurrCycDebit, expAcctCurrCycDebit, CS);
        // MOVE ACCT-ADDR-ZIP TO EXP-ACCT-ADDR-ZIP
        Cobol.move(acctAddrZip, expAcctAddrZip, CS);
        // MOVE ACCT-GROUP-ID TO EXP-ACCT-GROUP-ID
        Cobol.move(acctGroupId, expAcctGroupId, CS);
        // WRITE EXPORT-OUTPUT-RECORD FROM EXPORT-RECORD
        if (true) throw new Hole("line 364: WRITE EXPORT-OUTPUT: EXPORT-SEQUENCE-NUM is not defined in a record of file EXPORT-OUTPUT (IBM: a key item is in the file's own record)");
        // IF NOT WS-EXPORT-OK
        if (!(isWsExportOk())) {
            // DISPLAY 'ERROR: Writing export record, Status: ' WS-EXPORT-STATUS
            Sysout.display("ERROR: Writing export record, Status: ", wsExportStatus);
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // ADD 1 TO WS-ACCOUNT-RECORDS-EXPORTED
        BigDecimal t17 = D1;
        Cobol.store(wsAccountRecordsExported, Cobol.receiverNum(wsAccountRecordsExported, CS).add(t17), false, CS);
        // ADD 1 TO WS-TOTAL-RECORDS-EXPORTED
        BigDecimal t19 = D1;
        Cobol.store(wsTotalRecordsExported, Cobol.receiverNum(wsTotalRecordsExported, CS).add(t19), false, CS);
    }

    /** 4000-EXPORT-XREFS. */
    private void p4000ExportXrefs() {
        // DISPLAY 'CBEXPORT: Processing cross-reference records'
        Sysout.display("CBEXPORT: Processing cross-reference records");
        // PERFORM 4100-READ-XREF-RECORD
        p4100ReadXrefRecord();
        // PERFORM UNTIL WS-XREF-EOF
        while (!(isWsXrefEof())) {
            // PERFORM 4200-CREATE-XREF-EXPORT-RECORD
            p4200CreateXrefExportRecord();
            // PERFORM 4100-READ-XREF-RECORD
            p4100ReadXrefRecord();
        }
        // DISPLAY 'CBEXPORT: Cross-references exported: ' WS-XREF-RECORDS-EXPORTED
        Sysout.display("CBEXPORT: Cross-references exported: ", Cobol.displayText(wsXrefRecordsExported, CS));
    }

    /** 4100-READ-XREF-RECORD. */
    private void p4100ReadXrefRecord() {
        // READ XREF-INPUT
        String st21 = XREF_INPUT.readNext();
        Cobol.move(st21, wsXrefStatus, CS);
        // IF NOT WS-XREF-OK AND NOT WS-XREF-EOF
        if ((!(isWsXrefOk()) && !(isWsXrefEof()))) {
            // DISPLAY 'ERROR: Reading XREF-INPUT, Status: ' WS-XREF-STATUS
            Sysout.display("ERROR: Reading XREF-INPUT, Status: ", Cobol.displayText(wsXrefStatus, CS));
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
    }

    /** 4200-CREATE-XREF-EXPORT-RECORD. */
    private void p4200CreateXrefExportRecord() {
        // INITIALIZE EXPORT-RECORD
        pack_exportRecord();
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(exportRecord.storage(), exportRecord.offset() + 0, 1, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(exportRecord.storage(), exportRecord.offset() + 1, 26, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.binary(exportRecord.storage(), exportRecord.offset() + 27, 9, 0, false, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(exportRecord.storage(), exportRecord.offset() + 31, 4, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(exportRecord.storage(), exportRecord.offset() + 35, 5, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(exportRecord.storage(), exportRecord.offset() + 40, 460, false), CS);
        unpack_exportRecord();
        // MOVE 'X' TO EXPORT-REC-TYPE
        exportRecType = "X";
        // MOVE WS-FORMATTED-TIMESTAMP TO EXPORT-TIMESTAMP
        Cobol.move(wsFormattedTimestamp, exportTimestamp, CS);
        // ADD 1 TO WS-SEQUENCE-COUNTER
        BigDecimal t22 = D1;
        wsSequenceCounter = Cobol.zoned(wsSequenceCounter.add(t22), 9, 0, false, false, CS);
        // MOVE WS-SEQUENCE-COUNTER TO EXPORT-SEQUENCE-NUM
        Cobol.move(wsSequenceCounter, exportSequenceNum, CS);
        // MOVE '0001' TO EXPORT-BRANCH-ID
        exportBranchId = "0001";
        // MOVE 'NORTH' TO EXPORT-REGION-CODE
        exportRegionCode = "NORTH";
        // MOVE XREF-CARD-NUM TO EXP-XREF-CARD-NUM
        Cobol.move(xrefCardNum, expXrefCardNum, CS);
        // MOVE XREF-CUST-ID TO EXP-XREF-CUST-ID
        Cobol.move(xrefCustId, expXrefCustId, CS);
        // MOVE XREF-ACCT-ID TO EXP-XREF-ACCT-ID
        Cobol.move(xrefAcctId, expXrefAcctId, CS);
        // WRITE EXPORT-OUTPUT-RECORD FROM EXPORT-RECORD
        if (true) throw new Hole("line 419: WRITE EXPORT-OUTPUT: EXPORT-SEQUENCE-NUM is not defined in a record of file EXPORT-OUTPUT (IBM: a key item is in the file's own record)");
        // IF NOT WS-EXPORT-OK
        if (!(isWsExportOk())) {
            // DISPLAY 'ERROR: Writing export record, Status: ' WS-EXPORT-STATUS
            Sysout.display("ERROR: Writing export record, Status: ", wsExportStatus);
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // ADD 1 TO WS-XREF-RECORDS-EXPORTED
        BigDecimal t24 = D1;
        Cobol.store(wsXrefRecordsExported, Cobol.receiverNum(wsXrefRecordsExported, CS).add(t24), false, CS);
        // ADD 1 TO WS-TOTAL-RECORDS-EXPORTED
        BigDecimal t26 = D1;
        Cobol.store(wsTotalRecordsExported, Cobol.receiverNum(wsTotalRecordsExported, CS).add(t26), false, CS);
    }

    /** 5000-EXPORT-TRANSACTIONS. */
    private void p5000ExportTransactions() {
        // DISPLAY 'CBEXPORT: Processing transaction records'
        Sysout.display("CBEXPORT: Processing transaction records");
        // PERFORM 5100-READ-TRANSACTION-RECORD
        p5100ReadTransactionRecord();
        // PERFORM UNTIL WS-TRANSACTION-EOF
        while (!(isWsTransactionEof())) {
            // PERFORM 5200-CREATE-TRAN-EXP-REC
            p5200CreateTranExpRec();
            // PERFORM 5100-READ-TRANSACTION-RECORD
            p5100ReadTransactionRecord();
        }
        // DISPLAY 'CBEXPORT: Transactions exported: ' WS-TRAN-RECORDS-EXPORTED
        Sysout.display("CBEXPORT: Transactions exported: ", Cobol.displayText(wsTranRecordsExported, CS));
    }

    /** 5100-READ-TRANSACTION-RECORD. */
    private void p5100ReadTransactionRecord() {
        // READ TRANSACTION-INPUT
        String st28 = TRANSACTION_INPUT.readNext();
        Cobol.move(st28, wsTransactionStatus, CS);
        // IF NOT WS-TRANSACTION-OK AND NOT WS-TRANSACTION-EOF
        if ((!(isWsTransactionOk()) && !(isWsTransactionEof()))) {
            // DISPLAY 'ERROR: Reading TRANSACTION-INPUT, Status: ' WS-TRANSACTION-STATUS
            Sysout.display("ERROR: Reading TRANSACTION-INPUT, Status: ", Cobol.displayText(wsTransactionStatus, CS));
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
    }

    /** 5200-CREATE-TRAN-EXP-REC. */
    private void p5200CreateTranExpRec() {
        // INITIALIZE EXPORT-RECORD
        pack_exportRecord();
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(exportRecord.storage(), exportRecord.offset() + 0, 1, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(exportRecord.storage(), exportRecord.offset() + 1, 26, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.binary(exportRecord.storage(), exportRecord.offset() + 27, 9, 0, false, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(exportRecord.storage(), exportRecord.offset() + 31, 4, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(exportRecord.storage(), exportRecord.offset() + 35, 5, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(exportRecord.storage(), exportRecord.offset() + 40, 460, false), CS);
        unpack_exportRecord();
        // MOVE 'T' TO EXPORT-REC-TYPE
        exportRecType = "T";
        // MOVE WS-FORMATTED-TIMESTAMP TO EXPORT-TIMESTAMP
        Cobol.move(wsFormattedTimestamp, exportTimestamp, CS);
        // ADD 1 TO WS-SEQUENCE-COUNTER
        BigDecimal t29 = D1;
        wsSequenceCounter = Cobol.zoned(wsSequenceCounter.add(t29), 9, 0, false, false, CS);
        // MOVE WS-SEQUENCE-COUNTER TO EXPORT-SEQUENCE-NUM
        Cobol.move(wsSequenceCounter, exportSequenceNum, CS);
        // MOVE '0001' TO EXPORT-BRANCH-ID
        exportBranchId = "0001";
        // MOVE 'NORTH' TO EXPORT-REGION-CODE
        exportRegionCode = "NORTH";
        // MOVE TRAN-ID TO EXP-TRAN-ID
        Cobol.move(tranId, expTranId, CS);
        // MOVE TRAN-TYPE-CD TO EXP-TRAN-TYPE-CD
        Cobol.move(tranTypeCd, expTranTypeCd, CS);
        // MOVE TRAN-CAT-CD TO EXP-TRAN-CAT-CD
        Cobol.move(tranCatCd, expTranCatCd, CS);
        // MOVE TRAN-SOURCE TO EXP-TRAN-SOURCE
        Cobol.move(tranSource, expTranSource, CS);
        // MOVE TRAN-DESC TO EXP-TRAN-DESC
        Cobol.move(tranDesc, expTranDesc, CS);
        // MOVE TRAN-AMT TO EXP-TRAN-AMT
        Cobol.move(tranAmt, expTranAmt, CS);
        // MOVE TRAN-MERCHANT-ID TO EXP-TRAN-MERCHANT-ID
        Cobol.move(tranMerchantId, expTranMerchantId, CS);
        // MOVE TRAN-MERCHANT-NAME TO EXP-TRAN-MERCHANT-NAME
        Cobol.move(tranMerchantName, expTranMerchantName, CS);
        // MOVE TRAN-MERCHANT-CITY TO EXP-TRAN-MERCHANT-CITY
        Cobol.move(tranMerchantCity, expTranMerchantCity, CS);
        // MOVE TRAN-MERCHANT-ZIP TO EXP-TRAN-MERCHANT-ZIP
        Cobol.move(tranMerchantZip, expTranMerchantZip, CS);
        // MOVE TRAN-CARD-NUM TO EXP-TRAN-CARD-NUM
        Cobol.move(tranCardNum, expTranCardNum, CS);
        // MOVE TRAN-ORIG-TS TO EXP-TRAN-ORIG-TS
        Cobol.move(tranOrigTs, expTranOrigTs, CS);
        // MOVE TRAN-PROC-TS TO EXP-TRAN-PROC-TS
        Cobol.move(tranProcTs, expTranProcTs, CS);
        // WRITE EXPORT-OUTPUT-RECORD FROM EXPORT-RECORD
        if (true) throw new Hole("line 484: WRITE EXPORT-OUTPUT: EXPORT-SEQUENCE-NUM is not defined in a record of file EXPORT-OUTPUT (IBM: a key item is in the file's own record)");
        // IF NOT WS-EXPORT-OK
        if (!(isWsExportOk())) {
            // DISPLAY 'ERROR: Writing export record, Status: ' WS-EXPORT-STATUS
            Sysout.display("ERROR: Writing export record, Status: ", wsExportStatus);
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // ADD 1 TO WS-TRAN-RECORDS-EXPORTED
        BigDecimal t31 = D1;
        Cobol.store(wsTranRecordsExported, Cobol.receiverNum(wsTranRecordsExported, CS).add(t31), false, CS);
        // ADD 1 TO WS-TOTAL-RECORDS-EXPORTED
        BigDecimal t33 = D1;
        Cobol.store(wsTotalRecordsExported, Cobol.receiverNum(wsTotalRecordsExported, CS).add(t33), false, CS);
    }

    /** 5500-EXPORT-CARDS. */
    private void p5500ExportCards() {
        // DISPLAY 'CBEXPORT: Processing card records'
        Sysout.display("CBEXPORT: Processing card records");
        // PERFORM 5600-READ-CARD-RECORD
        p5600ReadCardRecord();
        // PERFORM UNTIL WS-CARD-EOF
        while (!(isWsCardEof())) {
            // PERFORM 5700-CREATE-CARD-EXPORT-RECORD
            p5700CreateCardExportRecord();
            // PERFORM 5600-READ-CARD-RECORD
            p5600ReadCardRecord();
        }
        // DISPLAY 'CBEXPORT: Cards exported: ' WS-CARD-RECORDS-EXPORTED
        Sysout.display("CBEXPORT: Cards exported: ", Cobol.displayText(wsCardRecordsExported, CS));
    }

    /** 5600-READ-CARD-RECORD. */
    private void p5600ReadCardRecord() {
        // READ CARD-INPUT
        String st35 = CARD_INPUT.readNext();
        Cobol.move(st35, wsCardStatus, CS);
        // IF NOT WS-CARD-OK AND NOT WS-CARD-EOF
        if ((!(isWsCardOk()) && !(isWsCardEof()))) {
            // DISPLAY 'ERROR: Reading CARD-INPUT, Status: ' WS-CARD-STATUS
            Sysout.display("ERROR: Reading CARD-INPUT, Status: ", Cobol.displayText(wsCardStatus, CS));
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
    }

    /** 5700-CREATE-CARD-EXPORT-RECORD. */
    private void p5700CreateCardExportRecord() {
        // INITIALIZE EXPORT-RECORD
        pack_exportRecord();
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(exportRecord.storage(), exportRecord.offset() + 0, 1, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(exportRecord.storage(), exportRecord.offset() + 1, 26, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.binary(exportRecord.storage(), exportRecord.offset() + 27, 9, 0, false, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(exportRecord.storage(), exportRecord.offset() + 31, 4, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(exportRecord.storage(), exportRecord.offset() + 35, 5, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(exportRecord.storage(), exportRecord.offset() + 40, 460, false), CS);
        unpack_exportRecord();
        // MOVE 'D' TO EXPORT-REC-TYPE
        exportRecType = "D";
        // MOVE WS-FORMATTED-TIMESTAMP TO EXPORT-TIMESTAMP
        Cobol.move(wsFormattedTimestamp, exportTimestamp, CS);
        // ADD 1 TO WS-SEQUENCE-COUNTER
        BigDecimal t36 = D1;
        wsSequenceCounter = Cobol.zoned(wsSequenceCounter.add(t36), 9, 0, false, false, CS);
        // MOVE WS-SEQUENCE-COUNTER TO EXPORT-SEQUENCE-NUM
        Cobol.move(wsSequenceCounter, exportSequenceNum, CS);
        // MOVE '0001' TO EXPORT-BRANCH-ID
        exportBranchId = "0001";
        // MOVE 'NORTH' TO EXPORT-REGION-CODE
        exportRegionCode = "NORTH";
        // MOVE CARD-NUM TO EXP-CARD-NUM
        Cobol.move(cardNum, expCardNum, CS);
        // MOVE CARD-ACCT-ID TO EXP-CARD-ACCT-ID
        Cobol.move(cardAcctId, expCardAcctId, CS);
        // MOVE CARD-CVV-CD TO EXP-CARD-CVV-CD
        Cobol.move(cardCvvCd, expCardCvvCd, CS);
        // MOVE CARD-EMBOSSED-NAME TO EXP-CARD-EMBOSSED-NAME
        Cobol.move(cardEmbossedName, expCardEmbossedName, CS);
        // MOVE CARD-EXPIRAION-DATE TO EXP-CARD-EXPIRAION-DATE
        Cobol.move(cardExpiraionDate, expCardExpiraionDate, CS);
        // MOVE CARD-ACTIVE-STATUS TO EXP-CARD-ACTIVE-STATUS
        Cobol.move(cardActiveStatus, expCardActiveStatus, CS);
        // WRITE EXPORT-OUTPUT-RECORD FROM EXPORT-RECORD
        if (true) throw new Hole("line 542: WRITE EXPORT-OUTPUT: EXPORT-SEQUENCE-NUM is not defined in a record of file EXPORT-OUTPUT (IBM: a key item is in the file's own record)");
        // IF NOT WS-EXPORT-OK
        if (!(isWsExportOk())) {
            // DISPLAY 'ERROR: Writing export record, Status: ' WS-EXPORT-STATUS
            Sysout.display("ERROR: Writing export record, Status: ", wsExportStatus);
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // ADD 1 TO WS-CARD-RECORDS-EXPORTED
        BigDecimal t38 = D1;
        Cobol.store(wsCardRecordsExported, Cobol.receiverNum(wsCardRecordsExported, CS).add(t38), false, CS);
        // ADD 1 TO WS-TOTAL-RECORDS-EXPORTED
        BigDecimal t40 = D1;
        Cobol.store(wsTotalRecordsExported, Cobol.receiverNum(wsTotalRecordsExported, CS).add(t40), false, CS);
    }

    /** 6000-FINALIZE. */
    private void p6000Finalize() {
        // CLOSE CUSTOMER-INPUT
        String st42 = CUSTOMER_INPUT.close();
        Cobol.move(st42, wsCustomerStatus, CS);
        // CLOSE ACCOUNT-INPUT
        String st43 = ACCOUNT_INPUT.close();
        Cobol.move(st43, wsAccountStatus, CS);
        // CLOSE XREF-INPUT
        String st44 = XREF_INPUT.close();
        Cobol.move(st44, wsXrefStatus, CS);
        // CLOSE TRANSACTION-INPUT
        String st45 = TRANSACTION_INPUT.close();
        Cobol.move(st45, wsTransactionStatus, CS);
        // CLOSE CARD-INPUT
        String st46 = CARD_INPUT.close();
        Cobol.move(st46, wsCardStatus, CS);
        // CLOSE EXPORT-OUTPUT
        if (true) throw new Hole("line 561: CLOSE EXPORT-OUTPUT: EXPORT-SEQUENCE-NUM is not defined in a record of file EXPORT-OUTPUT (IBM: a key item is in the file's own record)");
        // DISPLAY 'CBEXPORT: Export completed'
        Sysout.display("CBEXPORT: Export completed");
        // DISPLAY 'CBEXPORT: Customers Exported: ' WS-CUSTOMER-RECORDS-EXPORTED
        Sysout.display("CBEXPORT: Customers Exported: ", Cobol.displayText(wsCustomerRecordsExported, CS));
        // DISPLAY 'CBEXPORT: Accounts Exported: ' WS-ACCOUNT-RECORDS-EXPORTED
        Sysout.display("CBEXPORT: Accounts Exported: ", Cobol.displayText(wsAccountRecordsExported, CS));
        // DISPLAY 'CBEXPORT: XRefs Exported: ' WS-XREF-RECORDS-EXPORTED
        Sysout.display("CBEXPORT: XRefs Exported: ", Cobol.displayText(wsXrefRecordsExported, CS));
        // DISPLAY 'CBEXPORT: Transactions Exported: ' WS-TRAN-RECORDS-EXPORTED
        Sysout.display("CBEXPORT: Transactions Exported: ", Cobol.displayText(wsTranRecordsExported, CS));
        // DISPLAY 'CBEXPORT: Cards Exported: ' WS-CARD-RECORDS-EXPORTED
        Sysout.display("CBEXPORT: Cards Exported: ", Cobol.displayText(wsCardRecordsExported, CS));
        // DISPLAY 'CBEXPORT: Total Records Exported: ' WS-TOTAL-RECORDS-EXPORTED
        Sysout.display("CBEXPORT: Total Records Exported: ", Cobol.displayText(wsTotalRecordsExported, CS));
    }

    /** 9999-ABEND-PROGRAM. */
    private void p9999AbendProgram() {
        // DISPLAY 'CBEXPORT: ABENDING PROGRAM'
        Sysout.display("CBEXPORT: ABENDING PROGRAM");
        // CALL 'CEE3ABD'
        if (true) throw CobolAbend.user(0, "CEE3ABD");
    }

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

    /** 88 WS-EXPORT-OK of WS-EXPORT-STATUS. */
    private boolean isWsExportOk() { return wsExportStatus.equals("00"); }

    /** 88 WS-CUSTOMER-EOF of WS-CUSTOMER-STATUS. */
    private boolean isWsCustomerEof() { return Cobol.compare(wsCustomerStatus, "10", CS) == 0; }

    /** 88 WS-ACCOUNT-EOF of WS-ACCOUNT-STATUS. */
    private boolean isWsAccountEof() { return Cobol.compare(wsAccountStatus, "10", CS) == 0; }

    /** 88 WS-XREF-EOF of WS-XREF-STATUS. */
    private boolean isWsXrefEof() { return Cobol.compare(wsXrefStatus, "10", CS) == 0; }

    /** 88 WS-TRANSACTION-EOF of WS-TRANSACTION-STATUS. */
    private boolean isWsTransactionEof() { return Cobol.compare(wsTransactionStatus, "10", CS) == 0; }

    /** 88 WS-CARD-EOF of WS-CARD-STATUS. */
    private boolean isWsCardEof() { return Cobol.compare(wsCardStatus, "10", CS) == 0; }

}
