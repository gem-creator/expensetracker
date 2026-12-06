package com.expensetracker.app

import android.app.Application
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.preferencesDataStore
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking

object ExpenseApp : Application() {

    val Context.dataStore by lazy {
        preferencesDataStore(name = "expense_tracker_prefs")
    }

    private val AD_CLICKS_KEY = stringPreferencesKey("ad_clicks")

    suspend fun Context.incrementAdClicks() {
        dataStore.edit { preferences ->
            val current = preferences[AD_CLICKS_KEY] ?: 0L
            preferences[AD_CLICKS_KEY] = current + 1
        }
    }

    suspend fun Context.getAdClicks(): Long {
        return dataStore.data.first()[AD_CLICKS_KEY] ?: 0L
    }
}
