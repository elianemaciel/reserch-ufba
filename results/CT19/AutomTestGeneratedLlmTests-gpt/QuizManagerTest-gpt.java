import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class QuizManagerTest {

    @Test
    void createQuiz_valid_quiz_creation() {
        QuizManager quizManager = new QuizManager();
        boolean result = quizManager.createQuiz("Quiz 1", 1);
        assertTrue(result);
    }

    @Test
    void createQuiz_invalid_empty_title() {
        QuizManager quizManager = new QuizManager();
        boolean result = quizManager.createQuiz("", 1);
        assertFalse(result);
    }

    @Test
    void createQuiz_invalid_zero_questions() {
        QuizManager quizManager = new QuizManager();
        boolean result = quizManager.createQuiz("Quiz 1", 0);
        assertFalse(result);
    }

    @Test
    void createQuiz_boundary_max_questions() {
        QuizManager quizManager = new QuizManager();
        boolean result = quizManager.createQuiz("Quiz 1", 50);
        assertTrue(result);
    }
}