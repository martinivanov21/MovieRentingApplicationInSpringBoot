package be.kdg.programming3.projectspring.service;

import be.kdg.programming3.projectspring.domain.Genre;
import be.kdg.programming3.projectspring.domain.Movie;

import java.util.List;


public interface MovieService {

    List<Movie> getAllMovies();
    Movie getMovie(int movieId);
    Movie createMovie(Movie movie);
    void deleteMovie(int movieId);
    void updateMovie(Movie movie);
    void addRenter(int movieId, int customerId);
    void removeRenter(int movieId, int customerId);
    List<Movie> searchMoviesByGenreOrderByReleaseDateAsc(Genre genre);

}
