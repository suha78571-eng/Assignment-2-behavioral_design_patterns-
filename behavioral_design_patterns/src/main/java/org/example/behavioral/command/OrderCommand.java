package org.example.behavioral.command;

/**
 * Command Pattern
 * ---------------
 * Encapsulates an order action as an object. OrderService triggers
 * commands without knowing the details of what "placing" (or, with a
 * future CancelOrderCommand, "cancelling") actually involves -- that
 * logic lives entirely inside the command itself.
 */
public interface OrderCommand {
    void execute();
}
