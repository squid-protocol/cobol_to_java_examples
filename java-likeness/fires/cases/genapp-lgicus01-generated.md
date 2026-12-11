# cobolrt Rule Evidence & Exit-Route Report — LGICUS01

**Format:** `cobolrt-exit-route/1`  
**Evidence summary:** uses 4 rules; 1 DIFFERS, 3 MATCHED; differs: RT-NUM-BINARY-BYTE-ORDER

## Exercised Rules (#4713)

| Rule ID | Hits | Status | Calibration | Title |
|---|---:|---|---|---|
| `RT-NUM-BINARY-BYTE-ORDER` | 684 | DIFFERS | uncalibrated | A COMP / COMP-4 / BINARY item is big-endian two's complement; a COMP-5 item is in the oracle's native (little-endian) order by default, z/OS's big-endian order under the per-run switch (#7646) |
| `RT-NUM-PACKED-SIGN` | 246 | MATCHED | uncalibrated | A packed item: two digits a byte, the last nibble the sign (D and B negative), written C / D signed and F unsigned |
| `RT-NUM-TRUNC-BINARY` | 82 | MATCHED | uncalibrated | A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold |
| `RT-NUM-ZONED-OVERPUNCH` | 152 | MATCHED | uncalibrated | A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / - |

## Safe Plain-Java Simplifications (#4716 — 0 quirk hits)

- **`RT-NUM-NONDIGIT-GET-SIGN`**: Lift zoned numeric fields to plain Java long/BigDecimal without Zoned byte-level sign repair. *(Guard: Validate incoming record fields contain only ASCII/EBCDIC digits at boundary ingest.)*
- **`RT-NUM-NONDIGIT-ARITHMETIC`**: Use plain BigDecimal/long arithmetic instead of Zoned.operand non-digit emulation. *(Guard: Keep a boundary digit-validation test on arithmetic inputs.)*
- **`RT-NUM-NONDIGIT-COMPARE`**: Use plain BigDecimal.compareTo / Long.compare instead of Zoned.compareValue. *(Guard: Keep a boundary digit-validation test on compared fields.)*
- **`RT-CBL-MOVE-NONDIGIT`**: Replace Cobol.move on zoned items with typed Java field/DTO assignment. *(Guard: Verify no spaces/letters are moved into numeric receivers.)*
- **`RT-CBL-ZERO-DIVISOR-NAN`**: Replace Cobol.divide NaN propagation with standard Java BigDecimal.divide + explicit zero check. *(Guard: Add a unit test confirming divisors are non-zero (or handled by ON SIZE ERROR).)*
- **`RT-CBL-OSVS-INTERMEDIATE-ALIGN`**: Drop Cobol.align intermediate truncation and use standard BigDecimal expression evaluation. *(Guard: Verify intermediate scales do not rely on OS/VS alignment truncation.)*
- **`RT-CBL-COMPARE-FIGURATIVE`**: Replace Cobol.compare / Cobol.compareFigurative with plain Java String.equals / String.compareTo. *(Guard: Add a unit test asserting compared alphanumeric fields contain no LOW-VALUES (0x00) or HIGH-VALUES (0xFF).)*

## Quirks That Fired (Keep cobolrt semantics)

- **`RT-NUM-TRUNC-BINARY`** (82 hits): A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold
- **`RT-NUM-ZONED-OVERPUNCH`** (152 hits): A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / -

## Per-Program Call-Site Analysis: `LGICUS01`

- **Source:** `genapp-lgicus01-generated/port/service/Lgicdb01Service.java`
- **Scanned `cobolrt` call sites:** 40 (10 safe to simplify, 30 keep `cobolrt`)

### Suggested Simplifications

| Line | Method | Category | Replacement | Evidence | Test to keep |
|---:|---|---|---|---|---|
| 478 | `in_LgstsqDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1164 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 495 | `in_Lgicdb01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1164 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 498 | `in_Lgicdb01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1164 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 646 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1164 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 647 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1164 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 763 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1164 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 765 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1164 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 771 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1164 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 868 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1164 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 870 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1164 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |

### Call Sites Keeping `cobolrt` Semantics

| Line | Method | Category | Evidence |
|---:|---|---|---|
| 496 | `in_Lgicdb01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=82, RT-NUM-ZONED-OVERPUNCH=152 |
| 497 | `in_Lgicdb01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=82, RT-NUM-ZONED-OVERPUNCH=152 |
| 648 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=82 |
| 650 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=82 |
| 651 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=82 |
| 687 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=82 |
| 767 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=82, RT-NUM-ZONED-OVERPUNCH=152 |
| 780 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=82, RT-NUM-ZONED-OVERPUNCH=152 |
| 782 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=82 |
| 788 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=82, RT-NUM-ZONED-OVERPUNCH=152 |
| 791 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=82 |
| 795 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=82, RT-NUM-ZONED-OVERPUNCH=152 |
| 802 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=82, RT-NUM-ZONED-OVERPUNCH=152 |
| 804 | `p0` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=152 |
| 837 | `p3` | `move` | fired: RT-NUM-TRUNC-BINARY=82, RT-NUM-ZONED-OVERPUNCH=152 |
| 840 | `p3` | `move` | fired: RT-NUM-TRUNC-BINARY=82, RT-NUM-ZONED-OVERPUNCH=152 |
| 843 | `p3` | `move` | fired: RT-NUM-TRUNC-BINARY=82, RT-NUM-ZONED-OVERPUNCH=152 |
| 846 | `p3` | `move` | fired: RT-NUM-TRUNC-BINARY=82, RT-NUM-ZONED-OVERPUNCH=152 |
| 861 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=82 |
| 863 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=82 |
| 865 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=152 |
| 866 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=152 |
| 882 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=82 |
| 883 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=82 |
| 893 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=152 |
| 905 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=82 |
| 906 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=82 |
| 913 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=152 |
| 925 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=82 |
| 926 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=82 |
