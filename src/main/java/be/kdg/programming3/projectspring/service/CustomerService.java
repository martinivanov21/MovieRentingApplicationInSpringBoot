package be.kdg.programming3.projectspring.service;

import be.kdg.programming3.projectspring.domain.Customer;
import be.kdg.programming3.projectspring.domain.Movie;

import java.util.List;


public interface CustomerService {

    List<Customer> getAllCustomers();
    Customer getCustomer(int customerId);
    List<Customer> getCustomerByRentedMovie(int movieId);
    Customer createCustomer(Customer customer);
    void updateCustomer(Customer customer);
    void deleteCustomer(int customerId);
    List<Customer> getCustomersBornAfter();
    List<Customer> getCustomersFromSameStore(int storeId);
}
