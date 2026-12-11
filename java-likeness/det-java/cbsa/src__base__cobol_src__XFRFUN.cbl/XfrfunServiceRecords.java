package com.gitgalaxy.modernized.service;

import java.math.BigDecimal;

/** Java 17 record DTOs for COBOL 01-level storage groups in {@link XfrfunService}. */
public final class XfrfunServiceRecords {

    private XfrfunServiceRecords() {}

    /** COBOL 01 HOST-ACCOUNT-ROW (WORKING-STORAGE). */
    public record HostAccountRow(String hvAccountEyecatcher, String hvAccountCustNo, String hvAccountSortcode, String hvAccountAccNo, String hvAccountAccType, BigDecimal hvAccountIntRate, String hvAccountOpened, long hvAccountOverdraftLim, String hvAccountLastStmt, String hvAccountNextStmt, BigDecimal hvAccountAvailBal, BigDecimal hvAccountActualBal) {}

    /** COBOL 01 HOST-PROCTRAN-ROW (WORKING-STORAGE). */
    public record HostProctranRow(String hvProctranEyecatcher, String hvProctranSortCode, String hvProctranAccNumber, String hvProctranDate, String hvProctranTime, String hvProctranRef, String hvProctranType, String hvProctranDesc, BigDecimal hvProctranAmount) {}

    /** COBOL 01 SQLCA (WORKING-STORAGE). */
    public record Sqlca(String sqlcaid, long sqlcabc, long sqlcode, long sqlerrml, String sqlerrmc, String sqlerrp, String sqlwarn0, String sqlwarn1, String sqlwarn2, String sqlwarn3, String sqlwarn4, String sqlwarn5, String sqlwarn6, String sqlwarn7, String sqlwarn8, String sqlwarn9, String sqlwarna, String sqlstate) {}

    /** COBOL 01 WS-CICS-WORK-AREA (WORKING-STORAGE). */
    public record WsCicsWorkArea(long wsCicsResp, long wsCicsResp2) {}

    /** COBOL 01 DB2-DATE-REFORMAT (LOCAL-STORAGE). */
    public record Db2DateReformat(BigDecimal db2DateRefYr, BigDecimal db2DateRefMnth, BigDecimal db2DateRefDay) {}

    /** COBOL 01 WS-ACC-DATA (LOCAL-STORAGE). */
    public record WsAccData(String accountEyeCatcher, BigDecimal accountCustNo, BigDecimal accountSortCode, BigDecimal accountNumber, String accountType, BigDecimal accountInterestRate, BigDecimal accountOpened, BigDecimal accountOpenedDay, BigDecimal accountOpenedMonth, BigDecimal accountOpenedYear, BigDecimal accountOverdraftLimit, BigDecimal accountLastStmtDate, BigDecimal accountLastStmtDay, BigDecimal accountLastStmtMonth, BigDecimal accountLastStmtYear, BigDecimal accountNextStmtDate, BigDecimal accountNextStmtDay, BigDecimal accountNextStmtMonth, BigDecimal accountNextStmtYear, BigDecimal accountAvailableBalance, BigDecimal accountActualBalance) {}

    /** COBOL 01 WS-ACC-DATA2 (LOCAL-STORAGE). */
    public record WsAccData2(String accountEyeCatcher, BigDecimal accountCustNo, BigDecimal accountSortCode, BigDecimal accountNumber, String accountType, BigDecimal accountInterestRate, BigDecimal accountOpened, BigDecimal accountOpenedDay, BigDecimal accountOpenedMonth, BigDecimal accountOpenedYear, BigDecimal accountOverdraftLimit, BigDecimal accountLastStmtDate, BigDecimal accountLastStmtDay, BigDecimal accountLastStmtMonth, BigDecimal accountLastStmtYear, BigDecimal accountNextStmtDate, BigDecimal accountNextStmtDay, BigDecimal accountNextStmtMonth, BigDecimal accountNextStmtYear, BigDecimal accountAvailableBalance, BigDecimal accountActualBalance) {}

    /** COBOL 01 DESIRED-ACC-KEY (LOCAL-STORAGE). */
    public record DesiredAccKey(BigDecimal desiredSortCode, BigDecimal desiredAccNo) {}

    /** COBOL 01 WS-ORIG-DATE-GRP-X (LOCAL-STORAGE). */
    public record WsOrigDateGrpX(String wsOrigDateDdX, String wsOrigDateMmX, String wsOrigDateYyyyX) {}

    /** COBOL 01 WS-REJ-REAS (LOCAL-STORAGE). */
    public record WsRejReas(String wsReasonText, BigDecimal wsToAcc) {}

    /** COBOL 01 WS-PROC-REAS (LOCAL-STORAGE). */
    public record WsProcReas(String wsProcText, BigDecimal wsProcTo) {}

    /** COBOL 01 WS-TESTING-DB-NAME (LOCAL-STORAGE). */
    public record WsTestingDbName(String wsTestingType, String wsTestingTableName) {}

    /** COBOL 01 SQLDA (LOCAL-STORAGE). */
    public record Sqlda(String sqldaid, long sqldabc, long sqln, long sqld, long sqltype, long sqllen, long sqlnamel, String sqlnamec) {}

    /** COBOL 01 STMTBUF (LOCAL-STORAGE). */
    public record Stmtbuf(long stmtlen, String stmttxt) {}

    /** COBOL 01 STMTBUF2 (LOCAL-STORAGE). */
    public record Stmtbuf2(long stmtlen2, String stmttxt2) {}

    /** COBOL 01 DISP-LOT (LOCAL-STORAGE). */
    public record DispLot(String dispSign, BigDecimal dispSqlcd) {}

    /** COBOL 01 WS-WANTED (LOCAL-STORAGE). */
    public record WsWanted(long varLen, String varTxt) {}

    /** COBOL 01 WS-WANTED2 (LOCAL-STORAGE). */
    public record WsWanted2(long varLen2, String varTxt2) {}

    /** COBOL 01 WS-PASSED-DATA (LOCAL-STORAGE). */
    public record WsPassedData(String wsTestKey, BigDecimal wsSortCode, String wsCustomerRangeTop, String wsCustomerRangeMiddle, String wsCustomerRangeBottom) {}

    /** COBOL 01 WS-TIME-DATA (LOCAL-STORAGE). */
    public record WsTimeData(BigDecimal wsTimeNow, BigDecimal wsTimeNowGrpHh, BigDecimal wsTimeNowGrpMm, BigDecimal wsTimeNowGrpSs) {}

    /** COBOL 01 ABNDINFO-REC (LOCAL-STORAGE). */
    public record AbndinfoRec(BigDecimal abndUtimeKey, BigDecimal abndTasknoKey, String abndApplid, String abndTranid, String abndDate, String abndTime, String abndCode, String abndProgram, BigDecimal abndRespcode, BigDecimal abndResp2code, BigDecimal abndSqlcode, String abndFreeform) {}

}
