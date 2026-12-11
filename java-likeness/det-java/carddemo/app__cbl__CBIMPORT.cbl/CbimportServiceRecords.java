package com.gitgalaxy.modernized.service;

import java.math.BigDecimal;

/** Java 17 record DTOs for COBOL 01-level storage groups in {@link CbimportService}. */
public final class CbimportServiceRecords {

    private CbimportServiceRecords() {}

    /** COBOL 01 WS-FILE-STATUS-AREA (WORKING-STORAGE). */
    public record WsFileStatusArea(String wsExportStatus, String wsCustomerStatus, String wsAccountStatus, String wsXrefStatus, String wsTransactionStatus, String wsCardStatus, String wsErrorStatus) {}

    /** COBOL 01 WS-IMPORT-CONTROL (WORKING-STORAGE). */
    public record WsImportControl(String wsImportDate, String wsImportTime) {}

    /** COBOL 01 WS-IMPORT-STATISTICS (WORKING-STORAGE). */
    public record WsImportStatistics(BigDecimal wsTotalRecordsRead, BigDecimal wsCustomerRecordsImported, BigDecimal wsAccountRecordsImported, BigDecimal wsXrefRecordsImported, BigDecimal wsTranRecordsImported, BigDecimal wsCardRecordsImported, BigDecimal wsErrorRecordsWritten, BigDecimal wsUnknownRecordTypeCount) {}

    /** COBOL 01 WS-ERROR-RECORD (WORKING-STORAGE). */
    public record WsErrorRecord(String errTimestamp, String errRecordType, BigDecimal errSequence, String errMessage) {}

}
