# cobolrt Rule Evidence & Exit-Route Report — BNK1CCS

**Format:** `cobolrt-exit-route/1`  
**Evidence summary:** uses 7 rules; 3 DIFFERS, 4 MATCHED; differs: RT-CBL-DIVIDE-INTERMEDIATE, RT-CBL-MOVE-SAME-ZONED-SHAPE, RT-NUM-BINARY-BYTE-ORDER

## Exercised Rules (#4713)

| Rule ID | Hits | Status | Calibration | Title |
|---|---:|---|---|---|
| `RT-CBL-COMPARE-FIGURATIVE` | 168 | MATCHED | uncalibrated | An item against a figurative constant: the constant's character repeated to the item's length (ZERO against a numeric item: by value) |
| `RT-CBL-DIVIDE-INTERMEDIATE` | 128 | DIFFERS | uncalibrated | An intermediate quotient as cob_decimal_div forms it: scale a.scale - b.scale, the dividend shifted 38 digits more, truncated (38 + max(scale, 0) decimal places) |
| `RT-CBL-MOVE-SAME-ZONED-SHAPE` | 88 | DIFFERS | uncalibrated | A MOVE between zoned items of one shape (digits, scale, sign, sign position, size) copies the bytes: a non-digit travels as it is, no sign rewrite |
| `RT-NUM-BINARY-BYTE-ORDER` | 48034 | DIFFERS | uncalibrated | A COMP / COMP-4 / BINARY item is big-endian two's complement; a COMP-5 item is in the oracle's native (little-endian) order by default, z/OS's big-endian order under the per-run switch (#7646) |
| `RT-NUM-PACKED-SIGN` | 3612 | MATCHED | uncalibrated | A packed item: two digits a byte, the last nibble the sign (D and B negative), written C / D signed and F unsigned |
| `RT-NUM-TRUNC-BINARY` | 12 | MATCHED | uncalibrated | A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold |
| `RT-NUM-ZONED-OVERPUNCH` | 10 | MATCHED | uncalibrated | A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / - |

## Safe Plain-Java Simplifications (#4716 — 0 quirk hits)

- **`RT-NUM-NONDIGIT-GET-SIGN`**: Lift zoned numeric fields to plain Java long/BigDecimal without Zoned byte-level sign repair. *(Guard: Validate incoming record fields contain only ASCII/EBCDIC digits at boundary ingest.)*
- **`RT-NUM-NONDIGIT-ARITHMETIC`**: Use plain BigDecimal/long arithmetic instead of Zoned.operand non-digit emulation. *(Guard: Keep a boundary digit-validation test on arithmetic inputs.)*
- **`RT-NUM-NONDIGIT-COMPARE`**: Use plain BigDecimal.compareTo / Long.compare instead of Zoned.compareValue. *(Guard: Keep a boundary digit-validation test on compared fields.)*
- **`RT-CBL-MOVE-NONDIGIT`**: Replace Cobol.move on zoned items with typed Java field/DTO assignment. *(Guard: Verify no spaces/letters are moved into numeric receivers.)*
- **`RT-CBL-ZERO-DIVISOR-NAN`**: Replace Cobol.divide NaN propagation with standard Java BigDecimal.divide + explicit zero check. *(Guard: Add a unit test confirming divisors are non-zero (or handled by ON SIZE ERROR).)*
- **`RT-CBL-OSVS-INTERMEDIATE-ALIGN`**: Drop Cobol.align intermediate truncation and use standard BigDecimal expression evaluation. *(Guard: Verify intermediate scales do not rely on OS/VS alignment truncation.)*

## Quirks That Fired (Keep cobolrt semantics)

- **`RT-NUM-TRUNC-BINARY`** (12 hits): A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold
- **`RT-NUM-ZONED-OVERPUNCH`** (10 hits): A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / -
- **`RT-CBL-COMPARE-FIGURATIVE`** (168 hits): An item against a figurative constant: the constant's character repeated to the item's length (ZERO against a numeric item: by value)

## Per-Program Call-Site Analysis: `BNK1CCS`

- **Source:** `cbsa-bnk1ccs/port/service/Bnk1ccsService.java`
- **Scanned `cobolrt` call sites:** 453 (185 safe to simplify, 268 keep `cobolrt`)

### Suggested Simplifications

| Line | Method | Category | Replacement | Evidence | Test to keep |
|---:|---|---|---|---|---|
| 434 | `in_Bnk1ccsWsCommArea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 455 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 456 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 457 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 458 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 459 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 460 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 464 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 492 | `in_CrecustDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 495 | `in_CrecustDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 496 | `in_CrecustDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 500 | `in_CrecustDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 501 | `in_CrecustDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 605 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 606 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 612 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 613 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 614 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 615 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 616 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 617 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 618 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 619 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 620 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 621 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 622 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 623 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 624 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 625 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 626 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 627 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 628 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 629 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 630 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 631 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 632 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 633 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 634 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 635 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 636 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 637 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 638 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 639 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 640 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 641 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 642 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 643 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 644 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 645 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 646 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 647 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 922 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 962 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 968 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1005 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1009 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1015 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1044 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1072 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1144 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1148 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1154 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1183 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1211 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1213 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1215 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1217 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1219 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1221 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1223 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1225 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1227 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1323 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1327 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1333 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1362 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1392 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1420 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1424 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1428 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1434 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1438 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1442 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1446 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1452 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1456 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1460 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1464 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1468 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1472 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1476 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1480 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1484 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1488 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1492 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1496 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1500 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1504 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1508 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1512 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1516 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1520 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1524 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1528 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1532 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1536 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1540 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1544 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1548 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1552 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1556 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1560 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1564 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1568 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1572 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1576 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1580 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1584 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1588 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1592 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1596 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1600 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1604 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1608 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1612 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1616 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1620 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1624 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1628 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1632 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1652 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1665 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1678 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1691 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1704 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1717 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1730 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1743 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1756 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1765 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1771 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1780 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1786 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1799 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1857 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1859 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1923 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1927 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1933 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1962 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1977 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1981 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1986 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1991 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2001 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2014 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2016 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2018 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2020 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2089 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2093 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2099 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2128 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2157 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2190 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2194 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2200 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2229 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2328 | `p22` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2332 | `p22` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2338 | `p22` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2367 | `p22` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2454 | `p22` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2458 | `p22` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2464 | `p22` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2493 | `p22` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2580 | `p22` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2584 | `p22` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2590 | `p22` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2619 | `p22` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2679 | `p25` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2683 | `p25` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2689 | `p25` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2718 | `p25` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 2746 | `p28` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (52052 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |

### Call Sites Keeping `cobolrt` Semantics

| Line | Method | Category | Evidence |
|---:|---|---|---|
| 435 | `in_Bnk1ccsWsCommArea` | `move` | fired: RT-NUM-TRUNC-BINARY=12 |
| 453 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=12 |
| 454 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=12, RT-NUM-ZONED-OVERPUNCH=10 |
| 461 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=12, RT-NUM-ZONED-OVERPUNCH=10 |
| 462 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=12, RT-NUM-ZONED-OVERPUNCH=10 |
| 463 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=12, RT-NUM-ZONED-OVERPUNCH=10 |
| 493 | `in_CrecustDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=12, RT-NUM-ZONED-OVERPUNCH=10 |
| 494 | `in_CrecustDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=12, RT-NUM-ZONED-OVERPUNCH=10 |
| 497 | `in_CrecustDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=12, RT-NUM-ZONED-OVERPUNCH=10 |
| 498 | `in_CrecustDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=12, RT-NUM-ZONED-OVERPUNCH=10 |
| 499 | `in_CrecustDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=12, RT-NUM-ZONED-OVERPUNCH=10 |
| 607 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 609 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 610 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 682 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 912 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=12 |
| 924 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=12 |
| 925 | `p1` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 927 | `p1` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 933 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 934 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 935 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 936 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 937 | `p1` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 946 | `p1` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 957 | `p1` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 977 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 978 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 979 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 980 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 997 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=12, RT-NUM-ZONED-OVERPUNCH=10 |
| 999 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=12, RT-NUM-ZONED-OVERPUNCH=10 |
| 1003 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=12, RT-NUM-ZONED-OVERPUNCH=10 |
| 1013 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=12 |
| 1033 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 1034 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 1046 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=12, RT-NUM-ZONED-OVERPUNCH=10 |
| 1048 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=12, RT-NUM-ZONED-OVERPUNCH=10 |
| 1105 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 1106 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 1107 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 1108 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 1109 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 1113 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=12 |
| 1116 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 1117 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 1118 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 1119 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 1136 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=12, RT-NUM-ZONED-OVERPUNCH=10 |
| 1138 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=12, RT-NUM-ZONED-OVERPUNCH=10 |
| 1142 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=12, RT-NUM-ZONED-OVERPUNCH=10 |
| 1152 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=12 |
| 1172 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 1173 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 1185 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=12, RT-NUM-ZONED-OVERPUNCH=10 |
| 1187 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=12, RT-NUM-ZONED-OVERPUNCH=10 |
| 1295 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 1296 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 1297 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 1298 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 1315 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=12, RT-NUM-ZONED-OVERPUNCH=10 |
| 1317 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=12, RT-NUM-ZONED-OVERPUNCH=10 |
| 1321 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=12, RT-NUM-ZONED-OVERPUNCH=10 |
| 1331 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=12 |
| 1351 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 1352 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 1364 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=12, RT-NUM-ZONED-OVERPUNCH=10 |
| 1366 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=12, RT-NUM-ZONED-OVERPUNCH=10 |
| 1394 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=12 |
| 1401 | `p10` | `figurative_compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1407 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=12 |
| 1418 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1422 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1426 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1430 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1432 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1436 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1440 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1444 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1448 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1450 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1454 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1458 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1462 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1466 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1470 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1474 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1478 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1482 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1486 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1490 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1494 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1498 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1502 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1506 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1510 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1514 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1518 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1522 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1526 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1530 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1534 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1538 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1542 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1546 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1550 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1554 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1558 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1562 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1566 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1570 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1574 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1578 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1582 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1586 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1590 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1594 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1598 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1602 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1606 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1610 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1614 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1618 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1622 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1626 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1630 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1642 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=12 |
| 1648 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1654 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=12 |
| 1661 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1667 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=12 |
| 1674 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1682 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=12 |
| 1687 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1695 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=12 |
| 1700 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1708 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=12 |
| 1713 | `p10` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1721 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=12 |
| 1734 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=12 |
| 1747 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=12 |
| 1760 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=12 |
| 1775 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=12 |
| 1790 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=12 |
| 1803 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=12 |
| 1806 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=12 |
| 1809 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=12 |
| 1812 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=12 |
| 1815 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=12 |
| 1818 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=12 |
| 1821 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=12 |
| 1879 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=12, RT-NUM-ZONED-OVERPUNCH=10 |
| 1881 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=12, RT-NUM-ZONED-OVERPUNCH=10 |
| 1883 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=12, RT-NUM-ZONED-OVERPUNCH=10 |
| 1895 | `p13` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 1896 | `p13` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 1897 | `p13` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 1898 | `p13` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 1915 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=12, RT-NUM-ZONED-OVERPUNCH=10 |
| 1917 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=12, RT-NUM-ZONED-OVERPUNCH=10 |
| 1921 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=12, RT-NUM-ZONED-OVERPUNCH=10 |
| 1931 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=12 |
| 1951 | `p13` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 1952 | `p13` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 1964 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=12, RT-NUM-ZONED-OVERPUNCH=10 |
| 1966 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=12, RT-NUM-ZONED-OVERPUNCH=10 |
| 1973 | `p13` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1979 | `p13` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1984 | `p13` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1989 | `p13` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 1997 | `p13` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=168 |
| 2003 | `p13` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=10 |
| 2005 | `p13` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=10 |
| 2008 | `p13` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=10 |
| 2010 | `p13` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=10 |
| 2012 | `p13` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=10 |
| 2022 | `p13` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=10 |
| 2024 | `p13` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=10 |
| 2026 | `p13` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=10 |
| 2028 | `p13` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=10 |
| 2048 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 2049 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 2050 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 2051 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 2052 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 2054 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=12 |
| 2058 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=12 |
| 2061 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 2062 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 2063 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 2064 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 2081 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=12, RT-NUM-ZONED-OVERPUNCH=10 |
| 2083 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=12, RT-NUM-ZONED-OVERPUNCH=10 |
| 2087 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=12, RT-NUM-ZONED-OVERPUNCH=10 |
| 2097 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=12 |
| 2117 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 2118 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 2130 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=12, RT-NUM-ZONED-OVERPUNCH=10 |
| 2132 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=12, RT-NUM-ZONED-OVERPUNCH=10 |
| 2159 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=12 |
| 2162 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 2163 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 2164 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 2165 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 2182 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=12, RT-NUM-ZONED-OVERPUNCH=10 |
| 2184 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=12, RT-NUM-ZONED-OVERPUNCH=10 |
| 2188 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=12, RT-NUM-ZONED-OVERPUNCH=10 |
| 2198 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=12 |
| 2218 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 2219 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 2231 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=12, RT-NUM-ZONED-OVERPUNCH=10 |
| 2233 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=12, RT-NUM-ZONED-OVERPUNCH=10 |
| 2300 | `p22` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 2301 | `p22` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 2302 | `p22` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 2303 | `p22` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 2320 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=12, RT-NUM-ZONED-OVERPUNCH=10 |
| 2322 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=12, RT-NUM-ZONED-OVERPUNCH=10 |
| 2326 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=12, RT-NUM-ZONED-OVERPUNCH=10 |
| 2336 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=12 |
| 2356 | `p22` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 2357 | `p22` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 2369 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=12, RT-NUM-ZONED-OVERPUNCH=10 |
| 2371 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=12, RT-NUM-ZONED-OVERPUNCH=10 |
| 2426 | `p22` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 2427 | `p22` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 2428 | `p22` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 2429 | `p22` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 2446 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=12, RT-NUM-ZONED-OVERPUNCH=10 |
| 2448 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=12, RT-NUM-ZONED-OVERPUNCH=10 |
| 2452 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=12, RT-NUM-ZONED-OVERPUNCH=10 |
| 2462 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=12 |
| 2482 | `p22` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 2483 | `p22` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 2495 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=12, RT-NUM-ZONED-OVERPUNCH=10 |
| 2497 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=12, RT-NUM-ZONED-OVERPUNCH=10 |
| 2552 | `p22` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 2553 | `p22` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 2554 | `p22` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 2555 | `p22` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 2572 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=12, RT-NUM-ZONED-OVERPUNCH=10 |
| 2574 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=12, RT-NUM-ZONED-OVERPUNCH=10 |
| 2578 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=12, RT-NUM-ZONED-OVERPUNCH=10 |
| 2588 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=12 |
| 2608 | `p22` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 2609 | `p22` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 2621 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=12, RT-NUM-ZONED-OVERPUNCH=10 |
| 2623 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=12, RT-NUM-ZONED-OVERPUNCH=10 |
| 2651 | `p25` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 2652 | `p25` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 2653 | `p25` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 2654 | `p25` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 2671 | `p25` | `move` | fired: RT-NUM-TRUNC-BINARY=12, RT-NUM-ZONED-OVERPUNCH=10 |
| 2673 | `p25` | `move` | fired: RT-NUM-TRUNC-BINARY=12, RT-NUM-ZONED-OVERPUNCH=10 |
| 2677 | `p25` | `move` | fired: RT-NUM-TRUNC-BINARY=12, RT-NUM-ZONED-OVERPUNCH=10 |
| 2687 | `p25` | `move` | fired: RT-NUM-TRUNC-BINARY=12 |
| 2707 | `p25` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 2708 | `p25` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 2720 | `p25` | `move` | fired: RT-NUM-TRUNC-BINARY=12, RT-NUM-ZONED-OVERPUNCH=10 |
| 2722 | `p25` | `move` | fired: RT-NUM-TRUNC-BINARY=12, RT-NUM-ZONED-OVERPUNCH=10 |
| 2748 | `p28` | `move` | fired: RT-NUM-TRUNC-BINARY=12 |
| 2751 | `p28` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 2752 | `p28` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 2753 | `p28` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 2754 | `p28` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 2779 | `p31` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=12 |
| 2781 | `p31` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=10 |
| 2782 | `p31` | `move` | fired: RT-NUM-TRUNC-BINARY=12, RT-NUM-ZONED-OVERPUNCH=10 |
