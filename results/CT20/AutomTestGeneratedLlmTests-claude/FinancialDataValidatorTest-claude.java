import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class FinancialDataValidatorTest {

    @Test
    public void testValidateIban_ValidIban_Case1() {
        FinancialDataValidator validator = new FinancialDataValidator();
        boolean result = validator.validateIban("GB29NWBK60161331926819");
        assertTrue(result);
    }

    @Test
    public void testValidateIban_ValidIban_Case2() {
        FinancialDataValidator validator = new FinancialDataValidator();
        boolean result = validator.validateIban("DE89370400440532013000");
        assertTrue(result);
    }

    @Test
    public void testValidateIban_ValidIban_Case3() {
        FinancialDataValidator validator = new FinancialDataValidator();
        boolean result = validator.validateIban("FR7630006000011234567890189");
        assertTrue(result);
    }

    @Test
    public void testValidateIban_TooShort_Case1() {
        FinancialDataValidator validator = new FinancialDataValidator();
        boolean result = validator.validateIban("GB29NWB");
        assertFalse(result);
    }

    @Test
    public void testValidateIban_TooShort_Case2() {
        FinancialDataValidator validator = new FinancialDataValidator();
        boolean result = validator.validateIban("DE8937");
        assertFalse(result);
    }

    @Test
    public void testValidateIban_TooLong_Case1() {
        FinancialDataValidator validator = new FinancialDataValidator();
        boolean result = validator.validateIban("GB29NWBK60161331926819123456789012345");
        assertFalse(result);
    }

    @Test
    public void testValidateIban_TooLong_Case2() {
        FinancialDataValidator validator = new FinancialDataValidator();
        boolean result = validator.validateIban("DE89370400440532013000123456789012345678901234567890");
        assertFalse(result);
    }

    @Test
    public void testValidateIban_Null() {
        FinancialDataValidator validator = new FinancialDataValidator();
        boolean result = validator.validateIban(null);
        assertFalse(result);
    }

    @Test
    public void testValidateIban_WrongFormat_Case1() {
        FinancialDataValidator validator = new FinancialDataValidator();
        boolean result = validator.validateIban("123456789012345678");
        assertFalse(result);
    }

    @Test
    public void testValidateIban_WrongFormat_Case2() {
        FinancialDataValidator validator = new FinancialDataValidator();
        boolean result = validator.validateIban("12ABCD3456789012345");
        assertFalse(result);
    }

    @Test
    public void testValidateIban_BoundaryMinLength() {
        FinancialDataValidator validator = new FinancialDataValidator();
        boolean result = validator.validateIban("GB29NWBK6016133");
        assertTrue(result);
    }

    @Test
    public void testValidateIban_BoundaryMaxLength() {
        FinancialDataValidator validator = new FinancialDataValidator();
        boolean result = validator.validateIban("GB29NWBK6016133192681912345678901234");
        assertTrue(result);
    }
}