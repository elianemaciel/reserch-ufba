import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class ResourceManagerTest {

    @Test
    void testGetAvailableResources_validProjectWithResources_case1() {
        ResourceManager resourceManager = new ResourceManager();
        String result = resourceManager.getAvailableResources(1);
        assertNotNull(result);
        assertEquals(20, result.length());
    }

    @Test
    void testGetAvailableResources_validProjectWithResources_case2() {
        ResourceManager resourceManager = new ResourceManager();
        String result = resourceManager.getAvailableResources(500);
        assertNotNull(result);
        assertEquals(20, result.length());
    }

    @Test
    void testGetAvailableResources_validProjectWithResources_case3() {
        ResourceManager resourceManager = new ResourceManager();
        String result = resourceManager.getAvailableResources(999);
        assertNotNull(result);
        assertEquals(20, result.length());
    }

    @Test
    void testGetAvailableResources_invalidProjectIdZero_case1() {
        ResourceManager resourceManager = new ResourceManager();
        String result = resourceManager.getAvailableResources(0);
        assertNull(result);
    }

    @Test
    void testGetAvailableResources_invalidProjectIdNegative_case1() {
        ResourceManager resourceManager = new ResourceManager();
        String result = resourceManager.getAvailableResources(-1);
        assertNull(result);
    }

    @Test
    void testGetAvailableResources_invalidProjectIdNegative_case2() {
        ResourceManager resourceManager = new ResourceManager();
        String result = resourceManager.getAvailableResources(-500);
        assertNull(result);
    }

    @Test
    void testGetAvailableResources_invalidProjectIdNegative_case3() {
        ResourceManager resourceManager = new ResourceManager();
        String result = resourceManager.getAvailableResources(-1000);
        assertNull(result);
    }

    @Test
    void testGetAvailableResources_boundaryProjectIdMin_case1() {
        ResourceManager resourceManager = new ResourceManager();
        String result = resourceManager.getAvailableResources(1);
        assertNotNull(result);
        assertEquals(20, result.length());
    }

    @Test
    void testGetAvailableResources_boundaryProjectIdMax_case1() {
        ResourceManager resourceManager = new ResourceManager();
        String result = resourceManager.getAvailableResources(1000);
        assertNotNull(result);
        assertEquals(20, result.length());
    }

    @Test
    void testIsResourceAvailable_validAvailableResource_case1() {
        ResourceManager resourceManager = new ResourceManager();
        boolean result = resourceManager.isResourceAvailable(1);
        assertTrue(result);
    }

    @Test
    void testIsResourceAvailable_validAvailableResource_case2() {
        ResourceManager resourceManager = new ResourceManager();
        boolean result = resourceManager.isResourceAvailable(250);
        assertTrue(result);
    }

    @Test
    void testIsResourceAvailable_validAvailableResource_case3() {
        ResourceManager resourceManager = new ResourceManager();
        boolean result = resourceManager.isResourceAvailable(500);
        assertTrue(result);
    }

    @Test
    void testIsResourceAvailable_validUnavailableResource_case1() {
        ResourceManager resourceManager = new ResourceManager();
        boolean result = resourceManager.isResourceAvailable(501);
        assertFalse(result);
    }

    @Test
    void testIsResourceAvailable_validUnavailableResource_case2() {
        ResourceManager resourceManager = new ResourceManager();
        boolean result = resourceManager.isResourceAvailable(750);
        assertFalse(result);
    }

    @Test
    void testIsResourceAvailable_validUnavailableResource_case3() {
        ResourceManager resourceManager = new ResourceManager();
        boolean result = resourceManager.isResourceAvailable(1000);
        assertFalse(result);
    }

    @Test
    void testIsResourceAvailable_invalidResourceIdZero_case1() {
        ResourceManager resourceManager = new ResourceManager();
        boolean result = resourceManager.isResourceAvailable(0);
        assertFalse(result);
    }

    @Test
    void testIsResourceAvailable_invalidResourceIdNegative_case1() {
        ResourceManager resourceManager = new ResourceManager();
        boolean result = resourceManager.isResourceAvailable(-1);
        assertFalse(result);
    }

    @Test
    void testIsResourceAvailable_invalidResourceIdNegative_case2() {
        ResourceManager resourceManager = new ResourceManager();
        boolean result = resourceManager.isResourceAvailable(-250);
        assertFalse(result);
    }

    @Test
    void testIsResourceAvailable_invalidResourceIdNegative_case3() {
        ResourceManager resourceManager = new ResourceManager();
        boolean result = resourceManager.isResourceAvailable(-500);
        assertFalse(result);
    }

    @Test
    void testIsResourceAvailable_boundaryResourceIdMin_case1() {
        ResourceManager resourceManager = new ResourceManager();
        boolean result = resourceManager.isResourceAvailable(1);
        assertTrue(result);
    }
}