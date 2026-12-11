# cobolrt Rule Evidence & Exit-Route Report — LGIPDB01

**Format:** `cobolrt-exit-route/1`  
**Evidence summary:** uses 4 rules; 1 DIFFERS, 3 MATCHED; differs: RT-NUM-BINARY-BYTE-ORDER

## Exercised Rules (#4713)

| Rule ID | Hits | Status | Calibration | Title |
|---|---:|---|---|---|
| `RT-NUM-BINARY-BYTE-ORDER` | 6104 | DIFFERS | uncalibrated | A COMP / COMP-4 / BINARY item is big-endian two's complement; a COMP-5 item is in the oracle's native (little-endian) order by default, z/OS's big-endian order under the per-run switch (#7646) |
| `RT-NUM-PACKED-SIGN` | 486 | MATCHED | uncalibrated | A packed item: two digits a byte, the last nibble the sign (D and B negative), written C / D signed and F unsigned |
| `RT-NUM-TRUNC-BINARY` | 288 | MATCHED | uncalibrated | A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold |
| `RT-NUM-ZONED-OVERPUNCH` | 106 | MATCHED | uncalibrated | A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / - |

## Safe Plain-Java Simplifications (#4716 — 0 quirk hits)

- **`RT-NUM-NONDIGIT-GET-SIGN`**: Lift zoned numeric fields to plain Java long/BigDecimal without Zoned byte-level sign repair. *(Guard: Validate incoming record fields contain only ASCII/EBCDIC digits at boundary ingest.)*
- **`RT-NUM-NONDIGIT-ARITHMETIC`**: Use plain BigDecimal/long arithmetic instead of Zoned.operand non-digit emulation. *(Guard: Keep a boundary digit-validation test on arithmetic inputs.)*
- **`RT-NUM-NONDIGIT-COMPARE`**: Use plain BigDecimal.compareTo / Long.compare instead of Zoned.compareValue. *(Guard: Keep a boundary digit-validation test on compared fields.)*
- **`RT-CBL-MOVE-NONDIGIT`**: Replace Cobol.move on zoned items with typed Java field/DTO assignment. *(Guard: Verify no spaces/letters are moved into numeric receivers.)*
- **`RT-CBL-ZERO-DIVISOR-NAN`**: Replace Cobol.divide NaN propagation with standard Java BigDecimal.divide + explicit zero check. *(Guard: Add a unit test confirming divisors are non-zero (or handled by ON SIZE ERROR).)*
- **`RT-CBL-OSVS-INTERMEDIATE-ALIGN`**: Drop Cobol.align intermediate truncation and use standard BigDecimal expression evaluation. *(Guard: Verify intermediate scales do not rely on OS/VS alignment truncation.)*
- **`RT-CBL-COMPARE-FIGURATIVE`**: Replace Cobol.compare / Cobol.compareFigurative with plain Java String.equals / String.compareTo. *(Guard: Add a unit test asserting compared alphanumeric fields contain no LOW-VALUES (0x00) or HIGH-VALUES (0xFF).)*

## Quirks That Fired (Keep cobolrt semantics)

- **`RT-NUM-TRUNC-BINARY`** (288 hits): A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold
- **`RT-NUM-ZONED-OVERPUNCH`** (106 hits): A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / -

## Per-Program Call-Site Analysis: `LGIPDB01`

- **Source:** `genapp-lgipdb01-generated/port/service/Lgipdb01Service.java`
- **Scanned `cobolrt` call sites:** 161 (31 safe to simplify, 130 keep `cobolrt`)

### Suggested Simplifications

| Line | Method | Category | Replacement | Evidence | Test to keep |
|---:|---|---|---|---|---|
| 564 | `in_LgstsqDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6984 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 581 | `in_Lgipdb01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6984 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 584 | `in_Lgipdb01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6984 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 701 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6984 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 702 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6984 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 826 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6984 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 828 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6984 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 870 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6984 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 895 | `p0` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (6984 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 907 | `p0` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (6984 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 917 | `p0` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (6984 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 930 | `p0` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (6984 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 950 | `p0` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (6984 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 970 | `p0` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (6984 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 990 | `p0` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (6984 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 1035 | `p3` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6984 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1085 | `p3` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6984 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1115 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6984 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1156 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6984 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1181 | `p5` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6984 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1230 | `p5` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6984 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1255 | `p6` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6984 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1300 | `p6` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6984 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1325 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6984 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1371 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6984 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1396 | `p8` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6984 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1463 | `p9` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6984 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1482 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6984 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1547 | `p11` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6984 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1565 | `p12` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6984 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1567 | `p12` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6984 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |

### Call Sites Keeping `cobolrt` Semantics

| Line | Method | Category | Evidence |
|---:|---|---|---|
| 582 | `in_Lgipdb01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 583 | `in_Lgipdb01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 703 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=288 |
| 705 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=288 |
| 706 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=288 |
| 742 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=288 |
| 830 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 879 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 881 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=288 |
| 885 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 887 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 889 | `p0` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=106 |
| 891 | `p0` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=106 |
| 893 | `p0` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=106 |
| 1012 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1048 | `p3` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=288 |
| 1051 | `p3` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=288 |
| 1056 | `p3` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=288 |
| 1059 | `p3` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=288 |
| 1064 | `p3` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1073 | `p3` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1078 | `p3` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1081 | `p3` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1083 | `p3` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1087 | `p3` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1091 | `p3` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1095 | `p3` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1100 | `p3` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1103 | `p3` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1128 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=288 |
| 1131 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=288 |
| 1135 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1144 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1149 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1152 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1154 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1158 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1161 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1166 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1169 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1194 | `p5` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=288 |
| 1197 | `p5` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=288 |
| 1201 | `p5` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1210 | `p5` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1215 | `p5` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1218 | `p5` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1220 | `p5` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1222 | `p5` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1224 | `p5` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1226 | `p5` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1228 | `p5` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1232 | `p5` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1235 | `p5` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1240 | `p5` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1243 | `p5` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1268 | `p6` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=288 |
| 1271 | `p6` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=288 |
| 1275 | `p6` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1282 | `p6` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1284 | `p6` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1286 | `p6` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1288 | `p6` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1290 | `p6` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1292 | `p6` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1294 | `p6` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1296 | `p6` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1298 | `p6` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1302 | `p6` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1305 | `p6` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1310 | `p6` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1313 | `p6` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1337 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=288 |
| 1340 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=288 |
| 1344 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1351 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1353 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1355 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1357 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1359 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1361 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1363 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1365 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1367 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1369 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1373 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1376 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1381 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1384 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1406 | `p8` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1421 | `p8` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1441 | `p9` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1443 | `p9` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1445 | `p9` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1447 | `p9` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1449 | `p9` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1451 | `p9` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1453 | `p9` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1455 | `p9` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1457 | `p9` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1459 | `p9` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1461 | `p9` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1465 | `p9` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1468 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=288 |
| 1472 | `p9` | `move` | fired: RT-NUM-TRUNC-BINARY=288 |
| 1490 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1505 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1525 | `p11` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1527 | `p11` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1529 | `p11` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1531 | `p11` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1533 | `p11` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1535 | `p11` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1537 | `p11` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1539 | `p11` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1541 | `p11` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1543 | `p11` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1545 | `p11` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1549 | `p11` | `move` | fired: RT-NUM-TRUNC-BINARY=288, RT-NUM-ZONED-OVERPUNCH=106 |
| 1558 | `p12` | `move` | fired: RT-NUM-TRUNC-BINARY=288 |
| 1560 | `p12` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=288 |
| 1562 | `p12` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=106 |
| 1563 | `p12` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=106 |
| 1579 | `p12` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=288 |
| 1580 | `p12` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=288 |
| 1590 | `p12` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=106 |
| 1602 | `p12` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=288 |
| 1603 | `p12` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=288 |
| 1610 | `p12` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=106 |
| 1622 | `p12` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=288 |
| 1623 | `p12` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=288 |
