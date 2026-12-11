# cobolrt Rule Evidence & Exit-Route Report — HCM1BI01

**Format:** `cobolrt-exit-route/1`  
**Evidence summary:** uses 4 rules; 1 DIFFERS, 3 MATCHED; differs: RT-NUM-BINARY-BYTE-ORDER

## Exercised Rules (#4713)

| Rule ID | Hits | Status | Calibration | Title |
|---|---:|---|---|---|
| `RT-NUM-BINARY-BYTE-ORDER` | 578 | DIFFERS | uncalibrated | A COMP / COMP-4 / BINARY item is big-endian two's complement; a COMP-5 item is in the oracle's native (little-endian) order by default, z/OS's big-endian order under the per-run switch (#7646) |
| `RT-NUM-PACKED-SIGN` | 364 | MATCHED | uncalibrated | A packed item: two digits a byte, the last nibble the sign (D and B negative), written C / D signed and F unsigned |
| `RT-NUM-TRUNC-BINARY` | 4 | MATCHED | uncalibrated | A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold |
| `RT-NUM-ZONED-OVERPUNCH` | 366 | MATCHED | uncalibrated | A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / - |

## Safe Plain-Java Simplifications (#4716 — 0 quirk hits)

- **`RT-NUM-NONDIGIT-GET-SIGN`**: Lift zoned numeric fields to plain Java long/BigDecimal without Zoned byte-level sign repair. *(Guard: Validate incoming record fields contain only ASCII/EBCDIC digits at boundary ingest.)*
- **`RT-NUM-NONDIGIT-ARITHMETIC`**: Use plain BigDecimal/long arithmetic instead of Zoned.operand non-digit emulation. *(Guard: Keep a boundary digit-validation test on arithmetic inputs.)*
- **`RT-NUM-NONDIGIT-COMPARE`**: Use plain BigDecimal.compareTo / Long.compare instead of Zoned.compareValue. *(Guard: Keep a boundary digit-validation test on compared fields.)*
- **`RT-CBL-MOVE-NONDIGIT`**: Replace Cobol.move on zoned items with typed Java field/DTO assignment. *(Guard: Verify no spaces/letters are moved into numeric receivers.)*
- **`RT-CBL-ZERO-DIVISOR-NAN`**: Replace Cobol.divide NaN propagation with standard Java BigDecimal.divide + explicit zero check. *(Guard: Add a unit test confirming divisors are non-zero (or handled by ON SIZE ERROR).)*
- **`RT-CBL-OSVS-INTERMEDIATE-ALIGN`**: Drop Cobol.align intermediate truncation and use standard BigDecimal expression evaluation. *(Guard: Verify intermediate scales do not rely on OS/VS alignment truncation.)*
- **`RT-CBL-COMPARE-FIGURATIVE`**: Replace Cobol.compare / Cobol.compareFigurative with plain Java String.equals / String.compareTo. *(Guard: Add a unit test asserting compared alphanumeric fields contain no LOW-VALUES (0x00) or HIGH-VALUES (0xFF).)*

## Quirks That Fired (Keep cobolrt semantics)

- **`RT-NUM-TRUNC-BINARY`** (4 hits): A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold
- **`RT-NUM-ZONED-OVERPUNCH`** (366 hits): A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / -

## Per-Program Call-Site Analysis: `HCM1BI01`

- **Source:** `health-hcm1bi01/port/service/Hcm1bi01Service.java`
- **Scanned `cobolrt` call sites:** 64 (26 safe to simplify, 38 keep `cobolrt`)

### Suggested Simplifications

| Line | Method | Category | Replacement | Evidence | Test to keep |
|---:|---|---|---|---|---|
| 250 | `in_Hcimdb01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1312 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 255 | `in_Hcimdb01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1312 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 256 | `in_Hcimdb01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1312 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 258 | `in_Hcimdb01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1312 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 259 | `in_Hcimdb01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1312 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 260 | `in_Hcimdb01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1312 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 261 | `in_Hcimdb01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1312 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 289 | `in_HcazerrsDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1312 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 306 | `in_Hcm1bi01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1312 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 311 | `in_Hcm1bi01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1312 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 312 | `in_Hcm1bi01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1312 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 314 | `in_Hcm1bi01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1312 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 315 | `in_Hcm1bi01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1312 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 316 | `in_Hcm1bi01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1312 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 317 | `in_Hcm1bi01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1312 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 390 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1312 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 391 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1312 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 503 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1312 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 505 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1312 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 511 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1312 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 551 | `p0` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE, RT-NUM-NONDIGIT-COMPARE (1312 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 554 | `p0` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE, RT-NUM-NONDIGIT-COMPARE (1312 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 557 | `p0` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE, RT-NUM-NONDIGIT-COMPARE (1312 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 560 | `p0` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE, RT-NUM-NONDIGIT-COMPARE (1312 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 615 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1312 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 617 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1312 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |

### Call Sites Keeping `cobolrt` Semantics

| Line | Method | Category | Evidence |
|---:|---|---|---|
| 251 | `in_Hcimdb01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=366 |
| 252 | `in_Hcimdb01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=366 |
| 253 | `in_Hcimdb01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=4 |
| 254 | `in_Hcimdb01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=366 |
| 257 | `in_Hcimdb01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=366 |
| 307 | `in_Hcm1bi01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=366 |
| 308 | `in_Hcm1bi01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=366 |
| 309 | `in_Hcm1bi01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=4 |
| 310 | `in_Hcm1bi01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=366 |
| 313 | `in_Hcm1bi01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=366 |
| 392 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=4 |
| 394 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=4 |
| 395 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=4 |
| 427 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=4 |
| 507 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=366 |
| 520 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=366 |
| 522 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=4 |
| 527 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=4 |
| 531 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=366 |
| 538 | `p0` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=366 |
| 549 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=4 |
| 553 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=366 |
| 556 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=366 |
| 559 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=366 |
| 562 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=366 |
| 597 | `p3` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=4 |
| 598 | `p3` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=4 |
| 610 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=4 |
| 612 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=366 |
| 613 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=366 |
| 629 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=4 |
| 630 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=4 |
| 640 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=366 |
| 652 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=4 |
| 653 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=4 |
| 660 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=366 |
| 672 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=4 |
| 673 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=4 |
