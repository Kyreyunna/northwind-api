package com.pluralsight.northwindapi.controller;

import com.pluralsight.northwindapi.model.Order;
import com.pluralsight.northwindapi.model.Product;
import com.pluralsight.northwindapi.service.OrderService;
import com.pluralsight.northwindapi.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/{id}/details")
    public ResponseEntity<Order> getOrderDetailsById(@PathVariable int orderId) {
        Optional<Order> order = orderService.getOrderDetails(orderId);

        if (order.isPresent()) {
            return ResponseEntity.ok(order.get());
        }

        return ResponseEntity.notFound().build();
    }

    @GetMapping
    public List<Order> getAllOrders() {
        return orderService.getAllOrders();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrderById(@PathVariable int id) {
        Optional<Order> order = orderService.getOrderById(id);

        if (order.isPresent()) {
            return ResponseEntity.ok(order.get());
        }

        return ResponseEntity.notFound().build();
    }

    @GetMapping("/{customerId}")
    public ResponseEntity<Order> getOrderByCustomerId(@PathVariable String customerId) {
        Optional<Order> order = orderService.searchByCustomer(customerId);

        if (order.isPresent()) {
            return ResponseEntity.ok(order.get());
        }

        return ResponseEntity.notFound().build();
    }

    @GetMapping("/{customerId}")
    public ResponseEntity<Order> getOrderByEmployeeId(@PathVariable String employeeId) {
        Optional<Order> order = orderService.searchByEmployee(employeeId);

        if (order.isPresent()) {
            return ResponseEntity.ok(order.get());
        }

        return ResponseEntity.notFound().build();
    }

    @PostMapping
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<Order> addOrder (@RequestBody Order order){
        Order savedOrder = orderService.addOrder(order);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedOrder);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<Order> updateOrder(@PathVariable int id, @RequestBody Order order) {
        if (!orderService.orderExists(id)) {
            return ResponseEntity.notFound().build();
        }
        Order updatedOrder = orderService.updateOrder(id, order);
        return ResponseEntity.ok(updatedOrder);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<Void> deleteOrder(@PathVariable int id) {
        if (!orderService.orderExists(id)) {
            return ResponseEntity.notFound().build();
        }
        orderService.deleteOrder(id);
        return ResponseEntity.noContent().build();
    }

}
