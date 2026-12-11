# cobolrt Rule Evidence & Exit-Route Report — HCAZMENU

**Format:** `cobolrt-exit-route/1`  
**Evidence summary:** uses 3 rules; 1 DIFFERS, 2 MATCHED; differs: RT-NUM-BINARY-BYTE-ORDER

## Exercised Rules (#4713)

| Rule ID | Hits | Status | Calibration | Title |
|---|---:|---|---|---|
| `RT-NUM-BINARY-BYTE-ORDER` | 234 | DIFFERS | uncalibrated | A COMP / COMP-4 / BINARY item is big-endian two's complement; a COMP-5 item is in the oracle's native (little-endian) order by default, z/OS's big-endian order under the per-run switch (#7646) |
| `RT-NUM-PACKED-SIGN` | 96 | MATCHED | uncalibrated | A packed item: two digits a byte, the last nibble the sign (D and B negative), written C / D signed and F unsigned |
| `RT-NUM-TRUNC-BINARY` | 30 | MATCHED | uncalibrated | A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold |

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

- **`RT-NUM-TRUNC-BINARY`** (30 hits): A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold

## Per-Program Call-Site Analysis: `HCAZMENU`

- **Source:** `health-hcazmenu/port/service/HcazmenuService.java`
- **Scanned `cobolrt` call sites:** 47 (13 safe to simplify, 34 keep `cobolrt`)

### Suggested Simplifications

| Line | Method | Category | Replacement | Evidence | Test to keep |
|---:|---|---|---|---|---|
| 251 | `in_HcazmenuCommArea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (360 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 254 | `in_HcazmenuCommArea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (360 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 314 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (360 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 315 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (360 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 466 | `p1` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (360 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 476 | `p1` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (360 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 486 | `p1` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (360 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 496 | `p1` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (360 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 506 | `p1` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (360 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 516 | `p1` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (360 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 526 | `p1` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (360 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 536 | `p1` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (360 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 548 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (360 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |

### Call Sites Keeping `cobolrt` Semantics

| Line | Method | Category | Evidence |
|---:|---|---|---|
| 252 | `in_HcazmenuCommArea` | `move` | fired: RT-NUM-TRUNC-BINARY=30 |
| 253 | `in_HcazmenuCommArea` | `move` | fired: RT-NUM-TRUNC-BINARY=30 |
| 316 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=30 |
| 318 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=30 |
| 319 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=30 |
| 343 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=30 |
| 429 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=30 |
| 430 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=30 |
| 431 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=30 |
| 457 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=30 |
| 458 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=30 |
| 470 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=30 |
| 471 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=30 |
| 480 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=30 |
| 481 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=30 |
| 490 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=30 |
| 491 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=30 |
| 500 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=30 |
| 501 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=30 |
| 510 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=30 |
| 511 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=30 |
| 520 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=30 |
| 521 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=30 |
| 530 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=30 |
| 531 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=30 |
| 540 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=30 |
| 541 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=30 |
| 550 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=30 |
| 561 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=30 |
| 562 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=30 |
| 592 | `p3` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=30 |
| 593 | `p3` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=30 |
| 624 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=30 |
| 625 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=30 |
