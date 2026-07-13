package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class QuizValidatorTest {

    @Test
    public void testIsValidQuiz_ValidQuizParameters() {
        QuizValidator validator = new QuizValidator();
        boolean result = validator.isValidQuiz(10, 75.0);
        assertTrue(result);
    }

    @Test
    public void testIsValidQuiz_InvalidQuestionCountLow() {
        QuizValidator validator = new QuizValidator();
        boolean result = validator.isValidQuiz(0, 75.0);
        assertFalse(result);
    }

    @Test
    public void testIsValidQuiz_InvalidPassingScoreHigh() {
        QuizValidator validator = new QuizValidator();
        boolean result = validator.isValidQuiz(10, 120.0);
        assertFalse(result);
    }
}