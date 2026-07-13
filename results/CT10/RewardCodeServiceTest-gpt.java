import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RewardCodeServiceTest {

    @Test
    void redeemCode_valid_discount_code_positive_order() {
        RewardCodeService service = new RewardCodeService();
        boolean result = service.redeemCode("ABC123", 0.01);
        assertTrue(result);
    }

    @Test
    void redeemCode_invalid_empty_code() {
        RewardCodeService service = new RewardCodeService();
        boolean result = service.redeemCode("", 0.01);
        assertFalse(result);
    }

    @Test
    void redeemCode_boundary_zero_order_total() {
        RewardCodeService service = new RewardCodeService();
        boolean result = service.redeemCode("ABC123", 0.00);
        assertFalse(result);
    }

    @Test
    void validateDiscountCode_valid_code_valid_discount_rate() {
        RewardCodeService service = new RewardCodeService();
        boolean result = service.validateDiscountCode("SAVE10", 1.0);
        assertTrue(result);
    }

    @Test
    void validateDiscountCode_invalid_code_format() {
        RewardCodeService service = new RewardCodeService();
        boolean result = service.validateDiscountCode("abc", 1.0);
        assertFalse(result);
    }

    @Test
    void validateDiscountCode_boundary_max_discount_rate() {
        RewardCodeService service = new RewardCodeService();
        boolean result = service.validateDiscountCode("SAVE10", 50.0);
        assertTrue(result);
    }

    @Test
    void validateDiscountCode_invalid_discount_rate_over_limit() {
        RewardCodeService service = new RewardCodeService();
        boolean result = service.validateDiscountCode("SAVE10", 50.01);
        assertFalse(result);
    }

    @Test
    void applyRestrictionLimit_valid_restricted_reward_within_limit() {
        RewardCodeService service = new RewardCodeService();
        boolean result = service.applyRestrictionLimit('R', 1);
        assertTrue(result);
    }

    @Test
    void applyRestrictionLimit_invalid_unknown_code_type() {
        RewardCodeService service = new RewardCodeService();
        boolean result = service.applyRestrictionLimit('X', 1);
        assertFalse(result);
    }

    @Test
    void applyRestrictionLimit_boundary_usage_count_zero() {
        RewardCodeService service = new RewardCodeService();
        boolean result = service.applyRestrictionLimit('R', 0);
        assertFalse(result);
    }

    @Test
    void applyRestrictionLimit_invalid_usage_count_exceeds_limit() {
        RewardCodeService service = new RewardCodeService();
        boolean result = service.applyRestrictionLimit('R', 4);
        assertFalse(result);
    }
}