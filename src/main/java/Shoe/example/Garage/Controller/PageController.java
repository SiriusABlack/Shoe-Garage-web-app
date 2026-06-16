package Shoe.example.Garage.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

// @RestController
// @RequestMapping("/api/Garage")

@Controller
public class PageController {

    @GetMapping("/home")
    public String home() {
        return "dashboard/index"; // index.html
    
}
    
}
