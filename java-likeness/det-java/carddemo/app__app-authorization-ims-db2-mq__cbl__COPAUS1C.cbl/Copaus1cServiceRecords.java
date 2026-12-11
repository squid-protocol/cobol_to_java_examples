package com.gitgalaxy.modernized.service;

import java.math.BigDecimal;

/** Java 17 record DTOs for COBOL 01-level storage groups in {@link Copaus1cService}. */
public final class Copaus1cServiceRecords {

    private Copaus1cServiceRecords() {}

    /** COBOL 01 WS-VARIABLES (WORKING-STORAGE). */
    public record WsVariables(String wsPgmAuthDtl, String wsPgmAuthSmry, String wsPgmAuthFraud, String wsCicsTranid, String wsMessage, String wsErrFlg, String wsAuthsEof, String wsSendEraseFlg, long wsRespCd, long wsReasCd, BigDecimal wsAcctId, String wsAuthKey, String wsAuthAmt, String wsAuthDate, String wsAuthTime) {}

    /** COBOL 01 WS-TABLES (WORKING-STORAGE). */
    public record WsTables(String declCode, String declDesc) {}

    /** COBOL 01 WS-IMS-VARIABLES (WORKING-STORAGE). */
    public record WsImsVariables(String psbName, long pautPcbNum, String imsReturnCode, String wsImsPsbSchdFlg) {}

    /** COBOL 01 WS-FRAUD-DATA (WORKING-STORAGE). */
    public record WsFraudData(BigDecimal wsFrdAcctId, BigDecimal wsFrdCustId, String wsFraudAuthRecord, String wsFrdAction, String wsFrdUpdateStatus, String wsFrdActMsg) {}

    /** COBOL 01 CARDDEMO-COMMAREA (WORKING-STORAGE). */
    public record CarddemoCommarea(String cdemoFromTranid, String cdemoFromProgram, String cdemoToTranid, String cdemoToProgram, String cdemoUserId, String cdemoUserType, BigDecimal cdemoPgmContext, BigDecimal cdemoCustId, String cdemoCustFname, String cdemoCustMname, String cdemoCustLname, BigDecimal cdemoAcctId, String cdemoAcctStatus, BigDecimal cdemoCardNum, String cdemoLastMap, String cdemoLastMapset, String cdemoCpvdPauSelFlg, String cdemoCpvdPauSelected, String cdemoCpvdPaukeyLast, long cdemoCpvdPageNum, String cdemoCpvdNextPageFlg, String cdemoCpvdFraudData) {}

    /** COBOL 01 CCDA-SCREEN-TITLE (WORKING-STORAGE). */
    public record CcdaScreenTitle(String ccdaTitle01, String ccdaTitle02, String ccdaThankYou) {}

    /** COBOL 01 WS-DATE-TIME (WORKING-STORAGE). */
    public record WsDateTime(BigDecimal wsCurdateYear, BigDecimal wsCurdateMonth, BigDecimal wsCurdateDay, BigDecimal wsCurtimeHours, BigDecimal wsCurtimeMinute, BigDecimal wsCurtimeSecond, BigDecimal wsCurtimeMilsec, BigDecimal wsCurdateMm, BigDecimal wsCurdateDd, BigDecimal wsCurdateYy, BigDecimal wsCurtimeHh, BigDecimal wsCurtimeMm, BigDecimal wsCurtimeSs, BigDecimal wsTimestampDtYyyy, BigDecimal wsTimestampDtMm, BigDecimal wsTimestampDtDd, BigDecimal wsTimestampTmHh, BigDecimal wsTimestampTmMm, BigDecimal wsTimestampTmSs, BigDecimal wsTimestampTmMs6) {}

    /** COBOL 01 CCDA-COMMON-MESSAGES (WORKING-STORAGE). */
    public record CcdaCommonMessages(String ccdaMsgThankYou, String ccdaMsgInvalidKey) {}

    /** COBOL 01 ABEND-DATA (WORKING-STORAGE). */
    public record AbendData(String abendCode, String abendCulprit, String abendReason, String abendMsg) {}

    /** COBOL 01 PENDING-AUTH-SUMMARY (WORKING-STORAGE). */
    public record PendingAuthSummary(BigDecimal paAcctId, BigDecimal paCustId, String paAuthStatus, BigDecimal paCreditLimit, BigDecimal paCashLimit, BigDecimal paCreditBalance, BigDecimal paCashBalance, long paApprovedAuthCnt, long paDeclinedAuthCnt, BigDecimal paApprovedAuthAmt, BigDecimal paDeclinedAuthAmt) {}

    /** COBOL 01 PENDING-AUTH-DETAILS (WORKING-STORAGE). */
    public record PendingAuthDetails(BigDecimal paAuthDate9c, BigDecimal paAuthTime9c, String paAuthOrigDate, String paAuthOrigTime, String paCardNum, String paAuthType, String paCardExpiryDate, String paMessageType, String paMessageSource, String paAuthIdCode, String paAuthRespCode, String paAuthRespReason, BigDecimal paProcessingCode, BigDecimal paTransactionAmt, BigDecimal paApprovedAmt, String paMerchantCatagoryCode, String paAcqrCountryCode, BigDecimal paPosEntryMode, String paMerchantId, String paMerchantName, String paMerchantCity, String paMerchantState, String paMerchantZip, String paTransactionId, String paMatchStatus, String paAuthFraud, String paFraudRptDate) {}

}
