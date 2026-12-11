# cobolrt Rule Evidence & Exit-Route Report — HCMRESTW

**Format:** `cobolrt-exit-route/1`  
**Evidence summary:** uses 4 rules; 1 DIFFERS, 3 MATCHED; differs: RT-NUM-BINARY-BYTE-ORDER

## Exercised Rules (#4713)

| Rule ID | Hits | Status | Calibration | Title |
|---|---:|---|---|---|
| `RT-NUM-BINARY-BYTE-ORDER` | 724 | DIFFERS | uncalibrated | A COMP / COMP-4 / BINARY item is big-endian two's complement; a COMP-5 item is in the oracle's native (little-endian) order by default, z/OS's big-endian order under the per-run switch (#7646) |
| `RT-NUM-PACKED-SIGN` | 192 | MATCHED | uncalibrated | A packed item: two digits a byte, the last nibble the sign (D and B negative), written C / D signed and F unsigned |
| `RT-NUM-TRUNC-BINARY` | 8 | MATCHED | uncalibrated | A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold |
| `RT-NUM-ZONED-OVERPUNCH` | 12 | MATCHED | uncalibrated | A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / - |

## Safe Plain-Java Simplifications (#4716 — 0 quirk hits)

- **`RT-NUM-NONDIGIT-GET-SIGN`**: Lift zoned numeric fields to plain Java long/BigDecimal without Zoned byte-level sign repair. *(Guard: Validate incoming record fields contain only ASCII/EBCDIC digits at boundary ingest.)*
- **`RT-NUM-NONDIGIT-ARITHMETIC`**: Use plain BigDecimal/long arithmetic instead of Zoned.operand non-digit emulation. *(Guard: Keep a boundary digit-validation test on arithmetic inputs.)*
- **`RT-NUM-NONDIGIT-COMPARE`**: Use plain BigDecimal.compareTo / Long.compare instead of Zoned.compareValue. *(Guard: Keep a boundary digit-validation test on compared fields.)*
- **`RT-CBL-MOVE-NONDIGIT`**: Replace Cobol.move on zoned items with typed Java field/DTO assignment. *(Guard: Verify no spaces/letters are moved into numeric receivers.)*
- **`RT-CBL-ZERO-DIVISOR-NAN`**: Replace Cobol.divide NaN propagation with standard Java BigDecimal.divide + explicit zero check. *(Guard: Add a unit test confirming divisors are non-zero (or handled by ON SIZE ERROR).)*
- **`RT-CBL-OSVS-INTERMEDIATE-ALIGN`**: Drop Cobol.align intermediate truncation and use standard BigDecimal expression evaluation. *(Guard: Verify intermediate scales do not rely on OS/VS alignment truncation.)*
- **`RT-CBL-COMPARE-FIGURATIVE`**: Replace Cobol.compare / Cobol.compareFigurative with plain Java String.equals / String.compareTo. *(Guard: Add a unit test asserting compared alphanumeric fields contain no LOW-VALUES (0x00) or HIGH-VALUES (0xFF).)*

## Quirks That Fired (Keep cobolrt semantics)

- **`RT-NUM-TRUNC-BINARY`** (8 hits): A COMP / COMP-4 / BINARY item under TRUNC(STD) holds at most its PICTURE's digits (high-order ones lost); under TRUNC(BIN), and a COMP-5 item always, whatever its 2 / 4 / 8 bytes hold
- **`RT-NUM-ZONED-OVERPUNCH`** (12 hits): A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / -

## Per-Program Call-Site Analysis: `HCMRESTW`

- **Source:** `health-hcmrestw/port/service/HcmrestwService.java`
- **Scanned `cobolrt` call sites:** 112 (23 safe to simplify, 89 keep `cobolrt`)

### Suggested Simplifications

| Line | Method | Category | Replacement | Evidence | Test to keep |
|---:|---|---|---|---|---|
| 236 | `in_Hcm1bi01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (936 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 241 | `in_Hcm1bi01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (936 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 242 | `in_Hcm1bi01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (936 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 244 | `in_Hcm1bi01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (936 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 245 | `in_Hcm1bi01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (936 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 246 | `in_Hcm1bi01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (936 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 247 | `in_Hcm1bi01Dfhcommarea` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (936 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 333 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (936 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 334 | `runTask` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (936 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 439 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (936 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 478 | `p3` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE, RT-NUM-NONDIGIT-COMPARE (936 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 481 | `p3` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE, RT-NUM-NONDIGIT-COMPARE (936 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 484 | `p3` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE, RT-NUM-NONDIGIT-COMPARE (936 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 505 | `p4` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (936 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 578 | `p5` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (936 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 646 | `p6` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (936 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 740 | `p9` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (936 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 758 | `p9` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (936 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 763 | `p9` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (936 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 780 | `p9` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (936 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 798 | `p9` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (936 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 799 | `p9` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (936 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 800 | `p9` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (936 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |

### Call Sites Keeping `cobolrt` Semantics

| Line | Method | Category | Evidence |
|---:|---|---|---|
| 237 | `in_Hcm1bi01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=12 |
| 238 | `in_Hcm1bi01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=12 |
| 239 | `in_Hcm1bi01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 240 | `in_Hcm1bi01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=12 |
| 243 | `in_Hcm1bi01Dfhcommarea` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=12 |
| 335 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 337 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 338 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 362 | `runTask` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 442 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 443 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 444 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 445 | `p1` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 461 | `p2` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 462 | `p2` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 463 | `p2` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 464 | `p2` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 507 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=12 |
| 509 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 521 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 522 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 528 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=12 |
| 530 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=8 |
| 539 | `p4` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 541 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=12 |
| 543 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=12 |
| 545 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=12 |
| 547 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=12 |
| 549 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=12 |
| 551 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=12 |
| 553 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=12 |
| 555 | `p4` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=12 |
| 558 | `p4` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=12 |
| 582 | `p5` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=12 |
| 584 | `p5` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=12 |
| 586 | `p5` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=12 |
| 588 | `p5` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=12 |
| 590 | `p5` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=12 |
| 592 | `p5` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=12 |
| 594 | `p5` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=12 |
| 596 | `p5` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=12 |
| 604 | `p5` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 605 | `p5` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 611 | `p5` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=12 |
| 617 | `p5` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 618 | `p5` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 619 | `p5` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 620 | `p5` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 629 | `p5` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=12 |
| 648 | `p6` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=12 |
| 650 | `p6` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=12 |
| 652 | `p6` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=12 |
| 654 | `p6` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=12 |
| 656 | `p6` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=12 |
| 658 | `p6` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=12 |
| 660 | `p6` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=12 |
| 662 | `p6` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=12 |
| 664 | `p6` | `move` | fired: RT-NUM-TRUNC-BINARY=8, RT-NUM-ZONED-OVERPUNCH=12 |
| 672 | `p6` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 673 | `p6` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 679 | `p6` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=12 |
| 685 | `p6` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 686 | `p6` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 687 | `p6` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 688 | `p6` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 697 | `p6` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=12 |
| 708 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 709 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 710 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 711 | `p7` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 725 | `p8` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 726 | `p8` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 727 | `p8` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 728 | `p8` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 744 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 745 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 746 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 747 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 767 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 768 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 769 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 770 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 784 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 785 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 786 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 787 | `p9` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 822 | `p11` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 823 | `p11` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
| 824 | `p11` | `numeric_store_or_arith` | fired: RT-NUM-TRUNC-BINARY=8 |
