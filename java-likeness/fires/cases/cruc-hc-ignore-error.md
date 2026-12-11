# cobolrt Rule Evidence & Exit-Route Report — HCIGN

**Format:** `cobolrt-exit-route/1`  
**Evidence summary:** uses 2 rules; 1 DIFFERS, 1 MATCHED; differs: RT-NUM-BINARY-BYTE-ORDER

## Exercised Rules (#4713)

| Rule ID | Hits | Status | Calibration | Title |
|---|---:|---|---|---|
| `RT-NUM-BINARY-BYTE-ORDER` | 380 | DIFFERS | uncalibrated | A COMP / COMP-4 / BINARY item is big-endian two's complement; a COMP-5 item is in the oracle's native (little-endian) order by default, z/OS's big-endian order under the per-run switch (#7646) |
| `RT-NUM-PACKED-SIGN` | 108 | MATCHED | uncalibrated | A packed item: two digits a byte, the last nibble the sign (D and B negative), written C / D signed and F unsigned |

## Safe Plain-Java Simplifications (#4716 — 0 quirk hits)

- **`RT-NUM-TRUNC-BINARY`**: Replace Cobol.store / Codec.write truncation with plain Java long/BigDecimal assignment. *(Guard: Add a unit test asserting no numeric field exceeds its PICTURE digit count.)*
- **`RT-NUM-NONDIGIT-GET-SIGN`**: Lift zoned numeric fields to plain Java long/BigDecimal without Zoned byte-level sign repair. *(Guard: Validate incoming record fields contain only ASCII/EBCDIC digits at boundary ingest.)*
- **`RT-NUM-NONDIGIT-ARITHMETIC`**: Use plain BigDecimal/long arithmetic instead of Zoned.operand non-digit emulation. *(Guard: Keep a boundary digit-validation test on arithmetic inputs.)*
- **`RT-NUM-NONDIGIT-COMPARE`**: Use plain BigDecimal.compareTo / Long.compare instead of Zoned.compareValue. *(Guard: Keep a boundary digit-validation test on compared fields.)*
- **`RT-CBL-MOVE-NONDIGIT`**: Replace Cobol.move on zoned items with typed Java field/DTO assignment. *(Guard: Verify no spaces/letters are moved into numeric receivers.)*
- **`RT-NUM-ZONED-OVERPUNCH`**: Use standard signed decimal parsing instead of EBCDIC/ASCII overpunch ({A-I/}J-R) decoding. *(Guard: Assert external inputs use standard +/- or unsigned digits.)*
- **`RT-CBL-ZERO-DIVISOR-NAN`**: Replace Cobol.divide NaN propagation with standard Java BigDecimal.divide + explicit zero check. *(Guard: Add a unit test confirming divisors are non-zero (or handled by ON SIZE ERROR).)*
- **`RT-CBL-OSVS-INTERMEDIATE-ALIGN`**: Drop Cobol.align intermediate truncation and use standard BigDecimal expression evaluation. *(Guard: Verify intermediate scales do not rely on OS/VS alignment truncation.)*
- **`RT-CBL-COMPARE-FIGURATIVE`**: Replace Cobol.compare / Cobol.compareFigurative with plain Java String.equals / String.compareTo. *(Guard: Add a unit test asserting compared alphanumeric fields contain no LOW-VALUES (0x00) or HIGH-VALUES (0xFF).)*

## Quirks That Fired (Keep cobolrt semantics)

- None.

## Per-Program Call-Site Analysis: `HCIGN`

- **Source:** `cruc-hc-ignore-error/port/service/HcignService.java`
- **Scanned `cobolrt` call sites:** 33 (33 safe to simplify, 0 keep `cobolrt`)

### Suggested Simplifications

| Line | Method | Category | Replacement | Evidence | Test to keep |
|---:|---|---|---|---|---|
| 150 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (488 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 151 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (488 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 152 | `runTask` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (488 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 154 | `runTask` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (488 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 155 | `runTask` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (488 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 215 | `runTask` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (488 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 270 | `p0` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (488 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 273 | `p0` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (488 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 276 | `p0` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (488 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 280 | `p0` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (488 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 285 | `p0` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (488 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 293 | `p0` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (488 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 294 | `p0` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (488 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 299 | `p0` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (488 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 307 | `p0` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (488 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 308 | `p0` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (488 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 318 | `p0` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (488 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 319 | `p0` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (488 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 324 | `p0` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (488 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 332 | `p0` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (488 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 333 | `p0` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (488 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 342 | `p0` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (488 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 355 | `p0` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (488 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 356 | `p0` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (488 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 365 | `p0` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (488 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 366 | `p0` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (488 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 367 | `p0` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (488 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 373 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across RT-NUM-TRUNC-BINARY, RT-NUM-ZONED-OVERPUNCH (488 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 386 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across RT-NUM-TRUNC-BINARY, RT-NUM-ZONED-OVERPUNCH (488 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 397 | `p2` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across RT-NUM-TRUNC-BINARY, RT-NUM-ZONED-OVERPUNCH (488 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 409 | `p3` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (488 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 410 | `p3` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (488 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 425 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across RT-CBL-MOVE-NONDIGIT, RT-NUM-TRUNC-BINARY, RT-NUM-ZONED-OVERPUNCH (488 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |

### Call Sites Keeping `cobolrt` Semantics

- None.
