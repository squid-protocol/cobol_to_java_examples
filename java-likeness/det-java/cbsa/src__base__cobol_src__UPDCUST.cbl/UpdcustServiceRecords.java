package com.gitgalaxy.modernized.service;

import java.math.BigDecimal;

/** Java 17 record DTOs for COBOL 01-level storage groups in {@link UpdcustService}. */
public final class UpdcustServiceRecords {

    private UpdcustServiceRecords() {}

    /** COBOL 01 WS-CICS-WORK-AREA (WORKING-STORAGE). */
    public record WsCicsWorkArea(long wsCicsResp, long wsCicsResp2) {}

    /** COBOL 01 DB2-DATE-REFORMAT (LOCAL-STORAGE). */
    public record Db2DateReformat(BigDecimal db2DateRefYr, BigDecimal db2DateRefMnth, BigDecimal db2DateRefDay) {}

    /** COBOL 01 WS-CUST-DATA (LOCAL-STORAGE). */
    public record WsCustData(String customerEyecatcher, BigDecimal customerSortcode, BigDecimal customerNumber, String customerName, String customerAddress, BigDecimal customerDateOfBirth, BigDecimal customerBirthDay, BigDecimal customerBirthMonth, BigDecimal customerBirthYear, BigDecimal customerCreditScore, BigDecimal customerCsReviewDate, BigDecimal customerCsReviewDay, BigDecimal customerCsReviewMonth, BigDecimal customerCsReviewYear) {}

    /** COBOL 01 DESIRED-CUST-KEY (LOCAL-STORAGE). */
    public record DesiredCustKey(BigDecimal desiredSortCode, BigDecimal desiredCustno) {}

    /** COBOL 01 WS-ORIG-DATE-GRP-X (LOCAL-STORAGE). */
    public record WsOrigDateGrpX(String wsOrigDateDdX, String wsOrigDateMmX, String wsOrigDateYyyyX) {}

    /** COBOL 01 WS-PASSED-DATA (LOCAL-STORAGE). */
    public record WsPassedData(String wsTestKey, BigDecimal wsSortCode, String wsCustomerRangeTop, String wsCustomerRangeMiddle, String wsCustomerRangeBottom) {}

    /** COBOL 01 WS-SORT-DIV (LOCAL-STORAGE). */
    public record WsSortDiv(String wsSortDiv1, String wsSortDiv2, String wsSortDiv3) {}

    /** COBOL 01 CUSTOMER-KY (LOCAL-STORAGE). */
    public record CustomerKy(BigDecimal requiredSortCode, BigDecimal requiredAccNum) {}

    /** COBOL 01 WS-TIME-DATA (LOCAL-STORAGE). */
    public record WsTimeData(BigDecimal wsTimeNow, BigDecimal wsTimeNowGrpHh, BigDecimal wsTimeNowGrpMm, BigDecimal wsTimeNowGrpSs) {}

    /** COBOL 01 ABNDINFO-REC (LOCAL-STORAGE). */
    public record AbndinfoRec(BigDecimal abndUtimeKey, BigDecimal abndTasknoKey, String abndApplid, String abndTranid, String abndDate, String abndTime, String abndCode, String abndProgram, BigDecimal abndRespcode, BigDecimal abndResp2code, BigDecimal abndSqlcode, String abndFreeform) {}

}
