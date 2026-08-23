package org.example.behavioral.payment;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PaymentStrategyFactoryTest {

    @Test
    void returnsCreditCardStrategyForCreditCard() {
        PaymentStrategy strategy = PaymentStrategyFactory.get("CREDIT_CARD");
        assertInstanceOf(CreditCardPayment.class, strategy);
    }

    @Test
    void returnsPayPalStrategyForPaypalCaseInsensitive() {
        PaymentStrategy strategy = PaymentStrategyFactory.get("paypal");
        assertInstanceOf(PayPalPayment.class, strategy);
    }

    @Test
    void throwsForUnsupportedMethod() {
        assertThrows(IllegalArgumentException.class, () -> PaymentStrategyFactory.get("BITCOIN"));
    }

    @Test
    void throwsForNullMethod() {
        assertThrows(IllegalArgumentException.class, () -> PaymentStrategyFactory.get(null));
    }

    @Test
    void isSupportedReflectsRegisteredMethods() {
        assertTrue(PaymentStrategyFactory.isSupported("CREDIT_CARD"));
        assertTrue(PaymentStrategyFactory.isSupported("paypal"));
        assertFalse(PaymentStrategyFactory.isSupported("BITCOIN"));
        assertFalse(PaymentStrategyFactory.isSupported(null));
    }
}
