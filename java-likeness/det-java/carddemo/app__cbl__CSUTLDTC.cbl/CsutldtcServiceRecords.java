package com.gitgalaxy.modernized.service;

/** Java 17 record DTOs for COBOL 01-level storage groups in {@link CsutldtcService}. */
public final class CsutldtcServiceRecords {

    private CsutldtcServiceRecords() {}

    /** COBOL 01 WS-DATE-TO-TEST (WORKING-STORAGE). */
    public record WsDateToTest(long vstringLength) {}

    /** COBOL 01 WS-DATE-FORMAT (WORKING-STORAGE). */
    public record WsDateFormat(long vstringLength) {}

    /** COBOL 01 WS-MESSAGE (WORKING-STORAGE). */
    public record WsMessage(String wsSeverity, String wsMsgNo, String wsResult, String wsDate, String wsDateFmt) {}

    /** COBOL 01 FEEDBACK-CODE (WORKING-STORAGE). */
    public record FeedbackCode(long severity, long msgNo, long classCode, long causeCode, String caseSevCtl, String facilityId, long iSInfo) {}

}
