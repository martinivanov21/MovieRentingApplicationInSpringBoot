package be.kdg.programming3.projectspring.repository.List;

import be.kdg.programming3.projectspring.domain.RentalStore;
import be.kdg.programming3.projectspring.repository.RentalStoreRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
@Profile("javaCollection")
public class RentalStoreRepositoryImpl implements RentalStoreRepository {

    private static List<RentalStore> rentalStoresList = new ArrayList<RentalStore>();
    private final Logger logger = LoggerFactory.getLogger(RentalStoreRepositoryImpl.class);

    @Autowired
    public RentalStoreRepositoryImpl(List<RentalStore> storesList) {
        rentalStoresList.addAll(storesList);
    }

    //creating a rental store
    @Override
    public RentalStore createStore(RentalStore rentalStore) {
        rentalStore.setStoreId(rentalStoresList.size()+1);
        logger.info("RentalStore created with id " + rentalStore.getStoreId());
        rentalStoresList.add(rentalStore);
        return rentalStore;
    }

    //getting a rental store with specific ID
    @Override
    public RentalStore getRentalStore(int storeId) {
        logger.info("RentalStore with id " + storeId+" found");
        return rentalStoresList.stream().filter(r -> r.getStoreId() == storeId).findFirst().orElse(null);
    }

    // getting all the movies
    @Override
    public List<RentalStore> getAllRentalStores() {
        logger.info("Showing all stores.");
        return rentalStoresList;
    }

    @Override
    public void updateRentalStore(RentalStore store) {
        for (int i = 0; i < rentalStoresList.size(); i++) {
            if (rentalStoresList.get(i).getStoreId() == store.getStoreId()) {
                rentalStoresList.set(i, store);
                logger.info("RentalStore with id " + store.getStoreId() + " updated.");
                return;
            }
        }

    }

    //deleting a specific rental store
    @Override
    public void deleteRentalStore(RentalStore store) {
        logger.info("Deleting rental store with id " + store.getStoreId());
        if (!rentalStoresList.removeIf(r -> r.getStoreId() == store.getStoreId())) {
            throw new IllegalArgumentException("RentalStore with id "+store.getStoreId()+" not found.");
        }
    }
}
