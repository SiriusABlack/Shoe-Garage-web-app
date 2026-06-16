package Shoe.example.Garage.model;

import jakarta.persistence.*;
import lombok.Data;
// import java.time.LocalDate;
// import java.util.*;

@Entity
@Data
public class orderItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "orderId")
    private orderModel order;
    
    @ManyToOne
    @JoinColumn(name = "product_id")
    private shoeModel shoe;

    private int quantity;
    private double priceAtPurchase;
}
