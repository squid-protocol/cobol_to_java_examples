# cobolrt Rule Evidence & Exit-Route Report — HXEXT

**Format:** `cobolrt-exit-route/1`  
**Evidence summary:** uses 2 rules; 1 DIFFERS, 1 MATCHED; differs: RT-NUM-BINARY-BYTE-ORDER

## Exercised Rules (#4713)

| Rule ID | Hits | Status | Calibration | Title |
|---|---:|---|---|---|
| `RT-NUM-BINARY-BYTE-ORDER` | 760 | DIFFERS | uncalibrated | A COMP / COMP-4 / BINARY item is big-endian two's complement; a COMP-5 item is in the oracle's native (little-endian) order by default, z/OS's big-endian order under the per-run switch (#7646) |
| `RT-NUM-PACKED-SIGN` | 204 | MATCHED | uncalibrated | A packed item: two digits a byte, the last nibble the sign (D and B negative), written C / D signed and F unsigned |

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

## Per-Program Call-Site Analysis: `HXEXT`

- **Source:** `cruc-hx-extended-cursor/port/service/HxextService.java`
- **Scanned `cobolrt` call sites:** 64 (64 safe to simplify, 0 keep `cobolrt`)

### Suggested Simplifications

| Line | Method | Category | Replacement | Evidence | Test to keep |
|---:|---|---|---|---|---|
| 167 | `in_HxextWsCa` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (964 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 220 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (964 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 221 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (964 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 222 | `runTask` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (964 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 224 | `runTask` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (964 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 225 | `runTask` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (964 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 227 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (964 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 228 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (964 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 229 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (964 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 230 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (964 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 231 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (964 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 232 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (964 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 233 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (964 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 234 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (964 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 235 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (964 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 236 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (964 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 237 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (964 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 238 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (964 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 239 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (964 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 240 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (964 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 241 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (964 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 242 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (964 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 243 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (964 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 244 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (964 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 245 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (964 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 246 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (964 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 247 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (964 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 248 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (964 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 249 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (964 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 250 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (964 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 251 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (964 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 252 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (964 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 253 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (964 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 254 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (964 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 255 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (964 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 256 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (964 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 257 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (964 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 258 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (964 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 259 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (964 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 260 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (964 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 261 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (964 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 292 | `runTask` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (964 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 362 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (964 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 375 | `p0` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (964 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 376 | `p0` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (964 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 383 | `p0` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (964 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 419 | `p1` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (964 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 420 | `p1` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (964 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 421 | `p1` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (964 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 425 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across RT-NUM-TRUNC-BINARY (964 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 427 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (964 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 429 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (964 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 431 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (964 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 433 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (964 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 446 | `p1` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (964 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 447 | `p1` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (964 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 469 | `p1` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (964 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 470 | `p1` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (964 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 484 | `p2` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across RT-CBL-MOVE-NONDIGIT, RT-NUM-ZONED-OVERPUNCH (964 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 486 | `p2` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (964 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 488 | `p2` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (964 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 490 | `p2` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (964 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 503 | `p2` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (964 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 504 | `p2` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (964 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |

### Call Sites Keeping `cobolrt` Semantics

- None.
