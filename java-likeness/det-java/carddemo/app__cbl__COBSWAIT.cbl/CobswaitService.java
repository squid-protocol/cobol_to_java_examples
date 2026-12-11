// gitgalaxy-det-port: COBOL COBSWAIT (COBSWAIT.cbl), translated by rule, statement for statement
package com.gitgalaxy.modernized.service;

import com.gitgalaxy.modernized.batch.CobolAbend;
import com.gitgalaxy.modernized.batch.CobolFiles;
import com.gitgalaxy.modernized.batch.DatasetResolver;
import com.gitgalaxy.modernized.batch.Dd;
import com.gitgalaxy.modernized.batch.MainframeClock;
import com.gitgalaxy.modernized.batch.Sysout;
import com.gitgalaxy.modernized.cobolrt.batch.DetFiles;
import com.gitgalaxy.modernized.cobolrt.Cobol;
import com.gitgalaxy.modernized.cobolrt.Field;
import com.gitgalaxy.modernized.cobolrt.Figurative;
import com.gitgalaxy.modernized.cobolrt.Accept;
import com.gitgalaxy.modernized.cobolrt.CobolProfile;
import com.gitgalaxy.modernized.cobolrt.Funcs;
import com.gitgalaxy.modernized.cobolrt.DetProgram;
import com.gitgalaxy.modernized.cobolrt.Hole;
import com.gitgalaxy.modernized.cobolrt.Storage;
import com.gitgalaxy.modernized.entity.vsam.CobolRecords;
import java.math.BigDecimal;
import java.nio.charset.Charset;
import java.util.Base64;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * COBSWAIT: a deterministic port (gitgalaxy/tools/cobol_to_java/det). Storage is the program's own bytes;
 * each statement is the runtime's (cobolrt) rule for it; untranslated statements throw Hole.
 * Statements: 4, translated 4, holes 0.
 */
@Service
public class CobswaitService extends DetProgram implements CobswaitServicePort {

    private static final Charset CS = Cobol.recordCharset(CobolRecords.charset());
    public static final String COBOLRT_VERSION = "0.1.0";
    public static final CobolProfile PROFILE = new CobolProfile(CobolProfile.TruncMode.STD, CobolProfile.NumprocMode.NOPFD, CobolProfile.ArithMode.COMPAT, false, false, false, "IBM037", CobolProfile.ZonedataMode.PFD);

    private static final byte[] IMAGE_s_MVSWAIT_TIME = Base64.getDecoder().decode(String.join("",
            "AAAAAA=="));
    private static final byte[] IMAGE_s_PARM_VALUE = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICA="));
    private static final byte[] IMAGE_s_GG_RETURN_CODE = Base64.getDecoder().decode(String.join("",
            "AAA="));
    private final Storage s_MVSWAIT_TIME = new Storage(IMAGE_s_MVSWAIT_TIME.length);
    private final Storage s_PARM_VALUE = new Storage(IMAGE_s_PARM_VALUE.length);
    private final Storage s_GG_RETURN_CODE = new Storage(IMAGE_s_GG_RETURN_CODE.length);

    private final Field mvswaitTime = Field.binary(s_MVSWAIT_TIME, 0, 8, 0, false, false);
    private final Field parmValue = Field.alphanumeric(s_PARM_VALUE, 0, 8, false);
    private final Field ggReturnCode = Field.binary(s_GG_RETURN_CODE, 0, 4, 0, true, false);


    private final DatasetResolver datasets;
    private final CobolFiles files;
    private final MainframeClock clock;

    public CobswaitService(DatasetResolver datasets, CobolFiles files, MainframeClock clock) {
        this.datasets = datasets;
        this.files = files;
        this.clock = clock;
    }

    /** WORKING-STORAGE (and every storage) as its VALUE clauses set it: each entry point starts from here. */
    private void initialState() {
        System.arraycopy(IMAGE_s_MVSWAIT_TIME, 0, s_MVSWAIT_TIME.bytes, 0, IMAGE_s_MVSWAIT_TIME.length);
        System.arraycopy(IMAGE_s_PARM_VALUE, 0, s_PARM_VALUE.bytes, 0, IMAGE_s_PARM_VALUE.length);
        System.arraycopy(IMAGE_s_GG_RETURN_CODE, 0, s_GG_RETURN_CODE.bytes, 0, IMAGE_s_GG_RETURN_CODE.length);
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


    private static Dd dd(List<Dd> dds, String name) {
        return dds.stream().filter(d -> name.equals(d.name())).findFirst().orElse(null);
    }

    /** The batch entry. */
    public int runBatch(List<Dd> dds, String parm) {
        boolean truncBefore = Cobol.swapTruncBinary(true);  // TRUNC(STD)
        boolean pfdBefore = Cobol.swapNumprocPfd(false);  // NUMPROC(NOPFD)
        try {
            initialState();
            try {
                runAll();
            } catch (Goback g) {
                // the program ended
            }
            return Cobol.num(ggReturnCode, CS).intValue();
        } finally {
            Cobol.swapTruncBinary(truncBefore);
            Cobol.swapNumprocPfd(pfdBefore);
        }
    }

    /** The PROCEDURE DIVISION: its paragraphs in order (each falls into the next). */
    private void runAll() {
        main();
    }

    /** (MAIN). */
    private void main() {
        // ACCEPT PARM-VALUE FROM SYSIN
        Accept.sysin(parmValue, CS);
        // MOVE PARM-VALUE TO MVSWAIT-TIME
        Cobol.move(parmValue, mvswaitTime, CS);
        // CALL 'MVSWAIT' USING MVSWAIT-TIME
        com.gitgalaxy.modernized.cobolrt.le.Mvswait.call(mvswaitTime);
        // STOP RUN
        if (true) throw new Goback();
    }

}
