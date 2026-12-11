// gitgalaxy-det-port: COBOL COBTUPDT (COBTUPDT.cbl), translated by rule, statement for statement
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
import com.gitgalaxy.modernized.cobolrt.sql.DetSql;
import com.gitgalaxy.modernized.repository.db2.TransactionTypeRepository;
import java.math.BigDecimal;
import java.nio.charset.Charset;
import java.util.Base64;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * COBTUPDT: a deterministic port (gitgalaxy/tools/cobol_to_java/det). Storage is the program's own bytes;
 * each statement is the runtime's (cobolrt) rule for it; untranslated statements throw Hole.
 * Statements: 58, translated 58, holes 0.
 */
@Service
public class CobtupdtService extends DetProgram implements CobtupdtServicePort {

    private static final Charset CS = Cobol.recordCharset(CobolRecords.charset());
    public static final String COBOLRT_VERSION = "0.1.0";
    public static final CobolProfile PROFILE = new CobolProfile(CobolProfile.TruncMode.STD, CobolProfile.NumprocMode.NOPFD, CobolProfile.ArithMode.COMPAT, false, false, false, "IBM037", CobolProfile.ZonedataMode.PFD);
    private static final BigDecimal D4 = new BigDecimal("4");

    private static final byte[] IMAGE_s_WS_INPUT_VARS = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_SQLCA = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAAAAAAAAAAAAAAICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAICAgICAgICAgICAgICAgIA=="));
    private static final byte[] IMAGE_s_DCLTRANSACTION_TYPE = Base64.getDecoder().decode(String.join("",
            "ICAAACAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_FLAGS = Base64.getDecoder().decode(String.join("",
            "IA=="));
    private static final byte[] IMAGE_s_WORKING_VARIABLES = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_WS_MISC_VARS = Base64.getDecoder().decode(String.join("",
            "ICAgICA="));
    private static final byte[] IMAGE_s_WS_INF_STATUS = Base64.getDecoder().decode(String.join("",
            "ICA="));
    private static final byte[] IMAGE_s_WS_INPUT_REC = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_GG_RETURN_CODE = Base64.getDecoder().decode(String.join("",
            "AAA="));
    private final Storage s_WS_INPUT_VARS = new Storage(IMAGE_s_WS_INPUT_VARS.length);
    private final Storage s_SQLCA = new Storage(IMAGE_s_SQLCA.length);
    private final Storage s_DCLTRANSACTION_TYPE = new Storage(IMAGE_s_DCLTRANSACTION_TYPE.length);
    private final Storage s_FLAGS = new Storage(IMAGE_s_FLAGS.length);
    private final Storage s_WORKING_VARIABLES = new Storage(IMAGE_s_WORKING_VARIABLES.length);
    private final Storage s_WS_MISC_VARS = new Storage(IMAGE_s_WS_MISC_VARS.length);
    private final Storage s_WS_INF_STATUS = new Storage(IMAGE_s_WS_INF_STATUS.length);
    private final Storage s_WS_INPUT_REC = new Storage(IMAGE_s_WS_INPUT_REC.length);
    private final Storage s_GG_RETURN_CODE = new Storage(IMAGE_s_GG_RETURN_CODE.length);

    private final Field wsInputVars = Field.group(s_WS_INPUT_VARS, 0, 53);
    private final Field inputType = Field.alphanumeric(s_WS_INPUT_VARS, 0, 1, false);
    private final Field inputTrNumber = Field.alphanumeric(s_WS_INPUT_VARS, 1, 2, false);
    private final Field inputTrDesc = Field.alphanumeric(s_WS_INPUT_VARS, 3, 50, false);
    private final Field sqlca = Field.group(s_SQLCA, 0, 136);
    private final Field sqlerrm = Field.group(s_SQLCA, 16, 72);
    private final Field sqlerrd = Field.binary(s_SQLCA, 96, 9, 0, true, true);
    private final Field sqlwarn = Field.group(s_SQLCA, 120, 11);
    private final Field dcltransactionType = Field.group(s_DCLTRANSACTION_TYPE, 0, 54);
    private final Field dclTrDescription = Field.group(s_DCLTRANSACTION_TYPE, 2, 52);
    private final Field flags = Field.group(s_FLAGS, 0, 1);
    private final Field workingVariables = Field.group(s_WORKING_VARIABLES, 0, 80);
    private final Field wsReturnMsg = Field.alphanumeric(s_WORKING_VARIABLES, 0, 80, false);
    private final Field wsMiscVars = Field.group(s_WS_MISC_VARS, 0, 5);
    private final Field wsVarSqlcode = Field.numericEdited(s_WS_MISC_VARS, 0, 5, "----9", false);
    private final Field wsInfStatus = Field.group(s_WS_INF_STATUS, 0, 2);
    private final Field wsInfStat1 = Field.alphanumeric(s_WS_INF_STATUS, 0, 1, false);
    private final Field wsInfStat2 = Field.alphanumeric(s_WS_INF_STATUS, 1, 1, false);
    private final Field wsInputRec = Field.group(s_WS_INPUT_REC, 0, 53);
    private final Field inputRecType = Field.alphanumeric(s_WS_INPUT_REC, 0, 1, false);
    private final Field inputRecNumber = Field.alphanumeric(s_WS_INPUT_REC, 1, 2, false);
    private final Field inputRecDesc = Field.alphanumeric(s_WS_INPUT_REC, 3, 50, false);
    private final Field ggReturnCode = Field.binary(s_GG_RETURN_CODE, 0, 4, 0, true, false);
    private String sqlcaid;  // SQLCAID PIC X(8)
    private long sqlcabc;  // SQLCABC PIC S9(9) COMP-5
    private long sqlcode;  // SQLCODE PIC S9(9) COMP-5
    private long sqlerrml;  // SQLERRML PIC S9(4) COMP-5
    private String sqlerrmc;  // SQLERRMC PIC X(70)
    private String sqlerrp;  // SQLERRP PIC X(8)
    private String sqlwarn0;  // SQLWARN0 PIC X
    private String sqlwarn1;  // SQLWARN1 PIC X
    private String sqlwarn2;  // SQLWARN2 PIC X
    private String sqlwarn3;  // SQLWARN3 PIC X
    private String sqlwarn4;  // SQLWARN4 PIC X
    private String sqlwarn5;  // SQLWARN5 PIC X
    private String sqlwarn6;  // SQLWARN6 PIC X
    private String sqlwarn7;  // SQLWARN7 PIC X
    private String sqlwarn8;  // SQLWARN8 PIC X
    private String sqlwarn9;  // SQLWARN9 PIC X
    private String sqlwarna;  // SQLWARNA PIC X
    private String sqlstate;  // SQLSTATE PIC X(5)
    private String dclTrType;  // DCL-TR-TYPE PIC X(2)
    private long dclTrDescriptionLen;  // DCL-TR-DESCRIPTION-LEN PIC S9(4) BINARY
    private String dclTrDescriptionText;  // DCL-TR-DESCRIPTION-TEXT PIC X(50)
    private String lastrec;  // LASTREC PIC X(1)
    /** SQLCA's bytes, its typed fields written into them first. */
    private Field pack_sqlca() {
        Cobol.putText(Field.alphanumeric(s_SQLCA, 0, 8, false), sqlcaid, CS);
        Cobol.putBinary(Field.binary(s_SQLCA, 8, 9, 0, true, true), sqlcabc);
        Cobol.putBinary(Field.binary(s_SQLCA, 12, 9, 0, true, true), sqlcode);
        Cobol.putBinary(Field.binary(s_SQLCA, 16, 4, 0, true, true), sqlerrml);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 18, 70, false), sqlerrmc, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 88, 8, false), sqlerrp, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 120, 1, false), sqlwarn0, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 121, 1, false), sqlwarn1, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 122, 1, false), sqlwarn2, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 123, 1, false), sqlwarn3, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 124, 1, false), sqlwarn4, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 125, 1, false), sqlwarn5, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 126, 1, false), sqlwarn6, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 127, 1, false), sqlwarn7, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 128, 1, false), sqlwarn8, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 129, 1, false), sqlwarn9, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 130, 1, false), sqlwarna, CS);
        Cobol.putText(Field.alphanumeric(s_SQLCA, 131, 5, false), sqlstate, CS);
        return sqlca;
    }

    /** SQLCA's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_sqlca() {
        sqlcaid = Cobol.text(Field.alphanumeric(s_SQLCA, 0, 8, false), CS);
        sqlcabc = Cobol.num(Field.binary(s_SQLCA, 8, 9, 0, true, true), CS).longValue();
        sqlcode = Cobol.num(Field.binary(s_SQLCA, 12, 9, 0, true, true), CS).longValue();
        sqlerrml = Cobol.num(Field.binary(s_SQLCA, 16, 4, 0, true, true), CS).longValue();
        sqlerrmc = Cobol.text(Field.alphanumeric(s_SQLCA, 18, 70, false), CS);
        sqlerrp = Cobol.text(Field.alphanumeric(s_SQLCA, 88, 8, false), CS);
        sqlwarn0 = Cobol.text(Field.alphanumeric(s_SQLCA, 120, 1, false), CS);
        sqlwarn1 = Cobol.text(Field.alphanumeric(s_SQLCA, 121, 1, false), CS);
        sqlwarn2 = Cobol.text(Field.alphanumeric(s_SQLCA, 122, 1, false), CS);
        sqlwarn3 = Cobol.text(Field.alphanumeric(s_SQLCA, 123, 1, false), CS);
        sqlwarn4 = Cobol.text(Field.alphanumeric(s_SQLCA, 124, 1, false), CS);
        sqlwarn5 = Cobol.text(Field.alphanumeric(s_SQLCA, 125, 1, false), CS);
        sqlwarn6 = Cobol.text(Field.alphanumeric(s_SQLCA, 126, 1, false), CS);
        sqlwarn7 = Cobol.text(Field.alphanumeric(s_SQLCA, 127, 1, false), CS);
        sqlwarn8 = Cobol.text(Field.alphanumeric(s_SQLCA, 128, 1, false), CS);
        sqlwarn9 = Cobol.text(Field.alphanumeric(s_SQLCA, 129, 1, false), CS);
        sqlwarna = Cobol.text(Field.alphanumeric(s_SQLCA, 130, 1, false), CS);
        sqlstate = Cobol.text(Field.alphanumeric(s_SQLCA, 131, 5, false), CS);
    }


    private DetFiles.DetFile TR_RECORD;

    private final TransactionTypeRepository transactionTypeRepository;
    private final DatasetResolver datasets;
    private final CobolFiles files;
    private final MainframeClock clock;

    public CobtupdtService(TransactionTypeRepository transactionTypeRepository, DatasetResolver datasets, CobolFiles files, MainframeClock clock) {
        this.transactionTypeRepository = transactionTypeRepository;
        this.datasets = datasets;
        this.files = files;
        this.clock = clock;
    }

    /** WORKING-STORAGE (and every storage) as its VALUE clauses set it: each entry point starts from here. */
    private void initialState() {
        System.arraycopy(IMAGE_s_WS_INPUT_VARS, 0, s_WS_INPUT_VARS.bytes, 0, IMAGE_s_WS_INPUT_VARS.length);
        System.arraycopy(IMAGE_s_SQLCA, 0, s_SQLCA.bytes, 0, IMAGE_s_SQLCA.length);
        System.arraycopy(IMAGE_s_DCLTRANSACTION_TYPE, 0, s_DCLTRANSACTION_TYPE.bytes, 0, IMAGE_s_DCLTRANSACTION_TYPE.length);
        System.arraycopy(IMAGE_s_FLAGS, 0, s_FLAGS.bytes, 0, IMAGE_s_FLAGS.length);
        System.arraycopy(IMAGE_s_WORKING_VARIABLES, 0, s_WORKING_VARIABLES.bytes, 0, IMAGE_s_WORKING_VARIABLES.length);
        System.arraycopy(IMAGE_s_WS_MISC_VARS, 0, s_WS_MISC_VARS.bytes, 0, IMAGE_s_WS_MISC_VARS.length);
        System.arraycopy(IMAGE_s_WS_INF_STATUS, 0, s_WS_INF_STATUS.bytes, 0, IMAGE_s_WS_INF_STATUS.length);
        System.arraycopy(IMAGE_s_WS_INPUT_REC, 0, s_WS_INPUT_REC.bytes, 0, IMAGE_s_WS_INPUT_REC.length);
        System.arraycopy(IMAGE_s_GG_RETURN_CODE, 0, s_GG_RETURN_CODE.bytes, 0, IMAGE_s_GG_RETURN_CODE.length);
        sqlcaid = "        ";
        sqlcabc = 0L;
        sqlcode = 0L;
        sqlerrml = 0L;
        sqlerrmc = "                                                                      ";
        sqlerrp = "        ";
        sqlwarn0 = " ";
        sqlwarn1 = " ";
        sqlwarn2 = " ";
        sqlwarn3 = " ";
        sqlwarn4 = " ";
        sqlwarn5 = " ";
        sqlwarn6 = " ";
        sqlwarn7 = " ";
        sqlwarn8 = " ";
        sqlwarn9 = " ";
        sqlwarna = " ";
        sqlstate = "     ";
        dclTrType = "  ";
        dclTrDescriptionLen = 0L;
        dclTrDescriptionText = "                                                  ";
        lastrec = " ";
        Cobol.moveFigurative(Figurative.ZEROS, wsVarSqlcode, CS);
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
            DetSql.closeAll();  // a step's cursors are its own
            initialState();
            TR_RECORD = new DetFiles.Sequential(files, "INPFILE", () -> datasets.path(dd(dds, "INPFILE")), s_WS_INPUT_VARS, 0, 53);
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
        p0001OpenFiles();
        p1001ReadNextRecords();
        p1002ReadRecords();
        p1003TreatRecord();
        p10031InsertDb();
        p10032UpdateDb();
        p10033DeleteDb();
        p9999Abend();
        p2001CloseStop();
    }

    /** 0001-OPEN-FILES. */
    private void p0001OpenFiles() {
        // OPEN INPUT TR-RECORD
        String st1 = TR_RECORD.open("INPUT");
        Cobol.move(st1, wsInfStatus, CS);
        // IF WS-INF-STATUS = '00' THEN
        if (Cobol.compare(wsInfStatus, "00", CS) == 0) {
            // DISPLAY 'OPEN FILE OK'
            Sysout.display("OPEN FILE OK");
        } else {
            // DISPLAY 'OPEN FILE NOT OK'
            Sysout.display("OPEN FILE NOT OK");
        }
        // EXIT
    }

    /** 1001-READ-NEXT-RECORDS. */
    private void p1001ReadNextRecords() {
        // PERFORM 1002-READ-RECORDS
        p1002ReadRecords();
        // PERFORM UNTIL LASTREC = 'Y'
        while (!(lastrec.equals("Y"))) {
            // PERFORM 1003-TREAT-RECORD
            p1003TreatRecord();
            // PERFORM 1002-READ-RECORDS
            p1002ReadRecords();
        }
        // PERFORM 2001-CLOSE-STOP
        p2001CloseStop();
        // EXIT
        // STOP RUN
        if (true) throw new Goback();
    }

    /** 1002-READ-RECORDS. */
    private void p1002ReadRecords() {
        // READ TR-RECORD NEXT RECORD INTO WS-INPUT-REC
        String st2 = TR_RECORD.readNext();
        Cobol.move(st2, wsInfStatus, CS);
        if (st2.startsWith("0")) {
            Cobol.move(wsInputVars, wsInputRec, CS);
        }
        if (st2.equals("10")) {
            // MOVE 'Y' TO LASTREC
            lastrec = "Y";
        }
        // IF LASTREC NOT EQUAL TO 'Y' THEN
        if (!(lastrec.equals("Y"))) {
            // DISPLAY 'PROCESSING ' WS-INPUT-REC
            Sysout.display("PROCESSING   ", Cobol.displayText(wsInputRec, CS));
        }
        // EXIT
    }

    /** 1003-TREAT-RECORD. */
    private void p1003TreatRecord() {
        // EVALUATE INPUT-REC-TYPE
        if ((Cobol.compare(inputRecType, "A", CS) == 0)) {
            // DISPLAY 'ADDING RECORD'
            Sysout.display("ADDING RECORD");
            // PERFORM 10031-INSERT-DB
            p10031InsertDb();
        } else if ((Cobol.compare(inputRecType, "U", CS) == 0)) {
            // DISPLAY 'UPDATING RECORD'
            Sysout.display("UPDATING RECORD");
            // PERFORM 10032-UPDATE-DB
            p10032UpdateDb();
        } else if ((Cobol.compare(inputRecType, "D", CS) == 0)) {
            // DISPLAY 'DELETING RECORD'
            Sysout.display("DELETING RECORD");
            // PERFORM 10033-DELETE-DB
            p10033DeleteDb();
        } else if ((Cobol.compare(inputRecType, "*", CS) == 0)) {
            // DISPLAY 'IGNORING COMMENTED LINE'
            Sysout.display("IGNORING COMMENTED LINE");
        } else if (true) {
            // STRING 'ERROR: TYPE NOT VALID' DELIMITED BY SIZE INTO WS-RETURN-MSG
            Cobol.string(wsReturnMsg, null, CS, Cobol.StringPart.size("ERROR: TYPE NOT VALID", CS));
            // PERFORM 9999-ABEND
            p9999Abend();
        }
        // EXIT
    }

    /** 10031-INSERT-DB. */
    private void p10031InsertDb() {
        // EXEC SQL INSERT INTO CARDDEMO.TRANSACTION_TYPE ( TR_TYPE, TR_DESCRIPTION ) VALUES ( :INPUT-REC-NUMBER, :INPUT-REC-DESC ) END-EXEC
        pack_sqlca();
        java.util.Map<String, Object> sqlParams3 = new java.util.HashMap<>();
        sqlParams3.put("inputRecNumber", DetSql.charIn(inputRecNumber, CS));
        sqlParams3.put("inputRecDesc", DetSql.charIn(inputRecDesc, CS));
        DetSql.update(sqlca, "COBTUPDT:137", () -> transactionTypeRepository.insertL137Cobtupdt(sqlParams3), false, CS);
        unpack_sqlca();
        // MOVE SQLCODE TO WS-VAR-SQLCODE
        Cobol.move(BigDecimal.valueOf(sqlcode), wsVarSqlcode, CS);
        // EVALUATE TRUE
        if ((sqlcode == 0L)) {
            // DISPLAY 'RECORD INSERTED SUCCESSFULLY'
            Sysout.display("RECORD INSERTED SUCCESSFULLY");
        } else if ((sqlcode < 0L)) {
            // STRING 'Error accessing:' ' TRANSACTION_TYPE table. SQLCODE:' WS-VAR-SQLCODE DELIMITED BY SIZE INTO WS-RETURN-MSG
            Cobol.string(wsReturnMsg, null, CS, Cobol.StringPart.size("Error accessing:", CS), Cobol.StringPart.size(" TRANSACTION_TYPE table. SQLCODE:", CS), Cobol.StringPart.size(wsVarSqlcode));
            // PERFORM 9999-ABEND
            p9999Abend();
        }
        // EXIT
    }

    /** 10032-UPDATE-DB. */
    private void p10032UpdateDb() {
        // EXEC SQL UPDATE CARDDEMO.TRANSACTION_TYPE SET TR_DESCRIPTION = :INPUT-REC-DESC WHERE TR_TYPE = :INPUT-REC-NUMBER END-EXEC
        pack_sqlca();
        java.util.Map<String, Object> sqlParams4 = new java.util.HashMap<>();
        sqlParams4.put("inputRecDesc", DetSql.charIn(inputRecDesc, CS));
        sqlParams4.put("inputRecNumber", DetSql.charIn(inputRecNumber, CS));
        DetSql.update(sqlca, "COBTUPDT:171", () -> transactionTypeRepository.updateL171Cobtupdt(sqlParams4), true, CS);
        unpack_sqlca();
        // MOVE SQLCODE TO WS-VAR-SQLCODE
        Cobol.move(BigDecimal.valueOf(sqlcode), wsVarSqlcode, CS);
        // EVALUATE TRUE
        if ((sqlcode == 0L)) {
            // DISPLAY 'RECORD UPDATED SUCCESSFULLY'
            Sysout.display("RECORD UPDATED SUCCESSFULLY");
        } else if ((sqlcode == 100L)) {
            // STRING 'No records found.' DELIMITED BY SIZE INTO WS-RETURN-MSG
            Cobol.string(wsReturnMsg, null, CS, Cobol.StringPart.size("No records found.", CS));
            // PERFORM 9999-ABEND
            p9999Abend();
        } else if ((sqlcode < 0L)) {
            // STRING 'Error accessing:' ' TRANSACTION_TYPE table. SQLCODE:' WS-VAR-SQLCODE DELIMITED BY SIZE INTO WS-RETURN-MSG
            Cobol.string(wsReturnMsg, null, CS, Cobol.StringPart.size("Error accessing:", CS), Cobol.StringPart.size(" TRANSACTION_TYPE table. SQLCODE:", CS), Cobol.StringPart.size(wsVarSqlcode));
            // PERFORM 9999-ABEND
            p9999Abend();
        }
        // EXIT
    }

    /** 10033-DELETE-DB. */
    private void p10033DeleteDb() {
        // EXEC SQL DELETE FROM CARDDEMO.TRANSACTION_TYPE WHERE TR_TYPE = :INPUT-REC-NUMBER END-EXEC
        pack_sqlca();
        java.util.Map<String, Object> sqlParams5 = new java.util.HashMap<>();
        sqlParams5.put("inputRecNumber", DetSql.charIn(inputRecNumber, CS));
        DetSql.update(sqlca, "COBTUPDT:201", () -> transactionTypeRepository.deleteL201Cobtupdt(sqlParams5), true, CS);
        unpack_sqlca();
        // MOVE SQLCODE TO WS-VAR-SQLCODE
        Cobol.move(BigDecimal.valueOf(sqlcode), wsVarSqlcode, CS);
        // EVALUATE TRUE
        if ((sqlcode == 0L)) {
            // DISPLAY 'RECORD DELETED SUCCESSFULLY'
            Sysout.display("RECORD DELETED SUCCESSFULLY");
        } else if ((sqlcode == 100L)) {
            // STRING 'No records found.' DELIMITED BY SIZE INTO WS-RETURN-MSG
            Cobol.string(wsReturnMsg, null, CS, Cobol.StringPart.size("No records found.", CS));
            // PERFORM 9999-ABEND
            p9999Abend();
        } else if ((sqlcode < 0L)) {
            // STRING 'Error accessing:' ' TRANSACTION_TYPE table. SQLCODE:' WS-VAR-SQLCODE DELIMITED BY SIZE INTO WS-RETURN-MSG
            Cobol.string(wsReturnMsg, null, CS, Cobol.StringPart.size("Error accessing:", CS), Cobol.StringPart.size(" TRANSACTION_TYPE table. SQLCODE:", CS), Cobol.StringPart.size(wsVarSqlcode));
            // PERFORM 9999-ABEND
            p9999Abend();
        }
        // EXIT
    }

    /** 9999-ABEND. */
    private void p9999Abend() {
        // DISPLAY WS-RETURN-MSG
        Sysout.display(Cobol.displayText(wsReturnMsg, CS));
        // MOVE 4 TO RETURN-CODE
        Cobol.move(D4, ggReturnCode, CS);
        // EXIT
    }

    /** 2001-CLOSE-STOP. */
    private void p2001CloseStop() {
        // CLOSE TR-RECORD
        String st6 = TR_RECORD.close();
        Cobol.move(st6, wsInfStatus, CS);
        // EXIT
    }

}
