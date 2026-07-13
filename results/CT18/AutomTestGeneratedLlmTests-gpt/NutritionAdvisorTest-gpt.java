import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class NutritionAdvisorTest {

    @Test
    void generateHealthyEatingGuidance_valid_goals_and_preferences() {
        NutritionAdvisor nutritionAdvisor = new NutritionAdvisor();
        String result = nutritionAdvisor.generateHealthyEatingGuidance(1200, true, true, "balanced");
        assertEquals("Follow a balanced meal plan with lean protein and vegetables", result);
    }

    @Test
    void generateHealthyEatingGuidance_invalid_negative_calorie_goal() {
        NutritionAdvisor nutritionAdvisor = new NutritionAdvisor();
        String result = nutritionAdvisor.generateHealthyEatingGuidance(-1, false, false, "balanced");
        assertEquals("Invalid goals", result);
    }

    @Test
    void generateHealthyEatingGuidance_boundary_minimum_calorie_goal() {
        NutritionAdvisor nutritionAdvisor = new NutritionAdvisor();
        String result = nutritionAdvisor.generateHealthyEatingGuidance(1200, true, false, "low carb");
        assertEquals("Reduce portion sizes and choose nutrient-dense foods", result);
    }
}