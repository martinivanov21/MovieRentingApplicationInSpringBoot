package be.kdg.programming3.projectspring.repository.JDBC;

import be.kdg.programming3.projectspring.domain.Customer;
import be.kdg.programming3.projectspring.domain.Genre;
import be.kdg.programming3.projectspring.domain.Movie;
import be.kdg.programming3.projectspring.domain.RentalStore;
import be.kdg.programming3.projectspring.exceptions.DataBaseException;
import be.kdg.programming3.projectspring.presentation.converter.GenreConverter;
import be.kdg.programming3.projectspring.repository.MovieRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.servlet.View;

import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Repository
@Profile("JDBCTemplate")
public class MovieJDBCTemplateRepository  implements MovieRepository {


   private Logger logger = LoggerFactory.getLogger(MovieJDBCTemplateRepository.class);
   private JdbcTemplate jdbcTemplate;
   private SimpleJdbcInsert insertMovie;
   private GenreConverter genreConverter = new GenreConverter();



   @Autowired
    public MovieJDBCTemplateRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
        this.insertMovie = new SimpleJdbcInsert(jdbcTemplate).withTableName("MOVIE").usingGeneratedKeyColumns("MOVIE_ID");;

    }

    //mapping the resultset to a domain object
   private Movie mapRowToMovie(ResultSet rs, int rowNum) throws SQLException {
       Movie movie = new Movie();
       movie.setMovieId(rs.getInt("MOVIE_ID"));
       movie.setTitle(rs.getString("TITLE"));
       movie.setGenre(genreConverter.convert(rs.getString("GENRE")));
       movie.setReleaseDate(rs.getDate("RELEASE_DATE").toLocalDate());
       movie.setLanguage(rs.getString("LANGUAGE"));
       movie.setPrice(rs.getDouble("PRICE"));
        return movie;
   }
    // fetching all movies with the renters
   private List<Movie> getAllMoviesWithRenters(){
       //fetch all movies
       String movieSql = "SELECT * FROM movie ORDER BY MOVIE_ID ASC ";
       List<Movie> movieList = jdbcTemplate.query(movieSql,this::mapRowToMovie);

       String rentedBySql = "Select c.*, rs.NAME_OF_STORE from customer c inner join rented_movies rm ON c.customer_id = rm.customer_id left join RENTAL_STORE rs on (c.CUSTOMER_OF_STORE = rs.STORE_ID) where rm.movie_id=?";

       for (Movie movie : movieList) {
           List<Customer> rentedBy = jdbcTemplate.query(rentedBySql, new Object[]{movie.getMovieId()}, (rs, rowNum) -> {
               Customer customer = new Customer();
               customer.setCustomerId(rs.getInt("CUSTOMER_ID"));
               customer.setFirstName(rs.getString("FIRST_NAME"));
               customer.setLastName(rs.getString("LAST_NAME"));
               customer.setDateOfBirth(rs.getDate("DATE_OF_BIRTH").toLocalDate());
               customer.setEmail(rs.getString("EMAIL"));

               RentalStore store = new RentalStore();
               store.setStoreId(rs.getInt("CUSTOMER_OF_STORE"));
               store.setStoreName(rs.getString("NAME_OF_STORE"));
               customer.setCustomerOfStore(store);

               return customer;
           });
           movie.setRentedBy(rentedBy);
       }
       return movieList;

   }


   //creating a movie
    @Override
    public Movie createMovie(Movie movie) {
       Map<String, Object> params = new HashMap<>();
        params.put("TITLE", movie.getTitle());
        params.put("GENRE", movie.getGenre().name());
        params.put("RELEASE_DATE", Date.valueOf(movie.getReleaseDate()));
        params.put("LANGUAGE", movie.getLanguage());
        params.put("PRICE", movie.getPrice());

        movie.setMovieId(insertMovie.executeAndReturnKey(params).intValue());
        return movie;
    }

    //getting a specific movie
    @Override
    public Movie getMovie(int movieId) {
        return jdbcTemplate.queryForObject("SELECT * FROM MOVIE WHERE MOVIE_ID=?",this::mapRowToMovie,movieId);
    }

    @Override
    public List<Movie> getAllMovies() {
        try {
            List<Movie> movies = jdbcTemplate.query("SELECT * FROM MOVIE", this::mapRowToMovie);
//            List<Movie> movies = getAllMoviesWithRenters();

            for (Movie movie : movies) {
                movie.setRentedBy(fetchRentedByCustomers(movie.getMovieId()));
            }
            return movies;
        } catch (DataAccessException e) {
           logger.error(e.getMessage());
           throw new DataBaseException("Problem getting all the movies...", e);
       }

    }

    //updating a movie
    @Override
    public void updateMovie(Movie movie) {
        try {

            jdbcTemplate.update(
                    "UPDATE MOVIE SET TITLE = ?, GENRE = ?, RELEASE_DATE = ?, LANGUAGE = ?, PRICE = ? WHERE MOVIE_ID = ?", movie.getTitle(), movie.getGenre().getName(), Date.valueOf(movie.getReleaseDate()), movie.getLanguage(), movie.getPrice(), movie.getMovieId()
            );

            // clears the renters movies
            jdbcTemplate.update("DELETE FROM RENTED_MOVIES WHERE MOVIE_ID = ?", movie.getMovieId());

            // adds the new renters
            for (Customer customer : movie.getRentedBy()) {
                addRenterToMovie(movie.getMovieId(), customer.getCustomerId());
            }
        } catch (DataAccessException e)  {
            logger.error(e.getMessage());
            throw new DataBaseException("Problem updating the movie...", e);
        }

    }

    //deleting a movie
    @Transactional
    @Override
    public void deleteMovie(Movie movie) {
       Movie movieToDelete = getMovie(movie.getMovieId());
        try{
            jdbcTemplate.update("DELETE FROM RENTED_MOVIES WHERE MOVIE_ID =?",movieToDelete);
            jdbcTemplate.update("DELETE FROM MOVIE WHERE MOVIE_ID =?",movieToDelete);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            throw new DataBaseException("Problem deleting the movie...", e);
        }
    }

    //finding a movie by genre and release date and order them by the oldest
    @Override
    public List<Movie> searchMoviesByGenreOrderByReleaseDateAsc(Genre genre) {
        String sql = "SELECT * FROM MOVIE WHERE genre = ? ORDER BY release_date ASC";
        return jdbcTemplate.query(sql,this::mapRowToMovie,genre.getName());
    }

    private List<Customer> fetchRentedByCustomers(int movieId) {

        String sql = "SELECT c.*, rs.NAME_OF_STORE FROM CUSTOMER c left join RENTED_MOVIES r ON c.CUSTOMER_ID = r.customer_id left join RENTAL_STORE rs ON c.CUSTOMER_ID = rs.STORE_ID WHERE r.movie_id = ?";


            try {
                return jdbcTemplate.query(sql, new Object[]{movieId}, (rs, rowNum) -> {
                    Customer customer = new Customer();
                    customer.setCustomerId(rs.getInt("CUSTOMER_ID"));
                    customer.setFirstName(rs.getString("FIRST_NAME"));
                    customer.setLastName(rs.getString("LAST_NAME"));
                    customer.setDateOfBirth(rs.getDate("DATE_OF_BIRTH").toLocalDate());
                    customer.setEmail(rs.getString("EMAIL"));

                    int storeId = rs.getInt("CUSTOMER_OF_STORE");
                    if (!rs.wasNull()) {
                        RentalStore store = new RentalStore();
                        store.setStoreId(storeId);
                        store.setStoreName(rs.getString("NAME_OF_STORE"));
                        customer.setCustomerOfStore(store);
                    }

                    return customer;
                });
            } catch (DataAccessException e) {
                logger.error("Error fetching renters for movieId: " + movieId, e);
                throw new DataBaseException("Failed to fetch renters for the movie.", e);
            }

    }

    //inserting a renter to a movie
    @Transactional
    public void addRenterToMovie(int movieId, int customerId) {
        String sql = "INSERT INTO rented_movies (movie_id, customer_id) VALUES (?, ?)";
        try {
            jdbcTemplate.update(sql, movieId, customerId);
        } catch (DataAccessException e) {
            logger.error("Error adding renter to movie: " + e.getMessage());
            throw new DataBaseException("Failed to add renter to movie.", e);
        }
    }


}
