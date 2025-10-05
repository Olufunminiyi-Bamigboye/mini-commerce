package com.wayup.mini_commerce.service;

import com.wayup.mini_commerce.event.DeliveryEvent;
import com.wayup.mini_commerce.event.OrderPlacedEvent;
import com.wayup.mini_commerce.event.StockCheckEvent;
import com.wayup.mini_commerce.model.Order;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

@Service
public class DeliveryService {
    private final ApplicationEventPublisher applicationEventPublisher;

    public DeliveryService(ApplicationEventPublisher applicationEventPublisher) {
        this.applicationEventPublisher = applicationEventPublisher;
    }

    @EventListener
    public void processDelivery(StockCheckEvent stockCheck) {
        Order order = stockCheck.getOrder();
        System.out.println("Processing delivery: " + order.getOrderId() + " for " + order.getCustomerName());
        simulateDeliveryProcess();
        System.out.println("Delivery processed for: " + order.getProductName());
        applicationEventPublisher.publishEvent(new DeliveryEvent(this, order));
    }

    private void simulateDeliveryProcess() {
        try{
            Thread.sleep(3000);
        }
        catch(InterruptedException e) {
            e.printStackTrace();
        }
    }
}
