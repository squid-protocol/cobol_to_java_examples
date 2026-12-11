# cobolrt Rule Evidence & Exit-Route Report — HCAVDB01

**Format:** `cobolrt-exit-route/1`  
**Evidence summary:** uses 4 rules; 1 DIFFERS, 3 MATCHED; differs: RT-NUM-BINARY-BYTE-ORDER

## Exercised Rules (#4713)

| Rule ID | Hits | Status | Calibration | Title |
|---|---:|---|---|---|
| `RT-NUM-BINARY-BYTE-ORDER` | 768 | DIFFERS | uncalibrated | A COMP / COMP-4 / BINARY item is big-endian two's complement; a COMP-5 item is in the oracle's native (little-endian) order by default, z/OS's big-endian order under the per-run switch (#7646) |
| `RT-NUM-PACKED-SIGN` | 102 | MATCHED | uncalibrated | A packed item: two digits a byte, the last nibble the sign (D and B negative), written C / D signed and F unsigned |
| `RT-NUM-TRUNC-BINARY` | 22 | MATCHED | uncalibrated | A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold |
| `RT-NUM-ZONED-OVERPUNCH` | 14 | MATCHED | uncalibrated | A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / - |

## Safe Plain-Java Simplifications (#4716 — 0 quirk hits)

- **`RT-NUM-NONDIGIT-GET-SIGN`**: Lift zoned numeric fields to plain Java long/BigDecimal without Zoned byte-level sign repair. *(Guard: Validate incoming record fields contain only ASCII/EBCDIC digits at boundary ingest.)*
- **`RT-NUM-NONDIGIT-ARITHMETIC`**: Use plain BigDecimal/long arithmetic instead of Zoned.operand non-digit emulation. *(Guard: Keep a boundary digit-validation test on arithmetic inputs.)*
- **`RT-NUM-NONDIGIT-COMPARE`**: Use plain BigDecimal.compareTo / Long.compare instead of Zoned.compareValue. *(Guard: Keep a boundary digit-validation test on compared fields.)*
- **`RT-CBL-MOVE-NONDIGIT`**: Replace Cobol.move on zoned items with typed Java field/DTO assignment. *(Guard: Verify no spaces/letters are moved into numeric receivers.)*
- **`RT-CBL-ZERO-DIVISOR-NAN`**: Replace Cobol.divide NaN propagation with standard Java BigDecimal.divide + explicit zero check. *(Guard: Add a unit test confirming divisors are non-zero (or handled by ON SIZE ERROR).)*
- **`RT-CBL-OSVS-INTERMEDIATE-ALIGN`**: Drop Cobol.align intermediate truncation and use standard BigDecimal expression evaluation. *(Guard: Verify intermediate scales do not rely on OS/VS alignment truncation.)*
- **`RT-CBL-COMPARE-FIGURATIVE`**: Replace Cobol.compare / Cobol.compareFigurative with plain Java String.equals / String.compareTo. *(Guard: Add a unit test asserting compared alphanumeric fields contain no LOW-VALUES (0x00) or HIGH-VALUES (0xFF).)*

## Quirks That Fired (Keep cobolrt semantics)

- **`RT-NUM-TRUNC-BINARY`** (22 hits): A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold
- **`RT-NUM-ZONED-OVERPUNCH`** (14 hits): A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / -

## Per-Program Call-Site Analysis: `HCAVDB01`

- **Source:** `health-hcavdb01/port/service/Hcavdb01Service.java`
- **Scanned `cobolrt` call sites:** 41 (12 safe to simplify, 29 keep `cobolrt`)

### Suggested Simplifications

| Line | Method | Category | Replacement | Evidence | Test to keep |
|---:|---|---|---|---|---|
| 263 | `in_HcazerrsDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (906 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 280 | `in_Hcavdb01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (906 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 283 | `in_Hcavdb01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (906 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 354 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (906 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 355 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (906 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 467 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (906 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 469 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (906 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 478 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (906 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 532 | `p2` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (906 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 559 | `p3` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (906 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 591 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (906 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 593 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (906 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |

### Call Sites Keeping `cobolrt` Semantics

| Line | Method | Category | Evidence |
|---:|---|---|---|
| 281 | `in_Hcavdb01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=22, RT-NUM-ZONED-OVERPUNCH=14 |
| 282 | `in_Hcavdb01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=22, RT-NUM-ZONED-OVERPUNCH=14 |
| 356 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 358 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 359 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 391 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 471 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=22, RT-NUM-ZONED-OVERPUNCH=14 |
| 487 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=22, RT-NUM-ZONED-OVERPUNCH=14 |
| 489 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=22 |
| 494 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 498 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=22, RT-NUM-ZONED-OVERPUNCH=14 |
| 505 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=22, RT-NUM-ZONED-OVERPUNCH=14 |
| 507 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=22, RT-NUM-ZONED-OVERPUNCH=14 |
| 511 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=22, RT-NUM-ZONED-OVERPUNCH=14 |
| 542 | `p2` | `move` | fired: RT-NUM-TRUNC-BINARY=22, RT-NUM-ZONED-OVERPUNCH=14 |
| 551 | `p2` | `move` | fired: RT-NUM-TRUNC-BINARY=22, RT-NUM-ZONED-OVERPUNCH=14 |
| 569 | `p3` | `move` | fired: RT-NUM-TRUNC-BINARY=22, RT-NUM-ZONED-OVERPUNCH=14 |
| 578 | `p3` | `move` | fired: RT-NUM-TRUNC-BINARY=22, RT-NUM-ZONED-OVERPUNCH=14 |
| 586 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 588 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=14 |
| 589 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=14 |
| 605 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 606 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 616 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=14 |
| 628 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 629 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 636 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=14 |
| 648 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 649 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
