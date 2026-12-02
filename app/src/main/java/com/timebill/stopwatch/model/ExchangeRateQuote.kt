package com.timebill.stopwatch.model

import com.google.firebase.database.IgnoreExtraProperties

@IgnoreExtraProperties
data class ExchangeRateQuote(
    val baseCurrency: String = "",
    val quoteCurrency: String = "",
    val rate: Double = 0.0,
    val fetchedAt: Long = 0L,
    val provider: String = "Frankfurter / ECB"
)

data class ConvertedAmount(
    val originalAmount: Double,
    val originalCurrencyCode: String,
    val convertedAmount: Double,
    val convertedCurrencyCode: String,
    val exchangeRate: Double,
    val exchangeRateTimestamp: Long
)
