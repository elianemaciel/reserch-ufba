import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class OrderServiceTest {

    @Test
    void saveDeliveryInstructions_valid_instructions() {
        OrderService orderService = new OrderService();
        boolean result = orderService.saveDeliveryInstructions("Leave at gate code 1234");
        assertTrue(result);
    }

    @Test
    void saveDeliveryInstructions_empty_instructions() {
        OrderService orderService = new OrderService();
        boolean result = orderService.saveDeliveryInstructions("");
        assertFalse(result);
    }

    @Test
    void saveDeliveryInstructions_too_long_instructions() {
        OrderService orderService = new OrderService();
        boolean result = orderService.saveDeliveryInstructions("AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA");
        assertFalse(result);
    }

    @Test
    void getDeliveryInstructions_existing_order_with_instructions() {
        OrderService orderService = new OrderService();
        String result = orderService.getDeliveryInstructions(1);
        assertEquals("Leave at gate code 1234", result);
    }

    @Test
    void getDeliveryInstructions_existing_order_without_instructions() {
        OrderService orderService = new OrderService();
        String result = orderService.getDeliveryInstructions(1);
        assertEquals("No instructions", result);
    }

    @Test
    void getDeliveryInstructions_invalid_order_id() {
        OrderService orderService = new OrderService();
        String result = orderService.getDeliveryInstructions(0);
        assertEquals("Invalid order", result);
    }

    @Test
    void hasDeliveryInstructions_instructions_exist() {
        OrderService orderService = new OrderService();
        boolean result = orderService.hasDeliveryInstructions(1);
        assertTrue(result);
    }

    @Test
    void hasDeliveryInstructions_instructions_not_exist() {
        OrderService orderService = new OrderService();
        boolean result = orderService.hasDeliveryInstructions(1);
        assertFalse(result);
    }

    @Test
    void hasDeliveryInstructions_invalid_order_id() {
        OrderService orderService = new OrderService();
        boolean result = orderService.hasDeliveryInstructions(0);
        assertFalse(result);
    }
}