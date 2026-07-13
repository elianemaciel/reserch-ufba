package com.financial;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SecureFinancialStoreTest {

    @Test
    public void testIsValidPin_ValidPin() {
        SecureFinancialStore store = new SecureFinancialStore();
        boolean result = store.isValidPin(1234);
        assertTrue(result);
    }

    @Test
    public void testIsValidPin_InvalidPinTooLow() {
        SecureFinancialStore store = new SecureFinancialStore();
        boolean result = store.isValidPin(500);
        assertFalse(result);
    }

    @Test
    public void testIsValidPin_InvalidPinTooHigh() {
        SecureFinancialStore store = new SecureFinancialStore();
        boolean result = store.isValidPin(12345);
        assertFalse(result);
    }

    @Test
    public void testMaskCreditCard_Valid16DigitCard() {
        SecureFinancialStore store = new SecureFinancialStore();
        String result = store.maskCreditCard("1234567812345678");
        assertEquals("************5678", result);
    }

    @Test
    public void testMaskCreditCard_InvalidShortCard() {
        SecureFinancialStore store = new SecureFinancialStore();
        String result = store.maskCreditCard("12345");
        assertEquals("Invalid Card", result);
    }
}