package com.gitgalaxy.modernized.service;

import java.math.BigDecimal;

/** Java 17 record DTOs for COBOL 01-level storage groups in {@link CocrdlicService}. */
public final class CocrdlicServiceRecords {

    private CocrdlicServiceRecords() {}

    /** COBOL 01 WS-MISC-STORAGE (WORKING-STORAGE). */
    public record WsMiscStorage(long wsRespCd, long wsReasCd, String wsTranid, String wsInputFlag, String wsEditAcctFlag, String wsEditCardFlag, BigDecimal wsEditSelectCounter, String wsEditSelectFlags, String wsEditSelectErrorFlags, String wsRowCrdselectError, long i, long iSelected, String cardAcctIdX, String cardCvvCdX, String flgProtectSelectRows, String wsLongMsg, String wsInfoMsg, String wsErrorMsg, String wsPfkFlag, String wsContextFlag, String wsCardRidCardnum, BigDecimal wsCardRidAcctId, long wsScrnCounter, String wsFilterRecordFlag, String wsRecordsToProcessFlag, String errorOpname, String errorFile, String errorResp, String errorResp2) {}

    /** COBOL 01 WS-CONSTANTS (WORKING-STORAGE). */
    public record WsConstants(long wsMaxScreenLines, String litThispgm, String litThistranid, String litThismapset, String litThismap, String litMenupgm, String litMenutranid, String litMenumapset, String litMenumap, String litCarddtlpgm, String litCarddtltranid, String litCarddtlmapset, String litCarddtlmap, String litCardupdpgm, String litCardupdtranid, String litCardupdmapset, String litCardupdmap, String litCardFile, String litCardFileAcctPath) {}

    /** COBOL 01 CC-WORK-AREAS (WORKING-STORAGE). */
    public record CcWorkAreas(String ccardAid, String ccardNextProg, String ccardNextMapset, String ccardNextMap, String ccardErrorMsg, String ccardReturnMsg, String ccAcctId, String ccCardNum, String ccCustId) {}

    /** COBOL 01 CARDDEMO-COMMAREA (WORKING-STORAGE). */
    public record CarddemoCommarea(String cdemoFromTranid, String cdemoFromProgram, String cdemoToTranid, String cdemoToProgram, String cdemoUserId, String cdemoUserType, BigDecimal cdemoPgmContext, BigDecimal cdemoCustId, String cdemoCustFname, String cdemoCustMname, String cdemoCustLname, BigDecimal cdemoAcctId, String cdemoAcctStatus, BigDecimal cdemoCardNum, String cdemoLastMap, String cdemoLastMapset) {}

    /** COBOL 01 WS-THIS-PROGCOMMAREA (WORKING-STORAGE). */
    public record WsThisProgcommarea(String wsCaLastCardNum, BigDecimal wsCaLastCardAcctId, String wsCaFirstCardNum, BigDecimal wsCaFirstCardAcctId, BigDecimal wsCaScreenNum, BigDecimal wsCaLastPageDisplayed, String wsCaNextPageInd, String wsReturnFlag, String wsAllRows, String wsRowAcctno, String wsRowCardNum, String wsRowCardStatus) {}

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
