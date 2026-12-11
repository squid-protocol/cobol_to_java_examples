package com.gitgalaxy.modernized.service;

import java.math.BigDecimal;

/** Java 17 record DTOs for COBOL 01-level storage groups in {@link Cbact02cService}. */
public final class Cbact02cServiceRecords {

    private Cbact02cServiceRecords() {}

    /** COBOL 01 CARD-RECORD (WORKING-STORAGE). */
    public record CardRecord(String cardNum, BigDecimal cardAcctId, BigDecimal cardCvvCd, String cardEmbossedName, String cardExpiraionDate, String cardActiveStatus) {}

    /** COBOL 01 CARDFILE-STATUS (WORKING-STORAGE). */
    public record CardfileStatus(String cardfileStat1, String cardfileStat2) {}

    /** COBOL 01 IO-STATUS (WORKING-STORAGE). */
    public record IoStatus(String ioStat1, String ioStat2) {}

    /** COBOL 01 IO-STATUS-04 (WORKING-STORAGE). */
    public record IoStatus04(BigDecimal ioStatus0401, BigDecimal ioStatus0403) {}

}
