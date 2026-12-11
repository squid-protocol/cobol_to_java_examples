# cobolrt Rule Evidence & Exit-Route Report — HCPRESTW

**Format:** `cobolrt-exit-route/1`  
**Evidence summary:** uses 4 rules; 1 DIFFERS, 3 MATCHED; differs: RT-NUM-BINARY-BYTE-ORDER

## Exercised Rules (#4713)

| Rule ID | Hits | Status | Calibration | Title |
|---|---:|---|---|---|
| `RT-NUM-BINARY-BYTE-ORDER` | 1348 | DIFFERS | uncalibrated | A COMP / COMP-4 / BINARY item is big-endian two's complement; a COMP-5 item is in the oracle's native (little-endian) order by default, z/OS's big-endian order under the per-run switch (#7646) |
| `RT-NUM-PACKED-SIGN` | 180 | MATCHED | uncalibrated | A packed item: two digits a byte, the last nibble the sign (D and B negative), written C / D signed and F unsigned |
| `RT-NUM-TRUNC-BINARY` | 32 | MATCHED | uncalibrated | A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold |
| `RT-NUM-ZONED-OVERPUNCH` | 28 | MATCHED | uncalibrated | A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / - |

## Safe Plain-Java Simplifications (#4716 — 0 quirk hits)

- **`RT-NUM-NONDIGIT-GET-SIGN`**: Lift zoned numeric fields to plain Java long/BigDecimal without Zoned byte-level sign repair. *(Guard: Validate incoming record fields contain only ASCII/EBCDIC digits at boundary ingest.)*
- **`RT-NUM-NONDIGIT-ARITHMETIC`**: Use plain BigDecimal/long arithmetic instead of Zoned.operand non-digit emulation. *(Guard: Keep a boundary digit-validation test on arithmetic inputs.)*
- **`RT-NUM-NONDIGIT-COMPARE`**: Use plain BigDecimal.compareTo / Long.compare instead of Zoned.compareValue. *(Guard: Keep a boundary digit-validation test on compared fields.)*
- **`RT-CBL-MOVE-NONDIGIT`**: Replace Cobol.move on zoned items with typed Java field/DTO assignment. *(Guard: Verify no spaces/letters are moved into numeric receivers.)*
- **`RT-CBL-ZERO-DIVISOR-NAN`**: Replace Cobol.divide NaN propagation with standard Java BigDecimal.divide + explicit zero check. *(Guard: Add a unit test confirming divisors are non-zero (or handled by ON SIZE ERROR).)*
- **`RT-CBL-OSVS-INTERMEDIATE-ALIGN`**: Drop Cobol.align intermediate truncation and use standard BigDecimal expression evaluation. *(Guard: Verify intermediate scales do not rely on OS/VS alignment truncation.)*
- **`RT-CBL-COMPARE-FIGURATIVE`**: Replace Cobol.compare / Cobol.compareFigurative with plain Java String.equals / String.compareTo. *(Guard: Add a unit test asserting compared alphanumeric fields contain no LOW-VALUES (0x00) or HIGH-VALUES (0xFF).)*

## Quirks That Fired (Keep cobolrt semantics)

- **`RT-NUM-TRUNC-BINARY`** (32 hits): A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold
- **`RT-NUM-ZONED-OVERPUNCH`** (28 hits): A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / -

## Per-Program Call-Site Analysis: `HCPRESTW`

- **Source:** `health-hcprestw/port/service/HcprestwService.java`
- **Scanned `cobolrt` call sites:** 105 (43 safe to simplify, 62 keep `cobolrt`)

### Suggested Simplifications

| Line | Method | Category | Replacement | Evidence | Test to keep |
|---:|---|---|---|---|---|
| 284 | `in_Hcp1bi01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1588 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 287 | `in_Hcp1bi01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1588 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 307 | `in_Hcp1ba01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1588 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 310 | `in_Hcp1ba01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1588 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 383 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1588 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 384 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1588 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 486 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1588 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 525 | `p3` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE, RT-NUM-NONDIGIT-COMPARE (1588 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 528 | `p3` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE, RT-NUM-NONDIGIT-COMPARE (1588 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 531 | `p3` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE, RT-NUM-NONDIGIT-COMPARE (1588 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 552 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1588 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 575 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1588 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 577 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1588 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 579 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1588 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 581 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1588 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 583 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1588 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 585 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1588 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 587 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1588 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 589 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1588 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 610 | `p5` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1588 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 614 | `p5` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1588 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 616 | `p5` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1588 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 618 | `p5` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1588 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 620 | `p5` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1588 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 622 | `p5` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1588 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 624 | `p5` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1588 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 626 | `p5` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1588 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 628 | `p5` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1588 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 682 | `p6` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1588 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 686 | `p6` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1588 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 688 | `p6` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1588 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 690 | `p6` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1588 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 692 | `p6` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1588 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 694 | `p6` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1588 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 696 | `p6` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1588 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 698 | `p6` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1588 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 774 | `p9` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1588 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 792 | `p9` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1588 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 797 | `p9` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1588 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 814 | `p9` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1588 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 832 | `p9` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1588 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 833 | `p9` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1588 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 834 | `p9` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1588 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |

### Call Sites Keeping `cobolrt` Semantics

| Line | Method | Category | Evidence |
|---:|---|---|---|
| 285 | `in_Hcp1bi01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=32, RT-NUM-ZONED-OVERPUNCH=28 |
| 286 | `in_Hcp1bi01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=32, RT-NUM-ZONED-OVERPUNCH=28 |
| 308 | `in_Hcp1ba01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=32, RT-NUM-ZONED-OVERPUNCH=28 |
| 309 | `in_Hcp1ba01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=32, RT-NUM-ZONED-OVERPUNCH=28 |
| 385 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=32 |
| 387 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=32 |
| 388 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=32 |
| 412 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=32 |
| 489 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=32 |
| 490 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=32 |
| 491 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=32 |
| 492 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=32 |
| 508 | `p2` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=32 |
| 509 | `p2` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=32 |
| 510 | `p2` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=32 |
| 511 | `p2` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=32 |
| 554 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=32, RT-NUM-ZONED-OVERPUNCH=28 |
| 566 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=32 |
| 567 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=32 |
| 573 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=28 |
| 591 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=28 |
| 612 | `p5` | `move` | fired: RT-NUM-TRUNC-BINARY=32, RT-NUM-ZONED-OVERPUNCH=28 |
| 640 | `p5` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=32 |
| 641 | `p5` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=32 |
| 647 | `p5` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=28 |
| 653 | `p5` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=32 |
| 654 | `p5` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=32 |
| 655 | `p5` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=32 |
| 656 | `p5` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=32 |
| 665 | `p5` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=28 |
| 684 | `p6` | `move` | fired: RT-NUM-TRUNC-BINARY=32, RT-NUM-ZONED-OVERPUNCH=28 |
| 706 | `p6` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=32 |
| 707 | `p6` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=32 |
| 713 | `p6` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=28 |
| 719 | `p6` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=32 |
| 720 | `p6` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=32 |
| 721 | `p6` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=32 |
| 722 | `p6` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=32 |
| 731 | `p6` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=28 |
| 742 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=32 |
| 743 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=32 |
| 744 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=32 |
| 745 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=32 |
| 759 | `p8` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=32 |
| 760 | `p8` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=32 |
| 761 | `p8` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=32 |
| 762 | `p8` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=32 |
| 778 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=32 |
| 779 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=32 |
| 780 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=32 |
| 781 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=32 |
| 801 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=32 |
| 802 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=32 |
| 803 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=32 |
| 804 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=32 |
| 818 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=32 |
| 819 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=32 |
| 820 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=32 |
| 821 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=32 |
| 856 | `p11` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=32 |
| 857 | `p11` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=32 |
| 858 | `p11` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=32 |
