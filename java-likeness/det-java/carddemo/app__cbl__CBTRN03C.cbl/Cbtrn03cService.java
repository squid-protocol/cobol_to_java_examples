// gitgalaxy-det-port: COBOL CBTRN03C (CBTRN03C.cbl), translated by rule, statement for statement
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
import com.gitgalaxy.modernized.entity.vsam.CardXrefRecord;
import com.gitgalaxy.modernized.entity.vsam.FdTranCatRecord;
import com.gitgalaxy.modernized.entity.vsam.FdTrantypeRec;
import com.gitgalaxy.modernized.repository.vsam.CardXrefRecordRepository;
import com.gitgalaxy.modernized.repository.vsam.FdTranCatRecordRepository;
import com.gitgalaxy.modernized.repository.vsam.FdTrantypeRecRepository;
import java.math.BigDecimal;
import java.nio.charset.Charset;
import java.util.Base64;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * CBTRN03C: a deterministic port (gitgalaxy/tools/cobol_to_java/det). Storage is the program's own bytes;
 * each statement is the runtime's (cobolrt) rule for it; untranslated statements throw Hole.
 * Statements: 315, translated 315, holes 0.
 */
@Service
public class Cbtrn03cService extends DetProgram implements Cbtrn03cServicePort {

    private static final Charset CS = Cobol.recordCharset(CobolRecords.charset());
    public static final String COBOLRT_VERSION = "0.1.0";
    public static final CobolProfile PROFILE = new CobolProfile(CobolProfile.TruncMode.STD, CobolProfile.NumprocMode.NOPFD, CobolProfile.ArithMode.COMPAT, false, false, false, "IBM037", CobolProfile.ZonedataMode.PFD);
    private static final BigDecimal D0 = new BigDecimal("0");
    private static final BigDecimal D1 = new BigDecimal("1");
    private static final BigDecimal D8 = new BigDecimal("8");
    private static final BigDecimal D12 = new BigDecimal("12");

    private static final byte[] IMAGE_s_FD_TRANFILE_REC = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_FD_CARDXREF_REC = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_FD_TRANTYPE_REC = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_FD_TRAN_CAT_RECORD = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_FD_REPTFILE_REC = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_FD_DATEPARM_REC = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_TRAN_RECORD = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgMDAwMCAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMDAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_TRANFILE_STATUS = Base64.getDecoder().decode(String.join("",
            "ICA="));
    private static final byte[] IMAGE_s_CARD_XREF_RECORD = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgIDAwMDAwMDAwMDAwMDAwMDAwMDAwICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_CARDXREF_STATUS = Base64.getDecoder().decode(String.join("",
            "ICA="));
    private static final byte[] IMAGE_s_TRAN_TYPE_RECORD = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_TRANTYPE_STATUS = Base64.getDecoder().decode(String.join("",
            "ICA="));
    private static final byte[] IMAGE_s_TRAN_CAT_RECORD = Base64.getDecoder().decode(String.join("",
            "ICAwMDAwICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_TRANCATG_STATUS = Base64.getDecoder().decode(String.join("",
            "ICA="));
    private static final byte[] IMAGE_s_REPORT_NAME_HEADER = Base64.getDecoder().decode(String.join("",
            "REFMWVJFUFQgICAgICAgICAgICAgICAgICAgICAgICAgICAgICBEYWlseSBUcmFuc2FjdGlvbiBSZXBvcnQgICAgICAgICAgICAgICAgIERhdGUgUmFuZ2U6ICAgICAgICAgICAgdG8gICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_TRANSACTION_DETAIL_REPORT = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgIC0gICAgICAgICAgICAgICAgMDAwMC0gICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_TRANSACTION_HEADER_1 = Base64.getDecoder().decode(String.join("",
            "VHJhbnNhY3Rpb24gSUQgICBBY2NvdW50IElEICBUcmFuc2FjdGlvbiBUeXBlICAgVHJhbiBDYXRlZ29yeSAgICAgICAgICAgICAgICAgICAgICBUcmFuIFNvdXJjZSAgICAgICAgICAgIEFtb3VudCAg"));
    private static final byte[] IMAGE_s_REPORT_PAGE_TOTALS = Base64.getDecoder().decode(String.join("",
            "UGFnZSBUb3RhbCAuLi4uLi4uLi4uLi4uLi4uLi4uLi4uLi4uLi4uLi4uLi4uLi4uLi4uLi4uLi4uLi4uLi4uLi4uLi4uLi4uLi4uLi4uLi4uLi4uLi4uLi4uLi4uLi4uLiAgICAgICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_REPORT_ACCOUNT_TOTALS = Base64.getDecoder().decode(String.join("",
            "QWNjb3VudCBUb3RhbC4uLi4uLi4uLi4uLi4uLi4uLi4uLi4uLi4uLi4uLi4uLi4uLi4uLi4uLi4uLi4uLi4uLi4uLi4uLi4uLi4uLi4uLi4uLi4uLi4uLi4uLi4uLi4uLiAgICAgICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_REPORT_GRAND_TOTALS = Base64.getDecoder().decode(String.join("",
            "R3JhbmQgVG90YWwuLi4uLi4uLi4uLi4uLi4uLi4uLi4uLi4uLi4uLi4uLi4uLi4uLi4uLi4uLi4uLi4uLi4uLi4uLi4uLi4uLi4uLi4uLi4uLi4uLi4uLi4uLi4uLi4uLiAgICAgICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_TRANREPT_STATUS = Base64.getDecoder().decode(String.join("",
            "ICA="));
    private static final byte[] IMAGE_s_DATEPARM_STATUS = Base64.getDecoder().decode(String.join("",
            "ICA="));
    private static final byte[] IMAGE_s_WS_DATEPARM_RECORD = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_WS_REPORT_VARS = Base64.getDecoder().decode(String.join("",
            "WQAAAAAPAg8gICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgMDAwMDAwMDAwMHswMDAwMDAwMDAwezAwMDAwMDAwMDB7ICAgICAgICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_IO_STATUS = Base64.getDecoder().decode(String.join("",
            "ICA="));
    private static final byte[] IMAGE_s_TWO_BYTES_BINARY = Base64.getDecoder().decode(String.join("",
            "AAA="));
    private static final byte[] IMAGE_s_IO_STATUS_04 = Base64.getDecoder().decode(String.join("",
            "MDAwMA=="));
    private static final byte[] IMAGE_s_GG_RETURN_CODE = Base64.getDecoder().decode(String.join("",
            "AAA="));
    private final Storage s_FD_TRANFILE_REC = new Storage(IMAGE_s_FD_TRANFILE_REC.length);
    private final Storage s_FD_CARDXREF_REC = new Storage(IMAGE_s_FD_CARDXREF_REC.length);
    private final Storage s_FD_TRANTYPE_REC = new Storage(IMAGE_s_FD_TRANTYPE_REC.length);
    private final Storage s_FD_TRAN_CAT_RECORD = new Storage(IMAGE_s_FD_TRAN_CAT_RECORD.length);
    private final Storage s_FD_REPTFILE_REC = new Storage(IMAGE_s_FD_REPTFILE_REC.length);
    private final Storage s_FD_DATEPARM_REC = new Storage(IMAGE_s_FD_DATEPARM_REC.length);
    private final Storage s_TRAN_RECORD = new Storage(IMAGE_s_TRAN_RECORD.length);
    private final Storage s_TRANFILE_STATUS = new Storage(IMAGE_s_TRANFILE_STATUS.length);
    private final Storage s_CARD_XREF_RECORD = new Storage(IMAGE_s_CARD_XREF_RECORD.length);
    private final Storage s_CARDXREF_STATUS = new Storage(IMAGE_s_CARDXREF_STATUS.length);
    private final Storage s_TRAN_TYPE_RECORD = new Storage(IMAGE_s_TRAN_TYPE_RECORD.length);
    private final Storage s_TRANTYPE_STATUS = new Storage(IMAGE_s_TRANTYPE_STATUS.length);
    private final Storage s_TRAN_CAT_RECORD = new Storage(IMAGE_s_TRAN_CAT_RECORD.length);
    private final Storage s_TRANCATG_STATUS = new Storage(IMAGE_s_TRANCATG_STATUS.length);
    private final Storage s_REPORT_NAME_HEADER = new Storage(IMAGE_s_REPORT_NAME_HEADER.length);
    private final Storage s_TRANSACTION_DETAIL_REPORT = new Storage(IMAGE_s_TRANSACTION_DETAIL_REPORT.length);
    private final Storage s_TRANSACTION_HEADER_1 = new Storage(IMAGE_s_TRANSACTION_HEADER_1.length);
    private final Storage s_REPORT_PAGE_TOTALS = new Storage(IMAGE_s_REPORT_PAGE_TOTALS.length);
    private final Storage s_REPORT_ACCOUNT_TOTALS = new Storage(IMAGE_s_REPORT_ACCOUNT_TOTALS.length);
    private final Storage s_REPORT_GRAND_TOTALS = new Storage(IMAGE_s_REPORT_GRAND_TOTALS.length);
    private final Storage s_TRANREPT_STATUS = new Storage(IMAGE_s_TRANREPT_STATUS.length);
    private final Storage s_DATEPARM_STATUS = new Storage(IMAGE_s_DATEPARM_STATUS.length);
    private final Storage s_WS_DATEPARM_RECORD = new Storage(IMAGE_s_WS_DATEPARM_RECORD.length);
    private final Storage s_WS_REPORT_VARS = new Storage(IMAGE_s_WS_REPORT_VARS.length);
    private final Storage s_IO_STATUS = new Storage(IMAGE_s_IO_STATUS.length);
    private final Storage s_TWO_BYTES_BINARY = new Storage(IMAGE_s_TWO_BYTES_BINARY.length);
    private final Storage s_IO_STATUS_04 = new Storage(IMAGE_s_IO_STATUS_04.length);
    private final Storage s_GG_RETURN_CODE = new Storage(IMAGE_s_GG_RETURN_CODE.length);

    private final Field fdTranfileRec = Field.group(s_FD_TRANFILE_REC, 0, 350);
    private final Field fdTransData = Field.alphanumeric(s_FD_TRANFILE_REC, 0, 304, false);
    private final Field fdTranProcTs = Field.alphanumeric(s_FD_TRANFILE_REC, 304, 26, false);
    private final Field fdFiller = Field.alphanumeric(s_FD_TRANFILE_REC, 330, 20, false);
    private final Field fdCardxrefRec = Field.group(s_FD_CARDXREF_REC, 0, 50);
    private final Field fdXrefCardNum = Field.alphanumeric(s_FD_CARDXREF_REC, 0, 16, false);
    private final Field fdXrefData = Field.alphanumeric(s_FD_CARDXREF_REC, 16, 34, false);
    private final Field fdTrantypeRec = Field.group(s_FD_TRANTYPE_REC, 0, 60);
    private final Field fdTranType = Field.alphanumeric(s_FD_TRANTYPE_REC, 0, 2, false);
    private final Field fdTranData = Field.alphanumeric(s_FD_TRANTYPE_REC, 2, 58, false);
    private final Field fdTranCatRecord = Field.group(s_FD_TRAN_CAT_RECORD, 0, 60);
    private final Field fdTranCatKey = Field.group(s_FD_TRAN_CAT_RECORD, 0, 6);
    private final Field fdTranTypeCd = Field.alphanumeric(s_FD_TRAN_CAT_RECORD, 0, 2, false);
    private final Field fdTranCatCd = Field.zoned(s_FD_TRAN_CAT_RECORD, 2, 4, 0, false, false, false);
    private final Field fdTranCatData = Field.alphanumeric(s_FD_TRAN_CAT_RECORD, 6, 54, false);
    private final Field fdReptfileRec = Field.alphanumeric(s_FD_REPTFILE_REC, 0, 133, false);
    private final Field fdDateparmRec = Field.alphanumeric(s_FD_DATEPARM_REC, 0, 80, false);
    private final Field tranRecord = Field.group(s_TRAN_RECORD, 0, 350);
    private final Field tranTypeCd = Field.alphanumeric(s_TRAN_RECORD, 16, 2, false);
    private final Field tranCatCd = Field.zoned(s_TRAN_RECORD, 18, 4, 0, false, false, false);
    private final Field tranAmt = Field.zoned(s_TRAN_RECORD, 132, 11, 2, true, false, false);
    private final Field tranMerchantId = Field.zoned(s_TRAN_RECORD, 143, 9, 0, false, false, false);
    private final Field tranProcTs = Field.alphanumeric(s_TRAN_RECORD, 304, 26, false);
    private final Field filler32 = Field.alphanumeric(s_TRAN_RECORD, 330, 20, false);
    private final Field tranfileStatus = Field.group(s_TRANFILE_STATUS, 0, 2);
    private final Field cardXrefRecord = Field.group(s_CARD_XREF_RECORD, 0, 50);
    private final Field xrefCardNum = Field.alphanumeric(s_CARD_XREF_RECORD, 0, 16, false);
    private final Field xrefCustId = Field.zoned(s_CARD_XREF_RECORD, 16, 9, 0, false, false, false);
    private final Field xrefAcctId = Field.zoned(s_CARD_XREF_RECORD, 25, 11, 0, false, false, false);
    private final Field filler40 = Field.alphanumeric(s_CARD_XREF_RECORD, 36, 14, false);
    private final Field cardxrefStatus = Field.group(s_CARDXREF_STATUS, 0, 2);
    private final Field cardxrefStat1 = Field.alphanumeric(s_CARDXREF_STATUS, 0, 1, false);
    private final Field cardxrefStat2 = Field.alphanumeric(s_CARDXREF_STATUS, 1, 1, false);
    private final Field tranTypeRecord = Field.group(s_TRAN_TYPE_RECORD, 0, 60);
    private final Field tranType = Field.alphanumeric(s_TRAN_TYPE_RECORD, 0, 2, false);
    private final Field tranTypeDesc = Field.alphanumeric(s_TRAN_TYPE_RECORD, 2, 50, false);
    private final Field filler47 = Field.alphanumeric(s_TRAN_TYPE_RECORD, 52, 8, false);
    private final Field trantypeStatus = Field.group(s_TRANTYPE_STATUS, 0, 2);
    private final Field trantypeStat1 = Field.alphanumeric(s_TRANTYPE_STATUS, 0, 1, false);
    private final Field trantypeStat2 = Field.alphanumeric(s_TRANTYPE_STATUS, 1, 1, false);
    private final Field tranCatRecord = Field.group(s_TRAN_CAT_RECORD, 0, 60);
    private final Field tranCatKey = Field.group(s_TRAN_CAT_RECORD, 0, 6);
    private final Field tranTypeCd2 = Field.alphanumeric(s_TRAN_CAT_RECORD, 0, 2, false);
    private final Field tranCatCd2 = Field.zoned(s_TRAN_CAT_RECORD, 2, 4, 0, false, false, false);
    private final Field tranCatTypeDesc = Field.alphanumeric(s_TRAN_CAT_RECORD, 6, 50, false);
    private final Field filler56 = Field.alphanumeric(s_TRAN_CAT_RECORD, 56, 4, false);
    private final Field trancatgStatus = Field.group(s_TRANCATG_STATUS, 0, 2);
    private final Field trancatgStat1 = Field.alphanumeric(s_TRANCATG_STATUS, 0, 1, false);
    private final Field trancatgStat2 = Field.alphanumeric(s_TRANCATG_STATUS, 1, 1, false);
    private final Field reportNameHeader = Field.group(s_REPORT_NAME_HEADER, 0, 115);
    private final Field filler65 = Field.alphanumeric(s_REPORT_NAME_HEADER, 101, 4, false);
    private final Field transactionDetailReport = Field.group(s_TRANSACTION_DETAIL_REPORT, 0, 114);
    private final Field filler69 = Field.alphanumeric(s_TRANSACTION_DETAIL_REPORT, 16, 1, false);
    private final Field filler71 = Field.alphanumeric(s_TRANSACTION_DETAIL_REPORT, 28, 1, false);
    private final Field filler73 = Field.alphanumeric(s_TRANSACTION_DETAIL_REPORT, 31, 1, false);
    private final Field filler75 = Field.alphanumeric(s_TRANSACTION_DETAIL_REPORT, 47, 1, false);
    private final Field tranReportCatCd = Field.zoned(s_TRANSACTION_DETAIL_REPORT, 48, 4, 0, false, false, false);
    private final Field filler77 = Field.alphanumeric(s_TRANSACTION_DETAIL_REPORT, 52, 1, false);
    private final Field filler79 = Field.alphanumeric(s_TRANSACTION_DETAIL_REPORT, 82, 1, false);
    private final Field filler81 = Field.alphanumeric(s_TRANSACTION_DETAIL_REPORT, 93, 4, false);
    private final Field tranReportAmt = Field.numericEdited(s_TRANSACTION_DETAIL_REPORT, 97, 15, "-ZZZ,ZZZ,ZZZ.ZZ", false);
    private final Field filler83 = Field.alphanumeric(s_TRANSACTION_DETAIL_REPORT, 112, 2, false);
    private final Field transactionHeader1 = Field.group(s_TRANSACTION_HEADER_1, 0, 114);
    private final Field filler85 = Field.alphanumeric(s_TRANSACTION_HEADER_1, 0, 17, false);
    private final Field filler86 = Field.alphanumeric(s_TRANSACTION_HEADER_1, 17, 12, false);
    private final Field filler87 = Field.alphanumeric(s_TRANSACTION_HEADER_1, 29, 19, false);
    private final Field filler88 = Field.alphanumeric(s_TRANSACTION_HEADER_1, 48, 35, false);
    private final Field filler89 = Field.alphanumeric(s_TRANSACTION_HEADER_1, 83, 14, false);
    private final Field filler90 = Field.alphanumeric(s_TRANSACTION_HEADER_1, 97, 1, false);
    private final Field filler91 = Field.alphanumeric(s_TRANSACTION_HEADER_1, 98, 16, false);
    private final Field reportPageTotals = Field.group(s_REPORT_PAGE_TOTALS, 0, 112);
    private final Field filler94 = Field.alphanumeric(s_REPORT_PAGE_TOTALS, 0, 11, false);
    private final Field filler95 = Field.alphanumeric(s_REPORT_PAGE_TOTALS, 11, 86, false);
    private final Field reptPageTotal = Field.numericEdited(s_REPORT_PAGE_TOTALS, 97, 15, "+ZZZ,ZZZ,ZZZ.ZZ", false);
    private final Field reportAccountTotals = Field.group(s_REPORT_ACCOUNT_TOTALS, 0, 112);
    private final Field filler98 = Field.alphanumeric(s_REPORT_ACCOUNT_TOTALS, 0, 13, false);
    private final Field filler99 = Field.alphanumeric(s_REPORT_ACCOUNT_TOTALS, 13, 84, false);
    private final Field reptAccountTotal = Field.numericEdited(s_REPORT_ACCOUNT_TOTALS, 97, 15, "+ZZZ,ZZZ,ZZZ.ZZ", false);
    private final Field reportGrandTotals = Field.group(s_REPORT_GRAND_TOTALS, 0, 112);
    private final Field filler102 = Field.alphanumeric(s_REPORT_GRAND_TOTALS, 0, 11, false);
    private final Field filler103 = Field.alphanumeric(s_REPORT_GRAND_TOTALS, 11, 86, false);
    private final Field reptGrandTotal = Field.numericEdited(s_REPORT_GRAND_TOTALS, 97, 15, "+ZZZ,ZZZ,ZZZ.ZZ", false);
    private final Field tranreptStatus = Field.group(s_TRANREPT_STATUS, 0, 2);
    private final Field dateparmStatus = Field.group(s_DATEPARM_STATUS, 0, 2);
    private final Field wsDateparmRecord = Field.group(s_WS_DATEPARM_RECORD, 0, 21);
    private final Field filler113 = Field.alphanumeric(s_WS_DATEPARM_RECORD, 10, 1, false);
    private final Field wsReportVars = Field.group(s_WS_REPORT_VARS, 0, 190);
    private final Field wsPageTotal = Field.zoned(s_WS_REPORT_VARS, 141, 11, 2, true, false, false);
    private final Field ioStatus = Field.group(s_IO_STATUS, 0, 2);
    private final Field twoBytesBinary = Field.binary(s_TWO_BYTES_BINARY, 0, 4, 0, false, false);
    private final Field twoBytesAlpha = Field.group(s_TWO_BYTES_BINARY, 0, 2);
    private final Field twoBytesLeft = Field.alphanumeric(s_TWO_BYTES_BINARY, 0, 1, false);
    private final Field twoBytesRight = Field.alphanumeric(s_TWO_BYTES_BINARY, 1, 1, false);
    private final Field ioStatus04 = Field.group(s_IO_STATUS_04, 0, 4);
    private final Field ioStatus0401 = Field.zoned(s_IO_STATUS_04, 0, 1, 0, false, false, false);
    private final Field ioStatus0403 = Field.zoned(s_IO_STATUS_04, 1, 3, 0, false, false, false);
    private final Field ggReturnCode = Field.binary(s_GG_RETURN_CODE, 0, 4, 0, true, false);
    private String tranId;  // TRAN-ID PIC X(16)
    private String tranSource;  // TRAN-SOURCE PIC X(10)
    private String tranDesc;  // TRAN-DESC PIC X(100)
    private String tranMerchantName;  // TRAN-MERCHANT-NAME PIC X(50)
    private String tranMerchantCity;  // TRAN-MERCHANT-CITY PIC X(50)
    private String tranMerchantZip;  // TRAN-MERCHANT-ZIP PIC X(10)
    private String tranCardNum;  // TRAN-CARD-NUM PIC X(16)
    private String tranOrigTs;  // TRAN-ORIG-TS PIC X(26)
    private String tranfileStat1;  // TRANFILE-STAT1 PIC X
    private String tranfileStat2;  // TRANFILE-STAT2 PIC X
    private String reptShortName;  // REPT-SHORT-NAME PIC X(38)
    private String reptLongName;  // REPT-LONG-NAME PIC X(41)
    private String reptDateHeader;  // REPT-DATE-HEADER PIC X(12)
    private String reptStartDate;  // REPT-START-DATE PIC X(10)
    private String reptEndDate;  // REPT-END-DATE PIC X(10)
    private String tranReportTransId;  // TRAN-REPORT-TRANS-ID PIC X(16)
    private String tranReportAccountId;  // TRAN-REPORT-ACCOUNT-ID PIC X(11)
    private String tranReportTypeCd;  // TRAN-REPORT-TYPE-CD PIC X(02)
    private String tranReportTypeDesc;  // TRAN-REPORT-TYPE-DESC PIC X(15)
    private String tranReportCatDesc;  // TRAN-REPORT-CAT-DESC PIC X(29)
    private String tranReportSource;  // TRAN-REPORT-SOURCE PIC X(10)
    private String transactionHeader2;  // TRANSACTION-HEADER-2 PIC X(133)
    private String reptfileStat1;  // REPTFILE-STAT1 PIC X
    private String reptfileStat2;  // REPTFILE-STAT2 PIC X
    private String dateparmStat1;  // DATEPARM-STAT1 PIC X
    private String dateparmStat2;  // DATEPARM-STAT2 PIC X
    private String wsStartDate;  // WS-START-DATE PIC X(10)
    private String wsEndDate;  // WS-END-DATE PIC X(10)
    private String wsFirstTime;  // WS-FIRST-TIME PIC X
    private BigDecimal wsLineCounter;  // WS-LINE-COUNTER PIC 9(09) PACKED
    private BigDecimal wsPageSize;  // WS-PAGE-SIZE PIC 9(03) PACKED
    private String wsBlankLine;  // WS-BLANK-LINE PIC X(133)
    private BigDecimal wsAccountTotal;  // WS-ACCOUNT-TOTAL PIC S9(09)V99 DISPLAY
    private BigDecimal wsGrandTotal;  // WS-GRAND-TOTAL PIC S9(09)V99 DISPLAY
    private String wsCurrCardNum;  // WS-CURR-CARD-NUM PIC X(16)
    private String ioStat1;  // IO-STAT1 PIC X
    private String ioStat2;  // IO-STAT2 PIC X
    private long applResult;  // APPL-RESULT PIC S9(9) BINARY
    private String endOfFile;  // END-OF-FILE PIC X(01)
    /** TRAN-RECORD's bytes, its typed fields written into them first. */
    private Field pack_tranRecord() {
        Cobol.putText(Field.alphanumeric(s_TRAN_RECORD, 0, 16, false), tranId, CS);
        Cobol.putText(Field.alphanumeric(s_TRAN_RECORD, 22, 10, false), tranSource, CS);
        Cobol.putText(Field.alphanumeric(s_TRAN_RECORD, 32, 100, false), tranDesc, CS);
        Cobol.putText(Field.alphanumeric(s_TRAN_RECORD, 152, 50, false), tranMerchantName, CS);
        Cobol.putText(Field.alphanumeric(s_TRAN_RECORD, 202, 50, false), tranMerchantCity, CS);
        Cobol.putText(Field.alphanumeric(s_TRAN_RECORD, 252, 10, false), tranMerchantZip, CS);
        Cobol.putText(Field.alphanumeric(s_TRAN_RECORD, 262, 16, false), tranCardNum, CS);
        Cobol.putText(Field.alphanumeric(s_TRAN_RECORD, 278, 26, false), tranOrigTs, CS);
        return tranRecord;
    }

    /** TRAN-RECORD's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_tranRecord() {
        tranId = Cobol.text(Field.alphanumeric(s_TRAN_RECORD, 0, 16, false), CS);
        tranSource = Cobol.text(Field.alphanumeric(s_TRAN_RECORD, 22, 10, false), CS);
        tranDesc = Cobol.text(Field.alphanumeric(s_TRAN_RECORD, 32, 100, false), CS);
        tranMerchantName = Cobol.text(Field.alphanumeric(s_TRAN_RECORD, 152, 50, false), CS);
        tranMerchantCity = Cobol.text(Field.alphanumeric(s_TRAN_RECORD, 202, 50, false), CS);
        tranMerchantZip = Cobol.text(Field.alphanumeric(s_TRAN_RECORD, 252, 10, false), CS);
        tranCardNum = Cobol.text(Field.alphanumeric(s_TRAN_RECORD, 262, 16, false), CS);
        tranOrigTs = Cobol.text(Field.alphanumeric(s_TRAN_RECORD, 278, 26, false), CS);
    }

    /** DATEPARM-STATUS's bytes, its typed fields written into them first. */
    private Field pack_dateparmStatus() {
        Cobol.putText(Field.alphanumeric(s_DATEPARM_STATUS, 0, 1, false), dateparmStat1, CS);
        Cobol.putText(Field.alphanumeric(s_DATEPARM_STATUS, 1, 1, false), dateparmStat2, CS);
        return dateparmStatus;
    }

    /** DATEPARM-STATUS's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_dateparmStatus() {
        dateparmStat1 = Cobol.text(Field.alphanumeric(s_DATEPARM_STATUS, 0, 1, false), CS);
        dateparmStat2 = Cobol.text(Field.alphanumeric(s_DATEPARM_STATUS, 1, 1, false), CS);
    }

    /** WS-DATEPARM-RECORD's bytes, its typed fields written into them first. */
    private Field pack_wsDateparmRecord() {
        Cobol.putText(Field.alphanumeric(s_WS_DATEPARM_RECORD, 0, 10, false), wsStartDate, CS);
        Cobol.putText(Field.alphanumeric(s_WS_DATEPARM_RECORD, 11, 10, false), wsEndDate, CS);
        return wsDateparmRecord;
    }

    /** WS-DATEPARM-RECORD's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_wsDateparmRecord() {
        wsStartDate = Cobol.text(Field.alphanumeric(s_WS_DATEPARM_RECORD, 0, 10, false), CS);
        wsEndDate = Cobol.text(Field.alphanumeric(s_WS_DATEPARM_RECORD, 11, 10, false), CS);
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

    /** REPORT-NAME-HEADER's bytes, its typed fields written into them first. */
    private Field pack_reportNameHeader() {
        Cobol.putText(Field.alphanumeric(s_REPORT_NAME_HEADER, 0, 38, false), reptShortName, CS);
        Cobol.putText(Field.alphanumeric(s_REPORT_NAME_HEADER, 38, 41, false), reptLongName, CS);
        Cobol.putText(Field.alphanumeric(s_REPORT_NAME_HEADER, 79, 12, false), reptDateHeader, CS);
        Cobol.putText(Field.alphanumeric(s_REPORT_NAME_HEADER, 91, 10, false), reptStartDate, CS);
        Cobol.putText(Field.alphanumeric(s_REPORT_NAME_HEADER, 105, 10, false), reptEndDate, CS);
        return reportNameHeader;
    }

    /** REPORT-NAME-HEADER's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_reportNameHeader() {
        reptShortName = Cobol.text(Field.alphanumeric(s_REPORT_NAME_HEADER, 0, 38, false), CS);
        reptLongName = Cobol.text(Field.alphanumeric(s_REPORT_NAME_HEADER, 38, 41, false), CS);
        reptDateHeader = Cobol.text(Field.alphanumeric(s_REPORT_NAME_HEADER, 79, 12, false), CS);
        reptStartDate = Cobol.text(Field.alphanumeric(s_REPORT_NAME_HEADER, 91, 10, false), CS);
        reptEndDate = Cobol.text(Field.alphanumeric(s_REPORT_NAME_HEADER, 105, 10, false), CS);
    }

    /** TRANREPT-STATUS's bytes, its typed fields written into them first. */
    private Field pack_tranreptStatus() {
        Cobol.putText(Field.alphanumeric(s_TRANREPT_STATUS, 0, 1, false), reptfileStat1, CS);
        Cobol.putText(Field.alphanumeric(s_TRANREPT_STATUS, 1, 1, false), reptfileStat2, CS);
        return tranreptStatus;
    }

    /** TRANREPT-STATUS's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_tranreptStatus() {
        reptfileStat1 = Cobol.text(Field.alphanumeric(s_TRANREPT_STATUS, 0, 1, false), CS);
        reptfileStat2 = Cobol.text(Field.alphanumeric(s_TRANREPT_STATUS, 1, 1, false), CS);
    }

    /** TRANSACTION-DETAIL-REPORT's bytes, its typed fields written into them first. */
    private Field pack_transactionDetailReport() {
        Cobol.putText(Field.alphanumeric(s_TRANSACTION_DETAIL_REPORT, 0, 16, false), tranReportTransId, CS);
        Cobol.putText(Field.alphanumeric(s_TRANSACTION_DETAIL_REPORT, 17, 11, false), tranReportAccountId, CS);
        Cobol.putText(Field.alphanumeric(s_TRANSACTION_DETAIL_REPORT, 29, 2, false), tranReportTypeCd, CS);
        Cobol.putText(Field.alphanumeric(s_TRANSACTION_DETAIL_REPORT, 32, 15, false), tranReportTypeDesc, CS);
        Cobol.putText(Field.alphanumeric(s_TRANSACTION_DETAIL_REPORT, 53, 29, false), tranReportCatDesc, CS);
        Cobol.putText(Field.alphanumeric(s_TRANSACTION_DETAIL_REPORT, 83, 10, false), tranReportSource, CS);
        return transactionDetailReport;
    }

    /** TRANSACTION-DETAIL-REPORT's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_transactionDetailReport() {
        tranReportTransId = Cobol.text(Field.alphanumeric(s_TRANSACTION_DETAIL_REPORT, 0, 16, false), CS);
        tranReportAccountId = Cobol.text(Field.alphanumeric(s_TRANSACTION_DETAIL_REPORT, 17, 11, false), CS);
        tranReportTypeCd = Cobol.text(Field.alphanumeric(s_TRANSACTION_DETAIL_REPORT, 29, 2, false), CS);
        tranReportTypeDesc = Cobol.text(Field.alphanumeric(s_TRANSACTION_DETAIL_REPORT, 32, 15, false), CS);
        tranReportCatDesc = Cobol.text(Field.alphanumeric(s_TRANSACTION_DETAIL_REPORT, 53, 29, false), CS);
        tranReportSource = Cobol.text(Field.alphanumeric(s_TRANSACTION_DETAIL_REPORT, 83, 10, false), CS);
    }


    private static String id_CardXrefRecord(byte[] rec) {
        Storage s = Storage.of(rec);
        return Cobol.text(Field.alphanumeric(s, 0, 16, false), CS);
    }

    private static String id_FdTrantypeRec(byte[] rec) {
        Storage s = Storage.of(rec);
        return Cobol.text(Field.alphanumeric(s, 0, 2, false), CS);
    }

    private static FdTranCatRecordKey id_FdTranCatRecord(byte[] rec) {
        Storage s = Storage.of(rec);
        FdTranCatRecordKey k = new FdTranCatRecordKey();
        k.setFdTranTypeCd(Cobol.text(Field.alphanumeric(s, 0, 2, false), CS));
        k.setFdTranCatCd(Cobol.num(Field.zoned(s, 2, 4, 0, false, false, false), CS).intValue());
        return k;
    }

    private DetFiles.DetFile TRANSACT_FILE;
    private DetFiles.DetFile XREF_FILE;
    private DetFiles.DetFile TRANTYPE_FILE;
    private DetFiles.DetFile TRANCATG_FILE;
    private DetFiles.DetFile REPORT_FILE;
    private DetFiles.DetFile DATE_PARMS_FILE;

    private final CardXrefRecordRepository cardXrefRecordRepository;
    private final FdTrantypeRecRepository fdTrantypeRecRepository;
    private final FdTranCatRecordRepository fdTranCatRecordRepository;
    private final DatasetResolver datasets;
    private final CobolFiles files;
    private final MainframeClock clock;

    public Cbtrn03cService(CardXrefRecordRepository cardXrefRecordRepository, FdTrantypeRecRepository fdTrantypeRecRepository, FdTranCatRecordRepository fdTranCatRecordRepository, DatasetResolver datasets, CobolFiles files, MainframeClock clock) {
        this.cardXrefRecordRepository = cardXrefRecordRepository;
        this.fdTrantypeRecRepository = fdTrantypeRecRepository;
        this.fdTranCatRecordRepository = fdTranCatRecordRepository;
        this.datasets = datasets;
        this.files = files;
        this.clock = clock;
    }

    /** WORKING-STORAGE (and every storage) as its VALUE clauses set it: each entry point starts from here. */
    private void initialState() {
        System.arraycopy(IMAGE_s_FD_TRANFILE_REC, 0, s_FD_TRANFILE_REC.bytes, 0, IMAGE_s_FD_TRANFILE_REC.length);
        System.arraycopy(IMAGE_s_FD_CARDXREF_REC, 0, s_FD_CARDXREF_REC.bytes, 0, IMAGE_s_FD_CARDXREF_REC.length);
        System.arraycopy(IMAGE_s_FD_TRANTYPE_REC, 0, s_FD_TRANTYPE_REC.bytes, 0, IMAGE_s_FD_TRANTYPE_REC.length);
        System.arraycopy(IMAGE_s_FD_TRAN_CAT_RECORD, 0, s_FD_TRAN_CAT_RECORD.bytes, 0, IMAGE_s_FD_TRAN_CAT_RECORD.length);
        System.arraycopy(IMAGE_s_FD_REPTFILE_REC, 0, s_FD_REPTFILE_REC.bytes, 0, IMAGE_s_FD_REPTFILE_REC.length);
        System.arraycopy(IMAGE_s_FD_DATEPARM_REC, 0, s_FD_DATEPARM_REC.bytes, 0, IMAGE_s_FD_DATEPARM_REC.length);
        System.arraycopy(IMAGE_s_TRAN_RECORD, 0, s_TRAN_RECORD.bytes, 0, IMAGE_s_TRAN_RECORD.length);
        System.arraycopy(IMAGE_s_TRANFILE_STATUS, 0, s_TRANFILE_STATUS.bytes, 0, IMAGE_s_TRANFILE_STATUS.length);
        System.arraycopy(IMAGE_s_CARD_XREF_RECORD, 0, s_CARD_XREF_RECORD.bytes, 0, IMAGE_s_CARD_XREF_RECORD.length);
        System.arraycopy(IMAGE_s_CARDXREF_STATUS, 0, s_CARDXREF_STATUS.bytes, 0, IMAGE_s_CARDXREF_STATUS.length);
        System.arraycopy(IMAGE_s_TRAN_TYPE_RECORD, 0, s_TRAN_TYPE_RECORD.bytes, 0, IMAGE_s_TRAN_TYPE_RECORD.length);
        System.arraycopy(IMAGE_s_TRANTYPE_STATUS, 0, s_TRANTYPE_STATUS.bytes, 0, IMAGE_s_TRANTYPE_STATUS.length);
        System.arraycopy(IMAGE_s_TRAN_CAT_RECORD, 0, s_TRAN_CAT_RECORD.bytes, 0, IMAGE_s_TRAN_CAT_RECORD.length);
        System.arraycopy(IMAGE_s_TRANCATG_STATUS, 0, s_TRANCATG_STATUS.bytes, 0, IMAGE_s_TRANCATG_STATUS.length);
        System.arraycopy(IMAGE_s_REPORT_NAME_HEADER, 0, s_REPORT_NAME_HEADER.bytes, 0, IMAGE_s_REPORT_NAME_HEADER.length);
        System.arraycopy(IMAGE_s_TRANSACTION_DETAIL_REPORT, 0, s_TRANSACTION_DETAIL_REPORT.bytes, 0, IMAGE_s_TRANSACTION_DETAIL_REPORT.length);
        System.arraycopy(IMAGE_s_TRANSACTION_HEADER_1, 0, s_TRANSACTION_HEADER_1.bytes, 0, IMAGE_s_TRANSACTION_HEADER_1.length);
        System.arraycopy(IMAGE_s_REPORT_PAGE_TOTALS, 0, s_REPORT_PAGE_TOTALS.bytes, 0, IMAGE_s_REPORT_PAGE_TOTALS.length);
        System.arraycopy(IMAGE_s_REPORT_ACCOUNT_TOTALS, 0, s_REPORT_ACCOUNT_TOTALS.bytes, 0, IMAGE_s_REPORT_ACCOUNT_TOTALS.length);
        System.arraycopy(IMAGE_s_REPORT_GRAND_TOTALS, 0, s_REPORT_GRAND_TOTALS.bytes, 0, IMAGE_s_REPORT_GRAND_TOTALS.length);
        System.arraycopy(IMAGE_s_TRANREPT_STATUS, 0, s_TRANREPT_STATUS.bytes, 0, IMAGE_s_TRANREPT_STATUS.length);
        System.arraycopy(IMAGE_s_DATEPARM_STATUS, 0, s_DATEPARM_STATUS.bytes, 0, IMAGE_s_DATEPARM_STATUS.length);
        System.arraycopy(IMAGE_s_WS_DATEPARM_RECORD, 0, s_WS_DATEPARM_RECORD.bytes, 0, IMAGE_s_WS_DATEPARM_RECORD.length);
        System.arraycopy(IMAGE_s_WS_REPORT_VARS, 0, s_WS_REPORT_VARS.bytes, 0, IMAGE_s_WS_REPORT_VARS.length);
        System.arraycopy(IMAGE_s_IO_STATUS, 0, s_IO_STATUS.bytes, 0, IMAGE_s_IO_STATUS.length);
        System.arraycopy(IMAGE_s_TWO_BYTES_BINARY, 0, s_TWO_BYTES_BINARY.bytes, 0, IMAGE_s_TWO_BYTES_BINARY.length);
        System.arraycopy(IMAGE_s_IO_STATUS_04, 0, s_IO_STATUS_04.bytes, 0, IMAGE_s_IO_STATUS_04.length);
        System.arraycopy(IMAGE_s_GG_RETURN_CODE, 0, s_GG_RETURN_CODE.bytes, 0, IMAGE_s_GG_RETURN_CODE.length);
        tranId = "                ";
        tranSource = "          ";
        tranDesc = "                                                                                                    ";
        tranMerchantName = "                                                  ";
        tranMerchantCity = "                                                  ";
        tranMerchantZip = "          ";
        tranCardNum = "                ";
        tranOrigTs = "                          ";
        tranfileStat1 = " ";
        tranfileStat2 = " ";
        reptShortName = "DALYREPT                              ";
        reptLongName = "Daily Transaction Report                 ";
        reptDateHeader = "Date Range: ";
        reptStartDate = "          ";
        reptEndDate = "          ";
        tranReportTransId = "                ";
        tranReportAccountId = "           ";
        tranReportTypeCd = "  ";
        tranReportTypeDesc = "               ";
        tranReportCatDesc = "                             ";
        tranReportSource = "          ";
        transactionHeader2 = "-------------------------------------------------------------------------------------------------------------------------------------";
        reptfileStat1 = " ";
        reptfileStat2 = " ";
        dateparmStat1 = " ";
        dateparmStat2 = " ";
        wsStartDate = "          ";
        wsEndDate = "          ";
        wsFirstTime = "Y";
        wsLineCounter = new BigDecimal("0");
        wsPageSize = new BigDecimal("20");
        wsBlankLine = "                                                                                                                                     ";
        wsAccountTotal = new BigDecimal("0");
        wsGrandTotal = new BigDecimal("0");
        wsCurrCardNum = "                ";
        ioStat1 = " ";
        ioStat2 = " ";
        applResult = 0L;
        endOfFile = "N";
        Cobol.moveFigurative(Figurative.ZEROS, tranReportAmt, CS);
        Cobol.moveFigurative(Figurative.ZEROS, reptPageTotal, CS);
        Cobol.moveFigurative(Figurative.ZEROS, reptAccountTotal, CS);
        Cobol.moveFigurative(Figurative.ZEROS, reptGrandTotal, CS);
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
            TRANSACT_FILE = new DetFiles.Sequential(files, "TRANFILE", () -> datasets.path(dd(dds, "TRANFILE")), s_FD_TRANFILE_REC, 0, 350);
            XREF_FILE = new DetFiles.Indexed<CardXrefRecord>(files, "CARDXREF", s_FD_CARDXREF_REC, 0, 50, 0, 16, cardXrefRecordRepository::findAll, e -> e.toRecord(CS), b -> CardXrefRecord.fromRecord(b, CS), cardXrefRecordRepository::save, CS).withFindById(rec -> cardXrefRecordRepository.findById(id_CardXrefRecord(rec)));
            TRANTYPE_FILE = new DetFiles.Indexed<FdTrantypeRec>(files, "TRANTYPE", s_FD_TRANTYPE_REC, 0, 60, 0, 2, fdTrantypeRecRepository::findAll, e -> e.toRecord(CS), b -> FdTrantypeRec.fromRecord(b, CS), fdTrantypeRecRepository::save, CS).withFindById(rec -> fdTrantypeRecRepository.findById(id_FdTrantypeRec(rec)));
            TRANCATG_FILE = new DetFiles.Indexed<FdTranCatRecord>(files, "TRANCATG", s_FD_TRAN_CAT_RECORD, 0, 60, 0, 6, fdTranCatRecordRepository::findAll, e -> e.toRecord(CS), b -> FdTranCatRecord.fromRecord(b, CS), fdTranCatRecordRepository::save, CS).withFindById(rec -> fdTranCatRecordRepository.findById(id_FdTranCatRecord(rec)));
            REPORT_FILE = new DetFiles.Sequential(files, "TRANREPT", () -> datasets.path(dd(dds, "TRANREPT")), s_FD_REPTFILE_REC, 0, 133);
            DATE_PARMS_FILE = new DetFiles.Sequential(files, "DATEPARM", () -> datasets.path(dd(dds, "DATEPARM")), s_FD_DATEPARM_REC, 0, 80);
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
        p0550DateparmRead();
        p1000TranfileGetNext();
        p1100WriteTransactionReport();
        p1110WritePageTotals();
        p1120WriteAccountTotals();
        p1110WriteGrandTotals();
        p1120WriteHeaders();
        p1111WriteReportRec();
        p1120WriteDetail();
        p0000TranfileOpen();
        p0100ReptfileOpen();
        p0200CardxrefOpen();
        p0300TrantypeOpen();
        p0400TrancatgOpen();
        p0500DateparmOpen();
        p1500ALookupXref();
        p1500BLookupTrantype();
        p1500CLookupTrancatg();
        p9000TranfileClose();
        p9100ReptfileClose();
        p9200CardxrefClose();
        p9300TrantypeClose();
        p9400TrancatgClose();
        p9500DateparmClose();
        p9999AbendProgram();
        p9910DisplayIoStatus(ioStat1, ioStat2);
    }

    /** (MAIN). */
    private void main() {
        sentence0: {
            // DISPLAY 'START OF EXECUTION OF PROGRAM CBTRN03C'
            Sysout.display("START OF EXECUTION OF PROGRAM CBTRN03C");
        }
        sentence1: {
            // PERFORM 0000-TRANFILE-OPEN
            p0000TranfileOpen();
        }
        sentence2: {
            // PERFORM 0100-REPTFILE-OPEN
            p0100ReptfileOpen();
        }
        sentence3: {
            // PERFORM 0200-CARDXREF-OPEN
            p0200CardxrefOpen();
        }
        sentence4: {
            // PERFORM 0300-TRANTYPE-OPEN
            p0300TrantypeOpen();
        }
        sentence5: {
            // PERFORM 0400-TRANCATG-OPEN
            p0400TrancatgOpen();
        }
        sentence6: {
            // PERFORM 0500-DATEPARM-OPEN
            p0500DateparmOpen();
        }
        sentence7: {
            // PERFORM 0550-DATEPARM-READ
            p0550DateparmRead();
        }
        sentence8: {
            // PERFORM UNTIL END-OF-FILE = 'Y'
            while (!(endOfFile.equals("Y"))) {
                // IF END-OF-FILE = 'N'
                if (endOfFile.equals("N")) {
                    // PERFORM 1000-TRANFILE-GET-NEXT
                    p1000TranfileGetNext();
                    // IF TRAN-PROC-TS (1:10) >= WS-START-DATE AND TRAN-PROC-TS (1:10) <= WS-END-DATE
                    if ((Cobol.compare(tranProcTs.ref(1, Integer.valueOf(10)), wsStartDate, CS) >= 0 && Cobol.compare(tranProcTs.ref(1, Integer.valueOf(10)), wsEndDate, CS) <= 0)) {
                        // CONTINUE
                    } else {
                        // NEXT SENTENCE
                        if (true) break sentence8;
                    }
                    // IF END-OF-FILE = 'N'
                    if (endOfFile.equals("N")) {
                        // DISPLAY TRAN-RECORD
                        pack_tranRecord();
                        Sysout.display(Cobol.displayText(tranRecord, CS));
                        unpack_tranRecord();
                        // IF WS-CURR-CARD-NUM NOT = TRAN-CARD-NUM
                        if (!(Cobol.compareText(wsCurrCardNum, tranCardNum, CS) == 0)) {
                            // IF WS-FIRST-TIME = 'N'
                            if (wsFirstTime.equals("N")) {
                                // PERFORM 1120-WRITE-ACCOUNT-TOTALS
                                p1120WriteAccountTotals();
                            }
                            // MOVE TRAN-CARD-NUM TO WS-CURR-CARD-NUM
                            wsCurrCardNum = tranCardNum;
                            // MOVE TRAN-CARD-NUM TO FD-XREF-CARD-NUM
                            Cobol.move(tranCardNum, fdXrefCardNum, CS);
                            // PERFORM 1500-A-LOOKUP-XREF
                            p1500ALookupXref();
                        }
                        // MOVE TRAN-TYPE-CD OF TRAN-RECORD TO FD-TRAN-TYPE
                        Cobol.move(tranTypeCd, fdTranType, CS);
                        // PERFORM 1500-B-LOOKUP-TRANTYPE
                        p1500BLookupTrantype();
                        // MOVE TRAN-TYPE-CD OF TRAN-RECORD TO FD-TRAN-TYPE-CD OF FD-TRAN-CAT-KEY
                        Cobol.move(tranTypeCd, fdTranTypeCd, CS);
                        // MOVE TRAN-CAT-CD OF TRAN-RECORD TO FD-TRAN-CAT-CD OF FD-TRAN-CAT-KEY
                        Cobol.move(tranCatCd, fdTranCatCd, CS);
                        // PERFORM 1500-C-LOOKUP-TRANCATG
                        p1500CLookupTrancatg();
                        // PERFORM 1100-WRITE-TRANSACTION-REPORT
                        p1100WriteTransactionReport();
                    } else {
                        // DISPLAY 'TRAN-AMT ' TRAN-AMT
                        Sysout.display("TRAN-AMT ", Cobol.displayText(tranAmt, CS));
                        // DISPLAY 'WS-PAGE-TOTAL' WS-PAGE-TOTAL
                        Sysout.display("WS-PAGE-TOTAL", Cobol.displayText(wsPageTotal, CS));
                        // ADD TRAN-AMT TO WS-PAGE-TOTAL WS-ACCOUNT-TOTAL
                        BigDecimal t1 = Cobol.num(tranAmt, CS);
                        Cobol.store(wsPageTotal, Cobol.receiverNum(wsPageTotal, CS).add(t1), false, CS);
                        wsAccountTotal = Cobol.zoned(wsAccountTotal.add(t1), 11, 2, true, false, CS);
                        // PERFORM 1110-WRITE-PAGE-TOTALS
                        p1110WritePageTotals();
                        // PERFORM 1110-WRITE-GRAND-TOTALS
                        p1110WriteGrandTotals();
                    }
                }
            }
        }
        sentence9: {
            // PERFORM 9000-TRANFILE-CLOSE
            p9000TranfileClose();
        }
        sentence10: {
            // PERFORM 9100-REPTFILE-CLOSE
            p9100ReptfileClose();
        }
        sentence11: {
            // PERFORM 9200-CARDXREF-CLOSE
            p9200CardxrefClose();
        }
        sentence12: {
            // PERFORM 9300-TRANTYPE-CLOSE
            p9300TrantypeClose();
        }
        sentence13: {
            // PERFORM 9400-TRANCATG-CLOSE
            p9400TrancatgClose();
        }
        sentence14: {
            // PERFORM 9500-DATEPARM-CLOSE
            p9500DateparmClose();
        }
        sentence15: {
            // DISPLAY 'END OF EXECUTION OF PROGRAM CBTRN03C'
            Sysout.display("END OF EXECUTION OF PROGRAM CBTRN03C");
        }
        sentence16: {
            // GOBACK
            if (true) throw new Goback();
        }
    }

    /** 0550-DATEPARM-READ. */
    private void p0550DateparmRead() {
        // READ DATE-PARMS-FILE INTO WS-DATEPARM-RECORD
        pack_dateparmStatus();
        pack_wsDateparmRecord();
        String st3 = DATE_PARMS_FILE.readNext();
        Cobol.move(st3, dateparmStatus, CS);
        if (st3.startsWith("0")) {
            Cobol.move(fdDateparmRec, wsDateparmRecord, CS);
        }
        unpack_dateparmStatus();
        unpack_wsDateparmRecord();
        // EVALUATE DATEPARM-STATUS
        if ((Cobol.compare(pack_dateparmStatus(), "00", CS) == 0)) {
            // MOVE 0 TO APPL-RESULT
            applResult = 0L;
        } else if ((Cobol.compare(pack_dateparmStatus(), "10", CS) == 0)) {
            // MOVE 16 TO APPL-RESULT
            applResult = 16L;
        } else if (true) {
            // MOVE 12 TO APPL-RESULT
            applResult = 12L;
        }
        // IF APPL-AOK
        if (isApplAok()) {
            // DISPLAY 'Reporting from ' WS-START-DATE ' to ' WS-END-DATE
            Sysout.display("Reporting from ", wsStartDate, " to ", wsEndDate);
        } else {
            // ELSE IF APPL-EOF
            if (isApplEof()) {
                // MOVE 'Y' TO END-OF-FILE
                endOfFile = "Y";
            } else {
                // DISPLAY 'ERROR READING DATEPARM FILE'
                Sysout.display("ERROR READING DATEPARM FILE");
                // MOVE DATEPARM-STATUS TO IO-STATUS
                pack_ioStatus();
                pack_dateparmStatus();
                Cobol.move(dateparmStatus, ioStatus, CS);
                unpack_ioStatus();
                // PERFORM 9910-DISPLAY-IO-STATUS
                p9910DisplayIoStatus(ioStat1, ioStat2);
                // PERFORM 9999-ABEND-PROGRAM
                p9999AbendProgram();
            }
        }
    }

    /** 1000-TRANFILE-GET-NEXT. */
    private void p1000TranfileGetNext() {
        // READ TRANSACT-FILE INTO TRAN-RECORD
        pack_tranfileStatus();
        pack_tranRecord();
        String st4 = TRANSACT_FILE.readNext();
        Cobol.move(st4, tranfileStatus, CS);
        if (st4.startsWith("0")) {
            Cobol.move(fdTranfileRec, tranRecord, CS);
        }
        unpack_tranfileStatus();
        unpack_tranRecord();
        // EVALUATE TRANFILE-STATUS
        if ((Cobol.compare(pack_tranfileStatus(), "00", CS) == 0)) {
            // MOVE 0 TO APPL-RESULT
            applResult = 0L;
        } else if ((Cobol.compare(pack_tranfileStatus(), "10", CS) == 0)) {
            // MOVE 16 TO APPL-RESULT
            applResult = 16L;
        } else if (true) {
            // MOVE 12 TO APPL-RESULT
            applResult = 12L;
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
                // DISPLAY 'ERROR READING TRANSACTION FILE'
                Sysout.display("ERROR READING TRANSACTION FILE");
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
        }
        // EXIT
    }

    /** 1100-WRITE-TRANSACTION-REPORT. */
    private void p1100WriteTransactionReport() {
        // IF WS-FIRST-TIME = 'Y'
        if (wsFirstTime.equals("Y")) {
            // MOVE 'N' TO WS-FIRST-TIME
            wsFirstTime = "N";
            // MOVE WS-START-DATE TO REPT-START-DATE
            reptStartDate = wsStartDate;
            // MOVE WS-END-DATE TO REPT-END-DATE
            reptEndDate = wsEndDate;
            // PERFORM 1120-WRITE-HEADERS
            p1120WriteHeaders();
        }
        // IF FUNCTION MOD(WS-LINE-COUNTER, WS-PAGE-SIZE) = 0
        if (Funcs.mod(wsLineCounter, wsPageSize).compareTo(D0) == 0) {
            // PERFORM 1110-WRITE-PAGE-TOTALS
            p1110WritePageTotals();
            // PERFORM 1120-WRITE-HEADERS
            p1120WriteHeaders();
        }
        // ADD TRAN-AMT TO WS-PAGE-TOTAL WS-ACCOUNT-TOTAL
        BigDecimal t5 = Cobol.num(tranAmt, CS);
        Cobol.store(wsPageTotal, Cobol.receiverNum(wsPageTotal, CS).add(t5), false, CS);
        wsAccountTotal = Cobol.zoned(wsAccountTotal.add(t5), 11, 2, true, false, CS);
        // PERFORM 1120-WRITE-DETAIL
        p1120WriteDetail();
        // EXIT
    }

    /** 1110-WRITE-PAGE-TOTALS. */
    private void p1110WritePageTotals() {
        // MOVE WS-PAGE-TOTAL TO REPT-PAGE-TOTAL
        Cobol.move(wsPageTotal, reptPageTotal, CS);
        // MOVE REPORT-PAGE-TOTALS TO FD-REPTFILE-REC
        Cobol.move(reportPageTotals, fdReptfileRec, CS);
        // PERFORM 1111-WRITE-REPORT-REC
        p1111WriteReportRec();
        // ADD WS-PAGE-TOTAL TO WS-GRAND-TOTAL
        BigDecimal t7 = Cobol.num(wsPageTotal, CS);
        wsGrandTotal = Cobol.zoned(wsGrandTotal.add(t7), 11, 2, true, false, CS);
        // MOVE 0 TO WS-PAGE-TOTAL
        Cobol.move(D0, wsPageTotal, CS);
        // ADD 1 TO WS-LINE-COUNTER
        BigDecimal t9 = D1;
        wsLineCounter = Cobol.packed(wsLineCounter.add(t9), 9, 0, false, false, CS);
        // MOVE TRANSACTION-HEADER-2 TO FD-REPTFILE-REC
        Cobol.move(transactionHeader2, fdReptfileRec, CS);
        // PERFORM 1111-WRITE-REPORT-REC
        p1111WriteReportRec();
        // ADD 1 TO WS-LINE-COUNTER
        BigDecimal t11 = D1;
        wsLineCounter = Cobol.packed(wsLineCounter.add(t11), 9, 0, false, false, CS);
        // EXIT
    }

    /** 1120-WRITE-ACCOUNT-TOTALS. */
    private void p1120WriteAccountTotals() {
        // MOVE WS-ACCOUNT-TOTAL TO REPT-ACCOUNT-TOTAL
        Cobol.move(wsAccountTotal, reptAccountTotal, CS);
        // MOVE REPORT-ACCOUNT-TOTALS TO FD-REPTFILE-REC
        Cobol.move(reportAccountTotals, fdReptfileRec, CS);
        // PERFORM 1111-WRITE-REPORT-REC
        p1111WriteReportRec();
        // MOVE 0 TO WS-ACCOUNT-TOTAL
        wsAccountTotal = Cobol.zoned(D0, 11, 2, true, false, CS);
        // ADD 1 TO WS-LINE-COUNTER
        BigDecimal t13 = D1;
        wsLineCounter = Cobol.packed(wsLineCounter.add(t13), 9, 0, false, false, CS);
        // MOVE TRANSACTION-HEADER-2 TO FD-REPTFILE-REC
        Cobol.move(transactionHeader2, fdReptfileRec, CS);
        // PERFORM 1111-WRITE-REPORT-REC
        p1111WriteReportRec();
        // ADD 1 TO WS-LINE-COUNTER
        BigDecimal t15 = D1;
        wsLineCounter = Cobol.packed(wsLineCounter.add(t15), 9, 0, false, false, CS);
        // EXIT
    }

    /** 1110-WRITE-GRAND-TOTALS. */
    private void p1110WriteGrandTotals() {
        // MOVE WS-GRAND-TOTAL TO REPT-GRAND-TOTAL
        Cobol.move(wsGrandTotal, reptGrandTotal, CS);
        // MOVE REPORT-GRAND-TOTALS TO FD-REPTFILE-REC
        Cobol.move(reportGrandTotals, fdReptfileRec, CS);
        // PERFORM 1111-WRITE-REPORT-REC
        p1111WriteReportRec();
        // EXIT
    }

    /** 1120-WRITE-HEADERS. */
    private void p1120WriteHeaders() {
        // MOVE REPORT-NAME-HEADER TO FD-REPTFILE-REC
        pack_reportNameHeader();
        Cobol.move(reportNameHeader, fdReptfileRec, CS);
        // PERFORM 1111-WRITE-REPORT-REC
        p1111WriteReportRec();
        // ADD 1 TO WS-LINE-COUNTER
        BigDecimal t17 = D1;
        wsLineCounter = Cobol.packed(wsLineCounter.add(t17), 9, 0, false, false, CS);
        // MOVE WS-BLANK-LINE TO FD-REPTFILE-REC
        Cobol.move(wsBlankLine, fdReptfileRec, CS);
        // PERFORM 1111-WRITE-REPORT-REC
        p1111WriteReportRec();
        // ADD 1 TO WS-LINE-COUNTER
        BigDecimal t19 = D1;
        wsLineCounter = Cobol.packed(wsLineCounter.add(t19), 9, 0, false, false, CS);
        // MOVE TRANSACTION-HEADER-1 TO FD-REPTFILE-REC
        Cobol.move(transactionHeader1, fdReptfileRec, CS);
        // PERFORM 1111-WRITE-REPORT-REC
        p1111WriteReportRec();
        // ADD 1 TO WS-LINE-COUNTER
        BigDecimal t21 = D1;
        wsLineCounter = Cobol.packed(wsLineCounter.add(t21), 9, 0, false, false, CS);
        // MOVE TRANSACTION-HEADER-2 TO FD-REPTFILE-REC
        Cobol.move(transactionHeader2, fdReptfileRec, CS);
        // PERFORM 1111-WRITE-REPORT-REC
        p1111WriteReportRec();
        // ADD 1 TO WS-LINE-COUNTER
        BigDecimal t23 = D1;
        wsLineCounter = Cobol.packed(wsLineCounter.add(t23), 9, 0, false, false, CS);
        // EXIT
    }

    /** 1111-WRITE-REPORT-REC. */
    private void p1111WriteReportRec() {
        // WRITE FD-REPTFILE-REC
        pack_tranreptStatus();
        String st25 = REPORT_FILE.write(133);
        Cobol.move(st25, tranreptStatus, CS);
        unpack_tranreptStatus();
        // IF TRANREPT-STATUS = '00'
        if (Cobol.compare(pack_tranreptStatus(), "00", CS) == 0) {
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
            // DISPLAY 'ERROR WRITING REPTFILE'
            Sysout.display("ERROR WRITING REPTFILE");
            // MOVE TRANREPT-STATUS TO IO-STATUS
            pack_ioStatus();
            pack_tranreptStatus();
            Cobol.move(tranreptStatus, ioStatus, CS);
            unpack_ioStatus();
            // PERFORM 9910-DISPLAY-IO-STATUS
            p9910DisplayIoStatus(ioStat1, ioStat2);
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // EXIT
    }

    /** 1120-WRITE-DETAIL. */
    private void p1120WriteDetail() {
        // INITIALIZE TRANSACTION-DETAIL-REPORT
        pack_transactionDetailReport();
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(transactionDetailReport.storage(), transactionDetailReport.offset() + 0, 16, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(transactionDetailReport.storage(), transactionDetailReport.offset() + 17, 11, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(transactionDetailReport.storage(), transactionDetailReport.offset() + 29, 2, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(transactionDetailReport.storage(), transactionDetailReport.offset() + 32, 15, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.zoned(transactionDetailReport.storage(), transactionDetailReport.offset() + 48, 4, 0, false, false, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(transactionDetailReport.storage(), transactionDetailReport.offset() + 53, 29, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(transactionDetailReport.storage(), transactionDetailReport.offset() + 83, 10, false), CS);
        Cobol.moveFigurative(Figurative.ZEROS, Field.numericEdited(transactionDetailReport.storage(), transactionDetailReport.offset() + 97, 15, "-ZZZ,ZZZ,ZZZ.ZZ", false), CS);
        unpack_transactionDetailReport();
        // MOVE TRAN-ID TO TRAN-REPORT-TRANS-ID
        tranReportTransId = tranId;
        // MOVE XREF-ACCT-ID TO TRAN-REPORT-ACCOUNT-ID
        tranReportAccountId = Cobol.moveText(xrefAcctId, 11, CS);
        // MOVE TRAN-TYPE-CD OF TRAN-RECORD TO TRAN-REPORT-TYPE-CD
        tranReportTypeCd = Cobol.moveText(tranTypeCd, 2, CS);
        // MOVE TRAN-TYPE-DESC TO TRAN-REPORT-TYPE-DESC
        tranReportTypeDesc = Cobol.moveText(tranTypeDesc, 15, CS);
        // MOVE TRAN-CAT-CD OF TRAN-RECORD TO TRAN-REPORT-CAT-CD
        Cobol.move(tranCatCd, tranReportCatCd, CS);
        // MOVE TRAN-CAT-TYPE-DESC TO TRAN-REPORT-CAT-DESC
        tranReportCatDesc = Cobol.moveText(tranCatTypeDesc, 29, CS);
        // MOVE TRAN-SOURCE TO TRAN-REPORT-SOURCE
        tranReportSource = tranSource;
        // MOVE TRAN-AMT TO TRAN-REPORT-AMT
        Cobol.move(tranAmt, tranReportAmt, CS);
        // MOVE TRANSACTION-DETAIL-REPORT TO FD-REPTFILE-REC
        pack_transactionDetailReport();
        Cobol.move(transactionDetailReport, fdReptfileRec, CS);
        // PERFORM 1111-WRITE-REPORT-REC
        p1111WriteReportRec();
        // ADD 1 TO WS-LINE-COUNTER
        BigDecimal t26 = D1;
        wsLineCounter = Cobol.packed(wsLineCounter.add(t26), 9, 0, false, false, CS);
        // EXIT
    }

    /** 0000-TRANFILE-OPEN. */
    private void p0000TranfileOpen() {
        // MOVE 8 TO APPL-RESULT
        applResult = 8L;
        // OPEN INPUT TRANSACT-FILE
        pack_tranfileStatus();
        String st28 = TRANSACT_FILE.open("INPUT");
        Cobol.move(st28, tranfileStatus, CS);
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
            // DISPLAY 'ERROR OPENING TRANFILE'
            Sysout.display("ERROR OPENING TRANFILE");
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

    /** 0100-REPTFILE-OPEN. */
    private void p0100ReptfileOpen() {
        // MOVE 8 TO APPL-RESULT
        applResult = 8L;
        // OPEN OUTPUT REPORT-FILE
        pack_tranreptStatus();
        String st29 = REPORT_FILE.open("OUTPUT");
        Cobol.move(st29, tranreptStatus, CS);
        unpack_tranreptStatus();
        // IF TRANREPT-STATUS = '00'
        if (Cobol.compare(pack_tranreptStatus(), "00", CS) == 0) {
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
            // DISPLAY 'ERROR OPENING REPTFILE'
            Sysout.display("ERROR OPENING REPTFILE");
            // MOVE TRANREPT-STATUS TO IO-STATUS
            pack_ioStatus();
            pack_tranreptStatus();
            Cobol.move(tranreptStatus, ioStatus, CS);
            unpack_ioStatus();
            // PERFORM 9910-DISPLAY-IO-STATUS
            p9910DisplayIoStatus(ioStat1, ioStat2);
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // EXIT
    }

    /** 0200-CARDXREF-OPEN. */
    private void p0200CardxrefOpen() {
        // MOVE 8 TO APPL-RESULT
        applResult = 8L;
        // OPEN INPUT XREF-FILE
        String st30 = XREF_FILE.open("INPUT");
        Cobol.move(st30, cardxrefStatus, CS);
        // IF CARDXREF-STATUS = '00'
        if (Cobol.compare(cardxrefStatus, "00", CS) == 0) {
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
            // MOVE CARDXREF-STATUS TO IO-STATUS
            pack_ioStatus();
            Cobol.move(cardxrefStatus, ioStatus, CS);
            unpack_ioStatus();
            // PERFORM 9910-DISPLAY-IO-STATUS
            p9910DisplayIoStatus(ioStat1, ioStat2);
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // EXIT
    }

    /** 0300-TRANTYPE-OPEN. */
    private void p0300TrantypeOpen() {
        // MOVE 8 TO APPL-RESULT
        applResult = 8L;
        // OPEN INPUT TRANTYPE-FILE
        String st31 = TRANTYPE_FILE.open("INPUT");
        Cobol.move(st31, trantypeStatus, CS);
        // IF TRANTYPE-STATUS = '00'
        if (Cobol.compare(trantypeStatus, "00", CS) == 0) {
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
            // DISPLAY 'ERROR OPENING TRANSACTION TYPE FILE'
            Sysout.display("ERROR OPENING TRANSACTION TYPE FILE");
            // MOVE TRANTYPE-STATUS TO IO-STATUS
            pack_ioStatus();
            Cobol.move(trantypeStatus, ioStatus, CS);
            unpack_ioStatus();
            // PERFORM 9910-DISPLAY-IO-STATUS
            p9910DisplayIoStatus(ioStat1, ioStat2);
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // EXIT
    }

    /** 0400-TRANCATG-OPEN. */
    private void p0400TrancatgOpen() {
        // MOVE 8 TO APPL-RESULT
        applResult = 8L;
        // OPEN INPUT TRANCATG-FILE
        String st32 = TRANCATG_FILE.open("INPUT");
        Cobol.move(st32, trancatgStatus, CS);
        // IF TRANCATG-STATUS = '00'
        if (Cobol.compare(trancatgStatus, "00", CS) == 0) {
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
            // DISPLAY 'ERROR OPENING TRANSACTION CATG FILE'
            Sysout.display("ERROR OPENING TRANSACTION CATG FILE");
            // MOVE TRANCATG-STATUS TO IO-STATUS
            pack_ioStatus();
            Cobol.move(trancatgStatus, ioStatus, CS);
            unpack_ioStatus();
            // PERFORM 9910-DISPLAY-IO-STATUS
            p9910DisplayIoStatus(ioStat1, ioStat2);
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // EXIT
    }

    /** 0500-DATEPARM-OPEN. */
    private void p0500DateparmOpen() {
        // MOVE 8 TO APPL-RESULT
        applResult = 8L;
        // OPEN INPUT DATE-PARMS-FILE
        pack_dateparmStatus();
        String st33 = DATE_PARMS_FILE.open("INPUT");
        Cobol.move(st33, dateparmStatus, CS);
        unpack_dateparmStatus();
        // IF DATEPARM-STATUS = '00'
        if (Cobol.compare(pack_dateparmStatus(), "00", CS) == 0) {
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
            // DISPLAY 'ERROR OPENING DATE PARM FILE'
            Sysout.display("ERROR OPENING DATE PARM FILE");
            // MOVE DATEPARM-STATUS TO IO-STATUS
            pack_ioStatus();
            pack_dateparmStatus();
            Cobol.move(dateparmStatus, ioStatus, CS);
            unpack_ioStatus();
            // PERFORM 9910-DISPLAY-IO-STATUS
            p9910DisplayIoStatus(ioStat1, ioStat2);
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // EXIT
    }

    /** 1500-A-LOOKUP-XREF. */
    private void p1500ALookupXref() {
        // READ XREF-FILE INTO CARD-XREF-RECORD
        String st34 = XREF_FILE.readKey(0, 16);
        Cobol.move(st34, cardxrefStatus, CS);
        if (st34.startsWith("0")) {
            Cobol.move(fdCardxrefRec, cardXrefRecord, CS);
        }
        if (st34.equals("21") || st34.equals("22") || st34.equals("23") || st34.equals("24")) {
            // DISPLAY 'INVALID CARD NUMBER : ' FD-XREF-CARD-NUM
            Sysout.display("INVALID CARD NUMBER : ", Cobol.displayText(fdXrefCardNum, CS));
            // MOVE 23 TO IO-STATUS
            pack_ioStatus();
            Cobol.move("23", ioStatus, CS);
            unpack_ioStatus();
            // PERFORM 9910-DISPLAY-IO-STATUS
            p9910DisplayIoStatus(ioStat1, ioStat2);
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // EXIT
    }

    /** 1500-B-LOOKUP-TRANTYPE. */
    private void p1500BLookupTrantype() {
        // READ TRANTYPE-FILE INTO TRAN-TYPE-RECORD
        String st35 = TRANTYPE_FILE.readKey(0, 2);
        Cobol.move(st35, trantypeStatus, CS);
        if (st35.startsWith("0")) {
            Cobol.move(fdTrantypeRec, tranTypeRecord, CS);
        }
        if (st35.equals("21") || st35.equals("22") || st35.equals("23") || st35.equals("24")) {
            // DISPLAY 'INVALID TRANSACTION TYPE : ' FD-TRAN-TYPE
            Sysout.display("INVALID TRANSACTION TYPE : ", Cobol.displayText(fdTranType, CS));
            // MOVE 23 TO IO-STATUS
            pack_ioStatus();
            Cobol.move("23", ioStatus, CS);
            unpack_ioStatus();
            // PERFORM 9910-DISPLAY-IO-STATUS
            p9910DisplayIoStatus(ioStat1, ioStat2);
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // EXIT
    }

    /** 1500-C-LOOKUP-TRANCATG. */
    private void p1500CLookupTrancatg() {
        // READ TRANCATG-FILE INTO TRAN-CAT-RECORD
        String st36 = TRANCATG_FILE.readKey(0, 6);
        Cobol.move(st36, trancatgStatus, CS);
        if (st36.startsWith("0")) {
            Cobol.move(fdTranCatRecord, tranCatRecord, CS);
        }
        if (st36.equals("21") || st36.equals("22") || st36.equals("23") || st36.equals("24")) {
            // DISPLAY 'INVALID TRAN CATG KEY : ' FD-TRAN-CAT-KEY
            Sysout.display("INVALID TRAN CATG KEY : ", Cobol.displayText(fdTranCatKey, CS));
            // MOVE 23 TO IO-STATUS
            pack_ioStatus();
            Cobol.move("23", ioStatus, CS);
            unpack_ioStatus();
            // PERFORM 9910-DISPLAY-IO-STATUS
            p9910DisplayIoStatus(ioStat1, ioStat2);
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // EXIT
    }

    /** 9000-TRANFILE-CLOSE. */
    private void p9000TranfileClose() {
        // ADD 8 TO ZERO GIVING APPL-RESULT
        BigDecimal v37 = D8.add(BigDecimal.ZERO);
        applResult = Cobol.binary(v37, 9, true, false, CS);
        // CLOSE TRANSACT-FILE
        pack_tranfileStatus();
        String st38 = TRANSACT_FILE.close();
        Cobol.move(st38, tranfileStatus, CS);
        unpack_tranfileStatus();
        // IF TRANFILE-STATUS = '00'
        if (Cobol.compare(pack_tranfileStatus(), "00", CS) == 0) {
            // SUBTRACT APPL-RESULT FROM APPL-RESULT
            BigDecimal t39 = BigDecimal.valueOf(applResult);
            applResult = Cobol.binary(BigDecimal.valueOf(applResult).subtract(t39), 9, true, false, CS);
        } else {
            // ADD 12 TO ZERO GIVING APPL-RESULT
            BigDecimal v41 = D12.add(BigDecimal.ZERO);
            applResult = Cobol.binary(v41, 9, true, false, CS);
        }
        // IF APPL-AOK
        if (isApplAok()) {
            // CONTINUE
        } else {
            // DISPLAY 'ERROR CLOSING POSTED TRANSACTION FILE'
            Sysout.display("ERROR CLOSING POSTED TRANSACTION FILE");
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

    /** 9100-REPTFILE-CLOSE. */
    private void p9100ReptfileClose() {
        // ADD 8 TO ZERO GIVING APPL-RESULT
        BigDecimal v42 = D8.add(BigDecimal.ZERO);
        applResult = Cobol.binary(v42, 9, true, false, CS);
        // CLOSE REPORT-FILE
        pack_tranreptStatus();
        String st43 = REPORT_FILE.close();
        Cobol.move(st43, tranreptStatus, CS);
        unpack_tranreptStatus();
        // IF TRANREPT-STATUS = '00'
        if (Cobol.compare(pack_tranreptStatus(), "00", CS) == 0) {
            // SUBTRACT APPL-RESULT FROM APPL-RESULT
            BigDecimal t44 = BigDecimal.valueOf(applResult);
            applResult = Cobol.binary(BigDecimal.valueOf(applResult).subtract(t44), 9, true, false, CS);
        } else {
            // ADD 12 TO ZERO GIVING APPL-RESULT
            BigDecimal v46 = D12.add(BigDecimal.ZERO);
            applResult = Cobol.binary(v46, 9, true, false, CS);
        }
        // IF APPL-AOK
        if (isApplAok()) {
            // CONTINUE
        } else {
            // DISPLAY 'ERROR CLOSING REPORT FILE'
            Sysout.display("ERROR CLOSING REPORT FILE");
            // MOVE TRANREPT-STATUS TO IO-STATUS
            pack_ioStatus();
            pack_tranreptStatus();
            Cobol.move(tranreptStatus, ioStatus, CS);
            unpack_ioStatus();
            // PERFORM 9910-DISPLAY-IO-STATUS
            p9910DisplayIoStatus(ioStat1, ioStat2);
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // EXIT
    }

    /** 9200-CARDXREF-CLOSE. */
    private void p9200CardxrefClose() {
        // MOVE 8 TO APPL-RESULT
        applResult = 8L;
        // CLOSE XREF-FILE
        String st47 = XREF_FILE.close();
        Cobol.move(st47, cardxrefStatus, CS);
        // IF CARDXREF-STATUS = '00'
        if (Cobol.compare(cardxrefStatus, "00", CS) == 0) {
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
            // MOVE CARDXREF-STATUS TO IO-STATUS
            pack_ioStatus();
            Cobol.move(cardxrefStatus, ioStatus, CS);
            unpack_ioStatus();
            // PERFORM 9910-DISPLAY-IO-STATUS
            p9910DisplayIoStatus(ioStat1, ioStat2);
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // EXIT
    }

    /** 9300-TRANTYPE-CLOSE. */
    private void p9300TrantypeClose() {
        // MOVE 8 TO APPL-RESULT
        applResult = 8L;
        // CLOSE TRANTYPE-FILE
        String st48 = TRANTYPE_FILE.close();
        Cobol.move(st48, trantypeStatus, CS);
        // IF TRANTYPE-STATUS = '00'
        if (Cobol.compare(trantypeStatus, "00", CS) == 0) {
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
            // DISPLAY 'ERROR CLOSING TRANSACTION TYPE FILE'
            Sysout.display("ERROR CLOSING TRANSACTION TYPE FILE");
            // MOVE TRANTYPE-STATUS TO IO-STATUS
            pack_ioStatus();
            Cobol.move(trantypeStatus, ioStatus, CS);
            unpack_ioStatus();
            // PERFORM 9910-DISPLAY-IO-STATUS
            p9910DisplayIoStatus(ioStat1, ioStat2);
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // EXIT
    }

    /** 9400-TRANCATG-CLOSE. */
    private void p9400TrancatgClose() {
        // MOVE 8 TO APPL-RESULT
        applResult = 8L;
        // CLOSE TRANCATG-FILE
        String st49 = TRANCATG_FILE.close();
        Cobol.move(st49, trancatgStatus, CS);
        // IF TRANCATG-STATUS = '00'
        if (Cobol.compare(trancatgStatus, "00", CS) == 0) {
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
            // DISPLAY 'ERROR CLOSING TRANSACTION CATG FILE'
            Sysout.display("ERROR CLOSING TRANSACTION CATG FILE");
            // MOVE TRANCATG-STATUS TO IO-STATUS
            pack_ioStatus();
            Cobol.move(trancatgStatus, ioStatus, CS);
            unpack_ioStatus();
            // PERFORM 9910-DISPLAY-IO-STATUS
            p9910DisplayIoStatus(ioStat1, ioStat2);
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // EXIT
    }

    /** 9500-DATEPARM-CLOSE. */
    private void p9500DateparmClose() {
        // MOVE 8 TO APPL-RESULT
        applResult = 8L;
        // CLOSE DATE-PARMS-FILE
        pack_dateparmStatus();
        String st50 = DATE_PARMS_FILE.close();
        Cobol.move(st50, dateparmStatus, CS);
        unpack_dateparmStatus();
        // IF DATEPARM-STATUS = '00'
        if (Cobol.compare(pack_dateparmStatus(), "00", CS) == 0) {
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
            // DISPLAY 'ERROR CLOSING DATE PARM FILE'
            Sysout.display("ERROR CLOSING DATE PARM FILE");
            // MOVE DATEPARM-STATUS TO IO-STATUS
            pack_ioStatus();
            pack_dateparmStatus();
            Cobol.move(dateparmStatus, ioStatus, CS);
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
