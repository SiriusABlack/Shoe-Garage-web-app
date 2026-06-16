package Shoe.example.Garage.DTO;

import lombok.*;
import java.util.*;

@Getter @Setter
@Data
public class userDTO {
    
    private Long id;
    private String name;
    private String email;
    private String password;
    private String address;
    private List<Long> shoeID;


}
