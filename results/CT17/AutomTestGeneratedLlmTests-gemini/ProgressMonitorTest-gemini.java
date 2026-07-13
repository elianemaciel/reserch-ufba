package com.workout;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProgressMonitorTest {

    @Test
    public void testCalculateProgressScore_ValidProgressIncrement() {
        ProgressMonitor monitor = new ProgressMonitor();
        double result = monitor.calculateProgressScore(50.0, 5);
        assertEquals(55.5, result, 0.001);
    }

    @Test
    public void testCalculateProgressScore_InvalidWorkoutCount() {
        ProgressMonitor monitor = new ProgressMonitor();
        double result = monitor.calculateProgressScore(50.0, -5);
        assertEquals(-1.0, result, 0.001);
    }
}