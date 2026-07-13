import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class FinancialDataSecurityServiceTest {

    @Test
    public void testMaskSensitiveData_ValidMaskingCardNumber_Case1() {
        FinancialDataSecurityService service = new FinancialDataSecurityService();
        String result = service.maskSensitiveData("1234567890123456", 4);
        assertEquals("************1234", result);
    }

    @Test
    public void testMaskSensitiveData_ValidMaskingCardNumber_Case2() {
        FinancialDataSecurityService service = new FinancialDataSecurityService();
        String result = service.maskSensitiveData("9876543210987654", 4);
        assertEquals("************9876", result);
    }

    @Test
    public void testMaskSensitiveData_ValidMaskingCardNumber_Case3() {
        FinancialDataSecurityService service = new FinancialDataSecurityService();
        String result = service.maskSensitiveData("1111222233334444", 4);
        assertEquals("************1111", result);
    }

    @Test
    public void testMaskSensitiveData_NullData() {
        FinancialDataSecurityService service = new FinancialDataSecurityService();
        String result = service.maskSensitiveData(null, 4);
        assertNull(result);
    }

    @Test
    public void testMaskSensitiveData_EmptyData() {
        FinancialDataSecurityService service = new FinancialDataSecurityService();
        String result = service.maskSensitiveData("", 4);
        assertEquals("", result);
    }

    @Test
    public void testMaskSensitiveData_NegativeVisibleChars_Case1() {
        FinancialDataSecurityService service = new FinancialDataSecurityService();
        String result = service.maskSensitiveData("1234567890123456", -5);
        assertNull(result);
    }

    @Test
    public void testMaskSensitiveData_NegativeVisibleChars_Case2() {
        FinancialDataSecurityService service = new FinancialDataSecurityService();
        String result = service.maskSensitiveData("1234567890123456", -1);
        assertNull(result);
    }

    @Test
    public void testMaskSensitiveData_VisibleCharsExceedsDataLength_Case1() {
        FinancialDataSecurityService service = new FinancialDataSecurityService();
        String result = service.maskSensitiveData("1234", 5);
        assertNull(result);
    }

    @Test
    public void testMaskSensitiveData_VisibleCharsExceedsDataLength_Case2() {
        FinancialDataSecurityService service = new FinancialDataSecurityService();
        String result = service.maskSensitiveData("1234", 20);
        assertNull(result);
    }

    @Test
    public void testMaskSensitiveData_BoundaryVisibleCharsZero() {
        FinancialDataSecurityService service = new FinancialDataSecurityService();
        String result = service.maskSensitiveData("1234567890123456", 0);
        assertEquals("****************", result);
    }

    @Test
    public void testMaskSensitiveData_BoundaryVisibleCharsEqualsDataLength() {
        FinancialDataSecurityService service = new FinancialDataSecurityService();
        String result = service.maskSensitiveData("1234", 4);
        assertEquals("1234", result);
    }
}