package org.example.behavioral.command;

import lombok.extern.slf4j.Slf4j;
import org.example.behavioral.entity.Order;

@Slf4j
public class PlaceOrderCommand implements OrderCommand {
    private final Order order;

    public PlaceOrderCommand(Order order) {
        this.order = order;
    }

    @Override
    public void execute() {
        order.updateStatus(Order.STATUS_PLACED);
        log.info("Order placed successfully: {}", order.getId());
    }
}
