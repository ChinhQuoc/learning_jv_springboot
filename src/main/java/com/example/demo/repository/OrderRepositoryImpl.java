package com.example.demo.repository;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.example.demo.entity.Order;

@Repository
public class OrderRepositoryImpl implements OrderRepository {
    @Override
    public List<Order> getAllOrders() {
        // Giả lập dữ liệu
        return Arrays.asList(
                new Order("1", "An", 600, "PENDING"),
                new Order("2", "Binh", 300, "PENDING"),
                new Order("3", "Chi", 1200, "PENDING"));
    }
}
