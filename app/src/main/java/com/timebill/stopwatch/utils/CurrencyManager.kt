package com.timebill.stopwatch.utils

import java.text.NumberFormat
import java.util.Currency
import java.util.Locale

/**
 * Locale-aware currency utilities. New sessions persist their ISO-4217 currency
 * code so historical invoices are not silently reformatted after a locale change.
 */
object CurrencyManager {
    fun defaultCurrencyCode(locale: Locale = Locale.getDefault()): String =
        runCatching { Currency.getInstance(locale).currencyCode }.getOrDefault("USD")

    fun symbol(currencyCode: String, locale: Locale = Locale.getDefault()): String {
        val currency = runCatching { Currency.getInstance(currencyCode.uppercase(Locale.ROOT)) }.getOrNull()
            ?: return currencyCode.uppercase(Locale.ROOT)
        return runCatching { currency.getSymbol(locale) }.getOrDefault(currency.currencyCode)
    }

    fun format(
        amount: Double,
        currencyCode: String,
        locale: Locale = Locale.getDefault()
    ): String {
        val currency = runCatching { Currency.getInstance(currencyCode.uppercase(Locale.ROOT)) }.getOrNull()
            ?: return String.format(locale, "%s %,.2f", currencyCode.uppercase(Locale.ROOT), amount)
        return runCatching {
            NumberFormat.getCurrencyInstance(locale).apply {
                this.currency = currency
                minimumFractionDigits = currency.defaultFractionDigits.coerceAtLeast(0)
                maximumFractionDigits = currency.defaultFractionDigits.coerceAtLeast(0)
            }.format(amount)
        }.getOrDefault(String.format(locale, "%s %,.2f", currency.currencyCode, amount))
    }
}
