# carddemo: GitGalaxy scan, source vs generated Java

Both trees scanned by the same GitGalaxy engine. Source side: the program code (cobol); Java side: every generated `.java` file.

| metric | source | generated Java |
|---|---|---|
| Source files | 109 | 322 |
| Total lines | 41126 | 35187 |
| Code lines | 32562 | 22233 |
| Functions (paragraphs / methods) | 901 | 1437 |
| Mean function complexity | 3.21 | 2.48 |
| Max function complexity | 97 | 108 |
| Mean function length (lines) | 24.1 | 9.4 |
| Functions with complexity > 10 | 63 | 68 |
| Cognitive-load exposure (mean, 0-100) | 28.8 | 6.7 |
| Tech-debt exposure | 1.6 | 28.6 |
| Safety exposure | 30.4 | 39.0 |
| Verification exposure | 24.4 | 9.6 |
| Documentation exposure | 43.1 | 28.0 |
| API-exposure | 1.7 | 14.8 |
| State-flux exposure | 42.2 | 24.5 |

Source estate by language: cobol 109, jcl 62, bms 21, hlasm 12, plaintext 11, shell 9, markdown 6, db2_sql 6, csd 4.

How to read it: the generated Java is the estate's STRUCTURE -- entities, DTOs, services, endpoints, batch jobs, wiring -- with each program's PROCEDURE DIVISION left as a traced TODO (migration_worklist.md). So its functions are small and simple, and its tech-debt exposure counts those TODO markers; the business logic moves over per program (see ../../equivalence).
