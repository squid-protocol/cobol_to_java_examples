# cobolrt Rule Evidence & Exit-Route Report — UPDACC

**Format:** `cobolrt-exit-route/1`  
**Evidence summary:** uses 4 rules; 2 DIFFERS, 2 MATCHED; differs: RT-CBL-MOVE-SAME-ZONED-SHAPE, RT-NUM-BINARY-BYTE-ORDER

## Exercised Rules (#4713)

| Rule ID | Hits | Status | Calibration | Title |
|---|---:|---|---|---|
| `RT-CBL-MOVE-SAME-ZONED-SHAPE` | 474 | DIFFERS | uncalibrated | A MOVE between zoned items of one shape (digits, scale, sign, sign position, size) copies the bytes: a non-digit travels as it is, no sign rewrite |
| `RT-NUM-BINARY-BYTE-ORDER` | 326 | DIFFERS | uncalibrated | A COMP / COMP-4 / BINARY item is big-endian two's complement; a COMP-5 item is in the oracle's native (little-endian) order by default, z/OS's big-endian order under the per-run switch (#7646) |
| `RT-NUM-PACKED-SIGN` | 464 | MATCHED | uncalibrated | A packed item: two digits a byte, the last nibble the sign (D and B negative), written C / D signed and F unsigned |
| `RT-NUM-ZONED-OVERPUNCH` | 192 | MATCHED | uncalibrated | A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / - |

## Safe Plain-Java Simplifications (#4716 — 0 quirk hits)

- **`RT-NUM-TRUNC-BINARY`**: Replace Cobol.store / Codec.write truncation with plain Java long/BigDecimal assignment. *(Guard: Add a unit test asserting no numeric field exceeds its PICTURE digit count.)*
- **`RT-NUM-NONDIGIT-GET-SIGN`**: Lift zoned numeric fields to plain Java long/BigDecimal without Zoned byte-level sign repair. *(Guard: Validate incoming record fields contain only ASCII/EBCDIC digits at boundary ingest.)*
- **`RT-NUM-NONDIGIT-ARITHMETIC`**: Use plain BigDecimal/long arithmetic instead of Zoned.operand non-digit emulation. *(Guard: Keep a boundary digit-validation test on arithmetic inputs.)*
- **`RT-NUM-NONDIGIT-COMPARE`**: Use plain BigDecimal.compareTo / Long.compare instead of Zoned.compareValue. *(Guard: Keep a boundary digit-validation test on compared fields.)*
- **`RT-CBL-MOVE-NONDIGIT`**: Replace Cobol.move on zoned items with typed Java field/DTO assignment. *(Guard: Verify no spaces/letters are moved into numeric receivers.)*
- **`RT-CBL-ZERO-DIVISOR-NAN`**: Replace Cobol.divide NaN propagation with standard Java BigDecimal.divide + explicit zero check. *(Guard: Add a unit test confirming divisors are non-zero (or handled by ON SIZE ERROR).)*
- **`RT-CBL-OSVS-INTERMEDIATE-ALIGN`**: Drop Cobol.align intermediate truncation and use standard BigDecimal expression evaluation. *(Guard: Verify intermediate scales do not rely on OS/VS alignment truncation.)*
- **`RT-CBL-COMPARE-FIGURATIVE`**: Replace Cobol.compare / Cobol.compareFigurative with plain Java String.equals / String.compareTo. *(Guard: Add a unit test asserting compared alphanumeric fields contain no LOW-VALUES (0x00) or HIGH-VALUES (0xFF).)*

## Quirks That Fired (Keep cobolrt semantics)

- **`RT-NUM-ZONED-OVERPUNCH`** (192 hits): A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / -

## Per-Program Call-Site Analysis: `UPDACC`

- **Source:** `cbsa-updacc-generated/port/service/UpdaccService.java`
- **Scanned `cobolrt` call sites:** 58 (25 safe to simplify, 33 keep `cobolrt`)

### Suggested Simplifications

| Line | Method | Category | Replacement | Evidence | Test to keep |
|---:|---|---|---|---|---|
| 236 | `in_UpdaccDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1456 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 237 | `in_UpdaccDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1456 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 238 | `in_UpdaccDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1456 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 240 | `in_UpdaccDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1456 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 248 | `in_UpdaccDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1456 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 368 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1456 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 369 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1456 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 370 | `runTask` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (1456 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 372 | `runTask` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (1456 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 373 | `runTask` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (1456 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 405 | `runTask` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (1456 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 551 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1456 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 560 | `p4` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE, RT-NUM-NONDIGIT-COMPARE (1456 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 562 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1456 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 569 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1456 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 585 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1456 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 594 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1456 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 596 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1456 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 598 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1456 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 602 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1456 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 610 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1456 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 624 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1456 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 636 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1456 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 648 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1456 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 688 | `p10` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (1456 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |

### Call Sites Keeping `cobolrt` Semantics

| Line | Method | Category | Evidence |
|---:|---|---|---|
| 239 | `in_UpdaccDfhcommarea` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=192 |
| 241 | `in_UpdaccDfhcommarea` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=192 |
| 242 | `in_UpdaccDfhcommarea` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=192 |
| 243 | `in_UpdaccDfhcommarea` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=192 |
| 244 | `in_UpdaccDfhcommarea` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=192 |
| 245 | `in_UpdaccDfhcommarea` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=192 |
| 246 | `in_UpdaccDfhcommarea` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=192 |
| 247 | `in_UpdaccDfhcommarea` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=192 |
| 510 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=192 |
| 512 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=192 |
| 535 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=192 |
| 537 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=192 |
| 539 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=192 |
| 553 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=192 |
| 571 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=192 |
| 573 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=192 |
| 587 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=192 |
| 600 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=192 |
| 604 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=192 |
| 612 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=192 |
| 614 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=192 |
| 616 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=192 |
| 618 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=192 |
| 626 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=192 |
| 628 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=192 |
| 630 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=192 |
| 638 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=192 |
| 640 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=192 |
| 642 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=192 |
| 644 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=192 |
| 646 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=192 |
| 690 | `p10` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=192 |
| 691 | `p10` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=192 |
