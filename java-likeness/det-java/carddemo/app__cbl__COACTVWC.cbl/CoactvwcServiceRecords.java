package com.gitgalaxy.modernized.service;

import java.math.BigDecimal;

/** Java 17 record DTOs for COBOL 01-level storage groups in {@link CoactvwcService}. */
public final class CoactvwcServiceRecords {

    private CoactvwcServiceRecords() {}

    /** COBOL 01 WS-MISC-STORAGE (WORKING-STORAGE). */
    public record WsMiscStorage(long wsRespCd, long wsReasCd, String wsTranid, String wsInputFlag, String wsPfkFlag, String wsEditAcctFlag, String wsEditCustFlag, String wsCardRidCardnum, BigDecimal wsCardRidCustId, BigDecimal wsCardRidAcctId, String wsAccountMasterReadFlag, String wsCustMasterReadFlag, String errorOpname, String errorFile, String errorResp, String errorResp2, String wsLongMsg, String wsInfoMsg, String wsReturnMsg) {}

    /** COBOL 01 WS-LITERALS (WORKING-STORAGE). */
    public record WsLiterals(String litThispgm, String litThistranid, String litThismapset, String litThismap, String litCclistpgm, String litCclisttranid, String litCclistmapset, String litCclistmap, String litCardupdatepgm, String litCardudpatetranid, String litCardupdatemapset, String litCardupdatemap, String litMenupgm, String litMenutranid, String litMenumapset, String litMenumap, String litCarddtlpgm, String litCarddtltranid, String litCarddtlmapset, String litCarddtlmap, String litAcctfilename, String litCardfilename, String litCustfilename, String litCardfilenameAcctPath, String litCardxrefnameAcctPath, String litAllAlphaFrom, String litAllSpacesTo, String litUpper, String litLower) {}

    /** COBOL 01 CC-WORK-AREAS (WORKING-STORAGE). */
    public record CcWorkAreas(String ccardAid, String ccardNextProg, String ccardNextMapset, String ccardNextMap, String ccardErrorMsg, String ccardReturnMsg, String ccAcctId, String ccCardNum, String ccCustId) {}

    /** COBOL 01 CARDDEMO-COMMAREA (WORKING-STORAGE). */
    public record CarddemoCommarea(String cdemoFromTranid, String cdemoFromProgram, String cdemoToTranid, String cdemoToProgram, String cdemoUserId, String cdemoUserType, BigDecimal cdemoPgmContext, BigDecimal cdemoCustId, String cdemoCustFname, String cdemoCustMname, String cdemoCustLname, BigDecimal cdemoAcctId, String cdemoAcctStatus, BigDecimal cdemoCardNum, String cdemoLastMap, String cdemoLastMapset) {}

    /** COBOL 01 WS-THIS-PROGCOMMAREA (WORKING-STORAGE). */
    public record WsThisProgcommarea(String caFromProgram, String caFromTranid) {}

    /** COBOL 01 CCDA-SCREEN-TITLE (WORKING-STORAGE). */
    public record CcdaScreenTitle(String ccdaTitle01, String ccdaTitle02, String ccdaThankYou) {}

    /** COBOL 01 WS-DATE-TIME (WORKING-STORAGE). */
    public record WsDateTime(BigDecimal wsCurdateYear, BigDecimal wsCurdateMonth, BigDecimal wsCurdateDay, BigDecimal wsCurtimeHours, BigDecimal wsCurtimeMinute, BigDecimal wsCurtimeSecond, BigDecimal wsCurtimeMilsec, BigDecimal wsCurdateMm, BigDecimal wsCurdateDd, BigDecimal wsCurdateYy, BigDecimal wsCurtimeHh, BigDecimal wsCurtimeMm, BigDecimal wsCurtimeSs, BigDecimal wsTimestampDtYyyy, BigDecimal wsTimestampDtMm, BigDecimal wsTimestampDtDd, BigDecimal wsTimestampTmHh, BigDecimal wsTimestampTmMm, BigDecimal wsTimestampTmSs, BigDecimal wsTimestampTmMs6) {}

    /** COBOL 01 CCDA-COMMON-MESSAGES (WORKING-STORAGE). */
    public record CcdaCommonMessages(String ccdaMsgThankYou, String ccdaMsgInvalidKey) {}

    /** COBOL 01 ABEND-DATA (WORKING-STORAGE). */
    public record AbendData(String abendCode, String abendCulprit, String abendReason, String abendMsg) {}

    /** COBOL 01 SEC-USER-DATA (WORKING-STORAGE). */
    public record SecUserData(String secUsrId, String secUsrFname, String secUsrLname, String secUsrPwd, String secUsrType, String secUsrFiller) {}

    /** COBOL 01 ACCOUNT-RECORD (WORKING-STORAGE). */
    public record AccountRecord(BigDecimal acctId, String acctActiveStatus, BigDecimal acctCurrBal, BigDecimal acctCreditLimit, BigDecimal acctCashCreditLimit, String acctOpenDate, String acctExpiraionDate, String acctReissueDate, BigDecimal acctCurrCycCredit, BigDecimal acctCurrCycDebit, String acctAddrZip, String acctGroupId) {}

    /** COBOL 01 CARD-RECORD (WORKING-STORAGE). */
    public record CardRecord(String cardNum, BigDecimal cardAcctId, BigDecimal cardCvvCd, String cardEmbossedName, String cardExpiraionDate, String cardActiveStatus) {}

    /** COBOL 01 CARD-XREF-RECORD (WORKING-STORAGE). */
    public record CardXrefRecord(String xrefCardNum, BigDecimal xrefCustId, BigDecimal xrefAcctId) {}

    /** COBOL 01 CUSTOMER-RECORD (WORKING-STORAGE). */
    public record CustomerRecord(BigDecimal custId, String custFirstName, String custMiddleName, String custLastName, String custAddrLine1, String custAddrLine2, String custAddrLine3, String custAddrStateCd, String custAddrCountryCd, String custAddrZip, String custPhoneNum1, String custPhoneNum2, BigDecimal custSsn, String custGovtIssuedId, String custDobYyyyMmDd, String custEftAccountId, String custPriCardHolderInd, BigDecimal custFicoCreditScore) {}

}
