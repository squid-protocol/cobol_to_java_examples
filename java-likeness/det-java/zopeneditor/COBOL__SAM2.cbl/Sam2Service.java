// gitgalaxy-det-port: COBOL SAM2 (SAM2.cbl), translated by rule, statement for statement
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
 * SAM2: a deterministic port (gitgalaxy/tools/cobol_to_java/det). Storage is the program's own bytes;
 * each statement is the runtime's (cobolrt) rule for it; untranslated statements throw Hole.
 * Statements: 56, translated 56, holes 0.
 */
@Service
public class Sam2Service extends DetProgram implements Sam2ServicePort {

    private static final Charset CS = Cobol.recordCharset(CobolRecords.charset());
    public static final String COBOLRT_VERSION = "0.1.0";
    public static final CobolProfile PROFILE = new CobolProfile(CobolProfile.TruncMode.STD, CobolProfile.NumprocMode.NOPFD, CobolProfile.ArithMode.COMPAT, false, false, false, "IBM037", CobolProfile.ZonedataMode.PFD);
    private static final BigDecimal D0 = new BigDecimal("0");
    private static final BigDecimal D1 = new BigDecimal("1");
    private static final BigDecimal D12 = new BigDecimal("12");
    private final Cobol.Dc DC_M1 = new Cobol.Dc("-1");
    private final Cobol.Dc DC_1 = new Cobol.Dc("1");
    private final Cobol.Dc DC_12 = new Cobol.Dc("12");

    private static final byte[] IMAGE_s_WS_FIELDS = Base64.getDecoder().decode(String.join("",
            "AAAAAAAMIAAADwAAAAAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDA="));
    private static final byte[] IMAGE_s_CUST_REC = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAwMDAwMDAwMDAwMDAwMCAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_CUST_CONTACT_REC = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_TRANSACTION_RECORD = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAwMCAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_TRAN_OK = Base64.getDecoder().decode(String.join("",
            "IA=="));
    private static final byte[] IMAGE_s_TRAN_MSG = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_GG_RETURN_CODE = Base64.getDecoder().decode(String.join("",
            "AAA="));
    private final Storage s_WS_FIELDS = new Storage(IMAGE_s_WS_FIELDS.length);
    private final Storage s_CUST_REC = new Storage(IMAGE_s_CUST_REC.length);
    private final Storage s_CUST_CONTACT_REC = new Storage(IMAGE_s_CUST_CONTACT_REC.length);
    private final Storage s_TRANSACTION_RECORD = new Storage(IMAGE_s_TRANSACTION_RECORD.length);
    private final Storage s_TRAN_OK = new Storage(IMAGE_s_TRAN_OK.length);
    private final Storage s_TRAN_MSG = new Storage(IMAGE_s_TRAN_MSG.length);
    private final Storage s_GG_RETURN_CODE = new Storage(IMAGE_s_GG_RETURN_CODE.length);

    private final Field wsFields = Field.group(s_WS_FIELDS, 0, 62);
    private final Field wsUpdateNum = Field.packed(s_WS_FIELDS, 0, 11, 2, true);
    private final Field monthSub = Field.zoned(s_WS_FIELDS, 46, 16, 0, false, false, false);
    private final Field custRec = Field.group(s_CUST_REC, 0, 387);
    private final Field custKey = Field.group(s_CUST_REC, 0, 6);
    private final Field custId = Field.alphanumeric(s_CUST_REC, 0, 5, false);
    private final Field custRecType = Field.alphanumeric(s_CUST_REC, 5, 1, false);
    private final Field custName = Field.alphanumeric(s_CUST_REC, 6, 17, false);
    private final Field custAcctBalance = Field.zoned(s_CUST_REC, 23, 9, 2, false, false, false);
    private final Field custOrdersYtd = Field.zoned(s_CUST_REC, 32, 5, 0, false, false, false);
    private final Field custAddr = Field.alphanumeric(s_CUST_REC, 37, 20, false);
    private final Field custCity = Field.alphanumeric(s_CUST_REC, 57, 14, false);
    private final Field custState = Field.alphanumeric(s_CUST_REC, 71, 2, false);
    private final Field custCountry = Field.alphanumeric(s_CUST_REC, 73, 11, false);
    private final Field custMonth = Field.zoned(s_CUST_REC, 84, 9, 2, false, false, false);
    private final Field custOccupation = Field.alphanumeric(s_CUST_REC, 192, 30, false);
    private final Field custNotes = Field.alphanumeric(s_CUST_REC, 222, 120, false);
    private final Field custData1 = Field.alphanumeric(s_CUST_REC, 342, 5, false);
    private final Field custData2 = Field.alphanumeric(s_CUST_REC, 347, 40, false);
    private final Field custContactRec = Field.group(s_CUST_CONTACT_REC, 0, 69);
    private final Field custContactKey = Field.group(s_CUST_CONTACT_REC, 0, 6);
    private final Field custContactId = Field.alphanumeric(s_CUST_CONTACT_REC, 0, 5, false);
    private final Field custContactRecType = Field.alphanumeric(s_CUST_CONTACT_REC, 5, 1, false);
    private final Field custContactName = Field.alphanumeric(s_CUST_CONTACT_REC, 6, 17, false);
    private final Field custDescription = Field.alphanumeric(s_CUST_CONTACT_REC, 23, 10, false);
    private final Field custContactInfo = Field.alphanumeric(s_CUST_CONTACT_REC, 33, 20, false);
    private final Field custData3 = Field.alphanumeric(s_CUST_CONTACT_REC, 53, 5, false);
    private final Field custData4 = Field.alphanumeric(s_CUST_CONTACT_REC, 58, 5, false);
    private final Field custData5 = Field.alphanumeric(s_CUST_CONTACT_REC, 63, 5, false);
    private final Field custData6 = Field.alphanumeric(s_CUST_CONTACT_REC, 68, 1, false);
    private final Field transactionRecord = Field.group(s_TRANSACTION_RECORD, 0, 80);
    private final Field tranCode = Field.alphanumeric(s_TRANSACTION_RECORD, 0, 6, false);
    private final Field filler38 = Field.group(s_TRANSACTION_RECORD, 0, 6);
    private final Field tranComment = Field.alphanumeric(s_TRANSACTION_RECORD, 0, 1, false);
    private final Field filler40 = Field.alphanumeric(s_TRANSACTION_RECORD, 1, 5, false);
    private final Field filler41 = Field.alphanumeric(s_TRANSACTION_RECORD, 6, 1, false);
    private final Field tranParms = Field.group(s_TRANSACTION_RECORD, 7, 73);
    private final Field tranKey = Field.alphanumeric(s_TRANSACTION_RECORD, 7, 6, false);
    private final Field filler44 = Field.alphanumeric(s_TRANSACTION_RECORD, 13, 8, false);
    private final Field tranAction = Field.alphanumeric(s_TRANSACTION_RECORD, 21, 8, false);
    private final Field filler46 = Field.alphanumeric(s_TRANSACTION_RECORD, 29, 1, false);
    private final Field tranFieldName = Field.alphanumeric(s_TRANSACTION_RECORD, 30, 10, false);
    private final Field filler48 = Field.alphanumeric(s_TRANSACTION_RECORD, 40, 1, false);
    private final Field tranFieldSs = Field.zoned(s_TRANSACTION_RECORD, 41, 2, 0, false, false, false);
    private final Field filler50 = Field.alphanumeric(s_TRANSACTION_RECORD, 43, 1, false);
    private final Field tranUpdateData = Field.alphanumeric(s_TRANSACTION_RECORD, 44, 36, false);
    private final Field filler52 = Field.group(s_TRANSACTION_RECORD, 44, 36);
    private final Field tranUpdateNum = Field.zoned(s_TRANSACTION_RECORD, 44, 9, 2, false, false, false);
    private final Field filler54 = Field.alphanumeric(s_TRANSACTION_RECORD, 53, 27, false);
    private final Field filler55 = Field.group(s_TRANSACTION_RECORD, 44, 36);
    private final Field tranUpdateNumx = Field.group(s_TRANSACTION_RECORD, 44, 7);
    private final Field tranUpdateNumx1 = Field.alphanumeric(s_TRANSACTION_RECORD, 44, 1, false);
    private final Field tranUpdateNumx27 = Field.alphanumeric(s_TRANSACTION_RECORD, 45, 6, false);
    private final Field tranUpdateNumHh = Field.zoned(s_TRANSACTION_RECORD, 51, 2, 0, false, false, false);
    private final Field filler60 = Field.alphanumeric(s_TRANSACTION_RECORD, 53, 27, false);
    private final Field crunchParms = Field.group(s_TRANSACTION_RECORD, 7, 73);
    private final Field crunchKey = Field.alphanumeric(s_TRANSACTION_RECORD, 7, 6, false);
    private final Field filler63 = Field.alphanumeric(s_TRANSACTION_RECORD, 13, 1, false);
    private final Field crunchCpuLoops = Field.zoned(s_TRANSACTION_RECORD, 14, 9, 0, false, false, false);
    private final Field filler65 = Field.alphanumeric(s_TRANSACTION_RECORD, 23, 57, false);
    private final Field tranOk = Field.alphanumeric(s_TRAN_OK, 0, 1, false);
    private final Field tranMsg = Field.alphanumeric(s_TRAN_MSG, 0, 50, false);
    private final Field ggReturnCode = Field.binary(s_GG_RETURN_CODE, 0, 4, 0, true, false);
    private String wsUpdateNumNeg;  // WS-UPDATE-NUM-NEG PIC X
    private BigDecimal tranCount;  // TRAN-COUNT PIC 9(5) PACKED
    private long loopCount;  // LOOP-COUNT PIC S9(8) BINARY
    private BigDecimal monthAverage;  // MONTH-AVERAGE PIC 9(16) DISPLAY


    private final DatasetResolver datasets;
    private final CobolFiles files;
    private final MainframeClock clock;

    public Sam2Service(DatasetResolver datasets, CobolFiles files, MainframeClock clock) {
        this.datasets = datasets;
        this.files = files;
        this.clock = clock;
    }

    /** WORKING-STORAGE (and every storage) as its VALUE clauses set it: each entry point starts from here. */
    private void initialState() {
        System.arraycopy(IMAGE_s_WS_FIELDS, 0, s_WS_FIELDS.bytes, 0, IMAGE_s_WS_FIELDS.length);
        System.arraycopy(IMAGE_s_CUST_REC, 0, s_CUST_REC.bytes, 0, IMAGE_s_CUST_REC.length);
        System.arraycopy(IMAGE_s_CUST_CONTACT_REC, 0, s_CUST_CONTACT_REC.bytes, 0, IMAGE_s_CUST_CONTACT_REC.length);
        System.arraycopy(IMAGE_s_TRANSACTION_RECORD, 0, s_TRANSACTION_RECORD.bytes, 0, IMAGE_s_TRANSACTION_RECORD.length);
        System.arraycopy(IMAGE_s_TRAN_OK, 0, s_TRAN_OK.bytes, 0, IMAGE_s_TRAN_OK.length);
        System.arraycopy(IMAGE_s_TRAN_MSG, 0, s_TRAN_MSG.bytes, 0, IMAGE_s_TRAN_MSG.length);
        System.arraycopy(IMAGE_s_GG_RETURN_CODE, 0, s_GG_RETURN_CODE.bytes, 0, IMAGE_s_GG_RETURN_CODE.length);
        wsUpdateNumNeg = " ";
        tranCount = new BigDecimal("0");
        loopCount = 0L;
        monthAverage = new BigDecimal("0");
        DC_M1.reset();
        DC_1.reset();
        DC_12.reset();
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
            byte[] parmText = (parm == null ? "" : parm).getBytes(CS);
            s_CUST_REC.bytes[0] = (byte) (parmText.length >> 8);
            s_CUST_REC.bytes[1] = (byte) parmText.length;
            System.arraycopy(parmText, 0, s_CUST_REC.bytes, 2, Math.min(parmText.length, s_CUST_REC.bytes.length - 2));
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
        p000Main();
        p100ValidateTran();
        p200ProcessTran();
        p300ProcessCpuCrunch();
        p310CrunchLoop();
    }

    /** 000-MAIN. */
    private void p000Main() {
        // MOVE 'Y' TO TRAN-OK
        Cobol.move("Y", tranOk, CS);
        // MOVE SPACES TO TRAN-MSG
        Cobol.moveFigurative(Figurative.SPACES, tranMsg, CS);
        // IF TRAN-CODE = 'CRUNCH '
        if (Cobol.compare(tranCode, "CRUNCH ", CS) == 0) {
            // PERFORM 300-PROCESS-CPU-CRUNCH
            p300ProcessCpuCrunch();
        } else {
            // PERFORM 100-VALIDATE-TRAN
            p100ValidateTran();
            // IF TRAN-OK = 'Y'
            if (Cobol.compare(tranOk, "Y", CS) == 0) {
                // PERFORM 200-PROCESS-TRAN
                p200ProcessTran();
            }
        }
        // GOBACK
        if (true) throw new Goback();
    }

    /** 100-VALIDATE-TRAN. */
    private void p100ValidateTran() {
        // EVALUATE TRAN-CODE
        if ((Cobol.compare(tranCode, "UPDATE ", CS) == 0)) {
            // CONTINUE
        } else if (true) {
            // MOVE 'N' TO TRAN-OK
            Cobol.move("N", tranOk, CS);
            // MOVE 'REQUEST TYPE IS INVALID' TO TRAN-MSG
            Cobol.move("REQUEST TYPE IS INVALID", tranMsg, CS);
        }
        // EVALUATE TRAN-FIELD-NAME
        if ((Cobol.compare(tranFieldName, "BALANCE ", CS) == 0) || (Cobol.compare(tranFieldName, "ORDERS  ", CS) == 0)) {
            // IF TRAN-UPDATE-NUM-HH NOT NUMERIC
            if (!(Cobol.isNumeric(tranUpdateNumHh, CS))) {
                // MOVE 0 TO TRAN-UPDATE-NUM-HH
                Cobol.move(D0, tranUpdateNumHh, CS);
            }
            // MOVE 'N' TO WS-UPDATE-NUM-NEG
            wsUpdateNumNeg = "N";
            // IF TRAN-UPDATE-NUMX1 = '-'
            if (Cobol.compare(tranUpdateNumx1, "-", CS) == 0) {
                // MOVE 'Y' TO WS-UPDATE-NUM-NEG
                wsUpdateNumNeg = "Y";
                // MOVE '0' TO TRAN-UPDATE-NUMX1
                Cobol.move("0", tranUpdateNumx1, CS);
            }
            // IF TRAN-UPDATE-NUMX1 = '+'
            if (Cobol.compare(tranUpdateNumx1, "+", CS) == 0) {
                // MOVE '0' TO TRAN-UPDATE-NUMX1
                Cobol.move("0", tranUpdateNumx1, CS);
            }
            // IF TRAN-UPDATE-NUM NOT NUMERIC
            if (!(Cobol.isNumeric(tranUpdateNum, CS))) {
                // MOVE 'N' TO TRAN-OK
                Cobol.move("N", tranOk, CS);
                // MOVE 'DATA IS NOT NUMERIC' TO TRAN-MSG
                Cobol.move("DATA IS NOT NUMERIC", tranMsg, CS);
            } else {
                // MOVE TRAN-UPDATE-NUM TO WS-UPDATE-NUM
                Cobol.move(tranUpdateNum, wsUpdateNum, CS);
                // IF WS-UPDATE-NUM-NEG = 'Y'
                if (wsUpdateNumNeg.equals("Y")) {
                    // COMPUTE WS-UPDATE-NUM = WS-UPDATE-NUM * -1
                    BigDecimal v1 = Cobol.multiply(Cobol.num(wsUpdateNum, CS), DC_M1);
                    Cobol.store(wsUpdateNum, v1, false, CS);
                }
            }
        }
        // EVALUATE TRAN-ACTION
        if ((Cobol.compare(tranAction, "REPLACE ", CS) == 0) || (Cobol.compare(tranAction, "ADD     ", CS) == 0)) {
            // CONTINUE
        } else if (true) {
            // MOVE 'N' TO TRAN-OK
            Cobol.move("N", tranOk, CS);
            // MOVE 'INVALID ACTION CODE ' TO TRAN-MSG
            Cobol.move("INVALID ACTION CODE   ", tranMsg, CS);
        }
    }

    /** 200-PROCESS-TRAN. */
    private void p200ProcessTran() {
        // EVALUATE TRAN-FIELD-NAME
        if ((Cobol.compare(tranFieldName, "NAME    ", CS) == 0)) {
            // MOVE TRAN-UPDATE-DATA TO CUST-NAME
            Cobol.move(tranUpdateData, custName, CS);
            // COMPUTE TRAN-COUNT = TRAN-COUNT + 1
            BigDecimal v2 = Cobol.add(tranCount, DC_1);
            tranCount = Cobol.packed(v2, 5, 0, false, false, CS);
        } else if ((Cobol.compare(tranFieldName, "BALANCE ", CS) == 0)) {
            // EVALUATE TRAN-ACTION
            if ((Cobol.compare(tranAction, "REPLACE", CS) == 0)) {
                // MOVE WS-UPDATE-NUM TO CUST-ACCT-BALANCE
                Cobol.move(wsUpdateNum, custAcctBalance, CS);
                // COMPUTE TRAN-COUNT = TRAN-COUNT + 1
                BigDecimal v3 = Cobol.add(tranCount, DC_1);
                tranCount = Cobol.packed(v3, 5, 0, false, false, CS);
            } else if ((Cobol.compare(tranAction, "ADD     ", CS) == 0)) {
                // COMPUTE CUST-ACCT-BALANCE = CUST-ACCT-BALANCE + WS-UPDATE-NUM
                BigDecimal v4 = Cobol.num(custAcctBalance, CS).add(Cobol.num(wsUpdateNum, CS));
                Cobol.store(custAcctBalance, v4, false, CS);
                // COMPUTE TRAN-COUNT = TRAN-COUNT + 1
                BigDecimal v5 = Cobol.add(tranCount, DC_1);
                tranCount = Cobol.packed(v5, 5, 0, false, false, CS);
            }
        } else if ((Cobol.compare(tranFieldName, "ORDERS  ", CS) == 0)) {
            // EVALUATE TRAN-ACTION
            if ((Cobol.compare(tranAction, "REPLACE", CS) == 0)) {
                // MOVE WS-UPDATE-NUM TO CUST-ORDERS-YTD
                Cobol.move(wsUpdateNum, custOrdersYtd, CS);
                // COMPUTE TRAN-COUNT = TRAN-COUNT + 1
                BigDecimal v6 = Cobol.add(tranCount, DC_1);
                tranCount = Cobol.packed(v6, 5, 0, false, false, CS);
            } else if ((Cobol.compare(tranAction, "ADD     ", CS) == 0)) {
                // COMPUTE CUST-ORDERS-YTD = CUST-ORDERS-YTD + WS-UPDATE-NUM
                BigDecimal v7 = Cobol.num(custOrdersYtd, CS).add(Cobol.num(wsUpdateNum, CS));
                Cobol.store(custOrdersYtd, v7, false, CS);
                // COMPUTE TRAN-COUNT = TRAN-COUNT + 1
                BigDecimal v8 = Cobol.add(tranCount, DC_1);
                tranCount = Cobol.packed(v8, 5, 0, false, false, CS);
            }
        } else if (true) {
            // MOVE 'N' TO TRAN-OK
            Cobol.move("N", tranOk, CS);
            // MOVE 'FIELD NAME INVALID' TO TRAN-MSG
            Cobol.move("FIELD NAME INVALID", tranMsg, CS);
        }
    }

    /** 300-PROCESS-CPU-CRUNCH. */
    private void p300ProcessCpuCrunch() {
        // MOVE 0 TO LOOP-COUNT
        loopCount = 0L;
        // PERFORM 310-CRUNCH-LOOP UNTIL LOOP-COUNT > CRUNCH-CPU-LOOPS
        while (!(BigDecimal.valueOf(loopCount).compareTo(Cobol.num(crunchCpuLoops, CS)) > 0)) {
            p310CrunchLoop();
        }
    }

    /** 310-CRUNCH-LOOP. */
    private void p310CrunchLoop() {
        // MOVE 0 TO WORK-SUM
        BigDecimal workSum = Cobol.zoned(D0, 16, 0, false, false, CS);
        // MOVE 1 TO MONTH-SUB
        Cobol.move(D1, monthSub, CS);
        // PERFORM VARYING MONTH-SUB FROM 1 BY 1 UNTIL(MONTH-SUB > 12)
        Cobol.move(D1, monthSub, CS);
        while (!(Cobol.cmpNum(monthSub, CS).compareTo(D12) > 0)) {
            // IF CUST-MONTH(MONTH-SUB) IS NOT NUMERIC
            if (!(Cobol.isNumeric(custMonth.at(Cobol.num(monthSub, CS).intValue(), 9), CS))) {
                // MOVE 0 TO CUST-MONTH(MONTH-SUB)
                Cobol.move(D0, custMonth.at(Cobol.num(monthSub, CS).intValue(), 9), CS);
            }
            // COMPUTE WORK-SUM = WORK-SUM + CUST-MONTH(MONTH-SUB)
            BigDecimal v9 = workSum.add(Cobol.num(custMonth.at(Cobol.num(monthSub, CS).intValue(), 9), CS));
            workSum = Cobol.zoned(v9, 16, 0, false, false, CS);
            Cobol.store(monthSub, Cobol.receiverNum(monthSub, CS).add(D1), false, CS);
        }
        // COMPUTE MONTH-AVERAGE = WORK-SUM / 12
        BigDecimal v10 = Cobol.divide(workSum, DC_12);
        if (!Cobol.isNan(v10)) monthAverage = Cobol.zoned(v10, 16, 0, false, false, CS);
        // COMPUTE LOOP-COUNT = LOOP-COUNT + 1
        BigDecimal v11 = Cobol.add(BigDecimal.valueOf(loopCount), DC_1);
        loopCount = Cobol.binary(v11, 8, true, false, CS);
    }

}
