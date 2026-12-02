package com.timebill.stopwatch.model

import com.google.firebase.database.IgnoreExtraProperties

@IgnoreExtraProperties
data class Session(
    val id: String? = null,
    val invoiceNumber: String? = "",
    val receiptNumber: String? = "",
    val clientName: String? = "",
    val clientMobile: String? = "",
    val clientEmail: String? = "",
    val clientAddress: String? = "",
    val workName: String? = "",
    val hasClientDetails: Boolean? = false,
    val invoiceTimestamp: Long? = 0L,
    val receiptTimestamp: Long? = 0L,
    val invoiceDueTimestamp: Long? = 0L,
    val status: String? = "Work Completed",
    val startTime: Long? = 0L,
    val endTime: Long? = 0L,
    val durationMillis: Long? = 0L,
    val hourlyRate: Double? = 0.0,
    val earnings: Double? = 0.0,
    val currencyCode: String? = "INR",
    val originalAmount: Double? = null,
    val originalCurrencyCode: String? = null,
    val exchangeRateToInvoiceCurrency: Double? = null,
    val exchangeRateTimestamp: Long? = null,
    val discountAmount: Double? = 0.0,
    val taxName: String? = "",
    val taxRatePercent: Double? = 0.0,
    val taxInclusive: Boolean? = false,
    val taxAmount: Double? = 0.0,
    val subtotal: Double? = null,
    val totalAmount: Double? = null,
    val paymentStatus: String? = "pending",
    val createdAt: Long? = System.currentTimeMillis(),
    val timestamp: Long? = System.currentTimeMillis()
)
