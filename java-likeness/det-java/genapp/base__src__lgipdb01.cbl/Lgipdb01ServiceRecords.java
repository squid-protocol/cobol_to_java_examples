package com.gitgalaxy.modernized.service;

import java.math.BigDecimal;

/** Java 17 record DTOs for COBOL 01-level storage groups in {@link Lgipdb01Service}. */
public final class Lgipdb01ServiceRecords {

    private Lgipdb01ServiceRecords() {}

    /** COBOL 01 TSAREA (WORKING-STORAGE). */
    public record Tsarea(String tsareapostcode, BigDecimal tsareacustnum, BigDecimal tsareapolnum) {}

    /** COBOL 01 WS-HEADER (WORKING-STORAGE). */
    public record WsHeader(String wsEyecatcher, String wsTransid, String wsTermid, BigDecimal wsTasknum, String wsFiller, long wsCalen) {}

    /** COBOL 01 ERROR-MSG (WORKING-STORAGE). */
    public record ErrorMsg(String emDate, String emTime, String emCusnum, String emPolnum, String emSqlreq, String emSqlrc) {}

    /** COBOL 01 CA-ERROR-MSG (WORKING-STORAGE). */
    public record CaErrorMsg(String caData) {}

    /** COBOL 01 WS-COMMAREA-LENGTHS (WORKING-STORAGE). */
    public record WsCommareaLengths(long wsCaHeadertrailerLen, BigDecimal wsRequiredCaLen) {}

    /** COBOL 01 SQLCA (WORKING-STORAGE). */
    public record Sqlca(String sqlcaid, long sqlcabc, long sqlcode, long sqlerrml, String sqlerrmc, String sqlerrp, String sqlwarn0, String sqlwarn1, String sqlwarn2, String sqlwarn3, String sqlwarn4, String sqlwarn5, String sqlwarn6, String sqlwarn7, String sqlwarn8, String sqlwarn9, String sqlwarna, String sqlstate) {}

    /** COBOL 01 DB2-IN-INTEGERS (WORKING-STORAGE). */
    public record Db2InIntegers(long db2CustomernumInt, long db2PolicynumInt, long db2ClaimnumInt) {}

    /** COBOL 01 DB2-OUT-INTEGERS (WORKING-STORAGE). */
    public record Db2OutIntegers(long db2BrokeridInt, long db2PaymentInt, long db2ETermSint, long db2ESumassuredInt, long db2EPaddingLen, long db2HBedroomsSint, long db2HValueInt, long db2MValueInt, long db2MCcSint, long db2MPremiumInt, long db2MAccidentsInt, long db2BFireperilInt, long db2BFirepremiumInt, long db2BCrimeperilInt, long db2BCrimepremiumInt, long db2BFloodperilInt, long db2BFloodpremiumInt, long db2BWeatherperilInt, long db2BWeatherpremiumInt, long db2BStatusInt, long db2CPaidInt, long db2CValueInt) {}

    /** COBOL 01 WS-POLICY-LENGTHS (WORKING-STORAGE). */
    public record WsPolicyLengths(long wsCustomerLen, long wsPolicyLen, long wsEndowLen, long wsHouseLen, long wsMotorLen, long wsCommLen, long wsClaimLen, long wsFullEndowLen, long wsFullHouseLen, long wsFullMotorLen, long wsFullCommLen, long wsFullClaimLen, long wsSumryEndowLen) {}

    /** COBOL 01 DB2-CUSTOMER (WORKING-STORAGE). */
    public record Db2Customer(String db2Firstname, String db2Lastname, String db2Dateofbirth, String db2Housename, String db2Housenumber, String db2Postcode, String db2PhoneMobile, String db2PhoneHome, String db2EmailAddress) {}

    /** COBOL 01 DB2-POLICY (WORKING-STORAGE). */
    public record Db2Policy(String db2Policytype, BigDecimal db2Policynumber, String db2Issuedate, String db2Expirydate, String db2Lastchanged, BigDecimal db2Brokerid, String db2Brokersref, BigDecimal db2Payment) {}

    /** COBOL 01 DB2-ENDOWMENT (WORKING-STORAGE). */
    public record Db2Endowment(String db2EWithprofits, String db2EEquities, String db2EManagedfund, String db2EFundname, BigDecimal db2ETerm, BigDecimal db2ESumassured, String db2ELifeassured, String db2EPaddingdata) {}

    /** COBOL 01 DB2-HOUSE (WORKING-STORAGE). */
    public record Db2House(String db2HPropertytype, BigDecimal db2HBedrooms, BigDecimal db2HValue, String db2HHousename, String db2HHousenumber, String db2HPostcode) {}

    /** COBOL 01 DB2-MOTOR (WORKING-STORAGE). */
    public record Db2Motor(String db2MMake, String db2MModel, BigDecimal db2MValue, String db2MRegnumber, String db2MColour, BigDecimal db2MCc, String db2MManufactured, BigDecimal db2MPremium, BigDecimal db2MAccidents) {}

    /** COBOL 01 DB2-COMMERCIAL (WORKING-STORAGE). */
    public record Db2Commercial(String db2BAddress, String db2BPostcode, String db2BLatitude, String db2BLongitude, String db2BCustomer, String db2BProptype, BigDecimal db2BFireperil, BigDecimal db2BFirepremium, BigDecimal db2BCrimeperil, BigDecimal db2BCrimepremium, BigDecimal db2BFloodperil, BigDecimal db2BFloodpremium, BigDecimal db2BWeatherperil, BigDecimal db2BWeatherpremium, BigDecimal db2BStatus, String db2BRejectreason) {}

    /** COBOL 01 DB2-CLAIM (WORKING-STORAGE). */
    public record Db2Claim(BigDecimal db2CNum, String db2CDate, BigDecimal db2CPaid, BigDecimal db2CValue, String db2CCause, String db2CObservations) {}

}
