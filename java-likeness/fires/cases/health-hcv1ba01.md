# cobolrt Rule Evidence & Exit-Route Report — HCV1BA01

**Format:** `cobolrt-exit-route/1`  
**Evidence summary:** uses 4 rules; 1 DIFFERS, 3 MATCHED; differs: RT-NUM-BINARY-BYTE-ORDER

## Exercised Rules (#4713)

| Rule ID | Hits | Status | Calibration | Title |
|---|---:|---|---|---|
| `RT-NUM-BINARY-BYTE-ORDER` | 638 | DIFFERS | uncalibrated | A COMP / COMP-4 / BINARY item is big-endian two's complement; a COMP-5 item is in the oracle's native (little-endian) order by default, z/OS's big-endian order under the per-run switch (#7646) |
| `RT-NUM-PACKED-SIGN` | 102 | MATCHED | uncalibrated | A packed item: two digits a byte, the last nibble the sign (D and B negative), written C / D signed and F unsigned |
| `RT-NUM-TRUNC-BINARY` | 24 | MATCHED | uncalibrated | A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold |
| `RT-NUM-ZONED-OVERPUNCH` | 18 | MATCHED | uncalibrated | A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / - |

## Safe Plain-Java Simplifications (#4716 — 0 quirk hits)

- **`RT-NUM-NONDIGIT-GET-SIGN`**: Lift zoned numeric fields to plain Java long/BigDecimal without Zoned byte-level sign repair. *(Guard: Validate incoming record fields contain only ASCII/EBCDIC digits at boundary ingest.)*
- **`RT-NUM-NONDIGIT-ARITHMETIC`**: Use plain BigDecimal/long arithmetic instead of Zoned.operand non-digit emulation. *(Guard: Keep a boundary digit-validation test on arithmetic inputs.)*
- **`RT-NUM-NONDIGIT-COMPARE`**: Use plain BigDecimal.compareTo / Long.compare instead of Zoned.compareValue. *(Guard: Keep a boundary digit-validation test on compared fields.)*
- **`RT-CBL-MOVE-NONDIGIT`**: Replace Cobol.move on zoned items with typed Java field/DTO assignment. *(Guard: Verify no spaces/letters are moved into numeric receivers.)*
- **`RT-CBL-ZERO-DIVISOR-NAN`**: Replace Cobol.divide NaN propagation with standard Java BigDecimal.divide + explicit zero check. *(Guard: Add a unit test confirming divisors are non-zero (or handled by ON SIZE ERROR).)*
- **`RT-CBL-OSVS-INTERMEDIATE-ALIGN`**: Drop Cobol.align intermediate truncation and use standard BigDecimal expression evaluation. *(Guard: Verify intermediate scales do not rely on OS/VS alignment truncation.)*
- **`RT-CBL-COMPARE-FIGURATIVE`**: Replace Cobol.compare / Cobol.compareFigurative with plain Java String.equals / String.compareTo. *(Guard: Add a unit test asserting compared alphanumeric fields contain no LOW-VALUES (0x00) or HIGH-VALUES (0xFF).)*

## Quirks That Fired (Keep cobolrt semantics)

- **`RT-NUM-TRUNC-BINARY`** (24 hits): A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold
- **`RT-NUM-ZONED-OVERPUNCH`** (18 hits): A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / -

## Per-Program Call-Site Analysis: `HCV1BA01`

- **Source:** `health-hcv1ba01/port/service/Hcv1ba01Service.java`
- **Scanned `cobolrt` call sites:** 38 (12 safe to simplify, 26 keep `cobolrt`)

### Suggested Simplifications

| Line | Method | Category | Replacement | Evidence | Test to keep |
|---:|---|---|---|---|---|
| 242 | `in_Hcavdb01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (782 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 245 | `in_Hcavdb01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (782 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 265 | `in_HcazerrsDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (782 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 282 | `in_Hcv1ba01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (782 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 285 | `in_Hcv1ba01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (782 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 348 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (782 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 349 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (782 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 460 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (782 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 462 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (782 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 468 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (782 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 547 | `p3` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (782 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 549 | `p3` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (782 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |

### Call Sites Keeping `cobolrt` Semantics

| Line | Method | Category | Evidence |
|---:|---|---|---|
| 243 | `in_Hcavdb01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=24, RT-NUM-ZONED-OVERPUNCH=18 |
| 244 | `in_Hcavdb01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=24, RT-NUM-ZONED-OVERPUNCH=18 |
| 283 | `in_Hcv1ba01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=24, RT-NUM-ZONED-OVERPUNCH=18 |
| 284 | `in_Hcv1ba01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=24, RT-NUM-ZONED-OVERPUNCH=18 |
| 350 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=24 |
| 352 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=24 |
| 353 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=24 |
| 385 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=24 |
| 464 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=24, RT-NUM-ZONED-OVERPUNCH=18 |
| 477 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=24, RT-NUM-ZONED-OVERPUNCH=18 |
| 479 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=24 |
| 484 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=24 |
| 488 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=24, RT-NUM-ZONED-OVERPUNCH=18 |
| 529 | `p2` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=24 |
| 530 | `p2` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=24 |
| 542 | `p3` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=24 |
| 544 | `p3` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=18 |
| 545 | `p3` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=18 |
| 561 | `p3` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=24 |
| 562 | `p3` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=24 |
| 572 | `p3` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=18 |
| 584 | `p3` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=24 |
| 585 | `p3` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=24 |
| 592 | `p3` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=18 |
| 604 | `p3` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=24 |
| 605 | `p3` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=24 |
