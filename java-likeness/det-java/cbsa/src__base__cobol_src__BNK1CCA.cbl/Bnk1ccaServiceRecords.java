package com.gitgalaxy.modernized.service;

import java.math.BigDecimal;

/** Java 17 record DTOs for COBOL 01-level storage groups in {@link Bnk1ccaService}. */
public final class Bnk1ccaServiceRecords {

    private Bnk1ccaServiceRecords() {}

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

    /** COBOL 01 BNK1ACCI (WORKING-STORAGE). */
    public record Bnk1acci(long companyl, String companyf, String companya, String companyi, long custnol, String custnof, String custnoa, String custnoi, long accountl, String accountf, String accounta, String accounti, long messagel, String messagef, String messagea, String messagei, long dummyl, String dummyf, String dummya, String dummyi) {}

    /** COBOL 01 COMM-DOB-SPLIT (WORKING-STORAGE). */
    public record CommDobSplit(BigDecimal commDobSplitDd, BigDecimal commDobSplitMm, BigDecimal commDobSplitYyyy) {}

    /** COBOL 01 COMM-ADDR-SPLIT (WORKING-STORAGE). */
    public record CommAddrSplit(String commAddrSplit1, String commAddrSplit2, String commAddrSplit3) {}

    /** COBOL 01 WS-COMM-AREA (WORKING-STORAGE). */
    public record WsCommArea(String wsCommEye, String wsCommScode, String wsCommCustno, String wsCommName, String wsCommAddr, BigDecimal wsCommDob) {}

    /** COBOL 01 WS-CONVERSION (WORKING-STORAGE). */
    public record WsConversion(BigDecimal wsAvailBal9, String wsAvailBalXPnd, String wsAvailBalXPnce, BigDecimal wsActBal9, String wsActBalXPnd, String wsActBalXPnce) {}

    /** COBOL 01 INQACCCU-COMMAREA (WORKING-STORAGE). */
    public record InqacccuCommarea(long numberOfAccounts, BigDecimal customerNumber, String commSuccess, String commFailCode, String customerFound, String commEye, String commCustno, String commScode, BigDecimal commAccno, String commAccType, BigDecimal commIntRate, BigDecimal commOpened, BigDecimal commOpenedDay, BigDecimal commOpenedMonth, BigDecimal commOpenedYear, BigDecimal commOverdraft, BigDecimal commLastStmtDt, BigDecimal commLastStmtDay, BigDecimal commLastStmtMonth, BigDecimal commLastStmtYear, BigDecimal commNextStmtDt, BigDecimal commNextStmtDay, BigDecimal commNextStmtMonth, BigDecimal commNextStmtYear, BigDecimal commAvailBal, BigDecimal commActualBal) {}

    /** COBOL 01 WS-ORIG-DATE-GRP-X (WORKING-STORAGE). */
    public record WsOrigDateGrpX(String wsOrigDateDdX, String wsOrigDateMmX, String wsOrigDateYyyyX) {}

    /** COBOL 01 WS-TIME-DATA (WORKING-STORAGE). */
    public record WsTimeData(BigDecimal wsTimeNow, BigDecimal wsTimeNowGrpHh, BigDecimal wsTimeNowGrpMm, BigDecimal wsTimeNowGrpSs) {}

    /** COBOL 01 ABNDINFO-REC (WORKING-STORAGE). */
    public record AbndinfoRec(BigDecimal abndUtimeKey, BigDecimal abndTasknoKey, String abndApplid, String abndTranid, String abndDate, String abndTime, String abndCode, String abndProgram, BigDecimal abndRespcode, BigDecimal abndResp2code, BigDecimal abndSqlcode, String abndFreeform) {}

}
