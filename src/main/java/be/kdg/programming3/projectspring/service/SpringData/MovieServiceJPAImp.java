package be.kdg.programming3.projectspring.service.SpringData;

import be.kdg.programming3.projectspring.domain.Customer;
import be.kdg.programming3.projectspring.domain.Genre;
import be.kdg.programming3.projectspring.domain.Movie;
import be.kdg.programming3.projectspring.exceptions.MovieAlreadyRentedByCustomer;
import be.kdg.programming3.projectspring.repository.SpringData.CustomerJPADATARepository;
import be.kdg.programming3.projectspring.repository.SpringData.MovieJPADATARepository;
import be.kdg.programming3.projectspring.service.MovieService;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Profile("Week10JPARep")
@Transactional
public class MovieServiceJPAImp implements MovieService {


    private final CustomerJPADATARepository customerRepository;
    private final MovieJPADATARepository movieRepository;
    private Logger logger = LoggerFactory.getLogger(MovieServiceJPAImp.class);

    @Autowired
    public MovieServiceJPAImp(MovieJPADATARepository movieRepository, CustomerJPADATARepository customerRepository) {
        this.movieRepository = movieRepository;
        this.customerRepository = customerRepository;
    }

    @Override
    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }

    @Override
    public Movie getMovie(int movieId) {
        return movieRepository.findById(movieId).get();
    }

    @Override
    public Movie createMovie(Movie movie) {
        return movieRepository.save(movie);
    }

    @Override
    public void deleteMovie(int movieId) {
        movieRepository.deleteById(movieId);
    }

    @Override
    public void updateMovie(Movie movie) {
        movieRepository.save(movie);
    }

    //adding a renter to the movie
    @Transactional
    @Override
    public void addRenter(int movieId, int customerId) {
        Movie movie = movieRepository.findById(movieId).orElseThrow(() -> new IllegalArgumentException("Movie not found with ID: " + movieId));
        Customer customer = customerRepository.findById(customerId).orElseThrow(() -> new IllegalArgumentException("Customer not found with ID: " + customerId));

        if (movie.getRentedBy().contains(customer)) {
            throw new MovieAlreadyRentedByCustomer("Renter already in progress");
        }
        movie.getRentedBy().add(customer);
        movieRepository.save(movie);
    }

    @Transactional
    @Override
    public void removeRenter(int movieId, int customerId) {
        Movie movie = movieRepository.findById(movieId).orElseThrow(()-> new RuntimeException());
        Customer customer = customerRepository.findById(customerId).orElseThrow(()-> new RuntimeException());

        //remove the customer from the movie list
        movie.getRentedBy().remove(customer);
        //save the movie to persist changes in the join table
        movieRepository.save(movie);
    }

    public List<Movie> searchMoviesByGenreOrderByReleaseDateAsc(Genre genre) {
        return movieRepository.findByGenreOrderByReleaseDateAsc(genre);
    }
}
