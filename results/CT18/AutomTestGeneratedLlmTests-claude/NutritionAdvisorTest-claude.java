import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class NutritionAdvisorTest {

    @Test
    public void testGenerateHealthyEatingRecommendation_validNonVegetarianPreferenceWithGoal_case1() {
        NutritionAdvisor advisor = new NutritionAdvisor();
        String result = advisor.generateHealthyEatingRecommendation(100, 2000, false);
        assertEquals("Include lean meats and balanced macros to meet your 2000 calorie goal", result);
    }

    @Test
    public void testGenerateHealthyEatingRecommendation_validNonVegetarianPreferenceWithGoal_case2() {
        NutritionAdvisor advisor = new NutritionAdvisor();
        String result = advisor.generateHealthyEatingRecommendation(500, 1500, false);
        assertNotNull(result);
        assertFalse(result.isEmpty());
    }

    @Test
    public void testGenerateHealthyEatingRecommendation_validNonVegetarianPreferenceWithGoal_case3() {
        NutritionAdvisor advisor = new NutritionAdvisor();
        String result = advisor.generateHealthyEatingRecommendation(9999, 3000, false);
        assertNotNull(result);
        assertFalse(result.isEmpty());
    }

    @Test
    public void testGenerateHealthyEatingRecommendation_boundaryMinimumCalorieGoal() {
        NutritionAdvisor advisor = new NutritionAdvisor();
        String result = advisor.generateHealthyEatingRecommendation(100, 1200, false);
        assertEquals("Your calorie goal is at the minimum recommended level", result);
    }

    @Test
    public void testGenerateHealthyEatingRecommendation_invalidCalorieGoalBelowMinimum_case1() {
        NutritionAdvisor advisor = new NutritionAdvisor();
        String result = advisor.generateHealthyEatingRecommendation(100, 0, true);
        assertEquals("Invalid calorie goal", result);
    }

    @Test
    public void testGenerateHealthyEatingRecommendation_invalidCalorieGoalBelowMinimum_case2() {
        NutritionAdvisor advisor = new NutritionAdvisor();
        String result = advisor.generateHealthyEatingRecommendation(200, 1199, true);
        assertEquals("Invalid calorie goal", result);
    }

    @Test
    public void testGenerateHealthyEatingRecommendation_invalidNegativeCalorieGoal_case1() {
        NutritionAdvisor advisor = new NutritionAdvisor();
        String result = advisor.generateHealthyEatingRecommendation(100, -1, false);
        assertEquals("Invalid calorie goal", result);
    }

    @Test
    public void testGenerateHealthyEatingRecommendation_invalidNegativeCalorieGoal_case2() {
        NutritionAdvisor advisor = new NutritionAdvisor();
        String result = advisor.generateHealthyEatingRecommendation(500, -3000, false);
        assertEquals("Invalid calorie goal", result);
    }

    @Test
    public void testGenerateHealthyEatingRecommendation_invalidUserIdNotFound_case1() {
        NutritionAdvisor advisor = new NutritionAdvisor();
        String result = advisor.generateHealthyEatingRecommendation(0, 1500, true);
        assertEquals("User not found", result);
    }

    @Test
    public void testGenerateHealthyEatingRecommendation_invalidUserIdNotFound_case2() {
        NutritionAdvisor advisor = new NutritionAdvisor();
        String result = advisor.generateHealthyEatingRecommendation(-9999, 2000, true);
        assertEquals("User not found", result);
    }

    @Test
    public void testIsCalorieGoalMet_validCaloriesWithinGoal_case1() {
        NutritionAdvisor advisor = new NutritionAdvisor();
        boolean result = advisor.isCalorieGoalM5et(1000, 2000);
        assertTrue(result);
    }

    @Test
    public void testIsCalorieGoalMet_validCaloriesWithinGoal_case2() {
        NutritionAdvisor advisor = new NutritionAdvisor();
        boolean result = advisor.isCalorieGoalMet(1500, 2000);
        assertTrue(result);
    }

    @Test
    public void testIsCalorieGoalMet_validCaloriesWithinGoal_case3() {
        NutritionAdvisor advisor = new NutritionAdvisor();
        boolean result = advisor.isCalorieGoalMet(2000, 2000);
        assertTrue(result);
    }

    @Test
    public void testIsCalorieGoalMet_boundaryCaloriesExactlyAtGoal() {
        NutritionAdvisor advisor = new NutritionAdvisor();
        boolean result = advisor.isCalorieGoalMet(2000, 2000);
        assertTrue(result);
    }

    @Test
    public void testIsCalorieGoalMet_boundaryCaloriesOneBelowGoal() {
        NutritionAdvisor advisor = new NutritionAdvisor();
        boolean result = advisor.isCalorieGoalMet(1999, 2000);
        assertTrue(result);
    }

    @Test
    public void testIsCalorieGoalMet_boundaryCaloriesOneAboveGoal() {
        NutritionAdvisor advisor = new NutritionAdvisor();
        boolean result = advisor.isCalorieGoalMet(2001, 2000);
        assertFalse(result);
    }

    @Test
    public void testIsCalorieGoalMet_invalidNegativeCaloriesConsumed_case1() {
        NutritionAdvisor advisor = new NutritionAdvisor();
        boolean result = advisor.isCalorieGoalMet(-1, 2000);
        assertFalse(result);
    }

    @Test
    public void testIsCalorieGoalMet_invalidNegativeCaloriesConsumed_case2() {
        NutritionAdvisor advisor = new NutritionAdvisor();
        boolean result = advisor.isCalorieGoalMet(-5000, 2000);
        assertFalse(result);
    }

    @Test
    public void testIsCalorieGoalMet_invalidNegativeCalorieGoal_case1() {
        NutritionAdvisor advisor = new NutritionAdvisor();
        boolean result = advisor.isCalorieGoalMet(1500, -1);
        assertFalse(result);
    }

    @Test
    public void testIsCalorieGoalMet_invalidNegativeCalorieGoal_case2() {
        NutritionAdvisor advisor = new NutritionAdvisor();
        boolean result = advisor.isCalorieGoalMet(1500, -2000);
        assertFalse(result);
    }
}