package com.canteen.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

@Entity @Table(name = "foods") @Getter @Setter @NoArgsConstructor
public class Food {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(nullable = false) private String name;
    private String description;
    private String icon;
    @Column(nullable = false) private BigDecimal price;
    private boolean available = true;
    private boolean deleted = false;
    @ManyToOne @JoinColumn(name = "category_id") private Category category;
}
