# CBTRN03C -- COBOL vs Java (generated)

Case `carddemo-trnrpt`: aws-mainframe-modernization-carddemo `app/cbl/CBTRN03C.cbl`, job TRANREPT step STEP10R, PARM `None`, clock `2022/07/18 10:30:15.00`.

RETURN-CODE: COBOL `0`, Java `0`.

Key order covered: ASCII / ISO-8859-1 byte order on both sides (GnuCOBOL BDB, H2), not the mainframe's EBCDIC order.

| output | records equal | total | FILLER differs (not compared) |
|---|---|---|---|
| TRANREPT | 0 | 447 | 0 |

| JVM environment | locale | time zone | equal to COBOL |
|---|---|---|---|
| default | en-US | UTC | **no** |

## Fault runs

Each run injects file statuses on both sides at the same statement (tests/equivalence/faults/ggfault.c for GnuCOBOL, the generated CobolFiles for Java) and is proven like the normal run: the same abend, or the same RETURN-CODE and outputs, and the same faults fired.

| fault | plan (DD OP NTH STATUS) | why | outcome | equal |
|---|---|---|---|---|
| open-tranfile | `TRANFILE OPEN 1 35` | 35: OPEN of a file that is not present (IBM Enterprise COBOL for z/OS Language Reference, File status key values): its 0x00 OPEN paragraph -> ABEND U0999 | faults fired differ: COBOL ['TRANFILE OPEN 1 35'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/4 lines equal | **no** |
| open-tranrept | `TRANREPT OPEN 1 37` | 37: OPEN of an OPEN mode the file does not permit (IBM Enterprise COBOL for z/OS Language Reference, File status key values): its 0x00 OPEN paragraph -> ABEND U0999 | faults fired differ: COBOL ['TRANREPT OPEN 1 37'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/4 lines equal | **no** |
| open-cardxref | `CARDXREF OPEN 1 35` | 35: OPEN of a file that is not present (IBM Enterprise COBOL for z/OS Language Reference, File status key values): its 0x00 OPEN paragraph -> ABEND U0999 | faults fired differ: COBOL ['CARDXREF OPEN 1 35'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/4 lines equal | **no** |
| open-trantype | `TRANTYPE OPEN 1 35` | 35: OPEN of a file that is not present (IBM Enterprise COBOL for z/OS Language Reference, File status key values): its 0x00 OPEN paragraph -> ABEND U0999 | faults fired differ: COBOL ['TRANTYPE OPEN 1 35'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/4 lines equal | **no** |
| open-trancatg | `TRANCATG OPEN 1 35` | 35: OPEN of a file that is not present (IBM Enterprise COBOL for z/OS Language Reference, File status key values): its 0x00 OPEN paragraph -> ABEND U0999 | faults fired differ: COBOL ['TRANCATG OPEN 1 35'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/4 lines equal | **no** |
| open-dateparm | `DATEPARM OPEN 1 35` | 35: OPEN of a file that is not present (IBM Enterprise COBOL for z/OS Language Reference, File status key values): its 0x00 OPEN paragraph -> ABEND U0999 | faults fired differ: COBOL ['DATEPARM OPEN 1 35'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/4 lines equal | **no** |
| dateparm-read-error | `DATEPARM READ 1 30` | 30: permanent I/O error (IBM Enterprise COBOL for z/OS Language Reference, File status key values) reading the date range: 0550-DATEPARM-READ -> ABEND U0999 | faults fired differ: COBOL ['DATEPARM READ 1 30'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/4 lines equal | **no** |
| dateparm-empty | `DATEPARM READ 1 10` | 10: no date record (IBM Enterprise COBOL for z/OS Language Reference, File status key values): END-OF-FILE is set before the loop, so no report line is written and the step ends normally | faults fired differ: COBOL ['DATEPARM READ 1 10'], Java []; SYSOUT: 0/2 lines equal | **no** |
| tranfile-read-error | `TRANFILE READ 3 30` | 30: permanent I/O error (IBM Enterprise COBOL for z/OS Language Reference, File status key values) on the third transaction: 1000-TRANFILE-GET-NEXT -> ABEND U0999 | faults fired differ: COBOL ['TRANFILE READ 3 30'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/7 lines equal | **no** |
| tranfile-early-end | `TRANFILE READ 3 10` | 10: end of file (IBM Enterprise COBOL for z/OS Language Reference, File status key values) after two transactions: the page and grand totals are written (the last amount added twice -- the program's defect) and the step ends | faults fired differ: COBOL ['TRANFILE READ 3 10'], Java []; TRANREPT: 0/9 records equal; SYSOUT: 0/7 lines equal | **no** |
| tranfile-status-9 | `TRANFILE READ 1 9A` | 9x: implementor-defined condition (IBM Enterprise COBOL for z/OS Language Reference, File status key values): 9910-DISPLAY-IO-STATUS's non-numeric / 9 arm, then ABEND U0999 | faults fired differ: COBOL ['TRANFILE READ 1 9A'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/5 lines equal | **no** |
| card-not-found | `CARDXREF READ 1 23` | 23: no cross reference for the first card (IBM Enterprise COBOL for z/OS Language Reference, File status key values): INVALID KEY in 1500-A-LOOKUP-XREF -> ABEND U0999 | faults fired differ: COBOL ['CARDXREF READ 1 23'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/6 lines equal | **no** |
| type-not-found | `TRANTYPE READ 1 23` | 23: no transaction type for the first transaction (IBM Enterprise COBOL for z/OS Language Reference, File status key values): 1500-B-LOOKUP-TRANTYPE -> ABEND U0999 | faults fired differ: COBOL ['TRANTYPE READ 1 23'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/6 lines equal | **no** |
| category-not-found | `TRANCATG READ 1 23` | 23: no category for the first transaction (IBM Enterprise COBOL for z/OS Language Reference, File status key values): 1500-C-LOOKUP-TRANCATG -> ABEND U0999 | faults fired differ: COBOL ['TRANCATG READ 1 23'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/6 lines equal | **no** |
| xref-read-error-stale | `CARDXREF READ 2 30` | 30 on the second card's cross-reference READ (IBM Enterprise COBOL for z/OS Language Reference, File status key values): no INVALID KEY and no status test, so its lines show the FIRST card's account (the program's defect) -- the step goes on | faults fired differ: COBOL ['CARDXREF READ 2 30'], Java []; TRANREPT: 0/447 records equal; SYSOUT: 0/264 lines equal | **no** |
| type-read-error-stale | `TRANTYPE READ 2 30` | 30 on the second type READ (IBM Enterprise COBOL for z/OS Language Reference, File status key values): its line shows the previous transaction's type description (the program's defect) | faults fired differ: COBOL ['TRANTYPE READ 2 30'], Java []; TRANREPT: 0/447 records equal; SYSOUT: 0/264 lines equal | **no** |
| category-read-error-stale | `TRANCATG READ 2 30` | 30 on the second category READ (IBM Enterprise COBOL for z/OS Language Reference, File status key values): its line shows the previous transaction's category description (the program's defect) | faults fired differ: COBOL ['TRANCATG READ 2 30'], Java []; TRANREPT: 0/447 records equal; SYSOUT: 0/264 lines equal | **no** |
| report-write-error | `TRANREPT WRITE 5 30` | 30: permanent I/O error (IBM Enterprise COBOL for z/OS Language Reference, File status key values) writing the fifth report line: 1111-WRITE-REPORT-REC -> ABEND U0999 | faults fired differ: COBOL ['TRANREPT WRITE 5 30'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/6 lines equal | **no** |
| close-tranfile | `TRANFILE CLOSE 1 30` | 30: permanent I/O error (IBM Enterprise COBOL for z/OS Language Reference, File status key values) closing TRANFILE: its 9x00 CLOSE paragraph -> ABEND U0999 | faults fired differ: COBOL ['TRANFILE CLOSE 1 30'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/266 lines equal | **no** |
| close-tranrept | `TRANREPT CLOSE 1 30` | 30: permanent I/O error (IBM Enterprise COBOL for z/OS Language Reference, File status key values) closing TRANREPT: its 9x00 CLOSE paragraph -> ABEND U0999 | faults fired differ: COBOL ['TRANREPT CLOSE 1 30'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/266 lines equal | **no** |
| close-cardxref | `CARDXREF CLOSE 1 30` | 30: permanent I/O error (IBM Enterprise COBOL for z/OS Language Reference, File status key values) closing CARDXREF: its 9x00 CLOSE paragraph -> ABEND U0999 | faults fired differ: COBOL ['CARDXREF CLOSE 1 30'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/266 lines equal | **no** |
| close-trantype | `TRANTYPE CLOSE 1 30` | 30: permanent I/O error (IBM Enterprise COBOL for z/OS Language Reference, File status key values) closing TRANTYPE: its 9x00 CLOSE paragraph -> ABEND U0999 | faults fired differ: COBOL ['TRANTYPE CLOSE 1 30'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/266 lines equal | **no** |
| close-trancatg | `TRANCATG CLOSE 1 30` | 30: permanent I/O error (IBM Enterprise COBOL for z/OS Language Reference, File status key values) closing TRANCATG: its 9x00 CLOSE paragraph -> ABEND U0999 | faults fired differ: COBOL ['TRANCATG CLOSE 1 30'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/266 lines equal | **no** |
| close-dateparm | `DATEPARM CLOSE 1 30` | 30: permanent I/O error (IBM Enterprise COBOL for z/OS Language Reference, File status key values) closing DATEPARM: its 9x00 CLOSE paragraph -> ABEND U0999 | faults fired differ: COBOL ['DATEPARM CLOSE 1 30'], Java []; ABEND: COBOL U0999, Java None; SYSOUT: 0/266 lines equal | **no** |

## COBOL coverage (#4023)

CBTRN03C: not proven; 25 runs cover 26/26 paragraphs and 81/82 branches.

Live code no run reached:

- IF at line 171: never false

## TRANREPT: differences

| record | field | COBOL | Java |
|---|---|---|---|
| 1 | (record) | present | - |
| 2 | (record) | present | - |
| 3 | (record) | present | - |
| 4 | (record) | present | - |
| 5 | (record) | present | - |
| 6 | (record) | present | - |
| 7 | (record) | present | - |
| 8 | (record) | present | - |
| 9 | (record) | present | - |
| 10 | (record) | present | - |
| 11 | (record) | present | - |
| 12 | (record) | present | - |
| 13 | (record) | present | - |
| 14 | (record) | present | - |
| 15 | (record) | present | - |
| 16 | (record) | present | - |
| 17 | (record) | present | - |
| 18 | (record) | present | - |
| 19 | (record) | present | - |
| 20 | (record) | present | - |
| 21 | (record) | present | - |
| 22 | (record) | present | - |
| 23 | (record) | present | - |
| 24 | (record) | present | - |
| 25 | (record) | present | - |
| 26 | (record) | present | - |
| 27 | (record) | present | - |
| 28 | (record) | present | - |
| 29 | (record) | present | - |
| 30 | (record) | present | - |
| 31 | (record) | present | - |
| 32 | (record) | present | - |
| 33 | (record) | present | - |
| 34 | (record) | present | - |
| 35 | (record) | present | - |
| 36 | (record) | present | - |
| 37 | (record) | present | - |
| 38 | (record) | present | - |
| 39 | (record) | present | - |
| 40 | (record) | present | - |
| 41 | (record) | present | - |
| 42 | (record) | present | - |
| 43 | (record) | present | - |
| 44 | (record) | present | - |
| 45 | (record) | present | - |
| 46 | (record) | present | - |
| 47 | (record) | present | - |
| 48 | (record) | present | - |
| 49 | (record) | present | - |
| 50 | (record) | present | - |
| 51 | (record) | present | - |
| 52 | (record) | present | - |
| 53 | (record) | present | - |
| 54 | (record) | present | - |
| 55 | (record) | present | - |
| 56 | (record) | present | - |
| 57 | (record) | present | - |
| 58 | (record) | present | - |
| 59 | (record) | present | - |
| 60 | (record) | present | - |
| 61 | (record) | present | - |
| 62 | (record) | present | - |
| 63 | (record) | present | - |
| 64 | (record) | present | - |
| 65 | (record) | present | - |
| 66 | (record) | present | - |
| 67 | (record) | present | - |
| 68 | (record) | present | - |
| 69 | (record) | present | - |
| 70 | (record) | present | - |
| 71 | (record) | present | - |
| 72 | (record) | present | - |
| 73 | (record) | present | - |
| 74 | (record) | present | - |
| 75 | (record) | present | - |
| 76 | (record) | present | - |
| 77 | (record) | present | - |
| 78 | (record) | present | - |
| 79 | (record) | present | - |
| 80 | (record) | present | - |
| 81 | (record) | present | - |
| 82 | (record) | present | - |
| 83 | (record) | present | - |
| 84 | (record) | present | - |
| 85 | (record) | present | - |
| 86 | (record) | present | - |
| 87 | (record) | present | - |
| 88 | (record) | present | - |
| 89 | (record) | present | - |
| 90 | (record) | present | - |
| 91 | (record) | present | - |
| 92 | (record) | present | - |
| 93 | (record) | present | - |
| 94 | (record) | present | - |
| 95 | (record) | present | - |
| 96 | (record) | present | - |
| 97 | (record) | present | - |
| 98 | (record) | present | - |
| 99 | (record) | present | - |
| 100 | (record) | present | - |
| 101 | (record) | present | - |
| 102 | (record) | present | - |
| 103 | (record) | present | - |
| 104 | (record) | present | - |
| 105 | (record) | present | - |
| 106 | (record) | present | - |
| 107 | (record) | present | - |
| 108 | (record) | present | - |
| 109 | (record) | present | - |
| 110 | (record) | present | - |
| 111 | (record) | present | - |
| 112 | (record) | present | - |
| 113 | (record) | present | - |
| 114 | (record) | present | - |
| 115 | (record) | present | - |
| 116 | (record) | present | - |
| 117 | (record) | present | - |
| 118 | (record) | present | - |
| 119 | (record) | present | - |
| 120 | (record) | present | - |
| 121 | (record) | present | - |
| 122 | (record) | present | - |
| 123 | (record) | present | - |
| 124 | (record) | present | - |
| 125 | (record) | present | - |
| 126 | (record) | present | - |
| 127 | (record) | present | - |
| 128 | (record) | present | - |
| 129 | (record) | present | - |
| 130 | (record) | present | - |
| 131 | (record) | present | - |
| 132 | (record) | present | - |
| 133 | (record) | present | - |
| 134 | (record) | present | - |
| 135 | (record) | present | - |
| 136 | (record) | present | - |
| 137 | (record) | present | - |
| 138 | (record) | present | - |
| 139 | (record) | present | - |
| 140 | (record) | present | - |
| 141 | (record) | present | - |
| 142 | (record) | present | - |
| 143 | (record) | present | - |
| 144 | (record) | present | - |
| 145 | (record) | present | - |
| 146 | (record) | present | - |
| 147 | (record) | present | - |
| 148 | (record) | present | - |
| 149 | (record) | present | - |
| 150 | (record) | present | - |
| 151 | (record) | present | - |
| 152 | (record) | present | - |
| 153 | (record) | present | - |
| 154 | (record) | present | - |
| 155 | (record) | present | - |
| 156 | (record) | present | - |
| 157 | (record) | present | - |
| 158 | (record) | present | - |
| 159 | (record) | present | - |
| 160 | (record) | present | - |
| 161 | (record) | present | - |
| 162 | (record) | present | - |
| 163 | (record) | present | - |
| 164 | (record) | present | - |
| 165 | (record) | present | - |
| 166 | (record) | present | - |
| 167 | (record) | present | - |
| 168 | (record) | present | - |
| 169 | (record) | present | - |
| 170 | (record) | present | - |
| 171 | (record) | present | - |
| 172 | (record) | present | - |
| 173 | (record) | present | - |
| 174 | (record) | present | - |
| 175 | (record) | present | - |
| 176 | (record) | present | - |
| 177 | (record) | present | - |
| 178 | (record) | present | - |
| 179 | (record) | present | - |
| 180 | (record) | present | - |
| 181 | (record) | present | - |
| 182 | (record) | present | - |
| 183 | (record) | present | - |
| 184 | (record) | present | - |
| 185 | (record) | present | - |
| 186 | (record) | present | - |
| 187 | (record) | present | - |
| 188 | (record) | present | - |
| 189 | (record) | present | - |
| 190 | (record) | present | - |
| 191 | (record) | present | - |
| 192 | (record) | present | - |
| 193 | (record) | present | - |
| 194 | (record) | present | - |
| 195 | (record) | present | - |
| 196 | (record) | present | - |
| 197 | (record) | present | - |
| 198 | (record) | present | - |
| 199 | (record) | present | - |
| 200 | (record) | present | - |
