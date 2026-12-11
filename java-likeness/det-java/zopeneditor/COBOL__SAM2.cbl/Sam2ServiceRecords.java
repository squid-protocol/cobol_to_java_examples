package com.gitgalaxy.modernized.service;

import java.math.BigDecimal;

/** Java 17 record DTOs for COBOL 01-level storage groups in {@link Sam2Service}. */
public final class Sam2ServiceRecords {

    private Sam2ServiceRecords() {}

    /** COBOL 01 WS-FIELDS (WORKING-STORAGE). */
    public record WsFields(BigDecimal wsUpdateNum, String wsUpdateNumNeg, BigDecimal tranCount, long loopCount, BigDecimal workSum, BigDecimal monthAverage, BigDecimal monthSub) {}

}
