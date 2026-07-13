package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FinancingCalculatorTest {

    @Test
    public void testCalculateInterestRate_ExcellentCredit() {
        FinancingCalculator calculator = new FinancingCalculator();
        double result = calculator.calculateInterestRate(800);
        assertEquals(3.5, result, 0.001);
    }

    @Test
    public void testCalculateInterestRate_GoodCredit() {
        FinancingCalculator calculator = new FinancingCalculator();
        double result = calculator.calculateInterestRate(700);
        assertEquals(5.5, result, 0.001);
    }

    @Test
    public void testCalculateInterestRate_PoorCredit() {
        FinancingCalculator calculator = new FinancingCalculator();
        double result = calculator.calculateInterestRate(450);
        assertEquals(12.0, result, 0.001);
    }

    @Test
    public void testCalculateInterestRate_InvalidCreditTooLow() {
        FinancingCalculator calculator = new FinancingCalculator();
        double result = calculator.calculateInterestRate(150);
        assertEquals(-1.0, result, 0.001);
    }

    @Test
    public void testCalculateInterestRate_InvalidCreditTooHigh() {
        FinancingCalculator calculator = new FinancingCalculator();
        double result = calculator.calculateInterestRate(900);
        assertEquals(-1.0, result, 0.001);
    }

    @Test
    public void testCalculateMonthlyPayment_ValidStandardCalculation() {
        FinancingCalculator calculator = new FinancingCalculator();
        double result = calculator.calculateMonthlyPayment(10000.0, 0.0, 50);
        assertEquals(200.0, result, 0.001);
    }

    @Test
    public void testCalculateMonthlyPayment_InvalidNegativeLoan() {
        FinancingCalculator calculator = new FinancingCalculator();
        double result = calculator.calculateMonthlyPayment(-1000.0, 5.0, 60);
        assertEquals(-1.0, result, 0.001);
    }

    @Test
    public void testCalculateMonthlyPayment_InvalidZeroTerm() {
        FinancingCalculator calculator = new FinancingCalculator();
        double result = calculator.calculateMonthlyPayment(15000.0, 5.0, 0);
        assertEquals(-1.0, result, 0.001);
    }

    @Test
    public void testIsWithinBudget_PaymentWithinBudget() {
        FinancingCalculator calculator = new FinancingCalculator();
        boolean result = calculator.isWithinBudget(800.0, 300.0);
        assertTrue(result);
    }

    @Test
    public void testIsWithinBudget_PaymentExceedsBudget() {
        FinancingCalculator calculator = new FinancingCalculator();
        boolean result = calculator.isWithinBudget(500.0, 600.0);
        assertFalse(result);
    }
}