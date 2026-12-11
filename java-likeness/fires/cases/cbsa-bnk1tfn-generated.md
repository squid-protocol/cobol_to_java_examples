# cobolrt Rule Evidence & Exit-Route Report — BNK1TFN

**Format:** `cobolrt-exit-route/1`  
**Evidence summary:** uses 6 rules; 2 DIFFERS, 4 MATCHED; differs: RT-CBL-MOVE-SAME-ZONED-SHAPE, RT-NUM-BINARY-BYTE-ORDER

## Exercised Rules (#4713)

| Rule ID | Hits | Status | Calibration | Title |
|---|---:|---|---|---|
| `RT-CBL-COMPARE-FIGURATIVE` | 114 | MATCHED | uncalibrated | An item against a figurative constant: the constant's character repeated to the item's length (ZERO against a numeric item: by value) |
| `RT-CBL-MOVE-SAME-ZONED-SHAPE` | 264 | DIFFERS | uncalibrated | A MOVE between zoned items of one shape (digits, scale, sign, sign position, size) copies the bytes: a non-digit travels as it is, no sign rewrite |
| `RT-NUM-BINARY-BYTE-ORDER` | 8478 | DIFFERS | uncalibrated | A COMP / COMP-4 / BINARY item is big-endian two's complement; a COMP-5 item is in the oracle's native (little-endian) order by default, z/OS's big-endian order under the per-run switch (#7646) |
| `RT-NUM-PACKED-SIGN` | 1330 | MATCHED | uncalibrated | A packed item: two digits a byte, the last nibble the sign (D and B negative), written C / D signed and F unsigned |
| `RT-NUM-TRUNC-BINARY` | 2 | MATCHED | uncalibrated | A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold |
| `RT-NUM-ZONED-OVERPUNCH` | 672 | MATCHED | uncalibrated | A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / - |

## Safe Plain-Java Simplifications (#4716 — 0 quirk hits)

- **`RT-NUM-NONDIGIT-GET-SIGN`**: Lift zoned numeric fields to plain Java long/BigDecimal without Zoned byte-level sign repair. *(Guard: Validate incoming record fields contain only ASCII/EBCDIC digits at boundary ingest.)*
- **`RT-NUM-NONDIGIT-ARITHMETIC`**: Use plain BigDecimal/long arithmetic instead of Zoned.operand non-digit emulation. *(Guard: Keep a boundary digit-validation test on arithmetic inputs.)*
- **`RT-NUM-NONDIGIT-COMPARE`**: Use plain BigDecimal.compareTo / Long.compare instead of Zoned.compareValue. *(Guard: Keep a boundary digit-validation test on compared fields.)*
- **`RT-CBL-MOVE-NONDIGIT`**: Replace Cobol.move on zoned items with typed Java field/DTO assignment. *(Guard: Verify no spaces/letters are moved into numeric receivers.)*
- **`RT-CBL-ZERO-DIVISOR-NAN`**: Replace Cobol.divide NaN propagation with standard Java BigDecimal.divide + explicit zero check. *(Guard: Add a unit test confirming divisors are non-zero (or handled by ON SIZE ERROR).)*
- **`RT-CBL-OSVS-INTERMEDIATE-ALIGN`**: Drop Cobol.align intermediate truncation and use standard BigDecimal expression evaluation. *(Guard: Verify intermediate scales do not rely on OS/VS alignment truncation.)*

## Quirks That Fired (Keep cobolrt semantics)

- **`RT-NUM-TRUNC-BINARY`** (2 hits): A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold
- **`RT-NUM-ZONED-OVERPUNCH`** (672 hits): A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / -
- **`RT-CBL-COMPARE-FIGURATIVE`** (114 hits): An item against a figurative constant: the constant's character repeated to the item's length (ZERO against a numeric item: by value)

## Per-Program Call-Site Analysis: `BNK1TFN`

- **Source:** `cbsa-bnk1tfn-generated/port/service/Bnk1tfnService.java`
- **Scanned `cobolrt` call sites:** 254 (92 safe to simplify, 162 keep `cobolrt`)

### Suggested Simplifications

| Line | Method | Category | Replacement | Evidence | Test to keep |
|---:|---|---|---|---|---|
| 444 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 445 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 446 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 447 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 448 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 449 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 453 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 490 | `in_XfrfunDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 491 | `in_XfrfunDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 612 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 613 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 619 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 620 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 621 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 622 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 623 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 624 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 625 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 626 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 627 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 628 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 629 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 630 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 631 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 632 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 633 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 634 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 635 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 636 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 637 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 638 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 639 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 640 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 641 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 642 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 643 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 644 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 645 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 646 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 647 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 648 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 649 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 650 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 651 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 652 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 653 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 654 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 937 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 974 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 978 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 984 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1013 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1146 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1150 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1156 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1185 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1222 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1240 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1249 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1258 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1300 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1342 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1346 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1352 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1381 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1406 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1408 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1410 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1412 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1465 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1484 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1486 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1488 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1490 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1572 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1576 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1582 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1611 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1686 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1690 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1696 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1725 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1800 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1804 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1810 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1839 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1897 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1901 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1907 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1936 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1987 | `p25` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2025 | `p25` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (10860 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |

### Call Sites Keeping `cobolrt` Semantics

| Line | Method | Category | Evidence |
|---:|---|---|---|
| 421 | `in_Bnk1tfnWsCommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=672 |
| 422 | `in_Bnk1tfnWsCommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=672 |
| 423 | `in_Bnk1tfnWsCommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=672 |
| 442 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 443 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=672 |
| 450 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=672 |
| 451 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=672 |
| 452 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=672 |
| 481 | `in_XfrfunDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=672 |
| 482 | `in_XfrfunDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=672 |
| 483 | `in_XfrfunDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=672 |
| 484 | `in_XfrfunDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=672 |
| 485 | `in_XfrfunDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=672 |
| 486 | `in_XfrfunDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=672 |
| 487 | `in_XfrfunDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=672 |
| 488 | `in_XfrfunDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=672 |
| 489 | `in_XfrfunDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=672 |
| 614 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 616 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 617 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 689 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 900 | `p1` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=114 |
| 902 | `p1` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=114 |
| 906 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 907 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 908 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 909 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 910 | `p1` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=114 |
| 917 | `p1` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=114 |
| 920 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 921 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 930 | `p1` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=114 |
| 946 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 947 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 948 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 949 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 966 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=672 |
| 968 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=672 |
| 972 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=672 |
| 982 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1002 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1003 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1015 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=672 |
| 1017 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=672 |
| 1118 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1119 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1120 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1121 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1138 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=672 |
| 1140 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=672 |
| 1144 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=672 |
| 1154 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1174 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1175 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1187 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=672 |
| 1189 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=672 |
| 1213 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1214 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1231 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1232 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1247 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=114 |
| 1256 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=114 |
| 1296 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=672 |
| 1298 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=672 |
| 1302 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=672 |
| 1314 | `p13` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1315 | `p13` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1316 | `p13` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1317 | `p13` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1334 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=672 |
| 1336 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=672 |
| 1340 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=672 |
| 1350 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1370 | `p13` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1371 | `p13` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1383 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=672 |
| 1385 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=672 |
| 1390 | `p13` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=672 |
| 1392 | `p13` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=672 |
| 1394 | `p13` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=672 |
| 1396 | `p13` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=672 |
| 1414 | `p13` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=114 |
| 1418 | `p13` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=114 |
| 1425 | `p13` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=114 |
| 1432 | `p13` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=114 |
| 1437 | `p13` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=114 |
| 1454 | `p13` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=114 |
| 1468 | `p13` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=672 |
| 1470 | `p13` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=672 |
| 1472 | `p13` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=672 |
| 1474 | `p13` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=672 |
| 1476 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=672 |
| 1478 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=672 |
| 1480 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=672 |
| 1482 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=672 |
| 1544 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1545 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1546 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1547 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1564 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=672 |
| 1566 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=672 |
| 1570 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=672 |
| 1580 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1600 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1601 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1613 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=672 |
| 1615 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=672 |
| 1658 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1659 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1660 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1661 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1678 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=672 |
| 1680 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=672 |
| 1684 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=672 |
| 1694 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1714 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1715 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1727 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=672 |
| 1729 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=672 |
| 1772 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1773 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1774 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1775 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1792 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=672 |
| 1794 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=672 |
| 1798 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=672 |
| 1808 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1828 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1829 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1841 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=672 |
| 1843 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=672 |
| 1869 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1870 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1871 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1872 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1889 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=672 |
| 1891 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=672 |
| 1895 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=672 |
| 1905 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1925 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1926 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1938 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=672 |
| 1940 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=672 |
| 1991 | `p25` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 1999 | `p25` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 2009 | `p25` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 2029 | `p25` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 2035 | `p25` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 2047 | `p25` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 2054 | `p25` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=672 |
| 2059 | `p25` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 2075 | `p25` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 2088 | `p25` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 2101 | `p25` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 2118 | `p25` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 2137 | `p25` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 2149 | `p25` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 2157 | `p25` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 2167 | `p25` | `move` | fired: RT-NUM-TRUNC-BINARY=2 |
| 2193 | `p28` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=2 |
| 2195 | `p28` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=672 |
| 2196 | `p28` | `move` | fired: RT-NUM-TRUNC-BINARY=2, RT-NUM-ZONED-OVERPUNCH=672 |
