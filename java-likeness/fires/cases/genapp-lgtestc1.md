# cobolrt Rule Evidence & Exit-Route Report — LGTESTC1

**Format:** `cobolrt-exit-route/1`  
**Evidence summary:** uses 4 rules; 1 DIFFERS, 3 MATCHED; differs: RT-NUM-BINARY-BYTE-ORDER

## Exercised Rules (#4713)

| Rule ID | Hits | Status | Calibration | Title |
|---|---:|---|---|---|
| `RT-NUM-BINARY-BYTE-ORDER` | 2966 | DIFFERS | uncalibrated | A COMP / COMP-4 / BINARY item is big-endian two's complement; a COMP-5 item is in the oracle's native (little-endian) order by default, z/OS's big-endian order under the per-run switch (#7646) |
| `RT-NUM-PACKED-SIGN` | 444 | MATCHED | uncalibrated | A packed item: two digits a byte, the last nibble the sign (D and B negative), written C / D signed and F unsigned |
| `RT-NUM-TRUNC-BINARY` | 120 | MATCHED | uncalibrated | A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold |
| `RT-NUM-ZONED-OVERPUNCH` | 112 | MATCHED | uncalibrated | A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / - |

## Safe Plain-Java Simplifications (#4716 — 0 quirk hits)

- **`RT-NUM-NONDIGIT-GET-SIGN`**: Lift zoned numeric fields to plain Java long/BigDecimal without Zoned byte-level sign repair. *(Guard: Validate incoming record fields contain only ASCII/EBCDIC digits at boundary ingest.)*
- **`RT-NUM-NONDIGIT-ARITHMETIC`**: Use plain BigDecimal/long arithmetic instead of Zoned.operand non-digit emulation. *(Guard: Keep a boundary digit-validation test on arithmetic inputs.)*
- **`RT-NUM-NONDIGIT-COMPARE`**: Use plain BigDecimal.compareTo / Long.compare instead of Zoned.compareValue. *(Guard: Keep a boundary digit-validation test on compared fields.)*
- **`RT-CBL-MOVE-NONDIGIT`**: Replace Cobol.move on zoned items with typed Java field/DTO assignment. *(Guard: Verify no spaces/letters are moved into numeric receivers.)*
- **`RT-CBL-ZERO-DIVISOR-NAN`**: Replace Cobol.divide NaN propagation with standard Java BigDecimal.divide + explicit zero check. *(Guard: Add a unit test confirming divisors are non-zero (or handled by ON SIZE ERROR).)*
- **`RT-CBL-OSVS-INTERMEDIATE-ALIGN`**: Drop Cobol.align intermediate truncation and use standard BigDecimal expression evaluation. *(Guard: Verify intermediate scales do not rely on OS/VS alignment truncation.)*
- **`RT-CBL-COMPARE-FIGURATIVE`**: Replace Cobol.compare / Cobol.compareFigurative with plain Java String.equals / String.compareTo. *(Guard: Add a unit test asserting compared alphanumeric fields contain no LOW-VALUES (0x00) or HIGH-VALUES (0xFF).)*

## Quirks That Fired (Keep cobolrt semantics)

- **`RT-NUM-TRUNC-BINARY`** (120 hits): A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold
- **`RT-NUM-ZONED-OVERPUNCH`** (112 hits): A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / -

## Per-Program Call-Site Analysis: `LGTESTC1`

- **Source:** `genapp-lgtestc1/port/service/Lgtestc1Service.java`
- **Scanned `cobolrt` call sites:** 142 (63 safe to simplify, 79 keep `cobolrt`)

### Suggested Simplifications

| Line | Method | Category | Replacement | Evidence | Test to keep |
|---:|---|---|---|---|---|
| 332 | `in_Lgicus01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3642 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 335 | `in_Lgicus01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3642 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 355 | `in_Lgacus01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3642 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 358 | `in_Lgacus01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3642 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 378 | `in_Lgucus01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3642 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 381 | `in_Lgucus01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3642 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 401 | `in_Lgtestc1CommArea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3642 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 404 | `in_Lgtestc1CommArea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3642 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 474 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3642 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 475 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3642 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 625 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3642 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 726 | `p1` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (3642 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 728 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3642 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 754 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3642 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 756 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3642 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 758 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3642 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 760 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3642 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 762 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3642 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 764 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3642 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 766 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3642 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 768 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3642 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 770 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3642 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 809 | `p1` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (3642 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 811 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3642 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 815 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3642 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 817 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3642 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 819 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3642 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 821 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3642 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 823 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3642 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 825 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3642 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 827 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3642 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 829 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3642 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 831 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3642 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 872 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3642 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 874 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3642 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 913 | `p1` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (3642 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 915 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3642 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 941 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3642 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 943 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3642 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 945 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3642 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 947 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3642 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 949 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3642 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 951 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3642 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 953 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3642 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 955 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3642 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 957 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3642 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1048 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3642 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1052 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3642 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1054 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3642 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1056 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3642 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1058 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3642 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1060 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3642 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1062 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3642 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1064 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3642 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1066 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3642 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1068 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3642 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1098 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3642 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1100 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3642 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1141 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3642 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1303 | `p5` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3642 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1312 | `p6` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3642 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1321 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3642 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1459 | `p9` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE, RT-NUM-NONDIGIT-COMPARE (3642 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |

### Call Sites Keeping `cobolrt` Semantics

| Line | Method | Category | Evidence |
|---:|---|---|---|
| 333 | `in_Lgicus01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=120, RT-NUM-ZONED-OVERPUNCH=112 |
| 334 | `in_Lgicus01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=120, RT-NUM-ZONED-OVERPUNCH=112 |
| 356 | `in_Lgacus01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=120, RT-NUM-ZONED-OVERPUNCH=112 |
| 357 | `in_Lgacus01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=120, RT-NUM-ZONED-OVERPUNCH=112 |
| 379 | `in_Lgucus01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=120, RT-NUM-ZONED-OVERPUNCH=112 |
| 380 | `in_Lgucus01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=120, RT-NUM-ZONED-OVERPUNCH=112 |
| 402 | `in_Lgtestc1CommArea` | `move` | fired: RT-NUM-TRUNC-BINARY=120, RT-NUM-ZONED-OVERPUNCH=112 |
| 403 | `in_Lgtestc1CommArea` | `move` | fired: RT-NUM-TRUNC-BINARY=120, RT-NUM-ZONED-OVERPUNCH=112 |
| 476 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=120 |
| 478 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=120 |
| 479 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=120 |
| 503 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=120 |
| 656 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=120 |
| 657 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=120 |
| 717 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=120 |
| 718 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=120 |
| 730 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=120, RT-NUM-ZONED-OVERPUNCH=112 |
| 742 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=120 |
| 743 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=120 |
| 801 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=120 |
| 802 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=120 |
| 813 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=120, RT-NUM-ZONED-OVERPUNCH=112 |
| 835 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=112 |
| 847 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=120 |
| 848 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=120 |
| 858 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=120 |
| 859 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=120 |
| 870 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=112 |
| 905 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=120 |
| 906 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=120 |
| 917 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=120, RT-NUM-ZONED-OVERPUNCH=112 |
| 929 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=120 |
| 930 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=120 |
| 988 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=120 |
| 989 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=120 |
| 1039 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=120 |
| 1040 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=120 |
| 1050 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=120, RT-NUM-ZONED-OVERPUNCH=112 |
| 1072 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=112 |
| 1084 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=120 |
| 1085 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=120 |
| 1096 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=112 |
| 1131 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=120 |
| 1132 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=120 |
| 1143 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=120 |
| 1174 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=120 |
| 1175 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=120 |
| 1205 | `p3` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=120 |
| 1206 | `p3` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=120 |
| 1287 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=120 |
| 1288 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=120 |
| 1359 | `p8` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=120 |
| 1360 | `p8` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=120 |
| 1429 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=120 |
| 1430 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=120 |
| 1442 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=120 |
| 1443 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=120 |
| 1444 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=120 |
| 1452 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=120 |
| 1453 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=120 |
| 1454 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=120 |
| 1457 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=120 |
| 1461 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=120 |
| 1466 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=120 |
| 1467 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=120 |
| 1468 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=120 |
| 1478 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=120 |
| 1479 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=120 |
| 1480 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=120 |
| 1482 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=120 |
| 1484 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=120 |
| 1487 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=120 |
| 1488 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=120 |
| 1489 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=120 |
| 1492 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=120 |
| 1493 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=120 |
| 1494 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=120 |
| 1497 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=120 |
| 1498 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=120 |
