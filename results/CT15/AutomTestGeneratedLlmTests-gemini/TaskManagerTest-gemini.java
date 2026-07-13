package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TaskManagerTest {

    @Test
    public void testAssignResourceToTask_ValidAssignment() {
        TaskManager taskManager = new TaskManager();
        boolean result = taskManager.assignResourceToTask("R010000", 500);
        assertTrue(result);
    }

    @Test
    public void testAssignResourceToTask_InvalidTaskId() {
        TaskManager taskManager = new TaskManager();
        boolean result = taskManager.assignResourceToTask("R010000", -50);
        assertFalse(result);
    }
}