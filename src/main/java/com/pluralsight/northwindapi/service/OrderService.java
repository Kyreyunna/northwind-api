package com.pluralsight.northwindapi.service;

import com.pluralsight.northwindapi.model.Order;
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

    public List<Order> getOrderDetails(int orderId){
        return orderDetailRepository.findByOrderId(orderId);
    }

    public List<Order> getAllOrders(){
        return orderRepository.findAll();
    }

    public Optional<Order> getOneById(int id){
        return orderRepository.findById(id);
    }

}
