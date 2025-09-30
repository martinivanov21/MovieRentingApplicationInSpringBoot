package be.kdg.programming3.projectspring.presentation.viewmodels;

import be.kdg.programming3.projectspring.domain.Genre;
import be.kdg.programming3.projectspring.presentation.converter.GenreAttributeConverter;
import be.kdg.programming3.projectspring.presentation.validator.ValidGenre;
import jakarta.persistence.Convert;
import jakarta.validation.constraints.*;
import org.thymeleaf.messageresolver.IMessageResolver;

import java.time.LocalDate;

public class MovieViewModel {

    @NotBlank
    @Size(min = 1, max = 100,message = "The title of the movie should have a name with length between 1 and 100 characters.")
    private String title;

    @ValidGenre
    @Convert(converter = GenreAttributeConverter.class)
    private Genre genre;

    @NotNull(message = "All the movies must have release data.")
    @Past(message="The release date of the movie should be in the past.")
    private LocalDate releaseDate;

    @NotBlank(message = "All the movies must have a language.")
    private String language;


    @Positive(message = "We do not have less than zero movies.")
    private double price;

    public MovieViewModel() {
    }

    public MovieViewModel(String title, Genre genre, LocalDate releaseDate, String language, double price) {
        this.title = title;
        this.genre = genre;
        this.releaseDate = releaseDate;
        this.language = language;
        this.price = price;
    }


    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Genre getGenre() {
        return genre;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    public LocalDate getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(LocalDate releaseDate) {
        this.releaseDate = releaseDate;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

}
