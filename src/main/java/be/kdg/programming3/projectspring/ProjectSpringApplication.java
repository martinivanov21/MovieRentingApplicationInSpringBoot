package be.kdg.programming3.projectspring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
public class ProjectSpringApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProjectSpringApplication.class, args);

        // Displaying the Menu for assignment week 1
//        DataFactory.seed();
//        MovieRepository movieRepository = new MovieRepositoryImpl(DataFactory.moviesList);
//        CustomerRepository customerRepository = new CustomerRepositoryImpl(DataFactory.customersList);
//        MovieService movieService = new MovieServiceImpl(movieRepository);
//        CustomerService customerService = new CustomerServiceImpl(customerRepository);
//        Menu menu = new Menu(movieService, customerService);
//        menu.show();

    }

}
