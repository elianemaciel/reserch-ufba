import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class TaskResourceAssignerTest {

    @Test
    void testAssignResourceToTask_validTaskAndResource_case1() {
        TaskResourceAssigner assigner = new TaskResourceAssigner();
        boolean result = assigner.assignResourceToTask(1, 1);
        assertTrue(result);
    }

    @Test
    void testAssignResourceToTask_validTaskAndResource_case2() {
        TaskResourceAssigner assigner = new TaskResourceAssigner();
        boolean result = assigner.assignResourceToTask(500, 500);
        assertTrue(result);
    }

    @Test
    void testAssignResourceToTask_validTaskAndResource_case3() {
        TaskResourceAssigner assigner = new TaskResourceAssigner();
        boolean result = assigner.assignResourceToTask(1000, 1000);
        assertTrue(result);
    }

    @Test
    void testAssignResourceToTask_invalidTaskIdZero_case1() {
        TaskResourceAssigner assigner = new TaskResourceAssigner();
        boolean result = assigner.assignResourceToTask(0, 500);
        assertFalse(result);
    }

    @Test
    void testAssignResourceToTask_invalidTaskIdNegative_case1() {
        TaskResourceAssigner assigner = new TaskResourceAssigner();
        boolean result = assigner.assignResourceToTask(-1, 500);
        assertFalse(result);
    }

    @Test
    void testAssignResourceToTask_invalidTaskIdNegative_case2() {
        TaskResourceAssigner assigner = new TaskResourceAssigner();
        boolean result = assigner.assignResourceToTask(-250, 500);
        assertFalse(result);
    }

    @Test
    void testAssignResourceToTask_invalidTaskIdNegative_case3() {
        TaskResourceAssigner assigner = new TaskResourceAssigner();
        boolean result = assigner.assignResourceToTask(-500, 500);
        assertFalse(result);
    }

    @Test
    void testAssignResourceToTask_invalidResourceIdZero_case1() {
        TaskResourceAssigner assigner = new TaskResourceAssigner();
        boolean result = assigner.assignResourceToTask(500, 0);
        assertFalse(result);
    }

    @Test
    void testAssignResourceToTask_invalidResourceIdNegative_case1() {
        TaskResourceAssigner assigner = new TaskResourceAssigner();
        boolean result = assigner.assignResourceToTask(500, -1);
        assertFalse(result);
    }

    @Test
    void testAssignResourceToTask_invalidResourceIdNegative_case2() {
        TaskResourceAssigner assigner = new TaskResourceAssigner();
        boolean result = assigner.assignResourceToTask(500, -250);
        assertFalse(result);
    }

    @Test
    void testAssignResourceToTask_invalidResourceIdNegative_case3() {
        TaskResourceAssigner assigner = new TaskResourceAssigner();
        boolean result = assigner.assignResourceToTask(500, -500);
        assertFalse(result);
    }

    @Test
    void testAssignResourceToTask_boundaryTaskAndResourceMin_case1() {
        TaskResourceAssigner assigner = new TaskResourceAssigner();
        boolean result = assigner.assignResourceToTask(1, 1);
        assertTrue(result);
    }

    @Test
    void testAssignResourceToTask_boundaryTaskAndResourceMax_case1() {
        TaskResourceAssigner assigner = new TaskResourceAssigner();
        boolean result = assigner.assignResourceToTask(1000, 1000);
        assertTrue(result);
    }

    @Test
    void testGetAssignedResources_validTaskWithAssignedResources_case1() {
        TaskResourceAssigner assigner = new TaskResourceAssigner();
        String result = assigner.getAssignedResources(1);
        assertNotNull(result);
        assertEquals(30, result.length());
    }

    @Test
    void testGetAssignedResources_validTaskWithAssignedResources_case2() {
        TaskResourceAssigner assigner = new TaskResourceAssigner();
        String result = assigner.getAssignedResources(500);
        assertNotNull(result);
        assertEquals(30, result.length());
    }

    @Test
    void testGetAssignedResources_validTaskWithAssignedResources_case3() {
        TaskResourceAssigner assigner = new TaskResourceAssigner();
        String result = assigner.getAssignedResources(999);
        assertNotNull(result);
        assertEquals(30, result.length());
    }

    @Test
    void testGetAssignedResources_invalidTaskIdZero_case1() {
        TaskResourceAssigner assigner = new TaskResourceAssigner();
        String result = assigner.getAssignedResources(0);
        assertNull(result);
    }

    @Test
    void testGetAssignedResources_invalidTaskIdNegative_case1() {
        TaskResourceAssigner assigner = new TaskResourceAssigner();
        String result = assigner.getAssignedResources(-1);
        assertNull(result);
    }

    @Test
    void testGetAssignedResources_invalidTaskIdNegative_case2() {
        TaskResourceAssigner assigner = new TaskResourceAssigner();
        String result = assigner.getAssignedResources(-250);
        assertNull(result);
    }

    @Test
    void testGetAssignedResources_invalidTaskIdNegative_case3() {
        TaskResourceAssigner assigner = new TaskResourceAssigner();
        String result = assigner.getAssignedResources(-500);
        assertNull(result);
    }

    @Test
    void testGetAssignedResources_boundaryTaskIdMin_case1() {
        TaskResourceAssigner assigner = new TaskResourceAssigner();
        String result = assigner.getAssignedResources(1);
        assertNotNull(result);
        assertEquals(30, result.length());
    }

    @Test
    void testGetAssignedResources_boundaryTaskIdMax_case1() {
        TaskResourceAssigner assigner = new TaskResourceAssigner();
        String result = assigner.getAssignedResources(1000);
        assertNotNull(result);
        assertEquals(30, result.length());
    }
}