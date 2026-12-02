package com.timebill.stopwatch

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.Gravity
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ListView
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.timebill.stopwatch.model.GlobalSettings
import com.timebill.stopwatch.repository.FirebaseRepository
import com.timebill.stopwatch.utils.PreferenceManager
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import java.util.Currency
import java.util.Locale
import java.util.TimeZone

class GlobalSettingsActivity : AppCompatActivity() {
    private lateinit var prefs: PreferenceManager
    private lateinit var repository: FirebaseRepository
    private lateinit var settings: GlobalSettings
    private lateinit var content: LinearLayout
    private val rows = linkedMapOf<String, TextView>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        prefs = PreferenceManager(this)
        repository = FirebaseRepository(prefs.getGuestId())
        settings = prefs.getGlobalSettings()
        lifecycleScope.launch {
            runCatching { repository.getGlobalSettings().first() }.getOrNull()?.let {
                settings = it
                prefs.saveGlobalSettings(it)
            }
            render()
        }
    }

    private fun render() {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(16), dp(16), dp(16), dp(24))
            setBackgroundColor(androidx.core.content.ContextCompat.getColor(context, R.color.canvas))
        }
        val title = TextView(this).apply {
            text = getString(R.string.global_settings_title)
            setTextAppearance(R.style.TextAppearance_TimeBill_Headline)
            setPadding(0, dp(8), 0, dp(16))
        }
        root.addView(title)
        content = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        root.addView(content)
        addSetting("country", getString(R.string.global_country), settings.countryCode)
        addSetting("currency", getString(R.string.global_currency), settings.currencyCode)
        addSetting("language", getString(R.string.global_language), settings.languageTag)
        addSetting("timezone", getString(R.string.global_timezone), settings.timeZoneId)
        addSetting("date", getString(R.string.global_date_format), settings.datePattern)
        addSetting("time", getString(R.string.global_time_format), if (settings.use24HourTime) "24-hour" else "12-hour")
        val save = com.google.android.material.button.MaterialButton(this).apply {
            text = getString(R.string.global_save)
            setOnClickListener { saveSettings() }
        }
        content.addView(save, LinearLayout.LayoutParams(-1, -2).apply { topMargin = dp(24) })
        setContentView(ScrollView(this).apply {
            setBackgroundColor(androidx.core.content.ContextCompat.getColor(context, R.color.canvas))
            fitsSystemWindows = true
            addView(root)
        })
    }

    private fun addSetting(key: String, label: String, value: String) {
        val row = TextView(this).apply {
            text = "$label\n$value"
            setTextAppearance(R.style.TextAppearance_TimeBill_Body)
            setLineSpacing(dp(2).toFloat(), 1f)
            minHeight = dp(48)
            setPadding(dp(16), dp(12), dp(16), dp(12))
            setBackgroundResource(R.drawable.bg_list_row)
            isClickable = true
            isFocusable = true
            setOnClickListener { choose(key) }
        }
        rows[key] = row
        content.addView(row, LinearLayout.LayoutParams(-1, -2).apply { bottomMargin = dp(8) })
    }

    private fun choose(key: String) {
        val options = when (key) {
            "country" -> Locale.getISOCountries().map { code ->
                val name = Locale("", code).getDisplayCountry(Locale.getDefault())
                "$name ($code)" to code
            }.sortedBy { it.first }
            "currency" -> Currency.getAvailableCurrencies().map { c ->
                "${c.currencyCode} — ${c.getDisplayName(Locale.getDefault())} (${c.getSymbol(Locale.getDefault())})" to c.currencyCode
            }.sortedBy { it.second }
            "language" -> listOf("English" to "en") + listOf(Locale.getDefault()).filter { it.language != "en" }.map { it.getDisplayLanguage(Locale.getDefault()) to it.toLanguageTag() }
            "timezone" -> TimeZone.getAvailableIDs().map { it to it }.sortedBy { it.first }
            "date" -> listOf("Short" to "short", "Medium" to "medium", "Long" to "long")
            else -> listOf("12-hour" to "12", "24-hour" to "24")
        }
        searchablePicker(getString(when (key) {
            "country" -> R.string.global_country
            "currency" -> R.string.global_currency
            "language" -> R.string.global_language
            "timezone" -> R.string.global_timezone
            "date" -> R.string.global_date_format
            else -> R.string.global_time_format
        }), options) { selected ->
            settings = when (key) {
                "country" -> settings.copy(countryCode = selected)
                "currency" -> settings.copy(currencyCode = selected)
                "language" -> settings.copy(languageTag = selected)
                "timezone" -> settings.copy(timeZoneId = selected)
                "date" -> settings.copy(datePattern = selected)
                else -> settings.copy(use24HourTime = selected == "24")
            }
            updateRows()
        }
    }

    private fun searchablePicker(title: String, options: List<Pair<String, String>>, onSelect: (String) -> Unit) {
        val search = EditText(this).apply { hint = getString(R.string.global_search_hint) }
        val list = ListView(this)
        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, options.map { it.first })
        list.adapter = adapter
        val dialogContent = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(8), dp(20), 0)
            addView(search)
            addView(list, LinearLayout.LayoutParams(-1, dp(360)))
        }
        val dialog = MaterialAlertDialogBuilder(this).setTitle(title).setView(dialogContent).create()
        list.setOnItemClickListener { _, _, position, _ ->
            val selectedLabel = adapter.getItem(position)
            val selected = options.firstOrNull { it.first == selectedLabel }?.second
            if (selected != null) onSelect(selected)
            dialog.dismiss()
        }
        search.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) = Unit
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                adapter.filter.filter(s)
            }
            override fun afterTextChanged(s: Editable?) = Unit
        })
        dialog.show()
    }

    private fun updateRows() {
        rows["country"]?.text = "${getString(R.string.global_country)}\n${settings.countryCode}"
        rows["currency"]?.text = "${getString(R.string.global_currency)}\n${settings.currencyCode}"
        rows["language"]?.text = "${getString(R.string.global_language)}\n${settings.languageTag}"
        rows["timezone"]?.text = "${getString(R.string.global_timezone)}\n${settings.timeZoneId}"
        rows["date"]?.text = "${getString(R.string.global_date_format)}\n${settings.datePattern}"
        rows["time"]?.text = "${getString(R.string.global_time_format)}\n${if (settings.use24HourTime) "24-hour" else "12-hour"}"
    }

    private fun saveSettings() {
        prefs.saveGlobalSettings(settings)
        lifecycleScope.launch {
            try {
                repository.saveGlobalSettings(settings)
                Toast.makeText(this@GlobalSettingsActivity, R.string.global_saved, Toast.LENGTH_SHORT).show()
                finish()
            } catch (e: Exception) {
                Toast.makeText(this@GlobalSettingsActivity, getString(R.string.global_save_failed, e.message ?: ""), Toast.LENGTH_LONG).show()
            }
        }
    }

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()
}
