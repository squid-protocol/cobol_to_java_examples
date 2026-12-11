package com.gitgalaxy.modernized.service;

import java.math.BigDecimal;

/** Java 17 record DTOs for COBOL 01-level storage groups in {@link CotrtlicService}. */
public final class CotrtlicServiceRecords {

    private CotrtlicServiceRecords() {}

    /** COBOL 01 WS-CONSTANTS (WORKING-STORAGE). */
    public record WsConstants(String litThispgm, String litThistranid, String litThismapset, String litThismap, String litAdminpgm, String litAdmintranid, String litAdminmapset, String litAddtpgm, String litAddttranid, String litAddtmapset, String litAddtmap, String litDsntiac, String litAsterisk, String litTrantypeTable, String litDeleteFlag, String litUpdateFlag, long wsMaxScreenLines, String litUpper, String litLower, String litNumbers) {}

    /** COBOL 01 CC-WORK-AREAS (WORKING-STORAGE). */
    public record CcWorkAreas(String ccardAid, String ccardNextProg, String ccardNextMapset, String ccardNextMap, String ccardErrorMsg, String ccardReturnMsg, String ccAcctId, String ccCardNum, String ccCustId) {}

    /** COBOL 01 SQLCA (WORKING-STORAGE). */
    public record Sqlca(String sqlcaid, long sqlcabc, long sqlcode, long sqlerrml, String sqlerrmc, String sqlerrp, String sqlwarn0, String sqlwarn1, String sqlwarn2, String sqlwarn3, String sqlwarn4, String sqlwarn5, String sqlwarn6, String sqlwarn7, String sqlwarn8, String sqlwarn9, String sqlwarna, String sqlstate) {}

    /** COBOL 01 DCLTRANSACTION-TYPE (WORKING-STORAGE). */
    public record DcltransactionType(String dclTrType, long dclTrDescriptionLen, String dclTrDescriptionText) {}

    /** COBOL 01 CARDDEMO-COMMAREA (WORKING-STORAGE). */
    public record CarddemoCommarea(String cdemoFromTranid, String cdemoFromProgram, String cdemoToTranid, String cdemoToProgram, String cdemoUserId, String cdemoUserType, BigDecimal cdemoPgmContext, BigDecimal cdemoCustId, String cdemoCustFname, String cdemoCustMname, String cdemoCustLname, BigDecimal cdemoAcctId, String cdemoAcctStatus, BigDecimal cdemoCardNum, String cdemoLastMap, String cdemoLastMapset) {}

    /** COBOL 01 WS-THIS-PROGCOMMAREA (WORKING-STORAGE). */
    public record WsThisProgcommarea(String wsCaTypeCd, String wsCaTypeDesc, String wsCaAllRowsOut, String wsCaRowTrCodeOut, String wsCaRowTrDescOut, long wsCaRowSelected, String wsCaLastTrCode, String wsCaFirstTrCode, BigDecimal wsCaScreenNum, BigDecimal wsCaLastPageDisplayed, String wsCaNextPageInd, String wsCaDeleteFlag, String wsCaUpdateFlag) {}

    /** COBOL 01 CCDA-SCREEN-TITLE (WORKING-STORAGE). */
    public record CcdaScreenTitle(String ccdaTitle01, String ccdaTitle02, String ccdaThankYou) {}

    /** COBOL 01 WS-DATE-TIME (WORKING-STORAGE). */
    public record WsDateTime(BigDecimal wsCurdateYear, BigDecimal wsCurdateMonth, BigDecimal wsCurdateDay, BigDecimal wsCurtimeHours, BigDecimal wsCurtimeMinute, BigDecimal wsCurtimeSecond, BigDecimal wsCurtimeMilsec, BigDecimal wsCurdateMm, BigDecimal wsCurdateDd, BigDecimal wsCurdateYy, BigDecimal wsCurtimeHh, BigDecimal wsCurtimeMm, BigDecimal wsCurtimeSs, BigDecimal wsTimestampDtYyyy, BigDecimal wsTimestampDtMm, BigDecimal wsTimestampDtDd, BigDecimal wsTimestampTmHh, BigDecimal wsTimestampTmMm, BigDecimal wsTimestampTmSs, BigDecimal wsTimestampTmMs6) {}

    /** COBOL 01 CCDA-COMMON-MESSAGES (WORKING-STORAGE). */
    public record CcdaCommonMessages(String ccdaMsgThankYou, String ccdaMsgInvalidKey) {}

    /** COBOL 01 SEC-USER-DATA (WORKING-STORAGE). */
    public record SecUserData(String secUsrId, String secUsrFname, String secUsrLname, String secUsrPwd, String secUsrType, String secUsrFiller) {}

    /** COBOL 01 CARD-RECORD (WORKING-STORAGE). */
    public record CardRecord(String cardNum, BigDecimal cardAcctId, BigDecimal cardCvvCd, String cardEmbossedName, String cardExpiraionDate, String cardActiveStatus) {}

}
