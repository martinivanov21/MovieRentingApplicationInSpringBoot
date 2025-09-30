package be.kdg.programming3.projectspring.repository.JDBC;

import be.kdg.programming3.projectspring.domain.Customer;
import be.kdg.programming3.projectspring.domain.Movie;
import be.kdg.programming3.projectspring.domain.RentalStore;
import be.kdg.programming3.projectspring.exceptions.DataBaseException;
import be.kdg.programming3.projectspring.presentation.converter.GenreConverter;
import be.kdg.programming3.projectspring.repository.CustomerRepository;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@Repository
@Profile("JDBCTemplate")
public class CustomerJDBCTemplateRepository implements CustomerRepository {

    private Logger logger = LoggerFactory.getLogger(CustomerJDBCTemplateRepository.class);
    private JdbcTemplate jdbcTemplate;
    private SimpleJdbcInsert insertCustomer;
    private GenreConverter genreConverter = new GenreConverter();


    @Autowired
    public CustomerJDBCTemplateRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
        this.insertCustomer = new SimpleJdbcInsert(jdbcTemplate).withTableName("CUSTOMER").usingGeneratedKeyColumns("CUSTOMER_ID");

    }

    //mapping the resultset to a domain object
    private Customer mapRowToCustomer(ResultSet rs, int rowNum) throws SQLException {
        Customer customer = new Customer();
        customer.setCustomerId(rs.getInt("CUSTOMER_ID"));
        customer.setFirstName(rs.getString("FIRST_NAME"));
        customer.setLastName(rs.getString("LAST_NAME"));
        customer.setDateOfBirth(rs.getDate("DATE_OF_BIRTH").toLocalDate());
        customer.setEmail(rs.getString("EMAIL"));

        RentalStore rentalStore = new RentalStore();
        rentalStore.setStoreId(rs.getInt("CUSTOMER_OF_STORE"));
        customer.setCustomerOfStore(rentalStore);

        return customer;
    }


    //method that will help me get the movies that customers rent
    public List<Customer> getAllCustomersWithRentedMoviesAndStores(){
        String customerSql = "SELECT c.*,rs.NAME_OF_STORE FROM CUSTOMER c inner join PUBLIC.RENTAL_STORE RS on RS.STORE_ID = c.CUSTOMER_OF_STORE order by CUSTOMER_ID";

        List<Customer> customerList = jdbcTemplate.query(customerSql, (rs,rowNum )->{
            Customer customer = mapRowToCustomer(rs,rowNum);

            RentalStore rentalStore = new RentalStore();
            rentalStore.setStoreId(rs.getInt("CUSTOMER_OF_STORE"));
            rentalStore.setStoreName(rs.getString("NAME_OF_STORE"));
            customer.setCustomerOfStore(rentalStore);

            return customer;

        });

        String rentalMoviesSql = "SELECT m.* from Movie m inner join rented_movies rm on m.Movie_id = rm.Movie_id inner join CUSTOMER c on c.CUSTOMER_ID = rm.CUSTOMER_ID where c.CUSTOMER_ID =?";

        for (Customer customer :customerList){
            List<Movie> rentedMovies = jdbcTemplate.query(rentalMoviesSql, new Object[]{customer.getCustomerId()},(rs, rowNum) -> {
                Movie movie = new Movie();
                movie.setMovieId(rs.getInt("MOVIE_ID"));
                movie.setTitle(rs.getString("TITLE"));
                movie.setGenre(genreConverter.convert(rs.getString("GENRE")));
                movie.setReleaseDate(rs.getDate("RELEASE_DATE").toLocalDate());
                movie.setLanguage(rs.getString("LANGUAGE"));
                movie.setPrice(rs.getDouble("PRICE"));
                return movie;
            });
            customer.setRentedMovies(rentedMovies);
        }
        return customerList;
    }

    //creating a customer
    @Override
    public Customer createCustomer(Customer customer) {
        String sql = "INSERT INTO CUSTOMER (FIRST_NAME, LAST_NAME, DATE_OF_BIRTH, EMAIL, CUSTOMER_OF_STORE) VALUES (?, ?, ?, ?, ?)";
        jdbcTemplate.update(sql,
                customer.getFirstName(),
                customer.getLastName(),
                customer.getDateOfBirth(),
                customer.getEmail(),
                customer.getCustomerOfStore().getStoreId());
        return customer;
    }

    //retrieving a customer
    @Override
    public Customer getCustomer(int customerId) {
        return jdbcTemplate.queryForObject("SELECT * FROM CUSTOMER WHERE CUSTOMER_ID= ?",this::mapRowToCustomer,customerId);
    }

    //showing all customers
    @Override
    public List<Customer> getAllCustomers() {
        try{
            List<Customer> customers = getAllCustomersWithRentedMoviesAndStores();
            return customers;
        }catch(DataAccessException e){
            logger.error("Error executing query", e.getCause());
            return null;
        }

    }

    //getting all customers with the rented Movies
    @Override
    public List<Customer> getAllCustomersByRentedMovie(int movieId) {
        try{
            return jdbcTemplate.query("SELECT DISTINCT * FROM CUSTOMER c join PUBLIC.RENTED_MOVIES rm on (c.CUSTOMER_ID = rm.CUSTOMER_ID) where rm.MOVIE_ID = ? ",this::mapRowToCustomer,movieId);
        }catch(DataAccessException e){
            logger.error("Error executing query", e.getCause());
            return null;
        }
    }

    //updating a customer
    @Transactional
    @Override
    public void updateCustomer(Customer customer) {
        try{
            jdbcTemplate.update("UPDATE CUSTOMER set FIRST_NAME= ?, LAST_NAME= ?, DATE_OF_BIRTH= ?, EMAIL=  ? where CUSTOMER_ID=?",
                    customer.getFirstName(),customer.getLastName(),customer.getDateOfBirth(),customer.getEmail(), customer.getCustomerId());
        }catch(DataAccessException e){
            logger.error(e.getMessage());
            throw new DataBaseException("Problem updating the rental store...", e);
        }
    }

    //deleting a customer
    @Transactional
    @Override
    public void deleteCustomer(Customer customer) {
        try{
            jdbcTemplate.update("DELETE FROM RENTED_MOVIES WHERE CUSTOMER_ID= ?",customer.getCustomerId());
            jdbcTemplate.update("DELETE FROM CUSTOMER WHERE CUSTOMER_ID= ?",customer.getCustomerId());
        } catch(DataAccessException e){
            logger.error(e.getMessage());
            throw new DataBaseException("Problem deleting the customer...", e);
        }

    }

    //find the customers born after 2000 and rent min of 2 movies
    @Override
    public List<Customer> findCustomersByBornAfterAndRentingMovies(LocalDate date, int minMovies) {
        String query = "Select c.* from CUSTOMER c join rented_movies rm on (c.CUSTOMER_ID= rm.CUSTOMER_ID) where c.DATE_OF_BIRTH >= ? group by c.CUSTOMER_ID having COUNT(rm.MOVIE_ID) >= ?";
        return jdbcTemplate.query(query,this::mapRowToCustomer,date,minMovies);
    }

    //finding all the customers by a rent store
    @Override
    public List<Customer> findCustomersByStoreId(int storeId) {
        String query = "Select * from CUSTOMER where CUSTOMER_ID = ?";
        return jdbcTemplate.query(query,this::mapRowToCustomer,storeId);
    }

}
