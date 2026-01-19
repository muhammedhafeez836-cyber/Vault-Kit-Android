package com.vaultkit.settings

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SettingsRepository @Inject constructor(
    private val dataStore: DataStore<Preferences>
) {
    val defaultSettings = SettingsData(
        autoLockSeconds = 30,
        clipboardClearSeconds = 30,
        blockScreenshots = true,
        biometricsEnabled = false,
        onboardingComplete = false
    )

    val settingsFlow: Flow<SettingsData> = dataStore.data.map { prefs ->
        SettingsData(
            autoLockSeconds = prefs[SettingsKeys.AUTO_LOCK] ?: defaultSettings.autoLockSeconds,
            clipboardClearSeconds = prefs[SettingsKeys.CLIPBOARD_CLEAR] ?: defaultSettings.clipboardClearSeconds,
            blockScreenshots = prefs[SettingsKeys.BLOCK_SCREENSHOTS] ?: defaultSettings.blockScreenshots,
            biometricsEnabled = prefs[SettingsKeys.BIOMETRICS_ENABLED] ?: defaultSettings.biometricsEnabled,
            onboardingComplete = prefs[SettingsKeys.ONBOARDING_COMPLETE] ?: defaultSettings.onboardingComplete
        )
    }

    suspend fun setAutoLockSeconds(seconds: Long) {
        dataStore.edit { it[SettingsKeys.AUTO_LOCK] = seconds }
    }

    suspend fun setClipboardClearSeconds(seconds: Long) {
        dataStore.edit { it[SettingsKeys.CLIPBOARD_CLEAR] = seconds }
    }

    suspend fun setBlockScreenshots(enabled: Boolean) {
        dataStore.edit { it[SettingsKeys.BLOCK_SCREENSHOTS] = enabled }
    }

    suspend fun setBiometricsEnabled(enabled: Boolean) {
        dataStore.edit { it[SettingsKeys.BIOMETRICS_ENABLED] = enabled }
    }

    suspend fun setOnboardingComplete(complete: Boolean) {
        dataStore.edit { it[SettingsKeys.ONBOARDING_COMPLETE] = complete }
    }
}
