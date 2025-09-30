package be.kdg.programming3.projectspring.service;

import be.kdg.programming3.projectspring.domain.Customer;
import be.kdg.programming3.projectspring.domain.Genre;
import be.kdg.programming3.projectspring.domain.Movie;
import be.kdg.programming3.projectspring.exceptions.DataBaseException;
import be.kdg.programming3.projectspring.exceptions.MovieAlreadyRentedByCustomer;
import be.kdg.programming3.projectspring.repository.CustomerRepository;
import be.kdg.programming3.projectspring.repository.MovieRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Profile({"JDBCTemplate","JPATemplate","javaCollection"})
public class MovieServiceImpl implements MovieService {

    private final MovieRepository movieRepository;
    private final CustomerRepository customerRepository;

    @Autowired
    public MovieServiceImpl(MovieRepository movieRepository, CustomerRepository customerRepository) {
        this.movieRepository = movieRepository;
        this.customerRepository = customerRepository;
    }


    @Override
    public List<Movie> getAllMovies(){
        return movieRepository.getAllMovies();
    }

    @Override
    public Movie getMovie(int movieId) {
        return movieRepository.getMovie(movieId);
    }

    @Override
    public Movie createMovie(Movie movie) {
        return movieRepository.createMovie(movie);
    }

    @Override
    public void deleteMovie(int movieId) {
        Movie movie = movieRepository.getMovie(movieId);
        movieRepository.deleteMovie(movie);
    }

    @Override
    public void updateMovie(Movie movie) {
        movieRepository.updateMovie(movie);
    }

    @Override
    @Transactional
    public void addRenter(int movieId, int customerId) {
        Movie movie = movieRepository.getMovie(movieId);
        Customer customer = customerRepository.getCustomer(customerId);

        if (movie.getRentedBy().contains(customer)){
            throw new MovieAlreadyRentedByCustomer("Movie already rented by the customer");

        }

        movie.getRentedBy().add(customer);
        movieRepository.updateMovie(movie);
    }

    @Transactional
    @Override
    public void removeRenter(int movieId, int customerId) {
        Movie movie = movieRepository.getMovie(movieId);
        Customer customer = customerRepository.getCustomer(customerId);

        movie.getRentedBy().remove(customer);
        movieRepository.updateMovie(movie);
    }

    @Override
    public List<Movie> searchMoviesByGenreOrderByReleaseDateAsc(Genre genre) {
        return movieRepository.searchMoviesByGenreOrderByReleaseDateAsc(genre);
    }


}
