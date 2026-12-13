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

@Controller @RequiredArgsConstructor
public class StudentController {
    private final UserService users;
    private final FoodService foods;
    private final CartService cart;
    private final OrderService orders;

    @GetMapping("/menu")
    public String menu(@RequestParam(defaultValue = "") String q, @RequestParam(defaultValue = "0") long category, Model m) {
        m.addAttribute("foods", foods.search(q, category));
        m.addAttribute("categories", foods.categories());
        m.addAttribute("q", q);
        m.addAttribute("category", category);
        return "menu";
    }

    @PostMapping("/cart/add")
    public String add(@RequestParam Long foodId, Principal p, RedirectAttributes ra) {
        cart.add(users.byEmail(p.getName()), foodId);
        ra.addFlashAttribute("msg", "Added to cart.");
        return "redirect:/menu";
    }

    @GetMapping("/cart")
    public String view(Principal p, Model m) {
        var items = cart.items(users.byEmail(p.getName()));
        m.addAttribute("items", items);
        m.addAttribute("total", cart.total(items));
        return "cart";
    }

    @PostMapping("/cart/update")
    public String update(@RequestParam Long id, @RequestParam int quantity, Principal p) {
        cart.update(users.byEmail(p.getName()), id, quantity);
        return "redirect:/cart";
    }

    @PostMapping("/orders/place")
    public String place(Principal p, RedirectAttributes ra) {
        orders.place(users.byEmail(p.getName()));
        ra.addFlashAttribute("msg", "Order placed.");
        return "redirect:/orders";
    }

    @GetMapping("/orders")
    public String history(Principal p, Model m) {
        m.addAttribute("orders", orders.history(users.byEmail(p.getName())));
        return "orders";
    }
}
