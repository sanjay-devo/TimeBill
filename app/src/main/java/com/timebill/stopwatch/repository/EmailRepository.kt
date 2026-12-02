package com.timebill.stopwatch.repository

import android.util.Log
import com.timebill.stopwatch.model.Session
import com.timebill.stopwatch.model.GlobalSettings
import com.timebill.stopwatch.model.UserProfile
import com.timebill.stopwatch.utils.CurrencyManager
import com.timebill.stopwatch.utils.LocaleManager
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.asRequestBody
import java.io.File
import java.io.IOException
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.concurrent.TimeUnit

class EmailRepository {
    // The provider/API secret belongs only on the Hostinger server.
    // Never add an API key or shared secret to this Android request.
    private val client = OkHttpClient.Builder()
        .connectTimeout(20, TimeUnit.SECONDS)
        .writeTimeout(60, TimeUnit.SECONDS)
        .readTimeout(60, TimeUnit.SECONDS)
        .callTimeout(90, TimeUnit.SECONDS)
        .build()

    private val apiUrl = "https://timebill.indiacybercafe.com/api/send-email.php"
    private val TAG = "EmailRepository"

    suspend fun sendInvoiceEmail(session: Session, profile: UserProfile, pdfFile: File, settings: GlobalSettings): Result<String> {
        return withContext(Dispatchers.IO) {
            if (!pdfFile.isFile || pdfFile.length() <= 0L) {
                return@withContext Result.failure(
                    IOException("Invoice PDF is missing or empty. Please generate the invoice again.")
                )
            }

            val invoiceNo = session.invoiceNumber ?: session.receiptNumber ?: ""
            val invoiceTimestamp = session.invoiceTimestamp?.takeIf { it > 0L } ?: System.currentTimeMillis()
            val formattedDate = LocaleManager.formatDate(invoiceTimestamp, settings.datePattern, settings.languageTag, settings.timeZoneId)
            val formattedTime = LocaleManager.formatTime(invoiceTimestamp, settings.use24HourTime, settings.languageTag, settings.timeZoneId)

            val businessName = if (!profile.businessName.isNullOrEmpty()) profile.businessName else profile.fullName ?: ""
            val businessAddress = listOf(profile.addressLine1, profile.addressLine2, profile.city, profile.state, profile.pinCode)
                .filterNot { it.isNullOrBlank() }.joinToString(", ")
            val currency = session.currencyCode?.takeIf { it.isNotBlank() } ?: "INR"
            val amountValue = session.earnings ?: 0.0
            val subtotalValue = session.subtotal ?: amountValue
            val taxValue = session.taxAmount ?: 0.0
            val discountValue = session.discountAmount ?: 0.0
            val totalValue = session.totalAmount ?: (subtotalValue - discountValue + taxValue)

            val requestBody = MultipartBody.Builder()
                .setType(MultipartBody.FORM)
                .addFormDataPart("client_name", session.clientName ?: "")
                .addFormDataPart("client_email", session.clientEmail ?: "")
                .addFormDataPart("work_name", session.workName ?: "")
                .addFormDataPart("invoice_no", invoiceNo)
                .addFormDataPart("invoice_date", formattedDate)
                .addFormDataPart("total_amount", CurrencyManager.format(totalValue, currency))
                .addFormDataPart("currency_code", currency)
                .addFormDataPart("business_name", businessName)
                .addFormDataPart("business_email", profile.email ?: "")
                .addFormDataPart("business_mobile", profile.mobile ?: "")
                .addFormDataPart("business_address", businessAddress)
                .addFormDataPart("business_gst", profile.gstNumber ?: "")
                .addFormDataPart("status", session.status ?: "Work Completed")
                .addFormDataPart("duration", formatDuration(session.durationMillis ?: 0L))
                .addFormDataPart("rate", CurrencyManager.format(session.hourlyRate ?: 0.0, currency) + " / hour")
                .addFormDataPart("amount", CurrencyManager.format(amountValue, currency))
                .addFormDataPart("subtotal", CurrencyManager.format(subtotalValue, currency))
                .addFormDataPart("tax", CurrencyManager.format(taxValue, currency))
                .addFormDataPart("discount", CurrencyManager.format(discountValue, currency))
                .addFormDataPart("total", CurrencyManager.format(totalValue, currency))
                .addFormDataPart("amount_value", String.format(Locale.US, "%.2f", amountValue))
                .addFormDataPart("subtotal_value", String.format(Locale.US, "%.2f", subtotalValue))
                .addFormDataPart("tax_value", String.format(Locale.US, "%.2f", taxValue))
                .addFormDataPart("discount_value", String.format(Locale.US, "%.2f", discountValue))
                .addFormDataPart("total_value", String.format(Locale.US, "%.2f", totalValue))
                .addFormDataPart("generated_date", formattedDate)
                .addFormDataPart("generated_time", formattedTime)
                .addFormDataPart("business_phone", profile.mobile ?: "")
                .addFormDataPart(
                    "invoice_pdf",
                    "Invoice-$invoiceNo.pdf",
                    pdfFile.asRequestBody("application/pdf".toMediaTypeOrNull())
                )
                .build()

            val request = Request.Builder()
                .url(apiUrl)
                .header("Accept", "application/json")
                .post(requestBody)
                .build()

            try {
                client.newCall(request).execute().use { response ->
                    val bodyString = response.body?.string().orEmpty()
                    if (response.isSuccessful) {
                        Result.success(bodyString.ifBlank { "Invoice email sent successfully." })
                    } else {
                        Log.e(TAG, "Email API failed with HTTP ${response.code}")
                        Result.failure(
                            IOException(
                                bodyString.ifBlank {
                                    "Email service returned HTTP ${response.code}: ${response.message}"
                                }
                            )
                        )
                    }
                }
            } catch (e: IOException) {
                Log.e(TAG, "Invoice email network request failed", e)
                Result.failure(e)
            }
        }
    }

    private fun formatDuration(millis: Long): String {
        val seconds = (millis / 1000) % 60
        val minutes = (millis / (1000 * 60)) % 60
        val hours = millis / (1000 * 60 * 60)
        return String.format(Locale.getDefault(), "%02d:%02d:%02d", hours, minutes, seconds)
    }
}
