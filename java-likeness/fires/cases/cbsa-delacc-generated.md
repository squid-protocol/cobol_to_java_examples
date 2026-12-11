# cobolrt Rule Evidence & Exit-Route Report — DELACC

**Format:** `cobolrt-exit-route/1`  
**Evidence summary:** uses 5 rules; 2 DIFFERS, 3 MATCHED; differs: RT-CBL-MOVE-SAME-ZONED-SHAPE, RT-NUM-BINARY-BYTE-ORDER

## Exercised Rules (#4713)

| Rule ID | Hits | Status | Calibration | Title |
|---|---:|---|---|---|
| `RT-CBL-MOVE-SAME-ZONED-SHAPE` | 964 | DIFFERS | uncalibrated | A MOVE between zoned items of one shape (digits, scale, sign, sign position, size) copies the bytes: a non-digit travels as it is, no sign rewrite |
| `RT-NUM-BINARY-BYTE-ORDER` | 422 | DIFFERS | uncalibrated | A COMP / COMP-4 / BINARY item is big-endian two's complement; a COMP-5 item is in the oracle's native (little-endian) order by default, z/OS's big-endian order under the per-run switch (#7646) |
| `RT-NUM-PACKED-SIGN` | 630 | MATCHED | uncalibrated | A packed item: two digits a byte, the last nibble the sign (D and B negative), written C / D signed and F unsigned |
| `RT-NUM-TRUNC-BINARY` | 4 | MATCHED | uncalibrated | A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold |
| `RT-NUM-ZONED-OVERPUNCH` | 202 | MATCHED | uncalibrated | A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / - |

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
- **`RT-NUM-ZONED-OVERPUNCH`** (202 hits): A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / -

## Per-Program Call-Site Analysis: `DELACC`

- **Source:** `cbsa-delacc-generated/port/service/DelaccService.java`
- **Scanned `cobolrt` call sites:** 128 (47 safe to simplify, 81 keep `cobolrt`)

### Suggested Simplifications

| Line | Method | Category | Replacement | Evidence | Test to keep |
|---:|---|---|---|---|---|
| 333 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2222 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 334 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2222 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 335 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2222 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 336 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2222 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 337 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2222 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 338 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2222 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 342 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2222 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 370 | `in_DelaccDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2222 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 371 | `in_DelaccDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2222 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 372 | `in_DelaccDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2222 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 374 | `in_DelaccDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2222 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 382 | `in_DelaccDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2222 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 383 | `in_DelaccDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2222 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 384 | `in_DelaccDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2222 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 385 | `in_DelaccDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2222 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 386 | `in_DelaccDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2222 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 535 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2222 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 536 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2222 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 701 | `p1` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (2222 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 705 | `p1` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (2222 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 767 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2222 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 771 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2222 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 777 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2222 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 811 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2222 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 813 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2222 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 820 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2222 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 822 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2222 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 824 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2222 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 827 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2222 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 835 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2222 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 839 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2222 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 849 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2222 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 857 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2222 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 871 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2222 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 879 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2222 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 921 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2222 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 923 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2222 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 925 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2222 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 976 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2222 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 991 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2222 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 993 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2222 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 997 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2222 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1011 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2222 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1015 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2222 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1058 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2222 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1062 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2222 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1068 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2222 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |

### Call Sites Keeping `cobolrt` Semantics

| Line | Method | Category | Evidence |
|---:|---|---|---|
| 331 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=4 |
| 332 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=202 |
| 339 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=202 |
| 340 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=202 |
| 341 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=202 |
| 373 | `in_DelaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=202 |
| 375 | `in_DelaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=202 |
| 376 | `in_DelaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=202 |
| 377 | `in_DelaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=202 |
| 378 | `in_DelaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=202 |
| 379 | `in_DelaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=202 |
| 380 | `in_DelaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=202 |
| 381 | `in_DelaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=202 |
| 537 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=4 |
| 539 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=4 |
| 540 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=4 |
| 576 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=4 |
| 697 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=4 |
| 730 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=202 |
| 732 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=202 |
| 744 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=202 |
| 765 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=202 |
| 775 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=4 |
| 781 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=202 |
| 807 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=202 |
| 809 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=202 |
| 829 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=202 |
| 831 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=202 |
| 833 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=202 |
| 837 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=202 |
| 841 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=202 |
| 843 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=202 |
| 845 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=202 |
| 847 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=202 |
| 851 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=202 |
| 853 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=202 |
| 855 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=202 |
| 859 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=202 |
| 861 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=202 |
| 863 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=202 |
| 865 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=202 |
| 867 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=202 |
| 869 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=202 |
| 873 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=202 |
| 875 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=202 |
| 877 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=202 |
| 881 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=202 |
| 883 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=202 |
| 885 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=202 |
| 887 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=202 |
| 889 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=202 |
| 891 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=202 |
| 893 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=202 |
| 895 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=202 |
| 978 | `p13` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=202 |
| 980 | `p13` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=202 |
| 982 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=202 |
| 984 | `p13` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=202 |
| 986 | `p13` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=4 |
| 988 | `p13` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=202 |
| 989 | `p13` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=202 |
| 995 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=202 |
| 999 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=202 |
| 1001 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=202 |
| 1003 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=202 |
| 1005 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=202 |
| 1007 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=202 |
| 1009 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=202 |
| 1017 | `p13` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=202 |
| 1019 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=202 |
| 1035 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=202 |
| 1050 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=202 |
| 1052 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=202 |
| 1056 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=202 |
| 1066 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=4 |
| 1072 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=202 |
| 1086 | `p13` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=4 |
| 1087 | `p13` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=4 |
| 1136 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=4 |
| 1138 | `p19` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=202 |
| 1139 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=4, RT-NUM-ZONED-OVERPUNCH=202 |
