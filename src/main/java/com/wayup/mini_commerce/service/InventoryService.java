package com.wayup.mini_commerce.service;

import com.wayup.mini_commerce.event.BillingProcessedEvent;
import com.wayup.mini_commerce.event.StockCheckEvent;
import com.wayup.mini_commerce.model.Order;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

@Service
public class InventoryService {
    private final ApplicationEventPublisher applicationEventPublisher;

    public InventoryService(ApplicationEventPublisher applicationEventPublisher) {
        this.applicationEventPublisher = applicationEventPublisher;
    }

    @EventListener
    public void stockCheck(BillingProcessedEvent billingEvent) {
        Order order = billingEvent.getOrder();
        simulateStockCheckDelay();
        System.out.println("Stock check completed & updated");
        applicationEventPublisher.publishEvent(new StockCheckEvent(this, order));
    }

    private void simulateStockCheckDelay() {
        try{
            Thread.sleep(2000);
        }
        catch(InterruptedException e) {
            e.printStackTrace();
        }
    }
}
