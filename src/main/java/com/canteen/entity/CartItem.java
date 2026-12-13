package com.canteen.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

@Entity @Table(name = "cart_items", uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "food_id"}))
@Getter @Setter @NoArgsConstructor
public class CartItem {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @ManyToOne(optional = false) @JoinColumn(name = "user_id") private User user;
    @ManyToOne(optional = false) @JoinColumn(name = "food_id") private Food food;
    private int quantity;

    public BigDecimal getSubtotal() { return food.getPrice().multiply(BigDecimal.valueOf(quantity)); }
}
