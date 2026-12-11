package com.gitgalaxy.modernized.service;

import java.math.BigDecimal;

/** Java 17 record DTOs for COBOL 01-level storage groups in {@link Crdtagy4Service}. */
public final class Crdtagy4ServiceRecords {

    private Crdtagy4ServiceRecords() {}

    /** COBOL 01 WS-CONT-IN (WORKING-STORAGE). */
    public record WsContIn(String wsContInEyecatcher, BigDecimal wsContInSortcode, BigDecimal wsContInNumber, String wsContInName, String wsContInAddress, BigDecimal wsContInDateOfBirth, BigDecimal wsContInBirthDay, BigDecimal wsContInBirthMonth, BigDecimal wsContInBirthYear, BigDecimal wsContInCreditScore, BigDecimal wsContInCsReviewDate, String wsContInSuccess, String wsContInFailCode) {}

    /** COBOL 01 WS-CICS-WORK-AREA (WORKING-STORAGE). */
    public record WsCicsWorkArea(long wsCicsResp, long wsCicsResp2) {}

    /** COBOL 01 WS-ORIG-DATE-GRP-X (WORKING-STORAGE). */
    public record WsOrigDateGrpX(String wsOrigDateDdX, String wsOrigDateMmX, String wsOrigDateYyyyX) {}

    /** COBOL 01 WS-TIME-DATA (WORKING-STORAGE). */
    public record WsTimeData(BigDecimal wsTimeNow, BigDecimal wsTimeNowGrpHh, BigDecimal wsTimeNowGrpMm, BigDecimal wsTimeNowGrpSs) {}

    /** COBOL 01 ABNDINFO-REC (WORKING-STORAGE). */
    public record AbndinfoRec(BigDecimal abndUtimeKey, BigDecimal abndTasknoKey, String abndApplid, String abndTranid, String abndDate, String abndTime, String abndCode, String abndProgram, BigDecimal abndRespcode, BigDecimal abndResp2code, BigDecimal abndSqlcode, String abndFreeform) {}

}
