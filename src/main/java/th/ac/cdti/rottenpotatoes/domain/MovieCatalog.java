package th.ac.cdti.rottenpotatoes.domain;

import java.util.Comparator;
import java.util.List;
import java.util.Objects;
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

  /**
   * Returns the movies that have exactly the given rating.
   *
   * <p>Contract (committed before any implementation, A1):
   *
   * <ul>
   *   <li>The result contains every movie whose {@link Movie#rating()} equals {@code rating} and
   *       no other movie.
   *   <li>The result keeps the catalogue order, that is the order the movies were given to the
   *       constructor. It is not sorted.
   *   <li>The result is unmodifiable: {@code add}, {@code remove} and {@code set} on it throw
   *       {@link UnsupportedOperationException}.
   *   <li>When no movie has the rating, the result is an empty list, never {@code null}.
   *   <li>A {@code null} rating throws {@link NullPointerException} whose message names the
   *       parameter {@code rating}.
   * </ul>
   *
   * @param rating the rating to match
   * @return an unmodifiable list of the matching movies in catalogue order, empty when none
   * @throws NullPointerException if {@code rating} is {@code null}
   */
  public List<Movie> findByRating(Rating rating) {
    Objects.requireNonNull(rating, "rating");
    return movies.stream()
        .filter(movie -> movie.rating() == rating)
        .toList();
  }

  /** Finds a movie by title without regard to letter case. */
  public Optional<Movie> findByTitle(String title) {
    return movies.stream()
        .filter(movie -> movie.title().equalsIgnoreCase(title))
        .findFirst();
  }
}