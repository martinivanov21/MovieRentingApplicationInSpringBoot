package be.kdg.programming3.projectspring.repository.JPA;

import be.kdg.programming3.projectspring.domain.Customer;
import be.kdg.programming3.projectspring.domain.Genre;
import be.kdg.programming3.projectspring.domain.Movie;
import be.kdg.programming3.projectspring.repository.MovieRepository;
import jakarta.persistence.PersistenceContext;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;
import jakarta.persistence.EntityManager;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@Profile("JPATemplate")
public class MovieJPARepository implements MovieRepository {

    @PersistenceContext
    private EntityManager em;


    @Transactional
    @Override
    public Movie createMovie(Movie movie) {
        em.persist(movie);
        return movie;
    }

    @Override
    public Movie getMovie(int movieId) {
        return em.find(Movie.class, movieId);
    }

    @Override
    public List<Movie> getAllMovies() {
        return em.createQuery("select m from Movie m", Movie.class).getResultList();
    }

    @Transactional
    @Override
    public void updateMovie(Movie movie) {
        em.merge(movie);
    }

    @Transactional
    @Override
    public void deleteMovie(Movie movie) {
        movie = em.find(Movie.class, movie.getMovieId());
        if (movie != null) {
            em.remove(movie);
        }
    }

    @Override
    public List<Movie> searchMoviesByGenreOrderByReleaseDateAsc(Genre genre) {
        return em.createQuery("select m from Movie m where m.genre = :genre order by m.releaseDate ASC",Movie.class).setParameter("genre", genre).getResultList();
    }




}
