package com.gitgalaxy.modernized.service;

import java.math.BigDecimal;

/** Java 17 record DTOs for COBOL 01-level storage groups in {@link CreaccService}. */
public final class CreaccServiceRecords {

    private CreaccServiceRecords() {}

    /** COBOL 01 HOST-ACCOUNT-ROW (WORKING-STORAGE). */
    public record HostAccountRow(String hvAccountEyecatcher, String hvAccountCustNo, String hvAccountSortcode, String hvAccountAccNo, String hvAccountAccType, BigDecimal hvAccountIntRate, String hvAccountOpened, String hvAccountOpenedDay, String hvAccountOpenedDelim1, String hvAccountOpenedMonth, String hvAccountOpenedDelim2, String hvAccountOpenedYear, long hvAccountOverdraftLim, String hvAccountLastStmt, String hvAccountLastStmtDay, String hvAccountLastStmtDelim1, String hvAccountLastStmtMonth, String hvAccountLastStmtDelim2, String hvAccountLastStmtYear, String hvAccountNextStmt, String hvAccountNextStmtDay, String hvAccountNextStmtDelim1, String hvAccountNextStmtMonth, String hvAccountNextStmtDelim2, String hvAccountNextStmtYear, BigDecimal hvAccountAvailBal, BigDecimal hvAccountActualBal) {}

    /** COBOL 01 HOST-PROCTRAN-ROW (WORKING-STORAGE). */
    public record HostProctranRow(String hvProctranEyecatcher, String hvProctranSortCode, String hvProctranAccNumber, String hvProctranDate, String hvProctranTime, String hvProctranRef, String hvProctranType, String hvProctranDesc, BigDecimal hvProctranAmount) {}

    /** COBOL 01 HOST-CONTROL-ROW (WORKING-STORAGE). */
    public record HostControlRow(String hvControlName, long hvControlValueNum, String hvControlValueStr) {}

    /** COBOL 01 SQLCA (WORKING-STORAGE). */
    public record Sqlca(String sqlcaid, long sqlcabc, long sqlcode, long sqlerrml, String sqlerrmc, String sqlerrp, String sqlwarn0, String sqlwarn1, String sqlwarn2, String sqlwarn3, String sqlwarn4, String sqlwarn5, String sqlwarn6, String sqlwarn7, String sqlwarn8, String sqlwarn9, String sqlwarna, String sqlstate) {}

    /** COBOL 01 WS-CICS-WORK-AREA (WORKING-STORAGE). */
    public record WsCicsWorkArea(long wsCicsResp, long wsCicsResp2, BigDecimal wsEibrespDisplay) {}

    /** COBOL 01 OUTPUT-DATA (LOCAL-STORAGE). */
    public record OutputData(String accountEyeCatcher, BigDecimal accountCustNo, BigDecimal accountSortCode, BigDecimal accountNumber, String accountType, BigDecimal accountInterestRate, BigDecimal accountOpened, BigDecimal accountOpenedDay, BigDecimal accountOpenedMonth, BigDecimal accountOpenedYear, BigDecimal accountOverdraftLimit, BigDecimal accountLastStmtDate, BigDecimal accountLastStmtDay, BigDecimal accountLastStmtMonth, BigDecimal accountLastStmtYear, BigDecimal accountNextStmtDate, BigDecimal accountNextStmtDay, BigDecimal accountNextStmtMonth, BigDecimal accountNextStmtYear, BigDecimal accountAvailableBalance, BigDecimal accountActualBalance) {}

    /** COBOL 01 OUTPUTC-DATA (LOCAL-STORAGE). */
    public record OutputcData(String customerEyecatcher, BigDecimal customerSortcode, BigDecimal customerNumber, String customerName, String customerAddress, BigDecimal customerDateOfBirth, BigDecimal customerBirthDay, BigDecimal customerBirthMonth, BigDecimal customerBirthYear, BigDecimal customerCreditScore, BigDecimal customerCsReviewDate, BigDecimal customerCsReviewDay, BigDecimal customerCsReviewMonth, BigDecimal customerCsReviewYear) {}

    /** COBOL 01 RETURN-DATA (LOCAL-STORAGE). */
    public record ReturnData(String returnDataEyecatcher, BigDecimal returnDataNumber, String returnDataName, String returnDataAddress, BigDecimal returnDataDateOfBirth) {}

    /** COBOL 01 CUSTOMER-KY (LOCAL-STORAGE). */
    public record CustomerKy(BigDecimal requiredSortCode, BigDecimal requiredCustNumber) {}

    /** COBOL 01 ACCOUNT-KY (LOCAL-STORAGE). */
    public record AccountKy(BigDecimal requiredSortCode2, BigDecimal requiredAccNumber) {}

    /** COBOL 01 NCS-ACC-NO-STUFF (LOCAL-STORAGE). */
    public record NcsAccNoStuff(String ncsAccNoActName, String ncsAccNoTestSort, String ncsAccNoFill, BigDecimal ncsAccNoInc, BigDecimal ncsAccNoValue, String ncsAccNoResp) {}

    /** COBOL 01 WS-ORIG-DATE-GRP-X (LOCAL-STORAGE). */
    public record WsOrigDateGrpX(String wsOrigDateDdX, String wsOrigDateMmX, String wsOrigDateYyyyX) {}

    /** COBOL 01 WS-FUTURE-CONV (LOCAL-STORAGE). */
    public record WsFutureConv(BigDecimal wsFut9, String wsFutXYy, String wsFutXMm, String wsFutXDd) {}

    /** COBOL 01 ACCOUNT-KY3 (LOCAL-STORAGE). */
    public record AccountKy3(BigDecimal requiredSortCode3, BigDecimal requiredAcctNumber3) {}

    /** COBOL 01 INQCUST-COMMAREA (LOCAL-STORAGE). */
    public record InqcustCommarea(String inqcustEye, String inqcustScode, BigDecimal inqcustCustno, String inqcustName, String inqcustAddr, BigDecimal inqcustDobDd, BigDecimal inqcustDobMm, BigDecimal inqcustDobYyyy, BigDecimal inqcustCreditScore, BigDecimal inqcustCsReviewDd, BigDecimal inqcustCsReviewMm, BigDecimal inqcustCsReviewYyyy, String inqcustInqSuccess, String inqcustInqFailCd) {}

    /** COBOL 01 INQACCCU-COMMAREA (LOCAL-STORAGE). */
    public record InqacccuCommarea(long numberOfAccounts, BigDecimal customerNumber, String commSuccess, String commFailCode, String customerFound, String commEye, String commCustno, String commScode, BigDecimal commAccno, String commAccType, BigDecimal commIntRate, BigDecimal commOpened, BigDecimal commOpenedDay, BigDecimal commOpenedMonth, BigDecimal commOpenedYear, BigDecimal commOverdraft, BigDecimal commLastStmtDt, BigDecimal commLastStmtDay, BigDecimal commLastStmtMonth, BigDecimal commLastStmtYear, BigDecimal commNextStmtDt, BigDecimal commNextStmtDay, BigDecimal commNextStmtMonth, BigDecimal commNextStmtYear, BigDecimal commAvailBal, BigDecimal commActualBal) {}

    /** COBOL 01 ACCOUNT-CONTROL (LOCAL-STORAGE). */
    public record AccountControl(String accountControlEyeCatcher, BigDecimal accountControlSortCode, BigDecimal accountControlNumber, BigDecimal numberOfAccounts, BigDecimal lastAccountNumber, String accountControlSuccessFlag, String accountControlFailCode) {}

    /** COBOL 01 WS-TIME-DATA (LOCAL-STORAGE). */
    public record WsTimeData(BigDecimal wsTimeNow, BigDecimal wsTimeNowGrpHh, BigDecimal wsTimeNowGrpMm, BigDecimal wsTimeNowGrpSs) {}

    /** COBOL 01 ABNDINFO-REC (LOCAL-STORAGE). */
    public record AbndinfoRec(BigDecimal abndUtimeKey, BigDecimal abndTasknoKey, String abndApplid, String abndTranid, String abndDate, String abndTime, String abndCode, String abndProgram, BigDecimal abndRespcode, BigDecimal abndResp2code, BigDecimal abndSqlcode, String abndFreeform) {}

}
