package com.gitgalaxy.modernized.service;

import java.math.BigDecimal;

/** Java 17 record DTOs for COBOL 01-level storage groups in {@link Copaua0cService}. */
public final class Copaua0cServiceRecords {

    private Copaua0cServiceRecords() {}

    /** COBOL 01 WS-IMS-VARIABLES (WORKING-STORAGE). */
    public record WsImsVariables(String psbName, long pautPcbNum, String imsReturnCode, String wsImsPsbSchdFlg) {}

    /** COBOL 01 WS-SWITCHES (WORKING-STORAGE). */
    public record WsSwitches(String wsAuthRespFlg, String wsMsgLoopFlg, String wsMsgAvailableFlg, String wsRequestMqFlg, String wsReplyMqFlg, String wsXrefReadFlg, String wsAcctMasterReadFlg, String wsCustMasterReadFlg, String wsPautSmrySegFlg, String wsDeclineFlg, String wsDeclineReasonFlg) {}

    /** COBOL 01 MQM-OD-REQUEST (WORKING-STORAGE). */
    public record MqmOdRequest(String mqodStrucid, long mqodVersion, long mqodObjecttype, String mqodObjectname, String mqodObjectqmgrname, String mqodDynamicqname, String mqodAlternateuserid) {}

    /** COBOL 01 MQM-MD-REQUEST (WORKING-STORAGE). */
    public record MqmMdRequest(String mqmdStrucid, long mqmdVersion, long mqmdReport, long mqmdMsgtype, long mqmdExpiry, long mqmdFeedback, long mqmdEncoding, long mqmdCodedcharsetid, String mqmdFormat, long mqmdPriority, long mqmdPersistence, String mqmdMsgid, String mqmdCorrelid, long mqmdBackoutcount, String mqmdReplytoq, String mqmdReplytoqmgr, String mqmdUseridentifier, String mqmdAccountingtoken, String mqmdApplidentitydata, long mqmdPutappltype, String mqmdPutapplname, String mqmdPutdate, String mqmdPuttime, String mqmdApplorigindata) {}

    /** COBOL 01 MQM-OD-REPLY (WORKING-STORAGE). */
    public record MqmOdReply(String mqodStrucid, long mqodVersion, long mqodObjecttype, String mqodObjectname, String mqodObjectqmgrname, String mqodDynamicqname, String mqodAlternateuserid) {}

    /** COBOL 01 MQM-MD-REPLY (WORKING-STORAGE). */
    public record MqmMdReply(String mqmdStrucid, long mqmdVersion, long mqmdReport, long mqmdMsgtype, long mqmdExpiry, long mqmdFeedback, long mqmdEncoding, long mqmdCodedcharsetid, String mqmdFormat, long mqmdPriority, long mqmdPersistence, String mqmdMsgid, String mqmdCorrelid, long mqmdBackoutcount, String mqmdReplytoq, String mqmdReplytoqmgr, String mqmdUseridentifier, String mqmdAccountingtoken, String mqmdApplidentitydata, long mqmdPutappltype, String mqmdPutapplname, String mqmdPutdate, String mqmdPuttime, String mqmdApplorigindata) {}

    /** COBOL 01 MQM-TRIGGER-DATA (WORKING-STORAGE). */
    public record MqmTriggerData(String mqtmStrucid, long mqtmVersion, String mqtmQname, String mqtmProcessname, String mqtmTriggerdata, long mqtmAppltype, String mqtmApplid, String mqtmEnvdata, String mqtmUserdata) {}

    /** COBOL 01 MQM-PUT-MESSAGE-OPTIONS (WORKING-STORAGE). */
    public record MqmPutMessageOptions(String mqpmoStrucid, long mqpmoVersion, long mqpmoOptions, long mqpmoTimeout, long mqpmoContext, long mqpmoKnowndestcount, long mqpmoUnknowndestcount, long mqpmoInvaliddestcount, String mqpmoResolvedqname, String mqpmoResolvedqmgrname) {}

    /** COBOL 01 MQM-GET-MESSAGE-OPTIONS (WORKING-STORAGE). */
    public record MqmGetMessageOptions(String mqgmoStrucid, long mqgmoVersion, long mqgmoOptions, long mqgmoWaitinterval, long mqgmoSignal1, long mqgmoSignal2, String mqgmoResolvedqname) {}

    /** COBOL 01 PENDING-AUTH-REQUEST (WORKING-STORAGE). */
    public record PendingAuthRequest(String paRqAuthDate, String paRqAuthTime, String paRqCardNum, String paRqAuthType, String paRqCardExpiryDate, String paRqMessageType, String paRqMessageSource, BigDecimal paRqProcessingCode, String paRqTransactionAmt, String paRqMerchantCatagoryCode, String paRqAcqrCountryCode, BigDecimal paRqPosEntryMode, String paRqMerchantId, String paRqMerchantName, String paRqMerchantCity, String paRqMerchantState, String paRqMerchantZip, String paRqTransactionId) {}

    /** COBOL 01 PENDING-AUTH-RESPONSE (WORKING-STORAGE). */
    public record PendingAuthResponse(String paRlCardNum, String paRlTransactionId, String paRlAuthIdCode, String paRlAuthRespCode, String paRlAuthRespReason, String paRlApprovedAmt) {}

    /** COBOL 01 ERROR-LOG-RECORD (WORKING-STORAGE). */
    public record ErrorLogRecord(String errDate, String errTime, String errApplication, String errProgram, String errLocation, String errLevel, String errSubsystem, String errCode1, String errCode2, String errMessage, String errEventKey) {}

    /** COBOL 01 PENDING-AUTH-SUMMARY (WORKING-STORAGE). */
    public record PendingAuthSummary(BigDecimal paAcctId, BigDecimal paCustId, String paAuthStatus, BigDecimal paCreditLimit, BigDecimal paCashLimit, BigDecimal paCreditBalance, BigDecimal paCashBalance, long paApprovedAuthCnt, long paDeclinedAuthCnt, BigDecimal paApprovedAuthAmt, BigDecimal paDeclinedAuthAmt) {}

    /** COBOL 01 PENDING-AUTH-DETAILS (WORKING-STORAGE). */
    public record PendingAuthDetails(BigDecimal paAuthDate9c, BigDecimal paAuthTime9c, String paAuthOrigDate, String paAuthOrigTime, String paCardNum, String paAuthType, String paCardExpiryDate, String paMessageType, String paMessageSource, String paAuthIdCode, String paAuthRespCode, String paAuthRespReason, BigDecimal paProcessingCode, BigDecimal paTransactionAmt, BigDecimal paApprovedAmt, String paMerchantCatagoryCode, String paAcqrCountryCode, BigDecimal paPosEntryMode, String paMerchantId, String paMerchantName, String paMerchantCity, String paMerchantState, String paMerchantZip, String paTransactionId, String paMatchStatus, String paAuthFraud, String paFraudRptDate) {}

    /** COBOL 01 CARD-XREF-RECORD (WORKING-STORAGE). */
    public record CardXrefRecord(String xrefCardNum, BigDecimal xrefCustId, BigDecimal xrefAcctId) {}

    /** COBOL 01 ACCOUNT-RECORD (WORKING-STORAGE). */
    public record AccountRecord(BigDecimal acctId, String acctActiveStatus, BigDecimal acctCurrBal, BigDecimal acctCreditLimit, BigDecimal acctCashCreditLimit, String acctOpenDate, String acctExpiraionDate, String acctReissueDate, BigDecimal acctCurrCycCredit, BigDecimal acctCurrCycDebit, String acctAddrZip, String acctGroupId) {}

    /** COBOL 01 CUSTOMER-RECORD (WORKING-STORAGE). */
    public record CustomerRecord(BigDecimal custId, String custFirstName, String custMiddleName, String custLastName, String custAddrLine1, String custAddrLine2, String custAddrLine3, String custAddrStateCd, String custAddrCountryCd, String custAddrZip, String custPhoneNum1, String custPhoneNum2, BigDecimal custSsn, String custGovtIssuedId, String custDobYyyyMmDd, String custEftAccountId, String custPriCardHolderInd, BigDecimal custFicoCreditScore) {}

}
