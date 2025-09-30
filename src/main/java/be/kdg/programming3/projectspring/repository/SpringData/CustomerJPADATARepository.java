package be.kdg.programming3.projectspring.repository.SpringData;

import be.kdg.programming3.projectspring.domain.Customer;
import be.kdg.programming3.projectspring.domain.Movie;
import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.swing.*;
import java.time.LocalDate;
import java.util.List;
;

@Repository
@Profile("Week10JPARep")
public interface CustomerJPADATARepository extends JpaRepository<Customer,Integer> {

    @Query("select c from Customer c join c.rentedMovies m where m.movieId= :movieId")
    List<Customer> findCustomersByRentedMovie(@Param("movieId") int movieId);


    //customers who rent 2 or more than 2 movies and are born after 2000
    @Query("select c from Customer c where c.dateOfBirth > :date and size(c.rentedMovies) >= :minMovies")
     List<Customer> findCustomersByBornAfterAndRentingMovies(@Param("date") LocalDate date, @Param("minMovies") int minMovies);

    @Query("select c from Customer c where c.customerOfStore.storeId =:storeId")
    List<Customer> findCustomersByStoreId(@Param("storeId") int storeId);




}
