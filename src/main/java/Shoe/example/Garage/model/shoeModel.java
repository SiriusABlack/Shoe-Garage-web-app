package Shoe.example.Garage.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.util.*;

@Entity
@Table(name = "shoes")
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor

public class shoeModel extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long product_id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id") //creates the foreign key column in shoe table
    private userModel user; // build relation to userModel column "user_id"

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "courriers_id") // creates the forign key colum is shoe table 
    private logistic courier; // build the relation in logistic table on "courriers_id" column
    
    @NotBlank(message = "Enter the brand name")
    private String brand;

    @NotBlank(message = "Enter size of shoe")
    private String size;

    @NotBlank(message = "Enter colour of model")
    private String colour;

    @NotBlank(message = "Enter model name")
    private String model_name;

    @Positive(message = "price must be greater than 0")
    private double price;

    private Integer stock;

    @Lob
    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(length = 255)
    private String category;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "shoe_images", joinColumns = @JoinColumn(name = "shoe_id"))
    @Lob
    @Column(name = "image_url", columnDefinition = "LONGTEXT")
    private List<String> imageUrls = new ArrayList<>();

    @ElementCollection
    @CollectionTable(name = "shoe_inventory", joinColumns = @JoinColumn(name = "shoe_id"))
    @MapKeyColumn(name = "shoe_size")
    @Column(name = "stock_quantity")
    private Map<String, Integer> inventory = new HashMap<>();

    //lombok automates getters and setters for the shoe entities

   
    
}
