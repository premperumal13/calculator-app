package com.example.calculator;

import junit.framework.TestCase;

public class AppTest extends TestCase {

    Calculator calc = new Calculator();

    public void testAddition() {
        assertEquals(5, calc.add(2, 3));
    }

    public void testSubtraction() {
        assertEquals(1, calc.sub(3, 2));
    }

    public void testMultiplication() {
        assertEquals(6, calc.mul(2, 3));
    }

    public void testDivision() {
        assertEquals(2, calc.div(6, 3));
    }
}