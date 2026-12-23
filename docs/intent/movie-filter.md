# Intent: Filter movies by rating
Author: Aphisit-P and team members, for the customer proxy
(a parent of an 8-year-old). Status: draft.

## Problem

A concerned parent needs to find movies suitable for a family quickly. The
current list requires the parent to inspect every movie, including titles and
content that do not match the chosen rating.

## Desired outcome

Given exactly one rating and an in-memory movie catalog, the parent should see
only movies with that rating. A rating with no matching movie should produce an
empty result instead of an exception. The result should remain independent of
the catalog and should be repeatable.

## Scope

- Plain Java domain classes: `Movie`, `Rating`, and `MovieCatalog`.
- Filter and list behavior only; no login, database, web UI, or personal data.
- Supported ratings: `G`, `PG`, `PG-13`, `R`, and `NC-17`.
- Cucumber acceptance tests run against the plain-Java domain.
- The existing movie catalog may be sorted newest first and filtered.

## Constraints

- Preserve the existing Movie domain rules.
- Do not modify the catalog during a filter operation.
- Empty matches are valid; invalid ratings are rejected.
- The implementation must pass Maven verify and GitHub Actions.

## Open questions

- Should the UI show an empty-state message, or should an empty result be
  shown directly when no movie matches?
- Should the user be allowed to choose multiple ratings at once?
- How should ties in release dates be resolved for newest-first sorting?

## Decision for this lab

Use one rating per call, return an empty list for a valid rating with no
matches, and reject a value outside the five supported labels. Browser UI
behavior is represented with Lo-Fi screens, but this implementation is tested
at the domain/Cucumber level.
