import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SecurityVerifierTest {

    @Test
    void isValidPassword_valid_password_length() {
        SecurityVerifier securityVerifier = new SecurityVerifier();
        assertTrue(securityVerifier.isValidPassword("Abcdef12"));
    }

    @Test
    void isValidPassword_invalid_password_too_short() {
        SecurityVerifier securityVerifier = new SecurityVerifier();
        assertFalse(securityVerifier.isValidPassword("Abcdef1"));
    }

    @Test
    void isValidPassword_invalid_password_empty() {
        SecurityVerifier securityVerifier = new SecurityVerifier();
        assertFalse(securityVerifier.isValidPassword(""));
    }

    @Test
    void isEncryptedStorageEnabled_valid_encryption_enabled() {
        SecurityVerifier securityVerifier = new SecurityVerifier();
        assertTrue(securityVerifier.isEncryptedStorageEnabled(true));
    }

    @Test
    void isEncryptedStorageEnabled_invalid_encryption_disabled() {
        SecurityVerifier securityVerifier = new SecurityVerifier();
        assertFalse(securityVerifier.isEncryptedStorageEnabled(false));
    }

    @Test
    void isAccessLevelAllowed_valid_access_level() {
        SecurityVerifier securityVerifier = new SecurityVerifier();
        assertTrue(securityVerifier.isAccessLevelAllowed(2));
    }

    @Test
    void isAccessLevelAllowed_invalid_access_level_low() {
        SecurityVerifier securityVerifier = new SecurityVerifier();
        assertFalse(securityVerifier.isAccessLevelAllowed(0));
    }

    @Test
    void isAccessLevelAllowed_invalid_access_level_high() {
        SecurityVerifier securityVerifier = new SecurityVerifier();
        assertFalse(securityVerifier.isAccessLevelAllowed(4));
    }

    @Test
    void isAccountLocked_valid_not_locked() {
        SecurityVerifier securityVerifier = new SecurityVerifier();
        assertFalse(securityVerifier.isAccountLocked(4));
    }

    @Test
    void isAccountLocked_valid_locked() {
        SecurityVerifier securityVerifier = new SecurityVerifier();
        assertTrue(securityVerifier.isAccountLocked(5));
    }

    @Test
    void isAccountLocked_boundary_lock_threshold() {
        SecurityVerifier securityVerifier = new SecurityVerifier();
        assertTrue(securityVerifier.isAccountLocked(5));
    }

    @Test
    void isAccountLocked_invalid_negative_attempts() {
        SecurityVerifier securityVerifier = new SecurityVerifier();
        assertFalse(securityVerifier.isAccountLocked(-1));
    }

    @Test
    void isAccountNumberFormatValid_valid_account_number_format() {
        SecurityVerifier securityVerifier = new SecurityVerifier();
        assertTrue(securityVerifier.isAccountNumberFormatValid("123456789012"));
    }

    @Test
    void isAccountNumberFormatValid_invalid_account_number_short() {
        SecurityVerifier securityVerifier = new SecurityVerifier();
        assertFalse(securityVerifier.isAccountNumberFormatValid("123456789"));
    }

    @Test
    void isAccountNumberFormatValid_invalid_account_number_long() {
        SecurityVerifier securityVerifier = new SecurityVerifier();
        assertFalse(securityVerifier.isAccountNumberFormatValid("1234567890123"));
    }

    @Test
    void isAccountNumberFormatValid_invalid_account_number_non_numeric() {
        SecurityVerifier securityVerifier = new SecurityVerifier();
        assertFalse(securityVerifier.isAccountNumberFormatValid("ABC-123!@#"));
    }
}