package be.kdg.programming3.projectspring.repository.List;

import be.kdg.programming3.projectspring.domain.Customer;
import be.kdg.programming3.projectspring.repository.CustomerRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Repository
@Profile("javaCollection")
public class CustomerRepositoryImpl implements CustomerRepository {

    private static List<Customer> customerList = new ArrayList<Customer>();
    private final Logger logger = LoggerFactory.getLogger(CustomerRepositoryImpl.class);

    @Autowired
    public CustomerRepositoryImpl(List<Customer> customersListComponent) {
        customerList.addAll(customersListComponent);
    }

    // creating a customer
    @Override
    public Customer createCustomer(Customer customer) {
        customer.setCustomerId(customerList.size()+1);
        customerList.add(customer);
        logger.info("Customer created "+customer.getCustomerId() + " the name: "+customer.getFirstName()+" "+customer.getLastName());
        return customer;
    }

    //retrieving a customer with specific ID
    @Override
    public Customer getCustomer(int customerId) {
        logger.info("Customer with ID "+customerId + " found.");
        return customerList.stream().filter(customer -> customer.getCustomerId() == customerId).findFirst().orElse(null);
    }

    // getting all the customers
    @Override
    public List<Customer> getAllCustomers() {
        logger.info("All customers found.");
        return customerList;
    }

    @Override
    public List<Customer> getAllCustomersByRentedMovie(int movieId) {
        return customerList.stream().filter(customer -> customer.getRentedMovies().stream().anyMatch(movie -> movie.getMovieId() == movieId)).collect(Collectors.toList()) ;
    }

    //updating the customer
    @Override
    public void updateCustomer(Customer customer) {
        for (int i = 0; i < customerList.size(); i++) {
            if (customerList.get(i).getCustomerId() == customer.getCustomerId()) {
                customerList.set(i, customer);
                logger.info("Customer updated.");
                return;
            }
        }
        throw new IllegalArgumentException("Customer with ID " +customer.getCustomerId() + " not found.");
    }

    //deleting the customer
    @Override
    public void deleteCustomer(Customer customer) {
        logger.info("Deleting customer with ID: {}", customer.getCustomerId());
        if (!customerList.removeIf(existingCustomer -> existingCustomer.getCustomerId() == customer.getCustomerId())){
            throw new IllegalArgumentException("Customer with ID " +customer.getCustomerId() + " not found.");
        }
    }

    @Override
    public List<Customer> findCustomersByBornAfterAndRentingMovies(LocalDate date, int minMovies) {
        return customerList.stream().filter(customer -> customer.getDateOfBirth().isAfter(date)).filter(customer -> customer.getRentedMovies().size() >= minMovies).collect(Collectors.toList());
    }

    @Override
    public List<Customer> findCustomersByStoreId(int storeId) {
        return customerList.stream().filter(customer -> customer.getCustomerOfStore() != null).filter(customer -> customer.getCustomerOfStore().getStoreId() == storeId).collect(Collectors.toList());
    }

}
