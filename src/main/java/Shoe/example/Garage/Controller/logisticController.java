package Shoe.example.Garage.Controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import jakarta.validation.*;


import Shoe.example.Garage.model.logistic;
//import Shoe.example.Garage.Repository.logisticRepo;
import Shoe.example.Garage.service.logisticService;
import java.util.*;


@RestController
@RequestMapping("/api/logistic")


public class logisticController {
    //@Autowired 
    //private logisticRepo logisticRepo;
    @Autowired
    private logisticService logisticService;

    @GetMapping("/all")
    public List<logistic> getAll() {
        return logisticService.getAllCouriers();
    }

    @GetMapping("/available/{availability}") 
    public ResponseEntity<String> test(@PathVariable String availability) {
        return ResponseEntity.ok(" The logistic api is working properly send request through postman "+ availability);
    }
    
    @PostMapping("/add")
    public ResponseEntity<String> addLogistic(@RequestBody @Valid logistic logisticData) {
        logisticService.TransportModel(logisticData);
        return ResponseEntity.ok("Transport is added to the logistic");
    }
    
    @PutMapping("/update/{id}")
    public logistic update(@PathVariable Long id, @Valid @RequestBody logistic logisticData) {
        return logisticService.updateLogistic(id, logisticData);
         
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        logisticService.DeleteLogistic(id);
        return ResponseEntity.ok("Logistic with "+ id + " is Deleted Successfully");
    }
}
