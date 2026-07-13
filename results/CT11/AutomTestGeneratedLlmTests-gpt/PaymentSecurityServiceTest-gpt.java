import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PaymentSecurityServiceTest {

    @Test
    void isSplitPaymentSecure_valid_secure_payment_data() {
        PaymentSecurityService paymentSecurityService = new PaymentSecurityService();
        boolean result = paymentSecurityService.isSplitPaymentSecure("[tokenized data]", true);
        assertTrue(result);
    }

    @Test
    void isSplitPaymentSecure_invalid_plain_payment_data() {
        PaymentSecurityService paymentSecurityService = new PaymentSecurityService();
        boolean result = paymentSecurityService.isSplitPaymentSecure("[card number]", true);
        assertFalse(result);
    }

    @Test
    void isSplitPaymentSecure_invalid_encryption_disabled() {
        PaymentSecurityService paymentSecurityService = new PaymentSecurityService();
        boolean result = paymentSecurityService.isSplitPaymentSecure("[tokenized data]", false);
        assertFalse(result);
    }

    @Test
    void isSplitPaymentSecure_boundary_empty_payment_data() {
        PaymentSecurityService paymentSecurityService = new PaymentSecurityService();
        boolean result = paymentSecurityService.isSplitPaymentSecure("[]", true);
        assertFalse(result);
    }
}