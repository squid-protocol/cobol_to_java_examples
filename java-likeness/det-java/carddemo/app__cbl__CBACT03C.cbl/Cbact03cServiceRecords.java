package com.gitgalaxy.modernized.service;

import java.math.BigDecimal;

/** Java 17 record DTOs for COBOL 01-level storage groups in {@link Cbact03cService}. */
public final class Cbact03cServiceRecords {

    private Cbact03cServiceRecords() {}

    /** COBOL 01 CARD-XREF-RECORD (WORKING-STORAGE). */
    public record CardXrefRecord(String xrefCardNum, BigDecimal xrefCustId, BigDecimal xrefAcctId) {}

    /** COBOL 01 XREFFILE-STATUS (WORKING-STORAGE). */
    public record XreffileStatus(String xreffileStat1, String xreffileStat2) {}

    /** COBOL 01 IO-STATUS (WORKING-STORAGE). */
    public record IoStatus(String ioStat1, String ioStat2) {}

    /** COBOL 01 IO-STATUS-04 (WORKING-STORAGE). */
    public record IoStatus04(BigDecimal ioStatus0401, BigDecimal ioStatus0403) {}

}
