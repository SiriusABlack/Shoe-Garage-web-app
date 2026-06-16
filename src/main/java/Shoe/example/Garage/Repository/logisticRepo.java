package Shoe.example.Garage.Repository;

import Shoe.example.Garage.model.logistic;
import org.springframework.data.jpa.repository.JpaRepository;

public interface logisticRepo extends JpaRepository<logistic, Long> {
    logistic findByCourriersId(Long courriersId);
    
}
