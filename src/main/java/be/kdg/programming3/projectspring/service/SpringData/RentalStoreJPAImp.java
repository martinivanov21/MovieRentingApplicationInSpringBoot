package be.kdg.programming3.projectspring.service.SpringData;

import be.kdg.programming3.projectspring.domain.RentalStore;
import be.kdg.programming3.projectspring.repository.SpringData.RentalStoreJPADATARepository;
import be.kdg.programming3.projectspring.service.RentalStoreService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Profile("Week10JPARep")
@Transactional
public class RentalStoreJPAImp implements RentalStoreService {

    private RentalStoreJPADATARepository rentalStoreRepository;

    @Autowired
    public RentalStoreJPAImp(RentalStoreJPADATARepository rentalStoreRepository) {
        this.rentalStoreRepository = rentalStoreRepository;
    }

    @Override
    public List<RentalStore> getAllRentalStores() {
        return rentalStoreRepository.findAll();
    }

    @Override
    public RentalStore getRentalStore(int rentalStoreId) {
        return rentalStoreRepository.findById(rentalStoreId).get();
    }

    @Override
    public RentalStore createRentalStore(RentalStore rentalStore) {
        return rentalStoreRepository.save(rentalStore);
    }

    @Override
    public void deleteRentalStore(int rentalStoreId) {
        rentalStoreRepository.deleteById(rentalStoreId);
    }

    @Override
    public void updateRentalStore(RentalStore rentalStore) {
        rentalStoreRepository.save(rentalStore);
    }
}
