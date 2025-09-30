package be.kdg.programming3.projectspring.service.SpringData;

import be.kdg.programming3.projectspring.domain.Customer;
import be.kdg.programming3.projectspring.domain.Movie;
import be.kdg.programming3.projectspring.repository.SpringData.CustomerJPADATARepository;
import be.kdg.programming3.projectspring.service.CustomerService;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@Profile("Week10JPARep")
@Transactional
public class CustomerServiceJPAImp implements CustomerService {

    private CustomerJPADATARepository customerRepository;
    private Logger logger = LoggerFactory.getLogger(CustomerServiceJPAImp.class);

    @Autowired
    public CustomerServiceJPAImp(CustomerJPADATARepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    @Override
    public Customer getCustomer(int customerId) {
        return customerRepository.findById(customerId).get();
    }

    @Override
    public List<Customer> getCustomerByRentedMovie(int movieId) {
        return customerRepository.findCustomersByRentedMovie(movieId);
    }

    @Override
    public Customer createCustomer(Customer customer) {
        return customerRepository.save(customer);
    }

    @Override
    public void updateCustomer(Customer customer) {
        customerRepository.save(customer);
    }

    @Override
    public void deleteCustomer(int customerId) {
        customerRepository.deleteById(customerId);
    }

    public List<Customer> getCustomersBornAfter(){
        LocalDate year2000 = LocalDate.of(1999, 12, 31);
        return customerRepository.findCustomersByBornAfterAndRentingMovies(year2000, 2);
    }

    @Override
    public List<Customer> getCustomersFromSameStore(int storeId) {
        return customerRepository.findCustomersByStoreId(storeId);
    }

}
