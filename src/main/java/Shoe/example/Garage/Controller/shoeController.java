package Shoe.example.Garage.Controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.http.*;

import jakarta.validation.*;


//import Shoe.example.Garage.Repository.shoeRepo;
//import Shoe.example.Garage.model.shoeModel;
import Shoe.example.Garage.service.shoeService;
import Shoe.example.Garage.DTO.ShoeDTO;

import java.util.*;

@CrossOrigin(origins ="*")
@RestController
@RequestMapping("/api/shoes")
    
public class shoeController {
    
    //@Autowired
    //private shoeRepo shoeRepo;
    @Autowired
    private shoeService shoeService;
   
    @GetMapping("/all") 
     public List<ShoeDTO> getAll() {
       return shoeService.getAllShoes();
     }

    @PostMapping("/add")
    public ResponseEntity<ShoeDTO>addShoe(@Valid @RequestBody ShoeDTO shoeDto) {
        shoeDto.getImageUrls().forEach(url -> System.out.println("Received image URL: " + url));
        ShoeDTO savedShoe = shoeService.addShoes(shoeDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedShoe);
    }

    @GetMapping("/search")
    public List<ShoeDTO> searchShoes(@RequestParam String query) {
        return shoeService.searchShoes(query);
    }

    
    @PutMapping("/update/{id}")
    public ResponseEntity<ShoeDTO> update(@PathVariable Long id, @RequestBody Map<String, Object> updates) {
        ShoeDTO updated = shoeService.updateShoePartial(id, updates);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        shoeService.deleteShoe(id);
        return ResponseEntity.ok(" Shoe with ID " + id + " deleted Sucessfully. ");
    }


    @GetMapping("/{id}")
    @ResponseBody
    public ShoeDTO getShoeDetails(@PathVariable Long id) {
        return shoeService.getShoeWithAllSizes(id);
    }

    /////// add shoes to user ///////
    
    @PostMapping("/user/{user_id}/add")
    public ResponseEntity<ShoeDTO> addShoeToUser(@PathVariable("user_id") Long user_id, @Valid @RequestBody ShoeDTO shoeDto) {
        ShoeDTO savedShoe = shoeService.addShoeToUser(user_id, shoeDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedShoe);
    }

    
}
