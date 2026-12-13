package com.canteen.repository;

import com.canteen.entity.*;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import java.math.BigDecimal;
import java.util.*;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUserOrderByIdDesc(User user);
    List<Order> findAllByOrderByIdDesc();
    long countByStatusIn(Collection<OrderStatus> statuses);
    @Query("select coalesce(sum(o.total), 0) from Order o where o.status = com.canteen.entity.OrderStatus.COMPLETED")
    BigDecimal revenue();
}
