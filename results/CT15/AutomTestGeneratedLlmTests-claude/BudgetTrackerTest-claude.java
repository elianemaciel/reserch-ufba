import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class BudgetTrackerTest {

    @Test
    void testTrackResourceUsage_validResourceAndHours_case1() {
        BudgetTracker tracker = new BudgetTracker();
        boolean result = tracker.trackResourceUsage(1, 0.1f);
        assertTrue(result);
    }

    @Test
    void testTrackResourceUsage_validResourceAndHours_case2() {
        BudgetTracker tracker = new BudgetTracker();
        boolean result = tracker.trackResourceUsage(500, 100.0f);
        assertTrue(result);
    }

    @Test
    void testTrackResourceUsage_validResourceAndHours_case3() {
        BudgetTracker tracker = new BudgetTracker();
        boolean result = tracker.trackResourceUsage(1000, 200.0f);
        assertTrue(result);
    }

    @Test
    void testTrackResourceUsage_invalidResourceIdZero_case1() {
        BudgetTracker tracker = new BudgetTracker();
        boolean result = tracker.trackResourceUsage(0, 100.0f);
        assertFalse(result);
    }

    @Test
    void testTrackResourceUsage_invalidResourceIdNegative_case1() {
        BudgetTracker tracker = new BudgetTracker();
        boolean result = tracker.trackResourceUsage(-1, 100.0f);
        assertFalse(result);
    }

    @Test
    void testTrackResourceUsage_invalidResourceIdNegative_case2() {
        BudgetTracker tracker = new BudgetTracker();
        boolean result = tracker.trackResourceUsage(-250, 100.0f);
        assertFalse(result);
    }

    @Test
    void testTrackResourceUsage_invalidResourceIdNegative_case3() {
        BudgetTracker tracker = new BudgetTracker();
        boolean result = tracker.trackResourceUsage(-500, 100.0f);
        assertFalse(result);
    }

    @Test
    void testTrackResourceUsage_invalidHoursZero_case1() {
        BudgetTracker tracker = new BudgetTracker();
        boolean result = tracker.trackResourceUsage(500, 0.0f);
        assertFalse(result);
    }

    @Test
    void testTrackResourceUsage_invalidHoursNegative_case1() {
        BudgetTracker tracker = new BudgetTracker();
        boolean result = tracker.trackResourceUsage(500, -0.1f);
        assertFalse(result);
    }

    @Test
    void testTrackResourceUsage_invalidHoursNegative_case2() {
        BudgetTracker tracker = new BudgetTracker();
        boolean result = tracker.trackResourceUsage(500, -100.0f);
        assertFalse(result);
    }

    @Test
    void testTrackResourceUsage_invalidHoursNegative_case3() {
        BudgetTracker tracker = new BudgetTracker();
        boolean result = tracker.trackResourceUsage(500, -200.0f);
        assertFalse(result);
    }

    @Test
    void testTrackResourceUsage_boundaryHoursMin_case1() {
        BudgetTracker tracker = new BudgetTracker();
        boolean result = tracker.trackResourceUsage(500, 0.1f);
        assertTrue(result);
    }

    @Test
    void testTrackResourceUsage_boundaryHoursMax_case1() {
        BudgetTracker tracker = new BudgetTracker();
        boolean result = tracker.trackResourceUsage(500, 200.0f);
        assertTrue(result);
    }

    @Test
    void testCalculateBudgetExpenditure_validProjectAndBudget_case1() {
        BudgetTracker tracker = new BudgetTracker();
        double result = tracker.calculateBudgetExpenditure(1, 1000.0);
        assertEquals(50000.0, result, 0.001);
    }

    @Test
    void testCalculateBudgetExpenditure_validProjectAndBudget_case2() {
        BudgetTracker tracker = new BudgetTracker();
        double result = tracker.calculateBudgetExpenditure(500, 250000.0);
        assertEquals(50000.0, result, 0.001);
    }

    @Test
    void testCalculateBudgetExpenditure_validProjectAndBudget_case3() {
        BudgetTracker tracker = new BudgetTracker();
        double result = tracker.calculateBudgetExpenditure(1000, 500000.0);
        assertEquals(50000.0, result, 0.001);
    }

    @Test
    void testCalculateBudgetExpenditure_invalidProjectIdZero_case1() {
        BudgetTracker tracker = new BudgetTracker();
        double result = tracker.calculateBudgetExpenditure(0, 250000.0);
        assertEquals(-1.0, result, 0.001);
    }

    @Test
    void testCalculateBudgetExpenditure_invalidProjectIdNegative_case1() {
        BudgetTracker tracker = new BudgetTracker();
        double result = tracker.calculateBudgetExpenditure(-1, 250000.0);
        assertEquals(-1.0, result, 0.001);
    }

    @Test
    void testCalculateBudgetExpenditure_invalidProjectIdNegative_case2() {
        BudgetTracker tracker = new BudgetTracker();
        double result = tracker.calculateBudgetExpenditure(-250, 250000.0);
        assertEquals(-1.0, result, 0.001);
    }

    @Test
    void testCalculateBudgetExpenditure_invalidProjectIdNegative_case3() {
        BudgetTracker tracker = new BudgetTracker();
        double result = tracker.calculateBudgetExpenditure(-500, 250000.0);
        assertEquals(-1.0, result, 0.001);
    }

    @Test
    void testCalculateBudgetExpenditure_invalidBudgetZero_case1() {
        BudgetTracker tracker = new BudgetTracker();
        double result = tracker.calculateBudgetExpenditure(500, 0.0);
        assertEquals(-1.0, result, 0.001);
    }

    @Test
    void testCalculateBudgetExpenditure_invalidBudgetNegative_case1() {
        BudgetTracker tracker = new BudgetTracker();
        double result = tracker.calculateBudgetExpenditure(500, -0.1);
        assertEquals(-1.0, result, 0.001);
    }

    @Test
    void testCalculateBudgetExpenditure_invalidBudgetNegative_case2() {
        BudgetTracker tracker = new BudgetTracker();
        double result = tracker.calculateBudgetExpenditure(500, -250000.0);
        assertEquals(-1.0, result, 0.001);
    }

    @Test
    void testCalculateBudgetExpenditure_invalidBudgetNegative_case3() {
        BudgetTracker tracker = new BudgetTracker();
        double result = tracker.calculateBudgetExpenditure(500, -500000.0);
        assertEquals(-1.0, result, 0.001);
    }

    @Test
    void testCalculateBudgetExpenditure_boundaryBudgetMin_case1() {
        BudgetTracker tracker = new BudgetTracker();
        double result = tracker.calculateBudgetExpenditure(500, 1000.0);
        assertEquals(1000.0, result, 0.001);
    }

    @Test
    void testCalculateBudgetExpenditure_boundaryBudgetMax_case1() {
        BudgetTracker tracker = new BudgetTracker();
        double result = tracker.calculateBudgetExpenditure(500, 500000.0);
        assertEquals(500000.0, result, 0.001);
    }

    @Test
    void testUpdateResourceUsage_validAllParameters_case1() {
        BudgetTracker tracker = new BudgetTracker();
        boolean result = tracker.updateResourceUsage(1, 0.1f, 1);
        assertTrue(result);
    }

    @Test
    void testUpdateResourceUsage_validAllParameters_case2() {
        BudgetTracker tracker = new BudgetTracker();
        boolean result = tracker.updateResourceUsage(500, 100.0f, 500);
        assertTrue(result);
    }

    @Test
    void testUpdateResourceUsage_validAllParameters_case3() {
        BudgetTracker tracker = new BudgetTracker();
        boolean result = tracker.updateResourceUsage(1000, 200.0f, 1000);
        assertTrue(result);
    }

    @Test
    void testUpdateResourceUsage_invalidResourceIdNegative_case1() {
        BudgetTracker tracker = new BudgetTracker();
        boolean result = tracker.updateResourceUsage(-1, 100.0f, 500);
        assertFalse(result);
    }

    @Test
    void testUpdateResourceUsage_invalidResourceIdNegative_case2() {
        BudgetTracker tracker = new BudgetTracker();
        boolean result = tracker.updateResourceUsage(-250, 100.0f, 500);
        assertFalse(result);
    }

    @Test
    void testUpdateResourceUsage_invalidResourceIdNegative_case3() {
        BudgetTracker tracker = new BudgetTracker();
        boolean result = tracker.updateResourceUsage(-500, 100.0f, 500);
        assertFalse(result);
    }

    @Test
    void testUpdateResourceUsage_invalidHoursNegative_case1() {
        BudgetTracker tracker = new BudgetTracker();
        boolean result = tracker.updateResourceUsage(500, -0.1f, 500);
        assertFalse(result);
    }

    @Test
    void testUpdateResourceUsage_invalidHoursNegative_case2() {
        BudgetTracker tracker = new BudgetTracker();
        boolean result = tracker.updateResourceUsage(500, -100.0f, 500);
        assertFalse(result);
    }

    @Test
    void testUpdateResourceUsage_invalidHoursNegative_case3() {
        BudgetTracker tracker = new BudgetTracker();
        boolean result = tracker.updateResourceUsage(500, -200.0f, 500);
        assertFalse(result);
    }

    @Test
    void testUpdateResourceUsage_invalidTaskIdNegative_case1() {
        BudgetTracker tracker = new BudgetTracker();
        boolean result = tracker.updateResourceUsage(500, 100.0f, -1);
        assertFalse(result);
    }

    @Test
    void testUpdateResourceUsage_invalidTaskIdNegative_case2() {
        BudgetTracker tracker = new BudgetTracker();
        boolean result = tracker.updateResourceUsage(500, 100.0f, -250);
        assertFalse(result);
    }

    @Test
    void testUpdateResourceUsage_invalidTaskIdNegative_case3() {
        BudgetTracker tracker = new BudgetTracker();
        boolean result = tracker.updateResourceUsage(500, 100.0f, -500);
        assertFalse(result);
    }

    @Test
    void testUpdateResourceUsage_boundaryAllMin_case1() {
        BudgetTracker tracker = new BudgetTracker();
        boolean result = tracker.updateResourceUsage(1, 0.1f, 1);
        assertTrue(result);
    }

    @Test
    void testUpdateResourceUsage_boundaryAllMax_case1() {
        BudgetTracker tracker = new BudgetTracker();
        boolean result = tracker.updateResourceUsage(1000, 200.0f, 1000);
        assertTrue(result);
    }
}