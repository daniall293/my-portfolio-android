package com.personal.myportfolio.settings

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.settingsDataStore by preferencesDataStore(
    name = "appearance_settings"
)

class SettingsRepository(
    private val context: Context
) {

    private object Keys {
        val appearanceMode = stringPreferencesKey("appearance_mode")
        val palette = stringPreferencesKey("palette")
    }

    val settings: Flow<AppearanceSettings> =
        context.settingsDataStore.data.map { preferences ->
            val savedMode = preferences[Keys.appearanceMode]
            val savedPalette = preferences[Keys.palette]

            AppearanceSettings(
                mode = savedMode
                    ?.let { value ->
                        runCatching { AppearanceMode.valueOf(value) }.getOrNull()
                    }
                    ?: AppearanceMode.SYSTEM,
                palette = savedPalette
                    ?.let { value ->
                        runCatching { AppPalette.valueOf(value) }.getOrNull()
                    }
                    ?: AppPalette.EMERALD
            )
        }

    suspend fun setAppearanceMode(mode: AppearanceMode) {
        context.settingsDataStore.edit { preferences ->
            preferences[Keys.appearanceMode] = mode.name
        }
    }

    suspend fun setPalette(palette: AppPalette) {
        context.settingsDataStore.edit { preferences ->
            preferences[Keys.palette] = palette.name
        }
    }
}
