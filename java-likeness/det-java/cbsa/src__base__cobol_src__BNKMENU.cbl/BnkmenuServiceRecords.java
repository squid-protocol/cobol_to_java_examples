package com.gitgalaxy.modernized.service;

import java.math.BigDecimal;

/** Java 17 record DTOs for COBOL 01-level storage groups in {@link BnkmenuService}. */
public final class BnkmenuServiceRecords {

    private BnkmenuServiceRecords() {}

    /** COBOL 01 WS-CICS-WORK-AREA (WORKING-STORAGE). */
    public record WsCicsWorkArea(long wsCicsResp, long wsCicsResp2) {}

    /** COBOL 01 WS-FAIL-INFO (WORKING-STORAGE). */
    public record WsFailInfo(String wsCicsFailMsg, BigDecimal wsCicsRespDisp, BigDecimal wsCicsResp2Disp) {}

    /** COBOL 01 SWITCHES (WORKING-STORAGE). */
    public record Switches(String validDataSw) {}

    /** COBOL 01 FLAGS (WORKING-STORAGE). */
    public record Flags(String sendFlag) {}

    /** COBOL 01 ACTION-ALPHA (WORKING-STORAGE). */
    public record ActionAlpha(String actionChar) {}

    /** COBOL 01 BNK1MEI (WORKING-STORAGE). */
    public record Bnk1mei(long companyl, String companyf, String companya, String companyi, long actionl, String actionf, String actiona, String actioni, long messagel, String messagef, String messagea, String messagei, long dummyl, String dummyf, String dummya, String dummyi) {}

    /** COBOL 01 WS-ORIG-DATE-GRP-X (WORKING-STORAGE). */
    public record WsOrigDateGrpX(String wsOrigDateDdX, String wsOrigDateMmX, String wsOrigDateYyyyX) {}

    /** COBOL 01 WS-TIME-DATA (WORKING-STORAGE). */
    public record WsTimeData(BigDecimal wsTimeNow, BigDecimal wsTimeNowGrpHh, BigDecimal wsTimeNowGrpMm, BigDecimal wsTimeNowGrpSs) {}

    /** COBOL 01 ABNDINFO-REC (WORKING-STORAGE). */
    public record AbndinfoRec(BigDecimal abndUtimeKey, BigDecimal abndTasknoKey, String abndApplid, String abndTranid, String abndDate, String abndTime, String abndCode, String abndProgram, BigDecimal abndRespcode, BigDecimal abndResp2code, BigDecimal abndSqlcode, String abndFreeform) {}

}
