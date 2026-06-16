package Shoe.example.Garage.Configurations;

import Shoe.example.Garage.Repository.userRepo;
import Shoe.example.Garage.model.userModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

/**
 * Exposes the logged-in {@link userModel} to all MVC views as {@code currentUser}
 * (null when anonymous) so templates can sync navbar and account pages with the session.
 */
@ControllerAdvice
public class GlobalModelAdvice {

    @Autowired
    private userRepo userRepo;

    @ModelAttribute("currentUser")
    public userModel currentUser(Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return null;
        }
        Object p = authentication.getPrincipal();
        if (!(p instanceof UserDetails)) {
            return null;
        }
        String email = ((UserDetails) p).getUsername();
        return userRepo.findByEmail(email);
    }
}
