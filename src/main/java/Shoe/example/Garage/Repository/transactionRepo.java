package Shoe.example.Garage.Repository;

import Shoe.example.Garage.model.transactionModel;
import org.springframework.data.jpa.repository.JpaRepository;


public interface transactionRepo extends JpaRepository<transactionModel,Long> {
    transactionModel findByTransactionId(Long transactionId);
    
}
