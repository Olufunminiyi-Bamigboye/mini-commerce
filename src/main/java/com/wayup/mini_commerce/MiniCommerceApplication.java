package com.wayup.mini_commerce;

import com.wayup.mini_commerce.service.OrderService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MiniCommerceApplication implements CommandLineRunner {
	private final OrderService orderService;

	public MiniCommerceApplication(OrderService orderService) {
		this.orderService = orderService;
	}

	public static void main(String[] args) {
		SpringApplication.run(MiniCommerceApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		orderService.placeOrder("Order12345", "John Doe", "Laptop", 2);
	}
}
