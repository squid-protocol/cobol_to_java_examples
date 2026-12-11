# cobolrt Rule Evidence & Exit-Route Report — BNK1UAC

**Format:** `cobolrt-exit-route/1`  
**Evidence summary:** uses 9 rules; 5 DIFFERS, 4 MATCHED; differs: RT-CBL-DIVIDE-INTERMEDIATE, RT-CBL-MOVE-SAME-ZONED-SHAPE, RT-NUM-BINARY-BYTE-ORDER, RT-NUM-NONDIGIT-ARITHMETIC, RT-NUM-NONDIGIT-GET-SIGN

## Exercised Rules (#4713)

| Rule ID | Hits | Status | Calibration | Title |
|---|---:|---|---|---|
| `RT-CBL-COMPARE-FIGURATIVE` | 114 | MATCHED | uncalibrated | An item against a figurative constant: the constant's character repeated to the item's length (ZERO against a numeric item: by value) |
| `RT-CBL-DIVIDE-INTERMEDIATE` | 24 | DIFFERS | uncalibrated | An intermediate quotient as cob_decimal_div forms it: scale a.scale - b.scale, the dividend shifted 38 digits more, truncated (38 + max(scale, 0) decimal places) |
| `RT-CBL-MOVE-SAME-ZONED-SHAPE` | 1048 | DIFFERS | uncalibrated | A MOVE between zoned items of one shape (digits, scale, sign, sign position, size) copies the bytes: a non-digit travels as it is, no sign rewrite |
| `RT-NUM-BINARY-BYTE-ORDER` | 7388 | DIFFERS | uncalibrated | A COMP / COMP-4 / BINARY item is big-endian two's complement; a COMP-5 item is in the oracle's native (little-endian) order by default, z/OS's big-endian order under the per-run switch (#7646) |
| `RT-NUM-NONDIGIT-ARITHMETIC` | 370 | DIFFERS | uncalibrated | A zoned operand holding a non-digit (cob_decimal_set_display, cob_get_int): HIGH- / LOW-VALUES first byte as +/-10^size, leading zero-nibble bytes skipped, the rest accumulated as byte - '0' in a wrapping unsigned 64-bit (or 32-bit) integer |
| `RT-NUM-NONDIGIT-GET-SIGN` | 370 | DIFFERS | uncalibrated | libcob's GET_SIGN / PUT_SIGN on a signed zoned item: the sign byte read as a digit and a sign, and written back as an overpunch after a MOVE from it or an arithmetic read |
| `RT-NUM-PACKED-SIGN` | 788 | MATCHED | uncalibrated | A packed item: two digits a byte, the last nibble the sign (D and B negative), written C / D signed and F unsigned |
| `RT-NUM-TRUNC-BINARY` | 2 | MATCHED | uncalibrated | A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold |
| `RT-NUM-ZONED-OVERPUNCH` | 693 | MATCHED | uncalibrated | A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / - |

## Safe Plain-Java Simplifications (#4716 — 0 quirk hits)

- **`RT-NUM-NONDIGIT-COMPARE`**: Use plain BigDecimal.compareTo / Long.compare instead of Zoned.compareValue. *(Guard: Keep a boundary digit-validation test on compared fields.)*
- **`RT-CBL-MOVE-NONDIGIT`**: Replace Cobol.move on zoned items with typed Java field/DTO assignment. *(Guard: Verify no spaces/letters are moved into numeric receivers.)*
- **`RT-CBL-ZERO-DIVISOR-NAN`**: Replace Cobol.divide NaN propagation with standard Java BigDecimal.divide + explicit zero check. *(Guard: Add a unit test confirming divisors are non-zero (or handled by ON SIZE ERROR).)*
- **`RT-CBL-OSVS-INTERMEDIATE-ALIGN`**: Drop Cobol.align intermediate truncation and use standard BigDecimal expression evaluation. *(Guard: Verify intermediate scales do not rely on OS/VS alignment truncation.)*

## Quirks That Fired (Keep cobolrt semantics)

- **`RT-NUM-TRUNC-BINARY`** (2 hits): A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold
- **`RT-NUM-NONDIGIT-GET-SIGN`** (370 hits): libcob's GET_SIGN / PUT_SIGN on a signed zoned item: the sign byte read as a digit and a sign, and written back as an overpunch after a MOVE from it or an arithmetic read
- **`RT-NUM-NONDIGIT-ARITHMETIC`** (370 hits): A zoned operand holding a non-digit (cob_decimal_set_display, cob_get_int): HIGH- / LOW-VALUES first byte as +/-10^size, leading zero-nibble bytes skipped, the rest accumulated as byte - '0' in a wrapping unsigned 64-bit (or 32-bit) integer
- **`RT-NUM-ZONED-OVERPUNCH`** (693 hits): A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / -
- **`RT-CBL-COMPARE-FIGURATIVE`** (114 hits): An item against a figurative constant: the constant's character repeated to the item's length (ZERO against a numeric item: by value)

## Per-Program Call-Site Analysis: `BNK1UAC`

- **Source:** `cbsa-bnk1uac-generated/port/service/Bnk1uacService.java`
- **Scanned `cobolrt` call sites:** 383 (126 safe to simplify, 257 keep `cobolrt`)

### Suggested Simplifications

| Line | Method | Category | Replacement | Evidence | Test to keep |
|---:|---|---|---|---|---|
| 500 | `in_Bnk1cacWsCommArea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 524 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 525 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 526 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 527 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 528 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 529 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 533 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 561 | `in_InqaccDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 565 | `in_InqaccDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 573 | `in_InqaccDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 604 | `in_UpdaccDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 605 | `in_UpdaccDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 606 | `in_UpdaccDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 608 | `in_UpdaccDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 616 | `in_UpdaccDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 645 | `in_Bnk1uacDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 646 | `in_Bnk1uacDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 647 | `in_Bnk1uacDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 649 | `in_Bnk1uacDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 657 | `in_Bnk1uacDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 778 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 779 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 785 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 786 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 787 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 788 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 789 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 790 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 791 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 792 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 793 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 794 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 795 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 796 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 797 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 798 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 799 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 800 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 801 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 802 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 803 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 804 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 805 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 806 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 807 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 808 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 809 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 810 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 811 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 812 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 813 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 814 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 815 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 816 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 817 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 818 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 819 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 820 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1149 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1160 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1162 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1164 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1168 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1215 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1219 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1225 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1254 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1423 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1427 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1433 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1462 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1490 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1648 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1659 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1668 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1683 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1690 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1703 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1710 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1789 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1793 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1799 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1828 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1843 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1850 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1854 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1856 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1858 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1894 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1896 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1940 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1942 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1944 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1988 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1990 | `p19` | `divide` | Plain Java BigDecimal.divide(...) with an explicit zero-divisor check. | 0 quirk hits across RT-CBL-ZERO-DIVISOR-NAN, RT-CBL-OSVS-INTERMEDIATE-ALIGN (10797 total telemetry hits) | assertNotEquals(0, divisor.signum(), "divisor must be non-zero"); |
| 2011 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2013 | `p19` | `divide` | Plain Java BigDecimal.divide(...) with an explicit zero-divisor check. | 0 quirk hits across RT-CBL-ZERO-DIVISOR-NAN, RT-CBL-OSVS-INTERMEDIATE-ALIGN (10797 total telemetry hits) | assertNotEquals(0, divisor.signum(), "divisor must be non-zero"); |
| 2034 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2074 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2078 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2084 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2113 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2128 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2133 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2137 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2139 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2141 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2177 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2179 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2276 | `p22` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2280 | `p22` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2286 | `p22` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2315 | `p22` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2404 | `p22` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2408 | `p22` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2414 | `p22` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2443 | `p22` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2532 | `p22` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2536 | `p22` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2542 | `p22` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2571 | `p22` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2629 | `p25` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2633 | `p25` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2639 | `p25` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2668 | `p25` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10797 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |

### Call Sites Keeping `cobolrt` Semantics

| Line | Method | Category | Evidence |
|---:|---|---|---|
| 499 | `in_Bnk1cacWsCommArea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 501 | `in_Bnk1cacWsCommArea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 502 | `in_Bnk1cacWsCommArea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 522 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 523 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 530 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 531 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 532 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 562 | `in_InqaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 563 | `in_InqaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 564 | `in_InqaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 566 | `in_InqaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 567 | `in_InqaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 568 | `in_InqaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 569 | `in_InqaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 570 | `in_InqaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 571 | `in_InqaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 572 | `in_InqaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 607 | `in_UpdaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 609 | `in_UpdaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 610 | `in_UpdaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 611 | `in_UpdaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 612 | `in_UpdaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 613 | `in_UpdaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 614 | `in_UpdaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 615 | `in_UpdaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 648 | `in_Bnk1uacDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 650 | `in_Bnk1uacDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 651 | `in_Bnk1uacDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 652 | `in_Bnk1uacDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 653 | `in_Bnk1uacDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 654 | `in_Bnk1uacDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 655 | `in_Bnk1uacDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 656 | `in_Bnk1uacDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 780 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 782 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 783 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 863 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1090 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1109 | `p1` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=114 |
| 1111 | `p1` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=114 |
| 1115 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1116 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1117 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1118 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1119 | `p1` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=114 |
| 1126 | `p1` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=114 |
| 1129 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1130 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1139 | `p1` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=114 |
| 1142 | `p1` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=114 |
| 1151 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1166 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 1170 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 1172 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 1174 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 1176 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 1178 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 1180 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 1182 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 1187 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1188 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1189 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1190 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1207 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 1209 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 1213 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 1223 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1243 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1244 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1256 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 1258 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 1284 | `p4` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=114 |
| 1294 | `p4` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=114 |
| 1395 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1396 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1397 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1398 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1415 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 1417 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 1421 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 1431 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1451 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1452 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1464 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 1466 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 1512 | `p13` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=114 |
| 1518 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1531 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1550 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1565 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1584 | `p13` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1596 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1605 | `p13` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1615 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1628 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1633 | `p13` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=114 |
| 1641 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1652 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1675 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 1677 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 1679 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 1695 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 1697 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 1699 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 1747 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 1761 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1762 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1763 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1764 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1781 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 1783 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 1787 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 1797 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1817 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1818 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1830 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 1832 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 1845 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1852 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=693 |
| 1860 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 1862 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1864 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=693 |
| 1866 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=693 |
| 1868 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=693 |
| 1870 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=693 |
| 1872 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=693 |
| 1874 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=693 |
| 1876 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=693 |
| 1878 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=693 |
| 1880 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=693 |
| 1882 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=693 |
| 1884 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=693 |
| 1886 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=693 |
| 1888 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=693 |
| 1890 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 1892 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 1898 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1933 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 1935 | `p19` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=114 |
| 1937 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 1947 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1949 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 1951 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 1953 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 1955 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 1957 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 1959 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 1962 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-NONDIGIT-ARITHMETIC=370, RT-NUM-NONDIGIT-GET-SIGN=370, RT-NUM-TRUNC-BINARY=2 |
| 1964 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 1966 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 1968 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 1970 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 1972 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 1974 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 1976 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 1978 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 1980 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1982 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1984 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1986 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1991 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1994 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1997 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1999 | `p19` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=114 |
| 2002 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 2006 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 2009 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 2014 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 2017 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 2020 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 2022 | `p19` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=114 |
| 2025 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 2029 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 2032 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 2046 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 2047 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 2048 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 2049 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 2066 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 2068 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 2072 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 2082 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 2102 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 2103 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 2115 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 2117 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 2122 | `p19` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=114 |
| 2135 | `p19` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=693 |
| 2143 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 2145 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 2147 | `p19` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=693 |
| 2149 | `p19` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=693 |
| 2151 | `p19` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=693 |
| 2153 | `p19` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=693 |
| 2155 | `p19` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=693 |
| 2157 | `p19` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=693 |
| 2159 | `p19` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=693 |
| 2161 | `p19` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=693 |
| 2163 | `p19` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=693 |
| 2165 | `p19` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=693 |
| 2167 | `p19` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=693 |
| 2169 | `p19` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=693 |
| 2171 | `p19` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=693 |
| 2173 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 2175 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 2248 | `p22` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 2249 | `p22` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 2250 | `p22` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 2251 | `p22` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 2268 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 2270 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 2274 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 2284 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 2304 | `p22` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 2305 | `p22` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 2317 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 2319 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 2376 | `p22` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 2377 | `p22` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 2378 | `p22` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 2379 | `p22` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 2396 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 2398 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 2402 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 2412 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 2432 | `p22` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 2433 | `p22` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 2445 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 2447 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 2504 | `p22` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 2505 | `p22` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 2506 | `p22` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 2507 | `p22` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 2524 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 2526 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 2530 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 2540 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 2560 | `p22` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 2561 | `p22` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 2573 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 2575 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 2601 | `p25` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 2602 | `p25` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 2603 | `p25` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 2604 | `p25` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 2621 | `p25` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 2623 | `p25` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 2627 | `p25` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 2637 | `p25` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 2657 | `p25` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 2658 | `p25` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 2670 | `p25` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 2672 | `p25` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
| 2717 | `p31` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 2719 | `p31` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=693 |
| 2720 | `p31` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=693 |
