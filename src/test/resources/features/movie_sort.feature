Feature: Sort movies newest first
  As a moviegoer
  So that recent releases appear before older films
  I want the catalog and filtered list to be ordered newest first

  Scenario: Happy path - newer movie appears first
    Given a movie "Older" rated "PG" released in 1999 is in the catalog
    And a movie "Newer" rated "PG" released in 2024 is in the catalog
    When I sort movies newest first
    Then I should see "Newer" first
    And I should see "Older" second

  Scenario: Sad path - sorting an empty catalog
    When I sort movies newest first
    Then I should see no movies
