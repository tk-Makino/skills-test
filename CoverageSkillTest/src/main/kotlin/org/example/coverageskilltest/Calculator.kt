package org.example.coverageskilltest

class Calculator {

    fun add(a: Int, b: Int): Int {
        return a + b
    }

    fun subtract(a: Int, b: Int): Int {
        return a - b
    }

    fun multiply(a: Int, b: Int): Int {
        return a * b
    }

    fun divide(a: Int, b: Int): Double {
        // カバレッジ測定のポイントとなる条件分岐
        require(b != 0) { "ゼロでの割り算はできません" }
        return a.toDouble() / b.toDouble()
    }
}