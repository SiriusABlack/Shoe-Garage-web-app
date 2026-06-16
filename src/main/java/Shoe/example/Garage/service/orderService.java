package Shoe.example.Garage.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import Shoe.example.Garage.model.userModel;
import Shoe.example.Garage.Repository.userRepo;
import Shoe.example.Garage.model.orderModel;
import Shoe.example.Garage.model.logistic;
import Shoe.example.Garage.model.shoeModel;
import Shoe.example.Garage.Repository.orderRepo;
import Shoe.example.Garage.Repository.transactionRepo;
import Shoe.example.Garage.model.transactionModel;

import Shoe.example.Garage.DTO.orderDTO;
import Shoe.example.Garage.Repository.shoeRepo;
import Shoe.example.Garage.model.orderItem;
import Shoe.example.Garage.DTO.ItemRequest;
import Shoe.example.Garage.DTO.OrderRequest; 
import Shoe.example.Garage.DTO.orderItemDTO;
import java.time.LocalDateTime;

import java.util.*;
import java.util.stream.Collectors;

@Service
@Transactional
public class orderService {

    @Autowired
    private shoeRepo shoeRepo;

    @Autowired
    private orderRepo orderRepo;

    @Autowired
    private userRepo userRepo;

    @Autowired
    private transactionRepo transactionRepo;


    // @Autowired
    // private orderItem orderItemList;


public orderModel placeOrder(OrderRequest request, String userEmail, String paymentMethod) {

    if (request == null) {
        throw new RuntimeException("Order request is empty");
    }
    // 1. Initialize the main Order
    orderModel order = new orderModel();
    order.setOrderDate(LocalDateTime.now());
    order.setOrderPlacedOn("Windows-Web"); // Example status
    
    userModel user = userRepo.findByEmail(userEmail);
    if (user == null) {
        throw new RuntimeException("User not found");
    }

    order.setUser(user);

    double totalAmount = 0;
    List<orderItem> orderItemsList = new ArrayList<>();
    order.setItems(orderItemsList); // Initialize the collection in the parent

    if (request.getItems() == null || request.getItems().isEmpty()) {
        throw new RuntimeException("No items provided in the order request.");
    }

    // 3. Process each ItemRequest from your list
    for (ItemRequest itemReq : request.getItems()) {
        if (itemReq == null) continue;

        Long shoeId = itemReq.getShoeId();
        if (shoeId == null) {
            throw new RuntimeException("Shoe ID is missing for one of the items.");
        }

        shoeModel shoe = shoeRepo.findById(shoeId)
            .orElseThrow(() -> new RuntimeException("Shoe not found with ID: " + shoeId));

        // Check stock
        // shoeModel stores inventory as Map<String,Integer> where key is @MapKeyColumn(name="shoe_size")
        // So the correct key is the shoe size.
        String invKey = itemReq.getSize();
        if (invKey == null || invKey.isBlank()) {
            throw new RuntimeException("Requested size is required for inventory lookup");
        }

        if (shoe.getInventory() == null) {
            shoe.setInventory(new HashMap<>());
        }

        if (shoe.getPrice() <= 0.0) {
            throw new RuntimeException("Product " + shoe.getModel_name() + " has no price set and cannot be ordered.");
        }

        Integer available = shoe.getInventory().getOrDefault(invKey, 0);
        int qty = (itemReq.getQuantity() != null && itemReq.getQuantity() > 0) ? itemReq.getQuantity() : 1;

        if (available == null) {
            throw new RuntimeException("Size " + invKey + " is not available for " + shoe.getModel_name());
        }
        if (available < qty) {
            throw new RuntimeException("Insufficient stock for " + shoe.getModel_name() + " (Requested: " + qty + ", Available: " + available + ")");
        }

        orderItem newItem = new orderItem();
        newItem.setShoe(shoe);
        newItem.setQuantity(qty);
        newItem.setPriceAtPurchase(shoe.getPrice());

        // CRITICAL: Link the item back to the order (The Parent)
        newItem.setOrder(order); 

        // Update inventory logic (deduct from the map bucket)
        shoe.getInventory().put(invKey, available - qty);
        
        // Also update the aggregate stock field if your model uses it
        if (shoe.getStock() != null) {
            shoe.setStock(shoe.getStock() - qty);
        }

        shoeRepo.save(shoe);

        // Add to the list and calculate total
        orderItemsList.add(newItem);
        totalAmount += shoe.getPrice() * qty;
    }

    // 4. Finalize the Order object
    order.setTotalAmount(totalAmount);

    // 5. Create transaction record (minimal flow)
    // Transaction is linked to order via order.setTransaction(...)
    transactionModel txn = new transactionModel();
    txn.setTransactionTime(LocalDateTime.now());
    txn.setPaymentMethod(paymentMethod == null ? "CARD" : paymentMethod.toUpperCase());
    txn.setPaymentStatus("PENDING");
    txn.setGatewayResponseId(null);

    // Save the transaction first to avoid TransientPropertyValueException
    transactionRepo.save(txn);

    order.setTransaction(txn);

    // 6. Save the Order (CascadeType.ALL will save the items automatically)
    return orderRepo.save(order);
}

    public void completePayment(Long orderId, String userEmail) {
        orderModel order = orderRepo.findById(orderId)
            .orElseThrow(() -> new RuntimeException("Order not found"));
        if (order.getUser() == null || !userEmail.equalsIgnoreCase(order.getUser().getEmail())) {
            throw new RuntimeException("Not allowed to pay for this order");
        }
        transactionModel txn = order.getTransaction();
        if (txn == null) {
            throw new RuntimeException("No transaction for this order");
        }
        txn.setPaymentStatus("COMPLETED");
        txn.setGatewayResponseId("SIM-" + System.currentTimeMillis());
        transactionRepo.save(txn);
    }

    @Transactional(readOnly = true)
    public Map<String, Object> buildOrderSummary(Long orderId, String userEmail) {
        orderModel order = orderRepo.findById(orderId)
            .orElseThrow(() -> new RuntimeException("Order not found"));
        if (order.getUser() == null || !userEmail.equalsIgnoreCase(order.getUser().getEmail())) {
            throw new RuntimeException("Not allowed to view this order");
        }
        List<Map<String, Object>> lines = new ArrayList<>();
        if (order.getItems() != null) {
            for (orderItem it : order.getItems()) {
                shoeModel shoe = it.getShoe();
                Map<String, Object> line = new LinkedHashMap<>();
                line.put("modelName", shoe != null ? shoe.getModel_name() : "");
                line.put("quantity", it.getQuantity());
                line.put("unitPrice", it.getPriceAtPurchase());
                line.put("lineTotal", it.getPriceAtPurchase() * it.getQuantity());
                lines.add(line);
            }
        }
        Map<String, Object> out = new LinkedHashMap<>();
        out.put("orderId", order.getOrderId());
        out.put("totalAmount", order.getTotalAmount());
        out.put("items", lines);
        if (order.getTransaction() != null) {
            out.put("transactionId", order.getTransaction().getTransactionId());
            out.put("paymentStatus", order.getTransaction().getPaymentStatus());
            out.put("paymentMethod", order.getTransaction().getPaymentMethod());
        }
        return out;
    }





//helper method
private orderDTO convertToOrderDTO(orderModel order) {
    orderDTO dto = new orderDTO();
        dto.setOrderId(order.getOrderId());
        dto.setTotalAmount(order.getTotalAmount());
        dto.setOrderDate(order.getOrderDate().toLocalDate());
        dto.setOrderPlaceOn(order.getOrderPlacedOn());
        
        if(order.getUser() != null) {
            dto.setUserId(order.getUser().getUser_id());
        }
        if(order.getItems() != null && !order.getItems().isEmpty()) {
            dto.setItems(order.getItems().stream().map(this::convertToOrderItemDTO).collect(Collectors.toList()));
        }
        if(order.getLogistic() != null) {
            dto.setCourriersId(order.getLogistic().getCourriersId());
        }
        if(order.getTransaction() != null) {
            dto.setTransactionId(order.getTransaction().getTransactionId());
        }
        
        

        return dto;
}

private orderItemDTO convertToOrderItemDTO(orderItem items) {
    orderItemDTO dto = new orderItemDTO();
    dto.setId(items.getId());
    dto.setQuantity(items.getQuantity());
    dto.setPriceAtPurchase(items.getPriceAtPurchase());

    //all mapped entity
    if(items.getShoe() != null) { 
     dto.setProductId(items.getShoe().getProduct_id());
    }

    if(items.getOrder() != null) {
        dto.setOrderId(items.getOrder().getOrderId());
    }
    return dto;
}
}