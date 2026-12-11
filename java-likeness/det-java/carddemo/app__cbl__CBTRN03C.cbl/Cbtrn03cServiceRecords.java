package com.gitgalaxy.modernized.service;

import java.math.BigDecimal;

/** Java 17 record DTOs for COBOL 01-level storage groups in {@link Cbtrn03cService}. */
public final class Cbtrn03cServiceRecords {

    private Cbtrn03cServiceRecords() {}

    /** COBOL 01 TRAN-RECORD (WORKING-STORAGE). */
    public record TranRecord(String tranId, String tranTypeCd, BigDecimal tranCatCd, String tranSource, String tranDesc, BigDecimal tranAmt, BigDecimal tranMerchantId, String tranMerchantName, String tranMerchantCity, String tranMerchantZip, String tranCardNum, String tranOrigTs, String tranProcTs) {}

    /** COBOL 01 TRANFILE-STATUS (WORKING-STORAGE). */
    public record TranfileStatus(String tranfileStat1, String tranfileStat2) {}

    /** COBOL 01 CARD-XREF-RECORD (WORKING-STORAGE). */
    public record CardXrefRecord(String xrefCardNum, BigDecimal xrefCustId, BigDecimal xrefAcctId) {}

    /** COBOL 01 CARDXREF-STATUS (WORKING-STORAGE). */
    public record CardxrefStatus(String cardxrefStat1, String cardxrefStat2) {}

    /** COBOL 01 TRAN-TYPE-RECORD (WORKING-STORAGE). */
    public record TranTypeRecord(String tranType, String tranTypeDesc) {}

    /** COBOL 01 TRANTYPE-STATUS (WORKING-STORAGE). */
    public record TrantypeStatus(String trantypeStat1, String trantypeStat2) {}

    /** COBOL 01 TRAN-CAT-RECORD (WORKING-STORAGE). */
    public record TranCatRecord(String tranTypeCd, BigDecimal tranCatCd, String tranCatTypeDesc) {}

    /** COBOL 01 TRANCATG-STATUS (WORKING-STORAGE). */
    public record TrancatgStatus(String trancatgStat1, String trancatgStat2) {}

    /** COBOL 01 REPORT-NAME-HEADER (WORKING-STORAGE). */
    public record ReportNameHeader(String reptShortName, String reptLongName, String reptDateHeader, String reptStartDate, String reptEndDate) {}

    /** COBOL 01 TRANSACTION-DETAIL-REPORT (WORKING-STORAGE). */
    public record TransactionDetailReport(String tranReportTransId, String tranReportAccountId, String tranReportTypeCd, String tranReportTypeDesc, BigDecimal tranReportCatCd, String tranReportCatDesc, String tranReportSource, String tranReportAmt) {}

    /** COBOL 01 REPORT-PAGE-TOTALS (WORKING-STORAGE). */
    public record ReportPageTotals(String reptPageTotal) {}

    /** COBOL 01 REPORT-ACCOUNT-TOTALS (WORKING-STORAGE). */
    public record ReportAccountTotals(String reptAccountTotal) {}

    /** COBOL 01 REPORT-GRAND-TOTALS (WORKING-STORAGE). */
    public record ReportGrandTotals(String reptGrandTotal) {}

    /** COBOL 01 TRANREPT-STATUS (WORKING-STORAGE). */
    public record TranreptStatus(String reptfileStat1, String reptfileStat2) {}

    /** COBOL 01 DATEPARM-STATUS (WORKING-STORAGE). */
    public record DateparmStatus(String dateparmStat1, String dateparmStat2) {}

    /** COBOL 01 WS-DATEPARM-RECORD (WORKING-STORAGE). */
    public record WsDateparmRecord(String wsStartDate, String wsEndDate) {}

    /** COBOL 01 WS-REPORT-VARS (WORKING-STORAGE). */
    public record WsReportVars(String wsFirstTime, BigDecimal wsLineCounter, BigDecimal wsPageSize, String wsBlankLine, BigDecimal wsPageTotal, BigDecimal wsAccountTotal, BigDecimal wsGrandTotal, String wsCurrCardNum) {}

    /** COBOL 01 IO-STATUS (WORKING-STORAGE). */
    public record IoStatus(String ioStat1, String ioStat2) {}

    /** COBOL 01 IO-STATUS-04 (WORKING-STORAGE). */
    public record IoStatus04(BigDecimal ioStatus0401, BigDecimal ioStatus0403) {}

}
