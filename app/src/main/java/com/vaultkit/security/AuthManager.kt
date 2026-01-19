package com.vaultkit.security

import android.content.SharedPreferences
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthManager @Inject constructor(
    private val prefs: SharedPreferences,
    private val crypto: CryptoManager
) {
    private val _pinSetFlow = MutableStateFlow(isPinSet())
    val pinSetFlow: StateFlow<Boolean> = _pinSetFlow

    fun isPinSet(): Boolean = prefs.contains(KEY_SALT) && prefs.contains(KEY_VERIFIER)

    fun setPin(pin: String): ByteArray {
        val salt = crypto.generateSalt()
        val key = crypto.deriveKey(pin, salt)
        val verifier = crypto.hash(key)
        prefs.edit()
            .putString(KEY_SALT, crypto.toBase64(salt))
            .putString(KEY_VERIFIER, crypto.toBase64(verifier))
            .apply()
        _pinSetFlow.value = true
        return key
    }

    fun verifyPin(pin: String): ByteArray? {
        val salt = prefs.getString(KEY_SALT, null) ?: return null
        val verifier = prefs.getString(KEY_VERIFIER, null) ?: return null
        val derived = crypto.deriveKey(pin, crypto.fromBase64(salt))
        val derivedVerifier = crypto.toBase64(crypto.hash(derived))
        return if (derivedVerifier == verifier) derived else null
    }

    fun storeBiometricBlob(encrypted: String, iv: String) {
        prefs.edit()
            .putString(KEY_BIOMETRIC_BLOB, encrypted)
            .putString(KEY_BIOMETRIC_IV, iv)
            .apply()
    }

    fun getBiometricBlob(): Pair<String, String>? {
        val blob = prefs.getString(KEY_BIOMETRIC_BLOB, null) ?: return null
        val iv = prefs.getString(KEY_BIOMETRIC_IV, null) ?: return null
        return blob to iv
    }

    fun clearBiometricBlob() {
        prefs.edit()
            .remove(KEY_BIOMETRIC_BLOB)
            .remove(KEY_BIOMETRIC_IV)
            .apply()
    }

    companion object {
        private const val KEY_SALT = "pin_salt"
        private const val KEY_VERIFIER = "pin_verifier"
        private const val KEY_BIOMETRIC_BLOB = "biometric_blob"
        private const val KEY_BIOMETRIC_IV = "biometric_iv"
    }
}
