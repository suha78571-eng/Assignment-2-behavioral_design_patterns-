package org.example.behavioral.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Entity
@Table(name = "orders")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Slf4j
public class Order {

    public static final String STATUS_PENDING = "PENDING";
    public static final String STATUS_PLACED = "PLACED";
    public static final String STATUS_REJECTED = "REJECTED";
    public static final String STATUS_CANCELLED = "CANCELLED";
    public static final String STATUS_SHIPPED = "SHIPPED";

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customerName;
    private String status;
    private double totalAmount;

    /** e.g. "CREDIT_CARD" or "PAYPAL" — selects the Strategy used at checkout. */
    private String paymentMethod;

    public void updateStatus(String newStatus) {
        this.status = newStatus;
        log.info("Order {} status updated to: {}", id, newStatus);
    }
}