# cobolrt Rule Evidence & Exit-Route Report — BANKDATA

**Format:** `cobolrt-exit-route/1`  
**Evidence summary:** uses 5 rules; 3 DIFFERS, 2 MATCHED; differs: RT-CBL-MOVE-SAME-ZONED-SHAPE, RT-CBL-OSVS-INTERMEDIATE-ALIGN, RT-NUM-BINARY-BYTE-ORDER

## Exercised Rules (#4713)

| Rule ID | Hits | Status | Calibration | Title |
|---|---:|---|---|---|
| `RT-CBL-MOVE-SAME-ZONED-SHAPE` | 3063 | DIFFERS | uncalibrated | A MOVE between zoned items of one shape (digits, scale, sign, sign position, size) copies the bytes: a non-digit travels as it is, no sign rewrite |
| `RT-CBL-OSVS-INTERMEDIATE-ALIGN` | 8720 | DIFFERS | uncalibrated | ARITHMETIC-OSVS: an intermediate truncated to the statement's decimal places as cob_decimal_align does it (fewer places than the scale lose as many low-order digits: 579 aligned to 2 places is 500) |
| `RT-NUM-BINARY-BYTE-ORDER` | 29112 | DIFFERS | uncalibrated | A COMP / COMP-4 / BINARY item is big-endian two's complement; a COMP-5 item is in the oracle's native (little-endian) order by default, z/OS's big-endian order under the per-run switch (#7646) |
| `RT-NUM-PACKED-SIGN` | 16422 | MATCHED | uncalibrated | A packed item: two digits a byte, the last nibble the sign (D and B negative), written C / D signed and F unsigned |
| `RT-NUM-ZONED-OVERPUNCH` | 5177 | MATCHED | uncalibrated | A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / - |

## Safe Plain-Java Simplifications (#4716 — 0 quirk hits)

- **`RT-NUM-TRUNC-BINARY`**: Replace Cobol.store / Codec.write truncation with plain Java long/BigDecimal assignment. *(Guard: Add a unit test asserting no numeric field exceeds its PICTURE digit count.)*
- **`RT-NUM-NONDIGIT-GET-SIGN`**: Lift zoned numeric fields to plain Java long/BigDecimal without Zoned byte-level sign repair. *(Guard: Validate incoming record fields contain only ASCII/EBCDIC digits at boundary ingest.)*
- **`RT-NUM-NONDIGIT-ARITHMETIC`**: Use plain BigDecimal/long arithmetic instead of Zoned.operand non-digit emulation. *(Guard: Keep a boundary digit-validation test on arithmetic inputs.)*
- **`RT-NUM-NONDIGIT-COMPARE`**: Use plain BigDecimal.compareTo / Long.compare instead of Zoned.compareValue. *(Guard: Keep a boundary digit-validation test on compared fields.)*
- **`RT-CBL-MOVE-NONDIGIT`**: Replace Cobol.move on zoned items with typed Java field/DTO assignment. *(Guard: Verify no spaces/letters are moved into numeric receivers.)*
- **`RT-CBL-ZERO-DIVISOR-NAN`**: Replace Cobol.divide NaN propagation with standard Java BigDecimal.divide + explicit zero check. *(Guard: Add a unit test confirming divisors are non-zero (or handled by ON SIZE ERROR).)*
- **`RT-CBL-COMPARE-FIGURATIVE`**: Replace Cobol.compare / Cobol.compareFigurative with plain Java String.equals / String.compareTo. *(Guard: Add a unit test asserting compared alphanumeric fields contain no LOW-VALUES (0x00) or HIGH-VALUES (0xFF).)*

## Quirks That Fired (Keep cobolrt semantics)

- **`RT-NUM-ZONED-OVERPUNCH`** (5177 hits): A zoned item's sign overpunched on its last (or first) digit: + as { A-I, - as } J-R (the ASCII form of the C / D zones); written with the preferred sign; SIGN SEPARATE as + / -
- **`RT-CBL-OSVS-INTERMEDIATE-ALIGN`** (8720 hits): ARITHMETIC-OSVS: an intermediate truncated to the statement's decimal places as cob_decimal_align does it (fewer places than the scale lose as many low-order digits: 579 aligned to 2 places is 500)

## Per-Program Call-Site Analysis: `BANKDATA`

- **Source:** `cbsa-bankdata/port/service/BankdataService.java`
- **Scanned `cobolrt` call sites:** 357 (105 safe to simplify, 252 keep `cobolrt`)

### Suggested Simplifications

| Line | Method | Category | Replacement | Evidence | Test to keep |
|---:|---|---|---|---|---|
| 585 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across RT-NUM-TRUNC-BINARY (62494 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 594 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across RT-NUM-TRUNC-BINARY (62494 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 606 | `p1` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (62494 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 609 | `p1` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (62494 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 612 | `p1` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (62494 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 615 | `p1` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (62494 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 618 | `p1` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (62494 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 621 | `p1` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (62494 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 624 | `p1` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (62494 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 627 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (62494 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 629 | `p1` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (62494 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 633 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across RT-NUM-TRUNC-BINARY (62494 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 662 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (62494 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 669 | `p1` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY, RT-NUM-NONDIGIT-ARITHMETIC, RT-NUM-NONDIGIT-GET-SIGN (62494 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 671 | `p1` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (62494 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 672 | `p1` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (62494 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 675 | `p1` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (62494 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 678 | `p1` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (62494 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 681 | `p1` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (62494 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 683 | `p1` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (62494 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 684 | `p1` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY, RT-NUM-NONDIGIT-ARITHMETIC, RT-NUM-NONDIGIT-GET-SIGN (62494 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 687 | `p1` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (62494 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 690 | `p1` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (62494 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 693 | `p1` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (62494 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 703 | `p1` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (62494 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 704 | `p1` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY, RT-NUM-NONDIGIT-ARITHMETIC, RT-NUM-NONDIGIT-GET-SIGN (62494 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 706 | `p1` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (62494 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 707 | `p1` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY, RT-NUM-NONDIGIT-ARITHMETIC, RT-NUM-NONDIGIT-GET-SIGN (62494 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 709 | `p1` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (62494 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 710 | `p1` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY, RT-NUM-NONDIGIT-ARITHMETIC, RT-NUM-NONDIGIT-GET-SIGN (62494 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 714 | `p1` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (62494 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 715 | `p1` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY, RT-NUM-NONDIGIT-ARITHMETIC, RT-NUM-NONDIGIT-GET-SIGN (62494 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 717 | `p1` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (62494 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 718 | `p1` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (62494 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 721 | `p1` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (62494 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 724 | `p1` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY, RT-NUM-NONDIGIT-ARITHMETIC, RT-NUM-NONDIGIT-GET-SIGN (62494 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 733 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (62494 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 735 | `p1` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (62494 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 739 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across RT-NUM-TRUNC-BINARY (62494 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 747 | `p1` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (62494 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 755 | `p1` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY, RT-NUM-NONDIGIT-ARITHMETIC, RT-NUM-NONDIGIT-GET-SIGN (62494 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 762 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (62494 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 764 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (62494 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 767 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (62494 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 769 | `p1` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (62494 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 773 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across RT-NUM-TRUNC-BINARY (62494 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 821 | `p1` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (62494 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 863 | `p7` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (62494 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 864 | `p7` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (62494 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 869 | `p7` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY, RT-NUM-NONDIGIT-ARITHMETIC, RT-NUM-NONDIGIT-GET-SIGN (62494 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 891 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (62494 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 892 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (62494 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 893 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (62494 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 895 | `p10` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (62494 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 903 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (62494 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 911 | `p10` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY, RT-NUM-NONDIGIT-ARITHMETIC, RT-NUM-NONDIGIT-GET-SIGN (62494 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 917 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (62494 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 919 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (62494 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 923 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across RT-NUM-TRUNC-BINARY (62494 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 925 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (62494 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 927 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (62494 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 929 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (62494 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 931 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (62494 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 933 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (62494 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 935 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (62494 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 937 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (62494 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 939 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (62494 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 941 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (62494 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 943 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (62494 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 945 | `p10` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (62494 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 946 | `p10` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (62494 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 948 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across RT-NUM-TRUNC-BINARY (62494 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 950 | `p10` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE (62494 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 953 | `p10` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (62494 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 956 | `p10` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (62494 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 993 | `p10` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across RT-NUM-TRUNC-BINARY (62494 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 998 | `p10` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY, RT-NUM-NONDIGIT-ARITHMETIC, RT-NUM-NONDIGIT-GET-SIGN (62494 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 1001 | `p10` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (62494 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 1004 | `p10` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY, RT-NUM-NONDIGIT-ARITHMETIC, RT-NUM-NONDIGIT-GET-SIGN (62494 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 1023 | `p13` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (62494 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 1024 | `p13` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY, RT-NUM-NONDIGIT-ARITHMETIC, RT-NUM-NONDIGIT-GET-SIGN (62494 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 1028 | `p13` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (62494 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 1029 | `p13` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY, RT-NUM-NONDIGIT-ARITHMETIC, RT-NUM-NONDIGIT-GET-SIGN (62494 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 1034 | `p13` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY, RT-NUM-NONDIGIT-ARITHMETIC, RT-NUM-NONDIGIT-GET-SIGN (62494 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 1039 | `p13` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (62494 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 1041 | `p13` | `compare` | Plain Java String.equals(...) / String.compareTo(...) or Long.compare / BigDecimal.compareTo. | 0 quirk hits across RT-CBL-COMPARE-FIGURATIVE, RT-NUM-NONDIGIT-COMPARE (62494 total telemetry hits) | Assert compared values contain no LOW-VALUES/HIGH-VALUES or non-digit numeric bytes. |
| 1076 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (62494 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1182 | `p16` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (62494 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1557 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (62494 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1560 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (62494 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1576 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across RT-NUM-TRUNC-BINARY (62494 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1603 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (62494 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1606 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (62494 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1622 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across RT-NUM-TRUNC-BINARY (62494 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1649 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (62494 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1652 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (62494 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1668 | `p19` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across RT-NUM-TRUNC-BINARY (62494 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1692 | `p22` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (62494 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1697 | `p22` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (62494 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 1719 | `p25` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (62494 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 1720 | `p25` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY, RT-NUM-NONDIGIT-ARITHMETIC, RT-NUM-NONDIGIT-GET-SIGN (62494 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 1724 | `p25` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across RT-NUM-TRUNC-BINARY (62494 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1745 | `p27` | `numeric_store_or_arith` | Plain Java long / BigDecimal arithmetic and direct field assignment. | 0 quirk hits across RT-NUM-TRUNC-BINARY (62494 total telemetry hits) | Assert numeric operands are valid digits and results fit within the COBOL PICTURE digit limit. |
| 1747 | `p27` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across RT-NUM-TRUNC-BINARY (62494 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |
| 1749 | `p27` | `move` | Plain Java typed field/DTO assignment (String, long, or BigDecimal). | 0 quirk hits across no applicable rule (62494 total telemetry hits) | Assert moved values are well-typed (no spaces/letters into numeric receivers, no overpunch/truncation). |

### Call Sites Keeping `cobolrt` Semantics

| Line | Method | Category | Evidence |
|---:|---|---|---|
| 650 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 664 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 666 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 674 | `p1` | `intermediate_align` | fired: RT-CBL-OSVS-INTERMEDIATE-ALIGN=8720 |
| 677 | `p1` | `intermediate_align` | fired: RT-CBL-OSVS-INTERMEDIATE-ALIGN=8720 |
| 680 | `p1` | `intermediate_align` | fired: RT-CBL-OSVS-INTERMEDIATE-ALIGN=8720 |
| 686 | `p1` | `intermediate_align` | fired: RT-CBL-OSVS-INTERMEDIATE-ALIGN=8720 |
| 689 | `p1` | `intermediate_align` | fired: RT-CBL-OSVS-INTERMEDIATE-ALIGN=8720 |
| 692 | `p1` | `intermediate_align` | fired: RT-CBL-OSVS-INTERMEDIATE-ALIGN=8720 |
| 712 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 726 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 728 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 730 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 758 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 760 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 780 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 794 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 801 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 815 | `p1` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 866 | `p7` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 905 | `p10` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 907 | `p10` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 909 | `p10` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 913 | `p10` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 915 | `p10` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 921 | `p10` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 976 | `p10` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1026 | `p13` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1031 | `p13` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1033 | `p13` | `intermediate_align` | fired: RT-CBL-OSVS-INTERMEDIATE-ALIGN=8720 |
| 1036 | `p13` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1052 | `p13` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1054 | `p13` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1056 | `p13` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1080 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1082 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1084 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1086 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1088 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1090 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1092 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1094 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1096 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1098 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1100 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1102 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1104 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1106 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1108 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1110 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1112 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1114 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1116 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1118 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1120 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1122 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1124 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1126 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1128 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1130 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1132 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1134 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1136 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1138 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1140 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1142 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1144 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1146 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1148 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1150 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1152 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1154 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1156 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1158 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1160 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1162 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1164 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1166 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1168 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1170 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1172 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1174 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1176 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1178 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1186 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1188 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1190 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1192 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1194 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1196 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1198 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1200 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1202 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1204 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1206 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1208 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1210 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1212 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1214 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1216 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1218 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1220 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1222 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1224 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1226 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1228 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1230 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1232 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1234 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1236 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1238 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1240 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1242 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1244 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1246 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1248 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1250 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1252 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1254 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1256 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1258 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1260 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1262 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1264 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1266 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1268 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1270 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1272 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1274 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1276 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1278 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1280 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1282 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1284 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1286 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1292 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1294 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1296 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1298 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1300 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1302 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1304 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1306 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1308 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1310 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1312 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1314 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1316 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1318 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1320 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1322 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1324 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1326 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1328 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1330 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1332 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1334 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1336 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1338 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1340 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1342 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1344 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1346 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1348 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1350 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1352 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1354 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1356 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1358 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1360 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1362 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1364 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1366 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1368 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1370 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1372 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1374 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1376 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1378 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1380 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1384 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1386 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1388 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1390 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1392 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1394 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1396 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1398 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1400 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1402 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1404 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1406 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1408 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1410 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1412 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1414 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1416 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1418 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1420 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1422 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1424 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1426 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1428 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1430 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1432 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1434 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1436 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1438 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1440 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1442 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1444 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1446 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1448 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1450 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1452 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1454 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1456 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1458 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1460 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1462 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1464 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1466 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1468 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1470 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1472 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1474 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1476 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1478 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1480 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1482 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1486 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1488 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1490 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1492 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1494 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1498 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1500 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1502 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1504 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1506 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1510 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1512 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1514 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1516 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1518 | `p16` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1537 | `p19` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1553 | `p19` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1599 | `p19` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1645 | `p19` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1694 | `p22` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
| 1718 | `p25` | `divide` | fired: RT-CBL-OSVS-INTERMEDIATE-ALIGN=8720 |
| 1742 | `p27` | `move` | fired: RT-NUM-ZONED-OVERPUNCH=5177 |
