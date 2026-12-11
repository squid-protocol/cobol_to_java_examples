package com.gitgalaxy.modernized.service;

import java.math.BigDecimal;

/** Java 17 record DTOs for COBOL 01-level storage groups in {@link CrecustService}. */
public final class CrecustServiceRecords {

    private CrecustServiceRecords() {}

    /** COBOL 01 HOST-PROCTRAN-ROW (WORKING-STORAGE). */
    public record HostProctranRow(String hvProctranEyecatcher, String hvProctranSortCode, String hvProctranAccNumber, String hvProctranDate, String hvProctranTime, String hvProctranRef, String hvProctranType, String hvProctranDesc, BigDecimal hvProctranAmount) {}

    /** COBOL 01 SQLCA (WORKING-STORAGE). */
    public record Sqlca(String sqlcaid, long sqlcabc, long sqlcode, long sqlerrml, String sqlerrmc, String sqlerrp, String sqlwarn0, String sqlwarn1, String sqlwarn2, String sqlwarn3, String sqlwarn4, String sqlwarn5, String sqlwarn6, String sqlwarn7, String sqlwarn8, String sqlwarn9, String sqlwarna, String sqlstate) {}

    /** COBOL 01 WS-CICS-WORK-AREA (WORKING-STORAGE). */
    public record WsCicsWorkArea(long wsCicsResp, long wsCicsResp2) {}

    /** COBOL 01 WS-TIME-DATA (WORKING-STORAGE). */
    public record WsTimeData(BigDecimal wsTimeNow, BigDecimal wsTimeNowGrpHh, BigDecimal wsTimeNowGrpMm, BigDecimal wsTimeNowGrpSs) {}

    /** COBOL 01 ABNDINFO-REC (WORKING-STORAGE). */
    public record AbndinfoRec(BigDecimal abndUtimeKey, BigDecimal abndTasknoKey, String abndApplid, String abndTranid, String abndDate, String abndTime, String abndCode, String abndProgram, BigDecimal abndRespcode, BigDecimal abndResp2code, BigDecimal abndSqlcode, String abndFreeform) {}

    /** COBOL 01 OUTPUT-DATA (LOCAL-STORAGE). */
    public record OutputData(String customerEyecatcher, BigDecimal customerSortcode, BigDecimal customerNumber, String customerName, String customerAddress, BigDecimal customerDateOfBirth, BigDecimal customerBirthDay, BigDecimal customerBirthMonth, BigDecimal customerBirthYear, BigDecimal customerCreditScore, BigDecimal customerCsReviewDate, BigDecimal customerCsReviewDay, BigDecimal customerCsReviewMonth, BigDecimal customerCsReviewYear) {}

    /** COBOL 01 RETURN-DATA (LOCAL-STORAGE). */
    public record ReturnData(String returnDataEyecatcher, BigDecimal returnDataNumber, String returnDataName, String returnDataAddress, BigDecimal returnDataDateOfBirth) {}

    /** COBOL 01 CUSTOMER-KY (LOCAL-STORAGE). */
    public record CustomerKy(BigDecimal requiredSortCode, BigDecimal requiredCustNumber) {}

    /** COBOL 01 NCS-CUST-NO-STUFF (LOCAL-STORAGE). */
    public record NcsCustNoStuff(String ncsCustNoActName, String ncsCustNoTestSort, String ncsCustNoFill, BigDecimal ncsCustNoInc, BigDecimal ncsCustNoValue, String ncsCustNoResp) {}

    /** COBOL 01 WS-ORIG-DATE-GRP-X (LOCAL-STORAGE). */
    public record WsOrigDateGrpX(String wsOrigDateDdX, String wsOrigDateMmX, String wsOrigDateYyyyX) {}

    /** COBOL 01 CUSTOMER-KY2 (LOCAL-STORAGE). */
    public record CustomerKy2(BigDecimal requiredSortCode2, BigDecimal requiredCustNumber2) {}

    /** COBOL 01 WS-CHILD-TOKENS (LOCAL-STORAGE). */
    public record WsChildTokens(String wsAnyChildTkn, String wsAnyChildFetchTkn) {}

    /** COBOL 01 WS-CHILD-ARRAY (LOCAL-STORAGE). */
    public record WsChildArray(String wsChildChan, String wsChildTkn) {}

    /** COBOL 01 WS-RECEIVE-CHILD-ARRAY (LOCAL-STORAGE). */
    public record WsReceiveChildArray(String wsReceiveChildChan) {}

    /** COBOL 01 WS-CHILD-DATA (LOCAL-STORAGE). */
    public record WsChildData(String wsChildDataEyecatcher, BigDecimal wsChildDataSortcode, BigDecimal wsChildDataNumber, String wsChildDataName, String wsChildDataAddress, BigDecimal wsChildDataDateOfBirth, BigDecimal wsChildDataBirthDay, BigDecimal wsChildDataBirthMonth, BigDecimal wsChildDataBirthYear, BigDecimal wsChildDataCreditScore, BigDecimal wsChildDataCsReviewDate, String wsChildDataSuccess, String wsChildDataFailCode) {}

    /** COBOL 01 WS-CICSTS-LEVEL-DATA (LOCAL-STORAGE). */
    public record WsCicstsLevelData(String wsCicstslevel, BigDecimal wsCicstsLevelNumVv, BigDecimal wsCicstsLevelNumRr, BigDecimal wsCicstsLevelNumMm) {}

    /** COBOL 01 WS-CURRENT-DATE-DATA (LOCAL-STORAGE). */
    public record WsCurrentDateData(BigDecimal wsCurrentYyyy, BigDecimal wsCurrentMm, BigDecimal wsCurrentDd, BigDecimal wsCurrentHours, BigDecimal wsCurrentMins, BigDecimal wsCurrentSecs, BigDecimal wsCurrentMilli, BigDecimal wsDifferenceFromGmt) {}

    /** COBOL 01 DATE-OF-BIRTH-FORMAT (LOCAL-STORAGE). */
    public record DateOfBirthFormat(long dateOfBirthFormatLength, String dateOfBirthFormatText) {}

    /** COBOL 01 DATE-OF-BIRTH-FOR-CEEDAYS (LOCAL-STORAGE). */
    public record DateOfBirthForCeedays(long dateOfBirthCeedaysLength, BigDecimal ceedaysYear, BigDecimal ceedaysMonth, BigDecimal ceedaysDay) {}

    /** COBOL 01 FC (LOCAL-STORAGE). */
    public record Fc(long severity, long msgNo, long classCode, long causeCode, String caseSevCtl, String facilityId, long iSInfo) {}

    /** COBOL 01 WS-TODAY-GREGORIAN (LOCAL-STORAGE). */
    public record WsTodayGregorian(BigDecimal wsTodayGYear, BigDecimal wsTodayGMonth, BigDecimal wsTodayGDay, BigDecimal wsTodayGHours, BigDecimal wsTodayGMinutes, BigDecimal wsTodayGSeconds, BigDecimal wsTodayGMilliseconds) {}

    /** COBOL 01 CHRDATE (LOCAL-STORAGE). */
    public record Chrdate(long vstringLength) {}

    /** COBOL 01 PICSTR (LOCAL-STORAGE). */
    public record Picstr(long vstringLength) {}

    /** COBOL 01 CUSTOMER-CONTROL (LOCAL-STORAGE). */
    public record CustomerControl(String customerControlEyecatcher, BigDecimal customerControlSortcode, BigDecimal customerControlNumber, BigDecimal numberOfCustomers, BigDecimal lastCustomerNumber, String customerControlSuccessFlag, String customerControlFailCode) {}

}
