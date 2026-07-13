import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class BillSplitterGetParticipantShareTest {

    @Test
    public void testGetParticipantShare_validParticipantShare_case1() {
        BillSplitter billSplitter = new BillSplitter();
        double result = billSplitter.getParticipantShare(50.0, 2, 0);
        assertEquals(25.0, result, 0.001);
    }

    @Test
    public void testGetParticipantShare_validParticipantShare_case2() {
        BillSplitter billSplitter = new BillSplitter();
        double result = billSplitter.getParticipantShare(200.0, 5, 3);
        assertEquals(40.0, result, 0.001);
    }

    @Test
    public void testGetParticipantShare_validParticipantShare_case3() {
        BillSplitter billSplitter = new BillSplitter();
        double result = billSplitter.getParticipantShare(500.0, 10, 9);
        assertEquals(50.0, result, 0.001);
    }

    @Test
    public void testGetParticipantShare_invalidIndexOutOfBounds_case1() {
        BillSplitter billSplitter = new BillSplitter();
        double result = billSplitter.getParticipantShare(100.0, 5, 10);
        assertEquals(-1.0, result, 0.001);
    }

    @Test
    public void testGetParticipantShare_invalidIndexOutOfBounds_case2() {
        BillSplitter billSplitter = new BillSplitter();
        double result = billSplitter.getParticipantShare(200.0, 3, 20);
        assertEquals(-1.0, result, 0.001);
    }

    @Test
    public void testGetParticipantShare_invalidNegativeIndex_case1() {
        BillSplitter billSplitter = new BillSplitter();
        double result = billSplitter.getParticipantShare(100.0, 4, -5);
        assertEquals(-1.0, result, 0.001);
    }

    @Test
    public void testGetParticipantShare_invalidNegativeIndex_case2() {
        BillSplitter billSplitter = new BillSplitter();
        double result = billSplitter.getParticipantShare(300.0, 6, -1);
        assertEquals(-1.0, result, 0.001);
    }

    @Test
    public void testGetParticipantShare_boundaryFirstParticipant_case1() {
        BillSplitter billSplitter = new BillSplitter();
        double result = billSplitter.getParticipantShare(100.0, 2, 0);
        assertEquals(50.0, result, 0.001);
    }

    @Test
    public void testGetParticipantShare_boundaryLastParticipant_case1() {
        BillSplitter billSplitter = new BillSplitter();
        double result = billSplitter.getParticipantShare(100.0, 2, 1);
        assertEquals(50.0, result, 0.001);
    }
}