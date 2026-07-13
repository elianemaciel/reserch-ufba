package com.nutrition;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GuidanceSystemTest {

    @Test
    public void testGetDietaryRecommendation_WeightLossVegetarian() {
        GuidanceSystem target = new GuidanceSystem();
        String result = target.getDietaryRecommendation("weight_loss", true);
        assertEquals("Plant-based low calorie meal plan", result);
    }

    @Test
    public void testGetDietaryRecommendation_MuscleGainNonVegetarian() {
        GuidanceSystem target = new GuidanceSystem();
        String result = target.getDietaryRecommendation("muscle_gain", false);
        assertEquals("High protein meal plan with lean meats", result);
    }
}