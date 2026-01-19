package com.vaultkit.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vaultkit.security.AppLockManager
import com.vaultkit.security.AuthManager
import com.vaultkit.settings.SettingsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.SharingStarted
import javax.inject.Inject

@HiltViewModel
class SessionViewModel @Inject constructor(
    authManager: AuthManager,
    lockManager: AppLockManager,
    settingsRepository: SettingsRepository
) : ViewModel() {
    val isSetup: StateFlow<Boolean> = authManager.pinSetFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), authManager.isPinSet())

    val isUnlocked: StateFlow<Boolean> = lockManager.isUnlocked
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), false)

    val onboardingComplete: StateFlow<Boolean> = settingsRepository.settingsFlow
        .map { it.onboardingComplete }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), false)
}
