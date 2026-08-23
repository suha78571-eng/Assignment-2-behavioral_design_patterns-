package org.example.behavioral.exception;

/** Raised by a handler in the validation chain when an order fails a check. */
public class OrderValidationException extends RuntimeException {
    public OrderValidationException(String message) {
        super(message);
    }
}
