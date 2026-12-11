# cobolrt Rule Evidence & Exit-Route Report — LGAPDB01

**Format:** `cobolrt-exit-route/1`  
**Evidence summary:** uses 5 rules; 2 DIFFERS, 3 MATCHED; differs: RT-CBL-MOVE-SAME-ZONED-SHAPE, RT-NUM-BINARY-BYTE-ORDER

## Exercised Rules (#4713)

| Rule ID | Hits | Status | Calibration | Title |
|---|---:|---|---|---|
| `RT-CBL-MOVE-SAME-ZONED-SHAPE` | 60 | DIFFERS | uncalibrated | A MOVE between zoned items of one shape (digits, scale, sign, sign position, size) copies the bytes: a non-digit travels as it is, no sign rewrite |
| `RT-NUM-BINARY-BYTE-ORDER` | 4962 | DIFFERS | uncalibrated | A COMP / COMP-4 / BINARY item is big-endian two's complement; a COMP-5 item is in the oracle's native (little-endian) order by default, z/OS's big-endian order under the per-run switch (#7646) |
| `RT-NUM-PACKED-SIGN` | 474 | MATCHED | uncalibrated | A packed item: two digits a byte, the last nibble the sign (D and B negative), written C / D signed and F unsigned |
| `RT-NUM-TRUNC-BINARY` | 136 | MATCHED | uncalibrated | A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold |
| `RT-NUM-ZONED-OVERPUNCH` | 142 | MATCHED | uncalibrated | A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / - |

## Safe Plain-Java Simplifications (#4716 — 0 quirk hits)

- **`RT-NUM-NONDIGIT-GET-SIGN`**: Lift zoned numeric fields to plain Java long/BigDecimal without Zoned byte-level sign repair. *(Guard: Validate incoming record fields contain only ASCII/EBCDIC digits at boundary ingest.)*
- **`RT-NUM-NONDIGIT-ARITHMETIC`**: Use plain BigDecimal/long arithmetic instead of Zoned.operand non-digit emulation. *(Guard: Keep a boundary digit-validation test on arithmetic inputs.)*
- **`RT-NUM-NONDIGIT-COMPARE`**: Use plain BigDecimal.compareTo / Long.compare instead of Zoned.compareValue. *(Guard: Keep a boundary digit-validation test on compared fields.)*
- **`RT-CBL-MOVE-NONDIGIT`**: Replace Cobol.move on zoned items with typed Java field/DTO assignment. *(Guard: Verify no spaces/letters are moved into numeric receivers.)*
- **`RT-CBL-ZERO-DIVISOR-NAN`**: Replace Cobol.divide NaN propagation with standard Java BigDecimal.divide + explicit zero check. *(Guard: Add a unit test confirming divisors are non-zero (or handled by ON SIZE ERROR).)*
- **`RT-CBL-OSVS-INTERMEDIATE-ALIGN`**: Drop Cobol.align intermediate truncation and use standard BigDecimal expression evaluation. *(Guard: Verify intermediate scales do not rely on OS/VS alignment truncation.)*
- **`RT-CBL-COMPARE-FIGURATIVE`**: Replace Cobol.compare / Cobol.compareFigurative with plain Java String.equals / String.compareTo. *(Guard: Add a unit test asserting compared alphanumeric fields contain no LOW-VALUES (0x00) or HIGH-VALUES (0xFF).)*

## Quirks That Fired (Keep cobolrt semantics)

- **`RT-NUM-TRUNC-BINARY`** (136 hits): A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold
- **`RT-NUM-ZONED-OVERPUNCH`** (142 hits): A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / -

## Per-Program Call-Site Analysis: `LGAPDB01`

- **Source:** `genapp-lgapdb01-generated/port/service/Lgapvs01Service.java`
- **Scanned `cobolrt` call sites:** 58 (24 safe to simplify, 34 keep `cobolrt`)

### Suggested Simplifications

| Line | Method | Category | Replacement | Evidence | Test to keep |
|---:|---|---|---|---|---|
| 307 | `in_LgstsqDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (5774 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 324 | `in_Lgapvs01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (5774 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 327 | `in_Lgapvs01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (5774 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 395 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (5774 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 396 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (5774 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 511 | `p0` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (5774 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 513 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (5774 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 517 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (5774 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 518 | `p0` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (5774 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 520 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (5774 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 522 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (5774 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 524 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (5774 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 526 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (5774 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 528 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (5774 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 529 | `p0` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (5774 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 531 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (5774 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 537 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (5774 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 539 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (5774 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 540 | `p0` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (5774 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 542 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (5774 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 544 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (5774 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 548 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (5774 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 590 | `p2` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (5774 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 592 | `p2` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (5774 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |

### Call Sites Keeping `cobolrt` Semantics

| Line | Method | Category | Evidence |
|---:|---|---|---|
| 325 | `in_Lgapvs01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=136, RT-NUM-ZONED-OVERPUNCH=142 |
| 326 | `in_Lgapvs01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=136, RT-NUM-ZONED-OVERPUNCH=142 |
| 397 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=136 |
| 399 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=136 |
| 400 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=136 |
| 436 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=136 |
| 503 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=136 |
| 505 | `p0` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=142 |
| 507 | `p0` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=142 |
| 509 | `p0` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=142 |
| 515 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=136, RT-NUM-ZONED-OVERPUNCH=142 |
| 533 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=136, RT-NUM-ZONED-OVERPUNCH=142 |
| 535 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=136, RT-NUM-ZONED-OVERPUNCH=142 |
| 546 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=136, RT-NUM-ZONED-OVERPUNCH=142 |
| 555 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=136 |
| 556 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=136 |
| 557 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=136 |
| 561 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=136 |
| 563 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=136, RT-NUM-ZONED-OVERPUNCH=142 |
| 585 | `p2` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=136 |
| 587 | `p2` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=142 |
| 588 | `p2` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=142 |
| 594 | `p2` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=142 |
| 596 | `p2` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=142 |
| 598 | `p2` | `move` | fired: RT-NUM-TRUNC-BINARY=136, RT-NUM-ZONED-OVERPUNCH=142 |
| 600 | `p2` | `move` | fired: RT-NUM-TRUNC-BINARY=136 |
| 612 | `p2` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=136 |
| 613 | `p2` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=136 |
| 623 | `p2` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=142 |
| 635 | `p2` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=136 |
| 636 | `p2` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=136 |
| 643 | `p2` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=142 |
| 655 | `p2` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=136 |
| 656 | `p2` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=136 |
