package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GradeBookTest {

    @Test
    public void testAssignGrade_ExcellentGrade() {
        GradeBook gradeBook = new GradeBook();
        char result = gradeBook.assignGrade(95.0);
        assertEquals('A', result);
    }

    @Test
    public void testAssignGrade_FailingGrade() {
        GradeBook gradeBook = new GradeBook();
        char result = gradeBook.assignGrade(50.0);
        assertEquals('F', result);
    }

    @Test
    public void testAssignGrade_InvalidScoreNegative() {
        GradeBook gradeBook = new GradeBook();
        char result = gradeBook.assignGrade(-10.0);
        assertEquals('X', result);
    }
}