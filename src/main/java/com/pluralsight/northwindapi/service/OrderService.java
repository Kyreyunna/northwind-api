package com.pluralsight.northwindapi.service;

import com.pluralsight.northwindapi.model.Order;
import com.pluralsight.northwindapi.model.Product;
import com.pluralsight.northwindapi.repository.OrderDetailRepository;
import com.pluralsight.northwindapi.repository.OrderRepository;

import java.util.List;
import java.util.Optional;

public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderDetailRepository orderDetailRepository;

    public OrderService(OrderRepository orderRepository, OrderDetailRepository orderDetailRepository) {
        this.orderRepository = orderRepository;
        this.orderDetailRepository = orderDetailRepository;
    }

    public Optional<Order> getOrderDetails(int orderId){
        return orderDetailRepository.findByOrderId(orderId);
    }

    public List<Order> getAllOrders(){
        return orderRepository.findAll();
    }

    public Optional<Order> getOrderById(int id){
        return orderRepository.findById(id);
    }

    public Order addOrder(Order order){
        return orderRepository.save(order);
    }

    public boolean orderExists(int id){
        return orderRepository.existsById(id);
    }

    public Order updateOrder(int id, Order order){
        order.setOrderId(id);
        return orderRepository.save(order);
    }

    public void deleteOrder(int id){
        orderRepository.deleteById(id);
    }

    public Optional<Order> searchByCustomer(String customerId){
        return orderRepository.findByCustomerId(customerId);
    }

    public Optional<Order> searchByEmployee(String employeeId){
        return orderRepository.findByEmployeeId(employeeId);
    }

}
