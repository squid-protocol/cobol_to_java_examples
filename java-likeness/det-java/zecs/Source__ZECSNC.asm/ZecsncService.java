// gitgalaxy-det-port: COBOL ZECSNC (ZECSNC.asm), translated by rule, statement for statement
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
 * ZECSNC: a deterministic port (gitgalaxy/tools/cobol_to_java/det). Storage is the program's own bytes;
 * each statement is the runtime's (cobolrt) rule for it; untranslated statements throw Hole.
 * Statements: 54, translated 54, holes 0.
 */
@Service
public class ZecsncService extends DetProgram implements ZecsncServicePort {

    private static final Charset CS = Cobol.recordCharset(CobolRecords.charset());
    public static final String COBOLRT_VERSION = "0.1.0";
    public static final CobolProfile PROFILE = new CobolProfile(CobolProfile.TruncMode.STD, CobolProfile.NumprocMode.NOPFD, CobolProfile.ArithMode.COMPAT, true, false, false, "IBM037", CobolProfile.ZonedataMode.PFD);
    private static final BigDecimal D0 = new BigDecimal("0");
    private static final BigDecimal D65536 = new BigDecimal("65536");
    private final Cobol.Dc DC_32768 = new Cobol.Dc("32768");

    private static final byte[] IMAGE_s_HL_REGISTERS = Base64.getDecoder().decode(String.join("",
            "AAAAAAAAAAA="));
    private static final byte[] IMAGE_s_ABSTIME = Base64.getDecoder().decode(String.join("",
            "AAAAAAAAAAw="));
    private static final byte[] IMAGE_s_APPLID = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICA="));
    private static final byte[] IMAGE_s_SYSID = Base64.getDecoder().decode(String.join("",
            "ICAgIA=="));
    private static final byte[] IMAGE_s_STCODE = Base64.getDecoder().decode(String.join("",
            "ICA="));
    private static final byte[] IMAGE_s_Z_EXP = Base64.getDecoder().decode(String.join("",
            "ICAgIA=="));
    private static final byte[] IMAGE_s_Z_NC = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_TC_DATA = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAg"));
    private static final byte[] IMAGE_s_TD_DATA = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_ER_DATA = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_C_VAL = Base64.getDecoder().decode(String.join("",
            "AAAAAAAAAAE="));
    private static final byte[] IMAGE_s_C_MIN = Base64.getDecoder().decode(String.join("",
            "AAAAAAAAAAE="));
    private static final byte[] IMAGE_s_C_MAX = Base64.getDecoder().decode(String.join("",
            "AAAAAP////8="));
    private static final byte[] IMAGE_s_MSG_0010 = Base64.getDecoder().decode(String.join("",
            "SW52YWxpZCBmb3JtYXQuICBNdXN0IGJlIFRSQU4seHh4eCB3aGVyZSB4eHh4IGlzIHRoZSB6RUNTICAgVHJhbnNhY3Rpb24gSUQ="));
    private static final byte[] IMAGE_s_MSG_0020 = Base64.getDecoder().decode(String.join("",
            "eHh4eF9aRUNTICAgYWxyZWFkeSBkZWZpbmVkLiAgWW91IG1pZ2h0IHdhbnQgdG8gY29uc2lkZXIgY2hlY2tpbmcgREZITkMqICA="));
    private static final byte[] IMAGE_s_MSG_TEXT = Base64.getDecoder().decode(String.join("",
            "WVlZWS9NTS9ERCBISDpNTTpTUyB0dHR0X1pFQ1MgICAtIHpFQ1MgICBOYW1lZCBDb3VudGVyIGNyZWF0ZWQgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_WTO_RC = Base64.getDecoder().decode(String.join("",
            "ARE="));
    private static final byte[] IMAGE_s_DFHCOMMAREA = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAAAAAAAA=="));
    private static final byte[] IMAGE_s_DFHEIBLK = Base64.getDecoder().decode(String.join("",
            "AAAADAAAAAwgICAgAAAADCAgICAAAAAAAAAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgIAAAAAAAAAAAIA=="));
    private static final byte[] IMAGE_s_GG_RETURN_CODE = Base64.getDecoder().decode(String.join("",
            "AAA="));
    private final Storage s_HL_REGISTERS = new Storage(IMAGE_s_HL_REGISTERS.length);
    private final Storage s_ABSTIME = new Storage(IMAGE_s_ABSTIME.length);
    private final Storage s_APPLID = new Storage(IMAGE_s_APPLID.length);
    private final Storage s_SYSID = new Storage(IMAGE_s_SYSID.length);
    private final Storage s_STCODE = new Storage(IMAGE_s_STCODE.length);
    private final Storage s_Z_EXP = new Storage(IMAGE_s_Z_EXP.length);
    private final Storage s_Z_NC = new Storage(IMAGE_s_Z_NC.length);
    private final Storage s_TC_DATA = new Storage(IMAGE_s_TC_DATA.length);
    private final Storage s_TD_DATA = new Storage(IMAGE_s_TD_DATA.length);
    private final Storage s_ER_DATA = new Storage(IMAGE_s_ER_DATA.length);
    private final Storage s_C_VAL = new Storage(IMAGE_s_C_VAL.length);
    private final Storage s_C_MIN = new Storage(IMAGE_s_C_MIN.length);
    private final Storage s_C_MAX = new Storage(IMAGE_s_C_MAX.length);
    private final Storage s_MSG_0010 = new Storage(IMAGE_s_MSG_0010.length);
    private final Storage s_MSG_0020 = new Storage(IMAGE_s_MSG_0020.length);
    private final Storage s_MSG_TEXT = new Storage(IMAGE_s_MSG_TEXT.length);
    private final Storage s_WTO_RC = new Storage(IMAGE_s_WTO_RC.length);
    private final Storage s_DFHCOMMAREA = new Storage(IMAGE_s_DFHCOMMAREA.length);
    private final Storage s_DFHEIBLK = new Storage(IMAGE_s_DFHEIBLK.length);
    private final Storage s_GG_RETURN_CODE = new Storage(IMAGE_s_GG_RETURN_CODE.length);

    private final Field f4_ABSTIME = Field.packed(s_ABSTIME, 0, 15, 0, true);
    private final Field f5_APPLID = Field.alphanumeric(s_APPLID, 0, 8, false);
    private final Field f6_SYSID = Field.alphanumeric(s_SYSID, 0, 4, false);
    private final Field f7_STCODE = Field.alphanumeric(s_STCODE, 0, 2, false);
    private final Field f9_Z_EXP = Field.alphanumeric(s_Z_EXP, 0, 4, false);
    private final Field f10_Z_NC = Field.group(s_Z_NC, 0, 16);
    private final Field f11_Z_TRAN = Field.alphanumeric(s_Z_NC, 0, 4, false);
    private final Field f15_TC_DATA = Field.group(s_TC_DATA, 0, 9);
    private final Field f21_TD_DATA = Field.group(s_TD_DATA, 0, 74);
    private final Field f22_TD_DATE = Field.alphanumeric(s_TD_DATA, 0, 10, false);
    private final Field f24_TD_TIME = Field.alphanumeric(s_TD_DATA, 11, 8, false);
    private final Field f29_ER_DATA = Field.group(s_ER_DATA, 0, 73);
    private final Field f32_C_VAL = Field.binary(s_C_VAL, 0, 18, 0, false, true);
    private final Field f33_C_MIN = Field.binary(s_C_MIN, 0, 18, 0, false, true);
    private final Field f34_C_MAX = Field.binary(s_C_MAX, 0, 18, 0, false, true);
    private final Field f37_MSG_0010 = Field.group(s_MSG_0010, 0, 74);
    private final Field f41_MSG_0020 = Field.group(s_MSG_0020, 0, 74);
    private final Field f45_MSG_TEXT = Field.group(s_MSG_TEXT, 0, 74);
    private final Field f50_WTO_RC = Field.alphanumeric(s_WTO_RC, 0, 2, false);
    private final Field f54_CA_TRAN = Field.alphanumeric(s_DFHCOMMAREA, 4, 4, false);
    private final Field f56_EIBTIME = Field.packed(s_DFHEIBLK, 0, 7, 0, true);
    private final Field f57_EIBDATE = Field.packed(s_DFHEIBLK, 4, 7, 0, true);
    private final Field f58_EIBTRNID = Field.alphanumeric(s_DFHEIBLK, 8, 4, false);
    private final Field f59_EIBTASKN = Field.packed(s_DFHEIBLK, 12, 7, 0, true);
    private final Field f60_EIBTRMID = Field.alphanumeric(s_DFHEIBLK, 16, 4, false);
    private final Field f63_EIBCALEN = Field.binary(s_DFHEIBLK, 24, 4, 0, true, false);
    private final Field f84_EIBRESP = Field.binary(s_DFHEIBLK, 76, 8, 0, true, false);
    private final Field f85_EIBRESP2 = Field.binary(s_DFHEIBLK, 80, 8, 0, true, false);
    private final Field f87_GG_RETURN_CODE = Field.binary(s_GG_RETURN_CODE, 0, 4, 0, true, false);
    private long f2_HL_R1;  // HL-R1 PIC S9(9) COMP-5
    private long f3_HL_R14;  // HL-R14 PIC S9(9) COMP-5
    private String f8_USERID;  // USERID PIC X(8)
    private String f12_Z_SUFFIX;  // Z-SUFFIX PIC X(12)
    private long f13_BAS_REG;  // BAS-REG PIC S9(9) COMP-5
    private long f14_TC_LEN;  // TC-LEN PIC S9(4) COMP-5
    private String f16_TC_ZCNC;  // TC-ZCNC PIC X(4)
    private String f18_TC_TRAN;  // TC-TRAN PIC X(4)
    private long f19_WTO_LEN;  // WTO-LEN PIC S9(9) COMP-5
    private long f20_TD_LEN;  // TD-LEN PIC S9(4) COMP-5
    private String f26_TD_TRAN;  // TD-TRAN PIC X(4)
    private long f28_ER_LEN;  // ER-LEN PIC S9(4) COMP-5
    private String f30_ER_TRAN;  // ER-TRAN PIC X(4)
    private String f35_C_SUFFIX;  // C-SUFFIX PIC X(12)
    private String f36_C_EXP;  // C-EXP PIC X(4)
    private long f49_WTO_RC_L;  // WTO-RC-L PIC S9(9) COMP-5
    /** TC-DATA's bytes, its typed fields written into them first. */
    private Field pack_f15_TC_DATA() {
        Cobol.putText(Field.alphanumeric(s_TC_DATA, 0, 4, false), f16_TC_ZCNC, CS);
        Cobol.putText(Field.alphanumeric(s_TC_DATA, 5, 4, false), f18_TC_TRAN, CS);
        return f15_TC_DATA;
    }

    /** TC-DATA's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_f15_TC_DATA() {
        f16_TC_ZCNC = Cobol.text(Field.alphanumeric(s_TC_DATA, 0, 4, false), CS);
        f18_TC_TRAN = Cobol.text(Field.alphanumeric(s_TC_DATA, 5, 4, false), CS);
    }

    /** Z-NC's bytes, its typed fields written into them first. */
    private Field pack_f10_Z_NC() {
        Cobol.putText(Field.alphanumeric(s_Z_NC, 4, 12, false), f12_Z_SUFFIX, CS);
        return f10_Z_NC;
    }

    /** Z-NC's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_f10_Z_NC() {
        f12_Z_SUFFIX = Cobol.text(Field.alphanumeric(s_Z_NC, 4, 12, false), CS);
    }

    /** TD-DATA's bytes, its typed fields written into them first. */
    private Field pack_f21_TD_DATA() {
        Cobol.putText(Field.alphanumeric(s_TD_DATA, 20, 4, false), f26_TD_TRAN, CS);
        return f21_TD_DATA;
    }

    /** TD-DATA's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_f21_TD_DATA() {
        f26_TD_TRAN = Cobol.text(Field.alphanumeric(s_TD_DATA, 20, 4, false), CS);
    }

    /** ER-DATA's bytes, its typed fields written into them first. */
    private Field pack_f29_ER_DATA() {
        Cobol.putText(Field.alphanumeric(s_ER_DATA, 0, 4, false), f30_ER_TRAN, CS);
        return f29_ER_DATA;
    }

    /** ER-DATA's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_f29_ER_DATA() {
        f30_ER_TRAN = Cobol.text(Field.alphanumeric(s_ER_DATA, 0, 4, false), CS);
    }


    private CicsTask task;
    private static final Charset REGION = DetCics.region("IBM037");
    private final java.util.Map<String, Integer> handlers = new java.util.HashMap<>();
    private final java.util.Map<String, DetCics.Store<?>> stores = new java.util.HashMap<>();
    private final java.util.Map<String, byte[]> heldKey = new java.util.HashMap<>();
    /** Writes the COMMAREA's bytes back into the object the task carries (a LINKed program's is its caller's). */
    private Runnable caBack = () -> { };

    /** The program ends because of an abend: a LINKed program's COMMAREA writes stay its caller's. */
    private Goback abended() { return DetCics.abended(task, caBack, Goback::new); }

    private <E> DetCics.Store<E> store(String name) { return DetCics.noStore(task, name, CS); }

    private static final java.util.Map<String, Integer> PARAGRAPHS = java.util.Map.ofEntries(
            java.util.Map.entry("SY-9100", 13),
            java.util.Map.entry("SY-9000", 12),
            java.util.Map.entry("ER-0020", 11),
            java.util.Map.entry("ER-0010", 10),
            java.util.Map.entry("SY-0900", 9),
            java.util.Map.entry("SY-0800", 8),
            java.util.Map.entry("SY-0200", 7),
            java.util.Map.entry("HL-RET-1", 6),
            java.util.Map.entry("SY-0100", 5),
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



    public ZecsncService() {
    }

    /** WORKING-STORAGE (and every storage) as its VALUE clauses set it: each entry point starts from here. */
    private void initialState() {
        System.arraycopy(IMAGE_s_HL_REGISTERS, 0, s_HL_REGISTERS.bytes, 0, IMAGE_s_HL_REGISTERS.length);
        System.arraycopy(IMAGE_s_ABSTIME, 0, s_ABSTIME.bytes, 0, IMAGE_s_ABSTIME.length);
        System.arraycopy(IMAGE_s_APPLID, 0, s_APPLID.bytes, 0, IMAGE_s_APPLID.length);
        System.arraycopy(IMAGE_s_SYSID, 0, s_SYSID.bytes, 0, IMAGE_s_SYSID.length);
        System.arraycopy(IMAGE_s_STCODE, 0, s_STCODE.bytes, 0, IMAGE_s_STCODE.length);
        System.arraycopy(IMAGE_s_Z_EXP, 0, s_Z_EXP.bytes, 0, IMAGE_s_Z_EXP.length);
        System.arraycopy(IMAGE_s_Z_NC, 0, s_Z_NC.bytes, 0, IMAGE_s_Z_NC.length);
        System.arraycopy(IMAGE_s_TC_DATA, 0, s_TC_DATA.bytes, 0, IMAGE_s_TC_DATA.length);
        System.arraycopy(IMAGE_s_TD_DATA, 0, s_TD_DATA.bytes, 0, IMAGE_s_TD_DATA.length);
        System.arraycopy(IMAGE_s_ER_DATA, 0, s_ER_DATA.bytes, 0, IMAGE_s_ER_DATA.length);
        System.arraycopy(IMAGE_s_C_VAL, 0, s_C_VAL.bytes, 0, IMAGE_s_C_VAL.length);
        System.arraycopy(IMAGE_s_C_MIN, 0, s_C_MIN.bytes, 0, IMAGE_s_C_MIN.length);
        System.arraycopy(IMAGE_s_C_MAX, 0, s_C_MAX.bytes, 0, IMAGE_s_C_MAX.length);
        System.arraycopy(IMAGE_s_MSG_0010, 0, s_MSG_0010.bytes, 0, IMAGE_s_MSG_0010.length);
        System.arraycopy(IMAGE_s_MSG_0020, 0, s_MSG_0020.bytes, 0, IMAGE_s_MSG_0020.length);
        System.arraycopy(IMAGE_s_MSG_TEXT, 0, s_MSG_TEXT.bytes, 0, IMAGE_s_MSG_TEXT.length);
        System.arraycopy(IMAGE_s_WTO_RC, 0, s_WTO_RC.bytes, 0, IMAGE_s_WTO_RC.length);
        System.arraycopy(IMAGE_s_DFHCOMMAREA, 0, s_DFHCOMMAREA.bytes, 0, IMAGE_s_DFHCOMMAREA.length);
        System.arraycopy(IMAGE_s_DFHEIBLK, 0, s_DFHEIBLK.bytes, 0, IMAGE_s_DFHEIBLK.length);
        System.arraycopy(IMAGE_s_GG_RETURN_CODE, 0, s_GG_RETURN_CODE.bytes, 0, IMAGE_s_GG_RETURN_CODE.length);
        f2_HL_R1 = 0L;
        f3_HL_R14 = 0L;
        f8_USERID = "        ";
        f12_Z_SUFFIX = "            ";
        f13_BAS_REG = 0L;
        f14_TC_LEN = 0L;
        f16_TC_ZCNC = "    ";
        f18_TC_TRAN = "    ";
        f19_WTO_LEN = 0L;
        f20_TD_LEN = 0L;
        f26_TD_TRAN = "    ";
        f28_ER_LEN = 0L;
        f30_ER_TRAN = "    ";
        f35_C_SUFFIX = "_ZECS       ";
        f36_C_EXP = "ZX  ";
        f49_WTO_RC_L = 2L;
        DC_32768.reset();
    }

    /** The program run on its own (no JCL step, no CICS task, no caller): the PROCEDURE DIVISION from its
     *  initial storage; RETURN-CODE. */
    public int runProgram() {
        initialState();
        resetPerform();
        try {
            perform(0, 13);
        } catch (Goback g) {
            // the program ended
        }
        return Cobol.num(f87_GG_RETURN_CODE, CS).intValue();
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
            Cobol.move(task.transid(), f58_EIBTRNID, CS);
            Cobol.move(task.termid() == null ? "" : task.termid(), f60_EIBTRMID, CS);
            Cobol.store(f59_EIBTASKN, BigDecimal.valueOf(task.taskNumber()), false, CS);
            java.time.LocalDateTime now = task.now();
            Cobol.store(f57_EIBDATE, BigDecimal.valueOf((now.getYear() - 1900) * 1000L + now.getDayOfYear()), false, CS);
            Cobol.store(f56_EIBTIME, BigDecimal.valueOf(now.getHour() * 10000L + now.getMinute() * 100L + now.getSecond()), false, CS);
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
            Cobol.store(f63_EIBCALEN, BigDecimal.valueOf(calen), false, CS);
            try {
                try {
                    perform(0, 13);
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
        region.run(task, "ZECSNC", this::runTask);
        return task.returned(Object.class);
    }


    @Override
    protected int paragraphCount() { return 14; }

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
        // EXEC CICS ASSIGN APPLID(APPLID) SYSID(SYSID) STARTCODE(STCODE) NOHANDLE END-EXEC
        DetCics.putText(f5_APPLID, task.assignApplid(), CS);
        DetCics.putText(f6_SYSID, task.assignSysid(), CS);
        DetCics.putText(f7_STCODE, task.assignStartcode(), CS);
        // MOVE C-SUFFIX TO Z-SUFFIX
        f12_Z_SUFFIX = f35_C_SUFFIX;
        // IF EIBCALEN = 0
        if (Cobol.num(f63_EIBCALEN, CS).compareTo(D0) == 0) {
            // GO TO SY-0030
            if (true) return GOTO | 4;
        }
        // MOVE 8 TO HL-R1
        f2_HL_R1 = 8L;
        // IF HL-R1 = EIBCALEN
        if (BigDecimal.valueOf(f2_HL_R1).compareTo(Cobol.num(f63_EIBCALEN, CS)) == 0) {
            // GO TO SY-0020
            if (true) return GOTO | 3;
        }
        // EXEC CICS ABEND ABCODE(EIBTRNID) NOHANDLE END-EXEC
        String exit1 = task.abend(Cobol.text(f58_EIBTRNID, CS).strip());
        if (exit1 == null) throw abended();
        if (true) return GOTO | paragraph(exit1);
        return 3;
    }

    /** SY-0020. */
    private int p3() {
        // MOVE CA-TRAN TO Z-TRAN
        Cobol.move(f54_CA_TRAN, f11_Z_TRAN, CS);
        // GO TO SY-0100
        if (true) return GOTO | 5;
        return 4;
    }

    /** SY-0030. */
    private int p4() {
        // MOVE 9 TO HL-R1
        f2_HL_R1 = 9L;
        // COMPUTE TC-LEN = FUNCTION MOD(HL-R1 + 32768, 65536) - 32768
        BigDecimal v2 = Cobol.subtract(Funcs.mod(Cobol.add(BigDecimal.valueOf(f2_HL_R1), DC_32768), D65536), DC_32768);
        f14_TC_LEN = Cobol.binary(v2, 4, true, false, true, CS);
        // EXEC CICS RECEIVE INTO(TC-DATA) NOHANDLE END-EXEC
        pack_f15_TC_DATA();
        CicsTask.Received received3 = task.receive(9, false);
        DetCics.received(f15_TC_DATA, received3.data(), CS);
        Cobol.store(f84_EIBRESP, BigDecimal.valueOf(DetCics.resp(received3.resp())), false, CS);
        Cobol.store(f85_EIBRESP2, BigDecimal.valueOf(0), false, CS);
        unpack_f15_TC_DATA();
        // IF TC-ZCNC NOT = EIBTRNID
        if (!(Cobol.compare(f58_EIBTRNID, f16_TC_ZCNC, CS) == 0)) {
            // GO TO ER-0010
            if (true) return GOTO | 10;
        }
        // MOVE TC-TRAN TO Z-TRAN
        Cobol.move(f18_TC_TRAN, f11_Z_TRAN, CS);
        // GO TO SY-0100
        if (true) return GOTO | 5;
        return 5;
    }

    /** SY-0100. */
    private int p5() {
        // EXEC CICS DEFINE DCOUNTER(Z-NC) VALUE(C-VAL) MINIMUM(C-MIN) MAXIMUM(C-MAX) NOHANDLE END-EXEC
        pack_f10_Z_NC();
        int[] counter4 = task.defineDcounter("", Cobol.text(f10_Z_NC, CS).strip(), Cobol.num(f32_C_VAL, CS).longValue(), Cobol.num(f33_C_MIN, CS).longValue(), Cobol.num(f34_C_MAX, CS).longValue());
        Cobol.store(f84_EIBRESP, BigDecimal.valueOf(counter4[0]), false, CS);
        Cobol.store(f85_EIBRESP2, BigDecimal.valueOf(counter4[1]), false, CS);
        // IF EIBRESP NOT = 0
        if (!(Cobol.num(f84_EIBRESP, CS).compareTo(D0) == 0)) {
            // GO TO ER-0020
            if (true) return GOTO | 11;
        }
        // MOVE 1 TO HL-R14
        f3_HL_R14 = 1L;
        // GO TO SY-9000
        if (true) return GOTO | 12;
        return 6;
    }

    /** HL-RET-1. */
    private int p6() {

        return 7;
    }

    /** SY-0200. */
    private int p7() {
        // MOVE C-EXP TO Z-EXP
        Cobol.move(f36_C_EXP, f9_Z_EXP, CS);
        // MOVE Z-TRAN(3:2) TO Z-EXP(3:2)
        Cobol.move(f11_Z_TRAN.ref(3, Integer.valueOf(2)), f9_Z_EXP.ref(3, Integer.valueOf(2)), CS);
        // EXEC CICS START TRANSID(Z-EXP) FROM(Z-TRAN) LENGTH(4) NOHANDLE END-EXEC
        CicsTask.StartResult start5 = task.startRequest(Cobol.text(f9_Z_EXP, CS).strip()).from(DetCics.toRegion(DetCics.startData(f11_Z_TRAN, 4), CS, REGION)).issue();
        Cobol.store(f84_EIBRESP, BigDecimal.valueOf(DetCics.resp(start5.resp())), false, CS);
        Cobol.store(f85_EIBRESP2, BigDecimal.valueOf(start5.resp2()), false, CS);
        return 8;
    }

    /** SY-0800. */
    private int p8() {
        // IF STCODE(1:1) NOT = 'T'
        if (!(Cobol.compare(f7_STCODE.ref(1, Integer.valueOf(1)), "T", CS) == 0)) {
            // GO TO SY-0900
            if (true) return GOTO | 9;
        }
        // EXEC CICS SEND FROM(TD-DATA) LENGTH(TD-LEN) ERASE NOHANDLE END-EXEC
        pack_f21_TD_DATA();
        Field rec8 = f21_TD_DATA;
        String text6 = new String(DetCics.withinRecord(f21_TD_DATA, BigDecimal.valueOf(f20_TD_LEN).intValue(), "SEND TEXT"), CS);
        int[] planned7 = task.planned("SEND-TEXT", "-");
        if (planned7[0] == 0) task.sendText(text6.substring(0, Math.min(text6.length(), BigDecimal.valueOf(f20_TD_LEN).intValue())), BigDecimal.valueOf(f20_TD_LEN).intValue(), "ERASE");
        Cobol.store(f84_EIBRESP, BigDecimal.valueOf(planned7[0]), false, CS);
        Cobol.store(f85_EIBRESP2, BigDecimal.valueOf(planned7[1]), false, CS);
        return 9;
    }

    /** SY-0900. */
    private int p9() {
        // EXEC CICS RETURN END-EXEC
        caBack.run();
        task.returnTransid(null, null);
        if (true) throw new Goback();
        return 10;
    }

    /** ER-0010. */
    private int p10() {
        // MOVE 74 TO HL-R1
        f2_HL_R1 = 74L;
        // COMPUTE TD-LEN = FUNCTION MOD(HL-R1 + 32768, 65536) - 32768
        BigDecimal v9 = Cobol.subtract(Funcs.mod(Cobol.add(BigDecimal.valueOf(f2_HL_R1), DC_32768), D65536), DC_32768);
        f20_TD_LEN = Cobol.binary(v9, 4, true, false, true, CS);
        // EXEC CICS SEND FROM(MSG-0010) LENGTH(TD-LEN) ERASE NOHANDLE END-EXEC
        String text10 = new String(DetCics.withinRecord(f37_MSG_0010, BigDecimal.valueOf(f20_TD_LEN).intValue(), "SEND TEXT"), CS);
        int[] planned11 = task.planned("SEND-TEXT", "-");
        if (planned11[0] == 0) task.sendText(text10.substring(0, Math.min(text10.length(), BigDecimal.valueOf(f20_TD_LEN).intValue())), BigDecimal.valueOf(f20_TD_LEN).intValue(), "ERASE");
        Cobol.store(f84_EIBRESP, BigDecimal.valueOf(planned11[0]), false, CS);
        Cobol.store(f85_EIBRESP2, BigDecimal.valueOf(planned11[1]), false, CS);
        // GO TO SY-0900
        if (true) return GOTO | 9;
        return 11;
    }

    /** ER-0020. */
    private int p11() {
        // MOVE MSG-0020(1:73) TO ER-DATA
        pack_f29_ER_DATA();
        Cobol.move(f41_MSG_0020.ref(1, Integer.valueOf(73)), f29_ER_DATA, CS);
        unpack_f29_ER_DATA();
        // MOVE Z-TRAN TO ER-TRAN
        f30_ER_TRAN = Cobol.moveText(f11_Z_TRAN, 4, CS);
        // MOVE 73 TO HL-R1
        f2_HL_R1 = 73L;
        // COMPUTE ER-LEN = FUNCTION MOD(HL-R1 + 32768, 65536) - 32768
        BigDecimal v12 = Cobol.subtract(Funcs.mod(Cobol.add(BigDecimal.valueOf(f2_HL_R1), DC_32768), D65536), DC_32768);
        f28_ER_LEN = Cobol.binary(v12, 4, true, false, true, CS);
        // EXEC CICS SEND FROM(ER-DATA) LENGTH(ER-LEN) ERASE NOHANDLE END-EXEC
        pack_f29_ER_DATA();
        Field rec15 = f29_ER_DATA;
        String text13 = new String(DetCics.withinRecord(f29_ER_DATA, BigDecimal.valueOf(f28_ER_LEN).intValue(), "SEND TEXT"), CS);
        int[] planned14 = task.planned("SEND-TEXT", "-");
        if (planned14[0] == 0) task.sendText(text13.substring(0, Math.min(text13.length(), BigDecimal.valueOf(f28_ER_LEN).intValue())), BigDecimal.valueOf(f28_ER_LEN).intValue(), "ERASE");
        Cobol.store(f84_EIBRESP, BigDecimal.valueOf(planned14[0]), false, CS);
        Cobol.store(f85_EIBRESP2, BigDecimal.valueOf(planned14[1]), false, CS);
        // GO TO SY-0900
        if (true) return GOTO | 9;
        return 12;
    }

    /** SY-9000. */
    private int p12() {
        // MOVE HL-R14 TO BAS-REG
        f13_BAS_REG = Cobol.binary(BigDecimal.valueOf(f3_HL_R14), 9, true, false, true, CS);
        // MOVE MSG-TEXT TO TD-DATA
        pack_f21_TD_DATA();
        Cobol.move(f45_MSG_TEXT, f21_TD_DATA, CS);
        unpack_f21_TD_DATA();
        // MOVE Z-TRAN TO TD-TRAN
        f26_TD_TRAN = Cobol.moveText(f11_Z_TRAN, 4, CS);
        // EXEC CICS ASKTIME ABSTIME(ABSTIME) NOHANDLE END-EXEC
        Cobol.store(f4_ABSTIME, BigDecimal.valueOf(task.asktime()), false, CS);
        // EXEC CICS FORMATTIME ABSTIME(ABSTIME) YYYYMMDD(TD-DATE) TIME(TD-TIME) DATESEP('/') TIMESEP(':') NOHANDLE END-EXEC
        Cobol.move(CicsTask.formatDate(Cobol.num(f4_ABSTIME, CS).longValue(), "YYYYMMDD", "/"), f22_TD_DATE, CS);
        Cobol.move(CicsTask.formatTime(Cobol.num(f4_ABSTIME, CS).longValue(), ":"), f24_TD_TIME, CS);
        // MOVE 74 TO HL-R1
        f2_HL_R1 = 74L;
        // COMPUTE TD-LEN = FUNCTION MOD(HL-R1 + 32768, 65536) - 32768
        BigDecimal v16 = Cobol.subtract(Funcs.mod(Cobol.add(BigDecimal.valueOf(f2_HL_R1), DC_32768), D65536), DC_32768);
        f20_TD_LEN = Cobol.binary(v16, 4, true, false, true, CS);
        // MOVE HL-R1 TO WTO-LEN
        f19_WTO_LEN = Cobol.binary(BigDecimal.valueOf(f2_HL_R1), 9, true, false, true, CS);
        // EXEC CICS WRITEQ TD QUEUE('@tdq@') FROM(TD-DATA) LENGTH(TD-LEN) NOHANDLE END-EXEC
        pack_f21_TD_DATA();
        int resp17 = task.writeqTd("@tdq@".strip(), new String(DetCics.padded(f21_TD_DATA, BigDecimal.valueOf(f20_TD_LEN).intValue(), "WRITEQ TD", CS), CS));
        Cobol.store(f84_EIBRESP, BigDecimal.valueOf(resp17), false, CS);
        Cobol.store(f85_EIBRESP2, BigDecimal.valueOf(0), false, CS);
        // CONTINUE
        // EXEC CICS WRITE OPERATOR TEXT(TD-DATA) TEXTLENGTH(WTO-LEN) ROUTECODES(WTO-RC) NUMROUTES(WTO-RC-L) EVENTUAL NOHANDLE END-EXEC
        pack_f21_TD_DATA();
        int[] wto18 = task.writeOperator(Cobol.text(f21_TD_DATA, CS), Integer.valueOf(BigDecimal.valueOf(f19_WTO_LEN).intValue()), Cobol.text(f50_WTO_RC, CS), Integer.valueOf(BigDecimal.valueOf(f49_WTO_RC_L).intValue()));
        Cobol.store(f84_EIBRESP, BigDecimal.valueOf(wto18[0]), false, CS);
        Cobol.store(f85_EIBRESP2, BigDecimal.valueOf(wto18[1]), false, CS);
        return 13;
    }

    /** SY-9100. */
    private int p13() {
        // MOVE BAS-REG TO HL-R14
        f3_HL_R14 = Cobol.binary(BigDecimal.valueOf(f13_BAS_REG), 9, true, false, true, CS);
        // GO TO HL-RET-1 DEPENDING ON HL-R14
        switch (BigDecimal.valueOf(f3_HL_R14).intValue()) {
            case 1: return GOTO | 6;
            default: break;
        }
        // EXEC CICS ABEND ABCODE('ASRA') NODUMP END-EXEC
        String exit19 = task.abend("ASRA".strip());
        if (exit19 == null) throw abended();
        if (true) return GOTO | paragraph(exit19);
        return 14;
    }

}
