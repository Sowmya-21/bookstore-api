package com.bookstore.bookstoreapi.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.bookstore.bookstoreapi.model.Order;
import com.bookstore.bookstoreapi.repository.OrderRepository;

@Service
public class OrderService {

    private final OrderRepository repository;

    public OrderService(OrderRepository repository){
        this.repository = repository;
    }

    public Order createOrder(Order order){
        order.setStatus("PENDING");
        return repository.save(order);
    }

    public List<Order> getAllOrders(){
        return repository.findAll();
    }

    public Order getOrderById(Long id){
        return repository.findById(id).orElse(null);
    }

    public Order updateStatus(Long id,String status){

        Order order = repository.findById(id).orElse(null);

        if(order != null){
            order.setStatus(status);
            repository.save(order);
        }

        return order;
    }
}