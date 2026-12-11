package com.gitgalaxy.modernized.service;

import java.math.BigDecimal;

/** Java 17 record DTOs for COBOL 01-level storage groups in {@link Zecs001Service}. */
public final class Zecs001ServiceRecords {

    private Zecs001ServiceRecords() {}

    /** COBOL 01 ZECS-COUNTER (WORKING-STORAGE). */
    public record ZecsCounter(String ncTranid) {}

    /** COBOL 01 ZECS003-COMM-AREA (WORKING-STORAGE). */
    public record Zecs003CommArea(String caType, String caUriField01) {}

    /** COBOL 01 ZECS002-COMM-AREA (WORKING-STORAGE). */
    public record Zecs002CommArea(String caReturnCode, String caUserid, String caPassword, String caEncode, String caDecode) {}

    /** COBOL 01 THE-URI (WORKING-STORAGE). */
    public record TheUri(String uriTranid) {}

    /** COBOL 01 TD-RECORD (WORKING-STORAGE). */
    public record TdRecord(String tdDate, String tdTime, String tdTranid, String tdMessage) {}

    /** COBOL 01 50702-MESSAGE (WORKING-STORAGE). */
    public record R50702Message(String f50702Key) {}

    /** COBOL 01 FILE-ERROR (WORKING-STORAGE). */
    public record FileError(String feDs, String feFn, BigDecimal feResp, BigDecimal feResp2, String feParagraph, String feNospace, String feRcode) {}

    /** COBOL 01 KEY-ERROR (WORKING-STORAGE). */
    public record KeyError(String keDs, String keFn, BigDecimal keResp, BigDecimal keResp2, String keParagraph, String keNospace) {}

    /** COBOL 01 WEB-ERROR (WORKING-STORAGE). */
    public record WebError(BigDecimal webResp, BigDecimal webResp2) {}

    /** COBOL 01 ZECS-SD (WORKING-STORAGE). */
    public record ZecsSd(String sdTranid, String sdType) {}

    /** COBOL 01 SD-DSECT (WORKING-STORAGE). */
    public record SdDsect(String sdUserId, String sdComma, String sdAccess, String sdCrlf) {}

    /** COBOL 01 LAT-PROGRAM (WORKING-STORAGE). */
    public record LatProgram(String latTranid, String latId) {}

    /** COBOL 01 ETTL-PROGRAM (WORKING-STORAGE). */
    public record EttlProgram(String ettlTranid, String ettlId) {}

    /** COBOL 01 ZECS-DC (WORKING-STORAGE). */
    public record ZecsDc(String dcTranid) {}

    /** COBOL 01 DC-CONTROL (WORKING-STORAGE). */
    public record DcControl(String dcType, String dcCrlf, String theOtherDc) {}

    /** COBOL 01 ZK-FCT (WORKING-STORAGE). */
    public record ZkFct(String zkTranid) {}

    /** COBOL 01 ZF-FCT (WORKING-STORAGE). */
    public record ZfFct(String zfTranid) {}

    /** COBOL 01 ZK-RECORD (WORKING-STORAGE). */
    public record ZkRecord(String zkKey, String zkZfIdn, String zkZfNc, String zkSegments) {}

    /** COBOL 01 ZF-RECORD (WORKING-STORAGE). */
    public record ZfRecord(String zfKeyIdn, String zfKeyNc, long zfSegment, long zfSuffix, long zfZeroes, BigDecimal zfAbs, BigDecimal zfTtl, long zfSegments, String zfExtra, String zfZkKey, String zfMedia, String zfData) {}

    /** COBOL 01 DELETE-RECORD (WORKING-STORAGE). */
    public record DeleteRecord(String deleteKey, long deleteSegment, long deleteSuffix, long deleteZeroes) {}

}
