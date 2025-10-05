package com.wayup.mini_commerce.service;

import com.wayup.mini_commerce.event.OrderPlacedEvent;
import com.wayup.mini_commerce.model.Order;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    private final ApplicationEventPublisher applicationEventPublisher;

    public OrderService(ApplicationEventPublisher applicationEventPublisher) {
        this.applicationEventPublisher = applicationEventPublisher;
    }

    public void placeOrder(String orderId, String customerName, String productName, int quantity) {
        Order customerOrder = new Order(orderId, customerName, productName, quantity);

        System.out.println("Order Placed: " + customerOrder.getOrderId() + " for " + customerOrder.getCustomerName());
        applicationEventPublisher.publishEvent(new OrderPlacedEvent(this, customerOrder));
    }
}
