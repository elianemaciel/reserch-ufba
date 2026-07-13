package com.workout;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FitnessProgressAnalyzerTest {

    @Test
    public void testRecalculateFitnessScore_ValidScoreUpdate() {
        FitnessProgressAnalyzer analyzer = new FitnessProgressAnalyzer();
        double result = analyzer.recalculateFitnessScore(82.5, 300);
        assertEquals(85.5, result, 0.001);
    }

    @Test
    public void testRecalculateFitnessScore_InvalidCalories() {
        FitnessProgressAnalyzer analyzer = new FitnessProgressAnalyzer();
        double result = analyzer.recalculateFitnessScore(80.0, -100);
        assertEquals(80.0, result, 0.001);
    }
}