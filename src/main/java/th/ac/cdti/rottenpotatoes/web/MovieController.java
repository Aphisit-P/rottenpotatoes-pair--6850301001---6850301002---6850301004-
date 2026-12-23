package th.ac.cdti.rottenpotatoes.web;

import java.time.LocalDate;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import th.ac.cdti.rottenpotatoes.domain.Movie;
import th.ac.cdti.rottenpotatoes.domain.MovieCatalog;
import th.ac.cdti.rottenpotatoes.domain.Rating;

/** Serves movie data to the web page. */
@RestController
public class MovieController {
  private final List<Movie> movies = SampleMovies.all();

  /** Movie as shown on the page, with the rating label such as PG-13. */
  public record MovieView(String title, String rating, String description, LocalDate releaseDate) {
  }

  /** Lists movies, optionally filtered by rating, sorted by title or newest first. */
  @GetMapping("/api/movies")
  public List<MovieView> list(
      @RequestParam(defaultValue = "") String rating,
      @RequestParam(defaultValue = "title") String sort) {
    List<Movie> found = rating.isEmpty()
        ? movies
        : new MovieCatalog(movies).byRating(Rating.fromLabel(rating));
    List<Movie> ordered = "newest".equals(sort)
        ? new MovieCatalog(found).newestFirst(found.size())
        : found.stream().sorted().toList();
    return ordered.stream()
        .map(m -> new MovieView(
            m.title(), m.rating().label(), m.description(), m.releaseDate()))
        .toList();
  }
}
