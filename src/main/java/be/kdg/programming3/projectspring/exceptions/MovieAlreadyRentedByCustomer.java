package be.kdg.programming3.projectspring.exceptions;

public class MovieAlreadyRentedByCustomer extends RuntimeException {
    public MovieAlreadyRentedByCustomer(String message) {
        super(message);
    }
}
