package com.example.demo.repository;

import java.util.List;

import com.example.demo.entity.Order;

public interface OrderRepository {
    List<Order> getAllOrders();
}
