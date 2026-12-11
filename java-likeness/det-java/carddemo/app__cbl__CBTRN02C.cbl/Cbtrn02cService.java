// gitgalaxy-det-port: COBOL CBTRN02C (CBTRN02C.cbl), translated by rule, statement for statement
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
import com.gitgalaxy.modernized.entity.vsam.CardXrefRecord;
import com.gitgalaxy.modernized.entity.vsam.FdTranCatBalRecord;
import com.gitgalaxy.modernized.entity.vsam.TranRecord;
import com.gitgalaxy.modernized.repository.vsam.AccountRecordRepository;
import com.gitgalaxy.modernized.repository.vsam.CardXrefRecordRepository;
import com.gitgalaxy.modernized.repository.vsam.FdTranCatBalRecordRepository;
import com.gitgalaxy.modernized.repository.vsam.TranRecordRepository;
import java.math.BigDecimal;
import java.nio.charset.Charset;
import java.util.Base64;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * CBTRN02C: a deterministic port (gitgalaxy/tools/cobol_to_java/det). Storage is the program's own bytes;
 * each statement is the runtime's (cobolrt) rule for it; untranslated statements throw Hole.
 * Statements: 339, translated 339, holes 0.
 */
@Service
public class Cbtrn02cService extends DetProgram implements Cbtrn02cServicePort {

    private static final Charset CS = Cobol.recordCharset(CobolRecords.charset());
    public static final String COBOLRT_VERSION = "0.1.0";
    public static final CobolProfile PROFILE = new CobolProfile(CobolProfile.TruncMode.STD, CobolProfile.NumprocMode.NOPFD, CobolProfile.ArithMode.COMPAT, false, false, false, "IBM037", CobolProfile.ZonedataMode.PFD);
    private static final BigDecimal D1 = new BigDecimal("1");
    private static final BigDecimal D0 = new BigDecimal("0");
    private static final BigDecimal D4 = new BigDecimal("4");
    private static final BigDecimal D100 = new BigDecimal("100");
    private static final BigDecimal D101 = new BigDecimal("101");
    private static final BigDecimal D102 = new BigDecimal("102");
    private static final BigDecimal D103 = new BigDecimal("103");
    private static final BigDecimal D109 = new BigDecimal("109");

    private static final byte[] IMAGE_s_FD_TRAN_RECORD = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_FD_TRANFILE_REC = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_FD_XREFFILE_REC = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_FD_REJS_RECORD = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_FD_ACCTFILE_REC = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_FD_TRAN_CAT_BAL_RECORD = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_DALYTRAN_RECORD = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgMDAwMCAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMDAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_DALYTRAN_STATUS = Base64.getDecoder().decode(String.join("",
            "ICA="));
    private static final byte[] IMAGE_s_TRAN_RECORD = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgMDAwMCAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMDAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_TRANFILE_STATUS = Base64.getDecoder().decode(String.join("",
            "ICA="));
    private static final byte[] IMAGE_s_CARD_XREF_RECORD = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgIDAwMDAwMDAwMDAwMDAwMDAwMDAwICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_XREFFILE_STATUS = Base64.getDecoder().decode(String.join("",
            "ICA="));
    private static final byte[] IMAGE_s_DALYREJS_STATUS = Base64.getDecoder().decode(String.join("",
            "ICA="));
    private static final byte[] IMAGE_s_ACCOUNT_RECORD = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDAwMDAgMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_ACCTFILE_STATUS = Base64.getDecoder().decode(String.join("",
            "ICA="));
    private static final byte[] IMAGE_s_TRAN_CAT_BAL_RECORD = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDAwMDAgIDAwMDAwMDAwMDAwMDAwMCAgICAgICAgICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_TCATBALF_STATUS = Base64.getDecoder().decode(String.join("",
            "ICA="));
    private static final byte[] IMAGE_s_IO_STATUS = Base64.getDecoder().decode(String.join("",
            "ICA="));
    private static final byte[] IMAGE_s_TWO_BYTES_BINARY = Base64.getDecoder().decode(String.join("",
            "AAA="));
    private static final byte[] IMAGE_s_IO_STATUS_04 = Base64.getDecoder().decode(String.join("",
            "MDAwMA=="));
    private static final byte[] IMAGE_s_COBOL_TS = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_DB2_FORMAT_TS = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_REJECT_RECORD = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_WS_VALIDATION_TRAILER = Base64.getDecoder().decode(String.join("",
            "MDAwMCAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_WS_COUNTERS = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDA="));
    private static final byte[] IMAGE_s_WS_FLAGS = Base64.getDecoder().decode(String.join("",
            "Tg=="));
    private static final byte[] IMAGE_s_GG_RETURN_CODE = Base64.getDecoder().decode(String.join("",
            "AAA="));
    private final Storage s_FD_TRAN_RECORD = new Storage(IMAGE_s_FD_TRAN_RECORD.length);
    private final Storage s_FD_TRANFILE_REC = new Storage(IMAGE_s_FD_TRANFILE_REC.length);
    private final Storage s_FD_XREFFILE_REC = new Storage(IMAGE_s_FD_XREFFILE_REC.length);
    private final Storage s_FD_REJS_RECORD = new Storage(IMAGE_s_FD_REJS_RECORD.length);
    private final Storage s_FD_ACCTFILE_REC = new Storage(IMAGE_s_FD_ACCTFILE_REC.length);
    private final Storage s_FD_TRAN_CAT_BAL_RECORD = new Storage(IMAGE_s_FD_TRAN_CAT_BAL_RECORD.length);
    private final Storage s_DALYTRAN_RECORD = new Storage(IMAGE_s_DALYTRAN_RECORD.length);
    private final Storage s_DALYTRAN_STATUS = new Storage(IMAGE_s_DALYTRAN_STATUS.length);
    private final Storage s_TRAN_RECORD = new Storage(IMAGE_s_TRAN_RECORD.length);
    private final Storage s_TRANFILE_STATUS = new Storage(IMAGE_s_TRANFILE_STATUS.length);
    private final Storage s_CARD_XREF_RECORD = new Storage(IMAGE_s_CARD_XREF_RECORD.length);
    private final Storage s_XREFFILE_STATUS = new Storage(IMAGE_s_XREFFILE_STATUS.length);
    private final Storage s_DALYREJS_STATUS = new Storage(IMAGE_s_DALYREJS_STATUS.length);
    private final Storage s_ACCOUNT_RECORD = new Storage(IMAGE_s_ACCOUNT_RECORD.length);
    private final Storage s_ACCTFILE_STATUS = new Storage(IMAGE_s_ACCTFILE_STATUS.length);
    private final Storage s_TRAN_CAT_BAL_RECORD = new Storage(IMAGE_s_TRAN_CAT_BAL_RECORD.length);
    private final Storage s_TCATBALF_STATUS = new Storage(IMAGE_s_TCATBALF_STATUS.length);
    private final Storage s_IO_STATUS = new Storage(IMAGE_s_IO_STATUS.length);
    private final Storage s_TWO_BYTES_BINARY = new Storage(IMAGE_s_TWO_BYTES_BINARY.length);
    private final Storage s_IO_STATUS_04 = new Storage(IMAGE_s_IO_STATUS_04.length);
    private final Storage s_COBOL_TS = new Storage(IMAGE_s_COBOL_TS.length);
    private final Storage s_DB2_FORMAT_TS = new Storage(IMAGE_s_DB2_FORMAT_TS.length);
    private final Storage s_REJECT_RECORD = new Storage(IMAGE_s_REJECT_RECORD.length);
    private final Storage s_WS_VALIDATION_TRAILER = new Storage(IMAGE_s_WS_VALIDATION_TRAILER.length);
    private final Storage s_WS_COUNTERS = new Storage(IMAGE_s_WS_COUNTERS.length);
    private final Storage s_WS_FLAGS = new Storage(IMAGE_s_WS_FLAGS.length);
    private final Storage s_GG_RETURN_CODE = new Storage(IMAGE_s_GG_RETURN_CODE.length);

    private final Field fdTranRecord = Field.group(s_FD_TRAN_RECORD, 0, 350);
    private final Field fdTranId = Field.alphanumeric(s_FD_TRAN_RECORD, 0, 16, false);
    private final Field fdCustData = Field.alphanumeric(s_FD_TRAN_RECORD, 16, 334, false);
    private final Field fdTranfileRec = Field.group(s_FD_TRANFILE_REC, 0, 350);
    private final Field fdTransId = Field.alphanumeric(s_FD_TRANFILE_REC, 0, 16, false);
    private final Field fdAcctData = Field.alphanumeric(s_FD_TRANFILE_REC, 16, 334, false);
    private final Field fdXreffileRec = Field.group(s_FD_XREFFILE_REC, 0, 50);
    private final Field fdXrefCardNum = Field.alphanumeric(s_FD_XREFFILE_REC, 0, 16, false);
    private final Field fdXrefData = Field.alphanumeric(s_FD_XREFFILE_REC, 16, 34, false);
    private final Field fdRejsRecord = Field.group(s_FD_REJS_RECORD, 0, 430);
    private final Field fdRejectRecord = Field.alphanumeric(s_FD_REJS_RECORD, 0, 350, false);
    private final Field fdValidationTrailer = Field.alphanumeric(s_FD_REJS_RECORD, 350, 80, false);
    private final Field fdAcctfileRec = Field.group(s_FD_ACCTFILE_REC, 0, 300);
    private final Field fdAcctId = Field.zoned(s_FD_ACCTFILE_REC, 0, 11, 0, false, false, false);
    private final Field fdAcctData2 = Field.alphanumeric(s_FD_ACCTFILE_REC, 11, 289, false);
    private final Field fdTranCatBalRecord = Field.group(s_FD_TRAN_CAT_BAL_RECORD, 0, 50);
    private final Field fdTranCatKey = Field.group(s_FD_TRAN_CAT_BAL_RECORD, 0, 17);
    private final Field fdTrancatAcctId = Field.zoned(s_FD_TRAN_CAT_BAL_RECORD, 0, 11, 0, false, false, false);
    private final Field fdTrancatTypeCd = Field.alphanumeric(s_FD_TRAN_CAT_BAL_RECORD, 11, 2, false);
    private final Field fdTrancatCd = Field.zoned(s_FD_TRAN_CAT_BAL_RECORD, 13, 4, 0, false, false, false);
    private final Field fdFdTranCatData = Field.alphanumeric(s_FD_TRAN_CAT_BAL_RECORD, 17, 33, false);
    private final Field dalytranRecord = Field.group(s_DALYTRAN_RECORD, 0, 350);
    private final Field dalytranCatCd = Field.zoned(s_DALYTRAN_RECORD, 18, 4, 0, false, false, false);
    private final Field dalytranAmt = Field.zoned(s_DALYTRAN_RECORD, 132, 11, 2, true, false, false);
    private final Field dalytranMerchantId = Field.zoned(s_DALYTRAN_RECORD, 143, 9, 0, false, false, false);
    private final Field dalytranOrigTs = Field.alphanumeric(s_DALYTRAN_RECORD, 278, 26, false);
    private final Field filler36 = Field.alphanumeric(s_DALYTRAN_RECORD, 330, 20, false);
    private final Field dalytranStatus = Field.group(s_DALYTRAN_STATUS, 0, 2);
    private final Field tranRecord = Field.group(s_TRAN_RECORD, 0, 350);
    private final Field tranAmt = Field.zoned(s_TRAN_RECORD, 132, 11, 2, true, false, false);
    private final Field filler54 = Field.alphanumeric(s_TRAN_RECORD, 330, 20, false);
    private final Field tranfileStatus = Field.group(s_TRANFILE_STATUS, 0, 2);
    private final Field cardXrefRecord = Field.group(s_CARD_XREF_RECORD, 0, 50);
    private final Field xrefCardNum = Field.alphanumeric(s_CARD_XREF_RECORD, 0, 16, false);
    private final Field xrefCustId = Field.zoned(s_CARD_XREF_RECORD, 16, 9, 0, false, false, false);
    private final Field xrefAcctId = Field.zoned(s_CARD_XREF_RECORD, 25, 11, 0, false, false, false);
    private final Field filler62 = Field.alphanumeric(s_CARD_XREF_RECORD, 36, 14, false);
    private final Field xreffileStatus = Field.group(s_XREFFILE_STATUS, 0, 2);
    private final Field xreffileStat1 = Field.alphanumeric(s_XREFFILE_STATUS, 0, 1, false);
    private final Field xreffileStat2 = Field.alphanumeric(s_XREFFILE_STATUS, 1, 1, false);
    private final Field dalyrejsStatus = Field.group(s_DALYREJS_STATUS, 0, 2);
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
    private final Field filler82 = Field.alphanumeric(s_ACCOUNT_RECORD, 122, 178, false);
    private final Field acctfileStatus = Field.group(s_ACCTFILE_STATUS, 0, 2);
    private final Field acctfileStat1 = Field.alphanumeric(s_ACCTFILE_STATUS, 0, 1, false);
    private final Field acctfileStat2 = Field.alphanumeric(s_ACCTFILE_STATUS, 1, 1, false);
    private final Field tranCatBalRecord = Field.group(s_TRAN_CAT_BAL_RECORD, 0, 50);
    private final Field tranCatKey = Field.group(s_TRAN_CAT_BAL_RECORD, 0, 17);
    private final Field trancatAcctId = Field.zoned(s_TRAN_CAT_BAL_RECORD, 0, 11, 0, false, false, false);
    private final Field trancatTypeCd = Field.alphanumeric(s_TRAN_CAT_BAL_RECORD, 11, 2, false);
    private final Field trancatCd = Field.zoned(s_TRAN_CAT_BAL_RECORD, 13, 4, 0, false, false, false);
    private final Field tranCatBal = Field.zoned(s_TRAN_CAT_BAL_RECORD, 17, 11, 2, true, false, false);
    private final Field filler92 = Field.alphanumeric(s_TRAN_CAT_BAL_RECORD, 28, 22, false);
    private final Field tcatbalfStatus = Field.group(s_TCATBALF_STATUS, 0, 2);
    private final Field tcatbalfStat1 = Field.alphanumeric(s_TCATBALF_STATUS, 0, 1, false);
    private final Field tcatbalfStat2 = Field.alphanumeric(s_TCATBALF_STATUS, 1, 1, false);
    private final Field ioStatus = Field.group(s_IO_STATUS, 0, 2);
    private final Field twoBytesBinary = Field.binary(s_TWO_BYTES_BINARY, 0, 4, 0, false, false);
    private final Field twoBytesAlpha = Field.group(s_TWO_BYTES_BINARY, 0, 2);
    private final Field twoBytesLeft = Field.alphanumeric(s_TWO_BYTES_BINARY, 0, 1, false);
    private final Field twoBytesRight = Field.alphanumeric(s_TWO_BYTES_BINARY, 1, 1, false);
    private final Field ioStatus04 = Field.group(s_IO_STATUS_04, 0, 4);
    private final Field ioStatus0401 = Field.zoned(s_IO_STATUS_04, 0, 1, 0, false, false, false);
    private final Field ioStatus0403 = Field.zoned(s_IO_STATUS_04, 1, 3, 0, false, false, false);
    private final Field cobolTs = Field.group(s_COBOL_TS, 0, 21);
    private final Field db2FormatTs = Field.alphanumeric(s_DB2_FORMAT_TS, 0, 26, false);
    private final Field filler120 = Field.group(s_DB2_FORMAT_TS, 0, 26);
    private final Field db2Yyyy = Field.alphanumeric(s_DB2_FORMAT_TS, 0, 4, false);
    private final Field db2Streep1 = Field.alphanumeric(s_DB2_FORMAT_TS, 4, 1, false);
    private final Field db2Mm = Field.alphanumeric(s_DB2_FORMAT_TS, 5, 2, false);
    private final Field db2Streep2 = Field.alphanumeric(s_DB2_FORMAT_TS, 7, 1, false);
    private final Field db2Dd = Field.alphanumeric(s_DB2_FORMAT_TS, 8, 2, false);
    private final Field db2Streep3 = Field.alphanumeric(s_DB2_FORMAT_TS, 10, 1, false);
    private final Field db2Hh = Field.alphanumeric(s_DB2_FORMAT_TS, 11, 2, false);
    private final Field db2Dot1 = Field.alphanumeric(s_DB2_FORMAT_TS, 13, 1, false);
    private final Field db2Min = Field.alphanumeric(s_DB2_FORMAT_TS, 14, 2, false);
    private final Field db2Dot2 = Field.alphanumeric(s_DB2_FORMAT_TS, 16, 1, false);
    private final Field db2Ss = Field.alphanumeric(s_DB2_FORMAT_TS, 17, 2, false);
    private final Field db2Dot3 = Field.alphanumeric(s_DB2_FORMAT_TS, 19, 1, false);
    private final Field db2Mil = Field.zoned(s_DB2_FORMAT_TS, 20, 2, 0, false, false, false);
    private final Field db2Rest = Field.alphanumeric(s_DB2_FORMAT_TS, 22, 4, false);
    private final Field rejectRecord = Field.group(s_REJECT_RECORD, 0, 430);
    private final Field wsValidationTrailer = Field.group(s_WS_VALIDATION_TRAILER, 0, 80);
    private final Field wsCounters = Field.group(s_WS_COUNTERS, 0, 29);
    private final Field wsTransactionCount = Field.zoned(s_WS_COUNTERS, 0, 9, 0, false, false, false);
    private final Field wsRejectCount = Field.zoned(s_WS_COUNTERS, 9, 9, 0, false, false, false);
    private final Field wsFlags = Field.group(s_WS_FLAGS, 0, 1);
    private final Field ggReturnCode = Field.binary(s_GG_RETURN_CODE, 0, 4, 0, true, false);
    private String dalytranId;  // DALYTRAN-ID PIC X(16)
    private String dalytranTypeCd;  // DALYTRAN-TYPE-CD PIC X(02)
    private String dalytranSource;  // DALYTRAN-SOURCE PIC X(10)
    private String dalytranDesc;  // DALYTRAN-DESC PIC X(100)
    private String dalytranMerchantName;  // DALYTRAN-MERCHANT-NAME PIC X(50)
    private String dalytranMerchantCity;  // DALYTRAN-MERCHANT-CITY PIC X(50)
    private String dalytranMerchantZip;  // DALYTRAN-MERCHANT-ZIP PIC X(10)
    private String dalytranCardNum;  // DALYTRAN-CARD-NUM PIC X(16)
    private String dalytranProcTs;  // DALYTRAN-PROC-TS PIC X(26)
    private String dalytranStat1;  // DALYTRAN-STAT1 PIC X
    private String dalytranStat2;  // DALYTRAN-STAT2 PIC X
    private String tranId;  // TRAN-ID PIC X(16)
    private String tranTypeCd;  // TRAN-TYPE-CD PIC X(02)
    private BigDecimal tranCatCd;  // TRAN-CAT-CD PIC 9(04) DISPLAY
    private String tranSource;  // TRAN-SOURCE PIC X(10)
    private String tranDesc;  // TRAN-DESC PIC X(100)
    private BigDecimal tranMerchantId;  // TRAN-MERCHANT-ID PIC 9(09) DISPLAY
    private String tranMerchantName;  // TRAN-MERCHANT-NAME PIC X(50)
    private String tranMerchantCity;  // TRAN-MERCHANT-CITY PIC X(50)
    private String tranMerchantZip;  // TRAN-MERCHANT-ZIP PIC X(10)
    private String tranCardNum;  // TRAN-CARD-NUM PIC X(16)
    private String tranOrigTs;  // TRAN-ORIG-TS PIC X(26)
    private String tranProcTs;  // TRAN-PROC-TS PIC X(26)
    private String tranfileStat1;  // TRANFILE-STAT1 PIC X
    private String tranfileStat2;  // TRANFILE-STAT2 PIC X
    private String dalyrejsStat1;  // DALYREJS-STAT1 PIC X
    private String dalyrejsStat2;  // DALYREJS-STAT2 PIC X
    private String ioStat1;  // IO-STAT1 PIC X
    private String ioStat2;  // IO-STAT2 PIC X
    private long applResult;  // APPL-RESULT PIC S9(9) BINARY
    private String endOfFile;  // END-OF-FILE PIC X(01)
    private String cobYyyy;  // COB-YYYY PIC X(04)
    private String cobMm;  // COB-MM PIC X(02)
    private String cobDd;  // COB-DD PIC X(02)
    private String cobHh;  // COB-HH PIC X(02)
    private String cobMin;  // COB-MIN PIC X(02)
    private String cobSs;  // COB-SS PIC X(02)
    private String cobMil;  // COB-MIL PIC X(02)
    private String cobRest;  // COB-REST PIC X(05)
    private String rejectTranData;  // REJECT-TRAN-DATA PIC X(350)
    private String validationTrailer;  // VALIDATION-TRAILER PIC X(80)
    private BigDecimal wsValidationFailReason;  // WS-VALIDATION-FAIL-REASON PIC 9(04) DISPLAY
    private String wsValidationFailReasonDesc;  // WS-VALIDATION-FAIL-REASON-DESC PIC X(76)
    private BigDecimal wsTempBal;  // WS-TEMP-BAL PIC S9(09)V99 DISPLAY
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

    /** DALYREJS-STATUS's bytes, its typed fields written into them first. */
    private Field pack_dalyrejsStatus() {
        Cobol.putText(Field.alphanumeric(s_DALYREJS_STATUS, 0, 1, false), dalyrejsStat1, CS);
        Cobol.putText(Field.alphanumeric(s_DALYREJS_STATUS, 1, 1, false), dalyrejsStat2, CS);
        return dalyrejsStatus;
    }

    /** DALYREJS-STATUS's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_dalyrejsStatus() {
        dalyrejsStat1 = Cobol.text(Field.alphanumeric(s_DALYREJS_STATUS, 0, 1, false), CS);
        dalyrejsStat2 = Cobol.text(Field.alphanumeric(s_DALYREJS_STATUS, 1, 1, false), CS);
    }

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
        dalytranProcTs = Cobol.text(Field.alphanumeric(s_DALYTRAN_RECORD, 304, 26, false), CS);
    }

    /** WS-VALIDATION-TRAILER's bytes, its typed fields written into them first. */
    private Field pack_wsValidationTrailer() {
        Cobol.store(Field.zoned(s_WS_VALIDATION_TRAILER, 0, 4, 0, false, false, false), wsValidationFailReason, false, CS);
        Cobol.putText(Field.alphanumeric(s_WS_VALIDATION_TRAILER, 4, 76, false), wsValidationFailReasonDesc, CS);
        return wsValidationTrailer;
    }

    /** WS-VALIDATION-TRAILER's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_wsValidationTrailer() {
        wsValidationFailReasonDesc = Cobol.text(Field.alphanumeric(s_WS_VALIDATION_TRAILER, 4, 76, false), CS);
    }

    /** REJECT-RECORD's bytes, its typed fields written into them first. */
    private Field pack_rejectRecord() {
        Cobol.putText(Field.alphanumeric(s_REJECT_RECORD, 0, 350, false), rejectTranData, CS);
        Cobol.putText(Field.alphanumeric(s_REJECT_RECORD, 350, 80, false), validationTrailer, CS);
        return rejectRecord;
    }

    /** REJECT-RECORD's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_rejectRecord() {
        rejectTranData = Cobol.text(Field.alphanumeric(s_REJECT_RECORD, 0, 350, false), CS);
        validationTrailer = Cobol.text(Field.alphanumeric(s_REJECT_RECORD, 350, 80, false), CS);
    }

    /** TRAN-RECORD's bytes, its typed fields written into them first. */
    private Field pack_tranRecord() {
        Cobol.putText(Field.alphanumeric(s_TRAN_RECORD, 0, 16, false), tranId, CS);
        Cobol.putText(Field.alphanumeric(s_TRAN_RECORD, 16, 2, false), tranTypeCd, CS);
        Cobol.store(Field.zoned(s_TRAN_RECORD, 18, 4, 0, false, false, false), tranCatCd, false, CS);
        Cobol.putText(Field.alphanumeric(s_TRAN_RECORD, 22, 10, false), tranSource, CS);
        Cobol.putText(Field.alphanumeric(s_TRAN_RECORD, 32, 100, false), tranDesc, CS);
        Cobol.store(Field.zoned(s_TRAN_RECORD, 143, 9, 0, false, false, false), tranMerchantId, false, CS);
        Cobol.putText(Field.alphanumeric(s_TRAN_RECORD, 152, 50, false), tranMerchantName, CS);
        Cobol.putText(Field.alphanumeric(s_TRAN_RECORD, 202, 50, false), tranMerchantCity, CS);
        Cobol.putText(Field.alphanumeric(s_TRAN_RECORD, 252, 10, false), tranMerchantZip, CS);
        Cobol.putText(Field.alphanumeric(s_TRAN_RECORD, 262, 16, false), tranCardNum, CS);
        Cobol.putText(Field.alphanumeric(s_TRAN_RECORD, 278, 26, false), tranOrigTs, CS);
        Cobol.putText(Field.alphanumeric(s_TRAN_RECORD, 304, 26, false), tranProcTs, CS);
        return tranRecord;
    }

    /** TRAN-RECORD's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_tranRecord() {
        tranId = Cobol.text(Field.alphanumeric(s_TRAN_RECORD, 0, 16, false), CS);
        tranTypeCd = Cobol.text(Field.alphanumeric(s_TRAN_RECORD, 16, 2, false), CS);
        tranSource = Cobol.text(Field.alphanumeric(s_TRAN_RECORD, 22, 10, false), CS);
        tranDesc = Cobol.text(Field.alphanumeric(s_TRAN_RECORD, 32, 100, false), CS);
        tranMerchantName = Cobol.text(Field.alphanumeric(s_TRAN_RECORD, 152, 50, false), CS);
        tranMerchantCity = Cobol.text(Field.alphanumeric(s_TRAN_RECORD, 202, 50, false), CS);
        tranMerchantZip = Cobol.text(Field.alphanumeric(s_TRAN_RECORD, 252, 10, false), CS);
        tranCardNum = Cobol.text(Field.alphanumeric(s_TRAN_RECORD, 262, 16, false), CS);
        tranOrigTs = Cobol.text(Field.alphanumeric(s_TRAN_RECORD, 278, 26, false), CS);
        tranProcTs = Cobol.text(Field.alphanumeric(s_TRAN_RECORD, 304, 26, false), CS);
    }

    /** COBOL-TS's bytes, its typed fields written into them first. */
    private Field pack_cobolTs() {
        Cobol.putText(Field.alphanumeric(s_COBOL_TS, 0, 4, false), cobYyyy, CS);
        Cobol.putText(Field.alphanumeric(s_COBOL_TS, 4, 2, false), cobMm, CS);
        Cobol.putText(Field.alphanumeric(s_COBOL_TS, 6, 2, false), cobDd, CS);
        Cobol.putText(Field.alphanumeric(s_COBOL_TS, 8, 2, false), cobHh, CS);
        Cobol.putText(Field.alphanumeric(s_COBOL_TS, 10, 2, false), cobMin, CS);
        Cobol.putText(Field.alphanumeric(s_COBOL_TS, 12, 2, false), cobSs, CS);
        Cobol.putText(Field.alphanumeric(s_COBOL_TS, 14, 2, false), cobMil, CS);
        Cobol.putText(Field.alphanumeric(s_COBOL_TS, 16, 5, false), cobRest, CS);
        return cobolTs;
    }

    /** COBOL-TS's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_cobolTs() {
        cobYyyy = Cobol.text(Field.alphanumeric(s_COBOL_TS, 0, 4, false), CS);
        cobMm = Cobol.text(Field.alphanumeric(s_COBOL_TS, 4, 2, false), CS);
        cobDd = Cobol.text(Field.alphanumeric(s_COBOL_TS, 6, 2, false), CS);
        cobHh = Cobol.text(Field.alphanumeric(s_COBOL_TS, 8, 2, false), CS);
        cobMin = Cobol.text(Field.alphanumeric(s_COBOL_TS, 10, 2, false), CS);
        cobSs = Cobol.text(Field.alphanumeric(s_COBOL_TS, 12, 2, false), CS);
        cobMil = Cobol.text(Field.alphanumeric(s_COBOL_TS, 14, 2, false), CS);
        cobRest = Cobol.text(Field.alphanumeric(s_COBOL_TS, 16, 5, false), CS);
    }


    private static String id_TranRecord(byte[] rec) {
        Storage s = Storage.of(rec);
        return Cobol.text(Field.alphanumeric(s, 0, 16, false), CS);
    }

    private static String id_CardXrefRecord(byte[] rec) {
        Storage s = Storage.of(rec);
        return Cobol.text(Field.alphanumeric(s, 0, 16, false), CS);
    }

    private static Long id_AccountRecord(byte[] rec) {
        Storage s = Storage.of(rec);
        return Cobol.num(Field.zoned(s, 0, 11, 0, false, false, false), CS).longValue();
    }

    private static FdTranCatBalRecordKey id_FdTranCatBalRecord(byte[] rec) {
        Storage s = Storage.of(rec);
        FdTranCatBalRecordKey k = new FdTranCatBalRecordKey();
        k.setFdTrancatAcctId(Cobol.num(Field.zoned(s, 0, 11, 0, false, false, false), CS).longValue());
        k.setFdTrancatTypeCd(Cobol.text(Field.alphanumeric(s, 11, 2, false), CS));
        k.setFdTrancatCd(Cobol.num(Field.zoned(s, 13, 4, 0, false, false, false), CS).intValue());
        return k;
    }

    private DetFiles.DetFile DALYTRAN_FILE;
    private DetFiles.DetFile TRANSACT_FILE;
    private DetFiles.DetFile XREF_FILE;
    private DetFiles.DetFile DALYREJS_FILE;
    private DetFiles.DetFile ACCOUNT_FILE;
    private DetFiles.DetFile TCATBAL_FILE;

    private final TranRecordRepository tranRecordRepository;
    private final CardXrefRecordRepository cardXrefRecordRepository;
    private final AccountRecordRepository accountRecordRepository;
    private final FdTranCatBalRecordRepository fdTranCatBalRecordRepository;
    private final DatasetResolver datasets;
    private final CobolFiles files;
    private final MainframeClock clock;

    public Cbtrn02cService(TranRecordRepository tranRecordRepository, CardXrefRecordRepository cardXrefRecordRepository, AccountRecordRepository accountRecordRepository, FdTranCatBalRecordRepository fdTranCatBalRecordRepository, DatasetResolver datasets, CobolFiles files, MainframeClock clock) {
        this.tranRecordRepository = tranRecordRepository;
        this.cardXrefRecordRepository = cardXrefRecordRepository;
        this.accountRecordRepository = accountRecordRepository;
        this.fdTranCatBalRecordRepository = fdTranCatBalRecordRepository;
        this.datasets = datasets;
        this.files = files;
        this.clock = clock;
    }

    /** WORKING-STORAGE (and every storage) as its VALUE clauses set it: each entry point starts from here. */
    private void initialState() {
        System.arraycopy(IMAGE_s_FD_TRAN_RECORD, 0, s_FD_TRAN_RECORD.bytes, 0, IMAGE_s_FD_TRAN_RECORD.length);
        System.arraycopy(IMAGE_s_FD_TRANFILE_REC, 0, s_FD_TRANFILE_REC.bytes, 0, IMAGE_s_FD_TRANFILE_REC.length);
        System.arraycopy(IMAGE_s_FD_XREFFILE_REC, 0, s_FD_XREFFILE_REC.bytes, 0, IMAGE_s_FD_XREFFILE_REC.length);
        System.arraycopy(IMAGE_s_FD_REJS_RECORD, 0, s_FD_REJS_RECORD.bytes, 0, IMAGE_s_FD_REJS_RECORD.length);
        System.arraycopy(IMAGE_s_FD_ACCTFILE_REC, 0, s_FD_ACCTFILE_REC.bytes, 0, IMAGE_s_FD_ACCTFILE_REC.length);
        System.arraycopy(IMAGE_s_FD_TRAN_CAT_BAL_RECORD, 0, s_FD_TRAN_CAT_BAL_RECORD.bytes, 0, IMAGE_s_FD_TRAN_CAT_BAL_RECORD.length);
        System.arraycopy(IMAGE_s_DALYTRAN_RECORD, 0, s_DALYTRAN_RECORD.bytes, 0, IMAGE_s_DALYTRAN_RECORD.length);
        System.arraycopy(IMAGE_s_DALYTRAN_STATUS, 0, s_DALYTRAN_STATUS.bytes, 0, IMAGE_s_DALYTRAN_STATUS.length);
        System.arraycopy(IMAGE_s_TRAN_RECORD, 0, s_TRAN_RECORD.bytes, 0, IMAGE_s_TRAN_RECORD.length);
        System.arraycopy(IMAGE_s_TRANFILE_STATUS, 0, s_TRANFILE_STATUS.bytes, 0, IMAGE_s_TRANFILE_STATUS.length);
        System.arraycopy(IMAGE_s_CARD_XREF_RECORD, 0, s_CARD_XREF_RECORD.bytes, 0, IMAGE_s_CARD_XREF_RECORD.length);
        System.arraycopy(IMAGE_s_XREFFILE_STATUS, 0, s_XREFFILE_STATUS.bytes, 0, IMAGE_s_XREFFILE_STATUS.length);
        System.arraycopy(IMAGE_s_DALYREJS_STATUS, 0, s_DALYREJS_STATUS.bytes, 0, IMAGE_s_DALYREJS_STATUS.length);
        System.arraycopy(IMAGE_s_ACCOUNT_RECORD, 0, s_ACCOUNT_RECORD.bytes, 0, IMAGE_s_ACCOUNT_RECORD.length);
        System.arraycopy(IMAGE_s_ACCTFILE_STATUS, 0, s_ACCTFILE_STATUS.bytes, 0, IMAGE_s_ACCTFILE_STATUS.length);
        System.arraycopy(IMAGE_s_TRAN_CAT_BAL_RECORD, 0, s_TRAN_CAT_BAL_RECORD.bytes, 0, IMAGE_s_TRAN_CAT_BAL_RECORD.length);
        System.arraycopy(IMAGE_s_TCATBALF_STATUS, 0, s_TCATBALF_STATUS.bytes, 0, IMAGE_s_TCATBALF_STATUS.length);
        System.arraycopy(IMAGE_s_IO_STATUS, 0, s_IO_STATUS.bytes, 0, IMAGE_s_IO_STATUS.length);
        System.arraycopy(IMAGE_s_TWO_BYTES_BINARY, 0, s_TWO_BYTES_BINARY.bytes, 0, IMAGE_s_TWO_BYTES_BINARY.length);
        System.arraycopy(IMAGE_s_IO_STATUS_04, 0, s_IO_STATUS_04.bytes, 0, IMAGE_s_IO_STATUS_04.length);
        System.arraycopy(IMAGE_s_COBOL_TS, 0, s_COBOL_TS.bytes, 0, IMAGE_s_COBOL_TS.length);
        System.arraycopy(IMAGE_s_DB2_FORMAT_TS, 0, s_DB2_FORMAT_TS.bytes, 0, IMAGE_s_DB2_FORMAT_TS.length);
        System.arraycopy(IMAGE_s_REJECT_RECORD, 0, s_REJECT_RECORD.bytes, 0, IMAGE_s_REJECT_RECORD.length);
        System.arraycopy(IMAGE_s_WS_VALIDATION_TRAILER, 0, s_WS_VALIDATION_TRAILER.bytes, 0, IMAGE_s_WS_VALIDATION_TRAILER.length);
        System.arraycopy(IMAGE_s_WS_COUNTERS, 0, s_WS_COUNTERS.bytes, 0, IMAGE_s_WS_COUNTERS.length);
        System.arraycopy(IMAGE_s_WS_FLAGS, 0, s_WS_FLAGS.bytes, 0, IMAGE_s_WS_FLAGS.length);
        System.arraycopy(IMAGE_s_GG_RETURN_CODE, 0, s_GG_RETURN_CODE.bytes, 0, IMAGE_s_GG_RETURN_CODE.length);
        dalytranId = "                ";
        dalytranTypeCd = "  ";
        dalytranSource = "          ";
        dalytranDesc = "                                                                                                    ";
        dalytranMerchantName = "                                                  ";
        dalytranMerchantCity = "                                                  ";
        dalytranMerchantZip = "          ";
        dalytranCardNum = "                ";
        dalytranProcTs = "                          ";
        dalytranStat1 = " ";
        dalytranStat2 = " ";
        tranId = "                ";
        tranTypeCd = "  ";
        tranCatCd = new BigDecimal("0");
        tranSource = "          ";
        tranDesc = "                                                                                                    ";
        tranMerchantId = new BigDecimal("0");
        tranMerchantName = "                                                  ";
        tranMerchantCity = "                                                  ";
        tranMerchantZip = "          ";
        tranCardNum = "                ";
        tranOrigTs = "                          ";
        tranProcTs = "                          ";
        tranfileStat1 = " ";
        tranfileStat2 = " ";
        dalyrejsStat1 = " ";
        dalyrejsStat2 = " ";
        ioStat1 = " ";
        ioStat2 = " ";
        applResult = 0L;
        endOfFile = "N";
        cobYyyy = "    ";
        cobMm = "  ";
        cobDd = "  ";
        cobHh = "  ";
        cobMin = "  ";
        cobSs = "  ";
        cobMil = "  ";
        cobRest = "     ";
        rejectTranData = "                                                                                                                                                                                                                                                                                                                                                              ";
        validationTrailer = "                                                                                ";
        wsValidationFailReason = new BigDecimal("0");
        wsValidationFailReasonDesc = "                                                                            ";
        wsTempBal = new BigDecimal("0");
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
            TRANSACT_FILE = new DetFiles.Indexed<TranRecord>(files, "TRANFILE", s_FD_TRANFILE_REC, 0, 350, 0, 16, tranRecordRepository::findAll, e -> e.toRecord(CS), b -> TranRecord.fromRecord(b, CS), tranRecordRepository::save, CS).withFindById(rec -> tranRecordRepository.findById(id_TranRecord(rec)));
            XREF_FILE = new DetFiles.Indexed<CardXrefRecord>(files, "XREFFILE", s_FD_XREFFILE_REC, 0, 50, 0, 16, cardXrefRecordRepository::findAll, e -> e.toRecord(CS), b -> CardXrefRecord.fromRecord(b, CS), cardXrefRecordRepository::save, CS).withFindById(rec -> cardXrefRecordRepository.findById(id_CardXrefRecord(rec)));
            DALYREJS_FILE = new DetFiles.Sequential(files, "DALYREJS", () -> datasets.path(dd(dds, "DALYREJS")), s_FD_REJS_RECORD, 0, 430);
            ACCOUNT_FILE = new DetFiles.Indexed<AccountRecord>(files, "ACCTFILE", s_FD_ACCTFILE_REC, 0, 300, 0, 11, accountRecordRepository::findAll, e -> e.toRecord(CS), b -> AccountRecord.fromRecord(b, CS), accountRecordRepository::save, CS).withFindById(rec -> accountRecordRepository.findById(id_AccountRecord(rec)));
            TCATBAL_FILE = new DetFiles.Indexed<FdTranCatBalRecord>(files, "TCATBALF", s_FD_TRAN_CAT_BAL_RECORD, 0, 50, 0, 17, fdTranCatBalRecordRepository::findAll, e -> e.toRecord(CS), b -> FdTranCatBalRecord.fromRecord(b, CS), fdTranCatBalRecordRepository::save, CS).withFindById(rec -> fdTranCatBalRecordRepository.findById(id_FdTranCatBalRecord(rec)));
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
        main();
        p0000DalytranOpen();
        p0100TranfileOpen();
        p0200XreffileOpen();
        p0300DalyrejsOpen();
        p0400AcctfileOpen();
        p0500TcatbalfOpen();
        p1000DalytranGetNext();
        p1500ValidateTran();
        p1500ALookupXref(dalytranCardNum);
        p1500BLookupAcct();
        p2000PostTransaction();
        p2500WriteRejectRec();
        p2700UpdateTcatbal();
        p2700ACreateTcatbalRec();
        p2700BUpdateTcatbalRec();
        p2800UpdateAccountRec();
        p2900WriteTransactionFile();
        p9000DalytranClose();
        p9100TranfileClose();
        p9200XreffileClose();
        p9300DalyrejsClose();
        p9400AcctfileClose();
        p9500TcatbalfClose();
        zGetDb2FormatTimestamp();
        p9999AbendProgram();
        p9910DisplayIoStatus(ioStat1, ioStat2);
    }

    /** (MAIN). */
    private void main() {
        // DISPLAY 'START OF EXECUTION OF PROGRAM CBTRN02C'
        Sysout.display("START OF EXECUTION OF PROGRAM CBTRN02C");
        // PERFORM 0000-DALYTRAN-OPEN
        p0000DalytranOpen();
        // PERFORM 0100-TRANFILE-OPEN
        p0100TranfileOpen();
        // PERFORM 0200-XREFFILE-OPEN
        p0200XreffileOpen();
        // PERFORM 0300-DALYREJS-OPEN
        p0300DalyrejsOpen();
        // PERFORM 0400-ACCTFILE-OPEN
        p0400AcctfileOpen();
        // PERFORM 0500-TCATBALF-OPEN
        p0500TcatbalfOpen();
        // PERFORM UNTIL END-OF-FILE = 'Y'
        while (!(endOfFile.equals("Y"))) {
            // IF END-OF-FILE = 'N'
            if (endOfFile.equals("N")) {
                // PERFORM 1000-DALYTRAN-GET-NEXT
                p1000DalytranGetNext();
                // IF END-OF-FILE = 'N'
                if (endOfFile.equals("N")) {
                    // ADD 1 TO WS-TRANSACTION-COUNT
                    BigDecimal t1 = D1;
                    Cobol.store(wsTransactionCount, Cobol.receiverNum(wsTransactionCount, CS).add(t1), false, CS);
                    // MOVE 0 TO WS-VALIDATION-FAIL-REASON
                    wsValidationFailReason = Cobol.zoned(D0, 4, 0, false, false, CS);
                    // MOVE SPACES TO WS-VALIDATION-FAIL-REASON-DESC
                    wsValidationFailReasonDesc = "                                                                            ";
                    // PERFORM 1500-VALIDATE-TRAN
                    p1500ValidateTran();
                    // IF WS-VALIDATION-FAIL-REASON = 0
                    if (wsValidationFailReason.compareTo(D0) == 0) {
                        // PERFORM 2000-POST-TRANSACTION
                        p2000PostTransaction();
                    } else {
                        // ADD 1 TO WS-REJECT-COUNT
                        BigDecimal t3 = D1;
                        Cobol.store(wsRejectCount, Cobol.receiverNum(wsRejectCount, CS).add(t3), false, CS);
                        // PERFORM 2500-WRITE-REJECT-REC
                        p2500WriteRejectRec();
                    }
                }
            }
        }
        // PERFORM 9000-DALYTRAN-CLOSE
        p9000DalytranClose();
        // PERFORM 9100-TRANFILE-CLOSE
        p9100TranfileClose();
        // PERFORM 9200-XREFFILE-CLOSE
        p9200XreffileClose();
        // PERFORM 9300-DALYREJS-CLOSE
        p9300DalyrejsClose();
        // PERFORM 9400-ACCTFILE-CLOSE
        p9400AcctfileClose();
        // PERFORM 9500-TCATBALF-CLOSE
        p9500TcatbalfClose();
        // DISPLAY 'TRANSACTIONS PROCESSED :' WS-TRANSACTION-COUNT
        Sysout.display("TRANSACTIONS PROCESSED :", Cobol.displayText(wsTransactionCount, CS));
        // DISPLAY 'TRANSACTIONS REJECTED :' WS-REJECT-COUNT
        Sysout.display("TRANSACTIONS REJECTED  :", Cobol.displayText(wsRejectCount, CS));
        // IF WS-REJECT-COUNT > 0
        if (Cobol.cmpNum(wsRejectCount, CS).compareTo(D0) > 0) {
            // MOVE 4 TO RETURN-CODE
            Cobol.move(D4, ggReturnCode, CS);
        }
        // DISPLAY 'END OF EXECUTION OF PROGRAM CBTRN02C'
        Sysout.display("END OF EXECUTION OF PROGRAM CBTRN02C");
        // GOBACK
        if (true) throw new Goback();
    }

    /** 0000-DALYTRAN-OPEN. */
    private void p0000DalytranOpen() {
        // MOVE 8 TO APPL-RESULT
        applResult = 8L;
        // OPEN INPUT DALYTRAN-FILE
        pack_dalytranStatus();
        String st5 = DALYTRAN_FILE.open("INPUT");
        Cobol.move(st5, dalytranStatus, CS);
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
            // DISPLAY 'ERROR OPENING DALYTRAN'
            Sysout.display("ERROR OPENING DALYTRAN");
            // MOVE DALYTRAN-STATUS TO IO-STATUS
            pack_ioStatus();
            pack_dalytranStatus();
            Cobol.move(dalytranStatus, ioStatus, CS);
            unpack_ioStatus();
            // PERFORM 9910-DISPLAY-IO-STATUS
            p9910DisplayIoStatus(ioStat1, ioStat2);
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // EXIT
    }

    /** 0100-TRANFILE-OPEN. */
    private void p0100TranfileOpen() {
        // MOVE 8 TO APPL-RESULT
        applResult = 8L;
        // OPEN OUTPUT TRANSACT-FILE
        pack_tranfileStatus();
        String st6 = TRANSACT_FILE.open("OUTPUT");
        Cobol.move(st6, tranfileStatus, CS);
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
            // PERFORM 9910-DISPLAY-IO-STATUS
            p9910DisplayIoStatus(ioStat1, ioStat2);
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // EXIT
    }

    /** 0200-XREFFILE-OPEN. */
    private void p0200XreffileOpen() {
        // MOVE 8 TO APPL-RESULT
        applResult = 8L;
        // OPEN INPUT XREF-FILE
        String st7 = XREF_FILE.open("INPUT");
        Cobol.move(st7, xreffileStatus, CS);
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
            // PERFORM 9910-DISPLAY-IO-STATUS
            p9910DisplayIoStatus(ioStat1, ioStat2);
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // EXIT
    }

    /** 0300-DALYREJS-OPEN. */
    private void p0300DalyrejsOpen() {
        // MOVE 8 TO APPL-RESULT
        applResult = 8L;
        // OPEN OUTPUT DALYREJS-FILE
        pack_dalyrejsStatus();
        String st8 = DALYREJS_FILE.open("OUTPUT");
        Cobol.move(st8, dalyrejsStatus, CS);
        unpack_dalyrejsStatus();
        // IF DALYREJS-STATUS = '00'
        if (Cobol.compare(pack_dalyrejsStatus(), "00", CS) == 0) {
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
            // DISPLAY 'ERROR OPENING DALY REJECTS FILE'
            Sysout.display("ERROR OPENING DALY REJECTS FILE");
            // MOVE DALYREJS-STATUS TO IO-STATUS
            pack_ioStatus();
            pack_dalyrejsStatus();
            Cobol.move(dalyrejsStatus, ioStatus, CS);
            unpack_ioStatus();
            // PERFORM 9910-DISPLAY-IO-STATUS
            p9910DisplayIoStatus(ioStat1, ioStat2);
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // EXIT
    }

    /** 0400-ACCTFILE-OPEN. */
    private void p0400AcctfileOpen() {
        // MOVE 8 TO APPL-RESULT
        applResult = 8L;
        // OPEN I-O ACCOUNT-FILE
        String st9 = ACCOUNT_FILE.open("I-O");
        Cobol.move(st9, acctfileStatus, CS);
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
            // DISPLAY 'ERROR OPENING ACCOUNT MASTER FILE'
            Sysout.display("ERROR OPENING ACCOUNT MASTER FILE");
            // MOVE ACCTFILE-STATUS TO IO-STATUS
            pack_ioStatus();
            Cobol.move(acctfileStatus, ioStatus, CS);
            unpack_ioStatus();
            // PERFORM 9910-DISPLAY-IO-STATUS
            p9910DisplayIoStatus(ioStat1, ioStat2);
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // EXIT
    }

    /** 0500-TCATBALF-OPEN. */
    private void p0500TcatbalfOpen() {
        // MOVE 8 TO APPL-RESULT
        applResult = 8L;
        // OPEN I-O TCATBAL-FILE
        String st10 = TCATBAL_FILE.open("I-O");
        Cobol.move(st10, tcatbalfStatus, CS);
        // IF TCATBALF-STATUS = '00'
        if (Cobol.compare(tcatbalfStatus, "00", CS) == 0) {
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
            // DISPLAY 'ERROR OPENING TRANSACTION BALANCE FILE'
            Sysout.display("ERROR OPENING TRANSACTION BALANCE FILE");
            // MOVE TCATBALF-STATUS TO IO-STATUS
            pack_ioStatus();
            Cobol.move(tcatbalfStatus, ioStatus, CS);
            unpack_ioStatus();
            // PERFORM 9910-DISPLAY-IO-STATUS
            p9910DisplayIoStatus(ioStat1, ioStat2);
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // EXIT
    }

    /** 1000-DALYTRAN-GET-NEXT. */
    private void p1000DalytranGetNext() {
        // READ DALYTRAN-FILE INTO DALYTRAN-RECORD
        pack_dalytranStatus();
        pack_dalytranRecord();
        String st11 = DALYTRAN_FILE.readNext();
        Cobol.move(st11, dalytranStatus, CS);
        if (st11.startsWith("0")) {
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
                // MOVE 'Y' TO END-OF-FILE
                endOfFile = "Y";
            } else {
                // DISPLAY 'ERROR READING DALYTRAN FILE'
                Sysout.display("ERROR READING DALYTRAN FILE");
                // MOVE DALYTRAN-STATUS TO IO-STATUS
                pack_ioStatus();
                pack_dalytranStatus();
                Cobol.move(dalytranStatus, ioStatus, CS);
                unpack_ioStatus();
                // PERFORM 9910-DISPLAY-IO-STATUS
                p9910DisplayIoStatus(ioStat1, ioStat2);
                // PERFORM 9999-ABEND-PROGRAM
                p9999AbendProgram();
            }
        }
        // EXIT
    }

    /** 1500-VALIDATE-TRAN. */
    private void p1500ValidateTran() {
        // PERFORM 1500-A-LOOKUP-XREF
        p1500ALookupXref(dalytranCardNum);
        // IF WS-VALIDATION-FAIL-REASON = 0
        if (wsValidationFailReason.compareTo(D0) == 0) {
            // PERFORM 1500-B-LOOKUP-ACCT
            p1500BLookupAcct();
        } else {
            // CONTINUE
        }
        // EXIT
    }

    /** 1500-A-LOOKUP-XREF. */
    private void p1500ALookupXref(String dalytranCardNum) {
        // MOVE DALYTRAN-CARD-NUM TO FD-XREF-CARD-NUM
        Cobol.move(dalytranCardNum, fdXrefCardNum, CS);
        // READ XREF-FILE INTO CARD-XREF-RECORD
        String st12 = XREF_FILE.readKey(0, 16);
        Cobol.move(st12, xreffileStatus, CS);
        if (st12.startsWith("0")) {
            Cobol.move(fdXreffileRec, cardXrefRecord, CS);
        }
        if (st12.equals("21") || st12.equals("22") || st12.equals("23") || st12.equals("24")) {
            // MOVE 100 TO WS-VALIDATION-FAIL-REASON
            wsValidationFailReason = Cobol.zoned(D100, 4, 0, false, false, CS);
            // MOVE 'INVALID CARD NUMBER FOUND' TO WS-VALIDATION-FAIL-REASON-DESC
            wsValidationFailReasonDesc = "INVALID CARD NUMBER FOUND                                                   ";
        }
        if (st12.startsWith("0")) {
            // CONTINUE
        }
        // EXIT
    }

    /** 1500-B-LOOKUP-ACCT. */
    private void p1500BLookupAcct() {
        // MOVE XREF-ACCT-ID TO FD-ACCT-ID
        Cobol.move(xrefAcctId, fdAcctId, CS);
        // READ ACCOUNT-FILE INTO ACCOUNT-RECORD
        String st13 = ACCOUNT_FILE.readKey(0, 11);
        Cobol.move(st13, acctfileStatus, CS);
        if (st13.startsWith("0")) {
            Cobol.move(fdAcctfileRec, accountRecord, CS);
        }
        if (st13.equals("21") || st13.equals("22") || st13.equals("23") || st13.equals("24")) {
            // MOVE 101 TO WS-VALIDATION-FAIL-REASON
            wsValidationFailReason = Cobol.zoned(D101, 4, 0, false, false, CS);
            // MOVE 'ACCOUNT RECORD NOT FOUND' TO WS-VALIDATION-FAIL-REASON-DESC
            wsValidationFailReasonDesc = "ACCOUNT RECORD NOT FOUND                                                    ";
        }
        if (st13.startsWith("0")) {
            // COMPUTE WS-TEMP-BAL = ACCT-CURR-CYC-CREDIT - ACCT-CURR-CYC-DEBIT + DALYTRAN-AMT
            BigDecimal v14 = Cobol.align(Cobol.num(acctCurrCycCredit, CS).subtract(Cobol.num(acctCurrCycDebit, CS)), 2).add(Cobol.num(dalytranAmt, CS));
            wsTempBal = Cobol.zoned(v14, 11, 2, true, false, CS);
            // IF ACCT-CREDIT-LIMIT >= WS-TEMP-BAL
            if (wsTempBal.compareTo(Cobol.num(acctCreditLimit, CS)) <= 0) {
                // CONTINUE
            } else {
                // MOVE 102 TO WS-VALIDATION-FAIL-REASON
                wsValidationFailReason = Cobol.zoned(D102, 4, 0, false, false, CS);
                // MOVE 'OVERLIMIT TRANSACTION' TO WS-VALIDATION-FAIL-REASON-DESC
                wsValidationFailReasonDesc = "OVERLIMIT TRANSACTION                                                       ";
            }
            // IF ACCT-EXPIRAION-DATE >= DALYTRAN-ORIG-TS (1:10)
            if (Cobol.compare(acctExpiraionDate, dalytranOrigTs.ref(1, Integer.valueOf(10)), CS) >= 0) {
                // CONTINUE
            } else {
                // MOVE 103 TO WS-VALIDATION-FAIL-REASON
                wsValidationFailReason = Cobol.zoned(D103, 4, 0, false, false, CS);
                // MOVE 'TRANSACTION RECEIVED AFTER ACCT EXPIRATION' TO WS-VALIDATION-FAIL-REASON-DESC
                wsValidationFailReasonDesc = "TRANSACTION RECEIVED AFTER ACCT EXPIRATION                                  ";
            }
        }
        // EXIT
    }

    /** 2000-POST-TRANSACTION. */
    private void p2000PostTransaction() {
        // MOVE DALYTRAN-ID TO TRAN-ID
        tranId = dalytranId;
        // MOVE DALYTRAN-TYPE-CD TO TRAN-TYPE-CD
        tranTypeCd = dalytranTypeCd;
        // MOVE DALYTRAN-CAT-CD TO TRAN-CAT-CD
        tranCatCd = Cobol.zoned(Cobol.num(dalytranCatCd, CS), 4, 0, false, false, CS);
        // MOVE DALYTRAN-SOURCE TO TRAN-SOURCE
        tranSource = dalytranSource;
        // MOVE DALYTRAN-DESC TO TRAN-DESC
        tranDesc = dalytranDesc;
        // MOVE DALYTRAN-AMT TO TRAN-AMT
        Cobol.move(dalytranAmt, tranAmt, CS);
        // MOVE DALYTRAN-MERCHANT-ID TO TRAN-MERCHANT-ID
        tranMerchantId = Cobol.zoned(Cobol.num(dalytranMerchantId, CS), 9, 0, false, false, CS);
        // MOVE DALYTRAN-MERCHANT-NAME TO TRAN-MERCHANT-NAME
        tranMerchantName = dalytranMerchantName;
        // MOVE DALYTRAN-MERCHANT-CITY TO TRAN-MERCHANT-CITY
        tranMerchantCity = dalytranMerchantCity;
        // MOVE DALYTRAN-MERCHANT-ZIP TO TRAN-MERCHANT-ZIP
        tranMerchantZip = dalytranMerchantZip;
        // MOVE DALYTRAN-CARD-NUM TO TRAN-CARD-NUM
        tranCardNum = dalytranCardNum;
        // MOVE DALYTRAN-ORIG-TS TO TRAN-ORIG-TS
        tranOrigTs = Cobol.moveText(dalytranOrigTs, 26, CS);
        // PERFORM Z-GET-DB2-FORMAT-TIMESTAMP
        zGetDb2FormatTimestamp();
        // MOVE DB2-FORMAT-TS TO TRAN-PROC-TS
        tranProcTs = Cobol.moveText(db2FormatTs, 26, CS);
        // PERFORM 2700-UPDATE-TCATBAL
        p2700UpdateTcatbal();
        // PERFORM 2800-UPDATE-ACCOUNT-REC
        p2800UpdateAccountRec();
        // PERFORM 2900-WRITE-TRANSACTION-FILE
        p2900WriteTransactionFile();
        // EXIT
    }

    /** 2500-WRITE-REJECT-REC. */
    private void p2500WriteRejectRec() {
        // MOVE DALYTRAN-RECORD TO REJECT-TRAN-DATA
        pack_dalytranRecord();
        rejectTranData = Cobol.moveText(dalytranRecord, 350, CS);
        // MOVE WS-VALIDATION-TRAILER TO VALIDATION-TRAILER
        pack_wsValidationTrailer();
        validationTrailer = Cobol.moveText(wsValidationTrailer, 80, CS);
        // MOVE 8 TO APPL-RESULT
        applResult = 8L;
        // WRITE FD-REJS-RECORD FROM REJECT-RECORD
        pack_rejectRecord();
        pack_dalyrejsStatus();
        Cobol.move(rejectRecord, fdRejsRecord, CS);
        String st15 = DALYREJS_FILE.write(430);
        Cobol.move(st15, dalyrejsStatus, CS);
        unpack_dalyrejsStatus();
        // IF DALYREJS-STATUS = '00'
        if (Cobol.compare(pack_dalyrejsStatus(), "00", CS) == 0) {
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
            // DISPLAY 'ERROR WRITING TO REJECTS FILE'
            Sysout.display("ERROR WRITING TO REJECTS FILE");
            // MOVE DALYREJS-STATUS TO IO-STATUS
            pack_ioStatus();
            pack_dalyrejsStatus();
            Cobol.move(dalyrejsStatus, ioStatus, CS);
            unpack_ioStatus();
            // PERFORM 9910-DISPLAY-IO-STATUS
            p9910DisplayIoStatus(ioStat1, ioStat2);
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // EXIT
    }

    /** 2700-UPDATE-TCATBAL. */
    private void p2700UpdateTcatbal() {
        // MOVE XREF-ACCT-ID TO FD-TRANCAT-ACCT-ID
        Cobol.move(xrefAcctId, fdTrancatAcctId, CS);
        // MOVE DALYTRAN-TYPE-CD TO FD-TRANCAT-TYPE-CD
        Cobol.move(dalytranTypeCd, fdTrancatTypeCd, CS);
        // MOVE DALYTRAN-CAT-CD TO FD-TRANCAT-CD
        Cobol.move(dalytranCatCd, fdTrancatCd, CS);
        // MOVE 'N' TO WS-CREATE-TRANCAT-REC
        String wsCreateTrancatRec = "N";
        // READ TCATBAL-FILE INTO TRAN-CAT-BAL-RECORD
        String st16 = TCATBAL_FILE.readKey(0, 17);
        Cobol.move(st16, tcatbalfStatus, CS);
        if (st16.startsWith("0")) {
            Cobol.move(fdTranCatBalRecord, tranCatBalRecord, CS);
        }
        if (st16.equals("21") || st16.equals("22") || st16.equals("23") || st16.equals("24")) {
            // DISPLAY 'TCATBAL record not found for key : ' FD-TRAN-CAT-KEY '.. Creating.'
            Sysout.display("TCATBAL record not found for key : ", Cobol.displayText(fdTranCatKey, CS), ".. Creating.");
            // MOVE 'Y' TO WS-CREATE-TRANCAT-REC
            wsCreateTrancatRec = "Y";
        }
        // IF TCATBALF-STATUS = '00' OR '23'
        if ((Cobol.compare(tcatbalfStatus, "00", CS) == 0 || Cobol.compare(tcatbalfStatus, "23", CS) == 0)) {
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
            // DISPLAY 'ERROR READING TRANSACTION BALANCE FILE'
            Sysout.display("ERROR READING TRANSACTION BALANCE FILE");
            // MOVE TCATBALF-STATUS TO IO-STATUS
            pack_ioStatus();
            Cobol.move(tcatbalfStatus, ioStatus, CS);
            unpack_ioStatus();
            // PERFORM 9910-DISPLAY-IO-STATUS
            p9910DisplayIoStatus(ioStat1, ioStat2);
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // IF WS-CREATE-TRANCAT-REC = 'Y'
        if (wsCreateTrancatRec.equals("Y")) {
            // PERFORM 2700-A-CREATE-TCATBAL-REC
            p2700ACreateTcatbalRec();
        } else {
            // PERFORM 2700-B-UPDATE-TCATBAL-REC
            p2700BUpdateTcatbalRec();
        }
        // EXIT
    }

    /** 2700-A-CREATE-TCATBAL-REC. */
    private void p2700ACreateTcatbalRec() {
        // INITIALIZE TRAN-CAT-BAL-RECORD
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(tranCatBalRecord.storage(), tranCatBalRecord.offset() + 0, 11, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(tranCatBalRecord.storage(), tranCatBalRecord.offset() + 11, 2, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(tranCatBalRecord.storage(), tranCatBalRecord.offset() + 13, 4, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(tranCatBalRecord.storage(), tranCatBalRecord.offset() + 17, 11, 2, true, false, false), CS);
        // MOVE XREF-ACCT-ID TO TRANCAT-ACCT-ID
        Cobol.move(xrefAcctId, trancatAcctId, CS);
        // MOVE DALYTRAN-TYPE-CD TO TRANCAT-TYPE-CD
        Cobol.move(dalytranTypeCd, trancatTypeCd, CS);
        // MOVE DALYTRAN-CAT-CD TO TRANCAT-CD
        Cobol.move(dalytranCatCd, trancatCd, CS);
        // ADD DALYTRAN-AMT TO TRAN-CAT-BAL
        BigDecimal t17 = Cobol.num(dalytranAmt, CS);
        Cobol.store(tranCatBal, Cobol.receiverNum(tranCatBal, CS).add(t17), false, CS);
        // WRITE FD-TRAN-CAT-BAL-RECORD FROM TRAN-CAT-BAL-RECORD
        Cobol.move(tranCatBalRecord, fdTranCatBalRecord, CS);
        String st19 = TCATBAL_FILE.write(50);
        Cobol.move(st19, tcatbalfStatus, CS);
        // IF TCATBALF-STATUS = '00'
        if (Cobol.compare(tcatbalfStatus, "00", CS) == 0) {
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
            // DISPLAY 'ERROR WRITING TRANSACTION BALANCE FILE'
            Sysout.display("ERROR WRITING TRANSACTION BALANCE FILE");
            // MOVE TCATBALF-STATUS TO IO-STATUS
            pack_ioStatus();
            Cobol.move(tcatbalfStatus, ioStatus, CS);
            unpack_ioStatus();
            // PERFORM 9910-DISPLAY-IO-STATUS
            p9910DisplayIoStatus(ioStat1, ioStat2);
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
    }

    /** 2700-B-UPDATE-TCATBAL-REC. */
    private void p2700BUpdateTcatbalRec() {
        // ADD DALYTRAN-AMT TO TRAN-CAT-BAL
        BigDecimal t20 = Cobol.num(dalytranAmt, CS);
        Cobol.store(tranCatBal, Cobol.receiverNum(tranCatBal, CS).add(t20), false, CS);
        // REWRITE FD-TRAN-CAT-BAL-RECORD FROM TRAN-CAT-BAL-RECORD
        Cobol.move(tranCatBalRecord, fdTranCatBalRecord, CS);
        String st22 = TCATBAL_FILE.rewrite(50);
        Cobol.move(st22, tcatbalfStatus, CS);
        // IF TCATBALF-STATUS = '00'
        if (Cobol.compare(tcatbalfStatus, "00", CS) == 0) {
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
            // DISPLAY 'ERROR REWRITING TRANSACTION BALANCE FILE'
            Sysout.display("ERROR REWRITING TRANSACTION BALANCE FILE");
            // MOVE TCATBALF-STATUS TO IO-STATUS
            pack_ioStatus();
            Cobol.move(tcatbalfStatus, ioStatus, CS);
            unpack_ioStatus();
            // PERFORM 9910-DISPLAY-IO-STATUS
            p9910DisplayIoStatus(ioStat1, ioStat2);
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
    }

    /** 2800-UPDATE-ACCOUNT-REC. */
    private void p2800UpdateAccountRec() {
        // ADD DALYTRAN-AMT TO ACCT-CURR-BAL
        BigDecimal t23 = Cobol.num(dalytranAmt, CS);
        Cobol.store(acctCurrBal, Cobol.receiverNum(acctCurrBal, CS).add(t23), false, CS);
        // IF DALYTRAN-AMT >= 0
        if (Cobol.cmpNum(dalytranAmt, CS).compareTo(D0) >= 0) {
            // ADD DALYTRAN-AMT TO ACCT-CURR-CYC-CREDIT
            BigDecimal t25 = Cobol.num(dalytranAmt, CS);
            Cobol.store(acctCurrCycCredit, Cobol.receiverNum(acctCurrCycCredit, CS).add(t25), false, CS);
        } else {
            // ADD DALYTRAN-AMT TO ACCT-CURR-CYC-DEBIT
            BigDecimal t27 = Cobol.num(dalytranAmt, CS);
            Cobol.store(acctCurrCycDebit, Cobol.receiverNum(acctCurrCycDebit, CS).add(t27), false, CS);
        }
        // REWRITE FD-ACCTFILE-REC FROM ACCOUNT-RECORD
        Cobol.move(accountRecord, fdAcctfileRec, CS);
        String st29 = ACCOUNT_FILE.rewrite(300);
        Cobol.move(st29, acctfileStatus, CS);
        if (st29.equals("21") || st29.equals("22") || st29.equals("23") || st29.equals("24")) {
            // MOVE 109 TO WS-VALIDATION-FAIL-REASON
            wsValidationFailReason = Cobol.zoned(D109, 4, 0, false, false, CS);
            // MOVE 'ACCOUNT RECORD NOT FOUND' TO WS-VALIDATION-FAIL-REASON-DESC
            wsValidationFailReasonDesc = "ACCOUNT RECORD NOT FOUND                                                    ";
        }
        // EXIT
    }

    /** 2900-WRITE-TRANSACTION-FILE. */
    private void p2900WriteTransactionFile() {
        // MOVE 8 TO APPL-RESULT
        applResult = 8L;
        // WRITE FD-TRANFILE-REC FROM TRAN-RECORD
        pack_tranRecord();
        pack_tranfileStatus();
        Cobol.move(tranRecord, fdTranfileRec, CS);
        String st30 = TRANSACT_FILE.write(350);
        Cobol.move(st30, tranfileStatus, CS);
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
            // DISPLAY 'ERROR WRITING TO TRANSACTION FILE'
            Sysout.display("ERROR WRITING TO TRANSACTION FILE");
            // MOVE TRANFILE-STATUS TO IO-STATUS
            pack_ioStatus();
            pack_tranfileStatus();
            Cobol.move(tranfileStatus, ioStatus, CS);
            unpack_ioStatus();
            // PERFORM 9910-DISPLAY-IO-STATUS
            p9910DisplayIoStatus(ioStat1, ioStat2);
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // EXIT
    }

    /** 9000-DALYTRAN-CLOSE. */
    private void p9000DalytranClose() {
        // MOVE 8 TO APPL-RESULT
        applResult = 8L;
        // CLOSE DALYTRAN-FILE
        pack_dalytranStatus();
        String st31 = DALYTRAN_FILE.close();
        Cobol.move(st31, dalytranStatus, CS);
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
            // DISPLAY 'ERROR CLOSING DALYTRAN FILE'
            Sysout.display("ERROR CLOSING DALYTRAN FILE");
            // MOVE DALYTRAN-STATUS TO IO-STATUS
            pack_ioStatus();
            pack_dalytranStatus();
            Cobol.move(dalytranStatus, ioStatus, CS);
            unpack_ioStatus();
            // PERFORM 9910-DISPLAY-IO-STATUS
            p9910DisplayIoStatus(ioStat1, ioStat2);
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // EXIT
    }

    /** 9100-TRANFILE-CLOSE. */
    private void p9100TranfileClose() {
        // MOVE 8 TO APPL-RESULT
        applResult = 8L;
        // CLOSE TRANSACT-FILE
        pack_tranfileStatus();
        String st32 = TRANSACT_FILE.close();
        Cobol.move(st32, tranfileStatus, CS);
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
            // PERFORM 9910-DISPLAY-IO-STATUS
            p9910DisplayIoStatus(ioStat1, ioStat2);
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // EXIT
    }

    /** 9200-XREFFILE-CLOSE. */
    private void p9200XreffileClose() {
        // MOVE 8 TO APPL-RESULT
        applResult = 8L;
        // CLOSE XREF-FILE
        String st33 = XREF_FILE.close();
        Cobol.move(st33, xreffileStatus, CS);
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
            // PERFORM 9910-DISPLAY-IO-STATUS
            p9910DisplayIoStatus(ioStat1, ioStat2);
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // EXIT
    }

    /** 9300-DALYREJS-CLOSE. */
    private void p9300DalyrejsClose() {
        // MOVE 8 TO APPL-RESULT
        applResult = 8L;
        // CLOSE DALYREJS-FILE
        pack_dalyrejsStatus();
        String st34 = DALYREJS_FILE.close();
        Cobol.move(st34, dalyrejsStatus, CS);
        unpack_dalyrejsStatus();
        // IF DALYREJS-STATUS = '00'
        if (Cobol.compare(pack_dalyrejsStatus(), "00", CS) == 0) {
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
            // DISPLAY 'ERROR CLOSING DAILY REJECTS FILE'
            Sysout.display("ERROR CLOSING DAILY REJECTS FILE");
            // MOVE XREFFILE-STATUS TO IO-STATUS
            pack_ioStatus();
            Cobol.move(xreffileStatus, ioStatus, CS);
            unpack_ioStatus();
            // PERFORM 9910-DISPLAY-IO-STATUS
            p9910DisplayIoStatus(ioStat1, ioStat2);
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // EXIT
    }

    /** 9400-ACCTFILE-CLOSE. */
    private void p9400AcctfileClose() {
        // MOVE 8 TO APPL-RESULT
        applResult = 8L;
        // CLOSE ACCOUNT-FILE
        String st35 = ACCOUNT_FILE.close();
        Cobol.move(st35, acctfileStatus, CS);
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
            // PERFORM 9910-DISPLAY-IO-STATUS
            p9910DisplayIoStatus(ioStat1, ioStat2);
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // EXIT
    }

    /** 9500-TCATBALF-CLOSE. */
    private void p9500TcatbalfClose() {
        // MOVE 8 TO APPL-RESULT
        applResult = 8L;
        // CLOSE TCATBAL-FILE
        String st36 = TCATBAL_FILE.close();
        Cobol.move(st36, tcatbalfStatus, CS);
        // IF TCATBALF-STATUS = '00'
        if (Cobol.compare(tcatbalfStatus, "00", CS) == 0) {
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
            // DISPLAY 'ERROR CLOSING TRANSACTION BALANCE FILE'
            Sysout.display("ERROR CLOSING TRANSACTION BALANCE FILE");
            // MOVE TCATBALF-STATUS TO IO-STATUS
            pack_ioStatus();
            Cobol.move(tcatbalfStatus, ioStatus, CS);
            unpack_ioStatus();
            // PERFORM 9910-DISPLAY-IO-STATUS
            p9910DisplayIoStatus(ioStat1, ioStat2);
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // EXIT
    }

    /** Z-GET-DB2-FORMAT-TIMESTAMP. */
    private void zGetDb2FormatTimestamp() {
        // MOVE FUNCTION CURRENT-DATE TO COBOL-TS
        pack_cobolTs();
        Cobol.move(clock.currentDate(), cobolTs, CS);
        unpack_cobolTs();
        // MOVE COB-YYYY TO DB2-YYYY
        Cobol.move(cobYyyy, db2Yyyy, CS);
        // MOVE COB-MM TO DB2-MM
        Cobol.move(cobMm, db2Mm, CS);
        // MOVE COB-DD TO DB2-DD
        Cobol.move(cobDd, db2Dd, CS);
        // MOVE COB-HH TO DB2-HH
        Cobol.move(cobHh, db2Hh, CS);
        // MOVE COB-MIN TO DB2-MIN
        Cobol.move(cobMin, db2Min, CS);
        // MOVE COB-SS TO DB2-SS
        Cobol.move(cobSs, db2Ss, CS);
        // MOVE COB-MIL TO DB2-MIL
        Cobol.move(cobMil, db2Mil, CS);
        // MOVE '0000' TO DB2-REST
        Cobol.move("0000", db2Rest, CS);
        // MOVE '-' TO DB2-STREEP-1 DB2-STREEP-2 DB2-STREEP-3
        Cobol.move("-", db2Streep1, CS);
        Cobol.move("-", db2Streep2, CS);
        Cobol.move("-", db2Streep3, CS);
        // MOVE '.' TO DB2-DOT-1 DB2-DOT-2 DB2-DOT-3
        Cobol.move(".", db2Dot1, CS);
        Cobol.move(".", db2Dot2, CS);
        Cobol.move(".", db2Dot3, CS);
        // EXIT
    }

    /** 9999-ABEND-PROGRAM. */
    private void p9999AbendProgram() {
        // DISPLAY 'ABENDING PROGRAM'
        Sysout.display("ABENDING PROGRAM");
        // MOVE 0 TO TIMING
        long timing = 0L;
        // MOVE 999 TO ABCODE
        long abcode = 999L;
        // CALL 'CEE3ABD' USING ABCODE, TIMING
        if (true) throw CobolAbend.user(BigDecimal.valueOf(abcode).intValue(), "CEE3ABD");
    }

    /** 9910-DISPLAY-IO-STATUS. */
    private void p9910DisplayIoStatus(String ioStat1, String ioStat2) {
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
