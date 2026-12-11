package com.gitgalaxy.modernized.service;

import java.math.BigDecimal;

/** Java 17 record DTOs for COBOL 01-level storage groups in {@link Lgucus01Service}. */
public final class Lgucus01ServiceRecords {

    private Lgucus01ServiceRecords() {}

    /** COBOL 01 WS-HEADER (WORKING-STORAGE). */
    public record WsHeader(String wsEyecatcher, String wsTransid, String wsTermid, BigDecimal wsTasknum, String wsFiller, long wsCalen) {}

    /** COBOL 01 ERROR-MSG (WORKING-STORAGE). */
    public record ErrorMsg(String emDate, String emTime, String emVariable) {}

    /** COBOL 01 CA-ERROR-MSG (WORKING-STORAGE). */
    public record CaErrorMsg(String caData) {}

    /** COBOL 01 WS-COMMAREA-LENGTHS (WORKING-STORAGE). */
    public record WsCommareaLengths(long wsCaHeaderLen, long wsRequiredCaLen) {}

    /** COBOL 01 WS-VARY-FIELD (WORKING-STORAGE). */
    public record WsVaryField(long wsVaryLen, String wsVaryChar) {}

}
