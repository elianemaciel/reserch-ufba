import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class PaymentCalculatorTest {

    @Test
    public void testCalculateMonthlyPayment_validStandardLoan_case1() {
        PaymentCalculator calculator = new PaymentCalculator();
        double result = calculator.calculateMonthlyPayment(20000.0, 5.5f, 48);
        assertEquals(350.0, result, 1.0);
    }

    @Test
    public void testCalculateMonthlyPayment_validStandardLoan_case2() {
        PaymentCalculator calculator = new PaymentCalculator();
        double result = calculator.calculateMonthlyPayment(30000.0, 7.0f, 36);
        assertEquals(350.0, result, 1.0);
    }

    @Test
    public void testCalculateMonthlyPayment_validStandardLoan_case3() {
        PaymentCalculator calculator = new PaymentCalculator();
        double result = calculator.calculateMonthlyPayment(15000.0, 9.9f, 60);
        assertEquals(350.0, result, 1.0);
    }

    @Test
    public void testCalculateMonthlyPayment_invalidZeroLoanAmount() {
        PaymentCalculator calculator = new PaymentCalculator();
        double result = calculator.calculateMonthlyPayment(0.0, 5.5f, 36);
        assertEquals(-1.0, result, 0.001);
    }

    @Test
    public void testCalculateMonthlyPayment_invalidNegativeLoanAmount_case1() {
        PaymentCalculator calculator = new PaymentCalculator();
        double result = calculator.calculateMonthlyPayment(-20000.0, 5.5f, 36);
        assertEquals(-1.0, result, 0.001);
    }

    @Test
    public void testCalculateMonthlyPayment_invalidNegativeLoanAmount_case2() {
        PaymentCalculator calculator = new PaymentCalculator();
        double result = calculator.calculateMonthlyPayment(-1.0, 9.9f, 60);
        assertEquals(-1.0, result, 0.001);
    }

    @Test
    public void testCalculateMonthlyPayment_invalidNegativeInterestRate_case1() {
        PaymentCalculator calculator = new PaymentCalculator();
        double result = calculator.calculateMonthlyPayment(20000.0, -5.0f, 36);
        assertEquals(-1.0, result, 0.001);
    }

    @Test
    public void testCalculateMonthlyPayment_invalidNegativeInterestRate_case2() {
        PaymentCalculator calculator = new PaymentCalculator();
        double result = calculator.calculateMonthlyPayment(30000.0, -0.1f, 48);
        assertEquals(-1.0, result, 0.001);
    }

    @Test
    public void testCalculateMonthlyPayment_invalidZeroLoanTerm() {
        PaymentCalculator calculator = new PaymentCalculator();
        double result = calculator.calculateMonthlyPayment(20000.0, 5.5f, 0);
        assertEquals(-1.0, result, 0.001);
    }

    @Test
    public void testCalculateMonthlyPayment_boundaryMinimumLoanAmount() {
        PaymentCalculator calculator = new PaymentCalculator();
        double result = calculator.calculateMonthlyPayment(1000.0, 5.5f, 12);
        assertEquals(85.0, result, 1.0);
    }

    @Test
    public void testCalculateMonthlyPayment_boundaryMaximumLoanTerm() {
        PaymentCalculator calculator = new PaymentCalculator();
        double result = calculator.calculateMonthlyPayment(10000.0, 5.5f, 84);
        assertEquals(200.0, result, 1.0);
    }

    @Test
    public void testCalculateMonthlyPayment_validZeroInterestRate() {
        PaymentCalculator calculator = new PaymentCalculator();
        double result = calculator.calculateMonthlyPayment(10000.0, 0.0f, 24);
        assertEquals(416.67, result, 0.01);
    }

    @Test
    public void testCalculateTotalCostOfOwnership_validStandardOwnershipCost_case1() {
        PaymentCalculator calculator = new PaymentCalculator();
        double result = calculator.calculateTotalCostOfOwnership(400.0, 48, 5000.0);
        assertEquals(25000.0, result, 1.0);
    }

    @Test
    public void testCalculateTotalCostOfOwnership_validStandardOwnershipCost_case2() {
        PaymentCalculator calculator = new PaymentCalculator();
        double result = calculator.calculateTotalCostOfOwnership(500.0, 36, 3000.0);
        assertEquals(25000.0, result, 1.0);
    }

    @Test
    public void testCalculateTotalCostOfOwnership_validStandardOwnershipCost_case3() {
        PaymentCalculator calculator = new PaymentCalculator();
        double result = calculator.calculateTotalCostOfOwnership(300.0, 60, 7000.0);
        assertEquals(25000.0, result, 1.0);
    }

    @Test
    public void testCalculateTotalCostOfOwnership_validZeroDownPayment_case1() {
        PaymentCalculator calculator = new PaymentCalculator();
        double result = calculator.calculateTotalCostOfOwnership(300.0, 60, 0.0);
        assertEquals(18000.0, result, 1.0);
    }

    @Test
    public void testCalculateTotalCostOfOwnership_validZeroDownPayment_case2() {
        PaymentCalculator calculator = new PaymentCalculator();
        double result = calculator.calculateTotalCostOfOwnership(450.0, 40, 0.0);
        assertEquals(18000.0, result, 1.0);
    }

    @Test
    public void testCalculateTotalCostOfOwnership_invalidNegativeMonthlyPayment_case1() {
        PaymentCalculator calculator = new PaymentCalculator();
        double result = calculator.calculateTotalCostOfOwnership(-400.0, 48, 5000.0);
        assertEquals(-1.0, result, 0.001);
    }

    @Test
    public void testCalculateTotalCostOfOwnership_invalidNegativeMonthlyPayment_case2() {
        PaymentCalculator calculator = new PaymentCalculator();
        double result = calculator.calculateTotalCostOfOwnership(-1.0, 36, 3000.0);
        assertEquals(-1.0, result, 0.001);
    }

    @Test
    public void testCalculateTotalCostOfOwnership_invalidNegativeDownPayment_case1() {
        PaymentCalculator calculator = new PaymentCalculator();
        double result = calculator.calculateTotalCostOfOwnership(400.0, 48, -2000.0);
        assertEquals(-1.0, result, 0.001);
    }

    @Test
    public void testCalculateTotalCostOfOwnership_invalidNegativeDownPayment_case2() {
        PaymentCalculator calculator = new PaymentCalculator();
        double result = calculator.calculateTotalCostOfOwnership(500.0, 36, -1.0);
        assertEquals(-1.0, result, 0.001);
    }

    @Test
    public void testCalculateTotalCostOfOwnership_invalidZeroLoanTerm() {
        PaymentCalculator calculator = new PaymentCalculator();
        double result = calculator.calculateTotalCostOfOwnership(400.0, 0, 5000.0);
        assertEquals(-1.0, result, 0.001);
    }

    @Test
    public void testCalculateTotalCostOfOwnership_boundaryMinimumLoanTerm() {
        PaymentCalculator calculator = new PaymentCalculator();
        double result = calculator.calculateTotalCostOfOwnership(200.0, 12, 1000.0);
        assertEquals(3400.0, result, 1.0);
    }

    @Test
    public void testCalculateTotalCostOfOwnership_boundaryMaximumLoanTerm() {
        PaymentCalculator calculator = new PaymentCalculator();
        double result = calculator.calculateTotalCostOfOwnership(800.0, 84, 200.0);
        assertEquals(67200.0, result, 1.0);
    }

    @Test
    public void testRecalculateMonthlyPayment_validExtendedLoanTerm_case1() {
        PaymentCalculator calculator = new PaymentCalculator();
        double result = calculator.recalculateMonthlyPayment(20000.0, 72, 5.5f);
        assertEquals(250.0, result, 1.0);
    }

    @Test
    public void testRecalculateMonthlyPayment_validExtendedLoanTerm_case2() {
        PaymentCalculator calculator = new PaymentCalculator();
        double result = calculator.recalculateMonthlyPayment(30000.0, 84, 7.0f);
        assertEquals(250.0, result, 1.0);
    }

    @Test
    public void testRecalculateMonthlyPayment_validExtendedLoanTerm_case3() {
        PaymentCalculator calculator = new PaymentCalculator();
        double result = calculator.recalculateMonthlyPayment(15000.0, 61, 9.9f);
        assertEquals(250.0, result, 1.0);
    }

    @Test
    public void testRecalculateMonthlyPayment_validShortenedLoanTerm_case1() {
        PaymentCalculator calculator = new PaymentCalculator();
        double result = calculator.recalculateMonthlyPayment(20000.0, 24, 5.5f);
        assertEquals(500.0, result, 1.0);
    }

    @Test
    public void testRecalculateMonthlyPayment_validShortenedLoanTerm_case2() {
        PaymentCalculator calculator = new PaymentCalculator();
        double result = calculator.recalculateMonthlyPayment(30000.0, 12, 2.9f);
        assertEquals(500.0, result, 1.0);
    }

    @Test
    public void testRecalculateMonthlyPayment_validShortenedLoanTerm_case3() {
        PaymentCalculator calculator = new PaymentCalculator();
        double result = calculator.recalculateMonthlyPayment(15000.0, 36, 9.9f);
        assertEquals(500.0, result, 1.0);
    }

    @Test
    public void testRecalculateMonthlyPayment_invalidNegativeLoanAmount_case1() {
        PaymentCalculator calculator = new PaymentCalculator();
        double result = calculator.recalculateMonthlyPayment(-20000.0, 36, 5.5f);
        assertEquals(-1.0, result, 0.001);
    }

    @Test
    public void testRecalculateMonthlyPayment_invalidNegativeLoanAmount_case2() {
        PaymentCalculator calculator = new PaymentCalculator();
        double result = calculator.recalculateMonthlyPayment(-1.0, 60, 9.9f);
        assertEquals(-1.0, result, 0.001);
    }

    @Test
    public void testRecalculateMonthlyPayment_invalidZeroLoanTerm() {
        PaymentCalculator calculator = new PaymentCalculator();
        double result = calculator.recalculateMonthlyPayment(20000.0, 0, 5.5f);
        assertEquals(-1.0, result, 0.001);
    }

    @Test
    public void testRecalculateMonthlyPayment_invalidExcessiveInterestRate_case1() {
        PaymentCalculator calculator = new PaymentCalculator();
        double result = calculator.recalculateMonthlyPayment(20000.0, 36, 150.0f);
        assertEquals(-1.0, result, 0.001);
    }

    @Test
    public void testRecalculateMonthlyPayment_invalidExcessiveInterestRate_case2() {
        PaymentCalculator calculator = new PaymentCalculator();
        double result = calculator.recalculateMonthlyPayment(30000.0, 48, 999.9f);
        assertEquals(-1.0, result, 0.001);
    }

    @Test
    public void testRecalculateMonthlyPayment_boundaryMinimumLoanTerm() {
        PaymentCalculator calculator = new PaymentCalculator();
        double result = calculator.recalculateMonthlyPayment(10000.0, 12, 2.9f);
        assertEquals(850.0, result, 1.0);
    }

    @Test
    public void testRecalculateMonthlyPayment_boundaryMaximumLoanTerm() {
        PaymentCalculator calculator = new PaymentCalculator();
        double result = calculator.recalculateMonthlyPayment(10000.0, 84, 2.9f);
        assertEquals(150.0, result, 1.0);
    }
}