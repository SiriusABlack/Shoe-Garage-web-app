package Shoe.example.Garage.Controller;

//import org.apache.catalina.connector.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.*;


// import Shoe.example.Garage.model.shoeModel;
//import Shoe.example.Garage.Repository.userRepo;
import Shoe.example.Garage.model.userModel;
import Shoe.example.Garage.service.userService;
import java.util.*;

@RestController
@RequestMapping("/api/users")
public class userController {

    @Autowired
    private userService userService;

    @GetMapping("/all")
    public List<userModel> getAll() {
        return userService.getAllUsers();
    }

    @PostMapping("/register")
    public String  registerUser(@Valid @RequestBody userModel user) {
         userService.register(user);
         return "User registered successfully";
    }

    // @PostMapping("/login")
    // public ResponseEntity<?> login(@RequestBody Map<String, String> loginData) {
    //     String email = loginData.get("email");
    //     String password = loginData.get("password");
    //     userModel loggedInUser = userService.login(email, password);
    //     if (loggedInUser != null) {
    //         Map<String, String> response = new HashMap<>();
    //         response.put("message", "Login successful");
    //         response.put("token", "dummy-jwt-token"); // In a real application, generate a JWT token here
    //         return ResponseEntity.ok(response);
    //     } else {
    //         return ResponseEntity.status(401).body("Invalid email or password");
    //     }
    // }

     @PutMapping("/update/{id}")
    public userModel update(@PathVariable Long id,@Valid @RequestBody userModel user) {
        return userService.updateUser(id, user);
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        userService.deleteUser(id);
        return "User with ID" + id + "deleted Sucessfully.";
    }

    
}