package org.example.behavioral.payment;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class PayPalPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        log.info("Paid ${} with PayPal.", amount);
    }
}
