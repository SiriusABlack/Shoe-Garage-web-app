package Shoe.example.Garage.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;


@Entity
@Data
public class transactionModel {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long transactionId;

    private LocalDateTime transactionTime;

    private String paymentStatus;
    private String paymentMethod;
    private String gatewayResponseId;

}
