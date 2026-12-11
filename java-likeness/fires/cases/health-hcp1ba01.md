# cobolrt Rule Evidence & Exit-Route Report — HCP1BA01

**Format:** `cobolrt-exit-route/1`  
**Evidence summary:** uses 4 rules; 1 DIFFERS, 3 MATCHED; differs: RT-NUM-BINARY-BYTE-ORDER

## Exercised Rules (#4713)

| Rule ID | Hits | Status | Calibration | Title |
|---|---:|---|---|---|
| `RT-NUM-BINARY-BYTE-ORDER` | 916 | DIFFERS | uncalibrated | A COMP / COMP-4 / BINARY item is big-endian two's complement; a COMP-5 item is in the oracle's native (little-endian) order by default, z/OS's big-endian order under the per-run switch (#7646) |
| `RT-NUM-PACKED-SIGN` | 162 | MATCHED | uncalibrated | A packed item: two digits a byte, the last nibble the sign (D and B negative), written C / D signed and F unsigned |
| `RT-NUM-TRUNC-BINARY` | 42 | MATCHED | uncalibrated | A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold |
| `RT-NUM-ZONED-OVERPUNCH` | 34 | MATCHED | uncalibrated | A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / - |

## Safe Plain-Java Simplifications (#4716 — 0 quirk hits)

- **`RT-NUM-NONDIGIT-GET-SIGN`**: Lift zoned numeric fields to plain Java long/BigDecimal without Zoned byte-level sign repair. *(Guard: Validate incoming record fields contain only ASCII/EBCDIC digits at boundary ingest.)*
- **`RT-NUM-NONDIGIT-ARITHMETIC`**: Use plain BigDecimal/long arithmetic instead of Zoned.operand non-digit emulation. *(Guard: Keep a boundary digit-validation test on arithmetic inputs.)*
- **`RT-NUM-NONDIGIT-COMPARE`**: Use plain BigDecimal.compareTo / Long.compare instead of Zoned.compareValue. *(Guard: Keep a boundary digit-validation test on compared fields.)*
- **`RT-CBL-MOVE-NONDIGIT`**: Replace Cobol.move on zoned items with typed Java field/DTO assignment. *(Guard: Verify no spaces/letters are moved into numeric receivers.)*
- **`RT-CBL-ZERO-DIVISOR-NAN`**: Replace Cobol.divide NaN propagation with standard Java BigDecimal.divide + explicit zero check. *(Guard: Add a unit test confirming divisors are non-zero (or handled by ON SIZE ERROR).)*
- **`RT-CBL-OSVS-INTERMEDIATE-ALIGN`**: Drop Cobol.align intermediate truncation and use standard BigDecimal expression evaluation. *(Guard: Verify intermediate scales do not rely on OS/VS alignment truncation.)*
- **`RT-CBL-COMPARE-FIGURATIVE`**: Replace Cobol.compare / Cobol.compareFigurative with plain Java String.equals / String.compareTo. *(Guard: Add a unit test asserting compared alphanumeric fields contain no LOW-VALUES (0x00) or HIGH-VALUES (0xFF).)*

## Quirks That Fired (Keep cobolrt semantics)

- **`RT-NUM-TRUNC-BINARY`** (42 hits): A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold
- **`RT-NUM-ZONED-OVERPUNCH`** (34 hits): A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / -

## Per-Program Call-Site Analysis: `HCP1BA01`

- **Source:** `health-hcp1ba01/port/service/Hcp1ba01Service.java`
- **Scanned `cobolrt` call sites:** 44 (14 safe to simplify, 30 keep `cobolrt`)

### Suggested Simplifications

| Line | Method | Category | Replacement | Evidence | Test to keep |
|---:|---|---|---|---|---|
| 244 | `in_Hcapdb01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1154 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 247 | `in_Hcapdb01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1154 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 267 | `in_Hcapdb02Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1154 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 270 | `in_Hcapdb02Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1154 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 290 | `in_HcazerrsDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1154 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 307 | `in_Hcp1ba01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1154 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 310 | `in_Hcp1ba01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1154 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 374 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1154 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 375 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1154 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 491 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1154 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 493 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1154 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 499 | `p0` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1154 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 604 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1154 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 606 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (1154 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |

### Call Sites Keeping `cobolrt` Semantics

| Line | Method | Category | Evidence |
|---:|---|---|---|
| 245 | `in_Hcapdb01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=42, RT-NUM-ZONED-OVERPUNCH=34 |
| 246 | `in_Hcapdb01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=42, RT-NUM-ZONED-OVERPUNCH=34 |
| 268 | `in_Hcapdb02Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=42, RT-NUM-ZONED-OVERPUNCH=34 |
| 269 | `in_Hcapdb02Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=42, RT-NUM-ZONED-OVERPUNCH=34 |
| 308 | `in_Hcp1ba01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=42, RT-NUM-ZONED-OVERPUNCH=34 |
| 309 | `in_Hcp1ba01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=42, RT-NUM-ZONED-OVERPUNCH=34 |
| 376 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=42 |
| 378 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=42 |
| 379 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=42 |
| 415 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=42 |
| 495 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=42, RT-NUM-ZONED-OVERPUNCH=34 |
| 508 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=42, RT-NUM-ZONED-OVERPUNCH=34 |
| 510 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=42 |
| 515 | `p0` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=42 |
| 519 | `p0` | `move` | fired: RT-NUM-TRUNC-BINARY=42, RT-NUM-ZONED-OVERPUNCH=34 |
| 563 | `p2` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=42 |
| 564 | `p2` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=42 |
| 586 | `p3` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=42 |
| 587 | `p3` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=42 |
| 599 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=42 |
| 601 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=34 |
| 602 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=34 |
| 618 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=42 |
| 619 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=42 |
| 629 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=34 |
| 641 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=42 |
| 642 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=42 |
| 649 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=34 |
| 661 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=42 |
| 662 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=42 |
