package Shoe.example.Garage.DTO;

import lombok.*;
//import java.util.*;

@Setter @Getter
@Data

public class orderItemDTO {

    private Long id;
    private Long orderId;
    private Long productId;
    private Integer quantity;
    private double priceAtPurchase;

    
}
