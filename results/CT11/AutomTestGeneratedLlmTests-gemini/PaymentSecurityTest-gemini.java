package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class PaymentSecurityTest {

    @Test
    public void testProcessSecurePayment_ValidSecureToken() {
        PaymentSecurity paymentSecurity = new PaymentSecurity();
        boolean result = paymentSecurity.processSecurePayment("SECURETOKEN123", 100.0);
        assertTrue(result);
    }

    @Test
    public void testProcessSecurePayment_InvalidEmptyToken() {
        PaymentSecurity paymentSecurity = new PaymentSecurity();
        boolean result = paymentSecurity.processSecurePayment("", 100.0);
        assertFalse(result);
    }
}