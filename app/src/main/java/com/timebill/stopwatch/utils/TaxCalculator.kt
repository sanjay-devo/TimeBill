package com.timebill.stopwatch.utils

import kotlin.math.round

data class TaxResult(val subtotal: Double, val discount: Double, val taxableAmount: Double, val taxAmount: Double, val total: Double)

/** Currency-neutral configurable tax arithmetic; rates are supplied by the user. */
object TaxCalculator {
    fun calculate(amount: Double, discount: Double = 0.0, taxRatePercent: Double = 0.0, taxInclusive: Boolean = false): TaxResult {
        val subtotal = roundMoney(amount.coerceAtLeast(0.0))
        val safeDiscount = roundMoney(discount.coerceIn(0.0, subtotal))
        val taxable = roundMoney(subtotal - safeDiscount)
        val rate = taxRatePercent.coerceIn(0.0, 100.0)
        val tax = if (taxInclusive) {
            if (rate == 0.0) 0.0 else roundMoney(taxable - taxable / (1.0 + rate / 100.0))
        } else roundMoney(taxable * rate / 100.0)
        return TaxResult(subtotal, safeDiscount, taxable, tax, if (taxInclusive) taxable else roundMoney(taxable + tax))
    }
    private fun roundMoney(value: Double): Double = round(value * 100.0) / 100.0
}
