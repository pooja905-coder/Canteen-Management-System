package com.canteen.service;

import com.canteen.entity.*;
import com.canteen.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.*;
import java.util.*;

@Service @RequiredArgsConstructor
public class FoodService {
    private final FoodRepository foods;
    private final CategoryRepository categories;
    private final CartItemRepository cart;

    public List<Food> search(String q, long categoryId) { return foods.search(q.trim(), categoryId); }
    public List<Category> categories() { return categories.findAllByOrderByName(); }

    public Food get(Long id) {
        return foods.findById(id).filter(f -> !f.isDeleted())
                .orElseThrow(() -> new IllegalArgumentException("Food item not found."));
    }

    @Transactional
    public void save(Long id, String name, BigDecimal price, Long categoryId, String icon, String description, boolean available) {
        if (name.isBlank() || price.signum() <= 0) throw new IllegalArgumentException("Name and a price above 0 are required.");
        Food f = id == null ? new Food() : get(id);
        f.setName(name.trim());
        f.setPrice(price);
        f.setCategory(categories.findById(categoryId).orElseThrow());
        f.setIcon(icon.isBlank() ? "🍽️" : icon.trim());
        f.setDescription(description.trim());
        f.setAvailable(available);
        foods.save(f);
    }

    /** Soft delete: past orders still point to the row. */
    @Transactional
    public void delete(Long id) {
        Food f = get(id);
        cart.deleteByFood(f);
        f.setDeleted(true);
        f.setCategory(null);
    }

    @Transactional
    public void saveCategory(Long id, String name) {
        String n = name.trim();
        if (n.isEmpty()) throw new IllegalArgumentException("Category name is required.");
        Category c = id == null ? new Category() : categories.findById(id).orElseThrow();
        if (!n.equalsIgnoreCase(c.getName()) && categories.existsByNameIgnoreCase(n))
            throw new IllegalArgumentException("That category already exists.");
        c.setName(n);
        categories.save(c);
    }

    @Transactional
    public void deleteCategory(Long id) {
        Category c = categories.findById(id).orElseThrow();
        if (foods.existsByCategory(c)) throw new IllegalStateException("Move or delete the items in this category first.");
        categories.delete(c);
    }
}
