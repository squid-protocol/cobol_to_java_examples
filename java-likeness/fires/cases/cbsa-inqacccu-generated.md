# cobolrt Rule Evidence & Exit-Route Report — INQACCCU

**Format:** `cobolrt-exit-route/1`  
**Evidence summary:** uses 5 rules; 2 DIFFERS, 3 MATCHED; differs: RT-CBL-MOVE-SAME-ZONED-SHAPE, RT-NUM-BINARY-BYTE-ORDER

## Exercised Rules (#4713)

| Rule ID | Hits | Status | Calibration | Title |
|---|---:|---|---|---|
| `RT-CBL-MOVE-SAME-ZONED-SHAPE` | 284 | DIFFERS | uncalibrated | A MOVE between zoned items of one shape (digits, scale, sign, sign position, size) copies the bytes: a non-digit travels as it is, no sign rewrite |
| `RT-NUM-BINARY-BYTE-ORDER` | 2670 | DIFFERS | uncalibrated | A COMP / COMP-4 / BINARY item is big-endian two's complement; a COMP-5 item is in the oracle's native (little-endian) order by default, z/OS's big-endian order under the per-run switch (#7646) |
| `RT-NUM-PACKED-SIGN` | 648 | MATCHED | uncalibrated | A packed item: two digits a byte, the last nibble the sign (D and B negative), written C / D signed and F unsigned |
| `RT-NUM-TRUNC-BINARY` | 10 | MATCHED | uncalibrated | A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold |
| `RT-NUM-ZONED-OVERPUNCH` | 222 | MATCHED | uncalibrated | A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / - |

## Safe Plain-Java Simplifications (#4716 — 0 quirk hits)

- **`RT-NUM-NONDIGIT-GET-SIGN`**: Lift zoned numeric fields to plain Java long/BigDecimal without Zoned byte-level sign repair. *(Guard: Validate incoming record fields contain only ASCII/EBCDIC digits at boundary ingest.)*
- **`RT-NUM-NONDIGIT-ARITHMETIC`**: Use plain BigDecimal/long arithmetic instead of Zoned.operand non-digit emulation. *(Guard: Keep a boundary digit-validation test on arithmetic inputs.)*
- **`RT-NUM-NONDIGIT-COMPARE`**: Use plain BigDecimal.compareTo / Long.compare instead of Zoned.compareValue. *(Guard: Keep a boundary digit-validation test on compared fields.)*
- **`RT-CBL-MOVE-NONDIGIT`**: Replace Cobol.move on zoned items with typed Java field/DTO assignment. *(Guard: Verify no spaces/letters are moved into numeric receivers.)*
- **`RT-CBL-ZERO-DIVISOR-NAN`**: Replace Cobol.divide NaN propagation with standard Java BigDecimal.divide + explicit zero check. *(Guard: Add a unit test confirming divisors are non-zero (or handled by ON SIZE ERROR).)*
- **`RT-CBL-OSVS-INTERMEDIATE-ALIGN`**: Drop Cobol.align intermediate truncation and use standard BigDecimal expression evaluation. *(Guard: Verify intermediate scales do not rely on OS/VS alignment truncation.)*
- **`RT-CBL-COMPARE-FIGURATIVE`**: Replace Cobol.compare / Cobol.compareFigurative with plain Java String.equals / String.compareTo. *(Guard: Add a unit test asserting compared alphanumeric fields contain no LOW-VALUES (0x00) or HIGH-VALUES (0xFF).)*

## Quirks That Fired (Keep cobolrt semantics)

- **`RT-NUM-TRUNC-BINARY`** (10 hits): A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold
- **`RT-NUM-ZONED-OVERPUNCH`** (222 hits): A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / -

## Per-Program Call-Site Analysis: `INQACCCU`

- **Source:** `cbsa-inqacccu-generated/port/service/InqacccuService.java`
- **Scanned `cobolrt` call sites:** 154 (62 safe to simplify, 92 keep `cobolrt`)

### Suggested Simplifications

| Line | Method | Category | Replacement | Evidence | Test to keep |
|---:|---|---|---|---|---|
| 303 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3834 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 304 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3834 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 305 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3834 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 306 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3834 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 307 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3834 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 308 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3834 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 312 | `in_AbndprocDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3834 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 340 | `in_InqcustDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3834 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 341 | `in_InqcustDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3834 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 343 | `in_InqcustDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3834 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 344 | `in_InqcustDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3834 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 352 | `in_InqcustDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3834 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 353 | `in_InqcustDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3834 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 387 | `in_InqacccuDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3834 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 388 | `in_InqacccuDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3834 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 389 | `in_InqacccuDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3834 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 391 | `in_InqacccuDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3834 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 392 | `in_InqacccuDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3834 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 393 | `in_InqacccuDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3834 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 395 | `in_InqacccuDfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3834 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 544 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3834 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 545 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3834 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 713 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3834 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 715 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3834 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 723 | `p1` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (3834 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 725 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3834 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 727 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3834 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 774 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3834 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 776 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3834 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 778 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3834 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 812 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3834 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 816 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3834 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 822 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3834 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 873 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3834 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 875 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3834 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 877 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3834 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 909 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3834 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 913 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3834 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 919 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3834 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 954 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3834 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 988 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3834 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1001 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3834 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1003 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3834 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1007 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3834 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1039 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3834 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1043 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3834 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1049 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3834 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1099 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3834 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1105 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3834 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1109 | `p7` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3834 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1192 | `p16` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (3834 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 1201 | `p16` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (3834 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 1237 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3834 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1241 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3834 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1247 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3834 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1279 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3834 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1312 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3834 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1319 | `p19` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE, RT-NUM-NONDIGIT-COMPARE (3834 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 1321 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3834 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1363 | `p19` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (3834 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 1365 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3834 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1368 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (3834 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |

### Call Sites Keeping `cobolrt` Semantics

| Line | Method | Category | Evidence |
|---:|---|---|---|
| 301 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=10 |
| 302 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=10, RT-NUM-ZONED-OVERPUNCH=222 |
| 309 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=10, RT-NUM-ZONED-OVERPUNCH=222 |
| 310 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=10, RT-NUM-ZONED-OVERPUNCH=222 |
| 311 | `in_AbndprocDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=10, RT-NUM-ZONED-OVERPUNCH=222 |
| 342 | `in_InqcustDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=10, RT-NUM-ZONED-OVERPUNCH=222 |
| 345 | `in_InqcustDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=10, RT-NUM-ZONED-OVERPUNCH=222 |
| 346 | `in_InqcustDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=10, RT-NUM-ZONED-OVERPUNCH=222 |
| 347 | `in_InqcustDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=10, RT-NUM-ZONED-OVERPUNCH=222 |
| 348 | `in_InqcustDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=10, RT-NUM-ZONED-OVERPUNCH=222 |
| 349 | `in_InqcustDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=10, RT-NUM-ZONED-OVERPUNCH=222 |
| 350 | `in_InqcustDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=10, RT-NUM-ZONED-OVERPUNCH=222 |
| 351 | `in_InqcustDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=10, RT-NUM-ZONED-OVERPUNCH=222 |
| 385 | `in_InqacccuDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=10 |
| 386 | `in_InqacccuDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=10, RT-NUM-ZONED-OVERPUNCH=222 |
| 394 | `in_InqacccuDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=10, RT-NUM-ZONED-OVERPUNCH=222 |
| 396 | `in_InqacccuDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=10, RT-NUM-ZONED-OVERPUNCH=222 |
| 397 | `in_InqacccuDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=10, RT-NUM-ZONED-OVERPUNCH=222 |
| 398 | `in_InqacccuDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=10, RT-NUM-ZONED-OVERPUNCH=222 |
| 399 | `in_InqacccuDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=10, RT-NUM-ZONED-OVERPUNCH=222 |
| 400 | `in_InqacccuDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=10, RT-NUM-ZONED-OVERPUNCH=222 |
| 401 | `in_InqacccuDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=10, RT-NUM-ZONED-OVERPUNCH=222 |
| 402 | `in_InqacccuDfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=10, RT-NUM-ZONED-OVERPUNCH=222 |
| 546 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=10 |
| 548 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=10 |
| 549 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=10 |
| 589 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=10 |
| 719 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=10 |
| 753 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=222 |
| 755 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=222 |
| 766 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=10, RT-NUM-ZONED-OVERPUNCH=222 |
| 770 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=10, RT-NUM-ZONED-OVERPUNCH=222 |
| 784 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=10 |
| 785 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=10 |
| 786 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=10 |
| 787 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=10 |
| 804 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=10, RT-NUM-ZONED-OVERPUNCH=222 |
| 806 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=10, RT-NUM-ZONED-OVERPUNCH=222 |
| 810 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=10, RT-NUM-ZONED-OVERPUNCH=222 |
| 820 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=10 |
| 840 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=10 |
| 841 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=10 |
| 867 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=10, RT-NUM-ZONED-OVERPUNCH=222 |
| 881 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=10 |
| 882 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=10 |
| 883 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=10 |
| 884 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=10 |
| 901 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=10, RT-NUM-ZONED-OVERPUNCH=222 |
| 903 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=10, RT-NUM-ZONED-OVERPUNCH=222 |
| 907 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=10, RT-NUM-ZONED-OVERPUNCH=222 |
| 917 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=10 |
| 937 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=10 |
| 938 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=10 |
| 995 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=10, RT-NUM-ZONED-OVERPUNCH=222 |
| 1011 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=10 |
| 1012 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=10 |
| 1013 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=10 |
| 1014 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=10 |
| 1031 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=10, RT-NUM-ZONED-OVERPUNCH=222 |
| 1033 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=10, RT-NUM-ZONED-OVERPUNCH=222 |
| 1037 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=10, RT-NUM-ZONED-OVERPUNCH=222 |
| 1047 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=10 |
| 1067 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=10 |
| 1068 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=10 |
| 1085 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=10 |
| 1087 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=10, RT-NUM-ZONED-OVERPUNCH=222 |
| 1089 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=10, RT-NUM-ZONED-OVERPUNCH=222 |
| 1091 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=10, RT-NUM-ZONED-OVERPUNCH=222 |
| 1093 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=10, RT-NUM-ZONED-OVERPUNCH=222 |
| 1095 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=10, RT-NUM-ZONED-OVERPUNCH=222 |
| 1097 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=10, RT-NUM-ZONED-OVERPUNCH=222 |
| 1103 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=10, RT-NUM-ZONED-OVERPUNCH=222 |
| 1113 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=10, RT-NUM-ZONED-OVERPUNCH=222 |
| 1115 | `p7` | `move` | fired: RT-NUM-TRUNC-BINARY=10, RT-NUM-ZONED-OVERPUNCH=222 |
| 1194 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=10, RT-NUM-ZONED-OVERPUNCH=222 |
| 1209 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=10 |
| 1210 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=10 |
| 1211 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=10 |
| 1212 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=10 |
| 1229 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=10, RT-NUM-ZONED-OVERPUNCH=222 |
| 1231 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=10, RT-NUM-ZONED-OVERPUNCH=222 |
| 1235 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=10, RT-NUM-ZONED-OVERPUNCH=222 |
| 1245 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=10 |
| 1251 | `p16` | `move` | fired: RT-NUM-TRUNC-BINARY=10, RT-NUM-ZONED-OVERPUNCH=222 |
| 1265 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=10 |
| 1266 | `p16` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=10 |
| 1344 | `p19` | `move` | fired: RT-NUM-TRUNC-BINARY=10, RT-NUM-ZONED-OVERPUNCH=222 |
| 1356 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=10 |
| 1357 | `p19` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=10 |
| 1390 | `p22` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=10 |
| 1392 | `p22` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=222 |
| 1393 | `p22` | `move` | fired: RT-NUM-TRUNC-BINARY=10, RT-NUM-ZONED-OVERPUNCH=222 |
