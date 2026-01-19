package com.vaultkit.settings

data class SettingsData(
    val autoLockSeconds: Long,
    val clipboardClearSeconds: Long,
    val blockScreenshots: Boolean,
    val biometricsEnabled: Boolean,
    val onboardingComplete: Boolean
)
