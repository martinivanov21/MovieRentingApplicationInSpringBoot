package be.kdg.programming3.projectspring.domain;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "rental_store")
public class RentalStore {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "store_id")
    private int storeId;

    @Column(name = "name_of_store")
    private String storeName;

    private String location;

    private String email;

    @OneToMany(mappedBy = "customerOfStore", cascade = CascadeType.ALL)
    private List<Customer> customers = new ArrayList<Customer>();




    public RentalStore(int storeId, String storeName, String location, String email) {
        this.storeId = storeId;
        this.storeName = storeName;
        this.location = location;
        this.email = email;
        this.customers = new ArrayList<Customer>();
    }

    public RentalStore(String storeName, String location, String email, List<Customer> customers) {
        this.storeName = storeName;
        this.location = location;
        this.email = email;
        this.customers = customers;
    }

    public RentalStore(int storeId) {
        this.storeId = storeId;
    }

    public RentalStore() {
    }


    public int getStoreId() {
        return storeId;
    }

    public String getStoreName() {
        return storeName;
    }

    public String getLocation() {
        return location;
    }

    public String getEmail() {
        return email;
    }

    public void setStoreId(int storeId) {
        this.storeId = storeId;
    }
    public void setStoreName(String storeName) {
        this.storeName = storeName;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<Customer> getCustomers() {
        return customers;
    }

    public void setCustomers(List<Customer> customers) {
        this.customers = customers;
    }

    public void addCustomer(Customer customer) {
        this.customers.add(customer);
        customer.setCustomerOfStore(this);
    }


    @Override
    public String toString() {
        return "The store of the name \""+ storeName+"\" and with ID of {"+storeId+"} is located in "+location+" and their email is - "+email;
    }
}
