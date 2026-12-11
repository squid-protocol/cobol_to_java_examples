# cobolrt Rule Evidence & Exit-Route Report — HCAPDB02

**Format:** `cobolrt-exit-route/1`  
**Evidence summary:** uses 4 rules; 1 DIFFERS, 3 MATCHED; differs: RT-NUM-BINARY-BYTE-ORDER

## Exercised Rules (#4713)

| Rule ID | Hits | Status | Calibration | Title |
|---|---:|---|---|---|
| `RT-NUM-BINARY-BYTE-ORDER` | 596 | DIFFERS | uncalibrated | A COMP / COMP-4 / BINARY item is big-endian two's complement; a COMP-5 item is in the oracle's native (little-endian) order by default, z/OS's big-endian order under the per-run switch (#7646) |
| `RT-NUM-PACKED-SIGN` | 84 | MATCHED | uncalibrated | A packed item: two digits a byte, the last nibble the sign (D and B negative), written C / D signed and F unsigned |
| `RT-NUM-TRUNC-BINARY` | 18 | MATCHED | uncalibrated | A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold |
| `RT-NUM-ZONED-OVERPUNCH` | 12 | MATCHED | uncalibrated | A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / - |

## Safe Plain-Java Simplifications (#4716 — 0 quirk hits)

- **`RT-NUM-NONDIGIT-GET-SIGN`**: Lift zoned numeric fields to plain Java long/BigDecimal without Zoned byte-level sign repair. *(Guard: Validate incoming record fields contain only ASCII/EBCDIC digits at boundary ingest.)*
- **`RT-NUM-NONDIGIT-ARITHMETIC`**: Use plain BigDecimal/long arithmetic instead of Zoned.operand non-digit emulation. *(Guard: Keep a boundary digit-validation test on arithmetic inputs.)*
- **`RT-NUM-NONDIGIT-COMPARE`**: Use plain BigDecimal.compareTo / Long.compare instead of Zoned.compareValue. *(Guard: Keep a boundary digit-validation test on compared fields.)*
- **`RT-CBL-MOVE-NONDIGIT`**: Replace Cobol.move on zoned items with typed Java field/DTO assignment. *(Guard: Verify no spaces/letters are moved into numeric receivers.)*
- **`RT-CBL-ZERO-DIVISOR-NAN`**: Replace Cobol.divide NaN propagation with standard Java BigDecimal.divide + explicit zero check. *(Guard: Add a unit test confirming divisors are non-zero (or handled by ON SIZE ERROR).)*
- **`RT-CBL-OSVS-INTERMEDIATE-ALIGN`**: Drop Cobol.align intermediate truncation and use standard BigDecimal expression evaluation. *(Guard: Verify intermediate scales do not rely on OS/VS alignment truncation.)*
- **`RT-CBL-COMPARE-FIGURATIVE`**: Replace Cobol.compare / Cobol.compareFigurative with plain Java String.equals / String.compareTo. *(Guard: Add a unit test asserting compared alphanumeric fields contain no LOW-VALUES (0x00) or HIGH-VALUES (0xFF).)*

## Quirks That Fired (Keep cobolrt semantics)

- **`RT-NUM-TRUNC-BINARY`** (18 hits): A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold
- **`RT-NUM-ZONED-OVERPUNCH`** (12 hits): A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / -

## Per-Program Call-Site Analysis: `HCAPDB02`

- **Source:** `health-hcapdb02/port/service/Hcapdb02Service.java`
- **Scanned `cobolrt` call sites:** 35 (11 safe to simplify, 24 keep `cobolrt`)

### Suggested Simplifications

| Line | Method | Category | Replacement | Evidence | Test to keep |
|---:|---|---|---|---|---|
| 257 | `in_HcazerrsDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (710 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 274 | `in_Hcapdb02Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (710 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 277 | `in_Hcapdb02Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (710 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 346 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (710 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 347 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (710 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 458 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (710 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 460 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (710 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 468 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (710 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 514 | `p2` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (710 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 544 | `p3` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (710 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 546 | `p3` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (710 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |

### Call Sites Keeping `cobolrt` Semantics

| Line | Method | Category | Evidence |
|---:|---|---|---|
| 275 | `in_Hcapdb02Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=18, RT-NUM-ZONED-OVERPUNCH=12 |
| 276 | `in_Hcapdb02Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=18, RT-NUM-ZONED-OVERPUNCH=12 |
| 348 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=18 |
| 350 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=18 |
| 351 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=18 |
| 383 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=18 |
| 462 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=18, RT-NUM-ZONED-OVERPUNCH=12 |
| 477 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=18, RT-NUM-ZONED-OVERPUNCH=12 |
| 479 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=18 |
| 484 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=18 |
| 488 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=18, RT-NUM-ZONED-OVERPUNCH=12 |
| 495 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=18, RT-NUM-ZONED-OVERPUNCH=12 |
| 524 | `p2` | `move` | fired: RT-NUM-TRUNC-BINARY=18, RT-NUM-ZONED-OVERPUNCH=12 |
| 539 | `p3` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=18 |
| 541 | `p3` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=12 |
| 542 | `p3` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=12 |
| 558 | `p3` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=18 |
| 559 | `p3` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=18 |
| 569 | `p3` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=12 |
| 581 | `p3` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=18 |
| 582 | `p3` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=18 |
| 589 | `p3` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=12 |
| 601 | `p3` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=18 |
| 602 | `p3` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=18 |
