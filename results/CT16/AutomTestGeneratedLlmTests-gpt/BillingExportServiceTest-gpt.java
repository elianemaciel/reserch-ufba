import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BillingExportServiceTest {

    @Test
    void exportTaskTimeLogsForBilling_valid_export_all_logs() {
        BillingExportService service = new BillingExportService();
        boolean result = service.exportTaskTimeLogsForBilling(1, false);
        assertTrue(result);
    }

    @Test
    void exportTaskTimeLogsForBilling_valid_export_approved_logs() {
        BillingExportService service = new BillingExportService();
        boolean result = service.exportTaskTimeLogsForBilling(1, true);
        assertTrue(result);
    }

    @Test
    void exportTaskTimeLogsForBilling_boundary_max_task_id() {
        BillingExportService service = new BillingExportService();
        boolean result = service.exportTaskTimeLogsForBilling(9999, false);
        assertTrue(result);
    }

    @Test
    void exportTaskTimeLogsForBilling_invalid_task_id_out_of_range() {
        BillingExportService service = new BillingExportService();
        boolean result = service.exportTaskTimeLogsForBilling(10000, false);
        assertFalse(result);
    }
}