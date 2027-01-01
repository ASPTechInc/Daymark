package com.asptechinc.daymark.repository

import android.content.Context
import android.content.SharedPreferences
import android.util.Log
import androidx.core.content.edit
import com.asptechinc.daymark.config.AppConfig
import com.asptechinc.daymark.models.ListOptions
import kotlinx.serialization.json.Json

/**
 * Remembers the filter and sort order of the activity list between launches.
 */
class ListOptionsRepository(
    private val prefs: SharedPreferences,
) {
    constructor(context: Context) : this(
        context.getSharedPreferences(AppConfig.SETTINGS_PREFS, Context.MODE_PRIVATE),
    )

    private val json =
        Json {
            ignoreUnknownKeys = true
            coerceInputValues = true
        }

    fun load(): ListOptions {
        val saved = prefs.getString(LIST_OPTIONS_KEY, null) ?: return ListOptions()
        return try {
            json.decodeFromString<ListOptions>(saved)
        } catch (e: IllegalArgumentException) {
            Log.e("ListOptionsRepository", "Error reading the saved list options", e)
            ListOptions()
        }
    }

    fun save(options: ListOptions) {
        prefs.edit { putString(LIST_OPTIONS_KEY, json.encodeToString(options)) }
    }

    companion object {
        const val LIST_OPTIONS_KEY = "list_options"
    }
}
