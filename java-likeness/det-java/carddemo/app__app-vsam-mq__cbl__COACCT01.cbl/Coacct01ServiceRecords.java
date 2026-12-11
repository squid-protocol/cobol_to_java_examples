package com.gitgalaxy.modernized.service;

import java.math.BigDecimal;

/** Java 17 record DTOs for COBOL 01-level storage groups in {@link Coacct01Service}. */
public final class Coacct01ServiceRecords {

    private Coacct01ServiceRecords() {}

    /** COBOL 01 WS-CICS-RESP-CDS (WORKING-STORAGE). */
    public record WsCicsRespCds(long wsCicsResp1Cd, long wsCicsResp2Cd, BigDecimal wsCicsResp1CdD, BigDecimal wsCicsResp2CdD) {}

    /** COBOL 01 WS-DATE-TIME (WORKING-STORAGE). */
    public record WsDateTime(BigDecimal wsAbsTime, String wsMmddyyyy, String wsTime) {}

    /** COBOL 01 MQ-ERR-DISPLAY (WORKING-STORAGE). */
    public record MqErrDisplay(String mqErrorPara, String mqApplReturnMessage, BigDecimal mqApplConditionCode, BigDecimal mqApplReasonCode, String mqApplQueueName) {}

    /** COBOL 01 MQ-GET-MESSAGE-OPTIONS (WORKING-STORAGE). */
    public record MqGetMessageOptions(String mqgmoStrucid, long mqgmoVersion, long mqgmoOptions, long mqgmoWaitinterval, long mqgmoSignal1, long mqgmoSignal2, String mqgmoResolvedqname) {}

    /** COBOL 01 MQ-PUT-MESSAGE-OPTIONS (WORKING-STORAGE). */
    public record MqPutMessageOptions(String mqpmoStrucid, long mqpmoVersion, long mqpmoOptions, long mqpmoTimeout, long mqpmoContext, long mqpmoKnowndestcount, long mqpmoUnknowndestcount, long mqpmoInvaliddestcount, String mqpmoResolvedqname, String mqpmoResolvedqmgrname) {}

    /** COBOL 01 MQ-MESSAGE-DESCRIPTOR (WORKING-STORAGE). */
    public record MqMessageDescriptor(String mqmdStrucid, long mqmdVersion, long mqmdReport, long mqmdMsgtype, long mqmdExpiry, long mqmdFeedback, long mqmdEncoding, long mqmdCodedcharsetid, String mqmdFormat, long mqmdPriority, long mqmdPersistence, String mqmdMsgid, String mqmdCorrelid, long mqmdBackoutcount, String mqmdReplytoq, String mqmdReplytoqmgr, String mqmdUseridentifier, String mqmdAccountingtoken, String mqmdApplidentitydata, long mqmdPutappltype, String mqmdPutapplname, String mqmdPutdate, String mqmdPuttime, String mqmdApplorigindata) {}

    /** COBOL 01 MQ-OBJECT-DESCRIPTOR (WORKING-STORAGE). */
    public record MqObjectDescriptor(String mqodStrucid, long mqodVersion, long mqodObjecttype, String mqodObjectname, String mqodObjectqmgrname, String mqodDynamicqname, String mqodAlternateuserid) {}

    /** COBOL 01 MQ-GET-QUEUE-MESSAGE (WORKING-STORAGE). */
    public record MqGetQueueMessage(String mqtmStrucid, long mqtmVersion, String mqtmQname, String mqtmProcessname, String mqtmTriggerdata, long mqtmAppltype, String mqtmApplid, String mqtmEnvdata, String mqtmUserdata) {}

    /** COBOL 01 QUEUE-INFO (WORKING-STORAGE). */
    public record QueueInfo(String qmgrName, String inputQueueName, String replyQueueName, String errorQueueName) {}

    /** COBOL 01 REQUEST-MSG-COPY (WORKING-STORAGE). */
    public record RequestMsgCopy(String wsFunc, BigDecimal wsKey, String wsFiller) {}

    /** COBOL 01 WS-VARIABLES (WORKING-STORAGE). */
    public record WsVariables(String litAcctfilename, long wsRespCd, long wsReasCd, String wsCardRidCardnum, BigDecimal wsCardRidCustId, BigDecimal wsCardRidAcctId) {}

    /** COBOL 01 WS-ACCT-RESPONSE (WORKING-STORAGE). */
    public record WsAcctResponse(String wsAcctLbl, BigDecimal wsAcctId, String wsStatusLbl, String wsAcctActiveStatus, String wsCurrBalLbl, BigDecimal wsAcctCurrBal, String wsCrdtLmtLbl, BigDecimal wsAcctCreditLimit, String wsCashLimitLbl, BigDecimal wsAcctCashCreditLimit, String wsOpenDateLbl, String wsAcctOpenDate, String wsExprDateLbl, String wsAcctExpiraionDate, String wsReissueDtLbl, String wsAcctReissueDate, String wsCurrCycCreditLbl, BigDecimal wsAcctCurrCycCredit, String wsCurrCycDebitLbl, BigDecimal wsAcctCurrCycDebit, String wsAcctGrpLbl, String wsAcctGroupId) {}

    /** COBOL 01 ACCOUNT-RECORD (WORKING-STORAGE). */
    public record AccountRecord(BigDecimal acctId, String acctActiveStatus, BigDecimal acctCurrBal, BigDecimal acctCreditLimit, BigDecimal acctCashCreditLimit, String acctOpenDate, String acctExpiraionDate, String acctReissueDate, BigDecimal acctCurrCycCredit, BigDecimal acctCurrCycDebit, String acctAddrZip, String acctGroupId) {}

}
