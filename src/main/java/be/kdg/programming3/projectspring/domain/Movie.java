package be.kdg.programming3.projectspring.domain;


import be.kdg.programming3.projectspring.presentation.converter.GenreAttributeConverter;
import be.kdg.programming3.projectspring.presentation.validator.ValidGenre;
import com.google.gson.annotations.Expose;
import jakarta.persistence.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.SessionScope;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Movie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "movie_id")
    @Expose
    private int movieId;

    @NotBlank(message = "Title is required")
    @Size(min = 1, max = 100,message = "The title of the movie should have a name with length between 1 and 100 characters.")
    @Expose
    private String title;


    @ValidGenre
    @Convert(converter = GenreAttributeConverter.class) // adding the converter to the class
    @Expose
    private Genre genre;

    @Column(name = "release_date")
    @NotNull(message = "All the movies have release data.")
    @Past(message="The release date of the movie should be in the past.")
    @Expose
    private LocalDate releaseDate;

    @NotBlank(message = "All the movies have a language.")
    @Expose
    private String language;

    @Positive(message = "We do not have less than zero movies.")
    @Expose
    private double price;

    @ManyToMany(cascade = {CascadeType.DETACH, CascadeType.REFRESH})
    @JoinTable(name = "rented_movies",joinColumns = @JoinColumn(name = "movie_id"), inverseJoinColumns = @JoinColumn(name = "customer_id"))
    @Expose
    private List<Customer> rentedBy = new ArrayList<Customer>(); // many to many

    public Movie() {
    }

    public Movie(int movieId, String title, Genre genre, LocalDate releaseDate, String language, double price) {
        this.movieId = movieId;
        this.title = title;
        this.genre = genre;
        this.releaseDate = releaseDate;
        this.language = language;
        this.price = price;
        this.rentedBy = new ArrayList<>();

    }

    public Movie(String title, Genre genre, LocalDate releaseDate, String language, double price) {
        this.title = title;
        this.genre = genre;
        this.releaseDate = releaseDate;
        this.language = language;
        this.price = price;
        this.rentedBy = new ArrayList<>();
    }


    public int getMovieId() {
        return movieId;
    }

    public String getTitle() {
        return title;
    }

    public Genre getGenre() {
        return genre;
    }

    public LocalDate getReleaseDate() {
        return releaseDate;
    }

    public String getLanguage() {
        return language;
    }
    public double getPrice() {
        return price;
    }


    public void setMovieId(int movieId) {
        this.movieId = movieId;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setReleaseDate(LocalDate releaseDate) {
        this.releaseDate = releaseDate;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    public List<Customer> getRentedBy() {
        return rentedBy;
    }

    public void setRentedBy(List<Customer> rentedBy) {
        this.rentedBy = rentedBy;
    }

    public void addCustomer(Customer customer) {
        if (!rentedBy.contains(customer)) {
            this.rentedBy.add(customer);
        }
    }

    @Override
    public String toString() {
        String rentedByInfo = rentedBy != null  ? rentedBy.getFirst().getFirstName() + " " + rentedBy.getFirst().getLastName() : "Not rented";
        return "\nThe movie with name " + title +" and ID{" + movieId+"} is rented by {" + rentedByInfo +"}, released on \"" + releaseDate +"\", the genre is \"" + genre + "\" the language is \"" + language +"\" and the renting price is - "+ price;
    }

}
