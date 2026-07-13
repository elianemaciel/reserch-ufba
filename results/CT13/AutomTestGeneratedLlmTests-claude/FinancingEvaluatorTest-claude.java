import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class FinancingEvaluatorTest {

    @Test
    public void testIsEligibleForFinancing_validGoodCreditSufficientBudget_case1() {
        FinancingEvaluator evaluator = new FinancingEvaluator();
        boolean result = evaluator.isEligibleForFinancing(700, 30000.0);
        assertTrue(result);
    }

    @Test
    public void testIsEligibleForFinancing_validGoodCreditSufficientBudget_case2() {
        FinancingEvaluator evaluator = new FinancingEvaluator();
        boolean result = evaluator.isEligibleForFinancing(750, 50000.0);
        assertTrue(result);
    }

    @Test
    public void testIsEligibleForFinancing_validGoodCreditSufficientBudget_case3() {
        FinancingEvaluator evaluator = new FinancingEvaluator();
        boolean result = evaluator.isEligibleForFinancing(820, 80000.0);
        assertTrue(result);
    }

    @Test
    public void testIsEligibleForFinancing_invalidPoorCreditScore_case1() {
        FinancingEvaluator evaluator = new FinancingEvaluator();
        boolean result = evaluator.isEligibleForFinancing(400, 30000.0);
        assertFalse(result);
    }

    @Test
    public void testIsEligibleForFinancing_invalidPoorCreditScore_case2() {
        FinancingEvaluator evaluator = new FinancingEvaluator();
        boolean result = evaluator.isEligibleForFinancing(550, 60000.0);
        assertFalse(result);
    }

    @Test
    public void testIsEligibleForFinancing_invalidInsufficientBudget_case1() {
        FinancingEvaluator evaluator = new FinancingEvaluator();
        boolean result = evaluator.isEligibleForFinancing(700, 500.0);
        assertFalse(result);
    }

    @Test
    public void testIsEligibleForFinancing_invalidInsufficientBudget_case2() {
        FinancingEvaluator evaluator = new FinancingEvaluator();
        boolean result = evaluator.isEligibleForFinancing(800, 999.99);
        assertFalse(result);
    }

    @Test
    public void testIsEligibleForFinancing_boundaryMinimumCreditScore() {
        FinancingEvaluator evaluator = new FinancingEvaluator();
        boolean result = evaluator.isEligibleForFinancing(670, 20000.0);
        assertTrue(result);
    }

    @Test
    public void testIsEligibleForFinancing_boundaryMaximumCreditScore() {
        FinancingEvaluator evaluator = new FinancingEvaluator();
        boolean result = evaluator.isEligibleForFinancing(850, 20000.0);
        assertTrue(result);
    }

    @Test
    public void testIsEligibleForFinancing_boundaryMinimumBudget() {
        FinancingEvaluator evaluator = new FinancingEvaluator();
        boolean result = evaluator.isEligibleForFinancing(700, 1000.0);
        assertTrue(result);
    }

    @Test
    public void testIsEligibleForFinancing_invalidNegativeCreditScore() {
        FinancingEvaluator evaluator = new FinancingEvaluator();
        boolean result = evaluator.isEligibleForFinancing(-50, 20000.0);
        assertFalse(result);
    }

    @Test
    public void testIsEligibleForFinancing_invalidNegativeBudget() {
        FinancingEvaluator evaluator = new FinancingEvaluator();
        boolean result = evaluator.isEligibleForFinancing(700, -5000.0);
        assertFalse(result);
    }

    @Test
    public void testCalculateInterestRate_validExcellentCreditShortTerm_case1() {
        FinancingEvaluator evaluator = new FinancingEvaluator();
        float result = evaluator.calculateInterestRate(800, 24);
        assertEquals(2.9f, result, 0.001f);
    }

    @Test
    public void testCalculateInterestRate_validExcellentCreditShortTerm_case2() {
        FinancingEvaluator evaluator = new FinancingEvaluator();
        float result = evaluator.calculateInterestRate(760, 12);
        assertEquals(2.9f, result, 0.001f);
    }

    @Test
    public void testCalculateInterestRate_validExcellentCreditShortTerm_case3() {
        FinancingEvaluator evaluator = new FinancingEvaluator();
        float result = evaluator.calculateInterestRate(850, 36);
        assertEquals(2.9f, result, 0.001f);
    }

    @Test
    public void testCalculateInterestRate_validGoodCreditMediumTerm_case1() {
        FinancingEvaluator evaluator = new FinancingEvaluator();
        float result = evaluator.calculateInterestRate(700, 48);
        assertEquals(5.5f, result, 0.001f);
    }

    @Test
    public void testCalculateInterestRate_validGoodCreditMediumTerm_case2() {
        FinancingEvaluator evaluator = new FinancingEvaluator();
        float result = evaluator.calculateInterestRate(670, 37);
        assertEquals(5.5f, result, 0.001f);
    }

    @Test
    public void testCalculateInterestRate_validGoodCreditMediumTerm_case3() {
        FinancingEvaluator evaluator = new FinancingEvaluator();
        float result = evaluator.calculateInterestRate(749, 60);
        assertEquals(5.5f, result, 0.001f);
    }

    @Test
    public void testCalculateInterestRate_validFairCreditLongTerm_case1() {
        FinancingEvaluator evaluator = new FinancingEvaluator();
        float result = evaluator.calculateInterestRate(620, 72);
        assertEquals(9.9f, result, 0.001f);
    }

    @Test
    public void testCalculateInterestRate_validFairCreditLongTerm_case2() {
        FinancingEvaluator evaluator = new FinancingEvaluator();
        float result = evaluator.calculateInterestRate(580, 84);
        assertEquals(9.9f, result, 0.001f);
    }

    @Test
    public void testCalculateInterestRate_invalidCreditScoreBelowMinimum_case1() {
        FinancingEvaluator evaluator = new FinancingEvaluator();
        float result = evaluator.calculateInterestRate(150, 24);
        assertEquals(-1.0f, result, 0.001f);
    }

    @Test
    public void testCalculateInterestRate_invalidCreditScoreBelowMinimum_case2() {
        FinancingEvaluator evaluator = new FinancingEvaluator();
        float result = evaluator.calculateInterestRate(299, 60);
        assertEquals(-1.0f, result, 0.001f);
    }

    @Test
    public void testCalculateInterestRate_invalidLoanTermZeroOrNegative_case1() {
        FinancingEvaluator evaluator = new FinancingEvaluator();
        float result = evaluator.calculateInterestRate(700, 0);
        assertEquals(-1.0f, result, 0.001f);
    }

    @Test
    public void testCalculateInterestRate_invalidLoanTermZeroOrNegative_case2() {
        FinancingEvaluator evaluator = new FinancingEvaluator();
        float result = evaluator.calculateInterestRate(750, -12);
        assertEquals(-1.0f, result, 0.001f);
    }

    @Test
    public void testCalculateInterestRate_boundaryMinimumLoanTerm() {
        FinancingEvaluator evaluator = new FinancingEvaluator();
        float result = evaluator.calculateInterestRate(800, 12);
        assertEquals(2.9f, result, 0.001f);
    }

    @Test
    public void testCalculateInterestRate_boundaryMaximumLoanTerm() {
        FinancingEvaluator evaluator = new FinancingEvaluator();
        float result = evaluator.calculateInterestRate(620, 84);
        assertEquals(9.9f, result, 0.001f);
    }

    @Test
    public void testCalculateInterestRate_boundaryMinimumCreditScore() {
        FinancingEvaluator evaluator = new FinancingEvaluator();
        float result = evaluator.calculateInterestRate(580, 48);
        assertEquals(9.9f, result, 0.001f);
    }

    @Test
    public void testGetFinancingTier_validExcellentCredit_case1() {
        FinancingEvaluator evaluator = new FinancingEvaluator();
        String result = evaluator.getFinancingTier(780);
        assertTrue(result.contains("Excellent"));
    }

    @Test
    public void testGetFinancingTier_validExcellentCredit_case2() {
        FinancingEvaluator evaluator = new FinancingEvaluator();
        String result = evaluator.getFinancingTier(800);
        assertTrue(result.contains("Excellent"));
    }

    @Test
    public void testGetFinancingTier_validExcellentCredit_case3() {
        FinancingEvaluator evaluator = new FinancingEvaluator();
        String result = evaluator.getFinancingTier(830);
        assertTrue(result.contains("Excellent"));
    }

    @Test
    public void testGetFinancingTier_validGoodCredit_case1() {
        FinancingEvaluator evaluator = new FinancingEvaluator();
        String result = evaluator.getFinancingTier(700);
        assertTrue(result.contains("Good"));
    }

    @Test
    public void testGetFinancingTier_validGoodCredit_case2() {
        FinancingEvaluator evaluator = new FinancingEvaluator();
        String result = evaluator.getFinancingTier(680);
        assertTrue(result.contains("Good"));
    }

    @Test
    public void testGetFinancingTier_validGoodCredit_case3() {
        FinancingEvaluator evaluator = new FinancingEvaluator();
        String result = evaluator.getFinancingTier(720);
        assertTrue(result.contains("Good"));
    }

    @Test
    public void testGetFinancingTier_validFairCredit_case1() {
        FinancingEvaluator evaluator = new FinancingEvaluator();
        String result = evaluator.getFinancingTier(620);
        assertTrue(result.contains("Fair"));
    }

    @Test
    public void testGetFinancingTier_validFairCredit_case2() {
        FinancingEvaluator evaluator = new FinancingEvaluator();
        String result = evaluator.getFinancingTier(600);
        assertTrue(result.contains("Fair"));
    }

    @Test
    public void testGetFinancingTier_validFairCredit_case3() {
        FinancingEvaluator evaluator = new FinancingEvaluator();
        String result = evaluator.getFinancingTier(650);
        assertTrue(result.contains("Fair"));
    }

    @Test
    public void testGetFinancingTier_invalidPoorCredit_case1() {
        FinancingEvaluator evaluator = new FinancingEvaluator();
        String result = evaluator.getFinancingTier(400);
        assertTrue(result.contains("Ineligible"));
    }

    @Test
    public void testGetFinancingTier_invalidPoorCredit_case2() {
        FinancingEvaluator evaluator = new FinancingEvaluator();
        String result = evaluator.getFinancingTier(550);
        assertTrue(result.contains("Ineligible"));
    }

    @Test
    public void testGetFinancingTier_invalidCreditScoreAboveMaximum() {
        FinancingEvaluator evaluator = new FinancingEvaluator();
        String result = evaluator.getFinancingTier(900);
        assertTrue(result.contains("Invalid"));
    }

    @Test
    public void testGetFinancingTier_invalidCreditScoreBelowMinimum() {
        FinancingEvaluator evaluator = new FinancingEvaluator();
        String result = evaluator.getFinancingTier(150);
        assertTrue(result.contains("Invalid"));
    }

    @Test
    public void testGetFinancingTier_boundaryMinimumExcellentCredit() {
        FinancingEvaluator evaluator = new FinancingEvaluator();
        String result = evaluator.getFinancingTier(750);
        assertTrue(result.contains("Excellent"));
    }

    @Test
    public void testGetFinancingTier_boundaryMaximumGoodCredit() {
        FinancingEvaluator evaluator = new FinancingEvaluator();
        String result = evaluator.getFinancingTier(749);
        assertTrue(result.contains("Good"));
    }

    @Test
    public void testGetFinancingTier_boundaryMinimumFairCredit() {
        FinancingEvaluator evaluator = new FinancingEvaluator();
        String result = evaluator.getFinancingTier(580);
        assertTrue(result.contains("Fair"));
    }

    @Test
    public void testGetFinancingTier_boundaryMaximumFairCredit() {
        FinancingEvaluator evaluator = new FinancingEvaluator();
        String result = evaluator.getFinancingTier(669);
        assertTrue(result.contains("Fair"));
    }

    @Test
    public void testIsDownPaymentSufficient_validSufficientDownPayment_case1() {
        FinancingEvaluator evaluator = new FinancingEvaluator();
        boolean result = evaluator.isDownPaymentSufficient(30000.0, 5000.0);
        assertTrue(result);
    }

    @Test
    public void testIsDownPaymentSufficient_validSufficientDownPayment_case2() {
        FinancingEvaluator evaluator = new FinancingEvaluator();
        boolean result = evaluator.isDownPaymentSufficient(50000.0, 10000.0);
        assertTrue(result);
    }

    @Test
    public void testIsDownPaymentSufficient_validSufficientDownPayment_case3() {
        FinancingEvaluator evaluator = new FinancingEvaluator();
        boolean result = evaluator.isDownPaymentSufficient(20000.0, 4000.0);
        assertTrue(result);
    }

    @Test
    public void testIsDownPaymentSufficient_invalidInsufficientDownPayment_case1() {
        FinancingEvaluator evaluator = new FinancingEvaluator();
        boolean result = evaluator.isDownPaymentSufficient(30000.0, 500.0);
        assertFalse(result);
    }

    @Test
    public void testIsDownPaymentSufficient_invalidInsufficientDownPayment_case2() {
        FinancingEvaluator evaluator = new FinancingEvaluator();
        boolean result = evaluator.isDownPaymentSufficient(50000.0, 0.0);
        assertFalse(result);
    }

    @Test
    public void testIsDownPaymentSufficient_invalidInsufficientDownPayment_case3() {
        FinancingEvaluator evaluator = new FinancingEvaluator();
        boolean result = evaluator.isDownPaymentSufficient(20000.0, 999.99);
        assertFalse(result);
    }

    @Test
    public void testIsDownPaymentSufficient_invalidNegativeVehiclePrice_case1() {
        FinancingEvaluator evaluator = new FinancingEvaluator();
        boolean result = evaluator.isDownPaymentSufficient(-30000.0, 5000.0);
        assertFalse(result);
    }

    @Test
    public void testIsDownPaymentSufficient_invalidNegativeVehiclePrice_case2() {
        FinancingEvaluator evaluator = new FinancingEvaluator();
        boolean result = evaluator.isDownPaymentSufficient(-1.0, 2000.0);
        assertFalse(result);
    }

    @Test
    public void testIsDownPaymentSufficient_invalidNegativeDownPayment_case1() {
        FinancingEvaluator evaluator = new FinancingEvaluator();
        boolean result = evaluator.isDownPaymentSufficient(30000.0, -2000.0);
        assertFalse(result);
    }

    @Test
    public void testIsDownPaymentSufficient_invalidNegativeDownPayment_case2() {
        FinancingEvaluator evaluator = new FinancingEvaluator();
        boolean result = evaluator.isDownPaymentSufficient(50000.0, -1.0);
        assertFalse(result);
    }

    @Test
    public void testIsDownPaymentSufficient_boundaryMinimumDownPaymentPercentage() {
        FinancingEvaluator evaluator = new FinancingEvaluator();
        boolean result = evaluator.isDownPaymentSufficient(10000.0, 1000.0);
        assertTrue(result);
    }

    @Test
    public void testIsDownPaymentSufficient_boundaryFullDownPayment() {
        FinancingEvaluator evaluator = new FinancingEvaluator();
        boolean result = evaluator.isDownPaymentSufficient(10000.0, 10000.0);
        assertTrue(result);
    }

    @Test
    public void testIsDownPaymentSufficient_invalidDownPaymentExceedsVehiclePrice_case1() {
        FinancingEvaluator evaluator = new FinancingEvaluator();
        boolean result = evaluator.isDownPaymentSufficient(10000.0, 10001.0);
        assertFalse(result);
    }

    @Test
    public void testIsDownPaymentSufficient_invalidDownPaymentExceedsVehiclePrice_case2() {
        FinancingEvaluator evaluator = new FinancingEvaluator();
        boolean result = evaluator.isDownPaymentSufficient(10000.0, 50000.0);
        assertFalse(result);
    }
}