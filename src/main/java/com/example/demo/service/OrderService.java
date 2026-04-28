package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Order;
import com.example.demo.repository.OrderRepository;
import jakarta.annotation.PostConstruct;

@Service
public class OrderService {
    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @PostConstruct
    public void init() {
        System.out.println("Dữ liệu đơn hàng đã được tải thành công!");
    }

    public List<Order> processHighValueOrders() {
        System.out.println("Xử lý các đơn hàng có giá trị cao");
        List<Order> highValueOrders = orderRepository.getAllOrders().stream()
                .filter(order -> order.getTotalAmount() > 500)
                .peek(order -> order.setStatus("COMPLETED"))
                .toList();
        return highValueOrders;
    }

    public double calculateTotalRevenue() {
        System.out.println("Tính toán doanh thu tổng cộng");
        List<Order> orders = orderRepository.getAllOrders();
        return orders.stream()
                .filter(order -> "COMPLETED".equals(order.getStatus()))
                .mapToDouble(Order::getTotalAmount)
                .sum();
    }
}
