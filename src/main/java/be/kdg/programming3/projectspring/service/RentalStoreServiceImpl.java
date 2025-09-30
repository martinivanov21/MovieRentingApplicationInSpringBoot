package be.kdg.programming3.projectspring.service;

import be.kdg.programming3.projectspring.domain.RentalStore;
import be.kdg.programming3.projectspring.repository.RentalStoreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Profile({"JDBCTemplate","JPATemplate","javaCollection"})
public class RentalStoreServiceImpl implements RentalStoreService {

    RentalStoreRepository rentalStoreRepository;

    @Autowired
    public RentalStoreServiceImpl(RentalStoreRepository rentalStoreRepository) {
        this.rentalStoreRepository = rentalStoreRepository;
    }

    @Override
    public List<RentalStore> getAllRentalStores() {
        return rentalStoreRepository.getAllRentalStores();
    }

    @Override
    public RentalStore getRentalStore(int rentalStoreId) {
        return rentalStoreRepository.getRentalStore(rentalStoreId);
    }

    @Override
    public RentalStore createRentalStore(RentalStore rentalStore) {
        return rentalStoreRepository.createStore(rentalStore);
    }

    @Override
    public void deleteRentalStore(int rentalStoreId) {
        RentalStore rentalStore = getRentalStore(rentalStoreId);
        rentalStoreRepository.deleteRentalStore(rentalStore);
    }

    @Override
    public void updateRentalStore(RentalStore rentalStore) {
        rentalStoreRepository.deleteRentalStore(rentalStore);

    }
}
