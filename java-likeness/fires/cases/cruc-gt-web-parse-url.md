# cobolrt Rule Evidence & Exit-Route Report — GTWPARS

**Format:** `cobolrt-exit-route/1`  
**Evidence summary:** uses 2 rules; 1 DIFFERS, 1 MATCHED; differs: RT-NUM-BINARY-BYTE-ORDER

## Exercised Rules (#4713)

| Rule ID | Hits | Status | Calibration | Title |
|---|---:|---|---|---|
| `RT-NUM-BINARY-BYTE-ORDER` | 580 | DIFFERS | uncalibrated | A COMP / COMP-4 / BINARY item is big-endian two's complement; a COMP-5 item is in the oracle's native (little-endian) order by default, z/OS's big-endian order under the per-run switch (#7646) |
| `RT-NUM-PACKED-SIGN` | 48 | MATCHED | uncalibrated | A packed item: two digits a byte, the last nibble the sign (D and B negative), written C / D signed and F unsigned |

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

## Per-Program Call-Site Analysis: `GTWPARS`

- **Source:** `cruc-gt-web-parse-url/port/service/GtwparsService.java`
- **Scanned `cobolrt` call sites:** 57 (57 safe to simplify, 0 keep `cobolrt`)

### Suggested Simplifications

| Line | Method | Category | Replacement | Evidence | Test to keep |
|---:|---|---|---|---|---|
| 194 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (628 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 195 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (628 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 196 | `runTask` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (628 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 198 | `runTask` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (628 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 199 | `runTask` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (628 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 259 | `runTask` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (628 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 316 | `p0` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (628 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 317 | `p0` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (628 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 318 | `p0` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (628 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 340 | `p0` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (628 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 341 | `p0` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (628 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 356 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (628 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 358 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (628 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 364 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (628 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 366 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (628 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 372 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (628 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 374 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (628 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 380 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (628 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 382 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (628 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 388 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (628 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 390 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (628 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 401 | `p2` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (628 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 403 | `p2` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (628 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 409 | `p2` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (628 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 411 | `p2` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (628 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 422 | `p3` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (628 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 426 | `p3` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (628 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 434 | `p3` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (628 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 442 | `p3` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (628 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 462 | `p4` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY, RT-NUM-NONDIGIT-ARITHMETIC, RT-NUM-NONDIGIT-GET-SIGN (628 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 464 | `p4` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY, RT-NUM-NONDIGIT-ARITHMETIC, RT-NUM-NONDIGIT-GET-SIGN (628 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 466 | `p4` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY, RT-NUM-NONDIGIT-ARITHMETIC, RT-NUM-NONDIGIT-GET-SIGN (628 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 472 | `p4` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (628 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 474 | `p4` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (628 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 476 | `p4` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (628 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 477 | `p4` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (628 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 479 | `p4` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (628 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 480 | `p4` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (628 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 481 | `p4` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (628 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 482 | `p4` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (628 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 489 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across RT-NUM-TRUNC-BINARY, RT-NUM-ZONED-OVERPUNCH (628 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 490 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across RT-NUM-TRUNC-BINARY, RT-NUM-ZONED-OVERPUNCH (628 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 491 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across RT-NUM-TRUNC-BINARY, RT-NUM-ZONED-OVERPUNCH (628 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 493 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across RT-CBL-MOVE-NONDIGIT, RT-NUM-TRUNC-BINARY, RT-NUM-ZONED-OVERPUNCH (628 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 497 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across RT-CBL-MOVE-NONDIGIT, RT-NUM-ZONED-OVERPUNCH (628 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 499 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across RT-CBL-MOVE-NONDIGIT, RT-NUM-TRUNC-BINARY, RT-NUM-ZONED-OVERPUNCH (628 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 501 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across RT-CBL-MOVE-NONDIGIT, RT-NUM-TRUNC-BINARY, RT-NUM-ZONED-OVERPUNCH (628 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 503 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across RT-CBL-MOVE-NONDIGIT, RT-NUM-ZONED-OVERPUNCH (628 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 505 | `p4` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE, RT-NUM-NONDIGIT-COMPARE (628 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 507 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across RT-CBL-MOVE-NONDIGIT, RT-NUM-ZONED-OVERPUNCH (628 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 510 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across RT-CBL-MOVE-NONDIGIT, RT-NUM-ZONED-OVERPUNCH (628 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 513 | `p4` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE, RT-NUM-NONDIGIT-COMPARE (628 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 515 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across RT-CBL-MOVE-NONDIGIT, RT-NUM-ZONED-OVERPUNCH (628 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 518 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across RT-CBL-MOVE-NONDIGIT, RT-NUM-ZONED-OVERPUNCH (628 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 522 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across RT-CBL-MOVE-NONDIGIT, RT-NUM-TRUNC-BINARY, RT-NUM-ZONED-OVERPUNCH (628 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 526 | `p4` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (628 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 527 | `p4` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (628 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |

### Call Sites Keeping `cobolrt` Semantics

- None.
