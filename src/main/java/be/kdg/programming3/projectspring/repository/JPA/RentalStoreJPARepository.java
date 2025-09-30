package be.kdg.programming3.projectspring.repository.JPA;

import be.kdg.programming3.projectspring.domain.Movie;
import be.kdg.programming3.projectspring.domain.RentalStore;
import be.kdg.programming3.projectspring.repository.RentalStoreRepository;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;
import jakarta.persistence.EntityManager;

import java.util.List;

@Repository
@Profile("JPATemplate")
public class RentalStoreJPARepository implements RentalStoreRepository {

    @PersistenceContext
    private EntityManager em;

    @Transactional
    @Override
    public RentalStore createStore(RentalStore rentalStore) {
        em.persist(rentalStore);
        return rentalStore;
    }

    @Override
    public RentalStore getRentalStore(int storeId) {
        return em.find(RentalStore.class, storeId);
    }

    @Override
    public List<RentalStore> getAllRentalStores() {
        return em.createQuery("select r from RentalStore r", RentalStore.class).getResultList();
    }

    @Override
    public void updateRentalStore(RentalStore store) {
        em.merge(store);
    }

    @Override
    public void deleteRentalStore(RentalStore store) {
        store = em.find(RentalStore.class, store.getStoreId());
        if (store != null) {
            em.remove(store);
        }
    }
}
