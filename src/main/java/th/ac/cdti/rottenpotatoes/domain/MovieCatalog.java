package th.ac.cdti.rottenpotatoes.domain;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

/** Provides in-memory filtering and ordering operations for movies. */
public final class MovieCatalog {
  private final List<Movie> movies;

  /** Creates a catalog containing a copy of the supplied movies. */
  public MovieCatalog(List<Movie> movies) {
    this.movies = List.copyOf(movies);
  }

  /** Returns movies matching one rating, sorted by title. */
  public List<Movie> byRating(Rating rating) {
    return movies.stream()
        .filter(movie -> movie.rating() == rating)
        .sorted().toList();   // ใช้ compareTo ของ Movie
  }

  /** Returns all movie titles sorted alphabetically. */
  public List<String> titlesSorted() {
    return movies.stream().sorted().map(Movie::title).toList();
  }

  /** Returns up to the requested number of newest movies. */
  public List<Movie> newestFirst(int limit) {
    return movies.stream()
        .sorted(Comparator.comparing(Movie::releaseDate).reversed())
        .limit(limit).toList();
  }

  /** Finds a movie by title without regard to letter case. */
  public Optional<Movie> findByTitle(String title) {
    return movies.stream()
        .filter(movie -> movie.title().equalsIgnoreCase(title))
        .findFirst();
  }
}