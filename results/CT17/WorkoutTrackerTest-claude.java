import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class WorkoutTrackerTest {

    @Test
    public void testLogWorkout_validWorkoutAllFields_case1() {
        WorkoutTracker tracker = new WorkoutTracker();
        boolean result = tracker.logWorkout("Running", 60, 5.0f, 300, 120);
        assertTrue(result);
    }

    @Test
    public void testLogWorkout_validWorkoutAllFields_case2() {
        WorkoutTracker tracker = new WorkoutTracker();
        boolean result = tracker.logWorkout("Cycling", 150, 50.0f, 2500, 160);
        assertTrue(result);
    }

    @Test
    public void testLogWorkout_validWorkoutAllFields_case3() {
        WorkoutTracker tracker = new WorkoutTracker();
        boolean result = tracker.logWorkout("Swimming", 300, 100.0f, 5000, 220);
        assertTrue(result);
    }

    @Test
    public void testLogWorkout_invalidEmptyWorkoutType_case1() {
        WorkoutTracker tracker = new WorkoutTracker();
        boolean result = tracker.logWorkout("", 30, 1.0f, 100, 60);
        assertFalse(result);
    }

    @Test
    public void testLogWorkout_invalidNegativeDuration_case1() {
        WorkoutTracker tracker = new WorkoutTracker();
        boolean result = tracker.logWorkout("Running", -100, 1.0f, 50, 60);
        assertFalse(result);
    }

    @Test
    public void testLogWorkout_invalidNegativeDuration_case2() {
        WorkoutTracker tracker = new WorkoutTracker();
        boolean result = tracker.logWorkout("Yoga", -1, 5.0f, 300, 120);
        assertFalse(result);
    }

    @Test
    public void testLogWorkout_invalidNegativeDistance_case1() {
        WorkoutTracker tracker = new WorkoutTracker();
        boolean result = tracker.logWorkout("Cycling", 10, -50.0f, 100, 70);
        assertFalse(result);
    }

    @Test
    public void testLogWorkout_invalidNegativeDistance_case2() {
        WorkoutTracker tracker = new WorkoutTracker();
        boolean result = tracker.logWorkout("Running", 60, -0.1f, 400, 160);
        assertFalse(result);
    }

    @Test
    public void testLogWorkout_invalidZeroCalories_case1() {
        WorkoutTracker tracker = new WorkoutTracker();
        boolean result = tracker.logWorkout("Walking", 20, 1.0f, 0, 60);
        assertFalse(result);
    }

    @Test
    public void testLogWorkout_invalidHeartRateTooHigh_case1() {
        WorkoutTracker tracker = new WorkoutTracker();
        boolean result = tracker.logWorkout("Running", 30, 2.0f, 200, 221);
        assertFalse(result);
    }

    @Test
    public void testLogWorkout_invalidHeartRateTooHigh_case2() {
        WorkoutTracker tracker = new WorkoutTracker();
        boolean result = tracker.logWorkout("HIIT", 90, 15.0f, 800, 300);
        assertFalse(result);
    }

    @Test
    public void testLogWorkout_boundaryMinimumDuration_case1() {
        WorkoutTracker tracker = new WorkoutTracker();
        boolean result = tracker.logWorkout("Stretching", 1, 0.1f, 1, 40);
        assertTrue(result);
    }

    @Test
    public void testLogWorkout_boundaryMaximumHeartRate_case1() {
        WorkoutTracker tracker = new WorkoutTracker();
        boolean result = tracker.logWorkout("Sprinting", 10, 1.0f, 100, 220);
        assertTrue(result);
    }

    @Test
    public void testLogWorkout_boundaryMinimumHeartRate_case1() {
        WorkoutTracker tracker = new WorkoutTracker();
        boolean result = tracker.logWorkout("Meditation", 15, 0.0f, 10, 40);
        assertTrue(result);
    }

    @Test
    public void testGetWorkoutDuration_validDuration_case1() {
        WorkoutTracker tracker = new WorkoutTracker();
        int result = tracker.getWorkoutDuration(30);
        assertEquals(30, result);
    }

    @Test
    public void testGetWorkoutDuration_validDuration_case2() {
        WorkoutTracker tracker = new WorkoutTracker();
        int result = tracker.getWorkoutDuration(150);
        assertTrue(result >= 1 && result <= 300);
    }

    @Test
    public void testGetWorkoutDuration_validDuration_case3() {
        WorkoutTracker tracker = new WorkoutTracker();
        int result = tracker.getWorkoutDuration(299);
        assertTrue(result >= 1 && result <= 300);
    }

    @Test
    public void testGetWorkoutDuration_invalidZeroDuration_case1() {
        WorkoutTracker tracker = new WorkoutTracker();
        int result = tracker.getWorkoutDuration(0);
        assertEquals(-1, result);
    }

    @Test
    public void testGetWorkoutDuration_invalidNegativeDuration_case1() {
        WorkoutTracker tracker = new WorkoutTracker();
        int result = tracker.getWorkoutDuration(-300);
        assertEquals(-1, result);
    }

    @Test
    public void testGetWorkoutDuration_invalidNegativeDuration_case2() {
        WorkoutTracker tracker = new WorkoutTracker();
        int result = tracker.getWorkoutDuration(-1);
        assertEquals(-1, result);
    }

    @Test
    public void testGetWorkoutDuration_boundaryMinimumDuration_case1() {
        WorkoutTracker tracker = new WorkoutTracker();
        int result = tracker.getWorkoutDuration(1);
        assertEquals(1, result);
    }

    @Test
    public void testGetWorkoutDuration_boundaryMaximumDuration_case1() {
        WorkoutTracker tracker = new WorkoutTracker();
        int result = tracker.getWorkoutDuration(300);
        assertEquals(300, result);
    }

    @Test
    public void testGetWorkoutDistance_validDistance_case1() {
        WorkoutTracker tracker = new WorkoutTracker();
        float result = tracker.getWorkoutDistance(5.0f);
        assertEquals(5.0f, result, 0.001f);
    }

    @Test
    public void testGetWorkoutDistance_validDistance_case2() {
        WorkoutTracker tracker = new WorkoutTracker();
        float result = tracker.getWorkoutDistance(50.0f);
        assertTrue(result >= 0.1f && result <= 100.0f);
    }

    @Test
    public void testGetWorkoutDistance_validDistance_case3() {
        WorkoutTracker tracker = new WorkoutTracker();
        float result = tracker.getWorkoutDistance(99.9f);
        assertTrue(result >= 0.1f && result <= 100.0f);
    }

    @Test
    public void testGetWorkoutDistance_invalidNegativeDistance_case1() {
        WorkoutTracker tracker = new WorkoutTracker();
        float result = tracker.getWorkoutDistance(-100.0f);
        assertEquals(-1.0f, result, 0.001f);
    }

    @Test
    public void testGetWorkoutDistance_invalidNegativeDistance_case2() {
        WorkoutTracker tracker = new WorkoutTracker();
        float result = tracker.getWorkoutDistance(-0.1f);
        assertEquals(-1.0f, result, 0.001f);
    }

    @Test
    public void testGetWorkoutDistance_invalidZeroDistance_case1() {
        WorkoutTracker tracker = new WorkoutTracker();
        float result = tracker.getWorkoutDistance(0.0f);
        assertEquals(-1.0f, result, 0.001f);
    }

    @Test
    public void testGetWorkoutDistance_boundaryMinimumDistance_case1() {
        WorkoutTracker tracker = new WorkoutTracker();
        float result = tracker.getWorkoutDistance(0.1f);
        assertEquals(0.1f, result, 0.001f);
    }

    @Test
    public void testGetWorkoutDistance_boundaryMaximumDistance_case1() {
        WorkoutTracker tracker = new WorkoutTracker();
        float result = tracker.getWorkoutDistance(100.0f);
        assertEquals(100.0f, result, 0.001f);
    }

    @Test
    public void testGetCaloriesBurned_validCalories_case1() {
        WorkoutTracker tracker = new WorkoutTracker();
        int result = tracker.getCaloriesBurned(300);
        assertEquals(300, result);
    }

    @Test
    public void testGetCaloriesBurned_validCalories_case2() {
        WorkoutTracker tracker = new WorkoutTracker();
        int result = tracker.getCaloriesBurned(2500);
        assertTrue(result >= 1 && result <= 5000);
    }

    @Test
    public void testGetCaloriesBurned_validCalories_case3() {
        WorkoutTracker tracker = new WorkoutTracker();
        int result = tracker.getCaloriesBurned(4999);
        assertTrue(result >= 1 && result <= 5000);
    }

    @Test
    public void testGetCaloriesBurned_invalidZeroCalories_case1() {
        WorkoutTracker tracker = new WorkoutTracker();
        int result = tracker.getCaloriesBurned(0);
        assertEquals(-1, result);
    }

    @Test
    public void testGetCaloriesBurned_invalidNegativeCalories_case1() {
        WorkoutTracker tracker = new WorkoutTracker();
        int result = tracker.getCaloriesBurned(-5000);
        assertEquals(-1, result);
    }

    @Test
    public void testGetCaloriesBurned_invalidNegativeCalories_case2() {
        WorkoutTracker tracker = new WorkoutTracker();
        int result = tracker.getCaloriesBurned(-1);
        assertEquals(-1, result);
    }

    @Test
    public void testGetCaloriesBurned_boundaryMinimumCalories_case1() {
        WorkoutTracker tracker = new WorkoutTracker();
        int result = tracker.getCaloriesBurned(1);
        assertEquals(1, result);
    }

    @Test
    public void testGetCaloriesBurned_boundaryMaximumCalories_case1() {
        WorkoutTracker tracker = new WorkoutTracker();
        int result = tracker.getCaloriesBurned(5000);
        assertEquals(5000, result);
    }

    @Test
    public void testGetHeartRate_validHeartRate_case1() {
        WorkoutTracker tracker = new WorkoutTracker();
        int result = tracker.getHeartRate(120);
        assertEquals(120, result);
    }

    @Test
    public void testGetHeartRate_validHeartRate_case2() {
        WorkoutTracker tracker = new WorkoutTracker();
        int result = tracker.getHeartRate(80);
        assertTrue(result >= 40 && result <= 220);
    }

    @Test
    public void testGetHeartRate_validHeartRate_case3() {
        WorkoutTracker tracker = new WorkoutTracker();
        int result = tracker.getHeartRate(180);
        assertTrue(result >= 40 && result <= 220);
    }

    @Test
    public void testGetHeartRate_invalidHeartRateTooLow_case1() {
        WorkoutTracker tracker = new WorkoutTracker();
        int result = tracker.getHeartRate(0);
        assertEquals(-1, result);
    }

    @Test
    public void testGetHeartRate_invalidHeartRateTooLow_case2() {
        WorkoutTracker tracker = new WorkoutTracker();
        int result = tracker.getHeartRate(39);
        assertEquals(-1, result);
    }

    @Test
    public void testGetHeartRate_invalidHeartRateTooHigh_case1() {
        WorkoutTracker tracker = new WorkoutTracker();
        int result = tracker.getHeartRate(221);
        assertEquals(-1, result);
    }

    @Test
    public void testGetHeartRate_invalidHeartRateTooHigh_case2() {
        WorkoutTracker tracker = new WorkoutTracker();
        int result = tracker.getHeartRate(300);
        assertEquals(-1, result);
    }

    @Test
    public void testGetHeartRate_boundaryMinimumHeartRate_case1() {
        WorkoutTracker tracker = new WorkoutTracker();
        int result = tracker.getHeartRate(40);
        assertEquals(40, result);
    }

    @Test
    public void testGetHeartRate_boundaryMaximumHeartRate_case1() {
        WorkoutTracker tracker = new WorkoutTracker();
        int result = tracker.getHeartRate(220);
        assertEquals(220, result);
    }

    @Test
    public void testGetWorkoutHistory_validUserWithHistory_case1() {
        WorkoutTracker tracker = new WorkoutTracker();
        String result = tracker.getWorkoutHistory(1);
        assertNotNull(result);
        assertTrue(result.contains("Workout history found"));
    }

    @Test
    public void testGetWorkoutHistory_validUserWithHistory_case2() {
        WorkoutTracker tracker = new WorkoutTracker();
        String result = tracker.getWorkoutHistory(5000);
        assertNotNull(result);
        assertTrue(result.contains("Workout history found"));
    }

    @Test
    public void testGetWorkoutHistory_validUserWithHistory_case3() {
        WorkoutTracker tracker = new WorkoutTracker();
        String result = tracker.getWorkoutHistory(9999);
        assertNotNull(result);
        assertTrue(result.contains("Workout history found"));
    }

    @Test
    public void testGetWorkoutHistory_invalidUserIdZero_case1() {
        WorkoutTracker tracker = new WorkoutTracker();
        String result = tracker.getWorkoutHistory(0);
        assertNotNull(result);
        assertTrue(result.contains("Invalid user ID"));
    }

    @Test
    public void testGetWorkoutHistory_invalidNegativeUserId_case1() {
        WorkoutTracker tracker = new WorkoutTracker();
        String result = tracker.getWorkoutHistory(-1000);
        assertNotNull(result);
        assertTrue(result.contains("Invalid user ID"));
    }

    @Test
    public void testGetWorkoutHistory_invalidNegativeUserId_case2() {
        WorkoutTracker tracker = new WorkoutTracker();
        String result = tracker.getWorkoutHistory(-1);
        assertNotNull(result);
        assertTrue(result.contains("Invalid user ID"));
    }

    @Test
    public void testGetWorkoutHistory_boundaryMinimumUserId_case1() {
        WorkoutTracker tracker = new WorkoutTracker();
        String result = tracker.getWorkoutHistory(1);
        assertNotNull(result);
        assertTrue(result.contains("Workout history found"));
    }

    @Test
    public void testGetWorkoutHistory_boundaryMaximumUserId_case1() {
        WorkoutTracker tracker = new WorkoutTracker();
        String result = tracker.getWorkoutHistory(10000);
        assertNotNull(result);
        assertTrue(result.contains("Workout history found"));
    }

    @Test
    public void testUpdateFitnessProgress_validProgressUpdate_case1() {
        WorkoutTracker tracker = new WorkoutTracker();
        boolean result = tracker.updateFitnessProgress(1, 1, 0.1f);
        assertTrue(result);
    }

    @Test
    public void testUpdateFitnessProgress_validProgressUpdate_case2() {
        WorkoutTracker tracker = new WorkoutTracker();
        boolean result = tracker.updateFitnessProgress(5000, 2500, 50.0f);
        assertTrue(result);
    }

    @Test
    public void testUpdateFitnessProgress_validProgressUpdate_case3() {
        WorkoutTracker tracker = new WorkoutTracker();
        boolean result = tracker.updateFitnessProgress(10000, 5000, 100.0f);
        assertTrue(result);
    }

    @Test
    public void testUpdateFitnessProgress_invalidUserId_case1() {
        WorkoutTracker tracker = new WorkoutTracker();
        boolean result = tracker.updateFitnessProgress(-100, 100, 1.0f);
        assertFalse(result);
    }

    @Test
    public void testUpdateFitnessProgress_invalidUserId_case2() {
        WorkoutTracker tracker = new WorkoutTracker();
        boolean result = tracker.updateFitnessProgress(0, 500, 10.0f);
        assertFalse(result);
    }

    @Test
    public void testUpdateFitnessProgress_invalidNegativeCaloriesUpdate_case1() {
        WorkoutTracker tracker = new WorkoutTracker();
        boolean result = tracker.updateFitnessProgress(1, -500, 1.0f);
        assertFalse(result);
    }

    @Test
    public void testUpdateFitnessProgress_invalidNegativeCaloriesUpdate_case2() {
        WorkoutTracker tracker = new WorkoutTracker();
        boolean result = tracker.updateFitnessProgress(100, 0, 10.0f);
        assertFalse(result);
    }

    @Test
    public void testUpdateFitnessProgress_invalidNegativeDistanceUpdate_case1() {
        WorkoutTracker tracker = new WorkoutTracker();
        boolean result = tracker.updateFitnessProgress(1, 100, -50.0f);
        assertFalse(result);
    }

    @Test
    public void testUpdateFitnessProgress_invalidNegativeDistanceUpdate_case2() {
        WorkoutTracker tracker = new WorkoutTracker();
        boolean result = tracker.updateFitnessProgress(100, 500, 0.0f);
        assertFalse(result);
    }

    @Test
    public void testUpdateFitnessProgress_boundaryMinimumCaloriesUpdate_case1() {
        WorkoutTracker tracker = new WorkoutTracker();
        boolean result = tracker.updateFitnessProgress(1, 1, 0.1f);
        assertTrue(result);
    }

    @Test
    public void testUpdateFitnessProgress_boundaryMaximumDistanceUpdate_case1() {
        WorkoutTracker tracker = new WorkoutTracker();
        boolean result = tracker.updateFitnessProgress(1, 500, 100.0f);
        assertTrue(result);
    }

    @Test
    public void testIsValidWorkoutType_validWorkoutType_case1() {
        WorkoutTracker tracker = new WorkoutTracker();
        boolean result = tracker.isValidWorkoutType("Running");
        assertTrue(result);
    }

    @Test
    public void testIsValidWorkoutType_validWorkoutType_case2() {
        WorkoutTracker tracker = new WorkoutTracker();
        boolean result = tracker.isValidWorkoutType("Cycling");
        assertTrue(result);
    }

    @Test
    public void testIsValidWorkoutType_validWorkoutType_case3() {
        WorkoutTracker tracker = new WorkoutTracker();
        boolean result = tracker.isValidWorkoutType("Swimming");
        assertTrue(result);
    }

    @Test
    public void testIsValidWorkoutType_invalidEmptyWorkoutType_case1() {
        WorkoutTracker tracker = new WorkoutTracker();
        boolean result = tracker.isValidWorkoutType("");
        assertFalse(result);
    }

    @Test
    public void testIsValidWorkoutType_invalidNullWorkoutType_case1() {
        WorkoutTracker tracker = new WorkoutTracker();
        boolean result = tracker.isValidWorkoutType(null);
        assertFalse(result);
    }

    @Test
    public void testIsValidWorkoutType_invalidNumericWorkoutType_case1() {
        WorkoutTracker tracker = new WorkoutTracker();
        boolean result = tracker.isValidWorkoutType("12345");
        assertFalse(result);
    }

    @Test
    public void testIsValidWorkoutType_invalidNumericWorkoutType_case2() {
        WorkoutTracker tracker = new WorkoutTracker();
        boolean result = tracker.isValidWorkoutType("99999");
        assertFalse(result);
    }

    @Test
    public void testIsValidWorkoutType_boundarySingleCharWorkoutType_case1() {
        WorkoutTracker tracker = new WorkoutTracker();
        boolean result = tracker.isValidWorkoutType("R");
        assertFalse(result);
    }
}