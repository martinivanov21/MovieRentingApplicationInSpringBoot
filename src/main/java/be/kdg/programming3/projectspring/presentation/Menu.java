package be.kdg.programming3.projectspring.presentation;

import be.kdg.programming3.projectspring.domain.Customer;
import be.kdg.programming3.projectspring.domain.Movie;
import be.kdg.programming3.projectspring.service.MovieService;
import be.kdg.programming3.projectspring.service.CustomerService;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Scanner;

@Component
public class Menu {

    Scanner scanner = new Scanner(System.in);
    MovieService movieService;
    CustomerService customerService;

    public Menu(MovieService movieService, CustomerService customerService) {
        this.movieService = movieService;
        this.customerService = customerService;
    }

    public void show(){

        while(true)
        {
            System.out.println("\n\nWhat would you like to do?");
            System.out.println("---------------------------");
            System.out.println("0. Quit.");
            System.out.println("1. Show all movies.");
            System.out.println("2. Show all clients");
            System.out.println("3. Show all movies that are rented by a specific client.");
            System.out.println("4. Show the year that a specific movie was released and/or the genre of it");
            System.out.println();

            System.out.print("Your choice: ");


            if (!scanner.hasNextInt()){
                System.out.println("Please enter a number!");
                scanner.nextLine();
                continue;
            }

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice){
                case 0:
                    System.out.println("Exiting...");
                    System.exit(0);
                    break;

                case 1:
                    listMovies();
                    break;

                case 2:
                    listClients();
                    break;

                case 3:
                    showMoviesRentedBy();
                    break;

                case 4:
                showMovieYearGenre();
                break;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    public void listMovies(){
        System.out.println("Showing all movies...\n");
        List<Movie> movies = movieService.getAllMovies();

        if (movies.isEmpty()){
            System.out.println("There are no movies in the database.");
        }
        else {
            movies.forEach(movie -> System.out.println(movie.getTitle()));
        }
    }

    public void listClients(){
        System.out.println("Showing all clients...\n");
        List<Customer> customers = customerService.getAllCustomers();

        if (customers.isEmpty()){
            System.out.println("There are no customers in the database.");
        }
        else {
            customers.forEach(customer -> System.out.println(customer.getFirstName() + " " + customer.getLastName()));
            }
        }

    public void showMoviesRentedBy(){
        System.out.println("Enter a customer ID: ");
        Scanner scanner = new Scanner(System.in);
        int customerID = scanner.nextInt();
        scanner.nextLine();

        List<Customer> customers = customerService.getAllCustomers();
        //filtering all the customers to match the ID
        Customer selectedCustomer = customers.stream().filter(customer->customer.getCustomerId() == customerID).findFirst().orElse(null);

        if (selectedCustomer == null){
            System.out.println("It is not valid. Write a valid one.");
        }
        else {
            List<Movie> rentedMovies = selectedCustomer.getRentedMovies();
            if (rentedMovies.isEmpty()){
                System.out.println(selectedCustomer.getFirstName() + " " + selectedCustomer.getLastName()+" has not rented movies");
            }
            else {
                System.out.println("Movies rented by "+selectedCustomer.getFirstName()+" "+selectedCustomer.getLastName() +":");
                rentedMovies.forEach(movie -> System.out.println(movie.getTitle()));
            }
        }
    }

    public void showMovieYearGenre(){
    Scanner scanner1 = new Scanner(System.in);

        System.out.println("Enter a movie ID: ");
        int movieID = scanner1.nextInt();
        scanner1.nextLine();

        List<Movie> movies = movieService.getAllMovies();
        //filtering the movies to match the movieID
        Movie selectedMovie = movies.stream().filter(movie->movie.getMovieId() == movieID).findFirst().orElse(null);

        if (selectedMovie == null){
            System.out.println("It is not valid. Write a valid one.");
            return;
        }

        System.out.println("Would you like to see the genre as well? (yes/no): ");
        String userInp = scanner1.nextLine().trim();

        System.out.println("The movie \""+selectedMovie.getTitle()+"\" was released in "+selectedMovie.getReleaseDate().getYear());

        if (userInp.equalsIgnoreCase("yes")){
            System.out.println("The genre of the movie \""+selectedMovie.getTitle()+"\" is "+selectedMovie.getGenre());
        }

    }


}
