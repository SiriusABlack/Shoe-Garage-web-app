package Shoe.example.Garage.DTO;

import lombok.*;
import java.util.*;

@Setter @Getter
@Data
public class OrderRequest {
    private String email;
    private List<ItemRequest> items;
}
