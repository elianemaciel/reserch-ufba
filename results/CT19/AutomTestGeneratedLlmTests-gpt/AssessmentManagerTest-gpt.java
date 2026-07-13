import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AssessmentManagerTest {

    @Test
    void createAssessment_valid_assessment_creation() {
        AssessmentManager assessmentManager = new AssessmentManager();
        boolean result = assessmentManager.createAssessment("Midterm 1", 0.0f);
        assertTrue(result);
    }

    @Test
    void createAssessment_invalid_empty_name() {
        AssessmentManager assessmentManager = new AssessmentManager();
        boolean result = assessmentManager.createAssessment("", 0.0f);
        assertFalse(result);
    }

    @Test
    void createAssessment_invalid_negative_score() {
        AssessmentManager assessmentManager = new AssessmentManager();
        boolean result = assessmentManager.createAssessment("Midterm 1", -0.1f);
        assertFalse(result);
    }

    @Test
    void createAssessment_boundary_max_score() {
        AssessmentManager assessmentManager = new AssessmentManager();
        boolean result = assessmentManager.createAssessment("Midterm 1", 100.0f);
        assertTrue(result);
    }
}