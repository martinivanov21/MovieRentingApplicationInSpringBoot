package be.kdg.programming3.projectspring.presentation.config;

import be.kdg.programming3.projectspring.domain.Customer;
import be.kdg.programming3.projectspring.domain.Genre;
import be.kdg.programming3.projectspring.domain.Movie;
import be.kdg.programming3.projectspring.domain.RentalStore;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Configuration
public class DataFactory {


    public static List<Movie> moviesList = new ArrayList<Movie>();
    public static List<Customer> customersList = new ArrayList<Customer>();
    public static List<RentalStore> rentalStoreList = new ArrayList<>();
    @Bean
    public List<Customer> customersList() {
        seed();
        return customersList;
    }

    @Bean
    public List<Movie> moviesList() {
        seed();
        return moviesList;
    }

    @Bean
    public List<RentalStore> rentalStoreList() {
        seed();
        return rentalStoreList;
    }


    public static void seed() {
        RentalStore store1 = new RentalStore(1, "MovieLand", "New York City", "movieland@lamp.com");
        RentalStore store2 = new RentalStore(2, "Cinematron", "Amsterdam", "cinematron@lamp.com");
        RentalStore store3 = new RentalStore(3, "Cinema Antwerp", "Antwerp", "cinemaantwerp@lamp.com");

        Movie movie1 = new Movie(1, "Dune 2", Genre.SCI_FI, LocalDate.of(2024, 2, 28), "English", 24.99);
        Movie movie2 = new Movie(2, "Oppenheimer", Genre.THRILLER, LocalDate.of(2023, 7, 21), "English", 17.99);
        Movie movie3 = new Movie(3, "Barbie", Genre.COMEDY, LocalDate.of(2021, 7, 21), "English", 17.99);
        Movie movie4 = new Movie(4, "Beetlejuice Beetlejuice", Genre.HORROR, LocalDate.of(2024, 9, 10), "English", 20.00);
        Movie movie5 = new Movie(5, "Red Sparrow", Genre.THRILLER, LocalDate.of(2018, 3, 2), "English, Russian", 9.99);
        Movie movie6 = new Movie(6, "The Greatest Showman", Genre.ROMANCE, LocalDate.of(2017, 12, 20), "English", 6.98);

        Customer customer1 = new Customer(1, "Margot", "Robbie", LocalDate.of(1990, 7, 2), "margotrobie72@lamp.com");
        Customer customer2 = new Customer(2, "Cillian", "Murphy", LocalDate.of(1976, 6, 25), "murphyyy76@lamp.com");
        Customer customer3 = new Customer(3, "Radu", "Kishkovich", LocalDate.of(2004, 10, 29), "radubro2019@lamp.com");
        Customer customer4 = new Customer(4, "Vesela", "Kujukova", LocalDate.of(2004, 12, 8), "vesi081204@lamp.com");

        customer1.rentMovie(movie3);
        customer1.rentMovie(movie2);
        customer2.rentMovie(movie2);
        customer2.rentMovie(movie5);
        customer3.rentMovie(movie4);
        customer4.rentMovie(movie6);
        customer4.rentMovie(movie1);

        store1.addCustomer(customer2);
        store2.addCustomer(customer1);
        store3.addCustomer(customer3);
        store3.addCustomer(customer4);


        moviesList = new ArrayList<>(List.of(movie1, movie2, movie3, movie4, movie5, movie6));
        customersList = new ArrayList<>(List.of(customer1, customer2, customer3, customer4));
        rentalStoreList = new ArrayList<>(List.of(store1, store2, store3));

    }
}
