// gitgalaxy-det-port: COBOL CBACT01C (CBACT01C.cbl), translated by rule, statement for statement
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
import com.gitgalaxy.modernized.repository.vsam.AccountRecordRepository;
import java.math.BigDecimal;
import java.nio.charset.Charset;
import java.util.Base64;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * CBACT01C: a deterministic port (gitgalaxy/tools/cobol_to_java/det). Storage is the program's own bytes;
 * each statement is the runtime's (cobolrt) rule for it; untranslated statements throw Hole.
 * Statements: 190, translated 190, holes 0.
 */
@Service
public class Cbact01cService extends DetProgram implements Cbact01cServicePort {

    private static final Charset CS = Cobol.recordCharset(CobolRecords.charset());
    public static final String COBOLRT_VERSION = "0.1.0";
    public static final CobolProfile PROFILE = new CobolProfile(CobolProfile.TruncMode.STD, CobolProfile.NumprocMode.NOPFD, CobolProfile.ArithMode.COMPAT, false, false, false, "IBM037", CobolProfile.ZonedataMode.PFD);
    private static final BigDecimal D2525_00 = new BigDecimal("2525.00");
    private static final BigDecimal D1005_00 = new BigDecimal("1005.00");
    private static final BigDecimal D1525_00 = new BigDecimal("1525.00");
    private static final BigDecimal DM1025_00 = new BigDecimal("-1025.00");
    private static final BigDecimal DM2500_00 = new BigDecimal("-2500.00");
    private static final BigDecimal D12 = new BigDecimal("12");
    private static final BigDecimal D39 = new BigDecimal("39");
    private static final BigDecimal D8 = new BigDecimal("8");
    private static final BigDecimal D0 = new BigDecimal("0");

    private static final byte[] IMAGE_s_FD_ACCTFILE_REC = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_OUT_ACCT_REC = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_ARR_ARRAY_REC = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_VBR_REC = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_ACCOUNT_RECORD = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDAwMDAgMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_CODATECN_REC = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_ACCTFILE_STATUS = Base64.getDecoder().decode(String.join("",
            "ICA="));
    private static final byte[] IMAGE_s_OUTFILE_STATUS = Base64.getDecoder().decode(String.join("",
            "ICA="));
    private static final byte[] IMAGE_s_ARRYFILE_STATUS = Base64.getDecoder().decode(String.join("",
            "ICA="));
    private static final byte[] IMAGE_s_VBRCFILE_STATUS = Base64.getDecoder().decode(String.join("",
            "ICA="));
    private static final byte[] IMAGE_s_IO_STATUS = Base64.getDecoder().decode(String.join("",
            "ICA="));
    private static final byte[] IMAGE_s_TWO_BYTES_BINARY = Base64.getDecoder().decode(String.join("",
            "AAA="));
    private static final byte[] IMAGE_s_IO_STATUS_04 = Base64.getDecoder().decode(String.join("",
            "MDAwMA=="));
    private static final byte[] IMAGE_s_VBRC_REC1 = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDAwMDAg"));
    private static final byte[] IMAGE_s_VBRC_REC2 = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAgICAg"));
    private static final byte[] IMAGE_s_WS_ACCT_REISSUE_DATE = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_GG_RETURN_CODE = Base64.getDecoder().decode(String.join("",
            "AAA="));
    private final Storage s_FD_ACCTFILE_REC = new Storage(IMAGE_s_FD_ACCTFILE_REC.length);
    private final Storage s_OUT_ACCT_REC = new Storage(IMAGE_s_OUT_ACCT_REC.length);
    private final Storage s_ARR_ARRAY_REC = new Storage(IMAGE_s_ARR_ARRAY_REC.length);
    private final Storage s_VBR_REC = new Storage(IMAGE_s_VBR_REC.length);
    private final Storage s_ACCOUNT_RECORD = new Storage(IMAGE_s_ACCOUNT_RECORD.length);
    private final Storage s_CODATECN_REC = new Storage(IMAGE_s_CODATECN_REC.length);
    private final Storage s_ACCTFILE_STATUS = new Storage(IMAGE_s_ACCTFILE_STATUS.length);
    private final Storage s_OUTFILE_STATUS = new Storage(IMAGE_s_OUTFILE_STATUS.length);
    private final Storage s_ARRYFILE_STATUS = new Storage(IMAGE_s_ARRYFILE_STATUS.length);
    private final Storage s_VBRCFILE_STATUS = new Storage(IMAGE_s_VBRCFILE_STATUS.length);
    private final Storage s_IO_STATUS = new Storage(IMAGE_s_IO_STATUS.length);
    private final Storage s_TWO_BYTES_BINARY = new Storage(IMAGE_s_TWO_BYTES_BINARY.length);
    private final Storage s_IO_STATUS_04 = new Storage(IMAGE_s_IO_STATUS_04.length);
    private final Storage s_VBRC_REC1 = new Storage(IMAGE_s_VBRC_REC1.length);
    private final Storage s_VBRC_REC2 = new Storage(IMAGE_s_VBRC_REC2.length);
    private final Storage s_WS_ACCT_REISSUE_DATE = new Storage(IMAGE_s_WS_ACCT_REISSUE_DATE.length);
    private final Storage s_GG_RETURN_CODE = new Storage(IMAGE_s_GG_RETURN_CODE.length);

    private final Field fdAcctfileRec = Field.group(s_FD_ACCTFILE_REC, 0, 300);
    private final Field fdAcctId = Field.zoned(s_FD_ACCTFILE_REC, 0, 11, 0, false, false, false);
    private final Field fdAcctData = Field.alphanumeric(s_FD_ACCTFILE_REC, 11, 289, false);
    private final Field outAcctRec = Field.group(s_OUT_ACCT_REC, 0, 107);
    private final Field outAcctId = Field.zoned(s_OUT_ACCT_REC, 0, 11, 0, false, false, false);
    private final Field outAcctActiveStatus = Field.alphanumeric(s_OUT_ACCT_REC, 11, 1, false);
    private final Field outAcctCurrBal = Field.zoned(s_OUT_ACCT_REC, 12, 12, 2, true, false, false);
    private final Field outAcctCreditLimit = Field.zoned(s_OUT_ACCT_REC, 24, 12, 2, true, false, false);
    private final Field outAcctCashCreditLimit = Field.zoned(s_OUT_ACCT_REC, 36, 12, 2, true, false, false);
    private final Field outAcctOpenDate = Field.alphanumeric(s_OUT_ACCT_REC, 48, 10, false);
    private final Field outAcctExpiraionDate = Field.alphanumeric(s_OUT_ACCT_REC, 58, 10, false);
    private final Field outAcctReissueDate = Field.alphanumeric(s_OUT_ACCT_REC, 68, 10, false);
    private final Field outAcctCurrCycCredit = Field.zoned(s_OUT_ACCT_REC, 78, 12, 2, true, false, false);
    private final Field outAcctCurrCycDebit = Field.packed(s_OUT_ACCT_REC, 90, 12, 2, true);
    private final Field outAcctGroupId = Field.alphanumeric(s_OUT_ACCT_REC, 97, 10, false);
    private final Field arrArrayRec = Field.group(s_ARR_ARRAY_REC, 0, 110);
    private final Field arrAcctId = Field.zoned(s_ARR_ARRAY_REC, 0, 11, 0, false, false, false);
    private final Field arrAcctBal = Field.group(s_ARR_ARRAY_REC, 11, 19);
    private final Field arrAcctCurrBal = Field.zoned(s_ARR_ARRAY_REC, 11, 12, 2, true, false, false);
    private final Field arrAcctCurrCycDebit = Field.packed(s_ARR_ARRAY_REC, 23, 12, 2, true);
    private final Field arrFiller = Field.alphanumeric(s_ARR_ARRAY_REC, 106, 4, false);
    private final Field vbrRec = Field.alphanumeric(s_VBR_REC, 0, 80, false);
    private final Field accountRecord = Field.group(s_ACCOUNT_RECORD, 0, 300);
    private final Field acctId = Field.zoned(s_ACCOUNT_RECORD, 0, 11, 0, false, false, false);
    private final Field acctCurrBal = Field.zoned(s_ACCOUNT_RECORD, 12, 12, 2, true, false, false);
    private final Field acctCreditLimit = Field.zoned(s_ACCOUNT_RECORD, 24, 12, 2, true, false, false);
    private final Field acctCashCreditLimit = Field.zoned(s_ACCOUNT_RECORD, 36, 12, 2, true, false, false);
    private final Field acctCurrCycCredit = Field.zoned(s_ACCOUNT_RECORD, 78, 12, 2, true, false, false);
    private final Field acctCurrCycDebit = Field.zoned(s_ACCOUNT_RECORD, 90, 12, 2, true, false, false);
    private final Field filler36 = Field.alphanumeric(s_ACCOUNT_RECORD, 122, 178, false);
    private final Field codatecnRec = Field.group(s_CODATECN_REC, 0, 80);
    private final Field codatecnInRec = Field.group(s_CODATECN_REC, 0, 21);
    private final Field codatecnInpDate = Field.alphanumeric(s_CODATECN_REC, 1, 20, false);
    private final Field codatecn1inp = Field.group(s_CODATECN_REC, 1, 20);
    private final Field codatecn1yyyy = Field.alphanumeric(s_CODATECN_REC, 1, 4, false);
    private final Field codatecn1mm = Field.alphanumeric(s_CODATECN_REC, 5, 2, false);
    private final Field codatecn1dd = Field.alphanumeric(s_CODATECN_REC, 7, 2, false);
    private final Field codatecn1fil = Field.alphanumeric(s_CODATECN_REC, 9, 12, false);
    private final Field codatecn2inp = Field.group(s_CODATECN_REC, 1, 20);
    private final Field codatecn1oYyyy = Field.alphanumeric(s_CODATECN_REC, 1, 4, false);
    private final Field codatecn1iS1 = Field.alphanumeric(s_CODATECN_REC, 5, 1, false);
    private final Field codatecn1mm2 = Field.alphanumeric(s_CODATECN_REC, 6, 2, false);
    private final Field codatecn1iS2 = Field.alphanumeric(s_CODATECN_REC, 8, 1, false);
    private final Field codatecn2yy = Field.alphanumeric(s_CODATECN_REC, 9, 2, false);
    private final Field codatecn2fil = Field.alphanumeric(s_CODATECN_REC, 11, 10, false);
    private final Field codatecnOutRec = Field.group(s_CODATECN_REC, 21, 21);
    private final Field codatecn0utDate = Field.alphanumeric(s_CODATECN_REC, 22, 20, false);
    private final Field codatecn1out = Field.group(s_CODATECN_REC, 22, 20);
    private final Field codatecn1oYyyy2 = Field.alphanumeric(s_CODATECN_REC, 22, 4, false);
    private final Field codatecn1oS1 = Field.alphanumeric(s_CODATECN_REC, 26, 1, false);
    private final Field codatecn1oMm = Field.alphanumeric(s_CODATECN_REC, 27, 2, false);
    private final Field codatecn1oS2 = Field.alphanumeric(s_CODATECN_REC, 29, 1, false);
    private final Field codatecn1oDd = Field.alphanumeric(s_CODATECN_REC, 30, 2, false);
    private final Field codatecn1ofil = Field.alphanumeric(s_CODATECN_REC, 32, 10, false);
    private final Field codatecn2out = Field.group(s_CODATECN_REC, 22, 20);
    private final Field codatecn2oYyyy = Field.alphanumeric(s_CODATECN_REC, 22, 4, false);
    private final Field codatecn2oMm = Field.alphanumeric(s_CODATECN_REC, 26, 2, false);
    private final Field codatecn2oDd = Field.alphanumeric(s_CODATECN_REC, 28, 2, false);
    private final Field codatecn2ofil = Field.alphanumeric(s_CODATECN_REC, 30, 12, false);
    private final Field acctfileStatus = Field.group(s_ACCTFILE_STATUS, 0, 2);
    private final Field outfileStatus = Field.group(s_OUTFILE_STATUS, 0, 2);
    private final Field arryfileStatus = Field.group(s_ARRYFILE_STATUS, 0, 2);
    private final Field vbrcfileStatus = Field.group(s_VBRCFILE_STATUS, 0, 2);
    private final Field ioStatus = Field.group(s_IO_STATUS, 0, 2);
    private final Field twoBytesBinary = Field.binary(s_TWO_BYTES_BINARY, 0, 4, 0, false, false);
    private final Field twoBytesAlpha = Field.group(s_TWO_BYTES_BINARY, 0, 2);
    private final Field twoBytesLeft = Field.alphanumeric(s_TWO_BYTES_BINARY, 0, 1, false);
    private final Field twoBytesRight = Field.alphanumeric(s_TWO_BYTES_BINARY, 1, 1, false);
    private final Field ioStatus04 = Field.group(s_IO_STATUS_04, 0, 4);
    private final Field ioStatus0401 = Field.zoned(s_IO_STATUS_04, 0, 1, 0, false, false, false);
    private final Field ioStatus0403 = Field.zoned(s_IO_STATUS_04, 1, 3, 0, false, false, false);
    private final Field vbrcRec1 = Field.group(s_VBRC_REC1, 0, 12);
    private final Field vb1AcctId = Field.zoned(s_VBRC_REC1, 0, 11, 0, false, false, false);
    private final Field vbrcRec2 = Field.group(s_VBRC_REC2, 0, 39);
    private final Field vb2AcctId = Field.zoned(s_VBRC_REC2, 0, 11, 0, false, false, false);
    private final Field vb2AcctCurrBal = Field.zoned(s_VBRC_REC2, 11, 12, 2, true, false, false);
    private final Field vb2AcctCreditLimit = Field.zoned(s_VBRC_REC2, 23, 12, 2, true, false, false);
    private final Field wsAcctReissueDate = Field.group(s_WS_ACCT_REISSUE_DATE, 0, 10);
    private final Field wsAcctReissueYyyy = Field.alphanumeric(s_WS_ACCT_REISSUE_DATE, 0, 4, false);
    private final Field wsFiller1 = Field.alphanumeric(s_WS_ACCT_REISSUE_DATE, 4, 1, false);
    private final Field wsAcctReissueMm = Field.alphanumeric(s_WS_ACCT_REISSUE_DATE, 5, 2, false);
    private final Field wsFiller2 = Field.alphanumeric(s_WS_ACCT_REISSUE_DATE, 7, 1, false);
    private final Field wsAcctReissueDd = Field.alphanumeric(s_WS_ACCT_REISSUE_DATE, 8, 2, false);
    private final Field wsReissueDate = Field.alphanumeric(s_WS_ACCT_REISSUE_DATE, 0, 10, false);
    private final Field ggReturnCode = Field.binary(s_GG_RETURN_CODE, 0, 4, 0, true, false);
    private String acctActiveStatus;  // ACCT-ACTIVE-STATUS PIC X(01)
    private String acctOpenDate;  // ACCT-OPEN-DATE PIC X(10)
    private String acctExpiraionDate;  // ACCT-EXPIRAION-DATE PIC X(10)
    private String acctReissueDate;  // ACCT-REISSUE-DATE PIC X(10)
    private String acctAddrZip;  // ACCT-ADDR-ZIP PIC X(10)
    private String acctGroupId;  // ACCT-GROUP-ID PIC X(10)
    private String codatecnType;  // CODATECN-TYPE PIC X
    private String codatecnOuttype;  // CODATECN-OUTTYPE PIC X
    private String codatecnErrorMsg;  // CODATECN-ERROR-MSG PIC X(38)
    private String acctfileStat1;  // ACCTFILE-STAT1 PIC X
    private String acctfileStat2;  // ACCTFILE-STAT2 PIC X
    private String outfileStat1;  // OUTFILE-STAT1 PIC X
    private String outfileStat2;  // OUTFILE-STAT2 PIC X
    private String arryfileStat1;  // ARRYFILE-STAT1 PIC X
    private String arryfileStat2;  // ARRYFILE-STAT2 PIC X
    private String vbrcfileStat1;  // VBRCFILE-STAT1 PIC X
    private String vbrcfileStat2;  // VBRCFILE-STAT2 PIC X
    private String ioStat1;  // IO-STAT1 PIC X
    private String ioStat2;  // IO-STAT2 PIC X
    private long applResult;  // APPL-RESULT PIC S9(9) BINARY
    private String endOfFile;  // END-OF-FILE PIC X(01)
    private BigDecimal wsRecdLen;  // WS-RECD-LEN PIC 9(04) DISPLAY
    private String vb1AcctActiveStatus;  // VB1-ACCT-ACTIVE-STATUS PIC X(01)
    private String vb2AcctReissueYyyy;  // VB2-ACCT-REISSUE-YYYY PIC X(04)
    /** ACCOUNT-RECORD's bytes, its typed fields written into them first. */
    private Field pack_accountRecord() {
        Cobol.putText(Field.alphanumeric(s_ACCOUNT_RECORD, 11, 1, false), acctActiveStatus, CS);
        Cobol.putText(Field.alphanumeric(s_ACCOUNT_RECORD, 48, 10, false), acctOpenDate, CS);
        Cobol.putText(Field.alphanumeric(s_ACCOUNT_RECORD, 58, 10, false), acctExpiraionDate, CS);
        Cobol.putText(Field.alphanumeric(s_ACCOUNT_RECORD, 68, 10, false), acctReissueDate, CS);
        Cobol.putText(Field.alphanumeric(s_ACCOUNT_RECORD, 102, 10, false), acctAddrZip, CS);
        Cobol.putText(Field.alphanumeric(s_ACCOUNT_RECORD, 112, 10, false), acctGroupId, CS);
        return accountRecord;
    }

    /** ACCOUNT-RECORD's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_accountRecord() {
        acctActiveStatus = Cobol.text(Field.alphanumeric(s_ACCOUNT_RECORD, 11, 1, false), CS);
        acctOpenDate = Cobol.text(Field.alphanumeric(s_ACCOUNT_RECORD, 48, 10, false), CS);
        acctExpiraionDate = Cobol.text(Field.alphanumeric(s_ACCOUNT_RECORD, 58, 10, false), CS);
        acctReissueDate = Cobol.text(Field.alphanumeric(s_ACCOUNT_RECORD, 68, 10, false), CS);
        acctAddrZip = Cobol.text(Field.alphanumeric(s_ACCOUNT_RECORD, 102, 10, false), CS);
        acctGroupId = Cobol.text(Field.alphanumeric(s_ACCOUNT_RECORD, 112, 10, false), CS);
    }

    /** ACCTFILE-STATUS's bytes, its typed fields written into them first. */
    private Field pack_acctfileStatus() {
        Cobol.putText(Field.alphanumeric(s_ACCTFILE_STATUS, 0, 1, false), acctfileStat1, CS);
        Cobol.putText(Field.alphanumeric(s_ACCTFILE_STATUS, 1, 1, false), acctfileStat2, CS);
        return acctfileStatus;
    }

    /** ACCTFILE-STATUS's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_acctfileStatus() {
        acctfileStat1 = Cobol.text(Field.alphanumeric(s_ACCTFILE_STATUS, 0, 1, false), CS);
        acctfileStat2 = Cobol.text(Field.alphanumeric(s_ACCTFILE_STATUS, 1, 1, false), CS);
    }

    /** VBRC-REC1's bytes, its typed fields written into them first. */
    private Field pack_vbrcRec1() {
        Cobol.putText(Field.alphanumeric(s_VBRC_REC1, 11, 1, false), vb1AcctActiveStatus, CS);
        return vbrcRec1;
    }

    /** VBRC-REC1's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_vbrcRec1() {
        vb1AcctActiveStatus = Cobol.text(Field.alphanumeric(s_VBRC_REC1, 11, 1, false), CS);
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

    /** CODATECN-REC's bytes, its typed fields written into them first. */
    private Field pack_codatecnRec() {
        Cobol.putText(Field.alphanumeric(s_CODATECN_REC, 0, 1, false), codatecnType, CS);
        Cobol.putText(Field.alphanumeric(s_CODATECN_REC, 21, 1, false), codatecnOuttype, CS);
        Cobol.putText(Field.alphanumeric(s_CODATECN_REC, 42, 38, false), codatecnErrorMsg, CS);
        return codatecnRec;
    }

    /** CODATECN-REC's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_codatecnRec() {
        codatecnType = Cobol.text(Field.alphanumeric(s_CODATECN_REC, 0, 1, false), CS);
        codatecnOuttype = Cobol.text(Field.alphanumeric(s_CODATECN_REC, 21, 1, false), CS);
        codatecnErrorMsg = Cobol.text(Field.alphanumeric(s_CODATECN_REC, 42, 38, false), CS);
    }

    /** OUTFILE-STATUS's bytes, its typed fields written into them first. */
    private Field pack_outfileStatus() {
        Cobol.putText(Field.alphanumeric(s_OUTFILE_STATUS, 0, 1, false), outfileStat1, CS);
        Cobol.putText(Field.alphanumeric(s_OUTFILE_STATUS, 1, 1, false), outfileStat2, CS);
        return outfileStatus;
    }

    /** OUTFILE-STATUS's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_outfileStatus() {
        outfileStat1 = Cobol.text(Field.alphanumeric(s_OUTFILE_STATUS, 0, 1, false), CS);
        outfileStat2 = Cobol.text(Field.alphanumeric(s_OUTFILE_STATUS, 1, 1, false), CS);
    }

    /** ARRYFILE-STATUS's bytes, its typed fields written into them first. */
    private Field pack_arryfileStatus() {
        Cobol.putText(Field.alphanumeric(s_ARRYFILE_STATUS, 0, 1, false), arryfileStat1, CS);
        Cobol.putText(Field.alphanumeric(s_ARRYFILE_STATUS, 1, 1, false), arryfileStat2, CS);
        return arryfileStatus;
    }

    /** ARRYFILE-STATUS's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_arryfileStatus() {
        arryfileStat1 = Cobol.text(Field.alphanumeric(s_ARRYFILE_STATUS, 0, 1, false), CS);
        arryfileStat2 = Cobol.text(Field.alphanumeric(s_ARRYFILE_STATUS, 1, 1, false), CS);
    }

    /** VBRC-REC2's bytes, its typed fields written into them first. */
    private Field pack_vbrcRec2() {
        Cobol.putText(Field.alphanumeric(s_VBRC_REC2, 35, 4, false), vb2AcctReissueYyyy, CS);
        return vbrcRec2;
    }

    /** VBRC-REC2's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_vbrcRec2() {
        vb2AcctReissueYyyy = Cobol.text(Field.alphanumeric(s_VBRC_REC2, 35, 4, false), CS);
    }

    /** VBRCFILE-STATUS's bytes, its typed fields written into them first. */
    private Field pack_vbrcfileStatus() {
        Cobol.putText(Field.alphanumeric(s_VBRCFILE_STATUS, 0, 1, false), vbrcfileStat1, CS);
        Cobol.putText(Field.alphanumeric(s_VBRCFILE_STATUS, 1, 1, false), vbrcfileStat2, CS);
        return vbrcfileStatus;
    }

    /** VBRCFILE-STATUS's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_vbrcfileStatus() {
        vbrcfileStat1 = Cobol.text(Field.alphanumeric(s_VBRCFILE_STATUS, 0, 1, false), CS);
        vbrcfileStat2 = Cobol.text(Field.alphanumeric(s_VBRCFILE_STATUS, 1, 1, false), CS);
    }


    private static Long id_AccountRecord(byte[] rec) {
        Storage s = Storage.of(rec);
        return Cobol.num(Field.zoned(s, 0, 11, 0, false, false, false), CS).longValue();
    }

    private DetFiles.DetFile ACCTFILE_FILE;
    private DetFiles.DetFile OUT_FILE;
    private DetFiles.DetFile ARRY_FILE;
    private DetFiles.DetFile VBRC_FILE;

    private final AccountRecordRepository accountRecordRepository;
    private final DatasetResolver datasets;
    private final CobolFiles files;
    private final MainframeClock clock;

    public Cbact01cService(AccountRecordRepository accountRecordRepository, DatasetResolver datasets, CobolFiles files, MainframeClock clock) {
        this.accountRecordRepository = accountRecordRepository;
        this.datasets = datasets;
        this.files = files;
        this.clock = clock;
    }

    /** WORKING-STORAGE (and every storage) as its VALUE clauses set it: each entry point starts from here. */
    private void initialState() {
        System.arraycopy(IMAGE_s_FD_ACCTFILE_REC, 0, s_FD_ACCTFILE_REC.bytes, 0, IMAGE_s_FD_ACCTFILE_REC.length);
        System.arraycopy(IMAGE_s_OUT_ACCT_REC, 0, s_OUT_ACCT_REC.bytes, 0, IMAGE_s_OUT_ACCT_REC.length);
        System.arraycopy(IMAGE_s_ARR_ARRAY_REC, 0, s_ARR_ARRAY_REC.bytes, 0, IMAGE_s_ARR_ARRAY_REC.length);
        System.arraycopy(IMAGE_s_VBR_REC, 0, s_VBR_REC.bytes, 0, IMAGE_s_VBR_REC.length);
        System.arraycopy(IMAGE_s_ACCOUNT_RECORD, 0, s_ACCOUNT_RECORD.bytes, 0, IMAGE_s_ACCOUNT_RECORD.length);
        System.arraycopy(IMAGE_s_CODATECN_REC, 0, s_CODATECN_REC.bytes, 0, IMAGE_s_CODATECN_REC.length);
        System.arraycopy(IMAGE_s_ACCTFILE_STATUS, 0, s_ACCTFILE_STATUS.bytes, 0, IMAGE_s_ACCTFILE_STATUS.length);
        System.arraycopy(IMAGE_s_OUTFILE_STATUS, 0, s_OUTFILE_STATUS.bytes, 0, IMAGE_s_OUTFILE_STATUS.length);
        System.arraycopy(IMAGE_s_ARRYFILE_STATUS, 0, s_ARRYFILE_STATUS.bytes, 0, IMAGE_s_ARRYFILE_STATUS.length);
        System.arraycopy(IMAGE_s_VBRCFILE_STATUS, 0, s_VBRCFILE_STATUS.bytes, 0, IMAGE_s_VBRCFILE_STATUS.length);
        System.arraycopy(IMAGE_s_IO_STATUS, 0, s_IO_STATUS.bytes, 0, IMAGE_s_IO_STATUS.length);
        System.arraycopy(IMAGE_s_TWO_BYTES_BINARY, 0, s_TWO_BYTES_BINARY.bytes, 0, IMAGE_s_TWO_BYTES_BINARY.length);
        System.arraycopy(IMAGE_s_IO_STATUS_04, 0, s_IO_STATUS_04.bytes, 0, IMAGE_s_IO_STATUS_04.length);
        System.arraycopy(IMAGE_s_VBRC_REC1, 0, s_VBRC_REC1.bytes, 0, IMAGE_s_VBRC_REC1.length);
        System.arraycopy(IMAGE_s_VBRC_REC2, 0, s_VBRC_REC2.bytes, 0, IMAGE_s_VBRC_REC2.length);
        System.arraycopy(IMAGE_s_WS_ACCT_REISSUE_DATE, 0, s_WS_ACCT_REISSUE_DATE.bytes, 0, IMAGE_s_WS_ACCT_REISSUE_DATE.length);
        System.arraycopy(IMAGE_s_GG_RETURN_CODE, 0, s_GG_RETURN_CODE.bytes, 0, IMAGE_s_GG_RETURN_CODE.length);
        acctActiveStatus = " ";
        acctOpenDate = "          ";
        acctExpiraionDate = "          ";
        acctReissueDate = "          ";
        acctAddrZip = "          ";
        acctGroupId = "          ";
        codatecnType = " ";
        codatecnOuttype = " ";
        codatecnErrorMsg = "                                      ";
        acctfileStat1 = " ";
        acctfileStat2 = " ";
        outfileStat1 = " ";
        outfileStat2 = " ";
        arryfileStat1 = " ";
        arryfileStat2 = " ";
        vbrcfileStat1 = " ";
        vbrcfileStat2 = " ";
        ioStat1 = " ";
        ioStat2 = " ";
        applResult = 0L;
        endOfFile = "N";
        wsRecdLen = new BigDecimal("0");
        vb1AcctActiveStatus = " ";
        vb2AcctReissueYyyy = "    ";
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
            ACCTFILE_FILE = new DetFiles.Indexed<AccountRecord>(files, "ACCTFILE", s_FD_ACCTFILE_REC, 0, 300, 0, 11, accountRecordRepository::findAll, e -> e.toRecord(CS), b -> AccountRecord.fromRecord(b, CS), accountRecordRepository::save, CS).withFindById(rec -> accountRecordRepository.findById(id_AccountRecord(rec)));
            OUT_FILE = new DetFiles.Sequential(files, "OUTFILE", () -> datasets.path(dd(dds, "OUTFILE")), s_OUT_ACCT_REC, 0, 107);
            ARRY_FILE = new DetFiles.Sequential(files, "ARRYFILE", () -> datasets.path(dd(dds, "ARRYFILE")), s_ARR_ARRAY_REC, 0, 110);
            VBRC_FILE = new DetFiles.VarSequential(files, "VBRCFILE", () -> datasets.path(dd(dds, "VBRCFILE")), s_VBR_REC, 0, 10, 80);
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
        p1000AcctfileGetNext();
        p1100DisplayAcctRecord(acctActiveStatus, acctOpenDate, acctExpiraionDate, acctReissueDate);
        p1300PopulAcctRecord();
        p1350WriteAcctRecord();
        p1400PopulArrayRecord();
        p1450WriteArryRecord();
        p1500PopulVbrcRecord();
        p1550WriteVb1Record();
        p1575WriteVb2Record();
        p0000AcctfileOpen();
        p2000OutfileOpen();
        p3000ArrfileOpen();
        p4000VbrfileOpen();
        p9000AcctfileClose();
        p9999AbendProgram();
        p9910DisplayIoStatus(ioStat1, ioStat2);
    }

    /** (MAIN). */
    private void main() {
        // DISPLAY 'START OF EXECUTION OF PROGRAM CBACT01C'
        Sysout.display("START OF EXECUTION OF PROGRAM CBACT01C");
        // PERFORM 0000-ACCTFILE-OPEN
        p0000AcctfileOpen();
        // PERFORM 2000-OUTFILE-OPEN
        p2000OutfileOpen();
        // PERFORM 3000-ARRFILE-OPEN
        p3000ArrfileOpen();
        // PERFORM 4000-VBRFILE-OPEN
        p4000VbrfileOpen();
        // PERFORM UNTIL END-OF-FILE = 'Y'
        while (!(endOfFile.equals("Y"))) {
            // IF END-OF-FILE = 'N'
            if (endOfFile.equals("N")) {
                // PERFORM 1000-ACCTFILE-GET-NEXT
                p1000AcctfileGetNext();
                // IF END-OF-FILE = 'N'
                if (endOfFile.equals("N")) {
                    // DISPLAY ACCOUNT-RECORD
                    pack_accountRecord();
                    Sysout.display(Cobol.displayText(accountRecord, CS));
                    unpack_accountRecord();
                }
            }
        }
        // PERFORM 9000-ACCTFILE-CLOSE
        p9000AcctfileClose();
        // DISPLAY 'END OF EXECUTION OF PROGRAM CBACT01C'
        Sysout.display("END OF EXECUTION OF PROGRAM CBACT01C");
        // GOBACK
        if (true) throw new Goback();
    }

    /** 1000-ACCTFILE-GET-NEXT. */
    private void p1000AcctfileGetNext() {
        // READ ACCTFILE-FILE INTO ACCOUNT-RECORD
        pack_acctfileStatus();
        pack_accountRecord();
        String st1 = ACCTFILE_FILE.readNext();
        Cobol.move(st1, acctfileStatus, CS);
        if (st1.startsWith("0")) {
            Cobol.move(fdAcctfileRec, accountRecord, CS);
        }
        unpack_acctfileStatus();
        unpack_accountRecord();
        // IF ACCTFILE-STATUS = '00'
        if (Cobol.compare(pack_acctfileStatus(), "00", CS) == 0) {
            // MOVE 0 TO APPL-RESULT
            applResult = 0L;
            // INITIALIZE ARR-ARRAY-REC
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(arrArrayRec.storage(), arrArrayRec.offset() + 0, 11, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(arrArrayRec.storage(), arrArrayRec.offset() + 11, 12, 2, true, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.packed(arrArrayRec.storage(), arrArrayRec.offset() + 23, 12, 2, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(arrArrayRec.storage(), arrArrayRec.offset() + 30, 12, 2, true, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.packed(arrArrayRec.storage(), arrArrayRec.offset() + 42, 12, 2, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(arrArrayRec.storage(), arrArrayRec.offset() + 49, 12, 2, true, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.packed(arrArrayRec.storage(), arrArrayRec.offset() + 61, 12, 2, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(arrArrayRec.storage(), arrArrayRec.offset() + 68, 12, 2, true, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.packed(arrArrayRec.storage(), arrArrayRec.offset() + 80, 12, 2, true), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(arrArrayRec.storage(), arrArrayRec.offset() + 87, 12, 2, true, false, false), CS);
            Cobol.moveFigurative(Figurative.ZEROS, Field.packed(arrArrayRec.storage(), arrArrayRec.offset() + 99, 12, 2, true), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(arrArrayRec.storage(), arrArrayRec.offset() + 106, 4, false), CS);
            // PERFORM 1100-DISPLAY-ACCT-RECORD
            p1100DisplayAcctRecord(acctActiveStatus, acctOpenDate, acctExpiraionDate, acctReissueDate);
            // PERFORM 1300-POPUL-ACCT-RECORD
            p1300PopulAcctRecord();
            // PERFORM 1350-WRITE-ACCT-RECORD
            p1350WriteAcctRecord();
            // PERFORM 1400-POPUL-ARRAY-RECORD
            p1400PopulArrayRecord();
            // PERFORM 1450-WRITE-ARRY-RECORD
            p1450WriteArryRecord();
            // INITIALIZE VBRC-REC1
            pack_vbrcRec1();
            Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(vbrcRec1.storage(), vbrcRec1.offset() + 0, 11, 0, false, false, false), CS);
            Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(vbrcRec1.storage(), vbrcRec1.offset() + 11, 1, false), CS);
            unpack_vbrcRec1();
            // PERFORM 1500-POPUL-VBRC-RECORD
            p1500PopulVbrcRecord();
            // PERFORM 1550-WRITE-VB1-RECORD
            p1550WriteVb1Record();
            // PERFORM 1575-WRITE-VB2-RECORD
            p1575WriteVb2Record();
        } else {
            // ELSE IF ACCTFILE-STATUS = '10'
            if (Cobol.compare(pack_acctfileStatus(), "10", CS) == 0) {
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
                // DISPLAY 'ERROR READING ACCOUNT FILE'
                Sysout.display("ERROR READING ACCOUNT FILE");
                // MOVE ACCTFILE-STATUS TO IO-STATUS
                pack_ioStatus();
                pack_acctfileStatus();
                Cobol.move(acctfileStatus, ioStatus, CS);
                unpack_ioStatus();
                // PERFORM 9910-DISPLAY-IO-STATUS
                p9910DisplayIoStatus(ioStat1, ioStat2);
                // PERFORM 9999-ABEND-PROGRAM
                p9999AbendProgram();
            }
        }
        // EXIT
    }

    /** 1100-DISPLAY-ACCT-RECORD. */
    private void p1100DisplayAcctRecord(String acctActiveStatus, String acctOpenDate, String acctExpiraionDate, String acctReissueDate) {
        // DISPLAY 'ACCT-ID :' ACCT-ID
        Sysout.display("ACCT-ID                 :", Cobol.displayText(acctId, CS));
        // DISPLAY 'ACCT-ACTIVE-STATUS :' ACCT-ACTIVE-STATUS
        Sysout.display("ACCT-ACTIVE-STATUS      :", acctActiveStatus);
        // DISPLAY 'ACCT-CURR-BAL :' ACCT-CURR-BAL
        Sysout.display("ACCT-CURR-BAL           :", Cobol.displayText(acctCurrBal, CS));
        // DISPLAY 'ACCT-CREDIT-LIMIT :' ACCT-CREDIT-LIMIT
        Sysout.display("ACCT-CREDIT-LIMIT       :", Cobol.displayText(acctCreditLimit, CS));
        // DISPLAY 'ACCT-CASH-CREDIT-LIMIT :' ACCT-CASH-CREDIT-LIMIT
        Sysout.display("ACCT-CASH-CREDIT-LIMIT  :", Cobol.displayText(acctCashCreditLimit, CS));
        // DISPLAY 'ACCT-OPEN-DATE :' ACCT-OPEN-DATE
        Sysout.display("ACCT-OPEN-DATE          :", acctOpenDate);
        // DISPLAY 'ACCT-EXPIRAION-DATE :' ACCT-EXPIRAION-DATE
        Sysout.display("ACCT-EXPIRAION-DATE     :", acctExpiraionDate);
        // DISPLAY 'ACCT-REISSUE-DATE :' ACCT-REISSUE-DATE
        Sysout.display("ACCT-REISSUE-DATE       :", acctReissueDate);
        // DISPLAY 'ACCT-CURR-CYC-CREDIT :' ACCT-CURR-CYC-CREDIT
        Sysout.display("ACCT-CURR-CYC-CREDIT    :", Cobol.displayText(acctCurrCycCredit, CS));
        // DISPLAY 'ACCT-CURR-CYC-DEBIT :' ACCT-CURR-CYC-DEBIT
        Sysout.display("ACCT-CURR-CYC-DEBIT     :", Cobol.displayText(acctCurrCycDebit, CS));
        // DISPLAY 'ACCT-GROUP-ID :' ACCT-GROUP-ID
        Sysout.display("ACCT-GROUP-ID           :", acctGroupId);
        // DISPLAY '-------------------------------------------------'
        Sysout.display("-------------------------------------------------");
        // EXIT
    }

    /** 1300-POPUL-ACCT-RECORD. */
    private void p1300PopulAcctRecord() {
        // MOVE ACCT-ID TO OUT-ACCT-ID
        Cobol.move(acctId, outAcctId, CS);
        // MOVE ACCT-ACTIVE-STATUS TO OUT-ACCT-ACTIVE-STATUS
        Cobol.move(acctActiveStatus, outAcctActiveStatus, CS);
        // MOVE ACCT-CURR-BAL TO OUT-ACCT-CURR-BAL
        Cobol.move(acctCurrBal, outAcctCurrBal, CS);
        // MOVE ACCT-CREDIT-LIMIT TO OUT-ACCT-CREDIT-LIMIT
        Cobol.move(acctCreditLimit, outAcctCreditLimit, CS);
        // MOVE ACCT-CASH-CREDIT-LIMIT TO OUT-ACCT-CASH-CREDIT-LIMIT
        Cobol.move(acctCashCreditLimit, outAcctCashCreditLimit, CS);
        // MOVE ACCT-OPEN-DATE TO OUT-ACCT-OPEN-DATE
        Cobol.move(acctOpenDate, outAcctOpenDate, CS);
        // MOVE ACCT-EXPIRAION-DATE TO OUT-ACCT-EXPIRAION-DATE
        Cobol.move(acctExpiraionDate, outAcctExpiraionDate, CS);
        // MOVE ACCT-REISSUE-DATE TO CODATECN-INP-DATE WS-REISSUE-DATE
        Cobol.move(acctReissueDate, codatecnInpDate, CS);
        Cobol.move(acctReissueDate, wsReissueDate, CS);
        // MOVE '2' TO CODATECN-TYPE
        codatecnType = "2";
        // MOVE '2' TO CODATECN-OUTTYPE
        codatecnOuttype = "2";
        // CALL 'COBDATFT' USING CODATECN-REC
        pack_codatecnRec();
        com.gitgalaxy.modernized.cobolrt.le.Cobdatft.call(codatecnRec);
        unpack_codatecnRec();
        // MOVE CODATECN-0UT-DATE TO OUT-ACCT-REISSUE-DATE
        Cobol.move(codatecn0utDate, outAcctReissueDate, CS);
        // MOVE ACCT-CURR-CYC-CREDIT TO OUT-ACCT-CURR-CYC-CREDIT
        Cobol.move(acctCurrCycCredit, outAcctCurrCycCredit, CS);
        // IF ACCT-CURR-CYC-DEBIT EQUAL TO ZERO
        if (Cobol.cmpNum(acctCurrCycDebit, CS).compareTo(BigDecimal.ZERO) == 0) {
            // MOVE 2525.00 TO OUT-ACCT-CURR-CYC-DEBIT
            Cobol.move(D2525_00, outAcctCurrCycDebit, CS);
        }
        // MOVE ACCT-GROUP-ID TO OUT-ACCT-GROUP-ID
        Cobol.move(acctGroupId, outAcctGroupId, CS);
        // EXIT
    }

    /** 1350-WRITE-ACCT-RECORD. */
    private void p1350WriteAcctRecord() {
        // WRITE OUT-ACCT-REC
        pack_outfileStatus();
        String st2 = OUT_FILE.write(107);
        Cobol.move(st2, outfileStatus, CS);
        unpack_outfileStatus();
        // IF OUTFILE-STATUS NOT = '00' AND OUTFILE-STATUS NOT = '10'
        if ((!(Cobol.compare(pack_outfileStatus(), "00", CS) == 0) && !(Cobol.compare(pack_outfileStatus(), "10", CS) == 0))) {
            // DISPLAY 'ACCOUNT FILE WRITE STATUS IS:' OUTFILE-STATUS
            pack_outfileStatus();
            Sysout.display("ACCOUNT FILE WRITE STATUS IS:", Cobol.displayText(outfileStatus, CS));
            unpack_outfileStatus();
            // MOVE OUTFILE-STATUS TO IO-STATUS
            pack_ioStatus();
            pack_outfileStatus();
            Cobol.move(outfileStatus, ioStatus, CS);
            unpack_ioStatus();
            // PERFORM 9910-DISPLAY-IO-STATUS
            p9910DisplayIoStatus(ioStat1, ioStat2);
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // EXIT
    }

    /** 1400-POPUL-ARRAY-RECORD. */
    private void p1400PopulArrayRecord() {
        // MOVE ACCT-ID TO ARR-ACCT-ID
        Cobol.move(acctId, arrAcctId, CS);
        // MOVE ACCT-CURR-BAL TO ARR-ACCT-CURR-BAL(1)
        Cobol.move(acctCurrBal, arrAcctCurrBal.at(1, 19), CS);
        // MOVE 1005.00 TO ARR-ACCT-CURR-CYC-DEBIT(1)
        Cobol.move(D1005_00, arrAcctCurrCycDebit.at(1, 19), CS);
        // MOVE ACCT-CURR-BAL TO ARR-ACCT-CURR-BAL(2)
        Cobol.move(acctCurrBal, arrAcctCurrBal.at(2, 19), CS);
        // MOVE 1525.00 TO ARR-ACCT-CURR-CYC-DEBIT(2)
        Cobol.move(D1525_00, arrAcctCurrCycDebit.at(2, 19), CS);
        // MOVE -1025.00 TO ARR-ACCT-CURR-BAL(3)
        Cobol.move(DM1025_00, arrAcctCurrBal.at(3, 19), CS);
        // MOVE -2500.00 TO ARR-ACCT-CURR-CYC-DEBIT(3)
        Cobol.move(DM2500_00, arrAcctCurrCycDebit.at(3, 19), CS);
        // EXIT
    }

    /** 1450-WRITE-ARRY-RECORD. */
    private void p1450WriteArryRecord() {
        // WRITE ARR-ARRAY-REC
        pack_arryfileStatus();
        String st3 = ARRY_FILE.write(110);
        Cobol.move(st3, arryfileStatus, CS);
        unpack_arryfileStatus();
        // IF ARRYFILE-STATUS NOT = '00' AND ARRYFILE-STATUS NOT = '10'
        if ((!(Cobol.compare(pack_arryfileStatus(), "00", CS) == 0) && !(Cobol.compare(pack_arryfileStatus(), "10", CS) == 0))) {
            // DISPLAY 'ACCOUNT FILE WRITE STATUS IS:' ARRYFILE-STATUS
            pack_arryfileStatus();
            Sysout.display("ACCOUNT FILE WRITE STATUS IS:", Cobol.displayText(arryfileStatus, CS));
            unpack_arryfileStatus();
            // MOVE ARRYFILE-STATUS TO IO-STATUS
            pack_ioStatus();
            pack_arryfileStatus();
            Cobol.move(arryfileStatus, ioStatus, CS);
            unpack_ioStatus();
            // PERFORM 9910-DISPLAY-IO-STATUS
            p9910DisplayIoStatus(ioStat1, ioStat2);
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // EXIT
    }

    /** 1500-POPUL-VBRC-RECORD. */
    private void p1500PopulVbrcRecord() {
        // MOVE ACCT-ID TO VB1-ACCT-ID VB2-ACCT-ID
        Cobol.move(acctId, vb1AcctId, CS);
        Cobol.move(acctId, vb2AcctId, CS);
        // MOVE ACCT-ACTIVE-STATUS TO VB1-ACCT-ACTIVE-STATUS
        vb1AcctActiveStatus = acctActiveStatus;
        // MOVE ACCT-CURR-BAL TO VB2-ACCT-CURR-BAL
        Cobol.move(acctCurrBal, vb2AcctCurrBal, CS);
        // MOVE ACCT-CREDIT-LIMIT TO VB2-ACCT-CREDIT-LIMIT
        Cobol.move(acctCreditLimit, vb2AcctCreditLimit, CS);
        // MOVE WS-ACCT-REISSUE-YYYY TO VB2-ACCT-REISSUE-YYYY
        vb2AcctReissueYyyy = Cobol.moveText(wsAcctReissueYyyy, 4, CS);
        // DISPLAY 'VBRC-REC1:' VBRC-REC1
        pack_vbrcRec1();
        Sysout.display("VBRC-REC1:", Cobol.displayText(vbrcRec1, CS));
        unpack_vbrcRec1();
        // DISPLAY 'VBRC-REC2:' VBRC-REC2
        pack_vbrcRec2();
        Sysout.display("VBRC-REC2:", Cobol.displayText(vbrcRec2, CS));
        unpack_vbrcRec2();
        // EXIT
    }

    /** 1550-WRITE-VB1-RECORD. */
    private void p1550WriteVb1Record() {
        // MOVE 12 TO WS-RECD-LEN
        wsRecdLen = Cobol.zoned(D12, 4, 0, false, false, CS);
        // MOVE VBRC-REC1 TO VBR-REC(1:WS-RECD-LEN)
        pack_vbrcRec1();
        Cobol.move(vbrcRec1, vbrRec.ref(1, Integer.valueOf(wsRecdLen.intValue())), CS);
        // WRITE VBR-REC
        pack_vbrcfileStatus();
        String st4 = VBRC_FILE.write(wsRecdLen.intValue());
        Cobol.move(st4, vbrcfileStatus, CS);
        unpack_vbrcfileStatus();
        // IF VBRCFILE-STATUS NOT = '00' AND VBRCFILE-STATUS NOT = '10'
        if ((!(Cobol.compare(pack_vbrcfileStatus(), "00", CS) == 0) && !(Cobol.compare(pack_vbrcfileStatus(), "10", CS) == 0))) {
            // DISPLAY 'ACCOUNT FILE WRITE STATUS IS:' VBRCFILE-STATUS
            pack_vbrcfileStatus();
            Sysout.display("ACCOUNT FILE WRITE STATUS IS:", Cobol.displayText(vbrcfileStatus, CS));
            unpack_vbrcfileStatus();
            // MOVE VBRCFILE-STATUS TO IO-STATUS
            pack_ioStatus();
            pack_vbrcfileStatus();
            Cobol.move(vbrcfileStatus, ioStatus, CS);
            unpack_ioStatus();
            // PERFORM 9910-DISPLAY-IO-STATUS
            p9910DisplayIoStatus(ioStat1, ioStat2);
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // EXIT
    }

    /** 1575-WRITE-VB2-RECORD. */
    private void p1575WriteVb2Record() {
        // MOVE 39 TO WS-RECD-LEN
        wsRecdLen = Cobol.zoned(D39, 4, 0, false, false, CS);
        // MOVE VBRC-REC2 TO VBR-REC(1:WS-RECD-LEN)
        pack_vbrcRec2();
        Cobol.move(vbrcRec2, vbrRec.ref(1, Integer.valueOf(wsRecdLen.intValue())), CS);
        // WRITE VBR-REC
        pack_vbrcfileStatus();
        String st5 = VBRC_FILE.write(wsRecdLen.intValue());
        Cobol.move(st5, vbrcfileStatus, CS);
        unpack_vbrcfileStatus();
        // IF VBRCFILE-STATUS NOT = '00' AND VBRCFILE-STATUS NOT = '10'
        if ((!(Cobol.compare(pack_vbrcfileStatus(), "00", CS) == 0) && !(Cobol.compare(pack_vbrcfileStatus(), "10", CS) == 0))) {
            // DISPLAY 'ACCOUNT FILE WRITE STATUS IS:' VBRCFILE-STATUS
            pack_vbrcfileStatus();
            Sysout.display("ACCOUNT FILE WRITE STATUS IS:", Cobol.displayText(vbrcfileStatus, CS));
            unpack_vbrcfileStatus();
            // MOVE VBRCFILE-STATUS TO IO-STATUS
            pack_ioStatus();
            pack_vbrcfileStatus();
            Cobol.move(vbrcfileStatus, ioStatus, CS);
            unpack_ioStatus();
            // PERFORM 9910-DISPLAY-IO-STATUS
            p9910DisplayIoStatus(ioStat1, ioStat2);
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // EXIT
    }

    /** 0000-ACCTFILE-OPEN. */
    private void p0000AcctfileOpen() {
        // MOVE 8 TO APPL-RESULT
        applResult = 8L;
        // OPEN INPUT ACCTFILE-FILE
        pack_acctfileStatus();
        String st6 = ACCTFILE_FILE.open("INPUT");
        Cobol.move(st6, acctfileStatus, CS);
        unpack_acctfileStatus();
        // IF ACCTFILE-STATUS = '00'
        if (Cobol.compare(pack_acctfileStatus(), "00", CS) == 0) {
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
            // DISPLAY 'ERROR OPENING ACCTFILE'
            Sysout.display("ERROR OPENING ACCTFILE");
            // MOVE ACCTFILE-STATUS TO IO-STATUS
            pack_ioStatus();
            pack_acctfileStatus();
            Cobol.move(acctfileStatus, ioStatus, CS);
            unpack_ioStatus();
            // PERFORM 9910-DISPLAY-IO-STATUS
            p9910DisplayIoStatus(ioStat1, ioStat2);
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // EXIT
    }

    /** 2000-OUTFILE-OPEN. */
    private void p2000OutfileOpen() {
        // MOVE 8 TO APPL-RESULT
        applResult = 8L;
        // OPEN OUTPUT OUT-FILE
        pack_outfileStatus();
        String st7 = OUT_FILE.open("OUTPUT");
        Cobol.move(st7, outfileStatus, CS);
        unpack_outfileStatus();
        // IF OUTFILE-STATUS = '00'
        if (Cobol.compare(pack_outfileStatus(), "00", CS) == 0) {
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
            // DISPLAY 'ERROR OPENING OUTFILE' OUTFILE-STATUS
            pack_outfileStatus();
            Sysout.display("ERROR OPENING OUTFILE", Cobol.displayText(outfileStatus, CS));
            unpack_outfileStatus();
            // MOVE OUTFILE-STATUS TO IO-STATUS
            pack_ioStatus();
            pack_outfileStatus();
            Cobol.move(outfileStatus, ioStatus, CS);
            unpack_ioStatus();
            // PERFORM 9910-DISPLAY-IO-STATUS
            p9910DisplayIoStatus(ioStat1, ioStat2);
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // EXIT
    }

    /** 3000-ARRFILE-OPEN. */
    private void p3000ArrfileOpen() {
        // MOVE 8 TO APPL-RESULT
        applResult = 8L;
        // OPEN OUTPUT ARRY-FILE
        pack_arryfileStatus();
        String st8 = ARRY_FILE.open("OUTPUT");
        Cobol.move(st8, arryfileStatus, CS);
        unpack_arryfileStatus();
        // IF ARRYFILE-STATUS = '00'
        if (Cobol.compare(pack_arryfileStatus(), "00", CS) == 0) {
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
            // DISPLAY 'ERROR OPENING ARRAYFILE' ARRYFILE-STATUS
            pack_arryfileStatus();
            Sysout.display("ERROR OPENING ARRAYFILE", Cobol.displayText(arryfileStatus, CS));
            unpack_arryfileStatus();
            // MOVE ARRYFILE-STATUS TO IO-STATUS
            pack_ioStatus();
            pack_arryfileStatus();
            Cobol.move(arryfileStatus, ioStatus, CS);
            unpack_ioStatus();
            // PERFORM 9910-DISPLAY-IO-STATUS
            p9910DisplayIoStatus(ioStat1, ioStat2);
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // EXIT
    }

    /** 4000-VBRFILE-OPEN. */
    private void p4000VbrfileOpen() {
        // MOVE 8 TO APPL-RESULT
        applResult = 8L;
        // OPEN OUTPUT VBRC-FILE
        pack_vbrcfileStatus();
        String st9 = VBRC_FILE.open("OUTPUT");
        Cobol.move(st9, vbrcfileStatus, CS);
        unpack_vbrcfileStatus();
        // IF VBRCFILE-STATUS = '00'
        if (Cobol.compare(pack_vbrcfileStatus(), "00", CS) == 0) {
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
            // DISPLAY 'ERROR OPENING VBRC FILE' VBRCFILE-STATUS
            pack_vbrcfileStatus();
            Sysout.display("ERROR OPENING VBRC FILE", Cobol.displayText(vbrcfileStatus, CS));
            unpack_vbrcfileStatus();
            // MOVE VBRCFILE-STATUS TO IO-STATUS
            pack_ioStatus();
            pack_vbrcfileStatus();
            Cobol.move(vbrcfileStatus, ioStatus, CS);
            unpack_ioStatus();
            // PERFORM 9910-DISPLAY-IO-STATUS
            p9910DisplayIoStatus(ioStat1, ioStat2);
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // EXIT
    }

    /** 9000-ACCTFILE-CLOSE. */
    private void p9000AcctfileClose() {
        // ADD 8 TO ZERO GIVING APPL-RESULT
        BigDecimal v10 = D8.add(BigDecimal.ZERO);
        applResult = Cobol.binary(v10, 9, true, false, CS);
        // CLOSE ACCTFILE-FILE
        pack_acctfileStatus();
        String st11 = ACCTFILE_FILE.close();
        Cobol.move(st11, acctfileStatus, CS);
        unpack_acctfileStatus();
        // IF ACCTFILE-STATUS = '00'
        if (Cobol.compare(pack_acctfileStatus(), "00", CS) == 0) {
            // SUBTRACT APPL-RESULT FROM APPL-RESULT
            BigDecimal t12 = BigDecimal.valueOf(applResult);
            applResult = Cobol.binary(BigDecimal.valueOf(applResult).subtract(t12), 9, true, false, CS);
        } else {
            // ADD 12 TO ZERO GIVING APPL-RESULT
            BigDecimal v14 = D12.add(BigDecimal.ZERO);
            applResult = Cobol.binary(v14, 9, true, false, CS);
        }
        // IF APPL-AOK
        if (isApplAok()) {
            // CONTINUE
        } else {
            // DISPLAY 'ERROR CLOSING ACCOUNT FILE'
            Sysout.display("ERROR CLOSING ACCOUNT FILE");
            // MOVE ACCTFILE-STATUS TO IO-STATUS
            pack_ioStatus();
            pack_acctfileStatus();
            Cobol.move(acctfileStatus, ioStatus, CS);
            unpack_ioStatus();
            // PERFORM 9910-DISPLAY-IO-STATUS
            p9910DisplayIoStatus(ioStat1, ioStat2);
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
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
