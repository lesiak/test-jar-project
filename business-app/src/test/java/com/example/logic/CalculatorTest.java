package com.example.logic;

import com.example.utils.StringUtils;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Tests the Calculator class.
 */
class CalculatorTest {

    @Test
    void testAddition() {
        Calculator calculator = new Calculator();
        assertEquals(5, calculator.add(2, 3));
    }

    @Test
    void testStringUtilFromCommonModule() {
        // Using the helper method from the 'common-test-utils' module.
        String result = StringUtils.formatForTest("hello");
        System.out.println("Formatted string from shared utility: " + result);
        assertEquals("TEST_HELLO", result);
    }
}
