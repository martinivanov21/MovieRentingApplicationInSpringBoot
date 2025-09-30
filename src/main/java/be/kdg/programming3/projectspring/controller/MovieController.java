package be.kdg.programming3.projectspring.controller;

import be.kdg.programming3.projectspring.domain.Customer;
import be.kdg.programming3.projectspring.domain.Genre;
import be.kdg.programming3.projectspring.domain.Movie;
import be.kdg.programming3.projectspring.presentation.adapter.LocalDateAdapter;
import be.kdg.programming3.projectspring.presentation.tracker.PageTrackerVisit;
import be.kdg.programming3.projectspring.presentation.viewmodels.MovieViewModel;

import be.kdg.programming3.projectspring.service.CustomerService;
import be.kdg.programming3.projectspring.service.MovieService;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.List;


@Controller
public class MovieController {


    private static final Logger logger = LoggerFactory.getLogger(MovieController.class);
    private final MovieService movieService;
    private final CustomerService customerService;
    private  PageTrackerVisit pageTrackerVisit;


    @Autowired
    public MovieController(MovieService movieService, CustomerService customerService, PageTrackerVisit pageTrackerVisit) {
        this.movieService = movieService;
        this.customerService = customerService;
        this.pageTrackerVisit = pageTrackerVisit;
    }



    //showing the page of the movies in the DB
    @RequestMapping("/information/movies")
    public String openMoviePage(Model model) {
        pageTrackerVisit.addPageVisit("Movie_Page");
        List<Movie> movieList = movieService.getAllMovies();
        logger.info("The page where all movies are displayed in a table is shown.");
        model.addAttribute("movieList", movieList);
        return "/information/movies";
    }

    @GetMapping("/information/thrillerMovies")
    public String searchMoviesByGenre_FantasyOrderByReleaseDateAsc(Model model) {
        List<Movie> fantasyMovies = movieService.searchMoviesByGenreOrderByReleaseDateAsc(Genre.THRILLER);
        logger.info("Searching movies by genre [{}]", Genre.THRILLER);
        model.addAttribute("fantasyMovies", fantasyMovies);
        return "/information/thrillerMovies";
    }


    //the page where the user can add movies into the form to the DB
    @GetMapping("/addnew/addmovie")
    public String openAddMoviePage(Model model) {
        logger.info("Opening the page where new movies can be added.");
        pageTrackerVisit.addPageVisit("Add_Movie_Page");

        model.addAttribute("movie", new MovieViewModel());
        model.addAttribute("genre",Genre.values());
        return "addnew/addmovie";
    }



//    // saving the movie to the DB
    @PostMapping("/addmovie")
    public String addMovie(@ModelAttribute @Valid MovieViewModel movieViewModel, Model model, BindingResult errors) {

            Movie addMovie= new Movie(movieViewModel.getTitle(),movieViewModel.getGenre(),movieViewModel.getReleaseDate(),movieViewModel.getLanguage(),movieViewModel.getPrice());
            movieService.createMovie(addMovie);
            logger.info("Adding the movie with title " + movieViewModel.getTitle() + " to the DB");

            return "redirect:/information/movies";

    }

    //opening the page to see by who the movie is rented
    @GetMapping("/rentedBy/{movieId}")
    public String rentedByMovie(@PathVariable int movieId, Model model) {
        pageTrackerVisit.addPageVisit("Rented_by_Movie_Page");
        logger.info("Opening the page to see by who the movie is rented: [{}]", movieId);

        Movie movie = movieService.getMovie(movieId);
        if (movie == null) {
            model.addAttribute("error", "Movie not found");
            return "error/error";
        }
        List<Customer> customer = customerService.getCustomerByRentedMovie(movieId);
        List<Customer> allCustomers = customerService.getAllCustomers();
        model.addAttribute("movie", movie);
        model.addAttribute("customer", customer);
        model.addAttribute("allCustomers", allCustomers);
        return "rentedBy";
    }

    @PostMapping("/rentedBy/addRenter")
    public String addRenterToAMovie(@RequestParam int movieId, @RequestParam int customerId, Model model) {
        logger.info("Adding customer [{}] to movie [{}]", customerId, movieId);

        Movie movie = movieService.getMovie(movieId);
        Customer customer = customerService.getCustomer(customerId);

        if (movie == null || customer == null) {
            model.addAttribute("error", "Movie not found");
            return "error/error";
        }
        // checks if the person already rents it and them gives the error
        if (movie.getRentedBy().contains(customer)) {
            model.addAttribute("error", "Customer already rents this movie");
            model.addAttribute("movie", movie);
            model.addAttribute("customer", customer);
            return "error/errorRents";
        }
        movieService.addRenter(movieId, customerId);

        return "redirect:/rentedBy/" + movieId;
    }

    //opening the page for extra information for the specific movie
    @GetMapping("/extraInformation/{movieId}")
    public String extraInformation(@PathVariable int movieId, Model model) {
        pageTrackerVisit.addPageVisit("Extra_Information_Movie_Page");

        Movie movie = movieService.getMovie(movieId);
        logger.info("Opening the page that for movie with Id: [{}]", movieId);
        if (movie == null) {
            model.addAttribute("error", "Movie not found");
            return "error/error";
        }
        List<Customer> customers = movie.getRentedBy();

        model.addAttribute("movie", movie);
        model.addAttribute("customers", customers);
        return "/information/extraInf";
    }

    @PostMapping("/removeCustomerFromMovie/{movieId}/{customerId}")
    public String removeCustomer(@PathVariable int movieId, @PathVariable int customerId) {
        logger.info("Removing customer [{}] from movie [{}]", customerId, movieId);
        movieService.removeRenter(movieId, customerId);
        return "redirect:/rentedBy/" + movieId;
    }

    // post mapping for deleting the movie
    @PostMapping("/information/deleteMovie/{movieId}")
    public String deleteMovie(@PathVariable int movieId, Model model) {
        try{
            logger.info("Deleting movie with id [{}]", movieId);
            movieService.deleteMovie(movieId);
            model.addAttribute("success", "Movie deleted successfully");
        }catch (Exception e) {
            logger.error("There was an error! [{}]",e.getMessage());
            model.addAttribute("error", e.getMessage());
            return "error/errorDelete";
        }
        return "redirect:/information/movies";
    }

    // converting the data from Java to JSON; exporting with GSON and relationships
    @GetMapping("/export/movies")
    public ResponseEntity<byte[]> exportMoviesToJson(){
        try {
            logger.info("Opening the page to see all movies");
            List<Movie> movies = movieService.getAllMovies();
            GsonBuilder gsonBuilder = new GsonBuilder();
            Gson gson = gsonBuilder.setPrettyPrinting().excludeFieldsWithoutExposeAnnotation().registerTypeAdapter(LocalDate.class,new LocalDateAdapter()).create();
            String jsonString = gson.toJson(movies);

            return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=movies.json").contentType(MediaType.APPLICATION_JSON).body(jsonString.getBytes(StandardCharsets.UTF_8));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(("There was an error! - " +e.getMessage()).getBytes());
        }
    }


}
