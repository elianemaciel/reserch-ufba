import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class BillSplitterValidateParticipantTest {

    @Test
    public void testValidateParticipant_validParticipantId_case1() {
        BillSplitter billSplitter = new BillSplitter();
        boolean result = billSplitter.validateParticipant("USR001");
        assertTrue(result);
    }

    @Test
    public void testValidateParticipant_validParticipantId_case2() {
        BillSplitter billSplitter = new BillSplitter();
        boolean result = billSplitter.validateParticipant("USR500");
        assertTrue(result);
    }

    @Test
    public void testValidateParticipant_validParticipantId_case3() {
        BillSplitter billSplitter = new BillSplitter();
        boolean result = billSplitter.validateParticipant("USR999");
        assertTrue(result);
    }

    @Test
    public void testValidateParticipant_invalidEmptyParticipantId_case1() {
        BillSplitter billSplitter = new BillSplitter();
        boolean result = billSplitter.validateParticipant("");
        assertFalse(result);
    }

    @Test
    public void testValidateParticipant_invalidNullParticipantId_case1() {
        BillSplitter billSplitter = new BillSplitter();
        boolean result = billSplitter.validateParticipant(null);
        assertFalse(result);
    }

    @Test
    public void testValidateParticipant_invalidSpecialCharacters_case1() {
        BillSplitter billSplitter = new BillSplitter();
        boolean result = billSplitter.validateParticipant("!@#$%^&*!");
        assertFalse(result);
    }

    @Test
    public void testValidateParticipant_invalidSpecialCharacters_case2() {
        BillSplitter billSplitter = new BillSplitter();
        boolean result = billSplitter.validateParticipant("****");
        assertFalse(result);
    }
}