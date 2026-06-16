package Shoe.example.Garage.Repository;
//import java.util.*;

import org.springframework.data.jpa.repository.JpaRepository;
import Shoe.example.Garage.model.userModel;

public interface userRepo extends JpaRepository<userModel, Long> {
    userModel findByEmail(String email);
}