package com.gitgalaxy.modernized.service;

/** Java 17 record DTOs for COBOL 01-level storage groups in {@link ZecspltService}. */
public final class ZecspltServiceRecords {

    private ZecspltServiceRecords() {}

    /** COBOL 01 URI-MAP (WORKING-STORAGE). */
    public record UriMap(String uriPrefix, String uriSuffix) {}

    /** COBOL 01 ZX-TRANID (WORKING-STORAGE). */
    public record ZxTranid(String zxSuffix) {}

    /** COBOL 01 TD-RECORD (WORKING-STORAGE). */
    public record TdRecord(String tdSuffix, String tdTran, String tdPath) {}

}
