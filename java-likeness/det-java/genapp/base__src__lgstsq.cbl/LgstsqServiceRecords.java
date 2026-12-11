package com.gitgalaxy.modernized.service;

/** Java 17 record DTOs for COBOL 01-level storage groups in {@link LgstsqService}. */
public final class LgstsqServiceRecords {

    private LgstsqServiceRecords() {}

    /** COBOL 01 WS-RECV (WORKING-STORAGE). */
    public record WsRecv(String wsRecvTranid, String wsRecvData) {}

    /** COBOL 01 WRITE-MSG (WORKING-STORAGE). */
    public record WriteMsg(String writeMsgSysid, String fillerX, String writeMsgMsg) {}

    /** COBOL 01 STSQ (WORKING-STORAGE). */
    public record Stsq(String stsqName) {}

}
