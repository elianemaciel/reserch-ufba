import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class NutritionTrackerTest {

    @Test
    void calculateDailyCalorieIntake_valid_logged_meals_and_snacks() {
        NutritionTracker nutritionTracker = new NutritionTracker();
        int result = nutritionTracker.calculateDailyCalorieIntake(1, 0, 100, 50);
        assertEquals(1800, result);
    }

    @Test
    void calculateDailyCalorieIntake_invalid_no_entries() {
        NutritionTracker nutritionTracker = new NutritionTracker();
        int result = nutritionTracker.calculateDailyCalorieIntake(0, 0, 0, 0);
        assertEquals(0, result);
    }

    @Test
    void calculateDailyCalorieIntake_boundary_single_meal() {
        NutritionTracker nutritionTracker = new NutritionTracker();
        int result = nutritionTracker.calculateDailyCalorieIntake(1, 0, 200, 0);
        assertEquals(200, result);
    }
}