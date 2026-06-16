package Shoe.example.Garage.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import Shoe.example.Garage.model.shoeModel;
import Shoe.example.Garage.model.logistic;
import Shoe.example.Garage.model.userModel;
import Shoe.example.Garage.DTO.ShoeDTO;
import Shoe.example.Garage.Repository.userRepo;
import Shoe.example.Garage.Repository.shoeRepo;

//import lombok.*;

import java.util.*;
import java.util.stream.Collectors;


@Service
@Transactional
public class shoeService {
    
    @Autowired
    private shoeRepo shoeRepo;

    @Autowired
    private userRepo userRepo;
    
    @Transactional(readOnly = true)
    public List<ShoeDTO> getAllShoes() {
        return shoeRepo.findAll().stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    public ShoeDTO addShoes(ShoeDTO shoeDto) {
        shoeModel entity = convertToEntity(shoeDto);
        shoeModel saved = shoeRepo.save(entity);
        return convertToDTO(saved);
    }

    public ShoeDTO addShoeToUser(Long userId, ShoeDTO shoeDto) {
        userModel user = userRepo.findById(userId).orElseThrow(( ) -> new RuntimeException("User with "+userId+" not Found"));
        shoeModel shoe = convertToEntity(shoeDto);
        shoe.setUser(user);
        shoeModel savedShoe = shoeRepo.save(shoe);
        return convertToDTO(savedShoe);
    }

    public ShoeDTO updateShoePartial(Long id, Map<String, Object> updates) {
        return shoeRepo.findById(id).map(existingShoe -> {
            if (updates.containsKey("brand")) existingShoe.setBrand((String) updates.get("brand"));
            if (updates.containsKey("modelName")) existingShoe.setModel_name((String) updates.get("modelName"));
            if (updates.containsKey("size")) existingShoe.setSize((String) updates.get("size"));
            if (updates.containsKey("price")) {
                Object price = updates.get("price");
                existingShoe.setPrice(price instanceof Number ? ((Number) price).doubleValue() : Double.parseDouble(price.toString()));
            }
            if (updates.containsKey("colour")) existingShoe.setColour((String) updates.get("colour"));
            if (updates.containsKey("description")) existingShoe.setDescription((String) updates.get("description"));
            if (updates.containsKey("category")) existingShoe.setCategory((String) updates.get("category"));
            
            if (updates.containsKey("imageUrls")) {
                Object img = updates.get("imageUrls");
                if (img instanceof List) {
                    List<?> list = (List<?>) img;
                    List<String> strings = list.stream()
                        .map(Object::toString)
                        .collect(Collectors.toList());
                    existingShoe.setImageUrls(strings);
                } else if (img instanceof String) {
                    existingShoe.setImageUrls(Arrays.asList(((String) img).split(",")));
                }
            }
            
            if(updates.containsKey("inventory")) {
                Object inventoryObj = updates.get("inventory");
                if (inventoryObj instanceof Map) {
                    Map<?, ?> incomingMap = (Map<?, ?>) inventoryObj;
                    Map<String, Integer> updatedInventory = new HashMap<>();
                    incomingMap.forEach((key, value) -> {
                        if (key instanceof String && value instanceof Number) {
                            updatedInventory.put((String) key, ((Number) value).intValue());
                        }
                    });
                    existingShoe.getInventory().putAll(updatedInventory);
                    existingShoe.setInventory(updatedInventory);
                } 
                        

            }
            shoeModel saved = shoeRepo.save(existingShoe);
            return convertToDTO(saved);
        }).orElse(null);


            
    }

    public void deleteShoe(Long id) {
        shoeRepo.deleteById(id);
    }

    @Transactional(readOnly = true)
    public List<ShoeDTO> searchShoes(String query) {
        return shoeRepo.findByBrandContainingIgnoreCaseOrModelNameContainingIgnoreCase(query)
        .stream()
        .map(this::convertToDTO)
        .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public ShoeDTO getShoeWithAllSizes(Long id) {
        shoeModel shoe = shoeRepo.findById(id).orElseThrow(() -> new RuntimeException("Shoe Not Found"));
        return convertToDTO(shoe);
    }



   
   
   
    ////// ### HELPER METHODS for DTO and MODEL ENTITY ###  ///////
    
    private ShoeDTO convertToDTO(shoeModel shoe) {
        
        ShoeDTO dto = new ShoeDTO();
        dto.setId(shoe.getProduct_id());
        dto.setBrand(shoe.getBrand());
        dto.setSize(shoe.getSize());
        dto.setColour(shoe.getColour());
        dto.setModelName(shoe.getModel_name());
        dto.setPrice(shoe.getPrice());
        dto.setImageUrls(shoe.getImageUrls());
        dto.setDescription(shoe.getDescription());
        dto.setCategory(shoe.getCategory());
        dto.setInventory(shoe.getInventory());
        
        // Use the inventory keys to show available sizes instead of a broken query
        if (shoe.getInventory() != null && !shoe.getInventory().isEmpty()) {
            String sizeList = String.join(", ", shoe.getInventory().keySet());
            dto.setSize(sizeList);
        }

        if(shoe.getUser() != null) {
            dto.setUserId(shoe.getUser().getUser_id());
        }

        if(shoe.getCourier() != null) {
            dto.setCourierId(shoe.getCourier().getCourriersId());
        }
        return dto;
    }

    private shoeModel convertToEntity(ShoeDTO dto) {
        shoeModel shoe = new shoeModel();
        shoe.setBrand(dto.getBrand());
        shoe.setSize(dto.getSize());
        shoe.setColour(dto.getColour());
        shoe.setModel_name(dto.getModelName());
        shoe.setPrice(dto.getPrice());
        shoe.setDescription(dto.getDescription());
        shoe.setCategory(dto.getCategory());
        shoe.setImageUrls(dto.getImageUrls());
        if (dto.getInventory() != null) {
            shoe.setInventory(dto.getInventory());
        }
            if(dto.getUserId() != null) {
                userModel user = userRepo.findById(dto.getUserId()).orElseThrow(() -> new RuntimeException("User with ID " + dto.getUserId() + " not found"));
                shoe.setUser(user);
            }
        return shoe;
    }
}
