package com.timebill.stopwatch.utils

import android.content.Context
import android.content.SharedPreferences
import com.timebill.stopwatch.model.GlobalSettings
import java.util.UUID

class PreferenceManager(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("timebill_prefs", Context.MODE_PRIVATE)
    companion object {
        private const val KEY_GUEST_ID = "guest_id"
        private const val KEY_CURRENCY = "global_currency"
        private const val KEY_COUNTRY = "global_country"
        private const val KEY_LANGUAGE = "global_language"
        private const val KEY_TIMEZONE = "global_timezone"
        private const val KEY_DATE_PATTERN = "global_date_pattern"
        private const val KEY_24_HOUR = "global_24_hour"
    }
    fun getGuestId(): String {
        var guestId = prefs.getString(KEY_GUEST_ID, null)
        if (guestId == null) {
            guestId = "guest_${UUID.randomUUID().toString().take(8)}"
            prefs.edit().putString(KEY_GUEST_ID, guestId).apply()
        }
        return guestId
    }
    fun getGlobalSettings(): GlobalSettings = GlobalSettings(
        countryCode = prefs.getString(KEY_COUNTRY, null) ?: GlobalSettings().countryCode,
        currencyCode = prefs.getString(KEY_CURRENCY, null) ?: GlobalSettings().currencyCode,
        languageTag = prefs.getString(KEY_LANGUAGE, null) ?: GlobalSettings().languageTag,
        timeZoneId = prefs.getString(KEY_TIMEZONE, null) ?: GlobalSettings().timeZoneId,
        datePattern = prefs.getString(KEY_DATE_PATTERN, "medium") ?: "medium",
        use24HourTime = prefs.getBoolean(KEY_24_HOUR, false)
    )
    fun saveGlobalSettings(settings: GlobalSettings) {
        prefs.edit().putString(KEY_COUNTRY, settings.countryCode)
            .putString(KEY_CURRENCY, settings.currencyCode)
            .putString(KEY_LANGUAGE, settings.languageTag)
            .putString(KEY_TIMEZONE, settings.timeZoneId)
            .putString(KEY_DATE_PATTERN, settings.datePattern)
            .putBoolean(KEY_24_HOUR, settings.use24HourTime).apply()
    }
    fun clearAllData() { prefs.edit().clear().apply() }
}
