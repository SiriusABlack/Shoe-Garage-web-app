package Shoe.example.Garage.DTO;

import lombok.*;
import java.util.*;

@Setter @Getter
@Data
public class ShoeDTO {
    private Long id;
    private String brand;
    private String size;
    private String colour;
    private String modelName;
    private double price;
    private String description;
    private String category;
    private Integer stock;
    private List<String> imageUrls;
    private Map<String, Integer> inventory = new HashMap<>();

    private Long userId;
    private Long courierId;
}
