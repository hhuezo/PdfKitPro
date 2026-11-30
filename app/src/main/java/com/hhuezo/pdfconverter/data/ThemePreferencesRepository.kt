package com.hhuezo.pdfconverter.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.themeStore: DataStore<Preferences> by preferencesDataStore(
    name = "andros_theme",
)

class ThemePreferencesRepository(private val context: Context) {

    private val accentKey = stringPreferencesKey("accent_color")

    val accentColor: Flow<AppAccentColor> = context.themeStore.data.map { prefs ->
        AppAccentColor.fromId(prefs[accentKey])
    }

    suspend fun setAccentColor(color: AppAccentColor) {
        context.themeStore.edit { prefs ->
            prefs[accentKey] = color.id
        }
    }
}
