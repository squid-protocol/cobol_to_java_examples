package com.gitgalaxy.modernized.service;

import java.math.BigDecimal;

/** Java 17 record DTOs for COBOL 01-level storage groups in {@link Bnk1craService}. */
public final class Bnk1craServiceRecords {

    private Bnk1craServiceRecords() {}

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

    /** COBOL 01 WS-STUFF1 (WORKING-STORAGE). */
    public record WsStuff1(BigDecimal wsCommActBalUnsign) {}

    /** COBOL 01 WS-STUFF3 (WORKING-STORAGE). */
    public record WsStuff3(BigDecimal wsCommAmtUnsign) {}

    /** COBOL 01 WS-STUFF5 (WORKING-STORAGE). */
    public record WsStuff5(BigDecimal wsCommAvBalUnsign) {}

    /** COBOL 01 WS-COMM-AREA (WORKING-STORAGE). */
    public record WsCommArea(String wsCommAccno, String wsCommSign, BigDecimal wsCommAmt) {}

    /** COBOL 01 WS-CONVERSIONA (WORKING-STORAGE). */
    public record WsConversiona(String wsConvertPic1, String wsConvertPic11st, String wsConvertPic1Point, String wsConvertPic12nd) {}

    /** COBOL 01 WS-CONVERSIONB (WORKING-STORAGE). */
    public record WsConversionb(String wsConvertPicx, BigDecimal wsConvertDec, String wsConvertPoint, BigDecimal wsConvertRemain) {}

    /** COBOL 01 SUBPGM-PARMS (WORKING-STORAGE). */
    public record SubpgmParms(String subpgmAccno, BigDecimal subpgmAmt, BigDecimal subpgmSortc, BigDecimal subpgmAvBal, BigDecimal subpgmActBal, String subpgmApplid, String subpgmUserid, String subpgmFacilityName, String subpgmNetwrkId, long subpgmFaciltype, String subpgmSuccess, String subpgmFailCode) {}

    /** COBOL 01 WS-ORIG-DATE-GRP-X (WORKING-STORAGE). */
    public record WsOrigDateGrpX(String wsOrigDateDdX, String wsOrigDateMmX, String wsOrigDateYyyyX) {}

    /** COBOL 01 WS-TIME-DATA (WORKING-STORAGE). */
    public record WsTimeData(BigDecimal wsTimeNow, BigDecimal wsTimeNowGrpHh, BigDecimal wsTimeNowGrpMm, BigDecimal wsTimeNowGrpSs) {}

    /** COBOL 01 ABNDINFO-REC (WORKING-STORAGE). */
    public record AbndinfoRec(BigDecimal abndUtimeKey, BigDecimal abndTasknoKey, String abndApplid, String abndTranid, String abndDate, String abndTime, String abndCode, String abndProgram, BigDecimal abndRespcode, BigDecimal abndResp2code, BigDecimal abndSqlcode, String abndFreeform) {}

}
