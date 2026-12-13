package com.canteen.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

@Entity @Table(name = "order_items") @Getter @Setter @NoArgsConstructor
public class OrderItem {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @ManyToOne(optional = false) @JoinColumn(name = "order_id") private Order order;
    @ManyToOne(optional = false) @JoinColumn(name = "food_id") private Food food;
    private String foodName;   // copied so old bills never change
    private BigDecimal price;
    private int quantity;
}
