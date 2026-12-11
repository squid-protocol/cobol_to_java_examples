package com.gitgalaxy.modernized.service;

import java.math.BigDecimal;

/** Java 17 record DTOs for COBOL 01-level storage groups in {@link Ecs001Service}. */
public final class Ecs001ServiceRecords {

    private Ecs001ServiceRecords() {}

    /** COBOL 01 INPUT-PARMS (WORKING-STORAGE). */
    public record InputParms(String inputParm1, String inputParm2) {}

    /** COBOL 01 CICS-MSG (WORKING-STORAGE). */
    public record CicsMsg(String cicsMsgText, BigDecimal cicsMsgResp, BigDecimal cicsMsgResp2) {}

    /** COBOL 01 CICS-MSG2 (WORKING-STORAGE). */
    public record CicsMsg2(String cicsMsgHttp, BigDecimal cicsMsgCode, String cicsMsgStatus) {}

}
