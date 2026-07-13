import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class QuizManagerTest {

    @Test
    public void testCreateQuiz_validQuizCreation() {
        QuizManager quizManager = new QuizManager();
        boolean result = quizManager.createQuiz("Midterm Quiz", "Chapter 1 to 5", 1);
        assertTrue(result);
    }

    @Test
    public void testCreateQuiz_invalidEmptyTitle() {
        QuizManager quizManager = new QuizManager();
        boolean result = quizManager.createQuiz("", "Chapter 1 to 5", 1);
        assertFalse(result);
    }

    @Test
    public void testCreateQuiz_invalidEmptyDescription() {
        QuizManager quizManager = new QuizManager();
        boolean result = quizManager.createQuiz("Midterm Quiz", "", 1);
        assertFalse(result);
    }

    @Test
    public void testCreateQuiz_invalidZeroQuestions() {
        QuizManager quizManager = new QuizManager();
        boolean result = quizManager.createQuiz("Midterm Quiz", "Chapter 1 to 5", 0);
        assertFalse(result);
    }

    @Test
    public void testCreateQuiz_invalidNegativeQuestions() {
        QuizManager quizManager = new QuizManager();
        boolean result = quizManager.createQuiz("Midterm Quiz", "Chapter 1 to 5", -1);
        assertFalse(result);
    }

    @Test
    public void testCreateQuiz_boundaryMinimumQuestions() {
        QuizManager quizManager = new QuizManager();
        boolean result = quizManager.createQuiz("Midterm Quiz", "Chapter 1 to 5", 1);
        assertTrue(result);
    }

    @Test
    public void testCreateQuiz_boundaryMaximumQuestions() {
        QuizManager quizManager = new QuizManager();
        boolean result = quizManager.createQuiz("Midterm Quiz", "Chapter 1 to 5", 100);
        assertTrue(result);
    }

    @Test
    public void testCreateQuiz_invalidExceedsMaximumQuestions() {
        QuizManager quizManager = new QuizManager();
        boolean result = quizManager.createQuiz("Midterm Quiz", "Chapter 1 to 5", 101);
        assertFalse(result);
    }

    @Test
    public void testAddQuestionToQuiz_validAddQuestion() {
        QuizManager quizManager = new QuizManager();
        boolean result = quizManager.addQuestionToQuiz(1, "What is Java?", "multiple_choice");
        assertTrue(result);
    }

    @Test
    public void testAddQuestionToQuiz_invalidQuizIdZero() {
        QuizManager quizManager = new QuizManager();
        boolean result = quizManager.addQuestionToQuiz(0, "What is Java?", "multiple_choice");
        assertFalse(result);
    }

    @Test
    public void testAddQuestionToQuiz_invalidNegativeQuizId() {
        QuizManager quizManager = new QuizManager();
        boolean result = quizManager.addQuestionToQuiz(-1, "What is Java?", "multiple_choice");
        assertFalse(result);
    }

    @Test
    public void testAddQuestionToQuiz_invalidEmptyQuestionText() {
        QuizManager quizManager = new QuizManager();
        boolean result = quizManager.addQuestionToQuiz(1, "", "multiple_choice");
        assertFalse(result);
    }

    @Test
    public void testAddQuestionToQuiz_invalidEmptyQuestionType() {
        QuizManager quizManager = new QuizManager();
        boolean result = quizManager.addQuestionToQuiz(1, "What is Java?", "");
        assertFalse(result);
    }

    @Test
    public void testAddQuestionToQuiz_invalidUnknownQuestionType() {
        QuizManager quizManager = new QuizManager();
        boolean result = quizManager.addQuestionToQuiz(1, "What is Java?", "unknown_type");
        assertFalse(result);
    }

    @Test
    public void testAddQuestionToQuiz_boundaryMinimumQuizId() {
        QuizManager quizManager = new QuizManager();
        boolean result = quizManager.addQuestionToQuiz(1, "What is Java?", "multiple_choice");
        assertTrue(result);
    }

    @Test
    public void testSetQuizPassingScore_validPassingScore() {
        QuizManager quizManager = new QuizManager();
        boolean result = quizManager.setQuizPassingScore(1, 70.0f);
        assertTrue(result);
    }

    @Test
    public void testSetQuizPassingScore_invalidNegativePassingScore() {
        QuizManager quizManager = new QuizManager();
        boolean result = quizManager.setQuizPassingScore(1, -25.0f);
        assertFalse(result);
    }

    @Test
    public void testSetQuizPassingScore_invalidScoreExceeds100() {
        QuizManager quizManager = new QuizManager();
        boolean result = quizManager.setQuizPassingScore(1, 150.0f);
        assertFalse(result);
    }

    @Test
    public void testSetQuizPassingScore_boundaryMinimumPassingScore() {
        QuizManager quizManager = new QuizManager();
        boolean result = quizManager.setQuizPassingScore(1, 0.0f);
        assertTrue(result);
    }

    @Test
    public void testSetQuizPassingScore_boundaryMaximumPassingScore() {
        QuizManager quizManager = new QuizManager();
        boolean result = quizManager.setQuizPassingScore(1, 100.0f);
        assertTrue(result);
    }

    @Test
    public void testSetQuizPassingScore_invalidQuizIdZero() {
        QuizManager quizManager = new QuizManager();
        boolean result = quizManager.setQuizPassingScore(0, 70.0f);
        assertFalse(result);
    }

    @Test
    public void testPublishQuiz_validPublishQuiz() {
        QuizManager quizManager = new QuizManager();
        boolean result = quizManager.publishQuiz(1, 1);
        assertTrue(result);
    }

    @Test
    public void testPublishQuiz_invalidQuizIdZero() {
        QuizManager quizManager = new QuizManager();
        boolean result = quizManager.publishQuiz(0, 1);
        assertFalse(result);
    }

    @Test
    public void testPublishQuiz_invalidNegativeQuizId() {
        QuizManager quizManager = new QuizManager();
        boolean result = quizManager.publishQuiz(-1, 1);
        assertFalse(result);
    }

    @Test
    public void testPublishQuiz_invalidInstructorIdZero() {
        QuizManager quizManager = new QuizManager();
        boolean result = quizManager.publishQuiz(1, 0);
        assertFalse(result);
    }

    @Test
    public void testPublishQuiz_invalidNegativeInstructorId() {
        QuizManager quizManager = new QuizManager();
        boolean result = quizManager.publishQuiz(1, -1);
        assertFalse(result);
    }

    @Test
    public void testPublishQuiz_boundaryMinimumQuizId() {
        QuizManager quizManager = new QuizManager();
        boolean result = quizManager.publishQuiz(1, 1);
        assertTrue(result);
    }

    @Test
    public void testPublishQuiz_boundaryMinimumInstructorId() {
        QuizManager quizManager = new QuizManager();
        boolean result = quizManager.publishQuiz(1, 1);
        assertTrue(result);
    }

    @Test
    public void testIsQuizTitleValid_validTitle() {
        QuizManager quizManager = new QuizManager();
        boolean result = quizManager.isQuizTitleValid("Midterm Exam");
        assertTrue(result);
    }

    @Test
    public void testIsQuizTitleValid_invalidEmptyTitle() {
        QuizManager quizManager = new QuizManager();
        boolean result = quizManager.isQuizTitleValid("");
        assertFalse(result);
    }

    @Test
    public void testIsQuizTitleValid_invalidWhitespaceOnlyTitle() {
        QuizManager quizManager = new QuizManager();
        boolean result = quizManager.isQuizTitleValid("   ");
        assertFalse(result);
    }

    @Test
    public void testIsQuizTitleValid_boundarySingleCharacterTitle() {
        QuizManager quizManager = new QuizManager();
        boolean result = quizManager.isQuizTitleValid("A");
        assertTrue(result);
    }

    @Test
    public void testIsQuizTitleValid_boundaryMaximumLengthTitle() {
        QuizManager quizManager = new QuizManager();
        boolean result = quizManager.isQuizTitleValid("A very long quiz title that reaches the maximum allowed length limit");
        assertTrue(result);
    }

    @Test
    public void testIsQuizTitleValid_invalidExceedsMaximumLengthTitle() {
        QuizManager quizManager = new QuizManager();
        boolean result = quizManager.isQuizTitleValid("A very long quiz title that exceeds the maximum allowed character length limit set by the system");
        assertFalse(result);
    }

    @Test
    public void testDeleteQuiz_validDeleteQuiz() {
        QuizManager quizManager = new QuizManager();
        boolean result = quizManager.deleteQuiz(1, 1);
        assertTrue(result);
    }

    @Test
    public void testDeleteQuiz_invalidQuizIdZero() {
        QuizManager quizManager = new QuizManager();
        boolean result = quizManager.deleteQuiz(0, 1);
        assertFalse(result);
    }

    @Test
    public void testDeleteQuiz_invalidNegativeQuizId() {
        QuizManager quizManager = new QuizManager();
        boolean result = quizManager.deleteQuiz(-1, 1);
        assertFalse(result);
    }

    @Test
    public void testDeleteQuiz_invalidInstructorIdZero() {
        QuizManager quizManager = new QuizManager();
        boolean result = quizManager.deleteQuiz(1, 0);
        assertFalse(result);
    }

    @Test
    public void testDeleteQuiz_invalidNegativeInstructorId() {
        QuizManager quizManager = new QuizManager();
        boolean result = quizManager.deleteQuiz(1, -1);
        assertFalse(result);
    }

    @Test
    public void testDeleteQuiz_boundaryMinimumIds() {
        QuizManager quizManager = new QuizManager();
        boolean result = quizManager.deleteQuiz(1, 1);
        assertTrue(result);
    }
}