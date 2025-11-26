package com.crio.qcalc;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class LogicCalculatorTest {

    private LogicCalculator logicCalculator;

    @BeforeEach
    void setup() {
        logicCalculator = new LogicCalculator();
    }

    @Test
    @DisplayName("Test AND of two Integers")
    void testANDOperation() {
        double expectedResult = 8 & 6; // 0
        logicCalculator.AND(8, 6);
        double actualResult = logicCalculator.getResult();
        Assertions.assertEquals(expectedResult, actualResult);
    }

    @Test
    @DisplayName("Test OR of two Integers")
    void testOROperation() {
        double expectedResult = 8 | 6; // 14
        logicCalculator.OR(8, 6);
        double actualResult = logicCalculator.getResult();
        Assertions.assertEquals(expectedResult, actualResult);
    }

    @Test
    @DisplayName("Test XOR of two Integers")
    void testXOROperation() {
        double expectedResult = 8 ^ 6; // 14
        logicCalculator.XOR(8, 6);
        double actualResult = logicCalculator.getResult();
        Assertions.assertEquals(expectedResult, actualResult);
    }

    @Test
    @DisplayName("Test NOT of given Integer")
    void testNOTOperation() {
        double expectedResult = ~8; // -9
        logicCalculator.NOT(8);
        double actualResult = logicCalculator.getResult();
        Assertions.assertEquals(expectedResult, actualResult);
    }
}
