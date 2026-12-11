# cobolrt Rule Evidence & Exit-Route Report — HCIMDB01

**Format:** `cobolrt-exit-route/1`  
**Evidence summary:** uses 4 rules; 1 DIFFERS, 3 MATCHED; differs: RT-NUM-BINARY-BYTE-ORDER

## Exercised Rules (#4713)

| Rule ID | Hits | Status | Calibration | Title |
|---|---:|---|---|---|
| `RT-NUM-BINARY-BYTE-ORDER` | 514 | DIFFERS | uncalibrated | A COMP / COMP-4 / BINARY item is big-endian two's complement; a COMP-5 item is in the oracle's native (little-endian) order by default, z/OS's big-endian order under the per-run switch (#7646) |
| `RT-NUM-PACKED-SIGN` | 124 | MATCHED | uncalibrated | A packed item: two digits a byte, the last nibble the sign (D and B negative), written C / D signed and F unsigned |
| `RT-NUM-TRUNC-BINARY` | 6 | MATCHED | uncalibrated | A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold |
| `RT-NUM-ZONED-OVERPUNCH` | 24 | MATCHED | uncalibrated | A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / - |

## Safe Plain-Java Simplifications (#4716 — 0 quirk hits)

- **`RT-NUM-NONDIGIT-GET-SIGN`**: Lift zoned numeric fields to plain Java long/BigDecimal without Zoned byte-level sign repair. *(Guard: Validate incoming record fields contain only ASCII/EBCDIC digits at boundary ingest.)*
- **`RT-NUM-NONDIGIT-ARITHMETIC`**: Use plain BigDecimal/long arithmetic instead of Zoned.operand non-digit emulation. *(Guard: Keep a boundary digit-validation test on arithmetic inputs.)*
- **`RT-NUM-NONDIGIT-COMPARE`**: Use plain BigDecimal.compareTo / Long.compare instead of Zoned.compareValue. *(Guard: Keep a boundary digit-validation test on compared fields.)*
- **`RT-CBL-MOVE-NONDIGIT`**: Replace Cobol.move on zoned items with typed Java field/DTO assignment. *(Guard: Verify no spaces/letters are moved into numeric receivers.)*
- **`RT-CBL-ZERO-DIVISOR-NAN`**: Replace Cobol.divide NaN propagation with standard Java BigDecimal.divide + explicit zero check. *(Guard: Add a unit test confirming divisors are non-zero (or handled by ON SIZE ERROR).)*
- **`RT-CBL-OSVS-INTERMEDIATE-ALIGN`**: Drop Cobol.align intermediate truncation and use standard BigDecimal expression evaluation. *(Guard: Verify intermediate scales do not rely on OS/VS alignment truncation.)*
- **`RT-CBL-COMPARE-FIGURATIVE`**: Replace Cobol.compare / Cobol.compareFigurative with plain Java String.equals / String.compareTo. *(Guard: Add a unit test asserting compared alphanumeric fields contain no LOW-VALUES (0x00) or HIGH-VALUES (0xFF).)*

## Quirks That Fired (Keep cobolrt semantics)

- **`RT-NUM-TRUNC-BINARY`** (6 hits): A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold
- **`RT-NUM-ZONED-OVERPUNCH`** (24 hits): A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / -

## Per-Program Call-Site Analysis: `HCIMDB01`

- **Source:** `health-hcimdb01/port/service/Hcimdb01Service.java`
- **Scanned `cobolrt` call sites:** 61 (15 safe to simplify, 46 keep `cobolrt`)

### Suggested Simplifications

| Line | Method | Category | Replacement | Evidence | Test to keep |
|---:|---|---|---|---|---|
| 279 | `in_HcazerrsDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (668 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 296 | `in_Hcimdb01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (668 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 301 | `in_Hcimdb01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (668 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 302 | `in_Hcimdb01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (668 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 304 | `in_Hcimdb01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (668 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 305 | `in_Hcimdb01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (668 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 306 | `in_Hcimdb01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (668 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 307 | `in_Hcimdb01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (668 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 384 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (668 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 385 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (668 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 499 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (668 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 501 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (668 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 507 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (668 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 675 | `p6` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (668 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 677 | `p6` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (668 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |

### Call Sites Keeping `cobolrt` Semantics

| Line | Method | Category | Evidence |
|---:|---|---|---|
| 297 | `in_Hcimdb01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=24 |
| 298 | `in_Hcimdb01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=24 |
| 299 | `in_Hcimdb01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=6 |
| 300 | `in_Hcimdb01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=24 |
| 303 | `in_Hcimdb01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=24 |
| 386 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 388 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 389 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 421 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 503 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=24 |
| 516 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=24 |
| 518 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=6 |
| 523 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 527 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=24 |
| 534 | `p0` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=24 |
| 536 | `p0` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=24 |
| 578 | `p3` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=24 |
| 583 | `p3` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=24 |
| 586 | `p3` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=24 |
| 589 | `p3` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=24 |
| 611 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=24 |
| 618 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=24 |
| 621 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=24 |
| 625 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=24 |
| 628 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=24 |
| 644 | `p5` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 646 | `p5` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=24 |
| 648 | `p5` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=24 |
| 650 | `p5` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=24 |
| 652 | `p5` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=24 |
| 654 | `p5` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=24 |
| 656 | `p5` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=24 |
| 658 | `p5` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=24 |
| 660 | `p5` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=24 |
| 662 | `p5` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=24 |
| 670 | `p6` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 672 | `p6` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=24 |
| 673 | `p6` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=24 |
| 689 | `p6` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 690 | `p6` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 700 | `p6` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=24 |
| 712 | `p6` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 713 | `p6` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 720 | `p6` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=24 |
| 732 | `p6` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 733 | `p6` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
