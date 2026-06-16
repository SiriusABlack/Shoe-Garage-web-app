package Shoe.example.Garage.Repository;

import Shoe.example.Garage.model.shoeModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface shoeRepo extends JpaRepository<shoeModel, Long> {
    @Query("SELECT s FROM shoeModel s WHERE LOWER(s.brand) LIKE LOWER(CONCAT('%', :query, '%')) OR LOWER(s.model_name) LIKE LOWER(CONCAT('%', :query, '%'))")
    List<shoeModel> findByBrandContainingIgnoreCaseOrModelNameContainingIgnoreCase(@Param("query") String query);
    

    @Query(value = "SELECT GROUP_CONCAT(shoe_size) FROM shoe_inventory WHERE shoe_id = :shoeId",nativeQuery = true)
    String findAvailableSizeByShoeId(@Param("shoeId") Long shoeId);
}
