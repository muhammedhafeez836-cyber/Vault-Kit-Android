package com.vaultkit.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBackIos
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Warning
import com.vaultkit.data.model.VaultItemType
import com.vaultkit.viewmodel.ItemDetailViewModel
import org.json.JSONObject

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ItemDetailScreen(
    onBack: () -> Unit,
    onEdit: (String) -> Unit,
    viewModel: ItemDetailViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()
    var confirmDelete by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(state?.item?.title ?: "Item") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBackIos, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { state?.item?.let { onEdit(it.id) } }) {
                        Icon(Icons.Filled.Edit, contentDescription = "Edit")
                    }
                    IconButton(onClick = { viewModel.togglePinned() }) {
                        Icon(Icons.Filled.Star, contentDescription = "Pin")
                    }
                    IconButton(onClick = { viewModel.toggleEmergency() }) {
                        Icon(Icons.Filled.Warning, contentDescription = "Emergency")
                    }
                }
            )
        }
    ) { padding ->
        if (state == null) return@Scaffold
        val item = state!!.item
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text(text = item.title, style = MaterialTheme.typography.headlineSmall)
                Text(text = item.type.name, style = MaterialTheme.typography.bodySmall)
            }
            item {
                when (item.type) {
                    VaultItemType.NOTE -> {
                        Text(text = item.body)
                    }
                    VaultItemType.CONTACT -> {
                        val json = runCatching { JSONObject(item.body) }.getOrDefault(JSONObject())
                        DetailRow("Phone", json.optString("phone"))
                        DetailRow("Notes", json.optString("notes"))
                    }
                    VaultItemType.CREDENTIAL -> {
                        val json = runCatching { JSONObject(item.body) }.getOrDefault(JSONObject())
                        DetailRow("Username", json.optString("username"))
                        DetailRow("Password", json.optString("password"))
                        DetailRow("Notes", json.optString("notes"))
                        DetailRow("Recovery", json.optString("recovery"))
                    }
                    VaultItemType.DOCUMENT -> {
                        val json = runCatching { JSONObject(item.body) }.getOrDefault(JSONObject())
                        DetailRow("Notes", json.optString("notes"))
                    }
                }
            }
            item {
                Text(text = "Attachments", style = MaterialTheme.typography.titleSmall)
                if (state!!.attachments.isEmpty()) {
                    Text(text = "None")
                } else {
                    state!!.attachments.forEach { attachment ->
                        Text(text = attachment.displayName)
                    }
                }
            }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Button(onClick = { viewModel.copyToClipboard(item.title, item.body) }) {
                        Text(text = "Copy")
                    }
                    Button(onClick = { confirmDelete = true }) {
                        Text(text = "Delete")
                    }
                }
            }
            item { Spacer(modifier = Modifier.height(32.dp)) }
        }
    }

    if (confirmDelete) {
        AlertDialog(
            onDismissRequest = { confirmDelete = false },
            title = { Text("Delete item?") },
            text = { Text("This cannot be undone.") },
            confirmButton = {
                TextButton(onClick = {
                    viewModel.delete { onBack() }
                    confirmDelete = false
                }) { Text("Delete") }
            },
            dismissButton = {
                TextButton(onClick = { confirmDelete = false }) { Text("Cancel") }
            }
        )
    }
}

@Composable
private fun DetailRow(label: String, value: String) {
    Column {
        Text(text = label, style = MaterialTheme.typography.labelMedium)
        Text(text = value.ifBlank { "-" })
    }
}
