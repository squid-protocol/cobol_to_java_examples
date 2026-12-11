package com.gitgalaxy.modernized.service;

/** Java 17 record DTOs for COBOL 01-level storage groups in {@link CobtupdtService}. */
public final class CobtupdtServiceRecords {

    private CobtupdtServiceRecords() {}

    /** COBOL 01 SQLCA (WORKING-STORAGE). */
    public record Sqlca(String sqlcaid, long sqlcabc, long sqlcode, long sqlerrml, String sqlerrmc, String sqlerrp, String sqlwarn0, String sqlwarn1, String sqlwarn2, String sqlwarn3, String sqlwarn4, String sqlwarn5, String sqlwarn6, String sqlwarn7, String sqlwarn8, String sqlwarn9, String sqlwarna, String sqlstate) {}

    /** COBOL 01 DCLTRANSACTION-TYPE (WORKING-STORAGE). */
    public record DcltransactionType(String dclTrType, long dclTrDescriptionLen, String dclTrDescriptionText) {}

    /** COBOL 01 FLAGS (WORKING-STORAGE). */
    public record Flags(String lastrec) {}

    /** COBOL 01 WORKING-VARIABLES (WORKING-STORAGE). */
    public record WorkingVariables(String wsReturnMsg) {}

    /** COBOL 01 WS-MISC-VARS (WORKING-STORAGE). */
    public record WsMiscVars(String wsVarSqlcode) {}

    /** COBOL 01 WS-INF-STATUS (WORKING-STORAGE). */
    public record WsInfStatus(String wsInfStat1, String wsInfStat2) {}

    /** COBOL 01 WS-INPUT-REC (WORKING-STORAGE). */
    public record WsInputRec(String inputRecType, String inputRecNumber, String inputRecDesc) {}

}
