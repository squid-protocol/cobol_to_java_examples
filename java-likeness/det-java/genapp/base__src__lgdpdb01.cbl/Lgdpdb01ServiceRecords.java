package com.gitgalaxy.modernized.service;

import java.math.BigDecimal;

/** Java 17 record DTOs for COBOL 01-level storage groups in {@link Lgdpdb01Service}. */
public final class Lgdpdb01ServiceRecords {

    private Lgdpdb01ServiceRecords() {}

    /** COBOL 01 WS-HEADER (WORKING-STORAGE). */
    public record WsHeader(String wsEyecatcher, String wsTransid, String wsTermid, BigDecimal wsTasknum, String wsFiller, long wsCalen) {}

    /** COBOL 01 ERROR-MSG (WORKING-STORAGE). */
    public record ErrorMsg(String emDate, String emTime, String emCusnum, String emPolnum, String emSqlreq, String emSqlrc) {}

    /** COBOL 01 CA-ERROR-MSG (WORKING-STORAGE). */
    public record CaErrorMsg(String caData) {}

    /** COBOL 01 WS-COMMAREA-LENGTHS (WORKING-STORAGE). */
    public record WsCommareaLengths(long wsCaHeaderLen) {}

    /** COBOL 01 DB2-IN-INTEGERS (WORKING-STORAGE). */
    public record Db2InIntegers(long db2CustomernumInt, long db2PolicynumInt) {}

    /** COBOL 01 SQLCA (WORKING-STORAGE). */
    public record Sqlca(String sqlcaid, long sqlcabc, long sqlcode, long sqlerrml, String sqlerrmc, String sqlerrp, String sqlwarn0, String sqlwarn1, String sqlwarn2, String sqlwarn3, String sqlwarn4, String sqlwarn5, String sqlwarn6, String sqlwarn7, String sqlwarn8, String sqlwarn9, String sqlwarna, String sqlstate) {}

}
