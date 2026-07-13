import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Date;
import java.text.SimpleDateFormat;

public class NutritionTrackerTest {

    @Test
    public void testRecordCalories_validCalorieAmount_case1() {
        NutritionTracker tracker = new NutritionTracker();
        boolean result = tracker.recordCalories(500);
        assertTrue(result);
    }

    @Test
    public void testRecordCalories_validCalorieAmount_case2() {
        NutritionTracker tracker = new NutritionTracker();
        boolean result = tracker.recordCalories(2500);
        assertTrue(result);
    }

    @Test
    public void testRecordCalories_validCalorieAmount_case3() {
        NutritionTracker tracker = new NutritionTracker();
        boolean result = tracker.recordCalories(3000);
        assertTrue(result);
    }

    @Test
    public void testRecordCalories_boundaryMinimumCalories() {
        NutritionTracker tracker = new NutritionTracker();
        boolean result = tracker.recordCalories(1);
        assertTrue(result);
    }

    @Test
    public void testRecordCalories_boundaryMaximumCalories() {
        NutritionTracker tracker = new NutritionTracker();
        boolean result = tracker.recordCalories(5000);
        assertTrue(result);
    }

    @Test
    public void testRecordCalories_invalidZeroCalories() {
        NutritionTracker tracker = new NutritionTracker();
        boolean result = tracker.recordCalories(0);
        assertFalse(result);
    }

    @Test
    public void testRecordCalories_invalidNegativeCalories_case1() {
        NutritionTracker tracker = new NutritionTracker();
        boolean result = tracker.recordCalories(-1);
        assertFalse(result);
    }

    @Test
    public void testRecordCalories_invalidNegativeCalories_case2() {
        NutritionTracker tracker = new NutritionTracker();
        boolean result = tracker.recordCalories(-5000);
        assertFalse(result);
    }

    @Test
    public void testRecordCalories_invalidExceedsMaximumCalories_case1() {
        NutritionTracker tracker = new NutritionTracker();
        boolean result = tracker.recordCalories(5001);
        assertFalse(result);
    }

    @Test
    public void testRecordCalories_invalidExceedsMaximumCalories_case2() {
        NutritionTracker tracker = new NutritionTracker();
        boolean result = tracker.recordCalories(10000);
        assertFalse(result);
    }

    @Test
    public void testCalculateTotalCalorieIntake_validUserWithLoggedMeals_case1() throws Exception {
        NutritionTracker tracker = new NutritionTracker();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date logDate = sdf.parse("2023-06-15");
        int result = tracker.calculateTotalCalorieIntake(100, logDate);
        assertTrue(result >= 500 && result <= 3500);
    }

    @Test
    public void testCalculateTotalCalorieIntake_validUserWithLoggedMeals_case2() throws Exception {
        NutritionTracker tracker = new NutritionTracker();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date logDate = sdf.parse("2022-03-10");
        int result = tracker.calculateTotalCalorieIntake(500, logDate);
        assertTrue(result >= 500 && result <= 3500);
    }

    @Test
    public void testCalculateTotalCalorieIntake_validUserWithLoggedMeals_case3() throws Exception {
        NutritionTracker tracker = new NutritionTracker();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date logDate = sdf.parse("2021-11-20");
        int result = tracker.calculateTotalCalorieIntake(9999, logDate);
        assertTrue(result >= 500 && result <= 3500);
    }

    @Test
    public void testCalculateTotalCalorieIntake_validUserNoLoggedMeals() throws Exception {
        NutritionTracker tracker = new NutritionTracker();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date logDate = sdf.parse("2024-01-01");
        int result = tracker.calculateTotalCalorieIntake(200, logDate);
        assertEquals(0, result);
    }

    @Test
    public void testCalculateTotalCalorieIntake_boundaryMinimumUserId() throws Exception {
        NutritionTracker tracker = new NutritionTracker();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date logDate = sdf.parse("2024-01-01");
        int result = tracker.calculateTotalCalorieIntake(1, logDate);
        assertTrue(result >= 0 && result <= 5000);
    }

    @Test
    public void testCalculateTotalCalorieIntake_invalidZeroUserId() throws Exception {
        NutritionTracker tracker = new NutritionTracker();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date logDate = sdf.parse("2024-01-01");
        int result = tracker.calculateTotalCalorieIntake(0, logDate);
        assertEquals(-1, result);
    }

    @Test
    public void testCalculateTotalCalorieIntake_invalidNegativeUserId_case1() throws Exception {
        NutritionTracker tracker = new NutritionTracker();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date logDate = sdf.parse("2024-01-01");
        int result = tracker.calculateTotalCalorieIntake(-1, logDate);
        assertEquals(-1, result);
    }

    @Test
    public void testCalculateTotalCalorieIntake_invalidNegativeUserId_case2() throws Exception {
        NutritionTracker tracker = new NutritionTracker();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date logDate = sdf.parse("2024-01-01");
        int result = tracker.calculateTotalCalorieIntake(-9999, logDate);
        assertEquals(-1, result);
    }

    @Test
    public void testLogMeal_validMealLog_case1() throws Exception {
        NutritionTracker tracker = new NutritionTracker();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date logDate = sdf.parse("2023-05-10");
        boolean result = tracker.logMeal(1, "grilled chicken salad", "meal", logDate);
        assertTrue(result);
    }

    @Test
    public void testLogMeal_validMealLog_case2() throws Exception {
        NutritionTracker tracker = new NutritionTracker();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date logDate = sdf.parse("2022-08-20");
        boolean result = tracker.logMeal(500, "grilled chicken salad", "meal", logDate);
        assertTrue(result);
    }

    @Test
    public void testLogMeal_validMealLog_case3() throws Exception {
        NutritionTracker tracker = new NutritionTracker();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date logDate = sdf.parse("2021-12-01");
        boolean result = tracker.logMeal(9999, "grilled chicken salad", "meal", logDate);
        assertTrue(result);
    }

    @Test
    public void testLogMeal_validSnackLog_case1() throws Exception {
        NutritionTracker tracker = new NutritionTracker();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date logDate = sdf.parse("2023-03-15");
        boolean result = tracker.logMeal(100, "apple", "snack", logDate);
        assertTrue(result);
    }

    @Test
    public void testLogMeal_validSnackLog_case2() throws Exception {
        NutritionTracker tracker = new NutritionTracker();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date logDate = sdf.parse("2024-07-04");
        boolean result = tracker.logMeal(200, "apple", "snack", logDate);
        assertTrue(result);
    }

    @Test
    public void testLogMeal_invalidEmptyMealName() throws Exception {
        NutritionTracker tracker = new NutritionTracker();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date logDate = sdf.parse("2024-01-01");
        boolean result = tracker.logMeal(50, "", "meal", logDate);
        assertFalse(result);
    }

    @Test
    public void testLogMeal_invalidUnknownMealType_case1() throws Exception {
        NutritionTracker tracker = new NutritionTracker();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date logDate = sdf.parse("2024-01-01");
        boolean result = tracker.logMeal(100, "pasta", "unknown", logDate);
        assertFalse(result);
    }

    @Test
    public void testLogMeal_invalidUnknownMealType_case2() throws Exception {
        NutritionTracker tracker = new NutritionTracker();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date logDate = sdf.parse("2024-01-01");
        boolean result = tracker.logMeal(500, "pasta", "unknown", logDate);
        assertFalse(result);
    }

    @Test
    public void testLogMeal_invalidNegativeUserId_case1() throws Exception {
        NutritionTracker tracker = new NutritionTracker();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date logDate = sdf.parse("2024-01-01");
        boolean result = tracker.logMeal(-1, "pasta", "meal", logDate);
        assertFalse(result);
    }

    @Test
    public void testLogMeal_invalidNegativeUserId_case2() throws Exception {
        NutritionTracker tracker = new NutritionTracker();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date logDate = sdf.parse("2024-01-01");
        boolean result = tracker.logMeal(-9999, "pasta", "meal", logDate);
        assertFalse(result);
    }

    @Test
    public void testLogMeal_invalidFutureLogDate() throws Exception {
        NutritionTracker tracker = new NutritionTracker();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date logDate = sdf.parse("2100-06-15");
        boolean result = tracker.logMeal(100, "pasta", "meal", logDate);
        assertFalse(result);
    }
}