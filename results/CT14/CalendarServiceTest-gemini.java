package com.calendar;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalendarServiceTest {

    @Test
    public void testBlockTimeSlot_ValidTimeSlot() {
        CalendarService service = new CalendarService();
        boolean result = service.blockTimeSlot("user123", 9, 10);
        assertTrue(result);
    }

    @Test
    public void testBlockTimeSlot_InvalidStartHourNegative() {
        CalendarService service = new CalendarService();
        boolean result = service.blockTimeSlot("user123", -3, 10);
        assertFalse(result);
    }

    @Test
    public void testBlockTimeSlot_InvalidEndHourTooHigh() {
        CalendarService service = new CalendarService();
        boolean result = service.blockTimeSlot("user123", 9, 25);
        assertFalse(result);
    }

    @Test
    public void testSetAvailability_ValidAvailable() {
        CalendarService service = new CalendarService();
        boolean result = service.setAvailability("slot123", true);
        assertTrue(result);
    }

    @Test
    public void testSetAvailability_ValidUnavailable() {
        CalendarService service = new CalendarService();
        boolean result = service.setAvailability("slot123", false);
        assertTrue(result);
    }

    @Test
    public void testSetAvailability_InvalidEmptySlotId() {
        CalendarService service = new CalendarService();
        boolean result = service.setAvailability("", true);
        assertFalse(result);
    }

    @Test
    public void testDeleteTimeSlot_ValidDelete() {
        CalendarService service = new CalendarService();
        boolean result = service.deleteTimeSlot("slot123");
        assertTrue(result);
    }

    @Test
    public void testDeleteTimeSlot_InvalidDeleteNonExistent() {
        CalendarService service = new CalendarService();
        boolean result = service.deleteTimeSlot("");
        assertFalse(result);
    }
}