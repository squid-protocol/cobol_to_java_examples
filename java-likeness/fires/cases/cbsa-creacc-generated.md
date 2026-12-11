# cobolrt Rule Evidence & Exit-Route Report — CREACC

**Format:** `cobolrt-exit-route/1`  
**Evidence summary:** uses 5 rules; 2 DIFFERS, 3 MATCHED; differs: RT-CBL-MOVE-SAME-ZONED-SHAPE, RT-NUM-BINARY-BYTE-ORDER

## Exercised Rules (#4713)

| Rule ID | Hits | Status | Calibration | Title |
|---|---:|---|---|---|
| `RT-CBL-MOVE-SAME-ZONED-SHAPE` | 1186 | DIFFERS | uncalibrated | A MOVE between zoned items of one shape (digits, scale, sign, sign position, size) copies the bytes: a non-digit travels as it is, no sign rewrite |
| `RT-NUM-BINARY-BYTE-ORDER` | 11436 | DIFFERS | uncalibrated | A COMP / COMP-4 / BINARY item is big-endian two's complement; a COMP-5 item is in the oracle's native (little-endian) order by default, z/OS's big-endian order under the per-run switch (#7646) |
| `RT-NUM-PACKED-SIGN` | 3360 | MATCHED | uncalibrated | A packed item: two digits a byte, the last nibble the sign (D and B negative), written C / D signed and F unsigned |
| `RT-NUM-TRUNC-BINARY` | 26 | MATCHED | uncalibrated | A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold |
| `RT-NUM-ZONED-OVERPUNCH` | 646 | MATCHED | uncalibrated | A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / - |

## Safe Plain-Java Simplifications (#4716 — 0 quirk hits)

- **`RT-NUM-NONDIGIT-GET-SIGN`**: Lift zoned numeric fields to plain Java long/BigDecimal without Zoned byte-level sign repair. *(Guard: Validate incoming record fields contain only ASCII/EBCDIC digits at boundary ingest.)*
- **`RT-NUM-NONDIGIT-ARITHMETIC`**: Use plain BigDecimal/long arithmetic instead of Zoned.operand non-digit emulation. *(Guard: Keep a boundary digit-validation test on arithmetic inputs.)*
- **`RT-NUM-NONDIGIT-COMPARE`**: Use plain BigDecimal.compareTo / Long.compare instead of Zoned.compareValue. *(Guard: Keep a boundary digit-validation test on compared fields.)*
- **`RT-CBL-MOVE-NONDIGIT`**: Replace Cobol.move on zoned items with typed Java field/DTO assignment. *(Guard: Verify no spaces/letters are moved into numeric receivers.)*
- **`RT-CBL-ZERO-DIVISOR-NAN`**: Replace Cobol.divide NaN propagation with standard Java BigDecimal.divide + explicit zero check. *(Guard: Add a unit test confirming divisors are non-zero (or handled by ON SIZE ERROR).)*
- **`RT-CBL-OSVS-INTERMEDIATE-ALIGN`**: Drop Cobol.align intermediate truncation and use standard BigDecimal expression evaluation. *(Guard: Verify intermediate scales do not rely on OS/VS alignment truncation.)*
- **`RT-CBL-COMPARE-FIGURATIVE`**: Replace Cobol.compare / Cobol.compareFigurative with plain Java String.equals / String.compareTo. *(Guard: Add a unit test asserting compared alphanumeric fields contain no LOW-VALUES (0x00) or HIGH-VALUES (0xFF).)*

## Quirks That Fired (Keep cobolrt semantics)

- **`RT-NUM-TRUNC-BINARY`** (26 hits): A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold
- **`RT-NUM-ZONED-OVERPUNCH`** (646 hits): A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / -

## Per-Program Call-Site Analysis: `CREACC`

- **Source:** `cbsa-creacc-generated/port/service/CreaccService.java`
- **Scanned `cobolrt` call sites:** 273 (84 safe to simplify, 189 keep `cobolrt`)

### Suggested Simplifications

| Line | Method | Category | Replacement | Evidence | Test to keep |
|---:|---|---|---|---|---|
| 423 | `in_InqcustDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 424 | `in_InqcustDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 426 | `in_InqcustDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 427 | `in_InqcustDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 435 | `in_InqcustDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 436 | `in_InqcustDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 470 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 471 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 472 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 473 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 474 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 475 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 479 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 509 | `in_InqacccuDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 510 | `in_InqacccuDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 511 | `in_InqacccuDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 513 | `in_InqacccuDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 514 | `in_InqacccuDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 515 | `in_InqacccuDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 517 | `in_InqacccuDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 558 | `in_CreaccDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 562 | `in_CreaccDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 570 | `in_CreaccDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 571 | `in_CreaccDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 730 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 731 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 952 | `p1` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (16654 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 954 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 956 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 967 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 969 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 971 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 976 | `p1` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (16654 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 980 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 982 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 989 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 991 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 998 | `p1` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (16654 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 1038 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1040 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1071 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1073 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1150 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1154 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1160 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1229 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1233 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1239 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1316 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1320 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1326 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1391 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1395 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1401 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1464 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1474 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1501 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1503 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1505 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1507 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1509 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1530 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1532 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1587 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1589 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1591 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1641 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1656 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1658 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1670 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1715 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1719 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1725 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1855 | `p28` | `divide` | Plain Java BigDecimal.divide(...) with an explicit zero-divisor check. | 0 quirk hits across RT-CBL-ZERO-DIVISOR-NAN, RT-CBL-OSVS-INTERMEDIATE-ALIGN (16654 total telemetry hits) | assertNotEquals(0, divisor.signum(), "divisor must be non-zero"); |
| 1861 | `p28` | `divide` | Plain Java BigDecimal.divide(...) with an explicit zero-divisor check. | 0 quirk hits across RT-CBL-ZERO-DIVISOR-NAN, RT-CBL-OSVS-INTERMEDIATE-ALIGN (16654 total telemetry hits) | assertNotEquals(0, divisor.signum(), "divisor must be non-zero"); |
| 1871 | `p28` | `divide` | Plain Java BigDecimal.divide(...) with an explicit zero-divisor check. | 0 quirk hits across RT-CBL-ZERO-DIVISOR-NAN, RT-CBL-OSVS-INTERMEDIATE-ALIGN (16654 total telemetry hits) | assertNotEquals(0, divisor.signum(), "divisor must be non-zero"); |
| 1903 | `p28` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1907 | `p28` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1913 | `p28` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1917 | `p28` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1938 | `p31` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE, RT-NUM-NONDIGIT-COMPARE (16654 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 1940 | `p31` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1943 | `p31` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1945 | `p31` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (16654 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |

### Call Sites Keeping `cobolrt` Semantics

| Line | Method | Category | Evidence |
|---:|---|---|---|
| 425 | `in_InqcustDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 428 | `in_InqcustDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 429 | `in_InqcustDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 430 | `in_InqcustDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 431 | `in_InqcustDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 432 | `in_InqcustDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 433 | `in_InqcustDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 434 | `in_InqcustDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 468 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=26 |
| 469 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 476 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 477 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 478 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 507 | `in_InqacccuDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=26 |
| 508 | `in_InqacccuDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 516 | `in_InqacccuDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 518 | `in_InqacccuDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 519 | `in_InqacccuDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 520 | `in_InqacccuDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 521 | `in_InqacccuDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 522 | `in_InqacccuDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 523 | `in_InqacccuDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 524 | `in_InqacccuDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 559 | `in_CreaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 560 | `in_CreaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 561 | `in_CreaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 563 | `in_CreaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 564 | `in_CreaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 565 | `in_CreaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 566 | `in_CreaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 567 | `in_CreaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 568 | `in_CreaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 569 | `in_CreaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 732 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 734 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 735 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 779 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 915 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 916 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 936 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 948 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 949 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 950 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 1028 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=646 |
| 1031 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 1032 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 1033 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 1034 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 1062 | `p7` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=646 |
| 1064 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 1065 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 1066 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 1067 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 1095 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=26 |
| 1127 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1142 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1144 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1148 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1158 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=26 |
| 1164 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1178 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 1179 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 1193 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 1194 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 1195 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 1196 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 1197 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 1206 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1221 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1223 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1227 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1237 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=26 |
| 1243 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1257 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 1258 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 1272 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1273 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1274 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1293 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1308 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1310 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1314 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1324 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=26 |
| 1330 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1344 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 1345 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 1359 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 1368 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1383 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1385 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1389 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1399 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=26 |
| 1405 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1419 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 1420 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 1466 | `p13` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=646 |
| 1468 | `p13` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=646 |
| 1470 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1472 | `p13` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=646 |
| 1476 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1478 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1480 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1482 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1488 | `p13` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 1491 | `p13` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 1493 | `p13` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 1494 | `p13` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 1497 | `p13` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 1499 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1528 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1536 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1549 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1551 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1553 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1555 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1557 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1559 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1565 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1567 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1569 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1571 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1573 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1575 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1577 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1579 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1581 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1583 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1585 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1643 | `p19` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=646 |
| 1645 | `p19` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=646 |
| 1647 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1649 | `p19` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=646 |
| 1651 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 1653 | `p19` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=646 |
| 1654 | `p19` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=646 |
| 1660 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1662 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1664 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1666 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1672 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=26 |
| 1692 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1707 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1709 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1713 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1723 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=26 |
| 1729 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1743 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 1744 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 1793 | `p25` | `move` | fired: RT-NUM-TRUNC-BINARY=26 |
| 1795 | `p25` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1809 | `p25` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 1810 | `p25` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 1811 | `p25` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 1830 | `p28` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 1832 | `p28` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=646 |
| 1833 | `p28` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1837 | `p28` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 1840 | `p28` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 1844 | `p28` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 1845 | `p28` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 1848 | `p28` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 1849 | `p28` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 1852 | `p28` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 1853 | `p28` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 1856 | `p28` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 1857 | `p28` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 1862 | `p28` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 1863 | `p28` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 1868 | `p28` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 1872 | `p28` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 1873 | `p28` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 1878 | `p28` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 1885 | `p28` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 1887 | `p28` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1889 | `p28` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1891 | `p28` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1893 | `p28` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1895 | `p28` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1897 | `p28` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1899 | `p28` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
| 1901 | `p28` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=646 |
| 1905 | `p28` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=646 |
| 1909 | `p28` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=646 |
| 1911 | `p28` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=646 |
| 1915 | `p28` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=646 |
| 1919 | `p28` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=646 |
| 1965 | `p34` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=26 |
| 1967 | `p34` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=646 |
| 1968 | `p34` | `move` | fired: RT-NUM-TRUNC-BINARY=26, RT-NUM-ZONED-OVERPUNCH=646 |
