package com.vaultkit.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vaultkit.data.model.VaultItemEntity
import com.vaultkit.data.repo.VaultRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    repository: VaultRepository
) : ViewModel() {
    private val itemsFlow = repository.observeItems()

    val pinnedItems: StateFlow<List<VaultItemEntity>> = itemsFlow
        .map { items -> items.filter { it.isPinned }.take(6) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    val recentItems: StateFlow<List<VaultItemEntity>> = itemsFlow
        .map { items -> items.sortedByDescending { it.updatedAt }.take(5) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())
}
