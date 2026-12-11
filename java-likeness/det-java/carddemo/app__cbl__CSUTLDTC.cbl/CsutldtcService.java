// gitgalaxy-det-port: COBOL CSUTLDTC (CSUTLDTC.cbl), translated by rule, statement for statement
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
import com.gitgalaxy.modernized.call.CobolRef;
import java.math.BigDecimal;
import java.nio.charset.Charset;
import java.util.Base64;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * CSUTLDTC: a deterministic port (gitgalaxy/tools/cobol_to_java/det). Storage is the program's own bytes;
 * each statement is the runtime's (cobolrt) rule for it; untranslated statements throw Hole.
 * Statements: 27, translated 27, holes 0.
 */
@Service
public class CsutldtcService extends DetProgram implements CsutldtcServicePort {

    private static final Charset CS = Cobol.recordCharset(CobolRecords.charset());
    public static final String COBOLRT_VERSION = "0.1.0";
    public static final CobolProfile PROFILE = new CobolProfile(CobolProfile.TruncMode.STD, CobolProfile.NumprocMode.NOPFD, CobolProfile.ArithMode.COMPAT, false, false, false, "IBM037", CobolProfile.ZonedataMode.PFD);
    private static final BigDecimal D0 = new BigDecimal("0");

    private static final byte[] IMAGE_s_WS_DATE_TO_TEST = Base64.getDecoder().decode(String.join("",
            "AAAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_WS_DATE_FORMAT = Base64.getDecoder().decode(String.join("",
            "AAAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_OUTPUT_LILLIAN = Base64.getDecoder().decode(String.join("",
            "AAAAAA=="));
    private static final byte[] IMAGE_s_WS_MESSAGE = Base64.getDecoder().decode(String.join("",
            "ICAgIE1lc2cgQ29kZTogICAgICAgICAgICAgICAgICAgICAgVHN0RGF0ZTogICAgICAgICAgICBNYXNrIHVzZWQ6ICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_FEEDBACK_CODE = Base64.getDecoder().decode(String.join("",
            "AAAAACAgICAAAAAA"));
    private static final byte[] IMAGE_s_LS_DATE = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_LS_DATE_FORMAT = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_LS_RESULT = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_GG_RETURN_CODE = Base64.getDecoder().decode(String.join("",
            "AAA="));
    private final Storage s_WS_DATE_TO_TEST = new Storage(IMAGE_s_WS_DATE_TO_TEST.length);
    private final Storage s_WS_DATE_FORMAT = new Storage(IMAGE_s_WS_DATE_FORMAT.length);
    private final Storage s_OUTPUT_LILLIAN = new Storage(IMAGE_s_OUTPUT_LILLIAN.length);
    private final Storage s_WS_MESSAGE = new Storage(IMAGE_s_WS_MESSAGE.length);
    private final Storage s_FEEDBACK_CODE = new Storage(IMAGE_s_FEEDBACK_CODE.length);
    private final Storage s_LS_DATE = new Storage(IMAGE_s_LS_DATE.length);
    private final Storage s_LS_DATE_FORMAT = new Storage(IMAGE_s_LS_DATE_FORMAT.length);
    private final Storage s_LS_RESULT = new Storage(IMAGE_s_LS_RESULT.length);
    private final Storage s_GG_RETURN_CODE = new Storage(IMAGE_s_GG_RETURN_CODE.length);

    private final Field wsDateToTest = Field.group(s_WS_DATE_TO_TEST, 0, 258);
    private final Field vstringLength = Field.binary(s_WS_DATE_TO_TEST, 0, 4, 0, true, false);
    private final Field vstringText = Field.group(s_WS_DATE_TO_TEST, 2, 256);
    private final Field vstringChar = Field.alphanumeric(s_WS_DATE_TO_TEST, 2, 1, false);
    private final Field wsDateFormat = Field.group(s_WS_DATE_FORMAT, 0, 258);
    private final Field vstringLength2 = Field.binary(s_WS_DATE_FORMAT, 0, 4, 0, true, false);
    private final Field vstringText2 = Field.group(s_WS_DATE_FORMAT, 2, 256);
    private final Field vstringChar2 = Field.alphanumeric(s_WS_DATE_FORMAT, 2, 1, false);
    private final Field outputLillian = Field.binary(s_OUTPUT_LILLIAN, 0, 9, 0, true, false);
    private final Field wsMessage = Field.group(s_WS_MESSAGE, 0, 80);
    private final Field wsSeverity = Field.alphanumeric(s_WS_MESSAGE, 0, 4, false);
    private final Field wsSeverityN = Field.zoned(s_WS_MESSAGE, 0, 4, 0, false, false, false);
    private final Field filler13 = Field.alphanumeric(s_WS_MESSAGE, 4, 11, false);
    private final Field wsMsgNo = Field.alphanumeric(s_WS_MESSAGE, 15, 4, false);
    private final Field wsMsgNoN = Field.zoned(s_WS_MESSAGE, 15, 4, 0, false, false, false);
    private final Field filler16 = Field.alphanumeric(s_WS_MESSAGE, 19, 1, false);
    private final Field filler18 = Field.alphanumeric(s_WS_MESSAGE, 35, 1, false);
    private final Field filler19 = Field.alphanumeric(s_WS_MESSAGE, 36, 9, false);
    private final Field filler21 = Field.alphanumeric(s_WS_MESSAGE, 55, 1, false);
    private final Field filler22 = Field.alphanumeric(s_WS_MESSAGE, 56, 10, false);
    private final Field filler24 = Field.alphanumeric(s_WS_MESSAGE, 76, 1, false);
    private final Field filler25 = Field.alphanumeric(s_WS_MESSAGE, 77, 3, false);
    private final Field feedbackCode = Field.group(s_FEEDBACK_CODE, 0, 12);
    private final Field feedbackTokenValue = Field.group(s_FEEDBACK_CODE, 0, 8);
    private final Field case1ConditionId = Field.group(s_FEEDBACK_CODE, 0, 4);
    private final Field severity = Field.binary(s_FEEDBACK_CODE, 0, 4, 0, true, false);
    private final Field msgNo = Field.binary(s_FEEDBACK_CODE, 2, 4, 0, true, false);
    private final Field case2ConditionId = Field.group(s_FEEDBACK_CODE, 0, 4);
    private final Field classCode = Field.binary(s_FEEDBACK_CODE, 0, 4, 0, true, false);
    private final Field causeCode = Field.binary(s_FEEDBACK_CODE, 2, 4, 0, true, false);
    private final Field lsDate = Field.alphanumeric(s_LS_DATE, 0, 10, false);
    private final Field lsDateFormat = Field.alphanumeric(s_LS_DATE_FORMAT, 0, 10, false);
    private final Field lsResult = Field.alphanumeric(s_LS_RESULT, 0, 80, false);
    private final Field ggReturnCode = Field.binary(s_GG_RETURN_CODE, 0, 4, 0, true, false);
    private String wsResult;  // WS-RESULT PIC X(15)
    private String wsDate;  // WS-DATE PIC X(10)
    private String wsDateFmt;  // WS-DATE-FMT PIC X(10)
    private String caseSevCtl;  // CASE-SEV-CTL PIC X
    private String facilityId;  // FACILITY-ID PIC XXX
    private long iSInfo;  // I-S-INFO PIC S9(9) BINARY
    /** WS-MESSAGE's bytes, its typed fields written into them first. */
    private Field pack_wsMessage() {
        Cobol.putText(Field.alphanumeric(s_WS_MESSAGE, 20, 15, false), wsResult, CS);
        Cobol.putText(Field.alphanumeric(s_WS_MESSAGE, 45, 10, false), wsDate, CS);
        Cobol.putText(Field.alphanumeric(s_WS_MESSAGE, 66, 10, false), wsDateFmt, CS);
        return wsMessage;
    }

    /** WS-MESSAGE's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_wsMessage() {
        wsResult = Cobol.text(Field.alphanumeric(s_WS_MESSAGE, 20, 15, false), CS);
        wsDate = Cobol.text(Field.alphanumeric(s_WS_MESSAGE, 45, 10, false), CS);
        wsDateFmt = Cobol.text(Field.alphanumeric(s_WS_MESSAGE, 66, 10, false), CS);
    }

    /** FEEDBACK-CODE's bytes, its typed fields written into them first. */
    private Field pack_feedbackCode() {
        Cobol.putText(Field.alphanumeric(s_FEEDBACK_CODE, 4, 1, false), caseSevCtl, CS);
        Cobol.putText(Field.alphanumeric(s_FEEDBACK_CODE, 5, 3, false), facilityId, CS);
        Cobol.putBinary(Field.binary(s_FEEDBACK_CODE, 8, 9, 0, true, false), iSInfo);
        return feedbackCode;
    }

    /** FEEDBACK-CODE's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_feedbackCode() {
        caseSevCtl = Cobol.text(Field.alphanumeric(s_FEEDBACK_CODE, 4, 1, false), CS);
        facilityId = Cobol.text(Field.alphanumeric(s_FEEDBACK_CODE, 5, 3, false), CS);
        iSInfo = Cobol.num(Field.binary(s_FEEDBACK_CODE, 8, 9, 0, true, false), CS).longValue();
    }

    /** FEEDBACK-TOKEN-VALUE's bytes, its typed fields written into them first. */
    private Field pack_feedbackTokenValue() {
        Cobol.putText(Field.alphanumeric(s_FEEDBACK_CODE, 4, 1, false), caseSevCtl, CS);
        Cobol.putText(Field.alphanumeric(s_FEEDBACK_CODE, 5, 3, false), facilityId, CS);
        return feedbackTokenValue;
    }

    /** FEEDBACK-TOKEN-VALUE's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_feedbackTokenValue() {
        caseSevCtl = Cobol.text(Field.alphanumeric(s_FEEDBACK_CODE, 4, 1, false), CS);
        facilityId = Cobol.text(Field.alphanumeric(s_FEEDBACK_CODE, 5, 3, false), CS);
    }



    private final DatasetResolver datasets;
    private final CobolFiles files;
    private final MainframeClock clock;

    public CsutldtcService(DatasetResolver datasets, CobolFiles files, MainframeClock clock) {
        this.datasets = datasets;
        this.files = files;
        this.clock = clock;
        initialState();
    }

    /** WORKING-STORAGE (and every storage) as its VALUE clauses set it: each entry point starts from here. */
    private void initialState() {
        System.arraycopy(IMAGE_s_WS_DATE_TO_TEST, 0, s_WS_DATE_TO_TEST.bytes, 0, IMAGE_s_WS_DATE_TO_TEST.length);
        System.arraycopy(IMAGE_s_WS_DATE_FORMAT, 0, s_WS_DATE_FORMAT.bytes, 0, IMAGE_s_WS_DATE_FORMAT.length);
        System.arraycopy(IMAGE_s_OUTPUT_LILLIAN, 0, s_OUTPUT_LILLIAN.bytes, 0, IMAGE_s_OUTPUT_LILLIAN.length);
        System.arraycopy(IMAGE_s_WS_MESSAGE, 0, s_WS_MESSAGE.bytes, 0, IMAGE_s_WS_MESSAGE.length);
        System.arraycopy(IMAGE_s_FEEDBACK_CODE, 0, s_FEEDBACK_CODE.bytes, 0, IMAGE_s_FEEDBACK_CODE.length);
        System.arraycopy(IMAGE_s_LS_DATE, 0, s_LS_DATE.bytes, 0, IMAGE_s_LS_DATE.length);
        System.arraycopy(IMAGE_s_LS_DATE_FORMAT, 0, s_LS_DATE_FORMAT.bytes, 0, IMAGE_s_LS_DATE_FORMAT.length);
        System.arraycopy(IMAGE_s_LS_RESULT, 0, s_LS_RESULT.bytes, 0, IMAGE_s_LS_RESULT.length);
        System.arraycopy(IMAGE_s_GG_RETURN_CODE, 0, s_GG_RETURN_CODE.bytes, 0, IMAGE_s_GG_RETURN_CODE.length);
        wsResult = "               ";
        wsDate = "          ";
        wsDateFmt = "          ";
        caseSevCtl = " ";
        facilityId = "   ";
        iSInfo = 0L;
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

    private byte[][] callAreas;  // #4778: the next handleCall's items as bytes (withCallAreas)

    /** #4778: the next handleCall's USING items as their caller's bytes too, one array per item, BY
     *  REFERENCE: the program runs over them -- every byte, those no DTO property names too -- and leaves
     *  its result there as well as in the objects. */
    public void withCallAreas(byte[]... areas) {
        this.callAreas = areas;
    }

    public int handleCall(CobolRef<String> arg1, CobolRef<String> arg2, CobolRef<String> arg3) {
        boolean truncBefore = Cobol.swapTruncBinary(true);  // TRUNC(STD)
        boolean pfdBefore = Cobol.swapNumprocPfd(false);  // NUMPROC(NOPFD)
        try {
            byte[][] areas = callAreas;
            callAreas = null;
            if (areas != null) {
                System.arraycopy(areas[0], 0, lsDate.storage().bytes, lsDate.offset(), Math.min(areas[0].length, lsDate.length()));
                System.arraycopy(areas[1], 0, lsDateFormat.storage().bytes, lsDateFormat.offset(), Math.min(areas[1].length, lsDateFormat.length()));
                System.arraycopy(areas[2], 0, lsResult.storage().bytes, lsResult.offset(), Math.min(areas[2].length, lsResult.length()));
            } else {
                Cobol.move(arg1.get() == null ? "" : arg1.get(), lsDate, CS);
                Cobol.move(arg2.get() == null ? "" : arg2.get(), lsDateFormat, CS);
                Cobol.move(arg3.get() == null ? "" : arg3.get(), lsResult, CS);
            }
            try {
                runAll();
            } catch (Goback g) {
                // GOBACK
            }
            if (areas != null) {
                System.arraycopy(lsDate.storage().bytes, lsDate.offset(), areas[0], 0, Math.min(areas[0].length, lsDate.length()));
                System.arraycopy(lsDateFormat.storage().bytes, lsDateFormat.offset(), areas[1], 0, Math.min(areas[1].length, lsDateFormat.length()));
                System.arraycopy(lsResult.storage().bytes, lsResult.offset(), areas[2], 0, Math.min(areas[2].length, lsResult.length()));
            }
            arg1.set(Cobol.text(lsDate, CS));
            arg2.set(Cobol.text(lsDateFormat, CS));
            arg3.set(Cobol.text(lsResult, CS));
            return Cobol.num(ggReturnCode, CS).intValue();
        } finally {
            Cobol.swapTruncBinary(truncBefore);
            Cobol.swapNumprocPfd(pfdBefore);
        }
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
            s_LS_DATE.bytes[0] = (byte) (parmText.length >> 8);
            s_LS_DATE.bytes[1] = (byte) parmText.length;
            System.arraycopy(parmText, 0, s_LS_DATE.bytes, 2, Math.min(parmText.length, s_LS_DATE.bytes.length - 2));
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
        a000Main();
    }

    /** (MAIN). */
    private void main() {
        // INITIALIZE WS-MESSAGE
        pack_wsMessage();
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(wsMessage.storage(), wsMessage.offset() + 0, 4, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(wsMessage.storage(), wsMessage.offset() + 15, 4, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(wsMessage.storage(), wsMessage.offset() + 20, 15, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(wsMessage.storage(), wsMessage.offset() + 45, 10, false), CS);
        Cobol.moveFigurative(Figurative.SPACES, Field.alphanumeric(wsMessage.storage(), wsMessage.offset() + 66, 10, false), CS);
        unpack_wsMessage();
        // MOVE SPACES TO WS-DATE
        wsDate = "          ";
        // PERFORM A000-MAIN THRU A000-MAIN-EXIT
        a000Main();
        // MOVE WS-MESSAGE TO LS-RESULT
        pack_wsMessage();
        Cobol.move(wsMessage, lsResult, CS);
        // MOVE WS-SEVERITY-N TO RETURN-CODE
        Cobol.move(wsSeverityN, ggReturnCode, CS);
        // EXIT PROGRAM
        if (true) throw new Goback();
    }

    /** A000-MAIN. */
    private void a000Main() {
        // MOVE LENGTH OF LS-DATE TO VSTRING-LENGTH OF WS-DATE-TO-TEST
        Cobol.move(BigDecimal.valueOf(10), vstringLength, CS);
        // MOVE LS-DATE TO VSTRING-TEXT OF WS-DATE-TO-TEST WS-DATE
        Cobol.move(lsDate, vstringText, CS);
        wsDate = Cobol.moveText(lsDate, 10, CS);
        // MOVE LENGTH OF LS-DATE-FORMAT TO VSTRING-LENGTH OF WS-DATE-FORMAT
        Cobol.move(BigDecimal.valueOf(10), vstringLength2, CS);
        // MOVE LS-DATE-FORMAT TO VSTRING-TEXT OF WS-DATE-FORMAT WS-DATE-FMT
        Cobol.move(lsDateFormat, vstringText2, CS);
        wsDateFmt = Cobol.moveText(lsDateFormat, 10, CS);
        // MOVE 0 TO OUTPUT-LILLIAN
        Cobol.move(D0, outputLillian, CS);
        // CALL "CEEDAYS" USING WS-DATE-TO-TEST, WS-DATE-FORMAT, OUTPUT-LILLIAN, FEEDBACK-CODE
        pack_feedbackCode();
        com.gitgalaxy.modernized.cobolrt.le.Ceedays.call(wsDateToTest, wsDateFormat, outputLillian, feedbackCode);
        unpack_feedbackCode();
        // MOVE WS-DATE-TO-TEST TO WS-DATE
        wsDate = Cobol.moveText(wsDateToTest, 10, CS);
        // MOVE SEVERITY OF FEEDBACK-CODE TO WS-SEVERITY-N
        Cobol.move(severity, wsSeverityN, CS);
        // MOVE MSG-NO OF FEEDBACK-CODE TO WS-MSG-NO-N
        Cobol.move(msgNo, wsMsgNoN, CS);
        // EVALUATE TRUE
        if ((isFcInvalidDate())) {
            // MOVE 'Date is valid' TO WS-RESULT
            wsResult = "Date is valid  ";
        } else if ((isFcInsufficientData())) {
            // MOVE 'Insufficient' TO WS-RESULT
            wsResult = "Insufficient   ";
        } else if ((isFcBadDateValue())) {
            // MOVE 'Datevalue error' TO WS-RESULT
            wsResult = "Datevalue error";
        } else if ((isFcInvalidEra())) {
            // MOVE 'Invalid Era ' TO WS-RESULT
            wsResult = "Invalid Era    ";
        } else if ((isFcUnsuppRange())) {
            // MOVE 'Unsupp. Range ' TO WS-RESULT
            wsResult = "Unsupp. Range  ";
        } else if ((isFcInvalidMonth())) {
            // MOVE 'Invalid month ' TO WS-RESULT
            wsResult = "Invalid month  ";
        } else if ((isFcBadPicString())) {
            // MOVE 'Bad Pic String ' TO WS-RESULT
            wsResult = "Bad Pic String ";
        } else if ((isFcNonNumericData())) {
            // MOVE 'Nonnumeric data' TO WS-RESULT
            wsResult = "Nonnumeric data";
        } else if ((isFcYearInEraZero())) {
            // MOVE 'YearInEra is 0 ' TO WS-RESULT
            wsResult = "YearInEra is 0 ";
        } else if (true) {
            // MOVE 'Date is invalid' TO WS-RESULT
            wsResult = "Date is invalid";
        }
    }

    /** A000-MAIN-EXIT. */
    private void a000MainExit() {
        // EXIT
    }

    /** 88 FC-INVALID-DATE of FEEDBACK-TOKEN-VALUE. */
    private boolean isFcInvalidDate() { return Cobol.compare(feedbackTokenValue, Cobol.hex("\000\000\000\000\000\000\000\000", CS), CS) == 0; }

    /** 88 FC-INSUFFICIENT-DATA of FEEDBACK-TOKEN-VALUE. */
    private boolean isFcInsufficientData() { return Cobol.compare(feedbackTokenValue, Cobol.hex("\000\003\011\313Y\303\305\305", CS), CS) == 0; }

    /** 88 FC-BAD-DATE-VALUE of FEEDBACK-TOKEN-VALUE. */
    private boolean isFcBadDateValue() { return Cobol.compare(feedbackTokenValue, Cobol.hex("\000\003\011\314Y\303\305\305", CS), CS) == 0; }

    /** 88 FC-INVALID-ERA of FEEDBACK-TOKEN-VALUE. */
    private boolean isFcInvalidEra() { return Cobol.compare(feedbackTokenValue, Cobol.hex("\000\003\011\315Y\303\305\305", CS), CS) == 0; }

    /** 88 FC-UNSUPP-RANGE of FEEDBACK-TOKEN-VALUE. */
    private boolean isFcUnsuppRange() { return Cobol.compare(feedbackTokenValue, Cobol.hex("\000\003\011\321Y\303\305\305", CS), CS) == 0; }

    /** 88 FC-INVALID-MONTH of FEEDBACK-TOKEN-VALUE. */
    private boolean isFcInvalidMonth() { return Cobol.compare(feedbackTokenValue, Cobol.hex("\000\003\011\325Y\303\305\305", CS), CS) == 0; }

    /** 88 FC-BAD-PIC-STRING of FEEDBACK-TOKEN-VALUE. */
    private boolean isFcBadPicString() { return Cobol.compare(feedbackTokenValue, Cobol.hex("\000\003\011\326Y\303\305\305", CS), CS) == 0; }

    /** 88 FC-NON-NUMERIC-DATA of FEEDBACK-TOKEN-VALUE. */
    private boolean isFcNonNumericData() { return Cobol.compare(feedbackTokenValue, Cobol.hex("\000\003\011\330Y\303\305\305", CS), CS) == 0; }

    /** 88 FC-YEAR-IN-ERA-ZERO of FEEDBACK-TOKEN-VALUE. */
    private boolean isFcYearInEraZero() { return Cobol.compare(feedbackTokenValue, Cobol.hex("\000\003\011\331Y\303\305\305", CS), CS) == 0; }

}
