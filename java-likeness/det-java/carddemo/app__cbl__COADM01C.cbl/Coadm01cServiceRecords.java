package com.gitgalaxy.modernized.service;

import java.math.BigDecimal;

/** Java 17 record DTOs for COBOL 01-level storage groups in {@link Coadm01cService}. */
public final class Coadm01cServiceRecords {

    private Coadm01cServiceRecords() {}

    /** COBOL 01 WS-VARIABLES (WORKING-STORAGE). */
    public record WsVariables(String wsPgmname, String wsTranid, String wsMessage, String wsUsrsecFile, String wsErrFlg, long wsRespCd, long wsReasCd, String wsOptionX, BigDecimal wsOption, long wsIdx, String wsAdminOptTxt) {}

    /** COBOL 01 CARDDEMO-COMMAREA (WORKING-STORAGE). */
    public record CarddemoCommarea(String cdemoFromTranid, String cdemoFromProgram, String cdemoToTranid, String cdemoToProgram, String cdemoUserId, String cdemoUserType, BigDecimal cdemoPgmContext, BigDecimal cdemoCustId, String cdemoCustFname, String cdemoCustMname, String cdemoCustLname, BigDecimal cdemoAcctId, String cdemoAcctStatus, BigDecimal cdemoCardNum, String cdemoLastMap, String cdemoLastMapset) {}

    /** COBOL 01 CARDDEMO-ADMIN-MENU-OPTIONS (WORKING-STORAGE). */
    public record CarddemoAdminMenuOptions(BigDecimal cdemoAdminOptCount, BigDecimal cdemoAdminOptNum, String cdemoAdminOptName, String cdemoAdminOptPgmname) {}

    /** COBOL 01 CCDA-SCREEN-TITLE (WORKING-STORAGE). */
    public record CcdaScreenTitle(String ccdaTitle01, String ccdaTitle02, String ccdaThankYou) {}

    /** COBOL 01 WS-DATE-TIME (WORKING-STORAGE). */
    public record WsDateTime(BigDecimal wsCurdateYear, BigDecimal wsCurdateMonth, BigDecimal wsCurdateDay, BigDecimal wsCurtimeHours, BigDecimal wsCurtimeMinute, BigDecimal wsCurtimeSecond, BigDecimal wsCurtimeMilsec, BigDecimal wsCurdateMm, BigDecimal wsCurdateDd, BigDecimal wsCurdateYy, BigDecimal wsCurtimeHh, BigDecimal wsCurtimeMm, BigDecimal wsCurtimeSs, BigDecimal wsTimestampDtYyyy, BigDecimal wsTimestampDtMm, BigDecimal wsTimestampDtDd, BigDecimal wsTimestampTmHh, BigDecimal wsTimestampTmMm, BigDecimal wsTimestampTmSs, BigDecimal wsTimestampTmMs6) {}

    /** COBOL 01 CCDA-COMMON-MESSAGES (WORKING-STORAGE). */
    public record CcdaCommonMessages(String ccdaMsgThankYou, String ccdaMsgInvalidKey) {}

    /** COBOL 01 SEC-USER-DATA (WORKING-STORAGE). */
    public record SecUserData(String secUsrId, String secUsrFname, String secUsrLname, String secUsrPwd, String secUsrType, String secUsrFiller) {}

}
