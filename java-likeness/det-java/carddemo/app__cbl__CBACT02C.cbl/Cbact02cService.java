// gitgalaxy-det-port: COBOL CBACT02C (CBACT02C.cbl), translated by rule, statement for statement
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
import com.gitgalaxy.modernized.entity.vsam.*;
import com.gitgalaxy.modernized.entity.vsam.CardRecord;
import com.gitgalaxy.modernized.repository.vsam.CardRecordRepository;
import java.math.BigDecimal;
import java.nio.charset.Charset;
import java.util.Base64;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * CBACT02C: a deterministic port (gitgalaxy/tools/cobol_to_java/det). Storage is the program's own bytes;
 * each statement is the runtime's (cobolrt) rule for it; untranslated statements throw Hole.
 * Statements: 63, translated 63, holes 0.
 */
@Service
public class Cbact02cService extends DetProgram implements Cbact02cServicePort {

    private static final Charset CS = Cobol.recordCharset(CobolRecords.charset());
    public static final String COBOLRT_VERSION = "0.1.0";
    public static final CobolProfile PROFILE = new CobolProfile(CobolProfile.TruncMode.STD, CobolProfile.NumprocMode.NOPFD, CobolProfile.ArithMode.COMPAT, false, false, false, "IBM037", CobolProfile.ZonedataMode.PFD);
    private static final BigDecimal D8 = new BigDecimal("8");
    private static final BigDecimal D12 = new BigDecimal("12");
    private static final BigDecimal D0 = new BigDecimal("0");

    private static final byte[] IMAGE_s_FD_CARDFILE_REC = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_CARD_RECORD = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgIDAwMDAwMDAwMDAwMDAwICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg"));
    private static final byte[] IMAGE_s_CARDFILE_STATUS = Base64.getDecoder().decode(String.join("",
            "ICA="));
    private static final byte[] IMAGE_s_IO_STATUS = Base64.getDecoder().decode(String.join("",
            "ICA="));
    private static final byte[] IMAGE_s_TWO_BYTES_BINARY = Base64.getDecoder().decode(String.join("",
            "AAA="));
    private static final byte[] IMAGE_s_IO_STATUS_04 = Base64.getDecoder().decode(String.join("",
            "MDAwMA=="));
    private static final byte[] IMAGE_s_GG_RETURN_CODE = Base64.getDecoder().decode(String.join("",
            "AAA="));
    private final Storage s_FD_CARDFILE_REC = new Storage(IMAGE_s_FD_CARDFILE_REC.length);
    private final Storage s_CARD_RECORD = new Storage(IMAGE_s_CARD_RECORD.length);
    private final Storage s_CARDFILE_STATUS = new Storage(IMAGE_s_CARDFILE_STATUS.length);
    private final Storage s_IO_STATUS = new Storage(IMAGE_s_IO_STATUS.length);
    private final Storage s_TWO_BYTES_BINARY = new Storage(IMAGE_s_TWO_BYTES_BINARY.length);
    private final Storage s_IO_STATUS_04 = new Storage(IMAGE_s_IO_STATUS_04.length);
    private final Storage s_GG_RETURN_CODE = new Storage(IMAGE_s_GG_RETURN_CODE.length);

    private final Field fdCardfileRec = Field.group(s_FD_CARDFILE_REC, 0, 150);
    private final Field fdCardNum = Field.alphanumeric(s_FD_CARDFILE_REC, 0, 16, false);
    private final Field fdCardData = Field.alphanumeric(s_FD_CARDFILE_REC, 16, 134, false);
    private final Field cardRecord = Field.group(s_CARD_RECORD, 0, 150);
    private final Field cardAcctId = Field.zoned(s_CARD_RECORD, 16, 11, 0, false, false, false);
    private final Field cardCvvCd = Field.zoned(s_CARD_RECORD, 27, 3, 0, false, false, false);
    private final Field filler11 = Field.alphanumeric(s_CARD_RECORD, 91, 59, false);
    private final Field cardfileStatus = Field.group(s_CARDFILE_STATUS, 0, 2);
    private final Field ioStatus = Field.group(s_IO_STATUS, 0, 2);
    private final Field twoBytesBinary = Field.binary(s_TWO_BYTES_BINARY, 0, 4, 0, false, false);
    private final Field twoBytesAlpha = Field.group(s_TWO_BYTES_BINARY, 0, 2);
    private final Field twoBytesLeft = Field.alphanumeric(s_TWO_BYTES_BINARY, 0, 1, false);
    private final Field twoBytesRight = Field.alphanumeric(s_TWO_BYTES_BINARY, 1, 1, false);
    private final Field ioStatus04 = Field.group(s_IO_STATUS_04, 0, 4);
    private final Field ioStatus0401 = Field.zoned(s_IO_STATUS_04, 0, 1, 0, false, false, false);
    private final Field ioStatus0403 = Field.zoned(s_IO_STATUS_04, 1, 3, 0, false, false, false);
    private final Field ggReturnCode = Field.binary(s_GG_RETURN_CODE, 0, 4, 0, true, false);
    private String cardNum;  // CARD-NUM PIC X(16)
    private String cardEmbossedName;  // CARD-EMBOSSED-NAME PIC X(50)
    private String cardExpiraionDate;  // CARD-EXPIRAION-DATE PIC X(10)
    private String cardActiveStatus;  // CARD-ACTIVE-STATUS PIC X(01)
    private String cardfileStat1;  // CARDFILE-STAT1 PIC X
    private String cardfileStat2;  // CARDFILE-STAT2 PIC X
    private String ioStat1;  // IO-STAT1 PIC X
    private String ioStat2;  // IO-STAT2 PIC X
    private long applResult;  // APPL-RESULT PIC S9(9) BINARY
    private String endOfFile;  // END-OF-FILE PIC X(01)
    /** CARD-RECORD's bytes, its typed fields written into them first. */
    private Field pack_cardRecord() {
        Cobol.putText(Field.alphanumeric(s_CARD_RECORD, 0, 16, false), cardNum, CS);
        Cobol.putText(Field.alphanumeric(s_CARD_RECORD, 30, 50, false), cardEmbossedName, CS);
        Cobol.putText(Field.alphanumeric(s_CARD_RECORD, 80, 10, false), cardExpiraionDate, CS);
        Cobol.putText(Field.alphanumeric(s_CARD_RECORD, 90, 1, false), cardActiveStatus, CS);
        return cardRecord;
    }

    /** CARD-RECORD's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_cardRecord() {
        cardNum = Cobol.text(Field.alphanumeric(s_CARD_RECORD, 0, 16, false), CS);
        cardEmbossedName = Cobol.text(Field.alphanumeric(s_CARD_RECORD, 30, 50, false), CS);
        cardExpiraionDate = Cobol.text(Field.alphanumeric(s_CARD_RECORD, 80, 10, false), CS);
        cardActiveStatus = Cobol.text(Field.alphanumeric(s_CARD_RECORD, 90, 1, false), CS);
    }

    /** CARDFILE-STATUS's bytes, its typed fields written into them first. */
    private Field pack_cardfileStatus() {
        Cobol.putText(Field.alphanumeric(s_CARDFILE_STATUS, 0, 1, false), cardfileStat1, CS);
        Cobol.putText(Field.alphanumeric(s_CARDFILE_STATUS, 1, 1, false), cardfileStat2, CS);
        return cardfileStatus;
    }

    /** CARDFILE-STATUS's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_cardfileStatus() {
        cardfileStat1 = Cobol.text(Field.alphanumeric(s_CARDFILE_STATUS, 0, 1, false), CS);
        cardfileStat2 = Cobol.text(Field.alphanumeric(s_CARDFILE_STATUS, 1, 1, false), CS);
    }

    /** IO-STATUS's bytes, its typed fields written into them first. */
    private Field pack_ioStatus() {
        Cobol.putText(Field.alphanumeric(s_IO_STATUS, 0, 1, false), ioStat1, CS);
        Cobol.putText(Field.alphanumeric(s_IO_STATUS, 1, 1, false), ioStat2, CS);
        return ioStatus;
    }

    /** IO-STATUS's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_ioStatus() {
        ioStat1 = Cobol.text(Field.alphanumeric(s_IO_STATUS, 0, 1, false), CS);
        ioStat2 = Cobol.text(Field.alphanumeric(s_IO_STATUS, 1, 1, false), CS);
    }


    private static String id_CardRecord(byte[] rec) {
        Storage s = Storage.of(rec);
        return Cobol.text(Field.alphanumeric(s, 0, 16, false), CS);
    }

    private DetFiles.DetFile CARDFILE_FILE;

    private final CardRecordRepository cardRecordRepository;
    private final DatasetResolver datasets;
    private final CobolFiles files;
    private final MainframeClock clock;

    public Cbact02cService(CardRecordRepository cardRecordRepository, DatasetResolver datasets, CobolFiles files, MainframeClock clock) {
        this.cardRecordRepository = cardRecordRepository;
        this.datasets = datasets;
        this.files = files;
        this.clock = clock;
    }

    /** WORKING-STORAGE (and every storage) as its VALUE clauses set it: each entry point starts from here. */
    private void initialState() {
        System.arraycopy(IMAGE_s_FD_CARDFILE_REC, 0, s_FD_CARDFILE_REC.bytes, 0, IMAGE_s_FD_CARDFILE_REC.length);
        System.arraycopy(IMAGE_s_CARD_RECORD, 0, s_CARD_RECORD.bytes, 0, IMAGE_s_CARD_RECORD.length);
        System.arraycopy(IMAGE_s_CARDFILE_STATUS, 0, s_CARDFILE_STATUS.bytes, 0, IMAGE_s_CARDFILE_STATUS.length);
        System.arraycopy(IMAGE_s_IO_STATUS, 0, s_IO_STATUS.bytes, 0, IMAGE_s_IO_STATUS.length);
        System.arraycopy(IMAGE_s_TWO_BYTES_BINARY, 0, s_TWO_BYTES_BINARY.bytes, 0, IMAGE_s_TWO_BYTES_BINARY.length);
        System.arraycopy(IMAGE_s_IO_STATUS_04, 0, s_IO_STATUS_04.bytes, 0, IMAGE_s_IO_STATUS_04.length);
        System.arraycopy(IMAGE_s_GG_RETURN_CODE, 0, s_GG_RETURN_CODE.bytes, 0, IMAGE_s_GG_RETURN_CODE.length);
        cardNum = "                ";
        cardEmbossedName = "                                                  ";
        cardExpiraionDate = "          ";
        cardActiveStatus = " ";
        cardfileStat1 = " ";
        cardfileStat2 = " ";
        ioStat1 = " ";
        ioStat2 = " ";
        applResult = 0L;
        endOfFile = "N";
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
            CARDFILE_FILE = new DetFiles.Indexed<CardRecord>(files, "CARDFILE", s_FD_CARDFILE_REC, 0, 150, 0, 16, cardRecordRepository::findAll, e -> e.toRecord(CS), b -> CardRecord.fromRecord(b, CS), cardRecordRepository::save, CS).withFindById(rec -> cardRecordRepository.findById(id_CardRecord(rec)));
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
        p1000CardfileGetNext();
        p0000CardfileOpen();
        p9000CardfileClose();
        p9999AbendProgram();
        p9910DisplayIoStatus(ioStat1, ioStat2);
    }

    /** (MAIN). */
    private void main() {
        // DISPLAY 'START OF EXECUTION OF PROGRAM CBACT02C'
        Sysout.display("START OF EXECUTION OF PROGRAM CBACT02C");
        // PERFORM 0000-CARDFILE-OPEN
        p0000CardfileOpen();
        // PERFORM UNTIL END-OF-FILE = 'Y'
        while (!(endOfFile.equals("Y"))) {
            // IF END-OF-FILE = 'N'
            if (endOfFile.equals("N")) {
                // PERFORM 1000-CARDFILE-GET-NEXT
                p1000CardfileGetNext();
                // IF END-OF-FILE = 'N'
                if (endOfFile.equals("N")) {
                    // DISPLAY CARD-RECORD
                    pack_cardRecord();
                    Sysout.display(Cobol.displayText(cardRecord, CS));
                    unpack_cardRecord();
                }
            }
        }
        // PERFORM 9000-CARDFILE-CLOSE
        p9000CardfileClose();
        // DISPLAY 'END OF EXECUTION OF PROGRAM CBACT02C'
        Sysout.display("END OF EXECUTION OF PROGRAM CBACT02C");
        // GOBACK
        if (true) throw new Goback();
    }

    /** 1000-CARDFILE-GET-NEXT. */
    private void p1000CardfileGetNext() {
        // READ CARDFILE-FILE INTO CARD-RECORD
        pack_cardfileStatus();
        pack_cardRecord();
        String st1 = CARDFILE_FILE.readNext();
        Cobol.move(st1, cardfileStatus, CS);
        if (st1.startsWith("0")) {
            Cobol.move(fdCardfileRec, cardRecord, CS);
        }
        unpack_cardfileStatus();
        unpack_cardRecord();
        // IF CARDFILE-STATUS = '00'
        if (Cobol.compare(pack_cardfileStatus(), "00", CS) == 0) {
            // MOVE 0 TO APPL-RESULT
            applResult = 0L;
        } else {
            // ELSE IF CARDFILE-STATUS = '10'
            if (Cobol.compare(pack_cardfileStatus(), "10", CS) == 0) {
                // MOVE 16 TO APPL-RESULT
                applResult = 16L;
            } else {
                // MOVE 12 TO APPL-RESULT
                applResult = 12L;
            }
        }
        // IF APPL-AOK
        if (isApplAok()) {
            // CONTINUE
        } else {
            // ELSE IF APPL-EOF
            if (isApplEof()) {
                // MOVE 'Y' TO END-OF-FILE
                endOfFile = "Y";
            } else {
                // DISPLAY 'ERROR READING CARDFILE'
                Sysout.display("ERROR READING CARDFILE");
                // MOVE CARDFILE-STATUS TO IO-STATUS
                pack_ioStatus();
                pack_cardfileStatus();
                Cobol.move(cardfileStatus, ioStatus, CS);
                unpack_ioStatus();
                // PERFORM 9910-DISPLAY-IO-STATUS
                p9910DisplayIoStatus(ioStat1, ioStat2);
                // PERFORM 9999-ABEND-PROGRAM
                p9999AbendProgram();
            }
        }
        // EXIT
    }

    /** 0000-CARDFILE-OPEN. */
    private void p0000CardfileOpen() {
        // MOVE 8 TO APPL-RESULT
        applResult = 8L;
        // OPEN INPUT CARDFILE-FILE
        pack_cardfileStatus();
        String st2 = CARDFILE_FILE.open("INPUT");
        Cobol.move(st2, cardfileStatus, CS);
        unpack_cardfileStatus();
        // IF CARDFILE-STATUS = '00'
        if (Cobol.compare(pack_cardfileStatus(), "00", CS) == 0) {
            // MOVE 0 TO APPL-RESULT
            applResult = 0L;
        } else {
            // MOVE 12 TO APPL-RESULT
            applResult = 12L;
        }
        // IF APPL-AOK
        if (isApplAok()) {
            // CONTINUE
        } else {
            // DISPLAY 'ERROR OPENING CARDFILE'
            Sysout.display("ERROR OPENING CARDFILE");
            // MOVE CARDFILE-STATUS TO IO-STATUS
            pack_ioStatus();
            pack_cardfileStatus();
            Cobol.move(cardfileStatus, ioStatus, CS);
            unpack_ioStatus();
            // PERFORM 9910-DISPLAY-IO-STATUS
            p9910DisplayIoStatus(ioStat1, ioStat2);
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // EXIT
    }

    /** 9000-CARDFILE-CLOSE. */
    private void p9000CardfileClose() {
        // ADD 8 TO ZERO GIVING APPL-RESULT
        BigDecimal v3 = D8.add(BigDecimal.ZERO);
        applResult = Cobol.binary(v3, 9, true, false, CS);
        // CLOSE CARDFILE-FILE
        pack_cardfileStatus();
        String st4 = CARDFILE_FILE.close();
        Cobol.move(st4, cardfileStatus, CS);
        unpack_cardfileStatus();
        // IF CARDFILE-STATUS = '00'
        if (Cobol.compare(pack_cardfileStatus(), "00", CS) == 0) {
            // SUBTRACT APPL-RESULT FROM APPL-RESULT
            BigDecimal t5 = BigDecimal.valueOf(applResult);
            applResult = Cobol.binary(BigDecimal.valueOf(applResult).subtract(t5), 9, true, false, CS);
        } else {
            // ADD 12 TO ZERO GIVING APPL-RESULT
            BigDecimal v7 = D12.add(BigDecimal.ZERO);
            applResult = Cobol.binary(v7, 9, true, false, CS);
        }
        // IF APPL-AOK
        if (isApplAok()) {
            // CONTINUE
        } else {
            // DISPLAY 'ERROR CLOSING CARDFILE'
            Sysout.display("ERROR CLOSING CARDFILE");
            // MOVE CARDFILE-STATUS TO IO-STATUS
            pack_ioStatus();
            pack_cardfileStatus();
            Cobol.move(cardfileStatus, ioStatus, CS);
            unpack_ioStatus();
            // PERFORM 9910-DISPLAY-IO-STATUS
            p9910DisplayIoStatus(ioStat1, ioStat2);
            // PERFORM 9999-ABEND-PROGRAM
            p9999AbendProgram();
        }
        // EXIT
    }

    /** 9999-ABEND-PROGRAM. */
    private void p9999AbendProgram() {
        // DISPLAY 'ABENDING PROGRAM'
        Sysout.display("ABENDING PROGRAM");
        // MOVE 0 TO TIMING
        long timing = 0L;
        // MOVE 999 TO ABCODE
        long abcode = 999L;
        // CALL 'CEE3ABD' USING ABCODE, TIMING
        if (true) throw CobolAbend.user(BigDecimal.valueOf(abcode).intValue(), "CEE3ABD");
    }

    /** 9910-DISPLAY-IO-STATUS. */
    private void p9910DisplayIoStatus(String ioStat1, String ioStat2) {
        // IF IO-STATUS NOT NUMERIC OR IO-STAT1 = '9'
        if ((!(Cobol.isNumeric(pack_ioStatus(), CS)) || ioStat1.equals("9"))) {
            // MOVE IO-STAT1 TO IO-STATUS-04(1:1)
            Cobol.move(ioStat1, ioStatus04.ref(1, Integer.valueOf(1)), CS);
            // MOVE 0 TO TWO-BYTES-BINARY
            Cobol.move(D0, twoBytesBinary, CS);
            // MOVE IO-STAT2 TO TWO-BYTES-RIGHT
            Cobol.move(ioStat2, twoBytesRight, CS);
            // MOVE TWO-BYTES-BINARY TO IO-STATUS-0403
            Cobol.move(twoBytesBinary, ioStatus0403, CS);
            // DISPLAY 'FILE STATUS IS: NNNN' IO-STATUS-04
            Sysout.display("FILE STATUS IS: NNNN", Cobol.displayText(ioStatus04, CS));
        } else {
            // MOVE '0000' TO IO-STATUS-04
            Cobol.move("0000", ioStatus04, CS);
            // MOVE IO-STATUS TO IO-STATUS-04(3:2)
            pack_ioStatus();
            Cobol.move(ioStatus, ioStatus04.ref(3, Integer.valueOf(2)), CS);
            // DISPLAY 'FILE STATUS IS: NNNN' IO-STATUS-04
            Sysout.display("FILE STATUS IS: NNNN", Cobol.displayText(ioStatus04, CS));
        }
        // EXIT
    }

    /** 88 APPL-AOK of APPL-RESULT. */
    private boolean isApplAok() { return applResult == 0L; }

    /** 88 APPL-EOF of APPL-RESULT. */
    private boolean isApplEof() { return applResult == 16L; }

}
