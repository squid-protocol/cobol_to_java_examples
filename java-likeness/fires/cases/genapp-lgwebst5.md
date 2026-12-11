# cobolrt Rule Evidence & Exit-Route Report — LGWEBST5

**Format:** `cobolrt-exit-route/1`  
**Evidence summary:** uses 3 rules; 1 DIFFERS, 2 MATCHED; differs: RT-NUM-BINARY-BYTE-ORDER

## Exercised Rules (#4713)

| Rule ID | Hits | Status | Calibration | Title |
|---|---:|---|---|---|
| `RT-NUM-BINARY-BYTE-ORDER` | 6408 | DIFFERS | uncalibrated | A COMP / COMP-4 / BINARY item is big-endian two's complement; a COMP-5 item is in the oracle's native (little-endian) order by default, z/OS's big-endian order under the per-run switch (#7646) |
| `RT-NUM-PACKED-SIGN` | 24 | MATCHED | uncalibrated | A packed item: two digits a byte, the last nibble the sign (D and B negative), written C / D signed and F unsigned |
| `RT-NUM-TRUNC-BINARY` | 8 | MATCHED | uncalibrated | A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold |

## Safe Plain-Java Simplifications (#4716 — 0 quirk hits)

- **`RT-NUM-NONDIGIT-GET-SIGN`**: Lift zoned numeric fields to plain Java long/BigDecimal without Zoned byte-level sign repair. *(Guard: Validate incoming record fields contain only ASCII/EBCDIC digits at boundary ingest.)*
- **`RT-NUM-NONDIGIT-ARITHMETIC`**: Use plain BigDecimal/long arithmetic instead of Zoned.operand non-digit emulation. *(Guard: Keep a boundary digit-validation test on arithmetic inputs.)*
- **`RT-NUM-NONDIGIT-COMPARE`**: Use plain BigDecimal.compareTo / Long.compare instead of Zoned.compareValue. *(Guard: Keep a boundary digit-validation test on compared fields.)*
- **`RT-CBL-MOVE-NONDIGIT`**: Replace Cobol.move on zoned items with typed Java field/DTO assignment. *(Guard: Verify no spaces/letters are moved into numeric receivers.)*
- **`RT-NUM-ZONED-OVERPUNCH`**: Use standard signed decimal parsing instead of EBCDIC/ASCII overpunch ({A-I/}J-R) decoding. *(Guard: Assert external inputs use standard +/- or unsigned digits.)*
- **`RT-CBL-ZERO-DIVISOR-NAN`**: Replace Cobol.divide NaN propagation with standard Java BigDecimal.divide + explicit zero check. *(Guard: Add a unit test confirming divisors are non-zero (or handled by ON SIZE ERROR).)*
- **`RT-CBL-OSVS-INTERMEDIATE-ALIGN`**: Drop Cobol.align intermediate truncation and use standard BigDecimal expression evaluation. *(Guard: Verify intermediate scales do not rely on OS/VS alignment truncation.)*
- **`RT-CBL-COMPARE-FIGURATIVE`**: Replace Cobol.compare / Cobol.compareFigurative with plain Java String.equals / String.compareTo. *(Guard: Add a unit test asserting compared alphanumeric fields contain no LOW-VALUES (0x00) or HIGH-VALUES (0xFF).)*

## Quirks That Fired (Keep cobolrt semantics)

- **`RT-NUM-TRUNC-BINARY`** (8 hits): A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold

## Per-Program Call-Site Analysis: `LGWEBST5`

- **Source:** `genapp-lgwebst5/port/service/Lgwebst5Service.java`
- **Scanned `cobolrt` call sites:** 341 (16 safe to simplify, 325 keep `cobolrt`)

### Suggested Simplifications

| Line | Method | Category | Replacement | Evidence | Test to keep |
|---:|---|---|---|---|---|
| 487 | `in_Lgwebst5Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6440 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 701 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6440 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 702 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6440 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 811 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6440 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 813 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6440 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 819 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6440 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 823 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across RT-CBL-MOVE-NONDIGIT, RT-NUM-ZONED-OVERPUNCH (6440 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 824 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across RT-CBL-MOVE-NONDIGIT, RT-NUM-ZONED-OVERPUNCH (6440 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1584 | `p2` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6440 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1592 | `p2` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6440 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1605 | `p2` | `intermediate_align` | Plain Java BigDecimal expression without OS/VS intermediate alignment truncation. | 0 quirk hits across RT-CBL-OSVS-INTERMEDIATE-ALIGN (6440 total telemetry hits) | Assert intermediate arithmetic results match BigDecimal without OS/VS truncation. |
| 1614 | `p2` | `intermediate_align` | Plain Java BigDecimal expression without OS/VS intermediate alignment truncation. | 0 quirk hits across RT-CBL-OSVS-INTERMEDIATE-ALIGN (6440 total telemetry hits) | Assert intermediate arithmetic results match BigDecimal without OS/VS truncation. |
| 1620 | `p2` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across RT-CBL-MOVE-NONDIGIT, RT-NUM-ZONED-OVERPUNCH (6440 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1653 | `p3` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across RT-CBL-MOVE-NONDIGIT, RT-NUM-ZONED-OVERPUNCH (6440 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1660 | `p3` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across RT-CBL-MOVE-NONDIGIT, RT-NUM-ZONED-OVERPUNCH (6440 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1670 | `p3` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across RT-CBL-MOVE-NONDIGIT, RT-NUM-ZONED-OVERPUNCH (6440 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |

### Call Sites Keeping `cobolrt` Semantics

| Line | Method | Category | Evidence |
|---:|---|---|---|
| 488 | `in_Lgwebst5Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 703 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 705 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 706 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 738 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 815 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 817 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 821 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 830 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 832 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 833 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 834 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 836 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 842 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 848 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 850 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 851 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 852 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 854 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 856 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 858 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 864 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 870 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 872 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 873 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 874 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 876 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 878 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 880 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 884 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 886 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 887 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 888 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 891 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 893 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 895 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 901 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 907 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 909 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 910 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 911 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 914 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 916 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 918 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 922 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 924 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 925 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 926 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 929 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 931 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 934 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 940 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 946 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 948 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 949 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 950 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 953 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 955 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 957 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 961 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 963 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 964 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 965 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 968 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 970 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 973 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 979 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 985 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 987 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 988 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 989 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 992 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 994 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 996 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1000 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1002 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1003 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1004 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1007 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1009 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1011 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1017 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1023 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1025 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1026 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1027 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1030 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1032 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1034 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1038 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1040 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1041 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1042 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1045 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1047 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1049 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1055 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1061 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1063 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1064 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1065 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1068 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1070 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1072 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1076 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1078 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1079 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1080 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1083 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1085 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1088 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1094 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1100 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1102 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1103 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1104 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1107 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1109 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1111 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1115 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1117 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1118 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1119 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1122 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1124 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1127 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1133 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1139 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1141 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1142 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1143 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1146 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1148 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1150 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1154 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1156 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1157 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1158 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1161 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1163 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1166 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1172 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1178 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1180 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1181 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1182 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1185 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1187 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1189 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1193 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1195 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1196 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1197 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1200 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1202 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1205 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1211 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1217 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1219 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1220 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1221 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1224 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1226 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1228 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1232 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1234 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1235 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1236 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1239 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1241 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1244 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1250 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1256 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1258 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1259 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1260 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1263 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1265 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1267 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1271 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1273 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1274 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1275 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1278 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1280 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1283 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1289 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1295 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1297 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1298 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1299 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1302 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1304 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1306 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1310 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1312 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1313 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1314 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1317 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1319 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1322 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1328 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1334 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1336 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1337 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1338 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1341 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1343 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1345 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1349 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1351 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1352 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1353 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1356 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1358 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1361 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1367 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1373 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1375 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1376 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1377 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1380 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1382 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1384 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1388 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1390 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1391 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1392 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1395 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1397 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1400 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1406 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1412 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1414 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1415 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1416 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1419 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1421 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1423 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1427 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1429 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1430 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1431 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1434 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1436 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1439 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1445 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1451 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1453 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1454 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1455 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1458 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1460 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1462 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1466 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1468 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1469 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1470 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1473 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1475 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1478 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1484 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1490 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1492 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1493 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1494 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1497 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1499 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1501 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1505 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1507 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1508 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1509 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1511 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1513 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1515 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1517 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1519 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1521 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1525 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1531 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1537 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1543 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1549 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1578 | `p2` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1579 | `p2` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1580 | `p2` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1588 | `p2` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1589 | `p2` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1590 | `p2` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1595 | `p2` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1596 | `p2` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1597 | `p2` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1599 | `p2` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1601 | `p2` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1603 | `p2` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1606 | `p2` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1608 | `p2` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1610 | `p2` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1612 | `p2` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1615 | `p2` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1618 | `p2` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1625 | `p2` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1626 | `p2` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1627 | `p2` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1630 | `p2` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1631 | `p2` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1632 | `p2` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1642 | `p3` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1643 | `p3` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1644 | `p3` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1646 | `p3` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1649 | `p3` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1650 | `p3` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1651 | `p3` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1656 | `p3` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1657 | `p3` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1658 | `p3` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1663 | `p3` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1664 | `p3` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1665 | `p3` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1668 | `p3` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1673 | `p3` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1674 | `p3` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1675 | `p3` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
