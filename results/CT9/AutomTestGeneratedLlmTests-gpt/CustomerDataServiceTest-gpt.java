import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CustomerDataServiceTest {

    @Test
    void testSavePaymentDeliveryInfo_valid_payment_delivery_data() {
        CustomerDataService service = new CustomerDataService();
        boolean result = service.savePaymentDeliveryInfo(1, "1234567890123456", "address1");
        assertTrue(result);
    }

    @Test
    void testSavePaymentDeliveryInfo_invalid_account_id_zero() {
        CustomerDataService service = new CustomerDataService();
        boolean result = service.savePaymentDeliveryInfo(0, "a", "a");
        assertFalse(result);
    }

    @Test
    void testSavePaymentDeliveryInfo_invalid_card_number_short() {
        CustomerDataService service = new CustomerDataService();
        boolean result = service.savePaymentDeliveryInfo(1, "12345678901", "a");
        assertFalse(result);
    }

    @Test
    void testSavePaymentDeliveryInfo_boundary_account_id_min() {
        CustomerDataService service = new CustomerDataService();
        boolean result = service.savePaymentDeliveryInfo(1, "a", "a");
        assertTrue(result);
    }
}