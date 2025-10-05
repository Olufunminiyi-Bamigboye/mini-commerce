package com.wayup.mini_commerce.service;

import com.wayup.mini_commerce.event.BillingProcessedEvent;
import com.wayup.mini_commerce.event.OrderPlacedEvent;
import com.wayup.mini_commerce.model.Order;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;
import java.util.Random;

@Service
public class BillingService {
    private final ApplicationEventPublisher applicationEventPublisher;

    public BillingService(ApplicationEventPublisher applicationEventPublisher) {
        this.applicationEventPublisher = applicationEventPublisher;
    }

    @EventListener
    public void processPayment(OrderPlacedEvent orderPlacedEvent) {
        Order order = orderPlacedEvent.getOrder();
        System.out.println("Bill processing order: " + order.getOrderId() + " for " + order.getCustomerName());
        simulateProcessingDelay();
//        simulateFailure();
        System.out.println("Payment successfully processed for " + order.getProductName());
        applicationEventPublisher.publishEvent(new BillingProcessedEvent(this, order));
    }

    public int simulateFailure() {
        Random random = new Random();
        int price = 2005 + random.nextInt(21);
        if (price < 2010) {
            System.out.println("Price is " + price);
            throw new RuntimeException("Simulated failure");
        }
        System.out.println("Price is " + price);
        return price;
    }

    private void simulateProcessingDelay() {
        try{
            Thread.sleep(3000);
        }
        catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
