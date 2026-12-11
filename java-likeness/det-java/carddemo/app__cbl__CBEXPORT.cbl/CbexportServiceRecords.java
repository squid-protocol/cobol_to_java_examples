package com.gitgalaxy.modernized.service;

import java.math.BigDecimal;

/** Java 17 record DTOs for COBOL 01-level storage groups in {@link CbexportService}. */
public final class CbexportServiceRecords {

    private CbexportServiceRecords() {}

    /** COBOL 01 WS-FILE-STATUS-AREA (WORKING-STORAGE). */
    public record WsFileStatusArea(String wsCustomerStatus, String wsAccountStatus, String wsXrefStatus, String wsTransactionStatus, String wsCardStatus, String wsExportStatus) {}

    /** COBOL 01 WS-EXPORT-CONTROL (WORKING-STORAGE). */
    public record WsExportControl(String wsExportDate, String wsExportTime, String wsFormattedTimestamp, BigDecimal wsSequenceCounter) {}

    /** COBOL 01 WS-TIMESTAMP-FIELDS (WORKING-STORAGE). */
    public record WsTimestampFields(BigDecimal wsCurrYear, BigDecimal wsCurrMonth, BigDecimal wsCurrDay, BigDecimal wsCurrHour, BigDecimal wsCurrMinute, BigDecimal wsCurrSecond, BigDecimal wsCurrHundredth) {}

    /** COBOL 01 WS-EXPORT-STATISTICS (WORKING-STORAGE). */
    public record WsExportStatistics(BigDecimal wsCustomerRecordsExported, BigDecimal wsAccountRecordsExported, BigDecimal wsXrefRecordsExported, BigDecimal wsTranRecordsExported, BigDecimal wsCardRecordsExported, BigDecimal wsTotalRecordsExported) {}

}
