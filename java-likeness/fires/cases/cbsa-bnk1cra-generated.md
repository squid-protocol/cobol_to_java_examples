# cobolrt Rule Evidence & Exit-Route Report — BNK1CRA

**Format:** `cobolrt-exit-route/1`  
**Evidence summary:** uses 6 rules; 2 DIFFERS, 4 MATCHED; differs: RT-CBL-MOVE-SAME-ZONED-SHAPE, RT-NUM-BINARY-BYTE-ORDER

## Exercised Rules (#4713)

| Rule ID | Hits | Status | Calibration | Title |
|---|---:|---|---|---|
| `RT-CBL-COMPARE-FIGURATIVE` | 82 | MATCHED | uncalibrated | An item against a figurative constant: the constant's character repeated to the item's length (ZERO against a numeric item: by value) |
| `RT-CBL-MOVE-SAME-ZONED-SHAPE` | 84 | DIFFERS | uncalibrated | A MOVE between zoned items of one shape (digits, scale, sign, sign position, size) copies the bytes: a non-digit travels as it is, no sign rewrite |
| `RT-NUM-BINARY-BYTE-ORDER` | 6856 | DIFFERS | uncalibrated | A COMP / COMP-4 / BINARY item is big-endian two's complement; a COMP-5 item is in the oracle's native (little-endian) order by default, z/OS's big-endian order under the per-run switch (#7646) |
| `RT-NUM-PACKED-SIGN` | 1026 | MATCHED | uncalibrated | A packed item: two digits a byte, the last nibble the sign (D and B negative), written C / D signed and F unsigned |
| `RT-NUM-TRUNC-BINARY` | 6 | MATCHED | uncalibrated | A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold |
| `RT-NUM-ZONED-OVERPUNCH` | 762 | MATCHED | uncalibrated | A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / - |

## Safe Plain-Java Simplifications (#4716 — 0 quirk hits)

- **`RT-NUM-NONDIGIT-GET-SIGN`**: Lift zoned numeric fields to plain Java long/BigDecimal without Zoned byte-level sign repair. *(Guard: Validate incoming record fields contain only ASCII/EBCDIC digits at boundary ingest.)*
- **`RT-NUM-NONDIGIT-ARITHMETIC`**: Use plain BigDecimal/long arithmetic instead of Zoned.operand non-digit emulation. *(Guard: Keep a boundary digit-validation test on arithmetic inputs.)*
- **`RT-NUM-NONDIGIT-COMPARE`**: Use plain BigDecimal.compareTo / Long.compare instead of Zoned.compareValue. *(Guard: Keep a boundary digit-validation test on compared fields.)*
- **`RT-CBL-MOVE-NONDIGIT`**: Replace Cobol.move on zoned items with typed Java field/DTO assignment. *(Guard: Verify no spaces/letters are moved into numeric receivers.)*
- **`RT-CBL-ZERO-DIVISOR-NAN`**: Replace Cobol.divide NaN propagation with standard Java BigDecimal.divide + explicit zero check. *(Guard: Add a unit test confirming divisors are non-zero (or handled by ON SIZE ERROR).)*
- **`RT-CBL-OSVS-INTERMEDIATE-ALIGN`**: Drop Cobol.align intermediate truncation and use standard BigDecimal expression evaluation. *(Guard: Verify intermediate scales do not rely on OS/VS alignment truncation.)*

## Quirks That Fired (Keep cobolrt semantics)

- **`RT-NUM-TRUNC-BINARY`** (6 hits): A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold
- **`RT-NUM-ZONED-OVERPUNCH`** (762 hits): A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / -
- **`RT-CBL-COMPARE-FIGURATIVE`** (82 hits): An item against a figurative constant: the constant's character repeated to the item's length (ZERO against a numeric item: by value)

## Per-Program Call-Site Analysis: `BNK1CRA`

- **Source:** `cbsa-bnk1cra-generated/port/service/Bnk1craService.java`
- **Scanned `cobolrt` call sites:** 243 (95 safe to simplify, 148 keep `cobolrt`)

### Suggested Simplifications

| Line | Method | Category | Replacement | Evidence | Test to keep |
|---:|---|---|---|---|---|
| 384 | `in_Bnk1craWsCommArea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 385 | `in_Bnk1craWsCommArea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 407 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 408 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 409 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 410 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 411 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 412 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 416 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 444 | `in_DbcrfunDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 449 | `in_DbcrfunDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 450 | `in_DbcrfunDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 451 | `in_DbcrfunDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 452 | `in_DbcrfunDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 454 | `in_DbcrfunDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 455 | `in_DbcrfunDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 568 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 569 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 575 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 576 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 577 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 578 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 579 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 580 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 581 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 582 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 583 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 584 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 585 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 586 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 587 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 588 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 589 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 590 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 591 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 592 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 593 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 594 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 595 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 596 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 597 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 598 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 599 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 600 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 601 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 602 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 603 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 604 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 605 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 606 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 607 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 608 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 609 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 610 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 816 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 827 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 829 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 864 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 868 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 874 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 903 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1021 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1025 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1031 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1060 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1097 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1106 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1115 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1154 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1217 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1221 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1227 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1256 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1302 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1305 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1313 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1315 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1387 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1391 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1397 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1426 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1491 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1495 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1501 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1530 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1595 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1599 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1605 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1634 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1692 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1696 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1702 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1731 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1784 | `p25` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1809 | `p25` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8816 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |

### Call Sites Keeping `cobolrt` Semantics

| Line | Method | Category | Evidence |
|---:|---|---|---|
| 386 | `in_Bnk1craWsCommArea` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=762 |
| 405 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=6 |
| 406 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=762 |
| 413 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=762 |
| 414 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=762 |
| 415 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=762 |
| 445 | `in_DbcrfunDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=762 |
| 446 | `in_DbcrfunDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=762 |
| 447 | `in_DbcrfunDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=762 |
| 448 | `in_DbcrfunDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=762 |
| 453 | `in_DbcrfunDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=6 |
| 570 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 572 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 573 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 645 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 774 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=6 |
| 779 | `p1` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=82 |
| 781 | `p1` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=82 |
| 785 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 786 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 787 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 788 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 789 | `p1` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=82 |
| 796 | `p1` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=82 |
| 799 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 800 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 809 | `p1` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=82 |
| 818 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=6 |
| 831 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=762 |
| 836 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 837 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 838 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 839 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 856 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=762 |
| 858 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=762 |
| 862 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=762 |
| 872 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=6 |
| 892 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 893 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 905 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=762 |
| 907 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=762 |
| 993 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 994 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 995 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 996 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1013 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=762 |
| 1015 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=762 |
| 1019 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=762 |
| 1029 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1049 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1050 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1062 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=762 |
| 1064 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=762 |
| 1088 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1089 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1113 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=82 |
| 1156 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=762 |
| 1158 | `p13` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=82 |
| 1161 | `p13` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1164 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=762 |
| 1171 | `p13` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1172 | `p13` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1173 | `p13` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1189 | `p13` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1190 | `p13` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1191 | `p13` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1192 | `p13` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1209 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=762 |
| 1211 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=762 |
| 1215 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=762 |
| 1225 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1245 | `p13` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1246 | `p13` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1258 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=762 |
| 1260 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=762 |
| 1265 | `p13` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=82 |
| 1269 | `p13` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=82 |
| 1276 | `p13` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=82 |
| 1283 | `p13` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=82 |
| 1307 | `p13` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=762 |
| 1309 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=762 |
| 1311 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=762 |
| 1359 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1360 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1361 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1362 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1379 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=762 |
| 1381 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=762 |
| 1385 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=762 |
| 1395 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1415 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1416 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1428 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=762 |
| 1430 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=762 |
| 1463 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1464 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1465 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1466 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1483 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=762 |
| 1485 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=762 |
| 1489 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=762 |
| 1499 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1519 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1520 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1532 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=762 |
| 1534 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=762 |
| 1567 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1568 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1569 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1570 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1587 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=762 |
| 1589 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=762 |
| 1593 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=762 |
| 1603 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1623 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1624 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1636 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=762 |
| 1638 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=762 |
| 1664 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1665 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1666 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1667 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1684 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=762 |
| 1686 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=762 |
| 1690 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=762 |
| 1700 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1720 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1721 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1733 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=762 |
| 1735 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=762 |
| 1780 | `p25` | `move` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1788 | `p25` | `move` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1796 | `p25` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1813 | `p25` | `move` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1819 | `p25` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1831 | `p25` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1838 | `p25` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=762 |
| 1843 | `p25` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1858 | `p25` | `move` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1871 | `p25` | `move` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1888 | `p25` | `move` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1907 | `p25` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1919 | `p25` | `move` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1927 | `p25` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1937 | `p25` | `move` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1963 | `p28` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1965 | `p28` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=762 |
| 1966 | `p28` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=762 |
