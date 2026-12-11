package com.gitgalaxy.modernized.service;

import java.math.BigDecimal;

/** Java 17 record DTOs for COBOL 01-level storage groups in {@link Bnk1dcsService}. */
public final class Bnk1dcsServiceRecords {

    private Bnk1dcsServiceRecords() {}

    /** COBOL 01 WS-CICS-WORK-AREA (WORKING-STORAGE). */
    public record WsCicsWorkArea(long wsCicsResp, long wsCicsResp2) {}

    /** COBOL 01 WS-FAIL-INFO (WORKING-STORAGE). */
    public record WsFailInfo(String wsCicsFailMsg, BigDecimal wsCicsRespDisp, BigDecimal wsCicsResp2Disp) {}

    /** COBOL 01 SWITCHES (WORKING-STORAGE). */
    public record Switches(String validDataSw) {}

    /** COBOL 01 FLAGS (WORKING-STORAGE). */
    public record Flags(String sendFlag) {}

    /** COBOL 01 ACTION-ALPHA (WORKING-STORAGE). */
    public record ActionAlpha(BigDecimal actionNum) {}

    /** COBOL 01 COMM-DOB-SPLIT (WORKING-STORAGE). */
    public record CommDobSplit(BigDecimal commDobSplitDd, BigDecimal commDobSplitMm, BigDecimal commDobSplitYyyy) {}

    /** COBOL 01 COMM-ADDR-SPLIT (WORKING-STORAGE). */
    public record CommAddrSplit(String commAddrSplit1, String commAddrSplit2, String commAddrSplit3) {}

    /** COBOL 01 COMM-DOB-UPD-FORMAT (WORKING-STORAGE). */
    public record CommDobUpdFormat(String commDobxDd, String commDobxMm, String commDobxYyyy, BigDecimal commDob9Dd, BigDecimal commDob9Mm, BigDecimal commDob9Yyyy) {}

    /** COBOL 01 COMM-CS-REVIEW-UPD-FORMAT (WORKING-STORAGE). */
    public record CommCsReviewUpdFormat(String commCsReviewxDd, String commCsReviewxMm, String commCsReviewxYyyy, BigDecimal commCsReview9Dd, BigDecimal commCsReview9Mm, BigDecimal commCsReview9Yyyy) {}

    /** COBOL 01 CREDIT-SCORE-UPD-FORMAT (WORKING-STORAGE). */
    public record CreditScoreUpdFormat(String creditScoreX, BigDecimal creditScore9) {}

    /** COBOL 01 COMM-ADDR-UPD-SPLIT (WORKING-STORAGE). */
    public record CommAddrUpdSplit(String commAddrUpd1, String commAddrUpd2, String commAddrUpd3) {}

    /** COBOL 01 INQCUST-COMMAREA (WORKING-STORAGE). */
    public record InqcustCommarea(String inqcustEye, String inqcustScode, BigDecimal inqcustCustno, String inqcustName, String inqcustAddr, BigDecimal inqcustDobDd, BigDecimal inqcustDobMm, BigDecimal inqcustDobYyyy, BigDecimal inqcustCreditScore, BigDecimal inqcustCsReviewDd, BigDecimal inqcustCsReviewMm, BigDecimal inqcustCsReviewYyyy, String inqcustInqSuccess, String inqcustInqFailCd) {}

    /** COBOL 01 DELCUS-COMMAREA (WORKING-STORAGE). */
    public record DelcusCommarea(String commEye, String commScode, String commCustno, String commName, String commAddr, BigDecimal commDob, BigDecimal commBirthDay, BigDecimal commBirthMonth, BigDecimal commBirthYear, BigDecimal commCreditScore, BigDecimal commCsReviewDate, BigDecimal commCsReviewDd, BigDecimal commCsReviewMm, BigDecimal commCsReviewYyyy, String commDelSuccess, String commDelFailCd) {}

    /** COBOL 01 UPDCUST-COMMAREA (WORKING-STORAGE). */
    public record UpdcustCommarea(String commEye, String commScode, String commCustno, String commName, String commAddr, BigDecimal commDob, BigDecimal commBirthDay, BigDecimal commBirthMonth, BigDecimal commBirthYear, BigDecimal commCreditScore, BigDecimal commCsReviewDate, BigDecimal commCsDay, BigDecimal commCsMonth, BigDecimal commCsYear, String commUpdSuccess, String commUpdFailCd) {}

    /** COBOL 01 WS-COMM-AREA (WORKING-STORAGE). */
    public record WsCommArea(long wsCommTerm, String wsCommEye, String wsCommScode, String wsCommCustno, String wsCommName, String wsCommAddr, BigDecimal wsCommDob, BigDecimal wsCommCreditScore, BigDecimal wsCommCsReviewDate, String wsCommDelSuccess, String wsCommDelFailCd, String wsCommUpdate) {}

    /** COBOL 01 WS-ORIG-DATE-GRP-X (WORKING-STORAGE). */
    public record WsOrigDateGrpX(String wsOrigDateDdX, String wsOrigDateMmX, String wsOrigDateYyyyX) {}

    /** COBOL 01 WS-TIME-DATA (WORKING-STORAGE). */
    public record WsTimeData(BigDecimal wsTimeNow, BigDecimal wsTimeNowGrpHh, BigDecimal wsTimeNowGrpMm, BigDecimal wsTimeNowGrpSs) {}

    /** COBOL 01 ABNDINFO-REC (WORKING-STORAGE). */
    public record AbndinfoRec(BigDecimal abndUtimeKey, BigDecimal abndTasknoKey, String abndApplid, String abndTranid, String abndDate, String abndTime, String abndCode, String abndProgram, BigDecimal abndRespcode, BigDecimal abndResp2code, BigDecimal abndSqlcode, String abndFreeform) {}

}
