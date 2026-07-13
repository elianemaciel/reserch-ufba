package com.workout;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class WorkoutTrackerTest {

    @Test
    public void testLogWorkout_ValidWorkoutLog() {
        WorkoutTracker tracker = new WorkoutTracker();
        boolean result = tracker.logWorkout("Cardio", 60, 500);
        assertTrue(result);
    }

    @Test
    public void testLogWorkout_InvalidDuration() {
        WorkoutTracker tracker = new WorkoutTracker();
        boolean result = tracker.logWorkout("Strength", -30, 300);
        assertFalse(result);
    }

    @Test
    public void testLogWorkout_InvalidWorkoutType() {
        WorkoutTracker tracker = new WorkoutTracker();
        boolean result = tracker.logWorkout("", 45, 300);
        assertFalse(result);
    }

    @Test
    public void testIsHeartRateInSafeZone_SafeHeartRate() {
        WorkoutTracker tracker = new WorkoutTracker();
        boolean result = tracker.isHeartRateInSafeZone(100, 30);
        assertTrue(result);
    }

    @Test
    public void testIsHeartRateInSafeZone_DangerouslyHighHeartRate() {
        WorkoutTracker tracker = new WorkoutTracker();
        boolean result = tracker.isHeartRateInSafeZone(230, 30);
        assertFalse(result);
    }
}