# cobolrt Rule Evidence & Exit-Route Report — COBIL00C

**Format:** `cobolrt-exit-route/1`  
**Evidence summary:** uses 5 rules; 1 DIFFERS, 4 MATCHED; differs: RT-NUM-BINARY-BYTE-ORDER

## Exercised Rules (#4713)

| Rule ID | Hits | Status | Calibration | Title |
|---|---:|---|---|---|
| `RT-CBL-COMPARE-FIGURATIVE` | 108 | MATCHED | uncalibrated | An item against a figurative constant: the constant's character repeated to the item's length (ZERO against a numeric item: by value) |
| `RT-NUM-BINARY-BYTE-ORDER` | 2840 | DIFFERS | uncalibrated | A COMP / COMP-4 / BINARY item is big-endian two's complement; a COMP-5 item is in the oracle's native (little-endian) order by default, z/OS's big-endian order under the per-run switch (#7646) |
| `RT-NUM-PACKED-SIGN` | 282 | MATCHED | uncalibrated | A packed item: two digits a byte, the last nibble the sign (D and B negative), written C / D signed and F unsigned |
| `RT-NUM-TRUNC-BINARY` | 2 | MATCHED | uncalibrated | A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold |
| `RT-NUM-ZONED-OVERPUNCH` | 156 | MATCHED | uncalibrated | A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / - |

## Safe Plain-Java Simplifications (#4716 — 0 quirk hits)

- **`RT-NUM-NONDIGIT-GET-SIGN`**: Lift zoned numeric fields to plain Java long/BigDecimal without Zoned byte-level sign repair. *(Guard: Validate incoming record fields contain only ASCII/EBCDIC digits at boundary ingest.)*
- **`RT-NUM-NONDIGIT-ARITHMETIC`**: Use plain BigDecimal/long arithmetic instead of Zoned.operand non-digit emulation. *(Guard: Keep a boundary digit-validation test on arithmetic inputs.)*
- **`RT-NUM-NONDIGIT-COMPARE`**: Use plain BigDecimal.compareTo / Long.compare instead of Zoned.compareValue. *(Guard: Keep a boundary digit-validation test on compared fields.)*
- **`RT-CBL-MOVE-NONDIGIT`**: Replace Cobol.move on zoned items with typed Java field/DTO assignment. *(Guard: Verify no spaces/letters are moved into numeric receivers.)*
- **`RT-CBL-ZERO-DIVISOR-NAN`**: Replace Cobol.divide NaN propagation with standard Java BigDecimal.divide + explicit zero check. *(Guard: Add a unit test confirming divisors are non-zero (or handled by ON SIZE ERROR).)*
- **`RT-CBL-OSVS-INTERMEDIATE-ALIGN`**: Drop Cobol.align intermediate truncation and use standard BigDecimal expression evaluation. *(Guard: Verify intermediate scales do not rely on OS/VS alignment truncation.)*

## Quirks That Fired (Keep cobolrt semantics)

- **`RT-NUM-TRUNC-BINARY`** (2 hits): A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold
- **`RT-NUM-ZONED-OVERPUNCH`** (156 hits): A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / -
- **`RT-CBL-COMPARE-FIGURATIVE`** (108 hits): An item against a figurative constant: the constant's character repeated to the item's length (ZERO against a numeric item: by value)

## Per-Program Call-Site Analysis: `COBIL00C`

- **Source:** `carddemo-billpay/port/service/Cobil00cService.java`
- **Scanned `cobolrt` call sites:** 192 (90 safe to simplify, 102 keep `cobolrt`)

### Suggested Simplifications

| Line | Method | Category | Replacement | Evidence | Test to keep |
|---:|---|---|---|---|---|
| 451 | `in_Cobil00cCarddemoCommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 452 | `in_Cobil00cCarddemoCommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 453 | `in_Cobil00cCarddemoCommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 454 | `in_Cobil00cCarddemoCommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 455 | `in_Cobil00cCarddemoCommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 456 | `in_Cobil00cCarddemoCommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 459 | `in_Cobil00cCarddemoCommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 460 | `in_Cobil00cCarddemoCommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 461 | `in_Cobil00cCarddemoCommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 463 | `in_Cobil00cCarddemoCommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 465 | `in_Cobil00cCarddemoCommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 466 | `in_Cobil00cCarddemoCommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 467 | `in_Cobil00cCarddemoCommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 468 | `in_Cobil00cCarddemoCommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 470 | `in_Cobil00cCarddemoCommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 471 | `in_Cobil00cCarddemoCommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 472 | `in_Cobil00cCarddemoCommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 580 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 581 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 587 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 588 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 589 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 590 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 591 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 592 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 593 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 594 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 595 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 596 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 597 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 598 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 599 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 600 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 601 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 602 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 603 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 604 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 605 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 606 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 607 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 608 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 609 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 610 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 611 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 612 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 613 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 614 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 615 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 616 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 617 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 618 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 619 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 620 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 621 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 622 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 786 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 803 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 820 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 823 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 856 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 887 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 896 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 905 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 948 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 952 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 954 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 958 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 962 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 964 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 966 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 970 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 971 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 981 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1020 | `p3` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1045 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1131 | `p6` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1147 | `p6` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1155 | `p6` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1179 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1190 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1214 | `p8` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1225 | `p8` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1253 | `p9` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1264 | `p9` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1288 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1299 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1332 | `p11` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1369 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1378 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1389 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3388 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |

### Call Sites Keeping `cobolrt` Semantics

| Line | Method | Category | Evidence |
|---:|---|---|---|
| 457 | `in_Cobil00cCarddemoCommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=156 |
| 458 | `in_Cobil00cCarddemoCommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=156 |
| 462 | `in_Cobil00cCarddemoCommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=156 |
| 464 | `in_Cobil00cCarddemoCommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=156 |
| 469 | `in_Cobil00cCarddemoCommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=156 |
| 582 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 584 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 585 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 653 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 791 | `p0` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=156 |
| 795 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=156 |
| 799 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 801 | `p0` | `figurative_compare` | fired: RT-CBL-COMPARE-FIGURATIVE=108 |
| 813 | `p0` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=108 |
| 816 | `p0` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=108 |
| 818 | `p0` | `figurative_compare` | fired: RT-CBL-COMPARE-FIGURATIVE=108 |
| 827 | `p0` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=108 |
| 834 | `p0` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=156 |
| 852 | `p1` | `figurative_compare` | fired: RT-CBL-COMPARE-FIGURATIVE=108 |
| 858 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 867 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=156 |
| 868 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=156 |
| 870 | `p1` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=108 |
| 875 | `p1` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=108 |
| 880 | `p1` | `figurative_compare` | fired: RT-CBL-COMPARE-FIGURATIVE=108 |
| 889 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 894 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=156 |
| 901 | `p1` | `figurative_compare` | fired: RT-CBL-COMPARE-FIGURATIVE=108 |
| 907 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 927 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=156 |
| 930 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 946 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=156 |
| 950 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=156 |
| 956 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=156 |
| 960 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=156 |
| 976 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 983 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 994 | `p2` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 996 | `p2` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=156 |
| 997 | `p2` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=156 |
| 1007 | `p2` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=156 |
| 1009 | `p2` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=156 |
| 1018 | `p3` | `figurative_compare` | fired: RT-CBL-COMPARE-FIGURATIVE=108 |
| 1023 | `p3` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=156 |
| 1025 | `p3` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=156 |
| 1031 | `p3` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1032 | `p3` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1072 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1073 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1121 | `p5` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1122 | `p5` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1123 | `p5` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1124 | `p5` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1133 | `p6` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=156 |
| 1135 | `p6` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=156 |
| 1137 | `p6` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=156 |
| 1139 | `p6` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=156 |
| 1141 | `p6` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=156 |
| 1143 | `p6` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=156 |
| 1145 | `p6` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=156 |
| 1149 | `p6` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=156 |
| 1151 | `p6` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=156 |
| 1153 | `p6` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=156 |
| 1168 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1169 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1170 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1171 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1181 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1192 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1203 | `p8` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1204 | `p8` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1205 | `p8` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1206 | `p8` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1216 | `p8` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1227 | `p8` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1242 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1243 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1244 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1245 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1255 | `p9` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1266 | `p9` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1277 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1278 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1279 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1280 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1290 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1301 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1316 | `p11` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1317 | `p11` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1318 | `p11` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1319 | `p11` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1334 | `p11` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1345 | `p12` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1346 | `p12` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1358 | `p13` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1359 | `p13` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1360 | `p13` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1361 | `p13` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1380 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1391 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1410 | `p15` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1420 | `isCdemoPgmReenter` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=108 |
