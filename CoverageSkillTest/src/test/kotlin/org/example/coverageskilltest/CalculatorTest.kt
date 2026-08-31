package org.example.coverageskilltest

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test

class CalculatorTest {
    private val calculator = Calculator()

    @Test
    @DisplayName("足し算のテスト_正しい結果が返ること")
    fun testAdd() {
        assertEquals(5, calculator.add(2, 3))
    }

    @Test
    @DisplayName("引き算のテスト_正しい結果が返ること")
    fun testSubtract() {
        assertEquals(1, calculator.subtract(4, 3))
    }

    @Test
    @DisplayName("掛け算のテスト_正しい結果が返ること")
    fun testMultiply() {
        assertEquals(12, calculator.multiply(3, 4))
    }

    @Test
    @DisplayName("割り算のテスト_正常系_正しい結果が返ること")
    fun testDivide() {
        assertEquals(2.5, calculator.divide(5, 2), 0.001)
    }
}