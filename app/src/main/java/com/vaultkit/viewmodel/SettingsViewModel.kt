package com.vaultkit.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vaultkit.backup.BackupManager
import com.vaultkit.data.db.DatabaseProvider
import com.vaultkit.security.AppLockManager
import com.vaultkit.security.AuthManager
import com.vaultkit.security.BiometricCrypto
import com.vaultkit.settings.SettingsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val settingsRepository: SettingsRepository,
    private val authManager: AuthManager,
    private val databaseProvider: DatabaseProvider,
    private val backupManager: BackupManager,
    private val biometricCrypto: BiometricCrypto,
    private val lockManager: AppLockManager
) : ViewModel() {

    val settings: StateFlow<com.vaultkit.settings.SettingsData> = settingsRepository.settingsFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), settingsRepository.defaultSettings)

    fun setAutoLockSeconds(value: Long) {
        viewModelScope.launch { settingsRepository.setAutoLockSeconds(value) }
    }

    fun setClipboardClearSeconds(value: Long) {
        viewModelScope.launch { settingsRepository.setClipboardClearSeconds(value) }
    }

    fun setBlockScreenshots(enabled: Boolean) {
        viewModelScope.launch { settingsRepository.setBlockScreenshots(enabled) }
    }

    fun setBiometricsEnabled(enabled: Boolean) {
        viewModelScope.launch { settingsRepository.setBiometricsEnabled(enabled) }
    }

    fun changePin(oldPin: String, newPin: String, onResult: (Boolean) -> Unit) {
        viewModelScope.launch {
            if (newPin.length !in 4..8) {
                onResult(false)
                return@launch
            }
            val oldPassphrase = authManager.verifyPin(oldPin)
            if (oldPassphrase == null) {
                onResult(false)
                return@launch
            }
            val newPassphrase = authManager.setPin(newPin)
            databaseProvider.rekey(newPassphrase)
            lockManager.unlock(newPassphrase)
            authManager.clearBiometricBlob()
            settingsRepository.setBiometricsEnabled(false)
            onResult(true)
        }
    }

    fun exportBackup(uri: android.net.Uri) {
        viewModelScope.launch(kotlinx.coroutines.Dispatchers.IO) {
            backupManager.exportBackup(uri)
        }
    }

    fun importBackup(uri: android.net.Uri) {
        viewModelScope.launch(kotlinx.coroutines.Dispatchers.IO) {
            backupManager.importBackup(uri)
            lockManager.lock()
        }
    }

    fun verifyPin(pin: String): Boolean {
        return authManager.verifyPin(pin) != null
    }

    fun canEnableBiometrics(context: android.content.Context): Boolean {
        return biometricCrypto.isBiometricAvailable(context) && lockManager.getPassphrase() != null
    }

    fun createEncryptCipher(): javax.crypto.Cipher {
        return biometricCrypto.createEncryptCipher()
    }

    fun storeBiometric(cipher: javax.crypto.Cipher) {
        val passphrase = lockManager.getPassphrase() ?: return
        biometricCrypto.encryptAndStorePassphrase(passphrase, cipher)
        viewModelScope.launch { settingsRepository.setBiometricsEnabled(true) }
    }

    fun disableBiometrics() {
        authManager.clearBiometricBlob()
        viewModelScope.launch { settingsRepository.setBiometricsEnabled(false) }
    }
}
