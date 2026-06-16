package Shoe.example.Garage.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.*;

@Entity
@Table(name = "logistic")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class logistic {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long courriersId;

    @OneToMany(mappedBy = "courier", cascade = CascadeType.ALL)
    private List<shoeModel> shoes;

    @Column(name = "availability")
    private String availability;

    @Column(name = "transport_model")
    private String transportModel;

    @Column(name = "from_address")
    private String fromAddress;

    @Column(name = "to_address")
    private String toAddress;

    @Column(name = "status")
    private String status;

    @Column(name = "delivery_date")
    private LocalDate deliveryDate;

    @Column(name = "product_id")
    private Long productId;
}
