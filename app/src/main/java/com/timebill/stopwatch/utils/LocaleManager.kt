package com.timebill.stopwatch.utils

import java.text.DateFormat
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

/** Centralized regional date/time formatting. Invalid stored settings safely fall back to device values. */
object LocaleManager {
    private fun locale(tag: String?): Locale = runCatching {
        if (tag.isNullOrBlank()) Locale.getDefault() else Locale.forLanguageTag(tag)
    }.getOrDefault(Locale.getDefault())

    private fun zone(id: String?): TimeZone = runCatching {
        if (id.isNullOrBlank()) TimeZone.getDefault() else TimeZone.getTimeZone(id)
    }.getOrDefault(TimeZone.getDefault())

    private fun dateStyle(pattern: String): Int = when (pattern.lowercase(Locale.ROOT)) {
        "short" -> DateFormat.SHORT
        "long" -> DateFormat.LONG
        else -> DateFormat.MEDIUM
    }

    fun formatDate(timestamp: Long, datePattern: String = "medium", languageTag: String? = null, timeZoneId: String? = null): String =
        DateFormat.getDateInstance(dateStyle(datePattern), locale(languageTag)).apply {
            timeZone = zone(timeZoneId)
        }.format(Date(timestamp))

    fun formatTime(timestamp: Long, use24HourTime: Boolean = false, languageTag: String? = null, timeZoneId: String? = null): String {
        val loc = locale(languageTag)
        val formatter = if (use24HourTime) SimpleDateFormat("HH:mm", loc)
            else DateFormat.getTimeInstance(DateFormat.SHORT, loc)
        formatter.timeZone = zone(timeZoneId)
        return formatter.format(Date(timestamp))
    }

    fun formatDateTime(timestamp: Long, datePattern: String = "medium", use24HourTime: Boolean = false, languageTag: String? = null, timeZoneId: String? = null): String =
        "${formatDate(timestamp, datePattern, languageTag, timeZoneId)}, ${formatTime(timestamp, use24HourTime, languageTag, timeZoneId)}"
}
