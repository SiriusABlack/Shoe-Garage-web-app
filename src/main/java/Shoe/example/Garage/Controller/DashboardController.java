package Shoe.example.Garage.Controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Dashboard controller.
 *
 * Inject your InventoryService (or ItemRepository) and populate the model
 * with real data. The keys below match what the dashboard/index.html template expects.
 */
@Controller
public class DashboardController {

    // @Autowired
    // private InventoryService inventoryService;

    @GetMapping({"/", "/dashboard"})
    public String dashboard(Model model, @AuthenticationPrincipal UserDetails user) {

        // ── Populate stats ──────────────────────────────────────────────────
        // model.addAttribute("totalItems",   inventoryService.countAll());
        // model.addAttribute("totalValue",   inventoryService.sumMarketValue());
        // model.addAttribute("lowStockCount",inventoryService.countLowStock());
        // model.addAttribute("categories",   inventoryService.countByCategory()); // Map<String,Long>

        // ── Recent items (last 6) ───────────────────────────────────────────
        // model.addAttribute("recentItems",  inventoryService.findRecent(6));

        // Sample placeholder data so the template renders during development
        model.addAttribute("totalItems",    0);
        model.addAttribute("totalValue",    0.0);
        model.addAttribute("lowStockCount", 0);
        model.addAttribute("categories",    java.util.Collections.emptyMap());
        model.addAttribute("recentItems",   java.util.Collections.emptyList());
        model.addAttribute("activePage",    "dashboard");

        return "dashboard/index";
    }
}
