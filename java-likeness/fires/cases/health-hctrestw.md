# cobolrt Rule Evidence & Exit-Route Report — HCTRESTW

**Format:** `cobolrt-exit-route/1`  
**Evidence summary:** uses 4 rules; 1 DIFFERS, 3 MATCHED; differs: RT-NUM-BINARY-BYTE-ORDER

## Exercised Rules (#4713)

| Rule ID | Hits | Status | Calibration | Title |
|---|---:|---|---|---|
| `RT-NUM-BINARY-BYTE-ORDER` | 1026 | DIFFERS | uncalibrated | A COMP / COMP-4 / BINARY item is big-endian two's complement; a COMP-5 item is in the oracle's native (little-endian) order by default, z/OS's big-endian order under the per-run switch (#7646) |
| `RT-NUM-PACKED-SIGN` | 138 | MATCHED | uncalibrated | A packed item: two digits a byte, the last nibble the sign (D and B negative), written C / D signed and F unsigned |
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

## Per-Program Call-Site Analysis: `HCTRESTW`

- **Source:** `health-hctrestw/port/service/HctrestwService.java`
- **Scanned `cobolrt` call sites:** 88 (26 safe to simplify, 62 keep `cobolrt`)

### Suggested Simplifications

| Line | Method | Category | Replacement | Evidence | Test to keep |
|---:|---|---|---|---|---|
| 272 | `in_Hct1bi01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1206 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 275 | `in_Hct1bi01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1206 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 295 | `in_Hct1ba01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1206 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 298 | `in_Hct1ba01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1206 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 371 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1206 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 372 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1206 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 474 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1206 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 513 | `p3` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE, RT-NUM-NONDIGIT-COMPARE (1206 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 516 | `p3` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE, RT-NUM-NONDIGIT-COMPARE (1206 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 519 | `p3` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE, RT-NUM-NONDIGIT-COMPARE (1206 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 540 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1206 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 563 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1206 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 565 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1206 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 586 | `p5` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1206 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 590 | `p5` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1206 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 592 | `p5` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1206 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 646 | `p6` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1206 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 650 | `p6` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1206 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 652 | `p6` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1206 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 728 | `p9` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1206 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 746 | `p9` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1206 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 751 | `p9` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1206 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 768 | `p9` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1206 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 786 | `p9` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1206 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 787 | `p9` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1206 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 788 | `p9` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1206 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |

### Call Sites Keeping `cobolrt` Semantics

| Line | Method | Category | Evidence |
|---:|---|---|---|
| 273 | `in_Hct1bi01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=22, RT-NUM-ZONED-OVERPUNCH=20 |
| 274 | `in_Hct1bi01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=22, RT-NUM-ZONED-OVERPUNCH=20 |
| 296 | `in_Hct1ba01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=22, RT-NUM-ZONED-OVERPUNCH=20 |
| 297 | `in_Hct1ba01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=22, RT-NUM-ZONED-OVERPUNCH=20 |
| 373 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 375 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 376 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 400 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 477 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 478 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 479 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 480 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 496 | `p2` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 497 | `p2` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 498 | `p2` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 499 | `p2` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 542 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=22, RT-NUM-ZONED-OVERPUNCH=20 |
| 554 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 555 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 561 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=20 |
| 567 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=20 |
| 588 | `p5` | `move` | fired: RT-NUM-TRUNC-BINARY=22, RT-NUM-ZONED-OVERPUNCH=20 |
| 604 | `p5` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 605 | `p5` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 611 | `p5` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=20 |
| 617 | `p5` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 618 | `p5` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 619 | `p5` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 620 | `p5` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 629 | `p5` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=20 |
| 648 | `p6` | `move` | fired: RT-NUM-TRUNC-BINARY=22, RT-NUM-ZONED-OVERPUNCH=20 |
| 660 | `p6` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 661 | `p6` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 667 | `p6` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=20 |
| 673 | `p6` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 674 | `p6` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 675 | `p6` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 676 | `p6` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 685 | `p6` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=20 |
| 696 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 697 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 698 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 699 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 713 | `p8` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 714 | `p8` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 715 | `p8` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 716 | `p8` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 732 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 733 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 734 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 735 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 755 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 756 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 757 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 758 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 772 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 773 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 774 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 775 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 810 | `p11` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 811 | `p11` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 812 | `p11` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
