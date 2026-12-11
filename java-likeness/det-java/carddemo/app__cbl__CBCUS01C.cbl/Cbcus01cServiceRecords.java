package com.gitgalaxy.modernized.service;

import java.math.BigDecimal;

/** Java 17 record DTOs for COBOL 01-level storage groups in {@link Cbcus01cService}. */
public final class Cbcus01cServiceRecords {

    private Cbcus01cServiceRecords() {}

    /** COBOL 01 CUSTOMER-RECORD (WORKING-STORAGE). */
    public record CustomerRecord(BigDecimal custId, String custFirstName, String custMiddleName, String custLastName, String custAddrLine1, String custAddrLine2, String custAddrLine3, String custAddrStateCd, String custAddrCountryCd, String custAddrZip, String custPhoneNum1, String custPhoneNum2, BigDecimal custSsn, String custGovtIssuedId, String custDobYyyyMmDd, String custEftAccountId, String custPriCardHolderInd, BigDecimal custFicoCreditScore) {}

    /** COBOL 01 CUSTFILE-STATUS (WORKING-STORAGE). */
    public record CustfileStatus(String custfileStat1, String custfileStat2) {}

    /** COBOL 01 IO-STATUS (WORKING-STORAGE). */
    public record IoStatus(String ioStat1, String ioStat2) {}

    /** COBOL 01 IO-STATUS-04 (WORKING-STORAGE). */
    public record IoStatus04(BigDecimal ioStatus0401, BigDecimal ioStatus0403) {}

}
