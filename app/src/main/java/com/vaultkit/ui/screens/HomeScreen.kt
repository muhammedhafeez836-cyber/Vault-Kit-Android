package com.vaultkit.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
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
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Settings
import com.vaultkit.data.model.VaultItemEntity
import com.vaultkit.viewmodel.HomeViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onEmergency: () -> Unit,
    onList: (String) -> Unit,
    onSettings: () -> Unit,
    onAdd: () -> Unit,
    onView: (String) -> Unit,
    viewModel: HomeViewModel = hiltViewModel()
) {
    val pinned by viewModel.pinnedItems.collectAsState()
    val recent by viewModel.recentItems.collectAsState()
    var query by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("VaultKit") },
                actions = {
                    IconButton(onClick = onSettings) {
                        Icon(Icons.Filled.Settings, contentDescription = "Settings")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Button(
                    onClick = onEmergency,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(text = "Emergency Mode")
                }
            }
            item {
                OutlinedTextField(
                    value = query,
                    onValueChange = { query = it },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Search title or tag") }
                )
                Spacer(modifier = Modifier.height(8.dp))
                Button(onClick = { onList(query) }, modifier = Modifier.fillMaxWidth()) {
                    Text(text = "Search")
                }
            }
            item {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(text = "Pinned", style = MaterialTheme.typography.titleMedium)
                    IconButton(onClick = onAdd) {
                        Icon(Icons.Filled.Add, contentDescription = "Quick add")
                    }
                }
                PinnedRow(items = pinned, onView = onView)
            }
            item {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(text = "Recent", style = MaterialTheme.typography.titleMedium)
                    androidx.compose.material3.TextButton(onClick = { onList("") }) {
                        Text(text = "See all")
                    }
                }
            }
            items(recent) { item ->
                ItemRow(item, onView)
            }
        }
    }
}

@Composable
private fun PinnedRow(items: List<VaultItemEntity>, onView: (String) -> Unit) {
    AnimatedVisibility(visible = items.isNotEmpty()) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items.chunked(2).forEach { rowItems ->
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    rowItems.forEach { item ->
                        Card(
                            modifier = Modifier.weight(1f),
                            onClick = { onView(item.id) }
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text(text = item.title, style = MaterialTheme.typography.titleSmall)
                                Text(text = item.type.name, style = MaterialTheme.typography.bodySmall)
                            }
                        }
                    }
                    if (rowItems.size == 1) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
    AnimatedVisibility(visible = items.isEmpty()) {
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(12.dp)) {
                Text(text = "No pinned items yet")
                Text(text = "Pin your most critical notes for instant access.", style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}

@Composable
private fun ItemRow(item: VaultItemEntity, onView: (String) -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        onClick = { onView(item.id) }
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(text = item.title, style = MaterialTheme.typography.titleSmall)
            Text(text = item.type.name, style = MaterialTheme.typography.bodySmall)
        }
    }
}
