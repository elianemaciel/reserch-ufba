import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class PaymentSecurityValidatorTest {

    @Test
    public void testIsPaymentSecure_validSecurePayment_case1() {
        PaymentSecurityValidator validator = new PaymentSecurityValidator();
        boolean result = validator.isPaymentSecure("TOKEN001", true);
        assertTrue(result);
    }

    @Test
    public void testIsPaymentSecure_validSecurePayment_case2() {
        PaymentSecurityValidator validator = new PaymentSecurityValidator();
        boolean result = validator.isPaymentSecure("TOKEN500", true);
        assertTrue(result);
    }

    @Test
    public void testIsPaymentSecure_validSecurePayment_case3() {
        PaymentSecurityValidator validator = new PaymentSecurityValidator();
        boolean result = validator.isPaymentSecure("TOKEN999", true);
        assertTrue(result);
    }

    @Test
    public void testIsPaymentSecure_invalidUnencryptedPayment_case1() {
        PaymentSecurityValidator validator = new PaymentSecurityValidator();
        boolean result = validator.isPaymentSecure("TOKEN123", false);
        assertFalse(result);
    }

    @Test
    public void testIsPaymentSecure_invalidEmptyToken_case1() {
        PaymentSecurityValidator validator = new PaymentSecurityValidator();
        boolean result = validator.isPaymentSecure("", true);
        assertFalse(result);
    }

    @Test
    public void testIsPaymentSecure_invalidNullToken_case1() {
        PaymentSecurityValidator validator = new PaymentSecurityValidator();
        boolean result = validator.isPaymentSecure(null, true);
        assertFalse(result);
    }

    @Test
    public void testIsPaymentSecure_boundaryMinimumTokenLength_case1() {
        PaymentSecurityValidator validator = new PaymentSecurityValidator();
        boolean result = validator.isPaymentSecure("ABC", true);
        assertFalse(result);
    }
}