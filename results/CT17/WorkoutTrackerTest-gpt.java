import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class WorkoutTrackerTest {

    @Test
    void logWorkout_valid_workout_data() {
        WorkoutTracker workoutTracker = new WorkoutTracker();
        boolean result = workoutTracker.logWorkout("run", 3, 0.1, 1, 40);
        assertTrue(result);
    }

    @Test
    void logWorkout_invalid_negative_duration() {
        WorkoutTracker workoutTracker = new WorkoutTracker();
        boolean result = workoutTracker.logWorkout("", -1, 0.0, 0, 0);
        assertFalse(result);
    }

    @Test
    void logWorkout_invalid_zero_distance() {
        WorkoutTracker workoutTracker = new WorkoutTracker();
        boolean result = workoutTracker.logWorkout("", 0, 0.0, 0, 0);
        assertFalse(result);
    }

    @Test
    void logWorkout_boundary_min_duration() {
        WorkoutTracker workoutTracker = new WorkoutTracker();
        boolean result = workoutTracker.logWorkout("", 1, 0.0, 0, 0);
        assertTrue(result);
    }

    @Test
    void logWorkout_boundary_max_heart_rate() {
        WorkoutTracker workoutTracker = new WorkoutTracker();
        boolean result = workoutTracker.logWorkout("", 0, 0.0, 0, 220);
        assertTrue(result);
    }

    @Test
    void getWorkoutHistory_valid_history_exists() {
        WorkoutTracker workoutTracker = new WorkoutTracker();
        String result = workoutTracker.getWorkoutHistory(1, java.sql.Date.valueOf("2024-01-01"), java.sql.Date.valueOf("2024-12-31"));
        assertEquals("[history data]", result);
    }

    @Test
    void getWorkoutHistory_invalid_user_id_zero() {
        WorkoutTracker workoutTracker = new WorkoutTracker();
        String result = workoutTracker.getWorkoutHistory(0, null, null);
        assertEquals("[no history]", result);
    }

    @Test
    void getWorkoutHistory_invalid_date_range() {
        WorkoutTracker workoutTracker = new WorkoutTracker();
        String result = workoutTracker.getWorkoutHistory(0, java.sql.Date.valueOf("2024-12-31"), java.sql.Date.valueOf("2024-01-01"));
        assertEquals("[no history]", result);
    }

    @Test
    void getWorkoutHistory_boundary_same_start_end_date() {
        WorkoutTracker workoutTracker = new WorkoutTracker();
        String result = workoutTracker.getWorkoutHistory(0, java.sql.Date.valueOf("2024-06-14"), java.sql.Date.valueOf("2024-06-14"));
        assertEquals("[history data]", result);
    }

    @Test
    void recalculateProgress_valid_progress_update() {
        WorkoutTracker workoutTracker = new WorkoutTracker();
        float result = workoutTracker.recalculateProgress(1, 1, 10, 1.0, 100);
        assertEquals(75.5f, result);
    }

    @Test
    void recalculateProgress_invalid_negative_workout_count() {
        WorkoutTracker workoutTracker = new WorkoutTracker();
        float result = workoutTracker.recalculateProgress(0, -1, 0, 0.0, 0);
        assertEquals(0.0f, result);
    }

    @Test
    void recalculateProgress_invalid_negative_distance() {
        WorkoutTracker workoutTracker = new WorkoutTracker();
        float result = workoutTracker.recalculateProgress(0, 0, 0, -0.1, 0);
        assertEquals(0.0f, result);
    }

    @Test
    void recalculateProgress_boundary_min_workout_count() {
        WorkoutTracker workoutTracker = new WorkoutTracker();
        float result = workoutTracker.recalculateProgress(0, 1, 0, 0.0, 0);
        assertEquals(1.0f, result);
    }

    @Test
    void recalculateProgress_boundary_max_total_calories() {
        WorkoutTracker workoutTracker = new WorkoutTracker();
        float result = workoutTracker.recalculateProgress(0, 0, 0, 0.0, 100000);
        assertEquals(100.0f, result);
    }
}