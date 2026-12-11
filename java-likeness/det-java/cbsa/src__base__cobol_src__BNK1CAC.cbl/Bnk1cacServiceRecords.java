package com.gitgalaxy.modernized.service;

import java.math.BigDecimal;

/** Java 17 record DTOs for COBOL 01-level storage groups in {@link Bnk1cacService}. */
public final class Bnk1cacServiceRecords {

    private Bnk1cacServiceRecords() {}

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

    /** COBOL 01 WS-COMM-AREA (WORKING-STORAGE). */
    public record WsCommArea(BigDecimal wsCommCustno, String wsCommAcctype, BigDecimal wsCommIntrt, BigDecimal wsCommOverdr) {}

    /** COBOL 01 DATE-REFORMED (WORKING-STORAGE). */
    public record DateReformed(String nstmtddChar, BigDecimal nstmtddNum, String nstmtmmiChar, BigDecimal nstmtmmiNum, String nstmtyyiChar, BigDecimal nstmtyyiNum) {}

    /** COBOL 01 MORE-STRING-CONVS (WORKING-STORAGE). */
    public record MoreStringConvs(String nstChar, BigDecimal nstNum) {}

    /** COBOL 01 SUBPGM-PARMS (WORKING-STORAGE). */
    public record SubpgmParms(String subpgmEyecatcher, BigDecimal subpgmCustno, BigDecimal subpgmSortcode, BigDecimal subpgmNumber, String subpgmAccType, BigDecimal subpgmIntRt, BigDecimal subpgmOpened, BigDecimal subpgmOverdrLim, BigDecimal subpgmLastStmtDt, BigDecimal subpgmNextStmtDt, BigDecimal subpgmAvailBal, BigDecimal subpgmActBal, String subpgmSuccess, String subpgmFailCode) {}

    /** COBOL 01 WS-ORIG-DATE-GRP-X (WORKING-STORAGE). */
    public record WsOrigDateGrpX(String wsOrigDateDdX, String wsOrigDateMmX, String wsOrigDateYyyyX) {}

    /** COBOL 01 WS-TIME-DATA (WORKING-STORAGE). */
    public record WsTimeData(BigDecimal wsTimeNow, BigDecimal wsTimeNowGrpHh, BigDecimal wsTimeNowGrpMm, BigDecimal wsTimeNowGrpSs) {}

    /** COBOL 01 ABNDINFO-REC (WORKING-STORAGE). */
    public record AbndinfoRec(BigDecimal abndUtimeKey, BigDecimal abndTasknoKey, String abndApplid, String abndTranid, String abndDate, String abndTime, String abndCode, String abndProgram, BigDecimal abndRespcode, BigDecimal abndResp2code, BigDecimal abndSqlcode, String abndFreeform) {}

}
