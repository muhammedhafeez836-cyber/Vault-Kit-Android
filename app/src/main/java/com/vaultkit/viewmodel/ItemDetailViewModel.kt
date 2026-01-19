package com.vaultkit.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vaultkit.data.model.VaultItemEntity
import com.vaultkit.data.model.VaultItemWithAttachments
import com.vaultkit.data.repo.VaultRepository
import com.vaultkit.security.ClipboardHelper
import com.vaultkit.settings.SettingsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ItemDetailViewModel @Inject constructor(
    private val repository: VaultRepository,
    private val clipboardHelper: ClipboardHelper,
    private val settingsRepository: SettingsRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {
    private val itemId: String = savedStateHandle["id"] ?: ""
    private val _state = MutableStateFlow<VaultItemWithAttachments?>(null)
    val state: StateFlow<VaultItemWithAttachments?> = _state
    private val settings = settingsRepository.settingsFlow.stateIn(
        viewModelScope,
        kotlinx.coroutines.flow.SharingStarted.WhileSubscribed(5_000),
        settingsRepository.defaultSettings
    )

    init {
        refresh()
    }

    fun refresh() {
        viewModelScope.launch {
            _state.value = repository.getItemWithAttachments(itemId)
        }
    }

    fun togglePinned() {
        val item = _state.value?.item ?: return
        val updated = item.copy(isPinned = !item.isPinned, updatedAt = System.currentTimeMillis())
        save(updated)
    }

    fun toggleEmergency() {
        val item = _state.value?.item ?: return
        val updated = item.copy(isEmergency = !item.isEmergency, updatedAt = System.currentTimeMillis())
        save(updated)
    }

    fun delete(onDone: () -> Unit) {
        val item = _state.value?.item ?: return
        viewModelScope.launch {
            repository.deleteItem(item)
            onDone()
        }
    }

    fun copyToClipboard(label: String, text: String) {
        clipboardHelper.copyWithAutoClear(label, text, settings.value.clipboardClearSeconds)
    }

    private fun save(item: VaultItemEntity) {
        val attachments = _state.value?.attachments ?: emptyList()
        viewModelScope.launch {
            repository.upsertItem(item, attachments)
            _state.value = VaultItemWithAttachments(item, attachments)
        }
    }
}
