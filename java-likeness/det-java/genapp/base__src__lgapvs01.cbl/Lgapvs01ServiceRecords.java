package com.gitgalaxy.modernized.service;

import java.math.BigDecimal;

/** Java 17 record DTOs for COBOL 01-level storage groups in {@link Lgapvs01Service}. */
public final class Lgapvs01ServiceRecords {

    private Lgapvs01ServiceRecords() {}

    /** COBOL 01 WF-POLICY-INFO (WORKING-STORAGE). */
    public record WfPolicyInfo(String wfRequestId, String wfCustomerNum, String wfPolicyNum, String wfPolicyData, String wfBPostcode, BigDecimal wfBStatus, String wfBCustomer, String wfEWithProfits, String wfEEquities, String wfEManagedFund, String wfEFundName, String wfELifeAssured, String wfHPropertyType, BigDecimal wfHBedrooms, BigDecimal wfHValue, String wfHPostcode, String wfHHouseName, String wfMMake, String wfMModel, BigDecimal wfMValue, String wfMRegnumber) {}

    /** COBOL 01 ERROR-MSG (WORKING-STORAGE). */
    public record ErrorMsg(String emDate, String emTime, String emPolnum, String emCusnum, String emResprc, String emResp2rc) {}

    /** COBOL 01 CA-ERROR-MSG (WORKING-STORAGE). */
    public record CaErrorMsg(String caData) {}

}
