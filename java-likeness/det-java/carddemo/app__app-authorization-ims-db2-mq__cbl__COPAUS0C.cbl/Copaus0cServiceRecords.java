package com.gitgalaxy.modernized.service;

import java.math.BigDecimal;

/** Java 17 record DTOs for COBOL 01-level storage groups in {@link Copaus0cService}. */
public final class Copaus0cServiceRecords {

    private Copaus0cServiceRecords() {}

    /** COBOL 01 WS-VARIABLES (WORKING-STORAGE). */
    public record WsVariables(String wsPgmAuthSmry, String wsPgmAuthDtl, String wsPgmMenu, String wsCicsTranid, String wsMessage, String wsAcctfilename, String wsCustfilename, String wsCardfilename, String wsCardxrefnameAcctPath, String wsCcxrefFile, String wsAcctId, String wsAuthKeySave, String wsAuthAprvStat, long wsRespCd, long wsReasCd, BigDecimal wsRespCdDis, BigDecimal wsReasCdDis, long wsRecCount, long wsIdx, long wsPageNum, String wsAuthAmt, String wsDisplayAmt12, String wsDisplayAmt9, BigDecimal wsDisplayCount, String wsAuthDate, String wsAuthTime, String wsCardRidCardnum, BigDecimal wsCardRidCustId, BigDecimal wsCardRidAcctId) {}

    /** COBOL 01 WS-IMS-VARIABLES (WORKING-STORAGE). */
    public record WsImsVariables(String psbName, long pautPcbNum, String imsReturnCode, String wsImsPsbSchdFlg) {}

    /** COBOL 01 WS-SWITCHES (WORKING-STORAGE). */
    public record WsSwitches(String wsXrefReadFlg, String wsAcctMasterReadFlg, String wsCustMasterReadFlg, String wsPautSmrySegFlg, String wsErrFlg, String wsAuthsEof, String wsSendEraseFlg) {}

    /** COBOL 01 CARDDEMO-COMMAREA (WORKING-STORAGE). */
    public record CarddemoCommarea(String cdemoFromTranid, String cdemoFromProgram, String cdemoToTranid, String cdemoToProgram, String cdemoUserId, String cdemoUserType, BigDecimal cdemoPgmContext, BigDecimal cdemoCustId, String cdemoCustFname, String cdemoCustMname, String cdemoCustLname, BigDecimal cdemoAcctId, String cdemoAcctStatus, BigDecimal cdemoCardNum, String cdemoLastMap, String cdemoLastMapset, String cdemoCpvsPauSelFlg, String cdemoCpvsPauSelected, String cdemoCpvsPaukeyLast, long cdemoCpvsPageNum, String cdemoCpvsNextPageFlg) {}

    /** COBOL 01 CCDA-SCREEN-TITLE (WORKING-STORAGE). */
    public record CcdaScreenTitle(String ccdaTitle01, String ccdaTitle02, String ccdaThankYou) {}

    /** COBOL 01 WS-DATE-TIME (WORKING-STORAGE). */
    public record WsDateTime(BigDecimal wsCurdateYear, BigDecimal wsCurdateMonth, BigDecimal wsCurdateDay, BigDecimal wsCurtimeHours, BigDecimal wsCurtimeMinute, BigDecimal wsCurtimeSecond, BigDecimal wsCurtimeMilsec, BigDecimal wsCurdateMm, BigDecimal wsCurdateDd, BigDecimal wsCurdateYy, BigDecimal wsCurtimeHh, BigDecimal wsCurtimeMm, BigDecimal wsCurtimeSs, BigDecimal wsTimestampDtYyyy, BigDecimal wsTimestampDtMm, BigDecimal wsTimestampDtDd, BigDecimal wsTimestampTmHh, BigDecimal wsTimestampTmMm, BigDecimal wsTimestampTmSs, BigDecimal wsTimestampTmMs6) {}

    /** COBOL 01 CCDA-COMMON-MESSAGES (WORKING-STORAGE). */
    public record CcdaCommonMessages(String ccdaMsgThankYou, String ccdaMsgInvalidKey) {}

    /** COBOL 01 ABEND-DATA (WORKING-STORAGE). */
    public record AbendData(String abendCode, String abendCulprit, String abendReason, String abendMsg) {}

    /** COBOL 01 ACCOUNT-RECORD (WORKING-STORAGE). */
    public record AccountRecord(BigDecimal acctId, String acctActiveStatus, BigDecimal acctCurrBal, BigDecimal acctCreditLimit, BigDecimal acctCashCreditLimit, String acctOpenDate, String acctExpiraionDate, String acctReissueDate, BigDecimal acctCurrCycCredit, BigDecimal acctCurrCycDebit, String acctAddrZip, String acctGroupId) {}

    /** COBOL 01 CARD-RECORD (WORKING-STORAGE). */
    public record CardRecord(String cardNum, BigDecimal cardAcctId, BigDecimal cardCvvCd, String cardEmbossedName, String cardExpiraionDate, String cardActiveStatus) {}

    /** COBOL 01 CARD-XREF-RECORD (WORKING-STORAGE). */
    public record CardXrefRecord(String xrefCardNum, BigDecimal xrefCustId, BigDecimal xrefAcctId) {}

    /** COBOL 01 CUSTOMER-RECORD (WORKING-STORAGE). */
    public record CustomerRecord(BigDecimal custId, String custFirstName, String custMiddleName, String custLastName, String custAddrLine1, String custAddrLine2, String custAddrLine3, String custAddrStateCd, String custAddrCountryCd, String custAddrZip, String custPhoneNum1, String custPhoneNum2, BigDecimal custSsn, String custGovtIssuedId, String custDobYyyyMmDd, String custEftAccountId, String custPriCardHolderInd, BigDecimal custFicoCreditScore) {}

    /** COBOL 01 PENDING-AUTH-SUMMARY (WORKING-STORAGE). */
    public record PendingAuthSummary(BigDecimal paAcctId, BigDecimal paCustId, String paAuthStatus, BigDecimal paCreditLimit, BigDecimal paCashLimit, BigDecimal paCreditBalance, BigDecimal paCashBalance, long paApprovedAuthCnt, long paDeclinedAuthCnt, BigDecimal paApprovedAuthAmt, BigDecimal paDeclinedAuthAmt) {}

    /** COBOL 01 PENDING-AUTH-DETAILS (WORKING-STORAGE). */
    public record PendingAuthDetails(BigDecimal paAuthDate9c, BigDecimal paAuthTime9c, String paAuthOrigDate, String paAuthOrigTime, String paCardNum, String paAuthType, String paCardExpiryDate, String paMessageType, String paMessageSource, String paAuthIdCode, String paAuthRespCode, String paAuthRespReason, BigDecimal paProcessingCode, BigDecimal paTransactionAmt, BigDecimal paApprovedAmt, String paMerchantCatagoryCode, String paAcqrCountryCode, BigDecimal paPosEntryMode, String paMerchantId, String paMerchantName, String paMerchantCity, String paMerchantState, String paMerchantZip, String paTransactionId, String paMatchStatus, String paAuthFraud, String paFraudRptDate) {}

}
