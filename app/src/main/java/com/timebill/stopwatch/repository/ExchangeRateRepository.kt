package com.timebill.stopwatch.repository

import com.google.firebase.database.FirebaseDatabase
import com.timebill.stopwatch.model.ConvertedAmount
import com.timebill.stopwatch.model.ExchangeRateQuote
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import org.json.JSONObject
import java.util.Locale
import java.util.concurrent.TimeUnit

/**
 * Uses the public Frankfurter API (ECB reference rates). Rates are informational,
 * not executable market quotes. The original transaction is never mutated.
 */
class ExchangeRateRepository(guestId: String) {
    private val cache = FirebaseDatabase.getInstance().reference
        .child("users").child(guestId).child("exchangeRates")
    private val http = OkHttpClient.Builder()
        .connectTimeout(10, TimeUnit.SECONDS)
        .readTimeout(10, TimeUnit.SECONDS)
        .callTimeout(15, TimeUnit.SECONDS)
        .build()
    private val maxAgeMs = TimeUnit.HOURS.toMillis(6)

    suspend fun getRate(baseCode: String, quoteCode: String, forceRefresh: Boolean = false): ExchangeRateQuote? =
        withContext(Dispatchers.IO) {
            val base = baseCode.uppercase(Locale.ROOT)
            val quote = quoteCode.uppercase(Locale.ROOT)
            if (base == quote) return@withContext ExchangeRateQuote(base, quote, 1.0, System.currentTimeMillis())
            val key = "${base}_${quote}"
            val cached = runCatching { cache.child(key).get().await().getValue(ExchangeRateQuote::class.java) }.getOrNull()
            if (!forceRefresh && cached != null && cached.rate > 0.0 &&
                System.currentTimeMillis() - cached.fetchedAt < maxAgeMs) return@withContext cached

            val request = Request.Builder()
                .url("https://api.frankfurter.app/latest?from=$base&to=$quote")
                .get().build()
            try {
                http.newCall(request).execute().use { response ->
                    if (!response.isSuccessful) return@withContext cached
                    val body = response.body?.string() ?: return@withContext cached
                    val json = JSONObject(body)
                    val rate = json.getJSONObject("rates").optDouble(quote, 0.0)
                    if (!rate.isFinite() || rate <= 0.0) return@withContext cached
                    val quoteResult = ExchangeRateQuote(base, quote, rate, System.currentTimeMillis())
                    runCatching { cache.child(key).setValue(quoteResult).await() }
                    quoteResult
                }
            } catch (_: Exception) {
                cached
            }
        }

    suspend fun convert(amount: Double, baseCode: String, quoteCode: String, forceRefresh: Boolean = false): ConvertedAmount? {
        if (!amount.isFinite()) return null
        val quote = getRate(baseCode, quoteCode, forceRefresh) ?: return null
        return ConvertedAmount(
            originalAmount = amount,
            originalCurrencyCode = quote.baseCurrency,
            convertedAmount = kotlin.math.round(amount * quote.rate * 100.0) / 100.0,
            convertedCurrencyCode = quote.quoteCurrency,
            exchangeRate = quote.rate,
            exchangeRateTimestamp = quote.fetchedAt
        )
    }
}
