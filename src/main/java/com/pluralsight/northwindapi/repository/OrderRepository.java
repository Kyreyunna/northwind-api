package com.pluralsight.northwindapi.repository;

import com.pluralsight.northwindapi.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

//the orders for one customer (a String customerId)
public interface OrderRepository extends JpaRepository<Order, Integer> {
    Optional<Order> findByCustomerId(String customerId);

//the orders for one employee (an int employeeId)
Optional<Order> findByEmployeeId(String employeeId);
}
