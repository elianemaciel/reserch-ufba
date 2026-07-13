import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalendarAvailabilityManagerTest {

    @Test
    void blockTimeSlot_valid_time_slot() {
        boolean result = calendarAvailabilityManager.blockTimeSlot(0, 1);
        assertEquals(true, result);
    }

    @Test
    void blockTimeSlot_boundary_valid_midnight_slot() {
        boolean result = calendarAvailabilityManager.blockTimeSlot(0, 1);
        assertEquals(true, result);
    }

    @Test
    void blockTimeSlot_invalid_same_start_end() {
        boolean result = calendarAvailabilityManager.blockTimeSlot(0, 0);
        assertEquals(false, result);
    }

    @Test
    void blockTimeSlot_invalid_reversed_time_slot() {
        boolean result = calendarAvailabilityManager.blockTimeSlot(1, 0);
        assertEquals(false, result);
    }

    @Test
    void blockTimeSlot_invalid_out_of_range_hour_1() {
        boolean result = calendarAvailabilityManager.blockTimeSlot(-1, 0);
        assertEquals(false, result);
    }

    @Test
    void blockTimeSlot_invalid_out_of_range_hour_2() {
        boolean result = calendarAvailabilityManager.blockTimeSlot(24, 23);
        assertEquals(false, result);
    }

    @Test
    void setAvailabilityStatus_valid_available_status() {
        boolean result = calendarAvailabilityManager.setAvailabilityStatus(true);
        assertEquals(true, result);
    }

    @Test
    void setAvailabilityStatus_valid_unavailable_status() {
        boolean result = calendarAvailabilityManager.setAvailabilityStatus(false);
        assertEquals(true, result);
    }

    @Test
    void editTimeSlot_valid_existing_slot_update() {
        boolean result = calendarAvailabilityManager.editTimeSlot(1, 0, 1);
        assertEquals(true, result);
    }

    @Test
    void editTimeSlot_boundary_edit_first_slot() {
        boolean result = calendarAvailabilityManager.editTimeSlot(1, 0, 1);
        assertEquals(true, result);
    }

    @Test
    void editTimeSlot_invalid_nonexistent_slot() {
        boolean result = calendarAvailabilityManager.editTimeSlot(0, 0, 1);
        assertEquals(false, result);
    }

    @Test
    void editTimeSlot_invalid_time_conflict() {
        boolean result = calendarAvailabilityManager.editTimeSlot(1, 0, 0);
        assertEquals(false, result);
    }

    @Test
    void editTimeSlot_invalid_out_of_range_hour_1() {
        boolean result = calendarAvailabilityManager.editTimeSlot(1, -1, -1);
        assertEquals(false, result);
    }

    @Test
    void editTimeSlot_invalid_out_of_range_hour_2() {
        boolean result = calendarAvailabilityManager.editTimeSlot(9999, 24, 24);
        assertEquals(false, result);
    }

    @Test
    void deleteTimeSlot_valid_existing_slot_delete() {
        boolean result = calendarAvailabilityManager.deleteTimeSlot(1);
        assertEquals(true, result);
    }

    @Test
    void deleteTimeSlot_boundary_delete_first_slot() {
        boolean result = calendarAvailabilityManager.deleteTimeSlot(1);
        assertEquals(true, result);
    }

    @Test
    void deleteTimeSlot_invalid_nonexistent_slot() {
        boolean result = calendarAvailabilityManager.deleteTimeSlot(0);
        assertEquals(false, result);
    }

    @Test
    void deleteTimeSlot_invalid_negative_slotId() {
        boolean result = calendarAvailabilityManager.deleteTimeSlot(-1);
        assertEquals(false, result);
    }
}