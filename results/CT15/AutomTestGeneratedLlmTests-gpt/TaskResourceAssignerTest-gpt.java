import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TaskResourceAssignerTest {

    @Test
    void assignResourcesToTask_valid_task_and_resources() {
        TaskResourceAssigner instance = new TaskResourceAssigner();
        boolean result = instance.assignResourcesToTask(1, "1,2,3");
        assertTrue(result);
    }

    @Test
    void assignResourcesToTask_invalid_task_id() {
        TaskResourceAssigner instance = new TaskResourceAssigner();
        boolean result = instance.assignResourcesToTask(0, "1,2,3");
        assertFalse(result);
    }

    @Test
    void assignResourcesToTask_invalid_empty_resource_ids() {
        TaskResourceAssigner instance = new TaskResourceAssigner();
        boolean result = instance.assignResourcesToTask(1, "");
        assertFalse(result);
    }

    @Test
    void assignResourcesToTask_boundary_task_id_min() {
        TaskResourceAssigner instance = new TaskResourceAssigner();
        boolean result = instance.assignResourcesToTask(1, "9");
        assertTrue(result);
    }
}