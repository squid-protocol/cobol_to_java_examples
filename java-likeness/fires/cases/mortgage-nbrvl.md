# cobolrt Rule Evidence & Exit-Route Report — EPSNBRVL

**Format:** `cobolrt-exit-route/1`  
**Evidence summary:** uses 2 rules; 1 DIFFERS, 1 MATCHED; differs: RT-NUM-BINARY-BYTE-ORDER

## Exercised Rules (#4713)

| Rule ID | Hits | Status | Calibration | Title |
|---|---:|---|---|---|
| `RT-NUM-BINARY-BYTE-ORDER` | 2035 | DIFFERS | uncalibrated | A COMP / COMP-4 / BINARY item is big-endian two's complement; a COMP-5 item is in the oracle's native (little-endian) order by default, z/OS's big-endian order under the per-run switch (#7646) |
| `RT-NUM-TRUNC-BINARY` | 1 | MATCHED | uncalibrated | A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold |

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

- **`RT-NUM-TRUNC-BINARY`** (1 hits): A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold

## Per-Program Call-Site Analysis: `EPSNBRVL`

- **Source:** `mortgage-nbrvl/port/service/EpsnbrvlService.java`
- **Scanned `cobolrt` call sites:** 33 (8 safe to simplify, 25 keep `cobolrt`)

### Suggested Simplifications

| Line | Method | Category | Replacement | Evidence | Test to keep |
|---:|---|---|---|---|---|
| 76 | `in_EpsNumberValidation` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2036 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 81 | `in_EpsNumberValidation` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (2036 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 246 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across RT-CBL-MOVE-NONDIGIT, RT-NUM-ZONED-OVERPUNCH (2036 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 286 | `p1` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE, RT-NUM-NONDIGIT-COMPARE (2036 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 294 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across RT-CBL-MOVE-NONDIGIT, RT-NUM-ZONED-OVERPUNCH (2036 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 314 | `p2` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE, RT-NUM-NONDIGIT-COMPARE (2036 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 320 | `p2` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE, RT-NUM-NONDIGIT-COMPARE (2036 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 322 | `p2` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across RT-CBL-MOVE-NONDIGIT, RT-NUM-ZONED-OVERPUNCH (2036 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |

### Call Sites Keeping `cobolrt` Semantics

| Line | Method | Category | Evidence |
|---:|---|---|---|
| 77 | `in_EpsNumberValidation` | `move` | fired: RT-NUM-TRUNC-BINARY=1 |
| 78 | `in_EpsNumberValidation` | `move` | fired: RT-NUM-TRUNC-BINARY=1 |
| 79 | `in_EpsNumberValidation` | `move` | fired: RT-NUM-TRUNC-BINARY=1 |
| 80 | `in_EpsNumberValidation` | `move` | fired: RT-NUM-TRUNC-BINARY=1 |
| 186 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=1 |
| 188 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=1 |
| 192 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=1 |
| 195 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=1 |
| 217 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=1 |
| 219 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=1 |
| 227 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=1 |
| 240 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=1 |
| 241 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=1 |
| 249 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=1 |
| 253 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=1 |
| 261 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=1 |
| 262 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=1 |
| 265 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=1 |
| 267 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=1 |
| 276 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=1 |
| 296 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=1 |
| 299 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=1 |
| 316 | `p2` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=1 |
| 324 | `p2` | `move` | fired: RT-NUM-TRUNC-BINARY=1 |
| 329 | `p2` | `move` | fired: RT-NUM-TRUNC-BINARY=1 |
