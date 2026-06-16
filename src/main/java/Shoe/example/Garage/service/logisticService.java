package Shoe.example.Garage.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Shoe.example.Garage.model.logistic;
import Shoe.example.Garage.Repository.logisticRepo; 

import java.util.*;

@Service
public class logisticService {
   
    @Autowired
    private logisticRepo logisticRepo;

    public List<logistic> getAllCouriers() {
        return logisticRepo.findAll();
    }

    public logistic Availability(logistic availability) {
        return logisticRepo.save(availability);
    }

    public logistic From(logistic from_address) {
        return logisticRepo.save(from_address);
    }

    public logistic To(logistic to_address) {
        return logisticRepo.save(to_address);
    }

    public logistic TransportModel(logistic transport_model) {
        return logisticRepo.save(transport_model);
    }
    
    public logistic Status(logistic status) {
        return logisticRepo.save(status);
    }

    public logistic DelivaryDate(logistic delivery_date) {
        return logisticRepo.save(delivery_date);
    }

    public logistic ProductId(logistic product_id) {
        return logisticRepo.save(product_id);
    }


     public logistic updateLogistic(Long id, logistic updatedLogistic) {
        return logisticRepo.findById(id).map(logistic -> {
            logistic.setTransportModel(updatedLogistic.getTransportModel());
            logistic.setAvailability(updatedLogistic.getAvailability());
            logistic.setFromAddress(updatedLogistic.getFromAddress());
            logistic.setToAddress(updatedLogistic.getToAddress());
            logistic.setStatus(updatedLogistic.getStatus());
            logistic.setDeliveryDate(updatedLogistic.getDeliveryDate());
            logistic.setProductId(updatedLogistic.getProductId());
            return logisticRepo.save(logistic);
        }).orElse(null);
    }

    public void DeleteLogistic(Long id) { 
        logisticRepo.deleteById(id);
    }

    // public logistic addLogistic(logistic Logistic) {
    //     return logisticRepo.save(Logistic);
    // }
}
