# cobolrt Rule Evidence & Exit-Route Report — BNK1CCA

**Format:** `cobolrt-exit-route/1`  
**Evidence summary:** uses 6 rules; 2 DIFFERS, 4 MATCHED; differs: RT-CBL-MOVE-SAME-ZONED-SHAPE, RT-NUM-BINARY-BYTE-ORDER

## Exercised Rules (#4713)

| Rule ID | Hits | Status | Calibration | Title |
|---|---:|---|---|---|
| `RT-CBL-COMPARE-FIGURATIVE` | 66 | MATCHED | uncalibrated | An item against a figurative constant: the constant's character repeated to the item's length (ZERO against a numeric item: by value) |
| `RT-CBL-MOVE-SAME-ZONED-SHAPE` | 160 | DIFFERS | uncalibrated | A MOVE between zoned items of one shape (digits, scale, sign, sign position, size) copies the bytes: a non-digit travels as it is, no sign rewrite |
| `RT-NUM-BINARY-BYTE-ORDER` | 7268 | DIFFERS | uncalibrated | A COMP / COMP-4 / BINARY item is big-endian two's complement; a COMP-5 item is in the oracle's native (little-endian) order by default, z/OS's big-endian order under the per-run switch (#7646) |
| `RT-NUM-PACKED-SIGN` | 732 | MATCHED | uncalibrated | A packed item: two digits a byte, the last nibble the sign (D and B negative), written C / D signed and F unsigned |
| `RT-NUM-TRUNC-BINARY` | 6 | MATCHED | uncalibrated | A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold |
| `RT-NUM-ZONED-OVERPUNCH` | 188 | MATCHED | uncalibrated | A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / - |

## Safe Plain-Java Simplifications (#4716 — 0 quirk hits)

- **`RT-NUM-NONDIGIT-GET-SIGN`**: Lift zoned numeric fields to plain Java long/BigDecimal without Zoned byte-level sign repair. *(Guard: Validate incoming record fields contain only ASCII/EBCDIC digits at boundary ingest.)*
- **`RT-NUM-NONDIGIT-ARITHMETIC`**: Use plain BigDecimal/long arithmetic instead of Zoned.operand non-digit emulation. *(Guard: Keep a boundary digit-validation test on arithmetic inputs.)*
- **`RT-NUM-NONDIGIT-COMPARE`**: Use plain BigDecimal.compareTo / Long.compare instead of Zoned.compareValue. *(Guard: Keep a boundary digit-validation test on compared fields.)*
- **`RT-CBL-MOVE-NONDIGIT`**: Replace Cobol.move on zoned items with typed Java field/DTO assignment. *(Guard: Verify no spaces/letters are moved into numeric receivers.)*
- **`RT-CBL-ZERO-DIVISOR-NAN`**: Replace Cobol.divide NaN propagation with standard Java BigDecimal.divide + explicit zero check. *(Guard: Add a unit test confirming divisors are non-zero (or handled by ON SIZE ERROR).)*
- **`RT-CBL-OSVS-INTERMEDIATE-ALIGN`**: Drop Cobol.align intermediate truncation and use standard BigDecimal expression evaluation. *(Guard: Verify intermediate scales do not rely on OS/VS alignment truncation.)*

## Quirks That Fired (Keep cobolrt semantics)

- **`RT-NUM-TRUNC-BINARY`** (6 hits): A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold
- **`RT-NUM-ZONED-OVERPUNCH`** (188 hits): A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / -
- **`RT-CBL-COMPARE-FIGURATIVE`** (66 hits): An item against a figurative constant: the constant's character repeated to the item's length (ZERO against a numeric item: by value)

## Per-Program Call-Site Analysis: `BNK1CCA`

- **Source:** `cbsa-bnk1cca-generated/port/service/Bnk1ccaService.java`
- **Scanned `cobolrt` call sites:** 230 (95 safe to simplify, 135 keep `cobolrt`)

### Suggested Simplifications

| Line | Method | Category | Replacement | Evidence | Test to keep |
|---:|---|---|---|---|---|
| 350 | `in_Bnk1ccaWsCommArea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 351 | `in_Bnk1ccaWsCommArea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 352 | `in_Bnk1ccaWsCommArea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 353 | `in_Bnk1ccaWsCommArea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 354 | `in_Bnk1ccaWsCommArea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 379 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 380 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 381 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 382 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 383 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 384 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 388 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 418 | `in_InqacccuDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 419 | `in_InqacccuDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 420 | `in_InqacccuDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 422 | `in_InqacccuDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 423 | `in_InqacccuDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 424 | `in_InqacccuDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 426 | `in_InqacccuDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 549 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 550 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 556 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 557 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 558 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 559 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 560 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 561 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 562 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 563 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 564 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 565 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 566 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 567 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 568 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 569 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 570 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 571 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 572 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 573 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 574 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 575 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 576 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 577 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 578 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 579 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 580 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 581 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 582 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 583 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 584 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 585 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 586 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 587 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 588 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 589 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 590 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 591 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 794 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 833 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 837 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 843 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 872 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1058 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1062 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1068 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1097 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1125 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1149 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1193 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1197 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1203 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1232 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1266 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1292 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1294 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1298 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1301 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1306 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1309 | `p13` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1401 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1405 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1411 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1440 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1515 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1519 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1525 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1554 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1629 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1633 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1639 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1668 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1726 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1730 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1736 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1765 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (8420 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |

### Call Sites Keeping `cobolrt` Semantics

| Line | Method | Category | Evidence |
|---:|---|---|---|
| 355 | `in_Bnk1ccaWsCommArea` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=188 |
| 377 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=6 |
| 378 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=188 |
| 385 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=188 |
| 386 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=188 |
| 387 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=188 |
| 416 | `in_InqacccuDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=6 |
| 417 | `in_InqacccuDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=188 |
| 425 | `in_InqacccuDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=188 |
| 427 | `in_InqacccuDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=188 |
| 428 | `in_InqacccuDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=188 |
| 429 | `in_InqacccuDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=188 |
| 430 | `in_InqacccuDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=188 |
| 431 | `in_InqacccuDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=188 |
| 432 | `in_InqacccuDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=188 |
| 433 | `in_InqacccuDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=188 |
| 551 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 553 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 554 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 630 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 752 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=6 |
| 757 | `p1` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=66 |
| 759 | `p1` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=66 |
| 763 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 764 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 765 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 766 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 767 | `p1` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=66 |
| 774 | `p1` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=66 |
| 777 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 778 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 787 | `p1` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=66 |
| 796 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=6 |
| 805 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 806 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 807 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 808 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 825 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=188 |
| 827 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=188 |
| 831 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=188 |
| 841 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=6 |
| 861 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 862 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 874 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=188 |
| 876 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=188 |
| 1030 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1031 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1032 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1033 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1050 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=188 |
| 1052 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=188 |
| 1056 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=188 |
| 1066 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1086 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1087 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1099 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=188 |
| 1101 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=188 |
| 1147 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1151 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=188 |
| 1165 | `p13` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1166 | `p13` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1167 | `p13` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1168 | `p13` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1185 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=188 |
| 1187 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=188 |
| 1191 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=188 |
| 1201 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1221 | `p13` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1222 | `p13` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1234 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=188 |
| 1236 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=188 |
| 1241 | `p13` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=66 |
| 1247 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1251 | `p13` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1257 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1261 | `p13` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1269 | `p13` | `compare` | fired: RT-CBL-COMPARE-FIGURATIVE=66 |
| 1276 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1283 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1286 | `p13` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=188 |
| 1288 | `p13` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=188 |
| 1312 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=188 |
| 1314 | `p13` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=188 |
| 1317 | `p13` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1373 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1374 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1375 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1376 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1393 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=188 |
| 1395 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=188 |
| 1399 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=188 |
| 1409 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1429 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1430 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1442 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=188 |
| 1444 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=188 |
| 1487 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1488 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1489 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1490 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1507 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=188 |
| 1509 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=188 |
| 1513 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=188 |
| 1523 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1543 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1544 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1556 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=188 |
| 1558 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=188 |
| 1601 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1602 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1603 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1604 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1621 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=188 |
| 1623 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=188 |
| 1627 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=188 |
| 1637 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1657 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1658 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1670 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=188 |
| 1672 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=188 |
| 1698 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1699 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1700 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1701 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1718 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=188 |
| 1720 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=188 |
| 1724 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=188 |
| 1734 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1754 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1755 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1767 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=188 |
| 1769 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=188 |
| 1814 | `p25` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=6 |
| 1816 | `p25` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=188 |
| 1817 | `p25` | `move` | fired: RT-NUM-TRUNC-BINARY=6, RT-NUM-ZONED-OVERPUNCH=188 |
