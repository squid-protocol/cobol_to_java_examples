package com.gitgalaxy.modernized.service;

import java.math.BigDecimal;

/** Java 17 record DTOs for COBOL 01-level storage groups in {@link Bnk1dacService}. */
public final class Bnk1dacServiceRecords {

    private Bnk1dacServiceRecords() {}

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

    /** COBOL 01 COMM-OPENED-SPLIT (WORKING-STORAGE). */
    public record CommOpenedSplit(BigDecimal commOpenedSplitDd, BigDecimal commOpenedSplitMm, BigDecimal commOpenedSplitYy) {}

    /** COBOL 01 COMM-LAST-ST-SPLIT (WORKING-STORAGE). */
    public record CommLastStSplit(BigDecimal commLastStDd, BigDecimal commLastStMm, BigDecimal commLastStYy) {}

    /** COBOL 01 COMM-NEXT-ST-SPLIT (WORKING-STORAGE). */
    public record CommNextStSplit(BigDecimal commNextStDd, BigDecimal commNextStMm, BigDecimal commNextStYy) {}

    /** COBOL 01 PARMS-SUBPGM (WORKING-STORAGE). */
    public record ParmsSubpgm(String parmsSubpgmEye, String parmsSubpgmCustno, String parmsSubpgmScode, BigDecimal parmsSubpgmAccno, String parmsSubpgmAccType, BigDecimal parmsSubpgmIntRate, BigDecimal parmsSubpgmOpened, BigDecimal parmsSubpgmOverdraft, BigDecimal parmsSubpgmLastStmtDt, BigDecimal parmsSubpgmNextStmtDt, BigDecimal parmsSubpgmAvailBal, BigDecimal parmsSubpgmActualBal, String parmsSubpgmSuccess, String parmsSubpgmFailCd, String parmsSubpgmDelSuccess, String parmsSubpgmDelFailCd, String parmsSubpgmDelApplid) {}

    /** COBOL 01 INQACC-COMMAREA (WORKING-STORAGE). */
    public record InqaccCommarea(String inqaccEye, BigDecimal inqaccCustno, BigDecimal inqaccScode, BigDecimal inqaccAccno, String inqaccAccType, BigDecimal inqaccIntRate, BigDecimal inqaccOpened, BigDecimal inqaccOpenedDay, BigDecimal inqaccOpenedMonth, BigDecimal inqaccOpenedYear, BigDecimal inqaccOverdraft, BigDecimal inqaccLastStmtDt, BigDecimal inqaccLastStmtDay, BigDecimal inqaccLastStmtMonth, BigDecimal inqaccLastStmtYear, BigDecimal inqaccNextStmtDt, BigDecimal inqaccNextStmtDay, BigDecimal inqaccNextStmtMonth, BigDecimal inqaccNextStmtYear, BigDecimal inqaccAvailBal, BigDecimal inqaccActualBal, String inqaccSuccess) {}

    /** COBOL 01 WS-COMM-AREA (WORKING-STORAGE). */
    public record WsCommArea(String wsCommEye, String wsCommCustno, String wsCommScode, BigDecimal wsCommAccno, String wsCommAccType, BigDecimal wsCommIntRate, BigDecimal wsCommOpened, BigDecimal wsCommOverdraft, BigDecimal wsCommLastStmtDt, BigDecimal wsCommNextStmtDt, BigDecimal wsCommAvailBal, BigDecimal wsCommActualBal, String wsCommSuccess, String wsCommFailCd, String wsCommDelSuccess, String wsCommDelFailCd) {}

    /** COBOL 01 WS-STUFF (WORKING-STORAGE). */
    public record WsStuff(BigDecimal wsAvailBalUnsign, BigDecimal wsActBalUnsign) {}

    /** COBOL 01 WS-ORIG-DATE-GRP-X (WORKING-STORAGE). */
    public record WsOrigDateGrpX(String wsOrigDateDdX, String wsOrigDateMmX, String wsOrigDateYyyyX) {}

    /** COBOL 01 WS-TIME-DATA (WORKING-STORAGE). */
    public record WsTimeData(BigDecimal wsTimeNow, BigDecimal wsTimeNowGrpHh, BigDecimal wsTimeNowGrpMm, BigDecimal wsTimeNowGrpSs) {}

    /** COBOL 01 ABNDINFO-REC (WORKING-STORAGE). */
    public record AbndinfoRec(BigDecimal abndUtimeKey, BigDecimal abndTasknoKey, String abndApplid, String abndTranid, String abndDate, String abndTime, String abndCode, String abndProgram, BigDecimal abndRespcode, BigDecimal abndResp2code, BigDecimal abndSqlcode, String abndFreeform) {}

}
