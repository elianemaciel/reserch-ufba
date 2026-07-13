import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class BillSplitterTest {

    @Test
    public void testSplitBill_validEqualSplit_case1() {
        BillSplitter billSplitter = new BillSplitter();
        double result = billSplitter.splitBill(50.0, 2);
        assertEquals(25.0, result, 0.001);
    }

    @Test
    public void testSplitBill_validEqualSplit_case2() {
        BillSplitter billSplitter = new BillSplitter();
        double result = billSplitter.splitBill(200.0, 5);
        assertEquals(40.0, result, 0.001);
    }

    @Test
    public void testSplitBill_validEqualSplit_case3() {
        BillSplitter billSplitter = new BillSplitter();
        double result = billSplitter.splitBill(500.0, 10);
        assertEquals(50.0, result, 0.001);
    }

    @Test
    public void testSplitBill_invalidZeroParticipants_case1() {
        BillSplitter billSplitter = new BillSplitter();
        double result = billSplitter.splitBill(100.0, 0);
        assertEquals(-1.0, result, 0.001);
    }

    @Test
    public void testSplitBill_invalidNegativeParticipants_case1() {
        BillSplitter billSplitter = new BillSplitter();
        double result = billSplitter.splitBill(100.0, -5);
        assertEquals(-1.0, result, 0.001);
    }

    @Test
    public void testSplitBill_invalidNegativeParticipants_case2() {
        BillSplitter billSplitter = new BillSplitter();
        double result = billSplitter.splitBill(200.0, -1);
        assertEquals(-1.0, result, 0.001);
    }

    @Test
    public void testSplitBill_invalidNegativeTotalAmount_case1() {
        BillSplitter billSplitter = new BillSplitter();
        double result = billSplitter.splitBill(-100.0, 4);
        assertEquals(-1.0, result, 0.001);
    }

    @Test
    public void testSplitBill_invalidNegativeTotalAmount_case2() {
        BillSplitter billSplitter = new BillSplitter();
        double result = billSplitter.splitBill(-0.01, 2);
        assertEquals(-1.0, result, 0.001);
    }

    @Test
    public void testSplitBill_boundarySingleParticipant_case1() {
        BillSplitter billSplitter = new BillSplitter();
        double result = billSplitter.splitBill(100.0, 1);
        assertEquals(100.0, result, 0.001);
    }

    @Test
    public void testSplitBill_boundaryZeroTotalAmount_case1() {
        BillSplitter billSplitter = new BillSplitter();
        double result = billSplitter.splitBill(0.0, 5);
        assertEquals(0.0, result, 0.001);
    }
}