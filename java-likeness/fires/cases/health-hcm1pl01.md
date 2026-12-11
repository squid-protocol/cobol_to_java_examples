# cobolrt Rule Evidence & Exit-Route Report — HCM1PL01

**Format:** `cobolrt-exit-route/1`  
**Evidence summary:** uses 4 rules; 1 DIFFERS, 3 MATCHED; differs: RT-NUM-BINARY-BYTE-ORDER

## Exercised Rules (#4713)

| Rule ID | Hits | Status | Calibration | Title |
|---|---:|---|---|---|
| `RT-NUM-BINARY-BYTE-ORDER` | 1266 | DIFFERS | uncalibrated | A COMP / COMP-4 / BINARY item is big-endian two's complement; a COMP-5 item is in the oracle's native (little-endian) order by default, z/OS's big-endian order under the per-run switch (#7646) |
| `RT-NUM-PACKED-SIGN` | 316 | MATCHED | uncalibrated | A packed item: two digits a byte, the last nibble the sign (D and B negative), written C / D signed and F unsigned |
| `RT-NUM-TRUNC-BINARY` | 22 | MATCHED | uncalibrated | A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold |
| `RT-NUM-ZONED-OVERPUNCH` | 32 | MATCHED | uncalibrated | A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / - |

## Safe Plain-Java Simplifications (#4716 — 0 quirk hits)

- **`RT-NUM-NONDIGIT-GET-SIGN`**: Lift zoned numeric fields to plain Java long/BigDecimal without Zoned byte-level sign repair. *(Guard: Validate incoming record fields contain only ASCII/EBCDIC digits at boundary ingest.)*
- **`RT-NUM-NONDIGIT-ARITHMETIC`**: Use plain BigDecimal/long arithmetic instead of Zoned.operand non-digit emulation. *(Guard: Keep a boundary digit-validation test on arithmetic inputs.)*
- **`RT-NUM-NONDIGIT-COMPARE`**: Use plain BigDecimal.compareTo / Long.compare instead of Zoned.compareValue. *(Guard: Keep a boundary digit-validation test on compared fields.)*
- **`RT-CBL-MOVE-NONDIGIT`**: Replace Cobol.move on zoned items with typed Java field/DTO assignment. *(Guard: Verify no spaces/letters are moved into numeric receivers.)*
- **`RT-CBL-ZERO-DIVISOR-NAN`**: Replace Cobol.divide NaN propagation with standard Java BigDecimal.divide + explicit zero check. *(Guard: Add a unit test confirming divisors are non-zero (or handled by ON SIZE ERROR).)*
- **`RT-CBL-OSVS-INTERMEDIATE-ALIGN`**: Drop Cobol.align intermediate truncation and use standard BigDecimal expression evaluation. *(Guard: Verify intermediate scales do not rely on OS/VS alignment truncation.)*
- **`RT-CBL-COMPARE-FIGURATIVE`**: Replace Cobol.compare / Cobol.compareFigurative with plain Java String.equals / String.compareTo. *(Guard: Add a unit test asserting compared alphanumeric fields contain no LOW-VALUES (0x00) or HIGH-VALUES (0xFF).)*

## Quirks That Fired (Keep cobolrt semantics)

- **`RT-NUM-TRUNC-BINARY`** (22 hits): A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold
- **`RT-NUM-ZONED-OVERPUNCH`** (32 hits): A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / -

## Per-Program Call-Site Analysis: `HCM1PL01`

- **Source:** `health-hcm1pl01/port/service/Hcm1pl01Service.java`
- **Scanned `cobolrt` call sites:** 77 (25 safe to simplify, 52 keep `cobolrt`)

### Suggested Simplifications

| Line | Method | Category | Replacement | Evidence | Test to keep |
|---:|---|---|---|---|---|
| 367 | `in_Hcm1bi01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 372 | `in_Hcm1bi01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 373 | `in_Hcm1bi01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 375 | `in_Hcm1bi01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 376 | `in_Hcm1bi01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 377 | `in_Hcm1bi01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 378 | `in_Hcm1bi01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 406 | `in_Hcm1pl01CommArea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 411 | `in_Hcm1pl01CommArea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 412 | `in_Hcm1pl01CommArea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 414 | `in_Hcm1pl01CommArea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 415 | `in_Hcm1pl01CommArea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 416 | `in_Hcm1pl01CommArea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 417 | `in_Hcm1pl01CommArea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 445 | `in_Hcp1bi01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 448 | `in_Hcp1bi01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 508 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 509 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 922 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1086 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1112 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1114 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1260 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1269 | `p8` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1278 | `p9` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |

### Call Sites Keeping `cobolrt` Semantics

| Line | Method | Category | Evidence |
|---:|---|---|---|
| 368 | `in_Hcm1bi01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=22, RT-NUM-ZONED-OVERPUNCH=32 |
| 369 | `in_Hcm1bi01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=22, RT-NUM-ZONED-OVERPUNCH=32 |
| 370 | `in_Hcm1bi01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=22 |
| 371 | `in_Hcm1bi01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=22, RT-NUM-ZONED-OVERPUNCH=32 |
| 374 | `in_Hcm1bi01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=22, RT-NUM-ZONED-OVERPUNCH=32 |
| 407 | `in_Hcm1pl01CommArea` | `move` | fired: RT-NUM-TRUNC-BINARY=22, RT-NUM-ZONED-OVERPUNCH=32 |
| 408 | `in_Hcm1pl01CommArea` | `move` | fired: RT-NUM-TRUNC-BINARY=22, RT-NUM-ZONED-OVERPUNCH=32 |
| 409 | `in_Hcm1pl01CommArea` | `move` | fired: RT-NUM-TRUNC-BINARY=22 |
| 410 | `in_Hcm1pl01CommArea` | `move` | fired: RT-NUM-TRUNC-BINARY=22, RT-NUM-ZONED-OVERPUNCH=32 |
| 413 | `in_Hcm1pl01CommArea` | `move` | fired: RT-NUM-TRUNC-BINARY=22, RT-NUM-ZONED-OVERPUNCH=32 |
| 446 | `in_Hcp1bi01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=22, RT-NUM-ZONED-OVERPUNCH=32 |
| 447 | `in_Hcp1bi01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=22, RT-NUM-ZONED-OVERPUNCH=32 |
| 510 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 512 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 513 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 539 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 826 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 827 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 911 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 912 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 924 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=22, RT-NUM-ZONED-OVERPUNCH=32 |
| 926 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=22 |
| 938 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 939 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 947 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=32 |
| 949 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=32 |
| 951 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=32 |
| 953 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=32 |
| 955 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=32 |
| 960 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=32 |
| 962 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=32 |
| 964 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=32 |
| 966 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=32 |
| 968 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=32 |
| 973 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=32 |
| 975 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=32 |
| 977 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=32 |
| 979 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=32 |
| 981 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=32 |
| 1032 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 1033 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 1070 | `p3` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 1071 | `p3` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 1088 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=22, RT-NUM-ZONED-OVERPUNCH=32 |
| 1100 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 1101 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 1222 | `p5` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 1223 | `p5` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 1248 | `p6` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 1249 | `p6` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 1330 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 1331 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
