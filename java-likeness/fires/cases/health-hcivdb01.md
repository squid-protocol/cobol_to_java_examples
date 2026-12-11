# cobolrt Rule Evidence & Exit-Route Report — HCIVDB01

**Format:** `cobolrt-exit-route/1`  
**Evidence summary:** uses 4 rules; 1 DIFFERS, 3 MATCHED; differs: RT-NUM-BINARY-BYTE-ORDER

## Exercised Rules (#4713)

| Rule ID | Hits | Status | Calibration | Title |
|---|---:|---|---|---|
| `RT-NUM-BINARY-BYTE-ORDER` | 586 | DIFFERS | uncalibrated | A COMP / COMP-4 / BINARY item is big-endian two's complement; a COMP-5 item is in the oracle's native (little-endian) order by default, z/OS's big-endian order under the per-run switch (#7646) |
| `RT-NUM-PACKED-SIGN` | 102 | MATCHED | uncalibrated | A packed item: two digits a byte, the last nibble the sign (D and B negative), written C / D signed and F unsigned |
| `RT-NUM-TRUNC-BINARY` | 26 | MATCHED | uncalibrated | A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold |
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

- **`RT-NUM-TRUNC-BINARY`** (26 hits): A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold
- **`RT-NUM-ZONED-OVERPUNCH`** (22 hits): A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / -

## Per-Program Call-Site Analysis: `HCIVDB01`

- **Source:** `health-hcivdb01/port/service/Hcivdb01Service.java`
- **Scanned `cobolrt` call sites:** 46 (10 safe to simplify, 36 keep `cobolrt`)

### Suggested Simplifications

| Line | Method | Category | Replacement | Evidence | Test to keep |
|---:|---|---|---|---|---|
| 264 | `in_HcazerrsDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (736 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 281 | `in_Hcivdb01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (736 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 284 | `in_Hcivdb01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (736 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 354 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (736 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 355 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (736 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 468 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (736 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 470 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (736 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 476 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (736 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 617 | `p5` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (736 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 619 | `p5` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (736 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |

### Call Sites Keeping `cobolrt` Semantics

| Line | Method | Category | Evidence |
|---:|---|---|---|
| 282 | `in_Hcivdb01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=22 |
| 283 | `in_Hcivdb01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=22 |
| 356 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 358 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 359 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 391 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 472 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=22 |
| 485 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=22 |
| 487 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=26 |
| 492 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 496 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=22 |
| 503 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=22 |
| 505 | `p0` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=22 |
| 507 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=22 |
| 513 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=22 |
| 516 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=22 |
| 518 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=22 |
| 554 | `p3` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=22 |
| 557 | `p3` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=22 |
| 560 | `p3` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=22 |
| 563 | `p3` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=22 |
| 588 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=22 |
| 591 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=22 |
| 594 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=22 |
| 597 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=22 |
| 612 | `p5` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 614 | `p5` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=22 |
| 615 | `p5` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=22 |
| 631 | `p5` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 632 | `p5` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 642 | `p5` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=22 |
| 654 | `p5` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 655 | `p5` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 662 | `p5` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=22 |
| 674 | `p5` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 675 | `p5` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
