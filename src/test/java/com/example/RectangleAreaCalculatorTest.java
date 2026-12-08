package com.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class RectangleAreaCalculatorTest {
    private final RectangleAreaCalculator calculator = new RectangleAreaCalculator();

    @Test
    void calculatesArea() {
        assertEquals(15.0, calculator.calculateArea(5.0, 3.0), 0.0001);
    }

    @Test
    void returnsZeroWhenOneDimensionIsZero() {
        assertEquals(0.0, calculator.calculateArea(0.0, 3.0), 0.0001);
    }

    @Test
    void rejectsNegativeWidth() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculateArea(-5.0, 3.0));
    }

    @Test
    void rejectsNegativeHeight() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculateArea(5.0, -3.0));
    }
}
