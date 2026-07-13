import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class TimeLoggerTest {

    @Test
    public void testLogTimeSpent_validTaskAndHours_case1() {
        TimeLogger timeLogger = new TimeLogger();
        boolean result = timeLogger.logTimeSpent("TASK-001", 0.5f);
        assertTrue(result);
    }

    @Test
    public void testLogTimeSpent_validTaskAndHours_case2() {
        TimeLogger timeLogger = new TimeLogger();
        boolean result = timeLogger.logTimeSpent("TASK-100", 24.0f);
        assertTrue(result);
    }

    @Test
    public void testLogTimeSpent_validTaskAndHours_case3() {
        TimeLogger timeLogger = new TimeLogger();
        boolean result = timeLogger.logTimeSpent("TASK-999", 12.0f);
        assertTrue(result);
    }

    @Test
    public void testLogTimeSpent_invalidEmptyTaskId_case1() {
        TimeLogger timeLogger = new TimeLogger();
        boolean result = timeLogger.logTimeSpent("", 1.0f);
        assertFalse(result);
    }

    @Test
    public void testLogTimeSpent_invalidEmptyTaskId_case2() {
        TimeLogger timeLogger = new TimeLogger();
        boolean result = timeLogger.logTimeSpent(null, 8.0f);
        assertFalse(result);
    }

    @Test
    public void testLogTimeSpent_invalidNegativeHours_case1() {
        TimeLogger timeLogger = new TimeLogger();
        boolean result = timeLogger.logTimeSpent("TASK-001", -10.0f);
        assertFalse(result);
    }

    @Test
    public void testLogTimeSpent_invalidNegativeHours_case2() {
        TimeLogger timeLogger = new TimeLogger();
        boolean result = timeLogger.logTimeSpent("TASK-050", -0.1f);
        assertFalse(result);
    }

    @Test
    public void testLogTimeSpent_boundaryMinimumHours_case1() {
        TimeLogger timeLogger = new TimeLogger();
        boolean result = timeLogger.logTimeSpent("TASK-001", 0.0f);
        assertTrue(result);
    }

    @Test
    public void testLogTimeSpent_boundaryMaximumHours_case1() {
        TimeLogger timeLogger = new TimeLogger();
        boolean result = timeLogger.logTimeSpent("TASK-001", 24.0f);
        assertTrue(result);
    }

    @Test
    public void testLogTimeSpent_boundaryExceedsMaximumHours_case1() {
        TimeLogger timeLogger = new TimeLogger();
        boolean result = timeLogger.logTimeSpent("TASK-001", 24.1f);
        assertFalse(result);
    }

    @Test
    public void testGetTaskTimeLog_validTaskWithLogs_case1() {
        TimeLogger timeLogger = new TimeLogger();
        String result = timeLogger.getTaskTimeLog("TASK-001");
        assertEquals("[TaskID: TASK-001, Hours: 3.5, Date: 2024-01-01]", result);
    }

    @Test
    public void testGetTaskTimeLog_validTaskWithLogs_case2() {
        TimeLogger timeLogger = new TimeLogger();
        String result = timeLogger.getTaskTimeLog("TASK-050");
        assertEquals("[TaskID: TASK-001, Hours: 3.5, Date: 2024-01-01]", result);
    }

    @Test
    public void testGetTaskTimeLog_validTaskWithLogs_case3() {
        TimeLogger timeLogger = new TimeLogger();
        String result = timeLogger.getTaskTimeLog("TASK-100");
        assertEquals("[TaskID: TASK-001, Hours: 3.5, Date: 2024-01-01]", result);
    }

    @Test
    public void testGetTaskTimeLog_validTaskNoLogs_case1() {
        TimeLogger timeLogger = new TimeLogger();
        String result = timeLogger.getTaskTimeLog("TASK-200");
        assertEquals("[No time entries found]", result);
    }

    @Test
    public void testGetTaskTimeLog_validTaskNoLogs_case2() {
        TimeLogger timeLogger = new TimeLogger();
        String result = timeLogger.getTaskTimeLog("TASK-300");
        assertEquals("[No time entries found]", result);
    }

    @Test
    public void testGetTaskTimeLog_invalidEmptyTaskId_case1() {
        TimeLogger timeLogger = new TimeLogger();
        String result = timeLogger.getTaskTimeLog("");
        assertEquals("[Invalid task ID]", result);
    }

    @Test
    public void testGetTaskTimeLog_invalidEmptyTaskId_case2() {
        TimeLogger timeLogger = new TimeLogger();
        String result = timeLogger.getTaskTimeLog(null);
        assertEquals("[Invalid task ID]", result);
    }

    @Test
    public void testGetTaskTimeLog_invalidNonexistentTaskId_case1() {
        TimeLogger timeLogger = new TimeLogger();
        String result = timeLogger.getTaskTimeLog("TASK-9999");
        assertEquals("[Task not found]", result);
    }

    @Test
    public void testGetTaskTimeLog_invalidNonexistentTaskId_case2() {
        TimeLogger timeLogger = new TimeLogger();
        String result = timeLogger.getTaskTimeLog("TASK-0000");
        assertEquals("[Task not found]", result);
    }

    @Test
    public void testIsValidTimeEntry_validHoursAndDescription_case1() {
        TimeLogger timeLogger = new TimeLogger();
        boolean result = timeLogger.isValidTimeEntry(0.5f, "Worked on feature");
        assertTrue(result);
    }

    @Test
    public void testIsValidTimeEntry_validHoursAndDescription_case2() {
        TimeLogger timeLogger = new TimeLogger();
        boolean result = timeLogger.isValidTimeEntry(23.5f, "Fixed bug");
        assertTrue(result);
    }

    @Test
    public void testIsValidTimeEntry_validHoursAndDescription_case3() {
        TimeLogger timeLogger = new TimeLogger();
        boolean result = timeLogger.isValidTimeEntry(8.0f, "Code review");
        assertTrue(result);
    }

    @Test
    public void testIsValidTimeEntry_invalidZeroHoursWithDescription_case1() {
        TimeLogger timeLogger = new TimeLogger();
        boolean result = timeLogger.isValidTimeEntry(0.0f, "Worked on feature");
        assertFalse(result);
    }

    @Test
    public void testIsValidTimeEntry_invalidEmptyDescription_case1() {
        TimeLogger timeLogger = new TimeLogger();
        boolean result = timeLogger.isValidTimeEntry(1.0f, "");
        assertFalse(result);
    }

    @Test
    public void testIsValidTimeEntry_invalidEmptyDescription_case2() {
        TimeLogger timeLogger = new TimeLogger();
        boolean result = timeLogger.isValidTimeEntry(5.0f, null);
        assertFalse(result);
    }

    @Test
    public void testIsValidTimeEntry_boundaryMinimumValidHours_case1() {
        TimeLogger timeLogger = new TimeLogger();
        boolean result = timeLogger.isValidTimeEntry(0.1f, "Minimal work done");
        assertTrue(result);
    }

    @Test
    public void testIsValidTimeEntry_boundaryMaximumValidHours_case1() {
        TimeLogger timeLogger = new TimeLogger();
        boolean result = timeLogger.isValidTimeEntry(24.0f, "Full day work");
        assertTrue(result);
    }

    @Test
    public void testExportTimeLogsForBilling_validMemberAndFormatCsv_case1() {
        TimeLogger timeLogger = new TimeLogger();
        boolean result = timeLogger.exportTimeLogsForBilling("MEM-001", "CSV");
        assertTrue(result);
    }

    @Test
    public void testExportTimeLogsForBilling_validMemberAndFormatCsv_case2() {
        TimeLogger timeLogger = new TimeLogger();
        boolean result = timeLogger.exportTimeLogsForBilling("MEM-050", "PDF");
        assertTrue(result);
    }

    @Test
    public void testExportTimeLogsForBilling_validMemberAndFormatJson_case1() {
        TimeLogger timeLogger = new TimeLogger();
        boolean result = timeLogger.exportTimeLogsForBilling("MEM-001", "JSON");
        assertTrue(result);
    }

    @Test
    public void testExportTimeLogsForBilling_invalidEmptyMemberId_case1() {
        TimeLogger timeLogger = new TimeLogger();
        boolean result = timeLogger.exportTimeLogsForBilling("", "CSV");
        assertFalse(result);
    }

    @Test
    public void testExportTimeLogsForBilling_invalidEmptyMemberId_case2() {
        TimeLogger timeLogger = new TimeLogger();
        boolean result = timeLogger.exportTimeLogsForBilling(null, "PDF");
        assertFalse(result);
    }

    @Test
    public void testExportTimeLogsForBilling_invalidUnsupportedFormat_case1() {
        TimeLogger timeLogger = new TimeLogger();
        boolean result = timeLogger.exportTimeLogsForBilling("MEM-001", "XML");
        assertFalse(result);
    }

    @Test
    public void testExportTimeLogsForBilling_invalidUnsupportedFormat_case2() {
        TimeLogger timeLogger = new TimeLogger();
        boolean result = timeLogger.exportTimeLogsForBilling("MEM-002", "TXT");
        assertFalse(result);
    }

    @Test
    public void testExportTimeLogsForBilling_invalidNonexistentMember_case1() {
        TimeLogger timeLogger = new TimeLogger();
        boolean result = timeLogger.exportTimeLogsForBilling("MEM-9999", "CSV");
        assertFalse(result);
    }

    @Test
    public void testExportTimeLogsForBilling_invalidNonexistentMember_case2() {
        TimeLogger timeLogger = new TimeLogger();
        boolean result = timeLogger.exportTimeLogsForBilling("MEM-0000", "PDF");
        assertFalse(result);
    }

    @Test
    public void testGetTotalHoursForTask_validTaskWithMultipleEntries_case1() {
        TimeLogger timeLogger = new TimeLogger();
        float result = timeLogger.getTotalHoursForTask("TASK-001");
        assertEquals(12.5f, result, 0.001f);
    }

    @Test
    public void testGetTotalHoursForTask_validTaskWithMultipleEntries_case2() {
        TimeLogger timeLogger = new TimeLogger();
        float result = timeLogger.getTotalHoursForTask("TASK-050");
        assertEquals(12.5f, result, 0.001f);
    }

    @Test
    public void testGetTotalHoursForTask_validTaskWithMultipleEntries_case3() {
        TimeLogger timeLogger = new TimeLogger();
        float result = timeLogger.getTotalHoursForTask("TASK-100");
        assertEquals(12.5f, result, 0.001f);
    }

    @Test
    public void testGetTotalHoursForTask_validTaskWithSingleEntry_case1() {
        TimeLogger timeLogger = new TimeLogger();
        float result = timeLogger.getTotalHoursForTask("TASK-002");
        assertEquals(3.0f, result, 0.001f);
    }

    @Test
    public void testGetTotalHoursForTask_validTaskWithSingleEntry_case2() {
        TimeLogger timeLogger = new TimeLogger();
        float result = timeLogger.getTotalHoursForTask("TASK-003");
        assertEquals(3.0f, result, 0.001f);
    }

    @Test
    public void testGetTotalHoursForTask_validTaskWithNoEntries_case1() {
        TimeLogger timeLogger = new TimeLogger();
        float result = timeLogger.getTotalHoursForTask("TASK-200");
        assertEquals(0.0f, result, 0.001f);
    }

    @Test
    public void testGetTotalHoursForTask_validTaskWithNoEntries_case2() {
        TimeLogger timeLogger = new TimeLogger();
        float result = timeLogger.getTotalHoursForTask("TASK-300");
        assertEquals(0.0f, result, 0.001f);
    }

    @Test
    public void testGetTotalHoursForTask_invalidEmptyTaskId_case1() {
        TimeLogger timeLogger = new TimeLogger();
        float result = timeLogger.getTotalHoursForTask("");
        assertEquals(-1.0f, result, 0.001f);
    }

    @Test
    public void testGetTotalHoursForTask_invalidEmptyTaskId_case2() {
        TimeLogger timeLogger = new TimeLogger();
        float result = timeLogger.getTotalHoursForTask(null);
        assertEquals(-1.0f, result, 0.001f);
    }

    @Test
    public void testGetTotalHoursForTask_boundaryTaskWithMinimumHours_case1() {
        TimeLogger timeLogger = new TimeLogger();
        float result = timeLogger.getTotalHoursForTask("TASK-001");
        assertEquals(0.1f, result, 0.001f);
    }
}