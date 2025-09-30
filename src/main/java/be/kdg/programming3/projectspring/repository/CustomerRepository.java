package be.kdg.programming3.projectspring.repository;

import be.kdg.programming3.projectspring.domain.Customer;

import java.time.LocalDate;
import java.util.List;


public interface CustomerRepository {
    Customer createCustomer(Customer customer);
    Customer getCustomer(int customerId);
    List<Customer> getAllCustomers();
    List<Customer> getAllCustomersByRentedMovie(int movieId);
    void updateCustomer(Customer customer);
    void deleteCustomer(Customer customer);
    List<Customer> findCustomersByBornAfterAndRentingMovies(LocalDate date, int minMovies);
    List<Customer> findCustomersByStoreId(int storeId);
}
