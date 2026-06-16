package Shoe.example.Garage.model;



import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.*;


@Entity
@Data
public class orderModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long orderId;

    private double totalAmount;
    private LocalDateTime orderDate;
    private String OrderPlacedOn;

    //link to user table
    @ManyToOne
    @JoinColumn(name = "user_id")
    private userModel user;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<orderItem> items;

    //link to logistic entity
    @OneToOne
    @JoinColumn(name = "courriers_id")
    private logistic logistic;

    //link to transaction entity
    @OneToOne
    @JoinColumn(name = "transactionId")
    private transactionModel transaction;

    

    
}


