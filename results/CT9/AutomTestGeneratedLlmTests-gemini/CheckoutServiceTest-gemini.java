package com.example.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CheckoutServiceTest {

    @Test
    public void testSavePaymentAndDeliveryInfo_ValidPaymentDelivery() {
        CheckoutService service = new CheckoutService();
        boolean result = service.savePaymentAndDeliveryInfo("1234567890123456", 123, "12345");
        assertTrue(result);
    }

    @Test
    public void testSavePaymentAndDeliveryInfo_InvalidCvvRange() {
        CheckoutService service = new CheckoutService();
        boolean result = service.savePaymentAndDeliveryInfo("1234567890123456", 99, "12345");
        assertFalse(result);
    }
}