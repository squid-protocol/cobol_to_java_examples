# cobolrt Rule Evidence & Exit-Route Report — HCP1PL01

**Format:** `cobolrt-exit-route/1`  
**Evidence summary:** uses 5 rules; 1 DIFFERS, 4 MATCHED; differs: RT-NUM-BINARY-BYTE-ORDER

## Exercised Rules (#4713)

| Rule ID | Hits | Status | Calibration | Title |
|---|---:|---|---|---|
| `RT-CBL-COMPARE-FIGURATIVE` | 10 | MATCHED | uncalibrated | An item against a figurative constant: the constant's character repeated to the item's length (ZERO against a numeric item: by value) |
| `RT-NUM-BINARY-BYTE-ORDER` | 2828 | DIFFERS | uncalibrated | A COMP / COMP-4 / BINARY item is big-endian two's complement; a COMP-5 item is in the oracle's native (little-endian) order by default, z/OS's big-endian order under the per-run switch (#7646) |
| `RT-NUM-PACKED-SIGN` | 282 | MATCHED | uncalibrated | A packed item: two digits a byte, the last nibble the sign (D and B negative), written C / D signed and F unsigned |
| `RT-NUM-TRUNC-BINARY` | 54 | MATCHED | uncalibrated | A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold |
| `RT-NUM-ZONED-OVERPUNCH` | 46 | MATCHED | uncalibrated | A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / - |

## Safe Plain-Java Simplifications (#4716 — 0 quirk hits)

- **`RT-NUM-NONDIGIT-GET-SIGN`**: Lift zoned numeric fields to plain Java long/BigDecimal without Zoned byte-level sign repair. *(Guard: Validate incoming record fields contain only ASCII/EBCDIC digits at boundary ingest.)*
- **`RT-NUM-NONDIGIT-ARITHMETIC`**: Use plain BigDecimal/long arithmetic instead of Zoned.operand non-digit emulation. *(Guard: Keep a boundary digit-validation test on arithmetic inputs.)*
- **`RT-NUM-NONDIGIT-COMPARE`**: Use plain BigDecimal.compareTo / Long.compare instead of Zoned.compareValue. *(Guard: Keep a boundary digit-validation test on compared fields.)*
- **`RT-CBL-MOVE-NONDIGIT`**: Replace Cobol.move on zoned items with typed Java field/DTO assignment. *(Guard: Verify no spaces/letters are moved into numeric receivers.)*
- **`RT-CBL-ZERO-DIVISOR-NAN`**: Replace Cobol.divide NaN propagation with standard Java BigDecimal.divide + explicit zero check. *(Guard: Add a unit test confirming divisors are non-zero (or handled by ON SIZE ERROR).)*
- **`RT-CBL-OSVS-INTERMEDIATE-ALIGN`**: Drop Cobol.align intermediate truncation and use standard BigDecimal expression evaluation. *(Guard: Verify intermediate scales do not rely on OS/VS alignment truncation.)*

## Quirks That Fired (Keep cobolrt semantics)

- **`RT-NUM-TRUNC-BINARY`** (54 hits): A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold
- **`RT-NUM-ZONED-OVERPUNCH`** (46 hits): A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / -
- **`RT-CBL-COMPARE-FIGURATIVE`** (10 hits): An item against a figurative constant: the constant's character repeated to the item's length (ZERO against a numeric item: by value)

## Per-Program Call-Site Analysis: `HCP1PL01`

- **Source:** `health-hcp1pl01/port/service/Hcp1bi01Service.java`
- **Scanned `cobolrt` call sites:** 39 (12 safe to simplify, 27 keep `cobolrt`)

### Suggested Simplifications

| Line | Method | Category | Replacement | Evidence | Test to keep |
|---:|---|---|---|---|---|
| 246 | `in_Hcipdb01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3220 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 249 | `in_Hcipdb01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3220 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 269 | `in_HcazerrsDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3220 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 286 | `in_Hcp1bi01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3220 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 289 | `in_Hcp1bi01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3220 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 353 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3220 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 354 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3220 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 466 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3220 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 468 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3220 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 474 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3220 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 553 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3220 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 555 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3220 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |

### Call Sites Keeping `cobolrt` Semantics

| Line | Method | Category | Evidence |
|---:|---|---|---|
| 247 | `in_Hcipdb01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=54, RT-NUM-ZONED-OVERPUNCH=46 |
| 248 | `in_Hcipdb01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=54, RT-NUM-ZONED-OVERPUNCH=46 |
| 287 | `in_Hcp1bi01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=54, RT-NUM-ZONED-OVERPUNCH=46 |
| 288 | `in_Hcp1bi01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=54, RT-NUM-ZONED-OVERPUNCH=46 |
| 355 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=54 |
| 357 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=54 |
| 358 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=54 |
| 390 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=54 |
| 470 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=54, RT-NUM-ZONED-OVERPUNCH=46 |
| 483 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=54, RT-NUM-ZONED-OVERPUNCH=46 |
| 485 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=54 |
| 490 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=54 |
| 494 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=54, RT-NUM-ZONED-OVERPUNCH=46 |
| 501 | `p0` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=46 |
| 535 | `p3` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=54 |
| 536 | `p3` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=54 |
| 548 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=54 |
| 550 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=46 |
| 551 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=46 |
| 567 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=54 |
| 568 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=54 |
| 578 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=46 |
| 590 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=54 |
| 591 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=54 |
| 598 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=46 |
| 610 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=54 |
| 611 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=54 |
