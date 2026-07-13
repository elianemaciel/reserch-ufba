import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class AssessmentManagerTest {

    @Test
    public void testCreateAssessment_validTimedAssessment() {
        AssessmentManager assessmentManager = new AssessmentManager();
        boolean result = assessmentManager.createAssessment("Final Assessment", 60, true);
        assertTrue(result);
    }

    @Test
    public void testCreateAssessment_validUntimedAssessment() {
        AssessmentManager assessmentManager = new AssessmentManager();
        boolean result = assessmentManager.createAssessment("Final Assessment", 0, false);
        assertTrue(result);
    }

    @Test
    public void testCreateAssessment_invalidEmptyTitle() {
        AssessmentManager assessmentManager = new AssessmentManager();
        boolean result = assessmentManager.createAssessment("", 60, true);
        assertFalse(result);
    }

    @Test
    public void testCreateAssessment_invalidNegativeDuration() {
        AssessmentManager assessmentManager = new AssessmentManager();
        boolean result = assessmentManager.createAssessment("Final Assessment", -30, true);
        assertFalse(result);
    }

    @Test
    public void testCreateAssessment_boundaryMinimumDuration() {
        AssessmentManager assessmentManager = new AssessmentManager();
        boolean result = assessmentManager.createAssessment("Final Assessment", 1, true);
        assertTrue(result);
    }

    @Test
    public void testCreateAssessment_boundaryMaximumDuration() {
        AssessmentManager assessmentManager = new AssessmentManager();
        boolean result = assessmentManager.createAssessment("Final Assessment", 180, true);
        assertTrue(result);
    }

    @Test
    public void testCreateAssessment_invalidExceedsMaximumDuration() {
        AssessmentManager assessmentManager = new AssessmentManager();
        boolean result = assessmentManager.createAssessment("Final Assessment", 181, true);
        assertFalse(result);
    }

    @Test
    public void testGetQuizScore_validQuizScore() {
        AssessmentManager assessmentManager = new AssessmentManager();
        float result = assessmentManager.getQuizScore(1, 1);
        assertEquals(75.0f, result, 0.001f);
    }

    @Test
    public void testGetQuizScore_invalidQuizIdZero() {
        AssessmentManager assessmentManager = new AssessmentManager();
        float result = assessmentManager.getQuizScore(0, 1);
        assertEquals(-1.0f, result, 0.001f);
    }

    @Test
    public void testGetQuizScore_invalidNegativeQuizId() {
        AssessmentManager assessmentManager = new AssessmentManager();
        float result = assessmentManager.getQuizScore(-1, 1);
        assertEquals(-1.0f, result, 0.001f);
    }

    @Test
    public void testGetQuizScore_invalidStudentIdZero() {
        AssessmentManager assessmentManager = new AssessmentManager();
        float result = assessmentManager.getQuizScore(1, 0);
        assertEquals(-1.0f, result, 0.001f);
    }

    @Test
    public void testGetQuizScore_invalidNegativeStudentId() {
        AssessmentManager assessmentManager = new AssessmentManager();
        float result = assessmentManager.getQuizScore(1, -1);
        assertEquals(-1.0f, result, 0.001f);
    }

    @Test
    public void testGetQuizScore_boundaryMinimumScore() {
        AssessmentManager assessmentManager = new AssessmentManager();
        float result = assessmentManager.getQuizScore(1, 1);
        assertEquals(0.0f, result, 0.001f);
    }
}