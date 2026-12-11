# dsf-pli: GitGalaxy scan, source vs generated Java

Both trees scanned by the same GitGalaxy engine. Source side: the program code (cobol, pli); Java side: every generated `.java` file.

| metric | source | generated Java |
|---|---|---|
| Source files | 1480 | 1046 |
| Total lines | 583406 | 65491 |
| Code lines | 495513 | 30756 |
| Functions (paragraphs / methods) | 4431 | 3555 |
| Mean function complexity | 14.8 | 0.32 |
| Max function complexity | 616 | 223 |
| Mean function length (lines) | 113.9 | 4.5 |
| Functions with complexity > 10 | 1390 | 12 |
| Cognitive-load exposure (mean, 0-100) | 41.8 | 0.6 |
| Tech-debt exposure | 4.3 | 69.8 |
| Safety exposure | 61.5 | 21.4 |
| Verification exposure | 33.7 | 3.1 |
| Documentation exposure | 99.9 | 5.2 |
| API-exposure | 14.6 | 21.7 |
| State-flux exposure | 88.5 | 1.2 |

Source estate by language: pli 1473, cobol 7, markdown 2, plaintext 1.

How to read it: the generated Java is the estate's STRUCTURE -- entities, DTOs, services, endpoints, batch jobs, wiring -- with each program's PROCEDURE DIVISION left as a traced TODO (migration_worklist.md). So its functions are small and simple, and its tech-debt exposure counts those TODO markers; the business logic moves over per program (see ../../equivalence).
