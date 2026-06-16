package Shoe.example.Garage.DTO;

import java.time.LocalDate;

import lombok.*;
import java.util.*;

@Getter @Setter
@Data
public class logisticDTO {
    
    private Long id;
    private String availability;
     private String transport_model;
     private String from_address;
     private String to_address;
     private String status;
     private LocalDate delivery_date;
     private Long product_id;

     private List<Long> shoeID;
}
