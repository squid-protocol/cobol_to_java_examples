package com.gitgalaxy.modernized.service;

import java.math.BigDecimal;

/** Java 17 record DTOs for COBOL 01-level storage groups in {@link CustctrlService}. */
public final class CustctrlServiceRecords {

    private CustctrlServiceRecords() {}

    /** COBOL 01 CUSTOMER-KY (LOCAL-STORAGE). */
    public record CustomerKy(BigDecimal requiredSortCode, BigDecimal requiredCustNumber) {}

    /** COBOL 01 WS-PASSED-DATA (LOCAL-STORAGE). */
    public record WsPassedData(String wsTestKey, BigDecimal wsSortCode, String wsCustomerRangeTop, String wsCustomerRangeMiddle, String wsCustomerRangeBottom) {}

    /** COBOL 01 WS-SORT-DIV (LOCAL-STORAGE). */
    public record WsSortDiv(String wsSortDiv1, String wsSortDiv2, String wsSortDiv3) {}

    /** COBOL 01 CUSTOMER-KY2 (LOCAL-STORAGE). */
    public record CustomerKy2(BigDecimal requiredSortCode2, BigDecimal requiredCustNumber2) {}

    /** COBOL 01 SQLCA (LOCAL-STORAGE). */
    public record Sqlca(String sqlcaid, long sqlcabc, long sqlcode, long sqlerrml, String sqlerrmc, String sqlerrp, String sqlwarn0, String sqlwarn1, String sqlwarn2, String sqlwarn3, String sqlwarn4, String sqlwarn5, String sqlwarn6, String sqlwarn7, String sqlwarn8, String sqlwarn9, String sqlwarna, String sqlstate) {}

    /** COBOL 01 WS-ORIG-DATE-GRP-X (LOCAL-STORAGE). */
    public record WsOrigDateGrpX(String wsOrigDateDdX, String wsOrigDateMmX, String wsOrigDateYyyyX) {}

    /** COBOL 01 WS-TIME-DATA (LOCAL-STORAGE). */
    public record WsTimeData(BigDecimal wsTimeNow, BigDecimal wsTimeNowGrpHh, BigDecimal wsTimeNowGrpMm, BigDecimal wsTimeNowGrpSs) {}

    /** COBOL 01 ABNDINFO-REC (LOCAL-STORAGE). */
    public record AbndinfoRec(BigDecimal abndUtimeKey, BigDecimal abndTasknoKey, String abndApplid, String abndTranid, String abndDate, String abndTime, String abndCode, String abndProgram, BigDecimal abndRespcode, BigDecimal abndResp2code, BigDecimal abndSqlcode, String abndFreeform) {}

}
