# cobolrt Rule Evidence & Exit-Route Report — LGTESTP1

**Format:** `cobolrt-exit-route/1`  
**Evidence summary:** uses 5 rules; 2 DIFFERS, 3 MATCHED; differs: RT-CBL-MOVE-SAME-ZONED-SHAPE, RT-NUM-BINARY-BYTE-ORDER

## Exercised Rules (#4713)

| Rule ID | Hits | Status | Calibration | Title |
|---|---:|---|---|---|
| `RT-CBL-MOVE-SAME-ZONED-SHAPE` | 12 | DIFFERS | uncalibrated | A MOVE between zoned items of one shape (digits, scale, sign, sign position, size) copies the bytes: a non-digit travels as it is, no sign rewrite |
| `RT-NUM-BINARY-BYTE-ORDER` | 6330 | DIFFERS | uncalibrated | A COMP / COMP-4 / BINARY item is big-endian two's complement; a COMP-5 item is in the oracle's native (little-endian) order by default, z/OS's big-endian order under the per-run switch (#7646) |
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

## Per-Program Call-Site Analysis: `LGTESTP1`

- **Source:** `genapp-lgtestp1/port/service/Lgtestp1Service.java`
- **Scanned `cobolrt` call sites:** 155 (68 safe to simplify, 87 keep `cobolrt`)

### Suggested Simplifications

| Line | Method | Category | Replacement | Evidence | Test to keep |
|---:|---|---|---|---|---|
| 327 | `in_Lgipol01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (7260 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 330 | `in_Lgipol01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (7260 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 350 | `in_Lgapol01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (7260 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 353 | `in_Lgapol01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (7260 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 373 | `in_Lgdpol01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (7260 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 376 | `in_Lgdpol01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (7260 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 396 | `in_Lgupol01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (7260 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 399 | `in_Lgupol01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (7260 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 419 | `in_Lgtestp1CommArea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (7260 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 422 | `in_Lgtestp1CommArea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (7260 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 481 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (7260 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 482 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (7260 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 644 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (7260 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 646 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (7260 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 648 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (7260 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 650 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (7260 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 652 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (7260 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 654 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (7260 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 770 | `p1` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (7260 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 772 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (7260 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 800 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (7260 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 802 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (7260 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 804 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (7260 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 806 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (7260 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 810 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (7260 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 812 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (7260 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 816 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (7260 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 865 | `p1` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (7260 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 867 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (7260 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 875 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (7260 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 877 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (7260 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 879 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (7260 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 881 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (7260 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 883 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (7260 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 887 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (7260 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 889 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (7260 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 893 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (7260 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 934 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (7260 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 936 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (7260 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 981 | `p1` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (7260 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 983 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (7260 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1038 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (7260 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1125 | `p1` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (7260 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 1127 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (7260 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1155 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (7260 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1157 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (7260 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1159 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (7260 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1161 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (7260 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1165 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (7260 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1167 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (7260 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1171 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (7260 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1281 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (7260 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1289 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (7260 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1291 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (7260 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1293 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (7260 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1295 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (7260 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1297 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (7260 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1301 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (7260 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1303 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (7260 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1307 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (7260 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1339 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (7260 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1341 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (7260 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1388 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (7260 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1573 | `p5` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (7260 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1578 | `p5` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (7260 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1588 | `p6` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (7260 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1597 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (7260 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1606 | `p8` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (7260 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |

### Call Sites Keeping `cobolrt` Semantics

| Line | Method | Category | Evidence |
|---:|---|---|---|
| 328 | `in_Lgipol01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 329 | `in_Lgipol01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 351 | `in_Lgapol01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 352 | `in_Lgapol01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 374 | `in_Lgdpol01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 375 | `in_Lgdpol01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 397 | `in_Lgupol01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 398 | `in_Lgupol01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 420 | `in_Lgtestp1CommArea` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 421 | `in_Lgtestp1CommArea` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 483 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 485 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 486 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 510 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 691 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 692 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 761 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 762 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 774 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 776 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 788 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 789 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 808 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=72 |
| 814 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=72 |
| 818 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=72 |
| 820 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=72 |
| 857 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 858 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 869 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 871 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 873 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 885 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 891 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 895 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 897 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 909 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 910 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 920 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 921 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 930 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=72 |
| 932 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=72 |
| 973 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 974 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 985 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 987 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 999 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1000 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1010 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1011 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1075 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1076 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1117 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1118 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1129 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 1131 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 1143 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1144 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1163 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=72 |
| 1169 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=72 |
| 1173 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=72 |
| 1175 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=72 |
| 1212 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1213 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1272 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1273 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1283 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 1285 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 1287 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 1299 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 1305 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 1309 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 1311 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=186, RT-NUM-ZONED-OVERPUNCH=72 |
| 1323 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1324 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1335 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=72 |
| 1337 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=72 |
| 1378 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1379 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1390 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1427 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1428 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1458 | `p3` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1459 | `p3` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1555 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1556 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1650 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
| 1651 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=186 |
