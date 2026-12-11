package com.gitgalaxy.modernized.service;

import java.math.BigDecimal;

/** Java 17 record DTOs for COBOL 01-level storage groups in {@link DelaccService}. */
public final class DelaccServiceRecords {

    private DelaccServiceRecords() {}

    /** COBOL 01 HOST-ACCOUNT-ROW (WORKING-STORAGE). */
    public record HostAccountRow(String hvAccountEyecatcher, String hvAccountCustNo, String hvAccountSortcode, String hvAccountAccNo, String hvAccountAccType, BigDecimal hvAccountIntRate, String hvAccountOpened, long hvAccountOverdraftLim, String hvAccountLastStmt, String hvAccountNextStmt, BigDecimal hvAccountAvailBal, BigDecimal hvAccountActualBal) {}

    /** COBOL 01 HOST-PROCTRAN-ROW (WORKING-STORAGE). */
    public record HostProctranRow(String hvProctranEyecatcher, String hvProctranSortCode, String hvProctranAccNumber, String hvProctranDate, String hvProctranTime, String hvProctranRef, String hvProctranType, String hvProctranDesc, BigDecimal hvProctranAmount) {}

    /** COBOL 01 SQLCA (WORKING-STORAGE). */
    public record Sqlca(String sqlcaid, long sqlcabc, long sqlcode, long sqlerrml, String sqlerrmc, String sqlerrp, String sqlwarn0, String sqlwarn1, String sqlwarn2, String sqlwarn3, String sqlwarn4, String sqlwarn5, String sqlwarn6, String sqlwarn7, String sqlwarn8, String sqlwarn9, String sqlwarna, String sqlstate) {}

    /** COBOL 01 WS-CICS-WORK-AREA (WORKING-STORAGE). */
    public record WsCicsWorkArea(long wsCicsResp, long wsCicsResp2, BigDecimal wsEibrespDisplay) {}

    /** COBOL 01 OUTPUT-DATA (WORKING-STORAGE). */
    public record OutputData(String accountEyeCatcher, BigDecimal accountCustNo, BigDecimal accountSortCode, BigDecimal accountNumber, String accountType, BigDecimal accountInterestRate, BigDecimal accountOpened, BigDecimal accountOpenedDay, BigDecimal accountOpenedMonth, BigDecimal accountOpenedYear, BigDecimal accountOverdraftLimit, BigDecimal accountLastStmtDate, BigDecimal accountLastStmtDay, BigDecimal accountLastStmtMonth, BigDecimal accountLastStmtYear, BigDecimal accountNextStmtDate, BigDecimal accountNextStmtDay, BigDecimal accountNextStmtMonth, BigDecimal accountNextStmtYear, BigDecimal accountAvailableBalance, BigDecimal accountActualBalance) {}

    /** COBOL 01 RETURNED-DATA (WORKING-STORAGE). */
    public record ReturnedData(String returnedEyeCatcher, BigDecimal returnedCustNo, BigDecimal returnedSortCode, BigDecimal returnedNumber, String returnedType, BigDecimal returnedInterestRate, BigDecimal returnedOpened, BigDecimal returnedOverdraftLimit, BigDecimal returnedLastStmtDate, BigDecimal returnedNextStmtDate, BigDecimal returnedAvailableBalance, BigDecimal returnedActualBalance) {}

    /** COBOL 01 DB2-DATE-REFORMAT (WORKING-STORAGE). */
    public record Db2DateReformat(BigDecimal db2DateRefYr, BigDecimal db2DateRefMnth, BigDecimal db2DateRefDay) {}

    /** COBOL 01 ACCOUNT-KEY-RID (WORKING-STORAGE). */
    public record AccountKeyRid(BigDecimal requiredSortCode, BigDecimal requiredAccNum) {}

    /** COBOL 01 WS-ORIG-DATE-GRP-X (WORKING-STORAGE). */
    public record WsOrigDateGrpX(String wsOrigDateDdX, String wsOrigDateMmX, String wsOrigDateYyyyX) {}

    /** COBOL 01 ACCOUNT-CONTROL (WORKING-STORAGE). */
    public record AccountControl(String accountControlEyeCatcher, BigDecimal accountControlSortCode, BigDecimal accountControlNumber, BigDecimal numberOfAccounts, BigDecimal lastAccountNumber, String accountControlSuccessFlag, String accountControlFailCode) {}

    /** COBOL 01 WS-TIME-DATA (WORKING-STORAGE). */
    public record WsTimeData(BigDecimal wsTimeNow, BigDecimal wsTimeNowGrpHh, BigDecimal wsTimeNowGrpMm, BigDecimal wsTimeNowGrpSs) {}

    /** COBOL 01 ABNDINFO-REC (WORKING-STORAGE). */
    public record AbndinfoRec(BigDecimal abndUtimeKey, BigDecimal abndTasknoKey, String abndApplid, String abndTranid, String abndDate, String abndTime, String abndCode, String abndProgram, BigDecimal abndRespcode, BigDecimal abndResp2code, BigDecimal abndSqlcode, String abndFreeform) {}

}
