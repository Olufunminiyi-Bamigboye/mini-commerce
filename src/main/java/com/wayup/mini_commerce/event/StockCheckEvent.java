package com.wayup.mini_commerce.event;

import com.wayup.mini_commerce.model.Order;
import org.springframework.context.ApplicationEvent;

public class StockCheckEvent extends ApplicationEvent {
    private final Order order;

    public StockCheckEvent(Object source, Order order) {
        super(source);
        this.order = order;
    }

    public Order getOrder() {
        return order;
    }
}
