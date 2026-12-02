package com.timebill.stopwatch.utils

import java.text.DateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

/** Uses the device's selected locale and time zone instead of fixed regional formats. */
object LocaleManager {
    fun formatDateTime(timestamp: Long, locale: Locale = Locale.getDefault(), timeZone: TimeZone = TimeZone.getDefault()): String =
        DateFormat.getDateTimeInstance(DateFormat.MEDIUM, DateFormat.SHORT, locale).apply {
            this.timeZone = timeZone
        }.format(Date(timestamp))

    fun formatDate(timestamp: Long, locale: Locale = Locale.getDefault(), timeZone: TimeZone = TimeZone.getDefault()): String =
        DateFormat.getDateInstance(DateFormat.MEDIUM, locale).apply {
            this.timeZone = timeZone
        }.format(Date(timestamp))

    fun formatTime(timestamp: Long, locale: Locale = Locale.getDefault(), timeZone: TimeZone = TimeZone.getDefault()): String =
        DateFormat.getTimeInstance(DateFormat.SHORT, locale).apply {
            this.timeZone = timeZone
        }.format(Date(timestamp))
}
