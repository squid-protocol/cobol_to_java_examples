# cobolrt Rule Evidence & Exit-Route Report — CAXA

**Format:** `cobolrt-exit-route/1`  
**Evidence summary:** uses 4 rules; 3 DIFFERS, 1 MATCHED; differs: RT-NUM-BINARY-BYTE-ORDER, RT-NUM-NONDIGIT-ARITHMETIC, RT-NUM-NONDIGIT-GET-SIGN

## Exercised Rules (#4713)

| Rule ID | Hits | Status | Calibration | Title |
|---|---:|---|---|---|
| `RT-NUM-BINARY-BYTE-ORDER` | 46 | DIFFERS | uncalibrated | A COMP / COMP-4 / BINARY item is big-endian two's complement; a COMP-5 item is in the oracle's native (little-endian) order by default, z/OS's big-endian order under the per-run switch (#7646) |
| `RT-NUM-NONDIGIT-ARITHMETIC` | 2 | DIFFERS | uncalibrated | A zoned operand holding a non-digit (cob_decimal_set_display, cob_get_int): HIGH- / LOW-VALUES first byte as +/-10^size, leading zero-nibble bytes skipped, the rest accumulated as byte - '0' in a wrapping unsigned 64-bit (or 32-bit) integer |
| `RT-NUM-NONDIGIT-GET-SIGN` | 2 | DIFFERS | uncalibrated | libcob's GET_SIGN / PUT_SIGN on a signed zoned item: the sign byte read as a digit and a sign, and written back as an overpunch after a MOVE from it or an arithmetic read |
| `RT-NUM-PACKED-SIGN` | 24 | MATCHED | uncalibrated | A packed item: two digits a byte, the last nibble the sign (D and B negative), written C / D signed and F unsigned |

## Safe Plain-Java Simplifications (#4716 — 0 quirk hits)

- **`RT-NUM-TRUNC-BINARY`**: Replace Cobol.store / Codec.write truncation with plain Java long/BigDecimal assignment. *(Guard: Add a unit test asserting no numeric field exceeds its PICTURE digit count.)*
- **`RT-NUM-NONDIGIT-COMPARE`**: Use plain BigDecimal.compareTo / Long.compare instead of Zoned.compareValue. *(Guard: Keep a boundary digit-validation test on compared fields.)*
- **`RT-CBL-MOVE-NONDIGIT`**: Replace Cobol.move on zoned items with typed Java field/DTO assignment. *(Guard: Verify no spaces/letters are moved into numeric receivers.)*
- **`RT-NUM-ZONED-OVERPUNCH`**: Use standard signed decimal parsing instead of EBCDIC/ASCII overpunch ({A-I/}J-R) decoding. *(Guard: Assert external inputs use standard +/- or unsigned digits.)*
- **`RT-CBL-ZERO-DIVISOR-NAN`**: Replace Cobol.divide NaN propagation with standard Java BigDecimal.divide + explicit zero check. *(Guard: Add a unit test confirming divisors are non-zero (or handled by ON SIZE ERROR).)*
- **`RT-CBL-OSVS-INTERMEDIATE-ALIGN`**: Drop Cobol.align intermediate truncation and use standard BigDecimal expression evaluation. *(Guard: Verify intermediate scales do not rely on OS/VS alignment truncation.)*
- **`RT-CBL-COMPARE-FIGURATIVE`**: Replace Cobol.compare / Cobol.compareFigurative with plain Java String.equals / String.compareTo. *(Guard: Add a unit test asserting compared alphanumeric fields contain no LOW-VALUES (0x00) or HIGH-VALUES (0xFF).)*

## Quirks That Fired (Keep cobolrt semantics)

- **`RT-NUM-NONDIGIT-GET-SIGN`** (2 hits): libcob's GET_SIGN / PUT_SIGN on a signed zoned item: the sign byte read as a digit and a sign, and written back as an overpunch after a MOVE from it or an arithmetic read
- **`RT-NUM-NONDIGIT-ARITHMETIC`** (2 hits): A zoned operand holding a non-digit (cob_decimal_set_display, cob_get_int): HIGH- / LOW-VALUES first byte as +/-10^size, leading zero-nibble bytes skipped, the rest accumulated as byte - '0' in a wrapping unsigned 64-bit (or 32-bit) integer

## Per-Program Call-Site Analysis: `CAXA`

- **Source:** `cruc-ca-xctl-versions-front/port/service/CaxaService.java`
- **Scanned `cobolrt` call sites:** 27 (27 safe to simplify, 0 keep `cobolrt`)

### Suggested Simplifications

| Line | Method | Category | Replacement | Evidence | Test to keep |
|---:|---|---|---|---|---|
| 226 | `in_CaxbDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (74 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 227 | `in_CaxbDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (74 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 228 | `in_CaxbDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across RT-NUM-TRUNC-BINARY, RT-NUM-ZONED-OVERPUNCH (74 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 229 | `in_CaxbDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (74 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 230 | `in_CaxbDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across RT-NUM-TRUNC-BINARY (74 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 231 | `in_CaxbDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (74 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 298 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (74 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 299 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (74 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 300 | `runTask` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (74 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 302 | `runTask` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (74 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 303 | `runTask` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (74 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 363 | `runTask` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (74 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 417 | `p0` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (74 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 418 | `p0` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (74 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 419 | `p0` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (74 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 431 | `p0` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (74 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 432 | `p0` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (74 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 441 | `p0` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (74 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 442 | `p0` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (74 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 452 | `p0` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (74 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 453 | `p0` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (74 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 454 | `p0` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (74 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 455 | `p0` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (74 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 458 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across RT-CBL-MOVE-NONDIGIT, RT-NUM-TRUNC-BINARY, RT-NUM-ZONED-OVERPUNCH (74 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 460 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across RT-CBL-MOVE-NONDIGIT, RT-NUM-TRUNC-BINARY, RT-NUM-ZONED-OVERPUNCH (74 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 467 | `p0` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (74 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 468 | `p0` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (74 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |

### Call Sites Keeping `cobolrt` Semantics

- None.
