package be.kdg.programming3.projectspring.service;

import be.kdg.programming3.projectspring.domain.RentalStore;

import java.util.List;

public interface RentalStoreService {

    List<RentalStore> getAllRentalStores();
    RentalStore getRentalStore(int rentalStoreId);
    RentalStore createRentalStore(RentalStore rentalStore);
    void deleteRentalStore(int rentalStoreId);
    void updateRentalStore(RentalStore rentalStore);
}
