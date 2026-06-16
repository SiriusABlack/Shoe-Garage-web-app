
package Shoe.example.Garage.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.*;

@Entity 
@Table(name = "user_model")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class userModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long user_id;

    //user can have many shoes
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<shoeModel> shoes;

    private String name;
    private String email;
    private String password;
    private String address;
    
}