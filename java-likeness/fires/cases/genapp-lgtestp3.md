# cobolrt Rule Evidence & Exit-Route Report — LGTESTP3

**Format:** `cobolrt-exit-route/1`  
**Evidence summary:** uses 5 rules; 2 DIFFERS, 3 MATCHED; differs: RT-CBL-MOVE-SAME-ZONED-SHAPE, RT-NUM-BINARY-BYTE-ORDER

## Exercised Rules (#4713)

| Rule ID | Hits | Status | Calibration | Title |
|---|---:|---|---|---|
| `RT-CBL-MOVE-SAME-ZONED-SHAPE` | 24 | DIFFERS | uncalibrated | A MOVE between zoned items of one shape (digits, scale, sign, sign position, size) copies the bytes: a non-digit travels as it is, no sign rewrite |
| `RT-NUM-BINARY-BYTE-ORDER` | 5812 | DIFFERS | uncalibrated | A COMP / COMP-4 / BINARY item is big-endian two's complement; a COMP-5 item is in the oracle's native (little-endian) order by default, z/OS's big-endian order under the per-run switch (#7646) |
| `RT-NUM-PACKED-SIGN` | 660 | MATCHED | uncalibrated | A packed item: two digits a byte, the last nibble the sign (D and B negative), written C / D signed and F unsigned |
| `RT-NUM-TRUNC-BINARY` | 186 | MATCHED | uncalibrated | A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold |
| `RT-NUM-ZONED-OVERPUNCH` | 72 | MATCHED | uncalibrated | A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / - |

## Safe Plain-Java Simplifications (#4716 — 0 quirk hits)

- **`RT-NUM-NONDIGIT-GET-SIGN`**: Lift zoned numeric fields to plain Java long/BigDecimal without Zoned byte-level sign repair. *(Guard: Validate incoming record fields contain only ASCII/EBCDIC digits at boundary ingest.)*
- **`RT-NUM-NONDIGIT-ARITHMETIC`**: Use plain BigDecimal/long arithmetic instead of Zoned.operand non-digit emulation. *(Guard: Keep a boundary digit-validation test on arithmetic inputs.)*
- **`RT-NUM-NONDIGIT-COMPARE`**: Use plain BigDecimal.compareTo / Long.compare instead of Zoned.compareValue. *(Guard: Keep a boundary digit-validation test on compared fields.)*
- **`RT-CBL-MOVE-NONDIGIT`**: Replace Cobol.move on zoned items with typed Java field/DTO assignment. *(Guard: Verify no spaces/letters are moved into numeric receivers.)*
- **`RT-CBL-ZERO-DIVISOR-NAN`**: Replace Cobol.divide NaN propagation with standard Java BigDecimal.divide + explicit zero check. *(Guard: Add a unit test confirming divisors are non-zero (or handled by ON SIZE ERROR).)*
- **`RT-CBL-OSVS-INTERMEDIATE-ALIGN`**: Drop Cobol.align intermediate truncation and use standard BigDecimal expression evaluation. *(Guard: Verify intermediate scales do not rely on OS/VS alignment truncation.)*
- **`RT-CBL-COMPARE-FIGURATIVE`**: Replace Cobol.compare / Cobol.compareFigurative with plain Java String.equals / String.compareTo. *(Guard: Add a unit test asserting compared alphanumeric fields contain no LOW-VALUES (0x00) or HIGH-VALUES (0xFF).)*

## Quirks That Fired (Keep cobolrt semantics)

- **`RT-NUM-TRUNC-BINARY`** (186 hits): A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold
- **`RT-NUM-ZONED-OVERPUNCH`** (72 hits): A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / -

## Per-Program Call-Site Analysis: `LGTESTP3`

- **Source:** `genapp-lgtestp3/port/service/Lgtestp3Service.java`
- **Scanned `cobolrt` call sites:** 140 (63 safe to simplify, 77 keep `cobolrt`)

### Suggested Simplifications

| Line | Method | Category | Replacement | Evidence | Test to keep |
|---:|---|---|---|---|---|
| 313 | `in_Lgipol01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6754 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 316 | `in_Lgipol01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6754 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 336 | `in_Lgapol01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6754 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 339 | `in_Lgapol01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6754 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 359 | `in_Lgdpol01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6754 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 362 | `in_Lgdpol01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6754 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 382 | `in_Lgupol01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6754 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 385 | `in_Lgupol01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6754 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 405 | `in_Lgtestp3CommArea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6754 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 408 | `in_Lgtestp3CommArea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6754 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 467 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6754 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 468 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6754 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 618 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6754 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 620 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6754 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 622 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6754 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 624 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6754 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 725 | `p1` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (6754 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 727 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6754 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 755 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6754 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 757 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6754 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 759 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6754 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 765 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6754 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 767 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6754 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 769 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6754 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 808 | `p1` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (6754 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 810 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6754 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 818 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6754 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 820 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6754 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 822 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6754 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 824 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6754 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 830 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6754 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 832 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6754 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 834 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6754 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 871 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6754 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 873 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6754 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 912 | `p1` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (6754 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 914 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6754 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 967 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6754 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 969 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6754 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1008 | `p1` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (6754 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 1010 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6754 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1038 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6754 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1040 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6754 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1042 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6754 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1048 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6754 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1050 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6754 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1052 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6754 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1143 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6754 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1151 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6754 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1153 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6754 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1155 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6754 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1157 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6754 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1163 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6754 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1165 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6754 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1167 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6754 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1195 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6754 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1197 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6754 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1238 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6754 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1402 | `p5` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6754 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1407 | `p5` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6754 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1417 | `p6` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6754 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1426 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6754 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1435 | `p8` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6754 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |

### Call Sites Keeping `cobolrt` Semantics

| Line | Method | Category | Evidence |
|---:|---|---|---|
| 314 | `in_Lgipol01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 315 | `in_Lgipol01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 337 | `in_Lgapol01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 338 | `in_Lgapol01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 360 | `in_Lgdpol01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 361 | `in_Lgdpol01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 383 | `in_Lgupol01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 384 | `in_Lgupol01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 406 | `in_Lgtestp3CommArea` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 407 | `in_Lgtestp3CommArea` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 469 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 471 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 472 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 496 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 655 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 656 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 716 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 717 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 729 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 731 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 743 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 744 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 761 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=72 |
| 763 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=72 |
| 800 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 801 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 812 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 814 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 816 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 826 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 828 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 846 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 847 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 857 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 858 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 867 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=72 |
| 869 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=72 |
| 904 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 905 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 916 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 918 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 930 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 931 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 941 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 942 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1000 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1001 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1012 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 1014 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 1026 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1027 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1044 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=72 |
| 1046 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=72 |
| 1083 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1084 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1134 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1135 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1145 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 1147 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 1149 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 1159 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 1161 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 1179 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1180 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1191 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=72 |
| 1193 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=72 |
| 1228 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1229 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1240 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1271 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1272 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1302 | `p3` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1303 | `p3` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1384 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1385 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1473 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1474 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
