# cobolrt Rule Evidence & Exit-Route Report — HCMABA01

**Format:** `cobolrt-exit-route/1`  
**Evidence summary:** uses 4 rules; 1 DIFFERS, 3 MATCHED; differs: RT-NUM-BINARY-BYTE-ORDER

## Exercised Rules (#4713)

| Rule ID | Hits | Status | Calibration | Title |
|---|---:|---|---|---|
| `RT-NUM-BINARY-BYTE-ORDER` | 722 | DIFFERS | uncalibrated | A COMP / COMP-4 / BINARY item is big-endian two's complement; a COMP-5 item is in the oracle's native (little-endian) order by default, z/OS's big-endian order under the per-run switch (#7646) |
| `RT-NUM-PACKED-SIGN` | 114 | MATCHED | uncalibrated | A packed item: two digits a byte, the last nibble the sign (D and B negative), written C / D signed and F unsigned |
| `RT-NUM-TRUNC-BINARY` | 28 | MATCHED | uncalibrated | A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold |
| `RT-NUM-ZONED-OVERPUNCH` | 22 | MATCHED | uncalibrated | A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / - |

## Safe Plain-Java Simplifications (#4716 — 0 quirk hits)

- **`RT-NUM-NONDIGIT-GET-SIGN`**: Lift zoned numeric fields to plain Java long/BigDecimal without Zoned byte-level sign repair. *(Guard: Validate incoming record fields contain only ASCII/EBCDIC digits at boundary ingest.)*
- **`RT-NUM-NONDIGIT-ARITHMETIC`**: Use plain BigDecimal/long arithmetic instead of Zoned.operand non-digit emulation. *(Guard: Keep a boundary digit-validation test on arithmetic inputs.)*
- **`RT-NUM-NONDIGIT-COMPARE`**: Use plain BigDecimal.compareTo / Long.compare instead of Zoned.compareValue. *(Guard: Keep a boundary digit-validation test on compared fields.)*
- **`RT-CBL-MOVE-NONDIGIT`**: Replace Cobol.move on zoned items with typed Java field/DTO assignment. *(Guard: Verify no spaces/letters are moved into numeric receivers.)*
- **`RT-CBL-ZERO-DIVISOR-NAN`**: Replace Cobol.divide NaN propagation with standard Java BigDecimal.divide + explicit zero check. *(Guard: Add a unit test confirming divisors are non-zero (or handled by ON SIZE ERROR).)*
- **`RT-CBL-OSVS-INTERMEDIATE-ALIGN`**: Drop Cobol.align intermediate truncation and use standard BigDecimal expression evaluation. *(Guard: Verify intermediate scales do not rely on OS/VS alignment truncation.)*
- **`RT-CBL-COMPARE-FIGURATIVE`**: Replace Cobol.compare / Cobol.compareFigurative with plain Java String.equals / String.compareTo. *(Guard: Add a unit test asserting compared alphanumeric fields contain no LOW-VALUES (0x00) or HIGH-VALUES (0xFF).)*

## Quirks That Fired (Keep cobolrt semantics)

- **`RT-NUM-TRUNC-BINARY`** (28 hits): A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold
- **`RT-NUM-ZONED-OVERPUNCH`** (22 hits): A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / -

## Per-Program Call-Site Analysis: `HCMABA01`

- **Source:** `health-hcmaba01/port/service/Hcmaba01Service.java`
- **Scanned `cobolrt` call sites:** 44 (14 safe to simplify, 30 keep `cobolrt`)

### Suggested Simplifications

| Line | Method | Category | Replacement | Evidence | Test to keep |
|---:|---|---|---|---|---|
| 245 | `in_Hcmadb01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (886 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 248 | `in_Hcmadb01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (886 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 268 | `in_Hcmadb02Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (886 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 271 | `in_Hcmadb02Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (886 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 291 | `in_HcazerrsDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (886 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 308 | `in_Hcmaba01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (886 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 311 | `in_Hcmaba01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (886 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 375 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (886 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 376 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (886 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 489 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (886 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 491 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (886 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 497 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (886 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 607 | `p5` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (886 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 609 | `p5` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (886 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |

### Call Sites Keeping `cobolrt` Semantics

| Line | Method | Category | Evidence |
|---:|---|---|---|
| 246 | `in_Hcmadb01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=28, RT-NUM-ZONED-OVERPUNCH=22 |
| 247 | `in_Hcmadb01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=28, RT-NUM-ZONED-OVERPUNCH=22 |
| 269 | `in_Hcmadb02Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=28, RT-NUM-ZONED-OVERPUNCH=22 |
| 270 | `in_Hcmadb02Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=28, RT-NUM-ZONED-OVERPUNCH=22 |
| 309 | `in_Hcmaba01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=28, RT-NUM-ZONED-OVERPUNCH=22 |
| 310 | `in_Hcmaba01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=28, RT-NUM-ZONED-OVERPUNCH=22 |
| 377 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=28 |
| 379 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=28 |
| 380 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=28 |
| 412 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=28 |
| 493 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=28, RT-NUM-ZONED-OVERPUNCH=22 |
| 506 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=28, RT-NUM-ZONED-OVERPUNCH=22 |
| 508 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=28 |
| 513 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=28 |
| 517 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=28, RT-NUM-ZONED-OVERPUNCH=22 |
| 566 | `p3` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=28 |
| 567 | `p3` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=28 |
| 589 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=28 |
| 590 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=28 |
| 602 | `p5` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=28 |
| 604 | `p5` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=22 |
| 605 | `p5` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=22 |
| 621 | `p5` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=28 |
| 622 | `p5` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=28 |
| 632 | `p5` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=22 |
| 644 | `p5` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=28 |
| 645 | `p5` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=28 |
| 652 | `p5` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=22 |
| 664 | `p5` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=28 |
| 665 | `p5` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=28 |
