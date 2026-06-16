package Shoe.example.Garage.Controller;

import Shoe.example.Garage.DTO.ItemRequest;
import Shoe.example.Garage.DTO.OrderRequest;
import Shoe.example.Garage.model.orderModel;
import Shoe.example.Garage.service.orderService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/orders")
public class orderController {

    @Autowired
    private orderService orderService;

    @PostMapping("/place")
    public ResponseEntity<?> placeOrder(
            @Valid @RequestBody OrderRequest request,
            Principal principal,
            @RequestParam(value = "paymentMethod", required = false, defaultValue = "CARD") String paymentMethod) {
        if (principal == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        try {
            request.setEmail(principal.getName());
            orderModel created = orderService.placeOrder(request, principal.getName(), paymentMethod);
            return ResponseEntity.status(HttpStatus.CREATED).body(orderCreatedBody(created));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PostMapping("/checkout")
    public ResponseEntity<?> checkout(
            Principal principal,
            @RequestParam("productId") Long productId,
            @RequestParam("size") String size,
            @RequestParam("qty") Integer qty,
            @RequestParam(value = "paymentMethod", required = false, defaultValue = "CARD") String paymentMethod) {
        if (principal == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        try {
            OrderRequest request = new OrderRequest();
            request.setEmail(principal.getName());
            ItemRequest item = new ItemRequest();
            item.setShoeID(productId);
            item.setSize(size);
            item.setQuantity(qty);
            request.setItems(List.of(item));
            orderModel created = orderService.placeOrder(request, principal.getName(), paymentMethod);
            return ResponseEntity.status(HttpStatus.CREATED).body(orderCreatedBody(created));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping("/{id}/summary")
    public ResponseEntity<?> orderSummary(@PathVariable("id") Long orderId, Principal principal) {
        if (principal == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        try {
            return ResponseEntity.ok(orderService.buildOrderSummary(orderId, principal.getName()));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(Map.of("error", e.getMessage()));
        }
    }

    @PostMapping("/{id}/payment/complete")
    public ResponseEntity<?> completePayment(
            @PathVariable("id") Long orderId,
            @RequestParam(value = "paymentMethod", required = false, defaultValue = "CARD") String paymentMethod,
            Principal principal) {
        if (principal == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        try {
            String method = normalizePaymentMethod(paymentMethod);
            orderService.completePayment(orderId, principal.getName());
            Map<String, Object> body = new LinkedHashMap<>();
            body.put("ok", true);
            body.put("orderId", orderId);
            body.put("paymentStatus", "COMPLETED");
            body.put("paymentMethod", method);
            return ResponseEntity.ok(body);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    private static String normalizePaymentMethod(String raw) {
        if (raw == null || raw.isBlank()) {
            return "CARD";
        }
        String u = raw.trim().toUpperCase();
        if (u.contains("UPI")) {
            return "UPI";
        }
        if (u.contains("COD") || u.contains("CASH")) {
            return "COD";
        }
        return "CARD";
    }

    private static Map<String, Object> orderCreatedBody(orderModel created) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("orderId", created.getOrderId());
        body.put("totalAmount", created.getTotalAmount());
        if (created.getTransaction() != null) {
            body.put("transactionId", created.getTransaction().getTransactionId());
            body.put("paymentStatus", created.getTransaction().getPaymentStatus());
        }
        return body;
    }
}
