package be.kdg.programming3.projectspring.repository.SpringData;

import be.kdg.programming3.projectspring.domain.RentalStore;
import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;

@Repository
@Profile("Week10JPARep")
public interface RentalStoreJPADATARepository extends JpaRepository<RentalStore, Integer> {

}
