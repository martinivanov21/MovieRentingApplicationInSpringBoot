package be.kdg.programming3.projectspring.presentation.viewmodels;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jdk.jfr.Name;

import java.time.LocalDate;

public class CustomerViewModel {

    @NotBlank(message = "Everyone has a name.")
    private String firstName;
    @NotBlank(message = "Everyone has a second name.")
    private String lastName;

    @NotNull(message = "There should be a value.")
    @Past(message = "You are born in the past." )
    private LocalDate dateOfBirth;

    @NotBlank(message = "We use email to contact our customers")
    @Email
    private String email;

    private int storeId;

    public CustomerViewModel() {
    }

    public CustomerViewModel(String firstName, String lastName, LocalDate dateOfBirth, String email) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.dateOfBirth = dateOfBirth;
        this.email = email;
    }

    public CustomerViewModel(String firstName, String lastName, LocalDate dateOfBirth, String email, int storeId) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.dateOfBirth = dateOfBirth;
        this.email = email;
        this.storeId = storeId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getStoreId() {
        return storeId;
    }

    public void setStoreId(int storeId) {
        this.storeId = storeId;
    }
}
