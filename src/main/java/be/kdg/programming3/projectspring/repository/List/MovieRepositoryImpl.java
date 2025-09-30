package be.kdg.programming3.projectspring.repository.List;

import be.kdg.programming3.projectspring.domain.Customer;
import be.kdg.programming3.projectspring.domain.Genre;
import be.kdg.programming3.projectspring.domain.Movie;
import be.kdg.programming3.projectspring.repository.MovieRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Repository
@Profile("javaCollection")
public class MovieRepositoryImpl implements MovieRepository {

    private static List<Movie> movieList = new ArrayList<Movie>();
    private final Logger logger = LoggerFactory.getLogger(MovieRepositoryImpl.class);

    @Autowired
    public MovieRepositoryImpl(List<Movie> initalList) {
        movieList.addAll(initalList);
    }

    //creating a movie
    @Override
    public Movie createMovie(Movie movie) {
        movie.setMovieId(movieList.size()+1);
        movieList.add(movie);
        logger.info("Created movie: " + movie.getTitle()+" with ID: " + movie.getMovieId());
        return movie;
    }

    //get specific movie with specific ID
    @Override
    public Movie getMovie(int movieId) {
        logger.info("Movie with ID: " + movieId + " found.");
        return movieList.stream().filter(movie -> movie.getMovieId() == movieId).findFirst().orElse(null);
    }

    //getting all the movies
    @Override
    public List<Movie> getAllMovies() {
        logger.info("Get all movies.");
        return movieList;
    }


    //updating the customer
    @Override
    public void updateMovie(Movie movie) {
        for (int i = 0; i < movieList.size(); i++) {
            if (movieList.get(i).getMovieId() == movie.getMovieId()) {
                movieList.set(i, movie);
                logger.info("Movie with ID: " + movie.getMovieId() + " updated.");
                return;
            }
        }

    }

    //deleting a movie
    @Override
    public void deleteMovie(Movie movie) {
        logger.info("Deleting movie with ID: " + movie.getMovieId());
        if (!movieList.removeIf(m -> m.getMovieId() == movie.getMovieId())) {
            throw new IllegalArgumentException("Movie with ID "+movie.getMovieId()+" not found.");
        }
    }

    @Override
    public List<Movie> searchMoviesByGenreOrderByReleaseDateAsc(Genre genre) {
        return movieList.stream().filter(movie -> movie.getGenre() == genre).sorted(Comparator.comparing(Movie::getReleaseDate)).collect(Collectors.toList());
    }


}
