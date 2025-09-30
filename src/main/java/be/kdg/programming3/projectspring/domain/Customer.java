package be.kdg.programming3.projectspring.domain;

import com.google.gson.annotations.Expose;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.SessionScope;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
@Entity
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "customer_id")
    @Expose
    private int customerId;

    @Expose
    @NotBlank(message = "There should be a value.")
    @Column(name = "first_name")
    private String firstName;

    @Expose
    @NotBlank(message = "There should be a value.")
    @Column(name = "last_name")
    private String lastName;

    @Expose
    @NotNull(message = "There should be a value.")
    @Column(name = "date_of_birth")
    private LocalDate dateOfBirth;

    @Expose
    @NotBlank(message = "We use email to contact our customers")
    @Email
    private String email;

    @Expose
    @ManyToOne
    @JoinColumn(name = "customer_of_store")
    private RentalStore customerOfStore; // many to one: many customers to one store

    @ManyToMany(mappedBy = "rentedBy", cascade = {CascadeType.DETACH, CascadeType.REFRESH})
    private List<Movie> rentedMovies = new ArrayList<Movie>(); // many to many; each customer can rent many movies



    public Customer(int customerId, String firstName, String lastName
            , LocalDate dateOfBirth, String email) {
        this.customerId = customerId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.dateOfBirth = dateOfBirth;
        this.email = email;
        this.rentedMovies = new ArrayList<Movie>();
    }


    public Customer(String firstName, String lastName, LocalDate dateOfBirth, String email) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.dateOfBirth = dateOfBirth;
        this.email = email;
        this.rentedMovies = new ArrayList<Movie>();
    }

    public Customer() {
    }


    public int getCustomerId() {
        return customerId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public String getEmail() {
        return email;
    }

    public RentalStore getCustomerOfStore() {
        return customerOfStore;
    }

    public void setRentedMovies(List<Movie> rentedMovies) {
        this.rentedMovies = rentedMovies;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setCustomerOfStore(RentalStore customerOfStore) {
        this.customerOfStore = customerOfStore;
    }

    public List<Movie> getRentedMovies() {
        return rentedMovies;
    }

    public void rentMovie(Movie movie) {
        if (!rentedMovies.contains(movie)) {
            this.rentedMovies.add(movie);
            movie.addCustomer(this);
        }
    }


    @Override
    public String toString() {

        return "\nCustomer with ID{"+customerId+"} and name - "+firstName + lastName+" is a customer of -"+ customerOfStore+", date of birth - "+dateOfBirth+", with email - "+email+", the movies he rented are: "+rentedMovies;
    }


}
