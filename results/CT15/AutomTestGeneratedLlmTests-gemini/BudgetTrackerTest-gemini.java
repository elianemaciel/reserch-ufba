package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BudgetTrackerTest {

    @Test
    public void testCalculateBudgetExpenditure_ValidExpenditure() {
        BudgetTracker budgetTracker = new BudgetTracker();
        double result = budgetTracker.calculateBudgetExpenditure(10.0, 50.0);
        assertEquals(500.0, result, 0.001);
    }

    @Test
    public void testCalculateBudgetExpenditure_InvalidNegativeHours() {
        BudgetTracker budgetTracker = new BudgetTracker();
        double result = budgetTracker.calculateBudgetExpenditure(-10.0, 50.0);
        assertEquals(-1.0, result, 0.001);
    }

    @Test
    public void testCalculateBudgetExpenditure_BoundaryZeroHours() {
        BudgetTracker budgetTracker = new BudgetTracker();
        double result = budgetTracker.calculateBudgetExpenditure(0.0, 50.0);
        assertEquals(0.0, result, 0.001);
    }
}