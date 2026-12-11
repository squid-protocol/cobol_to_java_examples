package com.gitgalaxy.modernized.service;

/** Java 17 record DTOs for COBOL 01-level storage groups in {@link ZecsncService}. */
public final class ZecsncServiceRecords {

    private ZecsncServiceRecords() {}

    /** COBOL 01 HL-REGISTERS (WORKING-STORAGE). */
    public record HlRegisters(long hlR1, long hlR14) {}

    /** COBOL 01 Z-NC (WORKING-STORAGE). */
    public record ZNc(String zTran, String zSuffix) {}

    /** COBOL 01 TC-DATA (WORKING-STORAGE). */
    public record TcData(String tcZcnc, String tcTran) {}

    /** COBOL 01 TD-DATA (WORKING-STORAGE). */
    public record TdData(String tdDate, String tdTime, String tdTran) {}

    /** COBOL 01 ER-DATA (WORKING-STORAGE). */
    public record ErData(String erTran) {}

}
