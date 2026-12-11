package com.gitgalaxy.modernized.service;

/** Java 17 record DTOs for COBOL 01-level storage groups in {@link Zecs002Service}. */
public final class Zecs002ServiceRecords {

    private Zecs002ServiceRecords() {}

    /** COBOL 01 HL-REGISTERS (WORKING-STORAGE). */
    public record HlRegisters(long hlR1, long hlR2, long hlR3, long hlR4, long hlR5, long hlR6, long hlR14) {}

    /** COBOL 01 HL-WORK (WORKING-STORAGE). */
    public record HlWork(long hlRg, long hlOf, String hlB, String hlBuf, String hlOut, long hlT, long hlU, long hlX, long hlY) {}

    /** COBOL 01 HL-W2 (WORKING-STORAGE). */
    public record HlW2(String hlHi, String hlLo) {}

    /** COBOL 01 TD-DATA (WORKING-STORAGE). */
    public record TdData(String tdDate, String tdTime, String tdTran, String tdUid, String tdPw) {}

}
