package Shoe.example.Garage.Controller;

import Shoe.example.Garage.DTO.LoginRequest;
import Shoe.example.Garage.Repository.orderRepo;
import Shoe.example.Garage.Repository.userRepo;
import Shoe.example.Garage.model.orderModel;
import Shoe.example.Garage.model.userModel;
import Shoe.example.Garage.service.userService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.security.Principal;
import java.util.List;

/**
 * Auth controller — login, registration, account (profile + orders).
 */
@Controller
public class AuthController {

    @Autowired
    private userRepo userRepo;

    @Autowired
    private orderRepo orderRepo;

    @Autowired
    private userService userService;

    @GetMapping("/user/login")
    public String loginPage(Model model) {
        model.addAttribute("loginRequest", new LoginRequest());
        return "auth/login2";
    }

    @GetMapping("/user/register")
    public String registerPage(Model model) {
        return "auth/register2";
    }

    @GetMapping("/user/account")
    public String accountPage(Principal principal, Model model) {
        if (principal == null) {
            return "redirect:/user/login";
        }
        userModel user = userRepo.findByEmail(principal.getName());
        if (user == null) {
            return "redirect:/user/login";
        }
        model.addAttribute("currentUser", user);
        List<orderModel> orders = orderRepo.findOrdersForUser(user.getUser_id());
        model.addAttribute("userOrders", orders);
        long pendingPayments = orders.stream()
            .filter(o -> o.getTransaction() == null
                || !"COMPLETED".equalsIgnoreCase(o.getTransaction().getPaymentStatus()))
            .count();
        model.addAttribute("pendingPaymentCount", pendingPayments);
        return "dashboard/userAccount";
    }

    @PostMapping("/user/account/profile")
    public String updateProfile(
            Principal principal,
            @RequestParam String name,
            @RequestParam String address,
            @RequestParam(required = false) String newPassword,
            RedirectAttributes redirectAttributes) {
        if (principal == null) {
            return "redirect:/user/login";
        }
        userModel user = userRepo.findByEmail(principal.getName());
        if (user == null) {
            return "redirect:/user/login";
        }
        try {
            userService.patchProfile(user.getUser_id(), name, address, newPassword);
            redirectAttributes.addFlashAttribute("profileSaved", true);
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("profileError", "Could not save profile. Try again.");
        }
        return "redirect:/user/account";
    }

    @GetMapping("/products")
    public String productsPage(Model model) {
        return "inventory/product";
    }
}
