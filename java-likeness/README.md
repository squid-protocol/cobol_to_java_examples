# Java-likeness working document (2026-12-10)

**Status: working document, not a release.** It records where GitGalaxy's deterministic COBOL/CICS-to-Java translator (det) stands on making its Java read like Java rather than "COBOL written in Java", and how that Java compares with other ways of producing Java from the same COBOL. It is a snapshot to measure the next changes against. It is not a claim that the output is finished.

| | |
|---|---|
| gitgalaxy | `main` at `929158cf00` (proof sweep, fires, official reports); `ffa4d37e76` (surveys and scores of the Java-like profiles, after #10814 and #10696 merged) |
| Official evidence reports | gitgalaxy `generated` branch at `93fa8ad8fc` (built from `929158cf00`), copied under [`evidence/`](evidence/) |
| Oracle | GnuCOBOL in docker (IBM-like settings), real Db2 container for the SQL cases, JDK 17 |
| Estates | the 8 burned estates checked out locally (CardDemo, CICS async API, CBSA, GenApp, DBB mortgage, health APIs, zECS, zopeneditor sample) plus cics-crucible and estate-crucible test cases |

## 1. What "more Java-like" means here

The translator can now emit four profiles. Each adds to the one before:

| Profile | What it changes |
|---|---|
| **P0 dispatch** (default) | One Java class per program; paragraphs are methods driven by a `switch` dispatch loop that reproduces COBOL's PERFORM / GO TO control flow. Working storage is mainframe bytes behind `Field` objects. |
| **P1 structured** | Where a program has no GO TO / HANDLE CONDITION / EXIT SECTION, paragraphs and SECTIONs become plain methods called directly (#10696). 109 of 159 programs qualify; the rest keep dispatch. Typed fields and typed groups (`--typed --groups`) on. |
| **P2 idiomatic** | The #10728 passes: a field used by one paragraph becomes a local, leaf methods take parameters, 01 records become `<Svc>Records` DTOs. |
| **P3 + companions** | Each service also gets a `<Svc>Port` interface and a `<Svc>Codec` class (#10696), the shape a Spring service layer expects. |

Names: paragraphs become camelCase methods with the COBOL name in a Javadoc and a `paragraph_methods.json` sidecar. Fields are camelCase with the PIC in a comment. Every statement carries its COBOL line as a comment. The programmer's own COBOL comments are **not** carried yet (gitgalaxy #10815).

## 2. Does it still do the same thing? (validation)

Every number below is from the equivalence harness: the COBOL program and the Java port run on the same scenarios and their outputs (files, screens, queues, Db2 rows, ABENDs) are compared record by record.

| Profile | Cases proven equal | Where |
|---|---|---|
| P0 dispatch (default) | **313 / 313** | melek, `proof_sweep`, main `929158cf00` |
| P2 idiomatic (structured + typed + groups + idiomatic) | **313 / 313** | 309 on nyx at `929158cf00`; the 4 that failed (COBIL00C x3, ZECS001) were the compile bugs #10812 / #10813, fixed by #10814 and re-proven on `ffa4d37e76` |
| P3 + companions | not run through equivalence | the companions add files and an `implements` clause; the service body is P2's. 158 / 160 compile (below). |

The official evidence ladder (P0, from the `generated` branch) over the 158 burned-estate programs: **L4+ (every net branch equal) 151 (95.6%)**, of which **L5 (every surviving mutant accounted for) 13**. Per estate: [`evidence/progress.md`](evidence/progress.md); per program: [`evidence/evidence_report/`](evidence/evidence_report/); readiness: [`evidence/readiness_report.md`](evidence/readiness_report.md).

**Caveat:** the proofs above are for the profiles as they stand today. The next structural change (#10822, typed working storage) alters the port skeleton and means re-proving all 313 cases; this document is the "before".

### Translation survey (whole estates, not just the cases)

All 160 programs of the 8 estates, 22,795 COBOL statements ([`surveys/`](surveys/)):

| Profile | translated whole | with holes | refused | statements translated | compiles |
|---|---:|---:|---:|---:|---:|
| P0 dispatch | 155 | 4 | 1 | 22,766 (99.9%) | 158 |
| P1 structured | 155 | 4 | 1 | 22,766 (99.9%) | 158 |
| P2 idiomatic | 155 | 4 | 1 | 22,766 (99.9%) | 158 |
| P3 + companions | 155 | 4 | 1 | 22,766 (99.9%) | 158 |

Before the fixes in this round, P2 compiled 156 and P3 only 32 (the companions put `implements` before `extends` and missed the DTO imports; both fixed in #10696 before it merged).

## 3. How our Java compares with other Java

### Method

`nativeness` (gitgalaxy `metrics/nativeness.py`) compares the mix of file-level composition archetypes in a Java tree with a reference mix: score = 1 - sqrt(Jensen-Shannon divergence). Bands: >= 0.65 conformant, 0.40-0.65 mixed, < 0.40 non-native. The `code z` column is the mean distance (in standard deviations) of each code file from its archetype's centre: lower is more typical Java. The repo-level composition brain is unvalidated (#4100), so only file-level labels are used.

References: the shipped `java-spring-boot` baseline, plus two baselines built here: Apache Fineract (`e6e5a4b6ee`, 4,851 files) and Spring PetClinic (`1a87d2987d`, 30 files).

**What real Java scores:** Fineract and PetClinic each score **0.74** against Spring Boot and **0.61** against each other. That is the range two independently written, idiomatic Java applications land in. Anything below ~0.6 is measurably unlike them.

### Results (vs Spring Boot; range across estates, median in brackets)

| Source | nativeness | code z | cobolrt calls / 100 LOC | byte-backed fields | median method lines |
|---|---|---:|---:|---:|---:|
| Fineract, PetClinic (real Java) | 0.74 | 0.35 / 1.25 | 0 | 0% | 1-2 |
| Spring skeletons we generate (no logic) | 0.39-0.48 (0.46) | 1.15 | 0.5 | 0% | 4 |
| **det P0 dispatch** | 0.13-0.38 (0.32) | 1.07 | 47 | 85% | 9 |
| **det P1 structured** | 0.27-0.38 (0.29) | 0.88 | 51 | 76% | 7 |
| **det P2 idiomatic** | 0.35-0.45 (0.37) | **0.49** | 50 | 77% | 7 |
| **det P3 + companions** | **0.40-0.48** (0.42) | **0.51** | 47 | 77% | 6 |
| Devin ports (9 published runs) | 0.23-0.40 (0.34) | 1.14 | 0 | 0% | 6.5 |
| Our earlier LLM (model) ports | 0.36-0.38 | 1.06 | 24 | 61% | 6 |
| IBM watsonx Code Assistant for Z (LGACDB01) | 0.17 | 0.52 | 0 | 0% | 3 |
| cobolrt runtime library itself | 0.47 | 1.11 | - | - | 6 |

Same program, different methods:

| Program | det P0 | det P3 | other |
|---|---:|---:|---|
| CardDemo CBACT01C | 0.00 | 0.44 | Devin PR 229: 0.27 |
| GenApp LGACDB01 | 0.27 | 0.42 | IBM WCA4Z: 0.17 |

All raw scores, including against Fineract and PetClinic: [`scores/`](scores/).

### Reading it

- **The Java-like profiles moved the needle.** P3 is 0.40-0.48 against Spring Boot (up to 0.55 against PetClinic) versus 0.13-0.38 for the default. Its per-file code z (0.36-0.69 per estate; 0.95 for the 8-file zopeneditor sample) sits between Fineract (0.35) and PetClinic (1.25): file by file, the classes look like ordinary Java classes.
- **It is in the mixed band, not yet conformant.** Real Java sits at 0.61-0.74. We are at about the level of a generated Spring skeleton, and level with or above Devin and IBM on the same programs, but not yet where hand-written Java is.
- **What holds it back is visible in the markers:** 47-51 cobolrt calls per 100 lines and three quarters of fields still held as mainframe bytes. Section 4 says where those come from.
- **Small samples.** Devin and IBM comparisons are 1-20 files each; the two reference applications are one repo each. Treat differences under ~0.05 as noise.

## 4. cobolrt: what fires, and what it tells us

Full report: [`fires/`](fires/README.md) (roll-up plus one exit-route report per case).

While proving the 313 cases, cobolrt's `RuleTelemetry` recorded every COBOL-specific behaviour it had to reproduce. The exit-route report then asks of each of the 31,773 cobolrt call sites in the ports: did anything that could change this site's result actually happen on the proven inputs? If not, the site could be plain Java.

| | safe to make plain Java |
|---|---:|
| program-wide telemetry (before #10821) | 14,178 (44.6%) |
| rules limited to the site's own operand types (#10821, gitgalaxy PR #10823) | **21,956 (69.1%)** |

What it says about making cobolrt (and the ports) more native, in order of size:

1. **Most of the remaining runtime use is representation, not semantics.** Big-endian binary handling fires in all 313 cases and packed-sign handling in 287, because every field lives as mainframe bytes. Holding values typed in memory and converting only at the boundary (COMMAREA, records, Db2, CALL areas; the `Codec` companion is the place) is the largest lever: gitgalaxy **#10822**.
2. **Telemetry granularity.** Counting per program over-blocks. Type-aware governance already lifted the safe share to 69%; per-site counters are the rest of **#10821**.
3. **The rewrite does not yet use the evidence.** The idiomatic exit route only rewrites add / subtract / multiply today; the safe list is mostly MOVEs and numeric stores. Those are the next rewrite targets once (1) and (2) settle the evidence.

The quirks that do fire and keep sites on cobolrt are real COBOL behaviour on these inputs: zoned overpunch signs (106 cases), binary truncation (94), figurative LOW/HIGH-VALUES compares (66), non-digit sign reads (16). Those stay in cobolrt by design.

## 5. Found and fixed in this round

| | |
|---|---|
| #10812 | idiomatic local promotion broke programs whose one-line members also named the field (COBIL00C did not compile) |
| #10813 | record DTO named from a digit-leading 01 item (ZECS001 did not compile) |
| #10696 fixes | `implements` placed before `extends`; Port interface missing the DTO wildcard imports (125 of 160 did not compile) |
| #10814 | fix for #10812 / #10813, merged |
| #10696 | structured SECTIONs + Port / Codec companions, merged |
| #10819 | `det_survey` / `det_port` translation-profile options, so any estate can be surveyed and proven under a profile |
| #10823 | exit report: type-aware rule governance (part 1 of #10821) |
| open | #10815 carry COBOL comments, #10821 per-site telemetry, #10822 typed working storage |

## 6. Reproduce

```
# survey an estate under a profile (gitgalaxy, after #10819)
python3 tests/tools/det_survey.py --work OUT --style structured --typed --groups --idiomatic --emit-companions --corpus cics-genapp
# prove every case under a profile (JDK 17)
python3 tests/tools/det_port.py run --all-cases --work OUT --style structured --typed --groups --idiomatic
# exit-route report for one case
python3 tests/tools/cobolrt_exit_report.py TELEMETRY.json --program LGACDB01 --source Lgacdb01Service.java
```

The nativeness / marker scoring script used here is not in gitgalaxy yet; its numbers are in [`scores/`](scores/).

## Contents

- [`det-java/`](det-java/): the P3 Java for the estates whose licences this repository already carries (CardDemo, CBSA, GenApp, zECS, zopeneditor; see `THIRD_PARTY_NOTICES.md`). One folder per program: the service class, its record DTOs, Port and Codec. The DBB mortgage, health-APIs and CICS async estates are scored above but their Java is not published here.
- [`evidence/`](evidence/): the official evidence, readiness, progress and cobolrt-rules reports.
- [`fires/`](fires/README.md): cobolrt telemetry roll-up and per-case exit-route reports.
- [`scores/`](scores/): nativeness and code markers for every tree measured.
- [`surveys/`](surveys/): whole-estate translation surveys per profile.
