package com.vaultkit.ui.screens

import androidx.biometric.BiometricPrompt
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import com.vaultkit.viewmodel.OnboardingViewModel

@Composable
fun OnboardingScreen(
    viewModel: OnboardingViewModel = hiltViewModel()
) {
    val haptics = LocalHapticFeedback.current
    val context = LocalContext.current

    var step by remember { mutableStateOf(0) }
    var pin by remember { mutableStateOf("") }
    var confirm by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }
    var shouldPrompt by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "VaultKit", style = MaterialTheme.typography.headlineLarge)
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Your local-only encrypted emergency vault. No cloud, no accounts.",
            style = MaterialTheme.typography.bodyMedium
        )
        Spacer(modifier = Modifier.height(24.dp))

        AnimatedVisibility(visible = step == 0) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(text = "Create a 4-8 digit PIN", style = MaterialTheme.typography.titleMedium)
                Spacer(modifier = Modifier.height(12.dp))
                PinDots(length = 8, filled = pin.length)
                Spacer(modifier = Modifier.height(16.dp))
                PinPad(
                    onDigit = {
                        if (pin.length < 8) {
                            pin += it
                            haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                        }
                    },
                    onBackspace = { if (pin.isNotEmpty()) pin = pin.dropLast(1) }
                )
                Spacer(modifier = Modifier.height(12.dp))
                Button(
                    onClick = { step = 1 },
                    enabled = pin.length >= 4
                ) {
                    Text(text = "Continue")
                }
            }
        }

        AnimatedVisibility(visible = step == 1) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(text = "Confirm PIN", style = MaterialTheme.typography.titleMedium)
                Spacer(modifier = Modifier.height(12.dp))
                PinDots(length = 8, filled = confirm.length)
                Spacer(modifier = Modifier.height(16.dp))
                PinPad(
                    onDigit = {
                        if (confirm.length < 8) {
                            confirm += it
                            error = null
                            haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                        }
                    },
                    onBackspace = {
                        if (confirm.isNotEmpty()) {
                            confirm = confirm.dropLast(1)
                            error = null
                        }
                    }
                )
                Spacer(modifier = Modifier.height(12.dp))
                Button(
                    onClick = {
                        if (confirm == pin) {
                            viewModel.createVault(pin)
                            step = 2
                        } else {
                            error = "PINs do not match"
                            confirm = ""
                        }
                    },
                    enabled = confirm.length == pin.length && confirm.length >= 4
                ) {
                    Text(text = "Confirm")
                }
                error?.let { Text(text = it, color = MaterialTheme.colorScheme.error) }
            }
        }

        AnimatedVisibility(visible = step == 2) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(text = "Enable biometrics?", style = MaterialTheme.typography.titleMedium)
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Use fingerprint/face for faster unlock. Optional.",
                    style = MaterialTheme.typography.bodySmall
                )
                Spacer(modifier = Modifier.height(16.dp))
                Button(onClick = {
                    if (viewModel.isBiometricAvailable(context)) {
                        shouldPrompt = true
                    } else {
                        error = "Biometrics unavailable"
                        viewModel.completeOnboarding()
                    }
                }) {
                    Text(text = "Enable")
                }
                TextButton(onClick = {
                    viewModel.disableBiometrics()
                    viewModel.completeOnboarding()
                }) {
                    Text(text = "Skip")
                }
                error?.let { Text(text = it, color = MaterialTheme.colorScheme.error) }
            }
        }

        AnimatedVisibility(visible = step == 3) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(text = "Emergency Pack created", style = MaterialTheme.typography.titleMedium)
                Spacer(modifier = Modifier.height(12.dp))
                Text(text = "Add items and tag Emergency for instant access.")
            }
        }
    }

    if (shouldPrompt) {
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
                    viewModel.enableBiometricsWithCipher(cipher)
                    viewModel.completeOnboarding()
                    shouldPrompt = false
                }

                override fun onAuthenticationError(errorCode: Int, errString: CharSequence) {
                    shouldPrompt = false
                    viewModel.completeOnboarding()
                }
            })
        }

        LaunchedEffect(shouldPrompt) {
            val cipher = viewModel.createEncryptCipher()
            biometricPrompt.authenticate(promptInfo, BiometricPrompt.CryptoObject(cipher))
        }
    }
}
