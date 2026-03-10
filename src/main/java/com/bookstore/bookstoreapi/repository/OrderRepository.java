package com.bookstore.bookstoreapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bookstore.bookstoreapi.model.Order;

public interface OrderRepository extends JpaRepository<Order,Long>{
}