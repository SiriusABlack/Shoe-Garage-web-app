package Shoe.example.Garage.DTO;

import java.time.LocalDate;

import lombok.*;
import java.util.*;

//import Shoe.example.Garage.model.orderItem;


@Data
    @Getter
    @Setter
public class orderDTO {

    
    private Long orderId;
    private double totalAmount;
    private String orderPlaceOn;
    private LocalDate orderDate;
    private List<orderItemDTO> items;
    private Long courriersId;
    private Long transactionId;
    private Long userId;


    
}
