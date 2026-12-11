# cobolrt Rule Evidence & Exit-Route Report — LGTESTP2

**Format:** `cobolrt-exit-route/1`  
**Evidence summary:** uses 4 rules; 1 DIFFERS, 3 MATCHED; differs: RT-NUM-BINARY-BYTE-ORDER

## Exercised Rules (#4713)

| Rule ID | Hits | Status | Calibration | Title |
|---|---:|---|---|---|
| `RT-NUM-BINARY-BYTE-ORDER` | 6042 | DIFFERS | uncalibrated | A COMP / COMP-4 / BINARY item is big-endian two's complement; a COMP-5 item is in the oracle's native (little-endian) order by default, z/OS's big-endian order under the per-run switch (#7646) |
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

## Per-Program Call-Site Analysis: `LGTESTP2`

- **Source:** `genapp-lgtestp2/port/service/Lgtestp2Service.java`
- **Scanned `cobolrt` call sites:** 142 (65 safe to simplify, 77 keep `cobolrt`)

### Suggested Simplifications

| Line | Method | Category | Replacement | Evidence | Test to keep |
|---:|---|---|---|---|---|
| 318 | `in_Lgipol01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6960 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 321 | `in_Lgipol01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6960 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 341 | `in_Lgapol01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6960 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 344 | `in_Lgapol01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6960 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 364 | `in_Lgdpol01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6960 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 367 | `in_Lgdpol01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6960 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 387 | `in_Lgupol01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6960 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 390 | `in_Lgupol01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6960 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 410 | `in_Lgtestp2CommArea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6960 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 413 | `in_Lgtestp2CommArea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6960 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 472 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6960 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 473 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6960 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 627 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6960 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 629 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6960 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 735 | `p1` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (6960 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 737 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6960 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 765 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6960 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 767 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6960 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 769 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6960 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 775 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6960 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 777 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6960 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 779 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6960 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 781 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6960 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 822 | `p1` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (6960 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 824 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6960 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 832 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6960 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 834 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6960 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 836 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6960 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 838 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6960 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 844 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6960 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 846 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6960 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 848 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6960 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 850 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6960 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 887 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6960 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 889 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6960 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 891 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6960 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 932 | `p1` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (6960 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 934 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6960 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 989 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6960 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1030 | `p1` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (6960 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 1032 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6960 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1060 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6960 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1062 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6960 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1064 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6960 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1070 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6960 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1072 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6960 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1074 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6960 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1076 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6960 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1172 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6960 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1180 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6960 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1182 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6960 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1184 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6960 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1186 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6960 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1192 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6960 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1194 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6960 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1196 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6960 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1198 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6960 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1226 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6960 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1228 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6960 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1271 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6960 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1442 | `p5` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6960 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1447 | `p5` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6960 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1457 | `p6` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6960 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1466 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6960 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1475 | `p8` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6960 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |

### Call Sites Keeping `cobolrt` Semantics

| Line | Method | Category | Evidence |
|---:|---|---|---|
| 319 | `in_Lgipol01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 320 | `in_Lgipol01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 342 | `in_Lgapol01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 343 | `in_Lgapol01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 365 | `in_Lgdpol01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 366 | `in_Lgdpol01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 388 | `in_Lgupol01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 389 | `in_Lgupol01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 411 | `in_Lgtestp2CommArea` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 412 | `in_Lgtestp2CommArea` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 474 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 476 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 477 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 501 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 662 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 663 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 726 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 727 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 739 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 741 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 753 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 754 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 771 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=72 |
| 773 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=72 |
| 814 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 815 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 826 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 828 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 830 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 840 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 842 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 862 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 863 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 873 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 874 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 883 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=72 |
| 885 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=72 |
| 924 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 925 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 936 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 938 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 950 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 951 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 961 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 962 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1022 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1023 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1034 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 1036 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 1048 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1049 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1066 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=72 |
| 1068 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=72 |
| 1109 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1110 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1163 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1164 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1174 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 1176 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 1178 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 1188 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 1190 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 1210 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1211 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1222 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=72 |
| 1224 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=72 |
| 1261 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1262 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1273 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1306 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1307 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1337 | `p3` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1338 | `p3` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1424 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1425 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1515 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1516 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
