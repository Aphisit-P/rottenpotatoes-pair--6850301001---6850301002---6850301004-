# Movie filter and sort scenarios

## What

- `docs/intent` and `docs/ai`: intent, assistant draft and team review
- `movie_filter.feature` and `movie_sort.feature`: 4 scenarios (happy + sad)
  using step definitions over `MovieCatalog`
- Added newest-first sorting acceptance coverage
- Closes #2

## How tested

- Local VS Code terminal:
  `.\mvnw.cmd -B verify`
- Result: Tests run: 19, Failures: 0, Errors: 0, Skipped: 0
- Checkstyle: 0 violations
- GitHub Actions `verify`: success on commit
  `cebbe53af7e618efb2f73e69f849ebfa8973520c`

## Review status

- CI check: green
- PR comments: Kraivid and Meentew have commented that they checked it
- Formal GitHub Approved reviews: not present yet
- The PR must receive the requested B/C approvals before merge

## AI used for

Spec and story draft only (`docs/ai/l3-draft.md`), reviewed against the intent.
