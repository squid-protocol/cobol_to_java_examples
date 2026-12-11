# cobolrt Rule Evidence & Exit-Route Report — INQACC

**Format:** `cobolrt-exit-route/1`  
**Evidence summary:** uses 6 rules; 2 DIFFERS, 4 MATCHED; differs: RT-CBL-MOVE-SAME-ZONED-SHAPE, RT-NUM-BINARY-BYTE-ORDER

## Exercised Rules (#4713)

| Rule ID | Hits | Status | Calibration | Title |
|---|---:|---|---|---|
| `RT-CBL-COMPARE-FIGURATIVE` | 20 | MATCHED | uncalibrated | An item against a figurative constant: the constant's character repeated to the item's length (ZERO against a numeric item: by value) |
| `RT-CBL-MOVE-SAME-ZONED-SHAPE` | 496 | DIFFERS | uncalibrated | A MOVE between zoned items of one shape (digits, scale, sign, sign position, size) copies the bytes: a non-digit travels as it is, no sign rewrite |
| `RT-NUM-BINARY-BYTE-ORDER` | 424 | DIFFERS | uncalibrated | A COMP / COMP-4 / BINARY item is big-endian two's complement; a COMP-5 item is in the oracle's native (little-endian) order by default, z/OS's big-endian order under the per-run switch (#7646) |
| `RT-NUM-PACKED-SIGN` | 526 | MATCHED | uncalibrated | A packed item: two digits a byte, the last nibble the sign (D and B negative), written C / D signed and F unsigned |
| `RT-NUM-TRUNC-BINARY` | 2 | MATCHED | uncalibrated | A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold |
| `RT-NUM-ZONED-OVERPUNCH` | 76 | MATCHED | uncalibrated | A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / - |

## Safe Plain-Java Simplifications (#4716 — 0 quirk hits)

- **`RT-NUM-NONDIGIT-GET-SIGN`**: Lift zoned numeric fields to plain Java long/BigDecimal without Zoned byte-level sign repair. *(Guard: Validate incoming record fields contain only ASCII/EBCDIC digits at boundary ingest.)*
- **`RT-NUM-NONDIGIT-ARITHMETIC`**: Use plain BigDecimal/long arithmetic instead of Zoned.operand non-digit emulation. *(Guard: Keep a boundary digit-validation test on arithmetic inputs.)*
- **`RT-NUM-NONDIGIT-COMPARE`**: Use plain BigDecimal.compareTo / Long.compare instead of Zoned.compareValue. *(Guard: Keep a boundary digit-validation test on compared fields.)*
- **`RT-CBL-MOVE-NONDIGIT`**: Replace Cobol.move on zoned items with typed Java field/DTO assignment. *(Guard: Verify no spaces/letters are moved into numeric receivers.)*
- **`RT-CBL-ZERO-DIVISOR-NAN`**: Replace Cobol.divide NaN propagation with standard Java BigDecimal.divide + explicit zero check. *(Guard: Add a unit test confirming divisors are non-zero (or handled by ON SIZE ERROR).)*
- **`RT-CBL-OSVS-INTERMEDIATE-ALIGN`**: Drop Cobol.align intermediate truncation and use standard BigDecimal expression evaluation. *(Guard: Verify intermediate scales do not rely on OS/VS alignment truncation.)*

## Quirks That Fired (Keep cobolrt semantics)

- **`RT-NUM-TRUNC-BINARY`** (2 hits): A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold
- **`RT-NUM-ZONED-OVERPUNCH`** (76 hits): A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / -
- **`RT-CBL-COMPARE-FIGURATIVE`** (20 hits): An item against a figurative constant: the constant's character repeated to the item's length (ZERO against a numeric item: by value)

## Per-Program Call-Site Analysis: `INQACC`

- **Source:** `cbsa-inqacc/port/service/InqaccService.java`
- **Scanned `cobolrt` call sites:** 172 (45 safe to simplify, 127 keep `cobolrt`)

### Suggested Simplifications

| Line | Method | Category | Replacement | Evidence | Test to keep |
|---:|---|---|---|---|---|
| 304 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1544 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 305 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1544 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 306 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1544 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 307 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1544 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 308 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1544 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 309 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1544 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 313 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1544 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 341 | `in_InqaccDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1544 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 345 | `in_InqaccDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1544 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 353 | `in_InqaccDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1544 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 472 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1544 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 473 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1544 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 667 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1544 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 670 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1544 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 678 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1544 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 694 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1544 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 754 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1544 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 758 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1544 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 764 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1544 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 831 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1544 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 835 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1544 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 841 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1544 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 950 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1544 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 954 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1544 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 960 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1544 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 992 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1544 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1000 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1544 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1004 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1544 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1014 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1544 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1022 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1544 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1155 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1544 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1159 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1544 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1165 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1544 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1197 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1544 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1227 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1544 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1231 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1544 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1237 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1544 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1360 | `p22` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1544 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1364 | `p22` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1544 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1370 | `p22` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1544 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1402 | `p22` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1544 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1410 | `p22` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1544 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1414 | `p22` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1544 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1424 | `p22` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1544 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1432 | `p22` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1544 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |

### Call Sites Keeping `cobolrt` Semantics

| Line | Method | Category | Evidence |
|---:|---|---|---|
| 302 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 303 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 310 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 311 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 312 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 342 | `in_InqaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 343 | `in_InqaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 344 | `in_InqaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 346 | `in_InqaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 347 | `in_InqaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 348 | `in_InqaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 349 | `in_InqaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 350 | `in_InqaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 351 | `in_InqaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 352 | `in_InqaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 474 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 476 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 477 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 513 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 655 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 665 | `p1` | `figurative_compare` | fired: RT-CBL-COMPARE-FIGURATIVE=20 |
| 672 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 674 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 676 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 680 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 682 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 684 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 686 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 688 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 690 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 692 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 716 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=76 |
| 718 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=76 |
| 731 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 746 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 748 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 752 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 762 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 768 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 782 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 783 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 808 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 823 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 825 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 829 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 839 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 845 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 859 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 860 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 916 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 918 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 927 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 942 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 944 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 948 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 958 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 964 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 978 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 979 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 994 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 996 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 998 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 1002 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 1006 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 1008 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 1010 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 1012 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 1016 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 1018 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 1020 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 1024 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 1026 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 1028 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 1030 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 1032 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 1082 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 1110 | `p16` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=20 |
| 1112 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 1119 | `p16` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=20 |
| 1127 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1128 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1129 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1130 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1147 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 1149 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 1153 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 1163 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1169 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 1183 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1184 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1219 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 1221 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 1225 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 1235 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1255 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1256 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1286 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 1318 | `p22` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=76 |
| 1320 | `p22` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=76 |
| 1322 | `p22` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=76 |
| 1337 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 1352 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 1354 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 1358 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 1368 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1374 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 1388 | `p22` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1389 | `p22` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1404 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 1406 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 1408 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 1412 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 1416 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 1418 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 1420 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 1422 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 1426 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 1428 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 1430 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 1434 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 1436 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 1438 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 1440 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 1442 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
| 1462 | `p25` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1464 | `p25` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=76 |
| 1465 | `p25` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=76 |
