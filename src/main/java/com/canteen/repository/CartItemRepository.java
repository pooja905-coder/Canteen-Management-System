package com.canteen.repository;

import com.canteen.entity.*;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import java.math.BigDecimal;
import java.util.*;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    List<CartItem> findByUserOrderById(User user);
    Optional<CartItem> findByUserAndFood(User user, Food food);
    void deleteByFood(Food food);
}
