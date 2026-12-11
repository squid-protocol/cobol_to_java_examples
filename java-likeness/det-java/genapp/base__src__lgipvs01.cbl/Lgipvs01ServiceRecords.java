package com.gitgalaxy.modernized.service;

import java.math.BigDecimal;

/** Java 17 record DTOs for COBOL 01-level storage groups in {@link Lgipvs01Service}. */
public final class Lgipvs01ServiceRecords {

    private Lgipvs01ServiceRecords() {}

    /** COBOL 01 WS-RECV (WORKING-STORAGE). */
    public record WsRecv(String wsRecvTranid, String wsRecvData) {}

    /** COBOL 01 WRITE-MSG (WORKING-STORAGE). */
    public record WriteMsg(String writeMsgText, String writeMsgType, BigDecimal writeMsgCustnum, BigDecimal writeMsgPolnum) {}

    /** COBOL 01 PART-KEY (WORKING-STORAGE). */
    public record PartKey(String partKeyType, BigDecimal partKeyNum) {}

    /** COBOL 01 CA-AREA (WORKING-STORAGE). */
    public record CaArea(String caPolicyType, String caCustomerNum, String caPolicyNum) {}

}
