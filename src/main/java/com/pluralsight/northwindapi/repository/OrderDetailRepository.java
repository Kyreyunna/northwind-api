package com.pluralsight.northwindapi.repository;

import com.pluralsight.northwindapi.model.Order;
import com.pluralsight.northwindapi.model.OrderDetail;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface OrderDetailRepository extends JpaRepository<OrderDetail, Integer> {
    Optional<Order> findByOrderId(int orderId);
}
