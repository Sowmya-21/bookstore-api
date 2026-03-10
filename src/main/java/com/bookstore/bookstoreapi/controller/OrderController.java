package com.bookstore.bookstoreapi.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.bookstore.bookstoreapi.model.Order;
import com.bookstore.bookstoreapi.service.OrderService;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service){
        this.service = service;
    }

    @PostMapping
    public Order createOrder(@RequestBody Order order){
        return service.createOrder(order);
    }

    @GetMapping
    public List<Order> getOrders(){
        return service.getAllOrders();
    }

    @GetMapping("/{id}")
    public Order getOrder(@PathVariable Long id){
        return service.getOrderById(id);
    }

    @PutMapping("/{id}/status")
    public Order updateStatus(@PathVariable Long id,@RequestParam String status){
        return service.updateStatus(id,status);
    }
}