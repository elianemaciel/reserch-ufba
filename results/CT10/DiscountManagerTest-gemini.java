import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DiscountManagerTest {

    @Test
    public void testIsValidDiscount_ValidDiscount() {
        DiscountManager discountManager = new DiscountManager();
        boolean result = discountManager.isValidDiscount("SAVE10", 10.0, false);
        assertTrue(result);
    }

    @Test
    public void testIsValidDiscount_InvalidExpired() {
        DiscountManager discountManager = new DiscountManager();
        boolean result = discountManager.isValidDiscount("SAVE10", 10.0, true);
        assertFalse(result);
    }

    @Test
    public void testIsValidDiscount_InvalidEmptyCode() {
        DiscountManager discountManager = new DiscountManager();
        boolean result = discountManager.isValidDiscount("", 10.0, false);
        assertFalse(result);
    }

    @Test
    public void testIsValidDiscount_InvalidLowOrderTotal() {
        DiscountManager discountManager = new DiscountManager();
        boolean result = discountManager.isValidDiscount("SAVE10", 5.0, false);
        assertFalse(result);
    }

    @Test
    public void testCalculateDiscount_ValidPercent() {
        DiscountManager discountManager = new DiscountManager();
        double result = discountManager.calculateDiscount("PERCENT", 15.0, 100.0);
        assertEquals(15.0, result, 0.001);
    }

    @Test
    public void testCalculateDiscount_ValidFixed() {
        DiscountManager discountManager = new DiscountManager();
        double result = discountManager.calculateDiscount("FIXED", 20.0, 100.0);
        assertEquals(20.0, result, 0.001);
    }

    @Test
    public void testCalculateDiscount_BoundaryFixedExceeding() {
        DiscountManager discountManager = new DiscountManager();
        double result = discountManager.calculateDiscount("FIXED", 50.0, 40.0);
        assertEquals(40.0, result, 0.001);
    }

    @Test
    public void testValidateDiscountCode_ValidDiscountCode() {
        DiscountManager discountManager = new DiscountManager();
        boolean result = discountManager.validateDiscountCode("SAVE10", 100.0);
        assertTrue(result);
    }

    @Test
    public void testValidateDiscountCode_InvalidEmptyCode() {
        DiscountManager discountManager = new DiscountManager();
        boolean result = discountManager.validateDiscountCode("", 100.0);
        assertFalse(result);
    }

    @Test
    public void testValidateDiscountCode_OrderTotalBelowMinimum() {
        DiscountManager discountManager = new DiscountManager();
        boolean result = discountManager.validateDiscountCode("SAVE10", 25.0);
        assertFalse(result);
    }

    @Test
    public void testIsCodeExpired_ValidActiveCode() {
        DiscountManager discountManager = new DiscountManager();
        boolean result = discountManager.isCodeExpired(10);
        assertFalse(result);
    }

    @Test
    public void testIsCodeExpired_InvalidExpiredCode() {
        DiscountManager discountManager = new DiscountManager();
        boolean result = discountManager.isCodeExpired(-5);
        assertTrue(result);
    }
}