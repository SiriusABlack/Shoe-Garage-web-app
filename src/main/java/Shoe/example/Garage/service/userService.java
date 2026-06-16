
package Shoe.example.Garage.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


import Shoe.example.Garage.model.userModel;
import Shoe.example.Garage.Repository.userRepo;
import java.util.*;

@Service
public class userService {

    @Autowired
    private userRepo userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public List<userModel> getAllUsers() {
        return userRepository.findAll();
    }

    public userModel register(userModel user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    public userModel login(String email, String password) {
        userModel user = userRepository.findByEmail(email);

        if (user != null && passwordEncoder.matches(password, user.getPassword())) {
            return user;
        }
        return null;
    }
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    public userModel updateUser(Long id, userModel updatedUser) {
        return userRepository.findById(id).map(user -> {
            user.setName(updatedUser.getName());

            user.setEmail(updatedUser.getEmail());
            
            if (updatedUser.getPassword() != null && !updatedUser.getPassword().isEmpty()) {
                user.setPassword(passwordEncoder.encode(updatedUser.getPassword()));
            }
            
            user.setAddress(updatedUser.getAddress());

            return userRepository.save(user);
        }).orElse(null);
    }

    /** Update name, address, and optionally password; never clears email. */
    public userModel patchProfile(Long userId, String name, String address, String newPasswordPlain) {
        return userRepository.findById(userId).map(user -> {
            if (name != null && !name.isBlank()) {
                user.setName(name.trim());
            }
            if (address != null) {
                user.setAddress(address.trim());
            }
            if (newPasswordPlain != null && !newPasswordPlain.isBlank()) {
                user.setPassword(passwordEncoder.encode(newPasswordPlain));
            }
            return userRepository.save(user);
        }).orElseThrow(() -> new IllegalArgumentException("User not found: " + userId));
    }
}