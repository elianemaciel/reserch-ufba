package com.timetracker;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TimeTrackerTest {

    @Test
    public void testLogTime_ValidTimeLogging() {
        TimeTracker timeTracker = new TimeTracker();
        boolean result = timeTracker.logTime("TASK-101", 8.0);
        assertTrue(result);
    }

    @Test
    public void testLogTime_InvalidNegativeHours() {
        TimeTracker timeTracker = new TimeTracker();
        boolean result = timeTracker.logTime("TASK-101", -5.0);
        assertFalse(result);
    }

    @Test
    public void testLogTime_InvalidExcessiveHours() {
        TimeTracker timeTracker = new TimeTracker();
        boolean result = timeTracker.logTime("TASK-101", 25.0);
        assertFalse(result);
    }

    @Test
    public void testLogTime_InvalidEmptyTaskId() {
        TimeTracker timeTracker = new TimeTracker();
        boolean result = timeTracker.logTime("", 5.0);
        assertFalse(result);
    }

    @Test
    public void testGetTotalLoggedTime_ValidExistingTask() {
        TimeTracker timeTracker = new TimeTracker();
        double result = timeTracker.getTotalLoggedTime("TASK-101");
        assertEquals(15.5, result, 0.001);
    }

    @Test
    public void testGetTotalLoggedTime_InvalidNonexistentTask() {
        TimeTracker timeTracker = new TimeTracker();
        double result = timeTracker.getTotalLoggedTime("TASK-999");
        assertEquals(0.0, result, 0.001);
    }

    @Test
    public void testExportBillingLogs_ValidExportFormatPdf() {
        TimeTracker timeTracker = new TimeTracker();
        boolean result = timeTracker.exportBillingLogs("TASK-101", "PDF");
        assertTrue(result);
    }

    @Test
    public void testExportBillingLogs_ValidExportFormatCsv() {
        TimeTracker timeTracker = new TimeTracker();
        boolean result = timeTracker.exportBillingLogs("TASK-101", "CSV");
        assertTrue(result);
    }

    @Test
    public void testExportBillingLogs_InvalidExportFormat() {
        TimeTracker timeTracker = new TimeTracker();
        boolean result = timeTracker.exportBillingLogs("TASK-101", "TXT");
        assertFalse(result);
    }
}