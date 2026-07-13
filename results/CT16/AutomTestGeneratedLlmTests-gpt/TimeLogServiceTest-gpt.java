import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TimeLogServiceTest {

    @Test
    void getTaskTimeLog_existing_task_with_logs() {
        TimeLogService service = new TimeLogService();
        String result = service.getTaskTimeLog(1);
        assertEquals("[time log entries found]", result);
    }

    @Test
    void getTaskTimeLog_boundary_first_task_id() {
        TimeLogService service = new TimeLogService();
        String result = service.getTaskTimeLog(1);
        assertEquals("[time log entries found]", result);
    }

    @Test
    void getTaskTimeLog_invalid_task_id_zero() {
        TimeLogService service = new TimeLogService();
        String result = service.getTaskTimeLog(0);
        assertEquals("[no time log found]", result);
    }

    @Test
    void getTaskTimeLog_invalid_task_id_negative() {
        TimeLogService service = new TimeLogService();
        String result = service.getTaskTimeLog(-1);
        assertEquals("[no time log found]", result);
    }
}