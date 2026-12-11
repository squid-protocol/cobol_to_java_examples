package com.gitgalaxy.modernized.service;

import java.math.BigDecimal;

/** Java 17 record DTOs for COBOL 01-level storage groups in {@link Corpt00cService}. */
public final class Corpt00cServiceRecords {

    private Corpt00cServiceRecords() {}

    /** COBOL 01 WS-VARIABLES (WORKING-STORAGE). */
    public record WsVariables(String wsPgmname, String wsTranid, String wsMessage, String wsTransactFile, String wsErrFlg, String wsTransactEof, String wsSendEraseFlg, String wsEndLoop, long wsRespCd, long wsReasCd, long wsRecCount, long wsIdx, String wsReportName, String wsStartDateYyyy, String wsStartDateMm, String wsStartDateDd, String wsEndDateYyyy, String wsEndDateMm, String wsEndDateDd, String wsDateFormat, BigDecimal wsNum99, BigDecimal wsNum9999, String wsTranAmt, String wsTranDate, String jclRecord) {}

    /** COBOL 01 JOB-DATA (WORKING-STORAGE). */
    public record JobData(String parmStartDate1, String parmEndDate1, String parmStartDate2, String parmEndDate2) {}

    /** COBOL 01 CSUTLDTC-PARM (WORKING-STORAGE). */
    public record CsutldtcParm(String csutldtcDate, String csutldtcDateFormat, String csutldtcResultSevCd, String csutldtcResultMsgNum, String csutldtcResultMsg) {}

    /** COBOL 01 CARDDEMO-COMMAREA (WORKING-STORAGE). */
    public record CarddemoCommarea(String cdemoFromTranid, String cdemoFromProgram, String cdemoToTranid, String cdemoToProgram, String cdemoUserId, String cdemoUserType, BigDecimal cdemoPgmContext, BigDecimal cdemoCustId, String cdemoCustFname, String cdemoCustMname, String cdemoCustLname, BigDecimal cdemoAcctId, String cdemoAcctStatus, BigDecimal cdemoCardNum, String cdemoLastMap, String cdemoLastMapset) {}

    /** COBOL 01 CCDA-SCREEN-TITLE (WORKING-STORAGE). */
    public record CcdaScreenTitle(String ccdaTitle01, String ccdaTitle02, String ccdaThankYou) {}

    /** COBOL 01 WS-DATE-TIME (WORKING-STORAGE). */
    public record WsDateTime(BigDecimal wsCurdateYear, BigDecimal wsCurdateMonth, BigDecimal wsCurdateDay, BigDecimal wsCurtimeHours, BigDecimal wsCurtimeMinute, BigDecimal wsCurtimeSecond, BigDecimal wsCurtimeMilsec, BigDecimal wsCurdateMm, BigDecimal wsCurdateDd, BigDecimal wsCurdateYy, BigDecimal wsCurtimeHh, BigDecimal wsCurtimeMm, BigDecimal wsCurtimeSs, BigDecimal wsTimestampDtYyyy, BigDecimal wsTimestampDtMm, BigDecimal wsTimestampDtDd, BigDecimal wsTimestampTmHh, BigDecimal wsTimestampTmMm, BigDecimal wsTimestampTmSs, BigDecimal wsTimestampTmMs6) {}

    /** COBOL 01 CCDA-COMMON-MESSAGES (WORKING-STORAGE). */
    public record CcdaCommonMessages(String ccdaMsgThankYou, String ccdaMsgInvalidKey) {}

    /** COBOL 01 TRAN-RECORD (WORKING-STORAGE). */
    public record TranRecord(String tranId, String tranTypeCd, BigDecimal tranCatCd, String tranSource, String tranDesc, BigDecimal tranAmt, BigDecimal tranMerchantId, String tranMerchantName, String tranMerchantCity, String tranMerchantZip, String tranCardNum, String tranOrigTs, String tranProcTs) {}

}
