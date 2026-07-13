package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class BillSplitterTest {

    @Test
    public void testCalculateSplit_ValidSplit() {
        BillSplitter billSplitter = new BillSplitter();
        double result = billSplitter.calculateSplit(100.0, 4);
        assertEquals(25.0, result, 0.001);
    }

    @Test
    public void testCalculateSplit_InvalidZeroParticipants() {
        BillSplitter billSplitter = new BillSplitter();
        double result = billSplitter.calculateSplit(10.0, 0);
        assertEquals(-1.0, result, 0.001);
    }

    @Test
    public void testCalculateSplit_InvalidNegativeAmount() {
        BillSplitter billSplitter = new BillSplitter();
        double result = billSplitter.calculateSplit(-500.0, 2);
        assertEquals(-1.0, result, 0.001);
    }

    @Test
    public void testRecalculateSplit_ValidActiveModification() {
        BillSplitter billSplitter = new BillSplitter();
        double result = billSplitter.recalculateSplit(100.0, 20.0, 4, false);
        assertEquals(30.0, result, 0.001);
    }

    @Test
    public void testRecalculateSplit_CanceledGroupOrder() {
        BillSplitter billSplitter = new BillSplitter();
        double result = billSplitter.recalculateSplit(100.0, 0.0, 4, true);
        assertEquals(0.0, result, 0.001);
    }
}