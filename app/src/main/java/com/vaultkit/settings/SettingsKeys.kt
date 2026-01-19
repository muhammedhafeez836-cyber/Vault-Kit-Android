package com.vaultkit.settings

import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey

object SettingsKeys {
    val AUTO_LOCK = longPreferencesKey("auto_lock_seconds")
    val CLIPBOARD_CLEAR = longPreferencesKey("clipboard_clear_seconds")
    val BLOCK_SCREENSHOTS = booleanPreferencesKey("block_screenshots")
    val BIOMETRICS_ENABLED = booleanPreferencesKey("biometrics_enabled")
    val ONBOARDING_COMPLETE = booleanPreferencesKey("onboarding_complete")
}
