# cobolrt Rule Evidence & Exit-Route Report — DELCUS

**Format:** `cobolrt-exit-route/1`  
**Evidence summary:** uses 6 rules; 3 DIFFERS, 3 MATCHED; differs: RT-CBL-MOVE-SAME-ZONED-SHAPE, RT-CBL-OSVS-INTERMEDIATE-ALIGN, RT-NUM-BINARY-BYTE-ORDER

## Exercised Rules (#4713)

| Rule ID | Hits | Status | Calibration | Title |
|---|---:|---|---|---|
| `RT-CBL-MOVE-SAME-ZONED-SHAPE` | 4164 | DIFFERS | uncalibrated | A MOVE between zoned items of one shape (digits, scale, sign, sign position, size) copies the bytes: a non-digit travels as it is, no sign rewrite |
| `RT-CBL-OSVS-INTERMEDIATE-ALIGN` | 2000 | DIFFERS | uncalibrated | ARITHMETIC-OSVS: an intermediate truncated to the statement's decimal places as cob_decimal_align does it (fewer places than the scale lose as many low-order digits: 579 aligned to 2 places is 500) |
| `RT-NUM-BINARY-BYTE-ORDER` | 24860 | DIFFERS | uncalibrated | A COMP / COMP-4 / BINARY item is big-endian two's complement; a COMP-5 item is in the oracle's native (little-endian) order by default, z/OS's big-endian order under the per-run switch (#7646) |
| `RT-NUM-PACKED-SIGN` | 3438 | MATCHED | uncalibrated | A packed item: two digits a byte, the last nibble the sign (D and B negative), written C / D signed and F unsigned |
| `RT-NUM-TRUNC-BINARY` | 52 | MATCHED | uncalibrated | A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold |
| `RT-NUM-ZONED-OVERPUNCH` | 1012 | MATCHED | uncalibrated | A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / - |

## Safe Plain-Java Simplifications (#4716 — 0 quirk hits)

- **`RT-NUM-NONDIGIT-GET-SIGN`**: Lift zoned numeric fields to plain Java long/BigDecimal without Zoned byte-level sign repair. *(Guard: Validate incoming record fields contain only ASCII/EBCDIC digits at boundary ingest.)*
- **`RT-NUM-NONDIGIT-ARITHMETIC`**: Use plain BigDecimal/long arithmetic instead of Zoned.operand non-digit emulation. *(Guard: Keep a boundary digit-validation test on arithmetic inputs.)*
- **`RT-NUM-NONDIGIT-COMPARE`**: Use plain BigDecimal.compareTo / Long.compare instead of Zoned.compareValue. *(Guard: Keep a boundary digit-validation test on compared fields.)*
- **`RT-CBL-MOVE-NONDIGIT`**: Replace Cobol.move on zoned items with typed Java field/DTO assignment. *(Guard: Verify no spaces/letters are moved into numeric receivers.)*
- **`RT-CBL-ZERO-DIVISOR-NAN`**: Replace Cobol.divide NaN propagation with standard Java BigDecimal.divide + explicit zero check. *(Guard: Add a unit test confirming divisors are non-zero (or handled by ON SIZE ERROR).)*
- **`RT-CBL-COMPARE-FIGURATIVE`**: Replace Cobol.compare / Cobol.compareFigurative with plain Java String.equals / String.compareTo. *(Guard: Add a unit test asserting compared alphanumeric fields contain no LOW-VALUES (0x00) or HIGH-VALUES (0xFF).)*

## Quirks That Fired (Keep cobolrt semantics)

- **`RT-NUM-TRUNC-BINARY`** (52 hits): A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold
- **`RT-NUM-ZONED-OVERPUNCH`** (1012 hits): A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / -
- **`RT-CBL-OSVS-INTERMEDIATE-ALIGN`** (2000 hits): ARITHMETIC-OSVS: an intermediate truncated to the statement's decimal places as cob_decimal_align does it (fewer places than the scale lose as many low-order digits: 579 aligned to 2 places is 500)

## Per-Program Call-Site Analysis: `DELCUS`

- **Source:** `cbsa-delcus-generated/port/service/DelcusService.java`
- **Scanned `cobolrt` call sites:** 196 (60 safe to simplify, 136 keep `cobolrt`)

### Suggested Simplifications

| Line | Method | Category | Replacement | Evidence | Test to keep |
|---:|---|---|---|---|---|
| 374 | `in_InqcustDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (35526 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 375 | `in_InqcustDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (35526 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 377 | `in_InqcustDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (35526 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 378 | `in_InqcustDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (35526 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 386 | `in_InqcustDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (35526 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 387 | `in_InqcustDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (35526 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 419 | `in_DelaccDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (35526 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 420 | `in_DelaccDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (35526 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 421 | `in_DelaccDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (35526 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 423 | `in_DelaccDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (35526 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 431 | `in_DelaccDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (35526 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 432 | `in_DelaccDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (35526 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 433 | `in_DelaccDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (35526 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 434 | `in_DelaccDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (35526 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 435 | `in_DelaccDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (35526 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 476 | `in_InqacccuDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (35526 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 477 | `in_InqacccuDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (35526 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 478 | `in_InqacccuDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (35526 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 480 | `in_InqacccuDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (35526 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 481 | `in_InqacccuDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (35526 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 482 | `in_InqacccuDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (35526 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 484 | `in_InqacccuDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (35526 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 527 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (35526 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 528 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (35526 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 529 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (35526 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 530 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (35526 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 531 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (35526 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 532 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (35526 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 536 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (35526 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 564 | `in_DelcusDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (35526 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 565 | `in_DelcusDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (35526 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 566 | `in_DelcusDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (35526 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 567 | `in_DelcusDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (35526 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 568 | `in_DelcusDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (35526 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 572 | `in_DelcusDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (35526 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 573 | `in_DelcusDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (35526 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 728 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (35526 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 729 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (35526 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 946 | `p1` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (35526 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 948 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (35526 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 950 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (35526 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 966 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (35526 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 968 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (35526 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1056 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (35526 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1170 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (35526 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1174 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (35526 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1180 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (35526 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1213 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (35526 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1222 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (35526 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1225 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (35526 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1308 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (35526 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1312 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (35526 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1318 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (35526 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1400 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (35526 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1415 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (35526 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1417 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (35526 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1427 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (35526 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1468 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (35526 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1472 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (35526 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1478 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (35526 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |

### Call Sites Keeping `cobolrt` Semantics

| Line | Method | Category | Evidence |
|---:|---|---|---|
| 376 | `in_InqcustDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 379 | `in_InqcustDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 380 | `in_InqcustDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 381 | `in_InqcustDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 382 | `in_InqcustDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 383 | `in_InqcustDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 384 | `in_InqcustDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 385 | `in_InqcustDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 422 | `in_DelaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 424 | `in_DelaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 425 | `in_DelaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 426 | `in_DelaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 427 | `in_DelaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 428 | `in_DelaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 429 | `in_DelaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 430 | `in_DelaccDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 474 | `in_InqacccuDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=52 |
| 475 | `in_InqacccuDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 483 | `in_InqacccuDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 485 | `in_InqacccuDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 486 | `in_InqacccuDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 487 | `in_InqacccuDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 488 | `in_InqacccuDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 489 | `in_InqacccuDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 490 | `in_InqacccuDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 491 | `in_InqacccuDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 525 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=52 |
| 526 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 533 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 534 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 535 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 569 | `in_DelcusDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 570 | `in_DelcusDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 571 | `in_DelcusDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 730 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=52 |
| 732 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=52 |
| 733 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=52 |
| 781 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=52 |
| 905 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=52 |
| 906 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=52 |
| 907 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 909 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 927 | `p1` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 939 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=52 |
| 940 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=52 |
| 989 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=52 |
| 1012 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=1012 |
| 1014 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 1026 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=52 |
| 1027 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=52 |
| 1032 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=52 |
| 1052 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 1054 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=52 |
| 1068 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=52 |
| 1069 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=52 |
| 1106 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=52 |
| 1108 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=52 |
| 1109 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=52 |
| 1110 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=52 |
| 1111 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=52 |
| 1115 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 1120 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=52 |
| 1121 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=52 |
| 1132 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=52 |
| 1134 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=52 |
| 1135 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=52 |
| 1136 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=52 |
| 1137 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=52 |
| 1138 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=52 |
| 1162 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 1164 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 1168 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 1178 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=52 |
| 1198 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=52 |
| 1199 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=52 |
| 1215 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 1216 | `p10` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=1012 |
| 1218 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 1219 | `p10` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=1012 |
| 1227 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 1228 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 1230 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 1232 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 1233 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 1235 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 1237 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 1238 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 1240 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=52 |
| 1241 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 1243 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 1244 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 1246 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 1248 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 1249 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 1251 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 1253 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 1254 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 1257 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=52 |
| 1258 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=52 |
| 1259 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=52 |
| 1260 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=52 |
| 1264 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 1269 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=52 |
| 1270 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=52 |
| 1277 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=52 |
| 1278 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=52 |
| 1279 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=52 |
| 1280 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=52 |
| 1281 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=52 |
| 1300 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 1302 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 1306 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 1316 | `p10` | `move` | fired: RT-NUM-TRUNC-BINARY=52 |
| 1336 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=52 |
| 1337 | `p10` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=52 |
| 1402 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=1012 |
| 1406 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 1408 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=1012 |
| 1410 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=52 |
| 1412 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=1012 |
| 1413 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=1012 |
| 1419 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 1421 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 1423 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 1425 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 1445 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 1460 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 1462 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 1466 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 1476 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=52 |
| 1482 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
| 1496 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=52 |
| 1497 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=52 |
| 1546 | `p22` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=52 |
| 1548 | `p22` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=1012 |
| 1549 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=52, RT-NUM-ZONED-OVERPUNCH=1012 |
