# zopeneditor: GitGalaxy scan, source vs generated Java

Both trees scanned by the same GitGalaxy engine. Source side: the program code (cobol, pli, hlasm, rexx); Java side: every generated `.java` file.

| metric | source | generated Java |
|---|---|---|
| Source files | 23 | 40 |
| Total lines | 3438 | 3976 |
| Code lines | 2456 | 2638 |
| Functions (paragraphs / methods) | 71 | 190 |
| Mean function complexity | 3.69 | 2.91 |
| Max function complexity | 16 | 107 |
| Mean function length (lines) | 30.3 | 9.6 |
| Functions with complexity > 10 | 7 | 9 |
| Cognitive-load exposure (mean, 0-100) | 24.8 | 7.3 |
| Tech-debt exposure | 5.2 | 40.0 |
| Safety exposure | 34.7 | 40.8 |
| Verification exposure | 12.5 | 14.0 |
| Documentation exposure | 56.5 | 36.2 |
| API-exposure | 0.7 | 8.9 |
| State-flux exposure | 44.9 | 20.0 |

Source estate by language: cobol 13, jcl 10, plaintext 7, shell 4, rexx 4, pli 4, yaml 3, markdown 2, json 2, hlasm 2.

How to read it: the generated Java is the estate's STRUCTURE -- entities, DTOs, services, endpoints, batch jobs, wiring -- with each program's PROCEDURE DIVISION left as a traced TODO (migration_worklist.md). So its functions are small and simple, and its tech-debt exposure counts those TODO markers; the business logic moves over per program (see ../../equivalence).
