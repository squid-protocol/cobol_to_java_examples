// gitgalaxy-det-port: COBOL CBTRN01C (CBTRN01C.cbl), translated by rule, statement for statement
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
import com.gitgalaxy.modernized.entity.vsam.*;
import com.gitgalaxy.modernized.entity.vsam.AccountRecord;
import com.gitgalaxy.modernized.entity.vsam.CardRecord;
import com.gitgalaxy.modernized.entity.vsam.CardXrefRecord;
import com.gitgalaxy.modernized.entity.vsam.CustomerRecord;
import com.gitgalaxy.modernized.repository.vsam.AccountRecordRepository;
import com.gitgalaxy.modernized.repository.vsam.CardRecordRepository;
import com.gitgalaxy.modernized.repository.vsam.CardXrefRecordRepository;
import com.gitgalaxy.modernized.repository.vsam.CustomerRecordRepository;
import java.math.BigDecimal;
import java.nio.charset.Charset;
import java.util.Base64;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * CBTRN01C: a deterministic port (gitgalaxy/tools/cobol_to_java/det). Storage is the program's own bytes;
 * each statement is the runtime's (cobolrt) rule for it; untranslated statements throw Hole.
 * Statements: 216, translated 216, holes 0.
 * Inferred: CUSTOMER-FILE (DD CUSTFILE) -> customerRecordRepository: the dataset other jobs bind CUSTFILE to.
 * Inferred: XREF-FILE (DD XREFFILE) -> cardXrefRecordRepository: the dataset other jobs bind XREFFILE to.
 * Inferred: CARD-FILE (DD CARDFILE) -> cardRecordRepository: the dataset other jobs bind CARDFILE to.
 * Inferred: ACCOUNT-FILE (DD ACCTFILE) -> accountRecordRepository: the dataset other jobs bind ACCTFILE to.
 * Inferred: TRANSACT-FILE: no store bound; the program only opens and closes it.
 */
@Service
public class Cbtrn01cService extends DetProgram implements Cbtrn01cServicePort {

    private static final Charset CS = Cobol.recordCharset(CobolRecords.charset());
    public static final String COBOLRT_VERSION = "0.1.0";
    public static final CobolProfile PROFILE = new CobolProfile(CobolProfile.TruncMode.STD, CobolProfile.NumprocMode.NOPFD, CobolProfile.ArithMode.COMPAT, false, false, false, "IBM037", CobolProfile.ZonedataMode.PFD);
    private static final BigDecimal D0 = new BigDecimal("0");
    private static final BigDecimal D4 = new BigDecimal("4");
    private static final BigDecimal D8 = new BigDecimal("8");

    private static final byte[] IMAGE_s_FD_TRAN_RECORD = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_FD_CUSTFILE_REC = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_FD_XREFFILE_REC = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_FD_CARDFILE_REC = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_FD_ACCTFILE_REC = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_FD_TRANFILE_REC = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_DALYTRAN_RECORD = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgMDAwMCAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMDAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_DALYTRAN_STATUS = Base64.getDecoder().decode(String.join("",
            "ICA="));
    private static final byte[] IMAGE_s_CUSTOMER_RECORD = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDAwICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgMDAwMDAwMDAwICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAwMDAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_CUSTFILE_STATUS = Base64.getDecoder().decode(String.join("",
            "ICA="));
    private static final byte[] IMAGE_s_CARD_XREF_RECORD = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgIDAwMDAwMDAwMDAwMDAwMDAwMDAwICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_XREFFILE_STATUS = Base64.getDecoder().decode(String.join("",
            "ICA="));
    private static final byte[] IMAGE_s_CARD_RECORD = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgIDAwMDAwMDAwMDAwMDAwICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_CARDFILE_STATUS = Base64.getDecoder().decode(String.join("",
            "ICA="));
    private static final byte[] IMAGE_s_ACCOUNT_RECORD = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDAwMDAgMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_ACCTFILE_STATUS = Base64.getDecoder().decode(String.join("",
            "ICA="));
    private static final byte[] IMAGE_s_TRAN_RECORD = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgMDAwMCAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMDAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_TRANFILE_STATUS = Base64.getDecoder().decode(String.join("",
            "ICA="));
    private static final byte[] IMAGE_s_IO_STATUS = Base64.getDecoder().decode(String.join("",
            "ICA="));
    private static final byte[] IMAGE_s_TWO_BYTES_BINARY = Base64.getDecoder().decode(String.join("",
            "AAA="));
    private static final byte[] IMAGE_s_IO_STATUS_04 = Base64.getDecoder().decode(String.join("",
            "MDAwMA=="));
    private static final byte[] IMAGE_s_WS_MISC_VARIABLES = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDA="));
    private static final byte[] IMAGE_s_GG_RETURN_CODE = Base64.getDecoder().decode(String.join("",
            "AAA="));
    private final Storage s_FD_TRAN_RECORD = new Storage(IMAGE_s_FD_TRAN_RECORD.length);
    private final Storage s_FD_CUSTFILE_REC = new Storage(IMAGE_s_FD_CUSTFILE_REC.length);
    private final Storage s_FD_XREFFILE_REC = new Storage(IMAGE_s_FD_XREFFILE_REC.length);
    private final Storage s_FD_CARDFILE_REC = new Storage(IMAGE_s_FD_CARDFILE_REC.length);
    private final Storage s_FD_ACCTFILE_REC = new Storage(IMAGE_s_FD_ACCTFILE_REC.length);
    private final Storage s_FD_TRANFILE_REC = new Storage(IMAGE_s_FD_TRANFILE_REC.length);
    private final Storage s_DALYTRAN_RECORD = new Storage(IMAGE_s_DALYTRAN_RECORD.length);
    private final Storage s_DALYTRAN_STATUS = new Storage(IMAGE_s_DALYTRAN_STATUS.length);
    private final Storage s_CUSTOMER_RECORD = new Storage(IMAGE_s_CUSTOMER_RECORD.length);
    private final Storage s_CUSTFILE_STATUS = new Storage(IMAGE_s_CUSTFILE_STATUS.length);
    private final Storage s_CARD_XREF_RECORD = new Storage(IMAGE_s_CARD_XREF_RECORD.length);
    private final Storage s_XREFFILE_STATUS = new Storage(IMAGE_s_XREFFILE_STATUS.length);
    private final Storage s_CARD_RECORD = new Storage(IMAGE_s_CARD_RECORD.length);
    private final Storage s_CARDFILE_STATUS = new Storage(IMAGE_s_CARDFILE_STATUS.length);
    private final Storage s_ACCOUNT_RECORD = new Storage(IMAGE_s_ACCOUNT_RECORD.length);
    private final Storage s_ACCTFILE_STATUS = new Storage(IMAGE_s_ACCTFILE_STATUS.length);
    private final Storage s_TRAN_RECORD = new Storage(IMAGE_s_TRAN_RECORD.length);
    private final Storage s_TRANFILE_STATUS = new Storage(IMAGE_s_TRANFILE_STATUS.length);
    private final Storage s_IO_STATUS = new Storage(IMAGE_s_IO_STATUS.length);
    private final Storage s_TWO_BYTES_BINARY = new Storage(IMAGE_s_TWO_BYTES_BINARY.length);
    private final Storage s_IO_STATUS_04 = new Storage(IMAGE_s_IO_STATUS_04.length);
    private final Storage s_WS_MISC_VARIABLES = new Storage(IMAGE_s_WS_MISC_VARIABLES.length);
    private final Storage s_GG_RETURN_CODE = new Storage(IMAGE_s_GG_RETURN_CODE.length);

    private final Field fdTranRecord = Field.group(s_FD_TRAN_RECORD, 0, 350);
    private final Field fdTranId = Field.alphanumeric(s_FD_TRAN_RECORD, 0, 16, false);
    private final Field fdCustData = Field.alphanumeric(s_FD_TRAN_RECORD, 16, 334, false);
    private final Field fdCustfileRec = Field.group(s_FD_CUSTFILE_REC, 0, 500);
    private final Field fdCustId = Field.zoned(s_FD_CUSTFILE_REC, 0, 9, 0, false, false, false);
    private final Field fdCustData2 = Field.alphanumeric(s_FD_CUSTFILE_REC, 9, 491, false);
    private final Field fdXreffileRec = Field.group(s_FD_XREFFILE_REC, 0, 50);
    private final Field fdXrefCardNum = Field.alphanumeric(s_FD_XREFFILE_REC, 0, 16, false);
    private final Field fdXrefData = Field.alphanumeric(s_FD_XREFFILE_REC, 16, 34, false);
    private final Field fdCardfileRec = Field.group(s_FD_CARDFILE_REC, 0, 150);
    private final Field fdCardNum = Field.alphanumeric(s_FD_CARDFILE_REC, 0, 16, false);
    private final Field fdCardData = Field.alphanumeric(s_FD_CARDFILE_REC, 16, 134, false);
    private final Field fdAcctfileRec = Field.group(s_FD_ACCTFILE_REC, 0, 300);
    private final Field fdAcctId = Field.zoned(s_FD_ACCTFILE_REC, 0, 11, 0, false, false, false);
    private final Field fdAcctData = Field.alphanumeric(s_FD_ACCTFILE_REC, 11, 289, false);
    private final Field fdTranfileRec = Field.group(s_FD_TRANFILE_REC, 0, 350);
    private final Field fdTransId = Field.alphanumeric(s_FD_TRANFILE_REC, 0, 16, false);
    private final Field fdAcctData2 = Field.alphanumeric(s_FD_TRANFILE_REC, 16, 334, false);
    private final Field dalytranRecord = Field.group(s_DALYTRAN_RECORD, 0, 350);
    private final Field dalytranCatCd = Field.zoned(s_DALYTRAN_RECORD, 18, 4, 0, false, false, false);
    private final Field dalytranAmt = Field.zoned(s_DALYTRAN_RECORD, 132, 11, 2, true, false, false);
    private final Field dalytranMerchantId = Field.zoned(s_DALYTRAN_RECORD, 143, 9, 0, false, false, false);
    private final Field filler33 = Field.alphanumeric(s_DALYTRAN_RECORD, 330, 20, false);
    private final Field dalytranStatus = Field.group(s_DALYTRAN_STATUS, 0, 2);
    private final Field customerRecord = Field.group(s_CUSTOMER_RECORD, 0, 500);
    private final Field filler56 = Field.alphanumeric(s_CUSTOMER_RECORD, 332, 168, false);
    private final Field custfileStatus = Field.group(s_CUSTFILE_STATUS, 0, 2);
    private final Field cardXrefRecord = Field.group(s_CARD_XREF_RECORD, 0, 50);
    private final Field xrefCardNum = Field.alphanumeric(s_CARD_XREF_RECORD, 0, 16, false);
    private final Field xrefCustId = Field.zoned(s_CARD_XREF_RECORD, 16, 9, 0, false, false, false);
    private final Field xrefAcctId = Field.zoned(s_CARD_XREF_RECORD, 25, 11, 0, false, false, false);
    private final Field filler64 = Field.alphanumeric(s_CARD_XREF_RECORD, 36, 14, false);
    private final Field xreffileStatus = Field.group(s_XREFFILE_STATUS, 0, 2);
    private final Field xreffileStat1 = Field.alphanumeric(s_XREFFILE_STATUS, 0, 1, false);
    private final Field xreffileStat2 = Field.alphanumeric(s_XREFFILE_STATUS, 1, 1, false);
    private final Field cardRecord = Field.group(s_CARD_RECORD, 0, 150);
    private final Field filler75 = Field.alphanumeric(s_CARD_RECORD, 91, 59, false);
    private final Field cardfileStatus = Field.group(s_CARDFILE_STATUS, 0, 2);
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
    private final Field filler92 = Field.alphanumeric(s_ACCOUNT_RECORD, 122, 178, false);
    private final Field acctfileStatus = Field.group(s_ACCTFILE_STATUS, 0, 2);
    private final Field acctfileStat1 = Field.alphanumeric(s_ACCTFILE_STATUS, 0, 1, false);
    private final Field acctfileStat2 = Field.alphanumeric(s_ACCTFILE_STATUS, 1, 1, false);
    private final Field tranRecord = Field.group(s_TRAN_RECORD, 0, 350);
    private final Field filler110 = Field.alphanumeric(s_TRAN_RECORD, 330, 20, false);
    private final Field tranfileStatus = Field.group(s_TRANFILE_STATUS, 0, 2);
    private final Field ioStatus = Field.group(s_IO_STATUS, 0, 2);
    private final Field twoBytesBinary = Field.binary(s_TWO_BYTES_BINARY, 0, 4, 0, false, false);
    private final Field twoBytesAlpha = Field.group(s_TWO_BYTES_BINARY, 0, 2);
    private final Field twoBytesLeft = Field.alphanumeric(s_TWO_BYTES_BINARY, 0, 1, false);
    private final Field twoBytesRight = Field.alphanumeric(s_TWO_BYTES_BINARY, 1, 1, false);
    private final Field ioStatus04 = Field.group(s_IO_STATUS_04, 0, 4);
    private final Field ioStatus0401 = Field.zoned(s_IO_STATUS_04, 0, 1, 0, false, false, false);
    private final Field ioStatus0403 = Field.zoned(s_IO_STATUS_04, 1, 3, 0, false, false, false);
    private final Field wsMiscVariables = Field.group(s_WS_MISC_VARIABLES, 0, 8);
    private final Field ggReturnCode = Field.binary(s_GG_RETURN_CODE, 0, 4, 0, true, false);
    private String dalytranId;  // DALYTRAN-ID PIC X(16)
    private String dalytranTypeCd;  // DALYTRAN-TYPE-CD PIC X(02)
    private String dalytranSource;  // DALYTRAN-SOURCE PIC X(10)
    private String dalytranDesc;  // DALYTRAN-DESC PIC X(100)
    private String dalytranMerchantName;  // DALYTRAN-MERCHANT-NAME PIC X(50)
    private String dalytranMerchantCity;  // DALYTRAN-MERCHANT-CITY PIC X(50)
    private String dalytranMerchantZip;  // DALYTRAN-MERCHANT-ZIP PIC X(10)
    private String dalytranCardNum;  // DALYTRAN-CARD-NUM PIC X(16)
    private String dalytranOrigTs;  // DALYTRAN-ORIG-TS PIC X(26)
    private String dalytranProcTs;  // DALYTRAN-PROC-TS PIC X(26)
    private String dalytranStat1;  // DALYTRAN-STAT1 PIC X
    private String dalytranStat2;  // DALYTRAN-STAT2 PIC X
    private BigDecimal custId;  // CUST-ID PIC 9(09) DISPLAY
    private String custFirstName;  // CUST-FIRST-NAME PIC X(25)
    private String custMiddleName;  // CUST-MIDDLE-NAME PIC X(25)
    private String custLastName;  // CUST-LAST-NAME PIC X(25)
    private String custAddrLine1;  // CUST-ADDR-LINE-1 PIC X(50)
    private String custAddrLine2;  // CUST-ADDR-LINE-2 PIC X(50)
    private String custAddrLine3;  // CUST-ADDR-LINE-3 PIC X(50)
    private String custAddrStateCd;  // CUST-ADDR-STATE-CD PIC X(02)
    private String custAddrCountryCd;  // CUST-ADDR-COUNTRY-CD PIC X(03)
    private String custAddrZip;  // CUST-ADDR-ZIP PIC X(10)
    private String custPhoneNum1;  // CUST-PHONE-NUM-1 PIC X(15)
    private String custPhoneNum2;  // CUST-PHONE-NUM-2 PIC X(15)
    private BigDecimal custSsn;  // CUST-SSN PIC 9(09) DISPLAY
    private String custGovtIssuedId;  // CUST-GOVT-ISSUED-ID PIC X(20)
    private String custDobYyyyMmDd;  // CUST-DOB-YYYY-MM-DD PIC X(10)
    private String custEftAccountId;  // CUST-EFT-ACCOUNT-ID PIC X(10)
    private String custPriCardHolderInd;  // CUST-PRI-CARD-HOLDER-IND PIC X(01)
    private BigDecimal custFicoCreditScore;  // CUST-FICO-CREDIT-SCORE PIC 9(03) DISPLAY
    private String custfileStat1;  // CUSTFILE-STAT1 PIC X
    private String custfileStat2;  // CUSTFILE-STAT2 PIC X
    private String cardNum;  // CARD-NUM PIC X(16)
    private BigDecimal cardAcctId;  // CARD-ACCT-ID PIC 9(11) DISPLAY
    private BigDecimal cardCvvCd;  // CARD-CVV-CD PIC 9(03) DISPLAY
    private String cardEmbossedName;  // CARD-EMBOSSED-NAME PIC X(50)
    private String cardExpiraionDate;  // CARD-EXPIRAION-DATE PIC X(10)
    private String cardActiveStatus;  // CARD-ACTIVE-STATUS PIC X(01)
    private String cardfileStat1;  // CARDFILE-STAT1 PIC X
    private String cardfileStat2;  // CARDFILE-STAT2 PIC X
    private String tranId;  // TRAN-ID PIC X(16)
    private String tranTypeCd;  // TRAN-TYPE-CD PIC X(02)
    private BigDecimal tranCatCd;  // TRAN-CAT-CD PIC 9(04) DISPLAY
    private String tranSource;  // TRAN-SOURCE PIC X(10)
    private String tranDesc;  // TRAN-DESC PIC X(100)
    private BigDecimal tranAmt;  // TRAN-AMT PIC S9(09)V99 DISPLAY
    private BigDecimal tranMerchantId;  // TRAN-MERCHANT-ID PIC 9(09) DISPLAY
    private String tranMerchantName;  // TRAN-MERCHANT-NAME PIC X(50)
    private String tranMerchantCity;  // TRAN-MERCHANT-CITY PIC X(50)
    private String tranMerchantZip;  // TRAN-MERCHANT-ZIP PIC X(10)
    private String tranCardNum;  // TRAN-CARD-NUM PIC X(16)
    private String tranOrigTs;  // TRAN-ORIG-TS PIC X(26)
    private String tranProcTs;  // TRAN-PROC-TS PIC X(26)
    private String tranfileStat1;  // TRANFILE-STAT1 PIC X
    private String tranfileStat2;  // TRANFILE-STAT2 PIC X
    private String ioStat1;  // IO-STAT1 PIC X
    private String ioStat2;  // IO-STAT2 PIC X
    private long applResult;  // APPL-RESULT PIC S9(9) BINARY
    private String endOfDailyTransFile;  // END-OF-DAILY-TRANS-FILE PIC X(01)
    private BigDecimal wsXrefReadStatus;  // WS-XREF-READ-STATUS PIC 9(04) DISPLAY
    private BigDecimal wsAcctReadStatus;  // WS-ACCT-READ-STATUS PIC 9(04) DISPLAY
    /** DALYTRAN-RECORD's bytes, its typed fields written into them first. */
    private Field pack_dalytranRecord() {
        Cobol.putText(Field.alphanumeric(s_DALYTRAN_RECORD, 0, 16, false), dalytranId, CS);
        Cobol.putText(Field.alphanumeric(s_DALYTRAN_RECORD, 16, 2, false), dalytranTypeCd, CS);
        Cobol.putText(Field.alphanumeric(s_DALYTRAN_RECORD, 22, 10, false), dalytranSource, CS);
        Cobol.putText(Field.alphanumeric(s_DALYTRAN_RECORD, 32, 100, false), dalytranDesc, CS);
        Cobol.putText(Field.alphanumeric(s_DALYTRAN_RECORD, 152, 50, false), dalytranMerchantName, CS);
        Cobol.putText(Field.alphanumeric(s_DALYTRAN_RECORD, 202, 50, false), dalytranMerchantCity, CS);
        Cobol.putText(Field.alphanumeric(s_DALYTRAN_RECORD, 252, 10, false), dalytranMerchantZip, CS);
        Cobol.putText(Field.alphanumeric(s_DALYTRAN_RECORD, 262, 16, false), dalytranCardNum, CS);
        Cobol.putText(Field.alphanumeric(s_DALYTRAN_RECORD, 278, 26, false), dalytranOrigTs, CS);
        Cobol.putText(Field.alphanumeric(s_DALYTRAN_RECORD, 304, 26, false), dalytranProcTs, CS);
        return dalytranRecord;
    }

    /** DALYTRAN-RECORD's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_dalytranRecord() {
        dalytranId = Cobol.text(Field.alphanumeric(s_DALYTRAN_RECORD, 0, 16, false), CS);
        dalytranTypeCd = Cobol.text(Field.alphanumeric(s_DALYTRAN_RECORD, 16, 2, false), CS);
        dalytranSource = Cobol.text(Field.alphanumeric(s_DALYTRAN_RECORD, 22, 10, false), CS);
        dalytranDesc = Cobol.text(Field.alphanumeric(s_DALYTRAN_RECORD, 32, 100, false), CS);
        dalytranMerchantName = Cobol.text(Field.alphanumeric(s_DALYTRAN_RECORD, 152, 50, false), CS);
        dalytranMerchantCity = Cobol.text(Field.alphanumeric(s_DALYTRAN_RECORD, 202, 50, false), CS);
        dalytranMerchantZip = Cobol.text(Field.alphanumeric(s_DALYTRAN_RECORD, 252, 10, false), CS);
        dalytranCardNum = Cobol.text(Field.alphanumeric(s_DALYTRAN_RECORD, 262, 16, false), CS);
        dalytranOrigTs = Cobol.text(Field.alphanumeric(s_DALYTRAN_RECORD, 278, 26, false), CS);
        dalytranProcTs = Cobol.text(Field.alphanumeric(s_DALYTRAN_RECORD, 304, 26, false), CS);
    }

    /** DALYTRAN-STATUS's bytes, its typed fields written into them first. */
    private Field pack_dalytranStatus() {
        Cobol.putText(Field.alphanumeric(s_DALYTRAN_STATUS, 0, 1, false), dalytranStat1, CS);
        Cobol.putText(Field.alphanumeric(s_DALYTRAN_STATUS, 1, 1, false), dalytranStat2, CS);
        return dalytranStatus;
    }

    /** DALYTRAN-STATUS's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_dalytranStatus() {
        dalytranStat1 = Cobol.text(Field.alphanumeric(s_DALYTRAN_STATUS, 0, 1, false), CS);
        dalytranStat2 = Cobol.text(Field.alphanumeric(s_DALYTRAN_STATUS, 1, 1, false), CS);
    }

    /** IO-STATUS's bytes, its typed fields written into them first. */
    private Field pack_ioStatus() {
        Cobol.putText(Field.alphanumeric(s_IO_STATUS, 0, 1, false), ioStat1, CS);
        Cobol.putText(Field.alphanumeric(s_IO_STATUS, 1, 1, false), ioStat2, CS);
        return ioStatus;
    }

    /** IO-STATUS's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_ioStatus() {
        ioStat1 = Cobol.text(Field.alphanumeric(s_IO_STATUS, 0, 1, false), CS);
        ioStat2 = Cobol.text(Field.alphanumeric(s_IO_STATUS, 1, 1, false), CS);
    }

    /** CUSTFILE-STATUS's bytes, its typed fields written into them first. */
    private Field pack_custfileStatus() {
        Cobol.putText(Field.alphanumeric(s_CUSTFILE_STATUS, 0, 1, false), custfileStat1, CS);
        Cobol.putText(Field.alphanumeric(s_CUSTFILE_STATUS, 1, 1, false), custfileStat2, CS);
        return custfileStatus;
    }

    /** CUSTFILE-STATUS's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_custfileStatus() {
        custfileStat1 = Cobol.text(Field.alphanumeric(s_CUSTFILE_STATUS, 0, 1, false), CS);
        custfileStat2 = Cobol.text(Field.alphanumeric(s_CUSTFILE_STATUS, 1, 1, false), CS);
    }

    /** CARDFILE-STATUS's bytes, its typed fields written into them first. */
    private Field pack_cardfileStatus() {
        Cobol.putText(Field.alphanumeric(s_CARDFILE_STATUS, 0, 1, false), cardfileStat1, CS);
        Cobol.putText(Field.alphanumeric(s_CARDFILE_STATUS, 1, 1, false), cardfileStat2, CS);
        return cardfileStatus;
    }

    /** CARDFILE-STATUS's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_cardfileStatus() {
        cardfileStat1 = Cobol.text(Field.alphanumeric(s_CARDFILE_STATUS, 0, 1, false), CS);
        cardfileStat2 = Cobol.text(Field.alphanumeric(s_CARDFILE_STATUS, 1, 1, false), CS);
    }

    /** TRANFILE-STATUS's bytes, its typed fields written into them first. */
    private Field pack_tranfileStatus() {
        Cobol.putText(Field.alphanumeric(s_TRANFILE_STATUS, 0, 1, false), tranfileStat1, CS);
        Cobol.putText(Field.alphanumeric(s_TRANFILE_STATUS, 1, 1, false), tranfileStat2, CS);
        return tranfileStatus;
    }

    /** TRANFILE-STATUS's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_tranfileStatus() {
        tranfileStat1 = Cobol.text(Field.alphanumeric(s_TRANFILE_STATUS, 0, 1, false), CS);
        tranfileStat2 = Cobol.text(Field.alphanumeric(s_TRANFILE_STATUS, 1, 1, false), CS);
    }


    private static Integer id_CustomerRecord(byte[] rec) {
        Storage s = Storage.of(rec);
        return Cobol.num(Field.zoned(s, 0, 9, 0, false, false, false), CS).intValue();
    }

    private static String id_CardXrefRecord(byte[] rec) {
        Storage s = Storage.of(rec);
        return Cobol.text(Field.alphanumeric(s, 0, 16, false), CS);
    }

    private static String id_CardRecord(byte[] rec) {
        Storage s = Storage.of(rec);
        return Cobol.text(Field.alphanumeric(s, 0, 16, false), CS);
    }

    private static Long id_AccountRecord(byte[] rec) {
        Storage s = Storage.of(rec);
        return Cobol.num(Field.zoned(s, 0, 11, 0, false, false, false), CS).longValue();
    }

    private DetFiles.DetFile DALYTRAN_FILE;
    private DetFiles.DetFile CUSTOMER_FILE;
    private DetFiles.DetFile XREF_FILE;
    private DetFiles.DetFile CARD_FILE;
    private DetFiles.DetFile ACCOUNT_FILE;
    private DetFiles.DetFile TRANSACT_FILE;

    private final CustomerRecordRepository customerRecordRepository;
    private final CardXrefRecordRepository cardXrefRecordRepository;
    private final CardRecordRepository cardRecordRepository;
    private final AccountRecordRepository accountRecordRepository;
    private final DatasetResolver datasets;
    private final CobolFiles files;
    private final MainframeClock clock;

    public Cbtrn01cService(CustomerRecordRepository customerRecordRepository, CardXrefRecordRepository cardXrefRecordRepository, CardRecordRepository cardRecordRepository, AccountRecordRepository accountRecordRepository, DatasetResolver datasets, CobolFiles files, MainframeClock clock) {
        this.customerRecordRepository = customerRecordRepository;
        this.cardXrefRecordRepository = cardXrefRecordRepository;
        this.cardRecordRepository = cardRecordRepository;
        this.accountRecordRepository = accountRecordRepository;
        this.datasets = datasets;
        this.files = files;
        this.clock = clock;
    }

    /** WORKING-STORAGE (and every storage) as its VALUE clauses set it: each entry point starts from here. */
    private void initialState() {
        System.arraycopy(IMAGE_s_FD_TRAN_RECORD, 0, s_FD_TRAN_RECORD.bytes, 0, IMAGE_s_FD_TRAN_RECORD.length);
        System.arraycopy(IMAGE_s_FD_CUSTFILE_REC, 0, s_FD_CUSTFILE_REC.bytes, 0, IMAGE_s_FD_CUSTFILE_REC.length);
        System.arraycopy(IMAGE_s_FD_XREFFILE_REC, 0, s_FD_XREFFILE_REC.bytes, 0, IMAGE_s_FD_XREFFILE_REC.length);
        System.arraycopy(IMAGE_s_FD_CARDFILE_REC, 0, s_FD_CARDFILE_REC.bytes, 0, IMAGE_s_FD_CARDFILE_REC.length);
        System.arraycopy(IMAGE_s_FD_ACCTFILE_REC, 0, s_FD_ACCTFILE_REC.bytes, 0, IMAGE_s_FD_ACCTFILE_REC.length);
        System.arraycopy(IMAGE_s_FD_TRANFILE_REC, 0, s_FD_TRANFILE_REC.bytes, 0, IMAGE_s_FD_TRANFILE_REC.length);
        System.arraycopy(IMAGE_s_DALYTRAN_RECORD, 0, s_DALYTRAN_RECORD.bytes, 0, IMAGE_s_DALYTRAN_RECORD.length);
        System.arraycopy(IMAGE_s_DALYTRAN_STATUS, 0, s_DALYTRAN_STATUS.bytes, 0, IMAGE_s_DALYTRAN_STATUS.length);
        System.arraycopy(IMAGE_s_CUSTOMER_RECORD, 0, s_CUSTOMER_RECORD.bytes, 0, IMAGE_s_CUSTOMER_RECORD.length);
        System.arraycopy(IMAGE_s_CUSTFILE_STATUS, 0, s_CUSTFILE_STATUS.bytes, 0, IMAGE_s_CUSTFILE_STATUS.length);
        System.arraycopy(IMAGE_s_CARD_XREF_RECORD, 0, s_CARD_XREF_RECORD.bytes, 0, IMAGE_s_CARD_XREF_RECORD.length);
        System.arraycopy(IMAGE_s_XREFFILE_STATUS, 0, s_XREFFILE_STATUS.bytes, 0, IMAGE_s_XREFFILE_STATUS.length);
        System.arraycopy(IMAGE_s_CARD_RECORD, 0, s_CARD_RECORD.bytes, 0, IMAGE_s_CARD_RECORD.length);
        System.arraycopy(IMAGE_s_CARDFILE_STATUS, 0, s_CARDFILE_STATUS.bytes, 0, IMAGE_s_CARDFILE_STATUS.length);
        System.arraycopy(IMAGE_s_ACCOUNT_RECORD, 0, s_ACCOUNT_RECORD.bytes, 0, IMAGE_s_ACCOUNT_RECORD.length);
        System.arraycopy(IMAGE_s_ACCTFILE_STATUS, 0, s_ACCTFILE_STATUS.bytes, 0, IMAGE_s_ACCTFILE_STATUS.length);
        System.arraycopy(IMAGE_s_TRAN_RECORD, 0, s_TRAN_RECORD.bytes, 0, IMAGE_s_TRAN_RECORD.length);
        System.arraycopy(IMAGE_s_TRANFILE_STATUS, 0, s_TRANFILE_STATUS.bytes, 0, IMAGE_s_TRANFILE_STATUS.length);
        System.arraycopy(IMAGE_s_IO_STATUS, 0, s_IO_STATUS.bytes, 0, IMAGE_s_IO_STATUS.length);
        System.arraycopy(IMAGE_s_TWO_BYTES_BINARY, 0, s_TWO_BYTES_BINARY.bytes, 0, IMAGE_s_TWO_BYTES_BINARY.length);
        System.arraycopy(IMAGE_s_IO_STATUS_04, 0, s_IO_STATUS_04.bytes, 0, IMAGE_s_IO_STATUS_04.length);
        System.arraycopy(IMAGE_s_WS_MISC_VARIABLES, 0, s_WS_MISC_VARIABLES.bytes, 0, IMAGE_s_WS_MISC_VARIABLES.length);
        System.arraycopy(IMAGE_s_GG_RETURN_CODE, 0, s_GG_RETURN_CODE.bytes, 0, IMAGE_s_GG_RETURN_CODE.length);
        dalytranId = "                ";
        dalytranTypeCd = "  ";
        dalytranSource = "          ";
        dalytranDesc = "                                                                                                    ";
        dalytranMerchantName = "                                                  ";
        dalytranMerchantCity = "                                                  ";
        dalytranMerchantZip = "          ";
        dalytranCardNum = "                ";
        dalytranOrigTs = "                          ";
        dalytranProcTs = "                          ";
        dalytranStat1 = " ";
        dalytranStat2 = " ";
        custId = new BigDecimal("0");
        custFirstName = "                         ";
        custMiddleName = "                         ";
        custLastName = "                         ";
        custAddrLine1 = "                                                  ";
        custAddrLine2 = "                                                  ";
        custAddrLine3 = "                                                  ";
        custAddrStateCd = "  ";
        custAddrCountryCd = "   ";
        custAddrZip = "          ";
        custPhoneNum1 = "               ";
        custPhoneNum2 = "               ";
        custSsn = new BigDecimal("0");
        custGovtIssuedId = "                    ";
        custDobYyyyMmDd = "          ";
        custEftAccountId = "          ";
        custPriCardHolderInd = " ";
        custFicoCreditScore = new BigDecimal("0");
        custfileStat1 = " ";
        custfileStat2 = " ";
        cardNum = "                ";
        cardAcctId = new BigDecimal("0");
        cardCvvCd = new BigDecimal("0");
        cardEmbossedName = "                                                  ";
        cardExpiraionDate = "          ";
        cardActiveStatus = " ";
        cardfileStat1 = " ";
        cardfileStat2 = " ";
        tranId = "                ";
        tranTypeCd = "  ";
        tranCatCd = new BigDecimal("0");
        tranSource = "          ";
        tranDesc = "                                                                                                    ";
        tranAmt = new BigDecimal("0");
        tranMerchantId = new BigDecimal("0");
        tranMerchantName = "                                                  ";
        tranMerchantCity = "                                                  ";
        tranMerchantZip = "          ";
        tranCardNum = "                ";
        tranOrigTs = "                          ";
        tranProcTs = "                          ";
        tranfileStat1 = " ";
        tranfileStat2 = " ";
        ioStat1 = " ";
        ioStat2 = " ";
        applResult = 0L;
        endOfDailyTransFile = "N";
        wsXrefReadStatus = new BigDecimal("0");
        wsAcctReadStatus = new BigDecimal("0");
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
            DALYTRAN_FILE = new DetFiles.Sequential(files, "DALYTRAN", () -> datasets.path(dd(dds, "DALYTRAN")), s_FD_TRAN_RECORD, 0, 350);
            CUSTOMER_FILE = new DetFiles.Indexed<CustomerRecord>(files, "CUSTFILE", s_FD_CUSTFILE_REC, 0, 500, 0, 9, customerRecordRepository::findAll, e -> e.toRecord(CS), b -> CustomerRecord.fromRecord(b, CS), customerRecordRepository::save, CS).withFindById(rec -> customerRecordRepository.findById(id_CustomerRecord(rec)));
            XREF_FILE = new DetFiles.Indexed<CardXrefRecord>(files, "XREFFILE", s_FD_XREFFILE_REC, 0, 50, 0, 16, cardXrefRecordRepository::findAll, e -> e.toRecord(CS), b -> CardXrefRecord.fromRecord(b, CS), cardXrefRecordRepository::save, CS).withFindById(rec -> cardXrefRecordRepository.findById(id_CardXrefRecord(rec)));
            CARD_FILE = new DetFiles.Indexed<CardRecord>(files, "CARDFILE", s_FD_CARDFILE_REC, 0, 150, 0, 16, cardRecordRepository::findAll, e -> e.toRecord(CS), b -> CardRecord.fromRecord(b, CS), cardRecordRepository::save, CS).withFindById(rec -> cardRecordRepository.findById(id_CardRecord(rec)));
            ACCOUNT_FILE = new DetFiles.Indexed<AccountRecord>(files, "ACCTFILE", s_FD_ACCTFILE_REC, 0, 300, 0, 11, accountRecordRepository::findAll, e -> e.toRecord(CS), b -> AccountRecord.fromRecord(b, CS), accountRecordRepository::save, CS).withFindById(rec -> accountRecordRepository.findById(id_AccountRecord(rec)));
            TRANSACT_FILE = new DetFiles.Unbound(files, "TRANFILE");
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
        p1000DalytranGetNext();
        p2000LookupXref();
        p3000ReadAccount();
        p0000DalytranOpen();
        p0100CustfileOpen();
        p0200XreffileOpen();
        p0300CardfileOpen();
        p0400AcctfileOpen();
        p0500TranfileOpen();
        p9000DalytranClose();
        p9100CustfileClose();
        p9200XreffileClose();
        p9300CardfileClose();
        p9400AcctfileClose();
        p9500TranfileClose();
        zAbendProgram();
        zDisplayIoStatus(ioStat1, ioStat2);
    }

    /** MAIN-PARA. */
    private void mainPara() {
        // DISPLAY 'START OF EXECUTION OF PROGRAM CBTRN01C'
        Sysout.display("START OF EXECUTION OF PROGRAM CBTRN01C");
        // PERFORM 0000-DALYTRAN-OPEN
        p0000DalytranOpen();
        // PERFORM 0100-CUSTFILE-OPEN
        p0100CustfileOpen();
        // PERFORM 0200-XREFFILE-OPEN
        p0200XreffileOpen();
        // PERFORM 0300-CARDFILE-OPEN
        p0300CardfileOpen();
        // PERFORM 0400-ACCTFILE-OPEN
        p0400AcctfileOpen();
        // PERFORM 0500-TRANFILE-OPEN
        p0500TranfileOpen();
        // PERFORM UNTIL END-OF-DAILY-TRANS-FILE = 'Y'
        while (!(endOfDailyTransFile.equals("Y"))) {
            // IF END-OF-DAILY-TRANS-FILE = 'N'
            if (endOfDailyTransFile.equals("N")) {
                // PERFORM 1000-DALYTRAN-GET-NEXT
                p1000DalytranGetNext();
                // IF END-OF-DAILY-TRANS-FILE = 'N'
                if (endOfDailyTransFile.equals("N")) {
                    // DISPLAY DALYTRAN-RECORD
                    pack_dalytranRecord();
                    Sysout.display(Cobol.displayText(dalytranRecord, CS));
                    unpack_dalytranRecord();
                }
                // MOVE 0 TO WS-XREF-READ-STATUS
                wsXrefReadStatus = Cobol.zoned(D0, 4, 0, false, false, CS);
                // MOVE DALYTRAN-CARD-NUM TO XREF-CARD-NUM
                Cobol.move(dalytranCardNum, xrefCardNum, CS);
                // PERFORM 2000-LOOKUP-XREF
                p2000LookupXref();
                // IF WS-XREF-READ-STATUS = 0
                if (wsXrefReadStatus.compareTo(D0) == 0) {
                    // MOVE 0 TO WS-ACCT-READ-STATUS
                    wsAcctReadStatus = Cobol.zoned(D0, 4, 0, false, false, CS);
                    // MOVE XREF-ACCT-ID TO ACCT-ID
                    Cobol.move(xrefAcctId, acctId, CS);
                    // PERFORM 3000-READ-ACCOUNT
                    p3000ReadAccount();
                    // IF WS-ACCT-READ-STATUS NOT = 0
                    if (!(wsAcctReadStatus.compareTo(D0) == 0)) {
                        // DISPLAY 'ACCOUNT ' ACCT-ID ' NOT FOUND'
                        Sysout.display("ACCOUNT ", Cobol.displayText(acctId, CS), " NOT FOUND");
                    }
                } else {
                    // DISPLAY 'CARD NUMBER ' DALYTRAN-CARD-NUM ' COULD NOT BE VERIFIED. SKIPPING TRANSACTION ID-' DALYTRAN-ID
                    Sysout.display("CARD NUMBER ", dalytranCardNum, " COULD NOT BE VERIFIED. SKIPPING TRANSACTION ID-", dalytranId);
                }
            }
        }
        // PERFORM 9000-DALYTRAN-CLOSE
        p9000DalytranClose();
        // PERFORM 9100-CUSTFILE-CLOSE
        p9100CustfileClose();
        // PERFORM 9200-XREFFILE-CLOSE
        p9200XreffileClose();
        // PERFORM 9300-CARDFILE-CLOSE
        p9300CardfileClose();
        // PERFORM 9400-ACCTFILE-CLOSE
        p9400AcctfileClose();
        // PERFORM 9500-TRANFILE-CLOSE
        p9500TranfileClose();
        // DISPLAY 'END OF EXECUTION OF PROGRAM CBTRN01C'
        Sysout.display("END OF EXECUTION OF PROGRAM CBTRN01C");
        // GOBACK
        if (true) throw new Goback();
    }

    /** 1000-DALYTRAN-GET-NEXT. */
    private void p1000DalytranGetNext() {
        // READ DALYTRAN-FILE INTO DALYTRAN-RECORD
        pack_dalytranStatus();
        pack_dalytranRecord();
        String st1 = DALYTRAN_FILE.readNext();
        Cobol.move(st1, dalytranStatus, CS);
        if (st1.startsWith("0")) {
            Cobol.move(fdTranRecord, dalytranRecord, CS);
        }
        unpack_dalytranStatus();
        unpack_dalytranRecord();
        // IF DALYTRAN-STATUS = '00'
        if (Cobol.compare(pack_dalytranStatus(), "00", CS) == 0) {
            // MOVE 0 TO APPL-RESULT
            applResult = 0L;
        } else {
            // ELSE IF DALYTRAN-STATUS = '10'
            if (Cobol.compare(pack_dalytranStatus(), "10", CS) == 0) {
                // MOVE 16 TO APPL-RESULT
                applResult = 16L;
            } else {
                // MOVE 12 TO APPL-RESULT
                applResult = 12L;
            }
        }
        // IF APPL-AOK
        if (isApplAok()) {
            // CONTINUE
        } else {
            // ELSE IF APPL-EOF
            if (isApplEof()) {
                // MOVE 'Y' TO END-OF-DAILY-TRANS-FILE
                endOfDailyTransFile = "Y";
            } else {
                // DISPLAY 'ERROR READING DAILY TRANSACTION FILE'
                Sysout.display("ERROR READING DAILY TRANSACTION FILE");
                // MOVE DALYTRAN-STATUS TO IO-STATUS
                pack_ioStatus();
                pack_dalytranStatus();
                Cobol.move(dalytranStatus, ioStatus, CS);
                unpack_ioStatus();
                // PERFORM Z-DISPLAY-IO-STATUS
                zDisplayIoStatus(ioStat1, ioStat2);
                // PERFORM Z-ABEND-PROGRAM
                zAbendProgram();
            }
        }
        // EXIT
    }

    /** 2000-LOOKUP-XREF. */
    private void p2000LookupXref() {
        // MOVE XREF-CARD-NUM TO FD-XREF-CARD-NUM
        Cobol.move(xrefCardNum, fdXrefCardNum, CS);
        // READ XREF-FILE RECORD INTO CARD-XREF-RECORD KEY IS FD-XREF-CARD-NUM
        String st2 = XREF_FILE.readKey(0, 16);
        Cobol.move(st2, xreffileStatus, CS);
        if (st2.startsWith("0")) {
            Cobol.move(fdXreffileRec, cardXrefRecord, CS);
        }
        if (st2.equals("21") || st2.equals("22") || st2.equals("23") || st2.equals("24")) {
            // DISPLAY 'INVALID CARD NUMBER FOR XREF'
            Sysout.display("INVALID CARD NUMBER FOR XREF");
            // MOVE 4 TO WS-XREF-READ-STATUS
            wsXrefReadStatus = Cobol.zoned(D4, 4, 0, false, false, CS);
        }
        if (st2.startsWith("0")) {
            // DISPLAY 'SUCCESSFUL READ OF XREF'
            Sysout.display("SUCCESSFUL READ OF XREF");
            // DISPLAY 'CARD NUMBER: ' XREF-CARD-NUM
            Sysout.display("CARD NUMBER: ", Cobol.displayText(xrefCardNum, CS));
            // DISPLAY 'ACCOUNT ID : ' XREF-ACCT-ID
            Sysout.display("ACCOUNT ID : ", Cobol.displayText(xrefAcctId, CS));
            // DISPLAY 'CUSTOMER ID: ' XREF-CUST-ID
            Sysout.display("CUSTOMER ID: ", Cobol.displayText(xrefCustId, CS));
        }
    }

    /** 3000-READ-ACCOUNT. */
    private void p3000ReadAccount() {
        // MOVE ACCT-ID TO FD-ACCT-ID
        Cobol.move(acctId, fdAcctId, CS);
        // READ ACCOUNT-FILE RECORD INTO ACCOUNT-RECORD KEY IS FD-ACCT-ID
        String st3 = ACCOUNT_FILE.readKey(0, 11);
        Cobol.move(st3, acctfileStatus, CS);
        if (st3.startsWith("0")) {
            Cobol.move(fdAcctfileRec, accountRecord, CS);
        }
        if (st3.equals("21") || st3.equals("22") || st3.equals("23") || st3.equals("24")) {
            // DISPLAY 'INVALID ACCOUNT NUMBER FOUND'
            Sysout.display("INVALID ACCOUNT NUMBER FOUND");
            // MOVE 4 TO WS-ACCT-READ-STATUS
            wsAcctReadStatus = Cobol.zoned(D4, 4, 0, false, false, CS);
        }
        if (st3.startsWith("0")) {
            // DISPLAY 'SUCCESSFUL READ OF ACCOUNT FILE'
            Sysout.display("SUCCESSFUL READ OF ACCOUNT FILE");
        }
    }

    /** 0000-DALYTRAN-OPEN. */
    private void p0000DalytranOpen() {
        // MOVE 8 TO APPL-RESULT
        applResult = 8L;
        // OPEN INPUT DALYTRAN-FILE
        pack_dalytranStatus();
        String st4 = DALYTRAN_FILE.open("INPUT");
        Cobol.move(st4, dalytranStatus, CS);
        unpack_dalytranStatus();
        // IF DALYTRAN-STATUS = '00'
        if (Cobol.compare(pack_dalytranStatus(), "00", CS) == 0) {
            // MOVE 0 TO APPL-RESULT
            applResult = 0L;
        } else {
            // MOVE 12 TO APPL-RESULT
            applResult = 12L;
        }
        // IF APPL-AOK
        if (isApplAok()) {
            // CONTINUE
        } else {
            // DISPLAY 'ERROR OPENING DAILY TRANSACTION FILE'
            Sysout.display("ERROR OPENING DAILY TRANSACTION FILE");
            // MOVE DALYTRAN-STATUS TO IO-STATUS
            pack_ioStatus();
            pack_dalytranStatus();
            Cobol.move(dalytranStatus, ioStatus, CS);
            unpack_ioStatus();
            // PERFORM Z-DISPLAY-IO-STATUS
            zDisplayIoStatus(ioStat1, ioStat2);
            // PERFORM Z-ABEND-PROGRAM
            zAbendProgram();
        }
        // EXIT
    }

    /** 0100-CUSTFILE-OPEN. */
    private void p0100CustfileOpen() {
        // MOVE 8 TO APPL-RESULT
        applResult = 8L;
        // OPEN INPUT CUSTOMER-FILE
        pack_custfileStatus();
        String st5 = CUSTOMER_FILE.open("INPUT");
        Cobol.move(st5, custfileStatus, CS);
        unpack_custfileStatus();
        // IF CUSTFILE-STATUS = '00'
        if (Cobol.compare(pack_custfileStatus(), "00", CS) == 0) {
            // MOVE 0 TO APPL-RESULT
            applResult = 0L;
        } else {
            // MOVE 12 TO APPL-RESULT
            applResult = 12L;
        }
        // IF APPL-AOK
        if (isApplAok()) {
            // CONTINUE
        } else {
            // DISPLAY 'ERROR OPENING CUSTOMER FILE'
            Sysout.display("ERROR OPENING CUSTOMER FILE");
            // MOVE CUSTFILE-STATUS TO IO-STATUS
            pack_ioStatus();
            pack_custfileStatus();
            Cobol.move(custfileStatus, ioStatus, CS);
            unpack_ioStatus();
            // PERFORM Z-DISPLAY-IO-STATUS
            zDisplayIoStatus(ioStat1, ioStat2);
            // PERFORM Z-ABEND-PROGRAM
            zAbendProgram();
        }
        // EXIT
    }

    /** 0200-XREFFILE-OPEN. */
    private void p0200XreffileOpen() {
        // MOVE 8 TO APPL-RESULT
        applResult = 8L;
        // OPEN INPUT XREF-FILE
        String st6 = XREF_FILE.open("INPUT");
        Cobol.move(st6, xreffileStatus, CS);
        // IF XREFFILE-STATUS = '00'
        if (Cobol.compare(xreffileStatus, "00", CS) == 0) {
            // MOVE 0 TO APPL-RESULT
            applResult = 0L;
        } else {
            // MOVE 12 TO APPL-RESULT
            applResult = 12L;
        }
        // IF APPL-AOK
        if (isApplAok()) {
            // CONTINUE
        } else {
            // DISPLAY 'ERROR OPENING CROSS REF FILE'
            Sysout.display("ERROR OPENING CROSS REF FILE");
            // MOVE XREFFILE-STATUS TO IO-STATUS
            pack_ioStatus();
            Cobol.move(xreffileStatus, ioStatus, CS);
            unpack_ioStatus();
            // PERFORM Z-DISPLAY-IO-STATUS
            zDisplayIoStatus(ioStat1, ioStat2);
            // PERFORM Z-ABEND-PROGRAM
            zAbendProgram();
        }
        // EXIT
    }

    /** 0300-CARDFILE-OPEN. */
    private void p0300CardfileOpen() {
        // MOVE 8 TO APPL-RESULT
        applResult = 8L;
        // OPEN INPUT CARD-FILE
        pack_cardfileStatus();
        String st7 = CARD_FILE.open("INPUT");
        Cobol.move(st7, cardfileStatus, CS);
        unpack_cardfileStatus();
        // IF CARDFILE-STATUS = '00'
        if (Cobol.compare(pack_cardfileStatus(), "00", CS) == 0) {
            // MOVE 0 TO APPL-RESULT
            applResult = 0L;
        } else {
            // MOVE 12 TO APPL-RESULT
            applResult = 12L;
        }
        // IF APPL-AOK
        if (isApplAok()) {
            // CONTINUE
        } else {
            // DISPLAY 'ERROR OPENING CARD FILE'
            Sysout.display("ERROR OPENING CARD FILE");
            // MOVE CARDFILE-STATUS TO IO-STATUS
            pack_ioStatus();
            pack_cardfileStatus();
            Cobol.move(cardfileStatus, ioStatus, CS);
            unpack_ioStatus();
            // PERFORM Z-DISPLAY-IO-STATUS
            zDisplayIoStatus(ioStat1, ioStat2);
            // PERFORM Z-ABEND-PROGRAM
            zAbendProgram();
        }
        // EXIT
    }

    /** 0400-ACCTFILE-OPEN. */
    private void p0400AcctfileOpen() {
        // MOVE 8 TO APPL-RESULT
        applResult = 8L;
        // OPEN INPUT ACCOUNT-FILE
        String st8 = ACCOUNT_FILE.open("INPUT");
        Cobol.move(st8, acctfileStatus, CS);
        // IF ACCTFILE-STATUS = '00'
        if (Cobol.compare(acctfileStatus, "00", CS) == 0) {
            // MOVE 0 TO APPL-RESULT
            applResult = 0L;
        } else {
            // MOVE 12 TO APPL-RESULT
            applResult = 12L;
        }
        // IF APPL-AOK
        if (isApplAok()) {
            // CONTINUE
        } else {
            // DISPLAY 'ERROR OPENING ACCOUNT FILE'
            Sysout.display("ERROR OPENING ACCOUNT FILE");
            // MOVE ACCTFILE-STATUS TO IO-STATUS
            pack_ioStatus();
            Cobol.move(acctfileStatus, ioStatus, CS);
            unpack_ioStatus();
            // PERFORM Z-DISPLAY-IO-STATUS
            zDisplayIoStatus(ioStat1, ioStat2);
            // PERFORM Z-ABEND-PROGRAM
            zAbendProgram();
        }
        // EXIT
    }

    /** 0500-TRANFILE-OPEN. */
    private void p0500TranfileOpen() {
        // MOVE 8 TO APPL-RESULT
        applResult = 8L;
        // OPEN INPUT TRANSACT-FILE
        pack_tranfileStatus();
        String st9 = TRANSACT_FILE.open("INPUT");
        Cobol.move(st9, tranfileStatus, CS);
        unpack_tranfileStatus();
        // IF TRANFILE-STATUS = '00'
        if (Cobol.compare(pack_tranfileStatus(), "00", CS) == 0) {
            // MOVE 0 TO APPL-RESULT
            applResult = 0L;
        } else {
            // MOVE 12 TO APPL-RESULT
            applResult = 12L;
        }
        // IF APPL-AOK
        if (isApplAok()) {
            // CONTINUE
        } else {
            // DISPLAY 'ERROR OPENING TRANSACTION FILE'
            Sysout.display("ERROR OPENING TRANSACTION FILE");
            // MOVE TRANFILE-STATUS TO IO-STATUS
            pack_ioStatus();
            pack_tranfileStatus();
            Cobol.move(tranfileStatus, ioStatus, CS);
            unpack_ioStatus();
            // PERFORM Z-DISPLAY-IO-STATUS
            zDisplayIoStatus(ioStat1, ioStat2);
            // PERFORM Z-ABEND-PROGRAM
            zAbendProgram();
        }
        // EXIT
    }

    /** 9000-DALYTRAN-CLOSE. */
    private void p9000DalytranClose() {
        // ADD 8 TO ZERO GIVING APPL-RESULT
        BigDecimal v10 = D8.add(BigDecimal.ZERO);
        applResult = Cobol.binary(v10, 9, true, false, CS);
        // CLOSE DALYTRAN-FILE
        pack_dalytranStatus();
        String st11 = DALYTRAN_FILE.close();
        Cobol.move(st11, dalytranStatus, CS);
        unpack_dalytranStatus();
        // IF DALYTRAN-STATUS = '00'
        if (Cobol.compare(pack_dalytranStatus(), "00", CS) == 0) {
            // MOVE 0 TO APPL-RESULT
            applResult = 0L;
        } else {
            // MOVE 12 TO APPL-RESULT
            applResult = 12L;
        }
        // IF APPL-AOK
        if (isApplAok()) {
            // CONTINUE
        } else {
            // DISPLAY 'ERROR CLOSING CUSTOMER FILE'
            Sysout.display("ERROR CLOSING CUSTOMER FILE");
            // MOVE CUSTFILE-STATUS TO IO-STATUS
            pack_ioStatus();
            pack_custfileStatus();
            Cobol.move(custfileStatus, ioStatus, CS);
            unpack_ioStatus();
            // PERFORM Z-DISPLAY-IO-STATUS
            zDisplayIoStatus(ioStat1, ioStat2);
            // PERFORM Z-ABEND-PROGRAM
            zAbendProgram();
        }
        // EXIT
    }

    /** 9100-CUSTFILE-CLOSE. */
    private void p9100CustfileClose() {
        // ADD 8 TO ZERO GIVING APPL-RESULT
        BigDecimal v12 = D8.add(BigDecimal.ZERO);
        applResult = Cobol.binary(v12, 9, true, false, CS);
        // CLOSE CUSTOMER-FILE
        pack_custfileStatus();
        String st13 = CUSTOMER_FILE.close();
        Cobol.move(st13, custfileStatus, CS);
        unpack_custfileStatus();
        // IF CUSTFILE-STATUS = '00'
        if (Cobol.compare(pack_custfileStatus(), "00", CS) == 0) {
            // MOVE 0 TO APPL-RESULT
            applResult = 0L;
        } else {
            // MOVE 12 TO APPL-RESULT
            applResult = 12L;
        }
        // IF APPL-AOK
        if (isApplAok()) {
            // CONTINUE
        } else {
            // DISPLAY 'ERROR CLOSING CUSTOMER FILE'
            Sysout.display("ERROR CLOSING CUSTOMER FILE");
            // MOVE CUSTFILE-STATUS TO IO-STATUS
            pack_ioStatus();
            pack_custfileStatus();
            Cobol.move(custfileStatus, ioStatus, CS);
            unpack_ioStatus();
            // PERFORM Z-DISPLAY-IO-STATUS
            zDisplayIoStatus(ioStat1, ioStat2);
            // PERFORM Z-ABEND-PROGRAM
            zAbendProgram();
        }
        // EXIT
    }

    /** 9200-XREFFILE-CLOSE. */
    private void p9200XreffileClose() {
        // ADD 8 TO ZERO GIVING APPL-RESULT
        BigDecimal v14 = D8.add(BigDecimal.ZERO);
        applResult = Cobol.binary(v14, 9, true, false, CS);
        // CLOSE XREF-FILE
        String st15 = XREF_FILE.close();
        Cobol.move(st15, xreffileStatus, CS);
        // IF XREFFILE-STATUS = '00'
        if (Cobol.compare(xreffileStatus, "00", CS) == 0) {
            // MOVE 0 TO APPL-RESULT
            applResult = 0L;
        } else {
            // MOVE 12 TO APPL-RESULT
            applResult = 12L;
        }
        // IF APPL-AOK
        if (isApplAok()) {
            // CONTINUE
        } else {
            // DISPLAY 'ERROR CLOSING CROSS REF FILE'
            Sysout.display("ERROR CLOSING CROSS REF FILE");
            // MOVE XREFFILE-STATUS TO IO-STATUS
            pack_ioStatus();
            Cobol.move(xreffileStatus, ioStatus, CS);
            unpack_ioStatus();
            // PERFORM Z-DISPLAY-IO-STATUS
            zDisplayIoStatus(ioStat1, ioStat2);
            // PERFORM Z-ABEND-PROGRAM
            zAbendProgram();
        }
        // EXIT
    }

    /** 9300-CARDFILE-CLOSE. */
    private void p9300CardfileClose() {
        // ADD 8 TO ZERO GIVING APPL-RESULT
        BigDecimal v16 = D8.add(BigDecimal.ZERO);
        applResult = Cobol.binary(v16, 9, true, false, CS);
        // CLOSE CARD-FILE
        pack_cardfileStatus();
        String st17 = CARD_FILE.close();
        Cobol.move(st17, cardfileStatus, CS);
        unpack_cardfileStatus();
        // IF CARDFILE-STATUS = '00'
        if (Cobol.compare(pack_cardfileStatus(), "00", CS) == 0) {
            // MOVE 0 TO APPL-RESULT
            applResult = 0L;
        } else {
            // MOVE 12 TO APPL-RESULT
            applResult = 12L;
        }
        // IF APPL-AOK
        if (isApplAok()) {
            // CONTINUE
        } else {
            // DISPLAY 'ERROR CLOSING CARD FILE'
            Sysout.display("ERROR CLOSING CARD FILE");
            // MOVE CARDFILE-STATUS TO IO-STATUS
            pack_ioStatus();
            pack_cardfileStatus();
            Cobol.move(cardfileStatus, ioStatus, CS);
            unpack_ioStatus();
            // PERFORM Z-DISPLAY-IO-STATUS
            zDisplayIoStatus(ioStat1, ioStat2);
            // PERFORM Z-ABEND-PROGRAM
            zAbendProgram();
        }
        // EXIT
    }

    /** 9400-ACCTFILE-CLOSE. */
    private void p9400AcctfileClose() {
        // ADD 8 TO ZERO GIVING APPL-RESULT
        BigDecimal v18 = D8.add(BigDecimal.ZERO);
        applResult = Cobol.binary(v18, 9, true, false, CS);
        // CLOSE ACCOUNT-FILE
        String st19 = ACCOUNT_FILE.close();
        Cobol.move(st19, acctfileStatus, CS);
        // IF ACCTFILE-STATUS = '00'
        if (Cobol.compare(acctfileStatus, "00", CS) == 0) {
            // MOVE 0 TO APPL-RESULT
            applResult = 0L;
        } else {
            // MOVE 12 TO APPL-RESULT
            applResult = 12L;
        }
        // IF APPL-AOK
        if (isApplAok()) {
            // CONTINUE
        } else {
            // DISPLAY 'ERROR CLOSING ACCOUNT FILE'
            Sysout.display("ERROR CLOSING ACCOUNT FILE");
            // MOVE ACCTFILE-STATUS TO IO-STATUS
            pack_ioStatus();
            Cobol.move(acctfileStatus, ioStatus, CS);
            unpack_ioStatus();
            // PERFORM Z-DISPLAY-IO-STATUS
            zDisplayIoStatus(ioStat1, ioStat2);
            // PERFORM Z-ABEND-PROGRAM
            zAbendProgram();
        }
        // EXIT
    }

    /** 9500-TRANFILE-CLOSE. */
    private void p9500TranfileClose() {
        // ADD 8 TO ZERO GIVING APPL-RESULT
        BigDecimal v20 = D8.add(BigDecimal.ZERO);
        applResult = Cobol.binary(v20, 9, true, false, CS);
        // CLOSE TRANSACT-FILE
        pack_tranfileStatus();
        String st21 = TRANSACT_FILE.close();
        Cobol.move(st21, tranfileStatus, CS);
        unpack_tranfileStatus();
        // IF TRANFILE-STATUS = '00'
        if (Cobol.compare(pack_tranfileStatus(), "00", CS) == 0) {
            // MOVE 0 TO APPL-RESULT
            applResult = 0L;
        } else {
            // MOVE 12 TO APPL-RESULT
            applResult = 12L;
        }
        // IF APPL-AOK
        if (isApplAok()) {
            // CONTINUE
        } else {
            // DISPLAY 'ERROR CLOSING TRANSACTION FILE'
            Sysout.display("ERROR CLOSING TRANSACTION FILE");
            // MOVE TRANFILE-STATUS TO IO-STATUS
            pack_ioStatus();
            pack_tranfileStatus();
            Cobol.move(tranfileStatus, ioStatus, CS);
            unpack_ioStatus();
            // PERFORM Z-DISPLAY-IO-STATUS
            zDisplayIoStatus(ioStat1, ioStat2);
            // PERFORM Z-ABEND-PROGRAM
            zAbendProgram();
        }
        // EXIT
    }

    /** Z-ABEND-PROGRAM. */
    private void zAbendProgram() {
        // DISPLAY 'ABENDING PROGRAM'
        Sysout.display("ABENDING PROGRAM");
        // MOVE 0 TO TIMING
        long timing = 0L;
        // MOVE 999 TO ABCODE
        long abcode = 999L;
        // CALL 'CEE3ABD' USING ABCODE, TIMING
        if (true) throw CobolAbend.user(BigDecimal.valueOf(abcode).intValue(), "CEE3ABD");
    }

    /** Z-DISPLAY-IO-STATUS. */
    private void zDisplayIoStatus(String ioStat1, String ioStat2) {
        // IF IO-STATUS NOT NUMERIC OR IO-STAT1 = '9'
        if ((!(Cobol.isNumeric(pack_ioStatus(), CS)) || ioStat1.equals("9"))) {
            // MOVE IO-STAT1 TO IO-STATUS-04(1:1)
            Cobol.move(ioStat1, ioStatus04.ref(1, Integer.valueOf(1)), CS);
            // MOVE 0 TO TWO-BYTES-BINARY
            Cobol.move(D0, twoBytesBinary, CS);
            // MOVE IO-STAT2 TO TWO-BYTES-RIGHT
            Cobol.move(ioStat2, twoBytesRight, CS);
            // MOVE TWO-BYTES-BINARY TO IO-STATUS-0403
            Cobol.move(twoBytesBinary, ioStatus0403, CS);
            // DISPLAY 'FILE STATUS IS: NNNN' IO-STATUS-04
            Sysout.display("FILE STATUS IS: NNNN", Cobol.displayText(ioStatus04, CS));
        } else {
            // MOVE '0000' TO IO-STATUS-04
            Cobol.move("0000", ioStatus04, CS);
            // MOVE IO-STATUS TO IO-STATUS-04(3:2)
            pack_ioStatus();
            Cobol.move(ioStatus, ioStatus04.ref(3, Integer.valueOf(2)), CS);
            // DISPLAY 'FILE STATUS IS: NNNN' IO-STATUS-04
            Sysout.display("FILE STATUS IS: NNNN", Cobol.displayText(ioStatus04, CS));
        }
        // EXIT
    }

    /** 88 APPL-AOK of APPL-RESULT. */
    private boolean isApplAok() { return applResult == 0L; }

    /** 88 APPL-EOF of APPL-RESULT. */
    private boolean isApplEof() { return applResult == 16L; }

}
