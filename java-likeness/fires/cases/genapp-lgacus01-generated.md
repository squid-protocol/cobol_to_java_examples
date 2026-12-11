# cobolrt Rule Evidence & Exit-Route Report — LGACUS01

**Format:** `cobolrt-exit-route/1`  
**Evidence summary:** uses 4 rules; 1 DIFFERS, 3 MATCHED; differs: RT-NUM-BINARY-BYTE-ORDER

## Exercised Rules (#4713)

| Rule ID | Hits | Status | Calibration | Title |
|---|---:|---|---|---|
| `RT-NUM-BINARY-BYTE-ORDER` | 2186 | DIFFERS | uncalibrated | A COMP / COMP-4 / BINARY item is big-endian two's complement; a COMP-5 item is in the oracle's native (little-endian) order by default, z/OS's big-endian order under the per-run switch (#7646) |
| `RT-NUM-PACKED-SIGN` | 582 | MATCHED | uncalibrated | A packed item: two digits a byte, the last nibble the sign (D and B negative), written C / D signed and F unsigned |
| `RT-NUM-TRUNC-BINARY` | 142 | MATCHED | uncalibrated | A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold |
| `RT-NUM-ZONED-OVERPUNCH` | 184 | MATCHED | uncalibrated | A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / - |

## Safe Plain-Java Simplifications (#4716 — 0 quirk hits)

- **`RT-NUM-NONDIGIT-GET-SIGN`**: Lift zoned numeric fields to plain Java long/BigDecimal without Zoned byte-level sign repair. *(Guard: Validate incoming record fields contain only ASCII/EBCDIC digits at boundary ingest.)*
- **`RT-NUM-NONDIGIT-ARITHMETIC`**: Use plain BigDecimal/long arithmetic instead of Zoned.operand non-digit emulation. *(Guard: Keep a boundary digit-validation test on arithmetic inputs.)*
- **`RT-NUM-NONDIGIT-COMPARE`**: Use plain BigDecimal.compareTo / Long.compare instead of Zoned.compareValue. *(Guard: Keep a boundary digit-validation test on compared fields.)*
- **`RT-CBL-MOVE-NONDIGIT`**: Replace Cobol.move on zoned items with typed Java field/DTO assignment. *(Guard: Verify no spaces/letters are moved into numeric receivers.)*
- **`RT-CBL-ZERO-DIVISOR-NAN`**: Replace Cobol.divide NaN propagation with standard Java BigDecimal.divide + explicit zero check. *(Guard: Add a unit test confirming divisors are non-zero (or handled by ON SIZE ERROR).)*
- **`RT-CBL-OSVS-INTERMEDIATE-ALIGN`**: Drop Cobol.align intermediate truncation and use standard BigDecimal expression evaluation. *(Guard: Verify intermediate scales do not rely on OS/VS alignment truncation.)*
- **`RT-CBL-COMPARE-FIGURATIVE`**: Replace Cobol.compare / Cobol.compareFigurative with plain Java String.equals / String.compareTo. *(Guard: Add a unit test asserting compared alphanumeric fields contain no LOW-VALUES (0x00) or HIGH-VALUES (0xFF).)*

## Quirks That Fired (Keep cobolrt semantics)

- **`RT-NUM-TRUNC-BINARY`** (142 hits): A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold
- **`RT-NUM-ZONED-OVERPUNCH`** (184 hits): A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / -

## Per-Program Call-Site Analysis: `LGACUS01`

- **Source:** `genapp-lgacus01-generated/port/service/Lgacdb01Service.java`
- **Scanned `cobolrt` call sites:** 63 (22 safe to simplify, 41 keep `cobolrt`)

### Suggested Simplifications

| Line | Method | Category | Replacement | Evidence | Test to keep |
|---:|---|---|---|---|---|
| 604 | `in_Lgacvs01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3094 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 607 | `in_Lgacvs01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3094 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 627 | `in_Lgacdb02Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3094 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 630 | `in_Lgacdb02Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3094 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 631 | `in_Lgacdb02Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3094 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 632 | `in_Lgacdb02Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3094 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 633 | `in_Lgacdb02Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3094 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 656 | `in_LgstsqDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3094 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 673 | `in_Lgacdb01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3094 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 676 | `in_Lgacdb01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3094 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 838 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3094 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 839 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3094 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 959 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3094 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 961 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3094 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 969 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3094 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1022 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3094 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1024 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3094 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1026 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3094 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1028 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3094 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1086 | `p3` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3094 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1160 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3094 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1162 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3094 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |

### Call Sites Keeping `cobolrt` Semantics

| Line | Method | Category | Evidence |
|---:|---|---|---|
| 605 | `in_Lgacvs01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=142, RT-NUM-ZONED-OVERPUNCH=184 |
| 606 | `in_Lgacvs01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=142, RT-NUM-ZONED-OVERPUNCH=184 |
| 628 | `in_Lgacdb02Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=142, RT-NUM-ZONED-OVERPUNCH=184 |
| 629 | `in_Lgacdb02Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=142, RT-NUM-ZONED-OVERPUNCH=184 |
| 674 | `in_Lgacdb01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=142, RT-NUM-ZONED-OVERPUNCH=184 |
| 675 | `in_Lgacdb01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=142, RT-NUM-ZONED-OVERPUNCH=184 |
| 840 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=142 |
| 842 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=142 |
| 843 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=142 |
| 883 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=142 |
| 963 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=142, RT-NUM-ZONED-OVERPUNCH=184 |
| 978 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=142, RT-NUM-ZONED-OVERPUNCH=184 |
| 980 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=142 |
| 985 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=142 |
| 988 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=142 |
| 992 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=142, RT-NUM-ZONED-OVERPUNCH=184 |
| 1013 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=142 |
| 1014 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=142 |
| 1020 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=142, RT-NUM-ZONED-OVERPUNCH=184 |
| 1040 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=142 |
| 1041 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=142 |
| 1065 | `p2` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=142 |
| 1067 | `p2` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=142 |
| 1068 | `p2` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=142 |
| 1069 | `p2` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=142 |
| 1078 | `p2` | `move` | fired: RT-NUM-TRUNC-BINARY=142, RT-NUM-ZONED-OVERPUNCH=184 |
| 1105 | `p3` | `move` | fired: RT-NUM-TRUNC-BINARY=142, RT-NUM-ZONED-OVERPUNCH=184 |
| 1129 | `p3` | `move` | fired: RT-NUM-TRUNC-BINARY=142, RT-NUM-ZONED-OVERPUNCH=184 |
| 1145 | `p3` | `move` | fired: RT-NUM-TRUNC-BINARY=142, RT-NUM-ZONED-OVERPUNCH=184 |
| 1153 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=142 |
| 1155 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=142 |
| 1157 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=184 |
| 1158 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=184 |
| 1174 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=142 |
| 1175 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=142 |
| 1185 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=184 |
| 1197 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=142 |
| 1198 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=142 |
| 1205 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=184 |
| 1217 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=142 |
| 1218 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=142 |
