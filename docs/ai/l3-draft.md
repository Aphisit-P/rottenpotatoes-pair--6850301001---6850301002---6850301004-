# AI Draft: Movie rating filter

Tool: Claude Haiku 5.5
Date: 2026-11-24
Prompt: docs/ai/l3-prompt.txt

## Functional scope

- Recognise exactly `G`, `PG`, `PG-13`, `R`, and `NC-17`.
- Return every movie whose rating equals the selected rating.
- Return an empty list when a valid rating has no matches.
- Reject invalid, empty, or null rating values.
- Do not modify the catalog.
- Keep plain-Java filtering and ordering independent of login or database use.

## User stories

### Filter by rating

As a concerned parent,
So that I can quickly browse movies appropriate for my family,
I want to select one rating and see only matching movies.

Acceptance criteria:

- Selecting a supported rating returns only matching movies.
- Selecting a supported rating with no matches returns an empty list.
- Selecting an unsupported rating is rejected.
- Filtering does not add, remove, or reorder the catalog.

### Newest first

As a moviegoer,
So that recent releases appear first,
I want the complete and filtered lists ordered by release date, newest first.

## Gherkin

```gherkin
Feature: Filter movies by rating

  Scenario: Parent sees only PG-13 movies
    Given a movie "Men In Black" rated "PG-13" released in 1997 is in the catalog
    And a movie "Alien" rated "R" released in 1979 is in the catalog
    When I filter movies by rating "PG-13"
    Then I should see "Men In Black"
    And I should not see "Alien"

  Scenario: No movie has the chosen rating
    Given a movie "Men In Black" rated "PG-13" released in 1997 is in the catalog
    And a movie "Alien" rated "R" released in 1979 is in the catalog
    When I filter movies by rating "G"
    Then I should see no movies
```

## Assumptions

- One rating is selected at a time.
- Rating matching is exact and case-sensitive.
- A release date, not catalog insertion date, determines newest-first order.
- Ties in release dates are not specified.
