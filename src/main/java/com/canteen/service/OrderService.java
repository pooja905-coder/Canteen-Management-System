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
public class OrderService {
    private final OrderRepository orders;
    private final CartItemRepository cart;
    private final FoodRepository foods;
    private final UserRepository users;
    private final CartService cartService;

    @Transactional
    public void place(User user) {
        List<CartItem> items = cart.findByUserOrderById(user);
        if (items.isEmpty()) throw new IllegalStateException("Your cart is empty.");
        Order order = new Order();
        order.setUser(user);
        order.setCreatedAt(LocalDateTime.now(ZoneId.of("Asia/Kolkata")));
        for (CartItem c : items) {
            if (!c.getFood().isAvailable())
                throw new IllegalStateException(c.getFood().getName() + " is sold out. Remove it to continue.");
            OrderItem line = new OrderItem();
            line.setOrder(order);
            line.setFood(c.getFood());
            line.setFoodName(c.getFood().getName());
            line.setPrice(c.getFood().getPrice());
            line.setQuantity(c.getQuantity());
            order.getItems().add(line);
        }
        order.setTotal(cartService.total(items));
        orders.save(order);
        cart.deleteAll(items);
    }

    public List<Order> history(User user) { return orders.findByUserOrderByIdDesc(user); }
    public List<Order> all() { return orders.findAllByOrderByIdDesc(); }

    @Transactional
    public void updateStatus(Long id, OrderStatus status) {
        Order o = orders.findById(id).orElseThrow();
        if (o.getStatus() == OrderStatus.COMPLETED || o.getStatus() == OrderStatus.CANCELLED)
            throw new IllegalStateException("A closed order cannot be changed.");
        o.setStatus(status);
    }

    public Map<String, Object> stats() {
        return Map.of(
            "orders", orders.count(),
            "active", orders.countByStatusIn(List.of(OrderStatus.PLACED, OrderStatus.PREPARING, OrderStatus.READY)),
            "foods", foods.countByDeletedFalse(),
            "students", users.countByRole(Role.STUDENT),
            "revenue", orders.revenue());
    }
}
