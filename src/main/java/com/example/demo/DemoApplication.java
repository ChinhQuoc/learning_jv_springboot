package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.example.demo.entity.Order;
import com.example.demo.service.OrderService;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(DemoApplication.class, args);
		OrderService orderService = context.getBean(OrderService.class);

		// Xử lý các đơn hàng có giá trị cao
		System.out.println("\n=== Các đơn hàng có giá trị cao ===");
		for (Order order : orderService.processHighValueOrders()) {
			System.out.println("- ID: " + order.getId() + ", Khách hàng: " + order.getCustomerName()
					+ ", Số tiền: $" + order.getTotalAmount() + ", Trạng thái: " + order.getStatus());
		}

		// Tính tổng doanh thu
		System.out.println("\n=== Tính toán doanh thu ===");
		double totalRevenue = orderService.calculateTotalRevenue();
		System.out.println("Doanh thu tổng cộng: $" + totalRevenue);
	}

}
