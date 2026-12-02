package com.timebill.stopwatch.model

import com.google.firebase.database.IgnoreExtraProperties
import java.util.Locale
import java.util.TimeZone

@IgnoreExtraProperties
data class GlobalSettings(
    val countryCode: String = Locale.getDefault().country.ifBlank { "US" },
    val currencyCode: String = runCatching { java.util.Currency.getInstance(Locale.getDefault()).currencyCode }.getOrDefault("USD"),
    val languageTag: String = Locale.getDefault().toLanguageTag(),
    val timeZoneId: String = TimeZone.getDefault().id,
    val datePattern: String = "medium",
    val use24HourTime: Boolean = false
)
