package com.gitgalaxy.modernized.service;

import java.math.BigDecimal;

/** Java 17 record DTOs for COBOL 01-level storage groups in {@link Lgastat1Service}. */
public final class Lgastat1ServiceRecords {

    private Lgastat1ServiceRecords() {}

    /** COBOL 01 WS-QAREA (WORKING-STORAGE). */
    public record WsQarea(String wsAreaD, String wsAreaT) {}

    /** COBOL 01 WS-HEADER (WORKING-STORAGE). */
    public record WsHeader(String wsEyecatcher, String wsTransid, String wsTermid, BigDecimal wsTasknum, BigDecimal wsCalen) {}

    /** COBOL 01 GENACOUNT (WORKING-STORAGE). */
    public record Genacount(String genacounter, String genatype) {}

    /** COBOL 01 WS-COMMAREA-LENGTHS (WORKING-STORAGE). */
    public record WsCommareaLengths(long wsCaHeaderLen, BigDecimal wsRequiredCaLen) {}

}
