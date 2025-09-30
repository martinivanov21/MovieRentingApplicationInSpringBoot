package be.kdg.programming3.projectspring.service;

import be.kdg.programming3.projectspring.domain.Customer;
import be.kdg.programming3.projectspring.domain.Movie;
import be.kdg.programming3.projectspring.repository.CustomerRepository;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@Profile({"JDBCTemplate","JPATemplate","javaCollection"})
public class CustomerServiceImpl implements CustomerService {

    private static final Logger logger = LoggerFactory.getLogger(CustomerServiceImpl.class);
    private final CustomerRepository customerRepository;

    @Autowired
    public CustomerServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public List<Customer> getAllCustomers() {
         return customerRepository.getAllCustomers();
    }

    @Override
    public Customer getCustomer(int customerId) {
        Customer customer = customerRepository.getCustomer(customerId);
        if (customer == null) {
            logger.info("Customer with this id does not exist: " + customerId);
        }
        return customer;
    }

    @Override
    public List<Customer> getCustomerByRentedMovie(int movieId) {
        return customerRepository.getAllCustomersByRentedMovie(movieId);
    }

    @Transactional
    @Override
    public Customer createCustomer(Customer customer) {
        return customerRepository.createCustomer(customer);
    }

    @Transactional
    @Override
    public void updateCustomer(Customer customer) {
        customerRepository.updateCustomer(customer);
    }

    @Transactional
    @Override
    public void deleteCustomer(int customerId) {
        Customer customer = customerRepository.getCustomer(customerId);
        customerRepository.deleteCustomer(customer);
    }

    @Override
    public List<Customer> getCustomersBornAfter() {
        LocalDate year2000 = LocalDate.of(1999, 12, 31);
        return customerRepository.findCustomersByBornAfterAndRentingMovies(year2000,2);
    }

    @Override
    public List<Customer> getCustomersFromSameStore(int storeId) {
        return customerRepository.findCustomersByStoreId(storeId);
    }
}
