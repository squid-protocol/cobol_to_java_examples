package com.gitgalaxy.modernized.service;

import java.math.BigDecimal;

/** Java 17 record DTOs for COBOL 01-level storage groups in {@link Copaus2cService}. */
public final class Copaus2cServiceRecords {

    private Copaus2cServiceRecords() {}

    /** COBOL 01 WS-VARIABLES (WORKING-STORAGE). */
    public record WsVariables(String wsPgmname, long wsLength, BigDecimal wsAuthTime, String wsAuthYy, String wsAuthMm, String wsAuthDd, String wsAuthHh, String wsAuthMi, String wsAuthSs, String wsAuthSss, String wsErrFlg, String wsSqlcode, String wsSqlstate, BigDecimal wsAbsTime, String wsCurDate) {}

    /** COBOL 01 SQLCA (WORKING-STORAGE). */
    public record Sqlca(String sqlcaid, long sqlcabc, long sqlcode, long sqlerrml, String sqlerrmc, String sqlerrp, String sqlwarn0, String sqlwarn1, String sqlwarn2, String sqlwarn3, String sqlwarn4, String sqlwarn5, String sqlwarn6, String sqlwarn7, String sqlwarn8, String sqlwarn9, String sqlwarna, String sqlstate) {}

    /** COBOL 01 DCLAUTHFRDS (WORKING-STORAGE). */
    public record Dclauthfrds(String cardNum, String authTs, String authType, String cardExpiryDate, String messageType, String messageSource, String authIdCode, String authRespCode, String authRespReason, String processingCode, BigDecimal transactionAmt, BigDecimal approvedAmt, String merchantCatagoryCode, String acqrCountryCode, long posEntryMode, String merchantId, long merchantNameLen, String merchantNameText, String merchantCity, String merchantState, String merchantZip, String transactionId, String matchStatus, String authFraud, String fraudRptDate, BigDecimal acctId, BigDecimal custId) {}

}
