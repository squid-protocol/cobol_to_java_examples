package com.gitgalaxy.modernized.service;

import java.math.BigDecimal;

/** Java 17 record DTOs for COBOL 01-level storage groups in {@link Zecs000Service}. */
public final class Zecs000ServiceRecords {

    private Zecs000ServiceRecords() {}

    /** COBOL 01 ZX-RECORD (WORKING-STORAGE). */
    public record ZxRecord(String zxKey, BigDecimal zxAbstime, BigDecimal zxInterval, BigDecimal zxRestart, String zxDate, String zxTime, String zxApplid, BigDecimal zxTaskid) {}

    /** COBOL 01 ZC-PARM (WORKING-STORAGE). */
    public record ZcParm(String zcTranid, String zcKey) {}

    /** COBOL 01 ZECS-DC (WORKING-STORAGE). */
    public record ZecsDc(String dcTranid) {}

    /** COBOL 01 ZC-EXPIRE-ENQ (WORKING-STORAGE). */
    public record ZcExpireEnq(String zcEnqTranid) {}

    /** COBOL 01 ZK-FCT (WORKING-STORAGE). */
    public record ZkFct(String zkTranid) {}

    /** COBOL 01 ZF-FCT (WORKING-STORAGE). */
    public record ZfFct(String zfTranid) {}

    /** COBOL 01 ZK-RECORD (WORKING-STORAGE). */
    public record ZkRecord(String zkKey, String zkZfIdn, String zkZfNc, String zkSegments) {}

    /** COBOL 01 TD-RECORD (WORKING-STORAGE). */
    public record TdRecord(String tdDate, String tdTime, String tdTranid, String tdMessage) {}

    /** COBOL 01 FILE-ERROR (WORKING-STORAGE). */
    public record FileError(String feDs, String feFn, BigDecimal feResp, BigDecimal feResp2, String feParagraph) {}

    /** COBOL 01 KEY-ERROR (WORKING-STORAGE). */
    public record KeyError(String keDs, String keFn, BigDecimal keResp, BigDecimal keResp2, String keParagraph) {}

    /** COBOL 01 DC-CONTROL (WORKING-STORAGE). */
    public record DcControl(String dcType, String dcCrlf, String theOtherDc) {}

    /** COBOL 01 ZF-RECORD (WORKING-STORAGE). */
    public record ZfRecord(String zfKeyIdn, String zfKeyNc, long zfSegment, long zfSuffix, long zfZeroes, BigDecimal zfAbs, BigDecimal zfTtl, long zfSegments, String zfExtra, String zfZkKey, String zfMedia, String zfData) {}

}
