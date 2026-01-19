package com.vaultkit.ui.screens

import androidx.biometric.BiometricPrompt
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.fragment.app.FragmentActivity
import androidx.hilt.navigation.compose.hiltViewModel
import com.vaultkit.ui.components.PinDots
import com.vaultkit.ui.components.PinPad
import com.vaultkit.viewmodel.LockViewModel

@Composable
fun LockScreen(
    viewModel: LockViewModel = hiltViewModel()
) {
    val haptics = LocalHapticFeedback.current
    val context = LocalContext.current

    var pin by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }
    var promptBiometric by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Vault locked", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(12.dp))
        PinDots(length = 8, filled = pin.length)
        Spacer(modifier = Modifier.height(16.dp))
        PinPad(
            onDigit = {
                if (pin.length < 8) {
                    pin += it
                    error = null
                    haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                }
            },
            onBackspace = {
                if (pin.isNotEmpty()) {
                    pin = pin.dropLast(1)
                    error = null
                }
            }
        )
        Spacer(modifier = Modifier.height(12.dp))
        Button(
            onClick = {
                if (!viewModel.unlockWithPin(pin)) {
                    error = "Incorrect PIN"
                    pin = ""
                }
            },
            enabled = pin.length >= 4
        ) {
            Text(text = "Unlock")
        }
        error?.let { Text(text = it, color = MaterialTheme.colorScheme.error) }
        Spacer(modifier = Modifier.height(16.dp))
        if (viewModel.canUseBiometrics(context)) {
            Button(onClick = { promptBiometric = true }) {
                Text(text = "Unlock with biometrics")
            }
        }
    }

    if (promptBiometric) {
        val activity = context as? FragmentActivity ?: return
        val promptInfo = BiometricPrompt.PromptInfo.Builder()
            .setTitle("Unlock VaultKit")
            .setSubtitle("Use biometrics")
            .setNegativeButtonText("Cancel")
            .build()
        val executor = ContextCompat.getMainExecutor(context)
        val biometricPrompt = remember {
            BiometricPrompt(activity, executor, object : BiometricPrompt.AuthenticationCallback() {
                override fun onAuthenticationSucceeded(result: BiometricPrompt.AuthenticationResult) {
                    val cipher = result.cryptoObject?.cipher ?: return
                    val passphrase = viewModel.decryptPassphrase(cipher)
                    viewModel.unlockWithPassphrase(passphrase)
                    promptBiometric = false
                }

                override fun onAuthenticationError(errorCode: Int, errString: CharSequence) {
                    promptBiometric = false
                }
            })
        }

        LaunchedEffect(promptBiometric) {
            val cipher = viewModel.createDecryptCipher() ?: return@LaunchedEffect
            biometricPrompt.authenticate(promptInfo, BiometricPrompt.CryptoObject(cipher))
        }
    }
}
