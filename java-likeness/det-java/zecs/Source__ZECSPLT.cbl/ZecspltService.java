// gitgalaxy-det-port: COBOL ZECSPLT (ZECSPLT.cbl), translated by rule, statement for statement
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
 * ZECSPLT: a deterministic port (gitgalaxy/tools/cobol_to_java/det). Storage is the program's own bytes;
 * each statement is the runtime's (cobolrt) rule for it; untranslated statements throw Hole.
 * Statements: 27, translated 27, holes 0.
 */
@Service
public class ZecspltService extends DetProgram implements ZecspltServicePort {

    private static final Charset CS = Cobol.recordCharset(CobolRecords.charset());
    public static final String COBOLRT_VERSION = "0.1.0";
    public static final CobolProfile PROFILE = new CobolProfile(CobolProfile.TruncMode.STD, CobolProfile.NumprocMode.NOPFD, CobolProfile.ArithMode.COMPAT, false, false, false, "IBM037", CobolProfile.ZonedataMode.PFD);
    private static final BigDecimal D0 = new BigDecimal("0");

    private static final byte[] IMAGE_s_URI_MAP = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICA="));
    private static final byte[] IMAGE_s_URI_TRAN = Base64.getDecoder().decode(String.join("",
            "ICAgIA=="));
    private static final byte[] IMAGE_s_ZX_TRANID = Base64.getDecoder().decode(String.join("",
            "WlggIA=="));
    private static final byte[] IMAGE_s_TD_LENGTH = Base64.getDecoder().decode(String.join("",
            "AAA="));
    private static final byte[] IMAGE_s_TD_RECORD = Base64.getDecoder().decode(String.join("",
            "ekVDUyBzdGFydCBaWCAgIGZvciAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_URI_PATH = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_DFHCOMMAREA = Base64.getDecoder().decode(String.join("",
            "IAAAAAAAAAAAAAAAAA=="));
    private static final byte[] IMAGE_s_DFHEIBLK = Base64.getDecoder().decode(String.join("",
            "AAAADAAAAAwgICAgAAAADCAgICAAAAAAAAAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgIAAAAAAAAAAAIA=="));
    private static final byte[] IMAGE_s_GG_RETURN_CODE = Base64.getDecoder().decode(String.join("",
            "AAA="));
    private final Storage s_URI_MAP = new Storage(IMAGE_s_URI_MAP.length);
    private final Storage s_URI_TRAN = new Storage(IMAGE_s_URI_TRAN.length);
    private final Storage s_ZX_TRANID = new Storage(IMAGE_s_ZX_TRANID.length);
    private final Storage s_TD_LENGTH = new Storage(IMAGE_s_TD_LENGTH.length);
    private final Storage s_TD_RECORD = new Storage(IMAGE_s_TD_RECORD.length);
    private final Storage s_URI_PATH = new Storage(IMAGE_s_URI_PATH.length);
    private final Storage s_DFHCOMMAREA = new Storage(IMAGE_s_DFHCOMMAREA.length);
    private final Storage s_DFHEIBLK = new Storage(IMAGE_s_DFHEIBLK.length);
    private final Storage s_GG_RETURN_CODE = new Storage(IMAGE_s_GG_RETURN_CODE.length);

    private final Field uriMap = Field.group(s_URI_MAP, 0, 8);
    private final Field uriPrefix = Field.alphanumeric(s_URI_MAP, 0, 4, false);
    private final Field uriTran = Field.alphanumeric(s_URI_TRAN, 0, 4, false);
    private final Field zxTranid = Field.group(s_ZX_TRANID, 0, 4);
    private final Field filler10 = Field.alphanumeric(s_ZX_TRANID, 0, 2, false);
    private final Field tdLength = Field.binary(s_TD_LENGTH, 0, 4, 0, true, false);
    private final Field tdRecord = Field.group(s_TD_RECORD, 0, 105);
    private final Field filler15 = Field.alphanumeric(s_TD_RECORD, 0, 13, false);
    private final Field filler17 = Field.alphanumeric(s_TD_RECORD, 15, 1, false);
    private final Field filler18 = Field.alphanumeric(s_TD_RECORD, 16, 4, false);
    private final Field filler20 = Field.alphanumeric(s_TD_RECORD, 24, 1, false);
    private final Field uriPath = Field.alphanumeric(s_URI_PATH, 0, 256, false);
    private final Field dfhcommarea = Field.alphanumeric(s_DFHCOMMAREA, 0, 1, false);
    private final Field dfheiblk = Field.group(s_DFHEIBLK, 0, 85);
    private final Field eibtime = Field.packed(s_DFHEIBLK, 0, 7, 0, true);
    private final Field eibdate = Field.packed(s_DFHEIBLK, 4, 7, 0, true);
    private final Field eibtrnid = Field.alphanumeric(s_DFHEIBLK, 8, 4, false);
    private final Field eibtaskn = Field.packed(s_DFHEIBLK, 12, 7, 0, true);
    private final Field eibtrmid = Field.alphanumeric(s_DFHEIBLK, 16, 4, false);
    private final Field dfheigdi = Field.binary(s_DFHEIBLK, 20, 4, 0, true, false);
    private final Field eibcposn = Field.binary(s_DFHEIBLK, 22, 4, 0, true, false);
    private final Field eibcalen = Field.binary(s_DFHEIBLK, 24, 4, 0, true, false);
    private final Field eibaid = Field.alphanumeric(s_DFHEIBLK, 26, 1, false);
    private final Field eibfn = Field.alphanumeric(s_DFHEIBLK, 27, 2, false);
    private final Field eibrcode = Field.alphanumeric(s_DFHEIBLK, 29, 6, false);
    private final Field eibds = Field.alphanumeric(s_DFHEIBLK, 35, 8, false);
    private final Field eibreqid = Field.alphanumeric(s_DFHEIBLK, 43, 8, false);
    private final Field eibrsrce = Field.alphanumeric(s_DFHEIBLK, 51, 8, false);
    private final Field eibsync = Field.alphanumeric(s_DFHEIBLK, 59, 1, false);
    private final Field eibfree = Field.alphanumeric(s_DFHEIBLK, 60, 1, false);
    private final Field eibrecv = Field.alphanumeric(s_DFHEIBLK, 61, 1, false);
    private final Field eibsend = Field.alphanumeric(s_DFHEIBLK, 62, 1, false);
    private final Field eibatt = Field.alphanumeric(s_DFHEIBLK, 63, 1, false);
    private final Field eibeoc = Field.alphanumeric(s_DFHEIBLK, 64, 1, false);
    private final Field eibfmh = Field.alphanumeric(s_DFHEIBLK, 65, 1, false);
    private final Field eibcompl = Field.alphanumeric(s_DFHEIBLK, 66, 1, false);
    private final Field eibsig = Field.alphanumeric(s_DFHEIBLK, 67, 1, false);
    private final Field eibconf = Field.alphanumeric(s_DFHEIBLK, 68, 1, false);
    private final Field eiberr = Field.alphanumeric(s_DFHEIBLK, 69, 1, false);
    private final Field eiberrcd = Field.alphanumeric(s_DFHEIBLK, 70, 4, false);
    private final Field eibsynrb = Field.alphanumeric(s_DFHEIBLK, 74, 1, false);
    private final Field eibnodat = Field.alphanumeric(s_DFHEIBLK, 75, 1, false);
    private final Field eibresp = Field.binary(s_DFHEIBLK, 76, 8, 0, true, false);
    private final Field eibresp2 = Field.binary(s_DFHEIBLK, 80, 8, 0, true, false);
    private final Field eibrldbk = Field.alphanumeric(s_DFHEIBLK, 84, 1, false);
    private final Field ggReturnCode = Field.binary(s_GG_RETURN_CODE, 0, 4, 0, true, false);
    private String stCode;  // ST-CODE PIC X(02)
    private String eof;  // EOF PIC X(01)
    private String zc;  // ZC PIC X(02)
    private String uriSuffix;  // URI-SUFFIX PIC X(04)
    private long zcLength;  // ZC-LENGTH PIC S9(04) BINARY
    private String zxSuffix;  // ZX-SUFFIX PIC X(02)
    private String cssl;  // CSSL PIC X(04)
    private String tdSuffix;  // TD-SUFFIX PIC X(02)
    private String tdTran;  // TD-TRAN PIC X(04)
    private String tdPath;  // TD-PATH PIC X(80)
    /** URI-MAP's bytes, its typed fields written into them first. */
    private Field pack_uriMap() {
        Cobol.putText(Field.alphanumeric(s_URI_MAP, 4, 4, false), uriSuffix, CS);
        return uriMap;
    }

    /** URI-MAP's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_uriMap() {
        uriSuffix = Cobol.text(Field.alphanumeric(s_URI_MAP, 4, 4, false), CS);
    }

    /** ZX-TRANID's bytes, its typed fields written into them first. */
    private Field pack_zxTranid() {
        Cobol.putText(Field.alphanumeric(s_ZX_TRANID, 2, 2, false), zxSuffix, CS);
        return zxTranid;
    }

    /** ZX-TRANID's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_zxTranid() {
        zxSuffix = Cobol.text(Field.alphanumeric(s_ZX_TRANID, 2, 2, false), CS);
    }

    /** TD-RECORD's bytes, its typed fields written into them first. */
    private Field pack_tdRecord() {
        Cobol.putText(Field.alphanumeric(s_TD_RECORD, 13, 2, false), tdSuffix, CS);
        Cobol.putText(Field.alphanumeric(s_TD_RECORD, 20, 4, false), tdTran, CS);
        Cobol.putText(Field.alphanumeric(s_TD_RECORD, 25, 80, false), tdPath, CS);
        return tdRecord;
    }

    /** TD-RECORD's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_tdRecord() {
        tdSuffix = Cobol.text(Field.alphanumeric(s_TD_RECORD, 13, 2, false), CS);
        tdTran = Cobol.text(Field.alphanumeric(s_TD_RECORD, 20, 4, false), CS);
        tdPath = Cobol.text(Field.alphanumeric(s_TD_RECORD, 25, 80, false), CS);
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
            java.util.Map.entry("9000-EXIT", 12),
            java.util.Map.entry("9000-RETURN", 11),
            java.util.Map.entry("3000-EXIT", 10),
            java.util.Map.entry("3000-INQUIRE-END", 9),
            java.util.Map.entry("2200-EXIT", 8),
            java.util.Map.entry("2200-START", 7),
            java.util.Map.entry("2100-EXIT", 6),
            java.util.Map.entry("2100-CHECK-URIMAP", 5),
            java.util.Map.entry("2000-EXIT", 4),
            java.util.Map.entry("2000-INQUIRE-NEXT", 3),
            java.util.Map.entry("1000-EXIT", 2),
            java.util.Map.entry("1000-INQUIRE-START", 1),
            java.util.Map.entry("(MAIN)", 0)
    );

    private static int paragraph(String name) { return DetCics.paragraph(PARAGRAPHS, name); }

    /** A condition the command did not return in RESP: its HANDLE CONDITION label, or -1 (go on) when IGNOREd
     *  (#4414); else CICS's default action -- -1 for one whose default is to ignore it (#4413: EOC); else the
     *  ERROR label (#4502: IBM, HANDLE CONDITION: "if the default action for such a condition terminates the
     *  task abnormally, and the condition ERROR has been specified, the action for ERROR is taken"); else an
     *  abend, to this program's HANDLE ABEND exit or ending the task. */
    private int condition(String cond) { return DetCics.resolveCondition(handlers, task, cond, PARAGRAPHS, this::abended); }

    private void in_ZecspltDfhcommarea(ZecspltDfhcommarea d, Storage s, int base) {
        if (d == null) {
            return;
        }
        Cobol.move(d.getDfhcommarea() == null ? "" : d.getDfhcommarea(), Field.alphanumeric(s, base + 0, 1, false), CS);
    }

    private void fill_ZecspltDfhcommarea(ZecspltDfhcommarea d, Storage s, int base) {
        d.setDfhcommarea(Cobol.text(Field.alphanumeric(s, base + 0, 1, false), CS));
    }

    private ZecspltDfhcommarea out_ZecspltDfhcommarea(Storage s, int base) {
        ZecspltDfhcommarea d = new ZecspltDfhcommarea();
        fill_ZecspltDfhcommarea(d, s, base);
        return d;
    }



    public ZecspltService() {
    }

    /** WORKING-STORAGE (and every storage) as its VALUE clauses set it: each entry point starts from here. */
    private void initialState() {
        System.arraycopy(IMAGE_s_URI_MAP, 0, s_URI_MAP.bytes, 0, IMAGE_s_URI_MAP.length);
        System.arraycopy(IMAGE_s_URI_TRAN, 0, s_URI_TRAN.bytes, 0, IMAGE_s_URI_TRAN.length);
        System.arraycopy(IMAGE_s_ZX_TRANID, 0, s_ZX_TRANID.bytes, 0, IMAGE_s_ZX_TRANID.length);
        System.arraycopy(IMAGE_s_TD_LENGTH, 0, s_TD_LENGTH.bytes, 0, IMAGE_s_TD_LENGTH.length);
        System.arraycopy(IMAGE_s_TD_RECORD, 0, s_TD_RECORD.bytes, 0, IMAGE_s_TD_RECORD.length);
        System.arraycopy(IMAGE_s_URI_PATH, 0, s_URI_PATH.bytes, 0, IMAGE_s_URI_PATH.length);
        System.arraycopy(IMAGE_s_DFHCOMMAREA, 0, s_DFHCOMMAREA.bytes, 0, IMAGE_s_DFHCOMMAREA.length);
        System.arraycopy(IMAGE_s_DFHEIBLK, 0, s_DFHEIBLK.bytes, 0, IMAGE_s_DFHEIBLK.length);
        System.arraycopy(IMAGE_s_GG_RETURN_CODE, 0, s_GG_RETURN_CODE.bytes, 0, IMAGE_s_GG_RETURN_CODE.length);
        stCode = "  ";
        eof = " ";
        zc = "ZC";
        uriSuffix = "    ";
        zcLength = 4L;
        zxSuffix = "  ";
        cssl = "@tdq";
        tdSuffix = "  ";
        tdTran = "    ";
        tdPath = "                                                                                ";
    }

    /** The program run on its own (no JCL step, no CICS task, no caller): the PROCEDURE DIVISION from its
     *  initial storage; RETURN-CODE. */
    public int runProgram() {
        initialState();
        try {
            runAll();
        } catch (Goback g) {
            // the program ended
        }
        return Cobol.num(ggReturnCode, CS).intValue();
    }

    /** One task of the program: the EIB and COMMAREA from the task, then the PROCEDURE DIVISION. */
    public void runTask(CicsTask task) {
        boolean truncBefore = Cobol.swapTruncBinary(true);  // TRUNC(STD)
        boolean pfdBefore = Cobol.swapNumprocPfd(false);  // NUMPROC(NOPFD)
        try {
            this.task = task;
            caBack = () -> { };
            handlers.clear();
            heldKey.clear();
            initialState();
            Cobol.move(task.transid(), eibtrnid, CS);
            Cobol.move(task.termid() == null ? "" : task.termid(), eibtrmid, CS);
            Cobol.store(eibtaskn, BigDecimal.valueOf(task.taskNumber()), false, CS);
            java.time.LocalDateTime now = task.now();
            Cobol.store(eibdate, BigDecimal.valueOf((now.getYear() - 1900) * 1000L + now.getDayOfYear()), false, CS);
            Cobol.store(eibtime, BigDecimal.valueOf(now.getHour() * 10000L + now.getMinute() * 100L + now.getSecond()), false, CS);
            switch (task.aid() == null ? "" : task.aid()) {
                default -> { }
            }
            Object ca = task.hasCommarea() ? task.commarea(Object.class) : null;
            int calen = 0;
            if (ca instanceof ZecspltDfhcommarea x) {
                in_ZecspltDfhcommarea(x, s_DFHCOMMAREA, 0);
                caBack = () -> fill_ZecspltDfhcommarea(x, s_DFHCOMMAREA, 0);
                calen = DetCics.eibCalen(task, 1);
            }
            s_DFHCOMMAREA.beyond = null;
            if (ca instanceof byte[] cb0) {
                byte[] cb = DetCics.commareaIn(cb0, CS);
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
            Cobol.store(eibcalen, BigDecimal.valueOf(calen), false, CS);
            try {
                try {
                    runAll();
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
            Cobol.swapTruncBinary(truncBefore);
            Cobol.swapNumprocPfd(pfdBefore);
        }
    }

    public ZecspltDfhcommarea handleTransaction(String transid, ZecspltDfhcommarea request) {
        CicsTask.Region region = CicsTask.region();
        CicsTask task = region.transaction(transid, request);
        region.run(task, "ZECSPLT", this::runTask);
        return task.returned(ZecspltDfhcommarea.class);
    }

    public ZecspltDfhcommarea handleTransaction(String transid, ZecspltDfhcommarea request, byte[] area) {
        CicsTask.Region region = CicsTask.region();
        CicsTask task = region.transaction(transid, request, area);
        region.run(task, "ZECSPLT", this::runTask);
        lastAnswerBytes = task.returnedBytes();
        return task.returned(ZecspltDfhcommarea.class);
    }

    // @facade-helper: the bytes the last byte-carrying handleTransaction answered
    private byte[] lastAnswerBytes;

    /** The bytes the last byte-carrying handleTransaction's RETURN passed on (a copy; null: none).
     *  @facade-helper */
    public byte[] lastAnswerBytes() { return DetCics.copyBytes(lastAnswerBytes); }


    /** The PROCEDURE DIVISION: its paragraphs in order (each falls into the next). */
    private void runAll() {
        main();
        p1000InquireStart();
        p2000InquireNext();
        p2100CheckUrimap();
        p2200Start(cssl);
        p3000InquireEnd();
        p9000Return();
    }

    /** (MAIN). */
    private void main() {
        // PERFORM 1000-INQUIRE-START THRU 1000-EXIT
        p1000InquireStart();
        // PERFORM 2000-INQUIRE-NEXT THRU 2000-EXIT WITH TEST AFTER UNTIL EOF EQUAL 'Y'
        do {
            p2000InquireNext();
        } while (!(eof.equals("Y")));
        // PERFORM 3000-INQUIRE-END THRU 3000-EXIT
        p3000InquireEnd();
        // PERFORM 9000-RETURN THRU 9000-EXIT
        p9000Return();
    }

    /** 1000-INQUIRE-START. */
    private void p1000InquireStart() {
        // EXEC CICS INQUIRE URIMAP START NOHANDLE END-EXEC
        int[] urimap1 = task.inquireUrimapStart();
        Cobol.store(eibresp, BigDecimal.valueOf(urimap1[0]), false, CS);
        Cobol.store(eibresp2, BigDecimal.valueOf(urimap1[1]), false, CS);
    }

    /** 1000-EXIT. */
    private void p1000Exit() {
        // EXIT
    }

    /** 2000-INQUIRE-NEXT. */
    private void p2000InquireNext() {
        // EXEC CICS INQUIRE URIMAP(URI-MAP) PATH(URI-PATH) TRANSACTION(URI-TRAN) NEXT NOHANDLE END-EXEC
        pack_uriMap();
        int[] urimap2 = task.inquireUrimapNext();
        if (urimap2[0] == 0) {
            DetCics.putText(uriMap, task.urimapName(), CS);
            DetCics.putText(uriPath, task.urimapPath(), CS);
            DetCics.putText(uriTran, task.urimapTransaction(), CS);
        }
        Cobol.store(eibresp, BigDecimal.valueOf(urimap2[0]), false, CS);
        Cobol.store(eibresp2, BigDecimal.valueOf(urimap2[1]), false, CS);
        unpack_uriMap();
        // IF EIBRESP NOT EQUAL DFHRESP(NORMAL)
        if (!(Cobol.num(eibresp, CS).compareTo(D0) == 0)) {
            // MOVE 'Y' TO EOF
            eof = "Y";
        }
        // IF EIBRESP EQUAL DFHRESP(NORMAL)
        if (Cobol.num(eibresp, CS).compareTo(D0) == 0) {
            // PERFORM 2100-CHECK-URIMAP THRU 2100-EXIT
            p2100CheckUrimap();
        }
    }

    /** 2000-EXIT. */
    private void p2000Exit() {
        // EXIT
    }

    /** 2100-CHECK-URIMAP. */
    private void p2100CheckUrimap() {
        // IF URI-PREFIX(1:2) EQUAL ZC AND URI-SUFFIX EQUAL SPACES
        if ((Cobol.compare(uriPrefix.ref(1, Integer.valueOf(2)), zc, CS) == 0 && uriSuffix.equals("    "))) {
            // PERFORM 2200-START THRU 2200-EXIT
            p2200Start(cssl);
        }
    }

    /** 2100-EXIT. */
    private void p2100Exit() {
        // EXIT
    }

    /** 2200-START. */
    private void p2200Start(String cssl) {
        // MOVE URI-PREFIX(3:2) TO ZX-SUFFIX TD-SUFFIX
        zxSuffix = Cobol.moveText(uriPrefix.ref(3, Integer.valueOf(2)), 2, CS);
        tdSuffix = Cobol.moveText(uriPrefix.ref(3, Integer.valueOf(2)), 2, CS);
        // MOVE LENGTH OF TD-RECORD TO TD-LENGTH
        Cobol.move(BigDecimal.valueOf(105), tdLength, CS);
        // EXEC CICS START TRANSID(ZX-TRANID) FROM(URI-TRAN) LENGTH(4) NOHANDLE END-EXEC
        pack_zxTranid();
        CicsTask.StartResult start3 = task.startRequest(Cobol.text(zxTranid, CS).strip()).from(DetCics.toRegion(DetCics.startData(uriTran, 4), CS, REGION)).issue();
        Cobol.store(eibresp, BigDecimal.valueOf(DetCics.resp(start3.resp())), false, CS);
        Cobol.store(eibresp2, BigDecimal.valueOf(start3.resp2()), false, CS);
        // MOVE URI-TRAN TO TD-TRAN
        tdTran = Cobol.moveText(uriTran, 4, CS);
        // MOVE URI-PATH TO TD-PATH
        tdPath = Cobol.moveText(uriPath, 80, CS);
        // EXEC CICS WRITEQ TD QUEUE(CSSL) FROM (TD-RECORD) LENGTH(TD-LENGTH) NOHANDLE END-EXEC
        pack_tdRecord();
        int resp4 = task.writeqTd(cssl.strip(), new String(DetCics.padded(tdRecord, Cobol.num(tdLength, CS).intValue(), "WRITEQ TD", CS), CS));
        Cobol.store(eibresp, BigDecimal.valueOf(resp4), false, CS);
        Cobol.store(eibresp2, BigDecimal.valueOf(0), false, CS);
        // EXEC CICS WRITE OPERATOR TEXT(TD-RECORD) NOHANDLE END-EXEC
        pack_tdRecord();
        int wto5 = task.writeOperator(Cobol.text(tdRecord, CS));
        Cobol.store(eibresp, BigDecimal.valueOf(wto5), false, CS);
        Cobol.store(eibresp2, BigDecimal.valueOf(0), false, CS);
    }

    /** 2200-EXIT. */
    private void p2200Exit() {
        // EXIT
    }

    /** 3000-INQUIRE-END. */
    private void p3000InquireEnd() {
        // EXEC CICS INQUIRE URIMAP END NOHANDLE END-EXEC
        int[] urimap6 = task.inquireUrimapEnd();
        Cobol.store(eibresp, BigDecimal.valueOf(urimap6[0]), false, CS);
        Cobol.store(eibresp2, BigDecimal.valueOf(urimap6[1]), false, CS);
    }

    /** 3000-EXIT. */
    private void p3000Exit() {
        // EXIT
    }

    /** 9000-RETURN. */
    private void p9000Return() {
        // EXEC CICS RETURN END-EXEC
        caBack.run();
        task.returnTransid(null, null);
        if (true) throw new Goback();
    }

    /** 9000-EXIT. */
    private void p9000Exit() {
        // EXIT
    }

}
