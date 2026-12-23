# AI_LOG

| Date | Who | Tool | What it produced | How it was verified | Kept or rejected |
|---|---|---|---|---|---|
| 2026-11-24 | A | Claude Haiku 5.5 via Lab kit | Filter spec and Gherkin draft | Compared with intent and reviewed locally | Kept after edits; scope and assumptions changed |
| 2026-12-09 | Aphisit-P and Kraivid; Meentew contributed to test design and review | Copilot SDK in VS Code | Four contract tests, `findByRating` implementation, and whitespace cleanup in `MovieSteps.java` | Draft: 13 tests, 3 failures; fixed `verify`: 24 tests pass, 0 Checkstyle violations; null-guard mutant caught | Rejected title sorting, mutable results, and null-as-all; retained the positive-path test |
