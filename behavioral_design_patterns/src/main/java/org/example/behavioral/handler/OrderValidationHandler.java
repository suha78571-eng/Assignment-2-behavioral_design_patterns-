package org.example.behavioral.handler;

import org.example.behavioral.entity.Order;

/**
 * Chain of Responsibility Pattern
 * -------------------------------
 * Each concrete handler decides whether it can (and should) validate part
 * of the order, and either raises a rejection or forwards the request to
 * the next handler in the chain. OrderService only ever talks to the head
 * of the chain -- it doesn't know how many handlers there are or in what
 * order they run, so handlers can be added, removed, or reordered without
 * touching the service.
 */
public abstract class OrderValidationHandler {
    protected OrderValidationHandler next;

    public OrderValidationHandler setNext(OrderValidationHandler next) {
        this.next = next;
        return next;
    }

    public void validate(Order order) {
        if (next != null) {
            next.validate(order);
        }
    }
}
