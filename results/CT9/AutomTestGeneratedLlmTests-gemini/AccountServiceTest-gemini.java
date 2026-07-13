package com.example.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AccountServiceTest {

    @Test
    public void testCreateAccount_ValidAccountInfo() {
        AccountService service = new AccountService();
        boolean result = service.createAccount("test@example.com", "password123");
        assertTrue(result);
    }

    @Test
    public void testCreateAccount_InvalidPasswordTooShort() {
        AccountService service = new AccountService();
        boolean result = service.createAccount("test@example.com", "123");
        assertFalse(result);
    }
}