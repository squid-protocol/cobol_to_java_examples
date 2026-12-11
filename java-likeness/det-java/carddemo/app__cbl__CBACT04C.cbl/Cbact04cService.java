// gitgalaxy-det-port: COBOL CBACT04C (CBACT04C.cbl), translated by rule, statement for statement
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
import com.gitgalaxy.modernized.entity.vsam.FdDiscgrpRec;
import com.gitgalaxy.modernized.entity.vsam.FdTranCatBalRecord;
import com.gitgalaxy.modernized.repository.vsam.AccountRecordRepository;
import com.gitgalaxy.modernized.repository.vsam.CardXrefRecordRepository;
import com.gitgalaxy.modernized.repository.vsam.FdDiscgrpRecRepository;
import com.gitgalaxy.modernized.repository.vsam.FdTranCatBalRecordRepository;
import java.math.BigDecimal;
import java.nio.charset.Charset;
import java.util.Base64;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * CBACT04C: a deterministic port (gitgalaxy/tools/cobol_to_java/det). Storage is the program's own bytes;
 * each statement is the runtime's (cobolrt) rule for it; untranslated statements throw Hole.
 * Statements: 294, translated 294, holes 0.
 */
@Service
public class Cbact04cService extends DetProgram implements Cbact04cServicePort {

    private static final Charset CS = Cobol.recordCharset(CobolRecords.charset());
    public static final String COBOLRT_VERSION = "0.1.0";
    public static final CobolProfile PROFILE = new CobolProfile(CobolProfile.TruncMode.STD, CobolProfile.NumprocMode.NOPFD, CobolProfile.ArithMode.COMPAT, false, false, false, "IBM037", CobolProfile.ZonedataMode.PFD);
    private static final BigDecimal D1 = new BigDecimal("1");
    private static final BigDecimal D0 = new BigDecimal("0");
    private final Cobol.Dc DC_1200 = new Cobol.Dc("1200");

    private static final byte[] IMAGE_s_FD_TRAN_CAT_BAL_RECORD = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_FD_XREFFILE_REC = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_FD_DISCGRP_REC = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_FD_ACCTFILE_REC = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_FD_TRANFILE_REC = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_TRAN_CAT_BAL_RECORD = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDAwMDAgIDAwMDAwMDAwMDAwMDAwMCAgICAgICAgICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_TCATBALF_STATUS = Base64.getDecoder().decode(String.join("",
            "ICA="));
    private static final byte[] IMAGE_s_CARD_XREF_RECORD = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgIDAwMDAwMDAwMDAwMDAwMDAwMDAwICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_XREFFILE_STATUS = Base64.getDecoder().decode(String.join("",
            "ICA="));
    private static final byte[] IMAGE_s_DIS_GROUP_RECORD = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgMDAwMDAwMDAwMCAgICAgICAgICAgICAgICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_DISCGRP_STATUS = Base64.getDecoder().decode(String.join("",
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
    private static final byte[] IMAGE_s_COBOL_TS = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_DB2_FORMAT_TS = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_WS_MISC_VARS = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwWQ=="));
    private static final byte[] IMAGE_s_WS_COUNTERS = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDAwMDAwMDAw"));
    private static final byte[] IMAGE_s_EXTERNAL_PARMS = Base64.getDecoder().decode(String.join("",
            "AAAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_GG_RETURN_CODE = Base64.getDecoder().decode(String.join("",
            "AAA="));
    private final Storage s_FD_TRAN_CAT_BAL_RECORD = new Storage(IMAGE_s_FD_TRAN_CAT_BAL_RECORD.length);
    private final Storage s_FD_XREFFILE_REC = new Storage(IMAGE_s_FD_XREFFILE_REC.length);
    private final Storage s_FD_DISCGRP_REC = new Storage(IMAGE_s_FD_DISCGRP_REC.length);
    private final Storage s_FD_ACCTFILE_REC = new Storage(IMAGE_s_FD_ACCTFILE_REC.length);
    private final Storage s_FD_TRANFILE_REC = new Storage(IMAGE_s_FD_TRANFILE_REC.length);
    private final Storage s_TRAN_CAT_BAL_RECORD = new Storage(IMAGE_s_TRAN_CAT_BAL_RECORD.length);
    private final Storage s_TCATBALF_STATUS = new Storage(IMAGE_s_TCATBALF_STATUS.length);
    private final Storage s_CARD_XREF_RECORD = new Storage(IMAGE_s_CARD_XREF_RECORD.length);
    private final Storage s_XREFFILE_STATUS = new Storage(IMAGE_s_XREFFILE_STATUS.length);
    private final Storage s_DIS_GROUP_RECORD = new Storage(IMAGE_s_DIS_GROUP_RECORD.length);
    private final Storage s_DISCGRP_STATUS = new Storage(IMAGE_s_DISCGRP_STATUS.length);
    private final Storage s_ACCOUNT_RECORD = new Storage(IMAGE_s_ACCOUNT_RECORD.length);
    private final Storage s_ACCTFILE_STATUS = new Storage(IMAGE_s_ACCTFILE_STATUS.length);
    private final Storage s_TRAN_RECORD = new Storage(IMAGE_s_TRAN_RECORD.length);
    private final Storage s_TRANFILE_STATUS = new Storage(IMAGE_s_TRANFILE_STATUS.length);
    private final Storage s_IO_STATUS = new Storage(IMAGE_s_IO_STATUS.length);
    private final Storage s_TWO_BYTES_BINARY = new Storage(IMAGE_s_TWO_BYTES_BINARY.length);
    private final Storage s_IO_STATUS_04 = new Storage(IMAGE_s_IO_STATUS_04.length);
    private final Storage s_COBOL_TS = new Storage(IMAGE_s_COBOL_TS.length);
    private final Storage s_DB2_FORMAT_TS = new Storage(IMAGE_s_DB2_FORMAT_TS.length);
    private final Storage s_WS_MISC_VARS = new Storage(IMAGE_s_WS_MISC_VARS.length);
    private final Storage s_WS_COUNTERS = new Storage(IMAGE_s_WS_COUNTERS.length);
    private final Storage s_EXTERNAL_PARMS = new Storage(IMAGE_s_EXTERNAL_PARMS.length);
    private final Storage s_GG_RETURN_CODE = new Storage(IMAGE_s_GG_RETURN_CODE.length);

    private final Field fdTranCatBalRecord = Field.group(s_FD_TRAN_CAT_BAL_RECORD, 0, 50);
    private final Field fdTranCatKey = Field.group(s_FD_TRAN_CAT_BAL_RECORD, 0, 17);
    private final Field fdTrancatAcctId = Field.zoned(s_FD_TRAN_CAT_BAL_RECORD, 0, 11, 0, false, false, false);
    private final Field fdTrancatTypeCd = Field.alphanumeric(s_FD_TRAN_CAT_BAL_RECORD, 11, 2, false);
    private final Field fdTrancatCd = Field.zoned(s_FD_TRAN_CAT_BAL_RECORD, 13, 4, 0, false, false, false);
    private final Field fdFdTranCatData = Field.alphanumeric(s_FD_TRAN_CAT_BAL_RECORD, 17, 33, false);
    private final Field fdXreffileRec = Field.group(s_FD_XREFFILE_REC, 0, 50);
    private final Field fdXrefCardNum = Field.alphanumeric(s_FD_XREFFILE_REC, 0, 16, false);
    private final Field fdXrefCustNum = Field.zoned(s_FD_XREFFILE_REC, 16, 9, 0, false, false, false);
    private final Field fdXrefAcctId = Field.zoned(s_FD_XREFFILE_REC, 25, 11, 0, false, false, false);
    private final Field fdXrefFiller = Field.alphanumeric(s_FD_XREFFILE_REC, 36, 14, false);
    private final Field fdDiscgrpRec = Field.group(s_FD_DISCGRP_REC, 0, 50);
    private final Field fdDiscgrpKey = Field.group(s_FD_DISCGRP_REC, 0, 16);
    private final Field fdDisAcctGroupId = Field.alphanumeric(s_FD_DISCGRP_REC, 0, 10, false);
    private final Field fdDisTranTypeCd = Field.alphanumeric(s_FD_DISCGRP_REC, 10, 2, false);
    private final Field fdDisTranCatCd = Field.zoned(s_FD_DISCGRP_REC, 12, 4, 0, false, false, false);
    private final Field fdDiscgrpData = Field.alphanumeric(s_FD_DISCGRP_REC, 16, 34, false);
    private final Field fdAcctfileRec = Field.group(s_FD_ACCTFILE_REC, 0, 300);
    private final Field fdAcctId = Field.zoned(s_FD_ACCTFILE_REC, 0, 11, 0, false, false, false);
    private final Field fdAcctData = Field.alphanumeric(s_FD_ACCTFILE_REC, 11, 289, false);
    private final Field fdTranfileRec = Field.group(s_FD_TRANFILE_REC, 0, 350);
    private final Field fdTransId = Field.alphanumeric(s_FD_TRANFILE_REC, 0, 16, false);
    private final Field fdAcctData2 = Field.alphanumeric(s_FD_TRANFILE_REC, 16, 334, false);
    private final Field tranCatBalRecord = Field.group(s_TRAN_CAT_BAL_RECORD, 0, 50);
    private final Field tranCatKey = Field.group(s_TRAN_CAT_BAL_RECORD, 0, 17);
    private final Field trancatAcctId = Field.zoned(s_TRAN_CAT_BAL_RECORD, 0, 11, 0, false, false, false);
    private final Field trancatCd = Field.zoned(s_TRAN_CAT_BAL_RECORD, 13, 4, 0, false, false, false);
    private final Field tranCatBal = Field.zoned(s_TRAN_CAT_BAL_RECORD, 17, 11, 2, true, false, false);
    private final Field filler30 = Field.alphanumeric(s_TRAN_CAT_BAL_RECORD, 28, 22, false);
    private final Field tcatbalfStatus = Field.group(s_TCATBALF_STATUS, 0, 2);
    private final Field cardXrefRecord = Field.group(s_CARD_XREF_RECORD, 0, 50);
    private final Field xrefCardNum = Field.alphanumeric(s_CARD_XREF_RECORD, 0, 16, false);
    private final Field xrefCustId = Field.zoned(s_CARD_XREF_RECORD, 16, 9, 0, false, false, false);
    private final Field xrefAcctId = Field.zoned(s_CARD_XREF_RECORD, 25, 11, 0, false, false, false);
    private final Field filler38 = Field.alphanumeric(s_CARD_XREF_RECORD, 36, 14, false);
    private final Field xreffileStatus = Field.group(s_XREFFILE_STATUS, 0, 2);
    private final Field xreffileStat1 = Field.alphanumeric(s_XREFFILE_STATUS, 0, 1, false);
    private final Field xreffileStat2 = Field.alphanumeric(s_XREFFILE_STATUS, 1, 1, false);
    private final Field disGroupRecord = Field.group(s_DIS_GROUP_RECORD, 0, 50);
    private final Field disGroupKey = Field.group(s_DIS_GROUP_RECORD, 0, 16);
    private final Field disAcctGroupId = Field.alphanumeric(s_DIS_GROUP_RECORD, 0, 10, false);
    private final Field disTranTypeCd = Field.alphanumeric(s_DIS_GROUP_RECORD, 10, 2, false);
    private final Field disTranCatCd = Field.zoned(s_DIS_GROUP_RECORD, 12, 4, 0, false, false, false);
    private final Field disIntRate = Field.zoned(s_DIS_GROUP_RECORD, 16, 6, 2, true, false, false);
    private final Field filler48 = Field.alphanumeric(s_DIS_GROUP_RECORD, 22, 28, false);
    private final Field discgrpStatus = Field.group(s_DISCGRP_STATUS, 0, 2);
    private final Field discgrpStat1 = Field.alphanumeric(s_DISCGRP_STATUS, 0, 1, false);
    private final Field discgrpStat2 = Field.alphanumeric(s_DISCGRP_STATUS, 1, 1, false);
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
    private final Field filler65 = Field.alphanumeric(s_ACCOUNT_RECORD, 122, 178, false);
    private final Field acctfileStatus = Field.group(s_ACCTFILE_STATUS, 0, 2);
    private final Field acctfileStat1 = Field.alphanumeric(s_ACCTFILE_STATUS, 0, 1, false);
    private final Field acctfileStat2 = Field.alphanumeric(s_ACCTFILE_STATUS, 1, 1, false);
    private final Field tranRecord = Field.group(s_TRAN_RECORD, 0, 350);
    private final Field tranId = Field.alphanumeric(s_TRAN_RECORD, 0, 16, false);
    private final Field tranCatCd = Field.zoned(s_TRAN_RECORD, 18, 4, 0, false, false, false);
    private final Field tranDesc = Field.alphanumeric(s_TRAN_RECORD, 32, 100, false);
    private final Field filler83 = Field.alphanumeric(s_TRAN_RECORD, 330, 20, false);
    private final Field tranfileStatus = Field.group(s_TRANFILE_STATUS, 0, 2);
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
    private final Field filler111 = Field.group(s_DB2_FORMAT_TS, 0, 26);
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
    private final Field wsMiscVars = Field.group(s_WS_MISC_VARS, 0, 34);
    private final Field wsCounters = Field.group(s_WS_COUNTERS, 0, 15);
    private final Field wsTranidSuffix = Field.zoned(s_WS_COUNTERS, 9, 6, 0, false, false, false);
    private final Field externalParms = Field.group(s_EXTERNAL_PARMS, 0, 12);
    private final Field parmLength = Field.binary(s_EXTERNAL_PARMS, 0, 4, 0, true, false);
    private final Field parmDate = Field.alphanumeric(s_EXTERNAL_PARMS, 2, 10, false);
    private final Field ggReturnCode = Field.binary(s_GG_RETURN_CODE, 0, 4, 0, true, false);
    private String trancatTypeCd;  // TRANCAT-TYPE-CD PIC X(02)
    private String tcatbalfStat1;  // TCATBALF-STAT1 PIC X
    private String tcatbalfStat2;  // TCATBALF-STAT2 PIC X
    private String tranTypeCd;  // TRAN-TYPE-CD PIC X(02)
    private String tranSource;  // TRAN-SOURCE PIC X(10)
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
    private String endOfFile;  // END-OF-FILE PIC X(01)
    private String cobYyyy;  // COB-YYYY PIC X(04)
    private String cobMm;  // COB-MM PIC X(02)
    private String cobDd;  // COB-DD PIC X(02)
    private String cobHh;  // COB-HH PIC X(02)
    private String cobMin;  // COB-MIN PIC X(02)
    private String cobSs;  // COB-SS PIC X(02)
    private String cobMil;  // COB-MIL PIC X(02)
    private String cobRest;  // COB-REST PIC X(05)
    private String wsLastAcctNum;  // WS-LAST-ACCT-NUM PIC X(11)
    private BigDecimal wsMonthlyInt;  // WS-MONTHLY-INT PIC S9(09)V99 DISPLAY
    private BigDecimal wsTotalInt;  // WS-TOTAL-INT PIC S9(09)V99 DISPLAY
    private String wsFirstTime;  // WS-FIRST-TIME PIC X(01)
    private BigDecimal wsRecordCount;  // WS-RECORD-COUNT PIC 9(09) DISPLAY
    /** TRAN-CAT-BAL-RECORD's bytes, its typed fields written into them first. */
    private Field pack_tranCatBalRecord() {
        Cobol.putText(Field.alphanumeric(s_TRAN_CAT_BAL_RECORD, 11, 2, false), trancatTypeCd, CS);
        return tranCatBalRecord;
    }

    /** TRAN-CAT-BAL-RECORD's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_tranCatBalRecord() {
        trancatTypeCd = Cobol.text(Field.alphanumeric(s_TRAN_CAT_BAL_RECORD, 11, 2, false), CS);
    }

    /** TCATBALF-STATUS's bytes, its typed fields written into them first. */
    private Field pack_tcatbalfStatus() {
        Cobol.putText(Field.alphanumeric(s_TCATBALF_STATUS, 0, 1, false), tcatbalfStat1, CS);
        Cobol.putText(Field.alphanumeric(s_TCATBALF_STATUS, 1, 1, false), tcatbalfStat2, CS);
        return tcatbalfStatus;
    }

    /** TCATBALF-STATUS's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_tcatbalfStatus() {
        tcatbalfStat1 = Cobol.text(Field.alphanumeric(s_TCATBALF_STATUS, 0, 1, false), CS);
        tcatbalfStat2 = Cobol.text(Field.alphanumeric(s_TCATBALF_STATUS, 1, 1, false), CS);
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

    /** TRAN-RECORD's bytes, its typed fields written into them first. */
    private Field pack_tranRecord() {
        Cobol.putText(Field.alphanumeric(s_TRAN_RECORD, 16, 2, false), tranTypeCd, CS);
        Cobol.putText(Field.alphanumeric(s_TRAN_RECORD, 22, 10, false), tranSource, CS);
        Cobol.store(Field.zoned(s_TRAN_RECORD, 132, 11, 2, true, false, false), tranAmt, false, CS);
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
        tranTypeCd = Cobol.text(Field.alphanumeric(s_TRAN_RECORD, 16, 2, false), CS);
        tranSource = Cobol.text(Field.alphanumeric(s_TRAN_RECORD, 22, 10, false), CS);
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


    private static FdTranCatBalRecordKey id_FdTranCatBalRecord(byte[] rec) {
        Storage s = Storage.of(rec);
        FdTranCatBalRecordKey k = new FdTranCatBalRecordKey();
        k.setFdTrancatAcctId(Cobol.num(Field.zoned(s, 0, 11, 0, false, false, false), CS).longValue());
        k.setFdTrancatTypeCd(Cobol.text(Field.alphanumeric(s, 11, 2, false), CS));
        k.setFdTrancatCd(Cobol.num(Field.zoned(s, 13, 4, 0, false, false, false), CS).intValue());
        return k;
    }

    private static String id_CardXrefRecord(byte[] rec) {
        Storage s = Storage.of(rec);
        return Cobol.text(Field.alphanumeric(s, 0, 16, false), CS);
    }

    private static Long id_AccountRecord(byte[] rec) {
        Storage s = Storage.of(rec);
        return Cobol.num(Field.zoned(s, 0, 11, 0, false, false, false), CS).longValue();
    }

    private static FdDiscgrpRecKey id_FdDiscgrpRec(byte[] rec) {
        Storage s = Storage.of(rec);
        FdDiscgrpRecKey k = new FdDiscgrpRecKey();
        k.setFdDisAcctGroupId(Cobol.text(Field.alphanumeric(s, 0, 10, false), CS));
        k.setFdDisTranTypeCd(Cobol.text(Field.alphanumeric(s, 10, 2, false), CS));
        k.setFdDisTranCatCd(Cobol.num(Field.zoned(s, 12, 4, 0, false, false, false), CS).intValue());
        return k;
    }

    private DetFiles.DetFile TCATBAL_FILE;
    private DetFiles.DetFile XREF_FILE;
    private DetFiles.DetFile ACCOUNT_FILE;
    private DetFiles.DetFile DISCGRP_FILE;
    private DetFiles.DetFile TRANSACT_FILE;

    private final FdTranCatBalRecordRepository fdTranCatBalRecordRepository;
    private final CardXrefRecordRepository cardXrefRecordRepository;
    private final AccountRecordRepository accountRecordRepository;
    private final FdDiscgrpRecRepository fdDiscgrpRecRepository;
    private final DatasetResolver datasets;
    private final CobolFiles files;
    private final MainframeClock clock;

    public Cbact04cService(FdTranCatBalRecordRepository fdTranCatBalRecordRepository, CardXrefRecordRepository cardXrefRecordRepository, AccountRecordRepository accountRecordRepository, FdDiscgrpRecRepository fdDiscgrpRecRepository, DatasetResolver datasets, CobolFiles files, MainframeClock clock) {
        this.fdTranCatBalRecordRepository = fdTranCatBalRecordRepository;
        this.cardXrefRecordRepository = cardXrefRecordRepository;
        this.accountRecordRepository = accountRecordRepository;
        this.fdDiscgrpRecRepository = fdDiscgrpRecRepository;
        this.datasets = datasets;
        this.files = files;
        this.clock = clock;
    }

    /** WORKING-STORAGE (and every storage) as its VALUE clauses set it: each entry point starts from here. */
    private void initialState() {
        System.arraycopy(IMAGE_s_FD_TRAN_CAT_BAL_RECORD, 0, s_FD_TRAN_CAT_BAL_RECORD.bytes, 0, IMAGE_s_FD_TRAN_CAT_BAL_RECORD.length);
        System.arraycopy(IMAGE_s_FD_XREFFILE_REC, 0, s_FD_XREFFILE_REC.bytes, 0, IMAGE_s_FD_XREFFILE_REC.length);
        System.arraycopy(IMAGE_s_FD_DISCGRP_REC, 0, s_FD_DISCGRP_REC.bytes, 0, IMAGE_s_FD_DISCGRP_REC.length);
        System.arraycopy(IMAGE_s_FD_ACCTFILE_REC, 0, s_FD_ACCTFILE_REC.bytes, 0, IMAGE_s_FD_ACCTFILE_REC.length);
        System.arraycopy(IMAGE_s_FD_TRANFILE_REC, 0, s_FD_TRANFILE_REC.bytes, 0, IMAGE_s_FD_TRANFILE_REC.length);
        System.arraycopy(IMAGE_s_TRAN_CAT_BAL_RECORD, 0, s_TRAN_CAT_BAL_RECORD.bytes, 0, IMAGE_s_TRAN_CAT_BAL_RECORD.length);
        System.arraycopy(IMAGE_s_TCATBALF_STATUS, 0, s_TCATBALF_STATUS.bytes, 0, IMAGE_s_TCATBALF_STATUS.length);
        System.arraycopy(IMAGE_s_CARD_XREF_RECORD, 0, s_CARD_XREF_RECORD.bytes, 0, IMAGE_s_CARD_XREF_RECORD.length);
        System.arraycopy(IMAGE_s_XREFFILE_STATUS, 0, s_XREFFILE_STATUS.bytes, 0, IMAGE_s_XREFFILE_STATUS.length);
        System.arraycopy(IMAGE_s_DIS_GROUP_RECORD, 0, s_DIS_GROUP_RECORD.bytes, 0, IMAGE_s_DIS_GROUP_RECORD.length);
        System.arraycopy(IMAGE_s_DISCGRP_STATUS, 0, s_DISCGRP_STATUS.bytes, 0, IMAGE_s_DISCGRP_STATUS.length);
        System.arraycopy(IMAGE_s_ACCOUNT_RECORD, 0, s_ACCOUNT_RECORD.bytes, 0, IMAGE_s_ACCOUNT_RECORD.length);
        System.arraycopy(IMAGE_s_ACCTFILE_STATUS, 0, s_ACCTFILE_STATUS.bytes, 0, IMAGE_s_ACCTFILE_STATUS.length);
        System.arraycopy(IMAGE_s_TRAN_RECORD, 0, s_TRAN_RECORD.bytes, 0, IMAGE_s_TRAN_RECORD.length);
        System.arraycopy(IMAGE_s_TRANFILE_STATUS, 0, s_TRANFILE_STATUS.bytes, 0, IMAGE_s_TRANFILE_STATUS.length);
        System.arraycopy(IMAGE_s_IO_STATUS, 0, s_IO_STATUS.bytes, 0, IMAGE_s_IO_STATUS.length);
        System.arraycopy(IMAGE_s_TWO_BYTES_BINARY, 0, s_TWO_BYTES_BINARY.bytes, 0, IMAGE_s_TWO_BYTES_BINARY.length);
        System.arraycopy(IMAGE_s_IO_STATUS_04, 0, s_IO_STATUS_04.bytes, 0, IMAGE_s_IO_STATUS_04.length);
        System.arraycopy(IMAGE_s_COBOL_TS, 0, s_COBOL_TS.bytes, 0, IMAGE_s_COBOL_TS.length);
        System.arraycopy(IMAGE_s_DB2_FORMAT_TS, 0, s_DB2_FORMAT_TS.bytes, 0, IMAGE_s_DB2_FORMAT_TS.length);
        System.arraycopy(IMAGE_s_WS_MISC_VARS, 0, s_WS_MISC_VARS.bytes, 0, IMAGE_s_WS_MISC_VARS.length);
        System.arraycopy(IMAGE_s_WS_COUNTERS, 0, s_WS_COUNTERS.bytes, 0, IMAGE_s_WS_COUNTERS.length);
        System.arraycopy(IMAGE_s_EXTERNAL_PARMS, 0, s_EXTERNAL_PARMS.bytes, 0, IMAGE_s_EXTERNAL_PARMS.length);
        System.arraycopy(IMAGE_s_GG_RETURN_CODE, 0, s_GG_RETURN_CODE.bytes, 0, IMAGE_s_GG_RETURN_CODE.length);
        trancatTypeCd = "  ";
        tcatbalfStat1 = " ";
        tcatbalfStat2 = " ";
        tranTypeCd = "  ";
        tranSource = "          ";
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
        endOfFile = "N";
        cobYyyy = "    ";
        cobMm = "  ";
        cobDd = "  ";
        cobHh = "  ";
        cobMin = "  ";
        cobSs = "  ";
        cobMil = "  ";
        cobRest = "     ";
        wsLastAcctNum = "           ";
        wsMonthlyInt = new BigDecimal("0");
        wsTotalInt = new BigDecimal("0");
        wsFirstTime = "Y";
        wsRecordCount = new BigDecimal("0");
        DC_1200.reset();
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
            byte[] parmText = (parm == null ? "" : parm).getBytes(CS);
            s_EXTERNAL_PARMS.bytes[0] = (byte) (parmText.length >> 8);
            s_EXTERNAL_PARMS.bytes[1] = (byte) parmText.length;
            System.arraycopy(parmText, 0, s_EXTERNAL_PARMS.bytes, 2, Math.min(parmText.length, s_EXTERNAL_PARMS.bytes.length - 2));
            TCATBAL_FILE = new DetFiles.Indexed<FdTranCatBalRecord>(files, "TCATBALF", s_FD_TRAN_CAT_BAL_RECORD, 0, 50, 0, 17, fdTranCatBalRecordRepository::findAll, e -> e.toRecord(CS), b -> FdTranCatBalRecord.fromRecord(b, CS), fdTranCatBalRecordRepository::save, CS).withFindById(rec -> fdTranCatBalRecordRepository.findById(id_FdTranCatBalRecord(rec)));
            XREF_FILE = new DetFiles.Indexed<CardXrefRecord>(files, "XREFFILE", s_FD_XREFFILE_REC, 0, 50, 0, 16, cardXrefRecordRepository::findAll, e -> e.toRecord(CS), b -> CardXrefRecord.fromRecord(b, CS), cardXrefRecordRepository::save, CS).withFindById(rec -> cardXrefRecordRepository.findById(id_CardXrefRecord(rec)));
            ACCOUNT_FILE = new DetFiles.Indexed<AccountRecord>(files, "ACCTFILE", s_FD_ACCTFILE_REC, 0, 300, 0, 11, accountRecordRepository::findAll, e -> e.toRecord(CS), b -> AccountRecord.fromRecord(b, CS), accountRecordRepository::save, CS).withFindById(rec -> accountRecordRepository.findById(id_AccountRecord(rec)));
            DISCGRP_FILE = new DetFiles.Indexed<FdDiscgrpRec>(files, "DISCGRP", s_FD_DISCGRP_REC, 0, 50, 0, 16, fdDiscgrpRecRepository::findAll, e -> e.toRecord(CS), b -> FdDiscgrpRec.fromRecord(b, CS), fdDiscgrpRecRepository::save, CS).withFindById(rec -> fdDiscgrpRecRepository.findById(id_FdDiscgrpRec(rec)));
            TRANSACT_FILE = new DetFiles.Sequential(files, "TRANSACT", () -> datasets.path(dd(dds, "TRANSACT")), s_FD_TRANFILE_REC, 0, 350);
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
        p0000TcatbalfOpen();
        p0100XreffileOpen();
        p0200DiscgrpOpen();
        p0300AcctfileOpen();
        p0400TranfileOpen();
        p1000TcatbalfGetNext();
        p1050UpdateAccount();
        p1100GetAcctData();
        p1110GetXrefData();
        p1200GetInterestRate();
        p1200AGetDefaultIntRate();
        p1300ComputeInterest();
        p1300BWriteTx();
        p9000TcatbalfClose();
        p9100XreffileClose();
        p9200DiscgrpClose();
        p9300AcctfileClose();
        p9400TranfileClose();
        zGetDb2FormatTimestamp();
        p9999AbendProgram();
        p9910DisplayIoStatus(ioStat1, ioStat2);
    }

    /** (MAIN). */
    private void main() {
        // DISPLAY 'START OF EXECUTION OF PROGRAM CBACT04C'
        Sysout.display("START OF EXECUTION OF PROGRAM CBACT04C");
        // PERFORM 0000-TCATBALF-OPEN
        p0000TcatbalfOpen();
        // PERFORM 0100-XREFFILE-OPEN
        p0100XreffileOpen();
        // PERFORM 0200-DISCGRP-OPEN
        p0200DiscgrpOpen();
        // PERFORM 0300-ACCTFILE-OPEN
        p0300AcctfileOpen();
        // PERFORM 0400-TRANFILE-OPEN
        p0400TranfileOpen();
        // PERFORM UNTIL END-OF-FILE = 'Y'
        while (!(endOfFile.equals("Y"))) {
            // IF END-OF-FILE = 'N'
            if (endOfFile.equals("N")) {
                // PERFORM 1000-TCATBALF-GET-NEXT
                p1000TcatbalfGetNext();
                // IF END-OF-FILE = 'N'
                if (endOfFile.equals("N")) {
                    // ADD 1 TO WS-RECORD-COUNT
                    BigDecimal t1 = D1;
                    wsRecordCount = Cobol.zoned(wsRecordCount.add(t1), 9, 0, false, false, CS);
                    // DISPLAY TRAN-CAT-BAL-RECORD
                    pack_tranCatBalRecord();
                    Sysout.display(Cobol.displayText(tranCatBalRecord, CS));
                    unpack_tranCatBalRecord();
                    // IF TRANCAT-ACCT-ID NOT = WS-LAST-ACCT-NUM
                    if (!(Cobol.compare(trancatAcctId, wsLastAcctNum, CS) == 0)) {
                        // IF WS-FIRST-TIME NOT = 'Y'
                        if (!(wsFirstTime.equals("Y"))) {
                            // PERFORM 1050-UPDATE-ACCOUNT
                            p1050UpdateAccount();
                        } else {
                            // MOVE 'N' TO WS-FIRST-TIME
                            wsFirstTime = "N";
                        }
                        // MOVE 0 TO WS-TOTAL-INT
                        wsTotalInt = Cobol.zoned(D0, 11, 2, true, false, CS);
                        // MOVE TRANCAT-ACCT-ID TO WS-LAST-ACCT-NUM
                        wsLastAcctNum = Cobol.moveText(trancatAcctId, 11, CS);
                        // MOVE TRANCAT-ACCT-ID TO FD-ACCT-ID
                        Cobol.move(trancatAcctId, fdAcctId, CS);
                        // PERFORM 1100-GET-ACCT-DATA
                        p1100GetAcctData();
                        // MOVE TRANCAT-ACCT-ID TO FD-XREF-ACCT-ID
                        Cobol.move(trancatAcctId, fdXrefAcctId, CS);
                        // PERFORM 1110-GET-XREF-DATA
                        p1110GetXrefData();
                    }
                    // MOVE ACCT-GROUP-ID TO FD-DIS-ACCT-GROUP-ID
                    Cobol.move(acctGroupId, fdDisAcctGroupId, CS);
                    // MOVE TRANCAT-CD TO FD-DIS-TRAN-CAT-CD
                    Cobol.move(trancatCd, fdDisTranCatCd, CS);
                    // MOVE TRANCAT-TYPE-CD TO FD-DIS-TRAN-TYPE-CD
                    Cobol.move(trancatTypeCd, fdDisTranTypeCd, CS);
                    // PERFORM 1200-GET-INTEREST-RATE
                    p1200GetInterestRate();
                    // IF DIS-INT-RATE NOT = 0
                    if (!(Cobol.cmpNum(disIntRate, CS).compareTo(D0) == 0)) {
                        // PERFORM 1300-COMPUTE-INTEREST
                        p1300ComputeInterest();
                        // PERFORM 1400-COMPUTE-FEES
                    }
                }
            } else {
                // PERFORM 1050-UPDATE-ACCOUNT
                p1050UpdateAccount();
            }
        }
        // PERFORM 9000-TCATBALF-CLOSE
        p9000TcatbalfClose();
        // PERFORM 9100-XREFFILE-CLOSE
        p9100XreffileClose();
        // PERFORM 9200-DISCGRP-CLOSE
        p9200DiscgrpClose();
        // PERFORM 9300-ACCTFILE-CLOSE
        p9300AcctfileClose();
        // PERFORM 9400-TRANFILE-CLOSE
        p9400TranfileClose();
        // DISPLAY 'END OF EXECUTION OF PROGRAM CBACT04C'
        Sysout.display("END OF EXECUTION OF PROGRAM CBACT04C");
        // GOBACK
        if (true) throw new Goback();
    }

    /** 0000-TCATBALF-OPEN. */
    private void p0000TcatbalfOpen() {
        // MOVE 8 TO APPL-RESULT
        applResult = 8L;
        // OPEN INPUT TCATBAL-FILE
        pack_tcatbalfStatus();
        String st3 = TCATBAL_FILE.open("INPUT");
        Cobol.move(st3, tcatbalfStatus, CS);
        unpack_tcatbalfStatus();
        // IF TCATBALF-STATUS = '00'
        if (Cobol.compare(pack_tcatbalfStatus(), "00", CS) == 0) {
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
            // DISPLAY 'ERROR OPENING TRANSACTION CATEGORY BALANCE'
            Sysout.display("ERROR OPENING TRANSACTION CATEGORY BALANCE");
            // MOVE TCATBALF-STATUS TO IO-STATUS
            pack_ioStatus();
            pack_tcatbalfStatus();
            Cobol.move(tcatbalfStatus, ioStatus, CS);
            unpack_ioStatus();
            // PERFORM 9910-DISPLAY-IO-STATUS
            p9910DisplayIoStatus(ioStat1, ioStat2);
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // EXIT
    }

    /** 0100-XREFFILE-OPEN. */
    private void p0100XreffileOpen() {
        // MOVE 8 TO APPL-RESULT
        applResult = 8L;
        // OPEN INPUT XREF-FILE
        String st4 = XREF_FILE.open("INPUT");
        Cobol.move(st4, xreffileStatus, CS);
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
            // DISPLAY 'ERROR OPENING CROSS REF FILE' XREFFILE-STATUS
            Sysout.display("ERROR OPENING CROSS REF FILE", Cobol.displayText(xreffileStatus, CS));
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

    /** 0200-DISCGRP-OPEN. */
    private void p0200DiscgrpOpen() {
        // MOVE 8 TO APPL-RESULT
        applResult = 8L;
        // OPEN INPUT DISCGRP-FILE
        String st5 = DISCGRP_FILE.open("INPUT");
        Cobol.move(st5, discgrpStatus, CS);
        // IF DISCGRP-STATUS = '00'
        if (Cobol.compare(discgrpStatus, "00", CS) == 0) {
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
            // MOVE DISCGRP-STATUS TO IO-STATUS
            pack_ioStatus();
            Cobol.move(discgrpStatus, ioStatus, CS);
            unpack_ioStatus();
            // PERFORM 9910-DISPLAY-IO-STATUS
            p9910DisplayIoStatus(ioStat1, ioStat2);
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // EXIT
    }

    /** 0300-ACCTFILE-OPEN. */
    private void p0300AcctfileOpen() {
        // MOVE 8 TO APPL-RESULT
        applResult = 8L;
        // OPEN I-O ACCOUNT-FILE
        String st6 = ACCOUNT_FILE.open("I-O");
        Cobol.move(st6, acctfileStatus, CS);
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

    /** 0400-TRANFILE-OPEN. */
    private void p0400TranfileOpen() {
        // MOVE 8 TO APPL-RESULT
        applResult = 8L;
        // OPEN OUTPUT TRANSACT-FILE
        pack_tranfileStatus();
        String st7 = TRANSACT_FILE.open("OUTPUT");
        Cobol.move(st7, tranfileStatus, CS);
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

    /** 1000-TCATBALF-GET-NEXT. */
    private void p1000TcatbalfGetNext() {
        // READ TCATBAL-FILE INTO TRAN-CAT-BAL-RECORD
        pack_tcatbalfStatus();
        pack_tranCatBalRecord();
        String st8 = TCATBAL_FILE.readNext();
        Cobol.move(st8, tcatbalfStatus, CS);
        if (st8.startsWith("0")) {
            Cobol.move(fdTranCatBalRecord, tranCatBalRecord, CS);
        }
        unpack_tcatbalfStatus();
        unpack_tranCatBalRecord();
        // IF TCATBALF-STATUS = '00'
        if (Cobol.compare(pack_tcatbalfStatus(), "00", CS) == 0) {
            // MOVE 0 TO APPL-RESULT
            applResult = 0L;
        } else {
            // ELSE IF TCATBALF-STATUS = '10'
            if (Cobol.compare(pack_tcatbalfStatus(), "10", CS) == 0) {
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
                // DISPLAY 'ERROR READING TRANSACTION CATEGORY FILE'
                Sysout.display("ERROR READING TRANSACTION CATEGORY FILE");
                // MOVE TCATBALF-STATUS TO IO-STATUS
                pack_ioStatus();
                pack_tcatbalfStatus();
                Cobol.move(tcatbalfStatus, ioStatus, CS);
                unpack_ioStatus();
                // PERFORM 9910-DISPLAY-IO-STATUS
                p9910DisplayIoStatus(ioStat1, ioStat2);
                // PERFORM 9999-ABEND-PROGRAM
                p9999AbendProgram();
            }
        }
        // EXIT
    }

    /** 1050-UPDATE-ACCOUNT. */
    private void p1050UpdateAccount() {
        // ADD WS-TOTAL-INT TO ACCT-CURR-BAL
        BigDecimal t9 = wsTotalInt;
        Cobol.store(acctCurrBal, Cobol.receiverNum(acctCurrBal, CS).add(t9), false, CS);
        // MOVE 0 TO ACCT-CURR-CYC-CREDIT
        Cobol.move(D0, acctCurrCycCredit, CS);
        // MOVE 0 TO ACCT-CURR-CYC-DEBIT
        Cobol.move(D0, acctCurrCycDebit, CS);
        // REWRITE FD-ACCTFILE-REC FROM ACCOUNT-RECORD
        Cobol.move(accountRecord, fdAcctfileRec, CS);
        String st11 = ACCOUNT_FILE.rewrite(300);
        Cobol.move(st11, acctfileStatus, CS);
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
            // DISPLAY 'ERROR RE-WRITING ACCOUNT FILE'
            Sysout.display("ERROR RE-WRITING ACCOUNT FILE");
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

    /** 1100-GET-ACCT-DATA. */
    private void p1100GetAcctData() {
        // READ ACCOUNT-FILE INTO ACCOUNT-RECORD
        String st12 = ACCOUNT_FILE.readKey(0, 11);
        Cobol.move(st12, acctfileStatus, CS);
        if (st12.startsWith("0")) {
            Cobol.move(fdAcctfileRec, accountRecord, CS);
        }
        if (st12.equals("21") || st12.equals("22") || st12.equals("23") || st12.equals("24")) {
            // DISPLAY 'ACCOUNT NOT FOUND: ' FD-ACCT-ID
            Sysout.display("ACCOUNT NOT FOUND: ", Cobol.displayText(fdAcctId, CS));
        }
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
            // DISPLAY 'ERROR READING ACCOUNT FILE'
            Sysout.display("ERROR READING ACCOUNT FILE");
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

    /** 1110-GET-XREF-DATA. */
    private void p1110GetXrefData() {
        // READ XREF-FILE INTO CARD-XREF-RECORD KEY IS FD-XREF-ACCT-ID
        String st13 = XREF_FILE.readKey(25, 11);
        Cobol.move(st13, xreffileStatus, CS);
        if (st13.startsWith("0")) {
            Cobol.move(fdXreffileRec, cardXrefRecord, CS);
        }
        if (st13.equals("21") || st13.equals("22") || st13.equals("23") || st13.equals("24")) {
            // DISPLAY 'ACCOUNT NOT FOUND: ' FD-XREF-ACCT-ID
            Sysout.display("ACCOUNT NOT FOUND: ", Cobol.displayText(fdXrefAcctId, CS));
        }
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
            // DISPLAY 'ERROR READING XREF FILE'
            Sysout.display("ERROR READING XREF FILE");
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

    /** 1200-GET-INTEREST-RATE. */
    private void p1200GetInterestRate() {
        // READ DISCGRP-FILE INTO DIS-GROUP-RECORD
        String st14 = DISCGRP_FILE.readKey(0, 16);
        Cobol.move(st14, discgrpStatus, CS);
        if (st14.startsWith("0")) {
            Cobol.move(fdDiscgrpRec, disGroupRecord, CS);
        }
        if (st14.equals("21") || st14.equals("22") || st14.equals("23") || st14.equals("24")) {
            // DISPLAY 'DISCLOSURE GROUP RECORD MISSING'
            Sysout.display("DISCLOSURE GROUP RECORD MISSING");
            // DISPLAY 'TRY WITH DEFAULT GROUP CODE'
            Sysout.display("TRY WITH DEFAULT GROUP CODE");
        }
        // IF DISCGRP-STATUS = '00' OR '23'
        if ((Cobol.compare(discgrpStatus, "00", CS) == 0 || Cobol.compare(discgrpStatus, "23", CS) == 0)) {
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
            // DISPLAY 'ERROR READING DISCLOSURE GROUP FILE'
            Sysout.display("ERROR READING DISCLOSURE GROUP FILE");
            // MOVE DISCGRP-STATUS TO IO-STATUS
            pack_ioStatus();
            Cobol.move(discgrpStatus, ioStatus, CS);
            unpack_ioStatus();
            // PERFORM 9910-DISPLAY-IO-STATUS
            p9910DisplayIoStatus(ioStat1, ioStat2);
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // IF DISCGRP-STATUS = '23'
        if (Cobol.compare(discgrpStatus, "23", CS) == 0) {
            // MOVE 'DEFAULT' TO FD-DIS-ACCT-GROUP-ID
            Cobol.move("DEFAULT", fdDisAcctGroupId, CS);
            // PERFORM 1200-A-GET-DEFAULT-INT-RATE
            p1200AGetDefaultIntRate();
        }
        // EXIT
    }

    /** 1200-A-GET-DEFAULT-INT-RATE. */
    private void p1200AGetDefaultIntRate() {
        // READ DISCGRP-FILE INTO DIS-GROUP-RECORD
        String st15 = DISCGRP_FILE.readKey(0, 16);
        Cobol.move(st15, discgrpStatus, CS);
        if (st15.startsWith("0")) {
            Cobol.move(fdDiscgrpRec, disGroupRecord, CS);
        }
        // IF DISCGRP-STATUS = '00'
        if (Cobol.compare(discgrpStatus, "00", CS) == 0) {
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
            // DISPLAY 'ERROR READING DEFAULT DISCLOSURE GROUP'
            Sysout.display("ERROR READING DEFAULT DISCLOSURE GROUP");
            // MOVE DISCGRP-STATUS TO IO-STATUS
            pack_ioStatus();
            Cobol.move(discgrpStatus, ioStatus, CS);
            unpack_ioStatus();
            // PERFORM 9910-DISPLAY-IO-STATUS
            p9910DisplayIoStatus(ioStat1, ioStat2);
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // EXIT
    }

    /** 1300-COMPUTE-INTEREST. */
    private void p1300ComputeInterest() {
        // COMPUTE WS-MONTHLY-INT = ( TRAN-CAT-BAL * DIS-INT-RATE) / 1200
        BigDecimal v16 = Cobol.divide(Cobol.num(tranCatBal, CS).multiply(Cobol.num(disIntRate, CS)), DC_1200);
        if (!Cobol.isNan(v16)) wsMonthlyInt = Cobol.zoned(v16, 11, 2, true, false, CS);
        // ADD WS-MONTHLY-INT TO WS-TOTAL-INT
        BigDecimal t17 = wsMonthlyInt;
        wsTotalInt = Cobol.zoned(wsTotalInt.add(t17), 11, 2, true, false, CS);
        // PERFORM 1300-B-WRITE-TX
        p1300BWriteTx();
        // EXIT
    }

    /** 1300-B-WRITE-TX. */
    private void p1300BWriteTx() {
        // ADD 1 TO WS-TRANID-SUFFIX
        BigDecimal t19 = D1;
        Cobol.store(wsTranidSuffix, Cobol.receiverNum(wsTranidSuffix, CS).add(t19), false, CS);
        // STRING PARM-DATE, WS-TRANID-SUFFIX DELIMITED BY SIZE INTO TRAN-ID
        Cobol.string(tranId, null, CS, Cobol.StringPart.size(parmDate), Cobol.StringPart.size(wsTranidSuffix));
        // MOVE '01' TO TRAN-TYPE-CD
        tranTypeCd = "01";
        // MOVE '05' TO TRAN-CAT-CD
        Cobol.move("05", tranCatCd, CS);
        // MOVE 'System' TO TRAN-SOURCE
        tranSource = "System    ";
        // STRING 'Int. for a/c ' , ACCT-ID DELIMITED BY SIZE INTO TRAN-DESC
        Cobol.string(tranDesc, null, CS, Cobol.StringPart.size("Int. for a/c ", CS), Cobol.StringPart.size(acctId));
        // MOVE WS-MONTHLY-INT TO TRAN-AMT
        tranAmt = Cobol.zoned(wsMonthlyInt, 11, 2, true, false, CS);
        // MOVE 0 TO TRAN-MERCHANT-ID
        tranMerchantId = Cobol.zoned(D0, 9, 0, false, false, CS);
        // MOVE SPACES TO TRAN-MERCHANT-NAME
        tranMerchantName = "                                                  ";
        // MOVE SPACES TO TRAN-MERCHANT-CITY
        tranMerchantCity = "                                                  ";
        // MOVE SPACES TO TRAN-MERCHANT-ZIP
        tranMerchantZip = "          ";
        // MOVE XREF-CARD-NUM TO TRAN-CARD-NUM
        tranCardNum = Cobol.moveText(xrefCardNum, 16, CS);
        // PERFORM Z-GET-DB2-FORMAT-TIMESTAMP
        zGetDb2FormatTimestamp();
        // MOVE DB2-FORMAT-TS TO TRAN-ORIG-TS
        tranOrigTs = Cobol.moveText(db2FormatTs, 26, CS);
        // MOVE DB2-FORMAT-TS TO TRAN-PROC-TS
        tranProcTs = Cobol.moveText(db2FormatTs, 26, CS);
        // WRITE FD-TRANFILE-REC FROM TRAN-RECORD
        pack_tranRecord();
        pack_tranfileStatus();
        Cobol.move(tranRecord, fdTranfileRec, CS);
        String st21 = TRANSACT_FILE.write(350);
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
            // DISPLAY 'ERROR WRITING TRANSACTION RECORD'
            Sysout.display("ERROR WRITING TRANSACTION RECORD");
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

    /** 1400-COMPUTE-FEES. */
    private void p1400ComputeFees() {
        // EXIT
    }

    /** 9000-TCATBALF-CLOSE. */
    private void p9000TcatbalfClose() {
        // MOVE 8 TO APPL-RESULT
        applResult = 8L;
        // CLOSE TCATBAL-FILE
        pack_tcatbalfStatus();
        String st22 = TCATBAL_FILE.close();
        Cobol.move(st22, tcatbalfStatus, CS);
        unpack_tcatbalfStatus();
        // IF TCATBALF-STATUS = '00'
        if (Cobol.compare(pack_tcatbalfStatus(), "00", CS) == 0) {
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
            pack_tcatbalfStatus();
            Cobol.move(tcatbalfStatus, ioStatus, CS);
            unpack_ioStatus();
            // PERFORM 9910-DISPLAY-IO-STATUS
            p9910DisplayIoStatus(ioStat1, ioStat2);
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // EXIT
    }

    /** 9100-XREFFILE-CLOSE. */
    private void p9100XreffileClose() {
        // MOVE 8 TO APPL-RESULT
        applResult = 8L;
        // CLOSE XREF-FILE
        String st23 = XREF_FILE.close();
        Cobol.move(st23, xreffileStatus, CS);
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

    /** 9200-DISCGRP-CLOSE. */
    private void p9200DiscgrpClose() {
        // MOVE 8 TO APPL-RESULT
        applResult = 8L;
        // CLOSE DISCGRP-FILE
        String st24 = DISCGRP_FILE.close();
        Cobol.move(st24, discgrpStatus, CS);
        // IF DISCGRP-STATUS = '00'
        if (Cobol.compare(discgrpStatus, "00", CS) == 0) {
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
            // DISPLAY 'ERROR CLOSING DISCLOSURE GROUP FILE'
            Sysout.display("ERROR CLOSING DISCLOSURE GROUP FILE");
            // MOVE DISCGRP-STATUS TO IO-STATUS
            pack_ioStatus();
            Cobol.move(discgrpStatus, ioStatus, CS);
            unpack_ioStatus();
            // PERFORM 9910-DISPLAY-IO-STATUS
            p9910DisplayIoStatus(ioStat1, ioStat2);
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // EXIT
    }

    /** 9300-ACCTFILE-CLOSE. */
    private void p9300AcctfileClose() {
        // MOVE 8 TO APPL-RESULT
        applResult = 8L;
        // CLOSE ACCOUNT-FILE
        String st25 = ACCOUNT_FILE.close();
        Cobol.move(st25, acctfileStatus, CS);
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

    /** 9400-TRANFILE-CLOSE. */
    private void p9400TranfileClose() {
        // MOVE 8 TO APPL-RESULT
        applResult = 8L;
        // CLOSE TRANSACT-FILE
        pack_tranfileStatus();
        String st26 = TRANSACT_FILE.close();
        Cobol.move(st26, tranfileStatus, CS);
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
