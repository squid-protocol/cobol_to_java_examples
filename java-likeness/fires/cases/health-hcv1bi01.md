# cobolrt Rule Evidence & Exit-Route Report — HCV1BI01

**Format:** `cobolrt-exit-route/1`  
**Evidence summary:** uses 4 rules; 1 DIFFERS, 3 MATCHED; differs: RT-NUM-BINARY-BYTE-ORDER

## Exercised Rules (#4713)

| Rule ID | Hits | Status | Calibration | Title |
|---|---:|---|---|---|
| `RT-NUM-BINARY-BYTE-ORDER` | 268 | DIFFERS | uncalibrated | A COMP / COMP-4 / BINARY item is big-endian two's complement; a COMP-5 item is in the oracle's native (little-endian) order by default, z/OS's big-endian order under the per-run switch (#7646) |
| `RT-NUM-PACKED-SIGN` | 78 | MATCHED | uncalibrated | A packed item: two digits a byte, the last nibble the sign (D and B negative), written C / D signed and F unsigned |
| `RT-NUM-TRUNC-BINARY` | 22 | MATCHED | uncalibrated | A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold |
| `RT-NUM-ZONED-OVERPUNCH` | 22 | MATCHED | uncalibrated | A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / - |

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
- **`RT-NUM-ZONED-OVERPUNCH`** (22 hits): A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / -

## Per-Program Call-Site Analysis: `HCV1BI01`

- **Source:** `health-hcv1bi01/port/service/Hcv1bi01Service.java`
- **Scanned `cobolrt` call sites:** 39 (12 safe to simplify, 27 keep `cobolrt`)

### Suggested Simplifications

| Line | Method | Category | Replacement | Evidence | Test to keep |
|---:|---|---|---|---|---|
| 246 | `in_Hcivdb01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (390 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 249 | `in_Hcivdb01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (390 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 269 | `in_HcazerrsDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (390 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 286 | `in_Hcv1bi01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (390 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 289 | `in_Hcv1bi01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (390 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 353 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (390 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 354 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (390 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 466 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (390 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 468 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (390 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 474 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (390 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 553 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (390 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 555 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (390 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |

### Call Sites Keeping `cobolrt` Semantics

| Line | Method | Category | Evidence |
|---:|---|---|---|
| 247 | `in_Hcivdb01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=22, RT-NUM-ZONED-OVERPUNCH=22 |
| 248 | `in_Hcivdb01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=22, RT-NUM-ZONED-OVERPUNCH=22 |
| 287 | `in_Hcv1bi01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=22, RT-NUM-ZONED-OVERPUNCH=22 |
| 288 | `in_Hcv1bi01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=22, RT-NUM-ZONED-OVERPUNCH=22 |
| 355 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 357 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 358 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 390 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 470 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=22, RT-NUM-ZONED-OVERPUNCH=22 |
| 483 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=22, RT-NUM-ZONED-OVERPUNCH=22 |
| 485 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=22 |
| 490 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 494 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=22, RT-NUM-ZONED-OVERPUNCH=22 |
| 501 | `p0` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=22 |
| 535 | `p3` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 536 | `p3` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 548 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 550 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=22 |
| 551 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=22 |
| 567 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 568 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 578 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=22 |
| 590 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 591 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 598 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=22 |
| 610 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
| 611 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=22 |
