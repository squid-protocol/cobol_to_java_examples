// gitgalaxy-det-port: COBOL ZECS002 (ZECS002.asm), translated by rule, statement for statement
package com.gitgalaxy.modernized.service;

import com.gitgalaxy.modernized.cobolrt.standalone.CobolAbend;
import com.gitgalaxy.modernized.cobolrt.standalone.Sysout;
import com.gitgalaxy.modernized.cobolrt.Cobol;
import com.gitgalaxy.modernized.cobolrt.Field;
import com.gitgalaxy.modernized.cobolrt.Figurative;
import com.gitgalaxy.modernized.cobolrt.CobolProfile;
import com.gitgalaxy.modernized.cobolrt.Funcs;
import com.gitgalaxy.modernized.cobolrt.DetProgram;
import com.gitgalaxy.modernized.cobolrt.Hole;
import com.gitgalaxy.modernized.cobolrt.Storage;
import com.gitgalaxy.modernized.entity.vsam.CobolRecords;
import com.gitgalaxy.modernized.cics.CicsTask;
import com.gitgalaxy.modernized.cobolrt.cics.DetCics;
import com.gitgalaxy.modernized.dto.contract.*;
import com.gitgalaxy.modernized.entity.vsam.*;
import com.gitgalaxy.modernized.repository.vsam.*;
import java.math.BigDecimal;
import java.nio.charset.Charset;
import java.util.Base64;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * ZECS002: a deterministic port (gitgalaxy/tools/cobol_to_java/det). Storage is the program's own bytes;
 * each statement is the runtime's (cobolrt) rule for it; untranslated statements throw Hole.
 * Statements: 511, translated 511, holes 0.
 */
@Service
public class Zecs002Service extends DetProgram implements Zecs002ServicePort {

    private static final Charset CS = Cobol.recordCharset(CobolRecords.charset());
    public static final String COBOLRT_VERSION = "0.1.0";
    public static final CobolProfile PROFILE = new CobolProfile(CobolProfile.TruncMode.STD, CobolProfile.NumprocMode.NOPFD, CobolProfile.ArithMode.COMPAT, true, false, false, "IBM037", CobolProfile.ZonedataMode.PFD);
    private static final BigDecimal D4294967296 = new BigDecimal("4294967296");
    private static final BigDecimal D65536 = new BigDecimal("65536");
    private static final BigDecimal D0 = new BigDecimal("0");
    private static final BigDecimal D65 = new BigDecimal("65");
    private static final BigDecimal D1 = new BigDecimal("1");
    private static final BigDecimal D7 = new BigDecimal("7");
    private static final BigDecimal D2147483648 = new BigDecimal("2147483648");
    private static final BigDecimal D256 = new BigDecimal("256");
    private static final BigDecimal D255 = new BigDecimal("255");
    private static final BigDecimal D64 = new BigDecimal("64");
    private static final BigDecimal D67108864 = new BigDecimal("67108864");
    private static final BigDecimal D63 = new BigDecimal("63");
    private static final BigDecimal D5 = new BigDecimal("5");
    private static final BigDecimal D2 = new BigDecimal("2");
    private static final BigDecimal D3 = new BigDecimal("3");
    private static final BigDecimal D1048576 = new BigDecimal("1048576");
    private static final BigDecimal D6 = new BigDecimal("6");
    private final Cobol.Dc DC_1 = new Cobol.Dc("1");
    private final Cobol.Dc DC_2147483648 = new Cobol.Dc("2147483648");
    private final Cobol.Dc DC_67108864 = new Cobol.Dc("67108864");
    private final Cobol.Dc DC_64 = new Cobol.Dc("64");
    private final Cobol.Dc DC_3 = new Cobol.Dc("3");
    private final Cobol.Dc DC_4096 = new Cobol.Dc("4096");
    private final Cobol.Dc DC_32768 = new Cobol.Dc("32768");

    private static final byte[] IMAGE_s_HL_REGISTERS = Base64.getDecoder().decode(String.join("",
            "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA=="));
    private static final byte[] IMAGE_s_HL_WORK = Base64.getDecoder().decode(String.join("",
            "AAAAAAAAAAAgICAgICAgICAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA=="));
    private static final byte[] IMAGE_s_HL_W2 = Base64.getDecoder().decode(String.join("",
            "AAA="));
    private static final byte[] IMAGE_s_ABSTIME = Base64.getDecoder().decode(String.join("",
            "AAAAAAAAAAw="));
    private static final byte[] IMAGE_s_USERID = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICA="));
    private static final byte[] IMAGE_s_PASSWORD_HL = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICA="));
    private static final byte[] IMAGE_s_TD_DATA = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_MSG_TEXT = Base64.getDecoder().decode(String.join("",
            "WVlZWS9NTS9ERCBISDpNTTpTUyB0dHR0IFpFQ1MwMDIgc2VjdXJpdHkgZmFpbHVyZSAtIHV1dXV1dXV1IHBwcHBwcHBw"));
    private static final byte[] IMAGE_s_WTO_RC = Base64.getDecoder().decode(String.join("",
            "ARE="));
    private static final byte[] IMAGE_s_B64XLT = Base64.getDecoder().decode(String.join("",
            "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAPgAAAAAAAAAAAAAAAAAAAAAAAD8AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAGhscHR4fICEiAAAAAAAAACMkJSYnKCkqKwAAAAAAAAAALC0uLzAxMjMAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAABAgMEBQYHCAAAAAAAAAAJCgsMDQ4PEBEAAAAAAAAAABITFBUWFxgZAAAAAAAANDU2Nzg5Ojs8PQAAAAAAAA=="));
    private static final byte[] IMAGE_s_A_TO_E = Base64.getDecoder().decode(String.join("",
            "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAABAWn97W2xQfU1dXE5rYEth8PHy8/T19vf4+XpeTH5ub3zBwsPExcbHyMnR0tPU1dbX2Nni4+Tl5ufo6brgu19teYGCg4SFhoeIiZGSk5SVlpeYmaKjpKWmp6ipwGrQoQcAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA=="));
    private static final byte[] IMAGE_s_DFHCOMMAREA = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_DFHEIBLK = Base64.getDecoder().decode(String.join("",
            "AAAADAAAAAwgICAgAAAADCAgICAAAAAAAAAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgIAAAAAAAAAAAIA=="));
    private static final byte[] IMAGE_s_GG_RETURN_CODE = Base64.getDecoder().decode(String.join("",
            "AAA="));
    private final Storage s_HL_REGISTERS = new Storage(IMAGE_s_HL_REGISTERS.length);
    private final Storage s_HL_WORK = new Storage(IMAGE_s_HL_WORK.length);
    private final Storage s_HL_W2 = new Storage(IMAGE_s_HL_W2.length);
    private final Storage s_ABSTIME = new Storage(IMAGE_s_ABSTIME.length);
    private final Storage s_USERID = new Storage(IMAGE_s_USERID.length);
    private final Storage s_PASSWORD_HL = new Storage(IMAGE_s_PASSWORD_HL.length);
    private final Storage s_TD_DATA = new Storage(IMAGE_s_TD_DATA.length);
    private final Storage s_MSG_TEXT = new Storage(IMAGE_s_MSG_TEXT.length);
    private final Storage s_WTO_RC = new Storage(IMAGE_s_WTO_RC.length);
    private final Storage s_B64XLT = new Storage(IMAGE_s_B64XLT.length);
    private final Storage s_A_TO_E = new Storage(IMAGE_s_A_TO_E.length);
    private final Storage s_DFHCOMMAREA = new Storage(IMAGE_s_DFHCOMMAREA.length);
    private final Storage s_DFHEIBLK = new Storage(IMAGE_s_DFHEIBLK.length);
    private final Storage s_GG_RETURN_CODE = new Storage(IMAGE_s_GG_RETURN_CODE.length);

    private final Field f11_HL_OF = Field.binary(s_HL_WORK, 4, 9, 0, true, true);
    private final Field f12_HL_B = Field.alphanumeric(s_HL_WORK, 8, 1, false);
    private final Field f13_HL_BUF = Field.alphanumeric(s_HL_WORK, 9, 4, false);
    private final Field f14_HL_OUT = Field.alphanumeric(s_HL_WORK, 13, 4, false);
    private final Field f17_HL_X = Field.binary(s_HL_WORK, 33, 18, 0, true, true);
    private final Field f18_HL_Y = Field.binary(s_HL_WORK, 41, 18, 0, true, true);
    private final Field f21_HL_LO = Field.alphanumeric(s_HL_W2, 1, 1, false);
    private final Field f22_HL_N = Field.binary(s_HL_W2, 0, 4, 0, false, false);
    private final Field f23_ABSTIME = Field.packed(s_ABSTIME, 0, 15, 0, true);
    private final Field f26_USERID = Field.alphanumeric(s_USERID, 0, 8, false);
    private final Field f27_PASSWORD_HL = Field.alphanumeric(s_PASSWORD_HL, 0, 8, false);
    private final Field f31_TD_DATA = Field.group(s_TD_DATA, 0, 68);
    private final Field f32_TD_DATE = Field.alphanumeric(s_TD_DATA, 0, 10, false);
    private final Field f34_TD_TIME = Field.alphanumeric(s_TD_DATA, 11, 8, false);
    private final Field f45_MSG_TEXT = Field.group(s_MSG_TEXT, 0, 69);
    private final Field f50_WTO_RC = Field.alphanumeric(s_WTO_RC, 0, 2, false);
    private final Field f51_B64XLT = Field.group(s_B64XLT, 0, 256);
    private final Field f68_A_TO_E = Field.group(s_A_TO_E, 0, 256);
    private final Field f85_DFHCOMMAREA = Field.group(s_DFHCOMMAREA, 0, 66);
    private final Field f86_CA_RC = Field.alphanumeric(s_DFHCOMMAREA, 0, 2, false);
    private final Field f88_CA_USER = Field.alphanumeric(s_DFHCOMMAREA, 4, 8, false);
    private final Field f89_CA_PASS = Field.alphanumeric(s_DFHCOMMAREA, 12, 8, false);
    private final Field f92_CA_DEC = Field.alphanumeric(s_DFHCOMMAREA, 48, 18, false);
    private final Field f94_EIBTIME = Field.packed(s_DFHEIBLK, 0, 7, 0, true);
    private final Field f95_EIBDATE = Field.packed(s_DFHEIBLK, 4, 7, 0, true);
    private final Field f96_EIBTRNID = Field.alphanumeric(s_DFHEIBLK, 8, 4, false);
    private final Field f97_EIBTASKN = Field.packed(s_DFHEIBLK, 12, 7, 0, true);
    private final Field f98_EIBTRMID = Field.alphanumeric(s_DFHEIBLK, 16, 4, false);
    private final Field f101_EIBCALEN = Field.binary(s_DFHEIBLK, 24, 4, 0, true, false);
    private final Field f122_EIBRESP = Field.binary(s_DFHEIBLK, 76, 8, 0, true, false);
    private final Field f123_EIBRESP2 = Field.binary(s_DFHEIBLK, 80, 8, 0, true, false);
    private final Field f125_GG_RETURN_CODE = Field.binary(s_GG_RETURN_CODE, 0, 4, 0, true, false);
    private long f2_HL_R1;  // HL-R1 PIC S9(9) COMP-5
    private long f3_HL_R2;  // HL-R2 PIC S9(9) COMP-5
    private long f4_HL_R3;  // HL-R3 PIC S9(9) COMP-5
    private long f5_HL_R4;  // HL-R4 PIC S9(9) COMP-5
    private long f6_HL_R5;  // HL-R5 PIC S9(9) COMP-5
    private long f7_HL_R6;  // HL-R6 PIC S9(9) COMP-5
    private long f8_HL_R14;  // HL-R14 PIC S9(9) COMP-5
    private long f10_HL_RG;  // HL-RG PIC S9(9) COMP-5
    private long f15_HL_T;  // HL-T PIC S9(18) COMP-5
    private long f16_HL_U;  // HL-U PIC S9(18) COMP-5
    private String f24_APPLID;  // APPLID PIC X(8)
    private String f25_SYSID;  // SYSID PIC X(4)
    private long f28_BAS_REG;  // BAS-REG PIC S9(9) COMP-5
    private long f29_WTO_LEN;  // WTO-LEN PIC S9(9) COMP-5
    private long f30_TD_LEN;  // TD-LEN PIC S9(4) COMP-5
    private String f36_TD_TRAN;  // TD-TRAN PIC X(4)
    private String f39_TD_UID;  // TD-UID PIC X(8)
    private String f41_TD_PW;  // TD-PW PIC X(8)
    private String f42_AB_001;  // AB-001 PIC X(4)
    private String f43_EIGHT_40;  // EIGHT-40 PIC X(8)
    private String f44_ASCII_20;  // ASCII-20 PIC X(18)
    private long f49_WTO_RC_L;  // WTO-RC-L PIC S9(9) COMP-5
    /** TD-DATA's bytes, its typed fields written into them first. */
    private Field pack_f31_TD_DATA() {
        Cobol.putText(Field.alphanumeric(s_TD_DATA, 20, 4, false), f36_TD_TRAN, CS);
        Cobol.putText(Field.alphanumeric(s_TD_DATA, 51, 8, false), f39_TD_UID, CS);
        Cobol.putText(Field.alphanumeric(s_TD_DATA, 60, 8, false), f41_TD_PW, CS);
        return f31_TD_DATA;
    }

    /** TD-DATA's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_f31_TD_DATA() {
        f36_TD_TRAN = Cobol.text(Field.alphanumeric(s_TD_DATA, 20, 4, false), CS);
        f39_TD_UID = Cobol.text(Field.alphanumeric(s_TD_DATA, 51, 8, false), CS);
        f41_TD_PW = Cobol.text(Field.alphanumeric(s_TD_DATA, 60, 8, false), CS);
    }


    private CicsTask task;
    private final java.util.Map<String, Integer> handlers = new java.util.HashMap<>();
    private final java.util.Map<String, DetCics.Store<?>> stores = new java.util.HashMap<>();
    private final java.util.Map<String, byte[]> heldKey = new java.util.HashMap<>();
    /** Writes the COMMAREA's bytes back into the object the task carries (a LINKed program's is its caller's). */
    private Runnable caBack = () -> { };

    /** The program ends because of an abend: a LINKed program's COMMAREA writes stay its caller's. */
    private Goback abended() { return DetCics.abended(task, caBack, Goback::new); }

    private <E> DetCics.Store<E> store(String name) { return DetCics.noStore(task, name, CS); }

    private static final java.util.Map<String, Integer> PARAGRAPHS = java.util.Map.ofEntries(
            java.util.Map.entry("SY-9100", 24),
            java.util.Map.entry("SY-9000", 23),
            java.util.Map.entry("RC-0012", 22),
            java.util.Map.entry("HL-RET-2", 21),
            java.util.Map.entry("RC-0008", 20),
            java.util.Map.entry("SY-1200", 19),
            java.util.Map.entry("SY-1100", 18),
            java.util.Map.entry("SY-1050", 17),
            java.util.Map.entry("SY-1040", 16),
            java.util.Map.entry("SY-1030", 15),
            java.util.Map.entry("SY-1020", 14),
            java.util.Map.entry("SY-1010", 13),
            java.util.Map.entry("SY-1000", 12),
            java.util.Map.entry("SY-0900", 11),
            java.util.Map.entry("SY-0300", 10),
            java.util.Map.entry("SY-0210", 9),
            java.util.Map.entry("SY-0200", 8),
            java.util.Map.entry("SY-0110", 7),
            java.util.Map.entry("SY-0100", 6),
            java.util.Map.entry("HL-RET-1", 5),
            java.util.Map.entry("SY-0030", 4),
            java.util.Map.entry("SY-0020", 3),
            java.util.Map.entry("SY-0010", 2),
            java.util.Map.entry("SYSDATE", 1),
            java.util.Map.entry("(MAIN)", 0)
    );

    private static int paragraph(String name) { return DetCics.paragraph(PARAGRAPHS, name); }

    /** A condition the command did not return in RESP: its HANDLE CONDITION label, or -1 (go on) when IGNOREd
     *  (#4414); else CICS's default action -- -1 for one whose default is to ignore it (#4413: EOC); else the
     *  ERROR label (#4502: IBM, HANDLE CONDITION: "if the default action for such a condition terminates the
     *  task abnormally, and the condition ERROR has been specified, the action for ERROR is taken"); else an
     *  abend, to this program's HANDLE ABEND exit or ending the task. */
    private int condition(String cond) { return DetCics.resolveCondition(handlers, task, cond, PARAGRAPHS, this::abended); }



    public Zecs002Service() {
    }

    /** WORKING-STORAGE (and every storage) as its VALUE clauses set it: each entry point starts from here. */
    private void initialState() {
        System.arraycopy(IMAGE_s_HL_REGISTERS, 0, s_HL_REGISTERS.bytes, 0, IMAGE_s_HL_REGISTERS.length);
        System.arraycopy(IMAGE_s_HL_WORK, 0, s_HL_WORK.bytes, 0, IMAGE_s_HL_WORK.length);
        System.arraycopy(IMAGE_s_HL_W2, 0, s_HL_W2.bytes, 0, IMAGE_s_HL_W2.length);
        System.arraycopy(IMAGE_s_ABSTIME, 0, s_ABSTIME.bytes, 0, IMAGE_s_ABSTIME.length);
        System.arraycopy(IMAGE_s_USERID, 0, s_USERID.bytes, 0, IMAGE_s_USERID.length);
        System.arraycopy(IMAGE_s_PASSWORD_HL, 0, s_PASSWORD_HL.bytes, 0, IMAGE_s_PASSWORD_HL.length);
        System.arraycopy(IMAGE_s_TD_DATA, 0, s_TD_DATA.bytes, 0, IMAGE_s_TD_DATA.length);
        System.arraycopy(IMAGE_s_MSG_TEXT, 0, s_MSG_TEXT.bytes, 0, IMAGE_s_MSG_TEXT.length);
        System.arraycopy(IMAGE_s_WTO_RC, 0, s_WTO_RC.bytes, 0, IMAGE_s_WTO_RC.length);
        System.arraycopy(IMAGE_s_B64XLT, 0, s_B64XLT.bytes, 0, IMAGE_s_B64XLT.length);
        System.arraycopy(IMAGE_s_A_TO_E, 0, s_A_TO_E.bytes, 0, IMAGE_s_A_TO_E.length);
        System.arraycopy(IMAGE_s_DFHCOMMAREA, 0, s_DFHCOMMAREA.bytes, 0, IMAGE_s_DFHCOMMAREA.length);
        System.arraycopy(IMAGE_s_DFHEIBLK, 0, s_DFHEIBLK.bytes, 0, IMAGE_s_DFHEIBLK.length);
        System.arraycopy(IMAGE_s_GG_RETURN_CODE, 0, s_GG_RETURN_CODE.bytes, 0, IMAGE_s_GG_RETURN_CODE.length);
        f2_HL_R1 = 0L;
        f3_HL_R2 = 0L;
        f4_HL_R3 = 0L;
        f5_HL_R4 = 0L;
        f6_HL_R5 = 0L;
        f7_HL_R6 = 0L;
        f8_HL_R14 = 0L;
        f10_HL_RG = 0L;
        f15_HL_T = 0L;
        f16_HL_U = 0L;
        f24_APPLID = "        ";
        f25_SYSID = "    ";
        f28_BAS_REG = 0L;
        f29_WTO_LEN = 0L;
        f30_TD_LEN = 0L;
        f36_TD_TRAN = "    ";
        f39_TD_UID = "        ";
        f41_TD_PW = "        ";
        f42_AB_001 = "Z001";
        f43_EIGHT_40 = "@@@@@@@@";
        f44_ASCII_20 = "                  ";
        f49_WTO_RC_L = 2L;
        DC_1.reset();
        DC_2147483648.reset();
        DC_67108864.reset();
        DC_64.reset();
        DC_3.reset();
        DC_4096.reset();
        DC_32768.reset();
    }

    /** The program run on its own (no JCL step, no CICS task, no caller): the PROCEDURE DIVISION from its
     *  initial storage; RETURN-CODE. */
    public int runProgram() {
        initialState();
        resetPerform();
        try {
            perform(0, 24);
        } catch (Goback g) {
            // the program ended
        }
        return Cobol.num(f125_GG_RETURN_CODE, CS).intValue();
    }

    /** One task of the program: the EIB and COMMAREA from the task, then the PROCEDURE DIVISION. */
    public void runTask(CicsTask task) {
        boolean truncBefore = Cobol.swapTruncBinary(true);  // TRUNC(STD)
        boolean comp5Before = Cobol.swapZosComp5(true);  // COMP-5 as z/OS holds it (big-endian)
        boolean pfdBefore = Cobol.swapNumprocPfd(false);  // NUMPROC(NOPFD)
        try {
            this.task = task;
            caBack = () -> { };
            handlers.clear();
            heldKey.clear();
            initialState();
            Cobol.move(task.transid(), f96_EIBTRNID, CS);
            Cobol.move(task.termid() == null ? "" : task.termid(), f98_EIBTRMID, CS);
            Cobol.store(f97_EIBTASKN, BigDecimal.valueOf(task.taskNumber()), false, CS);
            java.time.LocalDateTime now = task.now();
            Cobol.store(f95_EIBDATE, BigDecimal.valueOf((now.getYear() - 1900) * 1000L + now.getDayOfYear()), false, CS);
            Cobol.store(f94_EIBTIME, BigDecimal.valueOf(now.getHour() * 10000L + now.getMinute() * 100L + now.getSecond()), false, CS);
            switch (task.aid() == null ? "" : task.aid()) {
                default -> { }
            }
            Object ca = task.hasCommarea() ? task.commarea(Object.class) : null;
            int calen = 0;
            s_DFHCOMMAREA.beyond = null;
            if (ca instanceof byte[] cb0) {
                byte[] cb = DetCics.commareaIn(cb0, CS);
                DetCics.loadCommarea(s_DFHCOMMAREA, cb);
                calen = DetCics.eibCalen(task, cb.length);
            }
            if (calen == 0 && ca != null && !(ca instanceof byte[])) {
                byte[] cb = DetCics.layoutBytes(ca);
                DetCics.loadCommarea(s_DFHCOMMAREA, cb);
                calen = DetCics.eibCalen(task, cb.length);
            }
            byte[] raw = task.linkArea();
            if (raw != null) {
                DetCics.loadCommarea(s_DFHCOMMAREA, raw);
                int keep = s_DFHCOMMAREA.bytes.length;
                Runnable typed = caBack;
                caBack = () -> { System.arraycopy(s_DFHCOMMAREA.bytes, 0, raw, 0, Math.min(raw.length, keep)); if (s_DFHCOMMAREA.beyond != null) { System.arraycopy(s_DFHCOMMAREA.beyond, 0, raw, keep, raw.length - keep); } typed.run(); };
            }
            byte[] caWhole = null;
            if (task.exactCommarea() && calen < s_DFHCOMMAREA.bytes.length) {
                caWhole = s_DFHCOMMAREA.bytes;
                s_DFHCOMMAREA.bytes = java.util.Arrays.copyOf(caWhole, calen);
                Runnable typed = caBack;
                byte[] whole = caWhole;
                caBack = () -> { DetCics.restoreCommarea(s_DFHCOMMAREA, whole); typed.run(); };
            }
            Cobol.store(f101_EIBCALEN, BigDecimal.valueOf(calen), false, CS);
            try {
                try {
                    perform(0, 24);
                } catch (Goback g) {
                    // RETURN / XCTL / an abend ended the program
                }
            } catch (IndexOutOfBoundsException e) {
                if (caWhole == null) {
                    throw e;
                }
                throw new DetCics.PastFrom("COMMAREA past EIBCALEN (" + calen + " bytes): not modelled");
            } finally {
                if (caWhole != null) {
                    DetCics.restoreCommarea(s_DFHCOMMAREA, caWhole);
                }
            }
            if (!task.ended()) {
                caBack.run();
                task.returnTransid(null, null);  // a GOBACK is a RETURN
            }
        } finally {
            Cobol.swapZosComp5(comp5Before);
            Cobol.swapTruncBinary(truncBefore);
            Cobol.swapNumprocPfd(pfdBefore);
        }
    }

    public Object handleTransaction(String transid, Object request) {
        CicsTask.Region region = CicsTask.region();
        CicsTask task = region.transaction(transid, request);
        region.run(task, "ZECS002", this::runTask);
        return task.returned(Object.class);
    }


    @Override
    protected int paragraphCount() { return 25; }

    @Override
    protected int run(int i) {
        switch (i) {
            case 0: return p0();
            case 1: return p1();
            case 2: return p2();
            case 3: return p3();
            case 4: return p4();
            case 5: return p5();
            case 6: return p6();
            case 7: return p7();
            case 8: return p8();
            case 9: return p9();
            case 10: return p10();
            case 11: return p11();
            case 12: return p12();
            case 13: return p13();
            case 14: return p14();
            case 15: return p15();
            case 16: return p16();
            case 17: return p17();
            case 18: return p18();
            case 19: return p19();
            case 20: return p20();
            case 21: return p21();
            case 22: return p22();
            case 23: return p23();
            case 24: return p24();
            default: throw new IllegalStateException("paragraph " + i);
        }
    }

    /** (MAIN). */
    private int p0() {
        // GO TO SYSDATE
        if (true) return GOTO | 1;
        return 1;
    }

    /** SYSDATE. */
    private int p1() {

        return 2;
    }

    /** SY-0010. */
    private int p2() {
        // MOVE 66 TO HL-R1
        f2_HL_R1 = 66L;
        // IF HL-R1 = EIBCALEN
        if (BigDecimal.valueOf(f2_HL_R1).compareTo(Cobol.num(f101_EIBCALEN, CS)) == 0) {
            // GO TO SY-0020
            if (true) return GOTO | 3;
        }
        // EXEC CICS ABEND ABCODE(AB-001) NOHANDLE END-EXEC
        String exit1 = task.abend(f42_AB_001.strip());
        if (exit1 == null) throw abended();
        if (true) return GOTO | paragraph(exit1);
        return 3;
    }

    /** SY-0020. */
    private int p3() {
        // MOVE '00' TO CA-RC
        Cobol.move("00", f86_CA_RC, CS);
        // MOVE ASCII-20 TO CA-DEC
        Cobol.move(f44_ASCII_20, f92_CA_DEC, CS);
        // MOVE 6 TO HL-R2
        f3_HL_R2 = 6L;
        // MOVE 65556 TO HL-R3
        f4_HL_R3 = 65556L;
        // MOVE 65584 TO HL-R6
        f7_HL_R6 = 65584L;
        return 4;
    }

    /** SY-0030. */
    private int p4() {
        // MOVE 0 TO HL-R4
        f5_HL_R4 = 0L;
        // MOVE 0 TO HL-R5
        f6_HL_R5 = 0L;
        // MOVE 1 TO HL-R14
        f8_HL_R14 = 1L;
        // GO TO SY-1000
        if (true) return GOTO | 12;
        return 5;
    }

    /** HL-RET-1. */
    private int p5() {
        // COMPUTE HL-R2 = FUNCTION MOD(HL-R2 - 1 + 2147483648, 4294967296) - 2147483648
        BigDecimal v2 = Cobol.subtract(Funcs.mod(Cobol.add(Cobol.subtract(BigDecimal.valueOf(f3_HL_R2), DC_1), DC_2147483648), D4294967296), DC_2147483648);
        f3_HL_R2 = Cobol.binary(v2, 9, true, false, true, CS);
        // IF HL-R2 NOT = 0
        if (!(f3_HL_R2 == 0L)) {
            // GO TO SY-0030
            if (true) return GOTO | 4;
        }
        return 6;
    }

    /** SY-0100. */
    private int p6() {
        // MOVE EIGHT-40 TO USERID
        Cobol.move(f43_EIGHT_40, f26_USERID, CS);
        // MOVE EIGHT-40 TO PASSWORD-HL
        Cobol.move(f43_EIGHT_40, f27_PASSWORD_HL, CS);
        // MOVE 8 TO HL-R2
        f3_HL_R2 = 8L;
        // MOVE 65584 TO HL-R3
        f4_HL_R3 = 65584L;
        // MOVE 131072 TO HL-R6
        f7_HL_R6 = 131072L;
        return 7;
    }

    /** SY-0110. */
    private int p7() {
        // DIVIDE HL-R3 BY 65536 GIVING HL-RG REMAINDER HL-OF
        BigDecimal v3 = Cobol.divide(BigDecimal.valueOf(f4_HL_R3), D65536);
        if (!Cobol.isNan(v3)) f10_HL_RG = Cobol.binary(v3, 9, true, false, true, CS);
        Cobol.store(f11_HL_OF, Cobol.remainder(BigDecimal.valueOf(f4_HL_R3), v3, D65536, 0), false, CS);
        // EVALUATE HL-RG
        if ((f10_HL_RG == 1L)) {
            // IF HL-OF < 0 OR HL-OF > 65
            if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D65) > 0)) {
                // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
                String exit4 = task.abend("ASRA".strip());
                if (exit4 == null) throw abended();
                if (true) return GOTO | paragraph(exit4);
            } else {
                // MOVE DFHCOMMAREA(HL-OF + 1:1) TO HL-B
                Cobol.move(f85_DFHCOMMAREA.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), f12_HL_B, CS);
            }
        } else if ((f10_HL_RG == 2L)) {
            // IF HL-OF < 0 OR HL-OF > 7
            if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D7) > 0)) {
                // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
                String exit5 = task.abend("ASRA".strip());
                if (exit5 == null) throw abended();
                if (true) return GOTO | paragraph(exit5);
            } else {
                // MOVE USERID(HL-OF + 1:1) TO HL-B
                Cobol.move(f26_USERID.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), f12_HL_B, CS);
            }
        } else if ((f10_HL_RG == 3L)) {
            // IF HL-OF < 0 OR HL-OF > 7
            if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D7) > 0)) {
                // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
                String exit6 = task.abend("ASRA".strip());
                if (exit6 == null) throw abended();
                if (true) return GOTO | paragraph(exit6);
            } else {
                // MOVE PASSWORD-HL(HL-OF + 1:1) TO HL-B
                Cobol.move(f27_PASSWORD_HL.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), f12_HL_B, CS);
            }
        } else if (true) {
            // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
            String exit7 = task.abend("ASRA".strip());
            if (exit7 == null) throw abended();
            if (true) return GOTO | paragraph(exit7);
        }
        // DIVIDE HL-R6 BY 65536 GIVING HL-RG REMAINDER HL-OF
        BigDecimal v8 = Cobol.divide(BigDecimal.valueOf(f7_HL_R6), D65536);
        if (!Cobol.isNan(v8)) f10_HL_RG = Cobol.binary(v8, 9, true, false, true, CS);
        Cobol.store(f11_HL_OF, Cobol.remainder(BigDecimal.valueOf(f7_HL_R6), v8, D65536, 0), false, CS);
        // EVALUATE HL-RG
        if ((f10_HL_RG == 1L)) {
            // IF HL-OF < 0 OR HL-OF > 65
            if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D65) > 0)) {
                // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
                String exit9 = task.abend("ASRA".strip());
                if (exit9 == null) throw abended();
                if (true) return GOTO | paragraph(exit9);
            } else {
                // MOVE HL-B TO DFHCOMMAREA(HL-OF + 1:1)
                Cobol.move(f12_HL_B, f85_DFHCOMMAREA.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), CS);
            }
        } else if ((f10_HL_RG == 2L)) {
            // IF HL-OF < 0 OR HL-OF > 7
            if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D7) > 0)) {
                // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
                String exit10 = task.abend("ASRA".strip());
                if (exit10 == null) throw abended();
                if (true) return GOTO | paragraph(exit10);
            } else {
                // MOVE HL-B TO USERID(HL-OF + 1:1)
                Cobol.move(f12_HL_B, f26_USERID.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), CS);
            }
        } else if ((f10_HL_RG == 3L)) {
            // IF HL-OF < 0 OR HL-OF > 7
            if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D7) > 0)) {
                // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
                String exit11 = task.abend("ASRA".strip());
                if (exit11 == null) throw abended();
                if (true) return GOTO | paragraph(exit11);
            } else {
                // MOVE HL-B TO PASSWORD-HL(HL-OF + 1:1)
                Cobol.move(f12_HL_B, f27_PASSWORD_HL.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), CS);
            }
        } else if (true) {
            // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
            String exit12 = task.abend("ASRA".strip());
            if (exit12 == null) throw abended();
            if (true) return GOTO | paragraph(exit12);
        }
        // COMPUTE HL-R3 = FUNCTION MOD(HL-R3 + 1, 2147483648)
        BigDecimal v13 = Funcs.mod(Cobol.add(BigDecimal.valueOf(f4_HL_R3), DC_1), D2147483648);
        f4_HL_R3 = Cobol.binary(v13, 9, true, false, true, CS);
        // COMPUTE HL-R6 = FUNCTION MOD(HL-R6 + 1, 2147483648)
        BigDecimal v14 = Funcs.mod(Cobol.add(BigDecimal.valueOf(f7_HL_R6), DC_1), D2147483648);
        f7_HL_R6 = Cobol.binary(v14, 9, true, false, true, CS);
        // DIVIDE HL-R3 BY 65536 GIVING HL-RG REMAINDER HL-OF
        BigDecimal v15 = Cobol.divide(BigDecimal.valueOf(f4_HL_R3), D65536);
        if (!Cobol.isNan(v15)) f10_HL_RG = Cobol.binary(v15, 9, true, false, true, CS);
        Cobol.store(f11_HL_OF, Cobol.remainder(BigDecimal.valueOf(f4_HL_R3), v15, D65536, 0), false, CS);
        // EVALUATE HL-RG
        if ((f10_HL_RG == 1L)) {
            // IF HL-OF < 0 OR HL-OF > 65
            if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D65) > 0)) {
                // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
                String exit16 = task.abend("ASRA".strip());
                if (exit16 == null) throw abended();
                if (true) return GOTO | paragraph(exit16);
            } else {
                // MOVE DFHCOMMAREA(HL-OF + 1:1) TO HL-B
                Cobol.move(f85_DFHCOMMAREA.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), f12_HL_B, CS);
            }
        } else if ((f10_HL_RG == 2L)) {
            // IF HL-OF < 0 OR HL-OF > 7
            if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D7) > 0)) {
                // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
                String exit17 = task.abend("ASRA".strip());
                if (exit17 == null) throw abended();
                if (true) return GOTO | paragraph(exit17);
            } else {
                // MOVE USERID(HL-OF + 1:1) TO HL-B
                Cobol.move(f26_USERID.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), f12_HL_B, CS);
            }
        } else if ((f10_HL_RG == 3L)) {
            // IF HL-OF < 0 OR HL-OF > 7
            if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D7) > 0)) {
                // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
                String exit18 = task.abend("ASRA".strip());
                if (exit18 == null) throw abended();
                if (true) return GOTO | paragraph(exit18);
            } else {
                // MOVE PASSWORD-HL(HL-OF + 1:1) TO HL-B
                Cobol.move(f27_PASSWORD_HL.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), f12_HL_B, CS);
            }
        } else if (true) {
            // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
            String exit19 = task.abend("ASRA".strip());
            if (exit19 == null) throw abended();
            if (true) return GOTO | paragraph(exit19);
        }
        // IF HL-B = X'7A'
        if (Cobol.compare(f12_HL_B, Cobol.hex("z", CS), CS) == 0) {
            // GO TO SY-0200
            if (true) return GOTO | 8;
        }
        // COMPUTE HL-R2 = FUNCTION MOD(HL-R2 - 1 + 2147483648, 4294967296) - 2147483648
        BigDecimal v20 = Cobol.subtract(Funcs.mod(Cobol.add(Cobol.subtract(BigDecimal.valueOf(f3_HL_R2), DC_1), DC_2147483648), D4294967296), DC_2147483648);
        f3_HL_R2 = Cobol.binary(v20, 9, true, false, true, CS);
        // IF HL-R2 NOT = 0
        if (!(f3_HL_R2 == 0L)) {
            // GO TO SY-0110
            if (true) return GOTO | 7;
        }
        return 8;
    }

    /** SY-0200. */
    private int p8() {
        // MOVE 8 TO HL-R2
        f3_HL_R2 = 8L;
        // COMPUTE HL-R3 = FUNCTION MOD(HL-R3 + 1, 2147483648)
        BigDecimal v21 = Funcs.mod(Cobol.add(BigDecimal.valueOf(f4_HL_R3), DC_1), D2147483648);
        f4_HL_R3 = Cobol.binary(v21, 9, true, false, true, CS);
        // MOVE 196608 TO HL-R6
        f7_HL_R6 = 196608L;
        return 9;
    }

    /** SY-0210. */
    private int p9() {
        // DIVIDE HL-R3 BY 65536 GIVING HL-RG REMAINDER HL-OF
        BigDecimal v22 = Cobol.divide(BigDecimal.valueOf(f4_HL_R3), D65536);
        if (!Cobol.isNan(v22)) f10_HL_RG = Cobol.binary(v22, 9, true, false, true, CS);
        Cobol.store(f11_HL_OF, Cobol.remainder(BigDecimal.valueOf(f4_HL_R3), v22, D65536, 0), false, CS);
        // EVALUATE HL-RG
        if ((f10_HL_RG == 1L)) {
            // IF HL-OF < 0 OR HL-OF > 65
            if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D65) > 0)) {
                // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
                String exit23 = task.abend("ASRA".strip());
                if (exit23 == null) throw abended();
                if (true) return GOTO | paragraph(exit23);
            } else {
                // MOVE DFHCOMMAREA(HL-OF + 1:1) TO HL-B
                Cobol.move(f85_DFHCOMMAREA.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), f12_HL_B, CS);
            }
        } else if ((f10_HL_RG == 2L)) {
            // IF HL-OF < 0 OR HL-OF > 7
            if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D7) > 0)) {
                // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
                String exit24 = task.abend("ASRA".strip());
                if (exit24 == null) throw abended();
                if (true) return GOTO | paragraph(exit24);
            } else {
                // MOVE USERID(HL-OF + 1:1) TO HL-B
                Cobol.move(f26_USERID.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), f12_HL_B, CS);
            }
        } else if ((f10_HL_RG == 3L)) {
            // IF HL-OF < 0 OR HL-OF > 7
            if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D7) > 0)) {
                // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
                String exit25 = task.abend("ASRA".strip());
                if (exit25 == null) throw abended();
                if (true) return GOTO | paragraph(exit25);
            } else {
                // MOVE PASSWORD-HL(HL-OF + 1:1) TO HL-B
                Cobol.move(f27_PASSWORD_HL.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), f12_HL_B, CS);
            }
        } else if (true) {
            // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
            String exit26 = task.abend("ASRA".strip());
            if (exit26 == null) throw abended();
            if (true) return GOTO | paragraph(exit26);
        }
        // DIVIDE HL-R6 BY 65536 GIVING HL-RG REMAINDER HL-OF
        BigDecimal v27 = Cobol.divide(BigDecimal.valueOf(f7_HL_R6), D65536);
        if (!Cobol.isNan(v27)) f10_HL_RG = Cobol.binary(v27, 9, true, false, true, CS);
        Cobol.store(f11_HL_OF, Cobol.remainder(BigDecimal.valueOf(f7_HL_R6), v27, D65536, 0), false, CS);
        // EVALUATE HL-RG
        if ((f10_HL_RG == 1L)) {
            // IF HL-OF < 0 OR HL-OF > 65
            if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D65) > 0)) {
                // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
                String exit28 = task.abend("ASRA".strip());
                if (exit28 == null) throw abended();
                if (true) return GOTO | paragraph(exit28);
            } else {
                // MOVE HL-B TO DFHCOMMAREA(HL-OF + 1:1)
                Cobol.move(f12_HL_B, f85_DFHCOMMAREA.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), CS);
            }
        } else if ((f10_HL_RG == 2L)) {
            // IF HL-OF < 0 OR HL-OF > 7
            if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D7) > 0)) {
                // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
                String exit29 = task.abend("ASRA".strip());
                if (exit29 == null) throw abended();
                if (true) return GOTO | paragraph(exit29);
            } else {
                // MOVE HL-B TO USERID(HL-OF + 1:1)
                Cobol.move(f12_HL_B, f26_USERID.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), CS);
            }
        } else if ((f10_HL_RG == 3L)) {
            // IF HL-OF < 0 OR HL-OF > 7
            if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D7) > 0)) {
                // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
                String exit30 = task.abend("ASRA".strip());
                if (exit30 == null) throw abended();
                if (true) return GOTO | paragraph(exit30);
            } else {
                // MOVE HL-B TO PASSWORD-HL(HL-OF + 1:1)
                Cobol.move(f12_HL_B, f27_PASSWORD_HL.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), CS);
            }
        } else if (true) {
            // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
            String exit31 = task.abend("ASRA".strip());
            if (exit31 == null) throw abended();
            if (true) return GOTO | paragraph(exit31);
        }
        // COMPUTE HL-R3 = FUNCTION MOD(HL-R3 + 1, 2147483648)
        BigDecimal v32 = Funcs.mod(Cobol.add(BigDecimal.valueOf(f4_HL_R3), DC_1), D2147483648);
        f4_HL_R3 = Cobol.binary(v32, 9, true, false, true, CS);
        // COMPUTE HL-R6 = FUNCTION MOD(HL-R6 + 1, 2147483648)
        BigDecimal v33 = Funcs.mod(Cobol.add(BigDecimal.valueOf(f7_HL_R6), DC_1), D2147483648);
        f7_HL_R6 = Cobol.binary(v33, 9, true, false, true, CS);
        // DIVIDE HL-R3 BY 65536 GIVING HL-RG REMAINDER HL-OF
        BigDecimal v34 = Cobol.divide(BigDecimal.valueOf(f4_HL_R3), D65536);
        if (!Cobol.isNan(v34)) f10_HL_RG = Cobol.binary(v34, 9, true, false, true, CS);
        Cobol.store(f11_HL_OF, Cobol.remainder(BigDecimal.valueOf(f4_HL_R3), v34, D65536, 0), false, CS);
        // EVALUATE HL-RG
        if ((f10_HL_RG == 1L)) {
            // IF HL-OF < 0 OR HL-OF > 65
            if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D65) > 0)) {
                // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
                String exit35 = task.abend("ASRA".strip());
                if (exit35 == null) throw abended();
                if (true) return GOTO | paragraph(exit35);
            } else {
                // MOVE DFHCOMMAREA(HL-OF + 1:1) TO HL-B
                Cobol.move(f85_DFHCOMMAREA.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), f12_HL_B, CS);
            }
        } else if ((f10_HL_RG == 2L)) {
            // IF HL-OF < 0 OR HL-OF > 7
            if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D7) > 0)) {
                // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
                String exit36 = task.abend("ASRA".strip());
                if (exit36 == null) throw abended();
                if (true) return GOTO | paragraph(exit36);
            } else {
                // MOVE USERID(HL-OF + 1:1) TO HL-B
                Cobol.move(f26_USERID.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), f12_HL_B, CS);
            }
        } else if ((f10_HL_RG == 3L)) {
            // IF HL-OF < 0 OR HL-OF > 7
            if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D7) > 0)) {
                // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
                String exit37 = task.abend("ASRA".strip());
                if (exit37 == null) throw abended();
                if (true) return GOTO | paragraph(exit37);
            } else {
                // MOVE PASSWORD-HL(HL-OF + 1:1) TO HL-B
                Cobol.move(f27_PASSWORD_HL.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), f12_HL_B, CS);
            }
        } else if (true) {
            // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
            String exit38 = task.abend("ASRA".strip());
            if (exit38 == null) throw abended();
            if (true) return GOTO | paragraph(exit38);
        }
        // IF HL-B = X'00'
        if (Cobol.compare(f12_HL_B, Cobol.hex("\000", CS), CS) == 0) {
            // GO TO SY-0300
            if (true) return GOTO | 10;
        }
        // DIVIDE HL-R3 BY 65536 GIVING HL-RG REMAINDER HL-OF
        BigDecimal v39 = Cobol.divide(BigDecimal.valueOf(f4_HL_R3), D65536);
        if (!Cobol.isNan(v39)) f10_HL_RG = Cobol.binary(v39, 9, true, false, true, CS);
        Cobol.store(f11_HL_OF, Cobol.remainder(BigDecimal.valueOf(f4_HL_R3), v39, D65536, 0), false, CS);
        // EVALUATE HL-RG
        if ((f10_HL_RG == 1L)) {
            // IF HL-OF < 0 OR HL-OF > 65
            if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D65) > 0)) {
                // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
                String exit40 = task.abend("ASRA".strip());
                if (exit40 == null) throw abended();
                if (true) return GOTO | paragraph(exit40);
            } else {
                // MOVE DFHCOMMAREA(HL-OF + 1:1) TO HL-B
                Cobol.move(f85_DFHCOMMAREA.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), f12_HL_B, CS);
            }
        } else if ((f10_HL_RG == 2L)) {
            // IF HL-OF < 0 OR HL-OF > 7
            if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D7) > 0)) {
                // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
                String exit41 = task.abend("ASRA".strip());
                if (exit41 == null) throw abended();
                if (true) return GOTO | paragraph(exit41);
            } else {
                // MOVE USERID(HL-OF + 1:1) TO HL-B
                Cobol.move(f26_USERID.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), f12_HL_B, CS);
            }
        } else if ((f10_HL_RG == 3L)) {
            // IF HL-OF < 0 OR HL-OF > 7
            if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D7) > 0)) {
                // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
                String exit42 = task.abend("ASRA".strip());
                if (exit42 == null) throw abended();
                if (true) return GOTO | paragraph(exit42);
            } else {
                // MOVE PASSWORD-HL(HL-OF + 1:1) TO HL-B
                Cobol.move(f27_PASSWORD_HL.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), f12_HL_B, CS);
            }
        } else if (true) {
            // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
            String exit43 = task.abend("ASRA".strip());
            if (exit43 == null) throw abended();
            if (true) return GOTO | paragraph(exit43);
        }
        // IF HL-B = X'40'
        if (Cobol.compare(f12_HL_B, Cobol.hex("@", CS), CS) == 0) {
            // GO TO SY-0300
            if (true) return GOTO | 10;
        }
        // COMPUTE HL-R2 = FUNCTION MOD(HL-R2 - 1 + 2147483648, 4294967296) - 2147483648
        BigDecimal v44 = Cobol.subtract(Funcs.mod(Cobol.add(Cobol.subtract(BigDecimal.valueOf(f3_HL_R2), DC_1), DC_2147483648), D4294967296), DC_2147483648);
        f3_HL_R2 = Cobol.binary(v44, 9, true, false, true, CS);
        // IF HL-R2 NOT = 0
        if (!(f3_HL_R2 == 0L)) {
            // GO TO SY-0210
            if (true) return GOTO | 9;
        }
        return 10;
    }

    /** SY-0300. */
    private int p10() {
        // MOVE '00' TO CA-RC
        Cobol.move("00", f86_CA_RC, CS);
        // MOVE USERID TO CA-USER
        Cobol.move(f26_USERID, f88_CA_USER, CS);
        // MOVE PASSWORD-HL TO CA-PASS
        Cobol.move(f27_PASSWORD_HL, f89_CA_PASS, CS);
        // EXEC CICS VERIFY USERID(USERID) PASSWORD(PASSWORD-HL) NOHANDLE END-EXEC
        int[] ver45 = task.verifyPassword(Cobol.text(f26_USERID, CS));
        Cobol.store(f122_EIBRESP, BigDecimal.valueOf(ver45[0]), false, CS);
        Cobol.store(f123_EIBRESP2, BigDecimal.valueOf(ver45[1]), false, CS);
        // IF EIBRESP NOT = 0
        if (!(Cobol.num(f122_EIBRESP, CS).compareTo(D0) == 0)) {
            // GO TO RC-0008
            if (true) return GOTO | 20;
        }
        return 11;
    }

    /** SY-0900. */
    private int p11() {
        // EXEC CICS RETURN END-EXEC
        caBack.run();
        task.returnTransid(null, null);
        if (true) throw new Goback();
        return 12;
    }

    /** SY-1000. */
    private int p12() {
        // MOVE HL-R14 TO BAS-REG
        f28_BAS_REG = Cobol.binary(BigDecimal.valueOf(f8_HL_R14), 9, true, false, true, CS);
        return 13;
    }

    /** SY-1010. */
    private int p13() {
        // DIVIDE HL-R3 BY 65536 GIVING HL-RG REMAINDER HL-OF
        BigDecimal v46 = Cobol.divide(BigDecimal.valueOf(f4_HL_R3), D65536);
        if (!Cobol.isNan(v46)) f10_HL_RG = Cobol.binary(v46, 9, true, false, true, CS);
        Cobol.store(f11_HL_OF, Cobol.remainder(BigDecimal.valueOf(f4_HL_R3), v46, D65536, 0), false, CS);
        // EVALUATE HL-RG
        if ((f10_HL_RG == 1L)) {
            // IF HL-OF < 0 OR HL-OF > 65
            if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D65) > 0)) {
                // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
                String exit47 = task.abend("ASRA".strip());
                if (exit47 == null) throw abended();
                if (true) return GOTO | paragraph(exit47);
            } else {
                // MOVE DFHCOMMAREA(HL-OF + 1:1) TO HL-B
                Cobol.move(f85_DFHCOMMAREA.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), f12_HL_B, CS);
            }
        } else if ((f10_HL_RG == 2L)) {
            // IF HL-OF < 0 OR HL-OF > 7
            if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D7) > 0)) {
                // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
                String exit48 = task.abend("ASRA".strip());
                if (exit48 == null) throw abended();
                if (true) return GOTO | paragraph(exit48);
            } else {
                // MOVE USERID(HL-OF + 1:1) TO HL-B
                Cobol.move(f26_USERID.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), f12_HL_B, CS);
            }
        } else if ((f10_HL_RG == 3L)) {
            // IF HL-OF < 0 OR HL-OF > 7
            if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D7) > 0)) {
                // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
                String exit49 = task.abend("ASRA".strip());
                if (exit49 == null) throw abended();
                if (true) return GOTO | paragraph(exit49);
            } else {
                // MOVE PASSWORD-HL(HL-OF + 1:1) TO HL-B
                Cobol.move(f27_PASSWORD_HL.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), f12_HL_B, CS);
            }
        } else if (true) {
            // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
            String exit50 = task.abend("ASRA".strip());
            if (exit50 == null) throw abended();
            if (true) return GOTO | paragraph(exit50);
        }
        // IF HL-B = X'7E'
        if (Cobol.compare(f12_HL_B, Cobol.hex("~", CS), CS) == 0) {
            // GO TO RC-0012
            if (true) return GOTO | 22;
        }
        // MOVE 0 TO HL-R5
        f6_HL_R5 = 0L;
        // DIVIDE HL-R3 BY 65536 GIVING HL-RG REMAINDER HL-OF
        BigDecimal v51 = Cobol.divide(BigDecimal.valueOf(f4_HL_R3), D65536);
        if (!Cobol.isNan(v51)) f10_HL_RG = Cobol.binary(v51, 9, true, false, true, CS);
        Cobol.store(f11_HL_OF, Cobol.remainder(BigDecimal.valueOf(f4_HL_R3), v51, D65536, 0), false, CS);
        // EVALUATE HL-RG
        if ((f10_HL_RG == 1L)) {
            // IF HL-OF < 0 OR HL-OF > 65
            if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D65) > 0)) {
                // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
                String exit52 = task.abend("ASRA".strip());
                if (exit52 == null) throw abended();
                if (true) return GOTO | paragraph(exit52);
            } else {
                // MOVE DFHCOMMAREA(HL-OF + 1:1) TO HL-B
                Cobol.move(f85_DFHCOMMAREA.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), f12_HL_B, CS);
            }
        } else if ((f10_HL_RG == 2L)) {
            // IF HL-OF < 0 OR HL-OF > 7
            if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D7) > 0)) {
                // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
                String exit53 = task.abend("ASRA".strip());
                if (exit53 == null) throw abended();
                if (true) return GOTO | paragraph(exit53);
            } else {
                // MOVE USERID(HL-OF + 1:1) TO HL-B
                Cobol.move(f26_USERID.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), f12_HL_B, CS);
            }
        } else if ((f10_HL_RG == 3L)) {
            // IF HL-OF < 0 OR HL-OF > 7
            if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D7) > 0)) {
                // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
                String exit54 = task.abend("ASRA".strip());
                if (exit54 == null) throw abended();
                if (true) return GOTO | paragraph(exit54);
            } else {
                // MOVE PASSWORD-HL(HL-OF + 1:1) TO HL-B
                Cobol.move(f27_PASSWORD_HL.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), f12_HL_B, CS);
            }
        } else if (true) {
            // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
            String exit55 = task.abend("ASRA".strip());
            if (exit55 == null) throw abended();
            if (true) return GOTO | paragraph(exit55);
        }
        // MOVE HL-B TO HL-LO
        Cobol.move(f12_HL_B, f21_HL_LO, CS);
        // COMPUTE HL-R5 = HL-R5 - FUNCTION MOD(HL-R5, 256) + HL-N
        BigDecimal v56 = Cobol.align(BigDecimal.valueOf(f6_HL_R5).subtract(Funcs.mod(BigDecimal.valueOf(f6_HL_R5), D256)), 0).add(Cobol.num(f22_HL_N, CS));
        f6_HL_R5 = Cobol.binary(v56, 9, true, false, true, CS);
        // COMPUTE HL-R3 = FUNCTION MOD(HL-R3 + 1, 2147483648)
        BigDecimal v57 = Funcs.mod(Cobol.add(BigDecimal.valueOf(f4_HL_R3), DC_1), D2147483648);
        f4_HL_R3 = Cobol.binary(v57, 9, true, false, true, CS);
        // COMPUTE HL-OF = 0 + HL-R5
        BigDecimal v58 = D0.add(BigDecimal.valueOf(f6_HL_R5));
        Cobol.store(f11_HL_OF, v58, false, CS);
        // IF HL-OF < 0 OR HL-OF > 255
        if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D255) > 0)) {
            // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
            String exit59 = task.abend("ASRA".strip());
            if (exit59 == null) throw abended();
            if (true) return GOTO | paragraph(exit59);
        } else {
            // MOVE B64XLT(HL-OF + 1:1) TO HL-B
            Cobol.move(f51_B64XLT.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), f12_HL_B, CS);
        }
        // MOVE HL-B TO HL-LO
        Cobol.move(f12_HL_B, f21_HL_LO, CS);
        // COMPUTE HL-R5 = HL-R5 - FUNCTION MOD(HL-R5, 256) + HL-N
        BigDecimal v60 = Cobol.align(BigDecimal.valueOf(f6_HL_R5).subtract(Funcs.mod(BigDecimal.valueOf(f6_HL_R5), D256)), 0).add(Cobol.num(f22_HL_N, CS));
        f6_HL_R5 = Cobol.binary(v60, 9, true, false, true, CS);
        // COMPUTE HL-T = FUNCTION MOD(HL-R5, 64) * 67108864
        BigDecimal v61 = Cobol.multiply(Funcs.mod(BigDecimal.valueOf(f6_HL_R5), D64), DC_67108864);
        f15_HL_T = Cobol.binary(v61, 18, true, false, true, CS);
        // COMPUTE HL-R5 = FUNCTION MOD(HL-T + 2147483648, 4294967296) - 2147483648
        BigDecimal v62 = Cobol.subtract(Funcs.mod(Cobol.add(BigDecimal.valueOf(f15_HL_T), DC_2147483648), D4294967296), DC_2147483648);
        f6_HL_R5 = Cobol.binary(v62, 9, true, false, true, CS);
        // COMPUTE HL-U = FUNCTION MOD(HL-R4, 4294967296)
        BigDecimal v63 = Funcs.mod(BigDecimal.valueOf(f5_HL_R4), D4294967296);
        f16_HL_U = Cobol.binary(v63, 18, true, false, true, CS);
        // COMPUTE HL-T = FUNCTION MOD(HL-R5, 4294967296)
        BigDecimal v64 = Funcs.mod(BigDecimal.valueOf(f6_HL_R5), D4294967296);
        f15_HL_T = Cobol.binary(v64, 18, true, false, true, CS);
        // DIVIDE HL-T BY 67108864 GIVING HL-X REMAINDER HL-Y
        BigDecimal v65 = Cobol.divide(BigDecimal.valueOf(f15_HL_T), D67108864);
        Cobol.store(f17_HL_X, v65, false, CS);
        Cobol.store(f18_HL_Y, Cobol.remainder(BigDecimal.valueOf(f15_HL_T), v65, D67108864, 0), false, CS);
        // COMPUTE HL-U = FUNCTION MOD(HL-U, 67108864) * 64 + HL-X
        BigDecimal v66 = Cobol.align(Cobol.multiply(Funcs.mod(BigDecimal.valueOf(f16_HL_U), D67108864), DC_64), 0).add(Cobol.num(f17_HL_X, CS));
        f16_HL_U = Cobol.binary(v66, 18, true, false, true, CS);
        // COMPUTE HL-T = HL-Y * 64
        BigDecimal v67 = Cobol.multiply(Cobol.num(f18_HL_Y, CS), DC_64);
        f15_HL_T = Cobol.binary(v67, 18, true, false, true, CS);
        // COMPUTE HL-R4 = FUNCTION MOD(HL-U + 2147483648, 4294967296) - 2147483648
        BigDecimal v68 = Cobol.subtract(Funcs.mod(Cobol.add(BigDecimal.valueOf(f16_HL_U), DC_2147483648), D4294967296), DC_2147483648);
        f5_HL_R4 = Cobol.binary(v68, 9, true, false, true, CS);
        // COMPUTE HL-R5 = FUNCTION MOD(HL-T + 2147483648, 4294967296) - 2147483648
        BigDecimal v69 = Cobol.subtract(Funcs.mod(Cobol.add(BigDecimal.valueOf(f15_HL_T), DC_2147483648), D4294967296), DC_2147483648);
        f6_HL_R5 = Cobol.binary(v69, 9, true, false, true, CS);
        return 14;
    }

    /** SY-1020. */
    private int p14() {
        // DIVIDE HL-R3 BY 65536 GIVING HL-RG REMAINDER HL-OF
        BigDecimal v70 = Cobol.divide(BigDecimal.valueOf(f4_HL_R3), D65536);
        if (!Cobol.isNan(v70)) f10_HL_RG = Cobol.binary(v70, 9, true, false, true, CS);
        Cobol.store(f11_HL_OF, Cobol.remainder(BigDecimal.valueOf(f4_HL_R3), v70, D65536, 0), false, CS);
        // EVALUATE HL-RG
        if ((f10_HL_RG == 1L)) {
            // IF HL-OF < 0 OR HL-OF > 65
            if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D65) > 0)) {
                // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
                String exit71 = task.abend("ASRA".strip());
                if (exit71 == null) throw abended();
                if (true) return GOTO | paragraph(exit71);
            } else {
                // MOVE DFHCOMMAREA(HL-OF + 1:1) TO HL-B
                Cobol.move(f85_DFHCOMMAREA.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), f12_HL_B, CS);
            }
        } else if ((f10_HL_RG == 2L)) {
            // IF HL-OF < 0 OR HL-OF > 7
            if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D7) > 0)) {
                // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
                String exit72 = task.abend("ASRA".strip());
                if (exit72 == null) throw abended();
                if (true) return GOTO | paragraph(exit72);
            } else {
                // MOVE USERID(HL-OF + 1:1) TO HL-B
                Cobol.move(f26_USERID.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), f12_HL_B, CS);
            }
        } else if ((f10_HL_RG == 3L)) {
            // IF HL-OF < 0 OR HL-OF > 7
            if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D7) > 0)) {
                // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
                String exit73 = task.abend("ASRA".strip());
                if (exit73 == null) throw abended();
                if (true) return GOTO | paragraph(exit73);
            } else {
                // MOVE PASSWORD-HL(HL-OF + 1:1) TO HL-B
                Cobol.move(f27_PASSWORD_HL.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), f12_HL_B, CS);
            }
        } else if (true) {
            // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
            String exit74 = task.abend("ASRA".strip());
            if (exit74 == null) throw abended();
            if (true) return GOTO | paragraph(exit74);
        }
        // IF HL-B = X'7E'
        if (Cobol.compare(f12_HL_B, Cobol.hex("~", CS), CS) == 0) {
            // GO TO RC-0012
            if (true) return GOTO | 22;
        }
        // MOVE 0 TO HL-R5
        f6_HL_R5 = 0L;
        // DIVIDE HL-R3 BY 65536 GIVING HL-RG REMAINDER HL-OF
        BigDecimal v75 = Cobol.divide(BigDecimal.valueOf(f4_HL_R3), D65536);
        if (!Cobol.isNan(v75)) f10_HL_RG = Cobol.binary(v75, 9, true, false, true, CS);
        Cobol.store(f11_HL_OF, Cobol.remainder(BigDecimal.valueOf(f4_HL_R3), v75, D65536, 0), false, CS);
        // EVALUATE HL-RG
        if ((f10_HL_RG == 1L)) {
            // IF HL-OF < 0 OR HL-OF > 65
            if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D65) > 0)) {
                // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
                String exit76 = task.abend("ASRA".strip());
                if (exit76 == null) throw abended();
                if (true) return GOTO | paragraph(exit76);
            } else {
                // MOVE DFHCOMMAREA(HL-OF + 1:1) TO HL-B
                Cobol.move(f85_DFHCOMMAREA.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), f12_HL_B, CS);
            }
        } else if ((f10_HL_RG == 2L)) {
            // IF HL-OF < 0 OR HL-OF > 7
            if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D7) > 0)) {
                // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
                String exit77 = task.abend("ASRA".strip());
                if (exit77 == null) throw abended();
                if (true) return GOTO | paragraph(exit77);
            } else {
                // MOVE USERID(HL-OF + 1:1) TO HL-B
                Cobol.move(f26_USERID.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), f12_HL_B, CS);
            }
        } else if ((f10_HL_RG == 3L)) {
            // IF HL-OF < 0 OR HL-OF > 7
            if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D7) > 0)) {
                // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
                String exit78 = task.abend("ASRA".strip());
                if (exit78 == null) throw abended();
                if (true) return GOTO | paragraph(exit78);
            } else {
                // MOVE PASSWORD-HL(HL-OF + 1:1) TO HL-B
                Cobol.move(f27_PASSWORD_HL.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), f12_HL_B, CS);
            }
        } else if (true) {
            // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
            String exit79 = task.abend("ASRA".strip());
            if (exit79 == null) throw abended();
            if (true) return GOTO | paragraph(exit79);
        }
        // MOVE HL-B TO HL-LO
        Cobol.move(f12_HL_B, f21_HL_LO, CS);
        // COMPUTE HL-R5 = HL-R5 - FUNCTION MOD(HL-R5, 256) + HL-N
        BigDecimal v80 = Cobol.align(BigDecimal.valueOf(f6_HL_R5).subtract(Funcs.mod(BigDecimal.valueOf(f6_HL_R5), D256)), 0).add(Cobol.num(f22_HL_N, CS));
        f6_HL_R5 = Cobol.binary(v80, 9, true, false, true, CS);
        // COMPUTE HL-R3 = FUNCTION MOD(HL-R3 + 1, 2147483648)
        BigDecimal v81 = Funcs.mod(Cobol.add(BigDecimal.valueOf(f4_HL_R3), DC_1), D2147483648);
        f4_HL_R3 = Cobol.binary(v81, 9, true, false, true, CS);
        // COMPUTE HL-OF = 0 + HL-R5
        BigDecimal v82 = D0.add(BigDecimal.valueOf(f6_HL_R5));
        Cobol.store(f11_HL_OF, v82, false, CS);
        // IF HL-OF < 0 OR HL-OF > 255
        if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D255) > 0)) {
            // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
            String exit83 = task.abend("ASRA".strip());
            if (exit83 == null) throw abended();
            if (true) return GOTO | paragraph(exit83);
        } else {
            // MOVE B64XLT(HL-OF + 1:1) TO HL-B
            Cobol.move(f51_B64XLT.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), f12_HL_B, CS);
        }
        // MOVE HL-B TO HL-LO
        Cobol.move(f12_HL_B, f21_HL_LO, CS);
        // COMPUTE HL-R5 = HL-R5 - FUNCTION MOD(HL-R5, 256) + HL-N
        BigDecimal v84 = Cobol.align(BigDecimal.valueOf(f6_HL_R5).subtract(Funcs.mod(BigDecimal.valueOf(f6_HL_R5), D256)), 0).add(Cobol.num(f22_HL_N, CS));
        f6_HL_R5 = Cobol.binary(v84, 9, true, false, true, CS);
        // COMPUTE HL-T = FUNCTION MOD(HL-R5, 64) * 67108864
        BigDecimal v85 = Cobol.multiply(Funcs.mod(BigDecimal.valueOf(f6_HL_R5), D64), DC_67108864);
        f15_HL_T = Cobol.binary(v85, 18, true, false, true, CS);
        // COMPUTE HL-R5 = FUNCTION MOD(HL-T + 2147483648, 4294967296) - 2147483648
        BigDecimal v86 = Cobol.subtract(Funcs.mod(Cobol.add(BigDecimal.valueOf(f15_HL_T), DC_2147483648), D4294967296), DC_2147483648);
        f6_HL_R5 = Cobol.binary(v86, 9, true, false, true, CS);
        // COMPUTE HL-U = FUNCTION MOD(HL-R4, 4294967296)
        BigDecimal v87 = Funcs.mod(BigDecimal.valueOf(f5_HL_R4), D4294967296);
        f16_HL_U = Cobol.binary(v87, 18, true, false, true, CS);
        // COMPUTE HL-T = FUNCTION MOD(HL-R5, 4294967296)
        BigDecimal v88 = Funcs.mod(BigDecimal.valueOf(f6_HL_R5), D4294967296);
        f15_HL_T = Cobol.binary(v88, 18, true, false, true, CS);
        // DIVIDE HL-T BY 67108864 GIVING HL-X REMAINDER HL-Y
        BigDecimal v89 = Cobol.divide(BigDecimal.valueOf(f15_HL_T), D67108864);
        Cobol.store(f17_HL_X, v89, false, CS);
        Cobol.store(f18_HL_Y, Cobol.remainder(BigDecimal.valueOf(f15_HL_T), v89, D67108864, 0), false, CS);
        // COMPUTE HL-U = FUNCTION MOD(HL-U, 67108864) * 64 + HL-X
        BigDecimal v90 = Cobol.align(Cobol.multiply(Funcs.mod(BigDecimal.valueOf(f16_HL_U), D67108864), DC_64), 0).add(Cobol.num(f17_HL_X, CS));
        f16_HL_U = Cobol.binary(v90, 18, true, false, true, CS);
        // COMPUTE HL-T = HL-Y * 64
        BigDecimal v91 = Cobol.multiply(Cobol.num(f18_HL_Y, CS), DC_64);
        f15_HL_T = Cobol.binary(v91, 18, true, false, true, CS);
        // COMPUTE HL-R4 = FUNCTION MOD(HL-U + 2147483648, 4294967296) - 2147483648
        BigDecimal v92 = Cobol.subtract(Funcs.mod(Cobol.add(BigDecimal.valueOf(f16_HL_U), DC_2147483648), D4294967296), DC_2147483648);
        f5_HL_R4 = Cobol.binary(v92, 9, true, false, true, CS);
        // COMPUTE HL-R5 = FUNCTION MOD(HL-T + 2147483648, 4294967296) - 2147483648
        BigDecimal v93 = Cobol.subtract(Funcs.mod(Cobol.add(BigDecimal.valueOf(f15_HL_T), DC_2147483648), D4294967296), DC_2147483648);
        f6_HL_R5 = Cobol.binary(v93, 9, true, false, true, CS);
        return 15;
    }

    /** SY-1030. */
    private int p15() {
        // DIVIDE HL-R3 BY 65536 GIVING HL-RG REMAINDER HL-OF
        BigDecimal v94 = Cobol.divide(BigDecimal.valueOf(f4_HL_R3), D65536);
        if (!Cobol.isNan(v94)) f10_HL_RG = Cobol.binary(v94, 9, true, false, true, CS);
        Cobol.store(f11_HL_OF, Cobol.remainder(BigDecimal.valueOf(f4_HL_R3), v94, D65536, 0), false, CS);
        // EVALUATE HL-RG
        if ((f10_HL_RG == 1L)) {
            // IF HL-OF < 0 OR HL-OF > 65
            if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D65) > 0)) {
                // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
                String exit95 = task.abend("ASRA".strip());
                if (exit95 == null) throw abended();
                if (true) return GOTO | paragraph(exit95);
            } else {
                // MOVE DFHCOMMAREA(HL-OF + 1:1) TO HL-B
                Cobol.move(f85_DFHCOMMAREA.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), f12_HL_B, CS);
            }
        } else if ((f10_HL_RG == 2L)) {
            // IF HL-OF < 0 OR HL-OF > 7
            if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D7) > 0)) {
                // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
                String exit96 = task.abend("ASRA".strip());
                if (exit96 == null) throw abended();
                if (true) return GOTO | paragraph(exit96);
            } else {
                // MOVE USERID(HL-OF + 1:1) TO HL-B
                Cobol.move(f26_USERID.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), f12_HL_B, CS);
            }
        } else if ((f10_HL_RG == 3L)) {
            // IF HL-OF < 0 OR HL-OF > 7
            if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D7) > 0)) {
                // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
                String exit97 = task.abend("ASRA".strip());
                if (exit97 == null) throw abended();
                if (true) return GOTO | paragraph(exit97);
            } else {
                // MOVE PASSWORD-HL(HL-OF + 1:1) TO HL-B
                Cobol.move(f27_PASSWORD_HL.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), f12_HL_B, CS);
            }
        } else if (true) {
            // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
            String exit98 = task.abend("ASRA".strip());
            if (exit98 == null) throw abended();
            if (true) return GOTO | paragraph(exit98);
        }
        // IF HL-B = X'7E'
        if (Cobol.compare(f12_HL_B, Cobol.hex("~", CS), CS) == 0) {
            // GO TO SY-1100
            if (true) return GOTO | 18;
        }
        // MOVE 0 TO HL-R5
        f6_HL_R5 = 0L;
        // DIVIDE HL-R3 BY 65536 GIVING HL-RG REMAINDER HL-OF
        BigDecimal v99 = Cobol.divide(BigDecimal.valueOf(f4_HL_R3), D65536);
        if (!Cobol.isNan(v99)) f10_HL_RG = Cobol.binary(v99, 9, true, false, true, CS);
        Cobol.store(f11_HL_OF, Cobol.remainder(BigDecimal.valueOf(f4_HL_R3), v99, D65536, 0), false, CS);
        // EVALUATE HL-RG
        if ((f10_HL_RG == 1L)) {
            // IF HL-OF < 0 OR HL-OF > 65
            if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D65) > 0)) {
                // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
                String exit100 = task.abend("ASRA".strip());
                if (exit100 == null) throw abended();
                if (true) return GOTO | paragraph(exit100);
            } else {
                // MOVE DFHCOMMAREA(HL-OF + 1:1) TO HL-B
                Cobol.move(f85_DFHCOMMAREA.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), f12_HL_B, CS);
            }
        } else if ((f10_HL_RG == 2L)) {
            // IF HL-OF < 0 OR HL-OF > 7
            if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D7) > 0)) {
                // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
                String exit101 = task.abend("ASRA".strip());
                if (exit101 == null) throw abended();
                if (true) return GOTO | paragraph(exit101);
            } else {
                // MOVE USERID(HL-OF + 1:1) TO HL-B
                Cobol.move(f26_USERID.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), f12_HL_B, CS);
            }
        } else if ((f10_HL_RG == 3L)) {
            // IF HL-OF < 0 OR HL-OF > 7
            if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D7) > 0)) {
                // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
                String exit102 = task.abend("ASRA".strip());
                if (exit102 == null) throw abended();
                if (true) return GOTO | paragraph(exit102);
            } else {
                // MOVE PASSWORD-HL(HL-OF + 1:1) TO HL-B
                Cobol.move(f27_PASSWORD_HL.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), f12_HL_B, CS);
            }
        } else if (true) {
            // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
            String exit103 = task.abend("ASRA".strip());
            if (exit103 == null) throw abended();
            if (true) return GOTO | paragraph(exit103);
        }
        // MOVE HL-B TO HL-LO
        Cobol.move(f12_HL_B, f21_HL_LO, CS);
        // COMPUTE HL-R5 = HL-R5 - FUNCTION MOD(HL-R5, 256) + HL-N
        BigDecimal v104 = Cobol.align(BigDecimal.valueOf(f6_HL_R5).subtract(Funcs.mod(BigDecimal.valueOf(f6_HL_R5), D256)), 0).add(Cobol.num(f22_HL_N, CS));
        f6_HL_R5 = Cobol.binary(v104, 9, true, false, true, CS);
        // COMPUTE HL-R3 = FUNCTION MOD(HL-R3 + 1, 2147483648)
        BigDecimal v105 = Funcs.mod(Cobol.add(BigDecimal.valueOf(f4_HL_R3), DC_1), D2147483648);
        f4_HL_R3 = Cobol.binary(v105, 9, true, false, true, CS);
        // COMPUTE HL-OF = 0 + HL-R5
        BigDecimal v106 = D0.add(BigDecimal.valueOf(f6_HL_R5));
        Cobol.store(f11_HL_OF, v106, false, CS);
        // IF HL-OF < 0 OR HL-OF > 255
        if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D255) > 0)) {
            // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
            String exit107 = task.abend("ASRA".strip());
            if (exit107 == null) throw abended();
            if (true) return GOTO | paragraph(exit107);
        } else {
            // MOVE B64XLT(HL-OF + 1:1) TO HL-B
            Cobol.move(f51_B64XLT.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), f12_HL_B, CS);
        }
        // MOVE HL-B TO HL-LO
        Cobol.move(f12_HL_B, f21_HL_LO, CS);
        // COMPUTE HL-R5 = HL-R5 - FUNCTION MOD(HL-R5, 256) + HL-N
        BigDecimal v108 = Cobol.align(BigDecimal.valueOf(f6_HL_R5).subtract(Funcs.mod(BigDecimal.valueOf(f6_HL_R5), D256)), 0).add(Cobol.num(f22_HL_N, CS));
        f6_HL_R5 = Cobol.binary(v108, 9, true, false, true, CS);
        // COMPUTE HL-T = FUNCTION MOD(HL-R5, 64) * 67108864
        BigDecimal v109 = Cobol.multiply(Funcs.mod(BigDecimal.valueOf(f6_HL_R5), D64), DC_67108864);
        f15_HL_T = Cobol.binary(v109, 18, true, false, true, CS);
        // COMPUTE HL-R5 = FUNCTION MOD(HL-T + 2147483648, 4294967296) - 2147483648
        BigDecimal v110 = Cobol.subtract(Funcs.mod(Cobol.add(BigDecimal.valueOf(f15_HL_T), DC_2147483648), D4294967296), DC_2147483648);
        f6_HL_R5 = Cobol.binary(v110, 9, true, false, true, CS);
        // COMPUTE HL-U = FUNCTION MOD(HL-R4, 4294967296)
        BigDecimal v111 = Funcs.mod(BigDecimal.valueOf(f5_HL_R4), D4294967296);
        f16_HL_U = Cobol.binary(v111, 18, true, false, true, CS);
        // COMPUTE HL-T = FUNCTION MOD(HL-R5, 4294967296)
        BigDecimal v112 = Funcs.mod(BigDecimal.valueOf(f6_HL_R5), D4294967296);
        f15_HL_T = Cobol.binary(v112, 18, true, false, true, CS);
        // DIVIDE HL-T BY 67108864 GIVING HL-X REMAINDER HL-Y
        BigDecimal v113 = Cobol.divide(BigDecimal.valueOf(f15_HL_T), D67108864);
        Cobol.store(f17_HL_X, v113, false, CS);
        Cobol.store(f18_HL_Y, Cobol.remainder(BigDecimal.valueOf(f15_HL_T), v113, D67108864, 0), false, CS);
        // COMPUTE HL-U = FUNCTION MOD(HL-U, 67108864) * 64 + HL-X
        BigDecimal v114 = Cobol.align(Cobol.multiply(Funcs.mod(BigDecimal.valueOf(f16_HL_U), D67108864), DC_64), 0).add(Cobol.num(f17_HL_X, CS));
        f16_HL_U = Cobol.binary(v114, 18, true, false, true, CS);
        // COMPUTE HL-T = HL-Y * 64
        BigDecimal v115 = Cobol.multiply(Cobol.num(f18_HL_Y, CS), DC_64);
        f15_HL_T = Cobol.binary(v115, 18, true, false, true, CS);
        // COMPUTE HL-R4 = FUNCTION MOD(HL-U + 2147483648, 4294967296) - 2147483648
        BigDecimal v116 = Cobol.subtract(Funcs.mod(Cobol.add(BigDecimal.valueOf(f16_HL_U), DC_2147483648), D4294967296), DC_2147483648);
        f5_HL_R4 = Cobol.binary(v116, 9, true, false, true, CS);
        // COMPUTE HL-R5 = FUNCTION MOD(HL-T + 2147483648, 4294967296) - 2147483648
        BigDecimal v117 = Cobol.subtract(Funcs.mod(Cobol.add(BigDecimal.valueOf(f15_HL_T), DC_2147483648), D4294967296), DC_2147483648);
        f6_HL_R5 = Cobol.binary(v117, 9, true, false, true, CS);
        return 16;
    }

    /** SY-1040. */
    private int p16() {
        // DIVIDE HL-R3 BY 65536 GIVING HL-RG REMAINDER HL-OF
        BigDecimal v118 = Cobol.divide(BigDecimal.valueOf(f4_HL_R3), D65536);
        if (!Cobol.isNan(v118)) f10_HL_RG = Cobol.binary(v118, 9, true, false, true, CS);
        Cobol.store(f11_HL_OF, Cobol.remainder(BigDecimal.valueOf(f4_HL_R3), v118, D65536, 0), false, CS);
        // EVALUATE HL-RG
        if ((f10_HL_RG == 1L)) {
            // IF HL-OF < 0 OR HL-OF > 65
            if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D65) > 0)) {
                // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
                String exit119 = task.abend("ASRA".strip());
                if (exit119 == null) throw abended();
                if (true) return GOTO | paragraph(exit119);
            } else {
                // MOVE DFHCOMMAREA(HL-OF + 1:1) TO HL-B
                Cobol.move(f85_DFHCOMMAREA.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), f12_HL_B, CS);
            }
        } else if ((f10_HL_RG == 2L)) {
            // IF HL-OF < 0 OR HL-OF > 7
            if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D7) > 0)) {
                // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
                String exit120 = task.abend("ASRA".strip());
                if (exit120 == null) throw abended();
                if (true) return GOTO | paragraph(exit120);
            } else {
                // MOVE USERID(HL-OF + 1:1) TO HL-B
                Cobol.move(f26_USERID.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), f12_HL_B, CS);
            }
        } else if ((f10_HL_RG == 3L)) {
            // IF HL-OF < 0 OR HL-OF > 7
            if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D7) > 0)) {
                // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
                String exit121 = task.abend("ASRA".strip());
                if (exit121 == null) throw abended();
                if (true) return GOTO | paragraph(exit121);
            } else {
                // MOVE PASSWORD-HL(HL-OF + 1:1) TO HL-B
                Cobol.move(f27_PASSWORD_HL.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), f12_HL_B, CS);
            }
        } else if (true) {
            // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
            String exit122 = task.abend("ASRA".strip());
            if (exit122 == null) throw abended();
            if (true) return GOTO | paragraph(exit122);
        }
        // IF HL-B = X'7E'
        if (Cobol.compare(f12_HL_B, Cobol.hex("~", CS), CS) == 0) {
            // GO TO SY-1200
            if (true) return GOTO | 19;
        }
        // MOVE 0 TO HL-R5
        f6_HL_R5 = 0L;
        // DIVIDE HL-R3 BY 65536 GIVING HL-RG REMAINDER HL-OF
        BigDecimal v123 = Cobol.divide(BigDecimal.valueOf(f4_HL_R3), D65536);
        if (!Cobol.isNan(v123)) f10_HL_RG = Cobol.binary(v123, 9, true, false, true, CS);
        Cobol.store(f11_HL_OF, Cobol.remainder(BigDecimal.valueOf(f4_HL_R3), v123, D65536, 0), false, CS);
        // EVALUATE HL-RG
        if ((f10_HL_RG == 1L)) {
            // IF HL-OF < 0 OR HL-OF > 65
            if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D65) > 0)) {
                // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
                String exit124 = task.abend("ASRA".strip());
                if (exit124 == null) throw abended();
                if (true) return GOTO | paragraph(exit124);
            } else {
                // MOVE DFHCOMMAREA(HL-OF + 1:1) TO HL-B
                Cobol.move(f85_DFHCOMMAREA.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), f12_HL_B, CS);
            }
        } else if ((f10_HL_RG == 2L)) {
            // IF HL-OF < 0 OR HL-OF > 7
            if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D7) > 0)) {
                // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
                String exit125 = task.abend("ASRA".strip());
                if (exit125 == null) throw abended();
                if (true) return GOTO | paragraph(exit125);
            } else {
                // MOVE USERID(HL-OF + 1:1) TO HL-B
                Cobol.move(f26_USERID.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), f12_HL_B, CS);
            }
        } else if ((f10_HL_RG == 3L)) {
            // IF HL-OF < 0 OR HL-OF > 7
            if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D7) > 0)) {
                // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
                String exit126 = task.abend("ASRA".strip());
                if (exit126 == null) throw abended();
                if (true) return GOTO | paragraph(exit126);
            } else {
                // MOVE PASSWORD-HL(HL-OF + 1:1) TO HL-B
                Cobol.move(f27_PASSWORD_HL.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), f12_HL_B, CS);
            }
        } else if (true) {
            // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
            String exit127 = task.abend("ASRA".strip());
            if (exit127 == null) throw abended();
            if (true) return GOTO | paragraph(exit127);
        }
        // MOVE HL-B TO HL-LO
        Cobol.move(f12_HL_B, f21_HL_LO, CS);
        // COMPUTE HL-R5 = HL-R5 - FUNCTION MOD(HL-R5, 256) + HL-N
        BigDecimal v128 = Cobol.align(BigDecimal.valueOf(f6_HL_R5).subtract(Funcs.mod(BigDecimal.valueOf(f6_HL_R5), D256)), 0).add(Cobol.num(f22_HL_N, CS));
        f6_HL_R5 = Cobol.binary(v128, 9, true, false, true, CS);
        // COMPUTE HL-R3 = FUNCTION MOD(HL-R3 + 1, 2147483648)
        BigDecimal v129 = Funcs.mod(Cobol.add(BigDecimal.valueOf(f4_HL_R3), DC_1), D2147483648);
        f4_HL_R3 = Cobol.binary(v129, 9, true, false, true, CS);
        // COMPUTE HL-OF = 0 + HL-R5
        BigDecimal v130 = D0.add(BigDecimal.valueOf(f6_HL_R5));
        Cobol.store(f11_HL_OF, v130, false, CS);
        // IF HL-OF < 0 OR HL-OF > 255
        if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D255) > 0)) {
            // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
            String exit131 = task.abend("ASRA".strip());
            if (exit131 == null) throw abended();
            if (true) return GOTO | paragraph(exit131);
        } else {
            // MOVE B64XLT(HL-OF + 1:1) TO HL-B
            Cobol.move(f51_B64XLT.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), f12_HL_B, CS);
        }
        // MOVE HL-B TO HL-LO
        Cobol.move(f12_HL_B, f21_HL_LO, CS);
        // COMPUTE HL-R5 = HL-R5 - FUNCTION MOD(HL-R5, 256) + HL-N
        BigDecimal v132 = Cobol.align(BigDecimal.valueOf(f6_HL_R5).subtract(Funcs.mod(BigDecimal.valueOf(f6_HL_R5), D256)), 0).add(Cobol.num(f22_HL_N, CS));
        f6_HL_R5 = Cobol.binary(v132, 9, true, false, true, CS);
        // COMPUTE HL-T = FUNCTION MOD(HL-R5, 64) * 67108864
        BigDecimal v133 = Cobol.multiply(Funcs.mod(BigDecimal.valueOf(f6_HL_R5), D64), DC_67108864);
        f15_HL_T = Cobol.binary(v133, 18, true, false, true, CS);
        // COMPUTE HL-R5 = FUNCTION MOD(HL-T + 2147483648, 4294967296) - 2147483648
        BigDecimal v134 = Cobol.subtract(Funcs.mod(Cobol.add(BigDecimal.valueOf(f15_HL_T), DC_2147483648), D4294967296), DC_2147483648);
        f6_HL_R5 = Cobol.binary(v134, 9, true, false, true, CS);
        // COMPUTE HL-U = FUNCTION MOD(HL-R4, 4294967296)
        BigDecimal v135 = Funcs.mod(BigDecimal.valueOf(f5_HL_R4), D4294967296);
        f16_HL_U = Cobol.binary(v135, 18, true, false, true, CS);
        // COMPUTE HL-T = FUNCTION MOD(HL-R5, 4294967296)
        BigDecimal v136 = Funcs.mod(BigDecimal.valueOf(f6_HL_R5), D4294967296);
        f15_HL_T = Cobol.binary(v136, 18, true, false, true, CS);
        // DIVIDE HL-T BY 67108864 GIVING HL-X REMAINDER HL-Y
        BigDecimal v137 = Cobol.divide(BigDecimal.valueOf(f15_HL_T), D67108864);
        Cobol.store(f17_HL_X, v137, false, CS);
        Cobol.store(f18_HL_Y, Cobol.remainder(BigDecimal.valueOf(f15_HL_T), v137, D67108864, 0), false, CS);
        // COMPUTE HL-U = FUNCTION MOD(HL-U, 67108864) * 64 + HL-X
        BigDecimal v138 = Cobol.align(Cobol.multiply(Funcs.mod(BigDecimal.valueOf(f16_HL_U), D67108864), DC_64), 0).add(Cobol.num(f17_HL_X, CS));
        f16_HL_U = Cobol.binary(v138, 18, true, false, true, CS);
        // COMPUTE HL-T = HL-Y * 64
        BigDecimal v139 = Cobol.multiply(Cobol.num(f18_HL_Y, CS), DC_64);
        f15_HL_T = Cobol.binary(v139, 18, true, false, true, CS);
        // COMPUTE HL-R4 = FUNCTION MOD(HL-U + 2147483648, 4294967296) - 2147483648
        BigDecimal v140 = Cobol.subtract(Funcs.mod(Cobol.add(BigDecimal.valueOf(f16_HL_U), DC_2147483648), D4294967296), DC_2147483648);
        f5_HL_R4 = Cobol.binary(v140, 9, true, false, true, CS);
        // COMPUTE HL-R5 = FUNCTION MOD(HL-T + 2147483648, 4294967296) - 2147483648
        BigDecimal v141 = Cobol.subtract(Funcs.mod(Cobol.add(BigDecimal.valueOf(f15_HL_T), DC_2147483648), D4294967296), DC_2147483648);
        f6_HL_R5 = Cobol.binary(v141, 9, true, false, true, CS);
        return 17;
    }

    /** SY-1050. */
    private int p17() {
        // COMPUTE HL-T = FUNCTION MOD(HL-R4, 4294967296)
        BigDecimal v142 = Funcs.mod(BigDecimal.valueOf(f5_HL_R4), D4294967296);
        f15_HL_T = Cobol.binary(v142, 18, true, false, true, CS);
        // DIVIDE HL-T BY 256 GIVING HL-U REMAINDER HL-X
        BigDecimal v143 = Cobol.divide(BigDecimal.valueOf(f15_HL_T), D256);
        if (!Cobol.isNan(v143)) f16_HL_U = Cobol.binary(v143, 18, true, false, true, CS);
        Cobol.store(f17_HL_X, Cobol.remainder(BigDecimal.valueOf(f15_HL_T), v143, D256, 0), false, CS);
        // MOVE HL-X TO HL-N
        Cobol.move(f17_HL_X, f22_HL_N, CS);
        // MOVE HL-LO TO HL-BUF(4:1)
        Cobol.move(f21_HL_LO, f13_HL_BUF.ref(4, Integer.valueOf(1)), CS);
        // DIVIDE HL-U BY 256 GIVING HL-T REMAINDER HL-X
        BigDecimal v144 = Cobol.divide(BigDecimal.valueOf(f16_HL_U), D256);
        if (!Cobol.isNan(v144)) f15_HL_T = Cobol.binary(v144, 18, true, false, true, CS);
        Cobol.store(f17_HL_X, Cobol.remainder(BigDecimal.valueOf(f16_HL_U), v144, D256, 0), false, CS);
        // MOVE HL-X TO HL-N
        Cobol.move(f17_HL_X, f22_HL_N, CS);
        // MOVE HL-LO TO HL-BUF(3:1)
        Cobol.move(f21_HL_LO, f13_HL_BUF.ref(3, Integer.valueOf(1)), CS);
        // DIVIDE HL-T BY 256 GIVING HL-U REMAINDER HL-X
        BigDecimal v145 = Cobol.divide(BigDecimal.valueOf(f15_HL_T), D256);
        if (!Cobol.isNan(v145)) f16_HL_U = Cobol.binary(v145, 18, true, false, true, CS);
        Cobol.store(f17_HL_X, Cobol.remainder(BigDecimal.valueOf(f15_HL_T), v145, D256, 0), false, CS);
        // MOVE HL-X TO HL-N
        Cobol.move(f17_HL_X, f22_HL_N, CS);
        // MOVE HL-LO TO HL-BUF(2:1)
        Cobol.move(f21_HL_LO, f13_HL_BUF.ref(2, Integer.valueOf(1)), CS);
        // MOVE HL-U TO HL-N
        Cobol.move(BigDecimal.valueOf(f16_HL_U), f22_HL_N, CS);
        // MOVE HL-LO TO HL-BUF(1:1)
        Cobol.move(f21_HL_LO, f13_HL_BUF.ref(1, Integer.valueOf(1)), CS);
        // MOVE HL-BUF(2:1) TO HL-OUT(1:1)
        Cobol.move(f13_HL_BUF.ref(2, Integer.valueOf(1)), f14_HL_OUT.ref(1, Integer.valueOf(1)), CS);
        // MOVE HL-BUF(3:1) TO HL-OUT(2:1)
        Cobol.move(f13_HL_BUF.ref(3, Integer.valueOf(1)), f14_HL_OUT.ref(2, Integer.valueOf(1)), CS);
        // MOVE HL-BUF(4:1) TO HL-OUT(3:1)
        Cobol.move(f13_HL_BUF.ref(4, Integer.valueOf(1)), f14_HL_OUT.ref(3, Integer.valueOf(1)), CS);
        // DIVIDE HL-R6 BY 65536 GIVING HL-RG REMAINDER HL-OF
        BigDecimal v146 = Cobol.divide(BigDecimal.valueOf(f7_HL_R6), D65536);
        if (!Cobol.isNan(v146)) f10_HL_RG = Cobol.binary(v146, 9, true, false, true, CS);
        Cobol.store(f11_HL_OF, Cobol.remainder(BigDecimal.valueOf(f7_HL_R6), v146, D65536, 0), false, CS);
        // EVALUATE HL-RG
        if ((f10_HL_RG == 1L)) {
            // IF HL-OF < 0 OR HL-OF > 63
            if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D63) > 0)) {
                // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
                String exit147 = task.abend("ASRA".strip());
                if (exit147 == null) throw abended();
                if (true) return GOTO | paragraph(exit147);
            } else {
                // MOVE HL-OUT(1:3) TO DFHCOMMAREA(HL-OF + 1:3)
                Cobol.move(f14_HL_OUT.ref(1, Integer.valueOf(3)), f85_DFHCOMMAREA.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(3)), CS);
            }
        } else if ((f10_HL_RG == 2L)) {
            // IF HL-OF < 0 OR HL-OF > 5
            if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D5) > 0)) {
                // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
                String exit148 = task.abend("ASRA".strip());
                if (exit148 == null) throw abended();
                if (true) return GOTO | paragraph(exit148);
            } else {
                // MOVE HL-OUT(1:3) TO USERID(HL-OF + 1:3)
                Cobol.move(f14_HL_OUT.ref(1, Integer.valueOf(3)), f26_USERID.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(3)), CS);
            }
        } else if ((f10_HL_RG == 3L)) {
            // IF HL-OF < 0 OR HL-OF > 5
            if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D5) > 0)) {
                // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
                String exit149 = task.abend("ASRA".strip());
                if (exit149 == null) throw abended();
                if (true) return GOTO | paragraph(exit149);
            } else {
                // MOVE HL-OUT(1:3) TO PASSWORD-HL(HL-OF + 1:3)
                Cobol.move(f14_HL_OUT.ref(1, Integer.valueOf(3)), f27_PASSWORD_HL.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(3)), CS);
            }
        } else if (true) {
            // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
            String exit150 = task.abend("ASRA".strip());
            if (exit150 == null) throw abended();
            if (true) return GOTO | paragraph(exit150);
        }
        // DIVIDE HL-R6 BY 65536 GIVING HL-RG REMAINDER HL-OF
        BigDecimal v151 = Cobol.divide(BigDecimal.valueOf(f7_HL_R6), D65536);
        if (!Cobol.isNan(v151)) f10_HL_RG = Cobol.binary(v151, 9, true, false, true, CS);
        Cobol.store(f11_HL_OF, Cobol.remainder(BigDecimal.valueOf(f7_HL_R6), v151, D65536, 0), false, CS);
        // EVALUATE HL-RG
        if ((f10_HL_RG == 1L)) {
            // IF HL-OF < 0 OR HL-OF > 63
            if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D63) > 0)) {
                // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
                String exit152 = task.abend("ASRA".strip());
                if (exit152 == null) throw abended();
                if (true) return GOTO | paragraph(exit152);
            } else {
                // MOVE DFHCOMMAREA(HL-OF + 1:1) TO HL-LO
                Cobol.move(f85_DFHCOMMAREA.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), f21_HL_LO, CS);
                // MOVE A-TO-E(HL-N + 1:1) TO DFHCOMMAREA(HL-OF + 1:1)
                Cobol.move(f68_A_TO_E.ref(Cobol.num(f22_HL_N, CS).add(D1).intValue(), Integer.valueOf(1)), f85_DFHCOMMAREA.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), CS);
                // MOVE DFHCOMMAREA(HL-OF + 2:1) TO HL-LO
                Cobol.move(f85_DFHCOMMAREA.ref(Cobol.num(f11_HL_OF, CS).add(D2).intValue(), Integer.valueOf(1)), f21_HL_LO, CS);
                // MOVE A-TO-E(HL-N + 1:1) TO DFHCOMMAREA(HL-OF + 2:1)
                Cobol.move(f68_A_TO_E.ref(Cobol.num(f22_HL_N, CS).add(D1).intValue(), Integer.valueOf(1)), f85_DFHCOMMAREA.ref(Cobol.num(f11_HL_OF, CS).add(D2).intValue(), Integer.valueOf(1)), CS);
                // MOVE DFHCOMMAREA(HL-OF + 3:1) TO HL-LO
                Cobol.move(f85_DFHCOMMAREA.ref(Cobol.num(f11_HL_OF, CS).add(D3).intValue(), Integer.valueOf(1)), f21_HL_LO, CS);
                // MOVE A-TO-E(HL-N + 1:1) TO DFHCOMMAREA(HL-OF + 3:1)
                Cobol.move(f68_A_TO_E.ref(Cobol.num(f22_HL_N, CS).add(D1).intValue(), Integer.valueOf(1)), f85_DFHCOMMAREA.ref(Cobol.num(f11_HL_OF, CS).add(D3).intValue(), Integer.valueOf(1)), CS);
            }
        } else if ((f10_HL_RG == 2L)) {
            // IF HL-OF < 0 OR HL-OF > 5
            if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D5) > 0)) {
                // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
                String exit153 = task.abend("ASRA".strip());
                if (exit153 == null) throw abended();
                if (true) return GOTO | paragraph(exit153);
            } else {
                // MOVE USERID(HL-OF + 1:1) TO HL-LO
                Cobol.move(f26_USERID.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), f21_HL_LO, CS);
                // MOVE A-TO-E(HL-N + 1:1) TO USERID(HL-OF + 1:1)
                Cobol.move(f68_A_TO_E.ref(Cobol.num(f22_HL_N, CS).add(D1).intValue(), Integer.valueOf(1)), f26_USERID.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), CS);
                // MOVE USERID(HL-OF + 2:1) TO HL-LO
                Cobol.move(f26_USERID.ref(Cobol.num(f11_HL_OF, CS).add(D2).intValue(), Integer.valueOf(1)), f21_HL_LO, CS);
                // MOVE A-TO-E(HL-N + 1:1) TO USERID(HL-OF + 2:1)
                Cobol.move(f68_A_TO_E.ref(Cobol.num(f22_HL_N, CS).add(D1).intValue(), Integer.valueOf(1)), f26_USERID.ref(Cobol.num(f11_HL_OF, CS).add(D2).intValue(), Integer.valueOf(1)), CS);
                // MOVE USERID(HL-OF + 3:1) TO HL-LO
                Cobol.move(f26_USERID.ref(Cobol.num(f11_HL_OF, CS).add(D3).intValue(), Integer.valueOf(1)), f21_HL_LO, CS);
                // MOVE A-TO-E(HL-N + 1:1) TO USERID(HL-OF + 3:1)
                Cobol.move(f68_A_TO_E.ref(Cobol.num(f22_HL_N, CS).add(D1).intValue(), Integer.valueOf(1)), f26_USERID.ref(Cobol.num(f11_HL_OF, CS).add(D3).intValue(), Integer.valueOf(1)), CS);
            }
        } else if ((f10_HL_RG == 3L)) {
            // IF HL-OF < 0 OR HL-OF > 5
            if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D5) > 0)) {
                // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
                String exit154 = task.abend("ASRA".strip());
                if (exit154 == null) throw abended();
                if (true) return GOTO | paragraph(exit154);
            } else {
                // MOVE PASSWORD-HL(HL-OF + 1:1) TO HL-LO
                Cobol.move(f27_PASSWORD_HL.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), f21_HL_LO, CS);
                // MOVE A-TO-E(HL-N + 1:1) TO PASSWORD-HL(HL-OF + 1:1)
                Cobol.move(f68_A_TO_E.ref(Cobol.num(f22_HL_N, CS).add(D1).intValue(), Integer.valueOf(1)), f27_PASSWORD_HL.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), CS);
                // MOVE PASSWORD-HL(HL-OF + 2:1) TO HL-LO
                Cobol.move(f27_PASSWORD_HL.ref(Cobol.num(f11_HL_OF, CS).add(D2).intValue(), Integer.valueOf(1)), f21_HL_LO, CS);
                // MOVE A-TO-E(HL-N + 1:1) TO PASSWORD-HL(HL-OF + 2:1)
                Cobol.move(f68_A_TO_E.ref(Cobol.num(f22_HL_N, CS).add(D1).intValue(), Integer.valueOf(1)), f27_PASSWORD_HL.ref(Cobol.num(f11_HL_OF, CS).add(D2).intValue(), Integer.valueOf(1)), CS);
                // MOVE PASSWORD-HL(HL-OF + 3:1) TO HL-LO
                Cobol.move(f27_PASSWORD_HL.ref(Cobol.num(f11_HL_OF, CS).add(D3).intValue(), Integer.valueOf(1)), f21_HL_LO, CS);
                // MOVE A-TO-E(HL-N + 1:1) TO PASSWORD-HL(HL-OF + 3:1)
                Cobol.move(f68_A_TO_E.ref(Cobol.num(f22_HL_N, CS).add(D1).intValue(), Integer.valueOf(1)), f27_PASSWORD_HL.ref(Cobol.num(f11_HL_OF, CS).add(D3).intValue(), Integer.valueOf(1)), CS);
            }
        } else if (true) {
            // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
            String exit155 = task.abend("ASRA".strip());
            if (exit155 == null) throw abended();
            if (true) return GOTO | paragraph(exit155);
        }
        // COMPUTE HL-R6 = FUNCTION MOD(HL-R6 + 3, 2147483648)
        BigDecimal v156 = Funcs.mod(Cobol.add(BigDecimal.valueOf(f7_HL_R6), DC_3), D2147483648);
        f7_HL_R6 = Cobol.binary(v156, 9, true, false, true, CS);
        // MOVE BAS-REG TO HL-R14
        f8_HL_R14 = Cobol.binary(BigDecimal.valueOf(f28_BAS_REG), 9, true, false, true, CS);
        // GO TO HL-RET-1 DEPENDING ON HL-R14
        switch (BigDecimal.valueOf(f8_HL_R14).intValue()) {
            case 1: return GOTO | 5;
            default: break;
        }
        // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
        String exit157 = task.abend("ASRA".strip());
        if (exit157 == null) throw abended();
        if (true) return GOTO | paragraph(exit157);
        return 18;
    }

    /** SY-1100. */
    private int p18() {
        // COMPUTE HL-T = FUNCTION MOD(HL-R4, 1048576) * 4096
        BigDecimal v158 = Cobol.multiply(Funcs.mod(BigDecimal.valueOf(f5_HL_R4), D1048576), DC_4096);
        f15_HL_T = Cobol.binary(v158, 18, true, false, true, CS);
        // COMPUTE HL-R4 = FUNCTION MOD(HL-T + 2147483648, 4294967296) - 2147483648
        BigDecimal v159 = Cobol.subtract(Funcs.mod(Cobol.add(BigDecimal.valueOf(f15_HL_T), DC_2147483648), D4294967296), DC_2147483648);
        f5_HL_R4 = Cobol.binary(v159, 9, true, false, true, CS);
        // COMPUTE HL-T = FUNCTION MOD(HL-R4, 4294967296)
        BigDecimal v160 = Funcs.mod(BigDecimal.valueOf(f5_HL_R4), D4294967296);
        f15_HL_T = Cobol.binary(v160, 18, true, false, true, CS);
        // DIVIDE HL-T BY 256 GIVING HL-U REMAINDER HL-X
        BigDecimal v161 = Cobol.divide(BigDecimal.valueOf(f15_HL_T), D256);
        if (!Cobol.isNan(v161)) f16_HL_U = Cobol.binary(v161, 18, true, false, true, CS);
        Cobol.store(f17_HL_X, Cobol.remainder(BigDecimal.valueOf(f15_HL_T), v161, D256, 0), false, CS);
        // MOVE HL-X TO HL-N
        Cobol.move(f17_HL_X, f22_HL_N, CS);
        // MOVE HL-LO TO HL-BUF(4:1)
        Cobol.move(f21_HL_LO, f13_HL_BUF.ref(4, Integer.valueOf(1)), CS);
        // DIVIDE HL-U BY 256 GIVING HL-T REMAINDER HL-X
        BigDecimal v162 = Cobol.divide(BigDecimal.valueOf(f16_HL_U), D256);
        if (!Cobol.isNan(v162)) f15_HL_T = Cobol.binary(v162, 18, true, false, true, CS);
        Cobol.store(f17_HL_X, Cobol.remainder(BigDecimal.valueOf(f16_HL_U), v162, D256, 0), false, CS);
        // MOVE HL-X TO HL-N
        Cobol.move(f17_HL_X, f22_HL_N, CS);
        // MOVE HL-LO TO HL-BUF(3:1)
        Cobol.move(f21_HL_LO, f13_HL_BUF.ref(3, Integer.valueOf(1)), CS);
        // DIVIDE HL-T BY 256 GIVING HL-U REMAINDER HL-X
        BigDecimal v163 = Cobol.divide(BigDecimal.valueOf(f15_HL_T), D256);
        if (!Cobol.isNan(v163)) f16_HL_U = Cobol.binary(v163, 18, true, false, true, CS);
        Cobol.store(f17_HL_X, Cobol.remainder(BigDecimal.valueOf(f15_HL_T), v163, D256, 0), false, CS);
        // MOVE HL-X TO HL-N
        Cobol.move(f17_HL_X, f22_HL_N, CS);
        // MOVE HL-LO TO HL-BUF(2:1)
        Cobol.move(f21_HL_LO, f13_HL_BUF.ref(2, Integer.valueOf(1)), CS);
        // MOVE HL-U TO HL-N
        Cobol.move(BigDecimal.valueOf(f16_HL_U), f22_HL_N, CS);
        // MOVE HL-LO TO HL-BUF(1:1)
        Cobol.move(f21_HL_LO, f13_HL_BUF.ref(1, Integer.valueOf(1)), CS);
        // MOVE HL-BUF(2:1) TO HL-OUT(1:1)
        Cobol.move(f13_HL_BUF.ref(2, Integer.valueOf(1)), f14_HL_OUT.ref(1, Integer.valueOf(1)), CS);
        // DIVIDE HL-R6 BY 65536 GIVING HL-RG REMAINDER HL-OF
        BigDecimal v164 = Cobol.divide(BigDecimal.valueOf(f7_HL_R6), D65536);
        if (!Cobol.isNan(v164)) f10_HL_RG = Cobol.binary(v164, 9, true, false, true, CS);
        Cobol.store(f11_HL_OF, Cobol.remainder(BigDecimal.valueOf(f7_HL_R6), v164, D65536, 0), false, CS);
        // EVALUATE HL-RG
        if ((f10_HL_RG == 1L)) {
            // IF HL-OF < 0 OR HL-OF > 65
            if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D65) > 0)) {
                // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
                String exit165 = task.abend("ASRA".strip());
                if (exit165 == null) throw abended();
                if (true) return GOTO | paragraph(exit165);
            } else {
                // MOVE HL-OUT(1:1) TO DFHCOMMAREA(HL-OF + 1:1)
                Cobol.move(f14_HL_OUT.ref(1, Integer.valueOf(1)), f85_DFHCOMMAREA.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), CS);
            }
        } else if ((f10_HL_RG == 2L)) {
            // IF HL-OF < 0 OR HL-OF > 7
            if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D7) > 0)) {
                // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
                String exit166 = task.abend("ASRA".strip());
                if (exit166 == null) throw abended();
                if (true) return GOTO | paragraph(exit166);
            } else {
                // MOVE HL-OUT(1:1) TO USERID(HL-OF + 1:1)
                Cobol.move(f14_HL_OUT.ref(1, Integer.valueOf(1)), f26_USERID.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), CS);
            }
        } else if ((f10_HL_RG == 3L)) {
            // IF HL-OF < 0 OR HL-OF > 7
            if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D7) > 0)) {
                // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
                String exit167 = task.abend("ASRA".strip());
                if (exit167 == null) throw abended();
                if (true) return GOTO | paragraph(exit167);
            } else {
                // MOVE HL-OUT(1:1) TO PASSWORD-HL(HL-OF + 1:1)
                Cobol.move(f14_HL_OUT.ref(1, Integer.valueOf(1)), f27_PASSWORD_HL.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), CS);
            }
        } else if (true) {
            // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
            String exit168 = task.abend("ASRA".strip());
            if (exit168 == null) throw abended();
            if (true) return GOTO | paragraph(exit168);
        }
        // DIVIDE HL-R6 BY 65536 GIVING HL-RG REMAINDER HL-OF
        BigDecimal v169 = Cobol.divide(BigDecimal.valueOf(f7_HL_R6), D65536);
        if (!Cobol.isNan(v169)) f10_HL_RG = Cobol.binary(v169, 9, true, false, true, CS);
        Cobol.store(f11_HL_OF, Cobol.remainder(BigDecimal.valueOf(f7_HL_R6), v169, D65536, 0), false, CS);
        // EVALUATE HL-RG
        if ((f10_HL_RG == 1L)) {
            // IF HL-OF < 0 OR HL-OF > 63
            if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D63) > 0)) {
                // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
                String exit170 = task.abend("ASRA".strip());
                if (exit170 == null) throw abended();
                if (true) return GOTO | paragraph(exit170);
            } else {
                // MOVE DFHCOMMAREA(HL-OF + 1:1) TO HL-LO
                Cobol.move(f85_DFHCOMMAREA.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), f21_HL_LO, CS);
                // MOVE A-TO-E(HL-N + 1:1) TO DFHCOMMAREA(HL-OF + 1:1)
                Cobol.move(f68_A_TO_E.ref(Cobol.num(f22_HL_N, CS).add(D1).intValue(), Integer.valueOf(1)), f85_DFHCOMMAREA.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), CS);
                // MOVE DFHCOMMAREA(HL-OF + 2:1) TO HL-LO
                Cobol.move(f85_DFHCOMMAREA.ref(Cobol.num(f11_HL_OF, CS).add(D2).intValue(), Integer.valueOf(1)), f21_HL_LO, CS);
                // MOVE A-TO-E(HL-N + 1:1) TO DFHCOMMAREA(HL-OF + 2:1)
                Cobol.move(f68_A_TO_E.ref(Cobol.num(f22_HL_N, CS).add(D1).intValue(), Integer.valueOf(1)), f85_DFHCOMMAREA.ref(Cobol.num(f11_HL_OF, CS).add(D2).intValue(), Integer.valueOf(1)), CS);
                // MOVE DFHCOMMAREA(HL-OF + 3:1) TO HL-LO
                Cobol.move(f85_DFHCOMMAREA.ref(Cobol.num(f11_HL_OF, CS).add(D3).intValue(), Integer.valueOf(1)), f21_HL_LO, CS);
                // MOVE A-TO-E(HL-N + 1:1) TO DFHCOMMAREA(HL-OF + 3:1)
                Cobol.move(f68_A_TO_E.ref(Cobol.num(f22_HL_N, CS).add(D1).intValue(), Integer.valueOf(1)), f85_DFHCOMMAREA.ref(Cobol.num(f11_HL_OF, CS).add(D3).intValue(), Integer.valueOf(1)), CS);
            }
        } else if ((f10_HL_RG == 2L)) {
            // IF HL-OF < 0 OR HL-OF > 5
            if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D5) > 0)) {
                // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
                String exit171 = task.abend("ASRA".strip());
                if (exit171 == null) throw abended();
                if (true) return GOTO | paragraph(exit171);
            } else {
                // MOVE USERID(HL-OF + 1:1) TO HL-LO
                Cobol.move(f26_USERID.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), f21_HL_LO, CS);
                // MOVE A-TO-E(HL-N + 1:1) TO USERID(HL-OF + 1:1)
                Cobol.move(f68_A_TO_E.ref(Cobol.num(f22_HL_N, CS).add(D1).intValue(), Integer.valueOf(1)), f26_USERID.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), CS);
                // MOVE USERID(HL-OF + 2:1) TO HL-LO
                Cobol.move(f26_USERID.ref(Cobol.num(f11_HL_OF, CS).add(D2).intValue(), Integer.valueOf(1)), f21_HL_LO, CS);
                // MOVE A-TO-E(HL-N + 1:1) TO USERID(HL-OF + 2:1)
                Cobol.move(f68_A_TO_E.ref(Cobol.num(f22_HL_N, CS).add(D1).intValue(), Integer.valueOf(1)), f26_USERID.ref(Cobol.num(f11_HL_OF, CS).add(D2).intValue(), Integer.valueOf(1)), CS);
                // MOVE USERID(HL-OF + 3:1) TO HL-LO
                Cobol.move(f26_USERID.ref(Cobol.num(f11_HL_OF, CS).add(D3).intValue(), Integer.valueOf(1)), f21_HL_LO, CS);
                // MOVE A-TO-E(HL-N + 1:1) TO USERID(HL-OF + 3:1)
                Cobol.move(f68_A_TO_E.ref(Cobol.num(f22_HL_N, CS).add(D1).intValue(), Integer.valueOf(1)), f26_USERID.ref(Cobol.num(f11_HL_OF, CS).add(D3).intValue(), Integer.valueOf(1)), CS);
            }
        } else if ((f10_HL_RG == 3L)) {
            // IF HL-OF < 0 OR HL-OF > 5
            if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D5) > 0)) {
                // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
                String exit172 = task.abend("ASRA".strip());
                if (exit172 == null) throw abended();
                if (true) return GOTO | paragraph(exit172);
            } else {
                // MOVE PASSWORD-HL(HL-OF + 1:1) TO HL-LO
                Cobol.move(f27_PASSWORD_HL.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), f21_HL_LO, CS);
                // MOVE A-TO-E(HL-N + 1:1) TO PASSWORD-HL(HL-OF + 1:1)
                Cobol.move(f68_A_TO_E.ref(Cobol.num(f22_HL_N, CS).add(D1).intValue(), Integer.valueOf(1)), f27_PASSWORD_HL.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), CS);
                // MOVE PASSWORD-HL(HL-OF + 2:1) TO HL-LO
                Cobol.move(f27_PASSWORD_HL.ref(Cobol.num(f11_HL_OF, CS).add(D2).intValue(), Integer.valueOf(1)), f21_HL_LO, CS);
                // MOVE A-TO-E(HL-N + 1:1) TO PASSWORD-HL(HL-OF + 2:1)
                Cobol.move(f68_A_TO_E.ref(Cobol.num(f22_HL_N, CS).add(D1).intValue(), Integer.valueOf(1)), f27_PASSWORD_HL.ref(Cobol.num(f11_HL_OF, CS).add(D2).intValue(), Integer.valueOf(1)), CS);
                // MOVE PASSWORD-HL(HL-OF + 3:1) TO HL-LO
                Cobol.move(f27_PASSWORD_HL.ref(Cobol.num(f11_HL_OF, CS).add(D3).intValue(), Integer.valueOf(1)), f21_HL_LO, CS);
                // MOVE A-TO-E(HL-N + 1:1) TO PASSWORD-HL(HL-OF + 3:1)
                Cobol.move(f68_A_TO_E.ref(Cobol.num(f22_HL_N, CS).add(D1).intValue(), Integer.valueOf(1)), f27_PASSWORD_HL.ref(Cobol.num(f11_HL_OF, CS).add(D3).intValue(), Integer.valueOf(1)), CS);
            }
        } else if (true) {
            // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
            String exit173 = task.abend("ASRA".strip());
            if (exit173 == null) throw abended();
            if (true) return GOTO | paragraph(exit173);
        }
        // MOVE 1 TO HL-R2
        f3_HL_R2 = 1L;
        // MOVE BAS-REG TO HL-R14
        f8_HL_R14 = Cobol.binary(BigDecimal.valueOf(f28_BAS_REG), 9, true, false, true, CS);
        // GO TO HL-RET-1 DEPENDING ON HL-R14
        switch (BigDecimal.valueOf(f8_HL_R14).intValue()) {
            case 1: return GOTO | 5;
            default: break;
        }
        // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
        String exit174 = task.abend("ASRA".strip());
        if (exit174 == null) throw abended();
        if (true) return GOTO | paragraph(exit174);
        return 19;
    }

    /** SY-1200. */
    private int p19() {
        // COMPUTE HL-T = FUNCTION MOD(HL-R4, 67108864) * 64
        BigDecimal v175 = Cobol.multiply(Funcs.mod(BigDecimal.valueOf(f5_HL_R4), D67108864), DC_64);
        f15_HL_T = Cobol.binary(v175, 18, true, false, true, CS);
        // COMPUTE HL-R4 = FUNCTION MOD(HL-T + 2147483648, 4294967296) - 2147483648
        BigDecimal v176 = Cobol.subtract(Funcs.mod(Cobol.add(BigDecimal.valueOf(f15_HL_T), DC_2147483648), D4294967296), DC_2147483648);
        f5_HL_R4 = Cobol.binary(v176, 9, true, false, true, CS);
        // COMPUTE HL-T = FUNCTION MOD(HL-R4, 4294967296)
        BigDecimal v177 = Funcs.mod(BigDecimal.valueOf(f5_HL_R4), D4294967296);
        f15_HL_T = Cobol.binary(v177, 18, true, false, true, CS);
        // DIVIDE HL-T BY 256 GIVING HL-U REMAINDER HL-X
        BigDecimal v178 = Cobol.divide(BigDecimal.valueOf(f15_HL_T), D256);
        if (!Cobol.isNan(v178)) f16_HL_U = Cobol.binary(v178, 18, true, false, true, CS);
        Cobol.store(f17_HL_X, Cobol.remainder(BigDecimal.valueOf(f15_HL_T), v178, D256, 0), false, CS);
        // MOVE HL-X TO HL-N
        Cobol.move(f17_HL_X, f22_HL_N, CS);
        // MOVE HL-LO TO HL-BUF(4:1)
        Cobol.move(f21_HL_LO, f13_HL_BUF.ref(4, Integer.valueOf(1)), CS);
        // DIVIDE HL-U BY 256 GIVING HL-T REMAINDER HL-X
        BigDecimal v179 = Cobol.divide(BigDecimal.valueOf(f16_HL_U), D256);
        if (!Cobol.isNan(v179)) f15_HL_T = Cobol.binary(v179, 18, true, false, true, CS);
        Cobol.store(f17_HL_X, Cobol.remainder(BigDecimal.valueOf(f16_HL_U), v179, D256, 0), false, CS);
        // MOVE HL-X TO HL-N
        Cobol.move(f17_HL_X, f22_HL_N, CS);
        // MOVE HL-LO TO HL-BUF(3:1)
        Cobol.move(f21_HL_LO, f13_HL_BUF.ref(3, Integer.valueOf(1)), CS);
        // DIVIDE HL-T BY 256 GIVING HL-U REMAINDER HL-X
        BigDecimal v180 = Cobol.divide(BigDecimal.valueOf(f15_HL_T), D256);
        if (!Cobol.isNan(v180)) f16_HL_U = Cobol.binary(v180, 18, true, false, true, CS);
        Cobol.store(f17_HL_X, Cobol.remainder(BigDecimal.valueOf(f15_HL_T), v180, D256, 0), false, CS);
        // MOVE HL-X TO HL-N
        Cobol.move(f17_HL_X, f22_HL_N, CS);
        // MOVE HL-LO TO HL-BUF(2:1)
        Cobol.move(f21_HL_LO, f13_HL_BUF.ref(2, Integer.valueOf(1)), CS);
        // MOVE HL-U TO HL-N
        Cobol.move(BigDecimal.valueOf(f16_HL_U), f22_HL_N, CS);
        // MOVE HL-LO TO HL-BUF(1:1)
        Cobol.move(f21_HL_LO, f13_HL_BUF.ref(1, Integer.valueOf(1)), CS);
        // MOVE HL-BUF(2:1) TO HL-OUT(1:1)
        Cobol.move(f13_HL_BUF.ref(2, Integer.valueOf(1)), f14_HL_OUT.ref(1, Integer.valueOf(1)), CS);
        // MOVE HL-BUF(3:1) TO HL-OUT(2:1)
        Cobol.move(f13_HL_BUF.ref(3, Integer.valueOf(1)), f14_HL_OUT.ref(2, Integer.valueOf(1)), CS);
        // DIVIDE HL-R6 BY 65536 GIVING HL-RG REMAINDER HL-OF
        BigDecimal v181 = Cobol.divide(BigDecimal.valueOf(f7_HL_R6), D65536);
        if (!Cobol.isNan(v181)) f10_HL_RG = Cobol.binary(v181, 9, true, false, true, CS);
        Cobol.store(f11_HL_OF, Cobol.remainder(BigDecimal.valueOf(f7_HL_R6), v181, D65536, 0), false, CS);
        // EVALUATE HL-RG
        if ((f10_HL_RG == 1L)) {
            // IF HL-OF < 0 OR HL-OF > 64
            if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D64) > 0)) {
                // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
                String exit182 = task.abend("ASRA".strip());
                if (exit182 == null) throw abended();
                if (true) return GOTO | paragraph(exit182);
            } else {
                // MOVE HL-OUT(1:2) TO DFHCOMMAREA(HL-OF + 1:2)
                Cobol.move(f14_HL_OUT.ref(1, Integer.valueOf(2)), f85_DFHCOMMAREA.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(2)), CS);
            }
        } else if ((f10_HL_RG == 2L)) {
            // IF HL-OF < 0 OR HL-OF > 6
            if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D6) > 0)) {
                // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
                String exit183 = task.abend("ASRA".strip());
                if (exit183 == null) throw abended();
                if (true) return GOTO | paragraph(exit183);
            } else {
                // MOVE HL-OUT(1:2) TO USERID(HL-OF + 1:2)
                Cobol.move(f14_HL_OUT.ref(1, Integer.valueOf(2)), f26_USERID.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(2)), CS);
            }
        } else if ((f10_HL_RG == 3L)) {
            // IF HL-OF < 0 OR HL-OF > 6
            if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D6) > 0)) {
                // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
                String exit184 = task.abend("ASRA".strip());
                if (exit184 == null) throw abended();
                if (true) return GOTO | paragraph(exit184);
            } else {
                // MOVE HL-OUT(1:2) TO PASSWORD-HL(HL-OF + 1:2)
                Cobol.move(f14_HL_OUT.ref(1, Integer.valueOf(2)), f27_PASSWORD_HL.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(2)), CS);
            }
        } else if (true) {
            // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
            String exit185 = task.abend("ASRA".strip());
            if (exit185 == null) throw abended();
            if (true) return GOTO | paragraph(exit185);
        }
        // DIVIDE HL-R6 BY 65536 GIVING HL-RG REMAINDER HL-OF
        BigDecimal v186 = Cobol.divide(BigDecimal.valueOf(f7_HL_R6), D65536);
        if (!Cobol.isNan(v186)) f10_HL_RG = Cobol.binary(v186, 9, true, false, true, CS);
        Cobol.store(f11_HL_OF, Cobol.remainder(BigDecimal.valueOf(f7_HL_R6), v186, D65536, 0), false, CS);
        // EVALUATE HL-RG
        if ((f10_HL_RG == 1L)) {
            // IF HL-OF < 0 OR HL-OF > 63
            if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D63) > 0)) {
                // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
                String exit187 = task.abend("ASRA".strip());
                if (exit187 == null) throw abended();
                if (true) return GOTO | paragraph(exit187);
            } else {
                // MOVE DFHCOMMAREA(HL-OF + 1:1) TO HL-LO
                Cobol.move(f85_DFHCOMMAREA.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), f21_HL_LO, CS);
                // MOVE A-TO-E(HL-N + 1:1) TO DFHCOMMAREA(HL-OF + 1:1)
                Cobol.move(f68_A_TO_E.ref(Cobol.num(f22_HL_N, CS).add(D1).intValue(), Integer.valueOf(1)), f85_DFHCOMMAREA.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), CS);
                // MOVE DFHCOMMAREA(HL-OF + 2:1) TO HL-LO
                Cobol.move(f85_DFHCOMMAREA.ref(Cobol.num(f11_HL_OF, CS).add(D2).intValue(), Integer.valueOf(1)), f21_HL_LO, CS);
                // MOVE A-TO-E(HL-N + 1:1) TO DFHCOMMAREA(HL-OF + 2:1)
                Cobol.move(f68_A_TO_E.ref(Cobol.num(f22_HL_N, CS).add(D1).intValue(), Integer.valueOf(1)), f85_DFHCOMMAREA.ref(Cobol.num(f11_HL_OF, CS).add(D2).intValue(), Integer.valueOf(1)), CS);
                // MOVE DFHCOMMAREA(HL-OF + 3:1) TO HL-LO
                Cobol.move(f85_DFHCOMMAREA.ref(Cobol.num(f11_HL_OF, CS).add(D3).intValue(), Integer.valueOf(1)), f21_HL_LO, CS);
                // MOVE A-TO-E(HL-N + 1:1) TO DFHCOMMAREA(HL-OF + 3:1)
                Cobol.move(f68_A_TO_E.ref(Cobol.num(f22_HL_N, CS).add(D1).intValue(), Integer.valueOf(1)), f85_DFHCOMMAREA.ref(Cobol.num(f11_HL_OF, CS).add(D3).intValue(), Integer.valueOf(1)), CS);
            }
        } else if ((f10_HL_RG == 2L)) {
            // IF HL-OF < 0 OR HL-OF > 5
            if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D5) > 0)) {
                // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
                String exit188 = task.abend("ASRA".strip());
                if (exit188 == null) throw abended();
                if (true) return GOTO | paragraph(exit188);
            } else {
                // MOVE USERID(HL-OF + 1:1) TO HL-LO
                Cobol.move(f26_USERID.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), f21_HL_LO, CS);
                // MOVE A-TO-E(HL-N + 1:1) TO USERID(HL-OF + 1:1)
                Cobol.move(f68_A_TO_E.ref(Cobol.num(f22_HL_N, CS).add(D1).intValue(), Integer.valueOf(1)), f26_USERID.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), CS);
                // MOVE USERID(HL-OF + 2:1) TO HL-LO
                Cobol.move(f26_USERID.ref(Cobol.num(f11_HL_OF, CS).add(D2).intValue(), Integer.valueOf(1)), f21_HL_LO, CS);
                // MOVE A-TO-E(HL-N + 1:1) TO USERID(HL-OF + 2:1)
                Cobol.move(f68_A_TO_E.ref(Cobol.num(f22_HL_N, CS).add(D1).intValue(), Integer.valueOf(1)), f26_USERID.ref(Cobol.num(f11_HL_OF, CS).add(D2).intValue(), Integer.valueOf(1)), CS);
                // MOVE USERID(HL-OF + 3:1) TO HL-LO
                Cobol.move(f26_USERID.ref(Cobol.num(f11_HL_OF, CS).add(D3).intValue(), Integer.valueOf(1)), f21_HL_LO, CS);
                // MOVE A-TO-E(HL-N + 1:1) TO USERID(HL-OF + 3:1)
                Cobol.move(f68_A_TO_E.ref(Cobol.num(f22_HL_N, CS).add(D1).intValue(), Integer.valueOf(1)), f26_USERID.ref(Cobol.num(f11_HL_OF, CS).add(D3).intValue(), Integer.valueOf(1)), CS);
            }
        } else if ((f10_HL_RG == 3L)) {
            // IF HL-OF < 0 OR HL-OF > 5
            if ((Cobol.num(f11_HL_OF, CS).compareTo(D0) < 0 || Cobol.num(f11_HL_OF, CS).compareTo(D5) > 0)) {
                // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
                String exit189 = task.abend("ASRA".strip());
                if (exit189 == null) throw abended();
                if (true) return GOTO | paragraph(exit189);
            } else {
                // MOVE PASSWORD-HL(HL-OF + 1:1) TO HL-LO
                Cobol.move(f27_PASSWORD_HL.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), f21_HL_LO, CS);
                // MOVE A-TO-E(HL-N + 1:1) TO PASSWORD-HL(HL-OF + 1:1)
                Cobol.move(f68_A_TO_E.ref(Cobol.num(f22_HL_N, CS).add(D1).intValue(), Integer.valueOf(1)), f27_PASSWORD_HL.ref(Cobol.num(f11_HL_OF, CS).add(D1).intValue(), Integer.valueOf(1)), CS);
                // MOVE PASSWORD-HL(HL-OF + 2:1) TO HL-LO
                Cobol.move(f27_PASSWORD_HL.ref(Cobol.num(f11_HL_OF, CS).add(D2).intValue(), Integer.valueOf(1)), f21_HL_LO, CS);
                // MOVE A-TO-E(HL-N + 1:1) TO PASSWORD-HL(HL-OF + 2:1)
                Cobol.move(f68_A_TO_E.ref(Cobol.num(f22_HL_N, CS).add(D1).intValue(), Integer.valueOf(1)), f27_PASSWORD_HL.ref(Cobol.num(f11_HL_OF, CS).add(D2).intValue(), Integer.valueOf(1)), CS);
                // MOVE PASSWORD-HL(HL-OF + 3:1) TO HL-LO
                Cobol.move(f27_PASSWORD_HL.ref(Cobol.num(f11_HL_OF, CS).add(D3).intValue(), Integer.valueOf(1)), f21_HL_LO, CS);
                // MOVE A-TO-E(HL-N + 1:1) TO PASSWORD-HL(HL-OF + 3:1)
                Cobol.move(f68_A_TO_E.ref(Cobol.num(f22_HL_N, CS).add(D1).intValue(), Integer.valueOf(1)), f27_PASSWORD_HL.ref(Cobol.num(f11_HL_OF, CS).add(D3).intValue(), Integer.valueOf(1)), CS);
            }
        } else if (true) {
            // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
            String exit190 = task.abend("ASRA".strip());
            if (exit190 == null) throw abended();
            if (true) return GOTO | paragraph(exit190);
        }
        // MOVE 1 TO HL-R2
        f3_HL_R2 = 1L;
        // MOVE BAS-REG TO HL-R14
        f8_HL_R14 = Cobol.binary(BigDecimal.valueOf(f28_BAS_REG), 9, true, false, true, CS);
        // GO TO HL-RET-1 DEPENDING ON HL-R14
        switch (BigDecimal.valueOf(f8_HL_R14).intValue()) {
            case 1: return GOTO | 5;
            default: break;
        }
        // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
        String exit191 = task.abend("ASRA".strip());
        if (exit191 == null) throw abended();
        if (true) return GOTO | paragraph(exit191);
        return 20;
    }

    /** RC-0008. */
    private int p20() {
        // MOVE '08' TO CA-RC
        Cobol.move("08", f86_CA_RC, CS);
        // MOVE LOW-VALUES TO PASSWORD-HL
        Cobol.moveFigurative(Figurative.LOW_VALUES, f27_PASSWORD_HL, CS);
        // MOVE 2 TO HL-R14
        f8_HL_R14 = 2L;
        // GO TO SY-9000
        if (true) return GOTO | 23;
        return 21;
    }

    /** HL-RET-2. */
    private int p21() {
        // GO TO SY-0900
        if (true) return GOTO | 11;
        return 22;
    }

    /** RC-0012. */
    private int p22() {
        // MOVE '12' TO CA-RC
        Cobol.move("12", f86_CA_RC, CS);
        // GO TO SY-0900
        if (true) return GOTO | 11;
        return 23;
    }

    /** SY-9000. */
    private int p23() {
        // MOVE HL-R14 TO BAS-REG
        f28_BAS_REG = Cobol.binary(BigDecimal.valueOf(f8_HL_R14), 9, true, false, true, CS);
        // MOVE MSG-TEXT(1:68) TO TD-DATA
        pack_f31_TD_DATA();
        Cobol.move(f45_MSG_TEXT.ref(1, Integer.valueOf(68)), f31_TD_DATA, CS);
        unpack_f31_TD_DATA();
        // MOVE EIBTRNID TO TD-TRAN
        f36_TD_TRAN = Cobol.moveText(f96_EIBTRNID, 4, CS);
        // MOVE USERID TO TD-UID
        f39_TD_UID = Cobol.moveText(f26_USERID, 8, CS);
        // MOVE PASSWORD-HL TO TD-PW
        f41_TD_PW = Cobol.moveText(f27_PASSWORD_HL, 8, CS);
        // EXEC CICS ASKTIME ABSTIME(ABSTIME) NOHANDLE END-EXEC
        Cobol.store(f23_ABSTIME, BigDecimal.valueOf(task.asktime()), false, CS);
        // EXEC CICS FORMATTIME ABSTIME(ABSTIME) YYYYMMDD(TD-DATE) TIME(TD-TIME) DATESEP('/') TIMESEP(':') NOHANDLE END-EXEC
        Cobol.move(CicsTask.formatDate(Cobol.num(f23_ABSTIME, CS).longValue(), "YYYYMMDD", "/"), f32_TD_DATE, CS);
        Cobol.move(CicsTask.formatTime(Cobol.num(f23_ABSTIME, CS).longValue(), ":"), f34_TD_TIME, CS);
        // MOVE 68 TO HL-R1
        f2_HL_R1 = 68L;
        // COMPUTE TD-LEN = FUNCTION MOD(HL-R1 + 32768, 65536) - 32768
        BigDecimal v192 = Cobol.subtract(Funcs.mod(Cobol.add(BigDecimal.valueOf(f2_HL_R1), DC_32768), D65536), DC_32768);
        f30_TD_LEN = Cobol.binary(v192, 4, true, false, true, CS);
        // MOVE HL-R1 TO WTO-LEN
        f29_WTO_LEN = Cobol.binary(BigDecimal.valueOf(f2_HL_R1), 9, true, false, true, CS);
        // EXEC CICS WRITEQ TD QUEUE('@tdq@') FROM(TD-DATA) LENGTH(TD-LEN) NOHANDLE END-EXEC
        pack_f31_TD_DATA();
        int resp193 = task.writeqTd("@tdq@".strip(), new String(DetCics.padded(f31_TD_DATA, BigDecimal.valueOf(f30_TD_LEN).intValue(), "WRITEQ TD", CS), CS));
        Cobol.store(f122_EIBRESP, BigDecimal.valueOf(resp193), false, CS);
        Cobol.store(f123_EIBRESP2, BigDecimal.valueOf(0), false, CS);
        // GO TO SY-9100
        if (true) return GOTO | 24;
        // EXEC CICS WRITE OPERATOR TEXT(TD-DATA) TEXTLENGTH(WTO-LEN) ROUTECODES(WTO-RC) NUMROUTES(WTO-RC-L) EVENTUAL NOHANDLE END-EXEC
        pack_f31_TD_DATA();
        int[] wto194 = task.writeOperator(Cobol.text(f31_TD_DATA, CS), Integer.valueOf(BigDecimal.valueOf(f29_WTO_LEN).intValue()), Cobol.text(f50_WTO_RC, CS), Integer.valueOf(BigDecimal.valueOf(f49_WTO_RC_L).intValue()));
        Cobol.store(f122_EIBRESP, BigDecimal.valueOf(wto194[0]), false, CS);
        Cobol.store(f123_EIBRESP2, BigDecimal.valueOf(wto194[1]), false, CS);
        return 24;
    }

    /** SY-9100. */
    private int p24() {
        // MOVE BAS-REG TO HL-R14
        f8_HL_R14 = Cobol.binary(BigDecimal.valueOf(f28_BAS_REG), 9, true, false, true, CS);
        // GO TO HL-RET-1 HL-RET-2 DEPENDING ON HL-R14
        switch (BigDecimal.valueOf(f8_HL_R14).intValue()) {
            case 1: return GOTO | 5;
            case 2: return GOTO | 21;
            default: break;
        }
        // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
        String exit195 = task.abend("ASRA".strip());
        if (exit195 == null) throw abended();
        if (true) return GOTO | paragraph(exit195);
        return 25;
    }

}
