package com.nutrition;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalorieCalculatorTest {

    @Test
    public void testIsCalorieGoalExceeded_GoalExceeded() {
        CalorieCalculator target = new CalorieCalculator();
        boolean result = target.isCalorieGoalExceeded(2500, 2000);
        assertTrue(result);
    }

    @Test
    public void testIsCalorieGoalExceeded_GoalNotExceeded() {
        CalorieCalculator target = new CalorieCalculator();
        boolean result = target.isCalorieGoalExceeded(1500, 2000);
        assertFalse(result);
    }
}