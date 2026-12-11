package com.gitgalaxy.modernized.service;

import java.math.BigDecimal;

/** Java 17 record DTOs for COBOL 01-level storage groups in {@link BankdataService}. */
public final class BankdataServiceRecords {

    private BankdataServiceRecords() {}

    /** COBOL 01 HOST-ACCOUNT-ROW (WORKING-STORAGE). */
    public record HostAccountRow(String hvAccountEyecatcher, String hvAccountCustNo, String hvAccountSortCode, String hvAccountNumber, String hvAccountType, BigDecimal hvAccountInterestRate, String hvAccountOpened, String hvAccountOpenedDay, String hvAccountOpenedDelim1, String hvAccountOpenedMonth, String hvAccountOpenedDelim2, String hvAccountOpenedYear, long hvAccountOverdraftLimit, String hvAccountLastStmtDate, String hvAccountLastStmtDay, String hvAccountLastStmtDelim1, String hvAccountLastStmtMonth, String hvAccountLastStmtDelim2, String hvAccountLastStmtYear, String hvAccountNextStmtDate, String hvAccountNextStmtDay, String hvAccountNextStmtDelim1, String hvAccountNextStmtMonth, String hvAccountNextStmtDelim2, String hvAccountNextStmtYear, BigDecimal hvAccountAvailableBalance, BigDecimal hvAccountActualBalance) {}

    /** COBOL 01 SQLCA (WORKING-STORAGE). */
    public record Sqlca(String sqlcaid, long sqlcabc, long sqlcode, long sqlerrml, String sqlerrmc, String sqlerrp, String sqlwarn0, String sqlwarn1, String sqlwarn2, String sqlwarn3, String sqlwarn4, String sqlwarn5, String sqlwarn6, String sqlwarn7, String sqlwarn8, String sqlwarn9, String sqlwarna, String sqlstate) {}

    /** COBOL 01 DISP-LOT (WORKING-STORAGE). */
    public record DispLot(String dispSign, BigDecimal dispSqlcd) {}

    /** COBOL 01 CUSTOMER-VSAM-STATUS (WORKING-STORAGE). */
    public record CustomerVsamStatus(String vsamStatus1, String vsamStatus2) {}

    /** COBOL 01 TIME-DATA (WORKING-STORAGE). */
    public record TimeData(String todClock, String periodStart, BigDecimal periodNextF, long gmtLilian, long delayInterval, String fc, String datmConv, long datmLength, String datmFormat) {}

    /** COBOL 01 WS-CURRENT-DATE-DATA (WORKING-STORAGE). */
    public record WsCurrentDateData(BigDecimal wsCurrentYyyy, BigDecimal wsCurrentMm, BigDecimal wsCurrentDd, BigDecimal wsCurrentHours, BigDecimal wsCurrentMins, BigDecimal wsCurrentSecs, BigDecimal wsCurrentMilli, BigDecimal wsDifferenceFromGmt) {}

    /** COBOL 01 CUSTOMER-CONTROL (WORKING-STORAGE). */
    public record CustomerControl(String customerControlEyecatcher, BigDecimal customerControlSortcode, BigDecimal customerControlNumber, BigDecimal numberOfCustomers, BigDecimal lastCustomerNumber, String customerControlSuccessFlag, String customerControlFailCode) {}

    /** COBOL 01 ACCOUNT-CONTROL (WORKING-STORAGE). */
    public record AccountControl(String accountControlEyeCatcher, BigDecimal accountControlSortCode, BigDecimal accountControlNumber, BigDecimal numberOfAccounts, BigDecimal lastAccountNumber, String accountControlSuccessFlag, String accountControlFailCode) {}

    /** COBOL 01 HOST-CONTROL-ROW (WORKING-STORAGE). */
    public record HostControlRow(String hvControlName, long hvControlValueNum, String hvControlValueStr) {}

}
