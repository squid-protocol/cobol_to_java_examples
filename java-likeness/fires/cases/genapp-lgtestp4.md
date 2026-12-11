# cobolrt Rule Evidence & Exit-Route Report — LGTESTP4

**Format:** `cobolrt-exit-route/1`  
**Evidence summary:** uses 8 rules; 4 DIFFERS, 4 MATCHED; differs: RT-CBL-MOVE-NONDIGIT, RT-CBL-MOVE-SAME-ZONED-SHAPE, RT-NUM-BINARY-BYTE-ORDER, RT-NUM-NONDIGIT-GET-SIGN

## Exercised Rules (#4713)

| Rule ID | Hits | Status | Calibration | Title |
|---|---:|---|---|---|
| `RT-CBL-COMPARE-FIGURATIVE` | 82 | MATCHED | uncalibrated | An item against a figurative constant: the constant's character repeated to the item's length (ZERO against a numeric item: by value) |
| `RT-CBL-MOVE-NONDIGIT` | 48 | DIFFERS | uncalibrated | A zoned sender holding a non-digit MOVEd to a zoned, packed or numeric-edited receiver: the oracle's byte rules (Zoned) |
| `RT-CBL-MOVE-SAME-ZONED-SHAPE` | 2 | DIFFERS | uncalibrated | A MOVE between zoned items of one shape (digits, scale, sign, sign position, size) copies the bytes: a non-digit travels as it is, no sign rewrite |
| `RT-NUM-BINARY-BYTE-ORDER` | 5154 | DIFFERS | uncalibrated | A COMP / COMP-4 / BINARY item is big-endian two's complement; a COMP-5 item is in the oracle's native (little-endian) order by default, z/OS's big-endian order under the per-run switch (#7646) |
| `RT-NUM-NONDIGIT-GET-SIGN` | 48 | DIFFERS | uncalibrated | libcob's GET_SIGN / PUT_SIGN on a signed zoned item: the sign byte read as a digit and a sign, and written back as an overpunch after a MOVE from it or an arithmetic read |
| `RT-NUM-PACKED-SIGN` | 510 | MATCHED | uncalibrated | A packed item: two digits a byte, the last nibble the sign (D and B negative), written C / D signed and F unsigned |
| `RT-NUM-TRUNC-BINARY` | 150 | MATCHED | uncalibrated | A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold |
| `RT-NUM-ZONED-OVERPUNCH` | 42 | MATCHED | uncalibrated | A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / - |

## Safe Plain-Java Simplifications (#4716 — 0 quirk hits)

- **`RT-NUM-NONDIGIT-ARITHMETIC`**: Use plain BigDecimal/long arithmetic instead of Zoned.operand non-digit emulation. *(Guard: Keep a boundary digit-validation test on arithmetic inputs.)*
- **`RT-NUM-NONDIGIT-COMPARE`**: Use plain BigDecimal.compareTo / Long.compare instead of Zoned.compareValue. *(Guard: Keep a boundary digit-validation test on compared fields.)*
- **`RT-CBL-ZERO-DIVISOR-NAN`**: Replace Cobol.divide NaN propagation with standard Java BigDecimal.divide + explicit zero check. *(Guard: Add a unit test confirming divisors are non-zero (or handled by ON SIZE ERROR).)*
- **`RT-CBL-OSVS-INTERMEDIATE-ALIGN`**: Drop Cobol.align intermediate truncation and use standard BigDecimal expression evaluation. *(Guard: Verify intermediate scales do not rely on OS/VS alignment truncation.)*

## Quirks That Fired (Keep cobolrt semantics)

- **`RT-NUM-TRUNC-BINARY`** (150 hits): A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold
- **`RT-NUM-NONDIGIT-GET-SIGN`** (48 hits): libcob's GET_SIGN / PUT_SIGN on a signed zoned item: the sign byte read as a digit and a sign, and written back as an overpunch after a MOVE from it or an arithmetic read
- **`RT-CBL-MOVE-NONDIGIT`** (48 hits): A zoned sender holding a non-digit MOVEd to a zoned, packed or numeric-edited receiver: the oracle's byte rules (Zoned)
- **`RT-NUM-ZONED-OVERPUNCH`** (42 hits): A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / -
- **`RT-CBL-COMPARE-FIGURATIVE`** (82 hits): An item against a figurative constant: the constant's character repeated to the item's length (ZERO against a numeric item: by value)

## Per-Program Call-Site Analysis: `LGTESTP4`

- **Source:** `genapp-lgtestp4/port/service/Lgtestp4Service.java`
- **Scanned `cobolrt` call sites:** 124 (47 safe to simplify, 77 keep `cobolrt`)

### Suggested Simplifications

| Line | Method | Category | Replacement | Evidence | Test to keep |
|---:|---|---|---|---|---|
| 359 | `in_Lgipol01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6036 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 362 | `in_Lgipol01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6036 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 382 | `in_Lgapol01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6036 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 385 | `in_Lgapol01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6036 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 405 | `in_Lgdpol01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6036 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 408 | `in_Lgdpol01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6036 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 428 | `in_Lgtestp4CommArea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6036 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 431 | `in_Lgtestp4CommArea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6036 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 490 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6036 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 491 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6036 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 681 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6036 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 683 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6036 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 856 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6036 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 865 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6036 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 872 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6036 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 879 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6036 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 881 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6036 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 913 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6036 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 915 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6036 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 917 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6036 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 919 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6036 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 921 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6036 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 923 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6036 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 925 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6036 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 927 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6036 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 947 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6036 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1008 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6036 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1012 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6036 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1014 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6036 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1016 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6036 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1018 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6036 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1020 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6036 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1022 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6036 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1024 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6036 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1026 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6036 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1046 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6036 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1083 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6036 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1085 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6036 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1146 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6036 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1217 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6036 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1219 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6036 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1280 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6036 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1514 | `p5` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6036 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1519 | `p5` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6036 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1529 | `p6` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6036 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1538 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6036 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1547 | `p8` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6036 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |

### Call Sites Keeping `cobolrt` Semantics

| Line | Method | Category | Evidence |
|---:|---|---|---|
| 360 | `in_Lgipol01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=150, RT-NUM-ZONED-OVERPUNCH=42 |
| 361 | `in_Lgipol01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=150, RT-NUM-ZONED-OVERPUNCH=42 |
| 383 | `in_Lgapol01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=150, RT-NUM-ZONED-OVERPUNCH=42 |
| 384 | `in_Lgapol01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=150, RT-NUM-ZONED-OVERPUNCH=42 |
| 406 | `in_Lgdpol01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=150, RT-NUM-ZONED-OVERPUNCH=42 |
| 407 | `in_Lgdpol01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=150, RT-NUM-ZONED-OVERPUNCH=42 |
| 429 | `in_Lgtestp4CommArea` | `move` | fired: RT-NUM-TRUNC-BINARY=150, RT-NUM-ZONED-OVERPUNCH=42 |
| 430 | `in_Lgtestp4CommArea` | `move` | fired: RT-NUM-TRUNC-BINARY=150, RT-NUM-ZONED-OVERPUNCH=42 |
| 492 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=150 |
| 494 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=150 |
| 495 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=150 |
| 519 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=150 |
| 752 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=150 |
| 753 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=150 |
| 843 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=150 |
| 844 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=150 |
| 852 | `p1` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=82 |
| 854 | `p1` | `figurative_compare` | fired: RT-CBL-COMPARE-FIGURATIVE=82 |
| 858 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=150, RT-NUM-ZONED-OVERPUNCH=42 |
| 860 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=150, RT-NUM-ZONED-OVERPUNCH=42 |
| 863 | `p1` | `figurative_compare` | fired: RT-CBL-COMPARE-FIGURATIVE=82 |
| 867 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=150, RT-NUM-ZONED-OVERPUNCH=42 |
| 870 | `p1` | `figurative_compare` | fired: RT-CBL-COMPARE-FIGURATIVE=82 |
| 874 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=150, RT-NUM-ZONED-OVERPUNCH=42 |
| 877 | `p1` | `figurative_compare` | fired: RT-CBL-COMPARE-FIGURATIVE=82 |
| 897 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=150 |
| 898 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=150 |
| 909 | `p1` | `move` | fired: RT-CBL-MOVE-NONDIGIT=48, RT-NUM-ZONED-OVERPUNCH=42 |
| 911 | `p1` | `move` | fired: RT-CBL-MOVE-NONDIGIT=48, RT-NUM-ZONED-OVERPUNCH=42 |
| 929 | `p1` | `move` | fired: RT-CBL-MOVE-NONDIGIT=48, RT-NUM-ZONED-OVERPUNCH=42 |
| 931 | `p1` | `move` | fired: RT-CBL-MOVE-NONDIGIT=48, RT-NUM-ZONED-OVERPUNCH=42 |
| 933 | `p1` | `move` | fired: RT-CBL-MOVE-NONDIGIT=48, RT-NUM-ZONED-OVERPUNCH=42 |
| 935 | `p1` | `move` | fired: RT-CBL-MOVE-NONDIGIT=48, RT-NUM-ZONED-OVERPUNCH=42 |
| 937 | `p1` | `move` | fired: RT-CBL-MOVE-NONDIGIT=48, RT-NUM-ZONED-OVERPUNCH=42 |
| 939 | `p1` | `move` | fired: RT-CBL-MOVE-NONDIGIT=48, RT-NUM-ZONED-OVERPUNCH=42 |
| 941 | `p1` | `move` | fired: RT-CBL-MOVE-NONDIGIT=48, RT-NUM-ZONED-OVERPUNCH=42 |
| 943 | `p1` | `move` | fired: RT-CBL-MOVE-NONDIGIT=48, RT-NUM-ZONED-OVERPUNCH=42 |
| 945 | `p1` | `move` | fired: RT-CBL-MOVE-NONDIGIT=48, RT-NUM-ZONED-OVERPUNCH=42 |
| 998 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=150 |
| 999 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=150 |
| 1006 | `p1` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=82 |
| 1010 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=150, RT-NUM-ZONED-OVERPUNCH=42 |
| 1028 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=150, RT-NUM-ZONED-OVERPUNCH=42 |
| 1030 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=150, RT-NUM-ZONED-OVERPUNCH=42 |
| 1032 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=150, RT-NUM-ZONED-OVERPUNCH=42 |
| 1034 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=150, RT-NUM-ZONED-OVERPUNCH=42 |
| 1036 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=150, RT-NUM-ZONED-OVERPUNCH=42 |
| 1038 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=150, RT-NUM-ZONED-OVERPUNCH=42 |
| 1040 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=150, RT-NUM-ZONED-OVERPUNCH=42 |
| 1042 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=150, RT-NUM-ZONED-OVERPUNCH=42 |
| 1044 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=150, RT-NUM-ZONED-OVERPUNCH=42 |
| 1058 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=150 |
| 1059 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=150 |
| 1069 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=150 |
| 1070 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=150 |
| 1079 | `p1` | `move` | fired: RT-CBL-MOVE-NONDIGIT=48, RT-NUM-ZONED-OVERPUNCH=42 |
| 1081 | `p1` | `move` | fired: RT-CBL-MOVE-NONDIGIT=48, RT-NUM-ZONED-OVERPUNCH=42 |
| 1136 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=150 |
| 1137 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=150 |
| 1144 | `p1` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=82 |
| 1148 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=150, RT-NUM-ZONED-OVERPUNCH=42 |
| 1150 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=150, RT-NUM-ZONED-OVERPUNCH=42 |
| 1162 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=150 |
| 1163 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=150 |
| 1173 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=150 |
| 1174 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=150 |
| 1270 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=150 |
| 1271 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=150 |
| 1282 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=150 |
| 1333 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=150 |
| 1334 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=150 |
| 1364 | `p3` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=150 |
| 1365 | `p3` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=150 |
| 1496 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=150 |
| 1497 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=150 |
| 1605 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=150 |
| 1606 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=150 |
