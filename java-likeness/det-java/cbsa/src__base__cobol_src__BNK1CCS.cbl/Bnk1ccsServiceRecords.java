package com.gitgalaxy.modernized.service;

import java.math.BigDecimal;

/** Java 17 record DTOs for COBOL 01-level storage groups in {@link Bnk1ccsService}. */
public final class Bnk1ccsServiceRecords {

    private Bnk1ccsServiceRecords() {}

    /** COBOL 01 WS-CICS-WORK-AREA (WORKING-STORAGE). */
    public record WsCicsWorkArea(long wsCicsResp, long wsCicsResp2) {}

    /** COBOL 01 WS-FAIL-INFO (WORKING-STORAGE). */
    public record WsFailInfo(String wsCicsFailMsg, BigDecimal wsCicsRespDisp, BigDecimal wsCicsResp2Disp) {}

    /** COBOL 01 SWITCHES (WORKING-STORAGE). */
    public record Switches(String validDataSw) {}

    /** COBOL 01 FLAGS (WORKING-STORAGE). */
    public record Flags(String sendFlag) {}

    /** COBOL 01 ACTION-ALPHA (WORKING-STORAGE). */
    public record ActionAlpha(BigDecimal actionNum) {}

    /** COBOL 01 COMM-DOB-SPLIT (WORKING-STORAGE). */
    public record CommDobSplit(BigDecimal commDobSplitDd, BigDecimal commDobSplitMm, BigDecimal commDobSplitYyyy) {}

    /** COBOL 01 COMM-ADDR-SPLIT (WORKING-STORAGE). */
    public record CommAddrSplit(String commAddrSplit1, String commAddrSplit2, String commAddrSplit3) {}

    /** COBOL 01 WS-COMM-AREA (WORKING-STORAGE). */
    public record WsCommArea(String wsCommData, long wsCommTerm) {}

    /** COBOL 01 DATE-REFORMED (WORKING-STORAGE). */
    public record DateReformed(String dobddiChar, BigDecimal dobddiNum, String dobmmiChar, BigDecimal dobmmiNum, String dobyyiChar, BigDecimal dobyyiNum) {}

    /** COBOL 01 WS-ADDR-SPLIT (WORKING-STORAGE). */
    public record WsAddrSplit(String wsAddrSplit1, String wsAddrSplit2, String wsAddrSplit3) {}

    /** COBOL 01 SUBPGM-PARMS (WORKING-STORAGE). */
    public record SubpgmParms(String subpgmEyecatcher, BigDecimal subpgmSortcode, BigDecimal subpgmNumber, String subpgmName, String subpgmAddress, BigDecimal subpgmDateOfBirth, BigDecimal subpgmBirthDay, BigDecimal subpgmBirthMonth, BigDecimal subpgmBirthYear, BigDecimal subpgmCreditScore, BigDecimal subpgmCsReviewDate, String subpgmSuccess, String subpgmFailCode) {}

    /** COBOL 01 WS-ORIG-DATE-GRP-X (WORKING-STORAGE). */
    public record WsOrigDateGrpX(String wsOrigDateDdX, String wsOrigDateMmX, String wsOrigDateYyyyX) {}

    /** COBOL 01 WS-TIME-DATA (WORKING-STORAGE). */
    public record WsTimeData(BigDecimal wsTimeNow, BigDecimal wsTimeNowGrpHh, BigDecimal wsTimeNowGrpMm, BigDecimal wsTimeNowGrpSs) {}

    /** COBOL 01 ABNDINFO-REC (WORKING-STORAGE). */
    public record AbndinfoRec(BigDecimal abndUtimeKey, BigDecimal abndTasknoKey, String abndApplid, String abndTranid, String abndDate, String abndTime, String abndCode, String abndProgram, BigDecimal abndRespcode, BigDecimal abndResp2code, BigDecimal abndSqlcode, String abndFreeform) {}

}
