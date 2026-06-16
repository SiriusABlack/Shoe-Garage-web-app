package Shoe.example.Garage.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
//import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Inventory CRUD controller.
 *
 * Wire in your InventoryService / ItemRepository.
 * The template variable names used here match inventory/list.html,
 * inventory/form.html, and inventory/detail.html.
 */
@Controller
@RequestMapping("/inventory")
public class InventoryController {

    // @Autowired private InventoryService inventoryService;

    /* ── LIST ──────────────────────────────────────────────────────────── */
    @GetMapping("/all")
    public String list(
            @RequestParam(defaultValue = "") String q,
            @RequestParam(defaultValue = "") String category,
            @RequestParam(defaultValue = "newest") String sort,
            @RequestParam(defaultValue = "0")  int page,
            Model model) {

        // Page<Item> result = inventoryService.search(q, category, sort, page, 12);
        // model.addAttribute("items",          result.getContent());
        // model.addAttribute("totalElements",  result.getTotalElements());
        // model.addAttribute("totalPages",     result.getTotalPages());
        // model.addAttribute("currentPage",    page);

        model.addAttribute("items",         java.util.Collections.emptyList());
        model.addAttribute("totalElements", 0L);
        model.addAttribute("totalPages",    0);
        model.addAttribute("currentPage",   page);
        model.addAttribute("activePage",    "inventory");

        return "inventory/product";
    }

    /* ── DETAIL ─────────────────────────────────────────────────────────── */
    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        // Item item = inventoryService.findById(id)
        //     .orElseThrow(() -> new ResourceNotFoundException("Item not found"));
        // model.addAttribute("item", item);
        model.addAttribute("activePage", "inventory");
        return "inventory/productAdmin";
    }

    /* ── ADD FORM ────────────────────────────────────────────────────────── */
    @GetMapping("/add")
    public String addForm(Model model) {
        // model.addAttribute("item", new ItemDto());
        model.addAttribute("activePage", "add");
        return "inventory/productAdmin";
    }

    // /* ── ADD SUBMIT ──────────────────────────────────────────────────────── */
    // @PostMapping("/add")
    // public String add(/* @Valid @ModelAttribute("item") ItemDto dto, BindingResult result, */
    //                   RedirectAttributes redirectAttrs) {
    //     // if (result.hasErrors()) return "inventory/form";
    //     // inventoryService.save(dto);
    //     redirectAttrs.addFlashAttribute("successMessage", "Item added to the garage!");
    //     return "redirect:/inventory/productAdmin";
    // }

    /* ── EDIT FORM ────────────────────────────────────────────────────────── */
    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        // Item item = inventoryService.findById(id).orElseThrow(...);
        // model.addAttribute("item", item);
        model.addAttribute("activePage", "inventory");
        return "inventory/productAdmin";
    }

    /* ── EDIT SUBMIT ──────────────────────────────────────────────────────── */
    // @PostMapping("/{id}/edit")
    // public String edit(@PathVariable Long id,
    //                    /* @Valid @ModelAttribute("item") ItemDto dto, BindingResult result, */
    //                    RedirectAttributes redirectAttrs) {
    //     // if (result.hasErrors()) return "inventory/form";
    //     // inventoryService.update(id, dto);
    //     redirectAttrs.addFlashAttribute("successMessage", "Item updated successfully.");
    //     return "redirect:/inventory/productAdmin"+id;
    // }

    /* ── DELETE ──────────────────────────────────────────────────────────── */
    // @PostMapping("/{id}/delete")
    // public String delete(@PathVariable Long id, RedirectAttributes redirectAttrs) {
    //     // inventoryService.deleteById(id);
    //     redirectAttrs.addFlashAttribute("successMessage", "Item removed from the garage.");
    //     return "redirect:/inventory/productAdmin"+id;
    // }
    @GetMapping("/category") 
        public String Description(Model model) {
            model.addAttribute("activePage", "inventory");
            return "inventory/catalogueIcons";
        }
    
}
