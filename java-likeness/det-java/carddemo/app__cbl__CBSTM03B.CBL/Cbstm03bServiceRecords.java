package com.gitgalaxy.modernized.service;

/** Java 17 record DTOs for COBOL 01-level storage groups in {@link Cbstm03bService}. */
public final class Cbstm03bServiceRecords {

    private Cbstm03bServiceRecords() {}

    /** COBOL 01 TRNXFILE-STATUS (WORKING-STORAGE). */
    public record TrnxfileStatus(String trnxfileStat1, String trnxfileStat2) {}

    /** COBOL 01 XREFFILE-STATUS (WORKING-STORAGE). */
    public record XreffileStatus(String xreffileStat1, String xreffileStat2) {}

    /** COBOL 01 CUSTFILE-STATUS (WORKING-STORAGE). */
    public record CustfileStatus(String custfileStat1, String custfileStat2) {}

    /** COBOL 01 ACCTFILE-STATUS (WORKING-STORAGE). */
    public record AcctfileStatus(String acctfileStat1, String acctfileStat2) {}

}
