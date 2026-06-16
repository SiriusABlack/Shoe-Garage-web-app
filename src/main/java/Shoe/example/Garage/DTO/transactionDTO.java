package Shoe.example.Garage.DTO;

import lombok.*;
//import java.util.*;
import java.time.LocalDate;

@Setter @Getter
@Data

public class transactionDTO {

    private Long transactionId;
    private LocalDate transactionTime;
    private String paymentStatus;
    private String paymentMethod;
    private String gatewayResponseId;
    

    
}
