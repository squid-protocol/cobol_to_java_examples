# cobolrt Rule Evidence & Exit-Route Report — XFRFUN

**Format:** `cobolrt-exit-route/1`  
**Evidence summary:** uses 5 rules; 2 DIFFERS, 3 MATCHED; differs: RT-CBL-MOVE-SAME-ZONED-SHAPE, RT-NUM-BINARY-BYTE-ORDER

## Exercised Rules (#4713)

| Rule ID | Hits | Status | Calibration | Title |
|---|---:|---|---|---|
| `RT-CBL-MOVE-SAME-ZONED-SHAPE` | 828 | DIFFERS | uncalibrated | A MOVE between zoned items of one shape (digits, scale, sign, sign position, size) copies the bytes: a non-digit travels as it is, no sign rewrite |
| `RT-NUM-BINARY-BYTE-ORDER` | 1888 | DIFFERS | uncalibrated | A COMP / COMP-4 / BINARY item is big-endian two's complement; a COMP-5 item is in the oracle's native (little-endian) order by default, z/OS's big-endian order under the per-run switch (#7646) |
| `RT-NUM-PACKED-SIGN` | 2798 | MATCHED | uncalibrated | A packed item: two digits a byte, the last nibble the sign (D and B negative), written C / D signed and F unsigned |
| `RT-NUM-TRUNC-BINARY` | 8 | MATCHED | uncalibrated | A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold |
| `RT-NUM-ZONED-OVERPUNCH` | 656 | MATCHED | uncalibrated | A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / - |

## Safe Plain-Java Simplifications (#4716 — 0 quirk hits)

- **`RT-NUM-NONDIGIT-GET-SIGN`**: Lift zoned numeric fields to plain Java long/BigDecimal without Zoned byte-level sign repair. *(Guard: Validate incoming record fields contain only ASCII/EBCDIC digits at boundary ingest.)*
- **`RT-NUM-NONDIGIT-ARITHMETIC`**: Use plain BigDecimal/long arithmetic instead of Zoned.operand non-digit emulation. *(Guard: Keep a boundary digit-validation test on arithmetic inputs.)*
- **`RT-NUM-NONDIGIT-COMPARE`**: Use plain BigDecimal.compareTo / Long.compare instead of Zoned.compareValue. *(Guard: Keep a boundary digit-validation test on compared fields.)*
- **`RT-CBL-MOVE-NONDIGIT`**: Replace Cobol.move on zoned items with typed Java field/DTO assignment. *(Guard: Verify no spaces/letters are moved into numeric receivers.)*
- **`RT-CBL-ZERO-DIVISOR-NAN`**: Replace Cobol.divide NaN propagation with standard Java BigDecimal.divide + explicit zero check. *(Guard: Add a unit test confirming divisors are non-zero (or handled by ON SIZE ERROR).)*
- **`RT-CBL-OSVS-INTERMEDIATE-ALIGN`**: Drop Cobol.align intermediate truncation and use standard BigDecimal expression evaluation. *(Guard: Verify intermediate scales do not rely on OS/VS alignment truncation.)*
- **`RT-CBL-COMPARE-FIGURATIVE`**: Replace Cobol.compare / Cobol.compareFigurative with plain Java String.equals / String.compareTo. *(Guard: Add a unit test asserting compared alphanumeric fields contain no LOW-VALUES (0x00) or HIGH-VALUES (0xFF).)*

## Quirks That Fired (Keep cobolrt semantics)

- **`RT-NUM-TRUNC-BINARY`** (8 hits): A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold
- **`RT-NUM-ZONED-OVERPUNCH`** (656 hits): A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / -

## Per-Program Call-Site Analysis: `XFRFUN`

- **Source:** `cbsa-xfrfun/port/service/XfrfunService.java`
- **Scanned `cobolrt` call sites:** 276 (88 safe to simplify, 188 keep `cobolrt`)

### Suggested Simplifications

| Line | Method | Category | Replacement | Evidence | Test to keep |
|---:|---|---|---|---|---|
| 482 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 483 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 484 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 485 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 486 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 487 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 491 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 528 | `in_XfrfunDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 529 | `in_XfrfunDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 682 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 683 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 855 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 857 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 859 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 870 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 872 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 898 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 923 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 927 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 933 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 973 | `p4` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (6178 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 981 | `p4` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (6178 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 983 | `p4` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (6178 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 1015 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1019 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1025 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1069 | `p4` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (6178 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 1111 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1115 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1121 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1161 | `p4` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (6178 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 1169 | `p4` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (6178 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 1171 | `p4` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (6178 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 1194 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1198 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1204 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1266 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1270 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1276 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1313 | `p4` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (6178 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 1336 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1340 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1346 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1408 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1412 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1418 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1457 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1498 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1502 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1505 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1542 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1544 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1555 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1574 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1611 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1617 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1653 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1657 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1663 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1698 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1745 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1749 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1755 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1826 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1830 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1836 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1947 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1951 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1957 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2029 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2033 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2039 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2076 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2126 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2141 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2143 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2151 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2157 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2200 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2204 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2210 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2320 | `p25` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (6178 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 2329 | `p25` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (6178 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 2365 | `p25` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2369 | `p25` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2375 | `p25` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2407 | `p25` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2409 | `p25` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (6178 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |

### Call Sites Keeping `cobolrt` Semantics

| Line | Method | Category | Evidence |
|---:|---|---|---|
| 480 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 481 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 488 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 489 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 490 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 519 | `in_XfrfunDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 520 | `in_XfrfunDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 521 | `in_XfrfunDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 522 | `in_XfrfunDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 523 | `in_XfrfunDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 524 | `in_XfrfunDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 525 | `in_XfrfunDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 526 | `in_XfrfunDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 527 | `in_XfrfunDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 684 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 686 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 687 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 723 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 861 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 863 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 864 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 866 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 915 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 917 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 921 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 931 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 951 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 952 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 967 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 969 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 975 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 977 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 987 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 988 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 989 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 990 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1007 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 1009 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 1013 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 1023 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1043 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1044 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1073 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1074 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1075 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1076 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1103 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 1105 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 1109 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 1119 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1139 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1140 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1155 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 1157 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 1163 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 1165 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 1186 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 1188 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 1192 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 1202 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1222 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1223 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1238 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1239 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1240 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1241 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1258 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 1260 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 1264 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 1274 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1294 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1295 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1328 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 1330 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 1334 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 1344 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1364 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1365 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1380 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1381 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1382 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1383 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1400 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 1402 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 1406 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 1416 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1436 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1437 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1476 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 1478 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 1480 | `p7` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=656 |
| 1482 | `p7` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=656 |
| 1514 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1517 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1551 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 1553 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 1589 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 1591 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 1593 | `p10` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=656 |
| 1595 | `p10` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=656 |
| 1619 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 1625 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1626 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1627 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1628 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1645 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 1647 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 1651 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 1661 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1681 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1682 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1700 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 1711 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1717 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1718 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1719 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1720 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1737 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 1739 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 1743 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 1753 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1773 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1774 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1789 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1790 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1818 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 1820 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 1824 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 1834 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1857 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1858 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1872 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1875 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1900 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 1913 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1919 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1920 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1921 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1922 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1939 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 1941 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 1945 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 1955 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1975 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1976 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1991 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 1992 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 2021 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 2023 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 2027 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 2037 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 2060 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 2061 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 2072 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 2074 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 2128 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=656 |
| 2130 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=656 |
| 2132 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 2134 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=656 |
| 2136 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 2138 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=656 |
| 2139 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=656 |
| 2147 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=656 |
| 2149 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 2153 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 2155 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 2177 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 2192 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 2194 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 2198 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 2208 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 2214 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 2228 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 2229 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 2322 | `p25` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 2337 | `p25` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 2338 | `p25` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 2339 | `p25` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 2340 | `p25` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 2357 | `p25` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 2359 | `p25` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 2363 | `p25` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
| 2373 | `p25` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 2393 | `p25` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 2394 | `p25` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 2440 | `p28` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 2442 | `p28` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=656 |
| 2443 | `p28` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=656 |
