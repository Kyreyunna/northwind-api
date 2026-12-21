package com.pluralsight.northwindapi.service;

import com.pluralsight.northwindapi.model.Order;
import com.pluralsight.northwindapi.repository.OrderRepository;

import java.util.List;
import java.util.Optional;

public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public List<Order> getAllOrders(){
        return orderRepository.findAll();
    }

    public Optional<Order> getOneById(int id){
        return orderRepository.findById(id);
    }

}
