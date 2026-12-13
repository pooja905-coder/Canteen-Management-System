package com.canteen.config;

import com.canteen.entity.Role;
import com.canteen.repository.*;
import com.canteen.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Component @RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {
    private final UserRepository users;
    private final CategoryRepository categories;
    private final UserService userService;
    private final FoodService foodService;

    @Value("${app.admin.email}") private String adminEmail;
    @Value("${app.admin.password}") private String adminPassword;

    @Override
    public void run(String... args) {
        if (users.countByRole(Role.ADMIN) == 0)
            userService.register("Canteen Admin", adminEmail, adminPassword, Role.ADMIN);
        if (categories.count() > 0) return;
        seed("Breakfast", "Idli (3 pcs)|30|⚪", "Masala Dosa|50|🥞", "Pongal|40|🍚");
        seed("Meals", "Veg Meals|70|🍛", "Lemon Rice|40|🍋", "Chicken Biryani|120|🍗");
        seed("Snacks", "Samosa (2 pcs)|25|🥟", "Veg Puff|20|🥐", "Medu Vada|20|🍩");
        seed("Beverages", "Filter Coffee|20|☕", "Masala Tea|15|🫖", "Lime Juice|25|🍹");
    }

    private void seed(String category, String... rows) {
        foodService.saveCategory(null, category);
        Long id = categories.findAllByOrderByName().stream()
                .filter(c -> c.getName().equals(category)).findFirst().orElseThrow().getId();
        for (String row : rows) {
            String[] p = row.split("\\|");
            foodService.save(null, p[0], new BigDecimal(p[1]), id, p[2], "Freshly made in our canteen.", true);
        }
    }
}
