package com.gitgalaxy.modernized.service;

import java.math.BigDecimal;

/** Java 17 record DTOs for COBOL 01-level storage groups in {@link Bnk1uacService}. */
public final class Bnk1uacServiceRecords {

    private Bnk1uacServiceRecords() {}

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

    /** COBOL 01 WS-DATE-SPLIT (WORKING-STORAGE). */
    public record WsDateSplit(BigDecimal wsDateSplitDd, BigDecimal wsDateSplitMm, BigDecimal wsDateSplitYy) {}

    /** COBOL 01 WS-CONVERSION (WORKING-STORAGE). */
    public record WsConversion(String wsConvertPicx, String wsConvertSign, BigDecimal wsConvertDec, String wsConvertPoint, BigDecimal wsConvertRemain) {}

    /** COBOL 01 INT-RT-CONVERT (WORKING-STORAGE). */
    public record IntRtConvert(String intRtX, BigDecimal intRt9) {}

    /** COBOL 01 WS-COMM-AREA (WORKING-STORAGE). */
    public record WsCommArea(String wsCommEye, String wsCommCustno, String wsCommScode, BigDecimal wsCommAccno, String wsCommAccType, BigDecimal wsCommIntRate, BigDecimal wsCommOpened, BigDecimal wsCommOverdraft, BigDecimal wsCommLastStmtDt, BigDecimal wsCommNextStmtDt, BigDecimal wsCommAvailBal, BigDecimal wsCommActualBal, String wsCommSuccess) {}

    /** COBOL 01 WS-ORIG-DATE-GRP-X (WORKING-STORAGE). */
    public record WsOrigDateGrpX(String wsOrigDateDdX, String wsOrigDateMmX, String wsOrigDateYyyyX) {}

    /** COBOL 01 WS-TIME-DATA (WORKING-STORAGE). */
    public record WsTimeData(BigDecimal wsTimeNow, BigDecimal wsTimeNowGrpHh, BigDecimal wsTimeNowGrpMm, BigDecimal wsTimeNowGrpSs) {}

    /** COBOL 01 ABNDINFO-REC (WORKING-STORAGE). */
    public record AbndinfoRec(BigDecimal abndUtimeKey, BigDecimal abndTasknoKey, String abndApplid, String abndTranid, String abndDate, String abndTime, String abndCode, String abndProgram, BigDecimal abndRespcode, BigDecimal abndResp2code, BigDecimal abndSqlcode, String abndFreeform) {}

}
