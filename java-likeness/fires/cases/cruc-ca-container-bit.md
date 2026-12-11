# cobolrt Rule Evidence & Exit-Route Report — CACCBIT

**Format:** `cobolrt-exit-route/1`  
**Evidence summary:** uses 2 rules; 1 DIFFERS, 1 MATCHED; differs: RT-NUM-BINARY-BYTE-ORDER

## Exercised Rules (#4713)

| Rule ID | Hits | Status | Calibration | Title |
|---|---:|---|---|---|
| `RT-NUM-BINARY-BYTE-ORDER` | 78 | DIFFERS | uncalibrated | A COMP / COMP-4 / BINARY item is big-endian two's complement; a COMP-5 item is in the oracle's native (little-endian) order by default, z/OS's big-endian order under the per-run switch (#7646) |
| `RT-NUM-PACKED-SIGN` | 6 | MATCHED | uncalibrated | A packed item: two digits a byte, the last nibble the sign (D and B negative), written C / D signed and F unsigned |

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

## Per-Program Call-Site Analysis: `CACCBIT`

- **Source:** `cruc-ca-container-bit/port/service/CaccbitService.java`
- **Scanned `cobolrt` call sites:** 35 (35 safe to simplify, 0 keep `cobolrt`)

### Suggested Simplifications

| Line | Method | Category | Replacement | Evidence | Test to keep |
|---:|---|---|---|---|---|
| 149 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (84 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 150 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (84 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 151 | `runTask` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (84 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 153 | `runTask` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (84 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 154 | `runTask` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (84 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 214 | `runTask` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (84 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 259 | `p0` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (84 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 260 | `p0` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (84 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 261 | `p0` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (84 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 262 | `p0` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (84 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 264 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (84 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 274 | `p0` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (84 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 275 | `p0` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (84 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 276 | `p0` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (84 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 277 | `p0` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (84 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 278 | `p0` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (84 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 280 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (84 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 290 | `p0` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (84 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 291 | `p0` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (84 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 292 | `p0` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (84 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 293 | `p0` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (84 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 294 | `p0` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (84 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 296 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (84 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 298 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across RT-CBL-MOVE-NONDIGIT, RT-NUM-TRUNC-BINARY, RT-NUM-ZONED-OVERPUNCH (84 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 304 | `p0` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (84 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 305 | `p0` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (84 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 306 | `p0` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (84 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 307 | `p0` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (84 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 309 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (84 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 325 | `p1` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (84 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 326 | `p1` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (84 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 337 | `p2` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across RT-CBL-MOVE-NONDIGIT, RT-NUM-TRUNC-BINARY, RT-NUM-ZONED-OVERPUNCH (84 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 339 | `p2` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across RT-CBL-MOVE-NONDIGIT, RT-NUM-TRUNC-BINARY, RT-NUM-ZONED-OVERPUNCH (84 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 342 | `p2` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (84 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 343 | `p2` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (84 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |

### Call Sites Keeping `cobolrt` Semantics

- None.
