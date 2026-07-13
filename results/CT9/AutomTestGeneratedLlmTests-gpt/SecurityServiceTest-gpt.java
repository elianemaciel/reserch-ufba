import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class SecurityServiceTest {

    @Test
    void testHasUnauthorizedAccess_authorized_access() {
        SecurityService service = new SecurityService();
        boolean result = service.hasUnauthorizedAccess(true, "customer");
        assertFalse(result);
    }

    @Test
    void testHasUnauthorizedAccess_unauthorized_access() {
        SecurityService service = new SecurityService();
        boolean result = service.hasUnauthorizedAccess(false, "a");
        assertTrue(result);
    }

    @Test
    void testHasUnauthorizedAccess_boundary_guest_role() {
        SecurityService service = new SecurityService();
        boolean result = service.hasUnauthorizedAccess(true, "guest");
        assertTrue(result);
    }
}