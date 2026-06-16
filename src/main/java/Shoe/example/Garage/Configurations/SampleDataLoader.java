package Shoe.example.Garage.Configurations;

import Shoe.example.Garage.DTO.ShoeDTO;
import Shoe.example.Garage.model.userModel;
import Shoe.example.Garage.Repository.shoeRepo;
import Shoe.example.Garage.Repository.userRepo;
import Shoe.example.Garage.service.shoeService;
import Shoe.example.Garage.service.userService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Seeds a demo user and catalogue when using the in-memory H2 profile.
 */
@Component
@Profile("h2")
@Order(100)
public class SampleDataLoader implements CommandLineRunner {

    @Autowired
    private userRepo userRepo;

    @Autowired
    private shoeRepo shoeRepo;

    @Autowired
    private userService userService;

    @Autowired
    private shoeService shoeService;

    @Override
    public void run(String... args) {
        if (userRepo.count() == 0) {
            userModel u = new userModel();
            u.setName("Demo Shopper");
            u.setEmail("demo@garage.local");
            u.setPassword("demo123");
            u.setAddress("1 Demo Lane");
            userService.register(u);
        }

        if (shoeRepo.count() == 0) {
            shoeService.addShoes(sampleShoe(
                "Nova",
                "Air Stride",
                "Black / Cyan",
                "Running",
                7999,
                Map.of("8", 5, "9", 12, "10", 4),
                "https://pngimg.com/d/running_shoes_PNG5816.png"));

            shoeService.addShoes(sampleShoe(
                "Pulse",
                "Street Motion",
                "White / Violet",
                "Sneakers",
                6499,
                Map.of("7", 3, "8", 8, "9", 6),
                "https://pngimg.com/d/running_shoes_PNG5822.png"));

            shoeService.addShoes(sampleShoe(
                "Urban",
                "Court Lite",
                "Grey / Mint",
                "Lifestyle",
                5499,
                Map.of("8", 6, "9", 9, "11", 2),
                "https://pngimg.com/d/running_shoes_PNG5816.png"));
        }
    }

    private static ShoeDTO sampleShoe(
            String brand,
            String model,
            String colour,
            String category,
            double price,
            Map<String, Integer> inventory,
            String image) {
        ShoeDTO dto = new ShoeDTO();
        dto.setBrand(brand);
        dto.setModelName(model);
        dto.setColour(colour);
        dto.setCategory(category);
        dto.setPrice(price);
        dto.setDescription("Demo product for local ecommerce testing.");
        dto.setSize(String.join(", ", inventory.keySet()));
        dto.setImageUrls(List.of(image));
        dto.setInventory(new HashMap<>(inventory));
        return dto;
    }
}
