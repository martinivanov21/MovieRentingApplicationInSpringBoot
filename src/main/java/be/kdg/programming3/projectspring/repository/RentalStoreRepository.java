package be.kdg.programming3.projectspring.repository;

import be.kdg.programming3.projectspring.domain.RentalStore;
import org.springframework.stereotype.Repository;

import java.util.List;


public interface RentalStoreRepository {
    RentalStore createStore(RentalStore rentalStore);
    RentalStore getRentalStore(int storeId);
    List<RentalStore> getAllRentalStores();
    void updateRentalStore(RentalStore store);
    void deleteRentalStore(RentalStore store);
}
