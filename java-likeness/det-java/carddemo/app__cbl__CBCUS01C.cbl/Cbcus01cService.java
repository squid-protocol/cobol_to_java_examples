// gitgalaxy-det-port: COBOL CBCUS01C (CBCUS01C.cbl), translated by rule, statement for statement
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
import com.gitgalaxy.modernized.entity.vsam.CustomerRecord;
import com.gitgalaxy.modernized.repository.vsam.CustomerRecordRepository;
import java.math.BigDecimal;
import java.nio.charset.Charset;
import java.util.Base64;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * CBCUS01C: a deterministic port (gitgalaxy/tools/cobol_to_java/det). Storage is the program's own bytes;
 * each statement is the runtime's (cobolrt) rule for it; untranslated statements throw Hole.
 * Statements: 64, translated 64, holes 0.
 */
@Service
public class Cbcus01cService extends DetProgram implements Cbcus01cServicePort {

    private static final Charset CS = Cobol.recordCharset(CobolRecords.charset());
    public static final String COBOLRT_VERSION = "0.1.0";
    public static final CobolProfile PROFILE = new CobolProfile(CobolProfile.TruncMode.STD, CobolProfile.NumprocMode.NOPFD, CobolProfile.ArithMode.COMPAT, false, false, false, "IBM037", CobolProfile.ZonedataMode.PFD);
    private static final BigDecimal D8 = new BigDecimal("8");
    private static final BigDecimal D12 = new BigDecimal("12");
    private static final BigDecimal D0 = new BigDecimal("0");

    private static final byte[] IMAGE_s_FD_CUSTFILE_REC = Base64.getDecoder().decode(String.join("",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_CUSTOMER_RECORD = Base64.getDecoder().decode(String.join("",
            "MDAwMDAwMDAwICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgMDAwMDAwMDAwICAgICAgICAgICAg",
            "ICAgICAgICAgICAgICAgICAgICAgICAgICAgICAwMDAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICA="));
    private static final byte[] IMAGE_s_CUSTFILE_STATUS = Base64.getDecoder().decode(String.join("",
            "ICA="));
    private static final byte[] IMAGE_s_IO_STATUS = Base64.getDecoder().decode(String.join("",
            "ICA="));
    private static final byte[] IMAGE_s_TWO_BYTES_BINARY = Base64.getDecoder().decode(String.join("",
            "AAA="));
    private static final byte[] IMAGE_s_IO_STATUS_04 = Base64.getDecoder().decode(String.join("",
            "MDAwMA=="));
    private static final byte[] IMAGE_s_GG_RETURN_CODE = Base64.getDecoder().decode(String.join("",
            "AAA="));
    private final Storage s_FD_CUSTFILE_REC = new Storage(IMAGE_s_FD_CUSTFILE_REC.length);
    private final Storage s_CUSTOMER_RECORD = new Storage(IMAGE_s_CUSTOMER_RECORD.length);
    private final Storage s_CUSTFILE_STATUS = new Storage(IMAGE_s_CUSTFILE_STATUS.length);
    private final Storage s_IO_STATUS = new Storage(IMAGE_s_IO_STATUS.length);
    private final Storage s_TWO_BYTES_BINARY = new Storage(IMAGE_s_TWO_BYTES_BINARY.length);
    private final Storage s_IO_STATUS_04 = new Storage(IMAGE_s_IO_STATUS_04.length);
    private final Storage s_GG_RETURN_CODE = new Storage(IMAGE_s_GG_RETURN_CODE.length);

    private final Field fdCustfileRec = Field.group(s_FD_CUSTFILE_REC, 0, 500);
    private final Field fdCustId = Field.zoned(s_FD_CUSTFILE_REC, 0, 9, 0, false, false, false);
    private final Field fdCustData = Field.alphanumeric(s_FD_CUSTFILE_REC, 9, 491, false);
    private final Field customerRecord = Field.group(s_CUSTOMER_RECORD, 0, 500);
    private final Field custId = Field.zoned(s_CUSTOMER_RECORD, 0, 9, 0, false, false, false);
    private final Field custSsn = Field.zoned(s_CUSTOMER_RECORD, 279, 9, 0, false, false, false);
    private final Field custFicoCreditScore = Field.zoned(s_CUSTOMER_RECORD, 329, 3, 0, false, false, false);
    private final Field filler23 = Field.alphanumeric(s_CUSTOMER_RECORD, 332, 168, false);
    private final Field custfileStatus = Field.group(s_CUSTFILE_STATUS, 0, 2);
    private final Field ioStatus = Field.group(s_IO_STATUS, 0, 2);
    private final Field twoBytesBinary = Field.binary(s_TWO_BYTES_BINARY, 0, 4, 0, false, false);
    private final Field twoBytesAlpha = Field.group(s_TWO_BYTES_BINARY, 0, 2);
    private final Field twoBytesLeft = Field.alphanumeric(s_TWO_BYTES_BINARY, 0, 1, false);
    private final Field twoBytesRight = Field.alphanumeric(s_TWO_BYTES_BINARY, 1, 1, false);
    private final Field ioStatus04 = Field.group(s_IO_STATUS_04, 0, 4);
    private final Field ioStatus0401 = Field.zoned(s_IO_STATUS_04, 0, 1, 0, false, false, false);
    private final Field ioStatus0403 = Field.zoned(s_IO_STATUS_04, 1, 3, 0, false, false, false);
    private final Field ggReturnCode = Field.binary(s_GG_RETURN_CODE, 0, 4, 0, true, false);
    private String custFirstName;  // CUST-FIRST-NAME PIC X(25)
    private String custMiddleName;  // CUST-MIDDLE-NAME PIC X(25)
    private String custLastName;  // CUST-LAST-NAME PIC X(25)
    private String custAddrLine1;  // CUST-ADDR-LINE-1 PIC X(50)
    private String custAddrLine2;  // CUST-ADDR-LINE-2 PIC X(50)
    private String custAddrLine3;  // CUST-ADDR-LINE-3 PIC X(50)
    private String custAddrStateCd;  // CUST-ADDR-STATE-CD PIC X(02)
    private String custAddrCountryCd;  // CUST-ADDR-COUNTRY-CD PIC X(03)
    private String custAddrZip;  // CUST-ADDR-ZIP PIC X(10)
    private String custPhoneNum1;  // CUST-PHONE-NUM-1 PIC X(15)
    private String custPhoneNum2;  // CUST-PHONE-NUM-2 PIC X(15)
    private String custGovtIssuedId;  // CUST-GOVT-ISSUED-ID PIC X(20)
    private String custDobYyyyMmDd;  // CUST-DOB-YYYY-MM-DD PIC X(10)
    private String custEftAccountId;  // CUST-EFT-ACCOUNT-ID PIC X(10)
    private String custPriCardHolderInd;  // CUST-PRI-CARD-HOLDER-IND PIC X(01)
    private String custfileStat1;  // CUSTFILE-STAT1 PIC X
    private String custfileStat2;  // CUSTFILE-STAT2 PIC X
    private String ioStat1;  // IO-STAT1 PIC X
    private String ioStat2;  // IO-STAT2 PIC X
    private long applResult;  // APPL-RESULT PIC S9(9) BINARY
    private String endOfFile;  // END-OF-FILE PIC X(01)
    /** CUSTOMER-RECORD's bytes, its typed fields written into them first. */
    private Field pack_customerRecord() {
        Cobol.putText(Field.alphanumeric(s_CUSTOMER_RECORD, 9, 25, false), custFirstName, CS);
        Cobol.putText(Field.alphanumeric(s_CUSTOMER_RECORD, 34, 25, false), custMiddleName, CS);
        Cobol.putText(Field.alphanumeric(s_CUSTOMER_RECORD, 59, 25, false), custLastName, CS);
        Cobol.putText(Field.alphanumeric(s_CUSTOMER_RECORD, 84, 50, false), custAddrLine1, CS);
        Cobol.putText(Field.alphanumeric(s_CUSTOMER_RECORD, 134, 50, false), custAddrLine2, CS);
        Cobol.putText(Field.alphanumeric(s_CUSTOMER_RECORD, 184, 50, false), custAddrLine3, CS);
        Cobol.putText(Field.alphanumeric(s_CUSTOMER_RECORD, 234, 2, false), custAddrStateCd, CS);
        Cobol.putText(Field.alphanumeric(s_CUSTOMER_RECORD, 236, 3, false), custAddrCountryCd, CS);
        Cobol.putText(Field.alphanumeric(s_CUSTOMER_RECORD, 239, 10, false), custAddrZip, CS);
        Cobol.putText(Field.alphanumeric(s_CUSTOMER_RECORD, 249, 15, false), custPhoneNum1, CS);
        Cobol.putText(Field.alphanumeric(s_CUSTOMER_RECORD, 264, 15, false), custPhoneNum2, CS);
        Cobol.putText(Field.alphanumeric(s_CUSTOMER_RECORD, 288, 20, false), custGovtIssuedId, CS);
        Cobol.putText(Field.alphanumeric(s_CUSTOMER_RECORD, 308, 10, false), custDobYyyyMmDd, CS);
        Cobol.putText(Field.alphanumeric(s_CUSTOMER_RECORD, 318, 10, false), custEftAccountId, CS);
        Cobol.putText(Field.alphanumeric(s_CUSTOMER_RECORD, 328, 1, false), custPriCardHolderInd, CS);
        return customerRecord;
    }

    /** CUSTOMER-RECORD's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_customerRecord() {
        custFirstName = Cobol.text(Field.alphanumeric(s_CUSTOMER_RECORD, 9, 25, false), CS);
        custMiddleName = Cobol.text(Field.alphanumeric(s_CUSTOMER_RECORD, 34, 25, false), CS);
        custLastName = Cobol.text(Field.alphanumeric(s_CUSTOMER_RECORD, 59, 25, false), CS);
        custAddrLine1 = Cobol.text(Field.alphanumeric(s_CUSTOMER_RECORD, 84, 50, false), CS);
        custAddrLine2 = Cobol.text(Field.alphanumeric(s_CUSTOMER_RECORD, 134, 50, false), CS);
        custAddrLine3 = Cobol.text(Field.alphanumeric(s_CUSTOMER_RECORD, 184, 50, false), CS);
        custAddrStateCd = Cobol.text(Field.alphanumeric(s_CUSTOMER_RECORD, 234, 2, false), CS);
        custAddrCountryCd = Cobol.text(Field.alphanumeric(s_CUSTOMER_RECORD, 236, 3, false), CS);
        custAddrZip = Cobol.text(Field.alphanumeric(s_CUSTOMER_RECORD, 239, 10, false), CS);
        custPhoneNum1 = Cobol.text(Field.alphanumeric(s_CUSTOMER_RECORD, 249, 15, false), CS);
        custPhoneNum2 = Cobol.text(Field.alphanumeric(s_CUSTOMER_RECORD, 264, 15, false), CS);
        custGovtIssuedId = Cobol.text(Field.alphanumeric(s_CUSTOMER_RECORD, 288, 20, false), CS);
        custDobYyyyMmDd = Cobol.text(Field.alphanumeric(s_CUSTOMER_RECORD, 308, 10, false), CS);
        custEftAccountId = Cobol.text(Field.alphanumeric(s_CUSTOMER_RECORD, 318, 10, false), CS);
        custPriCardHolderInd = Cobol.text(Field.alphanumeric(s_CUSTOMER_RECORD, 328, 1, false), CS);
    }

    /** CUSTFILE-STATUS's bytes, its typed fields written into them first. */
    private Field pack_custfileStatus() {
        Cobol.putText(Field.alphanumeric(s_CUSTFILE_STATUS, 0, 1, false), custfileStat1, CS);
        Cobol.putText(Field.alphanumeric(s_CUSTFILE_STATUS, 1, 1, false), custfileStat2, CS);
        return custfileStatus;
    }

    /** CUSTFILE-STATUS's typed fields, read back from its bytes (after a statement wrote them). */
    private void unpack_custfileStatus() {
        custfileStat1 = Cobol.text(Field.alphanumeric(s_CUSTFILE_STATUS, 0, 1, false), CS);
        custfileStat2 = Cobol.text(Field.alphanumeric(s_CUSTFILE_STATUS, 1, 1, false), CS);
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


    private static Integer id_CustomerRecord(byte[] rec) {
        Storage s = Storage.of(rec);
        return Cobol.num(Field.zoned(s, 0, 9, 0, false, false, false), CS).intValue();
    }

    private DetFiles.DetFile CUSTFILE_FILE;

    private final CustomerRecordRepository customerRecordRepository;
    private final DatasetResolver datasets;
    private final CobolFiles files;
    private final MainframeClock clock;

    public Cbcus01cService(CustomerRecordRepository customerRecordRepository, DatasetResolver datasets, CobolFiles files, MainframeClock clock) {
        this.customerRecordRepository = customerRecordRepository;
        this.datasets = datasets;
        this.files = files;
        this.clock = clock;
    }

    /** WORKING-STORAGE (and every storage) as its VALUE clauses set it: each entry point starts from here. */
    private void initialState() {
        System.arraycopy(IMAGE_s_FD_CUSTFILE_REC, 0, s_FD_CUSTFILE_REC.bytes, 0, IMAGE_s_FD_CUSTFILE_REC.length);
        System.arraycopy(IMAGE_s_CUSTOMER_RECORD, 0, s_CUSTOMER_RECORD.bytes, 0, IMAGE_s_CUSTOMER_RECORD.length);
        System.arraycopy(IMAGE_s_CUSTFILE_STATUS, 0, s_CUSTFILE_STATUS.bytes, 0, IMAGE_s_CUSTFILE_STATUS.length);
        System.arraycopy(IMAGE_s_IO_STATUS, 0, s_IO_STATUS.bytes, 0, IMAGE_s_IO_STATUS.length);
        System.arraycopy(IMAGE_s_TWO_BYTES_BINARY, 0, s_TWO_BYTES_BINARY.bytes, 0, IMAGE_s_TWO_BYTES_BINARY.length);
        System.arraycopy(IMAGE_s_IO_STATUS_04, 0, s_IO_STATUS_04.bytes, 0, IMAGE_s_IO_STATUS_04.length);
        System.arraycopy(IMAGE_s_GG_RETURN_CODE, 0, s_GG_RETURN_CODE.bytes, 0, IMAGE_s_GG_RETURN_CODE.length);
        custFirstName = "                         ";
        custMiddleName = "                         ";
        custLastName = "                         ";
        custAddrLine1 = "                                                  ";
        custAddrLine2 = "                                                  ";
        custAddrLine3 = "                                                  ";
        custAddrStateCd = "  ";
        custAddrCountryCd = "   ";
        custAddrZip = "          ";
        custPhoneNum1 = "               ";
        custPhoneNum2 = "               ";
        custGovtIssuedId = "                    ";
        custDobYyyyMmDd = "          ";
        custEftAccountId = "          ";
        custPriCardHolderInd = " ";
        custfileStat1 = " ";
        custfileStat2 = " ";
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
            CUSTFILE_FILE = new DetFiles.Indexed<CustomerRecord>(files, "CUSTFILE", s_FD_CUSTFILE_REC, 0, 500, 0, 9, customerRecordRepository::findAll, e -> e.toRecord(CS), b -> CustomerRecord.fromRecord(b, CS), customerRecordRepository::save, CS).withFindById(rec -> customerRecordRepository.findById(id_CustomerRecord(rec)));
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
        p1000CustfileGetNext();
        p0000CustfileOpen();
        p9000CustfileClose();
        zAbendProgram();
        zDisplayIoStatus(ioStat1, ioStat2);
    }

    /** (MAIN). */
    private void main() {
        // DISPLAY 'START OF EXECUTION OF PROGRAM CBCUS01C'
        Sysout.display("START OF EXECUTION OF PROGRAM CBCUS01C");
        // PERFORM 0000-CUSTFILE-OPEN
        p0000CustfileOpen();
        // PERFORM UNTIL END-OF-FILE = 'Y'
        while (!(endOfFile.equals("Y"))) {
            // IF END-OF-FILE = 'N'
            if (endOfFile.equals("N")) {
                // PERFORM 1000-CUSTFILE-GET-NEXT
                p1000CustfileGetNext();
                // IF END-OF-FILE = 'N'
                if (endOfFile.equals("N")) {
                    // DISPLAY CUSTOMER-RECORD
                    pack_customerRecord();
                    Sysout.display(Cobol.displayText(customerRecord, CS));
                    unpack_customerRecord();
                }
            }
        }
        // PERFORM 9000-CUSTFILE-CLOSE
        p9000CustfileClose();
        // DISPLAY 'END OF EXECUTION OF PROGRAM CBCUS01C'
        Sysout.display("END OF EXECUTION OF PROGRAM CBCUS01C");
        // GOBACK
        if (true) throw new Goback();
    }

    /** 1000-CUSTFILE-GET-NEXT. */
    private void p1000CustfileGetNext() {
        // READ CUSTFILE-FILE INTO CUSTOMER-RECORD
        pack_custfileStatus();
        pack_customerRecord();
        String st1 = CUSTFILE_FILE.readNext();
        Cobol.move(st1, custfileStatus, CS);
        if (st1.startsWith("0")) {
            Cobol.move(fdCustfileRec, customerRecord, CS);
        }
        unpack_custfileStatus();
        unpack_customerRecord();
        // IF CUSTFILE-STATUS = '00'
        if (Cobol.compare(pack_custfileStatus(), "00", CS) == 0) {
            // MOVE 0 TO APPL-RESULT
            applResult = 0L;
            // DISPLAY CUSTOMER-RECORD
            pack_customerRecord();
            Sysout.display(Cobol.displayText(customerRecord, CS));
            unpack_customerRecord();
        } else {
            // ELSE IF CUSTFILE-STATUS = '10'
            if (Cobol.compare(pack_custfileStatus(), "10", CS) == 0) {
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
                // DISPLAY 'ERROR READING CUSTOMER FILE'
                Sysout.display("ERROR READING CUSTOMER FILE");
                // MOVE CUSTFILE-STATUS TO IO-STATUS
                pack_ioStatus();
                pack_custfileStatus();
                Cobol.move(custfileStatus, ioStatus, CS);
                unpack_ioStatus();
                // PERFORM Z-DISPLAY-IO-STATUS
                zDisplayIoStatus(ioStat1, ioStat2);
                // PERFORM Z-ABEND-PROGRAM
                zAbendProgram();
            }
        }
        // EXIT
    }

    /** 0000-CUSTFILE-OPEN. */
    private void p0000CustfileOpen() {
        // MOVE 8 TO APPL-RESULT
        applResult = 8L;
        // OPEN INPUT CUSTFILE-FILE
        pack_custfileStatus();
        String st2 = CUSTFILE_FILE.open("INPUT");
        Cobol.move(st2, custfileStatus, CS);
        unpack_custfileStatus();
        // IF CUSTFILE-STATUS = '00'
        if (Cobol.compare(pack_custfileStatus(), "00", CS) == 0) {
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
            // DISPLAY 'ERROR OPENING CUSTFILE'
            Sysout.display("ERROR OPENING CUSTFILE");
            // MOVE CUSTFILE-STATUS TO IO-STATUS
            pack_ioStatus();
            pack_custfileStatus();
            Cobol.move(custfileStatus, ioStatus, CS);
            unpack_ioStatus();
            // PERFORM Z-DISPLAY-IO-STATUS
            zDisplayIoStatus(ioStat1, ioStat2);
            // PERFORM Z-ABEND-PROGRAM
            zAbendProgram();
        }
        // EXIT
    }

    /** 9000-CUSTFILE-CLOSE. */
    private void p9000CustfileClose() {
        // ADD 8 TO ZERO GIVING APPL-RESULT
        BigDecimal v3 = D8.add(BigDecimal.ZERO);
        applResult = Cobol.binary(v3, 9, true, false, CS);
        // CLOSE CUSTFILE-FILE
        pack_custfileStatus();
        String st4 = CUSTFILE_FILE.close();
        Cobol.move(st4, custfileStatus, CS);
        unpack_custfileStatus();
        // IF CUSTFILE-STATUS = '00'
        if (Cobol.compare(pack_custfileStatus(), "00", CS) == 0) {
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
            // DISPLAY 'ERROR CLOSING CUSTOMER FILE'
            Sysout.display("ERROR CLOSING CUSTOMER FILE");
            // MOVE CUSTFILE-STATUS TO IO-STATUS
            pack_ioStatus();
            pack_custfileStatus();
            Cobol.move(custfileStatus, ioStatus, CS);
            unpack_ioStatus();
            // PERFORM Z-DISPLAY-IO-STATUS
            zDisplayIoStatus(ioStat1, ioStat2);
            // PERFORM Z-ABEND-PROGRAM
            zAbendProgram();
        }
        // EXIT
    }

    /** Z-ABEND-PROGRAM. */
    private void zAbendProgram() {
        // DISPLAY 'ABENDING PROGRAM'
        Sysout.display("ABENDING PROGRAM");
        // MOVE 0 TO TIMING
        long timing = 0L;
        // MOVE 999 TO ABCODE
        long abcode = 999L;
        // CALL 'CEE3ABD' USING ABCODE, TIMING
        if (true) throw CobolAbend.user(BigDecimal.valueOf(abcode).intValue(), "CEE3ABD");
    }

    /** Z-DISPLAY-IO-STATUS. */
    private void zDisplayIoStatus(String ioStat1, String ioStat2) {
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
