package org.example.behavioral.command;

import org.example.behavioral.entity.Order;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PlaceOrderCommandTest {

    @Test
    void executeSetsStatusToPlaced() {
        Order order = new Order();
        order.setId(1L);
        order.setCustomerName("Bob");
        order.setStatus(Order.STATUS_PENDING);

        OrderCommand command = new PlaceOrderCommand(order);
        command.execute();

        assertEquals(Order.STATUS_PLACED, order.getStatus());
    }
}
