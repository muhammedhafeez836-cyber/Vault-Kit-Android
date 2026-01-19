package com.vaultkit.viewmodel

import androidx.lifecycle.ViewModel
import com.vaultkit.security.AppLockManager
import com.vaultkit.security.AuthManager
import com.vaultkit.security.BiometricCrypto
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class LockViewModel @Inject constructor(
    private val authManager: AuthManager,
    private val lockManager: AppLockManager,
    private val biometricCrypto: BiometricCrypto
) : ViewModel() {
    fun unlockWithPin(pin: String): Boolean {
        val passphrase = authManager.verifyPin(pin) ?: return false
        lockManager.unlock(passphrase)
        return true
    }

    fun unlockWithPassphrase(passphrase: ByteArray) {
        lockManager.unlock(passphrase)
    }

    fun canUseBiometrics(context: android.content.Context): Boolean {
        return biometricCrypto.isBiometricAvailable(context) && authManager.getBiometricBlob() != null
    }

    fun createDecryptCipher(): javax.crypto.Cipher? {
        val iv = biometricCrypto.loadIv() ?: return null
        return biometricCrypto.createDecryptCipher(iv)
    }

    fun decryptPassphrase(cipher: javax.crypto.Cipher): ByteArray {
        return biometricCrypto.decryptPassphrase(cipher)
    }
}
