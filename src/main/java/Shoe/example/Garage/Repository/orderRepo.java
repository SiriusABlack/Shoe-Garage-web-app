package Shoe.example.Garage.Repository;

import Shoe.example.Garage.model.orderModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface orderRepo extends JpaRepository<orderModel, Long> {
    orderModel findByOrderId(Long orderId);

    @Query("SELECT o FROM orderModel o WHERE o.user.user_id = :uid ORDER BY o.orderDate DESC")
    List<orderModel> findOrdersForUser(@Param("uid") Long uid);
}

    

