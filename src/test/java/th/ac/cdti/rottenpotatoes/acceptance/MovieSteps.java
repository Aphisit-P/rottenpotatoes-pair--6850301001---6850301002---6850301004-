package th.ac.cdti.rottenpotatoes.acceptance;

import static org.assertj.core.api.Assertions.assertThat;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import th.ac.cdti.rottenpotatoes.domain.Movie;
import th.ac.cdti.rottenpotatoes.domain.MovieCatalog;
import th.ac.cdti.rottenpotatoes.domain.Rating;

/** Step definitions for the rating filter and sorting acceptance features. */
public class MovieSteps {

  private final List<Movie> movies = new ArrayList<>();
  private List<String> shown;

  /** Adds a movie to the test catalog. */
  @Given("a movie {string} rated {string} released in {int} is in the catalog")
  public void addMovieToTheCatalog(String title, String label, int year) {
    movies.add(new Movie(title, Rating.fromLabel(label), "", LocalDate.of(year, 1, 1)));
  }

  /** Filters the catalog by one rating label. */
  @When("I filter movies by rating {string}")
  public void filterMoviesByRating(String label) {
    shown = new MovieCatalog(movies).byRating(Rating.fromLabel(label)).stream()
        .map(Movie::title)
        .toList();
  }

  /** Checks that a title is in the visible result. */
  @Then("I should see {string}")
  public void shouldSee(String title) {
    assertThat(shown).contains(title);
  }

  /** Checks that a title is absent from the visible result. */
  @Then("I should not see {string}")
  public void shouldNotSee(String title) {
    assertThat(shown).doesNotContain(title);
  }

  /** Checks that the visible result is empty. */
  @Then("I should see no movies")
  public void shouldSeeNoMovies() {
    assertThat(shown).isEmpty();
  }

  /** Sorts the test catalog newest first. */
  @When("I sort movies newest first")
  public void sortMoviesNewestFirst() {
    shown = new MovieCatalog(movies).newestFirst(movies.size()).stream()
        .map(Movie::title)
        .toList();
  }

  /** Checks that the title appears first. */
  @Then("I should see {string} first")
  public void shouldSeeFirst(String title) {
    assertThat(shown).isNotEmpty();
    assertThat(shown.get(0)).isEqualTo(title);
  }

  /** Checks that the title appears second. */
  @Then("I should see {string} second")
  public void shouldSeeSecond(String title) {
    assertThat(shown).hasSizeGreaterThan(1);
    assertThat(shown.get(1)).isEqualTo(title);
  }
}
