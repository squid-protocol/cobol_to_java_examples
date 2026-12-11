package com.gitgalaxy.modernized.service;

import java.math.BigDecimal;

/** Java 17 record DTOs for COBOL 01-level storage groups in {@link Cbpaup0cService}. */
public final class Cbpaup0cServiceRecords {

    private Cbpaup0cServiceRecords() {}

    /** COBOL 01 WS-VARIABLES (WORKING-STORAGE). */
    public record WsVariables(String wsPgmname, BigDecimal currentDate, BigDecimal currentYyddd, BigDecimal wsAuthDate, long wsExpiryDays, long wsDayDiff, long idx, BigDecimal wsCurrAppId, BigDecimal wsNoChkp, BigDecimal wsAuthSmryProcCnt, long wsTotRecWritten, long wsNoSumryRead, long wsNoSumryDeleted, long wsNoDtlRead, long wsNoDtlDeleted, String wsErrFlg, String wsEndOfAuthdbFlag, String wsMoreAuthsFlag, String wsQualifyDeleteFlag, String wsInfileStatus, String wsCustidStatus, BigDecimal wkChkptIdCtr) {}

    /** COBOL 01 WS-IMS-VARIABLES (WORKING-STORAGE). */
    public record WsImsVariables(String psbName, long pautPcbNum, String imsReturnCode, String wsImsPsbSchdFlg) {}

    /** COBOL 01 PRM-INFO (WORKING-STORAGE). */
    public record PrmInfo(BigDecimal pExpiryDays, String pChkpFreq, String pChkpDisFreq, String pDebugFlag) {}

    /** COBOL 01 PENDING-AUTH-SUMMARY (WORKING-STORAGE). */
    public record PendingAuthSummary(BigDecimal paAcctId, BigDecimal paCustId, String paAuthStatus, BigDecimal paCreditLimit, BigDecimal paCashLimit, BigDecimal paCreditBalance, BigDecimal paCashBalance, long paApprovedAuthCnt, long paDeclinedAuthCnt, BigDecimal paApprovedAuthAmt, BigDecimal paDeclinedAuthAmt) {}

    /** COBOL 01 PENDING-AUTH-DETAILS (WORKING-STORAGE). */
    public record PendingAuthDetails(BigDecimal paAuthDate9c, BigDecimal paAuthTime9c, String paAuthOrigDate, String paAuthOrigTime, String paCardNum, String paAuthType, String paCardExpiryDate, String paMessageType, String paMessageSource, String paAuthIdCode, String paAuthRespCode, String paAuthRespReason, BigDecimal paProcessingCode, BigDecimal paTransactionAmt, BigDecimal paApprovedAmt, String paMerchantCatagoryCode, String paAcqrCountryCode, BigDecimal paPosEntryMode, String paMerchantId, String paMerchantName, String paMerchantCity, String paMerchantState, String paMerchantZip, String paTransactionId, String paMatchStatus, String paAuthFraud, String paFraudRptDate) {}

}
