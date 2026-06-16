package Shoe.example.Garage.service;
//import Shoe.example.Garage.DTO.userDTO;
import Shoe.example.Garage.Repository.userRepo;
import Shoe.example.Garage.model.userModel;
//import Shoe.example.Garage.service.userService;
import org.springframework.stereotype.Service;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import java.util.*;


@Service
public class clientDetailService implements UserDetailsService {

        private final userRepo userRepository;

        public clientDetailService(userRepo userRepository) {
            this.userRepository = userRepository;
        }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Implement logic to load user details from the database using the userService
        // For example:
        // userModel user = userService.findByEmail(username);
        // if (user == null) {
        //     throw new UsernameNotFoundException("User not found");
        // }
        // return new org.springframework.security.core.userdetails.User(user.getEmail(), user.getPassword(), new ArrayList<>());
        userModel user = userRepository.findByEmail(username);    
        if (user == null) {
            throw new UsernameNotFoundException("User not found");
        }

         return new org.springframework.security.core.userdetails.User(
            user.getEmail(),
            user.getPassword(),
             new ArrayList<>()
            );
            

    }
}
