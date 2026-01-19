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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.LaunchedEffect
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
import com.vaultkit.viewmodel.SettingsViewModel
import androidx.core.content.ContextCompat
import androidx.fragment.app.FragmentActivity
import androidx.biometric.BiometricPrompt
import androidx.compose.ui.platform.LocalContext

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    onBack: () -> Unit,
    viewModel: SettingsViewModel = hiltViewModel()
) {
    val settings by viewModel.settings.collectAsState()
    val context = LocalContext.current
    var oldPin by remember { mutableStateOf("") }
    var newPin by remember { mutableStateOf("") }
    var pinMessage by remember { mutableStateOf<String?>(null) }
    var biometricPromptRequested by remember { mutableStateOf(false) }
    var biometricError by remember { mutableStateOf<String?>(null) }
    var importPin by remember { mutableStateOf("") }
    var showImportDialog by remember { mutableStateOf(false) }
    var pendingImportUri by remember { mutableStateOf<Uri?>(null) }
    var importError by remember { mutableStateOf<String?>(null) }

    val exportLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("application/octet-stream")
    ) { uri: Uri? ->
        uri?.let { viewModel.exportBackup(it) }
    }

    val importLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri: Uri? ->
        pendingImportUri = uri
        showImportDialog = uri != null
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Settings") },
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
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(text = "Change PIN", style = MaterialTheme.typography.titleMedium)
                    OutlinedTextField(
                        value = oldPin,
                        onValueChange = { oldPin = it },
                        label = { Text("Old PIN") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = newPin,
                        onValueChange = { newPin = it },
                        label = { Text("New PIN") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Button(onClick = {
                        viewModel.changePin(oldPin, newPin) { success ->
                            pinMessage = if (success) "PIN updated" else "Incorrect PIN"
                        }
                    }) {
                        Text(text = "Update PIN")
                    }
                    pinMessage?.let { Text(text = it) }
                }
            }

            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(text = "Security", style = MaterialTheme.typography.titleMedium)
                    Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                        Text(text = "Biometrics")
                        Switch(
                            checked = settings.biometricsEnabled,
                            onCheckedChange = { enabled ->
                                if (enabled) {
                                    if (viewModel.canEnableBiometrics(context)) {
                                        biometricPromptRequested = true
                                    } else {
                                        biometricError = "Unlock vault to enable biometrics"
                                    }
                                } else {
                                    biometricError = null
                                    viewModel.disableBiometrics()
                                }
                            }
                        )
                    }
                    biometricError?.let { Text(text = it, color = MaterialTheme.colorScheme.error) }
                    Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                        Text(text = "Block screenshots")
                        Switch(
                            checked = settings.blockScreenshots,
                            onCheckedChange = { viewModel.setBlockScreenshots(it) }
                        )
                    }
                }
            }

            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(text = "Auto-lock", style = MaterialTheme.typography.titleMedium)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(onClick = { viewModel.setAutoLockSeconds(0) }) { Text("Immediately") }
                        Button(onClick = { viewModel.setAutoLockSeconds(30) }) { Text("30s") }
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(onClick = { viewModel.setAutoLockSeconds(60) }) { Text("1m") }
                        Button(onClick = { viewModel.setAutoLockSeconds(300) }) { Text("5m") }
                    }
                }
            }

            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(text = "Clipboard auto-clear", style = MaterialTheme.typography.titleMedium)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(onClick = { viewModel.setClipboardClearSeconds(10) }) { Text("10s") }
                        Button(onClick = { viewModel.setClipboardClearSeconds(30) }) { Text("30s") }
                        Button(onClick = { viewModel.setClipboardClearSeconds(60) }) { Text("60s") }
                    }
                }
            }

            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(text = "Backup / Restore", style = MaterialTheme.typography.titleMedium)
                    Button(onClick = { exportLauncher.launch("vaultkit.vaultkit") }) {
                        Text(text = "Export encrypted backup")
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Button(onClick = { importLauncher.launch(arrayOf("*/*")) }) {
                        Text(text = "Import backup")
                    }
                }
            }

            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(text = "About / Security Model", style = MaterialTheme.typography.titleMedium)
                    Text(
                        text = "VaultKit stores everything locally. Data is encrypted at rest using SQLCipher, and unlock keys are derived from your PIN. Backups are encrypted copies of the local database."
                    )
                }
            }
        }
    }

    if (biometricPromptRequested) {
        val activity = context as? FragmentActivity ?: return
        val promptInfo = BiometricPrompt.PromptInfo.Builder()
            .setTitle("Enable biometrics")
            .setSubtitle("Unlock VaultKit with biometrics")
            .setNegativeButtonText("Cancel")
            .build()
        val executor = ContextCompat.getMainExecutor(context)
        val biometricPrompt = remember {
            BiometricPrompt(activity, executor, object : BiometricPrompt.AuthenticationCallback() {
                override fun onAuthenticationSucceeded(result: BiometricPrompt.AuthenticationResult) {
                    val cipher = result.cryptoObject?.cipher ?: return
                    viewModel.storeBiometric(cipher)
                    biometricError = null
                    biometricPromptRequested = false
                }

                override fun onAuthenticationError(errorCode: Int, errString: CharSequence) {
                    biometricPromptRequested = false
                }
            })
        }

        LaunchedEffect(biometricPromptRequested) {
            val cipher = viewModel.createEncryptCipher()
            biometricPrompt.authenticate(promptInfo, BiometricPrompt.CryptoObject(cipher))
        }
    }

    if (showImportDialog) {
        AlertDialog(
            onDismissRequest = { showImportDialog = false; importError = null },
            title = { Text("Confirm PIN") },
            text = {
                Column {
                    OutlinedTextField(
                        value = importPin,
                        onValueChange = { importPin = it },
                        label = { Text("PIN") }
                    )
                    importError?.let { Text(text = it, color = MaterialTheme.colorScheme.error) }
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    val uri = pendingImportUri
                    if (uri != null && viewModel.verifyPin(importPin)) {
                        viewModel.importBackup(uri)
                        showImportDialog = false
                        importPin = ""
                        pendingImportUri = null
                        importError = null
                    } else {
                        importError = "Incorrect PIN"
                    }
                }) { Text("Import") }
            },
            dismissButton = {
                TextButton(onClick = { showImportDialog = false }) { Text("Cancel") }
            }
        )
    }
}
