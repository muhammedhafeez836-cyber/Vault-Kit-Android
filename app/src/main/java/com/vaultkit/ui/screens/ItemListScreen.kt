package com.vaultkit.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBackIos
import androidx.compose.material.icons.filled.Add
import com.vaultkit.viewmodel.ItemFilter
import com.vaultkit.viewmodel.ItemListViewModel
import com.vaultkit.viewmodel.ItemSort

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ItemListScreen(
    onBack: () -> Unit,
    onAdd: () -> Unit,
    onView: (String) -> Unit,
    initialQuery: String,
    viewModel: ItemListViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsState()

    LaunchedEffect(initialQuery) {
        viewModel.setQuery(initialQuery)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("All Items") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBackIos, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = onAdd) {
                        Icon(Icons.Filled.Add, contentDescription = "Add")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = state.query,
                onValueChange = viewModel::setQuery,
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Search title or tag") }
            )
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(
                    selected = state.filter == ItemFilter.ALL,
                    onClick = { viewModel.setFilter(ItemFilter.ALL) },
                    label = { Text("All") }
                )
                FilterChip(
                    selected = state.filter == ItemFilter.EMERGENCY,
                    onClick = { viewModel.setFilter(ItemFilter.EMERGENCY) },
                    label = { Text("Emergency") }
                )
                FilterChip(
                    selected = state.filter == ItemFilter.PINNED,
                    onClick = { viewModel.setFilter(ItemFilter.PINNED) },
                    label = { Text("Pinned") }
                )
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(
                    selected = state.filter == ItemFilter.DOCS,
                    onClick = { viewModel.setFilter(ItemFilter.DOCS) },
                    label = { Text("Docs") }
                )
                FilterChip(
                    selected = state.filter == ItemFilter.NOTES,
                    onClick = { viewModel.setFilter(ItemFilter.NOTES) },
                    label = { Text("Notes") }
                )
                FilterChip(
                    selected = state.filter == ItemFilter.CONTACTS,
                    onClick = { viewModel.setFilter(ItemFilter.CONTACTS) },
                    label = { Text("Contacts") }
                )
                FilterChip(
                    selected = state.filter == ItemFilter.CREDENTIALS,
                    onClick = { viewModel.setFilter(ItemFilter.CREDENTIALS) },
                    label = { Text("Creds") }
                )
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(
                    selected = state.sort == ItemSort.AZ,
                    onClick = { viewModel.setSort(ItemSort.AZ) },
                    label = { Text("A-Z") }
                )
                FilterChip(
                    selected = state.sort == ItemSort.UPDATED,
                    onClick = { viewModel.setSort(ItemSort.UPDATED) },
                    label = { Text("Updated") }
                )
            }

            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(state.items) { item ->
                    androidx.compose.material3.Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 2.dp),
                        onClick = { onView(item.id) }
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(text = item.title, style = MaterialTheme.typography.titleSmall)
                            Text(text = item.type.name, style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            }
        }
    }
}
