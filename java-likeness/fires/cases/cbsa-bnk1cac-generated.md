# cobolrt Rule Evidence & Exit-Route Report — BNK1CAC

**Format:** `cobolrt-exit-route/1`  
**Evidence summary:** uses 6 rules; 2 DIFFERS, 4 MATCHED; differs: RT-CBL-MOVE-SAME-ZONED-SHAPE, RT-NUM-BINARY-BYTE-ORDER

## Exercised Rules (#4713)

| Rule ID | Hits | Status | Calibration | Title |
|---|---:|---|---|---|
| `RT-CBL-COMPARE-FIGURATIVE` | 106 | MATCHED | uncalibrated | An item against a figurative constant: the constant's character repeated to the item's length (ZERO against a numeric item: by value) |
| `RT-CBL-MOVE-SAME-ZONED-SHAPE` | 1108 | DIFFERS | uncalibrated | A MOVE between zoned items of one shape (digits, scale, sign, sign position, size) copies the bytes: a non-digit travels as it is, no sign rewrite |
| `RT-NUM-BINARY-BYTE-ORDER` | 18382 | DIFFERS | uncalibrated | A COMP / COMP-4 / BINARY item is big-endian two's complement; a COMP-5 item is in the oracle's native (little-endian) order by default, z/OS's big-endian order under the per-run switch (#7646) |
| `RT-NUM-PACKED-SIGN` | 2828 | MATCHED | uncalibrated | A packed item: two digits a byte, the last nibble the sign (D and B negative), written C / D signed and F unsigned |
| `RT-NUM-TRUNC-BINARY` | 16 | MATCHED | uncalibrated | A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold |
| `RT-NUM-ZONED-OVERPUNCH` | 708 | MATCHED | uncalibrated | A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / - |

## Safe Plain-Java Simplifications (#4716 — 0 quirk hits)

- **`RT-NUM-NONDIGIT-GET-SIGN`**: Lift zoned numeric fields to plain Java long/BigDecimal without Zoned byte-level sign repair. *(Guard: Validate incoming record fields contain only ASCII/EBCDIC digits at boundary ingest.)*
- **`RT-NUM-NONDIGIT-ARITHMETIC`**: Use plain BigDecimal/long arithmetic instead of Zoned.operand non-digit emulation. *(Guard: Keep a boundary digit-validation test on arithmetic inputs.)*
- **`RT-NUM-NONDIGIT-COMPARE`**: Use plain BigDecimal.compareTo / Long.compare instead of Zoned.compareValue. *(Guard: Keep a boundary digit-validation test on compared fields.)*
- **`RT-CBL-MOVE-NONDIGIT`**: Replace Cobol.move on zoned items with typed Java field/DTO assignment. *(Guard: Verify no spaces/letters are moved into numeric receivers.)*
- **`RT-CBL-ZERO-DIVISOR-NAN`**: Replace Cobol.divide NaN propagation with standard Java BigDecimal.divide + explicit zero check. *(Guard: Add a unit test confirming divisors are non-zero (or handled by ON SIZE ERROR).)*
- **`RT-CBL-OSVS-INTERMEDIATE-ALIGN`**: Drop Cobol.align intermediate truncation and use standard BigDecimal expression evaluation. *(Guard: Verify intermediate scales do not rely on OS/VS alignment truncation.)*

## Quirks That Fired (Keep cobolrt semantics)

- **`RT-NUM-TRUNC-BINARY`** (16 hits): A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold
- **`RT-NUM-ZONED-OVERPUNCH`** (708 hits): A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / -
- **`RT-CBL-COMPARE-FIGURATIVE`** (106 hits): An item against a figurative constant: the constant's character repeated to the item's length (ZERO against a numeric item: by value)

## Per-Program Call-Site Analysis: `BNK1CAC`

- **Source:** `cbsa-bnk1cac-generated/port/service/Bnk1cacService.java`
- **Scanned `cobolrt` call sites:** 303 (107 safe to simplify, 196 keep `cobolrt`)

### Suggested Simplifications

| Line | Method | Category | Replacement | Evidence | Test to keep |
|---:|---|---|---|---|---|
| 436 | `in_Bnk1cacWsCommArea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 460 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 461 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 462 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 463 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 464 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 465 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 469 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 497 | `in_CreaccDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 501 | `in_CreaccDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 509 | `in_CreaccDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 510 | `in_CreaccDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 620 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 621 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 627 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 628 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 629 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 630 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 631 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 632 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 633 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 634 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 635 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 636 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 637 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 638 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 639 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 640 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 641 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 642 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 643 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 644 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 645 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 646 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 647 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 648 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 649 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 650 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 651 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 652 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 653 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 654 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 655 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 656 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 657 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 658 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 659 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 660 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 661 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 662 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 873 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 884 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 910 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 937 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 941 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 947 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1100 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1127 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1131 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1137 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1236 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1240 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1246 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1250 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1254 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1260 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1264 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1268 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1272 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1278 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1282 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1286 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1294 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1439 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1466 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1479 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1518 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1520 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1528 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1547 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1570 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1597 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1601 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1607 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1643 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1673 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1679 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1707 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1709 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1714 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1718 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1797 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1824 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1828 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1834 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1923 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1950 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1954 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1960 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2049 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2076 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2080 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2086 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2146 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2173 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2177 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2183 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (23148 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |

### Call Sites Keeping `cobolrt` Semantics

| Line | Method | Category | Evidence |
|---:|---|---|---|
| 435 | `in_Bnk1cacWsCommArea` | `move` | fired: RT-NUM-TRUNC-BINARY=16, RT-NUM-ZONED-OVERPUNCH=708 |
| 437 | `in_Bnk1cacWsCommArea` | `move` | fired: RT-NUM-TRUNC-BINARY=16, RT-NUM-ZONED-OVERPUNCH=708 |
| 438 | `in_Bnk1cacWsCommArea` | `move` | fired: RT-NUM-TRUNC-BINARY=16, RT-NUM-ZONED-OVERPUNCH=708 |
| 458 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=16 |
| 459 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=16, RT-NUM-ZONED-OVERPUNCH=708 |
| 466 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=16, RT-NUM-ZONED-OVERPUNCH=708 |
| 467 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=16, RT-NUM-ZONED-OVERPUNCH=708 |
| 468 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=16, RT-NUM-ZONED-OVERPUNCH=708 |
| 498 | `in_CreaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=16, RT-NUM-ZONED-OVERPUNCH=708 |
| 499 | `in_CreaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=16, RT-NUM-ZONED-OVERPUNCH=708 |
| 500 | `in_CreaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=16, RT-NUM-ZONED-OVERPUNCH=708 |
| 502 | `in_CreaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=16, RT-NUM-ZONED-OVERPUNCH=708 |
| 503 | `in_CreaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=16, RT-NUM-ZONED-OVERPUNCH=708 |
| 504 | `in_CreaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=16, RT-NUM-ZONED-OVERPUNCH=708 |
| 505 | `in_CreaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=16, RT-NUM-ZONED-OVERPUNCH=708 |
| 506 | `in_CreaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=16, RT-NUM-ZONED-OVERPUNCH=708 |
| 507 | `in_CreaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=16, RT-NUM-ZONED-OVERPUNCH=708 |
| 508 | `in_CreaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=16, RT-NUM-ZONED-OVERPUNCH=708 |
| 622 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=16 |
| 624 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=16 |
| 625 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=16 |
| 701 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=16 |
| 827 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=16 |
| 834 | `p1` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=106 |
| 836 | `p1` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=106 |
| 840 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=16 |
| 841 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=16 |
| 842 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=16 |
| 843 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=16 |
| 844 | `p1` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=106 |
| 851 | `p1` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=106 |
| 854 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=16 |
| 855 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=16 |
| 864 | `p1` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=106 |
| 882 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=16, RT-NUM-ZONED-OVERPUNCH=708 |
| 886 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=16, RT-NUM-ZONED-OVERPUNCH=708 |
| 888 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=16, RT-NUM-ZONED-OVERPUNCH=708 |
| 899 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=16 |
| 900 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=16 |
| 901 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=16 |
| 902 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=16 |
| 912 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=16, RT-NUM-ZONED-OVERPUNCH=708 |
| 914 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=16, RT-NUM-ZONED-OVERPUNCH=708 |
| 929 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=16, RT-NUM-ZONED-OVERPUNCH=708 |
| 931 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=16, RT-NUM-ZONED-OVERPUNCH=708 |
| 935 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=16, RT-NUM-ZONED-OVERPUNCH=708 |
| 945 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=16 |
| 965 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=16 |
| 966 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=16 |
| 1089 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=16 |
| 1090 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=16 |
| 1091 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=16 |
| 1092 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=16 |
| 1102 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=16, RT-NUM-ZONED-OVERPUNCH=708 |
| 1104 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=16, RT-NUM-ZONED-OVERPUNCH=708 |
| 1119 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=16, RT-NUM-ZONED-OVERPUNCH=708 |
| 1121 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=16, RT-NUM-ZONED-OVERPUNCH=708 |
| 1125 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=16, RT-NUM-ZONED-OVERPUNCH=708 |
| 1135 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=16 |
| 1155 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=16 |
| 1156 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=16 |
| 1184 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=16 |
| 1185 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=16 |
| 1191 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=106 |
| 1199 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=16 |
| 1212 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=16 |
| 1217 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=106 |
| 1225 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=16 |
| 1234 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=106 |
| 1238 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=106 |
| 1242 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=106 |
| 1244 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=106 |
| 1248 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=106 |
| 1252 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=106 |
| 1256 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=106 |
| 1258 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=106 |
| 1262 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=106 |
| 1266 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=106 |
| 1270 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=106 |
| 1274 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=106 |
| 1276 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=106 |
| 1280 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=106 |
| 1284 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=106 |
| 1288 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=106 |
| 1290 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=106 |
| 1292 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=106 |
| 1304 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=16 |
| 1318 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=16 |
| 1337 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=16 |
| 1354 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=16 |
| 1373 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=16 |
| 1385 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=16 |
| 1394 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=16 |
| 1404 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=16 |
| 1417 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=16 |
| 1422 | `p10` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=708 |
| 1429 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=16 |
| 1443 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=16 |
| 1450 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=16 |
| 1451 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=16 |
| 1457 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=106 |
| 1470 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=16 |
| 1522 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=16, RT-NUM-ZONED-OVERPUNCH=708 |
| 1531 | `p13` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=16 |
| 1533 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=16, RT-NUM-ZONED-OVERPUNCH=708 |
| 1537 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=16, RT-NUM-ZONED-OVERPUNCH=708 |
| 1559 | `p13` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=16 |
| 1560 | `p13` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=16 |
| 1561 | `p13` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=16 |
| 1562 | `p13` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=16 |
| 1572 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=16, RT-NUM-ZONED-OVERPUNCH=708 |
| 1574 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=16, RT-NUM-ZONED-OVERPUNCH=708 |
| 1589 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=16, RT-NUM-ZONED-OVERPUNCH=708 |
| 1591 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=16, RT-NUM-ZONED-OVERPUNCH=708 |
| 1595 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=16, RT-NUM-ZONED-OVERPUNCH=708 |
| 1605 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=16 |
| 1625 | `p13` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=16 |
| 1626 | `p13` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=16 |
| 1635 | `p13` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=106 |
| 1641 | `p13` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=106 |
| 1644 | `p13` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=106 |
| 1647 | `p13` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=106 |
| 1650 | `p13` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=106 |
| 1653 | `p13` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=106 |
| 1656 | `p13` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=106 |
| 1659 | `p13` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=106 |
| 1662 | `p13` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=106 |
| 1665 | `p13` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=106 |
| 1668 | `p13` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=106 |
| 1681 | `p13` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=708 |
| 1683 | `p13` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=708 |
| 1685 | `p13` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=708 |
| 1687 | `p13` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=708 |
| 1689 | `p13` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=708 |
| 1691 | `p13` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=708 |
| 1693 | `p13` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=708 |
| 1695 | `p13` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=708 |
| 1697 | `p13` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=708 |
| 1699 | `p13` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=708 |
| 1701 | `p13` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=708 |
| 1703 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=16, RT-NUM-ZONED-OVERPUNCH=708 |
| 1705 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=16, RT-NUM-ZONED-OVERPUNCH=708 |
| 1712 | `p13` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=708 |
| 1716 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=16, RT-NUM-ZONED-OVERPUNCH=708 |
| 1720 | `p13` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=708 |
| 1786 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=16 |
| 1787 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=16 |
| 1788 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=16 |
| 1789 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=16 |
| 1799 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=16, RT-NUM-ZONED-OVERPUNCH=708 |
| 1801 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=16, RT-NUM-ZONED-OVERPUNCH=708 |
| 1816 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=16, RT-NUM-ZONED-OVERPUNCH=708 |
| 1818 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=16, RT-NUM-ZONED-OVERPUNCH=708 |
| 1822 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=16, RT-NUM-ZONED-OVERPUNCH=708 |
| 1832 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=16 |
| 1852 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=16 |
| 1853 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=16 |
| 1912 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=16 |
| 1913 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=16 |
| 1914 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=16 |
| 1915 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=16 |
| 1925 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=16, RT-NUM-ZONED-OVERPUNCH=708 |
| 1927 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=16, RT-NUM-ZONED-OVERPUNCH=708 |
| 1942 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=16, RT-NUM-ZONED-OVERPUNCH=708 |
| 1944 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=16, RT-NUM-ZONED-OVERPUNCH=708 |
| 1948 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=16, RT-NUM-ZONED-OVERPUNCH=708 |
| 1958 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=16 |
| 1978 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=16 |
| 1979 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=16 |
| 2038 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=16 |
| 2039 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=16 |
| 2040 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=16 |
| 2041 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=16 |
| 2051 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=16, RT-NUM-ZONED-OVERPUNCH=708 |
| 2053 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=16, RT-NUM-ZONED-OVERPUNCH=708 |
| 2068 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=16, RT-NUM-ZONED-OVERPUNCH=708 |
| 2070 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=16, RT-NUM-ZONED-OVERPUNCH=708 |
| 2074 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=16, RT-NUM-ZONED-OVERPUNCH=708 |
| 2084 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=16 |
| 2104 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=16 |
| 2105 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=16 |
| 2135 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=16 |
| 2136 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=16 |
| 2137 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=16 |
| 2138 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=16 |
| 2148 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=16, RT-NUM-ZONED-OVERPUNCH=708 |
| 2150 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=16, RT-NUM-ZONED-OVERPUNCH=708 |
| 2165 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=16, RT-NUM-ZONED-OVERPUNCH=708 |
| 2167 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=16, RT-NUM-ZONED-OVERPUNCH=708 |
| 2171 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=16, RT-NUM-ZONED-OVERPUNCH=708 |
| 2181 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=16 |
| 2201 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=16 |
| 2202 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=16 |
| 2251 | `p25` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=16 |
| 2253 | `p25` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=708 |
| 2254 | `p25` | `move` | fired: RT-NUM-TRUNC-BINARY=16, RT-NUM-ZONED-OVERPUNCH=708 |
