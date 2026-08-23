package org.example.behavioral.notification;

/**
 * Observer Pattern
 * ----------------
 * Lets any number of notification channels react to an order status
 * change without NotificationService (the subject) knowing anything about
 * how each channel actually delivers its message.
 */
public interface Observer {
    void update(String message);
}
