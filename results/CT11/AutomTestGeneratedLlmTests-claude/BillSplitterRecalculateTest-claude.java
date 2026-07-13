import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class BillSplitterRecalculateTest {

    @Test
    public void testRecalculateSplit_validActiveOrder_case1() {
        BillSplitter billSplitter = new BillSplitter();
        double result = billSplitter.recalculateSplit(60.0, 2, true);
        assertEquals(30.0, result, 0.001);
    }

    @Test
    public void testRecalculateSplit_validActiveOrder_case2() {
        BillSplitter billSplitter = new BillSplitter();
        double result = billSplitter.recalculateSplit(300.0, 5, true);
        assertEquals(60.0, result, 0.001);
    }

    @Test
    public void testRecalculateSplit_validActiveOrder_case3() {
        BillSplitter billSplitter = new BillSplitter();
        double result = billSplitter.recalculateSplit(600.0, 10, true);
        assertEquals(60.0, result, 0.001);
    }

    @Test
    public void testRecalculateSplit_invalidCanceledOrder_case1() {
        BillSplitter billSplitter = new BillSplitter();
        double result = billSplitter.recalculateSplit(120.0, 4, false);
        assertEquals(0.0, result, 0.001);
    }

    @Test
    public void testRecalculateSplit_invalidZeroParticipants_case1() {
        BillSplitter billSplitter = new BillSplitter();
        double result = billSplitter.recalculateSplit(100.0, 0, true);
        assertEquals(-1.0, result, 0.001);
    }

    @Test
    public void testRecalculateSplit_boundaryMinimumAmountActive_case1() {
        BillSplitter billSplitter = new BillSplitter();
        double result = billSplitter.recalculateSplit(0.0, 5, true);
        assertEquals(0.0, result, 0.001);
    }

    @Test
    public void testRecalculateSplit_boundaryMaximumParticipants_case1() {
        BillSplitter billSplitter = new BillSplitter();
        double result = billSplitter.recalculateSplit(100.0, 10, true);
        assertEquals(10.0, result, 0.001);
    }
}