package com.delivery;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DeliveryInstructionManagerTest {

    @Test
    public void testSaveDeliveryInstructions_ValidDeliveryInstructions() {
        DeliveryInstructionManager manager = new DeliveryInstructionManager();
        boolean result = manager.saveDeliveryInstructions(123, "Gate code 4321, leave at door");
        assertTrue(result);
    }

    @Test
    public void testSaveDeliveryInstructions_InvalidNegativeOrderId() {
        DeliveryInstructionManager manager = new DeliveryInstructionManager();
        boolean result = manager.saveDeliveryInstructions(-5, "Leave on front porch");
        assertFalse(result);
    }

    @Test
    public void testSaveDeliveryInstructions_ValidEmptyInstructions() {
        DeliveryInstructionManager manager = new DeliveryInstructionManager();
        boolean result = manager.saveDeliveryInstructions(123, "");
        assertTrue(result);
    }

    @Test
    public void testGetDeliveryInstructions_InstructionsExist() {
        DeliveryInstructionManager manager = new DeliveryInstructionManager();
        String result = manager.getDeliveryInstructions(123);
        assertEquals("Ring bell and leave on red chair.", result);
    }

    @Test
    public void testGetDeliveryInstructions_InstructionsDoNotExist() {
        DeliveryInstructionManager manager = new DeliveryInstructionManager();
        String result = manager.getDeliveryInstructions(150000);
        assertEquals("", result);
    }

    @Test
    public void testGetDeliveryInstructions_InvalidOrderIdForRetrieval() {
        DeliveryInstructionManager manager = new DeliveryInstructionManager();
        String result = manager.getDeliveryInstructions(-5);
        assertEquals("", result);
    }
}