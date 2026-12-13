package com.canteen.controller;

import com.canteen.entity.*;
import com.canteen.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.math.BigDecimal;
import java.security.Principal;

@Controller @RequestMapping("/admin") @RequiredArgsConstructor
public class AdminController {
    private final FoodService foods;
    private final OrderService orders;

    @GetMapping
    public String dashboard(Model m) {
        m.addAllAttributes(orders.stats());
        return "admin/dashboard";
    }

    @GetMapping("/foods")
    public String list(@RequestParam(defaultValue = "") String q, Model m) {
        m.addAttribute("foods", foods.search(q, 0));
        m.addAttribute("q", q);
        return "admin/foods";
    }

    @GetMapping("/foods/form")
    public String form(@RequestParam(required = false) Long id, Model m) {
        Food food = id == null ? new Food() : foods.get(id);
        m.addAttribute("food", food);
        m.addAttribute("categories", foods.categories());
        return "admin/food-form";
    }

    @PostMapping("/foods/save")
    public String save(@RequestParam(required = false) Long id, @RequestParam String name, @RequestParam BigDecimal price,
                       @RequestParam Long categoryId, @RequestParam String icon, @RequestParam String description,
                       @RequestParam(defaultValue = "false") boolean available) {
        foods.save(id, name, price, categoryId, icon, description, available);
        return "redirect:/admin/foods";
    }

    @PostMapping("/foods/delete")
    public String delete(@RequestParam Long id) {
        foods.delete(id);
        return "redirect:/admin/foods";
    }

    @GetMapping("/categories")
    public String categories(Model m) {
        m.addAttribute("categories", foods.categories());
        return "admin/categories";
    }

    @PostMapping("/categories/save")
    public String saveCategory(@RequestParam(required = false) Long id, @RequestParam String name) {
        foods.saveCategory(id, name);
        return "redirect:/admin/categories";
    }

    @PostMapping("/categories/delete")
    public String deleteCategory(@RequestParam Long id) {
        foods.deleteCategory(id);
        return "redirect:/admin/categories";
    }

    @GetMapping("/orders")
    public String allOrders(Model m) {
        m.addAttribute("orders", orders.all());
        m.addAttribute("statuses", OrderStatus.values());
        return "admin/orders";
    }

    @PostMapping("/orders/status")
    public String status(@RequestParam Long id, @RequestParam OrderStatus status) {
        orders.updateStatus(id, status);
        return "redirect:/admin/orders";
    }
}
