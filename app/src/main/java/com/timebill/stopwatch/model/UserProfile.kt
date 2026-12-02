package com.timebill.stopwatch.model

import com.google.firebase.database.IgnoreExtraProperties

@IgnoreExtraProperties
data class UserProfile(
    val fullName: String? = "",
    val mobile: String? = "",
    val email: String? = "",
    val businessName: String? = "",
    val addressLine1: String? = "",
    val addressLine2: String? = "",
    val city: String? = "",
    val state: String? = "",
    val pinCode: String? = "",
    val gstNumber: String? = "",
    val defaultCurrencyCode: String? = null,
    val localeTag: String? = null,
    val timeZoneId: String? = null,
    val updatedAt: Long? = System.currentTimeMillis()
)