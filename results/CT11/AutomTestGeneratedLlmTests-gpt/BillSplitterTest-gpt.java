import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BillSplitterTest {

    @Test
    void dividePaymentAmongParticipants_valid_even_split() {
        BillSplitter billSplitter = new BillSplitter();
        double result = billSplitter.dividePaymentAmongParticipants(100.0, 2);
        assertEquals(50.0, result, 0.0001);
    }

    @Test
    void dividePaymentAmongParticipants_valid_odd_split() {
        BillSplitter billSplitter = new BillSplitter();
        double result = billSplitter.dividePaymentAmongParticipants(100.0, 3);
        assertEquals(33.33, result, 0.0001);
    }

    @Test
    void dividePaymentAmongParticipants_invalid_zero_participants() {
        BillSplitter billSplitter = new BillSplitter();
        double result = billSplitter.dividePaymentAmongParticipants(1.0, 0);
        assertEquals(0.0, result, 0.0001);
    }

    @Test
    void dividePaymentAmongParticipants_invalid_negative_amount() {
        BillSplitter billSplitter = new BillSplitter();
        double result = billSplitter.dividePaymentAmongParticipants(-100.0, 1);
        assertEquals(0.0, result, 0.0001);
    }

    @Test
    void dividePaymentAmongParticipants_boundary_min_positive_amount() {
        BillSplitter billSplitter = new BillSplitter();
        double result = billSplitter.dividePaymentAmongParticipants(0.01, 1);
        assertEquals(0.01, result, 0.0001);
    }

    @Test
    void recalculateSplitPayment_valid_recalculate_after_modification() {
        BillSplitter billSplitter = new BillSplitter();
        double result = billSplitter.recalculateSplitPayment(120.0, 3, true, false);
        assertEquals(40.0, result, 0.0001);
    }

    @Test
    void recalculateSplitPayment_valid_recalculate_after_cancellation() {
        BillSplitter billSplitter = new BillSplitter();
        double result = billSplitter.recalculateSplitPayment(120.0, 3, false, true);
        assertEquals(0.0, result, 0.0001);
    }

    @Test
    void recalculateSplitPayment_invalid_no_change_flags() {
        BillSplitter billSplitter = new BillSplitter();
        double result = billSplitter.recalculateSplitPayment(1.0, 1, false, false);
        assertEquals(0.0, result, 0.0001);
    }

    @Test
    void recalculateSplitPayment_invalid_both_flags_true() {
        BillSplitter billSplitter = new BillSplitter();
        double result = billSplitter.recalculateSplitPayment(1.0, 1, true, true);
        assertEquals(0.0, result, 0.0001);
    }

    @Test
    void recalculateSplitPayment_boundary_single_participant_after_change() {
        BillSplitter billSplitter = new BillSplitter();
        double result = billSplitter.recalculateSplitPayment(120.0, 1, true, false);
        assertEquals(120.0, result, 0.0001);
    }
}