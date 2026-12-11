# cobolrt Rule Evidence & Exit-Route Report — BNK1DAC

**Format:** `cobolrt-exit-route/1`  
**Evidence summary:** uses 6 rules; 2 DIFFERS, 4 MATCHED; differs: RT-CBL-MOVE-SAME-ZONED-SHAPE, RT-NUM-BINARY-BYTE-ORDER

## Exercised Rules (#4713)

| Rule ID | Hits | Status | Calibration | Title |
|---|---:|---|---|---|
| `RT-CBL-COMPARE-FIGURATIVE` | 136 | MATCHED | uncalibrated | An item against a figurative constant: the constant's character repeated to the item's length (ZERO against a numeric item: by value) |
| `RT-CBL-MOVE-SAME-ZONED-SHAPE` | 1096 | DIFFERS | uncalibrated | A MOVE between zoned items of one shape (digits, scale, sign, sign position, size) copies the bytes: a non-digit travels as it is, no sign rewrite |
| `RT-NUM-BINARY-BYTE-ORDER` | 3708 | DIFFERS | uncalibrated | A COMP / COMP-4 / BINARY item is big-endian two's complement; a COMP-5 item is in the oracle's native (little-endian) order by default, z/OS's big-endian order under the per-run switch (#7646) |
| `RT-NUM-PACKED-SIGN` | 956 | MATCHED | uncalibrated | A packed item: two digits a byte, the last nibble the sign (D and B negative), written C / D signed and F unsigned |
| `RT-NUM-TRUNC-BINARY` | 6 | MATCHED | uncalibrated | A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold |
| `RT-NUM-ZONED-OVERPUNCH` | 734 | MATCHED | uncalibrated | A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / - |

## Safe Plain-Java Simplifications (#4716 — 0 quirk hits)

- **`RT-NUM-NONDIGIT-GET-SIGN`**: Lift zoned numeric fields to plain Java long/BigDecimal without Zoned byte-level sign repair. *(Guard: Validate incoming record fields contain only ASCII/EBCDIC digits at boundary ingest.)*
- **`RT-NUM-NONDIGIT-ARITHMETIC`**: Use plain BigDecimal/long arithmetic instead of Zoned.operand non-digit emulation. *(Guard: Keep a boundary digit-validation test on arithmetic inputs.)*
- **`RT-NUM-NONDIGIT-COMPARE`**: Use plain BigDecimal.compareTo / Long.compare instead of Zoned.compareValue. *(Guard: Keep a boundary digit-validation test on compared fields.)*
- **`RT-CBL-MOVE-NONDIGIT`**: Replace Cobol.move on zoned items with typed Java field/DTO assignment. *(Guard: Verify no spaces/letters are moved into numeric receivers.)*
- **`RT-CBL-ZERO-DIVISOR-NAN`**: Replace Cobol.divide NaN propagation with standard Java BigDecimal.divide + explicit zero check. *(Guard: Add a unit test confirming divisors are non-zero (or handled by ON SIZE ERROR).)*
- **`RT-CBL-OSVS-INTERMEDIATE-ALIGN`**: Drop Cobol.align intermediate truncation and use standard BigDecimal expression evaluation. *(Guard: Verify intermediate scales do not rely on OS/VS alignment truncation.)*

## Quirks That Fired (Keep cobolrt semantics)

- **`RT-NUM-TRUNC-BINARY`** (6 hits): A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold
- **`RT-NUM-ZONED-OVERPUNCH`** (734 hits): A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / -
- **`RT-CBL-COMPARE-FIGURATIVE`** (136 hits): An item against a figurative constant: the constant's character repeated to the item's length (ZERO against a numeric item: by value)

## Per-Program Call-Site Analysis: `BNK1DAC`

- **Source:** `cbsa-bnk1dac-generated/port/service/Bnk1dacService.java`
- **Scanned `cobolrt` call sites:** 301 (113 safe to simplify, 188 keep `cobolrt`)

### Suggested Simplifications

| Line | Method | Category | Replacement | Evidence | Test to keep |
|---:|---|---|---|---|---|
| 461 | `in_Bnk1dacWsCommArea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 462 | `in_Bnk1dacWsCommArea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 463 | `in_Bnk1dacWsCommArea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 465 | `in_Bnk1dacWsCommArea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 473 | `in_Bnk1dacWsCommArea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 474 | `in_Bnk1dacWsCommArea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 475 | `in_Bnk1dacWsCommArea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 476 | `in_Bnk1dacWsCommArea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 510 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 511 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 512 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 513 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 514 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 515 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 519 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 547 | `in_InqaccDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 551 | `in_InqaccDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 559 | `in_InqaccDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 590 | `in_DelaccDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 591 | `in_DelaccDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 592 | `in_DelaccDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 594 | `in_DelaccDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 602 | `in_DelaccDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 603 | `in_DelaccDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 604 | `in_DelaccDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 605 | `in_DelaccDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 606 | `in_DelaccDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 722 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 723 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 729 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 730 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 731 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 732 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 733 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 734 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 735 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 736 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 737 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 738 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 739 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 740 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 741 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 742 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 743 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 744 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 745 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 746 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 747 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 748 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 749 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 750 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 751 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 752 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 753 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 754 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 755 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 756 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 757 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 758 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 759 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 760 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 761 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 762 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 763 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 764 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 997 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1010 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1018 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1034 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1086 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1090 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1096 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1125 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1314 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1318 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1324 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1353 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1381 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1399 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1527 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1531 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1537 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1566 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1577 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1621 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1623 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1634 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1668 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1670 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1744 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1761 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1774 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1787 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1800 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1839 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1841 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1941 | `p22` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1945 | `p22` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1951 | `p22` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1980 | `p22` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1996 | `p22` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2074 | `p22` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2078 | `p22` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2084 | `p22` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2113 | `p22` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2202 | `p22` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2206 | `p22` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2212 | `p22` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2241 | `p22` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2299 | `p25` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2303 | `p25` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2309 | `p25` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2338 | `p25` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6636 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |

### Call Sites Keeping `cobolrt` Semantics

| Line | Method | Category | Evidence |
|---:|---|---|---|
| 464 | `in_Bnk1dacWsCommArea` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 466 | `in_Bnk1dacWsCommArea` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 467 | `in_Bnk1dacWsCommArea` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 468 | `in_Bnk1dacWsCommArea` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 469 | `in_Bnk1dacWsCommArea` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 470 | `in_Bnk1dacWsCommArea` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 471 | `in_Bnk1dacWsCommArea` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 472 | `in_Bnk1dacWsCommArea` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 508 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=6 |
| 509 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 516 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 517 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 518 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 548 | `in_InqaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 549 | `in_InqaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 550 | `in_InqaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 552 | `in_InqaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 553 | `in_InqaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 554 | `in_InqaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 555 | `in_InqaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 556 | `in_InqaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 557 | `in_InqaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 558 | `in_InqaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 593 | `in_DelaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 595 | `in_DelaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 596 | `in_DelaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 597 | `in_DelaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 598 | `in_DelaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 599 | `in_DelaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 600 | `in_DelaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 601 | `in_DelaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 724 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 726 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 727 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 807 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 935 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=6 |
| 957 | `p1` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=136 |
| 959 | `p1` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=136 |
| 963 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 964 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 965 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 966 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 967 | `p1` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=136 |
| 970 | `p1` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=136 |
| 977 | `p1` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=136 |
| 980 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 981 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 990 | `p1` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=136 |
| 999 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1008 | `p1` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=136 |
| 1012 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=734 |
| 1014 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=734 |
| 1016 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 1020 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 1022 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 1024 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 1026 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 1028 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 1030 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 1032 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 1058 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1059 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1060 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1061 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1078 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 1080 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 1084 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 1094 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1114 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1115 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1127 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 1129 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 1153 | `p4` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=136 |
| 1185 | `p4` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=136 |
| 1286 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1287 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1288 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1289 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1306 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 1308 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 1312 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 1322 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1342 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1343 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1355 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 1357 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 1379 | `p10` | `figurative_compare` | fired: RT-CBL-COMPARE-FIGURATIVE=136 |
| 1390 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1391 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1421 | `p13` | `figurative_compare` | fired: RT-CBL-COMPARE-FIGURATIVE=136 |
| 1429 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1486 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 1487 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 1499 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1500 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1501 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1502 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1519 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 1521 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 1525 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 1535 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1555 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1556 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1568 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 1570 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 1575 | `p16` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=136 |
| 1628 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=734 |
| 1630 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=734 |
| 1632 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=734 |
| 1636 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 1638 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=734 |
| 1640 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=734 |
| 1642 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=734 |
| 1644 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=734 |
| 1646 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=734 |
| 1648 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=734 |
| 1650 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=734 |
| 1652 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=734 |
| 1654 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=734 |
| 1656 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=734 |
| 1658 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=734 |
| 1660 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=734 |
| 1662 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=734 |
| 1664 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 1666 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 1715 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1733 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1734 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1735 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1736 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1746 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 1748 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 1753 | `p19` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=136 |
| 1766 | `p19` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=136 |
| 1779 | `p19` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=136 |
| 1792 | `p19` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=136 |
| 1913 | `p22` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1914 | `p22` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1915 | `p22` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1916 | `p22` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1933 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 1935 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 1939 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 1949 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1969 | `p22` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1970 | `p22` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1982 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 1984 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 1994 | `p22` | `figurative_compare` | fired: RT-CBL-COMPARE-FIGURATIVE=136 |
| 2046 | `p22` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 2047 | `p22` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 2048 | `p22` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 2049 | `p22` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 2066 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 2068 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 2072 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 2082 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=6 |
| 2102 | `p22` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 2103 | `p22` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 2115 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 2117 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 2174 | `p22` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 2175 | `p22` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 2176 | `p22` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 2177 | `p22` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 2194 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 2196 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 2200 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 2210 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=6 |
| 2230 | `p22` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 2231 | `p22` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 2243 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 2245 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 2271 | `p25` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 2272 | `p25` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 2273 | `p25` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 2274 | `p25` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 2291 | `p25` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 2293 | `p25` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 2297 | `p25` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 2307 | `p25` | `move` | fired: RT-NUM-TRUNC-BINARY=6 |
| 2327 | `p25` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 2328 | `p25` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 2340 | `p25` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 2342 | `p25` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
| 2385 | `p31` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 2387 | `p31` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=734 |
| 2388 | `p31` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=734 |
