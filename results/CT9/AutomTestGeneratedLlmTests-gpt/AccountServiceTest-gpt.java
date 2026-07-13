import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AccountServiceTest {

    @Test
    void testCreateAccount_valid_account_data() {
        AccountService service = new AccountService();
        boolean result = service.createAccount("abc", "abcd", "user@domain.com");
        assertTrue(result);
    }

    @Test
    void testCreateAccount_invalid_empty_username() {
        AccountService service = new AccountService();
        boolean result = service.createAccount("", "a", "a");
        assertFalse(result);
    }

    @Test
    void testCreateAccount_invalid_short_password() {
        AccountService service = new AccountService();
        boolean result = service.createAccount("a", "abc", "a");
        assertFalse(result);
    }

    @Test
    void testCreateAccount_boundary_min_password_length() {
        AccountService service = new AccountService();
        boolean result = service.createAccount("a", "8", "a");
        assertTrue(result);
    }
}