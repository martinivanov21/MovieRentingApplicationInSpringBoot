package be.kdg.programming3.projectspring.repository;

import be.kdg.programming3.projectspring.domain.Customer;
import be.kdg.programming3.projectspring.domain.Genre;
import be.kdg.programming3.projectspring.domain.Movie;
import org.springframework.stereotype.Repository;

import java.util.List;


public interface MovieRepository {
    Movie createMovie(Movie movie);
    Movie getMovie(int movieId);
    List<Movie> getAllMovies();
    void updateMovie(Movie movie);
    void deleteMovie(Movie movieID);
    List<Movie> searchMoviesByGenreOrderByReleaseDateAsc(Genre genre);
}
