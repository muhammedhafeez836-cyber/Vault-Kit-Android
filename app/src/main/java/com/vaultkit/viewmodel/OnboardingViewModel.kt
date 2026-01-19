package com.vaultkit.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vaultkit.security.AppLockManager
import com.vaultkit.security.AuthManager
import com.vaultkit.security.BiometricCrypto
import com.vaultkit.settings.SettingsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class OnboardingViewModel @Inject constructor(
    private val authManager: AuthManager,
    private val lockManager: AppLockManager,
    private val biometricCrypto: BiometricCrypto,
    private val settingsRepository: SettingsRepository
) : ViewModel() {
    private var lastPassphrase: ByteArray? = null

    fun createVault(pin: String) {
        val passphrase = authManager.setPin(pin)
        lastPassphrase = passphrase
        lockManager.unlock(passphrase)
    }

    fun enableBiometricsWithCipher(cipher: javax.crypto.Cipher) {
        val passphrase = lastPassphrase ?: return
        biometricCrypto.encryptAndStorePassphrase(passphrase, cipher)
        viewModelScope.launch {
            settingsRepository.setBiometricsEnabled(true)
        }
    }

    fun disableBiometrics() {
        authManager.clearBiometricBlob()
        viewModelScope.launch {
            settingsRepository.setBiometricsEnabled(false)
        }
    }

    fun completeOnboarding() {
        viewModelScope.launch {
            settingsRepository.setOnboardingComplete(true)
        }
    }

    fun isBiometricAvailable(context: android.content.Context): Boolean {
        return biometricCrypto.isBiometricAvailable(context)
    }

    fun createEncryptCipher(): javax.crypto.Cipher {
        return biometricCrypto.createEncryptCipher()
    }
}
