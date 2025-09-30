package be.kdg.programming3.projectspring.repository.JPA;

import be.kdg.programming3.projectspring.domain.Customer;
import be.kdg.programming3.projectspring.repository.CustomerRepository;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import jakarta.persistence.EntityManager;

import java.time.LocalDate;
import java.util.List;
@Repository
@Profile("JPATemplate")
public class CustomerJPARepository implements CustomerRepository {

    @PersistenceContext
    private EntityManager em;

    @Transactional
    @Override
    public Customer createCustomer(Customer customer) {
        em.persist(customer);
        return customer;
    }

    @Override
    public Customer getCustomer(int customerId) {
        return em.find(Customer.class, customerId);
    }

    @Override
    public List<Customer> getAllCustomers() {
        return em.createQuery("select c from Customer c", Customer.class).getResultList();
    }

    @Override
    public List<Customer> getAllCustomersByRentedMovie(int movieId) {
        return em.createQuery("select c from Customer c join c.rentedMovies m where m.movieId= :movieId",Customer.class).setParameter("movieId",movieId).getResultList();
    }

    @Transactional
    @Override
    public void updateCustomer(Customer customer) {
        em.merge(customer);
    }

    @Transactional
    @Override
    public void deleteCustomer(Customer customer) {
            customer = em.find(Customer.class, customer.getCustomerId());
            if (customer != null) {
                em.remove(customer);
            }
    }

    @Override
    public List<Customer> findCustomersByBornAfterAndRentingMovies(LocalDate date, int minMovies) {
        return em.createQuery("select c from Customer c where c.dateOfBirth > :date and size(c.rentedMovies) >= :minMovies",Customer.class).setParameter("date", date).setParameter("minMovies",minMovies).getResultList();
    }

    @Override
    public List<Customer> findCustomersByStoreId(int storeId) {
        return em.createQuery("select c from Customer c where c.customerOfStore.storeId = :storeId",Customer.class).setParameter("storeId",storeId).getResultList();
    }


}

