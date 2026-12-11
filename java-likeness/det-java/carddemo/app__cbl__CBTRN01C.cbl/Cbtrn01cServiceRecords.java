package com.gitgalaxy.modernized.service;

import java.math.BigDecimal;

/** Java 17 record DTOs for COBOL 01-level storage groups in {@link Cbtrn01cService}. */
public final class Cbtrn01cServiceRecords {

    private Cbtrn01cServiceRecords() {}

    /** COBOL 01 DALYTRAN-RECORD (WORKING-STORAGE). */
    public record DalytranRecord(String dalytranId, String dalytranTypeCd, BigDecimal dalytranCatCd, String dalytranSource, String dalytranDesc, BigDecimal dalytranAmt, BigDecimal dalytranMerchantId, String dalytranMerchantName, String dalytranMerchantCity, String dalytranMerchantZip, String dalytranCardNum, String dalytranOrigTs, String dalytranProcTs) {}

    /** COBOL 01 DALYTRAN-STATUS (WORKING-STORAGE). */
    public record DalytranStatus(String dalytranStat1, String dalytranStat2) {}

    /** COBOL 01 CUSTOMER-RECORD (WORKING-STORAGE). */
    public record CustomerRecord(BigDecimal custId, String custFirstName, String custMiddleName, String custLastName, String custAddrLine1, String custAddrLine2, String custAddrLine3, String custAddrStateCd, String custAddrCountryCd, String custAddrZip, String custPhoneNum1, String custPhoneNum2, BigDecimal custSsn, String custGovtIssuedId, String custDobYyyyMmDd, String custEftAccountId, String custPriCardHolderInd, BigDecimal custFicoCreditScore) {}

    /** COBOL 01 CUSTFILE-STATUS (WORKING-STORAGE). */
    public record CustfileStatus(String custfileStat1, String custfileStat2) {}

    /** COBOL 01 CARD-XREF-RECORD (WORKING-STORAGE). */
    public record CardXrefRecord(String xrefCardNum, BigDecimal xrefCustId, BigDecimal xrefAcctId) {}

    /** COBOL 01 XREFFILE-STATUS (WORKING-STORAGE). */
    public record XreffileStatus(String xreffileStat1, String xreffileStat2) {}

    /** COBOL 01 CARD-RECORD (WORKING-STORAGE). */
    public record CardRecord(String cardNum, BigDecimal cardAcctId, BigDecimal cardCvvCd, String cardEmbossedName, String cardExpiraionDate, String cardActiveStatus) {}

    /** COBOL 01 CARDFILE-STATUS (WORKING-STORAGE). */
    public record CardfileStatus(String cardfileStat1, String cardfileStat2) {}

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

    /** COBOL 01 WS-MISC-VARIABLES (WORKING-STORAGE). */
    public record WsMiscVariables(BigDecimal wsXrefReadStatus, BigDecimal wsAcctReadStatus) {}

}
