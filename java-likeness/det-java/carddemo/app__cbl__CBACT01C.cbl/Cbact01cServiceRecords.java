package com.gitgalaxy.modernized.service;

import java.math.BigDecimal;

/** Java 17 record DTOs for COBOL 01-level storage groups in {@link Cbact01cService}. */
public final class Cbact01cServiceRecords {

    private Cbact01cServiceRecords() {}

    /** COBOL 01 ACCOUNT-RECORD (WORKING-STORAGE). */
    public record AccountRecord(BigDecimal acctId, String acctActiveStatus, BigDecimal acctCurrBal, BigDecimal acctCreditLimit, BigDecimal acctCashCreditLimit, String acctOpenDate, String acctExpiraionDate, String acctReissueDate, BigDecimal acctCurrCycCredit, BigDecimal acctCurrCycDebit, String acctAddrZip, String acctGroupId) {}

    /** COBOL 01 CODATECN-REC (WORKING-STORAGE). */
    public record CodatecnRec(String codatecnType, String codatecnInpDate, String codatecn1yyyy, String codatecn1mm, String codatecn1dd, String codatecn1fil, String codatecn1oYyyy, String codatecn1iS1, String codatecn1mm2, String codatecn1iS2, String codatecn2yy, String codatecn2fil, String codatecnOuttype, String codatecn0utDate, String codatecn1oYyyy2, String codatecn1oS1, String codatecn1oMm, String codatecn1oS2, String codatecn1oDd, String codatecn1ofil, String codatecn2oYyyy, String codatecn2oMm, String codatecn2oDd, String codatecn2ofil, String codatecnErrorMsg) {}

    /** COBOL 01 ACCTFILE-STATUS (WORKING-STORAGE). */
    public record AcctfileStatus(String acctfileStat1, String acctfileStat2) {}

    /** COBOL 01 OUTFILE-STATUS (WORKING-STORAGE). */
    public record OutfileStatus(String outfileStat1, String outfileStat2) {}

    /** COBOL 01 ARRYFILE-STATUS (WORKING-STORAGE). */
    public record ArryfileStatus(String arryfileStat1, String arryfileStat2) {}

    /** COBOL 01 VBRCFILE-STATUS (WORKING-STORAGE). */
    public record VbrcfileStatus(String vbrcfileStat1, String vbrcfileStat2) {}

    /** COBOL 01 IO-STATUS (WORKING-STORAGE). */
    public record IoStatus(String ioStat1, String ioStat2) {}

    /** COBOL 01 IO-STATUS-04 (WORKING-STORAGE). */
    public record IoStatus04(BigDecimal ioStatus0401, BigDecimal ioStatus0403) {}

    /** COBOL 01 VBRC-REC1 (WORKING-STORAGE). */
    public record VbrcRec1(BigDecimal vb1AcctId, String vb1AcctActiveStatus) {}

    /** COBOL 01 VBRC-REC2 (WORKING-STORAGE). */
    public record VbrcRec2(BigDecimal vb2AcctId, BigDecimal vb2AcctCurrBal, BigDecimal vb2AcctCreditLimit, String vb2AcctReissueYyyy) {}

    /** COBOL 01 WS-ACCT-REISSUE-DATE (WORKING-STORAGE). */
    public record WsAcctReissueDate(String wsAcctReissueYyyy, String wsFiller1, String wsAcctReissueMm, String wsFiller2, String wsAcctReissueDd) {}

}
