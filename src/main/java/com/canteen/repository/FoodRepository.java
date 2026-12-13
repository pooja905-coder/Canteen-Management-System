package com.canteen.repository;

import com.canteen.entity.*;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import java.math.BigDecimal;
import java.util.*;

public interface FoodRepository extends JpaRepository<Food, Long> {
    @Query("select f from Food f where f.deleted = false and lower(f.name) like lower(concat('%', :q, '%')) "
         + "and (:cat = 0 or f.category.id = :cat) order by f.name")
    List<Food> search(@Param("q") String q, @Param("cat") long categoryId);
    boolean existsByCategory(Category category);
    long countByDeletedFalse();
}
