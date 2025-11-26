package com.crio.qcalc;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class ScientificCalculatorTest {

    private ScientificCalculator scientificCalculator;

    @BeforeEach
    void setup() {
        scientificCalculator = new ScientificCalculator();
    }

    @Test
    @DisplayName("Test Sin of given Double")
    void testSinOperation() {
        scientificCalculator.sin(Math.PI / 2);
        Assertions.assertEquals(1.0, scientificCalculator.getResult());
    }

    @Test
    @DisplayName("Test Cos of given Double")
    void testCosOperation() {
        scientificCalculator.cos(Math.PI);
        Assertions.assertEquals(-1.0, scientificCalculator.getResult());
    }

    @Test
    @DisplayName("Test Tan of given Double")
    void testTanOperation() {
        scientificCalculator.tan(0);
        Assertions.assertEquals(0.0, scientificCalculator.getResult());
    }

    @Test
    @DisplayName("Test Log of given Double")
    void testLogOperation() {
        scientificCalculator.log(Math.exp(1));
        Assertions.assertEquals(1.0, scientificCalculator.getResult());
    }

    @Test
    @DisplayName("Test Square Root of given Double")
    void testSquareRootOperation() {
        scientificCalculator.sqrt(4);
        Assertions.assertEquals(2.0, scientificCalculator.getResult());
    }

    @Test
    @DisplayName("Test Cube Root of given Double")
    void testCubeRootOperation() {
        scientificCalculator.cbrt(8);
        Assertions.assertEquals(2.0, scientificCalculator.getResult());
    }

    @Test
    @DisplayName("Test Square of given Double")
    void testSquareOperation() {
        scientificCalculator.square(4);
        Assertions.assertEquals(16.0, scientificCalculator.getResult());
    }

    @Test
    @DisplayName("Test Square Overflow")
    void testSquareOverflow() {
        Assertions.assertThrows(ArithmeticException.class, () ->
            scientificCalculator.square(Double.MAX_VALUE)
        );
    }
}
