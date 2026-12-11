# cobolrt Rule Evidence & Exit-Route Report — DBCRFUN

**Format:** `cobolrt-exit-route/1`  
**Evidence summary:** uses 4 rules; 1 DIFFERS, 3 MATCHED; differs: RT-NUM-BINARY-BYTE-ORDER

## Exercised Rules (#4713)

| Rule ID | Hits | Status | Calibration | Title |
|---|---:|---|---|---|
| `RT-NUM-BINARY-BYTE-ORDER` | 636 | DIFFERS | uncalibrated | A COMP / COMP-4 / BINARY item is big-endian two's complement; a COMP-5 item is in the oracle's native (little-endian) order by default, z/OS's big-endian order under the per-run switch (#7646) |
| `RT-NUM-PACKED-SIGN` | 1030 | MATCHED | uncalibrated | A packed item: two digits a byte, the last nibble the sign (D and B negative), written C / D signed and F unsigned |
| `RT-NUM-TRUNC-BINARY` | 4 | MATCHED | uncalibrated | A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold |
| `RT-NUM-ZONED-OVERPUNCH` | 604 | MATCHED | uncalibrated | A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / - |

## Safe Plain-Java Simplifications (#4716 — 0 quirk hits)

- **`RT-NUM-NONDIGIT-GET-SIGN`**: Lift zoned numeric fields to plain Java long/BigDecimal without Zoned byte-level sign repair. *(Guard: Validate incoming record fields contain only ASCII/EBCDIC digits at boundary ingest.)*
- **`RT-NUM-NONDIGIT-ARITHMETIC`**: Use plain BigDecimal/long arithmetic instead of Zoned.operand non-digit emulation. *(Guard: Keep a boundary digit-validation test on arithmetic inputs.)*
- **`RT-NUM-NONDIGIT-COMPARE`**: Use plain BigDecimal.compareTo / Long.compare instead of Zoned.compareValue. *(Guard: Keep a boundary digit-validation test on compared fields.)*
- **`RT-CBL-MOVE-NONDIGIT`**: Replace Cobol.move on zoned items with typed Java field/DTO assignment. *(Guard: Verify no spaces/letters are moved into numeric receivers.)*
- **`RT-CBL-ZERO-DIVISOR-NAN`**: Replace Cobol.divide NaN propagation with standard Java BigDecimal.divide + explicit zero check. *(Guard: Add a unit test confirming divisors are non-zero (or handled by ON SIZE ERROR).)*
- **`RT-CBL-OSVS-INTERMEDIATE-ALIGN`**: Drop Cobol.align intermediate truncation and use standard BigDecimal expression evaluation. *(Guard: Verify intermediate scales do not rely on OS/VS alignment truncation.)*
- **`RT-CBL-COMPARE-FIGURATIVE`**: Replace Cobol.compare / Cobol.compareFigurative with plain Java String.equals / String.compareTo. *(Guard: Add a unit test asserting compared alphanumeric fields contain no LOW-VALUES (0x00) or HIGH-VALUES (0xFF).)*

## Quirks That Fired (Keep cobolrt semantics)

- **`RT-NUM-TRUNC-BINARY`** (4 hits): A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold
- **`RT-NUM-ZONED-OVERPUNCH`** (604 hits): A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / -

## Per-Program Call-Site Analysis: `DBCRFUN`

- **Source:** `cbsa-dbcrfun/port/service/DbcrfunService.java`
- **Scanned `cobolrt` call sites:** 115 (55 safe to simplify, 60 keep `cobolrt`)

### Suggested Simplifications

| Line | Method | Category | Replacement | Evidence | Test to keep |
|---:|---|---|---|---|---|
| 288 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2274 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 289 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2274 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 290 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2274 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 291 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2274 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 292 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2274 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 293 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2274 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 297 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2274 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 325 | `in_DbcrfunDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2274 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 330 | `in_DbcrfunDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2274 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 331 | `in_DbcrfunDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2274 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 332 | `in_DbcrfunDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2274 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 333 | `in_DbcrfunDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2274 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 335 | `in_DbcrfunDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2274 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 336 | `in_DbcrfunDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2274 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 462 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2274 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 463 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2274 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 624 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2274 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 626 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2274 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 675 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2274 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 679 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2274 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 682 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2274 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 692 | `p4` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (2274 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 694 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2274 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 696 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2274 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 708 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2274 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 710 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2274 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 716 | `p4` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (2274 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 718 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2274 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 720 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2274 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 760 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2274 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 762 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2274 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 819 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2274 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 823 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2274 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 834 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2274 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 836 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2274 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 842 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2274 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 844 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2274 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 848 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2274 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 854 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2274 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 856 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2274 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 860 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2274 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 920 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2274 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 924 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2274 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 930 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2274 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 962 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2274 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 964 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2274 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 969 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2274 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 971 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2274 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1048 | `p19` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (2274 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 1057 | `p19` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (2274 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 1093 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2274 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1097 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2274 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1103 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2274 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1135 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2274 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1137 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2274 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |

### Call Sites Keeping `cobolrt` Semantics

| Line | Method | Category | Evidence |
|---:|---|---|---|
| 286 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=4 |
| 287 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=604 |
| 294 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=604 |
| 295 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=604 |
| 296 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=604 |
| 326 | `in_DbcrfunDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=604 |
| 327 | `in_DbcrfunDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=604 |
| 328 | `in_DbcrfunDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=604 |
| 329 | `in_DbcrfunDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=604 |
| 334 | `in_DbcrfunDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=4 |
| 464 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=4 |
| 466 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=4 |
| 467 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=4 |
| 503 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=4 |
| 630 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=604 |
| 632 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=604 |
| 655 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=604 |
| 657 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=604 |
| 659 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=604 |
| 701 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=4 |
| 704 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=4 |
| 726 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=4 |
| 729 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=4 |
| 752 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=604 |
| 754 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=604 |
| 756 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=604 |
| 821 | `p10` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=604 |
| 825 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=604 |
| 827 | `p10` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=604 |
| 829 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=4 |
| 831 | `p10` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=604 |
| 832 | `p10` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=604 |
| 850 | `p10` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=604 |
| 862 | `p10` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=604 |
| 866 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=604 |
| 886 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=604 |
| 892 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=4 |
| 893 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=4 |
| 894 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=4 |
| 895 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=4 |
| 912 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=604 |
| 914 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=604 |
| 918 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=604 |
| 928 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=4 |
| 948 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=4 |
| 949 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=4 |
| 1050 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=604 |
| 1065 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=4 |
| 1066 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=4 |
| 1067 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=4 |
| 1068 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=4 |
| 1085 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=604 |
| 1087 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=604 |
| 1091 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=604 |
| 1101 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=4 |
| 1121 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=4 |
| 1122 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=4 |
| 1168 | `p22` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=4 |
| 1170 | `p22` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=604 |
| 1171 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=604 |
