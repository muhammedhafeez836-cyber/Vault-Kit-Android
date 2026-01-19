package com.vaultkit.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vaultkit.data.model.VaultItemEntity
import com.vaultkit.data.repo.VaultRepository
import com.vaultkit.security.ClipboardHelper
import com.vaultkit.settings.SettingsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class EmergencyViewModel @Inject constructor(
    repository: VaultRepository,
    private val clipboardHelper: ClipboardHelper,
    private val settingsRepository: SettingsRepository
) : ViewModel() {
    val emergencyItems: StateFlow<List<VaultItemEntity>> = repository.observeItems()
        .map { items -> items.filter { it.isEmergency } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    private val settings = settingsRepository.settingsFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), settingsRepository.defaultSettings)

    fun copyToClipboard(label: String, text: String) {
        clipboardHelper.copyWithAutoClear(label, text, settings.value.clipboardClearSeconds)
    }
}
