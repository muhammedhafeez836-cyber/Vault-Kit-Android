package com.vaultkit.ui.screens

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBackIos
import androidx.compose.material.icons.filled.Delete
import com.vaultkit.data.model.VaultItemType
import com.vaultkit.viewmodel.AddEditItemViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditItemScreen(
    onBack: () -> Unit,
    viewModel: AddEditItemViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()
    val context = LocalContext.current
    var typeMenu by remember { mutableStateOf(false) }

    val attachmentLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri: Uri? ->
        uri?.let {
            try {
                context.contentResolver.takePersistableUriPermission(
                    it,
                    IntentFlags.READ
                )
            } catch (_: SecurityException) {
            }
            viewModel.addAttachment(it)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Add / Edit Item") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBackIos, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row {
                Button(onClick = { typeMenu = true }) {
                    Text(text = "Type: ${state.type.name}")
                }
                DropdownMenu(expanded = typeMenu, onDismissRequest = { typeMenu = false }) {
                    VaultItemType.values().forEach { type ->
                        DropdownMenuItem(
                            text = { Text(type.name) },
                            onClick = {
                                viewModel.update { copy(type = type) }
                                typeMenu = false
                            }
                        )
                    }
                }
            }
            OutlinedTextField(
                value = state.title,
                onValueChange = { viewModel.update { copy(title = it) } },
                label = { Text("Title") },
                modifier = Modifier.fillMaxWidth()
            )

            when (state.type) {
                VaultItemType.NOTE -> {
                    OutlinedTextField(
                        value = state.noteBody,
                        onValueChange = { viewModel.update { copy(noteBody = it) } },
                        label = { Text("Note") },
                        modifier = Modifier.fillMaxWidth().height(140.dp)
                    )
                }
                VaultItemType.CONTACT -> {
                    OutlinedTextField(
                        value = state.contactPhone,
                        onValueChange = { viewModel.update { copy(contactPhone = it) } },
                        label = { Text("Phone") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = state.contactNotes,
                        onValueChange = { viewModel.update { copy(contactNotes = it) } },
                        label = { Text("Notes") },
                        modifier = Modifier.fillMaxWidth().height(120.dp)
                    )
                }
                VaultItemType.CREDENTIAL -> {
                    OutlinedTextField(
                        value = state.credentialUsername,
                        onValueChange = { viewModel.update { copy(credentialUsername = it) } },
                        label = { Text("Username") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = state.credentialPassword,
                        onValueChange = { viewModel.update { copy(credentialPassword = it) } },
                        label = { Text("Password") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = state.credentialNotes,
                        onValueChange = { viewModel.update { copy(credentialNotes = it) } },
                        label = { Text("Notes") },
                        modifier = Modifier.fillMaxWidth().height(120.dp)
                    )
                    OutlinedTextField(
                        value = state.credentialRecovery,
                        onValueChange = { viewModel.update { copy(credentialRecovery = it) } },
                        label = { Text("Recovery Codes") },
                        modifier = Modifier.fillMaxWidth().height(120.dp)
                    )
                }
                VaultItemType.DOCUMENT -> {
                    OutlinedTextField(
                        value = state.documentNotes,
                        onValueChange = { viewModel.update { copy(documentNotes = it) } },
                        label = { Text("Notes") },
                        modifier = Modifier.fillMaxWidth().height(120.dp)
                    )
                    Button(onClick = { attachmentLauncher.launch(arrayOf("image/*", "application/pdf")) }) {
                        Text(text = "Attach file")
                    }
                }
            }

            OutlinedTextField(
                value = state.tags.joinToString(", "),
                onValueChange = { input ->
                    val tags = input.split(",").mapNotNull { it.trim().ifBlank { null } }
                    viewModel.update { copy(tags = tags) }
                },
                label = { Text("Tags") },
                modifier = Modifier.fillMaxWidth()
            )

            Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                Row {
                    Text(text = "Emergency", modifier = Modifier.width(120.dp))
                    Switch(
                        checked = state.isEmergency,
                        onCheckedChange = { viewModel.update { copy(isEmergency = it) } }
                    )
                }
                Row {
                    Text(text = "Pin", modifier = Modifier.width(120.dp))
                    Switch(
                        checked = state.isPinned,
                        onCheckedChange = { viewModel.update { copy(isPinned = it) } }
                    )
                }
            }

            if (state.attachments.isNotEmpty()) {
                Text(text = "Attachments", style = MaterialTheme.typography.titleSmall)
                state.attachments.forEach {
                    Row(
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(text = it.displayName)
                        IconButton(onClick = { viewModel.removeAttachment(it.uriString) }) {
                            Icon(Icons.Filled.Delete, contentDescription = "Remove")
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
            Button(
                onClick = { viewModel.save(onBack) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = "Save")
            }
        }
    }
}

private object IntentFlags {
    const val READ = android.content.Intent.FLAG_GRANT_READ_URI_PERMISSION
}
