package Shoe.example.Garage.Controller;

import Shoe.example.Garage.DTO.OrderRequest;
import Shoe.example.Garage.Repository.orderRepo;
import Shoe.example.Garage.model.orderModel;
import Shoe.example.Garage.service.orderService;

import java.security.Principal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class orderPageController {

    @Autowired
    private orderRepo orderRepo;

    @Autowired
    private orderService orderService;

    @GetMapping("/cart")
    public String cartPage() {
        return "dashboard/cart";
    }

    @GetMapping("/checkout")
    public String productCheckoutPage() {
        return "Order/order";
    }

    @GetMapping("/orders/validate")
    public String orderValidatePage() {
        return "Order/validate";
    }

    @GetMapping("/orders/transaction")
    public String transactionPage() {
        return "Order/transaction";
    }

    @GetMapping("/orders/processing")
    @Transactional(readOnly = true)
    public String processing(@RequestParam(name = "orderId", required = false) Long orderId, Model model) {
        try {
            if (orderId == null) {
                throw new RuntimeException("orderId is required");
            }
            orderModel order = orderRepo.findById(orderId).orElse(null);
            if (order == null) {
                throw new RuntimeException("Order not found with ID: " + orderId);
            }
            model.addAttribute("order", order);
            return "Order/processing";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "Order/processing";
        }
    }

    @PostMapping("/placeOrder")
    public String handleOrder(Principal principal, @ModelAttribute OrderRequest orderRequest, RedirectAttributes redirectAttributes) {
        if (principal == null) {
            // Redirect to login if session expired
            return "redirect:/user/login";
        }
        
        try {
            String userEmail = principal.getName();
            orderRequest.setEmail(userEmail);
            orderService.placeOrder(orderRequest, userEmail, "CARD");
            return "redirect:/user/account";
        } catch (Exception e) {
            // Pass the error message back to the checkout page
            redirectAttributes.addFlashAttribute("error", "Order failed: " + e.getMessage());
            return "redirect:/checkout";
        }
    }
}
