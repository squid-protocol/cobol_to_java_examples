package com.gitgalaxy.modernized.service;

import java.math.BigDecimal;

/** Java 17 record DTOs for COBOL 01-level storage groups in {@link Cbact04cService}. */
public final class Cbact04cServiceRecords {

    private Cbact04cServiceRecords() {}

    /** COBOL 01 TRAN-CAT-BAL-RECORD (WORKING-STORAGE). */
    public record TranCatBalRecord(BigDecimal trancatAcctId, String trancatTypeCd, BigDecimal trancatCd, BigDecimal tranCatBal) {}

    /** COBOL 01 TCATBALF-STATUS (WORKING-STORAGE). */
    public record TcatbalfStatus(String tcatbalfStat1, String tcatbalfStat2) {}

    /** COBOL 01 CARD-XREF-RECORD (WORKING-STORAGE). */
    public record CardXrefRecord(String xrefCardNum, BigDecimal xrefCustId, BigDecimal xrefAcctId) {}

    /** COBOL 01 XREFFILE-STATUS (WORKING-STORAGE). */
    public record XreffileStatus(String xreffileStat1, String xreffileStat2) {}

    /** COBOL 01 DIS-GROUP-RECORD (WORKING-STORAGE). */
    public record DisGroupRecord(String disAcctGroupId, String disTranTypeCd, BigDecimal disTranCatCd, BigDecimal disIntRate) {}

    /** COBOL 01 DISCGRP-STATUS (WORKING-STORAGE). */
    public record DiscgrpStatus(String discgrpStat1, String discgrpStat2) {}

    /** COBOL 01 ACCOUNT-RECORD (WORKING-STORAGE). */
    public record AccountRecord(BigDecimal acctId, String acctActiveStatus, BigDecimal acctCurrBal, BigDecimal acctCreditLimit, BigDecimal acctCashCreditLimit, String acctOpenDate, String acctExpiraionDate, String acctReissueDate, BigDecimal acctCurrCycCredit, BigDecimal acctCurrCycDebit, String acctAddrZip, String acctGroupId) {}

    /** COBOL 01 ACCTFILE-STATUS (WORKING-STORAGE). */
    public record AcctfileStatus(String acctfileStat1, String acctfileStat2) {}

    /** COBOL 01 TRAN-RECORD (WORKING-STORAGE). */
    public record TranRecord(String tranId, String tranTypeCd, BigDecimal tranCatCd, String tranSource, String tranDesc, BigDecimal tranAmt, BigDecimal tranMerchantId, String tranMerchantName, String tranMerchantCity, String tranMerchantZip, String tranCardNum, String tranOrigTs, String tranProcTs) {}

    /** COBOL 01 TRANFILE-STATUS (WORKING-STORAGE). */
    public record TranfileStatus(String tranfileStat1, String tranfileStat2) {}

    /** COBOL 01 IO-STATUS (WORKING-STORAGE). */
    public record IoStatus(String ioStat1, String ioStat2) {}

    /** COBOL 01 IO-STATUS-04 (WORKING-STORAGE). */
    public record IoStatus04(BigDecimal ioStatus0401, BigDecimal ioStatus0403) {}

    /** COBOL 01 COBOL-TS (WORKING-STORAGE). */
    public record CobolTs(String cobYyyy, String cobMm, String cobDd, String cobHh, String cobMin, String cobSs, String cobMil, String cobRest) {}

    /** COBOL 01 WS-MISC-VARS (WORKING-STORAGE). */
    public record WsMiscVars(String wsLastAcctNum, BigDecimal wsMonthlyInt, BigDecimal wsTotalInt, String wsFirstTime) {}

    /** COBOL 01 WS-COUNTERS (WORKING-STORAGE). */
    public record WsCounters(BigDecimal wsRecordCount, BigDecimal wsTranidSuffix) {}

}
