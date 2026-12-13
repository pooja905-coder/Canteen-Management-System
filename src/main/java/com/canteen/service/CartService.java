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
public class CartService {
    private final CartItemRepository cart;
    private final FoodService foods;

    public List<CartItem> items(User user) { return cart.findByUserOrderById(user); }

    public BigDecimal total(List<CartItem> items) {
        return items.stream().map(CartItem::getSubtotal).reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    @Transactional
    public void add(User user, Long foodId) {
        Food food = foods.get(foodId);
        if (!food.isAvailable()) throw new IllegalStateException("That item is sold out.");
        CartItem item = cart.findByUserAndFood(user, food).orElseGet(() -> {
            CartItem c = new CartItem();
            c.setUser(user);
            c.setFood(food);
            return c;
        });
        item.setQuantity(Math.min(item.getQuantity() + 1, 20));
        cart.save(item);
    }

    /** Quantity 0 removes the line. Only the owner's lines can change. */
    @Transactional
    public void update(User user, Long itemId, int quantity) {
        CartItem item = cart.findById(itemId).filter(c -> c.getUser().getId().equals(user.getId()))
                .orElseThrow(() -> new IllegalArgumentException("Cart item not found."));
        if (quantity <= 0) cart.delete(item);
        else item.setQuantity(Math.min(quantity, 20));
    }
}
