package com.gitgalaxy.modernized.service;

import java.math.BigDecimal;

/** Java 17 record DTOs for COBOL 01-level storage groups in {@link CoactupcService}. */
public final class CoactupcServiceRecords {

    private CoactupcServiceRecords() {}

    /** COBOL 01 WS-LITERALS (WORKING-STORAGE). */
    public record WsLiterals(String litThispgm, String litThistranid, String litThismapset, String litThismap, String litCardupdatePgm, String litCardupdateTranid, String litCardupdateMapset, String litCardupdateMap, String litCclistpgm, String litCclisttranid, String litCclistmapset, String litCclistmap, String litMenupgm, String litMenutranid, String litMenumapset, String litMenumap, String litCarddtlpgm, String litCarddtltranid, String litCarddtlmapset, String litCarddtlmap, String litAcctfilename, String litCustfilename, String litCardfilename, String litCardfilenameAcctPath, String litCardxrefnameAcctPath, String litUpper, String litLower, String litNumbers) {}

    /** COBOL 01 CC-WORK-AREAS (WORKING-STORAGE). */
    public record CcWorkAreas(String ccardAid, String ccardNextProg, String ccardNextMapset, String ccardNextMap, String ccardErrorMsg, String ccardReturnMsg, String ccAcctId, String ccCardNum, String ccCustId) {}

    /** COBOL 01 US-STATE-ZIPCODE-TO-EDIT (WORKING-STORAGE). */
    public record UsStateZipcodeToEdit(String usStateAndFirstZip2, String last3OfZip) {}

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

    /** COBOL 01 CARD-XREF-RECORD (WORKING-STORAGE). */
    public record CardXrefRecord(String xrefCardNum, BigDecimal xrefCustId, BigDecimal xrefAcctId) {}

    /** COBOL 01 CUSTOMER-RECORD (WORKING-STORAGE). */
    public record CustomerRecord(BigDecimal custId, String custFirstName, String custMiddleName, String custLastName, String custAddrLine1, String custAddrLine2, String custAddrLine3, String custAddrStateCd, String custAddrCountryCd, String custAddrZip, String custPhoneNum1, String custPhoneNum2, BigDecimal custSsn, String custGovtIssuedId, String custDobYyyyMmDd, String custEftAccountId, String custPriCardHolderInd, BigDecimal custFicoCreditScore) {}

    /** COBOL 01 CARDDEMO-COMMAREA (WORKING-STORAGE). */
    public record CarddemoCommarea(String cdemoFromTranid, String cdemoFromProgram, String cdemoToTranid, String cdemoToProgram, String cdemoUserId, String cdemoUserType, BigDecimal cdemoPgmContext, BigDecimal cdemoCustId, String cdemoCustFname, String cdemoCustMname, String cdemoCustLname, BigDecimal cdemoAcctId, String cdemoAcctStatus, BigDecimal cdemoCardNum, String cdemoLastMap, String cdemoLastMapset) {}

}
