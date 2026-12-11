# cobolrt Rule Evidence & Exit-Route Report — HCMADB02

**Format:** `cobolrt-exit-route/1`  
**Evidence summary:** uses 4 rules; 1 DIFFERS, 3 MATCHED; differs: RT-NUM-BINARY-BYTE-ORDER

## Exercised Rules (#4713)

| Rule ID | Hits | Status | Calibration | Title |
|---|---:|---|---|---|
| `RT-NUM-BINARY-BYTE-ORDER` | 486 | DIFFERS | uncalibrated | A COMP / COMP-4 / BINARY item is big-endian two's complement; a COMP-5 item is in the oracle's native (little-endian) order by default, z/OS's big-endian order under the per-run switch (#7646) |
| `RT-NUM-PACKED-SIGN` | 84 | MATCHED | uncalibrated | A packed item: two digits a byte, the last nibble the sign (D and B negative), written C / D signed and F unsigned |
| `RT-NUM-TRUNC-BINARY` | 22 | MATCHED | uncalibrated | A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold |
| `RT-NUM-ZONED-OVERPUNCH` | 20 | MATCHED | uncalibrated | A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / - |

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
- **`RT-NUM-ZONED-OVERPUNCH`** (20 hits): A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / -

## Per-Program Call-Site Analysis: `HCMADB02`

- **Source:** `health-hcmadb02/port/service/Hcmadb02Service.java`
- **Scanned `cobolrt` call sites:** 74 (26 safe to simplify, 48 keep `cobolrt`)

### Suggested Simplifications

| Line | Method | Category | Replacement | Evidence | Test to keep |
|---:|---|---|---|---|---|
| 290 | `in_HcazerrsDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (612 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 307 | `in_Hcmadb02Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (612 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 310 | `in_Hcmadb02Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (612 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 386 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (612 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 387 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (612 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 508 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (612 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 510 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (612 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 526 | `p2` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (612 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 557 | `p2` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (612 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 593 | `p3` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (612 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 595 | `p3` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (612 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 598 | `p3` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (612 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 600 | `p3` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (612 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 604 | `p3` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (612 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 607 | `p3` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (612 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 609 | `p3` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (612 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 613 | `p3` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (612 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 617 | `p3` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (612 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 620 | `p3` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (612 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 622 | `p3` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (612 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 626 | `p3` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (612 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 630 | `p3` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (612 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 634 | `p3` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (612 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 686 | `p6` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (612 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 719 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (612 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 721 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (612 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |

### Call Sites Keeping `cobolrt` Semantics

| Line | Method | Category | Evidence |
|---:|---|---|---|
| 308 | `in_Hcmadb02Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=22, RT-NUM-ZONED-OVERPUNCH=20 |
| 309 | `in_Hcmadb02Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=22, RT-NUM-ZONED-OVERPUNCH=20 |
| 388 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 390 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 391 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 423 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 512 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=22, RT-NUM-ZONED-OVERPUNCH=20 |
| 535 | `p2` | `move` | fired: RT-NUM-TRUNC-BINARY=22, RT-NUM-ZONED-OVERPUNCH=20 |
| 537 | `p2` | `move` | fired: RT-NUM-TRUNC-BINARY=22 |
| 542 | `p2` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 546 | `p2` | `move` | fired: RT-NUM-TRUNC-BINARY=22, RT-NUM-ZONED-OVERPUNCH=20 |
| 553 | `p2` | `move` | fired: RT-NUM-TRUNC-BINARY=22, RT-NUM-ZONED-OVERPUNCH=20 |
| 555 | `p2` | `move` | fired: RT-NUM-TRUNC-BINARY=22, RT-NUM-ZONED-OVERPUNCH=20 |
| 564 | `p3` | `move` | fired: RT-NUM-TRUNC-BINARY=22, RT-NUM-ZONED-OVERPUNCH=20 |
| 566 | `p3` | `move` | fired: RT-NUM-TRUNC-BINARY=22, RT-NUM-ZONED-OVERPUNCH=20 |
| 568 | `p3` | `move` | fired: RT-NUM-TRUNC-BINARY=22, RT-NUM-ZONED-OVERPUNCH=20 |
| 570 | `p3` | `move` | fired: RT-NUM-TRUNC-BINARY=22, RT-NUM-ZONED-OVERPUNCH=20 |
| 572 | `p3` | `move` | fired: RT-NUM-TRUNC-BINARY=22, RT-NUM-ZONED-OVERPUNCH=20 |
| 574 | `p3` | `move` | fired: RT-NUM-TRUNC-BINARY=22, RT-NUM-ZONED-OVERPUNCH=20 |
| 576 | `p3` | `move` | fired: RT-NUM-TRUNC-BINARY=22, RT-NUM-ZONED-OVERPUNCH=20 |
| 579 | `p3` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 581 | `p3` | `move` | fired: RT-NUM-TRUNC-BINARY=22, RT-NUM-ZONED-OVERPUNCH=20 |
| 584 | `p3` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 589 | `p3` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 591 | `p3` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=20 |
| 640 | `p3` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 658 | `p5` | `move` | fired: RT-NUM-TRUNC-BINARY=22, RT-NUM-ZONED-OVERPUNCH=20 |
| 660 | `p5` | `move` | fired: RT-NUM-TRUNC-BINARY=22, RT-NUM-ZONED-OVERPUNCH=20 |
| 662 | `p5` | `move` | fired: RT-NUM-TRUNC-BINARY=22, RT-NUM-ZONED-OVERPUNCH=20 |
| 664 | `p5` | `move` | fired: RT-NUM-TRUNC-BINARY=22, RT-NUM-ZONED-OVERPUNCH=20 |
| 666 | `p5` | `move` | fired: RT-NUM-TRUNC-BINARY=22, RT-NUM-ZONED-OVERPUNCH=20 |
| 670 | `p5` | `move` | fired: RT-NUM-TRUNC-BINARY=22, RT-NUM-ZONED-OVERPUNCH=20 |
| 672 | `p5` | `move` | fired: RT-NUM-TRUNC-BINARY=22, RT-NUM-ZONED-OVERPUNCH=20 |
| 674 | `p5` | `move` | fired: RT-NUM-TRUNC-BINARY=22, RT-NUM-ZONED-OVERPUNCH=20 |
| 676 | `p5` | `move` | fired: RT-NUM-TRUNC-BINARY=22, RT-NUM-ZONED-OVERPUNCH=20 |
| 678 | `p5` | `move` | fired: RT-NUM-TRUNC-BINARY=22, RT-NUM-ZONED-OVERPUNCH=20 |
| 699 | `p6` | `move` | fired: RT-NUM-TRUNC-BINARY=22, RT-NUM-ZONED-OVERPUNCH=20 |
| 714 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 716 | `p7` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=20 |
| 717 | `p7` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=20 |
| 733 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 734 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 744 | `p7` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=20 |
| 756 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 757 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 764 | `p7` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=20 |
| 776 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 777 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
