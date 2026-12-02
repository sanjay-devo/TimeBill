package com.timebill.stopwatch

import com.timebill.stopwatch.utils.TaxCalculator
import org.junit.Assert.assertEquals
import org.junit.Test

class TaxCalculatorTest {
    @Test
    fun exclusiveTaxIsAddedAfterDiscount() {
        val result = TaxCalculator.calculate(amount = 100.0, discount = 10.0, taxRatePercent = 18.0)
        assertEquals(100.0, result.subtotal, 0.001)
        assertEquals(10.0, result.discount, 0.001)
        assertEquals(90.0, result.taxableAmount, 0.001)
        assertEquals(16.2, result.taxAmount, 0.001)
        assertEquals(106.2, result.total, 0.001)
    }

    @Test
    fun inclusiveTaxIsExtractedWithoutIncreasingTotal() {
        val result = TaxCalculator.calculate(amount = 118.0, taxRatePercent = 18.0, taxInclusive = true)
        assertEquals(18.0, result.taxAmount, 0.001)
        assertEquals(118.0, result.total, 0.001)
    }

    @Test
    fun discountCannotExceedSubtotal() {
        val result = TaxCalculator.calculate(amount = 50.0, discount = 75.0, taxRatePercent = 10.0)
        assertEquals(50.0, result.subtotal, 0.001)
        assertEquals(50.0, result.discount, 0.001)
        assertEquals(0.0, result.total, 0.001)
    }
}
