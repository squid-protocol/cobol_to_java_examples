package com.gitgalaxy.modernized.service;

import java.math.BigDecimal;

/** Java 17 record DTOs for COBOL 01-level storage groups in {@link LgsetupService}. */
public final class LgsetupServiceRecords {

    private LgsetupServiceRecords() {}

    /** COBOL 01 WS-RECV (WORKING-STORAGE). */
    public record WsRecv(String wsRecvTranid, String wsRecvData) {}

    /** COBOL 01 READ-MSG (WORKING-STORAGE). */
    public record ReadMsg(String readMsgMsg) {}

    /** COBOL 01 WRITE-MSG (WORKING-STORAGE). */
    public record WriteMsg(String writeMsgE, String writeMsgL, BigDecimal writeMsgLow, String writeMsgH, BigDecimal writeMsgHigh) {}

    /** COBOL 01 STSQ (WORKING-STORAGE). */
    public record Stsq(String stsqName) {}

    /** COBOL 01 CA-AREA (WORKING-STORAGE). */
    public record CaArea(String caCustomerNum) {}

}
