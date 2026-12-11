# cobolrt Rule Evidence & Exit-Route Report — LGUPOL01

**Format:** `cobolrt-exit-route/1`  
**Evidence summary:** uses 4 rules; 2 DIFFERS, 2 MATCHED; differs: RT-CBL-MOVE-SAME-ZONED-SHAPE, RT-NUM-BINARY-BYTE-ORDER

## Exercised Rules (#4713)

| Rule ID | Hits | Status | Calibration | Title |
|---|---:|---|---|---|
| `RT-CBL-MOVE-SAME-ZONED-SHAPE` | 34 | DIFFERS | uncalibrated | A MOVE between zoned items of one shape (digits, scale, sign, sign position, size) copies the bytes: a non-digit travels as it is, no sign rewrite |
| `RT-NUM-BINARY-BYTE-ORDER` | 3780 | DIFFERS | uncalibrated | A COMP / COMP-4 / BINARY item is big-endian two's complement; a COMP-5 item is in the oracle's native (little-endian) order by default, z/OS's big-endian order under the per-run switch (#7646) |
| `RT-NUM-PACKED-SIGN` | 558 | MATCHED | uncalibrated | A packed item: two digits a byte, the last nibble the sign (D and B negative), written C / D signed and F unsigned |
| `RT-NUM-TRUNC-BINARY` | 124 | MATCHED | uncalibrated | A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold |

## Safe Plain-Java Simplifications (#4716 — 0 quirk hits)

- **`RT-NUM-NONDIGIT-GET-SIGN`**: Lift zoned numeric fields to plain Java long/BigDecimal without Zoned byte-level sign repair. *(Guard: Validate incoming record fields contain only ASCII/EBCDIC digits at boundary ingest.)*
- **`RT-NUM-NONDIGIT-ARITHMETIC`**: Use plain BigDecimal/long arithmetic instead of Zoned.operand non-digit emulation. *(Guard: Keep a boundary digit-validation test on arithmetic inputs.)*
- **`RT-NUM-NONDIGIT-COMPARE`**: Use plain BigDecimal.compareTo / Long.compare instead of Zoned.compareValue. *(Guard: Keep a boundary digit-validation test on compared fields.)*
- **`RT-CBL-MOVE-NONDIGIT`**: Replace Cobol.move on zoned items with typed Java field/DTO assignment. *(Guard: Verify no spaces/letters are moved into numeric receivers.)*
- **`RT-NUM-ZONED-OVERPUNCH`**: Use standard signed decimal parsing instead of EBCDIC/ASCII overpunch ({A-I/}J-R) decoding. *(Guard: Assert external inputs use standard +/- or unsigned digits.)*
- **`RT-CBL-ZERO-DIVISOR-NAN`**: Replace Cobol.divide NaN propagation with standard Java BigDecimal.divide + explicit zero check. *(Guard: Add a unit test confirming divisors are non-zero (or handled by ON SIZE ERROR).)*
- **`RT-CBL-OSVS-INTERMEDIATE-ALIGN`**: Drop Cobol.align intermediate truncation and use standard BigDecimal expression evaluation. *(Guard: Verify intermediate scales do not rely on OS/VS alignment truncation.)*
- **`RT-CBL-COMPARE-FIGURATIVE`**: Replace Cobol.compare / Cobol.compareFigurative with plain Java String.equals / String.compareTo. *(Guard: Add a unit test asserting compared alphanumeric fields contain no LOW-VALUES (0x00) or HIGH-VALUES (0xFF).)*

## Quirks That Fired (Keep cobolrt semantics)

- **`RT-NUM-TRUNC-BINARY`** (124 hits): A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold

## Per-Program Call-Site Analysis: `LGUPOL01`

- **Source:** `genapp-lgupol01-generated/port/service/Lgupdb01Service.java`
- **Scanned `cobolrt` call sites:** 82 (31 safe to simplify, 51 keep `cobolrt`)

### Suggested Simplifications

| Line | Method | Category | Replacement | Evidence | Test to keep |
|---:|---|---|---|---|---|
| 550 | `in_Lgupvs01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (4496 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 553 | `in_Lgupvs01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (4496 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 573 | `in_LgstsqDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (4496 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 590 | `in_Lgupdb01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (4496 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 593 | `in_Lgupdb01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (4496 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 747 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (4496 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 748 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (4496 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 870 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (4496 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 872 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (4496 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 902 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (4496 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 921 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across RT-CBL-MOVE-NONDIGIT, RT-NUM-ZONED-OVERPUNCH (4496 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 923 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across RT-CBL-MOVE-NONDIGIT, RT-NUM-ZONED-OVERPUNCH (4496 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 964 | `p3` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (4496 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 977 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (4496 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1011 | `p4` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (4496 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 1013 | `p4` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (4496 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 1016 | `p4` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (4496 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 1019 | `p4` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (4496 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 1024 | `p4` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE, RT-NUM-NONDIGIT-COMPARE (4496 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 1037 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (4496 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1092 | `p5` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (4496 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1103 | `p5` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (4496 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1129 | `p6` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (4496 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1165 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (4496 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1204 | `p8` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (4496 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1242 | `p9` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across RT-CBL-MOVE-NONDIGIT, RT-NUM-ZONED-OVERPUNCH (4496 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1243 | `p9` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across RT-CBL-MOVE-NONDIGIT, RT-NUM-ZONED-OVERPUNCH (4496 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1245 | `p9` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (4496 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1247 | `p9` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (4496 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1270 | `p9` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across RT-CBL-MOVE-NONDIGIT, RT-NUM-ZONED-OVERPUNCH (4496 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1290 | `p9` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across RT-CBL-MOVE-NONDIGIT, RT-NUM-ZONED-OVERPUNCH (4496 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |

### Call Sites Keeping `cobolrt` Semantics

| Line | Method | Category | Evidence |
|---:|---|---|---|
| 551 | `in_Lgupvs01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=124 |
| 552 | `in_Lgupvs01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=124 |
| 591 | `in_Lgupdb01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=124 |
| 592 | `in_Lgupdb01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=124 |
| 749 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=124 |
| 751 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=124 |
| 752 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=124 |
| 788 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=124 |
| 874 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=124 |
| 911 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=124 |
| 913 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=124 |
| 917 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=124 |
| 919 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=124 |
| 937 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=124 |
| 938 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=124 |
| 986 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=124 |
| 989 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=124 |
| 998 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=124 |
| 1033 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=124 |
| 1035 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=124 |
| 1057 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=124 |
| 1058 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=124 |
| 1064 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=124 |
| 1070 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=124 |
| 1076 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=124 |
| 1079 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=124 |
| 1098 | `p5` | `move` | fired: RT-NUM-TRUNC-BINARY=124 |
| 1101 | `p5` | `move` | fired: RT-NUM-TRUNC-BINARY=124 |
| 1110 | `p5` | `move` | fired: RT-NUM-TRUNC-BINARY=124 |
| 1125 | `p6` | `move` | fired: RT-NUM-TRUNC-BINARY=124 |
| 1127 | `p6` | `move` | fired: RT-NUM-TRUNC-BINARY=124 |
| 1146 | `p6` | `move` | fired: RT-NUM-TRUNC-BINARY=124 |
| 1149 | `p6` | `move` | fired: RT-NUM-TRUNC-BINARY=124 |
| 1161 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=124 |
| 1163 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=124 |
| 1181 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=124 |
| 1184 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=124 |
| 1196 | `p8` | `move` | fired: RT-NUM-TRUNC-BINARY=124 |
| 1198 | `p8` | `move` | fired: RT-NUM-TRUNC-BINARY=124 |
| 1200 | `p8` | `move` | fired: RT-NUM-TRUNC-BINARY=124 |
| 1202 | `p8` | `move` | fired: RT-NUM-TRUNC-BINARY=124 |
| 1223 | `p8` | `move` | fired: RT-NUM-TRUNC-BINARY=124 |
| 1226 | `p8` | `move` | fired: RT-NUM-TRUNC-BINARY=124 |
| 1238 | `p9` | `move` | fired: RT-NUM-TRUNC-BINARY=124 |
| 1240 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=124 |
| 1259 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=124 |
| 1260 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=124 |
| 1282 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=124 |
| 1283 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=124 |
| 1302 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=124 |
| 1303 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=124 |
