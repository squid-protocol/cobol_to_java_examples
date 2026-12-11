package com.gitgalaxy.modernized.service;

import java.math.BigDecimal;

/** Java 17 record DTOs for COBOL 01-level storage groups in {@link Cbstm03aService}. */
public final class Cbstm03aServiceRecords {

    private Cbstm03aServiceRecords() {}

    /** COBOL 01 TRNX-RECORD (WORKING-STORAGE). */
    public record TrnxRecord(String trnxCardNum, String trnxId, String trnxTypeCd, BigDecimal trnxCatCd, String trnxSource, String trnxDesc, BigDecimal trnxAmt, BigDecimal trnxMerchantId, String trnxMerchantName, String trnxMerchantCity, String trnxMerchantZip, String trnxOrigTs, String trnxProcTs) {}

    /** COBOL 01 CARD-XREF-RECORD (WORKING-STORAGE). */
    public record CardXrefRecord(String xrefCardNum, BigDecimal xrefCustId, BigDecimal xrefAcctId) {}

    /** COBOL 01 CUSTOMER-RECORD (WORKING-STORAGE). */
    public record CustomerRecord(BigDecimal custId, String custFirstName, String custMiddleName, String custLastName, String custAddrLine1, String custAddrLine2, String custAddrLine3, String custAddrStateCd, String custAddrCountryCd, String custAddrZip, String custPhoneNum1, String custPhoneNum2, BigDecimal custSsn, String custGovtIssuedId, String custDobYyyymmdd, String custEftAccountId, String custPriCardHolderInd, BigDecimal custFicoCreditScore) {}

    /** COBOL 01 ACCOUNT-RECORD (WORKING-STORAGE). */
    public record AccountRecord(BigDecimal acctId, String acctActiveStatus, BigDecimal acctCurrBal, BigDecimal acctCreditLimit, BigDecimal acctCashCreditLimit, String acctOpenDate, String acctExpiraionDate, String acctReissueDate, BigDecimal acctCurrCycCredit, BigDecimal acctCurrCycDebit, String acctAddrZip, String acctGroupId) {}

    /** COBOL 01 COMP-VARIABLES (WORKING-STORAGE). */
    public record CompVariables(long crCnt, long trCnt, long crJmp, long trJmp) {}

    /** COBOL 01 COMP3-VARIABLES (WORKING-STORAGE). */
    public record Comp3Variables(BigDecimal wsTotalAmt) {}

    /** COBOL 01 MISC-VARIABLES (WORKING-STORAGE). */
    public record MiscVariables(String wsFlDd, BigDecimal wsTrnAmt, String wsSaveCard, String endOfFile) {}

    /** COBOL 01 WS-M03B-AREA (WORKING-STORAGE). */
    public record WsM03bArea(String wsM03bDd, String wsM03bOper, String wsM03bRc, String wsM03bKey, BigDecimal wsM03bKeyLn, String wsM03bFldt) {}

    /** COBOL 01 STATEMENT-LINES (WORKING-STORAGE). */
    public record StatementLines(String stName, String stAdd1, String stAdd2, String stAdd3, String stAcctId, String stCurrBal, String stFicoScore, String stTranid, String stTrandt, String stTranamt, String stTotalTramt) {}

    /** COBOL 01 HTML-LINES (WORKING-STORAGE). */
    public record HtmlLines(String htmlFixedLn, String l11Acct, String l23Name, String htmlAddrLn, String htmlBsicLn, String htmlTranLn) {}

    /** COBOL 01 WS-TRNX-TABLE (WORKING-STORAGE). */
    public record WsTrnxTable(String wsCardNum, String wsTranNum, String wsTranRest) {}

    /** COBOL 01 WS-TRN-TBL-CNTR (WORKING-STORAGE). */
    public record WsTrnTblCntr(long wsTrct) {}

}
