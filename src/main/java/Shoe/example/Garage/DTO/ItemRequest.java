package Shoe.example.Garage.DTO;

import lombok.*;
//import java.util.*;

@Setter @Getter
@Data

public class ItemRequest {
    private Long userId;
    private Long shoeId;
    // requested inventory key (must match shoeModel.inventory map key)
    private String size;
    private Integer quantity;
    private Long courriersId;
    private String modelName;
    private Long price;
    private Integer stock;



    //Default constructor
    public ItemRequest() {}


   // //getters //setters
    public Long getUserId() {
        return userId;
    }
    public void setUserId(Long userId) {
        this.userId = userId;
    }


    public Long getShoeId() {
        return shoeId;
    }

    public void setShoeID(Long shoeId) {
        this.shoeId = shoeId;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }


    public Long getCourriersId() {
        return courriersId;
    }

    public void setCourriersId(Long CourriersId) {
        this.courriersId = courriersId;
    }

    public String getModelName() {
        return modelName;
    }

    public void setModelName(String modelName) {
        this.modelName = modelName;
    }

    public Long getPrice() {
        return price;
    }

    public void setPrice(Long price) {
        this.price = price;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

}
