package Shoe.example.Garage.Repository;

import Shoe.example.Garage.model.orderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface orderItemRepo extends JpaRepository<orderItem, Long> {
    // use the inherited findById from JpaRepository
}


