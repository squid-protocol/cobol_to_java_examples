package com.gitgalaxy.modernized.service;

import java.math.BigDecimal;

/** Java 17 record DTOs for COBOL 01-level storage groups in {@link Lgwebst5Service}. */
public final class Lgwebst5ServiceRecords {

    private Lgwebst5ServiceRecords() {}

    /** COBOL 01 WS-HHMMSS (WORKING-STORAGE). */
    public record WsHhmmss(String wsHh, String wsMm, String wsSs) {}

    /** COBOL 01 WS-OLDV (WORKING-STORAGE). */
    public record WsOldv(String wsOldvhh, String wsOldvmm, String wsOldvss) {}

    /** COBOL 01 WS-HEADER (WORKING-STORAGE). */
    public record WsHeader(String wsEyecatcher, String wsTransid, String wsTermid, BigDecimal wsTasknum, BigDecimal wsCalen) {}

}
