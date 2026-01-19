package com.vaultkit.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vaultkit.data.model.VaultItemEntity
import com.vaultkit.data.model.VaultItemType
import com.vaultkit.data.repo.VaultRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

enum class ItemFilter {
    ALL, EMERGENCY, PINNED, DOCS, NOTES, CONTACTS, CREDENTIALS
}

enum class ItemSort {
    AZ, UPDATED
}

@HiltViewModel
class ItemListViewModel @Inject constructor(
    repository: VaultRepository
) : ViewModel() {
    private val filter = MutableStateFlow(ItemFilter.ALL)
    private val sort = MutableStateFlow(ItemSort.UPDATED)
    private val query = MutableStateFlow("")

    val uiState: StateFlow<ItemListState> = combine(
        repository.observeItems(),
        filter,
        sort,
        query
    ) { items, filterValue, sortValue, queryValue ->
        var filtered = items

        filtered = when (filterValue) {
            ItemFilter.ALL -> filtered
            ItemFilter.EMERGENCY -> filtered.filter { it.isEmergency }
            ItemFilter.PINNED -> filtered.filter { it.isPinned }
            ItemFilter.DOCS -> filtered.filter { it.type == VaultItemType.DOCUMENT }
            ItemFilter.NOTES -> filtered.filter { it.type == VaultItemType.NOTE }
            ItemFilter.CONTACTS -> filtered.filter { it.type == VaultItemType.CONTACT }
            ItemFilter.CREDENTIALS -> filtered.filter { it.type == VaultItemType.CREDENTIAL }
        }

        if (queryValue.isNotBlank()) {
            val q = queryValue.trim().lowercase()
            filtered = filtered.filter { item ->
                item.title.lowercase().contains(q) || item.tags.lowercase().contains(q)
            }
        }

        filtered = when (sortValue) {
            ItemSort.AZ -> filtered.sortedBy { it.title.lowercase() }
            ItemSort.UPDATED -> filtered.sortedByDescending { it.updatedAt }
        }

        ItemListState(filtered, filterValue, sortValue, queryValue)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), ItemListState(emptyList(), ItemFilter.ALL, ItemSort.UPDATED, ""))

    fun setFilter(value: ItemFilter) {
        filter.value = value
    }

    fun setSort(value: ItemSort) {
        sort.value = value
    }

    fun setQuery(value: String) {
        query.value = value
    }
}

data class ItemListState(
    val items: List<VaultItemEntity>,
    val filter: ItemFilter,
    val sort: ItemSort,
    val query: String
)
