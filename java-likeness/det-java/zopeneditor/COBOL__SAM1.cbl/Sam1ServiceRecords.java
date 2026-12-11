package com.gitgalaxy.modernized.service;

import java.math.BigDecimal;

/** Java 17 record DTOs for COBOL 01-level storage groups in {@link Sam1Service}. */
public final class Sam1ServiceRecords {

    private Sam1ServiceRecords() {}

    /** COBOL 01 SYSTEM-DATE-AND-TIME (WORKING-STORAGE). */
    public record SystemDateAndTime(BigDecimal currentYear, BigDecimal currentMonth, BigDecimal currentDay, BigDecimal currentHour, BigDecimal currentMinute, BigDecimal currentSecond, BigDecimal currentHndsec) {}

    /** COBOL 01 REPORT-TOTALS (WORKING-STORAGE). */
    public record ReportTotals(BigDecimal numTranRecs, BigDecimal numTranErrors, BigDecimal numAddRequests, BigDecimal numAddProcessed, BigDecimal numUpdateRequests, BigDecimal numUpdateProcessed, BigDecimal numDeleteRequests, BigDecimal numDeleteProcessed, BigDecimal numCrunchRequests, BigDecimal numCrunchProcessed, BigDecimal numRptallRequests, BigDecimal numRptallProcessed, BigDecimal numGenRequests, BigDecimal numGenProcessed) {}

    /** COBOL 01 WS-FIELDS (WORKING-STORAGE). */
    public record WsFields(String wsCustfileStatus, String wsCustoutStatus, String wsTranfileStatus, String wsReportStatus, String wsTranEof, String wsTranOk, String wsCustFileOk, String wsCustFileEof, String wsTranMsg, String wsPrevTranKey, BigDecimal incrCustId, BigDecimal startCustId, BigDecimal maxCustId, String sam2) {}

    /** COBOL 01 WORK-VARIABLES (WORKING-STORAGE). */
    public record WorkVariables(BigDecimal i, long workNum) {}

    /** COBOL 01 WS-CUST-REC (WORKING-STORAGE). */
    public record WsCustRec(String wsCustId, String wsCustRecType, String wsCustName, BigDecimal wsCustAcctBalance, BigDecimal wsCustOrdersYtd, String wsCustAddr, String wsCustCity, String wsCustState, String wsCustCountry, String wsCustOccupation, String wsCustNotes, String wsCustData1, String wsCustData2) {}

    /** COBOL 01 WS-CUST-CONTACT-REC (WORKING-STORAGE). */
    public record WsCustContactRec(String wsCustContactId, String wsCustContactRecType, String wsCustContactName, String wsCustDescription, String wsCustContactInfo, String wsCustData3, String wsCustData4, String wsCustData5, String wsCustData6) {}

    /** COBOL 01 ERR-MSG-BAD-TRAN (WORKING-STORAGE). */
    public record ErrMsgBadTran(String errMsgData1, String errMsgData2) {}

    /** COBOL 01 ERR-MSG-BAD-TRAN-2 (WORKING-STORAGE). */
    public record ErrMsgBadTran2(String errMsgData3) {}

    /** COBOL 01 RPT-HEADER1 (WORKING-STORAGE). */
    public record RptHeader1(BigDecimal rptMm, BigDecimal rptDd, BigDecimal rptYy, BigDecimal rptHh, BigDecimal rptMin, BigDecimal rptSs) {}

    /** COBOL 01 RPT-TRAN-DETAIL1 (WORKING-STORAGE). */
    public record RptTranDetail1(String rptTranMsg1, String rptTranRecord) {}

    /** COBOL 01 RPT-STATS-DETAIL (WORKING-STORAGE). */
    public record RptStatsDetail(String rptTran, String rptNumTrans, String rptNumTranProc, String rptNumTranErr) {}

}
