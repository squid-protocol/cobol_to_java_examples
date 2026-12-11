# cobolrt Rule Evidence & Exit-Route Report — LGUCVS01

**Format:** `cobolrt-exit-route/1`  
**Evidence summary:** uses 3 rules; 1 DIFFERS, 2 MATCHED; differs: RT-NUM-BINARY-BYTE-ORDER

## Exercised Rules (#4713)

| Rule ID | Hits | Status | Calibration | Title |
|---|---:|---|---|---|
| `RT-NUM-BINARY-BYTE-ORDER` | 746 | DIFFERS | uncalibrated | A COMP / COMP-4 / BINARY item is big-endian two's complement; a COMP-5 item is in the oracle's native (little-endian) order by default, z/OS's big-endian order under the per-run switch (#7646) |
| `RT-NUM-PACKED-SIGN` | 120 | MATCHED | uncalibrated | A packed item: two digits a byte, the last nibble the sign (D and B negative), written C / D signed and F unsigned |
| `RT-NUM-TRUNC-BINARY` | 28 | MATCHED | uncalibrated | A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold |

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

- **`RT-NUM-TRUNC-BINARY`** (28 hits): A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold

## Per-Program Call-Site Analysis: `LGUCVS01`

- **Source:** `genapp-lgucvs01/port/service/Lgucvs01Service.java`
- **Scanned `cobolrt` call sites:** 39 (12 safe to simplify, 27 keep `cobolrt`)

### Suggested Simplifications

| Line | Method | Category | Replacement | Evidence | Test to keep |
|---:|---|---|---|---|---|
| 264 | `in_LgstsqDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (894 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 281 | `in_Lgucvs01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (894 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 284 | `in_Lgucvs01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (894 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 352 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (894 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 353 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (894 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 530 | `p2` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across RT-CBL-MOVE-NONDIGIT, RT-NUM-ZONED-OVERPUNCH (894 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 531 | `p2` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across RT-CBL-MOVE-NONDIGIT, RT-NUM-ZONED-OVERPUNCH (894 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 533 | `p2` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (894 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 535 | `p2` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (894 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 537 | `p2` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across RT-CBL-MOVE-NONDIGIT, RT-NUM-ZONED-OVERPUNCH (894 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 564 | `p2` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across RT-CBL-MOVE-NONDIGIT, RT-NUM-ZONED-OVERPUNCH (894 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 584 | `p2` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across RT-CBL-MOVE-NONDIGIT, RT-NUM-ZONED-OVERPUNCH (894 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |

### Call Sites Keeping `cobolrt` Semantics

| Line | Method | Category | Evidence |
|---:|---|---|---|
| 282 | `in_Lgucvs01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=28 |
| 283 | `in_Lgucvs01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=28 |
| 354 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=28 |
| 356 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=28 |
| 357 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=28 |
| 393 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=28 |
| 460 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=28 |
| 470 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=28 |
| 472 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=28 |
| 473 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=28 |
| 474 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=28 |
| 478 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=28 |
| 480 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=28 |
| 494 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=28 |
| 495 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=28 |
| 496 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=28 |
| 500 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=28 |
| 502 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=28 |
| 528 | `p2` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=28 |
| 539 | `p2` | `move` | fired: RT-NUM-TRUNC-BINARY=28 |
| 541 | `p2` | `move` | fired: RT-NUM-TRUNC-BINARY=28 |
| 553 | `p2` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=28 |
| 554 | `p2` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=28 |
| 576 | `p2` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=28 |
| 577 | `p2` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=28 |
| 596 | `p2` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=28 |
| 597 | `p2` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=28 |
