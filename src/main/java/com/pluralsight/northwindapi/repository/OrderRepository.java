package com.pluralsight.northwindapi.repository;

import com.pluralsight.northwindapi.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

//the orders for one customer (a String customerId)
public interface OrderRepository extends JpaRepository<Order, Integer> {
    List<Order> findByCustomerId(String customerId);

//the orders for one employee (an int employeeId)
List<Order> findByEmployeeId(String employeeId);
}
