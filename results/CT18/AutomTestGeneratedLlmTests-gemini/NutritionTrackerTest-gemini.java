package com.nutrition;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class NutritionTrackerTest {

    @Test
    public void testLogNutritionData_ValidNutritionLog() {
        NutritionTracker target = new NutritionTracker();
        boolean result = target.logNutritionData(2500, 150.0);
        assertTrue(result);
    }

    @Test
    public void testLogNutritionData_InvalidNegativeCalories() {
        NutritionTracker target = new NutritionTracker();
        boolean result = target.logNutritionData(-500, 150.0);
        assertFalse(result);
    }
}