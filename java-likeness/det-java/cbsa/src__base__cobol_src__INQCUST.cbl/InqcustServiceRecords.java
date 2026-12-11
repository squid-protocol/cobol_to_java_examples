package com.gitgalaxy.modernized.service;

import java.math.BigDecimal;

/** Java 17 record DTOs for COBOL 01-level storage groups in {@link InqcustService}. */
public final class InqcustServiceRecords {

    private InqcustServiceRecords() {}

    /** COBOL 01 WS-CICS-WORK-AREA (WORKING-STORAGE). */
    public record WsCicsWorkArea(long wsCicsResp, long wsCicsResp2) {}

    /** COBOL 01 OUTPUT-DATA (LOCAL-STORAGE). */
    public record OutputData(String customerEyecatcher, BigDecimal customerSortcode, BigDecimal customerNumber, String customerName, String customerAddress, BigDecimal customerDateOfBirth, BigDecimal customerBirthDay, BigDecimal customerBirthMonth, BigDecimal customerBirthYear, BigDecimal customerCreditScore, BigDecimal customerCsReviewDate, BigDecimal customerCsReviewDay, BigDecimal customerCsReviewMonth, BigDecimal customerCsReviewYear) {}

    /** COBOL 01 CUSTOMER-KY (LOCAL-STORAGE). */
    public record CustomerKy(BigDecimal requiredSortCode, BigDecimal requiredCustNumber) {}

    /** COBOL 01 CUSTOMER-KY2 (LOCAL-STORAGE). */
    public record CustomerKy2(BigDecimal requiredSortCode2, BigDecimal requiredCustNumber2) {}

    /** COBOL 01 NCS-CUST-NO-STUFF (LOCAL-STORAGE). */
    public record NcsCustNoStuff(String ncsCustNoActName, String ncsCustNoTestSort, String ncsCustNoFill, BigDecimal ncsCustNoInc, BigDecimal ncsCustNoValue, String ncsCustNoResp) {}

    /** COBOL 01 WS-PASSED-DATA (LOCAL-STORAGE). */
    public record WsPassedData(String wsTestKey, BigDecimal wsSortCode, String wsCustomerRangeTop, String wsCustomerRangeMiddle, String wsCustomerRangeBottom) {}

    /** COBOL 01 WS-SORT-DIV (LOCAL-STORAGE). */
    public record WsSortDiv(String wsSortDiv1, String wsSortDiv2, String wsSortDiv3) {}

    /** COBOL 01 VAR-REMIX (LOCAL-STORAGE). */
    public record VarRemix(String remixScode, BigDecimal remixScodeNum) {}

    /** COBOL 01 VAR-REMIX2 (LOCAL-STORAGE). */
    public record VarRemix2(String remix2CreditScr, BigDecimal remix2CreditScrNum) {}

    /** COBOL 01 WS-ORIG-DATE-GRP-X (LOCAL-STORAGE). */
    public record WsOrigDateGrpX(String wsOrigDateDdX, String wsOrigDateMmX, String wsOrigDateYyyyX) {}

    /** COBOL 01 WS-TIME-DATA (LOCAL-STORAGE). */
    public record WsTimeData(BigDecimal wsTimeNow, BigDecimal wsTimeNowGrpHh, BigDecimal wsTimeNowGrpMm, BigDecimal wsTimeNowGrpSs) {}

    /** COBOL 01 ABNDINFO-REC (LOCAL-STORAGE). */
    public record AbndinfoRec(BigDecimal abndUtimeKey, BigDecimal abndTasknoKey, String abndApplid, String abndTranid, String abndDate, String abndTime, String abndCode, String abndProgram, BigDecimal abndRespcode, BigDecimal abndResp2code, BigDecimal abndSqlcode, String abndFreeform) {}

}
