import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ResourceUsageTrackerTest {

    @Test
    void trackResourceUsage_valid_usage_and_budget() {
        ResourceUsageTracker instance = new ResourceUsageTracker();
        boolean result = instance.trackResourceUsage(1, 0.1f, 0.01d);
        assertTrue(result);
    }

    @Test
    void trackResourceUsage_invalid_resource_id() {
        ResourceUsageTracker instance = new ResourceUsageTracker();
        boolean result = instance.trackResourceUsage(0, 0.1f, 0.01d);
        assertFalse(result);
    }

    @Test
    void trackResourceUsage_boundary_usage_hours_min() {
        ResourceUsageTracker instance = new ResourceUsageTracker();
        boolean result = instance.trackResourceUsage(1, 0.1f, 0.01d);
        assertTrue(result);
    }

    @Test
    void trackResourceUsage_invalid_negative_budget() {
        ResourceUsageTracker instance = new ResourceUsageTracker();
        boolean result = instance.trackResourceUsage(1, 0.1f, 0.0d);
        assertFalse(result);
    }
}