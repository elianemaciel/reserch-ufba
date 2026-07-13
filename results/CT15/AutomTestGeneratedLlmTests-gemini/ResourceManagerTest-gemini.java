package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ResourceManagerTest {

    @Test
    public void testIsResourceAvailable_ValidAvailableResource() {
        ResourceManager resourceManager = new ResourceManager();
        boolean result = resourceManager.isResourceAvailable("R010000");
        assertTrue(result);
    }

    @Test
    public void testIsResourceAvailable_ValidUnavailableResource() {
        ResourceManager resourceManager = new ResourceManager();
        boolean result = resourceManager.isResourceAvailable("U010000");
        assertFalse(result);
    }

    @Test
    public void testIsResourceAvailable_InvalidResourceIdEmpty() {
        ResourceManager resourceManager = new ResourceManager();
        boolean result = resourceManager.isResourceAvailable("");
        assertFalse(result);
    }
}