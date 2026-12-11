package com.gitgalaxy.modernized.service;

/** Java 17 record DTOs for COBOL 01-level storage groups in {@link Lgucvs01Service}. */
public final class Lgucvs01ServiceRecords {

    private Lgucvs01ServiceRecords() {}

    /** COBOL 01 ERROR-MSG (WORKING-STORAGE). */
    public record ErrorMsg(String emDate, String emTime, String emCusnum, String emResprc, String emResp2rc) {}

    /** COBOL 01 CA-ERROR-MSG (WORKING-STORAGE). */
    public record CaErrorMsg(String caData) {}

}
