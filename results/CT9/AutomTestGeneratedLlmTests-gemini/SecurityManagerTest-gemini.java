package com.example.security;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SecurityManagerTest {

    @Test
    public void testVerifyAccessAttempt_AccessAuthorized() {
        SecurityManager service = new SecurityManager();
        boolean result = service.verifyAccessAttempt(1, true);
        assertTrue(result);
    }

    @Test
    public void testVerifyAccessAttempt_UnauthorizedAccessBlocked() {
        SecurityManager service = new SecurityManager();
        boolean result = service.verifyAccessAttempt(5, false);
        assertFalse(result);
    }
}