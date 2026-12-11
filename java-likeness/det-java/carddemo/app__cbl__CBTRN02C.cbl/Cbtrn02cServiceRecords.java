package com.gitgalaxy.modernized.service;

import java.math.BigDecimal;

/** Java 17 record DTOs for COBOL 01-level storage groups in {@link Cbtrn02cService}. */
public final class Cbtrn02cServiceRecords {

    private Cbtrn02cServiceRecords() {}

    /** COBOL 01 DALYTRAN-RECORD (WORKING-STORAGE). */
    public record DalytranRecord(String dalytranId, String dalytranTypeCd, BigDecimal dalytranCatCd, String dalytranSource, String dalytranDesc, BigDecimal dalytranAmt, BigDecimal dalytranMerchantId, String dalytranMerchantName, String dalytranMerchantCity, String dalytranMerchantZip, String dalytranCardNum, String dalytranOrigTs, String dalytranProcTs) {}

    /** COBOL 01 DALYTRAN-STATUS (WORKING-STORAGE). */
    public record DalytranStatus(String dalytranStat1, String dalytranStat2) {}

    /** COBOL 01 TRAN-RECORD (WORKING-STORAGE). */
    public record TranRecord(String tranId, String tranTypeCd, BigDecimal tranCatCd, String tranSource, String tranDesc, BigDecimal tranAmt, BigDecimal tranMerchantId, String tranMerchantName, String tranMerchantCity, String tranMerchantZip, String tranCardNum, String tranOrigTs, String tranProcTs) {}

    /** COBOL 01 TRANFILE-STATUS (WORKING-STORAGE). */
    public record TranfileStatus(String tranfileStat1, String tranfileStat2) {}

    /** COBOL 01 CARD-XREF-RECORD (WORKING-STORAGE). */
    public record CardXrefRecord(String xrefCardNum, BigDecimal xrefCustId, BigDecimal xrefAcctId) {}

    /** COBOL 01 XREFFILE-STATUS (WORKING-STORAGE). */
    public record XreffileStatus(String xreffileStat1, String xreffileStat2) {}

    /** COBOL 01 DALYREJS-STATUS (WORKING-STORAGE). */
    public record DalyrejsStatus(String dalyrejsStat1, String dalyrejsStat2) {}

    /** COBOL 01 ACCOUNT-RECORD (WORKING-STORAGE). */
    public record AccountRecord(BigDecimal acctId, String acctActiveStatus, BigDecimal acctCurrBal, BigDecimal acctCreditLimit, BigDecimal acctCashCreditLimit, String acctOpenDate, String acctExpiraionDate, String acctReissueDate, BigDecimal acctCurrCycCredit, BigDecimal acctCurrCycDebit, String acctAddrZip, String acctGroupId) {}

    /** COBOL 01 ACCTFILE-STATUS (WORKING-STORAGE). */
    public record AcctfileStatus(String acctfileStat1, String acctfileStat2) {}

    /** COBOL 01 TRAN-CAT-BAL-RECORD (WORKING-STORAGE). */
    public record TranCatBalRecord(BigDecimal trancatAcctId, String trancatTypeCd, BigDecimal trancatCd, BigDecimal tranCatBal) {}

    /** COBOL 01 TCATBALF-STATUS (WORKING-STORAGE). */
    public record TcatbalfStatus(String tcatbalfStat1, String tcatbalfStat2) {}

    /** COBOL 01 IO-STATUS (WORKING-STORAGE). */
    public record IoStatus(String ioStat1, String ioStat2) {}

    /** COBOL 01 IO-STATUS-04 (WORKING-STORAGE). */
    public record IoStatus04(BigDecimal ioStatus0401, BigDecimal ioStatus0403) {}

    /** COBOL 01 COBOL-TS (WORKING-STORAGE). */
    public record CobolTs(String cobYyyy, String cobMm, String cobDd, String cobHh, String cobMin, String cobSs, String cobMil, String cobRest) {}

    /** COBOL 01 REJECT-RECORD (WORKING-STORAGE). */
    public record RejectRecord(String rejectTranData, String validationTrailer) {}

    /** COBOL 01 WS-VALIDATION-TRAILER (WORKING-STORAGE). */
    public record WsValidationTrailer(BigDecimal wsValidationFailReason, String wsValidationFailReasonDesc) {}

    /** COBOL 01 WS-COUNTERS (WORKING-STORAGE). */
    public record WsCounters(BigDecimal wsTransactionCount, BigDecimal wsRejectCount, BigDecimal wsTempBal) {}

    /** COBOL 01 WS-FLAGS (WORKING-STORAGE). */
    public record WsFlags(String wsCreateTrancatRec) {}

}
