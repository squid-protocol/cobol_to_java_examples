package com.gitgalaxy.modernized.service;

/** Java 17 record DTOs for COBOL 01-level storage groups in {@link Lgdpvs01Service}. */
public final class Lgdpvs01ServiceRecords {

    private Lgdpvs01ServiceRecords() {}

    /** COBOL 01 WF-POLICY-INFO (WORKING-STORAGE). */
    public record WfPolicyInfo(String wfRequestId, String wfCustomerNum, String wfPolicyNum) {}

    /** COBOL 01 ERROR-MSG (WORKING-STORAGE). */
    public record ErrorMsg(String emDate, String emTime, String emPolnum, String emCusnum, String emResprc, String emResp2rc) {}

    /** COBOL 01 CA-ERROR-MSG (WORKING-STORAGE). */
    public record CaErrorMsg(String caData) {}

}
