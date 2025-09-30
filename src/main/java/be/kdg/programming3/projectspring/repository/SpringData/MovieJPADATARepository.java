package be.kdg.programming3.projectspring.repository.SpringData;

import be.kdg.programming3.projectspring.domain.Genre;
import be.kdg.programming3.projectspring.domain.Movie;
import jakarta.validation.constraints.NotBlank;
import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
@Profile("Week10JPARep")
public interface MovieJPADATARepository extends JpaRepository<Movie, Integer> {

    @Query("select m from Movie m join  fetch m.rentedBy where m.movieId = :movieId")
    Optional<Movie> findMovieByRentedBy(@Param("movieId") int movieId);

    List<Movie> findByGenreOrderByReleaseDateAsc(Genre genre);
}
